package dev.dimasik.client.system;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.InventorySort;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class InventorySortConfig extends ConfigFile {
   private static final Logger logger = LoggerFactory.getLogger(InventorySortConfig.class);
   private boolean enabled;
   private boolean enabled2;
   private static final String DIMASIK_CLIENT = "dimasik/client";
   private static final String INVENTORYSORT = "inventorysort";
   private static final String INVENTORYSORT2 = "inventorysort-";
   private static final String TMP = ".tmp";
   private static final String COULD_NOT_SAVE = "Could not save inventory presets";
   private static final String COULD_NOT_READ = "Could not read inventory presets from {}";
   private static final String INVENTORYSORT_CONF_BAK = "inventorysort.conf.bak";

   private Path getBackupPath() {
      return this.getPath().resolveSibling(INVENTORYSORT_CONF_BAK);
   }

   private InventorySort getInventorySort() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getInventorySort();
   }

   @Override
   protected void save2() {
      this.saveConfig();
   }

   public InventorySortConfig() {
      super(DIMASIK_CLIENT, INVENTORYSORT);
   }

   @Override
   protected synchronized void loadAccounts() {
      Path var1 = this.getPath();
      if (!Files.exists(var1) && !Files.exists(this.getBackupPath())) {
         this.enabled = true;
      } else {
         for (Path var5 : new Path[]{var1, this.getBackupPath()}) {
            if (Files.exists(var5)) {
               try {
                  SortPresetManager var6 = SortPresetManager.fromJson(JsonParser.parseString(Files.readString(var5)).getAsJsonObject());
                  this.getInventorySort().setManager(var6);
                  this.enabled = true;
                  this.enabled2 = var5.equals(var1);
                  return;
               } catch (Exception var7) {
                  logger.warn(COULD_NOT_READ, var5, var7);
               }
            }
         }

         this.enabled = false;
      }
   }

   public synchronized boolean saveConfig() {
      if (!this.enabled) {
         return false;
      }

      Path var1 = this.getPath();
      Path var2 = null;

      try {
         String var3 = new GsonBuilder().setPrettyPrinting().create().toJson(this.getInventorySort().toJson2());
         Files.createDirectories(var1.getParent());
         var2 = Files.createTempFile(var1.getParent(), INVENTORYSORT2, TMP);
         Files.writeString(var2, var3);
         if (this.enabled2 && Files.exists(var1)) {
            Files.copy(var1, this.getBackupPath(), StandardCopyOption.REPLACE_EXISTING);
         }

         try {
            Files.move(var2, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var15) {
            Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING);
         }

         this.enabled2 = true;
         return true;
      } catch (Exception var16) {
         logger.error(COULD_NOT_SAVE, var16);
         return false;
      } finally {
         if (var2 != null) {
            try {
               Files.deleteIfExists(var2);
            } catch (Exception var14) {
            }
         }
      }
   }
}
