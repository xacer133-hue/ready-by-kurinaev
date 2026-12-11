package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class ItemStackRenderer implements MinecraftAccess, GuiRenderable {
   private final SubmitNodeStorage submitNodeStorage = new SubmitNodeStorage();
   private static final int TEXT_1 = 256;
   private static final int TEXT_2 = 600;
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private final ProjectionBuffer projectionBuffer;
   private final Map<ItemStackRenderer.ItemRenderKey, ItemStackRenderer.ItemStackRenderTargets> map;
   private int count7;
   private static final String DIMASIK_ITEM_STACK = "dimasik/item_stack";
   private static final String TEXTURE = "texture";
   private static final String TEXTURE2 = "texture";
   private static final String FORMS = "Forms";
   private static final String COLORS = "Colors";
   private static final String SCISSORS = "Scissors";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_ITEM_PROJECTION = "dimasik item projection";
   private static final float TEXT_3 = -1000.0F;
   private static final float TEXT_4 = 1000.0F;
   private static final float TEXT_5 = 0.004F;
   private static final float TEXT_6 = 0.004F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 10.0F;
   private static final float TEXT_10 = 0.004F;
   private static final float value3 = 1.0E-4F;
   private static final float TEXT_11 = 16.0F;
   private static final float value4 = 1.0E-4F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 8.0F;
   private static final float TEXT_15 = 8.0F;
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = -8.0F;
   private static final float TEXT_20 = -8.0F;
   private static final double TEXT_21 = 16.0;
   private static final double TEXT_22 = 16.0;
   private static final double TEXT_23 = 16.0;
   private static final double TEXT_24 = 16.0;
   private static final double TEXT_25 = 16.0;
   private static final double TEXT_26 = 16.0;
   private static final double TEXT_27 = 16.0;
   private static final double TEXT_28 = 16.0;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 8.0F;
   private static final float TEXT_31 = 16.0F;
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_33 = 10.0F;
   private static final float TEXT_34 = 10.0F;
   private static final int TEXT_35 = 15728880;
   private static final float TEXT_36 = -1.0F;
   private static final float TEXT_37 = 0.001F;
   private static final String SAMPLER02 = "Sampler0";
   private static final float TEXT_38 = 255.0F;
   private static final String FORMS2 = "Forms";
   private static final String COLORS2 = "Colors";
   private static final String SCISSORS2 = "Scissors";
   private static final int count8 = Integer.MAX_VALUE;
   private static final String ITEMSTACKPASS = "itemStackPass";
   private static final String DIMASIK_ITEM_DEPTH = "dimasik item depth";
   private static final String DIMASIK_ITEM = "dimasik item";

   public void clear() {
      for (ItemStackRenderer.ItemStackRenderTargets var2 : this.map.values()) {
         this.closeTargets(var2);
      }

      this.map.clear();
   }

   private ItemStackRenderer.ItemStackRenderTargets renderItem(ItemStack var1, int var2) {
      return this.renderItem(var1, var2, ItemDisplayContext.GUI, 0, 0, 0);
   }

   private void releaseOldest() {
      ItemStackRenderer.ItemRenderKey var1 = null;
      int var2 = count8;

      for (Entry var4 : this.map.entrySet()) {
         if (((ItemStackRenderer.ItemStackRenderTargets)var4.getValue()).count6 < var2) {
            var2 = ((ItemStackRenderer.ItemStackRenderTargets)var4.getValue()).count6;
            var1 = (ItemStackRenderer.ItemRenderKey)var4.getKey();
         }
      }

      if (var1 != null) {
         this.closeTargets(this.map.remove(var1));
      }
   }

   public void renderItem(ItemStack var1, float var2, float var3, float var4, float var5) {
      if (!var1.isEmpty() && !(var4 <= 0.0F) && !(var5 <= 0.0F) && !(RenderContext.getValue() <= TEXT_10) && !this.isVisible(var2, var3, var4, var5)) {
         TrackingItemStackRenderState var6 = new TrackingItemStackRenderState();
         mc.getItemModelResolver().updateForTopItem(var6, var1, ItemDisplayContext.GUI, mc.level, mc.player, 0);
         if (!var6.isEmpty()) {
            AABB var7 = var6.getModelBoundingBox();
            float var8 = Math.max(value3, (float)var7.getXsize() * TEXT_11);
            float var9 = Math.max(value4, (float)var7.getYsize() * TEXT_12);
            float var10 = Math.min(var4 / var8, var5 / var9);
            if (Float.isFinite(var10)) {
               int var11 = Math.clamp(Mth.ceil(var10), 1, 8);
               ItemStackRenderer.ItemStackRenderTargets var12 = this.getRenderTargets(var6, var11, ItemDisplayContext.GUI, 0, 0, 0, true);
               if (var12 != null) {
                  float var13 = TEXT_13 + (float)(var7.minX + var7.maxX) * TEXT_14;
                  float var14 = TEXT_15 - (float)(var7.minY + var7.maxY) * TEXT_16;
                  this.renderItem(
                     var12,
                     var2 + var4 * TEXT_17 + (var12.value - var13) * var10,
                     var3 + var5 * TEXT_18 + (var12.value2 - var14) * var10,
                     var12.count3 * var10,
                     var12.count4 * var10,
                     var10,
                     var11
                  );
               }
            }
         }
      }
   }

   private ItemStackRenderer.ItemStackRenderTargets renderItem(ItemStack var1, int var2, ItemDisplayContext var3, int var4, int var5, int var6) {
      TrackingItemStackRenderState var7 = new TrackingItemStackRenderState();
      mc.getItemModelResolver().updateForTopItem(var7, var1, var3, mc.level, mc.player, 0);
      return var7.isEmpty() ? null : this.getRenderTargets(var7, var2, var3, var4, var5, var6, false);
   }

   public GpuTextureView renderIcon(ItemStack var1, float var2) {
      if (!var1.isEmpty() && !(var2 <= 0.0F)) {
         ItemStackRenderer.ItemStackRenderTargets var3 = this.renderItem(var1, Math.clamp(Mth.ceil(var2), 1, 8));
         return var3 == null ? null : var3.textureView;
      } else {
         return null;
      }
   }

   public void render(ItemStack var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!var1.isEmpty() && !(var4 <= 0.0F) && !(RenderContext.getValue() <= TEXT_6)) {
         int var8 = Math.clamp(Mth.ceil(var4), 1, 8);
         ItemStackRenderer.ItemStackRenderTargets var9 = this.renderItem(
            var1, var8, ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, Math.round(var5 * TEXT_7), Math.round(var6 * TEXT_8), Math.round(var7 * TEXT_9)
         );
         if (var9 != null) {
            this.renderItem(var9, var2 + var9.value * var4, var3 + var9.value2 * var4, var9.count3 * var4, var9.count4 * var4, var4, var8);
         }
      }
   }

   private void closeTargets(ItemStackRenderer.ItemStackRenderTargets var1) {
      if (var1 != null) {
         if (var1.textureView != null) {
            var1.textureView.close();
         }

         if (var1.texture != null) {
            var1.texture.close();
         }

         if (var1.textureView2 != null) {
            var1.textureView2.close();
         }

         if (var1.texture2 != null) {
            var1.texture2.close();
         }

         var1.texture = null;
         var1.textureView = null;
         var1.texture2 = null;
         var1.textureView2 = null;
      }
   }

   public ItemStackRenderer() {
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_ITEM_STACK)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TEXTURE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TEXTURE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(FORMS, UniformType.UNIFORM_BUFFER)
         .withUniform(COLORS, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSORS, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withSampler(SAMPLER0)
         .build2();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
      this.projectionBuffer = new ProjectionBuffer(DIMASIK_ITEM_PROJECTION, TEXT_3, TEXT_4, true);
      this.map = new HashMap<>();
   }

   private ItemStackRenderer.ItemStackRenderTargets getRenderTargets(
      TrackingItemStackRenderState var1, int var2, ItemDisplayContext var3, int var4, int var5, int var6, boolean var7
   ) {
      ItemStackRenderer.ItemRenderKey var8 = new ItemStackRenderer.ItemRenderKey(var1.getModelIdentity(), var2, var3, var4, var5, var6, var7);
      ItemStackRenderer.ItemStackRenderTargets var9 = this.map.get(var8);
      if (var9 == null || var9.enabled && var9.count5 != this.count7) {
         var9 = this.buildTargets(var1, var9, var8, var2);
      }

      if (var9 == null) {
         return null;
      }

      var9.count6 = this.count7;
      return var9;
   }

   private void renderItem(ItemStackRenderer.ItemStackRenderTargets var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (!this.isVisible(var2, var3, var4, var5)) {
         BufferBuilderPool var8 = BufferBuilderPool.getPooledBufferBuilder();
         BufferBuilder var9 = var8.createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
         float var10 = 2.0F / mc.getWindow().getScreenWidth() * var4;
         float var11 = 2.0F / mc.getWindow().getScreenHeight() * var5;
         float var12 = TEXT_36 + var2 * 2.0F / mc.getWindow().getScreenWidth();
         float var13 = 1.0F - var3 * 2.0F / mc.getWindow().getScreenHeight() - var11;
         var9.addVertex(RenderContext.getMatrix(), var12, var13, 0.0F).setUv(0.0F, 0.0F);
         var9.addVertex(RenderContext.getMatrix(), var12 + var10, var13, 0.0F).setUv(1.0F, 0.0F);
         var9.addVertex(RenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F).setUv(1.0F, 1.0F);
         var9.addVertex(RenderContext.getMatrix(), var12, var13 + var11, 0.0F).setUv(0.0F, 1.0F);
         RenderPass var14 = this.encoder.createRenderPass(() -> ITEMSTACKPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var14);
         boolean var15 = Math.abs(var6 - var7) < TEXT_37;
         var14.bindTexture(SAMPLER02, var1.textureView, RenderSystem.getSamplerCache().getClampToEdge(var15 ? FilterMode.NEAREST : FilterMode.LINEAR));
         MemoryStack var19 = MemoryStack.stackPush();

         try {
            ByteBuffer var20 = Std140Builder.onStack(var19, 32).putVec4(new Vector4f(0.0F)).putVec2(var5, var4).putFloat(0.0F).get();
            float var21 = RenderContext.getValue() / TEXT_38;
            Vector4f var22 = new Vector4f(var21, var21, var21, var21);
            ByteBuffer var23 = Std140Builder.onStack(var19, 64).putVec4(var22).putVec4(var22).putVec4(var22).putVec4(var22).get();
            GpuBufferSlice var16 = this.uploadQuad(new Vector4f(var2, var3, var4, var5), var19);
            GpuBufferSlice var17 = GpuBufferSlices.uploadUniformBuffer(var20);
            GpuBufferSlice var18 = GpuBufferSlices.uploadUniformBuffer(var23);
            var14.setUniform(FORMS2, var17);
            var14.setUniform(COLORS2, var18);
            var14.setUniform(SCISSORS2, var16);
         } catch (Throwable var25) {
            if (var19 != null) {
               try {
                  var19.close();
               } catch (Throwable var24) {
                  var25.addSuppressed(var24);
               }
            }

            throw var25;
         }

         if (var19 != null) {
            var19.close();
         }

         this.drawMesh(var9, var14, this.pipeline);
      }
   }

   private ItemStackRenderer.ItemStackRenderTargets buildTargets(
      TrackingItemStackRenderState var1, ItemStackRenderer.ItemStackRenderTargets var2, ItemStackRenderer.ItemRenderKey var3, int var4
   ) {
      float var5 = 0.0F;
      float var6 = 0.0F;
      int var7 = 16;
      int var8 = 16;
      if (var3.context() == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND) {
         var5 = TEXT_19;
         var6 = TEXT_20;
         var7 = 32;
         var8 = 32;
      }

      AABB var9 = var1.getModelBoundingBox();
      int var10 = Mth.ceil(var9.getXsize() * TEXT_21);
      int var11 = Mth.ceil(var9.getYsize() * TEXT_22);
      if (var3.fitted()) {
         int var12 = Mth.floor((float)(var9.minX * TEXT_23));
         int var13 = Mth.ceil((float)(var9.maxY * TEXT_24));
         var5 = var12 + 8;
         var6 = 8 - var13;
         var7 = Math.max(1, Mth.ceil((float)(var9.maxX * TEXT_25)) - var12);
         var8 = Math.max(1, var13 - Mth.floor((float)(var9.minY * TEXT_26)));
      } else if (var3.context() == ItemDisplayContext.GUI && (var10 > 16 || var11 > 16)) {
         int var23 = Mth.floor((float)(var9.minX * TEXT_27));
         int var25 = Mth.floor((float)(var9.maxY * TEXT_28));
         var5 = var23 + 8;
         var6 = 8 - var25;
         var7 = var10;
         var8 = var11;
      }

      int var24 = var7 * var4;
      int var26 = var8 * var4;
      if (var2 != null && (var2.count != var24 || var2.count2 != var26)) {
         this.map.remove(var3);
         this.closeTargets(var2);
         var2 = null;
      }

      ItemStackRenderer.ItemStackRenderTargets var14 = var2 != null ? var2 : new ItemStackRenderer.ItemStackRenderTargets();
      if (var14.texture == null) {
         GpuDevice var15 = RenderSystem.getDevice();
         var14.texture = var15.createTexture(() -> DIMASIK_ITEM, 13, GpuFormat.RGBA8_UNORM, var24, var26, 1, 1);
         var14.textureView = var15.createTextureView(var14.texture);
         var14.texture2 = var15.createTexture(() -> DIMASIK_ITEM_DEPTH, 9, GpuFormat.D32_FLOAT, var24, var26, 1, 1);
         var14.textureView2 = var15.createTextureView(var14.texture2);
      }

      var14.count = var24;
      var14.count2 = var26;
      var14.value = var5;
      var14.value2 = var6;
      var14.count3 = var7;
      var14.count4 = var8;
      var14.enabled = var1.isAnimated();
      var14.count5 = this.count7;
      this.encoder.clearColorAndDepthTextures(var14.texture, new Vector4f(0.0F), var14.texture2, 0.0);
      GeometryBatch.GeometryBatchImpl var27 = GeometryBatch.getImpl();
      var27.flush();
      GpuTextureView var16 = RenderSystem.outputColorTextureOverride;
      GpuTextureView var17 = RenderSystem.outputDepthTextureOverride;
      RenderSystem.outputColorTextureOverride = var14.textureView;
      RenderSystem.outputDepthTextureOverride = var14.textureView2;
      RenderSystem.backupProjectionMatrix();

      try {
         RenderSystem.setProjectionMatrix(this.projectionBuffer.updateOrtho(var24, var26), ProjectionType.ORTHOGRAPHIC);
         mc.gameRenderer
            .lighting()
            .setupFor(var1.usesBlockLight() ? com.mojang.blaze3d.platform.Lighting.Entry.ITEMS_3D : com.mojang.blaze3d.platform.Lighting.Entry.ITEMS_FLAT);
         PoseStack var18 = new PoseStack();
         var18.translate((TEXT_29 - var5) * var4, (TEXT_30 - var6) * var4, 0.0F);
         float var19 = TEXT_31 * var4;
         var18.scale(var19, -var19, var19);
         var18.mulPose(Axis.YP.rotationDegrees(var3.yaw() / TEXT_32));
         var18.mulPose(Axis.ZP.rotationDegrees(var3.roll() / TEXT_33));
         var18.mulPose(Axis.XP.rotationDegrees(var3.pitch() / TEXT_34));
         var1.submit(var18, this.submitNodeStorage, TEXT_35, OverlayTexture.NO_OVERLAY, 0);
         mc.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.submitNodeStorage);
         var27.flush();
      } finally {
         RenderSystem.outputColorTextureOverride = var16;
         RenderSystem.outputDepthTextureOverride = var17;
         RenderSystem.restoreProjectionMatrix();
      }

      if (var2 == null) {
         if (this.map.size() >= 256) {
            this.releaseOldest();
         }

         this.map.put(var3, var14);
      }

      return var14;
   }

   public void tick() {
      this.count7++;
      if (this.count7 % 120 == 0) {
         Iterator var1 = this.map.entrySet().iterator();

         while (var1.hasNext()) {
            ItemStackRenderer.ItemStackRenderTargets var2 = (ItemStackRenderer.ItemStackRenderTargets)((Entry)var1.next()).getValue();
            if (this.count7 - var2.count6 > 600) {
               this.closeTargets(var2);
               var1.remove();
            }
         }
      }
   }

   public void renderStack(ItemStack var1, float var2, float var3, float var4) {
      if (!var1.isEmpty() && !(var4 <= 0.0F) && !(RenderContext.getValue() <= TEXT_5)) {
         int var5 = Math.clamp(Mth.ceil(var4), 1, 8);
         ItemStackRenderer.ItemStackRenderTargets var6 = this.renderItem(var1, var5);
         if (var6 != null) {
            if (!this.isVisible(var2 + var6.value * var4, var3 + var6.value2 * var4, var6.count3 * var4, var6.count4 * var4)) {
               this.renderItem(var6, var2 + var6.value * var4, var3 + var6.value2 * var4, var6.count3 * var4, var6.count4 * var4, var4, var5);
            }
         }
      }
   }

   private static final class ItemStackRenderTargets {
      public GpuTexture texture;
      public GpuTextureView textureView;
      public GpuTexture texture2;
      public GpuTextureView textureView2;
      public int count;
      public int count2;
      public float value;
      public float value2;
      public int count3;
      public int count4;
      public boolean enabled;
      public int count5;
      public int count6;

      public ItemStackRenderTargets() {
      }
   }

   private record ItemRenderKey(Object modelKey, int texScale, ItemDisplayContext context, int pitch, int yaw, int roll, boolean fitted) {
   }
}
