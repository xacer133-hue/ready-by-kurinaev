package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class AutoFish extends Module {
   private final CheckboxSetting avtomaticheskiBratUdochku;
   private boolean enabled3;
   private boolean enabled22;
   private int count;
   private final Stopwatch stopwatch;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private static final String AUTOFISH = "AutoFish";
   private static final String AVTOMATIZIRUET_PROTSESS_RYBALKI = "Автоматизирует процесс рыбалки";
   private static final String AVTOMATICHESKI_BRAT_UDOCHKU = "Автоматически брать удочку";
   private static final double TEXT_12 = 600.0;
   private static final double TEXT_22 = 300.0;

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.avtomaticheskiBratUdochku.getValue() && this.count == -1) {
            this.equipRod();
         }

         if (this.count != -1 && mc.player.getInventory().selected != this.count) {
            mc.player.connection.send(new ServerboundSetCarriedItemPacket(this.count));
            mc.player.getInventory().selected = this.count;
         }

         if (this.enabled3 && this.stopwatch.hasElapsed(TEXT_12)) {
            this.useRod();
            this.enabled3 = false;
            this.enabled22 = true;
            this.stopwatch.reset();
         }

         if (this.enabled22 && this.stopwatch.hasElapsed(TEXT_22)) {
            this.useRod();
            this.enabled22 = false;
            this.stopwatch.reset();
         }
      }
   }

   private void useRod() {
      if (this.count != -1) {
         if (mc.player.getInventory().getItem(this.count).is(Items.FISHING_ROD)) {
            if (mc.player.getInventory().selected != this.count) {
               mc.player.connection.send(new ServerboundSetCarriedItemPacket(this.count));
               mc.player.getInventory().selected = this.count;
            }

            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         }
      }
   }

   private void equipRod() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = mc.player.getInventory().getItem(var3);
         if (var4.is(Items.FISHING_ROD)) {
            int var5 = EnchantmentHelper.getEnchantmentsForCrafting(var4).entrySet().size();
            if (var5 > var2) {
               var2 = var5;
               var1 = var3;
            }
         }
      }

      if (var1 != -1) {
         this.count = var1;
      }
   }

   public AutoFish() {
      super(AUTOFISH, AVTOMATIZIRUET_PROTSESS_RYBALKI, Category.MISC);
      this.avtomaticheskiBratUdochku = new CheckboxSetting(AVTOMATICHESKI_BRAT_UDOCHKU, true);
      this.count = -1;
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.addSettings(this.avtomaticheskiBratUdochku);
   }

   @Override
   public void onDisable() {
      this.enabled3 = false;
      this.enabled22 = false;
      this.count = -1;
      this.stopwatch.reset();
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (var1.getPacket() instanceof ClientboundSoundPacket var2) {
            if (var2.getSound().value() == SoundEvents.FISHING_BOBBER_SPLASH) {
               this.enabled3 = true;
               this.stopwatch.reset();
            }
         }
      }
   }
}
