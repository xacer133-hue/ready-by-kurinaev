package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.GhostHit;
import dev.dimasik.client.module.render.Particles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ParticleEmitter {
   private static final long TEXT_1 = 1500L;
   private static final double TEXT_2 = 0.2;
   private static final double TEXT_3 = 0.32;
   private static final double TEXT_4 = 0.12;
   private static final double TEXT_5 = 0.12;
   private static final Map<Integer, ParticleEmitter.EmitterSnapshot> map = new HashMap<>();
   private static final Map<UUID, ParticleEmitter.EmitterSnapshot> map2 = new HashMap<>();
   private static final Map<Integer, Long> map3 = new HashMap<>();
   private static final Map<UUID, Long> map4 = new HashMap<>();
   private static final Map<LivingEntityRenderState, ParticleEmitter.EmitterTrackedEntity> map5 = new WeakHashMap<>();
   private static final Map<LivingEntityRenderState, Object> map6 = new WeakHashMap<>();
   private static final double TEXT_6 = 0.9375;
   private static final long TEXT_7 = 31L;
   private static final long TEXT_8 = 1500L;
   private static final long TEXT_9 = 1500L;
   private static final double TEXT_10 = 0.2;
   private static final double TEXT_11 = 0.32;
   private static final double TEXT_12 = 0.12;
   private static final double TEXT_13 = 0.12;
   private static final double TEXT_14 = 0.12;
   private static final double TEXT_15 = 0.12;
   private static final double TEXT_16 = 0.16;
   private static final double TEXT_17 = 0.73;
   private static final double TEXT_18 = 0.27;
   private static final double TEXT_19 = 0.5;
   private static final double TEXT_20 = 0.8;
   private static final double TEXT_21 = 0.5;
   private static final double TEXT_22 = 0.36;
   private static final double TEXT_23 = 0.39;
   private static final double TEXT_24 = 0.5;
   private static final double TEXT_25 = 0.7;
   private static final double TEXT_26 = 0.35;
   private static final double TEXT_27 = 0.4;
   private static final double TEXT_28 = -1.0;
   private static final double TEXT_29 = 0.48;
   private static final double TEXT_30 = 0.42;
   private static final double TEXT_31 = 0.02;
   private static final double TEXT_32 = 0.36;
   private static final double TEXT_33 = -1.0;
   private static final double TEXT_34 = 0.12;
   private static final double TEXT_35 = 0.2;
   private static final double TEXT_36 = 0.5;
   private static final double TEXT_37 = 0.5;
   private static final double TEXT_38 = 0.72;
   private static final double TEXT_39 = 0.28;
   private static final double TEXT_40 = 0.68;
   private static final double TEXT_41 = 0.32;
   private static final double TEXT_42 = 0.5;
   private static final double TEXT_43 = 0.5;
   private static final double TEXT_44 = 0.62;
   private static final double TEXT_45 = 0.34;
   private static final double TEXT_46 = 0.34;
   private static final double TEXT_47 = 0.5;
   private static final double TEXT_48 = 0.78;
   private static final double TEXT_49 = 0.5;
   private static final double TEXT_50 = 0.78;
   private static final double TEXT_51 = 0.02;
   private static final double TEXT_52 = 0.32;
   private static final double TEXT_53 = -1.0;
   private static final double TEXT_54 = 0.18;
   private static final double TEXT_55 = 0.18;
   private static final double TEXT_56 = -1.0;
   private static final double TEXT_57 = 0.18;
   private static final double TEXT_58 = 0.18;
   private static final double TEXT_59 = 0.5;
   private static final double TEXT_60 = 0.24;
   private static final double TEXT_61 = 0.5;
   private static final double TEXT_62 = 0.58;
   private static final double TEXT_63 = 0.24;
   private static final double TEXT_64 = 0.3;
   private static final double TEXT_65 = 0.22;
   private static final double TEXT_66 = 0.3;
   private static final double TEXT_67 = 0.53;
   private static final double TEXT_68 = 0.5;
   private static final double TEXT_69 = 0.88;
   private static final double TEXT_70 = 0.25;
   private static final double TEXT_71 = 0.35;
   private static final double TEXT_72 = 0.03;
   private static final double TEXT_73 = 0.38;
   private static final double TEXT_74 = -1.0;
   private static final double TEXT_75 = 0.42;
   private static final double TEXT_76 = 0.16;
   private static final double TEXT_77 = 0.22;
   private static final double TEXT_78 = 0.08;
   private static final double TEXT_79 = 0.22;
   private static final double TEXT_80 = 1.5;
   private static final double TEXT_81 = 0.3;
   private static final double TEXT_82 = 0.5;
   private static final double TEXT_83 = 0.18;
   private static final double TEXT_84 = 0.5;
   private static final double TEXT_85 = 0.5;
   private static final double TEXT_86 = 0.5;
   private static final double TEXT_87 = 1.45;
   private static final double TEXT_88 = 0.4;
   private static final double TEXT_89 = 0.3;
   private static final double TEXT_90 = 0.5;
   private static final double TEXT_91 = 0.72;
   private static final double TEXT_92 = 0.68;
   private static final double TEXT_93 = 0.55;
   private static final double TEXT_94 = 0.3;
   private static final double TEXT_95 = 0.48;
   private static final double TEXT_96 = 0.3;
   private static final double TEXT_97 = 0.5;
   private static final double TEXT_98 = 0.66;
   private static final double TEXT_99 = -1.0;
   private static final double TEXT_100 = 0.38;
   private static final double TEXT_101 = 0.33;
   private static final double TEXT_102 = 0.02;
   private static final double TEXT_103 = 0.4;
   private static final double TEXT_104 = -1.0;
   private static final double TEXT_105 = 0.2;
   private static final double TEXT_106 = 0.18;
   private static final double TEXT_107 = 0.5;
   private static final long TEXT_108 = 1500L;
   private static final long TEXT_109 = 1500L;

   private static ParticleEmitter.EmitterSnapshot snapshot(LivingEntityRenderState var0, Model var1, double var2) {
      ArrayList var4 = new ArrayList();
      collectEmitters(var1.root(), new PoseStack(), var4, 1.0);
      return pickEmitter(var4, var0, var2);
   }

   private static Vec3 randomVelocity2(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < TEXT_39) {
         var9 = var3 * (TEXT_40 + var0.nextDouble() * TEXT_41);
         var7 = (var0.nextDouble() - TEXT_42) * var1;
         var11 = (var0.nextDouble() - TEXT_43) * var1;
      } else if (var5 < TEXT_44) {
         var9 = var3 * (TEXT_45 + var0.nextDouble() * TEXT_46);
         var7 = (var0.nextDouble() - TEXT_47) * var1 * TEXT_48;
         var11 = (var0.nextDouble() - TEXT_49) * var1 * TEXT_50;
      } else {
         var9 = var3 * (TEXT_51 + var0.nextDouble() * TEXT_52);
         var7 = (var0.nextBoolean() ? 1.0 : TEXT_53) * var1 * (TEXT_54 + var0.nextDouble() * TEXT_55);
         var11 = (var0.nextBoolean() ? 1.0 : TEXT_56) * var1 * (TEXT_57 + var0.nextDouble() * TEXT_58);
      }

      return new Vec3(var7, var9 - var3 * TEXT_59, var11);
   }

   private static Vec3 randomOffset(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      if (var5 < TEXT_16) {
         var7 = var3 * (TEXT_17 + var0.nextDouble() * TEXT_18);
         var9 = (var0.nextDouble() - TEXT_19) * var1 * TEXT_20;
      } else if (var5 < TEXT_21) {
         var7 = var3 * (TEXT_22 + var0.nextDouble() * TEXT_23);
         var9 = (var0.nextDouble() - TEXT_24) * var1;
      } else if (var5 < TEXT_25) {
         var7 = var3 * (TEXT_26 + var0.nextDouble() * TEXT_27);
         var9 = (var0.nextBoolean() ? 1.0 : TEXT_28) * var1 * (TEXT_29 + var0.nextDouble() * TEXT_30);
      } else {
         var7 = var3 * (TEXT_31 + var0.nextDouble() * TEXT_32);
         var9 = (var0.nextBoolean() ? 1.0 : TEXT_33) * var1 * (TEXT_34 + var0.nextDouble() * TEXT_35);
      }

      return new Vec3(var9, var7 - var3 * TEXT_36, (var0.nextDouble() - TEXT_37) * var1 * TEXT_38);
   }

   public static void captureModel(LivingEntityRenderState var0, Object var1) {
      if (isEnabledInConfig() && var0 != null && var1 instanceof Model && map5.containsKey(var0)) {
         map6.putIfAbsent(var0, var1);
      }
   }

   public static void cleanup() {
      long var0 = System.currentTimeMillis();
      map.entrySet().removeIf(var2 -> var0 - var2.getValue().capturedAt > TEXT_109);
      map2.entrySet().removeIf(var2 -> var0 - var2.getValue().capturedAt > TEXT_108);
      map3.keySet().retainAll(map.keySet());
      map4.keySet().retainAll(map2.keySet());
   }

   private static ParticleEmitter.EmitterSnapshot buildSnapshot(HumanoidRenderState var0, HumanoidModel<?> var1, double var2) {
      ArrayList var4 = new ArrayList();
      emitParticles(var1.head, var4, TEXT_10);
      emitParticles(var1.body, var4, TEXT_11);
      emitParticles(var1.rightArm, var4, TEXT_12);
      emitParticles(var1.leftArm, var4, TEXT_13);
      emitParticles(var1.rightLeg, var4, TEXT_14);
      emitParticles(var1.leftLeg, var4, TEXT_15);
      return pickEmitter(var4, var0, var2);
   }

   private static Vec3 randomPoint(Random var0, double var1, double var3, ParticleEmitter.EntityRigType var5) {
      return switch (var5) {
         case HUMANOID -> randomOffset(var0, var1, var3);
         case CREEPER -> randomVelocity2(var0, var1, var3);
         case SPIDER -> randomVelocity(var0, var1, var3);
         case QUADRUPED -> randomOffset2(var0, var1, var3);
      };
   }

   public static void emitParticles(AvatarRenderState var0, HumanoidModel<?> var1) {
      if (isEnabledInConfig() && var0 != null && var1 != null && !GhostHit.hasGhost(var0)) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null || var0.id != var2.player.getId()) {
            if (shouldEmit(var0.id)) {
               ParticleEmitter.EmitterSnapshot var3 = buildSnapshot(var0, var1, TEXT_6);
               if (var3 != null) {
                  map.put(var0.id, var3);
               }
            }
         }
      }
   }

   private ParticleEmitter() {
   }

   private static AABB getInterpolatedBox(LivingEntity var0, float var1) {
      double var2 = Mth.lerp(var1, var0.xOld, var0.getX());
      double var4 = Mth.lerp(var1, var0.yOld, var0.getY());
      double var6 = Mth.lerp(var1, var0.zOld, var0.getZ());
      return var0.getBoundingBox().move(var2 - var0.getX(), var4 - var0.getY(), var6 - var0.getZ());
   }

   private static ParticleEmitter.EmitterSnapshot pickEmitter(
      List<ParticleEmitter.EmitterBounds> var0, LivingEntityRenderState var1, double var2
   ) {
      if (var0.isEmpty()) {
         return null;
      }

      double var4 = 0.0;

      for (ParticleEmitter.EmitterBounds var7 : var0) {
         var4 += var7.weight;
      }

      return var4 <= 0.0
         ? null
         : new ParticleEmitter.EmitterSnapshot(
            List.copyOf(var0), var4, new Vec3(var1.x, var1.y, var1.z), var1.bodyRot, var2, System.currentTimeMillis()
         );
   }

   private static boolean shouldEmit(int var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level == null) {
         return false;
      }

      long var2 = var1.level.getGameTime();
      Long var4 = map3.put(var0, var2);
      return var4 == null || var4 != var2;
   }

   public static void onModelChanged(LivingEntityRenderState var0, Object var1) {
      if (isEnabledInConfig() && var0 != null && var1 instanceof Model var2) {
         if (map6.get(var0) == var1) {
            map6.remove(var0);
            ParticleEmitter.EmitterTrackedEntity var3 = map5.remove(var0);
            if (var3 != null) {
               ParticleEmitter.EmitterSnapshot var4 = buildSnapshot(var0, var2, var3.scale);
               if (var4 != null) {
                  if (var3.player) {
                     map.put(var3.id, var4);
                  } else {
                     map2.put(var3.uuid, var4);
                  }
               }
            }
         }
      }
   }

   public static void clear() {
      map.clear();
      map2.clear();
      map3.clear();
      map4.clear();
      map5.clear();
      map6.clear();
   }

   private static Vec3 randomVelocity(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < TEXT_60) {
         var7 = (var0.nextDouble() - TEXT_61) * var1 * TEXT_62;
         var9 = var3 * (TEXT_63 + var0.nextDouble() * TEXT_64);
         var11 = -var1 * (TEXT_65 + var0.nextDouble() * TEXT_66);
      } else if (var5 < TEXT_67) {
         var7 = (var0.nextDouble() - TEXT_68) * var1 * TEXT_69;
         var9 = var3 * (TEXT_70 + var0.nextDouble() * TEXT_71);
         var11 = var1 * (TEXT_72 + var0.nextDouble() * TEXT_73);
      } else {
         int var13 = var0.nextInt(8);
         int var14 = var13 / 2;
         double var15 = (var13 & 1) == 0 ? TEXT_74 : 1.0;
         var7 = var15 * var1 * (TEXT_75 + var14 * TEXT_76 + var0.nextDouble() * TEXT_77);
         var9 = var3 * (TEXT_78 + var0.nextDouble() * TEXT_79);
         var11 = (var14 - TEXT_80) * var1 * TEXT_81 + (var0.nextDouble() - TEXT_82) * var1 * TEXT_83;
      }

      return new Vec3(var7, var9 - var3 * TEXT_84, var11);
   }

   private static void emitParticles(ModelPart var0, List<ParticleEmitter.EmitterBounds> var1, double var2) {
      collectEmitters(var0, new PoseStack(), var1, var2);
   }

   public static boolean isEnabledInConfig() {
      try {
         if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
            Particles var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getParticles();
            return var0 != null && var0.isEnabled() && var0.isKillEffectEnabled();
         } else {
            return false;
         }
      } catch (Throwable var1) {
         return false;
      }
   }

   private static void collectEmitters(ModelPart var0, PoseStack var1, List<ParticleEmitter.EmitterBounds> var2, double var3) {
      if (var0 != null && var0.visible && !var0.skipDraw) {
         ArrayList<ParticleEmitter.EmitterBounds> var5 = new ArrayList<>();
         var0.visit(var1, (var1x, var2x, var3x, var4) -> var5.add(ParticleEmitter.EmitterBounds.from(var1x.pose(), var4)));
         double var6 = 0.0;

         for (ParticleEmitter.EmitterBounds var9 : var5) {
            var6 += var9.weight;
         }

         if (!(var6 <= 0.0)) {
            double var12 = var3 / var6;

            for (ParticleEmitter.EmitterBounds var11 : var5) {
               var2.add(var11.withWeight(var11.weight * var12));
            }
         }
      }
   }

   private static ParticleEmitter.EntityRigType getRigType(LivingEntity var0) {
      if (var0 instanceof Creeper) {
         return ParticleEmitter.EntityRigType.CREEPER;
      } else if (var0 instanceof Spider) {
         return ParticleEmitter.EntityRigType.SPIDER;
      } else {
         return var0 instanceof Animal ? ParticleEmitter.EntityRigType.QUADRUPED : ParticleEmitter.EntityRigType.HUMANOID;
      }
   }

   private static ParticleEmitter.EmitterSnapshot buildSnapshot(LivingEntityRenderState var0, Model var1, double var2) {
      return var1 instanceof HumanoidModel var4 && var0 instanceof HumanoidRenderState var5 ? buildSnapshot(var5, var4, var2) : snapshot(var0, var1, var2);
   }

   private static ParticleEmitter.EmitterSnapshot getSnapshot(LivingEntity var0) {
      long var1 = System.currentTimeMillis();
      if (var0 instanceof Player) {
         ParticleEmitter.EmitterSnapshot var3 = map.get(var0.getId());
         if (var3 != null && var1 - var3.capturedAt <= TEXT_8) {
            return var3;
         }
      }

      ParticleEmitter.EmitterSnapshot var4 = map2.get(var0.getUUID());
      return var4 != null && var1 - var4.capturedAt <= TEXT_9 ? var4 : null;
   }

   private static Vec3 randomOffset2(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < TEXT_85) {
         var7 = (var0.nextDouble() - TEXT_86) * var1 * TEXT_87;
         var9 = var3 * (TEXT_88 + var0.nextDouble() * TEXT_89);
         var11 = (var0.nextDouble() - TEXT_90) * var1 * TEXT_91;
      } else if (var5 < TEXT_92) {
         var7 = var1 * (TEXT_93 + var0.nextDouble() * TEXT_94);
         var9 = var3 * (TEXT_95 + var0.nextDouble() * TEXT_96);
         var11 = (var0.nextDouble() - TEXT_97) * var1 * TEXT_98;
      } else {
         var7 = (var0.nextBoolean() ? 1.0 : TEXT_99) * var1 * (TEXT_100 + var0.nextDouble() * TEXT_101);
         var9 = var3 * (TEXT_102 + var0.nextDouble() * TEXT_103);
         var11 = (var0.nextBoolean() ? 1.0 : TEXT_104) * var1 * (TEXT_105 + var0.nextDouble() * TEXT_106);
      }

      return new Vec3(var7, var9 - var3 * TEXT_107, var11);
   }

   private static boolean shouldSpawn(UUID var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level == null) {
         return false;
      }

      long var2 = var1.level.getGameTime();
      Long var4 = map4.put(var0, var2);
      return var4 == null || var4 != var2;
   }

   public static List<Vec3> getEmissionPoints(LivingEntity var0, int var1) {
      ArrayList var2 = new ArrayList(var1);
      if (var0 != null && var1 > 0) {
         ParticleEmitter.EmitterSnapshot var3 = getSnapshot(var0);
         Random var4 = new Random(var0.getId() * TEXT_7 ^ System.nanoTime());
         if (var3 != null) {
            for (int var16 = 0; var16 < var1; var16++) {
               var2.add(var3.sample(var4));
            }

            return var2;
         } else {
            float var5 = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
            AABB var6 = getInterpolatedBox(var0, var5);
            Vec3 var7 = var6.getCenter();
            double var8 = var6.getXsize();
            double var10 = var6.getYsize();
            ParticleEmitter.EntityRigType var12 = getRigType(var0);
            float var13 = var0.getViewYRot(var5);

            for (int var14 = 0; var14 < var1; var14++) {
               Vec3 var15 = randomPoint(var4, var8, var10, var12).yRot((float)Math.toRadians(-var13));
               var2.add(var7.add(var15));
            }

            return var2;
         }
      } else {
         return var2;
      }
   }

   public static void emitParticles(LivingEntity var0, LivingEntityRenderState var1) {
      if (isEnabledInConfig() && var0 != null && var1 != null && !(var0 instanceof ArmorStand)) {
         Minecraft var2 = Minecraft.getInstance();
         if (var0 != var2.player && !(var0 instanceof Player)) {
            if (shouldSpawn(var0.getUUID())) {
               map5.put(var1, new ParticleEmitter.EmitterTrackedEntity(var0.getUUID(), var0.getId(), false, var1.scale));
            }
         }
      }
   }

   private record EmitterBounds(Matrix4f transform, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, double weight) {
      public Vec3 sample(Random var1) {
         Vector3f var2 = new Vector3f(
            Mth.lerp(var1.nextFloat(), this.minX, this.maxX) / 16.0F,
            Mth.lerp(var1.nextFloat(), this.minY, this.maxY) / 16.0F,
            Mth.lerp(var1.nextFloat(), this.minZ, this.maxZ) / 16.0F
         );
         this.transform.transformPosition(var2);
         return new Vec3(var2.x, var2.y, var2.z);
      }

      public static ParticleEmitter.EmitterBounds from(Matrix4f var0, Cube var1) {
         double var2 = Math.max(1.0, (var1.maxX - var1.minX) * (var1.maxY - var1.minY) * (var1.maxZ - var1.minZ));
         return new ParticleEmitter.EmitterBounds(new Matrix4f(var0), var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2);
      }

      public ParticleEmitter.EmitterBounds withWeight(double var1) {
         return new ParticleEmitter.EmitterBounds(this.transform, this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ, var1);
      }
   }

   private enum EntityRigType {
      HUMANOID,
      CREEPER,
      SPIDER,
      QUADRUPED;
   }

   private record EmitterTrackedEntity(UUID uuid, int id, boolean player, double scale) {
      public int getId() {
         return this.id;
      }
   }

   private record EmitterSnapshot(
      List<ParticleEmitter.EmitterBounds> cuboids, double totalWeight, Vec3 entityPosition, float bodyYaw, double modelScale, long capturedAt
   ) {
      public Vec3 toWorld(Vec3 var1) {
         Vec3 var2 = new Vec3(-var1.x * this.modelScale, (1.501 - var1.y) * this.modelScale, var1.z * this.modelScale);
         return this.entityPosition.add(var2.yRot((float)Math.toRadians(180.0F - this.bodyYaw)));
      }

      public Vec3 sample(Random var1) {
         double var2 = var1.nextDouble() * this.totalWeight;

         for (ParticleEmitter.EmitterBounds var5 : this.cuboids) {
            var2 -= var5.weight;
            if (var2 <= 0.0) {
               return this.toWorld(var5.sample(var1));
            }
         }

         return this.toWorld(this.cuboids.getLast().sample(var1));
      }
   }
}
