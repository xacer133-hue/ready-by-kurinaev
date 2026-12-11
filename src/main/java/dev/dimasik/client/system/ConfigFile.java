package dev.dimasik.client.system;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import org.slf4j.LoggerFactory;

public abstract class ConfigFile {
   private final String text;
   private final String text2;
   private final File file;
   private final File file2;
   private static final String CONF = ".conf";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String SYSTEMDRIVE2 = "SystemDrive";
   private static final String COULD_NOT_LOAD = "Could not load config {}";

   protected final Path getPath() {
      return this.file2.toPath();
   }

   private void ensureDirectory() {
      if (!this.file.exists()) {
         boolean var1 = this.file.mkdirs();
         if (!var1) {
            System.out.println(this.file.getAbsolutePath() + "");
         }
      }
   }

   public ConfigFile(String var1, String var2) {
      this.text2 = CONF;
      String var3 = System.getenv(SYSTEMDRIVE) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(SYSTEMDRIVE2);
      this.file = new File(var3 + "", var1);
      this.file2 = new File(this.file, var2 + "");
      this.text = var2;
   }

   protected String read() {
      String var1 = "";

      try {
         var1 = Files.readString(this.file2.toPath());
      } catch (Exception var3) {
         System.out.println(var3.getMessage());
      }

      return var1;
   }

   protected abstract void save2();

   protected abstract void loadAccounts();

   protected void writeJson(JsonObject var1) {
      String var2 = new GsonBuilder().setPrettyPrinting().create().toJson(var1);

      try {
         Files.writeString(this.file2.toPath(), var2);
      } catch (Exception var4) {
         System.out.println(var4.getMessage());
      }
   }

   public void save() {
      this.ensureDirectory();

      try {
         this.save2();
         if (this instanceof ModuleConfig) {
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager3().setText(this.text);
         }
      } catch (Exception var2) {
         System.out.println(var2.getMessage());
      }
   }

   public void load() {
      this.ensureDirectory();

      try {
         this.loadAccounts();
      } catch (Exception var2) {
         LoggerFactory.getLogger(ConfigFile.class).error(COULD_NOT_LOAD, this.file2, var2);
      }
   }
}
