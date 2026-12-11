package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.NamedTaskScheduler;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraSwap extends Module {
   private final MultiChoiceSetting modZapuskaFeyverka;
   private final ItemListSetting prochieSettings;
   private final IntegerSetting klavishaElitr;
   private final IntegerSetting klavishaFeyerverka;
   private final NamedTaskScheduler namedTaskScheduler;
   private boolean enabled4;
   private boolean enabled22;
   private boolean enabled3;
   private int count;
   private int count2;
   private String text3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private static final String ELYTRASWAP = "ElytraSwap";
   private static final String POMOSCHNIK_ELITR = "Помощник элитр";
   private static final String MOD_ZAPUSKA_FEYVERKA = "Мод запуска фейверка";
   private static final String REYDZHOVYY = "Рейджовый";
   private static final String LEGITNYY = "Легитный";
   private static final String PROCHIE_SETTINGS = "Прочие настройки";
   private static final String AUTO_VZLET = "Авто взлет";
   private static final String KLAVISHA_ELITR = "Клавиша элитр";
   private static final String KLAVISHA_FEYERVERKA = "Клавиша фейерверка";
   private static final String LEGITNYY2 = "Легитный";
   private static final String LEGITNYY3 = "Легитный";
   private static final String CHESTPLATE = "chestplate";
   private static final String ELYTRA = "elytra";
   private static final String FIREWORK = "firework";
   private static final String AUTO_VZLET2 = "Авто взлет";

   private boolean shouldTakeOff() {
      return this.prochieSettings.isOptionEnabled(AUTO_VZLET2)
         && this.enabled3
         && mc.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
         && !mc.player.isFallFlying();
   }

   @Override
   public void onDisable() {
      this.namedTaskScheduler.getNamedTaskList().clear();
   }

   private boolean tryUseRocket() {
      if (!this.enabled22) {
         return false;
      }

      this.count2 = InventorySlots.findItemSlot(Items.FIREWORK_ROCKET);
      this.text3 = FIREWORK;
      this.enabled22 = false;
      return this.count2 >= 0;
   }

   private void swapElytra3() {
      if (InventorySlots.isHotbarSlot(this.count2)) {
         InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(this.count2));
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
      } else {
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count2);
         InventorySlots.setSelectedSlot(this.namedTaskScheduler.getNextSlot());
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count2);
      }
   }

   private void swapElytra2() {
      if (InventorySlots.isHotbarSlot(this.count)) {
         this.namedTaskScheduler.queueTask(InventorySlots.normalizeSlot(this.count), 6);
      } else {
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count);
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), 6);
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count);
      }

      this.enabled3 = true;
      this.count = -1;
   }

   private void startFlying() {
      if (mc.player.onGround()) {
         mc.player.jumpFromGround();
      } else {
         mc.player.startFallFlying();
         PacketQueue.sendPacket2(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
      }
   }

   private void swapElytra() {
      int var1 = this.count;
      if (InventorySlots.isHotbarSlot(var1)) {
         this.namedTaskScheduler.addTask(this.text3, () -> this.namedTaskScheduler.queueTask(InventorySlots.normalizeSlot(var1), 6), () -> {
            this.namedTaskScheduler.sendCloseContainer();
            this.enabled3 = true;
         });
      } else {
         this.namedTaskScheduler.addTask(this.text3, () -> {
            this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
            this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), 6);
            this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
         }, () -> {
            this.namedTaskScheduler.sendCloseContainer();
            this.enabled3 = true;
         });
      }

      this.count = -1;
   }

   public void onTick(PlayerTickEvent var1) {
      if (this.swapChest()) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY2)) {
            this.swapElytra();
         } else {
            this.swapElytra2();
         }
      } else if (this.tryUseRocket()) {
         if (this.modZapuskaFeyverka.matchesOption(LEGITNYY3)) {
            this.swapElytra4();
         } else {
            this.swapElytra3();
         }
      } else if (this.shouldTakeOff()) {
         this.startFlying();
      }
   }

   private void swapElytra4() {
      int var1 = this.count2;
      if (InventorySlots.isHotbarSlot(var1)) {
         Runnable var2 = () -> {
            InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(var1));
            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         };
         Runnable var3 = () -> InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
         this.namedTaskScheduler.scheduleTask(this.text3, 1, var2, var3);
      } else {
         Runnable var4 = () -> {
            this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
            this.namedTaskScheduler.sendCloseContainer();
            InventorySlots.setSelectedSlot(this.namedTaskScheduler.getNextSlot());
            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         };
         Runnable var5 = () -> {
            InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
            this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
            this.namedTaskScheduler.sendCloseContainer();
         };
         this.namedTaskScheduler.addNamedTask(this.text3, 1, var4, var5);
      }
   }

   private boolean swapChest() {
      if (!this.enabled4) {
         return false;
      }

      if (mc.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)) {
         this.count = ItemActionUtil.findItemSlot();
         this.text3 = CHESTPLATE;
      } else {
         this.count = InventorySlots.findItemSlot(Items.ELYTRA);
         this.text3 = ELYTRA;
      }

      this.enabled4 = false;
      return this.count >= 0;
   }

   public ElytraSwap() {
      super(ELYTRASWAP, POMOSCHNIK_ELITR, Category.MISC);
      this.modZapuskaFeyverka = new MultiChoiceSetting(MOD_ZAPUSKA_FEYVERKA, new ModuleOption(REYDZHOVYY), new ModuleOption(LEGITNYY));
      this.prochieSettings = new ItemListSetting(PROCHIE_SETTINGS, new ModuleOption(AUTO_VZLET));
      this.klavishaElitr = new IntegerSetting(KLAVISHA_ELITR, -1);
      this.klavishaFeyerverka = new IntegerSetting(KLAVISHA_FEYERVERKA, -1);
      this.namedTaskScheduler = new NamedTaskScheduler();
      this.count = -1;
      this.count2 = -1;
      this.text3 = null;
      this.eventListener = this::onTick;
      this.eventListener2 = this::handleKey;
      this.addSettings(this.modZapuskaFeyverka, this.prochieSettings, this.klavishaElitr, this.klavishaFeyerverka);
   }

   public void handleKey(KeyInputEvent var1) {
      int var2 = InventorySlots.findItemSlot(Items.FIREWORK_ROCKET);
      if (mc.gui.screen() == null && var1.getCount2() == 1) {
         if (var1.getCount() == this.klavishaElitr.getValue()) {
            this.enabled3 = false;
            this.enabled4 = true;
         } else if (var1.getCount() == this.klavishaFeyerverka.getValue()
            && mc.player.isFallFlying()
            && mc.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
            && var2 >= 0) {
            this.enabled22 = true;
         }
      }
   }
}
