package dev.dimasik.client.system;

import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class PlayerSimulator implements MinecraftAccess {
   public static final double TEXT_7 = 50.0;
   public final Player player;
   public final PlayerSimulator.SimulatedInput simulatedInput;
   public Vec3 position;
   public Vec3 position2;
   public Vec3 position3;
   public AABB bounds;
   public float value4;
   public float value5;
   public boolean enabled2;
   public double amount;
   public int count;
   public boolean enabled3;
   public boolean enabled4;
   public boolean enabled5;
   public boolean enabled6;
   public boolean enabled7;
   public boolean enabled8;
   public boolean enabled9;
   public boolean enabled10;
   private final Object2DoubleMap<TagKey<Fluid>> map;
   private final HashSet<TagKey<Fluid>> tagKeySet;
   private int count2 = 0;
   private boolean enabled11 = false;
   private Vec3 position4;
   private Vec3 position5;
   private double amount2 = 0.0;
   private static final double TEXT_8 = 0.5;
   private static final double TEXT_9 = 50.0;
   private static final double amount3 = 1.0E-4;
   private static final double TEXT_10 = -70.0;
   private static final double TEXT_11 = 0.003;
   private static final double TEXT_12 = 0.003;
   private static final double TEXT_13 = 0.003;
   private static final float TEXT_14 = 0.98F;
   private static final float TEXT_15 = 0.98F;
   private static final double TEXT_16 = -0.2;
   private static final double TEXT_17 = 0.085;
   private static final double TEXT_18 = 0.06;
   private static final double TEXT_19 = 0.1;
   private static final double TEXT_20 = 0.08;
   private static final double TEXT_21 = 0.01;
   private static final float TEXT_22 = 0.9F;
   private static final float TEXT_23 = 0.8F;
   private static final float TEXT_24 = 0.02F;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = 0.54600006F;
   private static final float TEXT_27 = 3.0F;
   private static final float TEXT_28 = 3.0F;
   private static final float TEXT_29 = 0.96F;
   private static final double TEXT_30 = 0.2;
   private static final double TEXT_31 = 0.8;
   private static final double TEXT_32 = 0.6;
   private static final double TEXT_33 = 0.3;
   private static final float TEXT_34 = 0.02F;
   private static final double TEXT_35 = 0.5;
   private static final double TEXT_36 = 0.8;
   private static final double TEXT_37 = 0.5;
   private static final double TEXT_38 = 0.5;
   private static final double TEXT_39 = 4.0;
   private static final double TEXT_40 = 0.6;
   private static final double TEXT_41 = 0.3;
   private static final double TEXT_42 = -0.5;
   private static final float value6 = (float) (Math.PI / 180.0);
   private static final double TEXT_43 = 0.4;
   private static final double TEXT_44 = -1.0;
   private static final double TEXT_45 = 0.75;
   private static final double TEXT_46 = -0.1;
   private static final double TEXT_47 = 0.04;
   private static final double TEXT_48 = 3.2;
   private static final double TEXT_49 = 0.1;
   private static final double TEXT_50 = 0.1;
   private static final double TEXT_51 = 0.99;
   private static final double TEXT_52 = 0.98;
   private static final double TEXT_53 = 0.99;
   private static final float TEXT_54 = 0.91F;
   private static final float TEXT_55 = 0.91F;
   private static final double TEXT_56 = 0.05;
   private static final double TEXT_57 = 0.2;
   private static final double TEXT_58 = -0.1;
   private static final double TEXT_59 = 0.98F;
   private static final double TEXT_60 = 0.6;
   private static final double TEXT_61 = 0.2;
   private static final double amount4 = 1.0E-7;
   private static final float value7 = (float) (Math.PI / 180.0);
   private static final float value8 = (float) (Math.PI / 180.0);
   private static final double TEXT_62 = 16.0;
   private static final double TEXT_63 = 32.0;
   private static final float TEXT_64 = 0.21600002F;
   private static final float TEXT_65 = 0.02F;
   private static final float TEXT_66 = 0.006F;
   private static final float TEXT_67 = 0.1F;
   private static final double amount5 = 1.0E-7;
   private static final double TEXT_68 = 0.2;
   private static final double TEXT_69 = 0.2;
   private static final double TEXT_70 = -0.15F;
   private static final double TEXT_71 = 0.15F;
   private static final double TEXT_72 = -0.15F;
   private static final double TEXT_73 = 0.15F;
   private static final double TEXT_74 = -0.15F;
   private static final double TEXT_75 = 0.05;
   private static final double TEXT_76 = -0.5;
   private static final double TEXT_77 = -0.5;
   private static final double TEXT_78 = -0.5;
   private static final double TEXT_79 = 0.5;
   private static final double TEXT_80 = 0.5;
   private static final float TEXT_81 = 0.42F;
   private static final float TEXT_82 = 0.1F;
   private static final double TEXT_83 = 0.04F;
   private static final double TEXT_84 = 0.5000001;
   private static final double TEXT_85 = 0.4;
   private static final double TEXT_86 = 0.4;
   private static final double TEXT_87 = 0.014;
   private static final double TEXT_88 = 0.11111111F;
   private static final double TEXT_89 = 0.001;
   private static final double TEXT_90 = 0.4;
   private static final double TEXT_91 = 0.003;
   private static final double TEXT_92 = 0.003;
   private static final double TEXT_93 = 0.0045;
   private static final double TEXT_94 = 0.0045;
   private static final double amount6 = Math.PI;
   private static final double TEXT_95 = 180.0;
   private static final double amount7 = Math.PI;
   private static final double TEXT_96 = 180.0;

   private void updateStates() {
      if (this.enabled9) {
         this.enabled9 = this.getEnabled2() && this.getEnabled8() && !this.player.isPassenger();
      } else {
         this.enabled9 = this.getEnabled2()
            && this.isActive()
            && !this.player.isPassenger()
            && this.player.level().getFluidState(this.toBlockPos(this.position)).is(FluidTags.WATER);
      }
   }

   private void updateFluidState() {
      this.enabled10 = this.tagKeySet.contains(FluidTags.WATER);
      this.tagKeySet.clear();
      double var1 = this.getEyeY() - TEXT_88;
      if (!(this.player.getVehicle() instanceof Boat var4 && !var4.isUnderWater() && var4.getBoundingBox().maxY >= var1 && var4.getBoundingBox().minY <= var1)
         )
       {
         BlockPos var8 = BlockPos.containing(this.position.x, var1, this.position.z);
         FluidState var5 = this.player.level().getFluidState(var8);
         double var6 = var8.getY() + var5.getHeight(this.player.level(), var8);
         if (var6 > var1) {
            this.tagKeySet.addAll(var5.tags().toList());
         }
      }
   }

   private void move2(Vec3 var1) {
      Vec3 var2 = var1;
      var2 = this.move3(var2);
      Vec3 var3 = this.move(var2);
      if (var3.lengthSqr() > amount5) {
         this.position = this.position.add(var3);
         this.bounds = this.player.getDimensions(this.player.getPose()).makeBoundingBox(this.position);
      }

      boolean var4 = !Mth.equal(var1.x, var3.x);
      boolean var5 = !Mth.equal(var1.z, var3.z);
      this.enabled6 = var4 || var5;
      this.enabled7 = var1.y != var3.y;
      this.enabled5 = this.enabled7 && var1.y < 0.0;
      if (!this.getEnabled8()) {
         this.updateWaterState();
      }

      if (this.enabled5) {
         this.resetAmount();
      } else if (var1.y < 0.0) {
         this.amount = this.amount - (float)var1.y;
      }

      Vec3 var6 = this.position3;
      if (this.enabled6 || this.enabled7) {
         this.position3 = new Vec3(var4 ? 0.0 : var6.x, this.enabled5 ? 0.0 : var6.y, var5 ? 0.0 : var6.z);
      }
   }

   private Vec3 simulateStep(Vec3 var1, float var2) {
      this.move(this.getGravity(var2), var1);
      this.position3 = this.clampMotion(this.position3);
      this.move2(this.position3);
      Vec3 var3 = this.position3;
      BlockPos var4 = this.toBlockPos(this.position);
      BlockState var5 = this.getBlockState(var4);
      if ((this.enabled6 || this.enabled3)
         && (this.canClimb() || var5 != null && var5.is(Blocks.POWDER_SNOW) && PowderSnowBlock.canEntityWalkOnPowderSnow(this.player))) {
         var3 = new Vec3(var3.x, TEXT_61, var3.z);
      }

      return var3;
   }

   private float getSpeed() {
      float var1 = TEXT_65;
      return this.simulatedInput.input.sprint() ? var1 + TEXT_66 : var1;
   }

   public boolean canClimb() {
      BlockPos var1 = this.toBlockPos(this.position);
      BlockState var2 = this.getBlockState(var1);
      return var2.is(BlockTags.CLIMBABLE) ? true : var2.getBlock() instanceof TrapDoorBlock && this.isLadderTrapdoor(var1, var2);
   }

   private Vec3 clampMotion(Vec3 var1) {
      if (!this.canClimb()) {
         return var1;
      }

      this.resetAmount();
      double var2 = Mth.clamp(var1.x, TEXT_70, TEXT_71);
      double var4 = Mth.clamp(var1.z, TEXT_72, TEXT_73);
      double var6 = Math.max(var1.y, TEXT_74);
      if (var6 < 0.0 && !this.getBlockState(this.toBlockPos(this.position)).is(Blocks.SCAFFOLDING) && this.player.isSuppressingSlidingDownLadder()) {
         var6 = 0.0;
      }

      return new Vec3(var2, var6, var4);
   }

   public int getCount2() {
      return this.count2;
   }

   public double getAmount2() {
      return this.amount2;
   }

   private double getEyeOffset() {
      return this.player.getEyeHeight() < TEXT_85 ? 0.0 : TEXT_86;
   }

   public Vec3 getPosition() {
      return this.position;
   }

   public static PlayerSimulator createSimulator(Player var0, PlayerSimulator.SimulatedInput var1, Vec3 var2) {
      return new PlayerSimulator(
         var0,
         var1,
         var0.position(),
         var0.getPositionCodec().getBase(),
         var2,
         var0.getBoundingBox(),
         var0.getYRot(),
         var0.getXRot(),
         var0.isSprinting(),
         var0.fallDistance,
         0,
         var1.input.jump(),
         var0.isFallFlying(),
         var0.onGround(),
         var0.horizontalCollision,
         var0.verticalCollision,
         var0.isInWater(),
         var0.isSwimming(),
         var0.isUnderWater(),
         getFluidHeights(var0),
         getEyeFluids(var0)
      );
   }

   private Vec3 move3(Vec3 var1) {
      if (var1.y <= 0.0 && this.isOnGround()) {
         double var2 = var1.x;
         double var4 = var1.z;

         double var6;
         for (var6 = TEXT_75;
            var2 != 0.0 && this.player.level().noCollision(this.player, this.bounds.move(var2, TEXT_76, 0.0));
            var2 += var2 > 0.0 ? -var6 : var6
         ) {
            if (var2 < var6 && var2 >= -var6) {
               var2 = 0.0;
               break;
            }
         }

         while (var4 != 0.0 && this.player.level().noCollision(this.player, this.bounds.move(0.0, TEXT_77, var4))) {
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         while (var2 != 0.0 && var4 != 0.0 && this.player.level().noCollision(this.player, this.bounds.move(var2, TEXT_78, var4))) {
            var2 = var2 < var6 && var2 >= -var6 ? 0.0 : (var2 > 0.0 ? var2 - var6 : var2 + var6);
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         if (var1.x != var2 || var1.z != var4) {
            this.enabled11 = true;
         }

         if (this.isSneaking()) {
            var1 = new Vec3(var2, var1.y, var4);
         }
      }

      return var1;
   }

   private void move(float var1, Vec3 var2) {
      Vec3 var3 = applyVelocity(var2, var1, this.value4);
      this.position3 = this.position3.add(var3);
   }

   protected boolean isSneaking() {
      return this.simulatedInput.input.shift() || this.simulatedInput.enabled;
   }

   private boolean getEnabled2() {
      return this.enabled2;
   }

   public boolean isActive() {
      return this.enabled10 && this.getEnabled8();
   }

   private void updateWaterState() {
      if (this.player.getVehicle() instanceof Boat) {
         Boat var1 = (Boat)this.player.getVehicle();
         if (!var1.isUnderWater()) {
            this.enabled8 = false;
            return;
         }
      }

      if (this.isInFluid(FluidTags.WATER, TEXT_87)) {
         this.resetAmount();
         this.enabled8 = true;
      } else {
         this.enabled8 = false;
      }
   }

   private boolean isInFluid(TagKey<Fluid> var1, double var2) {
      if (this.hasChunksLoaded()) {
         return false;
      }

      AABB var4 = this.bounds.deflate(TEXT_89);
      int var5 = Mth.floor(var4.minX);
      int var6 = Mth.ceil(var4.maxX);
      int var7 = Mth.floor(var4.minY);
      int var8 = Mth.ceil(var4.maxY);
      int var9 = Mth.floor(var4.minZ);
      int var10 = Mth.ceil(var4.maxZ);
      double var11 = 0.0;
      boolean var13 = true;
      boolean var14 = false;
      Vec3 var15 = Vec3.ZERO;
      int var16 = 0;
      MutableBlockPos var17 = new MutableBlockPos();

      for (int var18 = var5; var18 < var6; var18++) {
         for (int var19 = var7; var19 < var8; var19++) {
            for (int var20 = var9; var20 < var10; var20++) {
               var17.set(var18, var19, var20);
               FluidState var21 = this.player.level().getFluidState(var17);
               if (var21.is(var1)) {
                  double var22 = var19 + var21.getHeight(this.player.level(), var17);
                  if (var22 >= var4.minY) {
                     var14 = true;
                     var11 = Math.max(var22 - var4.minY, var11);
                     if (var13) {
                        Vec3 var24 = var21.getFlow(this.player.level(), var17);
                        if (var11 < TEXT_90) {
                           var24 = var24.scale(var11);
                        }

                        var15 = var15.add(var24);
                        var16++;
                     }
                  }
               }
            }
         }
      }

      if (var15.length() > 0.0) {
         if (var16 > 0) {
            var15 = var15.scale(1.0 / var16);
         }

         var15 = var15.scale(var2);
         if (Math.abs(this.position3.x) < TEXT_91 && Math.abs(this.position3.z) < TEXT_92 && var15.length() < TEXT_93) {
            var15 = var15.normalize().scale(TEXT_94);
         }

         this.position3 = this.position3.add(var15);
      }

      this.map.put(var1, var11);
      return var14;
   }

   private static Vec3 applyVelocity(Vec3 var0, float var1, float var2) {
      double var3 = var0.lengthSqr();
      if (var3 < amount4) {
         return Vec3.ZERO;
      }

      Vec3 var5 = (var3 > 1.0 ? var0.normalize() : var0).scale(var1);
      float var6 = Mth.sin(var2 * value7);
      float var7 = Mth.cos(var2 * value8);
      return new Vec3(var5.x * var7 - var5.z * var6, var5.y, var5.z * var7 + var5.x * var6);
   }

   private boolean canMove(double var1, double var3, double var5) {
      return this.canMoveTo(this.bounds.move(var1, var3, var5));
   }

   private static Vec3 lerpPosition(Vec3 var0, Vec3 var1, double var2) {
      return new Vec3(var0.x + (var1.x - var0.x) * var2, var0.y + (var1.y - var0.y) * var2, var0.z + (var1.z - var0.z) * var2);
   }

   private Vec3 move(Vec3 var1) {
      AABB var2 = this.bounds;
      List var3 = Collections.emptyList();
      Vec3 var4;
      if (var1.lengthSqr() == 0.0) {
         var4 = var1;
      } else {
         var4 = Entity.collideBoundingBox(this.player, var1, var2, this.player.level(), var3);
      }

      boolean var5 = var1.x != var4.x;
      boolean var6 = var1.y != var4.y;
      boolean var7 = var1.z != var4.z;
      boolean var8 = this.enabled5 || var6 && var1.y < 0.0;
      if (this.player.maxUpStep() > 0.0F && var8 && (var5 || var7)) {
         Vec3 var9 = Entity.collideBoundingBox(this.player, new Vec3(var1.x, this.player.maxUpStep(), var1.z), var2, this.player.level(), var3);
         Vec3 var10 = Entity.collideBoundingBox(
            this.player, new Vec3(0.0, this.player.maxUpStep(), 0.0), var2.expandTowards(var1.x, 0.0, var1.z), this.player.level(), var3
         );
         Vec3 var11 = Entity.collideBoundingBox(this.player, new Vec3(var1.x, 0.0, var1.z), var2.move(var10), this.player.level(), var3).add(var10);
         if (var10.y < this.player.maxUpStep() && var11.horizontalDistanceSqr() > var9.horizontalDistanceSqr()) {
            var9 = var11;
         }

         if (var9.horizontalDistanceSqr() > var4.horizontalDistanceSqr()) {
            return var9.add(Entity.collideBoundingBox(this.player, new Vec3(0.0, -var9.y + var1.y, 0.0), var2.move(var9), this.player.level(), var3));
         }
      }

      return var4;
   }

   public static PlayerSimulator simulate(int var0) {
      PlayerSimulator var1 = simulate(PlayerSimulator.SimulatedInput.fromClientPlayer(mc.player.getLastSentInput()));

      for (int var2 = 0; var2 < var0; var2++) {
         var1.tick8();
      }

      return var1;
   }

   private double getEyeY() {
      return this.position.y + this.player.getEyeHeight();
   }

   private void applyFluid(TagKey<Fluid> var1) {
      this.position3 = this.position3.add(0.0, TEXT_83, 0.0);
   }

   private static HashSet<TagKey<Fluid>> getEyeFluids(Player var0) {
      HashSet var1 = new HashSet();
      if (var0.isEyeInFluid(FluidTags.WATER)) {
         var1.add(FluidTags.WATER);
      }

      if (var0.isEyeInFluid(FluidTags.LAVA)) {
         var1.add(FluidTags.LAVA);
      }

      return var1;
   }

   public BlockPos toBlockPos(Vec3 var1) {
      return new BlockPos(Mth.floor(var1.x), Mth.floor(var1.y), Mth.floor(var1.z));
   }

   public static PlayerSimulator simulate(Player var0, long var1) {
      PlayerSimulator var3 = simulate(var0, PlayerSimulator.SimulatedInput.guessInput(var0));
      var3.advance(var1);
      return var3;
   }

   private double getFluidHeight(TagKey<Fluid> var1) {
      return this.map.getDouble(var1);
   }

   private boolean isLadderTrapdoor(BlockPos var1, BlockState var2) {
      if (!(Boolean)var2.getValue(TrapDoorBlock.OPEN)) {
         return false;
      }

      BlockState var3 = this.player.level().getBlockState(var1.below());
      return var3.is(Blocks.LADDER) && ((Direction)var3.getValue(LadderBlock.FACING)).equals(var2.getValue(TrapDoorBlock.FACING));
   }

   private Vec3 getLookVector(float var1, float var2) {
      float var3 = (float)(var1 * amount6 / TEXT_95);
      float var4 = (float)(-var2 * amount7 / TEXT_96);
      float var5 = Mth.cos(var4);
      float var6 = Mth.sin(var4);
      float var7 = Mth.cos(var3);
      float var8 = Mth.sin(var3);
      return new Vec3(var6 * var7, -var8, var5 * var7);
   }

   private boolean hasChunksLoaded() {
      AABB var1 = this.bounds.inflate(1.0);
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.ceil(var1.maxX);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.ceil(var1.maxZ);
      return !this.player.level().hasChunksAt(var2, var4, var3, var5);
   }

   public static PlayerSimulator simulatePlayer(Player var0, Vec3 var1, long var2) {
      PlayerSimulator var4 = createSimulator(var0, PlayerSimulator.SimulatedInput.guessInput(var0), var1);
      var4.advance(var2);
      return var4;
   }

   public static PlayerSimulator simulateTicks(Player var0, int var1) {
      PlayerSimulator var2 = simulate(var0, PlayerSimulator.SimulatedInput.guessInput(var0));

      for (int var3 = 0; var3 < var1; var3++) {
         var2.tick8();
      }

      return var2;
   }

   private void applyWaterPush(Vec3 var1) {
      if (this.enabled9 && !this.player.isPassenger()) {
         double var2 = this.getPosition2().y;
         double var4 = var2 < TEXT_16 ? TEXT_17 : TEXT_18;
         BlockPos var6 = new BlockPos(Mth.floor(this.position.x), Mth.floor(this.position.y + 1.0 - TEXT_19), Mth.floor(this.position.z));
         if (var2 <= 0.0 || this.simulatedInput.input.jump() || !this.player.level().getBlockState(var6).getFluidState().isEmpty()) {
            this.position3 = this.position3.add(0.0, (var2 - this.position3.y) * var4, 0.0);
         }
      }

      double var19 = this.position3.y;
      double var20 = TEXT_20;
      boolean var21 = this.position3.y <= 0.0;
      if (this.position3.y <= 0.0 && this.hasEffectDuration(MobEffects.SLOW_FALLING)) {
         var20 = TEXT_21;
         this.resetAmount();
      }

      if (this.getEnabled8() && this.player.isAffectedByFluids()) {
         double var25 = this.position.y;
         float var28 = this.getEnabled2() ? TEXT_22 : TEXT_23;
         float var30 = TEXT_24;
         float var32 = (float)this.getAttributeValue(Attributes.WATER_MOVEMENT_EFFICIENCY);
         if (!this.enabled5) {
            var32 *= TEXT_25;
         }

         if (var32 > 0.0F) {
            var28 += (TEXT_26 - var28) * var32 / TEXT_27;
            var30 += (this.getText67() - var30) * var32 / TEXT_28;
         }

         if (this.hasEffectDuration(MobEffects.DOLPHINS_GRACE)) {
            var28 = TEXT_29;
         }

         this.move(var30, var1);
         this.move2(this.position3);
         Vec3 var33 = this.position3;
         if (this.enabled6 && this.canClimb()) {
            var33 = new Vec3(var33.x, TEXT_30, var33.z);
         }

         this.position3 = var33.multiply(var28, TEXT_31, var28);
         Vec3 var34 = this.applyGravity(var20, var21, this.position3);
         this.position3 = var34;
         if (this.enabled6 && this.canMove(var34.x, var34.y + TEXT_32 - this.position.y + var25, var34.z)) {
            this.position3 = new Vec3(var34.x, TEXT_33, var34.z);
         }
      } else if (this.isInLava() && this.player.isAffectedByFluids()) {
         double var24 = this.position.y;
         this.move(TEXT_34, var1);
         this.move2(this.position3);
         if (this.getFluidHeight(FluidTags.LAVA) <= this.getEyeOffset()) {
            this.position3 = this.position3.multiply(TEXT_35, TEXT_36, TEXT_37);
            this.position3 = this.applyGravity(var20, var21, this.position3);
         } else {
            this.position3 = this.position3.scale(TEXT_38);
         }

         if (!this.player.isNoGravity()) {
            this.position3 = this.position3.add(0.0, -var20 / TEXT_39, 0.0);
         }

         if (this.enabled6 && this.canMove(this.position3.x, this.position3.y + TEXT_40 - this.position.y + var24, this.position3.z)) {
            this.position3 = new Vec3(this.position3.x, TEXT_41, this.position3.z);
         }
      } else if (this.enabled4) {
         Vec3 var9 = this.position3;
         if (var9.y > TEXT_42) {
            this.amount = 1.0;
         }

         Vec3 var10 = this.getPosition2();
         float var11 = this.value5 * value6;
         double var12 = Math.sqrt(var10.x * var10.x + var10.z * var10.z);
         double var14 = this.position3.horizontalDistance();
         double var16 = var10.length();
         float var18 = Mth.cos(var11);
         var18 = (float)(var18 * (var18 * Math.min(1.0, var16 / TEXT_43)));
         var9 = this.position3.add(0.0, var20 * (TEXT_44 + var18 * TEXT_45), 0.0);
         if (var9.y < 0.0 && var12 > 0.0) {
            double var7 = var9.y * TEXT_46 * var18;
            var9 = var9.add(var10.x * var7 / var12, var7, var10.z * var7 / var12);
         }

         if (var11 < 0.0F && var12 > 0.0) {
            double var22 = var14 * -Mth.sin(var11) * TEXT_47;
            var9 = var9.add(-var10.x * var22 / var12, var22 * TEXT_48, -var10.z * var22 / var12);
         }

         if (var12 > 0.0) {
            var9 = var9.add((var10.x / var12 * var14 - var9.x) * TEXT_49, 0.0, (var10.z / var12 * var14 - var9.z) * TEXT_50);
         }

         this.position3 = var9.multiply(TEXT_51, TEXT_52, TEXT_53);
         this.move2(this.position3);
      } else {
         BlockPos var23 = this.getBlockBelow();
         float var8 = this.player.level().getBlockState(var23).getBlock().getFriction();
         float var27 = this.enabled5 ? var8 * TEXT_54 : TEXT_55;
         Vec3 var29 = this.simulateStep(var1, var8);
         double var31 = var29.y;
         if (this.hasEffectDuration(MobEffects.LEVITATION)) {
            MobEffectInstance var13 = this.getEffect(MobEffects.LEVITATION);
            if (var13 != null) {
               var31 += (TEXT_56 * (var13.getAmplifier() + 1) - var29.y) * TEXT_57;
            }
         } else if (this.player.level().isClientSide() && !this.player.level().hasChunkAt(var23)) {
            var31 = this.position.y > this.player.level().getMinY() ? TEXT_58 : 0.0;
         } else if (!this.player.isNoGravity()) {
            var31 -= var20;
         }

         this.position3 = new Vec3(var29.x * var27, var31 * TEXT_59, var29.z * var27);
      }

      if (this.player.getAbilities().flying && !this.player.isPassenger()) {
         this.position3 = new Vec3(this.position3.x, var19 * TEXT_60, this.position3.z);
         this.resetAmount();
      }
   }

   private void resetAmount() {
      this.amount = 0.0;
   }

   public void tick() {
      this.position3 = this.position3.add(0.0, this.getEyeHeight() - this.position3.y, 0.0);
      if (this.getEnabled2()) {
         float var1 = (float)Math.toRadians(this.value4);
         this.position3 = this.position3.add(-Mth.sin(var1) * TEXT_68, 0.0, Mth.cos(var1) * TEXT_69);
      }
   }

   public void tick8() {
      this.count2++;
      this.enabled11 = false;
      if (!(this.position.y <= TEXT_10)) {
         this.simulatedInput.update();
         this.updateWaterState();
         this.updateFluidState();
         this.updateStates();
         if (this.count > 0) {
            this.count--;
         }

         this.enabled3 = this.simulatedInput.input.jump();
         double var1 = this.position3.x;
         double var3 = this.position3.y;
         double var5 = this.position3.z;
         if (Math.abs(this.position3.x) < TEXT_11) {
            var1 = 0.0;
         }

         if (Math.abs(this.position3.y) < TEXT_12) {
            var3 = 0.0;
         }

         if (Math.abs(this.position3.z) < TEXT_13) {
            var5 = 0.0;
         }

         if (this.enabled5) {
            this.enabled4 = false;
         }

         this.position3 = new Vec3(var1, var3, var5);
         if (this.enabled3) {
            double var7 = this.isInLava() ? this.getFluidHeight(FluidTags.LAVA) : this.getFluidHeight(FluidTags.WATER);
            boolean var9 = this.getEnabled8() && var7 > 0.0;
            double var10 = this.getEyeOffset();
            if (!var9 || this.enabled5 && !(var7 > var10)) {
               if (!this.isInLava() || this.enabled5 && !(var7 > var10)) {
                  if ((this.enabled5 || var9 && var7 <= var10) && this.count == 0) {
                     this.tick();
                     this.count = 10;
                  }
               } else {
                  this.applyFluid(FluidTags.LAVA);
               }
            } else {
               this.applyFluid(FluidTags.WATER);
            }
         }

         float var12 = this.simulatedInput.value2 * TEXT_14;
         float var8 = this.simulatedInput.value * TEXT_15;
         float var13 = 0.0F;
         if (this.hasEffectDuration(MobEffects.SLOW_FALLING) || this.hasEffectDuration(MobEffects.LEVITATION)) {
            this.resetAmount();
         }

         this.position4 = this.position;
         this.position5 = this.position3;
         this.applyWaterPush(new Vec3(var12, var13, var8));
         this.position2 = this.position2 != null ? this.position2 : this.position;
      }
   }

   public boolean isInLava() {
      return this.map.getDouble(FluidTags.LAVA) > 0.0;
   }

   public boolean hasEffectDuration(Holder<MobEffect> var1) {
      MobEffectInstance var2 = this.player.getEffect(var1);
      return var2 != null && var2.getDuration() >= this.count2;
   }

   public PlayerSimulator copy() {
      return new PlayerSimulator(
         this.player,
         this.simulatedInput,
         this.position,
         this.position2,
         this.position3,
         this.bounds,
         this.value4,
         this.value5,
         this.enabled2,
         this.amount,
         this.count,
         this.enabled3,
         this.enabled4,
         this.enabled5,
         this.enabled6,
         this.enabled7,
         this.enabled8,
         this.enabled9,
         this.enabled10,
         new Object2DoubleArrayMap(this.map),
         new HashSet<>(this.tagKeySet)
      );
   }

   private float getText67() {
      return TEXT_67;
   }

   public static PlayerSimulator simulate(PlayerSimulator.SimulatedInput var0) {
      LocalPlayer var1 = mc.player;
      return new PlayerSimulator(
         var1,
         var0,
         var1.position(),
         var1.getPositionCodec().getBase(),
         var1.getDeltaMovement(),
         var1.getBoundingBox(),
         var1.getYRot(),
         var1.getXRot(),
         var1.isSprinting(),
         var1.fallDistance,
         0,
         var0.input.jump(),
         var1.isFallFlying(),
         var1.onGround(),
         var1.horizontalCollision,
         var1.verticalCollision,
         var1.isInWater(),
         var1.isSwimming(),
         var1.isUnderWater(),
         getFluidHeights(var1),
         getEyeFluids(var1)
      );
   }

   public void advance(long var1) {
      double var3 = var1 / TEXT_9;
      int var5 = (int)Math.floor(var3);
      double var6 = var3 - var5;

      for (int var8 = 0; var8 < var5; var8++) {
         this.tick8();
      }

      if (var6 > amount3) {
         Vec3 var26 = this.position;
         Vec3 var9 = this.position2;
         Vec3 var10 = this.position3;
         boolean var11 = this.enabled5;
         boolean var12 = this.enabled6;
         boolean var13 = this.enabled7;
         double var14 = this.amount;
         int var16 = this.count;
         boolean var17 = this.enabled8;
         boolean var18 = this.enabled9;
         boolean var19 = this.enabled10;
         boolean var20 = this.enabled4;
         Object2DoubleArrayMap var21 = new Object2DoubleArrayMap(this.map);
         HashSet var22 = new HashSet<>(this.tagKeySet);
         this.tick8();
         Vec3 var23 = this.position;
         Vec3 var24 = this.position2;
         Vec3 var25 = this.position3;
         this.position = lerpPosition(var26, var23, var6);
         this.position2 = lerpPosition(var9, var24, var6);
         this.position3 = lerpPosition(var10, var25, var6);
         this.bounds = this.player.getDimensions(this.player.getPose()).makeBoundingBox(this.position);
         this.enabled5 = var11;
         this.enabled6 = var12;
         this.enabled7 = var13;
         this.amount = var14;
         this.count = var16;
         this.enabled8 = var17;
         this.enabled9 = var18;
         this.enabled10 = var19;
         this.enabled4 = var20;
         this.map.clear();
         this.map.putAll(var21);
         this.tagKeySet.clear();
         this.tagKeySet.addAll(var22);
         this.amount2 = var6;
      } else {
         this.amount2 = 0.0;
      }
   }

   private boolean canMoveTo(AABB var1) {
      return this.player.level().noCollision(this.player, var1) && !this.player.level().containsAnyLiquid(var1);
   }

   private Vec3 applyGravity(double var1, boolean var3, Vec3 var4) {
      return this.player.isNoGravity() ? var4 : var4.add(0.0, -var1 / (var3 ? TEXT_62 : TEXT_63), 0.0);
   }

   public double getAttributeValue(Holder<Attribute> var1) {
      return this.player.getAttributeValue(var1);
   }

   private MobEffectInstance getEffect(Holder<MobEffect> var1) {
      MobEffectInstance var2 = this.player.getEffect(var1);
      return var2 != null && var2.getDuration() >= this.count2 ? var2 : null;
   }

   private Vec3 getPosition2() {
      return this.getLookVector(this.value5, this.value4);
   }

   private float getJumpBoost() {
      if (this.hasEffectDuration(MobEffects.JUMP_BOOST)) {
         MobEffectInstance var1 = this.getEffect(MobEffects.JUMP_BOOST);
         return TEXT_82 * (var1.getAmplifier() + 1);
      } else {
         return 0.0F;
      }
   }

   private float getGravity(float var1) {
      return this.enabled5 ? this.getText67() * (TEXT_64 / (var1 * var1 * var1)) : this.getSpeed();
   }

   public PlayerSimulator(
      Player var1,
      PlayerSimulator.SimulatedInput var2,
      Vec3 var3,
      Vec3 var4,
      Vec3 var5,
      AABB var6,
      float var7,
      float var8,
      boolean var9,
      double var10,
      int var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20,
      Object2DoubleMap<TagKey<Fluid>> var21,
      HashSet<TagKey<Fluid>> var22
   ) {
      this.player = var1;
      this.simulatedInput = var2;
      this.position = var3;
      this.position2 = var4;
      this.position3 = var5;
      this.bounds = var6;
      this.value4 = var7;
      this.value5 = var8;
      this.enabled2 = var9;
      this.amount = var10;
      this.count = var12;
      this.enabled3 = var13;
      this.enabled4 = var14;
      this.enabled5 = var15;
      this.enabled6 = var16;
      this.enabled7 = var17;
      this.enabled8 = var18;
      this.enabled9 = var19;
      this.enabled10 = var20;
      this.map = var21;
      this.tagKeySet = var22;
      this.position4 = var3;
      this.position5 = var5;
   }

   public BlockState getBlockState(BlockPos var1) {
      return this.player.level().getBlockState(var1);
   }

   private boolean isOnGround() {
      return this.enabled5 || this.amount < TEXT_79 && !this.player.level().noCollision(this.player, this.bounds.move(0.0, this.amount - TEXT_80, 0.0));
   }

   private BlockPos getBlockBelow() {
      return BlockPos.containing(this.position.x, this.bounds.minY - TEXT_84, this.position.z);
   }

   private boolean getEnabled8() {
      return this.enabled8;
   }

   public static PlayerSimulator createSnapshot(long var0) {
      PlayerSimulator var2 = simulate(PlayerSimulator.SimulatedInput.fromClientPlayer(mc.player.getLastSentInput()));
      var2.advance(var0);
      return var2;
   }

   private float getEyeHeight() {
      return TEXT_81 * this.getJumpFactor() + this.getJumpBoost();
   }

   private float getJumpFactor() {
      float var1 = 0.0F;
      Block var2 = this.getBlockState(this.toBlockPos(this.position)).getBlock();
      if (var2 != null) {
         var1 = var2.getJumpFactor();
      }

      float var3 = 0.0F;
      Block var4 = this.getBlockState(this.getBlockBelow()).getBlock();
      if (var4 != null) {
         var3 = var4.getJumpFactor();
      }

      return var1 == 1.0F ? var3 : var1;
   }

   public static PlayerSimulator simulate(Player var0, PlayerSimulator.SimulatedInput var1) {
      return new PlayerSimulator(
         var0,
         var1,
         var0.position(),
         var0.getPositionCodec().getBase(),
         var0.position().subtract(new Vec3(var0.xo, var0.yo, var0.zo)),
         var0.getBoundingBox(),
         var0.getYRot(),
         var0.getXRot(),
         var0.isSprinting(),
         var0.fallDistance,
         0,
         var1.input.jump(),
         var0.isFallFlying(),
         var0.onGround(),
         var0.horizontalCollision,
         var0.verticalCollision,
         var0.isInWater(),
         var0.isSwimming(),
         var0.isUnderWater(),
         getFluidHeights(var0),
         getEyeFluids(var0)
      );
   }

   private static Object2DoubleMap<TagKey<Fluid>> getFluidHeights(Player var0) {
      Object2DoubleArrayMap var1 = new Object2DoubleArrayMap();
      var1.put(FluidTags.WATER, var0.getFluidHeight(FluidTags.WATER));
      var1.put(FluidTags.LAVA, var0.getFluidHeight(FluidTags.LAVA));
      return var1;
   }

   public static class SimulatedInput extends ClientInput {
      public boolean enabled = false;
      public float value;
      public float value2;
      public Input input;
      public static final double TEXT_1 = 0.121;
      public static final float TEXT_2 = -1.0F;
      public static final float TEXT_3 = -1.0F;
      public static final float TEXT_4 = 0.3F;
      public static final float TEXT_5 = 0.3F;
      public static final float value3 = (float) (Math.PI / 180.0);
      public static final double TEXT_6 = 0.001;

      public SimulatedInput(Input var1) {
         this.input = var1;
      }

      public static PlayerSimulator.SimulatedInput fromClientPlayer(Input var0) {
         return new PlayerSimulator.SimulatedInput(var0);
      }

      public void update() {
         if (this.input.forward() != this.input.backward()) {
            this.value = this.input.forward() ? 1.0F : TEXT_2;
         } else {
            this.value = 0.0F;
         }

         if (this.input.left() == this.input.right()) {
            this.value2 = 0.0F;
         } else {
            this.value2 = this.input.left() ? 1.0F : TEXT_3;
         }

         if (this.input.shift()) {
            this.value2 = this.value2 * TEXT_4;
            this.value = this.value * TEXT_5;
         }
      }

      public static PlayerSimulator.SimulatedInput guessInput(Player var0) {
         Vec3 var1 = var0.getDeltaMovement();
         float var2 = var0.getYRot() * value3;
         double var3 = -Mth.sin(var2) * var1.x + Mth.cos(var2) * var1.z;
         double var5 = Mth.cos(var2) * var1.x + Mth.sin(var2) * var1.z;
         double var7 = TEXT_6;
         return new PlayerSimulator.SimulatedInput(
            new Input(var3 > var7, var3 < -var7, var5 > var7, var5 < -var7, false, var0.isShiftKeyDown(), var0.isSprinting())
         );
      }

      public String toString() {
         return ""
            + this.input.forward()
            + this.input.backward()
            + this.input.left()
            + this.input.right()
            + this.input.jump()
            + this.input.sprint()
            + this.input.shift();
      }
   }
}
