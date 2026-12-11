package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import lombok.Generated;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;

public final class RotationUtil implements MinecraftAccess {
   private static final RotationUtil.RotationPacketListener rotationPacketListener = new RotationUtil.RotationPacketListener();
   private static boolean enabled = false;
   private static final float TEXT_1 = -45.0F;
   private static final float TEXT_2 = 45.0F;
   private static final float TEXT_3 = 45.0F;
   private static final float TEXT_4 = -45.0F;
   private static final float TEXT_5 = -1.0F;
   private static final float TEXT_6 = 90.0F;
   private static final float TEXT_7 = 180.0F;
   private static final float TEXT_8 = -0.5F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = 90.0F;
   private static final float TEXT_11 = 90.0F;
   private static final float value = Float.MAX_VALUE;
   private static final float TEXT_12 = -1.0F;
   private static final float TEXT_13 = -1.0F;
   private static final float value2 = Float.MAX_VALUE;
   private static final float TEXT_14 = -1.0F;
   private static final float TEXT_15 = -1.0F;
   private static final float TEXT_16 = 180.0F;
   private static final float TEXT_17 = -0.5F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 90.0F;
   private static final float TEXT_20 = 90.0F;
   private static final double TEXT_21 = -1.0;
   private static final float TEXT_22 = 90.0F;
   private static final float TEXT_23 = 90.0F;
   private static final float TEXT_24 = 90.0F;
   private static final float TEXT_25 = 90.0F;
   private static final float TEXT_26 = -1.0F;
   private static final float TEXT_27 = 180.0F;
   private static final float TEXT_28 = 90.0F;
   private static final float TEXT_29 = 90.0F;
   private static final float TEXT_30 = 45.0F;
   private static final float TEXT_31 = 45.0F;
   private static final float TEXT_32 = 45.0F;
   private static final float TEXT_33 = 45.0F;
   private static final float TEXT_34 = -1.0F;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void stopMovement(double var0) {
      float var2 = mc.player.input.getMoveVector().y;
      float var3 = mc.player.input.getMoveVector().x;
      float var4 = mc.player.getYRot();
      if (var2 == 0.0F && var3 == 0.0F) {
         mc.player.setDeltaMovement(0.0, mc.player.getDeltaMovement().y, 0.0);
      } else {
         if (var2 != 0.0F) {
            if (var3 > 0.0F) {
               var4 += var2 > 0.0F ? TEXT_1 : TEXT_2;
            } else if (var3 < 0.0F) {
               var4 += var2 > 0.0F ? TEXT_3 : TEXT_4;
            }

            var3 = 0.0F;
            var2 = var2 > 0.0F ? 1.0F : TEXT_5;
         }

         double var5 = Math.toRadians(var4 + TEXT_6);
         double var7 = var2 * var0 * Math.cos(var5) + var3 * var0 * Math.sin(var5);
         double var9 = var2 * var0 * Math.sin(var5) - var3 * var0 * Math.cos(var5);
         mc.player.setDeltaMovement(var7, mc.player.getDeltaMovement().y, var9);
      }
   }

   @Generated
   private RotationUtil() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void applyRotation(RotationRequest var0) {
      float var1 = var0.getValue();
      float var2 = var0.getValue2();
      double var3 = Mth.wrapDegrees(
         Math.toDegrees(computeYaw(mc.player.isFallFlying() ? mc.player.getYRot() : DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset4().x, var1, var2))
      );
      if (var1 != 0.0F || var2 != 0.0F) {
         float var5 = 0.0F;
         float var6 = 0.0F;
         float var7 = value;

         for (float var8 = TEXT_12; var8 <= 1.0F; var8++) {
            for (float var9 = TEXT_13; var9 <= 1.0F; var9++) {
               if (var9 != 0.0F || var8 != 0.0F) {
                  double var10 = Mth.wrapDegrees(Math.toDegrees(computeYaw(mc.player.getYRot(), var8, var9)));
                  double var12 = Math.abs(Mth.wrapDegrees(var3 - var10));
                  if (var12 < var7) {
                     var7 = (float)var12;
                     var5 = var8;
                     var6 = var9;
                  }
               }
            }
         }

         var0.setEnabled8(var5 > 0.0F);
         var0.setEnabled2(var5 < 0.0F);
         var0.setEnabled3(var6 > 0.0F);
         var0.setEnabled4(var6 < 0.0F);
         var0.setValue(var5);
         var0.setValue2(var6);
      }
   }

   public static boolean hasMovementInput() {
      Vec2 var0 = mc.player.input.getMoveVector();
      return var0.y != 0.0F || var0.x != 0.0F;
   }

   public static double[] getDirection() {
      float var0 = getMovementYaw();
      if (var0 == TEXT_34) {
         return new double[]{0.0, 0.0};
      }

      double var1 = Math.toRadians(var0);
      return new double[]{-Math.sin(var1), Math.cos(var1)};
   }

   public static double getMoveAngle(boolean var0) {
      Vec2 var1 = mc.player.input.getMoveVector();
      float var2 = var1.y;
      float var3 = var1.x;
      float var4 = mc.player.getYRot();
      if (var2 < 0.0F) {
         var4 += TEXT_7;
      }

      float var5 = 1.0F;
      if (var2 < 0.0F) {
         var5 = TEXT_8;
      } else if (var2 > 0.0F) {
         var5 = TEXT_9;
      }

      if (var3 > 0.0F) {
         var4 -= TEXT_10 * var5;
      }

      if (var3 < 0.0F) {
         var4 += TEXT_11 * var5;
      }

      return var0 ? Math.toRadians(var4) : var4;
   }

