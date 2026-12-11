package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class CosmeticsPicker {
   private static float value = 1.0F;
   private static boolean enabled;
   private static final int TEXT_1 = 3;
   private static final float TEXT_2 = 138.0F;
   private static final float TEXT_3 = 18.0F;
   private static final float TEXT_4 = 48.0F;
   private static final float TEXT_5 = 78.0F;
   private static final float TEXT_6 = 14.0F;
   private static final float TEXT_7 = 16.0F;
   private static final float TEXT_8 = 66.0F;
   private static final float TEXT_9 = 104.0F;
   private static final float TEXT_10 = 62.0F;
   private static final float TEXT_11 = 14.0F;
   private static final float TEXT_12 = 30.0F;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private int count6;
   private int count7;
   private int count8;
   private int count9;
   private int count10;
   private int count11;
   private int count12;
   private int count13;
   private int count14;
   private static final String TEXT_13 = "1";
   private static final String TEXT_14 = "8";
   private static final String TEXT_15 = "9";
   private final ClickGuiScreen clickGuiScreen;
   private final WingPreviewList wingPreviewList = new WingPreviewList();
   private final CosmeticsPreviewManager manager = new CosmeticsPreviewManager();
   private final PictureManager manager2 = new PictureManager();
   private final Map<WingVariant, CategoryAnimation> map = new EnumMap<>(WingVariant.class);
   private final Map<EmoteFace, CategoryAnimation> map2 = new EnumMap<>(EmoteFace.class);
   private final Map<String, CategoryAnimation> map3 = new HashMap<>();
   private final Map<WeaponSkin, CategoryAnimation> map4 = new EnumMap<>(WeaponSkin.class);
   private final Map<WeaponSkin, CategoryAnimation> map5 = new EnumMap<>(WeaponSkin.class);
   private final Map<DyeColor, CategoryAnimation> map6 = new EnumMap<>(DyeColor.class);
   private final Map<String, CategoryAnimation> map7 = new HashMap<>();
   private final Map<CosmeticsPicker.CosmeticTab, CategoryAnimation> map8 = new EnumMap<>(
      CosmeticsPicker.CosmeticTab.class
   );
   private final Map<CosmeticsPicker.CosmeticTab, CategoryAnimation> map9 = new EnumMap<>(
      CosmeticsPicker.CosmeticTab.class
   );
   private final Map<CosmeticsPicker.CosmeticTab, CategoryAnimation> map10 = new EnumMap<>(
      CosmeticsPicker.CosmeticTab.class
   );
   private final Map<CosmeticsPicker.WeaponSkinGroup, CategoryAnimation> map11 = new EnumMap<>(
      CosmeticsPicker.WeaponSkinGroup.class
   );
   private final Map<CosmeticsPicker.WeaponSkinGroup, CategoryAnimation> map12 = new EnumMap<>(
      CosmeticsPicker.WeaponSkinGroup.class
   );
   private final Map<CosmeticsPicker.CosmeticPickerTab, CategoryAnimation> map13 = new EnumMap<>(CosmeticsPicker.CosmeticPickerTab.class);
   private final Map<CosmeticsPicker.CosmeticPickerTab, CategoryAnimation> map14 = new EnumMap<>(CosmeticsPicker.CosmeticPickerTab.class);
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private long time;
   private float value2;
   private CosmeticsPicker.CosmeticTab cosmeticTab;
   private CosmeticsPicker.WeaponSkinGroup weaponSkinGroup;
   private CosmeticsPicker.CosmeticPickerTab cosmeticPickerTab;
   private String text3;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private boolean enabled5;
   private int[] counts;
   private int count15;
   private List<CosmeticEntry> cosmeticEntryList;
   private List<PetCosmetic> petCosmeticList;
   private static final float TEXT_16 = 10.0F;
   private static final float TEXT_17 = 10.0F;
   private static final float TEXT_18 = 10.0F;
   private static final float TEXT_19 = 8.0F;
   private static final float TEXT_20 = 24.0F;
   private static final float TEXT_21 = 28.0F;
   private static final float TEXT_22 = 12.0F;
   private static final float TEXT_23 = 16.0F;
   private static final float TEXT_24 = 28.0F;
   private static final float TEXT_25 = 3.0F;
   private static final float TEXT_26 = 36.0F;
   private static final float TEXT_27 = 32.0F;
   private static final float TEXT_28 = 5.0F;
   private static final float TEXT_29 = 220.0F;
   private static final float TEXT_30 = 0.4F;
   private static final float TEXT_31 = 16.0F;
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_33 = -1.0F;
   private static final long TEXT_34 = 150L;
   private static final float TEXT_35 = 16.0F;
   private static final float TEXT_36 = 18.0F;
   private static final String NONE_NE_NAYDENO = "Ничего не найдено";
   private static final String NO_COSMETICS_FOUND = "No cosmetics found";
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 124.0F;
   private static final String POPROBUYTE_OTHER_NAME = "Попробуйте другое название";
   private static final String TRY_DIFFERENT_NAME = "Try a different name";
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 147.0F;
   private static final float TEXT_41 = 0.2F;
   private static final float TEXT_42 = 24.0F;
   private static final float TEXT_43 = 22.0F;
   private static final float TEXT_44 = 16.0F;
   private static final float TEXT_45 = 16.0F;
   private static final float TEXT_46 = 16.0F;
   private static final float TEXT_47 = 54.0F;
   private static final float TEXT_48 = 10.0F;
   private static final float TEXT_49 = 60.0F;
   private static final float TEXT_50 = 20.0F;
   private static final float TEXT_51 = 54.0F;
   private static final String P = "P";
   private static final float TEXT_52 = 0.5F;
   private static final String P2 = "P";
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 14.5F;
   private static final float TEXT_55 = 0.01F;
   private static final float TEXT_56 = 20.0F;
   private static final float TEXT_57 = 64.0F;
   private static final float TEXT_58 = 30.0F;
   private static final float TEXT_59 = 120.0F;
   private static final String MAIN = "ГЛАВНОЕ";
   private static final String MAIN2 = "MAIN";
   private static final float TEXT_60 = 24.0F;
   private static final float TEXT_61 = 77.0F;
   private static final String COMMON = "ОБЩЕЕ";
   private static final String COMMON2 = "COMMON";
   private static final float TEXT_62 = 24.0F;
   private static final float TEXT_63 = 180.0F;
   private static final String OTHER = "ПРОЧЕЕ";
   private static final String OTHER2 = "OTHER";
   private static final float TEXT_64 = 24.0F;
   private static final float TEXT_65 = 283.0F;
   private static final float TEXT_66 = 0.001F;
   private static final float TEXT_67 = 14.0F;
   private static final float TEXT_68 = 30.0F;
   private static final float TEXT_69 = 8.0F;
   private static final float TEXT_70 = 255.0F;
   private static final float TEXT_71 = 24.0F;
   private static final float TEXT_72 = 8.0F;
   private static final float TEXT_73 = 13.0F;
   private static final float TEXT_74 = 0.01F;
   private static final float TEXT_75 = 42.0F;
   private static final float TEXT_76 = 54.0F;
   private static final float TEXT_77 = 30.0F;
   private static final float TEXT_78 = 46.0F;
   private static final float TEXT_79 = 7.0F;
   private static final float TEXT_80 = 12.0F;
   private static final float TEXT_81 = 96.0F;
   private static final float TEXT_82 = 97.0F;
   private static final float TEXT_83 = 132.0F;
   private static final float TEXT_84 = 200.0F;
   private static final float TEXT_85 = 235.0F;
   private static final float TEXT_86 = 303.0F;
   private static final float TEXT_87 = 338.0F;
   private static final float TEXT_88 = 373.0F;
   private static final float TEXT_89 = 14.0F;
   private static final float TEXT_90 = 24.0F;
   private static final String DETALI_KOTORYE_DELAYUT = "Детали, которые делают образ вашим.";
   private static final String COSMETIC_ITEMS_CHARACTER = "Cosmetic items for your character's own style.";
   private static final float TEXT_91 = 48.0F;
   private static final float TEXT_92 = 24.0F;
   private static final float TEXT_93 = 15.0F;
   private static final float TEXT_94 = 24.0F;
   private static final float TEXT_95 = 20.0F;
   private static final float TEXT_96 = 230.0F;
   private static final float TEXT_97 = 24.0F;
   private static final float TEXT_98 = 22.0F;
   private static final float TEXT_99 = 16.0F;
   private static final float TEXT_100 = 16.0F;
   private static final float TEXT_101 = 16.0F;
   private static final float TEXT_102 = 54.0F;
   private static final String P3 = "P";
   private static final float TEXT_103 = 16.0F;
   private static final float TEXT_104 = 18.0F;
   private static final float TEXT_105 = 16.0F;
   private static final float TEXT_106 = 18.0F;
   private static final String PREDPROSMOTR = "Предпросмотр";
   private static final String PREVIEW = "Preview";
   private static final float TEXT_107 = 42.0F;
   private static final float TEXT_108 = 20.0F;
   private static final float TEXT_109 = 72.0F;
   private static final float TEXT_110 = 6.0F;
   private static final float TEXT_111 = 42.0F;
   private static final float TEXT_112 = 6.0F;
   private static final float TEXT_113 = 186.0F;
   private static final float TEXT_114 = 255.0F;
   private static final float TEXT_115 = 78.0F;
   private static final float TEXT_116 = 504.0F;
   private static final float TEXT_117 = 0.12F;
   private static final float TEXT_118 = 10.0F;
   private static final float TEXT_119 = 20.0F;
   private static final float TEXT_120 = 112.0F;
   private static final float TEXT_121 = 12.0F;
   private static final float TEXT_122 = 32.0F;
   private static final float TEXT_123 = 24.0F;
   private static final String POKAZYVAT_KOSMETIKU = "Показывать косметику";
   private static final String SHOW_COSMETICS = "Show cosmetics on";
   private static final float TEXT_124 = 14.0F;
   private static final float TEXT_125 = 22.0F;
   private static final String SELF = "На себя";
   private static final float TEXT_126 = 28.0F;
   private static final float TEXT_127 = 36.0F;
   private static final String FRIENDS = "На друзей";
   private static final float TEXT_128 = 36.0F;
   private static final float TEXT_129 = 28.0F;
   private static final float TEXT_130 = 72.0F;
   private static final String OSTALNYKH = "На остальных";
   private static final float TEXT_131 = 72.0F;
   private static final float TEXT_132 = 28.0F;
   private static final String VKLYUCHENO = "Включено";
   private static final String ENABLED = "Enabled";
   private static final String VYKLYUCHENO = "Выключено";
   private static final String DISABLED = "Disabled";
   private static final float TEXT_133 = 28.0F;
   private static final float TEXT_134 = 28.0F;
   private static final float TEXT_135 = 8.0F;
   private static final float TEXT_136 = 0.01F;
   private static final float TEXT_137 = 8.0F;
   private static final float TEXT_138 = 48.0F;
   private static final float TEXT_139 = 28.0F;
   private static final float TEXT_140 = 12.0F;
   private static final float TEXT_141 = 7.0F;
   private static final float TEXT_142 = 0.45F;
   private static final float TEXT_143 = 28.0F;
   private static final float TEXT_144 = 0.5F;
   private static final float TEXT_145 = 38.0F;
   private static final float TEXT_146 = 6.0F;
   private static final float TEXT_147 = 28.0F;
   private static final float TEXT_148 = 7.0F;
   private static final float TEXT_149 = 9.0F;
   private static final float TEXT_150 = 8.0F;
   private static final float TEXT_151 = 31.0F;
   private static final float TEXT_152 = 7.0F;
   private static final float TEXT_153 = 0.45F;
   private static final float TEXT_154 = 0.4F;
   private static final float TEXT_155 = 28.0F;
   private static final float TEXT_156 = 16.0F;
   private static final float TEXT_157 = 8.0F;
   private static final float TEXT_158 = 3.0F;
   private static final float TEXT_159 = 12.0F;
   private static final float TEXT_160 = 3.0F;
   private static final float TEXT_161 = 10.0F;
   private static final float TEXT_162 = 10.0F;
   private static final float TEXT_163 = 5.0F;
   private static final float TEXT_164 = 13.0F;
   private static final float TEXT_165 = 13.0F;
   private static final float TEXT_166 = 3.0F;
   private static final float TEXT_167 = 13.0F;
   private static final float TEXT_168 = 13.0F;
   private static final float TEXT_169 = 3.0F;
   private static final float TEXT_170 = 0.01F;
   private static final String TEXT_171 = "8";
   private static final float TEXT_172 = 0.5F;
   private static final float TEXT_173 = 11.0F;
   private static final float TEXT_174 = 11.0F;
   private static final String TEXT_175 = "1";
   private static final float TEXT_176 = 15.0F;
   private static final float TEXT_177 = 15.0F;
   private static final float TEXT_178 = 15.0F;
   private static final float TEXT_179 = 15.0F;
   private static final float TEXT_180 = 18.0F;
   private static final float TEXT_181 = 48.0F;
   private static final float TEXT_182 = 78.0F;
   private static final float TEXT_183 = 0.76F;
   private static final float TEXT_184 = 0.24F;
   private static final float TEXT_185 = 18.0F;
   private static final float TEXT_186 = 48.0F;
   private static final float TEXT_187 = 78.0F;
   private static final float TEXT_188 = 0.76F;
   private static final float TEXT_189 = 0.24F;
   private static final float TEXT_190 = 0.76F;
   private static final float TEXT_191 = 0.24F;
   private static final float TEXT_192 = 18.0F;
   private static final float TEXT_193 = 48.0F;
   private static final float TEXT_194 = 78.0F;
   private static final float TEXT_195 = 18.0F;
   private static final float TEXT_196 = 48.0F;
   private static final float TEXT_197 = 78.0F;
   private static final float TEXT_198 = 0.76F;
   private static final float TEXT_199 = 0.24F;
   private static final float TEXT_200 = 64.0F;
   private static final float TEXT_201 = 104.0F;
   private static final float TEXT_202 = 8.0F;
   private static final float TEXT_203 = 28.0F;
   private static final float TEXT_204 = 28.0F;
   private static final float TEXT_205 = 10.0F;
   private static final String MECHI = "Мечи";
   private static final String SWORDS = "Swords";
   private static final String BULAVA = "Булава";
   private static final String MACE = "Mace";
   private static final String HAT = "hat";
   private static final String MASK = "mask";
   private static final String WINGS = "wings";
   private static final String BACKPACK = "backpack";
   private static final String PETS = "pets";
   private static final String FURRY = "furry";
   private static final float TEXT_206 = 0.5F;
   private static final float TEXT_207 = 0.5F;
   private static final float TEXT_208 = 0.76F;
   private static final float TEXT_209 = 0.24F;
   private static final float TEXT_210 = 18.0F;
   private static final float TEXT_211 = 48.0F;
   private static final float TEXT_212 = 78.0F;
   private static final float TEXT_213 = 64.0F;
   private static final float TEXT_214 = 8.0F;
   private static final float TEXT_215 = 28.0F;
   private static final float TEXT_216 = 28.0F;
   private static final float TEXT_217 = 10.0F;
   private static final float TEXT_218 = 0.35F;
   private static final float TEXT_219 = 0.76F;
   private static final float TEXT_220 = 0.24F;
   private static final float TEXT_221 = 18.0F;
   private static final float TEXT_222 = 48.0F;
   private static final float TEXT_223 = 78.0F;
   private static final float TEXT_224 = 138.0F;
   private static final float TEXT_225 = 12.0F;
   private static final float TEXT_226 = 136.0F;
   private static final float TEXT_227 = 11.0F;
   private static final float TEXT_228 = 255.0F;
   private static final float TEXT_229 = 0.35F;
   private static final float TEXT_230 = 138.0F;
   private static final float TEXT_231 = 12.0F;
   private static final float TEXT_232 = 38.0F;
   private static final float TEXT_233 = 11.0F;
   private static final float TEXT_234 = 12.0F;
   private static final float TEXT_235 = 12.0F;
   private static final float TEXT_236 = 25.0F;
   private static final float TEXT_237 = 13.0F;
   private static final float TEXT_238 = 0.001F;
   private static final float TEXT_239 = 12.0F;
   private static final float TEXT_240 = 30.0F;
   private static final float TEXT_241 = 26.0F;
   private static final float TEXT_242 = 26.0F;
   private static final float TEXT_243 = 30.0F;
   private static final float TEXT_244 = 14.0F;
   private static final float TEXT_245 = 30.0F;
   private static final float TEXT_246 = 96.0F;
   private static final float TEXT_247 = 28.0F;
   private static final float TEXT_248 = 30.0F;
   private static final float TEXT_249 = 112.0F;
   private static final float TEXT_250 = 210.0F;
   private static final float TEXT_251 = 28.0F;
   private static final float TEXT_252 = 36.0F;
   private static final float TEXT_253 = 210.0F;
   private static final float TEXT_254 = 28.0F;
   private static final float TEXT_255 = 72.0F;
   private static final float TEXT_256 = 210.0F;
   private static final float TEXT_257 = 28.0F;
   private static final float TEXT_258 = 64.0F;
   private static final float TEXT_259 = 104.0F;
   private static final float TEXT_260 = 8.0F;
   private static final float TEXT_261 = 28.0F;
   private static final float TEXT_262 = 64.0F;
   private static final float TEXT_263 = 8.0F;
   private static final float TEXT_264 = 28.0F;
   private static final float TEXT_265 = 138.0F;
   private static final float TEXT_266 = 138.0F;
   private static final float TEXT_267 = 138.0F;
   private static final float TEXT_268 = 138.0F;
   private static final float TEXT_269 = 138.0F;
   private static final float TEXT_270 = 138.0F;
   private static final float TEXT_271 = 62.0F;
   private static final float TEXT_272 = 154.0F;
   private static final float TEXT_273 = 16.0F;
   private static final float TEXT_274 = 4.0F;
   private static final float TEXT_275 = 78.0F;
   private static final float TEXT_276 = 30.0F;
   private static final float TEXT_277 = 8.0F;
   private static final float TEXT_278 = 0.55F;
   private static final float TEXT_279 = 30.0F;
   private static final String T = "t";
   private static final float TEXT_280 = 10.0F;
   private static final float TEXT_281 = 9.0F;
   private static final float TEXT_282 = 12.0F;
   private static final float TEXT_283 = 12.0F;
   private static final float TEXT_284 = 30.0F;
   private static final float TEXT_285 = 62.0F;
   private static final float TEXT_286 = 4.0F;
   private static final float TEXT_287 = 22.0F;
   private static final float TEXT_288 = 6.0F;
   private static final float TEXT_289 = 18.0F;
   private static final float TEXT_290 = 0.25F;
   private static final String SEARCH_KATEGORII = "Поиск в категории…";
   private static final String SEARCH_CATEGORY = "Search category…";
   private static final float TEXT_291 = 8.0F;
   private static final long TEXT_292 = 1000L;
   private static final long TEXT_293 = 500L;
   private static final float TEXT_294 = 8.0F;
   private static final float TEXT_295 = 13.0F;
   private static final String TEXT_296 = "9";
   private static final float TEXT_297 = 23.0F;
   private static final float TEXT_298 = 9.0F;
   private static final float TEXT_299 = 12.0F;
   private static final float TEXT_300 = 12.0F;
   private static final float TEXT_301 = 62.0F;
   private static final float TEXT_302 = 26.0F;
   private static final float TEXT_303 = 6.0F;
   private static final float TEXT_304 = 6.0F;
   private static final float TEXT_305 = 104.0F;
   private static final float TEXT_306 = 66.0F;
   private static final float TEXT_307 = 62.0F;
   private static final float TEXT_308 = 66.0F;
   private static final float TEXT_309 = 62.0F;
   private static final float TEXT_310 = 14.0F;
   private static final float TEXT_311 = 154.0F;
   private static final float TEXT_312 = 138.0F;
   private static final float TEXT_313 = 62.0F;
   private static final float TEXT_314 = 7.0F;
   private static final float TEXT_315 = 0.5F;
   private static final float TEXT_316 = 68.0F;
   private static final float TEXT_317 = 30.0F;
   private static final float TEXT_318 = 13.0F;
   private static final float TEXT_319 = 10.0F;
   private static final float TEXT_320 = 10.0F;
   private static final float TEXT_321 = 12.0F;
   private static final float TEXT_322 = 10.0F;
   private static final float TEXT_323 = 12.0F;
   private static final float TEXT_324 = 10.0F;
   private static final float TEXT_325 = 10.0F;
   private static final float TEXT_326 = 10.0F;

   private void renderCosmeticGrid(float var1, float var2, CosmeticCategory var3, int var4) {
      List var5 = CosmeticsCatalog.getCosmetics(var3);
      PetCosmetic var6 = CosmeticsSettings.getPetCosmetic(var3);

      for (int var7 = 0; var7 < var5.size(); var7++) {
         int var8 = var4 + var7;
         PetCosmetic var9 = (PetCosmetic)var5.get(var7);
         float var10 = this.getItemX(var1, var8);
         float var11 = this.getItemY(var8, var2);
         if (this.isHovered(var11)) {
            boolean var12 = CosmeticsSettings.isCategoryEnabled2(var3) && var6 != null && var6.name().equals(var9.name());
            String var13 = var3.getName() + var9.name();
            float var14 = this.getAnimatedValue(this.map7, var13, var12);
            this.renderButtonBackground(var10, var11, var12);
            float var15 = (TEXT_219 + var14 * TEXT_220) * this.clickGuiScreen.getGuiAlpha() * this.animation4.getValue() * this.clickGuiScreen.getLayoutContentAlpha(0);
            this.manager.addPreviewSlot(var9.preview(), var10 + TEXT_221, var11 + TEXT_222, this.getContentHeight2(), TEXT_223, var15);
            this.drawTrimmedText(var9.displayName(), var10, var11, var12);
         }
      }
   }

   public boolean appendChatText(String var1) {
      if (!this.enabled2) {
         return false;
      }

      String var2 = this.enabled3 ? "" : this.text3;
      int var3 = 64 - var2.codePointCount(0, var2.length());
      StringBuilder var4 = new StringBuilder(var2);
      var1.codePoints().filter(var0 -> !Character.isISOControl(var0)).limit(Math.max(0, var3)).forEach(var4::appendCodePoint);
      this.setSearchText(var4.toString());
      this.enabled3 = false;
      return true;
   }

   private void renderEmotes(GuiGraphicsExtractor var1, float var2, float var3) {
      this.manager.clear();
      EmoteFace[] var4 = EmoteFace.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         EmoteFace var6 = var4[var5];
         float var7 = this.getItemX(var2, var5);
         float var8 = this.getItemY(var5, var3);
         if (this.isHovered(var8)) {
            boolean var9 = !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.MASKS) && CosmeticsSettings.getEmoteFace() == var6;
            float var10 = this.getAnimatedValue(this.map2, var6, var9);
            this.renderButtonBackground(var7, var8, var9);
            SpriteRegionCache.drawSprite(var6, var7 + TEXT_185, var8 + TEXT_186, this.getContentHeight2(), TEXT_187, TEXT_188 + var10 * TEXT_189);
            this.drawTrimmedText(var6.getText(), var7, var8, var9);
         }
      }

      this.renderCosmeticGrid(var2, var3, CosmeticCategory.MASKS, var4.length);
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private float getContentHeight2() {
      return this.getScrollRatio() - TEXT_26;
   }

   private void saveCosmeticsConfig() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getModuleConfig().save();
   }

   private float getContentRight() {
      return this.clickGuiScreen.getGuiWidth() - this.getSidebarOffset() - TEXT_23;
   }

   private void drawCenteredText(float var1, float var2, float var3, String var4, float var5, float var6) {
      var4 = Translator.translate(var4);
      float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 11);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var4,
         var1 + (var3 - var7) / 2.0F,
         var2 + TEXT_314,
         11,
         ColorHelper.lerpColor(this.count6, this.count5, Math.max(var5, var6 * TEXT_315))
      );
   }

   private void setSearchText(String var1) {
      if (!this.text3.equals(var1)) {
         this.text3 = var1;
         this.enabled4 = true;
         this.clickGuiScreen.resetGuiScroll();
      }
   }

   private float getItemY(int var1, float var2) {
      int var3 = this.counts[var1];
      return var3 < 0 ? Float.NaN : this.clickGuiScreen.getGuiY() + this.getTabWidth() + var3 / 3 * TEXT_311 + var2 + this.value2 + this.clickGuiScreen.getLayoutOffset(var3);
   }

   private void renderHeader(float var1, float var2) {
      String var3 = this.cosmeticTab == CosmeticsPicker.CosmeticTab.FURRY
         ? Translator.translate(this.cosmeticTab.text) + Translator.translate(this.cosmeticPickerTab.text2)
         : Translator.translate(this.cosmeticTab.text);
      this.drawTabIcon(this.cosmeticTab, var1 + 1.0F, var2 + 1.0F, TEXT_89, this.count4);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var3, var1 + TEXT_90, var2 - 2.0F, 12, this.count5);
      String var4 = Translator.translateOrFallback(DETALI_KOTORYE_DELAYUT, COSMETIC_ITEMS_CHARACTER);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), this.trimToWidth(var4, this.getContentRight() - this.getTabHeight() - TEXT_91), var1 + TEXT_92, var2 + TEXT_93, 10, this.count6
      );
      String var5 = "" + this.count15 + this.counts.length;
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var5,
         var1 + this.getContentRight() - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 9),
         var2 + TEXT_94,
         9,
         this.count6
      );
   }

   private WeaponSkin[] getWeaponSkins() {
      return WeaponSkin.values();
   }

   public boolean isHovered(float var1, float var2) {
      return this.isInside(var1, var2, this.clickGuiScreen.getGuiX() + this.getSidebarOffset(), this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private float getTabOffset(CosmeticsPicker.CosmeticTab var1, float var2) {
      return var2 + switch (var1) {
         case HATS -> TEXT_82;
         case MASKS -> TEXT_83;
         case WINGS -> TEXT_84;
         case BACKPACKS -> TEXT_85;
         case PETS -> TEXT_86;
         case FURRY -> TEXT_87;
         case ITEMS -> TEXT_88;
      };
   }

   private void renderWingPreview(GuiGraphicsExtractor var1, float var2, float var3) {
      this.wingPreviewList.clear();
      this.manager.clear();
      WingVariant[] var4 = WingVariant.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         WingVariant var6 = var4[var5];
         float var7 = this.getItemX(var2, var5);
         float var8 = this.getItemY(var5, var3);
         if (this.isHovered(var8)) {
            boolean var9 = !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.WINGS) && CosmeticsSettings.getWingVariant() == var6;
            float var10 = this.getAnimatedValue(this.map, var6, var9);
            this.renderButtonBackground(var7, var8, var9);
            this.wingPreviewList
               .addEntry(
                  var6,
                  var7 + TEXT_180,
                  var8 + TEXT_181,
                  this.getContentHeight2(),
                  TEXT_182,
                  (TEXT_183 + var10 * TEXT_184) * this.clickGuiScreen.getGuiAlpha() * this.animation4.getValue() * this.clickGuiScreen.getLayoutContentAlpha(0)
               );
            this.drawTrimmedText(var6.getText(), var7, var8, var9);
         }
      }

      this.renderCosmeticGrid(var2, var3, CosmeticCategory.WINGS, var4.length);
      this.wingPreviewList.render(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private float getSidebarX() {
      return this.clickGuiScreen.getSidebarWidth() - TEXT_20;
   }

   private void renderTabs(float var1, float var2, float var3) {
      float var4 = this.clickGuiScreen.getGuiY() + TEXT_213;
      float var5 = this.getScrollRatio2();
      float var6 = TEXT_214;
      CosmeticsPicker.CosmeticPickerTab[] var7 = CosmeticsPicker.CosmeticPickerTab.values();

      for (int var8 = 0; var8 < var7.length; var8++) {
         CosmeticsPicker.CosmeticPickerTab var9 = var7[var8];
         float var10 = var1 + var8 * (var5 + var6);
         boolean var11 = this.cosmeticPickerTab == var9;
         boolean var12 = this.isInside(var2, var3, var10, var4, var5, TEXT_215);
         CategoryAnimation var13 = this.map13
            .computeIfAbsent(var9, var1x -> new CategoryAnimation(var11 ? 1.0F : 0.0F, TEXT_321, EasingCurves.doubleTransform6));
         CategoryAnimation var14 = this.map14.computeIfAbsent(var9, var0 -> new CategoryAnimation(0.0F, TEXT_320, EasingCurves.doubleTransform6));
         var13.setTargetValue(var11 ? 1.0F : 0.0F);
         var14.setTargetValue(var12 ? 1.0F : 0.0F);
         float var15 = CosmeticsSettings.isCategoryEnabled(var9.cosmeticCategory) ? 1.0F : 0.0F;
         this.renderScrollbar(var10, var4, var5, TEXT_216, TEXT_217, Math.max(var13.getValue(), var15 * TEXT_218), var14.getValue());
         this.drawCenteredText(var10, var4, var5, var9.text2, var13.getValue(), var14.getValue());
      }
   }

   private void renderScrollbar(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = Math.clamp(var6, 0.0F, 1.0F);
      float var9 = Math.clamp(var7, 0.0F, 1.0F);
      RenderContext.drawRoundedRect(var1, var2, var3, var4, var5, ColorHelper.lerpColor(this.count2, this.count9, Math.max(var8, var9 * TEXT_154)));
      RenderContext.drawRoundedRect(var1, var2, var3, var4, 1.0F, var5, this.count3);
   }

   private float getScrollRatio2() {
      return (this.getContentRight() - TEXT_27) / TEXT_28;
   }

   private void selectCategory() {
      CosmeticCategory var1 = switch (this.cosmeticTab) {
         case HATS -> CosmeticCategory.HATS;
         case MASKS -> CosmeticCategory.MASKS;
         case WINGS -> CosmeticCategory.WINGS;
         case BACKPACKS -> CosmeticCategory.BACKPACKS;
         case PETS -> CosmeticCategory.PETS;
         case FURRY -> this.cosmeticPickerTab.cosmeticCategory;
         case ITEMS -> null;
      };
      List var2 = var1 == null ? List.of() : CosmeticsCatalog.getCosmetics(var1);
      if (var2 != this.petCosmeticList) {
         this.petCosmeticList = var2;
         this.enabled4 = true;
      }

      if (this.cosmeticTab == CosmeticsPicker.CosmeticTab.HATS) {
         List var3 = CosmeticRegistry.getAll();
         if (!var3.equals(this.cosmeticEntryList)) {
            this.cosmeticEntryList = var3;
            this.enabled4 = true;
         }
      }

      if (this.enabled4 || this.enabled5 != Translator.getEnabled()) {
         ArrayList var8 = new ArrayList();
         switch (this.cosmeticTab) {
            case HATS:
               for (CosmeticEntry var18 : this.cosmeticEntryList) {
                  var8.add(var18.displayName());
               }
               break;
            case MASKS:
               for (EmoteFace var27 : EmoteFace.values()) {
                  var8.add(var27.getText());
               }
               break;
            case WINGS:
               for (WingVariant var26 : WingVariant.values()) {
                  var8.add(var26.getText());
               }
               break;
            case BACKPACKS:
               for (DyeColor var25 : DyeColor.values()) {
                  var8.add(var25.getText());
               }
            case PETS:
            case FURRY:
            default:
               break;
            case ITEMS:
               for (WeaponSkin var7 : this.getWeaponSkins()) {
                  var8.add(var7.getText());
               }
         }

         for (PetCosmetic var19 : this.petCosmeticList) {
            var8.add(var19.displayName());
         }

         this.counts = new int[var8.size()];
         Arrays.fill(this.counts, -1);
         this.count15 = 0;
         String var14 = this.text3.strip().toLowerCase(Locale.ROOT);

         for (int var20 = 0; var20 < var8.size(); var20++) {
            String var24 = (String)var8.get(var20);
            if (var24.toLowerCase(Locale.ROOT).contains(var14) || Translator.translate(var24).toLowerCase(Locale.ROOT).contains(var14)) {
               this.counts[var20] = this.count15++;
            }
         }

         this.enabled4 = false;
         this.enabled5 = Translator.getEnabled();
      }
   }

   public static float popValue() {
      if (!enabled) {
         return TEXT_33;
      }

      enabled = false;
      return value;
   }

   private void cacheColors() {
      this.count = ThemeManager.getThemeColor2(ThemeColor.BACKGROUND);
      this.count2 = ColorHelper.withAlpha(this.count, TEXT_41);
      this.count3 = ThemeManager.getThemeColor2(ThemeColor.OUTLINE);
      this.count4 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      this.count5 = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      this.count6 = ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
      this.count7 = ThemeManager.getThemeColor2(ThemeColor.SHADOW);
      this.count8 = ThemeManager.getThemeColor2(ThemeColor.LINE);
      this.count9 = ThemeManager.getThemeColor2(ThemeColor.SELECTED);
      this.count10 = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_STATE);
      this.count11 = ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_STATE);
      this.count12 = ThemeManager.getThemeColor2(ThemeColor.CATEGORY_TEXT);
      this.count13 = ThemeManager.getThemeColor2(ThemeColor.DESELECT_CATEGORY_TEXT);
      this.count14 = ThemeManager.getThemeColor2(ThemeColor.SCROLL);
   }

   private boolean handleClick(float var1, float var2, float var3, float var4, CosmeticCategory var5, int var6) {
      List var7 = CosmeticsCatalog.getCosmetics(var5);

      for (int var8 = 0; var8 < var7.size(); var8++) {
         int var9 = var6 + var8;
         if (this.isInside(var1, var2, this.getItemX(var3, var9), this.getItemY(var9, var4), this.getScrollRatio(), TEXT_270)) {
            CosmeticsSettings.selectPet((PetCosmetic)var7.get(var8));
            if (var5.isClothing()) {
               CosmeticsSettings.setCategoryEnabled(var5, true);
            }

            this.saveCosmeticsConfig();
            return true;
         }
      }

      return false;
   }

   private void renderBackground() {
      float var1 = this.clickGuiScreen.getGuiX();
      float var2 = this.clickGuiScreen.getGuiY();
      float var3 = this.clickGuiScreen.getGuiWidth();
      float var4 = this.clickGuiScreen.getGuiHeight();
      RenderContext.drawRoundedRect5(var1, var2, var3, var4, TEXT_42, this.count7);
      if (ClickGuiConfig.getCount() > 0) {
         RenderContext.drawRoundedRectColored(var1, var2, var3, var4, TEXT_43, TEXT_44, -1);
      }

      RenderContext.drawRoundedRect(var1, var2, var3, var4, TEXT_45, this.count);
      RenderContext.drawRoundedRect(var1, var2, var3, var4, 1.0F, TEXT_46, this.count3);
      RenderContext.drawRoundedRect(var1 + this.clickGuiScreen.getSidebarWidth(), var2 + TEXT_47, var3 - this.clickGuiScreen.getSidebarWidth(), 1.0F, 0.0F, this.count8);
      RenderContext.drawRoundedRect(var1 + TEXT_48, var2 + TEXT_49, this.clickGuiScreen.getSidebarWidth() - TEXT_50, 1.0F, 0.0F, this.count3);
      RenderContext.drawRoundedRect(var1 + this.clickGuiScreen.getSidebarWidth(), var2, 1.0F, var4, 0.0F, this.count8);
      RenderContext.drawRoundedRect(var1, var2 + var4 - TEXT_51, this.clickGuiScreen.getSidebarWidth(), 1.0F, 0.0F, this.count8);
   }

   private void renderDyeColors(GuiGraphicsExtractor var1, float var2, float var3) {
      this.manager2.clear();
      this.manager.clear();
      DyeColor[] var4 = DyeColor.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         DyeColor var6 = var4[var5];
         float var7 = this.getItemX(var2, var5);
         float var8 = this.getItemY(var5, var3);
         if (this.isHovered(var8)) {
            boolean var9 = !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.BACKPACKS) && CosmeticsSettings.getDyeColor() == var6;
            float var10 = this.getAnimatedValue(this.map6, var6, var9);
            this.renderButtonBackground(var7, var8, var9);
            float var11 = (TEXT_208 + var10 * TEXT_209) * this.clickGuiScreen.getGuiAlpha() * this.animation4.getValue() * this.clickGuiScreen.getLayoutContentAlpha(0);
            this.manager2.addPlacement(var6, var7 + TEXT_210, var8 + TEXT_211, this.getContentHeight2(), TEXT_212, var11);
            this.drawTrimmedText(var6.getText(), var7, var8, var9);
         }
      }

      this.renderCosmeticGrid(var2, var3, CosmeticCategory.BACKPACKS, var4.length);
      this.manager2.renderPictures(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private void handleScroll(float var1, float var2) {
      float var3 = this.getContentHeight() - (this.getContentOffsetY() - TEXT_301);
      float var4 = this.getPanelY();
      if (!(var3 <= var4)) {
         float var5 = Math.max(TEXT_302, var4 * var4 / var3);
         float var6 = Math.clamp(-var2 / (var3 - var4), 0.0F, 1.0F);
         float var7 = this.clickGuiScreen.getGuiY() + this.getContentOffsetY();
         RenderContext.drawRoundedRect(var1 + this.getContentRight() + TEXT_303, var7, 2.0F, var4, 1.0F, this.count3);
         RenderContext.drawRoundedRect(var1 + this.getContentRight() + TEXT_304, var7 + (var4 - var5) * var6, 2.0F, var5, 1.0F, this.count14);
      }
   }

   private void renderPets(GuiGraphicsExtractor var1, float var2, float var3) {
      this.manager.clear();
      this.renderCosmeticGrid(var2, var3, CosmeticCategory.PETS, 0);
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   public boolean handleClick(float var1, float var2, int var3) {
      if (var3 != 0) {
         return false;
      }

      this.selectCategory();
      float var4 = this.clickGuiScreen.getGuiX() + TEXT_239;
      float var5 = this.clickGuiScreen.getGuiY();
      float var6 = this.getGuiY();
      if (this.isInside(var1, var2, this.getContentX(), var6, this.getTabHeight(), TEXT_240)) {
         this.enabled2 = true;
         this.enabled3 = false;
         if (!this.text3.isEmpty() && this.isInside(var1, var2, this.getContentX() + this.getTabHeight() - TEXT_241, var6, TEXT_242, TEXT_243)) {
            this.setSearchText("");
         }

         return true;
      } else {
         this.close();
         CosmeticsPicker.CosmeticTab[] var7 = CosmeticsPicker.CosmeticTab.values();

         for (CosmeticsPicker.CosmeticTab var11 : var7) {
            float var12 = this.getTabOffset(var11, var5);
            if (this.isInside(var1, var2, this.clickGuiScreen.getGuiX() + TEXT_244, var12, this.getSidebarWidth(), TEXT_245)) {
               if (this.cosmeticTab != var11) {
                  this.cosmeticTab = var11;
                  this.enabled4 = true;
                  this.clickGuiScreen.resetGuiScroll();
               }

               return true;
            }
         }

         float var17 = this.clickGuiScreen.getGuiX() + this.getSidebarOffset();
         float var18 = this.clickGuiScreen.getGuiScroll();
         float var19 = this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_246;
         if (this.isInside(var1, var2, var4, var19, this.getSidebarX(), TEXT_247)) {
            switch (this.cosmeticTab) {
               case HATS:
                  CosmeticsSettings.setCosmeticsEnabled(!CosmeticsSettings.getEnabled6());
                  break;
               case MASKS:
                  CosmeticsSettings.setEnabled6(!CosmeticsSettings.getEnabled7());
                  break;
               case WINGS:
                  CosmeticsSettings.toggle();
                  break;
               case BACKPACKS:
                  CosmeticsSettings.setExtraEnabled(!CosmeticsSettings.getEnabled8());
                  break;
               case PETS:
                  CosmeticsSettings.setRenderEnabled(!CosmeticsSettings.getEnabled9());
                  break;
               case FURRY:
                  CosmeticsSettings.setCategoryEnabled(this.cosmeticPickerTab.cosmeticCategory, !CosmeticsSettings.isCategoryEnabled(this.cosmeticPickerTab.cosmeticCategory));
                  break;
               case ITEMS:
                  CosmeticsSettings.setCosmeticsEnabled2(!CosmeticsSettings.getEnabled2());
            }

            this.saveCosmeticsConfig();
            return true;
         } else {
            if (this.cosmeticTab != CosmeticsPicker.CosmeticTab.ITEMS) {
               float var20 = this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() + TEXT_248;
               float var28 = this.clickGuiScreen.getGuiY() + this.clickGuiScreen.getGuiHeight() - TEXT_249;
               if (this.isInside(var1, var2, var20, var28, TEXT_250, TEXT_251)) {
                  CosmeticsSettings.setShowSelf(!CosmeticsSettings.getEnabled3());
                  this.saveCosmeticsConfig();
                  return true;
               }

               if (this.isInside(var1, var2, var20, var28 + TEXT_252, TEXT_253, TEXT_254)) {
                  CosmeticsSettings.setEnabled(!CosmeticsSettings.getEnabled4());
                  this.saveCosmeticsConfig();
                  return true;
               }

               if (this.isInside(var1, var2, var20, var28 + TEXT_255, TEXT_256, TEXT_257)) {
                  CosmeticsSettings.setEnabled7(!CosmeticsSettings.getEnabled5());
                  this.saveCosmeticsConfig();
                  return true;
               }
            }

            if (this.cosmeticTab == CosmeticsPicker.CosmeticTab.ITEMS) {
               float var21 = this.clickGuiScreen.getGuiY() + TEXT_258;
               float var29 = TEXT_259;
               float var13 = TEXT_260;

               for (int var14 = 0; var14 < CosmeticsPicker.WeaponSkinGroup.values().length; var14++) {
                  if (this.isInside(var1, var2, var17 + var14 * (var29 + var13), var21, var29, TEXT_261)) {
                     CosmeticsPicker.WeaponSkinGroup var15 = CosmeticsPicker.WeaponSkinGroup.values()[var14];
                     if (this.weaponSkinGroup != var15) {
                        this.weaponSkinGroup = var15;
                        this.clickGuiScreen.resetGuiScroll();
                     }

                     return true;
                  }
               }
            } else if (this.cosmeticTab == CosmeticsPicker.CosmeticTab.FURRY) {
               float var22 = this.clickGuiScreen.getGuiY() + TEXT_262;
               float var30 = this.getScrollRatio2();
               float var36 = TEXT_263;
               CosmeticsPicker.CosmeticPickerTab[] var37 = CosmeticsPicker.CosmeticPickerTab.values();

               for (int var38 = 0; var38 < var37.length; var38++) {
                  if (this.isInside(var1, var2, var17 + var38 * (var30 + var36), var22, var30, TEXT_264)) {
                     CosmeticsPicker.CosmeticPickerTab var16 = var37[var38];
                     if (this.cosmeticPickerTab != var16) {
                        this.cosmeticPickerTab = var16;
                        this.enabled4 = true;
                        this.clickGuiScreen.resetGuiScroll();
                     }

                     return true;
                  }
               }
            }

            if (!this.isHovered(var1, var2)) {
               return false;
            }

            switch (this.cosmeticTab) {
               case HATS:
                  List var27 = this.cosmeticEntryList;

                  for (int var35 = 0; var35 < var27.size(); var35++) {
                     if (this.isInside(var1, var2, this.getItemX(var17, var35), this.getItemY(var35, var18), this.getScrollRatio(), TEXT_267)) {
                        CosmeticsSettings.setHat(((CosmeticEntry)var27.get(var35)).key());
                        this.saveCosmeticsConfig();
                        return true;
                     }
                  }

                  if (this.handleClick(var1, var2, var17, var18, CosmeticCategory.HATS, var27.size())) {
                     return true;
                  }
                  break;
               case MASKS:
                  EmoteFace[] var26 = EmoteFace.values();

                  for (int var34 = 0; var34 < var26.length; var34++) {
                     if (this.isInside(var1, var2, this.getItemX(var17, var34), this.getItemY(var34, var18), this.getScrollRatio(), TEXT_266)) {
                        CosmeticsSettings.setEmoteFace(var26[var34]);
                        this.saveCosmeticsConfig();
                        return true;
                     }
                  }

                  if (this.handleClick(var1, var2, var17, var18, CosmeticCategory.MASKS, var26.length)) {
                     return true;
                  }
                  break;
               case WINGS:
                  WingVariant[] var25 = WingVariant.values();

                  for (int var33 = 0; var33 < var25.length; var33++) {
                     if (this.isInside(var1, var2, this.getItemX(var17, var33), this.getItemY(var33, var18), this.getScrollRatio(), TEXT_265)) {
                        CosmeticsSettings.setWingVariant(var25[var33]);
                        this.saveCosmeticsConfig();
                        return true;
                     }
                  }

                  if (this.handleClick(var1, var2, var17, var18, CosmeticCategory.WINGS, var25.length)) {
                     return true;
                  }
                  break;
               case BACKPACKS:
                  DyeColor[] var24 = DyeColor.values();

                  for (int var32 = 0; var32 < var24.length; var32++) {
                     if (this.isInside(var1, var2, this.getItemX(var17, var32), this.getItemY(var32, var18), this.getScrollRatio(), TEXT_269)) {
                        CosmeticsSettings.setDyeColor(var24[var32]);
                        this.saveCosmeticsConfig();
                        return true;
                     }
                  }

                  if (this.handleClick(var1, var2, var17, var18, CosmeticCategory.BACKPACKS, var24.length)) {
                     return true;
                  }
                  break;
               case PETS:
                  if (this.handleClick(var1, var2, var17, var18, CosmeticCategory.PETS, 0)) {
                     return true;
                  }
                  break;
               case FURRY:
                  if (this.handleClick(var1, var2, var17, var18, this.cosmeticPickerTab.cosmeticCategory, 0)) {
                     return true;
                  }
                  break;
               case ITEMS:
                  WeaponSkin[] var23 = this.getWeaponSkins();

                  for (int var31 = 0; var31 < var23.length; var31++) {
                     if (this.isInside(var1, var2, this.getItemX(var17, var31), this.getItemY(var31, var18), this.getScrollRatio(), TEXT_268)) {
                        if (this.weaponSkinGroup == CosmeticsPicker.WeaponSkinGroup.MACE) {
                           CosmeticsSettings.setWeaponSkin3(var23[var31]);
                        } else {
                           CosmeticsSettings.setWeaponSkin(var23[var31]);
                        }

                        this.saveCosmeticsConfig();
                        return true;
                     }
                  }
            }

            return false;
         }
      }
   }

   private float getItemX(float var1, int var2) {
      int var3 = this.counts[var2];
      return var3 < 0 ? Float.NaN : var1 + var3 % 3 * (this.getScrollRatio() + TEXT_310);
   }

   private void drawTrimmedText(String var1, float var2, float var3, boolean var4) {
      var1 = Translator.translate(var1);
      String var5 = var1;

      while (var5.length() > 1 && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5 + "", 12) > this.getScrollRatio() - TEXT_316) {
         var5 = var5.substring(0, var5.length() - 1);
      }

      if (!var5.equals(var1)) {
         var5 = var5 + "";
      }

      RenderContext.drawText(Fonts.getMediumFontPacket(), var5, var2 + TEXT_317, var3 + TEXT_318, 12, var4 ? this.count5 : this.count6);
   }

   public void close() {
      this.enabled2 = false;
      this.enabled3 = false;
   }

   private void drawTabIcon(CosmeticsPicker.CosmeticTab var1, float var2, float var3, float var4, int var5) {
      if (var1 == CosmeticsPicker.CosmeticTab.ITEMS) {
         this.drawCenteredText(TEXT_175, var2, var3, TEXT_176, TEXT_177, Math.round(var4), var5);
      } else {
         RenderContext.drawTexturedRect(var2, var3, TEXT_178, TEXT_179, 0.0F, var5, IdentifierFactory.getImageIdentifier(this.getTabIcon(var1) + ""));
      }
   }

   public float getContentHeight() {
      this.selectCategory();
      int var1 = (this.count15 + 3 - 1) / 3;
      return this.getTabWidth() - TEXT_271 + var1 * TEXT_272 - (var1 == 0 ? 0.0F : TEXT_273) + TEXT_274;
   }

   private String getTabIcon(CosmeticsPicker.CosmeticTab var1) {
      return switch (var1) {
         case HATS -> "gui/" + HAT;
         case MASKS -> "gui/" + MASK;
         case WINGS -> "gui/" + WINGS;
         case BACKPACKS -> "gui/" + BACKPACK;
         case PETS -> "gui/" + PETS;
         case FURRY -> "gui/" + FURRY;
         case ITEMS -> "gui/backpack";
      };
   }

   private void render(GuiGraphicsExtractor var1, float var2, float var3) {
      float var4 = this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() + TEXT_95;
      float var5 = this.clickGuiScreen.getGuiY();
      float var6 = TEXT_96;
      float var7 = this.clickGuiScreen.getGuiHeight();
      RenderContext.drawRoundedRect5(var4, var5, var6, var7, TEXT_97, this.count7);
      if (ClickGuiConfig.getCount() > 0) {
         RenderContext.drawRoundedRectColored(var4, var5, var6, var7, TEXT_98, TEXT_99, -1);
      }

      RenderContext.drawRoundedRect(var4, var5, var6, var7, TEXT_100, this.count);
      RenderContext.drawRoundedRect(var4, var5, var6, var7, 1.0F, TEXT_101, this.count3);
      RenderContext.drawRoundedRect(var4, var5 + TEXT_102, var6, 1.0F, 0.0F, this.count8);
      this.drawCenteredText(P3, var4 + TEXT_103, var5 + TEXT_104, TEXT_105, TEXT_106, 16, this.count4);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), Translator.translateOrFallback(PREDPROSMOTR, PREVIEW), var4 + TEXT_107, var5 + TEXT_108, 12, this.count5
      );
      if (Minecraft.getInstance().player != null) {
         float var8 = TEXT_109;
         float var9 = var4 + TEXT_110 - var8;
         float var10 = var5 + TEXT_111 - var8;
         float var11 = var4 + var6 - TEXT_112 + var8;
         float var12 = var5 + var7 - TEXT_113 + var8;
         PictureBounds var13 = PictureBounds.fromScreenRect(var9, var10, var11 - var9, var12 - var10);
         value = Math.clamp(RenderContext.getValue() / TEXT_114, 0.0F, 1.0F);
         enabled = true;
         InventoryScreen.extractEntityInInventoryFollowsMouse(
            var1,
            var13.getX1(),
            var13.getY1(),
            var13.getX2(),
            var13.getY2(),
            Math.max(1, Math.round((TEXT_115 + (var7 - TEXT_116) * TEXT_117) * var13.scaleY())),
            1.0F,
            var13.screenX(var2),
            var13.screenY(var3),
            Minecraft.getInstance().player
         );
      }

      if (this.cosmeticTab != CosmeticsPicker.CosmeticTab.ITEMS) {
         float var14 = var4 + TEXT_118;
         float var15 = var6 - TEXT_119;
         float var16 = var5 + var7 - TEXT_120;
         RenderContext.drawRoundedRect(var4 + TEXT_121, var16 - TEXT_122, var6 - TEXT_123, 1.0F, 0.0F, this.count8);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(), Translator.translateOrFallback(POKAZYVAT_KOSMETIKU, SHOW_COSMETICS), var4 + TEXT_124, var16 - TEXT_125, 10, this.count6
         );
         this.renderTab(
            var14,
            var16,
            var15,
            Translator.translate(SELF),
            CosmeticsSettings.getEnabled3(),
            this.animation,
            this.isInside(var2, var3, var14, var16, var15, TEXT_126) ? 1.0F : 0.0F
         );
         this.renderTab(
            var14,
            var16 + TEXT_127,
            var15,
            Translator.translate(FRIENDS),
            CosmeticsSettings.getEnabled4(),
            this.animation2,
            this.isInside(var2, var3, var14, var16 + TEXT_128, var15, TEXT_129) ? 1.0F : 0.0F
         );
         this.renderTab(
            var14,
            var16 + TEXT_130,
            var15,
            Translator.translate(OSTALNYKH),
            CosmeticsSettings.getEnabled5(),
            this.animation3,
            this.isInside(var2, var3, var14, var16 + TEXT_131, var15, TEXT_132) ? 1.0F : 0.0F
         );
      }
   }

   private float getPanelY() {
      return TEXT_309 + this.getContentBottom() - this.getContentOffsetY();
   }

   private void renderButtonBackground(float var1, float var2, boolean var3) {
      RenderContext.drawRoundedRect(var1, var2, this.getScrollRatio(), TEXT_224, TEXT_225, this.count2);
      if (var3) {
         RenderContext.drawRoundedRect(
            var1 + 1.0F,
            var2 + 1.0F,
            this.getScrollRatio() - 2.0F,
            TEXT_226,
            TEXT_227,
            ColorHelper.withAlpha(this.count9, ColorHelper.getAlpha(this.count9) / TEXT_228 * TEXT_229)
         );
      }

      RenderContext.drawRoundedRect(var1, var2, this.getScrollRatio(), TEXT_230, 1.0F, TEXT_231, this.count3);
      RenderContext.drawRoundedRect(var1 + 1.0F, var2 + TEXT_232, this.getScrollRatio() - 2.0F, 1.0F, 0.0F, this.count8);
      this.drawTabIcon(this.cosmeticTab, var1 + TEXT_233, var2 + TEXT_234, TEXT_235, var3 ? this.count4 : this.count6);
      this.renderTooltip(var1 + this.getScrollRatio() - TEXT_236, var2 + TEXT_237, var3 ? 1.0F : 0.0F);
   }

   public void renderPanel(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      this.cacheColors();
      this.selectCategory();
      long var5 = System.currentTimeMillis();
      if (var5 - this.time > TEXT_34) {
         this.animation4.snapTo(0.0F);
      }

      this.time = var5;
      this.animation4.setTargetValue(1.0F);
      float var7 = this.animation4.getValue();
      this.value2 = TEXT_35 * (1.0F - var7);
      float var8 = RenderContext.getValue();
      RenderContext.setValue(var8 * var7 * this.clickGuiScreen.getLayoutContentAlpha(0));
      float var9 = this.clickGuiScreen.getGuiX() + this.getSidebarOffset();
      this.renderBackground();
      this.renderHeader2(var2, var3);
      this.renderHeader(var9, this.clickGuiScreen.getGuiY() + TEXT_36);
      this.renderTab(this.getContentX(), this.getGuiY(), var2, var3);
      this.render(var1, var2, var3);
      if (this.cosmeticTab == CosmeticsPicker.CosmeticTab.FURRY) {
         this.renderTabs(var9, var2, var3);
      }

      if (this.cosmeticTab == CosmeticsPicker.CosmeticTab.ITEMS) {
         this.renderWeaponSkins(var9, var2, var3);
      }

      this.beginScissor(var1, var9, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
      switch (this.cosmeticTab) {
         case HATS:
            this.renderList(var1, var9, var4);
            break;
         case MASKS:
            this.renderEmotes(var1, var9, var4);
            break;
         case WINGS:
            this.renderWingPreview(var1, var9, var4);
            break;
         case BACKPACKS:
            this.renderDyeColors(var1, var9, var4);
            break;
         case PETS:
            this.renderPets(var1, var9, var4);
            break;
         case FURRY:
            this.render17(var1, var9, var4);
            break;
         case ITEMS:
            this.renderWeaponSkins(var1, var9, var4);
      }

      this.endScissor(var1);
      if (this.count15 == 0) {
         this.drawCenteredText(
            Translator.translateOrFallback(NONE_NE_NAYDENO, NO_COSMETICS_FOUND), var9 + this.getContentRight() * TEXT_37, this.clickGuiScreen.getGuiY() + this.getTabWidth() + TEXT_38, 14, this.count5
         );
         this.drawCenteredText(
            Translator.translateOrFallback(POPROBUYTE_OTHER_NAME, TRY_DIFFERENT_NAME), var9 + this.getContentRight() * TEXT_39, this.clickGuiScreen.getGuiY() + this.getTabWidth() + TEXT_40, 11, this.count6
         );
      }

      this.handleScroll(var9, var4);
      RenderContext.setValue(var8);
   }

   public float getContentBottom() {
      return this.clickGuiScreen.getGuiHeight() - TEXT_275;
   }

   private void renderHeader2(float var1, float var2) {
      float var3 = this.clickGuiScreen.getGuiX();
      float var4 = this.clickGuiScreen.getGuiY();
      RenderContext.drawTooltip(
         Fonts.getIconFontPacket(),
         ColorHelper.toGradientText(P),
         var3 + this.clickGuiScreen.getSidebarWidth() * TEXT_52 - RenderContext.measureTextWidth(Fonts.getIconFontPacket(), P2, 30) * TEXT_53 + 2.0F,
         var4 + TEXT_54,
         30,
         -1
      );
      float var5 = this.clickGuiScreen.getSidebarLabelAlpha();
      float var6 = RenderContext.getValue();
      if (var5 > TEXT_55) {
         RenderContext.pushClipRect(
            var3 + TEXT_56, var4 + TEXT_57, Math.max(0.0F, this.clickGuiScreen.getSidebarWidth() - TEXT_58), this.clickGuiScreen.getGuiHeight() - TEXT_59
         );
         RenderContext.setValue(var6 * var5);
         int var7 = ThemeManager.getThemeColor2(ThemeColor.CATEGORY_SURTEST);
         RenderContext.drawText(Fonts.getMediumFontPacket(), Translator.translateOrFallback(MAIN, MAIN2), var3 + TEXT_60, var4 + TEXT_61, 11, var7);
         RenderContext.drawText(Fonts.getMediumFontPacket(), Translator.translateOrFallback(COMMON, COMMON2), var3 + TEXT_62, var4 + TEXT_63, 11, var7);
         RenderContext.drawText(Fonts.getMediumFontPacket(), Translator.translateOrFallback(OTHER, OTHER2), var3 + TEXT_64, var4 + TEXT_65, 11, var7);
         RenderContext.setValue(var6);
         RenderContext.popState();
      }

      CosmeticsPicker.CosmeticTab[] var15 = CosmeticsPicker.CosmeticTab.values();

      for (CosmeticsPicker.CosmeticTab var11 : var15) {
         float var12 = this.getTabOffset(var11, var4);
         CategoryAnimation var13 = this.map8.computeIfAbsent(var11, var1x -> new CategoryAnimation(var1x == this.cosmeticTab ? 1.0F : 0.0F, TEXT_326));
         var13.setTargetValue(var11 == this.cosmeticTab ? 1.0F : 0.0F);
         float var14 = var13.getValue();
         if (var14 > TEXT_66) {
            RenderContext.drawRoundedRect(
               var3 + TEXT_67,
               var12,
               this.getSidebarWidth(),
               TEXT_68,
               TEXT_69,
               ColorHelper.withAlpha(this.count9, ColorHelper.getAlpha(this.count9) / TEXT_70 * var14)
            );
         }

         this.drawTabIcon(var11, var3 + TEXT_71, var12 + TEXT_72, TEXT_73, ColorHelper.lerpColor(this.count13, this.count4, var14));
         if (var5 > TEXT_74) {
            RenderContext.pushClipRect(var3 + TEXT_75, var12, Math.max(0.0F, this.clickGuiScreen.getSidebarWidth() - TEXT_76), TEXT_77);
            RenderContext.setValue(var6 * var5);
            RenderContext.drawText(
               Fonts.getMediumFontPacket(),
               Translator.translate(var11.text),
               var3 + TEXT_78,
               var12 + TEXT_79,
               13,
               ColorHelper.lerpColor(this.count13, this.count12, var14)
            );
            RenderContext.setValue(var6);
            RenderContext.popState();
         }
      }

      this.renderToggle(var3 + TEXT_80, var4 + this.clickGuiScreen.getGuiHeight() - TEXT_81, var1, var2);
   }

   private void beginScissor(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      RenderContext.setColor(var2, var3, var4, var5);
      PictureBounds var6 = PictureBounds.fromScreenRect(var2, var3, var4, var5);
      var1.enableScissor(var6.getX1(), var6.getY1(), var6.getX2(), var6.getY2());
   }

   public CosmeticsPicker(ClickGuiScreen var1) {
      this.animation = new CategoryAnimation(1.0F, TEXT_16, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(1.0F, TEXT_17, EasingCurves.doubleTransform6);
      this.animation3 = new CategoryAnimation(1.0F, TEXT_18, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_19, EasingCurves.doubleTransform6);
      this.cosmeticTab = CosmeticsPicker.CosmeticTab.WINGS;
      this.weaponSkinGroup = CosmeticsPicker.WeaponSkinGroup.SWORDS;
      this.cosmeticPickerTab = CosmeticsPicker.CosmeticPickerTab.EARS;
      this.text3 = "";
      this.enabled4 = true;
      this.counts = new int[0];
      this.cosmeticEntryList = List.of();
      this.petCosmeticList = List.of();
      this.clickGuiScreen = var1;
   }

   private boolean isInside(float var1, float var2, float var3, float var4, float var5, float var6) {
      return var1 >= var3 && var1 <= var3 + var5 && var2 >= var4 && var2 <= var4 + var6;
   }

   private void drawCenteredText(String var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      float var8 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), var1, var6);
      float var9 = RenderContext.getRightAlignedX(Fonts.getIconFontPacket(), var1, var3 + var5 * TEXT_206, var6);
      RenderContext.drawText(Fonts.getIconFontPacket(), var1, var2 + (var4 - var8) * TEXT_207, var9, var6, var7);
   }

   private String trimToWidth(String var1, float var2) {
      if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, 10) <= var2) {
         return var1;
      }

      int var3 = var1.length();

      while (var3 > 0 && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1.substring(0, var3) + "", 10) > var2) {
         var3 = var1.offsetByCodePoints(var3, -1);
      }

      return var1.substring(0, var3) + "";
   }

   private float getTabWidth() {
      return this.cosmeticTab != CosmeticsPicker.CosmeticTab.ITEMS && this.cosmeticTab != CosmeticsPicker.CosmeticTab.FURRY
         ? TEXT_306
         : TEXT_305;
   }

   private void renderTab(float var1, float var2, float var3, String var4, boolean var5, CategoryAnimation var6, float var7) {
      var6.setTargetValue(var5 ? 1.0F : 0.0F);
      float var8 = Math.clamp(var6.getValue(), 0.0F, 1.0F);
      this.renderScrollbar(var1, var2, var3, TEXT_147, TEXT_148, 0.0F, var7);
      this.renderTooltip(var1 + TEXT_149, var2 + TEXT_150, var8);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         var4,
         var1 + TEXT_151,
         var2 + TEXT_152,
         11,
         ColorHelper.lerpColor(this.count6, this.count5, Math.max(var8, var7 * TEXT_153))
      );
   }

   private float getGuiY() {
      return this.clickGuiScreen.getGuiY() + TEXT_32;
   }

   private boolean isHovered(float var1) {
      return var1 + TEXT_312 >= this.clickGuiScreen.getGuiY() + this.getContentOffsetY() && var1 <= this.clickGuiScreen.getGuiY() + TEXT_313 + this.getContentBottom();
   }

   private <T> float getAnimatedValue(Map<T, CategoryAnimation> var1, T var2, boolean var3) {
      CategoryAnimation var4 = var1.computeIfAbsent(var2, var1x -> new CategoryAnimation(var3 ? 1.0F : 0.0F, TEXT_319, EasingCurves.doubleTransform6));
      var4.setTargetValue(var3 ? 1.0F : 0.0F);
      return var4.getValue();
   }

   private float getContentX() {
      return this.clickGuiScreen.getGuiX() + this.clickGuiScreen.getGuiWidth() - TEXT_31 - this.getTabHeight();
   }

   private void drawCenteredText(String var1, float var2, float var3, int var4, int var5) {
      float var6 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var4);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var1, var2 - var6 / 2.0F, var3, var4, var5);
   }

   private float getSidebarWidth() {
      return this.clickGuiScreen.getSidebarWidth() - TEXT_21;
   }

   private void renderToggle(float var1, float var2, float var3, float var4) {
      boolean var5 = switch (this.cosmeticTab) {
         case HATS -> CosmeticsSettings.getEnabled6();
         case MASKS -> CosmeticsSettings.getEnabled7();
         case WINGS -> CosmeticsSettings.getEnabled();
         case BACKPACKS -> CosmeticsSettings.getEnabled8();
         case PETS -> CosmeticsSettings.getEnabled9();
         case FURRY -> CosmeticsSettings.isCategoryEnabled(this.cosmeticPickerTab.cosmeticCategory);
         case ITEMS -> CosmeticsSettings.getEnabled2();
      };
      String var6 = var5 ? Translator.translateOrFallback(VKLYUCHENO, ENABLED) : Translator.translateOrFallback(VYKLYUCHENO, DISABLED);
      CategoryAnimation var7 = this.map9
         .computeIfAbsent(this.cosmeticTab, var1x -> new CategoryAnimation(var5 ? 1.0F : 0.0F, TEXT_325, EasingCurves.doubleTransform6));
      CategoryAnimation var8 = this.map10.computeIfAbsent(this.cosmeticTab, var0 -> new CategoryAnimation(0.0F, TEXT_324, EasingCurves.doubleTransform6));
      var7.setTargetValue(var5 ? 1.0F : 0.0F);
      var8.setTargetValue(this.isInside(var3, var4, var1, var2, this.getSidebarX(), TEXT_133) ? 1.0F : 0.0F);
      float var9 = Math.clamp(var7.getValue(), 0.0F, 1.0F);
      float var10 = var8.getValue();
      this.renderScrollbar(var1, var2, this.getSidebarX(), TEXT_134, TEXT_135, 0.0F, var10);
      float var11 = this.clickGuiScreen.getSidebarLabelAlpha();
      float var12 = RenderContext.getValue();
      if (var11 > TEXT_136) {
         RenderContext.pushClipRect(var1 + TEXT_137, var2, Math.max(0.0F, this.getSidebarX() - TEXT_138), TEXT_139);
         RenderContext.setValue(var12 * var11);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(),
            var6,
            var1 + TEXT_140,
            var2 + TEXT_141,
            11,
            ColorHelper.lerpColor(this.count6, this.count5, Math.max(var9, var10 * TEXT_142))
         );
         RenderContext.setValue(var12);
         RenderContext.popState();
      }

      float var13 = var1 + (this.getSidebarX() - TEXT_143) * TEXT_144;
      this.renderColorSlider(var13 + (var1 + this.getSidebarX() - TEXT_145 - var13) * var11, var2 + TEXT_146, var9);
   }

   private void renderTab(float var1, float var2, float var3, float var4) {
      this.renderScrollbar(
         var1, var2, this.getTabHeight(), TEXT_276, TEXT_277, this.enabled2 ? TEXT_278 : 0.0F, this.isInside(var3, var4, var1, var2, this.getTabHeight(), TEXT_279) ? 1.0F : 0.0F
      );
      this.drawCenteredText(T, var1 + TEXT_280, var2 + TEXT_281, TEXT_282, TEXT_283, 11, this.count4);
      float var5 = var1 + TEXT_284;
      float var6 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text3, 11);
      float var7 = this.getTabHeight() - TEXT_285;
      float var8 = this.enabled2 ? Math.max(0.0F, var6 - var7 + 2.0F) : 0.0F;
      RenderContext.setColor(var5, var2 + TEXT_286, var7, TEXT_287);
      if (this.enabled3 && !this.text3.isEmpty()) {
         RenderContext.drawRoundedRect(var5 - var8, var2 + TEXT_288, var6, TEXT_289, 2.0F, ColorHelper.withAlpha(this.count4, TEXT_290));
      }

      RenderContext.drawText(
         Fonts.getMediumFontPacket(),
         this.text3.isEmpty() ? Translator.translateOrFallback(SEARCH_KATEGORII, SEARCH_CATEGORY) : this.text3,
         var5 - var8,
         var2 + TEXT_291,
         11,
         this.text3.isEmpty() ? this.count6 : this.count5
      );
      if (this.enabled2 && !this.enabled3 && System.currentTimeMillis() % TEXT_292 < TEXT_293) {
         RenderContext.drawRoundedRect(var5 + var6 - var8, var2 + TEXT_294, 1.0F, TEXT_295, 0.0F, this.count4);
      }

      RenderContext.disable();
      if (!this.text3.isEmpty()) {
         this.drawCenteredText(TEXT_296, var1 + this.getTabHeight() - TEXT_297, var2 + TEXT_298, TEXT_299, TEXT_300, 9, this.count6);
      }
   }

   private void render17(GuiGraphicsExtractor var1, float var2, float var3) {
      this.manager.clear();
      this.renderCosmeticGrid(var2, var3, this.cosmeticPickerTab.cosmeticCategory, 0);
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private void renderColorSlider(float var1, float var2, float var3) {
      float var4 = Math.clamp(var3, 0.0F, 1.0F);
      int var5 = ColorHelper.lerpColor(this.count11, this.count10, var4);
      RenderContext.drawRoundedRect(var1, var2, TEXT_155, TEXT_156, TEXT_157, var5);
      RenderContext.drawRoundedRect(
         var1 + TEXT_158 + TEXT_159 * var4, var2 + TEXT_160, TEXT_161, TEXT_162, TEXT_163, ColorHelper.lerpColor(this.count6, this.count12, var4)
      );
   }

   public boolean onKeyPressed(int var1, int var2) {
      boolean var3 = (var2 & 2) != 0;
      if (var1 == 70 && var3) {
         this.enabled2 = true;
         this.enabled3 = !this.text3.isEmpty();
         return true;
      }

      if (!this.enabled2) {
         return false;
      }

      if (var1 == 256 || var1 == 257 || var1 == 335 || var1 == 258) {
         this.close();
      } else if (var1 == 65 && var3) {
         this.enabled3 = !this.text3.isEmpty();
      } else if (var1 == 86 && var3) {
         this.appendChatText(Minecraft.getInstance().keyboardHandler.getClipboard());
      } else if (var1 == 259) {
         if (this.enabled3 || var3) {
            this.setSearchText("");
         } else if (!this.text3.isEmpty()) {
            this.setSearchText(this.text3.substring(0, this.text3.offsetByCodePoints(this.text3.length(), -1)));
         }

         this.enabled3 = false;
      } else if (var1 == 261) {
         this.setSearchText("");
         this.enabled3 = false;
      }

      return true;
   }

   private void renderWeaponSkins(GuiGraphicsExtractor var1, float var2, float var3) {
      WeaponSkin[] var4 = this.getWeaponSkins();

      for (int var5 = 0; var5 < var4.length; var5++) {
         WeaponSkin var6 = var4[var5];
         float var7 = this.getItemX(var2, var5);
         float var8 = this.getItemY(var5, var3);
         if (this.isHovered(var8)) {
            boolean var9 = this.weaponSkinGroup == CosmeticsPicker.WeaponSkinGroup.MACE;
            boolean var10 = (var9 ? CosmeticsSettings.getWeaponSkin2() : CosmeticsSettings.getWeaponSkin3()) == var6;
            float var11 = this.getAnimatedValue(var9 ? this.map5 : this.map4, var6, var10);
            this.renderButtonBackground(var7, var8, var10);
            this.renderWeaponSkin(var6, var9, var7 + TEXT_195, var8 + TEXT_196, this.getContentHeight2(), TEXT_197, TEXT_198 + var11 * TEXT_199);
            String var12 = var6.getText();
            this.drawTrimmedText(var12, var7, var8, var10);
         }
      }
   }

   private float getTabHeight() {
      return Math.min(TEXT_29, this.getContentRight() * TEXT_30);
   }

   private void endScissor(GuiGraphicsExtractor var1) {
      var1.disableScissor();
      RenderContext.disable();
   }

   private float getScrollRatio() {
      return (this.getContentRight() - TEXT_24) / TEXT_25;
   }

   private void renderTooltip(float var1, float var2, float var3) {
      RenderContext.drawRoundedRect(var1, var2, TEXT_164, TEXT_165, TEXT_166, ColorHelper.lerpColor(this.count11, this.count10, var3));
      RenderContext.drawRoundedRect(var1, var2, TEXT_167, TEXT_168, 1.0F, TEXT_169, this.count3);
      if (var3 > TEXT_170) {
         this.drawCenteredText(TEXT_171, var1 + TEXT_172, var2 + 1.0F, TEXT_173, TEXT_174, 8, ColorHelper.withAlpha(this.count5, var3));
      }
   }

   private float getContentOffsetY() {
      return TEXT_307 + this.getTabWidth() - TEXT_308;
   }

   private void renderWeaponSkin(WeaponSkin var1, boolean var2, float var3, float var4, float var5, float var6, float var7) {
      if (!(var7 <= TEXT_238)) {
         ItemStack var8 = new ItemStack(var2 ? Items.MACE : Items.DIAMOND_SWORD);
         var8.set(DataComponents.ITEM_MODEL, var1.getIdentifier());
         float var9 = RenderContext.getValue();
         RenderContext.setValue(var9 * var7);

         try {
            RenderContext.drawItem(var8, var3, var4, var5, var6);
         } finally {
            RenderContext.setValue(var9);
         }
      }
   }

   private void renderList(GuiGraphicsExtractor var1, float var2, float var3) {
      this.manager.clear();
      List var4 = this.cosmeticEntryList;

      for (int var5 = 0; var5 < var4.size(); var5++) {
         CosmeticEntry var6 = (CosmeticEntry)var4.get(var5);
         float var7 = this.getItemX(var2, var5);
         float var8 = this.getItemY(var5, var3);
         if (this.isHovered(var8)) {
            boolean var9 = !CosmeticsSettings.isCategoryEnabled2(CosmeticCategory.HATS) && CosmeticsSettings.getText().equals(var6.key());
            float var10 = this.getAnimatedValue(this.map3, var6.key(), var9);
            this.renderButtonBackground(var7, var8, var9);
            float var11 = (TEXT_190 + var10 * TEXT_191) * this.clickGuiScreen.getGuiAlpha() * this.animation4.getValue() * this.clickGuiScreen.getLayoutContentAlpha(0);
            this.manager.addPreviewSlot(var6, var7 + TEXT_192, var8 + TEXT_193, this.getContentHeight2(), TEXT_194, var11);
            this.drawTrimmedText(var6.displayName(), var7, var8, var9);
         }
      }

      this.renderCosmeticGrid(var2, var3, CosmeticCategory.HATS, var4.size());
      this.manager.renderPreviews(var1, var2, this.clickGuiScreen.getGuiY() + this.getContentOffsetY(), this.getContentRight(), this.getPanelY());
   }

   private float getSidebarOffset() {
      return this.clickGuiScreen.getSidebarWidth() + TEXT_22;
   }

   private void renderWeaponSkins(float var1, float var2, float var3) {
      float var4 = this.clickGuiScreen.getGuiY() + TEXT_200;
      float var5 = TEXT_201;
      float var6 = TEXT_202;

      for (int var7 = 0; var7 < CosmeticsPicker.WeaponSkinGroup.values().length; var7++) {
         CosmeticsPicker.WeaponSkinGroup var8 = CosmeticsPicker.WeaponSkinGroup.values()[var7];
         float var9 = var1 + var7 * (var5 + var6);
         boolean var10 = this.weaponSkinGroup == var8;
         boolean var11 = this.isInside(var2, var3, var9, var4, var5, TEXT_203);
         CategoryAnimation var12 = this.map11
            .computeIfAbsent(var8, var1x -> new CategoryAnimation(var10 ? 1.0F : 0.0F, TEXT_323, EasingCurves.doubleTransform6));
         CategoryAnimation var13 = this.map12.computeIfAbsent(var8, var0 -> new CategoryAnimation(0.0F, TEXT_322, EasingCurves.doubleTransform6));
         var12.setTargetValue(var10 ? 1.0F : 0.0F);
         var13.setTargetValue(var11 ? 1.0F : 0.0F);
         this.renderScrollbar(var9, var4, var5, TEXT_204, TEXT_205, var12.getValue(), var13.getValue());
         this.drawCenteredText(
            var9,
            var4,
            var5,
            var8 == CosmeticsPicker.WeaponSkinGroup.SWORDS
               ? Translator.translateOrFallback(MECHI, SWORDS)
               : Translator.translateOrFallback(BULAVA, MACE),
            var12.getValue(),
            var13.getValue()
         );
      }
   }

   private enum WeaponSkinGroup {
      SWORDS,
      MACE;
   }

   private enum CosmeticTab {
      HATS("Шляпы"),
      MASKS("Маски"),
      WINGS("Крылья"),
      BACKPACKS("Рюкзаки"),
      PETS("Питомцы"),
      FURRY("Фурри"),
      ITEMS("SkinChanger");

      public final String text;

      CosmeticTab(String var3) {
         this.text = var3;
      }
   }

   private enum CosmeticPickerTab {
      EARS("Ушки", CosmeticCategory.EARS),
      TAILS("Хвостики", CosmeticCategory.TAILS),
      PAWS("Лапки", CosmeticCategory.PAWS),
      STOCKINGS("Чулочки", CosmeticCategory.STOCKINGS),
      HEADS("Головы", CosmeticCategory.HEADS);

      public final String text2;
      public final CosmeticCategory cosmeticCategory;

      CosmeticPickerTab(String var3, CosmeticCategory var4) {
         this.text2 = var3;
         this.cosmeticCategory = var4;
      }
   }
}
