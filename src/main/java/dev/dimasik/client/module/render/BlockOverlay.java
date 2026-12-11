package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class BlockOverlay extends Module {
   private static final double TEXT_110 = 0.01;
   private static final double TEXT_210 = 0.002;
   private static final double TEXT_310 = 36.0;
   private final MultiChoiceSetting mode;
   private final CheckboxSetting outlineTemy;
   private final SliderSetting opacity;
   private final SliderSetting speedPlazmy;
   private final SliderSetting masshtabPlazmy;
   private final SliderSetting widthOutlayna;
   private final SliderSetting opacityOutlayna;
   private final SliderSetting strengthSvecheniya;
   private final CheckboxSetting smoothness;
   private final SliderSetting speedPlavnosti;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private AABB bounds;
   private long time;
   private TextureTarget textureTarget;
   private final EventListener<WorldRenderEvent> eventListener;
   private static final String BLOCKOVERLAY = "BlockOverlay";
   private static final String PODSVECHIVAET_BLOCK_UNDER = "Подсвечивает блок под прицелом";
   private static final String MODE = "Режим";
   private static final String PLAZMA = "Плазма";
   private static final String SHEYDER = "Шейдер";
   private static final String ZALIVKA = "Заливка";
   private static final String OUTLINE_TEMY = "Обводка темы";
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_410 = 0.72F;
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 0.05F;
   private static final String SPEED_PLAZMY = "Скорость плазмы";
   private static final float TEXT_7 = 1.15F;
   private static final float TEXT_8 = 0.1F;
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 0.1F;
   private static final String MASSHTAB_PLAZMY = "Масштаб плазмы";
   private static final float TEXT_11 = 2.4F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 5.0F;
   private static final float TEXT_14 = 0.1F;
   private static final String WIDTH_OUTLAYNA = "Ширина оутлайна";
   private static final float TEXT_15 = 2.75F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 8.0F;
   private static final float TEXT_18 = 0.25F;
   private static final String OPACITY_OUTLAYNA = "Прозрачность оутлайна";
   private static final float TEXT_19 = 70.0F;
   private static final float TEXT_20 = 5.0F;
   private static final float TEXT_21 = 100.0F;
   private static final String STRENGTH_SVECHENIYA = "Сила свечения";
   private static final float TEXT_22 = 1.05F;
   private static final float TEXT_23 = 0.2F;
   private static final float TEXT_24 = 2.5F;
   private static final float TEXT_25 = 0.05F;
   private static final String SMOOTHNESS = "Плавность";
   private static final String SPEED_PLAVNOSTI = "Скорость плавности";
   private static final float TEXT_26 = 10.0F;
   private static final float TEXT_27 = 25.0F;
   private static final float TEXT_28 = 0.5F;
   private static final String DIMASIK_BLOCK_OVERLAY = "dimasik/block_overlay_fill";
   private static final String BLOCK_OVERLAY_MASK = "block_overlay_mask";
   private static final String BLOCK_OVERLAY_MASK2 = "block_overlay_mask";
   private static final String DIMASIK_BLOCK_OVERLAY2 = "dimasik/block_overlay_mask";
   private static final String BLOCK_OVERLAY_MASK3 = "block_overlay_mask";
   private static final String BLOCK_OVERLAY_MASK4 = "block_overlay_mask";
   private static final String DIMASIK_BLOCK_OVERLAY3 = "dimasik/block_overlay_plasma";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String BLOCK_OVERLAY_PLASMA = "block_overlay_plasma";
   private static final String BLOCKOVERLAYPLASMA = "BlockOverlayPlasma";
   private static final String MASKSAMPLER = "MaskSampler";
   private static final String DIMASIK_BLOCK_OVERLAY4 = "dimasik/block_overlay_crystal";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String BLOCK_OVERLAY_CRYSTAL = "block_overlay_crystal";
   private static final String BLOCKOVERLAYCRYSTAL = "BlockOverlayCrystal";
   private static final String MASKSAMPLER2 = "MaskSampler";
   private static final long TEXT_29 = -1L;
   private static final double TEXT_30 = 0.5;
   private static final double TEXT_31 = 0.5;
   private static final double TEXT_32 = 0.5;
   private static final double TEXT_33 = 36.0;
   private static final String PLAZMA2 = "Плазма";
   private static final String SHEYDER2 = "Шейдер";
   private static final float TEXT_34 = 255.0F;
   private static final float TEXT_35 = 255.0F;
   private static final float TEXT_36 = 255.0F;
   private static final float TEXT_37 = 255.0F;
   private static final float TEXT_38 = 255.0F;
   private static final float TEXT_39 = 255.0F;
   private static final long TEXT_40 = 100000L;
   private static final float TEXT_41 = 1000.0F;
   private static final float TEXT_42 = 100.0F;
   private static final String MASKSAMPLER3 = "MaskSampler";
   private static final String BLOCKOVERLAYPLASMA2 = "BlockOverlayPlasma";
   private static final float TEXT_43 = 255.0F;
   private static final float TEXT_44 = 255.0F;
   private static final float TEXT_45 = 255.0F;
   private static final long TEXT_46 = 100000L;
   private static final float TEXT_47 = 1000.0F;
   private static final float TEXT_48 = 100.0F;
   private static final String MASKSAMPLER4 = "MaskSampler";
   private static final String BLOCKOVERLAYCRYSTAL2 = "BlockOverlayCrystal";
   private static final double TEXT_49 = 0.01;
   private static final float TEXT_50 = 255.0F;
   private static final float TEXT_51 = 255.0F;
   private static final double TEXT_52 = 0.01;
   private static final float TEXT_53 = 100.0F;
   private static final double TEXT_54 = 0.002;
   private static final String BLOCK_OVERLAY_MASK5 = "block-overlay-mask";
   private static final double TEXT_55 = 0.001;
   private static final double TEXT_56 = 0.001;
   private static final double TEXT_57 = 0.001;
   private static final double TEXT_58 = 0.001;
   private static final double TEXT_59 = 0.001;
   private static final double TEXT_60 = 0.001;
   private static final double amount = 1.0E-7;
   private static final double amount2 = 1.0E-7;
   private static final double amount3 = 1.0E-7;
   private static final double amount4 = 1.0E9;
   private static final long TEXT_61 = -1L;
   private static final String BLOCKOVERLAYMASK = "blockOverlayMask";
   private static final String BLOCKOVERLAY2 = "blockOverlay";
   private static final String BLOCKOVERLAYVERTICES = "blockOverlayVertices";
   private static final String BLOCKOVERLAYCRYSTAL3 = "blockOverlayCrystal";
   private static final String BLOCKOVERLAYCRYSTAL4 = "blockOverlayCrystal";
   private static final String BLOCKOVERLAYPLASMA3 = "blockOverlayPlasma";
   private static final String BLOCKOVERLAYPLASMA4 = "blockOverlayPlasma";
   private static final String PLAZMA3 = "Плазма";
   private static final String SHEYDER3 = "Шейдер";
   private static final String PLAZMA4 = "Плазма";
   private static final String PLAZMA5 = "Плазма";

   private void renderOutline(PoseStack var1, AABB var2, Vec3 var3, int var4) {
      if (this.render(var1, var2, var3)) {
         Color var5 = new Color(var4, true);
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer var7 = null;

         try {
            MemoryStack var8 = MemoryStack.stackPush();

            try {
               ByteBuffer var9 = Std140Builder.onStack(var8, 64)
                  .putVec4(var5.getRed() / TEXT_43, var5.getGreen() / TEXT_44, var5.getBlue() / TEXT_45, this.opacity.getValue())
                  .putVec4((float)(System.currentTimeMillis() % TEXT_46) / TEXT_47, this.outlineTemy.getValue() ? 1.0F : 0.0F, 0.0F, 0.0F)
                  .putVec4(this.widthOutlayna.getValue(), this.opacityOutlayna.getValue() / TEXT_48, this.strengthSvecheniya.getValue(), 0.0F)
                  .putVec2(this.textureTarget.width, this.textureTarget.height)
                  .get();
               var7 = RenderSystem.getDevice().createBuffer(() -> BLOCKOVERLAYCRYSTAL4, 128, var9);
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               RenderPass var11 = var6.createRenderPass(() -> BLOCKOVERLAYCRYSTAL3, var10.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var11);
                  var11.bindTexture(MASKSAMPLER4, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var11.setUniform(BLOCKOVERLAYCRYSTAL2, var7);
                  var11.setPipeline(this.pipeline4);
                  var11.draw(3, 1, 0, 0);
               } catch (Throwable var22) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (Throwable var23) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var20) {
                     var23.addSuppressed(var20);
                  }
               }

               throw var23;
            }

            if (var8 != null) {
               var8.close();
            }
         } finally {
            if (var7 != null) {
               var7.close();
            }
         }
      }
   }

   private void renderFace(PoseStack var1, AABB var2, Vec3 var3, int var4) {
      if (this.render(var1, var2, var3)) {
         Color var5 = new Color(var4, true);
         Color var6 = new Color(Math.min(255, var5.getRed() + 70), Math.min(255, var5.getGreen() + 55), Math.min(255, var5.getBlue() + 40));
         CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer var8 = null;

         try {
            MemoryStack var9 = MemoryStack.stackPush();

            try {
               ByteBuffer var10 = Std140Builder.onStack(var9, 80)
                  .putVec4(var5.getRed() / TEXT_34, var5.getGreen() / TEXT_35, var5.getBlue() / TEXT_36, this.opacity.getValue())
                  .putVec4(var6.getRed() / TEXT_37, var6.getGreen() / TEXT_38, var6.getBlue() / TEXT_39, 1.0F)
                  .putVec4((float)(System.currentTimeMillis() % TEXT_40) / TEXT_41, this.speedPlazmy.getValue(), this.masshtabPlazmy.getValue(), this.outlineTemy.getValue() ? 1.0F : 0.0F)
                  .putVec4(this.widthOutlayna.getValue(), this.opacityOutlayna.getValue() / TEXT_42, this.strengthSvecheniya.getValue(), 0.0F)
                  .putVec2(this.textureTarget.width, this.textureTarget.height)
                  .get();
               var8 = RenderSystem.getDevice().createBuffer(() -> BLOCKOVERLAYPLASMA4, 128, var10);
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               RenderPass var12 = var7.createRenderPass(() -> BLOCKOVERLAYPLASMA3, var11.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var12);
                  var12.bindTexture(MASKSAMPLER3, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var12.setUniform(BLOCKOVERLAYPLASMA2, var8);
                  var12.setPipeline(this.pipeline3);
                  var12.draw(3, 1, 0, 0);
               } catch (Throwable var23) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var22) {
                        var23.addSuppressed(var22);
                     }
                  }

                  throw var23;
               }

               if (var12 != null) {
                  var12.close();
               }
            } catch (Throwable var24) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var21) {
                     var24.addSuppressed(var21);
                  }
               }

               throw var24;
            }

            if (var9 != null) {
               var9.close();
            }
         } finally {
            if (var8 != null) {
               var8.close();
            }
         }
      }
   }

   private AABB getBlockBox(Level var1, BlockPos var2) {
      BlockState var3 = var1.getBlockState(var2);
      AABB var4 = var3.getShape(var1, var2).bounds();
      return !var4.hasNaN() && (!(var4.minX >= var4.maxX - amount) || !(var4.minY >= var4.maxY - amount2) || !(var4.minZ >= var4.maxZ - amount3))
         ? var4.move(var2.getX(), var2.getY(), var2.getZ())
         : new AABB(var2);
   }

   private void renderBox(BufferBuilder var1, Matrix4f var2, AABB var3, float var4, float var5, float var6, float var7) {
      float var8 = (float)var3.minX;
      float var9 = (float)var3.minY;
      float var10 = (float)var3.minZ;
      float var11 = (float)var3.maxX;
      float var12 = (float)var3.maxY;
      float var13 = (float)var3.maxZ;
      this.addQuad(var1, var2, var8, var9, var10, var11, var9, var10, var11, var9, var13, var8, var9, var13, var4, var5, var6, var7);
      this.addQuad(var1, var2, var8, var12, var10, var8, var12, var13, var11, var12, var13, var11, var12, var10, var4, var5, var6, var7);
      this.addQuad(var1, var2, var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var10, var4, var5, var6, var7);
      this.addQuad(var1, var2, var8, var9, var13, var11, var9, var13, var11, var12, var13, var8, var12, var13, var4, var5, var6, var7);
      this.addQuad(var1, var2, var8, var9, var10, var8, var9, var13, var8, var12, var13, var8, var12, var10, var4, var5, var6, var7);
      this.addQuad(var1, var2, var11, var9, var10, var11, var12, var10, var11, var12, var13, var11, var9, var13, var4, var5, var6, var7);
   }

   public static boolean shouldRender() {
      try {
         BlockOverlay var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getBlockOverlay();
         if (var0 == null || !var0.isEnabled()) {
            return false;
         } else if (mc.level != null && mc.gameRenderer != null) {
            Vec3 var1 = mc.gameRenderer.mainCamera().position();
            return !var0.hasNearbyBlock(var1);
         } else {
            return true;
         }
      } catch (Throwable var2) {
         return false;
      }
   }

   private void renderOutline(WorldRenderEvent var1, AABB var2, Vec3 var3, int var4) {
      float var5 = this.opacityOutlayna.getValue() / TEXT_53;
      int var6 = ColorHelper.withAlpha(var4, var5);
      AABB var7 = var2.inflate(TEXT_54);
      VertexConsumer var8 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
      BoxRenderer.renderBox(var1.getPoseStack(), var8, var3, var7.minX, var7.minY, var7.minZ, var7.maxX, var7.maxY, var7.maxZ, var6);
   }

   private static double lerp(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private boolean draw(BufferBuilder var1, RenderPipeline var2, RenderTarget var3, boolean var4) {
      MeshData var5 = var1.build();
      if (var5 == null) {
         return false;
      }

      GpuBuffer var6 = null;

      try {
         DrawState var7 = var5.drawState();
         int var8 = var7.indexCount();
         if (var8 <= 0) {
            return false;
         }

         AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
         GpuBuffer var10 = var9.getBuffer(var8);
         IndexType var11 = var9.type();
         var6 = RenderSystem.getDevice().createBuffer(() -> BLOCKOVERLAYVERTICES, 32, var5.vertexBuffer());
         CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var13 = var4
            ? var12.createRenderPass(() -> BLOCKOVERLAY2, var3.getColorTextureView(), Optional.empty(), var3.getDepthTextureView(), OptionalDouble.empty())
            : var12.createRenderPass(() -> BLOCKOVERLAYMASK, var3.getColorTextureView(), Optional.empty());

         try {
            RenderSystem.bindDefaultUniforms(var13);
            var13.setPipeline(var2);
            var13.setVertexBuffer(0, var6.slice());
            var13.setIndexBuffer(var10, var11);
            var13.drawIndexed(var8, 1, 0, 0, 0);
         } catch (Throwable var21) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var13 != null) {
            var13.close();
         }

         return true;
      } finally {
         if (var6 != null) {
            var6.close();
         }

         var5.close();
      }
   }

   private boolean hasNearbyBlock(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1.x - TEXT_55, var1.y - TEXT_56, var1.z - TEXT_57);
      BlockPos var3 = BlockPos.containing(var1.x + TEXT_58, var1.y + TEXT_59, var1.z + TEXT_60);

      for (BlockPos var5 : BlockPos.betweenClosed(var2, var3)) {
         BlockState var6 = mc.level.getBlockState(var5);
         if (!var6.isAir()) {
            VoxelShape var7 = var6.getCollisionShape(mc.level, var5);
            if (!var7.isEmpty()) {
               AABB var8 = var7.bounds();
               double var9 = var1.x - var5.getX();
               double var11 = var1.y - var5.getY();
               double var13 = var1.z - var5.getZ();
               if (var8.contains(var9, var11, var13)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void ensureTarget() {
      int var1 = mc.getWindow().getWidth();
      int var2 = mc.getWindow().getHeight();
      if (var1 > 0 && var2 > 0) {
         if (this.textureTarget == null) {
            this.textureTarget = new TextureTarget(BLOCK_OVERLAY_MASK5, var1, var2, false, GpuFormat.RGBA8_UNORM);
         } else {
            if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
               this.textureTarget.resize(var1, var2);
            }
         }
      }
   }

   private void addQuad(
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
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var6, var7, var8).setUv(1.0F, 0.0F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var9, var10, var11).setUv(1.0F, 1.0F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var12, var13, var14).setUv(0.0F, 1.0F).setColor(var15, var16, var17, var18);
   }

   private boolean render(PoseStack var1, AABB var2, Vec3 var3) {
      this.ensureTarget();
      if (this.textureTarget == null) {
         return false;
      }

      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      var4.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
      AABB var5 = var2.inflate(TEXT_49).move(-var3.x, -var3.y, -var3.z);
      BufferBuilder var6 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      this.renderBox(var6, var1.last().pose(), var5, 1.0F, 1.0F, 1.0F, 1.0F);
      return this.draw(var6, this.pipeline2, this.textureTarget, false);
   }

   @Override
   public void onDisable() {
      this.reset();
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }
   }

   private void renderFill(PoseStack var1, AABB var2, Vec3 var3, int var4) {
      int var5 = Math.max(0, Math.min(255, Math.round(this.opacity.getValue() * TEXT_50)));
      int var6 = ColorHelper.withAlpha(var4, var5 / TEXT_51);
      Vector4f var7 = ColorHelper.toVector4f(var6);
      AABB var8 = var2.inflate(TEXT_52).move(-var3.x, -var3.y, -var3.z);
      BufferBuilder var9 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      this.renderBox(var9, var1.last().pose(), var8, var7.x, var7.y, var7.z, var7.w);
      this.draw(var9, this.pipeline, mc.gameRenderer.mainRenderTarget(), true);
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null) {
         HitResult var2 = mc.hitResult;
         if (var2 != null && var2.getType() == Type.BLOCK) {
            BlockHitResult var3 = (BlockHitResult)var2;
            Vec3 var4 = var1.getPosition();
            if (!var3.isInside() && !this.hasNearbyBlock(var4)) {
               BlockPos var5 = var3.getBlockPos();
               double var6 = mc.player.distanceToSqr(var5.getX() + TEXT_30, var5.getY() + TEXT_31, var5.getZ() + TEXT_32);
               if (var6 > TEXT_33) {
                  this.reset();
               } else {
                  AABB var8 = this.getBlockBox(mc.level, var5);
                  if (var8.contains(var4)) {
                     this.reset();
                  } else {
                     this.updateBounds(var8);
                     if (this.bounds != null) {
                        this.renderOverlay(var1, this.bounds);
                     }
                  }
               }
            } else {
               this.reset();
            }
         } else {
            this.reset();
         }
      } else {
         this.reset();
      }
   }

   private void renderOverlay(WorldRenderEvent var1, AABB var2) {
      Vec3 var3 = var1.getPosition();
      PoseStack var4 = var1.getPoseStack();
      int var5 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      if (this.mode.matchesOption(PLAZMA2)) {
         this.renderFace(var4, var2, var3, var5);
      } else if (this.mode.matchesOption(SHEYDER2)) {
         this.renderOutline(var4, var2, var3, var5);
      } else {
         this.renderFill(var4, var2, var3, var5);
         if (this.outlineTemy.getValue()) {
            this.renderOutline(var1, var2, var3, var5);
         }
      }
   }

   public BlockOverlay() {
      super(BLOCKOVERLAY, PODSVECHIVAET_BLOCK_UNDER, Category.RENDER);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(PLAZMA), new ModuleOption(SHEYDER), new ModuleOption(ZALIVKA));
      this.outlineTemy = new CheckboxSetting(OUTLINE_TEMY, true);
      this.opacity = new SliderSetting(OPACITY, TEXT_410, TEXT_5, 1.0F).setValue4(TEXT_6);
      this.speedPlazmy = new SliderSetting(SPEED_PLAZMY, TEXT_7, TEXT_8, TEXT_9).setValue4(TEXT_10).visibleWhen(() -> this.mode.matchesOption(PLAZMA5));
      this.masshtabPlazmy = new SliderSetting(MASSHTAB_PLAZMY, TEXT_11, TEXT_12, TEXT_13).setValue4(TEXT_14).visibleWhen(() -> this.mode.matchesOption(PLAZMA4));
      this.widthOutlayna = new SliderSetting(WIDTH_OUTLAYNA, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(this.outlineTemy::getValue);
      this.opacityOutlayna = new SliderSetting(OPACITY_OUTLAYNA, TEXT_19, TEXT_20, TEXT_21).setValue4(1.0F).visibleWhen(this.outlineTemy::getValue);
      this.strengthSvecheniya = new SliderSetting(STRENGTH_SVECHENIYA, TEXT_22, TEXT_23, TEXT_24)
         .setValue4(TEXT_25)
         .visibleWhen(() -> (this.mode.matchesOption(PLAZMA3) || this.mode.matchesOption(SHEYDER3)) && this.outlineTemy.getValue());
      this.smoothness = new CheckboxSetting(SMOOTHNESS, true);
      this.speedPlavnosti = new SliderSetting(SPEED_PLAVNOSTI, TEXT_26, 2.0F, TEXT_27).setValue4(TEXT_28).visibleWhen(this.smoothness::getValue);
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_BLOCK_OVERLAY)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_MASK))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_MASK2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_BLOCK_OVERLAY2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_MASK3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_MASK4))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline3 = PipelineBuilder.create()
         .withLocation(DIMASIK_BLOCK_OVERLAY3)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_PLASMA))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(BLOCKOVERLAYPLASMA, UniformType.UNIFORM_BUFFER)
         .withSampler(MASKSAMPLER)
         .build2();
      this.pipeline4 = PipelineBuilder.create()
         .withLocation(DIMASIK_BLOCK_OVERLAY4)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BLOCK_OVERLAY_CRYSTAL))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(BLOCKOVERLAYCRYSTAL, UniformType.UNIFORM_BUFFER)
         .withSampler(MASKSAMPLER2)
         .build2();
      this.time = TEXT_29;
      this.eventListener = this::onWorldRender;
      this.addSettings(this.mode, this.outlineTemy, this.opacity, this.speedPlazmy, this.masshtabPlazmy, this.widthOutlayna, this.opacityOutlayna, this.strengthSvecheniya, this.smoothness, this.speedPlavnosti);
   }

   private void reset() {
      this.bounds = null;
      this.time = TEXT_61;
   }

   private void updateBounds(AABB var1) {
      long var2 = System.nanoTime();
      if (!this.smoothness.getValue()) {
         this.bounds = var1;
         this.time = var2;
      } else if (this.bounds != null && this.time >= 0L) {
         double var4 = (var2 - this.time) / amount4;
         this.time = var2;
         double var6 = this.speedPlavnosti.getValue().floatValue();
         double var8 = 1.0 - Math.exp(-var6 * Math.max(0.0, var4));
         this.bounds = new AABB(
            lerp(this.bounds.minX, var1.minX, var8),
            lerp(this.bounds.minY, var1.minY, var8),
            lerp(this.bounds.minZ, var1.minZ, var8),
            lerp(this.bounds.maxX, var1.maxX, var8),
            lerp(this.bounds.maxY, var1.maxY, var8),
            lerp(this.bounds.maxZ, var1.maxZ, var8)
         );
      } else {
         this.bounds = var1;
         this.time = var2;
      }
   }
}
