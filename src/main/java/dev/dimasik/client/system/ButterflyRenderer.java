package dev.dimasik.client.system;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import dev.dimasik.client.module.render.Rain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ButterflyRenderer implements MinecraftAccess {
   private static final String SURFACE_BUTTERFLY = "surface_butterfly";
   private static final int TEXT_1 = 72;
   private static final int TEXT_2 = 180;
   private static final int TEXT_3 = 6;
   private static final Direction[] directions = Direction.values();
   private final RenderPipeline pipeline;
   private final List<ButterflyRenderer.ButterflyParticle> butterflyParticleList = new ArrayList<>();
   private final Random random = new Random();
   private final MutableBlockPos mutableBlockPos = new MutableBlockPos();
   private final FrustumIntersection frustumIntersection = new FrustumIntersection();
   private final Matrix4f matrix = new Matrix4f();
   private final Vector3f vector = new Vector3f();
   private final Vector3f vector2 = new Vector3f();
   private ClientLevel level;
   private Vec3 position5;
   private GpuBuffer buffer;
   private int count4;
   private int count5;
   private int count6;
   private static final String DIMASIK_SURFACE_BUTTERFLY = "dimasik/surface_butterfly";
   private static final String SURFACE_PARTICLE = "surface_particle";
   private static final String SURFACE_BUTTERFLY2 = "surface_butterfly";
   private static final float TEXT_4 = 4.0F;
   private static final float TEXT_5 = 72.0F;
   private static final float TEXT_6 = 64.0F;
   private static final double TEXT_7 = 2.0;
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 2.0;
   private static final double TEXT_10 = 0.12;
   private static final double TEXT_11 = 0.76;
   private static final double TEXT_12 = 0.12;
   private static final double TEXT_13 = 0.76;
   private static final double TEXT_14 = 0.12;
   private static final double TEXT_15 = 0.76;
   private static final double TEXT_16 = 0.025;
   private static final double TEXT_17 = 0.35;
   private static final double amount = Math.PI;
   private static final double TEXT_18 = 2.0;
   private static final float TEXT_19 = 0.13F;
   private static final float TEXT_20 = 0.1F;
   private static final float TEXT_21 = 180.0F;
   private static final float TEXT_22 = 0.75F;
   private static final float TEXT_23 = 0.5F;
   private static final float value3 = (float) (Math.PI * 2);
   private static final double TEXT_24 = 0.17;
   private static final double TEXT_25 = 0.5;
   private static final double amount2 = Math.PI;
   private static final double TEXT_26 = 0.12;
   private static final double TEXT_27 = 0.075;
   private static final double TEXT_28 = 0.55;
   private static final double TEXT_29 = 0.06;
   private static final float TEXT_30 = 14.0F;
   private static final float TEXT_31 = 22.0F;
   private static final float TEXT_32 = 12.0F;
   private static final double TEXT_33 = 2.0;
   private static final double TEXT_34 = 0.2;
   private static final double TEXT_35 = 0.6;
   private static final float TEXT_36 = 0.005F;
   private static final float TEXT_37 = 3.0F;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 255.0F;
   private static final float TEXT_41 = 255.0F;
   private static final float TEXT_42 = 255.0F;
   private static final float TEXT_43 = 0.25F;
   private static final float TEXT_44 = 0.7F;
   private static final float TEXT_45 = 0.5F;
   private static final float TEXT_46 = 0.5F;
   private static final float TEXT_47 = 0.6F;
   private static final double TEXT_48 = 0.82;
   private static final float TEXT_49 = 0.5F;
   private static final float TEXT_50 = 0.5F;
   private static final float TEXT_51 = 0.22F;
   private static final float TEXT_52 = 0.28F;
   private static final float TEXT_53 = 0.72F;
   private static final double TEXT_54 = 1.9;
   private static final double TEXT_55 = 1.9;
   private static final float TEXT_56 = 4.0F;
   private static final float TEXT_57 = 5.0F;
   private static final float TEXT_58 = 0.2F;
   private static final float TEXT_59 = 0.18F;
   private static final double TEXT_60 = 0.004;
   private static final double TEXT_61 = 0.085;
   private static final double TEXT_62 = 0.65;
   private static final float TEXT_63 = 3.0F;
   private static final float TEXT_64 = 0.01F;
   private static final float TEXT_65 = 0.18F;
   private static final float TEXT_66 = 1.7F;
   private static final float TEXT_67 = 6.0F;
   private static final float TEXT_68 = -1.25F;
   private static final float TEXT_69 = 2.5F;
   private static final float value4 = (float) Math.PI;
   private static final float TEXT_70 = 2.17F;
   private static final float TEXT_71 = 1.43F;
   private static final float TEXT_72 = 0.7F;
   private static final double TEXT_73 = 0.3;
   private static final double TEXT_74 = 0.18;
   private static final double TEXT_75 = 1.12;
   private static final double TEXT_76 = 0.12;
   private static final double TEXT_77 = 0.2;
   private static final double TEXT_78 = 0.16;
   private static final float TEXT_79 = 1.9F;
   private static final float TEXT_80 = 0.12F;
   private static final float TEXT_81 = 0.88F;
   private static final double TEXT_82 = 0.12;
   private static final double TEXT_83 = 0.45;
   private static final double TEXT_84 = 0.24;
   private static final double TEXT_85 = 0.45;
   private static final double TEXT_86 = 0.24;
   private static final double TEXT_87 = 0.45;
   private static final double TEXT_88 = 0.24;
   private static final double TEXT_89 = 0.22;
   private static final double TEXT_90 = 0.4;
   private static final double TEXT_91 = 0.22;
   private static final double TEXT_92 = 0.4;
   private static final double TEXT_93 = 0.22;
   private static final double TEXT_94 = 0.4;
   private static final double TEXT_95 = 0.09;
   private static final float TEXT_96 = 0.7F;
   private static final float TEXT_97 = 0.4F;
   private static final double TEXT_98 = 0.07;
   private static final float TEXT_99 = 0.4F;
   private static final double amount3 = 1.0E-12;
   private static final float TEXT_100 = 6.0F;
   private static final float TEXT_101 = 6.0F;
   private static final float TEXT_102 = 7.0F;
   private static final float TEXT_103 = 7.0F;
   private static final String SURFACE_BUTTERFLY3 = "surface_butterfly";
   private static final String SURFACE_BUTTERFLY4 = "surface_butterfly";

   private void addBillboardQuad(
      BufferBuilder var1,
      Matrix4f var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21
   ) {
      double var22 = var9 - var3;
      double var24 = var11 - var5;
      double var26 = var13 - var7;
      double var28 = var24 * var7 - var26 * var5;
      double var30 = var26 * var3 - var22 * var7;
      double var32 = var22 * var5 - var24 * var3;
      double var34 = var28 * var28 + var30 * var30 + var32 * var32;
      if (!(var34 < amount3)) {
         double var36 = var15 / Math.sqrt(var34);
         var28 *= var36;
         var30 *= var36;
         var32 *= var36;
         this.addVertex(var1, var2, var3 - var28, var5 - var30, var7 - var32, TEXT_100, 0.0F, var17, var18, var19, var20);
         this.addVertex(var1, var2, var3 + var28, var5 + var30, var7 + var32, TEXT_101, 1.0F, var17, var18, var19, var20);
         this.addVertex(var1, var2, var9 + var28, var11 + var30, var13 + var32, TEXT_102, 1.0F, var17, var18, var19, var21);
         this.addVertex(var1, var2, var9 - var28, var11 - var30, var13 - var32, TEXT_103, 0.0F, var17, var18, var19, var21);
      }
   }

   private void renderWings(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      this.render(var1, var2, var3.subtract(var4).subtract(var5), var6, 0.0F, var8, var9, var10, var11);
      this.render(var1, var2, var3.subtract(var4).add(var5), var6, 1.0F, var8, var9, var10, var11);
      this.render(var1, var2, var3.add(var4).add(var5), var7, 1.0F, var8, var9, var10, var11);
      this.render(var1, var2, var3.add(var4).subtract(var5), var7, 0.0F, var8, var9, var10, var11);
   }

   private void drawWing(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9) {
      this.render(var1, var2, var3.subtract(var5), 0.0F, 0.0F, var6, var7, var8, var9);
      this.render(var1, var2, var3.add(var5), 0.0F, 1.0F, var6, var7, var8, var9);
      this.render(var1, var2, var3.add(var4).add(var5), 1.0F, 1.0F, var6, var7, var8, var9);
      this.render(var1, var2, var3.add(var4).subtract(var5), 1.0F, 0.0F, var6, var7, var8, var9);
   }

   public void clear() {
      this.butterflyParticleList.clear();
      this.level = null;
      this.position5 = null;
      this.count5 = 0;
      if (this.buffer != null) {
         this.buffer.close();
         this.buffer = null;
      }

      this.count4 = 0;
   }

   public void update(float var1, float var2) {
      if (mc.level != null && mc.player != null) {
         Vec3 var3 = mc.gameRenderer.mainCamera().position();
         if (this.level != mc.level || this.position5 != null && this.position5.distanceToSqr(var3) > var1 * var1 * TEXT_4) {
            this.clear();
            this.level = mc.level;
         }

         this.position5 = var3;
         this.count5++;
         int var4 = Math.round(TEXT_5 * var2);
         Iterator var5 = this.butterflyParticleList.iterator();

         while (var5.hasNext()) {
            ButterflyRenderer.ButterflyParticle var6 = (ButterflyRenderer.ButterflyParticle)var5.next();
            if (this.count5 - var6.count < var6.count2 && (var6.count3 < 0 || this.count5 - var6.count3 < 12)) {
               if (var6.count3 < 0
                  && (
                     var6.position.distanceToSqr(var3) > (var1 + 2.0F) * (var1 + 2.0F)
                        || !this.level.getBlockState(var6.blockPos).equals(var6.blockState)
                        || this.isBlocked(this.getParticlePosition(var6, this.count5))
                  )) {
                  var6.count3 = this.count5;
               }
            } else {
               var5.remove();
            }
         }

         if (this.butterflyParticleList.size() < var4) {
            int var8 = Math.round(TEXT_6 * var2);
            int var7 = 0;

            while (var8-- > 0 && var7 < 5 && this.butterflyParticleList.size() < var4) {
               if (this.isAirBlock(var3, var1)) {
                  var7++;
               }
            }
         }
      } else {
         this.clear();
      }
   }

   private boolean isBlocked(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      if (!this.level.hasChunkAt(var2)) {
         return true;
      }

      VoxelShape var3 = this.level.getBlockState(var2).getShape(this.level, var2);
      if (var3.isEmpty()) {
         return false;
      }

      double var4 = var1.x - var2.getX();
      double var6 = var1.y - var2.getY();
      double var8 = var1.z - var2.getZ();

      for (AABB var11 : var3.toAabbs()) {
         if (var4 > var11.minX && var4 < var11.maxX && var6 > var11.minY && var6 < var11.maxY && var8 > var11.minZ && var8 < var11.maxZ) {
            return true;
         }
      }

      return false;
   }

   public void onRender(WorldRenderEvent var1, float var2) {
      if (mc.level != null && this.level == mc.level && mc.player != null && !this.butterflyParticleList.isEmpty() && !Rain.getEnabled6()) {
         float var3 = this.count5 + var1.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         Vec3 var4 = mc.gameRenderer.mainCamera().position();
         int var5 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
         int var6 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);
         Matrix4f var7 = var1.getPoseStack().last().pose();
         this.frustumIntersection.set(this.matrix.set(var1.getMatrix()).mul(var7));
         this.vector.set(1.0F, 0.0F, 0.0F).rotate(mc.gameRenderer.mainCamera().rotation());
         this.vector2.set(0.0F, 1.0F, 0.0F).rotate(mc.gameRenderer.mainCamera().rotation());
         Vec3 var8 = new Vec3(this.vector.x, this.vector.y, this.vector.z);
         Vec3 var9 = new Vec3(this.vector2.x, this.vector2.y, this.vector2.z);
         BufferBuilder var10 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

         for (ButterflyRenderer.ButterflyParticle var12 : this.butterflyParticleList) {
            float var13 = var3 - var12.count;
            float var14 = Math.clamp(var13 / TEXT_30, 0.0F, 1.0F) * Math.clamp((var12.count2 - var13) / TEXT_31, 0.0F, 1.0F);
            if (var12.count3 >= 0) {
               var14 *= Math.clamp(1.0F - (var3 - var12.count3) / TEXT_32, 0.0F, 1.0F);
            }

            Vec3 var15 = this.getParticlePosition(var12, var3).subtract(var4);
            double var16 = var15.length();
            var14 *= Math.clamp((float)((var2 + 1.0F - var16) / TEXT_33), 0.0F, 1.0F);
            var14 *= Math.clamp((float)((var16 - TEXT_34) / TEXT_35), 0.0F, 1.0F);
            if (!(var14 <= TEXT_36) && this.frustumIntersection.testSphere((float)var15.x, (float)var15.y, (float)var15.z, var12.value * TEXT_37)) {
               int var18 = ColorHelper.lerpColor(var5, var6, TEXT_38 + TEXT_39 * Mth.sin(var12.value2));
               float var19 = ColorHelper.getRed(var18) / TEXT_40;
               float var20 = ColorHelper.getGreen(var18) / TEXT_41;
               float var21 = ColorHelper.getBlue(var18) / TEXT_42;
               float var22 = TEXT_43 + TEXT_44 * (TEXT_45 + TEXT_46 * Mth.sin(var13 * TEXT_47 + var12.value2));
               Vec3 var23 = var12.position3.scale(Math.cos(var22) * var12.value);
               Vec3 var24 = var12.position2.scale(Math.sin(var22) * var12.value);
               Vec3 var25 = var12.position4.scale(var12.value * TEXT_48);
               float var26 = TEXT_49 + TEXT_50 * Mth.sin(var13 * TEXT_51 + var12.value2 * 2.0F);
               float var27 = var26 * var26 * var26;
               float var28 = var14 * (TEXT_52 + TEXT_53 * var27);
               this.renderWings(
                  var10,
                  var7,
                  var15,
                  var8.scale(var12.value * TEXT_54),
                  var9.scale(var12.value * TEXT_55),
                  TEXT_56,
                  TEXT_57,
                  var19,
                  var20,
                  var21,
                  var14 * (TEXT_58 + TEXT_59 * var27)
               );
               this.drawWing(var10, var7, var15, var23.add(var24), var25, var19, var20, var21, var14);
               this.drawWing(var10, var7, var15, var23.reverse().add(var24), var25, var19, var20, var21, var14);
               this.renderWings(
                  var10,
                  var7,
                  var15.add(var12.position2.scale(TEXT_60)),
                  var12.position3.scale(var12.value * TEXT_61),
                  var12.position4.scale(var12.value * TEXT_62),
                  2.0F,
                  TEXT_63,
                  var19,
                  var20,
                  var21,
                  var14
               );
               if (var28 > TEXT_64) {
                  this.renderButterfly(var10, var7, var15, var12, var13, 1, var19, var20, var21, var28);
                  this.renderButterfly(var10, var7, var15, var12, var13, -1, var19, var20, var21, var28);
               }
            }
         }

         this.uploadMesh(var10);
      }
   }

   private void renderButterfly(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      ButterflyRenderer.ButterflyParticle var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      float var17 = 0.0F;
      float var18 = var5 * TEXT_65 + var4.value2 + var6 * TEXT_66;

      for (int var19 = 0; var19 <= 6; var19++) {
         float var20 = var19 / TEXT_67;
         float var21 = TEXT_68 + var20 * TEXT_69;
         float var22 = Mth.sin(var20 * value4);
         float var23 = Mth.sin(var19 * TEXT_70 + var18) * Mth.sin(var19 * TEXT_71 - var18 * TEXT_72);
         double var24 = var6 * var4.value * (TEXT_73 + Mth.cos(var21) + var23 * TEXT_74 * var22);
         double var26 = var4.value * (Mth.sin(var21) * TEXT_75 + var23 * TEXT_76 * var22);
         double var28 = var4.value * (TEXT_77 + TEXT_78 * Mth.sin(var18 + var19 * TEXT_79));
         double var30 = var3.x + var4.position3.x * var24 + var4.position4.x * var26 + var4.position2.x * var28;
         double var32 = var3.y + var4.position3.y * var24 + var4.position4.y * var26 + var4.position2.y * var28;
         double var34 = var3.z + var4.position3.z * var24 + var4.position4.z * var26 + var4.position2.z * var28;
         float var36 = var10 * (TEXT_80 + TEXT_81 * var22);
         if (var19 > 0) {
            this.addBillboardQuad(var1, var2, var11, var13, var15, var30, var32, var34, var4.value * TEXT_82, var7, var8, var9, var17, var36);
         }

         if (var19 == 3) {
            double var37 = var30 + (var4.position3.x * var6 * TEXT_83 + var4.position4.x * TEXT_84) * var4.value;
            double var39 = var32 + (var4.position3.y * var6 * TEXT_85 + var4.position4.y * TEXT_86) * var4.value;
            double var41 = var34 + (var4.position3.z * var6 * TEXT_87 + var4.position4.z * TEXT_88) * var4.value;
            double var43 = var37 + (var4.position3.x * var6 * TEXT_89 + var4.position4.x * TEXT_90) * var4.value;
            double var45 = var39 + (var4.position3.y * var6 * TEXT_91 + var4.position4.y * TEXT_92) * var4.value;
            double var47 = var41 + (var4.position3.z * var6 * TEXT_93 + var4.position4.z * TEXT_94) * var4.value;
            this.addBillboardQuad(var1, var2, var30, var32, var34, var37, var39, var41, var4.value * TEXT_95, var7, var8, var9, var10 * TEXT_96, var10 * TEXT_97);
            this.addBillboardQuad(var1, var2, var37, var39, var41, var43, var45, var47, var4.value * TEXT_98, var7, var8, var9, var10 * TEXT_99, 0.0F);
         }

         var11 = var30;
         var13 = var32;
         var15 = var34;
         var17 = var36;
      }
   }

   private boolean isAirBlock(Vec3 var1, float var2) {
      int var3 = Mth.floor(var1.x + (this.random.nextDouble() * TEXT_7 - 1.0) * var2);
      int var4 = Mth.floor(var1.y + (this.random.nextDouble() * TEXT_8 - 1.0) * var2);
      int var5 = Mth.floor(var1.z + (this.random.nextDouble() * TEXT_9 - 1.0) * var2);
      this.mutableBlockPos.set(var3, var4, var5);
      if (!this.level.hasChunkAt(this.mutableBlockPos)) {
         return false;
      }

      BlockState var6 = this.level.getBlockState(this.mutableBlockPos);
      if (var6.isAir()) {
         return false;
      }

      VoxelShape var7 = var6.getShape(this.level, this.mutableBlockPos);
      if (var7.isEmpty()) {
         return false;
      }

      List var8 = var7.toAabbs();
      AABB var9 = (AABB)var8.get(this.random.nextInt(var8.size()));
      Direction var10 = directions[this.count6++ % directions.length];
      Vec3 var11 = new Vec3(var10.getStepX(), var10.getStepY(), var10.getStepZ());
      double var12 = Mth.lerp(TEXT_10 + this.random.nextDouble() * TEXT_11, var9.minX, var9.maxX);
      double var14 = Mth.lerp(TEXT_12 + this.random.nextDouble() * TEXT_13, var9.minY, var9.maxY);
      double var16 = Mth.lerp(TEXT_14 + this.random.nextDouble() * TEXT_15, var9.minZ, var9.maxZ);
      switch (var10) {
         case DOWN:
            var14 = var9.minY;
            break;
         case UP:
            var14 = var9.maxY;
            break;
         case NORTH:
            var16 = var9.minZ;
            break;
         case SOUTH:
            var16 = var9.maxZ;
            break;
         case WEST:
            var12 = var9.minX;
            break;
         case EAST:
            var12 = var9.maxX;
      }

      Vec3 var18 = new Vec3(var3 + var12, var4 + var14, var5 + var16);
      if (!(var18.distanceToSqr(var1) > var2 * var2) && !this.isBlocked(var18.add(var11.scale(TEXT_16))) && !this.isBlocked(var18.add(var11.scale(TEXT_17)))) {
         Vec3 var19 = var10.getAxis() == Axis.Y ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
         Vec3 var20 = var11.cross(var19);
         double var21 = this.random.nextDouble() * amount * TEXT_18;
         Vec3 var23 = var19.scale(Math.cos(var21)).add(var20.scale(Math.sin(var21)));
         Vec3 var24 = var11.cross(var23);
         float var25 = TEXT_19 + this.random.nextFloat() * TEXT_20;
         this.butterflyParticleList
            .add(
               new ButterflyRenderer.ButterflyParticle(
                  this.mutableBlockPos.immutable(),
                  var6,
                  var18,
                  var11,
                  var23,
                  var24,
                  this.count5,
                  Math.round(TEXT_21 * (TEXT_22 + this.random.nextFloat() * TEXT_23)),
                  var25,
                  this.random.nextFloat() * value3
               )
            );
         return true;
      } else {
         return false;
      }
   }

   private Vec3 getParticlePosition(ButterflyRenderer.ButterflyParticle var1, float var2) {
      float var3 = Math.max(0.0F, var2 - var1.count);
      float var4 = var3 / var1.count2;
      double var5 = TEXT_24 + TEXT_25 * Math.sin(amount2 * Math.min(1.0F, var4));
      double var7 = TEXT_26 * Math.sin(var3 * TEXT_27 + var1.value2);
      return var1.position
         .add(var1.position2.scale(var5))
         .add(var1.position3.scale(var7))
         .add(var1.position4.scale(var7 * TEXT_28 * Math.cos(var3 * TEXT_29 + var1.value2)));
   }

   private void uploadMesh(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         MeshData var3 = var2;

         try {
            int var4 = var2.vertexBuffer().remaining();
            if (this.buffer == null || this.buffer.isClosed() || this.count4 < var4) {
               if (this.buffer != null && !this.buffer.isClosed()) {
                  this.buffer.close();
               }

               this.count4 = 4096;

               while (this.count4 < var4) {
                  this.count4 *= 2;
               }

               this.buffer = RenderSystem.getDevice().createBuffer(() -> SURFACE_BUTTERFLY4, 40, this.count4);
            }

            CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
            var5.writeToBuffer(this.buffer.slice(0L, var4), var2.vertexBuffer());
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
            int var7 = var2.drawState().indexCount();
            GpuBuffer var8 = var6.getBuffer(var7);
            RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
            RenderPass var10 = var5.createRenderPass(
               () -> SURFACE_BUTTERFLY3, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var10);
               var10.setPipeline(this.pipeline);
               var10.setVertexBuffer(0, this.buffer.slice());
               var10.setIndexBuffer(var8, var6.type());
               var10.drawIndexed(var7, 1, 0, 0, 0);
            } catch (Throwable var15) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (var10 != null) {
               var10.close();
            }
         } catch (Throwable var16) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var13) {
                  var16.addSuppressed(var13);
               }
            }

            throw var16;
         }

         if (var3 != null) {
            var3.close();
         }
      }
   }

   private void addVertex(
      BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, float var14
   ) {
      var1.addVertex(var2, (float)var3, (float)var5, (float)var7).setUv(var9, var10).setColor(var11, var12, var13, var14);
   }

   public ButterflyRenderer() {
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_SURFACE_BUTTERFLY)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(SURFACE_PARTICLE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SURFACE_BUTTERFLY2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
   }

   private void render(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.addVertex(var1, var2, var3.x, var3.y, var3.z, var4, var5, var6, var7, var8, var9);
   }

   private static final class ButterflyParticle {
      public final BlockPos blockPos;
      public final BlockState blockState;
      public final Vec3 position;
      public final Vec3 position2;
      public final Vec3 position3;
      public final Vec3 position4;
      public final int count;
      public final int count2;
      public final float value;
      public final float value2;
      public int count3 = -1;

      public ButterflyParticle(BlockPos var1, BlockState var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, int var7, int var8, float var9, float var10) {
         this.blockPos = var1;
         this.blockState = var2;
         this.position = var3;
         this.position2 = var4;
         this.position3 = var5;
         this.position4 = var6;
         this.count = var7;
         this.count2 = var8;
         this.value = var9;
         this.value2 = var10;
      }
   }
}
