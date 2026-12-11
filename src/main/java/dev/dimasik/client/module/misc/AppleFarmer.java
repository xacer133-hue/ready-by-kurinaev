package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.LinearRotationSmoother;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class AppleFarmer extends Module {
   private final LinearRotationSmoother linearRotationSmoother = new LinearRotationSmoother();
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private static final String APPLE_FARMER = "Apple Farmer";
   private static final String AVTOMATICHESKI_FARMIT_YABLOKI = "Автоматически фармит яблоки";
   private static final double TEXT_110 = 5.0;
   private static final double TEXT_26 = 5.0;
   private static final double TEXT_32 = 16.0;
   private static final float TEXT_42 = 0.15F;
   private static final double TEXT_5 = 0.5;
   private static final double TEXT_6 = 0.5;
   private static final double TEXT_7 = 5.0;
   private static final String CHEST = "chest";
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 4.0F;
   private static final float TEXT_10 = -30.0F;
   private static final float TEXT_11 = 30.0F;
   private static final double TEXT_12 = -1.0;
   private static final float TEXT_13 = 4.0F;
   private static final float TEXT_14 = -90.0F;
   private static final float TEXT_15 = 90.0F;
   private static final double TEXT_16 = 20.0;
   private static final float TEXT_17 = 0.31F;
   private static final double TEXT_18 = 0.5;
   private static final float TEXT_19 = 0.73F;
   private static final float TEXT_20 = 1.1F;
   private static final double TEXT_21 = 0.3;
   private static final float TEXT_22 = 1.7F;
   private static final float TEXT_23 = 2.6F;
   private static final double TEXT_24 = 0.2;
   private static final double TEXT_25 = 8.0;
   private static final double amount = Double.MAX_VALUE;
   private static final double amount2 = Double.MAX_VALUE;

   private void useOnBlock2(BlockPos var1) {
      if (var1 != null && this.isLookingAt(Vec3.atCenterOf(var1)) && mc.player.tickCount % 4 == 0) {
         Vec3 var2 = Vec3.atCenterOf(var1);
         Vec3 var3 = new AABB(var1).clip(mc.player.getEyePosition(), var2).orElse(var2);
         mc.gameMode
            .useItemOn(mc.player, InteractionHand.MAIN_HAND, new BlockHitResult(var3, Direction.getApproximateNearest(var3.subtract(var2)), var1, false));
      }
   }

   private void clickSlot(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      mc.gameMode.handleContainerInput(var1.containerId, var2, var3, var4, mc.player);
   }

   private boolean needsSupplies() {
      return ItemActionUtil.countItem(Items.OAK_SAPLING) == 0 || ItemActionUtil.countItem(Items.BONE_MEAL) == 0;
   }

   private void update() {
      float var1 = this.getWave();
      this.updateRotation(var1 * TEXT_8, Mth.clamp(var1 / TEXT_9, TEXT_10, TEXT_11));
      if (mc.player.tickCount % 5 == 0) {
         InventoryMenu var2 = mc.player.inventoryMenu;
         int var3 = -1;
         int var4 = -1;

         for (Slot var6 : var2.slots) {
            if (this.isPlayerInventorySlot(var6) && var6.getItem().is(Items.OAK_SAPLING) && var6.getItem().getCount() > var4) {
               var4 = var6.getItem().getCount();
               var3 = var6.index;
            }
         }

         for (Slot var9 : var2.slots) {
            if (this.isPlayerInventorySlot(var9)) {
               ItemStack var7 = var9.getItem();
               if (var7.is(Items.STICK) || var7.is(Items.OAK_SAPLING) && var9.index != var3) {
                  this.clickSlot(var2, var9.index, 1, ContainerInput.THROW);
               }
            }
         }
      }
   }

   private boolean selectItem(Predicate<ItemStack> var1) {
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         if (var1.test(mc.player.getInventory().getItem(var3))) {
            var2 = var3;
            break;
         }
      }

      if (var2 < 0) {
         return false;
      }

      if (var2 < 9) {
         mc.player.getInventory().selected = var2;
         return true;
      }

      if (mc.player.tickCount % 4 != 0) {
         return true;
      }

      int var5 = mc.player.getInventory().selected;

      for (int var4 = 0; var4 < 9; var4++) {
         if (mc.player.getInventory().getItem(var4).isEmpty()) {
            var5 = var4;
            break;
         }
      }

      int var6 = var2 < 9 ? var2 + 36 : var2;
      mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, var6, var5, ContainerInput.SWAP, mc.player);
      mc.player.getInventory().selected = var5;
      return true;
   }

   private int moveItems(AbstractContainerMenu var1, boolean var2, int var3, Predicate<ItemStack> var4) {
      int var5 = 0;

      for (Slot var7 : var1.slots) {
         if (var5 >= var3) {
            break;
         }

         if (this.isPlayerInventorySlot(var7) != var2 && var4.test(var7.getItem())) {
            this.clickSlot(var1, var7.index, 0, ContainerInput.QUICK_MOVE);
            var5++;
         }
      }

      return var5;
   }

   private boolean isPlayerInventorySlot(Slot var1) {
      return var1.container == mc.player.getInventory();
   }

   private double getViewDistance(BlockPos var1) {
      Vec3 var2 = mc.player.getEyePosition();
      Vec3 var3 = mc.player.getViewVector(1.0F);
      Vec3 var4 = Vec3.atCenterOf(var1).subtract(var2);
      double var5 = var4.dot(var3);
      return var5 <= 0.0 ? amount : var4.subtract(var3.scale(var5)).lengthSqr();
   }

   private int findSlot(Item var1) {
      for (Slot var3 : mc.player.inventoryMenu.slots) {
         if (this.isPlayerInventorySlot(var3) && var3.getItem().is(var1)) {
            return var3.index;
         }
      }

      return -1;
   }

   private void useOnBlock(BlockPos var1) {
      boolean var2 = mc.level.getBlockState(var1.above()).getBlock() instanceof SaplingBlock;
      Predicate<ItemStack> var3 = var2 ? (ItemStack var0) -> var0.is(Items.BONE_MEAL) : (ItemStack var0) -> var0.getItem() instanceof BlockItem var1x ? var1x.getBlock() instanceof SaplingBlock : false;
      if (!var3.test(mc.player.getMainHandItem())) {
         this.selectItem(var3);
      } else {
         Vec3 var4 = new Vec3(var1.getX() + TEXT_5, var1.getY() + 1, var1.getZ() + TEXT_6);
         if (this.isLookingAt(var4) && mc.player.tickCount % 4 == 0) {
            BlockPos var5 = var2 ? var1.above() : var1;
            mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, new BlockHitResult(var4, Direction.UP, var5, false));
            mc.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private boolean isLookingAt(Vec3 var1) {
      Vec3 var2 = mc.player.getEyePosition();
      Vec3 var3 = var1.subtract(var2).normalize();
      float var4 = (float)Math.toDegrees(Math.atan2(-var3.x, var3.z));
      float var5 = (float)Math.toDegrees(-Math.asin(Mth.clamp(var3.y, TEXT_12, 1.0)));
      float var6 = this.getWave();
      this.updateRotation(var4 + var6 / 2.0F, Mth.clamp(var5 + var6 / TEXT_13, TEXT_14, TEXT_15));
      float var7 = Mth.wrapDegrees(var4 - mc.player.getYRot());
      float var8 = var5 - mc.player.getXRot();
      return Math.hypot(var7, var8) < TEXT_16;
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         if (mc.player.tickCount % 600 < 10) {
            if (mc.player.getMainHandItem().getItem() instanceof AxeItem) {
               mc.player.getInventory().selected = ThreadLocalRandom.current().nextInt(9);
            }
         } else {
            BlockPos var2 = this.findNearestBlock(TEXT_110, var0 -> var0.is(BlockTags.LEAVES), this::getViewDistance);
            if (var2 != null) {
               this.breakBlock(var2, var0 -> var0.getItem() instanceof ShearsItem);
            } else {
               BlockPos var3 = this.findNearestBlock(TEXT_26, var0 -> var0.is(BlockTags.LOGS), var0 -> var0.getY());
               if (var3 != null) {
                  this.breakBlock(var3, var0 -> var0.getItem() instanceof AxeItem);
               } else if (mc.gui.screen() instanceof ContainerScreen) {
                  this.openContainer();
               } else if (ItemActionUtil.countItem(Items.BONE) > 0 && ItemActionUtil.countItem(Items.BONE_MEAL) == 0) {
                  this.tick();
               } else if (!this.hasEnoughItems() && !this.needsSupplies()) {
                  BlockPos var4 = this.findNearestBlock(TEXT_32, var0 -> var0.is(BlockTags.DIRT), this::getDistanceSq);
                  if (var4 != null) {
                     if (ItemActionUtil.countItem(Items.STICK) <= 128 && ItemActionUtil.countItem(Items.OAK_SAPLING) <= 128) {
                        this.useOnBlock(var4);
                     } else {
                        this.update();
                     }
                  }
               } else {
                  this.openContainer();
               }
            }
         }
      }
   }

   private boolean hasEnoughItems() {
      return ItemActionUtil.countItem(Items.APPLE) > 128 || ItemActionUtil.countItem(Items.OAK_LOG) > 192;
   }

   private void breakBlock(BlockPos var1, Predicate<ItemStack> var2) {
      if (!var2.test(mc.player.getMainHandItem())) {
         this.selectItem(var2);
      } else if (!(mc.player.getMainHandItem().getItem() instanceof AxeItem) || !(mc.player.getAttackStrengthScale(0.0F) <= TEXT_42)) {
         Vec3 var3 = Vec3.atCenterOf(var1);
         if (this.isLookingAt(var3)) {
            Vec3 var4 = new AABB(var1).clip(mc.player.getEyePosition(), var3).orElse(var3);
            mc.gameMode.continueDestroyBlock(var1, Direction.getApproximateNearest(var4.subtract(var3)));
            mc.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private void tick() {
      if (mc.player.tickCount % 2 == 0) {
         InventoryMenu var1 = mc.player.inventoryMenu;
         if (var1.getSlot(0).getItem().is(Items.BONE_MEAL)) {
            this.clickSlot(var1, 0, 0, ContainerInput.QUICK_MOVE);
            mc.player.closeContainer();
         } else {
            int var2 = this.findSlot(Items.BONE);
            if (var2 >= 0) {
               this.clickSlot(var1, var2, 0, ContainerInput.PICKUP);
               this.clickSlot(var1, 1, 0, ContainerInput.PICKUP);
            }
         }
      }
   }

   public AppleFarmer() {
      super(APPLE_FARMER, AVTOMATICHESKI_FARMIT_YABLOKI, Category.MISC);
   }

   private void openContainer() {
      if (!(mc.gui.screen() instanceof ContainerScreen var1)) {
         this.useOnBlock2(this.findNearestBlock(TEXT_7, var1x -> var1x.is(this.hasEnoughItems() ? Blocks.CHEST : Blocks.BARREL), this::getDistanceSq));
      } else if (mc.player.tickCount % 50 == 0) {
         mc.player.closeContainer();
      } else if (mc.player.tickCount % 2 == 0) {
         AbstractContainerMenu var6 = var1.getMenu();
         boolean var3 = var1.getTitle().getContents() instanceof TranslatableContents var4 && var4.getKey().contains(CHEST);
         int var7 = var3
            ? this.moveItems(var6, false, 5, var0 -> var0.is(Items.APPLE) || var0.is(Items.OAK_LOG))
            : (this.needsSupplies() ? this.moveItems(var6, true, 3, this::isPlantable) : 0);
         if (var7 == 0) {
            mc.player.closeContainer();
         }
      }
   }

   private double getDistanceSq(BlockPos var1) {
      return mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1));
   }

   private boolean isPlantable(ItemStack var1) {
      return var1.getItem() instanceof BlockItem var2 && var2.getBlock() instanceof SaplingBlock ? true : var1.is(Items.BONE_MEAL);
   }

   private void updateRotation(float var1, float var2) {
      this.linearRotationSmoother.setTarget(var1, var2);
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.linearRotationSmoother, 3, 1);
   }

   private float getWave() {
      float var1 = mc.player.tickCount + mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      return (float)(
         (Math.sin(var1 * TEXT_17) * TEXT_18 + Math.sin(var1 * TEXT_19 + TEXT_20) * TEXT_21 + Math.sin(var1 * TEXT_22 + TEXT_23) * TEXT_24) * TEXT_25
      );
   }

   private BlockPos findNearestBlock(double var1, Predicate<BlockState> var3, ToDoubleFunction<BlockPos> var4) {
      BlockPos var5 = mc.player.blockPosition();
      BlockPos var6 = null;
      double var7 = amount2;
      double var9 = var1 * var1;
      int var11 = (int)Math.ceil(var1);
      MutableBlockPos var12 = new MutableBlockPos();

      for (int var13 = -var11; var13 <= var11; var13++) {
         for (int var14 = -var11; var14 <= var11; var14++) {
            for (int var15 = -var11; var15 <= var11; var15++) {
               var12.set(var5.getX() + var13, var5.getY() + var14, var5.getZ() + var15);
               if (var3.test(mc.level.getBlockState(var12)) && !(this.getDistanceSq(var12) > var9)) {
                  double var16 = var4.applyAsDouble(var12);
                  if (var16 < var7) {
                     var7 = var16;
                     var6 = var12.immutable();
                  }
               }
            }
         }
      }

      return var6;
   }

   @Override
   public void onDisable() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.linearRotationSmoother);
      super.onDisable();
   }
}
