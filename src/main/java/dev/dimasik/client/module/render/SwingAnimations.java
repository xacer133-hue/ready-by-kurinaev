package dev.dimasik.client.module.render;

import com.google.gson.Gson;
import com.mojang.math.Axis;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.SwingRenderEvent;
import dev.dimasik.client.system.SwingProgressEvent;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.SwingEvent;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public class SwingAnimations extends Module {
   public MultiChoiceSetting svingi;
   private SliderSetting angle;
   private SliderSetting sizePredmeta;
   private SliderSetting strengthNaklona;
   private CheckboxSetting menyatSpeedSvinga;
   private CheckboxSetting kubicheskoeUskorenie;
   private SliderSetting speed;
   public CheckboxSetting onlyAuroy;
   public CheckboxSetting onlyPriUdare;
   private final BooleanSetting open;
   private final SliderSetting sliderSetting;
   private final SliderSetting sliderSetting2;
   private final SliderSetting sliderSetting3;
   private final SliderSetting sliderSetting4;
   private final SliderSetting sliderSetting5;
   private final SliderSetting sliderSetting6;
   private final SliderSetting sliderSetting7;
   private final SliderSetting sliderSetting8;
   private final SliderSetting sliderSetting9;
   private final SliderSetting sliderSetting10;
   private final SliderSetting sliderSetting11;
   private final SliderSetting sliderSetting12;
   private final SliderSetting sliderSetting13;
   private final SliderSetting sliderSetting14;
   private final SliderSetting sliderSetting15;
   private final SliderSetting sliderSetting16;
   private final CheckboxSetting customBack;
   private final SliderSetting sliderSetting17;
   private final SliderSetting sliderSetting18;
   private final ModeSetting customPresetData;
   public MultiChoiceSetting animationIspolzovaniya;
   private final EventListener<SwingRenderEvent> eventListener;
   private final EventListener<SwingEvent> eventListener2;
   private final EventListener<SwingProgressEvent> eventListener3;
   private static final String SWINGANIMATIONS = "SwingAnimations";
   private static final String ANIMIRUET_VASHU_RUKU = "Анимирует вашу руку";
   private static final String SVINGI = "Свинги";
   private static final String NORMAL = "Обычный";
   private static final String MOD_1 = "Мод 1";
   private static final String MOD_2 = "Мод 2";
   private static final String MOD_3 = "Мод 3";
   private static final String MOD_4 = "Мод 4";
   private static final String MOD_5 = "Мод 5";
   private static final String MOD_6 = "Мод 6";
   private static final String MOD_7 = "Мод 7";
   private static final String MOD_8 = "Мод 8";
   private static final String MOD_9 = "Мод 9";
   private static final String MOD_10 = "Мод 10";
   private static final String MOD_11 = "Мод 11";
   private static final String MOD_12 = "Мод 12";
   private static final String MOD_13 = "Мод 13";
   private static final String MOD_14 = "Мод 14";
   private static final String CUSTOM = "Custom";
   private static final String HMI = "HMI";
   private static final String ANGLE = "Угол";
   private static final float TEXT_440 = 100.0F;
   private static final float TEXT_441 = 10.0F;
   private static final float TEXT_442 = 180.0F;
   private static final String SIZE_PREDMETA = "Размер предмета";
   private static final float TEXT_443 = 0.2F;
   private static final float TEXT_444 = 0.05F;
   private static final String STRENGTH_NAKLONA = "Сила наклона";
   private static final float TEXT_445 = 5.0F;
   private static final float TEXT_446 = 10.0F;
   private static final String MENYAT_SPEED_SVINGA = "Менять скорость свинга";
   private static final String KUBICHESKOE_USKORENIE = "Кубическое ускорение";
   private static final String SPEED = "Скорость";
   private static final float TEXT_447 = 7.0F;
   private static final float TEXT_448 = 10.0F;
   private static final String ONLY_AUROY = "Только с аурой";
   private static final String ONLY_PRI_UDARE = "Только при ударе";
   private static final String OPEN = "Open";
   private static final String CUSTOM_START_X = "Custom Start X";
   private static final float TEXT_449 = -2.0F;
   private static final String CUSTOM_START_Y = "Custom Start Y";
   private static final float TEXT_450 = 0.08F;
   private static final float TEXT_451 = -2.0F;
   private static final String CUSTOM_START_Z = "Custom Start Z";
   private static final float TEXT_452 = -0.05F;
   private static final float TEXT_453 = -2.0F;
   private static final String CUSTOM_START_PITCH = "Custom Start Pitch";
   private static final float TEXT_454 = -65.0F;
   private static final float TEXT_455 = -180.0F;
   private static final float TEXT_456 = 180.0F;
   private static final String CUSTOM_START_YAW = "Custom Start Yaw";
   private static final float TEXT_457 = 24.0F;
   private static final float TEXT_458 = -180.0F;
   private static final float TEXT_459 = 180.0F;
   private static final String CUSTOM_START_ROLL = "Custom Start Roll";
   private static final float TEXT_460 = -4.0F;
   private static final float TEXT_461 = -180.0F;
   private static final float TEXT_462 = 180.0F;
   private static final String CUSTOM_END_X = "Custom End X";
   private static final float TEXT_463 = 0.04F;
   private static final float TEXT_464 = -2.0F;
   private static final String CUSTOM_END_Y = "Custom End Y";
   private static final float TEXT_465 = -0.92F;
   private static final float TEXT_466 = -2.0F;
   private static final String CUSTOM_END_Z = "Custom End Z";
   private static final float TEXT_467 = -0.32F;
   private static final float TEXT_468 = -2.0F;
   private static final String CUSTOM_END_PITCH = "Custom End Pitch";
   private static final float TEXT_469 = -142.0F;
   private static final float TEXT_470 = -180.0F;
   private static final float TEXT_471 = 180.0F;
   private static final String CUSTOM_END_YAW = "Custom End Yaw";
   private static final float TEXT_472 = 34.0F;
   private static final float TEXT_473 = -180.0F;
   private static final float TEXT_474 = 180.0F;
   private static final String CUSTOM_END_ROLL = "Custom End Roll";
   private static final float TEXT_475 = -16.0F;
   private static final float TEXT_476 = -180.0F;
   private static final float TEXT_477 = 180.0F;
   private static final String CUSTOM_CURVE_1 = "Custom Curve 1 X";
   private static final float TEXT_478 = 0.18F;
   private static final String CUSTOM_CURVE_12 = "Custom Curve 1 Y";
   private static final float TEXT_479 = 0.02F;
   private static final String CUSTOM_CURVE_2 = "Custom Curve 2 X";
   private static final float TEXT_480 = 0.58F;
   private static final String CUSTOM_CURVE_22 = "Custom Curve 2 Y";
   private static final String CUSTOM_BACK = "Custom Back";
   private static final String CUSTOM_BACK_SPEED = "Custom Back Speed";
   private static final float TEXT_481 = 8.0F;
   private static final float TEXT_482 = 10.0F;
   private static final String CUSTOM_PRESET = "Custom Preset";
   private static final float value16 = 2.1474836E9F;
   private static final String CUSTOM_PRESET_DATA = "Custom Preset Data";
   private static final String ANIMATION_ISPOLZOVANIYA = "Анимация использования";
   private static final String OBYCHNAYA = "Обычная";
   private static final String UKOROCHENNAYA = "Укороченная";
   private static final String POLNAYA_OTMENA = "Полная отмена";
   private static final String OBYCHNAYA2 = "Обычная";
   private static final String UKOROCHENNAYA2 = "Укороченная";
   private static final String POLNAYA_OTMENA2 = "Полная отмена";
   private static final float TEXT_483 = 0.02F;
   private static final String HMI2 = "HMI";
   private static final double amount3 = Math.PI;
   private static final String MOD_132 = "Мод 13";
   private static final String MOD_142 = "Мод 14";
   private static final String CUSTOM2 = "Custom";
   private static final String MOD_15 = "Мод 1";
   private static final String MOD_22 = "Мод 2";
   private static final String MOD_32 = "Мод 3";
   private static final String MOD_42 = "Мод 4";
   private static final String MOD_52 = "Мод 5";
   private static final String MOD_122 = "Мод 12";
   private static final String MOD_62 = "Мод 6";
   private static final String MOD_72 = "Мод 7";
   private static final String MOD_82 = "Мод 8";
   private static final String MOD_92 = "Мод 9";
   private static final String MOD_102 = "Мод 10";
   private static final String MOD_112 = "Мод 11";
   private static final float TEXT_484 = 10.0F;
   private static final float TEXT_485 = 5.0F;
   private static final double TEXT_486 = 0.1;
   private static final float TEXT_487 = 360.0F;
   private static final double TEXT_488 = -0.1;
   private static final float TEXT_489 = 45.0F;
   private static final float value17 = (float) Math.PI;
   private static final float TEXT_490 = 4.0F;
   private static final float TEXT_491 = -20.0F;
   private static final float value18 = (float) Math.PI;
   private static final float TEXT_492 = -20.0F;
   private static final float value19 = (float) Math.PI;
   private static final float TEXT_493 = 10.0F;
   private static final float value20 = (float) Math.PI;
   private static final float TEXT_494 = 10.0F;
   private static final double TEXT_495 = 0.15;
   private static final double TEXT_496 = -0.3F;
   private static final float TEXT_497 = -90.0F;
   private static final float TEXT_498 = 90.0F;
   private static final float TEXT_499 = 60.0F;
   private static final float TEXT_500 = -60.0F;
   private static final float TEXT_501 = 10.0F;
   private static final double TEXT_502 = 0.15;
   private static final double TEXT_503 = -0.3F;
   private static final float TEXT_504 = -70.0F;
   private static final float TEXT_505 = 70.0F;
   private static final float TEXT_506 = 10.0F;
   private static final float TEXT_507 = -10.0F;
   private static final float TEXT_508 = 10.0F;
   private static final double TEXT_509 = 0.15;
   private static final double TEXT_510 = -0.3F;
   private static final float TEXT_511 = -70.0F;
   private static final float TEXT_512 = 70.0F;
   private static final float TEXT_513 = 10.0F;
   private static final float TEXT_514 = -10.0F;
   private static final float TEXT_515 = -70.0F;
   private static final float TEXT_516 = 10.0F;
   private static final float TEXT_517 = -1.0F;
   private static final float value21 = (float) Math.PI;
   private static final float TEXT_518 = 0.56F;
   private static final float TEXT_519 = 0.72F;
   private static final float TEXT_520 = 0.72F;
   private static final float TEXT_521 = 0.56F;
   private static final float TEXT_522 = -0.52F;
   private static final float TEXT_523 = 24.0F;
   private static final float TEXT_524 = -0.72F;
   private static final float TEXT_525 = 90.0F;
   private static final float TEXT_526 = -30.0F;
   private static final float TEXT_527 = -90.0F;
   private static final double TEXT_528 = 0.15;
   private static final double TEXT_529 = -0.3F;
   private static final float TEXT_530 = -70.0F;
   private static final float TEXT_531 = 20.0F;
   private static final float TEXT_532 = 70.0F;
   private static final float TEXT_533 = 20.0F;
   private static final float TEXT_534 = 10.0F;
   private static final float TEXT_535 = 60.0F;
   private static final float TEXT_536 = -10.0F;
   private static final float TEXT_537 = 60.0F;
   private static final float TEXT_538 = -100.0F;
   private static final float TEXT_539 = 10.0F;
   private static final double TEXT_540 = 0.15;
   private static final double TEXT_541 = -0.3F;
   private static final float TEXT_542 = -90.0F;
   private static final float TEXT_543 = 90.0F;
   private static final float TEXT_544 = 60.0F;
   private static final float TEXT_545 = -60.0F;
   private static final float TEXT_546 = 10.0F;
   private static final float TEXT_547 = -50.0F;
   private static final float TEXT_548 = 0.5F;
   private static final float TEXT_549 = -0.15F;
   private static final float TEXT_550 = -0.65F;
   private static final float TEXT_551 = 45.0F;
   private static final float value22 = (float) Math.PI;
   private static final float value23 = (float) Math.PI;
   private static final float TEXT_552 = -20.0F;
   private static final float TEXT_553 = -20.0F;
   private static final float TEXT_554 = 10.0F;
   private static final float TEXT_555 = -0.5F;
   private static final float TEXT_556 = 0.2F;
   private static final float TEXT_557 = -80.0F;
   private static final float TEXT_558 = 45.0F;
   private static final float TEXT_559 = -20.0F;
   private static final float TEXT_560 = -20.0F;
   private static final float TEXT_561 = -80.0F;
   private static final float TEXT_562 = 0.4F;
   private static final float TEXT_563 = 0.2F;
   private static final float TEXT_564 = 0.2F;
   private static final float TEXT_565 = -0.5F;
   private static final float TEXT_566 = 0.08F;
   private static final float TEXT_567 = 20.0F;
   private static final float TEXT_568 = -80.0F;
   private static final float TEXT_569 = 20.0F;
   private static final double TEXT_570 = 0.5;
   private static final double TEXT_571 = -0.15F;
   private static final double TEXT_572 = -0.65F;
   private static final float TEXT_573 = -0.2F;
   private static final float value24 = (float) Math.PI;
   private static final float TEXT_574 = 45.0F;
   private static final float value25 = (float) Math.PI;
   private static final float TEXT_575 = -20.0F;
   private static final float TEXT_576 = -20.0F;
   private static final float TEXT_577 = -80.0F;
   private static final float TEXT_578 = 30.0F;
   private static final float TEXT_579 = -80.0F;
   private static final float TEXT_580 = 60.0F;
   private static final long TEXT_581 = 255L;
   private static final long TEXT_582 = 255L;
   private static final long TEXT_583 = 127L;
   private static final long TEXT_584 = 255L;
   private static final long TEXT_585 = 255L;
   private static final long TEXT_586 = 255L;
   private static final long TEXT_587 = 2L;
   private static final double TEXT_588 = 0.5;
   private static final float TEXT_589 = 90.0F;
   private static final float TEXT_590 = -90.0F;
   private static final float TEXT_591 = -10.0F;
   private static final float TEXT_592 = 10.0F;
   private static final float TEXT_593 = 10.0F;
   private static final float TEXT_594 = 110.0F;
   private static final float TEXT_595 = 10.0F;
   private static final float TEXT_596 = 0.8F;
   private static final float TEXT_597 = 1.25F;
   private static final float TEXT_598 = 0.8F;
   private static final float TEXT_599 = 5.0F;
   private static final String NORMAL2 = "Обычный";
   private static final float TEXT_600 = 9.0F;
   private static final float TEXT_601 = 0.45F;
   private static final float TEXT_602 = 0.78F;
   private static final float TEXT_603 = 0.5F;
   private static final float TEXT_604 = 0.5F;
   private static final float TEXT_605 = 3.0F;
   private static final float TEXT_606 = 3.0F;
   private static final String HMI3 = "HMI";
   private static final String CUSTOM3 = "Custom";
   private static final String HMI4 = "HMI";
   private static final String HMI5 = "HMI";
   private static final String HMI6 = "HMI";
   private static final String CUSTOM4 = "Custom";
   private static final String HMI7 = "HMI";
   private static final String CUSTOM5 = "Custom";
   private static final String MOD_33 = "Мод 3";
   private static final String MOD_43 = "Мод 4";

   public SwingAnimations() {
      super(SWINGANIMATIONS, ANIMIRUET_VASHU_RUKU, Category.RENDER);
      this.svingi = new MultiChoiceSetting(
         SVINGI,
         new ModuleOption(NORMAL),
         new ModuleOption(MOD_1),
         new ModuleOption(MOD_2),
         new ModuleOption(MOD_3),
         new ModuleOption(MOD_4),
         new ModuleOption(MOD_5),
         new ModuleOption(MOD_6),
         new ModuleOption(MOD_7),
         new ModuleOption(MOD_8),
         new ModuleOption(MOD_9),
         new ModuleOption(MOD_10),
         new ModuleOption(MOD_11),
         new ModuleOption(MOD_12),
         new ModuleOption(MOD_13),
         new ModuleOption(MOD_14),
         new ModuleOption(CUSTOM),
         new ModuleOption(HMI)
      );
      this.angle = new SliderSetting(ANGLE, TEXT_440, TEXT_441, TEXT_442)
         .visibleWhen(() -> this.svingi.matchesOption(MOD_33) || this.svingi.matchesOption(MOD_43))
         .setValue4(1.0F);
      this.sizePredmeta = new SliderSetting(SIZE_PREDMETA, 1.0F, TEXT_443, 2.0F).setValue4(TEXT_444);
      this.strengthNaklona = new SliderSetting(STRENGTH_NAKLONA, TEXT_445, 1.0F, TEXT_446).visibleWhen(() -> !this.svingi.matchesOption(HMI7) && !this.svingi.matchesOption(CUSTOM5)).setValue4(1.0F);
      this.menyatSpeedSvinga = new CheckboxSetting(MENYAT_SPEED_SVINGA, false);
      this.kubicheskoeUskorenie = new CheckboxSetting(KUBICHESKOE_USKORENIE, false).visibleWhen(() -> !this.svingi.matchesOption(HMI6) && !this.svingi.matchesOption(CUSTOM4));
      this.speed = new SliderSetting(SPEED, TEXT_447, 0.0F, TEXT_448).setValue4(1.0F);
      this.onlyAuroy = new CheckboxSetting(ONLY_AUROY, true).visibleWhen(() -> !this.svingi.matchesOption(HMI5));
      this.onlyPriUdare = new CheckboxSetting(ONLY_PRI_UDARE, false).visibleWhen(() -> !this.svingi.matchesOption(HMI4));
      this.open = new BooleanSetting(OPEN).setRunnable(this::openConfig).disable().visibleWhen(() -> this.svingi.matchesOption(CUSTOM3));
      this.sliderSetting = createHiddenSlider(CUSTOM_START_X, 0.0F, TEXT_449, 2.0F);
      this.sliderSetting2 = createHiddenSlider(CUSTOM_START_Y, TEXT_450, TEXT_451, 2.0F);
      this.sliderSetting3 = createHiddenSlider(CUSTOM_START_Z, TEXT_452, TEXT_453, 2.0F);
      this.sliderSetting4 = createHiddenSlider(CUSTOM_START_PITCH, TEXT_454, TEXT_455, TEXT_456);
      this.sliderSetting5 = createHiddenSlider(CUSTOM_START_YAW, TEXT_457, TEXT_458, TEXT_459);
      this.sliderSetting6 = createHiddenSlider(CUSTOM_START_ROLL, TEXT_460, TEXT_461, TEXT_462);
      this.sliderSetting7 = createHiddenSlider(CUSTOM_END_X, TEXT_463, TEXT_464, 2.0F);
      this.sliderSetting8 = createHiddenSlider(CUSTOM_END_Y, TEXT_465, TEXT_466, 2.0F);
      this.sliderSetting9 = createHiddenSlider(CUSTOM_END_Z, TEXT_467, TEXT_468, 2.0F);
      this.sliderSetting10 = createHiddenSlider(CUSTOM_END_PITCH, TEXT_469, TEXT_470, TEXT_471);
      this.sliderSetting11 = createHiddenSlider(CUSTOM_END_YAW, TEXT_472, TEXT_473, TEXT_474);
      this.sliderSetting12 = createHiddenSlider(CUSTOM_END_ROLL, TEXT_475, TEXT_476, TEXT_477);
      this.sliderSetting13 = createHiddenSlider(CUSTOM_CURVE_1, TEXT_478, 0.0F, 1.0F);
      this.sliderSetting14 = createHiddenSlider(CUSTOM_CURVE_12, TEXT_479, 0.0F, 1.0F);
      this.sliderSetting15 = createHiddenSlider(CUSTOM_CURVE_2, TEXT_480, 0.0F, 1.0F);
      this.sliderSetting16 = createHiddenSlider(CUSTOM_CURVE_22, 1.0F, 0.0F, 1.0F);
      this.customBack = new CheckboxSetting(CUSTOM_BACK, true).visibleWhen(() -> false);
      this.sliderSetting17 = createHiddenSlider(CUSTOM_BACK_SPEED, TEXT_481, 1.0F, TEXT_482);
      this.sliderSetting18 = createHiddenSlider(CUSTOM_PRESET, 1.0F, 0.0F, value16);
      this.customPresetData = new ModeSetting(CUSTOM_PRESET_DATA, "").visibleWhen(() -> false);
      this.animationIspolzovaniya = new MultiChoiceSetting(
         ANIMATION_ISPOLZOVANIYA, new ModuleOption(OBYCHNAYA), new ModuleOption(UKOROCHENNAYA), new ModuleOption(POLNAYA_OTMENA)
      );
      this.eventListener = this::onSwing;
      this.eventListener2 = this::onSwing;
      this.eventListener3 = this::applyAnimation;
      this.addSettings(
         this.svingi,
         this.open,
         this.angle,
         this.sizePredmeta,
         this.strengthNaklona,
         this.menyatSpeedSvinga,
         this.kubicheskoeUskorenie,
         this.speed,
         this.onlyAuroy,
         this.onlyPriUdare,
         this.animationIspolzovaniya,
         this.sliderSetting,
         this.sliderSetting2,
         this.sliderSetting3,
         this.sliderSetting4,
         this.sliderSetting5,
         this.sliderSetting6,
         this.sliderSetting7,
         this.sliderSetting8,
         this.sliderSetting9,
         this.sliderSetting10,
         this.sliderSetting11,
         this.sliderSetting12,
         this.sliderSetting13,
         this.sliderSetting14,
         this.sliderSetting15,
         this.sliderSetting16,
         this.customBack,
         this.sliderSetting17,
         this.sliderSetting18,
         this.customPresetData
      );
   }

   public static boolean isConfigScreen(Screen var0) {
      return var0 instanceof SwingAnimations.SwingConfigScreen;
   }

   public void onSwing(SwingRenderEvent var1) {
      if (!this.svingi.matchesOption(HMI2)) {
         if (this.shouldAnimate()) {
            int var2 = var1.humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
            float var3 = Mth.clamp(var1.value, 0.0F, 1.0F);
            float var4 = this.kubicheskoeUskorenie.getValue() ? easeOutCubic(var3) : var3;
            float var5 = (float)Math.sin(var4 * amount3);
            if (!this.onlyAuroy.getValue() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() != null) {
               var1.poseStack.scale(this.sizePredmeta.getValue(), this.sizePredmeta.getValue(), this.sizePredmeta.getValue());
               if (var1.humanoidArm == mc.player.getMainArm()) {
                  switch (this.svingi.getModuleOption().getText()) {
                     case MOD_132:
                        var1.poseStack.translate(0.0F, 0.0F, -var5 * this.strengthNaklona.getValue() / TEXT_484);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var2 * var5 * this.strengthNaklona.getValue() * TEXT_485));
                        break;
                     case MOD_142:
                        var1.poseStack.translate(0.0, TEXT_486, 0.0);
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var4 * TEXT_487));
                        var1.poseStack.translate(0.0, TEXT_488, 0.0);
                        break;
                     case CUSTOM2:
                        this.applySwing(var1, var2, var3);
                        break;
                     case MOD_15:
                        float var16 = Mth.sqrt(var4);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var2 * (TEXT_489 + Mth.sin(var4 * var4 * value17) / TEXT_490 * TEXT_491)));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var2 * Mth.sin(var16 * value18) * TEXT_492));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(Mth.sin(var16 * value19) * -this.strengthNaklona.getValue() * TEXT_493));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(-var2 * 45));
                        break;
                     case MOD_22:
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var2 * (var4 * value20 - this.strengthNaklona.getValue() * TEXT_494 * var5)));
                        break;
                     case MOD_32:
                        var1.poseStack.translate(0.0, TEXT_495, TEXT_496);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_497 : TEXT_498));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_499 : TEXT_500));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(-this.angle.getValue() - this.strengthNaklona.getValue() * TEXT_501 * var5));
                        break;
                     case MOD_42:
                        var1.poseStack.translate(0.0, TEXT_502, TEXT_503);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_504 : TEXT_505));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_506 : TEXT_507));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(-this.angle.getValue() - this.strengthNaklona.getValue() * TEXT_508 * var5));
                        break;
                     case MOD_52:
                        var1.poseStack.translate(0.0, TEXT_509, TEXT_510);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_511 : TEXT_512));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_513 : TEXT_514));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_515 - this.strengthNaklona.getValue() * TEXT_516 * var5));
                        break;
                     case MOD_122:
                        float var15 = var1.humanoidArm == HumanoidArm.LEFT ? TEXT_517 : 1.0F;
                        float var19 = Mth.sin(Mth.sqrt(var4) * value21);
                        var1.poseStack.translate(-var15 * TEXT_518, TEXT_519, TEXT_520);
                        var1.poseStack.translate(TEXT_521 * var15, TEXT_522 - var19 * this.strengthNaklona.getValue() / TEXT_523, TEXT_524);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_525 * var15));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(TEXT_526 * var15));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_527));
                        break;
                     case MOD_62:
                        var1.poseStack.translate(0.0, TEXT_528, TEXT_529);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_530 - TEXT_531 * var5 : TEXT_532 + TEXT_533 * var5));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_534 + TEXT_535 * var5 : TEXT_536 - TEXT_537 * var5));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_538 - this.strengthNaklona.getValue() * TEXT_539 * var5));
                        break;
                     case MOD_72:
                        var1.poseStack.translate(0.0, TEXT_540, TEXT_541);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_542 : TEXT_543));
                        var1.poseStack
                           .mulPose(Axis.ZP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? TEXT_544 : TEXT_545 - this.strengthNaklona.getValue() * TEXT_546 * var5));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_547));
                        break;
                     case MOD_82:
                        var1.poseStack.translate(TEXT_548, TEXT_549, TEXT_550);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_551));
                        float var14 = Mth.sin(var4 * var4 * value22);
                        float var18 = Mth.sin(Mth.sqrt(var4) * value23);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var14 * TEXT_552));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var18 * TEXT_553));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var18 * (-this.strengthNaklona.getValue() * TEXT_554)));
                        var1.poseStack.translate(TEXT_555, TEXT_556, 0.0F);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? -60 : 30));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_557));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.humanoidArm == HumanoidArm.LEFT ? -60 : 60));
                        break;
                     case MOD_92:
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var2 * TEXT_558));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var5 * TEXT_559));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var2 * var5 * TEXT_560));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var5 * TEXT_561));
                        var1.poseStack.translate(var2 * TEXT_562, TEXT_563, TEXT_564);
                        var1.poseStack.translate(var2 * TEXT_565, TEXT_566, 0.0F);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var2 * TEXT_567));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_568));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var2 * TEXT_569));
                        break;
                     case MOD_102:
                        var1.poseStack.translate(TEXT_570, TEXT_571, TEXT_572);
                        float var13 = TEXT_573 * Mth.sin(var4 * value24);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_574));
                        float var17 = Mth.sin(0.0);
                        float var10 = Mth.sin(Mth.sqrt(0.0F) * value25);
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(var17 * TEXT_575));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var10 * TEXT_576));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(var10 * TEXT_577));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_578));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_579));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_580));
                        int var11 = (int)Math.min(
                           TEXT_581,
                           (
                                 System.currentTimeMillis() % TEXT_582 > TEXT_583
                                    ? Math.abs(Math.abs(System.currentTimeMillis()) % TEXT_584 - TEXT_585)
                                    : System.currentTimeMillis() % TEXT_586
                              )
                              * TEXT_587
                        );
                        float var12 = var13 > TEXT_588 ? 1.0F - var13 : var13;
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(0.0F));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_589));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_590));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(TEXT_591));
                        var1.poseStack.mulPose(Axis.XP.rotationDegrees(-var12 * TEXT_592));
                        var1.poseStack.mulPose(Axis.YP.rotationDegrees(TEXT_593));
                        var1.poseStack.mulPose(Axis.ZP.rotationDegrees(mc.player.swinging ? -var11 / (TEXT_594 - this.strengthNaklona.getValue() * TEXT_595) : 1.0F));
                        break;
                     case MOD_112:
                        float var8;
                        if (var4 < TEXT_596) {
                           var8 = -var4 * TEXT_597;
                        } else {
                           float var9 = (var4 - TEXT_598) * TEXT_599;
                           var8 = -(1.0F - var9);
                        }

                        var1.poseStack.translate(0.0F, var8, 0.0F);
                  }

                  if (!this.svingi.matchesOption(NORMAL2)) {
                     var1.setEnabled(true);
                  }
               }
            }
         }
      }
   }

   public float getItemSize() {
      return this.sizePredmeta.getValue();
   }

   private float invertCurve(float var1) {
      float var2 = 0.0F;
      float var3 = 1.0F;

      for (int var4 = 0; var4 < 12; var4++) {
         float var5 = (var2 + var3) * TEXT_603;
         if (cubicBezier(var5, 0.0F, this.sliderSetting13.getValue(), this.sliderSetting15.getValue(), 1.0F) < var1) {
            var2 = var5;
         } else {
            var3 = var5;
         }
      }

      return Math.clamp(cubicBezier((var2 + var3) * TEXT_604, 0.0F, this.sliderSetting14.getValue(), this.sliderSetting16.getValue(), 1.0F), 0.0F, 1.0F);
   }

   private static float easeOutCubic(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private float computeSwing(float var1) {
      if (this.customBack.getValue()) {
         float var2 = Mth.lerp((this.sliderSetting17.getValue() - 1.0F) / TEXT_600, TEXT_601, TEXT_602);
         if (var1 <= var2) {
            return this.invertCurve(Mth.clamp(var1 / var2, 0.0F, 1.0F));
         }

         float var3 = Mth.clamp((var1 - var2) / (1.0F - var2), 0.0F, 1.0F);
         float var4 = 1.0F - var3;
         return var4 * var4 * var4;
      } else {
         return this.invertCurve(Mth.clamp(var1, 0.0F, 1.0F));
      }
   }

   private void applySwing(SwingRenderEvent var1, int var2, float var3) {
      float var4 = this.computeSwing(var3);
      float var5 = Mth.lerp(var4, this.sliderSetting.getValue(), this.sliderSetting7.getValue()) * var2;
      float var6 = Mth.lerp(var4, this.sliderSetting2.getValue(), this.sliderSetting8.getValue());
      float var7 = Mth.lerp(var4, this.sliderSetting3.getValue(), this.sliderSetting9.getValue());
      float var8 = Mth.lerp(var4, this.sliderSetting4.getValue(), this.sliderSetting10.getValue());
      float var9 = Mth.lerp(var4, this.sliderSetting5.getValue(), this.sliderSetting11.getValue()) * var2;
      float var10 = Mth.lerp(var4, this.sliderSetting6.getValue(), this.sliderSetting12.getValue()) * var2;
      var1.poseStack.translate(var5, var6, var7);
      var1.poseStack.mulPose(Axis.YP.rotationDegrees(var9));
      var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var10));
      var1.poseStack.mulPose(Axis.XP.rotationDegrees(var8));
   }

   private static SliderSetting createHiddenSlider(String var0, float var1, float var2, float var3) {
      return new SliderSetting(var0, var1, var2, var3).visibleWhen(() -> false);
   }

   public void onSwing(SwingEvent var1) {
      if (!this.svingi.matchesOption(HMI3)) {
         if (this.shouldAnimate()) {
            if (!this.onlyAuroy.getValue() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() != null) {
               if (var1.getInteractionHand() == InteractionHand.MAIN_HAND && this.menyatSpeedSvinga.getValue()) {
                  var1.setCount(this.speed.getValue().intValue());
                  var1.setEnabled(true);
               }
            }
         }
      }
   }

   public void applyAnimation(SwingProgressEvent var1) {
      if (!this.animationIspolzovaniya.matchesOption(OBYCHNAYA2)) {
         switch (this.animationIspolzovaniya.getModuleOption().getText()) {
            case UKOROCHENNAYA2:
               var1.setValue11(TEXT_483);
               break;
            case POLNAYA_OTMENA2:
               var1.setValue11(0.0F);
         }
      }
   }

   private void openConfig() {
      Screen var1 = mc.gui.screen();
      mc.gui.setScreen(new SwingAnimations.SwingConfigScreen(this, var1));
   }

   public boolean shouldAnimate() {
      return !this.onlyPriUdare.getValue() || mc.player != null && mc.player.swinging;
   }

   private static float cubicBezier(float var0, float var1, float var2, float var3, float var4) {
      float var5 = 1.0F - var0;
      return var5 * var5 * var5 * var1 + TEXT_605 * var5 * var5 * var0 * var2 + TEXT_606 * var5 * var0 * var0 * var3 + var0 * var0 * var0 * var4;
   }

   private static final class SwingConfigScreen extends Screen {
      public static final Gson gson = new Gson();
      public static int count = ColorHelper.packArgb(15, 19, 28, SwingAnimations.SwingConfigScreen.TEXT_434);
      public static int count2 = ColorHelper.packArgb(15, 19, 28, SwingAnimations.SwingConfigScreen.TEXT_435);
      public static int count3 = ColorHelper.packArgb(255, 255, 255, SwingAnimations.SwingConfigScreen.TEXT_436);
      public static int count4 = ColorHelper.packArgb(244, 244, 247, SwingAnimations.SwingConfigScreen.TEXT_437);
      public static int count5 = ColorHelper.packArgb(116, 117, 126, SwingAnimations.SwingConfigScreen.TEXT_438);
      public static int count6 = ColorHelper.packArgb(246, 145, 255, SwingAnimations.SwingConfigScreen.TEXT_439);
      public static final float TEXT_1 = 220.0F;
      public static final float TEXT_2 = 303.0F;
      public static final float TEXT_3 = 250.0F;
      public static final float TEXT_4 = 352.0F;
      public static final float TEXT_5 = 346.0F;
      public static final float TEXT_6 = 328.0F;
      public static final float TEXT_7 = 16.0F;
      public static final float TEXT_8 = 848.0F;
      public static final Identifier identifier = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_PRESETS);
      public static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_MAIN);
      public static final Identifier identifier3 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_EDITOR);
      public static final Identifier identifier4 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_START);
      public static final Identifier identifier5 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_END);
      public static final Identifier identifier6 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_PREVIEW);
      public static final Identifier identifier7 = IdentifierFactory.getImageIdentifier(SwingAnimations.SwingConfigScreen.SWING_PENCIL);
      public final SwingAnimations swingAnimations;
      public final Screen screen;
      public final CategoryAnimation animation;
      public final CategoryAnimation animation2;
      public final CategoryAnimation animation3;
      public final CategoryAnimation animation4;
      public final List<SwingPreset> swingPresetList;
      public final List<CategoryAnimation> animationList;
      public final List<CategoryAnimation> animationList2;
      public SwingAnimationPhase swingAnimationPhase;
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public int count7;
      public SwingTransformType swingTransformType;
      public boolean enabled;
      public String text;
      public float value5;
      public float value6;
      public float value7;
      public float value8;
      public float value9;
      public float value10;
      public float value11;
      public float value12;
      public static final String CUSTOM_SWING = "Custom Swing";
      public static final float TEXT_9 = 7.0F;
      public static final float TEXT_10 = 9.0F;
      public static final float TEXT_11 = 10.0F;
      public static final float TEXT_12 = 12.0F;
      public static final float TEXT_13 = 11.0F;
      public static final float TEXT_14 = 9.0F;
      public static final float TEXT_15 = 848.0F;
      public static final float TEXT_16 = 0.5F;
      public static final float TEXT_17 = 352.0F;
      public static final float TEXT_18 = 0.5F;
      public static final float TEXT_19 = 12.0F;
      public static final float TEXT_20 = 255.0F;
      public static final float TEXT_21 = 220.0F;
      public static final float TEXT_22 = 303.0F;
      public static final float TEXT_23 = 250.0F;
      public static final float TEXT_24 = 352.0F;
      public static final float TEXT_25 = 346.0F;
      public static final float TEXT_26 = 328.0F;
      public static final float TEXT_27 = 9.0F;
      public static final float TEXT_28 = 220.0F;
      public static final float TEXT_29 = 303.0F;
      public static final float TEXT_30 = 250.0F;
      public static final float TEXT_31 = 352.0F;
      public static final float TEXT_32 = 346.0F;
      public static final float TEXT_33 = 328.0F;
      public static final float TEXT_34 = 255.0F;
      public static final float TEXT_35 = 255.0F;
      public static final float TEXT_36 = 0.5F;
      public static final float TEXT_37 = 0.08F;
      public static final float TEXT_38 = 40.0F;
      public static final float TEXT_39 = 30.0F;
      public static final float TEXT_40 = 20.0F;
      public static final double TEXT_41 = 255.0;
      public static final float TEXT_42 = 20.0F;
      public static final float TEXT_43 = 220.0F;
      public static final float TEXT_44 = 16.0F;
      public static final float TEXT_45 = 250.0F;
      public static final float TEXT_46 = 16.0F;
      public static final String PRESETS = "Presets";
      public static final float TEXT_47 = 15.0F;
      public static final float TEXT_48 = 14.0F;
      public static final float TEXT_49 = 44.0F;
      public static final float TEXT_50 = 220.0F;
      public static final float TEXT_51 = 259.0F;
      public static final float TEXT_52 = 20.0F;
      public static final float TEXT_53 = 220.0F;
      public static final float TEXT_54 = 259.0F;
      public static final float TEXT_55 = 0.5F;
      public static final float TEXT_56 = 20.0F;
      public static final float TEXT_57 = 48.0F;
      public static final float TEXT_58 = 220.0F;
      public static final float TEXT_59 = 197.0F;
      public static final float TEXT_60 = 52.0F;
      public static final float TEXT_61 = 8.0F;
      public static final float TEXT_62 = 245.0F;
      public static final float TEXT_63 = 6.0F;
      public static final float TEXT_64 = 16.0F;
      public static final float TEXT_65 = 257.0F;
      public static final float TEXT_66 = 154.0F;
      public static final float TEXT_67 = 30.0F;
      public static final float TEXT_68 = 10.0F;
      public static final float TEXT_69 = 154.0F;
      public static final float TEXT_70 = 30.0F;
      public static final float TEXT_71 = 0.5F;
      public static final float TEXT_72 = 10.0F;
      public static final String NEW_CFG_NAME = "New CFG name...";
      public static final float TEXT_73 = 8.0F;
      public static final float TEXT_74 = 10.0F;
      public static final long TEXT_75 = 450L;
      public static final long TEXT_76 = 2L;
      public static final float TEXT_77 = 8.0F;
      public static final float TEXT_78 = 8.0F;
      public static final float TEXT_79 = 14.0F;
      public static final float TEXT_80 = 0.5F;
      public static final float TEXT_81 = 173.0F;
      public static final float TEXT_82 = 256.0F;
      public static final float TEXT_83 = 30.0F;
      public static final float TEXT_84 = 30.0F;
      public static final float TEXT_85 = 10.0F;
      public static final float TEXT_86 = 173.0F;
      public static final float TEXT_87 = 256.0F;
      public static final float TEXT_88 = 30.0F;
      public static final float TEXT_89 = 30.0F;
      public static final float TEXT_90 = 0.5F;
      public static final float TEXT_91 = 10.0F;
      public static final float TEXT_92 = 183.0F;
      public static final float TEXT_93 = 266.0F;
      public static final float TEXT_94 = 10.0F;
      public static final float TEXT_95 = 10.0F;
      public static final float TEXT_96 = 208.0F;
      public static final float TEXT_97 = 36.0F;
      public static final float TEXT_98 = 0.12F;
      public static final float TEXT_99 = 208.0F;
      public static final float TEXT_100 = 36.0F;
      public static final float TEXT_101 = 6.0F;
      public static final float TEXT_102 = 0.1F;
      public static final float TEXT_103 = 208.0F;
      public static final float TEXT_104 = 36.0F;
      public static final float TEXT_105 = 0.5F;
      public static final float TEXT_106 = 6.0F;
      public static final float TEXT_107 = 0.72F;
      public static final float TEXT_108 = 0.4F;
      public static final float TEXT_109 = 7.0F;
      public static final float TEXT_110 = 10.0F;
      public static final float TEXT_111 = 153.0F;
      public static final float TEXT_112 = 9.0F;
      public static final float TEXT_113 = 48.0F;
      public static final float TEXT_114 = 18.0F;
      public static final float TEXT_115 = 4.0F;
      public static final float TEXT_116 = 9.0F;
      public static final float TEXT_117 = 48.0F;
      public static final float TEXT_118 = 18.0F;
      public static final float TEXT_119 = 0.5F;
      public static final float TEXT_120 = 4.0F;
      public static final String SAVE = "Save";
      public static final String LOAD = "Load";
      public static final float TEXT_121 = 48.0F;
      public static final float TEXT_122 = 0.5F;
      public static final float TEXT_123 = 12.0F;
      public static final String MAIN = "Main";
      public static final float TEXT_124 = 18.0F;
      public static final float TEXT_125 = 14.0F;
      public static final String TAYMING_ATAKI_PERETASKIVAY = "Тайминг атаки — перетаскивай обе точки.";
      public static final float TEXT_126 = 17.0F;
      public static final float TEXT_127 = 46.0F;
      public static final float TEXT_128 = 16.0F;
      public static final float TEXT_129 = 65.0F;
      public static final float TEXT_130 = 218.0F;
      public static final float TEXT_131 = 218.0F;
      public static final float TEXT_132 = 20.0F;
      public static final float TEXT_133 = 16.0F;
      public static final float TEXT_134 = 65.0F;
      public static final float TEXT_135 = 218.0F;
      public static final float TEXT_136 = 218.0F;
      public static final float TEXT_137 = 0.5F;
      public static final float TEXT_138 = 20.0F;
      public static final float TEXT_139 = 60.0F;
      public static final float TEXT_140 = 109.0F;
      public static final float TEXT_141 = 130.0F;
      public static final float TEXT_142 = 130.0F;
      public static final float TEXT_143 = 12.0F;
      public static final float TEXT_144 = 77.0F;
      public static final float TEXT_145 = 123.0F;
      public static final float TEXT_146 = 104.0F;
      public static final float TEXT_147 = 103.0F;
      public static final String PLAVNYY_VOZVRAT_BACK = "Плавный возврат назад";
      public static final float TEXT_148 = 16.0F;
      public static final float TEXT_149 = 292.0F;
      public static final float TEXT_150 = 213.0F;
      public static final float TEXT_151 = 293.0F;
      public static final String SPEED_VOZRATA = "Скорость возрата";
      public static final float TEXT_152 = 16.0F;
      public static final float TEXT_153 = 315.0F;
      public static final float TEXT_154 = 234.0F;
      public static final float TEXT_155 = 315.0F;
      public static final float TEXT_156 = 16.0F;
      public static final float TEXT_157 = 332.0F;
      public static final float TEXT_158 = 218.0F;
      public static final float TEXT_159 = 4.0F;
      public static final float TEXT_160 = 0.1F;
      public static final float TEXT_161 = 0.16F;
      public static final float TEXT_162 = 9.0F;
      public static final float TEXT_163 = 218.0F;
      public static final float TEXT_164 = 4.0F;
      public static final float TEXT_165 = 3.0F;
      public static final float TEXT_166 = 218.0F;
      public static final float TEXT_167 = 5.0F;
      public static final float TEXT_168 = 3.0F;
      public static final float TEXT_169 = 10.0F;
      public static final float TEXT_170 = 10.0F;
      public static final float TEXT_171 = 5.0F;
      public static final float TEXT_172 = 256.0F;
      public static final float TEXT_173 = 4.0F;
      public static final float TEXT_174 = 4.0F;
      public static final float TEXT_175 = 4.0F;
      public static final float TEXT_176 = 4.0F;
      public static final float TEXT_177 = 20.0F;
      public static final float TEXT_178 = 0.5F;
      public static final float TEXT_179 = 0.5F;
      public static final float TEXT_180 = 0.5F;
      public static final float TEXT_181 = 0.42F;
      public static final float TEXT_182 = 4.0F;
      public static final float TEXT_183 = 4.0F;
      public static final float TEXT_184 = 8.0F;
      public static final float TEXT_185 = 8.0F;
      public static final float TEXT_186 = 4.0F;
      public static final String EDITOR = "Editor";
      public static final float TEXT_187 = 18.0F;
      public static final float TEXT_188 = 14.0F;
      public static final float TEXT_189 = 43.0F;
      public static final float TEXT_190 = 16.0F;
      public static final float TEXT_191 = 99.0F;
      public static final float TEXT_192 = 123.0F;
      public static final float TEXT_193 = 99.0F;
      public static final float TEXT_194 = 230.0F;
      public static final float TEXT_195 = 99.0F;
      public static final float TEXT_196 = 16.0F;
      public static final float TEXT_197 = 82.0F;
      public static final float TEXT_198 = 314.0F;
      public static final float TEXT_199 = 222.0F;
      public static final float TEXT_200 = 16.0F;
      public static final float TEXT_201 = 16.0F;
      public static final float TEXT_202 = 82.0F;
      public static final float TEXT_203 = 314.0F;
      public static final float TEXT_204 = 222.0F;
      public static final float TEXT_205 = 0.5F;
      public static final float TEXT_206 = 16.0F;
      public static final float TEXT_207 = 16.0F;
      public static final float TEXT_208 = 82.0F;
      public static final float TEXT_209 = 314.0F;
      public static final float TEXT_210 = 174.0F;
      public static final float TEXT_211 = 173.0F;
      public static final float TEXT_212 = 174.0F;
      public static final float TEXT_213 = 173.0F;
      public static final float TEXT_214 = 64.0F;
      public static final float TEXT_215 = 174.0F;
      public static final float TEXT_216 = 64.0F;
      public static final String SELECT_START_END = "Select Start or End to edit";
      public static final float TEXT_217 = 173.0F;
      public static final float TEXT_218 = 0.5F;
      public static final float TEXT_219 = 283.0F;
      public static final float TEXT_220 = 91.0F;
      public static final float TEXT_221 = 268.0F;
      public static final float TEXT_222 = 164.0F;
      public static final float TEXT_223 = 24.0F;
      public static final float TEXT_224 = 24.0F;
      public static final float TEXT_225 = 8.0F;
      public static final float TEXT_226 = 0.16F;
      public static final float TEXT_227 = 24.0F;
      public static final float TEXT_228 = 0.7F;
      public static final float TEXT_229 = 8.0F;
      public static final float TEXT_230 = 0.78F;
      public static final String COPY_START_END = "Copy Start → End";
      public static final float TEXT_231 = 0.5F;
      public static final float TEXT_232 = 6.0F;
      public static final float TEXT_233 = 0.82F;
      public static final float TEXT_234 = 30.0F;
      public static final float TEXT_235 = 30.0F;
      public static final float TEXT_236 = 10.0F;
      public static final float TEXT_237 = 0.1F;
      public static final float TEXT_238 = 30.0F;
      public static final float TEXT_239 = 0.5F;
      public static final float TEXT_240 = 10.0F;
      public static final float TEXT_241 = 12.0F;
      public static final float TEXT_242 = 14.0F;
      public static final float TEXT_243 = 10.0F;
      public static final float TEXT_244 = 30.0F;
      public static final float TEXT_245 = 0.5F;
      public static final float TEXT_246 = 14.0F;
      public static final float TEXT_247 = 32.0F;
      public static final float TEXT_248 = 9.0F;
      public static final long TEXT_249 = 1500000000L;
      public static final float value13 = 1.5E9F;
      public static final float TEXT_250 = 64.0F;
      public static final float TEXT_251 = 64.0F;
      public static final float TEXT_252 = 0.45F;
      public static final float TEXT_253 = 0.68F;
      public static final float TEXT_254 = 1.35F;
      public static final float TEXT_255 = 88.0F;
      public static final float TEXT_256 = 0.5F;
      public static final float TEXT_257 = 0.5F;
      public static final float TEXT_258 = 16.0F;
      public static final double TEXT_259 = 255.0;
      public static final double TEXT_260 = 255.0;
      public static final double TEXT_261 = 255.0;
      public static final float TEXT_262 = 25.0F;
      public static final float TEXT_263 = 54.0F;
      public static final float TEXT_264 = 54.0F;
      public static final float TEXT_265 = 25.0F;
      public static final float TEXT_266 = 48.0F;
      public static final float TEXT_267 = 48.0F;
      public static final String X = "X";
      public static final float TEXT_268 = 62.0F;
      public static final String Y = "Y";
      public static final float TEXT_269 = 62.0F;
      public static final String Z = "Z";
      public static final float TEXT_270 = 40.0F;
      public static final float TEXT_271 = 42.0F;
      public static final float TEXT_272 = -1.0F;
      public static final float TEXT_273 = 3.4F;
      public static final float TEXT_274 = 2.6F;
      public static final float TEXT_275 = 0.98F;
      public static final float TEXT_276 = 0.72F;
      public static final float TEXT_277 = 10.0F;
      public static final float TEXT_278 = 9.0F;
      public static final float TEXT_279 = 6.0F;
      public static final float TEXT_280 = 6.0F;
      public static final float TEXT_281 = 12.0F;
      public static final float TEXT_282 = 12.0F;
      public static final float TEXT_283 = 6.0F;
      public static final float TEXT_284 = 0.88F;
      public static final float TEXT_285 = 0.5F;
      public static final float TEXT_286 = 4.0F;
      public static final float TEXT_287 = 25.0F;
      public static final float TEXT_288 = 54.0F;
      public static final float TEXT_289 = 54.0F;
      public static final float TEXT_290 = 25.0F;
      public static final float TEXT_291 = 48.0F;
      public static final float TEXT_292 = 48.0F;
      public static final float TEXT_293 = 5.0F;
      public static final float TEXT_294 = 220.0F;
      public static final float TEXT_295 = 303.0F;
      public static final float TEXT_296 = 250.0F;
      public static final float TEXT_297 = 352.0F;
      public static final float TEXT_298 = 346.0F;
      public static final float TEXT_299 = 328.0F;
      public static final float TEXT_300 = 52.0F;
      public static final float TEXT_301 = 48.0F;
      public static final float TEXT_302 = 220.0F;
      public static final float TEXT_303 = 197.0F;
      public static final float TEXT_304 = 6.0F;
      public static final float TEXT_305 = 208.0F;
      public static final float TEXT_306 = 36.0F;
      public static final float TEXT_307 = 159.0F;
      public static final float TEXT_308 = 9.0F;
      public static final float TEXT_309 = 48.0F;
      public static final float TEXT_310 = 18.0F;
      public static final float TEXT_311 = 16.0F;
      public static final float TEXT_312 = 257.0F;
      public static final float TEXT_313 = 154.0F;
      public static final float TEXT_314 = 30.0F;
      public static final float TEXT_315 = 173.0F;
      public static final float TEXT_316 = 256.0F;
      public static final float TEXT_317 = 30.0F;
      public static final float TEXT_318 = 30.0F;
      public static final float TEXT_319 = 77.0F;
      public static final float TEXT_320 = 123.0F;
      public static final float TEXT_321 = 104.0F;
      public static final float TEXT_322 = 103.0F;
      public static final float TEXT_323 = 104.0F;
      public static final float TEXT_324 = 103.0F;
      public static final float TEXT_325 = 14.0F;
      public static final float TEXT_326 = 14.0F;
      public static final float TEXT_327 = 213.0F;
      public static final float TEXT_328 = 291.0F;
      public static final float TEXT_329 = 25.0F;
      public static final float TEXT_330 = 13.0F;
      public static final float TEXT_331 = 16.0F;
      public static final float TEXT_332 = 327.0F;
      public static final float TEXT_333 = 218.0F;
      public static final float TEXT_334 = 18.0F;
      public static final float TEXT_335 = 43.0F;
      public static final float TEXT_336 = 16.0F;
      public static final float TEXT_337 = 99.0F;
      public static final float TEXT_338 = 30.0F;
      public static final float TEXT_339 = 123.0F;
      public static final float TEXT_340 = 99.0F;
      public static final float TEXT_341 = 30.0F;
      public static final float TEXT_342 = 230.0F;
      public static final float TEXT_343 = 99.0F;
      public static final float TEXT_344 = 30.0F;
      public static final float TEXT_345 = 91.0F;
      public static final float TEXT_346 = 268.0F;
      public static final float TEXT_347 = 164.0F;
      public static final float TEXT_348 = 24.0F;
      public static final float TEXT_349 = 16.0F;
      public static final float TEXT_350 = 82.0F;
      public static final float TEXT_351 = 314.0F;
      public static final float TEXT_352 = 174.0F;
      public static final float TEXT_353 = 173.0F;
      public static final float TEXT_354 = 64.0F;
      public static final float TEXT_355 = 174.0F;
      public static final float TEXT_356 = 64.0F;
      public static final float TEXT_357 = 42.0F;
      public static final float TEXT_358 = 64.0F;
      public static final float TEXT_359 = 64.0F;
      public static final double amount = Math.PI;
      public static final float value14 = (float) (Math.PI * 2);
      public static final double amount2 = -Math.PI;
      public static final float value15 = (float) (Math.PI * 2);
      public static final float TEXT_360 = 25.0F;
      public static final float TEXT_361 = 54.0F;
      public static final float TEXT_362 = 48.0F;
      public static final float TEXT_363 = 54.0F;
      public static final float TEXT_364 = 25.0F;
      public static final float TEXT_365 = 48.0F;
      public static final float TEXT_366 = 180.0F;
      public static final float TEXT_367 = 360.0F;
      public static final float TEXT_368 = -180.0F;
      public static final float TEXT_369 = 360.0F;
      public static final float TEXT_370 = 77.0F;
      public static final float TEXT_371 = 104.0F;
      public static final float TEXT_372 = 123.0F;
      public static final float TEXT_373 = 103.0F;
      public static final float TEXT_374 = 0.04F;
      public static final float TEXT_375 = 0.04F;
      public static final float TEXT_376 = 16.0F;
      public static final float TEXT_377 = 327.0F;
      public static final float TEXT_378 = 218.0F;
      public static final float TEXT_379 = 18.0F;
      public static final float TEXT_380 = 44.0F;
      public static final float TEXT_381 = 220.0F;
      public static final float TEXT_382 = 205.0F;
      public static final float TEXT_383 = 34.0F;
      public static final float TEXT_384 = 16.0F;
      public static final float TEXT_385 = 82.0F;
      public static final float TEXT_386 = 314.0F;
      public static final float TEXT_387 = 174.0F;
      public static final float TEXT_388 = 4.0F;
      public static final float TEXT_389 = 0.08F;
      public static final float TEXT_390 = 16.0F;
      public static final float TEXT_391 = 218.0F;
      public static final float TEXT_392 = 9.0F;
      public static final float TEXT_393 = 0.25F;
      public static final String SMOOTH = "Smooth";
      public static final float TEXT_394 = -82.0F;
      public static final float TEXT_395 = 30.0F;
      public static final float TEXT_396 = 0.12F;
      public static final float TEXT_397 = -0.34F;
      public static final float TEXT_398 = -0.22F;
      public static final float TEXT_399 = -128.0F;
      public static final float TEXT_400 = 54.0F;
      public static final float TEXT_401 = -48.0F;
      public static final float TEXT_402 = 0.26F;
      public static final float TEXT_403 = 0.04F;
      public static final float TEXT_404 = 0.68F;
      public static final float TEXT_405 = 0.94F;
      public static final float TEXT_406 = 8.0F;
      public static final String DOWN = "Down";
      public static final float TEXT_407 = 0.08F;
      public static final float TEXT_408 = -0.05F;
      public static final float TEXT_409 = -65.0F;
      public static final float TEXT_410 = 24.0F;
      public static final float TEXT_411 = -4.0F;
      public static final float TEXT_412 = 0.04F;
      public static final float TEXT_413 = -0.92F;
      public static final float TEXT_414 = -0.32F;
      public static final float TEXT_415 = -142.0F;
      public static final float TEXT_416 = 34.0F;
      public static final float TEXT_417 = -16.0F;
      public static final float TEXT_418 = 0.18F;
      public static final float TEXT_419 = 0.02F;
      public static final float TEXT_420 = 0.58F;
      public static final float TEXT_421 = 8.0F;
      public static final float TEXT_422 = 0.35F;
      public static final float TEXT_423 = 0.35F;
      public static final float TEXT_424 = 11.0F;
      public static final float TEXT_425 = 9.0F;
      public static final float TEXT_426 = 25.0F;
      public static final float TEXT_427 = 13.0F;
      public static final float TEXT_428 = 4.0F;
      public static final float TEXT_429 = 0.12F;
      public static final float TEXT_430 = 2.5F;
      public static final float TEXT_431 = 8.0F;
      public static final float TEXT_432 = 8.0F;
      public static final float TEXT_433 = 4.0F;
      public static final double TEXT_434 = 199.0;
      public static final double TEXT_435 = 80.0;
      public static final double TEXT_436 = 33.0;
      public static final double TEXT_437 = 255.0;
      public static final double TEXT_438 = 255.0;
      public static final double TEXT_439 = 255.0;
      public static final String SWING_PRESETS = "swing/presets";
      public static final String SWING_MAIN = "swing/main";
      public static final String SWING_EDITOR = "swing/editor";
      public static final String SWING_START = "swing/start";
      public static final String SWING_END = "swing/end";
      public static final String SWING_PREVIEW = "swing/preview";
      public static final String SWING_PENCIL = "swing/pencil";

      public void drawPresets(float var1, float var2, float var3) {
         float var4 = this.value + var3;
         RenderContext.drawText(Fonts.getMediumFontPacket(), PRESETS, var4 + TEXT_47, this.value2 + TEXT_48, 17, count4);
         float var5 = this.value2 + TEXT_49;
         RenderContext.drawRoundedRect(var4, var5, TEXT_50, TEXT_51, TEXT_52, count2);
         RenderContext.drawRoundedRect(var4, var5, TEXT_53, TEXT_54, TEXT_55, TEXT_56, count3);
         this.animation3.setTargetValue(this.value5);
         RenderContext.pushClipRect(var4, this.value2 + TEXT_57, TEXT_58, TEXT_59);

         for (int var6 = 0; var6 < this.swingPresetList.size(); var6++) {
            float var7 = this.value2 + TEXT_60 + var6 * 40 - this.animation3.getValue();
            if (var7 > this.value2 + TEXT_61 && var7 < this.value2 + TEXT_62) {
               SwingPreset var8 = this.swingPresetList.get(var6);
               this.drawPresetRow(var6, var8.name(), var4 + TEXT_63, var7, var1, var2);
            }
         }

         RenderContext.popState();
         float var10 = var4 + TEXT_64;
         float var11 = this.value2 + TEXT_65;
         RenderContext.drawRoundedRect(var10, var11, TEXT_66, TEXT_67, TEXT_68, count2);
         RenderContext.drawRoundedRect(var10, var11, TEXT_69, TEXT_70, TEXT_71, TEXT_72, count3);
         String var12 = this.text.isEmpty() ? NEW_CFG_NAME : this.text;
         RenderContext.drawText(Fonts.getRegularFont(), var12, var10 + TEXT_73, var11 + TEXT_74, 11, this.text.isEmpty() ? count5 : count4);
         if (this.enabled && System.currentTimeMillis() / TEXT_75 % TEXT_76 == 0L) {
            float var9 = var10 + TEXT_77 + RenderContext.measureTextWidth(Fonts.getRegularFont(), this.text, 11);
            RenderContext.drawRoundedRect(var9, var11 + TEXT_78, 1.0F, TEXT_79, TEXT_80, count6);
         }

         RenderContext.drawRoundedRect(var4 + TEXT_81, this.value2 + TEXT_82, TEXT_83, TEXT_84, TEXT_85, count2);
         RenderContext.drawRoundedRect(var4 + TEXT_86, this.value2 + TEXT_87, TEXT_88, TEXT_89, TEXT_90, TEXT_91, count3);
         drawIcon(var4 + TEXT_92, this.value2 + TEXT_93, TEXT_94, TEXT_95, count5, identifier7);
      }

      public SwingPreset capturePreset(String var1) {
         return new SwingPreset(
            var1,
            this.swingAnimations.sliderSetting.getValue(),
            this.swingAnimations.sliderSetting2.getValue(),
            this.swingAnimations.sliderSetting3.getValue(),
            this.swingAnimations.sliderSetting4.getValue(),
            this.swingAnimations.sliderSetting5.getValue(),
            this.swingAnimations.sliderSetting6.getValue(),
            this.swingAnimations.sliderSetting7.getValue(),
            this.swingAnimations.sliderSetting8.getValue(),
            this.swingAnimations.sliderSetting9.getValue(),
            this.swingAnimations.sliderSetting10.getValue(),
            this.swingAnimations.sliderSetting11.getValue(),
            this.swingAnimations.sliderSetting12.getValue(),
            this.swingAnimations.sliderSetting13.getValue(),
            this.swingAnimations.sliderSetting14.getValue(),
            this.swingAnimations.sliderSetting15.getValue(),
            this.swingAnimations.sliderSetting16.getValue(),
            this.swingAnimations.customBack.getValue(),
            this.swingAnimations.sliderSetting17.getValue()
         );
      }

      public boolean mouseReleased(MouseButtonEvent var1) {
         this.count7 = 0;
         this.swingTransformType = SwingTransformType.NONE;
         return true;
      }

      public static void drawIcon(float var0, float var1, float var2, float var3, int var4, Identifier var5) {
         RenderContext.drawTexturedRect(var0, var1, var2, var3, 0.0F, var4, var5);
      }

      public boolean keyPressed(KeyEvent var1) {
         if (this.enabled && var1.key() == 259 && !this.text.isEmpty()) {
            int var2 = this.text.offsetByCodePoints(this.text.length(), -1);
            this.text = this.text.substring(0, var2);
            return true;
         }

         if (!this.enabled || var1.key() != 257 && var1.key() != 335) {
            if (var1.key() != 256) {
               return super.keyPressed(var1);
            } else if (this.enabled) {
               this.enabled = false;
               return true;
            } else {
               this.onClose();
               return true;
            }
         } else {
            this.createPreset();
            this.enabled = false;
            return true;
         }
      }

      public void drawMain(float var1, float var2, float var3) {
         float var4 = this.mainX() + var3;
         RenderContext.drawText(Fonts.getMediumFontPacket(), MAIN, var4 + TEXT_124, this.value2 + TEXT_125, 17, count4);
         RenderContext.drawText(
            Fonts.getRegularFont(), Translator.translate(TAYMING_ATAKI_PERETASKIVAY), var4 + TEXT_126, this.value2 + TEXT_127, 10, count5
         );
         RenderContext.drawRoundedRect(var4 + TEXT_128, this.value2 + TEXT_129, TEXT_130, TEXT_131, TEXT_132, count2);
         RenderContext.drawRoundedRect(var4 + TEXT_133, this.value2 + TEXT_134, TEXT_135, TEXT_136, TEXT_137, TEXT_138, count3);
         RenderContext.drawRoundedRect(var4 + TEXT_139, this.value2 + TEXT_140, TEXT_141, TEXT_142, 1.0F, TEXT_143, count3);
         this.drawBezier(var4 + TEXT_144, this.value2 + TEXT_145, TEXT_146, TEXT_147);
         RenderContext.drawText(
            Fonts.getRegularFont(), Translator.translate(PLAVNYY_VOZVRAT_BACK), var4 + TEXT_148, this.value2 + TEXT_149, 12, count4
         );
         this.animation4.setTargetValue(this.swingAnimations.customBack.getValue() ? 1.0F : 0.0F);
         this.drawSwitch(var4 + TEXT_150, this.value2 + TEXT_151, this.animation4.getValue());
         int var5 = ColorHelper.lerpColor(count5, count4, this.animation4.getValue());
         RenderContext.drawText(Fonts.getRegularFont(), Translator.translate(SPEED_VOZRATA), var4 + TEXT_152, this.value2 + TEXT_153, 11, var5);
         String var6 = String.valueOf(this.swingAnimations.sliderSetting17.getValue().intValue());
         RenderContext.drawText(
            Fonts.getRegularFont(),
            var6,
            var4 + TEXT_154 - RenderContext.measureTextWidth(Fonts.getRegularFont(), var6, 11),
            this.value2 + TEXT_155,
            11,
            var5
         );
         float var7 = var4 + TEXT_156;
         float var8 = this.value2 + TEXT_157;
         RenderContext.drawRoundedRect(
            var7,
            var8,
            TEXT_158,
            TEXT_159,
            2.0F,
            ColorHelper.lerpColor(
               ColorHelper.withAlpha(count5, TEXT_160), ColorHelper.withAlpha(count6, TEXT_161), this.animation4.getValue()
            )
         );
         float var9 = (this.swingAnimations.sliderSetting17.getValue() - 1.0F) / TEXT_162;
         RenderContext.drawRoundedRect(var7, var8, TEXT_163 * var9, TEXT_164, TEXT_165, ColorHelper.lerpColor(count5, count6, this.animation4.getValue()));
         RenderContext.drawRoundedRect(var7 + TEXT_166 * var9 - TEXT_167, var8 - TEXT_168, TEXT_169, TEXT_170, TEXT_171, var5);
      }

      public boolean isPauseScreen() {
         return false;
      }

      public void drawEditorTab(SwingAnimationPhase var1, float var2, float var3, float var4, float var5, float var6) {
         boolean var7 = this.swingAnimationPhase == var1;
         boolean var8 = inside(var5, var6, var2, var3, var4, TEXT_234);
         RenderContext.drawRoundedRect(var2, var3, var4, TEXT_235, TEXT_236, var8 ? ColorHelper.withAlpha(count4, TEXT_237) : count2);
         RenderContext.drawRoundedRect(var2, var3, var4, TEXT_238, TEXT_239, TEXT_240, var7 ? count6 : count3);
         int var9 = var7 ? count4 : count5;
         Identifier var10 = var1 == SwingAnimationPhase.START ? identifier4 : (var1 == SwingAnimationPhase.END ? identifier5 : identifier6);
         float var11 = var1 == SwingAnimationPhase.PREVIEW ? TEXT_241 : TEXT_242;
         drawIcon(var2 + TEXT_243, var3 + (TEXT_244 - var11) * TEXT_245, TEXT_246, var11, var9, var10);
         RenderContext.drawText(Fonts.getRegularFont(), var1.text, var2 + TEXT_247, var3 + TEXT_248, 11, var9);
      }

      public boolean shiftDown() {
         long var1 = this.minecraft.getWindow().handle();
         return GLFW.glfwGetKey(var1, 340) == 1 || GLFW.glfwGetKey(var1, 344) == 1;
      }

      public void applyPresetValues(SwingPreset var1) {
         set(this.swingAnimations.sliderSetting, var1.startX());
         set(this.swingAnimations.sliderSetting2, var1.startY());
         set(this.swingAnimations.sliderSetting3, var1.startZ());
         set(this.swingAnimations.sliderSetting4, var1.startPitch());
         set(this.swingAnimations.sliderSetting5, var1.startYaw());
         set(this.swingAnimations.sliderSetting6, var1.startRoll());
         set(this.swingAnimations.sliderSetting7, var1.endX());
         set(this.swingAnimations.sliderSetting8, var1.endY());
         set(this.swingAnimations.sliderSetting9, var1.endZ());
         set(this.swingAnimations.sliderSetting10, var1.endPitch());
         set(this.swingAnimations.sliderSetting11, var1.endYaw());
         set(this.swingAnimations.sliderSetting12, var1.endRoll());
         set(this.swingAnimations.sliderSetting13, var1.curve1X());
         set(this.swingAnimations.sliderSetting14, var1.curve1Y());
         set(this.swingAnimations.sliderSetting15, var1.curve2X());
         set(this.swingAnimations.sliderSetting16, var1.curve2Y());
         this.swingAnimations.customBack.setValue(var1.back());
         set(this.swingAnimations.sliderSetting17, var1.backSpeed());
      }

      public boolean editorClicked(float var1, float var2, int var3) {
         float var4 = this.editorX();
         float var5 = this.value2 + TEXT_335;
         if (var3 == 0) {
            if (inside(var1, var2, var4 + TEXT_336, var5, TEXT_337, TEXT_338)) {
               this.selectEditorTab(SwingAnimationPhase.START);
            } else if (inside(var1, var2, var4 + TEXT_339, var5, TEXT_340, TEXT_341)) {
               this.selectEditorTab(SwingAnimationPhase.END);
            } else if (inside(var1, var2, var4 + TEXT_342, var5, TEXT_343, TEXT_344)) {
               this.selectEditorTab(SwingAnimationPhase.PREVIEW);
            } else if (this.swingAnimationPhase != SwingAnimationPhase.PREVIEW && inside(var1, var2, var4 + TEXT_345, this.value2 + TEXT_346, TEXT_347, TEXT_348)
               )
             {
               this.copyStartToEnd();
            } else if (this.swingAnimationPhase != SwingAnimationPhase.PREVIEW && inside(var1, var2, var4 + TEXT_349, this.value2 + TEXT_350, TEXT_351, TEXT_352)
               )
             {
               SwingPose var6 = this.currentTransform();
               float var7 = var4 + TEXT_353 + var6.x * TEXT_354;
               float var8 = this.value2 + TEXT_355 - var6.y * TEXT_356;
               SwingTransformType var9 = this.hitRotationRing(var1, var2, var7, var8);
               if (var9 != SwingTransformType.NONE) {
                  this.beginSwordControl(var9, var1, var2, var7, var8);
               } else if (distance(var1, var2, var7, var8) <= TEXT_357) {
                  this.beginSwordControl(SwingTransformType.MOVE, var1, var2, var7, var8);
               }
            }
         }

         return true;
      }

      protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
      }

      public SliderSetting zSetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting3 : this.swingAnimations.sliderSetting9;
      }

      public void drawWindow(float var1, float var2, float var3, float var4) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getGlow().getValue()) {
            RenderContext.drawRoundedRect5(var1, var2, var3, var4, TEXT_38, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW));
         }

         RenderContext.drawRoundedRectColored(var1, var2, var3, var4, TEXT_39, TEXT_40, ColorHelper.packArgb(255, 255, 255, TEXT_41));
         RenderContext.drawRoundedRect(var1, var2, var3, var4, TEXT_42, count);
      }

      public void storePresets() {
         this.swingAnimations.customPresetData.setValue(gson.toJson(this.swingPresetList));
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getSwingAnimationConfig().save();
      }

      public void updateSwordControl(float var1, float var2) {
         float var3 = var1 - this.value6;
         float var4 = var2 - this.value7;
         switch (this.swingTransformType) {
            case MOVE:
               this.xSetting().setValue2(this.value8 + var3 / TEXT_358);
               this.ySetting().setValue2(this.value9 - var4 / TEXT_359);
               break;
            case ROTATE_X:
            case ROTATE_Y:
            case ROTATE_Z:
               float var5 = this.rotationAngle(this.swingTransformType, var1, var2, this.value11, this.value12);
               float var6 = var5 - this.value10;

               while (var6 > amount) {
                  var6 -= value14;
               }

               while (var6 < amount2) {
                  var6 += value15;
               }

               float var7 = this.wrapAngle(this.value8 + (float)Math.toDegrees(var6));
               if (this.swingTransformType == SwingTransformType.ROTATE_X) {
                  this.pitchSetting().setValue2(var7);
               } else if (this.swingTransformType == SwingTransformType.ROTATE_Y) {
                  this.yawSetting().setValue2(var7);
               } else {
                  this.rollSetting().setValue2(var7);
               }
         }
      }

      public void drawBezier(float var1, float var2, float var3, float var4) {
         this.drawHandleLine(var1, var2 + var4, var1 + this.swingAnimations.sliderSetting13.getValue() * var3, var2 + (1.0F - this.swingAnimations.sliderSetting14.getValue()) * var4);
         this.drawHandleLine(var1 + var3, var2, var1 + this.swingAnimations.sliderSetting15.getValue() * var3, var2 + (1.0F - this.swingAnimations.sliderSetting16.getValue()) * var4);

         for (int var5 = 0; var5 <= 256; var5++) {
            float var6 = var5 / TEXT_172;
            float var7 = SwingAnimations.cubicBezier(var6, 0.0F, this.swingAnimations.sliderSetting13.getValue(), this.swingAnimations.sliderSetting15.getValue(), 1.0F);
            float var8 = SwingAnimations.cubicBezier(var6, 0.0F, this.swingAnimations.sliderSetting14.getValue(), this.swingAnimations.sliderSetting16.getValue(), 1.0F);
            RenderContext.drawRoundedRect(var1 + var7 * var3 - 1.0F, var2 + (1.0F - var8) * var4 - 1.0F, 2.0F, 2.0F, 1.0F, count4);
         }

         RenderContext.drawRoundedRect(var1 - 2.0F, var2 + var4 - 2.0F, TEXT_173, TEXT_174, 2.0F, count5);
         RenderContext.drawRoundedRect(var1 + var3 - 2.0F, var2 - 2.0F, TEXT_175, TEXT_176, 2.0F, count5);
         this.drawCurvePoint(var1 + this.swingAnimations.sliderSetting13.getValue() * var3, var2 + (1.0F - this.swingAnimations.sliderSetting14.getValue()) * var4);
         this.drawCurvePoint(var1 + this.swingAnimations.sliderSetting15.getValue() * var3, var2 + (1.0F - this.swingAnimations.sliderSetting16.getValue()) * var4);
      }

      public float wrapAngle(float var1) {
         while (var1 > TEXT_366) {
            var1 -= TEXT_367;
         }

         while (var1 < TEXT_368) {
            var1 += TEXT_369;
         }

         return var1;
      }

      public boolean presetsClicked(float var1, float var2, int var3) {
         if (var3 != 0 && var3 != 1) {
            return true;
         }

         for (int var4 = 0; var4 < this.swingPresetList.size(); var4++) {
            float var5 = this.value2 + TEXT_300 + var4 * 40 - this.animation3.getValue();
            if (inside(var1, var2, this.value, this.value2 + TEXT_301, TEXT_302, TEXT_303)
               && inside(var1, var2, this.value + TEXT_304, var5, TEXT_305, TEXT_306)) {
               if (var3 == 1) {
                  this.deletePreset(var4);
                  this.enabled = false;
                  return true;
               }

               if (inside(var1, var2, this.value + TEXT_307, var5 + TEXT_308, TEXT_309, TEXT_310)) {
                  if (Math.round(this.swingAnimations.sliderSetting18.getValue()) == var4) {
                     this.savePreset(var4);
                  } else {
                     this.selectPreset(var4);
                  }
               } else {
                  this.selectPreset(var4);
               }

               this.enabled = false;
               return true;
            }
         }

         if (var3 != 0) {
            return true;
         }

         if (inside(var1, var2, this.value + TEXT_311, this.value2 + TEXT_312, TEXT_313, TEXT_314)) {
            this.enabled = true;
            return true;
         }

         if (inside(var1, var2, this.value + TEXT_315, this.value2 + TEXT_316, TEXT_317, TEXT_318)) {
            this.createPreset();
            this.enabled = false;
         }

         return true;
      }

      public SwingPose currentTransform() {
         if (this.swingAnimationPhase == SwingAnimationPhase.START) {
            return this.readTransform(true);
         }

         if (this.swingAnimationPhase == SwingAnimationPhase.END) {
            return this.readTransform(false);
         }

         float var1 = (float)(System.nanoTime() % TEXT_249) / value13;
         float var2 = this.swingAnimations.computeSwing(var1);
         return SwingPose.lerp(this.readTransform(true), this.readTransform(false), var2);
      }

      public void copyStartToEnd() {
         set(this.swingAnimations.sliderSetting7, this.swingAnimations.sliderSetting.getValue());
         set(this.swingAnimations.sliderSetting8, this.swingAnimations.sliderSetting2.getValue());
         set(this.swingAnimations.sliderSetting9, this.swingAnimations.sliderSetting3.getValue());
         set(this.swingAnimations.sliderSetting10, this.swingAnimations.sliderSetting4.getValue());
         set(this.swingAnimations.sliderSetting11, this.swingAnimations.sliderSetting5.getValue());
         set(this.swingAnimations.sliderSetting12, this.swingAnimations.sliderSetting6.getValue());
         this.selectEditorTab(SwingAnimationPhase.END);
      }

      public void drawAxisBadge(String var1, float var2, float var3, int var4, boolean var5) {
         float var6 = var5 ? TEXT_277 : TEXT_278;
         RenderContext.drawRoundedRect(var2 - TEXT_279, var3 - TEXT_280, TEXT_281, TEXT_282, TEXT_283, ColorHelper.withAlpha(count, TEXT_284));
         float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, (int)var6);
         RenderContext.drawText(Fonts.getMediumFontPacket(), var1, var2 - var7 * TEXT_285, var3 - TEXT_286, (int)var6, var4);
      }

      public float editorX() {
         return this.mainX() + TEXT_45 + TEXT_46;
      }

      public void clearFocus() {
      }

      public void drawPresetRow(int var1, String var2, float var3, float var4, float var5, float var6) {
         boolean var7 = inside(var5, var6, var3, var4, TEXT_96, TEXT_97);
         this.animationList.get(var1).setTargetValue(var7 ? 1.0F : 0.0F);
         boolean var8 = Math.round(this.swingAnimations.sliderSetting18.getValue()) == var1;
         this.animationList2.get(var1).setTargetValue(var8 ? 1.0F : 0.0F);
         float var9 = this.animationList.get(var1).getValue();
         float var10 = this.animationList2.get(var1).getValue();
         int var11 = ColorHelper.lerpColor(count2, ColorHelper.withAlpha(count6, TEXT_98), var10);
         RenderContext.drawRoundedRect(
            var3, var4, TEXT_99, TEXT_100, TEXT_101, ColorHelper.lerpColor(var11, ColorHelper.withAlpha(count4, TEXT_102), var9)
         );
         RenderContext.drawRoundedRect(
            var3, var4, TEXT_103, TEXT_104, TEXT_105, TEXT_106, ColorHelper.lerpColor(count3, count6, Math.max(var10 * TEXT_107, var9 * TEXT_108))
         );
         int var12 = ColorHelper.lerpColor(count5, count4, var10);
         RenderContext.drawText(Fonts.getRegularFont(), var2, var3 + TEXT_109, var4 + TEXT_110, 13, var12);
         float var13 = var3 + TEXT_111;
         if (!var8) {
            RenderContext.drawRoundedRect(var13, var4 + TEXT_112, TEXT_113, TEXT_114, TEXT_115, count6);
         } else {
            RenderContext.drawRoundedRect(var13, var4 + TEXT_116, TEXT_117, TEXT_118, TEXT_119, TEXT_120, count6);
         }

         String var14 = var8 ? SAVE : LOAD;
         float var15 = RenderContext.measureTextWidth(Fonts.getRegularFont(), var14, 10);
         RenderContext.drawText(Fonts.getRegularFont(), var14, var13 + (TEXT_121 - var15) * TEXT_122, var4 + TEXT_123, 10, count4);
      }

      public void createPreset() {
         String var1 = this.text.trim();
         if (!var1.isEmpty()) {
            this.swingPresetList.add(this.capturePreset(var1));
            this.animationList.add(new CategoryAnimation(0.0F, TEXT_424, EasingCurves.doubleTransform6));
            this.animationList2.add(new CategoryAnimation(0.0F, TEXT_425, EasingCurves.doubleTransform6));
            int var2 = this.swingPresetList.size() - 1;
            this.swingAnimations.sliderSetting18.setValue2(var2);
            this.text = "";
            this.value5 = Math.max(0, this.swingPresetList.size() * 40 - 193);
            this.storePresets();
            this.animation2.snapTo(0.0F);
         }
      }

      public static boolean inside(float var0, float var1, float var2, float var3, float var4, float var5) {
         return var0 >= var2 && var1 >= var3 && var0 <= var2 + var4 && var1 <= var3 + var5;
      }

      public SliderSetting rollSetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting6 : this.swingAnimations.sliderSetting12;
      }

      public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
         RenderContext.setMatrix(new Matrix4f());
         RenderContext.disable();
         this.animation.setTargetValue(1.0F);
         this.animation2.setTargetValue(1.0F);
         this.syncTheme();
         Vector2f var5 = WorldToScreen.toGuiCoords(var2, var3);
         this.value3 = var5.x;
         this.value4 = var5.y;
         float var6 = this.minecraft.getWindow().getScreenWidth();
         float var7 = this.minecraft.getWindow().getScreenHeight();
         this.value = (var6 - TEXT_15) * TEXT_16;
         this.value2 = (var7 - TEXT_17) * TEXT_18 + (1.0F - this.animation.getValue()) * TEXT_19;
         RenderContext.setValue(TEXT_20 * this.animation.getValue());
         float var8 = this.mainX();
         float var9 = this.editorX();
         this.drawWindow(this.value, this.value2, TEXT_21, TEXT_22);
         this.drawWindow(var8, this.value2, TEXT_23, TEXT_24);
         this.drawWindow(var9, this.value2, TEXT_25, TEXT_26);
         float var10 = (1.0F - this.animation2.getValue()) * TEXT_27;
         RenderContext.pushClipRect(this.value, this.value2, TEXT_28, TEXT_29);
         this.drawPresets(var5.x, var5.y, 0.0F);
         RenderContext.popState();
         RenderContext.pushClipRect(var8, this.value2, TEXT_30, TEXT_31);
         this.drawMain(var5.x, var5.y, 0.0F);
         RenderContext.popState();
         RenderContext.pushClipRect(var9, this.value2, TEXT_32, TEXT_33);
         RenderContext.setValue(TEXT_34 * this.animation.getValue() * this.animation2.getValue());
         this.drawEditor(var5.x, var5.y, var10);
         RenderContext.popState();
         RenderContext.setValue(TEXT_35 * this.animation.getValue());
         RenderContext.resetValue();
      }

      public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
         Vector2f var6 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
         if (this.swingTransformType != SwingTransformType.NONE) {
            this.updateSwordControl(var6.x, var6.y);
            return true;
         }

         if (this.count7 != 0) {
            float var7 = Math.clamp((var6.x - (this.mainX() + TEXT_370)) / TEXT_371, 0.0F, 1.0F);
            float var8 = Math.clamp(1.0F - (var6.y - (this.value2 + TEXT_372)) / TEXT_373, 0.0F, 1.0F);
            if (this.count7 == 1) {
               this.swingAnimations.sliderSetting13.setValue2(Math.min(var7, this.swingAnimations.sliderSetting15.getValue() - TEXT_374));
               this.swingAnimations.sliderSetting14.setValue2(var8);
            } else {
               this.swingAnimations.sliderSetting15.setValue2(Math.max(var7, this.swingAnimations.sliderSetting13.getValue() + TEXT_375));
               this.swingAnimations.sliderSetting16.setValue2(var8);
            }

            return true;
         } else if (this.swingAnimations.customBack.getValue() && inside(var6.x, var6.y, this.mainX() + TEXT_376, this.value2 + TEXT_377, TEXT_378, TEXT_379)) {
            this.updateBackSpeed(var6.x);
            return true;
         } else {
            return true;
         }
      }

      public void loadPresets() {
         String var1 = this.swingAnimations.customPresetData.getValue();
         boolean var2 = false;
         if (!var1.isBlank()) {
            try {
               SwingPreset[] var3 = (SwingPreset[])gson.fromJson(var1, SwingPreset[].class);
               if (var3 != null) {
                  var2 = true;

                  for (SwingPreset var7 : var3) {
                     if (var7 != null && var7.name() != null) {
                        this.swingPresetList.add(var7);
                     }
                  }
               }
            } catch (RuntimeException var8) {
               this.swingPresetList.clear();
            }
         }

         if (!var2 && this.swingPresetList.isEmpty()) {
            this.swingPresetList
               .add(
                  new SwingPreset(
                     SMOOTH,
                     0.0F,
                     0.0F,
                     0.0F,
                     TEXT_394,
                     TEXT_395,
                     0.0F,
                     TEXT_396,
                     TEXT_397,
                     TEXT_398,
                     TEXT_399,
                     TEXT_400,
                     TEXT_401,
                     TEXT_402,
                     TEXT_403,
                     TEXT_404,
                     TEXT_405,
                     true,
                     TEXT_406
                  )
               );
            this.swingPresetList
               .add(
                  new SwingPreset(
                     DOWN,
                     0.0F,
                     TEXT_407,
                     TEXT_408,
                     TEXT_409,
                     TEXT_410,
                     TEXT_411,
                     TEXT_412,
                     TEXT_413,
                     TEXT_414,
                     TEXT_415,
                     TEXT_416,
                     TEXT_417,
                     TEXT_418,
                     TEXT_419,
                     TEXT_420,
                     1.0F,
                     true,
                     TEXT_421
                  )
               );
         }
      }

      public float mainX() {
         return this.value + TEXT_43 + TEXT_44;
      }

      public void drawEditor(float var1, float var2, float var3) {
         float var4 = this.editorX() + var3;
         RenderContext.drawText(Fonts.getMediumFontPacket(), EDITOR, var4 + TEXT_187, this.value2 + TEXT_188, 17, count4);
         float var5 = this.value2 + TEXT_189;
         this.drawEditorTab(SwingAnimationPhase.START, var4 + TEXT_190, var5, TEXT_191, var1, var2);
         this.drawEditorTab(SwingAnimationPhase.END, var4 + TEXT_192, var5, TEXT_193, var1, var2);
         this.drawEditorTab(SwingAnimationPhase.PREVIEW, var4 + TEXT_194, var5, TEXT_195, var1, var2);
         RenderContext.drawRoundedRect(var4 + TEXT_196, this.value2 + TEXT_197, TEXT_198, TEXT_199, TEXT_200, count2);
         RenderContext.drawRoundedRect(var4 + TEXT_201, this.value2 + TEXT_202, TEXT_203, TEXT_204, TEXT_205, TEXT_206, count3);
         SwingPose var6 = this.currentTransform();
         RenderContext.pushClipRect(var4 + TEXT_207, this.value2 + TEXT_208, TEXT_209, TEXT_210);
         this.drawSword(var4 + TEXT_211, this.value2 + TEXT_212, var6);
         if (this.swingAnimationPhase != SwingAnimationPhase.PREVIEW) {
            float var7 = var4 + TEXT_213 + var6.x * TEXT_214;
            float var8 = this.value2 + TEXT_215 - var6.y * TEXT_216;
            this.drawSwordControl(var7, var8, var1, var2);
         }

         RenderContext.popState();
         if (this.swingAnimationPhase == SwingAnimationPhase.PREVIEW) {
            String var13 = SELECT_START_END;
            float var15 = RenderContext.measureTextWidth(Fonts.getRegularFont(), var13, 9);
            RenderContext.drawText(Fonts.getRegularFont(), var13, var4 + TEXT_217 - var15 * TEXT_218, this.value2 + TEXT_219, 9, count5);
         } else {
            float var14 = var4 + TEXT_220;
            float var16 = this.value2 + TEXT_221;
            float var9 = TEXT_222;
            boolean var10 = inside(var1, var2, var14, var16, var9, TEXT_223);
            RenderContext.drawRoundedRect(var14, var16, var9, TEXT_224, TEXT_225, var10 ? ColorHelper.withAlpha(count6, TEXT_226) : count2);
            RenderContext.drawRoundedRect(var14, var16, var9, TEXT_227, TEXT_228, TEXT_229, var10 ? ColorHelper.withAlpha(count6, TEXT_230) : count3);
            String var11 = COPY_START_END;
            float var12 = RenderContext.measureTextWidth(Fonts.getRegularFont(), var11, 10);
            RenderContext.drawText(
               Fonts.getRegularFont(),
               var11,
               var14 + (var9 - var12) * TEXT_231,
               var16 + TEXT_232,
               10,
               var10 ? count4 : ColorHelper.withAlpha(count4, TEXT_233)
            );
         }
      }

      public void syncTheme() {
         count = ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND);
         count2 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND_TWO), TEXT_36);
         count2 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND_TWO), 0.0F);
         count3 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.OUTLINE), TEXT_37);
         count4 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
         count5 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT);
         count6 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      }

      public void drawRotationRing(float var1, float var2, float var3, float var4, int var5, boolean var6) {
         float var7 = Math.max(var3, var4);
         float var8 = this.minecraft.getWindow().getScreenWidth();
         float var9 = this.minecraft.getWindow().getScreenHeight();
         float var10 = TEXT_272 + var1 * 2.0F / var8;
         float var11 = 1.0F - var2 * 2.0F / var9;
         Matrix4f var12 = new Matrix4f(RenderContext.getMatrix());
         Matrix4f var13 = new Matrix4f().translate(var10, var11, 0.0F).scale(var3 / var7, var4 / var7, 1.0F).translate(-var10, -var11, 0.0F);
         RenderContext.setMatrix(var13);
         RenderContext.drawRoundedRect(
            var1 - var7, var2 - var7, var7 * 2.0F, var7 * 2.0F, var6 ? TEXT_273 : TEXT_274, var7, ColorHelper.withAlpha(var5, var6 ? TEXT_275 : TEXT_276)
         );
         RenderContext.setMatrix(var12);
      }

      public boolean mainClicked(float var1, float var2, int var3) {
         if (var3 != 0) {
            return true;
         }

         float var4 = this.mainX();
         float var5 = var4 + TEXT_319;
         float var6 = this.value2 + TEXT_320;
         float var7 = var5 + this.swingAnimations.sliderSetting13.getValue() * TEXT_321;
         float var8 = var6 + (1.0F - this.swingAnimations.sliderSetting14.getValue()) * TEXT_322;
         float var9 = var5 + this.swingAnimations.sliderSetting15.getValue() * TEXT_323;
         float var10 = var6 + (1.0F - this.swingAnimations.sliderSetting16.getValue()) * TEXT_324;
         if (distance(var1, var2, var7, var8) <= TEXT_325) {
            this.count7 = 1;
         } else if (distance(var1, var2, var9, var10) <= TEXT_326) {
            this.count7 = 2;
         } else if (inside(var1, var2, var4 + TEXT_327, this.value2 + TEXT_328, TEXT_329, TEXT_330)) {
            this.swingAnimations.customBack.setValue(!this.swingAnimations.customBack.getValue());
         } else if (this.swingAnimations.customBack.getValue() && inside(var1, var2, var4 + TEXT_331, this.value2 + TEXT_332, TEXT_333, TEXT_334)) {
            this.updateBackSpeed(var1);
         }

         return true;
      }

      public SliderSetting xSetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting : this.swingAnimations.sliderSetting7;
      }

      public void deletePreset(int var1) {
         if (var1 >= 0 && var1 < this.swingPresetList.size()) {
            int var2 = Math.round(this.swingAnimations.sliderSetting18.getValue());
            this.swingPresetList.remove(var1);
            this.animationList.remove(var1);
            this.animationList2.remove(var1);
            if (this.swingPresetList.isEmpty()) {
               this.swingAnimations.sliderSetting18.setValue2(0.0F);
            } else {
               int var3 = var2 > var1 ? var2 - 1 : Math.min(var2, this.swingPresetList.size() - 1);
               this.swingAnimations.sliderSetting18.setValue2(var3);
               if (var2 == var1) {
                  this.applyPresetValues(this.swingPresetList.get(var3));
               }
            }

            float var4 = Math.max(0, this.swingPresetList.size() * 40 - 193);
            this.value5 = Math.clamp(this.value5, 0.0F, var4);
            this.storePresets();
            this.animation2.snapTo(TEXT_423);
         }
      }

      public void drawCurvePoint(float var1, float var2) {
         RenderContext.drawRoundedRect(var1 - TEXT_182, var2 - TEXT_183, TEXT_184, TEXT_185, TEXT_186, count4);
      }

      public void drawSword(float var1, float var2, SwingPose var3) {
         float var4 = var1 + var3.x * TEXT_250;
         float var5 = var2 - var3.y * TEXT_251;
         float var6 = Math.clamp(1.0F / (1.0F - var3.z * TEXT_252), TEXT_253, TEXT_254);
         float var7 = TEXT_255 * var6;
         RenderContext.renderItem(
            Items.DIAMOND_SWORD.getDefaultInstance(), var4 - var7 * TEXT_256, var5 - var7 * TEXT_257, var7 / TEXT_258, var3.pitch, var3.yaw, var3.roll
         );
      }

      public void drawHandleLine(float var1, float var2, float var3, float var4) {
         for (int var5 = 0; var5 <= 20; var5++) {
            float var6 = var5 / TEXT_177;
            RenderContext.drawRoundedRect(
               Mth.lerp(var6, var1, var3) - TEXT_178, Mth.lerp(var6, var2, var4) - TEXT_179, 1.0F, 1.0F, TEXT_180, ColorHelper.withAlpha(count5, TEXT_181)
            );
         }
      }

      public SwingConfigScreen(SwingAnimations var1, Screen var2) {
         super(Component.literal(CUSTOM_SWING));
         this.animation = new CategoryAnimation(0.0F, TEXT_9, EasingCurves.doubleTransform6);
         this.animation2 = new CategoryAnimation(0.0F, TEXT_10, EasingCurves.doubleTransform6);
         this.animation3 = new CategoryAnimation(0.0F, TEXT_11, EasingCurves.doubleTransform6);
         this.swingPresetList = new ArrayList<>();
         this.animationList = new ArrayList<>();
         this.animationList2 = new ArrayList<>();
         this.swingAnimationPhase = SwingAnimationPhase.START;
         this.swingTransformType = SwingTransformType.NONE;
         this.text = "";
         this.swingAnimations = var1;
         this.screen = var2;
         this.animation4 = new CategoryAnimation(var1.customBack.getValue() ? 1.0F : 0.0F, TEXT_12, EasingCurves.doubleTransform6);
         this.loadPresets();
         int var3 = this.swingPresetList.isEmpty() ? 0 : Math.clamp(Math.round(var1.sliderSetting18.getValue()), 0, this.swingPresetList.size() - 1);
         var1.sliderSetting18.setValue2(var3);

         for (int var4 = 0; var4 < this.swingPresetList.size(); var4++) {
            this.animationList.add(new CategoryAnimation(0.0F, TEXT_13, EasingCurves.doubleTransform6));
            this.animationList2.add(new CategoryAnimation(var4 == var3 ? 1.0F : 0.0F, TEXT_14, EasingCurves.doubleTransform6));
         }
      }

      public void savePreset(int var1) {
         if (var1 >= 0 && var1 < this.swingPresetList.size()) {
            SwingPreset var2 = this.swingPresetList.get(var1);
            this.swingPresetList.set(var1, this.capturePreset(var2.name()));
            this.storePresets();
            this.animationList2.get(var1).snapTo(TEXT_422);
         }
      }

      public void removed() {
         this.storePresets();
         super.removed();
      }

      public void updateBackSpeed(float var1) {
         float var2 = 1.0F + Math.clamp((var1 - (this.mainX() + TEXT_390)) / TEXT_391, 0.0F, 1.0F) * TEXT_392;
         this.swingAnimations.sliderSetting17.setValue2(var2);
      }

      public SwingTransformType hitRotationRing(float var1, float var2, float var3, float var4) {
         float var5 = this.ellipseDistance(var1 - var3, var2 - var4, TEXT_287, TEXT_288);
         float var6 = this.ellipseDistance(var1 - var3, var2 - var4, TEXT_289, TEXT_290);
         float var7 = this.ellipseDistance(var1 - var3, var2 - var4, TEXT_291, TEXT_292);
         float var8 = Math.min(var5, Math.min(var6, var7));
         if (var8 > TEXT_293) {
            return SwingTransformType.NONE;
         } else if (var8 == var5) {
            return SwingTransformType.ROTATE_X;
         } else {
            return var8 == var6 ? SwingTransformType.ROTATE_Y : SwingTransformType.ROTATE_Z;
         }
      }

      public float rotationAngle(SwingTransformType var1, float var2, float var3, float var4, float var5) {
         float var6 = var1 == SwingTransformType.ROTATE_X ? TEXT_360 : (var1 == SwingTransformType.ROTATE_Y ? TEXT_361 : TEXT_362);
         float var7 = var1 == SwingTransformType.ROTATE_X ? TEXT_363 : (var1 == SwingTransformType.ROTATE_Y ? TEXT_364 : TEXT_365);
         return (float)Math.atan2((var3 - var5) / var7, (var2 - var4) / var6);
      }

      public void beginSwordControl(SwingTransformType var1, float var2, float var3, float var4, float var5) {
         this.swingTransformType = var1;
         this.value6 = var2;
         this.value7 = var3;
         this.value11 = var4;
         this.value12 = var5;

         this.value8 = switch (var1) {
            case MOVE -> this.xSetting().getValue();
            case ROTATE_X -> this.pitchSetting().getValue();
            case ROTATE_Y -> this.yawSetting().getValue();
            case ROTATE_Z -> this.rollSetting().getValue();
            default -> 0.0F;
         };
         this.value9 = this.ySetting().getValue();
         this.value10 = this.rotationAngle(var1, var2, var3, var4, var5);
      }

      public void selectPreset(int var1) {
         if (var1 >= 0 && var1 < this.swingPresetList.size()) {
            this.swingAnimations.sliderSetting18.setValue2(var1);
            this.applyPresetValues(this.swingPresetList.get(var1));
            this.storePresets();
            this.animation2.snapTo(0.0F);
         }
      }

      public void drawSwitch(float var1, float var2, float var3) {
         RenderContext.drawRoundedRect(
            var1, var2, TEXT_426, TEXT_427, TEXT_428, ColorHelper.lerpColor(ColorHelper.withAlpha(count6, TEXT_429), count6, var3)
         );
         RenderContext.drawRoundedRect(var1 + Mth.lerpInt(var3, 2, 15), var2 + TEXT_430, TEXT_431, TEXT_432, TEXT_433, count4);
      }

      public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
         Vector2f var9 = WorldToScreen.toGuiCoords(var1, var3);
         if (inside(var9.x, var9.y, this.value, this.value2 + TEXT_380, TEXT_381, TEXT_382)) {
            float var10 = Math.max(0, this.swingPresetList.size() * 40 - 193);
            this.value5 = Math.clamp(this.value5 - (float)var7 * TEXT_383, 0.0F, var10);
            return true;
         }

         if (this.swingAnimationPhase != SwingAnimationPhase.PREVIEW
            && inside(var9.x, var9.y, this.editorX() + TEXT_384, this.value2 + TEXT_385, TEXT_386, TEXT_387)) {
            if (this.shiftDown()) {
               this.rollSetting().setValue2(this.rollSetting().getValue() + (float)var7 * TEXT_388);
            } else {
               this.zSetting().setValue2(this.zSetting().getValue() + (float)var7 * TEXT_389);
            }

            return true;
         } else {
            return true;
         }
      }

      public SliderSetting yawSetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting5 : this.swingAnimations.sliderSetting11;
      }

      public void selectEditorTab(SwingAnimationPhase var1) {
         if (this.swingAnimationPhase != var1) {
            this.swingAnimationPhase = var1;
            this.swingTransformType = SwingTransformType.NONE;
            this.animation2.snapTo(TEXT_393);
         }
      }

      public void drawSwordControl(float var1, float var2, float var3, float var4) {
         SwingTransformType var5 = this.swingTransformType == SwingTransformType.NONE
            ? this.hitRotationRing(var3, var4, var1, var2)
            : this.swingTransformType;
         int var6 = ColorHelper.packArgb(242, 104, 124, TEXT_259);
         int var7 = ColorHelper.packArgb(91, 210, 151, TEXT_260);
         int var8 = ColorHelper.packArgb(99, 158, 255, TEXT_261);
         this.drawRotationRing(var1, var2, TEXT_262, TEXT_263, var6, var5 == SwingTransformType.ROTATE_X);
         this.drawRotationRing(var1, var2, TEXT_264, TEXT_265, var7, var5 == SwingTransformType.ROTATE_Y);
         this.drawRotationRing(var1, var2, TEXT_266, TEXT_267, var8, var5 == SwingTransformType.ROTATE_Z);
         this.drawAxisBadge(X, var1, var2 - TEXT_268, var6, var5 == SwingTransformType.ROTATE_X);
         this.drawAxisBadge(Y, var1 + TEXT_269, var2, var7, var5 == SwingTransformType.ROTATE_Y);
         this.drawAxisBadge(Z, var1 - TEXT_270, var2 + TEXT_271, var8, var5 == SwingTransformType.ROTATE_Z);
      }

      public SliderSetting ySetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting2 : this.swingAnimations.sliderSetting8;
      }

      public static void set(SliderSetting var0, float var1) {
         var0.setValue2(var1);
      }

      public float ellipseDistance(float var1, float var2, float var3, float var4) {
         float var5 = (float)Math.sqrt(var1 * var1 / (var3 * var3) + var2 * var2 / (var4 * var4));
         return Math.abs(var5 - 1.0F) * Math.min(var3, var4);
      }

      public SwingPose readTransform(boolean var1) {
         return new SwingPose(
            (var1 ? this.swingAnimations.sliderSetting : this.swingAnimations.sliderSetting7).getValue(),
            (var1 ? this.swingAnimations.sliderSetting2 : this.swingAnimations.sliderSetting8).getValue(),
            (var1 ? this.swingAnimations.sliderSetting3 : this.swingAnimations.sliderSetting9).getValue(),
            (var1 ? this.swingAnimations.sliderSetting4 : this.swingAnimations.sliderSetting10).getValue(),
            (var1 ? this.swingAnimations.sliderSetting5 : this.swingAnimations.sliderSetting11).getValue(),
            (var1 ? this.swingAnimations.sliderSetting6 : this.swingAnimations.sliderSetting12).getValue()
         );
      }

      public static float distance(float var0, float var1, float var2, float var3) {
         float var4 = var0 - var2;
         float var5 = var1 - var3;
         return (float)Math.sqrt(var4 * var4 + var5 * var5);
      }

      public SliderSetting pitchSetting() {
         return this.swingAnimationPhase == SwingAnimationPhase.START ? this.swingAnimations.sliderSetting4 : this.swingAnimations.sliderSetting10;
      }

      public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
         Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
         if (inside(var3.x, var3.y, this.value, this.value2, TEXT_294, TEXT_295)) {
            return this.presetsClicked(var3.x, var3.y, var1.button());
         }

         if (inside(var3.x, var3.y, this.mainX(), this.value2, TEXT_296, TEXT_297)) {
            return this.mainClicked(var3.x, var3.y, var1.button());
         }

         if (inside(var3.x, var3.y, this.editorX(), this.value2, TEXT_298, TEXT_299)) {
            return this.editorClicked(var3.x, var3.y, var1.button());
         }

         this.enabled = false;
         return true;
      }

      public void onClose() {
         this.minecraft.gui.setScreen(this.screen);
      }

      public boolean charTyped(CharacterEvent var1) {
         if (this.enabled && this.text.length() < 18) {
            int var2 = var1.codepoint();
            if (!Character.isISOControl(var2)) {
               this.text = this.text + var1.codepointAsString();
            }

            return true;
         } else {
            return true;
         }
      }
   }
}
