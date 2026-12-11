package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class ModelBone {
   public float value;
   public float value2;
   public float value3;
   public float value4;
   public float value5;
   public float value6;
   public boolean enabled = true;
   protected final List<ModelBone> modelBoneList = new ArrayList<>();
   protected final List<ModelBone.ModelBonePart> modelBonePartList = new ArrayList<>();
   protected final int count;
   protected final int count2;
   protected final int count3;
   protected final int count4;
   private static final float TEXT_4 = -1.0F;
   private static final float TEXT_5 = -1.0F;
   private static final float TEXT_6 = -1.0F;
   private static final float TEXT_7 = 16.0F;
   private static final float TEXT_8 = 16.0F;
   private static final float TEXT_9 = 16.0F;

   public void applyTransform(PoseStack var1) {
      var1.translate(this.value / TEXT_7, this.value2 / TEXT_8, this.value3 / TEXT_9);
      if (this.value6 != 0.0F) {
         var1.mulPose(Axis.ZP.rotation(this.value6));
      }

      if (this.value5 != 0.0F) {
         var1.mulPose(Axis.YP.rotation(this.value5));
      }

      if (this.value4 != 0.0F) {
         var1.mulPose(Axis.XP.rotation(this.value4));
      }
   }

   public void render(PoseStack var1, VertexConsumer var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      if (this.enabled) {
         var1.pushPose();
         this.applyTransform(var1);
         Pose var9 = var1.last();

         for (ModelBone.ModelBonePart var11 : this.modelBonePartList) {
            var11.renderPart(var9, var2, var3, var4, var5, var6, var7, var8);
         }

         for (ModelBone var13 : this.modelBoneList) {
            var13.render(var1, var2, var3, var4, var5, var6, var7, var8);
         }

         var1.popPose();
      }
   }

   public void addCube(float var1, float var2, float var3, int var4, int var5, int var6) {
      float var7 = var1 + var4;
      float var8 = var2 + var5;
      float var9 = var3 + var6;
      float[] var10 = new float[]{var1, var2, var3};
      float[] var11 = new float[]{var7, var2, var3};
      float[] var12 = new float[]{var7, var8, var3};
      float[] var13 = new float[]{var1, var8, var3};
      float[] var14 = new float[]{var1, var2, var9};
      float[] var15 = new float[]{var7, var2, var9};
      float[] var16 = new float[]{var7, var8, var9};
      float[] var17 = new float[]{var1, var8, var9};
      float var18 = this.count3;
      float var19 = this.count4;
      float var20 = var18;
      float var21 = var18 + var6;
      float var22 = var18 + var6 + var4;
      float var23 = var18 + var6 + var4 + var4;
      float var24 = var18 + var6 + var4 + var6;
      float var25 = var18 + var6 + var4 + var6 + var4;
      float var26 = var19;
      float var27 = var19 + var6;
      float var28 = var19 + var6 + var5;
      this.buildVertices(new float[][]{var15, var14, var10, var11}, var21, var26, var22, var27, new Vector3f(0.0F, TEXT_4, 0.0F));
      this.buildVertices(new float[][]{var12, var13, var17, var16}, var22, var27, var23, var26, new Vector3f(0.0F, 1.0F, 0.0F));
      this.buildVertices(new float[][]{var10, var14, var17, var13}, var20, var27, var21, var28, new Vector3f(TEXT_5, 0.0F, 0.0F));
      this.buildVertices(new float[][]{var11, var10, var13, var12}, var21, var27, var22, var28, new Vector3f(0.0F, 0.0F, TEXT_6));
      this.buildVertices(new float[][]{var15, var11, var12, var16}, var22, var27, var24, var28, new Vector3f(1.0F, 0.0F, 0.0F));
      this.buildVertices(new float[][]{var14, var15, var16, var17}, var24, var27, var25, var28, new Vector3f(0.0F, 0.0F, 1.0F));
   }

   public void addChild(ModelBone var1) {
      this.modelBoneList.add(var1);
   }

   public ModelBone(int var1, int var2, int var3, int var4) {
      this.count = var1;
      this.count2 = var2;
      this.count3 = var3;
      this.count4 = var4;
   }

   public void setPosition(float var1, float var2, float var3) {
      this.value = var1;
      this.value2 = var2;
      this.value3 = var3;
   }

   protected void buildVertices(float[][] var1, float var2, float var3, float var4, float var5, Vector3f var6) {
      ModelBone.BoneVertex[] var7 = new ModelBone.BoneVertex[]{
         new ModelBone.BoneVertex(var1[0][0], var1[0][1], var1[0][2], var4 / this.count, var3 / this.count2),
         new ModelBone.BoneVertex(var1[1][0], var1[1][1], var1[1][2], var2 / this.count, var3 / this.count2),
         new ModelBone.BoneVertex(var1[2][0], var1[2][1], var1[2][2], var2 / this.count, var5 / this.count2),
         new ModelBone.BoneVertex(var1[3][0], var1[3][1], var1[3][2], var4 / this.count, var5 / this.count2)
      };
      this.modelBonePartList.add(new ModelBone.ModelBonePart(var7, var6));
   }

   protected static final class ModelBonePart {
      public final ModelBone.BoneVertex[] boneVertexs;
      public final Vector3f vector;
      public static final float TEXT_1 = 16.0F;
      public static final float TEXT_2 = 16.0F;
      public static final float TEXT_3 = 16.0F;

      public ModelBonePart(ModelBone.BoneVertex[] var1, Vector3f var2) {
         this.boneVertexs = var1;
         this.vector = var2;
      }

      public void renderPart(Pose var1, VertexConsumer var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         Matrix4f var9 = var1.pose();
         Matrix3f var10 = var1.normal();
         Vector3f var11 = var10.transform(new Vector3f(this.vector.x, this.vector.y, this.vector.z));

         for (ModelBone.BoneVertex var15 : this.boneVertexs) {
            Vector3f var16 = var9.transformPosition(new Vector3f(var15.x() / TEXT_1, var15.y() / TEXT_2, var15.z() / TEXT_3));
            var2.addVertex(var16.x, var16.y, var16.z)
               .setColor(var5, var6, var7, var8)
               .setUv(var15.getU(), var15.getV())
               .setOverlay(var4)
               .setLight(var3)
               .setNormal(var11.x, var11.y, var11.z);
         }
      }
   }

   protected record BoneVertex(float x, float y, float z, float u, float v) {
      public float getV() {
         return this.v;
      }

      public float getU() {
         return this.u;
      }
   }
}
