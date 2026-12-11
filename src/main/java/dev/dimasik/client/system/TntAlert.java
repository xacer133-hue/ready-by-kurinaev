package dev.dimasik.client.system;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;

public class TntAlert extends TotemHandler {
   private static final String DINAMIT = "Динамит";

   @Override
   public boolean shouldPlaceAnchor() {
      if (!this.autoTotem.getProverki().isOptionEnabled(DINAMIT)) {
         return false;
      }

      for (Entity var2 : mc.level.entitiesForRendering()) {
         if (var2 instanceof PrimedTnt var3 && var3.distanceTo(mc.player) <= this.autoTotem.getDistanceDinamita().getValue()) {
            return true;
         }

         if (var2 instanceof MinecartTNT var4 && var4.distanceTo(mc.player) <= this.autoTotem.getDistanceDinamita().getValue()) {
            return true;
         }
      }

      return false;
   }
}
