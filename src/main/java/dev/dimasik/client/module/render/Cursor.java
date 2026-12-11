package dev.dimasik.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.server.packs.resources.Resource;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class Cursor extends Module {
   private static final int TEXT_12 = 18;
   private static final int TEXT_22 = 1;
   private long time = 0L;
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<Render2DEvent.Render2DPointEvent> eventListener2 = this::onRender2D;
   private static final String CURSOR = "Cursor";
   private static final String KURSOR_KRASNOY_MORDY = "Курсор красной морды";
   private static final String GUI_CURSOR = "gui/cursor";
   private static final int TEXT_32 = 208897;
   private static final int TEXT_42 = 212993;

   private void resetCursor() {
      if (mc.getWindow() != null) {
         GLFW.glfwSetCursor(mc.getWindow().handle(), 0L);
      }
   }

   @Override
   public void onDisable() {
      this.resetCursor();
   }

   private void onTick(PlayerTickEvent var1) {
      this.loadCursor();
      this.applyCursor();
   }

   public Cursor() {
      super(CURSOR, KURSOR_KRASNOY_MORDY, Category.RENDER);
   }

   private void applyCursor() {
      if (this.time != 0L && mc.getWindow() != null) {
         long var1 = mc.getWindow().handle();
         if (mc.gui.screen() != null && GLFW.glfwGetInputMode(var1, TEXT_32) == TEXT_42) {
            GLFW.glfwSetCursor(var1, this.time);
         }
      }
   }

   @Override
   public void onEnable() {
      this.loadCursor();
      this.applyCursor();
   }

   private void onRender2D(Render2DEvent.Render2DPointEvent var1) {
      this.loadCursor();
      this.applyCursor();
   }

   private void loadCursor() {
      if (!this.enabled3 && this.time == 0L) {
         if (mc.getWindow() != null && mc.getResourceManager() != null) {
            this.enabled3 = true;

            try {
               Optional var1 = mc.getResourceManager().getResource(IdentifierFactory.getImageIdentifier(GUI_CURSOR));
               if (var1.isEmpty()) {
                  return;
               }

               try (InputStream var2 = ((Resource)var1.get()).open()) {
                  NativeImage var3 = NativeImage.read(var2);

                  try {
                     int var4 = var3.getWidth();
                     int var5 = var3.getHeight();
                     ByteBuffer var6 = MemoryUtil.memAlloc(var4 * var5 * 4);

                     try {
                        for (int var7 = 0; var7 < var5; var7++) {
                           for (int var8 = 0; var8 < var4; var8++) {
                              int var9 = var3.getPixel(var8, var7);
                              var6.put((byte)(var9 >> 16 & 0xFF));
                              var6.put((byte)(var9 >> 8 & 0xFF));
                              var6.put((byte)(var9 & 0xFF));
                              var6.put((byte)(var9 >> 24 & 0xFF));
                           }
                        }

                        var6.flip();
                        MemoryStack var27 = MemoryStack.stackPush();

                        try {
                           GLFWImage var28 = GLFWImage.malloc(var27);
                           var28.set(var4, var5, var6);
                           this.time = GLFW.glfwCreateCursor(var28, 18, 1);
                        } catch (Throwable var22) {
                           if (var27 != null) {
                              try {
                                 var27.close();
                              } catch (Throwable var21) {
                                 var22.addSuppressed(var21);
                              }
                           }

                           throw var22;
                        }

                        if (var27 != null) {
                           var27.close();
                        }
                     } finally {
                        MemoryUtil.memFree(var6);
                     }
                  } catch (Throwable var24) {
                     if (var3 != null) {
                        try {
                           var3.close();
                        } catch (Throwable var20) {
                           var24.addSuppressed(var20);
                        }
                     }

                     throw var24;
                  }

                  if (var3 != null) {
                     var3.close();
                  }
               }
            } catch (Throwable var26) {
               var26.printStackTrace();
               this.time = 0L;
            }
         }
      }
   }
}
