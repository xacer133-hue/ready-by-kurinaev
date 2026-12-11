package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.RedstoneWallTorchBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.RedstoneSide;

public final class BrewRecipe implements BaritoneBridge.BaritoneBlockAccess {
   private static final Map<String, BrewRecipe.BrewRecipeLayout> map = new HashMap<>();
   private final BlockState[][][] blockStates;
   private final int count;
   private final int count2;
   private final int count3;
   private final BlockPos blockPos;
   private final Direction direction;
   private final Map<Item, Integer> map2;
   private final List<BlockPos> blockPosList;
   private final List<BlockPos> blockPosList2;
   private final List<BlockPos> blockPosList3;
   private final List<BlockPos> blockPosList4;
   private final List<BlockPos> blockPosList5;
   private final BrewRecipe.BrewRecipeType brewRecipeType;
   private static final int count4 = Integer.MAX_VALUE;
   private static final int count5 = Integer.MAX_VALUE;
   private static final int count6 = Integer.MAX_VALUE;
   private static final int count7 = Integer.MIN_VALUE;
   private static final int count8 = Integer.MIN_VALUE;
   private static final int count9 = Integer.MIN_VALUE;
   private static final String TEXT_1 = ", ";
   private static final String NONE = "none";
   private static final String BLOCKS = "blocks";
   private static final String PROPS = "props";
   private static final String PROPS2 = "props";
   private static final String PROPS3 = "props";
   private static final String X = "x";
   private static final String Y = "y";
   private static final String Z = "z";
   private static final String BLOCK = "block";

   public List<BlockPos> getBlockPosList4() {
      return this.blockPosList4;
   }

   private static int getDirectionIndex(Direction var0) {
      return Math.floorMod(var0.get2DDataValue() - Direction.SOUTH.get2DDataValue(), 4);
   }

   private static Item getItemForBlock(BlockState var0) {
      Block var1 = var0.getBlock();
      if (var1 == Blocks.REDSTONE_WALL_TORCH || var1 == Blocks.REDSTONE_TORCH) {
         return Items.REDSTONE_TORCH;
      }

      if (var1 == Blocks.REDSTONE_WIRE) {
         return Items.REDSTONE;
      }

      Item var2 = var1.asItem();
      return var2 == null ? Items.AIR : var2;
   }

   @Override
   public BlockState getBlock(int var1, int var2, int var3, BlockState var4, List<BlockState> var5) {
      if (var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.count && var2 < this.count2 && var3 < this.count3) {
         BlockState var6 = this.blockStates[var1][var2][var3];
         if (var6 == null || isContainer(var6)) {
            return var4 != null ? var4 : Blocks.AIR.defaultBlockState();
         }

         if (isRedstoneTorch(var6)) {
            if (var4 != null && isRedstoneTorch(var4)) {
               return var4;
            }

            if (var5 != null) {
               for (BlockState var13 : var5) {
                  if (var13 != null && isRedstoneTorch(var13)) {
                     return var13;
                  }
               }
            }

            return var6;
         } else {
            if (var4 != null && var4.getBlock() == var6.getBlock()) {
               Block var7 = var6.getBlock();
               if (var7 == Blocks.REDSTONE_WIRE || var7 == Blocks.REPEATER || var7 == Blocks.LEVER) {
                  return var4;
               }

               if (var4.equals(var6)) {
                  return var4;
               }
            }

            if (var5 != null) {
               for (BlockState var8 : var5) {
                  if (var8 != null && var8.getBlock() == var6.getBlock() && hasSameFacing(var6, var8)) {
                     return var8;
                  }
               }

               for (BlockState var12 : var5) {
                  if (var12 != null && var12.getBlock() == var6.getBlock()) {
                     return var12;
                  }
               }
            }

            return var6;
         }
      } else {
         return var4 != null ? var4 : Blocks.AIR.defaultBlockState();
      }
   }

