package dev.dimasik.client.system;

import net.minecraft.resources.Identifier;

public class IdentifierHelper {
   @FieldName("of")
   public Identifier createId(String var1, String var2) {
      return Identifier.fromNamespaceAndPath(var1, var2);
   }
}
