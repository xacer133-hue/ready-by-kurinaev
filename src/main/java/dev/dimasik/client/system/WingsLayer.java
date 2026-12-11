package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class WingsLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private final Map<UUID, PlayerSimulationState> map = new HashMap<>();
   private static final float TEXT_1 = 0.01F;
   private static final double TEXT_2 = -0.0625;
   private static final double TEXT_3 = 0.0625;

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (var7.level != null) {
         if (var7.level.getEntity(var4.id) instanceof Player var8) {
            String var24 = CosmeticsSettings.getCosmeticForPlayer(var8, CosmeticCategory.WINGS);
            if (!CosmeticsSettings.isPartyMember(var8) || var24 != null) {
               if (var24 != null || !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.WINGS)) {
                  float var10 = var24 == null ? CosmeticsSettings.getAnimationValue() : 1.0F;
                  if (!(var10 < TEXT_1) && CosmeticsSettings.shouldRender(var8, var7)) {
                     WingType var11;
                     try {
                        var11 = var24 == null ? CosmeticsSettings.getWingVariant().getWingType() : WingVariant.valueOf(var24).getWingType();
                     } catch (IllegalArgumentException var22) {
                        return;
                     }

                     PlayerSimulationState var12 = this.map.computeIfAbsent(var8.getUUID(), var1x -> new PlayerSimulationState(var11));
                     if (var12.getWingType() != var11) {
                        var12 = new PlayerSimulationState(var11);
                        this.map.put(var8.getUUID(), var12);
                     }

                     var12.update(var8);
                     Object var13 = ModelPartBender.getOrCreateBendState(((PlayerModel)this.getParentModel()).root());
                     var1.pushPose();

                     try {
                        var1.translate(0.0, TEXT_2, var8.getItemBySlot(EquipmentSlot.CHEST).isEmpty() ? 0.0 : TEXT_3);
                        ((PlayerModel)this.getParentModel()).body.translateAndRotate(var1);
                        AvatarCosmeticsRenderer.renderEmote2(var4, var1);
                        PlayerSimulationState var14 = var12;
                        float var15 = var10;
                        float var16 = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
                        boolean var17 = var4.outlineColor != 0;
                        boolean var18 = var4.isInvisible;
                        if (!var18) {
                           var2.submitCustomGeometry(var1, RenderTypes.entityCutout(var11.getIdentifier()), (var5x, var6x) -> {
                              PoseStack var7x = new PoseStack();
                              var7x.mulPose(var5x.pose());
                              var11.getWingModel().renderWings(var14.getWingAnimator(), var16, var7x, var6x, var3, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, var15);
                           });
                        }

                        if (var17) {
                           OutlineQueue.addEntry(var1.last(), var11, var14.getWingAnimator(), var16, var4.outlineColor);
                        }
                     } finally {
                        var1.popPose();
                        ModelPartBender.setThreadLocal(var13);
                     }
                  }
               }
            }
         }
      }
   }

   public WingsLayer(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }
}
