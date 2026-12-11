package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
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
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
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
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class JumpCircle extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(JumpCircle.DIMASIK2, JumpCircle.ICONS_WORLD_RENDER);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(JumpCircle.DIMASIK3, JumpCircle.TEXTURES_JUMPCIRCLES_ZENITH);
   private static final int TEXT_24 = 200;
   private static final Identifier[] identifiers = buildTextures();
   private static final int TEXT_25 = 16;
   private static final int TEXT_26 = 32;
   private static final int TEXT_27 = 64;
   private static final int TEXT_28 = 1648;
   private final MultiChoiceSetting forma;
   private final SliderSetting radius;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting colorSvecheniya;
   private final CheckboxSetting iskazhenie;
   private final SliderSetting strengthIskazheniya;
   private final SliderSetting timeHealth;
   private final SliderSetting radiusCircle2;
   private final CheckboxSetting steklo;
   private final MultiChoiceSetting animation2;
   private final SliderSetting timeHealth2;
   private final SliderSetting range;
   private final MultiChoiceSetting modeTsveta;
   private final ColorSetting color1;
   private final ColorSetting color2;
   private final CheckboxSetting glubokiySvet;
   private final SliderSetting time8;
   private final SliderSetting size;
   private final MultiChoiceSetting typeAnimations;
   private final SliderSetting strengthVolny;
   private final SliderSetting thicknessVolny;
   private final SliderSetting nasyschennost;
   private final CheckboxSetting turbulentnost;
   private final SliderSetting strengthTurbulentnosti;
   private final CheckboxSetting glowVolny;
   private final SliderSetting heightSvecheniya;
   private final SliderSetting widthSvecheniya;
   private final SliderSetting strengthTsvetaSvecheniya;
   private final SliderSetting opacitySvecheniya;
   private final SliderSetting strengthTsveta;
   private final MultiChoiceSetting modeTsvetaVolny;
   private final CheckboxSetting secondColor;
   private final ColorSetting colorVolny;
   private final ColorSetting colorVolny2;
   private final List<JumpCircle.JumpCircleEffect> jumpCircleEffectList;
   private final List<JumpCircle.JumpRing> jumpRingList;
   private final List<JumpCircle.JumpCircleRing> jumpCircleRingList;
   private final List<JumpCircle.JumpRingWave> jumpRingWaveList;
   private final List<JumpCircle.JumpCircleWave> jumpCircleWaveList;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final RenderPipeline pipeline5;
   private final RenderPipeline pipeline6;
   private final RenderPipeline pipeline7;
   private final RenderPipeline pipeline8;
   private boolean enabled22;
   private boolean enabled3;
   private boolean enabled4;
   private long time9;
   private AbstractTexture abstractTexture;
   private AbstractTexture abstractTexture2;
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private final Matrix4f matrix;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final Direction[] directions = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
   private final int[] counts;
   private static final String DIMASIK = "dimasik";
   private static final String JUMPCIRCLE = "JumpCircle";
   private static final String SOZDAET_VIZUALNYY_EFFECT = "Создаёт визуальный эффект при прыжке";
   private static final String FORMA = "Форма";
   private static final String CIRCLE = "Круг";
   private static final String ROMB = "Ромб";
   private static final String LIGHTNING = "Молния";
   private static final String CIRCLE_2 = "Круг 2";
   private static final String PIYAVKI = "Пиявки";
   private static final String GIBKIY = "Гибкий";
   private static final String RADIUS = "Радиус";
   private static final float TEXT_29 = 1.5F;
   private static final float TEXT_30 = 0.1F;
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR_SVECHENIYA = "Цвет свечения";
   private static final int TEXT_31 = -1661312;
   private static final String ISKAZHENIE = "Искажение";
   private static final String STRENGTH_ISKAZHENIYA = "Сила искажения";
   private static final float TEXT_32 = 18.0F;
   private static final float TEXT_33 = 3.0F;
   private static final float TEXT_34 = 40.0F;
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_35 = 15.0F;
   private static final float TEXT_36 = 15.0F;
   private static final float TEXT_37 = 50.0F;
   private static final String RADIUS_CIRCLE_2 = "Радиус Круг 2";
   private static final float TEXT_38 = 1.25F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 2.5F;
   private static final float TEXT_41 = 0.1F;
   private static final String STEKLO = "Стекло";
   private static final String ANIMATION = "Анимация";
   private static final String FADEOUTROTATE = "FadeOutRotate";
   private static final String FADEINOUTROTATE = "FadeInOutRotate";
   private static final String FADEINEXPONENT = "FadeInExponent";
   private static final String TIME_HEALTH2 = "Время жизни";
   private static final float TEXT_42 = 3500.0F;
   private static final float TEXT_43 = 500.0F;
   private static final float TEXT_44 = 5000.0F;
   private static final float TEXT_45 = 100.0F;
   private static final String RANGE = "Дальность";
   private static final float TEXT_46 = 3.0F;
   private static final float TEXT_47 = 0.1F;
   private static final String MODE_TSVETA = "Режим цвета";
   private static final String RADUGA = "Радуга";
   private static final String KLIENT = "Клиент";
   private static final String SVOY = "Свой";
   private static final String SVOY_FADE = "Свой+Fade";
   private static final String COLOR_1 = "Цвет 1";
   private static final int TEXT_48 = -45056;
   private static final String COLOR_2 = "Цвет 2";
   private static final String GLUBOKIY_SVET = "Глубокий свет";
   private static final String TIME = "Время";
   private static final float TEXT_49 = 1500.0F;
   private static final float TEXT_50 = 500.0F;
   private static final float TEXT_51 = 5000.0F;
   private static final float TEXT_52 = 50.0F;
   private static final String SIZE = "Размер";
   private static final float TEXT_53 = 3.0F;
   private static final float TEXT_54 = 0.5F;
   private static final float TEXT_55 = 3.0F;
   private static final float TEXT_56 = 0.1F;
   private static final String TYPE_ANIMATIONS = "Тип анимации";
   private static final String ELASTICHNAYA = "Эластичная";
   private static final String OBYCHNAYA = "Обычная";
   private static final String BACK = "Назад";
   private static final String STRENGTH_VOLNY = "Сила волны";
   private static final float TEXT_57 = 0.2F;
   private static final float TEXT_58 = 3.0F;
   private static final float TEXT_59 = 0.1F;
   private static final String THICKNESS_VOLNY = "Толщина волны";
   private static final float TEXT_60 = 0.5F;
   private static final float TEXT_61 = 0.3F;
   private static final float TEXT_62 = 0.8F;
   private static final float TEXT_63 = 0.05F;
   private static final String NASYSCHENNOST = "Насыщенность";
   private static final float TEXT_64 = -1.0F;
   private static final float TEXT_65 = 0.05F;
   private static final String TURBULENTNOST = "Турбулентность";
   private static final String STRENGTH_TURBULENTNOSTI = "Сила турбулентности";
   private static final float TEXT_66 = 0.5F;
   private static final float TEXT_67 = 0.1F;
   private static final float TEXT_68 = 0.1F;
   private static final String GLOW_VOLNY = "Свечение волны";
   private static final String HEIGHT_SVECHENIYA = "Высота свечения";
   private static final float TEXT_69 = 22.0F;
   private static final float TEXT_70 = 15.0F;
   private static final float TEXT_71 = 45.0F;
   private static final String WIDTH_SVECHENIYA = "Ширина свечения";
   private static final float TEXT_72 = 18.0F;
   private static final float TEXT_73 = 10.0F;
   private static final float TEXT_74 = 30.0F;
   private static final String STRENGTH_TSVETA_SVECHENIYA = "Сила цвета свечения";
   private static final float TEXT_75 = 70.0F;
   private static final float TEXT_76 = 30.0F;
   private static final float TEXT_77 = 100.0F;
   private static final String OPACITY_SVECHENIYA = "Прозрачность свечения";
   private static final float TEXT_78 = 60.0F;
   private static final float TEXT_79 = 20.0F;
   private static final float TEXT_80 = 80.0F;
   private static final String STRENGTH_TSVETA = "Сила цвета";
   private static final float TEXT_81 = 55.0F;
   private static final float TEXT_82 = 100.0F;
   private static final String MODE_TSVETA_VOLNY = "Режим цвета волны";
   private static final String RADUGA2 = "Радуга";
   private static final String KLIENT2 = "Клиент";
   private static final String SVOY2 = "Свой";
   private static final String SECOND_COLOR = "Второй цвет";
   private static final String COLOR_VOLNY = "Цвет волны";
   private static final String COLOR_VOLNY_2 = "Цвет волны 2";
   private static final int TEXT_83 = -1661312;
   private static final String DIMASIK_JUMP_CIRCLE = "dimasik/jump_circle";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_JUMP_CIRCLE2 = "dimasik/jump_circle_zenith";
   private static final String DEAD_CHAMS3 = "dead_chams";
   private static final String DEAD_CHAMS4 = "dead_chams";
   private static final String SAMPLER02 = "Sampler0";
   private static final String DIMASIK_JUMP_CIRCLE3 = "dimasik/jump_circle_zenith_glass";
   private static final String GLOBALS = "Globals";
   private static final String JUMP_FROST = "jump_frost";
   private static final String JUMP_FROST2 = "jump_frost";
   private static final String SAMPLER03 = "Sampler0";
   private static final String DIMASIK_JUMP_CIRCLE4 = "dimasik/jump_circle_distortion";
   private static final String JUMP_CIRCLE = "jump_circle";
   private static final String JUMP_CIRCLE_DISTORTION = "jump_circle_distortion";
   private static final String JUMPDISTORTION = "JumpDistortion";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String DIMASIK_JUMP_CIRCLE5 = "dimasik/jump_circle_distortion_glow";
   private static final String JUMP_CIRCLE2 = "jump_circle";
   private static final String JUMP_CIRCLE_GLOW = "jump_circle_glow";
   private static final String DIMASIK_JUMP_DIAMOND = "dimasik/jump_diamond";
   private static final String JUMP_CIRCLE3 = "jump_circle";
   private static final String JUMP_DIAMOND = "jump_diamond";
   private static final String DIMASIK_JUMP_LIGHTNING = "dimasik/jump_lightning";
   private static final String JUMP_CIRCLE4 = "jump_circle";
   private static final String JUMP_LIGHTNING = "jump_lightning";
   private static final String DIMASIK_JUMP_FLEX = "dimasik/jump_flex";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String JUMP_FLEX = "jump_flex";
   private static final String JUMPFLEX = "JumpFlex";
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String LIGHTNING2 = "Молния";
   private static final String ROMB2 = "Ромб";
   private static final String CIRCLE_22 = "Круг 2";
   private static final String PIYAVKI2 = "Пиявки";
   private static final String GIBKIY2 = "Гибкий";
   private static final String FADEINOUTROTATE2 = "FadeInOutRotate";
   private static final String FADEINEXPONENT2 = "FadeInExponent";
   private static final float TEXT_84 = 0.5F;
   private static final float TEXT_85 = 0.5F;
   private static final double TEXT_86 = 90.0;
   private static final float TEXT_87 = 1.70158F;
   private static final double TEXT_88 = 3.0;
   private static final double TEXT_89 = 2.0;
   private static final float TEXT_90 = 0.5F;
   private static final double TEXT_91 = -90.0;
   private static final float TEXT_92 = 0.003921569F;
   private static final float TEXT_93 = 0.02F;
   private static final float TEXT_94 = 0.6F;
   private static final float TEXT_95 = 199.5F;
   private static final float TEXT_96 = 199.0F;
   private static final float TEXT_97 = 0.15F;
   private static final float TEXT_98 = 40.0F;
   private static final float TEXT_99 = 4.0F;
   private static final float TEXT_100 = 12.0F;
   private static final float TEXT_101 = 255.0F;
   private static final float TEXT_102 = 1.5F;
   private static final float TEXT_103 = 0.5F;
   private static final float TEXT_104 = 0.5F;
   private static final float TEXT_105 = 0.001F;
   private static final String SAMPLER04 = "Sampler0";
   private static final String KLIENT3 = "Клиент";
   private static final String SVOY3 = "Свой";
   private static final String SVOY_FADE2 = "Свой+Fade";
   private static final float TEXT_106 = 255.0F;
   private static final float TEXT_107 = 255.0F;
   private static final float TEXT_108 = 255.0F;
   private static final float TEXT_109 = 0.08F;
   private static final float TEXT_110 = 300.0F;
   private static final float TEXT_111 = 0.5F;
   private static final float TEXT_112 = 8.0F;
   private static final float TEXT_113 = 360.0F;
   private static final float TEXT_114 = 360.0F;
   private static final float TEXT_115 = 0.65F;
   private static final int TEXT_116 = -16777216;
   private static final float TEXT_117 = 255.0F;
   private static final float TEXT_118 = 0.125F;
   private static final float TEXT_119 = 0.001F;
   private static final float TEXT_120 = 0.5F;
   private static final float TEXT_121 = 0.5F;
   private static final float TEXT_122 = -2.0F;
   private static final double TEXT_123 = 2.0;
   private static final double TEXT_124 = 2.0;
   private static final float value9 = (float) (Math.PI * 4.0 / 9.0);
   private static final float TEXT_125 = 0.5F;
   private static final double TEXT_126 = 2.0;
   private static final float TEXT_127 = 20.0F;
   private static final float TEXT_128 = 10.0F;
   private static final float TEXT_129 = 20.0F;
   private static final double TEXT_130 = 11.125;
   private static final double TEXT_131 = 2.0;
   private static final double TEXT_132 = 2.0;
   private static final float TEXT_133 = -20.0F;
   private static final float TEXT_134 = 10.0F;
   private static final float TEXT_135 = 20.0F;
   private static final double TEXT_136 = 11.125;
   private static final double TEXT_137 = 2.0;
   private static final float TEXT_138 = 0.5F;
   private static final double TEXT_139 = 2.0;
   private static final float TEXT_140 = 20.0F;
   private static final float TEXT_141 = 10.0F;
   private static final double TEXT_142 = 2.0;
   private static final double TEXT_143 = 2.0;
   private static final double TEXT_144 = 2.0;
   private static final float TEXT_145 = -20.0F;
   private static final float TEXT_146 = 10.0F;
   private static final double TEXT_147 = 2.0;
   private static final float value10 = (float) (Math.PI * 2.0 / 3.0);
   private static final double TEXT_148 = 2.0;
   private static final float TEXT_149 = -10.0F;
   private static final float TEXT_150 = 10.0F;
   private static final double TEXT_151 = 0.75;
   private static final float TEXT_152 = 1.70158F;
   private static final double TEXT_153 = 3.0;
   private static final double TEXT_154 = 2.0;
   private static final float TEXT_155 = 2.5F;
   private static final float TEXT_156 = 1250.0F;
   private static final float TEXT_157 = 0.34F;
   private static final float TEXT_158 = 0.66F;
   private static final float TEXT_159 = 0.34F;
   private static final float TEXT_160 = 0.4F;
   private static final float value11 = (float) Math.PI;
   private static final float TEXT_161 = 0.035F;
   private static final float TEXT_162 = 0.28F;
   private static final float TEXT_163 = 0.38F;
   private static final float value12 = (float) Math.PI;
   private static final float TEXT_164 = 0.012F;
   private static final float TEXT_165 = 0.14F;
   private static final float TEXT_166 = 0.86F;
   private static final float TEXT_167 = 0.15F;
   private static final float TEXT_168 = 0.55F;
   private static final float TEXT_169 = 1.4F;
   private static final float TEXT_170 = 72.0F;
   private static final float TEXT_171 = 0.06F;
   private static final long TEXT_172 = 1000000L;
   private static final float TEXT_173 = 1000.0F;
   private static final float TEXT_174 = 1.5F;
   private static final float TEXT_175 = 1.5F;
   private static final String SCENESAMPLER3 = "SceneSampler";
   private static final String JUMPDISTORTION2 = "JumpDistortion";
   private static final String SAMPLER05 = "Sampler0";
   private static final String JUMP_CIRCLE_DISTORTION2 = "jump-circle-distortion-scene";
   private static final float TEXT_176 = 2.5F;
   private static final float TEXT_177 = 1250.0F;
   private static final float TEXT_178 = 0.34F;
   private static final float TEXT_179 = 0.66F;
   private static final float TEXT_180 = 0.34F;
   private static final float TEXT_181 = 0.4F;
   private static final float value13 = (float) Math.PI;
   private static final float TEXT_182 = 0.035F;
   private static final float TEXT_183 = 0.28F;
   private static final float TEXT_184 = 0.38F;
   private static final float value14 = (float) Math.PI;
   private static final float TEXT_185 = 0.012F;
   private static final float TEXT_186 = 0.14F;
   private static final float TEXT_187 = 0.86F;
   private static final float TEXT_188 = 0.15F;
   private static final float TEXT_189 = 0.55F;
   private static final float TEXT_190 = 72.0F;
   private static final float TEXT_191 = 0.06F;
   private static final long TEXT_192 = 100000L;
   private static final float TEXT_193 = 1000.0F;
   private static final float TEXT_194 = 1550.0F;
   private static final float TEXT_195 = 0.4F;
   private static final float TEXT_196 = 0.05F;
   private static final float TEXT_197 = 0.58F;
   private static final float TEXT_198 = 0.42000002F;
   private static final float TEXT_199 = 0.85F;
   private static final float TEXT_200 = 0.15F;
   private static final float TEXT_201 = 42.0F;
   private static final float TEXT_202 = 0.01F;
   private static final float TEXT_203 = 0.001F;
   private static final float TEXT_204 = 0.001F;
   private static final float TEXT_205 = 0.26F;
   private static final float TEXT_206 = 0.03F;
   private static final float TEXT_207 = 0.26F;
   private static final float TEXT_208 = 0.03F;
   private static final float TEXT_209 = 0.5F;
   private static final float TEXT_210 = 0.45F;
   private static final float TEXT_211 = 1.9F;
   private static final float TEXT_212 = 1.6F;
   private static final float TEXT_213 = 1.6F;
   private static final float TEXT_214 = 0.001F;
   private static final float TEXT_215 = 0.001F;
   private static final double amount5 = 1.0E-4;
   private static final double TEXT_216 = 0.03;
   private static final double TEXT_217 = 0.5;
   private static final double TEXT_218 = 0.5;
   private static final double TEXT_219 = 0.5;
   private static final double TEXT_220 = 0.5;
   private static final double TEXT_221 = 0.5;
   private static final double TEXT_222 = 0.5;
   private static final double TEXT_223 = 0.5;
   private static final double TEXT_224 = 0.5;
   private static final double TEXT_225 = 0.01;
   private static final long TEXT_226 = 80L;
   private static final double TEXT_227 = 0.001;
   private static final String LIGHTNING3 = "Молния";
   private static final String PIYAVKI3 = "Пиявки";
   private static final String CIRCLE_23 = "Круг 2";
   private static final String GIBKIY3 = "Гибкий";
   private static final float TEXT_228 = 0.5F;
   private static final double TEXT_229 = 2.0;
   private static final double TEXT_230 = 8.0;
   private static final long TEXT_231 = 100L;
   private static final float TEXT_232 = 3.0F;
   private static final int TEXT_233 = 16777215;
   private static final float TEXT_234 = 0.2F;
   private static final double TEXT_235 = 0.999;
   private static final double TEXT_236 = 0.999;
   private static final double TEXT_237 = 0.3;
   private static final double TEXT_238 = 2.8F;
   private static final double TEXT_239 = 0.6;
   private static final double TEXT_240 = 4.0;
   private static final double TEXT_241 = 4.0;
   private static final double TEXT_242 = 0.05;
   private static final double TEXT_243 = 0.5;
   private static final double TEXT_244 = 2.8F;
   private static final double TEXT_245 = 4.0;
   private static final double TEXT_246 = 0.6;
   private static final double TEXT_247 = 0.05;
   private static final double TEXT_248 = 0.2;
   private static final double TEXT_249 = 0.5;
   private static final double TEXT_250 = 0.5;
   private static final double TEXT_251 = 5.8F;
   private static final double TEXT_252 = 0.5;
   private static final double TEXT_253 = 0.5;
   private static final double TEXT_254 = 0.5;
   private static final double TEXT_255 = 0.5;
   private static final double TEXT_256 = 0.02;
   private static final double TEXT_257 = 0.02;
   private static final float TEXT_258 = 0.5F;
   private static final double TEXT_259 = 2.0;
   private static final float TEXT_260 = -2.55F;
   private static final float TEXT_261 = 5.8F;
   private static final double TEXT_262 = 2.55F;
   private static final double TEXT_263 = 2.8F;
   private static final float TEXT_264 = 0.04F;
   private static final float value15 = 1.0E-4F;
   private static final float value16 = 1.0E-4F;
   private static final float value17 = 1.0E-4F;
   private static final float TEXT_265 = 0.5F;
   private static final float TEXT_266 = 0.5F;
   private static final float TEXT_267 = 0.5F;
   private static final float TEXT_268 = 0.5F;
   private static final float TEXT_269 = 1.05F;
   private static final float TEXT_270 = 1.9F;
   private static final float TEXT_271 = 0.5F;
   private static final float TEXT_272 = 0.5F;
   private static final float TEXT_273 = 0.72F;
   private static final float value18 = (float) (Math.PI * 2);
   private static final float TEXT_274 = 48.0F;
   private static final float value19 = -Float.MAX_VALUE;
   private static final float TEXT_275 = 0.35F;
   private static final float value20 = -Float.MAX_VALUE;
   private static final float TEXT_276 = 0.35F;
   private static final double TEXT_277 = 2.3;
   private static final double TEXT_278 = 1.7;
   private static final double TEXT_279 = 1.1;
   private static final float TEXT_280 = 0.9F;
   private static final double TEXT_281 = 1.3;
   private static final double TEXT_282 = 2.9;
   private static final double TEXT_283 = 2.6;
   private static final float TEXT_284 = 1.3F;
   private static final double TEXT_285 = 3.7;
   private static final double TEXT_286 = 0.9;
   private static final double TEXT_287 = 1.8;
   private static final float TEXT_288 = 0.6F;
   private static final float TEXT_289 = 3.0F;
   private static final float TEXT_290 = 0.45F;
   private static final float TEXT_291 = 0.12F;
   private static final float TEXT_292 = 2.6F;
   private static final float TEXT_293 = 1.3F;
   private static final float TEXT_294 = 0.05F;
   private static final float TEXT_295 = 0.55F;
   private static final float TEXT_296 = 0.8F;
   private static final float TEXT_297 = 0.3F;
   private static final float TEXT_298 = 0.85F;
   private static final float TEXT_299 = 1.05F;
   private static final float TEXT_300 = 0.82F;
   private static final float TEXT_301 = 0.18F;
   private static final double TEXT_302 = 1.9;
   private static final double TEXT_303 = 7.3;
   private static final double TEXT_304 = 1.6;
   private static final double TEXT_305 = 2.1;
   private static final double TEXT_306 = 3.1;
   private static final float TEXT_307 = 1.4F;
   private static final float value21 = 1.0E-4F;
   private static final float value22 = 1.0E-4F;
   private static final float TEXT_308 = 0.5F;
   private static final float TEXT_309 = 0.5F;
   private static final float TEXT_310 = 0.5F;
   private static final float TEXT_311 = 0.5F;
   private static final float value23 = (float) (Math.PI * 2);
   private static final float TEXT_312 = 48.0F;
   private static final double TEXT_313 = 1.1;
   private static final float TEXT_314 = 4.0F;
   private static final float TEXT_315 = 4.0F;
   private static final float TEXT_316 = 6.0F;
   private static final float TEXT_317 = 6.0F;
   private static final float TEXT_318 = 360.0F;
   private static final float TEXT_319 = 48.0F;
   private static final double amount6 = Math.PI;
   private static final float TEXT_320 = 0.001F;
   private static final float TEXT_321 = 0.001F;
   private static final float TEXT_322 = 1000.0F;
   private static final String SAMPLER06 = "Sampler0";
   private static final String SAMPLER07 = "Sampler0";
   private static final float TEXT_323 = 6.0F;
   private static final float TEXT_324 = 15.0F;
   private static final float TEXT_325 = 10.0F;
   private static final float TEXT_326 = 0.04F;
   private static final float TEXT_327 = 0.018F;
   private static final float TEXT_328 = 0.1F;
   private static final float TEXT_329 = 0.3F;
   private static final float TEXT_330 = 0.75F;
   private static final float TEXT_331 = 0.15F;
   private static final float TEXT_332 = 45.0F;
   private static final long TEXT_333 = 100000L;
   private static final float TEXT_334 = 1000.0F;
   private static final float TEXT_335 = 0.01F;
   private static final float TEXT_336 = 100.0F;
   private static final float TEXT_337 = 0.6F;
   private static final float TEXT_338 = 100.0F;
   private static final float TEXT_339 = 0.05F;
   private static final float TEXT_340 = 5.0F;
   private static final float TEXT_341 = 100.0F;
   private static final float TEXT_342 = 0.05F;
   private static final float TEXT_343 = 5.0F;
   private static final float TEXT_344 = 100.0F;
   private static final float TEXT_345 = 100.0F;
   private static final String SCENESAMPLER4 = "SceneSampler";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String JUMPFLEX2 = "JumpFlex";
   private static final String BACK2 = "Назад";
   private static final String OBYCHNAYA2 = "Обычная";
   private static final String RADUGA3 = "Радуга";
   private static final float TEXT_346 = 8.0F;
   private static final float TEXT_347 = 360.0F;
   private static final float TEXT_348 = 360.0F;
   private static final int TEXT_349 = -16777216;
   private static final String KLIENT4 = "Клиент";
   private static final String SVOY4 = "Свой";
   private static final int TEXT_350 = -16777216;
   private static final int TEXT_351 = -16777216;
   private static final long TEXT_352 = 8L;
   private static final long TEXT_353 = 360L;
   private static final float TEXT_354 = 180.0F;
   private static final String SVOY5 = "Свой";
   private static final String JUMP_FLEX_SCENE = "jump-flex-scene";
   private static final float TEXT_355 = 255.0F;
   private static final float TEXT_356 = 255.0F;
   private static final float TEXT_357 = 255.0F;
   private static final double amount7 = 3.0E7;
   private static final String JUMPFLEXWAVE = "jumpFlexWave";
   private static final String JUMPFLEXWAVEUNIFORMS = "jumpFlexWaveUniforms";
   private static final String JUMPCIRCLE2 = "jumpCircle2";
   private static final String JUMPCIRCLEZENITHGLASS = "jumpCircleZenithGlass";
   private static final String JUMPCIRCLE22 = "jumpCircle2";
   private static final String JUMPSHAPE = "jumpShape";
   private static final String JUMPSHAPEVERTICES = "jumpShapeVertices";
   private static final String JUMPCIRCLE3 = "jumpCircle";
   private static final String JUMPCIRCLEDISTORTIONGLOW = "jumpCircleDistortionGlow";
   private static final String JUMPCIRCLEDISTORTION = "jumpCircleDistortion";
   private static final String JUMPCIRCLEDISTORTIONUNIFORMS = "jumpCircleDistortionUniforms";
   private static final String JUMPCIRCLEVERTICES = "jumpCircleVertices";
   private static final String JUMPLEECHES = "jumpLeeches";
   private static final String JUMPLEECHES2 = "jumpLeeches";
   private static final String GIBKIY4 = "Гибкий";
   private static final String SVOY6 = "Свой";
   private static final String GIBKIY5 = "Гибкий";
   private static final String SVOY7 = "Свой";
   private static final String GIBKIY6 = "Гибкий";
   private static final String SVOY8 = "Свой";
   private static final String GIBKIY7 = "Гибкий";
   private static final String GIBKIY8 = "Гибкий";
   private static final String GIBKIY9 = "Гибкий";
   private static final String GIBKIY10 = "Гибкий";
   private static final String GIBKIY11 = "Гибкий";
   private static final String GIBKIY12 = "Гибкий";
   private static final String GIBKIY13 = "Гибкий";
   private static final String GIBKIY14 = "Гибкий";
   private static final String GIBKIY15 = "Гибкий";
   private static final String GIBKIY16 = "Гибкий";
   private static final String GIBKIY17 = "Гибкий";
   private static final String GIBKIY18 = "Гибкий";
   private static final String GIBKIY19 = "Гибкий";
   private static final String GIBKIY20 = "Гибкий";
   private static final String GIBKIY21 = "Гибкий";
   private static final String PIYAVKI4 = "Пиявки";
   private static final String PIYAVKI5 = "Пиявки";
   private static final String SVOY_FADE3 = "Свой+Fade";
   private static final String PIYAVKI6 = "Пиявки";
   private static final String SVOY9 = "Свой";
   private static final String SVOY_FADE4 = "Свой+Fade";
   private static final String PIYAVKI7 = "Пиявки";
   private static final String PIYAVKI8 = "Пиявки";
   private static final String PIYAVKI9 = "Пиявки";
   private static final String PIYAVKI10 = "Пиявки";
   private static final String CIRCLE_24 = "Круг 2";
   private static final String CIRCLE_25 = "Круг 2";
   private static final String CIRCLE_26 = "Круг 2";
   private static final String CIRCLE2 = "Круг";
   private static final String CIRCLE3 = "Круг";
   private static final String PIYAVKI11 = "Пиявки";
   private static final String GIBKIY22 = "Гибкий";
   private static final String PIYAVKI12 = "Пиявки";
   private static final String GIBKIY23 = "Гибкий";
   private static final String PIYAVKI13 = "Пиявки";
   private static final String CIRCLE_27 = "Круг 2";
   private static final String GIBKIY24 = "Гибкий";
   private static final String DIMASIK2 = "dimasik";
   private static final String ICONS_WORLD_RENDER = "icons/world_render/circle2.png";
   private static final String DIMASIK3 = "dimasik";
   private static final String TEXTURES_JUMPCIRCLES_ZENITH = "textures/jumpcircles/zenith_circle.png";

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget2 == null) {
         this.textureTarget2 = new TextureTarget(JUMP_FLEX_SCENE, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget2.width != var1 || this.textureTarget2.height != var2) {
         this.textureTarget2.resize(var1, var2);
      }
   }

   public JumpCircle() {
      super(JUMPCIRCLE, SOZDAET_VIZUALNYY_EFFECT, Category.RENDER);
      this.forma = new MultiChoiceSetting(
         FORMA,
         new ModuleOption(CIRCLE),
         new ModuleOption(ROMB),
         new ModuleOption(LIGHTNING),
         new ModuleOption(CIRCLE_2),
         new ModuleOption(PIYAVKI),
         new ModuleOption(GIBKIY)
      );
      this.radius = new SliderSetting(RADIUS, TEXT_29, 1.0F, 2.0F)
         .setValue4(TEXT_30)
         .visibleWhen(() -> !this.forma.matchesOption(PIYAVKI13) && !this.forma.matchesOption(CIRCLE_27) && !this.forma.matchesOption(GIBKIY24));
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> !this.forma.matchesOption(PIYAVKI12) && !this.forma.matchesOption(GIBKIY23));
      this.colorSvecheniya = new ColorSetting(COLOR_SVECHENIYA, false, TEXT_31)
         .visibleWhen(() -> !this.forma.matchesOption(PIYAVKI11) && !this.forma.matchesOption(GIBKIY22) && !this.autoColorUnder.getValue());
      this.iskazhenie = new CheckboxSetting(ISKAZHENIE, false).visibleWhen(() -> this.forma.matchesOption(CIRCLE3));
      this.strengthIskazheniya = new SliderSetting(STRENGTH_ISKAZHENIYA, TEXT_32, TEXT_33, TEXT_34).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(CIRCLE2) && this.iskazhenie.getValue());
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_35, TEXT_36, TEXT_37).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(CIRCLE_26));
      this.radiusCircle2 = new SliderSetting(RADIUS_CIRCLE_2, TEXT_38, TEXT_39, TEXT_40).setValue4(TEXT_41).visibleWhen(() -> this.forma.matchesOption(CIRCLE_25));
      this.steklo = new CheckboxSetting(STEKLO, false).visibleWhen(() -> this.forma.matchesOption(CIRCLE_24));
      this.animation2 = new MultiChoiceSetting(
            ANIMATION, new ModuleOption(FADEOUTROTATE), new ModuleOption(FADEINOUTROTATE), new ModuleOption(FADEINEXPONENT)
         )
         .visibleWhen(() -> this.forma.matchesOption(PIYAVKI10));
      this.timeHealth2 = new SliderSetting(TIME_HEALTH2, TEXT_42, TEXT_43, TEXT_44).setValue4(TEXT_45).visibleWhen(() -> this.forma.matchesOption(PIYAVKI9));
      this.range = new SliderSetting(RANGE, 2.0F, 1.0F, TEXT_46).setValue4(TEXT_47).visibleWhen(() -> this.forma.matchesOption(PIYAVKI8));
      this.modeTsveta = new MultiChoiceSetting(
            MODE_TSVETA,
            new ModuleOption(RADUGA),
            new ModuleOption(KLIENT),
            new ModuleOption(SVOY),
            new ModuleOption(SVOY_FADE)
         )
         .visibleWhen(() -> this.forma.matchesOption(PIYAVKI7));
      this.color1 = new ColorSetting(COLOR_1, false, TEXT_48)
         .visibleWhen(() -> this.forma.matchesOption(PIYAVKI6) && (this.modeTsveta.matchesOption(SVOY9) || this.modeTsveta.matchesOption(SVOY_FADE4)));
      this.color2 = new ColorSetting(COLOR_2, false, -29184).visibleWhen(() -> this.forma.matchesOption(PIYAVKI5) && this.modeTsveta.matchesOption(SVOY_FADE3));
      this.glubokiySvet = new CheckboxSetting(GLUBOKIY_SVET, true).visibleWhen(() -> this.forma.matchesOption(PIYAVKI4));
      this.time8 = new SliderSetting(TIME, TEXT_49, TEXT_50, TEXT_51).setValue4(TEXT_52).visibleWhen(() -> this.forma.matchesOption(GIBKIY21));
      this.size = new SliderSetting(SIZE, TEXT_53, TEXT_54, TEXT_55).setValue4(TEXT_56).visibleWhen(() -> this.forma.matchesOption(GIBKIY20));
      this.typeAnimations = new MultiChoiceSetting(
            TYPE_ANIMATIONS, new ModuleOption(ELASTICHNAYA), new ModuleOption(OBYCHNAYA), new ModuleOption(BACK)
         )
         .visibleWhen(() -> this.forma.matchesOption(GIBKIY19));
      this.strengthVolny = new SliderSetting(STRENGTH_VOLNY, 1.0F, TEXT_57, TEXT_58).setValue4(TEXT_59).visibleWhen(() -> this.forma.matchesOption(GIBKIY18));
      this.thicknessVolny = new SliderSetting(THICKNESS_VOLNY, TEXT_60, TEXT_61, TEXT_62).setValue4(TEXT_63).visibleWhen(() -> this.forma.matchesOption(GIBKIY17));
      this.nasyschennost = new SliderSetting(NASYSCHENNOST, 0.0F, TEXT_64, 1.0F).setValue4(TEXT_65).visibleWhen(() -> this.forma.matchesOption(GIBKIY16));
      this.turbulentnost = new CheckboxSetting(TURBULENTNOST, true).visibleWhen(() -> this.forma.matchesOption(GIBKIY15));
      this.strengthTurbulentnosti = new SliderSetting(STRENGTH_TURBULENTNOSTI, TEXT_66, TEXT_67, 2.0F).setValue4(TEXT_68).visibleWhen(() -> this.forma.matchesOption(GIBKIY14) && this.turbulentnost.getValue());
      this.glowVolny = new CheckboxSetting(GLOW_VOLNY, true).visibleWhen(() -> this.forma.matchesOption(GIBKIY13));
      this.heightSvecheniya = new SliderSetting(HEIGHT_SVECHENIYA, TEXT_69, TEXT_70, TEXT_71).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(GIBKIY12) && this.glowVolny.getValue());
      this.widthSvecheniya = new SliderSetting(WIDTH_SVECHENIYA, TEXT_72, TEXT_73, TEXT_74).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(GIBKIY11) && this.glowVolny.getValue());
      this.strengthTsvetaSvecheniya = new SliderSetting(STRENGTH_TSVETA_SVECHENIYA, TEXT_75, TEXT_76, TEXT_77).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(GIBKIY10) && this.glowVolny.getValue());
      this.opacitySvecheniya = new SliderSetting(OPACITY_SVECHENIYA, TEXT_78, TEXT_79, TEXT_80).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(GIBKIY9) && this.glowVolny.getValue());
      this.strengthTsveta = new SliderSetting(STRENGTH_TSVETA, TEXT_81, 0.0F, TEXT_82).setValue4(1.0F).visibleWhen(() -> this.forma.matchesOption(GIBKIY8));
      this.modeTsvetaVolny = new MultiChoiceSetting(
            MODE_TSVETA_VOLNY, new ModuleOption(RADUGA2), new ModuleOption(KLIENT2), new ModuleOption(SVOY2)
         )
         .visibleWhen(() -> this.forma.matchesOption(GIBKIY7));
      this.secondColor = new CheckboxSetting(SECOND_COLOR, false).visibleWhen(() -> this.forma.matchesOption(GIBKIY6) && this.modeTsvetaVolny.matchesOption(SVOY8));
      this.colorVolny = new ColorSetting(COLOR_VOLNY, false, -1).visibleWhen(() -> this.forma.matchesOption(GIBKIY5) && this.modeTsvetaVolny.matchesOption(SVOY7));
      this.colorVolny2 = new ColorSetting(COLOR_VOLNY_2, false, TEXT_83)
         .visibleWhen(() -> this.forma.matchesOption(GIBKIY4) && this.modeTsvetaVolny.matchesOption(SVOY6) && this.secondColor.getValue());
      this.jumpCircleEffectList = new ArrayList<>();
      this.jumpRingList = new ArrayList<>();
      this.jumpCircleRingList = new ArrayList<>();
      this.jumpRingWaveList = new ArrayList<>();
      this.jumpCircleWaveList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_CIRCLE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .withBlend(BlendFunction.ADDITIVE)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_CIRCLE2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS4))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER02)
         .withBlend(BlendFunction.OVERLAY)
         .build2();
      this.pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_CIRCLE3)
         .withUniform(GLOBALS, UniformType.UNIFORM_BUFFER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(JUMP_FROST))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_FROST2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER03)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.pipeline4 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_CIRCLE4)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE_DISTORTION))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(JUMPDISTORTION, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build2();
      this.pipeline5 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_CIRCLE5)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE_GLOW))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build2();
      this.pipeline6 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_DIAMOND)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_DIAMOND))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build2();
      this.pipeline7 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_JUMP_LIGHTNING)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(JUMP_CIRCLE4))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_LIGHTNING))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build2();
      this.pipeline8 = PipelineBuilder.create()
         .withLocation(DIMASIK_JUMP_FLEX)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(JUMP_FLEX))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(JUMPFLEX, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER2)
         .withSampler(DEPTHSAMPLER)
         .build2();
      this.enabled22 = true;
      this.matrix = new Matrix4f();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onWorldRender3;
      this.counts = new int[49];
      this.addSettings(
         this.forma,
         this.radius,
         this.autoColorUnder,
         this.colorSvecheniya,
         this.iskazhenie,
         this.strengthIskazheniya,
         this.timeHealth,
         this.radiusCircle2,
         this.steklo,
         this.animation2,
         this.timeHealth2,
         this.range,
         this.modeTsveta,
         this.color1,
         this.color2,
         this.glubokiySvet,
         this.time8,
         this.size,
         this.typeAnimations,
         this.strengthVolny,
         this.thicknessVolny,
         this.nasyschennost,
         this.turbulentnost,
         this.strengthTurbulentnosti,
         this.glowVolny,
         this.heightSvecheniya,
         this.widthSvecheniya,
         this.strengthTsvetaSvecheniya,
         this.opacitySvecheniya,
         this.strengthTsveta,
         this.modeTsvetaVolny,
         this.secondColor,
         this.colorVolny,
         this.colorVolny2
      );
   }

   private JumpCircle.JumpRingWave createRingWave(Entity var1, double var2, double var4, double var6, float var8) {
      float var9 = var8 + TEXT_258;
      int var10 = computeSegments(var8);
      double var11 = var2 - var9;
      double var13 = var6 - var9;
      double var15 = TEXT_259 * var9 / (var10 - 1);
      float[] var17 = new float[var10 * var10];
      float[] var18 = new float[var10 * var10];
      boolean[] var19 = new boolean[var10 * var10];

      for (int var20 = 0; var20 < var10; var20++) {
         for (int var21 = 0; var21 < var10; var21++) {
            double var22 = var11 + var20 * var15;
            double var24 = var13 + var21 * var15;
            float var26 = this.raycastGround(var1, var22, var24, var4);
            float var27 = var26 - (float)var4;
            int var28 = var20 * var10 + var21;
            var18[var28] = var27 >= TEXT_260 ? 1.0F : 0.0F;
            var19[var28] = var27 > TEXT_261;
            var17[var28] = Mth.clamp(var26, (float)(var4 - TEXT_262), (float)(var4 + TEXT_263));
         }
      }

      smoothGrid(var17, var18, var19, var10);
      return new JumpCircle.JumpRingWave(
         new Vec3(var2, var4, var6), var8, var11, var13, var15, var10, var17, var18, var19, this.collectPoints(var1, var2, var4, var6, var8)
      );
   }

   private void drawMesh(BufferBuilder var1, Identifier var2, int var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var3 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> JUMPLEECHES2, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = mc.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> JUMPLEECHES, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.bindTexture(SAMPLER04, var13.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var14.setPipeline(this.pipeline);
                  var14.setVertexBuffer(0, var5.slice());
                  var14.setIndexBuffer(var9, var10);
                  var14.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private static float easeOutElastic2(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         float var1 = value9;
         return var0 < TEXT_125
            ? (float)(-(Math.pow(TEXT_126, TEXT_127 * var0 - TEXT_128) * Math.sin((TEXT_129 * var0 - TEXT_130) * var1)) / TEXT_131)
            : (float)(Math.pow(TEXT_132, TEXT_133 * var0 + TEXT_134) * Math.sin((TEXT_135 * var0 - TEXT_136) * var1) / TEXT_137 + 1.0);
      } else {
         return var0;
      }
   }

   private BlockHitResult raycast(Entity var1, double var2, double var4, double var6, double var8) {
      Vec3 var10 = new Vec3(var2, var6, var4);
      Vec3 var11 = new Vec3(var2, var8, var4);
      return mc.level.clip(new ClipContext(var10, var11, Block.COLLIDER, Fluid.NONE, var1));
   }

   private void renderRingWave(
      BufferBuilder var1, Matrix4f var2, JumpCircle.JumpRingWave var3, Vec3 var4, float var5, float var6, float var7, float[] var8, float var9, float var10
   ) {
      double var11 = Mth.lerp(var9, var8[0], var8[2]);
      double var13 = Mth.lerp(var9, var8[1], var8[3]);
      double var15 = var8[4] + var10;
      double var17 = var11 - var3.position6.x;
      double var19 = var13 - var3.position6.z;
      float var21 = (float)Math.sqrt(var17 * var17 + var19 * var19);
      float var22 = var21 / var5;
      float var23 = (float)(var15 - var3.position6.y);
      float var24 = sampleNoise(var11, var15, var13, var7);
      float var25 = var23 + TEXT_290 * var24;
      float var26 = var22 + TEXT_291 * var24;
      float var27 = Math.min(TEXT_292, Math.max(0.0F, var5 - var21) * TEXT_293);
      float var28 = var27 > TEXT_294 ? 1.0F - smoothstep(var27 * TEXT_295, var27, var25) : 0.0F;
      float var29 = TEXT_296 * smoothstep(0.0F, TEXT_297, var23) * var28 * (1.0F - smoothstep(TEXT_298, TEXT_299, var26));
      float var30 = TEXT_300 + TEXT_301 * sampleNoise(var11 * TEXT_302 + TEXT_303, var15 * TEXT_304, var13 * TEXT_305 - TEXT_306, var7 * TEXT_307);
      float var31 = var6 * var29 * var30;
      float var32 = Math.min(var22, 1.0F);
      float var33 = var21 > value21 ? (float)(var17 / var21) : 0.0F;
      float var34 = var21 > value22 ? (float)(var19 / var21) : 0.0F;
      float var35 = TEXT_308 + var33 * var32 * TEXT_309;
      float var36 = TEXT_310 + var34 * var32 * TEXT_311;
      float var37 = (float)Math.atan2(var19, var17);
      int var38 = Math.floorMod(Math.round(var37 / value23 * TEXT_312), 48);
      int var39 = this.autoColorUnder.getValue() ? this.counts[var38] : this.getGlowColor();
      this.addVertex(
         var1,
         var2,
         (float)(var11 - var4.x),
         (float)(var15 - var4.y),
         (float)(var13 - var4.z),
         var35,
         var36,
         ColorHelper.toVector4f(scaleAlpha(var39, var31))
      );
   }

   private void renderLightning(WorldRenderEvent var1) {
      if (!this.jumpRingList.isEmpty()) {
         Vec3 var2 = mc.gameRenderer.mainCamera().position();
         Matrix4f var3 = var1.getPoseStack().last().pose();
         Vector4f var4 = ColorHelper.toVector4f(this.getGlowColor());
         BufferBuilder var5 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var6 = 0;
         long var7 = System.currentTimeMillis();
         float var9 = (float)(var7 % TEXT_192) / TEXT_193;
         Iterator var10 = this.jumpRingList.iterator();

         while (var10.hasNext()) {
            JumpCircle.JumpRing var11 = (JumpCircle.JumpRing)var10.next();
            float var12 = (float)(var7 - var11.time2) / TEXT_194;
            if (var12 >= 1.0F) {
               var10.remove();
            } else {
               float var13 = this.easingFunction(Mth.clamp(var12 / TEXT_195, 0.0F, 1.0F));
               float var14 = 1.0F - this.easingFunction(Mth.clamp(var12 / TEXT_196, 0.0F, 1.0F));
               float var15 = this.easingFunction(Mth.clamp((var12 - TEXT_197) / TEXT_198, 0.0F, 1.0F));
               float var16 = var13 >= 1.0F ? TEXT_199 + TEXT_200 * Mth.sin(var9 * TEXT_201 + var11.value) : 1.0F;
               float var17 = (1.0F - var15) * var16;
               if (!(var17 <= TEXT_202) && !(var13 <= TEXT_203)) {
                  for (JumpCircleTrail var19 : var11.jumpCircleTrailList) {
                     Vec3[] var20 = var19.positions;
                     int var21 = var20.length - 1;
                     float var22 = Mth.clamp((var13 - var19.value) / (1.0F - var19.value), 0.0F, 1.0F);
                     if (!(var22 <= TEXT_204)) {
                        float var23 = var22 * var21;

                        for (int var24 = 0; var24 < var21 && !(var23 <= var24); var24++) {
                           float var25 = Mth.clamp(var23 - var24, 0.0F, 1.0F);
                           boolean var26 = var25 < 1.0F;
                           Vec3 var27 = var26 ? var20[var24].lerp(var20[var24 + 1], var25) : var20[var24 + 1];
                           float var28 = (float)var24 / var21;
                           float var29 = var28 + var25 / var21;
                           float var30 = Mth.lerp(var28, TEXT_205, TEXT_206) * this.radius.getValue();
                           float var31 = Mth.lerp(var29, TEXT_207, TEXT_208) * this.radius.getValue();
                           float var32 = Mth.lerp((var28 + var29) * TEXT_209, 1.0F, TEXT_210);
                           float var33 = var26 ? TEXT_211 : 1.0F;
                           float var34 = var17 * var32 * var4.w * (1.0F + var14 * TEXT_212) * var33;
                           float var35 = var26 ? 1.0F : Math.min(var28 * TEXT_213, 1.0F);
                           Vector4f var36 = new Vector4f(
                              Mth.lerp(var35, 1.0F, var4.x), Mth.lerp(var35, 1.0F, var4.y), Mth.lerp(var35, 1.0F, var4.z), Mth.clamp(var34, 0.0F, 1.0F)
                           );
                           if (var30 > TEXT_214 && var31 > TEXT_215) {
                              var6 += this.renderRing(var5, var3, var11.position2, var2, var20[var24], var27, var30, var31, var36);
                           }
                        }
                     }
                  }
               }
            }
         }

         this.drawMesh(var5, var6, this.pipeline7);
      }
   }

   private int drawRing(BufferBuilder var1, Matrix4f var2, JumpCircle.JumpRingWave var3, Vec3 var4, float var5, float var6, int var7, int var8) {
      int var9 = var3.count4;
      int var10 = var7 * var9 + var8;
      int var11 = var7 * var9 + var8 + 1;
      int var12 = (var7 + 1) * var9 + var8 + 1;
      int var13 = (var7 + 1) * var9 + var8;
      boolean var14 = var3.enableds[var10];
      boolean var15 = var3.enableds[var11];
      boolean var16 = var3.enableds[var12];
      boolean var17 = var3.enableds[var13];
      if (var14 && var15 && var16 && var17) {
         return 0;
      }

      float var18 = var3.values[var10];
      float var19 = var3.values[var11];
      float var20 = var3.values[var12];
      float var21 = var3.values[var13];
      float var22 = var3.values2[var10];
      float var23 = var3.values2[var11];
      float var24 = var3.values2[var12];
      float var25 = var3.values2[var13];
      if (var14 || var15 || var16 || var17) {
         float var26 = value19;
         if (!var14) {
            var26 = Math.max(var26, var18);
         }

         if (!var15) {
            var26 = Math.max(var26, var19);
         }

         if (!var16) {
            var26 = Math.max(var26, var20);
         }

         if (!var17) {
            var26 = Math.max(var26, var21);
         }

         if (var14) {
            var18 = var26;
         }

         if (var15) {
            var19 = var26;
         }

         if (var16) {
            var20 = var26;
         }

         if (var17) {
            var21 = var26;
         }
      }

      float var34 = Math.min(Math.min(var18, var19), Math.min(var20, var21));
      float var27 = Math.max(Math.max(var18, var19), Math.max(var20, var21));
      int var28 = Mth.clamp((int)Math.ceil((var27 - var34) / TEXT_275), 1, 8);
      boolean var29 = Math.abs(var18 - var21) + Math.abs(var19 - var20) >= Math.abs(var18 - var19) + Math.abs(var21 - var20);
      byte var30 = 0;

      for (int var31 = 0; var31 < var28; var31++) {
         float var32 = (float)var31 / var28;
         float var33 = (float)(var31 + 1) / var28;
         if (var29) {
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, var32, 0.0F, var18, var22);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, var32, 1.0F, var21, var25);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, var33, 1.0F, var20, var24);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, var33, 0.0F, var19, var23);
         } else {
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var32, var18, var22);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var33, var21, var25);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var33, var20, var24);
            this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var32, var19, var23);
         }

         var30 += 4;
      }

      return var30;
   }

   private float applyEasing(float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      if (this.typeAnimations.matchesOption(BACK2)) {
         return easeOutBack2(var2);
      } else {
         return this.typeAnimations.matchesOption(OBYCHNAYA2) ? var2 : easeOutBack(var2);
      }
   }

   private static void writeColor(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / TEXT_355;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / TEXT_356;
      var0[var1 + 2] = (var2 & 0xFF) / TEXT_357;
      var0[var1 + 3] = 1.0F;
   }

   private List<float[]> collectPoints(Entity var1, double var2, double var4, double var6, float var8) {
      ArrayList var9 = new ArrayList();
      double var10 = var8 + TEXT_248;
      int var12 = Mth.floor(var2 - var10);
      int var13 = Mth.floor(var2 + var10);
      int var14 = Mth.floor(var6 - var10);
      int var15 = Mth.floor(var6 + var10);
      int var16 = Mth.floor(var4) - 1;
      int var17 = Mth.floor(var4) + 2;
      MutableBlockPos var18 = new MutableBlockPos();

      for (int var19 = var12; var19 <= var13; var19++) {
         for (int var20 = var14; var20 <= var15; var20++) {
            float var21 = this.raycastGround(var1, var19 + TEXT_249, var20 + TEXT_250, var4);
            if (var21 - var4 <= TEXT_251) {
               for (int var22 = var16; var22 <= var17; var22++) {
                  var18.set(var19, var22, var20);
                  VoxelShape var23 = mc.level.getBlockState(var18).getCollisionShape(mc.level, var18);
                  if (isFullBlock(var23)) {
                     for (Direction var27 : directions) {
                        var18.set(var19 + var27.getStepX(), var22, var20 + var27.getStepZ());
                        VoxelShape var28 = mc.level.getBlockState(var18).getCollisionShape(mc.level, var18);
                        boolean var29 = var28.isEmpty() || !isFullBlock(var28);
                        var18.set(var19, var22, var20);
                        if (var29) {
                           double var30 = var19 + TEXT_252 + var27.getStepX() * TEXT_253;
                           double var32 = var20 + TEXT_254 + var27.getStepZ() * TEXT_255;
                           if (!((var2 - var30) * var27.getStepX() + (var6 - var32) * var27.getStepZ() <= 0.0)) {
                              float var34;
                              float var35;
                              float var36;
                              float var37;
                              if (var27.getStepZ() != 0) {
                                 var34 = var19;
                                 var36 = var19 + 1;
                                 var35 = var37 = (float)(var20 + (var27 == Direction.SOUTH ? 1.0 : 0.0) + var27.getStepZ() * TEXT_256);
                              } else {
                                 var35 = var20;
                                 var37 = var20 + 1;
                                 var34 = var36 = (float)(var19 + (var27 == Direction.EAST ? 1.0 : 0.0) + var27.getStepX() * TEXT_257);
                              }

                              double var38 = Mth.clamp(var2, Math.min(var34, var36), Math.max(var34, var36)) - var2;
                              double var40 = Mth.clamp(var6, Math.min(var35, var37), Math.max(var35, var37)) - var6;
                              if (!(var38 * var38 + var40 * var40 > var10 * var10)) {
                                 var9.add(new float[]{var34, var35, var36, var37, var22});
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (TEXT_232 - 2.0F * var3);
   }

   private static float easeOutBack2(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = TEXT_152;
      float var2 = var1 + 1.0F;
      return 1.0F + var2 * (float)Math.pow(var0 - 1.0F, TEXT_153) + var1 * (float)Math.pow(var0 - 1.0F, TEXT_154);
   }

   private static float easeOutCirc(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return (float)Math.sqrt(1.0 - Math.pow(var0 - 1.0F, TEXT_124));
   }

   private int getGlowColor() {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorSvecheniya.getValue();
   }

   private void render(WorldRenderEvent var1) {
      if (!this.jumpCircleEffectList.isEmpty()) {
         if (this.abstractTexture == null) {
            this.abstractTexture = mc.getTextureManager().getTexture(identifier);
         }

         if (this.abstractTexture != null) {
            float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            float var3 = ((float)mc.level.getGameTime() + var2) * TEXT_155;
            Vec3 var4 = mc.gameRenderer.mainCamera().position();
            Matrix4f var5 = var1.getPoseStack().last().pose();
            boolean var6 = this.iskazhenie.getValue();
            BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            byte var8 = 0;
            Iterator var9 = this.jumpCircleEffectList.iterator();

            while (var9.hasNext()) {
               JumpCircle.JumpCircleEffect var10 = (JumpCircle.JumpCircleEffect)var9.next();
               long var11 = System.currentTimeMillis() - var10.time3 - var10.time4;
               if (var11 >= 0L) {
                  float var13 = (float)var11 / TEXT_156;
                  if (var13 >= 1.0F) {
                     var9.remove();
                  } else {
                     float var14 = Mth.clamp(var13 / TEXT_157, 0.0F, 1.0F);
                     float var15 = Mth.clamp((var13 - TEXT_158) / TEXT_159, 0.0F, 1.0F);
                     float var16 = this.easingFunction(var14);
                     float var17 = this.easingFunction(var15);
                     float var18 = this.easeOutCubicLocal(Mth.clamp(var13 / TEXT_160, 0.0F, 1.0F));
                     float var19 = Mth.sin(var14 * value11) * TEXT_161;
                     float var20 = Mth.sin(Mth.clamp((var13 - TEXT_162) / TEXT_163, 0.0F, 1.0F) * value12) * TEXT_164;
                     float var21 = var16 * (1.0F - var17) * var10.value5;
                     float var22 = TEXT_165 + var18 * TEXT_166 + var19 + var20 + var17 * TEXT_167 + var10.value6;
                     float var23 = this.radius.getValue() * TEXT_168;
                     float var24 = var23 * var22;
                     float var25 = var6 ? var24 * TEXT_169 : var24;
                     Vector4f var26 = ColorHelper.toVector4f(this.getGlowColor());
                     Vector4f var27 = new Vector4f(var26.x, var26.y, var26.z, var26.w * var21);
                     float var28 = var6 ? 0.0F : (float)Math.toRadians(var3 + var13 * TEXT_170 + (float)var10.time4 * TEXT_171);
                     this.renderQuad(var7, var5, var10.position4, var4, var25, var25, var28, var27);
                     var8 += 4;
                  }
               }
            }

            MeshData var44 = var7.build();
            if (var44 != null) {
               if (var8 == 0) {
                  var44.close();
               } else {
                  RenderPass var45 = null;
                  GpuBuffer var12 = null;
                  GpuBuffer var46 = null;

                  try {
                     RenderTarget var47 = mc.gameRenderer.mainRenderTarget();
                     CommandEncoder var48 = RenderSystem.getDevice().createCommandEncoder();
                     float var49 = (float)(System.currentTimeMillis() % TEXT_172) / TEXT_173;
                     float var50 = Math.max(1.0F, mc.getWindow().getScreenHeight());
                     float var51 = TEXT_174 * (2.0F * (float)mc.mouseHandler.xpos() - mc.getWindow().getScreenWidth()) / var50;
                     float var52 = TEXT_175
                        * (2.0F * (mc.getWindow().getScreenHeight() - (float)mc.mouseHandler.ypos()) - mc.getWindow().getScreenHeight())
                        / var50;
                     DrawState var53 = var44.drawState();
                     int var54 = var53.indexCount();
                     AutoStorageIndexBuffer var55 = RenderSystem.getSequentialBuffer(var53.primitiveTopology());
                     GpuBuffer var56 = var55.getBuffer(var54);
                     IndexType var57 = var55.type();
                     var12 = RenderSystem.getDevice().createBuffer(() -> JUMPCIRCLEVERTICES, 32, var44.vertexBuffer());
                     if (var6) {
                        TextureTarget var58 = this.getTextureTarget(var47);
                        var48.copyTextureToTexture(var47.getColorTexture(), var58.getColorTexture(), 0, 0, 0, 0, 0, var47.width, var47.height);
                        MemoryStack var59 = MemoryStack.stackPush();

                        try {
                           ByteBuffer var62 = Std140Builder.onStack(var59, 32)
                              .putVec2(var47.width, var47.height)
                              .putFloat(this.strengthIskazheniya.getValue())
                              .putFloat(var49)
                              .putVec2(var51, var52)
                              .align(16)
                              .get();
                           var46 = RenderSystem.getDevice().createBuffer(() -> JUMPCIRCLEDISTORTIONUNIFORMS, 128, var62);
                        } catch (Throwable var42) {
                           if (var59 != null) {
                              try {
                                 var59.close();
                              } catch (Throwable var39) {
                                 var42.addSuppressed(var39);
                              }
                           }

                           throw var42;
                        }

                        if (var59 != null) {
                           var59.close();
                        }

                        RenderPass var60 = var48.createRenderPass(
                           () -> JUMPCIRCLEDISTORTION, var47.getColorTextureView(), Optional.empty(), var47.getDepthTextureView(), OptionalDouble.empty()
                        );

                        try {
                           RenderSystem.bindDefaultUniforms(var60);
                           var60.bindTexture(SCENESAMPLER3, var58.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                           var60.setUniform(JUMPDISTORTION2, var46);
                           var60.setPipeline(this.pipeline4);
                           var60.setVertexBuffer(0, var12.slice());
                           var60.setIndexBuffer(var56, var57);
                           var60.drawIndexed(1, 0, var54, 0, 0);
                        } catch (Throwable var41) {
                           if (var60 != null) {
                              try {
                                 var60.close();
                              } catch (Throwable var38) {
                                 var41.addSuppressed(var38);
                              }
                           }

                           throw var41;
                        }

                        if (var60 != null) {
                           var60.close();
                        }

                        RenderPass var61 = var48.createRenderPass(
                           () -> JUMPCIRCLEDISTORTIONGLOW, var47.getColorTextureView(), Optional.empty(), var47.getDepthTextureView(), OptionalDouble.empty()
                        );

                        try {
                           RenderSystem.bindDefaultUniforms(var61);
                           var61.setPipeline(this.pipeline5);
                           var61.setVertexBuffer(0, var12.slice());
                           var61.setIndexBuffer(var56, var57);
                           var61.drawIndexed(1, 0, var54, 0, 0);
                        } catch (Throwable var40) {
                           if (var61 != null) {
                              try {
                                 var61.close();
                              } catch (Throwable var37) {
                                 var40.addSuppressed(var37);
                              }
                           }

                           throw var40;
                        }

                        if (var61 != null) {
                           var61.close();
                        }
                     }

                     if (!var6) {
                        var45 = var48.createRenderPass(
                           () -> JUMPCIRCLE3, var47.getColorTextureView(), Optional.empty(), var47.getDepthTextureView(), OptionalDouble.empty()
                        );
                        RenderSystem.bindDefaultUniforms(var45);
                        var45.bindTexture(SAMPLER05, this.abstractTexture.getTextureView(), this.abstractTexture.getSampler());
                        var45.setPipeline(this.pipeline);
                        var45.setVertexBuffer(0, var12.slice());
                        var45.setIndexBuffer(var56, var57);
                        var45.drawIndexed(var54, 1, 0, 0, 0);
                     }
                  } finally {
                     if (var45 != null) {
                        var45.close();
                     }

                     if (var12 != null) {
                        var12.close();
                     }

                     if (var46 != null) {
                        var46.close();
                     }

                     var44.close();
                  }
               }
            }
         }
      }
   }

   private int drawArc(BufferBuilder var1, Matrix4f var2, Vec3 var3, JumpCircle.JumpCircleArc var4) {
      float var5 = var4.value2 * TEXT_104;
      float var6 = (float)Math.toRadians(var4.value3);
      int var7 = var4.count2;
      float var8 = var4.value4;
      Vector4f var9 = ColorHelper.toVector4f(this.getRingColor(var7, var8));
      Vector4f var10 = ColorHelper.toVector4f(this.getRingColor(var7 + 324, var8));
      Vector4f var11 = ColorHelper.toVector4f(this.getRingColor(var7 + 648, var8));
      Vector4f var12 = ColorHelper.toVector4f(this.getRingColor(var7 + 972, var8));
      float var13 = Mth.cos(var6);
      float var14 = Mth.sin(var6);
      float var15 = (float)(var4.position3.y - var3.y) + TEXT_105;
      this.renderRingSegment(var1, var2, var4.position3, var3, -var5, -var5, var15, var13, var14, 0.0F, 0.0F, var9);
      this.renderRingSegment(var1, var2, var4.position3, var3, -var5, var5, var15, var13, var14, 0.0F, 1.0F, var10);
      this.renderRingSegment(var1, var2, var4.position3, var3, var5, var5, var15, var13, var14, 1.0F, 1.0F, var11);
      this.renderRingSegment(var1, var2, var4.position3, var3, var5, -var5, var15, var13, var14, 1.0F, 0.0F, var12);
      return 4;
   }

   private int addQuad(BufferBuilder var1, Matrix4f var2, JumpCircle.JumpRingWave var3, Vec3 var4, float var5, float var6, int var7, int var8) {
      int var9 = var3.count4;
      int var10 = var7 * var9 + var8;
      int var11 = var7 * var9 + var8 + 1;
      int var12 = (var7 + 1) * var9 + var8 + 1;
      int var13 = (var7 + 1) * var9 + var8;
      boolean var14 = var3.enableds[var10];
      boolean var15 = var3.enableds[var11];
      boolean var16 = var3.enableds[var12];
      boolean var17 = var3.enableds[var13];
      if (var14 && var15 && var16 && var17) {
         return 0;
      }

      float var18 = var3.values[var10];
      float var19 = var3.values[var11];
      float var20 = var3.values[var12];
      float var21 = var3.values[var13];
      float var22 = var3.values2[var10];
      float var23 = var3.values2[var11];
      float var24 = var3.values2[var12];
      float var25 = var3.values2[var13];
      if (var14 || var15 || var16 || var17) {
         float var26 = value20;
         if (!var14) {
            var26 = Math.max(var26, var18);
         }

         if (!var15) {
            var26 = Math.max(var26, var19);
         }

         if (!var16) {
            var26 = Math.max(var26, var20);
         }

         if (!var17) {
            var26 = Math.max(var26, var21);
         }

         if (var14) {
            var18 = var26;
         }

         if (var15) {
            var19 = var26;
         }

         if (var16) {
            var20 = var26;
         }

         if (var17) {
            var21 = var26;
         }
      }

      float var34 = Math.min(Math.min(var18, var19), Math.min(var20, var21));
      float var27 = Math.max(Math.max(var18, var19), Math.max(var20, var21));
      int var28 = Mth.clamp((int)Math.ceil((var27 - var34) / TEXT_276), 1, 8);
      boolean var29 = Math.abs(var18 - var21) + Math.abs(var19 - var20) >= Math.abs(var18 - var19) + Math.abs(var21 - var20);
      byte var30 = 0;

      for (int var31 = 0; var31 < var28; var31++) {
         float var32 = (float)var31 / var28;
         float var33 = (float)(var31 + 1) / var28;
         if (var29) {
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var32, 0.0F, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var32, 1.0F, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var33, 1.0F, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var33, 0.0F, var18, var19, var20, var21, var22, var23, var24, var25);
         } else {
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var32, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var33, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var33, var18, var19, var20, var21, var22, var23, var24, var25);
            this.drawRingWave(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var32, var18, var19, var20, var21, var22, var23, var24, var25);
         }

         var30 += 4;
      }

      return var30;
   }

   private static boolean isWithinLimit(double var0) {
      return Double.isFinite(var0) && Math.abs(var0) <= amount7;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (!this.jumpRingWaveList.isEmpty()) {
         long var2 = System.currentTimeMillis();
         long var4 = this.getLifetimeMs();
         this.jumpRingWaveList.removeIf(var4x -> var2 - var4x.time6 >= var4 || var4x.canSpawn(var2));
         if (!this.jumpRingWaveList.isEmpty()) {
            if (this.abstractTexture2 == null) {
               this.abstractTexture2 = mc.getTextureManager().getTexture(identifier2);
            }

            for (int var6 = 0; var6 <= 48; var6++) {
               this.counts[var6] = ColorHelper.getRainbowColor((int)(var6 * TEXT_318 / TEXT_319));
            }

            Vec3 var35 = mc.gameRenderer.mainCamera().position();
            Matrix4f var7 = var1.getPoseStack().last().pose();
            BufferBuilder var8 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var9 = 0;

            for (JumpCircle.JumpRingWave var11 : this.jumpRingWaveList) {
               float var12 = Mth.clamp((float)(var2 - var11.time6) / (float)var4, 0.0F, 1.0F);
               float var13 = easeOutCubic(var12) * var11.value8;
               float var14 = (float)Math.sin(var12 * amount6) * var11.getAlpha(var2);
               if (!(var13 <= TEXT_320) && !(var14 <= TEXT_321)) {
                  double var15 = var11.position6.x;
                  double var17 = var11.position6.z;
                  double var19 = var13 * var13;
                  int var21 = Math.max(0, (int)Math.floor((var15 - var13 - var11.amount2) / var11.amount4));
                  int var22 = Math.max(0, (int)Math.floor((var17 - var13 - var11.amount3) / var11.amount4));
                  int var23 = Math.min(var11.count4 - 2, (int)Math.ceil((var15 + var13 - var11.amount2) / var11.amount4));
                  int var24 = Math.min(var11.count4 - 2, (int)Math.ceil((var17 + var13 - var11.amount3) / var11.amount4));

                  for (int var25 = var21; var25 <= var23; var25++) {
                     double var26 = var11.amount2 + var25 * var11.amount4;

                     for (int var28 = var22; var28 <= var24; var28++) {
                        double var29 = var11.amount3 + var28 * var11.amount4;
                        double var31 = Mth.clamp(var15, var26, var26 + var11.amount4) - var15;
                        double var33 = Mth.clamp(var17, var29, var29 + var11.amount4) - var17;
                        if (!(var31 * var31 + var33 * var33 >= var19)) {
                           var9 += this.addQuad(var8, var7, var11, var35, var13, var14, var25, var28);
                        }
                     }
                  }

                  float var36 = (float)(var2 - var11.time6) / TEXT_322;

                  for (float[] var27 : var11.valuesList) {
                     var9 += this.drawWave(var8, var7, var11, var35, var13, var14, var36, var27);
                  }
               }
            }

            this.flushMesh(var8, var9);
         }
      }
   }

   private static int scaleColor(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorHelper.packArgb(
         (int)(ColorHelper.getRed(var0) * var1),
         (int)(ColorHelper.getGreen(var0) * var1),
         (int)(ColorHelper.getBlue(var0) * var1),
         ColorHelper.getAlpha(var0)
      );
   }

   private float easingFunction(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * TEXT_323 - TEXT_324) + TEXT_325);
   }

   private void renderWaves(WorldRenderEvent var1) {
      float var2 = Math.max(1.0F, this.time8.getValue());
      long var3 = System.currentTimeMillis();
      this.jumpCircleWaveList.removeIf(var3x -> (float)(var3 - var3x.time5) / var2 > 1.0F || !isFinite(var3x.position5));
      if (!this.jumpCircleWaveList.isEmpty()) {
         this.render(var1, var2);
      }
   }

   private static boolean isFullBlock(VoxelShape var0) {
      return !var0.isEmpty() && net.minecraft.world.level.block.Block.isShapeFullBlock(var0);
   }

   private void renderRing(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, Vector4f var8, Vector4f var9, Vector4f var10, Vector4f var11
   ) {
      float var12 = Mth.cos(var7);
      float var13 = Mth.sin(var7);
      float var14 = (float)(var3.y - var4.y) + TEXT_119 + var6;
      this.renderRingSegment(var1, var2, var3, var4, -var5, -var5, var14, var12, var13, 0.0F, 0.0F, var8);
      this.renderRingSegment(var1, var2, var3, var4, -var5, var5, var14, var12, var13, 0.0F, 1.0F, var9);
      this.renderRingSegment(var1, var2, var3, var4, var5, var5, var14, var12, var13, 1.0F, 1.0F, var10);
      this.renderRingSegment(var1, var2, var3, var4, var5, -var5, var14, var12, var13, 1.0F, 0.0F, var11);
   }

   private static float easeOutCubic(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void render(WorldRenderEvent var1, float var2) {
      RenderTarget var3 = mc.gameRenderer.mainRenderTarget();
      if (var3 != null
         && var3.getColorTexture() != null
         && var3.getDepthTexture() != null
         && !var3.getDepthTexture().isClosed()
         && var3.width > 0
         && var3.height > 0) {
         Vec3 var4 = var1.getPosition();
         this.matrix.set(var1.getMatrix()).mul(var1.getMatrix2()).invert();
         long var5 = System.currentTimeMillis();
         float var7 = TEXT_327 * this.strengthVolny.getValue();
         float var8 = (float)var3.width / Math.max(1, var3.height);
         boolean var9 = this.glowVolny.getValue();
         boolean var10 = this.useSingleColor();
         int var11 = var10 ? this.getColor(0) : 0;
         this.resizeTarget(var3.width, var3.height);
         CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
         var12.copyTextureToTexture(var3.getColorTexture(), this.textureTarget2.getColorTexture(), 0, 0, 0, 0, 0, var3.width, var3.height);
         MemoryStack var13 = MemoryStack.stackPush();

         label152: {
            try {
               Std140Builder var14 = Std140Builder.onStack(var13, 1648);
               int var15 = 0;
               float var16 = 0.0F;
               float[] var17 = new float[128];
               float[] var18 = new float[256];

               for (JumpCircle.JumpCircleWave var20 : this.jumpCircleWaveList) {
                  if (var15 >= 16) {
                     break;
                  }

                  float var21 = (float)(var5 - var20.time5) / var2;
                  if (!(var21 < 0.0F) && !(var21 >= 1.0F) && isFinite(var20.position5)) {
                     float var22 = this.applyEasing(var21);
                     float var23 = Mth.clamp(var21 / TEXT_328, 0.0F, 1.0F);
                     float var24 = Mth.clamp((1.0F - var21) / TEXT_329, 0.0F, 1.0F);
                     float var25 = var23 * var24;
                     float var26 = var20.value7 * TEXT_330;
                     float var27 = Math.max(TEXT_331, var26 * this.thicknessVolny.getValue() / 2.0F);
                     int var28 = var15 * 8;
                     var17[var28] = (float)(var20.position5.x - var4.x);
                     var17[var28 + 1] = (float)(var20.position5.y - var4.y);
                     var17[var28 + 2] = (float)(var20.position5.z - var4.z);
                     var17[var28 + 3] = var22 * var26;
                     var17[var28 + 4] = var27;
                     var17[var28 + 5] = var7 * var25;
                     var17[var28 + 6] = var26;
                     var17[var28 + 7] = var25;
                     int var29 = var15 * 16;
                     if (var10) {
                        writeColor(var18, var29, var11);
                        writeColor(var18, var29 + 4, var11);
                        writeColor(var18, var29 + 8, var11);
                        writeColor(var18, var29 + 12, var11);
                     } else {
                        int var30 = (int)var16;
                        writeColor(var18, var29, this.getColor(var30));
                        writeColor(var18, var29 + 4, this.getColor(90 + var30));
                        writeColor(var18, var29 + 8, this.getColor(180 + var30));
                        writeColor(var18, var29 + 12, this.getColor(270 + var30));
                     }

                     var16 += TEXT_332 * (1.0F - var21);
                     var15++;
                  }
               }

               if (var15 == 0) {
                  break label152;
               }

               var14.putVec4(var15, var8, (float)(var5 % TEXT_333) / TEXT_334, this.turbulentnost.getValue() ? TEXT_335 * this.strengthTurbulentnosti.getValue() : 0.0F);
               var14.putVec4(
                  Mth.clamp(this.strengthTsveta.getValue() / TEXT_336, 0.0F, 1.0F), Mth.clamp(1.0F + this.nasyschennost.getValue(), 0.0F, 2.0F), var9 ? 1.0F : 0.0F, TEXT_337
               );
               var14.putVec4(
                  Mth.clamp(this.heightSvecheniya.getValue() / TEXT_338, TEXT_339, TEXT_340),
                  Mth.clamp(this.widthSvecheniya.getValue() / TEXT_341, TEXT_342, TEXT_343),
                  Mth.clamp(this.strengthTsvetaSvecheniya.getValue() / TEXT_344, 0.0F, 1.0F),
                  Mth.clamp(this.opacitySvecheniya.getValue() / TEXT_345, 0.0F, 1.0F)
               );
               var14.putMat4f(this.matrix);

               for (int var37 = 0; var37 < 32; var37++) {
                  int var40 = var37 * 4;
                  var14.putVec4(var17[var40], var17[var40 + 1], var17[var40 + 2], var17[var40 + 3]);
               }

               for (int var38 = 0; var38 < 64; var38++) {
                  int var41 = var38 * 4;
                  var14.putVec4(var18[var41], var18[var41 + 1], var18[var41 + 2], var18[var41 + 3]);
               }

               ByteBuffer var39 = var14.get();
               GpuBuffer var42 = RenderSystem.getDevice().createBuffer(() -> JUMPFLEXWAVEUNIFORMS, 128, var39);

               try {
                  RenderPass var43 = var12.createRenderPass(() -> JUMPFLEXWAVE, var3.getColorTextureView(), Optional.empty());

                  try {
                     var43.setPipeline(this.pipeline8);
                     var43.bindTexture(SCENESAMPLER4, this.textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var43.bindTexture(DEPTHSAMPLER2, var3.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var43.setUniform(JUMPFLEX2, var42);
                     var43.draw(3, 1, 0, 0);
                  } catch (Throwable var34) {
                     if (var43 != null) {
                        try {
                           var43.close();
                        } catch (Throwable var33) {
                           var34.addSuppressed(var33);
                        }
                     }

                     throw var34;
                  }

                  if (var43 != null) {
                     var43.close();
                  }
               } catch (Throwable var35) {
                  if (var42 != null) {
                     try {
                        var42.close();
                     } catch (Throwable var32) {
                        var35.addSuppressed(var32);
                     }
                  }

                  throw var35;
               }

               if (var42 != null) {
                  var42.close();
               }
            } catch (Throwable var36) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var31) {
                     var36.addSuppressed(var31);
                  }
               }

               throw var36;
            }

            if (var13 != null) {
               var13.close();
            }

            return;
         }

         if (var13 != null) {
            var13.close();
         }
      }
   }

   private void render15(WorldRenderEvent var1) {
      if (!this.jumpCircleEffectList.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var3 = ((float)mc.level.getGameTime() + var2) * TEXT_176;
         Vec3 var4 = mc.gameRenderer.mainCamera().position();
         Matrix4f var5 = var1.getPoseStack().last().pose();
         BufferBuilder var6 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         byte var7 = 0;
         Iterator var8 = this.jumpCircleEffectList.iterator();

         while (var8.hasNext()) {
            JumpCircle.JumpCircleEffect var9 = (JumpCircle.JumpCircleEffect)var8.next();
            long var10 = System.currentTimeMillis() - var9.time3 - var9.time4;
            if (var10 >= 0L) {
               float var12 = (float)var10 / TEXT_177;
               if (var12 >= 1.0F) {
                  var8.remove();
               } else {
                  float var13 = Mth.clamp(var12 / TEXT_178, 0.0F, 1.0F);
                  float var14 = Mth.clamp((var12 - TEXT_179) / TEXT_180, 0.0F, 1.0F);
                  float var15 = this.easingFunction(var13);
                  float var16 = this.easingFunction(var14);
                  float var17 = this.easeOutCubicLocal(Mth.clamp(var12 / TEXT_181, 0.0F, 1.0F));
                  float var18 = Mth.sin(var13 * value13) * TEXT_182;
                  float var19 = Mth.sin(Mth.clamp((var12 - TEXT_183) / TEXT_184, 0.0F, 1.0F) * value14) * TEXT_185;
                  float var20 = var15 * (1.0F - var16) * var9.value5;
                  float var21 = TEXT_186 + var17 * TEXT_187 + var18 + var19 + var16 * TEXT_188 + var9.value6;
                  float var22 = this.radius.getValue() * TEXT_189;
                  float var23 = var22 * var21;
                  Vector4f var24 = ColorHelper.toVector4f(this.getGlowColor());
                  Vector4f var25 = new Vector4f(var24.x, var24.y, var24.z, var24.w * var20);
                  float var26 = (float)Math.toRadians(var3 + var12 * TEXT_190 + (float)var9.time4 * TEXT_191);
                  this.renderQuad(var6, var5, var9.position4, var4, var23, var23, var26, var25);
                  var7 += 4;
               }
            }
         }

         this.drawMesh(var6, var7, this.pipeline6);
      }
   }

   private int drawWave(BufferBuilder var1, Matrix4f var2, JumpCircle.JumpRingWave var3, Vec3 var4, float var5, float var6, float var7, float[] var8) {
      double var9 = var3.position6.x;
      double var11 = var3.position6.z;
      double var13 = Mth.clamp(var9, Math.min(var8[0], var8[2]), Math.max(var8[0], var8[2])) - var9;
      double var15 = Mth.clamp(var11, Math.min(var8[1], var8[3]), Math.max(var8[1], var8[3])) - var11;
      if (var13 * var13 + var15 * var15 >= var5 * var5 * TEXT_313) {
         return 0;
      }

      byte var17 = 0;

      for (int var18 = 0; var18 < 4; var18++) {
         float var19 = var18 / TEXT_314;
         float var20 = (var18 + 1) / TEXT_315;

         for (int var21 = 0; var21 < 6; var21++) {
            float var22 = var21 / TEXT_316;
            float var23 = (var21 + 1) / TEXT_317;
            this.renderRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var19, var22);
            this.renderRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var20, var22);
            this.renderRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var20, var23);
            this.renderRingWave(var1, var2, var3, var4, var5, var6, var7, var8, var19, var23);
            var17 += 4;
         }
      }

      return var17;
   }

   private void renderWave(
      BufferBuilder var1,
      Matrix4f var2,
      JumpCircle.JumpRingWave var3,
      Vec3 var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      double var13 = var3.amount2 + (var7 + var9) * var3.amount4;
      double var15 = var3.amount3 + (var8 + var10) * var3.amount4;
      double var17 = var11 + TEXT_264;
      double var19 = var13 - var3.position6.x;
      double var21 = var15 - var3.position6.z;
      float var23 = (float)Math.sqrt(var19 * var19 + var21 * var21);
      float var24 = var23 / Math.max(value15, var5);
      float var25 = Math.min(var24, 1.0F);
      float var26 = var23 > value16 ? (float)(var19 / var23) : 0.0F;
      float var27 = var23 > value17 ? (float)(var21 / var23) : 0.0F;
      float var28 = TEXT_265 + var26 * var25 * TEXT_266;
      float var29 = TEXT_267 + var27 * var25 * TEXT_268;
      float var30 = 1.0F - smoothstep(TEXT_269, TEXT_270, var11 - (float)var3.position6.y);
      float var31 = (TEXT_271 + TEXT_272 * var25) * (1.0F - smoothstep(TEXT_273, 1.0F, var24));
      float var32 = var6 * var12 * var30 * var31;
      float var33 = (float)Math.atan2(var21, var19);
      int var34 = Math.floorMod(Math.round(var33 / value18 * TEXT_274), 48);
      int var35 = this.autoColorUnder.getValue() ? this.counts[var34] : this.getGlowColor();
      this.addVertex(
         var1,
         var2,
         (float)(var13 - var4.x),
         (float)(var17 - var4.y),
         (float)(var15 - var4.z),
         var28,
         var29,
         ColorHelper.toVector4f(scaleAlpha(var35, var32))
      );
   }

   private void detectJump() {
      boolean var1 = mc.player.onGround();
      boolean var2 = mc.options.keyJump.isDown();
      boolean var3 = var2 && !this.enabled3 && var1;
      boolean var4 = this.enabled22 && !var1 && mc.player.getDeltaMovement().y > TEXT_225;
      if (var1 && !this.enabled22) {
         this.enabled4 = false;
      }

      if ((var3 || var4) && !this.enabled4) {
         this.spawnEffect();
         this.enabled4 = true;
      }

      this.enabled22 = var1;
      this.enabled3 = var2;
   }

   private void spawnWaves() {
      int var1 = 0;

      for (JumpCircle.JumpRingWave var3 : this.jumpRingWaveList) {
         if (!var3.enabled) {
            var1++;
         }
      }

      for (JumpCircle.JumpRingWave var5 : this.jumpRingWaveList) {
         if (var1 < 8) {
            break;
         }

         if (!var5.enabled) {
            var5.start();
            var1--;
         }
      }
   }

   private static int computeSegments(float var0) {
      float var1 = var0 + TEXT_228;
      return Math.max(24, Math.min(56, (int)Math.ceil(TEXT_229 * var1 * TEXT_230) + 1));
   }

   private void renderRings(WorldRenderEvent var1) {
      if (!this.jumpCircleRingList.isEmpty()) {
         long var2 = System.currentTimeMillis();
         float var4 = this.timeHealth2.getValue();
         this.jumpCircleRingList.removeIf(var3 -> (float)(var2 - var3.time) / var4 >= 1.0F);
         if (!this.jumpCircleRingList.isEmpty()) {
            Vec3 var5 = mc.gameRenderer.mainCamera().position();
            Matrix4f var6 = var1.getPoseStack().last().pose();
            float var7 = this.range.getValue();
            boolean var8 = this.glubokiySvet.getValue();
            String var9 = this.animation2.getModuleOption().getText();
            HashMap<Integer, List<JumpCircle.JumpCircleArc>> var10 = new HashMap<>();
            ArrayList<JumpCircle.JumpCircleArc> var11 = new ArrayList<>();

            for (JumpCircle.JumpCircleRing var13 : this.jumpCircleRingList) {
               float var14 = (float)(var2 - var13.time) / var4;
               float var15 = 1.0F - var14;
               float var16 = pingPong(1.0F - var15);
               float var17;
               float var18;
               float var19;
               switch (var9) {
                  case FADEINOUTROTATE2:
                     var17 = easeOutCirc(pingPong(1.0F - var15));
                     if (var15 < TEXT_84) {
                        var17 *= easeOutElastic(var17);
                     }

                     float var47 = var16;
                     var18 = (var15 > TEXT_85 ? easeOutBack(var47 * var47) : easeOutBack2(var47)) * var7;
                     var19 = (float)(easeOutElastic2(var47) * TEXT_86 / (1.0 + var47));
                     break;
                  case FADEINEXPONENT2:
                     var17 = easeInOut(var16);
                     float var22 = TEXT_87;
                     float var23 = var22 + 1.0F;
                     var18 = (float)(1.0 + var23 * Math.pow(var15 - 1.0, TEXT_88) + var22 * Math.pow(var15 - 1.0, TEXT_89)) * var7;
                     var19 = 0.0F;
                     break;
                  default:
                     var17 = var14 < TEXT_90 ? easeInOut(var16) : var16;
                     var18 = (1.0F - easeInOut(var14)) * var7;
                     var19 = (float)(easeOutElastic2(var16) * TEXT_91);
               }

               if (!(var17 < TEXT_92) && !(var18 < TEXT_93)) {
                  float var43 = (var15 + TEXT_94) % 1.0F;
                  if (var43 < 0.0F) {
                     var43++;
                  }

                  int var45 = Mth.clamp((int)Math.min(var43 * TEXT_95, TEXT_96), 0, 199);
                  int var48 = var13.count * 30;
                  JumpCircle.JumpCircleArc var50 = new JumpCircle.JumpCircleArc(var13.position, var18, var19, var17, var48, var45);
                  var10.computeIfAbsent(var45, var0 -> new ArrayList<>()).add(var50);
                  if (var8) {
                     var11.add(var50);
                  }
               }
            }

            for (Entry<Integer, List<JumpCircle.JumpCircleArc>> var31 : var10.entrySet()) {
               BufferBuilder var33 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var35 = 0;

               for (JumpCircle.JumpCircleArc var39 : var31.getValue()) {
                  var35 += this.drawArc(var33, var6, var5, var39);
               }

               this.drawMesh(var33, identifiers[var31.getKey()], var35);
            }

            if (var8) {
               for (JumpCircle.JumpCircleArc var32 : var11) {
                  float var34 = TEXT_97;
                  float var36 = easeInOut(var32.value4);
                  float var38 = Math.max(1.0F, TEXT_98 * var36);
                  float var40 = var32.value2 * var36 / TEXT_99;
                  float var41 = var32.value2 / TEXT_100;
                  float var42 = (float)Math.toRadians(var32.value3);
                  BufferBuilder var44 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                  byte var46 = 0;
                  int var49 = var32.count2;
                  int[] var51 = new int[]{
                     this.getRingColor(var49, 1.0F), this.getRingColor(var49 + 324, 1.0F), this.getRingColor(var49 + 648, 1.0F), this.getRingColor(var49 + 972, 1.0F)
                  };

                  for (int var24 = 1; var24 < (int)var38; var24++) {
                     float var25 = var24 / var38;
                     float var26 = Mth.lerp(var25 * ((var38 - 1.0F) / var38), var36 * var34, 0.0F);
                     if (!(var26 * TEXT_101 < 1.0F)) {
                        float var27 = var32.value2 + easeOutCirc(pingPong(var25 - TEXT_102 / var38)) * var41;
                        float var28 = var40 * var24 / var38 - var40 / var38;
                        this.renderRing(
                           var44,
                           var6,
                           var32.position3,
                           var5,
                           var27 * TEXT_103,
                           var28,
                           var42,
                           ColorHelper.toVector4f(scaleColor(var51[0], var26)),
                           ColorHelper.toVector4f(scaleColor(var51[1], var26)),
                           ColorHelper.toVector4f(scaleColor(var51[2], var26)),
                           ColorHelper.toVector4f(scaleColor(var51[3], var26))
                        );
                        var46 += 4;
                     }
                  }

                  this.drawMesh(var44, identifiers[var32.count3], var46);
               }
            }
         }
      }
   }

   private static float easeInOut(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < TEXT_121 ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow(TEXT_122 * var0 + 2.0F, TEXT_123) / 2.0F;
   }

   private static Identifier[] buildTextures() {
      Identifier[] var0 = new Identifier[200];

      for (int var1 = 0; var1 < 200; var1++) {
         var0[var1] = Identifier.fromNamespaceAndPath(DIMASIK, var1 + 1 + "");
      }

      return var0;
   }

   private void flushMesh(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> JUMPCIRCLE22, 32, var3.vertexBuffer());
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = this.abstractTexture2 != null ? this.abstractTexture2 : mc.getTextureManager().getTexture(identifier2);
               if (this.steklo.getValue()) {
                  TextureTarget var13 = this.getTextureTarget(var10);
                  var11.copyTextureToTexture(var10.getColorTexture(), var13.getColorTexture(), 0, 0, 0, 0, 0, var10.width, var10.height);
                  RenderPass var14 = var11.createRenderPass(
                     () -> JUMPCIRCLEZENITHGLASS, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var14);
                     var14.bindTexture(SAMPLER06, var13.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var14.setPipeline(this.pipeline3);
                     var14.setVertexBuffer(0, var4.slice());
                     var14.setIndexBuffer(var8, var9);
                     var14.drawIndexed(1, 0, var6, 0, 0);
                  } catch (Throwable var26) {
                     if (var14 != null) {
                        try {
                           var14.close();
                        } catch (Throwable var24) {
                           var26.addSuppressed(var24);
                        }
                     }

                     throw var26;
                  }

                  if (var14 != null) {
                     var14.close();
                  }
               }

               RenderPass var28 = var11.createRenderPass(
                  () -> JUMPCIRCLE2, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var28);
                  var28.bindTexture(SAMPLER07, var12.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var28.setPipeline(this.pipeline2);
                  var28.setVertexBuffer(0, var4.slice());
                  var28.setIndexBuffer(var8, var9);
                  var28.drawIndexed(var6, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var28 != null) {
                     try {
                        var28.close();
                     } catch (Throwable var23) {
                        var25.addSuppressed(var23);
                     }
                  }

                  throw var25;
               }

               if (var28 != null) {
                  var28.close();
               }
            } finally {
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   private void renderQuad(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, Vector4f var8) {
      float var9 = Mth.cos(var7);
      float var10 = Mth.sin(var7);
      this.renderSegment(var1, var2, var3, var4, -var5, -var6, var9, var10, 0.0F, 0.0F, var8);
      this.renderSegment(var1, var2, var3, var4, var5, -var6, var9, var10, 1.0F, 0.0F, var8);
      this.renderSegment(var1, var2, var3, var4, var5, var6, var9, var10, 1.0F, 1.0F, var8);
      this.renderSegment(var1, var2, var3, var4, -var5, var6, var9, var10, 0.0F, 1.0F, var8);
   }

   private static int scaleAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * var1);
      var2 = Mth.clamp(var2, 0, 255);
      return var2 << 24 | var0 & TEXT_233;
   }

   private float raycastGround(Entity var1, double var2, double var4, double var6) {
      double var8 = var6 + TEXT_238 + TEXT_239;

      for (int var10 = 0; var10 < 4; var10++) {
         BlockHitResult var11 = this.raycast(var1, var2, var4, var8, var6 - TEXT_240);
         if (var11.getType() != Type.BLOCK) {
            return (float)var6;
         }

         float var12 = (float)var11.getLocation().y;
         if (var11.isInside()) {
            double var13 = var6 + 1.0;
            BlockHitResult var15 = this.raycast(var1, var2, var4, var13, var6 - TEXT_241);
            if (var15.getType() != Type.BLOCK) {
               return (float)var6;
            }

            float var16 = (float)var15.getLocation().y;
            boolean var17 = var15.isInside();
            if (!var17 && var16 > var13 - TEXT_242) {
               BlockPos var18 = BlockPos.containing(var2, var13 + TEXT_243, var4);
               var17 = !mc.level.getBlockState(var18).getCollisionShape(mc.level, var18).isEmpty();
            }

            if (var17) {
               return (float)(var6 + TEXT_244 + TEXT_245);
            }

            var11 = var15;
            var12 = var16;
         }

         BlockPos var19 = var11.getBlockPos().below();
         boolean var14 = var12 - var6 > TEXT_246 && mc.level.getBlockState(var19).getCollisionShape(mc.level, var19).isEmpty();
         if (!var14) {
            return this.getGroundHeight(var11.getBlockPos(), var2, var4, var12);
         }

         var8 = var12 - TEXT_247;
      }

      return (float)var6;
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         if (this.abstractTexture == null) {
            this.abstractTexture = mc.getTextureManager().getTexture(identifier);
         }

         this.detectJump();
      } else {
         this.jumpCircleEffectList.clear();
         this.jumpRingList.clear();
         this.jumpCircleRingList.clear();
         this.jumpRingWaveList.clear();
         this.jumpCircleWaveList.clear();
         this.enabled22 = true;
         this.enabled3 = false;
         this.enabled4 = false;
      }
   }

   private int getColor(int var1) {
      if (this.modeTsvetaVolny.matchesOption(RADUGA3)) {
         float var5 = ((float)System.currentTimeMillis() / TEXT_346 + var1) % TEXT_347 / TEXT_348;
         if (var5 < 0.0F) {
            var5++;
         }

         return Color.HSBtoRGB(var5, 1.0F, 1.0F) | TEXT_349;
      } else if (!this.modeTsvetaVolny.matchesOption(KLIENT4) && this.modeTsvetaVolny.matchesOption(SVOY4)) {
         int var2 = this.colorVolny.getValue() | TEXT_350;
         int var3 = this.secondColor.getValue() ? this.colorVolny2.getValue() | TEXT_351 : var2;
         if (var2 == var3) {
            return var2;
         }

         int var4 = (int)((System.currentTimeMillis() / TEXT_352 + var1) % TEXT_353);
         if (var4 >= 180) {
            var4 = 360 - var4;
         }

         return ColorHelper.mixColors(var2, var3, var4 / TEXT_354);
      } else {
         return ColorHelper.getRainbowColor(
            ThemeManager.getThemeColor2(ThemeColor.MAIN), ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO), var1, 8
         );
      }
   }

   private static void smoothGrid(float[] var0, float[] var1, boolean[] var2, int var3) {
      float[] var4 = (float[])var0.clone();
      float[] var5 = (float[])var1.clone();

      for (int var6 = 0; var6 < var3; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            int var8 = var6 * var3 + var7;
            if (!var2[var8]) {
               float var9 = var4[var8];
               float var10 = var5[var8];

               for (int var11 = -1; var11 <= 1; var11++) {
                  for (int var12 = -1; var12 <= 1; var12++) {
                     if (var11 != 0 || var12 != 0) {
                        int var13 = var6 + var11;
                        int var14 = var7 + var12;
                        if (var13 >= 0 && var14 >= 0 && var13 < var3 && var14 < var3) {
                           int var15 = var13 * var3 + var14;
                           if (!var2[var15] && var4[var15] > var9 + TEXT_234) {
                              var9 = var4[var15];
                              var10 = Math.max(var10, var5[var15]);
                           }
                        }
                     }
                  }
               }

               var0[var8] = var9;
               var1[var8] = var10;
            }
         }
      }
   }

   private void drawMesh(BufferBuilder var1, int var2, RenderPipeline var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var2 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> JUMPSHAPEVERTICES, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var13 = var12.createRenderPass(
                  () -> JUMPSHAPE, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(var3);
                  var13.setVertexBuffer(0, var5.slice());
                  var13.setIndexBuffer(var9, var10);
                  var13.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private long getLifetimeMs() {
      return Math.round(this.timeHealth.getValue()) * TEXT_231;
   }

   private static float easeOutBack(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         float var1 = value10;
         return (float)(Math.pow(TEXT_148, TEXT_149 * var0) * Math.sin((var0 * TEXT_150 - TEXT_151) * var1) + 1.0);
      } else {
         return var0;
      }
   }

   private void renderRingSegment(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      Vec3 var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      Vector4f var12
   ) {
      float var13 = var5 * var8 - var6 * var9;
      float var14 = var5 * var9 + var6 * var8;
      this.addVertex(var1, var2, (float)(var3.x - var4.x) + var13, var7, (float)(var3.z - var4.z) + var14, var10, var11, var12);
   }

   private static float sampleNoise(double var0, double var2, double var4, float var6) {
      float var7 = Mth.sin((float)(var0 * TEXT_277 + var4 * TEXT_278 + var2 * TEXT_279) + var6 * TEXT_280);
      float var8 = Mth.sin((float)(var0 * TEXT_281 - var4 * TEXT_282 + var2 * TEXT_283) - var6 * TEXT_284);
      float var9 = Mth.sin((float)(var0 * TEXT_285 + var4 * TEXT_286 - var2 * TEXT_287) + var6 * TEXT_288);
      return (var7 + var8 + var9) / TEXT_289;
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private static float pingPong(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 > TEXT_120 ? (1.0F - var0) * 2.0F : var0 * 2.0F;
   }

   private void drawRingWave(
      BufferBuilder var1,
      Matrix4f var2,
      JumpCircle.JumpRingWave var3,
      Vec3 var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18
   ) {
      float var19 = Mth.lerp(var9, Mth.lerp(var10, var11, var12), Mth.lerp(var10, var14, var13));
      float var20 = Mth.lerp(var9, Mth.lerp(var10, var11, var12), Mth.lerp(var10, var14, var13));
      float var21 = Mth.lerp(var9, Mth.lerp(var10, var15, var16), Mth.lerp(var10, var18, var17));
      this.renderWave(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var20, var21);
   }

   private void spawnEffect() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.time9 >= TEXT_226) {
         this.time9 = var1;
         Vec3 var3 = new Vec3(mc.player.getX(), mc.player.getY() + TEXT_227, mc.player.getZ());
         if (this.forma.matchesOption(LIGHTNING3)) {
            this.jumpCircleEffectList.clear();
            this.jumpCircleRingList.clear();
            this.jumpRingWaveList.clear();
            this.jumpCircleWaveList.clear();
            this.jumpRingList.add(new JumpCircle.JumpRing(var3, this.radius.getValue()));
         } else if (this.forma.matchesOption(PIYAVKI3)) {
            this.jumpRingList.clear();
            this.jumpCircleEffectList.clear();
            this.jumpRingWaveList.clear();
            this.jumpCircleWaveList.clear();
            this.jumpCircleRingList.add(new JumpCircle.JumpCircleRing(var3, this.jumpCircleRingList.size()));

            while (this.jumpCircleRingList.size() > 16) {
               this.jumpCircleRingList.removeFirst();
            }
         } else if (this.forma.matchesOption(CIRCLE_23)) {
            this.jumpRingList.clear();
            this.jumpCircleEffectList.clear();
            this.jumpCircleRingList.clear();
            this.jumpCircleWaveList.clear();
            this.jumpRingWaveList.add(this.createRingWave(mc.player, mc.player.getX(), mc.player.getY(), mc.player.getZ(), this.radiusCircle2.getValue()));
            this.spawnWaves();
         } else if (this.forma.matchesOption(GIBKIY3)) {
            this.jumpRingList.clear();
            this.jumpCircleEffectList.clear();
            this.jumpCircleRingList.clear();
            this.jumpRingWaveList.clear();
            this.jumpCircleWaveList.add(new JumpCircle.JumpCircleWave(var3, this.size.getValue()));

            while (this.jumpCircleWaveList.size() > 16) {
               this.jumpCircleWaveList.removeFirst();
            }
         } else {
            this.jumpRingList.clear();
            this.jumpCircleRingList.clear();
            this.jumpRingWaveList.clear();
            this.jumpCircleWaveList.clear();
            this.jumpCircleEffectList.add(new JumpCircle.JumpCircleEffect(var3, 0L, 1.0F, 0.0F));
         }
      }
   }

   private TextureTarget getTextureTarget(RenderTarget var1) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(JUMP_CIRCLE_DISTORTION2, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1.width || this.textureTarget.height != var1.height) {
         this.textureTarget.resize(var1.width, var1.height);
      }

      return this.textureTarget;
   }

   private void renderSegment(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, float var10, Vector4f var11
   ) {
      float var12 = var5 * var7 - var6 * var8;
      float var13 = var5 * var8 + var6 * var7;
      this.addVertex(var1, var2, (float)(var3.x - var4.x) + var12, (float)(var3.y - var4.y) + TEXT_326, (float)(var3.z - var4.z) + var13, var9, var10, var11);
   }

   private static float easeOutElastic(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         return var0 < TEXT_138
            ? (float)(Math.pow(TEXT_139, TEXT_140 * var0 - TEXT_141) / TEXT_142)
            : (float)((TEXT_143 - Math.pow(TEXT_144, TEXT_145 * var0 + TEXT_146)) / TEXT_147);
      } else {
         return var0;
      }
   }

   private boolean useSingleColor() {
      if (!this.modeTsvetaVolny.matchesOption(SVOY5)) {
         return false;
      } else {
         return !this.secondColor.getValue() ? true : this.colorVolny.getValue() == this.colorVolny2.getValue();
      }
   }

   public void onWorldRender3(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null) {
         this.detectJump();
         if (this.forma.matchesOption(LIGHTNING2)) {
            this.renderLightning(var1);
         } else if (this.forma.matchesOption(ROMB2)) {
            this.render15(var1);
         } else if (this.forma.matchesOption(CIRCLE_22)) {
            this.onWorldRender(var1);
         } else if (this.forma.matchesOption(PIYAVKI2)) {
            this.renderRings(var1);
         } else if (this.forma.matchesOption(GIBKIY2)) {
            this.renderWaves(var1);
         } else {
            this.render(var1);
         }
      } else {
         this.jumpCircleEffectList.clear();
         this.jumpRingList.clear();
         this.jumpCircleRingList.clear();
         this.jumpRingWaveList.clear();
         this.jumpCircleWaveList.clear();
         this.enabled22 = true;
         this.enabled3 = false;
         this.enabled4 = false;
      }
   }

   @Override
   public void onDisable() {
      this.jumpCircleEffectList.clear();
      this.jumpRingList.clear();
      this.jumpCircleRingList.clear();
      this.jumpRingWaveList.clear();
      this.jumpCircleWaveList.clear();
      this.enabled22 = true;
      this.enabled3 = false;
      this.enabled4 = false;
      this.time9 = 0L;
      this.abstractTexture = null;
      this.abstractTexture2 = null;
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
         this.textureTarget2 = null;
      }
   }

   @Override
   public void onEnable() {
      this.jumpCircleEffectList.clear();
      this.jumpRingList.clear();
      this.jumpCircleRingList.clear();
      this.jumpRingWaveList.clear();
      this.jumpCircleWaveList.clear();
      this.enabled22 = true;
      this.enabled3 = false;
      this.enabled4 = false;
      this.time9 = 0L;
      this.abstractTexture = null;
      this.abstractTexture2 = null;
   }

   private int renderRing(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, float var7, float var8, Vector4f var9) {
      double var10 = var6.x - var5.x;
      double var12 = var6.z - var5.z;
      double var14 = Math.sqrt(var10 * var10 + var12 * var12);
      if (var14 < amount5) {
         return 0;
      }

      double var16 = -var12 / var14;
      double var18 = var10 / var14;
      double var20 = var3.x - var4.x;
      double var22 = var3.y - var4.y + TEXT_216;
      double var24 = var3.z - var4.z;
      float var26 = (float)(var20 + var5.x + var16 * var7 * TEXT_217);
      float var27 = (float)(var24 + var5.z + var18 * var7 * TEXT_218);
      float var28 = (float)(var20 + var5.x - var16 * var7 * TEXT_219);
      float var29 = (float)(var24 + var5.z - var18 * var7 * TEXT_220);
      float var30 = (float)(var20 + var6.x + var16 * var8 * TEXT_221);
      float var31 = (float)(var24 + var6.z + var18 * var8 * TEXT_222);
      float var32 = (float)(var20 + var6.x - var16 * var8 * TEXT_223);
      float var33 = (float)(var24 + var6.z - var18 * var8 * TEXT_224);
      float var34 = (float)(var22 + var5.y);
      float var35 = (float)(var22 + var6.y);
      var1.addVertex(var2, var26, var34, var27).setUv(0.0F, 0.0F).setColor(var9.x, var9.y, var9.z, var9.w);
      var1.addVertex(var2, var30, var35, var31).setUv(1.0F, 0.0F).setColor(var9.x, var9.y, var9.z, var9.w);
      var1.addVertex(var2, var32, var35, var33).setUv(1.0F, 1.0F).setColor(var9.x, var9.y, var9.z, var9.w);
      var1.addVertex(var2, var28, var34, var29).setUv(0.0F, 1.0F).setColor(var9.x, var9.y, var9.z, var9.w);
      return 4;
   }

   private float easeOutCubicLocal(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   private int getRingColor(int var1, float var2) {
      String var4 = this.modeTsveta.getModuleOption().getText();

      int var3 = switch (var4) {
         case KLIENT3 -> ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), var2);
         case SVOY3 -> ColorHelper.withAlpha(this.color1.getValue(), ColorHelper.getAlpha(this.color1.getValue()) / TEXT_106 * var2);
         case SVOY_FADE2 -> {
            int var10 = ColorHelper.withAlpha(this.color1.getValue(), ColorHelper.getAlpha(this.color1.getValue()) / TEXT_107 * var2);
            int var8 = ColorHelper.withAlpha(this.color2.getValue(), ColorHelper.getAlpha(this.color2.getValue()) / TEXT_108 * var2);
            float var9 = (Mth.sin(var1 * TEXT_109 + (float)System.currentTimeMillis() / TEXT_110) + 1.0F) * TEXT_111;
            yield ColorHelper.lerpColor(var10, var8, var9);
         }
         default -> {
            float var7 = ((float)System.currentTimeMillis() / TEXT_112 + var1) % TEXT_113 / TEXT_114;
            yield ColorHelper.withAlpha(Color.HSBtoRGB(var7, TEXT_115, 1.0F) | TEXT_116, var2);
         }
      };
      return ColorHelper.lerpColor(var3, ColorHelper.withAlpha(-1, ColorHelper.getAlpha(var3) / TEXT_117), TEXT_118);
   }

   private static boolean isFinite(Vec3 var0) {
      return isWithinLimit(var0.x) && isWithinLimit(var0.y) && isWithinLimit(var0.z);
   }

   private float getGroundHeight(BlockPos var1, double var2, double var4, float var6) {
      double var7 = Mth.clamp(var2 - var1.getX(), 0.0, TEXT_235);
      double var9 = Mth.clamp(var4 - var1.getZ(), 0.0, TEXT_236);

      for (BlockPos var14 : new BlockPos[]{var1, var1.above()}) {
         VoxelShape var15 = mc.level.getBlockState(var14).getShape(mc.level, var14);
         if (!var15.isEmpty()) {
            double var16 = var14.getY() + var15.bounds().maxY;
            if (var16 > var6 && var16 - var6 <= TEXT_237) {
               var6 = (float)var16;
            }
         }
      }

      return var6;
   }

   private static final class JumpCircleRing {
      public final Vec3 position;
      public final long time = System.currentTimeMillis();
      public final int count;

      public JumpCircleRing(Vec3 var1, int var2) {
         this.position = var1;
         this.count = var2;
      }
   }

   private static final class JumpRing {
      public static final float TEXT_1 = 1550.0F;
      public static final float TEXT_2 = 0.4F;
      public static final float TEXT_3 = 0.58F;
      public static final float TEXT_4 = 1.4F;
      public final Vec3 position2;
      public final long time2;
      public final float value;
      public final List<JumpCircleTrail> jumpCircleTrailList;
      public static final float TEXT_5 = 1000.0F;
      public static final double amount = Math.PI * 2;
      public static final double TEXT_6 = -0.26;
      public static final double TEXT_7 = 0.26;
      public static final double TEXT_8 = 0.85;
      public static final double TEXT_9 = 0.7;
      public static final float TEXT_10 = 0.55F;
      public static final double TEXT_11 = 0.55;
      public static final double TEXT_12 = 0.45;
      public static final double TEXT_13 = 0.3;
      public static final double TEXT_14 = 0.25;
      public static final float TEXT_15 = 0.75F;
      public static final double TEXT_16 = -0.16;
      public static final double TEXT_17 = 0.16;
      public static final double TEXT_18 = 0.85;
      public static final double TEXT_19 = 0.3;
      public static final double TEXT_20 = -1.4F;
      public static final double TEXT_21 = 1.4F;

      public static Vec3 clampToGround(Vec3 var0, Vec3 var1) {
         if (MinecraftAccess.mc.level == null) {
            return var1;
         }

         double var2 = var0.x + var1.x;
         double var4 = var0.z + var1.z;
         int var6 = MinecraftAccess.mc.level.getHeight(Types.MOTION_BLOCKING, Mth.floor(var2), Mth.floor(var4));
         double var7 = Mth.clamp(var6 - var0.y, TEXT_20, TEXT_21);
         return new Vec3(var1.x, var7, var1.z);
      }

      public static List<JumpCircleTrail> buildTrail(Vec3 var0, float var1) {
         ThreadLocalRandom var2 = ThreadLocalRandom.current();
         int var3 = 7 + var2.nextInt(3);
         ArrayList var4 = new ArrayList(var3 * 2);

         for (int var5 = 0; var5 < var3; var5++) {
            double var6 = amount / var3 * var5 + var2.nextDouble(TEXT_6, TEXT_7);
            double var8 = (TEXT_8 + var2.nextDouble() * TEXT_9) * var1;
            byte var10 = 6;
            Vec3[] var11 = buildArcPoints(var0, Vec3.ZERO, var6, var8, var10, var2);
            var4.add(new JumpCircleTrail(var11, 0.0F));
            if (var11.length > 3 && var2.nextFloat() < TEXT_10) {
               int var12 = 2 + var2.nextInt(var11.length - 3);
               double var13 = var6 + (var2.nextBoolean() ? 1 : -1) * (TEXT_11 + var2.nextDouble() * TEXT_12);
               double var15 = var8 * (TEXT_13 + var2.nextDouble() * TEXT_14);
               Vec3[] var17 = buildArcPoints(var0, var11[var12], var13, var15, 3, var2);
               float var18 = Mth.clamp((float)var12 / var10, 0.0F, TEXT_15);
               var4.add(new JumpCircleTrail(var17, var18));
            }
         }

         return var4;
      }

      public static Vec3[] buildArcPoints(Vec3 var0, Vec3 var1, double var2, double var4, int var6, ThreadLocalRandom var7) {
         Vec3[] var8 = new Vec3[var6 + 1];
         var8[0] = clampToGround(var0, var1);
         double var9 = var2;
         double var11 = var4 / var6;
         double var13 = var1.x;
         double var15 = var1.z;

         for (int var17 = 1; var17 <= var6; var17++) {
            var9 += var7.nextDouble(TEXT_16, TEXT_17);
            double var18 = var11 * (TEXT_18 + var7.nextDouble() * TEXT_19);
            var13 += Math.cos(var9) * var18;
            var15 += Math.sin(var9) * var18;
            var8[var17] = clampToGround(var0, new Vec3(var13, 0.0, var15));
         }

         return var8;
      }

      public JumpRing(Vec3 var1, float var2) {
         this.position2 = var1;
         this.time2 = System.currentTimeMillis();
         this.value = ThreadLocalRandom.current().nextFloat() * TEXT_5;
         this.jumpCircleTrailList = buildTrail(var1, var2);
      }
   }

   private static final class JumpCircleArc {
      public final Vec3 position3;
      public final float value2;
      public final float value3;
      public final float value4;
      public final int count2;
      public final int count3;

      public JumpCircleArc(Vec3 var1, float var2, float var3, float var4, int var5, int var6) {
         this.position3 = var1;
         this.value2 = var2;
         this.value3 = var3;
         this.value4 = var4;
         this.count2 = var5;
         this.count3 = var6;
      }
   }

   private static final class JumpCircleEffect {
      public final Vec3 position4;
      public final long time3;
      public final long time4;
      public final float value5;
      public final float value6;

      public JumpCircleEffect(Vec3 var1, long var2, float var4, float var5) {
         this.position4 = var1;
         this.time3 = System.currentTimeMillis();
         this.time4 = var2;
         this.value5 = var4;
         this.value6 = var5;
      }
   }

   private static final class JumpCircleWave {
      public final Vec3 position5;
      public final float value7;
      public final long time5 = System.currentTimeMillis();

      public JumpCircleWave(Vec3 var1, float var2) {
         this.position5 = var1;
         this.value7 = var2;
      }
   }

   private static final class JumpRingWave {
      public final Vec3 position6;
      public final float value8;
      public final double amount2;
      public final double amount3;
      public final double amount4;
      public final int count4;
      public final float[] values;
      public final float[] values2;
      public final boolean[] enableds;
      public final List<float[]> valuesList;
      public final long time6 = System.currentTimeMillis();
      public boolean enabled;
      public long time7;
      public static final float TEXT_22 = 350.0F;
      public static final long TEXT_23 = 350L;

      public boolean canSpawn(long var1) {
         return this.enabled && var1 - this.time7 >= TEXT_23;
      }

      public void start() {
         if (!this.enabled) {
            this.enabled = true;
            this.time7 = System.currentTimeMillis();
         }
      }

      public JumpRingWave(
         Vec3 var1, float var2, double var3, double var5, double var7, int var9, float[] var10, float[] var11, boolean[] var12, List<float[]> var13
      ) {
         this.position6 = var1;
         this.value8 = var2;
         this.amount2 = var3;
         this.amount3 = var5;
         this.amount4 = var7;
         this.count4 = var9;
         this.values = var10;
         this.values2 = var11;
         this.enableds = var12;
         this.valuesList = var13;
      }

      public float getAlpha(long var1) {
         if (!this.enabled) {
            return 1.0F;
         }

         float var3 = Mth.clamp((float)(var1 - this.time7) / TEXT_22, 0.0F, 1.0F);
         return 1.0F - var3;
      }
   }
}
