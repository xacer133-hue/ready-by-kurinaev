package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.minecraft.client.Minecraft;

public class ConfigManager extends ArrayList<ConfigFile> {
   private String text;
   private final ModuleConfig moduleConfig;
   private final SwingAnimationConfig swingAnimationConfig;
   private final MacroConfig macroConfig;
   private final FriendConfig friendConfig;
   private final ChestStealerConfig chestStealerConfig;
   private final HeadSwapConfig headSwapConfig;
   private final InventorySortConfig inventorySortConfig;
   private final BlockEspConfig blockEspConfig;
   private final HudConfig hudConfig;
   private final ThemeSettings themeSettings;
   private final SoundpadConfig soundpadConfig;
   private final ThemeConfig themeConfig;
   private final AutoJoinerConfig autoJoinerConfig;
   private final ColorThemeManager manager;
   private static final String AUTO = "auto";
   private static final String AUTO_SAVE_THREAD = "Auto Save Thread";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String SYSTEMDRIVE2 = "SystemDrive";
   private static final String DIMASIK_CONFIGS_CUSTOM = "dimasik/configs/custom";
   private static final String CREATED_CONFIGS_FOLDER = "Created configs folder.";
   private static final String FAILED_CREATE_CONFIGS = "Failed to create configs folder.";
   private static final String CONF = ".conf";

   @Generated
   public SoundpadConfig getSoundpadConfig() {
      return this.soundpadConfig;
   }

   @Generated
   public FriendConfig getFriendConfig() {
      return this.friendConfig;
   }

   @Generated
   public ModuleConfig getModuleConfig() {
      return this.moduleConfig;
   }

   @Generated
   public HeadSwapConfig getHeadSwapConfig() {
      return this.headSwapConfig;
   }

   @Generated
   public ChestStealerConfig getChestStealerConfig() {
      return this.chestStealerConfig;
   }

   public void loadAsync() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.getResourceManager() != null) {
         var1.execute(this::saveAll);
      } else {
         ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var1x -> var1x.execute(this::saveAll));
      }
   }

   @Generated
   public HudConfig getHudConfig() {
      return this.hudConfig;
   }

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   public void loadConfig() {
      if (DimasikClient.getDimasikClient() == null
         || DimasikClient.getDimasikClient().getClientManagerRegistry() == null
         || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8() == null
         || !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
         for (ConfigFile var2 : this) {
            var2.save();
         }
      }
   }

   @Generated
   public BlockEspConfig getBlockEspConfig() {
      return this.blockEspConfig;
   }

   private void startAutoSave() {
      Thread var1 = new Thread(AUTO_SAVE_THREAD) {
         public static final String THREAD_FINISHED = "Thread finished.";

         @Override
         public void run() {
            ConfigManager.this.loadConfig();
            System.out.println(THREAD_FINISHED);
         }
      };
      Runtime.getRuntime().addShutdownHook(var1);
   }

   @Generated
   public InventorySortConfig getInventorySortConfig() {
      return this.inventorySortConfig;
   }

   public void saveAll() {
      for (ConfigFile var2 : this) {
         var2.load();
      }

      this.manager.applyTheme();
   }

   @Generated
   public ThemeConfig getThemeConfig() {
      return this.themeConfig;
   }

   @Generated
   public ColorThemeManager getManager() {
      return this.manager;
   }

   public ConfigManager(ColorThemeManager var1, SoundPadManager var2) {
      this.text = AUTO;
      this.manager = var1;
      this.moduleConfig = new ModuleConfig();
      this.swingAnimationConfig = new SwingAnimationConfig();
      this.macroConfig = new MacroConfig();
      this.friendConfig = new FriendConfig();
      this.chestStealerConfig = new ChestStealerConfig();
      this.headSwapConfig = new HeadSwapConfig();
      this.inventorySortConfig = new InventorySortConfig();
      this.blockEspConfig = new BlockEspConfig();
      this.hudConfig = new HudConfig();
      this.themeSettings = new ThemeSettings(var1);
      this.soundpadConfig = new SoundpadConfig(var2);
      this.themeConfig = new ThemeConfig();
      this.autoJoinerConfig = new AutoJoinerConfig();
      this.add(this.themeSettings);
      this.add(this.moduleConfig);
      this.add(this.swingAnimationConfig);
      this.add(this.macroConfig);
      this.add(this.friendConfig);
      this.add(this.chestStealerConfig);
      this.add(this.headSwapConfig);
      this.add(this.inventorySortConfig);
      this.add(this.blockEspConfig);
      this.add(this.hudConfig);
      this.add(this.soundpadConfig);
      this.add(this.themeConfig);
      this.add(this.autoJoinerConfig);
      var1.setChangeCallback(this.themeSettings::save);
      var2.setCallback(this.soundpadConfig::save);
      this.startAutoSave();
   }

   @Generated
   public ThemeSettings getThemeSettings() {
      return this.themeSettings;
   }

   @Generated
   public SwingAnimationConfig getSwingAnimationConfig() {
      return this.swingAnimationConfig;
   }

   @Generated
   public AutoJoinerConfig getAutoJoinerConfig() {
      return this.autoJoinerConfig;
   }

   @Generated
   public MacroConfig getMacroConfig() {
      return this.macroConfig;
   }

   public List<String> listConfigs() {
      ArrayList var1 = new ArrayList();
      String var2 = System.getenv(SYSTEMDRIVE) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(SYSTEMDRIVE2);
      File var3 = new File(var2 + "", DIMASIK_CONFIGS_CUSTOM);
      if (!var3.exists()) {
         if (var3.mkdirs()) {
            System.out.println(CREATED_CONFIGS_FOLDER);
         } else {
            System.out.println(FAILED_CREATE_CONFIGS);
         }
      }

      File[] var4 = var3.listFiles();
      if (var4 == null) {
         return var1;
      }

      for (File var8 : var4) {
         if (var8.isFile() && var8.getName().endsWith(CONF)) {
            var1.add(var8.getName().substring(0, var8.getName().length() - 5));
         }
      }

      return var1;
   }

   @Generated
   public String getText() {
      return this.text;
   }
}