   public static void applyTravel(double var0, double var2) {
      double var4 = mc.player.input.getMoveVector().y;
      double var6 = mc.player.input.getMoveVector().x;
      float var8 = mc.player.getYRot();
      double var9 = 0.0;
      if (mc.options.keyJump.isDown()) {
         var9 = var2;
      } else if (mc.options.keyShift.isDown()) {
         var9 = -var2;
      }

      if (var4 == 0.0 && var6 == 0.0) {
         mc.player.setDeltaMovement(0.0, var9, 0.0);
      } else {
         if (var4 != 0.0) {
            if (var6 > 0.0) {
               var8 += var4 > 0.0 ? -45 : 45;
            } else if (var6 < 0.0) {
               var8 += var4 > 0.0 ? 45 : -45;
            }

            var6 = 0.0;
            if (var4 > 0.0) {
               var4 = 1.0;
            } else if (var4 < 0.0) {
               var4 = TEXT_21;
            }
         }

         mc.player
            .setDeltaMovement(
               var4 * var0 * Mth.cos((float)Math.toRadians(var8 + TEXT_22)) + var6 * var0 * Mth.sin((float)Math.toRadians(var8 + TEXT_23)),
               var9,
               var4 * var0 * Mth.sin((float)Math.toRadians(var8 + TEXT_24)) - var6 * var0 * Mth.cos((float)Math.toRadians(var8 + TEXT_25))
            );
      }
   }

   public static float getMovementYaw() {
      boolean var0 = mc.options.keyRight.isDown();
      boolean var1 = mc.options.keyLeft.isDown();
      boolean var2 = mc.options.keyUp.isDown();
      boolean var3 = mc.options.keyDown.isDown();
      float var4 = mc.player.getYRot();
      if (!var0 && !var3 && !var1 && !var2) {
         return TEXT_26;
      }

      if (var3) {
         var4 -= TEXT_27;
      }

      boolean var5 = (var3 || var2) && (!var3 || !var2);
      if (!var5) {
         if (var1) {
            var4 -= TEXT_28;
         }

         if (var0) {
            var4 += TEXT_29;
         }
      } else if (var4 == mc.player.getYRot()) {
         if (var1) {
            var4 -= TEXT_30;
         }

         if (var0) {
            var4 += TEXT_31;
         }
      } else {
         if (var1) {
            var4 += TEXT_32;
         }

         if (var0) {
            var4 -= TEXT_33;
         }
      }

      return Mth.wrapDegrees(var4);
   }

   private static void onPacketSend(PacketSendEvent var0) {
      if (var0.getPacket() instanceof ServerboundPlayerCommandPacket var1) {
         if (var1.getAction().equals(Action.STOP_SPRINTING)) {
            enabled = false;
         } else if (var1.getAction().equals(Action.START_SPRINTING)) {
            enabled = true;
         }
      }
   }

   public static double computeYaw(float var0, double var1, double var3) {
      if (var1 < 0.0) {
         var0 += TEXT_16;
      }

      float var5 = 1.0F;
      if (var1 < 0.0) {
         var5 = TEXT_17;
      } else if (var1 > 0.0) {
         var5 = TEXT_18;
      }

      if (var3 > 0.0) {
         var0 -= TEXT_19 * var5;
      }

      if (var3 < 0.0) {
         var0 += TEXT_20 * var5;
      }

      return Math.toRadians(var0);
   }

   public static boolean getEnabled() {
      return enabled;
   }

   public static void applyMotion(double var0) {
      if (hasMovementInput()) {
         double var2 = getMoveAngle(true);
         mc.player.setDeltaMovement(-Math.sin(var2) * var0, mc.player.getDeltaMovement().y, Math.cos(var2) * var0);
      }
   }

   public static void applyRotation(RotationRequest var0, float var1) {
      float var2 = var0.getValue();
      float var3 = var0.getValue2();
      double var4 = Mth.wrapDegrees(Math.toDegrees(computeYaw(mc.player.isFallFlying() ? mc.player.getYRot() : var1, var2, var3)));
      if (var2 != 0.0F || var3 != 0.0F) {
         float var6 = 0.0F;
         float var7 = 0.0F;
         float var8 = value2;

         for (float var9 = TEXT_14; var9 <= 1.0F; var9++) {
            for (float var10 = TEXT_15; var10 <= 1.0F; var10++) {
               if (var10 != 0.0F || var9 != 0.0F) {
                  double var11 = Mth.wrapDegrees(Math.toDegrees(computeYaw(mc.player.getYRot(), var9, var10)));
                  double var13 = Math.abs(Mth.wrapDegrees(var4 - var11));
                  if (var13 < var8) {
                     var8 = (float)var13;
                     var6 = var9;
                     var7 = var10;
                  }
               }
            }
         }

         var0.setEnabled8(var6 > 0.0F);
         var0.setEnabled2(var6 < 0.0F);
         var0.setEnabled3(var7 > 0.0F);
         var0.setEnabled4(var7 < 0.0F);
         var0.setValue(var6);
         var0.setValue2(var7);
      }
   }

   static {
      DimasikClient.getDimasikClient().getEventBus().registerListener(rotationPacketListener);
   }

   public static class RotationPacketListener {
      public final EventListener<PacketSendEvent> eventListener = RotationUtil::onPacketSend;
   }
}
