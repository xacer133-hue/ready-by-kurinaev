package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class CosmeticsPreviewManager {
   private final List<CosmeticsPreviewManager.CosmeticPreviewSlot> cosmeticPreviewSlotList = new ArrayList<>();
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;

   public void clear() {
      this.cosmeticPreviewSlotList.clear();
   }

   public void renderPreviews(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      if (!this.cosmeticPreviewSlotList.isEmpty()) {
         PictureBounds var6 = PictureBounds.fromScreenRect(var2, var3, var4, var5);
         List var7 = this.cosmeticPreviewSlotList
            .stream()
            .map(
               var1x -> new CosmeticsPipState.CosmeticsPipLayout(
                  var1x.hat, var1x.alpha, var6.localX(var1x.x), var6.localY(var1x.y), var1x.width * var6.scaleX(), var1x.height * var6.scaleY()
               )
            )
            .toList();
         var1.guiRenderState
            .addPicturesInPictureState(new CosmeticsPipState(var7, var6.getX1(), var6.getY1(), var6.getX2(), var6.getY2(), 1.0F, var6.clip()));
      }
   }

   public void addPreviewSlot(CosmeticEntry var1, float var2, float var3, float var4, float var5, float var6) {
      this.cosmeticPreviewSlotList.add(new CosmeticsPreviewManager.CosmeticPreviewSlot(var1, var2 + var4 * TEXT_1, var3 + var5 * TEXT_2, var6, var4, var5));
   }

   private record CosmeticPreviewSlot(CosmeticEntry hat, float x, float y, float alpha, float width, float height) {
   }
}
