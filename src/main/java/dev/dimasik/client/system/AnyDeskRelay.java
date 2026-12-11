package dev.dimasik.client.system;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.KeyStore;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.function.Consumer;
import javax.naming.InvalidNameException;
import javax.naming.ldap.LdapName;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

public final class AnyDeskRelay implements AutoCloseable {
   private static final int TEXT_1 = 8000;
   private static final String BOOT_01_NET = "boot-01.net.anydesk.com";
   private final Consumer<AnyDeskRelay.RelayPeerSession> consumer;
   private volatile RemoteDesktopError remoteDesktopError = RemoteDesktopError.NONE;
   private AnyDeskRelay.RelaySocketWorker relaySocketWorker;
   private static final String DIMASIK_ANYDESK = "ready by kurinaev-AnyDesk";
   private static final String CREATING_FRESH_IDENTITY = "Creating a fresh identity";
   private static final long TEXT_2 = 1000L;
   private static final String STOPPED2 = "Stopped";
   private static final String STOPPED3 = "Stopped";
   private static final String STOPPED4 = "Stopped";
   private static final String STOPPED5 = "Stopped";
   private static final String BOOT_01_NET2 = "boot-01.net.anydesk.com";
   private static final String RELAY_REDIRECT_LOOP = "Relay redirect loop";
   private static final String TLSV1_2 = "TLSv1.2";
   private static final String EXPECTED_RELAY_VERSION = "Expected relay version offer";
   private static final String INVALID_REGISTRATION_CHANNEL = "Invalid registration channel";
   private static final String EXPECTED_RELAY_ACKNOWLEDGEMENT = "Expected relay acknowledgement";
   private static final String text = "Registered; automatic acceptance enabled";
   private static final String RELAY_REDIRECT_LIMIT = "Relay redirect limit";
   private static final int TEXT_3 = 65534;
   private static final int TEXT_4 = 65534;
   private static final String UNSUPPORTED_CHANNEL_CLOSURE = "Unsupported channel closure revision";
   private static final String text2 = "Relay closed the transport; reconnecting";
   private static final String INVALID_SESSION_TERMINATION = "Invalid session termination";
   private static final String SESSION_NEGOTIATION_HELD = "Session negotiation held open";
   private static final String text3 = "Approval sent; screen and input are not implemented";
   private static final long TEXT_5 = 6L;
   private static final String PEER_CLOSED_CONNECTION = "Peer closed connection";
   private static final long TEXT_6 = 8000000000L;
   private static final int TEXT_7 = 65535;
   private static final String INVALID_FRAME_LENGTH = "Invalid frame length";
   private static final String PACKET_DEADLINE_EXCEEDED = "Packet deadline exceeded";
   private static final long TEXT_8 = 1000000L;
   private static final String PEER_CLOSED_CONNECTION2 = "Peer closed connection";
   private static final String ASSETS_DIMASIK_ANYDESK = "/assets/dimasik/anydesk/anynet-root-ca-2.pem";
   private static final String MISSING_ANYNET_ROOT = "Missing AnyNet root certificate resource";
   private static final String X_509 = "X.509";
   private static final String ANYNET_ROOT_CA = "anynet-root-ca-2";
   private static final String TLS = "TLS";

   private static byte[] readPacket(Socket var0, InputStream var1, int var2, long var3) throws IOException {
      byte[] var5 = new byte[var2];
      int var6 = 0;

      while (var6 < var2) {
         long var7 = var3 - System.nanoTime();
         if (var7 <= 0L) {
            throw new SocketTimeoutException(PACKET_DEADLINE_EXCEEDED);
         }

         var0.setSoTimeout((int)Math.max(1L, var7 / TEXT_8));
         int var9 = var1.read(var5, var6, var2 - var6);
         if (var9 < 0) {
            throw new EOFException(PEER_CLOSED_CONNECTION2);
         }

         var6 += var9;
      }

      return var5;
   }

