package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Map.Entry;
import lombok.Generated;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class PotionStatusHud extends HudElementBase implements HudElement {
   private static final int TEXT_1 = 72000;
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final Map<PotionStatusHud.PotionStatusEntry, CategoryAnimation[]> map;
   private final Map<PotionStatusHud.PotionStatusEntry, CategoryAnimation[]> map2;
   private final Map<PotionStatusHud.PotionStatusEntry, Integer> map3;
   private final List<PotionStatusHud.PotionStatusEntry> potionStatusEntryList;
   private final Random random;
   private long time;
   private final MultiChoiceSetting multiChoiceSetting;
   private final SettingsPopup potions;
   private final EventListener<Render2DEvent> eventListener;
   private static final String POTIONS = "Potions";
   private static final float TEXT_2 = 691.0F;
   private static final float TEXT_3 = 801.0F;
   private static final float TEXT_4 = 120.0F;
   private static final float TEXT_5 = 35.0F;
   private static final float TEXT_6 = 15.0F;
   private static final float TEXT_7 = 15.0F;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 10.0F;
   private static final String POTIONS2 = "Potions";
   private static final String VID = "Вид";
   private static final String AKTIVNYE_ZELYA = "Активные зелья";
   private static final String TEXT_10 = "2";
   private static final float TEXT_11 = 0.001F;
   private static final int TEXT_12 = 72000;
   private static final String TEXT_13 = "**:**";
   private static final String D_02D = "%d:%02d";
   private static final float TEXT_14 = 13.0F;
   private static final float TEXT_15 = 13.0F;
   private static final float TEXT_16 = 13.0F;
   private static final float TEXT_17 = 95.0F;
   private static final float TEXT_18 = 50.0F;
   private static final float TEXT_19 = 255.0F;
   private static final float TEXT_20 = 12.0F;
   private static final float TEXT_21 = 33.0F;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 0.01F;
   private static final float TEXT_24 = 0.5F;
   private static final float TEXT_25 = 0.5F;
   private static final double TEXT_26 = 700.0;
   private static final float TEXT_27 = 0.55F;
   private static final float TEXT_28 = 10.0F;
   private static final float TEXT_29 = 33.0F;
   private static final float TEXT_30 = 20.0F;
   private static final float TEXT_31 = 1.4F;
   private static final String E = "E";
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_33 = 8.0F;
   private static final String POTIONS3 = "Potions";
   private static final float TEXT_34 = 32.0F;
   private static final float TEXT_35 = 9.0F;
   private static final float TEXT_36 = 15.0F;
   private static final float TEXT_37 = -10.0F;
   private static final float TEXT_38 = 15.0F;
   private static final float TEXT_39 = 20.0F;
   private static final float TEXT_40 = 15.0F;
   private static final float TEXT_41 = 20.0F;
   private static final float TEXT_42 = -10.0F;
   private static final float TEXT_43 = 36.0F;
   private static final int TEXT_44 = 72000;
   private static final String TEXT_45 = "**:**";
   private static final String D_02D2 = "%d:%02d";
   private static final String EFFECT_MINECRAFT = "effect.minecraft.";
   private static final String EFFECT = "effect.";
   private static final String MINECRAFT = "minecraft";
   private static final float TEXT_46 = 255.0F;
   private static final float TEXT_47 = 10.0F;
   private static final float TEXT_48 = 2.5F;
   private static final float TEXT_49 = 16.0F;
   private static final float TEXT_50 = 16.0F;
   private static final float TEXT_51 = 30.0F;
   private static final float TEXT_52 = 2.5F;
   private static final float TEXT_53 = 30.0F;
   private static final float TEXT_54 = 13.0F;
   private static final float TEXT_55 = 2.5F;
   private static final float TEXT_56 = 10.0F;
   private static final float TEXT_57 = 13.0F;
   private static final float TEXT_58 = 2.5F;
   private static final float TEXT_59 = 36.0F;
   private static final float TEXT_60 = 39.0F;
   private static final float TEXT_61 = 5.0F;
   private static final float TEXT_62 = 15.0F;
   private static final float TEXT_63 = -8.0F;
   private static final float TEXT_64 = 15.0F;
   private static final float TEXT_65 = 15.0F;
   private static final float TEXT_66 = -8.0F;
   private static final float TEXT_67 = 0.01F;
   private static final float TEXT_68 = 255.0F;
   private static final float TEXT_69 = 0.01F;
   private static final float TEXT_70 = 255.0F;
   private static final float TEXT_71 = 16.0F;
   private static final float TEXT_72 = 30.0F;
   private static final float TEXT_73 = 14.0F;
   private static final float TEXT_74 = 14.0F;
   private static final String EFFECT_MINECRAFT2 = "effect.minecraft.";
   private static final String EFFECT2 = "effect.";
   private static final String MINECRAFT2 = "minecraft";
   private static final float TEXT_75 = 37.0F;
   private static final float TEXT_76 = 12.0F;
   private static final float TEXT_77 = 13.0F;
   private static final float TEXT_78 = 13.0F;
   private static final float TEXT_79 = 20.0F;
   private static final float TEXT_80 = 24.0F;
   private static final float TEXT_81 = 13.5F;
   private static final int TEXT_82 = 72000;
   private static final float TEXT_83 = 255.0F;
   private static final float TEXT_84 = 12.0F;
   private static final float TEXT_85 = 11.5F;
   private static final float TEXT_86 = 18.0F;
   private static final float TEXT_87 = 18.0F;
   private static final double TEXT_88 = 255.0;
   private static final float TEXT_89 = 12.0F;
   private static final float TEXT_90 = 1.7F;
   private static final float TEXT_91 = 0.2F;
   private static final float TEXT_92 = 12.0F;
   private static final float TEXT_93 = 1.7F;
   private static final float TEXT_94 = 13.0F;
   private static final float TEXT_95 = 13.0F;
   private static final float TEXT_96 = 13.0F;
   private static final float TEXT_97 = 37.0F;
   private static final float TEXT_98 = 20.0F;
   private static final float TEXT_99 = 36.0F;
   private static final int TEXT_100 = 72000;
   private static final String TEXT_101 = "**:**";
   private static final String D_02D3 = "%d:%02d";
   private static final long TEXT_102 = 2000L;

   private float getEntryWidth(PotionStatusHud.PotionStatusEntry var1) {
      String var2 = var1.getCount8() > 0 ? " " + (var1.getCount8() + 1) : "";
      float var3 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1.getEffectName(), TEXT_94, 0.0F);
      float var4 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var2, TEXT_95, 0.0F);
      float var5 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.formatDuration(var1.getMobEffectInstance().getDuration()), TEXT_96, 0.0F);
      return TEXT_97 + var3 + var4 + TEXT_98 + var5 + TEXT_99;
   }

   @Generated
   public SettingsPopup getPotions() {
      return this.potions;
   }

   private List<PotionStatusHud.PotionStatusEntry> collectEntries() {
      ArrayList var1 = new ArrayList();

      for (MobEffectInstance var3 : mc.player.getActiveEffects()) {
         var1.add(new PotionStatusHud.PotionStatusEntry(var3, var3.getAmplifier()));
      }

      return var1;
   }

   public PotionStatusHud(MultiChoiceSetting var1) {
      super(POTIONS, TEXT_2, TEXT_3, TEXT_4, TEXT_5);
      this.animation = new CategoryAnimation(0.0F, TEXT_6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_7);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_8);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_9);
      this.map = new HashMap<>();
      this.map2 = new LinkedHashMap<>();
      this.map3 = new HashMap<>();
      this.potionStatusEntryList = new ArrayList<>();
      this.random = new Random();
      this.eventListener = this::onRender2D;
      this.multiChoiceSetting = var1;
      this.potions = new SettingsPopup(POTIONS2, VID, () -> var1);
   }

   private void refresh() {
      long var1 = System.currentTimeMillis();
      if (this.potionStatusEntryList.isEmpty() || var1 - this.time >= TEXT_102) {
         ArrayList var3 = new ArrayList<>(
            List.of(
               MobEffects.SPEED,
               MobEffects.STRENGTH,
               MobEffects.REGENERATION,
               MobEffects.FIRE_RESISTANCE,
               MobEffects.RESISTANCE,
               MobEffects.NIGHT_VISION,
               MobEffects.JUMP_BOOST,
               MobEffects.HASTE
            )
         );
         Collections.shuffle(var3, this.random);
         this.potionStatusEntryList.clear();
         int var4 = 2 + this.random.nextInt(2);

         for (int var5 = 0; var5 < var4; var5++) {
            int var6 = 1200 + this.random.nextInt(3600);
            int var7 = this.random.nextInt(3);
            MobEffectInstance var8 = new MobEffectInstance((Holder)var3.get(var5), var6, var7);
            this.potionStatusEntryList.add(new PotionStatusHud.PotionStatusEntry(var8, var7));
         }

         this.time = var1;
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 1 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
         this.potions.updatePosition(var1, var2, this.getScaledWidth());
         return true;
      } else {
         return this.potions.onMouseClicked(var1, var2, var3);
      }
   }

   private String formatDuration(int var1) {
      if (var1 > TEXT_100) {
         return TEXT_101;
      }

      int var2 = var1 / 20;
      return String.format(D_02D3, var2 / 60, var2 % 60);
   }

   private void drawBackground2(float var1, float var2, float var3, float var4) {
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().glow.getValue()) {
         Render2D.drawRoundedRect(var1, var2, var3, var4, TEXT_71, ThemeManager.getThemeColor2(ThemeColor.WINDOW_SHADOW));
      }

      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().razmytie.getValue()) {
         Render2D.drawRoundedRect(var1, var2, var3, var4, TEXT_72, TEXT_73, -1);
      }

      Render2D.drawRoundedRect4(var1, var2, var3, var4, TEXT_74, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND));
   }

   private void render(PotionStatusHud.PotionStatusEntry var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = var1.getEffectName();
      String var8 = var1.getCount8() > 0 ? " " + (var1.getCount8() + 1) : "";
      String var9 = this.formatDuration(var1.getMobEffectInstance().getDuration());
      String var10 = var1.getMobEffectInstance().getDescriptionId().replace(EFFECT_MINECRAFT2, "").replace(EFFECT2, "");
      Identifier var11 = Identifier.fromNamespaceAndPath(MINECRAFT2, var10 + "");
      float var12 = var2 + TEXT_75;
      float var13 = var3 + TEXT_76;
      float var14 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var7, TEXT_77, 0.0F);
      float var15 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var8, TEXT_78, 0.0F);
      float var16 = var12 + var14 + var15 + TEXT_79;
      float var17 = var2 + var4 - TEXT_80;
      float var18 = var3 + TEXT_81;
      int var19 = ((MobEffect)var1.getMobEffectInstance().getEffect().value()).getColor();
      int var20 = Math.max(1, this.map3.getOrDefault(var1, var1.getMobEffectInstance().getDuration()));
      float var21 = var1.getMobEffectInstance().getDuration() > TEXT_82 ? 1.0F : Math.clamp((float)var1.getMobEffectInstance().getDuration() / var20, 0.0F, 1.0F);
      RenderContext.setValue(TEXT_83 * this.animation4.getValue() * var6);
      Render2D.drawTexture(
         var2 + TEXT_84, var3 + TEXT_85, TEXT_86, TEXT_87, new Vector4f(0.0F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var11
      );
      Render2D.drawText(
         Fonts.getMediumFontPacket(),
         var7,
         var12,
         var13,
         13,
         ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), var6)
      );
      if (!var8.isEmpty()) {
         Render2D.drawText(
            Fonts.getMediumFontPacket(),
            var8,
            var12 + var14,
            var13,
            13,
            ColorHelper.withAlpha(ColorHelper.packArgb(108, 108, 108, TEXT_88), var6)
         );
      }

      Render2D.drawText(
         Fonts.getMediumFontPacket(),
         var9,
         var16,
         var13,
         13,
         ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), var6)
      );
      Render2D.drawRect(var17, var18, TEXT_89, TEXT_90, 1.0F, ColorHelper.withAlpha(var19, TEXT_91 * var6));
      Render2D.drawRect(var17, var18, TEXT_92, TEXT_93, var21, ColorHelper.withAlpha(var19, var6));
   }

   @Override
   public void render20() {
      this.potions.reset();
   }

   public void onRender2D(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(AKTIVNYE_ZELYA)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else if (this.multiChoiceSetting.matchesOption(TEXT_10)) {
         this.onRender(var1);
      } else {
         List var2 = this.collectEntries();
         boolean var3 = mc.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.animation3.setTargetValue(var3 ? 1.0F : 0.0F);
         if (!var3 && this.animation3.getValue() <= TEXT_11) {
            this.map.clear();
            this.setValue3(0.0F);
            this.setValue4(0.0F);
         } else {
            float var4 = this.getValue();
            float var5 = this.getLayoutY();
            float var6 = 0.0F;
            float var7 = 0.0F;
            float var8 = 0.0F;

            for (PotionStatusHud.PotionStatusEntry var10 : (Iterable<PotionStatusHud.PotionStatusEntry>) (Iterable) var2) {
               int var11 = var10.getMobEffectInstance().getDuration();
               int var12 = var11 / 20;
               int var13 = var12 / 60;
               int var14 = var12 % 60;
               String var15 = var11 > TEXT_12 ? TEXT_13 : String.format(D_02D, var13, var14);
               var6 = Math.max(var6, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.getEffectName(), TEXT_14, 0.0F));
               var7 = Math.max(var7, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.getCount8() > 0 ? " " + (var10.getCount8() + 1) : "", TEXT_15, 0.0F));
               var8 = Math.max(var7, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var15, TEXT_16, 0.0F));
            }

            float var31 = Math.max(TEXT_17, var6 + var7 + var8 + TEXT_18);
            this.animation.setTargetValue(var31);
            RenderContext.setValue(TEXT_19 * this.animation3.getValue());
            this.drawBackground();
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

            try {
               Render2D.drawRect(var4, var5, this.animation.getValue(), this.animation2.getValue(), TEXT_20);
               float var32 = Math.clamp((this.animation2.getValue() - TEXT_21) / TEXT_22, 0.0F, 1.0F);
               if (var32 > TEXT_23) {
                  int var33 = ColorHelper.withAlpha(
                     ColorHelper.mixColors(
                        ThemeManager.getThemeColor2(ThemeColor.MAIN),
                        ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO),
                        TEXT_24 + TEXT_25 * (float)Math.sin(System.currentTimeMillis() / TEXT_26)
                     ),
                     TEXT_27 * var32
                  );
                  int var35 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), 0.0F);
                  Render2D.drawRoundedRectInternal(
                     var4 + TEXT_28, var5 + TEXT_29, this.animation.getValue() - TEXT_30, TEXT_31, new Vector4f(0.0F), new Vector4i(var35, var33, var33, var35)
                  );
               }

               Render2D.drawText(
                  Fonts.getIconFontPacket(), E, var4 + TEXT_32, var5 + TEXT_33, 16, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
               Render2D.drawText(
                  Fonts.getMediumFontPacket(),
                  POTIONS3,
                  var4 + TEXT_34,
                  var5 + TEXT_35,
                  14,
                  ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               );
               ArrayList var34 = new ArrayList();

               for (int var36 = 0; var36 < var2.size(); var36++) {
                  PotionStatusHud.PotionStatusEntry var39 = (PotionStatusHud.PotionStatusEntry)var2.get(var36);
                  CategoryAnimation[] var42 = this.map.remove(var39);
                  if (var42 == null) {
                     var42 = new CategoryAnimation[]{
                        new CategoryAnimation(0.0F, TEXT_36),
                        new CategoryAnimation(TEXT_37, TEXT_38),
                        new CategoryAnimation(var36 * TEXT_39, TEXT_40)
                     };
                  }

                  this.map.put(var39, var42);
                  var42[0].setTargetValue(1.0F);
                  var42[1].setTargetValue(0.0F);
                  var42[2].setTargetValue(var36 * TEXT_41);
               }

               for (Entry var40 : this.map.entrySet()) {
                  if (!var2.contains(var40.getKey())) {
                     CategoryAnimation[] var43 = (CategoryAnimation[])var40.getValue();
                     var43[0].setTargetValue(0.0F);
                     var43[1].setTargetValue(TEXT_42);
                     if (var43[0].isFinished() && var43[1].isFinished()) {
                        var34.add((PotionStatusHud.PotionStatusEntry)var40.getKey());
                     }
                  }
               }

               var34.forEach(this.map::remove);

               for (Entry var41 : this.map.entrySet()) {
                  PotionStatusHud.PotionStatusEntry var44 = (PotionStatusHud.PotionStatusEntry)var41.getKey();
                  CategoryAnimation[] var45 = (CategoryAnimation[])var41.getValue();
                  float var16 = var45[0].getValue();
                  if (!(var16 <= 0.0F) || !var45[0].isFinished()) {
                     float var17 = var5 + TEXT_43 + var45[2].getValue();
                     String var18 = var44.getEffectName();
                     String var19 = " " + var44.getCount8();
                     float var20 = var45[1].getValue();
                     int var21 = var44.getMobEffectInstance().getDuration();
                     int var22 = var21 / 20;
                     int var23 = var22 / 60;
                     int var24 = var22 % 60;
                     String var25 = var21 > TEXT_44 ? TEXT_45 : String.format(D_02D2, var23, var24);
                     String var26 = var44.getMobEffectInstance().getDescriptionId().replace(EFFECT_MINECRAFT, "").replace(EFFECT, "");
                     Identifier var27 = Identifier.fromNamespaceAndPath(MINECRAFT, var26 + "");
                     RenderContext.setValue(var16 * TEXT_46);
                     Render2D.drawTexture(
                        var4 + TEXT_47,
                        var17 + TEXT_48 + var20,
                        TEXT_49,
                        TEXT_50,
                        new Vector4f(0.0F),
                        new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
                        new Vector4i(-1),
                        var27
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var18,
                        var4 + TEXT_51,
                        var17 + TEXT_52 + var20,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var44.getCount8() > 0 ? " " + (var44.getCount8() + 1) : "",
                        var4 + TEXT_53 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var18, TEXT_54, 0.0F),
                        var17 + TEXT_55 + var20,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.MAIN)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var25,
                        var4 + this.animation.getValue() - TEXT_56 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var25, TEXT_57, 0.0F),
                        var17 + TEXT_58 + var20,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
                     );
                     RenderContext.resetValue();
                  }
               }
            } finally {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
               RenderContext.resetValue();
               this.endBatch();
            }

            this.animation2.setTargetValue(var2.isEmpty() ? TEXT_59 : 36 + var2.size() * 20 + 7);
            this.setValue3(this.animation.getValue());
            this.setValue4(this.animation2.getValue());
         }
      }
   }

   @Override
   public void render() {
      this.potions.resetToggles();
   }

   private void onRender(Render2DEvent var1) {
      List var2 = this.collectEntries();
      boolean var3 = mc.gui.screen() instanceof ChatScreen && var2.isEmpty();
      if (var3) {
         this.refresh();
         var2 = new ArrayList<>(this.potionStatusEntryList);
      }

      boolean var4 = var3 || !var2.isEmpty();
      this.animation4.setTargetValue(var4 ? 1.0F : 0.0F);
      float var5 = this.getValue();
      float var6 = this.getLayoutY();
      float var7 = TEXT_60;
      float var8 = TEXT_61;
      float var9 = 0.0F;
      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < var2.size(); var11++) {
         PotionStatusHud.PotionStatusEntry var12 = (PotionStatusHud.PotionStatusEntry)var2.get(var11);
         CategoryAnimation[] var13 = this.map2.remove(var12);
         if (var13 == null) {
            var13 = new CategoryAnimation[]{
               new CategoryAnimation(0.0F, TEXT_62),
               new CategoryAnimation(TEXT_63, TEXT_64),
               new CategoryAnimation(var11 * (var7 + var8), TEXT_65)
            };
         }

         this.map2.put(var12, var13);
         var13[0].setTargetValue(1.0F);
         var13[1].setTargetValue(0.0F);
         var13[2].setTargetValue(var11 * (var7 + var8));
         this.map3.merge(var12, var12.getMobEffectInstance().getDuration(), Math::max);
         var9 = Math.max(var9, this.getEntryWidth(var12));
      }

      for (Entry var27 : this.map2.entrySet()) {
         if (!var2.contains(var27.getKey())) {
            CategoryAnimation[] var30 = (CategoryAnimation[])var27.getValue();
            var30[0].setTargetValue(0.0F);
            var30[1].setTargetValue(TEXT_66);
            if (var30[0].isFinished() && var30[1].isFinished()) {
               var10.add((PotionStatusHud.PotionStatusEntry)var27.getKey());
            }
         }

         var9 = Math.max(var9, this.getEntryWidth((PotionStatusHud.PotionStatusEntry)var27.getKey()));
      }

      for (PotionStatusHud.PotionStatusEntry var28 : (Iterable<PotionStatusHud.PotionStatusEntry>) (Iterable) var10) {
         this.map2.remove(var28);
         this.map3.remove(var28);
      }

      float var26 = this.map2.isEmpty() ? (var3 ? var7 : 0.0F) : this.map2.size() * var7 + Math.max(0, this.map2.size() - 1) * var8;
      float var29 = this.animation4.getValue();
      if (var29 > TEXT_67) {
         RenderContext.setValue(TEXT_68 * var29);
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            for (Entry var14 : this.map2.entrySet()) {
               PotionStatusHud.PotionStatusEntry var15 = (PotionStatusHud.PotionStatusEntry)var14.getKey();
               CategoryAnimation[] var16 = (CategoryAnimation[])var14.getValue();
               float var17 = var16[0].getValue();
               if (!(var17 <= TEXT_69) || !var16[0].isFinished()) {
                  float var18 = var5 + var16[1].getValue();
                  float var19 = var6 + var16[2].getValue();
                  float var20 = this.getEntryWidth(var15);
                  RenderContext.setValue(TEXT_70 * var29 * var17);
                  this.drawBackground2(var18, var19, var20, var7);
                  this.render(var15, var18, var19, var20, var7, var17);
               }
            }
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
            RenderContext.resetValue();
            this.endBatch();
         }
      }

      this.setValue3(var4 ? var9 : 0.0F);
      this.setValue4(var4 ? var26 : 0.0F);
   }

   private static class PotionStatusEntry {
      public final MobEffectInstance mobEffectInstance;
      public final int count;

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return !(var1 instanceof PotionStatusHud.PotionStatusEntry var2)
               ? false
               : this.count == var2.count && this.mobEffectInstance.getEffect().equals(var2.mobEffectInstance.getEffect());
         }
      }

      public PotionStatusEntry(MobEffectInstance var1, int var2) {
         this.mobEffectInstance = var1;
         this.count = var2;
      }

      public String getEffectName() {
         return I18n.get(this.mobEffectInstance.getDescriptionId(), new Object[0]);
      }

      @Generated
      public int getCount8() {
         return this.count;
      }

      @Generated
      public MobEffectInstance getMobEffectInstance() {
         return this.mobEffectInstance;
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.mobEffectInstance.getEffect(), this.count);
      }
   }
}
