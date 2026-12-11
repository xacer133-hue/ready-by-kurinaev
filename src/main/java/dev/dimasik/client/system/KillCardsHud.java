package dev.dimasik.client.system;

public class KillCardsHud extends HudElementBase {
   private boolean enabled;
   private float value5;
   private float value22;
   private static final String KILLCARDS = "KillCards";
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 80.0F;
   private static final float TEXT_4 = 80.0F;

   @Override
   public float getScaledWidth() {
      return this.getValue3();
   }

   public KillCardsHud() {
      super(KILLCARDS, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public float getScaledValue() {
      return this.getValue4();
   }

   public boolean needsUpdate() {
      return this.enabled && (Math.abs(this.value - this.value5) > 2.0F || Math.abs(this.value2 - this.value22) > 2.0F);
   }

   public void updateLayout(float var1, float var2, float var3, float var4) {
      float var5 = this.getValue3() > 0.0F ? this.getValue3() : var3;
      float var6 = this.value + var5 * TEXT_1;
      float var7 = var1 + var3 * TEXT_2;
      boolean var8 = this.value == 0.0F && this.value2 == 0.0F || Math.abs(var6 - var7) < TEXT_3 && Math.abs(this.value2 - var2) < TEXT_4;
      boolean var9 = this.enabled && Math.abs(this.value - this.value5) < 2.0F && Math.abs(this.value2 - this.value22) < 2.0F;
      if (!this.enabled && var8 || var9) {
         this.value = var1;
         this.value2 = var2;
      }

      this.value5 = var1;
      this.value22 = var2;
      this.enabled = true;
      if (var3 > 0.0F && var4 > 0.0F) {
         this.setValue3(var3);
         this.setValue4(var4);
      } else {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      }
   }
}
