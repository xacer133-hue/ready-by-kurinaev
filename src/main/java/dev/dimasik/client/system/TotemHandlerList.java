package dev.dimasik.client.system;

import dev.dimasik.client.module.combat.AutoTotem;
import java.util.concurrent.CopyOnWriteArrayList;

public class TotemHandlerList extends CopyOnWriteArrayList<TotemHandler> {
   public TotemHandlerList(AutoTotem var1) {
      this.add(new GoldenHearts());
      this.add(new FallHud());
      this.add(new TargetAlertHud());
      this.add(new TntAlert());
      this.add(new ArmorHud());
      this.add(new AnchorItemOption());

      for (TotemHandler var3 : this) {
         var3.setAutoTotem(var1);
      }
   }

   public boolean hasActiveHandler() {
      for (TotemHandler var2 : this) {
         if (var2.shouldPlaceAnchor()) {
            return true;
         }
      }

      return false;
   }
}
