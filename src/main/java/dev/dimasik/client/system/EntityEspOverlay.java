package dev.dimasik.client.system;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.PlayerTeam;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class EntityEspOverlay implements MinecraftAccess {
   private static final long TEXT_5 = 1000L;
   private static final long TEXT_6 = 50L;
   private static final long TEXT_7 = 250L;
   private static final Vector4f color = new Vector4f(EntityEspOverlay.TEXT_87);
   private static final Vector4f color2 = new Vector4f(EntityEspOverlay.TEXT_88);
   private static final Vector4i vector4i = new Vector4i(-1);
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{
      EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND
   };
   private static final Comparator<EntityEspOverlay.EntityEspOverlayState> comparator = Comparator.comparingDouble(var0 -> -var0.entityEspRenderState.amount);
   private static final float TEXT_8 = 26.0F;
   private static final float TEXT_9 = 22.0F;
   private static final float TEXT_10 = 24.0F;
   private static final float TEXT_11 = 28.0F;
   private static final int count4 = ColorHelper.packArgb(64, 255, 64, EntityEspOverlay.TEXT_89);
   private final Function<Entity, EntityEspStyle> function;
   private final Map<Integer, EntityEspOverlay.EntityEspOverlayState> map = new HashMap<>();
   private final List<EntityEspOverlay.EntityEspOverlayState> entityEspOverlayStateList = new ArrayList<>();
   private long time4;
   private EntityEspOverlay.EntityEspRenderState entityEspRenderState2;
   private ClientLevel level;
   private static final float TEXT_12 = 0.001F;
   private static final float TEXT_13 = 0.001F;
   private static final float TEXT_14 = 0.001F;
   private static final long TEXT_15 = 50L;
   private static final float TEXT_16 = 100.0F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 256.0F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 26.0F;
   private static final float TEXT_21 = 24.0F;
   private static final float TEXT_22 = 18.0F;
   private static final float TEXT_23 = 26.0F;
   private static final float TEXT_24 = 0.001F;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 7.0F;
   private static final float TEXT_28 = 7.0F;
   private static final float TEXT_29 = 0.22F;
   private static final float TEXT_30 = 5.0F;
   private static final float TEXT_31 = 4.0F;
   private static final String N = "N";
   private static final float TEXT_32 = 3.5F;
   private static final float TEXT_33 = 7.5F;
   private static final float TEXT_34 = 6.0F;
   private static final float TEXT_35 = 6.0F;
   private static final float TEXT_36 = 8.0F;
   private static final String E = "E";
   private static final float TEXT_37 = 5.0F;
   private static final float TEXT_38 = 3.0F;
   private static final float TEXT_39 = 6.0F;
   private static final float TEXT_40 = 8.0F;
   private static final String Q = "Q";
   private static final float TEXT_41 = 6.0F;
   private static final float TEXT_42 = 6.0F;
   private static final float TEXT_43 = 6.0F;
   private static final float TEXT_44 = 0.5F;
   private static final float TEXT_45 = 11.0F;
   private static final float TEXT_46 = 22.0F;
   private static final float TEXT_47 = 4.0F;
   private static final float TEXT_48 = 5.0F;
   private static final float TEXT_49 = 3.0F;
   private static final float TEXT_50 = 28.0F;
   private static final float TEXT_51 = 24.0F;
   private static final float TEXT_52 = 0.5F;
   private static final float TEXT_53 = 24.0F;
   private static final float TEXT_54 = 6.0F;
   private static final float TEXT_55 = 28.0F;
   private static final float TEXT_56 = 24.0F;
   private static final float TEXT_57 = 24.0F;
   private static final float TEXT_58 = 12.0F;
   private static final float TEXT_59 = 12.0F;
   private static final float TEXT_60 = 10.0F;
   private static final double TEXT_61 = 255.0;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 10.0F;
   private static final float TEXT_64 = 18.0F;
   private static final String E2 = "E";
   private static final String TEXT_65 = "|";
   private static final float TEXT_66 = 5.0F;
   private static final float TEXT_67 = 6.0F;
   private static final float TEXT_68 = 8.0F;
   private static final float TEXT_69 = 3.0F;
   private static final float TEXT_70 = 5.0F;
   private static final float TEXT_71 = 8.0F;
   private static final float TEXT_72 = 6.0F;
   private static final float TEXT_73 = 26.0F;
   private static final long TEXT_74 = 50L;
   private static final long TEXT_75 = 250L;
   private static final long TEXT_76 = 250L;
   private static final String TEXT_77 = " / ";
   private static final float TEXT_78 = 10.0F;
   private static final float TEXT_79 = 10.0F;
   private static final float TEXT_80 = 1.2F;
   private static final float TEXT_81 = 1.2F;
   private static final double TEXT_82 = 0.25;
   private static final double TEXT_83 = 0.25;
   private static final float TEXT_84 = 26.0F;
   private static final float TEXT_85 = 26.0F;
   private static final String SH = "Sh";
   private static final String PR = "Pr";
   private static final float TEXT_86 = 0.001F;
   private static final float TEXT_87 = 5.0F;
   private static final float TEXT_88 = 0.125F;
   private static final double TEXT_89 = 255.0;

   private void updateRect(EntityEspOverlay.EntityEspRenderState var1, LivingEntity var2) {
      EntityEspStyle var3 = var1.entityEspStyle;
      boolean var4 = var3.getCheckboxSetting2().getValue();
      EntityEspOverlay.EntityEspRect var5 = var4
         ? this.buildRect(var1, var2)
         : new EntityEspOverlay.EntityEspRect(var1.value4, var1.value5, 0.0F, 0.0F);
      if (var3.getCheckboxSetting3() != null) {
         float var6 = var4 ? var5.y : var1.value5;
         this.drawItems(var1, var2, var6);
      }
   }

   private boolean isRank(String var1, int var2) {
      return var1.equalsIgnoreCase(SH) && var2 > 5 || var1.equalsIgnoreCase(PR) && var2 > 4;
   }

   private boolean isFirstPersonPlayer(Entity var1) {
      return var1 == mc.player && mc.options.getCameraType().isFirstPerson();
   }

   public EntityEspOverlay(Function<Entity, EntityEspStyle> var1) {
      this.function = var1;
   }

   private EntityEspOverlay.EntityEspRect buildRect(EntityEspOverlay.EntityEspRenderState var1, LivingEntity var2) {
      EntityEspOverlay.EntityEspLayout var3 = var1.entityEspLayout;
      if (var3 == null) {
         var1.entityEspLayout = var3 = this.buildLayout(var1);
      }

      float var4 = var1.value4 - var3.width * TEXT_25;
      float var5 = var1.value5 - var3.height * TEXT_26;
      int var6 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var7 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
      int var8 = var1.isFriendsStyle() ? count4 : var6;
      Render2D.drawRoundedRect3(var4, var5, var3.width, var3.height, TEXT_27);
      if (var1.isFriendsStyle()) {
         Render2D.drawRoundedRect4(var4, var5, var3.width, var3.height, TEXT_28, ColorHelper.withAlpha(count4, TEXT_29));
      }

      float var9 = var4 + TEXT_30;
      GpuTextureView var10 = var1.textureView;
      if (var2 instanceof Player && var10 != null && !var10.isClosed()) {
         Render2D.drawTexture3(var9, var5 + TEXT_31, var3.headSize, var3.headSize, color, color2, vector4i, var10);
      } else {
         this.drawString(N, var9 + TEXT_32, var5 + TEXT_33, var3.iconSize, var6);
      }

      var9 += var3.headSize + TEXT_34;
      this.drawText(var1.label2, var9, var5 + TEXT_35, var3.fontSize, -1);
      var9 += var3.nameWidth + TEXT_36;
      this.drawString(E, var9, var5 + TEXT_37, var3.healthIconSize, var8);
      var9 += var3.healthIconWidth + TEXT_38;
      this.drawText(var1.text, var9, var5 + TEXT_39, var3.fontSize, var7);
      var9 += var3.healthWidth;
      if (!var1.text2.isEmpty()) {
         var9 += TEXT_40;
         this.drawString(Q, var9, var5 + TEXT_41, var3.iconSize, var8);
         var9 += var3.pingIconWidth + TEXT_42;
         this.drawText(var1.text2, var9, var5 + TEXT_43, var3.fontSize, var7);
      }

      return new EntityEspOverlay.EntityEspRect(var4, var5, var3.width, var3.height);
   }

   private boolean prepareState(EntityEspOverlay.EntityEspRenderState var1, float var2) {
      Entity var3 = var1.entity;
      double var4 = var3.xo + (var3.getX() - var3.xo) * var2;
      double var6 = var3.yo + (var3.getY() - var3.yo) * var2;
      double var8 = var3.zo + (var3.getZ() - var3.zo) * var2;
      if (var3 instanceof ItemEntity) {
         var1.setPosition(var4, var6 + var3.getBbHeight() * TEXT_80, var8);
         Vector2f var11 = WorldToScreen.worldToScreen(new Vec3(var4, var6 + var3.getBbHeight() * TEXT_81, var8), false);
         if (var11 == null) {
            return false;
         }

         var1.value4 = var11.x;
         var1.value5 = var11.y;
         var1.enabled3 = true;
         return true;
      } else {
         var1.setPosition(var4, var6 + var3.getBbHeight() + TEXT_82, var8);
         Vector2f var10 = WorldToScreen.worldToScreen(new Vec3(var4, var6 + var3.getBbHeight() + TEXT_83, var8), true);
         if (var10 == null) {
            return false;
         }

         var1.value4 = var10.x;
         var1.value5 = var10.y - TEXT_84;
         var1.enabled3 = true;
         return true;
      }
   }

   private boolean isEnabled(EntityEspStyle var1) {
      return var1.getCheckboxSetting2().getValue() ? true : var1.getCheckboxSetting3() != null && var1.getCheckboxSetting3().getValue();
   }

   private void renderNameTags(EntityEspOverlay.EntityEspRow var1, float var2, float var3) {
      float var4 = var3;

      for (EntityEspOverlay.EspNameTag var6 : var1.espNameTagList) {
         int var7 = var6.overLevelled ? ColorHelper.packArgb(212, 78, 74, TEXT_61) : ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
         Render2D.drawText(Fonts.getMediumFontPacket(), var6.text, var2 - var6.width * TEXT_62, var4, 10, var7);
         var4 -= TEXT_63;
      }
   }

   private float measureText(Component var1, int var2) {
      float[] var3 = new float[]{0.0F};
      var1.visit((var2x, var3x) -> {
         var3[0] += Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var3x, var2, 0.0F);
         return Optional.empty();
      }, Style.EMPTY);
      return var3[0];
   }

   private Component buildName(LivingEntity var1) {
      if (var1 instanceof Player var2 && NameProtectFormatter.isAvailable()) {
         String var3 = var2.getGameProfile().name();
         String var4 = NameProtectFormatter.getDisplayName(var2);
         boolean var5 = mc.player != null && Objects.equals(var2.getUUID(), mc.player.getUUID());
         if (!Objects.equals(var3, var4)) {
            MutableComponent var6 = Component.literal(var4).setStyle(var2.getName().getStyle());
            MutableComponent var7 = PlayerTeam.formatNameForTeam(var2.getTeam(), var6);
            return (Component)(var5 ? NameProtectFormatter.formatComponent(var7) : var7);
         } else {
            return var5 ? NameProtectFormatter.formatComponent(var2.getDisplayName()) : var2.getDisplayName();
         }
      } else {
         return NameProtectFormatter.formatComponent4(var1.getDisplayName());
      }
   }

   private void renderOverlay(EntityEspOverlay.EntityEspRenderState var1, LivingEntity var2, boolean var3) {
      if (var1.entityEspStyle.getCheckboxSetting3() != null && var1.entityEspStyle.getCheckboxSetting3().getValue()) {
         boolean var4 = var1.entityEspStyle.getCheckboxSetting4() != null && var1.entityEspStyle.getCheckboxSetting4().getValue();
         var1.itemStackList.clear();
         var1.value2 = 0.0F;

         for (int var5 = 0; var5 < equipmentSlots.length; var5++) {
            ItemStack var6 = var2.getItemBySlot(equipmentSlots[var5]);
            EntityEspOverlay.EntityEspRow var7 = var1.entityEspRows[var5];
            if (var7 == null) {
               var1.entityEspRows[var5] = var7 = new EntityEspOverlay.EntityEspRow();
            }

            if (!ItemStack.matches(var6, var7.itemStack2)) {
               var7.itemStack2 = var6.copy();
               var7.enabled7 = false;
            }

            if (!var6.isEmpty()) {
               var1.itemStackList.add(var7.itemStack2);
               if (var4) {
                  if (!var7.enabled7 || var3) {
                     var7.espNameTagList = this.getEnchantNames(var7.itemStack2);
                     var7.enabled7 = true;
                  }

                  var1.value2 = Math.max(var1.value2, var7.espNameTagList.size() * TEXT_79);
               }
            }
         }
      }
   }

   private EntityEspOverlay.EntityEspLayout buildLayout(EntityEspOverlay.EntityEspRenderState var1) {
      byte var2 = 12;
      byte var3 = 13;
      byte var4 = 14;
      float var5 = TEXT_64;
      float var6 = this.measureText(var1.label2, var2);
      float var7 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1.text, var2, 0.0F);
      float var8 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1.text2, var2, 0.0F);
      float var9 = Fonts.getIconFontPacket().getBitmapFont().getTextWidth(E2, var3, 0.0F);
      float var10 = Fonts.getIconFontPacket().getBitmapFont().getTextWidth(TEXT_65, var3, 0.0F);
      float var11 = TEXT_66 + var5 + TEXT_67 + var6 + TEXT_68 + var9 + TEXT_69 + var7 + TEXT_70;
      if (!var1.text2.isEmpty()) {
         var11 += TEXT_71 + var10 + TEXT_72 + var8;
      }

      var1.value3 = var6;
      return new EntityEspOverlay.EntityEspLayout(var11, TEXT_73, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private void drawItems(EntityEspOverlay.EntityEspRenderState var1, LivingEntity var2, float var3) {
      EntityEspStyle var4 = var1.entityEspStyle;
      boolean var5 = var4.getCheckboxSetting3() != null && var4.getCheckboxSetting3().getValue();
      if (var5) {
         if (!var1.itemStackList.isEmpty()) {
            float var6 = (var1.itemStackList.size() - 1) * TEXT_50 + TEXT_51;
            float var7 = var1.value4 - var6 * TEXT_52;
            float var8 = var3 - TEXT_53 - TEXT_54;
            boolean var9 = var4.getCheckboxSetting4() != null && var4.getCheckboxSetting4().getValue();
            int var10 = 0;

            for (EntityEspOverlay.EntityEspRow var14 : var1.entityEspRows) {
               if (var14 != null && !var14.itemStack2.isEmpty()) {
                  float var15 = var7 + var10++ * TEXT_55;
                  Render2D.drawItem(var15, var8, TEXT_56, TEXT_57, var14.itemStack2, true, var14.batchedItemEntry);
                  if (var9) {
                     this.renderNameTags(var14, var15 + TEXT_58, var8 - TEXT_59);
                  }
               }
            }
         }
      }
   }

   private void update(long var1) {
      if (var1 >= this.time4) {
         this.time4 = var1 + TEXT_15;

         for (EntityEspOverlay.EntityEspOverlayState var4 : this.map.values()) {
            var4.enabled6 = false;
         }

         for (Entity var8 : mc.level.entitiesForRendering()) {
            EntityEspStyle var5 = this.function.apply(var8);
            if (var5 != null && var5.getCheckboxSetting().getValue() && this.isEnabled(var5) && !var8.isRemoved() && !this.isFirstPersonPlayer(var8)) {
               EntityEspOverlay.EntityEspOverlayState var6 = this.map.get(var8.getId());
               if (var6 == null || var6.entityEspRenderState.entity != var8) {
                  var6 = new EntityEspOverlay.EntityEspOverlayState(new EntityEspOverlay.EntityEspRenderState(var8));
                  this.map.put(var8.getId(), var6);
               }

               var6.enabled6 = true;
               var6.entityEspRenderState.entityEspStyle = var5;
            }
         }
      }
   }

   private void renderLabel(EntityEspOverlay.EntityEspRenderState var1) {
      if (var1.entityEspStyle.getCheckboxSetting2().getValue()) {
         float var2 = var1.value;
         float var3 = var1.value4 - var2 * TEXT_44;
         float var4 = var1.value5 - TEXT_45;
         Render2D.drawRoundedRect3(var3, var4, var2, TEXT_46, TEXT_47);
         Render2D.drawText(
            Fonts.getMediumFontPacket(),
            var1.label,
            var3 + TEXT_48,
            var4 + TEXT_49,
            12,
            ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
         );
      }
   }

   private void render(EntityEspOverlay.EntityEspRenderState var1) {
      if (var1.entity instanceof LivingEntity var2) {
         this.updateRect(var1, var2);
      } else {
         if (var1.entity instanceof ItemEntity) {
            this.renderLabel(var1);
         }
      }
   }

   private void updateState(EntityEspOverlay.EntityEspRenderState var1, long var2) {
      Language var4 = Language.getInstance();
      boolean var5 = var1.language != var4;
      boolean var6 = NameProtectFormatter.isAvailable();
      boolean var7 = var6 != var1.enabled;
      if (var5 || var7 || var2 >= var1.time) {
         var1.language = var4;
         var1.enabled = var6;
         if (var5) {
            for (EntityEspOverlay.EntityEspRow var11 : var1.entityEspRows) {
               if (var11 != null) {
                  var11.enabled7 = false;
               }
            }
         }

         var1.time = var2 + TEXT_74;
         Entity var14 = var1.entity;
         if (var14 instanceof LivingEntity var16) {
            if (var1.entityEspStyle.getCheckboxSetting2().getValue()) {
               boolean var18 = var5 || var7 || var1.entityEspLayout == null;
               if (var18 || var2 >= var1.time2) {
                  var1.time2 = var2 + TEXT_75;
                  Component var20 = this.buildName(var16);
                  String var12 = var16 instanceof Player var13 ? Math.max(0, PingResolver.getPing(var13.getUUID())) + "" : "";
                  var18 |= !var1.label2.equals(var20) || !var1.text2.equals(var12);
                  var1.label2 = var20;
                  var1.text2 = var12;
                  var1.textureView = var16 instanceof Player ? SkinTextureProvider.getSkinTextureView(var16) : null;
               }

               int var21 = Math.max(0, Math.round(HealthHelper.getEntityHealth(var16)));
               if (var21 != var1.count2 || var1.text.isEmpty()) {
                  var1.count2 = var21;
                  var1.text = Integer.toString(var21);
                  var18 = true;
               }

               if (var18) {
                  var1.entityEspLayout = this.buildLayout(var1);
               }
            }

            this.renderOverlay(var1, var16, var5);
         } else {
            if (var14 instanceof ItemEntity var15) {
               ItemStack var17 = var15.getItem();
               if (var5 || var7 || var2 >= var1.time2 || !ItemStack.matches(var17, var1.itemStack)) {
                  var1.time2 = var2 + TEXT_76;
                  var1.itemStack = var17.copy();
                  var1.label2 = NameProtectFormatter.formatComponent4(var17.getHoverName());
                  var1.count3 = var17.getCount();
                  MutableComponent var19 = var1.label2.copy();
                  if (var1.count3 > 1) {
                     var19.append(Component.literal(TEXT_77).setStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY)));
                     var19.append(Component.literal(var1.count3 + "").setStyle(Style.EMPTY.withColor(ChatFormatting.RED)));
                  }

                  var1.label = var19;
                  var1.value = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var19.getString(), 12) + TEXT_78;
               }
            }
         }
      }
   }

   public void onRender(Render2DEvent var1) {
      if (mc.level != null && mc.player != null && var1.getGraphics() != null) {
         if (this.level != mc.level) {
            this.reset29();
            this.level = mc.level;
         }

         long var2 = System.currentTimeMillis();
         float var4 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         this.update(var2);
         this.entityEspOverlayStateList.clear();
         Vec3 var5 = mc.gameRenderer.mainCamera().position();
         Iterator var6 = this.map.values().iterator();

         while (var6.hasNext()) {
            EntityEspOverlay.EntityEspOverlayState var7 = (EntityEspOverlay.EntityEspOverlayState)var6.next();
            EntityEspOverlay.EntityEspRenderState var8 = var7.entityEspRenderState;
            if (this.isFirstPersonPlayer(var8.entity)) {
               var8.reset();
               if (!var7.enabled6) {
                  var6.remove();
               }
            } else {
               boolean var9 = var7.enabled6 && this.isValidEntity(var8.entity) && var8.entityEspStyle.getCheckboxSetting().getValue() && this.isEnabled(var8.entityEspStyle);
               boolean var10 = var9 && this.prepareState(var8, var4);
               var8.updateHurt(var10, var2);
               var8.updateAlpha(var2);
               if (!var10 && var8.value6 > TEXT_12 && var8.enabled5) {
                  this.projectToScreen(var8);
               }

               if (var8.value6 > TEXT_13 && var8.enabled3 && this.isOffscreen(var8)) {
                  this.updateState(var8, var2);
                  double var11 = var8.amount2 - var5.x;
                  double var13 = var8.amount3 - var5.y;
                  double var15 = var8.amount4 - var5.z;
                  var8.amount = var11 * var11 + var13 * var13 + var15 * var15;
                  this.entityEspOverlayStateList.add(var7);
               }

               if (!var7.enabled6 && var8.value6 <= TEXT_14) {
                  var6.remove();
               }
            }
         }

         if (!this.entityEspOverlayStateList.isEmpty()) {
            this.entityEspOverlayStateList.sort(comparator);
            RenderContext.reset();
            float var25 = RenderContext.getValue();
            Render2D.flush3();
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

            try {
               for (EntityEspOverlay.EntityEspOverlayState var27 : this.entityEspOverlayStateList) {
                  EntityEspOverlay.EntityEspRenderState var28 = var27.entityEspRenderState;
                  float var29 = RenderContext.getValue();
                  RenderContext.setValue(var29 * var28.value6);

                  try {
                     this.render(var28);
                  } finally {
                     RenderContext.setValue(var29);
                  }
               }
            } finally {
               RenderContext.setValue(var25);
               Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            }
         }
      } else {
         this.reset29();
      }
   }

   private void drawString(String var1, float var2, float var3, int var4, int var5) {
      Render2D.drawText(Fonts.getIconFontPacket(), var1, var2, var3, var4, var5);
   }

   private boolean isOffscreen(EntityEspOverlay.EntityEspRenderState var1) {
      float var2 = Math.max(TEXT_16, var1.enabled2 ? var1.value * TEXT_17 : (var1.entityEspLayout == null ? TEXT_18 : var1.entityEspLayout.width * TEXT_19));
      float var3 = var1.value5 - TEXT_20 - TEXT_21 - TEXT_22 - var1.value2;
      return var1.value4 + var2 >= 0.0F
         && var1.value4 - var2 <= mc.getWindow().getScreenWidth()
         && var1.value5 + TEXT_23 >= 0.0F
         && var3 <= mc.getWindow().getScreenHeight();
   }

   private void drawText(Component var1, float var2, float var3, int var4, int var5) {
      Render2D.drawText(Fonts.getMediumFontPacket(), var1, var2, var3, var4, var5);
   }

   private void drawText(String var1, float var2, float var3, int var4, int var5) {
      Render2D.drawText(Fonts.getMediumFontPacket(), var1, var2, var3, var4, var5);
   }

   public boolean isVisible(Entity var1) {
      EntityEspOverlay.EntityEspOverlayState var2 = var1 == null ? null : this.map.get(var1.getId());
      return var2 != null && var2.entityEspRenderState.value6 > TEXT_86;
   }

   private List<EntityEspOverlay.EspNameTag> getEnchantNames(ItemStack var1) {
      Set var2 = EnchantmentHelper.getEnchantmentsForCrafting(var1).entrySet();
      if (var2.isEmpty()) {
         return List.of();
      }

      ArrayList var3 = new ArrayList(var2);
      var3.sort(Entry.comparingByValue(Comparator.reverseOrder()));
      ArrayList var4 = new ArrayList(var3.size());

      for (Object var6Obj : var3) {
         Entry var6 = (Entry) var6Obj;
         String var7 = Enchantment.getFullname((Holder)var6.getKey(), (Integer)var6.getValue()).getString();
         String var8 = var7.substring(0, Math.min(2, var7.length()));
         String var9 = var8 + var6.getValue();
         float var10 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var9, TEXT_60, 0.0F);
         var4.add(new EntityEspOverlay.EspNameTag(var9, var10, this.isRank((String)var8, (Integer)var6.getValue())));
      }

      return var4;
   }

   private void projectToScreen(EntityEspOverlay.EntityEspRenderState var1) {
      Vector2f var2 = WorldToScreen.worldToScreen(new Vec3(var1.amount2, var1.amount3, var1.amount4), !var1.enabled2);
      if (var2 == null) {
         var1.enabled3 = false;
      } else {
         var1.value4 = var2.x;
         var1.value5 = var2.y - (var1.enabled2 ? 0.0F : TEXT_85);
         var1.enabled3 = true;
      }
   }

   public void reset29() {
      this.map.clear();
      this.entityEspOverlayStateList.clear();
      this.time4 = 0L;
      this.entityEspRenderState2 = null;
      this.level = null;
   }

   public void renderEntity(Entity var1, EntityEspStyle var2, float var3, float var4, float var5) {
      if (var1 != null && var2 != null && !(var5 <= TEXT_24)) {
         if (this.entityEspRenderState2 == null || this.entityEspRenderState2.entity != var1) {
            this.entityEspRenderState2 = new EntityEspOverlay.EntityEspRenderState(var1);
         }

         EntityEspOverlay.EntityEspRenderState var6 = this.entityEspRenderState2;
         var6.entity = var1;
         var6.entityEspStyle = var2;
         var6.value4 = var3;
         var6.value5 = var4;
         var6.enabled3 = true;
         var6.value6 = Math.clamp(var5, 0.0F, 1.0F);
         this.updateState(var6, System.currentTimeMillis());
         float var7 = RenderContext.getValue();
         Render2D.flush3();
         Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         RenderContext.setValue(var7 * var6.value6);

         try {
            this.render(var6);
         } finally {
            RenderContext.setValue(var7);
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         }
      }
   }

   public Collection<EntityEspOverlay.EntityEspOverlayState> getStates() {
      return List.copyOf(this.map.values());
   }

   private boolean isValidEntity(Entity var1) {
      return !var1.isRemoved();
   }

   public static final class EntityEspRenderState {
      public final int count;
      public final List<ItemStack> itemStackList = new ArrayList<>(6);
      public final EntityEspOverlay.EntityEspRow[] entityEspRows = new EntityEspOverlay.EntityEspRow[EntityEspOverlay.equipmentSlots.length];
      public Language language;
      public boolean enabled;
      public EntityEspOverlay.EntityEspLayout entityEspLayout;
      public GpuTextureView textureView;
      public ItemStack itemStack = ItemStack.EMPTY;
      public Component label = Component.empty();
      public float value;
      public float value2;
      public double amount;
      public long time;
      public long time2;
      public Entity entity;
      public EntityEspStyle entityEspStyle;
      public boolean enabled2;
      public boolean enabled3;
      public boolean enabled4;
      public Component label2 = Component.empty();
      public String text = "";
      public String text2 = "";
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public float value7;
      public float value8;
      public boolean enabled5;
      public double amount2;
      public double amount3;
      public double amount4;
      public int count2;
      public int count3;
      public long time3;
      public static final float TEXT_1 = 1000.0F;
      public static final float TEXT_2 = 6.0F;
      public static final float TEXT_3 = 15.0F;
      public static final float TEXT_4 = 10.0F;
      public static final String PLAYERS_FRIENDS = "players_friends";

      @Generated
      public float getValue() {
         return this.value;
      }

      public void setPosition(double var1, double var3, double var5) {
         this.amount2 = var1;
         this.amount3 = var3;
         this.amount4 = var5;
         this.enabled5 = true;
      }

      public void updateHurt(boolean var1, long var2) {
         if (var1) {
            this.resetAnimation();
         } else if (!(this.entity instanceof Player)) {
            this.reset();
         } else if (this.enabled4 != var1) {
            this.updateAlpha(var2);
            this.enabled4 = false;
            this.value7 = this.value6;
            this.value8 = 0.0F;
            this.time3 = var2;
         }
      }

      @Generated
      public float getValue2() {
         return this.value2;
      }

      @Generated
      public EntityEspStyle getEntityEspStyle() {
         return this.entityEspStyle;
      }

      @Generated
      public double getAmount3() {
         return this.amount3;
      }

      @Generated
      public float getValue6() {
         return this.value6;
      }

      @Generated
      public long getTime2() {
         return this.time2;
      }

      @Generated
      public float getValue8() {
         return this.value8;
      }

      @Generated
      public int getCount3() {
         return this.count3;
      }

      @Generated
      public ItemStack getItemStack() {
         return this.itemStack;
      }

      @Generated
      public float getValue3() {
         return this.value3;
      }

      @Generated
      public boolean getEnabled5() {
         return this.enabled5;
      }

      @Generated
      public EntityEspOverlay.EntityEspRow[] getEntityEspRows() {
         return this.entityEspRows;
      }

      @Generated
      public long getTime3() {
         return this.time3;
      }

      @Generated
      public EntityEspOverlay.EntityEspLayout getEntityEspLayout() {
         return this.entityEspLayout;
      }

      @Generated
      public Component getLabel() {
         return this.label;
      }

      @Generated
      public boolean getEnabled() {
         return this.enabled;
      }

      @Generated
      public float getValue4() {
         return this.value4;
      }

      @Generated
      public boolean getEnabled2() {
         return this.enabled2;
      }

      @Generated
      public boolean getEnabled3() {
         return this.enabled3;
      }

      public void resetAnimation() {
         if (!this.enabled4 || !(this.value6 >= 1.0F) || this.time3 != 0L) {
            this.enabled4 = true;
            this.value6 = 1.0F;
            this.value7 = 1.0F;
            this.value8 = 1.0F;
            this.time3 = 0L;
         }
      }

      @Generated
      public String getText() {
         return this.text;
      }

      @Generated
      public int getCount() {
         return this.count;
      }

      @Generated
      public Entity getEntity() {
         return this.entity;
      }

      @Generated
      public float getValue5() {
         return this.value5;
      }

      @Generated
      public double getAmount() {
         return this.amount;
      }

      @Generated
      public double getAmount2() {
         return this.amount2;
      }

      @Generated
      public double getAmount4() {
         return this.amount4;
      }

      public boolean isFriendsStyle() {
         return this.entityEspStyle != null && PLAYERS_FRIENDS.equals(this.entityEspStyle.getText2());
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public float getValue7() {
         return this.value7;
      }

      @Generated
      public List<ItemStack> getItemStackList() {
         return this.itemStackList;
      }

      public void updateAlpha(long var1) {
         if (this.time3 == 0L) {
            this.value6 = this.enabled4 ? 1.0F : 0.0F;
         } else {
            float var3 = Math.clamp((float)(var1 - this.time3) / TEXT_1, 0.0F, 1.0F);
            float var4 = var3 * var3 * var3 * (var3 * (var3 * TEXT_2 - TEXT_3) + TEXT_4);
            this.value6 = this.value7 + (this.value8 - this.value7) * var4;
            if (var3 >= 1.0F) {
               this.value6 = this.value8;
               this.time3 = 0L;
            }
         }
      }

      @Generated
      public Language getLanguage() {
         return this.language;
      }

      @Generated
      public int getCount2() {
         return this.count2;
      }

      @Generated
      public GpuTextureView getTextureView() {
         return this.textureView;
      }

      public void reset() {
         this.enabled4 = false;
         this.value6 = 0.0F;
         this.value7 = 0.0F;
         this.value8 = 0.0F;
         this.time3 = 0L;
      }

      @Generated
      public Component getLabel2() {
         return this.label2;
      }

      public EntityEspRenderState(Entity var1) {
         this.entity = var1;
         this.count = var1.getId();
         this.enabled2 = var1 instanceof ItemEntity;
      }

      @Generated
      public String getText2() {
         return this.text2;
      }

      @Generated
      public boolean getEnabled4() {
         return this.enabled4;
      }
   }

   private record EntityEspLayout(
      float width,
      float height,
      int fontSize,
      int iconSize,
      int healthIconSize,
      float headSize,
      float nameWidth,
      float healthWidth,
      float pingWidth,
      float healthIconWidth,
      float pingIconWidth
   ) {
   }

   public record EntityEspRect(float x, float y, float width, float height) {
   }

   public static final class EntityEspOverlayState {
      public final EntityEspOverlay.EntityEspRenderState entityEspRenderState;
      public boolean enabled6;

      @Generated
      public boolean getEnabled6() {
         return this.enabled6;
      }

      public EntityEspOverlayState(EntityEspOverlay.EntityEspRenderState var1) {
         this.entityEspRenderState = var1;
      }

      @Generated
      public EntityEspOverlay.EntityEspRenderState getEntityEspRenderState() {
         return this.entityEspRenderState;
      }
   }

   private record EspNameTag(String text, float width, boolean overLevelled) {
   }

   private static final class EntityEspRow {
      public ItemStack itemStack2 = ItemStack.EMPTY;
      public final BatchedItemAtlas.BatchedItemEntry batchedItemEntry = new BatchedItemAtlas.BatchedItemEntry();
      public List<EntityEspOverlay.EspNameTag> espNameTagList = List.of();
      public boolean enabled7;

      public EntityEspRow() {
      }
   }
}
