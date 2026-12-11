package dev.dimasik.client.system;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;

public final class ProjectionBuffer implements AutoCloseable {
   private final Projection projection = new Projection();
   private final ProjectionMatrixBuffer projectionMatrixBuffer;
   private final float value;
   private final float value2;
   private final boolean enabled;

   public ProjectionBuffer(String var1, float var2, float var3, boolean var4) {
      this.projectionMatrixBuffer = new ProjectionMatrixBuffer(var1);
      this.value = var2;
      this.value2 = var3;
      this.enabled = var4;
   }

   @Override
   public void close() {
      this.projectionMatrixBuffer.close();
   }

   public GpuBufferSlice updateOrtho(float var1, float var2) {
      this.projection.setupOrtho(this.value, this.value2, var1, var2, this.enabled);
      return this.projectionMatrixBuffer.getBuffer(this.projection);
   }
}
