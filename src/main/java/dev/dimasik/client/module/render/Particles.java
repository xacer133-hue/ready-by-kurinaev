package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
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
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.module.misc.Optimization;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.GpuBufferSlices;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.CustomParticleTextures;
import dev.dimasik.client.system.ParticleEmitter;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;

public class Particles extends Module {
   private final Map<Identifier, List<Particles.ParticleInstance>> map = new LinkedHashMap<>();
   private final List<Identifier> identifierList = new ArrayList<>();
   private final List<Particles.ParticleInstance> particleInstanceList = new ArrayList<>();
   private final Matrix4f matrix = new Matrix4f();
   private final Quaternionf quaternionf = new Quaternionf();
   private final Quaternionf quaternionf2 = new Quaternionf();
   private final Quaternionf quaternionf3 = new Quaternionf();
   private float value11 = Float.NaN;
   private float value12 = Float.NaN;
   private static final int TEXT_79 = 3600;
   private static final int TEXT_80 = 260;
   private static final long TEXT_81 = 2500L;
   private static final long TEXT_82 = 4000L;
   private static final float TEXT_83 = 2.2F;
   private static final float TEXT_84 = 0.45F;
   private static final float TEXT_85 = 0.55F;
   private static final float TEXT_86 = 1.0F;
   private static final float TEXT_87 = 0.36F;
   private static final int[] counts = new int[]{
      Particles.TEXT_327,
      Particles.TEXT_328,
      -256,
      Particles.TEXT_329,
      Particles.TEXT_330,
      Particles.TEXT_331,
      Particles.TEXT_332,
      Particles.TEXT_333,
      Particles.TEXT_334,
      -1,
      Particles.TEXT_335,
      Particles.TEXT_336
   };
   private static final int[] counts2 = new int[]{
      Particles.TEXT_337, Particles.TEXT_338, Particles.TEXT_339, Particles.TEXT_340, Particles.TEXT_341, Particles.TEXT_342, Particles.TEXT_343, Particles.TEXT_344
   };
   private final ModuleOption[] moduleOptions;
   private final ModuleOption moduleOption;
   private final Map<String, ModuleOption> map2;
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting forma;
   private final BooleanSetting zagruzitSvoi;
   private final ItemListSetting triggery;
   private final SliderSetting count5;
   private final SliderSetting countPriKhodbe;
   private final SliderSetting spread;
   private final SliderSetting speed;
   private final SliderSetting timeHealth;
   private final SliderSetting size;
   private final CheckboxSetting originalnyyColor;
   private final CheckboxSetting sluchaynyyColor;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final ItemListSetting spavnitPri;
   private final MultiChoiceSetting colorChastits;
   private final SliderSetting spavnitPriUdare;
   private final SliderSetting spavnitMire;
   private final ItemListSetting elementy;
   private final CheckboxSetting glow;
   private final CheckboxSetting otUbiystvaTotema;
   private final MultiChoiceSetting colorUbiystva;
   private final List<Particles.ParticleInstance> particleInstanceList2;
   private final Identifier[] identifiers;
   private final List<Particles.ParticleSprite> particleSpriteList;
   private final List<Particles.ParticleTarget> particleTargetList;
   private final Map<Integer, Long> map3;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<InteractEvent> eventListener2;
   private final EventListener<PacketReceiveEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private float value13;
   private int count6;
   private static final String PARTICLES = "Particles";
   private static final String PARTICLES_OT_UDAROV = "Частицы от ударов, тотемов и движения";
   private static final String KORONA = "Корона";
   private static final String EXPLOSION_KUBA = "Взрыв куба";
   private static final String DOLLAR = "Доллар";
   private static final String HEART = "Сердце";
   private static final String LIGHTNING = "Молния";
   private static final String LINE = "Линия";
   private static final String ROMB = "Ромб";
   private static final String SNEZHINKA = "Снежинка";
   private static final String STAR = "Звезда";
   private static final String STAR_2 = "Звезда 2";
   private static final String TREUGOLNIK = "Треугольник";
   private static final String RANDOM = "Рандом";
   private static final String MODE = "Режим";
   private static final String TEXT_88 = "1";
   private static final String TEXT_89 = "2";
   private static final String FORMA = "Форма";
   private static final String ZAGRUZIT_SVOI = "Загрузить свои";
   private static final String TRIGGERY = "Триггеры";
   private static final String HIT = "Удар";
   private static final String TOTEM = "Тотем";
   private static final String KHODBA = "Ходьба";
   private static final String LETYASCHIE_ITEMS = "Летящие предметы";
   private static final String COUNT = "Количество";
   private static final float TEXT_90 = 40.0F;
   private static final float TEXT_91 = 10.0F;
   private static final float TEXT_92 = 40.0F;
   private static final String COUNT_PRI_KHODBE = "Количество при ходьбе";
   private static final float TEXT_93 = 30.0F;
   private static final float TEXT_94 = 10.0F;
   private static final float TEXT_95 = 30.0F;
   private static final String SPREAD = "Разброс";
   private static final float TEXT_96 = 0.5F;
   private static final float TEXT_97 = 3.0F;
   private static final float TEXT_98 = 0.1F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_99 = 0.1F;
   private static final float TEXT_100 = 3.0F;
   private static final float TEXT_101 = 0.1F;
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_102 = 2.5F;
   private static final float TEXT_103 = 0.5F;
   private static final float TEXT_104 = 10.0F;
   private static final float TEXT_105 = 0.1F;
   private static final String SIZE = "Размер";
   private static final float TEXT_106 = 0.1F;
   private static final float TEXT_107 = 0.05F;
   private static final String ORIGINALNYY_COLOR = "Оригинальный цвет";
   private static final String SLUCHAYNYY_COLOR = "Случайный цвет";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_108 = -10962689;
   private static final String SPAVNIT_PRI = "Спавнить при";
   private static final String UDARE = "Ударе";
   private static final String POP_TOTEMA = "Поп тотема";
   private static final String BEZDEYSTVIE = "Бездействие";
   private static final String KHODBE = "Ходьбе";
   private static final String ENDER_ZHEMCHUG = "Эндер жемчуг";
   private static final String STRELA = "Стрела";
   private static final String COLOR_CHASTITS = "Цвет частиц";
   private static final String OT_TEMY = "От темы";
   private static final String RADUZHNYE = "Радужные";
   private static final String SPAVNIT_PRI_UDARE = "Спавнить при ударе";
   private static final float TEXT_109 = 15.0F;
   private static final float TEXT_110 = 5.0F;
   private static final float TEXT_111 = 50.0F;
   private static final String SPAVNIT_MIRE = "Спавнить в мире";
   private static final float TEXT_112 = 20.0F;
   private static final float TEXT_113 = 3.0F;
   private static final float TEXT_114 = 50.0F;
   private static final String ELEMENTY = "Элементы";
   private static final String ORBIZ = "Орбиз";
   private static final String STARS = "Звезды";
   private static final String SERDECHKI = "Сердечки";
   private static final String DOLLARY = "Доллары";
   private static final String SNEZHINKI = "Снежинки";
   private static final String KORONY = "Короны";
   private static final String LIGHTNING2 = "Молнии";
   private static final String LINII = "Линии";
   private static final String KRUGLYASHI = "Кругляши";
   private static final String ROMBY = "Ромбы";
   private static final String ISKRY = "Искры";
   private static final String GLOW = "Свечение";
   private static final String OT_UBIYSTVA_TOTEMA = "От Убийства/Тотема";
   private static final String COLOR_UBIYSTVA = "Цвет убийства";
   private static final String OT_TEMY2 = "От темы";
   private static final String RADUZHNYE2 = "Радужные";
   private static final String DIMASIK_PARTICLES = "dimasik/particles";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String EXPLORER_EXE = "explorer.exe";
   private static final String TEXT_115 = "2";
   private static final String KHODBA2 = "Ходьба";
   private static final String LETYASCHIE_ITEMS2 = "Летящие предметы";
   private static final double TEXT_116 = 6400.0;
   private static final String KHODBE2 = "Ходьбе";
   private static final String ENDER_ZHEMCHUG2 = "Эндер жемчуг";
   private static final String STRELA2 = "Стрела";
   private static final String BEZDEYSTVIE2 = "Бездействие";
   private static final double amount23 = 4.0E-4;
   private static final float TEXT_117 = 20.0F;
   private static final float TEXT_118 = 90.0F;
   private static final double TEXT_119 = 0.5;
   private static final double TEXT_120 = 0.5;
   private static final float TEXT_121 = 0.05F;
   private static final double TEXT_122 = -0.15;
   private static final double TEXT_123 = 0.15;
   private static final double TEXT_124 = 0.3;
   private static final double TEXT_125 = 0.3;
   private static final double TEXT_126 = -0.15;
   private static final double TEXT_127 = 0.15;
   private static final double TEXT_128 = -0.5;
   private static final double TEXT_129 = 0.5;
   private static final double TEXT_130 = -0.5;
   private static final double TEXT_131 = 0.5;
   private static final double TEXT_132 = 0.5;
   private static final double TEXT_133 = -0.5;
   private static final double TEXT_134 = 0.5;
   private static final float TEXT_135 = 0.6F;
   private static final float TEXT_136 = 0.5F;
   private static final float TEXT_137 = 0.99F;
   private static final float TEXT_138 = 40.0F;
   private static final float TEXT_139 = 0.45F;
   private static final double TEXT_140 = 4096.0;
   private static final double TEXT_141 = 0.004;
   private static final double TEXT_142 = 0.002;
   private static final double TEXT_143 = 0.5;
   private static final double TEXT_144 = 0.5;
   private static final double amount24 = 1.0E-8;
   private static final double amount25 = 1.0E-8;
   private static final float TEXT_145 = 0.45F;
   private static final float TEXT_146 = 0.37F;
   private static final float TEXT_147 = 0.07F;
   private static final float TEXT_148 = 0.04F;
   private static final double TEXT_149 = 2.0;
   private static final double TEXT_150 = 4.0;
   private static final float TEXT_151 = 0.12F;
   private static final double TEXT_152 = 0.025;
   private static final double amount26 = 1.0E-5;
   private static final double TEXT_153 = -0.012;
   private static final double TEXT_154 = 0.6;
   private static final double TEXT_155 = 1.1;
   private static final double TEXT_156 = -1.0;
   private static final double TEXT_157 = 0.008;
   private static final double TEXT_158 = -1.0;
   private static final double TEXT_159 = 0.008;
   private static final float TEXT_160 = 0.7F;
   private static final float TEXT_161 = 0.35F;
   private static final float TEXT_162 = 0.18F;
   private static final float TEXT_163 = 0.12F;
   private static final float TEXT_164 = 0.96F;
   private static final double TEXT_165 = 4.0;
   private static final double TEXT_166 = 10.0;
   private static final double TEXT_167 = 2.0;
   private static final double TEXT_168 = 0.5;
   private static final double TEXT_169 = 1.1;
   private static final double TEXT_170 = -0.012;
   private static final double TEXT_171 = 0.03;
   private static final double TEXT_172 = 0.006;
   private static final float TEXT_173 = 0.55F;
   private static final float TEXT_174 = 0.28F;
   private static final float TEXT_175 = 0.975F;
   private static final double TEXT_176 = 8.0;
   private static final double TEXT_177 = 14.0;
   private static final double TEXT_178 = 1.5;
   private static final double amount27 = Math.PI * 2;
   private static final double TEXT_179 = 0.01;
   private static final double TEXT_180 = 0.06;
   private static final double TEXT_181 = 0.02;
   private static final double TEXT_182 = 0.07;
   private static final double TEXT_183 = -0.02;
   private static final double TEXT_184 = 0.03;
   private static final double TEXT_185 = 0.008;
   private static final double TEXT_186 = 0.035;
   private static final double TEXT_187 = 0.3;
   private static final double TEXT_188 = 0.48;
   private static final double TEXT_189 = 0.1;
   private static final double TEXT_190 = 0.2;
   private static final float TEXT_191 = 0.95F;
   private static final double TEXT_192 = 12.0;
   private static final double TEXT_193 = 22.0;
   private static final double TEXT_194 = 0.99;
   private static final double amount28 = 1.0E-8;
   private static final String UDARE2 = "Ударе";
   private static final float TEXT_195 = 0.12F;
   private static final float TEXT_196 = 0.08F;
   private static final float TEXT_197 = 0.5F;
   private static final double TEXT_198 = 0.35;
   private static final float TEXT_199 = 0.35F;
   private static final float TEXT_200 = 0.2F;
   private static final double TEXT_201 = 0.25;
   private static final float TEXT_202 = 0.5F;
   private static final double TEXT_203 = 0.35;
   private static final double TEXT_204 = 0.2;
   private static final double TEXT_205 = 0.5;
   private static final double TEXT_206 = 0.5;
   private static final double TEXT_207 = 0.1;
   private static final double TEXT_208 = 0.5;
   private static final double TEXT_209 = 0.5;
   private static final float TEXT_210 = 2.2F;
   private static final float TEXT_211 = 20.0F;
   private static final float TEXT_212 = 0.9F;
   private static final float TEXT_213 = 4.0F;
   private static final float TEXT_214 = 8.0F;
   private static final String HIT2 = "Удар";
   private static final float TEXT_215 = 0.15F;
   private static final double TEXT_216 = -1.0;
   private static final double TEXT_217 = -1.0;
   private static final double TEXT_218 = -1.0;
   private static final float TEXT_219 = 0.99F;
   private static final String POP_TOTEMA2 = "Поп тотема";
   private static final String TOTEM2 = "Тотем";
   private static final float TEXT_220 = 0.5F;
   private static final double TEXT_221 = -1.0;
   private static final double TEXT_222 = -1.0;
   private static final double TEXT_223 = -1.0;
   private static final double TEXT_224 = 0.5;
   private static final double TEXT_225 = 0.5;
   private static final double TEXT_226 = 0.5;
   private static final double TEXT_227 = 0.5;
   private static final double TEXT_228 = 0.22;
   private static final double TEXT_229 = 0.45;
   private static final double TEXT_230 = 0.18;
   private static final double TEXT_231 = 0.42;
   private static final double TEXT_232 = 0.05;
   private static final double TEXT_233 = 0.14;
   private static final float TEXT_234 = 0.85F;
   private static final float TEXT_235 = 0.8F;
   private static final float TEXT_236 = 0.98F;
   private static final long TEXT_237 = 4000L;
   private static final double TEXT_238 = 4096.0;
   private static final double TEXT_239 = 31.0;
   private static final double TEXT_240 = 17.0;
   private static final double amount29 = 1.0E-4;
   private static final double TEXT_241 = 0.55F;
   private static final double TEXT_242 = 0.55;
   private static final double TEXT_243 = 0.95;
   private static final double TEXT_244 = 0.55F;
   private static final double TEXT_245 = 0.2;
   private static final double TEXT_246 = 0.6;
   private static final float TEXT_247 = 0.36F;
   private static final float TEXT_248 = 0.85F;
   private static final float TEXT_249 = 1.15F;
   private static final float TEXT_250 = 2.2F;
   private static final double TEXT_251 = 0.5;
   private static final double TEXT_252 = 0.2;
   private static final double TEXT_253 = 0.5;
   private static final String RADUZHNYE3 = "Радужные";
   private static final float TEXT_254 = 0.01F;
   private static final int TEXT_255 = -16777216;
   private static final float TEXT_256 = 1000.0F;
   private static final double amount30 = 4.0E-4;
   private static final double TEXT_257 = -0.5;
   private static final double TEXT_258 = 0.5;
   private static final double TEXT_259 = -0.5;
   private static final double TEXT_260 = 0.5;
   private static final double TEXT_261 = -0.1;
   private static final double TEXT_262 = 0.1;
   private static final double TEXT_263 = -0.1;
   private static final double TEXT_264 = 0.1;
   private static final double TEXT_265 = 0.07;
   private static final float TEXT_266 = 0.1F;
   private static final float TEXT_267 = 0.125F;
   private static final float TEXT_268 = 0.8F;
   private static final float TEXT_269 = 0.98F;
   private static final float TEXT_270 = 3.0F;
   private static final String ENDER_ZHEMCHUG3 = "Эндер жемчуг";
   private static final String STRELA3 = "Стрела";
   private static final double TEXT_271 = 4096.0;
   private static final double TEXT_272 = 0.35;
   private static final double TEXT_273 = 0.07;
   private static final float TEXT_274 = 0.1F;
   private static final float TEXT_275 = 0.125F;
   private static final float TEXT_276 = 0.98F;
   private static final float TEXT_277 = 8.0F;
   private static final float TEXT_278 = 29.0F;
   private static final float TEXT_279 = 360.0F;
   private static final double TEXT_280 = -15.0;
   private static final double TEXT_281 = 15.0;
   private static final double TEXT_282 = -3.0;
   private static final double TEXT_283 = 3.0;
   private static final double TEXT_284 = -1.0;
   private static final double TEXT_285 = -3.0;
   private static final double TEXT_286 = 3.0;
   private static final double TEXT_287 = 0.07;
   private static final float TEXT_288 = 0.1F;
   private static final float TEXT_289 = 0.125F;
   private static final float TEXT_290 = 2.5F;
   private static final float TEXT_291 = 0.98F;
   private static final double TEXT_292 = -0.4;
   private static final double TEXT_293 = 0.4;
   private static final double TEXT_294 = 0.5;
   private static final double TEXT_295 = -0.3;
   private static final double TEXT_296 = 0.3;
   private static final double TEXT_297 = -0.4;
   private static final double TEXT_298 = 0.4;
   private static final double TEXT_299 = -0.55;
   private static final double TEXT_300 = 0.55;
   private static final double TEXT_301 = 0.12;
   private static final double TEXT_302 = 0.55;
   private static final double TEXT_303 = -0.55;
   private static final double TEXT_304 = 0.55;
   private static final float TEXT_305 = 0.1F;
   private static final float TEXT_306 = 0.225F;
   private static final double TEXT_307 = 0.12;
   private static final float TEXT_308 = 2.15F;
   private static final float TEXT_309 = 1.35F;
   private static final float TEXT_310 = 0.97F;
   private static final float TEXT_311 = 10.0F;
   private static final String RADUZHNYE4 = "Радужные";
   private static final int TEXT_312 = -16777216;
   private static final String ORBIZ2 = "Орбиз";
   private static final String KRUGLYASHI2 = "Кругляши";
   private static final String STARS2 = "Звезды";
   private static final String SERDECHKI2 = "Сердечки";
   private static final String DOLLARY2 = "Доллары";
   private static final String SNEZHINKI2 = "Снежинки";
   private static final String KORONY2 = "Короны";
   private static final String LIGHTNING3 = "Молнии";
   private static final String LINII2 = "Линии";
   private static final String ROMBY2 = "Ромбы";
   private static final String ISKRY2 = "Искры";
   private static final String RANDOM2 = "Рандом";
   private static final String KORONA2 = "Корона";
   private static final String EXPLOSION_KUBA2 = "Взрыв куба";
   private static final String DOLLAR2 = "Доллар";
   private static final String HEART2 = "Сердце";
   private static final String LIGHTNING4 = "Молния";
   private static final String LINE2 = "Линия";
   private static final String ROMB2 = "Ромб";
   private static final String SNEZHINKA2 = "Снежинка";
   private static final String STAR_22 = "Звезда 2";
   private static final String TREUGOLNIK2 = "Треугольник";
   private static final double TEXT_313 = 4096.0;
   private static final float TEXT_314 = 0.01F;
   private static final float TEXT_315 = 0.5F;
   private static final int TEXT_316 = 16777215;
   private static final float TEXT_317 = 255.0F;
   private static final float TEXT_318 = 7.5F;
   private static final float TEXT_319 = 0.2F;
   private static final float TEXT_320 = 1.35F;
   private static final int TEXT_321 = 16777215;
   private static final float TEXT_322 = 255.0F;
   private static final float TEXT_323 = 0.65F;
   private static final float TEXT_324 = 0.549F;
   private static final String SAMPLER02 = "Sampler0";
   private static final float TEXT_325 = 0.5F;
   private static final float value14 = (float) (Math.PI / 180.0);
   private static final float value15 = (float) (Math.PI / 180.0);
   private static final float value16 = (float) (Math.PI / 180.0);
   private static final String PARTICLES2 = "particles";
   private static final long TEXT_326 = 16000L;
   private static final String BEZDEYSTVIE3 = "Бездействие";
   private static final String UDARE3 = "Ударе";
   private static final String KHODBA3 = "Ходьба";
   private static final int TEXT_327 = -65536;
   private static final int TEXT_328 = -33024;
   private static final int TEXT_329 = -16711936;
   private static final int TEXT_330 = -16711681;
   private static final int TEXT_331 = -16776961;
   private static final int TEXT_332 = -7667457;
   private static final int TEXT_333 = -65281;
   private static final int TEXT_334 = -60269;
   private static final int TEXT_335 = -16711809;
   private static final int TEXT_336 = -40121;
   private static final int TEXT_337 = -16711936;
   private static final int TEXT_338 = -13447886;
   private static final int TEXT_339 = -8586240;
   private static final int TEXT_340 = -5374161;
   private static final int TEXT_341 = -16711809;
   private static final int TEXT_342 = -12976364;
   private static final int TEXT_343 = -10027264;
   private static final int TEXT_344 = -6619392;

