package dev.dimasik.client.system;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;

public final class GpuBufferSlices {
   private static final long TEXT_1 = 4L;

   private GpuBufferSlices() {
   }

   public static GpuBufferSlice uploadBuffer(ByteBuffer var0, int var1) {
      GpuDevice var2 = RenderSystem.getDevice();
      return var2.createCommandEncoder().transientMemory().uploadStaging(var0, TEXT_1, 32, var0.remaining(), var1);
   }

   public static GpuBufferSlice uploadUniformBuffer(ByteBuffer var0) {
      GpuDevice var1 = RenderSystem.getDevice();
      long var2 = var1.getDeviceInfo().limits().minUniformOffsetAlignment();
      return var1.createCommandEncoder().transientMemory().uploadStaging(var0, var2, 128);
   }
}
