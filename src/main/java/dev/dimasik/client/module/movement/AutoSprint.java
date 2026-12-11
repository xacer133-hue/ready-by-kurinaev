package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.ClickGuiScreen;

public class AutoSprint extends Module {
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private static final String AUTOSPRINT = "AutoSprint";
   private static final String AVTOMATICHESKI_VKLYUCHAET_MODE = "Автоматически включает режим бега";
   private static final String GRIM = "Grim";

   public AutoSprint() {
      super(AUTOSPRINT, AVTOMATICHESKI_VKLYUCHAET_MODE, Category.MOVEMENT);
   }

   public void onTick(PlayerTickEvent var1) {
      if (this.shouldSprint()) {
         mc.options.keySprint.setDown(true);
      } else {
         mc.options.keySprint.setDown(false);
         mc.player.setSprinting(false);
      }
   }

   private boolean shouldSprint() {
      boolean var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().isEnabled() && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() != null;
      boolean var2 = mc.player.isInWater() || mc.player.isSuppressingSlidingDownLadder() || mc.player.isInLava();
      boolean var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().isEnabled()
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getObkhod().matchesOption(GRIM)
         && mc.gui.screen() != null
         && !(mc.gui.screen() instanceof ClickGuiScreen);
      boolean var4 = mc.player.onGround() || !var1;
      boolean var5 = mc.player.getAbilities().flying;
      return !var3 && (var4 || var5 || var2);
   }
}
