package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.ElytraTarget;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.ElytraTargetPositionEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ElytraMotion extends Module {
   private final SliderSetting distance;
   private final CheckboxSetting vozvraschatSpeed;
   private Vec3 position;
   private final EventListener<ElytraTargetPositionEvent> eventListener;
   private static final String ELYTRAMOTION = "ElytraMotion";
   private static final String OSTANAVLIVAET_FLIGHT_NEAR = "Останавливает полёт рядом с целью";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_22 = 5.0F;
   private static final float TEXT_32 = 0.1F;
   private static final String VOZVRASCHAT_SPEED = "Возвращать скорость";
   private static final double TEXT_42 = 2.0;

   private void updateTarget(ElytraTargetPositionEvent var1) {
      LivingEntity var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      ElytraTarget var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
      if (var2 != null
         && mc.player.isFallFlying()
         && mc.player.getEyePosition().distanceTo(var2.getBoundingBox().getCenter().add(0.0, (var2.getY() - var2.yo) * TEXT_42, 0.0))
            < this.distance.getValue().floatValue()
         && (RotationMath.getEntitySpeed(var2) < var3.getPrediktitOtBps().getValue().floatValue() || !var3.getElytraPeregon().getValue())) {
         if (this.vozvraschatSpeed.getValue() && this.position == null) {
            this.position = var1.getPosition();
         }

         var1.setPosition2(Vec3.ZERO);
      } else if (this.vozvraschatSpeed.getValue() && this.position != null) {
         var1.setPosition2(this.position);
         this.position = null;
      }
   }

   public ElytraMotion() {
      super(ELYTRAMOTION, OSTANAVLIVAET_FLIGHT_NEAR, Category.MOVEMENT);
      this.distance = new SliderSetting(DISTANCE, TEXT_12, 1.0F, TEXT_22).setValue4(TEXT_32);
      this.vozvraschatSpeed = new CheckboxSetting(VOZVRASCHAT_SPEED, true);
      this.position = null;
      this.eventListener = this::updateTarget;
      this.addSettings(this.distance, this.vozvraschatSpeed);
   }

   @Override
   public void onDisable() {
      this.position = null;
   }
}
