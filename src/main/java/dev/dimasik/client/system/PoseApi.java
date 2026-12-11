package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class PoseApi {
   @FieldName("PI")
   public double amount;
   private static final double amount2 = (float) Math.PI;

   @FieldName("rotateY")
   public void rotateY(PoseStack var1, double var2) {
      var1.mulPose(Axis.YP.rotationDegrees((float)var2));
   }

   @FieldName("clamp")
   public double clamp(double var1, double var3, double var5) {
      return Math.clamp(var1, var3, var5);
   }

   @FieldName("pow")
   public double pow(double var1, double var3) {
      return Math.pow(var1, var3);
   }

   @FieldName("cos")
   public double cos(double var1) {
      return Math.cos(var1);
   }

   @FieldName("abs")
   public double absolute(double var1) {
      return Math.abs(var1);
   }

   @FieldName("moveX")
   public void translateX(PoseStack var1, double var2) {
      var1.translate(var2, 0.0, 0.0);
   }

   @FieldName("push")
   public void push(PoseStack var1) {
      var1.pushPose();
   }

   @FieldName("moveY")
   public void translateY(PoseStack var1, double var2) {
      var1.translate(0.0, var2, 0.0);
   }

   @FieldName
   public double round(double var1) {
      return Math.round(var1);
   }

   @FieldName("moveZ")
   public void translateZ(PoseStack var1, double var2) {
      var1.translate(0.0, 0.0, var2);
   }

   @FieldName
   public double ceil(double var1) {
      return Math.ceil(var1);
   }

   @FieldName("rotateZ")
   public void rotateAround2(PoseStack var1, double var2, double var4, double var6, double var8) {
      var1.rotateAround(Axis.ZP.rotationDegrees((float)var2), (float)var4, (float)var6, (float)var8);
   }

   @FieldName("translate")
   public void translate(PoseStack var1, double var2, double var4, double var6) {
      var1.translate(var2, var4, var6);
   }

   @FieldName("shear")
   public void applyShear(PoseStack var1, double var2, double var4, double var6) {
      Matrix4f var8 = new Matrix4f(
         1.0F, (float)var2, (float)var2, 0.0F, (float)var4, 1.0F, (float)var4, 0.0F, (float)var6, (float)var6, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F
      );
      var1.last().pose().mul(var8);
   }

   @FieldName("pop")
   public void popPose(PoseStack var1) {
      var1.popPose();
   }

   @FieldName
   public double floor(double var1) {
      return Math.floor(var1);
   }

   @FieldName("rotateX")
   public void rotateX(PoseStack var1, double var2) {
      var1.mulPose(Axis.XP.rotationDegrees((float)var2));
   }

   @FieldName("scale")
   public void scalePose(PoseStack var1, double var2, double var4, double var6) {
      var1.scale((float)var2, (float)var4, (float)var6);
   }

   public PoseApi() {
      this.amount = amount2;
   }

   @FieldName("sin")
   public double sin(double var1) {
      return Math.sin(var1);
   }

   @FieldName("rotateY")
   public void rotateAroundY(PoseStack var1, double var2, double var4, double var6, double var8) {
      var1.rotateAround(Axis.YP.rotationDegrees((float)var2), (float)var4, (float)var6, (float)var8);
   }

   @FieldName("rotateX")
   public void rotateAround(PoseStack var1, double var2, double var4, double var6, double var8) {
      var1.rotateAround(Axis.XP.rotationDegrees((float)var2), (float)var4, (float)var6, (float)var8);
   }

   @FieldName("lerp")
   public double lerp(double var1, double var3, double var5) {
      return Mth.lerp(var1, var3, var5);
   }

   @FieldName("rotateZ")
   public void rotateZ(PoseStack var1, double var2) {
      var1.mulPose(Axis.ZP.rotationDegrees((float)var2));
   }
}
