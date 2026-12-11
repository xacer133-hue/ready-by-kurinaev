package dev.dimasik.client.system;

import java.util.Arrays;
import lombok.Generated;

public class FriendEntry {
   private final String text;
   private final String text2;
   private final boolean enabled;
   private int[] counts;
   private static final String UNKNOWN = "Unknown";

   public void setCounts(int[] var1) {
      this.counts = Arrays.copyOf(var1, var1.length);
   }

   public FriendEntry(String var1, String var2, boolean var3, int[] var4) {
      this.text = var1;
      this.text2 = var2 == null ? UNKNOWN : var2;
      this.enabled = var3;
      this.counts = Arrays.copyOf(var4, var4.length);
   }

   public int[] getColors() {
      return Arrays.copyOf(this.counts, this.counts.length);
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   @Generated
   public int[] getCounts() {
      return this.counts;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }
}
