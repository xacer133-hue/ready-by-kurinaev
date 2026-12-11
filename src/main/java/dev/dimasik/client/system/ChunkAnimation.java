package dev.dimasik.client.system;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.BetterMinecraft;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.system.MemoryStack;

public final class ChunkAnimation implements AutoCloseable {
   private static final String DIMASIKCHUNKOFFSETS = "DimasikChunkOffsets";
   public static final int TEXT_1 = 256;
   private static final int TEXT_2 = 4096;
   private final Map<ChunkAnimation.ChunkMeshProvider, GpuBufferSlice> map = new IdentityHashMap<>();
   private final List<GpuBuffer> bufferList = new ArrayList<>();
   private GpuBuffer buffer;
   private int count;
   private BetterMinecraft betterMinecraft;
   private static final String DIMASIKCHUNKOFFSETS2 = "DimasikChunkOffsets";
   private static final String OPENGL = "OpenGL";
   private static final long TEXT_3 = 4096L;
   private static final String SODIUM = "sodium";
   private static final String BLOCKS_BLOCK_LAYER = "blocks/block_layer_opaque";
   private static final String text = "vec3 position = _vert_position + translation;";
   private static final String VOID_MAIN = "void main() {";
   private static final String UNRECOGNIZED_SODIUM_TERRAIN = "Unrecognized Sodium terrain shader for chunk animation";
   private static final String text2 = "vec3 position = _vert_position + translation + dimasik_Offsets[_draw_id].xyz;";
   private static final String DIMASIK_ANIMATED_CHUNK = "Dimasik animated chunk offsets";
   private static final String DIMASIK_CHUNK_ZERO = "Dimasik chunk zero offsets";

   public void clear() {
      this.map.clear();
      this.count = 0;
      this.betterMinecraft = null;
   }

   public void ensureBuffer() {
      if (this.buffer == null || this.buffer.isClosed()) {
         MemoryStack var1 = MemoryStack.stackPush();

         try {
            this.buffer = RenderSystem.getDevice().createBuffer(() -> DIMASIK_CHUNK_ZERO, 128, var1.calloc(4096));
         } catch (Throwable var5) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (var1 != null) {
            var1.close();
         }
      }

      BetterMinecraft var6 = getModule();
      BetterMinecraft var2 = var6 != null && var6.isEnabled() && var6.animationChankov.getValue() ? var6 : null;
      if (this.betterMinecraft != var2) {
         this.map.clear();
      }

      this.betterMinecraft = var2;
      if (var2 == null && var6 != null) {
         var6.blockAnimOrigin.clearCache();
      }
   }

   public static String patchShader(Identifier var0, ShaderType var1, String var2) {
      if (var2 != null && var1 == ShaderType.VERTEX && var0.getNamespace().equals(SODIUM) && var0.getPath().equals(BLOCKS_BLOCK_LAYER)) {
         String var3 = text;
         String var4 = VOID_MAIN;
         if (var2.contains(var3) && var2.contains(var4)) {
            return var2.replace(var4, var4 + "").replace(var3, text2);
         } else {
            return var2;
         }
      } else {
         return var2;
      }
   }

   public GpuBufferSlice getBuffer(ChunkAnimation.ChunkMeshProvider var1) {
      return this.betterMinecraft == null ? this.buffer.slice() : this.map.computeIfAbsent(var1, this::uploadMesh);
   }

   private GpuBufferSlice uploadMesh(ChunkAnimation.ChunkMeshProvider var1) {
      MemoryStack var2 = MemoryStack.stackPush();

      GpuBufferSlice var15;
      label85: {
         label86: {
            GpuBufferSlice var16;
            try {
               ByteBuffer var3 = var2.calloc(4096);
               boolean var4 = false;

               for (ChunkAnimation.ChunkAnimationSection var8 : var1.dimasik$sections()) {
                  if (var8 != null && var8.dimasik$hasMesh()) {
                     Vec3 var9 = this.betterMinecraft.blockAnimOrigin.getBlockOrigin(var8, var8.dimasik$origin(), this.betterMinecraft);
                     if (var9.x != 0.0 || var9.y != 0.0 || var9.z != 0.0) {
                        int var10 = var8.dimasik$index() * 16;
                        var3.putFloat(var10, (float)var9.x);
                        var3.putFloat(var10 + 4, (float)var9.y);
                        var3.putFloat(var10 + 8, (float)var9.z);
                        var4 = true;
                     }
                  }
               }

               if (!var4) {
                  var15 = this.buffer.slice();
                  break label85;
               }

               if (!OPENGL.equals(RenderSystem.getDevice().getDeviceInfo().backendName())) {
                  var15 = GpuBufferSlices.uploadUniformBuffer(var3);
                  break label86;
               }

               if (this.count == this.bufferList.size()) {
                  this.bufferList.add(RenderSystem.getDevice().createBuffer(() -> DIMASIK_ANIMATED_CHUNK, 136, TEXT_3));
               }

               GpuBuffer var13 = this.bufferList.get(this.count++);
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var13.slice(), var3);
               var16 = var13.slice();
            } catch (Throwable var12) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var11) {
                     var12.addSuppressed(var11);
                  }
               }

               throw var12;
            }

            if (var2 != null) {
               var2.close();
            }

            return var16;
         }

         if (var2 != null) {
            var2.close();
         }

         return var15;
      }

      if (var2 != null) {
         var2.close();
      }

      return var15;
   }

   public static BetterMinecraft getModule() {
      DimasikClient var0 = DimasikClient.getDimasikClient();
      return var0 != null && var0.getClientManagerRegistry() != null && var0.getClientManagerRegistry().getManager() != null ? var0.getClientManagerRegistry().getManager().getBetterMinecraft() : null;
   }

   public static String getDimasikchunkoffsets2() {
      return DIMASIKCHUNKOFFSETS2;
   }

   @Override
   public void close() {
      this.clear();
      if (this.buffer != null && !this.buffer.isClosed()) {
         this.buffer.close();
      }

      this.buffer = null;

      for (GpuBuffer var2 : this.bufferList) {
         if (!var2.isClosed()) {
            var2.close();
         }
      }

      this.bufferList.clear();
   }

   public interface ChunkAnimationCloser {
      void dimasik$closeChunkAnimation();
   }

   public interface ChunkAnimationSection {
      int dimasik$index();

      boolean dimasik$hasMesh();

      BlockPos dimasik$origin();
   }

   public interface ChunkMeshProvider {
      ChunkAnimation.ChunkAnimationSection[] dimasik$sections();
   }
}