   public String buildRecipeText() {
      ArrayList var1 = new ArrayList();
      this.map2
         .entrySet()
         .stream()
         .sorted(
            (var0, var1x) -> var0.getKey()
               .getDefaultInstance()
               .getItemName()
               .getString()
               .compareToIgnoreCase(var1x.getKey().getDefaultInstance().getItemName().getString())
         )
         .forEach(var1x -> var1.add(var1x.getKey().getDefaultInstance().getItemName().getString() + var1x.getValue()));
      return String.join(TEXT_1, var1);
   }

   private static Direction rotateDirection(Direction var0, int var1) {
      if (var0.getAxis() == Axis.Y) {
         return var0;
      }

      Direction var2 = var0;

      for (int var3 = 0; var3 < Math.floorMod(var1, 4); var3++) {
         var2 = var2.getClockWise();
      }

      return var2;
   }

   private BrewRecipe(
      BrewRecipe.BrewRecipeType var1,
      BlockState[][][] var2,
      int var3,
      int var4,
      int var5,
      BlockPos var6,
      Direction var7,
      Map<Item, Integer> var8,
      List<BlockPos> var9,
      List<BlockPos> var10,
      List<BlockPos> var11,
      List<BlockPos> var12,
      List<BlockPos> var13
   ) {
      this.brewRecipeType = var1;
      this.blockStates = var2;
      this.count = var3;
      this.count2 = var4;
      this.count3 = var5;
      this.blockPos = var6;
      this.direction = var7;
      this.map2 = var8;
      this.blockPosList = var9;
      this.blockPosList2 = var10;
      this.blockPosList3 = var11;
      this.blockPosList4 = var12;
      this.blockPosList5 = var13;
   }

   @Override
   public int getCount3() {
      return this.count3;
   }

   public static boolean isRedstoneTorch(BlockState var0) {
      return var0.is(Blocks.REDSTONE_TORCH) || var0.is(Blocks.REDSTONE_WALL_TORCH);
   }

   private static BlockState resetRedstone(BlockState var0) {
      BlockState var1 = var0;
      if (var1.hasProperty(RedStoneWireBlock.POWER)) {
         var1 = (BlockState)var1.setValue(RedStoneWireBlock.POWER, 0);
      }

      if (var1.hasProperty(RepeaterBlock.POWERED)) {
         var1 = (BlockState)var1.setValue(RepeaterBlock.POWERED, false);
      }

      if (var1.hasProperty(RepeaterBlock.LOCKED)) {
         var1 = (BlockState)var1.setValue(RepeaterBlock.LOCKED, false);
      }

      if (var1.hasProperty(LeverBlock.POWERED)) {
         var1 = (BlockState)var1.setValue(LeverBlock.POWERED, false);
      }

      if (var1.hasProperty(HopperBlock.ENABLED)) {
         var1 = (BlockState)var1.setValue(HopperBlock.ENABLED, true);
      }

      if (var1.hasProperty(RedstoneTorchBlock.LIT)) {
         var1 = (BlockState)var1.setValue(RedstoneTorchBlock.LIT, true);
      }

      if (var1.hasProperty(BrewingStandBlock.HAS_BOTTLE[0])) {
         var1 = (BlockState)((BlockState)((BlockState)var1.setValue(BrewingStandBlock.HAS_BOTTLE[0], false)).setValue(BrewingStandBlock.HAS_BOTTLE[1], false))
            .setValue(BrewingStandBlock.HAS_BOTTLE[2], false);
      }

      return var1;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   private static BlockState parseBlockState(String var0, Map<String, String> var1) {
      Identifier var2 = Identifier.tryParse(var0);
      if (var2 == null) {
         return Blocks.AIR.defaultBlockState();
      }

      Block var3 = (Block)BuiltInRegistries.BLOCK.getValue(var2);
      BlockState var4 = var3.defaultBlockState();
      if (var1 != null && !var1.isEmpty()) {
         for (Entry var6 : var1.entrySet()) {
            Property var7 = var3.getStateDefinition().getProperty((String)var6.getKey());
            if (var7 != null) {
               Optional var8 = var7.getValue((String)var6.getValue());
               if (var8.isPresent()) {
                  var4 = (BlockState)var4.setValue(var7, (Comparable)var8.get());
               }
            }
         }

         return resetRedstone(var4);
      } else {
         return resetRedstone(var4);
      }
   }

   @Override
   public boolean hasBlockAt(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.count && var2 < this.count2 && var3 < this.count3) {
         BlockState var4 = this.blockStates[var1][var2][var3];
         return var4 == null ? false : !isContainer(var4);
      } else {
         return false;
      }
   }

