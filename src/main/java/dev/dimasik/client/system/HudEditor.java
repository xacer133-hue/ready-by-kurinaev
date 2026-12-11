package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.util.ArrayList;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;

public class HudEditor extends ArrayList<HudElementBase> {
   private static final float TEXT_1 = 26.0F;
   private static final float TEXT_2 = 40.0F;
   private static final float[] values = new float[]{
      HudEditor.TEXT_68,
      HudEditor.TEXT_69,
      HudEditor.TEXT_70,
      HudEditor.TEXT_71,
      HudEditor.TEXT_72
   };
   private static final String OTPUSTITE_LMB_DLYA = "Отпустите ЛКМ для подтверждения позиции.";
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private HudElementBase hudElementBase = null;
   private HudElementBase hudElementBase2 = null;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9 = Float.NaN;
   private float value10 = Float.NaN;
   private long time;
   private final Watermark watermark;
   private final TargetHud targetHud;
   private final PotionStatusHud potionStatusHud;
   private final PvPAssist pvPAssist;
   private final LootTrackerComponent lootTrackerComponent;
   private final KillCardsHud killCardsHud;
   private final ScoreboardHud scoreboardHud;
   private final NotificationsHud notificationsHud;
   private final ItemIndicatorHud itemIndicatorHud;
   private final CheckboxSetting checkboxSetting;
   private final CategoryAnimation animation;
   private boolean enabled;
   private final EventListener<ChatClickEvent> eventListener;
   private final EventListener<ChatScreenCloseEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private final EventListener<Render2DEvent> eventListener4;
   private final EventListener<NameTagRenderEvent> eventListener5;
   private static final float TEXT_3 = 12.0F;
   private static final float TEXT_4 = -180.0F;
   private static final float TEXT_5 = 180.0F;
   private static final float TEXT_6 = 7.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = -180.0F;
   private static final float TEXT_9 = 180.0F;
   private static final float TEXT_10 = 7.0F;
   private static final float TEXT_11 = -180.0F;
   private static final float TEXT_12 = 180.0F;
   private static final float TEXT_13 = 7.0F;
   private static final float TEXT_14 = 0.01F;
   private static final String ZAZHMI_CTRL_SHIFT = "Зажми Ctrl + Shift чтобы показалась сетка";
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 17.0F;
   private static final double TEXT_17 = 170.0;
   private static final double TEXT_18 = 210.0;
   private static final double TEXT_19 = 230.0;
   private static final double TEXT_20 = 22.0;
   private static final double TEXT_21 = 210.0;
   private static final float TEXT_22 = 1.5F;
   private static final float TEXT_23 = 8.0F;
   private static final float TEXT_24 = 5.0F;
   private static final float TEXT_25 = 1.5F;
   private static final float TEXT_26 = 8.0F;
   private static final float TEXT_27 = 5.0F;
   private static final float TEXT_28 = 1.5F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 5.0F;
   private static final float TEXT_31 = 1.5F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_33 = 5.0F;
   private static final float TEXT_34 = 8.0F;
   private static final float TEXT_35 = 1.25F;
   private static final float TEXT_36 = 8.0F;
   private static final String OTPUSTITE_LMB_DLYA2 = "Отпустите ЛКМ для подтверждения позиции.";
   private static final float TEXT_37 = 9.0F;
   private static final float TEXT_38 = 6.0F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 6.0F;
   private static final float TEXT_41 = 6.0F;
   private static final float TEXT_42 = 6.0F;
   private static final float TEXT_43 = 8.0F;
   private static final float TEXT_44 = 6.0F;
   private static final float TEXT_45 = 8.0F;
   private static final String OTPUSTITE_LMB_DLYA3 = "Отпустите ЛКМ для подтверждения позиции.";
   private static final float TEXT_46 = 0.5F;
   private static final float TEXT_47 = 0.75F;
   private static final float TEXT_48 = 0.65F;
   private static final float TEXT_49 = 0.5F;
   private static final float TEXT_50 = 0.5F;
   private static final float TEXT_51 = 10.0F;
   private static final float TEXT_52 = -22.0F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 40.0F;
   private static final float TEXT_55 = 0.5F;
   private static final float value11 = Float.MAX_VALUE;
   private static final float TEXT_56 = 26.0F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 0.1F;
   private static final float value12 = 1.0E9F;
   private static final float TEXT_59 = 0.016F;
   private static final float TEXT_60 = 520.0F;
   private static final float TEXT_61 = 30.0F;
   private static final float TEXT_62 = 520.0F;
   private static final float TEXT_63 = 30.0F;
   private static final float TEXT_64 = 0.05F;
   private static final float TEXT_65 = 0.05F;
   private static final float TEXT_66 = 0.5F;
   private static final float TEXT_67 = 0.5F;
   private static final float TEXT_68 = 0.16666667F;
   private static final float TEXT_69 = 0.33333334F;
   private static final float TEXT_70 = 0.5F;
   private static final float TEXT_71 = 0.6666667F;
   private static final float TEXT_72 = 0.8333333F;

