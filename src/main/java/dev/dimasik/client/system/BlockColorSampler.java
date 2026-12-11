package dev.dimasik.client.system;

import java.util.Arrays;
import java.util.IdentityHashMap;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class BlockColorSampler implements MinecraftAccess {
   public static final int TEXT_1 = 1024;
   private final int[] counts = new int[1024];
   private final IdentityHashMap<BlockState, Integer> identityHashMap = new IdentityHashMap<>();
   private final MutableBlockPos mutableBlockPos = new MutableBlockPos();
   private final Vector3f vector = new Vector3f();
   private long time;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private int count6;
   private int count7;
   private int count8;
   private int count9;
   private static final long time2 = Long.MIN_VALUE;
   private static final double TEXT_2 = 0.5;
   private static final double TEXT_3 = 0.5;
   private static final double TEXT_4 = 0.5;
   private static final long time3 = Long.MIN_VALUE;
   private static final double TEXT_5 = 0.25;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 0.25;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 0.25;
   private static final double TEXT_10 = 0.5;

   public float getDepth(Vec3 var1) {
      return (float)(this.count3 - var1.z);
   }

   private static int sampleBlockColor(BlockState var0) {
      int[] var1 = new int[]{0};
      var0.getOcclusionShape().forAllBoxes((var1x, var3, var5, var7, var9, var11) -> {
         for (int var13 = 0; var13 < 8; var13++) {
            double var14 = TEXT_5 + (var13 & 1) * TEXT_6;
            double var16 = TEXT_7 + (var13 >> 1 & 1) * TEXT_8;
            double var18 = TEXT_9 + (var13 >> 2 & 1) * TEXT_10;
            if (var14 >= var1x && var14 < var7 && var16 >= var3 && var16 < var9 && var18 >= var5 && var18 < var11) {
               var1[0] |= 1 << var13;
            }
         }
      });
      return var1[0];
   }

   public int[] getCounts() {
      return this.counts;
   }

   public void reset() {
      this.time = time3;
      this.identityHashMap.clear();
      Arrays.fill(this.counts, 0);
   }

   public void computeBounds(Matrix4f var1, Vector3f[] var2, float[] var3, int var4, Vec3 var5) {
      double var6 = Double.POSITIVE_INFINITY;
      double var8 = var6;
      double var10 = var6;
      double var12 = Double.NEGATIVE_INFINITY;
      double var14 = var12;
      double var16 = var12;

      for (int var18 = 0; var18 < var4; var18++) {
         var1.transformPosition(var2[var18], this.vector);
         double var19 = var5.x + this.vector.x;
         double var21 = var5.y + this.vector.y;
         double var23 = var5.z + this.vector.z;
         float var25 = var3[var18];
         var6 = Math.min(var6, var19 - var25);
         var12 = Math.max(var12, var19 + var25);
         var8 = Math.min(var8, var21 - var25);
         var14 = Math.max(var14, var21 + var25);
         var10 = Math.min(var10, var23 - var25);
         var16 = Math.max(var16, var23 + var25);
      }

      int var39 = (int)Math.floor((var6 + var12) * TEXT_2) - 8;
      int var40 = (int)Math.floor((var8 + var14) * TEXT_3) - 8;
      int var20 = (int)Math.floor((var10 + var16) * TEXT_4) - 8;
      int var41 = Math.max(var39, (int)Math.floor(var6));
      int var22 = Math.min(var39 + 15, (int)Math.floor(var12));
      int var42 = Math.max(var40, (int)Math.floor(var8));
      int var24 = Math.min(var40 + 15, (int)Math.floor(var14));
      int var43 = Math.max(var20, (int)Math.floor(var10));
      int var26 = Math.min(var20 + 15, (int)Math.floor(var16));
      long var27 = mc.level.getGameTime();
      if (this.time != var27
         || this.count != var39
         || this.count2 != var40
         || this.count3 != var20
         || this.count4 != var41
         || this.count7 != var22
         || this.count5 != var42
         || this.count8 != var24
         || this.count6 != var43
         || this.count9 != var26) {
         this.count = var39;
         this.count2 = var40;
         this.count3 = var20;
         this.count4 = var41;
         this.count7 = var22;
         this.count5 = var42;
         this.count8 = var24;
         this.count6 = var43;
         this.count9 = var26;
         this.time = var27;
         Arrays.fill(this.counts, 0);

         for (int var29 = var43; var29 <= var26; var29++) {
            for (int var30 = var42; var30 <= var24; var30++) {
               for (int var31 = var41; var31 <= var22; var31++) {
                  BlockState var32 = mc.level.getBlockState(this.mutableBlockPos.set(var31, var30, var29));
                  if (var32.canOcclude()) {
                     int var33 = this.identityHashMap.computeIfAbsent(var32, BlockColorSampler::sampleBlockColor);

                     for (int var34 = 0; var34 < 8; var34++) {
                        if ((var33 & 1 << var34) != 0) {
                           int var35 = (var31 - var39) * 2 + (var34 & 1);
                           int var36 = (var30 - var40) * 2 + (var34 >> 1 & 1);
                           int var37 = (var29 - var20) * 2 + (var34 >> 2 & 1);
                           int var38 = var35 + var36 * 32 + var37 * 1024;
                           this.counts[var38 >> 5] = this.counts[var38 >> 5] | 1 << (var38 & 31);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public BlockColorSampler() {
      this.time = time2;
   }

   public float getHeightOffset(Vec3 var1) {
      return (float)(this.count2 - var1.y);
   }

   public float distanceX(Vec3 var1) {
      return (float)(this.count - var1.x);
   }
}
