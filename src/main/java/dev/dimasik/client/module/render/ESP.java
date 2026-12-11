package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ESP extends Module {
   private static final int TEXT_110 = 96;
   private static final int TEXT_23 = -13303968;
   private static final int TEXT_32 = -57312;
   private static final double TEXT_42 = 0.18;
   private static final double TEXT_5 = 0.06;
   private final ItemListSetting otobrazhat;
   private final SliderSetting distance;
   private final CheckboxSetting outline;
   private final ColorSetting colorFriends;
   private final int[] counts;
   private final EventListener<WorldRenderEvent> eventListener;
   private static final String ESP2 = "ESP";
   private static final String PODTSVETKA_IGROKOV = "Подцветка игроков";
   private static final String OTOBRAZHAT = "Отображать";
   private static final String IGROKOV = "Игроков";
   private static final String FRIENDS = "Друзей";
   private static final String SELF = "Себя";
   private static final String MOBOV = "Мобов";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_6 = 72.0F;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 200.0F;
   private static final String OUTLINE = "Обводка";
   private static final String COLOR_FRIENDS = "Цвет друзей";
   private static final int TEXT_9 = -13303968;
   private static final String SELF2 = "Себя";
   private static final String FRIENDS2 = "Друзей";
   private static final String IGROKOV2 = "Игроков";
   private static final String MOBOV2 = "Мобов";
   private static final float TEXT_10 = 0.09F;
   private static final float TEXT_11 = 0.06F;
   private static final float TEXT_12 = 1.0869565F;
   private static final float TEXT_13 = 0.62F;
   private static final float TEXT_14 = 0.8F;
   private static final float TEXT_15 = 0.2F;
   private static final float TEXT_16 = 255.0F;
   private static final float TEXT_17 = 10.0F;
   private static final int TEXT_18 = -57312;
   private static final double TEXT_19 = 0.001;
   private static final double TEXT_20 = 0.24;
   private static final double TEXT_21 = 0.18;
   private static final float TEXT_22 = 0.5F;
   private static final String FRIENDS3 = "Друзей";

   private int getEntityColor(Entity var1, float var2) {
      int var3;
      if (var1 instanceof Player var4 && var4 != mc.player && this.isFriend(var4)) {
         var3 = this.colorFriends.getValue();
      } else if (var1 instanceof Player) {
         var3 = ColorHelper.getRainbowColor(var1.getId() * 17);
      } else {
         var3 = ColorHelper.getRainbowColor(var1.getId() * 11);
      }

      if (var1 instanceof LivingEntity var6 && var6.hurtTime > 0) {
         float var5 = Mth.clamp((var6.hurtTime - var2) / TEXT_17, 0.0F, 1.0F);
         if (var5 > 0.0F) {
            var3 = ColorHelper.lerpColor(var3, TEXT_18, var5);
         }
      }

      return var3;
   }

   private boolean isFriend(Player var1) {
      return var1.getGameProfile() != null && var1.getGameProfile().name() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name())
         : false;
   }

   private int withAlpha(int var1, int var2) {
      return ColorHelper.packArgb(ColorHelper.getRed(var1), ColorHelper.getGreen(var1), ColorHelper.getBlue(var1), var2);
   }

   private int scaleColor(int var1, float var2) {
      return ColorHelper.packArgb(
         Mth.clamp(Math.round(ColorHelper.getRed(var1) * var2), 0, 255),
         Mth.clamp(Math.round(ColorHelper.getGreen(var1) * var2), 0, 255),
         Mth.clamp(Math.round(ColorHelper.getBlue(var1) * var2), 0, 255),
         ColorHelper.getAlpha(var1)
      );
   }

   private void renderBox(Pose var1, VertexConsumer var2, Entity var3, Vec3 var4, float var5, float var6) {
      Vec3 var7 = this.getInterpolatedPos(var3, var5);
      AABB var8 = var3.getBoundingBox().move(var7.x - var3.getX(), var7.y - var3.getY(), var7.z - var3.getZ());
      float var9 = var3 instanceof Player ? TEXT_10 : TEXT_11;
      AABB var10 = var8.inflate(var9).move(-var4.x, -var4.y, -var4.z);
      int var11 = this.getEntityColor(var3, var5);
      float var12 = 1.0F - Mth.clamp(mc.player.distanceTo(var3) / var6, 0.0F, 1.0F);
      int var13 = this.scaleColor(var11, TEXT_12);
      int var14 = this.scaleColor(var11, TEXT_13);
      int var15 = this.scaleColor(var11, TEXT_14);
      this.counts[0] = ColorHelper.getRainbowColor(var13, var15, 0, 10);
      this.counts[1] = ColorHelper.getRainbowColor(var15, var14, 90, 10);
      this.counts[2] = ColorHelper.getRainbowColor(var14, var15, 180, 10);
      this.counts[3] = ColorHelper.getRainbowColor(var15, var13, 270, 10);
      int var16 = Math.round(Mth.clamp(var12, TEXT_15, 1.0F) * TEXT_16);
      this.renderBox(var1, var2, var10, this.counts, var16);
   }

   public ESP() {
      super(ESP2, PODTSVETKA_IGROKOV, Category.RENDER);
      this.otobrazhat = new ItemListSetting(
         OTOBRAZHAT,
         new ModuleOption(IGROKOV, true),
         new ModuleOption(FRIENDS, true),
         new ModuleOption(SELF, false),
         new ModuleOption(MOBOV, true)
      );
      this.distance = new SliderSetting(DISTANCE, TEXT_6, TEXT_7, TEXT_8).setValue4(1.0F);
      this.outline = new CheckboxSetting(OUTLINE, true);
      this.colorFriends = new ColorSetting(COLOR_FRIENDS, false, TEXT_9).visibleWhen(() -> this.otobrazhat.isOptionEnabled(FRIENDS3));
      this.counts = new int[4];
      this.eventListener = this::render;
      this.addSettings(this.otobrazhat, this.distance, this.outline, this.colorFriends);
   }

   private boolean isValidTarget(Entity var1) {
      if (var1 == null || !var1.isAlive() || var1.isRemoved()) {
         return false;
      }

      if (!(var1 instanceof LivingEntity)) {
         return false;
      }

      if (var1 != mc.player && var1 != mc.getCameraEntity()) {
         if (var1 instanceof Player var2) {
            if (this.isBot(var2)) {
               return false;
            } else {
               return this.isFriend(var2) ? this.otobrazhat.isOptionEnabled(FRIENDS2) : this.otobrazhat.isOptionEnabled(IGROKOV2);
            }
         } else {
            return this.otobrazhat.isOptionEnabled(MOBOV2);
         }
      } else {
         return mc.options.getCameraType().isFirstPerson() ? false : this.otobrazhat.isOptionEnabled(SELF2);
      }
   }

   private void render(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null) {
         if (this.outline.getValue()) {
            Pose var2 = var1.getPoseStack().last();
            VertexConsumer var3 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
            float var4 = var1.getValue();
            Vec3 var5 = var1.getPosition();
            int var6 = 0;
            float var7 = Math.max(this.distance.getValue(), 1.0F);
            float var8 = var7 * var7;

            for (Entity var10 : mc.level.entitiesForRendering()) {
               if (var6 >= 96) {
                  break;
               }

               if (this.isValidTarget(var10) && !(mc.player.distanceToSqr(var10) > var8)) {
                  this.renderBox(var2, var3, var10, var5, var4, var7);
                  var6++;
               }
            }
         }
      }
   }

   private void drawLine(Pose var1, VertexConsumer var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16) {
      double var17 = var9 - var3;
      double var19 = var11 - var5;
      double var21 = var13 - var7;
      double var23 = Math.sqrt(var17 * var17 + var19 * var19 + var21 * var21);
      if (!(var23 < TEXT_19)) {
         double var25 = var17 / var23;
         double var27 = var19 / var23;
         double var29 = var21 / var23;
         double var31 = TEXT_20;

         for (double var33 = 0.0; var33 < var23; var33 += var31) {
            double var35 = Math.min(var33 + TEXT_21, var23);
            if (!(var35 <= var33)) {
               float var37 = (float)(var33 / var23);
               float var38 = (float)(var35 / var23);
               BoxRenderer.addLine(
                  var1,
                  var2,
                  (float)(var3 + var25 * var33),
                  (float)(var5 + var27 * var33),
                  (float)(var7 + var29 * var33),
                  (float)(var3 + var25 * var35),
                  (float)(var5 + var27 * var35),
                  (float)(var7 + var29 * var35),
                  ColorHelper.mixColors(var15, var16, (var37 + var38) * TEXT_22)
               );
            }
         }
      }
   }

   private void renderBox(Pose var1, VertexConsumer var2, AABB var3, int[] var4, int var5) {
      int var6 = this.withAlpha(var4[0], var5);
      int var7 = this.withAlpha(var4[1], var5);
      int var8 = this.withAlpha(var4[2], var5);
      int var9 = this.withAlpha(var4[3], var5);
      double var10 = var3.minX;
      double var12 = var3.minY;
      double var14 = var3.minZ;
      double var16 = var3.maxX;
      double var18 = var3.maxY;
      double var20 = var3.maxZ;
      this.drawLine(var1, var2, var10, var12, var14, var16, var12, var14, var6, var7);
      this.drawLine(var1, var2, var16, var12, var14, var16, var12, var20, var7, var8);
      this.drawLine(var1, var2, var16, var12, var20, var10, var12, var20, var8, var9);
      this.drawLine(var1, var2, var10, var12, var20, var10, var12, var14, var9, var6);
      this.drawLine(var1, var2, var10, var18, var14, var16, var18, var14, var6, var7);
      this.drawLine(var1, var2, var16, var18, var14, var16, var18, var20, var7, var8);
      this.drawLine(var1, var2, var16, var18, var20, var10, var18, var20, var8, var9);
      this.drawLine(var1, var2, var10, var18, var20, var10, var18, var14, var9, var6);
      this.drawLine(var1, var2, var10, var12, var14, var10, var18, var14, var6, var6);
      this.drawLine(var1, var2, var16, var12, var14, var16, var18, var14, var7, var7);
      this.drawLine(var1, var2, var16, var12, var20, var16, var18, var20, var8, var8);
      this.drawLine(var1, var2, var10, var12, var20, var10, var18, var20, var9, var9);
   }

   private Vec3 getInterpolatedPos(Entity var1, float var2) {
      return new Vec3(Mth.lerp(var2, var1.xOld, var1.getX()), Mth.lerp(var2, var1.yOld, var1.getY()), Mth.lerp(var2, var1.zOld, var1.getZ()));
   }

   private boolean isBot(Player var1) {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var1);
   }
}
