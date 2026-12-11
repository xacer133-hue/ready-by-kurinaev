package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class RotationStateMachine extends Rotation {
   private static final int count = Integer.MIN_VALUE;
   private static final int TEXT_1 = 3;
   private static final float TEXT_2 = -25.0F;
   private static final float TEXT_3 = 25.0F;
   private boolean enabled6;
   private final Random random = new Random();
   private RotationStateMachine.RotationPhase rotationPhase = RotationStateMachine.RotationPhase.IDLE;
   private int count2;
   private int count3;
   private float value;
   private float value2;
   private float value3;
   private int count4;
   private int count5;
   private boolean enabled22;
   private boolean enabled32;
   private RotationStateMachine.RotationEasing rotationEasing;
   private boolean enabled4;
   private int count6;
   private int count7;
   private Vector2f offset;
   private Vector2f offset2;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private float value13;
   private float value14;
   private float value15;
   private RotationStateMachine.RotationEasing rotationEasing2;
   private boolean enabled5;
   private int count8;
   private int count9;
   private float value16;
   private float value17;
   private Vector2f offset3;
   private RotationStateMachine.RotationEasing rotationEasing3;
   private Vector2f offset4;
   private Vector2f offset5;
   private float value18;
   private static final int count10 = Integer.MIN_VALUE;
   private static final float TEXT_4 = 0.68F;
   private static final float TEXT_5 = 0.38F;
   private static final int count11 = Integer.MIN_VALUE;
   private static final float TEXT_6 = -90.0F;
   private static final float TEXT_7 = 90.0F;
   private static final float TEXT_8 = 1.5F;
   private static final float TEXT_9 = 1.5F;
   private static final float TEXT_10 = -90.0F;
   private static final float TEXT_11 = 90.0F;
   private static final double amount = Math.PI;
   private static final double amount2 = Math.PI;
   private static final float TEXT_12 = -90.0F;
   private static final float TEXT_13 = 90.0F;
   private static final float TEXT_14 = 0.001F;
   private static final double TEXT_15 = 3.0;
   private static final double TEXT_16 = 1.5;
   private static final double TEXT_17 = 0.001;
   private static final float TEXT_18 = 0.22F;
   private static final float TEXT_19 = 0.28F;
   private static final float TEXT_20 = 0.35F;
   private static final float TEXT_21 = 5.0F;
   private static final float TEXT_22 = 0.12F;
   private static final float TEXT_23 = 0.2F;
   private static final float TEXT_24 = 3.5F;
   private static final float TEXT_25 = 0.8F;
   private static final float TEXT_26 = 0.15F;
   private static final float TEXT_27 = 0.58F;
   private static final float TEXT_28 = 0.78F;
   private static final float TEXT_29 = 0.25F;
   private static final float TEXT_30 = 3.2F;
   private static final float TEXT_31 = 0.8F;
   private static final float TEXT_32 = 0.08F;
   private static final float TEXT_33 = -1.0F;
   private static final float TEXT_34 = 0.15F;
   private static final float TEXT_35 = 1.8F;
   private static final float TEXT_36 = 0.5F;
   private static final float TEXT_37 = 0.08F;
   private static final float TEXT_38 = 0.08F;
   private static final float TEXT_39 = 0.42F;
   private static final float TEXT_40 = -1.0F;
   private static final float TEXT_41 = 0.05F;
   private static final float TEXT_42 = 0.28F;
   private static final float TEXT_43 = -1.0F;
   private static final float value19 = (float) (Math.PI * 2);
   private static final float TEXT_44 = 5.5F;
   private static final float TEXT_45 = 9.5F;
   private static final float TEXT_46 = -0.055F;
   private static final float TEXT_47 = 0.095F;
   private static final float TEXT_48 = 0.02F;
   private static final float TEXT_49 = 0.22F;
   private static final float TEXT_50 = 0.72F;
   private static final float TEXT_51 = 0.98F;
   private static final float TEXT_52 = 0.68F;
   private static final float TEXT_53 = 0.02F;
   private static final float TEXT_54 = 0.14F;
   private static final float TEXT_55 = 0.82F;
   private static final float TEXT_56 = 0.97F;
   private static final float TEXT_57 = -25.0F;
   private static final float TEXT_58 = 25.0F;
   private static final float TEXT_59 = -25.0F;
   private static final float TEXT_60 = 25.0F;
   private static final float TEXT_61 = -25.0F;
   private static final float TEXT_62 = 1.5F;
   private static final float TEXT_63 = 25.0F;
   private static final float TEXT_64 = -25.0F;
   private static final double amount3 = Math.PI;
   private static final double TEXT_65 = 0.5;
   private static final float TEXT_66 = 0.5F;
   private static final float TEXT_67 = -2.0F;
   private static final double TEXT_68 = 2.0;
   private static final float TEXT_69 = 0.5F;
   private static final float TEXT_70 = 0.5F;
   private static final float TEXT_71 = 8.0F;
   private static final float TEXT_72 = -2.0F;
   private static final double TEXT_73 = 4.0;
   private static final float TEXT_74 = 0.5F;
   private static final float TEXT_75 = 3.0F;
   private static final float TEXT_76 = 3.0F;
   private static final float TEXT_77 = -90.0F;
   private static final float TEXT_78 = 90.0F;
   private static final float TEXT_79 = 0.1F;
   private static final float TEXT_80 = -1.0F;
   private static final float TEXT_81 = 0.68F;
   private static final float value20 = (float) (Math.PI / 180.0);
   private static final float value21 = (float) (Math.PI / 180.0);

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      Aura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      LivingEntity var4 = var3.getEntity();
      if (var1 != null && var2 != null && var4 != null && mc.player != null) {
         this.start();

         return switch (this.rotationPhase) {
            case IDLE -> this.applyRotation(var1);
            case SNAP -> this.smoothRotation(var1, var2, var4);
            case RETURN_CAMERA -> this.applySmoothing(var1);
            case HOLD_LAST -> this.getSmoothedRotation(var1);
            case HOLD_CAMERA -> this.updateTarget();
         };
      } else {
         return var1 != null ? var1 : var2;
      }
   }

   private void startJitter(Vector2f var1) {
      this.enabled5 = true;
      this.offset3 = this.copy(var1);
      this.count8 = 0;
      this.count9 = 6 + this.random.nextInt(5);
      this.value16 = this.randomBetween(TEXT_53, TEXT_54);
      this.value17 = this.randomBetween(TEXT_55, TEXT_56);
      this.rotationEasing3 = this.randomEasing();
   }

   private Vector2f smoothRotation(Vector2f var1, Vector2f var2, Entity var3) {
      if (!this.enabled4) {
         this.start(var1, var2);
      }

      if (this.count3 == 0) {
         this.count6 = this.count7;
      } else {
         this.count6 = Math.min(this.count6 + 1, this.count7);
      }

      float var4 = Mth.clamp((float)this.count6 / this.count7, 0.0F, 1.0F);
      Vector2f var5 = this.interpolateOffset(this.smoothRotation(this.offset, var2), var4);
      this.update(var5, var3);
      Vector2f var6 = new Vector2f(var5.x + this.value, var5.y);
      Vector2f var7 = new Vector2f(var6.x + this.value4, Mth.clamp(var6.y + this.value5, TEXT_10, TEXT_11));
      float var8 = this.cubicBezier(0.0F, this.value14, this.value15, 1.0F, var4);
      float var9 = Mth.clamp(var8 - this.value13 * (float)Math.sin(amount * var8), 0.0F, 1.0F);
      Vector2f var10 = new Vector2f(this.applyEasing(var8, this.offset.x, var7.x, var6.x), this.applyEasing(var9, this.offset.y, var7.y, var6.y));
      float var11 = (float)Math.sin(amount2 * var4);
      float var12 = (float)Math.sin(this.value11 + var4 * this.value12);
      var10.add(this.value7 * var11 + this.value9 * var12 * var11, this.value8 * var11 + this.value10 * var12 * var11);
      var10 = this.applySensitivity(new Vector2f(var10.x, Mth.clamp(var10.y, TEXT_12, TEXT_13)));
      return this.applyOffset(var10);
   }

   public boolean isRunning() {
      if (!this.enabled6) {
         return false;
      }

      if (this.rotationPhase == RotationStateMachine.RotationPhase.HOLD_LAST) {
         this.rotationPhase = RotationStateMachine.RotationPhase.RETURN_CAMERA;
         this.enabled5 = false;
      }

      return this.rotationPhase == RotationStateMachine.RotationPhase.RETURN_CAMERA
         ? true
         : this.rotationPhase == RotationStateMachine.RotationPhase.HOLD_CAMERA && !this.isTargetReached();
   }

   public void updateTarget(Entity var1, int var2) {
      if (var1 == null) {
         this.reset4();
      } else {
         if (this.count2 != var1.getId()) {
            this.resetForEntity(var1);
         }

         if (this.enabled6) {
            if (var2 < 0 || var2 > 3) {
               return;
            }

            if (this.rotationPhase == RotationStateMachine.RotationPhase.RETURN_CAMERA) {
               return;
            }

            this.enabled6 = false;
         }

         this.count3 = var2;
         if (this.rotationPhase == RotationStateMachine.RotationPhase.SNAP) {
            if (var2 < 0) {
               this.reset2();
            }
         } else {
            if (var2 >= 0 && var2 <= 3) {
               this.rotationPhase = RotationStateMachine.RotationPhase.SNAP;
               this.enabled4 = false;
               this.count6 = 0;
               this.count7 = Math.max(2, var2 + 1);
            }
         }
      }
   }

   private void reset10() {
      this.enabled4 = false;
      this.count6 = 0;
      this.count7 = 1;
      this.offset = null;
      this.offset2 = null;
      this.value4 = 0.0F;
      this.value5 = 0.0F;
      this.value6 = TEXT_81;
      this.value7 = 0.0F;
      this.value8 = 0.0F;
      this.value9 = 0.0F;
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.value12 = 0.0F;
      this.value13 = 0.0F;
      this.value14 = 0.0F;
      this.value15 = 1.0F;
      this.rotationEasing2 = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
   }

   private boolean isTargetReached() {
      if (this.offset4 == null) {
         return true;
      }

      Vector2f var1 = this.getOffset();
      return Math.abs(Mth.wrapDegrees(this.offset4.x - var1.x)) <= TEXT_8 && Math.abs(this.offset4.y - var1.y) <= TEXT_9;
   }

   private Vector2f applyRotation(Vector2f var1) {
      Vector2f var2 = this.getOffset();
      float var3 = this.normalizeAngle(var1.x, var2.x);
      Vector2f var4 = this.applySensitivity(new Vector2f(var3 + this.value, Mth.clamp(var2.y, TEXT_6, TEXT_7)));
      return this.applyOffset(var4);
   }

   private float getDirectionSign(float var1) {
      if (Math.abs(var1) > TEXT_79) {
         return Math.signum(var1);
      } else {
         return this.random.nextBoolean() ? 1.0F : TEXT_80;
      }
   }

   private float normalizeAngle(float var1, float var2) {
      return var1 + Mth.wrapDegrees(var2 - var1);
   }

   private float cubicBezier(float var1, float var2, float var3, float var4, float var5) {
      float var6 = 1.0F - var5;
      return var6 * var6 * var6 * var1 + TEXT_75 * var6 * var6 * var5 * var2 + TEXT_76 * var6 * var5 * var5 * var3 + var5 * var5 * var5 * var4;
   }

   private void start() {
      if (!this.enabled22) {
         this.enabled22 = true;
         this.value = this.random.nextBoolean() ? TEXT_57 : TEXT_58;
         this.value2 = this.value;
         this.value3 = this.value == TEXT_59 ? TEXT_60 : TEXT_61;
         this.count4 = 0;
         this.count5 = this.getRandomDelay();
         this.rotationEasing = this.randomEasing();
      }

      LivingEntity var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      this.count4 = Math.min(this.count4 + 1, this.count5);
      float var2 = Mth.clamp((float)this.count4 / this.count5, 0.0F, 1.0F);
      float var3 = this.ease(this.rotationEasing, var2);
      this.value = Mth.lerp(var3, this.value2, this.value3) * Math.clamp(TEXT_62 / var1.distanceTo(mc.player), 0.0F, 1.0F);
      if (this.count4 >= this.count5) {
         this.value2 = this.value3;
         this.value3 = this.value3 <= 0.0F ? TEXT_63 : TEXT_64;
         this.count4 = 0;
         this.count5 = this.getRandomDelay();
         this.rotationEasing = this.randomEasing();
      }
   }

   private void update(Vector2f var1, Entity var2) {
      Vector2f var3 = new Vector2f(var1.x + this.value, var1.y);
      boolean var4 = this.canSeeEntity(var1, var2);
      boolean var5 = this.canSeeEntity(var3, var2);
      if (var5) {
         this.enabled32 = false;
      } else if (var4 && !this.enabled32) {
         this.enabled32 = true;
         if (!(Math.abs(this.value) < TEXT_14)) {
            this.value2 = this.value;
            this.value3 = -this.value;
            this.count4 = 0;
            this.count5 = Math.max(2, Math.max(1, this.count3) * 2);
            this.rotationEasing = this.randomEasing();
         }
      }
   }

   private Vec3 toDirectionVector(Vector2f var1) {
      float var2 = var1.x * value20;
      float var3 = var1.y * value21;
      float var4 = Mth.cos(var3);
      return new Vec3(-Mth.sin(var2) * var4, -Mth.sin(var3), Mth.cos(var2) * var4);
   }

   private int getRandomDelay() {
      return 5 + this.random.nextInt(6);
   }

   private void start(Vector2f var1, Vector2f var2) {
      this.enabled4 = true;
      this.rotationEasing2 = this.randomEasing();
      this.offset = this.copy(var1);
      this.offset2 = this.smoothRotation(this.offset, var2);
      float var3 = this.offset2.x - this.offset.x;
      float var4 = this.offset2.y - this.offset.y;
      float var5 = this.getDirectionSign(var3);
      float var6 = this.getDirectionSign(var4);
      float var7 = this.random.nextFloat() < TEXT_18 ? -var5 : var5;
      float var8 = this.random.nextFloat() < TEXT_19 ? -var6 : var6;
      this.value4 = var7 * this.randomBetween(TEXT_20, Math.min(TEXT_21, 1.0F + Math.abs(var3) * TEXT_22));
      this.value5 = var8 * this.randomBetween(TEXT_23, Math.min(TEXT_24, TEXT_25 + Math.abs(var4) * TEXT_26));
      this.value6 = this.randomBetween(TEXT_27, TEXT_28);
      this.value7 = -var5 * this.randomBetween(TEXT_29, Math.min(TEXT_30, TEXT_31 + Math.abs(var3) * TEXT_32));
      this.value8 = (this.random.nextBoolean() ? 1.0F : TEXT_33) * this.randomBetween(TEXT_34, Math.min(TEXT_35, TEXT_36 + Math.abs(var4) * TEXT_37));
      this.value9 = this.randomBetween(TEXT_38, TEXT_39) * this.getDirectionSign(this.randomBetween(TEXT_40, 1.0F));
      this.value10 = this.randomBetween(TEXT_41, TEXT_42) * this.getDirectionSign(this.randomBetween(TEXT_43, 1.0F));
      this.value11 = this.randomBetween(0.0F, value19);
      this.value12 = this.randomBetween(TEXT_44, TEXT_45);
      this.value13 = this.randomBetween(TEXT_46, TEXT_47);
      this.value14 = this.randomBetween(TEXT_48, TEXT_49);
      this.value15 = this.randomBetween(TEXT_50, TEXT_51);
      this.offset5 = null;
   }

   private Vector2f smoothRotation(Vector2f var1, Vector2f var2) {
      return new Vector2f(this.normalizeAngle(var1.x, var2.x), Mth.clamp(var2.y, TEXT_77, TEXT_78));
   }

   private void reset2() {
      this.rotationPhase = RotationStateMachine.RotationPhase.IDLE;
      this.reset10();
   }

   private Vector2f getOffset() {
      return new Vector2f(DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset4());
   }

   private boolean canSeeEntity(Vector2f var1, Entity var2) {
      Vec3 var3 = mc.player.getEyePosition();
      double var4 = Math.max(TEXT_15, var3.distanceTo(var2.getBoundingBox().getCenter()) + TEXT_16);
      Vec3 var6 = var3.add(this.toDirectionVector(var1).scale(var4));
      return var2.getBoundingBox().inflate(TEXT_17).clip(var3, var6).isPresent();
   }

   public void startRotation() {
      Vector2f var1 = this.offset4 != null ? this.offset4 : this.offset2;
      this.offset5 = this.copy(var1);
      this.value18 = this.value;
      this.enabled4 = false;
      this.count3 = -1;
      this.enabled6 = true;
      if (this.random.nextFloat(0.0F, 1.0F) > TEXT_5) {
         this.rotationPhase = RotationStateMachine.RotationPhase.RETURN_CAMERA;
         this.enabled5 = false;
      } else {
         this.rotationPhase = RotationStateMachine.RotationPhase.HOLD_LAST;
      }
   }

   private Vector2f applySmoothing(Vector2f var1) {
      if (!this.enabled5) {
         this.startJitter(var1);
      }

      Vector2f var2 = this.getOffset();
      float var3 = this.normalizeAngle(this.offset3.x, var2.x + this.value);
      this.count8 = Math.min(this.count8 + 1, this.count9);
      float var4 = Mth.clamp((float)this.count8 / this.count9, 0.0F, 1.0F);
      float var5 = this.rotationEasing3 == RotationStateMachine.RotationEasing.CUBIC_BEZIER
         ? this.cubicBezier(0.0F, this.value16, this.value17, 1.0F, var4)
         : this.ease(this.rotationEasing3, var4);
      Vector2f var6 = this.applySensitivity(new Vector2f(Mth.lerp(var5, this.offset3.x, var3), Mth.lerp(var5, this.offset3.y, var2.y)));
      this.applyOffset(var6);
      if (this.count8 >= this.count9) {
         this.rotationPhase = RotationStateMachine.RotationPhase.HOLD_CAMERA;
         this.enabled5 = false;
      }

      return var6;
   }

   private float applyEasing(float var1, float var2, float var3, float var4) {
      if (var1 < this.value6) {
         float var6 = Mth.clamp(var1 / this.value6, 0.0F, 1.0F);
         return Mth.lerp(this.ease(this.rotationEasing2, var6), var2, var3);
      } else {
         float var5 = Mth.clamp((var1 - this.value6) / (1.0F - this.value6), 0.0F, 1.0F);
         return Mth.lerp(this.ease(this.rotationEasing2, var5), var3, var4);
      }
   }

   public RotationStateMachine(Vec3 var1) {
      super(var1);
      this.count2 = count10;
      this.count3 = -1;
      this.rotationEasing = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
      this.count7 = 1;
      this.value6 = TEXT_4;
      this.rotationEasing2 = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
      this.count9 = 1;
      this.rotationEasing3 = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
   }

   private Vector2f applyOffset(Vector2f var1) {
      this.offset4 = this.copy(var1);
      return var1;
   }

   private void reset8() {
      this.enabled5 = false;
      this.count8 = 0;
      this.count9 = 1;
      this.value16 = 0.0F;
      this.value17 = 1.0F;
      this.offset3 = null;
      this.rotationEasing3 = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
   }

   @Override
   public void reset4() {
      this.rotationPhase = RotationStateMachine.RotationPhase.IDLE;
      this.count2 = count11;
      this.count3 = -1;
      this.offset4 = null;
      this.offset5 = null;
      this.value18 = 0.0F;
      this.enabled6 = false;
      this.reset10();
      this.reset8();
      this.reset12();
   }

   private RotationStateMachine.RotationEasing randomEasing() {
      RotationStateMachine.RotationEasing[] var1 = RotationStateMachine.RotationEasing.values();
      return var1[this.random.nextInt(var1.length)];
   }

   public void reset3() {
      this.offset4 = null;
      this.offset5 = null;
      this.value18 = this.value;
      this.enabled4 = false;
      this.enabled5 = false;
   }

   private float ease(RotationStateMachine.RotationEasing var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);

      return switch (var1) {
         case CUBIC_BEZIER -> this.cubicBezier(0.0F, 0.0F, 1.0F, 1.0F, var3);
         case SINE_IN_OUT -> (float)(-(Math.cos(amount3 * var3) - 1.0) * TEXT_65);
         case QUADRATIC_IN_OUT -> var3 < TEXT_66 ? 2.0F * var3 * var3 : 1.0F - (float)Math.pow(TEXT_67 * var3 + 2.0F, TEXT_68) * TEXT_69;
         case QUARTIC_IN_OUT -> var3 < TEXT_70 ? TEXT_71 * var3 * var3 * var3 * var3 : 1.0F - (float)Math.pow(TEXT_72 * var3 + 2.0F, TEXT_73) * TEXT_74;
      };
   }

   private void reset12() {
      this.enabled22 = false;
      this.enabled32 = false;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      this.count4 = 0;
      this.count5 = 1;
      this.rotationEasing = RotationStateMachine.RotationEasing.CUBIC_BEZIER;
   }

   private Vector2f applySensitivity(Vector2f var1) {
      return new Vector2f(MouseSensitivityModel.computeSensitivity(var1.x), MouseSensitivityModel.computeSensitivity(var1.y));
   }

   private Vector2f updateTarget() {
      Vector2f var1 = this.getOffset();
      Vector2f var2 = this.applySensitivity(new Vector2f(var1.x + this.value, var1.y));
      return this.applyOffset(var2);
   }

   private Vector2f copy(Vector2f var1) {
      return var1 == null ? null : new Vector2f(var1.x, var1.y);
   }

   private void resetForEntity(Entity var1) {
      this.count2 = var1.getId();
      this.rotationPhase = RotationStateMachine.RotationPhase.IDLE;
      this.count3 = -1;
      this.offset4 = null;
      this.offset5 = null;
      this.value18 = 0.0F;
      this.enabled6 = false;
      this.reset10();
      this.reset8();
      this.reset12();
   }

   private Vector2f getSmoothedRotation(Vector2f var1) {
      if (this.offset5 == null) {
         this.offset5 = this.copy(this.offset4 != null ? this.offset4 : var1);
         this.value18 = this.value;
      }

      Vector2f var2 = this.applySensitivity(new Vector2f(this.offset5.x + (this.value - this.value18), this.offset5.y));
      return this.applyOffset(var2);
   }

   private Vector2f interpolateOffset(Vector2f var1, float var2) {
      if (this.offset2 != null && !(var2 >= 1.0F)) {
         float var3 = Mth.lerp(this.ease(this.rotationEasing2, var2), TEXT_52, 1.0F);
         this.offset2 = new Vector2f(Mth.lerp(var3, this.offset2.x, var1.x), Mth.lerp(var3, this.offset2.y, var1.y));
         return this.offset2;
      } else {
         this.offset2 = var1;
         return var1;
      }
   }

   private float randomBetween(float var1, float var2) {
      return var1 + this.random.nextFloat() * (var2 - var1);
   }

   private enum RotationEasing {
      CUBIC_BEZIER,
      SINE_IN_OUT,
      QUADRATIC_IN_OUT,
      QUARTIC_IN_OUT;
   }

   private enum RotationPhase {
      IDLE,
      SNAP,
      RETURN_CAMERA,
      HOLD_LAST,
      HOLD_CAMERA;
   }
}
