package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.resources.Identifier;

public final class IdentifierFactory {
   private static final String DIMASIK = "dimasik";
   private static final String DIMASIK2 = "dimasik";
   private static final String DIMASIK3 = "dimasik";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static Identifier getFontIdentifier(String var0) {
      String path = var0.startsWith("fonts/") ? var0 : "fonts/" + var0;
      return Identifier.fromNamespaceAndPath(DIMASIK2, path);
   }

   @Generated
   private IdentifierFactory() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static Identifier getImageIdentifier(String var0) {
      String path = var0.startsWith("images/") ? var0 : "images/" + var0;
      if (!path.endsWith(".png")) {
         path = path + ".png";
      }
      return Identifier.fromNamespaceAndPath(DIMASIK3, path);
   }

   public static Identifier getCoreIdentifier(String var0) {
      String path = var0.startsWith("core/") ? var0 : "core/" + var0;
      return Identifier.fromNamespaceAndPath(DIMASIK, path);
   }
}
