package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;

public final class BackpackLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final float TEXT_1 = 0.01F;
   private static final double TEXT_2 = 0.18;
   private static final float TEXT_3 = 180.0F;
   private static final float TEXT_4 = 0.8F;
   private static final float TEXT_5 = 0.8F;
   private static final float TEXT_6 = 0.8F;

   private boolean visibleFor(Player var1, Minecraft var2) {
      return CosmeticsSettings.isCosmeticsVisible(var1, var2);
   }

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (var7.level != null && !var4.isInvisible && var7.level.getEntity(var4.id) instanceof Player var8 && this.visibleFor(var8, var7)) {
         String var18 = CosmeticsSettings.getCosmeticForPlayer(var8, CosmeticCategory.BACKPACKS);
         if ((!CosmeticsSettings.isPartyMember(var8) || var18 != null) && (var18 != null || !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.BACKPACKS))) {
            float var10 = var18 == null ? CosmeticsSettings.getAnimation() : 1.0F;
            if (!(var10 < TEXT_1)) {
               DyeColor var11;
               try {
                  var11 = var18 == null ? CosmeticsSettings.getDyeColor() : DyeColor.valueOf(var18);
               } catch (IllegalArgumentException var17) {
                  return;
               }

               Object var12 = ModelPartBender.getOrCreateBendState(((PlayerModel)this.getParentModel()).root());
               var1.pushPose();

               try {
                  ((PlayerModel)this.getParentModel()).body.translateAndRotate(var1);
                  AvatarCosmeticsRenderer.renderEmote2(var4, var1);
                  var1.translate(0.0, 0.0, TEXT_2);
                  var1.mulPose(Axis.YP.rotationDegrees(TEXT_3));
                  var1.scale(TEXT_4, TEXT_5, TEXT_6);
                  var2.submitCustomGeometry(var1, RenderTypes.entityTranslucent(BackpackRenderer.identifier), (var3x, var4x) -> {
                     PoseStack var5x = new PoseStack();
                     var5x.mulPose(var3x.pose());
                     BackpackRenderer.renderDyed(var5x, var4x, var3, OverlayTexture.NO_OVERLAY, var11, var10);
                  });
                  var2.submitCustomGeometry(var1, RenderTypes.entityTranslucent(BackpackRenderer.identifier2), (var2x, var3x) -> {
                     PoseStack var4x = new PoseStack();
                     var4x.mulPose(var2x.pose());
                     BackpackRenderer.renderBackpack(var4x, var3x, var3, OverlayTexture.NO_OVERLAY, var10);
                  });
               } finally {
                  var1.popPose();
                  ModelPartBender.setThreadLocal(var12);
               }
            }
         }
      }
   }

   public BackpackLayer(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }
}
