package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.NamedTaskScheduler;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class ClickPearl extends Module {
   private final IntegerSetting klavishaBrosaniya;
   private final NamedTaskScheduler namedTaskScheduler;
   private int count;
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private static final String CLICKPEARL = "ClickPearl";
   private static final String KIDAET_PERL_BINDU = "Кидает пёрл по бинду";
   private static final String KLAVISHA_BROSANIYA = "Клавиша бросания";
   private static final String LEGITNYY = "Легитный";
   private static final String PEARL = "pearl";
   private static final String PEARL2 = "pearl";

   public void onTick(PlayerTickEvent var1) {
      if (this.throwPearl()) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY)) {
            this.usePearl();
         } else {
            this.clickPearl();
         }
      }
   }

   @Override
   public void onDisable() {
      this.namedTaskScheduler.getNamedTaskList().clear();
   }

   private boolean throwPearl() {
      if (!this.enabled3) {
         return false;
      }

      this.count = InventorySlots.findItemSlot(Items.ENDER_PEARL);
      this.enabled3 = false;
      return this.count >= 0;
   }

   public ClickPearl() {
      super(CLICKPEARL, KIDAET_PERL_BINDU, Category.MISC);
      this.klavishaBrosaniya = new IntegerSetting(KLAVISHA_BROSANIYA, -1);
      this.namedTaskScheduler = new NamedTaskScheduler();
      this.count = -1;
      this.enabled3 = false;
      this.eventListener = this::onTick;
      this.eventListener2 = this::onKeyInput;
      this.addSettings(this.klavishaBrosaniya);
   }

   private void clickPearl() {
      if (InventorySlots.isHotbarSlot(this.count)) {
         InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(this.count));
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
      } else {
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count);
         InventorySlots.setSelectedSlot(this.namedTaskScheduler.getNextSlot());
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), this.count);
      }
   }

   public void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1 && var1.getCount() == this.klavishaBrosaniya.getValue()) {
         this.enabled3 = true;
      }
   }

   private void usePearl() {
      int var1 = this.count;
      if (InventorySlots.isHotbarSlot(var1)) {
         Runnable var2 = () -> {
            InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(var1));
            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         };
         Runnable var3 = () -> InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
         this.namedTaskScheduler.scheduleTask(PEARL, 1, var2, var3);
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
         this.namedTaskScheduler.addNamedTask(PEARL2, 1, var4, var5);
      }
   }
}
