package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.EspGlowBlurPipeline;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HitWave extends Module {
   private static final int TEXT_110 = 6;
   private static final int TEXT_210 = 368;
   private static final HitWave.HitWaveInstance hitWaveInstance = new HitWave.HitWaveInstance(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   private final SliderSetting speedVolny;
   private final SliderSetting radiusSonara;
   private final SliderSetting impulsBloka;
   private final SliderSetting yarkost;
   private final SliderSetting glow;
   private final CheckboxSetting colorTemy;
   private final ColorSetting color;
   private final List<HitWave.HitWaveRing> hitWaveRingList;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private TextureTarget textureTarget;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String HITWAVE = "HitWave";
   private static final String ZAPUSKAET_SVETOVUYU_VOLNU = "Запускает световую волну по всем прогруженным блокам";
   private static final String SPEED_VOLNY = "Скорость волны";
   private static final float TEXT_310 = 1.25F;
   private static final float TEXT_46 = 0.35F;
   private static final float TEXT_5 = 3.5F;
   private static final float TEXT_6 = 0.05F;
   private static final String RADIUS_SONARA = "Радиус сонара";
   private static final float TEXT_7 = 48.0F;
   private static final float TEXT_8 = 8.0F;
   private static final float TEXT_9 = 192.0F;
   private static final float TEXT_10 = 4.0F;
   private static final String IMPULS_BLOKA = "Импульс блока";
   private static final float TEXT_11 = 0.22F;
   private static final float TEXT_12 = 0.08F;
   private static final float TEXT_13 = 0.7F;
   private static final float TEXT_14 = 0.02F;
   private static final String YARKOST = "Яркость";
   private static final float TEXT_15 = 1.55F;
   private static final float TEXT_16 = 0.4F;
   private static final float TEXT_17 = 2.8F;
   private static final float TEXT_18 = 0.05F;
   private static final String GLOW = "Свечение";
   private static final float TEXT_19 = 8.5F;
   private static final float TEXT_20 = 14.0F;
   private static final float TEXT_21 = 0.5F;
   private static final String COLOR_TEMY = "Цвет темы";
   private static final String COLOR = "Цвет";
   private static final int TEXT_22 = -8950529;
   private static final String DIMASIK_HIT_SONNAR = "dimasik/hit_sonnar_mask";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String HIT_SONNAR_MASK = "hit_sonnar_mask";
   private static final String HITSONNAR = "HitSonnar";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String DIMASIK_HIT_SONNAR2 = "dimasik/hit_sonnar";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String HIT_SONNAR = "hit_sonnar";
   private static final String HITSONNAR2 = "HitSonnar";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final double TEXT_23 = 0.001;
   private static final double TEXT_24 = 0.45;
   private static final double TEXT_25 = -8.0;
   private static final double TEXT_26 = 0.025;
   private static final double TEXT_27 = 4096.0;
   private static final double TEXT_28 = 4096.0;
   private static final long TEXT_29 = 1000000L;
   private static final float TEXT_30 = 1000.0F;
   private static final float TEXT_31 = 0.1F;
   private static final float TEXT_32 = 255.0F;
   private static final float TEXT_33 = 255.0F;
   private static final float TEXT_34 = 255.0F;
   private static final float TEXT_35 = 1.2F;
   private static final float TEXT_36 = 0.58F;
   private static final float TEXT_37 = 1000.0F;
   private static final float TEXT_38 = 0.01F;
   private static final float TEXT_39 = 0.002F;
   private static final String DEPTHSAMPLER3 = "DepthSampler";
   private static final String HITSONNAR3 = "HitSonnar";
   private static final String DEPTHSAMPLER4 = "DepthSampler";
   private static final String HITSONNAR4 = "HitSonnar";
   private static final String HIT_SONNAR_SURFACE = "hit-sonnar-surface-mask";
   private static final float TEXT_40 = -10000.0F;
   private static final float TEXT_41 = -10000.0F;
   private static final float TEXT_42 = 1000.0F;
   private static final float TEXT_43 = 6.0F;
   private static final float TEXT_44 = 15.0F;
   private static final float TEXT_45 = 10.0F;
   private static final String HITSONNARSURFACECORE = "hitSonnarSurfaceCore";
   private static final String HITSONNARSURFACEMASK = "hitSonnarSurfaceMask";
   private static final String HITSONNARSURFACEUNIFORMS = "hitSonnarSurfaceUniforms";

   private float easeOut(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * TEXT_43 - TEXT_44) + TEXT_45);
   }

   public HitWave() {
      super(HITWAVE, ZAPUSKAET_SVETOVUYU_VOLNU, Category.RENDER);
      this.speedVolny = new SliderSetting(SPEED_VOLNY, TEXT_310, TEXT_46, TEXT_5).setValue4(TEXT_6);
      this.radiusSonara = new SliderSetting(RADIUS_SONARA, TEXT_7, TEXT_8, TEXT_9).setValue4(TEXT_10);
      this.impulsBloka = new SliderSetting(IMPULS_BLOKA, TEXT_11, TEXT_12, TEXT_13).setValue4(TEXT_14);
      this.yarkost = new SliderSetting(YARKOST, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18);
      this.glow = new SliderSetting(GLOW, TEXT_19, 2.0F, TEXT_20).setValue4(TEXT_21);
      this.colorTemy = new CheckboxSetting(COLOR_TEMY, true);
      this.color = new ColorSetting(COLOR, false, TEXT_22).visibleWhen(() -> !this.colorTemy.getValue());
      this.hitWaveRingList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_HIT_SONNAR)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HIT_SONNAR_MASK))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HITSONNAR, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_HIT_SONNAR2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(HIT_SONNAR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(HITSONNAR2, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER2)
         .build2();
      this.eventListener = this::addRing;
      this.eventListener2 = this::render;
      this.addSettings(this.speedVolny, this.radiusSonara, this.impulsBloka, this.yarkost, this.glow, this.colorTemy, this.color);
   }

   private void render(WorldRenderEvent var1) {
      this.updateRings();
      if (!this.hitWaveRingList.isEmpty() && mc.level != null && var1.getMatrix() != null && var1.getMatrix2() != null) {
         RenderTarget var2 = mc.gameRenderer.mainRenderTarget();
         if (var2 != null && var2.getColorTexture() != null && var2.getDepthTexture() != null && !var2.getDepthTexture().isClosed()) {
            GpuTextureView var3 = var2.getDepthTextureView();
            long var4 = System.currentTimeMillis();
            Vec3 var6 = mc.gameRenderer.mainCamera().position();
            List var7 = this.collectWaves(var4, var6);
            if (!var7.isEmpty()) {
               this.resizeTarget(var2.width, var2.height);
               int var8 = this.getWaveColor();
               Matrix4f var9 = new Matrix4f(var1.getMatrix()).invert();
               Matrix4f var10 = new Matrix4f(var1.getMatrix2()).invert();
               MemoryStack var11 = MemoryStack.stackPush();

               try {
                  Std140Builder var12 = Std140Builder.onStack(var11, 368)
                     .putMat4f(var9)
                     .putMat4f(var10)
                     .putVec4(this.mod(var6.x, TEXT_27), (float)var6.y, this.mod(var6.z, TEXT_28), (float)(var4 % TEXT_29) / TEXT_30)
                     .putVec4(var7.size(), this.impulsBloka.getValue() / Math.max(this.speedVolny.getValue(), TEXT_31), this.yarkost.getValue(), this.radiusSonara.getValue())
                     .putVec4(
                        ColorHelper.getRed(var8) / TEXT_32,
                        ColorHelper.getGreen(var8) / TEXT_33,
                        ColorHelper.getBlue(var8) / TEXT_34,
                        this.getCloudHeight(var1)
                     );

                  for (int var13 = 0; var13 < 6; var13++) {
                     HitWave.HitWaveInstance var14 = var13 < var7.size() ? (HitWave.HitWaveInstance)var7.get(var13) : hitWaveInstance;
                     var12.putVec4(var14.x, var14.y, var14.z, var14.progress);
                  }

                  for (int var21 = 0; var21 < 6; var21++) {
                     HitWave.HitWaveInstance var23 = var21 < var7.size() ? (HitWave.HitWaveInstance)var7.get(var21) : hitWaveInstance;
                     var12.putVec4(var23.envelope, var23.seed, 0.0F, 0.0F);
                  }

                  ByteBuffer var22 = var12.get();
                  GpuBuffer var24 = RenderSystem.getDevice().createBuffer(() -> HITSONNARSURFACEUNIFORMS, 128, var22);

                  try {
                     this.renderWave(var3, var24);
                     EspGlowBlurPipeline.blur(this.textureTarget, var2, var8, this.glow.getValue(), TEXT_35 + this.yarkost.getValue() * TEXT_36, 1.0F);
                     this.renderPass(var2, var3, var24);
                  } catch (Throwable var19) {
                     if (var24 != null) {
                        try {
                           var24.close();
                        } catch (Throwable var18) {
                           var19.addSuppressed(var18);
                        }
                     }

                     throw var19;
                  }

                  if (var24 != null) {
                     var24.close();
                  }
               } catch (Throwable var20) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (var11 != null) {
                  var11.close();
               }
            }
         }
      }
   }

   private Vec3 getHitPosition(InteractEvent var1) {
      Entity var2 = var1.getEntity();
      Vec3 var3 = new Vec3(var2.getX(), var2.getBoundingBox().minY + TEXT_24, var2.getZ());
      BlockHitResult var4 = mc.level.clip(new ClipContext(var3, var3.add(0.0, TEXT_25, 0.0), Block.COLLIDER, Fluid.NONE, var2));
      return var4.getType() == Type.BLOCK ? var4.getLocation().add(0.0, TEXT_26, 0.0) : this.resolveHitPos(var1);
   }

   @Override
   public void onDisable() {
      this.hitWaveRingList.clear();
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }
   }

   private Vec3 resolveHitPos(InteractEvent var1) {
      if (mc.hitResult instanceof EntityHitResult var2 && var2.getEntity() == var1.getEntity()) {
         return var2.getLocation();
      } else {
         Entity var5 = var1.getEntity();
         AABB var6 = var5.getBoundingBox().inflate(TEXT_23);
         Vec3 var4 = var1.getPlayer().getEyePosition();
         return var6.clip(var4, var6.getCenter()).orElse(var6.getCenter());
      }
   }

   @Override
   public void onEnable() {
      this.hitWaveRingList.clear();
   }

   private void updateRings() {
      long var1 = System.currentTimeMillis();
      Iterator var3 = this.hitWaveRingList.iterator();

      while (var3.hasNext()) {
         HitWave.HitWaveRing var4 = (HitWave.HitWaveRing)var3.next();
         if (var4.world != mc.level || (float)(var1 - var4.startedAt) >= (var4.duration + var4.flashDuration) * TEXT_42) {
            var3.remove();
         }
      }
   }

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(HIT_SONNAR_SURFACE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }

   private float getCloudHeight(WorldRenderEvent var1) {
      if (mc.options.cloudStatus().get() == CloudStatus.OFF) {
         return TEXT_40;
      }

      float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      int var3 = (Integer)mc.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.CLOUD_COLOR, var2);
      return var3 >>> 24 == 0 ? TEXT_41 : (Float)mc.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.CLOUD_HEIGHT, var2);
   }

   private float mod(double var1, double var3) {
      double var5 = var1 % var3;
      return (float)(var5 < 0.0 ? var5 + var3 : var5);
   }

   private void renderPass(RenderTarget var1, GpuTextureView var2, GpuBuffer var3) {
      RenderPass var4 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> HITSONNARSURFACECORE, var1.getColorTextureView(), Optional.empty());

      try {
         var4.setPipeline(this.pipeline2);
         var4.bindTexture(DEPTHSAMPLER4, var2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var4.setUniform(HITSONNAR4, var3);
         var4.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   private void addRing(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST
         && var1.getPlayer() == mc.player
         && var1.getEntity() != null
         && mc.level != null) {
         this.hitWaveRingList
            .add(
               new HitWave.HitWaveRing(
                  this.getHitPosition(var1),
                  System.currentTimeMillis(),
                  this.speedVolny.getValue(),
                  this.impulsBloka.getValue(),
                  ThreadLocalRandom.current().nextFloat(),
                  mc.level
               )
            );

         while (this.hitWaveRingList.size() > 6) {
            this.hitWaveRingList.removeFirst();
         }
      }
   }

   private void renderWave(GpuTextureView var1, GpuBuffer var2) {
      RenderPass var3 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(() -> HITSONNARSURFACEMASK, this.textureTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

      try {
         var3.setPipeline(this.pipeline);
         var3.bindTexture(DEPTHSAMPLER3, var1, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var3.setUniform(HITSONNAR3, var2);
         var3.draw(3, 1, 0, 0);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   private List<HitWave.HitWaveInstance> collectWaves(long var1, Vec3 var3) {
      ArrayList var4 = new ArrayList(6);

      for (HitWave.HitWaveRing var6 : this.hitWaveRingList) {
         if (var6.world == mc.level && var4.size() < 6) {
            float var7 = (float)(var1 - var6.startedAt) / TEXT_37;
            float var8 = Mth.clamp(var7 / var6.duration, 0.0F, 1.0F);
            float var9 = 1.0F - this.easeOut(Mth.clamp((var7 - var6.duration) / Math.max(var6.flashDuration, TEXT_38), 0.0F, 1.0F));
            if (!(var9 <= TEXT_39)) {
               Vec3 var10 = var6.position.subtract(var3);
               var4.add(new HitWave.HitWaveInstance((float)var10.x, (float)var10.y, (float)var10.z, var8, var9, var6.seed, 0.0F, 0.0F));
            }
         }
      }

      return var4;
   }

   private int getWaveColor() {
      return this.colorTemy.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
   }

   private record HitWaveInstance(float x, float y, float z, float progress, float envelope, float seed, float unusedX, float unusedY) {
   }

   private record HitWaveRing(Vec3 position, long startedAt, float duration, float flashDuration, float seed, ClientLevel world) {
   }
}
