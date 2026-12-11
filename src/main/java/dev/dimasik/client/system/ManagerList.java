package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ManagerList extends CopyOnWriteArrayList<NamedCounter> {
   public List<String> getKeyNames() {
      ArrayList var1 = new ArrayList();

      for (NamedCounter var3 : this) {
         var1.add(KeyNameMapper.map2.get(var3.getCount()));
      }

      return var1;
   }
}
