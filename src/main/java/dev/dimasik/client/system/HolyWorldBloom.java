package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class HolyWorldBloom {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(HolyWorldBloom.DIMASIK, HolyWorldBloom.IMAGES_FIREFLIES_BLOOM);
   private static final float[][] values = new float[][]{
      {HolyWorldBloom.TEXT_30, HolyWorldBloom.TEXT_31, HolyWorldBloom.TEXT_32, 0.0F, 1.0F, 0.0F},
      {HolyWorldBloom.TEXT_33, HolyWorldBloom.TEXT_34, HolyWorldBloom.TEXT_35, 0.0F, 1.0F, 0.0F},
      {HolyWorldBloom.TEXT_36, HolyWorldBloom.TEXT_37, HolyWorldBloom.TEXT_38, 0.0F, 1.0F, 0.0F},
      {HolyWorldBloom.TEXT_39, HolyWorldBloom.TEXT_40, HolyWorldBloom.TEXT_41, 0.0F, 1.0F, 0.0F},
      {HolyWorldBloom.TEXT_42, HolyWorldBloom.TEXT_43, HolyWorldBloom.TEXT_44, 1.0F, 0.0F, 0.0F},
      {HolyWorldBloom.TEXT_45, HolyWorldBloom.TEXT_46, HolyWorldBloom.TEXT_47, 1.0F, 0.0F, 0.0F},
      {HolyWorldBloom.TEXT_48, HolyWorldBloom.TEXT_49, HolyWorldBloom.TEXT_50, 1.0F, 0.0F, 0.0F},
      {HolyWorldBloom.TEXT_51, HolyWorldBloom.TEXT_52, HolyWorldBloom.TEXT_53, 1.0F, 0.0F, 0.0F},
      {HolyWorldBloom.TEXT_54, HolyWorldBloom.TEXT_55, HolyWorldBloom.TEXT_56, 0.0F, 0.0F, 1.0F},
      {HolyWorldBloom.TEXT_57, HolyWorldBloom.TEXT_58, HolyWorldBloom.TEXT_59, 0.0F, 0.0F, 1.0F},
      {HolyWorldBloom.TEXT_60, HolyWorldBloom.TEXT_61, HolyWorldBloom.TEXT_62, 0.0F, 0.0F, 1.0F},
      {HolyWorldBloom.TEXT_63, HolyWorldBloom.TEXT_64, HolyWorldBloom.TEXT_65, 0.0F, 0.0F, 1.0F}
   };
   private static final long TEXT_1 = 520L;
   private final List<HolyWorldBloom.BloomEffect> bloomEffectList = new ArrayList<>();
   private TextureTarget textureTarget;
   private final RenderPipeline pipeline;
   private static final String DIMASIK_HW_STAN = "dimasik/hw_stan_bloom";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final float TEXT_2 = 520.0F;
   private static final float TEXT_3 = 0.025F;
   private static final float TEXT_4 = 0.92F;
   private static final float TEXT_5 = 30.0F;
   private static final float TEXT_6 = 30.0F;
   private static final float TEXT_7 = 30.0F;
   private static final float TEXT_8 = 0.045F;
   private static final float TEXT_9 = 0.001F;
   private static final float TEXT_10 = 0.001F;
   private static final float TEXT_11 = 255.0F;
   private static final float TEXT_12 = 255.0F;
   private static final float TEXT_13 = 255.0F;
   private static final float TEXT_14 = 255.0F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 0.5F;
   private static final float TEXT_22 = 0.5F;
   private static final float TEXT_23 = 6.0F;
   private static final float TEXT_24 = 15.0F;
   private static final float TEXT_25 = 10.0F;
   private static final float TEXT_26 = 5.5F;
   private static final float TEXT_27 = 0.72F;
   private static final float TEXT_28 = 1.05F;
   private static final String SAMPLER02 = "Sampler0";
   private static final String HOLY_WORLD_STUN = "holy-world-stun-glow";
   private static final String HWSTANFX = "hwStanFx";
   private static final String HWSTANFX2 = "hwStanFx";
   private static final double TEXT_29 = 0.01;
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_FIREFLIES_BLOOM = "images/fireflies/bloom.png";
   private static final float TEXT_30 = 15.0F;
   private static final float TEXT_31 = -15.0F;
   private static final float TEXT_32 = 15.0F;
   private static final float TEXT_33 = -15.0F;
   private static final float TEXT_34 = -15.0F;
   private static final float TEXT_35 = 15.0F;
   private static final float TEXT_36 = 15.0F;
   private static final float TEXT_37 = -15.0F;
   private static final float TEXT_38 = -15.0F;
   private static final float TEXT_39 = -15.0F;
   private static final float TEXT_40 = -15.0F;
   private static final float TEXT_41 = -15.0F;
   private static final float TEXT_42 = -15.0F;
   private static final float TEXT_43 = 15.0F;
   private static final float TEXT_44 = 15.0F;
   private static final float TEXT_45 = -15.0F;
   private static final float TEXT_46 = -15.0F;
   private static final float TEXT_47 = 15.0F;
   private static final float TEXT_48 = -15.0F;
   private static final float TEXT_49 = 15.0F;
   private static final float TEXT_50 = -15.0F;
   private static final float TEXT_51 = -15.0F;
   private static final float TEXT_52 = -15.0F;
   private static final float TEXT_53 = -15.0F;
   private static final float TEXT_54 = 15.0F;
   private static final float TEXT_55 = 15.0F;
   private static final float TEXT_56 = -15.0F;
   private static final float TEXT_57 = -15.0F;
   private static final float TEXT_58 = 15.0F;
   private static final float TEXT_59 = -15.0F;
   private static final float TEXT_60 = 15.0F;
   private static final float TEXT_61 = -15.0F;
   private static final float TEXT_62 = -15.0F;
   private static final float TEXT_63 = -15.0F;
   private static final float TEXT_64 = -15.0F;
   private static final float TEXT_65 = -15.0F;

   private void renderBloomPass(CommandEncoder var1, RenderTarget var2, GpuBuffer var3, GpuBuffer var4, IndexType var5, int var6, AbstractTexture var7) {
      RenderPass var8 = var1.createRenderPass(() -> HWSTANFX, var2.getColorTextureView(), Optional.empty(), var2.getDepthTextureView(), OptionalDouble.empty());

      try {
         RenderSystem.bindDefaultUniforms(var8);
         var8.setPipeline(this.pipeline);
         var8.bindTexture(SAMPLER02, var7.getTextureView(), var7.getSampler());
         var8.setVertexBuffer(0, var3.slice());
         var8.setIndexBuffer(var4, var5);
         var8.drawIndexed(var6, 1, 0, 0, 0);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private int renderBox(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16, int var17
   ) {
      float var18 = (float)(Math.min(var4, var10) - var3.x);
      float var19 = (float)(Math.min(var6, var12) - var3.y);
      float var20 = (float)(Math.min(var8, var14) - var3.z);
      float var21 = (float)(Math.max(var4, var10) - var3.x);
      float var22 = (float)(Math.max(var6, var12) - var3.y);
      float var23 = (float)(Math.max(var8, var14) - var3.z);
      if (var21 - var18 >= TEXT_9) {
         var19 -= var16;
         var22 += var16;
         var20 -= var16;
         var23 += var16;
      } else if (var22 - var19 >= TEXT_10) {
         var18 -= var16;
         var21 += var16;
         var20 -= var16;
         var23 += var16;
      } else {
         var18 -= var16;
         var21 += var16;
         var19 -= var16;
         var22 += var16;
      }

      return this.drawBloom(var1, var2, var18, var19, var20, var21, var22, var23, var17);
   }

   private void resizeTarget(int var1, int var2) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(HOLY_WORLD_STUN, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }

   private static float easeInOutQuint(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * TEXT_23 - TEXT_24) + TEXT_25);
   }

   private int addQuadVertices(
      BufferBuilder var1,
      Matrix4f var2,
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
      float var18
   ) {
      var1.addVertex(var2, var3, var4, var5).setUv(TEXT_15, TEXT_16).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var6, var7, var8).setUv(TEXT_17, TEXT_18).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var9, var10, var11).setUv(TEXT_19, TEXT_20).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var12, var13, var14).setUv(TEXT_21, TEXT_22).setColor(var15, var16, var17, var18);
      return 4;
   }

   public void addBloom(Vec3 var1) {
      this.bloomEffectList.removeIf(var1x -> var1x.center.distanceToSqr(var1) < TEXT_29);
      this.bloomEffectList.add(new HolyWorldBloom.BloomEffect(var1, System.currentTimeMillis()));
   }

   private void uploadMesh(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> HWSTANFX2, 32, var3.vertexBuffer());
               RenderTarget var10 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               this.resizeTarget(var10.width, var10.height);
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               var11.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
               this.textureTarget.copyDepthFrom(var10);
               AbstractTexture var12 = Minecraft.getInstance().getTextureManager().getTexture(identifier);
               this.renderBloomPass(var11, this.textureTarget, var4, var8, var9, var6, var12);
               EspGlowBlurPipeline.blur(
                  this.textureTarget, var10, ThemeManager.getThemeColor2(ThemeColor.MAIN), TEXT_26, TEXT_27, TEXT_28, true, 0.0F, 0, 0.0F
               );
               this.renderBloomPass(RenderSystem.getDevice().createCommandEncoder(), var10, var4, var8, var9, var6, var12);
            } finally {
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   public HolyWorldBloom() {
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HW_STAN)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
   }

   public void clear() {
      this.bloomEffectList.clear();
   }

   public void renderBloom(WorldRenderEvent var1, List<Vec3> var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && var3.level != null) {
         if (!var2.isEmpty() || !this.bloomEffectList.isEmpty()) {
            Vec3 var4 = var1.getPosition();
            Matrix4f var5 = var1.getPoseStack().last().pose();
            int var6 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
            BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var8 = 0;

            for (Vec3 var10 : var2) {
               var8 += this.drawBloomLine(var7, var5, var4, var10, var6, 1.0F, 1.0F);
            }

            long var15 = System.currentTimeMillis();
            Iterator var11 = this.bloomEffectList.iterator();

            while (var11.hasNext()) {
               HolyWorldBloom.BloomEffect var12 = (HolyWorldBloom.BloomEffect)var11.next();
               float var13 = Mth.clamp((float)(var15 - var12.startedAt) / TEXT_2, 0.0F, 1.0F);
               if (var13 >= 1.0F) {
                  var11.remove();
               } else {
                  float var14 = easeInOutQuint(var13);
                  var8 += this.drawBloomLine(var7, var5, var4, var12.center, var6, 1.0F - var14, 1.0F - var14 * TEXT_3);
               }
            }

            this.uploadMesh(var7, var8);
         }
      } else {
         this.clear();
      }
   }

   private int drawBloomLine(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, int var5, float var6, float var7) {
      int var8 = 0;
      int var9 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);

      for (int var10 = 0; var10 < values.length; var10++) {
         float[] var11 = values[var10];
         int var12 = ColorHelper.lerpColor(var5, var9, (float)var10 / (values.length - 1));
         int var13 = ColorHelper.withAlpha(var12, TEXT_4 * var6);
         double var14 = var4.x + var11[0] * var7;
         double var16 = var4.y + var11[1] * var7;
         double var18 = var4.z + var11[2] * var7;
         double var20 = var14 + TEXT_5 * var11[3] * var7;
         double var22 = var16 + TEXT_6 * var11[4] * var7;
         double var24 = var18 + TEXT_7 * var11[5] * var7;
         var8 += this.renderBox(var1, var2, var3, var14, var16, var18, var20, var22, var24, TEXT_8, var13);
      }

      return var8;
   }

   private int drawBloom(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = ColorHelper.getRed(var9) / TEXT_11;
      float var11 = ColorHelper.getGreen(var9) / TEXT_12;
      float var12 = ColorHelper.getBlue(var9) / TEXT_13;
      float var13 = ColorHelper.getAlpha(var9) / TEXT_14;
      int var14 = 0;
      var14 += this.addQuadVertices(var1, var2, var3, var4, var5, var3, var7, var5, var3, var7, var8, var3, var4, var8, var10, var11, var12, var13);
      var14 += this.addQuadVertices(var1, var2, var6, var4, var8, var6, var7, var8, var6, var7, var5, var6, var4, var5, var10, var11, var12, var13);
      var14 += this.addQuadVertices(var1, var2, var3, var4, var8, var6, var4, var8, var6, var4, var5, var3, var4, var5, var10, var11, var12, var13);
      var14 += this.addQuadVertices(var1, var2, var3, var7, var5, var6, var7, var5, var6, var7, var8, var3, var7, var8, var10, var11, var12, var13);
      var14 += this.addQuadVertices(var1, var2, var6, var4, var5, var6, var7, var5, var3, var7, var5, var3, var4, var5, var10, var11, var12, var13);
      return var14 + this.addQuadVertices(var1, var2, var3, var4, var8, var3, var7, var8, var6, var7, var8, var6, var4, var8, var10, var11, var12, var13);
   }

   private record BloomEffect(Vec3 center, long startedAt) {
   }
}
