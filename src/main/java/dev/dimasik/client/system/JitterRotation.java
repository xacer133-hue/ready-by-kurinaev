package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class JitterRotation extends Rotation {
   private float value;
   private static final float TEXT_1 = 0.08F;
   private static final float TEXT_2 = 0.02F;
   private static final float TEXT_3 = 0.01F;
   private static final double TEXT_4 = 0.01;
   private static final double TEXT_5 = 0.5;
   private static final double TEXT_6 = 0.015;
   private static final double TEXT_7 = 0.3;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 0.4F;
   private static final float TEXT_10 = 0.5F;
   private static final float TEXT_11 = 0.2F;
   private static final float TEXT_12 = 90.0F;
   private static final float TEXT_13 = 90.0F;
   private static final float TEXT_14 = 20.0F;
   private static final long TEXT_15 = 10000L;
   private static final float TEXT_16 = 375.0F;
   private static final float TEXT_17 = 3.14F;
   private static final double amount = Math.PI;
   private static final float TEXT_18 = 7.23F;
   private static final long TEXT_19 = 10000L;
   private static final float TEXT_20 = 425.0F;
   private static final float TEXT_21 = 3.14F;
   private static final double amount2 = Math.PI;
   private static final float TEXT_22 = 15.2F;

   public JitterRotation(Vec3 var1) {
      super(var1);
   }

   @Override
   public void reset4() {
      this.value = 0.0F;
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      Aura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      double var4 = Mth.wrapDegrees(var2.x - var1.x);
      double var6 = var2.y - var1.y;
      float var11 = (TEXT_1 + ((float)Math.random() * TEXT_2 - TEXT_3)) * var3.getUskorenie().getValue();
      this.value += var11;
      this.value = Math.clamp(this.value, 0.0F, 1.0F);
      float var10 = this.value;
      float var12 = 0.0F;
      float var13 = 0.0F;
      LivingEntity var14 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      if (mc.hitResult instanceof EntityHitResult var15 && var15.getEntity() == var14 && !this.enabled3) {
         this.value = 0.0F;
         var10 = 0.0F;
      } else {
         var12 = (float)(Math.sin(System.currentTimeMillis() * TEXT_4) * TEXT_5);
         var13 = (float)(Math.cos(System.currentTimeMillis() * TEXT_6) * TEXT_7);
         if (Math.abs(var4) > 1.0 || Math.abs(var6) > 1.0) {
            var12 += ((float)Math.random() - TEXT_8) * TEXT_9;
            var13 += ((float)Math.random() - TEXT_10) * TEXT_11;
         }
      }

      float var36 = TEXT_12;
      float var37 = TEXT_13;
      float var17 = new Random().nextFloat(TEXT_14);
      double var18 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var18 == 0.0) {
         return new Vector2f(var1.x, var1.y);
      }

      double var20 = Math.abs(var4 / var18);
      double var22 = Math.abs(var6 / var18);
      double var24 = (var36 + var17) * var20;
      double var26 = (var37 + var17) * var22;
      float var28 = (float)Math.max(Math.min(var4, var24), -var24) + var12;
      float var29 = (float)Math.max(Math.min(var6, var26), -var26) + var13;
      float var8 = var1.x + var28 * var10;
      float var9 = var1.y + var29 * var10;
      float var30 = (float)(System.currentTimeMillis() % TEXT_15) / TEXT_16;
      float var31 = (float)Math.sin(var30 * TEXT_17 * amount) * TEXT_18;
      var8 += !this.enabled3 ? var31 : 0.0F;
      float var32 = (float)(System.currentTimeMillis() % TEXT_19) / TEXT_20;
      float var33 = (float)Math.sin(var32 * TEXT_21 * amount2) * TEXT_22;
      var9 += !this.enabled3 ? var33 : 0.0F;
      return new Vector2f(SensitivityHelper.snapSensitivity(var8), SensitivityHelper.snapSensitivity(var9));
   }
}
