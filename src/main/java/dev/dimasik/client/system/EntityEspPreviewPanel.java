package dev.dimasik.client.system;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.Window;
import dev.dimasik.client.module.render.EntityEspModule;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class EntityEspPreviewPanel implements MinecraftAccess {
   private static final float TEXT_1 = 0.0F;
   private static final float TEXT_2 = 0.0F;
   private static final float TEXT_3 = 48.0F;
   private static final float TEXT_4 = 0.97F;
   private static final float TEXT_5 = 70.0F;
   private static final float TEXT_6 = 25.0F;
   private static final float TEXT_7 = 3.0F;
   private static final float TEXT_8 = 4.0F;
   private static final float TEXT_9 = 0.8F;
   private static final float TEXT_10 = 10.0F;
   private static final float TEXT_11 = 12.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 26.0F;
   private final ClickGuiScreen clickGuiScreen;
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final ArrayList<SettingComponent<? extends Setting<?>>> settingComponentList;
   private EntityEspModule module;
   private EntityEspStyle entityEspStyle;
   private EntityEspPreviewPanel.EspPreviewCategory espPreviewCategory;
   private EntityEspPreviewPanel.EntityEspPreviewTarget entityEspPreviewTarget;
   private final CategoryAnimation[] animations;
   private EntityEspPreviewPanel.EspPreviewCategory espPreviewCategory2;
   private RemotePlayer remotePlayer;
   private Zombie zombie;
   private Villager villager;
   private ItemEntity itemEntity;
   private int count2;
   private boolean enabled;
   private boolean enabled2;
   private float value;
   private float value2;
   private long time;
   private long time2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private boolean enabled3;
   private boolean enabled4;
   private static final float TEXT_14 = 5.5F;
   private static final float TEXT_15 = 10.0F;
   private static final float TEXT_16 = 14.0F;
   private static final float TEXT_17 = 170.0F;
   private static final float TEXT_18 = 170.0F;
   private static final float TEXT_19 = 180.0F;
   private static final float TEXT_20 = 60.0F;
   private static final float TEXT_21 = 344.0F;
   private static final float TEXT_22 = 20.0F;
   private static final float TEXT_23 = 324.0F;
   private static final float TEXT_24 = 324.0F;
   private static final float TEXT_25 = 16.0F;
   private static final float TEXT_26 = 162.0F;
   private static final float TEXT_27 = 18.0F;
   private static final float TEXT_28 = 0.029999971F;
   private static final float TEXT_29 = 0.97F;
   private static final float TEXT_30 = 0.029999971F;
   private static final float TEXT_31 = 48.0F;
   private static final float TEXT_32 = 48.0F;
   private static final String ENTITYESPMODULE = "EntityEspModule";
   private static final float TEXT_33 = 184.0F;
   private static final float TEXT_34 = 12.0F;
   private static final String PODSVECHIVAET_VYBRANNYE_SUSCHNOSTI = "Подсвечивает выбранные сущности";
   private static final float TEXT_35 = 184.0F;
   private static final float TEXT_36 = 12.0F;
   private static final float TEXT_37 = 23.5F;
   private static final float TEXT_38 = 170.0F;
   private static final float TEXT_39 = 170.0F;
   private static final float TEXT_40 = 314.0F;
   private static final float TEXT_41 = 28.0F;
   private static final float TEXT_42 = 70.0F;
   private static final float TEXT_43 = 8.0F;
   private static final double TEXT_44 = 32.0;
   private static final float TEXT_45 = 32.0F;
   private static final float TEXT_46 = 12.0F;
   private static final float TEXT_47 = 10.0F;
   private static final float TEXT_48 = 5.0F;
   private static final float TEXT_49 = 10.0F;
   private static final float TEXT_50 = 12.0F;
   private static final float TEXT_51 = 3.0F;
   private static final float TEXT_52 = 32.0F;
   private static final double TEXT_53 = 29.0;
   private static final float TEXT_54 = 0.01F;
   private static final float TEXT_55 = 1.4F;
   private static final float TEXT_56 = 3.2F;
   private static final float TEXT_57 = 3.2F;
   private static final float TEXT_58 = 0.5F;
   private static final float TEXT_59 = 0.5F;
   private static final float TEXT_60 = 2.2F;
   private static final float TEXT_61 = -1.0F;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 0.5F;
   private static final float TEXT_64 = 0.5F;
   private static final float TEXT_65 = 0.001F;
   private static final float TEXT_66 = 170.0F;
   private static final float TEXT_67 = 170.0F;
   private static final float TEXT_68 = 314.0F;
   private static final float TEXT_69 = 70.0F;
   private static final float TEXT_70 = 3.0F;
   private static final float TEXT_71 = 35.0F;
   private static final float TEXT_72 = 28.0F;
   private static final float TEXT_73 = 44.0F;
   private static final float TEXT_74 = -4.0F;
   private static final float TEXT_75 = 73.0F;
   private static final double TEXT_76 = 70.0;
   private static final double TEXT_77 = 25.0;
   private static final float TEXT_78 = 70.0F;
   private static final float TEXT_79 = 25.0F;
   private static final float TEXT_80 = 5.0F;
   private static final float TEXT_81 = 11.0F;
   private static final float TEXT_82 = 35.0F;
   private static final float TEXT_83 = 7.0F;
   private static final float TEXT_84 = 170.0F;
   private static final float TEXT_85 = 324.0F;
   private static final float TEXT_86 = 170.0F;
   private static final float TEXT_87 = 12.0F;
   private static final float TEXT_88 = 76.0F;
   private static final float TEXT_89 = 120.0F;
   private static final float TEXT_90 = 24.0F;
   private static final float TEXT_91 = 40.0F;
   private static final float TEXT_92 = 88.0F;
   private static final String SETTINGS = "Настройки: ";
   private static final float TEXT_93 = 22.0F;
   private static final float TEXT_94 = 18.0F;
   private static final float TEXT_95 = 22.0F;
   private static final float TEXT_96 = 15.0F;
   private static final float TEXT_97 = 0.2F;
   private static final float TEXT_98 = 0.001F;
   private static final float TEXT_99 = 5.0F;
   private static final float TEXT_100 = 0.001F;
   private static final float TEXT_101 = 18.0F;
   private static final float TEXT_102 = 125.0F;
   private static final float TEXT_103 = 150.0F;
   private static final float value10 = (float) Math.PI;
   private static final int TEXT_104 = 15728880;
   private static final float TEXT_105 = 180.0F;
   private static final float TEXT_106 = -0.0F;
   private static final float TEXT_107 = 0.05F;
   private static final float TEXT_108 = 20.0F;
   private static final int TEXT_109 = -2147483647;
   private static final float TEXT_110 = 170.0F;
   private static final float TEXT_111 = 170.0F;
   private static final float TEXT_112 = 314.0F;
   private static final float TEXT_113 = 28.0F;
   private static final float TEXT_114 = 70.0F;
   private static final float TEXT_115 = 0.01F;
   private static final float TEXT_116 = 3.0F;
   private static final float TEXT_117 = 44.0F;
   private static final float TEXT_118 = -4.0F;
   private static final float TEXT_119 = 3.0F;
   private static final double TEXT_120 = 25.0;
   private static final float TEXT_121 = 8.0F;
   private static final double TEXT_122 = 32.0;
   private static final float TEXT_123 = 26.0F;
   private static final float value11 = 1.0E9F;
   private static final float TEXT_124 = 0.05F;
   private static final float TEXT_125 = 0.8F;
   private static final float TEXT_126 = -10.0F;
   private static final float TEXT_127 = 0.01F;
   private static final float TEXT_128 = 162.0F;
   private static final float TEXT_129 = 18.0F;
   private static final float TEXT_130 = 125.0F;
   private static final float TEXT_131 = 150.0F;
   private static final double TEXT_132 = 250.0;
   private static final double TEXT_133 = 300.0;
   private static final float value12 = 5.0E7F;
   private static final float TEXT_134 = 360.0F;
   private static final float TEXT_135 = 180.0F;
   private static final float TEXT_136 = 360.0F;
   private static final float TEXT_137 = -180.0F;
   private static final float TEXT_138 = 360.0F;
   private static final float TEXT_139 = 10.0F;
   private static final int TEXT_140 = 16777215;
   private static final int TEXT_141 = 16777215;
   private static final int TEXT_142 = 16777215;

   private void createPreviewPlayer() {
      final PlayerSkin var1 = mc.player.getSkin();
      ClientLevel var10004 = mc.level;
      UUID var10007 = UUID.randomUUID();
      Object var10008 = null;
      var10008 = null;
      this.remotePlayer = new RemotePlayer(var10004, new GameProfile(var10007, "Unavailable")) {
         public PlayerSkin getSkin() {
            return var1;
         }
      };
      this.remotePlayer.setHealth(TEXT_108);
      this.remotePlayer.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
      this.remotePlayer.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.TOTEM_OF_UNDYING));
      this.remotePlayer.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.NETHERITE_HELMET));
      this.remotePlayer.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));
      this.remotePlayer.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.NETHERITE_LEGGINGS));
      this.remotePlayer.setItemSlot(EquipmentSlot.FEET, new ItemStack(Items.NETHERITE_BOOTS));
      this.zombie = new Zombie(EntityTypes.ZOMBIE, mc.level);
      this.villager = new Villager(EntityTypes.VILLAGER, mc.level);
      this.itemEntity = new EntityEspPreviewPanel.PreviewItemEntity(mc.level, new ItemStack(Items.ENDER_PEARL, 16));
      this.itemEntity.setNoGravity(true);
      this.itemEntity.setNeverPickUp();
      int var2 = TEXT_109;

      for (Entity var6 : new Entity[]{this.remotePlayer, this.zombie, this.villager, this.itemEntity}) {
         while (mc.level.getEntity(var2) != null) {
            var2++;
         }

         var6.setId(var2++);
      }
   }

   private void drawLine(float var1, float var2, float var3, float var4, int var5) {
      float var6 = (var1 + var3) * TEXT_58;
      float var7 = (var2 + var4) * TEXT_59;
      float var8 = TEXT_60;
      float var9 = (float)Math.hypot(var3 - var1, var4 - var2) + var8;
      float var10 = mc.getWindow().getScreenWidth();
      float var11 = mc.getWindow().getScreenHeight();
      float var12 = var6 * 2.0F / var10 - 1.0F;
      float var13 = 1.0F - var7 * 2.0F / var11;
      Matrix4f var14 = RenderContext.getMatrix();
      Matrix4f var15 = new Matrix4f(var14);

      try {
         var14.translate(var12, var13, 0.0F)
            .scale(1.0F / var10, TEXT_61 / var11, 1.0F)
            .rotateZ((float)Math.atan2(var4 - var2, var3 - var1))
            .scale(var10, -var11, 1.0F)
            .translate(-var12, -var13, 0.0F);
         RenderContext.drawRoundedRect(var6 - var9 * TEXT_62, var7 - var8 * TEXT_63, var9, var8, var8 * TEXT_64, var5);
      } finally {
         var14.set(var15);
      }
   }

   private void selectCategory(EntityEspPreviewPanel.EspPreviewCategory var1) {
      if (var1 != this.espPreviewCategory) {
         this.espPreviewCategory2 = this.espPreviewCategory;
         this.count2 = Integer.compare(var1.ordinal(), this.espPreviewCategory.ordinal());
         if (this.count2 == 0) {
            this.count2 = 1;
         }

         this.espPreviewCategory = var1;
         this.animation.snapTo(0.0F);
      }
   }

   private void render(float var1, float var2, float var3) {
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), ENTITYESPMODULE, var1 + TEXT_33, var2 + TEXT_34, 15, ThemeManager.getThemeColor2(ThemeColor.TEXT)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         Translator.translate(PODSVECHIVAET_VYBRANNYE_SUSCHNOSTI),
         var1 + TEXT_35,
         var2 + TEXT_36 + TEXT_37,
         13,
         ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT)
      );
   }

   private void renderPreview(GuiGraphicsExtractor var1, EntityEspPreviewPanel.EspPreviewCategory var2, float var3, float var4, float var5, float var6) {
      if (!(var6 <= TEXT_100)) {
         Entity var7 = this.getEntity(var2);
         EntityEspStyle var8 = this.getStyle(var2);
         if (var7 != null && var8 != null) {
            this.renderPreview(var1, var7, var8, var3, var4, var2.count, var5, var6);
            float var9 = var4 + (1.0F - var5) * var2.count;
            float var10 = var9 - var2.count * var5 - TEXT_101;
            if (var8.getCheckboxSetting().getValue()) {
               this.module.getEntityEspOverlay().renderEntity(var7, var8, var3, var10, var6);
            }
         }
      }
   }

   private void updateRotation(float var1) {
      long var2 = System.nanoTime();
      float var4 = this.time == 0L ? 0.0F : Math.min((float)(var2 - this.time) / value11, TEXT_124);
      this.time = var2;
      if (this.enabled2) {
         boolean var5 = GLFW.glfwGetMouseButton(mc.getWindow().handle(), 1) == 1;
         if (!var5) {
            this.enabled2 = false;
         } else {
            float var6 = var1 - this.value2;
            this.value = wrapAngle(this.value + var6 * TEXT_125);
         }

         this.value2 = var1;
      }

      if (!this.enabled2 && var4 > 0.0F) {
         float var7 = 1.0F - (float)Math.exp(TEXT_126 * var4);
         this.value = this.value + (0.0F - this.value) * var7;
         if (Math.abs(this.value) < TEXT_127) {
            this.value = 0.0F;
         }
      }
   }

   private boolean onClick(float var1, float var2, int var3) {
      for (SettingComponent var5 : this.settingComponentList) {
         if (var5 instanceof MultiChoiceComponent var6 && var6.isEnabled()) {
            var6.mouseClicked3(var1, var2, var3);
            if (var6.getAnimation().isMoving()) {
               var6.onMouseClick(var1, var2, var3);
            }

            return true;
         }
      }

      boolean var7 = false;

      for (SettingComponent var10 : this.settingComponentList) {
         if (var10.mouseClicked3(var1, var2, var3)) {
            var7 = true;
            break;
         }
      }

      if (!var7 && !this.isHovered(var1, var2)) {
         return false;
      }

      for (SettingComponent var11 : this.settingComponentList) {
         if (var11.getAnimation().isMoving()) {
            var11.onMouseClick(var1, var2, var3);
         }
      }

      return true;
   }

   private void render(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.updateStyle();
      if (this.entityEspStyle != null) {
         float var8 = var3 - TEXT_84;
         float var9 = var8 - TEXT_85;
         float var10 = var1 + TEXT_86 + TEXT_87;
         float var11 = var2 + TEXT_88;
         float var12 = Math.max(TEXT_89, var9 - TEXT_90);
         float var13 = Math.max(TEXT_91, var4 - TEXT_92);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translate(SETTINGS) + Translator.translate(this.entityEspStyle.getText()),
            var10,
            var11,
            13,
            ThemeManager.getThemeColor2(ThemeColor.TEXT)
         );
         this.value6 = var10;
         this.value7 = var11 + TEXT_93;
         this.value8 = var12;
         this.value9 = Math.max(TEXT_94, var13 - TEXT_95);
         this.value4 = Math.clamp(this.value4, 0.0F, this.value5);
         this.animation3.setTargetValue(this.value4);
         this.value3 = this.animation3.getValue();
         RenderContext.pushClipRect(this.value6, this.value7, this.value8 + TEXT_96, this.value9);
         float var14 = 0.0F;

         for (SettingComponent var16 : this.settingComponentList) {
            var16.getAnimation().setup(0.0F, 1.0F, TEXT_97, EasingFunctions.easingFunction2, var7);
            float var17 = Math.clamp(var16.getAnimation().getValue6(), 0.0F, 1.0F);
            if (!(var17 <= TEXT_98)) {
               var16.setValue6(this.value6);
               var16.setValue2(this.value7 + var14 - this.value3);
               var16.setValue3(this.value8);
               if (var16.getValue2() + var16.getValue4() >= this.value7 && var16.getValue2() <= this.value7 + this.value9) {
                  float var18 = RenderContext.getValue();
                  RenderContext.setValue(var18 * var17);
                  var16.render4(var5, var6, var7);
                  RenderContext.setValue(var18);
               }

               var14 += (var16.getValue4() + TEXT_99) * var17;
            }
         }

         RenderContext.popState();
         this.value5 = Math.max(0.0F, var14 - this.value9);
         this.value4 = Math.clamp(this.value4, 0.0F, this.value5);
         if (this.value5 <= 0.0F) {
            this.reset37();
         } else if (this.value3 > this.value5) {
            this.value3 = this.value5;
            this.animation3.snapTo(this.value5);
         }
      }
   }

   private void renderCategories(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var1 + TEXT_38 + var3 - TEXT_39 - TEXT_40;
      float var7 = var2 + TEXT_41;
      EntityEspPreviewPanel.EspPreviewCategory[] var8 = EntityEspPreviewPanel.EspPreviewCategory.values();
      float var9 = TEXT_42;
      boolean var10 = false;

      for (int var11 = 0; var11 < var8.length; var11++) {
         EntityEspPreviewPanel.EspPreviewCategory var12 = var8[var11];
         float var13 = var6 + var11 * (var9 + TEXT_43);
         boolean var14 = this.espPreviewCategory == var12;
         boolean var15 = WorldToScreen.isPointInRect(var4, var5, var13, var7, var9, TEXT_44);
         if (var12 == EntityEspPreviewPanel.EspPreviewCategory.PLAYERS) {
            var10 = var15;
         }

         int var16;
         if (var14) {
            var16 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
         } else {
            var16 = ThemeManager.getThemeColor2(ThemeColor.OUTLINE);
         }

         RenderContext.drawRoundedRect(var13, var7 + TEXT_45, var9, 1.0F, 0.0F, var16);
         int var17 = var14 ? ThemeManager.getThemeColor2(ThemeColor.TEXT) : ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT);
         String var18 = Translator.translate(var12.text2);
         float var19 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var18, TEXT_46, 0.0F);
         boolean var20 = var12 == EntityEspPreviewPanel.EspPreviewCategory.PLAYERS;
         float var21 = TEXT_47;
         float var22 = TEXT_48;
         float var23 = var19 + (var20 ? var22 + var21 : 0.0F);
         float var24 = var13 + (var9 - var23) / 2.0F;
         float var25 = var7 + TEXT_49;
         RenderContext.drawText(Fonts.getMediumFontPacket(), var18, var24, var25, 12, var17);
         if (var20) {
            float var26 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
            int var27 = lerpColor(var17, ThemeManager.getThemeColor2(ThemeColor.MAIN), var15 ? 1.0F : var26);
            float var28 = var25 + Fonts.getMediumFontPacket().getBitmapFont().getWidth(var18, TEXT_50);
            this.drawCross(var24 + var19 + var22 + var21 / 2.0F, var28, var26, var27);
         }
      }

      float var29 = EntityEspPreviewPanel.EntityEspPreviewTarget.values().length * var9 + (EntityEspPreviewPanel.EntityEspPreviewTarget.values().length - 1) * TEXT_51;
      float var30 = var6 + var9 / 2.0F - var29 / 2.0F;
      boolean var31 = WorldToScreen.isPointInRect(var4, var5, var30, var7 + TEXT_52, var29, TEXT_53);
      boolean var32 = this.enabled || this.espPreviewCategory != EntityEspPreviewPanel.EspPreviewCategory.PLAYERS && (var10 || this.animation2.getValue() > TEXT_54 && var31);
      this.animation2.setTargetValue(var32 ? 1.0F : 0.0F);
   }

   private static int scaleAlpha(int var0, float var1) {
      int var2 = var0 >>> 24;
      if (var2 == 0 && (var0 & TEXT_141) != 0) {
         var2 = 255;
      }

      int var3 = Math.round(var2 * Math.clamp(var1, 0.0F, 1.0F));
      return var3 << 24 | var0 & TEXT_142;
   }

   private void render(float var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
      if (!(var6 <= TEXT_65)) {
         EntityEspPreviewPanel.EntityEspPreviewTarget[] var7 = EntityEspPreviewPanel.EntityEspPreviewTarget.values();
         float var8 = var1 + TEXT_66 + var3 - TEXT_67 - TEXT_68;
         float var9 = var7.length * TEXT_69 + (var7.length - 1) * TEXT_70;
         float var10 = var8 + TEXT_71 - var9 / 2.0F;
         float var11 = var2 + TEXT_72 + TEXT_73;
         float var12 = (1.0F - var6) * TEXT_74;

         for (int var13 = 0; var13 < var7.length; var13++) {
            EntityEspPreviewPanel.EntityEspPreviewTarget var14 = var7[var13];
            float var15 = var10 + var13 * TEXT_75;
            float var16 = var11 + var12;
            boolean var17 = WorldToScreen.isPointInRect(var4, var5, var15, var16, TEXT_76, TEXT_77);
            boolean var18 = this.entityEspPreviewTarget == var14;
            CategoryAnimation var19 = this.animations[var13];
            var19.setTargetValue(!var18 && !var17 ? 0.0F : 1.0F);
            float var20 = Math.clamp(var19.getValue(), 0.0F, 1.0F);
            int var21 = lerpColor(ThemeManager.getThemeColor2(ThemeColor.OUTLINE), ThemeManager.getThemeColor2(ThemeColor.MAIN), var20);
            int var22 = lerpColor(
               ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT), ThemeManager.getThemeColor2(ThemeColor.TEXT), var20
            );
            RenderContext.drawRoundedRect(var15, var16, TEXT_78, TEXT_79, TEXT_80, scaleAlpha(var21, var6));
            String var23 = Translator.translate(var14.text);
            float var24 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var23, TEXT_81, 0.0F);
            RenderContext.drawText(Fonts.getMediumFontPacket(), var23, var15 + TEXT_82 - var24 / 2.0F, var16 + TEXT_83, 11, scaleAlpha(var22, var6));
         }
      }
   }

   private static int lerpColor(int var0, int var1, float var2) {
      float var3 = Math.clamp(var2, 0.0F, 1.0F);
      int var4 = fixAlpha(var0);
      int var5 = fixAlpha(var1);
      int var6 = Math.round(var4 + (var5 - var4) * var3);
      int var7 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3);
      int var8 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3);
      int var9 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
      return var6 << 24 | var7 << 16 | var8 << 8 | var9;
   }

   public boolean handleKey(int var1) {
      if (!this.isActive()) {
         return false;
      }

      for (SettingComponent var3 : this.settingComponentList) {
         var3.handleKeyInput(var1);
      }

      if (var1 == 256) {
         this.reset31();
         return true;
      } else {
         return true;
      }
   }

   private boolean isHovered(float var1, float var2) {
      return WorldToScreen.isPointInRect(var1, var2, this.value6, this.value7, this.value8, this.value9);
   }

   public void update() {
      if (this.isActive()) {
         this.updateStyle();

         for (SettingComponent var2 : this.settingComponentList) {
            var2.getAnimation().update(var2.getT3().getVisiblePredicate().getAsBoolean());
            var2.onValueChanged2();
         }
      }
   }

   public EntityEspPreviewPanel(ClickGuiScreen var1) {
      this.animation = new CategoryAnimation(1.0F, TEXT_14, EasingCurves.doubleTransform16);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_15, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_16, EasingCurves.doubleTransform6);
      this.settingComponentList = new ArrayList<>();
      this.espPreviewCategory = EntityEspPreviewPanel.EspPreviewCategory.PLAYERS;
      this.entityEspPreviewTarget = EntityEspPreviewPanel.EntityEspPreviewTarget.SELF;
      this.animations = createAnimations();
      this.count2 = 1;
      this.clickGuiScreen = var1;
   }

   private static float wrapAngle(float var0) {
      float var1 = var0 % TEXT_134;
      if (var1 >= TEXT_135) {
         var1 -= TEXT_136;
      }

      if (var1 < TEXT_137) {
         var1 += TEXT_138;
      }

      return var1;
   }

   private EntityEspStyle getStyle() {
      return this.getStyle(this.espPreviewCategory);
   }

   public boolean handleClick(double var1, double var3, double var5) {
      if (!this.isActive()) {
         return false;
      }

      for (SettingComponent var8 : this.settingComponentList) {
         if (var8.mouseClicked2((float)var1, (float)var3, var5)) {
            return true;
         }
      }

      if (this.isHovered((float)var1, (float)var3) && !(this.value5 <= 0.0F)) {
         this.value4 = Math.clamp(this.value4 - (float)var5 * TEXT_123, 0.0F, this.value5);
         return true;
      } else {
         return false;
      }
   }

   private void enableComponents() {
      for (SettingComponent var2 : this.settingComponentList) {
         var2.setEnabled();
      }
   }

   private static int fixAlpha(int var0) {
      int var1 = var0 >>> 24;
      return var1 == 0 && (var0 & TEXT_140) != 0 ? 255 : var1;
   }

   public boolean mouseClicked(String var1, int var2, int var3) {
      if (!this.isActive()) {
         return false;
      }

      for (SettingComponent var5 : this.settingComponentList) {
         var5.incrementValue(var1, var2, var3);
      }

      return true;
   }

   private static CategoryAnimation[] createAnimations() {
      EntityEspPreviewPanel.EntityEspPreviewTarget[] var0 = EntityEspPreviewPanel.EntityEspPreviewTarget.values();
      CategoryAnimation[] var1 = new CategoryAnimation[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = new CategoryAnimation(
            var2 == EntityEspPreviewPanel.EntityEspPreviewTarget.SELF.ordinal() ? 1.0F : 0.0F, TEXT_139, EasingCurves.doubleTransform6
         );
      }

      return var1;
   }

   private void handleDrag(float var1, float var2) {
      if (this.enabled3) {
         boolean var3 = GLFW.glfwGetMouseButton(mc.getWindow().handle(), 0) == 1;
         if (!var3) {
            this.renderSettings(var1, var2, 0);
            this.enabled3 = false;
         }
      }
   }

   public boolean isActive() {
      return this.enabled4 && this.module != null;
   }

   public boolean onMouse(double var1, double var3, int var5) {
      if (!this.isActive()) {
         return false;
      }

      if (var5 == 1) {
         if (!this.isOverClose((float)var1, (float)var3)) {
            return false;
         }

         this.enabled2 = true;
         this.value2 = (float)var1;
         this.time = System.nanoTime();
         return true;
      } else {
         if (var5 != 0) {
            return false;
         }

         if (this.onClick((float)var1, (float)var3, var5)) {
            this.enabled3 = true;
            return true;
         }

         float var6 = this.clickGuiScreen.getGuiX();
         float var7 = this.clickGuiScreen.getGuiY();
         float var8 = this.clickGuiScreen.getGuiWidth();
         float var9 = var6 + TEXT_110 + var8 - TEXT_111 - TEXT_112;
         float var10 = var7 + TEXT_113;
         EntityEspPreviewPanel.EspPreviewCategory[] var11 = EntityEspPreviewPanel.EspPreviewCategory.values();
         float var12 = TEXT_114;
         if (this.animation2.getValue() > TEXT_115) {
            float var13 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
            EntityEspPreviewPanel.EntityEspPreviewTarget[] var14 = EntityEspPreviewPanel.EntityEspPreviewTarget.values();
            float var15 = var14.length * var12 + (var14.length - 1) * TEXT_116;
            float var16 = var9 + var12 / 2.0F - var15 / 2.0F;
            float var17 = var10 + TEXT_117;
            float var18 = (1.0F - var13) * TEXT_118;
            float var19 = var17 + var18;

            for (int var20 = 0; var20 < var14.length; var20++) {
               float var21 = var16 + var20 * (var12 + TEXT_119);
               if (WorldToScreen.isPointInRect((float)var1, (float)var3, var21, var19, var12, TEXT_120)) {
                  this.entityEspPreviewTarget = var14[var20];
                  this.enabled = false;
                  this.selectCategory(EntityEspPreviewPanel.EspPreviewCategory.PLAYERS);
                  return true;
               }
            }
         }

         for (int var22 = 0; var22 < var11.length; var22++) {
            float var23 = var9 + var22 * (var12 + TEXT_121);
            if (WorldToScreen.isPointInRect((float)var1, (float)var3, var23, var10, var12, TEXT_122)) {
               EntityEspPreviewPanel.EspPreviewCategory var24 = var11[var22];
               if (var24 == EntityEspPreviewPanel.EspPreviewCategory.PLAYERS && this.espPreviewCategory == EntityEspPreviewPanel.EspPreviewCategory.PLAYERS) {
                  this.enabled = !this.enabled;
                  return true;
               }

               this.enabled = false;
               this.selectCategory(var24);
               if (var24 == EntityEspPreviewPanel.EspPreviewCategory.PLAYERS) {
                  this.animation2.snapTo(0.0F);
               }

               return true;
            }
         }

         return true;
      }
   }

   private float getFadeProgress() {
      return this.time2 == 0L ? 0.0F : (float)(System.nanoTime() - this.time2) / value12;
   }

   private Entity getEntity(EntityEspPreviewPanel.EspPreviewCategory var1) {
      return (Entity)(switch (var1) {
         case PLAYERS -> this.remotePlayer;
         case MOBS -> this.zombie;
         case VILLAGERS -> this.villager;
         case ITEMS -> this.itemEntity;
      });
   }

   public void openPreview(EntityEspModule var1) {
      if (var1 != null && mc.level != null && mc.player != null) {
         this.module = var1;
         this.espPreviewCategory = EntityEspPreviewPanel.EspPreviewCategory.PLAYERS;
         this.espPreviewCategory2 = null;
         this.animation.snapTo(1.0F);
         this.animation2.snapTo(0.0F);
         this.updateAnimations();
         this.enabled = false;
         this.entityEspStyle = null;
         this.reset37();
         this.value5 = 0.0F;
         this.enabled3 = false;
         this.reset();
         this.time2 = System.nanoTime();
         this.enabled4 = true;
         this.createPreviewPlayer();
      }
   }

   private void updateComponents(float var1, float var2, float var3) {
      for (SettingComponent var5 : this.settingComponentList) {
         if (var5.getAnimation().isMoving()) {
            var5.render(var1, var2, var3);
         }
      }
   }

   public EntityEspPreviewPanel.EntityEspPreviewTarget getEntityEspPreviewTarget() {
      return this.entityEspPreviewTarget;
   }

   public static boolean isPreviewItem(ItemEntity var0) {
      return var0 instanceof EntityEspPreviewPanel.PreviewItemEntity;
   }

   public void reset31() {
      this.enableComponents();
      this.settingComponentList.clear();
      this.entityEspStyle = null;
      this.enabled4 = false;
      this.module = null;
      this.espPreviewCategory2 = null;
      this.remotePlayer = null;
      this.zombie = null;
      this.villager = null;
      this.itemEntity = null;
      this.animation.snapTo(1.0F);
      this.animation2.snapTo(0.0F);
      this.updateAnimations();
      this.enabled = false;
      this.reset37();
      this.value5 = 0.0F;
      this.enabled3 = false;
      this.reset();
      this.time2 = 0L;
   }

   private void updateAnimations() {
      for (int var1 = 0; var1 < this.animations.length; var1++) {
         float var2 = var1 == this.entityEspPreviewTarget.ordinal() ? 1.0F : 0.0F;
         this.animations[var1].snapTo(var2);
      }
   }

   public boolean handleKey2(int var1) {
      if (!this.isActive()) {
         return false;
      }

      for (SettingComponent var3 : this.settingComponentList) {
         var3.onKeyReleased(var1);
      }

      return true;
   }

   private void renderPreview(GuiGraphicsExtractor var1, Entity var2, EntityEspStyle var3, float var4, float var5, int var6, float var7, float var8) {
      Window var9 = mc.getWindow();
      if (!var9.isIconified() && var9.getScreenWidth() > 0 && var9.getScreenHeight() > 0) {
         float var10 = var9.getGuiScale();
         if (Float.isFinite(var10) && !(var10 <= 0.0F) && Float.isFinite(var7) && !(var7 <= 0.0F)) {
            float var11 = TEXT_102;
            float var12 = TEXT_103;
            float var13 = var5 + (1.0F - var7) * var6;
            Vector2f var14 = WorldToScreen.toScreenSpace(var4 - var11, var13 - var12);
            Vector2f var15 = WorldToScreen.toScreenSpace(var4 + var11, var13 + var12);
            if (Float.isFinite(var14.x) && Float.isFinite(var14.y) && Float.isFinite(var15.x) && Float.isFinite(var15.y)) {
               float var16 = (var15.x - var14.x) / (var11 * 2.0F);
               int var17 = Math.round(var14.x / var10);
               int var18 = Math.round(var14.y / var10);
               int var19 = Math.round(var15.x / var10);
               int var20 = Math.round(var15.y / var10);
               if (var19 > var17 && var20 > var18) {
                  int var21 = Math.max(1, Math.round(var6 * var7 * var16 / var10));
                  this.renderEntity(var1, var2, var3, var17, var18, var19, var20, var21, var8);
               }
            }
         }
      }
   }

   public void renderPreview(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      if (this.isActive()) {
         this.handleDrag(var2, var3);
         if (mc.level == null) {
            this.reset31();
         } else {
            float var5 = this.clickGuiScreen.getGuiX();
            float var6 = this.clickGuiScreen.getGuiY();
            float var7 = this.clickGuiScreen.getGuiWidth();
            float var8 = this.clickGuiScreen.getGuiHeight();
            this.updateRotation(var2);
            float var9 = var5 + TEXT_17;
            float var10 = var6;
            float var11 = var7 - TEXT_18;
            float var12 = var8;
            RenderContext.drawRoundedRect(
               var5 + TEXT_19, var6 + TEXT_20, var11 - TEXT_21, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
            );
            RenderContext.drawRoundedRect(var9, var10, var11, var12, 1.0F, TEXT_22, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
            RenderContext.drawRoundedRect(
               var9 + var11 - TEXT_23, var10, TEXT_24, var12, 1.0F, TEXT_25, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
            );
            this.render(var5, var6, var7);
            this.renderCategories(var5, var6, var7, var2, var3);
            this.render(var5, var6, var7, var8, var2, var3, var4);
            float var13 = var9 + var11 - TEXT_26;
            float var14 = var10 + var12 / 2.0F + TEXT_27;
            if (this.espPreviewCategory2 != null) {
               this.animation.setTargetValue(1.0F);
               float var15 = Math.clamp(this.animation.getValue(), 0.0F, 1.0F);
               float var16 = 1.0F - var15;
               float var17 = var15;
               float var18 = 1.0F - TEXT_28 * var15;
               float var19 = TEXT_29 + TEXT_30 * var15;
               float var20 = -this.count2 * TEXT_31 * var15;
               float var21 = this.count2 * TEXT_32 * (1.0F - var15);
               if (!this.animation.isFinished()) {
                  this.renderPreview(var1, this.espPreviewCategory2, var13 + var20, var14, var18, var16);
                  this.renderPreview(var1, this.espPreviewCategory, var13 + var21, var14, var19, var17);
               } else {
                  this.espPreviewCategory2 = null;
                  this.animation.snapTo(1.0F);
                  this.renderPreview(var1, this.espPreviewCategory, var13, var14, 1.0F, 1.0F);
               }
            } else {
               this.renderPreview(var1, this.espPreviewCategory, var13, var14, 1.0F, 1.0F);
            }

            this.render(var5, var6, var7, var2, var3);
            this.updateComponents(var2, var3, var4);
         }
      }
   }

   private void renderEntity(GuiGraphicsExtractor var1, Entity var2, EntityEspStyle var3, int var4, int var5, int var6, int var7, int var8, float var9) {
      Quaternionf var10 = new Quaternionf().rotateZ(value10 + (float)Math.toRadians(0.0));
      Quaternionf var11 = new Quaternionf().rotateY((float)Math.toRadians(this.value));
      var10.mul(var11);
      EntityRenderDispatcher var12 = mc.getEntityRenderDispatcher();
      EntityRenderState var13 = var12.extractEntity(var2, 1.0F);
      var13.lightCoords = TEXT_104;
      var13.shadowPieces.clear();
      var13.outlineColor = 0;
      if (var13 instanceof ItemEntityRenderState var14 && var2 instanceof ItemEntity var15 && isPreviewItem(var15)) {
         var14.ageInTicks = this.getFadeProgress();
      }

      if (var13 instanceof LivingEntityRenderState var16) {
         var16.isInvisible = false;
         var16.isInvisibleToPlayer = false;
         var16.bodyRot = TEXT_105;
         var16.yRot = TEXT_106;
         var16.xRot = 0.0F;
         var16.pose = Pose.STANDING;
         if (var16.scale != 0.0F) {
            var16.boundingBoxWidth = var16.boundingBoxWidth / var16.scale;
            var16.boundingBoxHeight = var16.boundingBoxHeight / var16.scale;
         }

         var16.scale = 1.0F;
      }

      if (var3.getCheckboxSetting().getValue()) {
         EspPreviewRenderer.submitPreview(var13, var9, this.module.getRenderer(), var3);
      } else {
         EspPreviewRenderer.putPreview(var13, var9);
      }

      Vector3f var17 = new Vector3f(0.0F, var13.boundingBoxHeight / 2.0F + TEXT_107, 0.0F);
      var1.entity(var13, var8, var17, var10, var11, var4, var5, var6, var7);
   }

   private void renderSettings(float var1, float var2, int var3) {
      for (SettingComponent var5 : this.settingComponentList) {
         var5.onMouseReleased(var1, var2, var3);
      }
   }

   private EntityEspStyle getStyle(EntityEspPreviewPanel.EspPreviewCategory var1) {
      if (this.module != null && var1 != null) {
         return switch (var1) {
            case PLAYERS -> {
               switch (this.entityEspPreviewTarget) {
                  case SELF:
                     yield this.module.getEntityEspStyle();
                  case FRIENDS:
                     yield this.module.getEntityEspStyle2();
                  case PLAYERS:
                     yield this.module.getEntityEspStyle3();
                  default:
                     throw new MatchException(null, null);
               }
            }
            case MOBS -> this.module.getEntityEspStyle4();
            case VILLAGERS -> this.module.getEntityEspStyle5();
            case ITEMS -> this.module.getEntityEspStyle6();
         };
      } else {
         return null;
      }
   }

   private boolean isOverClose(float var1, float var2) {
      float var3 = this.clickGuiScreen.getGuiX();
      float var4 = this.clickGuiScreen.getGuiY();
      float var5 = this.clickGuiScreen.getGuiWidth();
      float var6 = this.clickGuiScreen.getGuiHeight();
      float var7 = var3 + var5 - TEXT_128;
      float var8 = var4 + var6 / 2.0F + TEXT_129;
      return WorldToScreen.isPointInRect(var1, var2, var7 - TEXT_130, var8 - TEXT_131, TEXT_132, TEXT_133);
   }

   private void updateStyle() {
      EntityEspStyle var1 = this.getStyle();
      if (var1 != this.entityEspStyle) {
         this.enableComponents();
         this.settingComponentList.clear();
         this.entityEspStyle = var1;
         this.reset37();
         this.value5 = 0.0F;
         if (var1 != null) {
            for (Setting var3 : var1.getSettingList()) {
               if (var3 instanceof CheckboxSetting var4) {
                  this.settingComponentList.add(new CheckboxComponent(var4));
               } else if (var3 instanceof ColorSetting var5) {
                  this.settingComponentList.add(new ColorPickerPopup(var5));
               } else if (var3 instanceof SliderSetting var6) {
                  this.settingComponentList.add(new SliderComponent(var6));
               } else if (var3 instanceof MultiChoiceSetting var7) {
                  this.settingComponentList.add(new MultiChoiceComponent(var7));
               }
            }
         }
      }
   }

   private void drawCross(float var1, float var2, float var3, int var4) {
      float var5 = TEXT_55 * (1.0F - 2.0F * var3);
      this.drawLine(var1 - TEXT_56, var2 - var5, var1, var2 + var5, var4);
      this.drawLine(var1, var2 + var5, var1 + TEXT_57, var2 - var5, var4);
   }

   private void reset() {
      this.enabled2 = false;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.time = 0L;
   }

   public boolean onMouseClick(double var1, double var3, int var5) {
      this.renderSettings((float)var1, (float)var3, var5);
      if (var5 == 0) {
         this.enabled3 = false;
      }

      if (!this.isActive()) {
         return false;
      } else if (var5 == 1 && this.enabled2) {
         this.enabled2 = false;
         this.time = System.nanoTime();
         return true;
      } else {
         return this.isHovered((float)var1, (float)var3);
      }
   }

   private void reset37() {
      this.value3 = 0.0F;
      this.value4 = 0.0F;
      this.animation3.snapTo(0.0F);
   }

   private static final class PreviewItemEntity extends ItemEntity {
      public PreviewItemEntity(Level var1, ItemStack var2) {
         super(var1, 0.0, 0.0, 0.0, var2);
      }
   }

   public enum EntityEspPreviewTarget {
      SELF("Себя"),
      FRIENDS("Друзей"),
      PLAYERS("Игроков");

      public final String text;

      EntityEspPreviewTarget(String var3) {
         this.text = var3;
      }
   }

   private enum EspPreviewCategory {
      PLAYERS("Игроки", "Player763", 94),
      MOBS("Мобы", "Зомби", 94),
      VILLAGERS("Жители", "Житель", 80),
      ITEMS("Предметы", "Эндер-жемчуг ×16", 80);

      public final String text2;
      public final String text3;
      public final int count;

      EspPreviewCategory(String var3, String var4, int var5) {
         this.text2 = var3;
         this.text3 = var4;
         this.count = var5;
      }
   }
}
