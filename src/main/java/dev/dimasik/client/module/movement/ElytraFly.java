package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraFly extends Module {
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener = this::handleTick;
   private static final String ELYTRAFLY = "ElytraFly";
   private static final String UPRAVLYAET_POLETOM_ELITRAKH = "Управляет полётом на элитрах";
   private static final String ELYTRAFLY_RABOTAET_ONLY = "ElytraFly работает только с протоколом 1.17.1 через ViaFabric";
   private static final String ELYTRAFLY_RABOTAET_ONLY2 = "ElytraFly работает только при включении на земле";
   private static final float TEXT_12 = -30.0F;
   private static final float TEXT_22 = 30.0F;
   private static final double TEXT_32 = 0.08;
   private static final double TEXT_42 = 0.29;
   private static final double TEXT_5 = 0.301;

   private void handleTick(PlayerTickEvent var1) {
      if (this.enabled3) {
         this.enabled3 = false;
         this.disable();
      } else if (mc.player != null && mc.level != null) {
         if (mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            mc.player.setXRot(Mth.clamp(mc.player.getXRot(), TEXT_12, TEXT_22));
            if (mc.player.onGround()) {
               mc.player.jumpFromGround();
            } else {
               if (!mc.player.isFallFlying()) {
                  mc.player.startFallFlying();
                  mc.player.connection.send(new ServerboundPlayerCommandPacket(mc.player, Action.START_FALL_FLYING));
               }

               if (mc.player.isFallFlying()) {
                  double var2 = TEXT_32;
                  double var4 = Math.toRadians(mc.player.getYRot());
                  double var6 = -Math.sin(var4) * var2;
                  double var8 = Math.cos(var4) * var2;
                  double var10 = mc.player.tickCount % 2 == 0 ? TEXT_42 : TEXT_5;
                  mc.player.setDeltaMovement(var6, var10, var8);
               }
            }
         }
      }
   }

   public ElytraFly() {
      super(ELYTRAFLY, UPRAVLYAET_POLETOM_ELITRAKH, Category.MOVEMENT);
   }

   @Override
   public void onEnable() {
      this.enabled3 = false;
      if (mc.player != null) {
         ChatUtil.sendChatMessage(ELYTRAFLY_RABOTAET_ONLY);
         if (!mc.player.onGround()) {
            ChatUtil.sendChatMessage(ELYTRAFLY_RABOTAET_ONLY2);
            this.enabled3 = true;
         }
      }
   }
}
