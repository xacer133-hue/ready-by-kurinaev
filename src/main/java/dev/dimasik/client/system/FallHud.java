package dev.dimasik.client.system;

public class FallHud extends TotemHandler {
   private static final float TEXT_1 = 5.0F;
   private static final String FALL = "Падение";

   @Override
   public boolean shouldPlaceAnchor() {
      boolean var1 = mc.player.fallDistance >= this.autoTotem.getDistancePadeniya().getValue().floatValue()
         || mc.player.getDeltaMovement().y <= -(this.autoTotem.getDistancePadeniya().getValue() / TEXT_1);
      return this.autoTotem.getProverki().isOptionEnabled(FALL) && var1;
   }
}
