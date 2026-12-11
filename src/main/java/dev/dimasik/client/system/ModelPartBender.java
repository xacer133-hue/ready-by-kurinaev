package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import dev.dimasik.mixin.ModelPartMixin;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ModelPartBender {
   private static final Map<Cube, ModelPartBender.ModelBendRequest> map = Collections.synchronizedMap(new WeakHashMap<>());
   private static final Map<ModelPart, ModelPartBender.ModelBendRequest> map2 = Collections.synchronizedMap(new WeakHashMap<>());
   private static final Map<ModelPart, Object> map3 = Collections.synchronizedMap(new WeakHashMap<>());
   private static final ThreadLocal<Object> threadLocal = new ThreadLocal<>();
   private static final float value = 1.0E-4F;
   private static final float value2 = 1.0E-4F;
   private static final float TEXT_1 = 0.375F;
   private static final float TEXT_2 = -0.375F;
   private static final float TEXT_3 = 16.0F;
   private static final float TEXT_4 = 16.0F;
   private static final float TEXT_5 = 16.0F;
   private static final double TEXT_6 = 0.001F;
   private static final float TEXT_7 = -1.0F;
   private static final float TEXT_8 = 0.5F;
   private static final float value3 = 1.0E-4F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = -1.0F;
   private static final float value4 = 1.0E-6F;
   private static final float TEXT_11 = 0.5F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 0.5F;

   private static Vector3f bendVector(Vector3f var0, ModelPartBender.BendParameters var1, ModelPartBender.ModelBendRequest var2) {
      float var3 = var2.down ? TEXT_7 : 1.0F;
      float var4 = (float)Math.cos(var2.direction);
      float var5 = (float)Math.sin(var2.direction) * var3;
      float var6 = var3 * var5;
      float var7 = -var3 * var4;
      float var8 = var6 * (var0.x - var1.centerX) + var7 * (var0.z - var1.centerZ);
      if (!var2.down) {
         var8 = -var8;
      }

      float var9 = var2.down ? var1.minY - var0.y : var0.y - var1.maxY;
      float var10 = var2.down ? var1.maxY - var0.y : var0.y - var1.minY;
      float var11 = (float)Math.tan(var2.angle * TEXT_8) * var8;
      Vector3f var12 = new Vector3f(var0);
      float var13 = Math.max(value3, var1.height * TEXT_9) * (var2.down ? TEXT_10 : 1.0F);
      if (Math.abs(var9) < Math.abs(var10)) {
         var12.y += var3 * (-var9 / var13 * var11);
         var12.sub(var1.centerX, var1.centerY, var1.centerZ).rotateAxis(var2.angle, var4, 0.0F, var5).add(var1.centerX, var1.centerY, var1.centerZ);
      } else {
         var12.y += var3 * (-var10 / var13 * var11);
      }

      return var12;
   }

   private static ModelPartBender.BendParameters computeBendParams(Cube var0) {
      float var1 = Float.POSITIVE_INFINITY;
      float var2 = Float.NEGATIVE_INFINITY;

      for (Polygon var6 : var0.polygons) {
         for (Vertex var10 : var6.vertices()) {
            var1 = Math.min(var1, var10.y());
            var2 = Math.max(var2, var10.y());
         }
      }

      return new ModelPartBender.BendParameters(
         (var0.minX + var0.maxX) * TEXT_11, (var0.minY + var0.maxY) * TEXT_12, (var0.minZ + var0.maxZ) * TEXT_13, var1, var2, var2 - var1
      );
   }

   public static void applyBend(ModelPart var0, Object var1, boolean var2, float var3, float var4) {
      for (Cube var6 : ((ModelPartMixin)(Object)var0).dimasik$getCuboids()) {
         if (Math.abs(var4) < value) {
            map.remove(var6);
         } else {
            map.put(var6, new ModelPartBender.ModelBendRequest(var1, var2, var3, var4));
         }
      }
   }

   public static void clearBend(ModelPart var0) {
      map2.remove(var0);
   }

   private static Vector3f computeNormal(ModelPartBender.BendVertex[] var0, Polygon var1) {
      Vector3f var2 = new Vector3f(var0[0].position).sub(var0[2].position);
      Vector3f var3 = new Vector3f(var0[1].position).sub(var0[3].position);
      Vector3f var4 = var2.cross(var3);
      if (var4.lengthSquared() < value4) {
         var4.set(var1.normal());
      } else {
         var4.normalize();
      }

      if (var4.dot(var1.normal()) < 0.0F) {
         var4.negate();
      }

      return var4;
   }

   private static int segmentCount(Vertex var0, Vertex var1) {
      float var2 = var1.x() - var0.x();
      float var3 = var1.y() - var0.y();
      float var4 = var1.z() - var0.z();
      return Math.max(1, (int)Math.floor(Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4) + TEXT_6));
   }

   public static void setBend(ModelPart var0, Object var1, float var2, float var3) {
      if (Math.abs(var3) < value2) {
         map2.remove(var0);
      } else {
         map2.put(var0, new ModelPartBender.ModelBendRequest(var1, false, var2, var3));
      }
   }

   public static Object getBendState(ModelPart var0) {
      return map3.computeIfAbsent(var0, var0x -> new Object());
   }

   private ModelPartBender() {
   }

   private static void bendPolygon(
      Polygon var0,
      ModelPartBender.BendParameters var1,
      ModelPartBender.ModelBendRequest var2,
      Pose var3,
      VertexConsumer var4,
      int var5,
      int var6,
      int var7
   ) {
      Vertex[] var8 = var0.vertices();
      int var9 = segmentCount(var8[0], var8[1]);
      int var10 = segmentCount(var8[1], var8[2]);

      for (int var11 = 0; var11 < var10; var11++) {
         float var12 = (float)var11 / var10;
         float var13 = (float)(var11 + 1) / var10;

         for (int var14 = 0; var14 < var9; var14++) {
            float var15 = (float)var14 / var9;
            float var16 = (float)(var14 + 1) / var9;
            ModelPartBender.BendVertex[] var17 = new ModelPartBender.BendVertex[]{
               bendVertex(var8, var15, var12, var1, var2),
               bendVertex(var8, var16, var12, var1, var2),
               bendVertex(var8, var16, var13, var1, var2),
               bendVertex(var8, var15, var13, var1, var2)
            };
            Vector3f var18 = computeNormal(var17, var0);
            var3.transformNormal(var18, var18).normalize();

            for (ModelPartBender.BendVertex var22 : var17) {
               Vector3f var23 = var3.pose()
                  .transformPosition(var22.position.x / TEXT_3, var22.position.y / TEXT_4, var22.position.z / TEXT_5, new Vector3f());
               var4.addVertex(var23.x, var23.y, var23.z, var7, var22.u, var22.v, var6, var5, var18.x, var18.y, var18.z);
            }
         }
      }
   }

   public static void setThreadLocal(Object var0) {
      if (var0 == null) {
         threadLocal.remove();
      } else {
         threadLocal.set(var0);
      }
   }

   public static void clearPart(ModelPart var0) {
      for (Cube var2 : ((ModelPartMixin)(Object)var0).dimasik$getCuboids()) {
         map.remove(var2);
      }
   }

   public static boolean applyBend(Cube var0, Pose var1, VertexConsumer var2, int var3, int var4, int var5) {
      Object var6 = threadLocal.get();
      if (var6 == null) {
         return false;
      }

      ModelPartBender.ModelBendRequest var7 = map.get(var0);
      if (var7 != null && var7.owner == var6) {
         ModelPartBender.BendParameters var8 = computeBendParams(var0);

         for (Polygon var12 : var0.polygons) {
            bendPolygon(var12, var8, var7, var1, var2, var3, var4, var5);
         }

         return true;
      } else {
         return false;
      }
   }

   public static Object getOrCreateBendState(ModelPart var0) {
      Object var1 = threadLocal.get();
      setThreadLocal(map3.get(var0));
      return var1;
   }

   private static ModelPartBender.BendVertex bendVertex(
      Vertex[] var0, float var1, float var2, ModelPartBender.BendParameters var3, ModelPartBender.ModelBendRequest var4
   ) {
      float var5 = (1.0F - var1) * (1.0F - var2);
      float var6 = var1 * (1.0F - var2);
      float var7 = var1 * var2;
      float var8 = (1.0F - var1) * var2;
      Vector3f var9 = new Vector3f(
         var0[0].x() * var5 + var0[1].x() * var6 + var0[2].x() * var7 + var0[3].x() * var8,
         var0[0].y() * var5 + var0[1].y() * var6 + var0[2].y() * var7 + var0[3].y() * var8,
         var0[0].z() * var5 + var0[1].z() * var6 + var0[2].z() * var7 + var0[3].z() * var8
      );
      float var10 = var0[0].u() * var5 + var0[1].u() * var6 + var0[2].u() * var7 + var0[3].u() * var8;
      float var11 = var0[0].v() * var5 + var0[1].v() * var6 + var0[2].v() * var7 + var0[3].v() * var8;
      return new ModelPartBender.BendVertex(bendVector(var9, var3, var4), var10, var11);
   }

   public static void applyBend(ModelPart var0, PoseStack var1) {
      Object var2 = threadLocal.get();
      if (var2 != null) {
         ModelPartBender.ModelBendRequest var3 = map2.get(var0);
         if (var3 != null && var3.owner == var2) {
            float var4 = -var3.direction;
            var1.translate(0.0F, TEXT_1, 0.0F);
            var1.mulPose(new Quaternionf().rotateAxis(var3.angle, (float)Math.cos(var4), 0.0F, (float)Math.sin(var4)));
            var1.translate(0.0F, TEXT_2, 0.0F);
         }
      }
   }

   private record ModelBendRequest(Object owner, boolean down, float direction, float angle) {
   }

   private record BendParameters(float centerX, float centerY, float centerZ, float minY, float maxY, float height) {
   }

   private record BendVertex(Vector3f position, float u, float v) {
      public float getU() {
         return this.u;
      }

      public float getV() {
         return this.v;
      }
   }
}
