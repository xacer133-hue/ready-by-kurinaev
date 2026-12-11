package dev.dimasik.client.system;

import java.util.function.Consumer;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class LuaParticleCallback implements Consumer<ScriptedParticle> {
   private final LuaFunction luaFunction;

   public LuaParticleCallback(LuaFunction var1) {
      this.luaFunction = var1;
   }

   @Override
   public void accept(ScriptedParticle var1) {
      this.invoke(var1);
   }

   public void invoke(ScriptedParticle var1) {
      try {
         this.luaFunction.call(CoerceJavaToLua.coerce(var1));
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
