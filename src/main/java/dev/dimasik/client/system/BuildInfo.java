package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class BuildInfo {
   private IrcConnection ircConnection;
   private boolean enabled;
   private String text;

   public static String getBuildInfo() {
      return "ready by kurinaev";
   }

   public void initTitle() {
      Window var1 = Minecraft.getInstance().getWindow();
      this.text = GLFW.glfwGetWindowTitle(var1.handle());
      var1.setTitle(getBuildInfo());
      this.ircConnection = IrcConnection.getIrcConnection();
      this.enabled = this.ircConnection != null && !this.ircConnection.getEnabled3();
      if (this.ircConnection != null) {
         this.ircConnection.setEnabled(true);
      }

      ChatUtil.clearChat();
   }

   public void reset() {
      ChatUtil.clearChat();
      if (this.text != null) {
         Minecraft.getInstance().getWindow().setTitle(this.text);
      }

      this.text = null;
      if (this.enabled && this.ircConnection == IrcConnection.getIrcConnection()) {
         this.ircConnection.setEnabled(false);
      }

      this.ircConnection = null;
      this.enabled = false;
   }
}
