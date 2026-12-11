package dev.dimasik.client.system;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class BaritoneBridge {
   private static final String BARITONE = "baritone";
   private static final String BARITONE2 = "baritone";
   private static final String BARITONE_API = "baritone-api";
   private static final String BARITONE_METEOR = "baritone-meteor";
   private static final String BARITONE3 = "baritone";
   private static final String GETPATHINGBEHAVIOR = "getPathingBehavior";
   private static final String CANCELEVERYTHING = "cancelEverything";
   private static final String ISACTIVE = "isActive";
   private static final String ISPAUSED = "isPaused";
   private static final String PAUSE = "pause";
   private static final String RESUME = "resume";
   private static final String GETINPUTOVERRIDEHANDLER = "getInputOverrideHandler";
   private static final String CLEARALLKEYS = "clearAllKeys";
   private static final String GETINPUTOVERRIDEHANDLER2 = "getInputOverrideHandler";
   private static final String BARITONE_API_UTILS = "baritone.api.utils.input.Input";
   private static final String SNEAK = "SNEAK";
   private static final String SETINPUTFORCESTATE = "setInputForceState";
   private static final String BARITONE_NEDOSTUPEN = "Baritone недоступен";
   private static final String BARITONE_API_PATHING = "baritone.api.pathing.goals.GoalNear";
   private static final String GETCUSTOMGOALPROCESS = "getCustomGoalProcess";
   private static final String SETGOALANDPATH = "setGoalAndPath";
   private static final String BARITONE_API_PATHING2 = "baritone.api.pathing.goals.Goal";
   private static final String BARITONE_API_PATHING3 = "baritone.api.pathing.goals.GoalBlock";
   private static final String GETCUSTOMGOALPROCESS2 = "getCustomGoalProcess";
   private static final String SETGOALANDPATH2 = "setGoalAndPath";
   private static final String BARITONE_API_PATHING4 = "baritone.api.pathing.goals.Goal";
   private static final String GETPATHINGBEHAVIOR2 = "getPathingBehavior";
   private static final String ISPATHING = "isPathing";
   private static final String BUILDERPROCESS_NEDOSTUPEN_BARITONE = "BuilderProcess недоступен (Baritone не инициализирован?)";
   private static final String BARITONE_API_SCHEMATIC = "baritone.api.schematic.ISchematic";
   private static final String NE_NAYDEN_METOD = "Не найден метод build(String, ISchematic, Vec3i)";
   private static final String WIDTHX = "widthX";
   private static final String HEIGHTY = "heightY";
   private static final String LENGTHZ = "lengthZ";
   private static final String RESET = "reset";
   private static final String INSCHEMATIC = "inSchematic";
   private static final String DESIREDSTATE = "desiredState";
   private static final String SIZE = "size";
   private static final String TOSTRING = "toString";
   private static final String HASHCODE = "hashCode";
   private static final String EQUALS = "equals";
   private static final String X = "X";
   private static final String Y = "Y";
   private static final String Z = "Z";
   private static final String AUTOBREWERSCHEMATIC = "AutoBrewerSchematic";
   private static final String ALLOWPLACE = "allowPlace";
   private static final String ALLOWBREAK = "allowBreak";
   private static final String ALLOWINVENTORY = "allowInventory";
   private static final String BUILDINLAYERS = "buildInLayers";
   private static final String LAYERORDER = "layerOrder";
   private static final String MAPARTMODE = "mapArtMode";
   private static final String OKIFWATER = "okIfWater";
   private static final String DISTANCETRIM = "distanceTrim";
   private static final String RIGHTCLICKCONTAINERONARRIVAL = "rightClickContainerOnArrival";
   private static final String BARITONE_NE_USTANOVLEN = "Baritone не установлен";
   private static final String NECHEGO_DOBYVAT = "Нечего добывать";
   private static final String BARITONE_NEDOSTUPEN2 = "Baritone недоступен";
   private static final String GETMINEPROCESS = "getMineProcess";
   private static final String MINEPROCESS_NEDOSTUPEN = "MineProcess недоступен";
   private static final String MINEBYNAME = "mineByName";
   private static final String NET_MINECRAFT_BLOCK = "net.minecraft.block.Block";
   private static final String MINE = "mine";
   private static final String MINEBYNAME2 = "mineByName";
   private static final String GETMINEPROCESS2 = "getMineProcess";
   private static final String ISACTIVE2 = "isActive";
   private static final String GETMINEPROCESS3 = "getMineProcess";
   private static final String DISPLAYNAME = "displayName";
   private static final String FILTER = "filter";
   private static final String BLOCKOPTIONALMETALOOKUP = "BlockOptionalMetaLookup";
   private static final String GETBLOCK = "getBlock";
   private static final String BLOCKS = "blocks";
   private static final String BLOCK_MINECRAFT_Z0 = "Block\\{(?:minecraft:)?([a-z0-9_/]+)";
   private static final String AIR = "air";
   private static final String AIR2 = "air";
   private static final String ALLOWBREAK2 = "allowBreak";
   private static final String ALLOWPLACE2 = "allowPlace";
   private static final String ALLOWINVENTORY2 = "allowInventory";
   private static final String EXPLOREFORBLOCKS = "exploreForBlocks";
   private static final String NET_MINECRAFT_REGISTRY = "net.minecraft.registry.Registries";
   private static final String BLOCK = "BLOCK";
   private static final String NET_MINECRAFT_UTIL = "net.minecraft.util.Identifier";
   private static final String TEXT_1 = "of";
   private static final String GET = "get";
   private static final String TEXT_2 = ":";
   private static final String BARITONE_API_PATHING5 = "baritone.api.pathing.goals.GoalBlock";
   private static final String GETCUSTOMGOALPROCESS3 = "getCustomGoalProcess";
   private static final String SETGOALANDPATH3 = "setGoalAndPath";
   private static final String BARITONE_API_PATHING6 = "baritone.api.pathing.goals.Goal";
   private static final String VALUE = "value";
   private static final String BLOCKSTOAVOID = "blocksToAvoid";
   private static final String VALUE2 = "value";
   private static final String BARITONE_API_BARITONEAPI = "baritone.api.BaritoneAPI";
   private static final String GETSETTINGS = "getSettings";
   private static final String BUILD = "build";
   private static final String BARITONE_API_BARITONEAPI2 = "baritone.api.BaritoneAPI";
   private static final String GETPROVIDER = "getProvider";
   private static final String GETPRIMARYBARITONE = "getPrimaryBaritone";
   private static final String GETBUILDERPROCESS = "getBuilderProcess";

   private static Object getSetting(String var0) throws Exception {
      Class var1 = Class.forName(BARITONE_API_BARITONEAPI);
      Object var2 = var1.getMethod(GETSETTINGS).invoke(null);
      return var2.getClass().getField(var0).get(var2);
   }

   public static void applySettings() {
      setBooleanSetting(ALLOWPLACE, true);
      setBooleanSetting(ALLOWBREAK, true);
      setBooleanSetting(ALLOWINVENTORY, true);
      setBooleanSetting(BUILDINLAYERS, true);
      setBooleanSetting(LAYERORDER, false);
      setBooleanSetting(MAPARTMODE, false);
      setBooleanSetting(OKIFWATER, true);
      setBooleanSetting(DISTANCETRIM, false);
      setBooleanSetting(RIGHTCLICKCONTAINERONARRIVAL, false);
   }

   public static boolean isPathing() {
      try {
         Object var0 = getBaritone();
         if (var0 == null) {
            return false;
         }

         Object var1 = var0.getClass().getMethod(GETPATHINGBEHAVIOR2).invoke(var0);
         Object var2 = var1.getClass().getMethod(ISPATHING).invoke(var1);
         return Boolean.TRUE.equals(var2);
      } catch (Throwable var3) {
         return false;
      }
   }

   private static void addPath(Identifier var0, Set<String> var1) {
      if (var0 != null) {
         String var2 = var0.getPath();
         if (var2 != null && !var2.isEmpty() && !AIR2.equals(var2)) {
            var1.add(var2);
         }
      }
   }

   public static boolean isPaused() {
      try {
         Object var0 = getBuilderProcess();
         if (var0 == null) {
            return false;
         }

         Object var1 = var0.getClass().getMethod(ISPAUSED).invoke(var0);
         return Boolean.TRUE.equals(var1);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static void setSetting(String var0, Object var1) {
      try {
         Object var2 = getSetting(var0);
         if (var2 == null) {
            return;
         }

         Field var3 = var2.getClass().getField(VALUE);
         Object var4 = var3.get(var2);
         if (var4 instanceof Boolean && var1 instanceof Boolean) {
            var3.set(var2, var1);
         } else if (var4 instanceof Integer && var1 instanceof Number var5) {
            var3.set(var2, var5.intValue());
         } else if (var4 instanceof Float && var1 instanceof Number var6) {
            var3.set(var2, var6.floatValue());
         } else if (var4 instanceof Double && var1 instanceof Number var7) {
            var3.set(var2, var7.doubleValue());
         } else if (var4 != null && var1 != null && var4.getClass().isInstance(var1)) {
            var3.set(var2, var1);
         }
      } catch (Throwable var8) {
      }
   }

   private static void setBlockEnabled(String var0, boolean var1) {
      setSetting(var0, var1);
   }

   private static Object invokeBaritone(String[] var0, Class<?> var1) {
      ArrayList var2 = new ArrayList();

      try {
         Class var3 = Class.forName(NET_MINECRAFT_REGISTRY);
         Object var4 = var3.getField(BLOCK).get(null);
         Class var5 = Class.forName(NET_MINECRAFT_UTIL);
         Method var6 = null;

         for (Method var10 : var5.getMethods()) {
            if (var10.getName().equals(TEXT_1) && var10.getParameterCount() == 1 && var10.getParameterTypes()[0] == String.class) {
               var6 = var10;
               break;
            }
         }

         Method var18 = null;

         for (Method var11 : var4.getClass().getMethods()) {
            if (var11.getName().equals(GET) && var11.getParameterCount() == 1) {
               var18 = var11;
               break;
            }
         }

         if (var6 == null || var18 == null) {
            return Array.newInstance(var1, 0);
         }

         for (String var25 : var0) {
            String var12 = var25.contains(TEXT_2) ? var25 : var25 + "";
            Object var13 = var6.invoke(null, var12);
            Object var14 = var18.invoke(var4, var13);
            if (var14 != null && var1.isInstance(var14)) {
               var2.add(var14);
            }
         }
      } catch (Throwable var15) {
      }

      Object var16 = Array.newInstance(var1, var2.size());

      for (int var17 = 0; var17 < var2.size(); var17++) {
         Array.set(var16, var17, var2.get(var17));
      }

      return var16;
   }

   public static void pathTo(int var0, int var1, int var2) {
      try {
         Object var3 = getBaritone();
         if (var3 == null) {
            return;
         }

         ClassLoader var4 = var3.getClass().getClassLoader();
         Class var5 = Class.forName(BARITONE_API_PATHING5, true, var4);
         Object var6 = var5.getConstructor(int.class, int.class, int.class).newInstance(var0, var1, var2);
         Object var7 = var3.getClass().getMethod(GETCUSTOMGOALPROCESS3).invoke(var3);
         var7.getClass().getMethod(SETGOALANDPATH3, Class.forName(BARITONE_API_PATHING6, true, var4)).invoke(var7, var6);
      } catch (Throwable var8) {
      }
   }

   private static Object invokeMethod(BaritoneBridge.BaritoneBlockAccess var0, Method var1, Object[] var2) {
      String var3 = var1.getName();
      Class var4 = var1.getReturnType();

      try {
         Object var5 = switch (var3) {
            case WIDTHX -> var0.getCount();
            case HEIGHTY -> var0.getCount2();
            case LENGTHZ -> var0.getCount3();
            case RESET -> {
               var0.noop();
               yield null;
            }
            case INSCHEMATIC -> {
               int var16 = ((Number)var2[0]).intValue();
               int var18 = ((Number)var2[1]).intValue();
               int var21 = ((Number)var2[2]).intValue();
               yield var0.hasBlockAt(var16, var18, var21);
            }
            case DESIREDSTATE -> {
               int var15 = ((Number)var2[0]).intValue();
               int var17 = ((Number)var2[1]).intValue();
               int var20 = ((Number)var2[2]).intValue();
               BlockState var22 = var2.length > 3 && var2[3] instanceof BlockState var12 ? var12 : null;
               List var23 = var2.length > 4 ? asBlockList(var2[4]) : List.of();
               BlockState var24 = var0.getBlock(var15, var17, var20, var22, var23);
               yield var24 != null ? var24 : Blocks.AIR.defaultBlockState();
            }
            case SIZE -> {
               Object var8 = var2[0];
               String var9 = var8 instanceof Enum var10 ? var10.name() : String.valueOf(var8);
               switch (var9) {
                  case X:
                     yield var0.getCount();
                  case Y:
                     yield var0.getCount2();
                  case Z:
                     yield var0.getCount3();
                  default:
                     yield 0;
               }
            }
            case TOSTRING -> AUTOBREWERSCHEMATIC;
            case HASHCODE -> System.identityHashCode(var0);
            case EQUALS -> var2.length > 0 && var2[0] == var0;
            default -> defaultValue(var4);
         };
         return var5 == null ? defaultValue(var4) : var5;
      } catch (Throwable var14) {
         var14.printStackTrace();
         return defaultValue(var4);
      }
   }

   public static void setBooleanSetting(String var0, boolean var1) {
      setSetting(var0, var1);
   }

   private static Object defaultValue(Class<?> var0) {
      if (var0 == boolean.class) {
         return false;
      } else if (var0 == int.class) {
         return 0;
      } else if (var0 == long.class) {
         return 0L;
      } else if (var0 == float.class) {
         return 0.0F;
      } else if (var0 == double.class) {
         return 0.0;
      } else if (var0 == void.class || var0 == Void.class) {
         return null;
      } else {
         return BlockState.class.isAssignableFrom(var0) ? Blocks.AIR.defaultBlockState() : null;
      }
   }

   public static boolean isBaritoneLoaded() {
      return FabricLoader.getInstance().isModLoaded(BARITONE2)
         || FabricLoader.getInstance().isModLoaded(BARITONE_API)
         || FabricLoader.getInstance().isModLoaded(BARITONE_METEOR)
         || FabricLoader.getInstance().getModContainer(BARITONE3).isPresent();
   }

   private static List<BlockState> asBlockList(Object var0) {
      return var0 instanceof List var1 ? var1 : List.of();
   }

   public static void cancelPathing() {
      try {
         Object var0 = getBaritone();
         if (var0 == null) {
            return;
         }

         Object var1 = var0.getClass().getMethod(GETPATHINGBEHAVIOR).invoke(var0);
         var1.getClass().getMethod(CANCELEVERYTHING).invoke(var1);
      } catch (Throwable var2) {
      }
   }

   private static Object getBuilderProcess() throws Exception {
      Object var0 = getBaritone();
      return var0 == null ? null : var0.getClass().getMethod(GETBUILDERPROCESS).invoke(var0);
   }

   private static Object getBaritone() throws Exception {
      Class var0 = Class.forName(BARITONE_API_BARITONEAPI2);
      Object var1 = var0.getMethod(GETPROVIDER).invoke(null);
      return var1.getClass().getMethod(GETPRIMARYBARITONE).invoke(var1);
   }

   public static String findPath(BlockPos var0, int var1) {
      try {
         Object var2 = getBaritone();
         if (var2 == null) {
            return BARITONE_NEDOSTUPEN;
         }

         ClassLoader var10 = var2.getClass().getClassLoader();
         Class var11 = Class.forName(BARITONE_API_PATHING, true, var10);
         Object var12 = var11.getConstructor(BlockPos.class, int.class).newInstance(var0, var1);
         Object var13 = var2.getClass().getMethod(GETCUSTOMGOALPROCESS).invoke(var2);
         var13.getClass().getMethod(SETGOALANDPATH, Class.forName(BARITONE_API_PATHING2, true, var10)).invoke(var13, var12);
         return null;
      } catch (Throwable var9) {
         try {
            Object var3 = getBaritone();
            ClassLoader var4 = var3.getClass().getClassLoader();
            Class var5 = Class.forName(BARITONE_API_PATHING3, true, var4);
            Object var6 = var5.getConstructor(int.class, int.class, int.class).newInstance(var0.getX(), var0.getY(), var0.getZ());
            Object var7 = var3.getClass().getMethod(GETCUSTOMGOALPROCESS2).invoke(var3);
            var7.getClass().getMethod(SETGOALANDPATH2, Class.forName(BARITONE_API_PATHING4, true, var4)).invoke(var7, var6);
            return null;
         } catch (Throwable var8) {
            return var8.getMessage() + "";
         }
      }
   }

   public static void enableSettings() {
      setBooleanSetting(ALLOWBREAK2, true);
      setBooleanSetting(ALLOWPLACE2, true);
      setBooleanSetting(ALLOWINVENTORY2, true);
      setBooleanSetting(EXPLOREFORBLOCKS, true);
   }

   private static Object convertBlockPos(BlockPos var0, Class<?> var1) {
      if (var1.isInstance(var0)) {
         return var0;
      }

      if (Vec3i.class.isAssignableFrom(var1)) {
         return new Vec3i(var0.getX(), var0.getY(), var0.getZ());
      }

      try {
         return var1.getConstructor(int.class, int.class, int.class).newInstance(var0.getX(), var0.getY(), var0.getZ());
      } catch (Throwable var3) {
         return new Vec3i(var0.getX(), var0.getY(), var0.getZ());
      }
   }

   private static void collectBlocks(Object var0, Set<String> var1) {
      if (var0 != null) {
         if (var0 instanceof Iterable) {
            for (Object var14 : (Iterable)var0) {
               collectBlocks(var14, var1);
            }
         } else if (!var0.getClass().isArray()) {
            if (var0 instanceof Block var10) {
               addPath(BuiltInRegistries.BLOCK.getKey(var10), var1);
            } else {
               try {
                  Object var7 = var0.getClass().getMethod(GETBLOCK).invoke(var0);
                  if (var7 != null && var7 != var0) {
                     collectBlocks(var7, var1);
                     if (!var1.isEmpty()) {
                        return;
                     }
                  }
               } catch (Throwable var6) {
               }

               try {
                  Object var8 = var0.getClass().getMethod(BLOCKS).invoke(var0);
                  if (var8 != null && var8 != var0) {
                     collectBlocks(var8, var1);
                     if (!var1.isEmpty()) {
                        return;
                     }
                  }
               } catch (Throwable var5) {
               }

               String var9 = String.valueOf(var0);
               Matcher var12 = Pattern.compile(BLOCK_MINECRAFT_Z0).matcher(var9);

               while (var12.find()) {
                  String var4 = var12.group(1);
                  if (!var4.isEmpty() && !AIR.equals(var4)) {
                     var1.add(var4);
                  }
               }
            }
         } else {
            int var2 = Array.getLength(var0);

            for (int var3 = 0; var3 < var2; var3++) {
               collectBlocks(Array.get(var0, var3), var1);
            }
         }
      }
   }

   public static void clearAllKeys() {
      try {
         Object var0 = getBaritone();
         if (var0 == null) {
            return;
         }

         Object var1 = var0.getClass().getMethod(GETINPUTOVERRIDEHANDLER).invoke(var0);
         var1.getClass().getMethod(CLEARALLKEYS).invoke(var1);
      } catch (Throwable var2) {
      }
   }

   public static String buildSchematic(String var0, BaritoneBridge.BaritoneBlockAccess var1, BlockPos var2) {
      try {
         Object var3 = getBuilderProcess();
         if (var3 == null) {
            return BUILDERPROCESS_NEDOSTUPEN_BARITONE;
         }

         ClassLoader var4 = var3.getClass().getClassLoader();
         Class var5 = Class.forName(BARITONE_API_SCHEMATIC, true, var4);
         Object var6 = Proxy.newProxyInstance(var4, new Class[]{var5}, (var1x, var2x, var3x) -> invokeMethod(var1, var2x, var3x == null ? new Object[0] : var3x));
         Method var7 = findBuildMethod(var3.getClass(), var5);
         if (var7 == null) {
            return NE_NAYDEN_METOD;
         }

         Class var8 = var7.getParameterTypes()[2];
         Object var9 = convertBlockPos(var2, var8);
         var7.invoke(var3, var0, var6, var9);
         resume();
         return null;
      } catch (Throwable var10) {
         var10.printStackTrace();
         return var10.getClass().getSimpleName() + var10.getMessage();
      }
   }

   public static List<String> getMineProcesses() {
      if (!isMining()) {
         return List.of();
      }

      try {
         Object var0 = getBaritone();
         if (var0 == null) {
            return List.of();
         }

         Object var1 = var0.getClass().getMethod(GETMINEPROCESS3).invoke(var0);
         if (var1 == null) {
            return List.of();
         }

         LinkedHashSet var2 = new LinkedHashSet();
         Object var3 = getFilter(var1);
         if (var3 != null) {
            collectBlocks(var3, var2);
         }

         if (var2.isEmpty()) {
            try {
               Object var4 = var1.getClass().getMethod(DISPLAYNAME).invoke(var1);
               collectBlocks(var4, var2);
            } catch (Throwable var5) {
            }
         }

         return List.copyOf(var2);
      } catch (Throwable var6) {
         return List.of();
      }
   }

   private static Method findBuildMethod(Class<?> var0, Class<?> var1) {
      Method var2 = null;

      for (Method var6 : var0.getMethods()) {
         if (BUILD.equals(var6.getName())) {
            Class[] var7 = var6.getParameterTypes();
            if (var7.length == 3 && var7[0] == String.class && (var7[1].isAssignableFrom(var1) || var7[1] == var1)) {
               var2 = var6;
               if (Vec3i.class.isAssignableFrom(var7[2]) || BlockPos.class.isAssignableFrom(var7[2])) {
                  return var6;
               }
            }
         }
      }

      return var2;
   }

   public static void pause() {
      try {
         Object var0 = getBuilderProcess();
         if (var0 == null) {
            return;
         }

         var0.getClass().getMethod(PAUSE).invoke(var0);
      } catch (Throwable var1) {
      }
   }

   public static boolean isActive() {
      try {
         Object var0 = getBuilderProcess();
         if (var0 == null) {
            return false;
         }

         Object var1 = var0.getClass().getMethod(ISACTIVE).invoke(var0);
         return Boolean.TRUE.equals(var1);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static boolean isMining() {
      try {
         Object var0 = getBaritone();
         if (var0 == null) {
            return false;
         }

         Object var1 = var0.getClass().getMethod(GETMINEPROCESS2).invoke(var0);
         if (var1 == null) {
            return false;
         }

         Object var2 = var1.getClass().getMethod(ISACTIVE2).invoke(var1);
         return Boolean.TRUE.equals(var2);
      } catch (Throwable var3) {
         return false;
      }
   }

   public static String mineBlock(int var0, String... var1) {
      if (!isBaritoneLoaded()) {
         return BARITONE_NE_USTANOVLEN;
      }

      if (var1 != null && var1.length != 0) {
         try {
            Object var2 = getBaritone();
            if (var2 == null) {
               return BARITONE_NEDOSTUPEN2;
            }

            Object var3 = var2.getClass().getMethod(GETMINEPROCESS).invoke(var2);
            if (var3 == null) {
               return MINEPROCESS_NEDOSTUPEN;
            }

            enableSettings();

            try {
               var3.getClass().getMethod(MINEBYNAME, int.class, String[].class).invoke(var3, var0, var1);
               return null;
            } catch (NoSuchMethodException var8) {
               Class var4 = Class.forName(NET_MINECRAFT_BLOCK);
               Object var5 = Array.newInstance(var4, 0);

               try {
                  var3.getClass().getMethod(MINE, int.class, var5.getClass()).invoke(var3, var0, invokeBaritone(var1, var4));
                  return null;
               } catch (Throwable var7) {
                  var3.getClass().getMethod(MINEBYNAME2, String[].class).invoke(var3, var1);
                  return null;
               }
            }
         } catch (Throwable var9) {
            return var9.getMessage() + "";
         }
      } else {
         return NECHEGO_DOBYVAT;
      }
   }

   public static void setInputOverride(boolean var0) {
      try {
         Object var1 = getBaritone();
         if (var1 == null) {
            return;
         }

         Object var2 = var1.getClass().getMethod(GETINPUTOVERRIDEHANDLER2).invoke(var1);
         Class var3 = Class.forName(BARITONE_API_UTILS, true, var2.getClass().getClassLoader());
         Enum var4 = Enum.valueOf(var3.asSubclass(Enum.class), SNEAK);
         var2.getClass().getMethod(SETINPUTFORCESTATE, var3, boolean.class).invoke(var2, var4, var0);
      } catch (Throwable var5) {
      }
   }

   public static void resume() {
      try {
         Object var0 = getBuilderProcess();
         if (var0 == null) {
            return;
         }

         var0.getClass().getMethod(RESUME).invoke(var0);
      } catch (Throwable var1) {
      }
   }

   private BaritoneBridge() {
   }

   public static void setBlockAvoid(Block var0, boolean var1) {
      try {
         Object var2 = getSetting(BLOCKSTOAVOID);
         if (var2 == null) {
            return;
         }

         if (!(var2.getClass().getField(VALUE2).get(var2) instanceof List var4)) {
            return;
         }

         List var5 = var4;
         if (var1) {
            if (!var5.contains(var0)) {
               var5.add(var0);
            }
         } else {
            var5.remove(var0);
         }
      } catch (Throwable var6) {
      }
   }

   private static Object getFilter(Object var0) {
      try {
         Field var8 = var0.getClass().getDeclaredField(FILTER);
         var8.setAccessible(true);
         return var8.get(var0);
      } catch (Throwable var7) {
         for (Field var4 : var0.getClass().getDeclaredFields()) {
            try {
               var4.setAccessible(true);
               Object var5 = var4.get(var0);
               if (var5 != null && var5.getClass().getName().contains(BLOCKOPTIONALMETALOOKUP)) {
                  return var5;
               }
            } catch (Throwable var6) {
            }
         }

         return null;
      }
   }

   public interface BaritoneBlockAccess {
      int getCount3();

      BlockState getBlock(int var1, int var2, int var3, BlockState var4, List<BlockState> var5);

      int getCount2();

      int getCount();

      boolean hasBlockAt(int var1, int var2, int var3);

      default void noop() {
      }
   }
}
