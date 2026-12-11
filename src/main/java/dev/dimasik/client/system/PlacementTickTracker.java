package dev.dimasik.client.system;

import java.util.UUID;

public final class PlacementTickTracker {
   private static final int TEXT_1 = 8;
   private UUID uUID;
   private int count = -1;
   private int count2 = -1;
   private int count3 = -1;
   private boolean enabled;

   public void reset() {
      this.uUID = null;
      this.count = this.count2 = this.count3 = -1;
      this.enabled = false;
   }

   public boolean isTracked(UUID var1) {
      return !this.enabled && this.count2 >= 0 && this.uUID != null && this.uUID.equals(var1);
   }

   public void track(UUID var1, int var2, boolean var3) {
      this.track(var1, var2, var3, var3);
   }

   public void track(UUID var1, int var2, boolean var3, boolean var4) {
      if (var1 == null || !var1.equals(this.uUID) || var2 < this.count3) {
         this.reset();
      }

      this.uUID = var1;
      this.count3 = var2;
      if (var1 != null && var4) {
         if (this.count2 < 0) {
            this.count2 = var2;
         }

         if (!this.enabled) {
            if (var3) {
               if (this.count < 0) {
                  this.count = var2;
               }

               this.enabled = var2 > this.count;
            } else {
               this.count = -1;
            }

            this.enabled = this.enabled | var2 - this.count2 >= 8;
         }
      } else {
         this.count = this.count2 = -1;
         this.enabled = false;
      }
   }

   public boolean isTracked2(UUID var1) {
      return this.enabled && this.uUID != null && this.uUID.equals(var1);
   }
}
