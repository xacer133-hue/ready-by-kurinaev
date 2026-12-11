package dev.dimasik.client.system;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public final class MotionBlurHistory {
   public static final long TEXT_1 = 16666666L;
   private static final long TEXT_2 = 250000000L;
   private static final int TEXT_3 = 128;
   private final MotionBlurHistory.MotionBlurFrame[] motionBlurFrames = new MotionBlurHistory.MotionBlurFrame[128];
   private final MotionBlurHistory.MotionBlurFrame motionBlurFrame = new MotionBlurHistory.MotionBlurFrame();
   private final Matrix4f matrix2 = new Matrix4f();
   private int count;
   private int count2;
   private static final long TEXT_4 = 250000000L;
   private static final double TEXT_5 = 64.0;
   private static final long TEXT_6 = 16666666L;
   private static final float TEXT_7 = 180.0F;
   private static final float TEXT_8 = 360.0F;
   private static final float TEXT_9 = 360.0F;

   public void clear() {
      this.count = 0;
      this.count2 = 0;
   }

   public Matrix4fc getMatrix2() {
      return this.matrix2;
   }

   public Matrix4fc getMatrix() {
      return this.motionBlurFrame.matrix;
   }

   public float getAmount() {
      return this.motionBlurFrame.value;
   }

   public float getFrameValue() {
      return this.motionBlurFrame.value2;
   }

   private MotionBlurHistory.MotionBlurFrame getFrame(int var1) {
      return this.motionBlurFrames[(this.count + var1) % 128];
   }

   public Vector3dc getVector() {
      return this.motionBlurFrame.vector3d;
   }

   public boolean pushFrame(long var1, Matrix4fc var3, Matrix4fc var4, double var5, double var7, double var9, float var11, float var12) {
      if (var3.isFinite()
         && var4.isFinite()
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && Float.isFinite(var11)
         && Float.isFinite(var12)) {
         if (this.count2 > 0) {
            MotionBlurHistory.MotionBlurFrame var13 = this.getFrame(this.count2 - 1);
            if (var1 <= var13.time || var1 - var13.time > TEXT_4 || var13.vector3d.distanceSquared(var5, var7, var9) > TEXT_5) {
               this.clear();
            }
         }

         int var22 = (this.count + this.count2) % 128;
         MotionBlurHistory.MotionBlurFrame var14 = this.motionBlurFrames[var22];
         if (var14 == null) {
            this.motionBlurFrames[var22] = var14 = new MotionBlurHistory.MotionBlurFrame();
         }

         var14.time = var1;
         var14.matrix.set(var3);
         var4.getNormalizedRotation(var14.quaterniond);
         var14.vector3d.set(var5, var7, var9);
         var14.value = var11;
         var14.value2 = var12;
         if (this.count2 == 128) {
            this.count = (this.count + 1) % 128;
         } else {
            this.count2++;
         }

         if (this.count2 < 2) {
            return false;
         }

         long var15;
         for (var15 = var1 - TEXT_6; this.count2 > 2 && this.getFrame(1).time <= var15; this.count2--) {
            this.count = (this.count + 1) % 128;
         }

         MotionBlurHistory.MotionBlurFrame var17 = this.getFrame(0);
         MotionBlurHistory.MotionBlurFrame var18 = this.getFrame(1);
         double var19 = Math.clamp((double)(var15 - var17.time) / (var18.time - var17.time), 0.0, 1.0);
         var17.matrix.lerp(var18.matrix, (float)var19, this.motionBlurFrame.matrix);
         var17.quaterniond.slerp(var18.quaterniond, var19, this.motionBlurFrame.quaterniond).normalize();
         this.motionBlurFrame.quaterniond.get(this.matrix2);
         var17.vector3d.lerp(var18.vector3d, var19, this.motionBlurFrame.vector3d);
         float var21 = var18.value - var17.value;
         var21 -= (float)Math.floor((var21 + TEXT_7) / TEXT_8) * TEXT_9;
         this.motionBlurFrame.value = var17.value + var21 * (float)var19;
         this.motionBlurFrame.value2 = var17.value2 + (var18.value2 - var17.value2) * (float)var19;
         return true;
      } else {
         this.clear();
         return false;
      }
   }

   private static final class MotionBlurFrame {
      public long time;
      public final Matrix4f matrix = new Matrix4f();
      public final Quaterniond quaterniond = new Quaterniond();
      public final Vector3d vector3d = new Vector3d();
      public float value;
      public float value2;

      public MotionBlurFrame() {
      }
   }
}
