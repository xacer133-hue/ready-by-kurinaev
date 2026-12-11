package dev.dimasik.client.system;

import java.util.concurrent.CopyOnWriteArrayList;

public class NameList extends CopyOnWriteArrayList<String> {
   public boolean containsIgnoreCase(String var1) {
      return var1 != null && this.stream().anyMatch(var1::equalsIgnoreCase);
   }
}
