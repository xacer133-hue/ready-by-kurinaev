package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.SwingAnimations;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.PackRepository;

public final class EmbeddedPackState {
   private static final String HOLDMYITEMS_PACK_TEST = "holdmyitems:pack_test";
   private static boolean enabled;
   private static Boolean booleanValue;
   private static final String HMI = "HMI";
   private static final String HOLDMYITEMS_PACK_TEST2 = "holdmyitems:pack_test";
   private static final String HOLDMYITEMS_PACK_TEST3 = "holdmyitems:pack_test";
   private static final String HOLDMYITEMS_PACK_TEST4 = "holdmyitems:pack_test";
   private static final String HOLDMYITEMS_PACK_TEST5 = "holdmyitems:pack_test";

   public static boolean isSwingAnimationEnabled() {
      DimasikClient var0 = DimasikClient.getDimasikClient();
      if (var0 != null && var0.getClientManagerRegistry() != null && var0.getClientManagerRegistry().getManager() != null) {
         SwingAnimations var1 = var0.getClientManagerRegistry().getManager().getSwingAnimations();
         return var1 != null && var1.isEnabled() && var1.svingi.matchesOption(HMI);
      } else {
         return false;
      }
   }

   public static void update() {
      if (enabled) {
         Minecraft var0 = Minecraft.getInstance();
         PackRepository var1 = var0.getResourcePackRepository();
         boolean var2 = isSwingAnimationEnabled();
         if (booleanValue == null || booleanValue != var2) {
            booleanValue = var2;
            boolean var3 = var1.getSelectedIds().contains(HOLDMYITEMS_PACK_TEST2);
            if (var3 != var2) {
               ArrayList var4 = new ArrayList(var1.getSelectedIds());
               if (var2) {
                  if (!var4.contains(HOLDMYITEMS_PACK_TEST3)) {
                     var4.add(HOLDMYITEMS_PACK_TEST4);
                  }
               } else {
                  var4.remove(HOLDMYITEMS_PACK_TEST5);
               }

               var1.setSelected(var4);
               var0.reloadResourcePacks();
            }
         }
      }
   }

   private EmbeddedPackState() {
   }

   public static void initPack() {
      if (!enabled) {
         enabled = true;
         new EmbeddedPackInitializer().onInitialize();
      }
   }
}
