package dev.dimasik.client.system;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public final class RelayProtocol {
   public static final int TEXT_3 = 1048576;
   public static final int[] counts = new int[]{1, 2, 3, 4, 7, 9, 10, 11, 12, 13, 14, 15};
   private static final int TEXT_4 = 65535;
   private static final int TEXT_5 = 65535;
   private static final String INVALID_RELAY_FRAME = "Invalid relay frame";
   private static final String NO_SUPPORTED_RELAY = "No supported relay version";
   private static final long TEXT_6 = 6L;
   private static final long TEXT_7 = 5L;
   private static final String UNSUPPORTED_ACK_REVISION = "Unsupported ACK revision";
   private static final String UNKNOWN_ACK_FLAGS = "Unknown ACK flags";
   private static final long TEXT_8 = 6L;
   private static final long TEXT_9 = 16L;
   private static final long TEXT_10 = 6L;
   private static final long TEXT_11 = 16L;
   private static final long TEXT_12 = 8L;
   private static final String RELAY_DID_NOT = "Relay did not assign an ID";
   private static final String UNSUPPORTED_RELAY_TERMINAL = "Unsupported relay terminal revision";
   private static final String NET_ANYDESK_COM = ".net.anydesk.com";
   private static final String UNSUPPORTED_INCOMING_REQUEST = "Unsupported incoming request revision";
   private static final long TEXT_13 = 7L;
   private static final long TEXT_14 = 8L;
   private static final long TEXT_15 = 8L;
   private static final String EXPECTED_SESSION_REQUEST = "Expected session request";
   private static final String INVALID_EXCLUDED_VERSION = "Invalid excluded version count";
   private static final long TEXT_16 = 2L;
   private static final long TEXT_17 = 2L;
   private static final long TEXT_18 = 2L;
   private static final long TEXT_19 = 10L;
   private static final long TEXT_20 = 8L;
   private static final long TEXT_21 = 6L;
   private static final String NO_SUPPORTED_SESSION = "No supported session version";
   private static final String PYTHON_TRANSPORT_TEST = "Python transport test";
   private static final String NO_SCREEN_INPUT = "No screen or input access";
   private static final long TEXT_22 = 2L;
   private static final long TEXT_23 = 6L;
   private static final long TEXT_24 = 5L;
   private static final int TEXT_25 = 60000;
   private static final String INVALID_OUTGOING_STREAM = "Invalid outgoing stream message";

   public static byte[] encodePacket(int var0, byte[] var1) {
      if (var0 >= 0 && var0 <= 10 && var1.length != 0 && var1.length <= TEXT_25) {
         byte[] var2 = new RelayProtocol.RelayPacketWriter().writeVarInt(var1.length).writeBytes(var1).toByteArray();
         byte[] var3 = new RelayProtocol.RelayPacketWriter().writeLongBytes(var0, 1).writeVarInt(var2.length).writeBytes(var2).toByteArray();
         return new RelayProtocol.RelayPacketWriter().writeVarInt(var3.length).writeBytes(var3).toByteArray();
      } else {
         throw new IllegalArgumentException(INVALID_OUTGOING_STREAM);
      }
   }

   public static int parsePacket2(byte[] var0) throws IOException {
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      int var2 = var1.readUnsignedShort();
      int var3 = var1.readUnsignedShort();
      int var4 = var1.readUnsignedShort();
      HashSet var5 = new HashSet();

      for (int var6 = 0; var6 < var4; var6++) {
         var5.add(var1.readUnsignedShort());
      }

      var1.verifyEndOfStream();

      for (int var9 : new int[]{3, 2}) {
         if (var2 <= var9 && var9 <= var3 && !var5.contains(var9)) {
            return var9;
         }
      }

      throw new IOException(NO_SUPPORTED_RELAY);
   }

   public static String parseHandshake(byte[] var0) throws IOException {
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      if (var1.readUnsignedByte() != 1) {
         throw new IOException(UNSUPPORTED_RELAY_TERMINAL);
      }

      int var2 = var1.readUnsignedByte();
      var1.readInt32();
      String var3 = null;
      int var4 = var1.readUnsignedByte();

      for (int var5 = 0; var5 < var4; var5++) {
         var1.readBytes(var1.readUnsignedByte());
         int var6 = var1.readUnsignedByte();

         for (int var7 = 0; var7 < var6; var7++) {
            var1.readInt32();
            String var8 = new String(var1.readBytes(var1.readUnsignedByte()), StandardCharsets.US_ASCII);
            int var9 = var1.readUnsignedByte();

            for (int var10 = 0; var10 < var9; var10++) {
               int var11 = var1.readUnsignedShort();
               if (var3 == null && var11 == 443 && var8.endsWith(NET_ANYDESK_COM)) {
                  var3 = var8;
               }
            }
         }
      }

      var1.verifyEndOfStream();
      if (var3 == null) {
         throw new IOException(var2 + "");
      } else {
         return var3;
      }
   }

   public static long parsePacket(byte[] var0) throws IOException {
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      if (var1.readUnsignedByte() != 0) {
         throw new IOException(UNSUPPORTED_ACK_REVISION);
      }

      int var2 = var1.readUnsignedShort();
      if ((var2 & -256) != 0) {
         throw new IOException(UNKNOWN_ACK_FLAGS);
      }

      long var3 = 0L;
      if ((var2 & 1) != 0) {
         var3 = var1.readInt32();
         var1.skipBytes();
      }

      if ((var2 & 2) != 0) {
         var1.readBytes(TEXT_8);
      }

      if ((var2 & 4) != 0) {
         var1.readUnsignedByte();
         var1.skipBytes();
         var1.readBytes(TEXT_9);
      }

      if ((var2 & 8) != 0) {
         var1.readBytes(TEXT_10);
      }

      if ((var2 & 16) != 0) {
         var1.readBytes(var1.readUnsignedByte());
      }

      if ((var2 & 32) != 0) {
         var1.readBytes(var1.readInt32() * TEXT_11);
      }

      if ((var2 & 64) != 0) {
         var1.readBytes(var1.readUnsignedByte() * TEXT_12);
      }

      if ((var2 & 128) != 0) {
         var1.skipBytes();
      }

      var1.verifyEndOfStream();
      if (var3 == 0L) {
         throw new IOException(RELAY_DID_NOT);
      } else {
         return var3;
      }
   }

   public static byte[] buildTestPacket(int var0, long var1) {
      return new RelayProtocol.RelayPacketWriter()
         .writeLongBytes(1L, 1)
         .writeLongBytes(var0, 4)
         .writeLongBytes(var1, 4)
         .writeBytes2(PYTHON_TRANSPORT_TEST.getBytes(StandardCharsets.UTF_8))
         .writeBytes2(NO_SCREEN_INPUT.getBytes(StandardCharsets.UTF_8))
         .writeLongBytes(0L, 1)
         .writeLongBytes(0L, 8)
         .writeLongBytes(0L, 2)
         .writeLongBytes(TEXT_22, 4)
         .writeLongBytes(TEXT_23, 2)
         .writeLongBytes(0L, 2)
         .writeLongBytes(TEXT_24, 2)
         .toByteArray();
   }

   public static byte[] buildHandshake(int var0) {
      return new RelayProtocol.RelayPacketWriter()
         .writeLongBytes(0L, 1)
         .writeLongBytes(var0, 2)
         .writeLongBytes(TEXT_6, 2)
         .writeLongBytes(0L, 2)
         .writeLongBytes(TEXT_7, 2)
         .writeLongBytes(0L, 2)
         .writeLongBytes(1L, 2)
         .toByteArray();
   }

   public static int parseSessionRequest(byte[] var0) throws IOException {
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      if (var1.readUnsignedByte() != 0) {
         throw new IOException(EXPECTED_SESSION_REQUEST);
      }

      long var2 = var1.readInt32();
      var1.readInt32();
      var1.skipBytes();
      var1.skipBytes();
      if (var1.readUnsignedByte() != 0) {
         var1.skipBytes();
      }

      long var4 = 1L;
      HashSet var6 = new HashSet();
      if (var1.remaining() > 0) {
         var4 = var1.readInt32();
         long var7 = var1.readInt32();
         if (var7 > var1.remaining() / 4) {
            throw new IOException(INVALID_EXCLUDED_VERSION);
         }

         for (long var9 = 0L; var9 < var7; var9++) {
            var6.add(var1.readInt32());
         }

         if (var2 <= TEXT_16 && var4 >= TEXT_17 && !var6.contains(TEXT_18)) {
            var1.readUnsignedByte();
         }

         if (var1.remaining() > 0) {
            var1.readBytes(TEXT_19);
         }

         if (var1.remaining() > 0) {
            var1.skipBytes();
            var1.readBytes(TEXT_20);
         }

         long var12 = var1.remaining() > 0 ? var1.readInt32() : 0L;
         if ((var12 & 1L) != 0L) {
            var1.readBytes(TEXT_21);
         }
      }

      for (int var11 = 4; var11 >= 1; var11--) {
         if (var2 <= var11 && var11 <= var4 && !var6.contains((long)var11)) {
            return var11;
         }
      }

      throw new IOException(NO_SUPPORTED_SESSION);
   }

   public static byte[] encodePacket(int var0, int var1, byte[] var2) {
      if (var0 >= 0 && var0 < TEXT_4 && var2.length + 3 < TEXT_5) {
         return new RelayProtocol.RelayPacketWriter().writeLongBytes(var2.length + 3, 2).writeLongBytes(var0, 2).writeLongBytes(var1, 1).writeBytes(var2).toByteArray();
      } else {
         throw new IllegalArgumentException(INVALID_RELAY_FRAME);
      }
   }

   public static byte[] encodePacket(long var0, int var2) {
      return new RelayProtocol.RelayPacketWriter().writeLongBytes(0L, 1).writeLongBytes(var0, 4).writeLongBytes(1L, 1).writeLongBytes(var2, 2).writeLongBytes(0L, 4).toByteArray();
   }

   public static RelayProtocol.RelayPeerToken decodePeerToken(byte[] var0) throws IOException {
      RelayProtocol.RelayPacketReader var1 = new RelayProtocol.RelayPacketReader(var0);
      if (var1.readUnsignedByte() != 0) {
         throw new IOException(UNSUPPORTED_INCOMING_REQUEST);
      }

      long var2 = var1.readInt32();
      int var4 = var1.readUnsignedByte();
      long var5 = var1.readInt32();
      var1.readUnsignedShort();
      var1.readBytes(var1.readInt32() * TEXT_13);
      if ((var4 & 8) != 0) {
         var1.readBytes(TEXT_14);
      }

      if ((var4 & 16) != 0) {
         var1.readBytes(TEXT_15);
      }

      var1.verifyEndOfStream();
      return new RelayProtocol.RelayPeerToken(var2, var5);
   }

   static final class StreamFrameDecoder {
      public byte[] values = new byte[0];
      public static final long TEXT_1 = 1048576L;
      public static final String STREAM_BUFFER_LIMIT = "Stream buffer limit";
      public static final String VARINT32_OVERFLOW = "Varint32 overflow";
      public static final long TEXT_2 = 1048576L;
      public static final String INVALID_STREAM_RECORD = "Invalid stream record length";

      public StreamFrameDecoder() {
      }

      public List<byte[]> append(byte[] var1) throws IOException {
         if ((long)this.values.length + var1.length > TEXT_1) {
            throw new IOException(STREAM_BUFFER_LIMIT);
         }

         byte[] var2 = Arrays.copyOf(this.values, this.values.length + var1.length);
         System.arraycopy(var1, 0, var2, this.values.length, var1.length);
         ArrayList var3 = new ArrayList();
         int var4 = 0;

         label50:
         while (var4 < var2.length) {
            int var5 = var4;
            long var6 = 0L;
            boolean var8 = false;
            int var9 = 0;

            while (true) {
               if (var9 < 5 && var5 < var2.length) {
                  int var10 = var2[var5++] & 255;
                  if (var9 == 4 && var10 > 15) {
                     throw new IOException(VARINT32_OVERFLOW);
                  }

                  var6 |= (long)(var10 & 127) << var9 * 7;
                  if (var10 >= 128) {
                     var9++;
                     continue;
                  }

                  var8 = true;
               }

               if (var8) {
                  if (var6 < 1L || var6 > TEXT_2) {
                     throw new IOException(INVALID_STREAM_RECORD);
                  }

                  if (var6 <= var2.length - var5) {
                     var3.add(Arrays.copyOfRange(var2, var5, var5 + (int)var6));
                     var4 = var5 + (int)var6;
                     break;
                  }
               }
               break label50;
            }
         }

         this.values = Arrays.copyOfRange(var2, var4, var2.length);
         return var3;
      }
   }

   static final class RelayPacketReader {
      public final byte[] values2;
      public int count;
      public static final String TRUNCATED_PACKET = "Truncated packet";
      public static final String TRUNCATED_PACKET2 = "Truncated packet";
      public static final String VARINT32_OVERFLOW2 = "Varint32 overflow";
      public static final String UNTERMINATED_VARINT = "Unterminated varint";
      public static final String UNEXPECTED_TRAILING_DATA = "Unexpected trailing data";

      public byte[] readBytes(long var1) throws IOException {
         if (var1 >= 0L && var1 <= this.remaining()) {
            byte[] var3 = Arrays.copyOfRange(this.values2, this.count, this.count + (int)var1);
            this.count += (int)var1;
            return var3;
         } else {
            throw new IOException(TRUNCATED_PACKET);
         }
      }

      public RelayPacketReader(byte[] var1) {
         this.values2 = var1;
      }

      public long readInt32() throws IOException {
         return (long)this.readUnsignedShort() << 16 | this.readUnsignedShort();
      }

      public int readUnsignedByte() throws IOException {
         if (this.remaining() == 0) {
            throw new IOException(TRUNCATED_PACKET2);
         } else {
            return this.values2[this.count++] & 0xFF;
         }
      }

      public int readUnsignedShort() throws IOException {
         return this.readUnsignedByte() << 8 | this.readUnsignedByte();
      }

      public void verifyEndOfStream() throws IOException {
         if (this.remaining() != 0) {
            throw new IOException(UNEXPECTED_TRAILING_DATA);
         }
      }

      public int remaining() {
         return this.values2.length - this.count;
      }

      public long readVarInt() throws IOException {
         long var1 = 0L;

         for (int var3 = 0; var3 < 5; var3++) {
            int var4 = this.readUnsignedByte();
            if (var3 == 4 && var4 > 15) {
               throw new IOException(VARINT32_OVERFLOW2);
            }

            var1 |= (long)(var4 & 127) << 7 * var3;
            if (var4 < 128) {
               return var1;
            }
         }

         throw new IOException(UNTERMINATED_VARINT);
      }

      public void skipBytes() throws IOException {
         this.readBytes(this.readInt32());
      }
   }

   static final class RelayStreamDemultiplexer {
      public final RelayProtocol.StreamFrameDecoder streamFrameDecoder = new RelayProtocol.StreamFrameDecoder();
      public final Map<Integer, RelayProtocol.StreamFrameDecoder> map = new HashMap<>();
      public static final String UNSUPPORTED_STREAM_LANE = "Unsupported stream lane";

      public RelayStreamDemultiplexer() {
      }

      public List<RelayProtocol.RelayFrameHeader> decodeFrames(byte[] var1) throws IOException {
         ArrayList var2 = new ArrayList();

         for (byte[] var4 : this.streamFrameDecoder.append(var1)) {
            RelayProtocol.RelayPacketReader var5 = new RelayProtocol.RelayPacketReader(var4);

            while (var5.remaining() > 0) {
               int var6 = var5.readUnsignedByte();
               if (var6 > 10) {
                  throw new IOException(UNSUPPORTED_STREAM_LANE);
               }

               byte[] var7 = var5.readBytes(var5.readVarInt());

               for (byte[] var9 : this.map.computeIfAbsent(var6, var0 -> new RelayProtocol.StreamFrameDecoder()).append(var7)) {
                  var2.add(new RelayProtocol.RelayFrameHeader(var6, var9));
               }
            }
         }

         return var2;
      }
   }

   record RelayFrame(int channel, int type, byte[] body) {
   }

   record RelayFrameHeader(int lane, byte[] body) {
   }

   record RelayPeerToken(long token, long peerId) {
   }

   static final class RelayPacketWriter {
      public final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

      public RelayProtocol.RelayPacketWriter writeBytes(byte[] var1) {
         this.byteArrayOutputStream.writeBytes(var1);
         return this;
      }

      public RelayProtocol.RelayPacketWriter writeBytes2(byte[] var1) {
         return this.writeLongBytes(var1.length, 4).writeBytes(var1);
      }

      public byte[] toByteArray() {
         return this.byteArrayOutputStream.toByteArray();
      }

      public RelayProtocol.RelayPacketWriter writeLongBytes(long var1, int var3) {
         for (int var4 = var3 - 1; var4 >= 0; var4--) {
            this.byteArrayOutputStream.write((int)(var1 >>> 8 * var4));
         }

         return this;
      }

      public RelayProtocol.RelayPacketWriter writeVarInt(int var1) {
         while (var1 >= 128) {
            this.byteArrayOutputStream.write(var1 & 127 | 128);
            var1 >>>= 7;
         }

         this.byteArrayOutputStream.write(var1);
         return this;
      }

      public RelayPacketWriter() {
      }
   }
}
