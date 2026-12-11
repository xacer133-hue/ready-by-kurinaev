package dev.dimasik.client.system;

import com.google.gson.JsonObject;

public class RichPresenceBuilder {
   private String text5;
   private String text6;
   private RichPresenceBuilder.RichPresenceFields richPresenceFields;
   private RichPresenceBuilder.PresenceTimestamps presenceTimestamps;

   public void setState(String var1, String var2) {
      if (this.richPresenceFields == null) {
         this.richPresenceFields = new RichPresenceBuilder.RichPresenceFields();
      }

      this.richPresenceFields.text3 = var1;
      this.richPresenceFields.text4 = var2;
   }

   public void setText6(String var1) {
      this.text6 = var1;
   }

   public void setText5(String var1) {
      this.text5 = var1;
   }

   public void setEnd(long var1) {
      if (this.presenceTimestamps == null) {
         this.presenceTimestamps = new RichPresenceBuilder.PresenceTimestamps();
      }

      this.presenceTimestamps.longValue2 = var1;
   }

   public void setDetails(String var1, String var2) {
      if (this.richPresenceFields == null) {
         this.richPresenceFields = new RichPresenceBuilder.RichPresenceFields();
      }

      this.richPresenceFields.text = var1;
      this.richPresenceFields.text2 = var2;
   }

   public void setTimestamp(long var1) {
      if (this.presenceTimestamps == null) {
         this.presenceTimestamps = new RichPresenceBuilder.PresenceTimestamps();
      }

      this.presenceTimestamps.longValue = var1;
   }

   public JsonObject build() {
      JsonObject var1 = new JsonObject();
      if (this.text5 != null) {
         var1.addProperty("details", this.text5);
      }

      if (this.text6 != null) {
         var1.addProperty("state", this.text6);
      }

      if (this.richPresenceFields != null) {
         JsonObject var2 = new JsonObject();
         if (this.richPresenceFields.text != null) {
            var2.addProperty("large_image", this.richPresenceFields.text);
         }

         if (this.richPresenceFields.text2 != null) {
            var2.addProperty("large_text", this.richPresenceFields.text2);
         }

         if (this.richPresenceFields.text3 != null) {
            var2.addProperty("small_image", this.richPresenceFields.text3);
         }

         if (this.richPresenceFields.text4 != null) {
            var2.addProperty("small_text", this.richPresenceFields.text4);
         }

         var1.add("assets", var2);
      }

      if (this.presenceTimestamps != null) {
         JsonObject var3 = new JsonObject();
         if (this.presenceTimestamps.longValue != null) {
            var3.addProperty("start", this.presenceTimestamps.longValue);
         }

         if (this.presenceTimestamps.longValue2 != null) {
            var3.addProperty("end", this.presenceTimestamps.longValue2);
         }

         var1.add("timestamps", var3);
      }

      return var1;
   }

   public static class PresenceTimestamps {
      public Long longValue;
      public Long longValue2;
   }

   public static class RichPresenceFields {
      public String text;
      public String text2;
      public String text3;
      public String text4;
   }
}
