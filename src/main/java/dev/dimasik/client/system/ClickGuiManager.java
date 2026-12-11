package dev.dimasik.client.system;

import dev.dimasik.client.ui.screen.ClickGuiScreen;
import lombok.Generated;

public class ClickGuiManager {
   private final ClickGuiScreen clickGuiScreen = new ClickGuiScreen();

   @Generated
   public ClickGuiScreen getClickGuiScreen() {
      return this.clickGuiScreen;
   }
}
