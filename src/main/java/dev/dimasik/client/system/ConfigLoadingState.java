package dev.dimasik.client.system;

import lombok.Generated;

public final class ConfigLoadingState {
   private static boolean enabled = false;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   public static void setLoading(boolean var0) {
      enabled = var0;
   }

   @Generated
   private ConfigLoadingState() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   @Generated
   public static boolean isLoading() {
      return enabled;
   }
}
