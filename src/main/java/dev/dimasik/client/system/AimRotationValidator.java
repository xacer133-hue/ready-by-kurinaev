package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class AimRotationValidator implements MinecraftAccess {
   private static final AimRotationValidator aimRotationValidator = new AimRotationValidator();
   private static final int TEXT_7 = 2;
   private static final int TEXT_8 = 1;
   private static final int TEXT_9 = 2;
   private static final int TEXT_10 = 30;
   private static final int TEXT_11 = -100;
   private final Object[] objects = new Object[2];
   private final int[] counts = new int[]{-100, -100};
   private final AimRotationValidator.AimRotationSmoother aimRotationSmoother = new AimRotationValidator.AimRotationSmoother();
   private int count = -100;
   private int count2 = -100;
   private Object object;
   private Object object2;
   private static final double TEXT_12 = 90.0;
   private static final float TEXT_13 = -90.0F;
   private static final float TEXT_14 = 90.0F;

   private boolean validate(Object var1, Vector2f var2, Vec3 var3) {
      int var4 = mc.player.tickCount;
      if (var4 < this.count2) {
         this.reset();
      }

      this.count2 = var4;
      int var5 = this.register(var1);
      if (var5 != -1) {
         this.counts[var5] = var4;
      }

      if (this.count == var4) {
         return false;
      } else {
         Object var6 = var5 == -1 ? null : this.objects[1 - var5];
         if (var6 != null && this.isWithinTolerance(1 - var5, var4) && this.object != null && this.object != var1) {
            return false;
         } else {
            this.count = var4;
            this.object = var6;
            this.aimRotationSmoother.setPosition(var3);
            this.aimRotationSmoother.setOffset(var2.x, var2.y);
            TargetManager var7 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
            boolean var8 = var7.requestRotation(this.aimRotationSmoother, 2, 30);
            if (var8 && var7.getRotation() == this.aimRotationSmoother) {
               this.object2 = var1;
               Vector2f var9 = this.aimRotationSmoother.calculateRotation(new Vector2f(mc.player.getYRot(), mc.player.getXRot()), this.aimRotationSmoother.getRotationOffset());
               DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset5().set(var9);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public static AimRotationValidator getAimRotationValidator() {
      return aimRotationValidator;
   }

   public boolean isOwner(Object var1) {
      return this.object2 == var1 && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation() == this.aimRotationSmoother;
   }

   public boolean validate(Object var1, Vector2f var2) {
      return var1 != null && var2 != null && mc.player != null ? this.validate(var1, var2, mc.player.getEyePosition()) : false;
   }

   private AimRotationValidator() {
   }

   private boolean isWithinTolerance(int var1, int var2) {
      int var3 = var2 - this.counts[var1];
      return var3 >= 0 && var3 <= 1;
   }

   public void reset() {
      this.counts[0] = -100;
      this.counts[1] = -100;
      this.count = -100;
      this.object = null;
      this.object2 = null;
   }

   private int register(Object var1) {
      int var2 = this.indexOf(var1);
      if (var2 != -1) {
         return var2;
      }

      for (int var3 = 0; var3 < 2; var3++) {
         if (this.objects[var3] == null) {
            this.objects[var3] = var1;
            return var3;
         }
      }

      return -1;
   }

   private Vector2f computeAngles(Vec3 var1) {
      Vec3 var2 = var1.subtract(mc.player.getEyePosition());
      float var3 = (float)(Math.toDegrees(Math.atan2(var2.z, var2.x)) - TEXT_12);
      float var4 = (float)(-Math.toDegrees(Math.atan2(var2.y, Math.sqrt(var2.x * var2.x + var2.z * var2.z))));
      return new Vector2f(Mth.wrapDegrees(var3), Mth.clamp(var4, TEXT_13, TEXT_14));
   }

   public boolean isValid(Object var1, Vec3 var2) {
      return var1 != null && var2 != null && mc.player != null ? this.validate(var1, this.computeAngles(var2), var2) : false;
   }

   public void removeEntry(Object var1) {
      int var2 = this.indexOf(var1);
      if (var2 != -1) {
         this.objects[var2] = null;
         this.counts[var2] = -100;
      }

      if (this.object == var1) {
         this.object = null;
      }

      if (this.object2 == var1) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.aimRotationSmoother);
         DimasikClient.getDimasikClient().getSystemRegistry().getManager().clearRotation(this.aimRotationSmoother);
         this.object2 = null;
      }
   }

   private int indexOf(Object var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         if (this.objects[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   private static final class AimRotationSmoother extends Rotation {
      public final Vector2f offset = new Vector2f();
      public static final float TEXT_1 = -90.0F;
      public static final float TEXT_2 = 90.0F;
      public static final float TEXT_3 = 180.0F;
      public static final float TEXT_4 = 180.0F;
      public static final float value = 1.0E-6F;
      public static final float TEXT_5 = -90.0F;
      public static final float TEXT_6 = 90.0F;

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         float var3 = Mth.wrapDegrees(var2.x - var1.x);
         float var4 = var2.y - var1.y;
         float var5 = Math.abs(var3) + Math.abs(var4);
         float var6 = var5 == 0.0F ? 0.0F : Math.abs(var3 / var5) * TEXT_3;
         float var7 = var5 == 0.0F ? 0.0F : Math.abs(var4 / var5) * TEXT_4;
         float var8 = MouseSensitivityModel.getSensitivity3();
         float var9 = Mth.clamp(var3, -var6, var6);
         float var10 = Mth.clamp(var4, -var7, var7);
         if (var8 > value) {
            var9 = Math.round(var9 / var8) * var8;
            var10 = Math.round(var10 / var8) * var8;
         }

         float var11 = var1.x + var9;
         float var12 = Mth.clamp(var1.y + var10, TEXT_5, TEXT_6);
         return new Vector2f(var11, var12);
      }

      public AimRotationSmoother() {
         super(null);
         this.setEnabled(false);
         this.setEnabled2(true);
      }

      public void setOffset(float var1, float var2) {
         this.offset.set(Mth.wrapDegrees(var1), Mth.clamp(var2, TEXT_1, TEXT_2));
      }

      @Override
      public void reset4() {
         this.offset.zero();
         this.position = null;
         this.enabled3 = false;
      }

      @Override
      public Vector2f getRotationOffset() {
         return new Vector2f(this.offset);
      }
   }
}
