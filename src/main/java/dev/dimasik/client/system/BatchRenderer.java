package dev.dimasik.client.system;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class BatchRenderer implements MinecraftAccess, GuiRenderable {
   private final Map<OutgoingPacket, Integer> map = new HashMap<>();
   private final VertexFormat vertexFormat;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private RenderPipeline pipeline3;
   private final DynamicAtlas dynamicAtlas;
   private final BatchedItemAtlas batchedItemAtlas;
   private final Supplier<TextureTarget> supplier;
   private final RenderTarget renderTarget;
   private final List<GpuTextureView> textureViewList;
   private final List<FilterMode> filterModeList;
   private int count;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private GpuTextureView textureView;
   private final BufferBuilderPool bufferBuilderPool;
   private BufferBuilder buffer;
   private static final String POSITION = "Position";
   private static final String COLOR = "Color";
   private static final String UV0 = "UV0";
   private static final String UV1 = "UV1";
   private static final String UV2 = "UV2";
   private static final String DIMASIK_BATCH = "dimasik/batch";
   private static final String DIMASIK_BATCH_LIGHTNING = "dimasik/batch_lightning";
   private static final String DIMASIK = "dimasik";
   private static final String BATCHING = "batching";
   private static final int TEXT_1 = 2097152;
   private static final String BATCH = "batch";
   private static final String BATCH2 = "batch";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER1 = "Sampler1";
   private static final String SAMPLER2 = "Sampler2";
   private static final String SAMPLER3 = "Sampler3";
   private static final String SAMPLER4 = "Sampler4";
   private static final String SAMPLER5 = "Sampler5";
   private static final String SAMPLER6 = "Sampler6";
   private static final String SAMPLER10 = "Sampler10";
   private static final String SAMPLER11 = "Sampler11";
   private static final String SAMPLER12 = "Sampler12";
   private static final String SAMPLER13 = "Sampler13";
   private static final float TEXT_2 = -1.0F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 255.0F;
   private static final float TEXT_6 = 255.0F;
   private static final float TEXT_7 = 32767.0F;
   private static final float TEXT_8 = 32767.0F;
   private static final float TEXT_9 = -1.0F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = 255.0F;
   private static final float TEXT_12 = 255.0F;
   private static final float TEXT_13 = 255.0F;
   private static final float TEXT_14 = 32767.0F;
   private static final float TEXT_15 = 32767.0F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = -1.0F;
   private static final float TEXT_19 = 255.0F;
   private static final float TEXT_20 = 32767.0F;
   private static final float TEXT_21 = 32767.0F;
   private static final float TEXT_22 = 30.0F;
   private static final float TEXT_23 = -1.0F;
   private static final float TEXT_24 = 255.0F;
   private static final float TEXT_25 = 32767.0F;
   private static final float TEXT_26 = 32767.0F;
   private static final float TEXT_27 = 4.0F;
   private static final float TEXT_28 = 20.0F;
   private static final float TEXT_29 = 4.0F;
   private static final float TEXT_30 = 4.0F;
   private static final float TEXT_31 = 4.0F;
   private static final float TEXT_32 = 4.0F;
   private static final String SAMPLER102 = "Sampler10";
   private static final String SAMPLER112 = "Sampler11";
   private static final String SAMPLER122 = "Sampler12";
   private static final String SAMPLER132 = "Sampler13";
   private static final int TEXT_33 = 16777215;
   private static final String BATCHPASS = "batchPass";
   private static final String TEMP = "temp";

   public void batchPackets(OutgoingPacket... var1) {
      if (this.count <= 0) {
         this.count = 1;
         this.enabled3 = false;
         this.map.clear();
         this.batchedItemAtlas.refresh();
         int var7 = 0;

         for (OutgoingPacket var15 : var1) {
            this.map.put(var15, var7++);
         }
      } else {
         this.count++;
         boolean var2 = false;

         for (OutgoingPacket var6 : var1) {
            if (!this.map.containsKey(var6)) {
               var2 = true;
               break;
            }
         }

         if (var2 && (!this.textureViewList.isEmpty() || this.textureView != null)) {
            this.flush(this.getSortedPackets());
         }

         for (OutgoingPacket var14 : var1) {
            this.map.putIfAbsent(var14, this.map.size());
         }
      }
   }

   public void flush2(OutgoingPacket... var1) {
      if (this.count > 0) {
         this.count--;
      }

      if (this.count <= 0) {
         this.flush(this.getSortedPackets());
         this.map.clear();
      }
   }

   private OutgoingPacket[] getSortedPackets() {
      return this.map.entrySet().stream().sorted(Entry.comparingByValue()).map(Entry::getKey).toArray(OutgoingPacket[]::new);
   }

   public void drawTexture(float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, GpuTextureView var7) {
      this.drawTexture(var1, var2, var3, var4, var5, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), var6, var7, false, FilterMode.LINEAR);
   }

   private void drawItemQuad(float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, BatchedItemAtlas.AtlasUvRect var7) {
      float var8 = Minecraft.getInstance().getWindow().getScreenWidth();
      float var9 = Minecraft.getInstance().getWindow().getScreenHeight();
      float var10 = 2.0F * var3 / var8;
      float var11 = 2.0F * var4 / var9;
      float var12 = TEXT_18 + var1 * 2.0F / var8;
      float var13 = 1.0F - var2 * 2.0F / var9 - var11;
      Vector4f var14 = ColorHelper.toVector4f(var6.x);
      Vector4f var15 = ColorHelper.toVector4f(var6.y);
      Vector4f var16 = ColorHelper.toVector4f(var6.z);
      Vector4f var17 = ColorHelper.toVector4f(var6.w);
      float var18 = RenderContext.getValue() / TEXT_19;
      var14.w *= var18;
      var15.w *= var18;
      var16.w *= var18;
      var17.w *= var18;
      int var19 = Math.round(Math.clamp(var3, 0.0F, TEXT_20));
      int var20 = Math.round(Math.clamp(var4, 0.0F, TEXT_21));
      int var21 = this.packColor(var5.x, var5.y);
      int var22 = this.packColor(var5.z, var5.w);
      float var23 = TEXT_22;
      float var24 = var7.getU0();
      float var25 = var7.getU1();
      float var26 = var7.vTop();
      float var27 = var7.vBottom();
      this.buffer
         .addVertex(RenderContext.getMatrix(), var12, var13, 0.0F)
         .setUv(var23 + var24, var23 + var27)
         .setColor(var14.x, var14.y, var14.z, var14.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.buffer
         .addVertex(RenderContext.getMatrix(), var12 + var10, var13, 0.0F)
         .setUv(var23 + var25, var23 + var27)
         .setColor(var15.x, var15.y, var15.z, var15.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.buffer
         .addVertex(RenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
         .setUv(var23 + var25, var23 + var26)
         .setColor(var16.x, var16.y, var16.z, var16.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.buffer
         .addVertex(RenderContext.getMatrix(), var12, var13 + var11, 0.0F)
         .setUv(var23 + var24, var23 + var26)
         .setColor(var17.x, var17.y, var17.z, var17.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
   }

   public void drawTexture2(float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, GpuTextureView var8) {
      this.drawTexture(var1, var2, var3, var4, var5, var6, var7, var8, true, FilterMode.LINEAR);
   }

   public void drawTexture(float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, GpuTextureView var8) {
      this.drawTexture(var1, var2, var3, var4, var5, var6, var7, var8, true, FilterMode.NEAREST);
   }

   public void setPipeline(boolean var1) {
      RenderPipeline var2 = var1 ? this.pipeline2 : this.pipeline;
      if (this.pipeline3 != var2) {
         if (this.buffer.vertices > 0) {
            this.flush(this.getSortedPackets());
         }

         this.pipeline3 = var2;
      }
   }

   public void drawItem2(
      float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, ItemStack var7, BatchedItemAtlas.BatchedItemEntry var8
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && (var6.x | var6.y | var6.z | var6.w) >>> 24 != 0) {
         BatchedItemAtlas.AtlasUvRect var9 = this.batchedItemAtlas.getUvRect(var7, var8);
         if (var9 != null) {
            this.drawItemQuad(var1, var2, var3, var4, var5, var6, var9);
         }
      }
   }

   public void drawItem4(float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, ItemStack var7) {
      this.drawItem(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public void drawText(OutgoingPacket var1, String var2, float var3, float var4, int var5, int var6) {
      Integer var7 = this.map.get(var1);
      if (var7 != null) {
         var1.getBitmapFont().drawText(this.buffer, var2, var5, var1.getBitmapFont().getMsdfMetrics().getRange(), var7, 0.0F, var3, var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5, var6);
      }
   }

   public void drawItem(
      float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, ItemStack var7, BatchedItemAtlas.BatchedItemEntry var8
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && (var6.x | var6.y | var6.z | var6.w) >>> 24 != 0) {
         BatchedItemAtlas.AtlasUvRect var9 = var8 == null ? this.batchedItemAtlas.getUvRect(var7) : this.batchedItemAtlas.getUvRect(var7, var8);
         if (var9 != null) {
            GpuTextureView var10 = this.batchedItemAtlas.getTextureView();
            float var11 = TEXT_16 / var10.getWidth(0);
            float var12 = TEXT_17 / var10.getHeight(0);
            Vector4f var13 = new Vector4f(
               var9.getU0() + var11, var9.vTop() - var12, var9.getU1() - var9.getU0() - var11 * 2.0F, var9.vBottom() - var9.vTop() + var12 * 2.0F
            );
            this.drawTexture(var1, var2, var3, var4, var5, var13, var6, var10, true, FilterMode.LINEAR);
         }
      }
   }

   private BufferBuilder getBuffer() {
      return this.bufferBuilderPool.createBuffer(PrimitiveTopology.QUADS, this.vertexFormat);
   }

   public void drawQuad(float var1, float var2, float var3, float var4, float var5, int var6, Vector4f var7, Vector4i var8) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && (var8.x | var8.y | var8.z | var8.w) >>> 24 != 0) {
         this.enabled |= var6 == 9;
         this.enabled2 |= var6 == 11;
         float var9 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var3;
         float var10 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var4;
         float var11 = TEXT_2 + var1 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
         float var12 = 1.0F - var2 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var10;
         Vector4f var13 = ColorHelper.toVector4f(var8.x);
         Vector4f var14 = ColorHelper.toVector4f(var8.y);
         Vector4f var15 = ColorHelper.toVector4f(var8.z);
         Vector4f var16 = ColorHelper.toVector4f(var8.w);
         var13.w = var13.w * (RenderContext.getValue() / TEXT_3);
         var14.w = var14.w * (RenderContext.getValue() / TEXT_4);
         var15.w = var15.w * (RenderContext.getValue() / TEXT_5);
         var16.w = var16.w * (RenderContext.getValue() / TEXT_6);
         int var17 = Math.round(Math.clamp(var3, 0.0F, TEXT_7));
         int var18 = Math.round(Math.clamp(var4, 0.0F, TEXT_8));
         int var19 = this.packColor(var7.x, var7.y);
         int var20 = this.packColor(var7.z, var7.w);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var11, var12, 0.0F)
            .setUv(var5, var6)
            .setColor(var13.x, var13.y, var13.z, var13.w)
            .setUv1(var19, var20)
            .setUv2(var18, var17);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var11 + var9, var12, 0.0F)
            .setUv(var5, var6)
            .setColor(var14.x, var14.y, var14.z, var14.w)
            .setUv1(var19, var20)
            .setUv2(var18, var17);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var11 + var9, var12 + var10, 0.0F)
            .setUv(var5, var6)
            .setColor(var15.x, var15.y, var15.z, var15.w)
            .setUv1(var19, var20)
            .setUv2(var18, var17);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var11, var12 + var10, 0.0F)
            .setUv(var5, var6)
            .setColor(var16.x, var16.y, var16.z, var16.w)
            .setUv1(var19, var20)
            .setUv2(var18, var17);
      }
   }

   private float drawText(
      OutgoingPacket var1, BufferBuilder var2, String var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10
   ) {
      if (var3.isEmpty()) {
         return var4;
      }

      if (Float.isFinite(var9) && Float.isFinite(var10)) {
         var1.getBitmapFont().drawText(var2, var3, var6, var1.getBitmapFont().getMsdfMetrics().getRange(), var7, 0.0F, var4, var5, var8, var9, var10);
      } else {
         var1.getBitmapFont().drawText(var2, var3, var6, var1.getBitmapFont().getMsdfMetrics().getRange(), var7, 0.0F, var4, var5, var8);
      }

      return var4 + var1.getBitmapFont().measureWidth(var3, var6, 0.0F, 1.0F);
   }

   private int packColor(int var1, int var2) {
      return var2 << 24 | var1 & TEXT_33;
   }

   public void drawRect(float var1, float var2, float var3, float var4, float var5, int var6, Vector4f var7, int var8) {
      this.drawQuad(var1, var2, var3, var4, var5, var6, var7, new Vector4i(var8));
   }

   private RenderPipeline buildPipeline(String var1, BlendFunction var2) {
      return PipelineBuilder.create()
         .withLocation(var1)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(BATCH))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BATCH2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .withVertexFormat(this.vertexFormat, PrimitiveTopology.QUADS)
         .withBlend(var2)
         .withSampler(SAMPLER0)
         .withSampler(SAMPLER1)
         .withSampler(SAMPLER2)
         .withSampler(SAMPLER3)
         .withSampler(SAMPLER4)
         .withSampler(SAMPLER5)
         .withSampler(SAMPLER6)
         .withSampler(SAMPLER10)
         .withSampler(SAMPLER11)
         .withSampler(SAMPLER12)
         .withSampler(SAMPLER13)
         .withCull(false)
         .build2();
   }

   private float drawText(
      OutgoingPacket var1, BufferBuilder var2, String var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, float var11
   ) {
      int var12 = var8;
      int var13 = 0;

      for (int var14 = 0; var14 < var3.length() - 1; var14++) {
         if (var3.charAt(var14) == 167) {
            if (var13 < var14) {
               var4 = this.drawText(var1, var2, var3.substring(var13, var14), var4, var5, var6, var7, var12, var10, var11);
            }

            ChatFormatting var15 = ChatFormatting.getByCode(Character.toLowerCase(var3.charAt(var14 + 1)));
            if (var15 != null) {
               if (TextColor.fromLegacyFormat(var15) != null) {
                  Integer var16 = TextColor.fromLegacyFormat(var15).getValue();
                  if (var16 != null) {
                     var12 = this.packColor(var16, var9);
                  }
               } else if (var15 == ChatFormatting.RESET) {
                  var12 = var8;
               }
            }

            var13 = ++var14 + 1;
         }
      }

      if (var13 < var3.length()) {
         var4 = this.drawText(var1, var2, var13 == 0 ? var3 : var3.substring(var13), var4, var5, var6, var7, var12, var10, var11);
      }

      return var4;
   }

   public void flush() {
      try {
         if (this.buffer.vertices > 0) {
            this.flush(this.getSortedPackets());
         }
      } finally {
         this.count = 0;
         this.enabled = false;
         this.enabled2 = false;
         this.enabled3 = false;
         this.map.clear();
         this.textureView = null;
         this.textureViewList.clear();
         this.filterModeList.clear();
         this.pipeline3 = this.pipeline;
         if (this.buffer.vertices > 0) {
            this.resetBuffer();
         }
      }
   }

   private void resetBuffer() {
      MeshData var1 = this.buffer.build();
      if (var1 != null) {
         var1.close();
      }

      this.buffer = this.getBuffer();
   }

   public void drawQuad(float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, Identifier var8) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && (var7.x | var7.y | var7.z | var7.w) >>> 24 != 0) {
         DynamicAtlas.AtlasRegion var9 = this.dynamicAtlas.getRegion(var8);
         if (var9 != null) {
            float var10 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var3;
            float var11 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var4;
            float var12 = TEXT_9 + var1 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
            float var13 = 1.0F - var2 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var11;
            Vector4f var14 = ColorHelper.toVector4f(var7.x);
            Vector4f var15 = ColorHelper.toVector4f(var7.y);
            Vector4f var16 = ColorHelper.toVector4f(var7.z);
            Vector4f var17 = ColorHelper.toVector4f(var7.w);
            var14.w = var14.w * (RenderContext.getValue() / TEXT_10);
            var15.w = var15.w * (RenderContext.getValue() / TEXT_11);
            var16.w = var16.w * (RenderContext.getValue() / TEXT_12);
            var17.w = var17.w * (RenderContext.getValue() / TEXT_13);
            int var18 = Math.round(Math.clamp(var3, 0.0F, TEXT_14));
            int var19 = Math.round(Math.clamp(var4, 0.0F, TEXT_15));
            int var20 = this.packColor(var5.x, var5.y);
            int var21 = this.packColor(var5.z, var5.w);
            float var22 = var9.getU1() - var9.getU0();
            float var23 = var9.getV1() - var9.getV0();
            float var24 = var9.getU0() + var6.x * var22;
            float var25 = var9.getV0() + var6.y * var23;
            float var26 = var24 + var6.z * var22;
            float var27 = var25 + var6.w * var23;
            this.buffer
               .addVertex(RenderContext.getMatrix(), var12, var13, 0.0F)
               .setUv(2.0F + var24, 2.0F + var27)
               .setColor(var14.x, var14.y, var14.z, var14.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.buffer
               .addVertex(RenderContext.getMatrix(), var12 + var10, var13, 0.0F)
               .setUv(2.0F + var26, 2.0F + var27)
               .setColor(var15.x, var15.y, var15.z, var15.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.buffer
               .addVertex(RenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
               .setUv(2.0F + var26, 2.0F + var25)
               .setColor(var16.x, var16.y, var16.z, var16.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.buffer
               .addVertex(RenderContext.getMatrix(), var12, var13 + var11, 0.0F)
               .setUv(2.0F + var24, 2.0F + var25)
               .setColor(var17.x, var17.y, var17.z, var17.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
         }
      }
   }

   public void reset() {
      this.count = 0;
      this.enabled = false;
      this.enabled2 = false;
      this.enabled3 = false;
      this.map.clear();
      this.textureView = null;
      this.textureViewList.clear();
      this.filterModeList.clear();
      this.pipeline3 = this.pipeline;
      if (this.buffer.vertices > 0) {
         this.resetBuffer();
      }
   }

   public void flush(OutgoingPacket... var1) {
      if (this.buffer.vertices > 0) {
         this.batchedItemAtlas.flush();
         this.dynamicAtlas.processQueue(4);
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
         GpuTextureView var3 = this.dynamicAtlas.getDynamicTexture().getTextureView();
         if (this.enabled || this.enabled2) {
            TextureTarget var4 = this.supplier.get();
            if (var4.width != this.renderTarget.width || var4.height != this.renderTarget.height) {
               var4.resize(this.renderTarget.width, this.renderTarget.height);
               this.enabled3 = false;
            }

            if (this.enabled || !this.enabled3) {
               var2.copyTextureToTexture(this.renderTarget.getColorTexture(), var4.getColorTexture(), 0, 0, 0, 0, 0, this.renderTarget.width, this.renderTarget.height);
               this.enabled3 = true;
            }

            var3 = var4.getColorTextureView();
         }

         RenderPass var13 = var2.createRenderPass(() -> BATCHPASS, mc.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var13);
         int var5 = 0;

         for (OutgoingPacket var9 : var1) {
            var13.bindTexture("Sampler" + var5, var9.getBitmapFont().getAbstractTexture().getTextureView(), var9.getBitmapFont().getAbstractTexture().getSampler());
            var5++;
         }

         for (int var14 = 0; var14 < this.textureViewList.size(); var14++) {
            var13.bindTexture("Sampler" + var5, this.textureViewList.get(var14), RenderSystem.getSamplerCache().getClampToEdge(this.filterModeList.get(var14)));
            var5++;
         }

         while (var5 < 7) {
            var13.bindTexture("Sampler" + var5, this.dynamicAtlas.getDynamicTexture().getTextureView(), this.dynamicAtlas.getDynamicTexture().getSampler());
            var5++;
         }

         var13.bindTexture(SAMPLER102, var3, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var13.bindTexture(SAMPLER112, this.dynamicAtlas.getDynamicTexture().getTextureView(), this.dynamicAtlas.getDynamicTexture().getSampler());
         var13.bindTexture(
            SAMPLER122,
            this.textureView == null ? this.dynamicAtlas.getDynamicTexture().getTextureView() : this.textureView,
            RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
         );
         var13.bindTexture(SAMPLER132, this.batchedItemAtlas.getTextureView(), RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST));

         try {
            this.drawMesh(this.buffer, var13, this.pipeline3);
         } finally {
            this.buffer = this.getBuffer();
            this.enabled = false;
            this.enabled2 = false;
            this.textureView = null;
            this.textureViewList.clear();
            this.filterModeList.clear();
         }
      }
   }

   public void drawText(OutgoingPacket var1, Component var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      Integer var9 = this.map.get(var1);
      if (var9 != null) {
         float var10 = var4 + var1.getBitmapFont().getMsdfFontMetrics().getBaselineHeight() * var5;
         float[] var11 = new float[]{var3};
         int var12 = var6 >>> 24;
         float var13 = var3 + var7;
         float var14 = Math.max(var3, var13 - var8);
         var2.visit((var10x, var11x) -> {
            if (!var11x.isEmpty()) {
               int var12x = var10x.getColor() == null ? var6 : this.packColor(var10x.getColor().getValue(), var12);
               var11[0] = this.drawText(var1, this.buffer, var11x, var11[0], var10, var5, var9, var12x, var12, var14, var13);
            }

            return Optional.empty();
         }, Style.EMPTY);
      }
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, float var5, int var6, float var7, int var8) {
      this.drawRect(var1, var2, var3, var4, var5, var6, new Vector4f(var7), var8);
   }

   private void drawTexture(
      float var1, float var2, float var3, float var4, Vector4f var5, Vector4f var6, Vector4i var7, GpuTextureView var8, boolean var9, FilterMode var10
   ) {
      if (var8 != null && !(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && var7.x >>> 24 != 0) {
         int var11 = -1;
         int var12 = Math.max(0, 7 - this.map.size());
         if (var12 > 0) {
            for (int var13 = 0; var13 < this.textureViewList.size(); var13++) {
               if (this.textureViewList.get(var13) == var8) {
                  var11 = this.map.size() + var13;
                  break;
               }
            }

            if (var11 < 0) {
               if (this.textureViewList.size() >= var12) {
                  this.flush(this.getSortedPackets());
               }

               this.textureViewList.add(var8);
               this.filterModeList.add(var10);
               var11 = this.map.size() + this.textureViewList.size() - 1;
            }
         } else {
            if (this.textureView != null && this.textureView != var8) {
               this.flush(this.getSortedPackets());
            }

            this.textureView = var8;
         }

         float var29 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var3;
         float var14 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var4;
         float var15 = TEXT_23 + var1 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
         float var16 = 1.0F - var2 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var14;
         Vector4f var17 = ColorHelper.toVector4f(var7.x);
         var17.w = var17.w * (RenderContext.getValue() / TEXT_24);
         int var18 = Math.round(Math.clamp(var3, 0.0F, TEXT_25));
         int var19 = Math.round(Math.clamp(var4, 0.0F, TEXT_26));
         int var20 = this.packColor(var5.x, var5.y);
         int var21 = this.packColor(var5.z, var5.w);
         float var22 = var11 < 0 ? TEXT_27 : TEXT_28 + var11 * 2.0F;
         float var23 = var6.x;
         float var24 = var6.y;
         float var25 = var23 + var6.z;
         float var26 = var24 + var6.w;
         float var27 = var9 ? var26 : var24;
         float var28 = var9 ? var24 : var26;
         this.buffer
            .addVertex(RenderContext.getMatrix(), var15, var16, 0.0F)
            .setUv(var22 + var23, TEXT_29 + var27)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var15 + var29, var16, 0.0F)
            .setUv(var22 + var25, TEXT_30 + var27)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var15 + var29, var16 + var14, 0.0F)
            .setUv(var22 + var25, TEXT_31 + var28)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.buffer
            .addVertex(RenderContext.getMatrix(), var15, var16 + var14, 0.0F)
            .setUv(var22 + var23, TEXT_32 + var28)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
      }
   }

   private int packColor(float var1, float var2) {
      int var3 = Math.clamp(Math.round(var1), 0, 255);
      int var4 = Math.clamp(Math.round(var2), 0, 255);
      return var3 & 0xFF | (var4 & 0xFF) << 8;
   }

   public BatchRenderer() {
      this.vertexFormat = VertexFormat.builder(0)
         .addAttribute(POSITION, GpuFormat.RGB32_FLOAT)
         .addAttribute(COLOR, GpuFormat.RGBA8_UNORM)
         .addAttribute(UV0, GpuFormat.RG32_FLOAT)
         .addAttribute(UV1, GpuFormat.RG16_SINT)
         .addAttribute(UV2, GpuFormat.RG16_SINT)
         .build();
      this.pipeline = this.buildPipeline(DIMASIK_BATCH, BlendFunction.TRANSLUCENT);
      this.pipeline2 = this.buildPipeline(DIMASIK_BATCH_LIGHTNING, BlendFunction.LIGHTNING);
      this.pipeline3 = this.pipeline;
      this.dynamicAtlas = new DynamicAtlas(Identifier.fromNamespaceAndPath(DIMASIK, BATCHING), 4096);
      this.batchedItemAtlas = new BatchedItemAtlas();
      this.supplier = Suppliers.memoize(() -> new TextureTarget(TEMP, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
      this.renderTarget = mc.gameRenderer.mainRenderTarget();
      this.textureViewList = new ArrayList<>();
      this.filterModeList = new ArrayList<>();
      this.bufferBuilderPool = new BufferBuilderPool(TEXT_1);
      this.buffer = this.bufferBuilderPool.createBuffer(PrimitiveTopology.QUADS, this.vertexFormat);
   }

   public void drawItem(float var1, float var2, float var3, float var4, Vector4f var5, Vector4i var6, ItemStack var7) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(RenderContext.getValue() <= 0.0F) && (var6.x | var6.y | var6.z | var6.w) >>> 24 != 0) {
         BatchedItemAtlas.AtlasUvRect var8 = this.batchedItemAtlas.getUvRect(var7);
         if (var8 != null) {
            this.drawItemQuad(var1, var2, var3, var4, var5, var6, var8);
         }
      }
   }

   public void drawText(OutgoingPacket var1, Component var2, float var3, float var4, int var5, int var6) {
      this.drawText(var1, var2, var3, var4, var5, var6, Float.NaN, Float.NaN);
   }
}