   public static RelayProtocol.RelayFrame readFrame(Socket var0, boolean var1) throws IOException {
      InputStream var2 = var0.getInputStream();
      var0.setSoTimeout(var1 ? 500 : 8000);

      int var3;
      try {
         var3 = var2.read();
      } catch (SocketTimeoutException var8) {
         if (var1) {
            return null;
         }

         throw var8;
      }

      if (var3 < 0) {
         throw new EOFException(PEER_CLOSED_CONNECTION);
      } else {
         long var4 = System.nanoTime() + TEXT_6;
         int var6 = var3 << 8 | readPacket(var0, var2, 1, var4)[0] & 255;
         if (var6 >= 3 && var6 < TEXT_7) {
            byte[] var7 = readPacket(var0, var2, var6, var4);
            return new RelayProtocol.RelayFrame((var7[0] & 255) << 8 | var7[1] & 255, var7[2] & 255, Arrays.copyOfRange(var7, 3, var7.length));
         } else {
            throw new IOException(INVALID_FRAME_LENGTH);
         }
      }
   }

   private static void sendPacket(Socket var0, int var1, int var2, byte[] var3) throws IOException {
      writePacket(var0, var1, 0, RelayProtocol.encodePacket(var2, var3));
   }

   public AnyDeskRelay(Consumer<AnyDeskRelay.RelayPeerSession> var1) {
      this.consumer = var1;
   }

