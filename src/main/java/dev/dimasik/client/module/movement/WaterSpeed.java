package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.MotionEvent;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.phys.Vec3;

public class WaterSpeed extends Module {
   private final MultiChoiceSetting mode;
   private final SliderSetting speed;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<MotionEvent> eventListener2;
   private static final String WATERSPEED = "WaterSpeed";
   private static final String USKORENIE_VODE = "Ускорение в воде";
   private static final String MODE = "Режим";
   private static final String HVH = "HVH";
   private static final String SPEED = "Скорость";
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_22 = 0.1F;
   private static final float TEXT_32 = 0.05F;
   private static final String HVH2 = "HVH";
   private static final String HVH3 = "HVH";
   private static final String HVH4 = "HVH";

   private void handleMotion(MotionEvent var1) {
      if (mc.player != null && mc.level != null && this.mode.matchesOption(HVH3) && mc.player.isInWater()) {
         Vec3 var2 = mc.player.getDeltaMovement();
         Vec3 var3 = var1.getPosition();
         var1.setPosition3(new Vec3(var2.x, var3.y, var2.z));
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && this.mode.matchesOption(HVH2)) {
         if (mc.player.isInWater() && (mc.player.isSprinting() || mc.player.isSwimming())) {
            if (RotationUtil.hasMovementInput()) {
               RotationUtil.applyMotion(this.speed.getValue().floatValue());
            }
         }
      }
   }

   public WaterSpeed() {
      super(WATERSPEED, USKORENIE_VODE, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(HVH));
      this.speed = new SliderSetting(SPEED, TEXT_12, TEXT_22, 2.0F).setValue4(TEXT_32).visibleWhen(() -> this.mode.matchesOption(HVH4));
      this.eventListener = this::onTick;
      this.eventListener2 = this::handleMotion;
      this.addSettings(this.mode, this.speed);
   }
}