   @Generated
   public LootTrackerComponent getLootTrackerComponent() {
      return this.lootTrackerComponent;
   }

   private void restoreElement() {
      if (this.hudElementBase2 != null) {
         if (this.hudElementBase2 instanceof NotificationsHud) {
            this.value5 = this.hudElementBase2.getValue();
            this.hudElementBase2.setValue2(this.value6);
            this.value7 = this.value8 = 0.0F;
            if (this.hudElementBase == null) {
               this.clearSelection();
            }
         } else {
            long var1 = System.nanoTime();
            float var3 = this.time == 0L ? 0.0F : Math.min(TEXT_58, (float)(var1 - this.time) / value12);
            this.time = var1;
            if (!(var3 <= 0.0F)) {
               while (var3 > 0.0F) {
                  float var4 = Math.min(TEXT_59, var3);
                  float var5 = this.value5 - this.hudElementBase2.getValue();
                  float var6 = this.value6 - this.hudElementBase2.getValue2();
                  this.value7 = this.value7 + (var5 * TEXT_60 - this.value7 * TEXT_61) * var4;
                  this.value8 = this.value8 + (var6 * TEXT_62 - this.value8 * TEXT_63) * var4;
                  this.hudElementBase2.setValue(this.hudElementBase2.getValue() + this.value7 * var4);
                  this.hudElementBase2.setValue2(this.hudElementBase2.getValue2() + this.value8 * var4);
                  var3 -= var4;
               }

               if (this.hudElementBase == null
                  && Math.abs(this.value5 - this.hudElementBase2.getValue()) < TEXT_64
                  && Math.abs(this.value6 - this.hudElementBase2.getValue2()) < TEXT_65
                  && Math.abs(this.value7) < TEXT_66
                  && Math.abs(this.value8) < TEXT_67) {
                  this.hudElementBase2.setValue(this.value5);
                  this.hudElementBase2.setValue2(this.value6);
                  this.clearSelection();
               }
            }
         }
      }
   }

