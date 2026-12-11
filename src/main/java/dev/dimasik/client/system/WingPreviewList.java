package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class WingPreviewList {
   private final Map<WingVariant, WingPreviewList.WingPreviewItem> map = new EnumMap<>(WingVariant.class);
   private final List<WingPreviewList.WingPreviewEntry> wingPreviewEntryList = new ArrayList<>();
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 0.5F;

   public void addEntry(WingVariant var1, float var2, float var3, float var4, float var5, float var6) {
      WingPreviewList.WingPreviewItem var7 = this.map
         .computeIfAbsent(var1, var0 -> new WingPreviewList.WingPreviewItem(var0.getWingType().createAnimator()));
      this.wingPreviewEntryList.add(new WingPreviewList.WingPreviewEntry(var1, var7, var2 + var4 * TEXT_2, var3 + var5 * TEXT_3, var4, var5, var6));
   }

   public void clear() {
      this.wingPreviewEntryList.clear();
   }

   public void render(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      if (!this.wingPreviewEntryList.isEmpty()) {
         PictureBounds var6 = PictureBounds.fromScreenRect(var2, var3, var4, var5);
         List var7 = this.wingPreviewEntryList
            .stream()
            .map(
               var1x -> new WingPreviewState.WingPreviewLayout(
                  var1x.wing.getWingType(),
                  var1x.preview.wingAnimator,
                  var1x.preview.tick(),
                  var1x.alpha,
                  var6.localX(var1x.x),
                  var6.localY(var1x.y),
                  var1x.width * var6.scaleX(),
                  var1x.height * var6.scaleY()
               )
            )
            .toList();
         var1.guiRenderState
            .addPicturesInPictureState(new WingPreviewState(var7, var6.getX1(), var6.getY1(), var6.getX2(), var6.getY2(), 1.0F, var6.clip()));
      }
   }

   private record WingPreviewEntry(
      WingVariant wing, WingPreviewList.WingPreviewItem preview, float x, float y, float width, float height, float alpha
   ) {
   }

   private static final class WingPreviewItem {
      public final WingAnimator wingAnimator;
      public long time = System.nanoTime();
      public static final long TEXT_1 = 50000000L;

      public WingPreviewItem(WingAnimator var1) {
         this.wingAnimator = var1;
         var1.setValue12();
      }

      public float tick() {
         long var1 = System.nanoTime();
         long var3 = TEXT_1;

         while (var1 - this.time >= var3) {
            this.wingAnimator.update();
            this.time += var3;
         }

         return Math.min(1.0F, (float)(var1 - this.time) / (float)var3);
      }
   }
}
