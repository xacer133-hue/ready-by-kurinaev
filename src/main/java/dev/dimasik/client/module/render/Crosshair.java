package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CategoryAnimation;

public class Crosshair extends Module {
   private final SliderSetting probel;
   private final SliderSetting dlina;
   private final SliderSetting thickness;
   private final CheckboxSetting dinamicheskiy;
   private final SliderSetting strengthRasshireniya;
   private final CheckboxSetting menyatColorPri;
   private final ColorSetting color;
   private final ColorSetting colorPriNavedenii;
   private final EventListener<Render2DEvent.Render2DEventPayload> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private boolean enabled3;
   private final CategoryAnimation animation2;
   private static final String CROSSHAIR = "Crosshair";
   private static final String KASTOMNYY_CROSSHAIR = "Кастомный прицел";
   private static final String PROBEL = "Пробел";
   private static final float TEXT_16 = 5.0F;
   private static final float TEXT_22 = 0.1F;
   private static final String DLINA = "Длина";
   private static final float TEXT_32 = 4.0F;
   private static final float TEXT_42 = 5.0F;
   private static final float TEXT_5 = 0.1F;
   private static final String THICKNESS = "Толщина";
   private static final float TEXT_6 = 5.0F;
   private static final float TEXT_7 = 0.1F;
   private static final String DINAMICHESKIY = "Динамический";
   private static final String STRENGTH_RASSHIRENIYA = "Сила расширения";
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 15.0F;
   private static final String MENYAT_COLOR_PRI = "Менять цвет при наведении";
   private static final String COLOR = "Цвет";
   private static final String COLOR_PRI_NAVEDENII = "Цвет при наведении";
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 0.5F;
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 0.5F;

   private void onRender2D(Render2DEvent.Render2DEventPayload var1) {
      if (mc.player != null && mc.level != null) {
         if (!mc.gui.hud.isHidden()) {
            if (mc.options.getCameraType().isFirstPerson()) {
               this.animation2.setTargetValue(this.enabled3 ? 1.0F : 0.0F);
               int var2 = Math.max(2, mc.getWindow().getGuiScale());
               float var3 = this.probel.getValue() * var2;
               float var4 = this.thickness.getValue() * var2;
               float var5 = this.dlina.getValue() * var2;
               float var6 = mc.getWindow().getScreenWidth() / 2.0F - TEXT_12;
               float var7 = mc.getWindow().getScreenHeight() / 2.0F - TEXT_13;
               int var8 = ColorHelper.mixColors(this.color.getValue(), this.colorPriNavedenii.getValue(), this.animation2.getValue());
               int var9 = ColorHelper.packRgb(0, 0, 0);
               if (this.dinamicheskiy.getValue()) {
                  var3 = offset(var3, mc.player.getAttackStrengthScale(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true)), this.strengthRasshireniya.getValue());
               }

               float var10 = var4 / 2.0F;
               this.drawOutline(var6 - var3 - var5, var7 - var10, var5, var4, var8, var9);
               this.drawOutline(var6 + var3, var7 - var10, var5, var4, var8, var9);
               this.drawOutline(var6 - var10, var7 - var3 - var5, var4, var5, var8, var9);
               this.drawOutline(var6 - var10, var7 + var3, var4, var5, var8, var9);
               var1.setEnabled(true);
            }
         }
      }
   }

   private void drawOutline(float var1, float var2, float var3, float var4, int var5, int var6) {
      this.drawRect(var1 - TEXT_14, var2 - TEXT_15, var3 + 1.0F, var4 + 1.0F, var6);
      this.drawRect(var1, var2, var3, var4, var5);
   }

   public Crosshair() {
      super(CROSSHAIR, KASTOMNYY_CROSSHAIR, Category.RENDER);
      this.probel = new SliderSetting(PROBEL, 1.0F, 0.0F, TEXT_16).setValue4(TEXT_22);
      this.dlina = new SliderSetting(DLINA, TEXT_32, 1.0F, TEXT_42).setValue4(TEXT_5);
      this.thickness = new SliderSetting(THICKNESS, 1.0F, 1.0F, TEXT_6).setValue4(TEXT_7);
      this.dinamicheskiy = new CheckboxSetting(DINAMICHESKIY, true);
      this.strengthRasshireniya = new SliderSetting(STRENGTH_RASSHIRENIYA, TEXT_8, TEXT_9, TEXT_10).setValue4(1.0F).visibleWhen(() -> this.dinamicheskiy.getValue());
      this.menyatColorPri = new CheckboxSetting(MENYAT_COLOR_PRI, false);
      this.color = new ColorSetting(COLOR, true, -1);
      this.colorPriNavedenii = new ColorSetting(COLOR_PRI_NAVEDENII, true, ColorHelper.packRgb(255, 0, 0)).visibleWhen(() -> this.menyatColorPri.getValue());
      this.eventListener = this::onRender2D;
      this.eventListener2 = this::update;
      this.enabled3 = false;
      this.animation2 = new CategoryAnimation(0.0F, TEXT_11);
      this.addSettings(this.dlina, this.probel, this.thickness, this.dinamicheskiy, this.strengthRasshireniya, this.menyatColorPri, this.color, this.colorPriNavedenii);
   }

   public void drawRect(float var1, float var2, float var3, float var4, int var5) {
      RenderContext.drawRoundedRect(var1, var2, var3, var4, 0.0F, var5);
   }

   private void update(PlayerTickEvent var1) {
      this.enabled3 = false;
      if (this.menyatColorPri.getValue() && mc.crosshairPickEntity != null && mc.crosshairPickEntity.asLivingEntity() != null) {
         this.enabled3 = true;
      }
   }

   private static float offset(float var0, float var1, float var2) {
      return var0 + (1.0F - var1) * var2;
   }
}
