package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;

public class AuraRotation extends Rotation {
   private final Random random = new Random();
   private long time;
   private boolean enabled4 = true;
   private static final String DEFENSIV = "Дефенсив";
   private static final String DZHITTER = "Джиттер";
   private static final String DZHITTER2 = "Джиттер";
   private static final float TEXT_1 = -90.0F;
   private static final float TEXT_2 = 90.0F;
   private static final float TEXT_3 = 2.1F;
   private static final double TEXT_4 = 2.0;
   private static final double TEXT_5 = 0.1;
   private static final float TEXT_6 = 3.0F;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 0.05;
   private static final double TEXT_9 = 1.5;
   private static final double TEXT_10 = 0.5;
   private static final double TEXT_11 = 6.0;
   private static final float TEXT_12 = 90.0F;
   private static final float TEXT_13 = -90.0F;
   private static final float TEXT_14 = 90.0F;
   private static final double TEXT_15 = 90.0;
   private static final double TEXT_16 = 90.0;
   private static final double TEXT_17 = 90.0;
   private static final float TEXT_18 = 89.0F;
   private static final float TEXT_19 = 180.0F;
   private static final float TEXT_20 = 18.0F;
   private static final float TEXT_21 = 15.0F;
   private static final float TEXT_22 = -89.0F;
   private static final float TEXT_23 = 89.0F;
   private static final float TEXT_24 = -89.0F;
   private static final float TEXT_25 = 89.0F;
   private static final long TEXT_26 = 80L;
   private static final long TEXT_27 = 80L;
   private static final float TEXT_28 = -90.0F;
   private static final float TEXT_29 = 85.0F;
   private static final double TEXT_30 = 0.9;
   private static final double TEXT_31 = 0.5;
   private static final double TEXT_32 = 0.1;
   private static final double TEXT_33 = 90.0;
   private static final float TEXT_34 = 0.001F;
   private static final float TEXT_35 = 0.001F;
   private static final float TEXT_36 = -90.0F;
   private static final float TEXT_37 = 90.0F;

