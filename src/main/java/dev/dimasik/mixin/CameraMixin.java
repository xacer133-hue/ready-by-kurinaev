package dev.dimasik.mixin;

import com.mojang.math.Axis;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.FreeCam;
import dev.dimasik.client.module.render.BetterMinecraft;
import dev.dimasik.client.system.CameraPosEvent;
import dev.dimasik.client.system.FlyMotionTracker;
import dev.dimasik.client.system.GameEvents;
import dev.dimasik.client.system.CameraAccessor;
import dev.dimasik.client.system.EmbeddedPackState;
import dev.dimasik.client.system.AspectRatioEvent;
import dev.dimasik.client.system.AimAssistRotationEvent;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin implements CameraAccessor {
   @Shadow
   private float eyeHeight;
   @Shadow
   private float eyeHeightOld;
   @Shadow
   private Quaternionf rotation;
   @Shadow
   private float xRot;
   @Shadow
   private float yRot;
   @Shadow
   @Final
   private static Vector3fc FORWARDS;
   @Shadow
   @Final
   private static Vector3fc UP;
   @Shadow
   @Final
   private static Vector3fc LEFT;
   @Shadow
   private Vector3f forwards;
   @Shadow
   private Vector3f up;
   @Shadow
   private Vector3f left;
   @Shadow
   private int matrixPropertiesDirty;
   @Unique
   private int dimasik$rotationCalls;
   @Unique
   private float hmiPitch;
   @Unique
   private float hmiYaw;
   @Unique
   private float hmiRoll;
   @Unique
   private float hmiX;
   @Unique
   private float hmiY;
   @Unique
   private float hmiZ;
   @Unique
   private CameraType perspective;
   @Unique
   private CameraType transitionFrom;
   @Unique
   private CameraType transitionTo;
   @Unique
   private Vec3 frameStartPosition = Vec3.ZERO;
   @Unique
   private Vec3 frameAnchor = Vec3.ZERO;
   @Unique
   private Vec3 transitionStartOffset = Vec3.ZERO;
   @Unique
   private long transitionStartedAt;
   @Unique
   private long transitionDurationNanos;
   @Unique
   private float transitionStartYaw;
   @Unique
   private float transitionStartPitch;
   @Unique
   private boolean pendingOffsetCapture;
   private static final String DO_BARREL_ROLL = "do_a_barrel_roll";
   private static final float value = (float) Math.PI;
   private static final float value2 = (float) (Math.PI / 180.0);
   private static final float value3 = (float) (Math.PI / 180.0);
   private static final float value4 = (float) (Math.PI / 180.0);
   private static final String DO_BARREL_ROLL2 = "do_a_barrel_roll";
   private static final double amount = 1.0E-4;
   private static final double amount2 = 1.0E-4;
   private static final double TEXT_1 = 0.15;
   private static final double TEXT_2 = 0.85;
   private static final double TEXT_3 = 1.25;
   private static final double TEXT_4 = 0.5;
   private static final double TEXT_5 = 0.12;
   private static final double TEXT_6 = 3.0;
   private static final float TEXT_7 = 180.0F;
   private static final float TEXT_8 = 360.0F;

   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Override
   public void hMI5_0$applyRotation() {
      this.rotation.add(Axis.XP.rotationDegrees(this.hmiPitch));
      this.rotation.add(Axis.YP.rotationDegrees(this.hmiYaw));
      this.rotation.add(Axis.ZP.rotationDegrees(this.hmiRoll));
   }

   @Override
   public void hMI5_0$setRotationValues(float var1, float var2, float var3) {
      this.hmiPitch = var1;
      this.hmiYaw = var2;
      this.hmiRoll = var3;
   }

   @Override
   public void hMI5_0$setPosValues(float var1, float var2, float var3) {
      this.hmiX = var1;
      this.hmiY = var2;
      this.hmiZ = var3;
   }

   @Inject(method = "setRotation", at = @At("HEAD"), cancellable = true)
   private void hmiSetRotation(float var1, float var2, CallbackInfo var3) {
      if (EmbeddedPackState.isSwingAnimationEnabled() && !FabricLoader.getInstance().isModLoaded(DO_BARREL_ROLL)) {
         this.xRot = var2;
         this.yRot = var1;
         this.rotation.rotationYXZ(value - (var1 + this.hmiYaw) * value2, (-var2 + this.hmiPitch) * value3, this.hmiRoll * value4);
         FORWARDS.rotate(this.rotation, this.forwards);
         UP.rotate(this.rotation, this.up);
         LEFT.rotate(this.rotation, this.left);
         this.matrixPropertiesDirty |= 3;
         var3.cancel();
      }
   }

   @Inject(method = "setPosition(DDD)V", at = @At("HEAD"), cancellable = true)
   private void hmiSetPos(double var1, double var3, double var5, CallbackInfo var7) {
      if (EmbeddedPackState.isSwingAnimationEnabled() && !FabricLoader.getInstance().isModLoaded(DO_BARREL_ROLL2)) {
         this.setPosition(new Vec3(var1 + this.hmiX, var3 + this.hmiY, var5 + this.hmiZ));
         var7.cancel();
      }
   }

   @Unique
   private static Vec3 shoulderSlideOffset(Vec3 var0, Vec3 var1, float var2) {
      double var3 = Math.sqrt(var0.x * var0.x + var0.z * var0.z);
      double var5 = Math.sqrt(var1.x * var1.x + var1.z * var1.z);
      if (!(var3 < amount) && !(var5 < amount2)) {
         double var7 = Mth.clamp((var3 + var5) * TEXT_1, TEXT_2, TEXT_3);
         Vec3 var9 = new Vec3(var0.z / var3 * var7, Mth.lerp(TEXT_4, var0.y, var1.y) + TEXT_5, -var0.x / var3 * var7);
         double var10 = 1.0 - var2;
         double var12 = var10 * var10 * var10;
         double var14 = TEXT_6 * var10 * var2;
         double var16 = var2 * var2 * var2;
         return new Vec3(
            var0.x * var12 + var9.x * var14 + var1.x * var16,
            var0.y * var12 + var9.y * var14 + var1.y * var16,
            var0.z * var12 + var9.z * var14 + var1.z * var16
         );
      } else {
         return var0.lerp(var1, var2);
      }
   }

   @Unique
   private static GameEvents.PerspectiveAnimationEvent perspectiveAnimation(float var0) {
      GameEvents.PerspectiveAnimationEvent var1 = new GameEvents.PerspectiveAnimationEvent(var0);
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getEventBus() != null) {
         DimasikClient.getDimasikClient().getEventBus().post(var1);
      }

      return var1;
   }

   @Inject(method = "alignWithEntity", at = @At("HEAD"))
   private void captureCameraStart(float var1, CallbackInfo var2) {
      this.dimasik$rotationCalls = 0;
      this.frameStartPosition = ((Camera)(Object)this).position();
      BetterMinecraft var3 = betterMinecraft();
      if (var3 != null) {
         var3.applyCamera(((Camera)(Object)this).entity());
      }
   }

   @Redirect(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"))
   private void hookSetRotation(Camera var1, float var2, float var3, float var4) {
      CameraType var5 = Minecraft.getInstance().options.getCameraType();
      boolean var6 = !var5.isFirstPerson();
      boolean var7 = var5.isMirrored();
      if (this.dimasik$rotationCalls++ <= 0 || !var7) {
         AimAssistRotationEvent var8 = new AimAssistRotationEvent(var2, var3);
         DimasikClient.getDimasikClient().getEventBus().post(var8);
         float var9 = var8.getValue();
         float var10 = var8.getValue2();
         Vec2 var11 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().smoothRotation(var9, var10);
         var9 = var11.x;
         var10 = var11.y;
         BetterMinecraft var12 = betterMinecraft();
         if (var12 != null) {
            Vec2 var13 = var12.smoothCamera(var9, var10);
            var9 = var13.x;
            var10 = var13.y;
         }

         if (var6 && var7) {
            var9 += TEXT_7;
            var10 = -var10;
         }

         CameraType var20 = !var6 ? CameraType.FIRST_PERSON : (var7 ? CameraType.THIRD_PERSON_FRONT : CameraType.THIRD_PERSON_BACK);
         this.beginPerspectiveTransition(var20);
         float var14 = this.transitionProgress();
         if (var14 < 1.0F) {
            GameEvents.PerspectiveAnimationEvent var15 = perspectiveAnimation(var14);
            float var16 = var15.getEnabled3() ? var15.getValue2() : 1.0F;
            float var17 = Mth.wrapDegrees(var9 - this.transitionStartYaw);
            if (this.isThirdPersonFlip() && var17 > 0.0F) {
               var17 -= TEXT_8;
            }

            var9 = this.transitionStartYaw + var17 * var16;
            var10 = Mth.lerp(var16, this.transitionStartPitch, var10);
         }

         ((Camera)(Object)this).setRotation(var9, var10);
      }
   }

   @Redirect(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setPosition(DDD)V", ordinal = 0), require = 1)
   private void redirectSetPos(Camera var1, double var2, double var4, double var6, float var8) {
      Minecraft var9 = Minecraft.getInstance();
      Entity var10 = var1.entity();
      if (var10 == null) {
         FlyMotionTracker.reset();
         Vec3 var18 = new Vec3(var2, var4, var6);
         this.frameAnchor = var18;
         var1.setPosition(var18);
      } else {
         Vec3 var11 = new Vec3(
            Mth.lerp(var8, var10.xo, var10.getX()),
            Mth.lerp(var8, var10.yo, var10.getY()) + Mth.lerp(var8, this.eyeHeightOld, this.eyeHeight),
            Mth.lerp(var8, var10.zo, var10.getZ())
         );
         DimasikClient var12 = DimasikClient.getDimasikClient();
         if (var12 != null && var12.getEventBus() != null && var12.getClientManagerRegistry() != null && var12.getClientManagerRegistry().getManager() != null) {
            FreeCam var13 = var12.getClientManagerRegistry().getManager().getFreeCam();
            boolean var14 = var9.options.getCameraType().isFirstPerson() && var10 == var9.player && !var13.isEnabled() && this.transitionProgress() >= 1.0F;
            if (var14 && var10 instanceof LocalPlayer var15) {
               var11 = FlyMotionTracker.track(var15, var11);
            } else {
               FlyMotionTracker.reset();
            }

            CameraPosEvent var19 = new CameraPosEvent(var11, var8);
            var12.getEventBus().post(var19);
            Vec3 var16 = var13.lerpPosition(var19.getPosition());
            BetterMinecraft var17 = betterMinecraft();
            if (var17 != null) {
               var16 = var17.smoothCamera(var16);
            }

            this.frameAnchor = var16;
            var1.setPosition(var16);
         } else {
            FlyMotionTracker.reset();
            this.frameAnchor = var11;
            var1.setPosition(var11);
         }
      }
   }

   @Inject(method = "alignWithEntity", at = @At("TAIL"))
   private void animatePerspective(float var1, CallbackInfo var2) {
      Camera var3 = (Camera)(Object)this;
      float var4 = this.transitionProgress();
      if (!(var4 >= 1.0F)) {
         GameEvents.PerspectiveAnimationEvent var5 = perspectiveAnimation(var4);
         if (!var5.getEnabled3()) {
            this.transitionStartedAt = 0L;
            this.pendingOffsetCapture = false;
         } else {
            if (this.pendingOffsetCapture) {
               this.transitionStartOffset = this.frameStartPosition.subtract(this.frameAnchor);
               this.pendingOffsetCapture = false;
            }

            Vec3 var6 = var3.position().subtract(this.frameAnchor);
            float var7 = var5.getValue2();
            Vec3 var8;
            if (this.isThirdPersonFlip()) {
               var8 = shoulderSlideOffset(this.transitionStartOffset, var6, var7);
            } else {
               var8 = this.transitionStartOffset.lerp(var6, var7);
            }

            var3.setPosition(this.frameAnchor.add(var8));
         }
      }
   }

   @Unique
   private boolean isThirdPersonFlip() {
      return this.transitionFrom != null
         && !this.transitionFrom.isFirstPerson()
         && this.transitionTo != null
         && !this.transitionTo.isFirstPerson()
         && this.transitionFrom != this.transitionTo;
   }

   @Unique
   private void beginPerspectiveTransition(CameraType var1) {
      if (this.perspective == null) {
         this.perspective = var1;
         this.transitionFrom = var1;
         this.transitionTo = var1;
      } else if (this.perspective != var1) {
         Camera var2 = (Camera)(Object)this;
         this.transitionFrom = this.perspective;
         this.transitionTo = var1;
         this.perspective = var1;
         GameEvents.PerspectiveAnimationEvent var3 = perspectiveAnimation(0.0F);
         if (!var3.getEnabled3()) {
            this.transitionStartedAt = 0L;
            this.transitionDurationNanos = 0L;
            this.pendingOffsetCapture = false;
         } else {
            this.transitionDurationNanos = Math.max(1L, var3.getTime());
            this.transitionStartedAt = System.nanoTime();
            this.transitionStartYaw = var2.yRot();
            this.transitionStartPitch = var2.xRot();
            this.pendingOffsetCapture = true;
         }
      }
   }

   @Unique
   private float transitionProgress() {
      return this.transitionStartedAt != 0L && this.transitionDurationNanos > 0L
         ? Mth.clamp((float)(System.nanoTime() - this.transitionStartedAt) / (float)this.transitionDurationNanos, 0.0F, 1.0F)
         : 1.0F;
   }

   @Inject(method = "getMaxZoom", at = @At("HEAD"), cancellable = true)
   private void clipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      BetterMinecraft var3 = betterMinecraft();
      if (var3 != null && var3.getEnabled4() && var3.cameraThroughWalls.getValue()) {
         var2.setReturnValue(var1);
      } else {
         RemovalFeatureEvent var4 = new RemovalFeatureEvent(RemovalFeatureEvent.RemovableFeature.CAMERA_CLIP);
         DimasikClient.getDimasikClient().getEventBus().post(var4);
         if (var4.getEnabled()) {
            var2.setReturnValue(var1);
         }
      }
   }

   @Unique
   private static BetterMinecraft betterMinecraft() {
      DimasikClient var0 = DimasikClient.getDimasikClient();
      return var0 != null && var0.getClientManagerRegistry() != null && var0.getClientManagerRegistry().getManager() != null ? var0.getClientManagerRegistry().getManager().getBetterMinecraft() : null;
   }

   @ModifyArg(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"), index = 0)
   private float customCameraZoom(float var1) {
      BetterMinecraft var2 = betterMinecraft();
      return var2 == null ? var1 : var2.scaleCameraDistance(var1);
   }

   @ModifyArg(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;move(FFF)V", ordinal = 0), index = 2)
   private float customCameraShoulder(float var1) {
      BetterMinecraft var2 = betterMinecraft();
      return var2 != null && var2.getEnabled4() ? var2.smeschenieKameryX.getValue() : var1;
   }

   @ModifyArgs(method = "setupPerspective", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Projection;setupPerspective(FFFFF)V"))
   private void dimasik$aspectRatio(Args var1) {
      float var2 = (Float)var1.get(3);
      float var3 = (Float)var1.get(4);
      AspectRatioEvent var4 = new AspectRatioEvent(var2 / var3);
      if (DimasikClient.getDimasikClient() != null) {
         DimasikClient.getDimasikClient().getEventBus().post(var4);
      }

      var1.set(3, var3 * var4.getValue());
   }
}
