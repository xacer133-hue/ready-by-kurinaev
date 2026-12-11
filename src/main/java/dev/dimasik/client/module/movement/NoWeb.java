package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.WebBlockEvent;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.WebStateAccessor;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;

public class NoWeb extends Module {
   private final MultiChoiceSetting mod;
   private final SliderSetting speed;
   private final SliderSetting skorstY;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WebBlockEvent> eventListener2;
   private static final String NOWEB = "NoWeb";
   private static final String SVOBODNOE_PEREMESCHENIE_PAUTINE = "Свободное перемещение в паутине";
   private static final String MOD = "Мод";
   private static final String REALLYWORLD = "ReallyWorld";
   private static final String BREAK = "Break";
   private static final String CUSTOM = "Custom";
   private static final String SPEED = "Скорость";
   private static final float TEXT_12 = 0.21F;
   private static final float TEXT_22 = 0.1F;
   private static final float TEXT_32 = 0.01F;
   private static final String SKORST_Y = "Скорсть по Y";
   private static final float TEXT_42 = 0.9F;
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 0.01F;
   private static final String REALLYWORLD2 = "ReallyWorld";
   private static final double TEXT_7 = 0.9F;
   private static final double TEXT_8 = -0.9F;
   private static final double TEXT_9 = 0.21F;
   private static final String CUSTOM2 = "Custom";
   private static final String BREAK2 = "Break";
   private static final String CUSTOM3 = "Custom";
   private static final String CUSTOM4 = "Custom";

   public void onWebBlock(WebBlockEvent var1) {
      if (this.mod.matchesOption(BREAK2)) {
         mc.gameMode
            .startPrediction(mc.level, var1x -> new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1.getBlockPos(), Direction.UP, var1x));
         var1.setEnabled(true);
      }
   }

   public NoWeb() {
      super(NOWEB, SVOBODNOE_PEREMESCHENIE_PAUTINE, Category.MOVEMENT);
      this.mod = new MultiChoiceSetting(
         MOD, new ModuleOption(REALLYWORLD), new ModuleOption(BREAK), new ModuleOption(CUSTOM)
      );
      this.speed = new SliderSetting(SPEED, TEXT_12, TEXT_22, 1.0F).setValue4(TEXT_32).visibleWhen(() -> this.mod.matchesOption(CUSTOM4));
      this.skorstY = new SliderSetting(SKORST_Y, TEXT_42, TEXT_5, 2.0F).setValue4(TEXT_6).visibleWhen(() -> this.mod.matchesOption(CUSTOM3));
      this.eventListener = this::onTick;
      this.eventListener2 = this::onWebBlock;
      this.addSettings(this.mod, this.speed, this.skorstY);
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.mod.matchesOption(REALLYWORLD2) && ((WebStateAccessor)mc.player).dimas$isInWeb()) {
            mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, 0.0, mc.player.getDeltaMovement().z);
            if (mc.options.keyJump.isDown()) {
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, TEXT_7, mc.player.getDeltaMovement().z);
            }

            if (mc.options.keyShift.isDown()) {
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, TEXT_8, mc.player.getDeltaMovement().z);
            }

            RotationUtil.applyMotion(TEXT_9);
         } else if (this.mod.matchesOption(CUSTOM2) && ((WebStateAccessor)mc.player).dimas$isInWeb()) {
            mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, 0.0, mc.player.getDeltaMovement().z);
            if (mc.options.keyJump.isDown()) {
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, this.skorstY.getValue().floatValue(), mc.player.getDeltaMovement().z);
            }

            if (mc.options.keyShift.isDown()) {
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, -this.skorstY.getValue(), mc.player.getDeltaMovement().z);
            }

            RotationUtil.applyMotion(this.speed.getValue().floatValue());
         }
      }
   }
}
