package dev.dimasik.client.system;

import java.io.IOException;
import java.util.ArrayList;

public class LuaApiRegistry {
   public static ArrayList<LuaPoseModel> luaPoseModelList = new ArrayList<>();
   public static ArrayList<LuaPoseModel> luaPoseModelList2 = new ArrayList<>();
   public static ArrayList<LuaPoseModel> luaPoseModelList3 = new ArrayList<>();
   public static ArrayList<LuaAnimationModel> luaAnimationModelList = new ArrayList<>();
   public static LuaPoseModel luaPoseModel;
   public static LuaPoseModel luaPoseModel2;
   public static LuaPoseModel luaPoseModel3;
   public static LuaAnimationModel luaAnimationModel;
   private static final String RETURN = "return";
   private static final String RETURN2 = "return";
   private static final String RETURN3 = "return";
   private static final String RETURN4 = "return";

   static {
      try {
         luaPoseModel = new LuaPoseModel(RETURN);
         luaPoseModel2 = new LuaPoseModel(RETURN2);
         luaPoseModel3 = new LuaPoseModel(RETURN3);
         luaAnimationModel = new LuaAnimationModel(RETURN4);
      } catch (IOException var1) {
         throw new RuntimeException(var1);
      }
   }
}
