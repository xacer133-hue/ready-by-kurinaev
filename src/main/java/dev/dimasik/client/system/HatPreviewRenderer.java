package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class HatPreviewRenderer extends PictureInPictureRenderer<CosmeticsPipState> {
   private final Map<BedrockModel, ModelBoundsConsumer> map = new WeakHashMap<>();
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 15.0F;
   private static final float TEXT_3 = 205.0F;
   private static final float TEXT_4 = 15.0F;
   private static final float TEXT_5 = 205.0F;
   private static final int TEXT_6 = 15728880;
   private static final String HAT_PREVIEW = "hat preview";
   private static final int TEXT_7 = 15728880;

   protected void renderToTexture(CosmeticsPipState var1, PoseStack var2, SubmitNodeCollector var3) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (var1.getX1() - var1.getX0()) * TEXT_1;

      for (CosmeticsPipState.CosmeticsPipLayout var6 : var1.hats()) {
         CosmeticEntry var7 = var6.hat();
         var2.pushPose();
         this.map.computeIfAbsent(var7.model(), this::measure).fit(var2, var6.x() - var4, var6.y(), var6.width(), var6.height());
         ModelBoundsConsumer.orient(var2, TEXT_2, TEXT_3, var7.model().enabled3);
         var3.submitCustomGeometry(var2, RenderTypes.entityTranslucent(var7.texture()), (var2x, var3x) -> {
            PoseStack var4x = new PoseStack();
            var4x.last().set(var2x);
            CuboidModelRenderer.render(var4x, var3x, var7.model(), TEXT_7, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, var6.alpha());
         });
         var2.popPose();
      }
   }

   protected String getTextureLabel() {
      return HAT_PREVIEW;
   }

   public Class<CosmeticsPipState> getRenderStateClass() {
      return CosmeticsPipState.class;
   }

   private ModelBoundsConsumer measure(BedrockModel var1) {
      ModelBoundsConsumer var2 = new ModelBoundsConsumer();
      PoseStack var3 = new PoseStack();
      ModelBoundsConsumer.orient(var3, TEXT_4, TEXT_5, var1.enabled3);
      CuboidModelRenderer.render(var3, var2, var1, TEXT_6, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
      return var2;
   }

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }
}
