package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.system.RenderEvent;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.GenericEvent;
import dev.dimasik.client.system.IdentifierFactory;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class Beautiful extends Module {
   private static final int TEXT_6 = 208;
   private static final Vec3[] positions = new Vec3[]{
      new Vec3(Beautiful.TEXT_32, Beautiful.TEXT_33, 0.0),
      new Vec3(Beautiful.TEXT_34, Beautiful.TEXT_35, 0.0),
      new Vec3(0.0, Beautiful.TEXT_36, Beautiful.TEXT_37),
      new Vec3(0.0, Beautiful.TEXT_38, Beautiful.TEXT_39)
   };
   private final StringSetting mokryyWorld;
   private final CheckboxSetting mokryePoverkhnosti;
   private final SliderSetting otrazhenie;
   private final SliderSetting countVlagi;
   private final MultiChoiceSetting kachestvoVlagi;
   private final StringSetting atmosfera;
   private final CheckboxSetting soundsDozhdya;
   private final SliderSetting volumeDozhdya;
   private final RenderPipeline pipeline;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private final float[] values;
   private final float[] values2;
   private final EventListener<RenderEvent> eventListener;
   private final EventListener<GenericEvent> eventListener2;
   private TextureTarget textureTarget;
   private GpuBuffer buffer;
   private final Beautiful.BeautifulSoundInstance[] beautifulSoundInstances;
   private int count;
   private static final String BEAUTIFUL = "Beautiful";
   private static final String MOKRYE_POVERKHNOSTI_OTRAZHENIYA = "Мокрые поверхности, отражения и звуки дождя";
   private static final String MOKRYY_WORLD = "Мокрый мир";
   private static final String MOKRYE_POVERKHNOSTI = "Мокрые поверхности";
   private static final String OTRAZHENIE = "Отражение";
   private static final float TEXT_7 = 70.0F;
   private static final float TEXT_8 = 100.0F;
   private static final float TEXT_9 = 5.0F;
   private static final String COUNT_VLAGI = "Количество влаги";
   private static final float TEXT_10 = 60.0F;
   private static final float TEXT_11 = 100.0F;
   private static final float TEXT_12 = 5.0F;
   private static final String KACHESTVO_VLAGI = "Качество влаги";
   private static final String NIZKOE = "Низкое";
   private static final String SREDNEE = "Среднее";
   private static final String VYSOKOE = "Высокое";
   private static final String ATMOSFERA = "Атмосфера";
   private static final String SOUNDS_DOZHDYA = "Звуки дождя";
   private static final String VOLUME_DOZHDYA = "Громкость дождя";
   private static final float TEXT_13 = 0.65F;
   private static final float TEXT_14 = 0.05F;
   private static final String DIMASIK_BEAUTIFUL_WET = "dimasik/beautiful_wet_world";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String BEAUTIFUL_WET_WORLD = "beautiful_wet_world";
   private static final String WETWORLD = "WetWorld";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final long TEXT_15 = 3600000L;
   private static final float TEXT_16 = 1000.0F;
   private static final String NIZKOE2 = "Низкое";
   private static final float TEXT_17 = 14.0F;
   private static final String VYSOKOE2 = "Высокое";
   private static final float TEXT_18 = 40.0F;
   private static final float TEXT_19 = 24.0F;
   private static final float TEXT_20 = 100.0F;
   private static final float TEXT_21 = 100.0F;
   private static final float TEXT_22 = 0.35F;
   private static final float TEXT_23 = 0.45F;
   private static final float TEXT_24 = 0.98F;
   private static final float TEXT_25 = 24.0F;
   private static final String BEAUTIFUL_WET_WORLD2 = "Beautiful wet world";
   private static final String WETWORLD2 = "WetWorld";
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String BEAUTIFUL_SCENE_BACKUP = "Beautiful scene backup";
   private static final float TEXT_26 = 0.45F;
   private static final float TEXT_27 = 0.6F;
   private static final float TEXT_28 = 0.9F;
   private static final float TEXT_29 = 255.0F;
   private static final float TEXT_30 = 255.0F;
   private static final float TEXT_31 = 255.0F;
   private static final float value = (float) (Math.PI / 180.0);
   private static final String BEAUTIFUL_WET_WORLD3 = "Beautiful wet world";
   private static final double TEXT_32 = -4.0;
   private static final double TEXT_33 = 1.5;
   private static final double TEXT_34 = 4.0;
   private static final double TEXT_35 = 1.5;
   private static final double TEXT_36 = 1.5;
   private static final double TEXT_37 = -4.0;
   private static final double TEXT_38 = 1.5;
   private static final double TEXT_39 = 4.0;

   private float[] getSunVector(Camera var1, float var2) {
      float var3 = 0.0F;

      try {
         var3 = (Float)var1.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, var2) * value;
      } catch (Throwable var5) {
      }

      this.values2[0] = -Mth.sin(var3);
      this.values2[1] = Mth.cos(var3);
      this.values2[2] = 0.0F;
      return this.values2;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (this.isEnabled()
         && this.mokryePoverkhnosti.getValue()
         && !Rain.getEnabled6()
         && mc.level != null
         && mc.player != null
         && mc.gameRenderer != null
         && var1.getMatrix2() != null
         && var1.getMatrix() != null) {
         if (!(this.otrazhenie.getValue() <= 0.0F) || !(this.countVlagi.getValue() <= 0.0F)) {
            Camera var2 = mc.gameRenderer.mainCamera();
            if (var2 != null && var2.getFluidInCamera() == FogType.NONE) {
               RenderTarget var3 = mc.gameRenderer.mainRenderTarget();
               if (var3 != null
                  && var3.getColorTexture() != null
                  && var3.getDepthTexture() != null
                  && var3.getColorTextureView() != null
                  && var3.getDepthTextureView() != null
                  && !var3.getDepthTexture().isClosed()) {
                  this.matrix.set(var1.getMatrix()).mul(var1.getMatrix2());
                  this.matrix2.set(this.matrix).invert();
                  Vec3 var4 = var2.position();
                  float var5 = var1.getValue();
                  CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
                  this.render(var6, var3, var2, var4, var5);
               }
            }
         }
      }
   }

   private static void copyTexture(CommandEncoder var0, RenderTarget var1, RenderTarget var2) {
      int var3 = Math.min(var1.width, var2.width);
      int var4 = Math.min(var1.height, var2.height);
      var0.copyTextureToTexture(var1.getColorTexture(), var2.getColorTexture(), 0, 0, 0, 0, 0, var3, var4);
   }

   private static GpuBuffer ensureBuffer(GpuBuffer var0, String var1, int var2) {
      return var0 != null && !var0.isClosed() ? var0 : RenderSystem.getDevice().createBuffer(() -> var1, 136, var2);
   }

   private static void closeBuffer(GpuBuffer var0) {
      if (var0 != null && !var0.isClosed()) {
         var0.close();
      }
   }

   private void render(CommandEncoder var1, RenderTarget var2, Camera var3, Vec3 var4, float var5) {
      this.ensureTarget(var2.width, var2.height);
      copyTexture(var1, var2, this.textureTarget);
      float var6 = (float)(System.currentTimeMillis() % TEXT_15) / TEXT_16;
      float var7 = this.kachestvoVlagi.matchesOption(NIZKOE2) ? TEXT_17 : (this.kachestvoVlagi.matchesOption(VYSOKOE2) ? TEXT_18 : TEXT_19);
      float[] var8 = this.sampleSkyColor(var3, var5);
      float[] var9 = this.getSunVector(var3, var5);
      boolean var10 = mc.level.dimensionType().hasSkyLight();
      MemoryStack var11 = MemoryStack.stackPush();

      try {
         ByteBuffer var12 = Std140Builder.onStack(var11, 208)
            .putMat4f(this.matrix)
            .putMat4f(this.matrix2)
            .putVec4((float)var4.x, (float)var4.y, (float)var4.z, var6)
            .putVec4(var8[0], var8[1], var8[2], this.otrazhenie.getValue() / TEXT_20)
            .putVec4(var9[0], var9[1], var9[2], this.countVlagi.getValue() / TEXT_21)
            .putVec4(TEXT_22, var10 ? TEXT_23 : 0.0F, var7, TEXT_24)
            .putVec4(TEXT_25, 1.0F, 0.0F, 0.0F)
            .get();
         this.buffer = ensureBuffer(this.buffer, BEAUTIFUL_WET_WORLD2, 208);
         var1.writeToBuffer(this.buffer.slice(), var12);
      } catch (Throwable var17) {
         if (var11 != null) {
            try {
               var11.close();
            } catch (Throwable var15) {
               var17.addSuppressed(var15);
            }
         }

         throw var17;
      }

      if (var11 != null) {
         var11.close();
      }

      RenderPass var18 = var1.createRenderPass(() -> BEAUTIFUL_WET_WORLD3, var2.getColorTextureView(), Optional.empty());

      try {
         var18.setPipeline(this.pipeline);
         var18.setUniform(WETWORLD2, this.buffer);
         var18.bindTexture(SCENESAMPLER2, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var18.bindTexture(DEPTHSAMPLER2, var2.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var18.draw(3, 1, 0, 0);
      } catch (Throwable var16) {
         if (var18 != null) {
            try {
               var18.close();
            } catch (Throwable var14) {
               var16.addSuppressed(var14);
            }
         }

         throw var16;
      }

      if (var18 != null) {
         var18.close();
      }
   }

   private void ensureTarget(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(BEAUTIFUL_SCENE_BACKUP, var3, var4, false, GpuFormat.RGBA8_UNORM);
      } else {
         if (this.textureTarget.width != var3 || this.textureTarget.height != var4) {
            this.textureTarget.resize(var3, var4);
         }
      }
   }

   private float[] sampleSkyColor(Camera var1, float var2) {
      float[] var3 = this.values;
      var3[0] = TEXT_26;
      var3[1] = TEXT_27;
      var3[2] = TEXT_28;

      try {
         Object var4 = var1.attributeProbe().getValue(EnvironmentAttributes.SKY_COLOR, var2);
         if (var4 instanceof Integer var5) {
            var3[0] = (var5 >> 16 & 0xFF) / TEXT_29;
            var3[1] = (var5 >> 8 & 0xFF) / TEXT_30;
            var3[2] = (var5 & 0xFF) / TEXT_31;
         } else if (var4 instanceof Vector3f var6) {
            var3[0] = var6.x;
            var3[1] = var6.y;
            var3[2] = var6.z;
         } else if (var4 instanceof Vector4f var7) {
            var3[0] = var7.x;
            var3[1] = var7.y;
            var3[2] = var7.z;
         }
      } catch (Throwable var8) {
      }

      return var3;
   }

   public void flush() {
      this.stopSounds();
      this.destroyTarget();
      closeBuffer(this.buffer);
      this.buffer = null;
   }

   public Beautiful() {
      super(BEAUTIFUL, MOKRYE_POVERKHNOSTI_OTRAZHENIYA, Category.RENDER);
      this.mokryyWorld = new StringSetting(MOKRYY_WORLD);
      this.mokryePoverkhnosti = new CheckboxSetting(MOKRYE_POVERKHNOSTI, true);
      this.otrazhenie = new SliderSetting(OTRAZHENIE, TEXT_7, 0.0F, TEXT_8).setValue4(TEXT_9).visibleWhen(this.mokryePoverkhnosti::getValue);
      this.countVlagi = new SliderSetting(COUNT_VLAGI, TEXT_10, 0.0F, TEXT_11).setValue4(TEXT_12).visibleWhen(this.mokryePoverkhnosti::getValue);
      this.kachestvoVlagi = new MultiChoiceSetting(
            KACHESTVO_VLAGI, 1, new ModuleOption(NIZKOE), new ModuleOption(SREDNEE), new ModuleOption(VYSOKOE)
         )
         .visibleWhen(this.mokryePoverkhnosti::getValue);
      this.atmosfera = new StringSetting(ATMOSFERA);
      this.soundsDozhdya = new CheckboxSetting(SOUNDS_DOZHDYA, false);
      this.volumeDozhdya = new SliderSetting(VOLUME_DOZHDYA, TEXT_13, 0.0F, 1.0F).setValue4(TEXT_14).visibleWhen(this.soundsDozhdya::getValue);
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_BEAUTIFUL_WET)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(BEAUTIFUL_WET_WORLD))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(WETWORLD, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
      this.values = new float[3];
      this.values2 = new float[3];
      this.eventListener = this::onWorldRender;
      this.eventListener2 = var1 -> this.tickRainSound();
      this.beautifulSoundInstances = new Beautiful.BeautifulSoundInstance[positions.length];
      this.addSettings(this.mokryyWorld, this.mokryePoverkhnosti, this.otrazhenie, this.countVlagi, this.kachestvoVlagi, this.atmosfera, this.soundsDozhdya, this.volumeDozhdya);
   }

   @Override
   public void onDisable() {
      this.flush();
   }

   private void stopSounds() {
      for (int var1 = 0; var1 < this.beautifulSoundInstances.length; var1++) {
         if (this.beautifulSoundInstances[var1] != null) {
            this.beautifulSoundInstances[var1].finish();
            mc.getSoundManager().stop(this.beautifulSoundInstances[var1]);
            this.beautifulSoundInstances[var1] = null;
         }
      }

      this.count = 0;
   }

   private void destroyTarget() {
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }
   }

   private void tickRainSound() {
      if (this.isEnabled() && this.soundsDozhdya.getValue() && !(this.volumeDozhdya.getValue() <= 0.0F) && mc.level != null && mc.player != null) {
         if (!mc.isPaused()) {
            SoundManager var1 = mc.getSoundManager();
            if (this.count > 0) {
               this.count--;
            } else {
               for (int var2 = 0; var2 < this.beautifulSoundInstances.length; var2++) {
                  if (this.beautifulSoundInstances[var2] == null || !var1.isActive(this.beautifulSoundInstances[var2])) {
                     this.beautifulSoundInstances[var2] = new Beautiful.BeautifulSoundInstance(var2);
                     var1.play(this.beautifulSoundInstances[var2]);
                     this.count = 20;
                  }
               }
            }
         }
      } else {
         this.stopSounds();
      }
   }

   private final class BeautifulSoundInstance extends AbstractTickableSoundInstance {
      public final ClientLevel level = MinecraftAccess.mc.level;
      public final Vec3 position;
      public static final float TEXT_1 = 0.88F;
      public static final float TEXT_2 = 0.07F;
      public static final float TEXT_3 = 0.2F;
      public static final float TEXT_4 = 0.15F;
      public static final float TEXT_5 = 0.38F;

      public void finish() {
         this.stop();
      }

      public BeautifulSoundInstance(int var2) {
         super(SoundEvents.WEATHER_RAIN, SoundSource.MASTER, RandomSource.create());
         this.position = Beautiful.positions[var2];
         this.looping = true;
         this.delay = 0;
         this.relative = false;
         this.attenuation = Attenuation.LINEAR;
         this.pitch = TEXT_1 + var2 * TEXT_2;
         this.volume = 0.0F;
         this.updatePosition();
      }

      public void tick() {
         if (MinecraftAccess.mc.level == this.level
            && MinecraftAccess.mc.player != null
            && Beautiful.this.isEnabled()
            && Beautiful.this.soundsDozhdya.getValue()) {
            this.updatePosition();
            float var1 = MinecraftAccess.mc.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE ? 1.0F : TEXT_3;
            this.volume = Mth.lerp(TEXT_4, this.volume, Beautiful.this.volumeDozhdya.getValue() * TEXT_5 * var1);
         } else {
            this.stop();
         }
      }

      public void updatePosition() {
         Vec3 var1 = MinecraftAccess.mc.gameRenderer.mainCamera().position().add(this.position);
         this.x = var1.x;
         this.y = var1.y;
         this.z = var1.z;
      }

      public boolean canStartSilent() {
         return true;
      }
   }
}
