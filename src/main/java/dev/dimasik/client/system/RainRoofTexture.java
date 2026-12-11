package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.system.MemoryStack;

public final class RainRoofTexture implements AutoCloseable {
   private static final int TEXT_1 = 128;
   private final int[] counts = new int[16384];
   private final int[] counts2 = new int[16384];
   private final MutableBlockPos mutableBlockPos = new MutableBlockPos();
   private NativeImage nativeImage;
   private GpuTexture texture;
   private GpuTextureView textureView;
   private GpuBuffer buffer;
   private ClientLevel level;
   private int count;
   private int count2;
   private int count3;
   private long time;
   private boolean enabled;
   private static final int TEXT_2 = 32768;
   private static final int TEXT_3 = 65535;
   private static final int TEXT_4 = 65535;
   private static final int TEXT_5 = -16777216;
   private static final long TEXT_6 = 100000000L;
   private static final double TEXT_7 = 128.0;
   private static final double TEXT_8 = 128.0;
   private static final double TEXT_9 = 128.0;
   private static final double TEXT_10 = 128.0;
   private static final float TEXT_11 = 0.0078125F;
   private static final String RAINROOF = "RainRoof";
   private static final String ROOFSAMPLER = "RoofSampler";
   private static final int count4 = Integer.MIN_VALUE;
   private static final int count5 = Integer.MIN_VALUE;
   private static final long TEXT_12 = 16L;
   private static final String AMBIENCE_RAIN_ROOF = "Ambience rain roof uniforms";
   private static final String AMBIENCE_RAIN_HEIGHTMAP = "Ambience rain heightmap";

   @Override
   public void close() {
      if (this.textureView != null) {
         this.textureView.close();
      }

      if (this.texture != null) {
         this.texture.close();
      }

      if (this.nativeImage != null) {
         this.nativeImage.close();
      }

      if (this.buffer != null && !this.buffer.isClosed()) {
         this.buffer.close();
      }

      this.textureView = null;
      this.texture = null;
      this.nativeImage = null;
      this.buffer = null;
      this.level = null;
      this.enabled = false;
      this.time = 0L;
      this.count3 = 0;
   }

   public void update(ClientLevel var1, Vec3 var2, CommandEncoder var3) {
      if (this.level != var1) {
         this.close();
         this.level = var1;
      }

      this.ensureTexture();
      int var4 = Mth.floor(var2.x) - 64;
      int var5 = Mth.floor(var2.z) - 64;
      long var6 = System.nanoTime();
      boolean var8 = var6 >= this.time;
      if (!this.enabled || var4 != this.count || var5 != this.count2 || var8) {
         this.count = var4;
         this.count2 = var5;

         for (int var9 = this.count2 >> 4; var9 <= this.count2 + 128 - 1 >> 4; var9++) {
            int var10 = Math.max(this.count2, var9 << 4);
            int var11 = Math.min(this.count2 + 128, var9 + 1 << 4);

            for (int var12 = this.count >> 4; var12 <= this.count + 128 - 1 >> 4; var12++) {
               int var13 = Math.max(this.count, var12 << 4);
               int var14 = Math.min(this.count + 128, var12 + 1 << 4);
               boolean var15 = var1.hasChunkAt(this.mutableBlockPos.set(var12 << 4, 0, var9 << 4));

               for (int var16 = var10; var16 < var11; var16++) {
                  int var17 = var16 & 127;
                  boolean var18 = var8 && var17 / 32 == this.count3;

                  for (int var19 = var13; var19 < var14; var19++) {
                     int var20 = var19 & 127;
                     int var21 = var17 * 128 + var20;
                     if (!this.enabled || var18 || this.counts[var21] != var19 || this.counts2[var21] != var16) {
                        int var22 = var15 ? Mth.clamp(var1.getHeight(Types.MOTION_BLOCKING, var19, var16) + TEXT_2, 0, TEXT_3) : TEXT_4;
                        this.nativeImage.setPixel(var20, var17, TEXT_5 | (var22 & 0xFF) << 16 | var22 >> 8 << 8);
                        this.counts[var21] = var19;
                        this.counts2[var21] = var16;
                     }
                  }
               }
            }
         }

         var3.writeToTexture(this.texture, this.nativeImage);
         this.enabled = true;
         if (var8) {
            this.count3 = this.count3 + 1 & 3;
            this.time = var6 + TEXT_6;
         }
      }

      MemoryStack var25 = MemoryStack.stackPush();

      try {
         var3.writeToBuffer(
            this.buffer.slice(),
            Std140Builder.onStack(var25, 16)
               .putVec4((float)(var2.x - Math.floor(var2.x / TEXT_7) * TEXT_8), (float)(var2.z - Math.floor(var2.z / TEXT_9) * TEXT_10), (float)var2.y, TEXT_11)
               .get()
         );
      } catch (Throwable var24) {
         if (var25 != null) {
            try {
               var25.close();
            } catch (Throwable var23) {
               var24.addSuppressed(var23);
            }
         }

         throw var24;
      }

      if (var25 != null) {
         var25.close();
      }
   }

   private void ensureTexture() {
      if (this.nativeImage == null) {
         Arrays.fill(this.counts, count4);
         Arrays.fill(this.counts2, count5);
         this.nativeImage = new NativeImage(Format.RGBA, 128, 128, false);
         this.texture = RenderSystem.getDevice().createTexture(() -> AMBIENCE_RAIN_HEIGHTMAP, 5, GpuFormat.RGBA8_UNORM, 128, 128, 1, 1);
         this.textureView = RenderSystem.getDevice().createTextureView(this.texture);
         this.buffer = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_RAIN_ROOF, 136, TEXT_12);
      }
   }

   public void bind(RenderPass var1) {
      var1.setUniform(RAINROOF, this.buffer);
      var1.bindTexture(ROOFSAMPLER, this.textureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
   }
}
