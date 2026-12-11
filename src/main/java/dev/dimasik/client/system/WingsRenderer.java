package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;

public final class WingsRenderer extends ClientListener {
   private final Map<UUID, PlayerWingAnimator> map = new HashMap<>();
   private final Map<UUID, PetCosmetic> map2 = new HashMap<>();
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<WorldRenderEvent> eventListener2 = this::onWorldRender;
   private static final float TEXT_1 = 0.01F;

   private PetCosmetic getPetCosmetic(Player var1) {
      PetCosmetic var2 = CosmeticsSettings.resolvePet(var1, CosmeticCategory.PETS);
      return var2 != null && var2.attach().isWorld() ? var2 : null;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.level != null) {
         for (Player var3 : mc.level.players()) {
            if (var3 != null && !var3.isRemoved() && this.hasWings(var3)) {
               PlayerWingAnimator var4 = this.map.get(var3.getUUID());
               PetCosmetic var5 = this.map2.get(var3.getUUID());
               if (var4 != null && var5 != null) {
                  float var6 = mc.player != null && var3.getUUID().equals(mc.player.getUUID()) ? CosmeticsSettings.getEmoteAnimation() : 1.0F;
                  if (!(var6 < TEXT_1)) {
                     var4.render(var1.getPoseStack(), var1.getGeometryBatch(), var1.getPosition(), var1.getValue(), var5, var6);
                  }
               }
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.level == null) {
         this.map.values().forEach(PlayerWingAnimator::reset);
         this.map.clear();
         this.map2.clear();
      } else {
         HashSet var2 = new HashSet();

         for (Player var4 : mc.level.players()) {
            if (var4 != null && !var4.isRemoved() && this.hasWings(var4)) {
               PetCosmetic var5 = this.getPetCosmetic(var4);
               if (var5 != null) {
                  var2.add(var4.getUUID());
                  this.map2.put(var4.getUUID(), var5);
                  this.map.computeIfAbsent(var4.getUUID(), var0 -> new PlayerWingAnimator()).update4(var4);
               }
            }
         }

         this.map.entrySet().removeIf(var2x -> {
            if (var2.contains(var2x.getKey())) {
               return false;
            }

            var2x.getValue().reset();
            this.map2.remove(var2x.getKey());
            return true;
         });
      }
   }

   private boolean hasWings(Player var1) {
      return CosmeticsSettings.isCosmeticsVisible(var1, mc);
   }
}
