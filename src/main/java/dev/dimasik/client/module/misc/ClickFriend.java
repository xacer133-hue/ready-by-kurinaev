package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.entity.player.Player;

public class ClickFriend extends Module {
   private final IntegerSetting bind;
   private final EventListener<KeyInputEvent> eventListener;
   private static final String CLICKFRIEND = "ClickFriend";
   private static final String BIND = "Bind";

   public ClickFriend() {
      super(CLICKFRIEND, "", Category.MISC);
      this.bind = new IntegerSetting(BIND, -1);
      this.eventListener = this::onKeyInput;
      this.addSettings(this.bind);
   }

   public void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1 && var1.getCount() == this.bind.getValue() && mc.crosshairPickEntity instanceof Player var2) {
         String var4 = var2.getGameProfile().name();
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var4)) {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().removeIf(var1x -> var1x.getText().equalsIgnoreCase(var4));
         } else {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().addAlias(var4, null);
         }

         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getFriendConfig().save();
      }
   }
}
