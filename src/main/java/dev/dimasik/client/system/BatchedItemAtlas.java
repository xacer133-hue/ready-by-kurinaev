package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;

public final class BatchedItemAtlas implements AutoCloseable, MinecraftAccess {
   private final SubmitNodeStorage submitNodeStorage = new SubmitNodeStorage();
   private static final int TEXT_1 = 1024;
   private static final int TEXT_2 = 32;
   private static final int TEXT_3 = 32;
   private static final int TEXT_4 = 1024;
   private static final int TEXT_5 = 512;
   private static final long TEXT_6 = 50000000L;
   private static int count7;
   private final Map<Object, BatchedItemAtlas.AtlasSlot> map = new HashMap<>();
   private final Map<Object, BatchedItemAtlas.BatchedItemDraw> map2 = new LinkedHashMap<>();
   private final Map<BatchedItemAtlas.BatchedItemSlot, BatchedItemAtlas.ItemAtlasEntry> map3;
   private final ProjectionBuffer projectionBuffer;
   private GpuTexture texture;
   private GpuTextureView textureView;
   private GpuTexture texture2;
   private GpuTextureView textureView2;
   private int count8;
   private int count9;
   private int count10;
   private Object object;
   private boolean enabled5;
   private static final float TEXT_7 = 0.75F;
   private static final String DIMASIK_BATCHED_ITEM = "dimasik batched item atlas";
   private static final float TEXT_8 = -1000.0F;
   private static final float TEXT_9 = 1000.0F;
   private static final long TEXT_10 = 50000000L;
   private static final long TEXT_11 = 50000000L;
   private static final float TEXT_12 = 1024.0F;
   private static final float TEXT_13 = 1024.0F;
   private static final float TEXT_14 = 1024.0F;
   private static final float TEXT_15 = 1024.0F;
   private static final float TEXT_16 = 1024.0F;
   private static final float TEXT_17 = 1024.0F;
   private static final float TEXT_18 = 16.0F;
   private static final float TEXT_19 = 16.0F;
   private static final float TEXT_20 = 32.0F;
   private static final float TEXT_21 = -32.0F;
   private static final float TEXT_22 = 32.0F;
   private static final int TEXT_23 = 15728880;
   private static final String DIMASIK_BATCHED_ITEM2 = "Dimasik batched item atlas";
   private static final String DIMASIK_BATCHED_ITEM3 = "Dimasik batched item atlas depth";

   public int size() {
      return this.map.size();
   }

   public void refresh() {
      if (!this.enabled5) {
         if (this.count10 != count7 || this.object != mc.level) {
            this.map.values().forEach(var0 -> var0.enabled3 = false);
            this.map3.values().forEach(var0 -> var0.enabled4 = false);
            this.map.clear();
            this.map3.clear();
            this.map2.clear();
            this.count8 = 0;
            this.count10 = count7;
            this.object = mc.level;
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(this.texture, new Vector4f(0.0F), this.texture2, 0.0);
         }

         this.count9++;
      }
   }

   public boolean hasEntries() {
      return !this.map2.isEmpty();
   }

   public void flush() {
      if (!this.enabled5 && !this.map2.isEmpty()) {
         GeometryBatch.GeometryBatchImpl var1 = GeometryBatch.getImpl();
         var1.flush();
         GpuTextureView var2 = RenderSystem.outputColorTextureOverride;
         GpuTextureView var3 = RenderSystem.outputDepthTextureOverride;
         RenderSystem.backupProjectionMatrix();

         try {
            RenderSystem.outputColorTextureOverride = this.textureView;
            RenderSystem.outputDepthTextureOverride = this.textureView2;
            RenderSystem.setProjectionMatrix(this.projectionBuffer.updateOrtho(TEXT_16, TEXT_17), ProjectionType.ORTHOGRAPHIC);
            PoseStack var4 = new PoseStack();

            for (BatchedItemAtlas.BatchedItemDraw var6 : this.map2.values()) {
               this.renderSlot(var6.state(), var6.entry(), var4, var1);
               var6.entry().count5 = this.count9;
            }
         } finally {
            var1.flush();
            RenderSystem.outputColorTextureOverride = var2;
            RenderSystem.outputDepthTextureOverride = var3;
            RenderSystem.restoreProjectionMatrix();
            RenderSystem.disableScissorForRenderTypeDraws();
            this.map2.clear();
         }
      }
   }

