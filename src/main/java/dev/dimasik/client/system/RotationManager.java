package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import lombok.Generated;
import net.minecraft.util.Mth;
import org.joml.Vector2f;

public class RotationManager extends ClientListener {
   private final Vector2f offset = new Vector2f();
   private final Vector2f offset2 = new Vector2f();
   private final Vector2f offset3 = new Vector2f();
   private final Vector2f offset4 = new Vector2f();
   private final Vector2f offset5 = new Vector2f();
   private final EventListener<AimTargetEvent> eventListener = this::onAimTarget;
   private Rotation rotation = null;
   private final EventListener<AimAssistRotationEvent> eventListener2 = this::applyAuraRotation;
   private final EventListener<MouseTurnEvent> eventListener3 = this::onMouseTurn;
   private final EventListener<PlayerTickEvent> eventListener4 = new EventListener<PlayerTickEvent>() {
      @Override
      public int getDefaultPitch() {
         return -1;
      }

      public void onAimTarget(PlayerTickEvent var1) {
         RotationManager.this.onTick(var1);
      }
   };
   private final EventListener<AimEvent> eventListener5 = new EventListener<AimEvent>() {
      public void onAimTarget(AimEvent var1) {
         RotationManager.this.handleAim(var1);
      }

      @Override
      public int getDefaultPitch() {
         return -1;
      }
   };
   private final EventListener<AttackEvent> eventListener6 = new EventListener<AttackEvent>() {
      public void onAimTarget(AttackEvent var1) {
         RotationManager.this.onAttack(var1);
      }

      @Override
      public int getDefaultPitch() {
         return -1;
      }
   };
   private int count = -1;
   private int count2;
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 5.0F;
   private static final float TEXT_4 = 5.0F;
   private static final float TEXT_5 = 5.0F;
   private static final String FUNTIMESNAP = "FuntimeSnap";
   private static final float TEXT_6 = 0.15F;
   private static final float TEXT_7 = 0.15F;
   private static final float TEXT_8 = -90.0F;
   private static final float TEXT_9 = 90.0F;
   private static final float TEXT_10 = 0.15F;
   private static final float TEXT_11 = 0.15F;
   private static final float TEXT_12 = -90.0F;
   private static final float TEXT_13 = 90.0F;

   @Generated
   public Vector2f getOffset2() {
      return this.offset2;
   }

   @Generated
   public Vector2f getOffset() {
      return this.offset;
   }

   public void onTick(PlayerTickEvent var1) {
      this.offset.set(this.offset2);
      this.offset2.x = this.offset2.x + (this.offset3.x - this.offset2.x) * TEXT_1;
      this.offset2.y = this.offset2.y + (this.offset3.y - this.offset2.y) * TEXT_2;
      if (this.isAuraRotating()) {
         this.updateRotation();
      } else {
         this.applyRotation(Rotation.RotationSpeed.SLOW, 2);
      }
   }

   public void onAimTarget(AimTargetEvent var1) {
   }

   private void applyRotation(Rotation.RotationSpeed var1, int var2) {
      TargetManager var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      if (var1 == Rotation.RotationSpeed.SLOW) {
         var3.updateRelease();
      }

      Rotation var4 = var3.getRotation();
      if (this.getActiveRotation() == null || this.getActiveRotation().getRotationSpeed() == var1) {
         if (var4 == null && this.rotation != null) {
            this.rotation.setEnabled3(true);
            this.offset5.set(this.rotation.calculateRotation(this.offset5, this.offset4));
            mc.player.setYRot(this.offset5.x);
            mc.player.setXRot(this.offset5.y);
            if (var3.isCurrentRotation(this.rotation)) {
               this.update();
            } else {
               Vector2f var7 = new Vector2f(Mth.wrapDegrees(this.offset4.x), this.offset4.y);
               Vector2f var6 = new Vector2f(Mth.wrapDegrees(this.offset5.x), this.offset5.y);
               if (var7.distance(var6) < TEXT_3) {
                  this.update();
               }
            }
         } else if (var4 != null && var4.getPosition() != null) {
            if (this.rotation != var4) {
               if (this.rotation == null && var4.getEnabled2()) {
                  this.offset4.set(mc.player.getYRot(), mc.player.getXRot());
               }

               this.rotation = var4;
            }

            this.offset5.set(var4.calculateRotation(this.offset5, var4.getRotationOffset()));
            RotationEvent var5 = new RotationEvent(this.offset5);
            DimasikClient.getDimasikClient().getEventBus().post(var5);
            mc.player.setYRot(var5.getOffset().x);
            mc.player.setXRot(var5.getOffset().y);
         }
      }
   }

   @Generated
   public Vector2f getOffset5() {
      return this.offset5;
   }

   public void handleAim(AimEvent var1) {
      if (this.isAuraRotating()) {
         this.reset();
      } else {
         this.applyRotation(Rotation.RotationSpeed.MEDIUM, 6);
      }
   }

   public Rotation getActiveRotation() {
      Rotation var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation();
      return var1 != null ? var1 : this.rotation;
   }

   private void applyAuraRotation(AimAssistRotationEvent var1) {
      Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      if (var2 != null && var2.shouldClientLook()) {
         float var4 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         var2.updateRotation(var4);
         var1.setValue(var2.getValue7());
         var1.setValue2(var2.getValue8());
      } else {
         Rotation var3 = this.rotation != null ? this.rotation : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation();
         if (var3 != null) {
            if (var3.shouldApply()) {
               return;
            }

            var1.setValue(this.offset4.x);
            var1.setValue2(this.offset4.y);
         }
      }
   }

   public void onAttack(AttackEvent var1) {
      if (!this.isAuraRotating()) {
         this.applyRotation(Rotation.RotationSpeed.FAST, 24);
      }
   }

