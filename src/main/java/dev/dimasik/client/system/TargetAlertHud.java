package dev.dimasik.client.system;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

public class TargetAlertHud extends TotemHandler {
   private final TickCooldown tickCooldown = new TickCooldown();
   private boolean enabled = false;
   private static final String KRISTALLY = "Кристаллы";
   private static final String ZOLOTYE_SERDTSA = "Золотые сердца";

   private float getHealth() {
      float var1 = mc.player.getHealth();
      if (this.autoTotem.getProverki().isOptionEnabled(ZOLOTYE_SERDTSA) && mc.player.hasEffect(MobEffects.ABSORPTION)) {
         var1 += mc.player.getAbsorptionAmount();
      }

      return var1;
   }

   @Override
   public boolean shouldPlaceAnchor() {
      if (!this.autoTotem.getProverki().isOptionEnabled(KRISTALLY)) {
         return false;
      }

      if (!this.shouldWarn()) {
         for (Entity var2 : mc.level.entitiesForRendering()) {
            if (var2 instanceof EndCrystal var3 && var3.distanceTo(mc.player) <= this.autoTotem.getDistanceKristalla().getValue()) {
               this.tickCooldown.reset();
               this.enabled = true;
               return true;
            }
         }
      }

      return this.enabled && !this.tickCooldown.hasElapsed(this.autoTotem.getDelaySvapaKristal().getValue().intValue());
   }

   private boolean shouldWarn() {
      return this.autoTotem.getNeSvapatShar().getValue()
         && mc.player.getOffhandItem().getItem() == Items.PLAYER_HEAD
         && (this.getHealth() > this.autoTotem.getHealthSharom().getValue() || !this.autoTotem.getKastomnoeHealthSharom().getValue());
   }
}
