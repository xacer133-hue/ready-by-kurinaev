package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.MusicPlayer;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class MusicPlayerHud extends HudElementBase implements HudElement {
   private static final float TEXT_1 = 148.0F;
   private static final float TEXT_2 = 36.0F;
   private static final float TEXT_3 = 268.0F;
   private static final float TEXT_4 = 148.0F;
   public static final float TEXT_5 = 10.0F;
   private static final float TEXT_6 = 14.0F;
   private static final float TEXT_7 = 52.0F;
   private static final float TEXT_8 = 22.0F;
   private static final float TEXT_9 = 10.0F;
   private static final float TEXT_10 = 3.0F;
   private static final float TEXT_11 = 54.0F;
   private static final float TEXT_12 = 18.0F;
   private static final String TEXT_13 = "4";
   private static final String TEXT_14 = "5";
   private static final String TEXT_15 = "6";
   private static final String TEXT_16 = "7";
   private static final String TEXT_17 = "!";
   private static final String TEXT_18 = "\"";
   private static final String TEXT_19 = "#";
   private static final float TEXT_20 = 14.0F;
   private static final float TEXT_21 = 11.0F;
   private static final float TEXT_22 = 0.82F;
   private static final long TEXT_23 = 260L;
   private final EventListener<Render2DEvent> eventListener = this::render;
   private float value10;
   private float value22;
   private float value32;
   private String text2 = "";
   private long time;
   private long time2;
   private boolean enabled;
   private float value42 = Float.NaN;
   private float value5 = Float.NaN;
   private MusicPlayerHud.MusicPlayerDragMode musicPlayerDragMode = MusicPlayerHud.MusicPlayerDragMode.NONE;
   private float value6;
   private static final String MUSICPLAYER = "MusicPlayer";
   private static final float TEXT_24 = 148.0F;
   private static final float TEXT_25 = 36.0F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.05F;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 268.0F;
   private static final float TEXT_31 = 36.0F;
   private static final float TEXT_32 = 148.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.015F;
   private static final float TEXT_35 = 0.016F;
   private static final float value7 = 1.0E9F;
   private static final float TEXT_36 = 0.001F;
   private static final float TEXT_37 = 0.05F;
   private static final long TEXT_38 = 260L;
   private static final float TEXT_39 = 14.0F;
   private static final float TEXT_40 = 11.0F;
   private static final float TEXT_41 = 0.82F;
   private static final float value8 = 8.0E-4F;
   private static final float value9 = 8.0E-4F;
   private static final float TEXT_42 = 14.0F;
   private static final float TEXT_43 = 22.0F;
   private static final String NONE_NE_IGRAET = "Ничего не играет";
   private static final float TEXT_44 = 13.0F;
   private static final float TEXT_45 = 36.0F;
   private static final float TEXT_46 = 54.0F;
   private static final float TEXT_47 = 88.0F;
   private static final float TEXT_48 = 148.0F;
   private static final float TEXT_49 = 0.02F;
   private static final float TEXT_50 = 0.55F;
   private static final float TEXT_51 = 0.5F;
   private static final float TEXT_52 = 6.0F;
   private static final String NONE_NE_IGRAET2 = "Ничего не играет";
   private static final float TEXT_53 = 42.0F;
   private static final float TEXT_54 = 28.0F;
   private static final float TEXT_55 = 8.0F;
   private static final float TEXT_56 = 8.0F;
   private static final float TEXT_57 = 10.0F;
   private static final float TEXT_58 = 7.0F;
   private static final float TEXT_59 = 8.0F;
   private static final float TEXT_60 = 20.0F;
   private static final float TEXT_61 = 5.0F;
   private static final float TEXT_62 = 14.0F;
   private static final float TEXT_63 = 4.0F;
   private static final float TEXT_64 = 14.0F;
   private static final float TEXT_65 = 28.0F;
   private static final float TEXT_66 = 52.0F;
   private static final float TEXT_67 = 12.0F;
   private static final float TEXT_68 = 12.0F;
   private static final float TEXT_69 = 0.5F;
   private static final float TEXT_70 = 0.5F;
   private static final float TEXT_71 = 0.9F;
   private static final float TEXT_72 = 13.0F;
   private static final float TEXT_73 = 19.0F;
   private static final float TEXT_74 = 38.0F;
   private static final float TEXT_75 = 42.0F;
   private static final float TEXT_76 = 0.12F;
   private static final float TEXT_77 = 0.85F;
   private static final float TEXT_78 = 0.01F;
   private static final float TEXT_79 = 10.0F;
   private static final float TEXT_80 = 255.0F;
   private static final float TEXT_81 = 14.0F;
   private static final float TEXT_82 = 240.0F;
   private static final float TEXT_83 = 268.0F;
   private static final float TEXT_84 = 14.0F;
   private static final float TEXT_85 = 54.0F;
   private static final float TEXT_86 = 54.0F;
   private static final float TEXT_87 = 100.0F;
   private static final float TEXT_88 = 3.0F;
   private static final float TEXT_89 = 6.5F;
   private static final float TEXT_90 = 0.5F;
   private static final float TEXT_91 = 9.0F;
   private static final float TEXT_92 = 9.0F;
   private static final float TEXT_93 = 4.5F;
   private static final float TEXT_94 = 1.5F;
   private static final float TEXT_95 = 8.5F;
   private static final float TEXT_96 = 2.5F;
   private static final float TEXT_97 = 14.0F;
   private static final float TEXT_98 = 1.2F;
   private static final float TEXT_99 = 1.5F;
   private static final float TEXT_100 = 8.5F;
   private static final float TEXT_101 = 7.0F;
   private static final float TEXT_102 = 2.5F;
   private static final float TEXT_103 = 1.2F;
   private static final String NONE_NE_IGRAET3 = "Ничего не играет";
   private static final float TEXT_104 = 14.0F;
   private static final float TEXT_105 = 52.0F;
   private static final float TEXT_106 = 12.0F;
   private static final float TEXT_107 = 176.0F;
   private static final float TEXT_108 = 20.0F;
   private static final float TEXT_109 = 40.0F;
   private static final String VKLYUCHITE_MUZYKU_BRAUZERE = "Включите музыку в браузере";
   private static final long TEXT_110 = 7000L;
   private static final float TEXT_111 = 7000.0F;
   private static final double amount = Math.PI;
   private static final double TEXT_112 = 2.0;
   private static final float TEXT_113 = 0.5F;
   private static final float TEXT_114 = 14.0F;
   private static final float TEXT_115 = 72.0F;
   private static final float TEXT_116 = 240.0F;
   private static final float TEXT_117 = 12.0F;
   private static final float TEXT_118 = 40.0F;
   private static final float TEXT_119 = 1.4F;
   private static final float TEXT_120 = 40.0F;
   private static final float TEXT_121 = 1.7F;
   private static final float TEXT_122 = 1.2F;
   private static final float TEXT_123 = 1.2F;
   private static final float TEXT_124 = 0.16F;
   private static final double TEXT_125 = 140.0;
   private static final double TEXT_126 = 0.55;
   private static final double TEXT_127 = 0.5;
   private static final double TEXT_128 = 0.5;
   private static final double TEXT_129 = 90.0;
   private static final double TEXT_130 = 0.31;
   private static final double TEXT_131 = 0.5;
   private static final double TEXT_132 = 0.5;
   private static final double TEXT_133 = 0.18;
   private static final double TEXT_134 = 0.82;
   private static final double TEXT_135 = 0.55;
   private static final double TEXT_136 = 0.45;
   private static final double TEXT_137 = 0.12;
   private static final float TEXT_138 = 0.12F;
   private static final float TEXT_139 = 2.4F;
   private static final float TEXT_140 = 0.5F;
   private static final float TEXT_141 = 14.0F;
   private static final float TEXT_142 = 86.0F;
   private static final float TEXT_143 = 240.0F;
   private static final float TEXT_144 = 0.14F;
   private static final float TEXT_145 = 3.0F;
   private static final float TEXT_146 = 1.5F;
   private static final float TEXT_147 = 3.0F;
   private static final float TEXT_148 = 3.0F;
   private static final float TEXT_149 = 1.5F;
   private static final float TEXT_150 = 4.0F;
   private static final float TEXT_151 = 2.5F;
   private static final float TEXT_152 = 8.0F;
   private static final float TEXT_153 = 8.0F;
   private static final float TEXT_154 = 4.0F;
   private static final String LIVE = "live";
   private static final float TEXT_155 = 10.0F;
   private static final float TEXT_156 = 8.0F;
   private static final float TEXT_157 = 8.0F;
   private static final long TEXT_158 = 1000L;
   private static final String D_02D = "%d:%02d";
   private static final long TEXT_159 = 60L;
   private static final long TEXT_160 = 60L;
   private static final float TEXT_161 = 114.0F;
   private static final double TEXT_162 = 22.0;
   private static final double TEXT_163 = 22.0;
   private static final float TEXT_164 = 22.0F;
   private static final float TEXT_165 = 22.0F;
   private static final float TEXT_166 = 7.0F;
   private static final float TEXT_167 = 0.12F;
   private static final float TEXT_168 = 11.0F;
   private static final float TEXT_169 = 11.0F;
   private static final String TEXT_170 = "4";
   private static final String TEXT_171 = "6";
   private static final String TEXT_172 = "7";
   private static final String TEXT_173 = "5";
   private static final float TEXT_174 = 268.0F;
   private static final float TEXT_175 = 14.0F;
   private static final float TEXT_176 = 54.0F;
   private static final float TEXT_177 = 114.0F;
   private static final float TEXT_178 = 9.5F;
   private static final float TEXT_179 = 4.0F;
   private static final float TEXT_180 = 7.0F;
   private static final double TEXT_181 = 62.0;
   private static final double TEXT_182 = 18.0;
   private static final float TEXT_183 = 0.35F;
   private static final float TEXT_184 = 0.35F;
   private static final float TEXT_185 = 3.0F;
   private static final float TEXT_186 = 54.0F;
   private static final float TEXT_187 = 100.0F;
   private static final float TEXT_188 = 9.75F;
   private static final float TEXT_189 = 1.5F;
   private static final float TEXT_190 = 54.0F;
   private static final float TEXT_191 = 3.0F;
   private static final float TEXT_192 = 1.5F;
   private static final float TEXT_193 = 0.14F;
   private static final float TEXT_194 = 3.0F;
   private static final float TEXT_195 = 1.5F;
   private static final float TEXT_196 = 3.5F;
   private static final float TEXT_197 = 7.0F;
   private static final float TEXT_198 = 7.0F;
   private static final float TEXT_199 = 3.5F;
   private static final String TEXT_200 = "!";
   private static final String TEXT_201 = "\"";
   private static final String TEXT_202 = "#";
   private static final float TEXT_203 = 86.0F;
   private static final float TEXT_204 = 268.0F;
   private static final float TEXT_205 = 0.5F;
   private static final float TEXT_206 = 24.0F;
   private static final float TEXT_207 = 32.0F;
   private static final float TEXT_208 = 0.5F;
   private static final float TEXT_209 = 0.55F;
   private static final float TEXT_210 = 114.0F;
   private static final double TEXT_211 = 22.0;
   private static final double TEXT_212 = 22.0;
   private static final float TEXT_213 = 86.0F;
   private static final float TEXT_214 = 14.0F;
   private static final float TEXT_215 = 3.0F;
   private static final float TEXT_216 = 7.0F;
   private static final double TEXT_217 = 246.0;
   private static final double TEXT_218 = 18.0;
   private static final float TEXT_219 = 14.0F;
   private static final float TEXT_220 = 240.0F;
   private static final float TEXT_221 = 268.0F;
   private static final float TEXT_222 = 14.0F;
   private static final float TEXT_223 = 54.0F;
   private static final float TEXT_224 = 9.5F;
   private static final float TEXT_225 = 4.0F;
   private static final float TEXT_226 = 7.0F;
   private static final double TEXT_227 = 62.0;
   private static final double TEXT_228 = 18.0;

   private String formatTime(int var1) {
      if (var1 < 34) {
         return TEXT_200;
      } else {
         return var1 < 67 ? TEXT_201 : TEXT_202;
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (this.isPlaying() && var3 == 0) {
         if (!WorldToScreen.isPointInRect(var1, var2, this.value, this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
            return false;
         }

         var1 = GuiScaleUtil.applyScale(var1, this.value);
         var2 = GuiScaleUtil.toGuiScaled(var2, this.getLayoutY());
         if (!this.isVisible2()) {
            return false;
         }

         MusicPlayer var4 = getMusicPlayer();
         if (var4 == null) {
            return false;
         }

         float var5 = this.getLayoutY() + TEXT_210;

         for (int var6 = 0; var6 < 3; var6++) {
            if (WorldToScreen.isPointInRect(var1, var2, this.getRowY(var6), var5, TEXT_211, TEXT_212)) {
               switch (var6) {
                  case 0:
                     var4.playPrevious();
                     break;
                  case 1:
                     var4.togglePlayback();
                     break;
                  default:
                     var4.playNext();
               }

               return true;
            }
         }

         MediaSessionManager var12 = MediaSessionManager.getManager();
         float var7 = this.getLayoutY() + TEXT_213;
         if (var12.canSeek() && WorldToScreen.isPointInRect(var1, var2, this.value + TEXT_214 - TEXT_215, var7 - TEXT_216, TEXT_217, TEXT_218)) {
            this.musicPlayerDragMode = MusicPlayerHud.MusicPlayerDragMode.SEEK;
            this.value6 = computeProgress(var1, this.value + TEXT_219, TEXT_220);
            return true;
         } else {
            float var8 = this.value + TEXT_221 - TEXT_222 - TEXT_223;
            float var9 = var5 + TEXT_224;
            if (var12.hasVolume() && WorldToScreen.isPointInRect(var1, var2, var8 - TEXT_225, var9 - TEXT_226, TEXT_227, TEXT_228)) {
               this.musicPlayerDragMode = MusicPlayerHud.MusicPlayerDragMode.VOLUME;
               this.handleDrag(var12, var1);
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private int getTextColor() {
      return ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT);
   }

   @Override
   public void render() {
      this.musicPlayerDragMode = MusicPlayerHud.MusicPlayerDragMode.NONE;
      this.value10 = this.value22 = 0.0F;
      this.time = 0L;
   }

   private float measureWidth(MediaSessionManager var1) {
      String var2 = var1.hasTrack() ? var1.getTitle() : NONE_NE_IGRAET;
      float var3 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var2, TEXT_44, 0.0F);
      float var4 = var1.isPlaying() ? TEXT_45 : 0.0F;
      return Math.clamp(var3 + TEXT_46 + var4, TEXT_47, TEXT_48 + var4);
   }

   private void renderPlayer(float var1, float var2, float var3, float var4, MediaSessionManager var5, float var6) {
      this.renderProgress(var1, var2, var3, var4, var5, var6);
   }

   public MusicPlayerHud() {
      super(MUSICPLAYER, 0.0F, 0.0F, TEXT_24, TEXT_25);
   }

   private void update(float var1) {
      boolean var2 = this.time2 != 0L && System.currentTimeMillis() - this.time2 < TEXT_38;
      boolean var3 = (this.enabled || var2) && mc.gui.screen() instanceof ChatScreen;
      float var4 = var3 ? 1.0F : 0.0F;
      float var5 = var3 ? TEXT_39 : TEXT_40;
      this.value10 = smoothLerp(this.value10, var4, var5, var1);
      this.value22 = smoothLerp(this.value22, var3 ? 1.0F : 0.0F, var5 * TEXT_41, var1);
      if (Math.abs(this.value10 - var4) < value8) {
         this.value10 = var4;
      }

      if (Math.abs(this.value22 - (var3 ? 1.0F : 0.0F)) < value9) {
         this.value22 = var3 ? 1.0F : 0.0F;
      }
   }

   private void handleDrag(float var1, float var2) {
      this.enabled = WorldToScreen.isPointInRect(var1, var2, this.value, this.getLayoutY(), this.getValue3(), this.getValue4())
         || this.musicPlayerDragMode != MusicPlayerHud.MusicPlayerDragMode.NONE;
      if (this.enabled) {
         this.time2 = 0L;
      } else if (this.time2 == 0L) {
         this.time2 = System.currentTimeMillis();
      }
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private void drawNotes(float var1, float var2, int var3) {
      RenderContext.drawRoundedRect(var1 - TEXT_89, var2 + TEXT_90, TEXT_91, TEXT_92, TEXT_93, var3);
      RenderContext.drawRoundedRect(var1 + TEXT_94, var2 - TEXT_95, TEXT_96, TEXT_97, TEXT_98, var3);
      RenderContext.drawRoundedRect(var1 + TEXT_99, var2 - TEXT_100, TEXT_101, TEXT_102, TEXT_103, var3);
   }

   private void render(MediaSessionManager var1) {
      float var2 = lerp(this.value + TEXT_61, this.value + TEXT_62, this.value10);
      float var3 = lerp(this.getLayoutY() + TEXT_63, this.getLayoutY() + TEXT_64 + 2.0F, this.value10);
      float var4 = lerp(TEXT_65, TEXT_66, this.value10);
      Identifier var5 = var1.getIdentifier();
      RenderContext.drawRoundedRect(var2, var3, var4, var4, TEXT_67, ThemeManager.getThemeColor2(ThemeColor.WINDOW_BACKGROUND_TWO));
      if (var5 != null) {
         RenderContext.drawTexture(var2, var3, var4, var4, TEXT_68, new Vector4f(1.0F), -1, var5);
      } else {
         this.drawNotes(var2 + var4 * TEXT_69, var3 + var4 * TEXT_70, ColorHelper.withAlpha(this.getAccentColor(), TEXT_71));
      }
   }

   private static String formatTime(long var0) {
      long var2 = Math.max(0L, var0) / TEXT_158;
      return String.format(D_02D, var2 / TEXT_159, var2 % TEXT_160);
   }

   private void renderTrackInfo(MediaSessionManager var1) {
      String var2 = var1.hasTrack() ? var1.getTitle() : NONE_NE_IGRAET3;
      String var3 = var1.hasTrack() ? this.getTrackTitle(var1) : this.getTitle(var1);
      float var4 = this.value + TEXT_104 + TEXT_105 + TEXT_106;
      float var5 = TEXT_107;
      this.drawScrollingText(var2, var4, this.getLayoutY() + TEXT_108, 14, var5, this.getTextColor3());
      this.drawScrollingText(var3, var4, this.getLayoutY() + TEXT_109, 12, var5, this.getTextColor());
   }

   private String getTrackTitle(MediaSessionManager var1) {
      String var2 = var1.getArtist();
      return var2.isBlank() ? var1.getAppName() : var2;
   }

   private void handleDrag(MediaSessionManager var1, float var2) {
      if (this.musicPlayerDragMode == MusicPlayerHud.MusicPlayerDragMode.SEEK) {
         this.value6 = computeProgress(var2, this.value + TEXT_81, TEXT_82);
      } else {
         MusicPlayer var3 = getMusicPlayer();
         if (var3 != null) {
            float var4 = this.value + TEXT_83 - TEXT_84 - TEXT_85;
            var3.setVolume(Math.round(computeProgress(var2, var4, TEXT_86) * TEXT_87));
         }
      }
   }

   private static float smoothLerp(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

   private void render(float var1, float var2, float var3, MediaSessionManager var4, float var5) {
      if (!(var3 <= TEXT_49)) {
         float var6 = smoothstep(0.0F, TEXT_50, var3);
         float var7 = this.getLayoutY() + var2 * TEXT_51;
         float var8 = (1.0F - var6) * TEXT_52;
         String var9 = var4.hasTrack() ? var4.getTitle() : NONE_NE_IGRAET2;
         float var10 = this.value + TEXT_53;
         boolean var11 = var4.isPlaying();
         float var12 = var11 ? TEXT_54 : 0.0F;
         float var13 = this.value + var1 - TEXT_55 - var12;
         float var14 = Math.max(1.0F, var13 - (var11 ? TEXT_56 : TEXT_57) - var10);
         this.drawMarquee(var9, var10, var7 - TEXT_58 - var8, var14, ColorHelper.withAlpha(this.getTextColor3(), var6), var5);
         if (var11) {
            this.renderPlayer(var13, this.getLayoutY() + TEXT_59, var12, TEXT_60, var4, var6);
         }
      }
   }

   @Override
   public void render20() {
      if (this.musicPlayerDragMode == MusicPlayerHud.MusicPlayerDragMode.SEEK) {
         MediaSessionManager var1 = MediaSessionManager.getManager();
         long var2 = var1.getDuration();
         if (var2 > 0L) {
            var1.seek((long)((float)var2 * this.value6));
         }
      }

      this.musicPlayerDragMode = MusicPlayerHud.MusicPlayerDragMode.NONE;
   }

   private boolean isPlaying() {
      MusicPlayer var1 = getMusicPlayer();
      return var1 != null && var1.isEnabled();
   }

   private void drawCenteredText(String var1, float var2, float var3, int var4, int var5) {
      float var6 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), var1, var4);
      float var7 = RenderContext.getRightAlignedX(Fonts.getIconFontPacket(), var1, var3, var4);
      RenderContext.drawText(Fonts.getIconFontPacket(), var1, var2 - var6 * TEXT_208, var7, var4, var5);
   }

   private int getAccentColor() {
      return ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   private void drawMarquee(String var1, float var2, float var3, float var4, int var5, float var6) {
      if (!var1.equals(this.text2)) {
         this.text2 = var1;
         this.value32 = 0.0F;
      }

      float var7 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1, TEXT_72, 0.0F);
      RenderContext.pushClipRect(var2, var3 - 2.0F, var4, TEXT_73);
      if (var7 <= var4) {
         this.value32 = 0.0F;
         RenderContext.drawText(Fonts.getMediumFontPacket(), var1, var2, var3, 13, var5);
      } else {
         this.value32 = this.value32 + var6 * TEXT_74;
         float var8 = var7 + TEXT_75;
         float var9 = var2 + this.value32 % var8;
         int var10 = (int)Math.ceil(var4 / var8) + 3;

         for (int var11 = -var10; var11 <= 1; var11++) {
            RenderContext.drawText(Fonts.getMediumFontPacket(), var1, var9 + var11 * var8, var3, 13, var5);
         }
      }

      RenderContext.popState();
   }

   private void render(MediaSessionManager var1, float var2, float var3) {
      float var4 = this.getLayoutY() + TEXT_161;

      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = this.getRowY(var5);
         boolean var7 = WorldToScreen.isPointInRect(var2, var3, var6, var4, TEXT_162, TEXT_163);
         int var8 = var7 ? this.getAccentColor() : this.getTextColor3();
         if (var7) {
            RenderContext.drawRoundedRect(var6, var4, TEXT_164, TEXT_165, TEXT_166, ColorHelper.withAlpha(this.getAccentColor(), TEXT_167));
         }

         float var9 = var6 + TEXT_168;
         float var10 = var4 + TEXT_169;
         switch (var5) {
            case 0:
               this.drawCenteredText(TEXT_170, var9, var10, 10, var8);
               break;
            case 1:
               this.drawCenteredText(var1.isPlaying() ? TEXT_171 : TEXT_172, var9, var10, 10, var8);
               break;
            default:
               this.drawCenteredText(TEXT_173, var9, var10, 10, var8);
         }
      }
   }

   private static float computeProgress(float var0, float var1, float var2) {
      return Math.clamp((var0 - var1) / var2, 0.0F, 1.0F);
   }

   private int getTextColor3() {
      return ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
   }

   private void renderPlayer(MediaSessionManager var1) {
      float var2 = this.value + TEXT_141;
      float var3 = this.getLayoutY() + TEXT_142;
      float var4 = TEXT_143;
      long var5 = var1.getDuration();
      long var7 = var1.getPositionMs();
      float var9 = var5 > 0L ? Math.clamp((float)var7 / (float)var5, 0.0F, 1.0F) : 0.0F;
      if (this.musicPlayerDragMode == MusicPlayerHud.MusicPlayerDragMode.SEEK) {
         var9 = this.value6;
         var7 = (long)((float)var5 * this.value6);
      }

      int var10 = ColorHelper.withAlpha(this.getTextColor3(), TEXT_144);
      int var11 = this.getAccentColor();
      RenderContext.drawRoundedRect(var2, var3, var4, TEXT_145, TEXT_146, var10);
      if (var9 > 0.0F) {
         float var12 = Math.max(TEXT_147, var4 * var9);
         RenderContext.drawRoundedRect(var2, var3, var12, TEXT_148, TEXT_149, var11);
         RenderContext.drawRoundedRect(var2 + var12 - TEXT_150, var3 - TEXT_151, TEXT_152, TEXT_153, TEXT_154, var11);
      }

      String var15 = formatTime(var7);
      String var13 = var5 > 0L ? formatTime(var5 - var7) + "" : LIVE;
      float var14 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var13, TEXT_155, 0.0F);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var15, var2, var3 + TEXT_156, 10, this.getTextColor());
      RenderContext.drawText(Fonts.getMediumFontPacket(), var13, var2 + var4 - var14, var3 + TEXT_157, 10, this.getTextColor());
   }

   private boolean isVisible2() {
      return this.value10 > TEXT_209;
   }

   private float getDeltaTime() {
      long var1 = System.nanoTime();
      float var3 = this.time == 0L ? TEXT_35 : (float)(var1 - this.time) / value7;
      this.time = var1;
      return Math.clamp(var3, TEXT_36, TEXT_37);
   }

   private String getTitle(MediaSessionManager var1) {
      String var2 = var1.getText();
      return var2.isBlank() ? VKLYUCHITE_MUZYKU_BRAUZERE : var2;
   }

   public void render(Render2DEvent var1) {
      if (!this.isPlaying()) {
         this.value10 = this.value22 = 0.0F;
         this.time = 0L;
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         float var2 = var1.getValue();
         float var3 = var1.getValue2();
         float var4 = GuiScaleUtil.applyScale(var2, this.getValue());
         float var5 = GuiScaleUtil.toGuiScaled(var3, this.getLayoutY());
         float var6 = GuiScaleUtil.getGuiScale();
         float var7 = this.getDeltaTime();
         float var8 = mc.getWindow().getScreenWidth();
         MediaSessionManager var9 = MediaSessionManager.getManager();
         float var10 = this.measureWidth(var9);
         float var11 = this.getValue3() > 1.0F ? this.getValue3() : var10;
         float var12 = var11 * var6;
         if (!Float.isFinite(this.value42)) {
            this.value42 = Float.isFinite(this.value) && !(this.value <= 1.0F) ? this.value + var12 * TEXT_27 : var8 * TEXT_26;
         } else if (Float.isFinite(this.value5) && Math.abs(this.value - this.value5) > TEXT_28) {
            this.value42 = this.value + var12 * TEXT_29;
         }

         this.handleDrag(var4, var5);
         this.update(var7);
         float var13 = lerp(var10, TEXT_30, this.value10);
         float var14 = lerp(TEXT_31, TEXT_32, this.value10);
         float var15 = var13 * var6;
         this.value = Math.clamp(this.value42 - var15 * TEXT_33, 0.0F, Math.max(0.0F, var8 - var15));
         this.value5 = this.value;
         this.setValue3(var13);
         this.setValue4(var14);
         this.drawBackground();

         try {
            RenderContext.setMatrix(new Matrix4f());
            float var16 = GuiScaleUtil.applyScale(var2, this.getValue());
            float var17 = GuiScaleUtil.toGuiScaled(var3, this.getLayoutY());
            if (this.musicPlayerDragMode != MusicPlayerHud.MusicPlayerDragMode.NONE) {
               this.handleDrag(var9, var16);
            }

            this.renderBackground(var13, var14);
            RenderContext.pushClipRect(this.value, this.getLayoutY(), var13, var14);
            this.render(var9);
            this.render(var13, var14, 1.0F - this.value22, var9, var7);
            if (this.value22 > TEXT_34) {
               this.renderFade(var9, var16, var17);
            }

            RenderContext.popState();
         } finally {
            this.endBatch();
         }
      }
   }

   private static MusicPlayer getMusicPlayer() {
      return DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null
         ? DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getMusicPlayer()
         : null;
   }

   private void drawMiniPlayer(MediaSessionManager var1) {
      float var2 = this.value + TEXT_114;
      float var3 = this.getLayoutY() + TEXT_115;
      float var4 = TEXT_116;
      this.renderProgress(var2, var3, var4, TEXT_117, var1, 1.0F);
   }

   private void renderFade(MediaSessionManager var1, float var2, float var3) {
      float var4 = smoothstep(TEXT_76, TEXT_77, this.value22);
      if (!(var4 <= TEXT_78)) {
         float var5 = (1.0F - var4) * TEXT_79;
         float var6 = this.value2;
         this.value2 += var5;
         RenderContext.setValue(TEXT_80 * var4);

         try {
            this.renderTrackInfo(var1);
            this.drawMiniPlayer(var1);
            this.renderPlayer(var1);
            this.render(var1, var2, var3);
            this.renderControls(var1, var2, var3);
         } finally {
            RenderContext.resetValue();
            this.value2 = var6;
         }
      }
   }

   private void renderBackground(float var1, float var2) {
      float var3 = lerp(TEXT_42, TEXT_43, this.value10);
      RenderContext.drawGlow(this.value, this.getLayoutY(), var1, var2, var3);
   }

   private void drawScrollingText(String var1, float var2, float var3, int var4, float var5, int var6) {
      if (var1 != null && !var1.isEmpty()) {
         float var7 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var1, var4, 0.0F);
         float var8 = 0.0F;
         if (var7 > var5) {
            float var9 = var7 - var5;
            float var10 = (float)(System.currentTimeMillis() % TEXT_110) / TEXT_111;
            float var11 = (1.0F - (float)Math.cos(var10 * amount * TEXT_112)) * TEXT_113;
            var8 = -var9 * var11;
         }

         RenderContext.pushClipRect(var2, var3 - 2.0F, var5, var4 + 6);
         RenderContext.drawText(Fonts.getMediumFontPacket(), var1, var2 + var8, var3, var4, var6);
         RenderContext.popState();
      }
   }

   private float getRowY(int var1) {
      float var2 = TEXT_203;
      return this.value + (TEXT_204 - var2) * TEXT_205 - TEXT_206 + var1 * TEXT_207;
   }

   private void renderProgress(float var1, float var2, float var3, float var4, MediaSessionManager var5, float var6) {
      if (!(var3 <= 2.0F) && !(var4 <= 2.0F)) {
         float var7 = var3 < TEXT_118 ? TEXT_119 : 2.0F;
         float var8 = var3 < TEXT_120 ? TEXT_121 : 2.0F;
         int var9 = Math.max(4, Math.min(18, (int)((var3 + var7) / (var8 + var7))));
         float var10 = (var3 - var7 * (var9 - 1)) / var9;
         if (var10 < TEXT_122) {
            var9 = Math.max(4, (int)((var3 + var7) / (TEXT_123 + var7)));
            var10 = (var3 - var7 * (var9 - 1)) / var9;
         }

         long var11 = System.currentTimeMillis();
         boolean var13 = var5.isPlaying() && var5.hasTrack();
         int var14 = (var5.getTitle() + var5.getArtist()).hashCode();
         int var15 = ColorHelper.withAlpha(this.getAccentColor(), var6);
         int var16 = ColorHelper.withAlpha(this.getTextColor3(), TEXT_124 * var6);
         RenderContext.pushClipRect(var1, var2, var3, var4);

         try {
            for (int var17 = 0; var17 < var9; var17++) {
               double var18 = Math.sin(var11 / TEXT_125 + var17 * TEXT_126 + (var14 & 15)) * TEXT_127 + TEXT_128;
               double var20 = Math.sin(var11 / TEXT_129 + var17 * TEXT_130) * TEXT_131 + TEXT_132;
               float var22 = var13 ? (float)Math.clamp(TEXT_133 + TEXT_134 * (TEXT_135 * var18 + TEXT_136 * var20), TEXT_137, 1.0) : TEXT_138;
               float var23 = Math.max(TEXT_139, var4 * var22);
               float var24 = var1 + var17 * (var10 + var7);
               float var25 = var2 + var4 - var23;
               RenderContext.drawRoundedRect(var24, var25, var10, var23, Math.min(2.0F, var10 * TEXT_140), var13 ? var15 : var16);
            }
         } finally {
            RenderContext.popState();
         }
      }
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (TEXT_88 - 2.0F * var3);
   }

   private void renderControls(MediaSessionManager var1, float var2, float var3) {
      float var4 = this.value + TEXT_174 - TEXT_175 - TEXT_176;
      float var5 = this.getLayoutY() + TEXT_177 + TEXT_178;
      boolean var6 = var1.hasVolume();
      boolean var7 = var6
         && (
            this.musicPlayerDragMode == MusicPlayerHud.MusicPlayerDragMode.VOLUME
               || WorldToScreen.isPointInRect(var2, var3, var4 - TEXT_179, var5 - TEXT_180, TEXT_181, TEXT_182)
         );
      int var8 = ColorHelper.withAlpha(var7 ? this.getAccentColor() : this.getTextColor(), var6 ? 1.0F : TEXT_183);
      int var9 = ColorHelper.withAlpha(this.getAccentColor(), var6 ? 1.0F : TEXT_184);
      float var10 = Math.max(TEXT_185, TEXT_186 * (var1.getVolume() / TEXT_187));
      this.drawCenteredText(this.formatTime(var1.getVolume()), var4 - TEXT_188, var5 + TEXT_189, 9, var8);
      RenderContext.drawRoundedRect(var4, var5, TEXT_190, TEXT_191, TEXT_192, ColorHelper.withAlpha(this.getTextColor3(), TEXT_193));
      RenderContext.drawRoundedRect(var4, var5, var10, TEXT_194, TEXT_195, var9);
      if (var6) {
         RenderContext.drawRoundedRect(var4 + var10 - TEXT_196, var5 - 2.0F, TEXT_197, TEXT_198, TEXT_199, var9);
      }
   }

   private enum MusicPlayerDragMode {
      NONE,
      SEEK,
      VOLUME;
   }
}
