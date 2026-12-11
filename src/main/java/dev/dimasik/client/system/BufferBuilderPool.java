package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexFormat;

public final class BufferBuilderPool implements AutoCloseable {
   private final ByteBufferBuilder byteBufferBuilder;

   public void clear() {
      this.byteBufferBuilder.clear();
   }

   @Override
   public void close() {
      this.byteBufferBuilder.close();
   }

   public static BufferBuilderPool getPooledBufferBuilder() {
      return BufferBuilderPool.PooledBufferBuilder.bufferBuilderPool;
   }

   public BufferBuilderPool(int var1) {
      this.byteBufferBuilder = new ByteBufferBuilder(var1);
   }

   public BufferBuilder createBuffer(PrimitiveTopology var1, VertexFormat var2) {
      return new BufferBuilder(this.byteBufferBuilder, var1, var2);
   }

   private static final class PooledBufferBuilder {
      public static final BufferBuilderPool bufferBuilderPool = new BufferBuilderPool(BufferBuilderPool.PooledBufferBuilder.TEXT_1);
      public static final int TEXT_1 = 786432;

      public PooledBufferBuilder() {
      }
   }
}
