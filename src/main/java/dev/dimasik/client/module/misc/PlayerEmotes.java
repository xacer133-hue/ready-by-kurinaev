package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.PartySessionManager;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.Screen_9;

public final class PlayerEmotes extends Module {
   private final IntegerSetting emoteMenu;
   private final CheckboxSetting keepWhileMoving;
   private final MultiChoiceSetting vidimost;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private Screen_9 screen_9;
   private static final String PLAYEREMOTES = "PlayerEmotes";
   private static final String KOLESO_EMOTSIY = "Колесо эмоций";
   private static final String EMOTE_MENU = "Emote menu";
   private static final String KEEP_WHILE_MOVING = "Keep While Moving";
   private static final String VIDIMOST = "Видимость";
   private static final String ALL = "Все";
   private static final String ONLY_PATI = "Только пати";
   private static final String ONLY_PATI2 = "Только пати";

   private void onKeyInput(KeyInputEvent var1) {
      if (var1.getCount() == this.emoteMenu.getValue()) {
         if (var1.getCount2() == 1 && mc.gui.screen() == null && mc.player != null && mc.player == mc.getCameraEntity()) {
            mc.gui.setScreen(new Screen_9(this, this.emoteMenu.getValue()));
         } else if (var1.getCount2() == 0 && mc.gui.screen() instanceof Screen_9 var2) {
            var2.finish(true);
         }
      }
   }

   public void setScreen_9(Screen_9 var1) {
      this.screen_9 = var1;
   }

   public PlayerEmotes() {
      super(PLAYEREMOTES, KOLESO_EMOTSIY, Category.MISC);
      this.emoteMenu = new IntegerSetting(EMOTE_MENU, 66);
      this.keepWhileMoving = new CheckboxSetting(KEEP_WHILE_MOVING, false);
      this.vidimost = new MultiChoiceSetting(VIDIMOST, new ModuleOption(ALL), new ModuleOption(ONLY_PATI));
      this.eventListener = this::onKeyInput;
      this.eventListener2 = this::renderScreen;
      this.addSettings(this.emoteMenu, this.keepWhileMoving, this.vidimost);
      PartySessionManager.getManager().start(this::isEnabled, () -> this.vidimost.matchesOption(ONLY_PATI2), this.keepWhileMoving::getValue);
   }

   @Override
   public void onDisable() {
      PartySessionManager.getManager().reset();
      if (mc.gui.screen() instanceof Screen_9 var1) {
         var1.finish(false);
      }

      this.screen_9 = null;
   }

   private void renderScreen(Render2DEvent var1) {
      if (this.screen_9 != null && var1.getGraphics() != null) {
         if (this.screen_9.renderClosing(var1.getGraphics())) {
            this.screen_9 = null;
         }
      }
   }
}
