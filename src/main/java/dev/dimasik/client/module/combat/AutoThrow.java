package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.HealthHelper;
import dev.dimasik.client.system.EventListener;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AutoThrow extends Module {
   private static final String AVTOMATICHESKIY = "Автоматический";
   private static final String BINDU = "По бинду";
   private static final long TEXT_12 = 5000000000L;
   private final MultiChoiceSetting mode;
   private final IntegerSetting button;
   private final SliderSetting healthTarget;
   private final SliderSetting distance;
   private final InventoryAction inventoryAction;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private AutoThrow.AutoThrowPhase autoThrowPhase;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private boolean enabled3;
   private boolean enabled22;
   private long time;
   private static final String AUTO_THROW = "Auto Throw";
   private static final String AVTOMATICHESKI_BROSAET_VZRYVNOE = "Автоматически бросает взрывное зелье исцеления";
   private static final String MODE = "Режим";
   private static final String AVTOMATICHESKIY2 = "Автоматический";
   private static final String BINDU2 = "По бинду";
   private static final String BUTTON = "Кнопка";
   private static final String HEALTH_TARGET = "Здоровье цели";
   private static final float TEXT_22 = 15.0F;
   private static final float TEXT_32 = 20.0F;
   private static final float TEXT_42 = 0.5F;
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_5 = 3.0F;
   private static final float TEXT_6 = 6.0F;
   private static final float TEXT_7 = 0.1F;
   private static final String BINDU3 = "По бинду";
   private static final String AVTOMATICHESKIY3 = "Автоматический";
   private static final long TEXT_8 = 5000000000L;
   private static final String INVENTARE_NO_VZRYVNOGO = "В инвентаре нет взрывного зелья исцеления.";
   private static final double TEXT_9 = 0.15;
   private static final String AVTOMATICHESKIY4 = "Автоматический";
   private static final String AVTOMATICHESKIY5 = "Автоматический";
   private static final String BINDU4 = "По бинду";

   public AutoThrow() {
      super(AUTO_THROW, AVTOMATICHESKI_BROSAET_VZRYVNOE, Category.COMBAT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(AVTOMATICHESKIY2), new ModuleOption(BINDU2));
      this.button = new IntegerSetting(BUTTON, () -> this.mode.matchesOption(BINDU4));
      this.healthTarget = new SliderSetting(HEALTH_TARGET, TEXT_22, 1.0F, TEXT_32).setValue4(TEXT_42).visibleWhen(() -> this.mode.matchesOption(AVTOMATICHESKIY5));
      this.distance = new SliderSetting(DISTANCE, TEXT_5, 1.0F, TEXT_6).setValue4(TEXT_7).visibleWhen(() -> this.mode.matchesOption(AVTOMATICHESKIY4));
      this.inventoryAction = new InventoryAction();
      this.eventListener = this::tick;
      this.eventListener2 = this::onKeyInput;
      this.autoThrowPhase = AutoThrow.AutoThrowPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.addSettings(this.mode, this.button, this.healthTarget, this.distance);
   }

   private void tick(PlayerTickEvent var1) {
      if (!this.canThrow()) {
         this.tryThrow(false);
      } else if (this.autoThrowPhase != AutoThrow.AutoThrowPhase.IDLE) {
         this.tickThrow();
      } else if (this.mode.matchesOption(AVTOMATICHESKIY3) && mc.gui.screen() == null && System.nanoTime() - this.time >= TEXT_8) {
         LivingEntity var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
         if (var2 instanceof Player
            && var2.isAlive()
            && this.isThrowable(var2)
            && !(HealthHelper.getEntityHealth(var2) + var2.getAbsorptionAmount() >= this.healthTarget.getValue())
            && !(mc.player.distanceTo(var2) > this.distance.getValue())
            && this.canHit(var2)) {
            this.throwPotion(false);
         }
      }
   }

   private void throwItem() {
      if (!this.enabled22) {
         this.selectSlot(this.count2);
         this.tryThrow(false);
      } else {
         if (this.inventoryAction
               .runWithDelay(
                  () -> mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, this.count, 8, ContainerInput.SWAP, mc.player),
                  true
               )
            == InventoryAction.ActionResult.SUCCESS) {
            this.enabled22 = false;
            this.selectSlot(this.count2);
            this.tryThrow(false);
         }
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (this.mode.matchesOption(BINDU3)
         && var1.getCount2() == 1
         && this.button.getValue() >= 0
         && var1.getCount() == this.button.getValue()
         && mc.gui.screen() == null) {
         this.throwPotion(true);
      }
   }

   private void tryThrow(boolean var1) {
      if (var1 && this.canThrow()) {
         if (this.enabled22 && this.count >= 9) {
            mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, this.count, 8, ContainerInput.SWAP, mc.player);
         }

         this.selectSlot(this.count2);
      }

      this.inventoryAction.start();
      this.autoThrowPhase = AutoThrow.AutoThrowPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.count3 = 0;
      this.count4 = 0;
      this.enabled3 = false;
      this.enabled22 = false;
   }

   private boolean canHit(LivingEntity var1) {
      Vec3 var2 = mc.player.getEyePosition();
      Vec3 var3 = var2.add(mc.player.getViewVector(1.0F).scale(this.distance.getValue() + 1.0F));
      AABB var4 = var1.getBoundingBox().inflate(TEXT_9);
      return var4.contains(var2) || var4.clip(var2, var3).isPresent();
   }

   private void selectSlot(int var1) {
      if (var1 >= 0 && var1 <= 8 && mc.player.getInventory().getSelectedSlot() != var1) {
         mc.player.getInventory().selected = var1;
         mc.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
      }
   }

   private int findPotionSlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.isThrowablePotion(mc.player.getInventory().getItem(var1))) {
            return var1;
         }
      }

      for (int var2 = 9; var2 < 36; var2++) {
         if (this.isThrowablePotion(mc.player.getInventory().getItem(var2))) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public void onDisable() {
      this.tryThrow(true);
   }

   private void tickThrow() {
      if (++this.count4 > 60 || mc.player.isDeadOrDying()) {
         this.tryThrow(true);
      } else if (this.count3 > 0) {
         this.count3--;
      } else {
         switch (this.autoThrowPhase) {
            case EQUIP:
               this.throwItem3();
               break;
            case THROW:
               this.throwItem2();
               break;
            case RESTORE:
               this.throwItem();
         }
      }
   }

   private boolean isThrowable(LivingEntity var1) {
      return var1.isUsingItem() && var1.getTicksUsingItem() >= 10 && !var1.getUseItem().is(Items.SPLASH_POTION) && this.isHarmfulPotion(var1.getUseItem());
   }

   private boolean canThrow() {
      return mc.player != null && mc.level != null && mc.gameMode != null && mc.getConnection() != null;
   }

   private boolean isThrowablePotion(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && var1.is(Items.SPLASH_POTION) && this.isHarmfulPotion(var1);
   }

   private void throwItem3() {
      if (this.enabled3) {
         this.selectSlot(this.count);
         this.count3 = 1;
         this.autoThrowPhase = AutoThrow.AutoThrowPhase.THROW;
      } else {
         if (this.inventoryAction.runWithDelay(() -> {
            mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, this.count, 8, ContainerInput.SWAP, mc.player);
            this.enabled22 = true;
         }, true) == InventoryAction.ActionResult.SUCCESS) {
            this.selectSlot(8);
            this.count3 = 1;
            this.autoThrowPhase = AutoThrow.AutoThrowPhase.THROW;
         }
      }
   }

   private void throwPotion(boolean var1) {
      if (this.canThrow() && mc.gui.screen() == null && this.autoThrowPhase == AutoThrow.AutoThrowPhase.IDLE) {
         int var2 = this.findPotionSlot();
         if (var2 < 0) {
            if (var1) {
               ChatUtil.sendChatMessage(INVENTARE_NO_VZRYVNOGO);
            }
         } else {
            this.count = var2;
            this.count2 = mc.player.getInventory().getSelectedSlot();
            this.enabled3 = var2 < 9;
            this.enabled22 = false;
            this.count3 = 0;
            this.count4 = 0;
            this.autoThrowPhase = AutoThrow.AutoThrowPhase.EQUIP;
         }
      }
   }

   private boolean isHarmfulPotion(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         PotionContents var2 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         if (var2 == null) {
            return false;
         }

         for (MobEffectInstance var4 : var2.getAllEffects()) {
            if (var4.getEffect().equals(MobEffects.INSTANT_HEALTH)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.time = 0L;
      this.tryThrow(false);
   }

   private void throwItem2() {
      if (!this.isThrowablePotion(mc.player.getInventory().getSelectedItem())) {
         this.tryThrow(true);
      } else {
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         this.time = System.nanoTime();
         this.count3 = 1;
         this.autoThrowPhase = AutoThrow.AutoThrowPhase.RESTORE;
      }
   }

   private enum AutoThrowPhase {
      IDLE,
      EQUIP,
      THROW,
      RESTORE;
   }
}
