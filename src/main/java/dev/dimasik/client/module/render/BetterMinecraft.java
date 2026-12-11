package dev.dimasik.client.module.render;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.NameTagRenderEvent;
import dev.dimasik.client.system.GameEvents;
import dev.dimasik.client.system.GameEventPhase;
import dev.dimasik.client.system.BlockAnimOrigin;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.ScoreboardHud;
import dev.dimasik.client.system.HudEditor;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ChatClickEvent;
import dev.dimasik.client.system.ChatScreenCloseEvent;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

public class BetterMinecraft extends Module {
   private final StringSetting animations;
   public final ItemListSetting chtoAnimirovat;
   private final SliderSetting speedAnimations;
   private final StringSetting elementyRendera;
   public final CheckboxSetting animationChankov;
   public final SliderSetting dlitelnostAnimationsChankov;
   public final MultiChoiceSetting directionChankov;
   public final MultiChoiceSetting interpolationChankov;
   public final BlockAnimOrigin blockAnimOrigin;
   private final StringSetting camera;
   public final CheckboxSetting svoyaCamera;
   private final SliderSetting distanceKamery;
   public final SliderSetting smeschenieKameryX;
   public final CheckboxSetting cameraThroughWalls;
   private final CheckboxSetting plavnayaCamera;
   private final SliderSetting speedPlavnostiKamery;
   private Entity entity;
   private long time;
   private float value;
   private Vec2 vec2;
   private Vec3 position;
   private boolean enabled4;
   public final ItemListSetting chtoIzmenyat;
   private final StringSetting hud;
   private final CheckboxSetting sdvigOtTaba;
   private final CheckboxSetting menyatPolozhenieScoreboard;
   private final EventListener<Render2DEvent.Render2DEventData> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private final EventListener<Render2DEvent.Render2DPointEvent> eventListener3;
   private final EventListener<NameTagRenderEvent> eventListener4;
   private final EventListener<ChatClickEvent> eventListener5;
   private final EventListener<ChatScreenCloseEvent> eventListener6;
   private final EventListener<GameEvents.BetterMinecraftStageUpdate> eventListener7;
   private final EventListener<GameEvents.StageVisibilityEvent> eventListener8;
   private final EventListener<Render2DEvent> eventListener9;
   private final EventListener<GameEvents.PerspectiveAnimationEvent> eventListener10;
   private final EventListener<GameEvents.BooleanQueryEvent> eventListener11;
   private final EventListener<GameEvents.BetterMinecraftToggleEvent> eventListener12;
   private static final float TEXT_110 = -0.1F;
   private static final float TEXT_210 = 1.1F;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation2;
   private boolean enabled22;
   private boolean enabled3;
   private static final String BETTER_MINECRAFT = "Better Minecraft";
   private static final String ULUCHSHAET_MAYNKRAFT = "Улучшает майнкрафт";
   private static final String ANIMATIONS = "Анимации";
   private static final String CHTO_ANIMIROVAT = "Что анимировать";
   private static final String LIST_IGROKOV = "Список игроков";
   private static final String INVENTORY = "Инвентарь";
   private static final String IZMENENIE_PERSPEKTIVY = "Изменение перспективы";
   private static final String SPEED_ANIMATIONS = "Скорость анимации";
   private static final float TEXT_310 = 0.2F;
   private static final float TEXT_410 = 0.08F;
   private static final float TEXT_5 = 0.45F;
   private static final float TEXT_6 = 0.01F;
   private static final String ELEMENTY_RENDERA = "Элементы рендера";
   private static final String ANIMATION_CHANKOV = "Анимация чанков";
   private static final String DLITELNOST_ANIMATIONS_CHANKOV = "Длительность анимации чанков";
   private static final float TEXT_7 = 1000.0F;
   private static final float TEXT_8 = 100.0F;
   private static final float TEXT_9 = 5000.0F;
   private static final float TEXT_10 = 100.0F;
   private static final String DIRECTION_CHANKOV = "Направление чанков";
   private static final String SNIZU = "Снизу";
   private static final String SVERKHU = "Сверху";
   private static final String OT_GORIZONTA = "От горизонта";
   private static final String OT_IGROKA = "От игрока";
   private static final String NAPRAVLENIYU = "По направлению";
   private static final String INTERPOLATION_CHANKOV = "Интерполяция чанков";
   private static final String LINEAR = "Linear";
   private static final String QUAD = "Quad";
   private static final String CUBIC = "Cubic";
   private static final String QUART = "Quart";
   private static final String QUINT = "Quint";
   private static final String EXPO = "Expo";
   private static final String SINE = "Sine";
   private static final String CIRC = "Circ";
   private static final String BACK = "Back";
   private static final String BOUNCE = "Bounce";
   private static final String ELASTIC = "Elastic";
   private static final String CAMERA = "Камера";
   private static final String SVOYA_CAMERA = "Своя камера";
   private static final String DISTANCE_KAMERY = "Дистанция камеры";
   private static final float TEXT_11 = 3.0F;
   private static final float TEXT_12 = 10.0F;
   private static final float TEXT_13 = 0.5F;
   private static final String SMESCHENIE_KAMERY_X = "Смещение камеры по X";
   private static final float TEXT_14 = -2.0F;
   private static final float TEXT_15 = 0.05F;
   private static final String CAMERA_THROUGH_WALLS = "Камера сквозь стены";
   private static final String PLAVNAYA_CAMERA = "Плавная камера";
   private static final String SPEED_PLAVNOSTI_KAMERY = "Скорость плавности камеры";
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 20.0F;
   private static final String CHTO_IZMENYAT = "Что изменять";
   private static final String KHOTBAR = "Хотбар";
   private static final String HUD = "HUD";
   private static final String SDVIG_OT_TABA = "Сдвиг от таба и боссбара";
   private static final String MENYAT_POLOZHENIE_SCOREBOARD = "Менять Положение ScoreBoard";
   private static final float TEXT_18 = 5.0F;
   private static final float TEXT_19 = 12.0F;
   private static final double amount = 1.0E9;
   private static final double TEXT_20 = 0.1;
   private static final double TEXT_21 = 256.0;
   private static final float TEXT_22 = 4.0F;
   private static final String INVENTORY2 = "Инвентарь";
   private static final String LIST_IGROKOV2 = "Список игроков";
   private static final float TEXT_23 = 0.001F;
   private static final float TEXT_24 = 0.001F;
   private static final float TEXT_25 = 1.1F;
   private static final String LIST_IGROKOV3 = "Список игроков";
   private static final float TEXT_26 = 0.001F;
   private static final String IZMENENIE_PERSPEKTIVY2 = "Изменение перспективы";
   private static final String KHOTBAR2 = "Хотбар";
   private static final float TEXT_27 = 182.0F;
   private static final float TEXT_28 = 364.0F;
   private static final float TEXT_29 = 44.0F;
   private static final float TEXT_30 = 12.0F;
   private static final float TEXT_31 = 364.0F;
   private static final float TEXT_32 = 44.0F;
   private static final float TEXT_33 = 24.0F;
   private static final float TEXT_34 = 6.0F;
   private static final float TEXT_35 = 182.0F;
   private static final float TEXT_36 = 3.0F;
   private static final float TEXT_37 = 3.0F;
   private static final float TEXT_38 = 38.0F;
   private static final float TEXT_39 = 38.0F;
   private static final float TEXT_40 = 5.0F;
   private static final double TEXT_41 = 150.0;
   private static final float TEXT_42 = 180.0F;
   private static final float TEXT_43 = 4.0F;
   private static final float TEXT_44 = 6.0F;
   private static final float TEXT_45 = 32.0F;
   private static final float TEXT_46 = 32.0F;
   private static final float TEXT_47 = 182.0F;
   private static final float TEXT_48 = 52.0F;
   private static final float TEXT_49 = 6.0F;
   private static final float TEXT_50 = 32.0F;
   private static final float TEXT_51 = 32.0F;
   private static final float TEXT_52 = 182.0F;
   private static final float TEXT_53 = 20.0F;
   private static final float TEXT_54 = 6.0F;
   private static final float TEXT_55 = 32.0F;
   private static final float TEXT_56 = 32.0F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = -0.1F;
   private static final float TEXT_59 = 1.1F;
   private static final float value2 = 1.0E-4F;
   private static final float TEXT_60 = 1.1F;
   private static final float value3 = 1.0E-4F;
   private static final float value4 = 1.0E9F;
   private static final float TEXT_61 = 3.0F;
   private static final String IZMENENIE_PERSPEKTIVY3 = "Изменение перспективы";

