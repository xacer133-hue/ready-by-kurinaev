package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.player.Player;

public final class SilentHotbar implements MinecraftAccess {
   private int count = -1;
   private int count2 = -1;
   private int count3 = -1;
   private Player player;

   private static void setSlot(int var0) {
      mc.player.getInventory().setSelectedSlot(var0);
      mc.gameMode.ensureHasSentCarriedItem();
      if (DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount() != var0) {
         mc.player.connection.send(new ServerboundSetCarriedItemPacket(var0));
      }
   }

   public void reset() {
      if (this.count != -1
         && mc.player != null
         && mc.player == this.player
         && mc.gameMode != null
         && mc.player.getInventory().getSelectedSlot() == this.count2) {
         setSlot(this.count);
      }

      this.count = this.count2 = this.count3 = -1;
      this.player = null;
   }

   public boolean selectSlot(int var1, boolean var2) {
      if (mc.player != null && mc.gameMode != null && var1 >= 0 && var1 <= 8) {
         if (this.player != mc.player) {
            this.count = this.count2 = this.count3 = -1;
            this.player = mc.player;
         }

         int var3 = mc.player.getInventory().getSelectedSlot();
         boolean var4 = this.count2 != var1 || var3 != var1 || DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount() != var1;
         if (this.count == -1 || var3 != this.count2) {
            this.count = var3;
         }

         this.count2 = var1;
         if (var4) {
            this.count3 = mc.player.tickCount;
         }

         setSlot(var1);
         return !var2 || mc.player.tickCount > this.count3;
      } else {
         return false;
      }
   }
}
