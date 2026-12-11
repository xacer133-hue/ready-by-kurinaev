package dev.dimasik.client.system;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import lombok.Generated;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class RotationMath {
   private static final double amount = 180.0 / Math.PI;
   private static final double TEXT_1 = 90.0;
   private static final double amount2 = 180.0 / Math.PI;
   private static final double TEXT_2 = 20.0;
   private static final double TEXT_3 = 0.02F;
   private static final double TEXT_4 = 0.7;
   private static final double TEXT_5 = 0.8;
   private static final double TEXT_6 = 0.1;
   private static final double TEXT_7 = 3.0;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.5;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static double getFrameTime() {
      return MinecraftAccess.mc.getFps() > 0 ? 1.0 / MinecraftAccess.mc.getFps() : 1.0;
   }

   public static float lerpAngle(float var0, float var1, float var2) {
      return (float)(var0 + (var1 - var0) * Mth.clamp(getFrameTime() * var2, 0.0, 1.0));
   }

   @Generated
   private RotationMath() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static float randomGaussian(float var0, float var1) {
      SecureRandom var2 = new SecureRandom();
      double var3 = var2.nextDouble();
      double var5 = var2.nextDouble();
      double var7 = var2.nextGaussian() * TEXT_3;
      double var9 = Math.pow(var3, 1.0 + var2.nextDouble() * TEXT_4);
      double var11 = (var5 * TEXT_5 + TEXT_6) * (Math.log1p(var3 * TEXT_7) * TEXT_8 + TEXT_9);
      return (float)(var0 + (var1 - var0) * var9 * var11 + var7);
   }

   public static Vec3 lerp(Vec3 var0, Vec3 var1, float var2) {
      return new Vec3(Mth.lerp(var2, var0.x, var1.x), Mth.lerp(var2, var0.y, var1.y), Mth.lerp(var2, var0.z, var1.z));
   }

   public static Vec2 getRotationFromVec(Vec3 var0) {
      return getRotation(var0.x, var0.y, var0.z);
   }

   public static Vec3 lerpVector(Vec3 var0, Vec3 var1, float var2) {
      return new Vec3(
         lerpRotation((float)var0.x(), (float)var1.x(), var2), lerpRotation((float)var0.y(), (float)var1.y(), var2), lerpRotation((float)var0.z(), (float)var1.z(), var2)
      );
   }

   public static double getEntitySpeed(Entity var0) {
      double var1 = var0.getX() - var0.xo;
      double var3 = var0.getY() - var0.yo;
      double var5 = var0.getZ() - var0.zo;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return TEXT_2 * var7;
   }

   public static Vec3 clampToBox(Vec3 var0, AABB var1) {
      return new Vec3(Mth.clamp(var0.x(), var1.minX, var1.maxX), Mth.clamp(var0.y(), var1.minY, var1.maxY), Mth.clamp(var0.z(), var1.minZ, var1.maxZ));
   }

   public static double roundToStep(double var0, double var2) {
      double var4 = Math.round(var0 / var2) * var2;
      BigDecimal var6 = new BigDecimal(var4);
      var6 = var6.setScale(2, RoundingMode.HALF_UP);
      return var6.doubleValue();
   }

   public static float lerp(float var0, float var1, float var2) {
      return Mth.lerp(var2, var0, var1);
   }

   public static Vec2 getRotation(double var0, double var2, double var4) {
      double var6 = var0 - MinecraftAccess.mc.player.getX();
      double var8 = var2 - MinecraftAccess.mc.player.getEyeY();
      double var10 = var4 - MinecraftAccess.mc.player.getZ();
      double var12 = Mth.sqrt((float)(var6 * var6 + var10 * var10));
      float var14 = (float)(Mth.atan2(var10, var6) * amount - TEXT_1);
      float var15 = (float)(-Mth.atan2(var8, var12) * amount2);
      return new Vec2(var14, var15);
   }

   public static float lerpRotation(float var0, float var1, float var2) {
      return (1.0F - Mth.clamp((float)(getFrameTime() * var2), 0.0F, 1.0F)) * var0 + Mth.clamp((float)(getFrameTime() * var2), 0.0F, 1.0F) * var1;
   }
}
