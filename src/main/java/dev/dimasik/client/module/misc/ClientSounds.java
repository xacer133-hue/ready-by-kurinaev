package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public class ClientSounds extends Module {
   private final MultiChoiceSetting modZvuka;
   private final CheckboxSetting soundKlaviatury;
   private final SliderSetting volumeKlaviatury;
   private final CheckboxSetting soundsDlyaClickgui;
   private final SliderSetting volumeClickgui;
   private final RandomSource random;
   private long time2;
   private final List<SoundInstance> soundInstanceList;
   private static final SoundEvent event = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK, ClientSounds.MODULE_ENABLE));
   private static final SoundEvent event2 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK2, ClientSounds.MODULE_DISABLE));
   private static final SoundEvent event3 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK3, ClientSounds.MODULE_ENABLE1));
   private static final SoundEvent event4 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK4, ClientSounds.MODULE_DISABLE1));
   private static final SoundEvent event5 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK5, ClientSounds.MODULE_ENABLE2));
   private static final SoundEvent event6 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK6, ClientSounds.MODULE_DISABLE2));
   private static final SoundEvent event7 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK7, ClientSounds.MODULE_ENABLE3));
   private static final SoundEvent event8 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK8, ClientSounds.MODULE_DISABLE3));
   private static final SoundEvent event9 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(ClientSounds.DIMASIK9, ClientSounds.KEYBOARD_TYPING));
   private static SoundInstance soundInstance;
   private static final String CLIENTSOUNDS = "ClientSounds";
   private static final String SOUNDS_MODULEY_KLAVIATURY = "Звуки модулей, клавиатуры и ClickGui";
   private static final String MOD_ZVUKA = "Мод звука";
   private static final String FIRST = "Первый";
   private static final String SECOND = "Второй";
   private static final String THIRD = "Третий";
   private static final String CHETVERTYY = "Четвёртый";
   private static final String SOUND_KLAVIATURY = "Звук клавиатуры";
   private static final String VOLUME_KLAVIATURY = "Громкость клавиатуры";
   private static final float TEXT_17 = 0.35F;
   private static final float TEXT_22 = 0.05F;
   private static final String SOUNDS_DLYA_CLICKGUI = "Звуки для ClickGui";
   private static final String VOLUME_CLICKGUI = "Громкость ClickGui";
   private static final float TEXT_32 = 0.35F;
   private static final float TEXT_42 = 0.05F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 0.97F;
   private static final float TEXT_7 = 0.08F;
   private static final float TEXT_8 = 0.95F;
   private static final float TEXT_9 = 0.14F;
   private static final float TEXT_10 = 0.95F;
   private static final float TEXT_11 = 0.15F;
   private static final float TEXT_12 = 0.9F;
   private static final float TEXT_13 = 0.35F;
   private static final float TEXT_14 = 1.25F;
   private static final float TEXT_15 = 0.35F;
   private static final String SECOND2 = "Второй";
   private static final String THIRD2 = "Третий";
   private static final String CHETVERTYY2 = "Четвёртый";
   private static final float TEXT_16 = 44.0F;
   private static final String DIMASIK = "dimasik";
   private static final String MODULE_ENABLE = "module_enable";
   private static final String DIMASIK2 = "dimasik";
   private static final String MODULE_DISABLE = "module_disable";
   private static final String DIMASIK3 = "dimasik";
   private static final String MODULE_ENABLE1 = "module_enable1";
   private static final String DIMASIK4 = "dimasik";
   private static final String MODULE_DISABLE1 = "module_disable1";
   private static final String DIMASIK5 = "dimasik";
   private static final String MODULE_ENABLE2 = "module_enable2";
   private static final String DIMASIK6 = "dimasik";
   private static final String MODULE_DISABLE2 = "module_disable2";
   private static final String DIMASIK7 = "dimasik";
   private static final String MODULE_ENABLE3 = "module_enable3";
   private static final String DIMASIK8 = "dimasik";
   private static final String MODULE_DISABLE3 = "module_disable3";
   private static final String DIMASIK9 = "dimasik";
   private static final String KEYBOARD_TYPING = "keyboard_typing";

   public ClientSounds() {
      super(CLIENTSOUNDS, SOUNDS_MODULEY_KLAVIATURY, Category.MISC);
      this.modZvuka = new MultiChoiceSetting(
         MOD_ZVUKA,
         new ModuleOption(FIRST),
         new ModuleOption(SECOND),
         new ModuleOption(THIRD),
         new ModuleOption(CHETVERTYY)
      );
      this.soundKlaviatury = new CheckboxSetting(SOUND_KLAVIATURY, true);
      this.volumeKlaviatury = new SliderSetting(VOLUME_KLAVIATURY, TEXT_17, 0.0F, 1.0F).setValue4(TEXT_22).visibleWhen(this.soundKlaviatury::getValue);
      this.soundsDlyaClickgui = new CheckboxSetting(SOUNDS_DLYA_CLICKGUI, false);
      this.volumeClickgui = new SliderSetting(VOLUME_CLICKGUI, TEXT_32, 0.0F, 1.0F).setValue4(TEXT_42).visibleWhen(this.soundsDlyaClickgui::getValue);
      this.random = RandomSource.create();
      this.soundInstanceList = new ArrayList<>();
      this.addSettings(this.modZvuka, this.soundKlaviatury, this.volumeKlaviatury, this.soundsDlyaClickgui, this.volumeClickgui);
   }

   public static void setEnabled4(boolean var0) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         ClientSounds var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClientSounds();
         if (var1 != null && var1.isEnabled() && mc.getSoundManager() != null) {
            if (soundInstance != null) {
               mc.getSoundManager().stop(soundInstance);
            }

            SoundEvent var2;
            if (var1.modZvuka.matchesOption(SECOND2)) {
               var2 = var0 ? event3 : event4;
            } else if (var1.modZvuka.matchesOption(THIRD2)) {
               var2 = var0 ? event5 : event6;
            } else if (var1.modZvuka.matchesOption(CHETVERTYY2)) {
               var2 = var0 ? event7 : event8;
            } else {
               var2 = var0 ? event : event2;
            }

            soundInstance = new SimpleSoundInstance(
               var2.location(), SoundSource.MASTER, TEXT_16, 1.0F, RandomSource.create(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
            );
            mc.getSoundManager().play(soundInstance);
         }
      }
   }

   public static void init() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         ClientSounds var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClientSounds();
         if (var0 != null && var0.isEnabled() && var0.soundKlaviatury.getValue() && !CreamyKeys.isAvailable() && mc.getSoundManager() != null) {
            SimpleSoundInstance var1 = new SimpleSoundInstance(
               event9.location(), SoundSource.MASTER, var0.volumeKlaviatury.getValue(), 1.0F, RandomSource.create(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
            );
            mc.getSoundManager().play(var1);
         }
      }
   }

   public static void playEntry(ClientSounds.ClientSoundEntry var0, float var1) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         ClientSounds var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getClientSounds();
         if (var2 != null
            && var2.isEnabled()
            && var2.soundsDlyaClickgui.getValue()
            && !(var2.volumeClickgui.getValue() <= 0.0F)
            && (mc.gui.screen() instanceof ClickGuiScreen || var0 == ClientSounds.ClientSoundEntry.OPEN)) {
            long var3 = System.nanoTime();
            if (var0.time > 0L) {
               if (var3 - var2.time2 < var0.time) {
                  return;
               }

               var2.time2 = var3;
            }

            float var5 = Math.clamp(var1, 0.0F, 1.0F);

            float var6 = switch (var0) {
               case TAB -> TEXT_6 + TEXT_7 * var5;
               case THEME -> TEXT_8 + TEXT_9 * var5;
               default -> 1.0F;
               case MODE -> TEXT_10 + TEXT_11 * var5;
               case SLIDER, COLOR -> TEXT_12 + TEXT_13 * var5;
               case SLIDER_RELEASE -> TEXT_14;
            };
            SoundManager var7 = mc.getSoundManager();
            var2.soundInstanceList.removeIf(var1x -> !var7.isActive(var1x));
            SimpleSoundInstance var8 = new SimpleSoundInstance(
               var0.identifier,
               SoundSource.MASTER,
               var0.value * var2.volumeClickgui.getValue() / TEXT_15,
               var6,
               var2.random,
               false,
               0,
               Attenuation.NONE,
               0.0,
               0.0,
               0.0,
               true
            );
            var7.play(var8);
            var2.soundInstanceList.add(var8);
         }
      }
   }

   @Override
   public void onDisable() {
      this.soundInstanceList.forEach(mc.getSoundManager()::stop);
      this.soundInstanceList.clear();
      this.time2 = 0L;
   }

   public static void playSound(ClientSounds.ClientSoundEntry var0) {
      playEntry(var0, TEXT_5);
   }

   public enum ClientSoundEntry {
      OPEN("gui_open", 0.45F),
      CLOSE("gui_close", 0.45F),
      EDITOR("gui_anime", 0.4F),
      TAB("gui_category", 0.45F),
      THEME("gui_theme", 0.45F),
      SETTINGS_OPEN("gui_module_open", 0.45F),
      SETTINGS_CLOSE("gui_module_close", 0.45F),
      CHECKBOX_ON("gui_boolean_enable", 0.4F),
      CHECKBOX_OFF("gui_boolean_disable", 0.4F),
      MULTI_ON("gui_boolean2_enable", 0.4F),
      MULTI_OFF("gui_boolean2_disable", 0.4F),
      MODE("gui_mode_multi", 0.45F),
      BUTTON("gui_open_button", 0.4F),
      SLIDER_GRAB("gui_click", 0.35F),
      SLIDER("gui_slider", 0.35F, 22),
      SLIDER_RELEASE("gui_slider", 0.3F),
      COLOR("gui_slider", 0.3F, 28),
      PICKER_OPEN("gui_multi_open", 0.4F),
      PICKER_CLOSE("gui_multi_close", 0.4F),
      BIND_START("gui_binding", 0.45F),
      BIND_SET("gui_bind", 0.4F),
      BIND_RESET("gui_clear", 0.4F),
      SCROLL("gui_scroll", 0.35F, 55);

      public final Identifier identifier;
      public final float value;
      public final long time;

      ClientSoundEntry(String var3, float var4) {
         this(var3, var4, 0);
      }

      ClientSoundEntry(String var3, float var4, int var5) {
         this.identifier = Identifier.fromNamespaceAndPath("dimasik", "clickgui." + var3);
         this.value = var4;
         this.time = var5 * 1000000L;
      }
   }
}
