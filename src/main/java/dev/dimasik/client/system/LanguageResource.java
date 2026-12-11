package dev.dimasik.client.system;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import lombok.Generated;

public class LanguageResource {
   private final String text;

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public LanguageResource(String var1) {
      this.text = var1;
   }

   public String loadLanguage() {
      try (InputStream var1 = this.getClass().getResourceAsStream("/lang/" + this.text)) {
         return var1 == null ? null : new String(var1.readAllBytes(), StandardCharsets.UTF_8);
      } catch (Exception var6) {
         System.out.println(var6.getMessage());
         return null;
      }
   }
}
