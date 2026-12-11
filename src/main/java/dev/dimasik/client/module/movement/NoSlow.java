package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemSlowdownEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class NoSlow extends Module {
   public static final MultiChoiceSetting multiChoiceSetting = new MultiChoiceSetting(
      NoSlow.MODE,
      new ModuleOption(NoSlow.VANILLA2),
      new ModuleOption(NoSlow.GRIM_TICKS3),
      new ModuleOption(NoSlow.GRIM_NEW3),
      new ModuleOption(NoSlow.REALLYWORLD3),
      new ModuleOption(NoSlow.FUNTIME_ARBALET2)
   );
   private final Stopwatch stopwatch = new Stopwatch();
   private final Stopwatch stopwatch2 = new Stopwatch();
   private int count = 0;
   private static int count2 = 0;
   private boolean enabled3 = false;
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<ItemSlowdownEvent> eventListener2 = this::handleSlowdown;
   private static final String NOSLOW = "NoSlow";
   private static final String UBIRAET_ZAMEDLENIE = "Убирает замедление";
   private static final String GRIM_NEW = "Grim New";
   private static final String REALLYWORLD = "Reallyworld";
   private static final String GRIM_TICKS = "Grim Ticks";
   private static final long TEXT_12 = 125L;
   private static final String VANILLA = "Vanilla";
   private static final String REALLYWORLD2 = "Reallyworld";
   private static final String GRIM_TICKS2 = "Grim Ticks";
   private static final String FUNTIME_ARBALET = "Funtime арбалет";
   private static final String GRIM_NEW2 = "Grim New";
   private static final String MODE = "Режим";
   private static final String VANILLA2 = "Vanilla";
   private static final String GRIM_TICKS3 = "Grim Ticks";
   private static final String GRIM_NEW3 = "Grim New";
   private static final String REALLYWORLD3 = "Reallyworld";
   private static final String FUNTIME_ARBALET2 = "Funtime арбалет";

   private void onTick() {
      if (mc.getConnection() != null) {
         if (mc.player.getUsedItemHand() == InteractionHand.MAIN_HAND && mc.player.getTicksUsingItem() == 1) {
            mc.getConnection().send(new ServerboundPlayerActionPacket(Action.DROP_ALL_ITEMS, BlockPos.ZERO, mc.player.getDirection()));
         }
      }
   }

   public void handleSlowdown(ItemSlowdownEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (!mc.player.isFallFlying()) {
            if (mc.player.isUsingItem()) {
               switch (multiChoiceSetting.getModuleOption().getText()) {
                  case VANILLA:
                     var1.setEnabled(true);
                     break;
                  case REALLYWORLD2:
                  case GRIM_TICKS2:
                     if (this.enabled3) {
                        var1.setEnabled(true);
                     }
                     break;
                  case FUNTIME_ARBALET:
                     this.handleItemUse(var1);
                     break;
                  case GRIM_NEW2:
                     if (mc.player.getUsedItemHand() == InteractionHand.MAIN_HAND && mc.player.getTicksUsingItem() > 1 && this.count % 2 == 0) {
                        var1.setEnabled(true);
                     }
               }
            }
         }
      }
   }

   private void handleItemUse(ItemSlowdownEvent var1) {
      if ((mc.player.getOffhandItem().getItem() == Items.CROSSBOW || mc.player.getMainHandItem().getItem() == Items.CROSSBOW)
         && mc.player.getUseItem().getItem() == Items.CROSSBOW) {
         var1.setEnabled(true);
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && !mc.player.isFallFlying()) {
         this.enabled3 = false;
         if (multiChoiceSetting.matchesOption(GRIM_NEW)) {
            this.onTick();
         }

         if (multiChoiceSetting.matchesOption(REALLYWORLD)) {
            if (mc.player.isUsingItem()) {
               this.count++;
               int[] var2 = new int[]{2, 3, 3};
               int var3 = var2[count2 % 3];
               if (this.count >= var3) {
                  this.enabled3 = true;
                  this.count = 0;
                  count2++;
               }
            } else {
               this.count = 0;
               count2 = 0;
            }
         } else {
            this.count = 0;
         }

         if (multiChoiceSetting.matchesOption(GRIM_TICKS) && mc.player.isUsingItem() && this.stopwatch2.hasElapsed(TEXT_12)) {
            this.enabled3 = true;
            mc.player.connection.send(new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, 0, mc.player.getYRot(), mc.player.getXRot()));
            this.stopwatch2.reset();
         }

         if (mc.player.hurtTime == 10) {
            this.stopwatch.reset();
         }
      }
   }

   public NoSlow() {
      super(NOSLOW, UBIRAET_ZAMEDLENIE, Category.MOVEMENT);
      this.addSettings(multiChoiceSetting);
   }
}
