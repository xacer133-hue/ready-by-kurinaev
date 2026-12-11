package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.LevelSearchUtil;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.WardenTimer;
import dev.dimasik.client.system.Fonts;
import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class WardenESP extends Module {
   private final WardenTimer wardenTimer = new WardenTimer();
   private final EventListener<PlayerTickEvent> eventListener = this::onPlayerTick;
   private final EventListener<WorldRenderEvent> eventListener2 = this::render;
   private final EventListener<Render2DEvent> eventListener3 = this::render;
   private static final String WARDEN_ESP = "Warden ESP";
   private static final String OTOBRAZHAET_SUNDUKI_GORODE = "Отображает сундуки в городе варденов с таймером возрождения";
   private static final double TEXT_18 = 255.0;
   private static final double TEXT_22 = 0.6;
   private static final long TEXT_32 = 1000L;
   private static final String TEXT_42 = "%02d:%02d";
   private static final float TEXT_5 = 28.0F;
   private static final float TEXT_6 = 22.0F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 6.0F;
   private static final double TEXT_10 = 210.0;
   private static final float TEXT_11 = 4.0F;
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_13 = 0.9F;
   private static final float TEXT_14 = 22.0F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 11.0F;
   private static final double TEXT_17 = 255.0;

   private void render(Render2DEvent var1) {
      if (var1.getGraphics() != null && mc.level != null && LevelSearchUtil.isOverworld(mc.level)) {
         RenderContext.setMatrix(new Matrix4f());

         for (BlockPos var3 : this.wardenTimer.getBlockPosList()) {
            WardenTimer.WardenTimerEntry var4 = this.wardenTimer.findEntry(var3);
            if (var4 != null) {
               Vector2f var5 = WorldToScreen.toScreen(Vec3.atCenterOf(var3).add(0.0, TEXT_22, 0.0));
               if (var5 != null) {
                  int var6 = (int)(var4.getRemainingTime() / TEXT_32);
                  String var7 = String.format(Locale.US, TEXT_42, var6 / 60, var6 % 60);
                  float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var7, 11);
                  float var9 = TEXT_5 + var8;
                  float var10 = TEXT_6;
                  float var11 = var5.x - var9 * TEXT_7;
                  float var12 = var5.y - var10 * TEXT_8;
                  RenderContext.drawRoundedRect(var11, var12, var9, var10, TEXT_9, ColorHelper.packArgb(11, 11, 13, TEXT_10));
                  RenderContext.drawItem(Items.CHEST.getDefaultInstance(), var11 + TEXT_11, var12 + TEXT_12, TEXT_13, false);
                  RenderContext.drawText(
                     Fonts.getMediumFontPacket(),
                     var7,
                     var11 + TEXT_14,
                     RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), var12 + var10 * TEXT_15, TEXT_16),
                     11,
                     ColorHelper.packArgb(238, 247, 255, TEXT_17)
                  );
               }
            }
         }
      }
   }

   public WardenESP() {
      super(WARDEN_ESP, OTOBRAZHAET_SUNDUKI_GORODE, Category.RENDER);
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      this.wardenTimer.tick();
   }

   private void render(WorldRenderEvent var1) {
      if (mc.level != null && LevelSearchUtil.isOverworld(mc.level)) {
         VertexConsumer var2 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         Vec3 var3 = var1.getPosition();
         int var4 = ColorHelper.packArgb(255, 100, 100, TEXT_18);

         for (BlockPos var6 : this.wardenTimer.getBlockPosList()) {
            if (this.wardenTimer.findEntry(var6) == null) {
               BoxRenderer.renderBox(
                  var1.getPoseStack(), var2, var3, var6.getX(), var6.getY(), var6.getZ(), var6.getX() + 1.0, var6.getY() + 1.0, var6.getZ() + 1.0, var4, false
               );
            }
         }
      }
   }

   public WardenTimer getWardenTimer() {
      return this.wardenTimer;
   }
}
