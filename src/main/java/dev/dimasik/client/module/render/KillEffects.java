package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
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
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class KillEffects extends Module {
   private static KillEffects killEffects;
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK, KillEffects.TEXTURES_WORLD_GLOW);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK2, KillEffects.TEXTURES_WORLD_DASHBLOOM);
   private static final Identifier identifier3 = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK3, KillEffects.TEXTURES_WORLD_STAR);
   private static final Identifier identifier4 = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK4, KillEffects.TEXTURES_WORLD_LIGHTNING);
   private static final Identifier identifier5 = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK5, KillEffects.ICONS_WORLD_RENDER);
   private static final Identifier identifier6 = Identifier.fromNamespaceAndPath(KillEffects.DIMASIK6, KillEffects.IMAGES_KILLEFFECTS_VIGNETTE);
   private static final SoundEvent event = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(KillEffects.DIMASIK7, KillEffects.STRIKESF_2));
   private static final SoundEvent event2 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(KillEffects.DIMASIK8, KillEffects.STRIKESF_5));
   private static final long TEXT_22 = 2500L;
   private final MultiChoiceSetting mode;
   private final CheckboxSetting withoutMobov;
   private final CheckboxSetting effectTotema;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final SliderSetting size;
   private final SliderSetting dlitelnost;
   private final SliderSetting plotnost;
   private final List<KillEffects.KillEffectTarget> killEffectTargetList;
   private final List<KillEffects.KillEffectSpark> killEffectSparkList;
   private final List<KillEffects.KillEffectBurst> killEffectBurstList;
   private final List<KillEffects.KillEffectExplosion> killEffectExplosionList;
   private final List<KillEffects.KillEffectParticle> killEffectParticleList;
   private final Set<Integer> integerSet;
   private final Set<Integer> integerSet2;
   private float value11;
   private float value12;
   private float value13;
   private float value14;
   private boolean enabled3;
   private boolean enabled4;
   private LivingEntity entity2;
   private int count4;
   private long time12;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<Render2DEvent> eventListener4;
   private final EventListener<WorldRenderEvent> eventListener5;
   private static final String KILLEFFECTS = "KillEffects";
   private static final String EFFECTS_PRI_UBIYSTVE = "Эффекты при убийстве и тотеме";
   private static final String MODE = "Режим";
   private static final String FRAG = "Фраг";
   private static final String DUSHI = "Души";
   private static final String VOLNA = "Волна";
   private static final String LIGHTNING = "Молния";
   private static final String WITHOUT_MOBOV = "Без мобов";
   private static final String EFFECT_TOTEMA = "Эффект тотема";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_23 = -8585238;
   private static final String SIZE = "Размер";
   private static final float TEXT_24 = 0.4F;
   private static final float TEXT_25 = 0.05F;
   private static final String DLITELNOST = "Длительность";
   private static final float TEXT_26 = 1.8F;
   private static final float TEXT_27 = 0.6F;
   private static final float TEXT_28 = 4.0F;
   private static final float TEXT_29 = 0.1F;
   private static final String PLOTNOST = "Плотность";
   private static final float TEXT_30 = 0.4F;
   private static final float TEXT_31 = 0.1F;
   private static final String DIMASIK_KILL_EFFECTS = "dimasik/kill_effects";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_KILL_EFFECTS2 = "dimasik/kill_effects_overlay";
   private static final String DEAD_CHAMS3 = "dead_chams";
   private static final String DEAD_CHAMS4 = "dead_chams";
   private static final String SAMPLER02 = "Sampler0";
   private static final String FRAG2 = "Фраг";
   private static final float TEXT_32 = 6.0F;
   private static final float TEXT_33 = 0.45F;
   private static final double TEXT_34 = 100.0;
   private static final long TEXT_35 = 300L;
   private static final float TEXT_36 = 0.8F;
   private static final String FRAG3 = "Фраг";
   private static final float TEXT_37 = 0.2F;
   private static final float TEXT_38 = 0.2F;
   private static final float TEXT_39 = 0.06F;
   private static final float TEXT_40 = 0.998F;
   private static final float TEXT_41 = 2400.0F;
   private static final float TEXT_42 = 2.4F;
   private static final float TEXT_43 = 320.0F;
   private static final float TEXT_44 = 3.2F;
   private static final float TEXT_45 = 0.035F;
   private static final float TEXT_46 = 0.01F;
   private static final float TEXT_47 = 0.06F;
   private static final float TEXT_48 = 0.97F;
   private static final float TEXT_49 = 0.04F;
   private static final float TEXT_50 = 0.01F;
   private static final float TEXT_51 = 0.35F;
   private static final long TEXT_52 = 180L;
   private static final String FRAG4 = "Фраг";
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 0.55F;
   private static final float TEXT_55 = 0.99F;
   private static final float TEXT_56 = 0.12F;
   private static final long TEXT_57 = 80L;
   private static final float TEXT_58 = 180.0F;
   private static final float TEXT_59 = 1.6F;
   private static final float TEXT_60 = 520.0F;
   private static final float TEXT_61 = 2.8F;
   private static final String FRAG5 = "Фраг";
   private static final float TEXT_62 = 0.1F;
   private static final float TEXT_63 = 0.35F;
   private static final float TEXT_64 = 0.75F;
   private static final long TEXT_65 = 220L;
   private static final float TEXT_66 = 900.0F;
   private static final float TEXT_67 = 2800.0F;
   private static final float TEXT_68 = 3.5F;
   private static final float TEXT_69 = 0.95F;
   private static final float TEXT_70 = 0.1F;
   private static final double TEXT_71 = 0.5;
   private static final double amount17 = 180.0 / Math.PI;
   private static final float TEXT_72 = 90.0F;
   private static final double amount18 = 180.0 / Math.PI;
   private static final float TEXT_73 = 7.0F;
   private static final float TEXT_74 = 20.0F;
   private static final float TEXT_75 = 1.5F;
   private static final float TEXT_76 = 0.35F;
   private static final float TEXT_77 = 0.5F;
   private static final float TEXT_78 = 4.0F;
   private static final double TEXT_79 = 0.45;
   private static final float TEXT_80 = 0.4F;
   private static final float TEXT_81 = 1.4F;
   private static final float TEXT_82 = 360.0F;
   private static final float TEXT_83 = 0.3F;
   private static final float TEXT_84 = 40.0F;
   private static final float TEXT_85 = 0.8F;
   private static final float TEXT_86 = 0.5F;
   private static final String DUSHI2 = "Души";
   private static final String VOLNA2 = "Волна";
   private static final String LIGHTNING2 = "Молния";
   private static final float TEXT_87 = 28.0F;
   private static final double TEXT_88 = 0.5;
   private static final double TEXT_89 = 1.4;
   private static final double TEXT_90 = 0.5;
   private static final double TEXT_91 = 1.4;
   private static final double TEXT_92 = 0.5;
   private static final double TEXT_93 = 0.02;
   private static final double TEXT_94 = 0.04;
   private static final double TEXT_95 = 0.06;
   private static final double TEXT_96 = 0.5;
   private static final double TEXT_97 = 0.02;
   private static final float TEXT_98 = 0.35F;
   private static final float TEXT_99 = 0.45F;
   private static final float TEXT_100 = 0.85F;
   private static final float TEXT_101 = 0.4F;
   private static final float value15 = (float) (Math.PI * 2);
   private static final double TEXT_102 = 0.05;
   private static final float TEXT_103 = 2.4F;
   private static final float TEXT_104 = 700.0F;
   private static final double TEXT_105 = 0.05;
   private static final float TEXT_106 = 1.6F;
   private static final float TEXT_107 = 550.0F;
   private static final long TEXT_108 = 80L;
   private static final float TEXT_109 = 40.0F;
   private static final double amount19 = (float) (Math.PI * 2);
   private static final double TEXT_110 = 0.08;
   private static final double TEXT_111 = 0.14;
   private static final double TEXT_112 = 0.2;
   private static final double TEXT_113 = 0.2;
   private static final double TEXT_114 = 0.5;
   private static final double TEXT_115 = 0.2;
   private static final double TEXT_116 = 0.02;
   private static final double TEXT_117 = 0.05;
   private static final float TEXT_118 = 0.28F;
   private static final float TEXT_119 = 0.35F;
   private static final float TEXT_120 = 0.75F;
   private static final float TEXT_121 = 3.0F;
   private static final double TEXT_122 = 0.5;
   private static final double TEXT_123 = 0.5;
   private static final double TEXT_124 = 0.4;
   private static final double TEXT_125 = 0.4;
   private static final double TEXT_126 = 4.5;
   private static final double TEXT_127 = 2.5;
   private static final float TEXT_128 = 450.0F;
   private static final float TEXT_129 = 36.0F;
   private static final double amount20 = (float) (Math.PI * 2);
   private static final double TEXT_130 = 0.05;
   private static final double TEXT_131 = 0.12;
   private static final double TEXT_132 = 0.5;
   private static final double TEXT_133 = 0.5;
   private static final double TEXT_134 = 0.5;
   private static final double TEXT_135 = 0.4;
   private static final double TEXT_136 = 0.5;
   private static final double TEXT_137 = 0.03;
   private static final double TEXT_138 = 0.08;
   private static final float TEXT_139 = 0.22F;
   private static final float TEXT_140 = 0.3F;
   private static final float TEXT_141 = 0.65F;
   private static final float TEXT_142 = 360.0F;
   private static final String FRAG6 = "Фраг";
   private static final float TEXT_143 = 0.005F;
   private static final float TEXT_144 = 0.005F;
   private static final float TEXT_145 = 0.005F;
   private static final float TEXT_146 = 0.005F;
   private static final float TEXT_147 = 0.75F;
   private static final float TEXT_148 = 255.0F;
   private static final float TEXT_149 = 255.0F;
   private static final float TEXT_150 = 1.25F;
   private static final float TEXT_151 = 255.0F;
   private static final float TEXT_152 = 1.25F;
   private static final float TEXT_153 = 190.0F;
   private static final String KILLEFFECTSOVERLAY = "killEffectsOverlay";
   private static final float TEXT_154 = 3.0F;
   private static final float TEXT_155 = 0.02F;
   private static final int TEXT_156 = 16777215;
   private static final int TEXT_157 = 16777215;
   private static final float TEXT_158 = 0.35F;
   private static final float TEXT_159 = 18.0F;
   private static final float TEXT_160 = 0.03F;
   private static final float TEXT_161 = 0.05F;
   private static final float TEXT_162 = 0.5F;
   private static final float TEXT_163 = 0.5F;
   private static final float TEXT_164 = 0.62F;
   private static final float TEXT_165 = 1.2F;
   private static final float TEXT_166 = 1.2F;
   private static final float TEXT_167 = 360.0F;
   private static final float TEXT_168 = 360.0F;
   private static final String KILLEFFECTSFRAGGLOW = "killEffectsFragGlow";
   private static final String KILLEFFECTSFRAGSTAR = "killEffectsFragStar";
   private static final float TEXT_169 = 1.4F;
   private static final float TEXT_170 = 0.85F;
   private static final float TEXT_171 = 0.001F;
   private static final String KILLEFFECTSPARTICLES = "killEffectsParticles";
   private static final float TEXT_172 = 0.15F;
   private static final float TEXT_173 = 0.15F;
   private static final float TEXT_174 = 0.85F;
   private static final String KILLEFFECTSRINGS = "killEffectsRings";
   private static final float TEXT_175 = 0.2F;
   private static final float TEXT_176 = 0.2F;
   private static final float TEXT_177 = 0.2F;
   private static final float TEXT_178 = 0.8F;
   private static final float TEXT_179 = 0.12F;
   private static final float TEXT_180 = 0.45F;
   private static final float TEXT_181 = 0.45F;
   private static final String KILLEFFECTSBOLTS = "killEffectsBolts";
   private static final double amount21 = 1.0E-6;
   private static final long TEXT_182 = 40L;
   private static final double TEXT_183 = 0.55;
   private static final double TEXT_184 = 0.5;
   private static final double TEXT_185 = 2.0;
   private static final double TEXT_186 = 0.5;
   private static final double TEXT_187 = 2.0;
   private static final double amount22 = 1.0E-8;
   private static final float TEXT_188 = 90.0F;
   private static final float TEXT_189 = 0.5F;
   private static final float TEXT_190 = 0.5F;
   private static final String SAMPLER03 = "Sampler0";
   private static final float TEXT_191 = 0.5F;
   private static final float TEXT_192 = -2.0F;
   private static final double TEXT_193 = 2.0;
   private static final String FRAG7 = "Фраг";
   private static final String FRAG8 = "Фраг";
   private static final String FRAG9 = "Фраг";
   private static final String FRAG10 = "Фраг";
   private static final String FRAG11 = "Фраг";
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_WORLD_GLOW = "textures/world/glow.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String TEXTURES_WORLD_DASHBLOOM = "textures/world/dashbloom.png";
   private static final String DIMASIK3 = "dimasik";
   private static final String TEXTURES_WORLD_STAR = "textures/world/star.png";
   private static final String DIMASIK4 = "dimasik";
   private static final String TEXTURES_WORLD_LIGHTNING = "textures/world/lightning.png";
   private static final String DIMASIK5 = "dimasik";
   private static final String ICONS_WORLD_RENDER = "icons/world_render/circle2.png";
   private static final String DIMASIK6 = "dimasik";
   private static final String IMAGES_KILLEFFECTS_VIGNETTE = "images/killeffects/vignette.png";
   private static final String DIMASIK7 = "dimasik";
   private static final String STRIKESF_2 = "strikesf_2";
   private static final String DIMASIK8 = "dimasik";
   private static final String STRIKESF_5 = "strikesf_5";

   private int renderEffect(BufferBuilder var1, PoseStack var2, Vec3 var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      Vector4f var10 = ColorHelper.toVector4f(var9);
      float var11 = var4 * TEXT_189;
      float var12 = var5 * TEXT_190;
      var2.pushPose();
      var2.translate(var3.x, var3.y, var3.z);
      var2.mulPose(Axis.YP.rotationDegrees(-var7));
      var2.mulPose(Axis.XP.rotationDegrees(var8));
      if (var6 != 0.0F) {
         var2.mulPose(Axis.ZP.rotationDegrees(var6));
      }

      Matrix4f var13 = var2.last().pose();
      this.addVertex(var1, var13, -var11, -var12, 0.0F, 0.0F, 0.0F, var10);
      this.addVertex(var1, var13, -var11, var12, 0.0F, 0.0F, 1.0F, var10);
      this.addVertex(var1, var13, var11, var12, 0.0F, 1.0F, 1.0F, var10);
      this.addVertex(var1, var13, var11, -var12, 0.0F, 1.0F, 0.0F, var10);
      var2.popPose();
      return 4;
   }

   private void tick() {
      long var1 = System.currentTimeMillis();
      if (this.count4 == 0) {
         if (TimerSpeed.getSpeed() != 1.0F && this.value11 <= 0.0F && this.value13 <= 0.0F) {
            TimerSpeed.setValue(1.0F);
         }
      } else {
         if (var1 >= this.time12) {
            if (this.count4 == 1) {
               TimerSpeed.setValue(TEXT_51);
               this.count4 = 2;
               this.time12 = var1 + TEXT_52;
            } else {
               TimerSpeed.setValue(1.0F);
               this.count4 = 0;
            }
         }
      }
   }

   public static float getScale() {
      if (killEffects != null && killEffects.isEnabled() && killEffects.mode.matchesOption(FRAG2)) {
         float var0 = Math.min(killEffects.getClampedValue() + easeInOut(killEffects.value13) / TEXT_32, 1.0F);
         return 1.0F + var0 * TEXT_33;
      } else {
         return 1.0F;
      }
   }

   private static float easeInOut(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < TEXT_191 ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow(TEXT_192 * var0 + 2.0F, TEXT_193) / 2.0F;
   }

   private void playSound(SoundEvent var1, float var2) {
      if (mc.getSoundManager() != null) {
         mc.getSoundManager()
            .play(
               new SimpleSoundInstance(
                  var1.location(),
                  SoundSource.MASTER,
                  var2,
                  TEXT_69 + ThreadLocalRandom.current().nextFloat() * TEXT_70,
                  RandomSource.create(),
                  false,
                  0,
                  Attenuation.NONE,
                  0.0,
                  0.0,
                  0.0,
                  true
               )
            );
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         try {
            Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
            if (var2 != null && var2.isEnabled() && var2.getEntity() != null && var2.getEntity().isAlive()) {
               this.updateTarget(var2.getEntity(), false);
            }
         } catch (Throwable var6) {
         }

         Iterator var7 = this.killEffectTargetList.iterator();

         while (var7.hasNext()) {
            KillEffects.KillEffectTarget var3 = (KillEffects.KillEffectTarget)var7.next();
            if (!var3.isActive()) {
               var7.remove();
            } else {
               LivingEntity var4 = var3.entity;
               boolean var5 = mc.level.getEntity(var4.getId()) == null;
               if ((var4.getHealth() <= 0.0F || !var4.isAlive() || var5 && mc.player.distanceToSqr(var4) > TEXT_34) && !var3.enabled) {
                  this.triggerEffect(var4);
                  var3.enabled = true;
                  var3.startEffect(TEXT_35);
               }
            }
         }

         this.killEffectTargetList.removeIf(var0 -> !var0.isActive());
         this.updateValues();
         this.tick();
         this.killEffectSparkList.removeIf(KillEffects.KillEffectSpark::isFinished);
         this.integerSet2.removeIf(var0 -> mc.level.getEntity(var0) == null);
         Iterator var8 = this.killEffectBurstList.iterator();

         while (var8.hasNext()) {
            KillEffects.KillEffectBurst var9 = (KillEffects.KillEffectBurst)var8.next();
            var9.updateAmounts();
            if (var9.isExpired()) {
               var8.remove();
            }
         }

         long var10 = System.currentTimeMillis();
         this.killEffectExplosionList.removeIf(var2x -> var10 - var2x.time5 > var2x.time6 + var2x.time7);
         this.killEffectParticleList.removeIf(var2x -> var10 - var2x.time8 > var2x.time9);
         if (this.entity2 != null && this.value14 == 1.0F && this.value13 < TEXT_36) {
            this.spawnEffect(this.entity2, (1.0F - this.value13 * this.value13) / 2.0F);
         }
      } else {
         this.clear();
         TimerSpeed.setValue(1.0F);
      }
   }

   private void uploadMesh(BufferBuilder var1, Identifier var2, int var3, String var4, RenderPipeline var5, boolean var6) {
      MeshData var7 = var1.build();
      if (var7 != null) {
         if (var3 == 0) {
            var7.close();
         } else {
            GpuBuffer var8 = null;

            try {
               DrawState var9 = var7.drawState();
               int var10 = var9.indexCount();
               AutoStorageIndexBuffer var11 = RenderSystem.getSequentialBuffer(var9.primitiveTopology());
               GpuBuffer var12 = var11.getBuffer(var10);
               IndexType var13 = var11.type();
               var8 = RenderSystem.getDevice().createBuffer(() -> var4, 32, var7.vertexBuffer());
               RenderTarget var14 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var15 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var16 = mc.getTextureManager().getTexture(var2);
               RenderPass var17 = var15.createRenderPass(
                  () -> var4, var14.getColorTextureView(), Optional.empty(), var14.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var17);
                  var17.setPipeline(var5);
                  var17.bindTexture(SAMPLER03, var16.getTextureView(), var16.getSampler());
                  var17.setVertexBuffer(0, var8.slice());
                  var17.setIndexBuffer(var12, var13);
                  var17.drawIndexed(var10, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var24) {
                        var25.addSuppressed(var24);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } finally {
               if (var8 != null) {
                  var8.close();
               }

               var7.close();
            }
         }
      }
   }

   private void renderFragments(Render2DEvent var1) {
      if (this.mode.matchesOption(FRAG6) && var1.getGraphics() != null) {
         float var2 = this.getClampedValue();
         float var3 = Mth.clamp(this.value13, 0.0F, 1.0F);
         if (!(var2 < TEXT_143) || !(var3 < TEXT_144)) {
            int var4 = mc.getWindow().getGuiScaledWidth();
            int var5 = mc.getWindow().getGuiScaledHeight();
            if (var2 > TEXT_145) {
               this.drawRoundedBorder(var2, var4, var5);
            } else if (var3 > TEXT_146) {
               this.drawRoundedBorder(var3 * TEXT_147, var4, var5);
            }
         }
      }
   }

   private void render(WorldRenderEvent var1) {
      if (!this.killEffectSparkList.isEmpty()) {
         this.onWorldRender(var1);
      }

      if (!this.killEffectBurstList.isEmpty() || !this.killEffectExplosionList.isEmpty() || !this.killEffectParticleList.isEmpty()) {
         this.render11(var1);
      }
   }

   private void drawOverlay(float var1, float var2, float var3, float var4, Vector4f var5, Identifier var6) {
      int var7 = mc.getWindow().getWidth();
      int var8 = mc.getWindow().getHeight();
      float var9 = mc.getWindow().getGuiScaledWidth();
      float var10 = mc.getWindow().getGuiScaledHeight();
      float var11 = var7 / var9;
      float var12 = var8 / var10;
      float var13 = var1 * var11;
      float var14 = var2 * var12;
      float var15 = (var1 + var3) * var11;
      float var16 = (var2 + var4) * var12;
      float var17 = var13 / var7 * 2.0F - 1.0F;
      float var18 = var15 / var7 * 2.0F - 1.0F;
      float var19 = 1.0F - var14 / var8 * 2.0F;
      float var20 = 1.0F - var16 / var8 * 2.0F;
      BufferBuilder var21 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      Matrix4f var22 = new Matrix4f();
      var21.addVertex(var22, var17, var19, 0.0F).setUv(0.0F, 0.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var17, var20, 0.0F).setUv(0.0F, 1.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var18, var20, 0.0F).setUv(1.0F, 1.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var18, var19, 0.0F).setUv(1.0F, 0.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      this.uploadMesh(var21, var6, 4, KILLEFFECTSOVERLAY, this.pipeline2, true);
   }

   private int render(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      Vector4f var7 = ColorHelper.toVector4f(var6);
      if (var4.subtract(var3).lengthSqr() < amount22) {
         return 0;
      }

      double var8 = Math.toRadians(mc.gameRenderer.mainCamera().yRot() + TEXT_188);
      Vec3 var10 = new Vec3(Math.cos(var8), 0.0, Math.sin(var8)).normalize().scale(var5);
      Vec3 var11 = var3.add(var10);
      Vec3 var12 = var3.subtract(var10);
      Vec3 var13 = var4.add(var10);
      Vec3 var14 = var4.subtract(var10);
      this.addVertex(var1, var2, (float)var12.x, (float)var12.y, (float)var12.z, 0.0F, 0.0F, var7);
      this.addVertex(var1, var2, (float)var11.x, (float)var11.y, (float)var11.z, 0.0F, 1.0F, var7);
      this.addVertex(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 1.0F, 1.0F, var7);
      this.addVertex(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, 0.0F, var7);
      return 4;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      Camera var2 = mc.gameRenderer.mainCamera();
      Vec3 var3 = var2.position();
      PoseStack var4 = var1.getPoseStack();
      int var5 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      short var6 = -25786;
      float var7 = 1.0F;
      BufferBuilder var8 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      BufferBuilder var9 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var10 = 0;
      int var11 = 0;

      for (KillEffects.KillEffectSpark var13 : this.killEffectSparkList) {
         float var14 = Mth.clamp(Math.min(var13.getProgress4() * TEXT_154, 1.0F) * var13.getInverseProgress(), 0.0F, 1.0F) * var7;
         if (!(var14 < TEXT_155)) {
            int var15 = ColorHelper.withAlpha(-1, var14);
            int var16 = ColorHelper.withAlpha(TEXT_156 | var5 & TEXT_157, var14);
            int var17 = ColorHelper.lerpColor(ColorHelper.withAlpha(0, var14), var15, var13.value10);
            var17 = ColorHelper.lerpColor(var17, var16, TEXT_158);
            if (this.enabled3) {
               var17 = ColorHelper.lerpColor(var17, ColorHelper.withAlpha(var6, var14), Math.min(this.value13 * TEXT_159, 1.0F));
            }

            Vec3 var18 = var13.getEffectPosition();
            if (this.hasLineOfSight(var3, var18)) {
               Vec3 var19 = var18.subtract(var3);
               float var20 = TEXT_160 + TEXT_161 * var13.getProgress4() * (TEXT_162 + var13.value10 * TEXT_163);
               if (var13.value10 > TEXT_164) {
                  var11 += this.renderEffect(var9, var4, var19, var20 * TEXT_165, var20 * TEXT_166, var13.value10 * TEXT_167, var2.yRot(), var2.xRot(), var17);
               } else {
                  var10 += this.renderEffect(var8, var4, var19, var20, var20, var13.value10 * TEXT_168, var2.yRot(), var2.xRot(), var17);
               }
            }
         }
      }

      this.uploadMesh(var8, identifier, var10, KILLEFFECTSFRAGGLOW, this.pipeline, false);
      this.uploadMesh(var9, identifier3, var11, KILLEFFECTSFRAGSTAR, this.pipeline, false);
   }

   private List<Vec3> computeParticles(KillEffects.KillEffectParticle var1, long var2) {
      ArrayList var4 = new ArrayList();
      Random var5 = new Random(var1.time10 ^ var2 / TEXT_182);
      byte var6 = 8;

      for (int var7 = 0; var7 <= var6; var7++) {
         float var8 = (float)var7 / var6;
         double var9 = Mth.lerp(var8, var1.amount16, var1.amount14);
         double var11 = (1.0 - var8) * TEXT_183;
         double var13 = var7 == var6 ? var1.amount13 : var1.amount13 + (var5.nextDouble() - TEXT_184) * var11 * TEXT_185;
         double var15 = var7 == var6 ? var1.amount15 : var1.amount15 + (var5.nextDouble() - TEXT_186) * var11 * TEXT_187;
         var4.add(new Vec3(var13, var9, var15));
      }

      return var4;
   }

   private void render11(WorldRenderEvent var1) {
      float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      Vec3 var3 = mc.gameRenderer.mainCamera().position();
      float var4 = mc.gameRenderer.mainCamera().yRot();
      float var5 = mc.gameRenderer.mainCamera().xRot();
      PoseStack var6 = var1.getPoseStack();
      if (!this.killEffectExplosionList.isEmpty()) {
         this.renderEffects(var6, var3);
      }

      if (!this.killEffectParticleList.isEmpty()) {
         this.renderEffects(var6, var3, var4, var5);
      }

      if (!this.killEffectBurstList.isEmpty()) {
         this.renderBursts(var6, var3, var4, var5, var2, KillEffects.KillEffectStyle.SOUL, identifier2, TEXT_169);
         this.renderBursts(var6, var3, var4, var5, var2, KillEffects.KillEffectStyle.BURST, identifier3, 1.0F);
         this.renderBursts(var6, var3, var4, var5, var2, KillEffects.KillEffectStyle.SPARK, identifier, TEXT_170);
      }
   }

   private boolean hasTarget(LivingEntity var1) {
      if (var1 == null) {
         return false;
      }

      for (KillEffects.KillEffectTarget var3 : this.killEffectTargetList) {
         if (var3.isActive() && var3.entity.getId() == var1.getId()) {
            return true;
         }
      }

      return false;
   }

   private boolean hasLineOfSight(Vec3 var1, Vec3 var2) {
      if (mc.level != null && mc.player != null && !(var1.distanceToSqr(var2) < amount21)) {
         BlockHitResult var3 = mc.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, mc.player));
         return var3.getType() == Type.MISS;
      } else {
         return true;
      }
   }

   private void drawRoundedBorder(float var1, int var2, int var3) {
      if (!(var1 * TEXT_148 < 1.0F)) {
         float var4 = var2 / 2.0F * (1.0F - var1) * (1.0F - var1);
         float var5 = var3 / 2.0F * (1.0F - var1) * (1.0F - var1);
         float var6 = -var4;
         float var7 = -var5;
         float var8 = var2 + var4 * 2.0F;
         float var9 = var3 + var5 * 2.0F;
         short var10 = 255;
         int var11 = (int)(TEXT_149 * (1.0F - var1 / TEXT_150));
         int var12 = (int)(TEXT_151 * (1.0F - var1 / TEXT_152));
         int var13 = (int)(TEXT_153 * var1);
         this.drawOverlay(var6, var7, var8, var9, ColorHelper.toVector4f(var13 << 24 | var10 << 16 | var11 << 8 | var12), identifier6);
      }
   }

   private void renderEffects(PoseStack var1, Vec3 var2, float var3, float var4) {
      BufferBuilder var5 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var6 = 0;
      long var7 = System.currentTimeMillis();
      Matrix4f var9 = var1.last().pose();

      for (KillEffects.KillEffectParticle var11 : this.killEffectParticleList) {
         if (this.hasLineOfSight(var2, new Vec3(var11.amount13, var11.amount14, var11.amount15))) {
            float var12 = (float)(var7 - var11.time8) / (float)var11.time9;
            if (!(var12 > 1.0F)) {
               float var13 = Mth.clamp(var12 < TEXT_175 ? var12 / TEXT_176 : 1.0F - (var12 - TEXT_177) / TEXT_178, 0.0F, 1.0F);
               int var14 = ColorHelper.withAlpha(var11.count3, var13);
               List var15 = this.computeParticles(var11, var7);
               float var16 = TEXT_179 * this.size.getValue();

               for (int var17 = 0; var17 < var15.size() - 1; var17++) {
                  var6 += this.render(var5, var9, ((Vec3)var15.get(var17)).subtract(var2), ((Vec3)var15.get(var17 + 1)).subtract(var2), var16, var14);
               }

               var6 += this.renderEffect(
                  var5,
                  var1,
                  new Vec3(var11.amount13, var11.amount14, var11.amount15).subtract(var2),
                  TEXT_180 * this.size.getValue(),
                  TEXT_181 * this.size.getValue(),
                  0.0F,
                  var3,
                  var4,
                  var14
               );
            }
         }
      }

      this.uploadMesh(var5, identifier4, var6, KILLEFFECTSBOLTS, this.pipeline, false);
   }

   public KillEffects() {
      super(KILLEFFECTS, EFFECTS_PRI_UBIYSTVE, Category.RENDER);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(FRAG),
         new ModuleOption(DUSHI),
         new ModuleOption(VOLNA),
         new ModuleOption(LIGHTNING)
      );
      this.withoutMobov = new CheckboxSetting(WITHOUT_MOBOV, true);
      this.effectTotema = new CheckboxSetting(EFFECT_TOTEMA, true);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> !this.mode.matchesOption(FRAG11));
      this.color = new ColorSetting(COLOR, false, TEXT_23).visibleWhen(() -> !this.mode.matchesOption(FRAG10) && !this.autoColorUnder.getValue());
      this.size = new SliderSetting(SIZE, 1.0F, TEXT_24, 2.0F).setValue4(TEXT_25).visibleWhen(() -> !this.mode.matchesOption(FRAG9));
      this.dlitelnost = new SliderSetting(DLITELNOST, TEXT_26, TEXT_27, TEXT_28).setValue4(TEXT_29).visibleWhen(() -> !this.mode.matchesOption(FRAG8));
      this.plotnost = new SliderSetting(PLOTNOST, 1.0F, TEXT_30, 2.0F).setValue4(TEXT_31).visibleWhen(() -> !this.mode.matchesOption(FRAG7));
      this.killEffectTargetList = new ArrayList<>();
      this.killEffectSparkList = new ArrayList<>();
      this.killEffectBurstList = new ArrayList<>();
      this.killEffectExplosionList = new ArrayList<>();
      this.killEffectParticleList = new ArrayList<>();
      this.integerSet = new HashSet<>();
      this.integerSet2 = new HashSet<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_KILL_EFFECTS)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_KILL_EFFECTS2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS4))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER02)
         .build2();
      this.eventListener = this::handleAttack;
      this.eventListener2 = this::onPacket;
      this.eventListener3 = this::tick;
      this.eventListener4 = this::renderFragments;
      this.eventListener5 = this::render;
      killEffects = this;
      this.addSettings(this.mode, this.withoutMobov, this.effectTotema, this.autoColorUnder, this.color, this.size, this.dlitelnost, this.plotnost);
   }

   private void clear() {
      this.killEffectTargetList.clear();
      this.killEffectSparkList.clear();
      this.killEffectBurstList.clear();
      this.killEffectExplosionList.clear();
      this.killEffectParticleList.clear();
      this.integerSet.clear();
      this.integerSet2.clear();
      this.value11 = this.value12 = 0.0F;
      this.value13 = this.value14 = 0.0F;
      this.enabled3 = false;
      this.enabled4 = false;
      this.entity2 = null;
      this.count4 = 0;
   }

   private void spawnParticles2(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      int var9 = Math.max(2, Math.round(TEXT_121 * var7));

      for (int var10 = 0; var10 < var9; var10++) {
         double var11 = var1.x + (var8.nextDouble() - TEXT_122) * var3;
         double var13 = var1.z + (var8.nextDouble() - TEXT_123) * var3;
         double var15 = var1.y + var2 * (TEXT_124 + var8.nextDouble() * TEXT_125);
         this.killEffectParticleList
            .add(
               new KillEffects.KillEffectParticle(
                  var11, var15, var13, var15 + TEXT_126 + var8.nextDouble() * TEXT_127 * var5, var4, (long)(var6 * TEXT_128), var8.nextLong()
               )
            );
      }

      int var18 = Math.round(TEXT_129 * var7);

      for (int var19 = 0; var19 < var18; var19++) {
         double var12 = var8.nextDouble() * amount20;
         double var14 = TEXT_130 + var8.nextDouble() * TEXT_131;
         Vec3 var16 = var1.add(
            (var8.nextDouble() - TEXT_132) * var3, var2 * TEXT_133 + (var8.nextDouble() - TEXT_134) * TEXT_135, (var8.nextDouble() - TEXT_136) * var3
         );
         Vec3 var17 = new Vec3(Math.cos(var12) * var14, TEXT_137 + var8.nextDouble() * TEXT_138, Math.sin(var12) * var14);
         this.killEffectBurstList
            .add(
               new KillEffects.KillEffectBurst(
                  var16,
                  var17,
                  var4,
                  var5 * (TEXT_139 + var8.nextFloat() * TEXT_140),
                  var6 * TEXT_141,
                  KillEffects.KillEffectStyle.SPARK,
                  var8.nextFloat() * TEXT_142
               )
            );
      }
   }

   private void spawnEffect(LivingEntity var1) {
      if (this.isEnabled() && this.isValidTarget(var1)) {
         Vec3 var2 = var1.position();
         float var3 = Math.max(var1.getBbHeight(), TEXT_85);
         float var4 = Math.max(var1.getBbWidth(), TEXT_86);
         int var5 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
         float var6 = this.size.getValue();
         float var7 = this.dlitelnost.getValue();
         float var8 = this.plotnost.getValue();
         switch (this.mode.getModuleOption().getText()) {
            case DUSHI2:
               this.spawnParticles(var2, var3, var4, var5, var6, var7, var8);
               break;
            case VOLNA2:
               this.spawnExplosion(var2, var3, var4, var5, var6, var7, var8);
               break;
            case LIGHTNING2:
               this.spawnParticles2(var2, var3, var4, var5, var6, var7, var8);
         }
      }
   }

   private void updateValues() {
      if (!this.mode.matchesOption(FRAG3)) {
         this.value11 = Mth.lerp(TEXT_37, this.value11, 0.0F);
         this.value13 = Mth.lerp(TEXT_38, this.value13, 0.0F);
      } else {
         if (this.value12 == 1.0F) {
            this.value11 = Math.min(1.0F, this.value11 + TEXT_39);
            if (this.value11 > TEXT_40) {
               this.value11 = 1.0F;
               this.value12 = 0.0F;
               if (!this.enabled4 && this.entity2 != null) {
                  this.spawnBurst(this.entity2, 280, TEXT_41, TEXT_42);
                  this.spawnBurst(this.entity2, 520, TEXT_43, TEXT_44);
                  this.enabled4 = true;
               }
            }
         } else {
            this.value11 = Math.max(0.0F, this.value11 - TEXT_45);
            if (this.value11 < TEXT_46) {
               this.value11 = 0.0F;
            }
         }

         if (this.value14 == 1.0F) {
            this.value13 = Math.min(1.0F, this.value13 + TEXT_47);
            if (this.value13 > TEXT_48) {
               this.value13 = 1.0F;
               this.value14 = 0.0F;
            }
         } else {
            this.value13 = Math.max(0.0F, this.value13 - TEXT_49);
            if (this.value13 < TEXT_50) {
               this.value13 = 0.0F;
            }
         }
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private float getClampedValue() {
      return Mth.clamp(this.value11, 0.0F, 1.0F);
   }

   private void triggerEffect(LivingEntity var1) {
      KillEffects.KillEffectTarget var2 = null;

      for (KillEffects.KillEffectTarget var4 : this.killEffectTargetList) {
         if (var4.entity.getId() == var1.getId()) {
            var2 = var4;
            break;
         }
      }

      if (var2 != null && var2.isActive() && var2.enabled2) {
         this.onKill(var1);
      }
   }

   private void onKill2(LivingEntity var1) {
      if (this.isValidTarget(var1) && this.effectTotema.getValue()) {
         if (this.hasTarget(var1)) {
            this.entity2 = var1;
            if (this.mode.matchesOption(FRAG5)) {
               this.enabled3 = true;
               this.value14 = 1.0F;
               this.value13 = TEXT_62;
               this.playSound(event2, TEXT_63);
               TimerSpeed.setValue(TEXT_64);
               this.count4 = 2;
               this.time12 = System.currentTimeMillis() + TEXT_65;
               this.spawnBurst(var1, 320, TEXT_66, 2.0F);
               this.spawnBurst(var1, 180, TEXT_67, TEXT_68);
            } else {
               this.spawnEffect(var1);
            }
         }
      }
   }

   private void updateTarget(LivingEntity var1, boolean var2) {
      if (this.isValidTarget(var1)) {
         for (KillEffects.KillEffectTarget var4 : this.killEffectTargetList) {
            if (var4.entity.getId() == var1.getId()) {
               var4.setTarget(var1);
               if (var2) {
                  var4.trigger();
               }

               return;
            }
         }

         if (var2) {
            this.killEffectTargetList.clear();
            KillEffects.KillEffectTarget var5 = new KillEffects.KillEffectTarget(var1);
            var5.trigger();
            this.killEffectTargetList.add(var5);
         }
      }
   }

   private void handleAttack(InteractEvent var1) {
      if (this.isEnabled() && var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive()) {
            this.updateTarget(var2, true);
         }
      }
   }

   private void spawnExplosion(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.killEffectExplosionList.add(new KillEffects.KillEffectExplosion(var1.x, var1.y + TEXT_102, var1.z, var4, var5 * TEXT_103, (long)(var6 * TEXT_104)));
      this.killEffectExplosionList.add(new KillEffects.KillEffectExplosion(var1.x, var1.y + TEXT_105, var1.z, var4, var5 * TEXT_106, (long)(var6 * TEXT_107), TEXT_108));
      int var8 = Math.round(TEXT_109 * var7);
      ThreadLocalRandom var9 = ThreadLocalRandom.current();

      for (int var10 = 0; var10 < var8; var10++) {
         double var11 = var9.nextDouble() * amount19;
         double var13 = TEXT_110 + var9.nextDouble() * TEXT_111 * var5;
         Vec3 var15 = var1.add(Math.cos(var11) * var3 * TEXT_112, var2 * (TEXT_113 + var9.nextDouble() * TEXT_114), Math.sin(var11) * var3 * TEXT_115);
         Vec3 var16 = new Vec3(Math.cos(var11) * var13, TEXT_116 + var9.nextDouble() * TEXT_117, Math.sin(var11) * var13);
         this.killEffectBurstList
            .add(
               new KillEffects.KillEffectBurst(
                  var15,
                  var16,
                  var4,
                  var5 * (TEXT_118 + var9.nextFloat() * TEXT_119),
                  var6 * TEXT_120,
                  KillEffects.KillEffectStyle.BURST,
                  (float)Math.toDegrees(var11)
               )
            );
      }
   }

   private void spawnParticles(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      int var8 = Math.round(TEXT_87 * var7);
      ThreadLocalRandom var9 = ThreadLocalRandom.current();

      for (int var10 = 0; var10 < var8; var10++) {
         Vec3 var11 = var1.add((var9.nextDouble() - TEXT_88) * var3 * TEXT_89, var9.nextDouble() * var2, (var9.nextDouble() - TEXT_90) * var3 * TEXT_91);
         Vec3 var12 = new Vec3((var9.nextDouble() - TEXT_92) * TEXT_93, TEXT_94 + var9.nextDouble() * TEXT_95, (var9.nextDouble() - TEXT_96) * TEXT_97);
         this.killEffectBurstList
            .add(
               new KillEffects.KillEffectBurst(
                  var11,
                  var12,
                  var4,
                  var5 * (TEXT_98 + var9.nextFloat() * TEXT_99),
                  var6 * (TEXT_100 + var9.nextFloat() * TEXT_101),
                  KillEffects.KillEffectStyle.SOUL,
                  var9.nextFloat() * value15
               )
            );
      }
   }

   private static float easeOut(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private boolean isValidTarget(LivingEntity var1) {
      return var1 != null && var1 != mc.player ? !this.withoutMobov.getValue() || var1 instanceof Player : false;
   }

   private void onKill(LivingEntity var1) {
      if (this.isValidTarget(var1)) {
         this.entity2 = var1;
         if (this.mode.matchesOption(FRAG4)) {
            if (!this.integerSet2.add(var1.getId())) {
               return;
            }

            this.enabled3 = false;
            this.enabled4 = false;
            this.value12 = 1.0F;
            this.value11 = TEXT_53;
            this.playSound(event, TEXT_54);
            this.spawnEffect(var1, TEXT_55);
            TimerSpeed.setValue(TEXT_56);
            this.count4 = 1;
            this.time12 = System.currentTimeMillis() + TEXT_57;
            this.spawnBurst(var1, 700, TEXT_58, TEXT_59);
            this.spawnBurst(var1, 900, TEXT_60, TEXT_61);
         } else if (this.integerSet.add(var1.getId())) {
            this.spawnEffect(var1);
         }
      }
   }

   private void spawnKillEffect(LivingEntity var1, int var2, float var3) {
      this.spawnBurst(var1, var2, var3, TEXT_75);
   }

   private void renderEffects(PoseStack var1, Vec3 var2) {
      BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      byte var4 = 0;
      long var5 = System.currentTimeMillis();
      Matrix4f var7 = var1.last().pose();

      for (KillEffects.KillEffectExplosion var9 : this.killEffectExplosionList) {
         Vec3 var10 = new Vec3(var9.amount10, var9.amount11, var9.amount12);
         if (this.hasLineOfSight(var2, var10)) {
            float var11 = (float)(var5 - var9.time5 - var9.time7) / (float)var9.time6;
            if (!(var11 < 0.0F) && !(var11 > 1.0F)) {
               float var12 = easeOut(var11);
               float var13 = (1.0F - var11) * (var11 < TEXT_172 ? var11 / TEXT_173 : 1.0F);
               float var14 = var9.value3 * var12;
               int var15 = ColorHelper.withAlpha(var9.count2, var13 * TEXT_174);
               double var16 = var9.amount10 - var2.x;
               double var18 = var9.amount11 - var2.y;
               double var20 = var9.amount12 - var2.z;
               Vector4f var22 = ColorHelper.toVector4f(var15);
               this.addVertex(var3, var7, (float)(var16 - var14), (float)var18, (float)(var20 - var14), 0.0F, 0.0F, var22);
               this.addVertex(var3, var7, (float)(var16 - var14), (float)var18, (float)(var20 + var14), 0.0F, 1.0F, var22);
               this.addVertex(var3, var7, (float)(var16 + var14), (float)var18, (float)(var20 + var14), 1.0F, 1.0F, var22);
               this.addVertex(var3, var7, (float)(var16 + var14), (float)var18, (float)(var20 - var14), 1.0F, 0.0F, var22);
               var4 += 4;
            }
         }
      }

      this.uploadMesh(var3, identifier5, var4, KILLEFFECTSRINGS, this.pipeline, false);
   }

   private void spawnBurst(LivingEntity var1, int var2, float var3, float var4) {
      if (var1 != null) {
         float var5 = TEXT_76 + this.value13 * TEXT_77;
         float var6 = var5 / TEXT_78;
         float var7 = var6;
         Vec3 var8 = var1.position().add(0.0, var1.getEyeHeight() * TEXT_79, 0.0);

         for (int var9 = 0; var9 < var2; var9++) {
            float var10 = (float)var9 / var2;
            float var11 = (float)(-var7 / 2.0F + Math.random() * var7);
            float var12 = var5 * var4 * (TEXT_80 + (float)Math.random() * TEXT_81);
            float var13 = (float)(var6 * Math.random() * var4);
            this.killEffectSparkList
               .add(
                  new KillEffects.KillEffectSpark(
                     var8.add(0.0, var11, 0.0), var10 * TEXT_82, var5 * TEXT_83, var5 + var12, TEXT_84 * (float)Math.random(), var13, var3
                  )
               );
         }
      }
   }

   @Override
   public void onDisable() {
      this.clear();
      TimerSpeed.setValue(1.0F);
   }

   private void renderBursts(PoseStack var1, Vec3 var2, float var3, float var4, float var5, KillEffects.KillEffectStyle var6, Identifier var7, float var8) {
      BufferBuilder var9 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var10 = 0;

      for (KillEffects.KillEffectBurst var12 : this.killEffectBurstList) {
         if (var12.killEffectStyle == var6) {
            float var13 = var12.getProgress();
            if (!(var13 <= TEXT_171)) {
               Vec3 var14 = var12.lerpPosition(var5);
               if (this.hasLineOfSight(var2, var14)) {
                  Vec3 var15 = var14.subtract(var2);
                  var10 += this.renderEffect(
                     var9,
                     var1,
                     var15,
                     var12.value * var8,
                     var12.value * var8,
                     var12.value2,
                     var3,
                     var4,
                     ColorHelper.withAlpha(var12.count, var13)
                  );
               }
            }
         }
      }

      this.uploadMesh(var9, var7, var10, KILLEFFECTSPARTICLES, this.pipeline, false);
   }

   private void spawnEffect(Entity var1, float var2) {
      if (mc.player != null && var1 != null) {
         Vec3 var3 = mc.player.getEyePosition();
         Vec3 var4 = var1.position().add(0.0, var1.getBbHeight() * TEXT_71, 0.0);
         Vec3 var5 = var4.subtract(var3);
         double var6 = Math.sqrt(var5.x * var5.x + var5.z * var5.z);
         float var8 = (float)(Mth.atan2(var5.z, var5.x) * amount17) - TEXT_72;
         float var9 = (float)(-(Mth.atan2(var5.y, var6) * amount18));
         float var10 = Mth.wrapDegrees(var8 - mc.player.getYRot());
         float var11 = var9 - mc.player.getXRot();
         if (Math.abs(var10) > TEXT_73 || Math.abs(var11) > TEXT_74) {
            mc.player.setYRot(Mth.lerp(var2, mc.player.getYRot(), mc.player.getYRot() + var10));
            mc.player.setXRot(Mth.lerp(var2, mc.player.getXRot(), var9));
         }
      }
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2 && mc.level != null) {
         if (var2.getEntity(mc.level) instanceof LivingEntity var4) {
            if (this.isValidTarget(var4)) {
               if (this.hasTarget(var4)) {
                  if (var2.getEventId() == 35) {
                     if (!this.effectTotema.getValue()) {
                        return;
                     }

                     mc.execute(() -> this.onKill2(var4));
                  } else if (var2.getEventId() == 3) {
                     mc.execute(() -> this.triggerEffect(var4));
                  }
               }
            }
         }
      }
   }

   private enum KillEffectStyle {
      SOUL,
      BURST,
      SPARK;
   }

   private static final class KillEffectTarget {
      public LivingEntity entity;
      public long time;
      public long time2;
      public boolean enabled;
      public boolean enabled2;
      public static final long TEXT_1 = 2500L;
      public static final long TEXT_2 = 2500L;

      public void trigger() {
         this.enabled2 = true;
         this.time = System.currentTimeMillis();
      }

      public KillEffectTarget(LivingEntity var1) {
         this.time2 = TEXT_1;
         this.setTarget(var1);
      }

      public void setTarget(LivingEntity var1) {
         this.entity = var1;
         this.time = System.currentTimeMillis();
         this.time2 = TEXT_2;
         if (var1.getHealth() > 0.0F) {
            this.enabled = false;
         }
      }

      public void startEffect(long var1) {
         this.time2 = var1;
         this.time = System.currentTimeMillis();
      }

      public boolean isActive() {
         return this.entity != null && System.currentTimeMillis() - this.time < this.time2;
      }
   }

   private static final class KillEffectBurst {
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public double amount8;
      public double amount9;
      public final int count;
      public final float value;
      public final long time3 = System.currentTimeMillis();
      public final long time4;
      public final KillEffects.KillEffectStyle killEffectStyle;
      public float value2;
      public static final float TEXT_3 = 1000.0F;
      public static final float TEXT_4 = 1000.0F;
      public static final double TEXT_5 = 3.1;
      public static final double TEXT_6 = 0.0015;
      public static final double TEXT_7 = 2.7;
      public static final double TEXT_8 = 0.0015;
      public static final double TEXT_9 = 0.995;
      public static final double TEXT_10 = 0.0012;
      public static final double TEXT_11 = 0.0045;
      public static final double TEXT_12 = 0.96;
      public static final double TEXT_13 = 0.96;
      public static final double TEXT_14 = 0.96;
      public static final float TEXT_15 = 1.2F;
      public static final float TEXT_16 = 4.5F;
      public static final long TEXT_17 = 120L;
      public static final float TEXT_18 = 120.0F;
      public static final float TEXT_19 = 280.0F;
      public static final long TEXT_20 = 280L;

      public Vec3 lerpPosition(float var1) {
         return new Vec3(Mth.lerp(var1, this.amount4, this.amount), Mth.lerp(var1, this.amount5, this.amount2), Mth.lerp(var1, this.amount6, this.amount3));
      }

      public float getProgress() {
         long var1 = System.currentTimeMillis() - this.time3;
         if (var1 < TEXT_17) {
            return Mth.clamp((float)var1 / TEXT_18, 0.0F, 1.0F);
         } else {
            return var1 <= this.time4 ? 1.0F : 1.0F - Mth.clamp((float)(var1 - this.time4) / TEXT_19, 0.0F, 1.0F);
         }
      }

      public boolean isExpired() {
         return System.currentTimeMillis() - this.time3 > this.time4 + TEXT_20;
      }

      public void updateAmounts() {
         this.amount4 = this.amount;
         this.amount5 = this.amount2;
         this.amount6 = this.amount3;
         if (this.killEffectStyle == KillEffects.KillEffectStyle.SOUL) {
            float var1 = (float)(System.currentTimeMillis() - this.time3) / TEXT_4;
            this.amount7 = this.amount7 + Math.sin(var1 * TEXT_5 + this.value2) * TEXT_6;
            this.amount9 = this.amount9 + Math.cos(var1 * TEXT_7 + this.value2) * TEXT_8;
            this.amount8 = this.amount8 * TEXT_9;
            this.amount8 = this.amount8 + TEXT_10;
         } else {
            this.amount8 = this.amount8 - TEXT_11;
            this.amount7 = this.amount7 * TEXT_12;
            this.amount8 = this.amount8 * TEXT_13;
            this.amount9 = this.amount9 * TEXT_14;
         }

         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         this.value2 = this.value2 + (this.killEffectStyle == KillEffects.KillEffectStyle.SOUL ? TEXT_15 : TEXT_16);
      }

      public KillEffectBurst(Vec3 var1, Vec3 var2, int var3, float var4, float var5, KillEffects.KillEffectStyle var6, float var7) {
         this.amount = this.amount4 = var1.x;
         this.amount2 = this.amount5 = var1.y;
         this.amount3 = this.amount6 = var1.z;
         this.amount7 = var2.x;
         this.amount8 = var2.y;
         this.amount9 = var2.z;
         this.count = var3;
         this.value = var4;
         this.time4 = (long)(var5 * TEXT_3);
         this.killEffectStyle = var6;
         this.value2 = var7;
      }
   }

   private static final class KillEffectExplosion {
      public final double amount10;
      public final double amount11;
      public final double amount12;
      public final int count2;
      public final float value3;
      public final long time5 = System.currentTimeMillis();
      public final long time6;
      public final long time7;

      public KillEffectExplosion(double var1, double var3, double var5, int var7, float var8, long var9, long var11) {
         this.amount10 = var1;
         this.amount11 = var3;
         this.amount12 = var5;
         this.count2 = var7;
         this.value3 = var8;
         this.time6 = var9;
         this.time7 = var11;
      }

      public KillEffectExplosion(double var1, double var3, double var5, int var7, float var8, long var9) {
         this(var1, var3, var5, var7, var8, var9, 0L);
      }
   }

   private static final class KillEffectParticle {
      public final double amount13;
      public final double amount14;
      public final double amount15;
      public final double amount16;
      public final int count3;
      public final long time8 = System.currentTimeMillis();
      public final long time9;
      public final long time10;

      public KillEffectParticle(double var1, double var3, double var5, double var7, int var9, long var10, long var12) {
         this.amount13 = var1;
         this.amount14 = var3;
         this.amount15 = var5;
         this.amount16 = var7;
         this.count3 = var9;
         this.time9 = var10;
         this.time10 = var12;
      }
   }

   private static final class KillEffectSpark {
      public final Vec3 position;
      public final float value4;
      public final float value5;
      public final float value6;
      public final float value7;
      public final float value8;
      public final float value9;
      public final float value10 = (float)Math.random();
      public final long time11 = System.currentTimeMillis();
      public static final float TEXT_21 = 0.5F;

      public float getProgress2() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.time11) / this.value9, 0.0F, 1.0F);
      }

      public Vec3 getEffectPosition() {
         float var1 = this.getProgress2();
         float var2 = Mth.lerp(var1, this.value4, this.value5);
         float var3 = Mth.lerp(var1, this.value6, this.value7);
         float var4 = (float)Math.toRadians(var2);
         return this.position.add(Mth.sin(var4) * var3, this.value8 * var1, Mth.cos(var4) * var3);
      }

      public float getInverseProgress() {
         return 1.0F - this.getProgress2();
      }

      public KillEffectSpark(Vec3 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.position = var1;
         this.value4 = var2;
         this.value5 = var2 + var5;
         this.value6 = var3;
         this.value7 = var4;
         this.value8 = var6;
         this.value9 = var7;
      }

      public boolean isFinished() {
         return this.getProgress2() >= 1.0F;
      }

      public float getProgress4() {
         float var1 = this.getProgress2();
         return (var1 > TEXT_21 ? 1.0F - var1 : var1) * 2.0F;
      }
   }
}
