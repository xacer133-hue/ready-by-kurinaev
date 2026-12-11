package dev.dimasik.client.ui.screen;

import dev.dimasik.client.module.misc.InventorySort;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.SortPresetManager;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.OutgoingPacket;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector2f;

public final class Screen_10 extends Screen {
   private static final float TEXT_1 = 940.0F;
   private static final float TEXT_2 = 654.0F;
   private static final float TEXT_3 = 64.0F;
   private static final float TEXT_4 = 38.0F;
   private static final float TEXT_5 = 43.0F;
   private static final float TEXT_6 = 38.0F;
   private static final float TEXT_7 = 244.0F;
   private static final float TEXT_8 = 396.0F;
   private static final float TEXT_9 = 476.0F;
   private static final float TEXT_10 = 154.0F;
   private static final float TEXT_11 = 64.0F;
   private static final float TEXT_12 = 70.0F;
   private static final int TEXT_13 = 6;
   private static final int TEXT_14 = 4;
   private static final float TEXT_15 = 414.0F;
   private static final float TEXT_16 = 274.0F;
   private static final int TEXT_17 = -986118;
   private static final int TEXT_18 = -6576196;
   private static final int TEXT_19 = -13616564;
   private static final int[] counts = new int[]{39, 38, 37, 36, 40};
   private static final String[] texts = new String[]{Screen_10.GOLOVA2, Screen_10.KORPUS2, Screen_10.NOGI2, Screen_10.STUPNI2, Screen_10.LEVAYA_RUKA2};
   private final InventorySort inventorySort;
   private final CategoryAnimation animation;
   private List<InventorySort.InventorySortEntry> inventorySortEntryList;
   private List<InventorySort.InventorySortEntry> inventorySortEntryList2;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private int count;
   private int count2;
   private String text;
   private String text2;
   private boolean enabled;
   private int count3;
   private float value6;
   private Screen_10.ConfigEditAction configEditAction;
   private String text3;
   private String text4;
   private int count4;
   private int count5;
   private String text5;
   private boolean enabled2;
   private boolean enabled3;
   private int count6;
   private InventorySort.InventorySortEntry inventorySortEntry;
   private InventorySort.SortEntry sortEntry;
   private float value7;
   private float value8;
   private boolean enabled4;
   private static final String INVENTORYSORT = "InventorySort";
   private static final float TEXT_20 = 7.0F;
   private static final float TEXT_21 = 0.1F;
   private static final float TEXT_22 = 32.0F;
   private static final float TEXT_23 = 940.0F;
   private static final float TEXT_24 = 32.0F;
   private static final float TEXT_25 = 654.0F;
   private static final float TEXT_26 = 940.0F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 654.0F;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 255.0F;
   private static final int TEXT_31 = -16777216;
   private static final int TEXT_32 = -5453057;
   private static final float TEXT_33 = 0.35F;
   private static final float TEXT_34 = 0.2F;
   private static final int TEXT_35 = 1711671568;
   private static final float TEXT_36 = 940.0F;
   private static final float TEXT_37 = 654.0F;
   private static final float TEXT_38 = 28.0F;
   private static final int TEXT_39 = -1207959552;
   private static final float TEXT_40 = 940.0F;
   private static final float TEXT_41 = 654.0F;
   private static final float TEXT_42 = 18.0F;
   private static final float TEXT_43 = 20.0F;
   private static final float TEXT_44 = 940.0F;
   private static final float TEXT_45 = 654.0F;
   private static final float TEXT_46 = 20.0F;
   private static final int TEXT_47 = -233629403;
   private static final float TEXT_48 = 940.0F;
   private static final float TEXT_49 = 654.0F;
   private static final float TEXT_50 = 20.0F;
   private static final int TEXT_51 = -12958376;
   private static final float TEXT_52 = -1.0F;
   private static final float TEXT_53 = -1.0F;
   private static final float TEXT_54 = 64.0F;
   private static final float TEXT_55 = 64.0F;
   private static final float TEXT_56 = 24.0F;
   private static final float TEXT_57 = 24.0F;
   private static final float TEXT_58 = 40.0F;
   private static final float TEXT_59 = 40.0F;
   private static final float TEXT_60 = 12.0F;
   private static final float TEXT_61 = 5.0F;
   private static final float TEXT_62 = 5.0F;
   private static final float TEXT_63 = 1.5F;
   private static final String INVENTORYSORT2 = "InventorySort";
   private static final float TEXT_64 = 78.0F;
   private static final float TEXT_65 = 23.0F;
   private static final int TEXT_66 = -986118;
   private static final String TVOY_INVENTORY_TVOY = "Твой инвентарь. Твой порядок.";
   private static final float TEXT_67 = 79.0F;
   private static final float TEXT_68 = 52.0F;
   private static final int TEXT_69 = -6576196;
   private static final float TEXT_70 = 432.0F;
   private static final float TEXT_71 = 26.0F;
   private static final float TEXT_72 = 256.0F;
   private static final float TEXT_73 = 38.0F;
   private static final float TEXT_74 = 11.0F;
   private static final int TEXT_75 = -15788252;
   private static final float TEXT_76 = 436.0F;
   private static final float TEXT_77 = 126.0F;
   private static final float TEXT_78 = 566.0F;
   private static final float TEXT_79 = 118.0F;
   private static final float TEXT_80 = 706.0F;
   private static final float TEXT_81 = 30.0F;
   private static final float TEXT_82 = 142.0F;
   private static final float TEXT_83 = 28.0F;
   private static final float TEXT_84 = 14.0F;
   private static final int TEXT_85 = -14537667;
   private static final String TEXT_86 = " / 41 слотов";
   private static final float TEXT_87 = 706.0F;
   private static final float TEXT_88 = 38.0F;
   private static final float TEXT_89 = 142.0F;
   private static final int TEXT_90 = -6576196;
   private static final float TEXT_91 = 868.0F;
   private static final float TEXT_92 = 26.0F;
   private static final float TEXT_93 = 44.0F;
   private static final float TEXT_94 = 36.0F;
   private static final String TEXT_95 = "×";
   private static final float TEXT_96 = 24.0F;
   private static final float TEXT_97 = 84.0F;
   private static final float TEXT_98 = 892.0F;
   private static final int TEXT_99 = -13616564;
   private static final float TEXT_100 = 24.0F;
   private static final float TEXT_101 = 102.0F;
   private static final float TEXT_102 = 414.0F;
   private static final float TEXT_103 = 394.0F;
   private static final float TEXT_104 = 14.0F;
   private static final int TEXT_105 = -15130321;
   private static final String TEXT_106 = "01";
   private static final String RASKLADKA = "Раскладка";
   private static final float TEXT_107 = 38.0F;
   private static final float TEXT_108 = 114.0F;
   private static final String EKIPIROVKA = "ЭКИПИРОВКА";
   private static final float TEXT_109 = 38.0F;
   private static final float TEXT_110 = 145.0F;
   private static final int TEXT_111 = -6576196;
   private static final float TEXT_112 = 166.0F;
   private static final float TEXT_113 = 5.0F;
   private static final float TEXT_114 = 209.0F;
   private static final float TEXT_115 = 48.0F;
   private static final int TEXT_116 = -6576196;
   private static final String INVENTORY = "ИНВЕНТАРЬ";
   private static final float TEXT_117 = 38.0F;
   private static final float TEXT_118 = 227.0F;
   private static final int TEXT_119 = -6576196;
   private static final float TEXT_120 = 38.0F;
   private static final float TEXT_121 = 43.0F;
   private static final float TEXT_122 = 244.0F;
   private static final float TEXT_123 = 43.0F;
   private static final String BYSTRYY_DOSTUP = "БЫСТРЫЙ ДОСТУП";
   private static final float TEXT_124 = 38.0F;
   private static final float TEXT_125 = 376.0F;
   private static final int TEXT_126 = -6576196;
   private static final float TEXT_127 = 38.0F;
   private static final float TEXT_128 = 43.0F;
   private static final float TEXT_129 = 396.0F;
   private static final float TEXT_130 = 38.0F;
   private static final float TEXT_131 = 43.0F;
   private static final float TEXT_132 = 439.0F;
   private static final float TEXT_133 = 38.0F;
   private static final int TEXT_134 = -6576196;
   private static final String ZAZHMI_LMB_I = "Зажми ЛКМ и перетащи предмет в нужный слот";
   private static final float TEXT_135 = 38.0F;
   private static final float TEXT_136 = 458.0F;
   private static final int TEXT_137 = -6576196;
   private static final String RMB_DEL_OCHISTIT = "ПКМ / Del  очистить   ·   Ctrl+Z  отменить";
   private static final float TEXT_138 = 38.0F;
   private static final float TEXT_139 = 477.0F;
   private static final int TEXT_140 = -6576196;
   private static final float TEXT_141 = 30.0F;
   private static final float TEXT_142 = 30.0F;
   private static final float TEXT_143 = 30.0F;
   private static final float TEXT_144 = 30.0F;
   private static final float TEXT_145 = 8.0F;
   private static final int TEXT_146 = -14076085;
   private static final float TEXT_147 = 39.0F;
   private static final int TEXT_148 = -6576196;
   private static final float TEXT_149 = 24.0F;
   private static final float TEXT_150 = 100.0F;
   private static final float TEXT_151 = 282.0F;
   private static final float TEXT_152 = 36.0F;
   private static final float TEXT_153 = 226.0F;
   private static final float TEXT_154 = 38.0F;
   private static final float TEXT_155 = 111.0F;
   private static final int TEXT_156 = -986118;
   private static final String TEXT_157 = "−";
   private static final String TEXT_158 = "+";
   private static final float TEXT_159 = 281.0F;
   private static final float TEXT_160 = 111.0F;
   private static final float TEXT_161 = 320.0F;
   private static final float TEXT_162 = 100.0F;
   private static final float TEXT_163 = 176.0F;
   private static final float TEXT_164 = 36.0F;
   private static final String SOKHRANIT_KAK = "Сохранить как…";
   private static final float TEXT_165 = 508.0F;
   private static final float TEXT_166 = 100.0F;
   private static final float TEXT_167 = 146.0F;
   private static final float TEXT_168 = 36.0F;
   private static final String PEREIMENOVAT = "Переименовать";
   private static final float TEXT_169 = 666.0F;
   private static final float TEXT_170 = 100.0F;
   private static final float TEXT_171 = 94.0F;
   private static final float TEXT_172 = 36.0F;
   private static final String UDALIT = "Удалить";
   private static final float TEXT_173 = 796.0F;
   private static final float TEXT_174 = 114.0F;
   private static final float TEXT_175 = 6.0F;
   private static final float TEXT_176 = 6.0F;
   private static final float TEXT_177 = 3.0F;
   private static final int TEXT_178 = -7944026;
   private static final String SOKHRANENO = "Сохранено";
   private static final float TEXT_179 = 812.0F;
   private static final float TEXT_180 = 111.0F;
   private static final int TEXT_181 = -7944026;
   private static final float TEXT_182 = 780.0F;
   private static final float TEXT_183 = 100.0F;
   private static final float TEXT_184 = 136.0F;
   private static final float TEXT_185 = 36.0F;
   private static final String POVTORIT_ZAPIS = "Повторить запись";
   private static final String IZMENENIYA_VYBRANNOGO_PRESETA = "Изменения выбранного пресета сохраняются автоматически";
   private static final String NE_UDALOS_SOKHRANIT = "Не удалось сохранить на диск. Нажми «Повторить запись».";
   private static final float TEXT_186 = 38.0F;
   private static final float TEXT_187 = 143.0F;
   private static final int TEXT_188 = -6576196;
   private static final float TEXT_189 = 24.0F;
   private static final float TEXT_190 = 140.0F;
   private static final float TEXT_191 = 282.0F;
   private static final float TEXT_192 = 12.0F;
   private static final int TEXT_193 = -15788252;
   private static final float TEXT_194 = 24.0F;
   private static final float TEXT_195 = 140.0F;
   private static final float TEXT_196 = 282.0F;
   private static final float TEXT_197 = 12.0F;
   private static final int TEXT_198 = -11312518;
   private static final float TEXT_199 = 30.0F;
   private static final float TEXT_200 = 270.0F;
   private static final float TEXT_201 = 32.0F;
   private static final float TEXT_202 = 30.0F;
   private static final float TEXT_203 = 270.0F;
   private static final float TEXT_204 = 32.0F;
   private static final float TEXT_205 = 8.0F;
   private static final int TEXT_206 = -14076085;
   private static final float TEXT_207 = 232.0F;
   private static final float TEXT_208 = 42.0F;
   private static final float TEXT_209 = 10.0F;
   private static final int TEXT_210 = -986118;
   private static final float TEXT_211 = 281.0F;
   private static final float TEXT_212 = 14.0F;
   private static final float TEXT_213 = 5.0F;
   private static final float TEXT_214 = 5.0F;
   private static final float TEXT_215 = 2.5F;
   private static final float TEXT_216 = 302.0F;
   private static final float TEXT_217 = 148.0F;
   private static final float TEXT_218 = 214.0F;
   private static final float TEXT_219 = 940.0F;
   private static final float TEXT_220 = 654.0F;
   private static final float TEXT_221 = 20.0F;
   private static final int TEXT_222 = -1257697768;
   private static final float TEXT_223 = 252.0F;
   private static final float TEXT_224 = 436.0F;
   private static final float TEXT_225 = 226.0F;
   private static final float TEXT_226 = 16.0F;
   private static final int TEXT_227 = -15129806;
   private static final float TEXT_228 = 252.0F;
   private static final float TEXT_229 = 436.0F;
   private static final float TEXT_230 = 226.0F;
   private static final float TEXT_231 = 16.0F;
   private static final int TEXT_232 = -11312518;
   private static final String SOKHRANIT_RASKLADKU_KAK = "Сохранить раскладку как…";
   private static final String PEREIMENOVAT_PRESET = "Переименовать пресет";
   private static final String UDALIT_PRESET = "Удалить пресет?";
   private static final float TEXT_233 = 274.0F;
   private static final float TEXT_234 = 22.0F;
   private static final int TEXT_235 = -986118;
   private static final String NEW_PRESET_POLUCHIT = "Новый пресет получит текущую раскладку";
   private static final String NAME_32_SIMVOLOV = "Название до 32 символов";
   private static final String DRUGIE_PRESETY_OSTANUTSYA = "Другие пресеты останутся на месте";
   private static final float TEXT_236 = 274.0F;
   private static final float TEXT_237 = 54.0F;
   private static final int TEXT_238 = -6576196;
   private static final float TEXT_239 = 352.0F;
   private static final float TEXT_240 = 274.0F;
   private static final float TEXT_241 = 94.0F;
   private static final int TEXT_242 = -986118;
   private static final float TEXT_243 = 274.0F;
   private static final float TEXT_244 = 82.0F;
   private static final float TEXT_245 = 392.0F;
   private static final float TEXT_246 = 38.0F;
   private static final float TEXT_247 = 9.0F;
   private static final int TEXT_248 = -15853788;
   private static final float TEXT_249 = 274.0F;
   private static final float TEXT_250 = 82.0F;
   private static final float TEXT_251 = 392.0F;
   private static final float TEXT_252 = 38.0F;
   private static final float TEXT_253 = 9.0F;
   private static final float TEXT_254 = 362.0F;
   private static final float TEXT_255 = 284.0F;
   private static final float TEXT_256 = 84.0F;
   private static final float TEXT_257 = 372.0F;
   private static final float TEXT_258 = 34.0F;
   private static final float TEXT_259 = 286.0F;
   private static final float TEXT_260 = 91.0F;
   private static final float TEXT_261 = 19.0F;
   private static final String NAPRIMER_BURRR = "Например, Burrr";
   private static final float TEXT_262 = 286.0F;
   private static final float TEXT_263 = 94.0F;
   private static final int TEXT_264 = -6576196;
   private static final int TEXT_265 = -986118;
   private static final long TEXT_266 = 500L;
   private static final long TEXT_267 = 2L;
   private static final float TEXT_268 = 286.0F;
   private static final float TEXT_269 = 91.0F;
   private static final float TEXT_270 = 18.0F;
   private static final float TEXT_271 = 274.0F;
   private static final float TEXT_272 = 132.0F;
   private static final float TEXT_273 = 274.0F;
   private static final float TEXT_274 = 166.0F;
   private static final float TEXT_275 = 182.0F;
   private static final float TEXT_276 = 38.0F;
   private static final String OTMENA = "Отмена";
   private static final float TEXT_277 = 468.0F;
   private static final float TEXT_278 = 166.0F;
   private static final float TEXT_279 = 198.0F;
   private static final float TEXT_280 = 38.0F;
   private static final String UDALIT2 = "Удалить";
   private static final String SOKHRANIT = "Сохранить";
   private static final float TEXT_281 = 38.0F;
   private static final float TEXT_282 = 38.0F;
   private static final float TEXT_283 = 38.0F;
   private static final float TEXT_284 = 38.0F;
   private static final float TEXT_285 = 9.0F;
   private static final int TEXT_286 = -13615791;
   private static final int TEXT_287 = -15656667;
   private static final float TEXT_288 = 38.0F;
   private static final float TEXT_289 = 38.0F;
   private static final float TEXT_290 = 9.0F;
   private static final int TEXT_291 = -10390643;
   private static final int TEXT_292 = -13616564;
   private static final float TEXT_293 = 38.0F;
   private static final float TEXT_294 = 38.0F;
   private static final float TEXT_295 = 9.0F;
   private static final int TEXT_296 = -7944026;
   private static final float TEXT_297 = 6.0F;
   private static final float TEXT_298 = 5.0F;
   private static final float TEXT_299 = 26.0F;
   private static final float TEXT_300 = 6.0F;
   private static final float TEXT_301 = 38.0F;
   private static final float TEXT_302 = 38.0F;
   private static final float TEXT_303 = 14.0F;
   private static final float TEXT_304 = 12.0F;
   private static final float TEXT_305 = 4.0F;
   private static final int TEXT_306 = -267578336;
   private static final float TEXT_307 = 38.0F;
   private static final float TEXT_308 = 38.0F;
   private static final float TEXT_309 = 13.0F;
   private static final int TEXT_310 = -986118;
   private static final String TEXT_311 = "+";
   private static final String TEXT_312 = "·";
   private static final float TEXT_313 = 11.0F;
   private static final float TEXT_314 = 38.0F;
   private static final int TEXT_315 = -12430998;
   private static final float TEXT_316 = 36.0F;
   private static final float TEXT_317 = 36.0F;
   private static final float TEXT_318 = 8.0F;
   private static final int TEXT_319 = -1609492187;
   private static final String PERETASCHI_SYUDA_ITEM = "Перетащи сюда предмет или выбери справа";
   private static final String LMB_PERETASCHIT_KOLESO = "ЛКМ: перетащить  ·  Колесо: количество";
   private static final float TEXT_320 = 458.0F;
   private static final float TEXT_321 = 102.0F;
   private static final float TEXT_322 = 458.0F;
   private static final float TEXT_323 = 334.0F;
   private static final float TEXT_324 = 14.0F;
   private static final int TEXT_325 = -15130321;
   private static final String TEXT_326 = "02";
   private static final String ITEMS = "Предметы";
   private static final float TEXT_327 = 476.0F;
   private static final float TEXT_328 = 114.0F;
   private static final float TEXT_329 = 678.0F;
   private static final float TEXT_330 = 111.0F;
   private static final float TEXT_331 = 216.0F;
   private static final float TEXT_332 = 28.0F;
   private static final float TEXT_333 = 8.0F;
   private static final int TEXT_334 = -15722203;
   private static final float TEXT_335 = 678.0F;
   private static final float TEXT_336 = 111.0F;
   private static final float TEXT_337 = 216.0F;
   private static final float TEXT_338 = 28.0F;
   private static final float TEXT_339 = 8.0F;
   private static final int TEXT_340 = -13616564;
   private static final float TEXT_341 = 686.0F;
   private static final float TEXT_342 = 116.0F;
   private static final float TEXT_343 = 174.0F;
   private static final float TEXT_344 = 17.0F;
   private static final String SEARCH_PREDMETOV = "Поиск предметов…";
   private static final float TEXT_345 = 174.0F;
   private static final float TEXT_346 = 687.0F;
   private static final float TEXT_347 = 120.0F;
   private static final int TEXT_348 = -6576196;
   private static final int TEXT_349 = -986118;
   private static final String TEXT_350 = "×";
   private static final float TEXT_351 = 875.0F;
   private static final float TEXT_352 = 118.0F;
   private static final int TEXT_353 = -6576196;
   private static final float TEXT_354 = 476.0F;
   private static final float TEXT_355 = 154.0F;
   private static final float TEXT_356 = 414.0F;
   private static final float TEXT_357 = 274.0F;
   private static final float TEXT_358 = 476.0F;
   private static final float TEXT_359 = 70.0F;
   private static final float TEXT_360 = 154.0F;
   private static final float TEXT_361 = 70.0F;
   private static final float TEXT_362 = 64.0F;
   private static final float TEXT_363 = 154.0F;
   private static final float TEXT_364 = 428.0F;
   private static final float TEXT_365 = 476.0F;
   private static final float TEXT_366 = 154.0F;
   private static final float TEXT_367 = 414.0F;
   private static final float TEXT_368 = 274.0F;
   private static final float TEXT_369 = 64.0F;
   private static final float TEXT_370 = 64.0F;
   private static final float TEXT_371 = 64.0F;
   private static final float TEXT_372 = 64.0F;
   private static final float TEXT_373 = 10.0F;
   private static final int TEXT_374 = -13615014;
   private static final int TEXT_375 = -14537668;
   private static final float TEXT_376 = 64.0F;
   private static final float TEXT_377 = 64.0F;
   private static final float TEXT_378 = 10.0F;
   private static final float TEXT_379 = 18.0F;
   private static final float TEXT_380 = 8.0F;
   private static final float TEXT_381 = 28.0F;
   private static final String PERETASCHI_SLOT_ILI = "Перетащи в слот или нажми для выбора";
   private static final String NONE_NE_NAYDENO = "Ничего не найдено";
   private static final float TEXT_382 = 476.0F;
   private static final float TEXT_383 = 244.0F;
   private static final float TEXT_384 = 414.0F;
   private static final int TEXT_385 = -6576196;
   private static final float TEXT_386 = 75076.0F;
   private static final float TEXT_387 = 274.0F;
   private static final float TEXT_388 = 900.0F;
   private static final float TEXT_389 = 154.0F;
   private static final float TEXT_390 = 3.0F;
   private static final float TEXT_391 = 274.0F;
   private static final float TEXT_392 = 1.5F;
   private static final int TEXT_393 = -13616564;
   private static final float TEXT_394 = 900.0F;
   private static final float TEXT_395 = 154.0F;
   private static final float TEXT_396 = 274.0F;
   private static final float TEXT_397 = 3.0F;
   private static final float TEXT_398 = 1.5F;
   private static final float TEXT_399 = 58.0F;
   private static final String TEXT_400 = " ";
   private static final float TEXT_401 = 3.0F;
   private static final float TEXT_402 = 46.0F;
   private static final int TEXT_403 = -986118;
   private static final float TEXT_404 = 3.0F;
   private static final float TEXT_405 = 42.0F;
   private static final int TEXT_406 = -6576196;
   private static final float TEXT_407 = 3.0F;
   private static final float TEXT_408 = 53.0F;
   private static final int TEXT_409 = -986118;
   private static final float TEXT_410 = 458.0F;
   private static final float TEXT_411 = 446.0F;
   private static final float TEXT_412 = 458.0F;
   private static final float TEXT_413 = 50.0F;
   private static final float TEXT_414 = 12.0F;
   private static final int TEXT_415 = -14537408;
   private static final float TEXT_416 = 474.0F;
   private static final float TEXT_417 = 455.0F;
   private static final String NAZHMI_ITEM_CHTOBY = "Нажми на предмет, чтобы назначить";
   private static final float TEXT_418 = 240.0F;
   private static final float TEXT_419 = 474.0F;
   private static final float TEXT_420 = 474.0F;
   private static final int TEXT_421 = -6576196;
   private static final int TEXT_422 = -986118;
   private static final float TEXT_423 = 786.0F;
   private static final float TEXT_424 = 455.0F;
   private static final float TEXT_425 = 28.0F;
   private static final float TEXT_426 = 30.0F;
   private static final String TEXT_427 = "−";
   private static final String TEXT_428 = "—";
   private static final float TEXT_429 = 819.0F;
   private static final float TEXT_430 = 464.0F;
   private static final float TEXT_431 = 42.0F;
   private static final int TEXT_432 = -986118;
   private static final float TEXT_433 = 866.0F;
   private static final float TEXT_434 = 455.0F;
   private static final float TEXT_435 = 28.0F;
   private static final float TEXT_436 = 30.0F;
   private static final String TEXT_437 = "+";
   private static final float TEXT_438 = 24.0F;
   private static final float TEXT_439 = 512.0F;
   private static final float TEXT_440 = 892.0F;
   private static final int TEXT_441 = -13616564;
   private static final float TEXT_442 = 24.0F;
   private static final float TEXT_443 = 530.0F;
   private static final float TEXT_444 = 204.0F;
   private static final float TEXT_445 = 38.0F;
   private static final String VZYAT_TEKUSCHIY_INVENTORY = "Взять текущий инвентарь";
   private static final float TEXT_446 = 238.0F;
   private static final float TEXT_447 = 530.0F;
   private static final float TEXT_448 = 100.0F;
   private static final float TEXT_449 = 38.0F;
   private static final String OCHISTIT = "Очистить";
   private static final float TEXT_450 = 350.0F;
   private static final float TEXT_451 = 530.0F;
   private static final float TEXT_452 = 174.0F;
   private static final float TEXT_453 = 38.0F;
   private static final String OTMENIT_CTRL_Z = "Отменить · Ctrl+Z";
   private static final String KOLESO_KOL_VO = "Колесо: кол-во";
   private static final float TEXT_454 = 544.0F;
   private static final float TEXT_455 = 543.0F;
   private static final int TEXT_456 = -6576196;
   private static final float TEXT_457 = 704.0F;
   private static final float TEXT_458 = 528.0F;
   private static final float TEXT_459 = 212.0F;
   private static final float TEXT_460 = 42.0F;
   private static final String PRIMENIT_RASKLADKU = "Применить раскладку";
   private static final float TEXT_461 = 24.0F;
   private static final float TEXT_462 = 24.0F;
   private static final float TEXT_463 = 7.0F;
   private static final float TEXT_464 = 6.0F;
   private static final float TEXT_465 = 24.0F;
   private static final float TEXT_466 = 34.0F;
   private static final float TEXT_467 = 4.0F;
   private static final int TEXT_468 = -986118;
   private static final float TEXT_469 = 0.18F;
   private static final int TEXT_470 = -13286050;
   private static final int TEXT_471 = -14471874;
   private static final float TEXT_472 = 10.0F;
   private static final float TEXT_473 = 10.0F;
   private static final int TEXT_474 = -13616564;
   private static final float TEXT_475 = 12.0F;
   private static final float TEXT_476 = 0.5F;
   private static final int TEXT_477 = -9931123;
   private static final int TEXT_478 = -15722203;
   private static final int TEXT_479 = -986118;
   private static final float TEXT_480 = 300.0F;
   private static final float TEXT_481 = 300.0F;
   private static final float TEXT_482 = 24.0F;
   private static final float TEXT_483 = 14.0F;
   private static final float TEXT_484 = 8.0F;
   private static final float TEXT_485 = 940.0F;
   private static final float TEXT_486 = 8.0F;
   private static final float TEXT_487 = 18.0F;
   private static final float TEXT_488 = 8.0F;
   private static final float TEXT_489 = 600.0F;
   private static final float TEXT_490 = 46.0F;
   private static final float TEXT_491 = 10.0F;
   private static final int TEXT_492 = -15985888;
   private static final float TEXT_493 = 46.0F;
   private static final float TEXT_494 = 10.0F;
   private static final int TEXT_495 = -11312518;
   private static final float TEXT_496 = 12.0F;
   private static final float TEXT_497 = 8.0F;
   private static final int TEXT_498 = -986118;
   private static final float TEXT_499 = 12.0F;
   private static final float TEXT_500 = 27.0F;
   private static final int TEXT_501 = -6576196;
   private static final float TEXT_502 = 214.0F;
   private static final float TEXT_503 = 274.0F;
   private static final float TEXT_504 = 166.0F;
   private static final float TEXT_505 = 182.0F;
   private static final float TEXT_506 = 38.0F;
   private static final float TEXT_507 = 468.0F;
   private static final float TEXT_508 = 166.0F;
   private static final float TEXT_509 = 198.0F;
   private static final float TEXT_510 = 38.0F;
   private static final float TEXT_511 = 274.0F;
   private static final float TEXT_512 = 82.0F;
   private static final float TEXT_513 = 392.0F;
   private static final float TEXT_514 = 38.0F;
   private static final float TEXT_515 = 30.0F;
   private static final float TEXT_516 = 146.0F;
   private static final float TEXT_517 = 270.0F;
   private static final float TEXT_518 = 146.0F;
   private static final float TEXT_519 = 34.0F;
   private static final float TEXT_520 = 868.0F;
   private static final float TEXT_521 = 26.0F;
   private static final float TEXT_522 = 44.0F;
   private static final float TEXT_523 = 36.0F;
   private static final float TEXT_524 = 436.0F;
   private static final float TEXT_525 = 30.0F;
   private static final float TEXT_526 = 126.0F;
   private static final float TEXT_527 = 30.0F;
   private static final float TEXT_528 = 566.0F;
   private static final float TEXT_529 = 30.0F;
   private static final float TEXT_530 = 118.0F;
   private static final float TEXT_531 = 30.0F;
   private static final float TEXT_532 = 24.0F;
   private static final float TEXT_533 = 100.0F;
   private static final float TEXT_534 = 282.0F;
   private static final float TEXT_535 = 36.0F;
   private static final float TEXT_536 = 320.0F;
   private static final float TEXT_537 = 100.0F;
   private static final float TEXT_538 = 176.0F;
   private static final float TEXT_539 = 36.0F;
   private static final float TEXT_540 = 508.0F;
   private static final float TEXT_541 = 100.0F;
   private static final float TEXT_542 = 146.0F;
   private static final float TEXT_543 = 36.0F;
   private static final float TEXT_544 = 666.0F;
   private static final float TEXT_545 = 100.0F;
   private static final float TEXT_546 = 94.0F;
   private static final float TEXT_547 = 36.0F;
   private static final float TEXT_548 = 780.0F;
   private static final float TEXT_549 = 100.0F;
   private static final float TEXT_550 = 136.0F;
   private static final float TEXT_551 = 36.0F;
   private static final float TEXT_552 = 64.0F;
   private static final float TEXT_553 = 678.0F;
   private static final float TEXT_554 = 111.0F;
   private static final float TEXT_555 = 216.0F;
   private static final float TEXT_556 = 28.0F;
   private static final float TEXT_557 = 868.0F;
   private static final float TEXT_558 = 111.0F;
   private static final float TEXT_559 = 26.0F;
   private static final float TEXT_560 = 28.0F;
   private static final float TEXT_561 = 24.0F;
   private static final float TEXT_562 = 530.0F;
   private static final float TEXT_563 = 204.0F;
   private static final float TEXT_564 = 38.0F;
   private static final float TEXT_565 = 238.0F;
   private static final float TEXT_566 = 530.0F;
   private static final float TEXT_567 = 100.0F;
   private static final float TEXT_568 = 38.0F;
   private static final float TEXT_569 = 350.0F;
   private static final float TEXT_570 = 530.0F;
   private static final float TEXT_571 = 174.0F;
   private static final float TEXT_572 = 38.0F;
   private static final float TEXT_573 = 786.0F;
   private static final float TEXT_574 = 455.0F;
   private static final float TEXT_575 = 28.0F;
   private static final float TEXT_576 = 30.0F;
   private static final float TEXT_577 = 866.0F;
   private static final float TEXT_578 = 455.0F;
   private static final float TEXT_579 = 28.0F;
   private static final float TEXT_580 = 30.0F;
   private static final float TEXT_581 = 704.0F;
   private static final float TEXT_582 = 528.0F;
   private static final float TEXT_583 = 212.0F;
   private static final float TEXT_584 = 42.0F;
   private static final float TEXT_585 = 20.0F;
   private static final float TEXT_586 = 20.0F;
   private static final float TEXT_587 = 40.0F;
   private static final float TEXT_588 = 40.0F;
   private static final float TEXT_589 = 10.0F;
   private static final int TEXT_590 = -433967808;
   private static final float TEXT_591 = 20.0F;
   private static final float TEXT_592 = 20.0F;
   private static final float TEXT_593 = 40.0F;
   private static final float TEXT_594 = 40.0F;
   private static final float TEXT_595 = 10.0F;
   private static final float TEXT_596 = 15.0F;
   private static final float TEXT_597 = 16.0F;
   private static final float TEXT_598 = 30.0F;
   private static final float TEXT_599 = 8.0F;
   private static final float TEXT_600 = 9.0F;
   private static final int TEXT_601 = -986118;
   private static final float TEXT_602 = 64.0F;
   private static final float TEXT_603 = 16.0F;
   private static final float TEXT_604 = 64.0F;
   private static final float TEXT_605 = 16.0F;
   private static final float TEXT_606 = 64.0F;
   private static final float TEXT_607 = 476.0F;
   private static final float TEXT_608 = 154.0F;
   private static final float TEXT_609 = 414.0F;
   private static final float TEXT_610 = 274.0F;
   private static final float TEXT_611 = 70.0F;
   private static final float TEXT_612 = 166.0F;
   private static final float TEXT_613 = 38.0F;
   private static final float TEXT_614 = 38.0F;
   private static final float TEXT_615 = 38.0F;
   private static final float TEXT_616 = 43.0F;
   private static final float TEXT_617 = 244.0F;
   private static final float TEXT_618 = 43.0F;
   private static final float TEXT_619 = 38.0F;
   private static final float TEXT_620 = 38.0F;
   private static final float TEXT_621 = 38.0F;
   private static final float TEXT_622 = 43.0F;
   private static final float TEXT_623 = 396.0F;
   private static final float TEXT_624 = 38.0F;
   private static final float TEXT_625 = 38.0F;
   private static final float TEXT_626 = 476.0F;
   private static final float TEXT_627 = 154.0F;
   private static final float TEXT_628 = 414.0F;
   private static final float TEXT_629 = 274.0F;
   private static final float TEXT_630 = 476.0F;
   private static final float TEXT_631 = 70.0F;
   private static final float TEXT_632 = 154.0F;
   private static final float TEXT_633 = 70.0F;
   private static final float TEXT_634 = 64.0F;
   private static final float TEXT_635 = 64.0F;
   private static final float TEXT_636 = 70.0F;
   private static final float TEXT_637 = 6.0F;
   private static final float TEXT_638 = 274.0F;
   private static final float TEXT_639 = 382.0F;
   private static final float TEXT_640 = 38.0F;
   private static final float TEXT_641 = 57.0F;
   private static final String GOLOVA = "Голова";
   private static final String KORPUS = "Корпус";
   private static final String NOGI = "Ноги";
   private static final String STUPNI = "Ступни";
   private static final String LEVAYA_RUKA = "Левая рука";
   private static final String BYSTRYY_DOSTUP2 = "Быстрый доступ · ";
   private static final String INVENTORY2 = "Инвентарь · ";
   private static final int TEXT_642 = 16777215;
   private static final float TEXT_643 = 16.0F;
   private static final float TEXT_644 = 0.5F;
   private static final float TEXT_645 = 0.5F;
   private static final String GOLOVA2 = "Голова";
   private static final String KORPUS2 = "Корпус";
   private static final String NOGI2 = "Ноги";
   private static final String STUPNI2 = "Ступни";
   private static final String LEVAYA_RUKA2 = "Левая рука";

