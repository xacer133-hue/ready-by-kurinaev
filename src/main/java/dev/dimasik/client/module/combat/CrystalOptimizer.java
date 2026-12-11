package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.InteractEvent;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.HitResult;

public class CrystalOptimizer extends Module {
   private final EventListener<InteractEvent> eventListener = this::onInteract;
   private static final String CRYSTALOPTIMIZER = "CrystalOptimizer";
   private static final String INSTANT_UBIRAET_CRYSTAL = "Мгновенно убирает кристалл на клиенте после удара";

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST) {
         if (mc.player != null && mc.level != null) {
            if (var1.getPlayer() == mc.player) {
               if (var1.getEntity() instanceof EndCrystal var3 && !var3.isRemoved()) {
                  if (!(mc.player.getAttributeValue(Attributes.ATTACK_DAMAGE) <= 0.0)) {
                     var3.remove(RemovalReason.KILLED);
                     this.resetPickEntity(var3);
                  }
               }
            }
         }
      }
   }

   public CrystalOptimizer() {
      super(CRYSTALOPTIMIZER, INSTANT_UBIRAET_CRYSTAL, Category.COMBAT);
   }

   private void resetPickEntity(EndCrystal var1) {
      if (mc.crosshairPickEntity == var1) {
         HitResult var2 = mc.player.pick(mc.player.blockInteractionRange(), 1.0F, false);
         mc.crosshairPickEntity = null;
         mc.hitResult = var2;
      }
   }
}
