package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.MouseClickEvent;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.MouseTurnEvent;
import dev.dimasik.client.system.MouseDeltaEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
   @Shadow
   private double accumulatedDX;
   @Shadow
   private double accumulatedDY;

   @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
   private void onMouseButton(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      DimasikClient.getDimasikClient().getEventBus().post(new KeyInputEvent(var3.button(), var4));
      Minecraft var6 = Minecraft.getInstance();
      if (var4 == 1 && var6.gui.screen() != null) {
         Vector2f var7 = WorldToScreen.toGuiCoords(var6.mouseHandler.xpos(), var6.mouseHandler.ypos());
         MouseClickEvent var8 = new MouseClickEvent(var7.x, var7.y, var3.button());
         DimasikClient.getDimasikClient().getEventBus().post(var8);
         if (var8.getEnabled()) {
            var5.cancel();
         }
      }
   }

   @Inject(method = "handleAccumulatedMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MouseHandler;turnPlayer(D)V", shift = Shift.AFTER))
   private void accumulateMove(CallbackInfo var1) {
      MouseDeltaEvent var2 = new MouseDeltaEvent(this.accumulatedDX, this.accumulatedDY);
      DimasikClient.getDimasikClient().getEventBus().post(var2);
   }

   @Redirect(method = "turnPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
   public void changeLookDirection(LocalPlayer var1, double var2, double var4) {
      MouseTurnEvent var6 = new MouseTurnEvent((float)var2, (float)var4);
      DimasikClient.getDimasikClient().getEventBus().post(var6);
      if (!var6.getEnabled()) {
         var1.turn(var2, var4);
      }
   }
}
