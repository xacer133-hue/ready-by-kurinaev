package dev.dimasik.client.system;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AssetCipher {
   private static final byte[] values = new byte[]{72, 67, 85, 49};
   private static final byte TEXT_1 = 1;
   private static final int TEXT_2 = 12;
   private static final int TEXT_3 = 128;
   private static final int count = values.length + 1 + 12;
   private static final int count2 = count + 16;
   private static final byte[] values2 = AssetCipher.HASHERUTILS_MASTERKEY_V1.getBytes(StandardCharsets.UTF_8);
   private static final byte[] values3 = AssetCipher.HASHERUTILS_ASSET_V1.getBytes(StandardCharsets.UTF_8);
   private static final byte[] values4 = AssetCipher.HASHERUTILS_ASSETKEY_V1.getBytes(StandardCharsets.UTF_8);
   private static final byte[] values5 = Base64.getDecoder().decode(AssetCipher.TEXT_13);
   private static final String TEXT_4 = "scIej/F4xKYzCaLOJ8foi2JBh/56mLrb4WQwA45hBFI=";
   private static final String TEXT_5 = "cthckz58zUCvwpdZQNxDoOQXuwL2VEQy8c7wUakb4l8=";
   private static final String TEXT_6 = "+fnl0yJfvVY2VwTkHbslVEV+IU/y29RsQKALXWAf7gw=";
   private static final String R5L4XDIL4QFF67ZK = "R5l4XDIL4QfF67Zk";
   private static final String TEXT_7 = "lgL2fFflxSMBXvpzcX9Z6MJSTBwyzb2EUG9CXOB6rv3W0vkwi+sqNVTj";
   private static final SecureRandom secureRandom = new SecureRandom();
   private static final String ASSET = "asset";
   private static final String ASSET2 = "asset";
   private static final String PLAINTEXT = "plaintext";
   private static final String DATA_ALREADY_ENCRYPTED = "Data is already encrypted by HasherUtils";
   private static final String AES_GCM_NOPADDING = "AES/GCM/NoPadding";
   private static final String AES = "AES";
   private static final String ASSET3 = "asset";
   private static final String CONTAINER = "container";
   private static final String DATA_NOT_HASHERUTILS = "Data is not a HasherUtils container";
   private static final String ENCRYPTED_CONTAINER_TRUNCATED = "Encrypted container is truncated";
   private static final String AES_GCM_NOPADDING2 = "AES/GCM/NoPadding";
   private static final String AES2 = "AES";
   private static final String INPUT = "input";
   private static final String INPUT2 = "input";
   private static final String INPUT3 = "input";
   private static final String INPUT4 = "input";
   private static final String INPUT5 = "input";
   private static final String HMACSHA256 = "HmacSHA256";
   private static final String HMACSHA2562 = "HmacSHA256";
   private static final String HMACSHA2563 = "HmacSHA256";
   private static final String HMACSHA2564 = "HmacSHA256";
   private static final String R5L4XDIL4QFF67ZK2 = "R5l4XDIL4QfF67Zk";
   private static final String TEXT_8 = "lgL2fFflxSMBXvpzcX9Z6MJSTBwyzb2EUG9CXOB6rv3W0vkwi+sqNVTj";
   private static final String AES_GCM_NOPADDING3 = "AES/GCM/NoPadding";
   private static final String AES3 = "AES";
   private static final String TEXT_9 = "scIej/F4xKYzCaLOJ8foi2JBh/56mLrb4WQwA45hBFI=";
   private static final String TEXT_10 = "cthckz58zUCvwpdZQNxDoOQXuwL2VEQy8c7wUakb4l8=";
   private static final String TEXT_11 = "+fnl0yJfvVY2VwTkHbslVEV+IU/y29RsQKALXWAf7gw=";
   private static final String SHA_256 = "SHA-256";
   private static final String RESOURCECONTEXT = "resourceContext";
   private static final String TEXT_12 = "/";
   private static final String RESOURCECONTEXT_MUST_NOT = "resourceContext must not be empty";
   private static final String OUTPUT = "output";
   private static final String TMP = ".tmp";
   private static final String HASHERUTILS_MASTERKEY_V1 = "HasherUtils.MasterKey.v1";
   private static final String HASHERUTILS_ASSET_V1 = "HasherUtils.Asset.v1";
   private static final String HASHERUTILS_ASSETKEY_V1 = "HasherUtils.AssetKey.v1";
   private static final String TEXT_13 = "FrNjQZNRRPCHq8h+Kll0MgZNisPKPrfmYzzjEoL0s7I=";

   public static byte[] decrypt(InputStream var0, String var1) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(var0, INPUT2);
      return decrypt(var0.readAllBytes(), var1);
   }

   public static byte[] decrypt(byte[] var0) throws GeneralSecurityException {
      return encrypt(var0, ASSET2);
   }

   private static String normalizePath(String var0) {
      Objects.requireNonNull(var0, RESOURCECONTEXT);
      String var1 = var0.trim().replace('\\', '/');

      while (var1.startsWith(TEXT_12)) {
         var1 = var1.substring(1);
      }

      if (var1.isEmpty()) {
         throw new IllegalArgumentException(RESOURCECONTEXT_MUST_NOT);
      } else {
         return var1;
      }
   }

   public static byte[] decrypt(byte[] var0, String var1) throws GeneralSecurityException {
      Objects.requireNonNull(var0, CONTAINER);
      String var2 = normalizePath(var1);
      if (!hasValidHeader(var0)) {
         throw new IllegalArgumentException(DATA_NOT_HASHERUTILS);
      }

      if (var0.length < count2) {
         throw new IllegalArgumentException(ENCRYPTED_CONTAINER_TRUNCATED);
      }

      ByteBuffer var3 = ByteBuffer.wrap(var0);
      var3.position(values.length);
      byte var4 = var3.get();
      if (var4 != 1) {
         throw new IllegalArgumentException(var4 + "");
      }

      byte[] var5 = new byte[12];
      var3.get(var5);
      byte[] var6 = new byte[var3.remaining()];
      var3.get(var6);
      byte[] var7 = computeHmac(var2);

      try {
         Cipher var8 = Cipher.getInstance(AES_GCM_NOPADDING2);
         var8.init(2, new SecretKeySpec(var7, AES2), new GCMParameterSpec(128, var5));
         var8.updateAAD(buildPayload(var2));
         return var8.doFinal(var6);
      } finally {
         Arrays.fill(var7, (byte)0);
         Arrays.fill(var6, (byte)0);
      }
   }

   private static byte[] computeHmac(String var0) throws GeneralSecurityException {
      byte[] var1 = decryptKey();
      byte[] var2 = null;

      try {
         Mac var3 = Mac.getInstance(HMACSHA256);
         var3.init(new SecretKeySpec(values5, HMACSHA2562));
         var2 = var3.doFinal(var1);
         Mac var4 = Mac.getInstance(HMACSHA2563);
         var4.init(new SecretKeySpec(var2, HMACSHA2564));
         var4.update(values4);
         var4.update((byte)0);
         var4.update(var0.getBytes(StandardCharsets.UTF_8));
         var4.update((byte)1);
         return var4.doFinal();
      } finally {
         Arrays.fill(var1, (byte)0);
         if (var2 != null) {
            Arrays.fill(var2, (byte)0);
         }
      }
   }

   private AssetCipher() {
   }

   public static void encryptFile(Path var0, Path var1, String var2) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(var0, INPUT4);
      byte[] var3 = Files.readAllBytes(var0);

      try {
         writeFile(var1, encrypt(var3, var2));
      } finally {
         Arrays.fill(var3, (byte)0);
      }
   }

   public static byte[] decryptAsset(byte[] var0) throws GeneralSecurityException {
      return decrypt(var0, ASSET3);
   }

   private static byte[] buildPayload(String var0) {
      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);
      ByteBuffer var2 = ByteBuffer.allocate(values3.length + 1 + var1.length);
      var2.put(values3);
      var2.put((byte)0);
      var2.put(var1);
      return var2.array();
   }

   private static byte[] deriveKey() throws GeneralSecurityException {
      byte[] var0 = Base64.getDecoder().decode(TEXT_9);
      byte[] var1 = Base64.getDecoder().decode(TEXT_10);
      byte[] var2 = Base64.getDecoder().decode(TEXT_11);
      byte[] var3 = new byte[32];

      try {
         for (int var4 = 0; var4 < var3.length; var4++) {
            int var5 = Byte.toUnsignedInt(var0[var4]) ^ Byte.toUnsignedInt(var1[var4 * 7 + 3 & 31]);
            var5 = rotateBits(var5, var4 & 7);
            var5 ^= Byte.toUnsignedInt(var2[var4 * 11 + 5 & 31]);
            var5 ^= var4 * 29 + 93 & 0xFF;
            var3[var4] = (byte)var5;
         }

         return MessageDigest.getInstance(SHA_256).digest(var3);
      } finally {
         Arrays.fill(var0, (byte)0);
         Arrays.fill(var1, (byte)0);
         Arrays.fill(var2, (byte)0);
         Arrays.fill(var3, (byte)0);
      }
   }

   public static boolean hasValidHeader(byte[] var0) {
      if (var0 != null && var0.length >= values.length + 1) {
         for (int var1 = 0; var1 < values.length; var1++) {
            if (var0[var1] != values[var1]) {
               return false;
            }
         }

         return var0[values.length] == 1;
      } else {
         return false;
      }
   }

   private static void writeFile(Path var0, byte[] var1) throws IOException {
      Objects.requireNonNull(var0, OUTPUT);
      Path var2 = var0.toAbsolutePath().normalize();
      Path var3 = var2.getParent();
      if (var3 == null) {
         throw new IOException(var0 + "");
      }

      Files.createDirectories(var3);
      Path var4 = Files.createTempFile(var3, var2.getFileName().toString(), TMP);

      try {
         Files.write(var4, var1);

         try {
            Files.move(var4, var2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var9) {
            Files.move(var4, var2, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var4);
      }
   }

   private static int rotateBits(int var0, int var1) {
      var0 &= 255;
      var1 &= 7;
      return var1 == 0 ? var0 : (var0 << var1 | var0 >>> 8 - var1) & 0xFF;
   }

   public static InputStream decryptStream(InputStream var0, String var1) throws GeneralSecurityException, IOException {
      Objects.requireNonNull(var0, INPUT3);
      byte[] var2 = var0.readAllBytes();
      byte[] var3 = hasValidHeader(var2) ? decrypt(var2, var1) : var2;
      return new ByteArrayInputStream(var3);
   }

   public static void encryptFile2(Path var0, Path var1, String var2) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(var0, INPUT5);
      byte[] var3 = Files.readAllBytes(var0);
      byte[] var4 = null;

      try {
         var4 = decrypt(var3, var2);
         writeFile(var1, var4);
      } finally {
         Arrays.fill(var3, (byte)0);
         if (var4 != null) {
            Arrays.fill(var4, (byte)0);
         }
      }
   }

   private static byte[] decryptKey() throws GeneralSecurityException {
      byte[] var0 = deriveKey();
      byte[] var1 = Base64.getDecoder().decode(R5L4XDIL4QFF67ZK2);
      byte[] var2 = Base64.getDecoder().decode(TEXT_8);

      try {
         Cipher var3 = Cipher.getInstance(AES_GCM_NOPADDING3);
         var3.init(2, new SecretKeySpec(var0, AES3), new GCMParameterSpec(128, var1));
         var3.updateAAD(values2);
         return var3.doFinal(var2);
      } finally {
         Arrays.fill(var0, (byte)0);
         Arrays.fill(var1, (byte)0);
         Arrays.fill(var2, (byte)0);
      }
   }

   public static byte[] decryptStream2(InputStream var0, String var1) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(var0, INPUT);
      return encrypt(var0.readAllBytes(), var1);
   }

   public static byte[] encrypt(byte[] var0, String var1) throws GeneralSecurityException {
      Objects.requireNonNull(var0, PLAINTEXT);
      String var2 = normalizePath(var1);
      if (hasValidHeader(var0)) {
         throw new IllegalArgumentException(DATA_ALREADY_ENCRYPTED);
      }

      byte[] var3 = new byte[12];
      secureRandom.nextBytes(var3);
      byte[] var4 = computeHmac(var2);

      try {
         Cipher var5 = Cipher.getInstance(AES_GCM_NOPADDING);
         var5.init(1, new SecretKeySpec(var4, AES), new GCMParameterSpec(128, var3));
         var5.updateAAD(buildPayload(var2));
         byte[] var6 = var5.doFinal(var0);
         ByteBuffer var7 = ByteBuffer.allocate(count + var6.length);
         var7.put(values);
         var7.put((byte)1);
         var7.put(var3);
         var7.put(var6);
         return var7.array();
      } finally {
         Arrays.fill(var4, (byte)0);
      }
   }
}