   public static void incrementCount() {
      count7++;
   }

   public GpuTextureView getTextureView() {
      return this.textureView;
   }

   public BatchedItemAtlas.AtlasUvRect getUvRect(ItemStack var1, BatchedItemAtlas.BatchedItemEntry var2) {
      if (!this.enabled5 && var1 != null && !var1.isEmpty()) {
         long var3 = System.nanoTime();
         if (var2.batchedItemAtlas != this
            || var2.itemAtlasEntry == null
            || !var2.itemAtlasEntry.enabled4
            || (var2.enabled || var2.itemStack != var1 || var3 >= var2.itemAtlasEntry.time2) && !ItemStack.matches(var1, var2.itemAtlasEntry.batchedItemSlot.itemStack2)) {
            BatchedItemAtlas.BatchedItemSlot var5 = new BatchedItemAtlas.BatchedItemSlot(var1);
            BatchedItemAtlas.ItemAtlasEntry var6 = this.map3.get(var5);
            if (var6 == null) {
               if (this.map3.size() >= 512) {
                  Iterator var7 = this.map3.values().iterator();
                  ((BatchedItemAtlas.ItemAtlasEntry)var7.next()).enabled4 = false;
                  var7.remove();
               }

               var6 = new BatchedItemAtlas.ItemAtlasEntry(var5);
               this.map3.put(var5, var6);
            }

            var2.batchedItemAtlas = this;
            var2.itemAtlasEntry = var6;
         }

         var2.itemStack = var1;
         BatchedItemAtlas.ItemAtlasEntry var10 = var2.itemAtlasEntry;
         boolean var11 = var2.enabled
            && var10.atlasSlot != null
            && var10.atlasSlot.enabled2
            && var10.atlasSlot.count5 != this.count9
            && var10.atlasSlot.count6 != this.count9;
         if (var3 < var10.time2 && (var10.atlasSlot == null || var10.atlasSlot.enabled3) && !var11) {
            if (var10.atlasSlot != null) {
               var10.atlasSlot.count4 = this.count9;
            }

            return var10.atlasSlot == null ? null : var10.atlasSlot.getAtlasUvRect();
         } else {
            var10.time2 = var3 + TEXT_10;
            this.map3.get(var10.batchedItemSlot);
            TrackingItemStackRenderState var12 = new TrackingItemStackRenderState();
            mc.getItemModelResolver().updateForTopItem(var12, var10.batchedItemSlot.itemStack2, ItemDisplayContext.GUI, mc.level, mc.player, 0);
            if (var12.isEmpty()) {
               var10.atlasSlot = null;
               return null;
            }

            Object var8 = var12.getModelIdentity();
            BatchedItemAtlas.AtlasSlot var9 = this.map.get(var8);
            if (var9 == null) {
               var9 = this.allocateSlot();
               if (var9 != null) {
                  var9.enabled2 = var12.isAnimated();
                  this.map.put(var8, var9);
                  this.putDraw(var8, var12, var9);
               }
            } else if (var9.enabled2 && (var2.enabled || var3 - var9.time >= TEXT_11) && var9.count5 != this.count9 && var9.count6 != this.count9) {
               this.putDraw(var8, var12, var9);
            }

            var10.atlasSlot = var9;
            if (var9 != null) {
               var9.count4 = this.count9;
            }

            return var9 == null ? null : var9.getAtlasUvRect();
         }
      } else {
         return null;
      }
   }

   private void putDraw(Object var1, TrackingItemStackRenderState var2, BatchedItemAtlas.AtlasSlot var3) {
      var3.count6 = this.count9;
      var3.time = System.nanoTime();
      this.map2.put(var1, new BatchedItemAtlas.BatchedItemDraw(var2, var3));
   }

