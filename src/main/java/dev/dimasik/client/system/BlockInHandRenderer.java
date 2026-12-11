package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockInHandRenderer implements BlockStateRenderer {
   public static final BlockInHandRenderer renderer = new BlockInHandRenderer();
   private static final BlockDisplayContext blockDisplayContext = BlockDisplayContext.create();
   private final BlockModelRenderState blockModelRenderState = new BlockModelRenderState();
   private static final long TEXT_1 = 42L;
   private static final long TEXT_2 = 42L;
   private static final int TEXT_3 = 15728880;

   @Override
   public void updateBlockModel(BlockState var1, PoseStack var2, SubmitNodeCollector var3, int var4, ClientLevel var5, AbstractClientPlayer var6) {
      this.blockModelRenderState.clear();
      Minecraft.getInstance().getModelManager().getBlockModelSet().get(var1).update(this.blockModelRenderState, var1, blockDisplayContext, TEXT_2);
      this.blockModelRenderState.blockLightCoords = var1.emissiveRendering() ? TEXT_3 : LightCoordsUtil.pack(var1.getLightEmission(), 0);
      this.blockModelRenderState.submit(var2, var3, var4, OverlayTexture.NO_OVERLAY, 0);
   }

   public void renderBlock(SubmitNodeCollector var1, PoseStack var2, BlockState var3, int var4, int var5, int var6) {
      this.blockModelRenderState.clear();
      Minecraft.getInstance().getModelManager().getBlockModelSet().get(var3).update(this.blockModelRenderState, var3, blockDisplayContext, TEXT_1);
      this.blockModelRenderState.submit(var2, var1, var4, var5, var6);
   }
}
