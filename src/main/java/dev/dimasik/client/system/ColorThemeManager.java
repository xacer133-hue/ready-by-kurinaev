package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.dimasik.client.setting.impl.ColorSetting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;

public class ColorThemeManager extends CopyOnWriteArrayList<FriendEntry> {
   private final EnumMap<ThemeColor, ColorSetting> enumMap = new EnumMap<>(ThemeColor.class);
   private final Map<String, int[]> map = new LinkedHashMap<>();
   private FriendEntry friendEntry;
   private FriendEntry friendEntry2;
   private boolean enabled;
   private int[] counts;
   private boolean enabled2;
   private Runnable runnable = () -> {};
   private static final String USER = "User";
   private static final String GOTOVYE = "Готовые";
   private static final String LISTED = "listed";
   private static final String READY = "ready";
   private static final String RAINBOW = "rainbow";
   private static final String NAME = "name";
   private static final String COLORS = "colors";
   private static final String READY2 = "ready";
   private static final String READY3 = "ready";
   private static final String RAINBOW2 = "rainbow";
   private static final String RAINBOW3 = "rainbow";
   private static final String NAME2 = "name";
   private static final String NAME3 = "name";
   private static final String LISTED2 = "listed";
   private static final String LISTED3 = "listed";
   private static final String READY4 = "Ready";
   private static final String GOTOVYE2 = "Готовые";
   private static final String COLORS2 = "colors";
   private static final String COLORS3 = "colors";
   private static final String COLORS4 = "colors";
   private static final String GOTOVYE3 = "Готовые";
   private static final String DIMASIK = "dimasik";
   private static final String OCEAN = "Ocean";
   private static final String INTERFACE = "Interface";
   private static final String INTERFACE2 = "Interface";
   private static final String OCEAN2 = "Ocean";
   private static final String OCEAN3 = "Ocean";
   private static final String GOTOVYE4 = "Готовые";

   public synchronized String getFriendText() {
      return this.friendEntry == null ? "" : this.friendEntry.getText();
   }

   public synchronized boolean isActiveTheme() {
      return this.friendEntry2 == null && this.friendEntry != null && this.friendEntry.getEnabled();
   }

   public synchronized void addPreset(List<FriendEntry> var1, String var2) {
      this.loadFriends(var1, var2, null);
   }

   public synchronized boolean hasEntry(FriendEntry var1) {
      return var1 == null ? false : this.removeFriend(var1.getText());
   }

   public synchronized boolean removeFriend2(String var1) {
      FriendEntry var2 = this.findFriend(var1);
      return var2 == null ? false : this.addFriend2(var2);
   }

   private FriendEntry getDisabledFriend() {
      FriendEntry var1 = this.findFriend(OCEAN);
      if (var1 != null && !var1.getEnabled()) {
         return var1;
      }

      for (FriendEntry var3 : this) {
         if (!var3.getEnabled()) {
            return var3;
         }
      }

      return null;
   }

   public synchronized boolean addFriend(FriendEntry var1) {
      if (var1 != null && !this.hasTheme(var1.getText())) {
         boolean var2 = super.add(var1);
         if (var2) {
            this.runIfDisabled();
         }

         return var2;
      } else {
         return false;
      }
   }

   public synchronized void updateFriendColor() {
      if (!this.enabled2 && this.friendEntry2 == null && this.friendEntry != null && this.friendEntry.getEnabled()) {
         int[] var1 = this.getThemeColors();
         this.friendEntry.setCounts(var1);
         this.counts = Arrays.copyOf(var1, var1.length);
         this.runIfDisabled();
      }
   }

   public synchronized FriendEntry addFriend(String var1, int[] var2, boolean var3) {
      String var4 = this.sanitizeName(var1);
      if (!var4.isBlank() && var2 != null) {
         if (this.friendEntry2 == null && this.friendEntry != null && this.friendEntry.getEnabled()) {
            this.applyFriendColor();
         }

         this.removeIf(var0 -> var0.getEnabled() && GOTOVYE4.equals(var0.getText2()));
         this.friendEntry2 = new FriendEntry(var4, GOTOVYE, false, var2);
         this.enabled = var3 || ColorPalette.isRainbow(var4);
         this.applyColors(var2);
         this.counts = this.getThemeColors();
         this.runIfDisabled();
         return this.friendEntry2;
      } else {
         return null;
      }
   }

   public synchronized FriendEntry getFriend(String var1) {
      return this.addFriend(var1, USER);
   }

   private String sanitizeName(String var1) {
      return var1 == null ? "" : var1.trim();
   }

   public synchronized ColorSetting getColorSetting(ThemeColor var1) {
      return this.enumMap.get(var1);
   }