   private static String getWireSideName(BlockState var0, Direction var1) {
      return switch (var1) {
         case NORTH -> ((RedstoneSide)var0.getValue(RedStoneWireBlock.NORTH)).getSerializedName();
         case EAST -> ((RedstoneSide)var0.getValue(RedStoneWireBlock.EAST)).getSerializedName();
         case SOUTH -> ((RedstoneSide)var0.getValue(RedStoneWireBlock.SOUTH)).getSerializedName();
         case WEST -> ((RedstoneSide)var0.getValue(RedStoneWireBlock.WEST)).getSerializedName();
         default -> NONE;
      };
   }

   public List<BlockPos> getBlockPosList5() {
      return this.blockPosList5;
   }

   public Map<Item, Integer> getMap2() {
      return this.map2;
   }

   public List<BlockPos> getBlockPosList() {
      return this.blockPosList;
   }

   private static BrewRecipe.BrewRecipeLayout loadLayout(String var0) {
      BrewRecipe.BrewRecipeLayout var1 = map.get(var0);
      if (var1 != null) {
         return var1;
      }

      String var2 = var0 + "";

      try (InputStream var3 = BrewRecipe.class.getClassLoader().getResourceAsStream(var2)) {
         if (var3 == null) {
            throw new IllegalStateException(var2 + "");
         }

         JsonObject var4 = JsonParser.parseReader(new InputStreamReader(var3, StandardCharsets.UTF_8)).getAsJsonObject();
         JsonArray var5 = var4.getAsJsonArray(BLOCKS);
         ArrayList var6 = new ArrayList(var5.size());

         for (JsonElement var8 : var5) {
            JsonObject var9 = var8.getAsJsonObject();
            HashMap var10 = new HashMap();
            if (var9.has(PROPS) && var9.get(PROPS2).isJsonObject()) {
               for (Entry var12 : var9.getAsJsonObject(PROPS3).entrySet()) {
                  var10.put((String)var12.getKey(), ((JsonElement)var12.getValue()).getAsString());
               }
            }

            var6.add(
               new BrewRecipe.BrewStation(
                  var9.get(X).getAsInt(), var9.get(Y).getAsInt(), var9.get(Z).getAsInt(), var9.get(BLOCK).getAsString(), var10
               )
            );
         }

         BrewRecipe.BrewRecipeLayout var17 = new BrewRecipe.BrewRecipeLayout(var6);
         map.put(var0, var17);
         return var17;
      } catch (IllegalStateException var15) {
         throw var15;
      } catch (Exception var16) {
         throw new IllegalStateException(var0 + var16.getMessage(), var16);
      }
   }

   private static BlockState connectWire(BlockState var0, Direction var1, String var2) {
      EnumProperty var3 = switch (var1) {
         case NORTH -> RedStoneWireBlock.NORTH;
         case EAST -> RedStoneWireBlock.EAST;
         case SOUTH -> RedStoneWireBlock.SOUTH;
         case WEST -> RedStoneWireBlock.WEST;
         default -> null;
      };
      if (var3 == null) {
         return var0;
      }

      Optional var4 = var3.getValue(var2);
      return var4.isPresent() ? (BlockState)var0.setValue(var3, (Comparable)var4.get()) : var0;
   }

