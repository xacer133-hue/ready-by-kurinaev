package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.Hud;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class PvPAssist extends HudElementBase implements HudElement {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(PvPAssist.HUD_PVPASSIST_WIN);
   private static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(PvPAssist.HUD_PVPASSIST_LOSE);
   private static final float TEXT_1 = 16.0F;
   private static final float TEXT_2 = 84.0F;
   private static final float TEXT_3 = 16.0F;
   private static final float TEXT_4 = 116.0F;
   private static final float TEXT_5 = 18.0F;
   private static final float TEXT_6 = 14.0F;
   private static final float TEXT_7 = 15.0F;
   private static final float TEXT_8 = 18.0F;
   private static final float TEXT_9 = 180.0F;
   private static final float TEXT_10 = 260.0F;
   private static final int TEXT_11 = 3;
   private static final int TEXT_12 = 5;
   private static final int count = ColorHelper.packArgb(255, 96, 96, PvPAssist.TEXT_82);
   private static final long TEXT_13 = 4000L;
   private static final float TEXT_14 = 0.5F;
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final SliderSetting sliderSetting;
   private final SettingsPopup pvpassist;
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final Stopwatch stopwatch;
   private final Stopwatch stopwatch2;
   private final Stopwatch stopwatch3;
   private LivingEntity entity;
   private String text2;
   private float value5;
   private float value22;
   private int count2;
   private float value32;
   private float value42;
   private PvPAssist.PvpAssistHint pvpAssistHint;
   private PvPAssist.PvpAssistHint pvpAssistHint2;
   private final EventListener<Render2DEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private static final String PVPASSIST = "PvPAssist";
   private static final float TEXT_15 = 37.0F;
   private static final float TEXT_16 = 187.0F;
   private static final float TEXT_17 = 100.0F;
   private static final float TEXT_18 = 116.0F;
   private static final float TEXT_19 = 9.0F;
   private static final float TEXT_20 = 12.0F;
   private static final float TEXT_21 = 6.0F;
   private static final float TEXT_22 = -1.0F;
   private static final String PVPASSIST2 = "PvPAssist";
   private static final String SIZE = "Размер";
   private static final String PVP_POMOSCHNIK = "PvP помощник";
   private static final float TEXT_23 = 0.01F;
   private static final float TEXT_24 = 180.0F;
   private static final float TEXT_25 = 260.0F;
   private static final float TEXT_26 = 132.0F;
   private static final float TEXT_27 = 116.0F;
   private static final float TEXT_28 = 116.0F;
   private static final float TEXT_29 = 0.05F;
   private static final float TEXT_30 = 255.0F;
   private static final float TEXT_31 = 18.0F;
   private static final float TEXT_32 = 1000.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.5F;
   private static final String OTKHILSYA_U_TEBYA = "Отхилься у тебя мало ХП";
   private static final long TEXT_35 = 4000L;
   private static final long TEXT_36 = 4000L;
   private static final String U_TEBYA_SKORO = "У тебя скоро сломается броня, Починись!";
   private static final String BYSTREE_BEY_EGO = "Быстрее бей его, у него сейчас хрустнет броня!";
   private static final String POMOGAYU_TEBE_DOMINIROVAT = "Помогаю тебе доминировать в бою";
   private static final float TEXT_37 = 58.0F;
   private static final float TEXT_38 = 58.0F;
   private static final float TEXT_39 = 84.0F;
   private static final float TEXT_40 = 0.999F;
   private static final float TEXT_41 = 0.86F;
   private static final float TEXT_42 = 0.14F;
   private static final float TEXT_43 = 0.86F;
   private static final float TEXT_44 = 0.14F;
   private static final float TEXT_45 = 0.01F;
   private static final float TEXT_46 = 0.2F;
   private static final float TEXT_47 = 255.0F;
   private static final float TEXT_48 = 255.0F;
   private static final float TEXT_49 = 1.2F;
   private static final float TEXT_50 = 0.8F;
   private static final float TEXT_51 = 1.8F;
   private static final float TEXT_52 = 6.0F;
   private static final float TEXT_53 = 0.07F;
   private static final String N = "N";
   private static final float TEXT_54 = 16.0F;
   private static final float TEXT_55 = 24.0F;
   private static final String N2 = "N";
   private static final float TEXT_56 = 20.0F;
   private static final String PVP_POMOSCHNIK2 = "PvP помощник";
   private static final float TEXT_57 = 7.0F;
   private static final float TEXT_58 = 20.0F;
   private static final float TEXT_59 = 42.0F;
   private static final float TEXT_60 = 6.0F;
   private static final float TEXT_61 = 58.0F;
   private static final float TEXT_62 = 0.999F;
   private static final float TEXT_63 = -16.0F;
   private static final float TEXT_64 = 16.0F;
   private static final float TEXT_65 = 0.01F;
   private static final float TEXT_66 = 18.0F;
   private static final float TEXT_67 = 44.0F;
   private static final float TEXT_68 = 255.0F;
   private static final float TEXT_69 = 18.0F;
   private static final float TEXT_70 = 18.0F;
   private static final float TEXT_71 = 6.0F;
   private static final float TEXT_72 = 2.5F;
   private static final float TEXT_73 = 0.12F;
   private static final String TEXT_74 = " ";
   private static final float TEXT_75 = 260.0F;
   private static final String N3 = "N";
   private static final float TEXT_76 = 7.0F;
   private static final float TEXT_77 = 15.0F;
   private static final float TEXT_78 = 14.0F;
   private static final float TEXT_79 = -1.0F;
   private static final float TEXT_80 = 100.0F;
   private static final String TEXT_81 = "%.2fx";
   private static final String HUD_PVPASSIST_WIN = "hud/pvpassist/win";
   private static final String HUD_PVPASSIST_LOSE = "hud/pvpassist/lose";
   private static final double TEXT_82 = 255.0;

   private float maxTextWidth(List<String> var1) {
      float var2 = 0.0F;

      for (String var4 : var1) {
         var2 = Math.max(var2, this.measureText(var4));
      }

      return var2;
   }

   public void onRender2D(Render2DEvent var1) {
      if (this.getHud().getElementy().isOptionEnabled(PVP_POMOSCHNIK) && mc.player != null) {
         RenderContext.setMatrix(new Matrix4f());
         this.value42 = this.sliderSetting.getValue();
         this.updateTarget();
         this.updateHints();
         this.animation3.setTargetValue(1.0F);
         float var2 = this.animation.getValue();
         if (!(var2 < TEXT_23) && this.pvpAssistHint != null) {
            List var3 = this.splitLines(this.pvpAssistHint.text());
            float var4 = Math.clamp(Math.max(this.maxTextWidth(var3), this.getWidth()), TEXT_24 * this.value42, TEXT_25 * this.value42);
            this.animation2.setTargetValue(TEXT_26 * this.value42 + var4);
            float var5 = this.animation2.getValue();
            float var6 = TEXT_27 * this.value42;
            float var7 = this.getValue();
            float var8 = this.getLayoutY();
            float var9 = var7 + TEXT_28 * this.value42;
            float var10 = this.animation3.getValue();
            float var11 = 1.0F + TEXT_29 * (1.0F - var2);
            this.setValue3(var5);
            this.setValue4(var6);
            this.drawBackground();
            RenderContext.setValue(TEXT_30 * var2);
            WorldToScreen.renderQuad(var7, var8, var5, var6, var11);

            try {
               RenderContext.drawGlow(var7, var8, var5, var6, TEXT_31 * this.value42);
               this.renderHint(var10);
               this.renderText(var9, var4);
               this.renderHint2(var9, var4, var10);
               this.renderHint(var5, var6, var10);
            } finally {
               WorldToScreen.project(var7, var8, var5, var6, var11);
               RenderContext.resetValue();
               this.endBatch();
            }
         } else {
            this.resetOffsets();
         }
      } else {
         this.pvpassist.resetToggles();
         this.resetOffsets();
      }
   }

   private int getLineCount() {
      return Math.max(1, Math.round(TEXT_78 * this.value42));
   }

   private float getWidth() {
      int var1 = this.getLineCount();
      return RenderContext.measureTextWidth(Fonts.getIconFontPacket(), N3, var1)
         + TEXT_76 * this.value42
         + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.text2, var1, 0.0F);
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 1 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
         this.pvpassist.updatePosition(var1, var2, this.getScaledWidth());
         return true;
      } else {
         return this.pvpassist.onMouseClicked(var1, var2, var3);
      }
   }

   private int countTotems() {
      int var1 = ItemActionUtil.countItem(Items.TOTEM_OF_UNDYING);
      ItemStack var2 = mc.player.getOffhandItem();
      return var2.is(Items.TOTEM_OF_UNDYING) ? var1 + var2.getCount() : var1;
   }

   public SettingsPopup getPvpassist() {
      return this.pvpassist;
   }

   private int getSegmentCount() {
      return Math.max(1, Math.round(TEXT_77 * this.value42));
   }

   private float measureText(String var1) {
      return Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1, this.getSegmentCount(), 0.0F);
   }

   private void renderHint(PvPAssist.PvpAssistHint var1, float var2, float var3, float var4) {
      if (!(var4 <= TEXT_65)) {
         List var5 = this.splitLines(var1.text());
         float var6 = TEXT_66 * this.value42;
         float var7 = this.getLayoutY() + TEXT_67 * this.value42 + (3 - var5.size()) * var6 / 2.0F + var3;
         int var8 = ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT),
            ThemeManager.getAlpha(ThemeColor.WINDOW_TEXT) / TEXT_68 * var4
         );

         for (int var9 = 0; var9 < var5.size(); var9++) {
            RenderContext.drawText(Fonts.getMediumFontPacket(), (String)var5.get(var9), var2, var7 + var9 * var6, this.getSegmentCount(), var8);
         }
      }
   }

   private void renderHint(PvPAssist.PvpAssistHint var1, float var2, float var3, float var4, float var5) {
      if (!(var5 <= TEXT_45)) {
         float var6 = var2 - var4 / 2.0F;
         float var7 = var3 - var4 / 2.0F;
         float var8 = var4 * TEXT_46;
         int var9 = this.getHintColor(var1);
         this.drawRings(var6, var7, var4, var8, var9, var5);
         RenderContext.drawRoundedRect(
            var6,
            var7,
            var4,
            var4,
            var8,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND_TWO),
               ThemeManager.getAlpha(ThemeColor.WINDOW_BACKGROUND_TWO) / TEXT_47 * var5
            )
         );
         RenderContext.drawTexture(
            var6, var7, var4, var4, var8, new Vector4f(1.0F), ColorHelper.packArgb(255, 255, 255, TEXT_48 * var5), var1.good() ? identifier : identifier2
         );
         RenderContext.drawRoundedRect(var6, var7, var4, var4, TEXT_49 * this.value42, var8, ColorHelper.withAlpha(var9, TEXT_50 * var5));
      }
   }

   private void updateTarget() {
      Object var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      if (var1 == null && this.entity == null && mc.gui.screen() instanceof ChatScreen) {
         var1 = mc.player;
      }

      if (var1 != null) {
         if (var1 != this.entity) {
            this.entity = (LivingEntity)var1;
            this.count2 = 0;
            this.stopwatch.reset();
            this.stopwatch3.setTime(0L);
         }

         this.text2 = ((LivingEntity) var1).getName().getString();
         this.value5 = this.getHealth((LivingEntity)var1);
         this.value22 = this.getArmorDurability((LivingEntity)var1);
      }
   }

   private void renderHint2(float var1, float var2, float var3) {
      RenderContext.pushClipRect(var1 - 2.0F * this.value42, this.getLayoutY() + TEXT_59 * this.value42, var2 + TEXT_60 * this.value42, TEXT_61 * this.value42);
      if (this.pvpAssistHint2 != null && var3 < TEXT_62) {
         this.renderHint(this.pvpAssistHint2, var1, TEXT_63 * this.value42 * var3, 1.0F - var3);
      }

      this.renderHint(this.pvpAssistHint, var1, TEXT_64 * this.value42 * (1.0F - var3), var3);
      RenderContext.popState();
   }

   private float getHealth(LivingEntity var1) {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getScoreboardHP().isEnabled()
         ? Math.max(0.0F, HealthHelper.getEntityHealth(var1))
         : var1.getHealth() + var1.getAbsorptionAmount();
   }

   @Override
   public void render20() {
      this.pvpassist.reset();
   }

   public void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2 && mc.level != null) {
         if (var2.getEventId() == 35) {
            Entity var4 = var2.getEntity(mc.level);
            if (var4 != null) {
               if (var4 == mc.player) {
                  this.stopwatch2.reset();
               } else if (var4 == this.entity) {
                  this.stopwatch3.reset();
               }
            }
         }
      }
   }

   private int getHintColor(PvPAssist.PvpAssistHint var1) {
      return var1.good() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : count;
   }

   private void renderText(float var1, float var2) {
      int var3 = this.getLineCount();
      float var4 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), N, var3);
      RenderContext.pushClipRect(var1, this.getLayoutY() + TEXT_54 * this.value42, var2, TEXT_55 * this.value42);
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         N2,
         var1,
         this.getLayoutY() + TEXT_56 * this.value42,
         var3,
         ThemeManager.getThemeColor2(ThemeColor.MAIN)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         this.text2.isEmpty() ? PVP_POMOSCHNIK2 : this.text2,
         var1 + var4 + TEXT_57 * this.value42,
         this.getLayoutY() + TEXT_58 * this.value42,
         var3,
         ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
      );
      RenderContext.popState();
   }

   @Override
   public void render() {
      this.pvpassist.resetToggles();
   }

   private void pushHint(PvPAssist.PvpAssistHint var1) {
      if (this.pvpAssistHint == null) {
         this.pvpAssistHint = var1;
         this.animation3.snapTo(1.0F);
      } else if (!this.pvpAssistHint.text().equals(var1.text())) {
         this.pvpAssistHint2 = this.pvpAssistHint;
         this.pvpAssistHint = var1;
         this.animation3.snapTo(0.0F);
      }
   }

   private List<String> splitLines(String var1) {
      ArrayList var2 = new ArrayList(3);
      StringBuilder var3 = new StringBuilder();

      for (String var7 : var1.split(TEXT_74)) {
         String var8 = var3.isEmpty() ? var7 : var3 + var7;
         if (!var3.isEmpty() && !(this.measureText(var8) <= TEXT_75 * this.value42)) {
            var2.add(var3.toString());
            var3.setLength(0);
            var3.append(var7);
            if (var2.size() == 3) {
               return var2;
            }
         } else {
            var3.setLength(0);
            var3.append(var8);
         }
      }

      if (!var3.isEmpty()) {
         var2.add(var3.toString());
      }

      return var2;
   }

   private void renderHint(float var1, float var2, float var3) {
      float var4 = this.getValue() + TEXT_69 * this.value42;
      float var5 = var1 - TEXT_70 * this.value42 * 2.0F;
      float var6 = this.getLayoutY() + var2 - TEXT_71 * this.value42;
      float var7 = TEXT_72 * this.value42;
      int var8 = this.pvpAssistHint2 == null ? this.getHintColor(this.pvpAssistHint) : ColorHelper.lerpColor(this.getHintColor(this.pvpAssistHint2), this.getHintColor(this.pvpAssistHint), var3);
      RenderContext.drawRoundedRect(
         var4, var6, var5, var7, var7 / 2.0F, ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), TEXT_73)
      );
      RenderContext.drawRoundedRect(var4, var6, Math.max(var7, var5 * this.value32), var7, var7 / 2.0F, var8);
   }

   private void renderHint(float var1) {
      float var2 = this.getValue() + TEXT_37 * this.value42;
      float var3 = this.getLayoutY() + TEXT_38 * this.value42;
      float var4 = TEXT_39 * this.value42;
      if (this.pvpAssistHint2 != null && var1 < TEXT_40) {
         this.renderHint(this.pvpAssistHint2, var2, var3, var4 * (TEXT_41 + TEXT_42 * (1.0F - var1)), 1.0F - var1);
      }

      this.renderHint(this.pvpAssistHint, var2, var3, var4 * (TEXT_43 + TEXT_44 * var1), var1);
   }

   private float getArmorDurability(LivingEntity var1) {
      float var2 = TEXT_79;

      for (EquipmentSlot var6 : equipmentSlots) {
         ItemStack var7 = var1.getItemBySlot(var6);
         if (!var7.isEmpty() && var7.isDamageableItem() && var7.getMaxDamage() > 0) {
            float var8 = (var7.getMaxDamage() - var7.getDamageValue()) * TEXT_80 / var7.getMaxDamage();
            if (var2 < 0.0F || var8 < var2) {
               var2 = var8;
            }
         }
      }

      return var2;
   }

   private void drawRings(float var1, float var2, float var3, float var4, int var5, float var6) {
      for (int var7 = 5; var7 > 0; var7--) {
         float var8 = var7 * TEXT_51 * this.value42;
         float var9 = 1.0F - var7 / TEXT_52;
         RenderContext.drawRoundedRect(
            var1 - var8, var2 - var8, var3 + var8 * 2.0F, var3 + var8 * 2.0F, var4 + var8, ColorHelper.withAlpha(var5, TEXT_53 * var9 * var6)
         );
      }
   }

   private void resetOffsets() {
      this.setValue3(0.0F);
      this.setValue4(0.0F);
   }

   private List<PvPAssist.PvpAssistHint> getHints() {
      ArrayList var1 = new ArrayList();
      if (!this.text2.isEmpty()) {
         float var2 = this.getHealth(mc.player);
         if (var2 > this.value5 + TEXT_33) {
            var1.add(new PvPAssist.PvpAssistHint(this.text2 + "", true));
         } else if (var2 < this.value5 - TEXT_34) {
            var1.add(new PvPAssist.PvpAssistHint(OTKHILSYA_U_TEBYA, false));
         }

         if (!this.stopwatch3.hasElapsed(TEXT_35)) {
            var1.add(new PvPAssist.PvpAssistHint(this.text2 + "", true));
         }

         if (!this.stopwatch2.hasElapsed(TEXT_36)) {
            var1.add(new PvPAssist.PvpAssistHint(this.countTotems() + "", false));
         }

         float var3 = this.getArmorDurability(mc.player);
         float var4 = this.getHud().getPorogBroni().getValue();
         if (var3 >= 0.0F && this.value22 >= 0.0F) {
            if (var3 < this.value22 && var3 <= var4) {
               var1.add(new PvPAssist.PvpAssistHint(U_TEBYA_SKORO, false));
            } else if (this.value22 < var3 && this.value22 <= var4) {
               var1.add(new PvPAssist.PvpAssistHint(BYSTREE_BEY_EGO, true));
            }
         }
      }

      if (var1.isEmpty() && mc.gui.screen() instanceof ChatScreen) {
         var1.add(new PvPAssist.PvpAssistHint(POMOGAYU_TEBE_DOMINIROVAT, true));
      }

      return var1;
   }

   private void updateHints() {
      List var1 = this.getHints();
      this.animation.setTargetValue(var1.isEmpty() ? 0.0F : 1.0F);
      if (!var1.isEmpty()) {
         long var2 = (long)(this.getHud().getSmenaPodskazok().getValue() * TEXT_32);
         if (var1.size() > 1 && this.stopwatch.hasElapsed(var2, true)) {
            this.count2++;
         }

         this.value32 = var1.size() > 1 ? Math.clamp((float)this.stopwatch.getElapsedMs() / (float)var2, 0.0F, 1.0F) : 1.0F;
         this.pushHint((PvPAssist.PvpAssistHint)var1.get(Math.floorMod(this.count2, var1.size())));
      }
   }

   public PvPAssist(SliderSetting var1) {
      super(PVPASSIST, TEXT_15, TEXT_16, TEXT_17, TEXT_18);
      this.animation = new CategoryAnimation(0.0F, TEXT_19, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_20, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(1.0F, TEXT_21, EasingCurves.doubleTransform6);
      this.stopwatch = new Stopwatch();
      this.stopwatch2 = new Stopwatch();
      this.stopwatch3 = new Stopwatch();
      this.text2 = "";
      this.value22 = TEXT_22;
      this.value32 = 1.0F;
      this.value42 = 1.0F;
      this.eventListener = this::onRender2D;
      this.eventListener2 = this::onPacketReceive;
      this.sliderSetting = var1;
      this.pvpassist = new SettingsPopup(PVPASSIST2, SIZE, var1, var0 -> String.format(Locale.US, TEXT_81, var0));
      this.stopwatch2.setTime(0L);
      this.stopwatch3.setTime(0L);
   }

   private Hud getHud() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud();
   }

   private record PvpAssistHint(String text, boolean good) {
   }
}
