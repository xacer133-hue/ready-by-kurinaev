package dev.dimasik.client.system;

import com.google.gson.JsonObject;

public final class ClickGuiConfig {
   private static boolean enabled3;
   private static boolean enabled4 = true;
   private static float value = 1.0F;
   private static int count = 2;
   private static ClickGuiConfig.ClickGuiLayoutMode clickGuiLayoutMode = ClickGuiConfig.ClickGuiLayoutMode.DEFAULT;
   private static final float TEXT_1 = 100.0F;
   private static final float TEXT_2 = 100.0F;
   private static final float TEXT_3 = 0.7F;
   private static final float TEXT_4 = 1.2F;
   private static final String LANGUAGE = "Language";
   private static final String ENGLISH = "English";
   private static final String RUSSKIY = "Русский";
   private static final String HINTS = "Hints";
   private static final String SCALE = "Scale";
   private static final String QUALITY = "Quality";
   private static final String LAYOUT = "Layout";
   private static final String LANGUAGE2 = "Language";
   private static final String ENGLISH2 = "English";
   private static final String LANGUAGE3 = "Language";
   private static final String HINTS2 = "Hints";
   private static final String HINTS3 = "Hints";
   private static final String SCALE2 = "Scale";
   private static final String SCALE3 = "Scale";
   private static final String QUALITY2 = "Quality";
   private static final String QUALITY3 = "Quality";
   private static final String LAYOUT2 = "Layout";
   private static final String LAYOUT3 = "Layout";
   private static final String LAYOUT4 = "Layout";

   public static ClickGuiConfig.ClickGuiLayoutMode getClickGuiLayoutMode() {
      return clickGuiLayoutMode;
   }

   public static int getCount() {
      return count;
   }

   public static JsonObject serialize() {
      JsonObject var0 = new JsonObject();
      var0.addProperty(LANGUAGE, enabled3 ? ENGLISH : RUSSKIY);
      var0.addProperty(HINTS, enabled4);
      var0.addProperty(SCALE, value);
      var0.addProperty(QUALITY, count);
      var0.addProperty(LAYOUT, clickGuiLayoutMode.text);
      return var0;
   }

   public static float getValue() {
      return value;
   }

   public static void setLayoutMode(ClickGuiConfig.ClickGuiLayoutMode var0) {
      clickGuiLayoutMode = var0 == null ? ClickGuiConfig.ClickGuiLayoutMode.DEFAULT : var0;
   }

   public static void setCount(int var0) {
      count = Math.clamp(var0, 0, 2);
   }

   public static void setLanguage(boolean var0) {
      enabled3 = var0;
      Translator.setEnabled(var0);
   }

   public static boolean getEnabled4() {
      return enabled4;
   }

   public static void setEnabled(boolean var0) {
      enabled4 = var0;
   }

   public static void setScale(float var0) {
      if (Float.isFinite(var0)) {
         value = Math.clamp(Math.round(var0 * TEXT_1) / TEXT_2, TEXT_3, TEXT_4);
      }
   }

   public static void load(JsonObject var0) {
      if (var0 != null) {
         if (var0.has(LANGUAGE2)) {
            setLanguage(ENGLISH2.equals(var0.get(LANGUAGE3).getAsString()));
         }

         if (var0.has(HINTS2)) {
            setEnabled(var0.get(HINTS3).getAsBoolean());
         }

         if (var0.has(SCALE2)) {
            setScale(var0.get(SCALE3).getAsFloat());
         }

         if (var0.has(QUALITY2)) {
            setCount(var0.get(QUALITY3).getAsInt());
         }

         clickGuiLayoutMode = ClickGuiConfig.ClickGuiLayoutMode.DEFAULT;
         if (var0.has(LAYOUT2) && var0.get(LAYOUT3).isJsonPrimitive()) {
            String var1 = var0.get(LAYOUT4).getAsString();

            for (ClickGuiConfig.ClickGuiLayoutMode var5 : ClickGuiConfig.ClickGuiLayoutMode.values()) {
               if (var5.text.equals(var1)) {
                  clickGuiLayoutMode = var5;
                  break;
               }
            }
         }
      }
   }

   private ClickGuiConfig() {
   }

   public static boolean getEnabled3() {
      return enabled3;
   }

   public enum ClickGuiLayoutMode {
      COMPACT("compact", "Компактный", "Compact", "\ue121", true, false),
      COMPACT_SETTINGS("compact_settings", "Компактный с настройками", "Compact with settings", "\ue122", true, true),
      FULL_SETTINGS("full_settings", "Полный с настройками", "Full with settings", "\ue123", false, true),
      DEFAULT("default", "Обычный", "Default", "\ue124", false, false);

      public final String text;
      public final String text2;
      public final String text3;
      public final String text4;
      public final boolean enabled;
      public final boolean enabled2;

      ClickGuiLayoutMode(String var3, String var4, String var5, String var6, boolean var7, boolean var8) {
         this.text = var3;
         this.text2 = var4;
         this.text3 = var5;
         this.text4 = var6;
         this.enabled = var7;
         this.enabled2 = var8;
      }

      public String getTitle() {
         return Translator.translateOrFallback(this.text2, this.text3);
      }

      public String getText4() {
         return this.text4;
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public boolean getEnabled2() {
         return this.enabled2;
      }
   }
}
