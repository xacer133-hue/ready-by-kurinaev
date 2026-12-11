package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;

public class AirJump extends Module {
   private final MultiChoiceSetting obkhod;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<AimTargetEvent> eventListener2;
   private static final String AIRJUMP = "AirJump";
   private static final String JUMP_VOZDUKHE = "Прыжок в воздухе";
   private static final String OBKHOD = "Обход";
   private static final String MATRIX = "Matrix";
   private static final String DEFAULT = "Default";
   private static final String DEFAULT2 = "Default";
   private static final String MATRIX2 = "Matrix";
   private static final String MATRIX3 = "Matrix";
   private static final double TEXT_12 = 0.5;
   private static final double TEXT_22 = 0.5;
   private static final double TEXT_32 = -1.0;

   private void onAimTarget(AimTargetEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.obkhod.matchesOption(MATRIX3) && this.canJump()) {
            var1.setEnabled2(true);
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.obkhod.matchesOption(DEFAULT2)) {
            mc.player.setOnGround(true);
         }

         if (this.obkhod.matchesOption(MATRIX2) && this.canJump()) {
            mc.player.fallDistance = 0.0;
            mc.player.noJumpDelay = 0;
            mc.player.setOnGround(true);
         }
      }
   }

   private boolean canJump() {
      return mc.level
            .getBlockCollisions(mc.player, mc.player.getBoundingBox().inflate(TEXT_12, 0.0, TEXT_22).move(0.0, TEXT_32, 0.0))
            .iterator()
            .hasNext()
         && mc.player.tickCount % 2 == 0;
   }

   public AirJump() {
      super(AIRJUMP, JUMP_VOZDUKHE, Category.MOVEMENT);
      this.obkhod = new MultiChoiceSetting(OBKHOD, new ModuleOption(MATRIX), new ModuleOption(DEFAULT));
      this.eventListener = this::onTick;
      this.eventListener2 = this::onAimTarget;
      this.addSettings(this.obkhod);
   }
}
