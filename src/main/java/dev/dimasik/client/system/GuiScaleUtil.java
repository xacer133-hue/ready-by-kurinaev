package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import lombok.Generated;

public final class GuiScaleUtil {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static float toGuiScaled(float var0, float var1) {
      return var1 + (var0 - var1) / getGuiScale();
   }

   public static float applyScale(float var0, float var1) {
      return var1 + (var0 - var1) / getGuiScale();
   }

   public static float getGuiScale() {
      try {
         return DimasikClient.getDimasikClient() != null
               && DimasikClient.getDimasikClient().getClientManagerRegistry() != null
               && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
               && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud() != null
            ? DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getSizeOffset()
            : 1.0F;
      } catch (Throwable var1) {
         return 1.0F;
      }
   }

   @Generated
   private GuiScaleUtil() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }
}
