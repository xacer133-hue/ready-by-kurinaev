package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GravityGridRenderer implements MinecraftAccess {
   public static final GravityGridRenderer renderer = new GravityGridRenderer();
   private static final int TEXT_1 = 48;
   private final RenderPipeline pipeline;
   private static final String DIMASIK_GRAVITY_GRID = "dimasik/gravity_grid";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String GRAVITY_GRID = "gravity_grid";
   private static final String GRAVITYGRID = "GravityGrid";
   private static final float TEXT_2 = 0.01F;
   private static final String GRAVITYGRID2 = "GravityGrid";
   private static final String GRAVITYGRID3 = "gravityGrid";
   private static final String GRAVITYGRIDUNIFORMS = "gravityGridUniforms";

   public void render(float var1, float var2, float var3) {
      if (!(var3 <= TEXT_2) && !(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null && var4.getColorTextureView() != null) {
            Vector4f var5 = ColorHelper.toVector4f(ThemeManager.getThemeColor2(ThemeColor.MAIN));
            Vector4f var6 = ColorHelper.toVector4f(ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO));
            CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
            MemoryStack var8 = MemoryStack.stackPush();

            try {
               Std140Builder var9 = Std140Builder.onStack(var8, 48)
                  .putVec4(var1, var2, Math.clamp(var3, 0.0F, 1.0F), 0.0F)
                  .putVec4(var5.x, var5.y, var5.z, 1.0F)
                  .putVec4(var6.x, var6.y, var6.z, 1.0F);
               ByteBuffer var10 = var9.get();
               GpuBuffer var11 = RenderSystem.getDevice().createBuffer(() -> GRAVITYGRIDUNIFORMS, 128, var10);

               try {
                  RenderPass var12 = var7.createRenderPass(() -> GRAVITYGRID3, var4.getColorTextureView(), Optional.empty());

                  try {
                     RenderSystem.bindDefaultUniforms(var12);
                     var12.setPipeline(this.pipeline);
                     var12.setUniform(GRAVITYGRID2, var11);
                     var12.draw(3, 1, 0, 0);
                  } catch (Throwable var18) {
                     if (var12 != null) {
                        try {
                           var12.close();
                        } catch (Throwable var17) {
                           var18.addSuppressed(var17);
                        }
                     }

                     throw var18;
                  }

                  if (var12 != null) {
                     var12.close();
                  }
               } catch (Throwable var19) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var16) {
                        var19.addSuppressed(var16);
                     }
                  }

                  throw var19;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (Throwable var20) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var15) {
                     var20.addSuppressed(var15);
                  }
               }

               throw var20;
            }

            if (var8 != null) {
               var8.close();
            }
         }
      }
   }

   private GravityGridRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_GRAVITY_GRID)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(GRAVITY_GRID))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withWriteFlags(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(GRAVITYGRID, UniformType.UNIFORM_BUFFER)
         .build2();
   }
}
