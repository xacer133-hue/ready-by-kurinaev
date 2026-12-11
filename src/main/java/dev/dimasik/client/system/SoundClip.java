package dev.dimasik.client.system;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;

public final class SoundClip {
   private static final String ASSETS_DIMASIK_SOUNDS = "/assets/dimasik/sounds/";
   private static final String WAV = ".wav";
   private static final int TEXT_1 = 4096;
   private static final int TEXT_2 = 16;
   private final String text;
   private byte[] values;
   private boolean enabled;

   private AudioInputStream convertFormat(AudioInputStream var1) {
      AudioFormat var2 = var1.getFormat();
      if (var2.getEncoding() == Encoding.PCM_SIGNED && var2.getSampleSizeInBits() == 16 && !var2.isBigEndian()) {
         return var1;
      }

      int var3 = var2.getChannels();
      AudioFormat var4 = new AudioFormat(Encoding.PCM_SIGNED, var2.getSampleRate(), 16, var3, var3 * 16 / 8, var2.getSampleRate(), false);
      return AudioSystem.getAudioInputStream(var4, var1);
   }

   private void play(AudioInputStream var1, float var2) throws LineUnavailableException, IOException {
      AudioFormat var3 = var1.getFormat();

      try (SourceDataLine var4 = AudioSystem.getSourceDataLine(var3)) {
         var4.open(var3);
         var4.start();
         byte[] var5 = new byte[4096];

         int var6;
         while ((var6 = var1.read(var5)) > 0) {
            this.applyVolume(var5, var6, var3, var2);
            var4.write(var5, 0, var6);
         }

         var4.drain();
         var4.stop();
      }
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public SoundClip(String var1) {
      this.text = var1;
   }

   private void applyVolume(byte[] var1, int var2, AudioFormat var3, float var4) {
      if (var4 != 1.0F) {
         if (var3.getSampleSizeInBits() == 16 && !var3.isBigEndian()) {
            for (int var5 = 0; var5 + 1 < var2; var5 += 2) {
               short var6 = (short)(var1[var5] & 0xFF | var1[var5 + 1] << 8);
               int var7 = Math.clamp(Math.round(var6 * var4), -32768, 32767);
               var1[var5] = (byte)var7;
               var1[var5 + 1] = (byte)(var7 >> 8);
            }
         }
      }
   }

   private synchronized byte[] loadBytes() {
      if (this.values == null && !this.enabled) {
         try (InputStream var1 = SoundClip.class.getResourceAsStream(this.text + "")) {
            if (var1 == null) {
               this.enabled = true;
               return null;
            }

            this.values = var1.readAllBytes();
         } catch (IOException var6) {
            this.enabled = true;
         }

         return this.values;
      } else {
         return this.values;
      }
   }

   public void play(float var1) {
      byte[] var2 = this.loadBytes();
      if (var2 != null) {
         try (
            AudioInputStream var3 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(var2));
            AudioInputStream var4 = this.convertFormat(var3);
         ) {
            this.play(var4, var1);
         } catch (UnsupportedAudioFileException | LineUnavailableException | IOException | IllegalArgumentException var11) {
            this.enabled = true;
         }
      }
   }

   public String getText() {
      return this.text;
   }
}
