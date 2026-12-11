package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class SmoothRotation extends Rotation {
   private final RandomDelay randomDelay;
   private final TickCooldown tickCooldown;
   private Vec3 position2;
   private float value;
   private float value2;
   private float value3;
   private boolean enabled4;
   private int count;
   private float value4;
   private static final float TEXT_1 = 15.0F;
   private static final double TEXT_2 = 0.5;
   private static final float TEXT_3 = 0.6F;
   private static final double TEXT_4 = 0.3;
   private static final float TEXT_5 = 0.5F;
   private static final double TEXT_6 = 0.5;
   private static final float TEXT_7 = 0.6F;
   private static final double TEXT_8 = 0.12;
   private static final double TEXT_9 = 0.08;
   private static final float TEXT_10 = 0.003F;
   private static final float TEXT_11 = 0.008F;
   private static final double TEXT_12 = 0.5;
   private static final double TEXT_13 = 0.5;
   private static final double TEXT_14 = 0.6F;
   private static final float TEXT_15 = 80.0F;
   private static final float TEXT_16 = 20.0F;
   private static final float TEXT_17 = 0.2F;
   private static final double TEXT_18 = 20.0;
   private static final float TEXT_19 = 0.6F;
   private static final float TEXT_20 = 0.2F;
   private static final double TEXT_21 = 20.0;
   private static final double TEXT_22 = 15.0;
   private static final float TEXT_23 = 3.0F;
   private static final float TEXT_24 = 1.2F;
   private static final float TEXT_25 = 0.98F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.4F;
   private static final float TEXT_29 = 0.9F;
   private static final float TEXT_30 = 0.985F;
   private static final float TEXT_31 = 0.01F;
   private static final float TEXT_32 = 0.98F;
   private static final float TEXT_33 = 0.015F;
   private static final float TEXT_34 = 0.8F;
   private static final float TEXT_35 = 0.15F;
   private static final float TEXT_36 = 0.75F;
   private static final float TEXT_37 = 0.15F;
   private static final float TEXT_38 = 0.3F;
   private static final float TEXT_39 = 0.7F;
   private static final float TEXT_40 = 0.3F;
   private static final float TEXT_41 = 0.7F;
   private static final float TEXT_42 = 1.02F;
   private static final float TEXT_43 = 1.02F;
   private static final float TEXT_44 = 0.002F;
   private static final float TEXT_45 = 0.005F;
   private static final double TEXT_46 = 0.5;
   private static final double TEXT_47 = 0.5;
   private static final double TEXT_48 = 0.8F;
   private static final double TEXT_49 = 0.001;
   private static final double TEXT_50 = 0.5;
   private static final double TEXT_51 = 0.1;
   private static final double TEXT_52 = 0.5;
   private static final double TEXT_53 = 0.08;
   private static final float TEXT_54 = -90.0F;
   private static final float TEXT_55 = 90.0F;

   @Override
   public Vector2f getRotationOffset() {
      LivingEntity var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      float var2 = (float)(Math.random() - TEXT_2) * mc.player.getBbWidth() * TEXT_3;
      float var3 = (float)(Math.random() - TEXT_4) * mc.player.getBbHeight() * TEXT_5;
      float var4 = (float)(Math.random() - TEXT_6) * mc.player.getBbWidth() * TEXT_7;
      Vec3 var5 = new Vec3(var2, var3, var4);
      this.position2 = this.position2.lerp(var5, TEXT_8 + Math.random() * TEXT_9);
      Vec3 var6 = mc.player.getEyePosition();
      Vec3 var7 = this.position.add(this.position2);
      Vec3 var8 = var7.subtract(var6).normalize();
      float var9 = (float)Math.toDegrees(Math.atan2(-var8.x, var8.z));
      float var10 = (float)Math.toDegrees(Math.asin(var8.y));
      return new Vector2f(var9, -var10);
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      Aura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      Minecraft var4 = Minecraft.getInstance();
      float var5 = var2.x;
      float var6 = var2.y;
      float var7 = TEXT_10 + (float)Math.random() * TEXT_11;
      var5 += (float)((Math.random() - TEXT_12) * var7);
      var6 += (float)((Math.random() - TEXT_13) * var7 * TEXT_14);
      float var8 = var1.x;
      float var9 = var1.y;
      double var10 = Mth.wrapDegrees(var5 - var8);
      double var12 = var6 - var9;
      double var14 = Math.sqrt(var10 * var10 + var12 * var12);
      if (var14 == 0.0) {
         return new Vector2f(var1.x, var1.y);
      }

      float var16 = TEXT_15 + (float)Math.random() * TEXT_16;
      float var17 = var16 * (1.0F + TEXT_17 * (float)Math.min(var14 / TEXT_18, 1.0));
      float var18 = var16 * TEXT_19 * (1.0F + TEXT_20 * (float)Math.min(var14 / TEXT_21, 1.0));
      double var19 = Math.abs(var10 / var14);
      double var21 = Math.abs(var12 / var14);
      double var23 = var17 * var19;
      double var25 = var18 * var21;
      float var27 = (float)Math.clamp(var10, -var23, var23);
      float var28 = (float)Math.clamp(var12, -var25, var25);
      float var29 = (float)Math.min(var14 / TEXT_22, 1.0);
      float var30 = var29 * var29 * (TEXT_23 - 2.0F * var29);
      var30 = Math.min(var30 * TEXT_24, TEXT_25);
      var27 *= var30;
      var28 *= var30;
      this.value = this.value * TEXT_26 + TEXT_27;
      this.value = Math.clamp(this.value, TEXT_28, TEXT_29);
      float var31 = TEXT_30 + (float)Math.random() * TEXT_31;
      float var32 = TEXT_32 + (float)Math.random() * TEXT_33;
      var27 *= var31 * (TEXT_34 + this.value * TEXT_35);
      var28 *= var32 * (TEXT_36 + this.value * TEXT_37);
      this.value2 = this.value2 * TEXT_38 + var27 * TEXT_39;
      this.value3 = this.value3 * TEXT_40 + var28 * TEXT_41;
      float var33 = Math.abs((float)var10) * TEXT_42;
      float var34 = Math.abs((float)var12) * TEXT_43;
      this.value2 = Math.clamp(this.value2, -var33, var33);
      this.value3 = Math.clamp(this.value3, -var34, var34);
      var5 = var8 + this.value2;
      var6 = var9 + this.value3;
      float var35 = TEXT_44 + (float)Math.random() * TEXT_45;
      var5 += (float)((Math.random() - TEXT_46) * var35);
      var6 += (float)((Math.random() - TEXT_47) * var35 * TEXT_48);
      if (Math.random() < TEXT_49) {
         var5 += (float)((Math.random() - TEXT_50) * TEXT_51);
         var6 += (float)((Math.random() - TEXT_52) * TEXT_53);
      }

      var6 = Math.max(TEXT_54, Math.min(TEXT_55, var6));
      return new Vector2f(MouseSensitivityModel.toSensitivity(var5), MouseSensitivityModel.toSensitivity(var6));
   }

   public SmoothRotation(Vec3 var1) {
      super(var1);
      this.randomDelay = new RandomDelay(1.0F, TEXT_1, 1.0F);
      this.tickCooldown = new TickCooldown();
      this.position2 = Vec3.ZERO;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      this.enabled4 = false;
      this.count = 0;
      this.value4 = 0.0F;
   }

   @Override
   public void reset11() {
      this.randomDelay.generateDelays();
   }

   @Override
   public boolean shouldApply() {
      return false;
   }
}