   public Screen_10(InventorySort var1) {
      super(Component.literal(INVENTORYSORT));
      this.animation = new CategoryAnimation(0.0F, TEXT_20, EasingCurves.doubleTransform6);
      this.inventorySortEntryList = List.of();
      this.inventorySortEntryList2 = List.of();
      this.value3 = 1.0F;
      this.configEditAction = Screen_10.ConfigEditAction.NONE;
      this.text3 = "";
      this.text4 = "";
      this.text5 = "";
      this.count6 = -1;
      this.inventorySort = var1;
   }

   private void openDialog(Screen_10.ConfigEditAction var1) {
      this.cancelDrag();
      this.enabled2 = false;
      this.enabled = false;
      this.configEditAction = var1;
      this.text4 = "";
      this.text3 = var1 == Screen_10.ConfigEditAction.RENAME ? this.inventorySort.getStatusText() : "";
      this.count4 = this.text3.length();
      this.count5 = 0;
   }

   private float getScaledX(float var1) {
      return this.value2 + (var1 + this.value6) * this.value3;
   }

   private void confirmDialog() {
      try {
         switch (this.configEditAction) {
            case CREATE:
               this.inventorySort.applyPreset2(this.text3);
               break;
            case RENAME:
               this.inventorySort.loadPreset(this.text3);
               break;
            case DELETE:
               this.inventorySort.startSort();
               break;
            default:
               return;
         }

         this.configEditAction = Screen_10.ConfigEditAction.NONE;
         this.refreshEntries();
      } catch (IllegalArgumentException var2) {
         this.text4 = var2.getMessage();
      }
   }

