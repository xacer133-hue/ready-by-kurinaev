package dev.dimasik.client.system;

import com.viaversion.viafabricplus.ViaFabricPlus;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import dev.dimasik.client.DimasikClient;
import lombok.Generated;

public final class ProtocolVersionResolver {
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private ProtocolVersionResolver() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static ProtocolVersion getTargetVersion() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getViaFabricPlusDetector().getEnabled() ? ViaFabricPlus.getImpl().getTargetVersion() : null;
   }
}
