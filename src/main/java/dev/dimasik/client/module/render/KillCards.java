package dev.dimasik.client.module.render;

import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.AntiBot;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.KillCardsHud;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.GuiScaleUtil;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.Fonts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class KillCards extends Module {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(KillCards.HUD_KILLCARDS_LOGO);
   private static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(KillCards.HUD_KILLCARDS_SKULL);
   private static final Identifier identifier3 = IdentifierFactory.getImageIdentifier(KillCards.HUD_KILLCARDS_GLOW);
   private static final Identifier identifier4 = IdentifierFactory.getImageIdentifier(KillCards.HUD_KILLCARDS_BEAM);
   private static final Vector4f color = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);
   private static final int TEXT_5 = 5;
   private static final long TEXT_6 = 300000L;
   private static final long TEXT_7 = 3500L;
   private static final float TEXT_8 = 176.0F;
   private static final float TEXT_9 = 48.0F;
   private static final float TEXT_10 = 32.0F;
   private static final float TEXT_11 = 50.0F;
   private final CheckboxSetting rabotatMobov;
   private final CheckboxSetting glow;
   private final List<KillCards.KillCardEntry> killCardEntryList;
   private final List<KillCards.KillCardAnimation> animationList;
   private final CategoryAnimation animation3;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<Render2DEvent> eventListener4;
   private static final String KILLCARDS = "KillCards";
   private static final String KARTOCHKI_POSLEDNIKH_UBIYSTV = "Карточки последних убийств в стиле CS2";
   private static final String RABOTAT_MOBOV = "Работать на мобов";
   private static final String GLOW = "Свечение";
   private static final float TEXT_12 = 12.0F;
   private static final long TEXT_13 = 300L;
   private static final float TEXT_14 = 0.26F;
   private static final float TEXT_15 = 640.0F;
   private static final float TEXT_16 = 420.0F;
   private static final float TEXT_17 = 18.0F;
   private static final float TEXT_18 = 176.0F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 52.0F;
   private static final float TEXT_21 = 0.01F;
   private static final float TEXT_22 = 0.01F;
   private static final float TEXT_23 = 255.0F;
   private static final float TEXT_24 = 48.0F;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = 176.0F;
   private static final float TEXT_27 = 8.0F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 50.0F;
   private static final float TEXT_31 = 10.0F;
   private static final float TEXT_32 = 0.02F;
   private static final float TEXT_33 = 0.55F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 48.0F;
   private static final float TEXT_36 = 14.0F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 0.52F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 14.0F;
   private static final float TEXT_41 = 5.0F;
   private static final float TEXT_42 = 64.0F;
   private static final float TEXT_43 = 18.0F;
   private static final float TEXT_44 = 0.5F;
   private static final float TEXT_45 = 0.72F;
   private static final float TEXT_46 = 0.45F;
   private static final float TEXT_47 = 0.58F;
   private static final float TEXT_48 = 1.12F;
   private static final float TEXT_49 = 0.22F;
   private static final float TEXT_50 = 0.5F;
   private static final float TEXT_51 = 0.5F;
   private static final float TEXT_52 = 0.38F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 0.55F;
   private static final float TEXT_55 = 1.15F;
   private static final float TEXT_56 = 1.45F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 0.82F;
   private static final float TEXT_59 = 0.02F;
   private static final float TEXT_60 = 86.0F;
   private static final float TEXT_61 = 28.0F;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 0.5F;
   private static final float TEXT_64 = 1.2F;
   private static final float TEXT_65 = 3.8F;
   private static final float TEXT_66 = 1.6F;
   private static final float TEXT_67 = 0.42F;
   private static final float TEXT_68 = 32.0F;
   private static final float TEXT_69 = 50.0F;
   private static final float TEXT_70 = 10.0F;
   private static final long TEXT_71 = 300000L;
   private static final float TEXT_72 = 0.86F;
   private static final float TEXT_73 = 0.14F;
   private static final float TEXT_74 = 1.06F;
   private static final float TEXT_75 = 0.5F;
   private static final float TEXT_76 = 2.2F;
   private static final float TEXT_77 = 2.6F;
   private static final float TEXT_78 = 16.0F;
   private static final float TEXT_79 = 0.5F;
   private static final float TEXT_80 = 0.4F;
   private static final float TEXT_81 = 0.01F;
   private static final float TEXT_82 = 3.4F;
   private static final float TEXT_83 = 205.0F;
   private static final float TEXT_84 = 1.15F;
   private static final float TEXT_85 = 0.7F;
   private static final float TEXT_86 = 0.4F;
   private static final float TEXT_87 = 3.4F;
   private static final float TEXT_88 = 0.84F;
   private static final float TEXT_89 = 0.16F;
   private static final float TEXT_90 = 0.05F;
   private static final float TEXT_91 = 1.4F;
   private static final float TEXT_92 = 1.4F;
   private static final float TEXT_93 = 2.8F;
   private static final float TEXT_94 = 2.8F;
   private static final float TEXT_95 = 2.4F;
   private static final float TEXT_96 = 0.12F;
   private static final float TEXT_97 = 7.2F;
   private static final float TEXT_98 = 0.92F;
   private static final float TEXT_99 = 2.6F;
   private static final float TEXT_100 = 2.8F;
   private static final float TEXT_101 = 2.6F;
   private static final float TEXT_102 = 2.8F;
   private static final float TEXT_103 = 18.5F;
   private static final float TEXT_104 = 0.5F;
   private static final float TEXT_105 = 0.5F;
   private static final float TEXT_106 = 0.4F;
   private static final float TEXT_107 = 0.7F;
   private static final float TEXT_108 = 0.7F;
   private static final float TEXT_109 = 140.0F;
   private static final float TEXT_110 = 0.5F;
   private static final float TEXT_111 = 236.0F;
   private static final float TEXT_112 = 0.58F;
   private static final float TEXT_113 = 0.5F;
   private static final float TEXT_114 = 0.02F;
   private static final float TEXT_115 = 0.5F;
   private static final float TEXT_116 = 0.03F;
   private static final float TEXT_117 = 0.18F;
   private static final float TEXT_118 = 1.15F;
   private static final float TEXT_119 = 0.04F;
   private static final float TEXT_120 = 0.5F;
   private static final float TEXT_121 = 1.5F;
   private static final float TEXT_122 = 1.5F;
   private static final float TEXT_123 = 3.0F;
   private static final float TEXT_124 = 3.0F;
   private static final float TEXT_125 = 0.95F;
   private static final float TEXT_126 = 3.0F;
   private static final float TEXT_127 = 0.5F;
   private static final float TEXT_128 = 0.16F;
   private static final long TEXT_129 = 480L;
   private static final long TEXT_130 = 50L;
   private static final float TEXT_131 = 50.0F;
   private static final long TEXT_132 = 50L;
   private static final float TEXT_133 = 430.0F;
   private static final int TEXT_134 = -16777216;
   private static final long TEXT_135 = 300000L;
   private static final float TEXT_136 = 0.02F;
   private static final String HUD_KILLCARDS_LOGO = "hud/killcards/logo";
   private static final String HUD_KILLCARDS_SKULL = "hud/killcards/skull";
   private static final String HUD_KILLCARDS_GLOW = "hud/killcards/glow";
   private static final String HUD_KILLCARDS_BEAM = "hud/killcards/beam";

   private float getAnimationProgress() {
      if (this.animationList.isEmpty()) {
         return 0.0F;
      }

      long var1 = System.currentTimeMillis() - this.animationList.get(this.animationList.size() - 1).time3;
      if (var1 < 0L || var1 > TEXT_129) {
         return 0.0F;
      }

      if (var1 < TEXT_130) {
         return (float)var1 / TEXT_131;
      }

      float var3 = 1.0F - (float)(var1 - TEXT_132) / TEXT_133;
      return var3 * var3;
   }

   private void renderCard(float var1, float var2, float var3, float var4, float var5, int var6, boolean var7, float var8) {
      int var9 = this.getBackgroundColor();
      boolean var10 = this.glow.getValue();
      float var11 = var7 ? 0.0F : this.getAnimationProgress();
      float var12 = TEXT_24 * var4;
      float var13 = var1 + (var3 - var12) * TEXT_25;
      float var14 = var2 + TEXT_26 * var4 - var12 - TEXT_27 * var4;
      float var15 = var13 + var12 * TEXT_28;
      float var16 = var14 + var12 * TEXT_29;
      float var17 = TEXT_30 * var4;
      float var18 = var14 - var17 + TEXT_31 * var4;
      if (var10 && var11 > TEXT_32) {
         this.renderCard(var15, var18, var17, var16, var12, var4, var9, var8, var11);
      }

      this.renderCard(var1, var3, var5, var16, var4, var9, var8, var10, var11);
      this.renderCards(var15, var14, var4, var6, var7, var9, var8, var10, var11);
      this.renderCard(var13, var14, var12, var9, var8);
   }

   private void updateAnimations() {
      long var1 = System.currentTimeMillis();
      this.animationList.removeIf(var2 -> {
         if (var1 - var2.time3 < TEXT_135) {
            return false;
         }

         var2.animation2.setTargetValue(0.0F);
         return var2.animation2.getValue() < TEXT_136;
      });

      while (this.animationList.size() > 5) {
         this.animationList.remove(0);
      }
   }

   private boolean isCardVisible(LivingEntity var1) {
      KillCards.KillCardEntry var2 = this.findEntry(var1);
      return var2 != null && var2.isVisible() && var2.enabled;
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (this.isEnabled() && mc.level != null) {
         if (var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
            if (var2.getEntity(mc.level) instanceof LivingEntity var4 && this.isValidTarget(var4)) {
               if (this.isCardVisible(var4)) {
                  if (var2.getEventId() == 3) {
                     mc.execute(() -> this.addKillCard(var4));
                  }
               }
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         try {
            Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
            if (var2 != null && var2.isEnabled() && var2.getEntity() instanceof LivingEntity var3 && var3.isAlive()) {
               this.addKill(var3, true);
            }
         } catch (Throwable var6) {
         }

         Iterator var7 = this.killCardEntryList.iterator();

         while (var7.hasNext()) {
            KillCards.KillCardEntry var8 = (KillCards.KillCardEntry)var7.next();
            if (!var8.isVisible()) {
               var7.remove();
            } else {
               LivingEntity var9 = var8.entity;
               boolean var5 = mc.level.getEntity(var9.getId()) == null;
               if ((var9.getHealth() <= 0.0F || !var9.isAlive() || var5) && var8.enabled && !var8.enabled2) {
                  this.addKillCard(var9);
                  var8.setTime(TEXT_13);
               }
            }
         }

         this.killCardEntryList.removeIf(var0 -> !var0.isVisible());
         this.updateAnimations();
      } else {
         this.killCardEntryList.clear();
         this.animationList.clear();
      }
   }

   private KillCards.KillCardEntry findEntry(LivingEntity var1) {
      if (var1 == null) {
         return null;
      }

      for (KillCards.KillCardEntry var3 : this.killCardEntryList) {
         if (var3.entity.getId() == var1.getId()) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      this.killCardEntryList.clear();
      this.reset();
   }

   private void renderCard(float var1, float var2, float var3, float var4, float var5, int var6, float var7, boolean var8, float var9) {
      float var10 = var1 + (var2 - var3) * TEXT_53;
      float var11 = var4 - TEXT_54 * var5;
      float var12 = Math.max(TEXT_55, TEXT_56 * var5);
      float var13 = var3 * TEXT_57;
      int var14 = ColorHelper.withAlpha(var6, 0.0F);
      int var15 = ColorHelper.withAlpha(var6, (var8 ? 1.0F : TEXT_58) * var7);
      RenderContext.drawRect(var10, var11, var13, var12, 0.0F, new Vector4i(var14, var14, var15, var15));
      RenderContext.drawRect(var10 + var13, var11, var13, var12, 0.0F, new Vector4i(var15, var15, var14, var14));
      if (var8 && var9 > TEXT_59) {
         float var16 = (TEXT_60 + TEXT_61 * var9) * var5;
         float var17 = var1 + var2 * TEXT_62;
         RenderContext.drawRoundedRect(
            var17 - var16 * TEXT_63, var11 - TEXT_64 * var5, var16, TEXT_65 * var5, TEXT_66 * var5, ColorHelper.withAlpha(var6, TEXT_67 * var9 * var7)
         );
      }
   }

   private void addKill(LivingEntity var1, boolean var2) {
      if (this.isValidTarget(var1)) {
         for (KillCards.KillCardEntry var4 : this.killCardEntryList) {
            if (var4.entity.getId() == var1.getId()) {
               var4.startCard(var1);
               if (var2) {
                  var4.showCard();
               }

               return;
            }
         }

         if (var2) {
            KillCards.KillCardEntry var5 = new KillCards.KillCardEntry(var1);
            var5.showCard();
            this.killCardEntryList.add(var5);
         }
      }
   }

   private boolean isBot(LivingEntity var1) {
      if (var1 instanceof Player var2) {
         try {
            AntiBot var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot();
            return var3 != null && var3.isEnabled() && var3.playerList.contains(var2);
         } catch (Throwable var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   private void renderCards(float var1, float var2, float var3, int var4, boolean var5, int var6, float var7, boolean var8, float var9) {
      if (var4 > 0) {
         float var10 = TEXT_68 * var3;
         float var11 = TEXT_69 * var3;
         float var12 = var2 - var11 + TEXT_70 * var3;

         for (int var13 = 0; var13 < var4; var13++) {
            float var14 = 1.0F;
            float var15 = var7;
            if (!var5 && var13 < this.animationList.size()) {
               KillCards.KillCardAnimation var16 = this.animationList.get(var13);
               var16.animation.setTargetValue(1.0F);
               boolean var17 = System.currentTimeMillis() - var16.time3 >= TEXT_71;
               var16.animation2.setTargetValue(var17 ? 0.0F : 1.0F);
               var14 = var16.animation.getValue();
               var15 *= var16.animation2.getValue();
            }

            boolean var27 = var13 == var4 - 1;
            float var28 = Math.max(0.0F, var14);
            float var18 = TEXT_72 + TEXT_73 * Math.min(var28, TEXT_74);
            int var19 = var4 - 1 - var13;
            float var20 = var4 == 1 ? 0.0F : ((float)var13 / (var4 - 1) - TEXT_75) * 2.0F;
            float var21 = var10 * var18;
            float var22 = var11 * var18;
            float var23 = var20 * TEXT_76 * var3;
            float var24 = -var19 * TEXT_77 * var3 + (1.0F - Math.min(var28, 1.0F)) * TEXT_78 * var3;
            float var25 = var1 - var21 * TEXT_79 + var23;
            float var26 = var12 + (var11 - var22) + var24;
            this.renderCard(var25, var26, var21, var22, var13 + 1, var27, var6, var15 * Math.min(1.0F, TEXT_80 + var28), var8, var3, var27 ? var9 : 0.0F);
         }
      }
   }

   public KillCards() {
      super(KILLCARDS, KARTOCHKI_POSLEDNIKH_UBIYSTV, Category.RENDER);
      this.rabotatMobov = new CheckboxSetting(RABOTAT_MOBOV, false);
      this.glow = new CheckboxSetting(GLOW, true);
      this.killCardEntryList = new ArrayList<>();
      this.animationList = new ArrayList<>();
      this.animation3 = new CategoryAnimation(0.0F, TEXT_12, EasingCurves.doubleTransform6);
      this.eventListener = this::onInteract;
      this.eventListener2 = this::handlePacket;
      this.eventListener3 = this::onTick;
      this.eventListener4 = this::render;
      this.addSettings(this.rabotatMobov, this.glow);
   }

   private void render(Render2DEvent var1) {
      if (mc.player != null && mc.getWindow() != null) {
         this.updateAnimations();
         float var2 = GuiScaleUtil.getGuiScale();
         float var3 = mc.getWindow().getScreenWidth();
         float var4 = mc.getWindow().getScreenHeight();
         float var5 = Math.min(var3 * TEXT_14, TEXT_15 * var2);
         var5 = Math.max(var5, TEXT_16 * var2);
         float var6 = var5 + TEXT_17 * var2;
         float var7 = TEXT_18 * var2;
         KillCardsHud var8 = this.getHud();
         boolean var9 = mc.gui.screen() instanceof ChatScreen;
         boolean var10 = var9 && this.animationList.isEmpty();
         boolean var11 = !this.animationList.isEmpty() || var10;
         this.animation3.setTargetValue(var11 ? 1.0F : 0.0F);
         float var12 = this.animation3.getValue();
         float var13 = (var3 - var6) * TEXT_19;
         float var14 = var4 - var7 - TEXT_20 * var2;
         float var15 = var8 != null && var8.needsUpdate() ? var8.getValue() : var13;
         float var16 = var8 != null && var8.needsUpdate() ? var8.getLayoutY() : var14;
         if (var8 != null) {
            if (var12 > TEXT_21) {
               var8.updateLayout(var13, var14, var6, var7);
               var15 = var8.getValue();
               var16 = var8.getLayoutY();
            } else {
               var8.setValue3(0.0F);
               var8.setValue4(0.0F);
            }
         }

         if (!(var12 < TEXT_22)) {
            RenderContext.setMatrix(new Matrix4f());
            RenderContext.setValue(TEXT_23 * var12);

            try {
               int var17 = var10 ? 2 : this.animationList.size();
               this.renderCard(var15, var16, var6, var2, var5, var17, var10, var12);
            } finally {
               RenderContext.resetValue();
               RenderContext.setMatrix(new Matrix4f());
            }
         }
      } else {
         this.reset();
      }
   }

   private boolean isValidTarget(LivingEntity var1) {
      if (var1 == null || var1 == mc.player || var1 instanceof ArmorStand) {
         return false;
      } else if (this.isBot(var1)) {
         return false;
      } else {
         return var1 instanceof Player ? true : this.rabotatMobov.getValue();
      }
   }

   private void onInteract(InteractEvent var1) {
      if (this.isEnabled() && var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive()) {
            this.addKill(var2, true);
         }
      }
   }

   private void renderCard(float var1, float var2, float var3, int var4, float var5) {
      RenderContext.drawRoundedRect(var1, var2, var3, var3, var3 * TEXT_110, ColorHelper.packArgb(10, 12, 16, (int)(TEXT_111 * var5)));
      float var6 = var3 * TEXT_112;
      float var7 = var1 + (var3 - var6) * TEXT_113 - var3 * TEXT_114;
      float var8 = var2 + (var3 - var6) * TEXT_115 - var3 * TEXT_116;
      RenderContext.drawRoundedTexture(var7, var8, var6, var6, 0.0F, color, ColorHelper.withAlpha(var4, var5), identifier, FilterMode.LINEAR);
      int var9 = ColorHelper.lerpColor(var4, ColorHelper.packRgb(255, 255, 255), TEXT_117);
      RenderContext.drawRoundedRect(var1, var2, var3, var3, Math.max(TEXT_118, var3 * TEXT_119), var3 * TEXT_120, ColorHelper.withAlpha(var9, var5));
      RenderContext.drawRoundedRect(
         var1 + TEXT_121,
         var2 + TEXT_122,
         var3 - TEXT_123,
         var3 - TEXT_124,
         TEXT_125,
         (var3 - TEXT_126) * TEXT_127,
         ColorHelper.withAlpha(ColorHelper.packRgb(255, 255, 255), TEXT_128 * var5)
      );
   }

   private void renderCard(float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9) {
      float var10 = var8 * var9;
      int var11 = ColorHelper.lerpColor(var7, ColorHelper.packRgb(255, 255, 255), TEXT_33);
      float var12 = var2 + var3 * TEXT_34;
      float var13 = (TEXT_35 + TEXT_36 * var9) * var6;
      RenderContext.drawRoundedTexture(
         var1 - var13 * TEXT_37,
         var12 - var13 * TEXT_38,
         var13,
         var13,
         0.0F,
         color,
         ColorHelper.withAlpha(var7, TEXT_39 * var10),
         identifier3,
         FilterMode.LINEAR
      );
      float var14 = (TEXT_40 + TEXT_41 * var9) * var6;
      float var15 = (TEXT_42 + TEXT_43 * var9) * var6;
      RenderContext.drawRoundedTexture(
         var1 - var14 * TEXT_44,
         var12 - var15 * TEXT_45,
         var14,
         var15,
         var14 * TEXT_46,
         color,
         ColorHelper.withAlpha(var11, TEXT_47 * var10),
         identifier4,
         FilterMode.LINEAR
      );
      float var16 = var5 * (TEXT_48 + TEXT_49 * var9);
      RenderContext.drawRoundedTexture(
         var1 - var16 * TEXT_50,
         var4 - var16 * TEXT_51,
         var16,
         var16,
         0.0F,
         color,
         ColorHelper.withAlpha(var7, TEXT_52 * var10),
         identifier3,
         FilterMode.LINEAR
      );
   }

   private KillCardsHud getHud() {
      try {
         return DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null ? DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor().getKillCardsHud() : null;
      } catch (Throwable var2) {
         return null;
      }
   }

   private void reset() {
      KillCardsHud var1 = this.getHud();
      if (var1 != null) {
         var1.setValue3(0.0F);
         var1.setValue4(0.0F);
      }
   }

   private void addKillCard(LivingEntity var1) {
      if (this.isValidTarget(var1)) {
         KillCards.KillCardEntry var2 = this.findEntry(var1);
         if (var2 != null && var2.isVisible() && var2.enabled && !var2.enabled2) {
            var2.enabled2 = true;
            KillCards.KillCardAnimation var3 = new KillCards.KillCardAnimation();
            var3.animation.snapTo(0.0F);
            this.animationList.add(var3);

            while (this.animationList.size() > 5) {
               this.animationList.remove(0);
            }
         }
      }
   }

   private void renderCard(float var1, float var2, float var3, float var4, int var5, boolean var6, int var7, float var8, boolean var9, float var10, float var11) {
      if (!(var8 < TEXT_81)) {
         RenderContext.drawRoundedRect(var1, var2, var3, var4, TEXT_82 * var10, ColorHelper.packArgb(8, 10, 14, (int)(TEXT_83 * var8)));
         float var12 = Math.max(1.0F, (TEXT_84 + TEXT_85 * var11) * var10);
         int var13 = ColorHelper.lerpColor(var7, ColorHelper.packRgb(255, 255, 255), TEXT_86 * var11);
         RenderContext.drawRoundedRect(var1, var2, var3, var4, var12, TEXT_87 * var10, ColorHelper.withAlpha(var13, (TEXT_88 + TEXT_89 * var11) * var8));
         if (var9 && var11 > TEXT_90) {
            RenderContext.drawRoundedRect(
               var1 + TEXT_91 * var10,
               var2 + TEXT_92 * var10,
               var3 - TEXT_93 * var10,
               var4 - TEXT_94 * var10,
               TEXT_95 * var10,
               ColorHelper.withAlpha(var7, TEXT_96 * var11 * var8)
            );
         }

         float var14 = TEXT_97 * var10;
         int var15 = ColorHelper.withAlpha(var7, TEXT_98 * var8);
         RenderContext.drawRoundedTexture(var1 + TEXT_99 * var10, var2 + TEXT_100 * var10, var14, var14, 0.0F, color, var15, identifier2, FilterMode.LINEAR);
         RenderContext.drawRoundedTexture(
            var1 + var3 - var14 - TEXT_101 * var10, var2 + var4 - var14 - TEXT_102 * var10, var14, var14, 0.0F, color, var15, identifier2, FilterMode.LINEAR
         );
         if (var6) {
            String var16 = String.valueOf(var5);
            int var17 = Math.max(13, Math.round(TEXT_103 * var10));
            float var18 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var16, var17);
            float var19 = var1 + (var3 - var18) * TEXT_104;
            float var20 = var2 + (var4 - var17) * TEXT_105 - TEXT_106 * var10;
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               var16,
               var19 + TEXT_107 * var10,
               var20 + TEXT_108 * var10,
               var17,
               ColorHelper.packArgb(0, 0, 0, (int)(TEXT_109 * var8))
            );
            RenderContext.drawText(Fonts.getMediumFontPacket(), var16, var19, var20, var17, ColorHelper.withAlpha(var7, var8));
         }
      }
   }

   private int getBackgroundColor() {
      return ColorHelper.getRainbowColor(0) | TEXT_134;
   }

   private static final class KillCardEntry {
      public LivingEntity entity;
      public long time;
      public long time2;
      public boolean enabled;
      public boolean enabled2;
      public static final long TEXT_1 = 3500L;
      public static final long TEXT_2 = 3500L;

      public void setTime(long var1) {
         this.time2 = var1;
         this.time = System.currentTimeMillis();
      }

      public void showCard() {
         this.enabled = true;
         this.time = System.currentTimeMillis();
      }

      public KillCardEntry(LivingEntity var1) {
         this.time2 = TEXT_1;
         this.startCard(var1);
      }

      public boolean isVisible() {
         return this.entity != null && System.currentTimeMillis() - this.time < this.time2;
      }

      public void startCard(LivingEntity var1) {
         this.entity = var1;
         this.time = System.currentTimeMillis();
         this.time2 = TEXT_2;
         if (var1.getHealth() > 0.0F) {
            this.enabled2 = false;
         }
      }
   }

   private static final class KillCardAnimation {
      public final long time3 = System.currentTimeMillis();
      public final CategoryAnimation animation;
      public final CategoryAnimation animation2;
      public static final float TEXT_3 = 6.0F;
      public static final float TEXT_4 = 10.0F;

      public KillCardAnimation() {
         this.animation = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform27);
         this.animation2 = new CategoryAnimation(1.0F, TEXT_4, EasingCurves.doubleTransform5);
      }
   }
}