   private void runSession(AnyDeskRelay.RelaySocketWorker var1, SSLSocket var2, long var3) throws IOException {
      HashMap var5 = new HashMap();
      HashMap var6 = new HashMap();
      HashMap<Integer, RelayProtocol.RelayStreamDemultiplexer> var7 = new HashMap<>();
      HashSet var8 = new HashSet();
      byte var9 = 1;

      while (!var1.enabled) {
         RelayProtocol.RelayFrame var10 = readFrame(var2, true);
         if (var10 != null) {
            int var11 = var10.channel();
            if (var11 == 0 && var10.type() == 10) {
               if (var5.size() < 4) {
                  RelayProtocol.RelayPeerToken var19 = RelayProtocol.decodePeerToken(var10.body());

                  while (var5.containsKey(Integer.valueOf(var9))) {
                     var9 = (byte)(var9 == TEXT_3 ? 1 : var9 + 1);
                  }

                  var5.put(Integer.valueOf(var9), var19);
                  var6.put(Integer.valueOf(var9), IpAddressDecoder.decode(var10.body()));
                  writePacket(var2, 0, 11, RelayProtocol.encodePacket(var19.token(), var9));
                  var9 = (byte)(var9 == TEXT_4 ? 1 : var9 + 1);
               }
            } else if (var11 == 0 && var10.type() == 14) {
               RelayProtocol.RelayPacketReader var18 = new RelayProtocol.RelayPacketReader(var10.body());
               if (var18.readUnsignedByte() != 0) {
                  throw new IOException(UNSUPPORTED_CHANNEL_CLOSURE);
               }

               int var20 = var18.readUnsignedShort();
               int var21 = var18.readUnsignedByte();
               var18.verifyEndOfStream();
               RelayProtocol.RelayPeerToken var22 = (RelayProtocol.RelayPeerToken)var5.remove(var20);
               var6.remove(var20);
               var7.remove(var20);
               var8.remove(var20);
               if (var22 != null && var5.isEmpty()) {
                  this.connectRelay(var1, AnyDeskRelay.RelaySessionState.ONLINE, var3, 0L, var21 + "");
               }
            } else {
               if (var11 == 0 && var10.type() == 3) {
                  throw new IOException(text2);
               }

               if (var5.containsKey(var11) && var10.type() == 0) {
                  for (RelayProtocol.RelayFrameHeader var13 : var7.computeIfAbsent(var11, var0 -> new RelayProtocol.RelayStreamDemultiplexer())
                     .decodeFrames(var10.body())) {
                     int var14 = var13.body()[0] & 255;
                     if (var14 == 2) {
                        if (var13.body().length != 2) {
                           throw new IOException(INVALID_SESSION_TERMINATION);
                        }

                        var5.remove(var11);
                        var6.remove(var11);
                        var7.remove(var11);
                        var8.remove(var11);
                        if (var5.isEmpty()) {
                           this.connectRelay(var1, AnyDeskRelay.RelaySessionState.ONLINE, var3, 0L, (var13.body()[1] & 0xFF) + "");
                        }
                        break;
                     }

                     if (var14 == 0 && !var8.contains(var11)) {
                        int var15 = RelayProtocol.parseSessionRequest(var13.body());
                        RemoteDesktopError var16 = this.remoteDesktopError;
                        sendErrorFrame(var2, var11, var13.lane(), var15, var3, var16);
                        var8.add(var11);
                        String var17 = (String)var6.get(var11);
                        if (var16 == RemoteDesktopError.FREEZE) {
                           this.handleSession(
                              var1,
                              AnyDeskRelay.RelaySessionState.CONNECTING,
                              var3,
                              ((RelayProtocol.RelayPeerToken)var5.get(var11)).peerId(),
                              var17,
                              SESSION_NEGOTIATION_HELD
                           );
                        } else {
                           this.handleSession(
                              var1,
                              var16 == RemoteDesktopError.NONE
                                 ? AnyDeskRelay.RelaySessionState.APPROVED
                                 : AnyDeskRelay.RelaySessionState.SESSION_ERROR,
                              var3,
                              ((RelayProtocol.RelayPeerToken)var5.get(var11)).peerId(),
                              var17,
                              var16 == RemoteDesktopError.NONE ? text3 : var16.getText2()
                           );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private synchronized void handleSession(
      AnyDeskRelay.RelaySocketWorker var1, AnyDeskRelay.RelaySessionState var2, long var3, long var5, String var7, String var8
   ) {
      if (this.relaySocketWorker == var1 && !var1.enabled) {
         this.consumer.accept(new AnyDeskRelay.RelayPeerSession(var2, var3, var5, var7, var8));
      }
   }

   private synchronized void connectRelay(
      AnyDeskRelay.RelaySocketWorker var1, AnyDeskRelay.RelaySessionState var2, long var3, long var5, String var7
   ) {
      this.handleSession(var1, var2, var3, var5, null, var7);
   }

   public static SSLContext createSslContext() throws Exception {
      X509Certificate var0;
      try (InputStream var1 = AnyDeskRelay.class.getResourceAsStream(ASSETS_DIMASIK_ANYDESK)) {
         if (var1 == null) {
            throw new IOException(MISSING_ANYNET_ROOT);
         }

         var0 = (X509Certificate)CertificateFactory.getInstance(X_509).generateCertificate(var1);
      }

      var0.checkValidity();
      KeyStore var10 = KeyStore.getInstance(KeyStore.getDefaultType());
      var10.load(null, null);
      var10.setCertificateEntry(ANYNET_ROOT_CA, var0);
      TrustManagerFactory var2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
      var2.init(var10);
      final X509TrustManager var3 = (X509TrustManager)var2.getTrustManagers()[0];
      X509TrustManager var4 = new X509TrustManager() {
         public static final String UNEXPECTED_ANYNET_SERVICE = "Unexpected AnyNet service certificate";
         public static final String INVALID_ANYNET_SERVICE = "Invalid AnyNet service name";
         public static final String CN = "CN";
         public static final String ANYNET_RELAY = "AnyNet Relay";

         @Override
         public void checkClientTrusted(X509Certificate[] var1, String var2x) throws CertificateException {
            var3.checkClientTrusted(var1, var2x);
         }

         @Override
         public X509Certificate[] getAcceptedIssuers() {
            return var3.getAcceptedIssuers();
         }

         @Override
         public void checkServerTrusted(X509Certificate[] var1, String var2x) throws CertificateException {
            var3.checkServerTrusted(var1, var2x);

            try {
               boolean var3x = new LdapName(var1[0].getSubjectX500Principal().getName())
                  .getRdns()
                  .stream()
                  .anyMatch(var0x -> var0x.getType().equalsIgnoreCase(CN) && var0x.getValue().equals(ANYNET_RELAY));
               if (!var3x) {
                  throw new CertificateException(UNEXPECTED_ANYNET_SERVICE);
               }
            } catch (InvalidNameException var4x) {
               throw new CertificateException(INVALID_ANYNET_SERVICE, var4x);
            }
         }
      };
      final X509ExtendedKeyManager var5 = (X509ExtendedKeyManager)TlsKeyManager.createKeyManager().getKeyManagers()[0];
      X509ExtendedKeyManager var6 = new X509ExtendedKeyManager() {
         public static final String RSA = "RSA";
         public static final String EPHEMERAL = "ephemeral";

         @Override
         public String chooseEngineClientAlias(String[] var1, Principal[] var2x, SSLEngine var3x) {
            return this.parseHost(var1);
         }

         @Override
         public String chooseClientAlias(String[] var1, Principal[] var2x, Socket var3x) {
            return this.parseHost(var1);
         }

         public String parseHost(String[] var1) {
            return Arrays.asList(var1).contains(RSA) ? EPHEMERAL : null;
         }

         @Override
         public PrivateKey getPrivateKey(String var1) {
            return var5.getPrivateKey(var1);
         }

         @Override
         public String chooseServerAlias(String var1, Principal[] var2x, Socket var3x) {
            return null;
         }

         @Override
         public String[] getClientAliases(String var1, Principal[] var2x) {
            return var5.getClientAliases(var1, var2x);
         }

         @Override
         public String[] getServerAliases(String var1, Principal[] var2x) {
            return var5.getServerAliases(var1, var2x);
         }

         @Override
         public X509Certificate[] getCertificateChain(String var1) {
            return var5.getCertificateChain(var1);
         }
      };
      SSLContext var7 = SSLContext.getInstance(TLS);
      var7.init(new KeyManager[]{var6}, new TrustManager[]{var4}, null);
      return var7;
   }

   public void setError(RemoteDesktopError var1) {
      this.remoteDesktopError = Objects.requireNonNull(var1);
   }

   public synchronized void startWorker() {
      if (this.relaySocketWorker == null) {
         AnyDeskRelay.RelaySocketWorker var1 = new AnyDeskRelay.RelaySocketWorker();
         this.relaySocketWorker = var1;
         var1.thread = Thread.ofPlatform().daemon().name(DIMASIK_ANYDESK).unstarted(() -> this.runSession(var1));
         var1.thread.start();
      }
   }

   private static void writePacket(Socket var0, int var1, int var2, byte[] var3) throws IOException {
      var0.getOutputStream().write(RelayProtocol.encodePacket(var1, var2, var3));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void runSession(AnyDeskRelay.RelaySocketWorker var1) {
      boolean var21 = false /* VF: Semaphore variable */;

      label250: {
         label251: {
            try {
               var21 = true;
               this.handleSession(var1, AnyDeskRelay.RelaySessionState.STARTING, 0L, 0L, "", CREATING_FRESH_IDENTITY);
               SSLContext var2 = createSslContext();

               for (int var3 = 2; !var1.enabled; var3 = Math.min(30, var3 * 2)) {
                  label231: {
                     try {
                        this.connectLoop(var1, var2);
                        var3 = 2;
                        break label231;
                     } catch (Exception var35) {
                        if (!var1.enabled) {
                           this.handleSession(
                              var1,
                              AnyDeskRelay.RelaySessionState.DISCONNECTED,
                              0L,
                              0L,
                              "",
                              var35.getMessage() == null ? var35.getClass().getSimpleName() : var35.getMessage()
                           );
                           break label231;
                        }
                     } finally {
                        var1.closeSocket();
                     }

                     var21 = false;
                     break label250;
                  }

                  if (var1.enabled) {
                     var21 = false;
                     break label250;
                  }

                  Thread.sleep(var3 * TEXT_2);
               }

               var21 = false;
               break label250;
            } catch (InterruptedException var37) {
               Thread.currentThread().interrupt();
               var21 = false;
            } catch (Exception var38) {
               this.handleSession(var1, AnyDeskRelay.RelaySessionState.ERROR, 0L, 0L, "", var38.toString());
               var21 = false;
               break label251;
            } finally {
               if (var21) {
                  var1.closeSocket();
                  this.handleSession(var1, AnyDeskRelay.RelaySessionState.STOPPED, 0L, 0L, "", STOPPED5);
                  synchronized (this) {
                     if (this.relaySocketWorker == var1) {
                        this.relaySocketWorker = null;
                     }
                  }
               }
            }

            var1.closeSocket();
            this.handleSession(var1, AnyDeskRelay.RelaySessionState.STOPPED, 0L, 0L, "", STOPPED3);
            synchronized (this) {
               if (this.relaySocketWorker == var1) {
                  this.relaySocketWorker = null;
               }

               return;
            }
         }

         var1.closeSocket();
         this.handleSession(var1, AnyDeskRelay.RelaySessionState.STOPPED, 0L, 0L, "", STOPPED4);
         synchronized (this) {
            if (this.relaySocketWorker == var1) {
               this.relaySocketWorker = null;
            }

            return;
         }
      }

      var1.closeSocket();
      this.handleSession(var1, AnyDeskRelay.RelaySessionState.STOPPED, 0L, 0L, "", STOPPED2);
      synchronized (this) {
         if (this.relaySocketWorker == var1) {
            this.relaySocketWorker = null;
         }
      }
   }

   public static void sendErrorFrame(Socket var0, int var1, int var2, int var3, long var4, RemoteDesktopError var6) throws IOException {
      Objects.requireNonNull(var6);
      if (var6 != RemoteDesktopError.FREEZE) {
         sendPacket(var0, var1, var2, RelayProtocol.buildTestPacket(var3, var4));
         if (var6 != RemoteDesktopError.NONE) {
            sendPacket(var0, var1, 3, new byte[]{2, (byte)var6.getCount()});
         } else {
            sendPacket(var0, var1, 3, new byte[]{24, 0, 0, 0, 0, 0});
            sendPacket(var0, var1, 3, new byte[]{5});

            for (int var10 : RelayProtocol.counts) {
               sendPacket(var0, var1, 0, new RelayProtocol.RelayPacketWriter().writeLongBytes(TEXT_5, 1).writeLongBytes(var10, 4).writeLongBytes(0L, 4).toByteArray());
            }

            sendPacket(var0, var1, 3, new byte[]{8, 0, 0});
         }
      }
   }

   @Override
   public synchronized void close() {
      AnyDeskRelay.RelaySocketWorker var1 = this.relaySocketWorker;
      this.relaySocketWorker = null;
      if (var1 != null) {
         var1.stop();
      }
   }

   private void connectLoop(AnyDeskRelay.RelaySocketWorker var1, SSLContext var2) throws Exception {
      String var3 = BOOT_01_NET2;
      HashSet var4 = new HashSet();

      for (int var5 = 0; var5 < 3 && !var1.enabled; var5++) {
         if (!var4.add(var3)) {
            throw new IOException(RELAY_REDIRECT_LOOP);
         }

         try (Socket var6 = new Socket()) {
            var1.setSocket(var6);
            var6.connect(new InetSocketAddress(var3, 443), 8000);

            try (SSLSocket var7 = (SSLSocket)var2.getSocketFactory().createSocket(var6, var3, 443, true)) {
               var1.setSocket(var7);
               var7.setEnabledProtocols(new String[]{TLSV1_2});
               var7.setSoTimeout(8000);
               var7.startHandshake();
               RelayProtocol.RelayFrame var8 = readFrame(var7, false);
               if (var8.channel() != 0 || var8.type() != 0) {
                  throw new IOException(EXPECTED_RELAY_VERSION);
               }

               writePacket(var7, 0, 1, RelayProtocol.buildHandshake(RelayProtocol.parsePacket2(var8.body())));
               RelayProtocol.RelayFrame var9 = readFrame(var7, false);
               if (var9.channel() != 0) {
                  throw new IOException(INVALID_REGISTRATION_CHANNEL);
               }

               if (var9.type() != 3) {
                  if (var9.type() != 2) {
                     throw new IOException(EXPECTED_RELAY_ACKNOWLEDGEMENT);
                  }

                  long var10 = RelayProtocol.parsePacket(var9.body());
                  this.connectRelay(var1, AnyDeskRelay.RelaySessionState.ONLINE, var10, 0L, text);
                  this.runSession(var1, var7, var10);
                  return;
               }

               var3 = RelayProtocol.parseHandshake(var9.body());
            }
         } finally {
            var1.closeSocket();
         }
      }

      if (!var1.enabled) {
         throw new IOException(RELAY_REDIRECT_LIMIT);
      }
   }

   public enum RelaySessionState {
      STARTING,
      ONLINE,
      APPROVED,
      SESSION_ERROR,
      DISCONNECTED,
      ERROR,
      STOPPED,
      CONNECTING;
   }

   private static final class RelaySocketWorker {
      public volatile boolean enabled;
      public Thread thread;
      public Socket socket;
      public static final String STOPPED = "Stopped";

      public synchronized void closeSocket() {
         if (this.socket != null) {
            try {
               this.socket.close();
            } catch (IOException var2) {
            }

            this.socket = null;
         }
      }

      public synchronized void setSocket(Socket var1) throws IOException {
         if (this.enabled) {
            var1.close();
            throw new IOException(STOPPED);
         }

         this.socket = var1;
      }

      public synchronized void stop() {
         this.enabled = true;
         this.closeSocket();
         if (this.thread != null) {
            this.thread.interrupt();
         }
      }

      public RelaySocketWorker() {
      }
   }

   public record RelayPeerSession(AnyDeskRelay.RelaySessionState state, long clientId, long peerId, String peerIp, String detail) {
   }
}