   public void onClose() {
      this.cancelDrag();
      super.onClose();
   }

   protected void init() {
      this.cancelDrag();
      this.refreshEntries();
      this.layout();
   }

   private static boolean hovered(Vector2f var0, float var1, float var2, float var3, float var4) {
      return var0.x >= var1 && var0.x < var1 + var3 && var0.y >= var2 && var0.y < var2 + var4;
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (var1.button() == 0 && this.sortEntry != null) {
         Vector2f var6 = this.mouse(var1.x(), var1.y());
         var6.y = var6.y - TEXT_602;
         if (var6.distanceSquared(this.value7, this.value8) >= TEXT_603) {
            this.enabled4 = true;
         }

         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   private static float equipmentX(int var0) {
      return var0 == 4 ? TEXT_639 : TEXT_640 + var0 * TEXT_641;
   }

   private Vector2f mouse(double var1, double var3) {
      Vector2f var5 = WorldToScreen.toGuiCoords(var1, var3);
      return new Vector2f((var5.x - this.value) / this.value3, (var5.y - this.value2) / this.value3);
   }

   private void button(Vector2f var1, float var2, float var3, float var4, float var5, String var6, boolean var7, boolean var8) {
      boolean var9 = var8 && hovered(var1, var2, var3, var4, var5);
      int var10 = var7 && var8 ? (var9 ? ColorHelper.mixColors(this.count2, -1, TEXT_469) : this.count2) : (var9 ? TEXT_470 : TEXT_471);
      this.rect(var2, var3, var4, var5, TEXT_472, var10);
      if (!var7) {
         this.outline(var2, var3, var4, var5, TEXT_473, var9 ? tint(this.count2, 140) : TEXT_474);
      }

      this.centered(var6, var2, var3 + (var5 - TEXT_475) * TEXT_476 - 1.0F, var4, 12, !var8 ? TEXT_477 : (var7 ? TEXT_478 : TEXT_479));
   }

   private void filterEntries() {
      String var1 = this.text5.toLowerCase(Locale.ROOT).replace('ё', 'е').strip();
      this.inventorySortEntryList = this.inventorySortEntryList2
         .stream()
         .filter(
            var1x -> var1x.label().toLowerCase(Locale.ROOT).replace('ё', 'е').contains(var1)
               || Translator.translate(var1x.label()).toLowerCase(Locale.ROOT).replace('ё', 'е').contains(var1)
         )
         .toList();
      this.value4 = this.value5 = 0.0F;
   }

   private void drawPicker(Vector2f var1) {
      this.rect(TEXT_320, TEXT_321, TEXT_322, TEXT_323, TEXT_324, TEXT_325);
      this.section(TEXT_326, Translator.translate(ITEMS), TEXT_327, TEXT_328);
      this.rect(TEXT_329, TEXT_330, TEXT_331, TEXT_332, TEXT_333, TEXT_334);
      this.outline(TEXT_335, TEXT_336, TEXT_337, TEXT_338, TEXT_339, this.enabled2 ? this.count2 : TEXT_340);
      if (this.enabled2 && this.enabled3) {
         this.rect(TEXT_341, TEXT_342, TEXT_343, TEXT_344, 2.0F, tint(this.count2, 60));
      }

      this.text(
         Fonts.getRegularFont(),
         this.text5.isEmpty() ? Translator.translate(SEARCH_PREDMETOV) : fit(this.text5, TEXT_345, 11),
         TEXT_346,
         TEXT_347,
         11,
         this.text5.isEmpty() ? TEXT_348 : TEXT_349
      );
      if (!this.text5.isEmpty()) {
         this.text(Fonts.getMediumFontPacket(), TEXT_350, TEXT_351, TEXT_352, 13, TEXT_353);
      }

      RenderContext.pushClipRect(this.getScaledValue(TEXT_354), this.getScaledX(TEXT_355), TEXT_356 * this.value3, TEXT_357 * this.value3);

      try {
         for (int var2 = 0; var2 < this.inventorySortEntryList.size(); var2++) {
            float var3 = TEXT_358 + var2 % 6 * TEXT_359;
            float var4 = TEXT_360 + var2 / 6 * TEXT_361 - this.value4;
            if (!(var4 + TEXT_362 <= TEXT_363) && !(var4 >= TEXT_364)) {
               InventorySort.InventorySortEntry var5 = this.inventorySortEntryList.get(var2);
               boolean var6 = hovered(var1, TEXT_365, TEXT_366, TEXT_367, TEXT_368) && hovered(var1, var3, var4, TEXT_369, TEXT_370);
               InventorySort.SortEntry var7 = this.inventorySort.getSortedEntries()[this.count];
               boolean var8 = var7 != null && var7.kind() == var5.kind() && var7.name().equals(var5.name());
               this.rect(var3, var4, TEXT_371, TEXT_372, TEXT_373, var6 ? TEXT_374 : (var8 ? tint(this.count2, 28) : TEXT_375));
               if (var6 || var8) {
                  this.outline(var3, var4, TEXT_376, TEXT_377, TEXT_378, var6 ? this.count2 : tint(this.count2, 110));
               }

               this.stack(var5.stack(), var3 + TEXT_379, var4 + TEXT_380, TEXT_381);
               this.drawEntryLabel(Translator.translate(var5.label()), var3, var4);
               if (var6) {
                  this.text = Translator.translate(var5.label());
                  this.text2 = Translator.translate(PERETASCHI_SLOT_ILI);
               }
            }
         }

         if (this.inventorySortEntryList.isEmpty()) {
            this.centered(Translator.translate(NONE_NE_NAYDENO), TEXT_382, TEXT_383, TEXT_384, 13, TEXT_385);
         }
      } finally {
         RenderContext.popState();
      }

      if (this.maxScroll() > 0.0F) {
         float var12 = TEXT_386 / (TEXT_387 + this.maxScroll());
         this.rect(TEXT_388, TEXT_389, TEXT_390, TEXT_391, TEXT_392, TEXT_393);
         this.rect(TEXT_394, TEXT_395 + this.value4 / this.maxScroll() * (TEXT_396 - var12), TEXT_397, var12, TEXT_398, this.count2);
      }
   }

   private void drawPresetList(Vector2f var1) {
      List var2 = this.inventorySort.getPresetNames();
      int var3 = Math.min(6, var2.size());
      this.count3 = Math.clamp(this.count3, 0, Math.max(0, var2.size() - var3));
      this.rect(TEXT_189, TEXT_190, TEXT_191, var3 * 34 + 12, TEXT_192, TEXT_193);
      this.outline(TEXT_194, TEXT_195, TEXT_196, var3 * 34 + 12, TEXT_197, TEXT_198);

      for (int var4 = 0; var4 < var3; var4++) {
         String var5 = (String)var2.get(this.count3 + var4);
         float var6 = 146 + var4 * 34;
         boolean var7 = var5.equals(this.inventorySort.getStatusText());
         if (var7 || hovered(var1, TEXT_199, var6, TEXT_200, TEXT_201)) {
            this.rect(TEXT_202, var6, TEXT_203, TEXT_204, TEXT_205, var7 ? tint(this.count2, 40) : TEXT_206);
         }

         this.text(Fonts.getMediumFontPacket(), fit(var5, TEXT_207, 12), TEXT_208, var6 + TEXT_209, 12, var7 ? this.count2 : TEXT_210);
         if (var7) {
            this.rect(TEXT_211, var6 + TEXT_212, TEXT_213, TEXT_214, TEXT_215, this.count2);
         }
      }

      if (var2.size() > var3) {
         float var8 = var3 * 34 - 4;
         float var9 = var8 * var3 / var2.size();
         this.rect(TEXT_216, TEXT_217 + (var8 - var9) * this.count3 / (var2.size() - var3), 2.0F, var9, 1.0F, this.count2);
      }
   }

   private void drawDialog(Vector2f var1) {
      float var2 = TEXT_218;
      this.rect(0.0F, 0.0F, TEXT_219, TEXT_220, TEXT_221, TEXT_222);
      this.rect(TEXT_223, var2, TEXT_224, TEXT_225, TEXT_226, TEXT_227);
      this.outline(TEXT_228, var2, TEXT_229, TEXT_230, TEXT_231, TEXT_232);

      String var3 = switch (this.configEditAction) {
         case CREATE -> Translator.translate(SOKHRANIT_RASKLADKU_KAK);
         case RENAME -> Translator.translate(PEREIMENOVAT_PRESET);
         default -> Translator.translate(UDALIT_PRESET);
      };
      this.text(Fonts.getMediumFontPacket(), var3, TEXT_233, var2 + TEXT_234, 19, TEXT_235);
      this.text(
         Fonts.getRegularFont(),
         this.configEditAction == Screen_10.ConfigEditAction.CREATE
            ? Translator.translate(NEW_PRESET_POLUCHIT)
            : (this.configEditAction == Screen_10.ConfigEditAction.RENAME ? Translator.translate(NAME_32_SIMVOLOV) : Translator.translate(DRUGIE_PRESETY_OSTANUTSYA)),
         TEXT_236,
         var2 + TEXT_237,
         12,
         TEXT_238
      );
      if (this.configEditAction == Screen_10.ConfigEditAction.DELETE) {
         this.text(Fonts.getMediumFontPacket(), fit(this.inventorySort.getStatusText(), TEXT_239, 15) + "", TEXT_240, var2 + TEXT_241, 15, TEXT_242);
      } else {
         this.rect(TEXT_243, var2 + TEXT_244, TEXT_245, TEXT_246, TEXT_247, TEXT_248);
         this.outline(TEXT_249, var2 + TEXT_250, TEXT_251, TEXT_252, TEXT_253, this.count2);
         int var4 = 0;

         while (var4 < this.count4 && textWidth(Fonts.getRegularFont(), this.text3.substring(var4, this.count4), 13) > TEXT_254) {
            var4 = this.text3.offsetByCodePoints(var4, 1);
         }

         RenderContext.pushClipRect(this.getScaledValue(TEXT_255), this.getScaledX(var2 + TEXT_256), TEXT_257 * this.value3, TEXT_258 * this.value3);

         try {
            int var5 = Math.max(var4, Math.min(this.count4, this.count5));
            int var6 = Math.max(var4, Math.max(this.count4, this.count5));
            float var7 = TEXT_259 + textWidth(Fonts.getRegularFont(), this.text3.substring(var4, var5), 13);
            if (var5 != var6) {
               this.rect(
                  var7,
                  var2 + TEXT_260,
                  textWidth(Fonts.getRegularFont(), this.text3.substring(var5, var6), 13),
                  TEXT_261,
                  2.0F,
                  tint(this.count2, 75)
               );
            }

            this.text(
               Fonts.getRegularFont(),
               this.text3.isEmpty() ? Translator.translate(NAPRIMER_BURRR) : this.text3.substring(var4),
               TEXT_262,
               var2 + TEXT_263,
               13,
               this.text3.isEmpty() ? TEXT_264 : TEXT_265
            );
            if (System.currentTimeMillis() / TEXT_266 % TEXT_267 == 0L) {
               this.rect(
                  TEXT_268 + textWidth(Fonts.getRegularFont(), this.text3.substring(var4, this.count4), 13),
                  var2 + TEXT_269,
                  1.0F,
                  TEXT_270,
                  0.0F,
                  this.count2
               );
            }
         } finally {
            RenderContext.popState();
         }
      }

      this.text(Fonts.getRegularFont(), Translator.translate(this.text4), TEXT_271, var2 + TEXT_272, 11, -20310);
      this.button(var1, TEXT_273, var2 + TEXT_274, TEXT_275, TEXT_276, Translator.translate(OTMENA), false, true);
      this.button(
         var1,
         TEXT_277,
         var2 + TEXT_278,
         TEXT_279,
         TEXT_280,
         this.configEditAction == Screen_10.ConfigEditAction.DELETE ? Translator.translate(UDALIT2) : Translator.translate(SOKHRANIT),
         true,
         true
      );
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.configEditAction != Screen_10.ConfigEditAction.NONE || this.sortEntry != null) {
         return true;
      }

      if (var7 == 0.0) {
         return false;
      }

      Vector2f var9 = this.mouse(var1, var3);
      if (this.enabled) {
         this.count3 = Math.clamp(this.count3 + (var7 < 0.0 ? 1 : -1), 0, Math.max(0, this.inventorySort.getPresetNames().size() - 6));
         return true;
      }

      var9.y = var9.y - TEXT_606;
      int var10 = this.inventorySlot(var9);
      if (var10 >= 0) {
         this.count = var10;
         this.inventorySort.adjustCount(var10, var7 > 0.0 ? 1 : -1);
      } else if (hovered(var9, TEXT_607, TEXT_608, TEXT_609, TEXT_610)) {
         this.value5 = Math.clamp(this.value5 - (float)var7 * TEXT_611, 0.0F, this.maxScroll());
      }

      return true;
   }

   private void drawEntryLabel(String var1, float var2, float var3) {
      float var4 = TEXT_399;
      if (!(textWidth(Fonts.getMediumFontPacket(), var1, 10) <= var4) && var1.contains(TEXT_400)) {
         int var5 = var1.indexOf(32);

         for (int var6 = var1.indexOf(32, var5 + 1);
            var6 >= 0 && !(textWidth(Fonts.getMediumFontPacket(), var1.substring(0, var6), 9) > var4);
            var6 = var1.indexOf(32, var6 + 1)
         ) {
            var5 = var6;
         }

         this.centered(fit(var1.substring(0, var5), var4, 9), var2 + TEXT_404, var3 + TEXT_405, var4, 9, TEXT_406);
         this.centered(fit(var1.substring(var5 + 1), var4, 9), var2 + TEXT_407, var3 + TEXT_408, var4, 9, TEXT_409);
      } else {
         this.centered(fit(var1, var4, 10), var2 + TEXT_401, var3 + TEXT_402, var4, 10, TEXT_403);
      }
   }

   private float getScaledValue(float var1) {
      return this.value + var1 * this.value3;
   }

   private void drawTooltip(Vector2f var1) {
      if (this.text != null) {
         String var2 = fit(this.text, TEXT_480, 12);
         String var3 = fit(this.text2 == null ? "" : this.text2, TEXT_481, 10);
         float var4 = Math.max(textWidth(Fonts.getMediumFontPacket(), var2, 12), textWidth(Fonts.getMediumFontPacket(), var3, 10)) + TEXT_482;
         float var5 = Math.clamp(var1.x + TEXT_483, TEXT_484, TEXT_485 - var4 - TEXT_486);
         float var6 = Math.clamp(var1.y + TEXT_487, TEXT_488, TEXT_489);
         this.rect(var5, var6, var4, TEXT_490, TEXT_491, TEXT_492);
         this.outline(var5, var6, var4, TEXT_493, TEXT_494, TEXT_495);
         this.text(Fonts.getMediumFontPacket(), var2, var5 + TEXT_496, var6 + TEXT_497, 12, TEXT_498);
         this.text(Fonts.getMediumFontPacket(), var3, var5 + TEXT_499, var6 + TEXT_500, 10, TEXT_501);
      }
   }

   private int inventorySlot(Vector2f var1) {
      for (int var2 = 0; var2 < counts.length; var2++) {
         if (hovered(var1, equipmentX(var2), TEXT_612, TEXT_613, TEXT_614)) {
            return counts[var2];
         }
      }

      for (int var3 = 0; var3 < 27; var3++) {
         if (hovered(var1, TEXT_615 + var3 % 9 * TEXT_616, TEXT_617 + var3 / 9 * TEXT_618, TEXT_619, TEXT_620)) {
            return var3 + 9;
         }
      }

      for (int var4 = 0; var4 < 9; var4++) {
         if (hovered(var1, TEXT_621 + var4 * TEXT_622, TEXT_623, TEXT_624, TEXT_625)) {
            return var4;
         }
      }

      return -1;
   }

   private boolean dialogKey(KeyEvent var1) {
      int var2 = var1.key();
      if (var2 == 256) {
         this.configEditAction = Screen_10.ConfigEditAction.NONE;
         return true;
      }

      if (var2 == 257 || var2 == 335) {
         this.confirmDialog();
         return true;
      }

      if (this.configEditAction == Screen_10.ConfigEditAction.DELETE) {
         return true;
      }

      boolean var3 = (var1.modifiers() & 2) != 0;
      boolean var4 = (var1.modifiers() & 1) != 0;
      if (var3 && var2 == 65) {
         this.count5 = 0;
         this.count4 = this.text3.length();
      } else if (var3 && var2 == 86) {
         this.insertName(this.minecraft.keyboardHandler.getClipboard());
      } else if (!var3 || var2 != 67 && var2 != 88) {
         if (var2 != 259 && var2 != 261) {
            if (var2 == 268 || var2 == 269 || var2 == 263 || var2 == 262) {
               if (var2 == 268) {
                  this.count4 = 0;
               } else if (var2 == 269) {
                  this.count4 = this.text3.length();
               } else if (!var4 && this.count4 != this.count5) {
                  this.count4 = var2 == 263 ? Math.min(this.count4, this.count5) : Math.max(this.count4, this.count5);
               } else if (var2 == 263 && this.count4 > 0) {
                  this.count4 = this.text3.offsetByCodePoints(this.count4, -1);
               } else if (var2 == 262 && this.count4 < this.text3.length()) {
                  this.count4 = this.text3.offsetByCodePoints(this.count4, 1);
               }

               if (!var4) {
                  this.count5 = this.count4;
               }
            }
         } else {
            if (this.count4 == this.count5) {
               if (var2 == 259 && this.count4 > 0) {
                  this.count5 = this.text3.offsetByCodePoints(this.count4, -1);
               }

               if (var2 == 261 && this.count4 < this.text3.length()) {
                  this.count5 = this.text3.offsetByCodePoints(this.count4, 1);
               }
            }

            this.insertName("");
         }
      } else if (this.count4 != this.count5) {
         this.minecraft.keyboardHandler.setClipboard(this.text3.substring(Math.min(this.count4, this.count5), Math.max(this.count4, this.count5)));
         if (var2 == 88) {
            this.insertName("");
         }
      }

      return true;
   }

   private static String slotName(int var0) {
      return switch (var0) {
         case 36 -> Translator.translate(STUPNI);
         case 37 -> Translator.translate(NOGI);
         case 38 -> Translator.translate(KORPUS);
         case 39 -> Translator.translate(GOLOVA);
         case 40 -> Translator.translate(LEVAYA_RUKA);
         default -> var0 < 9 ? Translator.translate(BYSTRYY_DOSTUP2) + (var0 + 1) : Translator.translate(INVENTORY2) + (var0 - 8);
      };
   }

   private void stack(ItemStack var1, float var2, float var3, float var4) {
      RenderContext.drawItem(var1, this.getScaledValue(var2), this.getScaledX(var3), var4 / TEXT_643 * this.value3, false);
   }

   private float maxScroll() {
      int var1 = (this.inventorySortEntryList.size() + 6 - 1) / 6;
      return Math.max(0.0F, var1 * TEXT_636 - TEXT_637 - TEXT_638);
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.configEditAction == Screen_10.ConfigEditAction.CREATE || this.configEditAction == Screen_10.ConfigEditAction.RENAME) {
         this.insertName(var1.codepointAsString());
         return true;
      } else if (this.configEditAction == Screen_10.ConfigEditAction.NONE && this.enabled2 && !this.enabled) {
         this.insertSearch(var1.codepointAsString());
         return true;
      } else {
         return this.configEditAction != Screen_10.ConfigEditAction.NONE || super.charTyped(var1);
      }
   }

