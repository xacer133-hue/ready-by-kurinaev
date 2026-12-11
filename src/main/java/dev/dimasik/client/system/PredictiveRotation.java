package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class PredictiveRotation extends Rotation {
   private static final int count = Integer.MIN_VALUE;
   private static final long TEXT_1 = 350000000L;
   private static final float TEXT_2 = 0.002F;
   private static final float TEXT_3 = 2.25F;
   private static final float TEXT_4 = 1.65F;
   private static final float TEXT_5 = 3.35F;
   private static final float TEXT_6 = 2.45F;
   private static final float TEXT_7 = 0.48F;
   private static final float TEXT_8 = 0.34F;
   private final Random random = new Random();
   private int count2;
   private int count3;
   private int count4;
   private long time;
   private int count5;
   private boolean enabled10;
   private boolean enabled22;
   private double amount;
   private double amount2;
   private double amount3;
   private boolean enabled32;
   private boolean enabled4;
   private int count6;
   private int count7;
   private int count8;
   private float value;
   private float value2;
   private float value3;
   private boolean enabled5;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private int count9;
   private int count10;
   private boolean enabled6;
   private PredictiveRotation.PredictiveRotationEasing predictiveRotationEasing;
   private int count11;
   private int count12;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private int count13;
   private int count14;
   private float value13;
   private float value14;
   private float value15;
   private boolean enabled7;
   private PredictiveRotation.PredictiveRotationEasing predictiveRotationEasing2;
   private float value16;
   private float value17;
   private float value18;
   private float value19;
   private float value20;
   private float value21;
   private float value22;
   private float value23;
   private float value24;
   private float value25;
   private float value26;
   private float value27;
   private boolean enabled8;
   private boolean enabled9;
   private static final int count15 = Integer.MIN_VALUE;
   private static final double TEXT_9 = 0.5;
   private static final double TEXT_10 = 0.5;
   private static final double TEXT_11 = 0.5;
   private static final int count16 = Integer.MIN_VALUE;
   private static final long TEXT_12 = 350000000L;
   private static final double TEXT_13 = 0.002F;
   private static final double amount4 = Math.PI;
   private static final float TEXT_14 = 90.0F;
   private static final float TEXT_15 = 0.54F;
   private static final float TEXT_16 = 0.54F;
   private static final float TEXT_17 = 0.43F;
   private static final float TEXT_18 = 0.78F;
   private static final float TEXT_19 = 13.0F;
   private static final float TEXT_20 = 43.0F;
   private static final float TEXT_21 = 8.0F;
   private static final float TEXT_22 = 24.0F;
   private static final float TEXT_23 = 15.5F;
   private static final float TEXT_24 = 9.5F;
   private static final float TEXT_25 = 2.4F;
   private static final float TEXT_26 = 1.6F;
   private static final float TEXT_27 = 0.24F;
   private static final float TEXT_28 = 0.72F;
   private static final float TEXT_29 = 0.64F;
   private static final float TEXT_30 = 0.82F;
   private static final float TEXT_31 = 0.8F;
   private static final float TEXT_32 = 0.42F;
   private static final float TEXT_33 = 0.035F;
   private static final float TEXT_34 = 0.1F;
   private static final float TEXT_35 = 0.24F;
   private static final float TEXT_36 = 0.025F;
   private static final float TEXT_37 = 0.07F;
   private static final float TEXT_38 = -90.0F;
   private static final float TEXT_39 = 90.0F;
   private static final float TEXT_40 = -15.0F;
   private static final float TEXT_41 = 15.0F;
   private static final float TEXT_42 = -15.0F;
   private static final float TEXT_43 = 15.0F;
   private static final float TEXT_44 = -15.0F;
   private static final float TEXT_45 = 1.5F;
   private static final float TEXT_46 = 15.0F;
   private static final float TEXT_47 = -15.0F;
   private static final double amount5 = Math.PI;
   private static final double TEXT_48 = 0.5;
   private static final float TEXT_49 = 0.5F;
   private static final float TEXT_50 = -2.0F;
   private static final double TEXT_51 = 2.0;
   private static final float TEXT_52 = 0.5F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 8.0F;
   private static final float TEXT_55 = -2.0F;
   private static final double TEXT_56 = 4.0;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 3.0F;
   private static final float TEXT_59 = 3.0F;
   private static final float TEXT_60 = 0.2F;
   private static final double TEXT_61 = 0.16;
   private static final double TEXT_62 = 0.84;
   private static final double TEXT_63 = 0.2;
   private static final double TEXT_64 = 0.82;
   private static final double TEXT_65 = 0.16;
   private static final double TEXT_66 = 0.84;
   private static final float TEXT_67 = 0.78F;
   private static final float TEXT_68 = 4.0F;
   private static final float TEXT_69 = 45.0F;
   private static final float TEXT_70 = 0.78F;
   private static final float TEXT_71 = 12.0F;
   private static final float TEXT_72 = 0.62F;
   private static final float TEXT_73 = 0.44F;
   private static final float TEXT_74 = 0.55F;
   private static final float TEXT_75 = 0.035F;
   private static final float TEXT_76 = 0.075F;
   private static final float TEXT_77 = 0.42F;
   private static final float TEXT_78 = 3.8F;
   private static final float TEXT_79 = 0.025F;
   private static final float TEXT_80 = 0.06F;
   private static final float TEXT_81 = 0.16F;
   private static final float TEXT_82 = 1.25F;
   private static final float TEXT_83 = 28.0F;
   private static final float TEXT_84 = 0.36F;
   private static final float TEXT_85 = 2.25F;
   private static final float TEXT_86 = 1.65F;
   private static final float TEXT_87 = 0.25F;
   private static final float TEXT_88 = 0.25F;
   private static final float TEXT_89 = 3.35F;
   private static final float TEXT_90 = 2.45F;
   private static final float TEXT_91 = 2.25F;
   private static final float TEXT_92 = 0.48F;
   private static final float TEXT_93 = 0.62F;
   private static final float TEXT_94 = 1.65F;
   private static final float TEXT_95 = 0.34F;
   private static final float TEXT_96 = 0.62F;
   private static final float TEXT_97 = -90.0F;
   private static final float TEXT_98 = 90.0F;
   private static final float TEXT_99 = 0.08F;
   private static final float TEXT_100 = 0.28F;
   private static final float TEXT_101 = 0.12F;
   private static final float TEXT_102 = 0.42F;
   private static final float TEXT_103 = 0.05F;
   private static final float TEXT_104 = 0.18F;
   private static final float TEXT_105 = 0.07F;
   private static final float TEXT_106 = 0.26F;
   private static final float TEXT_107 = 0.58F;
   private static final float TEXT_108 = 0.54F;
   private static final float TEXT_109 = 0.46F;
   private static final float TEXT_110 = 0.42F;
   private static final float TEXT_111 = 0.92F;
   private static final float TEXT_112 = 1.08F;
   private static final float TEXT_113 = 0.985F;
   private static final float TEXT_114 = 2.5F;
   private static final float TEXT_115 = 7.0F;
   private static final float TEXT_116 = 0.65F;
   private static final float TEXT_117 = 0.008F;
   private static final float TEXT_118 = 0.02F;
   private static final float TEXT_119 = 0.1F;
   private static final float TEXT_120 = 1.45F;
   private static final float TEXT_121 = 0.72F;
   private static final float TEXT_122 = 0.96F;
   private static final float TEXT_123 = 0.34F;
   private static final float TEXT_124 = 0.12F;
   private static final float TEXT_125 = 0.24F;
   private static final float TEXT_126 = 0.16F;
   private static final float TEXT_127 = 0.3F;
   private static final float TEXT_128 = 0.48F;
   private static final float TEXT_129 = 0.66F;
   private static final float TEXT_130 = 0.82F;
   private static final float TEXT_131 = 0.94F;
   private static final float TEXT_132 = 0.68F;
   private static final float TEXT_133 = 0.25F;
   private static final float TEXT_134 = 0.38F;
   private static final float TEXT_135 = 0.02F;
   private static final float TEXT_136 = 0.11F;
   private static final float TEXT_137 = 0.62F;
   private static final float TEXT_138 = 0.8F;
   private static final float TEXT_139 = 0.86F;
   private static final float TEXT_140 = 0.97F;
   private static final float TEXT_141 = 0.17F;
   private static final float TEXT_142 = 0.31F;
   private static final float TEXT_143 = 0.07F;
   private static final float TEXT_144 = 0.2F;
   private static final float TEXT_145 = 0.55F;
   private static final float TEXT_146 = 0.75F;
   private static final float TEXT_147 = 0.84F;
   private static final float TEXT_148 = 0.96F;
   private static final float TEXT_149 = 0.22F;
   private static final float TEXT_150 = 0.16F;
   private static final float TEXT_151 = 0.68F;
   private static final float TEXT_152 = 0.84F;
   private static final float TEXT_153 = 0.972F;
   private static final float TEXT_154 = 0.995F;
   private static final float value28 = 1.0E-4F;
   private static final float TEXT_155 = 0.86F;
   private static final float value29 = 1.0E-4F;
   private static final float TEXT_156 = 0.78F;
   private static final float TEXT_157 = 0.56F;
   private static final float TEXT_158 = 0.68F;
   private static final float TEXT_159 = 1.28F;
   private static final double amount6 = Math.PI / 2;
   private static final double amount7 = Math.PI;
   private static final float TEXT_160 = 0.5F;
   private static final float TEXT_161 = 4.0F;
   private static final float TEXT_162 = 4.0F;
   private static final float TEXT_163 = 0.5F;
   private static final float TEXT_164 = 32.0F;
   private static final float TEXT_165 = 32.0F;
   private static final float value30 = 1.0E-4F;
   private static final float value31 = 1.0E-4F;
   private static final float TEXT_166 = 3.0F;
   private static final float TEXT_167 = 3.0F;
   private static final float TEXT_168 = 3.0F;
   private static final float TEXT_169 = 6.0F;
   private static final float TEXT_170 = 3.0F;
   private static final float TEXT_171 = 0.25F;
   private static final float TEXT_172 = 0.1F;
   private static final float TEXT_173 = 0.7F;
   private static final float TEXT_174 = 0.9F;
   private static final float value32 = 1.0E-4F;
   private static final float value33 = 1.0E-4F;
   private static final double TEXT_175 = 0.12;
   private static final double TEXT_176 = 0.07;
   private static final double TEXT_177 = 0.09;
   private static final double TEXT_178 = 0.11;
   private static final double TEXT_179 = 0.12;
   private static final double TEXT_180 = 0.07;
   private static final float TEXT_181 = 0.05F;
   private static final float TEXT_182 = -1.0F;

   public PredictiveRotation(Vec3 var1) {
      super(var1);
      this.count2 = count15;
      this.amount = TEXT_9;
      this.amount2 = TEXT_10;
      this.amount3 = TEXT_11;
      this.predictiveRotationEasing = PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER;
      this.value13 = 1.0F;
      this.predictiveRotationEasing2 = PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER;
   }

   private Vector2f calculateRotation2(Vec3 var1) {
      Vec3 var2 = var1.subtract(mc.player.getEyePosition());
      double var3 = Math.hypot(var2.x, var2.z);
      return new Vector2f((float)Math.toDegrees(Math.atan2(-var2.x, var2.z)), (float)(-Math.toDegrees(Math.atan2(var2.y, var3))));
   }

   private void randomizeOffset() {
      float var1 = this.random.nextFloat();
      if (var1 < TEXT_123) {
         this.value22 = this.randomRange(TEXT_124, TEXT_125);
         this.value23 = this.randomRange(TEXT_126, TEXT_127);
         this.value24 = this.randomRange(TEXT_128, TEXT_129);
         this.value25 = this.randomRange(TEXT_130, TEXT_131);
      } else if (var1 < TEXT_132) {
         this.value22 = this.randomRange(TEXT_133, TEXT_134);
         this.value23 = this.randomRange(TEXT_135, TEXT_136);
         this.value24 = this.randomRange(TEXT_137, TEXT_138);
         this.value25 = this.randomRange(TEXT_139, TEXT_140);
      } else {
         this.value22 = this.randomRange(TEXT_141, TEXT_142);
         this.value23 = this.randomRange(TEXT_143, TEXT_144);
         this.value24 = this.randomRange(TEXT_145, TEXT_146);
         this.value25 = this.randomRange(TEXT_147, TEXT_148);
      }

      this.enabled8 = this.random.nextFloat() < TEXT_149;
      this.enabled9 = false;
      if (this.enabled8) {
         this.value24 = this.randomRange(Math.max(this.value22 + TEXT_150, TEXT_151), TEXT_152);
         this.value25 = this.randomRange(TEXT_153, TEXT_154);
      }
   }

   private Vector2f predictRotation(Entity var1, Vector2f var2) {
      return !this.enabled22 ? var2 : this.calculateRotation2(this.getRandomPointInBox(var1.getBoundingBox(), this.amount, this.amount2, this.amount3));
   }

   private void updatePrediction(Entity var1, Vector2f var2) {
      this.count4 = this.count3 + 12 + this.random.nextInt(15);
      this.enabled22 = this.random.nextFloat() < TEXT_60;
      if (this.enabled22) {
         AABB var3 = var1.getBoundingBox();
         ArrayList var4 = new ArrayList(9);

         for (int var5 = 0; var5 < 9; var5++) {
            double var6 = this.randomBetween(TEXT_61, TEXT_62);
            double var8 = this.randomBetween(TEXT_63, TEXT_64);
            double var10 = this.randomBetween(TEXT_65, TEXT_66);
            Vector2f var12 = this.calculateRotation2(this.getRandomPointInBox(var3, var6, var8, var10));
            float var13 = Mth.wrapDegrees(var12.x - var2.x);
            float var14 = var12.y - var2.y;
            var4.add(new PredictiveRotation.RotationTarget(var6, var8, var10, (float)Math.hypot(var13, var14)));
         }

         var4.sort(Comparator.comparingDouble(PredictiveRotation.RotationTarget::rotationDistance));
         int var15;
         if (this.random.nextFloat() < TEXT_67) {
            var15 = 1 + this.random.nextInt(Math.min(3, var4.size() - 1));
         } else {
            int var16 = Math.min(4, var4.size() - 1);
            var15 = var16 + this.random.nextInt(var4.size() - var16);
         }

         PredictiveRotation.RotationTarget var17 = (PredictiveRotation.RotationTarget)var4.get(var15);
         this.amount = var17.x();
         this.amount2 = var17.y();
         this.amount3 = var17.z();
      }
   }

   private void update(Vector2f var1, Vector2f var2, boolean var3) {
      float var4 = Mth.wrapDegrees(var2.x - var1.x);
      float var5 = var2.y - var1.y;
      if (!this.enabled5) {
         if (var3 && Math.abs(var4) < TEXT_85 && Math.abs(var5) < TEXT_86) {
            this.enabled5 = true;
            this.value4 = var1.x;
            this.value5 = var1.y;
            this.value14 = this.value14 * TEXT_87;
            this.value15 = this.value15 * TEXT_88;
         }
      } else if (var3 && !(Math.abs(var4) > TEXT_89) && !(Math.abs(var5) > TEXT_90)) {
         float var6 = Mth.wrapDegrees(var2.x - this.value4);
         float var7 = var2.y - this.value5;
         this.value4 = this.value4 + this.applyDeadzone(var6, TEXT_91, TEXT_92) * TEXT_93;
         this.value5 = Mth.clamp(this.value5 + this.applyDeadzone(var7, TEXT_94, TEXT_95) * TEXT_96, TEXT_97, TEXT_98);
      } else {
         this.enabled5 = false;
      }
   }

   private float randomSigned() {
      return this.random.nextFloat() * 2.0F - 1.0F;
   }

   private boolean shouldRotate(Vector2f var1, Vector2f var2, boolean var3) {
      float var4 = Mth.wrapDegrees(var2.x - var1.x);
      float var5 = var2.y - var1.y;
      float var6 = (float)Math.hypot(var4, var5);
      if (var6 < TEXT_68) {
         return false;
      }

      float var7 = var6 > TEXT_69 ? TEXT_70 : (var6 > TEXT_71 ? TEXT_72 : TEXT_73);
      if (!var3) {
         var7 *= TEXT_74;
      }

      if (this.random.nextFloat() >= var7) {
         return false;
      }

      float var8 = this.normalizeSign(var4);
      float var9 = this.normalizeSign(var5);
      this.value = var8 * Mth.clamp(Math.abs(var4) * this.randomRange(TEXT_75, TEXT_76), TEXT_77, TEXT_78);
      this.value2 = var9 * Mth.clamp(Math.abs(var5) * this.randomRange(TEXT_79, TEXT_80), TEXT_81, TEXT_82);
      this.enabled4 = Math.abs(var4) >= Math.abs(var5);
      this.value3 = this.enabled4 ? var8 : var9;
      this.count6 = 0;
      this.count7 = Mth.clamp(4 + (int)Math.ceil(var6 / TEXT_83), 4, 11);
      this.enabled32 = true;
      this.count8 = 0;
      this.count13 = Math.abs(var5) > 2.0F && this.random.nextFloat() < TEXT_84 ? 1 : 0;
      return true;
   }

   private float easeOut(float var1, float var2, float var3) {
      float var4 = 1.0F - var1;
      return TEXT_166 * var4 * var4 * var1 * var2 + TEXT_167 * var4 * var1 * var1 * var3 + var1 * var1 * var1;
   }

   private boolean checkDirection(Vector2f var1, Vector2f var2) {
      if (!this.enabled32) {
         return false;
      }

      this.count6++;
      float var3 = Mth.wrapDegrees(var2.x - var1.x);
      float var4 = var2.y - var1.y;
      float var5 = this.enabled4 ? var3 : var4;
      boolean var6 = var5 * this.value3 <= 0.0F;
      if (!var6 && this.count6 < this.count7) {
         return false;
      }

      this.enabled32 = false;
      this.count8 = 2 + this.random.nextInt(3);
      return true;
   }

   @Override
   public void reset4() {
      this.count2 = count16;
      this.count3 = 0;
      this.count4 = 0;
      this.time = 0L;
      this.count5 = 0;
      this.enabled10 = false;
      this.enabled22 = false;
      this.reset14();
      this.count8 = 0;
      this.enabled5 = false;
      this.reset6();
      this.count11 = 0;
      this.count12 = 0;
      this.value9 = 0.0F;
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.value12 = 0.0F;
      this.count13 = 0;
      this.count14 = 0;
      this.value13 = 1.0F;
      this.value14 = 0.0F;
      this.value15 = 0.0F;
      this.reset9();
   }

   private void updateJitter() {
      if (this.count3 >= this.count14) {
         this.value13 = this.randomRange(TEXT_111, TEXT_112);
         this.count14 = this.count3 + 4 + this.random.nextInt(5);
      }
   }

   private float computeConfidence(Vector2f var1, float var2, float var3) {
      if (this.enabled7 && !(this.value20 < value28)) {
         float var4 = Mth.wrapDegrees(var2 - var1.x);
         float var5 = var3 - var1.y;
         float var6 = (float)Math.hypot(var4, var5);
         float var7 = 1.0F - Mth.clamp(var6 / this.value20, 0.0F, 1.0F);
         float var8 = Mth.wrapDegrees(var1.x - this.value16);
         float var9 = var1.y - this.value17;
         float var10 = (float)Math.hypot(var8, var9);
         float var11 = Mth.clamp(var10 / this.value20, 0.0F, 1.0F);
         this.value21 = Math.max(this.value21, Math.max(var7, var11));
         if (this.enabled8 && !this.enabled9 && this.value21 >= TEXT_155) {
            this.count12 = this.count3 + Math.max(1, this.count11 + 1);
            this.enabled9 = true;
         }

         return this.value21;
      } else {
         return 1.0F;
      }
   }

   private float ease(PredictiveRotation.PredictiveRotationEasing var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);

      return switch (var1) {
         case CUBIC_BEZIER -> this.bezier(0.0F, 0.0F, 1.0F, 1.0F, var3);
         case SINE_IN_OUT -> (float)(-(Math.cos(amount5 * var3) - 1.0) * TEXT_48);
         case QUADRATIC_IN_OUT -> var3 < TEXT_49 ? 2.0F * var3 * var3 : 1.0F - (float)Math.pow(TEXT_50 * var3 + 2.0F, TEXT_51) * TEXT_52;
         case QUARTIC_IN_OUT -> var3 < TEXT_53 ? TEXT_54 * var3 * var3 * var3 * var3 : 1.0F - (float)Math.pow(TEXT_55 * var3 + 2.0F, TEXT_56) * TEXT_57;
      };
   }

   private boolean isAuraTarget(Entity var1) {
      Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      return var2 != null && var2.getEntity() != null && var2.getEntity().equals(var1) ? var2.canAttack3() : false;
   }

   private double randomBetween(double var1, double var3) {
      return var1 + this.random.nextDouble() * (var3 - var1);
   }

   private float applyDeadzone(float var1, float var2, float var3) {
      return Math.abs(var1) <= var2 ? 0.0F : var1 - Math.copySign(var3, var1);
   }

   private float limitStep(float var1, float var2, float var3) {
      if (Math.abs(var1) < value32) {
         return 0.0F;
      } else if (Math.abs(var2) < value33) {
         return Math.copySign(Math.min(Math.abs(var1), var3), var1);
      } else {
         return Math.signum(var1) != Math.signum(var2)
            ? Math.copySign(Math.min(Math.abs(var1), var3), var1)
            : Math.copySign(Math.min(Math.abs(var1), Math.abs(var2) + var3), var1);
      }
   }

   private void startJitter(Entity var1) {
      if (!this.enabled6) {
         this.enabled6 = true;
         this.value6 = this.random.nextBoolean() ? TEXT_40 : TEXT_41;
         this.value7 = this.value6;
         this.value8 = this.value6 == TEXT_42 ? TEXT_43 : TEXT_44;
         this.count9 = 0;
         this.count10 = this.randomDelay();
         this.predictiveRotationEasing = this.randomEasing();
      }

      this.count9 = Math.min(this.count9 + 1, this.count10);
      float var2 = Mth.clamp((float)this.count9 / this.count10, 0.0F, 1.0F);
      float var3 = this.ease(this.predictiveRotationEasing, var2);
      this.value6 = Mth.lerp(var3, this.value7, this.value8) * Math.clamp(TEXT_45 / var1.distanceTo(mc.player), 0.0F, 1.0F);
      if (this.count9 >= this.count10) {
         this.value7 = this.value8;
         this.value8 = this.value8 <= 0.0F ? TEXT_46 : TEXT_47;
         this.count9 = 0;
         this.count10 = this.randomDelay();
         this.predictiveRotationEasing = this.randomEasing();
      }
   }

   private void update(boolean var1) {
      if (this.count11 == 0 && this.count3 >= this.count12) {
         this.count11 = 2 + this.random.nextInt(3);
         float var2 = var1 ? this.randomRange(TEXT_99, TEXT_100) : this.randomRange(TEXT_101, TEXT_102);
         float var3 = var1 ? this.randomRange(TEXT_103, TEXT_104) : this.randomRange(TEXT_105, TEXT_106);
         this.value11 = this.randomSigned() * var2;
         this.value12 = this.randomSigned() * var3;
         this.count12 = this.count3 + this.count11 + 3 + this.random.nextInt(6);
      }

      if (this.count11 > 0) {
         this.value9 = Mth.lerp(TEXT_107, this.value9, this.value11);
         this.value10 = Mth.lerp(TEXT_108, this.value10, this.value12);
         this.count11--;
         if (this.count11 == 0) {
            this.value11 = 0.0F;
            this.value12 = 0.0F;
         }
      } else {
         this.value9 = Mth.lerp(TEXT_109, this.value9, 0.0F);
         this.value10 = Mth.lerp(TEXT_110, this.value10, 0.0F);
      }
   }

   private void startPrediction(Entity var1, Vector2f var2) {
      this.count2 = var1.getId();
      this.count3 = 0;
      this.count5 = 1 + this.random.nextInt(2);
      this.enabled10 = true;
      this.enabled5 = false;
      this.count8 = 0;
      this.reset14();
      this.count11 = 0;
      this.count12 = 2 + this.random.nextInt(4);
      this.value9 = 0.0F;
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.value12 = 0.0F;
      this.value14 = 0.0F;
      this.value15 = 0.0F;
      this.count14 = 0;
      this.reset9();
      this.reset6();
      this.updatePrediction(var1, var2);
   }

   private float bezier(float var1, float var2, float var3, float var4, float var5) {
      float var6 = 1.0F - var5;
      return var6 * var6 * var6 * var1 + TEXT_58 * var6 * var6 * var5 * var2 + TEXT_59 * var6 * var5 * var5 * var3 + var5 * var5 * var5 * var4;
   }

   private Vec3 getRandomPointInBox(AABB var1, double var2, double var4, double var6) {
      double var8 = Math.min(var1.getXsize() * TEXT_175, TEXT_176);
      double var10 = Math.min(var1.getYsize() * TEXT_177, TEXT_178);
      double var12 = Math.min(var1.getZsize() * TEXT_179, TEXT_180);
      return new Vec3(
         Mth.lerp(var2, var1.minX + var8, var1.maxX - var8),
         Mth.lerp(var4, var1.minY + var10, var1.maxY - var10),
         Mth.lerp(var6, var1.minZ + var12, var1.maxZ - var12)
      );
   }

   private PredictiveRotation.PredictiveRotationEasing randomEasing() {
      PredictiveRotation.PredictiveRotationEasing[] var1 = PredictiveRotation.PredictiveRotationEasing.values();
      return var1[this.random.nextInt(var1.length)];
   }

   private float solveAngle(float var1) {
      float var2 = var1;

      for (int var3 = 0; var3 < 5; var3++) {
         float var4 = this.easeOut(var2, this.value22, this.value24) - var1;
         float var5 = this.bezier(var2, this.value22, this.value24);
         if (Math.abs(var4) < value30 || Math.abs(var5) < value31) {
            break;
         }

         var2 = Mth.clamp(var2 - var4 / var5, 0.0F, 1.0F);
      }

      return var2;
   }

   private float randomRange(float var1, float var2) {
      return var1 + this.random.nextFloat() * (var2 - var1);
   }

   private int randomDelay() {
      return 5 + this.random.nextInt(6);
   }

   @Override
   public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
      Aura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      LivingEntity var4 = var3.getEntity();
      if (var1 == null || var2 == null) {
         return var1 != null ? var1 : var2;
      }

      if (var4 != null && mc.player != null) {
         long var5 = System.nanoTime();
         boolean var7 = this.time != 0L && var5 - this.time > TEXT_12;
         boolean var8 = var7 || this.count2 != var4.getId();
         this.time = var5;
         if (var8) {
            this.startPrediction(var4, var1);
         }

         this.startJitter(var4);
         if (this.consumePrediction(var4)) {
            return var1;
         }

         if (!var8) {
            this.count3++;
         }

         boolean var9 = this.enabled10;
         this.enabled10 = false;
         boolean var10 = false;
         if (this.count3 >= this.count4) {
            this.updatePrediction(var4, var1);
            var10 = true;
         }

         Vector2f var11 = this.applyOffset(this.predictRotation(var4, var2));
         Vector2f var12 = this.applyOffset(this.calculateRotation2(var4.getBoundingBox().getCenter()));
         boolean var13 = var4.getDeltaMovement().lengthSqr() < TEXT_13;
         boolean var14 = this.enabled5;
         this.update(var1, var12, var13);
         this.update(this.enabled5);
         boolean var15 = var9 || var10 || var14 != this.enabled5;
         if (this.enabled5) {
            var15 |= this.enabled32;
            this.reset14();
         } else if (var9 || var10) {
            var15 |= this.shouldRotate(var1, var11, var9);
         }

         float var16;
         float var17;
         if (this.enabled5) {
            var16 = this.value4 + this.value9;
            var17 = this.value5 + this.value10;
         } else {
            var15 |= this.checkDirection(var1, var11);
            var16 = var11.x + (this.enabled32 ? this.value : 0.0F) + this.value9;
            var17 = var11.y + (this.enabled32 ? this.value2 : 0.0F) + this.value10;
         }

         float var18 = 1.0F;
         if (this.enabled5) {
            this.reset9();
         } else {
            this.updateRotation(var1, var16, var17, var15);
            float var19 = this.computeConfidence(var1, var16, var17);
            float var20 = this.applyEasing2(var19);
            float var21 = (float)Math.sin(amount4 * var20);
            var16 += this.value26 * var21;
            var17 += this.value27 * var21;
            var18 = this.applyEasing(var19);
         }

         float var33 = Mth.wrapDegrees(var16 - var1.x);
         float var34 = var17 - var1.y;
         float var35 = (float)Math.hypot(var33, var34);
         this.updateJitter();
         float var22 = Mth.clamp(var35 / TEXT_14, 0.0F, 1.0F);
         float var23 = this.enabled5 ? TEXT_15 : Mth.lerp(var22, this.count8 > 0 ? TEXT_16 : TEXT_17, TEXT_18);
         var23 *= var18;
         float var24 = Mth.lerp(var22, TEXT_19, TEXT_20) * this.value13 * var18;
         float var25 = Mth.lerp(var22, TEXT_21, TEXT_22) * this.value13 * var18;
         if (this.count8 > 0 && !this.enabled32) {
            var24 = Math.min(var24, TEXT_23);
            var25 = Math.min(var25, TEXT_24);
         }

         if (this.enabled5) {
            var24 = Math.min(var24, TEXT_25);
            var25 = Math.min(var25, TEXT_26);
         }

         float var26 = Mth.clamp(var33 * var23, -var24, var24);
         float var27 = Mth.clamp(var34 * var23, -var25, var25);
         if (this.count13 > 0 && !this.enabled5) {
            var27 *= TEXT_27;
            this.count13--;
         }

         float var28 = this.enabled5 ? TEXT_28 : Mth.lerp(var22, TEXT_29, TEXT_30);
         if (this.count8 > 0 && !this.enabled32) {
            var28 = Math.max(var28, TEXT_31);
         }

         float var29 = Mth.lerp(var28, this.value14, var26);
         float var30 = Mth.lerp(var28, this.value15, var27);
         float var31 = this.count8 > 0 ? TEXT_32 : (this.enabled5 ? TEXT_33 : TEXT_34);
         float var32 = this.count8 > 0 ? TEXT_35 : (this.enabled5 ? TEXT_36 : TEXT_37);
         var29 = this.limitStep(var29, var33, var31);
         var30 = this.limitStep(var30, var34, var32);
         this.value14 = var29;
         this.value15 = var30;
         if (this.count8 > 0 && !this.enabled32) {
            this.count8--;
         }

         return new Vector2f(var1.x + var29, Mth.clamp(var1.y + var30, TEXT_38, TEXT_39));
      } else {
         return var1;
      }
   }

   private float normalizeSign(float var1) {
      if (Math.abs(var1) > TEXT_181) {
         return Math.signum(var1);
      } else {
         return this.random.nextBoolean() ? 1.0F : TEXT_182;
      }
   }

   private void reset6() {
      this.enabled6 = false;
      this.value6 = 0.0F;
      this.value7 = 0.0F;
      this.value8 = 0.0F;
      this.count9 = 0;
      this.count10 = 1;
      this.predictiveRotationEasing = PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER;
   }

   private void updateRotation(Vector2f var1, float var2, float var3, boolean var4) {
      float var5 = Mth.wrapDegrees(var2 - this.value18);
      float var6 = var3 - this.value19;
      float var7 = (float)Math.hypot(var5, var6);
      float var8 = (float)Math.hypot(Mth.wrapDegrees(var2 - var1.x), var3 - var1.y);
      boolean var9 = this.enabled7 && this.value21 >= TEXT_113 && var8 > TEXT_114;
      if (var4 || !this.enabled7 || var7 > TEXT_115 || var9) {
         this.updateTarget(var1, var2, var3);
      }
   }

   private void updateTarget(Vector2f var1, float var2, float var3) {
      float var4 = Mth.wrapDegrees(var2 - var1.x);
      float var5 = var3 - var1.y;
      float var6 = (float)Math.hypot(var4, var5);
      if (var6 < TEXT_116) {
         this.reset9();
      } else {
         this.enabled7 = true;
         this.value16 = var1.x;
         this.value17 = var1.y;
         this.value18 = var2;
         this.value19 = var3;
         this.value20 = var6;
         this.value21 = 0.0F;
         this.predictiveRotationEasing2 = this.randomEasing();
         this.randomizeOffset();
         float var7 = Mth.clamp(var6 * this.randomRange(TEXT_117, TEXT_118), TEXT_119, TEXT_120);
         if (this.random.nextBoolean()) {
            var7 = -var7;
         }

         this.value26 = -var5 / var6 * var7;
         this.value27 = var4 / var6 * var7 * this.randomRange(TEXT_121, TEXT_122);
      }
   }

   private Vector2f applyOffset(Vector2f var1) {
      return new Vector2f(var1.x + this.value6, var1.y);
   }

   private float bezier(float var1, float var2, float var3) {
      float var4 = 1.0F - var1;
      return TEXT_168 * var4 * var4 * var2 + TEXT_169 * var4 * var1 * (var3 - var2) + TEXT_170 * var1 * var1 * (1.0F - var3);
   }

   private void reset9() {
      this.enabled7 = false;
      this.predictiveRotationEasing2 = PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER;
      this.value16 = 0.0F;
      this.value17 = 0.0F;
      this.value18 = 0.0F;
      this.value19 = 0.0F;
      this.value20 = 0.0F;
      this.value21 = 0.0F;
      this.value22 = TEXT_171;
      this.value23 = TEXT_172;
      this.value24 = TEXT_173;
      this.value25 = TEXT_174;
      this.value26 = 0.0F;
      this.value27 = 0.0F;
      this.enabled8 = false;
      this.enabled9 = false;
   }

   private float applyEasing(float var1) {
      if (!this.enabled7) {
         return 1.0F;
      }

      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      float var3;
      if (this.predictiveRotationEasing2 == PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER) {
         float var4 = this.solveAngle(var2);
         float var5 = this.bezier(var4, this.value22, this.value24);
         float var6 = this.bezier(var4, this.value23, this.value25);
         var3 = var6 / Math.max(value29, var5);
      } else {
         var3 = this.applyEasing(this.predictiveRotationEasing2, var2);
      }

      float var7 = this.enabled8 && var1 > TEXT_156 ? TEXT_157 : TEXT_158;
      return Mth.clamp(var3, var7, TEXT_159);
   }

   private void reset14() {
      this.enabled32 = false;
      this.count6 = 0;
      this.count7 = 0;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
   }

   private float applyEasing(PredictiveRotation.PredictiveRotationEasing var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);

      return switch (var1) {
         case CUBIC_BEZIER -> 1.0F;
         case SINE_IN_OUT -> (float)(amount6 * Math.sin(amount7 * var3));
         case QUADRATIC_IN_OUT -> var3 < TEXT_160 ? TEXT_161 * var3 : TEXT_162 * (1.0F - var3);
         case QUARTIC_IN_OUT -> var3 < TEXT_163 ? TEXT_164 * var3 * var3 * var3 : TEXT_165 * (1.0F - var3) * (1.0F - var3) * (1.0F - var3);
      };
   }

   private boolean consumePrediction(Entity var1) {
      if (this.count5 <= 0) {
         return false;
      } else if (this.isAuraTarget(var1)) {
         this.count5 = 0;
         return false;
      } else {
         this.count5--;
         this.value14 = 0.0F;
         this.value15 = 0.0F;
         return true;
      }
   }

   private float applyEasing2(float var1) {
      if (!this.enabled7) {
         return var1;
      }

      if (this.predictiveRotationEasing2 != PredictiveRotation.PredictiveRotationEasing.CUBIC_BEZIER) {
         return this.ease(this.predictiveRotationEasing2, var1);
      }

      float var2 = this.solveAngle(Mth.clamp(var1, 0.0F, 1.0F));
      return this.easeOut(var2, this.value23, this.value25);
   }

   @Override
   public Vector2f getRotationOffset() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      LivingEntity var2 = var1.getEntity();
      if (var2 != null && mc.player != null) {
         AABB var3 = var2.getBoundingBox();
         Vec3 var4 = mc.player.getEyePosition();
         return this.calculateRotation2(new Vec3(Mth.clamp(var4.x, var3.minX, var3.maxX), Mth.clamp(var4.y, var3.minY, var3.maxY), Mth.clamp(var4.z, var3.minZ, var3.maxZ)));
      } else {
         return super.getRotationOffset();
      }
   }

   private record RotationTarget(double x, double y, double z, float rotationDistance) {
   }

   private enum PredictiveRotationEasing {
      CUBIC_BEZIER,
      SINE_IN_OUT,
      QUADRATIC_IN_OUT,
      QUARTIC_IN_OUT;
   }
}