   private void refreshTextures() {
      ArrayList var1 = new ArrayList<>(List.of(this.moduleOptions));
      HashSet var2 = new HashSet<>(CustomParticleTextures.getTextureNames());
      this.map2.keySet().removeIf(var1x -> !var2.contains(var1x));

      for (String var4 : CustomParticleTextures.getTextureNames()) {
         var1.add(this.map2.computeIfAbsent(var4, ModuleOption::new));
      }

      var1.add(this.moduleOption);
      this.forma.setSelectedOptions(var1);
   }

   private void spawnKillParticles(LivingEntity var1, boolean var2) {
      if (this.otUbiystvaTotema.getValue() && var1 != null && mc.level != null) {
         if (mc.player == null || !(var1.distanceToSqr(mc.player) > TEXT_238)) {
            if (Optimization.isPositionVisible(var1.getX(), var1.getY(), var1.getZ())) {
               if (var2 || this.canSpawn(var1.getId())) {
                  int var3 = Optimization.scaleRenderDistance(260);
                  int var4 = Optimization.scaleRenderDistance(3600);
                  List var5 = ParticleEmitter.getEmissionPoints(var1, var3);
                  if (!var5.isEmpty()) {
                     int var6 = Math.min(var5.size(), var3);
                     int var7 = this.particleInstanceList2.size() + var6 - var4;
                     if (var7 > 0) {
                        this.particleInstanceList2.subList(0, Math.min(var7, this.particleInstanceList2.size())).clear();
                     }

                     Vec3 var8 = this.getInterpolatedPos(var1);
                     Random var9 = new Random(Double.doubleToLongBits(var8.x + var8.y * TEXT_239 + var8.z * TEXT_240) ^ System.currentTimeMillis());
                     int var10 = 0;

                     for (Vec3 var12 : (Iterable<Vec3>) (Iterable) var5) {
                        if (var10 >= var6 || !this.hasCapacity()) {
                           break;
                        }

                        Vec3 var13 = var12.subtract(var8);
                        Vec3 var14 = var13.lengthSqr() < amount29 ? randomDirection(var9) : var13.normalize();
                        Vec3 var15 = var14.scale(TEXT_241 * (TEXT_242 + var9.nextDouble() * TEXT_243)).add(0.0, TEXT_244 * (TEXT_245 + var9.nextDouble() * TEXT_246), 0.0);
                        float var16 = TEXT_247 * (TEXT_248 + var9.nextFloat() * TEXT_249);
                        int var17 = var2 ? this.randomCount() : this.getKillColor(var1, var12);
                        this.spawnParticle(
                           var12, var15, var17, var16, TEXT_250, 1.0F, Particles.ParticleStyle.MODEL, 0.0F, Particles.ParticleTexture.ORB.identifier2, false
                        );
                        var10++;
                     }
                  }
               }
            }
         }
      }
   }

