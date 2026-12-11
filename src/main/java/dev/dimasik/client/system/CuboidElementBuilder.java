package dev.dimasik.client.system;

import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import net.minecraft.client.resources.model.cuboid.CuboidModelElement;
import net.minecraft.core.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class CuboidElementBuilder {
   private static final float TEXT_1 = 0.001F;
   private static final float value = 1.0E-4F;
   private static final float TEXT_2 = 0.001F;
   private static final float value2 = 1.0E-4F;
   private static final float TEXT_3 = 0.001F;
   private static final float TEXT_4 = 0.001F;
   private static final float value3 = 1.0E-4F;
   private static final float TEXT_5 = 0.001F;
   private static final float TEXT_6 = 0.001F;
   private static final float value4 = 1.0E-4F;
   private static final float TEXT_7 = 0.001F;
   private static final float TEXT_8 = 0.001F;
   private static final float value5 = 1.0E-4F;
   private static final float TEXT_9 = 0.001F;
   private static final float value6 = 1.0E-4F;
   private static final float TEXT_10 = 0.001F;
   private static final float TEXT_11 = 0.001F;
   private static final float value7 = 1.0E-4F;
   private static final float TEXT_12 = 0.001F;
   private static final float TEXT_13 = 0.001F;
   private static final float value8 = 1.0E-4F;
   private static final float TEXT_14 = 0.001F;
   private static final float TEXT_15 = 0.001F;
   private static final float value9 = 1.0E-4F;
   private static final float TEXT_16 = 0.001F;
   private static final float TEXT_17 = 0.001F;

   private CuboidElementBuilder() {
   }

   public static void mergeFaces(List<CuboidModelElement> var0) {
      ListIterator var1 = var0.listIterator();

      while (var1.hasNext()) {
         CuboidModelElement var2 = (CuboidModelElement)var1.next();
         Set var3 = var2.faces().keySet();
         if (var3.size() == 1) {
            Direction var4 = (Direction)var3.iterator().next();
            if (var4 == Direction.DOWN || var4 == Direction.UP || var4 == Direction.NORTH || var4 == Direction.SOUTH) {
               Vector3fc var5 = var2.from();
               Vector3fc var6 = var2.to();
               Vector3f var7 = new Vector3f(var5);
               Vector3f var8 = new Vector3f(var6);
               inflate(var7, var8, var4);
               var1.set(new CuboidModelElement(var7, var8, var2.faces(), var2.rotation(), var2.shade(), var2.lightEmission()));
            }
         }
      }
   }

   public static void inflate(Vector3f var0, Vector3f var1, Direction var2) {
      switch (var2) {
         case DOWN:
            var0.set(var0.x() - TEXT_2, var0.y() - value2, var0.z() - TEXT_3);
            var1.set(var1.x() + TEXT_4, var1.y() - value3, var1.z() + TEXT_5);
            break;
         case UP:
            var0.set(var0.x() - TEXT_6, var0.y() + value4, var0.z() - TEXT_7);
            var1.set(var1.x() + TEXT_8, var1.y() + value5, var1.z() + TEXT_9);
            break;
         case NORTH:
            var0.set(var0.x() - value6, var0.y() + TEXT_10, var0.z() - TEXT_11);
            var1.set(var1.x() - value7, var1.y() - TEXT_12, var1.z() + TEXT_13);
            break;
         case SOUTH:
            var0.set(var0.x() + value8, var0.y() + TEXT_14, var0.z() - TEXT_15);
            var1.set(var1.x() + value9, var1.y() - TEXT_16, var1.z() + TEXT_17);
      }
   }
}
