package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TPLoot extends Module {
   private static final Set<Item> itemSet = Set.of(
      Items.TOTEM_OF_UNDYING,
      Items.CRYING_OBSIDIAN,
      Items.ENCHANTED_GOLDEN_APPLE,
      Items.GOLDEN_APPLE,
      Items.ELYTRA,
      Items.NAME_TAG,
      Items.NETHERITE_INGOT,
      Items.NETHERITE_CHESTPLATE,
      Items.NETHERITE_HELMET,
      Items.NETHERITE_BOOTS,
      Items.NETHERITE_LEGGINGS,
      Items.NETHERITE_SWORD,
      Items.PLAYER_HEAD
   );
   private static final double TEXT_110 = 65.0;
   private static final double TEXT_210 = 0.001;
   private static final double TEXT_310 = 0.25;
   private static final double TEXT_410 = 0.29;
   private static final double TEXT_5 = 1.8;
   private static final long TEXT_6 = 250000000L;
   private static final long TEXT_7 = 450000000L;
   private static final long TEXT_8 = 900000000L;
   private static final int TEXT_9 = 10;
   private static final int TEXT_10 = 10;
   private static final int TEXT_11 = 1;
   private static final int TEXT_12 = 1;
   private static final int TEXT_13 = 2;
   private static final int TEXT_14 = 8;
   private static final int TEXT_15 = 40;
   private static final int TEXT_16 = 100;
   private final MultiChoiceSetting vozvrat;
   private final SliderSetting delayHome;
   private final SliderSetting radius;
   private final EventListener<PlayerTickEvent> eventListener;
   private final Stopwatch stopwatch;
   private final Set<Integer> integerSet;
   private TPLoot.TpLootPhase tpLootPhase;
   private Vec3 position;
   private Vec3 position2;
   private boolean enabled3;
   private boolean enabled22;
   private int count;
   private int count2;
   private int count3;
   private long time;
   private long time2;
   private static final String TPLOOT = "TPLoot";
   private static final String TELEPORTIRUETSYA_K_TSENNYM = "Телепортируется к ценным предметам";
   private static final String VOZVRAT = "Возврат";
   private static final String BACK = "Назад";
   private static final String HOME = "/home";
   private static final String NIKUDA = "Никуда";
   private static final String DELAY_HOME = "Задержка /home";
   private static final float TEXT_17 = 100.0F;
   private static final float TEXT_18 = 50.0F;
   private static final float TEXT_19 = 200.0F;
   private static final float TEXT_20 = 10.0F;
   private static final String RADIUS = "Радиус";
   private static final float TEXT_21 = 100.0F;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 150.0F;
   private static final float TEXT_24 = 5.0F;
   private static final String BACK2 = "Назад";
   private static final long TEXT_25 = 900000000L;
   private static final String HOME2 = "/home";
   private static final long TEXT_26 = 450000000L;
   private static final String HOME3 = "/home";
   private static final String HOME_HOME = "home home";
   private static final long TEXT_27 = 450000000L;
   private static final double amount = -Double.MAX_VALUE;
   private static final double TEXT_28 = 10000.0;
   private static final double TEXT_29 = 0.5;
   private static final double TEXT_30 = 0.5;
   private static final double TEXT_31 = 65.0;
   private static final long TEXT_32 = 250000000L;
   private static final long TEXT_33 = 250000000L;
   private static final double TEXT_34 = 65.0;
   private static final double amount2 = Double.MAX_VALUE;
   private static final double TEXT_35 = 0.5;
   private static final double TEXT_36 = 0.5;
   private static final double TEXT_37 = 0.5;
   private static final double TEXT_38 = 0.5;
   private static final double TEXT_39 = 0.001;
   private static final double TEXT_40 = 65.0;
   private static final double TEXT_41 = 0.001;
   private static final double amount3 = Double.MAX_VALUE;
   private static final double TEXT_42 = 0.5;
   private static final double TEXT_43 = 0.5;
   private static final double TEXT_44 = 65.001;
   private static final double TEXT_45 = 0.25;
   private static final double TEXT_46 = 0.29;
   private static final double TEXT_47 = 0.29;
   private static final double TEXT_48 = 0.29;
   private static final double TEXT_49 = 1.8;
   private static final double TEXT_50 = 0.29;
   private static final double TEXT_51 = 0.16;
   private static final String HOME4 = "/home";

   @Override
   public void onEnable() {
      this.reset33();
   }

   private void moveToTarget() {
      if (this.position != null) {
         TPLoot.TpLootMoveResult var1 = this.moveToLoot(this.position, TEXT_27);
         if (var1 == TPLoot.TpLootMoveResult.REACHED) {
            this.position = null;
            this.reset();
         } else if (var1 == TPLoot.TpLootMoveResult.MOVED) {
            this.count3 = 0;
         } else {
            if (var1 == TPLoot.TpLootMoveResult.BLOCKED && ++this.count3 >= 100) {
               this.position = null;
               this.reset();
            }
         }
      }
   }

   private boolean isNear(TPLoot.TpLootTarget var1) {
      double var2 = mc.player.getX() - var1.x();
      double var4 = mc.player.getY() - var1.feetY();
      double var6 = mc.player.getZ() - var1.z();
      return var2 * var2 + var4 * var4 + var6 * var6 <= TEXT_51;
   }

   private void addItem(ItemEntity var1) {
      this.integerSet.add(var1.getId());
      this.reset36();
   }

   private TPLoot.TpLootTarget findTarget(double var1, double var3) {
      double var5 = mc.player.getX();
      double var7 = mc.player.getZ();
      double var9 = var1 - var5;
      double var11 = var3 - var7;
      double var13 = Math.hypot(var9, var11);
      if (var13 <= TEXT_39) {
         return null;
      }

      for (double var15 = Math.min(var13, TEXT_40); var15 > TEXT_41; var15 -= Math.min(1.0, var15)) {
         double var17 = var15 / var13;
         double var19 = var5 + var9 * var17;
         double var21 = var7 + var11 * var17;
         TPLoot.TpLootTarget var23 = this.findNearestTarget(var5, var7, var19, var21, var1, var3);
         if (var23 != null) {
            return var23;
         }
      }

      return null;
   }

   private TPLoot.TpLootMoveResult moveToItem(ItemEntity var1) {
      double var2 = Math.floor(var1.getX()) + TEXT_29;
      double var4 = Math.floor(var1.getZ()) + TEXT_30;
      double var6 = this.getHorizontalDistance(var2, var4);
      if (var6 > TEXT_31) {
         if (this.isActiveWithin(TEXT_32)) {
            return TPLoot.TpLootMoveResult.WAITING;
         }

         TPLoot.TpLootTarget var9 = this.findTarget(var2, var4);
         if (var9 == null) {
            return TPLoot.TpLootMoveResult.BLOCKED;
         }

         this.teleportTo(var9);
         return TPLoot.TpLootMoveResult.MOVED;
      } else {
         TPLoot.TpLootTarget var8 = this.findTarget(var1.getX(), var1.getY(), var1.getZ());
         if (var8 == null) {
            return TPLoot.TpLootMoveResult.BLOCKED;
         }

         if (this.isNear(var8)) {
            return TPLoot.TpLootMoveResult.REACHED;
         }

         if (this.isActiveWithin(TEXT_33)) {
            return TPLoot.TpLootMoveResult.WAITING;
         }

         this.teleportTo(var8);
         return TPLoot.TpLootMoveResult.MOVED;
      }
   }

   private void tick() {
      if (this.position2 == null) {
         this.reset();
      } else if (System.nanoTime() >= this.time2) {
         TPLoot.TpLootMoveResult var1 = this.moveToLoot(this.position2, TEXT_26);
         if (var1 == TPLoot.TpLootMoveResult.REACHED) {
            this.reset();
         } else if (var1 == TPLoot.TpLootMoveResult.MOVED) {
            this.count3 = 0;
         } else {
            if (var1 == TPLoot.TpLootMoveResult.BLOCKED && ++this.count3 >= 100) {
               this.reset();
            }
         }
      }
   }

   private void update() {
      ItemEntity var1 = this.findItem();
      if (var1 == null) {
         this.reset36();
         if (this.enabled3) {
            this.advancePhase();
         } else {
            this.position2 = null;
         }
      } else {
         if (this.position2 == null) {
            this.position2 = mc.player.position();
         }

         this.enabled3 = true;
         this.updateTargetItem(var1);
         switch (this.moveToItem(var1)) {
            case WAITING:
            default:
               break;
            case MOVED:
               this.count3 = 0;
               this.count2 = 0;
               break;
            case REACHED:
               this.count3 = 0;
               this.count2++;
               if (this.count2 >= 40) {
                  this.addItem(var1);
               }
               break;
            case BLOCKED:
               this.count3++;
               this.count2 = 0;
               if (this.count3 >= 100) {
                  this.addItem(var1);
               }
         }
      }
   }

   private void returnHome() {
      if (!this.vozvrat.matchesOption(HOME3)) {
         this.advancePhase();
      } else if (this.stopwatch.hasElapsed(this.delayHome.getValue().longValue())) {
         if (mc.getConnection() != null) {
            mc.getConnection().sendCommand(HOME_HOME);
         }

         this.reset();
      }
   }

   private boolean isValidItem(ItemEntity var1) {
      return var1.isAlive() && !var1.getItem().isEmpty() && !this.integerSet.contains(var1.getId()) && itemSet.contains(var1.getItem().getItem());
   }

   private boolean canTeleportTo(double var1, double var3, double var5) {
      AABB var7 = new AABB(var1 - TEXT_46, var3, var5 - TEXT_47, var1 + TEXT_48, var3 + TEXT_49, var5 + TEXT_50);
      return mc.level.noCollision(mc.player, var7);
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (mc.player.getHealth() <= 0.0F) {
            if (this.position == null) {
               this.position = mc.player.position();
            }

            this.reset();
         } else if (this.position != null) {
            this.moveToTarget();
         } else {
            switch (this.tpLootPhase) {
               case SEARCH:
                  this.update();
                  break;
               case RETURN:
                  this.tick();
                  break;
               case HOME:
                  this.returnHome();
            }
         }
      }
   }

   private void sendPositions(double var1, double var3, double var5, int var7) {
      boolean var8 = mc.player.onGround();
      boolean var9 = mc.player.horizontalCollision;

      for (int var10 = 0; var10 < var7; var10++) {
         mc.player.connection.send(new Pos(var1, var3, var5, var8, var9));
      }
   }

   private ItemEntity findItem() {
      double var1 = this.radius.getValue().floatValue();
      double var3 = var1 * var1;
      ItemEntity var5 = null;
      double var6 = amount;

      for (Entity var9 : mc.level.entitiesForRendering()) {
         if (var9 instanceof ItemEntity var10 && this.isValidItem(var10)) {
            double var11 = mc.player.distanceToSqr(var10);
            if (!(var11 > var3)) {
               double var13 = this.getItemPriority(var10.getItem().getItem()) * TEXT_28 - var11;
               if (!(var13 <= var6)) {
                  var6 = var13;
                  var5 = var10;
               }
            }
         }
      }

      return var5;
   }

   private boolean canStand(int var1, int var2, int var3) {
      BlockPos var4 = new BlockPos(var1, var2, var3);
      BlockState var5 = mc.level.getBlockState(var4);
      return var5.getCollisionShape(mc.level, var4).isEmpty() ? false : this.canTeleportTo(var1 + TEXT_37, var2 + 1.0, var3 + TEXT_38);
   }

   private TPLoot.TpLootTarget findTarget(double var1, double var3, double var5) {
      int var7 = Mth.floor(var1);
      int var8 = Mth.floor(var3) - 1;
      int var9 = Mth.floor(var5);
      TPLoot.TpLootTarget var10 = null;
      double var11 = amount2;

      for (int var13 = -1; var13 <= 1; var13++) {
         for (int var14 = -1; var14 <= 1; var14++) {
            int var15 = var7 + var13;
            int var16 = var9 + var14;
            double var17 = var15 + TEXT_35;
            double var19 = var16 + TEXT_36;
            if (this.isChunkLoaded(var17, var19)) {
               for (int var21 = 2; var21 >= -8; var21--) {
                  int var22 = var8 + var21;
                  double var23 = var22 + 1.0;
                  if (this.canStand(var15, var22, var16)) {
                     double var25 = var17 - var1;
                     double var27 = var23 - var3;
                     double var29 = var19 - var5;
                     double var31 = var25 * var25 + var27 * var27 + var29 * var29;
                     if (!(var31 >= var11)) {
                        var11 = var31;
                        var10 = new TPLoot.TpLootTarget(var17, var23, var19);
                     }
                  }
               }
            }
         }
      }

      return var10;
   }

   private TPLoot.TpLootMoveResult moveToLoot(Vec3 var1, long var2) {
      double var4 = var1.x;
      double var6 = var1.z;
      double var8 = this.getHorizontalDistance(var4, var6);
      if (var8 > TEXT_34) {
         if (this.isActiveWithin(var2)) {
            return TPLoot.TpLootMoveResult.WAITING;
         }

         TPLoot.TpLootTarget var11 = this.findTarget(var4, var6);
         if (var11 == null) {
            return TPLoot.TpLootMoveResult.BLOCKED;
         }

         this.teleportTo(var11);
         return TPLoot.TpLootMoveResult.MOVED;
      } else {
         if (!this.isChunkLoaded(var4, var6)) {
            return TPLoot.TpLootMoveResult.BLOCKED;
         }

         TPLoot.TpLootTarget var10 = this.resolveTarget(var1);
         if (var10 == null) {
            return TPLoot.TpLootMoveResult.BLOCKED;
         }

         if (this.isNear(var10)) {
            return TPLoot.TpLootMoveResult.REACHED;
         }

         if (this.isActiveWithin(var2)) {
            return TPLoot.TpLootMoveResult.WAITING;
         }

         this.teleportTo(var10);
         return TPLoot.TpLootMoveResult.MOVED;
      }
   }

   private void advancePhase() {
      this.reset36();
      if (this.vozvrat.matchesOption(BACK2) && this.position2 != null) {
         this.tpLootPhase = TPLoot.TpLootPhase.RETURN;
         this.count3 = 0;
         this.time2 = System.nanoTime() + TEXT_25;
      } else if (this.vozvrat.matchesOption(HOME2)) {
         this.tpLootPhase = TPLoot.TpLootPhase.HOME;
         this.stopwatch.reset();
      } else {
         this.reset();
      }
   }

   private void reset33() {
      this.position = null;
      this.reset();
   }

   private double getHorizontalDistance(double var1, double var3) {
      return Math.hypot(var1 - mc.player.getX(), var3 - mc.player.getZ());
   }

   @Override
   public void onDisable() {
      this.reset33();
      super.onDisable();
   }

   private void teleportTo(TPLoot.TpLootTarget var1) {
      if (mc.player != null && mc.player.connection != null) {
         Vec3 var2 = mc.player.position();
         this.sendPositions(var2.x, var2.y, var2.z, 10);
         mc.player.setDeltaMovement(Vec3.ZERO);
         this.sendPositions(var1.x(), var1.feetY(), var1.z(), 10);
         mc.player.setPos(var1.x(), var1.feetY(), var1.z());
         this.enabled22 = true;
         this.time = System.nanoTime();
      }
   }

   private Integer findSurface(int var1, int var2) {
      int var3 = Math.min(mc.level.getHeight(Types.WORLD_SURFACE, var1, var2) - 1, mc.level.getMaxY());

      for (int var4 = var3; var4 >= mc.level.getMinY(); var4--) {
         BlockPos var5 = new BlockPos(var1, var4, var2);
         if (!mc.level.getBlockState(var5).getCollisionShape(mc.level, var5).isEmpty()) {
            return var4;
         }
      }

      return null;
   }

   public TPLoot() {
      super(TPLOOT, TELEPORTIRUETSYA_K_TSENNYM, Category.MOVEMENT);
      this.vozvrat = new MultiChoiceSetting(
         VOZVRAT, new ModuleOption(BACK), new ModuleOption(HOME), new ModuleOption(NIKUDA)
      );
      this.delayHome = new SliderSetting(DELAY_HOME, TEXT_17, TEXT_18, TEXT_19).setValue4(TEXT_20).visibleWhen(() -> this.vozvrat.matchesOption(HOME4));
      this.radius = new SliderSetting(RADIUS, TEXT_21, TEXT_22, TEXT_23).setValue4(TEXT_24);
      this.eventListener = this::tick;
      this.stopwatch = new Stopwatch();
      this.integerSet = new HashSet<>();
      this.tpLootPhase = TPLoot.TpLootPhase.SEARCH;
      this.count = -1;
      this.addSettings(this.vozvrat, this.delayHome, this.radius);
   }

   private void reset() {
      this.tpLootPhase = TPLoot.TpLootPhase.SEARCH;
      this.position2 = null;
      this.enabled3 = false;
      this.integerSet.clear();
      this.reset36();
      this.enabled22 = false;
      this.time = 0L;
      this.time2 = 0L;
      this.stopwatch.reset();
   }

   private TPLoot.TpLootTarget findNearestTarget(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var13 = Mth.floor(var5);
      int var14 = Mth.floor(var7);
      TPLoot.TpLootTarget var15 = null;
      double var16 = amount3;
      double var18 = Math.hypot(var9 - var1, var11 - var3);

      for (int var20 = -1; var20 <= 1; var20++) {
         for (int var21 = -1; var21 <= 1; var21++) {
            int var22 = var13 + var20;
            int var23 = var14 + var21;
            double var24 = var22 + TEXT_42;
            double var26 = var23 + TEXT_43;
            if (!(Math.hypot(var24 - var1, var26 - var3) > TEXT_44)
               && !(Math.hypot(var9 - var24, var11 - var26) > var18 - TEXT_45)
               && this.isChunkLoaded(var24, var26)) {
               Integer var28 = this.findSurface(var22, var23);
               if (var28 != null) {
                  double var29 = var28.intValue() + 1.0;
                  if (this.canTeleportTo(var24, var29, var26)) {
                     double var31 = var24 - var5;
                     double var33 = var26 - var7;
                     double var35 = var31 * var31 + var33 * var33;
                     if (!(var35 >= var16)) {
                        var16 = var35;
                        var15 = new TPLoot.TpLootTarget(var24, var29, var26);
                     }
                  }
               }
            }
         }
      }

      return var15;
   }

   private TPLoot.TpLootTarget resolveTarget(Vec3 var1) {
      return this.isChunkLoaded(var1.x, var1.z) && this.canTeleportTo(var1.x, var1.y, var1.z)
         ? new TPLoot.TpLootTarget(var1.x, var1.y, var1.z)
         : this.findTarget(var1.x, var1.y, var1.z);
   }

   private boolean isChunkLoaded(double var1, double var3) {
      int var5 = Mth.floor(var1) >> 4;
      int var6 = Mth.floor(var3) >> 4;
      return mc.level.getChunkSource().getChunk(var5, var6, ChunkStatus.FULL, false) != null;
   }

   private boolean isActiveWithin(long var1) {
      return this.enabled22 && System.nanoTime() - this.time < var1;
   }

   private int getItemPriority(Item var1) {
      if (var1 == Items.PLAYER_HEAD) {
         return 10;
      } else if (var1 == Items.ENCHANTED_GOLDEN_APPLE) {
         return 8;
      } else if (var1 == Items.TOTEM_OF_UNDYING || var1 == Items.ELYTRA) {
         return 5;
      } else {
         return var1 == Items.NETHERITE_INGOT ? 4 : 1;
      }
   }

   private void reset36() {
      this.count = -1;
      this.count2 = 0;
      this.count3 = 0;
   }

   private void updateTargetItem(ItemEntity var1) {
      if (this.count != var1.getId()) {
         this.count = var1.getId();
         this.count2 = 0;
         this.count3 = 0;
      }
   }

   private record TpLootTarget(double x, double feetY, double z) {
   }

   private enum TpLootPhase {
      SEARCH,
      RETURN,
      HOME;
   }

   private enum TpLootMoveResult {
      WAITING,
      MOVED,
      REACHED,
      BLOCKED;
   }
}
