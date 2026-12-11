package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.ConfigLoadingState;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {
   private static final String TEXT_1 = "/";

   @Inject(method = "clickCommandAction", at = @At("HEAD"), cancellable = true)
   private static void dimasik$runClientCommand(LocalPlayer var0, String var1, @Nullable Screen var2, CallbackInfo var3) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null) {
         String var4 = var1.startsWith(TEXT_1) ? var1.substring(1) : var1;
         String var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().getCharacter().toString();
         if (var4.startsWith(var5)) {
            if (!ConfigLoadingState.isLoading()) {
               DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().handleCommand(var4);
               var3.cancel();
            }
         }
      }
   }
}