   private void render() {
      if (this.isElementEnabled() && this.hudElementBase != null) {
         Minecraft var1 = Minecraft.getInstance();
         float var2 = var1.getWindow().getScreenWidth();
         float var3 = var1.getWindow().getScreenHeight();
         float var4 = this.hudElementBase.getScaledWidth();
         float var5 = this.hudElementBase.getScaledValue();
         float var6 = this.value3;
         float var7 = this.value4;
         float var8 = this.value5;
         float var9 = this.value6;
         int var10 = ColorHelper.packArgb(255, 255, 255, TEXT_18);
         int var11 = ColorHelper.packArgb(255, 255, 255, TEXT_19);
         int var12 = ColorHelper.packArgb(255, 255, 255, TEXT_20);
         int var13 = ColorHelper.packArgb(12, 14, 18, TEXT_21);
         RenderContext.setMatrix(new Matrix4f());
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            this.drawLine(var6, var7, var8, var9, TEXT_22, TEXT_23, TEXT_24, var10);
            this.drawLine(var6 + var4, var7, var8 + var4, var9, TEXT_25, TEXT_26, TEXT_27, var10);
            this.drawLine(var6, var7 + var5, var8, var9 + var5, TEXT_28, TEXT_29, TEXT_30, var10);
            this.drawLine(var6 + var4, var7 + var5, var8 + var4, var9 + var5, TEXT_31, TEXT_32, TEXT_33, var10);
            Render2D.drawRoundedRect4(var8, var9, var4, var5, TEXT_34, var12);
            Render2D.drawRoundedRect2(var8, var9, var4, var5, TEXT_35, TEXT_36, var11);
            byte var14 = 11;
            float var15 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), OTPUSTITE_LMB_DLYA2, var14);
            float var16 = TEXT_37;
            float var17 = TEXT_38;
            float var18 = var15 + var16 * 2.0F;
            float var19 = var14 + var17 * 2.0F;
            float var20 = Math.clamp(var8 + (var4 - var18) * TEXT_39, TEXT_40, Math.max(TEXT_41, var2 - var18 - TEXT_42));
            float var21 = var9 + var5 + TEXT_43;
            if (var21 + var19 > var3 - TEXT_44) {
               var21 = var9 - var19 - TEXT_45;
            }

