package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import java.util.Set;
import lombok.Generated;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BeaconBlock;
import net.minecraft.world.level.block.BlastFurnaceBlock;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.CopperChestBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LoomBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SmokerBlock;
import net.minecraft.world.level.block.StonecutterBlock;

public class OpenWalls extends Module {
   private final Set<Class<?>> classSet = Set.of(
      AbstractChestBlock.class,
      FurnaceBlock.class,
      CraftingTableBlock.class,
      CopperChestBlock.class,
      ShulkerBoxBlock.class,
      BaseEntityBlock.class,
      AnvilBlock.class,
      BeaconBlock.class,
      BlastFurnaceBlock.class,
      BrewingStandBlock.class,
      CampfireBlock.class,
      CartographyTableBlock.class,
      GrindstoneBlock.class,
      LecternBlock.class,
      LoomBlock.class,
      SmokerBlock.class,
      StonecutterBlock.class,
      LeverBlock.class
   );
   private static final String OPEN_WALLS = "Open Walls";
   private static final String POZVOLYAET_OTKRYVAT_SUNDUKI = "Позволяет открывать сундуки через стены";

   public OpenWalls() {
      super(OPEN_WALLS, POZVOLYAET_OTKRYVAT_SUNDUKI, Category.MISC);
   }

   @Generated
   public Set<Class<?>> getClassSet() {
      return this.classSet;
   }
}
