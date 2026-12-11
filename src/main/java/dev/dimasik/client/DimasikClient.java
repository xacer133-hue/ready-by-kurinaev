package dev.dimasik.client;

import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.system.RussianLanguage;
import dev.dimasik.client.system.DebugMessageEvent;
import dev.dimasik.client.system.ClickGuiManager;
import dev.dimasik.client.system.MessageCommand;
import dev.dimasik.client.system.SystemRegistry;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.LanguageLoader;
import dev.dimasik.client.system.Configurable;
import dev.dimasik.client.system.RoleBadges;
import dev.dimasik.client.system.IrcConnection;
import dev.dimasik.client.system.IrcMessenger;
import dev.dimasik.client.system.EventBus;
import dev.dimasik.client.system.IrcPartyManager;
import lombok.Generated;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class DimasikClient {
   private static DimasikClient dimasikClient;
   private final ClientManagerRegistry clientManagerRegistry;
   private final SystemRegistry systemRegistry;
   private final EventBus eventBus;
   private final ClickGuiManager manager;
   private static final String JOLD1K1 = "jold1k1";
   private static final String TEXT_1 = "217.60.245.54";
   private static final String DIMASIK = "dimasik";
   private static final String INITED = "Inited!";

   @Generated
   public ClientManagerRegistry getClientManagerRegistry() {
      return this.clientManagerRegistry;
   }

   public void init() {
      this.clientManagerRegistry.getManager3().loadAsync();
   }

   @Generated
   public EventBus getEventBus() {
      return this.eventBus;
   }

   @Generated
   public SystemRegistry getSystemRegistry() {
      return this.systemRegistry;
   }

   @Generated
   public ClickGuiManager getManager() {
      return this.manager;
   }

   public DimasikClient() {
      dimasikClient = this;
      LanguageLoader.loadLanguage();
      this.eventBus = new EventBus();
      this.clientManagerRegistry = new ClientManagerRegistry();
      this.systemRegistry = new SystemRegistry();
      this.manager = new ClickGuiManager();
      Object var10004 = null;
      var10004 = null;
      IrcConnection var1 = new IrcConnection(TEXT_1, 4892, "ready by kurinaev", DIMASIK, false);
      var1.getManagerBundle().getLanguageFileLoader().setLanguage(new RussianLanguage());
      IrcPartyManager.getManager().initialize();
      IrcMessenger.getIrcMessenger().init();
      Configurable.registerHandler(MessageCommand.class, var1x -> {
         if (this.clientManagerRegistry.getManager().getIRC().isEnabled()) {
            Component var2x = RoleBadges.formatWithBadge(var1x[0], var1x[2]);
            Minecraft.getInstance().execute(() -> ChatUtil.sendChatMessage(var2x));
         }
      });
      Configurable.registerHandler(DebugMessageEvent.class, var1x -> {
         if (Integer.parseInt(var1x[0]) == 1) {
            this.systemRegistry.getClientTickTracker().getQueue().add(var1x[1]);
         } else if (Integer.parseInt(var1x[0]) == 2) {
            System.out.println(var1x[1]);
         }
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> var1.close());
      var1.startConnect();
      this.init();
      System.out.println(INITED);
   }

   @Generated
   public static DimasikClient getDimasikClient() {
      return dimasikClient;
   }
}