   public List<BlockPos> getBlockPosList2() {
      return this.blockPosList2;
   }

   public static boolean isContainer(BlockState var0) {
      return var0.is(Blocks.CHEST) || var0.is(Blocks.HOPPER) || var0.is(Blocks.BREWING_STAND);
   }

   @Override
   public int getCount() {
      return this.count;
   }

   public BlockState getBlockState(BlockPos var1) {
      int var2 = var1.getX() - this.blockPos.getX();
      int var3 = var1.getY() - this.blockPos.getY();
      int var4 = var1.getZ() - this.blockPos.getZ();
      return var2 >= 0 && var3 >= 0 && var4 >= 0 && var2 < this.count && var3 < this.count2 && var4 < this.count3 ? this.blockStates[var2][var3][var4] : null;
   }

   private static int[] rotateOffset(int var0, int var1, int var2) {
      return switch (Math.floorMod(var2, 4)) {
         case 1 -> new int[]{var1, -var0};
         case 2 -> new int[]{-var0, -var1};
         case 3 -> new int[]{-var1, var0};
         default -> new int[]{var0, var1};
      };
   }

   @Override
   public int getCount2() {
      return this.count2;
   }

   public BrewRecipe.BrewRecipeType getBrewRecipeType() {
      return this.brewRecipeType;
   }

   public static BrewRecipe create(BrewRecipe.BrewRecipeType var0, BlockPos var1, Direction var2) {
      BrewRecipe.BrewRecipeLayout var3 = loadLayout(var0.text);
      int var4 = getDirectionIndex(var2);
      LinkedHashMap var5 = new LinkedHashMap();
      int var6 = count4;
      int var7 = count5;
      int var8 = count6;
      int var9 = count7;
      int var10 = count8;
      int var11 = count9;

      for (BrewRecipe.BrewStation var13 : var3.blocks) {
         int[] var14 = rotateOffset(var13.x, var13.z, var4);
         BlockPos var15 = new BlockPos(var14[0], var13.y, var14[1]);
         BlockState var16 = rotateState(parseBlockState(var13.block, var13.props), var4);
         var5.put(var15, var16);
         var6 = Math.min(var6, var15.getX());
         var7 = Math.min(var7, var15.getY());
         var8 = Math.min(var8, var15.getZ());
         var9 = Math.max(var9, var15.getX());
         var10 = Math.max(var10, var15.getY());
         var11 = Math.max(var11, var15.getZ());
      }

      int var29 = var9 - var6 + 1;
      int var30 = var10 - var7 + 1;
      int var31 = var11 - var8 + 1;
      BlockState[][][] var32 = new BlockState[var29][var30][var31];
      ArrayList var33 = new ArrayList(var5.size());
      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();
      ArrayList var19 = new ArrayList();
      ArrayList var20 = new ArrayList();
      HashMap<Item, Integer> var21 = new HashMap<>();
      BlockPos var22 = var1;

      for (Object var24_o : var5.entrySet()) {
         Entry var24 = (Entry) var24_o;
         BlockPos var25 = ((BlockPos)var24.getKey()).offset(-var6, -var7, -var8);
         BlockState var26 = (BlockState)var24.getValue();
         var32[var25.getX()][var25.getY()][var25.getZ()] = var26;
         BlockPos var27 = var22.offset(var25.getX(), var25.getY(), var25.getZ());
         var33.add(var27);
         if (var26.is(Blocks.CHEST)) {
            var17.add(var27);
         }

         if (isRedstoneTorch(var26)) {
            var18.add(var27);
         }

         if (var26.is(Blocks.HOPPER)) {
            var19.add(var27);
         }

         if (var26.is(Blocks.BREWING_STAND)) {
            var20.add(var27);
         }

         Item var28 = getItemForBlock(var26);
         if (var28 != Items.AIR) {
            var21.merge(var28, 1, Integer::sum);
         }
      }

      return new BrewRecipe(var0, var32, var29, var30, var31, var22, var2, var21, var33, var17, var18, var19, var20);
   }

