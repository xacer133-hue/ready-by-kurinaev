package dev.dimasik.client.ui.screen;

import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.AccountConfig;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.mixin.MinecraftMixin_2;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.User;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class Screen_2 extends Screen implements MinecraftAccess {
   private static final float TEXT_7 = 799.0F;
   private static final float TEXT_8 = 437.0F;
   private static final float TEXT_9 = 175.0F;
   private static final float TEXT_10 = 177.0F;
   private static final float TEXT_11 = 48.0F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 14.0F;
   private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(Screen_2.DD_MM_YYYY);
   private static final String[] texts = new String[]{
      Screen_2.SILENT,
      Screen_2.NIGHT,
      Screen_2.VOID,
      Screen_2.LUNAR,
      Screen_2.NEON,
      Screen_2.FROST,
      Screen_2.SHADOW,
      Screen_2.PIXEL,
      Screen_2.NOVA,
      Screen_2.DARK,
      Screen_2.WILD,
      Screen_2.GHOST,
      Screen_2.CRIMSON,
      Screen_2.AERO,
      Screen_2.CYBER,
      Screen_2.VELVET
   };
   private static final String[] texts2 = new String[]{
      Screen_2.FOX,
      Screen_2.SOUL,
      Screen_2.BYTE,
      Screen_2.RAVEN,
      Screen_2.WOLF,
      Screen_2.BLOOM,
      Screen_2.STORM,
      Screen_2.ECHO,
      Screen_2.FLAME,
      Screen_2.BLADE,
      Screen_2.MIST,
      Screen_2.VIPER,
      Screen_2.COMET,
      Screen_2.SHADE,
      Screen_2.PULSE,
      Screen_2.DREAM
   };
   private final Screen screen;
   private final AccountConfig accountConfig = new AccountConfig();
   private final List<Screen_2.AltAccountEntry> altAccountEntryList = new ArrayList<>();
   private final CategoryAnimation animation7;
   private final CategoryAnimation animation8;
   private final CategoryAnimation animation9;
   private final CategoryAnimation animation10;
   private final CategoryAnimation[] animations;
   private final CategoryAnimation[] animations2;
   private String text3;
   private String text4;
   private boolean enabled4;
   private boolean enabled5;
   private boolean enabled6;
   private long time2;
   private long time3;
   private long time4;
   private float value3;
   private float value4;
   private long time5;
   private float value5;
   private float value6;
   private static final String ACCOUNT_MANAGER = "Account Manager";
   private static final float TEXT_14 = 5.5F;
   private static final float TEXT_15 = 9.0F;
   private static final float TEXT_16 = 8.0F;
   private static final float TEXT_17 = 8.0F;
   private static final float TEXT_18 = 9.0F;
   private static final float TEXT_19 = 9.0F;
   private static final float TEXT_20 = 9.0F;
   private static final float TEXT_21 = 13.0F;
   private static final float TEXT_22 = 13.0F;
   private static final float TEXT_23 = 13.0F;
   private static final float TEXT_24 = 799.0F;
   private static final float TEXT_25 = 0.5F;
   private static final float TEXT_26 = 437.0F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.016666668F;
   private static final float value7 = 1.0E9F;
   private static final float TEXT_29 = 0.05F;
   private static final float TEXT_30 = 18.0F;
   private static final float TEXT_31 = 0.05F;
   private static final float TEXT_32 = 10.0F;
   private static final float TEXT_33 = 210.0F;
   private static final float TEXT_34 = 46.0F;
   private static final float TEXT_35 = 0.94F;
   private static final float TEXT_36 = 0.06F;
   private static final float TEXT_37 = 799.0F;
   private static final float TEXT_38 = 437.0F;
   private static final float TEXT_39 = 255.0F;
   private static final float TEXT_40 = 799.0F;
   private static final float TEXT_41 = 437.0F;
   private static final float TEXT_42 = 0.01F;
   private static final float TEXT_43 = 24.0F;
   private static final float TEXT_44 = 799.0F;
   private static final float TEXT_45 = 437.0F;
   private static final float TEXT_46 = 30.0F;
   private static final float TEXT_47 = 799.0F;
   private static final float TEXT_48 = 437.0F;
   private static final double TEXT_49 = 25.0;
   private static final float TEXT_50 = 174.0F;
   private static final float TEXT_51 = 99.0F;
   private static final float TEXT_52 = 23.0F;
   private static final float TEXT_53 = 23.0F;
   private static final float TEXT_54 = 51.0F;
   private static final float TEXT_55 = 799.0F;
   private static final float TEXT_56 = 437.0F;
   private static final float TEXT_57 = 175.0F;
   private static final float TEXT_58 = 436.0F;
   private static final float TEXT_59 = 100.0F;
   private static final float TEXT_60 = 174.0F;
   private static final String ACCOUNTS = "accounts";
   private static final float TEXT_61 = 71.0F;
   private static final float TEXT_62 = 37.0F;
   private static final float TEXT_63 = 34.0F;
   private static final float TEXT_64 = 34.0F;
   private static final String ACCOUNT_CREATE = "Account Create";
   private static final float TEXT_65 = 45.0F;
   private static final float TEXT_66 = 110.0F;
   private static final float TEXT_67 = 255.0F;
   private static final float TEXT_68 = 11.0F;
   private static final float TEXT_69 = 130.0F;
   private static final double TEXT_70 = 120.0;
   private static final double TEXT_71 = 30.0;
   private static final float TEXT_72 = 120.0F;
   private static final float TEXT_73 = 30.0F;
   private static final float TEXT_74 = 4.0F;
   private static final float TEXT_75 = 10.0F;
   private static final float TEXT_76 = 255.0F;
   private static final float TEXT_77 = 33.0F;
   private static final float TEXT_78 = 22.0F;
   private static final float TEXT_79 = 190.0F;
   private static final float TEXT_80 = 120.0F;
   private static final float TEXT_81 = 30.0F;
   private static final float TEXT_82 = 0.5F;
   private static final float TEXT_83 = 10.0F;
   private static final String WRITE_NICK = "Write nick...";
   private static final float TEXT_84 = 255.0F;
   private static final float TEXT_85 = 255.0F;
   private static final float TEXT_86 = 9.0F;
   private static final float TEXT_87 = 4.0F;
   private static final float TEXT_88 = 102.0F;
   private static final float TEXT_89 = 22.0F;
   private static final float TEXT_90 = 10.0F;
   private static final float TEXT_91 = 8.0F;
   private static final long TEXT_92 = 500L;
   private static final long TEXT_93 = 2L;
   private static final float TEXT_94 = 10.0F;
   private static final float TEXT_95 = 7.0F;
   private static final float TEXT_96 = 16.0F;
   private static final String OTHER = "Other";
   private static final float TEXT_97 = 70.0F;
   private static final float TEXT_98 = 169.0F;
   private static final float TEXT_99 = 255.0F;
   private static final String GENERATE_RANDOM = "Generate random";
   private static final float TEXT_100 = 189.0F;
   private static final String RANDOM = "random";
   private static final String CLEAR_ALL = "Clear all";
   private static final float TEXT_101 = 223.0F;
   private static final String TRASH = "trash";
   private static final float TEXT_102 = 135.0F;
   private static final float TEXT_103 = 130.0F;
   private static final double TEXT_104 = 30.0;
   private static final double TEXT_105 = 30.0;
   private static final float TEXT_106 = 30.0F;
   private static final float TEXT_107 = 30.0F;
   private static final float TEXT_108 = 4.0F;
   private static final float TEXT_109 = 10.0F;
   private static final float TEXT_110 = 255.0F;
   private static final float TEXT_111 = 30.0F;
   private static final float TEXT_112 = 30.0F;
   private static final float TEXT_113 = 0.5F;
   private static final float TEXT_114 = 10.0F;
   private static final float TEXT_115 = 33.0F;
   private static final float TEXT_116 = 18.0F;
   private static final float TEXT_117 = 12.0F;
   private static final float TEXT_118 = 1.5F;
   private static final String ADD = "add";
   private static final float TEXT_119 = 30.0F;
   private static final float TEXT_120 = 0.5F;
   private static final float TEXT_121 = 30.0F;
   private static final float TEXT_122 = 0.5F;
   private static final float TEXT_123 = 11.0F;
   private static final double TEXT_124 = 154.0;
   private static final double TEXT_125 = 30.0;
   private static final float TEXT_126 = 154.0F;
   private static final float TEXT_127 = 30.0F;
   private static final float TEXT_128 = 4.0F;
   private static final float TEXT_129 = 10.0F;
   private static final float TEXT_130 = 255.0F;
   private static final float TEXT_131 = 154.0F;
   private static final float TEXT_132 = 30.0F;
   private static final float TEXT_133 = 10.0F;
   private static final float TEXT_134 = 26.0F;
   private static final float TEXT_135 = 14.0F;
   private static final float TEXT_136 = 18.0F;
   private static final float TEXT_137 = 255.0F;
   private static final float TEXT_138 = 154.0F;
   private static final float TEXT_139 = 30.0F;
   private static final float TEXT_140 = 10.0F;
   private static final float TEXT_141 = 0.035F;
   private static final float TEXT_142 = 0.08F;
   private static final float TEXT_143 = 154.0F;
   private static final float TEXT_144 = 30.0F;
   private static final float TEXT_145 = 0.5F;
   private static final float TEXT_146 = 10.0F;
   private static final float TEXT_147 = 33.0F;
   private static final float TEXT_148 = 16.0F;
   private static final float TEXT_149 = 108.0F;
   private static final float TEXT_150 = 50.0F;
   private static final float TEXT_151 = 255.0F;
   private static final float TEXT_152 = 255.0F;
   private static final float TEXT_153 = 10.0F;
   private static final float TEXT_154 = 7.0F;
   private static final float TEXT_155 = 132.0F;
   private static final float TEXT_156 = 9.0F;
   private static final float TEXT_157 = 12.0F;
   private static final String TRASH2 = "trash";
   private static final float TEXT_158 = 13.0F;
   private static final float TEXT_159 = 12.0F;
   private static final float TEXT_160 = 0.01F;
   private static final double TEXT_161 = 255.0;
   private static final float TEXT_162 = 268.0F;
   private static final float TEXT_163 = 4.0F;
   private static final float TEXT_164 = 11.0F;
   private static final float TEXT_165 = 188.0F;
   private static final float TEXT_166 = 18.0F;
   private static final float TEXT_167 = 599.0F;
   private static final float TEXT_168 = 371.0F;
   private static final float TEXT_169 = 0.01F;
   private static final float TEXT_170 = 206.0F;
   private static final float TEXT_171 = 193.0F;
   private static final float TEXT_172 = 30.0F;
   private static final float TEXT_173 = 62.0F;
   private static final float TEXT_174 = 14.0F;
   private static final float TEXT_175 = 5.0F;
   private static final double TEXT_176 = 177.0;
   private static final double TEXT_177 = 48.0;
   private static final float TEXT_178 = 5.0F;
   private static final float TEXT_179 = 4.0F;
   private static final float TEXT_180 = 4.0F;
   private static final float TEXT_181 = 5.0F;
   private static final float TEXT_182 = 51.0F;
   private static final float TEXT_183 = 20.0F;
   private static final float TEXT_184 = 177.0F;
   private static final float TEXT_185 = 48.0F;
   private static final float TEXT_186 = 12.0F;
   private static final float TEXT_187 = 177.0F;
   private static final float TEXT_188 = 48.0F;
   private static final float TEXT_189 = 0.5F;
   private static final float TEXT_190 = 12.0F;
   private static final float TEXT_191 = 31.0F;
   private static final float TEXT_192 = 17.0F;
   private static final float TEXT_193 = 10.0F;
   private static final float TEXT_194 = 10.0F;
   private static final float TEXT_195 = 28.0F;
   private static final double TEXT_196 = 255.0;
   private static final double TEXT_197 = 255.0;
   private static final float TEXT_198 = 255.0F;
   private static final float TEXT_199 = 84.0F;
   private static final float TEXT_200 = 44.0F;
   private static final float TEXT_201 = 9.0F;
   private static final float TEXT_202 = 44.0F;
   private static final float TEXT_203 = 26.0F;
   private static final double TEXT_204 = 255.0;
   private static final String COPY = "copy";
   private static final float TEXT_205 = 135.0F;
   private static final float TEXT_206 = 17.0F;
   private static final float TEXT_207 = 12.0F;
   private static final float TEXT_208 = 14.0F;
   private static final float TEXT_209 = 12.0F;
   private static final float TEXT_210 = 0.16F;
   private static final String STAR = "star";
   private static final String STAR_INACTIVE = "star_inactive";
   private static final float TEXT_211 = 161.0F;
   private static final float TEXT_212 = 0.5F;
   private static final float TEXT_213 = 24.0F;
   private static final float TEXT_214 = 0.5F;
   private static final float TEXT_215 = 12.0F;
   private static final float TEXT_216 = 396.0F;
   private static final float TEXT_217 = 28.0F;
   private static final float TEXT_218 = 112.0F;
   private static final String CURRENT_SESSION = "Current session:";
   private static final float TEXT_219 = 49.0F;
   private static final float TEXT_220 = 398.0F;
   private static final float TEXT_221 = 255.0F;
   private static final float TEXT_222 = 48.0F;
   private static final float TEXT_223 = 407.0F;
   private static final float TEXT_224 = 255.0F;
   private static final float TEXT_225 = 6.0F;
   private static final float TEXT_226 = 0.125F;
   private static final float TEXT_227 = 0.125F;
   private static final float TEXT_228 = 0.125F;
   private static final float TEXT_229 = 0.125F;
   private static final float TEXT_230 = 255.0F;
   private static final String MAINMENU_ACCOUNT_MANAGER = "mainmenu/account_manager/demo_skin";
   private static final String ACCOUNTS2 = "accounts";
   private static final String TRASH3 = "trash";
   private static final float TEXT_231 = 255.0F;
   private static final float TEXT_232 = 188.0F;
   private static final float TEXT_233 = 18.0F;
   private static final double TEXT_234 = 599.0;
   private static final double TEXT_235 = 371.0;
   private static final double TEXT_236 = 177.0;
   private static final double TEXT_237 = 48.0;
   private static final float TEXT_238 = 11.0F;
   private static final float TEXT_239 = 130.0F;
   private static final double TEXT_240 = 120.0;
   private static final double TEXT_241 = 30.0;
   private static final float TEXT_242 = 135.0F;
   private static final float TEXT_243 = 130.0F;
   private static final double TEXT_244 = 30.0;
   private static final double TEXT_245 = 30.0;
   private static final float TEXT_246 = 11.0F;
   private static final float TEXT_247 = 189.0F;
   private static final double TEXT_248 = 154.0;
   private static final double TEXT_249 = 30.0;
   private static final float TEXT_250 = 11.0F;
   private static final float TEXT_251 = 223.0F;
   private static final double TEXT_252 = 154.0;
   private static final double TEXT_253 = 30.0;
   private static final float TEXT_254 = 188.0F;
   private static final float TEXT_255 = 18.0F;
   private static final double TEXT_256 = 599.0;
   private static final double TEXT_257 = 371.0;
   private static final double TEXT_258 = 177.0;
   private static final double TEXT_259 = 48.0;
   private static final float TEXT_260 = 128.0F;
   private static final float TEXT_261 = 10.0F;
   private static final double TEXT_262 = 25.0;
   private static final double TEXT_263 = 28.0;
   private static final float TEXT_264 = 151.0F;
   private static final float TEXT_265 = 10.0F;
   private static final double TEXT_266 = 25.0;
   private static final double TEXT_267 = 28.0;
   private static final float TEXT_268 = 0.35F;
   private static final float TEXT_269 = 0.65F;
   private static final String ADDED_FAVORITES = "Added to favorites";
   private static final String REMOVED_FAVORITES = "Removed from favorites";
   private static final float TEXT_270 = 188.0F;
   private static final float TEXT_271 = 18.0F;
   private static final double TEXT_272 = 599.0;
   private static final double TEXT_273 = 371.0;
   private static final float TEXT_274 = 62.0F;
   private static final float TEXT_275 = 14.0F;
   private static final float TEXT_276 = 351.0F;
   private static final float TEXT_277 = 42.0F;
   private static final long TEXT_278 = 700L;
   private static final String USE_3_16 = "Use 3-16 letters, numbers or _";
   private static final long TEXT_279 = 700L;
   private static final String ACCOUNT_ALREADY_EXISTS = "This account already exists";
   private static final String ACCOUNT_ADDED = "Account added";
   private static final String NO_ACCOUNTS_CLEAR = "No accounts to clear";
   private static final String ACCOUNTS_CLEARED = "Accounts cleared";
   private static final float TEXT_280 = 62.0F;
   private static final float TEXT_281 = 14.0F;
   private static final float TEXT_282 = 351.0F;
   private static final float TEXT_283 = 0.25F;
   private static final String TEXT_284 = "_";
   private static final float TEXT_285 = 0.58F;
   private static final int TEXT_286 = 100000;
   private static final int TEXT_287 = 1000000;
   private static final float TEXT_288 = 98.0F;
   private static final String TEXT_289 = "...";
   private static final String ZA_Z0_9 = "[A-Za-z0-9_]+";
   private static final long TEXT_290 = 1800L;
   private static final float TEXT_291 = 0.01F;
   private static final String DD_MM_YYYY = "dd.MM.yyyy";
   private static final String SILENT = "Silent";
   private static final String NIGHT = "Night";
   private static final String VOID = "Void";
   private static final String LUNAR = "Lunar";
   private static final String NEON = "Neon";
   private static final String FROST = "Frost";
   private static final String SHADOW = "Shadow";
   private static final String PIXEL = "Pixel";
   private static final String NOVA = "Nova";
   private static final String DARK = "Dark";
   private static final String WILD = "Wild";
   private static final String GHOST = "Ghost";
   private static final String CRIMSON = "Crimson";
   private static final String AERO = "Aero";
   private static final String CYBER = "Cyber";
   private static final String VELVET = "Velvet";
   private static final String FOX = "Fox";
   private static final String SOUL = "Soul";
   private static final String BYTE = "Byte";
   private static final String RAVEN = "Raven";
   private static final String WOLF = "Wolf";
   private static final String BLOOM = "Bloom";
   private static final String STORM = "Storm";
   private static final String ECHO = "Echo";
   private static final String FLAME = "Flame";
   private static final String BLADE = "Blade";
   private static final String MIST = "Mist";
   private static final String VIPER = "Viper";
   private static final String COMET = "Comet";
   private static final String SHADE = "Shade";
   private static final String PULSE = "Pulse";
   private static final String DREAM = "Dream";

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.screen != null) {
         this.screen.extractRenderState(var1, var2, var3, var4);
      }

      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      Vector2f var5 = WorldToScreen.toGuiCoords(var2, var3);
      float var6 = this.minecraft.getWindow().getScreenWidth();
      float var7 = this.minecraft.getWindow().getScreenHeight();
      this.value5 = (float)Math.floor((var6 - TEXT_24) * TEXT_25);
      this.value6 = Math.round((var7 - TEXT_26) * TEXT_27);
      this.animation7.setTargetValue(this.enabled6 ? 0.0F : 1.0F);
      this.animation9.setTargetValue(System.currentTimeMillis() < this.time3 ? 1.0F : 0.0F);
      this.animation10.setTargetValue(System.currentTimeMillis() < this.time2 ? 1.0F : 0.0F);
      long var8 = System.nanoTime();
      float var10 = this.time5 == 0L ? TEXT_28 : Math.clamp((float)(var8 - this.time5) / value7, 0.0F, TEXT_29);
      this.time5 = var8;
      float var11 = 1.0F - (float)Math.exp(-var10 * TEXT_30);
      this.value4 = this.value4 + (this.value3 - this.value4) * var11;
      if (Math.abs(this.value3 - this.value4) < TEXT_31) {
         this.value4 = this.value3;
      }

      float var12 = this.animation7.getValue();
      RenderContext.drawRoundedRect(0.0F, 0.0F, var6, var7, TEXT_32, 0.0F, new Vector4i(ColorHelper.packArgb(255, 255, 255, TEXT_33 * var12)));
      RenderContext.drawRoundedRect(0.0F, 0.0F, var6, var7, 0.0F, ColorHelper.packArgb(4, 6, 9, TEXT_34 * var12));
      float var13 = TEXT_35 + TEXT_36 * var12;
      WorldToScreen.renderQuad(this.value5, this.value6, TEXT_37, TEXT_38, var13);
      RenderContext.setValue(TEXT_39 * var12);
      this.drawPanel(var5.x, var5.y, var12);
      RenderContext.resetValue();
      WorldToScreen.project(this.value5, this.value6, TEXT_40, TEXT_41, var13);
      this.altAccountEntryList.removeIf(var0 -> var0.enabled2 && var0.animation.getValue() <= TEXT_291 && var0.animation.isFinished());
      if (this.enabled6 && var12 <= TEXT_42 && this.animation7.isFinished()) {
         if (this.screen instanceof Screen_1 var14) {
            var14.resumeFromOverlay();
         }

         this.minecraft.gui.setScreen(this.screen);
      }
   }

   private void deleteAccount(Screen_2.AltAccountEntry var1) {
      var1.enabled2 = true;
      this.saveAccounts();
      int var2 = (int)this.altAccountEntryList.stream().filter(var0 -> !var0.enabled2).count();
      int var3 = (var2 + 2) / 3;
      float var4 = var3 == 0 ? 0.0F : var3 * TEXT_280 - TEXT_281;
      this.value3 = Math.min(this.value3, Math.max(0.0F, var4 - TEXT_282));
      this.showFeedback(var1.text + "", false);
   }

   private String sanitize(String var1) {
      if (var1 == null) {
         return "";
      }

      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1.length() && var2.length() < 16; var3++) {
         char var4 = var1.charAt(var3);
         if (var4 < 128 && (Character.isLetterOrDigit(var4) || var4 == '_')) {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   private boolean isValid(String var1) {
      return var1.length() >= 3 && var1.length() <= 16 && var1.matches(ZA_Z0_9);
   }

   private void drawIcon(String var1, float var2, float var3, float var4, float var5, float var6) {
      boolean var7 = var1.equals(ACCOUNTS2) || var1.equals(TRASH3);
      int var8 = var7
         ? ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), var6)
         : ColorHelper.packArgb(255, 255, 255, TEXT_231 * var6);
      float var9 = Math.round(var2);
      float var10 = Math.round(var3);
      float var11 = Math.max(1, Math.round(var4));
      float var12 = Math.max(1, Math.round(var5));
      RenderContext.drawRoundedTexture(
         var9, var10, var11, var12, 0.0F, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), var8, IdentifierFactory.getImageIdentifier("mainmenu/account_manager/" + var1), FilterMode.LINEAR
      );
   }

   private void drawCurrentSession(float var1) {
      this.drawFace(this.value5 + TEXT_215, this.value6 + TEXT_216, TEXT_217, var1);
      String var2 = this.fitText(this.minecraft.getUser().getName(), TEXT_218, 12);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), CURRENT_SESSION, this.value5 + TEXT_219, this.value6 + TEXT_220, 9, ColorHelper.packArgb(108, 108, 108, TEXT_221 * var1)
      );
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var2, this.value5 + TEXT_222, this.value6 + TEXT_223, 12, ColorHelper.packArgb(255, 255, 255, TEXT_224 * var1)
      );
   }

   private Screen_2.AltAccountEntry findAccount(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);

      for (Screen_2.AltAccountEntry var4 : this.altAccountEntryList) {
         if (!var4.enabled2 && var4.text.toLowerCase(Locale.ROOT).equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   private void showFeedback(String var1, boolean var2) {
      this.text4 = var1;
      this.enabled4 = var2;
      this.time2 = System.currentTimeMillis() + TEXT_290;
      this.animation10.snapTo(0.0F);
   }

   private void drawFace(float var1, float var2, float var3, float var4) {
      RenderContext.drawRoundedTexture(
         var1,
         var2,
         var3,
         var3,
         TEXT_225,
         new Vector4f(TEXT_226, TEXT_227, TEXT_228, TEXT_229),
         ColorHelper.packArgb(255, 255, 255, TEXT_230 * var4),
         IdentifierFactory.getImageIdentifier(MAINMENU_ACCOUNT_MANAGER),
         FilterMode.NEAREST
      );
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   private void drawAccount(Screen_2.AltAccountEntry var1, float var2) {
      float var3 = var1.animation.getValue();
      float var4 = var1.animation2.getValue();
      float var5 = var1.animation3.getValue();
      float var6 = var1.animation4.getValue();
      float var7 = var1.value;
      float var8 = var1.value2 + TEXT_178 * (1.0F - var3);
      RenderContext.setValue(var2 * var3);
      int var9 = ColorHelper.packArgb(15 + (int)(TEXT_179 * var4), 19 + (int)(TEXT_180 * var4), 28 + (int)(TEXT_181 * var4), TEXT_182 + TEXT_183 * var4);
      RenderContext.drawRoundedRect(var7, var8, TEXT_184, TEXT_185, TEXT_186, var9);
      RenderContext.drawRoundedRect(var7, var8, TEXT_187, TEXT_188, TEXT_189, TEXT_190, ColorHelper.packArgb(255, 255, 255, TEXT_191 + TEXT_192 * var4));
      this.drawFace(var7 + TEXT_193, var8 + TEXT_194, TEXT_195, 1.0F);
      int var10 = ColorHelper.lerpColor(
         ColorHelper.packArgb(190, 190, 195, TEXT_196), ColorHelper.packArgb(255, 255, 255, TEXT_197), var4
      );
      int var11 = ColorHelper.lerpColor(var10, ThemeManager.getThemeColor2(ThemeColor.MAIN), var5);
      var11 = ColorHelper.withAlpha(var11, var3 * var2 / TEXT_198);
      RenderContext.drawText(Fonts.getMediumFontPacket(), this.fitText(var1.text, TEXT_199, 12), var7 + TEXT_200, var8 + TEXT_201, 12, var11);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), var1.text2, var7 + TEXT_202, var8 + TEXT_203, 10, ColorHelper.packArgb(108, 108, 108, TEXT_204)
      );
      this.drawIcon(COPY, var7 + TEXT_205, var8 + TEXT_206, TEXT_207, TEXT_208, 1.0F);
      float var12 = TEXT_209 * (1.0F + TEXT_210 * var6);
      this.drawIcon(var1.enabled ? STAR : STAR_INACTIVE, var7 + TEXT_211 - var12 * TEXT_212, var8 + TEXT_213 - var12 * TEXT_214, var12, var12, 1.0F);
      RenderContext.setValue(var2);
   }

   public Screen_2(Screen var1) {
      super(Component.literal(ACCOUNT_MANAGER));
      this.animation7 = new CategoryAnimation(0.0F, TEXT_14, EasingCurves.doubleTransform6);
      this.animation8 = new CategoryAnimation(0.0F, TEXT_15, EasingCurves.doubleTransform6);
      this.animation9 = new CategoryAnimation(0.0F, TEXT_16, EasingCurves.doubleTransform6);
      this.animation10 = new CategoryAnimation(0.0F, TEXT_17, EasingCurves.doubleTransform6);
      this.animations = new CategoryAnimation[]{
         new CategoryAnimation(0.0F, TEXT_18, EasingCurves.doubleTransform6),
         new CategoryAnimation(0.0F, TEXT_19, EasingCurves.doubleTransform6),
         new CategoryAnimation(0.0F, TEXT_20, EasingCurves.doubleTransform6)
      };
      this.animations2 = new CategoryAnimation[]{
         new CategoryAnimation(0.0F, TEXT_21, EasingCurves.doubleTransform6),
         new CategoryAnimation(0.0F, TEXT_22, EasingCurves.doubleTransform6),
         new CategoryAnimation(0.0F, TEXT_23, EasingCurves.doubleTransform6)
      };
      this.text3 = "";
      this.text4 = "";
      this.screen = var1;
      this.accountConfig.load();

      for (AccountConfig.AccountEntry var3 : this.accountConfig.getAccounts()) {
         String var4 = this.sanitize(var3.name());
         if (this.isValid(var4) && this.findAccount(var4) == null) {
            this.altAccountEntryList.add(new Screen_2.AltAccountEntry(var4, var3.date(), var3.favorite(), this.time4++));
         }
      }

      this.sortAccounts();
   }

   private void drawAccounts(float var1, float var2, float var3) {
      int var4 = 0;
      float var5 = RenderContext.getValue();
      RenderContext.pushClipRect(this.value5 + TEXT_165, this.value6 + TEXT_166, TEXT_167, TEXT_168);

      for (Screen_2.AltAccountEntry var7 : this.altAccountEntryList) {
         var7.animation.setTargetValue(var7.enabled2 ? 0.0F : 1.0F);
         if (!var7.enabled2 || !(var7.animation.getValue() <= TEXT_169)) {
            int var8 = var4 % 3;
            int var9 = var4 / 3;
            float var10 = this.value5 + TEXT_170 + var8 * TEXT_171;
            float var11 = this.value6 + TEXT_172 + var9 * TEXT_173;
            if (!var7.enabled3) {
               var7.animation5.snapTo(var10 + TEXT_174);
               var7.animation6.snapTo(var11 + TEXT_175);
               var7.enabled3 = true;
            }

            var7.animation5.setTargetValue(var10);
            var7.animation6.setTargetValue(var11);
            var7.value = var7.animation5.getValue();
            var7.value2 = var7.animation6.getValue() - this.value4;
            boolean var12 = WorldToScreen.isPointInRect(var1, var2, var7.value, var7.value2, TEXT_176, TEXT_177);
            var7.animation2.setTargetValue(var12 ? 1.0F : 0.0F);
            boolean var13 = this.minecraft.getUser().getName().equalsIgnoreCase(var7.text);
            var7.animation3.setTargetValue(var13 ? 1.0F : 0.0F);
            var7.animation4.setTargetValue(var7.enabled ? 1.0F : 0.0F);
            this.drawAccount(var7, var5);
            var4++;
         }
      }

      RenderContext.setValue(var5);
      RenderContext.popState();
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.enabled5 && this.text3.length() < 16) {
         int var2 = var1.codepoint();
         if (var2 < 128 && (Character.isLetterOrDigit(var2) || var2 == 95)) {
            this.text3 = this.text3 + var1.codepointAsString();
         }

         return true;
      } else {
         return true;
      }
   }

   private void clearAccounts() {
      if (this.altAccountEntryList.stream().noneMatch(var0 -> !var0.enabled2)) {
         this.showFeedback(NO_ACCOUNTS_CLEAR, true);
      } else {
         for (Screen_2.AltAccountEntry var2 : this.altAccountEntryList) {
            var2.enabled2 = true;
         }

         this.value3 = 0.0F;
         this.saveAccounts();
         this.showFeedback(ACCOUNTS_CLEARED, false);
      }
   }

   private void drawSidebarButton(int var1, String var2, float var3, float var4, float var5, float var6, String var7, boolean var8) {
      float var9 = this.value5 + TEXT_123;
      boolean var10 = WorldToScreen.isPointInRect(var4, var5, var9, var3, TEXT_124, TEXT_125);
      this.animations[var1].setTargetValue(var10 ? 1.0F : 0.0F);
      this.animations2[var1].setTargetValue(0.0F);
      float var11 = this.animations[var1].getValue();
      float var12 = this.animations2[var1].getValue();
      RenderContext.drawRoundedRectColored(var9, var3, TEXT_126, TEXT_127, TEXT_128, TEXT_129, ColorHelper.packArgb(255, 255, 255, TEXT_130 * var6));
      if (var8) {
         RenderContext.drawRoundedRect(
            var9,
            var3,
            TEXT_131,
            TEXT_132,
            TEXT_133,
            ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.MAIN), (TEXT_134 + TEXT_135 * var11 + TEXT_136 * var12) / TEXT_137 * var6
            )
         );
      } else {
         RenderContext.drawRoundedRect(
            var9,
            var3,
            TEXT_138,
            TEXT_139,
            TEXT_140,
            ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), (TEXT_141 * var11 + TEXT_142 * var12) * var6)
         );
      }

      RenderContext.drawRoundedRect(var9, var3, TEXT_143, TEXT_144, TEXT_145, TEXT_146, ColorHelper.packArgb(255, 255, 255, (TEXT_147 + TEXT_148 * var11) * var6));
      int var13 = Math.round(TEXT_149 + TEXT_150 * var11);
      int var14 = var8 ? ColorHelper.packArgb(255, 255, 255, TEXT_151 * var6) : ColorHelper.packArgb(var13, var13, var13, TEXT_152 * var6);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var2, var9 + TEXT_153, var3 + TEXT_154, 13, var14);
      this.drawIcon(var7, var9 + TEXT_155, var3 + TEXT_156, TEXT_157, var7.equals(TRASH2) ? TEXT_158 : TEXT_159, var6);
   }

   protected void init() {
      this.animation7.snapTo(0.0F);
      this.enabled5 = false;
      this.enabled6 = false;
      this.time5 = 0L;
   }

   public boolean isPauseScreen() {
      return false;
   }

   private String visibleNickname() {
      String var1 = this.text3;

      while (!var1.isEmpty() && RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, 13) > TEXT_288) {
         var1 = var1.substring(1);
      }

      return var1;
   }

   private void drawSquareButton(float var1, float var2, float var3) {
      float var4 = this.value5 + TEXT_102;
      float var5 = this.value6 + TEXT_103;
      boolean var6 = WorldToScreen.isPointInRect(var1, var2, var4, var5, TEXT_104, TEXT_105);
      this.animations[0].setTargetValue(var6 ? 1.0F : 0.0F);
      this.animations2[0].setTargetValue(0.0F);
      float var7 = this.animations[0].getValue();
      float var8 = this.animations2[0].getValue();
      RenderContext.drawRoundedRectColored(var4, var5, TEXT_106, TEXT_107, TEXT_108, TEXT_109, ColorHelper.packArgb(255, 255, 255, TEXT_110 * var3));
      RenderContext.drawRoundedRect(var4, var5, TEXT_111, TEXT_112, TEXT_113, TEXT_114, ColorHelper.packArgb(255, 255, 255, (TEXT_115 + TEXT_116 * var7) * var3));
      float var9 = TEXT_117 - var8 * TEXT_118;
      this.drawIcon(ADD, var4 + (TEXT_119 - var9) * TEXT_120, var5 + (TEXT_121 - var9) * TEXT_122, var9, var9, var3);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      Vector2f var9 = WorldToScreen.toGuiCoords(var1, var3);
      if (!WorldToScreen.isPointInRect(var9.x, var9.y, this.value5 + TEXT_270, this.value6 + TEXT_271, TEXT_272, TEXT_273)) {
         return true;
      }

      int var10 = (int)this.altAccountEntryList.stream().filter(var0 -> !var0.enabled2).count();
      int var11 = (var10 + 2) / 3;
      float var12 = var11 == 0 ? 0.0F : var11 * TEXT_274 - TEXT_275;
      float var13 = Math.max(0.0F, var12 - TEXT_276);
      this.value3 = Math.clamp(this.value3 - (float)var7 * TEXT_277, 0.0F, var13);
      return true;
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   private void sortAccounts() {
      this.altAccountEntryList.sort(Comparator.<Screen_2.AltAccountEntry, Boolean>comparing(var0 -> !var0.enabled).thenComparingLong(var0 -> var0.time));
   }

   private void switchSession(Screen_2.AltAccountEntry var1) {
      UUID var2 = UUID.nameUUIDFromBytes((var1.text + "").getBytes(StandardCharsets.UTF_8));
      User var3 = new User(var1.text, var2, "", Optional.empty(), Optional.empty());
      ((MinecraftMixin_2)this.minecraft).dimasik$setSession(var3);
      var1.animation3.snapTo(TEXT_283);
      this.showFeedback(var1.text + "", false);
   }

   private void saveAccounts() {
      List var1 = this.altAccountEntryList
         .stream()
         .filter(var0 -> !var0.enabled2)
         .map(var0 -> new AccountConfig.AccountEntry(var0.text, var0.text2, var0.enabled))
         .toList();
      this.accountConfig.setAccounts(var1);
   }

   private void drawPanel(float var1, float var2, float var3) {
      float var4 = TEXT_43;
      RenderContext.drawRoundedRect(this.value5, this.value6, TEXT_44, TEXT_45, TEXT_46, var4, new Vector4i(-1));
      RenderContext.drawRoundedRect(this.value5, this.value6, TEXT_47, TEXT_48, var4, ColorHelper.packArgb(0, 0, 0, TEXT_49));
      RenderContext.drawRect(
         this.value5 + 1.0F,
         this.value6 + 1.0F,
         TEXT_50,
         TEXT_51,
         new Vector4f(TEXT_52, TEXT_53, 0.0F, 0.0F),
         ColorHelper.packArgb(15, 19, 28, TEXT_54 * var3)
      );
      RenderContext.drawRoundedRect(this.value5, this.value6, TEXT_55, TEXT_56, 1.0F, var4, ThemeManager.getThemeColor2(ThemeColor.OUTLINE));
      RenderContext.drawRoundedRect(
         Math.round(this.value5 + TEXT_57), this.value6, 1.0F, TEXT_58, 0.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      RenderContext.drawRoundedRect(
         this.value5 + 1.0F, Math.round(this.value6 + TEXT_59), TEXT_60, 1.0F, 0.0F, ThemeManager.getThemeColor2(ThemeColor.OUTLINE)
      );
      this.drawIcon(ACCOUNTS, this.value5 + TEXT_61, this.value6 + TEXT_62, TEXT_63, TEXT_64, var3);
      this.drawSidebar(var1, var2, var3);
      this.drawAccounts(var1, var2, var3);
      this.drawCurrentSession(var3);
   }

   private void drawSidebar(float var1, float var2, float var3) {
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), ACCOUNT_CREATE, this.value5 + TEXT_65, this.value6 + TEXT_66, 13, ColorHelper.packArgb(108, 108, 108, TEXT_67 * var3)
      );
      float var4 = this.value5 + TEXT_68;
      float var5 = this.value6 + TEXT_69;
      boolean var6 = WorldToScreen.isPointInRect(var1, var2, var4, var5, TEXT_70, TEXT_71);
      this.animation8.setTargetValue(!this.enabled5 && !var6 ? 0.0F : 1.0F);
      float var7 = this.animation8.getValue();
      float var8 = this.animation9.getValue();
      RenderContext.drawRoundedRectColored(var4, var5, TEXT_72, TEXT_73, TEXT_74, TEXT_75, ColorHelper.packArgb(255, 255, 255, TEXT_76 * var3));
      int var9 = ColorHelper.packArgb(255, 255, 255, (TEXT_77 + TEXT_78 * var7) * var3);
      int var10 = ColorHelper.packArgb(214, 91, 101, TEXT_79 * var3);
      RenderContext.drawRoundedRect(var4, var5, TEXT_80, TEXT_81, TEXT_82, TEXT_83, ColorHelper.lerpColor(var9, var10, var8));
      String var11 = this.visibleNickname();
      if (var11.isEmpty()) {
         var11 = WRITE_NICK;
      }

      int var12 = this.text3.isEmpty()
         ? ColorHelper.packArgb(108, 108, 108, TEXT_84 * var3)
         : ColorHelper.packArgb(255, 255, 255, TEXT_85 * var3);
      RenderContext.pushClipRect(var4 + TEXT_86, var5 + TEXT_87, TEXT_88, TEXT_89);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var11, var4 + TEXT_90, var5 + TEXT_91, 13, var12);
      if (this.enabled5 && System.currentTimeMillis() / TEXT_92 % TEXT_93 == 0L) {
         float var13 = var4 + TEXT_94 + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, 13) + 1.0F;
         RenderContext.drawRoundedRect(var13, var5 + TEXT_95, 1.0F, TEXT_96, 0.0F, ThemeManager.getThemeColor2(ThemeColor.MAIN));
      }

      RenderContext.popState();
      this.drawSquareButton(var1, var2, var3);
      RenderContext.drawText(
         Fonts.getMediumFontPacket(), OTHER, this.value5 + TEXT_97, this.value6 + TEXT_98, 13, ColorHelper.packArgb(108, 108, 108, TEXT_99 * var3)
      );
      this.drawSidebarButton(1, GENERATE_RANDOM, this.value6 + TEXT_100, var1, var2, var3, RANDOM, false);
      this.drawSidebarButton(2, CLEAR_ALL, this.value6 + TEXT_101, var1, var2, var3, TRASH, true);
      this.drawFeedback(var3);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (this.enabled6) {
         return true;
      }

      Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
      if (var1.button() == 1) {
         this.enabled5 = false;
         if (!WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_232, this.value6 + TEXT_233, TEXT_234, TEXT_235)) {
            return true;
         }

         for (int var6 = this.altAccountEntryList.size() - 1; var6 >= 0; var6--) {
            Screen_2.AltAccountEntry var7 = this.altAccountEntryList.get(var6);
            if (!var7.enabled2 && WorldToScreen.isPointInRect(var3.x, var3.y, var7.value, var7.value2, TEXT_236, TEXT_237)) {
               this.deleteAccount(var7);
               return true;
            }
         }

         return true;
      } else {
         if (var1.button() != 0) {
            return true;
         }

         this.enabled5 = WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_238, this.value6 + TEXT_239, TEXT_240, TEXT_241);
         if (WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_242, this.value6 + TEXT_243, TEXT_244, TEXT_245)) {
            this.animations2[0].snapTo(1.0F);
            this.addAccount();
            return true;
         }

         if (WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_246, this.value6 + TEXT_247, TEXT_248, TEXT_249)) {
            this.animations2[1].snapTo(1.0F);
            this.text3 = this.generateNickname();
            this.enabled5 = true;
            this.showFeedback(this.text3 + "", false);
            return true;
         }

         if (WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_250, this.value6 + TEXT_251, TEXT_252, TEXT_253)) {
            this.animations2[2].snapTo(1.0F);
            this.clearAccounts();
            return true;
         }

         if (!WorldToScreen.isPointInRect(var3.x, var3.y, this.value5 + TEXT_254, this.value6 + TEXT_255, TEXT_256, TEXT_257)) {
            return true;
         }

         for (int var4 = this.altAccountEntryList.size() - 1; var4 >= 0; var4--) {
            Screen_2.AltAccountEntry var5 = this.altAccountEntryList.get(var4);
            if (!var5.enabled2 && WorldToScreen.isPointInRect(var3.x, var3.y, var5.value, var5.value2, TEXT_258, TEXT_259)) {
               if (WorldToScreen.isPointInRect(var3.x, var3.y, var5.value + TEXT_260, var5.value2 + TEXT_261, TEXT_262, TEXT_263)) {
                  this.minecraft.keyboardHandler.setClipboard(var5.text);
                  this.showFeedback(var5.text + "", false);
               } else if (WorldToScreen.isPointInRect(var3.x, var3.y, var5.value + TEXT_264, var5.value2 + TEXT_265, TEXT_266, TEXT_267)) {
                  var5.enabled = !var5.enabled;
                  var5.animation4.snapTo(var5.enabled ? TEXT_268 : TEXT_269);
                  this.sortAccounts();
                  this.saveAccounts();
                  this.showFeedback(var5.enabled ? ADDED_FAVORITES : REMOVED_FAVORITES, false);
               } else {
                  this.switchSession(var5);
               }

               return true;
            }
         }

         return true;
      }
   }

   private String fitText(String var1, float var2, int var3) {
      if (var1 != null && !var1.isEmpty()) {
         if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1, var3) <= var2) {
            return var1;
         }

         String var4 = TEXT_289;
         float var5 = Math.max(0.0F, var2 - RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, var3));
         int var6 = 0;

         while (var6 < var1.length()) {
            int var7 = var1.offsetByCodePoints(var6, 1);
            if (RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var1.substring(0, var7), var3) > var5) {
               break;
            }

            var6 = var7;
         }

         return var1.substring(0, var6) + var4;
      } else {
         return "";
      }
   }

   private void drawFeedback(float var1) {
      float var2 = this.animation10.getValue();
      if (!(var2 <= TEXT_160) && !this.text4.isEmpty()) {
         int var3 = this.enabled4 ? ColorHelper.packArgb(214, 91, 101, TEXT_161) : ThemeManager.getThemeColor2(ThemeColor.MAIN);
         float var4 = this.value6 + TEXT_162 - TEXT_163 * (1.0F - var2);
         RenderContext.drawText(
            Fonts.getMediumFontPacket(), this.text4, this.value5 + TEXT_164, var4, 11, ColorHelper.withAlpha(var3, var2 * var1)
         );
      }
   }

   private String generateNickname() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();

      for (int var2 = 0; var2 < 100; var2++) {
         String var3 = var1.nextBoolean() ? "" : TEXT_284;
         String var4 = texts[var1.nextInt(texts.length)] + var3 + texts2[var1.nextInt(texts2.length)];
         if (var1.nextFloat() < TEXT_285) {
            var4 = var4 + var1.nextInt(10, 1000);
         }

         if (var4.length() > 16) {
            var4 = var4.substring(0, 16);
         }

         if (this.findAccount(var4) == null) {
            return var4;
         }
      }

      return var1.nextInt(TEXT_286, TEXT_287) + "";
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 256) {
         this.enabled6 = true;
         this.enabled5 = false;
         return true;
      } else if (!this.enabled5) {
         return true;
      } else if (var1.key() == 257 || var1.key() == 335) {
         this.addAccount();
         return true;
      } else if (var1.key() == 259 && !this.text3.isEmpty()) {
         int var2 = this.text3.offsetByCodePoints(this.text3.length(), -1);
         this.text3 = this.text3.substring(0, var2);
         return true;
      } else if (var1.key() == 86 && (var1.modifiers() & 2) != 0) {
         this.text3 = this.sanitize(this.minecraft.keyboardHandler.getClipboard());
         return true;
      } else {
         return true;
      }
   }

   private void addAccount() {
      String var1 = this.sanitize(this.text3);
      if (!this.isValid(var1)) {
         this.time3 = System.currentTimeMillis() + TEXT_278;
         this.showFeedback(USE_3_16, true);
      } else if (this.findAccount(var1) != null) {
         this.time3 = System.currentTimeMillis() + TEXT_279;
         this.showFeedback(ACCOUNT_ALREADY_EXISTS, true);
      } else {
         Screen_2.AltAccountEntry var2 = new Screen_2.AltAccountEntry(var1, LocalDate.now().format(dateTimeFormatter), false, this.time4++);
         this.altAccountEntryList.add(var2);
         this.sortAccounts();
         this.text3 = "";
         this.saveAccounts();
         this.switchSession(var2);
         this.showFeedback(ACCOUNT_ADDED, false);
      }
   }

   private static final class AltAccountEntry {
      public final String text;
      public final String text2;
      public final long time;
      public final CategoryAnimation animation;
      public final CategoryAnimation animation2;
      public final CategoryAnimation animation3;
      public final CategoryAnimation animation4;
      public final CategoryAnimation animation5;
      public final CategoryAnimation animation6;
      public boolean enabled;
      public boolean enabled2;
      public boolean enabled3;
      public float value;
      public float value2;
      public static final float TEXT_1 = 7.0F;
      public static final float TEXT_2 = 10.0F;
      public static final float TEXT_3 = 9.0F;
      public static final float TEXT_4 = 4.5F;
      public static final float TEXT_5 = 4.5F;
      public static final float TEXT_6 = 11.0F;

      public AltAccountEntry(String var1, String var2, boolean var3, long var4) {
         this.animation = new CategoryAnimation(0.0F, TEXT_1, EasingCurves.doubleTransform6);
         this.animation2 = new CategoryAnimation(0.0F, TEXT_2, EasingCurves.doubleTransform6);
         this.animation3 = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6);
         this.animation5 = new CategoryAnimation(0.0F, TEXT_4, EasingCurves.doubleTransform7);
         this.animation6 = new CategoryAnimation(0.0F, TEXT_5, EasingCurves.doubleTransform7);
         this.text = var1;
         this.text2 = var2;
         this.enabled = var3;
         this.time = var4;
         this.animation4 = new CategoryAnimation(var3 ? 1.0F : 0.0F, TEXT_6, EasingCurves.doubleTransform6);
      }
   }
}
