package dev.dimasik.client.module.movement;

import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.ElytraTarget;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.ElytraTargetEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ElytraBooster extends Module {
   private static final long TEXT_1100 = 190000000L;
   private static final float TEXT_246 = 6.0F;
   private static final int TEXT_310 = 20;
   public final MultiChoiceSetting mod;
   public final CheckboxSetting risovatTekuschiyYaw;
   public final StringSetting busterX;
   public final SliderSetting sliderSetting;
   public final SliderSetting sliderSetting2;
   public final SliderSetting sliderSetting3;
   public final SliderSetting sliderSetting4;
   public final SliderSetting sliderSetting5;
   public final SliderSetting sliderSetting6;
   public final SliderSetting sliderSetting7;
   public final SliderSetting sliderSetting8;
   public final SliderSetting sliderSetting9;
   public final StringSetting busterY;
   public final SliderSetting sliderSetting10;
   public final SliderSetting sliderSetting11;
   public final SliderSetting sliderSetting12;
   public final SliderSetting sliderSetting13;
   public final SliderSetting sliderSetting14;
   public final SliderSetting sliderSetting15;
   public final SliderSetting sliderSetting16;
   public final SliderSetting sliderSetting17;
   public final SliderSetting sliderSetting18;
   private final ElytraBooster.BoosterProfile boosterProfile;
   private final ElytraBooster.BoosterProfile boosterProfile2;
   private final EventListener<Render2DEvent> eventListener;
   private final EventListener<ElytraTargetEvent> eventListener2;
   private static final String ELYTRABOOSTER = "ElytraBooster";
   private static final String USILIVAET_USKORENIE_OT = "Усиливает ускорение от фейерверков при полёте на элитрах";
   private static final String MOD = "Мод";
   private static final String REALLYWORLD_1_16 = "ReallyWorld 1.16.5";
   private static final String REALLYWORLD_1_21 = "ReallyWorld 1.21.11";
   private static final String BRAVOHVH = "BravoHvH";
   private static final String CUSTOM = "Custom";
   private static final String RISOVAT_TEKUSCHIY_YAW = "Рисовать текущий Yaw или Pitch";
   private static final String BUSTER_X = "Бустер по X";
   private static final String TEXT_410 = "0-5 По X";
   private static final float TEXT_5 = 1.5F;
   private static final float TEXT_6 = 1.5F;
   private static final float TEXT_7 = 2.5F;
   private static final float TEXT_8 = 0.01F;
   private static final String TEXT_9 = "5-10 По X";
   private static final float TEXT_10 = 1.5F;
   private static final float TEXT_11 = 1.5F;
   private static final float TEXT_12 = 2.5F;
   private static final float TEXT_13 = 0.01F;
   private static final String TEXT_14 = "10-15 По X";
   private static final float TEXT_15 = 1.5F;
   private static final float TEXT_16 = 1.5F;
   private static final float TEXT_17 = 2.5F;
   private static final float TEXT_18 = 0.01F;
   private static final String TEXT_19 = "15-20 По X";
   private static final float TEXT_20 = 1.5F;
   private static final float TEXT_21 = 1.5F;
   private static final float TEXT_22 = 2.5F;
   private static final float TEXT_23 = 0.01F;
   private static final String TEXT_24 = "20-25 По X";
   private static final float TEXT_25 = 1.5F;
   private static final float TEXT_26 = 1.5F;
   private static final float TEXT_27 = 2.5F;
   private static final float TEXT_28 = 0.01F;
   private static final String TEXT_29 = "25-30 По X";
   private static final float TEXT_30 = 1.5F;
   private static final float TEXT_31 = 1.5F;
   private static final float TEXT_32 = 2.5F;
   private static final float TEXT_33 = 0.01F;
   private static final String TEXT_34 = "30-35 По X";
   private static final float TEXT_35 = 1.5F;
   private static final float TEXT_36 = 1.5F;
   private static final float TEXT_37 = 2.5F;
   private static final float TEXT_38 = 0.01F;
   private static final String TEXT_39 = "35-40 По X";
   private static final float TEXT_40 = 1.5F;
   private static final float TEXT_41 = 1.5F;
   private static final float TEXT_42 = 2.5F;
   private static final float TEXT_43 = 0.01F;
   private static final String TEXT_44 = "40-45 По X";
   private static final float TEXT_45 = 1.5F;
   private static final float TEXT_46 = 1.5F;
   private static final float TEXT_47 = 2.5F;
   private static final float TEXT_48 = 0.01F;
   private static final String BUSTER_Y = "Бустер по Y";
   private static final String TEXT_49 = "0-5 По Y";
   private static final float TEXT_50 = 1.5F;
   private static final float TEXT_51 = 1.5F;
   private static final float TEXT_52 = 2.5F;
   private static final float TEXT_53 = 0.01F;
   private static final String TEXT_54 = "5-10 По Y";
   private static final float TEXT_55 = 1.5F;
   private static final float TEXT_56 = 1.5F;
   private static final float TEXT_57 = 2.5F;
   private static final float TEXT_58 = 0.01F;
   private static final String TEXT_59 = "10-15 По Y";
   private static final float TEXT_60 = 1.5F;
   private static final float TEXT_61 = 1.5F;
   private static final float TEXT_62 = 2.5F;
   private static final float TEXT_63 = 0.01F;
   private static final String TEXT_64 = "15-20 По Y";
   private static final float TEXT_65 = 1.5F;
   private static final float TEXT_66 = 1.5F;
   private static final float TEXT_67 = 2.5F;
   private static final float TEXT_68 = 0.01F;
   private static final String TEXT_69 = "20-25 По Y";
   private static final float TEXT_70 = 1.5F;
   private static final float TEXT_71 = 1.5F;
   private static final float TEXT_72 = 2.5F;
   private static final float TEXT_73 = 0.01F;
   private static final String TEXT_74 = "25-30 По Y";
   private static final float TEXT_75 = 1.5F;
   private static final float TEXT_76 = 1.5F;
   private static final float TEXT_77 = 2.5F;
   private static final float TEXT_78 = 0.01F;
   private static final String TEXT_79 = "30-35 По Y";
   private static final float TEXT_80 = 1.5F;
   private static final float TEXT_81 = 1.5F;
   private static final float TEXT_82 = 2.5F;
   private static final float TEXT_83 = 0.01F;
   private static final String TEXT_84 = "35-40 По Y";
   private static final float TEXT_85 = 1.5F;
   private static final float TEXT_86 = 1.5F;
   private static final float TEXT_87 = 2.5F;
   private static final float TEXT_88 = 0.01F;
   private static final String TEXT_89 = "40-45 По Y";
   private static final float TEXT_90 = 1.5F;
   private static final float TEXT_91 = 1.5F;
   private static final float TEXT_92 = 2.5F;
   private static final float TEXT_93 = 0.01F;
   private static final String SETTINGS4 = "Settings";
   private static final String SETTINGS22 = "Settings";
   private static final String SETTINGS32 = "Settings";
   private static final String REALLYWORLD = "ReallyWorld";
   private static final String REALLYWORLD_1_162 = "ReallyWorld 1.16.5";
   private static final String REALLYWORLD2 = "ReallyWorld";
   private static final String REALLYWORLD_1_163 = "ReallyWorld 1.16.5";
   private static final String REALLYWORLD_1_164 = "ReallyWorld 1.16.5";
   private static final String REALLYWORLD3 = "ReallyWorld";
   private static final String YAW = "Yaw: ";
   private static final float TEXT_94 = 40.0F;
   private static final String PITCH = "Pitch: ";
   private static final float TEXT_95 = 70.0F;
   private static final float TEXT_96 = 20.0F;
   private static final float TEXT_97 = 1.05F;
   private static final double TEXT_98 = 3.0;
   private static final float TEXT_99 = 6.0F;
   private static final double amount = Math.PI;
   private static final float TEXT_100 = 0.28F;
   private static final float TEXT_101 = 6.0F;
   private static final float TEXT_102 = 6.0F;
   private static final String TEXT_103 = "°";
   private static final float TEXT_104 = 20.0F;
   private static final float TEXT_105 = 1.5F;
   private static final float TEXT_106 = 1.5F;
   private static final float TEXT_107 = 45.0F;
   private static final float TEXT_108 = 90.0F;
   private static final float TEXT_109 = 45.0F;
   private static final float TEXT_110 = 90.0F;
   private static final String REALLYWORLD_1_165 = "ReallyWorld 1.16.5";
   private static final float TEXT_111 = 5.0F;
   private static final float TEXT_112 = 5.0F;
   private static final float TEXT_113 = 10.0F;
   private static final float TEXT_114 = 10.0F;
   private static final float TEXT_115 = 15.0F;
   private static final float TEXT_116 = 15.0F;
   private static final float TEXT_117 = 20.0F;
   private static final float TEXT_118 = 20.0F;
   private static final float TEXT_119 = 25.0F;
   private static final float TEXT_120 = 25.0F;
   private static final float TEXT_121 = 30.0F;
   private static final float TEXT_122 = 30.0F;
   private static final float TEXT_123 = 35.0F;
   private static final float TEXT_124 = 35.0F;
   private static final float TEXT_125 = 40.0F;
   private static final float TEXT_126 = 40.0F;
   private static final float TEXT_127 = 45.0F;
   private static final float TEXT_128 = 45.0F;
   private static final float TEXT_129 = 1.81F;
   private static final float TEXT_130 = 1.81F;
   private static final float TEXT_131 = 1.81F;
   private static final float TEXT_132 = 1.81F;
   private static final float TEXT_133 = 1.73F;
   private static final float TEXT_134 = 1.71F;
   private static final float TEXT_135 = 1.66F;
   private static final float TEXT_136 = 1.63F;
   private static final float TEXT_137 = 1.6F;
   private static final float TEXT_138 = 5.0F;
   private static final float TEXT_139 = 1.6F;
   private static final float TEXT_140 = 10.0F;
   private static final float TEXT_141 = 1.62F;
   private static final float TEXT_142 = 15.0F;
   private static final float TEXT_143 = 1.6F;
   private static final float TEXT_144 = 20.0F;
   private static final float TEXT_145 = 1.62F;
   private static final float TEXT_146 = 25.0F;
   private static final float TEXT_147 = 1.64F;
   private static final float TEXT_148 = 30.0F;
   private static final float TEXT_149 = 1.68F;
   private static final float TEXT_150 = 35.0F;
   private static final float TEXT_151 = 1.75F;
   private static final float TEXT_152 = 40.0F;
   private static final float TEXT_153 = 1.9F;
   private static final float TEXT_154 = 43.0F;
   private static final float TEXT_155 = 45.0F;
   private static final float TEXT_156 = 2.26F;
   private static final float TEXT_157 = 2.16F;
   private static final String REALLYWORLD_1_212 = "ReallyWorld 1.21.11";
   private static final float TEXT_158 = 30.0F;
   private static final float TEXT_159 = 30.0F;
   private static final float TEXT_160 = 1.53F;
   private static final float TEXT_161 = 40.0F;
   private static final float TEXT_162 = 40.0F;
   private static final float TEXT_163 = 2.04F;
   private static final float TEXT_164 = 2.059F;
   private static final float TEXT_165 = 30.0F;
   private static final float TEXT_166 = 1.53F;
   private static final float TEXT_167 = 2.02F;
   private static final String BRAVOHVH2 = "BravoHvH";
   private static final float TEXT_168 = 5.0F;
   private static final float TEXT_169 = 5.0F;
   private static final float TEXT_170 = 10.0F;
   private static final float TEXT_171 = 10.0F;
   private static final float TEXT_172 = 15.0F;
   private static final float TEXT_173 = 15.0F;
   private static final float TEXT_174 = 20.0F;
   private static final float TEXT_175 = 20.0F;
   private static final float TEXT_176 = 25.0F;
   private static final float TEXT_177 = 25.0F;
   private static final float TEXT_178 = 30.0F;
   private static final float TEXT_179 = 30.0F;
   private static final float TEXT_180 = 35.0F;
   private static final float TEXT_181 = 35.0F;
   private static final float TEXT_182 = 40.0F;
   private static final float TEXT_183 = 40.0F;
   private static final float TEXT_184 = 45.0F;
   private static final float TEXT_185 = 45.0F;
   private static final float TEXT_186 = 2.05F;
   private static final float TEXT_187 = 2.05F;
   private static final float TEXT_188 = 2.01F;
   private static final float TEXT_189 = 1.87F;
   private static final float TEXT_190 = 1.77F;
   private static final float TEXT_191 = 1.73F;
   private static final float TEXT_192 = 1.68F;
   private static final float TEXT_193 = 1.67F;
   private static final float TEXT_194 = 1.64F;
   private static final float TEXT_195 = 5.0F;
   private static final float TEXT_196 = 1.65F;
   private static final float TEXT_197 = 10.0F;
   private static final float TEXT_198 = 1.7F;
   private static final float TEXT_199 = 15.0F;
   private static final float TEXT_200 = 1.71F;
   private static final float TEXT_201 = 20.0F;
   private static final float TEXT_202 = 1.74F;
   private static final float TEXT_203 = 25.0F;
   private static final float TEXT_204 = 1.79F;
   private static final float TEXT_205 = 30.0F;
   private static final float TEXT_206 = 1.91F;
   private static final float TEXT_207 = 35.0F;
   private static final float TEXT_208 = 2.01F;
   private static final float TEXT_209 = 40.0F;
   private static final float TEXT_210 = 2.02F;
   private static final float TEXT_211 = 2.02F;
   private static final String CUSTOM2 = "Custom";
   private static final float TEXT_212 = 5.0F;
   private static final float TEXT_213 = 5.0F;
   private static final float TEXT_214 = 10.0F;
   private static final float TEXT_215 = 10.0F;
   private static final float TEXT_216 = 15.0F;
   private static final float TEXT_217 = 15.0F;
   private static final float TEXT_218 = 20.0F;
   private static final float TEXT_219 = 20.0F;
   private static final float TEXT_220 = 25.0F;
   private static final float TEXT_221 = 25.0F;
   private static final float TEXT_222 = 30.0F;
   private static final float TEXT_223 = 30.0F;
   private static final float TEXT_224 = 35.0F;
   private static final float TEXT_225 = 35.0F;
   private static final float TEXT_226 = 40.0F;
   private static final float TEXT_227 = 40.0F;
   private static final float TEXT_228 = 45.0F;
   private static final float TEXT_229 = 45.0F;
   private static final float TEXT_230 = 5.0F;
   private static final float TEXT_231 = 10.0F;
   private static final float TEXT_232 = 15.0F;
   private static final float TEXT_233 = 20.0F;
   private static final float TEXT_234 = 25.0F;
   private static final float TEXT_235 = 30.0F;
   private static final float TEXT_236 = 35.0F;
   private static final float TEXT_237 = 40.0F;
   private static final float TEXT_238 = 1.5F;
   private static final float TEXT_239 = 1.5F;
   private static final float TEXT_240 = 1.5F;
   private static final float TEXT_241 = 180.0F;
   private static final float TEXT_242 = 90.0F;
   private static final float TEXT_243 = 180.0F;
   private static final float TEXT_244 = -90.0F;
   private static final float TEXT_245 = 180.0F;
   private static final String CUSTOM3 = "Custom";
   private static final String CUSTOM4 = "Custom";
   private static final String CUSTOM5 = "Custom";
   private static final String CUSTOM6 = "Custom";
   private static final String CUSTOM7 = "Custom";
   private static final String CUSTOM8 = "Custom";
   private static final String CUSTOM9 = "Custom";
   private static final String CUSTOM10 = "Custom";
   private static final String CUSTOM11 = "Custom";
   private static final String CUSTOM12 = "Custom";
   private static final String CUSTOM13 = "Custom";
   private static final String CUSTOM14 = "Custom";
   private static final String CUSTOM15 = "Custom";
   private static final String CUSTOM16 = "Custom";
   private static final String CUSTOM17 = "Custom";
   private static final String CUSTOM18 = "Custom";
   private static final String CUSTOM19 = "Custom";
   private static final String CUSTOM20 = "Custom";
   private static final String CUSTOM21 = "Custom";
   private static final String CUSTOM22 = "Custom";

   @Override
   public void fromJson(JsonObject var1) {
      if (var1 != null && var1.has(SETTINGS4) && var1.get(SETTINGS22).isJsonObject()) {
         var1 = var1.deepCopy();
         JsonObject var2 = var1.getAsJsonObject(SETTINGS32);
         if (var2.has(this.mod.getName())
            && var2.get(this.mod.getName()).isJsonPrimitive()
            && REALLYWORLD.equals(var2.get(this.mod.getName()).getAsString())) {
            var2.addProperty(this.mod.getName(), REALLYWORLD_1_162);
         }

         String var3 = this.mod.getName() + "";
         if (var2.has(var3) && var2.get(var3).isJsonObject()) {
            JsonObject var4 = var2.getAsJsonObject(var3);
            if (var4.has(REALLYWORLD2) && !var4.has(REALLYWORLD_1_163)) {
               var4.add(REALLYWORLD_1_164, var4.get(REALLYWORLD3));
            }
         }
      }

      super.fromJson(var1);
   }

   public ElytraBooster() {
      super(ELYTRABOOSTER, USILIVAET_USKORENIE_OT, Category.MOVEMENT);
      this.mod = new MultiChoiceSetting(
         MOD,
         new ModuleOption(REALLYWORLD_1_16),
         new ModuleOption(REALLYWORLD_1_21),
         new ModuleOption(BRAVOHVH),
         new ModuleOption(CUSTOM)
      );
      this.risovatTekuschiyYaw = new CheckboxSetting(RISOVAT_TEKUSCHIY_YAW, false);
      this.busterX = new StringSetting(BUSTER_X, () -> this.mod.matchesOption(CUSTOM22));
      this.sliderSetting = new SliderSetting(TEXT_410, TEXT_5, TEXT_6, TEXT_7).setValue4(TEXT_8).visibleWhen(() -> this.mod.matchesOption(CUSTOM21));
      this.sliderSetting2 = new SliderSetting(TEXT_9, TEXT_10, TEXT_11, TEXT_12).setValue4(TEXT_13).visibleWhen(() -> this.mod.matchesOption(CUSTOM20));
      this.sliderSetting3 = new SliderSetting(TEXT_14, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(() -> this.mod.matchesOption(CUSTOM19));
      this.sliderSetting4 = new SliderSetting(TEXT_19, TEXT_20, TEXT_21, TEXT_22).setValue4(TEXT_23).visibleWhen(() -> this.mod.matchesOption(CUSTOM18));
      this.sliderSetting5 = new SliderSetting(TEXT_24, TEXT_25, TEXT_26, TEXT_27).setValue4(TEXT_28).visibleWhen(() -> this.mod.matchesOption(CUSTOM17));
      this.sliderSetting6 = new SliderSetting(TEXT_29, TEXT_30, TEXT_31, TEXT_32).setValue4(TEXT_33).visibleWhen(() -> this.mod.matchesOption(CUSTOM16));
      this.sliderSetting7 = new SliderSetting(TEXT_34, TEXT_35, TEXT_36, TEXT_37).setValue4(TEXT_38).visibleWhen(() -> this.mod.matchesOption(CUSTOM15));
      this.sliderSetting8 = new SliderSetting(TEXT_39, TEXT_40, TEXT_41, TEXT_42).setValue4(TEXT_43).visibleWhen(() -> this.mod.matchesOption(CUSTOM14));
      this.sliderSetting9 = new SliderSetting(TEXT_44, TEXT_45, TEXT_46, TEXT_47).setValue4(TEXT_48).visibleWhen(() -> this.mod.matchesOption(CUSTOM13));
      this.busterY = new StringSetting(BUSTER_Y, () -> this.mod.matchesOption(CUSTOM12));
      this.sliderSetting10 = new SliderSetting(TEXT_49, TEXT_50, TEXT_51, TEXT_52).setValue4(TEXT_53).visibleWhen(() -> this.mod.matchesOption(CUSTOM11));
      this.sliderSetting11 = new SliderSetting(TEXT_54, TEXT_55, TEXT_56, TEXT_57).setValue4(TEXT_58).visibleWhen(() -> this.mod.matchesOption(CUSTOM10));
      this.sliderSetting12 = new SliderSetting(TEXT_59, TEXT_60, TEXT_61, TEXT_62).setValue4(TEXT_63).visibleWhen(() -> this.mod.matchesOption(CUSTOM9));
      this.sliderSetting13 = new SliderSetting(TEXT_64, TEXT_65, TEXT_66, TEXT_67).setValue4(TEXT_68).visibleWhen(() -> this.mod.matchesOption(CUSTOM8));
      this.sliderSetting14 = new SliderSetting(TEXT_69, TEXT_70, TEXT_71, TEXT_72).setValue4(TEXT_73).visibleWhen(() -> this.mod.matchesOption(CUSTOM7));
      this.sliderSetting15 = new SliderSetting(TEXT_74, TEXT_75, TEXT_76, TEXT_77).setValue4(TEXT_78).visibleWhen(() -> this.mod.matchesOption(CUSTOM6));
      this.sliderSetting16 = new SliderSetting(TEXT_79, TEXT_80, TEXT_81, TEXT_82).setValue4(TEXT_83).visibleWhen(() -> this.mod.matchesOption(CUSTOM5));
      this.sliderSetting17 = new SliderSetting(TEXT_84, TEXT_85, TEXT_86, TEXT_87).setValue4(TEXT_88).visibleWhen(() -> this.mod.matchesOption(CUSTOM4));
      this.sliderSetting18 = new SliderSetting(TEXT_89, TEXT_90, TEXT_91, TEXT_92).setValue4(TEXT_93).visibleWhen(() -> this.mod.matchesOption(CUSTOM3));
      this.boosterProfile = new ElytraBooster.BoosterProfile();
      this.boosterProfile2 = new ElytraBooster.BoosterProfile();
      this.eventListener = this::onRender2D;
      this.eventListener2 = this::onElytraTarget;
      this.addSettings(
         this.mod,
         this.busterX,
         this.sliderSetting,
         this.sliderSetting2,
         this.sliderSetting3,
         this.sliderSetting4,
         this.sliderSetting5,
         this.sliderSetting6,
         this.sliderSetting7,
         this.sliderSetting8,
         this.sliderSetting9,
         this.busterY,
         this.sliderSetting10,
         this.sliderSetting11,
         this.sliderSetting12,
         this.sliderSetting13,
         this.sliderSetting14,
         this.sliderSetting15,
         this.sliderSetting16,
         this.sliderSetting17,
         this.sliderSetting18,
         this.risovatTekuschiyYaw
      );
   }

   private float getTextWidth(String var1) {
      return Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1, TEXT_104, 0.0F);
   }

   public float getTargetYaw() {
      ElytraTargetEvent var1 = new ElytraTargetEvent(TEXT_238, TEXT_239, TEXT_240);
      this.onElytraTarget(var1);
      return var1.getValue();
   }

   public void onRender2D(Render2DEvent var1) {
      if (this.risovatTekuschiyYaw.getValue() && mc.player != null && mc.level != null) {
         int var2 = (int)this.wrapAngle(mc.player.getYRot());
         int var3 = (int)this.wrapAngle(mc.player.getXRot());
         this.boosterProfile.setBoostKey(var2);
         this.boosterProfile2.setBoostKey(var3);
         float var4 = mc.getWindow().getScreenWidth() / 2.0F;
         float var5 = mc.getWindow().getScreenHeight() / 2.0F;
         Render2D.renderBatch(Fonts.getMediumFontPacket());
         this.drawProfile(YAW, this.boosterProfile, var4, var5 + TEXT_94);
         this.drawProfile(PITCH, this.boosterProfile2, var4, var5 + TEXT_95);
         Render2D.drawTextPackets(Fonts.getMediumFontPacket());
      }
   }

   private float wrapAngle(float var1) {
      float var2 = var1 % TEXT_241;
      if (var2 > TEXT_242) {
         var2 -= TEXT_243;
      } else if (var2 < TEXT_244) {
         var2 += TEXT_245;
      }

      return var2;
   }

   private void drawProfile(String var1, ElytraBooster.BoosterProfile var2, float var3, float var4) {
      String var5 = var2.getText();
      String var6 = var1 + var5;
      float var7 = var3 - RenderContext.getTextWidth(Fonts.getMediumFontPacket(), var6, TEXT_96, TEXT_97) / 2.0F;
      int var8 = ColorHelper.packRgb(235, 235, 235);
      int var9 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      Render2D.drawText(Fonts.getMediumFontPacket(), var1, var7, var4, 20, var8);
      float var10 = var7 + this.getTextWidth(var1);
      long var11 = System.nanoTime();

      for (int var13 = 0; var13 < var2.elytraBoostKeyStateList.size(); var13++) {
         ElytraBooster.ElytraBoostKeyState var14 = var2.elytraBoostKeyStateList.get(var13);
         float var15 = var10 + this.getTextWidth(var5.substring(0, var13));
         float var16 = var14.getProgress(var11);
         float var17 = 1.0F - (float)Math.pow(1.0F - var16, TEXT_98);
         if (var16 < 1.0F) {
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var14.text2, var15, var4 + var17 * TEXT_99, 20, ColorHelper.withAlpha(var8, 1.0F - var17)
            );
            float var18 = (float)Math.sin(var16 * amount);
            int var19 = ColorHelper.mixColors(var8, var9, var18 * TEXT_100);
            Render2D.drawText(
               Fonts.getMediumFontPacket(), var14.text3, var15, var4 - TEXT_101 + var17 * TEXT_102, 20, ColorHelper.withAlpha(var19, var17)
            );
         } else {
            Render2D.drawText(Fonts.getMediumFontPacket(), var14.text3, var15, var4, 20, var8);
         }
      }

      float var20 = var10 + this.getTextWidth(var5);
      Render2D.drawText(Fonts.getMediumFontPacket(), TEXT_103, var20, var4, 20, var8);
   }

   public void onElytraTarget(ElytraTargetEvent var1) {
      ElytraTarget var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
      LivingEntity var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
      float var4 = Mth.wrapDegrees(mc.player.getYRot());
      float var5 = mc.player.getXRot();
      float var6 = this.wrapAngle(var4);
      float var7 = Math.abs(var6);
      float var8 = TEXT_105;
      float var9 = TEXT_106;
      if (var7 > TEXT_107) {
         var7 = TEXT_108 - var7;
      }

      float var10 = this.wrapAngle(var5);
      float var11 = Math.abs(var10);
      if (var11 > TEXT_109) {
         var11 = TEXT_110 - var11;
      }

      if (this.mod.matchesOption(REALLYWORLD_1_165)) {
         if (var7 <= TEXT_111 && var11 <= TEXT_112) {
            var8 = TEXT_137;
         } else if (var7 <= TEXT_113 && var11 <= TEXT_114) {
            var8 = TEXT_136;
         } else if (var7 <= TEXT_115 && var11 <= TEXT_116) {
            var8 = TEXT_135;
         } else if (var7 <= TEXT_117 && var11 <= TEXT_118) {
            var8 = TEXT_134;
         } else if (var7 <= TEXT_119 && var11 <= TEXT_120) {
            var8 = TEXT_133;
         } else if (var7 <= TEXT_121 && var11 <= TEXT_122) {
            var8 = TEXT_132;
         } else if (var7 <= TEXT_123 && var11 <= TEXT_124) {
            var8 = TEXT_131;
         } else if (var7 <= TEXT_125 && var11 <= TEXT_126) {
            var8 = TEXT_130;
         } else if (var7 <= TEXT_127 || var11 <= TEXT_128) {
            var8 = TEXT_129;
         }

         if (var11 <= TEXT_138) {
            var9 = TEXT_139;
         } else if (var11 <= TEXT_140) {
            var9 = TEXT_141;
         } else if (var11 <= TEXT_142) {
            var9 = TEXT_143;
         } else if (var11 <= TEXT_144) {
            var9 = TEXT_145;
         } else if (var11 <= TEXT_146) {
            var9 = TEXT_147;
         } else if (var11 <= TEXT_148) {
            var9 = TEXT_149;
         } else if (var11 <= TEXT_150) {
            var9 = TEXT_151;
         } else if (var11 <= TEXT_152) {
            var9 = TEXT_153;
         } else if (var11 >= TEXT_154 && var11 <= TEXT_155) {
            var9 = TEXT_156;
         } else {
            var9 = TEXT_157;
         }

         if (var9 > var8) {
            var8 = var9;
         }
      }

      if (this.mod.matchesOption(REALLYWORLD_1_212)) {
         if (var7 <= TEXT_158 && var11 <= TEXT_159) {
            var8 = TEXT_160;
         } else if (var7 <= TEXT_161 && var11 <= TEXT_162) {
            var8 = TEXT_163;
         } else {
            var8 = TEXT_164;
         }

         var9 = var11 <= TEXT_165 ? TEXT_166 : TEXT_167;
         var8 = Math.max(var8, var9);
      }

      if (this.mod.matchesOption(BRAVOHVH2)) {
         if (var7 <= TEXT_168 && var11 <= TEXT_169) {
            var8 = TEXT_194;
         } else if (var7 <= TEXT_170 && var11 <= TEXT_171) {
            var8 = TEXT_193;
         } else if (var7 <= TEXT_172 && var11 <= TEXT_173) {
            var8 = TEXT_192;
         } else if (var7 <= TEXT_174 && var11 <= TEXT_175) {
            var8 = TEXT_191;
         } else if (var7 <= TEXT_176 && var11 <= TEXT_177) {
            var8 = TEXT_190;
         } else if (var7 <= TEXT_178 && var11 <= TEXT_179) {
            var8 = TEXT_189;
         } else if (var7 <= TEXT_180 && var11 <= TEXT_181) {
            var8 = TEXT_188;
         } else if (var7 <= TEXT_182 && var11 <= TEXT_183) {
            var8 = TEXT_187;
         } else if (var7 <= TEXT_184 || var11 <= TEXT_185) {
            var8 = TEXT_186;
         }

         if (var11 <= TEXT_195) {
            var9 = TEXT_196;
         } else if (var11 <= TEXT_197) {
            var9 = TEXT_198;
         } else if (var11 <= TEXT_199) {
            var9 = TEXT_200;
         } else if (var11 <= TEXT_201) {
            var9 = TEXT_202;
         } else if (var11 <= TEXT_203) {
            var9 = TEXT_204;
         } else if (var11 <= TEXT_205) {
            var9 = TEXT_206;
         } else if (var11 <= TEXT_207) {
            var9 = TEXT_208;
         } else if (var11 <= TEXT_209) {
            var9 = TEXT_210;
         } else {
            var9 = TEXT_211;
         }
      }

      if (this.mod.matchesOption(CUSTOM2)) {
         if (var7 <= TEXT_212 && var11 <= TEXT_213) {
            var8 = this.sliderSetting.getValue();
         } else if (var7 <= TEXT_214 && var11 <= TEXT_215) {
            var8 = this.sliderSetting2.getValue();
         } else if (var7 <= TEXT_216 && var11 <= TEXT_217) {
            var8 = this.sliderSetting3.getValue();
         } else if (var7 <= TEXT_218 && var11 <= TEXT_219) {
            var8 = this.sliderSetting4.getValue();
         } else if (var7 <= TEXT_220 && var11 <= TEXT_221) {
            var8 = this.sliderSetting5.getValue();
         } else if (var7 <= TEXT_222 && var11 <= TEXT_223) {
            var8 = this.sliderSetting6.getValue();
         } else if (var7 <= TEXT_224 && var11 <= TEXT_225) {
            var8 = this.sliderSetting7.getValue();
         } else if (var7 <= TEXT_226 && var11 <= TEXT_227) {
            var8 = this.sliderSetting8.getValue();
         } else if (var7 <= TEXT_228 || var11 <= TEXT_229) {
            var8 = this.sliderSetting9.getValue();
         }

         if (var11 <= TEXT_230) {
            var9 = this.sliderSetting10.getValue();
         } else if (var11 <= TEXT_231) {
            var9 = this.sliderSetting11.getValue();
         } else if (var11 <= TEXT_232) {
            var9 = this.sliderSetting12.getValue();
         } else if (var11 <= TEXT_233) {
            var9 = this.sliderSetting13.getValue();
         } else if (var11 <= TEXT_234) {
            var9 = this.sliderSetting14.getValue();
         } else if (var11 <= TEXT_235) {
            var9 = this.sliderSetting15.getValue();
         } else if (var11 <= TEXT_236) {
            var9 = this.sliderSetting16.getValue();
         } else if (var11 <= TEXT_237) {
            var9 = this.sliderSetting17.getValue();
         } else {
            var9 = this.sliderSetting18.getValue();
         }

         if (var9 > var8) {
            var8 = var9;
         }
      }

      var1.setValue(var8);
      var1.setValue2(var9);
      var1.setValue3(var8);
   }

   private static final class BoosterProfile {
      public final List<ElytraBooster.ElytraBoostKeyState> elytraBoostKeyStateList = new ArrayList<>();
      public String text = "";
      public Integer integer;

      public boolean isKeyHeld() {
         long var1 = System.nanoTime();

         for (ElytraBooster.ElytraBoostKeyState var4 : this.elytraBoostKeyStateList) {
            if (var4.getProgress(var1) < 1.0F) {
               return true;
            }
         }

         return false;
      }

      public void handleKeyInput(String var1) {
         if (var1.length() != this.elytraBoostKeyStateList.size()) {
            this.text = var1;
            this.setKeys(var1);
         } else {
            long var2 = System.nanoTime();

            for (int var4 = 0; var4 < var1.length(); var4++) {
               this.elytraBoostKeyStateList.get(var4).onChar(var1.charAt(var4), var2);
            }

            this.text = var1;
         }
      }

      public String getText() {
         return this.text;
      }

      public BoosterProfile() {
      }

      public void setKeys(String var1) {
         this.elytraBoostKeyStateList.clear();

         for (int var2 = 0; var2 < var1.length(); var2++) {
            this.elytraBoostKeyStateList.add(new ElytraBooster.ElytraBoostKeyState(var1.charAt(var2)));
         }
      }

      public void setBoostKey(int var1) {
         String var2 = Integer.toString(var1);
         if (this.text.isEmpty()) {
            this.text = var2;
            this.setKeys(var2);
         } else {
            this.integer = this.text.equals(var2) ? null : var1;
            if (!this.isKeyHeld() && this.integer != null) {
               String var3 = Integer.toString(this.integer);
               this.integer = null;
               this.handleKeyInput(var3);
            }
         }
      }
   }

   private static final class ElytraBoostKeyState {
      public String text2;
      public String text3;
      public long time;
      public static final float value = 1.9E8F;

      public void onChar(char var1, long var2) {
         String var4 = Character.toString(var1);
         if (!this.text3.equals(var4)) {
            this.text2 = this.text3;
            this.text3 = var4;
            this.time = var2;
         }
      }

      public float getProgress(long var1) {
         if (this.time == 0L) {
            return 1.0F;
         }

         float var3 = (float)(var1 - this.time) / value;
         return Math.max(0.0F, Math.min(1.0F, var3));
      }

      public ElytraBoostKeyState(char var1) {
         this.text2 = Character.toString(var1);
         this.text3 = this.text2;
         this.time = 0L;
      }
   }
}