   private boolean canSee(LivingEntity var1) {
      if (var1 != null && mc.player != null && mc.level != null) {
         Vec3 var2 = mc.player.getEyePosition(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
         double var3 = var1.getX();
         double var5 = var1.getY();
         double var7 = var1.getZ();
         Vec3[] var9 = new Vec3[]{
            new Vec3(var3, var5 + var1.getBbHeight() * TEXT_30, var7),
            new Vec3(var3, var5 + var1.getBbHeight() * TEXT_31, var7),
            new Vec3(var3, var5 + var1.getBbHeight() * TEXT_32, var7)
         };

         for (Vec3 var13 : var9) {
            ClipContext var14 = new ClipContext(var2, var13, Block.COLLIDER, Fluid.NONE, mc.player);
            if (mc.level.clip(var14).getType() == Type.MISS) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private Aura getAura() {
      return DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura()
         : null;
   }

   @Override
   public Vector2f getRotationOffset() {
      Aura var1 = this.getAura();
      LivingEntity var2 = var1 != null ? var1.getEntity() : null;
      if (var1 != null && var2 != null && mc.player != null) {
         if (var1.getVidRotatsii().matchesOption(DEFENSIV)) {
            return this.computeRotation(var2);
         } else {
            return var1.getVidRotatsii().matchesOption(DZHITTER) ? this.computeRotation2(var2) : this.computeRotation(var1, var2);
         }
      } else {
         return super.getRotationOffset();
      }
   }

   private Vector2f computeRotation(Aura var1, LivingEntity var2) {
      Vec3 var3 = mc.player.getEyePosition();
      float var4 = var1.getPrediction().getValue();
      double var5 = var2.getX() + (var2.getX() - var2.xo) * var4;
      double var7 = var2.getZ() + (var2.getZ() - var2.zo) * var4;
      float var9 = TEXT_3;
      double var10 = (Math.sin((double)System.currentTimeMillis() / var9) + 1.0) / TEXT_4;
      double var12 = var2.getEyeHeight(var2.getPose()) * TEXT_5;
      double var14 = var2.getEyeHeight(var2.getPose()) * TEXT_6;
      double var16 = var2.getY() + var12 + (var14 - var12) * var10;
      var16 += (Math.random() - TEXT_7) * TEXT_8;
      if (!this.canSee(var2)) {
         double var18 = var3.distanceTo(var2.position());
         double var20 = Math.min(TEXT_9, Math.max(TEXT_10, var18 / TEXT_11));
         var16 = var2.getY() + var2.getBbHeight() + var20;
      }

      double var30 = var5 - var3.x;
      double var31 = var16 - var3.y;
      double var22 = var7 - var3.z;
      double var24 = Math.sqrt(var30 * var30 + var22 * var22);
      float var26 = mc.player.getYRot() + Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var22, var30)) - TEXT_12 - mc.player.getYRot());
      float var27 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var31, var24))), TEXT_13, TEXT_14);
      float[] var28 = this.computeAngleBounds(var26, var27, var2);
      return new Vector2f(var28[0], var28[1]);
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      Aura var3 = this.getAura();
      if (var3 != null && var3.getVidRotatsii().matchesOption(DZHITTER2)) {
         LivingEntity var4 = var3.getEntity();
         return this.computeStep(var1, var2, var4 != null && this.canSee(var4));
      } else {
         return this.quantizeRotation(var1, this.lerpAngle(var1.x, var2.x), Mth.clamp(var2.y, TEXT_1, TEXT_2));
      }
   }

   private float getOscillation() {
      long var1 = System.currentTimeMillis();
      if (this.time == 0L) {
         this.enabled4 = true;
         this.time = var1 + TEXT_26;
      } else if (var1 >= this.time) {
         this.enabled4 = !this.enabled4;
         this.time = var1 + TEXT_27;
      }

      return this.enabled4 ? TEXT_28 : TEXT_29;
   }

   private float[] computeAngleBounds(float var1, float var2, LivingEntity var3) {
      Vec3 var4 = mc.player.getEyePosition();
      AABB var5 = var3.getBoundingBox();
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      float var8 = Float.POSITIVE_INFINITY;
      float var9 = Float.NEGATIVE_INFINITY;

      for (double var13 : new double[]{var5.minX, var5.maxX}) {
         for (double var18 : new double[]{var5.minY, var5.maxY}) {
            for (double var23 : new double[]{var5.minZ, var5.maxZ}) {
               Vec3 var25 = new Vec3(var13, var18, var23).subtract(var4);
               float var26 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var25.z, var25.x)) - TEXT_33);
               float var27 = (float)(-Math.toDegrees(Math.atan2(var25.y, Math.sqrt(var25.x * var25.x + var25.z * var25.z))));
               var6 = Math.min(var6, var26);
               var7 = Math.max(var7, var26);
               var8 = Math.min(var8, var27);
               var9 = Math.max(var9, var27);
            }
         }
      }

      return new float[]{Mth.clamp(var1, var6, var7), Mth.clamp(var2, var8, var9)};
   }

   private Vector2f computeStep(Vector2f var1, Vector2f var2, boolean var3) {
      int var4 = this.random.nextInt(1) + 1;
      float var5 = Math.min(Math.max(Math.abs(Mth.wrapDegrees(var2.x - var1.x)), 1.0F), TEXT_19);
      float var7;
      if (var3) {
         float var6 = Math.max(Math.abs(Mth.wrapDegrees(var2.y - var1.y) - TEXT_20), TEXT_21 + var4);
         var7 = Mth.clamp(var1.y + (Mth.wrapDegrees(var2.y - var1.y) > 0.0F ? var6 : -var6), TEXT_22, TEXT_23);
      } else {
         float var9 = Math.max(Math.abs(var2.y - var1.y), 1.0F);
         var7 = Mth.clamp(var1.y + (var2.y > var1.y ? var9 : -var9), TEXT_24, TEXT_25);
      }

      float var8 = var1.x + (Mth.wrapDegrees(var2.x - var1.x) > 0.0F ? var5 : -var5);
      return new Vector2f(var8, var7);
   }

   private float lerpAngle(float var1, float var2) {
      return var1 + Mth.wrapDegrees(var2 - var1);
   }

   private Vector2f computeRotation2(LivingEntity var1) {
      float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      Vec3 var3 = mc.player.getEyePosition(var2);
      Vec3 var4 = var1.getPosition(var2);
      AABB var5 = var1.getBoundingBox();
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      float var8 = Float.POSITIVE_INFINITY;
      float var9 = Float.NEGATIVE_INFINITY;

      for (double var13 : new double[]{var5.minX, var5.maxX}) {
         for (double var18 : new double[]{var5.minY, var5.maxY}) {
            for (double var23 : new double[]{var5.minZ, var5.maxZ}) {
               Vec3 var25 = new Vec3(var13, var18, var23).subtract(var3);
               float var26 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var25.z, var25.x)) - TEXT_16);
               float var27 = (float)(-Math.toDegrees(Math.atan2(var25.y, Math.hypot(var25.x, var25.z))));
               var6 = Math.min(var6, var26);
               var7 = Math.max(var7, var26);
               var8 = Math.min(var8, var27);
               var9 = Math.max(var9, var27);
            }
         }
      }

      Vec3 var28 = var4.subtract(var3);
      float var29 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var28.z, var28.x)) - TEXT_17);
      float var31 = (float)(-Math.toDegrees(Math.atan2(var28.y, Math.hypot(var28.x, var28.z))));
      var29 = Mth.clamp(var29, var6, var7);
      var31 = Mth.clamp(var31, var8, var9);
      if (!this.canSee(var1)) {
         var31 = TEXT_18;
      }

      return new Vector2f(var29, var31);
   }

   public AuraRotation(Vec3 var1) {
      super(var1);
   }

   private Vector2f computeRotation(LivingEntity var1) {
      Vec3 var2 = var1.position().subtract(mc.player.getEyePosition());
      float var3 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var2.z, var2.x)) - TEXT_15);
      float[] var4 = this.computeAngleBounds(var3, 0.0F, var1);
      return new Vector2f(var4[0], this.getOscillation());
   }

   @Override
   public void reset4() {
      this.time = 0L;
      this.enabled4 = true;
   }

   private Vector2f quantizeRotation(Vector2f var1, float var2, float var3) {
      float var4 = MouseSensitivityModel.getSensitivity3();
      if (var4 < TEXT_34) {
         var4 = TEXT_35;
      }

      var2 -= (var2 - var1.x) % var4;
      var3 -= (var3 - var1.y) % var4;
      return new Vector2f(var2, Mth.clamp(var3, TEXT_36, TEXT_37));
   }
}