   private static String fit(String var0, float var1, int var2) {
      if (textWidth(Fonts.getMediumFontPacket(), var0, var2) <= var1) {
         return var0;
      }

      int var3 = var0.length();

      while (var3 > 0 && textWidth(Fonts.getMediumFontPacket(), var0.substring(0, var3) + "", var2) > var1) {
         var3--;
      }

      return var0.substring(0, var3) + "";
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = this.mouse(var1.x(), var1.y());
      if (this.sortEntry != null && var1.button() != 0) {
         this.cancelDrag();
         return true;
      }

      if (this.configEditAction != Screen_10.ConfigEditAction.NONE) {
         float var8 = TEXT_502;
         if (var1.button() == 0) {
            if (hovered(var3, TEXT_503, var8 + TEXT_504, TEXT_505, TEXT_506)) {
               this.configEditAction = Screen_10.ConfigEditAction.NONE;
            } else if (hovered(var3, TEXT_507, var8 + TEXT_508, TEXT_509, TEXT_510)) {
               this.confirmDialog();
            } else if (this.configEditAction != Screen_10.ConfigEditAction.DELETE && hovered(var3, TEXT_511, var8 + TEXT_512, TEXT_513, TEXT_514)) {
               this.count4 = this.text3.length();
               this.count5 = var2 ? 0 : this.count4;
            }
         }

         return true;
      } else if (this.enabled) {
         if (var1.button() == 0 && hovered(var3, TEXT_515, TEXT_516, TEXT_517, Math.min(6, this.inventorySort.getPresetNames().size()) * 34)) {
            int var7 = this.count3 + (int)((var3.y - TEXT_518) / TEXT_519);
            this.inventorySort.applyPreset(this.inventorySort.getPresetNames().get(var7));
            this.text5 = "";
            this.refreshEntries();
         }

         this.enabled = false;
         return true;
      } else {
         if (var1.button() == 0) {
            this.cancelDrag();
            this.enabled2 = false;
            if (hovered(var3, TEXT_520, TEXT_521, TEXT_522, TEXT_523)) {
               this.onClose();
               return true;
            }

            if (hovered(var3, TEXT_524, TEXT_525, TEXT_526, TEXT_527)) {
               this.selectMode(SortPresetManager.SortPreset.REALLY_WORLD);
               return true;
            }

            if (hovered(var3, TEXT_528, TEXT_529, TEXT_530, TEXT_531)) {
               this.selectMode(SortPresetManager.SortPreset.FUNTIME);
               return true;
            }

            if (hovered(var3, TEXT_532, TEXT_533, TEXT_534, TEXT_535)) {
               this.enabled = true;
               this.count3 = Math.clamp(this.inventorySort.getPresetNames().indexOf(this.inventorySort.getStatusText()), 0, Math.max(0, this.inventorySort.getPresetNames().size() - 6));
               return true;
            }

            if (hovered(var3, TEXT_536, TEXT_537, TEXT_538, TEXT_539)) {
               this.openDialog(Screen_10.ConfigEditAction.CREATE);
               return true;
            }

            if (hovered(var3, TEXT_540, TEXT_541, TEXT_542, TEXT_543)) {
               this.openDialog(Screen_10.ConfigEditAction.RENAME);
               return true;
            }

            if (hovered(var3, TEXT_544, TEXT_545, TEXT_546, TEXT_547) && this.inventorySort.getPresetNames().size() > 1) {
               this.openDialog(Screen_10.ConfigEditAction.DELETE);
               return true;
            }

            if (hovered(var3, TEXT_548, TEXT_549, TEXT_550, TEXT_551) && !this.inventorySort.getEnabled22()) {
               this.inventorySort.refresh();
               return true;
            }
         }

         var3.y = var3.y - TEXT_552;
         if (var1.button() == 0 && hovered(var3, TEXT_553, TEXT_554, TEXT_555, TEXT_556)) {
            this.enabled2 = true;
            this.enabled3 = var2;
            if (hovered(var3, TEXT_557, TEXT_558, TEXT_559, TEXT_560)) {
               this.text5 = "";
               this.filterEntries();
            }

            return true;
         } else {
            int var4 = this.inventorySlot(var3);
            if (var4 < 0 || var1.button() != 0 && var1.button() != 1) {
               if (var1.button() != 0) {
                  return super.mouseClicked(var1, var2);
               }

               int var5 = this.pickerEntry(var3);
               if (var5 >= 0) {
                  InventorySort.InventorySortEntry var6 = this.inventorySortEntryList.get(var5);
                  this.beginDrag(var3, -1, var6, new InventorySort.SortEntry(var6.stack(), var6.name(), 1, var6.kind()));
               } else if (hovered(var3, TEXT_561, TEXT_562, TEXT_563, TEXT_564)) {
                  this.inventorySort.refreshEntries();
                  this.refreshEntries();
               } else if (hovered(var3, TEXT_565, TEXT_566, TEXT_567, TEXT_568)) {
                  this.inventorySort.clearEntries();
               } else if (hovered(var3, TEXT_569, TEXT_570, TEXT_571, TEXT_572)) {
                  this.inventorySort.applySort();
               } else if (hovered(var3, TEXT_573, TEXT_574, TEXT_575, TEXT_576)) {
                  this.inventorySort.adjustCount(this.count, -1);
               } else if (hovered(var3, TEXT_577, TEXT_578, TEXT_579, TEXT_580)) {
                  this.inventorySort.adjustCount(this.count, 1);
               } else if (hovered(var3, TEXT_581, TEXT_582, TEXT_583, TEXT_584) && this.inventorySort.hasItems()) {
                  this.inventorySort.startSort2();
                  this.onClose();
               }

               return true;
            } else {
               this.count = var4;
               if (var1.button() == 1) {
                  this.inventorySort.clearEntry(var4);
               } else if (this.inventorySort.getSortedEntries()[var4] != null) {
                  this.beginDrag(var3, var4, null, this.inventorySort.getSortedEntries()[var4]);
               }

               return true;
            }
         }
      }
   }

