package dev.dimasik.client.module.render;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.PrismaticChamsRenderer;
import dev.dimasik.client.system.EntityIdAccess;
import dev.dimasik.client.system.ThemeColor;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.player.Player;

public class Chams extends Module {
   public static final String CRYSTAL = "Кристалл";
   public static final String VOYD = "Войд";
   public static final String OUTLINE = "Обводка";
   public static final String GIBRID = "Гибрид";
   public static final String STSENE = "По сцене";
   public static final String THROUGH_WALLS = "Сквозь стены";
   private final ItemListSetting target;
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting glubina;
   private final CheckboxSetting skryvatBronyuI;
   private final CheckboxSetting skryvatVanilnuyuShadow;
   private final SliderSetting distance;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting topAktsent;
   private final ColorSetting bottomAktsent;
   private final SliderSetting intensivnost;
   private final SliderSetting opacity;
   private final SliderSetting prelomlenie;
   private final Map<Integer, Chams.ChamsAnimation> map;
   private static final String CHAMS = "Chams";
   private static final String SHEYDERNAYA_ZALIVKA_I = "Шейдерная заливка и обводка моделей";
   private static final String TARGET = "Цели";
   private static final String IGROKOV = "Игроков";
   private static final String FRIENDS = "Друзей";
   private static final String MOBOV = "Мобов";
   private static final String SELF = "Себя";
   private static final String NEVIDIMYKH = "Невидимых";
   private static final String MODE = "Режим";
   private static final String CRYSTAL2 = "Кристалл";
   private static final String VOYD2 = "Войд";
   private static final String OUTLINE2 = "Обводка";
   private static final String GLUBINA = "Глубина";
   private static final String GIBRID2 = "Гибрид";
   private static final String STSENE2 = "По сцене";
   private static final String THROUGH_WALLS2 = "Сквозь стены";
   private static final String SKRYVAT_BRONYU_I = "Скрывать броню и предметы";
   private static final String SKRYVAT_VANILNUYU_SHADOW = "Скрывать ванильную тень";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_110 = 96.0F;
   private static final float TEXT_210 = 8.0F;
   private static final float TEXT_32 = 256.0F;
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String TOP_AKTSENT = "Верхний акцент";
   private static final int TEXT_42 = -14757377;
   private static final String BOTTOM_AKTSENT = "Нижний акцент";
   private static final int TEXT_5 = -3068161;
   private static final String INTENSIVNOST = "Интенсивность";
   private static final float TEXT_6 = 1.35F;
   private static final float TEXT_7 = 0.35F;
   private static final float TEXT_8 = 3.0F;
   private static final float TEXT_9 = 0.05F;
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_10 = 0.25F;
   private static final float TEXT_11 = 0.01F;
   private static final String PRELOMLENIE = "Преломление";
   private static final float TEXT_12 = 0.72F;
   private static final float TEXT_13 = 0.35F;
   private static final float TEXT_14 = 1.15F;
   private static final float TEXT_15 = 0.01F;
   private static final float TEXT_16 = 0.001F;
   private static final float TEXT_17 = 0.001F;
   private static final float TEXT_18 = 0.001F;
   private static final float value3 = 1.0E9F;
   private static final float TEXT_19 = 0.05F;
   private static final float TEXT_20 = 42.0F;
   private static final float TEXT_21 = -13.0F;
   private static final float TEXT_22 = 1.12F;
   private static final float TEXT_23 = 1.12F;
   private static final float TEXT_24 = -0.22F;
   private static final float TEXT_25 = 0.001F;
   private static final float TEXT_26 = 0.001F;
   private static final float TEXT_27 = 0.001F;
   private static final String VOYD3 = "Войд";
   private static final String OUTLINE3 = "Обводка";
   private static final String VOID = "Void";
   private static final String VOYD4 = "Войд";
   private static final String CRYSTAL3 = "Crystal";
   private static final String CRYSTAL4 = "Кристалл";
   private static final String GIBRID3 = "Гибрид";
   private static final String STSENE3 = "По сцене";
   private static final String NEVIDIMYKH2 = "Невидимых";
   private static final String MOBOV2 = "Мобов";
   private static final String SELF2 = "Себя";
   private static final String FRIENDS2 = "Друзей";
   private static final String IGROKOV2 = "Игроков";
   private static final int count = Integer.MIN_VALUE;
   private static final float TEXT_28 = 8.0F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 8.0F;
   private static final String OUTLINE4 = "Обводка";

