package dev.dimasik.client.system;

import com.google.common.collect.ImmutableMap;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;
import net.minecraft.world.phys.Vec3;

public final class WingMotion implements WingAnimator {
   private final WingMotion.WingMotionProvider wingMotionProvider3 = new WingMotion.WingRestMotion();
   private WingMotion.WingMotionProvider wingMotionProvider4 = new WingMotion.WingFlutterMotion();
   private float value3;
   private float value4;

   private float getInterpolatedValue(float var1) {
      return MathUtil.lerp(this.value3, this.value4, var1);
   }

   @Override
   public void setValue12() {
      this.addSampler(new WingMotion.WingFlutterMotion(), 18);
   }

   public Vec3 getOffset(int var1, float var2) {
      return this.wingMotionProvider4.getWingPosition(var1, var2);
   }

   private void advance(float var1) {
      this.value4 += var1;
   }

   private void setProvider(WingMotion.WingMotionProvider var1) {
      this.wingMotionProvider4.reset();
      this.wingMotionProvider4 = var1;
   }

   @Override
   public void update() {
      this.value3 = this.value4;
      this.advance(this.wingMotionProvider4.getWingPhase());
   }

   public float getPhase(int var1) {
      return Math.min(Math.abs(var1 - 1), 2) / 2.0F;
   }

   @Override
   public void setValue10() {
      this.addSampler(new WingMotion.WingWaveMotion(), 20);
   }

   @Override
   public void update5() {
      this.addSampler(new WingMotion.WingMotionSimulator(), 2);
   }

   private void addSampler(WingMotion.WingMotionProvider var1, int var2) {
      this.setProvider(new WingMotion.WingMotionSampler(this.wingMotionProvider4, var1, var2));
   }

   public Vec3 getWingPosition2(int var1, float var2) {
      return this.wingMotionProvider4.getWingOffset(var1, var2);
   }

   @Override
   public void applyBobbing() {
      this.addSampler(new WingMotion.WingNoiseMotion(), 8);
   }

   @Override
   public void reset23() {
      this.addSampler(new WingMotion.WingFlapMotion(), 60);
   }

   private final class WingFlapMotion implements WingMotion.WingMotionProvider {
      public final SimplexNoise simplexNoise;
      public int count;
      public static final long TEXT_1 = 1234L;
      public static final double TEXT_2 = 5.0;
      public static final double TEXT_3 = 14.0;
      public static final double TEXT_4 = 0.17;
      public static final double TEXT_5 = 0.13;
      public static final double TEXT_6 = 1.25;
      public static final float TEXT_7 = 0.045F;

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         float var3 = WingMotion.this.getPhase(var1);
         float var4 = WingMotion.this.getInterpolatedValue(var2);
         double var5 = (Math.sin(var4) * TEXT_2 - TEXT_3) * var3;
         return WingMotion.this.wingMotionProvider3.getWingOffset(var1, var2).add(0.0, var5, 0.0);
      }

