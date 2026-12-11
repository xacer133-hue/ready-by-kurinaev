package dev.dimasik.client.system;

import java.awt.Color;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Mth;
import org.joml.Vector4f;

public final class ColorHelper {
   private static final long TEXT_1 = 10000L;
   private static final float TEXT_2 = 8.0F;
   private static final float TEXT_3 = 360.0F;
   private static final float TEXT_4 = 360.0F;
   private static final float TEXT_5 = 0.85F;
   private static final int TEXT_6 = -16777216;
   private static final float TEXT_7 = 16.0F;
   private static final float TEXT_8 = 360.0F;
   private static final int TEXT_9 = 16777215;
   private static final int TEXT_10 = 16777215;
   private static final long TEXT_11 = 10000L;
   private static final float TEXT_12 = 10000.0F;
   private static final float TEXT_13 = 0.5F;
   private static final float TEXT_14 = 0.5F;
   private static final double amount = Math.PI;
   private static final double TEXT_15 = 2.0;
   private static final long TEXT_16 = 360L;
   private static final float TEXT_17 = 180.0F;
   private static final float TEXT_18 = 255.0F;
   private static final float TEXT_19 = 255.0F;
   private static final float TEXT_20 = 255.0F;
   private static final float TEXT_21 = 1.5F;
   private static final float TEXT_22 = 255.0F;
   private static final float TEXT_23 = 255.0F;
   private static final float TEXT_24 = 255.0F;
   private static final float TEXT_25 = 255.0F;
   private static final float TEXT_26 = 255.0F;
   private static final float TEXT_27 = 255.0F;
   private static final float TEXT_28 = 255.0F;
   private static final float TEXT_29 = 255.0F;
   private static final float TEXT_30 = 255.0F;
   private static final float TEXT_31 = 255.0F;
   private static final float TEXT_32 = 255.0F;
   private static final float TEXT_33 = 255.0F;
   private static final float TEXT_34 = 255.0F;
   private static final float TEXT_35 = 255.0F;
   private static final float TEXT_36 = 255.0F;
   private static final float TEXT_37 = 255.0F;
   private static final int TEXT_38 = -16777216;
   private static final float TEXT_39 = 255.0F;
   private static final float TEXT_40 = 255.0F;
   private static final float TEXT_41 = 255.0F;
   private static final String TEXT_42 = "#";
   private static final String TEXT_43 = "0x";
   private static final String TEXT_44 = "0X";
   private static final double TEXT_45 = 255.0;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static Vector4f toVector4f(int var0) {
      float var1 = (var0 >> 24 & 0xFF) / TEXT_34;
      float var2 = (var0 >> 16 & 0xFF) / TEXT_35;
      float var3 = (var0 >> 8 & 0xFF) / TEXT_36;
      float var4 = (var0 & 0xFF) / TEXT_37;
      return new Vector4f(var2, var3, var4, var1);
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int getRainbowColor(int var0, int var1, int var2, int var3) {
      int var4 = (int)((System.currentTimeMillis() / var3 + var2) % TEXT_16);
      var4 = (var4 > 180 ? 360 - var4 : var4) + 180;
      int var5 = mixColors(var0, var1, Mth.clamp(var4 / TEXT_17 - 1.0F, 0.0F, 1.0F));
      float[] var6 = toFloatArray(var5);
      float[] var7 = Color.RGBtoHSB((int)(var6[0] * TEXT_18), (int)(var6[1] * TEXT_19), (int)(var6[2] * TEXT_20), null);
      var7[1] *= TEXT_21;
      var7[1] = Math.min(var7[1], 1.0F);
      return Color.HSBtoRGB(var7[0], var7[1], var7[2]);
   }

   public static float[] toFloatArray(int var0) {
      return new float[]{(var0 >> 16 & 0xFF) / TEXT_30, (var0 >> 8 & 0xFF) / TEXT_31, (var0 & 0xFF) / TEXT_32, (var0 >> 24 & 0xFF) / TEXT_33};
   }

   public static int lerpColor(int var0, int var1, float var2) {
      Vector4f var3 = toVector4f(var0).mul(TEXT_39);
      Vector4f var4 = toVector4f(var1).mul(TEXT_40);
      return packArgb(
         (int)RotationMath.lerp(var3.x, var4.x, var2),
         (int)RotationMath.lerp(var3.y, var4.y, var2),
         (int)RotationMath.lerp(var3.z, var4.z, var2),
         RotationMath.lerp(var3.w, var4.w, var2)
      );
   }

   @Generated
   private ColorHelper() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static int packArgb(int var0, int var1, int var2, double var3) {
      return (int)var3 << 24 | var0 << 16 | var1 << 8 | var2;
   }

   public static int getRainbowColor(int var0) {
      if (ThemeManager.isCustomThemeEnabled()) {
         float var1 = ((float)System.currentTimeMillis() / TEXT_2 + var0 * 16) % TEXT_3 / TEXT_4;
         if (var1 < 0.0F) {
            var1++;
         }

         return Color.HSBtoRGB(var1, TEXT_5, 1.0F) | TEXT_6;
      } else {
         return fadeColor(
            ThemeManager.getThemeColor(ThemeColor.MAIN),
            ThemeManager.getThemeColor(ThemeColor.MAIN_TWO),
            var0 * TEXT_7 / TEXT_8,
            255
         );
      }
   }

   public static int parseColor(String var0) {
      String var1 = var0.trim();
      if (var1.startsWith(TEXT_42)) {
         var1 = var1.substring(1);
      }

      if (var1.startsWith(TEXT_43) || var1.startsWith(TEXT_44)) {
         var1 = var1.substring(2);
      }

      if (var1.length() == 3 || var1.length() == 4) {
         char var2 = var1.charAt(0);
         char var3 = var1.charAt(1);
         char var4 = var1.charAt(2);
         char var5 = var1.length() == 4 ? var1.charAt(3) : 'F';
         var1 = "" + var2 + var2 + var3 + var3 + var4 + var4 + var5 + var5;
      }

      if (var1.length() == 6) {
         int var7 = Integer.parseInt(var1.substring(0, 2), 16);
         int var9 = Integer.parseInt(var1.substring(2, 4), 16);
         int var11 = Integer.parseInt(var1.substring(4, 6), 16);
         return packArgb(var7, var9, var11, TEXT_45);
      } else if (var1.length() == 8) {
         int var6 = Integer.parseInt(var1.substring(0, 2), 16);
         int var8 = Integer.parseInt(var1.substring(2, 4), 16);
         int var10 = Integer.parseInt(var1.substring(4, 6), 16);
         int var12 = Integer.parseInt(var1.substring(6, 8), 16);
         return packArgb(var6, var8, var10, var12);
      } else {
         throw new IllegalArgumentException(var0 + "");
      }
   }

   public static int withAlpha(int var0, float var1) {
      int var2 = Math.min(255, Math.max(0, (int)(var1 * TEXT_41)));
      return packArgb(getRed(var0), getGreen(var0), getBlue(var0), var2);
   }

   public static int fadeColor(int var0, int var1, float var2, int var3) {
      if ((var0 & TEXT_9) == (var1 & TEXT_10)) {
         return packArgb(getRed(var0), getGreen(var0), getBlue(var0), var3);
      }

      float var4 = ((float)(System.currentTimeMillis() % TEXT_11) / TEXT_12 + var2) % 1.0F;
      if (var4 < 0.0F) {
         var4++;
      }

      float var5 = TEXT_13 - TEXT_14 * (float)Math.cos(var4 * amount * TEXT_15);
      int var6 = mixColors(var0, var1, var5);
      return packArgb(getRed(var6), getGreen(var6), getBlue(var6), var3);
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int packRgb(int var0, int var1, int var2) {
      return TEXT_38 | var0 << 16 | var1 << 8 | var2;
   }

   public static Component toGradientText(String var0) {
      MutableComponent var1 = Component.empty();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         MutableComponent var4 = Component.literal(String.valueOf(var3)).setStyle(Style.EMPTY.withColor(new Color(getRainbowColor(var2)).getRGB()));
         var1.append(var4);
      }

      return var1;
   }

   public static int mixColors(int var0, int var1, float var2) {
      float[] var3 = toFloatArray(var0);
      float[] var4 = toFloatArray(var1);
      return packArgb(
         (int)RotationMath.lerp(var3[0] * TEXT_22, var4[0] * TEXT_23, var2),
         (int)RotationMath.lerp(var3[1] * TEXT_24, var4[1] * TEXT_25, var2),
         (int)RotationMath.lerp(var3[2] * TEXT_26, var4[2] * TEXT_27, var2),
         (int)RotationMath.lerp(var3[3] * TEXT_28, var4[3] * TEXT_29, var2)
      );
   }

   public static int scaleColor(int var0, float var1) {
      int var2 = (int)(getRed(var0) * var1);
      int var3 = (int)(getGreen(var0) * var1);
      int var4 = (int)(getBlue(var0) * var1);
      int var5 = (int)(getAlpha(var0) * var1);
      return packArgb(var2, var3, var4, var5);
   }
}
