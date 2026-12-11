package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.LinearRotationSmoother;
import dev.dimasik.client.system.TargetManager;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class WindHop extends Module {
   private static final int TEXT_12 = 5;
   private static final int TEXT_22 = 4;
   private final CheckboxSetting autoSvap;
   private final CheckboxSetting vzmakhRukoy;
   private final CheckboxSetting autoJump;
   private final LinearRotationSmoother linearRotationSmoother;
   private WindHop.WindHopPhase windHopPhase;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private boolean enabled3;
   private boolean enabled22;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String WINDHOP = "WindHop";
   private static final String PRYGAET_I_ISPOLZUET = "Прыгает и использует заряд ветра под игрока";
   private static final String AUTO_SVAP = "Авто Свап";
   private static final String VZMAKH_RUKOY = "Взмах рукой";
   private static final String AUTO_JUMP = "Авто прыжок";
   private static final float TEXT_32 = 90.0F;
   private static final float TEXT_42 = 90.0F;
   private static final float TEXT_5 = 4.0F;

   private void tick5() {
      if (this.enabled3) {
         this.count4++;
         if (mc.player.onGround() && this.count4 <= 4) {
            return;
         }

         this.stop();
      }

      if (this.autoSvap.getValue() && this.count >= 0 && this.count <= 8 && this.count != this.count2) {
         ItemActionUtil.selectSlot(this.count);
      }

      this.disable();
   }

   private boolean canWork() {
      return mc.player != null && mc.level != null && mc.gameMode != null && mc.getConnection() != null;
   }

   private void jump() {
      if (!mc.player.onGround()) {
         this.disable();
      } else {
         mc.options.keyJump.setDown(true);
         this.enabled3 = true;
         this.count4 = 0;
         this.windHopPhase = WindHop.WindHopPhase.SWITCH_BACK;
      }
   }

   private void update() {
      this.count3++;
      int var1 = DimasikClient.getDimasikClient().getSystemRegistry().getManager2().getCount();
      if (var1 != this.count2) {
         if (this.count3 > 5) {
            this.disable();
         }
      } else {
         this.startUse();
      }
   }

   @Override
   public void onDisable() {
      this.stop();
      this.stopRotation();
      this.reset();
      super.onDisable();
   }

   private void tick() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      if (var1.getRotation() != this.linearRotationSmoother) {
         this.disable();
      } else if (!(Math.abs(TEXT_42 - mc.player.getXRot()) > TEXT_5)) {
         if (this.autoSvap.getValue() && this.count != this.count2) {
            ItemActionUtil.selectSlot(this.count2);
            this.count3 = 0;
            this.windHopPhase = WindHop.WindHopPhase.WAIT_SWITCH;
         } else {
            this.startUse();
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.canWork()) {
         switch (this.windHopPhase) {
            case IDLE:
               this.onTick();
               break;
            case ROTATING:
               this.tick();
               break;
            case WAIT_SWITCH:
               this.update();
               break;
            case JUMP:
               this.jump();
               break;
            case USE:
               this.useWindCharge();
               break;
            case SWITCH_BACK:
               this.tick5();
         }
      }
   }

   private void useWindCharge() {
      if (this.count2 >= 0 && this.count2 <= 8 && mc.player.getInventory().getItem(this.count2).is(Items.WIND_CHARGE)) {
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         this.count5 = DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount();
         if (this.vzmakhRukoy.getValue()) {
            ItemActionUtil.swing(ItemActionUtil.SwingAction.MainHand);
         }

         this.stopRotation();
         this.windHopPhase = this.autoJump.getValue() ? WindHop.WindHopPhase.JUMP : WindHop.WindHopPhase.SWITCH_BACK;
      } else {
         this.disable();
      }
   }

   private void startUse() {
      this.windHopPhase = WindHop.WindHopPhase.USE;
   }

   public WindHop() {
      super(WINDHOP, PRYGAET_I_ISPOLZUET, Category.MOVEMENT);
      this.autoSvap = new CheckboxSetting(AUTO_SVAP, true);
      this.vzmakhRukoy = new CheckboxSetting(VZMAKH_RUKOY, true);
      this.autoJump = new CheckboxSetting(AUTO_JUMP, true);
      this.linearRotationSmoother = new LinearRotationSmoother();
      this.windHopPhase = WindHop.WindHopPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.count5 = -1000;
      this.eventListener = this::onTick;
      this.addSettings(this.autoSvap, this.vzmakhRukoy, this.autoJump);
   }

   public boolean isActive() {
      return this.windHopPhase != WindHop.WindHopPhase.IDLE
         || mc.player != null && DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount() - this.count5 <= 2 && this.isEnabled();
   }

   private void onTick() {
      if (mc.player.onGround()) {
         this.count = mc.player.getInventory().selected;
         this.count2 = ItemActionUtil.findSlot(Items.WIND_CHARGE, 0, 8);
         if (this.count2 != -1) {
            if (!this.autoSvap.getValue()) {
               if (!mc.player.getMainHandItem().is(Items.WIND_CHARGE)) {
                  return;
               }

               this.count2 = this.count;
            }

            this.linearRotationSmoother.setTarget(mc.player.getYRot(), TEXT_32);
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.linearRotationSmoother, 20, 10)) {
               this.enabled22 = true;
               this.count3 = 0;
               this.windHopPhase = WindHop.WindHopPhase.ROTATING;
            }
         }
      }
   }

   private void reset() {
      this.windHopPhase = WindHop.WindHopPhase.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.count3 = 0;
      this.count4 = 0;
      this.enabled3 = false;
      this.enabled22 = false;
   }

   private void stopRotation() {
      if (this.enabled22) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation(this.linearRotationSmoother);
         this.enabled22 = false;
      }
   }

   private boolean isAuraActive() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().canAttack();
   }

   private void stop() {
      if (this.enabled3) {
         mc.options.keyJump.setDown(false);
         this.enabled3 = false;
      }
   }

   private enum WindHopPhase {
      IDLE,
      ROTATING,
      WAIT_SWITCH,
      JUMP,
      USE,
      SWITCH_BACK;
   }
}