   public synchronized void load(JsonObject var1) {
      if (var1 != null) {
         this.enabled2 = true;

         try {
            boolean var2 = var1.has(READY2) && var1.get(READY3).getAsBoolean();
            boolean var3 = var1.has(RAINBOW2) && var1.get(RAINBOW3).getAsBoolean();
            String var4 = var1.has(NAME2) ? var1.get(NAME3).getAsString() : "";
            String var5 = var1.has(LISTED2) ? var1.get(LISTED3).getAsString() : "";
            int[] var6 = this.parseColors(var1);
            if (!var2 || var6 == null) {
               this.friendEntry2 = null;
               this.enabled = false;
               FriendEntry var11 = this.findFriend(var5.isBlank() ? var4 : var5);
               if (var11 == null) {
                  var11 = this.findFriend(var4);
               }

               if (var11 == null) {
                  var11 = this.getDisabledFriend();
               }

               this.friendEntry = var11;
               if (var6 != null) {
                  this.applyColors(var6);
                  if (this.friendEntry != null && this.friendEntry.getEnabled()) {
                     this.friendEntry.setCounts(var6);
                  }
               } else if (this.friendEntry != null) {
                  this.applyColors(this.friendEntry.getCounts());
               }

               this.counts = this.getThemeColors();
               return;
            }

            String var7 = this.sanitizeName(var4.isBlank() ? READY4 : var4);
            this.friendEntry2 = new FriendEntry(var7, GOTOVYE2, false, var6);
            this.enabled = var3 || ColorPalette.isRainbow(var7);
            this.applyColors(var6);
            this.counts = this.getThemeColors();
         } finally {
            this.enabled2 = false;
         }
      }
   }

   public synchronized JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(LISTED, this.getFriendText());
      var1.addProperty(READY, this.friendEntry2 != null);
      var1.addProperty(RAINBOW, this.isActive());
      var1.addProperty(NAME, this.getFriendName());
      JsonArray var2 = new JsonArray();

      for (int var6 : this.getThemeColors()) {
         var2.add(var6);
      }

