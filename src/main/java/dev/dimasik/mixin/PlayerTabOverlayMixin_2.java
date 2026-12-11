package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.GameEvents;
import dev.dimasik.client.system.HudLayoutScaler;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
public class PlayerTabOverlayMixin_2 {
   @Shadow
   private Component footer;
   @Shadow
   private Component header;
   @Unique
   private Component dimas$originalFooter;
   @Unique
   private Component dimas$originalHeader;
   @Unique
   private Component dimas$sourceFooter;
   @Unique
   private Component dimas$sourceHeader;
   @Unique
   private Component dimas$protectedFooter;
   @Unique
   private Component dimas$protectedHeader;
   @Unique
   private boolean dimas$animationMatrixPushed;
   @Unique
   private final WeakHashMap<PlayerInfo, Component> dimas$sourceNameCache = new WeakHashMap<>();
   @Unique
   private final WeakHashMap<PlayerInfo, Component> dimas$protectedNameCache = new WeakHashMap<>();
   @Unique
   private int dimas$protectionSignature;
   @Unique
   private boolean dimas$nameProtectEnabled;
   @Unique
   private UUID dimas$localPlayerUuid;
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 10.0F;

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void dimas$beginTabCapture(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      this.dimas$originalFooter = this.footer;
      this.dimas$originalHeader = this.header;
      Minecraft var6 = Minecraft.getInstance();
      this.dimas$nameProtectEnabled = NameProtectFormatter.isAvailable();
      int var7 = NameProtectFormatter.getHash();
      if (var7 != this.dimas$protectionSignature) {
         this.dimas$protectionSignature = var7;
         this.dimas$sourceNameCache.clear();
         this.dimas$protectedNameCache.clear();
         this.dimas$sourceFooter = null;
         this.dimas$sourceHeader = null;
      }

      this.dimas$localPlayerUuid = var6.player == null ? null : var6.player.getUUID();
      if (this.dimas$sourceFooter != this.footer) {
         this.dimas$sourceFooter = this.footer;
         this.dimas$protectedFooter = NameProtectFormatter.replaceComponent(this.footer);
      }

      if (this.dimas$sourceHeader != this.header) {
         this.dimas$sourceHeader = this.header;
         this.dimas$protectedHeader = NameProtectFormatter.replaceComponent(this.header);
      }

      this.footer = this.dimas$protectedFooter;
      this.header = this.dimas$protectedHeader;
      boolean var8 = var6.options != null && var6.options.keyPlayerList.isDown();
      GameEvents.StageVisibilityEvent var9 = dimas$playerListAnimation(var8);
      this.dimas$animationMatrixPushed = var9.getEnabled5();
      if (this.dimas$animationMatrixPushed) {
         float var10 = var9.getValue3();
         float var11 = var2 * TEXT_1;
         float var12 = TEXT_2;
         var1.pose().pushMatrix();
         var1.pose().translate(var11, var12);
         var1.pose().scale(var10, var10);
         var1.pose().translate(-var11, -var12);
      }

      HudLayoutScaler.updateBounds();
      NameProtectFormatter.increment();
      NameProtectFormatter.incrementDepth();
   }

   @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
   private void dimas$protectTabPlayerName(PlayerInfo var1, CallbackInfoReturnable<Component> var2) {
      Component var3 = (Component)var2.getReturnValue();
      if (var3 != null && this.dimas$nameProtectEnabled) {
         Component var4 = this.dimas$sourceNameCache.get(var1);
         Component var5 = this.dimas$protectedNameCache.get(var1);
         if (var5 == null || var4 != var3 && (var4 == null || !var4.equals(var3))) {
            boolean var6 = this.dimas$localPlayerUuid != null && var1.getProfile().id().equals(this.dimas$localPlayerUuid);
            Component var7 = var6 ? NameProtectFormatter.formatComponent(var3) : NameProtectFormatter.applyProtection(var3);
            this.dimas$sourceNameCache.put(var1, var3);
            this.dimas$protectedNameCache.put(var1, var7);
            var2.setReturnValue(var7);
         } else {
            var2.setReturnValue(var5);
         }
      }
   }

   @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"))
   private void dimas$captureTabFill(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      HudLayoutScaler.updateScale(var2, var3, var4, var5);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @Inject(method = "extractRenderState", at = @At("RETURN"))
   private void dimas$endTabCapture(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      try {
         HudLayoutScaler.update();
      } finally {
         if (this.dimas$animationMatrixPushed) {
            var1.pose().popMatrix();
            this.dimas$animationMatrixPushed = false;
         }

         this.footer = this.dimas$originalFooter;
         this.header = this.dimas$originalHeader;
         this.dimas$originalFooter = null;
         this.dimas$originalHeader = null;
         this.dimas$nameProtectEnabled = false;
         this.dimas$localPlayerUuid = null;
         NameProtectFormatter.releaseScope();
         NameProtectFormatter.decrementCount();
      }
   }

   @Unique
   private static GameEvents.StageVisibilityEvent dimas$playerListAnimation(boolean var0) {
      GameEvents.StageVisibilityEvent var1 = new GameEvents.StageVisibilityEvent(var0);
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getEventBus() != null) {
         DimasikClient.getDimasikClient().getEventBus().post(var1);
      }

      return var1;
   }
}
