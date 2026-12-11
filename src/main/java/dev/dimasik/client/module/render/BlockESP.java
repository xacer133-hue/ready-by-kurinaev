package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.TargetColorRegistry;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class BlockESP extends Module {
   private static final int TEXT_17 = 70000;
   private static final double TEXT_22 = 0.002;
   private final SliderSetting radius;
   private final Map<Integer, List<BlockPos>> map3;
   private final Map<Block, Integer> map4;
   private final Map<EntityType<?>, Integer> map5;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private BlockESP.BlockEspChunkCache blockEspChunkCache;
   private int count9;
   private int count10;
   private int count11;
   private int count12;
   private static final String BLOCKESP = "BlockESP";
   private static final String PODSVECHIVAET_VYBRANNYE_BLOCKS = "Подсвечивает выбранные блоки и сущности";
   private static final String RADIUS = "Радиус";
   private static final float TEXT_32 = 48.0F;
   private static final float TEXT_42 = 8.0F;
   private static final float TEXT_5 = 64.0F;
   private static final int count13 = Integer.MIN_VALUE;
   private static final int count14 = Integer.MIN_VALUE;
   private static final int count15 = Integer.MIN_VALUE;
   private static final int TEXT_6 = 16777215;
   private static final int TEXT_7 = 70000;
   private static final int TEXT_8 = -16777216;
   private static final double TEXT_9 = 0.002;
   private static final double TEXT_10 = 0.002;
   private static final double TEXT_11 = 0.002;
   private static final double TEXT_12 = 0.002;
   private static final double TEXT_13 = 0.002;
   private static final double TEXT_14 = 0.002;
   private static final double TEXT_15 = 0.002;
   private static final int TEXT_16 = -16777216;
   private static final int count16 = Integer.MIN_VALUE;
   private static final int count17 = Integer.MIN_VALUE;
   private static final int count18 = Integer.MIN_VALUE;

   private void scanChunks() {
      if (this.blockEspChunkCache != null && mc.level != null) {
         MutableBlockPos var1 = new MutableBlockPos();
         int var2 = 0;

         while (var2++ < TEXT_7 && this.blockEspChunkCache.count8 < this.blockEspChunkCache.count7) {
            int var3 = this.blockEspChunkCache.count8++;
            int var4 = this.blockEspChunkCache.count5 * this.blockEspChunkCache.count6;
            int var5 = var3 / var4;
            int var6 = var3 % var4;
            int var7 = var6 / this.blockEspChunkCache.count6;
            int var8 = var6 % this.blockEspChunkCache.count6;
            var1.set(this.blockEspChunkCache.count + var5, this.blockEspChunkCache.count2 + var7, this.blockEspChunkCache.count3 + var8);
            BlockState var9 = mc.level.getBlockState(var1);
            if (!var9.isAir()) {
               Integer var10 = this.blockEspChunkCache.map.get(var9.getBlock());
               if (var10 != null) {
                  this.blockEspChunkCache.map2.computeIfAbsent(var10, var0 -> new ArrayList<>()).add(var1.immutable());
               }
            }
         }

         if (this.blockEspChunkCache.count8 >= this.blockEspChunkCache.count7) {
            this.map3.clear();
            this.map3.putAll(this.blockEspChunkCache.map2);
            this.blockEspChunkCache = null;
         }
      }
   }

   public BlockESP() {
      super(BLOCKESP, PODSVECHIVAET_VYBRANNYE_BLOCKS, Category.RENDER);
      this.radius = new SliderSetting(RADIUS, TEXT_32, TEXT_42, TEXT_5).setValue4(1.0F);
      this.map3 = new HashMap<>();
      this.map4 = new IdentityHashMap<>();
      this.map5 = new IdentityHashMap<>();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onWorldRender;
      this.count9 = count13;
      this.count10 = count14;
      this.count11 = count15;
      this.count12 = -1;
      this.addSettings(this.radius);
   }

   @Override
   public void onEnable() {
      this.resetCache();
      super.onEnable();
   }

   private void resetCache() {
      this.count9 = count16;
      this.count10 = count17;
      this.count11 = count18;
      this.count12 = -1;
      this.blockEspChunkCache = null;
   }

   private void updateColors(List<TargetColorRegistry.TargetColor> var1, BlockPos var2, int var3) {
      this.map4.clear();
      this.map5.clear();

      for (TargetColorRegistry.TargetColor var5 : var1) {
         Identifier var6 = Identifier.tryParse(var5.target());
         if (var6 != null) {
            int var7 = var5.color() & TEXT_6;
            if (BuiltInRegistries.BLOCK.containsKey(var6)) {
               this.map4.put((Block)BuiltInRegistries.BLOCK.getValue(var6), var7);
            }

            if (BuiltInRegistries.ENTITY_TYPE.containsKey(var6)) {
               this.map5.put((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.getValue(var6), var7);
            }
         }
      }

      if (this.map4.isEmpty()) {
         this.map3.clear();
         this.blockEspChunkCache = null;
      } else {
         int var8 = Math.max(mc.level.getMinY(), var2.getY() - var3);
         int var9 = Math.min(mc.level.getMaxY(), var2.getY() + var3);
         int var10 = var3 * 2 + 1;
         this.blockEspChunkCache = new BlockESP.BlockEspChunkCache(
            var2.getX() - var3, var8, var2.getZ() - var3, var10, var9 - var8 + 1, var10, new IdentityHashMap<>(this.map4)
         );
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (!this.map3.isEmpty() || !this.map5.isEmpty()) {
            VertexConsumer var2 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
            Vec3 var3 = var1.getPosition();
            this.renderBlocks(var1, var2, var3);
            this.renderEntities(var1, var2, var3);
         }
      }
   }

   private void clear() {
      this.map3.clear();
      this.map4.clear();
      this.map5.clear();
      this.resetCache();
   }

   private void renderEntities(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3) {
      if (!this.map5.isEmpty()) {
         float var4 = var1.getValue();

         for (Entity var6 : mc.level.entitiesForRendering()) {
            if (var6 != mc.player && !var6.isRemoved()) {
               Integer var7 = this.map5.get(var6.getType());
               if (var7 != null) {
                  Vec3 var8 = new Vec3(Mth.lerp(var4, var6.xo, var6.getX()), Mth.lerp(var4, var6.yo, var6.getY()), Mth.lerp(var4, var6.zo, var6.getZ()));
                  AABB var9 = var6.getBoundingBox().move(var8.x - var6.getX(), var8.y - var6.getY(), var8.z - var6.getZ()).inflate(TEXT_15);
                  BoxRenderer.renderBox(
                     var1.getPoseStack(), var2, var3, var9.minX, var9.minY, var9.minZ, var9.maxX, var9.maxY, var9.maxZ, TEXT_16 | var7, false
                  );
               }
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         TargetColorRegistry var2 = this.getTargetColorRegistry();
         int var3 = var2.getIndex();
         int var4 = this.radius.getValue().intValue();
         BlockPos var5 = mc.player.blockPosition();
         int var6 = var5.getX() >> 4;
         int var7 = var5.getZ() >> 4;
         if (var3 != this.count9 || var6 != this.count10 || var7 != this.count11 || var4 != this.count12) {
            this.updateColors(var2.getColors(), var5, var4);
            this.count9 = var3;
            this.count10 = var6;
            this.count11 = var7;
            this.count12 = var4;
         }

         this.scanChunks();
      } else {
         this.clear();
      }
   }

   private TargetColorRegistry getTargetColorRegistry() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getTargetColorRegistry();
   }

   private void renderBlocks(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3) {
      for (Entry var5 : this.map3.entrySet()) {
         int var6 = TEXT_8 | (Integer)var5.getKey();
         Iterator var7 = ((List)var5.getValue()).iterator();

         while (var7.hasNext()) {
            BlockPos var8 = (BlockPos)var7.next();
            BlockState var9 = mc.level.getBlockState(var8);
            Integer var10 = this.map4.get(var9.getBlock());
            if (var10 != null && var10 == (Integer)var5.getKey()) {
               BoxRenderer.renderBox(
                  var1.getPoseStack(),
                  var2,
                  var3,
                  var8.getX() - TEXT_9,
                  var8.getY() - TEXT_10,
                  var8.getZ() - TEXT_11,
                  var8.getX() + 1.0 + TEXT_12,
                  var8.getY() + 1.0 + TEXT_13,
                  var8.getZ() + 1.0 + TEXT_14,
                  var6,
                  false
               );
            } else {
               var7.remove();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.clear();
      super.onDisable();
   }

   private static final class BlockEspChunkCache {
      public final int count;
      public final int count2;
      public final int count3;
      public final int count4;
      public final int count5;
      public final int count6;
      public final int count7;
      public final Map<Block, Integer> map;
      public final Map<Integer, List<BlockPos>> map2 = new HashMap<>();
      public int count8;

      public BlockEspChunkCache(int var1, int var2, int var3, int var4, int var5, int var6, Map<Block, Integer> var7) {
         this.count = var1;
         this.count2 = var2;
         this.count3 = var3;
         this.count4 = var4;
         this.count5 = var5;
         this.count6 = var6;
         this.count7 = var4 * var5 * var6;
         this.map = var7;
      }
   }
}