      var1.add(COLORS, var2);
      return var1;
   }

   public synchronized boolean addFriend2(FriendEntry var1) {
      if (var1 == null) {
         return false;
      }

      FriendEntry var2 = this.findFriend(var1.getText());
      if (var2 == null) {
         return false;
      }

      if (this.friendEntry2 == null && this.friendEntry != null && this.friendEntry.getEnabled()) {
         this.applyFriendColor();
      }

      this.friendEntry2 = null;
      this.enabled = false;
      this.friendEntry = var2;
      this.applyColors(this.friendEntry.getCounts());
      this.counts = this.getThemeColors();
      this.runIfDisabled();
      return true;
   }

   public synchronized void updateFriendColor2() {
      if (!this.enabled2 && this.friendEntry2 == null && this.friendEntry != null && this.friendEntry.getEnabled()) {
         int[] var1 = this.getThemeColors();
         if (!Arrays.equals(this.counts, var1)) {
            this.friendEntry.setCounts(var1);
            this.counts = Arrays.copyOf(var1, var1.length);
            this.runIfDisabled();
         }
      }
   }

   public synchronized List<String> getFriendNames() {
      ArrayList var1 = new ArrayList();

      for (FriendEntry var3 : this) {
         var1.add(var3.getText());
      }

      return var1;
   }

   public synchronized FriendEntry addFriend(String var1, String var2) {
      String var3 = this.sanitizeName(var1);
      if (var3.isBlank()) {
         return null;
      }

      if (this.hasTheme(var3)) {
         return null;
      }

      FriendEntry var4 = new FriendEntry(var3, var2, true, this.getThemeColors());
      boolean var5 = super.add(var4);
      if (!var5) {
         return null;
      }

      this.addFriend2(var4);
      return var4;
   }

   public synchronized boolean removeFriend(String var1) {
      FriendEntry var2 = this.findFriend(var1);
      if (var2 != null && var2.getEnabled()) {
         boolean var3 = this.friendEntry == var2;
         boolean var4 = super.remove(var2);
         if (!var4) {
            return false;
         }

         if (var3) {
            this.selectNext();
         }

         this.runIfDisabled();
         return true;
      } else {
         return false;
      }
   }

   public ColorThemeManager() {
      for (ThemeColor var4 : ThemeColor.values()) {
         this.enumMap.put(var4, new ColorSetting(var4.getText(), true, 0));
      }

      this.map.putAll(ThemeColors.getColors());
      this.loadPresets();
      this.selectNext();
      this.counts = this.getThemeColors();
   }

   private int[] getOceanColors() {
      int[] var1 = this.map.get(OCEAN2);
      return var1 != null ? var1 : ThemeColors.getColors().get(OCEAN3);
   }

   public synchronized FriendEntry findFriend(String var1) {
      if (var1 == null) {
         return null;
      }

      for (FriendEntry var3 : this) {
         if (var3.getText().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public synchronized FriendEntry getActiveFriend() {
      return this.friendEntry2 != null ? this.friendEntry2 : this.friendEntry;
   }

   private void applyFriendColor() {
      if (this.friendEntry != null && this.friendEntry.getEnabled()) {
         this.friendEntry.setCounts(this.getThemeColors());
      }
   }

   private void applyColors(int[] var1) {
      if (var1 != null) {
         ThemeColor[] var2 = ThemeColor.values();
         int[] var3 = this.getOceanColors();

         for (int var4 = 0; var4 < var2.length; var4++) {
            ColorSetting var5 = this.enumMap.get(var2[var4]);
            if (var5 != null) {
               int var6;
               if (var4 < var1.length) {
                  var6 = var1[var4];
               } else {
                  if (var3 == null || var4 >= var3.length) {
                     continue;
                  }

                  var6 = var3[var4];
               }

               if (var6 >>> 24 == 0 && INTERFACE2.equals(var2[var4].getText2()) && var3 != null && var4 < var3.length && var3[var4] >>> 24 != 0) {
                  var6 = var3[var4];
               }

               var5.setValue(var6);
            }
         }
      }
   }

   public synchronized List<FriendEntry> getEnabledFriends() {
      ArrayList var1 = new ArrayList();

      for (FriendEntry var3 : this) {
         if (var3.getEnabled()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public synchronized boolean isActive() {
      return this.enabled && this.friendEntry2 != null;
   }

   public synchronized int[] getThemeColors() {
      ThemeColor[] var1 = ThemeColor.values();
      int[] var2 = new int[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         ColorSetting var4 = this.enumMap.get(var1[var3]);
         var2[var3] = var4 == null ? 0 : var4.getValue();
      }

      return var2;
   }

   public synchronized void applyTheme() {
      int[] var1 = this.getOceanColors();
      if (var1 != null) {
         ThemeColor[] var2 = ThemeColor.values();
         boolean var3 = false;

         for (int var4 = 0; var4 < var2.length; var4++) {
            if (INTERFACE.equals(var2[var4].getText2())) {
               ColorSetting var5 = this.enumMap.get(var2[var4]);
               if (var5 != null && var5.getValue() >>> 24 == 0) {
                  int var6 = var4 < var1.length ? var1[var4] : 0;
                  if (var6 >>> 24 != 0) {
                     var5.setValue(var6);
                     var3 = true;
                  }
               }
            }
         }

         if (var3) {
            this.counts = this.getThemeColors();
            if (this.friendEntry != null && this.friendEntry.getEnabled()) {
               this.friendEntry.setCounts(this.counts);
            }

            this.runIfDisabled();
         }
      }
   }

   public synchronized void runIfDisabled() {
      if (!this.enabled2) {
         this.runnable.run();
      }
   }

   private void loadPresets() {
      for (Entry var2 : this.map.entrySet()) {
         super.add(new FriendEntry((String)var2.getKey(), DIMASIK, false, (int[])var2.getValue()));
      }
   }

   public synchronized boolean hasSecondaryFriend() {
      return this.friendEntry2 != null;
   }

   public synchronized boolean hasTheme(String var1) {
      return this.findFriend(var1) != null;
   }

   private int[] parseColors(JsonObject var1) {
      if (var1 != null && var1.has(COLORS2) && var1.get(COLORS3).isJsonArray()) {
         JsonArray var2 = var1.getAsJsonArray(COLORS4);
         int[] var3 = new int[var2.size()];

         for (int var4 = 0; var4 < var2.size(); var4++) {
            var3[var4] = var2.get(var4).getAsInt();
         }

         return var3;
      } else {
         return null;
      }
   }

   private void selectNext() {
      this.friendEntry2 = null;
      this.enabled = false;
      FriendEntry var1 = this.getDisabledFriend();
      this.friendEntry = var1;
      if (var1 != null) {
         this.applyColors(var1.getCounts());
      }

      this.counts = this.getThemeColors();
   }

   public synchronized FriendEntry createFriend(String var1, int[] var2) {
      return this.addFriend(var1, var2, ColorPalette.isRainbow(var1));
   }

   public synchronized void setChangeCallback(Runnable var1) {
      this.runnable = var1 == null ? () -> {} : var1;
   }

   public synchronized void loadFriends(List<FriendEntry> var1, String var2, JsonObject var3) {
      this.enabled2 = true;
      this.removeIf(FriendEntry::getEnabled);
      if (var1 != null) {
         for (FriendEntry var5 : var1) {
            if (var5 != null && var5.getEnabled() && !GOTOVYE3.equals(var5.getText2()) && !this.hasTheme(var5.getText())) {
               super.add(var5);
            }
         }
      }

      this.friendEntry2 = null;
      this.enabled = false;
      FriendEntry var6 = this.findFriend(var2);
      if (var6 == null) {
         var6 = this.getDisabledFriend();
      }

      this.friendEntry = var6;
      if (this.friendEntry != null) {
         this.applyColors(this.friendEntry.getCounts());
      }

      this.counts = this.getThemeColors();
      this.enabled2 = false;
      if (var3 != null) {
         this.load(var3);
      }

      this.applyTheme();
   }

   public synchronized String getFriendName() {
      FriendEntry var1 = this.getActiveFriend();
      return var1 == null ? "" : var1.getText();
   }
}
