package dev.dimasik.client.system;

import com.google.gson.JsonObject;

public final class LinkEntry {
   private final String text;
   private final String text2;
   private static final String LABEL = "label";
   private static final String URL = "url";

   public static boolean isBlank(String var0) {
      return var0 == null || var0.isBlank();
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(LABEL, this.text);
      var1.addProperty(URL, this.text2);
      return var1;
   }

   public String getText() {
      return this.text;
   }

   public boolean isNotLink() {
      return !isBlank(this.text) && !isBlank(this.text2);
   }

   public String getText2() {
      return this.text2;
   }

   public LinkEntry(String var1, String var2) {
      this.text = var1;
      this.text2 = var2;
   }
}