   private void resetScoreboard2() {
      ScoreboardHud var1 = getScoreboardHud();
      if (var1 != null) {
         var1.update();
         var1.render();
      }
   }

   private void applyScoreboardSetting(GameEvents.BooleanQueryEvent var1) {
      var1.setEnabled2(this.menyatPolozhenieScoreboard.getValue());
   }

   private void handlePerspective(GameEvents.PerspectiveAnimationEvent var1) {
      if (this.chtoAnimirovat.isOptionEnabled(IZMENENIE_PERSPEKTIVY2)) {
         var1.setEnabled3(true);
         var1.setTime(this.getAnimationDuration());
         var1.setValue2(this.easeInOutQuad(var1.getValue()));
      }
   }

   private boolean shouldMoveScoreboard() {
      return this.menyatPolozhenieScoreboard.getValue();
   }

   private static ScoreboardHud getScoreboardHud() {
      try {
         HudEditor var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor();
         return var0 == null ? null : var0.getScoreboardHud();
      } catch (Throwable var1) {
         return ScoreboardHud.getScoreboardHud();
      }
   }

   private void onStageVisibility(GameEvents.StageVisibilityEvent var1) {
      if (this.chtoAnimirovat.isOptionEnabled(LIST_IGROKOV2)) {
         if (var1.getEnabled4() && !this.enabled22) {
            this.enabled22 = true;
         }

         float var2 = this.animateScoreboard(var1.getEnabled4());
         if (!var1.getEnabled4() && var2 <= TEXT_23 && this.animation3.isFinished()) {
            this.enabled22 = false;
         }

         var1.setEnabled5(true);
         var1.setValue3(Mth.clamp(var2, TEXT_24, TEXT_25));
      }
   }

