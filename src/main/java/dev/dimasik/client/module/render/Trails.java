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
import com.mojang.blaze3d.platform.NativeImage;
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
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.GlowPipelineFactory;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.TrailBuffer;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.EspGlowBlurPipeline;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.awt.Color;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class Trails extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(Trails.DIMASIK3, Trails.IMAGES_PARTICLES_BLOOM);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(Trails.DIMASIK4, Trails.IMAGES_TRAILS_WAITHPORNO);
   private static final Identifier identifier3 = Identifier.fromNamespaceAndPath(Trails.DIMASIK5, Trails.IMAGES_DASHTRAIL_DASHBLOOMSAMPLE);
   private static final int[] counts = new int[]{11, 23, 32, 16, 32};
   private static final int TEXT_37 = 160;
   private static final int TEXT_38 = 220;
   private static final double TEXT_39 = 0.12;
   private final MultiChoiceSetting mode;
   private final SliderSetting timeHealth;
   private final SliderSetting plotnost;
   private final SliderSetting masshtab;
   private final CheckboxSetting colorTemy;
   private final ColorSetting color;
   private final CheckboxSetting sebe;
   private final CheckboxSetting pervomLitse;
   private final CheckboxSetting players;
   private final CheckboxSetting druzya;
   private final MultiChoiceSetting modeTsveta;
   private final ColorSetting vybrannyyColor;
   private final SliderSetting maksimalnayaDistance;
   private final CheckboxSetting smoothingDvizheniya;
   private final CheckboxSetting segmenty;
   private final CheckboxSetting tochki;
   private final CheckboxSetting osveschenie;
   private final SliderSetting dlinaSleda;
   private final MultiChoiceSetting kachestvoOtrisovki;
   private final SliderSetting dlina;
   private final SliderSetting width;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color1;
   private final ColorSetting color2;
   private final ColorSetting color3;
   private final SliderSetting dlinaShleyfa;
   private final SliderSetting sizeChastits;
   private final SliderSetting speedPrizrakov;
   private final TrailBuffer trailBuffer;
   private ClientLevel level;
   private static final Identifier identifier4 = IdentifierFactory.getImageIdentifier(Trails.TARGETESP_GLOW);
   private final RenderPipeline pipeline;
   private final List<Trails.TrailStrip> trailStripList;
   private final List<Trails.PlayerTrail> playerTrailList;
   private final Map<Integer, Vec3> map;
   private final List<Trails.TrailTexture> trailTextureList2;
   private final List<List<Trails.TrailTexture>> trailTextureListList;
   private final List<Trails.TrailPoint> trailPointList;
   private final Random random;
   private boolean enabled3;
   private long time8;
   private TextureTarget textureTarget;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private Vec3 position3;
   private ClientLevel level2;
   private static final String TRAILS = "Trails";
   private static final String SHLEYF_RYVKA = "Шлейф рывка";
   private static final String MODE = "Режим";
   private static final String DIMA = "Дима";
   private static final String RYVOK = "Рывок";
   private static final String ENERGY = "Энергия";
   private static final String GHOSTS = "Призраки";
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_40 = 1.1F;
   private static final float TEXT_41 = 0.35F;
   private static final float TEXT_42 = 2.5F;
   private static final float TEXT_43 = 0.05F;
   private static final String PLOTNOST = "Плотность";
   private static final float TEXT_44 = 12.0F;
   private static final float TEXT_45 = 4.0F;
   private static final float TEXT_46 = 20.0F;
   private static final float TEXT_47 = 0.5F;
   private static final String MASSHTAB = "Масштаб";
   private static final float TEXT_48 = 0.55F;
   private static final float TEXT_49 = 1.8F;
   private static final float TEXT_50 = 0.05F;
   private static final String COLOR_TEMY = "Цвет темы";
   private static final String COLOR = "Цвет";
   private static final int TEXT_51 = -2342913;
   private static final String SEBE = "Себе";
   private static final String PERVOM_LITSE = "В первом лице";
   private static final String PLAYERS = "Игроки";
   private static final String DRUZYA = "Друзья";
   private static final String MODE_TSVETA = "Режим цвета";
   private static final String SLUCHAYNAYA_PALITRA = "Случайная палитра";
   private static final String SVOY = "Свой";
   private static final String KLIENT = "Клиент";
   private static final String RADUGA = "Радуга";
   private static final String VYBRANNYY_COLOR = "Выбранный цвет";
   private static final double TEXT_52 = 255.0;
   private static final String MAKSIMALNAYA_DISTANCE = "Максимальная дистанция";
   private static final float TEXT_53 = 25.0F;
   private static final float TEXT_54 = 15.0F;
   private static final float TEXT_55 = 100.0F;
   private static final String SMOOTHING_DVIZHENIYA = "Сглаживание движения";
   private static final String SEGMENTY = "Сегменты";
   private static final String TOCHKI = "Точки";
   private static final String OSVESCHENIE = "Освещение";
   private static final String DLINA_SLEDA = "Длина следа";
   private static final float TEXT_56 = 0.75F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 1.5F;
   private static final float TEXT_59 = 0.05F;
   private static final String KACHESTVO_OTRISOVKI = "Качество отрисовки";
   private static final String PROIZVODITELNOST = "Производительность";
   private static final String KACHESTVO = "Качество";
   private static final String MAKSIMALNOE_KACHESTVO = "Максимальное качество";
   private static final String DLINA = "Длина";
   private static final float TEXT_60 = 1.9F;
   private static final float TEXT_61 = 0.35F;
   private static final float TEXT_62 = 0.05F;
   private static final String WIDTH = "Ширина";
   private static final float TEXT_63 = 0.38F;
   private static final float TEXT_64 = 0.08F;
   private static final float TEXT_65 = 0.6F;
   private static final float TEXT_66 = 0.02F;
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR_1 = "Цвет 1";
   private static final int TEXT_67 = -2342913;
   private static final String COLOR_2 = "Цвет 2";
   private static final int TEXT_68 = -10709505;
   private static final String COLOR_3 = "Цвет 3";
   private static final int TEXT_69 = -44927;
   private static final String DLINA_SHLEYFA = "Длина шлейфа";
   private static final float TEXT_70 = 25.0F;
   private static final float TEXT_71 = 10.0F;
   private static final float TEXT_72 = 50.0F;
   private static final String SIZE_CHASTITS = "Размер частиц";
   private static final float TEXT_73 = 0.6F;
   private static final float TEXT_74 = 0.3F;
   private static final float TEXT_75 = 1.2F;
   private static final float TEXT_76 = 0.05F;
   private static final String SPEED_PRIZRAKOV = "Скорость призраков";
   private static final float TEXT_77 = 3.0F;
   private static final float TEXT_78 = 10.0F;
   private static final float TEXT_79 = 0.5F;
   private static final String DIMASIK_TRAILS_GHOSTS = "dimasik/trails_ghosts";
   private static final long TEXT_80 = 1234567891L;
   private static final String DIMASIK_DIMA_TRAILS = "dimasik/dima_trails";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_TRAILS_RIBBON = "dimasik/trails_ribbon";
   private static final String TRAILS_RIBBON = "trails_ribbon";
   private static final String TRAILS_RIBBON2 = "trails_ribbon";
   private static final String TRAILSSTYLE = "TrailsStyle";
   private static final String DIMASIK = "dimasik";
   private static final String DIMASIK2 = "dimasik";
   private static final String GHOSTS2 = "Призраки";
   private static final String RYVOK2 = "Рывок";
   private static final double TEXT_81 = 0.08;
   private static final double TEXT_82 = 0.08;
   private static final float TEXT_83 = 16.0F;
   private static final float TEXT_84 = 0.05F;
   private static final String PROIZVODITELNOST2 = "Производительность";
   private static final String MAKSIMALNOE_KACHESTVO2 = "Максимальное качество";
   private static final float TEXT_85 = 0.3333333F;
   private static final float TEXT_86 = 5.0F;
   private static final String PROIZVODITELNOST3 = "Производительность";
   private static final String MAKSIMALNOE_KACHESTVO3 = "Максимальное качество";
   private static final float TEXT_87 = 1.1F;
   private static final float TEXT_88 = 0.333333F;
   private static final float TEXT_89 = 0.035F;
   private static final String PROIZVODITELNOST4 = "Производительность";
   private static final String MAKSIMALNOE_KACHESTVO4 = "Максимальное качество";
   private static final float TEXT_90 = 0.5F;
   private static final String SVOY2 = "Свой";
   private static final String SLUCHAYNAYA_PALITRA2 = "Случайная палитра";
   private static final String RADUGA2 = "Радуга";
   private static final float TEXT_91 = 360.0F;
   private static final int TEXT_92 = -16777216;
   private static final long TEXT_93 = 1000L;
   private static final float TEXT_94 = 1000.0F;
   private static final float TEXT_95 = 0.8F;
   private static final int TEXT_96 = -16777216;
   private static final String GHOSTS3 = "Призраки";
   private static final String RYVOK3 = "Рывок";
   private static final String ENERGY2 = "Энергия";
   private static final double TEXT_97 = 20.0;
   private static final double TEXT_98 = 2.0;
   private static final float TEXT_99 = 0.65F;
   private static final double TEXT_100 = 40.0;
   private static final float TEXT_101 = 0.6F;
   private static final float TEXT_102 = 1.25F;
   private static final double TEXT_103 = 0.8;
   private static final float TEXT_104 = 220.0F;
   private static final double TEXT_105 = 0.015;
   private static final double TEXT_106 = 0.5;
   private static final double TEXT_107 = 50.0;
   private static final double TEXT_108 = 360.0;
   private static final double TEXT_109 = 0.1;
   private static final double TEXT_110 = 1.7;
   private static final double TEXT_111 = 1.8;
   private static final double TEXT_112 = 1.7;
   private static final float TEXT_113 = 0.08F;
   private static final float TEXT_114 = 0.16F;
   private static final float TEXT_115 = 0.3F;
   private static final float TEXT_116 = 0.56F;
   private static final float TEXT_117 = 12.0F;
   private static final float TEXT_118 = 12.0F;
   private static final float TEXT_119 = 12.0F;
   private static final float TEXT_120 = 0.05F;
   private static final double TEXT_121 = 100.0;
   private static final double TEXT_122 = 360.0;
   private static final double TEXT_123 = 180.0;
   private static final double TEXT_124 = 360.0;
   private static final double TEXT_125 = 180.0;
   private static final float TEXT_126 = 0.25F;
   private static final float TEXT_127 = 0.05F;
   private static final float TEXT_128 = 0.033F;
   private static final float TEXT_129 = 0.1F;
   private static final float TEXT_130 = 0.45F;
   private static final float TEXT_131 = 0.033F;
   private static final float TEXT_132 = 0.1F;
   private static final float TEXT_133 = 0.15F;
   private static final float TEXT_134 = 1.75F;
   private static final float TEXT_135 = 1.75F;
   private static final float TEXT_136 = 0.21568628F;
   private static final float TEXT_137 = 6.0F;
   private static final float TEXT_138 = 4.0F;
   private static final float TEXT_139 = 0.43137255F;
   private static final float TEXT_140 = 0.8F;
   private static final float TEXT_141 = 0.02F;
   private static final float TEXT_142 = 255.0F;
   private static final float TEXT_143 = 255.0F;
   private static final float TEXT_144 = 1.33333F;
   private static final float TEXT_145 = 0.5F;
   private static final float TEXT_146 = 0.5F;
   private static final double TEXT_147 = 0.008;
   private static final long TEXT_148 = 8L;
   private static final long TEXT_149 = 16L;
   private static final double TEXT_150 = 0.0025;
   private static final float TEXT_151 = 1000.0F;
   private static final double TEXT_152 = 0.9;
   private static final double amount19 = 1.0E-8;
   private static final long TEXT_153 = 1000000L;
   private static final float TEXT_154 = 0.001F;
   private static final float TEXT_155 = 0.5F;
   private static final float TEXT_156 = 1.1F;
   private static final float TEXT_157 = 3.0F;
   private static final float TEXT_158 = 3.0F;
   private static final float TEXT_159 = 0.35F;
   private static final float TEXT_160 = 1.9F;
   private static final float TEXT_161 = 0.06F;
   private static final float TEXT_162 = 0.94F;
   private static final float TEXT_163 = 0.024F;
   private static final float TEXT_164 = 0.06F;
   private static final double amount20 = 1.0E-8;
   private static final float TEXT_165 = 1.7F;
   private static final float TEXT_166 = 0.35F;
   private static final float TEXT_167 = 1.4F;
   private static final float TEXT_168 = 1.2F;
   private static final float TEXT_169 = 1.1F;
   private static final float TEXT_170 = 0.7F;
   private static final float TEXT_171 = 1.7F;
   private static final float TEXT_172 = 0.58F;
   private static final float TEXT_173 = 1.05F;
   private static final double TEXT_174 = 0.5;
   private static final float TEXT_175 = 0.1F;
   private static final float TEXT_176 = 0.02F;
   private static final float TEXT_177 = 0.6F;
   private static final float TEXT_178 = 0.4F;
   private static final float value8 = (float) (Math.PI * 2);
   private static final float TEXT_179 = 2.65F;
   private static final float value9 = (float) (Math.PI * 2);
   private static final float TEXT_180 = 1.45F;
   private static final float TEXT_181 = 1.8F;
   private static final float value10 = (float) (Math.PI * 2);
   private static final float TEXT_182 = 0.72F;
   private static final float TEXT_183 = 0.46F;
   private static final float TEXT_184 = 0.14F;
   private static final float TEXT_185 = 0.42F;
   private static final float TEXT_186 = 0.68F;
   private static final float TEXT_187 = 0.08F;
   private static final double amount21 = 1.0E-8;
   private static final float TEXT_188 = 0.28F;
   private static final float TEXT_189 = 0.72F;
   private static final float value11 = (float) (Math.PI * 2);
   private static final float TEXT_190 = 0.86F;
   private static final float TEXT_191 = 3.0F;
   private static final double amount22 = 1.0E-8;
   private static final double amount23 = 1.0E-8;
   private static final double amount24 = 1.0E-6;
   private static final double TEXT_192 = 1.22;
   private static final double TEXT_193 = 0.5;
   private static final double TEXT_194 = 0.92;
   private static final double amount25 = 1.0E-8;
   private static final double TEXT_195 = 0.2;
   private static final double TEXT_196 = 0.6;
   private static final double TEXT_197 = 0.2;
   private static final float TEXT_198 = 255.0F;
   private static final long TEXT_199 = 1000000L;
   private static final float TEXT_200 = 1000.0F;
   private static final float TEXT_201 = 0.5F;
   private static final float TEXT_202 = 1.1F;
   private static final float TEXT_203 = 3.0F;
   private static final float TEXT_204 = 0.7F;
   private static final float TEXT_205 = 2.6F;
   private static final float TEXT_206 = 0.5F;
   private static final float TEXT_207 = 3.0F;
   private static final float TEXT_208 = 0.35F;
   private static final float TEXT_209 = 1.9F;
   private static final float TEXT_210 = 4.0F;
   private static final String TRAILSSTYLE2 = "TrailsStyle";
   private static final float TEXT_211 = 5.5F;
   private static final float TEXT_212 = 1.35F;
   private static final String TRAILSSTYLE3 = "TrailsStyle";
   private static final String TRAILS_GLOW_MASK = "trails-glow-mask";
   private static final float TEXT_213 = -1.0F;
   private static final float TEXT_214 = 0.02F;
   private static final float TEXT_215 = 255.0F;
   private static final float TEXT_216 = 0.2F;
   private static final float TEXT_217 = 1.05F;
   private static final float TEXT_218 = 0.12F;
   private static final float TEXT_219 = 0.28F;
   private static final double TEXT_220 = 1.55;
   private static final double TEXT_221 = 0.2;
   private static final double TEXT_222 = 1.15;
   private static final float TEXT_223 = 0.95F;
   private static final float TEXT_224 = 0.65F;
   private static final double TEXT_225 = 0.002;
   private static final double TEXT_226 = 0.004;
   private static final double TEXT_227 = 0.72;
   private static final double TEXT_228 = 0.72;
   private static final double TEXT_229 = 4.0;
   private static final double TEXT_230 = 0.12;
   private static final double TEXT_231 = -1.0;
   private static final double amount26 = 1.0E-4;
   private static final float TEXT_232 = 0.15F;
   private static final double TEXT_233 = 0.06;
   private static final double TEXT_234 = 0.12;
   private static final double TEXT_235 = 12.0;
   private static final double TEXT_236 = 4.0;
   private static final double TEXT_237 = 0.2;
   private static final long TEXT_238 = 350L;
   private static final float TEXT_239 = 1000.0F;
   private static final double TEXT_240 = 8.0;
   private static final double TEXT_241 = 0.1;
   private static final double TEXT_242 = 0.7;
   private static final double TEXT_243 = 0.5;
   private static final double TEXT_244 = 0.22;
   private static final double TEXT_245 = 0.12;
   private static final double TEXT_246 = 0.14;
   private static final double TEXT_247 = 0.12;
   private static final double TEXT_248 = 0.5;
   private static final double TEXT_249 = 0.3;
   private static final double TEXT_250 = 0.5;
   private static final double TEXT_251 = 0.14;
   private static final double amount27 = 1.0E-4;
   private static final float TEXT_252 = 0.42F;
   private static final float TEXT_253 = 0.14F;
   private static final float TEXT_254 = 0.08F;
   private static final float TEXT_255 = 0.9F;
   private static final float TEXT_256 = 0.1F;
   private static final double TEXT_257 = 0.5;
   private static final double TEXT_258 = 12.0;
   private static final String SAMPLER02 = "Sampler0";
   private static final double TEXT_259 = 0.5;
   private static final double TEXT_260 = 0.5;
   private static final float TEXT_261 = 0.5F;
   private static final float TEXT_262 = -2.0F;
   private static final double TEXT_263 = 2.0;
   private static final float TEXT_264 = 360.0F;
   private static final float TEXT_265 = 180.0F;
   private static final float TEXT_266 = 360.0F;
   private static final String TRAILS2 = "trails";
   private static final String TRAILSVERTICES = "trailsVertices";
   private static final String TRAILSCORE = "trailsCore";
   private static final String TRAILSGLOWMASK = "trailsGlowMask";
   private static final String TRAILSSTYLEUNIFORMS = "trailsStyleUniforms";
   private static final String TRAILSRIBBONVERTICES = "trailsRibbonVertices";
   private static final float TEXT_267 = 0.02F;
   private static final String GHOSTS4 = "Призраки";
   private static final String GHOSTS5 = "Призраки";
   private static final String GHOSTS6 = "Призраки";
   private static final String ENERGY3 = "Энергия";
   private static final String ENERGY4 = "Энергия";
   private static final String ENERGY5 = "Энергия";
   private static final String ENERGY6 = "Энергия";
   private static final String ENERGY7 = "Энергия";
   private static final String ENERGY8 = "Энергия";
   private static final String RYVOK4 = "Рывок";
   private static final String RYVOK5 = "Рывок";
   private static final String RYVOK6 = "Рывок";
   private static final String RYVOK7 = "Рывок";
   private static final String RYVOK8 = "Рывок";
   private static final String RYVOK9 = "Рывок";
   private static final String RYVOK10 = "Рывок";
   private static final String RYVOK11 = "Рывок";
   private static final String SVOY3 = "Свой";
   private static final String RYVOK12 = "Рывок";
   private static final String RYVOK13 = "Рывок";
   private static final String RYVOK14 = "Рывок";
   private static final String RYVOK15 = "Рывок";
   private static final String RYVOK16 = "Рывок";
   private static final String DIMA2 = "Дима";
   private static final String DIMA3 = "Дима";
   private static final String DIMA4 = "Дима";
   private static final String DIMA5 = "Дима";
   private static final String DIMA6 = "Дима";
   private static final String DIMASIK3 = "dimasik";
   private static final String IMAGES_PARTICLES_BLOOM = "images/particles/bloom.png";
   private static final String DIMASIK4 = "dimasik";
   private static final String IMAGES_TRAILS_WAITHPORNO = "images/trails/waithporno.png";
   private static final String DIMASIK5 = "dimasik";
   private static final String IMAGES_DASHTRAIL_DASHBLOOMSAMPLE = "images/dashtrail/dashbloomsample.png";
   private static final String TARGETESP_GLOW = "targetesp/glow";

   private void render(WorldRenderEvent var1) {
      if (mc.options.getCameraType().isFirstPerson()) {
         this.clearTrail2();
      } else {
         long var2 = System.currentTimeMillis();
         float var4 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var5 = new Vec3(
            Mth.lerp(var4, mc.player.xo, mc.player.getX()),
            Mth.lerp(var4, mc.player.yo, mc.player.getY()),
            Mth.lerp(var4, mc.player.zo, mc.player.getZ())
         );
         Vec3 var6 = mc.player.getDeltaMovement();
         double var7 = Math.sqrt(var6.x * var6.x + var6.z * var6.z);
         if (var7 > TEXT_147 && var2 - this.time8 >= TEXT_148) {
            if (!this.trailPointList.isEmpty() && this.trailPointList.getLast().position.distanceToSqr(var5) > 1.0) {
               this.trailPointList.clear();
            }

            if (this.trailPointList.isEmpty()) {
               this.trailPointList.add(new Trails.TrailPoint(new Vec3(mc.player.xo, mc.player.yo, mc.player.zo), var2 - TEXT_149));
            }

            if (this.trailPointList.getLast().position.distanceToSqr(var5) > TEXT_150) {
               this.trailPointList.add(new Trails.TrailPoint(var5, var2));
               if (this.trailPointList.size() > 220) {
                  this.trailPointList.removeFirst();
               }
            } else {
               this.trailPointList.set(this.trailPointList.size() - 1, new Trails.TrailPoint(var5, var2));
            }

            this.time8 = var2;
         }

         long var9 = Math.round(this.dlina.getValue() * TEXT_151);
         this.trailPointList.removeIf(var4x -> var2 - var4x.time > var9);
         if (this.trailPointList.size() >= 2) {
            BufferBuilder var11 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
            Matrix4f var12 = var1.getPoseStack().last().pose();
            Vec3 var13 = mc.gameRenderer.mainCamera().position();
            int var14 = this.drawTrail(var11, var12, var13, var2, var9);
            this.drawMesh(var11, var14, var2);
         }
      }
   }

   private static void addColoredVertex(BufferBuilder var0, Matrix4f var1, Vec3 var2, float var3, float var4, int var5) {
      Vector4f var6 = ColorHelper.toVector4f(var5);
      var0.addVertex(var1, (float)var2.x, (float)var2.y, (float)var2.z).setUv(var3, var4).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private static float angleDifference(float var0, float var1) {
      float var2 = Math.abs(var0 - var1) % TEXT_264;
      return var2 > TEXT_265 ? TEXT_266 - var2 : var2;
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      if (!this.mode.matchesOption(GHOSTS2)) {
         this.clearTrail();
      }

      if (this.mode.matchesOption(RYVOK2) && mc.player != null && mc.level != null) {
         this.loadTextures();

         for (Player var3 : mc.level.players()) {
            if (this.shouldRenderTrail(var3)) {
               Vec3 var4 = var3.position();
               Vec3 var5 = this.map.get(var3.getId());
               this.map.put(var3.getId(), var4);
               if (var5 != null) {
                  double var6 = var4.x - var5.x;
                  double var8 = var4.y - var5.y;
                  double var10 = var4.z - var5.z;
                  double var12 = Math.sqrt(var6 * var6 + var10 * var10);
                  if (!(var12 < TEXT_81)) {
                     float var14 = this.getQualityScale();
                     double var15 = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
                     int var17 = Mth.clamp((int)(var15 / TEXT_82 * var14), 1, (int)(TEXT_83 * var14));
                     boolean var18 = this.segmenty.getValue() || this.tochki.getValue();

                     for (int var19 = 0; var19 < var17; var19++) {
                        float var20 = (float)var19 / var17;

                        while (this.playerTrailList.size() >= 220) {
                           this.playerTrailList.removeFirst();
                        }

                        this.playerTrailList.add(new Trails.PlayerTrail(var3, var5, var4, var20, this.getLength(), var18));
                     }
                  }
               }
            }
         }

         this.map.keySet().removeIf(var0 -> mc.level.getEntity(var0) == null);

         for (Trails.PlayerTrail var23 : this.playerTrailList) {
            if (var23.getProgress() >= 1.0F && var23.value2 != 0.0F) {
               var23.value2 = 0.0F;
            }
         }

         this.playerTrailList.removeIf(var0 -> var0.getProgress() >= 1.0F && var0.value2 == 0.0F && var0.value < TEXT_267);
         boolean var22 = this.smoothingDvizheniya.getValue();
         Trails.PlayerTrail var24 = null;

         for (Trails.PlayerTrail var26 : this.playerTrailList) {
            if (var26.value > TEXT_84) {
               if (var24 != null) {
                  var24.updateTrail(var22 ? var26 : null);
               }

               var24 = var26;
            }
         }

         if (var24 != null) {
            var24.updateTrail(null);
         }
      }
   }

   private static int getFadeColor(float var0) {
      return ColorHelper.packArgb(255, 255, 255, Math.round(TEXT_198 * Mth.clamp(var0, 0.0F, 1.0F)));
   }

   private void clearTrail() {
      this.trailBuffer.clear();
      this.level = null;
   }

   @Override
   public void onEnable() {
      this.clear();
      this.loadTextures();
   }

   private Vec3[] smoothPoints(Vec3[] var1) {
      Vec3[] var2 = new Vec3[var1.length + 1];
      var2[0] = var1[0];
      var2[var2.length - 1] = var1[var1.length - 1];

      for (int var3 = 1; var3 < var2.length - 1; var3++) {
         Vec3 var4 = var1[var3 - 1].add(var1[var3]);
         if (var4.lengthSqr() < amount24) {
            var2[var3] = var1[var3];
         } else {
            Vec3 var5 = var4.normalize();
            double var6 = Math.abs(var5.dot(var1[var3]));
            double var8 = Math.min(TEXT_192, 1.0 / Math.max(TEXT_193, var6));
            var2[var3] = var5.scale(var8);
         }
      }

      return var2;
   }

   private int addRibbonQuad(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      Vec3 var4,
      Vec3 var5,
      Vec3 var6,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      int var15,
      int var16
   ) {
      double var17 = var9 * TEXT_259;
      double var19 = var11 * TEXT_260;
      Vec3 var21 = var3.add(var6.scale(var7));
      Vec3 var22 = var21.add(var4.scale(-var17)).add(var5.scale(var19));
      Vec3 var23 = var21.add(var4.scale(var17)).add(var5.scale(var19));
      Vec3 var24 = var21.add(var4.scale(var17)).add(var5.scale(-var19));
      Vec3 var25 = var21.add(var4.scale(-var17)).add(var5.scale(-var19));
      this.addVertex(var1, var2, var22, 0.0F, 0.0F, var13);
      this.addVertex(var1, var2, var23, 1.0F, 0.0F, var14);
      this.addVertex(var1, var2, var24, 1.0F, 1.0F, var15);
      this.addVertex(var1, var2, var25, 0.0F, 1.0F, var16);
      return 4;
   }

   private void render10(WorldRenderEvent var1) {
      if (mc.options.getCameraType().isFirstPerson()) {
         this.clearTrail();
      } else {
         if (this.level != mc.level) {
            this.clearTrail();
         }

         this.level = mc.level;
         int var2 = this.dlinaShleyfa.getValue().intValue() * 30;
         float var3 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         double var4 = ((double)mc.level.getGameTime() + var3) / TEXT_97;
         Vec3 var6 = new Vec3(
            Mth.lerp(var3, mc.player.xo, mc.player.getX()),
            Mth.lerp(var3, mc.player.yo, mc.player.getY()),
            Mth.lerp(var3, mc.player.zo, mc.player.getZ())
         );
         this.trailBuffer.addPoint(var6, var4, var2);
         TrailBuffer.TrailSnapshot var7 = this.trailBuffer.createSnapshot(var2);
         Camera var8 = mc.gameRenderer.mainCamera();
         Vec3 var9 = toVec3(new Vector3f(1.0F, 0.0F, 0.0F).rotate(var8.rotation()));
         Vec3 var10 = toVec3(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var8.rotation()));
         Matrix4f var11 = var1.getPoseStack().last().pose();
         BufferBuilder var12 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var13 = 0;
         double var14 = var4 * TEXT_98 * this.speedPrizrakov.getValue().floatValue();
         float var16 = TEXT_99;
         int var17 = var7.points().size();
         float var18 = (float)Math.min(1.0, TEXT_100 / var7.length());
         float var19 = this.sizeChastits.getValue() / TEXT_101 * TEXT_102;

         for (int var20 = 0; var20 < 3; var16 = -var16) {
            for (int var21 = 0; var21 < var17; var21++) {
               TrailBuffer.MotionTrailPoint var22 = var7.points().get(var21);
               float var23 = (float)Mth.clamp((var4 - var22.time()) / TEXT_103, 0.0, 1.0);
               float var24 = 1.0F - var21 / (float)var7.length();
               float var25 = 1.0F - var23 * var23;
               int var26 = (int)(TEXT_104 * var24 * var25 * var18);
               if (var26 > 5) {
                  double var27 = var14 - var21 * TEXT_105;
                  double var29 = (Math.sin(var27) + 1.0) * TEXT_106;
                  double var31 = Math.toRadians(var20 * 90 + var27 * TEXT_107 % TEXT_108);
                  Vec3 var33 = var22.position()
                     .subtract(var8.position())
                     .add(Math.cos(var31) * var16, var20 % 2 == 0 ? TEXT_109 + TEXT_110 * var29 : TEXT_111 - TEXT_112 * var29, Math.sin(var31) * var16);
                  float var34 = (TEXT_113 + TEXT_114 * var24) * var25 * var19;
                  float var35 = (TEXT_115 + TEXT_116 * var24) * var25 * var19;
                  var33 = var33.add(-var34 / TEXT_117, -var34 / TEXT_118, 0.0).add(var9.scale(var34 / TEXT_119)).add(var10.scale(var34 / 2.0F));
                  int var36 = Math.round(var26 * TEXT_120);
                  var13 += this.addRibbonQuad(
                     var12,
                     var11,
                     var33,
                     var9,
                     var10,
                     Vec3.ZERO,
                     0.0,
                     var35,
                     var35,
                     this.getWaveColor(var21 * 2, var36, var4),
                     this.getWaveColor(var21 * 4, var36, var4),
                     this.getWaveColor(var21 * 8, var36, var4),
                     this.getWaveColor(var21 * 16, var36, var4)
                  );
                  var13 += this.addRibbonQuad(
                     var12,
                     var11,
                     var33,
                     var9,
                     var10,
                     Vec3.ZERO,
                     0.0,
                     var34,
                     var34,
                     this.getWaveColor(var21 * 2, var26, var4),
                     this.getWaveColor(var21 * 4, var26, var4),
                     this.getWaveColor(var21 * 8, var26, var4),
                     this.getWaveColor(var21 * 16, var26, var4)
                  );
               }
            }

            var20++;
         }

         this.drawMesh(var12, identifier4, var13, this.pipeline);
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorHelper.toVector4f(var6);
      var1.addVertex(var2, (float)var3.x, (float)var3.y, (float)var3.z).setUv(var4, var5).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private float getQualityFactor() {
      return switch (this.kachestvoOtrisovki.getModuleOption().getText()) {
         case PROIZVODITELNOST3 -> TEXT_87;
         case MAKSIMALNOE_KACHESTVO3 -> TEXT_88;
         default -> 1.0F;
      };
   }

   private Vec3[] normalizeVectors(Vec3[] var1) {
      Vec3[] var2 = new Vec3[var1.length];
      Vec3 var3 = this.computePerpendicular(this.getTangent(var1, 0));

      for (int var4 = 0; var4 < var1.length; var4++) {
         Vec3 var5 = this.getTangent(var1, var4);
         Vec3 var6 = var3.subtract(var5.scale(var3.dot(var5)));
         if (var6.lengthSqr() < amount23) {
            var6 = this.computePerpendicular(var5);
         }

         var6 = var6.normalize();
         if (var6.dot(var3) < 0.0) {
            var6 = var6.reverse();
         }

         var2[var4] = var6;
         var3 = var6;
      }

      return var2;
   }

   private void trimTrails() {
      long var1 = System.currentTimeMillis();
      this.trailStripList.removeIf(var2 -> var2.canSpawnPoint(var1));
   }

   private void clear() {
      this.clearTrail();
      this.trailStripList.clear();
      this.playerTrailList.clear();
      this.map.clear();
      this.position3 = null;
      this.level2 = null;
      this.clearTrail2();
   }

   private float getFadeAlpha(Trails.TrailPoint var1, long var2, long var4) {
      return 1.0F - Mth.clamp((float)(var2 - var1.time) / (float)var4, 0.0F, 1.0F);
   }

   private void addTrail(Vec3 var1, Vec3 var2, Vec3 var3, float var4, double var5) {
      while (this.trailStripList.size() >= 160) {
         this.trailStripList.removeFirst();
      }

      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      long var8 = Math.max(TEXT_238, (long)(this.timeHealth.getValue() * TEXT_239));
      float var10 = this.masshtab.getValue();
      float var11 = Mth.clamp((float)(var5 * TEXT_240), 0.0F, 1.0F);
      int var12 = 2 + var7.nextInt(2);

      for (int var13 = 0; var13 < var12; var13++) {
         if (this.trailStripList.size() >= 160) {
            this.trailStripList.removeFirst();
         }

         double var14 = (var7.nextDouble() - TEXT_241) * var4 * TEXT_242;
         double var16 = (var7.nextDouble() - TEXT_243) * (TEXT_244 + var11 * TEXT_245);
         double var18 = var7.nextDouble() * (TEXT_246 + var11 * TEXT_247);
         Vec3 var20 = var1.add(0.0, var14, 0.0).add(var3.scale(var16)).add(var2.scale(var18));
         Vec3 var21 = var2.add(var3.scale((var7.nextDouble() - TEXT_248) * TEXT_249)).add(0.0, (var7.nextDouble() - TEXT_250) * TEXT_251, 0.0);
         var21 = var21.lengthSqr() < amount27 ? var2 : var21.normalize();
         float var22 = var10 * (TEXT_252 + var7.nextFloat() * TEXT_253 + var11 * TEXT_254);
         float var23 = var22 * (TEXT_255 + var7.nextFloat() * TEXT_256);
         float var24 = (float)((var7.nextDouble() - TEXT_257) * TEXT_258);
         this.trailStripList.add(new Trails.TrailStrip(var20, var21, var22, var23, var24, var8));
      }
   }

   private void renderTrail(BufferBuilder var1, Identifier var2, int var3) {
      this.drawMesh(var1, var2, var3, this.pipeline2);
   }

   private static float easeInOutQuad(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < TEXT_261 ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow(TEXT_262 * var0 + 2.0F, TEXT_263) / 2.0F;
   }

   private int renderTrail(BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, int var13) {
      float var14 = var9 * TEXT_145;
      float var15 = var10 * TEXT_146;
      var2.pushPose();
      var2.translate(var3, var5, var7);
      var2.mulPose(Axis.YP.rotationDegrees(-var11));
      var2.mulPose(Axis.XP.rotationDegrees(var12));
      Matrix4f var16 = var2.last().pose();
      Vector4f var17 = ColorHelper.toVector4f(var13);
      var1.addVertex(var16, -var14, -var15, 0.0F).setUv(0.0F, 0.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, -var14, var15, 0.0F).setUv(0.0F, 1.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, var14, var15, 0.0F).setUv(1.0F, 1.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, var14, -var15, 0.0F).setUv(1.0F, 0.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var2.popPose();
      return 4;
   }

   private int getTrailColor() {
      return switch (this.modeTsveta.getModuleOption().getText()) {
         case SVOY2 -> this.vybrannyyColor.getValue();
         case SLUCHAYNAYA_PALITRA2 -> Color.getHSBColor(this.random.nextInt(361) / TEXT_91, 1.0F, 1.0F).getRGB() | TEXT_92;
         case RADUGA2 -> Color.getHSBColor((float)(System.currentTimeMillis() % TEXT_93) / TEXT_94, TEXT_95, 1.0F).getRGB() | TEXT_96;
         default -> ThemeManager.getThemeColor2(ThemeColor.MAIN);
      };
   }

   private void clearTrail2() {
      this.trailPointList.clear();
      this.time8 = 0L;
   }

   private static Vec3 toVec3(Vector3f var0) {
      return new Vec3(var0.x(), var0.y(), var0.z());
   }

   private int scaleColor(int var1, float var2) {
      var2 = Mth.clamp(var2, 0.0F, 1.0F);
      return ColorHelper.packArgb(
         (int)(ColorHelper.getRed(var1) * var2),
         (int)(ColorHelper.getGreen(var1) * var2),
         (int)(ColorHelper.getBlue(var1) * var2),
         ColorHelper.getAlpha(var1)
      );
   }

   private void renderPlayerTrail(WorldRenderEvent var1) {
      if (!mc.options.getCameraType().isFirstPerson()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = new Vec3(
            Mth.lerp(var2, mc.player.xo, mc.player.getX()),
            Mth.lerp(var2, mc.player.yo, mc.player.getY()),
            Mth.lerp(var2, mc.player.zo, mc.player.getZ())
         );
         this.addPoint(var3);
         this.trimTrails();
         if (!this.trailStripList.isEmpty()) {
            Camera var4 = mc.gameRenderer.mainCamera();
            Vec3 var5 = var4.position();
            Vec3 var6 = toVec3(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var4.rotation())).normalize();
            Vec3 var7 = toVec3(new Vector3f(TEXT_213, 0.0F, 0.0F).rotate(var4.rotation())).normalize();
            Vec3 var8 = toVec3(new Vector3f(0.0F, 0.0F, 1.0F).rotate(var4.rotation())).normalize();
            Matrix4f var9 = var1.getPoseStack().last().pose();
            int var10 = this.colorTemy.getValue() ? ColorHelper.getRainbowColor(0) : this.color.getValue();
            int var11 = ColorHelper.getRed(var10);
            int var12 = ColorHelper.getGreen(var10);
            int var13 = ColorHelper.getBlue(var10);
            long var14 = System.currentTimeMillis();
            this.render(var9, var5, var7, var6, var8, var14, var11, var12, var13, true);
            this.render(var9, var5, var7, var6, var8, var14, var11, var12, var13, false);
         }
      }
   }

   private Vec3 getTangent(Vec3[] var1, int var2) {
      Vec3 var3 = var1[Math.max(0, var2 - 1)];
      Vec3 var4 = var1[Math.min(var1.length - 1, var2 + 1)];
      Vec3 var5 = var4.subtract(var3);
      return var5.lengthSqr() < amount22 ? new Vec3(0.0, 0.0, 1.0) : var5.normalize();
   }

   private void render19(WorldRenderEvent var1) {
      this.loadTextures();
      if (!this.playerTrailList.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = mc.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         PoseStack var5 = var1.getPoseStack();
         float var6 = this.getQualityFactor();
         float var7 = this.osveschenie.getValue() ? 1.0F : 0.0F;
         boolean var8 = this.tochki.getValue() || this.segmenty.getValue();
         ArrayList<Trails.PlayerTrail> var9 = new ArrayList<>();

         for (Trails.PlayerTrail var11 : this.playerTrailList) {
            var11.animateWidth();
            if (var11.value >= TEXT_127 && var11.trailSegment.getCurrentTexture() != null) {
               var9.add(var11);
            }
         }

         if (!var9.isEmpty()) {
            HashMap<Identifier, List<Trails.PlayerTrail>> var32 = new HashMap<>();

            for (Trails.PlayerTrail var12 : var9) {
               var32.computeIfAbsent(var12.trailSegment.getCurrentTexture().id, var0 -> new ArrayList<>()).add(var12);
            }

            for (Entry<Identifier, List<Trails.PlayerTrail>> var36 : var32.entrySet()) {
               BufferBuilder var13 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var14 = 0;

               for (Trails.PlayerTrail var16 : var36.getValue()) {
                  Trails.TrailTexture var17 = var16.trailSegment.getCurrentTexture();
                  if (var17 != null) {
                     float var18 = var16.value;
                     double var19 = var16.lerpAmount2(var2) - var4.x;
                     double var21 = var16.lerpWidth2(var2) - var4.y;
                     double var23 = var16.lerpAmount(var2) - var4.z;
                     float var25 = TEXT_128 * var18 * var6 * TEXT_129;
                     float var26 = var17.w * var25;
                     float var27 = var17.h * var25;
                     int var28 = ColorHelper.lerpColor(var16.count2, -1, TEXT_130);
                     var28 = ColorHelper.withAlpha(this.scaleColor(var28, 1.0F), var18);
                     var14 += this.renderTrail(var13, var5, var19, var21, var23, var26, var27, var16.values[0], var16.values[1], var28);
                  }
               }

               this.renderTrail(var13, (Identifier)var36.getKey(), var14);
            }

            BufferBuilder var35 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var37 = 0;

            for (Trails.PlayerTrail var40 : var9) {
               Trails.TrailTexture var43 = var40.trailSegment.getCurrentTexture();
               if (var43 != null) {
                  float var45 = var40.value;
                  double var47 = var40.lerpAmount2(var2) - var4.x;
                  double var50 = var40.lerpWidth2(var2) - var4.y;
                  double var51 = var40.lerpAmount(var2) - var4.z;
                  float var52 = TEXT_131 * var45 * var6 * TEXT_132;
                  float var24 = var43.w * var52;
                  float var54 = var43.h * var52;
                  float var56 = (float)Math.sqrt(var24 * var24 + var54 * var54);
                  float var58 = 1.0F - var40.getProgress();
                  int var61 = ColorHelper.lerpColor(var40.count2, -1, TEXT_133);
                  var37 += this.renderTrail(
                     var35,
                     var5,
                     var47,
                     var50,
                     var51,
                     var56 / TEXT_134 * 2.0F,
                     var56 / TEXT_135 * 2.0F,
                     var3.yRot(),
                     var3.xRot(),
                     ColorHelper.withAlpha(var61, TEXT_136 * var45)
                  );
                  if (var7 > 0.0F) {
                     float var29 = var45 * var7;
                     float var30 = var56 * (1.0F + TEXT_137 * var58 * var29);
                     int var31 = ColorHelper.withAlpha(this.scaleColor(var61, var29 / TEXT_138), Math.min(var29 / 2.0F / var6, 1.0F) * TEXT_139);
                     var37 += this.renderTrail(var35, var5, var47, var50, var51, var30, var30, var3.yRot(), var3.xRot(), var31);
                  }
               }
            }

            this.renderTrail(var35, identifier3, var37);
            if (var8) {
               BufferBuilder var39 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var41 = 0;

               for (Trails.PlayerTrail var46 : var9) {
                  if (!var46.trailQuadList.isEmpty()) {
                     float var48 = var46.value;
                     double var49 = var46.lerpAmount2(var2) - var4.x;
                     double var20 = var46.lerpWidth2(var2) - var4.y;
                     double var22 = var46.lerpAmount(var2) - var4.z;
                     float var53 = this.getQuality() * (TEXT_140 + var48);

                     for (Trails.TrailQuad var57 : var46.trailQuadList) {
                        float var59 = easeInOutQuad((float)(var57.getInverse() * var48));
                        if (!(var59 < TEXT_141)) {
                           int var62 = ColorHelper.lerpColor(
                              var46.count2, ColorHelper.withAlpha(-1, ColorHelper.getAlpha(var46.count2) / TEXT_142), var59
                           );
                           var62 = ColorHelper.withAlpha(var62, ColorHelper.getAlpha(var62) / TEXT_143 * var59 / TEXT_144);
                           var41 += this.renderTrail(
                              var39,
                              var5,
                              var49 + var57.lerpWidth(var2),
                              var20 + var57.lerpHeight(var2),
                              var22 + var57.lerpAlpha(var2),
                              var53,
                              var53,
                              var3.yRot(),
                              var3.xRot(),
                              var62
                           );
                           var41 += this.renderTrail(
                              var39,
                              var5,
                              var49 - var57.lerpWidth(var2),
                              var20 - var57.lerpHeight(var2),
                              var22 - var57.lerpAlpha(var2),
                              var53,
                              var53,
                              var3.yRot(),
                              var3.xRot(),
                              var62
                           );
                        }
                     }
                  }
               }

               this.renderTrail(var39, identifier3, var41);
            }
         }
      }
   }

   private int getLength() {
      return (int)((550 + this.random.nextInt(300)) * this.dlinaSleda.getValue());
   }

   private int buildRibbon(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3[][] var4, float var5, long var6, long var8, float var10) {
      byte var11 = 0;
      int var12 = var4.length;
      int var13 = var4[0].length;

      for (int var14 = 1; var14 < var12; var14++) {
         float var15 = this.getFadeAlpha(this.trailPointList.get(var14 - 1), var6, var8);
         float var16 = this.getFadeAlpha(this.trailPointList.get(var14), var6, var8);
         float var17 = 1.0F - var15;
         float var18 = 1.0F - var16;
         int var19 = getFadeColor(var15 * var10);
         int var20 = getFadeColor(var16 * var10);

         for (int var21 = 0; var21 < var13; var21++) {
            int var22 = (var21 + 1) % var13;
            Vec3 var23 = var4[var14 - 1][var21].subtract(var3);
            Vec3 var24 = var4[var14 - 1][var22].subtract(var3);
            Vec3 var25 = var4[var14][var21].subtract(var3);
            Vec3 var26 = var4[var14][var22].subtract(var3);
            addColoredVertex(var1, var2, var23, var17, var5, var19);
            addColoredVertex(var1, var2, var24, var17, var5, var19);
            addColoredVertex(var1, var2, var26, var18, var5, var20);
            addColoredVertex(var1, var2, var23, var17, var5, var19);
            addColoredVertex(var1, var2, var26, var18, var5, var20);
            addColoredVertex(var1, var2, var25, var18, var5, var20);
            var11 += 6;
         }
      }

      return var11;
   }

   private boolean shouldRenderTrail(Player var1) {
      boolean var2 = var1 == mc.player;
      if (var2) {
         return !this.sebe.getValue() ? false : this.pervomLitse.getValue() || !mc.options.getCameraType().isFirstPerson();
      }

      double var3 = mc.player.distanceTo(var1);
      if (var3 > this.maksimalnayaDistance.getValue().floatValue()) {
         return false;
      }

      boolean var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name());
      return var5 ? this.druzya.getValue() : this.players.getValue();
   }

   private float getQualityScale() {
      return switch (this.kachestvoOtrisovki.getModuleOption().getText()) {
         case PROIZVODITELNOST2 -> TEXT_85;
         case MAKSIMALNOE_KACHESTVO2 -> TEXT_86;
         default -> 1.0F;
      };
   }

   private float smoothstep(float var1, float var2, float var3) {
      float var4 = Mth.clamp((var3 - var1) / (var2 - var1), 0.0F, 1.0F);
      return var4 * var4 * (TEXT_191 - 2.0F * var4);
   }

   private void loadTextures() {
      if (!this.enabled3) {
         this.enabled3 = true;
         this.trailTextureList2.clear();
         this.trailTextureListList.clear();

         for (int var1 = 1; var1 <= 21; var1++) {
            this.trailTextureList2.add(this.loadTexture(Identifier.fromNamespaceAndPath(DIMASIK, var1 + "")));
         }

         for (int var5 = 0; var5 < counts.length; var5++) {
            ArrayList var2 = new ArrayList();
            int var3 = counts[var5];

            for (int var4 = 1; var4 <= var3; var4++) {
               var2.add(this.loadTexture(Identifier.fromNamespaceAndPath(DIMASIK2, "" + (var5 + 1) + var4)));
            }

            this.trailTextureListList.add(var2);
         }
      }
   }

   private void resizeTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(TRAILS_GLOW_MASK, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }

   private float getQuality() {
      float var1 = TEXT_89;

      return switch (this.kachestvoOtrisovki.getModuleOption().getText()) {
         case PROIZVODITELNOST4 -> var1 * 2.0F;
         case MAKSIMALNOE_KACHESTVO4 -> var1 * TEXT_90;
         default -> var1;
      };
   }

   public Trails() {
      super(TRAILS, SHLEYF_RYVKA, Category.RENDER);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(DIMA),
         new ModuleOption(RYVOK),
         new ModuleOption(ENERGY),
         new ModuleOption(GHOSTS)
      );
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_40, TEXT_41, TEXT_42).setValue4(TEXT_43).visibleWhen(() -> this.mode.matchesOption(DIMA6));
      this.plotnost = new SliderSetting(PLOTNOST, TEXT_44, TEXT_45, TEXT_46).setValue4(TEXT_47).visibleWhen(() -> this.mode.matchesOption(DIMA5));
      this.masshtab = new SliderSetting(MASSHTAB, 1.0F, TEXT_48, TEXT_49).setValue4(TEXT_50).visibleWhen(() -> this.mode.matchesOption(DIMA4));
      this.colorTemy = new CheckboxSetting(COLOR_TEMY, true).visibleWhen(() -> this.mode.matchesOption(DIMA3));
      this.color = new ColorSetting(COLOR, false, TEXT_51).visibleWhen(() -> this.mode.matchesOption(DIMA2) && !this.colorTemy.getValue());
      this.sebe = new CheckboxSetting(SEBE, true).visibleWhen(() -> this.mode.matchesOption(RYVOK16));
      this.pervomLitse = new CheckboxSetting(PERVOM_LITSE, true).visibleWhen(() -> this.mode.matchesOption(RYVOK15) && this.sebe.getValue());
      this.players = new CheckboxSetting(PLAYERS, false).visibleWhen(() -> this.mode.matchesOption(RYVOK14));
      this.druzya = new CheckboxSetting(DRUZYA, true).visibleWhen(() -> this.mode.matchesOption(RYVOK13));
      this.modeTsveta = new MultiChoiceSetting(
            MODE_TSVETA,
            0,
            new ModuleOption(SLUCHAYNAYA_PALITRA),
            new ModuleOption(SVOY),
            new ModuleOption(KLIENT),
            new ModuleOption(RADUGA)
         )
         .visibleWhen(() -> this.mode.matchesOption(RYVOK12));
      this.vybrannyyColor = new ColorSetting(VYBRANNYY_COLOR, false, ColorHelper.packArgb(170, 40, 255, TEXT_52))
         .visibleWhen(() -> this.mode.matchesOption(RYVOK11) && this.modeTsveta.matchesOption(SVOY3));
      this.maksimalnayaDistance = new SliderSetting(MAKSIMALNAYA_DISTANCE, TEXT_53, TEXT_54, TEXT_55)
         .setValue4(1.0F)
         .visibleWhen(() -> this.mode.matchesOption(RYVOK10) && (this.players.getValue() || this.druzya.getValue()));
      this.smoothingDvizheniya = new CheckboxSetting(SMOOTHING_DVIZHENIYA, false).visibleWhen(() -> this.mode.matchesOption(RYVOK9));
      this.segmenty = new CheckboxSetting(SEGMENTY, false).visibleWhen(() -> this.mode.matchesOption(RYVOK8));
      this.tochki = new CheckboxSetting(TOCHKI, true).visibleWhen(() -> this.mode.matchesOption(RYVOK7));
      this.osveschenie = new CheckboxSetting(OSVESCHENIE, true).visibleWhen(() -> this.mode.matchesOption(RYVOK6));
      this.dlinaSleda = new SliderSetting(DLINA_SLEDA, TEXT_56, TEXT_57, TEXT_58).setValue4(TEXT_59).visibleWhen(() -> this.mode.matchesOption(RYVOK5));
      this.kachestvoOtrisovki = new MultiChoiceSetting(
            KACHESTVO_OTRISOVKI, 1, new ModuleOption(PROIZVODITELNOST), new ModuleOption(KACHESTVO), new ModuleOption(MAKSIMALNOE_KACHESTVO)
         )
         .visibleWhen(() -> this.mode.matchesOption(RYVOK4));
      this.dlina = new SliderSetting(DLINA, TEXT_60, TEXT_61, 2.0F).setValue4(TEXT_62).visibleWhen(() -> this.mode.matchesOption(ENERGY8));
      this.width = new SliderSetting(WIDTH, TEXT_63, TEXT_64, TEXT_65).setValue4(TEXT_66).visibleWhen(() -> this.mode.matchesOption(ENERGY7));
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> this.mode.matchesOption(ENERGY6));
      this.color1 = new ColorSetting(COLOR_1, false, TEXT_67).visibleWhen(() -> this.mode.matchesOption(ENERGY5) && !this.autoColorUnder.getValue());
      this.color2 = new ColorSetting(COLOR_2, false, TEXT_68).visibleWhen(() -> this.mode.matchesOption(ENERGY4) && !this.autoColorUnder.getValue());
      this.color3 = new ColorSetting(COLOR_3, false, TEXT_69).visibleWhen(() -> this.mode.matchesOption(ENERGY3) && !this.autoColorUnder.getValue());
      this.dlinaShleyfa = new SliderSetting(DLINA_SHLEYFA, TEXT_70, TEXT_71, TEXT_72).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(GHOSTS6));
      this.sizeChastits = new SliderSetting(SIZE_CHASTITS, TEXT_73, TEXT_74, TEXT_75).setValue4(TEXT_76).visibleWhen(() -> this.mode.matchesOption(GHOSTS5));
      this.speedPrizrakov = new SliderSetting(SPEED_PRIZRAKOV, TEXT_77, 1.0F, TEXT_78).setValue4(TEXT_79).visibleWhen(() -> this.mode.matchesOption(GHOSTS4));
      this.trailBuffer = new TrailBuffer();
      this.pipeline = GlowPipelineFactory.createGlowPipeline(DIMASIK_TRAILS_GHOSTS, CompareOp.ALWAYS_PASS);
      this.trailStripList = new ArrayList<>();
      this.playerTrailList = new ArrayList<>();
      this.map = new HashMap<>();
      this.trailTextureList2 = new ArrayList<>();
      this.trailTextureListList = new ArrayList<>();
      this.trailPointList = new ArrayList<>();
      this.random = new Random(TEXT_80);
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_DIMA_TRAILS)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_TRAILS_RIBBON)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TRAILS_RIBBON))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TRAILS_RIBBON2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAILSSTYLE, UniformType.UNIFORM_BUFFER)
         .build2();
      this.eventListener = this::onPlayerTick;
      this.eventListener2 = this::onRender;
      this.addSettings(
         this.mode,
         this.timeHealth,
         this.plotnost,
         this.masshtab,
         this.colorTemy,
         this.color,
         this.sebe,
         this.pervomLitse,
         this.players,
         this.druzya,
         this.modeTsveta,
         this.vybrannyyColor,
         this.maksimalnayaDistance,
         this.smoothingDvizheniya,
         this.segmenty,
         this.tochki,
         this.osveschenie,
         this.dlinaSleda,
         this.kachestvoOtrisovki,
         this.dlina,
         this.width,
         this.autoColorUnder,
         this.color1,
         this.color2,
         this.color3,
         this.dlinaShleyfa,
         this.sizeChastits,
         this.speedPrizrakov
      );
   }

   private int drawTrail(BufferBuilder var1, Matrix4f var2, Vec3 var3, long var4, long var6) {
      int var8 = this.trailPointList.size();
      if (var8 < 2) {
         return 0;
      }

      Vec3[] var9 = new Vec3[var8];

      for (int var10 = 0; var10 < var8; var10++) {
         var9[var10] = this.getSmoothPoint(var10).add(0.0, TEXT_152, 0.0);
      }

      Vec3[] var52 = new Vec3[var8 - 1];
      Vec3 var11 = null;

      for (int var12 = 0; var12 < var52.length; var12++) {
         Vec3 var13 = var9[var12 + 1].subtract(var9[var12]);
         if (var13.lengthSqr() < amount19) {
            var52[var12] = var11 == null ? new Vec3(1.0, 0.0, 0.0) : var11;
         } else {
            Vec3 var14 = this.computePerpendicular(var13.normalize());
            if (var11 != null && var14.dot(var11) < 0.0) {
               var14 = var14.reverse();
            }

            var52[var12] = var14;
            var11 = var14;
         }
      }

      Vec3[] var53 = this.smoothPoints(var52);
      int var54 = 0;
      byte var55 = 4;
      byte var15 = 7;
      float var16 = (float)(var4 % TEXT_153) * TEXT_154;
      float var17 = TEXT_155;
      float var18 = TEXT_156;
      float var19 = TEXT_157;
      float var20 = TEXT_158;
      float var21 = TEXT_159;
      float var22 = TEXT_160;
      float var23 = TEXT_161 + var21 * TEXT_162;
      float var24 = TEXT_163 + this.width.getValue() * TEXT_164;

      for (int var25 = 0; var25 < var55; var25++) {
         Vec3[] var26 = new Vec3[var8];

         for (int var27 = 0; var27 < var8; var27++) {
            float var28 = 1.0F - this.getFadeAlpha(this.trailPointList.get(var27), var4, var6);
            Vec3 var29 = this.getTangent(var9, var27);
            Vec3 var30 = var53[var27].normalize();
            Vec3 var31 = var30.cross(var29);
            if (var31.lengthSqr() < amount20) {
               var31 = new Vec3(0.0, 1.0, 0.0);
            }

            var31 = var31.normalize();
            float var32 = var25;
            float var33 = var28 * 2.0F / var22;
            float var34 = var32 * TEXT_165 * var20;
            float var35 = (2.0F + var32 * TEXT_166) * var19;
            float var36 = TEXT_167 + var32 * TEXT_168;
            float var37 = var16 * var17;
            float var38 = var33 * var35 + var37 * var36 + var34;
            float var39 = var33 * var35 * TEXT_169 - var37 * var36 * TEXT_170 + var34 * TEXT_171;
            float var40 = (float)Math.pow(Math.max(1.0F - this.smoothstep(TEXT_172, TEXT_173, var33), 0.0F), TEXT_174);
            float var41 = (TEXT_175 + TEXT_176 * var23) * var40 * var18;
            float var42 = Mth.sin(var38) * TEXT_177 + Mth.sin(var39) * TEXT_178;
            float var43 = this.width.getValue() * 2.0F * var22;
            float var44 = var25 * value8 / var55;
            float var45 = var16 * TEXT_179 + var33 * value9 * TEXT_180 + var44;
            float var46 = var16 * TEXT_181 - var33 * value10 * TEXT_182 + var44 * 2.0F;
            float var47 = this.width.getValue() * TEXT_183 * var40;
            float var48 = Mth.sin(var46) * this.width.getValue() * TEXT_184 * var40;
            float var49 = Mth.sin(var45) * var47 + var48 + var42 * var41 * var43 * TEXT_185;
            float var50 = Mth.cos(var45) * var47 * TEXT_186 + Mth.cos(var46) * this.width.getValue() * TEXT_187 * var40;
            Vec3 var51 = var30.scale(var49).add(var31.scale(var50));
            var26[var27] = var9[var27].add(var51);
         }

         Vec3[] var56 = this.normalizeVectors(var26);
         Vec3[][] var57 = new Vec3[var8][var15];

         for (int var58 = 0; var58 < var8; var58++) {
            Vec3 var60 = this.getTangent(var26, var58);
            Vec3 var62 = var56[var58];
            Vec3 var63 = var62.cross(var60);
            if (var63.lengthSqr() < amount21) {
               var63 = new Vec3(0.0, 1.0, 0.0);
            }

            var63 = var63.normalize();
            float var65 = this.getFadeAlpha(this.trailPointList.get(var58), var4, var6);
            float var66 = var24 * (TEXT_188 + var65 * TEXT_189);

            for (int var67 = 0; var67 < var15; var67++) {
               float var68 = value11 * var67 / var15;
               Vec3 var69 = var62.scale(Mth.cos(var68)).add(var63.scale(Mth.sin(var68)));
               var57[var58][var67] = var26[var58].add(var69.scale(var66));
            }
         }

         float var59 = (float)var25 / var55;
         var54 += this.buildRibbon(var1, var2, var3, var57, var59, var4, var6, TEXT_190);
      }

      return var54;
   }

   private void drawMesh(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var3 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> TRAILSVERTICES, 32, var5.vertexBuffer());
               RenderTarget var12 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var14 = mc.getTextureManager().getTexture(var2);
               RenderPass var15 = var13.createRenderPass(
                  () -> TRAILS2, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var15);
                  var15.setPipeline(var4);
                  var15.bindTexture(SAMPLER02, var14.getTextureView(), var14.getSampler());
                  var15.setVertexBuffer(0, var6.slice());
                  var15.setIndexBuffer(var10, var11);
                  var15.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var23) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var22) {
                        var23.addSuppressed(var22);
                     }
                  }

                  throw var23;
               }

               if (var15 != null) {
                  var15.close();
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         }
      }
   }

   private void drawMesh(BufferBuilder var1, int var2, long var3) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;
            GpuBuffer var7 = null;

            try {
               DrawState var8 = var5.drawState();
               int var9 = var8.indexCount();
               AutoStorageIndexBuffer var10 = RenderSystem.getSequentialBuffer(var8.primitiveTopology());
               GpuBuffer var11 = var10.getBuffer(var9);
               IndexType var12 = var10.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> TRAILSRIBBONVERTICES, 32, var5.vertexBuffer());
               RenderTarget var13 = mc.gameRenderer.mainRenderTarget();
               this.resizeTarget(var13.width, var13.height);
               CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();
               int var15 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color1.getValue();
               int var16 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.color2.getValue();
               int var17 = this.autoColorUnder.getValue() ? ColorHelper.getRainbowColor(0) : this.color3.getValue();
               MemoryStack var18 = MemoryStack.stackPush();

               try {
                  ByteBuffer var19 = Std140Builder.onStack(var18, 112)
                     .putVec4(ColorHelper.toVector4f(var15))
                     .putVec4(ColorHelper.toVector4f(var16))
                     .putVec4(ColorHelper.toVector4f(var17))
                     .putVec4((float)(var3 % TEXT_199) / TEXT_200, TEXT_201, TEXT_202, TEXT_203)
                     .putVec4(TEXT_204, TEXT_205, TEXT_206, TEXT_207)
                     .putVec4(0.0F, TEXT_208, 1.0F, TEXT_209)
                     .putVec4(2.0F, TEXT_210, 0.0F, 0.0F)
                     .get();
                  var7 = RenderSystem.getDevice().createBuffer(() -> TRAILSSTYLEUNIFORMS, 128, var19);
               } catch (Throwable var34) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var31) {
                        var34.addSuppressed(var31);
                     }
                  }

                  throw var34;
               }

               if (var18 != null) {
                  var18.close();
               }

               RenderPass var36 = var14.createRenderPass(
                  () -> TRAILSGLOWMASK, this.textureTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var36);
                  var36.setUniform(TRAILSSTYLE2, var7);
                  var36.setPipeline(this.pipeline3);
                  var36.setVertexBuffer(0, var6.slice());
                  var36.setIndexBuffer(var11, var12);
                  var36.drawIndexed(var9, 1, 0, 0, 0);
               } catch (Throwable var33) {
                  if (var36 != null) {
                     try {
                        var36.close();
                     } catch (Throwable var30) {
                        var33.addSuppressed(var30);
                     }
                  }

                  throw var33;
               }

               if (var36 != null) {
                  var36.close();
               }

               EspGlowBlurPipeline.blur(this.textureTarget, var13, var15, TEXT_211, 2.0F, TEXT_212);
               RenderPass var37 = var14.createRenderPass(
                  () -> TRAILSCORE, var13.getColorTextureView(), Optional.empty(), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var37);
                  var37.setUniform(TRAILSSTYLE3, var7);
                  var37.setPipeline(this.pipeline3);
                  var37.setVertexBuffer(0, var6.slice());
                  var37.setIndexBuffer(var11, var12);
                  var37.drawIndexed(var9, 1, 0, 0, 0);
               } catch (Throwable var32) {
                  if (var37 != null) {
                     try {
                        var37.close();
                     } catch (Throwable var29) {
                        var32.addSuppressed(var29);
                     }
                  }

                  throw var32;
               }

               if (var37 != null) {
                  var37.close();
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               if (var7 != null) {
                  var7.close();
               }

               var5.close();
            }
         }
      }
   }

   private void render(Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, long var6, int var8, int var9, int var10, boolean var11) {
      BufferBuilder var12 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var13 = 0;

      for (Trails.TrailStrip var15 : this.trailStripList) {
         float var16 = var15.getProgress(var6);
         float var17 = var15.getAlpha(var6);
         if (!(var17 <= TEXT_214)) {
            int var18 = Mth.clamp((int)(TEXT_215 * var17), 0, 255);
            if (var18 > 4) {
               Vec3 var19 = var15.position.subtract(var2);
               float var20 = (float)var15.position2.dot(var3);
               float var21 = (float)var15.position2.dot(var4);
               float var22 = (float)Math.toDegrees(Math.atan2(var21, var20)) + var15.value5;
               double var23 = Math.toRadians(var22);
               double var25 = Math.cos(var23);
               double var27 = Math.sin(var23);
               Vec3 var29 = var3.scale(var25).add(var4.scale(-var27));
               Vec3 var30 = var3.scale(var27).add(var4.scale(var25));
               float var31 = 1.0F - var16 * TEXT_216;
               double var32 = var15.value3 * var31;
               double var34 = var15.value4 * (TEXT_217 - var16 * TEXT_218);
               if (var11) {
                  int var36 = ColorHelper.packArgb(var8, var9, var10, Mth.clamp((int)(var18 * TEXT_219), 0, 255));
                  double var37 = var32 * (TEXT_220 - var16 * TEXT_221);
                  var13 += this.addRibbonQuad(var12, var1, var19, var29, var30, var5, 0.0, var37, var37, var36, var36, var36, var36);
               } else {
                  double var41 = Math.max(var32, var34) * TEXT_222;
                  int var38 = ColorHelper.packArgb(var8, var9, var10, Mth.clamp((int)(var18 * TEXT_223), 0, 255));
                  int var39 = ColorHelper.packArgb(255, 255, 255, Mth.clamp((int)(var18 * TEXT_224), 0, 255));
                  var13 += this.addRibbonQuad(var12, var1, var19, var29, var30, var5, TEXT_225, var41, var41, var38, var38, var38, var38);
                  var13 += this.addRibbonQuad(var12, var1, var19, var29, var30, var5, TEXT_226, var41 * TEXT_227, var41 * TEXT_228, var39, var39, var39, var39);
               }
            }
         }
      }

      this.renderTrail(var12, var11 ? identifier : identifier2, var13);
   }

   private int getWaveColor(int var1, int var2, double var3) {
      double var5 = (var3 * TEXT_121 + var1) % TEXT_122;
      float var7 = (float)((var5 >= TEXT_123 ? TEXT_124 - var5 : var5) / TEXT_125);
      int var8 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var9 = ColorHelper.lerpColor(var8, this.scaleColor(var8, TEXT_126), var7);
      return ColorHelper.packArgb(ColorHelper.getRed(var9), ColorHelper.getGreen(var9), ColorHelper.getBlue(var9), var2);
   }

   private Trails.TrailTexture loadTexture(Identifier var1) {
      int var2 = 48;
      int var3 = 48;

      try {
         Optional var4 = mc.getResourceManager().getResource(var1);
         if (var4.isPresent()) {
            try (InputStream var5 = ((Resource)var4.get()).open()) {
               NativeImage var6 = NativeImage.read(var5);

               try {
                  var2 = var6.getWidth();
                  var3 = var6.getHeight();
               } catch (Throwable var11) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                     }
                  }

                  throw var11;
               }

               if (var6 != null) {
                  var6.close();
               }
            }
         }
      } catch (Exception var13) {
      }

      return new Trails.TrailTexture(var1, var2, var3);
   }

   private void addPoint(Vec3 var1) {
      if (mc.player.isHandsBusy()) {
         this.position3 = var1;
      } else if (this.position3 == null) {
         this.position3 = var1;
      } else if (this.position3.distanceToSqr(var1) > TEXT_229) {
         this.position3 = var1;
      } else {
         Vec3 var2 = var1.subtract(this.position3);
         double var3 = var2.length();
         if (!(var3 < TEXT_230)) {
            Vec3 var5 = var2.scale(1.0 / var3);
            Vec3 var6 = var5.scale(TEXT_231);
            Vec3 var7 = new Vec3(-var5.z, 0.0, var5.x);
            var7 = var7.lengthSqr() < amount26 ? new Vec3(1.0, 0.0, 0.0) : var7.normalize();
            float var8 = mc.player.getBbHeight() - (mc.player.isShiftKeyDown() ? TEXT_232 : 0.0F);
            double var9 = Math.max(TEXT_233, TEXT_234 * (TEXT_235 / Math.max(TEXT_236, this.plotnost.getValue().floatValue())));
            int var11 = Mth.clamp((int)Math.floor(var3 / var9), 1, 12);

            for (int var12 = 1; var12 <= var11; var12++) {
               double var13 = (double)var12 / var11;
               Vec3 var15 = this.position3.add(var2.scale(var13)).add(0.0, var8 * TEXT_237, 0.0);
               this.addTrail(var15, var6, var7, var8, var9);
            }

            this.position3 = var1;
         }
      }
   }

   private void onRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.level2 != null && this.level2 != mc.level) {
            this.trailStripList.clear();
            this.playerTrailList.clear();
            this.position3 = null;
            this.map.clear();
            this.clearTrail2();
         }

         this.level2 = mc.level;
         if (this.mode.matchesOption(GHOSTS3)) {
            this.clearTrail2();
            this.trailStripList.clear();
            this.playerTrailList.clear();
            this.position3 = null;
            this.render10(var1);
         } else if (this.mode.matchesOption(RYVOK3)) {
            this.clearTrail2();
            this.render19(var1);
         } else if (this.mode.matchesOption(ENERGY2)) {
            this.trailStripList.clear();
            this.position3 = null;
            this.render(var1);
         } else {
            this.clearTrail2();
            this.renderPlayerTrail(var1);
         }
      } else {
         this.clear();
      }
   }

   private Vec3 computePerpendicular(Vec3 var1) {
      Vec3 var2 = Math.abs(var1.y) < TEXT_194 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var3 = var1.cross(var2);
      return var3.lengthSqr() < amount25 ? new Vec3(1.0, 0.0, 0.0) : var3.normalize();
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   private Vec3 getSmoothPoint(int var1) {
      Vec3 var2 = this.trailPointList.get(var1).position;
      Vec3 var3 = this.trailPointList.get(Math.max(0, var1 - 1)).position;
      Vec3 var4 = this.trailPointList.get(Math.min(this.trailPointList.size() - 1, var1 + 1)).position;
      return var3.scale(TEXT_195).add(var2.scale(TEXT_196)).add(var4.scale(TEXT_197));
   }

   private final class PlayerTrail {
      public final Player player;
      public final int count;
      public final int count2;
      public final Trails.TrailSegment trailSegment;
      public final long time2 = System.currentTimeMillis();
      public final int count3;
      public final boolean enabled;
      public final float[] values = new float[2];
      public final List<Trails.TrailQuad> trailQuadList = new ArrayList<>();
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public double amount8;
      public double amount9;
      public float value = 0.0F;
      public float value2 = 1.0F;
      public static final double TEXT_1 = -0.0875;
      public static final double TEXT_2 = 0.175;
      public static final double TEXT_3 = 3.0;
      public static final double TEXT_4 = 4.0;
      public static final double TEXT_5 = 0.7;
      public static final double TEXT_6 = -0.0875;
      public static final double TEXT_7 = 0.175;
      public static final double TEXT_8 = 0.04;
      public static final double TEXT_9 = 0.04;
      public static final double TEXT_10 = 0.04;
      public static final float TEXT_11 = 0.035F;
      public static final double TEXT_12 = 90.0;
      public static final double amount10 = 5.0E-4;
      public static final double TEXT_13 = 360.0;
      public static final float TEXT_14 = 3.0F;
      public static final float TEXT_15 = 45.0F;
      public static final float TEXT_16 = 15.0F;
      public static final float TEXT_17 = 26.3F;
      public static final float TEXT_18 = 10.0F;
      public static final float TEXT_19 = 160.0F;
      public static final float TEXT_20 = -90.0F;
      public static final double TEXT_21 = 1.05;
      public static final double TEXT_22 = 1.05;
      public static final double TEXT_23 = 1.05;
      public static final double TEXT_24 = 5.0;
      public static final double TEXT_25 = 5.0;
      public static final double TEXT_26 = 3.5;
      public static final double TEXT_27 = 5.0;
      public static final float TEXT_28 = 0.3F;

      public double lerpAmount(float var1) {
         return this.amount9 + (this.amount6 - this.amount9) * var1;
      }

      public void updateTrail(Trails.PlayerTrail var1) {
         if (var1 != null && var1.count != this.count) {
            var1 = null;
         }

         this.amount7 = this.amount4;
         this.amount8 = this.amount5;
         this.amount9 = this.amount6;
         this.amount = (var1 != null ? var1.amount : this.amount) / TEXT_21;
         this.amount2 = (var1 != null ? var1.amount2 : this.amount2) / TEXT_22;
         this.amount3 = (var1 != null ? var1.amount3 : this.amount3) / TEXT_23;
         this.amount4 = this.amount4 + TEXT_24 * this.amount;
         this.amount5 = this.amount5 + TEXT_25 * this.amount2 / (this.amount2 < 0.0 ? 1.0 : TEXT_26);
         this.amount6 = this.amount6 + TEXT_27 * this.amount3;
         this.updateCamera();
         if (this.enabled) {
            if (this.getProgress() < TEXT_28 && Trails.this.random.nextInt(12) > 5) {
               int var2 = Trails.this.segmenty.getValue() ? 1 : 2;

               for (int var3 = 0; var3 < var2; var3++) {
                  this.trailQuadList.add(new Trails.TrailQuad(Trails.this.getQualityFactor()));
               }
            }

            this.trailQuadList.forEach(Trails.TrailQuad::updateTrail);
            this.trailQuadList.removeIf(Trails.TrailQuad::hasEnoughPoints);
         } else {
            this.trailQuadList.clear();
         }
      }

      public void updateCamera() {
         Camera var1 = MinecraftAccess.mc.gameRenderer.mainCamera();
         if (Math.sqrt(this.amount * this.amount + this.amount3 * this.amount3) < amount10) {
            this.values[0] = (float)(TEXT_13 * Math.random());
            this.values[1] = var1.xRot();
         } else {
            float var2 = this.getYaw();
            float var3 = this.player == null ? 0.0F : (this.player.yRotO - this.player.getYRot()) * TEXT_14;
            this.values[0] = var2 - TEXT_15 - TEXT_16 - var3;
            float var4 = Trails.angleDifference(var2 + TEXT_17, this.player != null ? this.player.getYRot() : var2);
            this.values[1] = !(var4 < TEXT_18) && !(var4 > TEXT_19) ? var1.xRot() : TEXT_20;
         }
      }

      public double lerpWidth2(float var1) {
         return this.amount8 + (this.amount5 - this.amount8) * var1;
      }

      public int getYaw() {
         int var1 = (int)Math.toDegrees(Math.atan2(this.amount3, this.amount) - TEXT_12);
         return var1 < 0 ? var1 + 360 : var1;
      }

      public float getProgress() {
         return Math.min((float)(System.currentTimeMillis() - this.time2) / this.count3, 1.0F);
      }

      public PlayerTrail(Player var2, Vec3 var3, Vec3 var4, float var5, int var6, boolean var7) {
         this.player = var2;
         this.count = var2.getId();
         this.count2 = Trails.this.getTrailColor();
         this.trailSegment = Trails.this.new TrailSegment();
         this.count3 = Math.max(200, var6);
         this.enabled = var7;
         this.amount = var4.x - var3.x;
         this.amount2 = var4.y - var3.y;
         this.amount3 = var4.z - var3.z;
         double var8 = var2.getBbHeight();
         this.amount4 = var3.x - this.amount * var5 + (TEXT_1 + TEXT_2 * Math.random());
         this.amount5 = var3.y - this.amount2 * var5 + (var8 / TEXT_3 + var8 / TEXT_4 * Math.random() * TEXT_5);
         this.amount6 = var3.z - this.amount3 * var5 + (TEXT_6 + TEXT_7 * Math.random());
         this.amount7 = this.amount4;
         this.amount8 = this.amount5;
         this.amount9 = this.amount6;
         this.amount = this.amount * TEXT_8;
         this.amount2 = this.amount2 * TEXT_9;
         this.amount3 = this.amount3 * TEXT_10;
         this.updateCamera();
      }

      public void animateWidth() {
         float var1 = TEXT_11;
         if (this.value < this.value2) {
            this.value = Math.min(this.value2, this.value + var1);
         } else if (this.value > this.value2) {
            this.value = Math.max(this.value2, this.value - var1);
         }
      }

      public double lerpAmount2(float var1) {
         return this.amount7 + (this.amount4 - this.amount7) * var1;
      }
   }

   private record TrailPoint(Vec3 position, long time) {
   }

   private static final class TrailStrip {
      public final Vec3 position;
      public final Vec3 position2;
      public final float value3;
      public final float value4;
      public final float value5;
      public final long time3;
      public final long time4;
      public static final double amount11 = Math.PI;
      public static final double TEXT_29 = 0.5;
      public static final double TEXT_30 = 0.85;

      public boolean canSpawnPoint(long var1) {
         return var1 - this.time3 >= this.time4;
      }

      public float getAlpha(long var1) {
         float var3 = this.getProgress(var1);
         float var4 = 1.0F - var3;
         return Mth.clamp((float)Math.pow(Math.sin(var4 * amount11 * TEXT_29), TEXT_30), 0.0F, 1.0F);
      }

      public TrailStrip(Vec3 var1, Vec3 var2, float var3, float var4, float var5, long var6) {
         this.position = var1;
         this.position2 = var2;
         this.value3 = var3;
         this.value4 = var4;
         this.value5 = var5;
         this.time3 = System.currentTimeMillis();
         this.time4 = var6;
      }

      public float getProgress(long var1) {
         return Mth.clamp((float)(var1 - this.time3) / (float)this.time4, 0.0F, 1.0F);
      }
   }

   private record TrailTexture(Identifier id, int w, int h) {
      public int getH() {
         return this.h;
      }

      public int getW() {
         return this.w;
      }

      public Identifier getId() {
         return this.id;
      }
   }

   private final class TrailSegment {
      public final List<Trails.TrailTexture> trailTextureList;
      public final boolean enabled2 = !Trails.this.trailTextureList2.isEmpty() && Trails.this.random.nextInt(100) > 40 && !Trails.this.trailTextureListList.isEmpty();
      public final long time5 = System.currentTimeMillis();
      public final long time6;

      public Trails.TrailTexture getCurrentTexture() {
         if (this.enabled2 && !this.trailTextureList.isEmpty()) {
            float var1 = this.trailTextureList.size();
            int var2 = (int)(System.currentTimeMillis() - this.time5);
            float var3 = var2 % (int)Math.max(this.time6, 1L) / (float)Math.max(this.time6, 1L);
            int var4 = Mth.clamp((int)(var3 * var1), 0, this.trailTextureList.size() - 1);
            return this.trailTextureList.get(var4);
         } else {
            return this.trailTextureList.isEmpty() ? null : this.trailTextureList.getFirst();
         }
      }

      public TrailSegment() {
         if (this.enabled2) {
            this.trailTextureList = Trails.this.trailTextureListList.get(Trails.this.random.nextInt(Trails.this.trailTextureListList.size()));
            this.time6 = Trails.this.getLength();
         } else {
            this.trailTextureList = List.of(Trails.this.trailTextureList2.get(Trails.this.random.nextInt(Trails.this.trailTextureList2.size())));
            this.time6 = 1L;
         }
      }
   }

   private static final class TrailQuad {
      public double amount12;
      public double amount13;
      public double amount14;
      public double amount15;
      public double amount16;
      public double amount17;
      public double amount18;
      public final float value6;
      public final float value7;
      public final long time7;
      public static final float TEXT_31 = 360.0F;
      public static final float TEXT_32 = -90.0F;
      public static final float TEXT_33 = 180.0F;
      public static final double TEXT_34 = 50.0;
      public static final double TEXT_35 = 1000.0;
      public static final float TEXT_36 = 90.0F;

      public double lerpWidth(float var1) {
         return this.amount15 + (this.amount12 - this.amount15) * var1;
      }

      public double getSpawnProgress() {
         return Mth.clamp((System.currentTimeMillis() - this.time7) / TEXT_35, 0.0, 1.0);
      }

      public boolean hasEnoughPoints() {
         return this.getSpawnProgress() >= 1.0;
      }

      public double lerpAlpha(float var1) {
         return this.amount17 + (this.amount14 - this.amount17) * var1;
      }

      public double lerpHeight(float var1) {
         return this.amount16 + (this.amount13 - this.amount16) * var1;
      }

      public TrailQuad(float var1) {
         this.value6 = (float)Math.random() * TEXT_31;
         this.value7 = TEXT_32 + (float)Math.random() * TEXT_33;
         this.time7 = System.currentTimeMillis();
         this.amount18 = Math.random() / TEXT_34 * var1;
      }

      public void updateTrail() {
         float var1 = (float)Math.toRadians(this.value6);
         this.amount15 = this.amount12;
         this.amount16 = this.amount13;
         this.amount17 = this.amount14;
         this.amount12 = this.amount12 + Mth.sin(var1) * this.amount18;
         this.amount13 = this.amount13 + Mth.cos((float)Math.toRadians(this.value7 - TEXT_36)) * this.amount18;
         this.amount14 = this.amount14 + Mth.cos(var1) * this.amount18;
      }

      public double getInverse() {
         return 1.0 - this.getSpawnProgress();
      }
   }
}
