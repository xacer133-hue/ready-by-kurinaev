package dev.dimasik.client.system;

import net.minecraft.world.effect.MobEffects;

public class GoldenHearts extends TotemHandler {
   private static final String ZOLOTYE_SERDTSA = "Золотые сердца";

   @Override
   public boolean shouldPlaceAnchor() {
      float var1 = mc.player.isFallFlying() ? this.autoTotem.getHealthElitre().getValue() : this.autoTotem.getHealth().getValue();
      return this.getEffectiveHealth() <= var1;
   }

   private float getEffectiveHealth() {
      float var1 = mc.player.getHealth();
      if (this.autoTotem.getProverki().isOptionEnabled(ZOLOTYE_SERDTSA) && mc.player.hasEffect(MobEffects.ABSORPTION)) {
         var1 += mc.player.getAbsorptionAmount();
      }

      return var1;
   }
}
