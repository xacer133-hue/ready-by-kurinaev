package dev.dimasik.client.system;

import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public class TextInputField {
   private final TextInputField.TextFieldType textFieldType;
   private Runnable runnable = null;
   private Runnable runnable2 = null;
   private boolean enabled = false;
   private boolean enabled2 = false;
   private String text = "";
   private static final String TEXT_1 = ".";
   private static final String TEXT_2 = ",";

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Generated
   public TextInputField.TextFieldType getTextFieldType() {
      return this.textFieldType;
   }

   @Generated
   public Runnable getRunnable2() {
      return this.runnable2;
   }

   public TextInputField(TextInputField.TextFieldType var1) {
      this.textFieldType = var1;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   public float parseFloatOr(float var1) {
      try {
         return Float.parseFloat(this.text);
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   public void onKeyInput(int var1) {
      if (this.enabled) {
         if (var1 == 341) {
            this.enabled2 = true;
         } else if (!this.text.isEmpty() && var1 == 259) {
            this.text = this.text.substring(0, this.text.length() - 1);
         } else if (var1 == 257 || var1 == 256) {
            this.enabled = false;
            this.runCallback();
         }
      }
   }

   public void setRunnable(Runnable var1) {
      this.runnable = var1;
   }

   @Generated
   public Runnable getRunnable() {
      return this.runnable;
   }

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   public void handleClick(float var1, float var2, float var3, float var4, float var5, float var6, String var7, int var8) {
      if (WorldToScreen.isPointInRect(var1, var2, var3, var4, var5, var6) && var8 == 0) {
         this.text = var7;
         this.enabled = true;
         this.runnable2 = this.runnable;
      } else {
         this.runCallback();
         this.enabled = false;
      }
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public void typeText(String var1) {
      if (this.enabled) {
         if (this.textFieldType == TextInputField.TextFieldType.NUMBER) {
            if (StringUtils.isNumeric(var1)) {
               this.text = this.text + var1;
            } else if (var1.equals(TEXT_1) || var1.equals(TEXT_2)) {
               this.text = this.text + "";
            }
         } else if (this.textFieldType == TextInputField.TextFieldType.STRING) {
            this.text = this.text + var1;
         }
      }
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   public void handleKey(int var1) {
      if (this.enabled) {
         if (var1 == 341) {
            this.enabled2 = false;
         }
      }
   }

   private void runCallback() {
      if (this.runnable2 != null) {
         this.runnable2.run();
         this.runnable2 = null;
      }
   }

   public enum TextFieldType {
      NUMBER,
      STRING;
   }
}