   private void updateRotation() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      Rotation var2 = var1.getRotation();
      if (this.getActiveRotation() == null || this.getActiveRotation().getRotationSpeed() == Rotation.RotationSpeed.SLOW) {
         var1.updateRelease();
         if (var2 == null && this.rotation != null) {
            this.rotation.setEnabled3(true);
            this.offset5.set(this.rotation.calculateRotation(this.offset5, this.offset4));
            mc.player.setYRot(this.offset5.x);
            mc.player.setXRot(this.offset5.y);
            if (var1.isCurrentRotation(this.rotation)) {
               this.update();
            } else {
               Vector2f var5 = new Vector2f(Mth.wrapDegrees(this.offset4.x), this.offset4.y);
               Vector2f var4 = new Vector2f(Mth.wrapDegrees(this.offset5.x), this.offset5.y);
               if (var5.distance(var4) < TEXT_4) {
                  this.update();
               }
            }
         } else if (var2 != null && var2.getPosition() != null) {
            if (this.rotation != var2) {
               if (this.rotation == null && var2.getEnabled2()) {
                  this.offset4.set(mc.player.getYRot(), mc.player.getXRot());
               }

               this.rotation = var2;
            }

            this.offset5.set(var2.calculateRotation(this.offset5, var2.getRotationOffset()));
            RotationEvent var3 = new RotationEvent(this.offset5);
            DimasikClient.getDimasikClient().getEventBus().post(var3);
            mc.player.setYRot(var3.getOffset().x);
            mc.player.setXRot(var3.getOffset().y);
         }
      }
   }

   public void update() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      boolean var2 = this.rotation == var1.getRotationStateMachine();
      boolean var3 = var1.clearRotation(this.rotation);
      this.rotation.reset4();
      this.rotation = null;
      if (var3) {
         mc.player.setYRot(this.offset4.x);
         mc.player.setXRot(this.offset4.y);
      } else {
         if (this.offset4.x != 0.0F) {
            if (var2) {
               mc.player.setYRot(this.offset4.x * (mc.player.getYRot() / this.offset4.x));
            } else {
               mc.player.setYRot(mc.player.getYRot() + Mth.wrapDegrees(this.offset4.x - mc.player.getYRot()));
            }
         }

         mc.player.setXRot(this.offset4.y);
      }
   }

   private boolean isAuraRotating() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      TargetManager var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      RotationStateMachine var3 = var2.getRotationStateMachine();
      return var1 != null && var1.isEnabled() && var1.getTypeRotatsii().matchesOption(FUNTIMESNAP) || this.rotation == var3 || var2.getRotation() == var3;
   }

   public void clearRotation(Rotation var1) {
      if (this.rotation == var1) {
         this.rotation = null;
         this.offset5.set(this.offset4);
         if (mc.player != null) {
            mc.player.setYRot(this.offset4.x);
            mc.player.setXRot(this.offset4.y);
         }
      }
   }

   @Generated
   public Vector2f getOffset4() {
      return this.offset4;
   }

   private void reset() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      TargetManager var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      var2.updateRelease();
      Rotation var3 = var2.getRotation();
      Rotation var4 = this.rotation != null ? this.rotation : var2.getRotation();
      if (var4 == null || var4.getRotationSpeed() == Rotation.RotationSpeed.FAST || var4 == var2.getProjectionUtil()) {
         if (var3 != null || this.rotation != null) {
            if (var3 == null) {
               this.rotation.setEnabled3(true);
               this.offset5.set(this.rotation.calculateRotation(this.offset5, this.offset4));
               mc.player.setYRot(this.offset5.x);
               mc.player.setXRot(this.offset5.y);
               if (var2.isCurrentRotation(this.rotation)) {
                  this.update();
               } else {
                  Vector2f var7 = new Vector2f(Mth.wrapDegrees(this.offset4.x), this.offset4.y);
                  Vector2f var6 = new Vector2f(Mth.wrapDegrees(this.offset5.x), this.offset5.y);
                  if (var7.distance(var6) < TEXT_5) {
                     this.update();
                  }
               }
            } else if (var3.getPosition() != null) {
               this.rotation = var3;
               this.offset5.set(var3.calculateRotation(this.offset5, var3.getRotationOffset()));
               RotationEvent var5 = new RotationEvent(this.offset5);
               DimasikClient.getDimasikClient().getEventBus().post(var5);
               mc.player.setYRot(this.offset5.x);
               mc.player.setXRot(this.offset5.y);
            }
         }
      }
   }

   private void onMouseTurn(MouseTurnEvent var1) {
      Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      if (var2 != null && var2.shouldClientLook()) {
         var1.setEnabled(true);
      } else {
         Rotation var3 = this.rotation != null ? this.rotation : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation();
         if (var3 != null) {
            if (var3.shouldApply()) {
               return;
            }

            this.offset4.x = this.offset4.x + var1.getValue() * TEXT_6;
            this.offset4.y = this.offset4.y + var1.getValue2() * TEXT_7;
            this.offset4.y = Math.clamp(this.offset4.y, TEXT_8, TEXT_9);
            var1.setEnabled(true);
         } else {
            this.offset4.set(mc.player.getYRot(), mc.player.getXRot());
            this.offset5.set(mc.player.getYRot(), mc.player.getXRot());
         }

         this.offset3.x = this.offset3.x + var1.getValue() * TEXT_10;
         this.offset3.y = this.offset3.y + var1.getValue2() * TEXT_11;
         this.offset3.y = Math.clamp(this.offset4.y, TEXT_12, TEXT_13);
      }
   }

   @Generated
   public Vector2f getOffset3() {
      return this.offset3;
   }
}
