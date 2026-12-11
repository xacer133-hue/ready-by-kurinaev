package dev.dimasik.client.module.render;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.ViewModelEvent;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.EmbeddedPackState;
import dev.dimasik.client.system.ViewModelTargets;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class ViewModel extends Module {
   private static final float TEXT_26 = 0.65F;
   public static volatile boolean enabled5;
   public static RenderTarget renderTarget;
   private static volatile ViewModel.ViewModelPart viewModelPart = ViewModel.ViewModelPart.ITEM;
   private final BooleanSetting nastroitPolozhenie;
   private final SliderSetting osnovnayaRukaX;
   private final SliderSetting osnovnayaRukaY;
   private final SliderSetting osnovnayaRukaZ;
   private final SliderSetting osnovnayaRukaMasshtab;
   private final SliderSetting levayaRukaX;
   private final SliderSetting levayaRukaY;
   private final SliderSetting levayaRukaZ;
   private final SliderSetting levayaRukaMasshtab;
   private final SliderSetting osnovnayaRukaOtdelno;
   private final SliderSetting osnovnayaRukaOtdelno2;
   private final SliderSetting itemOsnovnoyRuki;
   private final SliderSetting itemOsnovnoyRuki2;
   private final SliderSetting levayaRukaOtdelno;
   private final SliderSetting levayaRukaOtdelno2;
   private final SliderSetting itemLevoyRuki;
   private final SliderSetting itemLevoyRuki2;
   private final EventListener<ViewModelEvent> eventListener;
   private boolean enabled22;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private float value13;
   private volatile boolean enabled3;
   private volatile boolean enabled4;
   private static final String VIEWMODEL = "ViewModel";
   private static final String POLOZHENIE_PREDMETOV_RUKAKH = "Положение предметов в руках";
   private static final String NASTROIT_POLOZHENIE = "Настроить положение";
   private static final String OSNOVNAYA_RUKA_X = "Основная рука X";
   private static final float TEXT_27 = -2.5F;
   private static final float TEXT_28 = 2.5F;
   private static final float TEXT_29 = 0.05F;
   private static final String OSNOVNAYA_RUKA_Y = "Основная рука Y";
   private static final float TEXT_30 = -2.5F;
   private static final float TEXT_31 = 2.5F;
   private static final float TEXT_32 = 0.05F;
   private static final String OSNOVNAYA_RUKA_Z = "Основная рука Z";
   private static final float TEXT_33 = -2.5F;
   private static final float TEXT_34 = 2.5F;
   private static final float TEXT_35 = 0.05F;
   private static final String OSNOVNAYA_RUKA_MASSHTAB = "Основная рука масштаб";
   private static final float TEXT_36 = 0.35F;
   private static final float TEXT_37 = 0.05F;
   private static final String LEVAYA_RUKA_X = "Левая рука X";
   private static final float TEXT_38 = -2.5F;
   private static final float TEXT_39 = 2.5F;
   private static final float TEXT_40 = 0.05F;
   private static final String LEVAYA_RUKA_Y = "Левая рука Y";
   private static final float TEXT_41 = -2.5F;
   private static final float TEXT_42 = 2.5F;
   private static final float TEXT_43 = 0.05F;
   private static final String LEVAYA_RUKA_Z = "Левая рука Z";
   private static final float TEXT_44 = -2.5F;
   private static final float TEXT_45 = 2.5F;
   private static final float TEXT_46 = 0.05F;
   private static final String LEVAYA_RUKA_MASSHTAB = "Левая рука масштаб";
   private static final float TEXT_47 = 0.35F;
   private static final float TEXT_48 = 0.05F;
   private static final String OSNOVNAYA_RUKA_OTDELNO = "Основная рука отдельно X";
   private static final float TEXT_49 = -2.5F;
   private static final float TEXT_50 = 2.5F;
   private static final String OSNOVNAYA_RUKA_OTDELNO2 = "Основная рука отдельно Y";
   private static final float TEXT_51 = -2.5F;
   private static final float TEXT_52 = 2.5F;
   private static final String ITEM_OSNOVNOY_RUKI = "Предмет основной руки X";
   private static final float TEXT_53 = -2.5F;
   private static final float TEXT_54 = 2.5F;
   private static final String ITEM_OSNOVNOY_RUKI2 = "Предмет основной руки Y";
   private static final float TEXT_55 = -2.5F;
   private static final float TEXT_56 = 2.5F;
   private static final String LEVAYA_RUKA_OTDELNO = "Левая рука отдельно X";
   private static final float TEXT_57 = -2.5F;
   private static final float TEXT_58 = 2.5F;
   private static final String LEVAYA_RUKA_OTDELNO2 = "Левая рука отдельно Y";
   private static final float TEXT_59 = -2.5F;
   private static final float TEXT_60 = 2.5F;
   private static final String ITEM_LEVOY_RUKI = "Предмет левой руки X";
   private static final float TEXT_61 = -2.5F;
   private static final float TEXT_62 = 2.5F;
   private static final String ITEM_LEVOY_RUKI2 = "Предмет левой руки Y";
   private static final float TEXT_63 = -2.5F;
   private static final float TEXT_64 = 2.5F;
   private static final double TEXT_65 = 2.0;
   private static final double TEXT_66 = 0.5;
   private static final float TEXT_67 = 0.72F;
   private static final float TEXT_68 = 0.28F;
   private static final float TEXT_69 = 0.74F;

   private Vector2f getOffset(InteractionHand var1) {
      boolean var2 = var1 == InteractionHand.MAIN_HAND;
      SliderSetting var3 = var2 ? this.osnovnayaRukaX : this.levayaRukaX;
      SliderSetting var4 = var2 ? this.osnovnayaRukaY : this.levayaRukaY;
      float var5 = Math.max(1, mc.getWindow().getScreenWidth());
      float var6 = Math.max(1, mc.getWindow().getScreenHeight());
      float var7 = ((Integer)mc.options.fov().get()).intValue();
      float var8 = (float)(var6 / (TEXT_65 * Math.tan(Math.toRadians(var7) * TEXT_66)));
      float var9 = (var2 ? TEXT_67 : TEXT_68) + var3.getValue() * var8 / var5;
      float var10 = TEXT_69 - var4.getValue() * var8 / var6;
      return new Vector2f(var9, 1.0F - var10);
   }

   public static boolean isItemPart() {
      return enabled5 && viewModelPart == ViewModel.ViewModelPart.ITEM;
   }

   public void applyHandTransform(InteractionHand var1, ItemStack var2, PoseStack var3) {
      if (var1 != InteractionHand.MAIN_HAND || !(var2.getItem() instanceof CrossbowItem)) {
         if (var1 == InteractionHand.MAIN_HAND) {
            var3.translate(this.osnovnayaRukaX.getValue(), this.osnovnayaRukaY.getValue(), this.osnovnayaRukaZ.getValue());
         } else {
            var3.translate(this.levayaRukaX.getValue(), this.levayaRukaY.getValue(), this.levayaRukaZ.getValue());
         }
      }
   }

   public void apply(InteractionHand var1, boolean var2, PoseStack var3) {
      boolean var4 = var1 == InteractionHand.MAIN_HAND;
      float var5 = (var2 ? (var4 ? this.itemOsnovnoyRuki : this.itemLevoyRuki) : (var4 ? this.osnovnayaRukaOtdelno : this.levayaRukaOtdelno)).getValue();
      float var6 = (var2 ? (var4 ? this.itemOsnovnoyRuki2 : this.itemLevoyRuki2) : (var4 ? this.osnovnayaRukaOtdelno2 : this.levayaRukaOtdelno2)).getValue();
      var3.translate(var5, var6, 0.0F);
   }

   public void applyItemOffset(InteractionHand var1, boolean var2, PoseStack var3) {
      boolean var4 = var1 == InteractionHand.MAIN_HAND;
      float var5 = (var2 ? (var4 ? this.itemOsnovnoyRuki : this.itemLevoyRuki) : (var4 ? this.osnovnayaRukaOtdelno : this.levayaRukaOtdelno)).getValue();
      float var6 = (var2 ? (var4 ? this.itemOsnovnoyRuki2 : this.itemLevoyRuki2) : (var4 ? this.osnovnayaRukaOtdelno2 : this.levayaRukaOtdelno2)).getValue();
      Vector3f var7 = mc.gameRenderer.mainCamera().rotation().transform(new Vector3f(var5, var6, 0.0F));
      Matrix4f var8 = var3.last().pose();
      var8.m30(var8.m30() + var7.x);
      var8.m31(var8.m31() + var7.y);
      var8.m32(var8.m32() + var7.z);
   }

   public ViewModel() {
      super(VIEWMODEL, POLOZHENIE_PREDMETOV_RUKAKH, Category.RENDER);
      this.nastroitPolozhenie = new BooleanSetting(NASTROIT_POLOZHENIE).setRunnable(this::openEditor).disable();
      this.osnovnayaRukaX = new SliderSetting(OSNOVNAYA_RUKA_X, 0.0F, TEXT_27, TEXT_28).setValue4(TEXT_29);
      this.osnovnayaRukaY = new SliderSetting(OSNOVNAYA_RUKA_Y, 0.0F, TEXT_30, TEXT_31).setValue4(TEXT_32);
      this.osnovnayaRukaZ = new SliderSetting(OSNOVNAYA_RUKA_Z, 0.0F, TEXT_33, TEXT_34).setValue4(TEXT_35);
      this.osnovnayaRukaMasshtab = new SliderSetting(OSNOVNAYA_RUKA_MASSHTAB, 1.0F, TEXT_36, 2.0F).setValue4(TEXT_37);
      this.levayaRukaX = new SliderSetting(LEVAYA_RUKA_X, 0.0F, TEXT_38, TEXT_39).setValue4(TEXT_40);
      this.levayaRukaY = new SliderSetting(LEVAYA_RUKA_Y, 0.0F, TEXT_41, TEXT_42).setValue4(TEXT_43);
      this.levayaRukaZ = new SliderSetting(LEVAYA_RUKA_Z, 0.0F, TEXT_44, TEXT_45).setValue4(TEXT_46);
      this.levayaRukaMasshtab = new SliderSetting(LEVAYA_RUKA_MASSHTAB, 1.0F, TEXT_47, 2.0F).setValue4(TEXT_48);
      this.osnovnayaRukaOtdelno = new SliderSetting(OSNOVNAYA_RUKA_OTDELNO, 0.0F, TEXT_49, TEXT_50).visibleWhen(() -> false);
      this.osnovnayaRukaOtdelno2 = new SliderSetting(OSNOVNAYA_RUKA_OTDELNO2, 0.0F, TEXT_51, TEXT_52).visibleWhen(() -> false);
      this.itemOsnovnoyRuki = new SliderSetting(ITEM_OSNOVNOY_RUKI, 0.0F, TEXT_53, TEXT_54).visibleWhen(() -> false);
      this.itemOsnovnoyRuki2 = new SliderSetting(ITEM_OSNOVNOY_RUKI2, 0.0F, TEXT_55, TEXT_56).visibleWhen(() -> false);
      this.levayaRukaOtdelno = new SliderSetting(LEVAYA_RUKA_OTDELNO, 0.0F, TEXT_57, TEXT_58).visibleWhen(() -> false);
      this.levayaRukaOtdelno2 = new SliderSetting(LEVAYA_RUKA_OTDELNO2, 0.0F, TEXT_59, TEXT_60).visibleWhen(() -> false);
      this.itemLevoyRuki = new SliderSetting(ITEM_LEVOY_RUKI, 0.0F, TEXT_61, TEXT_62).visibleWhen(() -> false);
      this.itemLevoyRuki2 = new SliderSetting(ITEM_LEVOY_RUKI2, 0.0F, TEXT_63, TEXT_64).visibleWhen(() -> false);
      this.eventListener = this::applyTransform;
      this.addSettings(
         this.nastroitPolozhenie,
         this.osnovnayaRukaX,
         this.osnovnayaRukaY,
         this.osnovnayaRukaZ,
         this.osnovnayaRukaMasshtab,
         this.levayaRukaX,
         this.levayaRukaY,
         this.levayaRukaZ,
         this.levayaRukaMasshtab,
         this.osnovnayaRukaOtdelno,
         this.osnovnayaRukaOtdelno2,
         this.itemOsnovnoyRuki,
         this.itemOsnovnoyRuki2,
         this.levayaRukaOtdelno,
         this.levayaRukaOtdelno2,
         this.itemLevoyRuki,
         this.itemLevoyRuki2
      );
   }

   public boolean shouldRender() {
      if (mc.gui.screen() instanceof ViewModel.ViewModelEditorScreen && !this.enabled22 && mc.gameRenderer.mainRenderTarget() != null) {
         RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
         ViewModelTargets.viewModelTargets.ensureTargets(Math.max(1, var1.width), Math.max(1, var1.height));
         viewModelPart = viewModelPart == ViewModel.ViewModelPart.HAND ? ViewModel.ViewModelPart.ITEM : ViewModel.ViewModelPart.HAND;
         renderTarget = viewModelPart == ViewModel.ViewModelPart.HAND ? ViewModelTargets.viewModelTargets.clearAndGet() : ViewModelTargets.viewModelTargets.clearTarget();
         enabled5 = renderTarget != null;
         this.enabled22 = enabled5;
         return enabled5;
      } else {
         return false;
      }
   }

   private void openEditor() {
      if (mc.player != null && mc.level != null) {
         if (!this.isEnabled()) {
            this.enable();
         }

         mc.gui.setScreen(new ViewModel.ViewModelEditorScreen(this));
      }
   }

   private void applyPosition(InteractionHand var1, ItemStack var2, PoseStack var3) {
      if (var1 != InteractionHand.MAIN_HAND || !(var2.getItem() instanceof CrossbowItem)) {
         boolean var4 = var1 == InteractionHand.MAIN_HAND;
         float var5 = (var4 ? this.osnovnayaRukaX : this.levayaRukaX).getValue();
         float var6 = (var4 ? this.osnovnayaRukaY : this.levayaRukaY).getValue();
         float var7 = (var4 ? this.osnovnayaRukaZ : this.levayaRukaZ).getValue();
         var3.translate(var5, var6, var7);
      }
   }

   private void applyTransform(ViewModelEvent var1) {
      if (EmbeddedPackState.isSwingAnimationEnabled()) {
         this.applyHandTransform(var1.hand(), var1.stack(), var1.matrices());
      } else {
         this.applyPosition(var1.hand(), var1.stack(), var1.matrices());
      }
   }

   @Override
   public void onDisable() {
      enabled5 = false;
      renderTarget = null;
      this.enabled22 = false;
      this.enabled3 = false;
      this.enabled4 = false;
      ViewModelTargets.viewModelTargets.destroy();
   }

   public void disable6() {
      if (this.enabled22) {
         enabled5 = false;
         renderTarget = null;
         this.enabled22 = false;
         if (mc.gui.screen() instanceof ViewModel.ViewModelEditorScreen && mc.gameRenderer.mainRenderTarget() != null) {
            ViewModelTargets.viewModelTargets
               .renderTarget(Math.round(this.value12), Math.round(mc.gameRenderer.mainRenderTarget().height - this.value13 - 1.0F), var1 -> this.enabled3 = var1);
            ViewModelTargets.viewModelTargets
               .ensureTarget(Math.round(this.value12), Math.round(mc.gameRenderer.mainRenderTarget().height - this.value13 - 1.0F), var1 -> this.enabled4 = var1);
            ViewModelTargets.viewModelTargets
               .render(
                  mc.gameRenderer.mainRenderTarget(),
                  this.value8,
                  this.value9,
                  this.value10,
                  this.value11,
                  this.getOffset(InteractionHand.MAIN_HAND),
                  this.getOffset(InteractionHand.OFF_HAND),
                  ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
         }
      }
   }

   public void applyHandScale(InteractionHand var1, PoseStack var2) {
      float var3 = var1 == InteractionHand.MAIN_HAND ? this.osnovnayaRukaMasshtab.getValue() : this.levayaRukaMasshtab.getValue();
      var2.scale(var3, var3, var3);
   }

   public static boolean isHand() {
      return enabled5 && viewModelPart == ViewModel.ViewModelPart.HAND;
   }

   private static final class ViewModelEditorScreen extends ChatScreen {
      public final ViewModel viewModel;
      public final CategoryAnimation animation;
      public final CategoryAnimation animation2;
      public final CategoryAnimation animation3;
      public final CategoryAnimation animation4;
      public InteractionHand interactionHand;
      public ViewModelBone viewModelBone;
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public long time;
      public static final float TEXT_1 = 10.0F;
      public static final float TEXT_2 = 10.0F;
      public static final float TEXT_3 = 10.0F;
      public static final float TEXT_4 = 10.0F;
      public static final float TEXT_5 = 600.0F;
      public static final float TEXT_6 = 0.5F;
      public static final float TEXT_7 = 24.0F;
      public static final String REDAKTOR_VIEWMODEL = "Редактор ViewModel";
      public static final String TYANI_RUKU_ILI = "Тяни руку или предмет отдельно • Ctrl + наведение — выбрать и двигать вместе • колесо — масштаб";
      public static final float TEXT_8 = 0.5F;
      public static final float TEXT_9 = 11.0F;
      public static final double TEXT_10 = 255.0;
      public static final float TEXT_11 = 0.5F;
      public static final float TEXT_12 = 34.0F;
      public static final double TEXT_13 = 255.0;
      public static final double TEXT_14 = 2.0;
      public static final double TEXT_15 = 0.5;
      public static final float TEXT_16 = 0.65F;
      public static final float TEXT_17 = 0.1F;
      public static final float TEXT_18 = 0.1F;
      public static final float TEXT_19 = 310.0F;
      public static final float TEXT_20 = 370.0F;
      public static final float TEXT_21 = 0.5F;
      public static final float TEXT_22 = 0.5F;
      public static final float TEXT_23 = 0.016666668F;
      public static final float value7 = 1.0E9F;
      public static final float TEXT_24 = 0.05F;
      public static final float TEXT_25 = -15.0F;

      public InteractionHand ownerHand(float var1, float var2) {
         ViewModelTransform var3 = this.bounds(InteractionHand.MAIN_HAND);
         ViewModelTransform var4 = this.bounds(InteractionHand.OFF_HAND);
         return var3.distanceSquared(var1, var2) <= var4.distanceSquared(var1, var2) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
      }

      public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
         if (this.interactionHand == null) {
            return super.mouseDragged(var1, var2, var4);
         }

         Vector2f var6 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
         float var7 = var6.x - this.value;
         float var8 = var6.y - this.value2;
         SliderSetting var9 = this.xSetting(this.interactionHand, this.viewModelBone);
         SliderSetting var10 = this.ySetting(this.interactionHand, this.viewModelBone);
         float var11 = Math.max(1, this.minecraft.getWindow().getScreenHeight());
         float var12 = ((Integer)this.minecraft.options.fov().get()).intValue();
         float var13 = (float)(var11 / (TEXT_14 * Math.tan(Math.toRadians(var12) * TEXT_15)));
         float var14 = TEXT_16 / Math.max(1.0F, var13);
         var9.setValue2(this.value3 + var7 * var14);
         var10.setValue2(this.value4 - var8 * var14);
         return true;
      }

      public boolean isPauseScreen() {
         return false;
      }

      public ViewModelEditorScreen(ViewModel var1) {
         super("", false);
         this.animation = new CategoryAnimation(0.0F, TEXT_1, EasingCurves.doubleTransform6);
         this.animation2 = new CategoryAnimation(0.0F, TEXT_2, EasingCurves.doubleTransform6);
         this.animation3 = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6);
         this.animation4 = new CategoryAnimation(0.0F, TEXT_4, EasingCurves.doubleTransform6);
         this.viewModel = var1;
         this.value5 = var1.osnovnayaRukaMasshtab.getValue();
         this.value6 = var1.levayaRukaMasshtab.getValue();
      }

      public SliderSetting xSetting(InteractionHand var1, ViewModelBone var2) {
         if (var2 == ViewModelBone.GROUP) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.osnovnayaRukaX : this.viewModel.levayaRukaX;
         } else if (var2 == ViewModelBone.ITEM) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.itemOsnovnoyRuki : this.viewModel.itemLevoyRuki;
         } else {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.osnovnayaRukaOtdelno : this.viewModel.levayaRukaOtdelno;
         }
      }

      public void removed() {
         this.viewModel.value8 = 0.0F;
         this.viewModel.value9 = 0.0F;
         this.viewModel.value10 = 0.0F;
         this.viewModel.value11 = 0.0F;
         this.viewModel.enabled3 = false;
         this.viewModel.enabled4 = false;
         super.removed();
      }

      public boolean mouseReleased(MouseButtonEvent var1) {
         if (var1.button() == 0 && this.interactionHand != null) {
            this.interactionHand = null;
            this.viewModelBone = null;
            return true;
         } else {
            return super.mouseReleased(var1);
         }
      }

      public void updateScaleAnimation() {
         long var1 = System.nanoTime();
         float var3 = this.time == 0L ? TEXT_23 : Math.clamp((float)(var1 - this.time) / value7, 0.0F, TEXT_24);
         this.time = var1;
         float var4 = 1.0F - (float)Math.exp(TEXT_25 * var3);
         this.viewModel.osnovnayaRukaMasshtab.setValue2(this.viewModel.osnovnayaRukaMasshtab.getValue() + (this.value5 - this.viewModel.osnovnayaRukaMasshtab.getValue()) * var4);
         this.viewModel.levayaRukaMasshtab.setValue2(this.viewModel.levayaRukaMasshtab.getValue() + (this.value6 - this.viewModel.levayaRukaMasshtab.getValue()) * var4);
      }

      public void drawHelp() {
         float var1 = this.minecraft.getWindow().getScreenWidth();
         float var2 = TEXT_5;
         float var3 = (var1 - var2) * TEXT_6;
         float var4 = TEXT_7;
         String var5 = Translator.translate(REDAKTOR_VIEWMODEL);
         String var6 = Translator.translate(TYANI_RUKU_ILI);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var5,
            var3 + (var2 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 15)) * TEXT_8,
            var4 + TEXT_9,
            15,
            ColorHelper.packArgb(245, 247, 252, TEXT_10)
         );
         RenderContext.drawText(
            Fonts.getRegularFont(),
            var6,
            var3 + (var2 - RenderContext.measureTextWidth(Fonts.getRegularFont(), var6, 12)) * TEXT_11,
            var4 + TEXT_12,
            12,
            ColorHelper.packArgb(172, 181, 198, TEXT_13)
         );
      }

      public SliderSetting ySetting(InteractionHand var1, ViewModelBone var2) {
         if (var2 == ViewModelBone.GROUP) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.osnovnayaRukaY : this.viewModel.levayaRukaY;
         } else if (var2 == ViewModelBone.ITEM) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.itemOsnovnoyRuki2 : this.viewModel.itemLevoyRuki2;
         } else {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModel.osnovnayaRukaOtdelno2 : this.viewModel.levayaRukaOtdelno2;
         }
      }

      public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
         super.extractRenderState(var1, var2, var3, var4);
         RenderContext.setMatrix(new Matrix4f());
         RenderContext.disable();
         this.updateScaleAnimation();
         Vector2f var5 = WorldToScreen.toGuiCoords(var2, var3);
         this.viewModel.value12 = var5.x;
         this.viewModel.value13 = var5.y;
         ViewModelHandPart var6 = this.hoveredSelection(var5.x, var5.y);
         boolean var7 = var6 != null && var6.hand == InteractionHand.MAIN_HAND;
         boolean var8 = var6 != null && var6.hand == InteractionHand.OFF_HAND;
         boolean var9 = var6 != null && var6.part == ViewModelBone.GROUP;
         this.animation
            .setTargetValue(
               (!var7 || !var9 && var6.part != ViewModelBone.HAND)
                     && (
                        this.interactionHand != InteractionHand.MAIN_HAND
                           || this.viewModelBone != ViewModelBone.GROUP && this.viewModelBone != ViewModelBone.HAND
                     )
                  ? 0.0F
                  : 1.0F
            );
         this.animation2
            .setTargetValue(
               (!var7 || !var9 && var6.part != ViewModelBone.ITEM)
                     && (
                        this.interactionHand != InteractionHand.MAIN_HAND
                           || this.viewModelBone != ViewModelBone.GROUP && this.viewModelBone != ViewModelBone.ITEM
                     )
                  ? 0.0F
                  : 1.0F
            );
         this.animation3
            .setTargetValue(
               (!var8 || !var9 && var6.part != ViewModelBone.HAND)
                     && (
                        this.interactionHand != InteractionHand.OFF_HAND
                           || this.viewModelBone != ViewModelBone.GROUP && this.viewModelBone != ViewModelBone.HAND
                     )
                  ? 0.0F
                  : 1.0F
            );
         this.animation4
            .setTargetValue(
               (!var8 || !var9 && var6.part != ViewModelBone.ITEM)
                     && (
                        this.interactionHand != InteractionHand.OFF_HAND
                           || this.viewModelBone != ViewModelBone.GROUP && this.viewModelBone != ViewModelBone.ITEM
                     )
                  ? 0.0F
                  : 1.0F
            );
         this.viewModel.value8 = this.animation.getValue();
         this.viewModel.value9 = this.animation2.getValue();
         this.viewModel.value10 = this.animation3.getValue();
         this.viewModel.value11 = this.animation4.getValue();
         this.drawHelp();
      }

      public ViewModelHandPart hoveredSelection(float var1, float var2) {
         ViewModelBone var3 = this.viewModel.enabled4 ? ViewModelBone.ITEM : (this.viewModel.enabled3 ? ViewModelBone.HAND : null);
         if (var3 == null) {
            return null;
         }

         if (this.controlDown()) {
            var3 = ViewModelBone.GROUP;
         }

         return new ViewModelHandPart(this.ownerHand(var1, var2), var3);
      }

      public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
         if (var1.button() == 0) {
            Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
            ViewModelHandPart var4 = this.hoveredSelection(var3.x, var3.y);
            if (var4 != null) {
               this.interactionHand = var4.hand;
               this.viewModelBone = var4.part;
               this.value = var3.x;
               this.value2 = var3.y;
               this.value3 = this.xSetting(var4.hand, var4.part).getValue();
               this.value4 = this.ySetting(var4.hand, var4.part).getValue();
               return true;
            }
         }

         return super.mouseClicked(var1, var2);
      }

      public ViewModelTransform bounds(InteractionHand var1) {
         boolean var2 = var1 == InteractionHand.MAIN_HAND;
         SliderSetting var3 = var2 ? this.viewModel.osnovnayaRukaMasshtab : this.viewModel.levayaRukaMasshtab;
         float var4 = this.minecraft.getWindow().getScreenWidth();
         float var5 = this.minecraft.getWindow().getScreenHeight();
         float var6 = var3.getValue();
         Vector2f var7 = this.viewModel.getOffset(var1);
         float var8 = var7.x * var4;
         float var9 = (1.0F - var7.y) * var5;
         float var10 = TEXT_19 * var6;
         float var11 = TEXT_20 * var6;
         return new ViewModelTransform(var1, var8 - var10 * TEXT_21, var9 - var11 * TEXT_22, var10, var11);
      }

      public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
         Vector2f var9 = WorldToScreen.toGuiCoords(var1, var3);
         ViewModelHandPart var10 = this.hoveredSelection(var9.x, var9.y);
         if (var10 != null) {
            if (var10.hand == InteractionHand.MAIN_HAND) {
               this.value5 = Math.clamp(this.value5 + (float)var7 * TEXT_17, this.viewModel.osnovnayaRukaMasshtab.getOffsetX(), this.viewModel.osnovnayaRukaMasshtab.getSliderValue());
            } else {
               this.value6 = Math.clamp(this.value6 + (float)var7 * TEXT_18, this.viewModel.levayaRukaMasshtab.getOffsetX(), this.viewModel.levayaRukaMasshtab.getSliderValue());
            }

            return true;
         } else {
            return super.mouseScrolled(var1, var3, var5, var7);
         }
      }

      public boolean controlDown() {
         long var1 = this.minecraft.getWindow().handle();
         return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
      }
   }

   private enum ViewModelPart {
      HAND,
      ITEM;
   }
}
