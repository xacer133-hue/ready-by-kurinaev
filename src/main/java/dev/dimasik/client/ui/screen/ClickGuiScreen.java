package dev.dimasik.client.ui.screen;

import com.mojang.blaze3d.platform.Window;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.module.render.ClickGui;
import dev.dimasik.client.module.render.EntityEspModule;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.Animation;
import dev.dimasik.client.system.ModifierKeys;
import dev.dimasik.client.system.EasingFunctions;
import dev.dimasik.client.system.EntityEspPreviewPanel;
import dev.dimasik.client.system.CosmeticsPicker;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.StringCaseUtil;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.HudEditor;
import dev.dimasik.client.system.ClickGuiConfig;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.BindButton;
import dev.dimasik.client.system.ThemeWaveRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.SubscriptionPanel;
import dev.dimasik.client.system.CameraAnimator;
import dev.dimasik.client.system.AutoBuyPanel;
import dev.dimasik.client.system.ClickGuiBackground;
import dev.dimasik.client.system.ModuleComponent;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class ClickGuiScreen extends Screen implements MinecraftAccess {
   public static final float TEXT_1 = 800.0F;
   public static final float TEXT_2 = 504.0F;
   private static final float TEXT_3 = 74.0F;
   private static final float TEXT_4 = 18.0F;
   private static final float TEXT_5 = 30.0F;
   private static final float TEXT_6 = 12.0F;
   private static final float TEXT_7 = 380.0F;
   private static final float TEXT_8 = 32.0F;
   private static final float TEXT_9 = 38.0F;
   private static final int TEXT_10 = 7;
   private static final float TEXT_11 = 20.0F;
   private static final float TEXT_12 = 14.0F;
   private static Category category = Category.COMBAT;
   private static final EnumMap<Category, Float> enumMap = new EnumMap<>(Category.class);
   private final CopyOnWriteArrayList<BindButton> bindButtonList = new CopyOnWriteArrayList<>();
   private final ArrayList<ModuleComponent> moduleComponentList = new ArrayList<>();
   private final AutoBuyPanel autoBuyPanel = new AutoBuyPanel(this);
   private final CosmeticsPicker cosmeticsPicker = new CosmeticsPicker(this);
   private final ThemeManager manager = new ThemeManager(this);
   private final SubscriptionPanel subscriptionPanel = new SubscriptionPanel(this);
   private final CameraAnimator cameraAnimator = new CameraAnimator();
   private final Matrix4f matrix = new Matrix4f();
   private float value;
   private float value2;
   private float value3;
   private final EntityEspPreviewPanel entityEspPreviewPanel = new EntityEspPreviewPanel(this);
   private final ClickGuiBackground clickGuiBackground = new ClickGuiBackground();
   private final Animation animation = new Animation();
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private final CategoryAnimation animation7;
   private final ArrayList<ClickGuiScreen.SearchResultRow> searchResultRowList;
   private final ArrayList<ClickGuiScreen.SelectionResult> selectionResultList;
   private final HashSet<ClickGuiScreen.SettingRowEntry> settingRowEntrySet;
   private final HashMap<ClickGuiScreen.SettingRowEntry, Integer> map;
   private final EnumMap<Category, Float> enumMap2;
   private boolean enabled;
   private boolean enabled2;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private float value13;
   private boolean enabled3;
   private float value14;
   private long time;
   private long time2;
   private long time3;
   private GuiGraphicsExtractor graphics;
   private String text;
   private String text2;
   private String text3;
   private long time4;
   private boolean enabled4;
   private int count;
   private boolean enabled5;
   private boolean enabled6;
   private float value15;
   private float value16;
   private float value17;
   private float value18;
   private String text4;
   private int count2;
   private float value19;
   private float value20;
   private float value21;
   private float value22;
   private boolean enabled7;
   private ModuleComponent moduleComponent;
   private ModuleComponent moduleComponent2;
   private ModuleComponent moduleComponent3;
   private Category category2;
   private boolean enabled8;
   private final CategoryAnimation animation8;
   private final EventListener<Render2DEvent.Render2DPointEvent> eventListener;
   private static final String SELFCODE = "selfcode";
   private static final float TEXT_13 = 8.0F;
   private static final float TEXT_14 = 7.5F;
   private static final float TEXT_15 = 9.0F;
   private static final float TEXT_16 = 10.0F;
   private static final float TEXT_17 = 9.0F;
   private static final float TEXT_18 = 9.0F;
   private static final float TEXT_19 = 8.0F;
   private static final float TEXT_20 = 0.001F;
   private static final float TEXT_21 = 0.22F;
   private static final float TEXT_22 = 0.16F;
   private static final float TEXT_23 = 0.9F;
   private static final float TEXT_24 = 0.1F;
   private static final float TEXT_25 = 0.18F;
   private static final float TEXT_26 = 24.0F;
   private static final float TEXT_27 = 12.0F;
   private static final float TEXT_28 = -20.0F;
   private static final float TEXT_29 = 255.0F;
   private static final float TEXT_30 = 24.0F;
   private static final float TEXT_31 = 22.0F;
   private static final float TEXT_32 = 20.0F;
   private static final double TEXT_33 = 255.0;
   private static final float TEXT_34 = 20.0F;
   private static final float TEXT_35 = 20.0F;
   private static final float TEXT_36 = 20.0F;
   private static final float TEXT_37 = 20.0F;
   private static final float TEXT_38 = 20.0F;
   private static final float TEXT_39 = 0.016666668F;
   private static final float value23 = 1.0E9F;
   private static final float TEXT_40 = 0.05F;
   private static final float TEXT_41 = 10.0F;
   private static final float TEXT_42 = 20.0F;
   private static final float TEXT_43 = 10.0F;
   private static final float TEXT_44 = 60.0F;
   private static final float TEXT_45 = 20.0F;
   private static final float TEXT_46 = 0.016666668F;
   private static final float value24 = 1.0E9F;
   private static final float TEXT_47 = 0.05F;
   private static final float TEXT_48 = 10.0F;
   private static final float TEXT_49 = 0.05F;
   private static final float TEXT_50 = 0.25F;
   private static final float TEXT_51 = 74.0F;
   private static final float TEXT_52 = 38.0F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 8.0F;
   private static final float TEXT_55 = 38.0F;
   private static final float TEXT_56 = 0.5F;
   private static final float TEXT_57 = 14.0F;
   private static final float TEXT_58 = 74.0F;
   private static final float TEXT_59 = 74.0F;
   private static final float TEXT_60 = 0.88F;
   private static final float TEXT_61 = 0.12F;
   private static final double amount = Math.PI;
   private static final float TEXT_62 = 0.025F;
   private static final float TEXT_63 = -18.0F;
   private static final float TEXT_64 = 18.0F;
   private static final float TEXT_65 = 24.0F;
   private static final float TEXT_66 = 0.001F;
   private static final float TEXT_67 = 8.0F;
   private static final float TEXT_68 = 8.0F;
   private static final String NO_IZBRANNYKH_NAZHMI = "Нет избранных. Нажми на звезду на карточке модуля.";
   private static final String NO_FAVORITES_TAP = "No favorites. Tap the star on a module card.";
   private static final float TEXT_69 = 26.0F;
   private static final float TEXT_70 = 74.0F;
   private static final float TEXT_71 = 18.0F;
   private static final float TEXT_72 = 74.0F;
   private static final float TEXT_73 = 12.0F;
   private static final float TEXT_74 = 12.0F;
   private static final float TEXT_75 = 74.0F;
   private static final float TEXT_76 = 3.0F;
   private static final float TEXT_77 = 1.5F;
   private static final float TEXT_78 = 74.0F;
   private static final float TEXT_79 = 0.001F;
   private static final float TEXT_80 = 74.0F;
   private static final float TEXT_81 = 20.0F;
   private static final float TEXT_82 = 0.28F;
   private static final double amount2 = Math.PI;
   private static final float TEXT_83 = 18.0F;
   private static final double amount3 = Math.PI;
   private static final float TEXT_84 = 250.0F;
   private static final float TEXT_85 = 26.0F;
   private static final float TEXT_86 = 12.0F;
   private static final float TEXT_87 = 0.001F;
   private static final float TEXT_88 = 0.98F;
   private static final float TEXT_89 = 74.0F;
   private static final float TEXT_90 = 42.0F;
   private static final float TEXT_91 = 14.0F;
   private static final double TEXT_92 = 30.0;
   private static final float TEXT_93 = 18.0F;
   private static final double TEXT_94 = 30.0;
   private static final float TEXT_95 = 4.0F;
   private static final float TEXT_96 = 4.0F;
   private static final float TEXT_97 = 8.0F;
   private static final float TEXT_98 = 8.0F;
   private static final float TEXT_99 = 14.0F;
   private static final double TEXT_100 = 30.0;
   private static final float TEXT_101 = 42.0F;
   private static final float TEXT_102 = 32.0F;
   private static final float TEXT_103 = 74.0F;
   private static final float TEXT_104 = 42.0F;
   private static final float TEXT_105 = 74.0F;
   private static final float TEXT_106 = 0.001F;
   private static final float TEXT_107 = 255.0F;
   private static final float TEXT_108 = 27.0F;
   private static final String P = "P";
   private static final float TEXT_109 = 22.0F;
   private static final String CLIENT = "Client";
   private static final float TEXT_110 = 41.0F;
   private static final String CLIENT2 = "Client";
   private static final float TEXT_111 = 49.0F;
   private static final String TEXT_112 = "/";
   private static final String IZBRANNOE = "Избранное";
   private static final String FAVORITES = "Favorites";
   private static final String TEXT_113 = "*";
   private static final float TEXT_114 = 17.0F;
   private static final float TEXT_115 = 37.0F;
   private static final double amount4 = Math.PI;
   private static final float TEXT_116 = 20.0F;
   private static final float TEXT_117 = 0.24F;
   private static final float TEXT_118 = 0.1F;
   private static final float TEXT_119 = 0.45F;
   private static final String P2 = "P";
   private static final float TEXT_120 = 0.5F;
   private static final String P3 = "P";
   private static final float TEXT_121 = 0.5F;
   private static final float TEXT_122 = 14.5F;
   private static final float TEXT_123 = 10.0F;
   private static final float TEXT_124 = 60.0F;
   private static final float TEXT_125 = 20.0F;
   private static final float TEXT_126 = 0.99F;
   private static final float TEXT_127 = 20.0F;
   private static final float TEXT_128 = 180.0F;
   private static final float TEXT_129 = 40.0F;
   private static final float TEXT_130 = 20.0F;
   private static final float TEXT_131 = 283.0F;
   private static final float TEXT_132 = 40.0F;
   private static final float TEXT_133 = 0.01F;
   private static final float TEXT_134 = 20.0F;
   private static final float TEXT_135 = 64.0F;
   private static final float TEXT_136 = 30.0F;
   private static final float TEXT_137 = 120.0F;
   private static final String MAIN = "ГЛАВНОЕ";
   private static final String MAIN2 = "MAIN";
   private static final float TEXT_138 = 24.0F;
   private static final float TEXT_139 = 77.0F;
   private static final String COMMON = "ОБЩЕЕ";
   private static final String COMMON2 = "COMMON";
   private static final float TEXT_140 = 24.0F;
   private static final float TEXT_141 = 180.0F;
   private static final String OTHER = "ПРОЧЕЕ";
   private static final String OTHER2 = "OTHER";
   private static final float TEXT_142 = 24.0F;
   private static final float TEXT_143 = 283.0F;
   private static final float TEXT_144 = 14.0F;
   private static final float TEXT_145 = 30.0F;
   private static final float TEXT_146 = 8.0F;
   private static final float TEXT_147 = 0.01F;
   private static final float TEXT_148 = 42.0F;
   private static final float TEXT_149 = 54.0F;
   private static final float TEXT_150 = 30.0F;
   private static final float TEXT_151 = 46.0F;
   private static final float TEXT_152 = 7.0F;
   private static final float TEXT_153 = 24.0F;
   private static final float TEXT_154 = 8.0F;
   private static final float TEXT_155 = 0.999F;
   private static final float TEXT_156 = 0.016666668F;
   private static final float value25 = 1.0E9F;
   private static final float TEXT_157 = 0.05F;
   private static final float TEXT_158 = 14.0F;
   private static final float TEXT_159 = 0.05F;
   private static final float TEXT_160 = 18.0F;
   private static final float TEXT_161 = 255.0F;
   private static final float TEXT_162 = 0.18F;
   private static final float TEXT_163 = 0.08F;
   private static final float TEXT_164 = 0.001F;
   private static final float TEXT_165 = 30.0F;
   private static final float TEXT_166 = 9.0F;
   private static final float TEXT_167 = 0.13F;
   private static final float TEXT_168 = 30.0F;
   private static final float TEXT_169 = 22.0F;
   private static final float TEXT_170 = 9.0F;
   private static final double TEXT_171 = 255.0;
   private static final float TEXT_172 = 30.0F;
   private static final float TEXT_173 = 9.0F;
   private static final float TEXT_174 = 30.0F;
   private static final float TEXT_175 = 9.0F;
   private static final String T = "t";
   private static final float TEXT_176 = 11.0F;
   private static final float TEXT_177 = 9.0F;
   private static final String CTRL_F = "CTRL + F";
   private static final float TEXT_178 = 22.0F;
   private static final float TEXT_179 = 7.0F;
   private static final float TEXT_180 = 5.0F;
   private static final float TEXT_181 = 10.0F;
   private static final String TEXT_182 = "@";
   private static final float TEXT_183 = 8.0F;
   private static final float TEXT_184 = 46.0F;
   private static final float TEXT_185 = 14.0F;
   private static final float TEXT_186 = 0.05F;
   private static final float TEXT_187 = 29.0F;
   private static final float TEXT_188 = 37.0F;
   private static final float TEXT_189 = 30.0F;
   private static final float TEXT_190 = 32.0F;
   private static final float TEXT_191 = 7.0F;
   private static final float TEXT_192 = 4.0F;
   private static final float TEXT_193 = 16.0F;
   private static final float TEXT_194 = 0.55F;
   private static final float TEXT_195 = 34.0F;
   private static final String SEARCH = "Поиск...";
   private static final float TEXT_196 = 8.0F;
   private static final float TEXT_197 = 8.0F;
   private static final float TEXT_198 = 22.0F;
   private static final float TEXT_199 = 0.38F;
   private static final float TEXT_200 = 0.62F;
   private static final float TEXT_201 = 0.5F;
   private static final float TEXT_202 = 0.5F;
   private static final double amount5 = 1.0E9;
   private static final double TEXT_203 = 5.4;
   private static final float TEXT_204 = 7.5F;
   private static final float TEXT_205 = 1.1F;
   private static final float TEXT_206 = 15.0F;
   private static final float TEXT_207 = 0.55F;
   private static final float TEXT_208 = 0.999F;
   private static final float TEXT_209 = 0.18F;
   private static final float TEXT_210 = 0.045F;
   private static final float TEXT_211 = 0.01F;
   private static final float TEXT_212 = 11.15F;
   private static final float TEXT_213 = 0.85F;
   private static final float TEXT_214 = 0.5F;
   private static final float TEXT_215 = 2.2F;
   private static final float TEXT_216 = 255.0F;
   private static final float TEXT_217 = 0.5F;
   private static final float TEXT_218 = 0.001F;
   private static final float TEXT_219 = 255.0F;
   private static final float TEXT_220 = 0.9F;
   private static final float TEXT_221 = 0.1F;
   private static final float TEXT_222 = 255.0F;
   private static final float TEXT_223 = 24.0F;
   private static final float TEXT_224 = 255.0F;
   private static final float TEXT_225 = 255.0F;
   private static final float TEXT_226 = 255.0F;
   private static final float TEXT_227 = 22.0F;
   private static final float TEXT_228 = 20.0F;
   private static final float TEXT_229 = 20.0F;
   private static final float TEXT_230 = 255.0F;
   private static final float TEXT_231 = 0.2F;
   private static final float TEXT_232 = 20.0F;
   private static final float TEXT_233 = 255.0F;
   private static final String T2 = "t";
   private static final float TEXT_234 = 15.0F;
   private static final float TEXT_235 = 13.0F;
   private static final float TEXT_236 = 255.0F;
   private static final float TEXT_237 = 0.999F;
   private static final String OTKRYT = "Открыть";
   private static final float TEXT_238 = 15.0F;
   private static final float TEXT_239 = 13.0F;
   private static final float TEXT_240 = 255.0F;
   private static final float TEXT_241 = 12.0F;
   private static final float TEXT_242 = 38.0F;
   private static final float TEXT_243 = 5.0F;
   private static final float TEXT_244 = 24.0F;
   private static final float TEXT_245 = 0.5F;
   private static final float TEXT_246 = 255.0F;
   private static final float TEXT_247 = 38.0F;
   private static final float TEXT_248 = 38.0F;
   private static final float TEXT_249 = 7.0F;
   private static final float TEXT_250 = 6.0F;
   private static final float TEXT_251 = 12.0F;
   private static final float TEXT_252 = 0.999F;
   private static final float TEXT_253 = 224.0F;
   private static final float TEXT_254 = 32.0F;
   private static final float TEXT_255 = 24.0F;
   private static final float TEXT_256 = 5.0F;
   private static final float TEXT_257 = 255.0F;
   private static final float TEXT_258 = 0.001F;
   private static final String REZULTATY_POISKA = "Результаты поиска";
   private static final float TEXT_259 = 35.0F;
   private static final float TEXT_260 = 12.0F;
   private static final float TEXT_261 = 255.0F;
   private static final float TEXT_262 = 0.001F;
   private static final String NONE_NE_NAYDENO = "Ничего не найдено";
   private static final float TEXT_263 = 14.0F;
   private static final float TEXT_264 = 8.0F;
   private static final float TEXT_265 = 13.0F;
   private static final float TEXT_266 = 4.0F;
   private static final float TEXT_267 = 255.0F;
   private static final float TEXT_268 = 32.0F;
   private static final float TEXT_269 = 32.0F;
   private static final float TEXT_270 = 224.0F;
   private static final float TEXT_271 = 10.0F;
   private static final float TEXT_272 = 8.0F;
   private static final float TEXT_273 = 3.0F;
   private static final float TEXT_274 = 0.001F;
   private static final String NONE_NE_NAYDENO2 = "Ничего не найдено";
   private static final float TEXT_275 = 14.0F;
   private static final float TEXT_276 = 5.0F;
   private static final float TEXT_277 = 13.0F;
   private static final float TEXT_278 = 4.0F;
   private static final float TEXT_279 = 255.0F;
   private static final float TEXT_280 = 0.55F;
   private static final float TEXT_281 = 0.45F;
   private static final float TEXT_282 = 3.0F;
   private static final float TEXT_283 = 32.0F;
   private static final float TEXT_284 = 0.16F;
   private static final float TEXT_285 = 0.025F;
   private static final float TEXT_286 = 0.01F;
   private static final float TEXT_287 = 3.0F;
   private static final float TEXT_288 = 5.0F;
   private static final float TEXT_289 = 32.0F;
   private static final float TEXT_290 = 32.0F;
   private static final float TEXT_291 = 224.0F;
   private static final float TEXT_292 = 0.24F;
   private static final float TEXT_293 = 0.035F;
   private static final float TEXT_294 = 0.01F;
   private static final float TEXT_295 = 10.0F;
   private static final float TEXT_296 = 8.0F;
   private static final float TEXT_297 = 0.9F;
   private static final float TEXT_298 = 20.0F;
   private static final double TEXT_299 = 27.0;
   private static final float TEXT_300 = 0.001F;
   private static final float TEXT_301 = 20.0F;
   private static final float TEXT_302 = 27.0F;
   private static final float TEXT_303 = 6.0F;
   private static final float TEXT_304 = 255.0F;
   private static final String MODULE = "Module";
   private static final float TEXT_305 = 24.0F;
   private static final float TEXT_306 = 0.52F;
   private static final float TEXT_307 = 18.0F;
   private static final float TEXT_308 = 18.0F;
   private static final float TEXT_309 = 78.0F;
   private static final float TEXT_310 = 12.0F;
   private static final float TEXT_311 = 8.0F;
   private static final float TEXT_312 = 255.0F;
   private static final float TEXT_313 = 36.0F;
   private static final float TEXT_314 = 7.0F;
   private static final float TEXT_315 = 255.0F;
   private static final float TEXT_316 = 8.0F;
   private static final float TEXT_317 = 9.0F;
   private static final float TEXT_318 = 8.0F;
   private static final float TEXT_319 = 255.0F;
   private static final float TEXT_320 = 0.001F;
   private static final long TEXT_321 = 110000000L;
   private static final float TEXT_322 = 0.98F;
   private static final float TEXT_323 = 38.0F;
   private static final float TEXT_324 = 32.0F;
   private static final float TEXT_325 = 288.0F;
   private static final float TEXT_326 = 380.0F;
   private static final float TEXT_327 = 48.0F;
   private static final float TEXT_328 = 0.5F;
   private static final float TEXT_329 = 0.5F;
   private static final float TEXT_330 = 269.0F;
   private static final float TEXT_331 = 32.0F;
   private static final float TEXT_332 = 0.001F;
   private static final float TEXT_333 = 20.0F;
   private static final float TEXT_334 = 128.0F;
   private static final double TEXT_335 = 0.1;
   private static final float TEXT_336 = 74.0F;
   private static final float TEXT_337 = 108.0F;
   private static final float TEXT_338 = 62.0F;
   private static final float TEXT_339 = 204.0F;
   private static final float TEXT_340 = 170.0F;
   private static final float TEXT_341 = 920.0F;
   private static final float TEXT_342 = 800.0F;
   private static final float TEXT_343 = 584.0F;
   private static final float TEXT_344 = 504.0F;
   private static final float TEXT_345 = 32.0F;
   private static final float TEXT_346 = 32.0F;
   private static final float TEXT_347 = 0.1F;
   private static final float TEXT_348 = 0.5F;
   private static final float TEXT_349 = 0.5F;
   private static final float TEXT_350 = 255.0F;
   private static final float TEXT_351 = 28.0F;
   private static final float TEXT_352 = 16.0F;
   private static final float TEXT_353 = 74.0F;
   private static final double TEXT_354 = 12.0;
   private static final float TEXT_355 = 74.0F;
   private static final float TEXT_356 = 74.0F;
   private static final float TEXT_357 = 97.0F;
   private static final float TEXT_358 = 132.0F;
   private static final float TEXT_359 = 200.0F;
   private static final float TEXT_360 = 235.0F;
   private static final float TEXT_361 = 303.0F;
   private static final float TEXT_362 = 338.0F;
   private static final float TEXT_363 = 373.0F;
   private static final double amount6 = 1.0E9;
   private static final double TEXT_364 = 0.045;
   private static final double TEXT_365 = 0.32;
   private static final float TEXT_366 = 38.0F;
   private static final float TEXT_367 = 18.0F;
   private static final double TEXT_368 = 30.0;
   private static final double TEXT_369 = 30.0;
   private static final float TEXT_370 = 18.0F;
   private static final double TEXT_371 = 255.0;
   private static final double TEXT_372 = 255.0;
   private static final float TEXT_373 = 15.0F;
   private static final float TEXT_374 = 15.0F;
   private static final float TEXT_375 = 8.0F;

   public boolean keyReleased(KeyEvent var1) {
      if (this.subscriptionPanel.getEnabled()) {
         return true;
      }

      if (this.entityEspPreviewPanel.isActive()) {
         return this.entityEspPreviewPanel.handleKey2(var1.key());
      }

      for (ModuleComponent var3 : this.moduleComponentList) {
         var3.handleKeyPress2(var1.key());
      }

      return true;
   }

   public void clearFocusedModule() {
      if (this.moduleComponent2 != null) {
         this.moduleComponent2.setExpanded(false);
      }

      this.moduleComponent2 = null;
   }

   private void renderGui() {
      this.enabled7 = false;
      Window var1 = mc.getWindow();
      if (!var1.isIconified() && var1.getScreenWidth() > 0 && var1.getScreenHeight() > 0) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui().applyLanguage();
         RenderContext.setMatrix(new Matrix4f());
         RenderContext.disable();
         this.animation7.setTargetValue(this.moduleComponent2 != null ? 1.0F : 0.0F);
         if (this.moduleComponent2 == null && this.animation7.getValue() < TEXT_20) {
            this.moduleComponent3 = null;
         }

         this.animation
            .setup(0.0F, 1.0F, this.enabled ? TEXT_21 : TEXT_22, EasingFunctions.easingFunction2, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));

         for (Category var5 : Category.values()) {
            var5.getAnimation().setTargetValue(var5 == this.category2 ? 1.0F : 0.0F);
         }

         float var41 = Math.clamp(this.animation.getValue6(), 0.0F, 1.0F);
         float var42 = this.enabled ? 0.0F : 1.0F - var41;
         float var43 = this.value4;
         float var44 = this.value5;
         boolean var6 = this.category2 == Category.COSMETICS;
         float var7 = var6
            ? 1.0F
            : (
               this.enabled
                  ? TEXT_23 + TEXT_24 * (float)EasingCurves.doubleTransform27.apply(var41)
                  : 1.0F - TEXT_25 * (float)EasingCurves.doubleTransform5.apply(var42)
            );
         if (!var6) {
            this.value4 = this.value4 + TEXT_26 * var42 * var42;
            this.value5 = this.value5 + (this.enabled ? TEXT_27 * (1.0F - var41) : TEXT_28 * var42 * var42);
         }

         var7 *= this.getInterfaceScale();
         WorldToScreen.renderQuad(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, var7);
         this.matrix.set(RenderContext.getMatrix());
         this.value = this.value4;
         this.value2 = this.value5;
         this.value3 = var41;
         RenderContext.setValue(TEXT_29 * var41);
         float var8 = this.value6;
         if (!var6) {
            RenderContext.drawRoundedRect5(this.value4, this.value5, var8, this.value7, TEXT_30, ThemeManager.getThemeColor2(ThemeColor.SHADOW));
            if (ClickGuiConfig.getCount() > 0) {
               RenderContext.drawRoundedRectColored(
                  this.value4, this.value5, var8, this.value7, TEXT_31, TEXT_32, ColorHelper.packArgb(255, 255, 255, TEXT_33)
               );
            }

            RenderContext.drawRect(
               this.value4,
               this.value5,
               var8,
               this.value7,
               new Vector4f(TEXT_34, TEXT_35, TEXT_36, TEXT_37),
               ThemeManager.getThemeColor2(ThemeColor.BACKGROUND)
            );
         }

         if (this.entityEspPreviewPanel.isActive()) {
            this.renderCategorySidebar();
            this.renderProfileBlock();
            this.entityEspPreviewPanel.renderPreview(this.graphics, this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui().renderScrollbar(this.value4, this.value5, this.value6, this.value7, TEXT_38);
            RenderContext.resetValue();
            WorldToScreen.project(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, var7);
            this.value4 = var43;
            this.value5 = var44;
         } else if (this.category2 == Category.COSMETICS) {
            long var46 = System.nanoTime();
            float var11 = this.time == 0L ? TEXT_39 : Math.clamp((float)(var46 - this.time) / value23, 0.0F, TEXT_40);
            this.time = var46;
            float var47 = 1.0F - (float)Math.exp(-var11 * TEXT_41);
            this.value10 = this.value10 + (this.value11 - this.value10) * var47;
            this.cosmeticsPicker.renderPanel(this.graphics, this.value8, this.value9, this.value10);
            this.renderProfileBlock();
            this.renderLayoutAccent();
            this.value13 = this.cosmeticsPicker.getContentHeight();
            float var48 = this.getMinScroll();
            this.value11 = Math.clamp(this.value11, var48, 0.0F);
            this.value10 = Math.clamp(this.value10, var48, 0.0F);
            RenderContext.resetValue();
            WorldToScreen.project(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, var7);
            this.value4 = var43;
            this.value5 = var44;
         } else {
            this.renderCategorySidebar();
            RenderContext.drawRoundedRect(
               this.value4 + this.getSidebarWidth(),
               this.value5,
               this.value6 - this.getSidebarWidth(),
               this.value7,
               1.0F,
               TEXT_42,
               ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
            );
            RenderContext.drawRoundedRect(
               this.value4 + this.getSidebarWidth() + TEXT_43,
               this.value5 + TEXT_44,
               this.value6 - this.getSidebarWidth() - TEXT_45,
               1.0F,
               0.0F,
               ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
            );
            this.renderBreadcrumb();
            this.renderProfileBlock();
            float var9 = this.getMinScroll();
            this.value11 = Math.clamp(this.value11, var9, 0.0F);
            long var10 = System.nanoTime();
            float var12 = this.time == 0L ? TEXT_46 : Math.clamp((float)(var10 - this.time) / value24, 0.0F, TEXT_47);
            this.time = var10;
            float var13 = 1.0F - (float)Math.exp(-var12 * TEXT_48);
            this.value10 = this.value10 + (this.value11 - this.value10) * var13;
            if (Math.abs(this.value11 - this.value10) < TEXT_49) {
               this.value10 = this.value11;
            }

            if (Math.abs(this.value10 - this.value12) > TEXT_50) {
               this.closeSettingPopups();
            }

            this.value12 = this.value10;
            boolean var14 = !this.enabled8 && (this.category2 == Category.AUTOBUY || this.category2 == Category.COSMETICS || this.category2 == Category.THEMES);
            if (!var14) {
               RenderContext.setColor(this.getModuleViewportX(), this.value5 + TEXT_51, this.getModuleViewportWidth(), this.getModuleViewportHeight());
            }

            int var15 = 0;
            int var16 = 0;
            float var17 = 0.0F;
            float var18 = 0.0F;
            float var19 = 0.0F;
            if (!this.enabled8 && this.category2 == Category.AUTOBUY) {
               this.autoBuyPanel.renderPanel(this.graphics, this.value8, this.value9, this.value10);
               this.value13 = this.autoBuyPanel.getContentHeight();
            } else if (!this.enabled8 && this.category2 == Category.COSMETICS) {
               this.cosmeticsPicker.renderPanel(this.graphics, this.value8, this.value9, this.value10);
               this.value13 = this.cosmeticsPicker.getContentHeight();
            } else if (!this.enabled8 && this.category2 == Category.THEMES) {
               this.manager.render(this.graphics, this.value8, this.value9, this.value10);
               this.value13 = this.manager.getValue9();
            } else {
               for (ModuleComponent var21 : this.moduleComponentList) {
                  if (this.visibleInCurrentView(var21)) {
                     float var22 = 0.0F;
                     if (var15 % 2 != 0) {
                        var22 += (this.value6 - this.getSidebarWidth() - TEXT_52) * TEXT_53 + TEXT_54;
                     }

                     float var23 = var15 % 2 == 0 ? var18 : var19;
                     var21.setValue3((this.value6 - this.getSidebarWidth() - TEXT_55) * TEXT_56);
                     var21.update(mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
                     float var24 = this.value4 + this.getSidebarWidth() + TEXT_57 + var22;
                     float var25 = this.value5 + var23 + TEXT_58 + this.value10;
                     float var26 = this.value5 + TEXT_59;
                     float var27 = var26 + this.getModuleViewportHeight();
                     boolean var28 = var25 + var21.getValue4() > var26 && var25 < var27;
                     float var29 = var28 ? this.getModuleEntrancePhase(var16++) : 1.0F;
                     float var30 = (float)EasingCurves.doubleTransform6.apply(var29);
                     float var31 = (float)EasingCurves.doubleTransform27.apply(var29);
                     float var32 = TEXT_60 + TEXT_61 * var31;
                     float var33 = (float)Math.sin(amount * this.getLayoutReveal(var15));
                     var32 *= 1.0F - TEXT_62 * var33;
                     var21.setValue(var24 + (var15 % 2 == 0 ? TEXT_63 : TEXT_64) * (1.0F - var30));
                     var21.setValue2(var25 + TEXT_65 * (1.0F - var30) + this.getLayoutOffset(var15));
                     float var34 = RenderContext.getValue();
                     boolean var35 = var21 == this.moduleComponent3 && this.animation7.getValue() > TEXT_66;
                     boolean var36 = !this.enabled && this.moduleComponent3 != null && var21 != this.moduleComponent3;
                     Matrix4f var37 = new Matrix4f(RenderContext.getMatrix());

                     try {
                        WorldToScreen.renderQuad(var21.getValue(), var21.getValue2(), var21.getValue3(), var21.getValue4(), var32);
                        RenderContext.setValue(!var35 && !var36 ? var34 * var30 * this.getLayoutContentAlpha(var15) : 0.0F);
                        var21.updateAnimation(this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
                     } finally {
                        RenderContext.setMatrix(var37);
                        RenderContext.setValue(var34);
                     }

                     if (var15 % 2 == 0) {
                        var18 += var21.getValue4() + TEXT_67;
                     } else {
                        var19 += var21.getValue4() + TEXT_68;
                     }

                     var15++;
                  }
               }
            }

            if (this.enabled8 && var15 == 0) {
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  Translator.translateOrFallback(NO_IZBRANNYKH_NAZHMI, NO_FAVORITES_TAP),
                  this.value4 + this.getSidebarWidth() + TEXT_69,
                  this.value5 + TEXT_70 + TEXT_71,
                  13,
                  ThemeManager.getThemeColor2(ThemeColor.SUR_TEXT)
               );
            }

            if (!var14) {
               this.value13 = Math.max(var18, var19);
            }

            float var49 = this.getMinScroll();
            if (this.moduleComponent != null && this.visibleInCurrentView(this.moduleComponent)) {
               float var50 = this.moduleComponent.getValue2() - this.value10;
               float var54 = this.value5 + TEXT_72 + TEXT_73 - var50;
               this.value11 = Math.clamp(var54, var49, 0.0F);
               this.value10 = this.value11;
               this.moduleComponent = null;
            }

            this.value11 = Math.clamp(this.value11, var49, 0.0F);
            this.value10 = Math.clamp(this.value10, var49, 0.0F);
            if (this.enabled3) {
               this.updateScrollbar(this.value9);
            }

            if (!var14) {
               RenderContext.disable();
            }

            if (this.category2 != Category.COSMETICS && this.value13 > this.getModuleViewportHeight()) {
               float var51 = this.getScrollbarThumbHeight();
               float var55 = this.getModuleViewportHeight() - var51;
               float var58 = -this.value10 / Math.max(1.0F, this.value13 - this.getModuleViewportHeight());
               RenderContext.drawRoundedRect(
                  this.value4 + this.value6 - TEXT_74,
                  this.value5 + TEXT_75 + var55 * var58,
                  TEXT_76,
                  var51,
                  TEXT_77,
                  ThemeManager.getThemeColor2(ThemeColor.SCROLL)
               );
            }

            if (!var14) {
               RenderContext.setColor(this.getModuleViewportX(), this.value5 + TEXT_78, this.getModuleViewportWidth(), this.getModuleViewportHeight());
            }

            for (ModuleComponent var56 : this.moduleComponentList) {
               if (var14) {
                  break;
               }

               if (this.visibleInCurrentView(var56) && var56 != this.moduleComponent2 && (this.enabled || this.moduleComponent3 == null)) {
                  var56.render2(this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
               }
            }

            if (!var14) {
               RenderContext.disable();
            }

            for (BindButton var57 : this.bindButtonList) {
               var57.updateAnimation(this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
            }

            if (this.category2 != Category.COSMETICS) {
               this.renderFavoritesButton();
            }

            this.renderModuleFocus();
            this.renderLayoutAccent();
            if (this.moduleComponent3 != null && this.animation7.getValue() > TEXT_79) {
               RenderContext.setColor(this.getModuleViewportX(), this.value5 + TEXT_80, this.getModuleViewportWidth(), this.getModuleViewportHeight());
               this.moduleComponent3.updateAnimation(this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
               RenderContext.disable();
               this.moduleComponent3.render2(this.value8, this.value9, mc.getDeltaTracker().getGameTimeDeltaPartialTick(true));
            }

            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui().renderScrollbar(this.value4, this.value5, this.value6, this.value7, TEXT_81);
            if (this.category2 == Category.THEMES) {
               this.manager.renderPanel(this.graphics, this.value8, this.value9, this.value10);
            }

            if (this.category2 != Category.COSMETICS) {
               this.value19 = this.value4;
               this.value20 = this.value5;
               this.value21 = var7;
               this.value22 = var41;
               this.enabled7 = true;
               this.renderSearch();
            }

            RenderContext.resetValue();
            WorldToScreen.project(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, var7);
            this.value4 = var43;
            this.value5 = var44;
         }
      }
   }

   private void renderFavoritesButton() {
      this.animation8.setTargetValue(this.enabled8 ? 1.0F : 0.0F);
      float var1 = this.favoritesButtonX();
      float var2 = this.value5 + TEXT_370;
      float var3 = this.animation8.getValue();
      int var4 = ColorHelper.lerpColor(
         ColorHelper.packArgb(186, 190, 200, TEXT_371), ColorHelper.packArgb(255, 210, 64, TEXT_372), var3
      );
      RenderContext.drawCenteredText(var1 + TEXT_373, var2 + TEXT_374, TEXT_375, var4);
   }

   protected void init() {
      if (!this.enabled2) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.OPEN);
      }

      this.enabled2 = true;
      this.subscriptionPanel.close();
      if (this.category2 == Category.COSMETICS) {
         this.category2 = Category.COMBAT;
      }

      this.updateCoordinates();
      this.entityEspPreviewPanel.reset31();
      this.clearFocusedModule();
      this.moduleComponent3 = null;
      this.animation7.snapTo(0.0F);
      this.closeSettingPopups();
      this.enabled = true;
      this.restoreCategoryScroll();
      this.time3 = System.nanoTime();
      if (this.category2 == Category.THEMES) {
         this.manager.reset();
      }
   }

   private void renderSearch() {
      if (!this.text.equals(this.text4)) {
         this.count2 = this.commonPrefixLength(this.text4, this.text);
         this.text4 = this.text;
         this.animation5.snapTo(0.0F);
         this.text3 = this.text.trim().toLowerCase(Locale.ROOT);
         this.time4 = System.nanoTime();
      }

      this.animation2.setTargetValue(this.enabled5 ? 1.0F : 0.0F);
      this.animation5.setTargetValue(1.0F);
      this.updateSearchResults();
      this.animation3.setTargetValue(this.isSearchDropdownVisible() ? 1.0F : 0.0F);
      this.animation4.setTargetValue(this.isSearchDropdownVisible() ? 1.0F : 0.0F);
      this.animation6.setTargetValue(1.0F);
      if (this.animation6.getValue() >= TEXT_155) {
         this.selectionResultList.clear();
         this.settingRowEntrySet.clear();
         this.map.clear();
         this.enabled4 = false;
         this.count = 0;
      }

      long var1 = System.nanoTime();
      float var3 = this.time2 == 0L ? TEXT_156 : Math.clamp((float)(var1 - this.time2) / value25, 0.0F, TEXT_157);
      this.time2 = var1;
      this.value16 = Math.clamp(this.value16, 0.0F, this.getSearchMaxScroll());
      float var4 = 1.0F - (float)Math.exp(-var3 * TEXT_158);
      this.value15 = this.value15 + (this.value16 - this.value15) * var4;
      if (Math.abs(this.value16 - this.value15) < TEXT_159) {
         this.value15 = this.value16;
      }

      float var5 = Math.clamp(this.animation2.getValue(), 0.0F, 1.0F);
      float var6 = this.getSearchWidth();
      float var7 = this.searchX();
      float var8 = this.value5 + TEXT_160;
      float var9 = ThemeManager.getAlpha(ThemeColor.BACKGROUND) / TEXT_161;
      int var10 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.BACKGROUND), var9 * (TEXT_162 + var5 * TEXT_163));
      if (var5 > TEXT_164) {
         RenderContext.drawRoundedRect5(
            var7, var8, var6, TEXT_165, TEXT_166, ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), TEXT_167 * var5)
         );
      }

      RenderContext.drawRoundedRectColored(var7, var8, var6, TEXT_168, TEXT_169, TEXT_170, ColorHelper.packArgb(255, 255, 255, TEXT_171));
      RenderContext.drawRoundedRect(var7, var8, var6, TEXT_172, TEXT_173, var10);
      RenderContext.drawRoundedRect(
         var7,
         var8,
         var6,
         TEXT_174,
         1.0F,
         TEXT_175,
         ColorHelper.lerpColor(
            ThemeManager.getThemeColor2(ThemeColor.OUTLINE), ThemeManager.getThemeColor2(ThemeColor.MAIN), var5
         )
      );
      int var11 = ColorHelper.lerpColor(
         ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT), ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var5
      );
      RenderContext.drawText(Fonts.getIconFontPacket(), T, var7 + TEXT_176, var8 + TEXT_177, 12, var11);
      String var12 = CTRL_F;
      float var13 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var12, 9);
      float var14 = var7 + var6 - TEXT_178;
      float var15 = var14 - var13 - TEXT_179;
      int var16 = ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var12, var15 - TEXT_180, var8 + TEXT_181, 10, var16);
      RenderContext.drawText(Fonts.getIconFontPacket(), TEXT_182, var14, var8 + TEXT_183, 13, var16);
      int var17 = this.text.isEmpty()
         ? ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT)
         : ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      float var18 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text, 12);
      float var19 = Math.max(0.0F, var15 - var7 - TEXT_184);
      float var20 = this.text.isEmpty() ? 0.0F : Math.max(0.0F, var18 - var19);
      float var21 = 1.0F - (float)Math.exp(-var3 * TEXT_185);
      this.value17 = this.value17 + (var20 - this.value17) * var21;
      if (Math.abs(var20 - this.value17) < TEXT_186) {
         this.value17 = var20;
      }

      RenderContext.setColor(var7 + TEXT_187, var8, Math.max(0.0F, var15 - var7 - TEXT_188), TEXT_189);
      if (this.enabled6 && !this.text.isEmpty()) {
         float var22 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text, 12);
         RenderContext.drawRoundedRect(
            var7 + TEXT_190 - this.value17,
            var8 + TEXT_191,
            var22 + TEXT_192,
            TEXT_193,
            2.0F,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), TEXT_194)
         );
      }

      float var25 = var7 + TEXT_195 - this.value17;
      if (this.text.isEmpty()) {
         RenderContext.drawText(Fonts.getMediumFontPacket(), Translator.translate(SEARCH), var25, var8 + TEXT_196, 12, var17);
      } else {
         this.renderAnimatedSearchText(var25, var8 + TEXT_197, var17);
      }

      float var23 = var25 + var18 + 1.0F;
      if (!Float.isNaN(this.value18) && !(Math.abs(this.value18 - var23) > var6)) {
         this.value18 = this.value18 + (var23 - this.value18) * (1.0F - (float)Math.exp(-var3 * TEXT_198));
      } else {
         this.value18 = var23;
      }

      if (this.enabled5 && !this.enabled6) {
         float var24 = TEXT_199 + TEXT_200 * (TEXT_201 + TEXT_202 * (float)Math.sin(System.nanoTime() / amount5 * TEXT_203));
         RenderContext.drawRoundedRect(
            this.value18,
            var8 + TEXT_204,
            TEXT_205,
            TEXT_206,
            TEXT_207,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT), var24)
         );
      }

      RenderContext.disable();
   }

   public float getLayoutOffset(int var1) {
      float var2 = this.getLayoutReveal(var1);
      return TEXT_83 * (float)Math.sin(amount3 * var2) * (1.0F - var2);
   }

   private void drawSearchTitle(float var1, float var2, int var3, float var4) {
      if (!(var4 <= TEXT_258)) {
         String var5 = Translator.translate(REZULTATY_POISKA) + var3;
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var5,
            var1 + TEXT_259,
            var2 + TEXT_260,
            12,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT),
               ThemeManager.getAlpha(ThemeColor.ACTIVE_TEXT) / TEXT_261 * var4
            )
         );
      }
   }

   public boolean isAutoBuyViewportHovered() {
      return WorldToScreen.isPointInRect(
         this.value8, this.value9, this.getModuleViewportX(), this.value5 + TEXT_89, this.getModuleViewportWidth(), this.getModuleViewportHeight()
      );
   }

   @Generated
   public CopyOnWriteArrayList<BindButton> getBinds() {
      return this.bindButtonList;
   }

   public float getGuiScroll() {
      return this.value10;
   }

   private void drawSearchResultRow(ClickGuiScreen.SearchResultRow var1, float var2, float var3, float var4, float var5, boolean var6) {
      if (!(var5 <= TEXT_300)) {
         float var7 = var4 - TEXT_301;
         float var8 = var3 + 2.0F;
         float var9 = TEXT_302;
         if (var6) {
            RenderContext.drawRoundedRect(
               var2,
               var8,
               var7,
               var9,
               TEXT_303,
               ColorHelper.withAlpha(
                  ThemeManager.getThemeColor2(ThemeColor.SELECTED),
                  ThemeManager.getAlpha(ThemeColor.SELECTED) / TEXT_304 * var5
               )
            );
         }

         Module var10 = var1.component().getModule();
         String var11 = Translator.translate(var10.getName());
         String var12 = var1.setting() == null ? MODULE : Translator.translate(var1.setting().getName());
         float var13 = Math.max(TEXT_305, var7 * TEXT_306 - TEXT_307);
         var12 = this.fitSearchText(var12, var13, 11);
         float var14 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var12, 11);
         float var15 = var14 + TEXT_308;
         float var16 = Math.max(0.0F, var4 - var15 - TEXT_309);
         var11 = this.fitSearchText(var11, var16, 12);
         RenderContext.pushClipRect(var2 + 1.0F, var8 + 1.0F, var7 - 2.0F, var9 - 2.0F);
         RenderContext.drawText(
            Fonts.getIconFontPacket(),
            var10.getCategory().getIcon(),
            var2 + TEXT_310,
            var8 + TEXT_311,
            11,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.MAIN), ThemeManager.getAlpha(ThemeColor.MAIN) / TEXT_312 * var5
            )
         );
         ThemeColor var17 = var6 ? ThemeColor.ACTIVE_TEXT : ThemeColor.DEACTIVE_TEXT;
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var11,
            var2 + TEXT_313,
            var8 + TEXT_314,
            12,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(var17), ThemeManager.getAlpha(var17) / TEXT_315 * var5)
         );
         float var18 = var2 + var7 - var15 - TEXT_316;
         ThemeColor var19 = var1.setting() == null ? ThemeColor.DEACTIVE_TEXT : ThemeColor.ACTIVE_TEXT;
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var12,
            var18 + TEXT_317,
            var8 + TEXT_318,
            10,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(var19), ThemeManager.getAlpha(var19) / TEXT_319 * var5)
         );
         RenderContext.popState();
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.subscriptionPanel.getEnabled()) {
         if (var1.button() == 0) {
            this.subscriptionPanel.setScroll(this.toGuiPosition(var1.x(), var1.y()).x);
         }

         return true;
      } else {
         return this.entityEspPreviewPanel.isActive() ? true : super.mouseDragged(var1, var2, var4);
      }
   }

   private float getSearchPanelY() {
      return this.value5 + (this.value7 - this.getSearchDropdownHeight()) * TEXT_329;
   }

   private boolean isExpandedLayout() {
      return this.areSettingsPinned() && !this.entityEspPreviewPanel.isActive();
   }

   private void updateSearchResults() {
      String var1 = this.text.trim().toLowerCase(Locale.ROOT);
      if (var1.isEmpty()) {
         this.text2 = var1;
         if (this.animation3.getValue() <= TEXT_320) {
            this.searchResultRowList.clear();
            this.selectionResultList.clear();
            this.settingRowEntrySet.clear();
            this.map.clear();
            this.enabled4 = false;
            this.count = 0;
         }
      } else if (!var1.equals(this.text3)) {
         this.text3 = var1;
         this.time4 = System.nanoTime();
      } else if (!var1.equals(this.text2)) {
         if (System.nanoTime() - this.time4 >= TEXT_321) {
            if (this.text2 == null || this.text2.isEmpty() || !(this.animation6.getValue() < TEXT_322)) {
               ArrayList<ClickGuiScreen.SearchResultRow> var2 = new ArrayList<>();

               for (ModuleComponent var4 : this.moduleComponentList) {
                  Module var5 = var4.getModule();
                  int var6 = this.searchScoreLocalized(var1, var5.getName(), var5.getDescription(), var5.getCategory().getName());
                  if (var6 >= 0) {
                     var2.add(new ClickGuiScreen.SearchResultRow(var4, null, var6));
                  }

                  for (Setting var8 : var5.getSettings()) {
                     int var9 = this.searchScoreLocalized(var1, var8.getName());
                     if (var9 >= 0) {
                        var2.add(new ClickGuiScreen.SearchResultRow(var4, var8, var9 - 5));
                     }
                  }
               }

               var2.sort(
                  Comparator.comparingInt(ClickGuiScreen.SearchResultRow::score)
                     .reversed()
                     .thenComparing(var0 -> var0.component().getModule().getName(), String.CASE_INSENSITIVE_ORDER)
                     .thenComparing(var0 -> var0.setting() == null ? "" : var0.setting().getName(), String.CASE_INSENSITIVE_ORDER)
               );
               HashMap var10 = new HashMap();

               for (ClickGuiScreen.SearchResultRow var13 : var2) {
                  var10.put(this.searchKey(var13), var13);
               }

               this.count = this.searchResultRowList.size();
               this.enabled4 = this.searchResultRowList.isEmpty() && !var2.isEmpty() && this.text2 != null && !this.text2.isEmpty();
               this.selectionResultList.clear();
               this.settingRowEntrySet.clear();
               this.map.clear();
               ArrayList var12 = new ArrayList();

               for (int var14 = 0; var14 < this.searchResultRowList.size(); var14++) {
                  ClickGuiScreen.SearchResultRow var16 = this.searchResultRowList.get(var14);
                  ClickGuiScreen.SettingRowEntry var18 = this.searchKey(var16);
                  ClickGuiScreen.SearchResultRow var20 = (ClickGuiScreen.SearchResultRow)var10.remove(var18);
                  if (var20 != null) {
                     this.map.put(var18, var14);
                     var12.add(var20);
                  } else {
                     this.selectionResultList.add(new ClickGuiScreen.SelectionResult(var16, var14));
                  }
               }

               for (ClickGuiScreen.SearchResultRow var17 : var2) {
                  ClickGuiScreen.SettingRowEntry var19 = this.searchKey(var17);
                  if (var10.remove(var19) != null) {
                     this.settingRowEntrySet.add(var19);
                     var12.add(var17);
                  }
               }

               this.searchResultRowList.clear();
               this.searchResultRowList.addAll(var12);
               this.text2 = var1;
               if (this.selectionResultList.isEmpty() && this.settingRowEntrySet.isEmpty() && !this.enabled4) {
                  this.animation6.snapTo(1.0F);
                  this.map.clear();
               } else {
                  this.animation6.snapTo(0.0F);
               }

               this.value16 = 0.0F;
            }
         }
      }
   }

   public void renders(Render2DEvent.Render2DPointEvent var1) {
   }

   private void renderCategorySidebar() {
      float var1 = this.getSidebarWidth();
      RenderContext.drawTooltip(
         Fonts.getIconFontPacket(),
         ColorHelper.toGradientText(P2),
         this.value4 + var1 * TEXT_120 - RenderContext.measureTextWidth(Fonts.getIconFontPacket(), P3, 30) * TEXT_121 + 2.0F,
         this.value5 + TEXT_122,
         30,
         -1
      );
      RenderContext.drawRoundedRect(
         this.value4 + TEXT_123, this.value5 + TEXT_124, var1 - TEXT_125, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      float var2 = this.getSidebarLabelAlpha();
      if (var2 < TEXT_126) {
         RenderContext.drawRoundedRect(
            this.value4 + TEXT_127, this.value5 + TEXT_128, var1 - TEXT_129, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.LINE)
         );
         RenderContext.drawRoundedRect(
            this.value4 + TEXT_130, this.value5 + TEXT_131, var1 - TEXT_132, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.LINE)
         );
      }

      float var3 = RenderContext.getValue();
      if (var2 > TEXT_133) {
         RenderContext.pushClipRect(this.value4 + TEXT_134, this.value5 + TEXT_135, Math.max(0.0F, var1 - TEXT_136), this.value7 - TEXT_137);
         RenderContext.setValue(var3 * var2);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translateOrFallback(MAIN, MAIN2),
            this.value4 + TEXT_138,
            this.value5 + TEXT_139,
            11,
            ThemeManager.getThemeColor2(ThemeColor.CATEGORY_SURTEST)
         );
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translateOrFallback(COMMON, COMMON2),
            this.value4 + TEXT_140,
            this.value5 + TEXT_141,
            11,
            ThemeManager.getThemeColor2(ThemeColor.CATEGORY_SURTEST)
         );
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            Translator.translateOrFallback(OTHER, OTHER2),
            this.value4 + TEXT_142,
            this.value5 + TEXT_143,
            11,
            ThemeManager.getThemeColor2(ThemeColor.CATEGORY_SURTEST)
         );
         RenderContext.setValue(var3);
         RenderContext.popState();
      }

      for (Category var7 : Category.values()) {
         float var8 = this.categoryButtonY(var7);
         if (!Float.isNaN(var8)) {
            float var9 = var7.getAnimation().getValue();
            this.drawCategoryButton(this.value4 + TEXT_144, var8, this.categoryButtonWidth(), TEXT_145, TEXT_146, var9);
            if (var2 > TEXT_147) {
               RenderContext.pushClipRect(this.value4 + TEXT_148, var8, Math.max(0.0F, var1 - TEXT_149), TEXT_150);
               RenderContext.setValue(var3 * var2);
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  var7.getName(),
                  this.value4 + TEXT_151,
                  var8 + TEXT_152,
                  13,
                  ColorHelper.lerpColor(
                     ThemeManager.getThemeColor2(ThemeColor.DESELECT_CATEGORY_TEXT),
                     ThemeManager.getThemeColor2(ThemeColor.CATEGORY_TEXT),
                     var9
                  )
               );
               RenderContext.setValue(var3);
               RenderContext.popState();
            }

            RenderContext.drawText(
               Fonts.getIconFontPacket(),
               var7.getIcon(),
               this.value4 + TEXT_153,
               var8 + TEXT_154,
               13,
               ColorHelper.lerpColor(
                  ThemeManager.getThemeColor2(ThemeColor.DESELECT_CATEGORY_TEXT),
                  ThemeManager.getThemeColor2(ThemeColor.MAIN),
                  var9
               )
            );
         }
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void drawCategoryButton(float var1, float var2, float var3, float var4, float var5, float var6) {
      if (!(var6 <= TEXT_106)) {
         RenderContext.drawRoundedRect(
            var1,
            var2,
            var3,
            var4,
            var5,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.SELECTED), ThemeManager.getAlpha(ThemeColor.SELECTED) / TEXT_107 * var6
            )
         );
      }
   }

   private int searchScoreLocalized(String var1, String... var2) {
      return StringCaseUtil.findBestMatch(var1, var2);
   }

   public boolean isSearchOverlayVisible() {
      return this.isSearchDropdownVisible() || this.animation3.getValue() > TEXT_87;
   }

   private float getSearchDropdownHeight() {
      return TEXT_330;
   }

   private void closeSettingPopups() {
      for (ModuleComponent var2 : this.moduleComponentList) {
         var2.refresh();
      }
   }

   private void renderLayoutAccent() {
      float var1 = this.cameraAnimator.getValue12();
      if (!(var1 >= 1.0F)) {
         float var2 = (float)Math.sin(amount4 * var1);
         RenderContext.drawRoundedRect(
            this.value4,
            this.value5,
            this.value6,
            this.value7,
            1.0F,
            TEXT_116,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), TEXT_117 * var2)
         );
         if (ClickGuiConfig.getCount() > 0) {
            RenderContext.drawRoundedRect(this.value4, this.value5, this.value6, this.value7, var1, TEXT_118 * var2, TEXT_119);
         }
      }
   }

   public float getInterfaceScale() {
      float var1 = Math.min(
         (mc.getWindow().getScreenWidth() - TEXT_345) / this.totalGuiWidth(), (mc.getWindow().getScreenHeight() - TEXT_346) / this.value7
      );
      return Math.max(TEXT_347, Math.min(ClickGuiConfig.getValue(), var1));
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   private float getSearchPanelX() {
      return this.value4 + (this.value6 - this.getSearchExpandedWidth()) * TEXT_328;
   }

   public float getSearchOverlayAlpha() {
      float var1 = Math.clamp(this.animation3.getValue(), 0.0F, 1.0F);
      return var1 > TEXT_88 ? 1.0F : var1;
   }

   private void renderProfileOverlay() {
      float var1 = this.value4;
      float var2 = this.value5;
      float var3 = RenderContext.getValue();
      Matrix4f var4 = new Matrix4f(RenderContext.getMatrix());
      this.value4 = this.value;
      this.value5 = this.value2;
      RenderContext.setMatrix(new Matrix4f(this.matrix));

      try {
         RenderContext.setValue(TEXT_350 * this.value3);
         this.subscriptionPanel.render9(this.value8, this.value9);
      } finally {
         RenderContext.setValue(var3);
         RenderContext.setMatrix(var4);
         this.value4 = var1;
         this.value5 = var2;
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.graphics = var1;
      this.updateCoordinates();
      Vector2f var5 = this.toGuiPosition(var2, var3);
      this.value8 = var5.x;
      this.value9 = var5.y;
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      ThemeWaveRenderer.renderer.renderWave();
      this.renderBackdrop(var2, var3, this.getGuiAlpha());
      this.renderGui();
      ThemeWaveRenderer.renderer.update();
      this.renderSearchOverlayTopmost();
      this.renderProfileOverlay();
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.subscriptionPanel.handleKey(var1.key())) {
         return true;
      }

      if (this.entityEspPreviewPanel.isActive()) {
         return this.entityEspPreviewPanel.handleKey(var1.key());
      }

      if (this.category2 == Category.COSMETICS) {
         return this.cosmeticsPicker.onKeyPressed(var1.key(), var1.modifiers()) ? true : super.keyPressed(var1);
      }

      if (this.category2 == Category.AUTOBUY && this.autoBuyPanel.handleKey(var1.key())) {
         return true;
      }

      if (this.category2 == Category.THEMES && this.manager.getEnabled2()) {
         if (var1.key() == 256) {
            this.manager.setEnabled2(false);
            return true;
         } else {
            return true;
         }
      } else {
         if (this.category2 == Category.THEMES && this.manager.getEnabled()) {
            return this.manager.getThemePresetPanel().onKey(var1);
         }

         if (this.category2 != Category.COSMETICS && var1.key() == 70 && (var1.modifiers() & 2) != 0) {
            this.enabled5 = true;
            this.enabled6 = !this.text.isEmpty();
            return true;
         }

         if (this.enabled5) {
            if (var1.key() == 65 && (var1.modifiers() & 2) != 0) {
               this.enabled6 = !this.text.isEmpty();
               return true;
            }

            if (var1.key() == 259) {
               if (this.enabled6) {
                  this.text = "";
               } else if (!this.text.isEmpty()) {
                  int var5 = this.text.offsetByCodePoints(this.text.length(), -1);
                  this.text = this.text.substring(0, var5);
               }

               this.enabled6 = false;
               this.value16 = 0.0F;
               return true;
            } else {
               if (var1.key() == 261) {
                  this.text = "";
                  this.enabled6 = false;
                  this.value16 = 0.0F;
                  return true;
               }

               if (var1.key() != 257 && var1.key() != 335 && var1.key() != 258) {
                  if (var1.key() == 256) {
                     this.enabled5 = false;
                     this.enabled6 = false;
                     return true;
                  } else {
                     return true;
                  }
               } else {
                  if (!this.searchResultRowList.isEmpty()) {
                     this.activateSearchResult(this.searchResultRowList.getFirst());
                  }

                  return true;
               }
            }
         } else {
            for (ModuleComponent var3 : this.moduleComponentList) {
               if (this.visibleInCurrentView(var3)) {
                  var3.handleKeyPress3(var1.key());
               }
            }

            for (BindButton var6 : this.bindButtonList) {
               var6.handleKeyPress3(var1.key());
            }

            return super.keyPressed(var1);
         }
      }
   }

   public boolean isUnderSearch(float var1, float var2, float var3, float var4) {
      if (!this.isSearchOverlayVisible()) {
         return false;
      }

      float var5 = this.getSearchPanelX();
      float var6 = this.getSearchPanelY();
      float var7 = this.getSearchExpandedWidth();
      float var8 = this.getSearchDropdownHeight();
      return var1 + var3 > var5 && var1 < var5 + var7 && var2 + var4 > var6 && var2 < var6 + var8;
   }

   private void renderProfileBlock() {
      this.subscriptionPanel.renderButton(this.value8, this.value9);
   }

   private void renderModuleFocus() {
      float var1 = Math.clamp(this.animation7.getValue(), 0.0F, 1.0F);
      if (!(var1 < TEXT_332) && this.moduleComponent3 != null) {
         RenderContext.drawRoundedRect(this.value4, this.value5, this.value6, this.value7, TEXT_333, ColorHelper.packArgb(3, 5, 10, TEXT_334 * var1));
      }
   }

   public void setLayout(ClickGuiConfig.ClickGuiLayoutMode var1) {
      if (var1 != ClickGuiConfig.getClickGuiLayoutMode()) {
         this.subscriptionPanel.reset();
         this.closeSettingPopups();
         this.clearFocusedModule();
         this.moduleComponent3 = null;
         this.animation7.snapTo(0.0F);

         for (ModuleComponent var3 : this.moduleComponentList) {
            var3.setExpanded(false);
         }

         ClickGuiConfig.setLayoutMode(var1);
         this.enumMap2.clear();
         enumMap.clear();
         this.resetGuiScroll();
         this.closeSearch();
         this.updateCoordinates();
         if (this.category2 == Category.THEMES) {
            this.manager.reset();
         }
      }
   }

   private boolean visibleInCurrentView(ModuleComponent var1) {
      return this.enabled8 ? var1.getModule().isFavorite() : var1.getModule().getCategory() == this.category2;
   }

   private float getMinScroll() {
      float var1 = this.category2 == Category.COSMETICS ? this.cosmeticsPicker.getContentBottom() : this.getModuleViewportHeight();
      return Math.min(0.0F, var1 - this.value13);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = this.toGuiPosition(var1.x(), var1.y());
      if (var1.button() == 0 && this.subscriptionPanel.isHovered(var3.x, var3.y)) {
         this.clearFocusedModule();
         this.closeSearch();
         this.closeSettingPopups();
         this.enabled3 = false;
         this.manager.setEnabled(false);
         this.manager.setEnabled2(false);
         this.subscriptionPanel.toggle();
         return true;
      }

      if (this.subscriptionPanel.mouseClicked(var3.x, var3.y, var1.button())) {
         return true;
      }

      if (this.entityEspPreviewPanel.isActive()) {
         this.enabled3 = false;
         if (var1.button() == 0) {
            for (Category var27 : Category.values()) {
               float var30 = this.categoryButtonY(var27);
               if (!Float.isNaN(var30) && WorldToScreen.isPointInRect(var3.x, var3.y, this.value4 + TEXT_91, var30, this.categoryButtonWidth(), TEXT_92)) {
                  this.entityEspPreviewPanel.reset31();
                  this.selectCategory(var27);
                  return true;
               }
            }
         }

         return this.entityEspPreviewPanel.onMouse(var3.x, var3.y, var1.button());
      } else {
         if (this.category2 == Category.COSMETICS) {
            return this.cosmeticsPicker.handleClick(var3.x, var3.y, var1.button()) ? true : super.mouseClicked(var1, var2);
         }

         boolean var4 = this.category2 == Category.THEMES && this.manager.isAnyEnabled();
         if (!var4 && this.isSearchDropdownVisible()) {
            float var5 = this.getSearchDropdownHeight();
            if (WorldToScreen.isPointInRect(var3.x, var3.y, this.getSearchPanelX(), this.getSearchPanelY(), this.getSearchExpandedWidth(), var5)) {
               if (var1.button() == 0) {
                  int var22 = this.getSearchResultIndex(var3.y);
                  if (var22 >= 0 && var22 < this.searchResultRowList.size()) {
                     this.activateSearchResult(this.searchResultRowList.get(var22));
                  }
               }

               return true;
            }

            if (var1.button() == 0) {
               this.enabled5 = false;
               this.enabled6 = false;
               return true;
            }
         }

         if (!var4
            && var1.button() == 0
            && WorldToScreen.isPointInRect(var3.x, var3.y, this.searchX(), this.value5 + TEXT_93, this.getSearchWidth(), TEXT_94)) {
            this.clearFocusedModule();
            this.enabled5 = true;
            this.enabled6 = false;
            return true;
         }

         for (ModuleComponent var6 : this.moduleComponentList) {
            if (this.visibleInCurrentView(var6) && var6.handleClick(var3.x, var3.y, var1.button())) {
               this.enabled3 = false;
               return true;
            }
         }

         if (var1.button() == 0 && this.value13 > this.getModuleViewportHeight() && this.isScrollbarHovered(var3.x, var3.y)) {
            this.beginScrollbarDragging(var3.y);
            return true;
         }

         if (this.category2 != Category.COSMETICS) {
            for (BindButton var17 : this.bindButtonList) {
               if (WorldToScreen.isPointInRect(var3.x, var3.y, var17.getValue(), var17.getValue2(), var17.getValue3(), var17.getValue4())) {
                  var17.render5(var3.x, var3.y, var1.button());
                  return true;
               }
            }
         }

         if (!WorldToScreen.isPointInRect(var3.x, var3.y, this.value4, this.value5, this.value6, this.value7)) {
            HudEditor var14 = DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor();
            Vector2f var18 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
            if (var14 != null && (var14.handleClick(var18.x, var18.y, var1.button()) || var14.handleClick3(var18.x, var18.y, var1.button()))) {
               return true;
            }
         }

         if (!var4 && var1.button() == 0 && this.isFavoritesButtonHovered(var3.x, var3.y)) {
            this.enabled8 = !this.enabled8;
            this.enabled5 = false;
            this.clearFocusedModule();
            this.restoreCategoryScroll();
            this.time3 = System.nanoTime();
            return true;
         }

         if (var1.button() == 0) {
            this.enabled5 = false;
            this.enabled6 = false;
         }

         boolean var15 = this.isModuleViewportHovered(var3.x, var3.y);
         if (var15) {
            for (ModuleComponent var7 : this.moduleComponentList) {
               if (this.visibleInCurrentView(var7) && var7.handleClick(var3.x, var3.y, var1.button())) {
                  return true;
               }
            }
         }

         if (this.moduleComponent2 != null
            && !WorldToScreen.isPointInRect(
               var3.x,
               var3.y,
               this.moduleComponent2.getValue() - TEXT_95,
               this.moduleComponent2.getValue2() - TEXT_96,
               this.moduleComponent2.getValue3() + TEXT_97,
               this.moduleComponent2.getValue4() + TEXT_98
            )) {
            this.clearFocusedModule();
            return true;
         }

         for (Category var9 : Category.values()) {
            float var10 = this.categoryButtonY(var9);
            if (!Float.isNaN(var10) && WorldToScreen.isPointInRect(var3.x, var3.y, this.value4 + TEXT_99, var10, this.categoryButtonWidth(), TEXT_100)) {
               this.selectCategory(var9);
               break;
            }
         }

         if (!this.enabled8 && this.category2 == Category.AUTOBUY && this.autoBuyPanel.handleClick(var3.x, var3.y, var1.button())) {
            return true;
         }

         if (!this.enabled8 && this.category2 == Category.THEMES && this.manager.handleClick4(var3.x, var3.y, var1.button())) {
            return true;
         }

         boolean var21 = false;
         if (var15) {
            for (ModuleComponent var28 : this.moduleComponentList) {
               if (this.visibleInCurrentView(var28) && var28.handleClick(var3.x, var3.y, var1.button())) {
                  var21 = true;
                  break;
               }
            }
         }

         if (!var21 && var15) {
            for (ModuleComponent var29 : this.moduleComponentList) {
               if (this.visibleInCurrentView(var29)) {
                  var29.render5(var3.x, var3.y, var1.button());
               }
            }
         }

         return true;
      }
   }

   private int commonPrefixLength(String var1, String var2) {
      int var3 = Math.min(var1.length(), var2.length());
      int var4 = 0;

      while (var4 < var3 && var1.charAt(var4) == var2.charAt(var4)) {
         var4++;
      }

      return var4;
   }

   private void activateSearchResult(ClickGuiScreen.SearchResultRow var1) {
      ModuleComponent var2 = var1.component();
      this.selectCategory(var2.getModule().getCategory());
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.moduleComponent = var2;
      var2.openSettings();
      this.enabled5 = false;
      this.enabled6 = false;
      this.text = "";
      this.resetSearchScroll();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.subscriptionPanel.getEnabled()) {
         return true;
      }

      Vector2f var9 = this.toGuiPosition(var1, var3);
      if (this.entityEspPreviewPanel.isActive()) {
         return this.entityEspPreviewPanel.handleClick(var9.x, var9.y, var7);
      }

      if (this.category2 == Category.COSMETICS) {
         if (this.cosmeticsPicker.isHovered(var9.x, var9.y)) {
            float var15 = this.value11;
            this.value11 = Math.clamp(this.value11 + (float)var7 * TEXT_101, this.getMinScroll(), 0.0F);
            if (var15 != this.value11) {
               ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
            }
         }

         return true;
      } else if (this.isSearchDropdownVisible()
         && WorldToScreen.isPointInRect(
            var9.x, var9.y, this.getSearchPanelX(), this.getSearchPanelY(), this.getSearchExpandedWidth(), this.getSearchDropdownHeight()
         )) {
         float var14 = this.value16;
         this.value16 = Math.clamp(this.value16 - (float)var7 * TEXT_102 * 2.0F, 0.0F, this.getSearchMaxScroll());
         if (var14 != this.value16) {
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
         }

         return true;
      } else {
         for (ModuleComponent var11 : this.moduleComponentList) {
            if (this.visibleInCurrentView(var11) && var11.handleClick2(var9.x, var9.y, var7)) {
               return true;
            }
         }

         this.closeSettingPopups();
         if (!this.enabled8 && this.category2 == Category.AUTOBUY && this.autoBuyPanel.handleScroll(var9.x, var9.y, (float)var7)) {
            return true;
         }

         if (this.category2 == Category.THEMES && this.manager.handleClick(var9.x, var9.y, var7)) {
            return true;
         }

         if (WorldToScreen.isPointInRect(
            var9.x, var9.y, this.getModuleViewportX(), this.value5 + TEXT_103, this.getModuleViewportWidth(), this.getModuleViewportHeight()
         )) {
            float var13 = this.getMinScroll();
            float var16 = this.value11;
            float var12 = this.value11 + (float)var7 * TEXT_104;
            this.value11 = Math.clamp(var12, var13, 0.0F);
            if (var16 != this.value11) {
               ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
            }

            if (this.value11 == 0.0F && this.value10 > 0.0F) {
               this.value10 = 0.0F;
            }

            if (this.value11 == var13 && this.value10 < var13) {
               this.value10 = var13;
            }

            return true;
         } else {
            return super.mouseScrolled(var1, var3, var5, var7);
         }
      }
   }

   private float favoritesButtonX() {
      return this.searchX() - TEXT_366;
   }

   private float getSearchMaxScroll() {
      return Math.max(0.0F, (this.searchResultRowList.size() - 7) * TEXT_331);
   }

   public float getLayoutContentAlpha(int var1) {
      return 1.0F - TEXT_82 * (float)Math.sin(amount2 * this.getLayoutReveal(var1));
   }

   private void resetSearchScroll() {
      this.value15 = 0.0F;
      this.value16 = 0.0F;
   }

   public float getGuiHeight() {
      return this.value7;
   }

   private void closeSearch() {
      this.enabled5 = false;
      this.enabled6 = false;
      this.text = "";
      this.resetSearchScroll();
   }

   public float getLayoutReveal(int var1) {
      return this.cameraAnimator.getZoomProgress(var1);
   }

   public float getModuleViewportY() {
      return this.value5 + TEXT_336;
   }

   public float getGuiX() {
      return this.value4;
   }

   public void focusModule(ModuleComponent var1) {
      if (!this.areSettingsPinned()) {
         if (var1 == null) {
            this.clearFocusedModule();
         } else {
            if (this.moduleComponent2 != null && this.moduleComponent2 != var1) {
               this.moduleComponent2.setExpanded(false);
            }

            this.moduleComponent2 = var1;
            this.moduleComponent3 = var1;
            this.closeSearch();
         }
      }
   }

   public float getGuiWidth() {
      return this.value6;
   }

   private void renderAnimatedSearchText(float var1, float var2, int var3) {
      float var4 = Math.clamp(this.animation5.getValue(), 0.0F, 1.0F);
      if (!(var4 >= TEXT_208) && this.count2 < this.text.length()) {
         int var5 = Math.min(this.count2, this.text.length());
         String var6 = this.text.substring(0, var5);
         if (!var6.isEmpty()) {
            RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var1, var2, 12, var3);
         }

         float var7 = var1 + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, 12);
         int var8 = var5;

         for (int var9 = 0; var8 < this.text.length(); var9++) {
            int var10 = this.text.offsetByCodePoints(var8, 1);
            String var11 = this.text.substring(var8, var10);
            float var12 = Math.min(TEXT_209, var9 * TEXT_210);
            float var13 = Math.clamp((var4 - var12) / Math.max(TEXT_211, 1.0F - var12), 0.0F, 1.0F);
            float var14 = (float)EasingCurves.doubleTransform6.apply(var13);
            float var15 = TEXT_212 + TEXT_213 * var14;
            float var16 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, 12);
            float var17 = RenderContext.getTextWidth(Fonts.getMediumFontPacket(), var11, var15, 1.0F);
            RenderContext.drawGradientText(
               Fonts.getMediumFontPacket(),
               var11,
               var7 + (var16 - var17) * TEXT_214,
               var2 + (1.0F - var14) * TEXT_215,
               var15,
               ColorHelper.withAlpha(var3, ColorHelper.getAlpha(var3) / TEXT_216 * var14),
               0.0F,
               TEXT_217,
               1.0F
            );
            var7 += var16;
            var8 = var10;
         }
      } else {
         RenderContext.drawText(Fonts.getMediumFontPacket(), this.text, var1, var2, 12, var3);
      }
   }

   private float getSearchExpandedWidth() {
      return Math.min(TEXT_326, this.value6 - TEXT_327);
   }

   private void renderDepartingSearchResults(float var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.clamp(this.animation4.getValue(), 0.0F, 1.0F);
      float var7 = Math.clamp(var4 * (1.0F - var5), 0.0F, 1.0F);
      if (!(var7 <= TEXT_262)) {
         if (this.selectionResultList.isEmpty()) {
            if (this.enabled4) {
               float var11 = var7 * var6;
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(),
                  Translator.translate(NONE_NE_NAYDENO),
                  var1 + TEXT_263 - TEXT_264 * var5,
                  var3 + TEXT_265 + (1.0F - var6) * TEXT_266,
                  12,
                  ColorHelper.withAlpha(
                     ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
                     ThemeManager.getAlpha(ThemeColor.DEACTIVE_TEXT) / TEXT_267 * var11
                  )
               );
            }
         } else {
            for (ClickGuiScreen.SelectionResult var9 : this.selectionResultList) {
               float var10 = var3 + var9.index() * TEXT_268 - this.value15;
               if (!(var10 + TEXT_269 < var3) && !(var10 > var3 + TEXT_270)) {
                  this.drawSearchResultRow(var9.result(), var1 + TEXT_271 - TEXT_272 * var5, var10, var2, var7 * var6, false);
               }
            }
         }
      }
   }

   private float guiLeftInset() {
      float var1 = this.subscriptionPanel.getAnimatedHeight();
      return this.category2 == Category.COSMETICS ? Math.max(TEXT_84, var1) : var1;
   }

   public void adjustAutoBuyScroll(float var1) {
      this.value11 = Math.clamp(this.value11 + var1 * TEXT_90, this.getMinScroll(), 0.0F);
   }

   private void renderSearchDropdown(float var1) {
      float var2 = this.getSearchPanelX();
      float var3 = this.getSearchPanelY();
      float var4 = this.getSearchExpandedWidth();
      float var5 = this.getSearchDropdownHeight();
      float var6 = (float)EasingCurves.doubleTransform6.apply(var1);
      float var7 = TEXT_220 + TEXT_221 * var6;
      WorldToScreen.renderQuad(var2, var3, var4, var5, var7);
      float var8 = RenderContext.getValue();
      RenderContext.setValue(TEXT_222);
      RenderContext.drawRoundedRect5(
         var2,
         var3,
         var4,
         var5,
         TEXT_223,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.SHADOW), ThemeManager.getAlpha(ThemeColor.SHADOW) / TEXT_224 * var6
         )
      );
      int var9 = ThemeManager.getThemeColor2(ThemeColor.BACKGROUND);
      float var10 = this.isSearchDropdownVisible() ? TEXT_225 : TEXT_226 * var1;
      RenderContext.drawRoundedRectColored(var2, var3, var4, var5, TEXT_227, TEXT_228, ColorHelper.packArgb(255, 255, 255, var10));
      RenderContext.drawRoundedRect(
         var2,
         var3,
         var4,
         var5,
         TEXT_229,
         ColorHelper.withAlpha(var9, ThemeManager.getAlpha(ThemeColor.BACKGROUND) / TEXT_230 * TEXT_231 * var6)
      );
      RenderContext.drawRoundedRect(
         var2,
         var3,
         var4,
         var5,
         1.0F,
         TEXT_232,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.OUTLINE), ThemeManager.getAlpha(ThemeColor.OUTLINE) / TEXT_233 * var6
         )
      );
      RenderContext.setValue(var8);
      RenderContext.drawText(
         Fonts.getIconFontPacket(),
         T2,
         var2 + TEXT_234,
         var3 + TEXT_235,
         11,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.MAIN), ThemeManager.getAlpha(ThemeColor.MAIN) / TEXT_236 * var1
         )
      );
      float var11 = Math.clamp(this.animation6.getValue(), 0.0F, 1.0F);
      float var12 = (float)EasingCurves.doubleTransform6.apply(var11);
      boolean var13 = !this.selectionResultList.isEmpty() || this.enabled4 || !this.settingRowEntrySet.isEmpty();
      if (var13 && var12 < TEXT_237) {
         this.drawSearchTitle(var2, var3, this.count, var1 * (1.0F - var12));
         this.drawSearchTitle(var2, var3, this.searchResultRowList.size(), var1 * var12);
      } else {
         this.drawSearchTitle(var2, var3, this.searchResultRowList.size(), var1);
      }

      String var14 = Translator.translate(OTKRYT) + "";
      float var15 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var14, 10);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var14,
         var2 + var4 - var15 - TEXT_238,
         var3 + TEXT_239,
         10,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
            ThemeManager.getAlpha(ThemeColor.DEACTIVE_TEXT) / TEXT_240 * var1
         )
      );
      RenderContext.drawRoundedRect(
         var2 + TEXT_241,
         var3 + TEXT_242 - TEXT_243,
         var4 - TEXT_244,
         1.0F,
         TEXT_245,
         ColorHelper.withAlpha(
            ThemeManager.getThemeColor2(ThemeColor.LINE), ThemeManager.getAlpha(ThemeColor.LINE) / TEXT_246 * var1
         )
      );
      float var16 = var3 + TEXT_247;
      float var17 = var5 - TEXT_248 - TEXT_249;
      RenderContext.setColor(var2 + TEXT_250, var16, var4 - TEXT_251, var17);
      if ((!this.selectionResultList.isEmpty() || this.enabled4) && var12 < TEXT_252) {
         this.renderDepartingSearchResults(var2, var4, var16, var1, var12);
      }

      this.renderCurrentSearchResults(var2, var4, var16, var1, var11, var13);
      RenderContext.disable();
      float var18 = this.getSearchMaxScroll();
      if (var18 > 0.0F) {
         float var19 = TEXT_253;
         float var20 = this.searchResultRowList.size() * TEXT_254;
         float var21 = Math.max(TEXT_255, var19 * var19 / var20);
         float var22 = var19 - var21;
         float var23 = this.value15 / var18;
         RenderContext.drawRoundedRect(
            var2 + var4 - TEXT_256,
            var16 + var22 * var23,
            2.0F,
            var21,
            1.0F,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.SCROLL), ThemeManager.getAlpha(ThemeColor.SCROLL) / TEXT_257 * var1
            )
         );
      }

      WorldToScreen.project(var2, var3, var4, var5, var7);
   }

   public float getSidebarLabelAlpha() {
      return this.cameraAnimator.getValue4();
   }

   public float getGuiAlpha() {
      return Math.clamp(this.animation.getValue6(), 0.0F, 1.0F);
   }

   private Vector2f toGuiPosition(double var1, double var3) {
      Vector2f var5 = WorldToScreen.toGuiCoords(var1, var3);
      float var6 = this.getInterfaceScale();
      float var7 = mc.getWindow().getScreenWidth() * TEXT_348;
      float var8 = mc.getWindow().getScreenHeight() * TEXT_349;
      return new Vector2f(var7 + (var5.x - var7) / var6, var8 + (var5.y - var8) / var6);
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.subscriptionPanel.getEnabled()) {
         return true;
      }

      if (this.entityEspPreviewPanel.isActive()) {
         return this.entityEspPreviewPanel.mouseClicked(var1.codepointAsString(), var1.codepoint(), ModifierKeys.getModifiers());
      }

      if (this.category2 != Category.COSMETICS) {
         if (this.category2 == Category.AUTOBUY && this.autoBuyPanel.handleInput(var1.codepointAsString())) {
            return true;
         }

         if (this.category2 == Category.THEMES && this.manager.getEnabled()) {
            return this.manager.getThemePresetPanel().appendChar(var1.codepointAsString());
         }

         if (this.enabled5) {
            if (!Character.isISOControl(var1.codepoint())) {
               if (this.enabled6) {
                  this.text = "";
                  this.enabled6 = false;
               }

               if (this.text.codePointCount(0, this.text.length()) < 64) {
                  this.text = this.text + var1.codepointAsString();
                  this.value16 = 0.0F;
                  ClientSounds.init();
               }
            }

            return true;
         } else {
            for (ModuleComponent var3 : this.moduleComponentList) {
               if (this.visibleInCurrentView(var3)) {
                  var3.onCharTyped(var1.codepointAsString(), var1.codepoint(), ModifierKeys.getModifiers());
               }
            }

            return super.charTyped(var1);
         }
      } else {
         return this.cosmeticsPicker.appendChatText(var1.codepointAsString()) || super.charTyped(var1);
      }
   }

   private boolean isModuleViewportHovered(float var1, float var2) {
      return WorldToScreen.isPointInRect(
         var1, var2, this.getModuleViewportX(), this.value5 + TEXT_105, this.getModuleViewportWidth(), this.getModuleViewportHeight()
      );
   }

   private void restoreCategoryScroll() {
      float var1 = this.enumMap2.getOrDefault(this.category2, 0.0F);
      this.value10 = var1;
      this.value11 = var1;
      this.enabled3 = false;
   }

   private void updateScrollbar(float var1) {
      float var2 = this.getScrollbarOverflow();
      float var3 = this.getScrollbarThumbHeight();
      float var4 = this.getModuleViewportHeight() - var3;
      if (!(var2 <= 0.0F) && !(var4 <= 0.0F)) {
         float var5 = Math.clamp((var1 - this.value14 - (this.value5 + TEXT_356)) / var4, 0.0F, 1.0F);
         float var6 = this.value11;
         this.value10 = -var5 * var2;
         this.value11 = this.value10;
         if (var6 != this.value11) {
            ClientSounds.playSound(ClientSounds.ClientSoundEntry.SCROLL);
         }
      } else {
         this.value10 = 0.0F;
         this.value11 = 0.0F;
         this.enabled3 = false;
      }
   }

   private boolean isSearchDropdownVisible() {
      return this.enabled5 && !this.text.isBlank();
   }

   private int searchScore(String var1, String var2, String var3) {
      return this.searchScoreLocalized(var1, var2, var3);
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      Vector2f var2 = this.toGuiPosition(var1.x(), var1.y());
      if (var1.button() == 0) {
         HudEditor var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor();
         if (var3 != null) {
            var3.updateEditorState();
         }
      }

      if (this.subscriptionPanel.getEnabled()) {
         if (var1.button() == 0) {
            this.subscriptionPanel.close2();
         }

         return true;
      } else {
         if (this.entityEspPreviewPanel.isActive()) {
            return this.entityEspPreviewPanel.onMouseClick(var2.x, var2.y, var1.button());
         }

         if (var1.button() == 0) {
            this.enabled3 = false;
         }

         if (this.category2 == Category.THEMES) {
            this.manager.handleClick(var2.x, var2.y, var1.button());
            return true;
         }

         for (ModuleComponent var4 : this.moduleComponentList) {
            if (this.visibleInCurrentView(var4)) {
               var4.render3(var2.x, var2.y, var1.button());
            }
         }

         return true;
      }
   }

   public float getModuleViewportWidth() {
      return this.value6 - this.getSidebarWidth() - 2.0F;
   }

   private ClickGuiScreen.SettingRowEntry searchKey(ClickGuiScreen.SearchResultRow var1) {
      return new ClickGuiScreen.SettingRowEntry(var1.component(), var1.setting());
   }

   private String fitSearchText(String var1, float var2, int var3) {
      if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var3) <= var2) {
         return var1;
      }

      String var4 = var1;

      while (!var4.isEmpty() && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4 + "", var3) > var2) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4 + "";
   }

   private float totalGuiWidth() {
      return this.value6 + this.guiLeftInset() * (this.category2 == Category.COSMETICS ? 2.0F : 1.0F);
   }

   public void onClose() {
      if (this.enabled2) {
         ClientSounds.playSound(ClientSounds.ClientSoundEntry.CLOSE);
      }

      this.enabled2 = false;
      this.subscriptionPanel.reset();
      this.cosmeticsPicker.close();
      this.saveCategoryScroll();
      this.enabled = false;
   }

   public float getGuiY() {
      return this.value5;
   }

   private float getSearchWidth() {
      return TEXT_325;
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   public ClickGuiScreen() {
      super(Component.nullToEmpty(SELFCODE));
      this.animation2 = new CategoryAnimation(0.0F, TEXT_13, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_14, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_15, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(1.0F, TEXT_16, EasingCurves.doubleTransform6);
      this.animation6 = new CategoryAnimation(1.0F, TEXT_17, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_18, EasingCurves.doubleTransform6);
      this.searchResultRowList = new ArrayList<>();
      this.selectionResultList = new ArrayList<>();
      this.settingRowEntrySet = new HashSet<>();
      this.map = new HashMap<>();
      this.enumMap2 = new EnumMap<>(Category.class);
      this.enabled = true;
      this.time3 = System.nanoTime();
      this.text = "";
      this.text3 = "";
      this.value18 = Float.NaN;
      this.text4 = "";
      this.value21 = 1.0F;
      this.value22 = 1.0F;
      this.category2 = category;
      this.animation8 = new CategoryAnimation(0.0F, TEXT_19, EasingCurves.doubleTransform6);
      this.eventListener = this::renders;
      this.enumMap2.putAll(enumMap);

      for (Module var2 : DimasikClient.getDimasikClient().getClientManagerRegistry().getManager()) {
         this.moduleComponentList.add(new ModuleComponent(var2, this));
      }

      DimasikClient.getDimasikClient().getEventBus().registerListener(this);
   }

   public void tick() {
      this.updateCoordinates();
      this.animation.update(this.enabled);

      for (ModuleComponent var2 : this.moduleComponentList) {
         var2.update();
      }

      if (this.entityEspPreviewPanel.isActive()) {
         this.entityEspPreviewPanel.update();
      }

      if (this.category2 == Category.THEMES) {
         this.manager.closePickers();
      }

      for (BindButton var4 : this.bindButtonList) {
         var4.update();
      }

      if (!this.enabled && this.animation.getValue6() < TEXT_335) {
         this.enabled = true;
         super.onClose();
      }
   }

   private float categoryButtonWidth() {
      return this.getSidebarWidth() - TEXT_85;
   }

   public void renderBackdrop(int var1, int var2, float var3) {
      ClickGui var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClickGui();
      if (var4.isShaderEnabled() && ClickGuiConfig.getCount() == 2) {
         this.clickGuiBackground
            .renderBackground(
               var1 * mc.getWindow().getGuiScale(),
               var2 * mc.getWindow().getGuiScale(),
               var3,
               ThemeManager.getThemeColor2(ThemeColor.MAIN),
               ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO)
            );
      }
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   public void openEntityEsp1Editor(EntityEspModule var1) {
      this.clearFocusedModule();
      this.closeSearch();
      ClientSounds.playSound(ClientSounds.ClientSoundEntry.EDITOR);
      this.entityEspPreviewPanel.openPreview(var1);
   }

   public float getSidebarWidth() {
      return this.cameraAnimator.getValue3();
   }

   public boolean intersectsModuleViewport(float var1, float var2, float var3, float var4) {
      float var5 = this.getModuleViewportX();
      float var6 = this.getModuleViewportY();
      float var7 = var5 + this.getModuleViewportWidth();
      float var8 = var6 + this.getModuleViewportHeight();
      return var1 + var3 > var5 && var1 < var7 && var2 + var4 > var6 && var2 < var8;
   }

   private boolean isFavoritesButtonHovered(float var1, float var2) {
      return this.category2 != Category.COSMETICS && WorldToScreen.isPointInRect(var1, var2, this.favoritesButtonX(), this.value5 + TEXT_367, TEXT_368, TEXT_369);
   }

   private void renderCurrentSearchResults(float var1, float var2, float var3, float var4, float var5, boolean var6) {
      float var7 = Math.clamp(this.animation4.getValue(), 0.0F, 1.0F);
      float var8 = var5 * var5 * (TEXT_273 - 2.0F * var5);
      if (this.searchResultRowList.isEmpty()) {
         float var28 = var4 * var7 * (var6 ? var8 : 1.0F);
         if (!(var28 <= TEXT_274)) {
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               Translator.translate(NONE_NE_NAYDENO2),
               var1 + TEXT_275 + (var6 ? TEXT_276 * (1.0F - var8) : 0.0F),
               var3 + TEXT_277 + (1.0F - var7) * TEXT_278,
               12,
               ColorHelper.withAlpha(
                  ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT),
                  ThemeManager.getAlpha(ThemeColor.DEACTIVE_TEXT) / TEXT_279 * var28
               )
            );
         }
      } else {
         float var9 = Math.clamp((var5 - TEXT_280) / TEXT_281, 0.0F, 1.0F);
         var9 = var9 * var9 * (TEXT_282 - 2.0F * var9);
         int var10 = Math.max(0, (int)(this.value15 / TEXT_283));
         int var11 = Math.min(this.searchResultRowList.size(), var10 + 7 + 2);
         int var12 = 0;

         for (int var13 = var10; var13 < var11; var13++) {
            ClickGuiScreen.SearchResultRow var14 = this.searchResultRowList.get(var13);
            ClickGuiScreen.SettingRowEntry var15 = this.searchKey(var14);
            boolean var16 = this.settingRowEntrySet.contains(var15);
            float var17 = 1.0F;
            float var18 = 0.0F;
            if (var16 && var6) {
               float var19 = Math.min(TEXT_284, var12++ * TEXT_285);
               float var20 = Math.clamp((var5 - var19) / Math.max(TEXT_286, 1.0F - var19), 0.0F, 1.0F);
               float var21 = var20 * var20 * (TEXT_287 - 2.0F * var20);
               var17 = var21;
               var18 = TEXT_288 * (1.0F - var21);
            }

            Integer var29 = this.map.get(var15);
            float var30 = var29 == null ? var13 : var29.intValue() + (var13 - var29) * var9;
            float var31 = var3 + var30 * TEXT_289 - this.value15;
            if (!(var31 + TEXT_290 < var3) && !(var31 > var3 + TEXT_291)) {
               float var22 = Math.min(TEXT_292, (var13 - var10) * TEXT_293);
               float var23 = Math.clamp((var7 - var22) / Math.max(TEXT_294, 1.0F - var22), 0.0F, 1.0F);
               float var24 = var4 * var17 * (float)EasingCurves.doubleTransform6.apply(var23);
               float var25 = var1 + TEXT_295 + var18 + (1.0F - var7) * TEXT_296;
               boolean var26 = (!var6 || var5 > TEXT_297)
                  && WorldToScreen.isPointInRect(this.value8, this.value9, var25, var31 + 2.0F, var2 - TEXT_298, TEXT_299);
               this.drawSearchResultRow(var14, var25, var31, var2, var24, var26);
            }
         }
      }
   }

   public float getModuleViewportHeight() {
      return this.value7 - TEXT_337;
   }

   public void resetGuiScroll() {
      this.value10 = 0.0F;
      this.value11 = 0.0F;
      this.enumMap2.put(this.category2, 0.0F);
      this.enabled3 = false;
   }

   private float getScrollbarOverflow() {
      return Math.max(0.0F, this.value13 - this.getModuleViewportHeight());
   }

   private void renderBreadcrumb() {
      float var1 = this.value5 + TEXT_108;
      int var2 = ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
      int var3 = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      int var4 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      RenderContext.drawText(Fonts.getIconFontPacket(), P, this.value4 + this.getSidebarWidth() + TEXT_109, var1 - 2.0F, 15, var2);
      RenderContext.drawText(Fonts.getMediumFontPacket(), CLIENT, this.value4 + this.getSidebarWidth() + TEXT_110, var1, 13, var2);
      float var5 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), CLIENT2, 13);
      float var6 = this.value4 + this.getSidebarWidth() + TEXT_111 + var5;
      RenderContext.drawText(Fonts.getMediumFontPacket(), TEXT_112, var6, var1, 13, var2);
      String var7 = this.enabled8 ? Translator.translateOrFallback(IZBRANNOE, FAVORITES) : this.category2.getName();
      String var8 = this.enabled8 ? TEXT_113 : this.category2.getIcon();
      RenderContext.drawText(Fonts.getIconFontPacket(), var8, var6 + TEXT_114, var1, 13, var4);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var7, var6 + TEXT_115, var1, 13, var3);
   }

   private float getModuleEntrancePhase(int var1) {
      double var2 = (System.nanoTime() - this.time3) / amount6 - var1 * TEXT_364;
      return (float)Math.clamp(var2 / TEXT_365, 0.0, 1.0);
   }

   private void beginScrollbarDragging(float var1) {
      float var2 = this.getScrollbarOverflow();
      if (var2 <= 0.0F) {
         this.enabled3 = false;
      } else {
         float var3 = this.getScrollbarThumbHeight();
         float var4 = this.getModuleViewportHeight() - var3;
         float var5 = -this.value10 / var2;
         float var6 = this.value5 + TEXT_355 + var4 * var5;
         this.value14 = var1 >= var6 && var1 <= var6 + var3 ? var1 - var6 : var3 / 2.0F;
         this.enabled3 = true;
         this.updateScrollbar(var1);
      }
   }

   private boolean isScrollbarHovered(float var1, float var2) {
      return WorldToScreen.isPointInRect(var1, var2, this.value4 + this.value6 - TEXT_352, this.value5 + TEXT_353, TEXT_354, this.getModuleViewportHeight());
   }

   private int getSearchResultIndex(float var1) {
      float var2 = this.getSearchPanelY() + TEXT_323;
      float var3 = var1 - var2 + this.value15;
      return var3 < 0.0F ? -1 : (int)(var3 / TEXT_324);
   }

   public void clearFocus() {
   }

   private float searchX() {
      return this.value4 + this.value6 - TEXT_86 - this.getSearchWidth();
   }

   private void renderSearchOverlayTopmost() {
      float var1 = Math.clamp(this.animation3.getValue(), 0.0F, 1.0F);
      if (this.enabled7 && !(var1 <= TEXT_218)) {
         float var2 = this.value4;
         float var3 = this.value5;
         float var4 = RenderContext.getValue();
         this.value4 = this.value19;
         this.value5 = this.value20;
         WorldToScreen.renderQuad(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, this.value21);
         RenderContext.setValue(TEXT_219 * this.value22);
         this.renderSearchDropdown(var1);
         RenderContext.setValue(var4);
         WorldToScreen.project(this.value4 - this.guiLeftInset(), this.value5, this.totalGuiWidth(), this.value7, this.value21);
         this.value4 = var2;
         this.value5 = var3;
      }
   }

   private void saveCategoryScroll() {
      this.enumMap2.put(this.category2, this.value11);
      enumMap.put(this.category2, this.value11);
      category = this.category2 == Category.COSMETICS ? Category.COMBAT : this.category2;
   }

   public boolean areSettingsPinned() {
      return ClickGuiConfig.getClickGuiLayoutMode().getEnabled2();
   }

   private void updateCoordinates() {
      this.subscriptionPanel.update();
      boolean var1 = this.isExpandedLayout();
      float var2 = this.isSidebarCompact() ? TEXT_338 : (this.category2 == Category.COSMETICS ? TEXT_339 : TEXT_340);
      this.cameraAnimator.animate(var1 ? TEXT_341 : TEXT_342, var1 ? TEXT_343 : TEXT_344, var2);
      this.value6 = this.cameraAnimator.getValue();
      this.value7 = this.cameraAnimator.getValue2();
      this.value4 = mc.getWindow().getScreenWidth() / 2.0F - this.totalGuiWidth() / 2.0F + this.guiLeftInset();
      this.value5 = mc.getWindow().getScreenHeight() / 2.0F - this.value7 / 2.0F;
   }

   private float categoryButtonY(Category var1) {
      return this.value5 + switch (var1) {
         case COMBAT -> TEXT_357;
         case MOVEMENT -> TEXT_358;
         case RENDER -> TEXT_359;
         case MISC -> TEXT_360;
         case AUTOBUY -> TEXT_361;
         case COSMETICS -> TEXT_362;
         case THEMES -> TEXT_363;
      };
   }

   public boolean isSidebarCompact() {
      return ClickGuiConfig.getClickGuiLayoutMode().getEnabled() && !this.entityEspPreviewPanel.isActive();
   }

   public float getModuleViewportX() {
      return this.value4 + this.getSidebarWidth() + 2.0F;
   }

   private float getScrollbarThumbHeight() {
      return Math.max(TEXT_351, this.getModuleViewportHeight() * this.getModuleViewportHeight() / Math.max(1.0F, this.value13));
   }

   private void selectCategory(Category var1) {
      if (this.category2 != var1) {
         ClientSounds.playEntry(ClientSounds.ClientSoundEntry.TAB, (float)var1.ordinal() / Math.max(1, Category.values().length - 1));
         this.saveCategoryScroll();
         this.category2 = var1;
         this.enabled8 = false;
         category = var1 == Category.COSMETICS ? Category.COMBAT : var1;
         this.updateCoordinates();
         this.restoreCategoryScroll();
         this.time3 = System.nanoTime();
         this.enabled3 = false;
         this.clearFocusedModule();
         if (var1 == Category.THEMES) {
            this.manager.reset();
         }
      }
   }

   @Generated
   public GuiGraphicsExtractor getFrameContext() {
      return this.graphics;
   }

   private record SelectionResult(ClickGuiScreen.SearchResultRow result, int index) {
   }

   private record SettingRowEntry(ModuleComponent component, Setting<?> setting) {
   }

   private record SearchResultRow(ModuleComponent component, Setting<?> setting, int score) {
   }
}
