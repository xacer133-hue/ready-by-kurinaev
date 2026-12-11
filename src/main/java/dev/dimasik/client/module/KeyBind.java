package dev.dimasik.client.module;

import java.util.concurrent.atomic.AtomicLong;
import lombok.Generated;

public class KeyBind {
   private static final AtomicLong atomicLong = new AtomicLong();
   private KeybindMode keybindMode;
   private int count;

   public void setKey(int var1) {
      if (this.count != var1) {
         this.count = var1;
         atomicLong.incrementAndGet();
      }
   }

   public static long getRevision() {
      return atomicLong.get();
   }

   @Generated
   public int getKey() {
      return this.count;
   }

   @Generated
   public KeyBind(KeybindMode var1, int var2) {
      this.keybindMode = var1;
      this.count = var2;
   }

   @Generated
   public void setMode(KeybindMode var1) {
      this.keybindMode = var1;
   }

   @Generated
   public KeybindMode getMode() {
      return this.keybindMode;
   }
}
