package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;

public class MovementManager extends ClientListener implements MinecraftAccess {
   private int count;
   private float value;
   private float value2;
   private float value3;
   private double amount;
   private double amount2;
   private double amount3;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private double amount4;
   private boolean enabled5;
   private final EventListener<GenericEvent> eventListener = this::onEvent;
   private final EventListener<PacketSendEvent> eventListener2 = this::trackMovement;

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   @Generated
   public boolean getEnabled4() {
      return this.enabled4;
   }

   @Generated
   public boolean getEnabled5() {
      return this.enabled5;
   }

   @Generated
   public double getAmount3() {
      return this.amount3;
   }

   @Generated
   public EventListener<GenericEvent> getEventListener() {
      return this.eventListener;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   @Generated
   public double getAmount() {
      return this.amount;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public double getAmount4() {
      return this.amount4;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public double getAmount2() {
      return this.amount2;
   }

   public void onEvent(GenericEvent var1) {
      if (mc.player == null) {
         this.value3 = 0.0F;
         this.enabled5 = false;
      } else {
         double var2 = mc.player.getY();
         if (!this.enabled5) {
            this.amount4 = var2;
            this.enabled5 = true;
         } else {
            double var4 = this.amount4 - var2;
            if (mc.player.onGround()) {
               this.value3 = 0.0F;
            } else if (var4 > 0.0) {
               this.value3 += (float)var4;
            }

            this.amount4 = var2;
         }
      }
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   public void trackMovement(PacketSendEvent var1) {
      if (mc.player != null) {
         if (var1.getPacket() instanceof ServerboundMovePlayerPacket var2) {
            if (var2.hasPosition()) {
               this.amount = var2.getX(mc.player.getX());
               this.amount2 = var2.getY(mc.player.getY());
               this.amount3 = var2.getZ(mc.player.getZ());
            }

            if (var2.hasRotation()) {
               this.value = var2.getYRot(mc.player.getYRot());
               this.value2 = var2.getXRot(mc.player.getXRot());
            }

            this.enabled = var2.isOnGround();
            this.enabled4 = var2.horizontalCollision();
         }

         if (var1.getPacket() instanceof ServerboundSetCarriedItemPacket var4) {
            this.count = var4.getSlot();
         }

         if (var1.getPacket() instanceof ServerboundPlayerCommandPacket var5) {
            switch (var5.getAction()) {
               case START_SPRINTING:
                  this.enabled2 = true;
                  break;
               case STOP_SPRINTING:
                  this.enabled2 = false;
            }
         }

         if (var1.getPacket() instanceof ServerboundPlayerInputPacket var6) {
            this.enabled3 = var6.input().shift();
         }
      }
   }

   @Generated
   public EventListener<PacketSendEvent> getEventListener2() {
      return this.eventListener2;
   }
}
