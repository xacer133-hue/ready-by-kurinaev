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
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CameraUpdateEvent;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class FogAtmosphere extends Module {
   private static final int TEXT_179 = 256;
   private static final int TEXT_210 = 320;
   private final MultiChoiceSetting modeRendera;
   private final CheckboxSetting onlyTuman;
   private final MultiChoiceSetting styleLegkoyAtmosfery;
   private final SliderSetting gustotaLegkogoTumana;
   private final SliderSetting heightLegkogoTumana;
   private final CheckboxSetting bystryeLuchi;
   private final SliderSetting yarkostBystrykhLuchey;
   private final CheckboxSetting zatenenieBystrykhLuchey;
   private final CheckboxSetting lunnayaDymka;
   private final SliderSetting myagkostLegkogoTumana;
   private final CheckboxSetting tsvetaKlientaDlya;
   private final ColorSetting kholodnyyOttenokLegkogo;
   private final ColorSetting teplyyOttenokLegkogo;
   private final MultiChoiceSetting palitra;
   private final SliderSetting nasyschennostAtmosfery;
   private final SliderSetting verkhnyayaBorderDymki;
   private final SliderSetting siyanieSolnechnykhLuchey;
   private final SliderSetting myagkost;
   private final ColorSetting ottenokLiniiRassveta;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final RenderPipeline pipeline5;
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private GpuBuffer buffer;
   private GpuBuffer buffer2;
   private ClientLevel level;
   private ClientLevel level2;
   private float value;
   private float value2;
   private float value3;
   private int count;
   private int count2;
   private final EventListener<CameraUpdateEvent> eventListener;
   private static final String FOGATMOSPHERE = "FogAtmosphere";
   private static final String NIZKIY_OBEMNYY_TUMAN = "Низкий объёмный туман и солнечные лучи";
   private static final String MODE_RENDERA = "Режим рендера";
   private static final String OPTIMIZED = "Optimized";
   private static final String POWERFUL = "Powerful";
   private static final String ONLY_TUMAN = "Только туман";
   private static final String STYLE_LEGKOY_ATMOSFERY = "Стиль лёгкой атмосферы";
   private static final String OBEMNYY_TUMAN = "Объёмный туман";
   private static final String NOCHNAYA_DYMKA = "Ночная дымка";
   private static final String GUSTOTA_LEGKOGO_TUMANA = "Густота лёгкого тумана";
   private static final float TEXT_310 = 0.05F;
   private static final float TEXT_410 = 1.5F;
   private static final float TEXT_5 = 0.05F;
   private static final String HEIGHT_LEGKOGO_TUMANA = "Высота лёгкого тумана";
   private static final float TEXT_6 = 14.0F;
   private static final float TEXT_7 = 64.0F;
   private static final String BYSTRYE_LUCHI = "Быстрые лучи";
   private static final String YARKOST_BYSTRYKH_LUCHEY = "Яркость быстрых лучей";
   private static final float TEXT_8 = 0.05F;
   private static final float TEXT_9 = 0.05F;
   private static final String ZATENENIE_BYSTRYKH_LUCHEY = "Затенение быстрых лучей";
   private static final String LUNNAYA_DYMKA = "Лунная дымка";
   private static final String MYAGKOST_LEGKOGO_TUMANA = "Мягкость лёгкого тумана";
   private static final float TEXT_10 = 0.7F;
   private static final float TEXT_11 = 0.1F;
   private static final float TEXT_12 = 1.5F;
   private static final float TEXT_13 = 0.05F;
   private static final String TSVETA_KLIENTA_DLYA = "Цвета клиента для лёгкого тумана";
   private static final String KHOLODNYY_OTTENOK_LEGKOGO = "Холодный оттенок лёгкого тумана";
   private static final int TEXT_14 = -4275002;
   private static final String TEPLYY_OTTENOK_LEGKOGO = "Тёплый оттенок лёгкого тумана";
   private static final String PALITRA = "Палитра";
   private static final String RASSVET = "Рассвет";
   private static final String SUMERKI = "Сумерки";
   private static final String COLOR_KLIENTA = "Цвет клиента";
   private static final String NASYSCHENNOST_ATMOSFERY = "Насыщенность атмосферы";
   private static final float TEXT_15 = 0.35F;
   private static final float TEXT_16 = 0.05F;
   private static final float TEXT_17 = 0.8F;
   private static final float TEXT_18 = 0.01F;
   private static final String VERKHNYAYA_BORDER_DYMKI = "Верхняя граница дымки";
   private static final float TEXT_19 = 76.0F;
   private static final float TEXT_20 = 60.0F;
   private static final float TEXT_21 = 120.0F;
   private static final String SIYANIE_SOLNECHNYKH_LUCHEY = "Сияние солнечных лучей";
   private static final float TEXT_22 = 0.75F;
   private static final float TEXT_23 = 0.01F;
   private static final String MYAGKOST = "Мягкость";
   private static final float TEXT_24 = 0.6F;
   private static final float TEXT_25 = 0.01F;
   private static final String OTTENOK_LINII_RASSVETA = "Оттенок линии рассвета";
   private static final String DIMASIK_FOG_ATMOSPHERE = "dimasik/fog_atmosphere";
   private static final String FOG_ATMOSPHERE = "fog_atmosphere";
   private static final String FOG_ATMOSPHERE2 = "fog_atmosphere";
   private static final String FOGATMOSPHERE2 = "FogAtmosphere";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String DIMASIK_FOG_ATMOSPHERE2 = "dimasik/fog_atmosphere_composite";
   private static final String FOG_ATMOSPHERE3 = "fog_atmosphere";
   private static final String FOG_ATMOSPHERE_COMPOSITE = "fog_atmosphere_composite";
   private static final String FOGATMOSPHERE3 = "FogAtmosphere";
   private static final String FOGSAMPLER = "FogSampler";
   private static final String DIMASIK_FOG_ATMOSPHERE3 = "dimasik/fog_atmosphere_light";
   private static final String FOG_ATMOSPHERE4 = "fog_atmosphere";
   private static final String FOG_ATMOSPHERE_LIGHT = "fog_atmosphere_light";
   private static final String FOGATMOSPHERE4 = "FogAtmosphere";
   private static final String FOGSAMPLER2 = "FogSampler";
   private static final String DIMASIK_FOG_ATMOSPHERE4 = "dimasik/fog_atmosphere_powerful";
   private static final String FOG_ATMOSPHERE5 = "fog_atmosphere";
   private static final String FOG_ATMOSPHERE_POWERFUL = "fog_atmosphere_powerful";
   private static final String POWERFULATMOSPHERE = "PowerfulAtmosphere";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String DIMASIK_FOG_ATMOSPHERE5 = "dimasik/fog_atmosphere_powerful_fog_only";
   private static final String FOG_ATMOSPHERE6 = "fog_atmosphere";
   private static final String FOG_ATMOSPHERE_POWERFUL2 = "fog_atmosphere_powerful_fog_only";
   private static final String POWERFULATMOSPHERE2 = "PowerfulAtmosphere";
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DEPTHSAMPLER3 = "DepthSampler";
   private static final int count3 = Integer.MIN_VALUE;
   private static final int count4 = Integer.MIN_VALUE;
   private static final String POWERFUL2 = "Powerful";
   private static final float TEXT_26 = 96.0F;
   private static final float TEXT_27 = 0.075F;
   private static final double TEXT_28 = 96.0;
   private static final float TEXT_29 = 0.12F;
   private static final float value4 = (float) (Math.PI / 180.0);
   private static final float TEXT_30 = -0.08F;
   private static final float TEXT_31 = 0.2F;
   private static final float TEXT_32 = -0.08F;
   private static final float TEXT_33 = 0.2F;
   private static final float TEXT_34 = 0.75F;
   private static final float TEXT_35 = 0.5F;
   private static final float TEXT_36 = 0.5F;
   private static final float value5 = 1.0E-4F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 0.5F;
   private static final float TEXT_41 = 0.5F;
   private static final double TEXT_42 = 2.0;
   private static final float TEXT_43 = 0.5F;
   private static final double TEXT_44 = 2.0;
   private static final float TEXT_45 = 0.015F;
   private static final float TEXT_46 = 0.12F;
   private static final float TEXT_47 = 0.68F;
   private static final float TEXT_48 = 1.55F;
   private static final long TEXT_49 = 240000L;
   private static final float TEXT_50 = 20.0F;
   private static final float TEXT_51 = -1.0F;
   private static final float TEXT_52 = 16.0F;
   private static final String DEPTHSAMPLER4 = "DepthSampler";
   private static final String FOGATMOSPHERE5 = "FogAtmosphere";
   private static final String FOGATMOSPHERE6 = "FogAtmosphere";
   private static final String FOGSAMPLER3 = "FogSampler";
   private static final String FOGATMOSPHERE7 = "FogAtmosphere";
   private static final String FOGSAMPLER4 = "FogSampler";
   private static final float value6 = (float) (Math.PI / 180.0);
   private static final String SUMERKI2 = "Сумерки";
   private static final float TEXT_53 = -0.045F;
   private static final String COLOR_KLIENTA2 = "Цвет клиента";
   private static final float TEXT_54 = 0.13F;
   private static final float TEXT_55 = 0.11F;
   private static final float TEXT_56 = -1.0F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 0.5F;
   private static final float TEXT_59 = 4.0F;
   private static final float value7 = 1.0E-4F;
   private static final float TEXT_60 = 1000.0F;
   private static final float TEXT_61 = 1000.0F;
   private static final float TEXT_62 = 1000.0F;
   private static final float value8 = 1.0E-4F;
   private static final float TEXT_63 = 0.5F;
   private static final float TEXT_64 = 0.5F;
   private static final float TEXT_65 = 0.5F;
   private static final float TEXT_66 = 0.5F;
   private static final float TEXT_67 = 18.0F;
   private static final long TEXT_68 = 100000L;
   private static final float TEXT_69 = 0.05F;
   private static final float TEXT_70 = 16.0F;
   private static final String POWERFULATMOSPHERE3 = "PowerfulAtmosphere";
   private static final String SCENESAMPLER3 = "SceneSampler";
   private static final String DEPTHSAMPLER5 = "DepthSampler";
   private static final String SUMERKI3 = "Сумерки";
   private static final float TEXT_71 = 0.135F;
   private static final float TEXT_72 = 0.125F;
   private static final float TEXT_73 = 0.3F;
   private static final float TEXT_74 = 0.89F;
   private static final float TEXT_75 = 0.46F;
   private static final float TEXT_76 = 0.55F;
   private static final float TEXT_77 = 0.38F;
   private static final float TEXT_78 = 0.35F;
   private static final float TEXT_79 = 0.56F;
   private static final float TEXT_80 = 0.8F;
   private static final float TEXT_81 = 0.52F;
   private static final float TEXT_82 = 0.62F;
   private static final float TEXT_83 = 0.47F;
   private static final float TEXT_84 = 0.44F;
   private static final float TEXT_85 = 0.64F;
   private static final float TEXT_86 = 0.92F;
   private static final float TEXT_87 = 0.56F;
   private static final float TEXT_88 = 0.72F;
   private static final String COLOR_KLIENTA3 = "Цвет клиента";
   private static final float TEXT_89 = 255.0F;
   private static final float TEXT_90 = 255.0F;
   private static final float TEXT_91 = 255.0F;
   private static final String COLOR_KLIENTA4 = "Цвет клиента";
   private static final float TEXT_92 = 0.085F;
   private static final float TEXT_93 = 0.1F;
   private static final float TEXT_94 = 0.2F;
   private static final float TEXT_95 = 0.3F;
   private static final float TEXT_96 = 0.93F;
   private static final float TEXT_97 = 0.82F;
   private static final float TEXT_98 = 0.35F;
   private static final float TEXT_99 = 0.52F;
   private static final float TEXT_100 = 0.58F;
   private static final float TEXT_101 = 0.74F;
   private static final float TEXT_102 = 0.28F;
   private static final float TEXT_103 = 0.97F;
   private static final float TEXT_104 = 0.93F;
   private static final float TEXT_105 = 0.88F;
   private static final float TEXT_106 = 0.45F;
   private static final float TEXT_107 = 0.58F;
   private static final float TEXT_108 = 0.63F;
   private static final float TEXT_109 = 0.76F;
   private static final float TEXT_110 = 0.35F;
   private static final float TEXT_111 = 0.96F;
   private static final float TEXT_112 = 0.88F;
   private static final float TEXT_113 = 0.3F;
   private static final float TEXT_114 = 0.16F;
   private static final float TEXT_115 = 0.19F;
   private static final float TEXT_116 = 0.38F;
   private static final float TEXT_117 = 0.14F;
   private static final float TEXT_118 = 1.12F;
   private static final float TEXT_119 = 0.88F;
   private static final float TEXT_120 = 0.62F;
   private static final float TEXT_121 = 0.56F;
   private static final float TEXT_122 = 0.62F;
   private static final float TEXT_123 = 0.8F;
   private static final float TEXT_124 = 0.95F;
   private static final float TEXT_125 = 0.55F;
   private static final float TEXT_126 = 0.63F;
   private static final float TEXT_127 = 0.42F;
   private static final float TEXT_128 = 0.6F;
   private static final float TEXT_129 = 0.67F;
   private static final float TEXT_130 = 0.82F;
   private static final float TEXT_131 = 1.08F;
   private static final float TEXT_132 = 0.94F;
   private static final float TEXT_133 = 0.72F;
   private static final float TEXT_134 = 0.41222146F;
   private static final float TEXT_135 = 0.53633255F;
   private static final float TEXT_136 = 0.051445995F;
   private static final float TEXT_137 = 0.2119035F;
   private static final float TEXT_138 = 0.6806995F;
   private static final float TEXT_139 = 0.10739696F;
   private static final float TEXT_140 = 0.08830246F;
   private static final float TEXT_141 = 0.28171885F;
   private static final float TEXT_142 = 0.6299787F;
   private static final float TEXT_143 = 0.41222146F;
   private static final float TEXT_144 = 0.53633255F;
   private static final float TEXT_145 = 0.051445995F;
   private static final float TEXT_146 = 0.2119035F;
   private static final float TEXT_147 = 0.6806995F;
   private static final float TEXT_148 = 0.10739696F;
   private static final float TEXT_149 = 0.08830246F;
   private static final float TEXT_150 = 0.28171885F;
   private static final float TEXT_151 = 0.6299787F;
   private static final float TEXT_152 = 4.0767417F;
   private static final float TEXT_153 = 3.3077116F;
   private static final float TEXT_154 = 0.23096994F;
   private static final float TEXT_155 = -1.268438F;
   private static final float TEXT_156 = 2.6097574F;
   private static final float TEXT_157 = 0.34131938F;
   private static final float TEXT_158 = -0.0041960864F;
   private static final float TEXT_159 = 0.7034186F;
   private static final float TEXT_160 = 1.7076147F;
   private static final float TEXT_161 = 0.04045F;
   private static final float TEXT_162 = 12.92F;
   private static final float TEXT_163 = 0.055F;
   private static final float TEXT_164 = 1.055F;
   private static final double TEXT_165 = 2.4;
   private static final float TEXT_166 = 0.0031308F;
   private static final float TEXT_167 = 12.92F;
   private static final double TEXT_168 = 1.055;
   private static final double TEXT_169 = 0.4166666666666667;
   private static final double TEXT_170 = 0.055;
   private static final float TEXT_171 = 8.0F;
   private static final float TEXT_172 = 0.85F;
   private static final float TEXT_173 = 4.0F;
   private static final float value9 = 1.0E7F;
   private static final float value10 = 1.0E7F;
   private static final String FOGATMOSPHERE_LAYER = "FogAtmosphere layer";
   private static final String FOGATMOSPHERE_POWERFUL_SCENE = "FogAtmosphere powerful scene";
   private static final long TEXT_174 = 256L;
   private static final long TEXT_175 = 320L;
   private static final double TEXT_176 = 8192.0;
   private static final double TEXT_177 = 8192.0;
   private static final float TEXT_178 = 3.0F;
   private static final String NOCHNAYA_DYMKA2 = "Ночная дымка";
   private static final int count5 = Integer.MIN_VALUE;
   private static final int count6 = Integer.MIN_VALUE;
   private static final String FOGATMOSPHERE_POWERFUL_UNIFORMS = "FogAtmosphere powerful uniforms";
   private static final String FOGATMOSPHERE_UNIFORMS = "FogAtmosphere uniforms";
   private static final String FOGATMOSPHERE_POWERFUL = "FogAtmosphere powerful";
   private static final String FOGATMOSPHERE_LIGHT = "FogAtmosphere light";
   private static final String FOGATMOSPHERE_COMPOSITE = "FogAtmosphere composite";
   private static final String FOGATMOSPHERE_LAYER2 = "FogAtmosphere layer";
   private static final String POWERFUL3 = "Powerful";
   private static final String RASSVET2 = "Рассвет";
   private static final String POWERFUL4 = "Powerful";
   private static final String POWERFUL5 = "Powerful";
   private static final String POWERFUL6 = "Powerful";
   private static final String POWERFUL7 = "Powerful";
   private static final String POWERFUL8 = "Powerful";
   private static final String OPTIMIZED2 = "Optimized";
   private static final String OPTIMIZED3 = "Optimized";
   private static final String OPTIMIZED4 = "Optimized";
   private static final String OPTIMIZED5 = "Optimized";
   private static final String OPTIMIZED6 = "Optimized";
   private static final String OPTIMIZED7 = "Optimized";
   private static final String OPTIMIZED8 = "Optimized";
   private static final String OPTIMIZED9 = "Optimized";
   private static final String OPTIMIZED10 = "Optimized";
   private static final String OPTIMIZED11 = "Optimized";
   private static final String OPTIMIZED12 = "Optimized";

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(FOGATMOSPHERE_LAYER, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }

   private float getFogHeight(Vec3 var1) {
      int var2 = Mth.floor(mc.player.getX());
      int var3 = Mth.floor(mc.player.getZ());
      if (mc.player.onGround()) {
         this.level2 = mc.level;
         this.count = var2;
         this.count2 = var3;
         this.value3 = (float)mc.player.getY();
         return this.value3;
      }

      float var4 = (float)mc.player.getY() - Math.max(TEXT_171, this.heightLegkogoTumana.getValue() * TEXT_172);
      if (this.level2 == mc.level && Math.abs(this.count - var2) <= 8 && Math.abs(this.count2 - var3) <= 8 && Float.isFinite(this.value3)) {
         return Math.max(this.value3, var4);
      }

      this.level2 = mc.level;
      this.count = var2;
      this.count2 = var3;
      float var5 = Float.NEGATIVE_INFINITY;
      float var6 = (float)var1.y + TEXT_173;

      for (int var7 = -4; var7 <= 4; var7 += 4) {
         for (int var8 = -4; var8 <= 4; var8 += 4) {
            float var9 = mc.level.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, var2 + var7, var3 + var8);
            if (var9 <= var6) {
               var5 = Math.max(var5, var9);
            }
         }
      }

      this.value3 = Float.isFinite(var5) ? var5 : var4;
      return Math.max(this.value3, var4);
   }

   @Override
   public void onDisable() {
      this.level = null;
      this.level2 = null;
      this.value = Float.NaN;
      this.value2 = Float.NaN;
      this.value3 = Float.NaN;
      this.count = count5;
      this.count2 = count6;
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
         this.textureTarget2 = null;
      }

      if (this.buffer != null) {
         this.buffer.close();
         this.buffer = null;
      }

      if (this.buffer2 != null) {
         this.buffer2.close();
         this.buffer2 = null;
      }
   }

   private static void setVector3(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1] = var2;
      var0[var1 + 1] = var3;
      var0[var1 + 2] = var4;
   }

   private float getNightSmoke() {
      return this.styleLegkoyAtmosfery.matchesOption(NOCHNAYA_DYMKA2) ? 1.0F : 0.0F;
   }

   private boolean shouldRender() {
      return this.isEnabled()
         && mc.level != null
         && mc.player != null
         && mc.gameRenderer != null
         && mc.gameRenderer.mainCamera() != null
         && mc.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   private void ensureBuffer() {
      if (this.buffer2 == null || this.buffer2.isClosed()) {
         this.buffer2 = RenderSystem.getDevice().createBuffer(() -> FOGATMOSPHERE_POWERFUL_UNIFORMS, 136, TEXT_175);
      }
   }

   private void render(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
      if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
         int var5 = Math.max(1, var4.width);
         int var6 = Math.max(1, var4.height);
         this.ensureTarget(var5, var6);
         this.ensureBuffer();
         float var7 = var3.getGameTimeDeltaPartialTick(false);
         Vec3 var8 = mc.gameRenderer.mainCamera().position();
         float var9 = (Float)mc.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, var7) * value6;
         float var10 = -Mth.sin(var9);
         float var11 = this.palitra.matchesOption(SUMERKI2) ? TEXT_53 : (this.palitra.matchesOption(COLOR_KLIENTA2) ? TEXT_54 : TEXT_55);
         float var12 = var10 >= 0.0F ? 1.0F : TEXT_56;
         float var13 = var12 * Mth.cos(var11);
         float var14 = Mth.sin(var11);
         Vector4f var15 = new Vector4f(var13, var14, 0.0F, 0.0F);
         new Matrix4f(var2).transform(var15);
         float var16 = TEXT_57;
         float var17 = TEXT_58;
         float var18 = Mth.clamp(-var15.z * TEXT_59, 0.0F, 1.0F);
         if (-var15.z > value7) {
            Vector4f var19 = new Vector4f(var15.x * TEXT_60, var15.y * TEXT_61, var15.z * TEXT_62, 1.0F);
            new Matrix4f(var1).transform(var19);
            if (var19.w > value8) {
               var16 = var19.x / var19.w * TEXT_63 + TEXT_64;
               var17 = var19.y / var19.w * TEXT_65 + TEXT_66;
            }
         }

         float[] var34 = this.getPalette();
         float var20 = this.verkhnyayaBorderDymki.getValue();
         float var21 = var20 - TEXT_67;
         float var22 = ((float)(mc.level.getGameTime() % TEXT_68) + var7) * TEXT_69;
         float var23 = mc.options.getEffectiveRenderDistance() * TEXT_70;
         Matrix4f var24 = new Matrix4f(var1).invert();
         Matrix4f var25 = new Matrix4f(var2).invert();
         var25.m30((float)var8.x);
         var25.m31((float)var8.y);
         var25.m32((float)var8.z);
         CommandEncoder var26 = RenderSystem.getDevice().createCommandEncoder();
         var26.copyTextureToTexture(var4.getColorTexture(), this.textureTarget2.getColorTexture(), 0, 0, 0, 0, 0, var5, var6);
         MemoryStack var27 = MemoryStack.stackPush();

         try {
            ByteBuffer var28 = Std140Builder.onStack(var27, 320)
               .putMat4f(var24)
               .putMat4f(var25)
               .putVec4((float)var8.x, (float)var8.y, (float)var8.z, 0.0F)
               .putVec4(var13, var14, 0.0F, 0.0F)
               .putVec4(var16, var17, var18, 0.0F)
               .putVec4(this.nasyschennostAtmosfery.getValue(), var21, var20, var23)
               .putVec4(var5, var6, var22, this.myagkost.getValue())
               .putVec4(this.siyanieSolnechnykhLuchey.getValue(), 0.0F, 0.0F, 0.0F)
               .putVec4(var34[0], var34[1], var34[2], 1.0F)
               .putVec4(var34[3], var34[4], var34[5], 1.0F)
               .putVec4(var34[6], var34[7], var34[8], 1.0F)
               .putVec4(var34[9], var34[10], var34[11], 1.0F)
               .putVec4(var34[12], var34[13], var34[14], 1.0F)
               .putVec4(var34[15], var34[16], var34[17], 1.0F)
               .get();
            var26.writeToBuffer(this.buffer2.slice(), var28);
         } catch (Throwable var33) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var31) {
                  var33.addSuppressed(var31);
               }
            }

            throw var33;
         }

         if (var27 != null) {
            var27.close();
         }

         RenderPass var35 = var26.createRenderPass(() -> FOGATMOSPHERE_POWERFUL, var4.getColorTextureView(), Optional.empty());

         try {
            var35.setPipeline(this.onlyTuman.getValue() ? this.pipeline5 : this.pipeline4);
            var35.setUniform(POWERFULATMOSPHERE3, this.buffer2);
            var35.bindTexture(SCENESAMPLER3, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var35.bindTexture(DEPTHSAMPLER5, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var35.draw(3, 1, 0, 0);
         } catch (Throwable var32) {
            if (var35 != null) {
               try {
                  var35.close();
               } catch (Throwable var30) {
                  var32.addSuppressed(var30);
               }
            }

            throw var32;
         }

         if (var35 != null) {
            var35.close();
         }
      }
   }

   private void ensureBuffer2() {
      if (this.buffer == null || this.buffer.isClosed()) {
         this.buffer = RenderSystem.getDevice().createBuffer(() -> FOGATMOSPHERE_UNIFORMS, 136, TEXT_174);
      }
   }

   private void ensureTarget(int var1, int var2) {
      if (this.textureTarget2 == null) {
         this.textureTarget2 = new TextureTarget(FOGATMOSPHERE_POWERFUL_SCENE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget2.width != var1 || this.textureTarget2.height != var2) {
         this.textureTarget2.resize(var1, var2);
      }
   }

   private void onCameraUpdate(CameraUpdateEvent var1) {
      if (var1.getCamera() != null && var1.getCamera().getFluidInCamera() == FogType.NONE) {
         var1.set(value9, value10);
      }
   }

   private static float clamp01(float var0) {
      return Mth.clamp(var0, 0.0F, 1.0F);
   }

   public void renderFog(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (this.shouldRender() && var1 != null && var2 != null && var3 != null) {
         if (this.modeRendera.matchesOption(POWERFUL2)) {
            this.render(var1, var2, var3);
         } else {
            RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
            if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
               int var5 = Math.max(1, var4.width);
               int var6 = Math.max(1, var4.height);
               this.resizeTarget(Math.max(1, (var5 + 1) / 2), Math.max(1, (var6 + 1) / 2));
               this.ensureBuffer2();
               float var7 = var3.getGameTimeDeltaPartialTick(false);
               Vec3 var8 = mc.gameRenderer.mainCamera().position();
               float var9 = this.getFogHeight(var8);
               if (mc.player.onGround()) {
                  this.level = mc.level;
                  this.value = var9;
               } else if (this.level == mc.level && Float.isFinite(this.value) && !(Math.abs(var9 - this.value) > TEXT_26)) {
                  this.value = Mth.lerp(TEXT_27, this.value, var9);
               } else {
                  this.level = mc.level;
                  this.value = var9;
               }

               if (Float.isFinite(this.value2) && !(Math.abs(var8.y - this.value2) > TEXT_28)) {
                  this.value2 = Mth.lerp(TEXT_29, this.value2, (float)var8.y);
               } else {
                  this.value2 = (float)var8.y;
               }

               float var10 = (Float)mc.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, var7) * value4;
               float var11 = -Mth.sin(var10);
               float var12 = Mth.cos(var10);
               float var13 = smoothStep(TEXT_30, TEXT_31, var12);
               float var14 = this.lunnayaDymka.getValue() ? smoothStep(TEXT_32, TEXT_33, -var12) * TEXT_34 : 0.0F;
               boolean var15 = var13 >= var14;
               float var16 = var15 ? var11 : -var11;
               float var17 = var15 ? var12 : -var12;
               float var18 = var15 ? var13 : var14;
               boolean var19 = !this.onlyTuman.getValue();
               Vector4f var20 = new Vector4f(var16, var17, 0.0F, 0.0F);
               new Matrix4f(var2).transform(var20);
               new Matrix4f(var1).transform(var20);
               float var21 = TEXT_35;
               float var22 = TEXT_36;
               float var23 = 0.0F;
               if (var20.w > value5) {
                  var21 = var20.x / var20.w * TEXT_37 + TEXT_38;
                  var22 = var20.y / var20.w * TEXT_39 + TEXT_40;
                  float var24 = (float)var5 / var6;
                  float var25 = (float)Math.sqrt(Math.pow((var21 - TEXT_41) * var24, TEXT_42) + Math.pow(var22 - TEXT_43, TEXT_44));
                  float var26 = smoothStep(TEXT_45, TEXT_46, var20.w);
                  var23 = var18 * var26 * (1.0F - smoothStep(TEXT_47, TEXT_48, var25));
               }

               float var43 = ((float)(mc.level.getGameTime() % TEXT_49) + var7) / TEXT_50;
               Vector4f var44 = ColorHelper.toVector4f(
                  this.tsvetaKlientaDlya.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.kholodnyyOttenokLegkogo.getValue()
               );
               Vector4f var45 = ColorHelper.toVector4f(
                  this.tsvetaKlientaDlya.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.teplyyOttenokLegkogo.getValue()
               );
               Matrix4f var27 = new Matrix4f(var1).invert();
               Matrix4f var28 = new Matrix4f(var2).invert();
               CommandEncoder var29 = RenderSystem.getDevice().createCommandEncoder();
               MemoryStack var30 = MemoryStack.stackPush();

               try {
                  ByteBuffer var31 = Std140Builder.onStack(var30, 256)
                     .putMat4f(var27)
                     .putMat4f(var28)
                     .putVec4(wrapTime(var8.x), this.value2, wrapTime(var8.z), this.value)
                     .putVec4(var16, var17, 0.0F, var18)
                     .putVec4(var21, var22, var23, !var19 ? TEXT_51 : (this.bystryeLuchi.getValue() && this.zatenenieBystrykhLuchey.getValue() ? 1.0F : 0.0F))
                     .putVec4(var13, var14, this.getNightSmoke(), var15 ? 1.0F : 0.0F)
                     .putVec4(
                        this.gustotaLegkogoTumana.getValue(), this.heightLegkogoTumana.getValue(), this.myagkostLegkogoTumana.getValue(), var19 && this.bystryeLuchi.getValue() ? this.yarkostBystrykhLuchey.getValue() : 0.0F
                     )
                     .putVec4(var5, var6, var43, mc.options.getEffectiveRenderDistance() * TEXT_52)
                     .putVec4(var44.x, var44.y, var44.z, 1.0F)
                     .putVec4(var45.x, var45.y, var45.z, 1.0F)
                     .get();
                  var29.writeToBuffer(this.buffer.slice(), var31);
                  RenderPass var32 = var29.createRenderPass(() -> FOGATMOSPHERE_LAYER2, this.textureTarget.getColorTextureView(), Optional.empty());

                  try {
                     var32.setPipeline(this.pipeline);
                     var32.bindTexture(DEPTHSAMPLER4, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var32.setUniform(FOGATMOSPHERE5, this.buffer);
                     var32.draw(3, 1, 0, 0);
                  } catch (Throwable var41) {
                     if (var32 != null) {
                        try {
                           var32.close();
                        } catch (Throwable var38) {
                           var41.addSuppressed(var38);
                        }
                     }

                     throw var41;
                  }

                  if (var32 != null) {
                     var32.close();
                  }
               } catch (Throwable var42) {
                  if (var30 != null) {
                     try {
                        var30.close();
                     } catch (Throwable var37) {
                        var42.addSuppressed(var37);
                     }
                  }

                  throw var42;
               }

               if (var30 != null) {
                  var30.close();
               }

               RenderPass var46 = var29.createRenderPass(() -> FOGATMOSPHERE_COMPOSITE, var4.getColorTextureView(), Optional.empty());

               try {
                  var46.setPipeline(this.pipeline2);
                  var46.setUniform(FOGATMOSPHERE6, this.buffer);
                  var46.bindTexture(FOGSAMPLER3, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var46.draw(3, 1, 0, 0);
               } catch (Throwable var40) {
                  if (var46 != null) {
                     try {
                        var46.close();
                     } catch (Throwable var36) {
                        var40.addSuppressed(var36);
                     }
                  }

                  throw var40;
               }

               if (var46 != null) {
                  var46.close();
               }

               if (var19 && this.bystryeLuchi.getValue()) {
                  RenderPass var47 = var29.createRenderPass(() -> FOGATMOSPHERE_LIGHT, var4.getColorTextureView(), Optional.empty());

                  try {
                     var47.setPipeline(this.pipeline3);
                     var47.setUniform(FOGATMOSPHERE7, this.buffer);
                     var47.bindTexture(FOGSAMPLER4, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var47.draw(3, 1, 0, 0);
                  } catch (Throwable var39) {
                     if (var47 != null) {
                        try {
                           var47.close();
                        } catch (Throwable var35) {
                           var39.addSuppressed(var35);
                        }
                     }

                     throw var39;
                  }

                  if (var47 != null) {
                     var47.close();
                  }
               }
            }
         }
      }
   }

   private static float wrapTime(double var0) {
      double var2 = var0 % TEXT_176;
      return (float)(var2 < 0.0 ? var2 + TEXT_177 : var2);
   }

   private static void computeFogColors(float[] var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (float)Math.cbrt(TEXT_134 * computeFogFactor(var2) + TEXT_135 * computeFogFactor(var3) + TEXT_136 * computeFogFactor(var4));
      float var10 = (float)Math.cbrt(TEXT_137 * computeFogFactor(var2) + TEXT_138 * computeFogFactor(var3) + TEXT_139 * computeFogFactor(var4));
      float var11 = (float)Math.cbrt(TEXT_140 * computeFogFactor(var2) + TEXT_141 * computeFogFactor(var3) + TEXT_142 * computeFogFactor(var4));
      float var12 = (float)Math.cbrt(TEXT_143 * computeFogFactor(var5) + TEXT_144 * computeFogFactor(var6) + TEXT_145 * computeFogFactor(var7));
      float var13 = (float)Math.cbrt(TEXT_146 * computeFogFactor(var5) + TEXT_147 * computeFogFactor(var6) + TEXT_148 * computeFogFactor(var7));
      float var14 = (float)Math.cbrt(TEXT_149 * computeFogFactor(var5) + TEXT_150 * computeFogFactor(var6) + TEXT_151 * computeFogFactor(var7));
      float var15 = Mth.lerp(clamp01(var8), var9, var12);
      float var16 = Mth.lerp(clamp01(var8), var10, var13);
      float var17 = Mth.lerp(clamp01(var8), var11, var14);
      float var18 = var15 * var15 * var15;
      float var19 = var16 * var16 * var16;
      float var20 = var17 * var17 * var17;
      var0[var1] = applyFogCurve(TEXT_152 * var18 - TEXT_153 * var19 + TEXT_154 * var20);
      var0[var1 + 1] = applyFogCurve(TEXT_155 * var18 + TEXT_156 * var19 - TEXT_157 * var20);
      var0[var1 + 2] = applyFogCurve(TEXT_158 * var18 - TEXT_159 * var19 + TEXT_160 * var20);
   }

   public FogAtmosphere() {
      super(FOGATMOSPHERE, NIZKIY_OBEMNYY_TUMAN, Category.RENDER);
      this.modeRendera = new MultiChoiceSetting(MODE_RENDERA, new ModuleOption(OPTIMIZED), new ModuleOption(POWERFUL));
      this.onlyTuman = new CheckboxSetting(ONLY_TUMAN, false);
      this.styleLegkoyAtmosfery = new MultiChoiceSetting(STYLE_LEGKOY_ATMOSFERY, new ModuleOption(OBEMNYY_TUMAN), new ModuleOption(NOCHNAYA_DYMKA))
         .visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED12));
      this.gustotaLegkogoTumana = new SliderSetting(GUSTOTA_LEGKOGO_TUMANA, 1.0F, TEXT_310, TEXT_410).setValue4(TEXT_5).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED11));
      this.heightLegkogoTumana = new SliderSetting(HEIGHT_LEGKOGO_TUMANA, TEXT_6, 2.0F, TEXT_7).setValue4(1.0F).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED10));
      this.bystryeLuchi = new CheckboxSetting(BYSTRYE_LUCHI, true).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED9) && !this.onlyTuman.getValue());
      this.yarkostBystrykhLuchey = new SliderSetting(YARKOST_BYSTRYKH_LUCHEY, 1.0F, TEXT_8, 2.0F)
         .setValue4(TEXT_9)
         .visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED8) && !this.onlyTuman.getValue() && this.bystryeLuchi.getValue());
      this.zatenenieBystrykhLuchey = new CheckboxSetting(ZATENENIE_BYSTRYKH_LUCHEY, true).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED7) && !this.onlyTuman.getValue() && this.bystryeLuchi.getValue());
      this.lunnayaDymka = new CheckboxSetting(LUNNAYA_DYMKA, true).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED6));
      this.myagkostLegkogoTumana = new SliderSetting(MYAGKOST_LEGKOGO_TUMANA, TEXT_10, TEXT_11, TEXT_12).setValue4(TEXT_13).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED5));
      this.tsvetaKlientaDlya = new CheckboxSetting(TSVETA_KLIENTA_DLYA, true).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED4));
      this.kholodnyyOttenokLegkogo = new ColorSetting(KHOLODNYY_OTTENOK_LEGKOGO, false, TEXT_14).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED3) && !this.tsvetaKlientaDlya.getValue());
      this.teplyyOttenokLegkogo = new ColorSetting(TEPLYY_OTTENOK_LEGKOGO, false, -21126).visibleWhen(() -> this.modeRendera.matchesOption(OPTIMIZED2) && !this.tsvetaKlientaDlya.getValue());
      this.palitra = new MultiChoiceSetting(
            PALITRA, new ModuleOption(RASSVET), new ModuleOption(SUMERKI), new ModuleOption(COLOR_KLIENTA)
         )
         .visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL8));
      this.nasyschennostAtmosfery = new SliderSetting(NASYSCHENNOST_ATMOSFERY, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL7));
      this.verkhnyayaBorderDymki = new SliderSetting(VERKHNYAYA_BORDER_DYMKI, TEXT_19, TEXT_20, TEXT_21).setValue4(1.0F).visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL6));
      this.siyanieSolnechnykhLuchey = new SliderSetting(SIYANIE_SOLNECHNYKH_LUCHEY, TEXT_22, 0.0F, 1.0F).setValue4(TEXT_23).visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL5) && !this.onlyTuman.getValue());
      this.myagkost = new SliderSetting(MYAGKOST, TEXT_24, 0.0F, 1.0F).setValue4(TEXT_25).visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL4) && !this.onlyTuman.getValue());
      this.ottenokLiniiRassveta = new ColorSetting(OTTENOK_LINII_RASSVETA, false, -21126).visibleWhen(() -> this.modeRendera.matchesOption(POWERFUL3) && this.palitra.matchesOption(RASSVET2));
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_FOG_ATMOSPHERE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(FOGATMOSPHERE2, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_FOG_ATMOSPHERE2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE_COMPOSITE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(FOGATMOSPHERE3, UniformType.UNIFORM_BUFFER)
         .withSampler(FOGSAMPLER)
         .build2();
      this.pipeline3 = PipelineBuilder.create()
         .withLocation(DIMASIK_FOG_ATMOSPHERE3)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE4))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE_LIGHT))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(FOGATMOSPHERE4, UniformType.UNIFORM_BUFFER)
         .withSampler(FOGSAMPLER2)
         .build2();
      this.pipeline4 = PipelineBuilder.create()
         .withLocation(DIMASIK_FOG_ATMOSPHERE4)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE5))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE_POWERFUL))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(POWERFULATMOSPHERE, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withSampler(DEPTHSAMPLER2)
         .build2();
      this.pipeline5 = PipelineBuilder.create()
         .withLocation(DIMASIK_FOG_ATMOSPHERE5)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE6))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(FOG_ATMOSPHERE_POWERFUL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(POWERFULATMOSPHERE2, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER2)
         .withSampler(DEPTHSAMPLER3)
         .build2();
      this.value = Float.NaN;
      this.value2 = Float.NaN;
      this.value3 = Float.NaN;
      this.count = count3;
      this.count2 = count4;
      this.eventListener = this::onCameraUpdate;
      this.addSettings(
         this.modeRendera,
         this.onlyTuman,
         this.styleLegkoyAtmosfery,
         this.gustotaLegkogoTumana,
         this.heightLegkogoTumana,
         this.bystryeLuchi,
         this.yarkostBystrykhLuchey,
         this.zatenenieBystrykhLuchey,
         this.lunnayaDymka,
         this.myagkostLegkogoTumana,
         this.tsvetaKlientaDlya,
         this.kholodnyyOttenokLegkogo,
         this.teplyyOttenokLegkogo,
         this.palitra,
         this.nasyschennostAtmosfery,
         this.verkhnyayaBorderDymki,
         this.siyanieSolnechnykhLuchey,
         this.myagkost,
         this.ottenokLiniiRassveta
      );
   }

   private static float computeFogFactor(float var0) {
      return var0 <= TEXT_161 ? var0 / TEXT_162 : (float)Math.pow((var0 + TEXT_163) / TEXT_164, TEXT_165);
   }

   private static float applyFogCurve(float var0) {
      var0 = clamp01(var0);
      return var0 <= TEXT_166 ? var0 * TEXT_167 : (float)(TEXT_168 * Math.pow(var0, TEXT_169) - TEXT_170);
   }

   private static float smoothStep(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (TEXT_178 - 2.0F * var3);
   }

   private float[] getPalette() {
      float[] var1 = new float[18];
      if (this.palitra.matchesOption(SUMERKI3)) {
         setVector3(var1, 0, TEXT_71, TEXT_72, TEXT_73);
         setVector3(var1, 3, TEXT_74, TEXT_75, TEXT_76);
         setVector3(var1, 6, TEXT_77, TEXT_78, TEXT_79);
         setVector3(var1, 9, TEXT_80, TEXT_81, TEXT_82);
         setVector3(var1, 12, TEXT_83, TEXT_84, TEXT_85);
         setVector3(var1, 15, TEXT_86, TEXT_87, TEXT_88);
         return var1;
      }

      int var2 = this.palitra.matchesOption(COLOR_KLIENTA3) ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.ottenokLiniiRassveta.getValue();
      float var3 = (var2 >> 16 & 0xFF) / TEXT_89;
      float var4 = (var2 >> 8 & 0xFF) / TEXT_90;
      float var5 = (var2 & 0xFF) / TEXT_91;
      if (this.palitra.matchesOption(COLOR_KLIENTA4)) {
         computeFogColors(var1, 0, TEXT_92, TEXT_93, TEXT_94, var3, var4, var5, TEXT_95);
         computeFogColors(var1, 3, var3, var4, var5, 1.0F, TEXT_96, TEXT_97, TEXT_98);
         computeFogColors(var1, 6, TEXT_99, TEXT_100, TEXT_101, var3, var4, var5, TEXT_102);
         computeFogColors(var1, 9, var3, var4, var5, TEXT_103, TEXT_104, TEXT_105, TEXT_106);
         computeFogColors(var1, 12, TEXT_107, TEXT_108, TEXT_109, var3, var4, var5, TEXT_110);
         computeFogColors(var1, 15, var3, var4, var5, 1.0F, TEXT_111, TEXT_112, TEXT_113);
      } else {
         computeFogColors(var1, 0, TEXT_114, TEXT_115, TEXT_116, var3, var4, var5, TEXT_117);
         setVector3(var1, 3, clamp01(var3 * TEXT_118), clamp01(var4 * TEXT_119), clamp01(var5 * TEXT_120));
         setVector3(var1, 6, TEXT_121, TEXT_122, TEXT_123);
         computeFogColors(var1, 9, var3, var4, var5, TEXT_124, TEXT_125, TEXT_126, TEXT_127);
         setVector3(var1, 12, TEXT_128, TEXT_129, TEXT_130);
         setVector3(var1, 15, clamp01(var3 * TEXT_131), clamp01(var4 * TEXT_132), clamp01(var5 * TEXT_133));
      }

      return var1;
   }
}
