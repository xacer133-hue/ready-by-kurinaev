package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.TeamPrefixHelper;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.UUIDUtil;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.player.Player;

public class AntiBot extends Module {
   private final MultiChoiceSetting mod;
   private final CheckboxSetting udalyatBot;
   public final List<Player> playerList;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String ANTIBOT = "AntiBot";
   private static final String IGNORIRUET_BOTS_OT = "Игнорирует ботов от античита";
   private static final String MOD = "Мод";
   private static final String MATRIX = "Matrix";
   private static final String SLOTH_AC = "Sloth AC";
   private static final String UDALYAT_BOT = "Удалять бота";
   private static final String MATRIX2 = "Matrix";
   private static final String SLOTH_AC2 = "Sloth AC";

   private void update() {
      for (Player var2 : mc.level.players()) {
         if (this.isBot(var2)) {
            this.playerList.remove(var2);
         } else if (!this.playerList.contains(var2)) {
            String var3 = this.getPlayerName(var2);
            if (var3 != null) {
               boolean var4 = !var2.getUUID().equals(UUIDUtil.createOfflinePlayerUUID(var3));
               if (var4) {
                  this.addBot(var2);
               }
            }
         }
      }
   }

   private void addBot(Player var1) {
      this.playerList.add(var1);
      if (this.udalyatBot.getValue()) {
         var1.remove(RemovalReason.DISCARDED);
      }
   }

   private void detectBots() {
      for (Player var2 : mc.level.players()) {
         if (var2 != mc.player && var2.isInvisible() && !this.playerList.contains(var2) && TeamPrefixHelper.getTeamPrefix(var2).getString().isEmpty()) {
            this.addBot(var2);
         }
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (this.mod.matchesOption(MATRIX2)) {
         this.update();
      } else if (this.mod.matchesOption(SLOTH_AC2)) {
         this.detectBots();
      }
   }

   private boolean isBot(Player var1) {
      if (var1 != null && var1.getGameProfile() != null) {
         DimasikClient var2 = DimasikClient.getDimasikClient();
         if (var2 != null && var2.getClientManagerRegistry() != null && var2.getClientManagerRegistry().getFriendList() != null) {
            String var3 = var1.getGameProfile().name();
            return var3 != null && var2.getClientManagerRegistry().getFriendList().isFriend(var3);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private String getPlayerName(Player var1) {
      return var1 != null && var1.getGameProfile() != null ? var1.getGameProfile().name() : null;
   }

   public AntiBot() {
      super(ANTIBOT, IGNORIRUET_BOTS_OT, Category.COMBAT);
      this.mod = new MultiChoiceSetting(MOD, new ModuleOption(MATRIX), new ModuleOption(SLOTH_AC));
      this.udalyatBot = new CheckboxSetting(UDALYAT_BOT, false);
      this.playerList = new ArrayList<>();
      this.eventListener = new EventListener<PlayerTickEvent>() {
         @Override
         public int getDefaultPitch() {
            return -1000;
         }

         public void onAimTarget(PlayerTickEvent var1) {
            AntiBot.this.onTick(var1);
         }
      };
      this.addSettings(this.mod, this.udalyatBot);
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (!this.playerList.isEmpty()) {
         this.playerList.clear();
      }
   }
}