   private void drawPresetBar(Vector2f var1) {
      this.button(var1, TEXT_149, TEXT_150, TEXT_151, TEXT_152, "", false, true);
      this.text(Fonts.getMediumFontPacket(), fit(this.inventorySort.getStatusText(), TEXT_153, 13), TEXT_154, TEXT_155, 13, TEXT_156);
      this.text(Fonts.getMediumFontPacket(), this.enabled ? TEXT_157 : TEXT_158, TEXT_159, TEXT_160, 13, this.count2);
      this.button(var1, TEXT_161, TEXT_162, TEXT_163, TEXT_164, Translator.translate(SOKHRANIT_KAK), false, true);
      this.button(var1, TEXT_165, TEXT_166, TEXT_167, TEXT_168, Translator.translate(PEREIMENOVAT), false, true);
      this.button(var1, TEXT_169, TEXT_170, TEXT_171, TEXT_172, Translator.translate(UDALIT), false, this.inventorySort.getPresetNames().size() > 1);
      if (this.inventorySort.getEnabled22()) {
         this.rect(TEXT_173, TEXT_174, TEXT_175, TEXT_176, TEXT_177, TEXT_178);
         this.text(Fonts.getMediumFontPacket(), Translator.translate(SOKHRANENO), TEXT_179, TEXT_180, 12, TEXT_181);
      } else {
         this.button(var1, TEXT_182, TEXT_183, TEXT_184, TEXT_185, Translator.translate(POVTORIT_ZAPIS), false, true);
      }

      this.text(
         Fonts.getRegularFont(),
         this.inventorySort.getEnabled22() ? Translator.translate(IZMENENIYA_VYBRANNOGO_PRESETA) : Translator.translate(NE_UDALOS_SOKHRANIT),
         TEXT_186,
         TEXT_187,
         10,
         this.inventorySort.getEnabled22() ? TEXT_188 : -20310
      );
   }

