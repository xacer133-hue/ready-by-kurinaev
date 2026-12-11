package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class PlayerWingAnimator implements MinecraftAccess {
   private static final Set<String> textSet = Set.of(
      PlayerWingAnimator.FLY_ROPE_LEFT, PlayerWingAnimator.FLY_ROPE_RIGHT, PlayerWingAnimator.FLY_ROPE_LEFT2, PlayerWingAnimator.FLY_ROPE_RIGHT2
   );
   private static final Set<String> textSet2 = Set.of(PlayerWingAnimator.ROPE_SPIN, PlayerWingAnimator.LEFT_HANDLE, PlayerWingAnimator.RIGHT_HANDLE);
   private final Random random = new Random();
   private double amount;
   private double amount2;
   private double amount3;
   private double amount4;
   private double amount5;
   private double amount6;
   private float value;
   private float value2;
   private float value3;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private double amount7 = 1.0;
   private float value4;
   private String text;
   private Vec3 position;
   private int count;
   private static final String IDLE = "idle";
   private static final String IDLE2 = "idle";
   private static final double TEXT_1 = 20.0;
   private static final float TEXT_2 = 0.01F;
   private static final double TEXT_3 = 324.0;
   private static final double TEXT_4 = 0.22;
   private static final double TEXT_5 = 0.06;
   private static final double TEXT_6 = 1.4;
   private static final double TEXT_7 = 0.02;
   private static final double TEXT_8 = 0.22;
   private static final double TEXT_9 = 0.48;
   private static final double TEXT_10 = 0.42;
   private static final double TEXT_11 = 0.35;
   private static final double TEXT_12 = 1.6;
   private static final double TEXT_13 = 0.04;
   private static final double TEXT_14 = 0.42;
   private static final double TEXT_15 = 0.78;
   private static final double TEXT_16 = 0.03;
   private static final double TEXT_17 = 0.08;
   private static final double TEXT_18 = 0.42;
   private static final double TEXT_19 = 0.35;
   private static final double TEXT_20 = 0.12;
   private static final double TEXT_21 = 0.22;
   private static final double TEXT_22 = 2.2;
   private static final double TEXT_23 = 1.45;
   private static final double TEXT_24 = 0.16;
   private static final double TEXT_25 = 0.06;
   private static final double TEXT_26 = 0.16;
   private static final double TEXT_27 = 12.0;
   private static final double TEXT_28 = 5.0;
   private static final double TEXT_29 = 7.0;
   private static final double TEXT_30 = 3.4;
   private static final double TEXT_31 = 1.8;
   private static final double TEXT_32 = 10.0;
   private static final double TEXT_33 = 2.4;
   private static final double TEXT_34 = 6.0;
   private static final double TEXT_35 = 1.5;
   private static final double TEXT_36 = 0.9;
   private static final double TEXT_37 = 1.1;
   private static final double TEXT_38 = 1.2;
   private static final double TEXT_39 = 0.2;
   private static final double TEXT_40 = 1.2;
   private static final double TEXT_41 = 2.8;
   private static final double TEXT_42 = 2.2;
   private static final double TEXT_43 = 0.25;
   private static final double TEXT_44 = 1.4;
   private static final double TEXT_45 = 0.18;
   private static final double TEXT_46 = 0.08;
   private static final double TEXT_47 = 1.05;
   private static final double TEXT_48 = 1.5;
   private static final double TEXT_49 = 0.12;
   private static final double TEXT_50 = 0.03;
   private static final double TEXT_51 = 0.04;
   private static final double TEXT_52 = 0.06;
   private static final double TEXT_53 = 0.62;
   private static final double TEXT_54 = 1.3;
   private static final double TEXT_55 = 0.16;
   private static final double TEXT_56 = 1.05;
   private static final double TEXT_57 = 0.1;
   private static final double TEXT_58 = 0.08;
   private static final double TEXT_59 = 0.95;
   private static final double TEXT_60 = 1.9;
   private static final double TEXT_61 = 0.08;
   private static final double TEXT_62 = 0.02;
   private static final double TEXT_63 = 0.012;
   private static final double amount8 = 1.0E-4;
   private static final double TEXT_64 = 0.001;
   private static final double TEXT_65 = 0.04;
   private static final double TEXT_66 = 0.02;
   private static final float TEXT_67 = 14.0F;
   private static final float TEXT_68 = 6.0F;
   private static final double TEXT_69 = 0.045;
   private static final double TEXT_70 = 0.012;
   private static final double TEXT_71 = 0.045;
   private static final float TEXT_72 = 18.0F;
   private static final float TEXT_73 = 5.0F;
   private static final String FLY = "fly";
   private static final String IDLE3 = "idle";
   private static final double TEXT_74 = 1.4;
   private static final String RUN = "run";
   private static final String WALK = "walk";
   private static final double amount9 = 1.0E-4;
   private static final float value5 = (float) (Math.PI / 180.0);
   private static final double TEXT_75 = 1.55;
   private static final double TEXT_76 = 1.25;
   private static final double TEXT_77 = 1.35;
   private static final double TEXT_78 = 0.7;
   private static final double TEXT_79 = 0.8;
   private static final double TEXT_80 = 0.5;
   private static final double TEXT_81 = 4.2;
   private static final double TEXT_82 = 0.5;
   private static final double TEXT_83 = 2.4;
   private static final double TEXT_84 = 0.35;
   private static final double TEXT_85 = 3.4;
   private static final double TEXT_86 = 0.35;
   private static final double TEXT_87 = 1.35;
   private static final double TEXT_88 = 0.22;
   private static final double TEXT_89 = 0.32;
   private static final double TEXT_90 = 0.4225;
   private static final double amount10 = 1.0E-4;
   private static final float value6 = (float) (Math.PI / 180.0);
   private static final double TEXT_91 = 0.65;
   private static final double TEXT_92 = 0.4225;
   private static final double amount11 = 1.0E-4;
   private static final float value7 = (float) (Math.PI / 180.0);
   private static final double TEXT_93 = 0.65;
   private static final double amount12 = Double.MAX_VALUE;
   private static final double TEXT_94 = 3.0;
   private static final double TEXT_95 = 0.4;
   private static final float TEXT_96 = 90.0F;
   private static final String FLY_ROPE_LEFT = "fly_rope_left";
   private static final String FLY_ROPE_RIGHT = "fly_rope_right";
   private static final String FLY_ROPE_LEFT2 = "fly_rope_left_tip";
   private static final String FLY_ROPE_RIGHT2 = "fly_rope_right_tip";
   private static final String ROPE_SPIN = "rope_spin";
   private static final String LEFT_HANDLE = "left_handle";
   private static final String RIGHT_HANDLE = "right_handle";

   public void reset() {
      this.enabled = false;
      this.position = null;
      this.enabled2 = false;
      this.enabled3 = false;
      this.text = IDLE2;
      this.value4 = 0.0F;
   }

   private Vec3 clampWingPosition(Vec3 var1, Player var2) {
      double var3 = var1.x - var2.getX();
      double var5 = var1.z - var2.getZ();
      double var7 = var3 * var3 + var5 * var5;
      if (var7 >= TEXT_92) {
         return var1;
      }

      double var9 = Math.sqrt(var7);
      if (var9 < amount11) {
         float var11 = var2.getYRot() * value7;
         var3 = -Mth.sin(var11);
         var5 = Mth.cos(var11);
         var9 = 1.0;
      }

      double var13 = TEXT_93 / var9;
      return new Vec3(var2.getX() + var3 * var13, var1.y, var2.getZ() + var5 * var13);
   }

   private void setPosition(Vec3 var1) {
      this.amount = this.amount4 = var1.x;
      this.amount2 = this.amount5 = var1.y;
      this.amount3 = this.amount6 = var1.z;
      this.position = var1;
   }

   private Vec3 getMoveDirection(Player var1, boolean var2) {
      Vec3 var3 = new Vec3(var1.getDeltaMovement().x, 0.0, var1.getDeltaMovement().z);
      Vec3 var4;
      if (var3.lengthSqr() < amount9) {
         float var5 = var1.getYRot() * value5;
         var4 = new Vec3(-Mth.sin(var5), 0.0, Mth.cos(var5));
      } else {
         var4 = var3.normalize();
      }

      Vec3 var16 = new Vec3(-var4.z, 0.0, var4.x);
      double var6 = var2 ? (var1.isFallFlying() ? TEXT_75 : TEXT_76) : TEXT_77;
      double var8 = (var2 ? TEXT_78 : TEXT_79) * this.count;
      double var10 = var2
         ? Math.clamp(TEXT_80 + var1.getDeltaMovement().length() * TEXT_81, TEXT_82, TEXT_83)
         : Math.clamp(TEXT_84 + var3.length() * TEXT_85, TEXT_86, TEXT_87);
      Vec3 var12 = var1.position().add(var4.scale(var10));
      Vec3 var13 = var12.subtract(var4.scale(var6)).add(var16.scale(var8));
      if (var2) {
         double var14 = var1.isFallFlying() ? TEXT_88 : TEXT_89;
         return new Vec3(var13.x, var1.getY() + var14, var13.z);
      } else {
         return this.clampWingPosition(new Vec3(var13.x, this.findGroundY(var13.x, var13.z, var1.getY()), var13.z), var1);
      }
   }

   private double lerp(float var1) {
      return Mth.lerp(var1, this.amount5, this.amount2);
   }

   private void updateWings(Player var1) {
      Vec3 var2 = new Vec3(this.amount, this.amount2, this.amount3);
      double var3 = var2.distanceToSqr(var1.position());
      double var5 = Math.sqrt(var3);
      double var7 = var1.getDeltaMovement().horizontalDistance();
      boolean var9 = var1.isFallFlying() || var1.getAbilities().flying;
      Vec3 var10 = this.getMoveDirection(var1, var9);
      if (var3 > TEXT_3) {
         this.setPosition(var10);
         this.updateWing(var10, 0.0, false, var9, 1.0);
      } else {
         double var11 = var9
            ? Math.clamp(TEXT_4 + var1.getDeltaMovement().length() * TEXT_5 + Math.max(0.0, var5 - TEXT_6) * TEXT_7, TEXT_8, TEXT_9)
            : Math.clamp(TEXT_10 + var7 * TEXT_11 + Math.max(0.0, var5 - TEXT_12) * TEXT_13, TEXT_14, TEXT_15);
         this.position = this.position == null ? var10 : this.position.lerp(var10, var11);
         Vec3 var13 = this.position.subtract(var2);
         double var14 = Math.hypot(var13.x, var13.z);
         double var16 = var13.length();
         boolean var18 = var7 > TEXT_16 || Math.abs(var1.getDeltaMovement().y) > TEXT_17;
         boolean var19 = var14 < TEXT_18 && Math.abs(var13.y) < TEXT_19;
         if (!var9 && var19 && !var18) {
            this.updateWing(this.applyGroundOffset(var2, var1.getY()), 0.0, false, false, 1.0);
         } else {
            MobEffectInstance var20 = var1.getEffect(MobEffects.SPEED);
            int var21 = var20 != null ? var20.getAmplifier() + 1 : 0;
            if (var9) {
               boolean var28 = var16 > TEXT_20 || var18;
               double var23 = Math.clamp(
                  TEXT_21
                     + var1.getDeltaMovement().length() * (var1.isFallFlying() ? TEXT_22 : TEXT_23)
                     + Math.max(0.0, var5 - 1.0) * TEXT_24
                     + var21 * TEXT_25,
                  TEXT_26,
                  var1.isFallFlying()
                     ? (var5 > TEXT_27 ? TEXT_28 : (var5 > TEXT_29 ? TEXT_30 : TEXT_31))
                     : (var5 > TEXT_32 ? TEXT_33 : (var5 > TEXT_34 ? TEXT_35 : TEXT_36))
               );
               double var25 = Math.clamp(
                  TEXT_37 + Math.max(0.0, var5 - TEXT_38) * TEXT_39 + var1.getDeltaMovement().length() * TEXT_40, 1.0, var1.isFallFlying() ? TEXT_41 : TEXT_42
               );
               this.updateWing(this.position, var23, var28, true, var25);
               this.update(var1);
            } else {
               double var22 = Math.clamp((var14 - TEXT_43) / TEXT_44, TEXT_45, 1.0);
               double var24 = Math.clamp(
                     TEXT_46 + var7 * TEXT_47 + Math.max(0.0, var5 - TEXT_48) * TEXT_49 + var21 * TEXT_50 + (var1.isSprinting() ? TEXT_51 : 0.0),
                     TEXT_52,
                     TEXT_53
                  )
                  * var22;
               double var26 = Math.clamp(
                  1.0 + Math.max(0.0, var5 - TEXT_54) * TEXT_55 + var7 * TEXT_56 + var21 * TEXT_57 + (var1.isSprinting() ? TEXT_58 : 0.0), TEXT_59, TEXT_60
               );
               this.updateWing(this.position, var24, var14 > TEXT_61 || var18, false, var26);
               this.update(var1);
            }
         }
      }
   }

   private static float stepAngle(float var0, float var1, float var2) {
      return var0 + Mth.clamp(Mth.wrapDegrees(var1 - var0), -var2, var2);
   }

   public PlayerWingAnimator() {
      this.text = IDLE;
      this.count = 1;
   }

   private static float computeAngle(double var0, double var2) {
      return (float)Math.toDegrees(Mth.atan2(var2, var0)) - TEXT_96;
   }

   public void render(PoseStack var1, GeometryBatch var2, Vec3 var3, float var4, PetCosmetic var5, float var6) {
      if (this.enabled && var5 != null && !(var6 < TEXT_2)) {
         BedrockAnimation var7 = var5.clip(this.text);
         RenderType var8 = RenderTypes.entityCutout(var5.texture());
         VertexConsumer var9 = var2.getConsumer(var8);
         var1.pushPose();
         var1.translate(this.lerp4(var4) - var3.x, this.lerp(var4) - var3.y, this.getLerped(var4) - var3.z);
         var1.mulPose(Axis.YP.rotationDegrees(-this.lerpYaw(var4)));
         float var10 = var5.scale();
         var1.scale(var10, var10, var10);
         CuboidModelRenderer.renderModel(
            var1, var9, var5.model(), var7, this.value4, this.getPackedLight(), OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, var6, this.enabled3 ? textSet2 : textSet
         );
         var1.popPose();
         if (var2 instanceof GeometryBatch.GeometryBatchImpl var11) {
            var11.flush(var8);
         }
      }
   }

   public void update4(Player var1) {
      if (var1 != null && mc.level != null) {
         if (!this.enabled) {
            this.resetWing(var1);
         }

         this.amount4 = this.amount;
         this.amount5 = this.amount2;
         this.amount6 = this.amount3;
         this.value2 = this.value;
         this.updateWings(var1);
         this.value4 = this.value4 + (float)(this.amount7 / TEXT_1);
      } else {
         this.reset();
      }
   }

   private void resetWing(Player var1) {
      this.count = this.random.nextBoolean() ? 1 : -1;
      Vec3 var2 = this.getMoveDirection(var1, var1.isFallFlying() || var1.getAbilities().flying);
      this.amount = this.amount4 = var2.x;
      this.amount2 = this.amount5 = var2.y;
      this.amount3 = this.amount6 = var2.z;
      this.value = this.value2 = this.value3 = var1.getYRot();
      this.position = var2;
      this.enabled = true;
   }

   private double findGroundY(double var1, double var3, double var5) {
      ClientLevel var7 = mc.level;
      if (var7 == null) {
         return var5;
      }

      int var8 = Mth.floor(var1);
      int var9 = Mth.floor(var3);
      int var10 = Mth.floor(var5) + 2;
      int var11 = Mth.floor(var5) - 8;
      MutableBlockPos var12 = new MutableBlockPos(var8, var10, var9);
      double var13 = var5;
      double var15 = amount12;

      for (int var17 = var10; var17 >= var11; var17--) {
         var12.setY(var17);
         BlockState var18 = var7.getBlockState(var12);
         if (!var18.is(BlockTags.LEAVES)) {
            VoxelShape var19 = var18.getCollisionShape(var7, var12);
            if (!var19.isEmpty()) {
               double var20 = var17 + var19.max(net.minecraft.core.Direction.Axis.Y);
               double var22 = Math.abs(var20 - var5);
               if (var22 < var15) {
                  var15 = var22;
                  var13 = var20;
               }
            }
         }
      }

      return var15 <= TEXT_94 ? var13 : var5;
   }

   private void updateWing(Vec3 var1, double var2, boolean var4, boolean var5, double var6) {
      this.enabled3 = var5;
      this.amount7 = var6;
      Vec3 var8 = new Vec3(this.amount, this.amount2, this.amount3);
      Vec3 var9 = var1.subtract(var8);
      double var10 = Math.hypot(var9.x, var9.z);
      double var12 = var9.length();
      if (var5) {
         if (var4 && var12 > TEXT_62) {
            double var14 = Math.min(var12, Math.max(TEXT_63, var2));
            Vec3 var16 = var9.normalize().scale(var14);
            this.amount = this.amount + var16.x;
            this.amount2 = this.amount2 + var16.y;
            this.amount3 = this.amount3 + var16.z;
            if (var10 > amount8) {
               this.value3 = computeAngle(var9.x, var9.z);
            }
         } else if (Math.abs(var9.y) > TEXT_64) {
            this.amount2 = this.amount2 + Math.copySign(Math.min(Math.abs(var9.y), TEXT_65), var9.y);
         }

         this.enabled2 = var4 && var12 > TEXT_66;
         this.value = stepAngle(this.value, this.value3, this.enabled2 ? TEXT_67 : TEXT_68);
      } else {
         if (var4 && var10 > TEXT_69) {
            this.value3 = computeAngle(var9.x, var9.z);
            double var17 = Math.min(var10, Math.max(TEXT_70, var2));
            this.amount = this.amount + var9.x / var10 * var17;
            this.amount3 = this.amount3 + var9.z / var10 * var17;
         }

         this.amount2 = this.findGroundY(this.amount, this.amount3, var1.y);
         this.enabled2 = var4 && var10 > TEXT_71;
         this.value = stepAngle(this.value, this.value3, this.enabled2 ? TEXT_72 : TEXT_73);
      }

      String var18 = this.enabled3 ? FLY : (!this.enabled2 ? IDLE3 : (this.amount7 >= TEXT_74 ? RUN : WALK));
      if (!var18.equals(this.text)) {
         this.text = var18;
         this.value4 = 0.0F;
      }
   }

   private float lerpYaw(float var1) {
      return Mth.rotLerp(var1, this.value2, this.value);
   }

   private double lerp4(float var1) {
      return Mth.lerp(var1, this.amount4, this.amount);
   }

   private double getLerped(float var1) {
      return Mth.lerp(var1, this.amount6, this.amount3);
   }

   private int getPackedLight() {
      if (mc.level == null) {
         return LightCoordsUtil.pack(15, 15);
      }

      BlockPos var1 = BlockPos.containing(this.amount, this.amount2 + TEXT_95, this.amount3);
      return LightCoordsUtil.pack(mc.level.getBrightness(LightLayer.BLOCK, var1), mc.level.getBrightness(LightLayer.SKY, var1));
   }

   private void update(Player var1) {
      double var2 = this.amount - var1.getX();
      double var4 = this.amount3 - var1.getZ();
      double var6 = var2 * var2 + var4 * var4;
      if (!(var6 >= TEXT_90)) {
         double var8 = Math.sqrt(var6);
         if (var8 < amount10) {
            float var10 = var1.getYRot() * value6;
            var2 = -Mth.sin(var10);
            var4 = Mth.cos(var10);
            var8 = 1.0;
         }

         double var12 = TEXT_91 / var8;
         this.amount = var1.getX() + var2 * var12;
         this.amount3 = var1.getZ() + var4 * var12;
      }
   }

   private Vec3 applyGroundOffset(Vec3 var1, double var2) {
      return new Vec3(var1.x, this.findGroundY(var1.x, var1.z, var2), var1.z);
   }
}
