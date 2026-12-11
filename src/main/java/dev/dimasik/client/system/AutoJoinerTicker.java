package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.AutoJoiner;

public final class AutoJoinerTicker extends ClientListener {
   private static final int TEXT_1 = 40;
   private int count;
   private final EventListener<GenericEvent> eventListener = this::onTick;

   private void onTick(GenericEvent var1) {
      if (mc.level != null && mc.player != null) {
         if (++this.count >= 40) {
            this.count = 0;
            ServerType var2 = ServerType.detect();
            if (var2 != null) {
               AutoJoinerConfig var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().getAutoJoinerConfig();
               if (var2 == ServerType.HOLY_WORLD) {
                  AutoJoiner.AutoJoinTarget var5 = AutoJoiner.findTarget();
                  if (var5 != null) {
                     var3.saveTarget(var2, var5);
                  }
               } else {
                  int var4 = AutoJoiner.parseObjective();
                  if (var4 > 0) {
                     var3.setGrief(var2, var4);
                  }
               }
            }
         }
      } else {
         this.count = 0;
      }
   }
}