   private Identifier getTexture() {
      ModuleOption var1 = this.forma.getModuleOption();
      if (var1 == null) {
         return Particles.ParticleTexture.STAR.identifier2;
      }

      String var2 = var1.getText();
      if (RANDOM2.equals(var2)) {
         return this.pickTexture();
      }

      Identifier var3 = CustomParticleTextures.getTexture(var2);
      if (var3 != null) {
         return var3;
      }

      return switch (var2) {
         case KORONA2 -> Particles.ParticleTexture.CROWN.identifier2;
         case EXPLOSION_KUBA2 -> Particles.ParticleTexture.CUBE_BLAST.identifier2;
         case DOLLAR2 -> Particles.ParticleTexture.DOLLAR.identifier2;
         case HEART2 -> Particles.ParticleTexture.HEART.identifier2;
         case LIGHTNING4 -> Particles.ParticleTexture.LIGHTNING.identifier2;
         case LINE2 -> Particles.ParticleTexture.LINE.identifier2;
         case ROMB2 -> Particles.ParticleTexture.RHOMBUS.identifier2;
         case SNEZHINKA2 -> Particles.ParticleTexture.SNOWFLAKE.identifier2;
         case STAR_22 -> Particles.ParticleTexture.STAR_ALT.identifier2;
         case TREUGOLNIK2 -> Particles.ParticleTexture.TRIANGLE.identifier2;
         default -> Particles.ParticleTexture.STAR.identifier2;
      };
   }

   private int randomCount() {
      return counts2[ThreadLocalRandom.current().nextInt(counts2.length)];
   }

   private void tick() {
      try {
         Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         if (var1 != null && var1.isEnabled() && var1.getEntity() != null && var1.getEntity().isAlive()) {
            this.addTarget(var1.getEntity(), false);
         }
      } catch (Throwable var5) {
      }

      Iterator var6 = this.particleTargetList.iterator();

      while (var6.hasNext()) {
         Particles.ParticleTarget var2 = (Particles.ParticleTarget)var6.next();
         if (!var2.isActive()) {
            var6.remove();
         } else {
            LivingEntity var3 = var2.entity;
            boolean var4 = mc.level.getEntity(var3.getId()) == null;
            if (var3.getHealth() <= 0.0F || !var3.isAlive() || var4) {
               this.spawnParticles(var3);
               var6.remove();
            }
         }
      }

      this.particleTargetList.removeIf(var0 -> !var0.isActive());
   }

