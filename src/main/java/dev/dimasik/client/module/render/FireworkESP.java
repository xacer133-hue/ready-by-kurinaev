package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class FireworkESP extends Module {
   private final CheckboxSetting pokazyvatTime;
   private final CheckboxSetting colorTemy;
   private final ColorSetting color;
   private final SliderSetting timeMetki;
   private final SliderSetting radiusObedineniya;
   private final Queue<Vec3> queue;
   private final List<FireworkESP.FireworkTrail> fireworkTrailList;
   private ClientLevel level;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String FIREWORKESP = "FireworkESP";
   private static final String POKAZYVAET_MESTA_ZAPUSKA = "Показывает места запуска фейерверков";
   private static final String POKAZYVAT_TIME = "Показывать время";
   private static final String COLOR_TEMY = "Цвет темы";
   private static final String COLOR = "Цвет";
   private static final int TEXT_47 = -9905665;
   private static final String TIME_METKI = "Время метки";
   private static final float TEXT_5 = 8.0F;
   private static final float TEXT_6 = 3.0F;
   private static final float TEXT_7 = 20.0F;
   private static final float TEXT_8 = 0.5F;
   private static final String RADIUS_OBEDINENIYA = "Радиус объединения";
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 12.0F;
   private static final float TEXT_11 = 0.5F;
   private static final float TEXT_12 = 1000.0F;
   private static final float TEXT_13 = 1000.0F;
   private static final double TEXT_14 = 0.5;
   private static final float TEXT_15 = 0.002F;
   private static final String TEXT_16 = "%.1fс";
   private static final double TEXT_17 = 1000.0;
   private static final float TEXT_18 = 0.92F;
   private static final float TEXT_19 = 0.08F;
   private static final float TEXT_20 = 16.0F;
   private static final float TEXT_21 = 28.0F;
   private static final float TEXT_22 = 6.0F;
   private static final float TEXT_23 = 5.0F;
   private static final float TEXT_24 = 12.0F;
   private static final float TEXT_25 = 25.0F;
   private static final float TEXT_26 = 10.0F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 4.0F;
   private static final float TEXT_30 = 4.0F;
   private static final float TEXT_31 = 14.0F;
   private static final float TEXT_32 = 145.0F;
   private static final float TEXT_33 = 10.0F;
   private static final float TEXT_34 = 180.0F;
   private static final float TEXT_35 = 7.0F;
   private static final float TEXT_36 = 205.0F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 6.0F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 255.0F;
   private static final float TEXT_41 = 5.0F;
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_43 = 255.0F;
   private static final float TEXT_44 = 0.0025F;
   private static final float TEXT_45 = 0.5F;
   private static final long TEXT_46 = 420L;

   public FireworkESP() {
      super(FIREWORKESP, POKAZYVAET_MESTA_ZAPUSKA, Category.RENDER);
      this.pokazyvatTime = new CheckboxSetting(POKAZYVAT_TIME, true);
      this.colorTemy = new CheckboxSetting(COLOR_TEMY, true);
      this.color = new ColorSetting(COLOR, false, TEXT_47).visibleWhen(() -> !this.colorTemy.getValue());
      this.timeMetki = new SliderSetting(TIME_METKI, TEXT_5, TEXT_6, TEXT_7).setValue4(TEXT_8);
      this.radiusObedineniya = new SliderSetting(RADIUS_OBEDINENIYA, TEXT_9, 1.0F, TEXT_10).setValue4(TEXT_11);
      this.queue = new ConcurrentLinkedQueue<>();
      this.fireworkTrailList = new ArrayList<>();
      this.eventListener = this::onPacket;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::onRender2D;
      this.addSettings(this.pokazyvatTime, this.colorTemy, this.color, this.timeMetki, this.radiusObedineniya);
   }

   private void addTrail(Vec3 var1) {
      double var2 = this.radiusObedineniya.getValue() * this.radiusObedineniya.getValue();
      long var4 = System.currentTimeMillis();

      for (FireworkESP.FireworkTrail var7 : this.fireworkTrailList) {
         if (var4 - var7.time < var7.time2 && var7.position.distanceToSqr(var1) <= var2) {
            var7.start((long)(this.timeMetki.getValue() * TEXT_12));
            return;
         }
      }

      this.fireworkTrailList.add(new FireworkESP.FireworkTrail(var1, (long)(this.timeMetki.getValue() * TEXT_13)));
   }

   private int setAlpha(int var1, int var2) {
      return ColorHelper.packArgb(
         ColorHelper.getRed(var1), ColorHelper.getGreen(var1), ColorHelper.getBlue(var1), Mth.clamp(var2, 0, 255)
      );
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSoundPacket var2) {
         if (var2.getSound().value() == SoundEvents.FIREWORK_ROCKET_LAUNCH) {
            this.queue.add(new Vec3(var2.getX(), var2.getY(), var2.getZ()));
         }
      }
   }

   private void onRender2D(Render2DEvent var1) {
      if (var1.getGraphics() != null && !this.fireworkTrailList.isEmpty() && mc.player != null) {
         RenderContext.setMatrix(new Matrix4f());
         long var2 = System.currentTimeMillis();

         for (FireworkESP.FireworkTrail var5 : this.fireworkTrailList) {
            Vector2f var6 = WorldToScreen.toScreen(var5.position.add(0.0, TEXT_14, 0.0));
            if (var6 != null) {
               float var7 = var5.getProgress(var2);
               if (!(var7 <= TEXT_15)) {
                  float var8 = var5.computeProgress(var2);
                  int var9 = this.getTrailColor(var5, var2);
                  String var10 = String.format(Locale.ROOT, TEXT_16, Math.max(0.0, (var5.time2 - (var2 - var5.time)) / TEXT_17));
                  String var11 = this.pokazyvatTime.getValue() ? var10 : "";
                  byte var12 = 11;
                  float var13 = TEXT_18 + TEXT_19 * var8;
                  float var14 = TEXT_20 * var13;
                  float var15 = var11.isEmpty() ? 0.0F : RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, var12);
                  float var16 = var11.isEmpty() ? TEXT_21 : TEXT_22 + var14 + TEXT_23 + var15 + TEXT_24;
                  float var17 = TEXT_25;
                  float var18 = (1.0F - var8) * TEXT_26;
                  float var19 = var6.x - var16 * TEXT_27;
                  float var20 = var6.y - var17 * TEXT_28 + var18;
                  RenderContext.drawRoundedRect5(
                     var19 - 2.0F, var20 - 2.0F, var16 + TEXT_29, var17 + TEXT_30, TEXT_31, this.setAlpha(var9, Math.round(TEXT_32 * var7))
                  );
                  RenderContext.drawRoundedRect5(var19, var20, var16, var17, TEXT_33, ColorHelper.packArgb(0, 0, 0, Math.round(TEXT_34 * var7)));
                  RenderContext.drawRoundedRect(var19, var20, var16, var17, TEXT_35, ColorHelper.packArgb(8, 13, 22, Math.round(TEXT_36 * var7)));
                  float var21 = var11.isEmpty() ? var19 + (var16 - var14) * TEXT_37 : var19 + TEXT_38;
                  float var22 = var20 + (var17 - var14) * TEXT_39;
                  RenderContext.setValue(var7 * TEXT_40);

                  try {
                     RenderContext.drawItem(Items.FIREWORK_ROCKET.getDefaultInstance(), var21, var22, var13, false);
                  } finally {
                     RenderContext.resetValue();
                  }

                  if (!var11.isEmpty()) {
                     float var23 = var21 + var14 + TEXT_41;
                     float var24 = RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), var20 + var17 * TEXT_42, var12);
                     RenderContext.drawText(
                        Fonts.getMediumFontPacket(), var11, var23, var24, var12, ColorHelper.packArgb(238, 247, 255, Math.round(TEXT_43 * var7))
                     );
                  }
               }
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         if (this.level != mc.level) {
            this.clear();
            this.level = mc.level;
         }

         Vec3 var2;
         while ((var2 = this.queue.poll()) != null) {
            this.addTrail(var2);
         }

         long var3 = System.currentTimeMillis();
         this.fireworkTrailList.removeIf(var2x -> var3 - var2x.time > var2x.time2 + TEXT_46);
      } else {
         this.clear();
      }
   }

   private int getTrailColor(FireworkESP.FireworkTrail var1, long var2) {
      if (!this.colorTemy.getValue()) {
         return this.color.getValue();
      }

      float var4 = (Mth.sin((float)(var2 - var1.time) * TEXT_44) + 1.0F) * TEXT_45;
      return ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.MAIN), ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO), var4
      );
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   private void clear() {
      this.queue.clear();
      this.fireworkTrailList.clear();
      this.level = null;
   }

   private static final class FireworkTrail {
      public final Vec3 position;
      public long time = System.currentTimeMillis();
      public long time2;
      public static final float TEXT_1 = 260.0F;
      public static final double TEXT_2 = 3.0;
      public static final float TEXT_3 = 420.0F;

      public float getProgress(long var1) {
         long var3 = var1 - this.time;
         if (var3 <= this.time2) {
            return this.computeProgress(var1);
         }

         float var5 = 1.0F - Mth.clamp((float)(var3 - this.time2) / TEXT_3, 0.0F, 1.0F);
         return var5 * var5;
      }

      public FireworkTrail(Vec3 var1, long var2) {
         this.position = var1;
         this.time2 = var2;
      }

      public float computeProgress(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.time) / TEXT_1, 0.0F, 1.0F);
         return 1.0F - (float)Math.pow(1.0F - var3, TEXT_2);
      }

      public void start(long var1) {
         this.time = System.currentTimeMillis();
         this.time2 = var1;
      }
   }
}
