package dev.dimasik.client.system;

import java.util.Objects;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

public final class GroundItemEntry {
   private final Item item;
   private final Vec3 position;
   private final String text;
   private final int count;
   private final double amount;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof GroundItemEntry var2)
            ? false
            : this.count == var2.count
               && Double.compare(this.amount, var2.amount) == 0
               && Objects.equals(this.item, var2.item)
               && Objects.equals(this.position, var2.position)
               && Objects.equals(this.text, var2.text);
      }
   }

   public String getText() {
      return this.text;
   }

   public double getAmount() {
      return this.amount;
   }

   public int getCount7() {
      return this.count;
   }

   public Item getItem() {
      return this.item;
   }

   public Vec3 getPosition() {
      return this.position;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.item, this.position, this.text, this.count, this.amount);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + this.item + this.position + this.text + this.count + this.amount;
   }

   public GroundItemEntry(Item var1, Vec3 var2, String var3, int var4, double var5) {
      this.item = var1;
      this.position = var2;
      this.text = var3;
      this.count = var4;
      this.amount = var5;
   }
}
