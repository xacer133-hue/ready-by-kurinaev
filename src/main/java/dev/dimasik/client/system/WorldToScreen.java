package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class WorldToScreen implements MinecraftAccess {
   private static final Matrix4f matrix = new Matrix4f();
   private static final Matrix4f matrix2 = new Matrix4f();
   private static boolean enabled;
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = -1.0F;
   private static final float TEXT_4 = -1.0F;
   private static final float TEXT_5 = -0.15F;
   private static final float TEXT_6 = -0.15F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static Vector2f worldToScreen(Vec3 var0, boolean var1) {
      try {
         if (enabled && mc.gameRenderer != null) {
            Vec3 var2 = var0.subtract(mc.gameRenderer.mainCamera().position());
            Vector4f var3 = new Vector4f((float)var2.x, (float)var2.y, (float)var2.z, 1.0F);
            var3.mul(matrix);
            var3.mul(matrix2);
            if (var3.w <= 0.0F) {
               if (var1) {
                  return null;
               }

               Vector4f var4 = new Vector4f((float)var2.x, (float)var2.y, (float)var2.z, 1.0F);
               var4.mul(matrix);
               if (var4.z > TEXT_5) {
                  var4.z = TEXT_6;
               }

               var4.w = 1.0F;
               var4.mul(matrix2);
               if (var4.w <= 0.0F) {
                  return null;
               }

               var3 = var4;
            }

            float var9 = var3.x / var3.w;
            float var5 = var3.y / var3.w;
            if (!var1 || !(Math.abs(var9) > 1.0F) && !(Math.abs(var5) > 1.0F)) {
               int var6 = mc.getWindow().getScreenWidth();
               int var7 = mc.getWindow().getScreenHeight();
               return new Vector2f((var9 + 1.0F) / 2.0F * var6, (1.0F - var5) / 2.0F * var7);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } catch (Exception var8) {
         return null;
      }
   }

   @Generated
   private WorldToScreen() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static Vector2f toScreen(Vec3 var0) {
      return worldToScreen(var0, true);
   }

   public static Matrix4f getMatrix() {
      return enabled ? new Matrix4f(matrix) : null;
   }

   public static void renderQuad(float var0, float var1, float var2, float var3, float var4) {
      float var5 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var2;
      float var6 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var3;
      float var7 = TEXT_3 + var0 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var8 = 1.0F - var1 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var6;
      float var9 = var7 + var5 / 2.0F;
      float var10 = var8 + var6 / 2.0F;
      RenderContext.getMatrix().translate(var9, var10, 0.0F);
      RenderContext.getMatrix().scale(var4, var4, 1.0F);
      RenderContext.getMatrix().translate(-var9, -var10, 0.0F);
   }

   public static Vector2f toGuiCoords(double var0, double var2) {
      return new Vector2f((float)(var0 * mc.getWindow().getGuiScale()), (float)(var2 * mc.getWindow().getGuiScale()));
   }

   public static void project(float var0, float var1, float var2, float var3, float var4) {
      float var5 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var2;
      float var6 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var3;
      float var7 = TEXT_4 + var0 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var8 = 1.0F - var1 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var6;
      float var9 = var7 + var5 / 2.0F;
      float var10 = var8 + var6 / 2.0F;
      RenderContext.getMatrix().translate(var9, var10, 0.0F);
      RenderContext.getMatrix().scale(1.0F / var4, 1.0F / var4, 1.0F);
      RenderContext.getMatrix().translate(-var9, -var10, 0.0F);
   }

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      if (var0 != null && var1 != null) {
         matrix.set(var0);
         matrix2.set(var1);
         enabled = true;
      } else {
         enabled = false;
      }
   }

   public static Vector2f toNormalizedScreen(Vec3 var0, boolean var1) {
      Vector2f var2 = worldToScreen(var0, var1);
      if (var2 == null) {
         return null;
      }

      int var3 = Math.max(mc.getWindow().getScreenWidth(), 1);
      int var4 = Math.max(mc.getWindow().getScreenHeight(), 1);
      return new Vector2f(var2.x / var3, 1.0F - var2.y / var4);
   }

   public static boolean isPointInRect(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 <= var4 + var8 && var2 >= var6 && var2 <= var6 + var10;
   }

   public static Matrix4f getMatrix2() {
      return enabled ? new Matrix4f(matrix2) : null;
   }

   public static Vector2f toScreenSpace(float var0, float var1) {
      float var2 = mc.getWindow().getScreenWidth();
      float var3 = mc.getWindow().getScreenHeight();
      Vector4f var4 = new Vector4f(var0 * 2.0F / var2 - 1.0F, 1.0F - var1 * 2.0F / var3, 0.0F, 1.0F);
      RenderContext.getMatrix().transform(var4);
      return new Vector2f((var4.x + 1.0F) * var2 * TEXT_1, (1.0F - var4.y) * var3 * TEXT_2);
   }
}