   private BatchedItemAtlas.AtlasSlot allocateSlot() {
      if (this.count8 < 1024) {
         int var10 = this.count8++;
         int var11 = var10 % 32;
         int var13 = var10 / 32;
         int var14 = var11 * 32;
         int var15 = var13 * 32;
         float var6 = var14 / TEXT_12;
         float var7 = (var14 + 32) / TEXT_13;
         float var8 = (1024 - var15) / TEXT_14;
         float var9 = (1024 - var15 - 32) / TEXT_15;
         return new BatchedItemAtlas.AtlasSlot(var14, var15, var6, var8, var7, var9);
      }

      Object var1 = null;
      BatchedItemAtlas.AtlasSlot var2 = null;

      for (Entry var4 : this.map.entrySet()) {
         BatchedItemAtlas.AtlasSlot var5 = (BatchedItemAtlas.AtlasSlot)var4.getValue();
         if (var5.count4 != this.count9 && !this.map2.containsKey(var4.getKey()) && (var2 == null || var5.count4 < var2.count4)) {
            var1 = var4.getKey();
            var2 = var5;
         }
      }

      if (var2 == null) {
         return null;
      }

      this.map.remove(var1);
      var2.enabled3 = false;
      BatchedItemAtlas.AtlasSlot var12 = new BatchedItemAtlas.AtlasSlot(
         var2.count2, var2.count3, var2.atlasUvRect.getU0(), var2.atlasUvRect.vTop(), var2.atlasUvRect.getU1(), var2.atlasUvRect.vBottom()
      );
      var12.count5 = 0;
      return var12;
   }