   public void applyCamera(Entity var1) {
      boolean var2 = this.isEnabled()
         && this.svoyaCamera.getValue()
         && mc.level != null
         && var1 != null
         && !mc.options.getCameraType().isFirstPerson()
         && !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
      if (!var2) {
         this.reset();
      } else {
         long var3 = System.nanoTime();
         if (!this.enabled4 || this.entity != var1) {
            this.reset();
            this.entity = var1;
         }

         this.enabled4 = true;
         double var5 = this.time == 0L ? 0.0 : Math.min((var3 - this.time) / amount, TEXT_20);
         this.value = (float)(1.0 - Math.exp(-this.speedPlavnostiKamery.getValue() * var5));
         this.time = var3;
      }
   }

   private void reset() {
      this.enabled4 = false;
      this.entity = null;
      this.vec2 = null;
      this.position = null;
      this.time = 0L;
   }

   private static boolean isHudEditorOpen() {
      try {
         HudEditor var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor();
         return var0 != null && var0.getEnabled();
      } catch (Throwable var1) {
         return false;
      }
   }

   private float animateScoreboard(boolean var1) {
      if (this.enabled3 != var1) {
         float var2 = this.animation3.getValue();
         float var3 = Mth.clamp(var2, TEXT_58, TEXT_59);
         if (Math.abs(var2 - var3) > value2) {
            this.animation3.snapTo(var3);
         }

         this.enabled3 = var1;
      }

      this.animation3.setTargetValue(var1 ? 1.0F : 0.0F);
      return Mth.clamp(this.animation3.getValue(), 0.0F, TEXT_60);
   }

   public float scaleCameraDistance(float var1) {
      return !this.enabled4 ? var1 : var1 * this.distanceKamery.getValue() / TEXT_22;
   }

