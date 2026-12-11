package dev.dimasik.client.system;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

public final class ViaFabricPlusPreset {
   private static final String VIAFABRICPLUS = "viafabricplus";
   private static final String DIMASIK_VIA = "dimasik-via";
   private static final String COULD_NOT_APPLY = "Could not apply default ViaFabricPlus settings";
   private static final String VIAFABRICPLUS_SETTINGS_JSON = "viafabricplus/settings.json";
   private static final String DIMASIK_DEFAULTS_26 = ".dimasik-defaults-26.2-v1.applied";
   private static final String DEFAULTS_VIAFABRICPLUS_SETTINGS = "/defaults/viafabricplus/settings.json";
   private static final String MISSING_BUNDLED_VIAFABRICPLUS = "Missing bundled ViaFabricPlus settings";
   private static final String DIMASIK_SETTINGS = ".dimasik-settings-";
   private static final String TMP = ".tmp";
   private static final String DIMASIK_VIAFABRICPLUS_PRESET = "Dimasik ViaFabricPlus preset 26.2 v1\n";

   public static void applyPreset() {
      FabricLoader var0 = FabricLoader.getInstance();
      if (var0.isModLoaded(VIAFABRICPLUS)) {
         try {
            installPreset(var0.getConfigDir());
         } catch (IOException var2) {
            LoggerFactory.getLogger(DIMASIK_VIA).warn(COULD_NOT_APPLY, var2);
         }
      }
   }

   private ViaFabricPlusPreset() {
   }

   public static synchronized void installPreset(Path var0) throws IOException {
      Path var1 = var0.resolve(VIAFABRICPLUS_SETTINGS_JSON);
      Path var2 = var1.resolveSibling(DIMASIK_DEFAULTS_26);
      if (!Files.exists(var2, LinkOption.NOFOLLOW_LINKS) || !Files.exists(var1, LinkOption.NOFOLLOW_LINKS)) {
         try (InputStream var3 = ViaFabricPlusPreset.class.getResourceAsStream(DEFAULTS_VIAFABRICPLUS_SETTINGS)) {
            if (var3 == null) {
               throw new IOException(MISSING_BUNDLED_VIAFABRICPLUS);
            }

            Files.createDirectories(var1.getParent());
            Path var4 = Files.createTempFile(var1.getParent(), DIMASIK_SETTINGS, TMP);

            try {
               Files.copy(var3, var4, StandardCopyOption.REPLACE_EXISTING);

               try {
                  Files.move(var4, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
               } catch (AtomicMoveNotSupportedException var14) {
                  Files.move(var4, var1, StandardCopyOption.REPLACE_EXISTING);
               }
            } finally {
               Files.deleteIfExists(var4);
            }

            try {
               Files.writeString(var2, DIMASIK_VIAFABRICPLUS_PRESET, StandardOpenOption.CREATE_NEW);
            } catch (FileAlreadyExistsException var13) {
            }
         }
      }
   }
}
