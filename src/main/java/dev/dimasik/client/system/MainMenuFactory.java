package dev.dimasik.client.system;

import dev.dimasik.client.ui.screen.Screen_1;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;

public final class MainMenuFactory {
   private MainMenuFactory() {
   }

   public static Screen createScreen(Screen var0, boolean var1) {
      if (ConfigLoadingState.isLoading()) {
         return var0;
      } else {
         return !(var0 instanceof TitleScreen) && (var0 != null || var1) ? var0 : new Screen_1();
      }
   }
}
