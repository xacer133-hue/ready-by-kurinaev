package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import lombok.Generated;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;

public class InventoryAction implements MinecraftAccess {
   private static Object object;
   private final TickCooldown tickCooldown = new TickCooldown();
   private InventoryAction.ActionRunState actionRunState = InventoryAction.ActionRunState.ACTIVE;

   public InventoryAction.ActionResult runWithDelay(Runnable var1, boolean var2) {
      return this.execute(var1, DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue());
   }

   public InventoryAction.ActionResult execute(Runnable var1, int var2) {
      if (hasObject()) {
         return InventoryAction.ActionResult.WAIT;
      }

      KeyMapping[] var3 = new KeyMapping[]{
         mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft, mc.options.keyRight, mc.options.keyJump, mc.options.keySprint
      };

      for (KeyMapping var7 : var3) {
         var7.setDown(false);
      }

      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(true);
      if (!RotationUtil.hasMovementInput()) {
         if (this.actionRunState == InventoryAction.ActionRunState.ACTIVE) {
            var1.run();
            this.tickCooldown.reset();
            this.actionRunState = InventoryAction.ActionRunState.WAIT;
         }

         if (var2 <= 0 || this.tickCooldown.hasElapsed(var2 - 1)) {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(false);
            if (mc.gui.screen() == null) {
               mc.player.connection.send(new ServerboundContainerClosePacket(0));

               for (KeyMapping var12 : var3) {
                  boolean var8 = InputConstants.isKeyDown(mc.getWindow(), var12.key.getValue());
                  var12.setDown(var8);
               }
            }

            this.actionRunState = InventoryAction.ActionRunState.ACTIVE;
            return InventoryAction.ActionResult.SUCCESS;
         }
      } else {
         this.tickCooldown.reset();
      }

      return InventoryAction.ActionResult.WAIT;
   }

   @Generated
   public InventoryAction.ActionRunState getActionRunState() {
      return this.actionRunState;
   }

   public static synchronized boolean isSameObject(Object var0) {
      if (var0 == null) {
         return false;
      }

      if (object == null) {
         object = var0;
      }

      return object == var0;
   }

   public static synchronized void clearIfSame(Object var0) {
      if (object == var0) {
         object = null;
      }
   }

   private static synchronized boolean hasObject() {
      return object != null;
   }

   public void start() {
      this.actionRunState = InventoryAction.ActionRunState.ACTIVE;
   }

   public enum ActionRunState {
      WAIT,
      ACTIVE;
   }

   public enum ActionResult {
      ERROR,
      SUCCESS,
      WAIT;
   }
}
