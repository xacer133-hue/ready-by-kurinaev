package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class ScriptStringList {
   private ArrayList<String> textList = new ArrayList<>();

   public static <T> ArrayList<T> deduplicate(ArrayList<T> var0) {
      LinkedHashSet var1 = new LinkedHashSet(var0);
      var0.clear();
      var0.addAll(var1);
      return var0;
   }

   public void clear() {
      this.textList.clear();
   }

   @FieldName("out")
   public void addLine(String var1) {
      this.textList.add(var1);
   }

   public ArrayList<String> copyList() {
      return deduplicate(this.textList);
   }
}
