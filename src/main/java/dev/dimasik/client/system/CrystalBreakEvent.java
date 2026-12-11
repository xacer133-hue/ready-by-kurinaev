package dev.dimasik.client.system;

import lombok.Generated;

public final class CrystalBreakEvent implements EventMarker {
   private final int count;
   private boolean enabled;

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public CrystalBreakEvent(int var1) {
      this.count = var1;
   }
}
