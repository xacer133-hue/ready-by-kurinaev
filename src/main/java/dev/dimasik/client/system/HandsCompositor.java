package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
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
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.module.render.Hands;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemUseAnimation;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HandsCompositor {
   public static final HandsCompositor handsCompositor = new HandsCompositor();
   private static final int TEXT_1 = 48;
   private static final int TEXT_2 = 80;
   private static final float TEXT_3 = 0.001F;
   private final RenderPipeline pipeline = createPipeline(-1);
   private final RenderPipeline[] pipelines = new RenderPipeline[6];
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final RenderPipeline pipeline5;
   private final RenderPipeline pipeline6;
   private final RenderPipeline pipeline7;
   private final RenderPipeline pipeline8;
   private final RenderPipeline pipeline9;
   private final RenderPipeline pipeline10;
   private final RenderPipeline pipeline11;
   private final RenderPipeline pipeline12;
   private final RenderPipeline pipeline13;
   private final RenderPipeline pipeline14;
   private final RenderPipeline pipeline15;
   private final RenderPipeline pipeline16;
   private final RenderPipeline pipeline17;
   private final RenderPipeline pipeline18;
   private final RenderPipeline pipeline19;
   private final RenderPipeline pipeline20;
   private final RenderPipeline pipeline21;
   private final RenderPipeline pipeline22;
   private final RenderPipeline pipeline23;
   private RenderTarget renderTarget2;
   private RenderTarget renderTarget3;
   private final HandsCompositor.HandsCompositeTarget handsCompositeTarget;
   private final HandsCompositor.HandsCompositeTarget handsCompositeTarget2;
   private final HandsCompositor.HandsCompositeTarget handsCompositeTarget3;
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private GpuBuffer buffer3;
   private GpuBuffer buffer4;
   private GpuBuffer buffer5;
   private GpuBuffer buffer6;
   private GpuBuffer buffer7;
   private GpuBuffer buffer8;
   private GpuBuffer buffer9;
   private long time;
   private double amount;
   private int count8;
   private float value4;
   private float value5;
   private boolean enabled3;
   private float value6;
   private boolean enabled4;
   private float value7;
   private float value8;
   private boolean enabled5;
   private int count9;
   private boolean enabled6;
   private final HandsCompositor.HandsCompositorCache handsCompositorCache;
   private final HandsCompositor.HandsCompositorCache handsCompositorCache2;
   private static final String BASE = "base";
   private static final String HANDS_COMPOSITE = "hands_composite";
   private static final String HANDS_COMPOSITE2 = "hands_composite";
   private static final String HANDSDATA = "HandsData";
   private static final String HANDSAMPLER = "HandSampler";
   private static final String HANDDEPTHSAMPLER = "HandDepthSampler";
   private static final String HANDMASKSAMPLER = "HandMaskSampler";
   private static final String HANDSUPPORTSAMPLER = "HandSupportSampler";
   private static final String BLURREDSCENESAMPLER = "BlurredSceneSampler";
   private static final String BLOOMSAMPLER = "BloomSampler";
   private static final String HANDS_STYLE = "HANDS_STYLE";
   private static final String MASK = "_mask";
   private static final String ITEM = "_item";
   private static final String SCENE = "_scene";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String SAMPLER0 = "Sampler0";
   private static final String HANDS_MASK = "HANDS_MASK";
   private static final String HANDSBLUR = "HandsBlur";
   private static final String DIMASIK_HANDS_NOTHING = "dimasik/hands_nothing_composite";
   private static final String HANDS_COMPOSITE3 = "hands_composite";
   private static final String HANDS_NOTHING_COMPOSITE = "hands_nothing_composite";
   private static final String HANDSDATA2 = "HandsData";
   private static final String HANDSAMPLER2 = "HandSampler";
   private static final String HANDMASKSAMPLER2 = "HandMaskSampler";
   private static final String BLOOMSAMPLER2 = "BloomSampler";
   private static final String DIMASIK_HANDS_MASK = "dimasik/hands_mask";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String HANDS_MASK2 = "hands_mask";
   private static final String HANDSAMPLER3 = "HandSampler";
   private static final String HANDDEPTHSAMPLER2 = "HandDepthSampler";
   private static final String HANDS_DOWNSAMPLE = "hands_downsample";
   private static final String HANDS_DOWNSAMPLE2 = "hands_downsample";
   private static final String HANDS_UPSAMPLE = "hands_upsample";
   private static final String HANDS_GAUSSIAN = "hands_gaussian";
   private static final String HANDS_GAUSSIAN2 = "hands_gaussian";
   private static final String HANDS_SUPPORT = "hands_support";
   private static final String HANDS_DOWNSAMPLE3 = "hands_downsample";
   private static final String HANDS_UPSAMPLE2 = "hands_upsample";
   private static final String HANDS_GAUSSIAN3 = "hands_gaussian";
   private static final String DIMASIK_HANDS_ITEM = "dimasik/hands_item_color";
   private static final String HANDS_FULLSCREEN3 = "hands_fullscreen";
   private static final String HANDS_ITEM_COLOR = "hands_item_color";
   private static final String HANDSAMPLER4 = "HandSampler";
   private static final String HANDMASKSAMPLER3 = "HandMaskSampler";
   private static final String DIMASIK_HANDS_OUTER = "dimasik/hands_outer_glow";
   private static final String HANDS_FULLSCREEN4 = "hands_fullscreen";
   private static final String HANDS_OUTER_GLOW = "hands_outer_glow";
   private static final String HANDSGLOW = "HandsGlow";
   private static final String BLOOMSAMPLER3 = "BloomSampler";
   private static final String HANDMASKSAMPLER4 = "HandMaskSampler";
   private static final String DIMASIK_HANDS_OUTLINE = "dimasik/hands_outline";
   private static final String HANDS_FULLSCREEN5 = "hands_fullscreen";
   private static final String HANDS_OUTLINE = "hands_outline";
   private static final String HANDSAMPLER5 = "HandSampler";
   private static final String HANDSGLOW2 = "HandsGlow";
   private static final String BLOOMSAMPLER4 = "BloomSampler";
   private static final String HANDMASKSAMPLER5 = "HandMaskSampler";
   private static final String DIMASIK_HANDS_GLOW = "dimasik/hands_glow_outline";
   private static final String HANDS_FULLSCREEN6 = "hands_fullscreen";
   private static final String HANDS_GLOW_OUTLINE = "hands_glow_outline";
   private static final String HANDSAMPLER6 = "HandSampler";
   private static final String HANDSGLOW3 = "HandsGlow";
   private static final String BLOOMSAMPLER5 = "BloomSampler";
   private static final String HANDMASKSAMPLER6 = "HandMaskSampler";
   private static final String DIMASIK_HANDS_TRAIL = "dimasik/hands_trail_displace";
   private static final String HANDS_FULLSCREEN7 = "hands_fullscreen";
   private static final String HANDS_TRAIL_DISPLACE = "hands_trail_displace";
   private static final String TRAILDISPLACE = "TrailDisplace";
   private static final String TRAILSAMPLER = "TrailSampler";
   private static final String DIMASIK_HANDS_TRAIL2 = "dimasik/hands_trail_energy_displace";
   private static final String HANDS_FULLSCREEN8 = "hands_fullscreen";
   private static final String HANDS_TRAIL_ENERGY = "hands_trail_energy_displace";
   private static final String TRAILDISPLACE2 = "TrailDisplace";
   private static final String TRAILSAMPLER2 = "TrailSampler";
   private static final String DIMASIK_HANDS_TRAIL3 = "dimasik/hands_trail_flame";
   private static final String HANDS_FULLSCREEN9 = "hands_fullscreen";
   private static final String HANDS_TRAIL_FLAME = "hands_trail_flame";
   private static final String TRAILFLAME = "TrailFlame";
   private static final String BLOOMSAMPLER6 = "BloomSampler";
   private static final String DIMASIK_HANDS_TRAIL4 = "dimasik/hands_trail_energy";
   private static final String HANDS_FULLSCREEN10 = "hands_fullscreen";
   private static final String HANDS_TRAIL_ENERGY2 = "hands_trail_energy";
   private static final String TRAILENERGY = "TrailEnergy";
   private static final String BLOOMSAMPLER7 = "BloomSampler";
   private static final String DIMASIK_HANDS_TRAIL5 = "dimasik/hands_trail_ribbon_displace";
   private static final String HANDS_FULLSCREEN11 = "hands_fullscreen";
   private static final String HANDS_TRAIL_RIBBON = "hands_trail_ribbon_displace";
   private static final String TRAILDISPLACE3 = "TrailDisplace";
   private static final String TRAILSAMPLER3 = "TrailSampler";
   private static final String DIMASIK_HANDS_TRAIL6 = "dimasik/hands_trail_ribbon";
   private static final String HANDS_FULLSCREEN12 = "hands_fullscreen";
   private static final String HANDS_TRAIL_RIBBON2 = "hands_trail_ribbon";
   private static final String TRAILRIBBON = "TrailRibbon";
   private static final String BLOOMSAMPLER8 = "BloomSampler";
   private static final String DIMASIK_HANDS_TRAIL7 = "dimasik/hands_trail_blit";
   private static final String HANDS_FULLSCREEN13 = "hands_fullscreen";
   private static final String HANDS_TRAIL_BLIT = "hands_trail_blit";
   private static final String TRAILSAMPLER4 = "TrailSampler";
   private static final String HANDS_BLOOM = "hands-bloom";
   private static final String HANDS_ITEM_BLOOM = "hands-item-bloom";
   private static final String HANDS_MIRROR = "hands-mirror";
   private static final float TEXT_4 = 0.001F;
   private static final float TEXT_5 = 0.001F;
   private static final float TEXT_6 = 0.001F;
   private static final float TEXT_7 = 0.001F;
   private static final float TEXT_8 = 0.6F;
   private static final float TEXT_9 = 3.8F;
   private static final float TEXT_10 = 0.25F;
   private static final String HANDS_SUPPORT2 = "hands-support";
   private static final float TEXT_11 = 5.0F;
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_13 = 1.5F;
   private static final float TEXT_14 = 2.5F;
   private static final float TEXT_15 = 0.75F;
   private static final double TEXT_16 = 0.5;
   private static final String HANDSDATA3 = "handsData";
   private static final float TEXT_17 = 0.001F;
   private static final String HANDSAMPLER7 = "HandSampler";
   private static final String HANDMASKSAMPLER7 = "HandMaskSampler";
   private static final String BLOOMSAMPLER9 = "BloomSampler";
   private static final String HANDSUPPORTSAMPLER2 = "HandSupportSampler";
   private static final String HANDDEPTHSAMPLER3 = "HandDepthSampler";
   private static final String HANDMASKSAMPLER8 = "HandMaskSampler";
   private static final String BLURREDSCENESAMPLER2 = "BlurredSceneSampler";
   private static final String HANDSDATA4 = "HandsData";
   private static final String HANDSAMPLER8 = "HandSampler";
   private static final String HANDDEPTHSAMPLER4 = "HandDepthSampler";
   private static final float TEXT_18 = 0.75F;
   private static final String HANDSAMPLER9 = "HandSampler";
   private static final String HANDMASKSAMPLER9 = "HandMaskSampler";
   private static final String SAMPLER02 = "Sampler0";
   private static final String HANDSBLUR2 = "HandsBlur";
   private static final String HANDSOUTLINEDATA = "handsOutlineData";
   private static final String HANDSGLOWDATA = "handsGlowData";
   private static final String BLOOMSAMPLER10 = "BloomSampler";
   private static final String HANDMASKSAMPLER10 = "HandMaskSampler";
   private static final String HANDSAMPLER10 = "HandSampler";
   private static final String HANDSGLOW4 = "HandsGlow";
   private static final float TEXT_19 = 0.1F;
   private static final float value9 = 1.0E9F;
   private static final float TEXT_20 = 0.016666668F;
   private static final long TEXT_21 = 100000000000L;
   private static final float value10 = 1.0E9F;
   private static final float value11 = (float) (Math.PI * 8.0 / 5.0);
   private static final float TEXT_22 = 0.035F;
   private static final float TEXT_23 = 0.018F;
   private static final float TEXT_24 = 180.0F;
   private static final float TEXT_25 = 360.0F;
   private static final float TEXT_26 = -180.0F;
   private static final float TEXT_27 = 360.0F;
   private static final float TEXT_28 = -0.25F;
   private static final float TEXT_29 = 0.25F;
   private static final float TEXT_30 = -0.25F;
   private static final float TEXT_31 = 0.25F;
   private static final float TEXT_32 = 0.045F;
   private static final float TEXT_33 = 0.15F;
   private static final float TEXT_34 = 0.048F;
   private static final float TEXT_35 = 0.4F;
   private static final float TEXT_36 = 0.012F;
   private static final float TEXT_37 = 0.45F;
   private static final float TEXT_38 = 0.32F;
   private static final String HANDSTRAILDISPLACEDATA = "handsTrailDisplaceData";
   private static final String TRAILSAMPLER5 = "TrailSampler";
   private static final String TRAILDISPLACE4 = "TrailDisplace";
   private static final String TRAILSAMPLER6 = "TrailSampler";
   private static final String HANDSTRAILFLAMEDATA = "handsTrailFlameData";
   private static final String BLOOMSAMPLER11 = "BloomSampler";
   private static final String TRAILFLAME2 = "TrailFlame";
   private static final String HANDSTRAILENERGYDATA = "handsTrailEnergyData";
   private static final String BLOOMSAMPLER12 = "BloomSampler";
   private static final String TRAILENERGY2 = "TrailEnergy";
   private static final float TEXT_39 = 0.001F;
   private static final String HANDSTRAILRIBBONDATA = "handsTrailRibbonData";
   private static final String BLOOMSAMPLER13 = "BloomSampler";
   private static final String TRAILRIBBON2 = "TrailRibbon";
   private static final float TEXT_40 = 0.15F;
   private static final float TEXT_41 = 0.15F;
   private static final float TEXT_42 = 16.0F;
   private static final String HANDS_TRAIL = "hands-trail-a";
   private static final String HANDS_TRAIL_B = "hands-trail-b";
   private static final String HANDS_MASK3 = "hands-mask";
   private static final float TEXT_43 = 255.0F;
   private static final float TEXT_44 = 255.0F;
   private static final float TEXT_45 = 255.0F;
   private static final float TEXT_46 = 255.0F;
   private static final String HANDSTRAILRIBBON = "handsTrailRibbon";
   private static final String HANDSTRAILENERGY = "handsTrailEnergy";
   private static final String HANDSTRAILFLAME = "handsTrailFlame";
   private static final String HANDSTRAILBLIT = "handsTrailBlit";
   private static final String HANDSTRAILDISPLACE = "handsTrailDisplace";
   private static final String HANDSGLOWOUTLINE = "handsGlowOutline";
   private static final String HANDSOUTLINE = "handsOutline";
   private static final String HANDSOUTERGLOW = "handsOuterGlow";
   private static final String HANDSBLUR3 = "handsBlur";
   private static final String HANDSITEMCOLOR = "handsItemColor";
   private static final String HANDSMASK = "handsMask";
   private static final String HANDSCOMPOSITE = "handsComposite";

   private void clearTargets(CommandEncoder var1) {
      if (this.textureTarget != null && this.textureTarget2 != null) {
         var1.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
         var1.clearColorTexture(this.textureTarget2.getColorTexture(), new Vector4f(0.0F));
      }
   }

   private void ensureTargets(int var1, int var2, CommandEncoder var3) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(HANDS_TRAIL, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.textureTarget2 = new TextureTarget(HANDS_TRAIL_B, var1, var2, false, GpuFormat.RGBA8_UNORM);
         var3.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
         var3.clearColorTexture(this.textureTarget2.getColorTexture(), new Vector4f(0.0F));
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
         this.textureTarget2.resize(var1, var2);
         var3.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
         var3.clearColorTexture(this.textureTarget2.getColorTexture(), new Vector4f(0.0F));
      }
   }

   private void renderBlur(RenderTarget var1, RenderTarget var2, RenderPipeline var3, GpuBuffer var4, CommandEncoder var5) {
      RenderPass var6 = var5.createRenderPass(() -> HANDSBLUR3, var2.getColorTextureView(), Optional.empty());

      try {
         var6.setPipeline(var3);
         var6.bindTexture(SAMPLER02, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         if (var4 != null) {
            var6.setUniform(HANDSBLUR2, var4);
         }

         var6.draw(3, 1, 0, 0);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private void composite(CommandEncoder var1, RenderTarget var2, Hands var3, float var4, float var5) {
      MemoryStack var6 = MemoryStack.stackPush();

      try {
         Std140Builder var7 = Std140Builder.onStack(var6, 64)
            .putVec4(var3.getYarkost(), var3.isAutoColorUnder() ? 1.0F : 0.0F, 0.0F, var4)
            .putVec4(var5, var3.getBrightness(), var3.getPulsation(), 0.0F);
         putColor(var7, var3.getGlowColor());
         putColor(var7, var3.getColor());
         ByteBuffer var8 = var7.get();
         this.buffer8 = this.ensureBuffer(this.buffer8, 64, HANDSTRAILENERGYDATA);
         var1.writeToBuffer(this.buffer8.slice(), var8);
         RenderPass var9 = var1.createRenderPass(() -> HANDSTRAILENERGY, this.textureTarget2.getColorTextureView(), Optional.empty());

         try {
            var9.setPipeline(this.pipeline20);
            var9.bindTexture(BLOOMSAMPLER12, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var9.setUniform(TRAILENERGY2, this.buffer8);
            var9.draw(3, 1, 0, 0);
         } catch (Throwable var14) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (var9 != null) {
            var9.close();
         }
      } catch (Throwable var15) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var12) {
               var15.addSuppressed(var12);
            }
         }

         throw var15;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private RenderTarget buildChain(
      RenderTarget var1, HandsCompositor.HandsCompositeTarget var2, int var3, float var4, boolean var5, RenderTarget var6, CommandEncoder var7
   ) {
      RenderTarget var8 = var1;

      for (int var9 = 0; var9 < var3; var9++) {
         int var10 = Math.max(2, (var8.width + 1) / 2);
         int var11 = Math.max(2, (var8.height + 1) / 2);
         if (var2.renderTargetList.size() <= var9) {
            var2.renderTargetList.add(null);
         }

         RenderTarget var12 = this.getOrCreateTarget(var2.renderTargetList.get(var9), var2.text + var9, var10, var11, var2.gpuFormat);
         var2.renderTargetList.set(var9, var12);
         if (var6 != null && var9 == 0) {
            this.composite(var6, var12, var7);
         } else {
            this.renderBlur(var8, var12, var2.enabled2 ? this.pipeline5 : (var2 == this.handsCompositeTarget2 ? this.pipeline10 : this.pipeline4), null, var7);
         }

         var8 = var12;
      }

      if (var2 != this.handsCompositeTarget3 && var3 == 1 && var4 <= TEXT_18) {
         return var8;
      } else {
         var2.renderTarget = this.getOrCreateTarget(var2.renderTarget, var2.text + "", var8.width, var8.height, var2.gpuFormat);
         this.composite(var2, var8.width, var8.height, var4, var7);
         RenderPipeline var13 = var2.enabled2 ? this.pipeline8 : (var2 == this.handsCompositeTarget2 ? this.pipeline12 : this.pipeline7);
         this.renderBlur(var8, var2.renderTarget, var13, var2.buffer, var7);
         this.renderBlur(var2.renderTarget, var8, var13, var2.buffer2, var7);
         if (var5 && var3 > 1) {
            RenderTarget var14 = var2.renderTargetList.getFirst();
            this.renderBlur(var8, var14, var2 == this.handsCompositeTarget2 ? this.pipeline11 : this.pipeline6, null, var7);
            return var14;
         } else {
            return var8;
         }
      }
   }

   private static RenderPipeline createPipeline(String var0, GpuFormat var1, boolean var2) {
      boolean var3 = var1 == GpuFormat.R8_UNORM;
      PipelineBuilder var4 = PipelineBuilder.create()
         .withLocation(var0 + (var3 ? MASK : (var1 == GpuFormat.RGBA16_FLOAT ? ITEM : SCENE)))
         .withVertexFormat(var1)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(var0))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(SAMPLER0);
      if (var3) {
         var4.addShaderDefine(HANDS_MASK);
      }

      if (var2) {
         var4.withUniform(HANDSBLUR, UniformType.UNIFORM_BUFFER);
      }

      return var4.build2();
   }

   public void closeTargets() {
      if (this.renderTarget2 != null) {
         this.renderTarget2.destroyBuffers();
      }

      if (this.renderTarget3 != null) {
         this.renderTarget3.destroyBuffers();
      }

      this.renderTarget2 = null;
      this.renderTarget3 = null;
      this.destroyTarget(this.handsCompositeTarget);
      this.destroyTarget(this.handsCompositeTarget2);
      this.destroyTarget(this.handsCompositeTarget3);
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
      }

      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
      }

      this.textureTarget = null;
      this.textureTarget2 = null;
      this.reset34();
      this.count9 = -1;
      this.enabled6 = false;
      this.handsCompositorCache.reset();
      this.handsCompositorCache2.reset();
      this.closeBuffer(this.buffer3);
      this.closeBuffer(this.buffer4);
      this.closeBuffer(this.buffer5);
      this.closeBuffer(this.buffer6);
      this.closeBuffer(this.buffer7);
      this.closeBuffer(this.buffer8);
      this.closeBuffer(this.buffer9);
      this.buffer3 = null;
      this.buffer4 = null;
      this.buffer5 = null;
      this.buffer6 = null;
      this.buffer7 = null;
      this.buffer8 = null;
      this.buffer9 = null;
   }

   private static Std140Builder putColor(Std140Builder var0, int var1) {
      return var0.putVec4((var1 >>> 16 & 0xFF) / TEXT_43, (var1 >>> 8 & 0xFF) / TEXT_44, (var1 & 0xFF) / TEXT_45, (var1 >>> 24 & 0xFF) / TEXT_46);
   }

   private RenderTarget composite(RenderTarget var1, HandsCompositor.HandsCompositeTarget var2, int var3, float var4, boolean var5, CommandEncoder var6) {
      return this.buildChain(var1, var2, var3, var4, var5, null, var6);
   }

   private static RenderPipeline createPipeline(String var0, boolean var1, boolean var2) {
      return createPipeline(var0, var1 ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM, var2);
   }

   private void ensureRenderTarget(int var1, int var2) {
      if (this.renderTarget2 == null) {
         this.renderTarget2 = new HandsCompositor.HandsRenderTarget(HANDS_MASK3, var1, var2);
      } else if (this.renderTarget2.width != var1 || this.renderTarget2.height != var2) {
         this.renderTarget2.resize(var1, var2);
         this.handsCompositorCache.reset();
         this.handsCompositorCache2.reset();
      }
   }

   private void prepare(Hands var1, Minecraft var2, float var3) {
      float var4 = var1.getRibbonLength();
      float var5 = 1.0F;
      boolean var6 = false;
      if (var2.player != null && var2.player.isUsingItem()) {
         ItemUseAnimation var7 = var2.player.getUseItem().getUseAnimation();
         var6 = var7 == ItemUseAnimation.EAT || var7 == ItemUseAnimation.DRINK;
      }

      if (var6) {
         var4 = var1.isEatRibbon() ? var1.getSwingLength() : TEXT_40;
         var5 = var1.isEatRibbon() ? var1.getGlowStrength() : 0.0F;
      } else if (var2.player != null && var2.player.swinging) {
         var4 = var1.isGlowOn() ? var1.getHitLength() : TEXT_41;
         var5 = var1.isGlowOn() ? var1.getHitStrength() : 0.0F;
      }

      float var8 = this.enabled3 ? (float)(-Math.expm1(-var3 * TEXT_42)) : 1.0F;
      this.value4 = this.value4 + (var4 - this.value4) * var8;
      this.value5 = this.value5 + (var5 - this.value5) * var8;
      this.enabled3 = true;
      this.amount = this.amount + var3 * var1.getWaveSpeed();
      this.count8 = this.count8 + 1 & 4095;
   }

   private void renderMask(RenderTarget var1, CommandEncoder var2) {
      RenderPass var3 = var2.createRenderPass(() -> HANDSMASK, this.renderTarget2.getColorTextureView(), Optional.empty());

      try {
         var3.setPipeline(this.pipeline3);
         var3.bindTexture(HANDSAMPLER8, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var3.bindTexture(HANDDEPTHSAMPLER4, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var3.draw(3, 1, 0, 0);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   private RenderTarget getOrCreateTarget(RenderTarget var1, String var2, int var3, int var4, GpuFormat var5) {
      if (var1 == null) {
         return (RenderTarget)(var5 == GpuFormat.R8_UNORM
            ? new HandsCompositor.HandsRenderTarget(var2, var3, var4)
            : new TextureTarget(var2, var3, var4, false, var5));
      }

      if (var1.width != var3 || var1.height != var4) {
         var1.resize(var3, var4);
      }

      return var1;
   }

   private void composite(CommandEncoder var1, RenderTarget var2, Hands var3, float var4) {
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         Std140Builder var6 = Std140Builder.onStack(var5, 48).putVec4(var3.getYarkost(), var3.isAutoColorUnder() ? 1.0F : 0.0F, 0.0F, var4);
         putColor(var6, var3.getGlowColor());
         putColor(var6, var3.getColor());
         ByteBuffer var7 = var6.get();
         this.buffer7 = this.ensureBuffer(this.buffer7, 48, HANDSTRAILFLAMEDATA);
         var1.writeToBuffer(this.buffer7.slice(), var7);
         RenderPass var8 = var1.createRenderPass(() -> HANDSTRAILFLAME, this.textureTarget2.getColorTextureView(), Optional.empty());

         try {
            var8.setPipeline(this.pipeline19);
            var8.bindTexture(BLOOMSAMPLER11, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var8.setUniform(TRAILFLAME2, this.buffer7);
            var8.draw(3, 1, 0, 0);
         } catch (Throwable var13) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var8 != null) {
            var8.close();
         }
      } catch (Throwable var14) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var11) {
               var14.addSuppressed(var11);
            }
         }

         throw var14;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private void composite(RenderTarget var1, RenderTarget var2, Hands var3, CommandEncoder var4) {
      this.ensureTargets(var1.width, var1.height, var4);
      boolean var5 = var3.isEnergyTrail();
      boolean var6 = var3.isRibbonEnabled();
      if (this.count9 != var3.getHandMode()) {
         this.clearTargets(var4);
         this.count9 = var3.getHandMode();
         this.reset34();
      }

      long var7 = System.nanoTime();
      float var9 = this.time > 0L ? Math.min(TEXT_19, (float)(var7 - this.time) / value9) : TEXT_20;
      this.time = var7;
      float var10 = var9;
      float var11 = (float)(var7 % TEXT_21) / value10;
      Minecraft var12 = Minecraft.getInstance();
      if (var6) {
         this.prepare(var3, var12, var10);
         var11 = (float)this.amount;
      }

      float var13 = value11;
      float var14 = var3.getMovementEnergy();
      float var15 = var6 ? var3.getLiftAmount() : (var5 ? TEXT_22 * var14 : var3.getGradient());
      float var16 = var6 ? 0.0F : (var5 ? TEXT_23 * var14 : var3.getSwingAmount());
      float var17 = var6 ? var3.getGradientStrength() : (var5 ? var3.getBehindCameraOffset() : var3.getCameraTrail());
      float var18 = var15 * var10;
      float var19 = ((float)Math.sin(var11 * var13) - (float)Math.sin((var11 - var10) * var13)) * var16;
      float var20 = 0.0F;
      float var21 = 0.0F;
      Camera var22 = var12.gameRenderer != null ? var12.gameRenderer.mainCamera() : null;
      if (var22 != null) {
         float var23 = var22.yRot();
         float var24 = var22.xRot();
         if (this.enabled5) {
            float var25 = var23 - this.value7;

            while (var25 > TEXT_24) {
               var25 -= TEXT_25;
            }

            while (var25 < TEXT_26) {
               var25 += TEXT_27;
            }

            float var26 = var24 - this.value8;
            float var27 = Math.max(1.0F, ((Integer)var12.options.fov().get()).intValue());
            var20 = Math.clamp(-(var25 / var27) * var17, TEXT_28, TEXT_29);
            var21 = Math.clamp(var26 / var27 * var17, TEXT_30, TEXT_31);
         }

         this.value7 = var23;
         this.value8 = var24;
         this.enabled5 = true;
      }

      boolean var39 = var12.player != null && var12.player.swinging;
      boolean var40 = var3.isNormalMode() && var3.isShiftOnHit() && var39 && !this.enabled4;
      this.enabled4 = var39;
      if (var40) {
         this.value6 = 1.0F;
      }

      float var41 = (var6 ? TEXT_32 / Math.max(TEXT_33, this.value4) : (var5 ? TEXT_34 / Math.max(TEXT_35, var3.getEnergyLength()) : var3.getFadeSpeed()))
         + this.value6 * var3.getShiftStrength() * TEXT_36;
      this.value6 = Math.max(0.0F, this.value6 - var10 / TEXT_37);
      float var42 = var6 ? var3.getRibbonBend() : (var5 ? TEXT_38 * var14 : var3.getTurbulence());
      float var43 = !var6 && !var5 ? var3.getFlicker() : 0.0F;
      MemoryStack var28 = MemoryStack.stackPush();

      try {
         ByteBuffer var29 = Std140Builder.onStack(var28, 48)
            .putVec2(var19 + var20, var18 + var21)
            .putVec2(this.textureTarget.width, this.textureTarget.height)
            .putVec4(var41, var11, var10, var42)
            .putVec4(var6 ? var3.getWaveSpeed() : var43, var6 ? this.count8 : 0.0F, 0.0F, 0.0F)
            .get();
         this.buffer6 = this.ensureBuffer(this.buffer6, 48, HANDSTRAILDISPLACEDATA);
         var4.writeToBuffer(this.buffer6.slice(), var29);
         RenderPass var30 = var4.createRenderPass(() -> HANDSTRAILDISPLACE, this.textureTarget2.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

         try {
            var30.setPipeline(var6 ? this.pipeline21 : (var5 ? this.pipeline18 : this.pipeline17));
            var30.bindTexture(TRAILSAMPLER5, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var30.setUniform(TRAILDISPLACE4, this.buffer6);
            var30.draw(3, 1, 0, 0);
         } catch (Throwable var37) {
            if (var30 != null) {
               try {
                  var30.close();
               } catch (Throwable var35) {
                  var37.addSuppressed(var35);
               }
            }

            throw var37;
         }

         if (var30 != null) {
            var30.close();
         }
      } catch (Throwable var38) {
         if (var28 != null) {
            try {
               var28.close();
            } catch (Throwable var34) {
               var38.addSuppressed(var34);
            }
         }

         throw var38;
      }

      if (var28 != null) {
         var28.close();
      }

      if (var6) {
         this.renderGlow(var4, var1, var3, var10, var11);
      } else if (var5) {
         this.composite(var4, var1, var3, var10, var11);
      } else {
         this.composite(var4, var1, var3, var10);
      }

      RenderPass var44 = var4.createRenderPass(() -> HANDSTRAILBLIT, var2.getColorTextureView(), Optional.empty());

      try {
         var44.setPipeline(this.pipeline23);
         var44.bindTexture(TRAILSAMPLER6, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var44.draw(3, 1, 0, 0);
      } catch (Throwable var36) {
         if (var44 != null) {
            try {
               var44.close();
            } catch (Throwable var33) {
               var36.addSuppressed(var33);
            }
         }

         throw var36;
      }

      if (var44 != null) {
         var44.close();
      }

      TextureTarget var45 = this.textureTarget;
      this.textureTarget = this.textureTarget2;
      this.textureTarget2 = var45;
   }

   private void destroyTarget(HandsCompositor.HandsCompositeTarget var1) {
      for (RenderTarget var3 : var1.renderTargetList) {
         var3.destroyBuffers();
      }

      var1.renderTargetList.clear();
      if (var1.renderTarget != null) {
         var1.renderTarget.destroyBuffers();
      }

      var1.renderTarget = null;
      this.closeBuffer(var1.buffer);
      this.closeBuffer(var1.buffer2);
      var1.buffer = null;
      var1.buffer2 = null;
      var1.value3 = Float.NaN;
   }

   private void reset34() {
      this.time = 0L;
      this.value6 = 0.0F;
      this.enabled4 = false;
      this.enabled5 = false;
      this.amount = 0.0;
      this.count8 = 0;
      this.enabled3 = false;
   }

   private void closeBuffer(GpuBuffer var1) {
      if (var1 != null && !var1.isClosed()) {
         var1.close();
      }
   }

   public void prepare(RenderTarget var1, RenderTarget var2, Hands var3) {
      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      if (this.enabled6 != var3.isAutoColorUnder()) {
         this.enabled6 = var3.isAutoColorUnder();
         this.handsCompositorCache.reset();
         this.handsCompositorCache2.reset();
         this.clearTargets(var4);
         this.destroyTarget(this.enabled6 ? this.handsCompositeTarget : this.handsCompositeTarget2);
      }

      boolean var5 = var3.isMirrorMode();
      boolean var6 = var3.hasGloveAndShield();
      boolean var7 = var3.isGloveEnabled() && var3.getYarkost() > TEXT_4;
      boolean var8 = var3.isGloveEnabled() && (var7 || var3.getInnerGlow() > TEXT_5 || var6);
      int var9 = var3.getOutlineColor();
      boolean var10 = var3.isOutlineEnabled() && var3.getOutlineThickness() > TEXT_6 && var9 >>> 24 != 0;
      boolean var11 = var7 && var10 && var9 >>> 24 == 255;
      RenderTarget var12 = var1;
      if (var5 && var3.getBlend() > TEXT_7) {
         var12 = this.composite(var2, this.handsCompositeTarget3, 2, (TEXT_8 + var3.getBlurStrength() * TEXT_9) * TEXT_10, false, var4);
      }

      this.ensureRenderTarget(var1.width, var1.height);
      this.renderMask(var1, var4);
      boolean var13 = var3.isNothingMode();
      if (!var13) {
         this.renderTarget3 = this.createTarget(this.renderTarget3, HANDS_SUPPORT2, Math.max(2, (var1.width + 1) / 2), Math.max(2, (var1.height + 1) / 2), true);
         this.renderBlur(this.renderTarget2, this.renderTarget3, this.pipeline9, null, var4);
      }

      if (!var6 && this.count9 != -1) {
         this.clearTargets(var4);
         this.count9 = -1;
         this.reset34();
      }

      RenderTarget var14 = null;
      if (var8) {
         float var15 = Math.clamp(var3.getBlur(), 1.0F, TEXT_11);
         if (var3.isEnergyTrail()) {
            var15 = Math.max(TEXT_12, var15);
         }

         int var16 = var15 <= 1.0F ? 1 : 2;
         float var17 = (TEXT_13 + (var15 - 1.0F) * TEXT_14) / (1 << var16);
         var14 = this.compositeHands(var1, var3, var16, var17, var6, var4);
         if (var6) {
            this.composite(var14, var2, var3, var4);
         }

         if (var7 && !var11) {
            this.composite(var14, this.renderTarget2, var1, var2, var3, true, false, this.pipeline14, var4);
         }
      }

      if (var10) {
         if (var14 == null) {
            var14 = this.compositeHands(var1, var3, 1, TEXT_15, false, var4);
         }

         this.composite(var14, this.renderTarget2, var1, var2, var3, var11, true, var11 ? this.pipeline16 : this.pipeline15, var4);
      }

      MemoryStack var25 = MemoryStack.stackPush();

      try {
         float var27 = ((Integer)Minecraft.getInstance().options.fov().get()).intValue();
         float var30 = (float)Math.tan(Math.toRadians(var27) * TEXT_16);
         float var18 = (float)var2.width / Math.max(1, var2.height);
         Std140Builder var19 = Std140Builder.onStack(var25, 240)
            .putVec4(var3.getRenderMode(), var3.getStyleIndex(), var3.getElapsedTime(), var3.getShaderSpeed())
            .putVec4(var3.getShaderScale(), var3.getShaderGlow(), var3.getShaderOpacity(), var3.getShadowStrength())
            .putVec4(var3.isStarsEnabled() ? 1.0F : 0.0F, var3.isKeepShaderShadows() ? 1.0F : 0.0F, var3.isRainbow() ? 1.0F : 0.0F, var3.isKeepShadows() ? 1.0F : 0.0F)
            .putVec4(var3.getFillOpacity(), var3.getShadowStrength2(), var3.getRainbowSpeed(), var3.getRainbowScale())
            .putVec4(var3.getBlend(), var3.getMirrorDistortion(), var8 ? 1.0F : 0.0F, var3.getBlur())
            .putVec4(var3.getYarkost(), var3.isAutoColorUnder() ? 1.0F : 0.0F, 0.0F, var3.getInnerGlow())
            .putVec4(var18, var30, var3.getShaderQuality(), var3.getBlurStrength());
         putColor(var19, var3.getColor3());
         putColor(var19, var3.getColor2());
         putColor(var19, var3.getFillColor());
         putColor(var19, var3.getThemeColor());
         putColor(var19, var3.getGlowColor());
         putColor(var19, var3.getColor());
         ByteBuffer var20 = var19.putVec2(var1.width, var1.height).get();
         this.buffer3 = this.ensureBuffer(this.buffer3, 240, HANDSDATA3);
         var4.writeToBuffer(this.buffer3.slice(), var20);
      } catch (Throwable var23) {
         if (var25 != null) {
            try {
               var25.close();
            } catch (Throwable var22) {
               var23.addSuppressed(var22);
            }
         }

         throw var23;
      }

      if (var25 != null) {
         var25.close();
      }

      RenderPipeline var26 = var13 ? this.pipeline2 : this.pipeline;
      if (!var13 && var3.isShaderEnabled() && var3.getShaderOpacity() > TEXT_17) {
         int var28 = Math.clamp(var3.getStyleIndex(), 0, this.pipelines.length - 1);
         if (this.pipelines[var28] == null) {
            this.pipelines[var28] = createPipeline(var28);
         }

         var26 = this.pipelines[var28];
      }

      RenderPass var29 = var4.createRenderPass(() -> HANDSCOMPOSITE, var2.getColorTextureView(), Optional.empty());

      try {
         RenderSystem.bindDefaultUniforms(var29);
         var29.bindTexture(HANDSAMPLER7, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         if (var13) {
            var29.bindTexture(HANDMASKSAMPLER7, this.renderTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         }

         var29.bindTexture(
            BLOOMSAMPLER9, (var14 != null ? var14 : this.renderTarget2).getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
         );
         if (!var13) {
            var29.bindTexture(HANDSUPPORTSAMPLER2, this.renderTarget3.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var29.bindTexture(HANDDEPTHSAMPLER3, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var29.bindTexture(HANDMASKSAMPLER8, this.renderTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var29.bindTexture(BLURREDSCENESAMPLER2, var12.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         }

         var29.setUniform(HANDSDATA4, this.buffer3);
         var29.setPipeline(var26);
         var29.draw(3, 1, 0, 0);
      } catch (Throwable var24) {
         if (var29 != null) {
            try {
               var29.close();
            } catch (Throwable var21) {
               var24.addSuppressed(var21);
            }
         }

         throw var24;
      }

      if (var29 != null) {
         var29.close();
      }
   }

   private RenderTarget createTarget(RenderTarget var1, String var2, int var3, int var4, boolean var5) {
      return this.getOrCreateTarget(var1, var2, var3, var4, var5 ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM);
   }

   private static RenderPipeline createPipeline(int var0) {
      PipelineBuilder var1 = PipelineBuilder.create()
         .withLocation((var0 < 0 ? BASE : var0) + "")
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_COMPOSITE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_COMPOSITE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withWriteFlags(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HANDSDATA, UniformType.UNIFORM_BUFFER)
         .withSampler(HANDSAMPLER)
         .withSampler(HANDDEPTHSAMPLER)
         .withSampler(HANDMASKSAMPLER)
         .withSampler(HANDSUPPORTSAMPLER)
         .withSampler(BLURREDSCENESAMPLER)
         .withSampler(BLOOMSAMPLER);
      var1.withDefine(HANDS_STYLE, var0);
      return var1.build2();
   }

   private void composite(HandsCompositor.HandsCompositeTarget var1, int var2, int var3, float var4, CommandEncoder var5) {
      boolean var6 = var1.buffer != null && !var1.buffer.isClosed() && var1.buffer2 != null && !var1.buffer2.isClosed();
      if (!var6 || var1.count6 != var2 || var1.count7 != var3 || Float.compare(var1.value3, var4) != 0) {
         var1.buffer = this.ensureBuffer(var1.buffer, 48, var1.text + "");
         var1.buffer2 = this.ensureBuffer(var1.buffer2, 48, var1.text + "");
         float[] var7 = new float[7];
         float var8 = 1.0F;
         var7[0] = 1.0F;

         for (int var9 = 1; var9 < var7.length; var9++) {
            var7[var9] = (float)Math.exp(-(var9 * var9) / (2.0F * var4 * var4));
            var8 += var7[var9] * 2.0F;
         }

         float[] var16 = new float[3];
         float[] var10 = new float[3];

         for (int var11 = 0; var11 < var10.length; var11++) {
            int var12 = var11 * 2 + 1;
            float var13 = var7[var12] + var7[var12 + 1];
            var16[var11] = var12 + (var13 > 0.0F ? var7[var12 + 1] / var13 : 0.0F);
            var10[var11] = var13 / var8;
         }

         MemoryStack var17 = MemoryStack.stackPush();

         try {
            for (int var18 = 0; var18 < 2; var18++) {
               ByteBuffer var19 = Std140Builder.onStack(var17, 48)
                  .putVec4(var18 == 0 ? 1.0F / var2 : 0.0F, var18 == 1 ? 1.0F / var3 : 0.0F, 0.0F, 0.0F)
                  .putVec4(1.0F / var8, var10[0], var10[1], var10[2])
                  .putVec4(var16[0], var16[1], var16[2], 0.0F)
                  .get();
               var5.writeToBuffer((var18 == 0 ? var1.buffer : var1.buffer2).slice(), var19);
            }
         } catch (Throwable var15) {
            if (var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var14) {
                  var15.addSuppressed(var14);
               }
            }

            throw var15;
         }

         if (var17 != null) {
            var17.close();
         }

         var1.count6 = var2;
         var1.count7 = var3;
         var1.value3 = var4;
      }
   }

   private void composite(
      RenderTarget var1,
      RenderTarget var2,
      RenderTarget var3,
      RenderTarget var4,
      Hands var5,
      boolean var6,
      boolean var7,
      RenderPipeline var8,
      CommandEncoder var9
   ) {
      float var10 = var6 ? var5.getYarkost() : 0.0F;
      int var11 = var5.getGlowColor();
      int var12 = var5.getColor();
      int var13 = var5.getOutlineColor();
      float var14 = var7 ? var5.getOutlineThickness() : 0.0F;
      GpuBuffer var15 = var7 ? this.buffer5 : this.buffer4;
      GpuBuffer var16 = this.ensureBuffer(var15, 80, var7 ? HANDSOUTLINEDATA : HANDSGLOWDATA);
      HandsCompositor.HandsCompositorCache var17 = var7 ? this.handsCompositorCache2 : this.handsCompositorCache;
      if (var16 != var15 || !var17.matchesState(var10, var11, var12, var13, var2.width, var2.height, var14, var7)) {
         MemoryStack var18 = MemoryStack.stackPush();

         try {
            Std140Builder var19 = Std140Builder.onStack(var18, 80).putVec4(var10, var5.isAutoColorUnder() ? 1.0F : 0.0F, 0.0F, 0.0F);
            putColor(var19, var11);
            putColor(var19, var12);
            putColor(var19, var13);
            ByteBuffer var20 = var19.putVec4(var2.width, var2.height, var14, var7 ? 1.0F : 0.0F).get();
            var9.writeToBuffer(var16.slice(), var20);
         } catch (Throwable var23) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var22) {
                  var23.addSuppressed(var22);
               }
            }

            throw var23;
         }

         if (var18 != null) {
            var18.close();
         }

         var17.setParams(var10, var11, var12, var13, var2.width, var2.height, var14, var7);
      }

      if (var7) {
         this.buffer5 = var16;
      } else {
         this.buffer4 = var16;
      }

      RenderPass var25 = var9.createRenderPass(() -> var6 && var7 ? HANDSGLOWOUTLINE : (var7 ? HANDSOUTLINE : HANDSOUTERGLOW), var4.getColorTextureView(), Optional.empty());

      try {
         var25.setPipeline(var8);
         var25.bindTexture(BLOOMSAMPLER10, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var25.bindTexture(HANDMASKSAMPLER10, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         if (var7) {
            var25.bindTexture(HANDSAMPLER10, var3.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         }

         var25.setUniform(HANDSGLOW4, var16);
         var25.draw(3, 1, 0, 0);
      } catch (Throwable var24) {
         if (var25 != null) {
            try {
               var25.close();
            } catch (Throwable var21) {
               var24.addSuppressed(var21);
            }
         }

         throw var24;
      }

      if (var25 != null) {
         var25.close();
      }
   }

   private void composite(RenderTarget var1, RenderTarget var2, CommandEncoder var3) {
      RenderPass var4 = var3.createRenderPass(() -> HANDSITEMCOLOR, var2.getColorTextureView(), Optional.empty());

      try {
         var4.setPipeline(this.pipeline13);
         var4.bindTexture(HANDSAMPLER9, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var4.bindTexture(HANDMASKSAMPLER9, this.renderTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var4.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   private HandsCompositor() {
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_NOTHING)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_COMPOSITE3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_NOTHING_COMPOSITE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withWriteFlags(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HANDSDATA2, UniformType.UNIFORM_BUFFER)
         .withSampler(HANDSAMPLER2)
         .withSampler(HANDMASKSAMPLER2)
         .withSampler(BLOOMSAMPLER2)
         .build2();
      this.pipeline3 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_MASK)
         .withVertexFormat(GpuFormat.R8_UNORM)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_MASK2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(HANDSAMPLER3)
         .withSampler(HANDDEPTHSAMPLER2)
         .build2();
      this.pipeline4 = createPipeline(HANDS_DOWNSAMPLE, false, false);
      this.pipeline5 = createPipeline(HANDS_DOWNSAMPLE2, true, false);
      this.pipeline6 = createPipeline(HANDS_UPSAMPLE, true, false);
      this.pipeline7 = createPipeline(HANDS_GAUSSIAN, false, true);
      this.pipeline8 = createPipeline(HANDS_GAUSSIAN2, true, true);
      this.pipeline9 = createPipeline(HANDS_SUPPORT, true, false);
      this.pipeline10 = createPipeline(HANDS_DOWNSAMPLE3, GpuFormat.RGBA16_FLOAT, false);
      this.pipeline11 = createPipeline(HANDS_UPSAMPLE2, GpuFormat.RGBA16_FLOAT, false);
      this.pipeline12 = createPipeline(HANDS_GAUSSIAN3, GpuFormat.RGBA16_FLOAT, true);
      this.pipeline13 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_ITEM)
         .withVertexFormat(GpuFormat.RGBA16_FLOAT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_ITEM_COLOR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(HANDSAMPLER4)
         .withSampler(HANDMASKSAMPLER3)
         .build2();
      this.pipeline14 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_OUTER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN4))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_OUTER_GLOW))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HANDSGLOW, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER3)
         .withSampler(HANDMASKSAMPLER4)
         .build2();
      this.pipeline15 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_OUTLINE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN5))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_OUTLINE))
         .withSampler(HANDSAMPLER5)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HANDSGLOW2, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER4)
         .withSampler(HANDMASKSAMPLER5)
         .build2();
      this.pipeline16 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_GLOW)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN6))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_GLOW_OUTLINE))
         .withSampler(HANDSAMPLER6)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HANDSGLOW3, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER5)
         .withSampler(HANDMASKSAMPLER6)
         .build2();
      this.pipeline17 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN7))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_DISPLACE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILDISPLACE, UniformType.UNIFORM_BUFFER)
         .withSampler(TRAILSAMPLER)
         .build2();
      this.pipeline18 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN8))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_ENERGY))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILDISPLACE2, UniformType.UNIFORM_BUFFER)
         .withSampler(TRAILSAMPLER2)
         .build2();
      this.pipeline19 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL3)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN9))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_FLAME))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILFLAME, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER6)
         .build2();
      this.pipeline20 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL4)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN10))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_ENERGY2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILENERGY, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER7)
         .build2();
      this.pipeline21 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL5)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN11))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_RIBBON))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILDISPLACE3, UniformType.UNIFORM_BUFFER)
         .withSampler(TRAILSAMPLER3)
         .build2();
      this.pipeline22 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL6)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN12))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_RIBBON2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILRIBBON, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER8)
         .build2();
      this.pipeline23 = PipelineBuilder.create()
         .withLocation(DIMASIK_HANDS_TRAIL7)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN13))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HANDS_TRAIL_BLIT))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(TRAILSAMPLER4)
         .build2();
      this.handsCompositeTarget = new HandsCompositor.HandsCompositeTarget(HANDS_BLOOM, true);
      this.handsCompositeTarget2 = new HandsCompositor.HandsCompositeTarget(HANDS_ITEM_BLOOM, GpuFormat.RGBA16_FLOAT);
      this.handsCompositeTarget3 = new HandsCompositor.HandsCompositeTarget(HANDS_MIRROR, false);
      this.count9 = -1;
      this.handsCompositorCache = new HandsCompositor.HandsCompositorCache();
      this.handsCompositorCache2 = new HandsCompositor.HandsCompositorCache();
   }

   private RenderTarget compositeHands(RenderTarget var1, Hands var2, int var3, float var4, boolean var5, CommandEncoder var6) {
      return this.buildChain(this.renderTarget2, var2.isAutoColorUnder() ? this.handsCompositeTarget2 : this.handsCompositeTarget, var3, var4, var5, var2.isAutoColorUnder() ? var1 : null, var6);
   }

   private GpuBuffer ensureBuffer(GpuBuffer var1, int var2, String var3) {
      return var1 != null && !var1.isClosed() ? var1 : RenderSystem.getDevice().createBuffer(() -> var3, 136, var2);
   }

   private void renderGlow(CommandEncoder var1, RenderTarget var2, Hands var3, float var4, float var5) {
      float var6 = var3.getYarkost() * var3.getStripBrightness() * this.value5;
      if (!(var6 <= TEXT_39)) {
         MemoryStack var7 = MemoryStack.stackPush();

         try {
            Std140Builder var8 = Std140Builder.onStack(var7, 64)
               .putVec4(var6, var5, var4, var3.getRibbonWidth())
               .putVec4(var3.getRibbonBend(), (float)var2.width / Math.max(1, var2.height), var3.isAutoColorUnder() ? 1.0F : 0.0F, 0.0F);
            putColor(var8, var3.getGlowColor());
            putColor(var8, var3.getColor());
            this.buffer9 = this.ensureBuffer(this.buffer9, 64, HANDSTRAILRIBBONDATA);
            var1.writeToBuffer(this.buffer9.slice(), var8.get());
            RenderPass var9 = var1.createRenderPass(() -> HANDSTRAILRIBBON, this.textureTarget2.getColorTextureView(), Optional.empty());

            try {
               var9.setPipeline(this.pipeline22);
               var9.bindTexture(BLOOMSAMPLER13, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var9.setUniform(TRAILRIBBON2, this.buffer9);
               var9.draw(3, 1, 0, 0);
            } catch (Throwable var14) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var13) {
                     var14.addSuppressed(var13);
                  }
               }

               throw var14;
            }

            if (var9 != null) {
               var9.close();
            }
         } catch (Throwable var15) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var12) {
                  var15.addSuppressed(var12);
               }
            }

            throw var15;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private static final class HandsRenderTarget extends RenderTarget {
      public HandsRenderTarget(String var1, int var2, int var3) {
         super(var1, false, GpuFormat.R8_UNORM);
         this.resize(var2, var3);
      }

      public void createBuffers(int var1, int var2) {
         RenderSystem.assertOnRenderThread();
         GpuDevice var3 = RenderSystem.getDevice();
         int var4 = var3.getDeviceInfo().limits().maxTextureSize();
         if (var1 > 0 && var2 > 0 && var1 <= var4 && var2 <= var4) {
            this.width = var1;
            this.height = var2;
            this.colorTexture = var3.createTexture(() -> this.label + "", 13, GpuFormat.R8_UNORM, var1, var2, 1, 1);
            this.colorTextureView = var3.createTextureView(this.colorTexture);
         } else {
            throw new IllegalArgumentException("" + var1 + var2);
         }
      }
   }

   private static final class HandsCompositorCache {
      public float value = Float.NaN;
      public int count;
      public int count2;
      public int count3;
      public int count4 = -1;
      public int count5 = -1;
      public float value2 = Float.NaN;
      public boolean enabled;

      public void setParams(float var1, int var2, int var3, int var4, int var5, int var6, float var7, boolean var8) {
         this.value = var1;
         this.count = var2;
         this.count2 = var3;
         this.count3 = var4;
         this.count4 = var5;
         this.count5 = var6;
         this.value2 = var7;
         this.enabled = var8;
      }

      public void reset() {
         this.value = Float.NaN;
         this.count4 = -1;
         this.count5 = -1;
         this.value2 = Float.NaN;
      }

      public boolean matchesState(float var1, int var2, int var3, int var4, int var5, int var6, float var7, boolean var8) {
         return Float.compare(this.value, var1) == 0
            && this.count == var2
            && this.count2 == var3
            && this.count3 == var4
            && this.count4 == var5
            && this.count5 == var6
            && Float.compare(this.value2, var7) == 0
            && this.enabled == var8;
      }

      public HandsCompositorCache() {
      }
   }

   private static final class HandsCompositeTarget {
      public final String text;
      public final boolean enabled2;
      public final GpuFormat gpuFormat;
      public final List<RenderTarget> renderTargetList = new ArrayList<>(2);
      public RenderTarget renderTarget;
      public GpuBuffer buffer;
      public GpuBuffer buffer2;
      public int count6;
      public int count7;
      public float value3 = Float.NaN;

      public HandsCompositeTarget(String var1, boolean var2) {
         this(var1, var2 ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM);
      }

      public HandsCompositeTarget(String var1, GpuFormat var2) {
         this.text = var1;
         this.gpuFormat = var2;
         this.enabled2 = var2 == GpuFormat.R8_UNORM;
      }
   }
}
