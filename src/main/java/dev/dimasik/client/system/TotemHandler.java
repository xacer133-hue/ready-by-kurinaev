package dev.dimasik.client.system;

import dev.dimasik.client.module.combat.AutoTotem;
import lombok.Generated;

public abstract class TotemHandler implements MinecraftAccess {
   protected AutoTotem autoTotem;

   public abstract boolean shouldPlaceAnchor();

   @Generated
   public void setAutoTotem(AutoTotem var1) {
      this.autoTotem = var1;
   }
}