      @Override
      public float getWingPhase() {
         this.count++;
         return TEXT_7;
      }

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         double var3 = this.simplexNoise.getValue((this.count + var2) * TEXT_4, var1 * TEXT_5) * TEXT_6;
         return WingMotion.this.wingMotionProvider3.getWingPosition(var1, var2).add(var3, 0.0, 0.0);
      }

      public WingFlapMotion() {
         this.simplexNoise = new SimplexNoise(RandomSource.create(TEXT_1));
      }
   }

   private interface WingMotionProvider {
      default void reset() {
      }

      float getWingPhase();

      Vec3 getWingPosition(int var1, float var2);

      Vec3 getWingOffset(int var1, float var2);
   }

   private static final class WingRestMotion implements WingMotion.WingMotionProvider {
      public final WingMotion.WingPathCache wingPathCache;
      public final WingMotion.WingPathCache wingPathCache2;
      public static final double TEXT_8 = -23.5;
      public static final double TEXT_9 = -16.0;
      public static final double TEXT_10 = 13.0;
      public static final double TEXT_11 = 29.0;
      public static final double TEXT_12 = 12.0;
      public static final double TEXT_13 = -28.0;
      public static final double TEXT_14 = 4.0;
      public static final double TEXT_15 = 18.3;
      public static final double TEXT_16 = 23.48;

      @Override
      public float getWingPhase() {
         return 0.0F;
      }

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         return this.wingPathCache.getWingOffset(var1);
      }

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         return this.wingPathCache2.getWingOffset(var1);
      }

      public WingRestMotion() {
         this.wingPathCache = WingMotion.WingPathCache.createKeyframeBuilder()
            .addKeyframe(0, 0.0, TEXT_8, TEXT_9)
            .addKeyframe(1, 0.0, TEXT_10, TEXT_11)
            .addKeyframe(2, 0.0, TEXT_12, TEXT_13)
            .addKeyframe(3, 0.0, TEXT_14, TEXT_15)
            .buildCache();
         this.wingPathCache2 = WingMotion.WingPathCache.createKeyframeBuilder().addKeyframe(0, 0.0, 0.0, TEXT_16).buildCache();
      }
   }

   private final class WingMotionSampler implements WingMotion.WingMotionProvider {
      public final WingMotion.WingMotionProvider wingMotionProvider;
      public final WingMotion.WingMotionProvider wingMotionProvider2;
      public final int count2;
      public int count3;
      public int count4;
      public boolean enabled = true;

      public WingMotionSampler(WingMotion.WingMotionProvider var2, WingMotion.WingMotionProvider var3, int var4) {
         this.wingMotionProvider = var2;
         this.wingMotionProvider2 = var3;
         this.count2 = var4;
      }

      public Vec3 getWingOffset(int var1, float var2, boolean var3) {
         Vec3 var4 = var3 ? this.wingMotionProvider.getWingOffset(var1, var2) : this.wingMotionProvider.getWingPosition(var1, var2);
         Vec3 var5 = var3 ? this.wingMotionProvider2.getWingOffset(var1, var2) : this.wingMotionProvider2.getWingPosition(var1, var2);
         float var6 = MathUtil.easeInOutSine(MathUtil.lerp(this.count3, this.count4, var2) / this.count2);
         return new Vec3(
            MathUtil.lerp(var4.x, var5.x, var6),
            MathUtil.lerp(var4.y, var5.y, var6),
            MathUtil.lerp(var4.z, var5.z, var6)
         );
      }

      @Override
      public float getWingPhase() {
         this.count3 = this.count4;
         float var1 = this.wingMotionProvider.getWingPhase();
         float var2 = this.wingMotionProvider2.getWingPhase();
         float var3 = MathUtil.lerp(var1, var2, (float)this.count4 / this.count2);
         if (this.count4 < this.count2) {
            this.count4++;
         } else if (this.enabled) {
            WingMotion.this.setProvider(this.wingMotionProvider2);
         }

         return var3;
      }

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         return this.getWingOffset(var1, var2, true);
      }

      @Override
      public void reset() {
         this.enabled = false;
      }

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         return this.getWingOffset(var1, var2, false);
      }
   }

   private final class WingWaveMotion implements WingMotion.WingMotionProvider {
      public int count5;
      public static final float TEXT_17 = 1.2F;
      public static final double amount = (float) (Math.PI / 2);
      public static final double TEXT_18 = 2.0;
      public static final double TEXT_19 = 16.0;
      public static final double TEXT_20 = 8.0;
      public static final double TEXT_21 = 26.0;
      public static final double TEXT_22 = 12.0;
      public static final float value = (float) Math.PI;
      public static final double TEXT_23 = 2.0;
      public static final float TEXT_24 = 0.375F;
      public static final float TEXT_25 = 0.225F;
      public static final float TEXT_26 = 100.0F;

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         return WingMotion.this.wingMotionProvider3.getWingPosition(var1, var2);
      }

      public WingWaveMotion() {
      }

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         float var3 = WingMotion.this.getPhase(var1);
         float var4 = WingMotion.this.getInterpolatedValue(var2);
         float var5 = var4 - var3 * TEXT_17;
         double var6 = (Math.sin(var5 + amount) - 1.0) / TEXT_18 * TEXT_19 + TEXT_20;
         double var8 = (Math.sin(var5) * TEXT_21 + TEXT_22) * (1.0 - var3 * (Math.min(Math.sin(var5 + value), 0.0) / TEXT_23 + 1.0) * Math.sin(var4));
         return WingMotion.this.wingMotionProvider3.getWingOffset(var1, var2).add(var6, var8, 0.0);
      }

      @Override
      public float getWingPhase() {
         float var1 = MathUtil.lerp(TEXT_24, TEXT_25, this.count5 / TEXT_26);
         if (this.count5 < 100) {
            this.count5++;
         }

         return var1;
      }
   }

   private final class WingMotionSimulator implements WingMotion.WingMotionProvider {
      public static final float TEXT_27 = 1.2F;
      public static final double amount2 = (float) (Math.PI / 2);
      public static final double TEXT_28 = 2.0;
      public static final double TEXT_29 = 20.0;
      public static final double TEXT_30 = 50.0;
      public static final double TEXT_31 = 20.0;
      public static final double TEXT_32 = 14.0;
      public static final float value2 = (float) Math.PI;
      public static final double TEXT_33 = 2.0;
      public static final double TEXT_34 = 4.0;
      public static final float TEXT_35 = 0.67F;

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         float var3 = WingMotion.this.getPhase(var1 + 1);
         float var4 = WingMotion.this.getInterpolatedValue(var2);
         float var5 = var4 - var3 * TEXT_27;
         double var6 = (Math.sin(var5 + amount2) - 1.0) / TEXT_28 * TEXT_29 + (1.0 - var3) * TEXT_30;
         double var8 = (Math.sin(var5) * TEXT_31 + (1.0 - var3) * TEXT_32)
            * (1.0 - var3 * (Math.min(Math.sin(var5 + value2), 0.0) / TEXT_33 + 1.0) * Math.sin(var4));
         return WingMotion.this.wingMotionProvider3.getWingOffset(var1, var2).add(var6, var8, TEXT_34);
      }

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         return WingMotion.this.wingMotionProvider3.getWingPosition(var1, var2);
      }

      public WingMotionSimulator() {
      }

      @Override
      public float getWingPhase() {
         return TEXT_35;
      }
   }

   private final class WingFlutterMotion implements WingMotion.WingMotionProvider {
      public final WingMotion.WingPathCache wingPathCache3;
      public final WingMotion.WingPathCache wingPathCache4;
      public static final double TEXT_36 = 40.0;
      public static final double TEXT_37 = -60.0;
      public static final double TEXT_38 = -50.0;
      public static final double TEXT_39 = 72.0;
      public static final double TEXT_40 = 10.0;
      public static final double TEXT_41 = 100.0;
      public static final double TEXT_42 = -10.0;
      public static final double TEXT_43 = -120.0;
      public static final double TEXT_44 = 10.0;
      public static final double TEXT_45 = 100.0;
      public static final double TEXT_46 = 10.0;
      public static final double TEXT_47 = 20.0;
      public static final double TEXT_48 = 23.48;
      public static final double TEXT_49 = 20.0;
      public static final double TEXT_50 = -70.0;
      public static final double TEXT_51 = 10.0;
      public static final double TEXT_52 = 40.0;
      public static final double TEXT_53 = -20.0;
      public static final double TEXT_54 = 20.0;
      public static final double TEXT_55 = 0.6;
      public static final double TEXT_56 = 5.0;
      public static final double TEXT_57 = 16.0;
      public static final double TEXT_58 = 0.6;
      public static final double TEXT_59 = 4.0;
      public static final double TEXT_60 = 11.0;
      public static final float TEXT_61 = 0.06F;

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         float var3 = WingMotion.this.getPhase(var1);
         float var4 = WingMotion.this.getInterpolatedValue(var2);
         double var5 = Math.sin(var4 - var3 * TEXT_58);
         return this.wingPathCache4.getWingOffset(var1).add(var5 * TEXT_59 * var3, -var5 * TEXT_60 * var3, 0.0);
      }

      @Override
      public float getWingPhase() {
         return TEXT_61;
      }

      public WingFlutterMotion() {
         this.wingPathCache3 = WingMotion.WingPathCache.createKeyframeBuilder()
            .addKeyframe(0, TEXT_36, TEXT_37, TEXT_38)
            .addKeyframe(1, TEXT_39, TEXT_40, TEXT_41)
            .addKeyframe(2, 0.0, TEXT_42, TEXT_43)
            .addKeyframe(3, TEXT_44, 0.0, TEXT_45)
            .buildCache();
         this.wingPathCache4 = WingMotion.WingPathCache.createKeyframeBuilder()
            .addKeyframe(0, TEXT_46, TEXT_47, TEXT_48)
            .addKeyframe(1, 0.0, TEXT_49, TEXT_50)
            .addKeyframe(2, 0.0, TEXT_51, TEXT_52)
            .addKeyframe(3, TEXT_53, 0.0, TEXT_54)
            .buildCache();
      }

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         float var3 = WingMotion.this.getPhase(var1);
         float var4 = WingMotion.this.getInterpolatedValue(var2);
         double var5 = Math.sin(var4 - var3 * TEXT_55);
         return this.wingPathCache3.getWingOffset(var1).add(var5 * TEXT_56 * var3, var5 * TEXT_57 * var3, 0.0);
      }
   }

   public static final class WingPathCache {
      public final ImmutableMap<Integer, Vec3> immutableMap;

      public WingPathCache(ImmutableMap<Integer, Vec3> var1) {
         this.immutableMap = var1;
      }

      public Vec3 getWingOffset(int var1) {
         return (Vec3)this.immutableMap.getOrDefault(var1, Vec3.ZERO);
      }

      public static WingMotionKeyframeBuilder createKeyframeBuilder() {
         return new WingMotionKeyframeBuilder();
      }
   }

   private static final class WingNoiseMotion implements WingMotion.WingMotionProvider {
      public final SimplexNoise simplexNoise2;
      public final WingMotion.WingPathCache wingPathCache5;
      public int count6;
      public static final long TEXT_62 = 1234L;
      public static final double TEXT_63 = 30.0;
      public static final double TEXT_64 = -23.0;
      public static final double TEXT_65 = -50.0;
      public static final double TEXT_66 = -10.0;
      public static final double TEXT_67 = 5.0;
      public static final double TEXT_68 = -10.0;
      public static final double TEXT_69 = -30.0;
      public static final double TEXT_70 = -20.0;
      public static final double TEXT_71 = -20.0;
      public static final double TEXT_72 = -20.0;
      public static final double TEXT_73 = 20.0;
      public static final double TEXT_74 = 0.18;
      public static final double TEXT_75 = 0.13;
      public static final double TEXT_76 = 0.92;
      public static final double TEXT_77 = 0.2;
      public static final double TEXT_78 = 0.13;
      public static final double TEXT_79 = 1.75;
      public static final double TEXT_80 = 4.0;

      @Override
      public Vec3 getWingPosition(int var1, float var2) {
         double var3 = this.simplexNoise2.getValue((this.count6 + var2) * TEXT_77, var1 * TEXT_78) * TEXT_79;
         return new Vec3(-var3, var3 * TEXT_80, 0.0);
      }

      @Override
      public Vec3 getWingOffset(int var1, float var2) {
         double var3 = this.simplexNoise2.getValue((this.count6 + var2) * TEXT_74, var1 * TEXT_75) * TEXT_76 * (var1 + 1);
         return this.wingPathCache5.getWingOffset(var1).add(var3, 0.0, var3);
      }

      public WingNoiseMotion() {
         this.simplexNoise2 = new SimplexNoise(RandomSource.create(TEXT_62));
         this.wingPathCache5 = WingMotion.WingPathCache.createKeyframeBuilder()
            .addKeyframe(0, TEXT_63, TEXT_64, TEXT_65)
            .addKeyframe(1, TEXT_66, TEXT_67, TEXT_68)
            .addKeyframe(2, TEXT_69, TEXT_70, TEXT_71)
            .addKeyframe(3, TEXT_72, 0.0, TEXT_73)
            .buildCache();
      }

      @Override
      public float getWingPhase() {
         this.count6++;
         return 0.0F;
      }
   }
}
