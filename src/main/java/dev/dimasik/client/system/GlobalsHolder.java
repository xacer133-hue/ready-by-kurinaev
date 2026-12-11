package dev.dimasik.client.system;

import org.luaj.vm2.Globals;
import org.luaj.vm2.LoadState;
import org.luaj.vm2.compiler.LuaC;
import org.luaj.vm2.lib.Bit32Lib;
import org.luaj.vm2.lib.CoroutineLib;
import org.luaj.vm2.lib.PackageLib;
import org.luaj.vm2.lib.StringLib;
import org.luaj.vm2.lib.TableLib;
import org.luaj.vm2.lib.jse.JseBaseLib;
import org.luaj.vm2.lib.jse.JseMathLib;

public class GlobalsHolder {
   private static final GlobalsHolder globalsHolder = new GlobalsHolder();
   public final Globals globals = create();

   private static Globals create() {
      Globals var0 = new Globals();
      var0.load(new JseBaseLib());
      var0.load(new PackageLib());
      var0.load(new Bit32Lib());
      var0.load(new TableLib());
      var0.load(new StringLib());
      var0.load(new CoroutineLib());
      var0.load(new JseMathLib());
      LoadState.install(var0);
      LuaC.install(var0);
      return var0;
   }

   public static GlobalsHolder getGlobalsHolder() {
      return globalsHolder;
   }

   private GlobalsHolder() {
   }
}
