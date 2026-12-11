package dev.dimasik.client.system;

import lombok.Generated;
import net.fabricmc.loader.api.FabricLoader;

public class ViaFabricPlusDetector {
   private boolean enabled = false;
   private static final String VIAFABRICPLUS = "viafabricplus";
   private static final String FOUND_VIAFABRICPLUS = "Found ViaFabricPlus!";

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public ViaFabricPlusDetector() {
      if (FabricLoader.getInstance().getModContainer(VIAFABRICPLUS).isPresent()) {
         System.out.println(FOUND_VIAFABRICPLUS);
         this.enabled = true;
      }

      ProxyServerHook.install();
   }
}
