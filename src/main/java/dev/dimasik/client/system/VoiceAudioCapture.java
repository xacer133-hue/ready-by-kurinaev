package dev.dimasik.client.system;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.AudioFormat.Encoding;

public final class VoiceAudioCapture {
   public static final int TEXT_1 = 960;
   private static final int TEXT_2 = 48000;
   private static final int TEXT_3 = 4096;
   private static final long TEXT_4 = 1500000000L;
   private static final Object object = new Object();
   private static short[] values;
   private static short[] values2;
   private static int count;
   private static boolean enabled;
   private static long time;
   private static Object object2;
   private static final AtomicInteger atomicInteger = new AtomicInteger();
   private static final ExecutorService executorService = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, VoiceAudioCapture.DIMASIK_VOICECHAT_LOCAL);
      var1.setDaemon(true);
      var1.setPriority(5);
      return var1;
   });
   private static final long TEXT_5 = 1500000000L;
   private static final float TEXT_6 = 48000.0F;
   private static final float TEXT_7 = 48000.0F;
   private static final String DIMASIK_VOICECHAT_LOCAL = "dimasik-voicechat-local";

   private static void stopCapture() {
      stop();
      values2 = null;
      object2 = null;
      atomicInteger.incrementAndGet();
   }

   public static boolean isEnabled() {
      synchronized (object) {
         return enabled;
      }
   }

   public static void process(short[] var0, boolean var1, float var2) {
      pushAudio(var0, var1, var2, null);
   }

   public static void setActiveSource(Object var0) {
      synchronized (object) {
         if (Objects.equals(object2, var0)) {
            stopCapture();
         }
      }
   }

   public static short[] readSamples(int var0) {
      if (var0 <= 0) {
         var0 = 960;
      }

      synchronized (object) {
         if (enabled && values != null) {
            time = System.nanoTime();
            if (count >= values.length) {
               stop();
               return null;
            }

            short[] var2 = new short[var0];
            int var3 = values.length - count;
            int var4 = Math.min(var0, var3);
            System.arraycopy(values, count, var2, 0, var4);
            count += var4;
            values2 = var2;
            if (count >= values.length) {
               stop();
            }

            return var2;
         } else {
            return null;
         }
      }
   }

   public static void flush() {
      synchronized (object) {
         stopCapture();
      }
   }

   private static void stop() {
      enabled = false;
      values = null;
      count = 0;
      time = 0L;
      VoiceChatBridge.disable();
   }

   public static short[] drain() {
      synchronized (object) {
         short[] var1 = values2;
         values2 = null;
         return var1;
      }
   }

   public static void pushAudio(short[] var0, boolean var1, float var2, Object var3) {
      if (var0 != null && var0.length != 0) {
         synchronized (object) {
            stopCapture();
            values = Arrays.copyOf(var0, var0.length);
            count = 0;
            enabled = true;
            time = System.nanoTime();
            object2 = var3;
            VoiceChatBridge.update();
         }

         if (var1 && var2 > 0.0F) {
            int var7 = atomicInteger.incrementAndGet();
            short[] var5 = Arrays.copyOf(var0, var0.length);
            executorService.execute(() -> playAudio(var5, var2, var7));
         }
      }
   }

   private static void playAudio(short[] var0, float var1, int var2) {
      AudioFormat var3 = new AudioFormat(Encoding.PCM_SIGNED, TEXT_6, 16, 1, 2, TEXT_7, false);

      try (SourceDataLine var4 = AudioSystem.getSourceDataLine(var3)) {
         var4.open(var3);
         var4.start();
         byte[] var5 = new byte[4096];
         int var6 = 0;

         while (var6 < var0.length && atomicInteger.get() == var2) {
            int var7 = Math.min(var5.length / 2, var0.length - var6);

            for (int var8 = 0; var8 < var7; var8++) {
               int var9 = Math.clamp(Math.round(var0[var6 + var8] * var1), -32768, 32767);
               var5[var8 * 2] = (byte)var9;
               var5[var8 * 2 + 1] = (byte)(var9 >> 8);
            }

            var4.write(var5, 0, var7 * 2);
            var6 += var7;
         }

         if (atomicInteger.get() == var2) {
            var4.drain();
         }

         var4.stop();
      } catch (LineUnavailableException | IllegalArgumentException var12) {
      }
   }

   private VoiceAudioCapture() {
   }

   public static boolean hasAudio() {
      synchronized (object) {
         if (!enabled) {
            return false;
         }

         VoiceChatBridge.applyState();
         if (System.nanoTime() - time <= TEXT_5) {
            return false;
         }

         stop();
         return true;
      }
   }
}
