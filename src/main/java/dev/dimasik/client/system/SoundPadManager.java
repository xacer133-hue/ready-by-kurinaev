package dev.dimasik.client.system;

import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SoundPadManager {
   private static final Object object = SoundPadManager.class;
   private static final long TEXT_1 = 250L;
   private final Map<String, Integer> map = new LinkedHashMap<>();
   private Runnable runnable = () -> {};
   private boolean enabled = true;
   private float value;
   private long time;
   private long time2;
   private static final float TEXT_2 = 0.8F;
   private static final float TEXT_3 = 0.1F;
   private static final float TEXT_4 = 1.5F;
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 1.5F;
   private static final String SOUNDPAD_POLZOVATELSKIKH_WAV = "SoundPad: пользовательских .wav файлов нет";
   private static final String EXPLORER_EXE = "explorer.exe";
   private static final long TEXT_7 = 250L;
   private static final String SIMPLE_VOICE_CHAT = "Simple Voice Chat не найден";
   private static final long TEXT_8 = 1125899906842597L;
   private static final long TEXT_9 = 31L;
   private static final long TEXT_10 = 31L;
   private static final long TEXT_11 = 31L;
   private static final String WAV = ".wav";

   private long loadSounds() {
      File[] var1 = VoiceSoundLoader.file.listFiles((var0, var1x) -> var1x.toLowerCase().endsWith(WAV));
      if (var1 == null) {
         return 0L;
      }

      Arrays.sort(var1, (var0, var1x) -> var0.getName().compareToIgnoreCase(var1x.getName()));
      long var2 = TEXT_8;

      for (File var7 : var1) {
         var2 = TEXT_9 * var2 + var7.getName().toLowerCase().hashCode();
         var2 = TEXT_10 * var2 + var7.length();
         var2 = TEXT_11 * var2 + var7.lastModified();
      }

      return var2;
   }

   public synchronized void setCallback(Runnable var1) {
      this.runnable = var1 != null ? var1 : () -> {};
   }

   public synchronized void applyState(Map<String, Integer> var1, boolean var2, float var3) {
      this.map.clear();
      if (var1 != null) {
         this.map.putAll(var1);
      }

      this.enabled = var2;
      this.value = Math.clamp(var3, TEXT_3, TEXT_4);
   }

   public synchronized boolean toggleByKey() {
      long var1 = this.loadSounds();
      if (var1 == this.time2) {
         return false;
      }

      VoiceSoundLoader.loadGroup(false);
      this.time2 = var1;
      return true;
   }

   public synchronized void bindSound(String var1, int var2) {
      if (var1 != null && !var1.isBlank()) {
         if (var2 >= 0) {
            this.map.replaceAll((var2x, var3) -> !var2x.equals(var1) && var3 == var2 ? -1 : var3);
         }

         this.map.put(var1, var2);
         this.runnable.run();
      }
   }

   public synchronized List<VoiceSoundLoader.VoiceClip> getClips() {
      return VoiceSoundLoader.getUnusedClips();
   }

   public synchronized void setEnabled(boolean var1) {
      this.enabled = var1;
      this.runnable.run();
   }

   public synchronized void setVolume(float var1) {
      this.value = Math.clamp(var1, TEXT_5, TEXT_6);
      this.runnable.run();
   }

   public boolean playByKey(int var1) {
      String var2 = null;
      synchronized (this) {
         for (VoiceSoundLoader.VoiceClip var5 : VoiceSoundLoader.getUnusedClips()) {
            if (this.map.getOrDefault(var5.slot(), -1) == var1) {
               var2 = var5.slot();
               break;
            }
         }
      }

      if (var2 == null) {
         return false;
      }

      this.playSound(var2);
      return true;
   }

   public SoundPadManager() {
      this.value = TEXT_2;
      VoiceSoundLoader.ensureReadme();
      VoiceSoundLoader.loadGroup(false);
      this.time2 = this.loadSounds();
   }

   public synchronized void playNext(boolean var1) {
      VoiceSoundLoader.VoiceSoundGroup var2 = VoiceSoundLoader.loadGroup(false);
      this.time2 = this.loadSounds();
      if (var1) {
         int var3 = VoiceSoundLoader.getUnusedClips().size();
         if (var3 == 0) {
            ChatUtil.sendChatMessage(SOUNDPAD_POLZOVATELSKIKH_WAV);
            ChatUtil.sendChatMessage(VoiceSoundLoader.file.getAbsolutePath());
         } else {
            ChatUtil.sendChatMessage(var3 + "");
         }

         for (String var5 : var2.textList3) {
            ChatUtil.sendChatMessage(var5 + "");
         }
      }
   }

   public void stopPlayback() {
      VoiceAudioCapture.setActiveSource(object);
   }

   public void playSound(String var1) {
      long var2 = System.currentTimeMillis();
      synchronized (this) {
         if (var2 - this.time < TEXT_7) {
            return;
         }

         this.time = var2;
      }

      if (!VoiceChatBridge.isMuted()) {
         ChatUtil.sendChatMessage(SIMPLE_VOICE_CHAT);
      } else {
         short[] var4 = VoiceSoundLoader.getClip(var1);
         if (var4 == null) {
            this.playNext(false);
            var4 = VoiceSoundLoader.getClip(var1);
         }

         if (var4 == null) {
            ChatUtil.sendChatMessage(var1 + "");
         } else {
            boolean var5;
            float var6;
            synchronized (this) {
               var5 = this.enabled;
               var6 = this.value;
            }

            VoiceAudioCapture.pushAudio(var4, var5, var6, object);
         }
      }
   }

   public void openFolder() {
      try {
         VoiceSoundLoader.ensureReadme();
         new ProcessBuilder(EXPLORER_EXE, VoiceSoundLoader.file.getAbsolutePath()).start();
      } catch (Exception var3) {
         String var2 = var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName();
         ChatUtil.sendChatMessage(var2 + "");
         ChatUtil.sendChatMessage(VoiceSoundLoader.file.getAbsolutePath());
      }
   }

   public synchronized Map<String, Integer> getSoundMap() {
      return new LinkedHashMap<>(this.map);
   }

   public synchronized int getIndex(String var1) {
      return this.map.getOrDefault(var1, -1);
   }

   public synchronized float getValue() {
      return this.value;
   }

   public synchronized boolean getEnabled() {
      return this.enabled;
   }
}
