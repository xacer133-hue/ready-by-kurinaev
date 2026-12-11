package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;

public class TickCooldown {
   private int count = 0;

   public void reset() {
      this.count = DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount();
   }

   public boolean hasElapsed(int var1) {
      return DimasikClient.getDimasikClient().getSystemRegistry().getClientTickTracker().getCount() - this.count >= var1;
   }
}
