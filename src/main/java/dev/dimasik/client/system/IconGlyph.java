package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;

public final class IconGlyph {
   private final int count;
   private final float value;
   private final float value2;
   private final float value3;
   private final float value4;
   private final float value5;
   private final float value6;
   private final float value7;
   private final float value8;
   private static final float TEXT_1 = -1.0F;
   private static final float TEXT_2 = 255.0F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 255.0F;
   private static final float TEXT_6 = -1.0F;
   private static final float TEXT_7 = 255.0F;
   private static final float TEXT_8 = 255.0F;
   private static final float TEXT_9 = 255.0F;
   private static final float TEXT_10 = 255.0F;
   private static final float TEXT_11 = -1.0F;
   private static final float TEXT_12 = 255.0F;
   private static final float TEXT_13 = 3.0F;

   public IconGlyph(MsdfFontData.MsdfGlyph var1, float var2, float var3) {
      this.count = var1.getUnicode();
      this.value5 = var1.getAdvance2();
      MsdfFontData.MsdfGlyphBounds var4 = var1.getAtlasBounds();
      if (var4 != null) {
         this.value = var4.getLeft() / var2;
         this.value2 = var4.getRight() / var2;
         this.value3 = 1.0F - var4.getTop() / var3;
         this.value4 = 1.0F - var4.getBottom() / var3;
      } else {
         this.value = this.value2 = this.value3 = this.value4 = 0.0F;
      }

      MsdfFontData.MsdfGlyphBounds var5 = var1.getPlaneBounds();
      if (var5 != null) {
         this.value7 = var5.getRight() - var5.getLeft();
         this.value8 = var5.getTop() - var5.getBottom();
         this.value6 = var5.getTop();
      } else {
         this.value7 = this.value8 = this.value6 = 0.0F;
      }
   }

   public float getValue8() {
      return this.value8;
   }

   public float drawIcon(VertexConsumer var1, float var2, float var3, float var4, int var5) {
      var4 -= this.value6 * var2;
      float var6 = this.value7 * var2;
      float var7 = this.value8 * var2;
      float var8 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var6;
      float var9 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var7;
      float var10 = TEXT_1 + var3 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var11 = 1.0F - var4 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var9;
      Vector4f var12 = ColorHelper.toVector4f(var5);
      var1.addVertex(RenderContext.getMatrix(), var10, var11, 0.0F)
         .setUv(this.value, this.value4)
         .setColor(var12.x, var12.y, var12.z, var12.w * (RenderContext.getValue() / TEXT_2));
      var1.addVertex(RenderContext.getMatrix(), var10 + var8, var11, 0.0F)
         .setUv(this.value2, this.value4)
         .setColor(var12.x, var12.y, var12.z, var12.w * (RenderContext.getValue() / TEXT_3));
      var1.addVertex(RenderContext.getMatrix(), var10 + var8, var11 + var9, 0.0F)
         .setUv(this.value2, this.value3)
         .setColor(var12.x, var12.y, var12.z, var12.w * (RenderContext.getValue() / TEXT_4));
      var1.addVertex(RenderContext.getMatrix(), var10, var11 + var9, 0.0F)
         .setUv(this.value, this.value3)
         .setColor(var12.x, var12.y, var12.z, var12.w * (RenderContext.getValue() / TEXT_5));
      return this.value5 * var2;
   }

   public float getScaledWidth(float var1) {
      return this.value7 * var1;
   }

   public int getCount() {
      return this.count;
   }

   public float draw(VertexConsumer var1, float var2, float var3, int var4, float var5, float var6, int var7, float var8, float var9) {
      var6 -= this.value6 * var2;
      float var10 = this.value7 * var2;
      float var11 = this.value8 * var2;
      float var12 = this.value5 * var2;
      if (var5 >= var9) {
         return var12;
      }

      float var13 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var10;
      float var14 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var11;
      float var15 = TEXT_11 + var5 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var16 = 1.0F - var6 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var14;
      Vector4f var17 = ColorHelper.toVector4f(var7);
      float var18 = RenderContext.getValue() / TEXT_12;
      float var19 = this.smoothstep(var5, var8, var9);
      float var20 = this.smoothstep(var5 + var10, var8, var9);
      var1.addVertex(RenderContext.getMatrix(), var15, var16, 0.0F)
         .setUv(this.value, this.value4)
         .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var19)
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var15 + var13, var16, 0.0F)
         .setUv(this.value2, this.value4)
         .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var20)
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var15 + var13, var16 + var14, 0.0F)
         .setUv(this.value2, this.value3)
         .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var20)
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var15, var16 + var14, 0.0F)
         .setUv(this.value, this.value3)
         .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var19)
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      return var12;
   }

   public float draw(VertexConsumer var1, float var2, float var3, int var4, float var5, float var6, int var7) {
      var6 -= this.value6 * var2;
      float var8 = this.value7 * var2;
      float var9 = this.value8 * var2;
      float var10 = 2.0F / Minecraft.getInstance().getWindow().getScreenWidth() * var8;
      float var11 = 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() * var9;
      float var12 = TEXT_6 + var5 * 2.0F / Minecraft.getInstance().getWindow().getScreenWidth();
      float var13 = 1.0F - var6 * 2.0F / Minecraft.getInstance().getWindow().getScreenHeight() - var11;
      Vector4f var14 = ColorHelper.toVector4f(var7);
      var1.addVertex(RenderContext.getMatrix(), var12, var13, 0.0F)
         .setUv(this.value, this.value4)
         .setColor(var14.x, var14.y, var14.z, var14.w * (RenderContext.getValue() / TEXT_7))
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var12 + var10, var13, 0.0F)
         .setUv(this.value2, this.value4)
         .setColor(var14.x, var14.y, var14.z, var14.w * (RenderContext.getValue() / TEXT_8))
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
         .setUv(this.value2, this.value3)
         .setColor(var14.x, var14.y, var14.z, var14.w * (RenderContext.getValue() / TEXT_9))
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      var1.addVertex(RenderContext.getMatrix(), var12, var13 + var11, 0.0F)
         .setUv(this.value, this.value3)
         .setColor(var14.x, var14.y, var14.z, var14.w * (RenderContext.getValue() / TEXT_10))
         .setUv1(Math.round(var3), var4)
         .setUv2(0, 0);
      return this.value5 * var2;
   }

   public float scaleValue(float var1) {
      return this.value5 * var1;
   }

   public Vector4f getBounds() {
      return new Vector4f(this.value, this.value3, this.value2, this.value4);
   }

   public float getValue6() {
      return this.value6;
   }

   private float smoothstep(float var1, float var2, float var3) {
      if (var1 <= var2) {
         return 1.0F;
      }

      if (var1 >= var3) {
         return 0.0F;
      }

      float var4 = (var3 - var1) / (var3 - var2);
      return var4 * var4 * (TEXT_13 - 2.0F * var4);
   }
}
