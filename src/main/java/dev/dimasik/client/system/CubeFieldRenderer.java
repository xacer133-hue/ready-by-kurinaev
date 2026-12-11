package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public final class CubeFieldRenderer implements MinecraftAccess {
   public static final Identifier identifier = Identifier.fromNamespaceAndPath(CubeFieldRenderer.DIMASIK, CubeFieldRenderer.TEXTURES_NIGHTIX_PARTICLES);
   public static final Identifier identifier2 = Identifier.fromNamespaceAndPath(CubeFieldRenderer.DIMASIK2, CubeFieldRenderer.TEXTURES_NIGHTIX_PARTICLES2);
   private static final RenderPipeline[] pipelines = new RenderPipeline[]{createPipeline(false, false, false), createPipeline(false, false, true)};
   private static final RenderPipeline[] pipelines2 = new RenderPipeline[]{createPipeline(true, false, false), createPipeline(true, false, true)};
   private static final RenderPipeline[] pipelines3 = new RenderPipeline[]{createPipeline(false, true, false), createPipeline(false, true, true)};
   private static final String NIGHTIX_CUBE_GLOW = "nightix_cube_glow";
   private static final String NIGHTIX_CUBE = "nightix_cube";
   private static final String NIGHTIX_CUBE_GLOW2 = "nightix_cube_glow";
   private static final String NIGHTIX_CUBE2 = "nightix_cube";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final String NIGHTIX_CUBES = "Nightix cubes";
   private static final String NIGHTIX_CUBE_VERTICES = "Nightix cube vertices";
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_NIGHTIX_PARTICLES = "textures/nightix/particles_1.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String TEXTURES_NIGHTIX_PARTICLES2 = "textures/nightix/particles_2.png";

   private CubeFieldRenderer() {
   }

   public static void drawCube(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      for (int var4 = -1; var4 <= 1; var4 += 2) {
         addLine(var0, var1, -var2, var4 * var2, -var2, var2, var4 * var2, -var2, var3);
         addLine(var0, var1, var2, var4 * var2, -var2, var2, var4 * var2, var2, var3);
         addLine(var0, var1, var2, var4 * var2, var2, -var2, var4 * var2, var2, var3);
         addLine(var0, var1, -var2, var4 * var2, var2, -var2, var4 * var2, -var2, var3);
      }

      for (int var6 = -1; var6 <= 1; var6 += 2) {
         for (int var5 = -1; var5 <= 1; var5 += 2) {
            addLine(var0, var1, var6 * var2, -var2, var5 * var2, var6 * var2, var2, var5 * var2, var3);
         }
      }
   }

   private static void addLine(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      var0.addVertex(var1, var2, var3, var4).setColor(var8);
      var0.addVertex(var1, var5, var6, var7).setColor(var8);
   }

   public static BufferBuilder getBuffer(boolean var0, boolean var1) {
      return BufferBuilderPool.getPooledBufferBuilder()
         .createBuffer(
            var0 ? PrimitiveTopology.DEBUG_LINES : PrimitiveTopology.QUADS, var1 ? DefaultVertexFormat.POSITION_TEX_COLOR : DefaultVertexFormat.POSITION_COLOR
         );
   }

   private static void addQuad(
      BufferBuilder var0,
      Matrix4f var1,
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
      int var14
   ) {
      var0.addVertex(var1, var2, var3, var4).setColor(var14);
      var0.addVertex(var1, var5, var6, var7).setColor(var14);
      var0.addVertex(var1, var8, var9, var10).setColor(var14);
      var0.addVertex(var1, var11, var12, var13).setColor(var14);
   }

   public static void addQuad(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      var0.addVertex(var1, -var2, -var2, 0.0F).setColor(var3).setUv(0.0F, 1.0F);
      var0.addVertex(var1, var2, -var2, 0.0F).setColor(var3).setUv(1.0F, 1.0F);
      var0.addVertex(var1, var2, var2, 0.0F).setColor(var3).setUv(1.0F, 0.0F);
      var0.addVertex(var1, -var2, var2, 0.0F).setColor(var3).setUv(0.0F, 0.0F);
   }

   private static RenderPipeline createPipeline(boolean var0, boolean var1, boolean var2) {
      PipelineBuilder var3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation("" + var0 + var1 + var2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(var1 ? NIGHTIX_CUBE_GLOW : NIGHTIX_CUBE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(var1 ? NIGHTIX_CUBE_GLOW2 : NIGHTIX_CUBE2))
         .withVertexFormat(
            var1 ? DefaultVertexFormat.POSITION_TEX_COLOR : DefaultVertexFormat.POSITION_COLOR, var0 ? PrimitiveTopology.DEBUG_LINES : PrimitiveTopology.QUADS
         )
         .setCompareOp(var2 ? CompareOp.GREATER_THAN_OR_EQUAL : CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING);
      if (var1) {
         var3.withSampler(SAMPLER0);
      }

      return var3.build2();
   }

   public static void drawCubeFaces(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      addQuad(var0, var1, -var2, var2, -var2, var2, var2, -var2, var2, var2, var2, -var2, var2, var2, var3);
      addQuad(var0, var1, -var2, -var2, var2, var2, -var2, var2, var2, -var2, -var2, -var2, -var2, -var2, var3);
      addQuad(var0, var1, var2, -var2, -var2, var2, -var2, var2, var2, var2, var2, var2, var2, -var2, var3);
      addQuad(var0, var1, -var2, -var2, var2, -var2, -var2, -var2, -var2, var2, -var2, -var2, var2, var2, var3);
      addQuad(var0, var1, -var2, -var2, var2, var2, -var2, var2, var2, var2, var2, -var2, var2, var2, var3);
      addQuad(var0, var1, var2, -var2, -var2, -var2, -var2, -var2, -var2, var2, -var2, var2, var2, -var2, var3);
   }

   public static void drawMesh(BufferBuilder var0, boolean var1, Identifier var2, boolean var3) {
      MeshData var4 = var0.build();
      if (var4 != null) {
         MeshData var5 = var4;

         try {
            GpuBuffer var6 = RenderSystem.getDevice().createBuffer(() -> NIGHTIX_CUBE_VERTICES, 32, var4.vertexBuffer());

            try {
               DrawState var7 = var4.drawState();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7.indexCount());
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               RenderPass var11 = RenderSystem.getDevice()
                  .createCommandEncoder()
                  .createRenderPass(() -> NIGHTIX_CUBES, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var11);
                  var11.setPipeline((var2 != null ? pipelines3 : (var1 ? pipelines2 : pipelines))[var3 ? 1 : 0]);
                  if (var2 != null) {
                     AbstractTexture var12 = mc.getTextureManager().getTexture(var2);
                     var11.bindTexture(SAMPLER02, var12.getTextureView(), var12.getSampler());
                  }

                  var11.setVertexBuffer(0, var6.slice());
                  var11.setIndexBuffer(var9, var8.type());
                  var11.drawIndexed(var7.indexCount(), 1, 0, 0, 0);
               } catch (Throwable var17) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (Throwable var18) {
               if (var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var15) {
                     var18.addSuppressed(var15);
                  }
               }

               throw var18;
            }

            if (var6 != null) {
               var6.close();
            }
         } catch (Throwable var19) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var14) {
                  var19.addSuppressed(var14);
               }
            }

            throw var19;
         }

         if (var5 != null) {
            var5.close();
         }
      }
   }
}
