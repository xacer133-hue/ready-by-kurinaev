package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class Rain extends Module {
   private static final int TEXT_120 = 32;
   private static final int TEXT_210 = 3;
   private static final int TEXT_310 = 1408;
   private static final int TEXT_410 = 42;
   private static final int TEXT_5 = 6;
   private static final int TEXT_6 = 48;
   private static final double TEXT_7 = 48.0;
   private static final float TEXT_8 = 0.55F;
   private static final float TEXT_9 = 0.68F;
   private final SliderSetting strengthOtrazheniy;
   private final SliderSetting iskazhenieIMovement;
   private final SliderSetting myagkostOtrazheniy;
   private final SliderSetting zatemnenieMokroyPoverkhnosti;
   private final SliderSetting aktivnostDozhdevoyVody;
   private final CheckboxSetting bryzgiPriKhodbe;
   private final SliderSetting strengthBryzg;
   private final SliderSetting timeHealthVoln;
   private final CheckboxSetting onlyVoTime;
   private final RenderPipeline pipeline;
   private final TextureTarget[] textureTargets;
   private final ProjectionMatrixBuffer[] projectionMatrixBuffers;
   private final Matrix4f[] matrixs;
   private final Matrix4f matrix4;
   private final Matrix4f matrix5;
   private final float[] values;
   private TextureTarget textureTarget;
   private GpuBuffer buffer2;
   private ClientLevel level;
   private int count5;
   private int count6;
   private int count7;
   private boolean enabled22;
   private boolean enabled3;
   private boolean enabled4;
   private Vec3 position;
   private boolean enabled5;
   private static boolean enabled6;
   private static RenderTarget renderTarget2;
   private static Matrix4f matrix6;
   private static Matrix4f matrix7;
   private final List<Rain.RainDrop> rainDropList;
   private final List<Rain.RainDrop> rainDropList2;
   private final float[] values2;
   private final EventListener<PlayerTickEvent> eventListener;
   private ClientLevel level2;
   private Vec3 position2;
   private double amount4;
   private boolean enabled7;
   private int count8;
   private int count9;
   private int count10;
   private static final String RAIN = "Rain";
   private static final String STABILNYE_VLAZHNYE_OTRAZHENIYA = "Стабильные влажные отражения на поверхности";
   private static final String STRENGTH_OTRAZHENIY = "Сила отражений";
   private static final float TEXT_10 = 0.32F;
   private static final float TEXT_11 = 0.02F;
   private static final float TEXT_12 = 0.01F;
   private static final String ISKAZHENIE_I_MOVEMENT = "Искажение и движение";
   private static final float TEXT_13 = 0.4F;
   private static final float TEXT_14 = 2.5F;
   private static final float TEXT_15 = 0.05F;
   private static final String MYAGKOST_OTRAZHENIY = "Мягкость отражений";
   private static final float TEXT_16 = 0.72F;
   private static final float TEXT_17 = 0.2F;
   private static final float TEXT_18 = 0.02F;
   private static final String ZATEMNENIE_MOKROY_POVERKHNOSTI = "Затемнение мокрой поверхности";
   private static final float TEXT_19 = 0.1F;
   private static final float TEXT_20 = 0.25F;
   private static final float TEXT_21 = 0.01F;
   private static final String AKTIVNOST_DOZHDEVOY_VODY = "Активность дождевой воды";
   private static final float TEXT_22 = 1.35F;
   private static final float TEXT_23 = 3.0F;
   private static final float TEXT_24 = 0.05F;
   private static final String BRYZGI_PRI_KHODBE = "Брызги при ходьбе";
   private static final String STRENGTH_BRYZG = "Сила брызг";
   private static final float TEXT_25 = 0.2F;
   private static final float TEXT_26 = 0.05F;
   private static final String TIME_HEALTH_VOLN = "Время жизни волн (сек)";
   private static final float TEXT_27 = 1.8F;
   private static final float TEXT_28 = 0.6F;
   private static final float TEXT_29 = 4.0F;
   private static final float TEXT_30 = 0.1F;
   private static final String ONLY_VO_TIME = "Только во время дождя";
   private static final String DIMASIK_RAIN_EFFECT = "dimasik/rain_effect";
   private static final String RAIN_EFFECT = "rain_effect";
   private static final String RAIN_EFFECT2 = "rain_effect";
   private static final String RAINEFFECTDATA = "RainEffectData";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String MAINDEPTHSAMPLER = "MainDepthSampler";
   private static final String REFLECTIONSAMPLER0 = "ReflectionSampler0";
   private static final String REFLECTIONSAMPLER1 = "ReflectionSampler1";
   private static final String REFLECTIONSAMPLER2 = "ReflectionSampler2";
   private static final float TEXT_31 = 0.01F;
   private static final String CAPTURE_SETUP = "capture setup";
   private static final float TEXT_32 = -1.0F;
   private static final float TEXT_33 = -1.0F;
   private static final float TEXT_34 = 0.002F;
   private static final float TEXT_35 = 0.002F;
   private static final String REFLECTION_CAPTURE = "reflection capture";
   private static final long TEXT_36 = 240000L;
   private static final float TEXT_37 = 20.0F;
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String MAINDEPTHSAMPLER2 = "MainDepthSampler";
   private static final String RAINEFFECTDATA2 = "RainEffectData";
   private static final String REFLECTION_COMPOSITE = "reflection composite";
   private static final long TEXT_38 = 1408L;
   private static final double TEXT_39 = 16.0;
   private static final float TEXT_40 = 0.08F;
   private static final double TEXT_41 = 0.008;
   private static final double TEXT_42 = 0.54;
   private static final double TEXT_43 = 0.44;
   private static final double TEXT_44 = 0.5;
   private static final double TEXT_45 = 0.22;
   private static final double TEXT_46 = -1.0;
   private static final double TEXT_47 = 0.145;
   private static final double TEXT_48 = 0.045;
   private static final double TEXT_49 = 0.025;
   private static final double TEXT_50 = 0.045;
   private static final float TEXT_51 = 1.22F;
   private static final float TEXT_52 = 0.86F;
   private static final float TEXT_53 = 0.28F;
   private static final float TEXT_54 = 1000.0F;
   private static final float TEXT_55 = 0.88F;
   private static final float TEXT_56 = 0.24F;
   private static final double TEXT_57 = 0.003;
   private static final float TEXT_58 = 4.0F;
   private static final float TEXT_59 = 4.0F;
   private static final double amount5 = Math.PI;
   private static final double TEXT_60 = 2.0;
   private static final double TEXT_61 = 0.025;
   private static final double TEXT_62 = 0.055;
   private static final float TEXT_63 = 1.8F;
   private static final double TEXT_64 = 0.012;
   private static final double TEXT_65 = 0.018;
   private static final float TEXT_66 = 1.5F;
   private static final double TEXT_67 = 0.055;
   private static final double TEXT_68 = 0.105;
   private static final float TEXT_69 = 0.75F;
   private static final float TEXT_70 = 0.35F;
   private static final float TEXT_71 = 1.45F;
   private static final double TEXT_72 = 0.025;
   private static final double TEXT_73 = 0.11;
   private static final double TEXT_74 = 0.025;
   private static final float TEXT_75 = 0.08F;
   private static final float TEXT_76 = 0.01F;
   private static final float TEXT_77 = 1.8F;
   private static final float TEXT_78 = 1.25F;
   private static final double amount6 = Math.PI;
   private static final double TEXT_79 = 2.0;
   private static final double TEXT_80 = 2.0;
   private static final double TEXT_81 = 11.0;
   private static final double TEXT_82 = 14.0;
   private static final double TEXT_83 = 0.025;
   private static final double TEXT_84 = 0.08;
   private static final double amount7 = Math.PI;
   private static final double TEXT_85 = 2.0;
   private static final double TEXT_86 = 0.006;
   private static final double TEXT_87 = 0.022;
   private static final float TEXT_88 = 2.4F;
   private static final double TEXT_89 = 0.055;
   private static final double TEXT_90 = 0.075;
   private static final double TEXT_91 = 0.25;
   private static final double TEXT_92 = 0.015;
   private static final double TEXT_93 = 0.015;
   private static final double TEXT_94 = 0.015;
   private static final double TEXT_95 = 0.015;
   private static final double TEXT_96 = 0.28;
   private static final double TEXT_97 = 0.72;
   private static final double TEXT_98 = 9216.0;
   private static final int TEXT_99 = 73244475;
   private static final int TEXT_100 = 73244475;
   private static final int TEXT_101 = 16777215;
   private static final float value5 = 1.6777215E7F;
   private static final double TEXT_102 = 2304.0;
   private static final long TEXT_103 = 2304L;
   private static final float TEXT_104 = 16.0F;
   private static final int count11 = Integer.MIN_VALUE;
   private static final int count12 = Integer.MIN_VALUE;
   private static final float TEXT_105 = 16.0F;
   private static final float TEXT_106 = 16.0F;
   private static final double TEXT_107 = 0.999;
   private static final double TEXT_108 = 0.001;
   private static final double TEXT_109 = 16.0;
   private static final double TEXT_110 = 16.0;
   private static final double TEXT_111 = 0.45;
   private static final float TEXT_112 = 0.55F;
   private static final float TEXT_113 = 0.55F;
   private static final String RAIN_SCENE_BACKUP = "Rain scene backup";
   private static final float value6 = 1.0E-6F;
   private static final float TEXT_114 = -1.0F;
   private static final float TEXT_115 = -1.0F;
   private static final float TEXT_116 = -1.0F;
   private static final float value7 = 1.0E-6F;
   private static final float TEXT_117 = 0.68F;
   private static final float TEXT_118 = 0.68F;
   private static final String RESOURCE_RELEASE = "resource release";
   private static final double TEXT_119 = 16.0;
   private static final String RAIN_EFFECT_UNIFORMS = "Rain effect uniforms";
   private static final String RAIN_EFFECT_COMPOSITE = "Rain effect composite";

   private static double computeWeight(Entry<Integer, Integer> var0, double var1) {
      double var3 = Math.abs(((Integer)var0.getKey()).intValue() / TEXT_110 - var1);
      return ((Integer)var0.getValue()).intValue() * (1.0 + TEXT_111 / (1.0 + var3));
   }

   public static Matrix4f getMatrix7() {
      return matrix7;
   }

   private static Throwable combineThrowables(Throwable var0, Throwable var1) {
      if (var0 == null) {
         return var1;
      }

      if (isFatalError(var1) && !isFatalError(var0)) {
         var1.addSuppressed(var0);
         return var1;
      }

      if (var0 != var1) {
         var0.addSuppressed(var1);
      }

      return var0;
   }

   private static void copyDepth(RenderTarget var0, RenderTarget var1) {
      if (var0.getDepthTexture() != null && var1.getDepthTexture() != null) {
         var1.copyDepthFrom(var0);
      }
   }

   private static Entry<Integer, Integer> findEntry(List<Entry<Integer, Integer>> var0, int var1) {
      for (Entry var3 : var0) {
         if ((Integer)var3.getKey() == var1) {
            return var3;
         }
      }

      return null;
   }

   private static void clearTarget(TextureTarget var0) {
      RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(var0.getColorTexture(), new Vector4f(0.0F), var0.getDepthTexture(), 0.0);
   }

   public static Matrix4f getMatrix6() {
      return matrix6;
   }

   private void spawnDrops(Vec3 var1, float var2) {
      float var3 = this.aktivnostDozhdevoyVody.getValue();
      if (!(var2 <= TEXT_75) && !(var3 <= TEXT_76)) {
         this.count10++;
         int var4 = var3 >= TEXT_77 ? 1 : 2;
         if (this.count10 % var4 == 0) {
            int var5 = Math.clamp(1 + Mth.floor(var3 * var2 * TEXT_78), 1, 5);

            for (int var6 = 0; var6 < var5; var6++) {
               int var7 = ++this.count9;
               float var8 = hashToFloat(var7 * 89 + 7);
               float var9 = hashToFloat(var7 * 131 + 19);
               double var10 = var8 * amount6 * TEXT_79;
               double var12 = TEXT_80 + Math.sqrt(var9) * TEXT_81;
               double var14 = var1.x + Math.cos(var10) * var12;
               double var16 = var1.z + Math.sin(var10) * var12;
               int var18 = mc.level.getHeight(Types.WORLD_SURFACE, Mth.floor(var14), Mth.floor(var16));
               Rain.RainLayer var19 = this.resolveLayer(var14, var16, var18);
               if (var19 != null && !(Math.abs(var19.y() - var1.y) > TEXT_82)) {
                  double var20 = var19.y() + TEXT_83;
                  if (mc.level.canSeeSky(BlockPos.containing(var14, var20 + TEXT_84, var16))) {
                     float var22 = hashToFloat(var7 * 173 + 31);
                     float var23 = hashToFloat(var7 * 211 + 43);
                     double var24 = var22 * amount7 * TEXT_85;
                     double var26 = (TEXT_86 + var23 * TEXT_87) * Math.min(var3, TEXT_88);
                     double var28 = Math.cos(var24) * var26;
                     double var30 = Math.sin(var24) * var26;
                     double var32 = TEXT_89 + hashToFloat(var7 * 251 + 59) * TEXT_90 * Math.min(var3, 2.0F);
                     Particle var34 = mc.particleEngine.createParticle(ParticleTypes.SPLASH, var14, var20, var16, var28, 0.0, var30);
                     if (var34 != null) {
                        var34.setParticleSpeed(var28, var32, var30);
                     }
                  }
               }
            }
         }
      } else {
         this.count10 = 0;
      }
   }

   public boolean shouldRender() {
      return this.isEnabled()
         && !enabled6
         && mc.level != null
         && mc.player != null
         && mc.gameRenderer != null
         && (!this.onlyVoTime.getValue() || this.getRainLevel() > TEXT_31 || this.hasSplashes());
   }

   public void render(Camera var1, Matrix4f var2, Matrix4f var3) {
      if (this.shouldRender() && this.enabled4 && var1 != null && var2 != null && var3 != null) {
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null
            && var4.getColorTexture() != null
            && var4.getDepthTexture() != null
            && var4.getColorTextureView() != null
            && var4.getDepthTextureView() != null) {
            Throwable var5 = null;

            try {
               this.resizeTargets(var4.width, var4.height);
               if (!this.enabled4) {
                  return;
               }

               copyTargets(var4, this.textureTarget);
               Matrix4f var6 = this.matrix4.set(var3).invert();
               Vec3 var7 = var1.position();
               Matrix4f var8 = this.matrix5.set(var2).translate((float)(-var7.x), (float)(-var7.y), (float)(-var7.z)).invert();
               MemoryStack var9 = MemoryStack.stackPush();

               try {
                  Std140Builder var10 = Std140Builder.onStack(var9, 1408).putMat4f(var6).putMat4f(var8);

                  for (Matrix4f var14 : this.matrixs) {
                     var10.putMat4f(var14);
                  }

                  float var22 = ((float)(mc.level.getGameTime() % TEXT_36) + mc.getDeltaTracker().getGameTimeDeltaPartialTick(false)) / TEXT_37;
                  var10.putVec4(this.values[0], this.values[1], this.values[2], this.count7)
                     .putVec4(this.strengthOtrazheniy.getValue(), this.myagkostOtrazheniy.getValue(), this.zatemnenieMokroyPoverkhnosti.getValue(), this.getRainLevel())
                     .putVec4(this.iskazhenieIMovement.getValue(), var22, this.aktivnostDozhdevoyVody.getValue(), 0.0F);
                  this.updateRain(var10, var7);
                  ByteBuffer var23 = var10.get();
                  CommandEncoder var24 = RenderSystem.getDevice().createCommandEncoder();
                  this.buffer2 = this.getUniformBuffer();
                  var24.writeToBuffer(this.buffer2.slice(), var23);
                  RenderPass var25 = var24.createRenderPass(() -> RAIN_EFFECT_COMPOSITE, var4.getColorTextureView(), Optional.empty());

                  try {
                     var25.setPipeline(this.pipeline);
                     var25.bindTexture(SCENESAMPLER2, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var25.bindTexture(MAINDEPTHSAMPLER2, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));

                     for (int var15 = 0; var15 < 3; var15++) {
                        var25.bindTexture(
                           var15 + "", this.textureTargets[var15].getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                        );
                     }

                     var25.setUniform(RAINEFFECTDATA2, this.buffer2);
                     var25.draw(3, 1, 0, 0);
                  } catch (Throwable var19) {
                     if (var25 != null) {
                        try {
                           var25.close();
                        } catch (Throwable var18) {
                           var19.addSuppressed(var18);
                        }
                     }

                     throw var19;
                  }

                  if (var25 != null) {
                     var25.close();
                  }
               } catch (Throwable var20) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (var9 != null) {
                  var9.close();
               }
            } catch (Throwable var21) {
               var5 = combineThrowables(var5, var21);
            }

            logError(REFLECTION_COMPOSITE, var5);
         }
      }
   }

   public static RenderTarget getRenderTarget2() {
      return renderTarget2;
   }

   private static Throwable addSuppressed(Throwable var0, Runnable var1) {
      try {
         var1.run();
         return var0;
      } catch (Throwable var3) {
         return combineThrowables(var0, var3);
      }
   }

   private void reset() {
      this.level = null;
      this.count5 = 0;
      this.count6 = 0;
      this.count7 = 0;
      this.enabled22 = false;
      this.enabled3 = false;
      this.enabled4 = false;

      for (int var1 = 0; var1 < 3; var1++) {
         this.values[var1] = Float.NaN;
         this.matrixs[var1].identity();
      }
   }

   private void cleanup() {
      enabled6 = false;
      renderTarget2 = null;
      matrix6 = null;
      matrix7 = null;
      this.enabled5 = false;
      TextureTarget var1 = this.textureTarget;
      this.textureTarget = null;
      GpuBuffer var2 = this.buffer2;
      this.buffer2 = null;
      TextureTarget[] var3 = (TextureTarget[])this.textureTargets.clone();
      ProjectionMatrixBuffer[] var4 = (ProjectionMatrixBuffer[])this.projectionMatrixBuffers.clone();

      for (int var5 = 0; var5 < 3; var5++) {
         this.textureTargets[var5] = null;
      }

      for (int var15 = 0; var15 < 3; var15++) {
         this.projectionMatrixBuffers[var15] = null;
      }

      this.level = null;
      this.position = null;
      this.count7 = 0;
      this.enabled22 = false;
      this.enabled3 = false;
      this.enabled4 = false;
      Throwable var16 = null;
      if (var2 != null && !var2.isClosed()) {
         try {
            var2.close();
         } catch (Throwable var14) {
            var16 = combineThrowables(var16, var14);
         }
      }

      if (var1 != null) {
         try {
            var1.destroyBuffers();
         } catch (Throwable var13) {
            var16 = combineThrowables(var16, var13);
         }
      }

      for (TextureTarget var9 : var3) {
         if (var9 != null) {
            try {
               var9.destroyBuffers();
            } catch (Throwable var12) {
               var16 = combineThrowables(var16, var12);
            }
         }
      }

      for (ProjectionMatrixBuffer var20 : var4) {
         if (var20 != null) {
            try {
               var20.close();
            } catch (Throwable var11) {
               var16 = combineThrowables(var16, var11);
            }
         }
      }

      logError(RESOURCE_RELEASE, var16);
   }

   private float getRainLevel() {
      if (!this.onlyVoTime.getValue()) {
         return 1.0F;
      }

      float var1 = mc.level == null ? 0.0F : mc.level.getRainLevel(mc.getDeltaTracker().getGameTimeDeltaPartialTick(false));
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Ambience var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
         if (var2 != null) {
            if (var2.isRainShader()) {
               return 1.0F;
            }

            if (var2.shouldRenderWeather()) {
               return 0.0F;
            }
         }
      }

      return Math.clamp(var1, 0.0F, 1.0F);
   }

   private void updateCamera(Camera var1) {
      Vec3 var2 = var1.position();
      boolean var3 = this.level != null && this.level != mc.level;
      boolean var4 = this.position != null && this.position.distanceToSqr(var2) > TEXT_102;
      this.position = var2;
      if (var3 || var4) {
         this.reset();
      }

      boolean var5 = this.level == mc.level;
      long var6 = (long)Math.floor(var2.x) - this.count5;
      long var8 = (long)Math.floor(var2.z) - this.count6;
      boolean var10 = var6 * var6 + var8 * var8 > TEXT_103;
      if (!var5 || !this.enabled22 || var10) {
         int[] var11 = new int[3];

         for (int var12 = 0; var12 < 3; var12++) {
            var11[var12] = var5 && Float.isFinite(this.values[var12]) ? Math.round(this.values[var12] * TEXT_104) : count11;
         }

         this.level = mc.level;
         this.count5 = (int)Math.floor(var2.x);
         this.count6 = (int)Math.floor(var2.z);
         this.enabled3 = false;
         this.enabled4 = false;
         Map var21 = this.sampleRainLevels();
         if (var21.isEmpty()) {
            this.count7 = 0;
            this.enabled22 = false;
         } else {
            this.enabled22 = true;
            ArrayList<Entry<Integer, Integer>> var13 = new ArrayList(var21.entrySet());
            ArrayList<Entry<Integer, Integer>> var14 = new ArrayList<>(3);

            for (int var15 = 0; var15 < 3; var15++) {
               var14.add(null);
            }

            HashSet var22 = new HashSet();
            double var16 = mc.player == null ? var2.y : mc.player.getY();

            for (int var18 = 0; var18 < 3; var18++) {
               int var19 = var11[var18];
               if (var19 != count12) {
                  Entry var20 = findEntry(var13, var19);
                  if (var20 != null && var22.add(var19)) {
                     var14.set(var18, var20);
                  }
               }
            }

            if (var14.get(0) == null) {
               Entry var23 = var13.stream()
                  .filter(var1x -> !var22.contains(var1x.getKey()))
                  .min(Comparator.comparingDouble(var2x -> Math.abs(((Integer)var2x.getKey()).intValue() / TEXT_119 - var16)))
                  .orElse(null);
               if (var23 != null) {
                  var14.set(0, var23);
                  var22.add((Integer)var23.getKey());
               }
            }

            for (int var24 = 0; var24 < 3; var24++) {
               if (var14.get(var24) == null) {
                  Entry var26 = var13.stream()
                     .filter(var1x -> !var22.contains(var1x.getKey()))
                     .max(Comparator.comparingDouble(var2x -> computeWeight((Entry<Integer, Integer>)var2x, var16)))
                     .orElse(null);
                  if (var26 == null) {
                     break;
                  }

                  var14.set(var24, var26);
                  var22.add((Integer)var26.getKey());
               }
            }

            List var25 = var14.stream().filter(var0 -> var0 != null).toList();
            this.count7 = Math.min(3, var25.size());
            float var27 = ((Integer)((Entry)var25.getFirst()).getKey()).intValue() / TEXT_105;

            for (int var28 = 0; var28 < 3; var28++) {
               this.values[var28] = var28 < this.count7 ? ((Integer)((Entry)var25.get(var28)).getKey()).intValue() / TEXT_106 : var27;
            }

            this.enabled3 = this.count7 > 0;
         }
      }
   }

   private static void logError(String var0, Throwable var1) {
      if (var1 != null) {
         if (var1 instanceof VirtualMachineError var3) {
            throw var3;
         } else if (var1 instanceof LinkageError var2) {
            throw var2;
         } else {
            System.err.println(var0 + var1.getMessage());
            var1.printStackTrace();
         }
      }
   }

   private void spawnParticles(double var1, double var3, double var5, double var7, double var9, float var11, float var12, boolean var13) {
      if (mc.particleEngine != null) {
         int var14 = Math.clamp(Math.round(TEXT_58 + var12 * TEXT_59 + (var13 ? 2.0F : 0.0F)), 4, 14);

         for (int var15 = 0; var15 < var14; var15++) {
            float var16 = hashToFloat(this.count8 * 193 + var15 * 47 + 3);
            float var17 = hashToFloat(this.count8 * 157 + var15 * 29 + 11);
            float var18 = hashToFloat(this.count8 * 101 + var15 * 61 + 23);
            double var19 = var16 * amount5 * TEXT_60;
            double var21 = Math.cos(var19);
            double var23 = Math.sin(var19);
            double var25 = (TEXT_61 + var17 * TEXT_62) * Math.min(var12, TEXT_63);
            double var27 = (TEXT_64 + var11 * TEXT_65) * Math.min(var12, TEXT_66);
            double var29 = var21 * var25 + var7 * var27;
            double var31 = var23 * var25 + var9 * var27;
            double var33 = (TEXT_67 + var18 * TEXT_68) * Math.min(TEXT_69 + var12 * TEXT_70, TEXT_71);
            double var35 = TEXT_72 + hashToFloat(this.count8 * 83 + var15 * 37 + 41) * TEXT_73;
            Particle var37 = mc.particleEngine
               .createParticle(ParticleTypes.SPLASH, var1 + var21 * var35, var3 + TEXT_74, var5 + var23 * var35, var29, 0.0, var31);
            if (var37 != null) {
               var37.setParticleSpeed(var29, var33, var31);
            }
         }
      }
   }

   public Rain() {
      super(RAIN, STABILNYE_VLAZHNYE_OTRAZHENIYA, Category.RENDER);
      this.strengthOtrazheniy = new SliderSetting(STRENGTH_OTRAZHENIY, TEXT_10, TEXT_11, 1.0F).setValue4(TEXT_12);
      this.iskazhenieIMovement = new SliderSetting(ISKAZHENIE_I_MOVEMENT, TEXT_13, 0.0F, TEXT_14).setValue4(TEXT_15);
      this.myagkostOtrazheniy = new SliderSetting(MYAGKOST_OTRAZHENIY, TEXT_16, TEXT_17, 1.0F).setValue4(TEXT_18);
      this.zatemnenieMokroyPoverkhnosti = new SliderSetting(ZATEMNENIE_MOKROY_POVERKHNOSTI, TEXT_19, 0.0F, TEXT_20).setValue4(TEXT_21);
      this.aktivnostDozhdevoyVody = new SliderSetting(AKTIVNOST_DOZHDEVOY_VODY, TEXT_22, 0.0F, TEXT_23).setValue4(TEXT_24);
      this.bryzgiPriKhodbe = new CheckboxSetting(BRYZGI_PRI_KHODBE, true);
      this.strengthBryzg = new SliderSetting(STRENGTH_BRYZG, 1.0F, TEXT_25, 2.0F).setValue4(TEXT_26).visibleWhen(this.bryzgiPriKhodbe::getValue);
      this.timeHealthVoln = new SliderSetting(TIME_HEALTH_VOLN, TEXT_27, TEXT_28, TEXT_29).setValue4(TEXT_30).visibleWhen(this.bryzgiPriKhodbe::getValue);
      this.onlyVoTime = new CheckboxSetting(ONLY_VO_TIME, false);
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_RAIN_EFFECT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(RAIN_EFFECT))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(RAIN_EFFECT2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(RAINEFFECTDATA, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withSampler(MAINDEPTHSAMPLER)
         .withSampler(REFLECTIONSAMPLER0)
         .withSampler(REFLECTIONSAMPLER1)
         .withSampler(REFLECTIONSAMPLER2)
         .build2();
      this.textureTargets = new TextureTarget[3];
      this.projectionMatrixBuffers = new ProjectionMatrixBuffer[3];
      this.matrixs = new Matrix4f[3];
      this.matrix4 = new Matrix4f();
      this.matrix5 = new Matrix4f();
      this.values = new float[3];
      this.rainDropList = new ArrayList<>(32);
      this.rainDropList2 = new ArrayList<>(32);
      this.values2 = new float[32];
      this.eventListener = this::onTick;
      this.enabled7 = true;
      this.addSettings(this.strengthOtrazheniy, this.iskazhenieIMovement, this.myagkostOtrazheniy, this.zatemnenieMokroyPoverkhnosti, this.aktivnostDozhdevoyVody, this.bryzgiPriKhodbe, this.strengthBryzg, this.timeHealthVoln, this.onlyVoTime);

      for (int var1 = 0; var1 < 3; var1++) {
         this.matrixs[var1] = new Matrix4f();
         this.values[var1] = Float.NaN;
      }
   }

   @Override
   public void onDisable() {
      this.reset28();
      this.toggle3();
   }

   private void resizeTargets(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      int var5 = Math.max(1, Math.round(var3 * TEXT_112));
      int var6 = Math.max(1, Math.round(var4 * TEXT_113));
      boolean var7 = false;
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(RAIN_SCENE_BACKUP, var3, var4, true, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var3 || this.textureTarget.height != var4) {
         this.textureTarget.resize(var3, var4);
      }

      for (int var8 = 0; var8 < 3; var8++) {
         if (this.projectionMatrixBuffers[var8] == null) {
            this.projectionMatrixBuffers[var8] = new ProjectionMatrixBuffer(var8 + "");
         }

         if (this.textureTargets[var8] == null) {
            this.textureTargets[var8] = new TextureTarget(var8 + "", var5, var6, true, GpuFormat.RGBA8_UNORM);
            var7 = true;
         } else if (this.textureTargets[var8].width != var5 || this.textureTargets[var8].height != var6) {
            this.textureTargets[var8].resize(var5, var6);
            var7 = true;
         }
      }

      if (var7) {
         this.enabled4 = false;
      }
   }

   private void spawn(Vec3 var1, double var2, double var4, boolean var6) {
      float var7 = hashToFloat(++this.count8);
      float var8 = hashToFloat(this.count8 * 31 + 17);
      double var9 = (var7 - TEXT_44) * TEXT_45;
      double var11 = Math.cos(var9);
      double var13 = Math.sin(var9);
      double var15 = var2 * var11 - var4 * var13;
      double var17 = var2 * var13 + var4 * var11;
      double var19 = var17;
      double var21 = -var15;
      double var23 = this.enabled7 ? TEXT_46 : 1.0;
      double var25 = var23 * (TEXT_47 + var8 * TEXT_48);
      double var27 = TEXT_49 + var7 * TEXT_50;
      double var29 = var1.x + var19 * var25 + var15 * var27;
      double var31 = var1.z + var21 * var25 + var17 * var27;
      Rain.RainLayer var33 = this.resolveLayer(var29, var31, var1.y);
      this.enabled7 = !this.enabled7;
      if (var33 != null) {
         float var34 = this.strengthBryzg.getValue() * (var6 ? TEXT_51 : 1.0F) * (TEXT_52 + var8 * TEXT_53);
         long var35 = (long)(this.timeHealthVoln.getValue() * TEXT_54 * (TEXT_55 + var7 * TEXT_56));
         long var37 = System.currentTimeMillis();
         double var39 = var33.y() + TEXT_57;
         if (this.rainDropList.size() >= 32) {
            this.rainDropList.removeFirst();
         }

         this.rainDropList.add(new Rain.RainDrop(var29, var39, var31, (float)var15, (float)var17, var7, var34, var37, var37 + var35));
         this.spawnParticles(var29, var39, var31, var15, var17, var7, var34, var6);
      }
   }

   private static float hashToFloat(int var0) {
      int var1 = var0 * TEXT_99;
      var1 = (var1 ^ var1 >>> 16) * TEXT_100;
      var1 ^= var1 >>> 16;
      return (var1 & TEXT_101) / value5;
   }

   private void updateRain(Std140Builder var1, Vec3 var2) {
      long var3 = System.currentTimeMillis();
      this.rainDropList2.clear();

      for (Rain.RainDrop var6 : this.rainDropList) {
         double var7 = var6.amount - var2.x;
         double var9 = var6.amount3 - var2.z;
         if (var7 * var7 + var9 * var9 <= TEXT_98 && var6.time2 > var3) {
            this.rainDropList2.add(var6);
         }
      }

      int var11 = Math.min(32, this.rainDropList2.size());

      for (int var12 = 0; var12 < var11; var12++) {
         this.values2[var12] = this.rainDropList2.get(var12).getProgress(var3);
      }

      for (int var13 = 0; var13 < 32; var13++) {
         if (var13 < var11) {
            Rain.RainDrop var15 = this.rainDropList2.get(var13);
            var1.putVec4((float)(var15.amount - var2.x), (float)(var15.amount3 - var2.z), (float)(var15.amount2 - var2.y), this.values2[var13]);
         } else {
            var1.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      for (int var14 = 0; var14 < 32; var14++) {
         if (var14 < var11) {
            Rain.RainDrop var16 = this.rainDropList2.get(var14);
            var1.putVec4(var16.value, var16.value2, var16.value3, var16.value4);
         } else {
            var1.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      var1.putVec4(var11, 1.0F, 0.0F, 0.0F);
   }

   private Rain.RainLayer resolveLayer(double var1, double var3, double var5) {
      int var7 = Mth.floor(var1);
      int var8 = Mth.floor(var3);
      int var9 = Mth.floor(var5 + TEXT_91);
      double var10 = var1 - var7;
      double var12 = var3 - var8;
      double var14 = Double.NEGATIVE_INFINITY;
      MutableBlockPos var16 = new MutableBlockPos();

      for (int var17 = var9; var17 >= var9 - 3; var17--) {
         var16.set(var7, var17, var8);
         BlockState var18 = mc.level.getBlockState(var16);
         if (!var18.isAir()) {
            VoxelShape var19 = var18.getCollisionShape(mc.level, var16);
            if (!var19.isEmpty()) {
               for (AABB var21 : var19.toAabbs()) {
                  if (!(var10 < var21.minX - TEXT_92) && !(var10 > var21.maxX + TEXT_93) && !(var12 < var21.minZ - TEXT_94) && !(var12 > var21.maxZ + TEXT_95)) {
                     double var22 = var17 + var21.maxY;
                     if (var22 <= var5 + TEXT_96 && var5 - var22 <= TEXT_97) {
                        var14 = Math.max(var14, var22);
                     }
                  }
               }
            }
         }
      }

      return Double.isFinite(var14) ? new Rain.RainLayer(var14) : null;
   }

   private static Matrix4f scale(Matrix4f var0) {
      return new Matrix4f(var0).scale(TEXT_117, TEXT_118, 1.0F);
   }

   public void render(
      LevelRenderer var1,
      GraphicsResourceAllocator var2,
      DeltaTracker var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10
   ) {
      if (this.shouldRender() && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null && var7 != null) {
         RenderTarget var11;
         Rain.RainRenderSnapshot var12;
         try {
            this.updateCamera(var4);
            if (!this.enabled3 || this.count7 == 0) {
               return;
            }

            var11 = mc.gameRenderer.mainRenderTarget();
            if (var11 == null || var11.getColorTexture() == null || var11.getDepthTexture() == null) {
               return;
            }

            this.resizeTargets(var11.width, var11.height);
            var12 = Rain.RainRenderSnapshot.createSnapshot();
         } catch (Throwable var68) {
            logError(CAPTURE_SETUP, var68);
            return;
         }

         Vec3 var13 = var4.position();
         boolean var14 = false;
         boolean var15 = false;
         boolean var16 = false;
         Throwable var17 = null;
         matrix6 = new Matrix4f(var5);
         matrix7 = scale(var7);
         enabled6 = true;

         try {
            try {
               copyTargets(var11, this.textureTarget);
               var14 = true;
            } catch (Throwable var64) {
               var17 = combineThrowables(var17, var64);
            }

            try {
               copyDepth(var11, this.textureTarget);
               var15 = true;
            } catch (Throwable var63) {
               var17 = combineThrowables(var17, var63);
            }

            if (var17 == null) {
               for (int var18 = 0; var18 < this.count7; var18++) {
                  float var19 = this.values[var18];
                  TextureTarget var20 = this.textureTargets[var18];
                  Matrix4f var21 = scale(var6);
                  Matrix4f var22 = scale(var7);
                  Matrix4f var23 = new Matrix4f(var5).translate((float)(-var13.x), (float)(-var13.y), (float)(-var13.z));
                  Matrix4f var24 = new Matrix4f().translation(0.0F, var19 * 2.0F, 0.0F).scale(1.0F, TEXT_32, 1.0F);
                  Matrix4f var25 = new Matrix4f().scaling(TEXT_33, 1.0F, 1.0F).mul(var23).mul(var24);
                  Matrix4f var26 = new Matrix4f(var25).translate((float)var13.x, (float)var13.y, (float)var13.z);
                  Matrix4f var27 = computeRainMatrix(var21, var25, var19 + TEXT_34);
                  Matrix4f var28 = computeRainMatrix(var22, var25, var19 + TEXT_35);
                  this.matrixs[var18].set(new Matrix4f(var27).mul(var25));

                  Rain.RainRenderSnapshot var29;
                  try {
                     var29 = Rain.RainRenderSnapshot.createSnapshot();
                  } catch (Throwable var65) {
                     var17 = combineThrowables(var17, var65);
                     break;
                  }

                  Throwable var30 = null;

                  try {
                     clearTarget(var20);
                     renderTarget2 = var20;
                     RenderSystem.outputColorTextureOverride = var20.getColorTextureView();
                     RenderSystem.outputDepthTextureOverride = var20.getDepthTextureView();
                     RenderSystem.setProjectionMatrix(this.projectionMatrixBuffers[var18].getBuffer(var27), RenderSystem.getProjectionType());
                     mc.levelExtractor.extract(var3, var4, var3.getGameTimeDeltaPartialTick(false));
                     CameraRenderState var31 = mc.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
                     var31.viewRotationMatrix.set(var26);
                     var31.projectionMatrix.set(var27);
                     var1.render(var2, var3, false, var31, var26, var8, var9 == null ? new Vector4f() : new Vector4f(var9), var10);
                  } catch (Throwable var61) {
                     var30 = combineThrowables(var30, var61);
                  } finally {
                     var30 = var29.restoreState(var30);
                  }

                  if (var30 != null) {
                     var17 = combineThrowables(var17, var30);
                     break;
                  }
               }

               var16 = var17 == null;
            }
         } catch (Throwable var66) {
            var17 = combineThrowables(var17, var66);
         } finally {
            var17 = var12.restoreState(var17);
            if (var14) {
               try {
                  copyTargets(this.textureTarget, var11);
               } catch (Throwable var60) {
                  var17 = combineThrowables(var17, var60);
               }
            }

            if (var15) {
               try {
                  copyDepth(this.textureTarget, var11);
               } catch (Throwable var59) {
                  var17 = combineThrowables(var17, var59);
               }
            }

            enabled6 = false;
            matrix6 = null;
            matrix7 = null;
            var17 = addSuppressed(var17, () -> mc.levelExtractor.extract(var3, var4, var3.getGameTimeDeltaPartialTick(false)));
         }

         if (this.enabled5) {
            this.cleanup();
            var16 = false;
         }

         this.enabled4 = this.isEnabled() && var16 && var17 == null;
         logError(REFLECTION_CAPTURE, var17);
      }
   }

   private static boolean isFatalError(Throwable var0) {
      return var0 instanceof VirtualMachineError || var0 instanceof LinkageError;
   }

   @Override
   public void onEnable() {
      this.reset();
      this.position = null;
      this.enabled5 = false;
      this.reset28();
      this.level2 = mc.level;
   }

   public void toggle3() {
      this.enabled4 = false;
      if (enabled6) {
         this.enabled5 = true;
      } else {
         this.cleanup();
      }
   }

   private Map<Integer, Integer> sampleRainLevels() {
      HashMap<Integer, Integer> var1 = new HashMap<>();
      MutableBlockPos var2 = new MutableBlockPos();
      MutableBlockPos var3 = new MutableBlockPos();

      for (int var4 = -42; var4 <= 42; var4 += 6) {
         for (int var5 = -42; var5 <= 42; var5 += 6) {
            int var6 = this.count5 + var5;
            int var7 = this.count6 + var4;
            int var8 = mc.level.getHeight(Types.WORLD_SURFACE, var6, var7);

            for (int var9 = mc.level.getMinY(); var9 < var8; var9++) {
               var2.set(var6, var9, var7);
               BlockState var10 = mc.level.getBlockState(var2);
               if (!var10.isAir()) {
                  VoxelShape var11 = var10.getCollisionShape(mc.level, var2);
                  if (var11.isEmpty()) {
                     var11 = var10.getShape(mc.level, var2);
                  }

                  if (!var11.isEmpty()) {
                     double var12 = var11.max(Axis.Y);
                     var3.set(var6, var9 + 1, var7);
                     BlockState var14 = mc.level.getBlockState(var3);
                     VoxelShape var15 = var14.getCollisionShape(mc.level, var3);
                     if (var15.isEmpty()) {
                        var15 = var14.getShape(mc.level, var3);
                     }

                     boolean var16 = var12 < TEXT_107 || var15.isEmpty() || var15.min(Axis.Y) > TEXT_108;
                     if (var16) {
                        int var17 = (int)Math.round((var9 + var12) * TEXT_109);
                        var1.merge(var17, 1, Integer::sum);
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private static void copyTargets(RenderTarget var0, RenderTarget var1) {
      int var2 = Math.min(var0.width, var1.width);
      int var3 = Math.min(var0.height, var1.height);
      RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var0.getColorTexture(), var1.getColorTexture(), 0, 0, 0, 0, 0, var2, var3);
   }

   private static Matrix4f computeRainMatrix(Matrix4f var0, Matrix4f var1, float var2) {
      Vector4f var3 = new Vector4f(0.0F, 1.0F, 0.0F, -var2);
      new Matrix4f(var1).invert().transpose().transform(var3);
      float var4 = (float)Math.sqrt(var3.x * var3.x + var3.y * var3.y + var3.z * var3.z);
      if (var4 <= value6) {
         return new Matrix4f(var0);
      }

      var3.div(var4);
      boolean var5 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
      Vector4f var6 = new Vector4f(var3.x >= 0.0F ? 1.0F : TEXT_114, var3.y >= 0.0F ? 1.0F : TEXT_115, var5 ? 0.0F : TEXT_116, 1.0F);
      new Matrix4f(var0).invert().transform(var6);
      float var7 = var3.dot(var6);
      if (Math.abs(var7) <= value7) {
         return new Matrix4f(var0);
      }

      Vector4f var8 = new Vector4f(var3).mul((var5 ? 1.0F : 2.0F) / var7);
      Matrix4f var9 = new Matrix4f(var0);
      var9.m02(var9.m03() - var8.x);
      var9.m12(var9.m13() - var8.y);
      var9.m22(var9.m23() - var8.z);
      var9.m32(var9.m33() - var8.w);
      return var9;
   }

   public static boolean getEnabled6() {
      return enabled6;
   }

   private GpuBuffer getUniformBuffer() {
      if (this.buffer2 == null || this.buffer2.isClosed()) {
         this.buffer2 = RenderSystem.getDevice().createBuffer(() -> RAIN_EFFECT_UNIFORMS, 136, TEXT_38);
      }

      return this.buffer2;
   }

   private void reset28() {
      this.rainDropList.clear();
      this.rainDropList2.clear();
      this.level2 = null;
      this.position2 = null;
      this.amount4 = 0.0;
      this.enabled7 = true;
      this.count10 = 0;
   }

   private boolean hasSplashes() {
      if (!this.bryzgiPriKhodbe.getValue()) {
         return false;
      }

      long var1 = System.currentTimeMillis();

      for (Rain.RainDrop var4 : this.rainDropList) {
         if (var4.time2 > var1) {
            return true;
         }
      }

      return false;
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.level2 != mc.level) {
            this.reset28();
            this.level2 = mc.level;
         }

         long var2 = System.currentTimeMillis();
         this.rainDropList.removeIf(var2x -> var2x.time2 <= var2);
         Vec3 var4 = mc.player.position();
         float var5 = this.getRainLevel();
         this.spawnDrops(var4, var5);
         if (!this.bryzgiPriKhodbe.getValue()) {
            this.rainDropList.clear();
            this.position2 = var4;
            this.amount4 = 0.0;
         } else if (this.position2 == null) {
            this.position2 = var4;
         } else {
            double var6 = var4.x - this.position2.x;
            double var8 = var4.z - this.position2.z;
            double var10 = var6 * var6 + var8 * var8;
            this.position2 = var4;
            if (var10 > TEXT_39) {
               this.amount4 = 0.0;
            } else if (mc.player.onGround() && !mc.player.isPassenger() && !mc.player.isSwimming() && !(var5 <= TEXT_40)) {
               double var12 = Math.sqrt(var10);
               if (!(var12 < TEXT_41)) {
                  this.amount4 += var12;
                  double var14 = mc.player.isSprinting() ? TEXT_42 : TEXT_43;
                  if (!(this.amount4 < var14)) {
                     this.amount4 %= var14;
                     double var16 = var6 / var12;
                     double var18 = var8 / var12;
                     this.spawn(var4, var16, var18, mc.player.isSprinting());
                  }
               }
            } else {
               this.amount4 = 0.0;
            }
         }
      } else {
         this.reset28();
      }
   }

   private static final class RainDrop {
      public final double amount;
      public final double amount2;
      public final double amount3;
      public final float value;
      public final float value2;
      public final float value3;
      public final float value4;
      public final long time;
      public final long time2;

      public float getProgress(long var1) {
         long var3 = Math.max(1L, this.time2 - this.time);
         return Math.clamp((float)(var1 - this.time) / (float)var3, 0.0F, 1.0F);
      }

      public RainDrop(double var1, double var3, double var5, float var7, float var8, float var9, float var10, long var11, long var13) {
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.value = var7;
         this.value2 = var8;
         this.value3 = var9;
         this.value4 = var10;
         this.time = var11;
         this.time2 = var13;
      }
   }

   private static final class RainRenderSnapshot {
      public final GpuTextureView textureView = RenderSystem.outputColorTextureOverride;
      public final GpuTextureView textureView2 = RenderSystem.outputDepthTextureOverride;
      public final GpuBufferSlice gpuBufferSlice = RenderSystem.getProjectionMatrixBuffer();
      public final ProjectionType projectionType = RenderSystem.getProjectionType();
      public final GpuBufferSlice gpuBufferSlice2 = RenderSystem.getShaderFog();
      public final GpuBufferSlice gpuBufferSlice3 = RenderSystem.getShaderLights();
      public final GpuBuffer buffer = RenderSystem.getGlobalSettingsUniform();
      public final Matrix4f matrix = new Matrix4f(RenderSystem.getModelViewMatrixCopy());
      public final Matrix4f matrix2;
      public final Matrix4f matrix3;
      public final boolean enabled;
      public final int count;
      public final int count2;
      public final int count3;
      public final int count4;
      public final RenderTarget renderTarget;

      public Throwable restoreState(Throwable var1) {
         var1 = Rain.addSuppressed(var1, () -> Rain.renderTarget2 = this.renderTarget);
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.outputColorTextureOverride = this.textureView);
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.outputDepthTextureOverride = this.textureView2);
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.setProjectionMatrix(this.gpuBufferSlice, this.projectionType));
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.setShaderFog(this.gpuBufferSlice2));
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.setShaderLights(this.gpuBufferSlice3));
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.setGlobalSettingsUniform(this.buffer));
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.getModelViewStack().set(this.matrix));
         CameraRenderState var2 = MinecraftAccess.mc.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         var1 = Rain.addSuppressed(var1, () -> var2.viewRotationMatrix.set(this.matrix2));
         var1 = Rain.addSuppressed(var1, () -> var2.projectionMatrix.set(this.matrix3));
         var1 = Rain.addSuppressed(var1, () -> RenderSystem.enableScissorForRenderTypeDraws(this.count, this.count2, this.count3, this.count4));
         if (!this.enabled) {
            var1 = Rain.addSuppressed(var1, RenderSystem::disableScissorForRenderTypeDraws);
         }

         return var1;
      }

      public static Rain.RainRenderSnapshot createSnapshot() {
         return new Rain.RainRenderSnapshot();
      }

      public RainRenderSnapshot() {
         CameraRenderState var1 = MinecraftAccess.mc.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         this.matrix2 = new Matrix4f(var1.viewRotationMatrix);
         this.matrix3 = new Matrix4f(var1.projectionMatrix);
         ScissorState var2 = RenderSystem.getScissorStateForRenderTypeDraws();
         this.enabled = var2.enabled();
         this.count = var2.x();
         this.count2 = var2.y();
         this.count3 = var2.width();
         this.count4 = var2.height();
         this.renderTarget = Rain.renderTarget2;
      }
   }

   private record RainLayer(double y) {
   }
}
