package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.BlockOverlay;
import dev.dimasik.client.module.render.FogAtmosphere;
import dev.dimasik.client.module.render.FullBright;
import dev.dimasik.client.module.render.Hands;
import dev.dimasik.client.module.render.Invoker;
import dev.dimasik.client.module.render.MotionBlur;
import dev.dimasik.client.module.render.Rain;
import dev.dimasik.client.module.render.ShaderMist;
import dev.dimasik.client.module.render.ViewModel;
import dev.dimasik.client.system.GeometryBatch;
import dev.dimasik.client.system.RenderEvent;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.WorldEffectsRenderer;
import dev.dimasik.client.system.RenderHooks;
import dev.dimasik.client.system.PrismaticChamsRenderer;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EmbeddedPackState;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.AuraEffectsRenderer;
import dev.dimasik.client.system.EmbeddedPackInitializer;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin implements WorldEffectsRenderer {
   @Shadow
   @Final
   private FeatureRenderDispatcher featureRenderDispatcher;
   @Shadow
   @Final
   private SubmitNodeStorage handAndScreenSubmitNodeStorage;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Unique
   private final Matrix4f fogProjection = new Matrix4f();
   @Unique
   private DeltaTracker worldEffectsTickCounter;
   @Unique
   private WorldRenderEvent worldEffectsEvent;
   private static final double TEXT_1 = 0.05;

   @Inject(method = "render", at = @At("HEAD"))
   private void hmiDeltaTime(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      EmbeddedPackState.update();
      if (EmbeddedPackState.isSwingAnimationEnabled()) {
         float var4 = (float)GLFW.glfwGetTime();
         EmbeddedPackInitializer.value3 = var4 - EmbeddedPackInitializer.value2;
         EmbeddedPackInitializer.value2 = var4;
         if (Minecraft.getInstance().isPaused()) {
            EmbeddedPackInitializer.value3 = 0.0F;
         } else {
            EmbeddedPackInitializer.value3 = (float)Math.min(TEXT_1, EmbeddedPackInitializer.value3);
         }
      }
   }

   @Inject(method = "displayItemActivation", at = @At("HEAD"), cancellable = true)
   private void showFloatingItem(ItemStack var1, CallbackInfo var2) {
      if (var1.is(Items.TOTEM_OF_UNDYING) && OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.TOTEM)) {
         var2.cancel();
      }
   }

   @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
   private void tiltViewWhenHurt(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.HURT_TIME)) {
         var3.cancel();
      }
   }

   @Inject(method = "extractOptions", at = @At("TAIL"))
   private void dimasik$removeNauseaDistortion(CallbackInfo var1) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.BAD_EFFECTS)) {
         this.minecraft.gameRenderer.gameRenderState().optionsRenderState.screenEffectScale = 0.0F;
      }
   }

   @Inject(method = "shouldRenderBlockOutline", at = @At("HEAD"), cancellable = true)
   private void hideVanillaBlockOutline(CallbackInfoReturnable<Boolean> var1) {
      if (BlockOverlay.shouldRender()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "renderLevel", at = @At("HEAD"))
   private void resetChamsFrameState(DeltaTracker var1, CallbackInfo var2) {
      PrismaticChamsRenderer.reset();
   }

   @Inject(
      method = "renderLevel",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V")
   )
   private void applyMotionBlurBeforeHands(DeltaTracker var1, CallbackInfo var2, @Local(ordinal = 0) Matrix4f var3) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         MotionBlur var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getMotionBlur();
         if (var4 != null) {
            var4.captureMatrices(var3, this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
         }
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
         shift = Shift.BEFORE
      )
   )
   private void flushBeforeHandsCapture(DeltaTracker var1, CallbackInfo var2) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Hands var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHands();
         if (var3 != null && var3.shouldRender()) {
            this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
            GeometryBatch.getImpl().flush();
         }
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
         shift = Shift.AFTER
      )
   )
   private void flushAndCompositeHands(DeltaTracker var1, CallbackInfo var2) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Hands var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHands();
         ViewModel var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getViewModel();
         boolean var5 = var4 != null && ViewModel.enabled5;
         boolean var6 = var3 != null && Hands.enabled3;
         if (var5 || var6) {
            this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
            GeometryBatch.getImpl().flush();
            if (var5) {
               var4.disable6();
            } else {
               var3.release();
            }
         }
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V"
      )
   )
   private void compositeTargetEspCube(DeltaTracker var1, CallbackInfo var2) {
      if (AuraEffectsRenderer.getEnabled9()) {
         this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
         GeometryBatch.getImpl().flush();
         AuraEffectsRenderer.applyGlowBlur();
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )
   )
   private void hook(DeltaTracker var1, CallbackInfo var2, @Local(ordinal = 0) Matrix4f var3) {
      Matrix4f var4 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
      this.fogProjection.set(var3);
      this.worldEffectsTickCounter = var1;
      this.worldEffectsEvent = null;
      WorldToScreen.setMatrices(var4, var3);
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         FullBright var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFullBright();
         if (var5 != null && var5.isEnabled()) {
            var5.updateLighting(var1.getGameTimeDeltaPartialTick(false));
         }
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )
   )
   private void renderWorldEffectsFallback(DeltaTracker var1, CallbackInfo var2) {
      this.dimasik$renderWorldEffects();
      this.renderSceneEffects();
   }

   @Unique
   private void renderSceneEffects() {
      WorldRenderEvent var1 = this.worldEffectsEvent;
      this.worldEffectsEvent = null;
      if (var1 != null) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
            ModuleManager var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
            FogAtmosphere var3 = var2.getFogAtmosphere();
            if (var3 != null) {
               var3.renderFog(var1.getMatrix(), var1.getMatrix2(), var1.getDeltaTracker());
            }

            Ambience var4 = var2.getAmbience();
            if (var4 != null) {
               var4.render(var1.getMatrix(), var1.getMatrix2(), var1.getDeltaTracker());
            }
         }

         DimasikClient.getDimasikClient().getEventBus().post(new RenderEvent(var1));
         GeometryBatch.getImpl().flush();
      }
   }

   @Override
   public void dimasik$renderWorldEffects() {
      if (this.worldEffectsTickCounter != null && !Rain.getEnabled6()) {
         DeltaTracker var1 = this.worldEffectsTickCounter;
         this.worldEffectsTickCounter = null;
         Matrix4f var2 = new Matrix4f(this.fogProjection);
         if (!ConfigLoadingState.isLoading()) {
            Matrix4f var3 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
            if (DimasikClient.getDimasikClient() != null) {
               PrismaticChamsRenderer.flush();
               if (DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
                  Ambience var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
                  if (var4 != null) {
                     var4.renderWorld(var2, var3, var1);
                  }

                  ShaderMist var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getShaderMist();
                  if (var5 != null) {
                     var5.render(var2, var3, var1);
                  }

                  if (var4 != null) {
                     var4.renderComposite(var2, var3, RenderSystem.getShaderFog());
                     var4.renderComposite(var2, var3);
                  }
               }

               AuraEffectsRenderer.beginFrame();
               Aura var10 = null;
               if (DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
                  var10 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
               }

               PoseStack var11 = new PoseStack();
               var11.mulPose(new Matrix4f(var3));
               GeometryBatch.GeometryBatchImpl var6 = GeometryBatch.getImpl();
               Vec3 var7 = MinecraftAccess.mc.gameRenderer.mainCamera().position();
               float var8 = var1.getGameTimeDeltaPartialTick(false);
               PrismaticChamsRenderer.render();
               WorldRenderEvent var9 = new WorldRenderEvent(var1, var11, var6, var7, var8, new Matrix4f(var2), new Matrix4f(var3));
               this.worldEffectsEvent = var9;
               DimasikClient.getDimasikClient().getEventBus().post(var9);
               var6.flush(RenderTypes.lines());
               var6.flush(XrayRenderTypes.renderType);
               var6.flush(XrayRenderTypes.renderType2);
               var6.flush(Invoker.renderType);
               var6.flush(Invoker.renderType2);
               if (var10 != null && !var10.isEnabled()) {
                  AuraEffectsRenderer.render(var9);
               }
            }
         }
      }
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V", shift = Shift.AFTER))
   private void renderTargetEspAboveEntityEsp(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      AuraEffectsRenderer.endRender();
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void endRenderResources(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      RenderHooks.flush();
   }

   @Inject(method = "mainRenderTarget", at = @At("RETURN"), cancellable = true)
   private void routeHandsFramebuffer(CallbackInfoReturnable<RenderTarget> var1) {
      if (Rain.getEnabled6() && Rain.getRenderTarget2() != null) {
         var1.setReturnValue(Rain.getRenderTarget2());
      } else if (ViewModel.enabled5 && ViewModel.renderTarget != null) {
         var1.setReturnValue(ViewModel.renderTarget);
      } else if (Hands.enabled3 && Hands.renderTarget != null) {
         var1.setReturnValue(Hands.renderTarget);
      }
   }

   @WrapOperation(
      method = "extract",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V")
   )
   private void dimasik$deferGui(Gui var1, DeltaTracker var2, boolean var3, boolean var4, Operation<Void> var5) {
      this.minecraft.gameRenderer.gameRenderState().guiRenderState.isHudHidden = var1.hud.isHidden();
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"))
   private void dimasik$extractGuiBeforeDrawing(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      boolean var4 = this.minecraft.isGameLoadFinished();
      this.minecraft.gui.extractRenderState(var1, var4 && var2 && this.minecraft.level != null, var4);
   }
}
