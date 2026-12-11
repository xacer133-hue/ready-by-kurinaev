package dev.dimasik.client.system;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class TargetHud extends HudElementBase implements HudElement {
   private static final float TEXT_39 = 200.0F;
   private static final float TEXT_40 = 76.0F;
   private static final float TEXT_41 = 220.0F;
   private static final float TEXT_42 = 63.0F;
   private static final float TEXT_43 = 173.0F;
   private static final float TEXT_44 = 13.0F;
   private static final float TEXT_45 = 38.0F;
   private static final float TEXT_46 = 2.8F;
   private static final float TEXT_47 = 74.0F;
   private static final float TEXT_48 = 10.0F;
   private static final int TEXT_49 = 16;
   private static final int count2 = ColorHelper.packRgb(255, 243, 0);
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(TargetHud.HUD_TARGET_SKIN);
   private static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(TargetHud.HUD_TARGET_SKIN2);
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private boolean enabled3;
   private final MultiChoiceSetting multiChoiceSetting;
   private final CheckboxSetting checkboxSetting;
   private final CheckboxSetting checkboxSetting2;
   private final SliderSetting sliderSetting;
   private final MultiChoiceSetting multiChoiceSetting2;
   private final CheckboxSetting checkboxSetting3;
   private final SettingsPopup targethud;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private final CategoryAnimation animation7;
   private final NumberAnimator numberAnimator;
   private final CategoryAnimation animation8;
   private final CategoryAnimation animation9;
   private final DecimalFormat decimalFormat;
   private final CopyOnWriteArrayList<TargetHud.TargetHudState> targetHudStateList;
   private Entity entity;
   private final BatchedItemAtlas.BatchedItemEntry[] batchedItemEntrys;
   private ItemStack itemStack;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private float value13;
   private float value14;
   private long time3;
   private final EventListener<Render2DEvent> eventListener;
   private static final String TARGETHUD = "TargetHud";
   private static final float TEXT_50 = 10.0F;
   private static final float TEXT_51 = 10.0F;
   private static final float TEXT_52 = 100.0F;
   private static final float TEXT_53 = 100.0F;
   private static final float TEXT_54 = 10.0F;
   private static final float TEXT_55 = 5.5F;
   private static final float TEXT_56 = 5.0F;
   private static final float TEXT_57 = 3.0F;
   private static final float TEXT_58 = 6.0F;
   private static final float TEXT_59 = 2.6F;
   private static final float TEXT_60 = 4.5F;
   private static final float TEXT_61 = 8.0F;
   private static final float TEXT_62 = 3.0F;
   private static final String TEXT_63 = "0.0";
   private static final float TEXT_64 = -1.0F;
   private static final float TEXT_65 = -1.0F;
   private static final float TEXT_66 = -1.0F;
   private static final float TEXT_67 = -1.0F;
   private static final float TEXT_68 = -1.0F;
   private static final float TEXT_69 = -1.0F;
   private static final float TEXT_70 = -1.0F;
   private static final String TARGETHUD2 = "TargetHud";
   private static final String ZAMENIT_SKIN = "Заменить Скин";
   private static final String OT_POLOSKI = "От полоски";
   private static final String INFORMATSIYA_O_TARGET = "Информация о цели";
   private static final float TEXT_71 = 0.05F;
   private static final float value15 = 1.0E9F;
   private static final float TEXT_72 = -1.0F;
   private static final float TEXT_73 = -1.0F;
   private static final float TEXT_74 = -1.0F;
   private static final float TEXT_75 = -1.0F;
   private static final float TEXT_76 = -1.0F;
   private static final float TEXT_77 = -1.0F;
   private static final String TEXT_78 = "2";
   private static final float TEXT_79 = 0.001F;
   private static final float TEXT_80 = 0.01F;
   private static final String TEXT_81 = "2";
   private static final float TEXT_82 = 220.0F;
   private static final float TEXT_83 = 200.0F;
   private static final float TEXT_84 = 16.0F;
   private static final float TEXT_85 = 200.0F;
   private static final float TEXT_86 = 74.0F;
   private static final float TEXT_87 = 10.0F;
   private static final String TEXT_88 = "2";
   private static final float TEXT_89 = 16.0F;
   private static final float TEXT_90 = 74.0F;
   private static final float TEXT_91 = 10.0F;
   private static final float TEXT_92 = 255.0F;
   private static final float TEXT_93 = 76.0F;
   private static final float TEXT_94 = 76.0F;
   private static final float TEXT_95 = 10.0F;
   private static final float TEXT_96 = 255.0F;
   private static final float TEXT_97 = 0.3F;
   private static final float TEXT_98 = 74.0F;
   private static final float TEXT_99 = 54.0F;
   private static final float TEXT_100 = 8.0F;
   private static final float TEXT_101 = 3.0F;
   private static final float TEXT_102 = 74.0F;
   private static final float TEXT_103 = 54.0F;
   private static final float TEXT_104 = 8.0F;
   private static final float TEXT_105 = 3.0F;
   private static final float TEXT_106 = 74.0F;
   private static final float TEXT_107 = 54.0F;
   private static final float TEXT_108 = 8.0F;
   private static final float TEXT_109 = 3.0F;
   private static final float TEXT_110 = 76.0F;
   private static final String TEXT_111 = "2";
   private static final float TEXT_112 = 63.0F;
   private static final float TEXT_113 = 76.0F;
   private static final float TEXT_114 = 0.96F;
   private static final float TEXT_115 = 0.04F;
   private static final float TEXT_116 = 192.0F;
   private static final float TEXT_117 = 32.0F;
   private static final float TEXT_118 = 17.25F;
   private static final float TEXT_119 = 220.0F;
   private static final float TEXT_120 = 63.0F;
   private static final float TEXT_121 = 31.5F;
   private static final float TEXT_122 = 31.5F;
   private static final float TEXT_123 = 255.0F;
   private static final float TEXT_124 = 220.0F;
   private static final float TEXT_125 = 63.0F;
   private static final float TEXT_126 = 220.0F;
   private static final float TEXT_127 = 63.0F;
   private static final float TEXT_128 = 14.0F;
   private static final float TEXT_129 = 60.0F;
   private static final float TEXT_130 = 14.0F;
   private static final float TEXT_131 = 105.0F;
   private static final float TEXT_132 = 14.0F;
   private static final float TEXT_133 = 33.0F;
   private static final float TEXT_134 = 18.0F;
   private static final float TEXT_135 = 18.0F;
   private static final float TEXT_136 = 255.0F;
   private static final float TEXT_137 = 0.25F;
   private static final float TEXT_138 = 2.8F;
   private static final float TEXT_139 = 0.55F;
   private static final float TEXT_140 = 173.0F;
   private static final float TEXT_141 = 13.0F;
   private static final float TEXT_142 = 38.0F;
   private static final float TEXT_143 = 2.8F;
   private static final float TEXT_144 = 0.001F;
   private static final float TEXT_145 = 173.0F;
   private static final float TEXT_146 = 13.0F;
   private static final float TEXT_147 = 38.0F;
   private static final float TEXT_148 = 2.8F;
   private static final float TEXT_149 = 0.38F;
   private static final float TEXT_150 = 0.001F;
   private static final float TEXT_151 = 0.01F;
   private static final float TEXT_152 = 171.5F;
   private static final float TEXT_153 = 11.5F;
   private static final float TEXT_154 = 41.0F;
   private static final float TEXT_155 = 1.8F;
   private static final float TEXT_156 = 0.22F;
   private static final float TEXT_157 = 173.0F;
   private static final float TEXT_158 = 13.0F;
   private static final float TEXT_159 = 38.0F;
   private static final float TEXT_160 = 0.001F;
   private static final float TEXT_161 = 173.0F;
   private static final float TEXT_162 = 13.0F;
   private static final float TEXT_163 = 38.0F;
   private static final float TEXT_164 = 0.32F;
   private static final float TEXT_165 = 191.5F;
   private static final float TEXT_166 = 24.5F;
   private static final float TEXT_167 = 220.0F;
   private static final float TEXT_168 = 63.0F;
   private static final float TEXT_169 = 13.0F;
   private static final float TEXT_170 = 13.0F;
   private static final float TEXT_171 = 4.0F;
   private static final float TEXT_172 = 15.0F;
   private static final float TEXT_173 = 10.0F;
   private static final float TEXT_174 = 10.0F;
   private static final float TEXT_175 = 43.0F;
   private static final float TEXT_176 = 43.0F;
   private static final float TEXT_177 = 11.0F;
   private static final float TEXT_178 = 10.0F;
   private static final float TEXT_179 = 10.0F;
   private static final float TEXT_180 = 43.0F;
   private static final float TEXT_181 = 43.0F;
   private static final float TEXT_182 = 11.0F;
   private static final float TEXT_183 = 0.125F;
   private static final float TEXT_184 = 0.01F;
   private static final float TEXT_185 = 5.5F;
   private static final float TEXT_186 = 10.0F;
   private static final float TEXT_187 = 0.14F;
   private static final float TEXT_188 = 0.12F;
   private static final float TEXT_189 = 0.88F;
   private static final float TEXT_190 = 8.0F;
   private static final float TEXT_191 = 8.0F;
   private static final float TEXT_192 = 60.0F;
   private static final float TEXT_193 = 60.0F;
   private static final float TEXT_194 = 8.0F;
   private static final float TEXT_195 = 8.0F;
   private static final float TEXT_196 = 8.0F;
   private static final float TEXT_197 = 8.0F;
   private static final float TEXT_198 = 8.0F;
   private static final float TEXT_199 = 8.0F;
   private static final float TEXT_200 = 60.0F;
   private static final float TEXT_201 = 60.0F;
   private static final float TEXT_202 = 8.0F;
   private static final float TEXT_203 = 0.125F;
   private static final String N = "N";
   private static final float TEXT_204 = 14.0F;
   private static final float TEXT_205 = 20.0F;
   private static final float TEXT_206 = 8.0F;
   private static final float TEXT_207 = 8.0F;
   private static final float TEXT_208 = 60.0F;
   private static final float TEXT_209 = 0.01F;
   private static final float TEXT_210 = 22.0F;
   private static final float TEXT_211 = 8.0F;
   private static final float TEXT_212 = 255.0F;
   private static final float TEXT_213 = 255.0F;
   private static final float TEXT_214 = 14.0F;
   private static final float TEXT_215 = 8.0F;
   private static final float TEXT_216 = 1.9F;
   private static final float TEXT_217 = 255.0F;
   private static final float TEXT_218 = 12.0F;
   private static final float TEXT_219 = 43.0F;
   private static final float TEXT_220 = 20.0F;
   private static final String KLASSIKA = "Классика";
   private static final float TEXT_221 = 76.0F;
   private static final float TEXT_222 = 38.0F;
   private static final float TEXT_223 = 38.0F;
   private static final float TEXT_224 = 0.5F;
   private static final float TEXT_225 = 10.0F;
   private static final float TEXT_226 = 17.0F;
   private static final double amount10 = Math.PI * 2;
   private static final double TEXT_227 = -0.3;
   private static final double TEXT_228 = 0.3;
   private static final double TEXT_229 = 4.0;
   private static final double TEXT_230 = 20.0;
   private static final double TEXT_231 = 16.0;
   private static final double TEXT_232 = 34.0;
   private static final double TEXT_233 = 6.0;
   private static final double amount11 = Math.PI * 2;
   private static final double TEXT_234 = 8.0;
   private static final double TEXT_235 = 22.0;
   private static final double TEXT_236 = -6.0;
   private static final float TEXT_237 = 6.0F;
   private static final double TEXT_238 = -6.0;
   private static final float TEXT_239 = 6.0F;
   private static final double TEXT_240 = 5.0;
   private static final float TEXT_241 = 2.5F;
   private static final double amount12 = Math.PI * 2;
   private static final double TEXT_242 = 6.0;
   private static final double TEXT_243 = 16.0;
   private static final double TEXT_244 = -6.0;
   private static final float TEXT_245 = 6.0F;
   private static final double TEXT_246 = -6.0;
   private static final float TEXT_247 = 6.0F;
   private static final double TEXT_248 = 4.0;
   private static final float TEXT_249 = 0.05F;
   private static final float TEXT_250 = 0.35F;
   private static final float TEXT_251 = 1.5F;
   private static final float TEXT_252 = 58.0F;
   private static final float TEXT_253 = 0.06F;
   private static final float TEXT_254 = 74.0F;
   private static final double TEXT_255 = -3.5;
   private static final double TEXT_256 = 3.5;
   private static final double amount13 = -Math.PI * 9.0 / 10.0;
   private static final double amount14 = Math.PI * 9.0 / 10.0;
   private static final double TEXT_257 = 20.0;
   private static final double TEXT_258 = 52.0;
   private static final double TEXT_259 = 6.0;
   private static final double TEXT_260 = 16.0;
   private static final float TEXT_261 = 0.05F;
   private static final float TEXT_262 = 0.002F;
   private static final float TEXT_263 = 0.02F;
   private static final float TEXT_264 = 0.18F;
   private static final double amount15 = 1.0E-4;
   private static final double amount16 = Math.PI;
   private static final double TEXT_265 = 2.0;
   private static final double TEXT_266 = 1.4;
   private static final double TEXT_267 = 1.05;
   private static final double TEXT_268 = 2.4;
   private static final double amount17 = Math.PI;
   private static final double TEXT_269 = 2.0;
   private static final double TEXT_270 = -0.55;
   private static final double TEXT_271 = 0.55;
   private static final double TEXT_272 = 0.35;
   private static final double TEXT_273 = 1.05;
   private static final double TEXT_274 = -0.2;
   private static final double TEXT_275 = 0.35;
   private static final double TEXT_276 = -3.5;
   private static final double TEXT_277 = 3.5;
   private static final float TEXT_278 = 255.0F;
   private static final float TEXT_279 = 10.0F;
   private static final float TEXT_280 = 0.75F;
   private static final float TEXT_281 = 6.0F;
   private static final float TEXT_282 = 6.0F;
   private static final float TEXT_283 = 8.0F;
   private static final float TEXT_284 = 8.0F;
   private static final float TEXT_285 = 3.0F;
   private static final float TEXT_286 = 6.0F;
   private static final float TEXT_287 = 6.0F;
   private static final float TEXT_288 = 8.0F;
   private static final float TEXT_289 = 8.0F;
   private static final float TEXT_290 = 3.0F;
   private static final float TEXT_291 = 0.15F;
   private static final float TEXT_292 = 0.6F;
   private static final float TEXT_293 = 0.4F;
   private static final float TEXT_294 = 3.0F;
   private static final float TEXT_295 = 0.8F;
   private static final float TEXT_296 = 0.2F;
   private static final float TEXT_297 = 0.01F;
   private static final float TEXT_298 = 0.75F;
   private static final float TEXT_299 = 0.25F;
   private static final double TEXT_300 = 255.0;
   private static final float TEXT_301 = 0.5F;
   private static final float TEXT_302 = 2.2F;
   private static final float TEXT_303 = 0.11F;
   private static final float TEXT_304 = 0.004F;
   private static final float TEXT_305 = 0.7F;
   private static final float TEXT_306 = -22.0F;
   private static final float TEXT_307 = 20.0F;
   private static final float TEXT_308 = 20.0F;
   private static final float TEXT_309 = 20.0F;
   private static final float TEXT_310 = 20.0F;
   private static final float TEXT_311 = 20.0F;
   private static final float TEXT_312 = 20.0F;
   private static final float TEXT_313 = 20.0F;
   private static final float TEXT_314 = 20.0F;
   private static final float TEXT_315 = 74.0F;
   private static final float TEXT_316 = 12.0F;
   private static final String H = "h";
   private static final float TEXT_317 = 74.0F;
   private static final float TEXT_318 = 74.0F;
   private static final String H2 = "h";
   private static final float TEXT_319 = 15.0F;
   private static final float TEXT_320 = 4.0F;
   private static final float TEXT_321 = 36.0F;
   private static final float TEXT_322 = 78.0F;
   private static final float TEXT_323 = 74.0F;
   private static final float TEXT_324 = 13.0F;
   private static final float TEXT_325 = 4.0F;
   private static final float TEXT_326 = 29.0F;
   private static final String HUD_TARGET_SKIN = "hud/target_skin";
   private static final String HUD_TARGET_SKIN2 = "hud/target_skin_hit";

   private void render(float var1, float var2, boolean var3, float var4, float var5, float var6) {
      if (!this.checkboxSetting2.getValue()) {
         this.setHealthValues(var1, var2, var3);
      } else {
         float var7 = var3 ? this.value10 : this.value9;
         float var8 = var3 ? this.value8 : this.value6;
         boolean var9 = var8 >= 0.0F && var2 < var8 - TEXT_261;
         boolean var10 = var7 >= 0.0F && var1 < var7 - TEXT_262;
         if (var9 || var10) {
            float var11 = var7 < 0.0F ? var1 : var7;
            float var12 = Math.min(var1, var11);
            float var13 = Math.max(var1, var11);
            float var14 = Math.max(TEXT_263, var13 - var12);
            int var15 = var9 ? Math.round(this.sliderSetting.getValue()) : Math.max(2, Math.round(this.sliderSetting.getValue() * TEXT_264));
            ThreadLocalRandom var16 = ThreadLocalRandom.current();
            boolean var17 = this.isClassic();
            int var18 = var3 ? count2 : 0;
            double var19 = this.value14 > amount15 ? var14 / this.value14 * amount16 * TEXT_265 : TEXT_266;

            for (int var21 = 0; var21 < var15; var21++) {
               double var22 = var12 + var14 * Math.pow(var16.nextDouble(), var9 ? TEXT_267 : TEXT_268);
               double var24 = var22 * amount17 * TEXT_269;
               double var26 = var6 + var16.nextDouble(TEXT_270, TEXT_271);
               double var28 = -var19 * var16.nextDouble(TEXT_272, TEXT_273) + var16.nextDouble(TEXT_274, TEXT_275);
               double var30 = var16.nextDouble(TEXT_276, TEXT_277);
               this.targetHudStateList.add(new TargetHud.TargetHudState(var4, var5, var26, var24, var28, var30, var18, var17));
            }
         }

         this.setHealthValues(var1, var2, var3);
      }
   }

   public TargetHud(
      MultiChoiceSetting var1, CheckboxSetting var2, CheckboxSetting var3, SliderSetting var4, MultiChoiceSetting var5, CheckboxSetting var6
   ) {
      super(TARGETHUD, TEXT_50, TEXT_51, TEXT_52, TEXT_53);
      this.animation = new CategoryAnimation(0.0F, TEXT_54, EasingCurves.doubleTransform6);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_55, EasingCurves.doubleTransform27);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_56, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(0.0F, TEXT_57, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(0.0F, TEXT_58, EasingCurves.doubleTransform6);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_59, EasingCurves.doubleTransform6);
      this.animation7 = new CategoryAnimation(0.0F, TEXT_60, EasingCurves.doubleTransform6);
      this.numberAnimator = new NumberAnimator();
      this.animation8 = new CategoryAnimation(0.0F, TEXT_61, EasingCurves.doubleTransform6);
      this.animation9 = new CategoryAnimation(0.0F, TEXT_62, EasingCurves.doubleTransform6);
      this.decimalFormat = new DecimalFormat(TEXT_63, new DecimalFormatSymbols(Locale.US));
      this.targetHudStateList = new CopyOnWriteArrayList<>();
      this.entity = null;
      this.batchedItemEntrys = new BatchedItemAtlas.BatchedItemEntry[6];
      this.itemStack = ItemStack.EMPTY;
      this.value5 = TEXT_64;
      this.value6 = TEXT_65;
      this.value7 = TEXT_66;
      this.value8 = TEXT_67;
      this.value9 = TEXT_68;
      this.value10 = TEXT_69;
      this.value11 = TEXT_70;
      this.value12 = 0.0F;
      this.eventListener = this::render;

      for (int var7 = 0; var7 < this.batchedItemEntrys.length; var7++) {
         this.batchedItemEntrys[var7] = new BatchedItemAtlas.BatchedItemEntry(true);
      }

      this.multiChoiceSetting = var1;
      this.checkboxSetting = var2;
      this.checkboxSetting2 = var3;
      this.sliderSetting = var4;
      this.multiChoiceSetting2 = var5;
      this.checkboxSetting3 = var6;
      this.targethud = new SettingsPopup(TARGETHUD2, var2, var4, var5, var6, ZAMENIT_SKIN, var1, var3, OT_POLOSKI);
   }

   private void setHealthValues(float var1, float var2, boolean var3) {
      if (var3) {
         this.value10 = var1;
         this.value8 = var2;
      } else {
         this.value9 = var1;
         this.value6 = var2;
      }
   }

   private void setPosition(float var1, float var2, boolean var3) {
      if (var3) {
         this.value7 = var1;
         this.value8 = var2;
      } else {
         this.value5 = var1;
         this.value6 = var2;
      }
   }

   private float getHudHeight() {
      return this.multiChoiceSetting.matchesOption(TEXT_111) ? TEXT_112 : TEXT_113;
   }

   private void renderTarget(LivingEntity var1, float var2) {
      this.renderHealth(var1, var2, TEXT_221, TEXT_222, TEXT_223);
   }

   private float getWidth(Entity var1) {
      if (this.multiChoiceSetting.matchesOption(TEXT_81)) {
         return TEXT_82;
      }

      if (var1 == null) {
         return TEXT_83;
      }

      float var2 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.formatName(var1), TEXT_84, 0.0F);
      return Math.max(TEXT_85, TEXT_86 + var2 + TEXT_87);
   }

   private float getScale() {
      return 1.0F - TEXT_187 * (1.0F - this.animation2.getValue());
   }

   private void render(LivingEntity var1, float var2, float var3, GuiGraphicsExtractor var4, float var5) {
      ArrayList var6 = new ArrayList();

      for (EquipmentSlot var8 : EquipmentSlotGroup.ARMOR) {
         if (var8.getType() == Type.HUMANOID_ARMOR) {
            ItemStack var9 = var1.getItemBySlot(var8);
            if (!var9.isEmpty()) {
               var6.add(var9);
            }
         }
      }

      int var16 = var6.size();
      ItemStack var17 = var1.getOffhandItem();
      ItemStack var18 = var1.getMainHandItem();
      int var10 = var16 + (var17.isEmpty() ? 0 : 1) + (var18.isEmpty() ? 0 : 1);
      if (var10 > 0) {
         int var11 = 0;
         float var12 = 0.0F;
         float var13 = this.snapToPixel(var3, TEXT_306);
         if (!var17.isEmpty()) {
            Render2D.drawItem(this.snapToPixel(var2, var12), var13, TEXT_307, TEXT_308, var17, true, this.batchedItemEntrys[var11++]);
            var12 += TEXT_309;
         }

         if (!var18.isEmpty()) {
            Render2D.drawItem(this.snapToPixel(var2, var12), var13, TEXT_310, TEXT_311, var18, true, this.batchedItemEntrys[var11++]);
            var12 += TEXT_312;
         }

         for (int var14 = 0; var14 < var16; var14++) {
            float var15 = this.snapToPixel(var2, var12 + var14 * 20);
            Render2D.drawItem(var15, var13, TEXT_313, TEXT_314, (ItemStack)var6.get(var14), true, this.batchedItemEntrys[var11++]);
         }
      }
   }

   private void render(Entity var1, float var2, float var3, float var4, Render2DEvent var5) {
      if (var1 instanceof LivingEntity var6) {
         if (this.multiChoiceSetting.matchesOption(TEXT_88)) {
            this.renderHealthBar(var1, var6, var2, var3);
         } else {
            var3 += TEXT_89 * (1.0F - this.animation2.getValue());
            float var7 = this.animation.getValue();
            float var8 = var4 - TEXT_90 - TEXT_91;
            float var9 = this.getTargetHealth(var6);
            float var10 = var6.getAbsorptionAmount();
            float var11 = var6.getMaxHealth();
            ItemStack var12 = this.getUseItem(var6);
            if (!var12.isEmpty()) {
               this.itemStack = var12.copy();
            }

            this.animation8.setTargetValue(var12.isEmpty() ? 0.0F : 1.0F);
            float var13 = Math.min(this.animation4.getValue() / var11, 1.0F);
            float var14 = var8 * var13;
            float var15 = Math.min(this.animation9.getValue() / var11, 1.0F);
            float var16 = var8 * var15;
            this.renderTarget(var6, var4);
            this.render(var14, var9);
            this.render(var16, var10, true);
            float var17 = this.getScale();
            float var18 = this.getProgress();
            RenderContext.setValue(TEXT_92 * this.animation.getValue());
            WorldToScreen.renderQuad(var2, var3, var4, TEXT_93, var17);
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            Render2D.drawRect(var2, var3, var4, TEXT_94, TEXT_95);
            this.renderTarget(var1, var2, var3, -1, var7);
            this.renderTooltip(var6, var12, var2, var3, var5.getGraphics(), var7);
            int var19 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
            int var20 = ColorHelper.withAlpha(
               ThemeManager.getThemeColor2(ThemeColor.MAIN), ThemeManager.getAlpha(ThemeColor.MAIN) / TEXT_96 * TEXT_97
            );
            Render2D.drawRoundedRect4(var2 + TEXT_98, var3 + TEXT_99, var8, TEXT_100, TEXT_101, var20);
            Render2D.drawRoundedRect4(var2 + TEXT_102, var3 + TEXT_103, var14 * var18, TEXT_104, TEXT_105, var19);
            if (var16 > 0.0F) {
               Render2D.drawRoundedRect4(var2 + TEXT_106, var3 + TEXT_107, var16 * var18, TEXT_108, TEXT_109, count2);
            }

            this.renderName(var1, var2, var3, var9, var14, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT), var10);
            RenderContext.disable();
            this.render(var6, var2, var3, var5.getGraphics(), var7);
            this.renderTargetInfo(var2, var3, var7);
            Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            WorldToScreen.project(var2, var3, var4, TEXT_110, var17);
            RenderContext.resetValue();
         }
      }
   }

   private void renderAvatar(Entity var1, float var2, float var3) {
      if (!this.checkboxSetting3.getValue()) {
         if (var1 instanceof LivingEntity var6) {
            GpuTextureView var7 = SkinTextureProvider.getSkinTextureView(var6);
            if (var7 != null) {
               Render2D.drawTexture3(
                  var2 + TEXT_178, var3 + TEXT_179, TEXT_180, TEXT_181, new Vector4f(TEXT_182), new Vector4f(TEXT_183), new Vector4i(-1), var7
               );
            }
         }
      } else {
         Identifier var4 = var1 instanceof LivingEntity var5 && var5.hurtTime > 0 ? identifier2 : identifier;
         Render2D.drawTextBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         Render2D.drawTexture(
            var2 + TEXT_173, var3 + TEXT_174, TEXT_175, TEXT_176, new Vector4f(TEXT_177), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var4
         );
      }
   }

   private void renderNumber(float var1, float var2, int var3) {
      String var4 = this.numberAnimator.getText2();
      float var5 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var4, TEXT_169, 0.0F);
      if (!this.numberAnimator.isAnimating()) {
         Render2D.drawText(Fonts.getMediumFontPacket(), var4, var1 - var5 / 2.0F, var2, 13, var3);
      } else {
         String var6 = this.numberAnimator.getText();
         float var7 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var6, TEXT_170, 0.0F);
         float var8 = this.numberAnimator.getEased();
         float var9 = this.numberAnimator.compareTo() * 17;
         float var10 = Math.max(var5, var7) + TEXT_171;
         Render2D.drawTextBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         RenderContext.pushClipRect(var1 - var10 / 2.0F, var2 - 1.0F, var10, TEXT_172);

         try {
            RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var1 - var7 / 2.0F, var2 + var9 * var8, 13, var3);
            RenderContext.drawText(Fonts.getMediumFontPacket(), var4, var1 - var5 / 2.0F, var2 - var9 * (1.0F - var8), 13, var3);
         } finally {
            RenderContext.popState();
         }
      }
   }

   private boolean isClassic() {
      return this.multiChoiceSetting2.matchesOption(KLASSIKA);
   }

   private void renderTargetInfo(float var1, float var2, float var3) {
      if (this.checkboxSetting.getValue() || this.checkboxSetting2.getValue() || !this.targetHudStateList.isEmpty()) {
         long var4 = System.currentTimeMillis();
         this.targetHudStateList.removeIf(var2x -> var4 - var2x.time > var2x.time2);
         int var6 = ThemeManager.getThemeColor2(ThemeColor.MAIN);

         for (TargetHud.TargetHudState var8 : this.targetHudStateList) {
            int var9 = var8.count != 0 ? var8.count : var6;
            float var10 = var8.count != 0 ? 1.0F : ThemeManager.getAlpha(ThemeColor.MAIN) / TEXT_278;
            if (var8.enabled && !var8.enabled2) {
               var8.value4 = RotationMath.lerpAngle(var8.value4, 1.0F, TEXT_279);
               var8.position = RotationMath.lerpVector(var8.position, var8.position2, TEXT_280);
               float var27 = 1.0F - (float)(var4 - var8.time) / (float)var8.time2;
               float var29 = var1 + (float)var8.position.x;
               float var31 = var2 + (float)var8.position.y;
               Render2D.drawRoundedRect4(
                  var29 - TEXT_281, var31 - TEXT_282, TEXT_283, TEXT_284, TEXT_285, ColorHelper.withAlpha(var9, var10 * var8.value4 * var27 * var3)
               );
            } else {
               var8.updateAnimation(this.value14, var4);
               if (var8.enabled) {
                  float var26 = 1.0F - (float)(var4 - var8.time) / (float)var8.time2;
                  float var28 = var1 + (float)var8.amount;
                  float var30 = var2 + (float)var8.amount2;
                  Render2D.drawRoundedRect4(
                     var28 - TEXT_286, var30 - TEXT_287, TEXT_288, TEXT_289, TEXT_290, ColorHelper.withAlpha(var9, var10 * var26 * var3)
                  );
               } else {
                  float var11 = (float)(var4 - var8.time) / (float)var8.time2;
                  float var12 = Math.min(var11 / TEXT_291, 1.0F);
                  float var13 = 1.0F - Math.max(0.0F, (var11 - TEXT_292) / TEXT_293);
                  float var14 = var12 * var12 * (TEXT_294 - 2.0F * var12) * var13;
                  float var15 = TEXT_295 + TEXT_296 * (float)Math.sin((float)(var4 - var8.time) * TEXT_297 + var8.value2);
                  float var16 = var8.value * (TEXT_298 + TEXT_299 * var13);
                  int var17 = ColorHelper.lerpColor(var9, ColorHelper.packArgb(255, 255, 255, TEXT_300), var8.value3 * TEXT_301);
                  float var18 = var1 + (float)var8.amount;
                  float var19 = var2 + (float)var8.amount2;
                  float var20 = var3 * var14 * var15;
                  float var21 = var16 * TEXT_302;

                  for (int var22 = (int)var21; var22 > 0; var22--) {
                     float var23 = 1.0F - var22 / var21;
                     float var24 = var20 * TEXT_303 * var23 * var23;
                     if (!(var24 <= TEXT_304)) {
                        float var25 = var16 + var22;
                        Render2D.drawRoundedRect4(
                           var18 - var25, var19 - var25, var25 * 2.0F, var25 * 2.0F, var25 - 1.0F, ColorHelper.withAlpha(var9, var24)
                        );
                     }
                  }

                  Render2D.drawRoundedRect4(
                     var18 - var16, var19 - var16, var16 * 2.0F, var16 * 2.0F, var16 - 1.0F, ColorHelper.withAlpha(var17, var20 * TEXT_305)
                  );
               }
            }
         }
      }
   }

   private void render(float var1, float var2) {
      this.render(var1, var2, false);
   }

   private Entity resolveEntity(LivingEntity var1) {
      return (Entity)(var1 == null && mc.gui.screen() instanceof ChatScreen ? mc.player : var1);
   }

   @Override
   public void render20() {
      this.targethud.reset();
   }

   @Override
   public void render() {
      this.targethud.resetToggles();
   }

   private void renderHealthBar(Entity var1, LivingEntity var2, float var3, float var4) {
      float var5 = this.animation.getValue();
      float var6 = TEXT_114 + TEXT_115 * var5;
      float var7 = this.animation5.getValue();
      float var8 = this.animation6.getValue();
      float var9 = this.animation7.getValue();
      float var10 = Math.max(1.0F, var2.getMaxHealth());
      float var11 = Math.clamp(var7 / var10, 0.0F, 1.0F);
      float var12 = Math.clamp(var8 / var10, 0.0F, 1.0F);
      float var13 = var2.getAbsorptionAmount();
      float var14 = Math.clamp(this.animation9.getValue() / var10, 0.0F, 1.0F);
      float var15 = TEXT_116;
      float var16 = TEXT_117;
      float var17 = TEXT_118;
      this.renderHealth(var2, TEXT_119, TEXT_120, TEXT_121, TEXT_122);
      this.render(var11, this.getTargetHealth(var2), false, var15, var16, var17);
      this.render(var14, var13, true, var15, var16, var17);
      RenderContext.setValue(TEXT_123 * var5);
      WorldToScreen.renderQuad(var3, var4, TEXT_124, TEXT_125, var6);
      Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
      Render2D.drawRect(var3, var4, TEXT_126, TEXT_127, TEXT_128);
      this.renderAvatar(var1, var3, var4);
      String var18 = this.formatName(var1);
      Render2D.drawTextComponent(
         Fonts.getMediumFontPacket(),
         Component.literal(var18),
         var3 + TEXT_129,
         var4 + TEXT_130,
         14,
         ColorHelper.packRgb(255, 255, 255),
         TEXT_131,
         TEXT_132
      );
      ItemStack[] var19 = new ItemStack[]{
         var2.getItemBySlot(EquipmentSlot.FEET),
         var2.getItemBySlot(EquipmentSlot.LEGS),
         var2.getItemBySlot(EquipmentSlot.CHEST),
         var2.getItemBySlot(EquipmentSlot.HEAD),
         var2.getMainHandItem(),
         var2.getOffhandItem()
      };
      ArrayList var20 = new ArrayList();

      for (ItemStack var24 : var19) {
         if (!var24.isEmpty()) {
            var20.add(var24);
         }
      }

      for (int var25 = 0; var25 < var20.size(); var25++) {
         float var27 = this.snapToPixel(var3, 60 + var25 * 18);
         float var29 = this.snapToPixel(var4, TEXT_133);
         Render2D.drawItem(var27, var29, TEXT_134, TEXT_135, (ItemStack)var20.get(var25), false, this.batchedItemEntrys[var25]);
      }

      int var26 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var28 = ColorHelper.withAlpha(var26, ThemeManager.getAlpha(ThemeColor.MAIN) / TEXT_136 * TEXT_137);
      float var30 = TEXT_138 + TEXT_139 * var9;
      Render2D.drawRect(var3 + TEXT_140, var4 + TEXT_141, TEXT_142, TEXT_143, 1.0F, var28);
      if (var12 > var11 + TEXT_144) {
         Render2D.drawRect(var3 + TEXT_145, var4 + TEXT_146, TEXT_147, TEXT_148, var12, ColorHelper.withAlpha(var26, TEXT_149));
      }

      if (var11 > TEXT_150) {
         if (var9 > TEXT_151) {
            Render2D.drawRect(var3 + TEXT_152, var4 + TEXT_153, TEXT_154, TEXT_155, var11, ColorHelper.withAlpha(var26, TEXT_156 * var9));
         }

         Render2D.drawRect(var3 + TEXT_157, var4 + TEXT_158, TEXT_159, var30, var11, var26);
      }

      if (var14 > TEXT_160) {
         Render2D.drawRect(var3 + TEXT_161, var4 + TEXT_162, TEXT_163, var30, var14, count2);
      }

      int var31 = ColorHelper.lerpColor(ColorHelper.packRgb(255, 255, 255), var26, TEXT_164 * var9);
      this.renderNumber(var3 + TEXT_165, var4 + TEXT_166, var31);
      RenderContext.disable();
      this.renderTargetInfo(var3, var4, var5);
      Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
      WorldToScreen.project(var3, var4, TEXT_167, TEXT_168, var6);
      RenderContext.resetValue();
   }

   private void renderTooltip(LivingEntity var1, ItemStack var2, float var3, float var4, GuiGraphicsExtractor var5, float var6) {
      float var7 = var3 + TEXT_206;
      float var8 = var4 + TEXT_207;
      float var9 = TEXT_208;
      float var10 = this.animation8.getValue() * var6;
      if (!(var10 <= TEXT_209)) {
         Render2D.drawTextBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         Render2D.drawRoundedRect(var7, var8, var9, var9, TEXT_210, TEXT_211, ColorHelper.packArgb(255, 255, 255, TEXT_212 * var10));
         ItemStack var11 = var2.isEmpty() ? this.itemStack : var2;
         if (!var11.isEmpty()) {
            Render2D.drawTextBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
            RenderContext.setValue(TEXT_213 * var10);
            RenderContext.drawItem(var11, var7 + TEXT_214, var8 + TEXT_215, TEXT_216, false);
            RenderContext.setValue(TEXT_217 * this.animation.getValue());
         }

         if (!var2.isEmpty()) {
            String var12 = this.formatUseTime(var1);
            float var13 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var12, TEXT_218, 0.0F);
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var12, var7 + var9 / 2.0F - var13 / 2.0F, var8 + TEXT_219, 12, ColorHelper.withAlpha(-1, var10)
            );
         }
      }
   }

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(INFORMATSIYA_O_TARGET)) {
         this.animation.snapTo(0.0F);
         this.animation2.snapTo(0.0F);
         this.animation3.snapTo(0.0F);
         this.enabled3 = false;
         this.targetHudStateList.clear();
         this.time3 = 0L;
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         RenderContext.setMatrix(new Matrix4f());
         long var2 = System.nanoTime();
         this.value14 = this.time3 == 0L ? 0.0F : Math.min(TEXT_71, (float)(var2 - this.time3) / value15);
         this.time3 = var2;
         float var4 = this.getValue();
         float var5 = this.getLayoutY();
         LivingEntity var6 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
         Entity var7 = this.resolveEntity(var6);
         float var8 = var7 != null ? 1.0F : 0.0F;
         if ((var7 != null ? var7 : this.entity) instanceof LivingEntity var10) {
            float var11 = this.getTargetHealth(var10);
            float var12 = var10.getAbsorptionAmount();
            if (var7 != this.entity && var7 != null) {
               this.animation4.snapTo(var11);
               this.animation5.snapTo(var11);
               this.animation6.snapTo(var11);
               this.animation7.snapTo(0.0F);
               this.value11 = var11;
               this.numberAnimator.reset(Math.round(var11));
               this.animation9.snapTo(var12);
               this.animation8.snapTo(0.0F);
               this.itemStack = ItemStack.EMPTY;
               this.value5 = TEXT_72;
               this.value6 = TEXT_73;
               this.value7 = TEXT_74;
               this.value8 = TEXT_75;
               this.value9 = TEXT_76;
               this.value10 = TEXT_77;
               this.value12 = 0.0F;
               this.value13 = 0.0F;
               this.targetHudStateList.clear();
            }

            this.animation9.setTargetValue(var12);
            this.animation4.setTargetValue(var11);
            if (this.multiChoiceSetting.matchesOption(TEXT_78)) {
               if (this.value11 >= 0.0F && Math.abs(var11 - this.value11) > TEXT_79) {
                  this.animation7.snapTo(1.0F);
               }

               this.animation5.setTargetValue(var11);
               this.animation6.setTargetValue(var11);
               this.animation7.setTargetValue(0.0F);
               this.numberAnimator.setValue(Math.round(var11), this.value14);
               this.value11 = var11;
            }
         }

         this.update(var8);
         if (this.animation.getValue() < TEXT_80) {
            this.targetHudStateList.clear();
            this.setValue3(0.0F);
            this.setValue4(0.0F);
         } else {
            Entity var16 = var7 != null ? var7 : this.entity;
            float var17 = this.getWidth(var16);
            if (this.animation.getValue() > 0.0F) {
               this.drawBackground();

               try {
                  this.render(var16, var4, var5, var17, var1);
               } finally {
                  this.endBatch();
               }
            }

            this.entity = var7 != null ? var7 : this.entity;
            this.setValue4(this.getHudHeight());
            this.setValue3(var17);
         }
      }
   }

   private String formatUseTime(LivingEntity var1) {
      float var2 = Math.max(0, var1.getUseItemRemainingTicks()) / TEXT_220;
      return this.decimalFormat.format(var2) + "";
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 1 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
         this.targethud.updatePosition(var1, var2, this.getScaledWidth());
         return true;
      } else {
         return this.targethud.onMouseClicked(var1, var2, var3);
      }
   }

   private float getProgress() {
      return Math.clamp((this.animation3.getValue() - TEXT_188) / TEXT_189, 0.0F, 1.0F);
   }

   @Generated
   public CopyOnWriteArrayList<TargetHud.TargetHudState> getTargetHudStateList() {
      return this.targetHudStateList;
   }

   private void renderTarget(Entity var1, float var2, float var3, int var4, float var5) {
      if (this.checkboxSetting3.getValue()) {
         Identifier var7 = identifier;
         if (var1 instanceof LivingEntity var8 && var8.hurtTime > 0) {
            var7 = identifier2;
         }

         Render2D.drawTextBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
         Render2D.drawTexture(
            var2 + TEXT_190,
            var3 + TEXT_191,
            TEXT_192,
            TEXT_193,
            new Vector4f(TEXT_194, TEXT_195, TEXT_196, TEXT_197),
            new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
            new Vector4i(ColorHelper.withAlpha(-1, var5)),
            var7
         );
      } else if (var1 instanceof LivingEntity var6) {
         GpuTextureView var9 = SkinTextureProvider.getSkinTextureView(var6);
         if (var9 == null) {
            return;
         }

         Render2D.drawTexture3(var2 + TEXT_198, var3 + TEXT_199, TEXT_200, TEXT_201, new Vector4f(TEXT_202), new Vector4f(TEXT_203), new Vector4i(-1), var9);
      } else {
         Render2D.drawText(Fonts.getIconFontPacket(), N, var2 + TEXT_204, var3 + TEXT_205, 38, var4);
      }
   }

   private void renderHealth(LivingEntity var1, float var2, float var3, float var4, float var5) {
      float var6 = var1.hurtTime > 0 ? Math.min(TEXT_224, (float)var1.hurtTime / Math.max(1, var1.hurtDuration)) : 0.0F;
      if (!this.checkboxSetting.getValue()) {
         this.value12 = var6;
      } else {
         boolean var7 = this.isClassic();
         int var8 = Math.max(1, Math.round(this.sliderSetting.getValue()));
         ThreadLocalRandom var9 = ThreadLocalRandom.current();
         if (var6 > this.value12) {
            if (var7) {
               for (int var10 = 0; var10 < var8; var10++) {
                  this.targetHudStateList.add(new TargetHud.TargetHudState(new Vec3(var4 + 2.0F, var5 + 2.0F, 0.0)));
               }
            } else {
               int var19 = Math.max(1, Math.round(var8 * TEXT_225 / TEXT_226));
               int var11 = Math.max(0, var8 - var19);

               for (int var12 = 0; var12 < var19; var12++) {
                  double var13 = amount10 * var12 / var19 + var9.nextDouble(TEXT_227, TEXT_228);
                  double var15 = var9.nextDouble(TEXT_229, TEXT_230);
                  double var17 = var9.nextDouble(TEXT_231, TEXT_232);
                  this.targetHudStateList
                     .add(
                        new TargetHud.TargetHudState(
                           var4 + Math.cos(var13) * var15, var5 + Math.sin(var13) * var15, Math.cos(var13) * var17, Math.sin(var13) * var17 - TEXT_233
                        )
                     );
               }

               for (int var21 = 0; var21 < var11; var21++) {
                  double var23 = var9.nextDouble(amount11);
                  double var24 = var9.nextDouble(TEXT_234, TEXT_235);
                  this.targetHudStateList
                     .add(
                        new TargetHud.TargetHudState(
                           var9.nextDouble(TEXT_236, var2 + TEXT_237),
                           var9.nextDouble(TEXT_238, var3 + TEXT_239),
                           Math.cos(var23) * var24,
                           Math.sin(var23) * var24 - TEXT_240
                        )
                     );
               }
            }
         }

         this.value12 = var6;
         if (!var7) {
            this.value13 = this.value13 + this.value14 * TEXT_241;

            while (this.value13 >= 1.0F) {
               this.value13--;
               if (this.targetHudStateList.size() >= Math.max(40, var8 * 2)) {
                  break;
               }

               double var20 = var9.nextDouble(amount12);
               double var22 = var9.nextDouble(TEXT_242, TEXT_243);
               this.targetHudStateList
                  .add(
                     new TargetHud.TargetHudState(
                        var9.nextDouble(TEXT_244, var2 + TEXT_245),
                        var9.nextDouble(TEXT_246, var3 + TEXT_247),
                        Math.cos(var20) * var22,
                        Math.sin(var20) * var22 - TEXT_248
                     )
                  );
            }
         }
      }
   }

   private void update(float var1) {
      boolean var2 = var1 > 0.0F;
      if (var2 != this.enabled3) {
         if (var2 && this.animation.getValue() < TEXT_184) {
            this.animation2.snapTo(0.0F);
            this.animation3.snapTo(0.0F);
         }

         this.animation2.setTransform(var2 ? EasingCurves.doubleTransform27 : EasingCurves.doubleTransform6);
         this.animation2.setDuration(var2 ? TEXT_185 : TEXT_186);
         this.enabled3 = var2;
      }

      this.animation.setTargetValue(var1);
      this.animation2.setTargetValue(var1);
      if (var2) {
         this.animation3.setTargetValue(1.0F);
      }
   }

   private void renderName(Entity var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      String var8 = this.formatName(var1);
      Render2D.drawText(Fonts.getMediumFontPacket(), var8, var2 + TEXT_315, var3 + TEXT_316, 16, var6);
      Render2D.drawText(
         Fonts.getIconFontPacket(),
         H,
         var2 + Math.max(TEXT_317, TEXT_318 + var5 - Fonts.getIconFontPacket().getBitmapFont().getTextWidth(H2, TEXT_319, 0.0F) / 2.0F - TEXT_320),
         var3 + TEXT_321,
         15,
         var6
      );
      Render2D.drawText(
         Fonts.getMediumFontPacket(),
         (int)var4 + "",
         var2 + Math.max(TEXT_322, TEXT_323 + var5 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth((int)var4 + "", TEXT_324, 0.0F) / 2.0F - TEXT_325),
         var3 + TEXT_326,
         13,
         var6
      );
   }

   private String formatName(Entity var1) {
      if (var1 == null) {
         return "";
      } else {
         return var1 instanceof Player var2 ? NameProtectFormatter.getDisplayName(var2) : NameProtectFormatter.applyNameProtection(var1.getName().getString());
      }
   }

   private void render(float var1, float var2, boolean var3) {
      if (!this.checkboxSetting2.getValue()) {
         this.setPosition(var1, var2, var3);
      } else {
         float var4 = var3 ? this.value7 : this.value5;
         float var5 = var3 ? this.value8 : this.value6;
         boolean var6 = var5 >= 0.0F && var2 < var5 - TEXT_249;
         boolean var7 = var4 >= 0.0F && var1 < var4 - TEXT_250;
         if (var6 || var7) {
            float var8 = Math.max(var1, var4);
            float var9 = Math.max(TEXT_251, var8 - var1);
            float var10 = TEXT_252;
            int var11 = var6 ? Math.round(this.sliderSetting.getValue()) : Math.max(1, Math.round(this.sliderSetting.getValue() * TEXT_253));
            ThreadLocalRandom var12 = ThreadLocalRandom.current();
            boolean var13 = this.isClassic();
            int var14 = var3 ? count2 : 0;

            for (int var15 = 0; var15 < var11; var15++) {
               double var16 = TEXT_254 + var1 + var12.nextDouble(0.0, var9);
               double var18 = var10 + var12.nextDouble(TEXT_255, TEXT_256);
               if (var13) {
                  this.targetHudStateList.add(new TargetHud.TargetHudState(new Vec3(var16, var18, 0.0), var14));
               } else {
                  double var20 = var12.nextDouble(amount13, amount14);
                  double var22 = var12.nextDouble(TEXT_257, TEXT_258);
                  this.targetHudStateList
                     .add(
                        new TargetHud.TargetHudState(
                           var16, var18, Math.cos(var20) * var22, Math.sin(var20) * var22 - var12.nextDouble(TEXT_259, TEXT_260), var14
                        )
                     );
               }
            }
         }

         this.setPosition(var1, var2, var3);
      }
   }

   private float snapToPixel(float var1, float var2) {
      float var3 = GuiScaleUtil.getGuiScale();
      return var1 + (Math.round(var1 + var2 * var3) - var1) / var3;
   }

   private float getTargetHealth(LivingEntity var1) {
      boolean var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getScoreboardHP().isEnabled();
      if (var2) {
         float var3 = HealthHelper.getEntityHealth(var1);
         float var4 = var1.getHealth() + var1.getAbsorptionAmount();
         return var3 == Math.floor(var4) ? var1.getHealth() : Math.max(0.0F, var3);
      } else {
         return var1.getHealth();
      }
   }

   @Generated
   public SettingsPopup getTargethud() {
      return this.targethud;
   }

   private ItemStack getUseItem(LivingEntity var1) {
      if (!var1.isUsingItem()) {
         return ItemStack.EMPTY;
      }

      ItemStack var2 = var1.getUseItem();
      if (var2.isEmpty()) {
         return ItemStack.EMPTY;
      }

      ItemUseAnimation var3 = var2.getUseAnimation();
      return var3 != ItemUseAnimation.EAT && var3 != ItemUseAnimation.DRINK ? ItemStack.EMPTY : var2;
   }

   public static class TargetHudState {
      public final boolean enabled;
      public final boolean enabled2;
      public final int count;
      public final long time = System.currentTimeMillis();
      public final long time2;
      public final float value;
      public final float value2;
      public final float value3;
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public double amount8;
      public double amount9;
      public Vec3 position;
      public Vec3 position2;
      public float value4;
      public static final float TEXT_1 = 10.0F;
      public static final long TEXT_2 = 900L;
      public static final long TEXT_3 = 700L;
      public static final float TEXT_4 = 1.8F;
      public static final float TEXT_5 = 1.8F;
      public static final float TEXT_6 = 10.0F;
      public static final long TEXT_7 = 1250L;
      public static final long TEXT_8 = 750L;
      public static final float TEXT_9 = 4.0F;
      public static final long TEXT_10 = 900L;
      public static final long TEXT_11 = 700L;
      public static final float TEXT_12 = 1.8F;
      public static final float TEXT_13 = 1.8F;
      public static final float TEXT_14 = 10.0F;
      public static final float TEXT_15 = -75.0F;
      public static final float TEXT_16 = 75.0F;
      public static final float TEXT_17 = -75.0F;
      public static final float TEXT_18 = 75.0F;
      public static final float TEXT_19 = -75.0F;
      public static final float TEXT_20 = 75.0F;
      public static final long TEXT_21 = 1250L;
      public static final long TEXT_22 = 750L;
      public static final float TEXT_23 = 4.0F;
      public static final float TEXT_24 = 10.0F;
      public static final double TEXT_25 = 0.7;
      public static final double TEXT_26 = 3.2;
      public static final double TEXT_27 = 0.004;
      public static final float TEXT_28 = 4.0F;
      public static final double TEXT_29 = 0.4;
      public static final double TEXT_30 = 0.55;
      public static final double TEXT_31 = 0.55;
      public static final float TEXT_32 = 18.0F;
      public static final double TEXT_33 = 0.002;
      public static final float TEXT_34 = 4.0F;
      public static final double TEXT_35 = 6.0;
      public static final double TEXT_36 = 0.0017;
      public static final float TEXT_37 = 3.0F;
      public static final double TEXT_38 = 4.0;

      public TargetHudState(double var1, double var3, double var5, double var7) {
         this(var1, var3, var5, var7, 0);
      }

      public TargetHudState(Vec3 var1) {
         this(var1, 0);
      }

      public void updateAnimation(float var1, long var2) {
         if (this.enabled2) {
            this.amount9 = this.amount9 + this.amount3 * var1;
            this.amount7 = this.amount7 + this.amount4 * var1;
            this.amount7 = this.amount7 + (this.amount8 - this.amount7) * Math.min(1.0F, var1 * TEXT_24);
            this.amount3 = this.amount3 * Math.exp(-var1 * TEXT_25);
            this.amount4 = this.amount4 * Math.exp(-var1 * TEXT_26);
            double var4 = Math.sin(var2 * TEXT_27 + this.value2 * TEXT_28) * TEXT_29;
            this.amount = this.amount5 + Math.sin(this.amount9) * (this.amount7 + var4);
            this.amount2 = this.amount6 - Math.cos(this.amount9) * (this.amount7 + var4);
         } else {
            this.amount3 = this.amount3 * Math.exp(-var1 * TEXT_30);
            this.amount4 = this.amount4 * Math.exp(-var1 * TEXT_31);
            this.amount4 = this.amount4 + TEXT_32 * var1;
            this.amount = this.amount + (this.amount3 * var1 + Math.sin(var2 * TEXT_33 + this.value2 * TEXT_34) * TEXT_35 * var1);
            this.amount2 = this.amount2 + (this.amount4 * var1 + Math.cos(var2 * TEXT_36 + this.value2 * TEXT_37) * TEXT_38 * var1);
         }
      }

      public TargetHudState(Vec3 var1, int var2) {
         this.value2 = ThreadLocalRandom.current().nextFloat() * TEXT_14;
         this.value3 = ThreadLocalRandom.current().nextFloat();
         this.enabled = true;
         this.enabled2 = false;
         this.count = var2;
         this.position = var1;
         this.position2 = var1.add(
            -ThreadLocalRandom.current().nextFloat(TEXT_15, TEXT_16),
            -ThreadLocalRandom.current().nextFloat(TEXT_17, TEXT_18),
            -ThreadLocalRandom.current().nextFloat(TEXT_19, TEXT_20)
         );
         this.time2 = TEXT_21 + ThreadLocalRandom.current().nextLong(TEXT_22);
         this.value = TEXT_23;
      }

      public TargetHudState(double var1, double var3, double var5, double var7, double var9, double var11, int var13, boolean var14) {
         this.value2 = ThreadLocalRandom.current().nextFloat() * TEXT_6;
         this.value3 = ThreadLocalRandom.current().nextFloat();
         this.enabled = var14;
         this.enabled2 = true;
         this.count = var13;
         this.amount5 = var1;
         this.amount6 = var3;
         this.amount7 = var5;
         this.amount8 = var5;
         this.amount9 = var7;
         this.amount3 = var9;
         this.amount4 = var11;
         this.amount = var1 + Math.sin(var7) * var5;
         this.amount2 = var3 - Math.cos(var7) * var5;
         if (var14) {
            this.time2 = TEXT_7 + ThreadLocalRandom.current().nextLong(TEXT_8);
            this.value = TEXT_9;
         } else {
            this.time2 = TEXT_10 + ThreadLocalRandom.current().nextLong(TEXT_11);
            this.value = TEXT_12 + ThreadLocalRandom.current().nextFloat() * TEXT_13;
         }
      }

      public TargetHudState(double var1, double var3, double var5, double var7, int var9) {
         this.value2 = ThreadLocalRandom.current().nextFloat() * TEXT_1;
         this.value3 = ThreadLocalRandom.current().nextFloat();
         this.enabled = false;
         this.enabled2 = false;
         this.count = var9;
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.amount4 = var7;
         this.time2 = TEXT_2 + ThreadLocalRandom.current().nextLong(TEXT_3);
         this.value = TEXT_4 + ThreadLocalRandom.current().nextFloat() * TEXT_5;
      }
   }
}