   private void insertSearch(String var1) {
      if (this.enabled3) {
         this.text5 = "";
      }

      this.enabled3 = false;
      StringBuilder var2 = new StringBuilder(this.text5);
      var1.codePoints()
         .filter(var0 -> !Character.isISOControl(var0) && var0 != 167)
         .limit(Math.max(0, 40 - this.text5.codePointCount(0, this.text5.length())))
         .forEach(var2::appendCodePoint);
      this.text5 = var2.toString();
      this.filterEntries();
   }

   private void drawFooter(Vector2f var1) {
      this.rect(TEXT_438, TEXT_439, TEXT_440, 1.0F, 0.0F, TEXT_441);
      this.button(var1, TEXT_442, TEXT_443, TEXT_444, TEXT_445, Translator.translate(VZYAT_TEKUSCHIY_INVENTORY), false, true);
      this.button(var1, TEXT_446, TEXT_447, TEXT_448, TEXT_449, Translator.translate(OCHISTIT), false, this.inventorySort.hasItems());
      this.button(var1, TEXT_450, TEXT_451, TEXT_452, TEXT_453, Translator.translate(OTMENIT_CTRL_Z), false, this.inventorySort.hasPreset());
      this.text(Fonts.getRegularFont(), Translator.translate(KOLESO_KOL_VO), TEXT_454, TEXT_455, 11, TEXT_456);
      this.button(var1, TEXT_457, TEXT_458, TEXT_459, TEXT_460, Translator.translate(PRIMENIT_RASKLADKU), true, this.inventorySort.hasItems());
   }

