package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class SkeletonESP extends Module {
   private final ColorSetting color;
   private final ColorSetting colorFriends;
   private final SliderSetting thickness;
   private final EventListener<WorldRenderEvent> eventListener;
   private static final String SKELETONESP = "SkeletonESP";
   private static final String RENDERIT_SKELET_IGROKOV = "Рендерит скелет игроков линиями";
   private static final String COLOR = "Цвет";
   private static final String COLOR_FRIENDS = "Цвет друзей";
   private static final int TEXT_110 = -16711936;
   private static final String THICKNESS = "Толщина";
   private static final float TEXT_210 = 1.5F;
   private static final float TEXT_310 = 0.5F;
   private static final float TEXT_410 = 3.0F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 1.05F;
   private static final double TEXT_8 = 1.6;
   private static final double TEXT_9 = 1.2;
   private static final double TEXT_10 = 0.6;
   private static final double TEXT_11 = 0.33F;
   private static final double TEXT_12 = 0.8;
   private static final double TEXT_13 = 0.15;
   private static final double TEXT_14 = 1.5;
   private static final double TEXT_15 = 1.2;
   private static final double TEXT_16 = 0.6;
   private static final double TEXT_17 = 0.8;
   private static final double TEXT_18 = 0.1;
   private static final double TEXT_19 = 0.33F;
   private static final double TEXT_20 = 0.25;
   private static final double TEXT_21 = 1.25;
   private static final double TEXT_22 = 0.95;
   private static final double TEXT_23 = 0.45;
   private static final double TEXT_24 = 0.55;
   private static final double TEXT_25 = 0.1;
   private static final double TEXT_26 = 1.5;
   private static final double TEXT_27 = 1.2;
   private static final double TEXT_28 = 0.6;
   private static final double TEXT_29 = 0.8;
   private static final double TEXT_30 = 0.1;
   private static final double TEXT_31 = 0.33F;
   private static final double TEXT_32 = 1.5;
   private static final double TEXT_33 = 1.2;
   private static final double TEXT_34 = 0.6;
   private static final double TEXT_35 = 0.8;
   private static final double TEXT_36 = 0.1;
   private static final double TEXT_37 = 0.33F;
   private static final float TEXT_38 = -50.0F;
   private static final float TEXT_39 = 50.0F;
   private static final float TEXT_40 = 3.0F;
   private static final float TEXT_41 = 0.8F;
   private static final float TEXT_42 = 0.6662F;
   private static final float value = (float) Math.PI;
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.6662F;
   private static final float TEXT_45 = 0.5F;
   private static final float TEXT_46 = 0.6662F;
   private static final float TEXT_47 = 1.4F;
   private static final float TEXT_48 = 0.6662F;
   private static final float value2 = (float) Math.PI;
   private static final float TEXT_49 = 1.4F;
   private static final float TEXT_50 = 90.0F;
   private static final float TEXT_51 = -0.1F;
   private static final float TEXT_52 = 4.0F;
   private static final float TEXT_53 = 0.5F;
   private static final float value3 = 180.0F / (float)Math.PI;
   private static final float value4 = 180.0F / (float)Math.PI;
   private static final float value5 = 180.0F / (float)Math.PI;
   private static final float value6 = 180.0F / (float)Math.PI;
   private static final float TEXT_54 = 0.0025F;

   public SkeletonESP() {
      super(SKELETONESP, RENDERIT_SKELET_IGROKOV, Category.RENDER);
      this.color = new ColorSetting(COLOR, false, -1);
      this.colorFriends = new ColorSetting(COLOR_FRIENDS, false, TEXT_110);
      this.thickness = new SliderSetting(THICKNESS, TEXT_210, TEXT_310, TEXT_410).setValue4(TEXT_5);
      this.eventListener = this::render;
      this.addSettings(this.color, this.colorFriends, this.thickness);
   }

   private void renderOutline(PoseStack var1, VertexConsumer var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      BoxRenderer.addLine(var1.last(), var2, var3, var4, var5, var6, var7, var8, var9);
      float var10 = Math.max(0.0F, this.thickness.getValue() - 1.0F) * TEXT_54;
      if (var10 > 0.0F) {
         BoxRenderer.addLine(var1.last(), var2, var3 + var10, var4, var5, var6 + var10, var7, var8, var9);
         BoxRenderer.addLine(var1.last(), var2, var3 - var10, var4, var5, var6 - var10, var7, var8, var9);
         BoxRenderer.addLine(var1.last(), var2, var3, var4, var5 + var10, var6, var7, var8 + var10, var9);
         BoxRenderer.addLine(var1.last(), var2, var3, var4, var5 - var10, var6, var7, var8 - var10, var9);
      }
   }

   private void renderSkeleton(PoseStack var1, VertexConsumer var2, Player var3, Vec3 var4, float var5) {
      double var6 = Mth.lerp(var5, var3.xo, var3.getX()) - var4.x;
      double var8 = Mth.lerp(var5, var3.yo, var3.getY()) - var4.y;
      double var10 = Mth.lerp(var5, var3.zo, var3.getZ()) - var4.z;
      float var12 = var3.isBaby() ? TEXT_6 : TEXT_7;
      double var13 = var8 + TEXT_8 * var12;
      double var15 = var8 + TEXT_9 * var12;
      double var17 = var8 + TEXT_10 * var12;
      double var19 = TEXT_11;
      double var21 = var8 + TEXT_12 * var12;
      double var23 = TEXT_13 * var12;
      double var25 = var8;
      boolean var27 = var3.isVisuallySwimming() || var3.isSwimming();
      boolean var28 = var3.isFallFlying();
      boolean var29 = var3.isVisuallyCrawling() && !var3.isCrouching();
      boolean var30 = var3.isCrouching();
      if (var27) {
         var13 = var8 + TEXT_14 * var12;
         var15 = var8 + TEXT_15 * var12;
         var17 = var8 + TEXT_16 * var12;
         var21 = var8 + TEXT_17 * var12;
         var25 = var8 + TEXT_18 * var12;
         var19 = TEXT_19;
         var23 = TEXT_20 * var12;
      } else if (var30) {
         var13 = var8 + TEXT_21 * var12;
         var15 = var8 + TEXT_22 * var12;
         var17 = var8 + TEXT_23 * var12;
         var21 = var8 + TEXT_24 * var12;
         var25 = var8 - TEXT_25 * var12;
      } else if (var28) {
         var13 = var8 + TEXT_26 * var12;
         var15 = var8 + TEXT_27 * var12;
         var17 = var8 + TEXT_28 * var12;
         var21 = var8 + TEXT_29 * var12;
         var25 = var8 + TEXT_30 * var12;
         var19 = TEXT_31;
      } else if (var29) {
         var13 = var8 + TEXT_32 * var12;
         var15 = var8 + TEXT_33 * var12;
         var17 = var8 + TEXT_34 * var12;
         var21 = var8 + TEXT_35 * var12;
         var25 = var8 + TEXT_36 * var12;
         var19 = TEXT_37;
      }

      int var31 = DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var3.getName().getString()) ? this.colorFriends.getValue() : this.color.getValue();
      float var32 = Mth.rotLerp(var5, var3.yBodyRotO, var3.yBodyRot);
      float var33 = Mth.rotLerp(var5, var3.yHeadRotO, var3.yHeadRot);
      float var34 = Mth.lerp(var5, var3.xRotO, var3.getXRot());
      float var35 = var33 - var32;
      var34 = Mth.clamp(var34, TEXT_38, TEXT_39);
      float var36 = var3.walkAnimation.position(var5);
      float var37 = var3.walkAnimation.speed(var5);
      if (var3.isBaby()) {
         var36 *= TEXT_40;
         var37 *= TEXT_41;
      }

      if (var37 > 1.0F) {
         var37 = 1.0F;
      }

      float var38 = 0.0F;
      float var39 = 0.0F;
      float var40 = 0.0F;
      float var41 = 0.0F;
      if (!var27 && !var28 && !var29) {
         var38 = Mth.cos(var36 * TEXT_42 + value) * 2.0F * var37 * TEXT_43;
         var39 = Mth.cos(var36 * TEXT_44) * 2.0F * var37 * TEXT_45;
         var40 = Mth.cos(var36 * TEXT_46) * TEXT_47 * var37;
         var41 = Mth.cos(var36 * TEXT_48 + value2) * TEXT_49 * var37;
      }

      var1.pushPose();
      var1.translate(var6, var8, var10);
      var1.mulPose(Axis.YP.rotationDegrees(-var32));
      if (var27 || var28 || var29) {
         var1.mulPose(Axis.XP.rotationDegrees(var34 + TEXT_50));
      } else if (var30) {
         var1.translate(0.0F, TEXT_51 * var12, 0.0F);
         var1.mulPose(Axis.XP.rotationDegrees(TEXT_52));
      }

      var1.pushPose();
      var1.translate(0.0F, (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.YP.rotationDegrees(-var35));
      if (!var27 && !var28 && !var29) {
         var1.mulPose(Axis.XP.rotationDegrees(var34 * TEXT_53));
      }

      this.renderOutline(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var13 - var15), 0.0F, var31);
      var1.popPose();
      this.renderOutline(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, 0.0F, (float)(var17 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)(-var19), (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var39 * value3));
      this.renderOutline(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var21 - var15), 0.0F, var31);
      var1.popPose();
      this.renderOutline(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, (float)(-var19), (float)(var15 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)var19, (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var38 * value4));
      this.renderOutline(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var21 - var15), 0.0F, var31);
      var1.popPose();
      this.renderOutline(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, (float)var19, (float)(var15 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)(-var23), (float)(var17 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var41 * value5));
      this.renderOutline(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var25 - var17), 0.0F, var31);
      var1.popPose();
      this.renderOutline(var1, var2, 0.0F, (float)(var17 - var8), 0.0F, (float)(-var23), (float)(var17 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)var23, (float)(var17 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var40 * value6));
      this.renderOutline(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var25 - var17), 0.0F, var31);
      var1.popPose();
      this.renderOutline(var1, var2, 0.0F, (float)(var17 - var8), 0.0F, (float)var23, (float)(var17 - var8), 0.0F, var31);
      var1.popPose();
   }

   private void render(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null) {
         PoseStack var2 = var1.getPoseStack();
         VertexConsumer var3 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         float var4 = var1.getValue();
         Vec3 var5 = var1.getPosition();

         for (AbstractClientPlayer var7 : mc.level.players()) {
            if (this.shouldRender(var7)) {
               this.renderSkeleton(var2, var3, var7, var5, var4);
            }
         }
      }
   }

   private boolean shouldRender(Player var1) {
      if (!var1.isAlive() || var1.isRemoved()) {
         return false;
      } else if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var1)) {
         return false;
      } else {
         return var1 == mc.player ? !mc.options.getCameraType().isFirstPerson() : true;
      }
   }
}
