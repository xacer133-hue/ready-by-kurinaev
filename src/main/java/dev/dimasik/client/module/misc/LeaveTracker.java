package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.EntityLeaveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import net.minecraft.ChatFormatting;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.scores.PlayerTeam;

public final class LeaveTracker extends Module {
   private final EventListener<EntityLeaveEvent> eventListener = this::onEntityLeave;
   private static final String LEAVETRACKER = "LeaveTracker";
   private static final String OTSLEZHIVAET_COORDINATES_KOTORYKH = "Отслеживает координаты, на которых пропадают дальние игроки";
   private static final float TEXT_12 = 250.0F;
   private static final String CIT = "CIT-";
   private static final String ZAMECHEN_KOORDINATAKH = " замечен на координатах ";

   public LeaveTracker() {
      super(LEAVETRACKER, OTSLEZHIVAET_COORDINATES_KOTORYKH, Category.MISC);
   }

   private void onEntityLeave(EntityLeaveEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (var1.getEntity() instanceof AbstractClientPlayer var2) {
            if (!(var2 instanceof LocalPlayer) && var2 != mc.player) {
               if (!(mc.player.distanceTo(var2) < TEXT_12)) {
                  String var9 = var2.getGameProfile().name();
                  if (var9 != null && !var9.isBlank() && !var9.contains(CIT)) {
                     int var4 = (int)var2.getX();
                     int var5 = (int)var2.getY();
                     int var6 = (int)var2.getZ();
                     PlayerTeam var7 = var2.getTeam();
                     MutableComponent var8 = Component.empty();
                     if (var7 != null) {
                        var8.append(var7.getPlayerPrefix());
                     }

                     var8.append(Component.literal(var9));
                     if (var7 != null) {
                        var8.append(var7.getPlayerSuffix());
                     }

                     var8.append(Component.literal(ZAMECHEN_KOORDINATAKH).withStyle(ChatFormatting.GRAY));
                     var8.append(Component.literal("" + var4 + var5 + var6).withStyle(ChatFormatting.WHITE));
                     ChatUtil.sendChatMessage(var8);
                  }
               }
            }
         }
      }
   }
}
