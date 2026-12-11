package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.Map;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaUserdata;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public final class LuaMapUserdata extends LuaUserdata {
   private final LuaValue luaValue;
   private final LuaTable luaTable = new LuaTable();
   private final Map<LuaValue, String> map = new HashMap<>();
   private static final String GET2 = "get";
   private static final String GETORDEFAULT2 = "getOrDefault";
   private static final String PUT2 = "put";

   public LuaValue get(LuaValue var1) {
      LuaValue var2 = this.luaTable.rawget(var1);
      return var2.isnil() ? this.luaValue.get(var1) : var2;
   }

   public static LuaValue create(Map<?, ?> var0) {
      return new LuaMapUserdata(var0);
   }

   public void set(LuaValue var1, LuaValue var2) {
      this.luaValue.set(var1, var2);
   }

   private String key(LuaValue var1) {
      String var2 = this.map.get(var1);
      if (var2 == null) {
         var2 = var1.tojstring();
         if (this.map.size() >= 2048) {
            this.map.clear();
         }

         this.map.put(var1, var2);
      }

      return var2;
   }

   private LuaMapUserdata(final Map<?, ?> var1) {
      super(var1);
      this.luaValue = CoerceJavaToLua.coerce(var1);
      final Map var2 = var1;
      this.luaTable
         .set(
            GET2,
            new TwoArgFunction() {
               public static final String GET = "get";

               public LuaValue call(LuaValue var1x, LuaValue var2x) {
                  return var1x.touserdata() == var1 && var2x.type() == 4
                     ? CoerceJavaToLua.coerce(var2.get(LuaMapUserdata.this.key(var2x)))
                     : LuaMapUserdata.this.luaValue.get(GET).call(var1x, var2x);
               }
            }
         );
      this.luaTable.set(GETORDEFAULT2, new ThreeArgFunction() {
         public static final String GETORDEFAULT = "getOrDefault";

         public LuaValue call(LuaValue var1x, LuaValue var2x, LuaValue var3) {
            if (var1x.touserdata() == var1 && var2x.type() == 4) {
               String var4 = LuaMapUserdata.this.key(var2x);
               Object var5 = var2.get(var4);
               if (var5 == null && !var2.containsKey(var4)) {
                  var5 = CoerceLuaToJava.coerce(var3, Object.class);
               }

               return CoerceJavaToLua.coerce(var5);
            } else {
               return LuaMapUserdata.this.luaValue.get(GETORDEFAULT).call(var1x, var2x, var3);
            }
         }
      });
      this.luaTable
         .set(
            PUT2,
            new ThreeArgFunction() {
               public static final String PUT = "put";

               public LuaValue call(LuaValue var1x, LuaValue var2x, LuaValue var3) {
                  return var1x.touserdata() == var1 && var2x.type() == 4
                     ? CoerceJavaToLua.coerce(var2.put(LuaMapUserdata.this.key(var2x), CoerceLuaToJava.coerce(var3, Object.class)))
                     : LuaMapUserdata.this.luaValue.get(PUT).call(var1x, var2x, var3);
               }
            }
         );
   }
}
