package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.RemovalFeatureEvent;

public class Removals extends Module {
   private static volatile boolean enabled4;
   private static volatile boolean enabled22;
   private final ItemListSetting primenyat;
   private boolean enabled3;
   private final EventListener<RemovalFeatureEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String REMOVALS = "Removals";
   private static final String UBIRAET_VYBRANNYE_VIZUALNYE = "Убирает выбранные визуальные элементы";
   private static final String PRIMENYAT = "Применять на";
   private static final String TRYASKA_KAMERY = "Тряска камеры";
   private static final String SKORBORD = "Скорборд";
   private static final String BOSS_BAR = "Босс-бар";
   private static final String PARTICLES_RAZRUSHENIYA = "Частицы разрушения";
   private static final String RAIN = "Дождь";
   private static final String CAMERA_KLIP = "Камера клип";
   private static final String TENI = "Тени";
   private static final String SMOKE = "Дым";
   private static final String SNESENIE_TOTEMA = "Снесение тотема";
   private static final String VINETKA = "Виньетка";
   private static final String GOLOGRAMMY = "Голограммы";
   private static final String EFFECT_ZDOROVYA = "Эффект здоровья";
   private static final String TRAVA = "Трава";
   private static final String PLOKHIE_EFFECTS = "Плохие эффекты";
   private static final String GLOW_IGROKOV = "Свечение игроков";
   private static final String RAZMYTIE_UNDER_VODOY = "Размытие под водой";
   private static final String TUMAN_VODE_I = "Туман в воде и лаве";
   private static final String FIRE = "Огонь";
   private static final String RYKHLYY_SNOW = "Рыхлый Снег";
   private static final String DINAMICHESKIY_FOV = "Динамический ФОВ";
   private static final String TAYTLY = "Тайтлы";
   private static final String KARTY = "Карты";
   private static final String FIRE2 = "Огонь";
   private static final String BOSS_BAR2 = "Босс-бар";
   private static final String SKORBORD2 = "Скорборд";
   private static final String TAYTLY2 = "Тайтлы";
   private static final String SNESENIE_TOTEMA2 = "Снесение тотема";
   private static final String TRYASKA_KAMERY2 = "Тряска камеры";
   private static final String CAMERA_KLIP2 = "Камера клип";
   private static final String PARTICLES_RAZRUSHENIYA2 = "Частицы разрушения";
   private static final String RAIN2 = "Дождь";
   private static final String TENI2 = "Тени";
   private static final String GLOW_IGROKOV2 = "Свечение игроков";
   private static final String SMOKE2 = "Дым";
   private static final String VINETKA2 = "Виньетка";
   private static final String GOLOGRAMMY2 = "Голограммы";
   private static final String TRAVA2 = "Трава";
   private static final String EFFECT_ZDOROVYA2 = "Эффект здоровья";
   private static final String PLOKHIE_EFFECTS2 = "Плохие эффекты";
   private static final String RAZMYTIE_UNDER_VODOY2 = "Размытие под водой";
   private static final String DINAMICHESKIY_FOV2 = "Динамический ФОВ";
   private static final String RYKHLYY_SNOW2 = "Рыхлый Снег";
   private static final String TRAVA3 = "Трава";
   private static final String TRAVA4 = "Трава";
   private static final String KARTY2 = "Карты";
   private static final String TUMAN_VODE_I2 = "Туман в воде и лаве";

