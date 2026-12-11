package dev.dimasik.client.module.movement;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.EntityTickEvent;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.GenericEvent;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class AirStuck extends Module {
   private CheckboxSetting reallyworld3601;
   private final CheckboxSetting svapNagrudnika;
   private Vec3 position;
   private final InventoryAction inventoryAction;
   private LocalPlayer player;
   private int count;
   private int count2;
   private boolean enabled3;
   private boolean enabled22;
   private final AirStuck.AirStuckListener airStuckListener;
   private final EventListener<AimTargetEvent> eventListener2;
   private final EventListener<EntityTickEvent> eventListener3;
   private final EventListener<PlayerTickEvent> eventListener4;
   private static final String AIRSTUCK = "AirStuck";
   private static final String ZAMORAZHIVAET_MODEL_IGROKA = "Замораживает модель игрока в воздухе";
   private static final String REALLYWORLD_360_1 = "Reallyworld 360 (1.17.1)";
   private static final String SVAP_NAGRUDNIKA = "Свап нагрудника";
   private static final String LEGITNYY = "Легитный";

   @Override
   public void onEnable() {
      this.tick();
      this.disable2();
      if (mc.player != this.player || mc.player == null || mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         this.count2 = -1;
      }

      this.player = mc.player;
      this.position = mc.player == null ? Vec3.ZERO : mc.player.getDeltaMovement();
      if (this.svapNagrudnika.getValue() && mc.player != null && mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         this.count = ItemActionUtil.findItemSlot();
         this.tick6();
      }
   }

   @Override
   public void onDisable() {
      this.tick();
      if (mc.player != null && mc.player == this.player) {
         mc.player.setDeltaMovement(this.position);
      }

      this.position = Vec3.ZERO;
      if (this.count2 >= 0 && mc.player != null && mc.player == this.player) {
         if (!this.enabled22) {
            this.enabled22 = true;
            DimasikClient.getDimasikClient().getEventBus().registerListener(this.airStuckListener);
         }

         this.tick6();
      } else {
         this.reset();
      }
   }

   public void cancelRotation(AimTargetEvent var1) {
      var1.setEnabled(true);
   }

   public void onTick(EntityTickEvent var1) {
      var1.setEnabled(true);
      if (mc.player != null && this.reallyworld3601.getValue()) {
         PacketQueue.sendPacket2(
            new PosRot(
               mc.player.position().x(),
               mc.player.position().y(),
               mc.player.position().z(),
               mc.player.getYRot(),
               mc.player.getXRot(),
               false,
               false
            )
         );
      }
   }

   private void tick6() {
      if (this.count >= 0 || this.enabled3 || this.enabled22) {
         if (mc.player == null || mc.player != this.player || mc.level == null || mc.gameMode == null || !mc.player.isAlive()) {
            this.reset();
         } else if (!this.enabled22 && !this.svapNagrudnika.getValue()) {
            this.tick();
         } else if (mc.gui.screen() == null && mc.player.containerMenu == mc.player.inventoryMenu) {
            GuiMove var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove();
            if (!this.enabled3) {
               if (var1.isActive()) {
                  return;
               }

               if (this.enabled22) {
                  if (mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) || this.findElytraSlot() < 0) {
                     this.reset();
                     return;
                  }
               } else {
                  if (!mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     this.tick();
                     return;
                  }

                  this.count = ItemActionUtil.findItemSlot();
                  if (this.count < 0) {
                     return;
                  }
               }
            }

            if (!this.enabled3 && !var1.getModeSvapov().matchesOption(LEGITNYY)) {
               this.toggleChest();
               if (this.enabled22) {
                  this.reset();
               }
            } else {
               boolean var2 = this.inventoryAction.runWithDelay(this::toggleChest, true) == InventoryAction.ActionResult.SUCCESS;
               this.enabled3 = !var2 && var1.isActive();
               if (var2 && this.enabled22) {
                  this.reset();
               }
            }
         } else {
            if (this.enabled3) {
               this.tick();
            }
         }
      }
   }

   private void tick() {
      if (this.enabled3) {
         GuiMove var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove();
         var1.setEnabled3(false);
         if (mc.gui.screen() == null && !var1.isActive()) {
            KeyMapping[] var2 = new KeyMapping[]{
               mc.options.keyUp,
               mc.options.keyDown,
               mc.options.keyLeft,
               mc.options.keyRight,
               mc.options.keyJump,
               mc.options.keySprint
            };

            for (KeyMapping var6 : var2) {
               var6.setDown(InputConstants.isKeyDown(mc.getWindow(), var6.key.getValue()));
            }
         }
      }

      this.inventoryAction.start();
      this.enabled3 = false;
      this.count = -1;
   }

   private int findElytraSlot() {
      return this.count2 >= 0 && mc.player.inventoryMenu.getSlot(this.count2).getItem().is(Items.ELYTRA)
         ? this.count2
         : InventorySlots.findItemSlot(Items.ELYTRA);
   }

   public AirStuck() {
      super(AIRSTUCK, ZAMORAZHIVAET_MODEL_IGROKA, Category.MOVEMENT);
      this.reallyworld3601 = new CheckboxSetting(REALLYWORLD_360_1, true);
      this.svapNagrudnika = new CheckboxSetting(SVAP_NAGRUDNIKA, false);
      this.position = Vec3.ZERO;
      this.inventoryAction = new InventoryAction();
      this.count = -1;
      this.count2 = -1;
      this.airStuckListener = new AirStuck.AirStuckListener();
      this.eventListener2 = this::cancelRotation;
      this.eventListener3 = this::onTick;
      this.eventListener4 = var1 -> this.tick6();
      this.addSettings(this.reallyworld3601, this.svapNagrudnika);
   }

   private void toggleChest() {
      this.count = -1;
      boolean var1 = mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      if (this.enabled22 != var1) {
         int var2 = this.enabled22 ? this.findElytraSlot() : ItemActionUtil.findItemSlot();
         if (var2 >= 0) {
            if (InventorySlots.isHotbarSlot(var2)) {
               InventorySlots.clickSlot(InventorySlots.normalizeSlot(var2), 6);
            } else {
               InventorySlots.clickSlot(8, var2);
               InventorySlots.clickSlot(8, 6);
               InventorySlots.clickSlot(8, var2);
            }

            if (!this.enabled22) {
               this.count2 = var2;
            }
         }
      }
   }

   private void reset() {
      this.tick();
      this.disable2();
      this.count2 = -1;
      if (!this.isEnabled()) {
         this.player = null;
      }
   }

   private void disable2() {
      if (this.enabled22) {
         DimasikClient.getDimasikClient().getEventBus().unregister(this.airStuckListener);
         this.enabled22 = false;
      }
   }

   private final class AirStuckListener {
      public final EventListener<GenericEvent> eventListener = var1x -> {
         if (AirStuck.this.enabled22) {
            AirStuck.this.tick6();
         }
      };

      public AirStuckListener() {
      }
   }
}
