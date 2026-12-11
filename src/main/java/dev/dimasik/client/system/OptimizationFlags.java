package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.Rain;
import lombok.Generated;

public final class OptimizationFlags {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static boolean shouldOptimize() {
      if (DimasikClient.getDimasikClient() == null) {
         return false;
      }

      Ambience var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
      return Rain.getEnabled6() || isFeatureRemoved(RemovalFeatureEvent.RemovableFeature.RAIN) || var0 != null && var0.shouldRenderWeather();
   }

   @Generated
   private OptimizationFlags() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static boolean isFeatureRemoved(RemovalFeatureEvent.RemovableFeature var0) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getEventBus() != null) {
         RemovalFeatureEvent var1 = new RemovalFeatureEvent(var0);
         DimasikClient.getDimasikClient().getEventBus().post(var1);
         return var1.getEnabled();
      } else {
         return false;
      }
   }
}
