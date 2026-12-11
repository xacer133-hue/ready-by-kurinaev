package dev.dimasik.client.system;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class CatModelBuffer implements MinecraftAccess {
   private static final float TEXT_1 = 64.0F;
   private static final float TEXT_2 = 32.0F;
   private static final float value = (float) (Math.PI / 180.0);
   private static final Vector3f vector = new Vector3f(CatModelBuffer.TEXT_42, CatModelBuffer.TEXT_43, CatModelBuffer.TEXT_44).normalize();
   private static final Vector3f vector2 = new Vector3f(CatModelBuffer.TEXT_45, CatModelBuffer.TEXT_46, CatModelBuffer.TEXT_47).normalize();
   private final Deque<Matrix4f> deque = new ArrayDeque<>();
   private final Matrix4f matrix = new Matrix4f();
   private final Matrix4f matrix2 = new Matrix4f();
   private final Matrix4f matrix3 = new Matrix4f();
   private final Vector3f vector3 = new Vector3f();
   private BufferBuilder buffer;
   private CatModelBuffer.CatTextureLayer catTextureLayer = CatModelBuffer.CatTextureLayer.SKIN;
   private float value2 = 1.0F;
   private float value3 = 1.0F;
   private int count;
   private static final String SAMPLER0 = "Sampler0";
   private static final float value4 = (float) (Math.PI / 180.0);
   private static final float value5 = (float) (Math.PI / 180.0);
   private static final float value6 = (float) (Math.PI / 180.0);
   private static final float TEXT_3 = -1.0F;
   private static final float TEXT_4 = -1.0F;
   private static final float TEXT_5 = -1.0F;
   private static final float TEXT_6 = 64.0F;
   private static final float TEXT_7 = 64.0F;
   private static final float TEXT_8 = 32.0F;
   private static final float TEXT_9 = 32.0F;
   private static final float TEXT_10 = 64.0F;
   private static final float TEXT_11 = 64.0F;
   private static final float TEXT_12 = 32.0F;
   private static final float TEXT_13 = 32.0F;
   private static final float TEXT_14 = 64.0F;
   private static final float TEXT_15 = 64.0F;
   private static final float TEXT_16 = 32.0F;
   private static final float TEXT_17 = 32.0F;
   private static final float TEXT_18 = 64.0F;
   private static final float TEXT_19 = 64.0F;
   private static final float TEXT_20 = 32.0F;
   private static final float TEXT_21 = 32.0F;
   private static final float TEXT_22 = 64.0F;
   private static final float TEXT_23 = 64.0F;
   private static final float TEXT_24 = 32.0F;
   private static final float TEXT_25 = 32.0F;
   private static final float TEXT_26 = 64.0F;
   private static final float TEXT_27 = 64.0F;
   private static final float TEXT_28 = 32.0F;
   private static final float TEXT_29 = 32.0F;
   private static final float TEXT_30 = 255.0F;
   private static final float TEXT_31 = 255.0F;
   private static final float TEXT_32 = 255.0F;
   private static final float TEXT_33 = 255.0F;
   private static final double amount = Math.PI;
   private static final double TEXT_34 = 2.0;
   private static final double amount2 = Math.PI;
   private static final double TEXT_35 = 2.0;
   private static final float TEXT_36 = 0.5F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 0.55F;
   private static final float TEXT_39 = 0.35F;
   private static final float TEXT_40 = 0.1F;
   private static final float TEXT_41 = 0.1F;
   private static final String CATPET = "catPet";
   private static final String CATPETVERTICES = "catPetVertices";
   private static final float TEXT_42 = -0.42F;
   private static final float TEXT_43 = 0.8F;
   private static final float TEXT_44 = -0.43F;
   private static final float TEXT_45 = 0.68F;
   private static final float TEXT_46 = 0.2F;
   private static final float TEXT_47 = 0.7F;

   public void scale(float var1, float var2, float var3) {
      this.matrix2.scale(var1, var2, var3);
   }

   public void scale(float var1) {
      this.matrix2.scale(var1);
   }

   private void addBox(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21
   ) {
      float var22 = Math.min(1.0F, var21);
      float var23 = Math.min(1.0F, var21);
      float var24 = Math.min(1.0F, var21);
      float var25 = this.value2;
      this.addVertex(var1, var2, var3, var13, var14, var22, var23, var24, var25);
      this.addVertex(var4, var5, var6, var15, var16, var22, var23, var24, var25);
      this.addVertex(var7, var8, var9, var17, var18, var22, var23, var24, var25);
      this.addVertex(var10, var11, var12, var19, var20, var22, var23, var24, var25);
      this.count += 4;
   }

   public void rotateZ(float var1) {
      this.matrix2.rotateZ(var1 * value6);
   }

   public void flush(RenderPipeline var1, AbstractTexture var2) {
      if (this.buffer != null) {
         MeshData var3 = this.buffer.build();
         this.buffer = null;
         if (var3 != null) {
            if (this.count == 0) {
               var3.close();
            } else {
               GpuBuffer var4 = null;

               try {
                  DrawState var5 = var3.drawState();
                  int var6 = var5.indexCount();
                  AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
                  GpuBuffer var8 = var7.getBuffer(var6);
                  IndexType var9 = var7.type();
                  var4 = RenderSystem.getDevice().createBuffer(() -> CATPETVERTICES, 32, var3.vertexBuffer());
                  RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
                  CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
                  RenderPass var12 = var11.createRenderPass(
                     () -> CATPET, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var12);
                     var12.setPipeline(var1);
                     if (var2 != null) {
                        var12.bindTexture(SAMPLER0, var2.getTextureView(), var2.getSampler());
                     }

                     var12.setVertexBuffer(0, var4.slice());
                     var12.setIndexBuffer(var8, var9);
                     var12.drawIndexed(var6, 1, 0, 0, 0);
                  } catch (Throwable var20) {
                     if (var12 != null) {
                        try {
                           var12.close();
                        } catch (Throwable var19) {
                           var20.addSuppressed(var19);
                        }
                     }

                     throw var20;
                  }

                  if (var12 != null) {
                     var12.close();
                  }
               } finally {
                  if (var4 != null) {
                     var4.close();
                  }

                  var3.close();
               }
            }
         }
      }
   }

   public void rotateX(float var1) {
      this.matrix2.rotateX(var1 * value4);
   }

   public void popMatrix() {
      this.matrix2.set((Matrix4fc)this.deque.pop());
   }

   public void translate(float var1, float var2, float var3) {
      this.matrix2.translate(var1, var2, var3);
   }

   private void addVertex(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.buffer.addVertex(this.matrix3, var1, var2, var3).setUv(var4, var5).setColor(var6, var7, var8, var9);
   }

   public void setPipeline(RenderPipeline var1) {
      this.flush(var1, null);
   }

   public void begin(CatModelBuffer.CatTextureLayer var1, Matrix4f var2, float var3, float var4) {
      this.catTextureLayer = var1;
      this.value2 = var3;
      this.value3 = var4;
      this.count = 0;
      this.deque.clear();
      this.matrix.set(var2);
      this.matrix2.identity();
      this.buffer = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   public void rotateY(float var1) {
      this.matrix2.rotateY(var1 * value5);
   }

   private float computeLighting(float var1, float var2, float var3) {
      this.vector3.set(var1, var2, var3);
      this.matrix2.transformDirection(this.vector3).normalize();
      float var4 = Math.max(0.0F, this.vector3.dot(vector));
      float var5 = Math.max(0.0F, this.vector3.dot(vector2));
      float var6 = TEXT_36 + TEXT_37 * this.vector3.y;
      return (TEXT_38 + var4 * TEXT_39 + var5 * TEXT_40 + var6 * TEXT_41) * this.value3;
   }

   public void pushMatrix() {
      this.deque.push(new Matrix4f(this.matrix2));
   }

   public void render(float var1, float var2, float var3, int var4, int var5) {
      if (this.catTextureLayer == CatModelBuffer.CatTextureLayer.SHADOW) {
         this.matrix3.set(this.matrix).mul(this.matrix2);
         float var6 = ColorHelper.getRed(var4) / TEXT_30;
         float var7 = ColorHelper.getGreen(var4) / TEXT_31;
         float var8 = ColorHelper.getBlue(var4) / TEXT_32;
         float var9 = ColorHelper.getAlpha(var4) / TEXT_33 * this.value2;

         for (int var10 = 0; var10 < var5; var10++) {
            double var11 = (double)var10 / var5 * amount * TEXT_34;
            double var13 = (double)(var10 + 1) / var5 * amount2 * TEXT_35;
            float var15 = (float)Math.cos(var11) * var1;
            float var16 = (float)Math.sin(var11) * var2;
            float var17 = (float)Math.cos(var13) * var1;
            float var18 = (float)Math.sin(var13) * var2;
            this.addVertex(0.0F, var3, 0.0F, 0.0F, 0.0F, var6, var7, var8, var9);
            this.addVertex(var15, var3, var16, 1.0F, 0.0F, var6, var7, var8, var9);
            this.addVertex(var17, var3, var18, 1.0F, 0.0F, var6, var7, var8, var9);
            this.addVertex(0.0F, var3, 0.0F, 0.0F, 0.0F, var6, var7, var8, var9);
            this.count += 4;
         }
      }
   }

   public void renderCube(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      if (this.catTextureLayer == CatModelBuffer.CatTextureLayer.SKIN) {
         this.matrix3.set(this.matrix).mul(this.matrix2);
         float var9 = var1 + var4;
         float var10 = var2 + var5;
         float var11 = var3 + var6;
         float var12 = this.computeLighting(0.0F, 0.0F, TEXT_3);
         float var13 = this.computeLighting(0.0F, 0.0F, 1.0F);
         float var14 = this.computeLighting(TEXT_4, 0.0F, 0.0F);
         float var15 = this.computeLighting(1.0F, 0.0F, 0.0F);
         float var16 = this.computeLighting(0.0F, 1.0F, 0.0F);
         float var17 = this.computeLighting(0.0F, TEXT_5, 0.0F);
         float var18 = (var7 + var6) / TEXT_6;
         float var19 = (var7 + var6 + var4) / TEXT_7;
         float var20 = (var8 + var6) / TEXT_8;
         float var21 = (var8 + var6 + var5) / TEXT_9;
         float var22 = (var7 + var6 + var4 + var6) / TEXT_10;
         float var23 = (var7 + var6 + var4 + var6 + var4) / TEXT_11;
         float var24 = (var8 + var6) / TEXT_12;
         float var25 = (var8 + var6 + var5) / TEXT_13;
         float var26 = var7 / TEXT_14;
         float var27 = (var7 + var6) / TEXT_15;
         float var28 = (var8 + var6) / TEXT_16;
         float var29 = (var8 + var6 + var5) / TEXT_17;
         float var30 = (var7 + var6 + var4) / TEXT_18;
         float var31 = (var7 + var6 + var4 + var6) / TEXT_19;
         float var32 = (var8 + var6) / TEXT_20;
         float var33 = (var8 + var6 + var5) / TEXT_21;
         float var34 = (var7 + var6) / TEXT_22;
         float var35 = (var7 + var6 + var4) / TEXT_23;
         float var36 = var8 / TEXT_24;
         float var37 = (var8 + var6) / TEXT_25;
         float var38 = (var7 + var6 + var4) / TEXT_26;
         float var39 = (var7 + var6 + var4 + var4) / TEXT_27;
         float var40 = var8 / TEXT_28;
         float var41 = (var8 + var6) / TEXT_29;
         this.addBox(var1, var2, var3, var9, var2, var3, var9, var10, var3, var1, var10, var3, var19, var21, var18, var21, var18, var20, var19, var20, var12);
         this.addBox(
            var9, var2, var11, var1, var2, var11, var1, var10, var11, var9, var10, var11, var22, var25, var23, var25, var23, var24, var22, var24, var13
         );
         this.addBox(var1, var2, var11, var1, var2, var3, var1, var10, var3, var1, var10, var11, var26, var29, var27, var29, var27, var28, var26, var28, var14);
         this.addBox(var9, var2, var3, var9, var2, var11, var9, var10, var11, var9, var10, var3, var30, var33, var31, var33, var31, var32, var30, var32, var15);
         this.addBox(
            var1, var10, var11, var9, var10, var11, var9, var10, var3, var1, var10, var3, var34, var37, var35, var37, var35, var36, var34, var36, var16
         );
         this.addBox(var1, var2, var3, var9, var2, var3, var9, var2, var11, var1, var2, var11, var38, var40, var39, var40, var39, var41, var38, var41, var17);
      }
   }

   public enum CatTextureLayer {
      SKIN,
      SHADOW;
   }
}