   private void applyOffset(GameEvents.BetterMinecraftToggleEvent var1) {
      var1.setEnabled(this.sdvigOtTaba.getValue());
   }

   public boolean getEnabled4() {
      return this.enabled4;
   }

   @Override
   public void onDisable() {
      this.reset();
      this.blockAnimOrigin.clearCache();
      this.animation3.snapTo(0.0F);
      this.animation2.snapTo(1.0F);
      this.enabled22 = false;
      this.enabled3 = false;
      this.resetScoreboard();
      ScoreboardHud var1 = getScoreboardHud();
      if (var1 != null) {
         var1.resetAnimation();
      }
   }

   public Vec3 smoothCamera(Vec3 var1) {
      if (!this.enabled4) {
         return var1;
      }

      if (this.position != null && this.plavnayaCamera.getValue() && !(this.position.distanceToSqr(var1) > TEXT_21)) {
         this.position = this.position.lerp(var1, this.value);
      } else {
         this.position = var1;
      }

      return this.position;
   }

   private void onNameTagRender(NameTagRenderEvent var1) {
      if (!var1.getEnabled() && this.shouldMoveScoreboard()) {
         ScoreboardHud var2 = getScoreboardHud();
         if (var2 != null) {
            if (var2.mouseClicked(var1.getValue(), var1.getValue2(), var1.getCount())) {
               var1.setEnabled(true);
            } else if (!isHudEditorOpen()) {
               if (var2.handleDrag(var1.getValue(), var1.getValue2(), var1.getCount())) {
                  var1.setEnabled(true);
               }
            }
         }
      }
   }

   private float easeInOutQuad(float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      return var2 * var2 * (TEXT_61 - 2.0F * var2);
   }

   private void renderPlayerList(Render2DEvent var1) {
      if (this.chtoAnimirovat.isOptionEnabled(LIST_IGROKOV3) && this.enabled22 && mc.player != null && mc.level != null && mc.options != null && mc.gui.hud != null
         )
       {
         if (!mc.options.keyPlayerList.isDown()) {
            float var2 = this.animateScoreboard(false);
            if (var2 <= TEXT_26 && this.animation3.isFinished()) {
               this.enabled22 = false;
            } else {
               Scoreboard var3 = mc.level.getScoreboard();
               Objective var4 = var3.getDisplayObjective(DisplaySlot.LIST);
               mc.gui.hud.getTabList().extractRenderState(var1.getGraphics(), mc.getWindow().getGuiScaledWidth(), var3, var4);
            }
         }
      }
   }

   private void renderHotbar(Render2DEvent.Render2DEventData var1) {
      if (this.chtoIzmenyat.isOptionEnabled(KHOTBAR2)) {
         float var2 = mc.getWindow().getGuiScale();
         float var3 = mc.getWindow().getScreenWidth() / 2;
         float var4 = mc.getWindow().getScreenHeight() - 44;
         float var5 = var3 - TEXT_27;
         ItemStack var6 = mc.player.getOffhandItem();
         HumanoidArm var7 = mc.player.getMainArm().getOpposite();
         Render2D.renderBatch(Fonts.getMediumFontPacket());
         Render2D.drawRoundedRect(var5, var4, TEXT_28, TEXT_29, TEXT_30, ColorHelper.packRgb(0, 0, 0));
         Render2D.drawRoundedRect(var5, var4, TEXT_31, TEXT_32, TEXT_33, TEXT_34, -1);
         Render2D.drawRoundedRect4(
            var3 - TEXT_35 + mc.player.getInventory().getSelectedSlot() * 40 + TEXT_36,
            var4 + TEXT_37,
            TEXT_38,
            TEXT_39,
            TEXT_40,
            ColorHelper.packArgb(20, 20, 20, TEXT_41)
         );

         for (int var8 = 0; var8 < 9; var8++) {
            float var9 = var3 - TEXT_42 + var8 * 40 + TEXT_43;
            Render2D.drawItem(var9, var4 + TEXT_44, TEXT_45, TEXT_46, mc.player.getInventory().getItem(var8), true);
         }

         if (!var6.isEmpty()) {
            if (var7 == HumanoidArm.LEFT) {
               Render2D.drawItem(var3 - TEXT_47 - TEXT_48, var4 + TEXT_49, TEXT_50, TEXT_51, var6, true);
            } else {
               Render2D.drawItem(var3 + TEXT_52 + TEXT_53, var4 + TEXT_54, TEXT_55, TEXT_56, var6, true);
            }
         }

         Render2D.drawTextPackets(Fonts.getMediumFontPacket());
         var1.setEnabled(true);
      }
   }