   private void rect(float var1, float var2, float var3, float var4, float var5, int var6) {
      RenderContext.drawRoundedRect(this.getScaledValue(var1), this.getScaledX(var2), var3 * this.value3, var4 * this.value3, var5 * this.value3, var6);
   }

   private void text(OutgoingPacket var1, String var2, float var3, float var4, int var5, int var6) {
      RenderContext.drawGradientText(var1, var2, this.getScaledValue(var3), this.getScaledX(var4), var5 * this.value3, var6, 0.0F, TEXT_644, 1.0F);
   }

   private void drawInventory(Vector2f var1) {
      this.rect(TEXT_100, TEXT_101, TEXT_102, TEXT_103, TEXT_104, TEXT_105);
      this.section(TEXT_106, Translator.translate(RASKLADKA), TEXT_107, TEXT_108);
      this.text(Fonts.getRegularFont(), Translator.translate(EKIPIROVKA), TEXT_109, TEXT_110, 10, TEXT_111);

      for (int var2 = 0; var2 < counts.length; var2++) {
         float var3 = equipmentX(var2);
         this.drawSlot(var1, counts[var2], var3, TEXT_112);
         this.centered(Translator.translate(texts[var2]), var3 - TEXT_113, TEXT_114, TEXT_115, 9, TEXT_116);
      }

      this.text(Fonts.getRegularFont(), Translator.translate(INVENTORY), TEXT_117, TEXT_118, 10, TEXT_119);

      for (int var4 = 0; var4 < 27; var4++) {
         this.drawSlot(var1, var4 + 9, TEXT_120 + var4 % 9 * TEXT_121, TEXT_122 + var4 / 9 * TEXT_123);
      }

      this.text(Fonts.getRegularFont(), Translator.translate(BYSTRYY_DOSTUP), TEXT_124, TEXT_125, 10, TEXT_126);

      for (int var5 = 0; var5 < 9; var5++) {
         this.drawSlot(var1, var5, TEXT_127 + var5 * TEXT_128, TEXT_129);
         this.centered(String.valueOf(var5 + 1), TEXT_130 + var5 * TEXT_131, TEXT_132, TEXT_133, 10, this.count == var5 ? this.count2 : TEXT_134);
      }

      this.text(Fonts.getRegularFont(), Translator.translate(ZAZHMI_LMB_I), TEXT_135, TEXT_136, 11, TEXT_137);
      this.text(Fonts.getRegularFont(), Translator.translate(RMB_DEL_OCHISTIT), TEXT_138, TEXT_139, 10, TEXT_140);
   }

   private static int tint(int var0, int var1) {
      return var0 & TEXT_642 | var1 << 24;
   }

   private void selectMode(SortPresetManager.SortPreset var1) {
      this.cancelDrag();
      this.text5 = "";
      this.enabled2 = this.enabled3 = false;
      this.inventorySort.applyPreset(var1);
      this.refreshEntries();
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.configEditAction != Screen_10.ConfigEditAction.NONE) {
         return this.dialogKey(var1);
      }

      if (this.sortEntry != null && var1.key() == 256) {
         this.cancelDrag();
         return true;
      }

