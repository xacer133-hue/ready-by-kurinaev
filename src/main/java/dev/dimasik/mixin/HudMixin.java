package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.SwingAnimations;
import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.NameObfuscator;
import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.ScoreboardHud;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.RemovalFeatureEvent;
import dev.dimasik.client.system.ArmedEntityStateHolder;
import dev.dimasik.client.ui.screen.Screen_3;
import dev.dimasik.client.ui.screen.PotionSwapScreen;
import dev.dimasik.client.ui.screen.Screen_5;
import dev.dimasik.client.ui.screen.ArrowPickerScreen;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class HudMixin {
   @Shadow
   @Final
   private static Identifier POWDER_SNOW_OUTLINE_LOCATION;

   @Inject(method = "extractItemHotbar", at = @At("HEAD"), cancellable = true)
   private void hideVanillaHotbar(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (!ConfigLoadingState.isLoading()) {
         Render2DEvent.Render2DEventData var4 = new Render2DEvent.Render2DEventData(
            (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), var1
         );
         DimasikClient.getDimasikClient().getEventBus().post(var4);
         if (var4.getEnabled()) {
            var3.cancel();
         }
      }
   }

   @Inject(method = "extractTextureOverlay", at = @At("HEAD"), cancellable = true)
   private void hidePowderSnowOverlay(GuiGraphicsExtractor var1, Identifier var2, float var3, CallbackInfo var4) {
      if (var2 == POWDER_SNOW_OUTLINE_LOCATION && OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.POWDER_SNOW)) {
         var4.cancel();
      }
   }

   @Inject(method = "extractCrosshair", at = @At("HEAD"), cancellable = true)
   private void hideCrosshairInClickGui(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (!ConfigLoadingState.isLoading()) {
         if (SwingAnimations.isConfigScreen(Minecraft.getInstance().gui.screen())) {
            var3.cancel();
         } else {
            Render2DEvent.Render2DEventPayload var4 = new Render2DEvent.Render2DEventPayload(
               (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), var1
            );
            DimasikClient.getDimasikClient().getEventBus().post(var4);
            if (var4.getEnabled()) {
               var3.cancel();
            }

            if (Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen
               || Minecraft.getInstance().gui.screen() instanceof PotionSwapScreen
               || Minecraft.getInstance().gui.screen() instanceof Screen_5
               || Minecraft.getInstance().gui.screen() instanceof ArrowPickerScreen) {
               var3.cancel();
            }

            if (Minecraft.getInstance().gui.screen() instanceof Screen_3) {
               var3.cancel();
            }
         }
      }
   }

   @Inject(method = "extractCameraOverlays", at = @At("HEAD"))
   private void render(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (!ConfigLoadingState.isLoading()) {
         Render2DEvent var4 = new Render2DEvent(
            (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), var1
         );
         DimasikClient.getDimasikClient().getEventBus().post(var4);
      }
   }

   @Inject(method = "extractVignette", at = @At("HEAD"), cancellable = true)
   private void renderVignetteOverlay(GuiGraphicsExtractor var1, Entity var2, CallbackInfo var3) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.VIGNETTE)) {
         var3.cancel();
      }
   }

   @Inject(method = "extractTitle", at = @At("HEAD"), cancellable = true)
   private void renderTitleAndSubtitle(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.TITLE)) {
         var3.cancel();
      }
   }

   @Inject(
      method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void renderScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2, CallbackInfo var3) {
      NameProtectFormatter.pushDepth2();
      NameObfuscator.refresh();
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.SCOREBOARD)) {
         ScoreboardHud var5 = ScoreboardHud.getScoreboardHud();
         if (var5 != null) {
            var5.resetAnimation();
         }

         NameObfuscator.reset16();
         NameProtectFormatter.popDepth();
         var3.cancel();
      } else {
         ScoreboardHud var4 = ScoreboardHud.getScoreboardHud();
         if (var4 != null) {
            var4.render(var1);
         }
      }
   }

   @Inject(method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V", at = @At("RETURN"))
   private void endScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2, CallbackInfo var3) {
      ScoreboardHud var4 = ScoreboardHud.getScoreboardHud();
      if (var4 != null) {
         var4.endRender(var1);
      }

      NameObfuscator.reset16();
      NameProtectFormatter.popDepth();
   }

   @WrapOperation(
      method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V")
   )
   private void captureScoreboardFill(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      ScoreboardHud var8 = ScoreboardHud.getScoreboardHud();
      if (var8 != null) {
         var8.updateBounds(var2, var3, var4, var5);
      }

      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @WrapOperation(
      method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"
      )
   )
   private void decorateScoreboardText(GuiGraphicsExtractor var1, Font var2, Component var3, int var4, int var5, int var6, boolean var7, Operation<Void> var8) {
      Component var9 = NameProtectFormatter.protectComponent2(var3);
      NameObfuscator.drawObfuscatedText(var1, var2, var9, var4, var5);
      Component var10 = NameObfuscator.obfuscate(var9);
      NameProtectFormatter.incrementDepth2();

      try {
         var8.call(new Object[]{var1, var2, var10, var4, var5, var6, var7});
      } finally {
         NameProtectFormatter.popDepth2();
      }
   }

   @ModifyExpressionValue(method = "extractItemHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;getSelectedSlot()I"))
   private int replaceRenderedHotbarSlot(int var1) {
      if (ConfigLoadingState.isLoading()) {
         return var1;
      }

      ArmedEntityStateHolder var2 = ArmedEntityStateHolder.armedEntityStateHolder.withSlot(var1);
      DimasikClient.getDimasikClient().getEventBus().post(var2);
      return var2.getCount();
   }
}