   public Removals() {
      super(REMOVALS, UBIRAET_VYBRANNYE_VIZUALNYE, Category.RENDER);
      this.primenyat = new ItemListSetting(
         PRIMENYAT,
         new ModuleOption(TRYASKA_KAMERY, true),
         new ModuleOption(SKORBORD, true),
         new ModuleOption(BOSS_BAR, true),
         new ModuleOption(PARTICLES_RAZRUSHENIYA, true),
         new ModuleOption(RAIN, true),
         new ModuleOption(CAMERA_KLIP, true),
         new ModuleOption(TENI, true),
         new ModuleOption(SMOKE, true),
         new ModuleOption(SNESENIE_TOTEMA, true),
         new ModuleOption(VINETKA, true),
         new ModuleOption(GOLOGRAMMY, true),
         new ModuleOption(EFFECT_ZDOROVYA, true),
         new ModuleOption(TRAVA, true),
         new ModuleOption(PLOKHIE_EFFECTS, true),
         new ModuleOption(GLOW_IGROKOV, true),
         new ModuleOption(RAZMYTIE_UNDER_VODOY, true),
         new ModuleOption(TUMAN_VODE_I, true),
         new ModuleOption(FIRE, true),
         new ModuleOption(RYKHLYY_SNOW, true),
         new ModuleOption(DINAMICHESKIY_FOV, true),
         new ModuleOption(TAYTLY, true),
         new ModuleOption(KARTY, true)
      );
      this.eventListener = this::applyRemoval;
      this.eventListener2 = this::tick;
      this.addSettings(this.primenyat);
   }

   public static boolean getEnabled4() {
      return enabled4;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.enabled3 = this.primenyat.isOptionEnabled(TRAVA4);
      this.updateFlags();
      this.refreshChunks();
   }

   public static boolean getEnabled22() {
      return enabled22;
   }

   @Override
   public void onDisable() {
      enabled4 = false;
      enabled22 = false;
      this.refreshChunks();
      super.onDisable();
   }

   private void updateFlags() {
      enabled4 = this.primenyat.isOptionEnabled(KARTY2);
      enabled22 = this.primenyat.isOptionEnabled(TUMAN_VODE_I2);
   }

   private void tick(PlayerTickEvent var1) {
      this.updateFlags();
      boolean var2 = this.primenyat.isOptionEnabled(TRAVA3);
      if (var2 != this.enabled3) {
         this.enabled3 = var2;
         this.refreshChunks();
      }
   }

   private void applyRemoval(RemovalFeatureEvent var1) {
      boolean var2 = switch (var1.getRemovableFeature()) {
         case FIRE -> this.primenyat.isOptionEnabled(FIRE2);
         case BOSSBAR -> this.primenyat.isOptionEnabled(BOSS_BAR2);
         case SCOREBOARD -> this.primenyat.isOptionEnabled(SKORBORD2);
         case TITLE -> this.primenyat.isOptionEnabled(TAYTLY2);
         case TOTEM -> this.primenyat.isOptionEnabled(SNESENIE_TOTEMA2);
         case HURT_TIME -> this.primenyat.isOptionEnabled(TRYASKA_KAMERY2);
         case CAMERA_CLIP -> this.primenyat.isOptionEnabled(CAMERA_KLIP2);
         case DESTROY_PARTICLES -> this.primenyat.isOptionEnabled(PARTICLES_RAZRUSHENIYA2);
         case RAIN -> this.primenyat.isOptionEnabled(RAIN2);
         case SHADOWS -> this.primenyat.isOptionEnabled(TENI2);
         case GLOWING -> this.primenyat.isOptionEnabled(GLOW_IGROKOV2);
         case SMOKE -> this.primenyat.isOptionEnabled(SMOKE2);
         case VIGNETTE -> this.primenyat.isOptionEnabled(VINETKA2);
         case HOLOGRAMS -> this.primenyat.isOptionEnabled(GOLOGRAMMY2);
         case GRASS -> this.primenyat.isOptionEnabled(TRAVA2);
         case HEALTH -> this.primenyat.isOptionEnabled(EFFECT_ZDOROVYA2);
         case BAD_EFFECTS -> this.primenyat.isOptionEnabled(PLOKHIE_EFFECTS2);
         case UNDERWATER_BLUR -> this.primenyat.isOptionEnabled(RAZMYTIE_UNDER_VODOY2);
         case DYNAMIC_FOV -> this.primenyat.isOptionEnabled(DINAMICHESKIY_FOV2);
         case POWDER_SNOW -> this.primenyat.isOptionEnabled(RYKHLYY_SNOW2);
      };
      if (var2) {
         var1.setEnabled(true);
      }
   }

   private void refreshChunks() {
      if (mc.level != null) {
         mc.levelExtractor.allChanged();
      }
   }
}
