package dev.dimasik.client.system;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class LuaAnimationModel {
   private static HandRenderData handRenderData = new HandRenderData(
      false,
      0.0F,
      Minecraft.getInstance().player,
      InteractionHand.MAIN_HAND,
      false,
      EmbeddedPackInitializer.value3,
      0.0F,
      0.0F,
      0.0F,
      false,
      false,
      false,
      false,
      false,
      false,
      ItemStack.EMPTY
   );
   private final Globals globals;
   private final LuaValue luaValue;
   private boolean enabled = true;
   private final PoseApi poseApi = new PoseApi();
   private final ItemHelper itemHelper = new ItemHelper();
   private final ItemApi itemApi = new ItemApi();
   private final ItemTagHelper itemTagHelper = new ItemTagHelper();
   private final PlayerApi playerApi = new PlayerApi();
   private final EasingApi easingApi = new EasingApi();
   private final KeyState keyState = new KeyState();
   private static final String M = "M";
   private static final String I = "I";
   private static final String ITEMS = "Items";
   private static final String TAGS = "Tags";
   private static final String P = "P";
   private static final String EASINGS = "Easings";
   private static final String KEYBINDMANAGER = "KeyBindManager";
   private static final String REGISTRY = "registry";
   private static final String ANIMATOR = "animator";
   private static final String DEBUGGER = "debugger";
   private static final String DATA = "data";
   private static final String HMI_LUA_RUNTIME = "HMI Lua Runtime error!";

   public LuaAnimationModel(String var1) throws IOException {
      this.globals = GlobalsHolder.getGlobalsHolder().globals;
      this.globals.set(M, LuaMathUserdata.createUserdata(this.poseApi));
      this.globals.set(I, LuaMathUserdata.createUserdata(this.itemHelper));
      this.globals.set(ITEMS, LuaMathUserdata.createUserdata(this.itemApi));
      this.globals.set(TAGS, LuaMathUserdata.createUserdata(this.itemTagHelper));
      this.globals.set(P, LuaMathUserdata.createUserdata(this.playerApi));
      this.globals.set(EASINGS, LuaMathUserdata.createUserdata(this.easingApi));
      this.globals.set(KEYBINDMANAGER, LuaMathUserdata.createUserdata(this.keyState));
      this.globals.set(REGISTRY, LuaMapUserdata.create(GlobalStateCache.map7));
      this.globals.set(ANIMATOR, CoerceJavaToLua.coerce(GlobalStateCache.animation));
      this.globals.set(DEBUGGER, CoerceJavaToLua.coerce(GlobalStateCache.scriptStringList));
      this.globals.set(DATA, CoerceJavaToLua.coerce(handRenderData));
      this.luaValue = this.globals.load(var1);
   }

   public void applyAnimation(HandRenderData var1, ItemStack var2, AbstractClientPlayer var3, ItemTransformAnimation var4) {
      if (this.enabled) {
         handRenderData.copyFrom(var1);

         try {
            this.luaValue.call();
         } catch (Exception var6) {
            System.err.println(var6.getMessage() + "");
            SystemToast.addOrUpdate(
               Minecraft.getInstance().gui.toastManager(), SystemToastId.PACK_LOAD_FAILURE, Component.literal(HMI_LUA_RUNTIME), Component.literal(var6.getMessage())
            );
            this.enabled = false;
         }
      }
   }
}
