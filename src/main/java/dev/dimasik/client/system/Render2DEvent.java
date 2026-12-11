package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Render2DEvent extends CancellableEvent implements EventMarker {
   private final float value;
   private final float value2;
   private final GuiGraphicsExtractor graphics;

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public GuiGraphicsExtractor getGraphics() {
      return this.graphics;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public Render2DEvent(float var1, float var2, GuiGraphicsExtractor var3) {
      this.value = var1;
      this.value2 = var2;
      this.graphics = var3;
   }

   public static class Render2DPointEvent extends Render2DEvent {
      public Render2DPointEvent(float var1, float var2) {
         super(var1, var2, null);
      }
   }

   public static class Render2DEventData extends Render2DEvent {
      public Render2DEventData(float var1, float var2, GuiGraphicsExtractor var3) {
         super(var1, var2, var3);
      }
   }

   public static class Render2DEventPayload extends Render2DEvent {
      public Render2DEventPayload(float var1, float var2, GuiGraphicsExtractor var3) {
         super(var1, var2, var3);
      }
   }
}
