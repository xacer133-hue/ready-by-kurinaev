package dev.dimasik.client.ui.screen;

import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.OutgoingPacket;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class Screen_1 extends Screen implements MinecraftAccess {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(Screen_1.MAINMENU_GAVS_BACKGROUND);
   private static final Identifier identifier2 = IdentifierFactory.getImageIdentifier(Screen_1.MAINMENU_LEGACY_MAIN);
   private static final Identifier identifier3 = IdentifierFactory.getImageIdentifier(Screen_1.MAINMENU_LEGACY_VERSION);
   private static final Identifier identifier4 = IdentifierFactory.getImageIdentifier(Screen_1.MAINMENU_LEGACY_DATE);
   private static final String KEEP_SIMPLE = "Keep it simple,";
   private static final String MAKE_YOURS = "Make it yours.";
   private static final long TEXT_1 = 320L;
   private static final long TEXT_2 = 800L;
   private static final long TEXT_3 = 50L;
   private static final long TEXT_4 = 650L;
   private static final float TEXT_5 = 1920.0F;
   private static final float TEXT_6 = 1080.0F;
   private static final float TEXT_7 = 88.0F;
   private static final float TEXT_8 = 441.45F;
   private static final float TEXT_9 = 48.4F;
   private static final float TEXT_10 = 10.5F;
   private static final float TEXT_11 = 13.125F;
   private static final float TEXT_12 = 18.9F;
   private static final float TEXT_13 = 13.125F;
   private static final float TEXT_14 = 18.9F;
   private static final float TEXT_15 = 88.0F;
   private static final float TEXT_16 = 358.0F;
   private static final float TEXT_17 = 1808.0F;
   private static final float TEXT_18 = 475.2F;
   private static final float TEXT_19 = 58.0F;
   private static final float TEXT_20 = 543.2F;
   private static final float TEXT_21 = 46.0F;
   private static final float TEXT_22 = 40.0F;
   private static final int TEXT_23 = 184549375;
   private static final int TEXT_24 = 419430399;
   private static final int TEXT_25 = 218103807;
   private static final int TEXT_26 = 2063597567;
   private static final int TEXT_27 = -1191182337;
   private static final int TEXT_28 = 2063597567;
   private final List<Screen_1.MainMenuButton> mainMenuButtonList = new ArrayList<>();
   private final Screen_1.MenuButtonEntry[] menuButtonEntrys = createMenuEntries();
   private final float[] values = new float[this.menuButtonEntrys.length];
   private long time;
   private long time2 = System.nanoTime();
   private float value;
   private boolean enabled;
   private static final String MAIN_MENU = "Main Menu";
   private static final float TEXT_29 = 0.016666668F;
   private static final int TEXT_30 = -1509949440;
   private static final float TEXT_31 = 88.0F;
   private static final float TEXT_32 = 441.45F;
   private static final float TEXT_33 = 90.0F;
   private static final float TEXT_34 = 360.0F;
   private static final float TEXT_35 = 20.0F;
   private static final float TEXT_36 = 20.0F;
   private static final double TEXT_37 = 235.0;
   private static final String DIMASIK = "ready by kurinaev";
   private static final float TEXT_38 = 120.0F;
   private static final float TEXT_39 = 360.0F;
   private static final double TEXT_40 = 225.0;
   private static final float TEXT_41 = 88.0F;
   private static final float TEXT_42 = 391.0F;
   private static final float TEXT_43 = 11.0F;
   private static final float TEXT_44 = 11.0F;
   private static final double TEXT_45 = 220.0;
   private static final String VERSION_26_2 = "Version 26.2";
   private static final float TEXT_46 = 103.0F;
   private static final float TEXT_47 = 389.0F;
   private static final double TEXT_48 = 220.0;
   private static final float TEXT_49 = 88.0F;
   private static final float TEXT_50 = 409.0F;
   private static final float TEXT_51 = 11.0F;
   private static final float TEXT_52 = 11.0F;
   private static final double TEXT_53 = 220.0;
   private static final String TEXT_54 = "01.08.26";
   private static final float TEXT_55 = 103.0F;
   private static final float TEXT_56 = 407.0F;
   private static final double TEXT_57 = 220.0;
   private static final float TEXT_58 = 13.125F;
   private static final float TEXT_59 = 95.15F;
   private static final float TEXT_60 = 48.4F;
   private static final double amount = 5.0E-4F;
   private static final int TEXT_61 = 184549375;
   private static final int TEXT_62 = 419430399;
   private static final int TEXT_63 = 184549375;
   private static final float TEXT_64 = 0.1F;
   private static final int TEXT_65 = 419430399;
   private static final int TEXT_66 = -1191182337;
   private static final int TEXT_67 = -1191182337;
   private static final float TEXT_68 = 0.2F;
   private static final float TEXT_69 = 0.7F;
   private static final int TEXT_70 = 2063597567;
   private static final float TEXT_71 = 48.4F;
   private static final float TEXT_72 = 18.9F;
   private static final float TEXT_73 = 13.125F;
   private static final float TEXT_74 = 48.4F;
   private static final float TEXT_75 = 13.125F;
   private static final float TEXT_76 = 48.4F;
   private static final float TEXT_77 = 1.05F;
   private static final float TEXT_78 = 13.125F;
   private static final int TEXT_79 = 218103807;
   private static final int TEXT_80 = 419430399;
   private static final float TEXT_81 = 21.0F;
   private static final float TEXT_82 = 1.05F;
   private static final float TEXT_83 = 18.9F;
   private static final float TEXT_84 = 45.15F;
   private static final float TEXT_85 = 16.8F;
   private static final float TEXT_86 = 13.125F;
   private static final float TEXT_87 = 48.4F;
   private static final float TEXT_88 = 58.9F;
   private static final long TEXT_89 = 970L;
   private static final float TEXT_90 = 1808.0F;
   private static final float TEXT_91 = 475.2F;
   private static final float TEXT_92 = 58.0F;
   private static final String KEEP_SIMPLE2 = "Keep it simple,";
   private static final long TEXT_93 = 320L;
   private static final float TEXT_94 = 1808.0F;
   private static final float TEXT_95 = 543.2F;
   private static final float TEXT_96 = 46.0F;
   private static final String MAKE_YOURS2 = "Make it yours.";
   private static final float TEXT_97 = 0.22F;
   private static final long TEXT_98 = 50L;
   private static final float TEXT_99 = 800.0F;
   private static final float TEXT_100 = 40.0F;
   private static final float TEXT_101 = 0.5F;
   private static final float TEXT_102 = 1080.0F;
   private static final float TEXT_103 = 1080.0F;
   private static final float TEXT_104 = 1920.0F;
   private static final float TEXT_105 = 0.5F;
   private static final float value2 = 1.0E9F;
   private static final float TEXT_106 = 0.004166667F;
   private static final float TEXT_107 = 0.05F;
   private static final float TEXT_108 = 1920.0F;
   private static final float TEXT_109 = 1080.0F;
   private static final float TEXT_110 = 1920.0F;
   private static final float TEXT_111 = 0.5F;
   private static final float TEXT_112 = 1080.0F;
   private static final float TEXT_113 = 0.5F;
   private static final float TEXT_114 = 1920.0F;
   private static final float TEXT_115 = 1080.0F;
   private static final String SINGLEPLAYER = "Singleplayer";
   private static final String E = "e";
   private static final String MULTIPLAYER = "Multiplayer";
   private static final String G = "g";
   private static final String ALTMANAGER = "AltManager";
   private static final String H = "h";
   private static final String SETTINGS = "Settings";
   private static final String I = "i";
   private static final String REPLAYMOD = "replaymod";
   private static final String REPLAYS = "Replays";
   private static final String E2 = "e";
   private static final String COM_REPLAYMOD_REPLAY = "com.replaymod.replay.ReplayModReplay";
   private static final String COM_REPLAYMOD_REPLAY2 = "com.replaymod.replay.gui.screen.GuiReplayViewer";
   private static final String INSTANCE = "instance";
   private static final String DISPLAY = "display";
   private static final String FAILED_OPEN_REPLAY = "Failed to open Replay Mod viewer";
   private static final String REPLAY_MOD = "Replay Mod";
   private static final String COULD_NOT_OPEN = "Could not open the replay viewer. See latest.log for details.";
   private static final long TEXT_116 = 1000000L;
   private static final int TEXT_117 = 16777215;
   private static final long TEXT_118 = 800L;
   private static final long TEXT_119 = 50L;
   private static final String MAINMENU_GAVS_BACKGROUND = "mainmenu/gavs_background";
   private static final String MAINMENU_LEGACY_MAIN = "mainmenu/legacy/main_logo";
   private static final String MAINMENU_LEGACY_VERSION = "mainmenu/legacy/version";
   private static final String MAINMENU_LEGACY_DATE = "mainmenu/legacy/date";

   protected void init() {
      if (this.enabled) {
         this.enabled = false;
         this.time2 = System.nanoTime();
      } else {
         this.time = 0L;
         this.time2 = System.nanoTime();

         for (int var1 = 0; var1 < this.values.length; var1++) {
            this.values[var1] = 0.0F;
         }
      }
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   private void updateClock() {
      long var1 = System.nanoTime();
      this.value = clamp((float)(var1 - this.time2) / value2, TEXT_106, TEXT_107);
      this.time2 = var1;
   }

   private void openReplayViewer() {
      try {
         Class var1 = Class.forName(COM_REPLAYMOD_REPLAY);
         Class var2 = Class.forName(COM_REPLAYMOD_REPLAY2);
         Object var3 = var2.getConstructor(var1).newInstance(var1.getField(INSTANCE).get(null));
         var2.getMethod(DISPLAY).invoke(var3);
      } catch (ReflectiveOperationException | LinkageError var4) {
         System.getLogger(Screen_1.class.getName()).log(Level.ERROR, FAILED_OPEN_REPLAY, var4);
         this.minecraft.gui.setScreen(new AlertScreen(() -> this.minecraft.gui.setScreen(this), Component.literal(REPLAY_MOD), Component.literal(COULD_NOT_OPEN)));
      }
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   private static long elapsedMs(long var0) {
      return (System.nanoTime() - var0) / TEXT_116;
   }

   private void renderMenu(float var1, float var2) {
      int var3 = this.mainColor();
      float var4 = TEXT_31;
      float var5 = TEXT_32;
      RenderContext.drawTexturedRect(TEXT_33, TEXT_34, TEXT_35, TEXT_36, 0.0F, ColorHelper.packArgb(255, 255, 255, TEXT_37), identifier2);
      RenderContext.drawText(Fonts.getMediumFontPacket(), DIMASIK, TEXT_38, TEXT_39, 14, ColorHelper.packArgb(224, 243, 252, TEXT_40));
      RenderContext.drawTexturedRect(TEXT_41, TEXT_42, TEXT_43, TEXT_44, 0.0F, ColorHelper.packArgb(96, 101, 116, TEXT_45), identifier3);
      RenderContext.drawText(Fonts.getMediumFontPacket(), VERSION_26_2, TEXT_46, TEXT_47, 11, ColorHelper.packArgb(87, 90, 105, TEXT_48));
      RenderContext.drawTexturedRect(TEXT_49, TEXT_50, TEXT_51, TEXT_52, 0.0F, ColorHelper.packArgb(96, 101, 116, TEXT_53), identifier4);
      RenderContext.drawText(Fonts.getMediumFontPacket(), TEXT_54, TEXT_55, TEXT_56, 11, ColorHelper.packArgb(87, 90, 105, TEXT_57));

      for (int var6 = 0; var6 < this.menuButtonEntrys.length; var6++) {
         Screen_1.MenuButtonEntry var7 = this.menuButtonEntrys[var6];
         float var8 = this.textWidth(Fonts.getMainMenuFontPacket(), var7.label, TEXT_58);
         float var9 = TEXT_59 + var8;
         boolean var10 = contains(var1, var2, var4, var5, var9, TEXT_60);
         float var11 = var10 ? 1.0F : 0.0F;
         float var12 = 1.0F - (float)Math.pow(amount, this.value);
         this.values[var6] = this.values[var6] + (var11 - this.values[var6]) * var12;
         float var13 = clamp(this.values[var6], 0.0F, 1.0F);
         int var14 = mixColor(TEXT_61, TEXT_62, var13);
         int var15 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), 0.0F);
         int var16 = ColorHelper.lerpColor(var15, TEXT_63, TEXT_64);
         int var17 = mixColor(var16, TEXT_65, var13);
         int var18 = mixColor(TEXT_66, TEXT_67, var13);
         int var19 = mixColor(ColorHelper.withAlpha(var3, TEXT_68), ColorHelper.withAlpha(var3, TEXT_69), var13);
         int var20 = mixColor(TEXT_70, var3, var13);
         RenderContext.drawRoundedRectColored(var4, var5, var9, TEXT_71, TEXT_72, TEXT_73, -1);
         RenderContext.drawRoundedRect(var4, var5, var9, TEXT_74, TEXT_75, var14);
         RenderContext.drawRoundedRect(var4, var5, var9, TEXT_76, TEXT_77, TEXT_78, mixColor(TEXT_79, TEXT_80, var13));
         this.drawText(Fonts.getIconFont2(), var7.icon, var4 + TEXT_81, var5 + TEXT_82, TEXT_83, var20, 0.0F);
         this.drawText(Fonts.getMainMenuFontPacket(), var7.label, var4 + TEXT_84, var5 + TEXT_85, TEXT_86, var18, 0.0F);
         this.mainMenuButtonList.add(new Screen_1.MainMenuButton(var7.action, var4, var5, var9, TEXT_87));
         var5 += TEXT_88;
      }
   }

   private static boolean contains(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var2 >= var5 && var0 <= var4 + var6 && var2 <= var5 + var7;
   }

   private static int applyOpacity(int var0, float var1) {
      int var2 = var0 >>> 24 & 0xFF;
      int var3 = Math.round(var2 * clamp(var1, 0.0F, 1.0F));
      return var0 & TEXT_117 | var3 << 24;
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      Vector2f var5 = this.toLayoutPosition(WorldToScreen.toGuiCoords(var2, var3));
      this.updateClock();
      this.mainMenuButtonList.clear();
      if (this.time == 0L) {
         this.time = System.nanoTime();
      }

      this.renderBackground();
      RenderContext.setMatrix(this.layoutMatrix());
      this.renderMenu(var5.x, var5.y);
      this.renderHero();
      RenderContext.setMatrix(new Matrix4f());
   }

   private void drawRightAligned(float var1, float var2, float var3, String var4, int var5, float var6) {
      this.drawText(Fonts.getMainMenuFontPacket(), var4, var1 - this.textWidth(Fonts.getMainMenuFontPacket(), var4, var3), var2, var3, var5, var6);
   }

   private float layoutScale() {
      float var1 = Math.max(1.0F, this.minecraft.getWindow().getScreenWidth());
      float var2 = Math.max(1.0F, this.minecraft.getWindow().getScreenHeight());
      return Math.min(var1 / TEXT_108, var2 / TEXT_109);
   }

   private static long splitTextDuration(String var0) {
      return TEXT_118 + Math.max(0, var0.length() - 1) * TEXT_119;
   }

   private void renderHero() {
      int var1 = this.mainColor();
      long var2 = elapsedMs(this.time);
      long var4 = TEXT_89;
      this.drawTypeLine(TEXT_90, TEXT_91, TEXT_92, KEEP_SIMPLE2, var2 - TEXT_93, -1, 0.0F);
      this.drawTypeLine(TEXT_94, TEXT_95, TEXT_96, MAKE_YOURS2, var2 - var4, var1, TEXT_97);
   }

   private Vector2f toLayoutPosition(Vector2f var1) {
      float var2 = this.layoutScale();
      return new Vector2f((var1.x - this.layoutOffsetX()) / var2, (var1.y - this.layoutOffsetY()) / var2);
   }

   private Matrix4f layoutMatrix() {
      float var1 = Math.max(1.0F, this.minecraft.getWindow().getScreenWidth());
      float var2 = Math.max(1.0F, this.minecraft.getWindow().getScreenHeight());
      float var3 = this.layoutScale();
      float var4 = var3 * (1.0F - TEXT_114 / var1);
      float var5 = var3 * (TEXT_115 / var2 - 1.0F);
      return new Matrix4f().translate(var4, var5, 0.0F).scale(var3, var3, 1.0F);
   }

   public Screen_1() {
      super(Component.literal(MAIN_MENU));
      this.value = TEXT_29;
   }

   private float layoutOffsetY() {
      return (this.minecraft.getWindow().getScreenHeight() - TEXT_112 * this.layoutScale()) * TEXT_113;
   }

   private void drawTypeLine(float var1, float var2, float var3, String var4, long var5, int var7, float var8) {
      if (var5 >= 0L) {
         if (var5 >= splitTextDuration(var4)) {
            this.drawRightAligned(var1, var2, var3, var4, var7, var8);
         } else {
            float var9 = this.textWidth(Fonts.getMainMenuFontPacket(), var4, var3);
            float var10 = var1 - var9;

            for (int var11 = 0; var11 < var4.length(); var11++) {
               long var12 = var5 - var11 * TEXT_98;
               if (var12 >= 0L) {
                  float var14 = clamp((float)var12 / TEXT_99, 0.0F, 1.0F);
                  float var15 = power3Out(var14);
                  String var16 = var4.substring(var11, var11 + 1);
                  float var17 = var10
                     + this.textWidth(Fonts.getMainMenuFontPacket(), var4.substring(0, var11 + 1), var3)
                     - this.textWidth(Fonts.getMainMenuFontPacket(), var16, var3);
                  float var18 = var2 + TEXT_100 * (1.0F - var15);
                  int var19 = applyOpacity(var7, var15);
                  this.drawText(Fonts.getMainMenuFontPacket(), var16, var17, var18, var3, var19, var8);
               }
            }
         }
      }
   }

   private static float power3Out(float var0) {
      var0 = clamp(var0, 0.0F, 1.0F);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void drawText(OutgoingPacket var1, String var2, float var3, float var4, float var5, int var6, float var7) {
      if (var7 == 0.0F) {
         RenderContext.drawGradientText(var1, var2, var3, var4, var5, var6, 0.0F, TEXT_101, 1.0F);
      } else {
         float var8 = 1.0F - (var4 + var5) * 2.0F / TEXT_102;
         float var9 = var7 * TEXT_103 / TEXT_104;
         Matrix4f var10 = new Matrix4f();
         var10.m10(var9);
         var10.m30(-var9 * var8);
         RenderContext.setMatrix(new Matrix4f(this.layoutMatrix()).mul(var10));
         RenderContext.drawGradientText(var1, var2, var3, var4, var5, var6, 0.0F, TEXT_105, 1.0F);
         RenderContext.setMatrix(this.layoutMatrix());
      }
   }

   private void renderBackground() {
      float var1 = this.minecraft.getWindow().getScreenWidth();
      float var2 = this.minecraft.getWindow().getScreenHeight();
      RenderContext.drawRoundedTexture(0.0F, 0.0F, var1, var2, 0.0F, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), -1, identifier, FilterMode.LINEAR);
      RenderContext.drawRoundedRect(0.0F, 0.0F, var1, var2, 0.0F, TEXT_30);
   }

   private float textWidth(OutgoingPacket var1, String var2, float var3) {
      return RenderContext.getTextWidth(var1, var2, var3, 1.0F);
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void resumeFromOverlay() {
      this.enabled = true;
   }

   private static Screen_1.MenuButtonEntry[] createMenuEntries() {
      ArrayList var0 = new ArrayList<>(
         List.of(
            new Screen_1.MenuButtonEntry(SINGLEPLAYER, E, Screen_1.MainMenuTab.SINGLEPLAYER),
            new Screen_1.MenuButtonEntry(MULTIPLAYER, G, Screen_1.MainMenuTab.MULTIPLAYER),
            new Screen_1.MenuButtonEntry(ALTMANAGER, H, Screen_1.MainMenuTab.ALT_MANAGER),
            new Screen_1.MenuButtonEntry(SETTINGS, I, Screen_1.MainMenuTab.SETTINGS)
         )
      );
      if (FabricLoader.getInstance().isModLoaded(REPLAYMOD)) {
         var0.add(new Screen_1.MenuButtonEntry(REPLAYS, E2, Screen_1.MainMenuTab.REPLAYS));
      }

      return (Screen_1.MenuButtonEntry[])var0.toArray(new Screen_1.MenuButtonEntry[0]);
   }

   private int mainColor() {
      return ThemeManager.getThemeColor2(ThemeColor.MAIN);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      }

      Vector2f var3 = this.toLayoutPosition(WorldToScreen.toGuiCoords(var1.x(), var1.y()));

      for (int var4 = this.mainMenuButtonList.size() - 1; var4 >= 0; var4--) {
         Screen_1.MainMenuButton var5 = this.mainMenuButtonList.get(var4);
         if (contains(var3.x, var3.y, var5.x, var5.y, var5.w, var5.h)) {
            switch (var5.action) {
               case SINGLEPLAYER:
                  this.minecraft.gui.setScreen(new SelectWorldScreen(this));
                  break;
               case MULTIPLAYER:
                  this.minecraft.gui.setScreen(new JoinMultiplayerScreen(this));
                  break;
               case ALT_MANAGER:
                  this.minecraft.gui.setScreen(new Screen_2(this));
                  break;
               case SETTINGS:
                  this.minecraft.gui.setScreen(new OptionsScreen(this, this.minecraft.options, this.minecraft.level != null));
                  break;
               case REPLAYS:
                  this.openReplayViewer();
            }

            return true;
         }
      }

      return false;
   }

   private float layoutOffsetX() {
      return (this.minecraft.getWindow().getScreenWidth() - TEXT_110 * this.layoutScale()) * TEXT_111;
   }

   private static int mixColor(int var0, int var1, float var2) {
      var2 = clamp(var2, 0.0F, 1.0F);
      int var3 = Math.round((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var2);
      int var4 = Math.round((var0 >>> 16 & 0xFF) + ((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var2);
      int var5 = Math.round((var0 >>> 8 & 0xFF) + ((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var2);
      int var6 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var3 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   private record MenuButtonEntry(String label, String icon, Screen_1.MainMenuTab action) {
   }

   private record MainMenuButton(Screen_1.MainMenuTab action, float x, float y, float w, float h) {
      public float getW() {
         return this.w;
      }

      public float getH() {
         return this.h;
      }
   }

   private enum MainMenuTab {
      SINGLEPLAYER,
      MULTIPLAYER,
      ALT_MANAGER,
      SETTINGS,
      REPLAYS;
   }
}
