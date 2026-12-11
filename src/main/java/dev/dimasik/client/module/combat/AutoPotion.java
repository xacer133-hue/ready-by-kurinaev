package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.LinearRotationSmoother;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.AABB;

public final class AutoPotion extends Module {
   private final CheckboxSetting onlyPriPvp;
   private final ItemListSetting chtoThrow;
   private final LinearRotationSmoother linearRotationSmoother;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private int count;
   private boolean enabled3;
   private boolean enabled22;
   private UUID uUID;
   private static final String AUTO_POTION = "Auto Potion";
   private static final String AVTOMATICHESKI_ISPOLZUET_ZELYA = "Автоматически использует зелья, бросая их под себя";
   private static final String ONLY_PRI_PVP = "Только при пвп";
   private static final String CHTO_THROW = "Что кидать?";
   private static final String SILKA = "Силка";
   private static final String SKORKA = "Скорка";
   private static final String OGNESTOYKA = "Огнестойка";
   private static final String ISTSELENIE = "Исцеление";
   private static final String SKORKA2 = "Скорка";
   private static final String SILKA2 = "Силка";
   private static final String OGNESTOYKA2 = "Огнестойка";
   private static final String ISTSELENIE2 = "Исцеление";
   private static final float TEXT_12 = 90.0F;
   private static final float TEXT_22 = 90.0F;
   private static final double TEXT_32 = -0.5;

   private int findPotionSlot(boolean var1, Holder<MobEffect> var2) {
      int var3 = var1 ? 9 : 36;

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = mc.player.getInventory().getItem(var4);
         if (this.hasPotionEffect(var5, var2)) {
            return var4;
         }
      }

      return -1;
   }

   private boolean hasSpaceAbove() {
      if (mc.player.getY() < 0.0) {
         return false;
      }

      AABB var1 = mc.player.getBoundingBox().move(0.0, TEXT_32, 0.0);
      return !mc.level.getBlockCollisions(mc.player, var1).iterator().hasNext();
   }

   private void useHealthPotion(List<Integer> var1, boolean var2) {
      if (var2 && !(mc.player.getHealth() >= mc.player.getMaxHealth())) {
         this.collectPotionSlots(var1, MobEffects.INSTANT_HEALTH);
      }
   }

   @Override
   public void onEnable() {
      this.count = 20;
      this.enabled3 = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.disable4();
      this.count = 20;
      super.onDisable();
   }

   private void usePotionIfNeeded(List<Integer> var1, boolean var2, Holder<MobEffect> var3) {
      if (var2 && !mc.player.hasEffect(var3)) {
         this.collectPotionSlots(var1, var3);
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         this.count++;
         ArrayList var2 = new ArrayList();
         this.usePotionIfNeeded(var2, this.chtoThrow.isOptionEnabled(SKORKA2), MobEffects.SPEED);
         this.usePotionIfNeeded(var2, this.chtoThrow.isOptionEnabled(SILKA2), MobEffects.STRENGTH);
         this.usePotionIfNeeded(var2, this.chtoThrow.isOptionEnabled(OGNESTOYKA2), MobEffects.FIRE_RESISTANCE);
         this.useHealthPotion(var2, this.chtoThrow.isOptionEnabled(ISTSELENIE2));
         if (this.onlyPriPvp.getValue() && !this.enabled22) {
            this.disable4();
         } else if (this.count >= 20 && !this.hasSpaceAbove() && !var2.isEmpty()) {
            this.linearRotationSmoother.setTarget(mc.player.getYRot(), TEXT_12);
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.linearRotationSmoother, 10, 1)) {
               this.enabled3 = true;
               if (!(Math.abs(TEXT_22 - mc.player.getXRot()) > 1.0F)) {
                  int var3 = mc.player.getInventory().getSelectedSlot();

                  for (int var5 : (Iterable<Integer>) (Iterable) var2) {
                     if (var5 < 9) {
                        ItemActionUtil.selectSlot(var5);
                        mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                     } else {
                        mc.gameMode.handleContainerInput(0, var5, var3, ContainerInput.SWAP, mc.player);
                        ItemActionUtil.selectSlot(var3);
                        mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                        mc.gameMode.handleContainerInput(0, var5, var3, ContainerInput.SWAP, mc.player);
                     }
                  }

                  ItemActionUtil.selectSlot(var3);
                  this.count = 0;
                  this.disable4();
               }
            }
         } else {
            this.disable4();
         }
      }
   }

   private boolean hasPotionEffect(ItemStack var1, Holder<MobEffect> var2) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.SPLASH_POTION)) {
         PotionContents var3 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         if (var3 == null) {
            return false;
         }

         for (MobEffectInstance var5 : var3.getAllEffects()) {
            if (var5.getEffect().equals(var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void disable4() {
      if (this.enabled3) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation(this.linearRotationSmoother);
         this.enabled3 = false;
      }
   }

   public AutoPotion() {
      super(AUTO_POTION, AVTOMATICHESKI_ISPOLZUET_ZELYA, Category.COMBAT);
      this.onlyPriPvp = new CheckboxSetting(ONLY_PRI_PVP, true);
      this.chtoThrow = new ItemListSetting(
         CHTO_THROW,
         new ModuleOption(SILKA, true),
         new ModuleOption(SKORKA, true),
         new ModuleOption(OGNESTOYKA, true),
         new ModuleOption(ISTSELENIE, true)
      );
      this.linearRotationSmoother = new LinearRotationSmoother();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacket;
      this.count = 20;
      this.addSettings(this.onlyPriPvp, this.chtoThrow);
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundBossEventPacket var2) {
         var2.dispatch(new Handler() {
            public static final String PVP = "pvp";
            public static final String U_VAS_OSTALOS = "у вас осталось";

            public void remove(UUID var1) {
               if (AutoPotion.this.uUID != null && AutoPotion.this.uUID.equals(var1)) {
                  AutoPotion.this.enabled22 = false;
                  AutoPotion.this.uUID = null;
               }
            }

            public void add(UUID var1, Component var2x, float var3, BossBarColor var4, BossBarOverlay var5, boolean var6, boolean var7, boolean var8) {
               String var9 = StringUtil.stripColor(var2x.getString()).toLowerCase(Locale.ROOT);
               if (var9.contains(PVP) || var9.contains(U_VAS_OSTALOS)) {
                  AutoPotion.this.enabled22 = true;
                  AutoPotion.this.uUID = var1;
               }
            }
         });
      }
   }

   private void collectPotionSlots(List<Integer> var1, Holder<MobEffect> var2) {
      int var3 = this.findPotionSlot(true, var2);
      if (var3 != -1) {
         var1.add(var3);
      } else {
         int var4 = this.findPotionSlot(false, var2);
         if (var4 != -1) {
            var1.add(var4);
         }
      }
   }
}
