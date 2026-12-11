package dev.dimasik.client.manager;

import dev.dimasik.client.system.ColorThemeManager;
import dev.dimasik.client.system.UnhookManager;
import dev.dimasik.client.system.FriendList;
import dev.dimasik.client.system.TargetColorRegistry;
import dev.dimasik.client.system.ViaFabricPlusDetector;
import dev.dimasik.client.system.NameList;
import dev.dimasik.client.system.TargetManager;
import dev.dimasik.client.system.HudEditor;
import dev.dimasik.client.system.SoundPadManager;
import dev.dimasik.client.system.CommandManager;
import dev.dimasik.client.system.ProxyManager;
import dev.dimasik.client.system.ManagerList;
import dev.dimasik.client.system.ConfigManager;
import lombok.Generated;

public class ClientManagerRegistry {
   private final TargetColorRegistry targetColorRegistry = new TargetColorRegistry();
   private final ModuleManager manager = new ModuleManager();
   private final CommandManager manager2 = new CommandManager();
   private final ConfigManager manager3;
   private final TargetManager manager4 = new TargetManager();
   private final FriendList friendList = new FriendList();
   private final ColorThemeManager manager5;
   private final ViaFabricPlusDetector viaFabricPlusDetector;
   private final HudEditor hudEditor;
   private final ManagerList managerList;
   private final NameList nameList = new NameList();
   private final ProxyManager manager6;
   private final SoundPadManager manager7;
   private final UnhookManager manager8;

   @Generated
   public ModuleManager getManager() {
      return this.manager;
   }

   @Generated
   public ConfigManager getManager3() {
      return this.manager3;
   }

   @Generated
   public SoundPadManager getManager7() {
      return this.manager7;
   }

   @Generated
   public FriendList getFriendList() {
      return this.friendList;
   }

   public ClientManagerRegistry() {
      this.manager5 = new ColorThemeManager();
      this.viaFabricPlusDetector = new ViaFabricPlusDetector();
      this.hudEditor = new HudEditor(
         this.manager.getHud().getTargethud(),
         this.manager.getHud().getPotions(),
         this.manager.getHud().getOtGolovy(),
         this.manager.getHud().getOtPoloski(),
         this.manager.getHud().getCountChastits(),
         this.manager.getHud().getPartiklyTarget(),
         this.manager.getHud().getZamenitSkin(),
         this.manager.getHud().getSizePvpPomoschnika(),
         this.manager.getHud().getSizeLutTrekera(),
         this.manager.getHud().getSizeIndikatoraPredmetov(),
         this.manager.getHud().getZakrepitKhotbar(),
         this.manager.getHud().getPokazPeremescheniya(),
         this.manager.getHud().getItemListSetting()
      );
      this.managerList = new ManagerList();
      this.manager7 = new SoundPadManager();
      this.manager8 = new UnhookManager();
      this.manager3 = new ConfigManager(this.manager5, this.manager7);
      this.manager.getInventorySort().setBooleanSupplier(this.manager3.getInventorySortConfig()::saveConfig);
      this.manager6 = new ProxyManager();
   }

   @Generated
   public UnhookManager getManager8() {
      return this.manager8;
   }

   @Generated
   public ViaFabricPlusDetector getViaFabricPlusDetector() {
      return this.viaFabricPlusDetector;
   }

   @Generated
   public ManagerList getManagerList() {
      return this.managerList;
   }

   @Generated
   public HudEditor getHudEditor() {
      return this.hudEditor;
   }

   @Generated
   public CommandManager getManager2() {
      return this.manager2;
   }

   @Generated
   public TargetColorRegistry getTargetColorRegistry() {
      return this.targetColorRegistry;
   }

   @Generated
   public ProxyManager getManager6() {
      return this.manager6;
   }

   @Generated
   public ColorThemeManager getManager5() {
      return this.manager5;
   }

   @Generated
   public TargetManager getManager4() {
      return this.manager4;
   }

   @Generated
   public NameList getNameList() {
      return this.nameList;
   }
}
