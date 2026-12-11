package dev.dimasik.client.module.movement;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Spider extends Module {
   private final MultiChoiceSetting mode;
   private final Stopwatch stopwatch;
   private final EventListener<AimTargetEvent> eventListener;
   private int count;
   private int count2;
   private int count3;
   private boolean enabled3;
   private boolean enabled22;
   private int count4;
   private static final String SPIDER = "Spider";
   private static final String LAZIT_STENAM = "Лазит по стенам";
   private static final String MODE = "Mode";
   private static final String FUNTIMEV4 = "FunTimeV4";
   private static final String WHITEFLAGS = "WhiteFlags";
   private static final String FUNTIME_PRYZHKI = "FunTime Прыжки";
   private static final String FUNTIMEV42 = "FunTimeV4";
   private static final String NUZHEN_SAKHARNYY_TROSTNIK = "Нужен сахарный тростник!";
   private static final String WHITEFLAGS2 = "WhiteFlags";
   private static final String NUZHEN_BELYY_FLAG = "Нужен белый флаг!";
   private static final String FUNTIME_PRYZHKI2 = "FunTime Прыжки";
   private static final String FUNTIMEV43 = "FunTimeV4";
   private static final String WHITEFLAGS3 = "WhiteFlags";
   private static final float TEXT_16 = 130.0F;
   private static final String NUZHEN_SAKHARNYY_TROSTNIK2 = "Нужен сахарный тростник!";
   private static final float TEXT_22 = 50.0F;
   private static final String NUZHEN_BELYY_FLAG2 = "Нужен белый флаг!";
   private static final float TEXT_32 = 50.0F;
   private static final float TEXT_42 = 90.0F;
   private static final float TEXT_5 = 90.0F;
   private static final double TEXT_6 = 0.03;
   private static final double TEXT_7 = 0.01;
   private static final double TEXT_8 = 0.01;
   private static final double TEXT_9 = 0.01;
   private static final double TEXT_10 = 0.01;
   private static final double TEXT_11 = 0.9;
   private static final double TEXT_12 = 0.01;
   private static final double TEXT_13 = 0.5;
   private static final double TEXT_14 = 0.5;
   private static final float TEXT_15 = 90.0F;

   private void update() {
      if (mc.player != null && mc.gameMode != null) {
         Inventory var1 = mc.player.getInventory();
         if (this.enabled3 && this.count2 != -1 && this.count3 != -1) {
            mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, this.count2, this.count3, ContainerInput.SWAP, mc.player);
         }

         if (this.count >= 0 && this.count < 9) {
            var1.setSelectedSlot(this.count);
         }

         this.disable7();
      } else {
         this.disable7();
      }
   }

   private KeyMapping[] getMovementKeys() {
      return new KeyMapping[]{
         mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft, mc.options.keyRight, mc.options.keyJump, mc.options.keySprint
      };
   }

   private int findSugarCaneSlot() {
      if (mc.player == null) {
         return -1;
      }

      Inventory var1 = mc.player.getInventory();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = var1.getItem(var2);
         if (!var3.isEmpty() && var3.is(Items.SUGAR_CANE)) {
            return var2;
         }
      }

      return -1;
   }

   private boolean canClimb2() {
      BlockPos var1 = mc.player.blockPosition();
      BlockPos var2 = var1.above();
      return this.isBanner(var1) || this.isBanner(var2);
   }

   private boolean isBanner(BlockPos var1) {
      Block var2 = mc.level.getBlockState(var1).getBlock();
      return var2 == Blocks.BANNER.white() || var2 == Blocks.WALL_BANNER.white();
   }

   private void disable7() {
      this.enabled3 = false;
      this.count2 = -1;
      this.count3 = -1;
   }

   private void climb(AimTargetEvent var1) {
      int var2 = this.findSugarCaneSlot();
      if (var2 == -1) {
         ChatUtil.sendChatMessage(NUZHEN_SAKHARNYY_TROSTNIK2);
         this.disable();
      } else {
         if (this.stopwatch.hasElapsed(TEXT_22) && mc.player.horizontalCollision) {
            this.climb(var1, var2, Spider.SpiderClimbMode.REED);
            this.stopwatch.reset();
         }
      }
   }

   private boolean canClimb() {
      AABB var1 = mc.player.getBoundingBox().inflate(TEXT_6);
      int var2 = Mth.floor(var1.minX - TEXT_7);
      int var3 = Mth.floor(var1.maxX + TEXT_8);
      int var4 = Mth.floor(var1.minY);
      int var5 = Mth.floor(var1.maxY);
      int var6 = Mth.floor(var1.minZ - TEXT_9);
      int var7 = Mth.floor(var1.maxZ + TEXT_10);

      for (int var8 = var2; var8 <= var3; var8++) {
         for (int var9 = var4; var9 <= var5; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
               BlockPos var11 = new BlockPos(var8, var9, var10);
               BlockState var12 = mc.level.getBlockState(var11);
               if (!var12.isAir()) {
                  VoxelShape var13 = var12.getCollisionShape(mc.level, var11);
                  if (!var13.isEmpty()) {
                     AABB var14 = var13.bounds().move(var11);
                     double var15 = var14.getXsize();
                     double var17 = var14.getYsize();
                     double var19 = var14.getZsize();
                     boolean var21 = (var15 < 1.0 || var19 < 1.0) && var17 >= TEXT_11;
                     if (var21) {
                        AABB var22 = new AABB(var11.getX(), var11.getY(), var11.getZ(), var11.getX() + 1.0, var11.getY() + 1.0, var11.getZ() + 1.0);
                        if (var1.intersects(var14) || var1.intersects(var22)) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private void switchSlot(int var1) {
      if (mc.player != null && mc.gameMode != null) {
         Inventory var2 = mc.player.getInventory();
         int var3 = var2.getSelectedSlot();
         if (var1 != var3) {
            if (this.enabled3) {
               this.update();
               var3 = var2.getSelectedSlot();
            }

            this.count = var3;
            if (var1 < 9) {
               var2.setSelectedSlot(var1);
            } else {
               mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, var1, var3, ContainerInput.SWAP, mc.player);
               this.count2 = var1;
               this.count3 = var3;
               this.enabled3 = true;
            }
         }
      }
   }

   private void update12() {
      BlockPos var1 = BlockPos.containing(mc.player.getX(), mc.player.getY() - TEXT_12, mc.player.getZ());
      this.placeBlock(var1);
   }

   private void onAimTarget2(AimTargetEvent var1) {
      if (this.enabled22) {
         this.onAimTarget(var1);
      } else {
         int var2 = this.findBannerSlot();
         if (var2 == -1) {
            ChatUtil.sendChatMessage(NUZHEN_BELYY_FLAG2);
            this.disable();
         } else {
            boolean var3 = mc.player.horizontalCollision || this.canClimb2();
            if (this.stopwatch.hasElapsed(TEXT_32) && var3) {
               if (var2 >= 9) {
                  var1.setValue2(TEXT_42);
                  this.startClimb(var2);
               } else {
                  this.climb(var1, var2, Spider.SpiderClimbMode.WHITE_FLAG);
               }

               this.stopwatch.reset();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.disable7();
      this.enabled22 = false;
      if (mc.player != null) {
         this.count = mc.player.getInventory().getSelectedSlot();
         if (this.mode.matchesOption(FUNTIMEV42) && this.findSugarCaneSlot() == -1) {
            ChatUtil.sendChatMessage(NUZHEN_SAKHARNYY_TROSTNIK);
            this.toggle();
            return;
         }

         if (this.mode.matchesOption(WHITEFLAGS2) && this.findBannerSlot() == -1) {
            ChatUtil.sendChatMessage(NUZHEN_BELYY_FLAG);
            this.toggle();
            return;
         }
      }

      super.onEnable();
   }

   private void releaseKeys() {
      for (KeyMapping var4 : this.getMovementKeys()) {
         var4.setDown(false);
      }

      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(true);
   }

   public void onAimTarget4(AimTargetEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         mc.options.keyUse.setDown(false);
         if (this.mode.matchesOption(FUNTIME_PRYZHKI2)) {
            this.jump(var1);
         } else if (this.mode.matchesOption(FUNTIMEV43)) {
            this.climb(var1);
         } else {
            if (this.mode.matchesOption(WHITEFLAGS3)) {
               this.onAimTarget2(var1);
            }
         }
      }
   }

   private int findBannerSlot() {
      if (mc.player == null) {
         return -1;
      }

      Inventory var1 = mc.player.getInventory();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = var1.getItem(var2);
         if (!var3.isEmpty() && var3.is((Item)Items.BANNER.white())) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public void onDisable() {
      this.update();
      this.disable5();
      if (mc.options != null) {
         mc.options.keyUse.setDown(false);
      }

      super.onDisable();
   }

   private void onAimTarget(AimTargetEvent var1) {
      this.releaseKeys();
      var1.setValue2(TEXT_15);
      int var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue();
      if (mc.player.tickCount - this.count4 > var2) {
         int var3 = mc.player.getInventory().getSelectedSlot();
         this.climb(var1, var3, Spider.SpiderClimbMode.WHITE_FLAG);
         this.disable5();
         this.stopwatch.reset();
      }
   }

   public Spider() {
      super(SPIDER, LAZIT_STENAM, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(
         MODE, new ModuleOption(FUNTIMEV4), new ModuleOption(WHITEFLAGS), new ModuleOption(FUNTIME_PRYZHKI)
      );
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onAimTarget4;
      this.count = -1;
      this.count2 = -1;
      this.count3 = -1;
      this.enabled3 = false;
      this.addSettings(this.mode);
   }

   private void startClimb(int var1) {
      this.releaseKeys();
      this.switchSlot(var1);
      this.count4 = mc.player.tickCount;
      this.enabled22 = true;
   }

   private void climb() {
      BlockPos var1 = mc.player.blockPosition().below();

      for (int var2 = 0; var2 < 10; var2++) {
         BlockPos var3 = var1.above(var2);
         Block var4 = mc.level.getBlockState(var3).getBlock();
         if (var4 != Blocks.SUGAR_CANE) {
            break;
         }

         var1 = var3;
      }

      BlockPos var5 = var1.above();
      if (mc.level.getBlockState(var5).isAir()) {
         this.placeBlock(var1);
      }
   }

   private void climb(AimTargetEvent var1, int var2, Spider.SpiderClimbMode var3) {
      var1.setValue2(TEXT_5);
      var1.setEnabled2(true);
      mc.player.setOnGround(true);
      mc.player.verticalCollision = true;
      mc.player.needsSync = true;
      mc.player.jumpFromGround();
      this.switchSlot(var2);
      switch (var3) {
         case REED:
            this.climb();
            break;
         case WHITE_FLAG:
            this.update12();
      }
   }

   private void placeBlock(BlockPos var1) {
      if (mc.player != null && mc.gameMode != null) {
         Vec3 var2 = new Vec3(var1.getX() + TEXT_13, var1.getY() + 1.0, var1.getZ() + TEXT_14);
         BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
         InteractionResult var4 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var3);
         if (var4.consumesAction()) {
            mc.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private void jump(AimTargetEvent var1) {
      if (this.stopwatch.hasElapsed(TEXT_16)) {
         if (this.canClimb()) {
            if (mc.options.keyJump.isDown()) {
               var1.setEnabled2(true);
               mc.player.setOnGround(true);
               mc.player.jumpFromGround();
            }
         }
      }
   }

   private void disable5() {
      this.enabled22 = false;
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(false);
      if (mc.gui.screen() == null && mc.options != null) {
         for (KeyMapping var4 : this.getMovementKeys()) {
            var4.setDown(InputConstants.isKeyDown(mc.getWindow(), var4.key.getValue()));
         }
      }
   }

   private enum SpiderClimbMode {
      REED,
      WHITE_FLAG;
   }
}
