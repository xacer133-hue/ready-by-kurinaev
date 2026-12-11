package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class ModifierKeys {
   private static boolean isEitherKeyDown(long var0, int var2, int var3) {
      return GLFW.glfwGetKey(var0, var2) == 1 || GLFW.glfwGetKey(var0, var3) == 1;
   }

   private ModifierKeys() {
   }

   public static int getModifiers() {
      long var0 = Minecraft.getInstance().getWindow().handle();
      byte var2 = 0;
      if (isEitherKeyDown(var0, 340, 344)) {
         var2 |= 1;
      }

      if (isEitherKeyDown(var0, 341, 345)) {
         var2 |= 2;
      }

      if (isEitherKeyDown(var0, 342, 346)) {
         var2 |= 4;
      }

      if (isEitherKeyDown(var0, 343, 347)) {
         var2 |= 8;
      }

      return var2;
   }
}