   public boolean isAnimating() {
      Iterator var1 = this.map.entrySet().iterator();

      while (var1.hasNext()) {
         Chams.ChamsAnimation var2 = (Chams.ChamsAnimation)((Entry)var1.next()).getValue();
         if (var2.value > TEXT_26 || Math.abs(var2.value2) > TEXT_27) {
            return true;
         }

         var1.remove();
      }

      return false;
   }

   public float getOpacity() {
      return this.opacity.getValue();
   }

   private boolean shouldRender(LivingEntityRenderState var1) {
      if (!this.isEnabled() || var1 == null || mc.level == null) {
         return false;
      } else if (var1.isInvisible && !this.target.isOptionEnabled(NEVIDIMYKH2)) {
         return false;
      } else {
         float var2 = Math.max(1.0F, this.distance.getValue());
         if (var1.distanceToCameraSq > var2 * var2) {
            return false;
         } else {
            return var1 instanceof AvatarRenderState var3 ? this.shouldRender(var3) : this.target.isOptionEnabled(MOBOV2);
         }
      }
   }

   public Chams() {
      super(CHAMS, SHEYDERNAYA_ZALIVKA_I, Category.RENDER);
      this.target = new ItemListSetting(
         TARGET,
         new ModuleOption(IGROKOV, true),
         new ModuleOption(FRIENDS, true),
         new ModuleOption(MOBOV, true),
         new ModuleOption(SELF, false),
         new ModuleOption(NEVIDIMYKH, true)
      );
      this.mode = new MultiChoiceSetting(
         MODE, new ModuleOption(CRYSTAL2), new ModuleOption(VOYD2), new ModuleOption(OUTLINE2)
      );
      this.glubina = new MultiChoiceSetting(
         GLUBINA, new ModuleOption(GIBRID2), new ModuleOption(STSENE2), new ModuleOption(THROUGH_WALLS2)
      );
      this.skryvatBronyuI = new CheckboxSetting(SKRYVAT_BRONYU_I, true);
      this.skryvatVanilnuyuShadow = new CheckboxSetting(SKRYVAT_VANILNUYU_SHADOW, true);
      this.distance = new SliderSetting(DISTANCE, TEXT_110, TEXT_210, TEXT_32).setValue4(1.0F);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true);
      this.topAktsent = new ColorSetting(TOP_AKTSENT, false, TEXT_42).visibleWhen(() -> !this.autoColorUnder.getValue());
      this.bottomAktsent = new ColorSetting(BOTTOM_AKTSENT, false, TEXT_5).visibleWhen(() -> !this.autoColorUnder.getValue());
      this.intensivnost = new SliderSetting(INTENSIVNOST, TEXT_6, TEXT_7, TEXT_8).setValue4(TEXT_9);
      this.opacity = new SliderSetting(OPACITY, 1.0F, TEXT_10, 1.0F).setValue4(TEXT_11);
      this.prelomlenie = new SliderSetting(PRELOMLENIE, TEXT_12, TEXT_13, TEXT_14).setValue4(TEXT_15).visibleWhen(() -> !this.mode.matchesOption(OUTLINE4));
      this.map = new ConcurrentHashMap<>();
      this.addSettings(
         this.target,
         this.mode,
         this.glubina,
         this.skryvatBronyuI,
         this.skryvatVanilnuyuShadow,
         this.distance,
         this.autoColorUnder,
         this.topAktsent,
         this.bottomAktsent,
         this.intensivnost,
         this.opacity,
         this.prelomlenie
      );
      PrismaticChamsRenderer.formatRenderType();
   }

   public boolean isHybrid() {
      return this.glubina.matchesOption(GIBRID3);
   }

   public float getIntensity() {
      return this.intensivnost.getValue();
   }

   public static Chams getActive() {
      Chams var0 = getInstance();
      return var0 != null && (var0.isEnabled() || var0.isAnimating()) ? var0 : null;
   }

   public boolean isSceneDepth() {
      return this.glubina.matchesOption(STSENE3);
   }

   public static Chams getInstance() {
      return DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getChams()
         : null;
   }

   public float[] getColors() {
      return toColorArray(this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.topAktsent.getValue());
   }

   public boolean shouldHideShadow(LivingEntityRenderState var1) {
      return this.skryvatVanilnuyuShadow.getValue() && this.getAnimationProgress(var1) > TEXT_18;
   }

   public static int getEntityId(LivingEntityRenderState var0) {
      return var0 instanceof AvatarRenderState var1 ? var1.id : ((EntityIdAccess)var0).dimasik$getEntityId();
   }

   public int getRenderMode() {
      this.migrateMode();
      if (this.mode.matchesOption(VOYD3)) {
         return 1;
      } else {
         return this.mode.matchesOption(OUTLINE3) ? 2 : 0;
      }
   }

   private boolean shouldRender(AvatarRenderState var1) {
      int var2 = getEntityId(var1);
      LocalPlayer var3 = mc.player;
      if (var3 != null && var2 == var3.getId()) {
         return mc.options.getCameraType().isFirstPerson() && mc.getCameraEntity() == var3 ? false : this.target.isOptionEnabled(SELF2);
      }

      if ((mc.level == null ? null : mc.level.getEntity(var2)) instanceof Player var5) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var5)) {
            return false;
         }

         if (this.isFriend(var5)) {
            return this.target.isOptionEnabled(FRIENDS2);
         }
      }

      return this.target.isOptionEnabled(IGROKOV2);
   }

   public float getRefraction() {
      return this.prelomlenie.getValue();
   }

   private void migrateMode() {
      String var1 = this.mode.getText3();
      if (var1 != null) {
         if (VOID.equals(var1)) {
            this.mode.handleMessage(VOYD4);
         } else if (CRYSTAL3.equals(var1)) {
            this.mode.handleMessage(CRYSTAL4);
         }
      }
   }

   public float getAnimationProgress(LivingEntityRenderState var1) {
      if (var1 == null) {
         return 0.0F;
      }

      this.migrateMode();
      int var2 = getEntityColor(var1);
      boolean var3 = this.shouldRender(var1);
      Chams.ChamsAnimation var4 = this.map.get(var2);
      if (var4 == null && !var3) {
         return 0.0F;
      }

      if (var4 == null) {
         var4 = new Chams.ChamsAnimation();
         var4.value = var3 ? 1.0F : 0.0F;
         this.map.put(var2, var4);
      }

      long var5 = System.nanoTime();
      float var7 = var4.time == 0L ? 0.0F : Math.min((float)(var5 - var4.time) / value3, TEXT_19);
      var4.time = var5;
      float var8 = var3 ? 1.0F : 0.0F;
      float var9 = var8 - var4.value;
      var4.value2 = var4.value2 + var9 * TEXT_20 * var7;
      var4.value2 = var4.value2 * (float)Math.exp(TEXT_21 * var7);
      var4.value = var4.value + var4.value2 * var7;
      if (var4.value < 0.0F) {
         var4.value = 0.0F;
         var4.value2 = 0.0F;
      } else if (var4.value > TEXT_22) {
         var4.value = TEXT_23;
         var4.value2 = var4.value2 * TEXT_24;
      }

      if (!var3 && var4.value <= TEXT_25) {
         this.map.remove(var2);
         return 0.0F;
      } else {
         return var4.value;
      }
   }

   public boolean shouldHideArmor(LivingEntityRenderState var1) {
      return this.skryvatBronyuI.getValue() && this.getAnimationProgress(var1) > TEXT_17;
   }

   public boolean isAnimated(LivingEntityRenderState var1) {
      return this.getAnimationProgress(var1) > TEXT_16;
   }

   public float[] getColor() {
      return toColorArray(this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.bottomAktsent.getValue());
   }

   @Override
   public void onDisable() {
      PrismaticChamsRenderer.reset();
   }

   private static float[] toColorArray(int var0) {
      float[] var1 = ColorHelper.toFloatArray(var0);
      return new float[]{var1[0], var1[1], var1[2], var1[3] <= 0.0F ? 1.0F : var1[3]};
   }

   private boolean isFriend(Player var1) {
      return var1.getGameProfile() != null && var1.getGameProfile().name() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name())
         : false;
   }

   private static int getEntityColor(LivingEntityRenderState var0) {
      int var1 = getEntityId(var0);
      if (var1 != count) {
         return var1;
      }

      int var2 = var0.entityType == null ? 0 : var0.entityType.hashCode();
      int var3 = Math.round((float)var0.x * TEXT_28);
      int var4 = Math.round((float)var0.y * TEXT_29);
      int var5 = Math.round((float)var0.z * TEXT_30);
      int var6 = var2 * 31 + var3;
      var6 = var6 * 31 + var4;
      return var6 * 31 + var5;
   }

   private static final class ChamsAnimation {
      public float value;
      public float value2;
      public long time;

      public ChamsAnimation() {
      }
   }
}
