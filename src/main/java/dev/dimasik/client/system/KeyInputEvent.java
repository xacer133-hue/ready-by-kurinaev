package dev.dimasik.client.system;

import lombok.Generated;

public class KeyInputEvent implements EventMarker {
   private final int count;
   private final int count2;

   @Generated
   public int getCount2() {
      return this.count2;
   }

   @Generated
   public KeyInputEvent(int var1, int var2) {
      this.count = var1;
      this.count2 = var2;
   }

   @Generated
   public int getCount() {
      return this.count;
   }
}
