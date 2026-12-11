package dev.dimasik.client.system;

import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class AimSampleCollector implements MinecraftAccess {
   private static final double TEXT_1 = 0.008;
   private static final double TEXT_2 = 0.03334;
   private static final double TEXT_3 = 2.0;
   private static final double TEXT_4 = 2.0;
   private static final float TEXT_5 = 90.0F;
   private static final float TEXT_6 = 60.0F;
   private static final Vec3 position = new Vec3(0.0, 1.0, 0.0);
   private double amount;
   private UUID uUID;
   private Object object;
   private AimSampleCollector.AimSample aimSample;
   private static final double TEXT_7 = 0.82F;
   private static final String HEIGHTRATIO_MUST_BE = "heightRatio must be within 0..1";
   private static final float TEXT_8 = -90.0F;
   private static final float TEXT_9 = 90.0F;
   private static final String INVALID_OBSERVED_LOOK = "Invalid observed look or partial tick";
   private static final long TEXT_10 = 8000000L;
   private static final double amount2 = 1.0E9;
   private static final double TEXT_11 = 0.008;
   private static final double TEXT_12 = 0.03334;
   private static final double TEXT_13 = 2.0;
   private static final double TEXT_14 = 2.0;
   private static final float TEXT_15 = 90.0F;
   private static final float TEXT_16 = 60.0F;
   private static final String SAMPLE_DT_MS = "sample_dt_ms";
   private static final double TEXT_17 = 1000.0;
   private static final String WORLD_TICK_CHANGED = "world_tick_changed";
   private static final String WORLD_TICK_PHASE = "world_tick_phase";
   private static final String REL_POS = "rel_pos";
   private static final String DISTANCE = "distance";
   private static final String REL_VEL = "rel_vel";
   private static final String AIM_ERROR_YAW = "aim_error_yaw";
   private static final String AIM_ERROR_PITCH = "aim_error_pitch";
   private static final String YAW_VELOCITY = "yaw_velocity";
   private static final String PITCH_VELOCITY = "pitch_velocity";
   private static final String TARGET_RELATIVE_YAW = "target_relative_yaw_sin";
   private static final String TARGET_RELATIVE_YAW2 = "target_relative_yaw_cos";
   private static final String TARGET_GROUND = "target_on_ground";
   private static final String TARGET_SPRINTING = "target_sprinting";
   private static final String TARGET_SNEAKING = "target_sneaking";
   private static final String TARGET_HURT_TIME = "target_hurt_time";
   private static final String PLAYER_GROUND = "player_on_ground";
   private static final String PLAYER_SPRINTING = "player_sprinting";
   private static final String PLAYER_SNEAKING = "player_sneaking";
   private static final String INPUT_FORWARD = "input_forward";
   private static final String INPUT_BACK = "input_back";
   private static final String INPUT_LEFT = "input_left";
   private static final String INPUT_RIGHT = "input_right";
   private static final String INPUT_JUMP = "input_jump";
   private static final String INPUT_ATTACK = "input_attack";
   private static final String EXACT_CROSSHAIR = "exact_crosshair";

   public AimSampleCollector() {
      this.amount = TEXT_7;
   }

   public AimSampleCollector.AimSampleInput captureSample(LocalPlayer var1, LivingEntity var2, float var3, long var4, float var6, float var7, boolean var8) {
      if (Float.isFinite(var6) && Float.isFinite(var7) && !(var7 < TEXT_8) && !(var7 > TEXT_9) && Float.isFinite(var3)) {
         ClientLevel var9 = mc.level;
         AimSampleCollector.AimSample var10 = AimSampleCollector.AimSample.capture(var1, var2, var3, this.amount, var4, var6, var7);
         UUID var11 = var2.getUUID();
         if (var11.equals(this.uUID) && this.aimSample != null && var9 == this.object) {
            long var12 = var10.nanoTime - this.aimSample.nanoTime;
            if (var12 > 0L && var12 >= TEXT_10) {
               double var14 = var12 / amount2;
               Vec3 var16 = var10.targetPoint.subtract(this.aimSample.targetPoint);
               Vec3 var17 = var10.playerEye.subtract(this.aimSample.playerEye);
               float var18 = Mth.wrapDegrees(var10.playerYaw - this.aimSample.playerYaw);
               float var19 = var10.playerPitch - this.aimSample.playerPitch;
               if (Double.isFinite(var14)
                  && !(var14 < TEXT_11)
                  && !(var14 > TEXT_12)
                  && !(var16.length() > TEXT_13)
                  && !(var17.length() > TEXT_14)
                  && !(Math.abs(var18) > TEXT_15)
                  && !(Math.abs(var19) > TEXT_16)) {
                  AimSampleCollector.AimVelocitySample var20 = AimSampleCollector.AimVelocitySample.sample(var16, var17, var18, var19, var14);
                  AimSampleCollector.AimBasis var21 = AimSampleCollector.AimBasis.buildBasis(var10.playerYaw, var10.playerPitch);
                  Vec3 var22 = var10.targetPoint.subtract(var10.playerEye);
                  Vec3 var23 = var21.project(var22);
                  Vec3 var24 = var21.project(var20.targetVelocity.subtract(var20.playerVelocity));
                  double var25 = Math.toRadians(Mth.wrapDegrees(var2.getYRot(var3) - var10.playerYaw));
                  AimSampleCollector.AimSampleBuffer var27 = new AimSampleCollector.AimSampleBuffer();
                  var27.addSample(SAMPLE_DT_MS, var14 * TEXT_17);
                  var27.recordSample(WORLD_TICK_CHANGED, var10.worldTime != this.aimSample.worldTime);
                  var27.addSample(WORLD_TICK_PHASE, Mth.clamp(var3, 0.0F, 1.0F));
                  var27.recordSample(REL_POS, var23);
                  var27.addSample(DISTANCE, var22.length());
                  var27.recordSample(REL_VEL, var24);
                  var27.addSample(AIM_ERROR_YAW, Mth.wrapDegrees(var10.idealYaw - var10.playerYaw));
                  var27.addSample(AIM_ERROR_PITCH, var10.idealPitch - var10.playerPitch);
                  var27.addSample(YAW_VELOCITY, var20.yawVelocity);
                  var27.addSample(PITCH_VELOCITY, var20.pitchVelocity);
                  var27.addSample(TARGET_RELATIVE_YAW, Math.sin(var25));
                  var27.addSample(TARGET_RELATIVE_YAW2, Math.cos(var25));
                  var27.recordSample(TARGET_GROUND, var2.onGround());
                  var27.recordSample(TARGET_SPRINTING, var2.isSprinting());
                  var27.recordSample(TARGET_SNEAKING, var2.isShiftKeyDown());
                  var27.addSample(TARGET_HURT_TIME, var2.hurtTime);
                  var27.recordSample(PLAYER_GROUND, var1.onGround());
                  var27.recordSample(PLAYER_SPRINTING, var1.isSprinting());
                  var27.recordSample(PLAYER_SNEAKING, var1.isShiftKeyDown());
                  var27.recordSample(INPUT_FORWARD, mc.options.keyUp.isDown());
                  var27.recordSample(INPUT_BACK, mc.options.keyDown.isDown());
                  var27.recordSample(INPUT_LEFT, mc.options.keyLeft.isDown());
                  var27.recordSample(INPUT_RIGHT, mc.options.keyRight.isDown());
                  var27.recordSample(INPUT_JUMP, mc.options.keyJump.isDown());
                  var27.recordSample(INPUT_ATTACK, mc.options.keyAttack.isDown());
                  var27.recordSample(EXACT_CROSSHAIR, var8);
                  this.aimSample = var10;
                  return new AimSampleCollector.AimSampleInput(var27.getValues(), var10.playerYaw, var10.playerPitch, false);
               } else {
                  this.aimSample = var10;
                  return AimSampleCollector.AimSampleInput.reset();
               }
            } else {
               return AimSampleCollector.AimSampleInput.skip();
            }
         } else {
            this.uUID = var11;
            this.object = var9;
            this.aimSample = var10;
            return AimSampleCollector.AimSampleInput.reset();
         }
      } else {
         throw new IllegalArgumentException(INVALID_OBSERVED_LOOK);
      }
   }

   public void setHeightRatio(double var1) {
      if (Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 1.0)) {
         if (Double.compare(var1, this.amount) != 0) {
            this.amount = var1;
            this.reset13();
         }
      } else {
         throw new IllegalArgumentException(HEIGHTRATIO_MUST_BE);
      }
   }

   public void reset13() {
      this.uUID = null;
      this.object = null;
      this.aimSample = null;
   }

   public static Vec3 getAimPoint(LivingEntity var0, float var1, double var2) {
      Vec3 var4 = var0.getPosition(var1);
      return new Vec3(var4.x, var4.y + var0.getBbHeight() * var2, var4.z);
   }

   public AimSampleCollector.AimSampleInput createSample(LocalPlayer var1, LivingEntity var2, float var3, long var4) {
      return this.captureSample(var1, var2, var3, var4, var1.getYRot(), var1.getXRot(), mc.crosshairPickEntity == var2);
   }

   private static final class AimSampleBuffer {
      public final float[] values = new float[AimFeatureSchema.count];
      public int count;

      public float[] getValues() {
         if (this.count != this.values.length) {
            throw new IllegalStateException("" + this.count + this.values.length);
         } else {
            return this.values;
         }
      }

      public void recordSample(String var1, boolean var2) {
         this.addSample(var1, var2 ? 1.0 : 0.0);
      }

      public void recordSample(String var1, Vec3 var2) {
         this.addSample(var1 + "", var2.x);
         this.addSample(var1 + "", var2.y);
         this.addSample(var1 + "", var2.z);
      }

      public AimSampleBuffer() {
      }

      public void addSample(String var1, double var2) {
         if (this.count < this.values.length && AimFeatureSchema.texts[this.count].equals(var1)) {
            float var4 = (float)var2;
            if (Double.isFinite(var2) && Float.isFinite(var4)) {
               this.values[this.count++] = var4;
            } else {
               throw new IllegalArgumentException(var1 + "");
            }
         } else {
            throw new IllegalStateException(this.count + var1);
         }
      }
   }

   private record AimVelocitySample(Vec3 targetVelocity, Vec3 playerVelocity, float yawVelocity, float pitchVelocity) {
      public static AimSampleCollector.AimVelocitySample sample(Vec3 var0, Vec3 var1, float var2, float var3, double var4) {
         double var6 = 1.0 / var4;
         return new AimSampleCollector.AimVelocitySample(var0.scale(var6), var1.scale(var6), (float)(var2 * var6), (float)(var3 * var6));
      }
   }

   public record AimSampleInput(float[] features, float playerYaw, float playerPitch, boolean resetHistory) {
      public static AimSampleCollector.AimSampleInput reset() {
         return new AimSampleCollector.AimSampleInput(null, 0.0F, 0.0F, true);
      }

      public static AimSampleCollector.AimSampleInput skip() {
         return new AimSampleCollector.AimSampleInput(null, 0.0F, 0.0F, false);
      }
   }

   private record AimBasis(Vec3 right, Vec3 up, Vec3 forward) {
      public static AimSampleCollector.AimBasis buildBasis(float var0, float var1) {
         double var2 = Math.toRadians(var0);
         double var4 = Math.toRadians(var1);
         Vec3 var6 = new Vec3(-Math.sin(var2), 0.0, Math.cos(var2)).normalize();
         Vec3 var7 = var6.cross(AimSampleCollector.position).normalize();
         Vec3 var8 = new Vec3(var6.x * Math.cos(var4), -Math.sin(var4), var6.z * Math.cos(var4)).normalize();
         return new AimSampleCollector.AimBasis(var7, var7.cross(var8).normalize(), var8);
      }

      public Vec3 getUp() {
         return this.up;
      }

      public Vec3 project(Vec3 var1) {
         return new Vec3(var1.dot(this.right), var1.dot(this.up), var1.dot(this.forward));
      }
   }

   private record AimSample(
      long nanoTime, long worldTime, Vec3 playerEye, Vec3 targetPoint, float playerYaw, float playerPitch, float idealYaw, float idealPitch
   ) {
      public static AimSampleCollector.AimSample capture(
         LocalPlayer var0, LivingEntity var1, float var2, double var3, long var5, float var7, float var8
      ) {
         Vec3 var9 = var0.getEyePosition(var2);
         Vec3 var10 = AimSampleCollector.getAimPoint(var1, var2, var3);
         Vec3 var11 = var10.subtract(var9);
         float var12 = (float)Math.toDegrees(Math.atan2(var11.z, var11.x)) - 90.0F;
         float var13 = (float)(-Math.toDegrees(Math.atan2(var11.y, Math.hypot(var11.x, var11.z))));
         return new AimSampleCollector.AimSample(var5, MinecraftAccess.mc.level.getGameTime(), var9, var10, var7, var8, var12, var13);
      }
   }
}
