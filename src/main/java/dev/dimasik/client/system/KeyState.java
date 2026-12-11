package dev.dimasik.client.system;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class KeyState {
   public KeyMapping keyMapping;

   @FieldName("isKeyPressed")
   public boolean isKeyDown(int var1) {
      if (var1 == 0) {
         return false;
      }

      long var2 = Minecraft.getInstance().getWindow().handle();
      return GLFW.glfwGetKey(var2, var1) == 1;
   }
}
