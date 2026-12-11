package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Fonts;
import java.util.Locale;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class TNTTimer extends Module {
   private static final float TEXT_16 = 64.0F;
   private static final int TEXT_22 = 13;
   private final EventListener<Render2DEvent> eventListener = this::onRender2D;
   private static final String TNTTIMER = "TNTTimer";
   private static final String TIME_VZRYVA_DINAMITA = "Время до взрыва динамита";
   private static final double TEXT_32 = 64.0;
   private static final String TEXT_42 = "%.1f сек";
   private static final float TEXT_5 = 20.0F;
   private static final double TEXT_6 = 0.5;
   private static final float TEXT_7 = 6.0F;
   private static final float TEXT_8 = 13.0F;
   private static final float TEXT_9 = 6.0F;
   private static final float TEXT_10 = 0.5F;
   private static final double TEXT_11 = 125.0;
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_13 = 0.5F;
   private static final float TEXT_14 = 13.0F;
   private static final double TEXT_15 = 255.0;

   public TNTTimer() {
      super(TNTTIMER, TIME_VZRYVA_DINAMITA, Category.RENDER);
   }

   private void onRender2D(Render2DEvent var1) {
      if (var1.getGraphics() != null && mc.player != null && mc.level != null) {
         RenderContext.setMatrix(new Matrix4f());
         float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);

         for (PrimedTnt var4 : mc.level.getEntitiesOfClass(PrimedTnt.class, mc.player.getBoundingBox().inflate(TEXT_32), var0 -> true)) {
            String var5 = String.format(Locale.ROOT, TEXT_42, var4.getFuse() / TEXT_5);
            Vec3 var6 = RotationMath.lerp(new Vec3(var4.xo, var4.yo, var4.zo), var4.position(), var2).add(0.0, var4.getBbHeight() + TEXT_6, 0.0);
            Vector2f var7 = WorldToScreen.toScreen(var6);
            if (var7 != null) {
               float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 13) + TEXT_7;
               float var9 = RenderContext.getTextWidth(Fonts.getMediumFontPacket(), TEXT_8) + TEXT_9;
               float var10 = var7.x - var8 * TEXT_10;
               float var11 = var7.y;
               RenderContext.drawRoundedRect(var10, var11, var8, var9, 0.0F, ColorHelper.packArgb(15, 15, 16, TEXT_11));
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var5,
                  var10 + TEXT_12,
                  RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), var11 + var9 * TEXT_13, TEXT_14),
                  13,
                  ColorHelper.packArgb(255, 55, 55, TEXT_15)
               );
            }
         }
      }
   }
}
