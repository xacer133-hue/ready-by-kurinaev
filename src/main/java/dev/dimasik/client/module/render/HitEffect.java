package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.misc.Optimization;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.GpuBufferSlices;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class HitEffect extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(HitEffect.DIMASIK, HitEffect.IMAGES_HITEFFECT_BUBBLE);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(HitEffect.DIMASIK2, HitEffect.IMAGES_PARTICLES_BLOOM);
   private static final Identifier identifier3 = Identifier.fromNamespaceAndPath(HitEffect.DIMASIK3, HitEffect.IMAGES_HITEFFECT_MARKER);
   private static final long TEXT_410 = 1600L;
   private static final int TEXT_5 = 32;
   private static final int TEXT_6 = 32;
   private static final int TEXT_7 = 32;
   private static final int TEXT_8 = 32;
   private static final HitEffect.HitEffectUv[] hitEffectUvs = buildUvTable();
   private static int count2;
   private static final float TEXT_9 = 1.1F;
   private static final double TEXT_10 = 0.2F;
   private static final double TEXT_11 = 0.12F;
   private static boolean enabled3;
   private final CheckboxSetting vizual;
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting propadanie;
   private final SliderSetting speed;
   private final SliderSetting dlitelnostMs;
   private final SliderSetting size;
   private final SliderSetting sizeMarkera;
   private final SliderSetting timePoyavleniya;
   private final SliderSetting timePokaza;
   private final SliderSetting timeIscheznoveniya;
   private final CheckboxSetting masshtabAnimation;
   private final CheckboxSetting glow;
   private final CheckboxSetting bolsheEffektov;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final ColorSetting color2;
   private final CheckboxSetting sound;
   private final SliderSetting volume;
   private final List<HitEffect.HitEffectShard> hitEffectShardList;
   private final List<HitEffect.HitEffectParticle> hitEffectParticleList;
   private final List<HitEffect.HitEffectAnimation> animationList;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String HITEFFECT = "HitEffect";
   private static final String PUZYR_SFERA_MARKER = "Пузырь / сфера / маркер при ударе";
   private static final String VIZUAL = "Визуал";
   private static final String MODE = "Режим";
   private static final String PUZYR = "Пузырь";
   private static final String SFERA = "Сфера";
   private static final String MARKER = "Маркер";
   private static final String PROPADANIE = "Пропадание";
   private static final String ALFA = "Альфа";
   private static final String RAZLOM = "Разлом";
   private static final String SZHATIE = "Сжатие";
   private static final String SPIRAL = "Спираль";
   private static final String SPEED = "Скорость";
   private static final float TEXT_12 = 0.25F;
   private static final float TEXT_13 = 3.0F;
   private static final float TEXT_14 = 0.05F;
   private static final String DLITELNOST_MS = "Длительность (мс)";
   private static final float TEXT_15 = 450.0F;
   private static final float TEXT_16 = 100.0F;
   private static final float TEXT_17 = 2000.0F;
   private static final float TEXT_18 = 10.0F;
   private static final String SIZE = "Размер";
   private static final float TEXT_19 = 1.25F;
   private static final float TEXT_20 = 0.3F;
   private static final float TEXT_21 = 3.0F;
   private static final float TEXT_22 = 0.05F;
   private static final String SIZE_MARKERA = "Размер маркера";
   private static final float TEXT_23 = 0.5F;
   private static final float TEXT_24 = 0.1F;
   private static final float TEXT_25 = 0.05F;
   private static final String TIME_POYAVLENIYA = "Время появления";
   private static final float TEXT_26 = 100.0F;
   private static final float TEXT_27 = 50.0F;
   private static final float TEXT_28 = 500.0F;
   private static final float TEXT_29 = 10.0F;
   private static final String TIME_POKAZA = "Время показа";
   private static final float TEXT_30 = 300.0F;
   private static final float TEXT_31 = 100.0F;
   private static final float TEXT_32 = 1000.0F;
   private static final float TEXT_33 = 50.0F;
   private static final String TIME_ISCHEZNOVENIYA = "Время исчезновения";
   private static final float TEXT_34 = 200.0F;
   private static final float TEXT_35 = 50.0F;
   private static final float TEXT_36 = 500.0F;
   private static final float TEXT_37 = 10.0F;
   private static final String MASSHTAB_ANIMATION = "Масштаб-анимация";
   private static final String GLOW = "Свечение";
   private static final String BOLSHE_EFFEKTOV = "Больше эффектов";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_38 = -10962689;
   private static final String COLOR_2 = "Цвет 2";
   private static final int TEXT_39 = -12829441;
   private static final String SOUND = "Звук";
   private static final String VOLUME = "Громкость";
   private static final float TEXT_40 = 0.4F;
   private static final float TEXT_41 = 0.1F;
   private static final float TEXT_42 = 0.05F;
   private static final String DIMASIK_HIT_EFFECT = "dimasik/hit_effect";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_HIT_MARKER = "dimasik/hit_marker";
   private static final String DEAD_CHAMS3 = "dead_chams";
   private static final String DEAD_CHAMS4 = "dead_chams";
   private static final String SAMPLER02 = "Sampler0";
   private static final String DIMASIK_HIT_SPHERE = "dimasik/hit_sphere";
   private static final String HIT_SPHERE = "hit_sphere";
   private static final String HIT_SPHERE2 = "hit_sphere";
   private static final String HITSPHERE = "HitSphere";
   private static final String SFERA2 = "Сфера";
   private static final double TEXT_43 = 1.55;
   private static final double TEXT_44 = 2.25;
   private static final String MARKER2 = "Маркер";
   private static final double TEXT_45 = 360.0;
   private static final float TEXT_46 = 1.1F;
   private static final double TEXT_47 = 0.2F;
   private static final double TEXT_48 = 0.12F;
   private static final String MINECRAFT = "minecraft";
   private static final String ENTITY_PLAYER_ATTACK = "entity.player.attack";
   private static final float TEXT_49 = 0.8F;
   private static final float TEXT_50 = 1100.0F;
   private static final float TEXT_51 = 750.0F;
   private static final float TEXT_52 = 450.0F;
   private static final float TEXT_53 = 0.05F;
   private static final float TEXT_54 = 80.0F;
   private static final double amount = 1.0E-4;
   private static final double amount2 = 1.0E-4;
   private static final String SFERA3 = "Сфера";
   private static final String MARKER3 = "Маркер";
   private static final double TEXT_55 = 2.0;
   private static final double TEXT_56 = 6.0;
   private static final float TEXT_57 = 0.01F;
   private static final float TEXT_58 = 1600.0F;
   private static final float TEXT_59 = 0.22F;
   private static final float TEXT_60 = 0.225F;
   private static final float TEXT_61 = 0.4F;
   private static final float TEXT_62 = 3.0F;
   private static final float TEXT_63 = 0.02F;
   private static final float TEXT_64 = 1.55F;
   private static final float TEXT_65 = 1.5F;
   private static final float TEXT_66 = -210.0F;
   private static final float TEXT_67 = 0.5F;
   private static final float TEXT_68 = 0.5F;
   private static final String ALFA2 = "Альфа";
   private static final long TEXT_69 = 100000L;
   private static final float TEXT_70 = 1000.0F;
   private static final float TEXT_71 = 0.15F;
   private static final float TEXT_72 = 0.15F;
   private static final float TEXT_73 = 0.15F;
   private static final float TEXT_74 = 0.85F;
   private static final float TEXT_75 = 0.01F;
   private static final float TEXT_76 = 0.15F;
   private static final float TEXT_77 = 0.15F;
   private static final float TEXT_78 = 0.85F;
   private static final double TEXT_79 = 0.4;
   private static final double TEXT_80 = 1.2;
   private static final double TEXT_81 = 0.5;
   private static final String RAZLOM2 = "Разлом";
   private static final float TEXT_82 = 0.15F;
   private static final float TEXT_83 = 0.65F;
   private static final float TEXT_84 = 0.65F;
   private static final float TEXT_85 = 0.35F;
   private static final String SZHATIE2 = "Сжатие";
   private static final String SPIRAL2 = "Спираль";
   private static final double TEXT_86 = 0.85;
   private static final double TEXT_87 = 720.0;
   private static final double TEXT_88 = 2.0;
   private static final double TEXT_89 = 0.32;
   private static final double TEXT_90 = 1.8;
   private static final float TEXT_91 = 0.5F;
   private static final float TEXT_92 = 0.5F;
   private static final double TEXT_93 = 0.18;
   private static final double TEXT_94 = 0.6;
   private static final double TEXT_95 = 0.5;
   private static final float TEXT_96 = 0.35F;
   private static final float TEXT_97 = 0.8F;
   private static final long TEXT_98 = 3600L;
   private static final float TEXT_99 = 3600.0F;
   private static final float TEXT_100 = 360.0F;
   private static final double TEXT_101 = 1.35;
   private static final double TEXT_102 = 0.22;
   private static final double TEXT_103 = 60.0;
   private static final double TEXT_104 = 37.0;
   private static final String RAZLOM3 = "Разлом";
   private static final String SZHATIE3 = "Сжатие";
   private static final String SPIRAL3 = "Спираль";
   private static final float TEXT_105 = 3.0F;
   private static final double TEXT_106 = 1.15;
   private static final String PUZYR2 = "Пузырь";
   private static final String SFERA4 = "Сфера";
   private static final float TEXT_107 = 300.0F;
   private static final float TEXT_108 = 0.05F;
   private static final float TEXT_109 = 0.5F;
   private static final float TEXT_110 = 0.5F;
   private static final float TEXT_111 = 0.5F;
   private static final String HITSPHERE2 = "HitSphere";
   private static final String SAMPLER03 = "Sampler0";
   private static final float TEXT_112 = 1.70158F;
   private static final double TEXT_113 = 3.0;
   private static final double TEXT_114 = 2.0;
   private static final long TEXT_115 = 48879L;
   private static final float TEXT_116 = 0.5F;
   private static final float TEXT_117 = 0.65F;
   private static final float TEXT_118 = 0.5F;
   private static final float TEXT_119 = 0.65F;
   private static final float TEXT_120 = 4.0F;
   private static final float TEXT_121 = 4.0F;
   private static final float TEXT_122 = 0.5F;
   private static final String HITEFFECT2 = "hitEffect";
   private static final String HITSPHERES = "hitSpheres";
   private static final float TEXT_123 = 1600.0F;
   private static final String PUZYR3 = "Пузырь";
   private static final String SFERA5 = "Сфера";
   private static final String SFERA6 = "Сфера";
   private static final String MARKER4 = "Маркер";
   private static final String MARKER5 = "Маркер";
   private static final String MARKER6 = "Маркер";
   private static final String MARKER7 = "Маркер";
   private static final String MARKER8 = "Маркер";
   private static final String MARKER9 = "Маркер";
   private static final String SFERA7 = "Сфера";
   private static final String SFERA8 = "Сфера";
   private static final String SFERA9 = "Сфера";
   private static final String SFERA10 = "Сфера";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_HITEFFECT_BUBBLE = "images/hiteffect/bubble.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String IMAGES_PARTICLES_BLOOM = "images/particles/bloom.png";
   private static final String DIMASIK3 = "dimasik";
   private static final String IMAGES_HITEFFECT_MARKER = "images/hiteffect/marker.png";

   public HitEffect() {
      super(HITEFFECT, PUZYR_SFERA_MARKER, Category.RENDER);
      this.vizual = new CheckboxSetting(VIZUAL, true);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(PUZYR), new ModuleOption(SFERA), new ModuleOption(MARKER))
         .visibleWhen(this.vizual::getValue);
      this.propadanie = new MultiChoiceSetting(
            PROPADANIE,
            new ModuleOption(ALFA),
            new ModuleOption(RAZLOM),
            new ModuleOption(SZHATIE),
            new ModuleOption(SPIRAL)
         )
         .visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(SFERA10));
      this.speed = new SliderSetting(SPEED, 1.0F, TEXT_12, TEXT_13).setValue4(TEXT_14).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(SFERA9));
      this.dlitelnostMs = new SliderSetting(DLITELNOST_MS, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(SFERA8));
      this.size = new SliderSetting(SIZE, TEXT_19, TEXT_20, TEXT_21).setValue4(TEXT_22).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(SFERA7));
      this.sizeMarkera = new SliderSetting(SIZE_MARKERA, TEXT_23, TEXT_24, 2.0F).setValue4(TEXT_25).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER9));
      this.timePoyavleniya = new SliderSetting(TIME_POYAVLENIYA, TEXT_26, TEXT_27, TEXT_28).setValue4(TEXT_29).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER8));
      this.timePokaza = new SliderSetting(TIME_POKAZA, TEXT_30, TEXT_31, TEXT_32).setValue4(TEXT_33).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER7));
      this.timeIscheznoveniya = new SliderSetting(TIME_ISCHEZNOVENIYA, TEXT_34, TEXT_35, TEXT_36).setValue4(TEXT_37).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER6));
      this.masshtabAnimation = new CheckboxSetting(MASSHTAB_ANIMATION, true).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER5));
      this.glow = new CheckboxSetting(GLOW, true).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(MARKER4));
      this.bolsheEffektov = new CheckboxSetting(BOLSHE_EFFEKTOV, true).visibleWhen(() -> this.vizual.getValue() && this.mode.matchesOption(SFERA6));
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(this.vizual::getValue);
      this.color = new ColorSetting(COLOR, false, TEXT_38).visibleWhen(() -> this.vizual.getValue() && !this.autoColorUnder.getValue());
      this.color2 = new ColorSetting(COLOR_2, false, TEXT_39)
         .visibleWhen(() -> this.vizual.getValue() && !this.autoColorUnder.getValue() && (this.mode.matchesOption(PUZYR3) || this.mode.matchesOption(SFERA5)));
      this.sound = new CheckboxSetting(SOUND, true);
      this.volume = new SliderSetting(VOLUME, TEXT_40, TEXT_41, 1.0F).setValue4(TEXT_42).visibleWhen(this.sound::getValue);
      this.hitEffectShardList = new ArrayList<>();
      this.hitEffectParticleList = new ArrayList<>();
      this.animationList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HIT_EFFECT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HIT_MARKER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS4))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER02)
         .build2();
      this.pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HIT_SPHERE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HIT_SPHERE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HIT_SPHERE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(HITSPHERE, UniformType.UNIFORM_BUFFER)
         .build2();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onWorldRender2;
      this.addSettings(
         this.vizual,
         this.mode,
         this.propadanie,
         this.speed,
         this.dlitelnostMs,
         this.size,
         this.sizeMarkera,
         this.timePoyavleniya,
         this.timePokaza,
         this.timeIscheznoveniya,
         this.masshtabAnimation,
         this.glow,
         this.bolsheEffektov,
         this.autoColorUnder,
         this.color,
         this.color2,
         this.sound,
         this.volume
      );
   }

   private static float easeOutBack(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      float var2 = TEXT_112;
      float var3 = var2 + 1.0F;
      return 1.0F + var3 * (float)Math.pow(var1 - 1.0F, TEXT_113) + var2 * (float)Math.pow(var1 - 1.0F, TEXT_114);
   }

   private Vec3 computeHitDirection(LivingEntity var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(new Vec3(var1.getX(), var1.getY(), var1.getZ()));
      var3 = new Vec3(var3.x, 0.0, var3.z);
      if (var3.lengthSqr() < amount) {
         Vec3 var4 = var1.getLookAngle();
         var3 = new Vec3(var4.x, 0.0, var4.z);
      }

      if (var3.lengthSqr() < amount2) {
         var3 = new Vec3(0.0, 0.0, 1.0);
      }

      return var3.normalize();
   }

   private static float cube(float var0) {
      return var0 * var0 * var0;
   }

   private void renderShards(WorldRenderEvent var1) {
      if (!this.hitEffectShardList.isEmpty()) {
         Camera var2 = mc.gameRenderer.mainCamera();
         Vec3 var3 = var2.position();
         PoseStack var4 = var1.getPoseStack();
         long var5 = System.currentTimeMillis();
         BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         byte var8 = 0;

         for (HitEffect.HitEffectShard var10 : this.hitEffectShardList) {
            float var11 = (float)(var5 - var10.spawnTime) / TEXT_58;
            if (!(var11 >= 1.0F)) {
               float var12 = Math.max(0.0F, Math.min(1.0F, var11 / TEXT_59));
               float var13 = Math.max(0.0F, Math.min(1.0F, (var11 - TEXT_60) / TEXT_61));
               float var14 = var12 * var12 * (TEXT_62 - 2.0F * var12);
               float var15 = 1.0F - var13 * var13;
               float var16 = TEXT_63 + TEXT_64 * var14 * var15;
               float var17 = 1.0F - var13 * var13 * var13;
               float var18 = (float)(var5 - var10.spawnTime) / TEXT_65 + var10.spinSeed;
               Vec3 var19 = var10.pos.subtract(var3);
               int var20 = ColorHelper.withAlpha(this.getEffectColor(0), var17);
               var4.pushPose();
               var4.translate(var19.x, var19.y, var19.z);
               var4.mulPose(Axis.YP.rotationDegrees(var10.sideYaw));
               var4.mulPose(Axis.XP.rotationDegrees(TEXT_66));
               var4.mulPose(Axis.ZP.rotationDegrees(var18));
               float var21 = -var16 * TEXT_67;
               float var22 = -var16 * TEXT_68;
               Matrix4f var23 = var4.last().pose();
               Vector4f var24 = ColorHelper.toVector4f(var20);
               var7.addVertex(var23, var21, var22, 0.0F).setUv(0.0F, 0.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21, var22 + var16, 0.0F).setUv(0.0F, 1.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21 + var16, var22 + var16, 0.0F).setUv(1.0F, 1.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21 + var16, var22, 0.0F).setUv(1.0F, 0.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var8 += 4;
               var4.popPose();
            }
         }

         this.renderSprite(var7, identifier, var8);
         this.hitEffectShardList.removeIf(var2x -> (float)(var5 - var2x.spawnTime) / TEXT_123 >= 1.0F);
      }
   }

   public static boolean isHitSound(SoundEvent var0) {
      return !enabled3 && var0 != null ? isAttackSound(var0.location()) : false;
   }

   private static Vec3 getInterpolatedPos(Entity var0, float var1) {
      return new Vec3(Mth.lerp(var1, var0.xo, var0.getX()), Mth.lerp(var1, var0.yo, var0.getY()), Mth.lerp(var1, var0.zo, var0.getZ()));
   }

   private int renderQuad(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8) {
      double var9 = var6 * TEXT_106;
      Vec3 var11 = var4.scale(var9);
      Vec3 var12 = var5.scale(var9);
      Vec3 var13 = var3.subtract(var11).subtract(var12);
      Vec3 var14 = var3.add(var11).subtract(var12);
      Vec3 var15 = var3.add(var11).add(var12);
      Vec3 var16 = var3.subtract(var11).add(var12);
      Vector4f var17 = ColorHelper.toVector4f(var8);
      this.addVertex(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 0.0F, 1.0F, var17);
      this.addVertex(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, 1.0F, var17);
      this.addVertex(var1, var2, (float)var15.x, (float)var15.y, (float)var15.z, 1.0F, 0.0F, var17);
      this.addVertex(var1, var2, (float)var16.x, (float)var16.y, (float)var16.z, 0.0F, 0.0F, var17);
      return 4;
   }

   @Override
   public void onDisable() {
      this.hitEffectShardList.clear();
      this.hitEffectParticleList.clear();
      this.animationList.clear();
   }

   private int drawQuad(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8) {
      Vec3 var9 = var4.scale(var6);
      Vec3 var10 = var5.scale(var6);
      Vec3 var11 = var3.subtract(var9).subtract(var10);
      Vec3 var12 = var3.add(var9).subtract(var10);
      Vec3 var13 = var3.add(var9).add(var10);
      Vec3 var14 = var3.subtract(var9).add(var10);
      Vector4f var15 = ColorHelper.toVector4f(var8);
      this.addVertex(var1, var2, (float)var11.x, (float)var11.y, (float)var11.z, 0.0F, 1.0F, var15);
      this.addVertex(var1, var2, (float)var12.x, (float)var12.y, (float)var12.z, 1.0F, 1.0F, var15);
      this.addVertex(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 1.0F, 0.0F, var15);
      this.addVertex(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 0.0F, 0.0F, var15);
      return 4;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (!this.hitEffectParticleList.isEmpty()) {
         Camera var2 = mc.gameRenderer.mainCamera();
         Vec3 var3 = var2.position();
         Quaternionf var4 = var2.rotation();
         Vector3f var5 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var4);
         Vector3f var6 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var4);
         Vec3 var7 = new Vec3(var5.x, var5.y, var5.z);
         Vec3 var8 = new Vec3(var6.x, var6.y, var6.z);
         Matrix4f var9 = var1.getPoseStack().last().pose();
         long var10 = System.currentTimeMillis();
         String var12 = this.propadanie.getModuleOption() == null ? ALFA2 : this.propadanie.getModuleOption().getText();
         float var13 = getEffectScale(var12);
         float var14 = (float)(var10 % TEXT_69) / TEXT_70;
         BufferBuilder var15 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         ArrayList var16 = new ArrayList(this.hitEffectParticleList.size());
         ArrayList var17 = new ArrayList(this.hitEffectParticleList.size());
         int var18 = 0;
         Iterator var19 = this.hitEffectParticleList.iterator();

         while (var19.hasNext()) {
            HitEffect.HitEffectParticle var20 = (HitEffect.HitEffectParticle)var19.next();
            float var21 = Math.min(1.0F, (float)(var10 - var20.time) / var20.value);
            if (var21 >= 1.0F) {
               var19.remove();
            } else {
               float var22 = var21 < TEXT_71 ? var21 / TEXT_72 : 1.0F - (var21 - TEXT_73) / TEXT_74;
               var22 = Mth.clamp(var22, 0.0F, 1.0F);
               var22 *= var22;
               if (!(var22 <= TEXT_75)) {
                  float var23 = var21 > TEXT_76 ? (var21 - TEXT_77) / TEXT_78 : 0.0F;
                  double var24 = (TEXT_79 + var21 * TEXT_80) * this.size.getValue().floatValue();
                  double var26 = var24 * TEXT_81;
                  float var28 = var22;
                  double var29 = var26;
                  boolean var31 = false;
                  float var32 = 0.0F;
                  Vec3 var33 = var7;
                  Vec3 var34 = var8;
                  if (var12.equals(RAZLOM2)) {
                     float var35 = Math.min(1.0F, var21 / TEXT_82);
                     if (var21 < TEXT_83) {
                        var28 = var35;
                     } else {
                        var32 = (var21 - TEXT_84) / TEXT_85;
                        var28 = (1.0F - var32) * (1.0F - var32);
                        var31 = true;
                     }
                  } else if (var23 > 0.0F) {
                     if (var12.equals(SZHATIE2)) {
                        var29 = var26 * (1.0 - var23);
                     } else if (var12.equals(SPIRAL2)) {
                        var29 = var26 * (1.0 - var23 * TEXT_86);
                        double var70 = var23 * var23 * Math.toRadians(TEXT_87);
                        double var37 = Math.cos(var70);
                        double var39 = Math.sin(var70);
                        var33 = var7.scale(var37).add(var8.scale(var39));
                        var34 = var7.scale(-var39).add(var8.scale(var37));
                     }
                  }

                  Vec3 var71 = var20.position.subtract(var3);
                  int var36 = this.getEffectColor(var20.count * 40);
                  int var72 = 0;
                  if (var31) {
                     double var38 = TEXT_88 * var29;
                     double var40 = var29 * TEXT_89;
                     double var42 = var32 * var32 * TEXT_90;
                     Vec3 var44 = new Vec3(0.0, -var42, 0.0);

                     for (HitEffect.HitEffectUv var48 : hitEffectUvs) {
                        double var49 = var48.cv - TEXT_91;
                        double var51 = var48.cu - TEXT_92;
                        double var53 = var48.spin * TEXT_93 * var32;
                        Vec3 var55 = var71.add(var7.scale(var49 * var38 + var53)).add(var8.scale(var51 * var38)).add(var44);
                        double var56 = var40 * (TEXT_94 + TEXT_95 * Math.abs(var48.spin));
                        float var58 = var28 * (1.0F - var32 * TEXT_96);
                        var72 += this.renderQuad(var15, var9, var55, var33, var34, var56, ColorHelper.withAlpha(var36, var58));
                     }
                  } else {
                     var72 += this.renderQuad(var15, var9, var71, var33, var34, var29, ColorHelper.withAlpha(var36, var28));
                  }

                  int var73 = var72 / 4 * 6;
                  Vector4f var74 = ColorHelper.toVector4f(var36);
                  MemoryStack var75 = MemoryStack.stackPush();

                  try {
                     ByteBuffer var41 = Std140Builder.onStack(var75, 32)
                        .putVec4(var21, var28, var13, var14 + var20.count)
                        .putVec4(var74.x, var74.y, var74.z, var32)
                        .get();
                     var16.add(new HitEffect.HitEffectDrawCall(var18, var73, GpuBufferSlices.uploadUniformBuffer(var41)));
                  } catch (Throwable var60) {
                     if (var75 != null) {
                        try {
                           var75.close();
                        } catch (Throwable var59) {
                           var60.addSuppressed(var59);
                        }
                     }

                     throw var60;
                  }

                  if (var75 != null) {
                     var75.close();
                  }

                  var18 += var73;
                  if (this.bolsheEffektov.getValue() && !var31) {
                     var17.add(new HitEffect.HitEffectQuad(var71, var29, ColorHelper.withAlpha(var36, var28 * TEXT_97), var20.count));
                  }
               }
            }
         }

         this.flushDrawCalls(var15, var16);
         if (!var17.isEmpty()) {
            BufferBuilder var61 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var62 = 0;
            float var65 = (float)(var10 % TEXT_98) / TEXT_99 * TEXT_100;

            for (HitEffect.HitEffectQuad var67 : (Iterable<HitEffect.HitEffectQuad>) (Iterable) var17) {
               double var25 = var67.halfSize * TEXT_101;
               double var27 = var67.halfSize * TEXT_102;

               for (int var68 = 0; var68 < 6; var68++) {
                  double var30 = Math.toRadians(var65 + var68 * TEXT_103 + var67.seed * TEXT_104);
                  Vec3 var69 = var67.center.add(var7.scale(Math.cos(var30) * var25)).add(var8.scale(Math.sin(var30) * var25));
                  var62 += this.drawQuad(var61, var9, var69, var7, var8, var27, var67.color);
               }
            }

            this.renderSprite(var61, identifier2, var62);
         }
      }
   }

   private void onWorldRender2(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (!this.vizual.getValue()) {
            this.hitEffectShardList.clear();
            this.hitEffectParticleList.clear();
            this.animationList.clear();
         } else if (!this.hitEffectShardList.isEmpty() || !this.hitEffectParticleList.isEmpty() || !this.animationList.isEmpty()) {
            Vec3 var2 = mc.gameRenderer.mainCamera().position();
            double var3 = Optimization.clampDistance(Double.POSITIVE_INFINITY);
            if (Double.isFinite(var3)) {
               this.hitEffectShardList.removeIf(var3x -> var3x.pos.distanceToSqr(var2) > var3);
               this.hitEffectParticleList.removeIf(var3x -> var3x.position.distanceToSqr(var2) > var3);
               this.animationList.removeIf(var3x -> var3x.position2.distanceToSqr(var2) > var3);
            }

            int var5 = Optimization.scaleRenderDistance(32);
            int var6 = Optimization.scaleRenderDistance(32);
            int var7 = Optimization.scaleRenderDistance(32);

            while (this.hitEffectShardList.size() > var5) {
               this.hitEffectShardList.removeFirst();
            }

            while (this.hitEffectParticleList.size() > var6) {
               this.hitEffectParticleList.removeFirst();
            }

            while (this.animationList.size() > var7) {
               this.animationList.removeFirst();
            }

            if (this.mode.matchesOption(SFERA3)) {
               this.hitEffectShardList.clear();
               this.animationList.clear();
               this.onWorldRender(var1);
            } else if (this.mode.matchesOption(MARKER3)) {
               this.hitEffectShardList.clear();
               this.hitEffectParticleList.clear();
               this.render(var1);
            } else {
               this.hitEffectParticleList.clear();
               this.animationList.clear();
               this.renderShards(var1);
            }
         }
      }
   }

   private void renderSprite(BufferBuilder var1, Identifier var2, int var3) {
      this.uploadMesh(var1, var2, var3, this.pipeline, true);
   }

   private int renderEffect(
      BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, int var14
   ) {
      return this.drawBillboard(var1, var2, var3, var5, var7, var9, var10, var11, var12, var13, var14, var14, var14, var14);
   }

   private boolean canTrigger() {
      return mc.player == null
         ? false
         : mc.player.fallDistance > 0.0
            && !mc.player.onGround()
            && !mc.player.onClimbable()
            && !mc.player.isInWater()
            && !mc.player.hasEffect(MobEffects.BLINDNESS)
            && !mc.player.isPassenger();
   }

   private static float getEffectScale(String var0) {
      return switch (var0) {
         case RAZLOM3 -> 1.0F;
         case SZHATIE3 -> 2.0F;
         case SPIRAL3 -> TEXT_105;
         default -> 0.0F;
      };
   }

   private static float easeOutCubic(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private Vec3 getHitPoint(Entity var1, Entity var2) {
      Vec3 var3 = new Vec3(var2.getX(), var2.getY() + var2.getBbHeight() / TEXT_55, var2.getZ());
      if (var1 == null) {
         return var3;
      }

      Vec3 var4 = var1.getEyePosition(1.0F);
      Vec3 var5 = var1.getViewVector(1.0F);
      Vec3 var6 = var2.getBoundingBox().getCenter();
      double var7 = Math.max(var4.distanceTo(var6) + 1.0, TEXT_56);
      Vec3 var9 = var4.add(var5.scale(var7));
      return var2.getBoundingBox().clip(var4, var9).orElse(var4.add(var5.scale(var4.distanceTo(var6))));
   }

   public static boolean shouldCancelSound(SoundInstance var0) {
      return !enabled3 && var0 != null ? isAttackSound(var0.getIdentifier()) : false;
   }

   private void flushDrawCalls(BufferBuilder var1, List<HitEffect.HitEffectDrawCall> var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         MeshData var4 = var3;

         label72: {
            try {
               if (var2.isEmpty()) {
                  break label72;
               }

               DrawState var5 = var3.drawState();
               AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var7 = var6.getBuffer(var5.indexCount());
               GpuBufferSlice var8 = GpuBufferSlices.uploadBuffer(var3.vertexBuffer(), var5.format().getVertexSize());
               RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var11 = var10.createRenderPass(
                  () -> HITSPHERES, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var11);
                  var11.setPipeline(this.pipeline3);
                  var11.setVertexBuffer(0, var8);
                  var11.setIndexBuffer(var7, var6.type());

                  for (HitEffect.HitEffectDrawCall var13 : var2) {
                     var11.setUniform(HITSPHERE2, var13.uniforms);
                     var11.drawIndexed(var13.indexCount, 1, var13.firstIndex, 0, 0);
                  }
               } catch (Throwable var16) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                     }
                  }

                  throw var16;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (Throwable var17) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var14) {
                     var17.addSuppressed(var14);
                  }
               }

               throw var17;
            }

            if (var4 != null) {
               var4.close();
            }

            return;
         }

         if (var4 != null) {
            var4.close();
         }
      }
   }

   private void uploadMesh(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, boolean var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var3 == 0) {
            var6.close();
         } else {
            try {
               DrawState var7 = var6.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               GpuBufferSlice var12 = GpuBufferSlices.uploadBuffer(var6.vertexBuffer(), var7.format().getVertexSize());
               RenderTarget var13 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var15 = var5 && var2 != null ? mc.getTextureManager().getTexture(var2) : null;
               RenderPass var16 = var14.createRenderPass(
                  () -> HITEFFECT2, var13.getColorTextureView(), Optional.empty(), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var4);
                  if (var15 != null) {
                     var16.bindTexture(SAMPLER03, var15.getTextureView(), var15.getSampler());
                  }

                  var16.setVertexBuffer(0, var12);
                  var16.setIndexBuffer(var10, var11);
                  var16.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var24) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var16 != null) {
                  var16.close();
               }
            } finally {
               var6.close();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.hitEffectShardList.clear();
      this.hitEffectParticleList.clear();
      this.animationList.clear();
   }

   private float getDuration() {
      float var1 = mc.player == null ? 1.0F : mc.player.getAttackStrengthScale(0.0F);
      float var2 = var1 > TEXT_49 ? TEXT_50 : TEXT_51;
      return Math.max(var2 * (this.dlitelnostMs.getValue() / TEXT_52) / Math.max(this.speed.getValue(), TEXT_53), TEXT_54);
   }

   private int getEffectColor(int var1) {
      if (this.autoColorUnder.getValue()) {
         return ColorHelper.getRainbowColor(var1 / 16);
      } else {
         return !this.mode.matchesOption(PUZYR2) && !this.mode.matchesOption(SFERA4)
            ? this.color.getValue()
            : ColorHelper.lerpColor(
               this.color.getValue(), this.color2.getValue(), (Mth.sin((float)System.currentTimeMillis() / TEXT_107 + var1 * TEXT_108) + 1.0F) * TEXT_109
            );
      }
   }

   private static boolean isAttackSound(Identifier var0) {
      if (var0 != null && MINECRAFT.equals(var0.getNamespace()) && var0.getPath().startsWith(ENTITY_PLAYER_ATTACK)) {
         try {
            HitEffect var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHitEffect();
            return var1 != null && var1.isEnabled() && var1.sound.getValue();
         } catch (Throwable var2) {
            return false;
         }
      } else {
         return false;
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private void render(WorldRenderEvent var1) {
      if (!this.animationList.isEmpty()) {
         long var2 = System.currentTimeMillis();
         Camera var4 = mc.gameRenderer.mainCamera();
         Vec3 var5 = var4.position();
         PoseStack var6 = var1.getPoseStack();
         BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var8 = 0;
         Iterator var9 = this.animationList.iterator();

         while (var9.hasNext()) {
            HitEffect.HitEffectAnimation var10 = (HitEffect.HitEffectAnimation)var9.next();
            if (var10.isExpired(var2)) {
               var9.remove();
            } else {
               float var11 = var10.getProgress(var2);
               if (!(var11 <= TEXT_57)) {
                  float var12 = this.sizeMarkera.getValue();
                  if (this.masshtabAnimation.getValue()) {
                     var12 *= var10.getAlpha(var2);
                  }

                  double var13 = var10.position2.x - var5.x;
                  double var15 = var10.position2.y - var5.y;
                  double var17 = var10.position2.z - var5.z;
                  int var19 = ColorHelper.withAlpha(this.getEffectColor(0), var11);
                  var8 += this.renderEffect(var7, var6, var13, var15, var17, var12, var12, var4.yRot(), var4.xRot(), 0.0F, var19);
               }
            }
         }

         this.uploadMesh(var7, identifier3, var8, this.glow.getValue() ? this.pipeline : this.pipeline2, true);
      }
   }

   private void playSound() {
      if (this.sound.getValue() && mc.player != null && mc.getSoundManager() != null) {
         boolean var1 = this.canTrigger();
         float var2 = var1 ? TEXT_46 + (float)(Math.random() * TEXT_47) : 1.0F + (float)(Math.random() * TEXT_48);
         SoundEvent var3 = var1 ? SoundEvents.PLAYER_ATTACK_CRIT : SoundEvents.PLAYER_ATTACK_STRONG;
         enabled3 = true;

         try {
            mc.getSoundManager()
               .play(
                  new SimpleSoundInstance(
                     var3,
                     SoundSource.PLAYERS,
                     this.volume.getValue(),
                     var2,
                     mc.player.getRandom(),
                     mc.player.getX(),
                     mc.player.getY(),
                     mc.player.getZ()
                  )
               );
         } finally {
            enabled3 = false;
         }
      }
   }

   private void onInteract(InteractEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
            if (var1.getEntity() instanceof LivingEntity var3 && var3.isAlive()) {
               this.playSound();
               if (this.vizual.getValue()) {
                  if (this.mode.matchesOption(SFERA2)) {
                     float var9 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
                     Vec3 var10 = getInterpolatedPos(var3, var9).add(0.0, var3.getBbHeight() / TEXT_43 / (var3.isBaby() ? TEXT_44 : 1.0), 0.0);
                     if (Optimization.isPositionVisible(var10.x, var10.y, var10.z)) {
                        this.hitEffectParticleList.add(new HitEffect.HitEffectParticle(var10, this.getDuration()));

                        while (this.hitEffectParticleList.size() > Optimization.scaleRenderDistance(32)) {
                           this.hitEffectParticleList.removeFirst();
                        }
                     }
                  } else if (this.mode.matchesOption(MARKER2)) {
                     Vec3 var8 = this.getHitPoint(var1.getPlayer(), var3);
                     if (Optimization.isPositionVisible(var8.x, var8.y, var8.z)) {
                        this.animationList
                           .add(
                              new HitEffect.HitEffectAnimation(
                                 var8,
                                 System.currentTimeMillis(),
                                 this.timePoyavleniya.getValue().longValue(),
                                 this.timePokaza.getValue().longValue(),
                                 this.timeIscheznoveniya.getValue().longValue()
                              )
                           );

                        while (this.animationList.size() > Optimization.scaleRenderDistance(32)) {
                           this.animationList.removeFirst();
                        }
                     }
                  } else {
                     Vec3 var4 = new Vec3(var1.getPlayer().getX(), var1.getPlayer().getY(), var1.getPlayer().getZ());
                     Vec3 var5 = this.computeHitDirection(var3, var4);
                     Vec3 var6 = this.getHitPoint(var1.getPlayer(), var3);
                     if (Optimization.isPositionVisible(var6.x, var6.y, var6.z)) {
                        float var7 = (float)Math.toDegrees(Math.atan2(var5.x, var5.z));
                        this.hitEffectShardList.add(new HitEffect.HitEffectShard(var6, System.currentTimeMillis(), (float)(Math.random() * TEXT_45), var7));

                        while (this.hitEffectShardList.size() > Optimization.scaleRenderDistance(32)) {
                           this.hitEffectShardList.removeFirst();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int drawBillboard(
      BufferBuilder var1,
      PoseStack var2,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      float var18 = var9 * TEXT_110;
      float var19 = var10 * TEXT_111;
      var2.pushPose();
      var2.translate(var3, var5, var7);
      var2.mulPose(Axis.YP.rotationDegrees(-var11));
      var2.mulPose(Axis.XP.rotationDegrees(var12));
      var2.mulPose(Axis.ZP.rotationDegrees(var13));
      Matrix4f var20 = var2.last().pose();
      this.addVertex(var1, var20, -var18, -var19, 0.0F, 0.0F, 1.0F, ColorHelper.toVector4f(var14));
      this.addVertex(var1, var20, -var18, var19, 0.0F, 0.0F, 0.0F, ColorHelper.toVector4f(var15));
      this.addVertex(var1, var20, var18, var19, 0.0F, 1.0F, 0.0F, ColorHelper.toVector4f(var16));
      this.addVertex(var1, var20, var18, -var19, 0.0F, 1.0F, 1.0F, ColorHelper.toVector4f(var17));
      var2.popPose();
      return 4;
   }

   private static HitEffect.HitEffectUv[] buildUvTable() {
      byte var0 = 4;
      float[][][] var1 = new float[var0 + 1][var0 + 1][2];
      Random var2 = new Random(TEXT_115);

      for (int var3 = 0; var3 <= var0; var3++) {
         for (int var4 = 0; var4 <= var0; var4++) {
            float var5 = (float)var3 / var0;
            float var6 = (float)var4 / var0;
            if (var3 > 0 && var3 < var0 && var4 > 0 && var4 < var0) {
               var5 += (var2.nextFloat() - TEXT_116) * (TEXT_117 / var0);
               var6 += (var2.nextFloat() - TEXT_118) * (TEXT_119 / var0);
            }

            var1[var3][var4][0] = var6;
            var1[var3][var4][1] = var5;
         }
      }

      HitEffect.HitEffectUv[] var18 = new HitEffect.HitEffectUv[var0 * var0];
      int var19 = 0;

      for (int var20 = 0; var20 < var0; var20++) {
         for (int var21 = 0; var21 < var0; var21++) {
            float var7 = var1[var20][var21][0];
            float var8 = var1[var20][var21][1];
            float var9 = var1[var20 + 1][var21][0];
            float var10 = var1[var20 + 1][var21][1];
            float var11 = var1[var20 + 1][var21 + 1][0];
            float var12 = var1[var20 + 1][var21 + 1][1];
            float var13 = var1[var20][var21 + 1][0];
            float var14 = var1[var20][var21 + 1][1];
            float var15 = (var7 + var9 + var11 + var13) / TEXT_120;
            float var16 = (var8 + var10 + var12 + var14) / TEXT_121;
            float var17 = (var2.nextFloat() - TEXT_122) * 2.0F;
            var18[var19++] = new HitEffect.HitEffectUv(var15, var16, var17);
         }
      }

      return var18;
   }

   private static final class HitEffectParticle {
      public final Vec3 position;
      public final float value;
      public final int count;
      public final long time = System.currentTimeMillis();

      public HitEffectParticle(Vec3 var1, float var2) {
         this.position = var1;
         this.value = var2;
         this.count = HitEffect.count2++;
      }
   }

   private record HitEffectShard(Vec3 pos, long spawnTime, float spinSeed, float sideYaw) {
   }

   private record HitEffectUv(float cu, float cv, float spin) {
      public float getCv() {
         return this.cv;
      }

      public float getCu() {
         return this.cu;
      }
   }

   private record HitEffectQuad(Vec3 center, double halfSize, int color, int seed) {
   }

   private record HitEffectDrawCall(int firstIndex, int indexCount, GpuBufferSlice uniforms) {
   }

   private static final class HitEffectAnimation {
      public final Vec3 position2;
      public final long time2;
      public final long time3;
      public final long time4;
      public final long time5;
      public static final float TEXT_1 = 0.5F;
      public static final float TEXT_2 = 0.5F;
      public static final float TEXT_3 = 0.3F;

      public boolean isExpired(long var1) {
         return var1 - this.time2 >= this.time3 + this.time4 + this.time5;
      }

      public float getProgress(long var1) {
         long var3 = var1 - this.time2;
         if (var3 < this.time3) {
            return HitEffect.easeOutCubic((float)var3 / (float)Math.max(this.time3, 1L));
         }

         if (var3 < this.time3 + this.time4) {
            return 1.0F;
         }

         long var5 = var3 - this.time3 - this.time4;
         float var7 = Math.min(1.0F, (float)var5 / (float)Math.max(this.time5, 1L));
         return 1.0F - HitEffect.cube(var7);
      }

      public float getAlpha(long var1) {
         long var3 = var1 - this.time2;
         if (var3 < this.time3) {
            return TEXT_1 + TEXT_2 * HitEffect.easeOutBack((float)var3 / (float)Math.max(this.time3, 1L));
         }

         if (var3 < this.time3 + this.time4) {
            return 1.0F;
         }

         long var5 = var3 - this.time3 - this.time4;
         float var7 = Math.min(1.0F, (float)var5 / (float)Math.max(this.time5, 1L));
         return 1.0F - TEXT_3 * HitEffect.cube(var7);
      }

      public HitEffectAnimation(Vec3 var1, long var2, long var4, long var6, long var8) {
         this.position2 = var1;
         this.time2 = var2;
         this.time3 = var4;
         this.time4 = var6;
         this.time5 = var8;
      }
   }
}