   private void renderSlot(
      TrackingItemStackRenderState var1, BatchedItemAtlas.AtlasSlot var2, PoseStack var3, GeometryBatch.GeometryBatchImpl var4
   ) {
      if (var2.count5 >= 0) {
         RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorAndDepthTextures(this.texture, new Vector4f(0.0F), this.texture2, 0.0, var2.count2, 1024 - var2.count3 - 32, 32, 32);
      }

      var3.pushPose();

      try {
         var3.translate(var2.count2 + TEXT_18, var2.count3 + TEXT_19, 0.0F);
         var3.scale(TEXT_20, TEXT_21, TEXT_22);
         mc.gameRenderer
            .lighting()
            .setupFor(var1.usesBlockLight() ? com.mojang.blaze3d.platform.Lighting.Entry.ITEMS_3D : com.mojang.blaze3d.platform.Lighting.Entry.ITEMS_FLAT);
         RenderSystem.enableScissorForRenderTypeDraws(var2.count2, 1024 - var2.count3 - 32, 32, 32);
         var1.submit(var3, this.submitNodeStorage, TEXT_23, OverlayTexture.NO_OVERLAY, 0);
         mc.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.submitNodeStorage);
         var4.flush();
      } finally {
         RenderSystem.disableScissorForRenderTypeDraws();
         var3.popPose();
      }
   }

   public BatchedItemAtlas.AtlasUvRect getUvRect(ItemStack var1) {
      if (!this.enabled5 && var1 != null && !var1.isEmpty()) {
         ItemStack var2 = var1;
         TrackingItemStackRenderState var3 = new TrackingItemStackRenderState();
         mc.getItemModelResolver().updateForTopItem(var3, var2, ItemDisplayContext.GUI, mc.level, mc.player, 0);
         if (var3.isEmpty()) {
            return null;
         }

         Object var4 = var3.getModelIdentity();
         BatchedItemAtlas.AtlasSlot var5 = this.map.get(var4);
         if (var5 == null) {
            var5 = this.allocateSlot();
            if (var5 == null) {
               return null;
            }

            var5.enabled2 = var3.isAnimated();
            this.map.put(var4, var5);
            this.putDraw(var4, var3, var5);
         } else if (var5.enabled2 && var5.count5 != this.count9 && var5.count6 != this.count9) {
            this.putDraw(var4, var3, var5);
         }

         var5.count4 = this.count9;
         return var5.getAtlasUvRect();
      } else {
         return null;
      }
   }

   public BatchedItemAtlas() {
      this.map3 = new LinkedHashMap<>(64, TEXT_7, true);
      this.projectionBuffer = new ProjectionBuffer(DIMASIK_BATCHED_ITEM, TEXT_8, TEXT_9, true);
      this.count10 = count7;
      this.createTextures();
   }

   @Override
   public void close() {
      if (!this.enabled5) {
         this.enabled5 = true;
         this.map2.clear();
         this.map.clear();
         this.map3.values().forEach(var0 -> var0.enabled4 = false);
         this.map3.clear();
         if (this.textureView != null) {
            this.textureView.close();
            this.textureView = null;
         }

         if (this.texture != null) {
            this.texture.close();
            this.texture = null;
         }

         if (this.textureView2 != null) {
            this.textureView2.close();
            this.textureView2 = null;
         }

         if (this.texture2 != null) {
            this.texture2.close();
            this.texture2 = null;
         }
      }
   }

   private void createTextures() {
      GpuDevice var1 = RenderSystem.getDevice();
      this.texture = var1.createTexture(DIMASIK_BATCHED_ITEM2, 13, GpuFormat.RGBA8_UNORM, 1024, 1024, 1, 1);
      this.textureView = var1.createTextureView(this.texture);
      this.texture2 = var1.createTexture(DIMASIK_BATCHED_ITEM3, 9, GpuFormat.D32_FLOAT, 1024, 1024, 1, 1);
      this.textureView2 = var1.createTextureView(this.texture2);
      var1.createCommandEncoder().clearColorAndDepthTextures(this.texture, new Vector4f(0.0F), this.texture2, 0.0);
   }

   private static final class BatchedItemSlot {
      public final ItemStack itemStack2;
      public final int count;

      @Override
      public int hashCode() {
         return this.count;
      }

      public BatchedItemSlot(ItemStack var1) {
         this.itemStack2 = var1.copy();
         this.count = 31 * ItemStack.hashItemAndComponents(this.itemStack2) + this.itemStack2.getCount();
      }

      @Override
      public boolean equals(Object var1) {
         return var1 == this || var1 instanceof BatchedItemAtlas.BatchedItemSlot var2 && ItemStack.matches(this.itemStack2, var2.itemStack2);
      }
   }

   public static final class BatchedItemEntry {
      public final boolean enabled;
      public BatchedItemAtlas batchedItemAtlas;
      public ItemStack itemStack;
      public BatchedItemAtlas.ItemAtlasEntry itemAtlasEntry;

      public BatchedItemEntry(boolean var1) {
         this.enabled = var1;
      }

      public BatchedItemEntry() {
         this(false);
      }
   }

   private static final class AtlasSlot {
      public final int count2;
      public final int count3;
      public final float value;
      public final float value2;
      public final float value3;
      public final float value4;
      public final BatchedItemAtlas.AtlasUvRect atlasUvRect;
      public boolean enabled2;
      public boolean enabled3 = true;
      public int count4;
      public long time;
      public int count5 = -1;
      public int count6 = -1;

      public AtlasSlot(int var1, int var2, float var3, float var4, float var5, float var6) {
         this.count2 = var1;
         this.count3 = var2;
         this.value = var3;
         this.value2 = var4;
         this.value3 = var5;
         this.value4 = var6;
         this.atlasUvRect = new BatchedItemAtlas.AtlasUvRect(var3, var4, var5, var6);
      }

      public BatchedItemAtlas.AtlasUvRect getAtlasUvRect() {
         return this.atlasUvRect;
      }
   }

   private static final class ItemAtlasEntry {
      public final BatchedItemAtlas.BatchedItemSlot batchedItemSlot;
      public BatchedItemAtlas.AtlasSlot atlasSlot;
      public long time2;
      public boolean enabled4 = true;

      public ItemAtlasEntry(BatchedItemAtlas.BatchedItemSlot var1) {
         this.batchedItemSlot = var1;
      }
   }

   public record AtlasUvRect(float u0, float vTop, float u1, float vBottom) {
      public float getU0() {
         return this.u0;
      }

      public float getU1() {
         return this.u1;
      }
   }

   private record BatchedItemDraw(TrackingItemStackRenderState state, BatchedItemAtlas.AtlasSlot entry) {
   }
}
