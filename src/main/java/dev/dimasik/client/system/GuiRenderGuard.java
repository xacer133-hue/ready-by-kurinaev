package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;

public final class GuiRenderGuard {
   private static boolean enabled;

   public static void render() {
      enabled = true;

      try {
         Minecraft.getInstance().gameRenderer.guiRenderer.render();
      } finally {
         enabled = false;
      }
   }

   public static boolean getEnabled() {
      return enabled;
   }

   private GuiRenderGuard() {
   }
}
