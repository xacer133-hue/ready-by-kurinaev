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

public final class WingPreviewRenderer extends PictureInPictureRenderer<WingPreviewState> {
   private final Map<WingModel, ModelBoundsConsumer> map = new WeakHashMap<>();
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.96F;
   private static final float TEXT_3 = 0.96F;
   private static final float TEXT_4 = 24.0F;
   private static final float TEXT_5 = 200.0F;
   private static final float TEXT_6 = 24.0F;
   private static final float TEXT_7 = 200.0F;
   private static final int TEXT_8 = 15728880;
   private static final String WING_PREVIEW = "wing preview";
   private static final int TEXT_9 = 15728880;

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }

   protected String getTextureLabel() {
      return WING_PREVIEW;
   }

   private ModelBoundsConsumer measure(WingType var1) {
      ModelBoundsConsumer var2 = new ModelBoundsConsumer();
      PoseStack var3 = new PoseStack();
      ModelBoundsConsumer.orient(var3, TEXT_6, TEXT_7, false);
      WingAnimator var4 = var1.createAnimator();
      var4.setValue12();

      for (int var5 = 0; var5 < 17; var5++) {
         var1.getWingModel().renderWings(var4, 1.0F, var3, var2, TEXT_8, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

         for (int var6 = 0; var6 < 8; var6++) {
            var4.update();
         }
      }

      return var2;
   }

   protected void renderToTexture(WingPreviewState var1, PoseStack var2, SubmitNodeCollector var3) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (var1.getX1() - var1.getX0()) * TEXT_1;

      for (WingPreviewState.WingPreviewLayout var6 : var1.wings()) {
         WingType var7 = var6.type();
         var2.pushPose();
         this.map
            .computeIfAbsent(var7.getWingModel(), var2x -> this.measure(var7))
            .fit(var2, var6.x() - var4, var6.y(), var6.width() * TEXT_2, var6.height() * TEXT_3);
         ModelBoundsConsumer.orient(var2, TEXT_4, TEXT_5, false);
         var3.submitCustomGeometry(var2, RenderTypes.entityTranslucent(var7.getIdentifier()), (var2x, var3x) -> {
            PoseStack var4x = new PoseStack();
            var4x.last().set(var2x);
            var7.getWingModel().renderWings(var6.animator(), var6.delta(), var4x, var3x, TEXT_9, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, var6.alpha());
         });
         var2.popPose();
      }
   }

   public Class<WingPreviewState> getRenderStateClass() {
      return WingPreviewState.class;
   }
}
