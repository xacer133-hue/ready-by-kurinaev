package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.NumberType;
import dev.dimasik.client.system.EventListener;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public class CreamyKeys extends Module {
   private final MultiChoiceSetting klaviatura;
   private final MultiChoiceSetting mysh;
   private final CheckboxSetting allKlavishi;
   private final CheckboxSetting soundsMyshi;
   private final SliderSetting volume;
   private final SliderSetting usilenie;
   private final EventListener<KeyInputEvent> eventListener;
   private static final String BLUE_ABS = "Blue ABS";
   private static final String BLUE_ABS_2 = "Blue ABS 2";
   private static final String BLACK_ABS = "Black ABS";
   private static final String BLACK_PBT = "Black PBT";
   private static final String BROWN_ABS = "Brown ABS";
   private static final String BROWN_PBT = "Brown PBT";
   private static final String RED_ABS = "Red ABS";
   private static final String CREAMYKEYS = "CreamyKeys";
   private static final String MEKHANICHESKIE_SOUNDS_NAZHATIY = "Механические звуки нажатий клавиатуры и мыши";
   private static final String KLAVIATURA = "Клавиатура";
   private static final String MYSH = "Мышь";
   private static final String ALL_KLAVISHI = "Все клавиши";
   private static final String SOUNDS_MYSHI = "Звуки мыши";
   private static final String VOLUME = "Громкость";
   private static final float TEXT_12 = 0.05F;
   private static final String USILENIE = "Усиление";
   private static final float TEXT_22 = 8.0F;
   private static final String DIMASIK = "dimasik";
   private static final String BLUE_ABS2 = "Blue ABS";
   private static final String CHERRYMX_BLUE_ABS = "cherrymx_blue_abs";
   private static final String BLUE_ABS_22 = "Blue ABS 2";
   private static final String CHERRYMX_BLUE_ABS2 = "cherrymx_blue_abs_2";
   private static final String BLACK_ABS2 = "Black ABS";
   private static final String CHERRYMX_BLACK_ABS = "cherrymx_black_abs";
   private static final String BLACK_PBT2 = "Black PBT";
   private static final String CHERRYMX_BLACK_PBT = "cherrymx_black_pbt";
   private static final String BROWN_ABS2 = "Brown ABS";
   private static final String CHERRYMX_BROWN_ABS = "cherrymx_brown_abs";
   private static final String BROWN_PBT2 = "Brown PBT";
   private static final String CHERRYMX_BROWN_PBT = "cherrymx_brown_pbt";
   private static final String RED_ABS2 = "Red ABS";
   private static final String CHERRYMX_RED_ABS = "cherrymx_red_abs";
   private static final String CHERRYMX_BLACK_PBT2 = "cherrymx_black_pbt";

   private static ModuleOption[] getOptions() {
      return new ModuleOption[]{
         new ModuleOption(BLUE_ABS),
         new ModuleOption(BLUE_ABS_2),
         new ModuleOption(BLACK_ABS),
         new ModuleOption(BLACK_PBT),
         new ModuleOption(BROWN_ABS),
         new ModuleOption(BROWN_PBT),
         new ModuleOption(RED_ABS)
      };
   }

   private void handleKeyInput(KeyInputEvent var1) {
      if (var1.getCount2() == 1) {
         int var2 = var1.getCount();
         if (var2 >= 0 && var2 <= 7) {
            if (this.soundsMyshi.getValue() && (var2 == 0 || var2 == 1)) {
               this.playRandomSound(mapColorName(this.mysh));
            }
         } else {
            if (this.allKlavishi.getValue() && var2 != -1) {
               this.playRandomSound(mapColorName(this.klaviatura));
            }
         }
      }
   }

   private static String mapColorName(MultiChoiceSetting var0) {
      if (var0.matchesOption(BLUE_ABS2)) {
         return CHERRYMX_BLUE_ABS;
      } else if (var0.matchesOption(BLUE_ABS_22)) {
         return CHERRYMX_BLUE_ABS2;
      } else if (var0.matchesOption(BLACK_ABS2)) {
         return CHERRYMX_BLACK_ABS;
      } else if (var0.matchesOption(BLACK_PBT2)) {
         return CHERRYMX_BLACK_PBT;
      } else if (var0.matchesOption(BROWN_ABS2)) {
         return CHERRYMX_BROWN_ABS;
      } else if (var0.matchesOption(BROWN_PBT2)) {
         return CHERRYMX_BROWN_PBT;
      } else {
         return var0.matchesOption(RED_ABS2) ? CHERRYMX_RED_ABS : CHERRYMX_BLACK_PBT2;
      }
   }

   public CreamyKeys() {
      super(CREAMYKEYS, MEKHANICHESKIE_SOUNDS_NAZHATIY, Category.MISC);
      this.klaviatura = new MultiChoiceSetting(KLAVIATURA, 3, getOptions());
      this.mysh = new MultiChoiceSetting(MYSH, 1, getOptions());
      this.allKlavishi = new CheckboxSetting(ALL_KLAVISHI, true);
      this.soundsMyshi = new CheckboxSetting(SOUNDS_MYSHI, true);
      this.volume = new SliderSetting(VOLUME, 1.0F, 0.0F, 1.0F).setValue4(TEXT_12);
      this.usilenie = new SliderSetting(USILENIE, 1.0F, 1.0F, TEXT_22).setValue4(1.0F).setNumberType(NumberType.INTEGER);
      this.eventListener = this::handleKeyInput;
      this.addSettings(this.klaviatura, this.mysh, this.allKlavishi, this.soundsMyshi, this.volume, this.usilenie);
   }

   public static boolean isAvailable() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         CreamyKeys var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCreamyKeys();
         return var0 != null && var0.isEnabled();
      } else {
         return false;
      }
   }

   private void playRandomSound(String var1) {
      if (mc.getSoundManager() != null && var1 != null) {
         int var2 = ThreadLocalRandom.current().nextInt(1, 41);
         String var3 = var2 < 10 ? var2 + "" : Integer.toString(var2);
         Identifier var4 = Identifier.fromNamespaceAndPath(DIMASIK, var1 + var3);
         float var5 = Math.max(0.0F, Math.min(1.0F, this.volume.getValue()));
         int var6 = Math.max(1, Math.round(this.usilenie.getValue()));

         for (int var7 = 0; var7 < var6; var7++) {
            SimpleSoundInstance var8 = new SimpleSoundInstance(
               var4, SoundSource.MASTER, var5, 1.0F, RandomSource.create(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
            );
            mc.getSoundManager().play(var8);
         }
      }
   }
}