   public Particles() {
      super(PARTICLES, PARTICLES_OT_UDAROV, Category.RENDER);
      this.moduleOptions = new ModuleOption[]{
         new ModuleOption(KORONA),
         new ModuleOption(EXPLOSION_KUBA),
         new ModuleOption(DOLLAR),
         new ModuleOption(HEART),
         new ModuleOption(LIGHTNING),
         new ModuleOption(LINE),
         new ModuleOption(ROMB),
         new ModuleOption(SNEZHINKA),
         new ModuleOption(STAR),
         new ModuleOption(STAR_2),
         new ModuleOption(TREUGOLNIK)
      };
      this.moduleOption = new ModuleOption(RANDOM);
      this.map2 = new LinkedHashMap<>();
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(TEXT_88), new ModuleOption(TEXT_89));
      this.forma = new MultiChoiceSetting(FORMA, 8, this.appendOption(this.moduleOptions)).visibleWhen(this::isNotPaused);
      this.zagruzitSvoi = new BooleanSetting(ZAGRUZIT_SVOI).setRunnable(this::openFolder).disable().visibleWhen(this::isNotPaused);
      this.triggery = new ItemListSetting(
            TRIGGERY,
            new ModuleOption(HIT, true),
            new ModuleOption(TOTEM, true),
            new ModuleOption(KHODBA, true),
            new ModuleOption(LETYASCHIE_ITEMS, true)
         )
         .visibleWhen(this::isNotPaused);
      this.count5 = new SliderSetting(COUNT, TEXT_90, TEXT_91, TEXT_92).setValue4(1.0F).visibleWhen(this::isNotPaused);
      this.countPriKhodbe = new SliderSetting(COUNT_PRI_KHODBE, TEXT_93, TEXT_94, TEXT_95).setValue4(1.0F).visibleWhen(() -> this.isNotPaused() && this.triggery.isOptionEnabled(KHODBA3));
      this.spread = new SliderSetting(SPREAD, 1.0F, TEXT_96, TEXT_97).setValue4(TEXT_98).visibleWhen(this::isNotPaused);
      this.speed = new SliderSetting(SPEED, 2.0F, TEXT_99, TEXT_100).setValue4(TEXT_101).visibleWhen(this::isNotPaused);
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_102, TEXT_103, TEXT_104).setValue4(TEXT_105).visibleWhen(this::isNotPaused);
      this.size = new SliderSetting(SIZE, 1.0F, TEXT_106, 1.0F).setValue4(TEXT_107).visibleWhen(this::isNotPaused);
      this.originalnyyColor = new CheckboxSetting(ORIGINALNYY_COLOR, true).visibleWhen(() -> this.isNotPaused() && this.hasCustomTexture());
      this.sluchaynyyColor = new CheckboxSetting(SLUCHAYNYY_COLOR, false).visibleWhen(() -> this.isNotPaused() && !this.isOriginalColor());
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> this.isNotPaused() && !this.isOriginalColor() && !this.sluchaynyyColor.getValue());
      this.color = new ColorSetting(COLOR, false, TEXT_108).visibleWhen(() -> this.isNotPaused() && !this.isOriginalColor() && !this.sluchaynyyColor.getValue() && !this.autoColorUnder.getValue());
      this.spavnitPri = new ItemListSetting(
            SPAVNIT_PRI,
            new ModuleOption(UDARE, true),
            new ModuleOption(POP_TOTEMA, true),
            new ModuleOption(BEZDEYSTVIE, false),
            new ModuleOption(KHODBE, true),
            new ModuleOption(ENDER_ZHEMCHUG, false),
            new ModuleOption(STRELA, false)
         )
         .visibleWhen(this::matchesMode);
      this.colorChastits = new MultiChoiceSetting(COLOR_CHASTITS, 1, new ModuleOption(OT_TEMY), new ModuleOption(RADUZHNYE)).visibleWhen(this::matchesMode);
      this.spavnitPriUdare = new SliderSetting(SPAVNIT_PRI_UDARE, TEXT_109, TEXT_110, TEXT_111).setValue4(1.0F).visibleWhen(() -> this.matchesMode() && this.spavnitPri.isOptionEnabled(UDARE3));
      this.spavnitMire = new SliderSetting(SPAVNIT_MIRE, TEXT_112, TEXT_113, TEXT_114).setValue4(1.0F).visibleWhen(() -> this.matchesMode() && this.spavnitPri.isOptionEnabled(BEZDEYSTVIE3));
      this.elementy = new ItemListSetting(
            ELEMENTY,
            new ModuleOption(ORBIZ, true),
            new ModuleOption(STARS, false),
            new ModuleOption(SERDECHKI, false),
            new ModuleOption(DOLLARY, false),
            new ModuleOption(SNEZHINKI, false),
            new ModuleOption(KORONY, false),
            new ModuleOption(LIGHTNING2, false),
            new ModuleOption(LINII, false),
            new ModuleOption(KRUGLYASHI, false),
            new ModuleOption(ROMBY, false),
            new ModuleOption(ISKRY, false)
         )
         .visibleWhen(this::matchesMode);
      this.glow = new CheckboxSetting(GLOW, false).visibleWhen(this::matchesMode);
      this.otUbiystvaTotema = new CheckboxSetting(OT_UBIYSTVA_TOTEMA, true);
      this.colorUbiystva = new MultiChoiceSetting(COLOR_UBIYSTVA, new ModuleOption(OT_TEMY2), new ModuleOption(RADUZHNYE2)).visibleWhen(this.otUbiystvaTotema::getValue);
      this.particleInstanceList2 = new ArrayList<>();
      this.identifiers = new Identifier[11];
      this.particleSpriteList = new ArrayList<>();
      this.particleTargetList = new ArrayList<>();
      this.map3 = new HashMap<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_PARTICLES)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onInteract;
      this.eventListener3 = this::handlePacket;
      this.eventListener4 = this::onWorldRender;
      this.addSettings(
         this.mode,
         this.otUbiystvaTotema,
         this.colorUbiystva,
         this.forma,
         this.zagruzitSvoi,
         this.triggery,
         this.count5,
         this.countPriKhodbe,
         this.spread,
         this.speed,
         this.timeHealth,
         this.size,
         this.originalnyyColor,
         this.sluchaynyyColor,
         this.autoColorUnder,
         this.color,
         this.spavnitPri,
         this.colorChastits,
         this.spavnitPriUdare,
         this.spavnitMire,
         this.elementy,
         this.glow
      );
      CustomParticleTextures.ensureDirectory();
      CustomParticleTextures.reloadAsync(false, this::refreshTextures);
   }

   private int pickColor() {
      if (this.isOriginalColor()) {
         return -1;
      } else if (this.sluchaynyyColor.getValue()) {
         return counts[ThreadLocalRandom.current().nextInt(counts.length)];
      } else {
         return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
      }
   }

   private boolean hasCapacity() {
      return this.particleInstanceList2.size() < Optimization.scaleRenderDistance(3600);
   }

   private boolean isNotPaused() {
      return !this.matchesMode();
   }

   private static double randomDouble(double var0, double var2) {
      return !(var2 > var0) ? var0 : ThreadLocalRandom.current().nextDouble(var0, var2);
   }

   private boolean isOriginalColor() {
      return this.hasCustomTexture() && this.originalnyyColor.getValue();
   }

   private void spawnParticle() {
      if ((this.count6 & 1) == 0) {
         float var1 = this.spread.getValue();
         float var2 = this.speed.getValue();
         float var3 = this.count5.getValue() / TEXT_138;
         float var4 = this.size.getValue() * TEXT_139;
         float var5 = this.timeHealth.getValue();
         int var6 = this.pickColor();
         int var7 = 0;

         for (Entity var9 : mc.level.entitiesForRendering()) {
            if (var7 >= 48 || !this.hasCapacity()) {
               break;
            }

            if ((var9 instanceof ThrowableProjectile || var9 instanceof AbstractArrow || var9 instanceof FireworkRocketEntity)
               && !(var9.distanceToSqr(mc.player) > TEXT_140)) {
               Vec3 var10 = var9.getDeltaMovement();
               double var11 = var10.lengthSqr();
               double var13 = var9.getX() - var9.xo;
               double var15 = var9.getY() - var9.yo;
               double var17 = var9.getZ() - var9.zo;
               double var19 = Math.sqrt(var13 * var13 + var15 * var15 + var17 * var17);
               if (!(var19 < TEXT_141) || !(var11 < TEXT_142)) {
                  var7++;
                  Vec3 var21 = new Vec3(var9.xo, var9.yo + var9.getBbHeight() * TEXT_143, var9.zo);
                  Vec3 var22 = new Vec3(var9.getX(), var9.getY() + var9.getBbHeight() * TEXT_144, var9.getZ());
                  Vec3 var23 = var11 > amount24
                     ? var10.normalize()
                     : (var19 > amount25 ? new Vec3(var13 / var19, var15 / var19, var17 / var19) : new Vec3(0.0, 0.0, 1.0));
                  Vec3[] var24 = buildBasis(var23);
                  Vec3 var25 = var24[0];
                  Vec3 var26 = var24[1];
                  double var27 = Math.max(Math.sqrt(var11), var19);
                  float var29 = this.count6 * TEXT_145 + var9.getId() * TEXT_146;
                  float var30 = TEXT_147 + var1 * TEXT_148;
                  int var31 = Mth.clamp((int)((TEXT_149 + var27 * TEXT_150) * var3), 2, 7);
                  int var32 = ColorHelper.mixColors(var6, -1, TEXT_151);

                  for (int var33 = 0; var33 < var31 && this.hasCapacity(); var33++) {
                     double var34 = var31 == 1 ? 1.0 : (double)var33 / (var31 - 1);
                     double var36 = (1.0 - var34) * TEXT_152;
                     Vec3 var38 = var21.lerp(var22, var34);
                     if (var36 > amount26) {
                        var38 = var38.add(var25.scale(randomDouble(-var36, var36)).add(var26.scale(randomDouble(-var36, var36))));
                     }

                     Vec3 var39 = var23.scale(TEXT_153 * var2 * randomDouble(TEXT_154, TEXT_155))
                        .add(var25.scale(randomDouble(TEXT_156, 1.0) * TEXT_157 * var1))
                        .add(var26.scale(randomDouble(TEXT_158, 1.0) * TEXT_159 * var1));
                     this.spawnParticle(
                        var38,
                        var39,
                        var32,
                        var4 * (TEXT_160 + (float)var34 * TEXT_161),
                        var5 * (TEXT_162 + (float)var34 * TEXT_163),
                        TEXT_164,
                        Particles.ParticleStyle.COMET,
                        (float)randomDouble(TEXT_165, TEXT_166)
                     );
                  }

                  int var43 = Mth.clamp((int)(TEXT_167 + var27 * var3), 2, 4);

                  for (int var44 = 0; var44 < var43 && this.hasCapacity(); var44++) {
                     double var35 = var43 == 1 ? TEXT_168 : (double)var44 / (var43 - 1);
                     double var37 = var29 + var35 * TEXT_169;
                     Vec3 var49 = var25.scale(Math.cos(var37) * var30).add(var26.scale(Math.sin(var37) * var30));
                     Vec3 var40 = var21.lerp(var22, var35).add(var49);
                     Vec3 var41 = var25.scale(-Math.sin(var37)).add(var26.scale(Math.cos(var37)));
                     Vec3 var42 = var23.scale(TEXT_170 * var2).add(var41.scale(TEXT_171 * var2)).add(var49.normalize().scale(TEXT_172 * var1));
                     this.spawnParticle(var40, var42, var6, var4 * TEXT_173, var5 * TEXT_174, TEXT_175, Particles.ParticleStyle.SWIRL, (float)randomDouble(TEXT_176, TEXT_177));
                  }

                  int var45 = Mth.clamp((int)((1.0 + var27 * TEXT_178) * var3), 1, 3);

                  for (int var46 = 0; var46 < var45 && this.hasCapacity(); var46++) {
                     double var47 = randomDouble(0.0, amount27);
                     Vec3 var48 = var25.scale(Math.cos(var47)).add(var26.scale(Math.sin(var47)));
                     Vec3 var50 = var22.add(var48.scale(randomDouble(TEXT_179, TEXT_180 * var1)));
                     Vec3 var51 = var48.scale(randomDouble(TEXT_181, TEXT_182) * var1 * var2)
                        .add(var23.scale(randomDouble(TEXT_183, TEXT_184) * var2))
                        .add(0.0, randomDouble(TEXT_185, TEXT_186) * var2, 0.0);
                     this.spawnParticle(
                        var50,
                        var51,
                        var32,
                        var4 * (float)randomDouble(TEXT_187, TEXT_188),
                        var5 * (float)randomDouble(TEXT_189, TEXT_190),
                        TEXT_191,
                        Particles.ParticleStyle.SPARK,
                        (float)randomDouble(TEXT_192, TEXT_193)
                     );
                  }
               }
            }
         }
      }
   }

   private boolean canSpawn(int var1) {
      long var2 = System.currentTimeMillis();
      this.map3.entrySet().removeIf(var2x -> var2 - var2x.getValue() > TEXT_326);
      Long var4 = this.map3.get(var1);
      if (var4 != null && var2 - var4 < TEXT_237) {
         return false;
      }

      this.map3.put(var1, var2);
      return true;
   }

   private void clear() {
      this.particleInstanceList2.clear();
      this.map.clear();
      this.identifierList.clear();
      this.particleInstanceList.clear();
      this.particleSpriteList.clear();
      this.particleTargetList.clear();
      this.map3.clear();
      ParticleEmitter.clear();
      this.value13 = 0.0F;
      this.count6 = 0;
   }

   private void spawnParticle(Particles.ParticleSprite var1) {
      Entity var2 = var1.entity2;
      if (var2 != null && !var2.isRemoved()) {
         float var3 = 1.0F - var1.getProgress() * TEXT_220;
         float var4 = this.speed.getValue();

         for (int var5 = 0; var5 < 8 && this.hasCapacity(); var5++) {
            double var6 = randomDouble(TEXT_221, 1.0);
            double var8 = randomDouble(TEXT_222, 1.0);
            double var10 = randomDouble(TEXT_223, 1.0);
            if (!(var6 * var6 + var8 * var8 + var10 * var10 > 1.0)) {
               Vec3 var12 = new Vec3(
                  var2.getX() + var6 * var2.getBbWidth() * TEXT_224,
                  var2.getY(TEXT_225) + var8 * var2.getBbHeight() * TEXT_226,
                  var2.getZ() + var10 * var2.getBbWidth() * TEXT_227
               );
               double var13 = this.spread.getValue().floatValue() * TEXT_228 * var3 * var4;
               double var15 = Math.random() < TEXT_229 ? randomDouble(TEXT_230, TEXT_231) * var4 : randomDouble(TEXT_232, TEXT_233) * var4;
               Vec3 var17 = new Vec3(var6 * var13, var15, var10 * var13);
               this.spawnTrail(var12, var17, this.randomCount(), this.size.getValue() * TEXT_234, this.timeHealth.getValue() * TEXT_235, TEXT_236);
            }
         }
      }
   }

   private void spawnParticle(
      Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6, Particles.ParticleStyle var7, float var8, Identifier var9, boolean var10
   ) {
      if (this.hasCapacity() && Optimization.isPositionVisible(var1.x, var1.y, var1.z)) {
         this.particleInstanceList2.add(new Particles.ParticleInstance(var1, var2, var3, var4, (long)(var5 * TEXT_256), var6, var9, var7, var8, var10));
      }
   }

   private void spawnFootstepTrail() {
      if (!(mc.player.getDeltaMovement().horizontalDistanceSqr() <= amount30)) {
         for (int var1 = 0; var1 < 2 && this.hasCapacity(); var1++) {
            float var2 = mc.player.getBbHeight() * ThreadLocalRandom.current().nextFloat();
            Vec3 var3 = new Vec3(mc.player.getX() + randomDouble(TEXT_257, TEXT_258), mc.player.getY() + var2, mc.player.getZ() + randomDouble(TEXT_259, TEXT_260));
            Vec3 var4 = new Vec3(
                  mc.player.getDeltaMovement().x + randomDouble(TEXT_261, TEXT_262), 0.0, mc.player.getDeltaMovement().z + randomDouble(TEXT_263, TEXT_264)
               )
               .scale(TEXT_265);
            float var5 = TEXT_266 + ThreadLocalRandom.current().nextFloat() * TEXT_267;
            this.spawnParticle(
               var3, var4, this.getColor(), var5 * 2.0F, TEXT_268, TEXT_269, Particles.ParticleStyle.ZENITH_FLOAT, TEXT_270, this.getParticleTexture(), this.glow.getValue()
            );
         }
      }
   }

   private int getKillColor(LivingEntity var1, Vec3 var2) {
      if (this.colorUbiystva.matchesOption(RADUZHNYE3)) {
         float var3 = var1.getBbHeight() <= TEXT_254
            ? ThreadLocalRandom.current().nextFloat()
            : Mth.clamp((float)((var2.y - var1.getY()) / var1.getBbHeight()), 0.0F, 1.0F);
         return Color.HSBtoRGB(var3, 1.0F, 1.0F) | TEXT_255;
      } else {
         return ThemeManager.getThemeColor2(ThemeColor.MAIN);
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (!this.particleInstanceList2.isEmpty()) {
         this.map.values().forEach(List::clear);
         this.identifierList.clear();
         this.particleInstanceList.clear();
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = mc.gameRenderer.mainCamera().position();
         double var4 = Optimization.clampDistance(TEXT_313);
         long var6 = System.currentTimeMillis();
         boolean var8 = this.matchesMode();
         boolean var9 = this.isNotPaused() || this.glow.getValue();

         for (Particles.ParticleInstance var11 : this.particleInstanceList2) {
            double var12;
            double var14;
            double var16;
            if (var11.particleStyle == Particles.ParticleStyle.MODEL) {
               var11.updatePhysics(var6);
               var12 = var11.amount;
               var14 = var11.amount2;
               var16 = var11.amount3;
            } else {
               var12 = Mth.lerp(var2, var11.amount4, var11.amount);
               var14 = Mth.lerp(var2, var11.amount5, var11.amount2);
               var16 = Mth.lerp(var2, var11.amount6, var11.amount3);
            }

            double var18 = var12 - var3.x;
            double var20 = var14 - var3.y;
            double var22 = var16 - var3.z;
            if (!(var18 * var18 + var20 * var20 + var22 * var22 > var4)) {
               float var24 = var11.computeAlpha(var6);
               if (!(var24 <= TEXT_314)) {
                  float var25 = Mth.clamp((float)(var6 - var11.time) / (float)Math.max(1L, var11.time2), 0.0F, 1.0F);
                  float var26 = var11.getParticleSize(var25, var6);
                  var11.amount10 = var18;
                  var11.amount11 = var20;
                  var11.amount12 = var22;
                  var11.value = var11.value3 * TEXT_315 * var26;
                  var11.count = var11.count3 & TEXT_316 | (int)(TEXT_317 * var24) << 24;
                  List var27 = this.map.computeIfAbsent(var11.identifier3, var0 -> new ArrayList<>());
                  if (var27.isEmpty()) {
                     this.identifierList.add(var11.identifier3);
                  }

                  var27.add(var11);
                  if (var9 && var11.particleStyle != Particles.ParticleStyle.MODEL && (!var8 || var11.enabled)) {
                     var11.value2 = var11.value * TEXT_318 * TEXT_319 * var11.getScale() * (var11.enabled ? TEXT_320 : 1.0F);
                     var11.count2 = var11.count3 & TEXT_321 | (int)(TEXT_322 * (var24 * (var11.enabled ? TEXT_323 : TEXT_324))) << 24;
                     this.particleInstanceList.add(var11);
                  }
               }
            }
         }

         this.map.values().removeIf(List::isEmpty);

         try {
            for (Identifier var32 : this.identifierList) {
               this.renderParticles(var1, var32, this.map.get(var32), false);
            }

            if (!this.particleInstanceList.isEmpty()) {
               this.renderParticles(var1, Particles.ParticleTexture.identifier, this.particleInstanceList, true);
            }
         } finally {
            this.map.values().forEach(List::clear);
            this.identifierList.clear();
            this.particleInstanceList.clear();
         }
      }
   }

   private void spawnTrail(Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6) {
      this.spawnParticle(var1, var2, var3, var4, var5, var6, Particles.ParticleStyle.NORMAL, 2.0F, this.getTexture(), false);
   }

   private void spawnParticles(LivingEntity var1) {
      if (this.otUbiystvaTotema.getValue() && var1 != null && var1 != mc.player) {
         Particles.ParticleTarget var2 = null;

         for (Particles.ParticleTarget var4 : this.particleTargetList) {
            if (var4.entity.getId() == var1.getId()) {
               var2 = var4;
               break;
            }
         }

         if (var2 != null && var2.enabled3 && !var2.enabled4) {
            var2.enabled4 = true;
            this.spawnKillParticles(var1, false);
         }
      }
   }

   private Vec3 getInterpolatedPos(LivingEntity var1) {
      float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      double var3 = Mth.lerp(var2, var1.xOld, var1.getX());
      double var5 = Mth.lerp(var2, var1.yOld, var1.getY());
      double var7 = Mth.lerp(var2, var1.zOld, var1.getZ());
      return var1.getBoundingBox().move(var3 - var1.getX(), var5 - var1.getY(), var7 - var1.getZ()).getCenter();
   }

   @Override
   public void onDisable() {
      this.clear();
      ParticleEmitter.clear();
   }

   private void spawnTrail(Particles.ParticleSprite var1) {
      Entity var2 = var1.entity2;
      if (var2 != null && !var2.isRemoved()) {
         for (int var3 = 0; var3 < 10 && this.hasCapacity(); var3++) {
            Vec3 var4 = new Vec3(var2.getX() + randomDouble(TEXT_292, TEXT_293), var2.getY(TEXT_294) + randomDouble(TEXT_295, TEXT_296), var2.getZ() + randomDouble(TEXT_297, TEXT_298));
            Vec3 var5 = new Vec3(randomDouble(TEXT_299, TEXT_300), randomDouble(TEXT_301, TEXT_302), randomDouble(TEXT_303, TEXT_304));
            float var6 = ThreadLocalRandom.current().nextFloat(TEXT_305, TEXT_306);
            this.spawnParticle(
               var4,
               var5.scale(TEXT_307),
               this.randomCount(),
               var6 * TEXT_308,
               TEXT_309,
               TEXT_310,
               Particles.ParticleStyle.ZENITH_FLOAT,
               TEXT_311,
               this.getParticleTexture(),
               this.glow.getValue()
            );
         }
      }
   }

   private static Vec3[] buildBasis(Vec3 var0) {
      Vec3 var1 = Math.abs(var0.y) < TEXT_194 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var2 = var0.cross(var1);
      if (var2.lengthSqr() < amount28) {
         var2 = new Vec3(1.0, 0.0, 0.0);
      } else {
         var2 = var2.normalize();
      }

      Vec3 var3 = var2.cross(var0).normalize();
      return new Vec3[]{var2, var3};
   }

   private void spawnParticle(Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6, Particles.ParticleStyle var7, float var8) {
      this.spawnParticle(var1, var2, var3, var4, var5, var6, var7, var8, this.getTexture(), false);
   }

   private void openFolder() {
      try {
         CustomParticleTextures.ensureDirectory();
         new ProcessBuilder(EXPLORER_EXE, CustomParticleTextures.file.getAbsolutePath()).start();
         CustomParticleTextures.reloadAsync(true, this::refreshTextures);
      } catch (Exception var3) {
         String var2 = var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName();
         if (mc.player != null) {
            ChatUtil.sendChatMessage(var2 + "");
            ChatUtil.sendChatMessage(CustomParticleTextures.file.getAbsolutePath() + "");
         }
      }
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getEntity() != null) {
         if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive() && !(var2.getHealth() <= 0.0F)) {
            if (this.otUbiystvaTotema.getValue() && var1.getPlayer() == mc.player) {
               this.addTarget(var2, true);
            }

            if (this.matchesMode()) {
               if (this.spavnitPri.isOptionEnabled(UDARE2)) {
                  Entity var19 = var1.getEntity();
                  Vec3 var20 = var19.getDeltaMovement();
                  int var21 = Math.max(1, Math.round(this.spavnitPriUdare.getValue()));

                  for (int var22 = 0; var22 < var21 && this.hasCapacity(); var22++) {
                     float var23 = TEXT_195 + ThreadLocalRandom.current().nextFloat() * TEXT_196;
                     int var24 = 40 + ThreadLocalRandom.current().nextInt(20);
                     double var25 = (ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * TEXT_197 + var20.x * TEXT_198;
                     double var11 = ThreadLocalRandom.current().nextFloat() * TEXT_199 - TEXT_200 + Math.max(0.0, var20.y) * TEXT_201;
                     double var13 = (ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * TEXT_202 + var20.z * TEXT_203;
                     double var15 = Math.max(TEXT_204, var19.getBbHeight());
                     Vec3 var17 = new Vec3(
                        var19.getX() + (ThreadLocalRandom.current().nextDouble() - TEXT_205) * TEXT_206,
                        var19.getY() + TEXT_207 + ThreadLocalRandom.current().nextDouble() * var15,
                        var19.getZ() + (ThreadLocalRandom.current().nextDouble() - TEXT_208) * TEXT_209
                     );
                     this.spawnParticle(
                        var17,
                        new Vec3(var25, var11, var13),
                        this.getColor(),
                        var23 * TEXT_210,
                        var24 / TEXT_211,
                        TEXT_212,
                        Particles.ParticleStyle.ZENITH,
                        TEXT_213 + ThreadLocalRandom.current().nextFloat() * TEXT_214,
                        this.getParticleTexture(),
                        this.glow.getValue()
                     );
                  }
               }
            } else if (this.triggery.isOptionEnabled(HIT2)) {
               Entity var18 = var1.getEntity();
               float var4 = this.spread.getValue() * TEXT_215;
               float var5 = this.speed.getValue();
               int var6 = Math.round(this.count5.getValue());

               for (int var7 = 0; var7 < var6 && this.hasCapacity(); var7++) {
                  Vec3 var8 = new Vec3(var18.getX(), var18.getY() + Math.random() * var18.getBbHeight(), var18.getZ());
                  Vec3 var9 = new Vec3(randomDouble(TEXT_216, 1.0) * var4 * var5, randomDouble(TEXT_217, 1.0) * var4 * var5, randomDouble(TEXT_218, 1.0) * var4 * var5);
                  this.spawnTrail(var8, var9, this.pickColor(), this.size.getValue(), this.timeHealth.getValue(), TEXT_219);
               }
            }
         }
      }
   }

   private boolean hasCustomTexture() {
      ModuleOption var1 = this.forma.getModuleOption();
      return var1 != null && CustomParticleTextures.hasTexture(var1.getText());
   }

   private void drawMesh(BufferBuilder var1, Identifier var2, int var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var3 == 0) {
            var4.close();
         } else {
            try {
               DrawState var5 = var4.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               GpuBufferSlice var10 = GpuBufferSlices.uploadBuffer(var4.vertexBuffer(), var5.format().getVertexSize());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = mc.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> PARTICLES2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(this.pipeline);
                  var14.bindTexture(SAMPLER02, var13.getTextureView(), var13.getSampler());
                  var14.setVertexBuffer(0, var10);
                  var14.setIndexBuffer(var8, var9);
                  var14.drawIndexed(var6, 1, 0, 0, 0);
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
               var4.close();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      CustomParticleTextures.reloadAsync(false, this::refreshTextures);
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (mc.level != null) {
         if (var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
            Entity var7 = var2.getEntity(mc.level);
            if (var7 != null) {
               if (var2.getEventId() == 35) {
                  boolean var5 = this.matchesMode() ? this.spavnitPri.isOptionEnabled(POP_TOTEMA2) : this.triggery.isOptionEnabled(TOTEM2);
                  if (this.otUbiystvaTotema.getValue() && var7 instanceof LivingEntity var6) {
                     mc.execute(() -> this.spawnKillParticles(var6, true));
                  } else if (var5) {
                     mc.execute(() -> this.particleSpriteList.add(new Particles.ParticleSprite(var7)));
                  }
               } else if (var2.getEventId() == 3 && this.otUbiystvaTotema.getValue() && var7 instanceof LivingEntity var4) {
                  mc.execute(() -> this.spawnParticles(var4));
               }
            }
         }
      }
   }

   private Identifier getParticleTexture() {
      int var1 = 0;
      if (this.elementy.isOptionEnabled(ORBIZ2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.ORB.identifier2;
      }

      if (this.elementy.isOptionEnabled(KRUGLYASHI2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.GLOW.identifier2;
      }

      if (this.elementy.isOptionEnabled(STARS2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.STAR.identifier2;
      }

      if (this.elementy.isOptionEnabled(SERDECHKI2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.HEART.identifier2;
      }

      if (this.elementy.isOptionEnabled(DOLLARY2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.DOLLAR.identifier2;
      }

      if (this.elementy.isOptionEnabled(SNEZHINKI2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.SNOWFLAKE.identifier2;
      }

      if (this.elementy.isOptionEnabled(KORONY2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.CROWN.identifier2;
      }

      if (this.elementy.isOptionEnabled(LIGHTNING3)) {
         this.identifiers[var1++] = Particles.ParticleTexture.LIGHTNING.identifier2;
      }

      if (this.elementy.isOptionEnabled(LINII2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.LINE.identifier2;
      }

      if (this.elementy.isOptionEnabled(ROMBY2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.RHOMBUS.identifier2;
      }

      if (this.elementy.isOptionEnabled(ISKRY2)) {
         this.identifiers[var1++] = Particles.ParticleTexture.TRIANGLE.identifier2;
      }

      if (var1 == 0) {
         this.identifiers[var1++] = Particles.ParticleTexture.STAR.identifier2;
      }

      return this.identifiers[ThreadLocalRandom.current().nextInt(var1)];
   }

   private void addTarget(LivingEntity var1, boolean var2) {
      if (var1 != null && var1 != mc.player) {
         if (var1.isAlive() && !(var1.getHealth() <= 0.0F)) {
            for (Particles.ParticleTarget var4 : this.particleTargetList) {
               if (var4.entity.getId() == var1.getId()) {
                  if (var4.enabled4) {
                     return;
                  }

                  var4.setTarget(var1);
                  if (var2) {
                     var4.markUsed();
                  }

                  return;
               }
            }

            if (var2) {
               Particles.ParticleTarget var5 = new Particles.ParticleTarget(var1);
               var5.markUsed();
               this.particleTargetList.add(var5);
            }
         }
      }
   }

   private static Vec3 randomDirection(Random var0) {
      return new Vec3(var0.nextDouble() - TEXT_251, var0.nextDouble() - TEXT_252, var0.nextDouble() - TEXT_253).normalize();
   }

   private Identifier pickTexture() {
      List var1 = CustomParticleTextures.getTextures();
      int var2 = Particles.ParticleTexture.particleTextures.length + var1.size();
      if (var2 == 0) {
         return Particles.ParticleTexture.STAR.identifier2;
      }

      int var3 = ThreadLocalRandom.current().nextInt(var2);
      return var3 < Particles.ParticleTexture.particleTextures.length
         ? Particles.ParticleTexture.particleTextures[var3].identifier2
         : (Identifier)var1.get(var3 - Particles.ParticleTexture.particleTextures.length);
   }

   public boolean isKillEffectEnabled() {
      return this.otUbiystvaTotema.getValue();
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         this.count6++;
         int var2 = this.particleInstanceList2.size() - Optimization.scaleRenderDistance(3600);
         if (var2 > 0) {
            this.particleInstanceList2.subList(0, var2).clear();
         }

         if (this.otUbiystvaTotema.getValue()) {
            ParticleEmitter.cleanup();
            this.tick();
         }

         if (this.matchesMode()) {
            this.updateEmitters();
         } else {
            if (this.triggery.isOptionEnabled(KHODBA2)) {
               this.emitFootstepParticles();
            }

            if (this.triggery.isOptionEnabled(LETYASCHIE_ITEMS2)) {
               this.spawnParticle();
            }

            Iterator var3 = this.particleSpriteList.iterator();

            while (var3.hasNext()) {
               Particles.ParticleSprite var4 = (Particles.ParticleSprite)var3.next();
               var4.count4++;
               if (var4.hasTarget()) {
                  this.spawnParticle(var4);
               } else {
                  var3.remove();
               }
            }
         }

         long var11 = System.currentTimeMillis();
         Vec3 var5 = mc.player.position();
         Vec3 var6 = mc.gameRenderer.mainCamera().position();
         double var7 = Optimization.clampDistance(Double.POSITIVE_INFINITY);
         Iterator var9 = this.particleInstanceList2.iterator();

         while (var9.hasNext()) {
            Particles.ParticleInstance var10 = (Particles.ParticleInstance)var9.next();
            if (!var10.isExpired(var11) && !(var10.distanceSqr(var5) > TEXT_116) && !(var10.distanceSqr(var6) > var7)) {
               var10.updateAmounts();
            } else {
               var9.remove();
            }
         }
      } else {
         this.clear();
      }
   }

   private boolean matchesMode() {
      return this.mode.matchesOption(TEXT_115);
   }

   private void emitFootstepParticles() {
      if (!(mc.player.getDeltaMovement().horizontalDistanceSqr() <= amount23) && !mc.player.isShiftKeyDown()) {
         this.value13 = this.value13 + this.countPriKhodbe.getValue() / TEXT_117;
         int var1 = (int)this.value13;
         this.value13 -= var1;
         if (var1 > 0) {
            double var2 = Math.toRadians(mc.player.getYRot() + TEXT_118);
            double var4 = Math.cos(var2) * TEXT_119;
            double var6 = Math.sin(var2) * TEXT_120;
            float var8 = this.spread.getValue() * TEXT_121;
            float var9 = this.speed.getValue();

            for (int var10 = 0; var10 < var1 && this.hasCapacity(); var10++) {
               Vec3 var11 = new Vec3(
                  mc.player.getX() - var4 + randomDouble(TEXT_122, TEXT_123),
                  mc.player.getY() + TEXT_124 + Math.random() * (mc.player.getBbHeight() - TEXT_125),
                  mc.player.getZ() - var6 + randomDouble(TEXT_126, TEXT_127)
               );
               Vec3 var12 = new Vec3(randomDouble(TEXT_128, TEXT_129) * var8 * var9, randomDouble(TEXT_130, TEXT_131) * var8 * TEXT_132 * var9, randomDouble(TEXT_133, TEXT_134) * var8 * var9);
               this.spawnTrail(var11, var12, this.pickColor(), this.size.getValue() * TEXT_135, this.timeHealth.getValue() * TEXT_136, TEXT_137);
            }
         }
      } else {
         this.value13 = 0.0F;
      }
   }

   private ModuleOption[] appendOption(ModuleOption[] var1) {
      ModuleOption[] var2 = new ModuleOption[var1.length + 1];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      var2[var1.length] = this.moduleOption;
      return var2;
   }

   private void updateEmitters() {
      if (this.spavnitPri.isOptionEnabled(KHODBE2)) {
         this.spawnFootstepTrail();
      }

      if (this.spavnitPri.isOptionEnabled(ENDER_ZHEMCHUG2) || this.spavnitPri.isOptionEnabled(STRELA2)) {
         this.spawnParticles();
      }

      if (this.spavnitPri.isOptionEnabled(BEZDEYSTVIE2)) {
         this.spawnParticles3();
      }

      Iterator var1 = this.particleSpriteList.iterator();

      while (var1.hasNext()) {
         Particles.ParticleSprite var2 = (Particles.ParticleSprite)var1.next();
         var2.count4++;
         if (var2.hasTarget()) {
            this.spawnTrail(var2);
         } else {
            var1.remove();
         }
      }
   }

   private void spawnParticles() {
      if ((this.count6 & 1) == 0) {
         boolean var1 = this.spavnitPri.isOptionEnabled(ENDER_ZHEMCHUG3);
         boolean var2 = this.spavnitPri.isOptionEnabled(STRELA3);
         int var3 = 0;

         for (Entity var5 : mc.level.entitiesForRendering()) {
            if (var3 >= 32 || !this.hasCapacity()) {
               break;
            }

            boolean var6 = var1 && var5 instanceof ThrowableProjectile || var2 && var5 instanceof AbstractArrow;
            if (var6 && !(var5.distanceToSqr(mc.player) > TEXT_271)) {
               Vec3 var7 = var5.getDeltaMovement();
               if (!(var7.length() < TEXT_272)) {
                  var3++;

                  for (int var8 = 0; var8 < 5 && this.hasCapacity(); var8++) {
                     float var9 = ThreadLocalRandom.current().nextFloat();
                     Vec3 var10 = var5.position();
                     Vec3 var11 = new Vec3(randomDouble(-var9, var9) + var7.x, randomDouble(-var9, var9) + var7.y, randomDouble(-var9, var9) + var7.z).scale(TEXT_273);
                     float var12 = TEXT_274 + ThreadLocalRandom.current().nextFloat() * TEXT_275;
                     this.spawnParticle(
                        var10,
                        var11,
                        this.getColor(),
                        var12 * 2.0F,
                        1.0F,
                        TEXT_276,
                        Particles.ParticleStyle.ZENITH_FLOAT,
                        TEXT_277,
                        this.getParticleTexture(),
                        this.glow.getValue()
                     );
                  }
               }
            }
         }
      }
   }

   private int renderParticle(BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, int var13) {
      Vector4f var14 = ColorHelper.toVector4f(var13);
      float var15 = var9 * TEXT_325;
      if (var11 != this.value11) {
         this.quaternionf.rotationY(-var11 * value14);
         this.value11 = var11;
      }

      if (var12 != this.value12) {
         this.quaternionf2.rotationX(var12 * value15);
         this.value12 = var12;
      }

      Matrix4f var16 = this.matrix.set(var2.last().pose()).translate((float)var3, (float)var5, (float)var7).rotate(this.quaternionf).rotate(this.quaternionf2);
      if (var10 != 0.0F) {
         var16.rotate(this.quaternionf3.rotationZ(var10 * value16));
      }

      this.addVertex(var1, var16, -var15, -var15, 0.0F, 0.0F, 0.0F, var14);
      this.addVertex(var1, var16, -var15, var15, 0.0F, 0.0F, 1.0F, var14);
      this.addVertex(var1, var16, var15, var15, 0.0F, 1.0F, 1.0F, var14);
      this.addVertex(var1, var16, var15, -var15, 0.0F, 1.0F, 0.0F, var14);
      return 4;
   }

   private void spawnParticles3() {
      if (this.count6 % 15 == 0) {
         Vec3 var1 = mc.gameRenderer.mainCamera().position();
         int var2 = Math.max(1, Math.round(this.spavnitMire.getValue())) * 10;

         for (int var3 = 0; var3 < var2 && this.hasCapacity(); var3++) {
            double var4 = 1.0 + ThreadLocalRandom.current().nextFloat() * TEXT_278;
            double var6 = Math.toRadians(ThreadLocalRandom.current().nextFloat() * TEXT_279);
            double var8 = var1.x - Math.sin(var6) * var4;
            double var10 = var1.z + Math.cos(var6) * var4;
            double var12 = var1.y + randomDouble(TEXT_280, TEXT_281);
            Vec3 var14 = new Vec3(randomDouble(TEXT_282, TEXT_283), randomDouble(TEXT_284, 1.0), randomDouble(TEXT_285, TEXT_286)).scale(TEXT_287);
            float var15 = TEXT_288 + ThreadLocalRandom.current().nextFloat() * TEXT_289;
            this.spawnParticle(
               new Vec3(var8, var12, var10),
               var14,
               this.getColor(),
               var15 * 2.0F,
               TEXT_290,
               TEXT_291,
               Particles.ParticleStyle.ZENITH_FLOAT,
               2.0F,
               this.getParticleTexture(),
               this.glow.getValue()
            );
         }
      }
   }

   private void renderParticles(WorldRenderEvent var1, Identifier var2, List<Particles.ParticleInstance> var3, boolean var4) {
      float var5 = mc.gameRenderer.mainCamera().yRot();
      float var6 = mc.gameRenderer.mainCamera().xRot();
      BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var8 = 0;

      for (Particles.ParticleInstance var10 : var3) {
         var8 += this.renderParticle(
            var7,
            var1.getPoseStack(),
            var10.amount10,
            var10.amount11,
            var10.amount12,
            var4 ? var10.value2 : var10.value,
            var4 ? 0.0F : var10.value8,
            var5,
            var6,
            var4 ? var10.count2 : var10.count
         );
      }

      this.drawMesh(var7, var2, var8);
   }

   private int getColor() {
      return this.colorChastits.matchesOption(RADUZHNYE4)
         ? Color.HSBtoRGB(ThreadLocalRandom.current().nextFloat(), 1.0F, 1.0F) | TEXT_312
         : ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   private enum ParticleStyle {
      NORMAL,
      COMET,
      SWIRL,
      SPARK,
      ZENITH,
      ZENITH_FLOAT,
      MODEL;
   }

   private enum ParticleTexture {
      CROWN("crown.png"),
      CUBE_BLAST("cubeblast1.png"),
      DOLLAR("dollar.png"),
      HEART("heart.png"),
      LIGHTNING("lightning.png"),
      LINE("line.png"),
      RHOMBUS("rhombus.png"),
      SNOWFLAKE("snowflake.png"),
      STAR("star.png"),
      STAR_ALT("star1.png"),
      TRIANGLE("triangle.png"),
      GLOW("glow.png"),
      ORB("dashbloomsample.png");

      public static final Particles.ParticleTexture[] particleTextures = new Particles.ParticleTexture[]{
         CROWN, CUBE_BLAST, DOLLAR, HEART, LIGHTNING, LINE, RHOMBUS, SNOWFLAKE, STAR, STAR_ALT, TRIANGLE
      };
      public static final Identifier identifier = Identifier.fromNamespaceAndPath("dimasik", "textures/world/dashbloomsample.png");
      public final Identifier identifier2;

      ParticleTexture(String var3) {
         this.identifier2 = Identifier.fromNamespaceAndPath("dimasik", "textures/world/" + var3);
      }
   }

   private static final class ParticleInstance {
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public double amount8;
      public double amount9;
      public double amount10;
      public double amount11;
      public double amount12;
      public float value;
      public float value2;
      public int count;
      public int count2;
      public final double amount13;
      public final double amount14;
      public final double amount15;
      public final int count3;
      public final float value3;
      public final float value4;
      public final long time = System.currentTimeMillis();
      public final long time2;
      public final float value5;
      public final Identifier identifier3;
      public final Particles.ParticleStyle particleStyle;
      public final float value6;
      public final boolean enabled;
      public final float value7;
      public float value8;
      public double amount16;
      public float value9;
      public boolean enabled2;
      public static final float value10 = (float) (Math.PI * 2);
      public static final float TEXT_1 = 360.0F;
      public static final float TEXT_2 = 1.95F;
      public static final float TEXT_3 = 0.42F;
      public static final float TEXT_4 = 0.18F;
      public static final double TEXT_5 = 0.004;
      public static final double TEXT_6 = 0.2;
      public static final double TEXT_7 = 0.2;
      public static final double TEXT_8 = 0.2;
      public static final double TEXT_9 = 0.012;
      public static final double TEXT_10 = 0.28;
      public static final double TEXT_11 = 0.035;
      public static final double TEXT_12 = 0.88;
      public static final double TEXT_13 = 0.88;
      public static final float TEXT_14 = 0.012F;
      public static final double TEXT_15 = 1.7;
      public static final double TEXT_16 = 0.0011;
      public static final double TEXT_17 = 1.9;
      public static final double TEXT_18 = 0.0011;
      public static final double TEXT_19 = 0.0012;
      public static final double TEXT_20 = 0.14;
      public static final double TEXT_21 = 0.0018;
      public static final double TEXT_22 = 0.02;
      public static final double amount17 = 9.0E-4;
      public static final double TEXT_23 = 0.02;
      public static final double amount18 = 9.0E-4;
      public static final double TEXT_24 = 0.0065;
      public static final double TEXT_25 = 0.15;
      public static final double TEXT_26 = 0.15;
      public static final double TEXT_27 = 0.15;
      public static final double TEXT_28 = 0.02;
      public static final double TEXT_29 = 0.22;
      public static final double TEXT_30 = 0.04;
      public static final double TEXT_31 = 0.75;
      public static final double TEXT_32 = 0.75;
      public static final double TEXT_33 = 0.008;
      public static final double TEXT_34 = 0.04;
      public static final double TEXT_35 = 0.25;
      public static final double TEXT_36 = 0.08;
      public static final double TEXT_37 = 0.5;
      public static final double amount19 = 1.0E-7;
      public static final double amount20 = 1.0E-7;
      public static final double amount21 = 1.0E-7;
      public static final double TEXT_38 = 0.01;
      public static final double TEXT_39 = 0.2;
      public static final float TEXT_40 = 0.9F;
      public static final double TEXT_41 = 0.055;
      public static final double TEXT_42 = 0.7;
      public static final double TEXT_43 = 0.7;
      public static final float TEXT_44 = 0.9F;
      public static final float TEXT_45 = 0.9F;
      public static final float TEXT_46 = 0.9F;
      public static final double TEXT_47 = 0.18;
      public static final float TEXT_48 = 450.0F;
      public static final float TEXT_49 = 50.0F;
      public static final float TEXT_50 = 3.0F;
      public static final double TEXT_51 = 0.0014;
      public static final float TEXT_52 = 0.85F;
      public static final float TEXT_53 = 0.25F;
      public static final double amount22 = Math.PI;
      public static final float TEXT_54 = 0.9F;
      public static final float TEXT_55 = 0.15F;
      public static final double TEXT_56 = 0.02;
      public static final float TEXT_57 = 1.05F;
      public static final float TEXT_58 = 0.45F;
      public static final float TEXT_59 = 0.95F;
      public static final float TEXT_60 = 0.25F;
      public static final float TEXT_61 = 1.25F;
      public static final float TEXT_62 = 1.15F;
      public static final float TEXT_63 = 1.1F;
      public static final float TEXT_64 = 55.0F;
      public static final float TEXT_65 = 150.0F;
      public static final float TEXT_66 = 180.0F;
      public static final float TEXT_67 = 250.0F;
      public static final float TEXT_68 = 0.82F;
      public static final float TEXT_69 = 0.18F;
      public static final double TEXT_70 = 0.05;
      public static final long TEXT_71 = 250L;
      public static final float TEXT_72 = 0.5F;
      public static final float TEXT_73 = -2.0F;
      public static final double TEXT_74 = 2.0;
      public static final float TEXT_75 = 0.5F;

      public void updateAmounts() {
         this.amount4 = this.amount;
         this.amount5 = this.amount2;
         this.amount6 = this.amount3;
         switch (this.particleStyle) {
            case COMET:
               this.update2();
               break;
            case SWIRL:
               this.rotateParticle();
               break;
            case SPARK:
               this.update10();
               break;
            case ZENITH:
               this.update11();
               break;
            case ZENITH_FLOAT:
               this.updateParticle();
               break;
            case MODEL:
               this.update();
               break;
            default:
               this.update7();
         }
      }

      public void updatePhysics(long var1) {
         float var3 = this.getProgress(var1);
         float var4 = easeOutQuad(var3);
         this.amount = this.amount13 + this.amount7 * var4;
         this.amount2 = this.amount14 + this.amount8 * var4 - TEXT_47 * var3 * var3;
         this.amount3 = this.amount15 + this.amount9 * var4;
      }

      public float easeOut(float var1) {
         return var1 < TEXT_72 ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(TEXT_73 * var1 + 2.0F, TEXT_74) * TEXT_75;
      }

      public double distanceSqr(Vec3 var1) {
         double var2 = this.amount - var1.x;
         double var4 = this.amount2 - var1.y;
         double var6 = this.amount3 - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }

      public float computeAlpha(long var1) {
         if (this.particleStyle == Particles.ParticleStyle.MODEL) {
            return (1.0F - easeOutQuad(this.getProgress3(var1))) * this.value4;
         }

         long var3 = var1 - this.time;
         float var5 = this.particleStyle != Particles.ParticleStyle.COMET && this.particleStyle != Particles.ParticleStyle.SPARK ? TEXT_65 : TEXT_64;
         float var6 = this.particleStyle == Particles.ParticleStyle.SPARK ? TEXT_66 : TEXT_67;
         float var7 = this.easeOut(Mth.clamp((float)var3 / var5, 0.0F, 1.0F));
         float var8 = 1.0F - this.easeOut(Mth.clamp((float)(var3 - this.time2) / var6, 0.0F, 1.0F));
         float var9 = this.particleStyle == Particles.ParticleStyle.SPARK ? TEXT_68 + TEXT_69 * (float)Math.sin((var1 - this.time) * TEXT_70 + this.value7) : 1.0F;
         return var7 * var8 * var9;
      }

      public void update7() {
         this.amount8 = this.amount8 - TEXT_5;
         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         if (this.amount8 <= 0.0 && this.isSolid(this.amount, this.amount2 - this.value3 * TEXT_6, this.amount3)) {
            double var1 = Math.abs(this.amount8);
            this.amount2 = Math.floor(this.amount2 - this.value3 * TEXT_7) + 1.0 + this.value3 * TEXT_8;
            this.amount8 = var1 > TEXT_9 ? Math.min(var1 * TEXT_10, TEXT_11) : 0.0;
            this.amount7 = this.amount7 * TEXT_12;
            this.amount9 = this.amount9 * TEXT_13;
         }

         this.amount7 = this.amount7 * this.value5;
         this.amount8 = this.amount8 * this.value5;
         this.amount9 = this.amount9 * this.value5;
         this.value8 = this.value8 + this.value6;
      }

      public void update11() {
         if (!this.enabled2 && MinecraftAccess.mc.level != null) {
            this.amount8 = this.amount8 - TEXT_33;
            double var1 = Math.max(TEXT_34, this.value3 * TEXT_35);
            double var3 = Math.max(TEXT_36, this.value3 * TEXT_37);
            AABB var5 = new AABB(this.amount - var1, this.amount2, this.amount3 - var1, this.amount + var1, this.amount2 + var3, this.amount3 + var1);
            Vec3 var6 = new Vec3(this.amount7, this.amount8, this.amount9);
            Vec3 var7 = Entity.collideBoundingBox((Entity)null, var6, var5, MinecraftAccess.mc.level, List.of());
            this.amount = this.amount + var7.x;
            this.amount2 = this.amount2 + var7.y;
            this.amount3 = this.amount3 + var7.z;
            this.amount16 = Math.max(this.amount16, this.amount2);
            boolean var8 = Math.abs(var6.y - var7.y) > amount19;
            boolean var9 = Math.abs(var6.x - var7.x) > amount20;
            boolean var10 = Math.abs(var6.z - var7.z) > amount21;
            if (var8) {
               if (var6.y < 0.0) {
                  double var11 = Math.sqrt(Math.max(this.amount16 - this.amount2, TEXT_38)) * TEXT_39 * this.value9;
                  this.value9 = this.value9 * TEXT_40;
                  if (!(var11 > TEXT_41)) {
                     this.amount7 = 0.0;
                     this.amount8 = 0.0;
                     this.amount9 = 0.0;
                     this.enabled2 = true;
                     this.value8 = this.value8 + this.value6;
                     return;
                  }

                  this.amount8 = var11;
                  this.amount7 = this.amount7 * TEXT_42;
                  this.amount9 = this.amount9 * TEXT_43;
               } else {
                  this.amount8 = -Math.abs(var6.y) * this.value9;
                  this.value9 = this.value9 * TEXT_44;
               }
            }

            if (var9) {
               this.amount7 = -var6.x * this.value9;
               this.value9 = this.value9 * TEXT_45;
            }

            if (var10) {
               this.amount9 = -var6.z * this.value9;
               this.value9 = this.value9 * TEXT_46;
            }

            this.amount7 = this.amount7 * this.value5;
            this.amount8 = this.amount8 * this.value5;
            this.amount9 = this.amount9 * this.value5;
            this.value8 = this.value8 + this.value6;
         } else {
            this.value8 = this.value8 + this.value6;
         }
      }

      public float getParticleSize(float var1, long var2) {
         return switch (this.particleStyle) {
            case COMET -> TEXT_52 + TEXT_53 * (float)Math.sin(var1 * amount22);
            case SWIRL -> TEXT_54 + TEXT_55 * (float)Math.sin((var2 - this.time) * TEXT_56 + this.value7);
            case SPARK -> TEXT_57 - TEXT_58 * var1;
            case ZENITH -> 1.0F;
            case ZENITH_FLOAT -> 1.0F;
            case MODEL -> TEXT_59 + this.getProgress3(var2) * TEXT_60;
            default -> 1.0F;
         };
      }

      public boolean isSolid(double var1, double var3, double var5) {
         if (MinecraftAccess.mc.level == null) {
            return false;
         }

         BlockPos var7 = BlockPos.containing(var1, var3, var5);
         return MinecraftAccess.mc.level.getBlockState(var7).isCollisionShapeFullBlock(MinecraftAccess.mc.level, var7);
      }

      public float getScale() {
         return switch (this.particleStyle) {
            case COMET -> TEXT_61;
            case SWIRL -> TEXT_62;
            case SPARK -> TEXT_63;
            case ZENITH -> 1.0F;
            case ZENITH_FLOAT -> 1.0F;
            case MODEL -> 1.0F;
            default -> 1.0F;
         };
      }

      public void updateParticle() {
         this.amount8 = this.amount8 - TEXT_51;
         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         this.amount7 = this.amount7 * this.value5;
         this.amount8 = this.amount8 * this.value5;
         this.amount9 = this.amount9 * this.value5;
         this.value8 = this.value8 + this.value6;
      }

      public void update2() {
         float var1 = (float)(System.currentTimeMillis() - this.time) * TEXT_14 + this.value7;
         this.amount7 = this.amount7 + Math.sin(var1 * TEXT_15) * TEXT_16;
         this.amount9 = this.amount9 + Math.cos(var1 * TEXT_17) * TEXT_18;
         this.amount8 = this.amount8 - TEXT_19;
         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         this.amount7 = this.amount7 * this.value5;
         this.amount8 = this.amount8 * this.value5;
         this.amount9 = this.amount9 * this.value5;
         this.value8 = this.value8 + this.value6;
      }

      public float getProgress(long var1) {
         float var3 = Math.min(TEXT_48, Math.max(0.0F, (float)this.time2 - TEXT_49));
         float var4 = Math.max(1.0F, (float)this.time2 - var3);
         return Mth.clamp(((float)(var1 - this.time) - var3) / var4, 0.0F, 1.0F);
      }

      public boolean isExpired(long var1) {
         return this.particleStyle == Particles.ParticleStyle.MODEL ? this.getProgress3(var1) >= 1.0F : var1 - this.time > this.time2 + TEXT_71;
      }

      public void update10() {
         this.amount8 = this.amount8 - TEXT_24;
         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         if (this.amount8 <= 0.0 && this.isSolid(this.amount, this.amount2 - this.value3 * TEXT_25, this.amount3)) {
            double var1 = Math.abs(this.amount8);
            this.amount2 = Math.floor(this.amount2 - this.value3 * TEXT_26) + 1.0 + this.value3 * TEXT_27;
            this.amount8 = var1 > TEXT_28 ? Math.min(var1 * TEXT_29, TEXT_30) : 0.0;
            this.amount7 = this.amount7 * TEXT_31;
            this.amount9 = this.amount9 * TEXT_32;
         }

         this.amount7 = this.amount7 * this.value5;
         this.amount8 = this.amount8 * this.value5;
         this.amount9 = this.amount9 * this.value5;
         this.value8 = this.value8 + this.value6;
      }

      public ParticleInstance(
         Vec3 var1, Vec3 var2, int var3, float var4, long var5, float var7, Identifier var8, Particles.ParticleStyle var9, float var10, boolean var11
      ) {
         this.value7 = ThreadLocalRandom.current().nextFloat() * value10;
         this.value8 = ThreadLocalRandom.current().nextFloat() * TEXT_1;
         this.value9 = TEXT_2;
         this.amount13 = this.amount = this.amount4 = var1.x;
         this.amount14 = this.amount2 = this.amount5 = var1.y;
         this.amount15 = this.amount3 = this.amount6 = var1.z;
         this.amount7 = var2.x;
         this.amount8 = var2.y;
         this.amount9 = var2.z;
         this.count3 = var3;
         this.value3 = var4;
         this.value4 = var9 == Particles.ParticleStyle.MODEL ? TEXT_3 + ThreadLocalRandom.current().nextFloat() * TEXT_4 : 1.0F;
         this.time2 = var5;
         this.value5 = var7;
         this.identifier3 = var8;
         this.particleStyle = var9;
         this.value6 = var10;
         this.enabled = var11;
         this.amount16 = this.amount2;
         if (var9 == Particles.ParticleStyle.MODEL) {
            this.value8 = 0.0F;
         }
      }

      public void rotateParticle() {
         double var1 = TEXT_20 * Math.signum(this.value6 == 0.0F ? 1.0F : this.value6);
         double var3 = Math.cos(var1);
         double var5 = Math.sin(var1);
         double var7 = this.amount7 * var3 - this.amount9 * var5;
         double var9 = this.amount7 * var5 + this.amount9 * var3;
         this.amount7 = var7;
         this.amount9 = var9;
         this.amount8 = this.amount8 - TEXT_21;
         this.amount7 = this.amount7 + Math.cos(this.value7 + this.value8 * TEXT_22) * amount17;
         this.amount9 = this.amount9 + Math.sin(this.value7 + this.value8 * TEXT_23) * amount18;
         this.amount = this.amount + this.amount7;
         this.amount2 = this.amount2 + this.amount8;
         this.amount3 = this.amount3 + this.amount9;
         this.amount7 = this.amount7 * this.value5;
         this.amount8 = this.amount8 * this.value5;
         this.amount9 = this.amount9 * this.value5;
         this.value8 = this.value8 + this.value6;
      }

      public float getProgress3(long var1) {
         return Mth.clamp((float)(var1 - this.time) / (float)Math.max(1L, this.time2), 0.0F, 1.0F);
      }

      public void update() {
         this.updatePhysics(System.currentTimeMillis());
      }

      public static float easeOutQuad(float var0) {
         return var0 * var0 * (TEXT_50 - 2.0F * var0);
      }
   }

   private static final class ParticleTarget {
      public LivingEntity entity;
      public long time3 = System.currentTimeMillis();
      public long time4;
      public boolean enabled3;
      public boolean enabled4;
      public static final long TEXT_76 = 2500L;
      public static final long TEXT_77 = 2500L;

      public void setTarget(LivingEntity var1) {
         this.entity = var1;
         this.time3 = System.currentTimeMillis();
         this.time4 = TEXT_77;
      }

      public boolean isActive() {
         return this.entity != null && System.currentTimeMillis() - this.time3 < this.time4;
      }

      public void markUsed() {
         this.enabled3 = true;
         this.time3 = System.currentTimeMillis();
      }

      public ParticleTarget(LivingEntity var1) {
         this.time4 = TEXT_76;
         this.entity = var1;
      }
   }

   private static final class ParticleSprite {
      public final Entity entity2;
      public int count4;
      public static final float TEXT_78 = 20.0F;

      public ParticleSprite(Entity var1) {
         this.entity2 = var1;
      }

      public boolean hasTarget() {
         return this.count4 < 20 && this.entity2 != null && !this.entity2.isRemoved();
      }

      public float getProgress() {
         return this.count4 / TEXT_78;
      }
   }
}