      if (this.enabled) {
         if (var1.key() == 256) {
            this.enabled = false;
         }

         return true;
      } else {
         boolean var2 = (var1.modifiers() & 2) != 0;
         if (!var2 || var1.key() != 90 && var1.key() != 89) {
            if (!this.enabled2) {
               if (var1.key() != 261 && var1.key() != 259) {
                  return super.keyPressed(var1);
               }

               this.inventorySort.clearEntry(this.count);
               return true;
            } else {
               if (var1.key() == 256 || var1.key() == 257) {
                  this.enabled2 = false;
               } else if (var2 && var1.key() == 65) {
                  this.enabled3 = true;
               } else if (var2 && var1.key() == 86) {
                  this.insertSearch(this.minecraft.keyboardHandler.getClipboard());
               } else if (var1.key() == 259 || var1.key() == 261) {
                  if (this.enabled3) {
                     this.text5 = "";
                  } else if (!this.text5.isEmpty()) {
                     this.text5 = this.text5.substring(0, this.text5.offsetByCodePoints(this.text5.length(), -1));
                  }

                  this.enabled3 = false;
                  this.filterEntries();
               }

               return true;
            }
         } else {
            this.cancelDrag();
            if (var1.key() != 89 && (var1.modifiers() & 1) == 0) {
               this.inventorySort.applySort();
            } else {
               this.inventorySort.sortIfNeeded();
            }

            return true;
         }
      }
   }

   public void clearFocus() {
   }

   private boolean validDrop(int var1) {
      return this.sortEntry != null && (this.count6 >= 0 ? this.inventorySort.swapSlots(this.count6, var1) : this.inventorySort.canSortSlot(var1, this.sortEntry.stack()));
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      if (var1.button() == 0 && this.sortEntry != null) {
         Vector2f var2 = this.mouse(var1.x(), var1.y());
         var2.y = var2.y - TEXT_604;
         this.enabled4 = this.enabled4 | var2.distanceSquared(this.value7, this.value8) >= TEXT_605;
         int var3 = this.inventorySlot(var2);
         if (this.enabled4 && this.validDrop(var3)) {
            if (this.count6 >= 0) {
               this.inventorySort.swapEntries(this.count6, var3);
            } else {
               this.inventorySort.addSortEntry(var3, this.inventorySortEntry.stack(), this.inventorySortEntry.name(), this.inventorySortEntry.kind());
            }

            this.count = var3;
         } else if (!this.enabled4 && this.inventorySortEntry != null) {
            int var4 = this.pickerEntry(var2);
            if (var4 >= 0 && this.inventorySortEntryList.get(var4) == this.inventorySortEntry) {
               this.inventorySort.addSortEntry(this.count, this.inventorySortEntry.stack(), this.inventorySortEntry.name(), this.inventorySortEntry.kind());
            }
         }

         this.cancelDrag();
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   private void insertName(String var1) {
      int var2 = Math.min(this.count4, this.count5);
      int var3 = Math.max(this.count4, this.count5);
      int var4 = 32 - this.text3.codePointCount(0, var2) - this.text3.codePointCount(var3, this.text3.length());
      StringBuilder var5 = new StringBuilder();
      var1.codePoints().filter(var0 -> !Character.isISOControl(var0) && var0 != 167).limit(Math.max(0, var4)).forEach(var5::appendCodePoint);
      this.text3 = this.text3.substring(0, var2) + var5 + this.text3.substring(var3);
      this.count4 = var2 + var5.length();
      this.count5 = this.count4;
      this.text4 = "";
   }

   private int pickerEntry(Vector2f var1) {
      if (!hovered(var1, TEXT_626, TEXT_627, TEXT_628, TEXT_629)) {
         return -1;
      }

      for (int var2 = 0; var2 < this.inventorySortEntryList.size(); var2++) {
         if (hovered(var1, TEXT_630 + var2 % 6 * TEXT_631, TEXT_632 + var2 / 6 * TEXT_633 - this.value4, TEXT_634, TEXT_635)) {
            return var2;
         }
      }

      return -1;
   }

   private void outline(float var1, float var2, float var3, float var4, float var5, int var6) {
      RenderContext.drawRoundedRect(this.getScaledValue(var1), this.getScaledX(var2), var3 * this.value3, var4 * this.value3, this.value3, var5 * this.value3, var6);
   }

   private static float textWidth(OutgoingPacket var0, String var1, int var2) {
      return RenderContext.measureTextWidth(var0, var1, var2);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void cancelDrag() {
      this.count6 = -1;
      this.inventorySortEntry = null;
      this.sortEntry = null;
      this.enabled4 = false;
      this.setDragging(false);
   }

   private void beginDrag(Vector2f var1, int var2, InventorySort.InventorySortEntry var3, InventorySort.SortEntry var4) {
      this.count6 = var2;
      this.inventorySortEntry = var3;
      this.sortEntry = var4;
      this.value7 = var1.x;
      this.value8 = var1.y;
      this.enabled4 = false;
      this.setDragging(true);
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.layout();
      RenderContext.resetMatrix();
      RenderContext.disable();
      this.animation.setTargetValue(1.0F);
      RenderContext.setValue(TEXT_30 * Math.clamp(this.animation.getValue(), 0.0F, 1.0F));

      try {
         Vector2f var5 = this.mouse(var2, var3);
         this.text = null;
         this.text2 = null;
         this.count2 = ColorHelper.mixColors(ThemeManager.getThemeColor2(ThemeColor.MAIN) | TEXT_31, TEXT_32, TEXT_33);
         this.value5 = Math.clamp(this.value5, 0.0F, this.maxScroll());
         this.value4 = this.value4 + (this.value5 - this.value4) * TEXT_34;
         RenderContext.drawRoundedRect(0.0F, 0.0F, this.minecraft.getWindow().getScreenWidth(), this.minecraft.getWindow().getScreenHeight(), 0.0F, TEXT_35);
         RenderContext.drawRoundedRect5(this.value, this.value2, TEXT_36 * this.value3, TEXT_37 * this.value3, TEXT_38 * this.value3, TEXT_39);
         RenderContext.drawRoundedRectColored(this.value, this.value2, TEXT_40 * this.value3, TEXT_41 * this.value3, TEXT_42, TEXT_43 * this.value3, -1);
         this.rect(0.0F, 0.0F, TEXT_44, TEXT_45, TEXT_46, TEXT_47);
         this.outline(0.0F, 0.0F, TEXT_48, TEXT_49, TEXT_50, TEXT_51);
         this.drawHeader(var5);
         this.drawPresetBar(var5);
         Vector2f var6 = this.configEditAction == Screen_10.ConfigEditAction.NONE && !this.enabled
            ? new Vector2f(var5.x, var5.y - TEXT_54)
            : new Vector2f(TEXT_52, TEXT_53);
         this.value6 = TEXT_55;
         this.drawInventory(var6);
         this.drawPicker(var6);
         this.drawSelection(var6);
         this.drawFooter(var6);
         this.value6 = 0.0F;
         if (this.enabled4) {
            this.drawDrag(var5);
         } else if (this.configEditAction == Screen_10.ConfigEditAction.NONE && !this.enabled) {
            this.drawTooltip(var5);
         }

         if (this.enabled) {
            this.drawPresetList(var5);
         }

         if (this.configEditAction != Screen_10.ConfigEditAction.NONE) {
            this.drawDialog(var5);
         }
      } finally {
         this.value6 = 0.0F;
         RenderContext.disable();
         RenderContext.resetValue();
         RenderContext.resetMatrix();
      }
   }

   private void refreshEntries() {
      this.inventorySortEntryList2 = this.inventorySort.buildEntries();
      this.filterEntries();
   }

   private void layout() {
      float var1 = this.minecraft.getWindow().getScreenWidth();
      float var2 = this.minecraft.getWindow().getScreenHeight();
      this.value3 = Math.max(TEXT_21, Math.min(1.0F, Math.min((var1 - TEXT_22) / TEXT_23, (var2 - TEXT_24) / TEXT_25)));
      this.value = (var1 - TEXT_26 * this.value3) * TEXT_27;
      this.value2 = (var2 - TEXT_28 * this.value3) * TEXT_29;
   }

   private void drawDrag(Vector2f var1) {
      if (this.sortEntry != null) {
         this.rect(var1.x - TEXT_585, var1.y - TEXT_586, TEXT_587, TEXT_588, TEXT_589, TEXT_590);
         this.outline(var1.x - TEXT_591, var1.y - TEXT_592, TEXT_593, TEXT_594, TEXT_595, this.count2);
         this.stack(this.sortEntry.stack(), var1.x - TEXT_596, var1.y - TEXT_597, TEXT_598);
         if (this.sortEntry.count() > 1) {
            this.text(Fonts.getMediumFontPacket(), String.valueOf(this.sortEntry.count()), var1.x + TEXT_599, var1.y + TEXT_600, 10, TEXT_601);
         }
      }
   }

   private void drawHeader(Vector2f var1) {
      this.rect(TEXT_56, TEXT_57, TEXT_58, TEXT_59, TEXT_60, tint(this.count2, 36));

      for (int var2 = 0; var2 < 9; var2++) {
         this.rect(34 + var2 % 3 * 8, 34 + var2 / 3 * 8, TEXT_61, TEXT_62, TEXT_63, this.count2);
      }

      this.text(Fonts.getMediumFontPacket(), INVENTORYSORT2, TEXT_64, TEXT_65, 23, TEXT_66);
      this.text(Fonts.getRegularFont(), Translator.translate(TVOY_INVENTORY_TVOY), TEXT_67, TEXT_68, 12, TEXT_69);
      this.rect(TEXT_70, TEXT_71, TEXT_72, TEXT_73, TEXT_74, TEXT_75);
      this.modeButton(var1, TEXT_76, TEXT_77, SortPresetManager.SortPreset.REALLY_WORLD);
      this.modeButton(var1, TEXT_78, TEXT_79, SortPresetManager.SortPreset.FUNTIME);
      int var7 = 0;

      for (InventorySort.SortEntry var6 : this.inventorySort.getSortedEntries()) {
         if (var6 != null && !var6.stack().isEmpty()) {
            var7++;
         }
      }

      this.rect(TEXT_80, TEXT_81, TEXT_82, TEXT_83, TEXT_84, TEXT_85);
      this.centered(var7 + Translator.translate(TEXT_86), TEXT_87, TEXT_88, TEXT_89, 12, TEXT_90);
      this.button(var1, TEXT_91, TEXT_92, TEXT_93, TEXT_94, TEXT_95, false, true);
      this.rect(TEXT_96, TEXT_97, TEXT_98, 1.0F, 0.0F, TEXT_99);
   }

   private void section(String var1, String var2, float var3, float var4) {
      this.rect(var3, var4, TEXT_461, TEXT_462, TEXT_463, tint(this.count2, 28));
      this.centered(var1, var3, var4 + TEXT_464, TEXT_465, 11, this.count2);
      this.text(Fonts.getMediumFontPacket(), var2, var3 + TEXT_466, var4 + TEXT_467, 16, TEXT_468);
   }

   private void drawSelection(Vector2f var1) {
      InventorySort.SortEntry var2 = this.inventorySort.getSortedEntries()[this.count];
      this.rect(TEXT_410, TEXT_411, TEXT_412, TEXT_413, TEXT_414, TEXT_415);
      this.text(Fonts.getMediumFontPacket(), slotName(this.count), TEXT_416, TEXT_417, 12, this.count2);
      this.text(
         Fonts.getRegularFont(),
         var2 == null ? Translator.translate(NAZHMI_ITEM_CHTOBY) : fit(Translator.translate(var2.label()), TEXT_418, 11),
         TEXT_419,
         TEXT_420,
         11,
         var2 == null ? TEXT_421 : TEXT_422
      );
      this.button(var1, TEXT_423, TEXT_424, TEXT_425, TEXT_426, TEXT_427, false, var2 != null && var2.count() > 1);
      this.centered(var2 == null ? TEXT_428 : String.valueOf(var2.count()), TEXT_429, TEXT_430, TEXT_431, 12, TEXT_432);
      this.button(var1, TEXT_433, TEXT_434, TEXT_435, TEXT_436, TEXT_437, false, var2 != null && var2.count() < var2.stack().getMaxStackSize());
   }

   private void centered(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.text(Fonts.getMediumFontPacket(), var1, var2 + (var4 - textWidth(Fonts.getMediumFontPacket(), var1, var5)) * TEXT_645, var3, var5, var6);
   }

   private void drawSlot(Vector2f var1, int var2, float var3, float var4) {
      boolean var5 = var2 == this.count;
      boolean var6 = hovered(var1, var3, var4, TEXT_281, TEXT_282);
      this.rect(var3, var4, TEXT_283, TEXT_284, TEXT_285, var5 ? tint(this.count2, 42) : (var6 ? TEXT_286 : TEXT_287));
      this.outline(var3, var4, TEXT_288, TEXT_289, TEXT_290, var5 ? this.count2 : (var6 ? TEXT_291 : TEXT_292));
      if (this.enabled4 && var6) {
         this.outline(var3, var4, TEXT_293, TEXT_294, TEXT_295, this.validDrop(var2) ? TEXT_296 : -29299);
      }

      InventorySort.SortEntry var7 = this.inventorySort.getSortedEntries()[var2];
      if (var7 != null && !var7.stack().isEmpty()) {
         this.stack(var7.stack(), var3 + TEXT_297, var4 + TEXT_298, TEXT_299);
         if (var7.count() > 1) {
            String var8 = String.valueOf(var7.count());
            float var9 = textWidth(Fonts.getMediumFontPacket(), var8, 10) + TEXT_300;
            this.rect(var3 + TEXT_301 - var9 - 2.0F, var4 + TEXT_302 - TEXT_303, var9, TEXT_304, TEXT_305, TEXT_306);
            this.text(Fonts.getMediumFontPacket(), var8, var3 + TEXT_307 - var9 + 1.0F, var4 + TEXT_308 - TEXT_309, 10, TEXT_310);
         }
      } else {
         this.centered(var5 ? TEXT_311 : TEXT_312, var3, var4 + TEXT_313, TEXT_314, 17, var5 ? this.count2 : TEXT_315);
      }

      if (this.enabled4 && this.count6 == var2) {
         this.rect(var3 + 1.0F, var4 + 1.0F, TEXT_316, TEXT_317, TEXT_318, TEXT_319);
      }

      if (var6) {
         this.text = var7 == null ? slotName(var2) : Translator.translate(var7.label());
         this.text2 = var7 == null ? Translator.translate(PERETASCHI_SYUDA_ITEM) : Translator.translate(LMB_PERETASCHIT_KOLESO);
      }
   }

   private void modeButton(Vector2f var1, float var2, float var3, SortPresetManager.SortPreset var4) {
      boolean var5 = this.inventorySort.getPreset() == var4;
      if (var5 || hovered(var1, var2, TEXT_141, var3, TEXT_142)) {
         this.rect(var2, TEXT_143, var3, TEXT_144, TEXT_145, var5 ? tint(this.count2, 42) : TEXT_146);
      }

      this.centered(var4.getText(), var2, TEXT_147, var3, 12, var5 ? this.count2 : TEXT_148);
   }

   private enum ConfigEditAction {
      NONE,
      CREATE,
      RENAME,
      DELETE;
   }
}
