package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.PipRenderState;
import dev.dimasik.client.system.WingPreviewRenderer;
import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.LoadingScreenRenderer;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.HatPreviewRenderer;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.BackpackPreviewRenderer;
import dev.dimasik.client.system.AutoBuyPanel;
import dev.dimasik.client.system.WingPreviewState;
import dev.dimasik.client.system.CosmeticsPipState;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public class GuiRendererMixin {
   @Shadow
   @Final
   @Mutable
   private Map<Class<? extends PictureInPictureRenderState>, PictureInPictureRenderer<?>> pictureInPictureRenderers;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void addWingRenderer(CallbackInfo var1) {
      HashMap var2 = new HashMap<>(this.pictureInPictureRenderers);
      var2.put(WingPreviewState.class, new WingPreviewRenderer());
      var2.put(CosmeticsPipState.class, new HatPreviewRenderer());
      var2.put(PipRenderState.class, new BackpackPreviewRenderer());
      this.pictureInPictureRenderers = Map.copyOf(var2);
   }

   @Inject(method = "render()V", at = @At("TAIL"))
   private void renders(CallbackInfo var1) {
      if (!ConfigLoadingState.isLoading()) {
         Render2DEvent.Render2DPointEvent var2 = new Render2DEvent.Render2DPointEvent(
            (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos()
         );
         DimasikClient.getDimasikClient().getEventBus().post(var2);
         AutoBuyPanel.updateLayout();
         LoadingScreenRenderer.finish();
      }

      RenderContext.endItemRender();
   }
}
