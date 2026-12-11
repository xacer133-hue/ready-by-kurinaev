package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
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

public class LuaPoseModel {
   public static int count = 9;
   private final Globals globals;
   private final LuaValue luaValue;
   private boolean enabled = true;
   private static final HandRenderState handRenderState = new HandRenderState();
   private final PoseApi poseApi = new PoseApi();
   private final ItemHelper itemHelper = new ItemHelper();
   private final IdentifierHelper identifierHelper = new IdentifierHelper();
   private final ItemApi itemApi = new ItemApi();
   private final ItemTagHelper itemTagHelper = new ItemTagHelper();
   private final PlayerApi playerApi = new PlayerApi();
   private final EasingApi easingApi = new EasingApi();
   private final KeyState keyState = new KeyState();
   private final SoundPlayer soundPlayer = new SoundPlayer();
   private final CameraOverride cameraOverride = new CameraOverride();
   private final LuaParticleApi luaParticleApi = new LuaParticleApi();
   private static final String M = "M";
   private static final String I = "I";
   private static final String TEXTURE = "Texture";
   private static final String ITEMS = "Items";
   private static final String TAGS = "Tags";
   private static final String P = "P";
   private static final String EASINGS = "Easings";
   private static final String KEYBINDMANAGER = "KeyBindManager";
   private static final String S = "S";
   private static final String C = "C";
   private static final String PARTICLEMANAGER = "particleManager";
   private static final String SWINGSPEED = "swingSpeed";
   private static final String REGISTRY = "registry";
   private static final String RENDERASBLOCK = "renderAsBlock";
   private static final String TRANSLATEITEM = "translateItem";
   private static final String ITEMSWINGSPEED = "itemSwingSpeed";
   private static final String ANIMATOR = "animator";
   private static final String RENDERASBLOCK2 = "renderAsBlock";
   private static final String TRANSLATEITEM2 = "translateItem";
   private static final String ITEMSWINGSPEED2 = "itemSwingSpeed";
   private static final String USEDURATION = "useDuration";
   private static final String USINGITEM = "usingItem";
   private static final String DEBUGGER = "debugger";
   private static final String APPLYBLOCKROTATION = "applyBlockRotation";
   private static final String CONTEXT = "context";
   private static final String HMI_LUA_RUNTIME = "HMI Lua Runtime error!";

   public void render(
      PoseStack var1,
      boolean var2,
      HashMap<String, Object> var3,
      float var4,
      ItemStack var5,
      AbstractClientPlayer var6,
      InteractionHand var7,
      boolean var8,
      float var9,
      float var10,
      float var11,
      float var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      List<ScriptedParticle> var19
   ) {
      if (this.enabled) {
         handRenderState.set(var1, var2, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19);

         try {
            this.luaValue.invoke();
         } catch (Exception var21) {
            System.err.println(var21.getMessage() + "");
            SystemToast.addOrUpdate(
               Minecraft.getInstance().gui.toastManager(), SystemToastId.PACK_LOAD_FAILURE, Component.literal(HMI_LUA_RUNTIME), Component.literal(var21.getMessage())
            );
            this.enabled = false;
         }
      }
   }

   public LuaPoseModel(String var1) throws IOException {
      this.globals = GlobalsHolder.getGlobalsHolder().globals;
      this.globals.set(M, LuaMathUserdata.createUserdata(this.poseApi));
      this.globals.set(I, LuaMathUserdata.createUserdata(this.itemHelper));
      this.globals.set(TEXTURE, LuaMathUserdata.createUserdata(this.identifierHelper));
      this.globals.set(ITEMS, LuaMathUserdata.createUserdata(this.itemApi));
      this.globals.set(TAGS, LuaMathUserdata.createUserdata(this.itemTagHelper));
      this.globals.set(P, LuaMathUserdata.createUserdata(this.playerApi));
      this.globals.set(EASINGS, LuaMathUserdata.createUserdata(this.easingApi));
      this.globals.set(KEYBINDMANAGER, LuaMathUserdata.createUserdata(this.keyState));
      this.globals.set(S, LuaMathUserdata.createUserdata(this.soundPlayer));
      this.globals.set(C, LuaMathUserdata.createUserdata(this.cameraOverride));
      this.globals.set(PARTICLEMANAGER, LuaMathUserdata.createUserdata(this.luaParticleApi));
      this.globals.set(SWINGSPEED, LuaValue.valueOf(count));
      this.globals.set(REGISTRY, LuaMapUserdata.create(GlobalStateCache.map7));
      this.globals.set(RENDERASBLOCK, LuaMapUserdata.create(GlobalStateCache.map));
      this.globals.set(TRANSLATEITEM, LuaMapUserdata.create(GlobalStateCache.map2));
      this.globals.set(ITEMSWINGSPEED, LuaMapUserdata.create(GlobalStateCache.map4));
      this.globals.set(ANIMATOR, CoerceJavaToLua.coerce(GlobalStateCache.animation));
      this.globals.set(RENDERASBLOCK2, LuaMapUserdata.create(GlobalStateCache.map));
      this.globals.set(TRANSLATEITEM2, LuaMapUserdata.create(GlobalStateCache.map2));
      this.globals.set(ITEMSWINGSPEED2, LuaMapUserdata.create(GlobalStateCache.map4));
      this.globals.set(USEDURATION, LuaMapUserdata.create(GlobalStateCache.map5));
      this.globals.set(USINGITEM, LuaMapUserdata.create(GlobalStateCache.map6));
      this.globals.set(DEBUGGER, CoerceJavaToLua.coerce(GlobalStateCache.scriptStringList));
      this.globals.set(APPLYBLOCKROTATION, LuaMapUserdata.create(GlobalStateCache.map3));
      this.globals.set(CONTEXT, CoerceJavaToLua.coerce(handRenderState));
      this.luaValue = this.globals.load(var1);
   }
}