            Render2D.drawText(Fonts.getMediumFontPacket(), OTPUSTITE_LMB_DLYA3, var20 + var16, var21 + var17, var14, -1);
         } finally {
            Render2D.drawTextPackets();
         }
      }
   }

   @Generated
   public ScoreboardHud getScoreboardHud() {
      return this.scoreboardHud;
   }

   public boolean handleClick(float var1, float var2, int var3) {
      if (!this.enabled) {
         return false;
      }

      for (HudElementBase var5 : this.reversed()) {
         if (var5 instanceof HudElement var6 && var6.mouseClicked(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   private void drawLine(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      float var9 = var3 - var1;
      float var10 = var4 - var2;
      float var11 = (float)Math.hypot(var9, var10);
      if (!(var11 < TEXT_46)) {
         float var12 = var9 / var11;
         float var13 = var10 / var11;
         float var14 = Math.max(TEXT_47, var5 * TEXT_48);
         float var15 = 0.0F;

         while (var15 < var11) {
            float var16 = Math.min(var15 + var6, var11);

            for (float var17 = var15; var17 < var16; var17 += var14) {
               float var18 = var1 + var12 * var17;
               float var19 = var2 + var13 * var17;
               Render2D.drawRoundedRect4(var18 - var5 * TEXT_49, var19 - var5 * TEXT_50, var5, var5, 0.0F, var8);
            }

            var15 += var6 + var7;
         }
      }
   }

   private boolean isShiftPressed(Minecraft var1) {
      long var2 = var1.getWindow().handle();
      boolean var4 = GLFW.glfwGetKey(var2, 340) == 1 || GLFW.glfwGetKey(var2, 344) == 1;
      boolean var5 = GLFW.glfwGetKey(var2, 341) == 1 || GLFW.glfwGetKey(var2, 345) == 1;
      return var4 && var5;
   }

   public void onNameTagRender(NameTagRenderEvent var1) {
      if (!var1.getEnabled()) {
         if (this.handleClick(var1.getValue(), var1.getValue2(), var1.getCount())) {
            var1.setEnabled(true);
         } else {
            this.handleClick3(var1.getValue(), var1.getValue2(), var1.getCount());
         }
      }
   }

   private boolean isElementEnabled() {
      return !(this.hudElementBase instanceof NotificationsHud) && this.checkboxSetting != null && this.checkboxSetting.getValue();
   }

   public boolean handleClick3(float var1, float var2, int var3) {
      if (this.enabled && var3 == 0) {
         for (HudElementBase var5 : this.reversed()) {
            if (var5.isVisible() && WorldToScreen.isPointInRect(var1, var2, var5.getValue(), var5.getLayoutY(), var5.getScaledWidth(), var5.getScaledValue())) {
               this.restorePosition(var5);
               this.value = var5.getValue() - var1;
               this.value2 = var5.getValue2() - var2;
               this.value3 = var5.getValue();
               this.value4 = var5 instanceof MusicPlayerHud ? TEXT_51 : var5.getValue2();
               this.hudElementBase = var5;
               this.hudElementBase2 = var5;
               if (var5 instanceof ScoreboardHud var6) {
                  var6.setEnabled();
               }

               this.value5 = var5.getValue();
               this.value6 = this.value4;
               this.value7 = 0.0F;
               this.value8 = !this.isElementEnabled() && !(var5 instanceof MusicPlayerHud) ? TEXT_52 : 0.0F;
               this.time = System.nanoTime();
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private float snap(float var1, float var2, float var3, float var4, boolean var5) {
      float var6 = var1 + var2 * TEXT_53;
      float var7 = var5 ? this.value9 : this.value10;
      if (!Float.isNaN(var7)) {
         if (Math.abs(var6 - var7) <= TEXT_54) {
            return Math.clamp(var7 - var2 * TEXT_55, 0.0F, var4);
         }

         if (var5) {
            this.value9 = Float.NaN;
         } else {
            this.value10 = Float.NaN;
         }
      }

      float var8 = Float.NaN;
      float var9 = value11;

      for (float var13 : values) {
         float var14 = var3 * var13;
         float var15 = Math.abs(var6 - var14);
         if (var15 < var9) {
            var9 = var15;
            var8 = var14;
         }
      }

      if (!Float.isNaN(var8) && var9 <= TEXT_56) {
         if (var5) {
            this.value9 = var8;
         } else {
            this.value10 = var8;
         }

         return Math.clamp(var8 - var2 * TEXT_57, 0.0F, var4);
      } else {
         return Math.clamp(var1, 0.0F, var4);
      }
   }

   public void closeEditor(ChatScreenCloseEvent var1) {
      for (HudElementBase var3 : this) {
         if (var3 instanceof HudElement var4) {
            var4.render();
         }
      }

      this.restorePosition(null);
      this.hudElementBase = null;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value9 = Float.NaN;
      this.value10 = Float.NaN;
   }

   @Generated
   public KillCardsHud getKillCardsHud() {
      return this.killCardsHud;
   }

   public void enable() {
      if (!this.enabled) {
         this.enabled = true;
         this.forEach(var0 -> DimasikClient.getDimasikClient().getEventBus().registerListener(var0));
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.targetHud.getTargethud());
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.potionStatusHud.getPotions());
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.pvPAssist.getPvpassist());
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.lootTrackerComponent.getLoottracker());
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.itemIndicatorHud.getItemindicator());
         DimasikClient.getDimasikClient().getEventBus().registerListener(this.notificationsHud.getNotifications());
      }
   }

   public void updateEditorState() {
      for (HudElementBase var2 : this) {
         if (var2 instanceof HudElement var3) {
            var3.render20();
         }
      }

      if (!this.isElementEnabled() || !this.stopDragging()) {
         this.hudElementBase = null;
         this.value = 0.0F;
         this.value2 = 0.0F;
         this.value9 = Float.NaN;
         this.value10 = Float.NaN;
      }
   }

   private void clearSelection() {
      this.hudElementBase2 = null;
      this.value7 = this.value8 = 0.0F;
      this.time = 0L;
   }

   private void render8() {
      if (ConfigLoadingState.isLoading()) {
         this.animation.snapTo(0.0F);
      } else {
         Minecraft var1 = Minecraft.getInstance();
         boolean var2 = var1.gui.screen() instanceof ChatScreen;
         float var3 = var1.getWindow().getScreenWidth();
         float var4 = var1.getWindow().getScreenHeight();
         this.animation.setTargetValue(var2 && this.isShiftPressed(var1) ? 1.0F : 0.0F);
         if (this.animation.getValue() > TEXT_14) {
            GravityGridRenderer.renderer.render(var3, var4, this.animation.getValue());
         }

         if (var2) {
            String var5 = ZAZHMI_CTRL_SHIFT;
            float var6 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 11);
            float var7 = (var3 - var6) * TEXT_15;
            RenderContext.setMatrix(new Matrix4f());
            RenderContext.drawText(Fonts.getMediumFontPacket(), var5, var7, TEXT_16, 11, ColorHelper.packArgb(255, 255, 255, TEXT_17));
         }

         this.render();
      }
   }

   public void disableElements() {
      if (this.enabled) {
         this.enabled = false;
         this.targetHud.getTargethud().resetToggles();
         this.potionStatusHud.getPotions().resetToggles();
         this.pvPAssist.getPvpassist().resetToggles();
         this.lootTrackerComponent.getLoottracker().resetToggles();
         this.itemIndicatorHud.getItemindicator().resetToggles();
         this.notificationsHud.render();
         this.notificationsHud.setValue3(0.0F);
         this.notificationsHud.setValue4(0.0F);
         this.forEach(var0 -> DimasikClient.getDimasikClient().getEventBus().unregister(var0));
         DimasikClient.getDimasikClient().getEventBus().unregister(this.targetHud.getTargethud());
         DimasikClient.getDimasikClient().getEventBus().unregister(this.potionStatusHud.getPotions());
         DimasikClient.getDimasikClient().getEventBus().unregister(this.pvPAssist.getPvpassist());
         DimasikClient.getDimasikClient().getEventBus().unregister(this.lootTrackerComponent.getLoottracker());
         DimasikClient.getDimasikClient().getEventBus().unregister(this.itemIndicatorHud.getItemindicator());
         DimasikClient.getDimasikClient().getEventBus().unregister(this.notificationsHud.getNotifications());
      }
   }

   private boolean stopDragging() {
      if (this.hudElementBase == null) {
         return false;
      }

      this.hudElementBase.setValue(this.value5);
      this.hudElementBase.setValue2(this.value6);
      this.hudElementBase = null;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value9 = Float.NaN;
      this.value10 = Float.NaN;
      this.clearSelection();
      return true;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public void openEditor(ChatClickEvent var1) {
      this.updateEditorState();
   }

   public void render(Render2DEvent var1) {
      if (this.hudElementBase != null) {
         Minecraft var2 = Minecraft.getInstance();
         float var3 = var2.getWindow().getScreenWidth();
         float var4 = var2.getWindow().getScreenHeight();
         float var5 = Math.max(0.0F, var3 - this.hudElementBase.getScaledWidth());
         float var6 = Math.clamp(var1.getValue() + this.value, 0.0F, var5);
         boolean var7 = this.isShiftPressed(var2);
         if (var7) {
            var6 = this.snap(var6, this.hudElementBase.getScaledWidth(), var3, var5, true);
         } else {
            this.value9 = Float.NaN;
         }

         if (this.hudElementBase instanceof NotificationsHud) {
            var6 = this.hudElementBase.getValue();
            this.value3 = var6;
            this.value5 = var6;
            this.value7 = 0.0F;
            this.value9 = Float.NaN;
         }

         if (this.hudElementBase instanceof MusicPlayerHud) {
            this.value7 = this.value7 + Math.max(TEXT_4, Math.min(TEXT_5, (var6 - this.value5) * TEXT_6));
            this.value8 = 0.0F;
            this.value5 = var6;
            this.value6 = TEXT_7;
            this.value10 = Float.NaN;
         } else {
            float var8 = Math.max(0.0F, var4 - this.hudElementBase.getScaledValue());
            float var9 = Math.clamp(var1.getValue2() + this.value2, 0.0F, var8);
            if (var7) {
               var9 = this.snap(var9, this.hudElementBase.getScaledValue(), var4, var8, false);
            } else {
               this.value10 = Float.NaN;
            }

            this.value7 = this.value7 + Math.max(TEXT_8, Math.min(TEXT_9, (var6 - this.value5) * TEXT_10));
            this.value8 = this.value8 + Math.max(TEXT_11, Math.min(TEXT_12, (var9 - this.value6) * TEXT_13));
            this.value5 = var6;
            this.value6 = var9;
         }

         if (this.isElementEnabled()) {
            this.hudElementBase.setValue(this.value3);
            this.hudElementBase.setValue2(this.value4);
            this.value7 = 0.0F;
            this.value8 = 0.0F;
            this.time = System.nanoTime();
         }
      }

      if (!this.isElementEnabled() || this.hudElementBase == null) {
         this.restoreElement();
      }
   }

   public HudEditor(
      MultiChoiceSetting var1,
      MultiChoiceSetting var2,
      CheckboxSetting var3,
      CheckboxSetting var4,
      SliderSetting var5,
      MultiChoiceSetting var6,
      CheckboxSetting var7,
      SliderSetting var8,
      SliderSetting var9,
      SliderSetting var10,
      CheckboxSetting var11,
      CheckboxSetting var12,
      ItemListSetting var13
   ) {
      this.animation = new CategoryAnimation(0.0F, TEXT_3);
      this.eventListener = this::openEditor;
      this.eventListener2 = this::closeEditor;
      this.eventListener3 = this::render;
      this.eventListener4 = new EventListener<Render2DEvent>() {
         public void onAimTarget(Render2DEvent var1) {
            HudEditor.this.render8();
         }

         @Override
         public int getDefaultPitch() {
            return -150;
         }
      };
      this.eventListener5 = this::onNameTagRender;
      this.add(new HudFrameElement());
      this.add(new KeybindsHud());
      this.watermark = new Watermark();
      this.add(this.watermark);
      this.targetHud = new TargetHud(var1, var3, var4, var5, var6, var7);
      this.add(this.targetHud);
      this.potionStatusHud = new PotionStatusHud(var2);
      this.add(this.potionStatusHud);
      this.add(new CooldownsHud());
      this.add(new StaffTracker());
      this.add(new CoordinatesHud());
      this.add(new SpeedHud());
      this.add(new ProfilerHud());
      this.add(new TimerHud());
      this.itemIndicatorHud = new ItemIndicatorHud(var10);
      this.add(this.itemIndicatorHud);
      this.add(new InventoryHud());
      this.pvPAssist = new PvPAssist(var8);
      this.add(this.pvPAssist);
      this.lootTrackerComponent = new LootTrackerComponent(var9);
      this.add(this.lootTrackerComponent);
      this.killCardsHud = new KillCardsHud();
      this.add(this.killCardsHud);
      this.add(new MusicPlayerHud());
      this.add(new GpsHud());
      this.scoreboardHud = new ScoreboardHud();
      this.add(this.scoreboardHud);
      this.notificationsHud = new NotificationsHud(var13);
      this.add(this.notificationsHud);
      this.add(new SimpleHudElement());
      this.checkboxSetting = var12;
      DimasikClient.getDimasikClient().getEventBus().registerListener(this);
   }

   private void restorePosition(HudElementBase var1) {
      if (this.hudElementBase2 != null && this.hudElementBase2 != var1) {
         this.hudElementBase2.setValue(this.value5);
         this.hudElementBase2.setValue2(this.value6);
         this.clearSelection();
      }
   }

   @Generated
   public NotificationsHud getNotificationsHud() {
      return this.notificationsHud;
   }
}