   private void resetAnimation() {
      this.animation2.snapTo(TEXT_57);
      this.animation2.setTargetValue(1.0F);
   }

   public Vec2 smoothCamera(float var1, float var2) {
      if (!this.enabled4) {
         return new Vec2(var1, var2);
      }

      if (this.vec2 != null && this.plavnayaCamera.getValue()) {
         this.vec2 = new Vec2(this.vec2.x + Mth.wrapDegrees(var1 - this.vec2.x) * this.value, Mth.lerp(this.value, this.vec2.y, var2));
      } else {
         this.vec2 = new Vec2(var1, var2);
      }

      return this.vec2;
   }

   private float getScoreboardProgress() {
      return animateCategory(this.animation2, 1.0F);
   }

   private static float animateCategory(CategoryAnimation var0, float var1) {
      if (Math.abs(var0.getValue() - var1) > value3) {
         var0.setTargetValue(var1);
      }

      return var0.getValue();
   }

   public BetterMinecraft() {
      super(BETTER_MINECRAFT, ULUCHSHAET_MAYNKRAFT, Category.RENDER);
      this.animations = new StringSetting(ANIMATIONS);
      this.chtoAnimirovat = new ItemListSetting(
         CHTO_ANIMIROVAT, new ModuleOption(LIST_IGROKOV, false), new ModuleOption(INVENTORY, false), new ModuleOption(IZMENENIE_PERSPEKTIVY, false)
      );
      this.speedAnimations = new SliderSetting(SPEED_ANIMATIONS, TEXT_310, TEXT_410, TEXT_5).setValue4(TEXT_6).visibleWhen(() -> this.chtoAnimirovat.isOptionEnabled(IZMENENIE_PERSPEKTIVY3));
      this.elementyRendera = new StringSetting(ELEMENTY_RENDERA);
      this.animationChankov = new CheckboxSetting(ANIMATION_CHANKOV, false);
      this.dlitelnostAnimationsChankov = new SliderSetting(DLITELNOST_ANIMATIONS_CHANKOV, TEXT_7, TEXT_8, TEXT_9).setValue4(TEXT_10).visibleWhen(this.animationChankov::getValue);
      this.directionChankov = new MultiChoiceSetting(
            DIRECTION_CHANKOV,
            new ModuleOption(SNIZU),
            new ModuleOption(SVERKHU),
            new ModuleOption(OT_GORIZONTA),
            new ModuleOption(OT_IGROKA),
            new ModuleOption(NAPRAVLENIYU)
         )
         .visibleWhen(this.animationChankov::getValue);
      this.interpolationChankov = new MultiChoiceSetting(
            INTERPOLATION_CHANKOV,
            6,
            new ModuleOption(LINEAR),
            new ModuleOption(QUAD),
            new ModuleOption(CUBIC),
            new ModuleOption(QUART),
            new ModuleOption(QUINT),
            new ModuleOption(EXPO),
            new ModuleOption(SINE),
            new ModuleOption(CIRC),
            new ModuleOption(BACK),
            new ModuleOption(BOUNCE),
            new ModuleOption(ELASTIC)
         )
         .visibleWhen(this.animationChankov::getValue);
      this.blockAnimOrigin = new BlockAnimOrigin();
      this.camera = new StringSetting(CAMERA);
      this.svoyaCamera = new CheckboxSetting(SVOYA_CAMERA, false);
      this.distanceKamery = new SliderSetting(DISTANCE_KAMERY, TEXT_11, 1.0F, TEXT_12).setValue4(TEXT_13).visibleWhen(this.svoyaCamera::getValue);
      this.smeschenieKameryX = new SliderSetting(SMESCHENIE_KAMERY_X, 0.0F, TEXT_14, 2.0F).setValue4(TEXT_15).visibleWhen(this.svoyaCamera::getValue);
      this.cameraThroughWalls = new CheckboxSetting(CAMERA_THROUGH_WALLS, true).visibleWhen(this.svoyaCamera::getValue);
      this.plavnayaCamera = new CheckboxSetting(PLAVNAYA_CAMERA, true).visibleWhen(this.svoyaCamera::getValue);
      this.speedPlavnostiKamery = new SliderSetting(SPEED_PLAVNOSTI_KAMERY, TEXT_16, 1.0F, TEXT_17).setValue4(1.0F).visibleWhen(() -> this.svoyaCamera.getValue() && this.plavnayaCamera.getValue());
      this.value = 1.0F;
      this.chtoIzmenyat = new ItemListSetting(CHTO_IZMENYAT, new ModuleOption(KHOTBAR, false));
      this.hud = new StringSetting(HUD);
      this.sdvigOtTaba = new CheckboxSetting(SDVIG_OT_TABA, true);
      this.menyatPolozhenieScoreboard = new CheckboxSetting(MENYAT_POLOZHENIE_SCOREBOARD, false);
      this.eventListener = this::renderHotbar;
      this.eventListener2 = this::renderScoreboard;
      this.eventListener3 = var1 -> this.resetScoreboard2();
      this.eventListener4 = this::onNameTagRender;
      this.eventListener5 = var1 -> this.resetScoreboard();
      this.eventListener6 = var1 -> this.resetScoreboard();
      this.eventListener7 = this::handleStage;
      this.eventListener8 = this::onStageVisibility;
      this.eventListener9 = this::renderPlayerList;
      this.eventListener10 = this::handlePerspective;
      this.eventListener11 = this::applyScoreboardSetting;
      this.eventListener12 = this::applyOffset;
      this.animation3 = new CategoryAnimation(0.0F, TEXT_18, EasingCurves.doubleTransform28);
      this.animation2 = new CategoryAnimation(1.0F, TEXT_19, EasingCurves.doubleTransform6);
      this.addSettings(
         this.animations,
         this.chtoAnimirovat,
         this.speedAnimations,
         this.animationChankov,
         this.dlitelnostAnimationsChankov,
         this.directionChankov,
         this.interpolationChankov,
         this.camera,
         this.svoyaCamera,
         this.distanceKamery,
         this.smeschenieKameryX,
         this.cameraThroughWalls,
         this.plavnayaCamera,
         this.speedPlavnostiKamery,
         this.elementyRendera,
         this.chtoIzmenyat,
         this.hud,
         this.sdvigOtTaba,
         this.menyatPolozhenieScoreboard
      );
   }

   private void resetScoreboard() {
      ScoreboardHud var1 = getScoreboardHud();
      if (var1 != null) {
         var1.reset();
      }
   }

   private long getAnimationDuration() {
      return (long)(this.speedAnimations.getValue() * value4);
   }

   private void handleStage(GameEvents.BetterMinecraftStageUpdate var1) {
      if (this.chtoAnimirovat.isOptionEnabled(INVENTORY2)) {
         var1.setEnabled6(true);
         if (var1.getGameEventPhase() == GameEventPhase.START) {
            this.resetAnimation();
            var1.setValue4(this.animation2.getValue());
         } else {
            var1.setValue4(this.getScoreboardProgress());
         }
      }
   }

   private void renderScoreboard(Render2DEvent var1) {
      ScoreboardHud var2 = getScoreboardHud();
      if (var2 != null) {
         var2.setEnabled8();
         if (!isHudEditorOpen()) {
            var2.clampPosition(var1.getValue(), var1.getValue2());
         }
      }
   }
}
