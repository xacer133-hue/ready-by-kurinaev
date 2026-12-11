package dev.dimasik.client.system;

public class AttackProperties {
   @FieldName("canDamage")
   public boolean enabled;
   @FieldName("canKnockback")
   public boolean enabled2;
   @FieldName("canDismount")
   public boolean enabled3;
   @FieldName("hitImpact")
   public boolean enabled4;

   public AttackProperties(boolean var1, boolean var2, boolean var3, boolean var4) {
      this.enabled = var1;
      this.enabled2 = var2;
      this.enabled3 = var3;
      this.enabled4 = var4;
   }
}
