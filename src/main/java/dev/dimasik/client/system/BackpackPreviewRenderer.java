package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class BackpackPreviewRenderer extends PictureInPictureRenderer<PipRenderState> {
   private ModelBoundsConsumer modelBoundsConsumer;
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 15.0F;
   private static final float TEXT_3 = 205.0F;
   private static final float TEXT_4 = 15.0F;
   private static final float TEXT_5 = 205.0F;
   private static final int TEXT_6 = 15728880;
   private static final int TEXT_7 = 15728880;
   private static final String BACKPACK_PREVIEW = "backpack preview";
   private static final int TEXT_8 = 15728880;
   private static final int TEXT_9 = 15728880;

   protected void renderToTexture(PipRenderState var1, PoseStack var2, SubmitNodeCollector var3) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (var1.getX1() - var1.getX0()) * TEXT_1;

      for (PipRenderState.PipQuadState var6 : var1.previews()) {
         var2.pushPose();
         if (this.modelBoundsConsumer == null) {
            this.modelBoundsConsumer = this.measure(var6.variant());
         }

         this.modelBoundsConsumer.fit(var2, var6.x() - var4, var6.y(), var6.width(), var6.height());
         ModelBoundsConsumer.orient(var2, TEXT_2, TEXT_3, false);
         var3.submitCustomGeometry(var2, RenderTypes.entityTranslucent(BackpackRenderer.identifier), (var1x, var2x) -> {
            PoseStack var3x = new PoseStack();
            var3x.last().set(var1x);
            BackpackRenderer.renderDyed(var3x, var2x, TEXT_9, OverlayTexture.NO_OVERLAY, var6.variant(), var6.alpha());
         });
         var3.submitCustomGeometry(var2, RenderTypes.entityTranslucent(BackpackRenderer.identifier2), (var1x, var2x) -> {
            PoseStack var3x = new PoseStack();
            var3x.last().set(var1x);
            BackpackRenderer.renderBackpack(var3x, var2x, TEXT_8, OverlayTexture.NO_OVERLAY, var6.alpha());
         });
         var2.popPose();
      }
   }

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }

   public Class<PipRenderState> getRenderStateClass() {
      return PipRenderState.class;
   }

   private ModelBoundsConsumer measure(DyeColor var1) {
      ModelBoundsConsumer var2 = new ModelBoundsConsumer();
      PoseStack var3 = new PoseStack();
      ModelBoundsConsumer.orient(var3, TEXT_4, TEXT_5, false);
      BackpackRenderer.renderDyed(var3, var2, TEXT_6, OverlayTexture.NO_OVERLAY, var1, 1.0F);
      BackpackRenderer.renderBackpack(var3, var2, TEXT_7, OverlayTexture.NO_OVERLAY, 1.0F);
      return var2;
   }

   protected String getTextureLabel() {
      return BACKPACK_PREVIEW;
   }
}
