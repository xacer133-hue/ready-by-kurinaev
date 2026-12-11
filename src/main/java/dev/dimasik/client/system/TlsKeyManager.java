package dev.dimasik.client.system;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HexFormat;
import javax.net.ssl.KeyManagerFactory;

public final class TlsKeyManager {
   private static final byte[] values = HexFormat.of().parseHex(TlsKeyManager.TEXT_4);
   private static final String RSA = "RSA";
   private static final String TEXT_1 = "0603550403";
   private static final String ANYDESK_CLIENT = "AnyDesk Client";
   private static final long TEXT_2 = 60L;
   private static final long TEXT_3 = 31536000L;
   private static final String SHA256WITHRSA = "SHA256withRSA";
   private static final String X_509 = "X.509";
   private static final String PKCS12 = "PKCS12";
   private static final String EPHEMERAL = "ephemeral";
   private static final String YYYYMMDDHHMMSS_Z = "yyyyMMddHHmmss'Z'";
   private static final String TEXT_4 = "300d06092a864886f70d01010b0500";

   private TlsKeyManager() {
   }

   private static byte[] formatTimestamp(Instant var0) {
      return buildHandshake(24, DateTimeFormatter.ofPattern(YYYYMMDDHHMMSS_Z).withZone(ZoneOffset.UTC).format(var0).getBytes(StandardCharsets.US_ASCII));
   }

   private static byte[] buildHandshake(int var0, byte[]... var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      for (byte[] var6 : var1) {
         var2.writeBytes(var6);
      }

      ByteArrayOutputStream var7 = new ByteArrayOutputStream();
      var7.write(var0);
      int var8 = var2.size();
      if (var8 < 128) {
         var7.write(var8);
      } else {
         int var9 = (32 - Integer.numberOfLeadingZeros(var8) + 7) / 8;
         var7.write(128 | var9);

         for (int var10 = var9 - 1; var10 >= 0; var10--) {
            var7.write(var8 >>> 8 * var10);
         }
      }

      var7.writeBytes(var2.toByteArray());
      return var7.toByteArray();
   }

   public static KeyManagerFactory createKeyManager() throws Exception {
      KeyPairGenerator var0 = KeyPairGenerator.getInstance(RSA);
      var0.initialize(2048);
      KeyPair var1 = var0.generateKeyPair();
      byte[] var2 = buildHandshake(48, buildHandshake(49, buildHandshake(48, HexFormat.of().parseHex(TEXT_1), buildHandshake(12, ANYDESK_CLIENT.getBytes(StandardCharsets.UTF_8)))));
      Instant var3 = Instant.now();
      byte[] var4 = buildHandshake(
         48,
         buildHandshake(160, buildHandshake(2, new byte[]{2})),
         buildHandshake(2, new BigInteger(159, new SecureRandom()).add(BigInteger.ONE).toByteArray()),
         values,
         var2,
         buildHandshake(48, formatTimestamp(var3.minusSeconds(TEXT_2)), formatTimestamp(var3.plusSeconds(TEXT_3))),
         var2,
         var1.getPublic().getEncoded()
      );
      Signature var5 = Signature.getInstance(SHA256WITHRSA);
      var5.initSign(var1.getPrivate());
      var5.update(var4);
      byte[] var6 = buildHandshake(48, var4, values, buildHandshake(3, new byte[]{0}, var5.sign()));
      X509Certificate var7 = (X509Certificate)CertificateFactory.getInstance(X_509).generateCertificate(new ByteArrayInputStream(var6));
      var7.checkValidity();
      var7.verify(var1.getPublic());
      KeyStore var8 = KeyStore.getInstance(PKCS12);
      var8.load(null, null);
      char[] var9 = new char[0];
      var8.setKeyEntry(EPHEMERAL, var1.getPrivate(), var9, new X509Certificate[]{var7});
      KeyManagerFactory var10 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
      var10.init(var8, var9);
      return var10;
   }
}
