package dev.dimasik.client.system;

public final class RenderEvent extends WorldRenderEvent {
   public RenderEvent(WorldRenderEvent var1) {
      super(var1.getDeltaTracker(), var1.getPoseStack(), var1.getGeometryBatch(), var1.getPosition(), var1.getValue(), var1.getMatrix(), var1.getMatrix2());
   }
}