   public Direction getDirection() {
      return this.direction;
   }

   private static BlockState rotateState(BlockState var0, int var1) {
      if (var1 != 0 && var0 != null) {
         BlockState var2 = var0;
         if (var2.hasProperty(HopperBlock.FACING)) {
            var2 = (BlockState)var2.setValue(HopperBlock.FACING, rotateDirection((Direction)var2.getValue(HopperBlock.FACING), var1));
         }

         if (var2.hasProperty(HorizontalDirectionalBlock.FACING)) {
            var2 = (BlockState)var2.setValue(HorizontalDirectionalBlock.FACING, rotateDirection((Direction)var2.getValue(HorizontalDirectionalBlock.FACING), var1));
         }

         if (var2.hasProperty(RedstoneWallTorchBlock.FACING)) {
            var2 = (BlockState)var2.setValue(RedstoneWallTorchBlock.FACING, rotateDirection((Direction)var2.getValue(RedstoneWallTorchBlock.FACING), var1));
         }

         if (var2.hasProperty(LeverBlock.FACING)) {
            var2 = (BlockState)var2.setValue(LeverBlock.FACING, rotateDirection((Direction)var2.getValue(LeverBlock.FACING), var1));
         }

         if (var2.is(Blocks.REDSTONE_WIRE)) {
            String var3 = getWireSideName(var2, Direction.NORTH);
            String var4 = getWireSideName(var2, Direction.EAST);
            String var5 = getWireSideName(var2, Direction.SOUTH);
            String var6 = getWireSideName(var2, Direction.WEST);
            String[] var7 = new String[4];
            String[] var8 = new String[]{var3, var4, var5, var6};

            for (int var9 = 0; var9 < 4; var9++) {
               var7[(var9 + var1) % 4] = var8[var9];
            }

            var2 = connectWire(var2, Direction.NORTH, var7[0]);
            var2 = connectWire(var2, Direction.EAST, var7[1]);
            var2 = connectWire(var2, Direction.SOUTH, var7[2]);
            var2 = connectWire(var2, Direction.WEST, var7[3]);
         }

         return var2;
      } else {
         return var0;
      }
   }

   private static boolean hasSameFacing(BlockState var0, BlockState var1) {
      if (var0.hasProperty(HopperBlock.FACING) && var1.hasProperty(HopperBlock.FACING)) {
         return var0.getValue(HopperBlock.FACING) == var1.getValue(HopperBlock.FACING);
      } else if (var0.hasProperty(HorizontalDirectionalBlock.FACING) && var1.hasProperty(HorizontalDirectionalBlock.FACING)) {
         return var0.getValue(HorizontalDirectionalBlock.FACING) == var1.getValue(HorizontalDirectionalBlock.FACING);
      } else {
         return var0.hasProperty(RedstoneWallTorchBlock.FACING) && var1.hasProperty(RedstoneWallTorchBlock.FACING)
            ? var0.getValue(RedstoneWallTorchBlock.FACING) == var1.getValue(RedstoneWallTorchBlock.FACING)
            : true;
      }
   }

   public List<BlockPos> getBlockPosList3() {
      return this.blockPosList3;
   }

   private record BrewRecipeLayout(List<BrewRecipe.BrewStation> blocks) {
   }

   public enum BrewRecipeType {
      OBYCHNAYA_PITEVYE("obychnaya_pitevye", "Обычная питьевые");

      public final String text;
      public final String text2;

      BrewRecipeType(String var3, String var4) {
         this.text = var3;
         this.text2 = var4;
      }

      public static BrewRecipe.BrewRecipeType parseRecipeType(String var0) {
         return OBYCHNAYA_PITEVYE;
      }
   }

   private record BrewStation(int x, int y, int z, String block, Map<String, String> props) {
   }
}
