package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.CameraPosEvent;
import dev.dimasik.client.system.MouseTurnEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.AimAssistRotationEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import lombok.Generated;
import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class FreeCam extends Module {
   private static final long TEXT_110 = 380000000L;
   private final SliderSetting speedXz;
   private final SliderSetting speedY;
   private Vec3 position;
   private Vec3 position2;
   private Vec2 vec2;
   private CameraType cameraType;
   private Vec3 position3;
   private float value;
   private float value2;
   private long time;
   private boolean enabled3;
   private static float value3;
   private static float value4;
   private final EventListener<CameraPosEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<AimTargetEvent> eventListener3;
   private final EventListener<AimAssistRotationEvent> eventListener4;
   private final EventListener<MouseTurnEvent> eventListener5;
   private static final String FREECAM = "FreeCam";
   private static final String SVOBODNAYA_CAMERA = "Свободная камера";
   private static final String SPEED_XZ = "Скорость XZ";
   private static final float TEXT_23 = 0.5F;
   private static final float TEXT_32 = 0.1F;
   private static final float TEXT_42 = 1.5F;
   private static final float TEXT_5 = 0.05F;
   private static final String SPEED_Y = "Скорость Y";
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 0.1F;
   private static final float TEXT_8 = 1.5F;
   private static final float TEXT_9 = 0.05F;
   private static final float TEXT_10 = 0.15F;
   private static final float TEXT_11 = 0.15F;
   private static final float TEXT_12 = -90.0F;
   private static final float TEXT_13 = 90.0F;
   private static final float value5 = 3.8E8F;
   private static final float TEXT_14 = -45.0F;
   private static final float TEXT_15 = 45.0F;
   private static final float TEXT_16 = 45.0F;
   private static final float TEXT_17 = -45.0F;
   private static final double TEXT_18 = -1.0;
   private static final float TEXT_19 = 90.0F;
   private static final float TEXT_20 = 90.0F;
   private static final float TEXT_21 = 90.0F;
   private static final float TEXT_22 = 90.0F;

   @Generated
   public static float getValue3() {
      return value3;
   }

   private float getProgress() {
      return Mth.clamp((float)(System.nanoTime() - this.time) / value5, 0.0F, 1.0F);
   }

   public void applyRotation(AimAssistRotationEvent var1) {
      var1.setValue(value3);
      var1.setValue2(value4);
   }

   private void onMouseTurn(MouseTurnEvent var1) {
      value3 = value3 + var1.getValue() * TEXT_10;
      value4 = Math.clamp(value4 + var1.getValue2() * TEXT_11, TEXT_12, TEXT_13);
      var1.setEnabled(true);
   }

   private void onCameraPos(CameraPosEvent var1) {
      if (this.position != null && this.position2 != null) {
         Vec3 var2 = this.position2.lerp(this.position, var1.getValue());
         var1.setPosition(var2);
      }
   }

   @Generated
   public static void setValue(float var0) {
      value4 = var0;
   }

   @Generated
   public static float getValue4() {
      return value4;
   }

   private float easeOutCubic(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   public Vec2 smoothRotation(float var1, float var2) {
      if (!this.enabled3) {
         return new Vec2(var1, var2);
      }

      float var3 = this.easeOutCubic(this.getProgress());
      float var4 = Mth.wrapDegrees(var1 - this.value);
      return new Vec2(this.value + var4 * var3, Mth.lerp(var3, this.value2, var2));
   }

   @Generated
   public static void setSpeed(float var0) {
      value3 = var0;
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.position == null) {
            Vec3 var2 = mc.gameRenderer.mainCamera().position();
            this.position = var2;
            this.position2 = var2;
         }

         if (mc.options.getCameraType() != CameraType.FIRST_PERSON) {
            mc.options.setCameraType(CameraType.FIRST_PERSON);
         }

         this.position2 = this.position;
         float var13 = this.speedXz.getValue();
         float var3 = this.speedY.getValue();
         float var4 = value3;
         double var5 = 0.0;
         double var7 = 0.0;
         if (mc.options.keyUp.isDown()) {
            var5++;
         }

         if (mc.options.keyDown.isDown()) {
            var5--;
         }

         if (mc.options.keyLeft.isDown()) {
            var7++;
         }

         if (mc.options.keyRight.isDown()) {
            var7--;
         }

         double var9 = 0.0;
         double var11 = 0.0;
         if (var5 != 0.0 || var7 != 0.0) {
            if (var5 != 0.0) {
               if (var7 > 0.0) {
                  var4 += var5 > 0.0 ? TEXT_14 : TEXT_15;
               } else if (var7 < 0.0) {
                  var4 += var5 > 0.0 ? TEXT_16 : TEXT_17;
               }

               var7 = 0.0;
               if (var5 > 0.0) {
                  var5 = 1.0;
               } else {
                  var5 = TEXT_18;
               }
            }

            var9 = var5 * var13 * Mth.cos((float)Math.toRadians(var4 + TEXT_19)) + var7 * var13 * Mth.sin(Math.toRadians(var4 + TEXT_20));
            var11 = var5 * var13 * Mth.sin((float)Math.toRadians(var4 + TEXT_21)) - var7 * var13 * Mth.cos(Math.toRadians(var4 + TEXT_22));
         }

         this.position = this.position.add(var9, 0.0, var11);
         if (mc.options.keyJump.isDown()) {
            this.position = this.position.add(0.0, var3, 0.0);
         }

         if (mc.options.keyShift.isDown()) {
            this.position = this.position.add(0.0, -var3, 0.0);
         }
      }
   }

   private void disable9() {
      this.enabled3 = false;
      this.position3 = null;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.time = 0L;
      this.position = null;
      this.position2 = null;
      if (this.cameraType != null) {
         mc.options.setCameraType(this.cameraType);
         this.cameraType = null;
      }
   }

   public Vec3 lerpPosition(Vec3 var1) {
      if (this.enabled3 && this.position3 != null) {
         float var2 = this.getProgress();
         float var3 = this.easeOutCubic(var2);
         Vec3 var4 = this.position3.lerp(var1, var3);
         if (var2 >= 1.0F) {
            this.disable9();
            return var1;
         } else {
            return var4;
         }
      } else {
         return var1;
      }
   }

   @Override
   public void onEnable() {
      this.enabled3 = false;
      this.position3 = null;
      this.time = 0L;
      this.cameraType = mc.options.getCameraType();
      if (mc.player != null) {
         this.vec2 = new Vec2(mc.player.getYRot(), mc.player.getXRot());
         value3 = mc.gameRenderer.mainCamera().yRot();
         value4 = mc.gameRenderer.mainCamera().xRot();
      }
   }

   @Override
   public void onDisable() {
      if (this.vec2 != null) {
         mc.player.setYRot(this.vec2.x);
         mc.player.setXRot(this.vec2.y);
      }

      if (this.position != null && mc.player != null && mc.level != null) {
         this.enabled3 = true;
         this.position3 = this.position;
         this.value = value3;
         this.value2 = value4;
         this.time = System.nanoTime();
      } else {
         this.disable9();
      }

      this.vec2 = null;
   }

   public FreeCam() {
      super(FREECAM, SVOBODNAYA_CAMERA, Category.MISC);
      this.speedXz = new SliderSetting(SPEED_XZ, TEXT_23, TEXT_32, TEXT_42).setValue4(TEXT_5);
      this.speedY = new SliderSetting(SPEED_Y, TEXT_6, TEXT_7, TEXT_8).setValue4(TEXT_9);
      this.eventListener = this::onCameraPos;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::applyLook;
      this.eventListener4 = this::applyRotation;
      this.eventListener5 = this::onMouseTurn;
      this.addSettings(this.speedXz, this.speedY);
   }

   private void applyLook(AimTargetEvent var1) {
      if (this.vec2 == null) {
         this.vec2 = new Vec2(var1.getValue(), var1.getValue2());
      }

      mc.player.setYRot(this.vec2.x);
      mc.player.setXRot(this.vec2.y);
      var1.setEnabled(true);
   }
}
