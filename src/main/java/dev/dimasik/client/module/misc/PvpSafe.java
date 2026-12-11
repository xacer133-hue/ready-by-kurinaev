package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PacketSendEvent;
import dev.dimasik.mixin.BossHealthOverlayMixin_2;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;

public final class PvpSafe extends Module {
   private final EventListener<PlayerTickEvent> eventListener = this::tick;
   private final EventListener<PacketSendEvent> eventListener2 = this::onPacketSend;
   private long time;
   private static final String PVP_SAFE = "Pvp Safe";
   private static final String VO_TIME_PVP = "Во время ПВП блокирует выход с сервера и команды выхода (/hub /limbo /an /anarchy)";
   private static final String TEXT_12 = "/";
   private static final String S = "\\s+";
   private static final String HUB = "hub";
   private static final String LIMBO = "limbo";
   private static final String ANARCHY = "anarchy";
   private static final String TEXT_22 = "an";
   private static final String B_HUB_LIMBO = ".*\\b(hub|limbo|anarchy)\\b.*";
   private static final long TEXT_32 = 500L;
   private static final String PVP = "pvp";
   private static final String PVP2 = "пвп";

   private void tick(PlayerTickEvent var1) {
      this.updatePvpSafe();
   }

   private boolean isRecentlyActive() {
      this.updatePvpSafe();
      return System.currentTimeMillis() - this.time < TEXT_32;
   }

   public PvpSafe() {
      super(PVP_SAFE, VO_TIME_PVP, Category.MISC);
   }

   public static boolean isSafeServer(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase().trim();
         if (var1.startsWith(TEXT_12)) {
            var1 = var1.substring(1).trim();
         }

         String var2 = var1.split(S, 2)[0];
         return !var2.equals(HUB) && !var2.equals(LIMBO) && !var2.equals(ANARCHY) && !var2.startsWith(TEXT_22) ? var1.matches(B_HUB_LIMBO) : true;
      } else {
         return false;
      }
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (this.isRecentlyActive()) {
         String var2 = null;
         if (var1.getPacket() instanceof ServerboundChatPacket var3) {
            var2 = var3.message();
         } else if (var1.getPacket() instanceof ServerboundChatCommandSignedPacket var4) {
            var2 = var4.command();
         } else if (var1.getPacket() instanceof ServerboundChatCommandPacket var5) {
            var2 = var5.command();
         }

         if (var2 != null && isSafeServer(var2)) {
            var1.setEnabled(true);
         }
      }
   }

   public static boolean isSafe() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         PvpSafe var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getPvpSafe();
         return var0 != null && var0.isEnabled() && var0.isRecentlyActive();
      } else {
         return false;
      }
   }

   private void updatePvpSafe() {
      if (mc.gui.hud != null) {
         for (LerpingBossEvent var2 : ((BossHealthOverlayMixin_2)mc.gui.hud.getBossOverlay()).getBossBars().values()) {
            String var3 = var2.getName().getString().toLowerCase();
            if (var3.contains(PVP) || var3.contains(PVP2)) {
               this.time = System.currentTimeMillis();
               return;
            }
         }
      }
   }
}
