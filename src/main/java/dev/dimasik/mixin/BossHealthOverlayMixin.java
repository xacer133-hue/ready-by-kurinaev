package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.dimasik.client.system.OptimizationFlags;
import dev.dimasik.client.system.HudLayoutScaler;
import dev.dimasik.client.system.RemovalFeatureEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossHealthOverlay.class)
public class BossHealthOverlayMixin {
   private static final float TEXT_1 = 9.0F;
   private static final float TEXT_2 = 19.0F;

   @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
   private void render(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (OptimizationFlags.isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.BOSSBAR)) {
         var2.cancel();
      }
   }

   @ModifyConstant(method = "extractRenderState", constant = @Constant(intValue = 12))
   private int dimas$shiftBossBarY(int var1) {
      HudLayoutScaler.update18();
      int var2 = Math.max(1, ((BossHealthOverlayMixin_2)this).getBossBars().size());
      return var1 + Math.round(HudLayoutScaler.getOffset(var1 - TEXT_1, var2 * TEXT_2));
   }

   @ModifyExpressionValue(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;guiHeight()I"))
   private int dimas$allowBossBarBelowTab(int var1) {
      return HudLayoutScaler.isActive() ? var1 * 3 : var1;
   }
}
