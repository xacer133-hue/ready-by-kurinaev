package dev.dimasik.client.system;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.resources.Identifier;

public final class ShaderPreprocessor {
   private static final String DIMASIK = "dimasik";
   private static final String VERSION = "#version";
   private static final String VALUE = "(value)";
   private static final String VALUE_2_0 = "((value) * 2.0 - 1.0)";

   private ShaderPreprocessor() {
   }

   public static String processShader(Identifier var0, String var1) {
      if (var1 != null && var0.getNamespace().equals(DIMASIK)) {
         int var2 = var1.indexOf(VERSION);
         int var3 = var2 < 0 ? -1 : var1.indexOf(10, var2);
         if (var3 < 0) {
            return var1;
         }

         String var4 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? VALUE : VALUE_2_0;
         return var1.substring(0, var3 + 1) + "#define DIMASIK_DEPTH_TO_CLIP(value) " + var4 + "\n" + var1.substring(var3 + 1);
      } else {
         return var1;
      }
   }
}
