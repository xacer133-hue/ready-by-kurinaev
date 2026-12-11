package dev.dimasik.mixin;

import dev.dimasik.client.system.ServerListInjector;
import java.util.List;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerList.class)
public class ServerListMixin {
   @Shadow
   @Final
   private List<ServerData> serverList;

   @Inject(method = "load", at = @At("RETURN"))
   private void dimasik$addPinnedServers(CallbackInfo var1) {
      if (ServerListInjector.injectServers(this.serverList)) {
         ((ServerList)(Object)this).save();
      }
   }

   @Inject(method = "remove", at = @At("RETURN"))
   private void dimasik$keepPinnedServers(ServerData var1, CallbackInfo var2) {
      if (ServerListInjector.isTarget(var1)) {
         ServerListInjector.injectServers(this.serverList);
      }
   }

   @Inject(method = "swap", at = @At("RETURN"))
   private void dimasik$keepPinnedOrder(int var1, int var2, CallbackInfo var3) {
      ServerListInjector.injectServers(this.serverList);
   }
}
