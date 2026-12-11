package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CameraUpdateEvent;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class HpHelper extends Module {
   private static HpHelper hpHelper;
   private static final String U_VAS_MALOE = "У вас малое количество здоровья";
   private final SliderSetting health;
   private final CategoryAnimation animation2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<CameraUpdateEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String HPHELPER = "HpHelper";
   private static final String KRASIT_WORLD_KRASNYY = "Красит мир в красный, когда мало здоровья";
   private static final String HEALTH = "Здоровье";
   private static final float TEXT_110 = 6.0F;
   private static final float TEXT_22 = 20.0F;
   private static final float TEXT_32 = 12.0F;
   private static final float TEXT_42 = 0.45F;
   private static final float TEXT_5 = 0.55F;
   private static final float TEXT_6 = 0.45F;
   private static final float TEXT_7 = 6.0F;
   private static final float TEXT_8 = 0.75F;
   private static final float TEXT_9 = 0.04F;
   private static final int TEXT_10 = -16777216;
   private static final float TEXT_11 = 0.01F;
   private static final float TEXT_12 = 0.82F;
   private static final float TEXT_13 = 0.18F;
   private static final float TEXT_14 = 280.0F;
   private static final String U_VAS_MALOE2 = "У вас малое количество здоровья";
   private static final float TEXT_15 = 18.0F;
   private static final float TEXT_16 = 11.0F;
   private static final float TEXT_17 = 0.18F;
   private static final String U_VAS_MALOE3 = "У вас малое количество здоровья";
   private static final float TEXT_18 = 200.0F;
   private static final String U_VAS_MALOE4 = "У вас малое количество здоровья";
   private static final float TEXT_19 = 255.0F;

   @Override
   public void onDisable() {
      this.animation2.snapTo(0.0F);
   }

   public static boolean isHpHelperActive() {
      return hpHelper != null && hpHelper.isEnabled() && hpHelper.isLowHealth();
   }

   public static float getHealthRatio() {
      if (isHpHelperActive() && mc.player != null) {
         float var0 = hpHelper.health.getValue();
         float var1 = mc.player.getHealth();
         float var2 = 1.0F - Mth.clamp(var1 / Math.max(1.0F, var0), 0.0F, 1.0F);
         return Mth.clamp(TEXT_42 + var2 * TEXT_5, TEXT_6, 1.0F);
      } else {
         return 0.0F;
      }
   }

   public static int getHealthColor() {
      float var0 = getHealthRatio();
      int var1 = Mth.lerpInt(var0, 110, 210);
      int var2 = Mth.lerpInt(var0, 16, 4);
      int var3 = Mth.lerpInt(var0, 16, 4);
      return var1 << 16 | var2 << 8 | var3;
   }

   public HpHelper() {
      super(HPHELPER, KRASIT_WORLD_KRASNYY, Category.MISC);
      this.health = new SliderSetting(HEALTH, TEXT_110, 1.0F, TEXT_22).setValue4(1.0F);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_32, EasingCurves.doubleTransform6);
      this.eventListener = this::updateAnimation;
      this.eventListener2 = this::applyCameraShake;
      this.eventListener3 = this::onRender;
      hpHelper = this;
      this.addSettings(this.health);
   }

   private void updateAnimation(PlayerTickEvent var1) {
      this.animation2.setTargetValue(this.isLowHealth() ? 1.0F : 0.0F);
   }

   private void onRender(Render2DEvent var1) {
      this.animation2.setTargetValue(this.isLowHealth() ? 1.0F : 0.0F);
      float var2 = this.animation2.getValue();
      if (!(var2 <= TEXT_11)) {
         float var3 = TEXT_12 + TEXT_13 * Mth.sin((float)System.currentTimeMillis() / TEXT_14);
         float var4 = var2 * var3;
         float var5 = mc.getWindow().getScreenWidth();
         float var6 = mc.getWindow().getScreenHeight();
         byte var7 = 16;
         float var8 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(U_VAS_MALOE2, var7, 0.0F);
         float var9 = RenderContext.getTextWidth(Fonts.getMediumFontPacket(), var7);
         float var10 = TEXT_15;
         float var11 = TEXT_16;
         float var12 = var8 + var10 * 2.0F;
         float var13 = var9 + var11 * 2.0F;
         float var14 = (var5 - var12) / 2.0F;
         float var15 = var6 * TEXT_17;
         float var16 = var14 + var10;
         float var17 = RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), U_VAS_MALOE3, var15 + var13 / 2.0F, var7);
         RenderContext.setMatrix(new Matrix4f());
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            Render2D.drawRoundedRect4(var14, var15, var12, var13, var13 / 2.0F, ColorHelper.packArgb(12, 4, 4, (int)(TEXT_18 * var2)));
            Render2D.drawText(
               Fonts.getMediumFontPacket(), U_VAS_MALOE4, var16, var17, var7, ColorHelper.packArgb(255, 92, 92, (int)(TEXT_19 * var4))
            );
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
         }
      }
   }

   private boolean isLowHealth() {
      if (mc.player == null || mc.level == null) {
         return false;
      } else {
         return !mc.player.isCreative() && !mc.player.isSpectator() ? mc.player.getHealth() <= this.health.getValue() : false;
      }
   }

   private void applyCameraShake(CameraUpdateEvent var1) {
      if (this.isLowHealth()) {
         float var2 = getHealthRatio();
         float var3 = Math.max(TEXT_7, var1.getValue() * (1.0F - var2 * TEXT_8));
         var1.set(var3 * TEXT_9, var3);
         int var4 = Mth.lerpInt(var2, 130, 210);
         int var5 = Mth.lerpInt(var2, 8, 4);
         int var6 = Mth.lerpInt(var2, 8, 4);
         var1.setTicks(TEXT_10 | var4 << 16 | var5 << 8 | var6);
      }
   }
}
