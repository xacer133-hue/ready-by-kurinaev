package dev.dimasik.client.system;

import java.util.List;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.jspecify.annotations.Nullable;

public record WingPreviewState(
   List<WingPreviewState.WingPreviewLayout> wings,
   int x0,
   int y0,
   int x1,
   int y1,
   float scale,
   @Nullable ScreenRectangle scissorArea,
   @Nullable ScreenRectangle bounds
) implements PictureInPictureRenderState {
   public int getX1() {
      return this.x1;
   }

   public int getX0() {
      return this.x0;
   }

   public WingPreviewState(
      List<WingPreviewState.WingPreviewLayout> var1, int var2, int var3, int var4, int var5, float var6, @Nullable ScreenRectangle var7
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, PictureInPictureRenderState.getBounds(var2, var3, var4, var5, var7));
   }

   public int getY0() {
      return this.y0;
   }

   public int getY1() {
      return this.y1;
   }

   public record WingPreviewLayout(
      WingType type, WingAnimator animator, float delta, float alpha, float x, float y, float width, float height
   ) {
   }
}
