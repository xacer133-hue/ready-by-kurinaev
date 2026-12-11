package dev.dimasik.client.system;

import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmbeddedPackInitializer implements ModInitializer {
   public static final String HOLDMYITEMS = "holdmyitems";
   public static Matrix4f matrix = new Matrix4f();
   public static Matrix4f matrix2 = new Matrix4f();
   public static float value = 0.0F;
   public static final Logger logger = LoggerFactory.getLogger(EmbeddedPackInitializer.HOLDMYITEMS3);
   public static Minecraft mc = Minecraft.getInstance();
   public static float value2 = 0.0F;
   public static float value3 = 0.0F;
   private static final String EXAMPLE = "example";
   private static final String HUD = "hud";
   private static final String HOLDMYITEMS2 = "holdmyitems";
   private static final String PACK_TEST = "pack_test";
   private static final String DIMASIK = "dimasik";
   private static final String WHAT_STARING = "What you staring at?";
   private static final String EXAMPLE_PACK = "Example Pack!";
   private static final String REGISTERED_EMBEDDED_RESOURCE = "Registered embedded resource pack: {}";
   private static final String HOLDMYITEMS3 = "holdmyitems";

   public void onInitialize() {
      ClassLoader var1 = this.getClass().getClassLoader();
      System.out.println(var1 + "");
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(EXAMPLE, HUD), (var0, var1x) -> {
         AtomicInteger var2x = new AtomicInteger(10);
         GlobalStateCache.scriptStringList.copyList().forEach(var2xx -> {
            var0.text(Minecraft.getInstance().font, var2xx, 10, var2x.get(), -1);
            var2x.addAndGet(10);
         });
         GlobalStateCache.scriptStringList.clear();
      });
      ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new LuaAnimationLoader());
      Identifier var2 = Identifier.fromNamespaceAndPath(HOLDMYITEMS2, PACK_TEST);
      FabricLoader.getInstance().getModContainer(DIMASIK).ifPresent(var1x -> {
         ResourceLoader.registerBuiltinPack(var2, var1x, Component.literal(EXAMPLE_PACK), PackActivationType.NORMAL);
         logger.info(REGISTERED_EMBEDDED_RESOURCE, var2);
      });
      logger.info(WHAT_STARING);
   }
}
