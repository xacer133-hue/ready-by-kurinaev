package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.BaritoneBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.MinecartChest;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class KeyFinder extends Module {
   private final SliderSetting radiusPoiska;
   private final CheckboxSetting searchSundukov;
   private final CheckboxSetting searchVagonetok;
   private final CheckboxSetting onlyNearSpavnerom;
   private final ItemListSetting chtoBreakZa;
   private final ItemListSetting chtoLutat;
   private final CheckboxSetting ec;
   private final CheckboxSetting vykidyvatMusor;
   private final SliderSetting delayVzyatiya;
   private final SliderSetting delayOtkrytiya;
   private final SliderSetting radiusKhodba;
   private final CheckboxSetting teleport;
   private final CheckboxSetting statusChate;
   private final CheckboxSetting autoHeal;
   private final SliderSetting kogdaHealFood;
   private KeyFinder.KeyFinderTask keyFinderTask;
   private BlockPos blockPos;
   private MinecartChest minecartChest;
   private BlockPos blockPos2;
   private BlockPos blockPos3;
   private BlockPos blockPos4;
   private final Stopwatch stopwatch;
   private final Stopwatch stopwatch2;
   private final Stopwatch stopwatch3;
   private final Stopwatch stopwatch4;
   private final Stopwatch stopwatch5;
   private final Stopwatch stopwatch6;
   private final Stopwatch stopwatch7;
   private final Set<Long> longSet;
   private final Set<BlockPos> blockPosSet;
   private final Set<Long> longSet2;
   private final Set<Long> longSet3;
   private final Set<Long> longSet4;
   private boolean enabled10;
   private boolean enabled22;
   private boolean enabled3;
   private boolean enabled4;
   private boolean enabled5;
   private boolean enabled6;
   private volatile BlockPos blockPos5;
   private long time;
   private int count;
   private long time2;
   private String text3;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private int count6;
   private boolean enabled7;
   private boolean enabled8;
   private boolean enabled9;
   private long time3;
   private int count7;
   private long time4;
   private BlockPos blockPos6;
   private long time5;
   private long time6;
   private int count8;
   private static final double TEXT_110 = 65.0;
   private static final double TEXT_210 = 0.001;
   private static final long TEXT_310 = 200000000L;
   private static final long TEXT_410 = 150000000L;
   private static final long TEXT_5 = 200000000L;
   private static final int TEXT_6 = 100;
   private static final int TEXT_7 = 3;
   private static final double TEXT_8 = 2.5;
   private static final double TEXT_9 = 0.62;
   private static final int TEXT_10 = 3;
   private static final int TEXT_11 = 1;
   private static final double TEXT_12 = 0.29;
   private static final double TEXT_13 = 1.0;
   private static final double TEXT_14 = 1.8;
   private static final double TEXT_15 = 0.25;
   private static final int TEXT_16 = 10;
   private static final long TEXT_17 = 5000L;
   private static final long TEXT_18 = 30000L;
   private static final String IZVINITE_NO_VY = "извините, но вы не можете";
   private static final String NE_MOZHETE_SLOMAT = "не можете сломать блок";
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final Set<Item> itemSet = Set.of(
      Items.COBBLESTONE,
      Items.COBBLED_DEEPSLATE,
      Items.MOSSY_COBBLESTONE,
      Items.STONE,
      Items.GRANITE,
      Items.POLISHED_GRANITE,
      Items.DIORITE,
      Items.POLISHED_DIORITE,
      Items.ANDESITE,
      Items.POLISHED_ANDESITE,
      Items.DEEPSLATE,
      Items.TUFF,
      Items.CALCITE,
      Items.DIRT,
      Items.COARSE_DIRT,
      Items.ROOTED_DIRT,
      Items.GRAVEL,
      Items.SAND,
      Items.RED_SAND,
      Items.NETHERRACK,
      Items.BASALT,
      Items.BLACKSTONE,
      Items.END_STONE
   );
   private static final String KEYFINDER = "KeyFinder";
   private static final String AVTOMATICHESKI_ISCHET_KLYUCH = "Автоматически ищет ключ-карты на ReallyWorld";
   private static final String RADIUS_POISKA = "Радиус поиска";
   private static final float TEXT_19 = 64.0F;
   private static final float TEXT_20 = 4.0F;
   private static final float TEXT_21 = 64.0F;
   private static final String SEARCH_SUNDUKOV = "Поиск сундуков";
   private static final String SEARCH_VAGONETOK = "Поиск вагонеток";
   private static final String ONLY_NEAR_SPAVNEROM = "Только рядом с спавнером";
   private static final String CHTO_BREAK_ZA = "Что ломать за собой";
   private static final String SUNDUKI = "Сундуки";
   private static final String VAGONETKI = "Вагонетки";
   private static final String CHTO_LUTAT = "Что лутать";
   private static final String ZACHAROVANNYE_YABLOKI = "Зачарованные яблоки";
   private static final String ZOLOTYE_YABLOKI = "Золотые яблоки";
   private static final String KLYUCH_KARTY = "Ключ Карты";
   private static final String ZACHAR_KNIGI = "Зачар книги";
   private static final String EC = "/ec";
   private static final String VYKIDYVAT_MUSOR = "Выкидывать мусор";
   private static final String DELAY_VZYATIYA = "Задержка взятия";
   private static final float TEXT_22 = 120.0F;
   private static final float TEXT_23 = 1000.0F;
   private static final float TEXT_24 = 10.0F;
   private static final String DELAY_OTKRYTIYA = "Задержка открытия";
   private static final float TEXT_25 = 600.0F;
   private static final float TEXT_26 = 3000.0F;
   private static final float TEXT_27 = 50.0F;
   private static final String RADIUS_KHODBA = "Радиус ходьба";
   private static final float TEXT_28 = 256.0F;
   private static final float TEXT_29 = 16.0F;
   private static final float TEXT_30 = 256.0F;
   private static final String TELEPORT = "Teleport";
   private static final String STATUS_CHATE = "Статус в чате";
   private static final String AUTO_HEAL = "Авто /heal";
   private static final String KOGDA_HEAL_FOOD = "Когда /heal(еда)";
   private static final float TEXT_31 = 7.0F;
   private static final float TEXT_32 = 20.0F;
   private static final long time7 = Long.MIN_VALUE;
   private static final long time8 = Long.MIN_VALUE;
   private static final long time9 = Long.MIN_VALUE;
   private static final String BARITONE_MOD_NOT = "Baritone mod not found";
   private static final String IZVINITE_NO_VY2 = "извините, но вы не можете";
   private static final String NE_MOZHETE_SLOMAT2 = "не можете сломать блок";
   private static final String ACCESS_DENIED_BLACKLISTED = "access denied, blacklisted 10 blocks around target";
   private static final String BREAK_DENIED_REROUTING = "break denied, rerouting";
   private static final long time10 = Long.MIN_VALUE;
   private static final String CANCEL = "#cancel";
   private static final long TEXT_33 = 400L;
   private static final String FOUND_CHEST_MINECART = "found chest minecart";
   private static final String FOUND_CHEST = "found chest";
   private static final String TARGET_LOST = "target lost";
   private static final String OPENING_TARGET = "opening target";
   private static final long TEXT_34 = 3000L;
   private static final long time11 = Long.MIN_VALUE;
   private static final long TEXT_35 = 500L;
   private static final long TEXT_36 = 1200L;
   private static final long time12 = Long.MIN_VALUE;
   private static final String DUMPING_JUNK_LOOT = "dumping junk for loot";
   private static final String TAKING_KEY_CARD = "taking key card";
   private static final String TAKING_EXTRA_LOOT = "taking extra loot";
   private static final String EC_F = "ec f";
   private static final String OPENING_EC = "opening /ec";
   private static final long TEXT_37 = 5000L;
   private static final long TEXT_38 = 5000L;
   private static final long TEXT_39 = 30000L;
   private static final String DEPOSITING_FARMED_LOOT = "depositing farmed loot to /ec";
   private static final String STORED_FARMED_LOOT = "stored farmed loot in /ec";
   private static final String COULD_NOT_STORE = "could not store farmed loot in /ec";
   private static final String SUNDUKI2 = "Сундуки";
   private static final String BREAKING_CHEST = "breaking chest";
   private static final String VAGONETKI2 = "Вагонетки";
   private static final long TEXT_40 = 6000L;
   private static final String BREAKING_CHEST_MINECART = "breaking chest minecart";
   private static final String RESYNCING_TOOL_SLOT = "resyncing tool slot";
   private static final long TEXT_41 = 50L;
   private static final long TEXT_42 = 250L;
   private static final String FOUND_CHEST_MINECART2 = "found chest minecart while exploring";
   private static final String FOUND_CHEST_WHILE = "found chest while exploring";
   private static final long TEXT_43 = 10000L;
   private static final double amount = Double.MAX_VALUE;
   private static final float TEXT_44 = 16.0F;
   private static final double TEXT_45 = 81.0;
   private static final double TEXT_46 = 6.25;
   private static final double TEXT_47 = 0.1;
   private static final long TEXT_48 = 150000000L;
   private static final String KLYUCH_KARTA = "Ключ-Карта";
   private static final String KLYUCH_KARTY2 = "Ключ Карты";
   private static final String ZACHAROVANNYE_YABLOKI2 = "Зачарованные яблоки";
   private static final String ZOLOTYE_YABLOKI2 = "Золотые яблоки";
   private static final String ZACHAR_KNIGI2 = "Зачар книги";
   private static final double amount2 = Double.MAX_VALUE;
   private static final double amount3 = Double.MAX_VALUE;
   private static final double TEXT_49 = 0.5;
   private static final double TEXT_50 = 0.5;
   private static final double TEXT_51 = 1000.0;
   private static final double TEXT_52 = 6.25;
   private static final double TEXT_53 = 0.5;
   private static final double TEXT_54 = 0.62;
   private static final double TEXT_55 = 0.5;
   private static final double TEXT_56 = 0.5;
   private static final double TEXT_57 = 0.5;
   private static final double amount4 = Double.MAX_VALUE;
   private static final double TEXT_58 = 1000.0;
   private static final double TEXT_59 = 0.5;
   private static final double TEXT_60 = 0.5;
   private static final double TEXT_61 = 65.0;
   private static final double TEXT_62 = 0.5;
   private static final double TEXT_63 = 0.5;
   private static final double TEXT_64 = 0.001;
   private static final double TEXT_65 = 0.001;
   private static final double TEXT_66 = 65.0;
   private static final double TEXT_67 = 0.001;
   private static final double amount5 = Double.MAX_VALUE;
   private static final double TEXT_68 = 0.5;
   private static final double TEXT_69 = 0.5;
   private static final double TEXT_70 = 65.001;
   private static final double TEXT_71 = 0.25;
   private static final double TEXT_72 = 0.29;
   private static final double TEXT_73 = 0.29;
   private static final double TEXT_74 = 0.29;
   private static final double TEXT_75 = 1.8;
   private static final double TEXT_76 = 0.29;
   private static final double TEXT_77 = 0.29;
   private static final double TEXT_78 = 0.29;
   private static final double TEXT_79 = 0.29;
   private static final double TEXT_80 = 1.8;
   private static final double TEXT_81 = 0.29;
   private static final long TEXT_82 = 200000000L;
   private static final double TEXT_83 = 0.5;
   private static final double TEXT_84 = 0.5;
   private static final long TEXT_85 = 200000000L;
   private static final long time13 = Long.MIN_VALUE;
   private static final long time14 = Long.MIN_VALUE;
   private static final long time15 = Long.MIN_VALUE;
   private static final String TELEPORT_POINT_FAILED = "teleport point failed 3 times, choosing another";
   private static final double TEXT_86 = 0.5;
   private static final double TEXT_87 = 0.5;
   private static final double TEXT_88 = 0.64;
   private static final double TEXT_89 = 1.25;
   private static final long time16 = Long.MIN_VALUE;
   private static final long time17 = Long.MIN_VALUE;
   private static final long time18 = Long.MIN_VALUE;
   private static final String TELEPORT_AREA_UNAVAILABLE = "teleport area unavailable, choosing another";
   private static final long time19 = Long.MIN_VALUE;
   private static final String TELEPORT_TARGET_UNAVAILABLE = "teleport target unavailable, skipping";
   private static final long time20 = Long.MIN_VALUE;
   private static final String CANCEL2 = "#cancel";
   private static final long TEXT_90 = 500L;
   private static final long TEXT_91 = 5000L;
   private static final String HEAL = "heal";
   private static final String LOW_HUNGER_SENT = "low hunger, sent /heal";
   private static final float TEXT_92 = 90.0F;
   private static final float TEXT_93 = -90.0F;
   private static final float TEXT_94 = 90.0F;
   private static final long TEXT_95 = 4294967295L;
   private static final long TEXT_96 = 4294967295L;
   private static final double TEXT_97 = 0.5;
   private static final double TEXT_98 = 0.5;
   private static final long time21 = Long.MIN_VALUE;

   private boolean isPassable(BlockPos var1) {
      BlockState var2 = mc.level.getBlockState(var1);
      BlockState var3 = mc.level.getBlockState(var1.above());
      BlockState var4 = mc.level.getBlockState(var1.below());
      return var2.getCollisionShape(mc.level, var1).isEmpty()
         && var3.getCollisionShape(mc.level, var1.above()).isEmpty()
         && var2.getFluidState().isEmpty()
         && var3.getFluidState().isEmpty()
         && !var4.getCollisionShape(mc.level, var1.below()).isEmpty();
   }

   private Integer findSurfaceY(int var1, int var2) {
      int var3 = Math.min(mc.level.getHeight(Types.WORLD_SURFACE, var1, var2) - 1, mc.level.getMaxY());

      for (int var4 = var3; var4 >= mc.level.getMinY(); var4--) {
         BlockPos var5 = new BlockPos(var1, var4, var2);
         BlockState var6 = mc.level.getBlockState(var5);
         if (!var6.getCollisionShape(mc.level, var5).isEmpty()) {
            return var4;
         }
      }

      return null;
   }

   private void markVisited() {
      this.longSet2.add(this.getChunkKey(Mth.floor(mc.player.getX()), Mth.floor(mc.player.getZ())));
   }

   private long getDelay() {
      return Math.max(0L, this.delayOtkrytiya.getValue().longValue());
   }

   private boolean isCooldownReady() {
      return !this.enabled9 || System.nanoTime() - this.time3 >= TEXT_82;
   }

   private BlockPos findNearbyPos(int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(8, var4);

      for (int var7 = 0; var7 < var5; var7++) {
         int var8 = ThreadLocalRandom.current().nextInt(-var6, var6 + 1);
         int var9 = ThreadLocalRandom.current().nextInt(-var6, var6 + 1);
         if (Math.abs(var8) >= 8 || Math.abs(var9) >= 8) {
            BlockPos var10 = new BlockPos(var1 + var8, var2, var3 + var9);
            if (!this.isKeyNearby(var10)) {
               return var10;
            }
         }
      }

      return null;
   }

   private BlockHitResult raycast(Vec3 var1, Vec3 var2) {
      return mc.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, mc.player));
   }

   private boolean isNearKnown(BlockPos var1) {
      for (BlockPos var3 : this.blockPosSet) {
         if (Math.abs(var1.getX() - var3.getX()) <= 10 && Math.abs(var1.getZ() - var3.getZ()) <= 10) {
            return true;
         }
      }

      return false;
   }

   private void finishSearch(boolean var1) {
      this.logStatus(var1 ? STORED_FARMED_LOOT : COULD_NOT_STORE);
      this.stopwatch7.reset();
      this.reset();
      this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
   }

   private boolean stop() {
      if (this.text3 == null) {
         return false;
      }

      this.releaseMovementKeys();
      mc.options.keyLeft.setDown(false);
      mc.options.keyRight.setDown(false);
      mc.options.keyDown.setDown(false);
      if (mc.gameMode != null) {
         mc.gameMode.stopDestroyBlock();
      }

      if (this.count2 > 0) {
         this.count2--;
         return true;
      }

      if (mc.getConnection() != null) {
         mc.getConnection().sendChat(this.text3);
      }

      this.text3 = null;
      this.stopwatch5.reset();
      return true;
   }

   public KeyFinder() {
      super(KEYFINDER, AVTOMATICHESKI_ISCHET_KLYUCH, Category.MISC);
      this.radiusPoiska = new SliderSetting(RADIUS_POISKA, TEXT_19, TEXT_20, TEXT_21).setValue4(1.0F);
      this.searchSundukov = new CheckboxSetting(SEARCH_SUNDUKOV, true);
      this.searchVagonetok = new CheckboxSetting(SEARCH_VAGONETOK, true);
      this.onlyNearSpavnerom = new CheckboxSetting(ONLY_NEAR_SPAVNEROM, true);
      this.chtoBreakZa = new ItemListSetting(CHTO_BREAK_ZA, new ModuleOption(SUNDUKI, false), new ModuleOption(VAGONETKI, false));
      this.chtoLutat = new ItemListSetting(
         CHTO_LUTAT,
         new ModuleOption(ZACHAROVANNYE_YABLOKI, true),
         new ModuleOption(ZOLOTYE_YABLOKI, true),
         new ModuleOption(KLYUCH_KARTY, true),
         new ModuleOption(ZACHAR_KNIGI, true)
      );
      this.ec = new CheckboxSetting(EC, false);
      this.vykidyvatMusor = new CheckboxSetting(VYKIDYVAT_MUSOR, true);
      this.delayVzyatiya = new SliderSetting(DELAY_VZYATIYA, TEXT_22, 0.0F, TEXT_23).setValue4(TEXT_24);
      this.delayOtkrytiya = new SliderSetting(DELAY_OTKRYTIYA, TEXT_25, 0.0F, TEXT_26).setValue4(TEXT_27);
      this.radiusKhodba = new SliderSetting(RADIUS_KHODBA, TEXT_28, TEXT_29, TEXT_30).setValue4(1.0F);
      this.teleport = new CheckboxSetting(TELEPORT, false);
      this.statusChate = new CheckboxSetting(STATUS_CHATE, false);
      this.autoHeal = new CheckboxSetting(AUTO_HEAL, false);
      this.kogdaHealFood = new SliderSetting(KOGDA_HEAL_FOOD, TEXT_31, 0.0F, TEXT_32).setValue4(1.0F).visibleWhen(this.autoHeal::getValue);
      this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      this.stopwatch = new Stopwatch();
      this.stopwatch2 = new Stopwatch();
      this.stopwatch3 = new Stopwatch();
      this.stopwatch4 = new Stopwatch();
      this.stopwatch5 = new Stopwatch();
      this.stopwatch6 = new Stopwatch();
      this.stopwatch7 = new Stopwatch();
      this.longSet = new HashSet<>();
      this.blockPosSet = new HashSet<>();
      this.longSet2 = new HashSet<>();
      this.longSet3 = new HashSet<>();
      this.longSet4 = new HashSet<>();
      this.time2 = time7;
      this.count5 = -1;
      this.time4 = time8;
      this.time6 = time9;
      this.eventListener = this::handleChatPacket;
      this.eventListener2 = this::onTick;
      this.addSettings(
         this.radiusPoiska,
         this.searchSundukov,
         this.searchVagonetok,
         this.onlyNearSpavnerom,
         this.chtoBreakZa,
         this.chtoLutat,
         this.ec,
         this.vykidyvatMusor,
         this.delayVzyatiya,
         this.delayOtkrytiya,
         this.radiusKhodba,
         this.teleport,
         this.statusChate,
         this.autoHeal,
         this.kogdaHealFood
      );
   }

   private void report(String var1) {
      this.startSearch(var1, false);
   }

   private boolean shouldOpenEc() {
      if (!this.ec.getValue()
         || this.keyFinderTask == KeyFinder.KeyFinderTask.EC_OPEN
         || this.keyFinderTask == KeyFinder.KeyFinderTask.EC_STORE
         || !this.stopwatch7.hasElapsed(TEXT_39)) {
         return false;
      } else if (this.keyFinderTask == KeyFinder.KeyFinderTask.OPEN
         || this.keyFinderTask == KeyFinder.KeyFinderTask.LOOT
         || this.keyFinderTask == KeyFinder.KeyFinderTask.BREAK
         || this.keyFinderTask == KeyFinder.KeyFinderTask.BREAK_CART) {
         return false;
      } else if (!this.hasKeyItem()) {
         this.stopwatch7.reset();
         return false;
      } else {
         this.resetState();
         this.releaseMovementKeys();
         this.reset();
         this.enabled4 = false;
         this.stopwatch3.reset();
         this.stopwatch2.reset();
         this.logStatus(DEPOSITING_FARMED_LOOT);
         this.keyFinderTask = KeyFinder.KeyFinderTask.EC_OPEN;
         return true;
      }
   }

   private Vec3 getTargetPosition() {
      if (this.minecartChest != null) {
         return this.minecartChest.getBoundingBox().getCenter();
      } else {
         return this.blockPos != null ? Vec3.atCenterOf(this.blockPos) : null;
      }
   }

   private void onTick() {
      if (!this.hasTarget()) {
         this.logStatus(TARGET_LOST);
         this.recordFoundPos();
         this.reset();
         this.resetState();
         this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      } else {
         this.markVisited();
         if (mc.player.isInWater()) {
            mc.options.keyJump.setDown(true);
         }

         if (this.isSearching()) {
            this.resetState();
            this.releaseMovementKeys();
            this.enabled10 = false;
            this.enabled22 = false;
            this.enabled3 = false;
            this.count = 0;
            this.stopwatch3.reset();
            this.logStatus(OPENING_TARGET);
            this.keyFinderTask = KeyFinder.KeyFinderTask.OPEN;
         } else {
            BlockPos var1 = this.minecartChest != null ? this.minecartChest.blockPosition() : this.blockPos;
            if (var1 != null) {
               if (this.teleport.getValue()) {
                  BlockPos var2 = this.blockPos4;
                  if (!this.isValidPosition(var2)) {
                     var2 = this.findTargetPos();
                  }

                  if (var2 == null) {
                     this.handleTeleportFail(false);
                     return;
                  }

                  this.time2 = var1.asLong();
                  this.blockPos4 = var2;
                  this.approach(var2);
               } else if (this.shouldWalk() && (this.stopwatch4.hasElapsed(TEXT_34) || this.time2 != var1.asLong() || this.blockPos4 == null)) {
                  this.openTarget();
                  this.stopwatch4.reset();
               }
            }
         }
      }
   }

   private boolean hasEmptySlot(AbstractContainerMenu var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         if (((Slot)var1.slots.get(var3)).getItem().isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private void setTarget(BlockPos var1) {
      if (var1 != null && this.isCooldownReady()) {
         this.releaseMovementKeys();
         double var2 = var1.getX() + TEXT_62;
         double var4 = var1.getZ() + TEXT_63;
         double var6 = Math.hypot(var2 - mc.player.getX(), var4 - mc.player.getZ());
         if (!(var6 <= TEXT_64)) {
            KeyFinder.KeyFinderTarget var8 = this.findTarget(var2, var4);
            if (var8 == null) {
               this.handleTeleportFail(true);
            } else {
               this.teleportTo(var8);
            }
         }
      }
   }

   private void reset22() {
      this.count3 = 0;
      this.count4 = 0;
      this.count5 = -1;
      this.count6 = 0;
      this.enabled7 = false;
   }

   private KeyFinder.KeyFinderTarget findTarget(double var1, double var3) {
      double var5 = mc.player.getX();
      double var7 = mc.player.getZ();
      double var9 = var1 - var5;
      double var11 = var3 - var7;
      double var13 = Math.hypot(var9, var11);
      if (var13 <= TEXT_65) {
         return null;
      }

      for (double var15 = Math.min(var13, TEXT_66); var15 > TEXT_67; var15 -= Math.min(1.0, var15)) {
         double var17 = var15 / var13;
         double var19 = var5 + var9 * var17;
         double var21 = var7 + var11 * var17;
         KeyFinder.KeyFinderTarget var23 = this.findNearestTarget(var5, var7, var19, var21, var1, var3);
         if (var23 != null) {
            return var23;
         }
      }

      return null;
   }

   private void onTick(PlayerTickEvent var1) {
      this.updateTeleportMode();
      this.processTeleport();
      BlockPos var2 = this.blockPos5;
      if (var2 != null) {
         this.blockPos5 = null;
         this.blockPosSet.add(var2);
         this.logStatus(ACCESS_DENIED_BLACKLISTED);
         this.reset();
         this.resetState();
         this.releaseMovementKeys();
         this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      } else if (!this.stop()) {
         if (this.enabled6) {
            this.enabled6 = false;
            this.logStatus(BREAK_DENIED_REROUTING);
            this.recordFoundPos();
            this.reset();
            this.resetState();
            if (mc.gameMode != null) {
               mc.gameMode.stopDestroyBlock();
            }

            this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
         } else {
            this.updateEndChest();
            if (!this.shouldOpenEc()) {
               if (this.keyFinderTask != KeyFinder.KeyFinderTask.EC_OPEN && this.keyFinderTask != KeyFinder.KeyFinderTask.EC_STORE) {
                  this.autoHeal();
               }

               switch (this.keyFinderTask) {
                  case SEARCH:
                     this.tick();
                     break;
                  case GOTO:
                     this.onTick();
                     break;
                  case OPEN:
                     this.handleContainer();
                     break;
                  case LOOT:
                     this.takeFromChest();
                     break;
                  case EC_OPEN:
                     this.openEnderChest();
                     break;
                  case EC_STORE:
                     this.processChest();
                     break;
                  case BREAK:
                     this.openChest();
                     break;
                  case BREAK_CART:
                     this.updateMinecart();
                     break;
                  case EXPLORE:
                     this.update();
               }
            }
         }
      }
   }

   private void logStatus(String var1) {
      if (this.statusChate.getValue()) {
         ChatUtil.sendChatMessage(var1 + "");
      }
   }

   private long getTakeDelay() {
      return Math.max(0L, this.delayVzyatiya.getValue().longValue());
   }

   private void updateEndChest() {
      boolean var1 = this.ec.getValue();
      if (var1 != this.enabled5) {
         this.enabled5 = var1;
         this.stopwatch7.reset();
         if (!var1 && (this.keyFinderTask == KeyFinder.KeyFinderTask.EC_OPEN || this.keyFinderTask == KeyFinder.KeyFinderTask.EC_STORE)) {
            AbstractContainerMenu var2 = mc.player.containerMenu;
            if (var2 instanceof ChestMenu) {
               this.closeContainer(var2);
            }

            this.enabled4 = false;
            this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
         }
      }
   }

   private void interactMinecart() {
      if (mc.gameMode != null) {
         if (this.minecartChest != null) {
            this.moveToTarget();
            Vec3 var3 = this.minecartChest.getBoundingBox().getCenter();
            EntityHitResult var4 = new EntityHitResult(this.minecartChest, var3);
            mc.gameMode.interact(mc.player, this.minecartChest, var4, InteractionHand.MAIN_HAND);
            mc.player.swing(InteractionHand.MAIN_HAND);
         } else {
            if (this.blockPos != null) {
               Vec3 var1 = this.getTargetPosition();
               if (var1 == null) {
                  return;
               }

               this.moveToTarget();
               BlockHitResult var2 = this.raycast(mc.player.getEyePosition(), var1);
               if (var2.getType() != Type.BLOCK || !var2.getBlockPos().equals(this.blockPos)) {
                  return;
               }

               mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var2);
               mc.player.swing(InteractionHand.MAIN_HAND);
            }
         }
      }
   }

   private boolean shouldWalk() {
      return !this.teleport.getValue() && this.isBaritoneAvailable();
   }

   private void startSearch() {
      int var1 = Math.max(1, this.radiusKhodba.getValue().intValue());
      int var2 = Mth.floor(mc.player.getX());
      int var3 = Mth.floor(mc.player.getY());
      int var4 = Mth.floor(mc.player.getZ());
      BlockPos var5;
      if (this.teleport.getValue()) {
         var5 = this.findNearbyPos(var2, var3, var4, var1, 120);
      } else {
         var5 = this.findSpawnPos(var2, var3, var4, var1, 80, 8, 6);
         if (var5 == null) {
            var5 = this.findSpawnPos(var2, var3, var4, var1 * 2, 120, 10, 6);
         }

         if (var5 == null) {
            var5 = this.findNearby(new BlockPos(var2 + var1, var3, var4), 10, 6, false);
         }
      }

      if (var5 == null) {
         var5 = new BlockPos(var2 + var1, var3, var4);
      }

      this.blockPos3 = var5;
      this.enableTeleport();
      this.longSet3.add(this.getChunkKey(this.blockPos3));
   }

   private Slot findSlot3(AbstractContainerMenu var1, int var2) {
      for (int var3 = var2; var3 < var1.slots.size(); var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         ItemStack var5 = var4.getItem();
         if (!var5.isEmpty() && this.isTargetItem(var5)) {
            return var4;
         }
      }

      return null;
   }

   private void updateTarget() {
      long var1;
      if (this.blockPos != null) {
         var1 = this.blockPos.asLong();
      } else if (this.minecartChest != null) {
         var1 = this.minecartChest.blockPosition().asLong();
      } else {
         var1 = time16;
      }

      if (var1 != this.time4) {
         this.reset40();
         this.time4 = var1;
      }
   }

   private boolean hasKeyItem() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = mc.player.getInventory().getItem(var1);
         if (!var2.isEmpty() && this.isTargetItem(var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.resetState();
      this.releaseMovementKeys();
      this.resetTask();
      super.onDisable();
   }

   private void recordFoundPos() {
      if (this.minecartChest != null) {
         this.longSet.add(this.minecartChest.blockPosition().asLong());
      } else if (this.blockPos != null) {
         this.longSet.add(this.blockPos.asLong());
      }
   }

   private void handleChatPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var5 = var2.content().getString().toLowerCase(Locale.ROOT);
         if (var5.contains(IZVINITE_NO_VY2) && this.keyFinderTask == KeyFinder.KeyFinderTask.OPEN && this.enabled10) {
            BlockPos var4 = this.minecartChest != null ? this.minecartChest.blockPosition() : this.blockPos;
            if (var4 != null) {
               this.blockPos5 = var4.immutable();
            }

            return;
         }

         if (var5.contains(NE_MOZHETE_SLOMAT2)) {
            this.enabled6 = true;
         }
      }
   }

   private boolean canPlace(double var1, double var3, double var5) {
      AABB var7 = new AABB(var1 - TEXT_72, var3 + 1.0, var5 - TEXT_73, var1 + TEXT_74, var3 + TEXT_75, var5 + TEXT_76);
      return mc.level.noCollision(mc.player, var7);
   }

   private void update() {
      this.markVisited();
      if (this.stopwatch.hasElapsed(TEXT_42, true) && this.findTarget()) {
         this.resetState();
         this.releaseMovementKeys();
         this.openTarget();
         this.logStatus(this.minecartChest != null ? FOUND_CHEST_MINECART2 : FOUND_CHEST_WHILE);
         this.stopwatch4.reset();
         this.keyFinderTask = KeyFinder.KeyFinderTask.GOTO;
      } else if (this.blockPos3 != null && !this.isNearXZ(this.blockPos3, 1.0)) {
         if (this.teleport.getValue()) {
            this.setTarget(this.blockPos3);
         } else if (this.stopwatch4.hasElapsed(TEXT_43)) {
            this.enableTeleport();
         }
      } else {
         this.startSearch();
      }
   }

   private long getChunkKey(BlockPos var1) {
      return this.getChunkKey(var1.getX(), var1.getZ());
   }

   private boolean isMapKey(ItemStack var1) {
      String var2 = KLYUCH_KARTA;
      if (var2 != null && !var2.trim().isEmpty()) {
         String var3 = var1.getHoverName().getString();
         String var4 = StringUtil.stripColor(var3);
         if (var4 == null) {
            var4 = var3;
         }

         return var4.toLowerCase(Locale.ROOT).contains(var2.trim().toLowerCase(Locale.ROOT));
      } else {
         return false;
      }
   }

   private void startSearch2() {
      if (mc.player != null && mc.getConnection() != null) {
         this.count5 = mc.player.getInventory().selected;
         int var1 = this.count5 == 0 ? 1 : 0;
         mc.gameMode.stopDestroyBlock();
         this.selectSlot(var1);
         this.enabled7 = true;
         this.count6 = 1;
         this.logStatus(RESYNCING_TOOL_SLOT);
      }
   }

   private boolean isValidPosition(BlockPos var1) {
      if (var1 == null || this.longSet4.contains(var1.asLong()) || !this.isValidKeyPos(var1)) {
         return false;
      }

      if (this.blockPos != null && var1.below().equals(this.blockPos)) {
         return false;
      }

      Vec3 var2 = this.getTargetPosition();
      if (var2 == null) {
         return false;
      }

      Vec3 var3 = this.getCenter(var1);
      return var3.distanceToSqr(var2) <= TEXT_52 && this.isPathClear(var3, var2);
   }

   private boolean isNearAny(BlockPos var1, List<BlockPos> var2, double var3) {
      for (BlockPos var6 : var2) {
         if (var1.distSqr(var6) <= var3) {
            return true;
         }
      }

      return false;
   }

   private void setTarget(BlockPos var1, KeyFinder.KeyFinderTarget var2) {
      this.teleportTo(var2);
      this.blockPos6 = var1.immutable();
      this.time5 = this.time3 + TEXT_85;
   }

   private void openChest() {
      if (this.blockPos2 != null && mc.gameMode != null && mc.player != null) {
         BlockState var1 = mc.level.getBlockState(this.blockPos2);
         net.minecraft.world.level.block.Block var2 = var1.getBlock();
         if (var1.isAir() || !(var2 instanceof ChestBlock)) {
            this.longSet.add(this.blockPos2.asLong());
            this.blockPos2 = null;
            this.reset();
            mc.gameMode.stopDestroyBlock();
            this.reset22();
            this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
         } else if (this.enabled7) {
            this.tick9();
         } else {
            this.lookAt(Vec3.atCenterOf(this.blockPos2));
            mc.gameMode.continueDestroyBlock(this.blockPos2, Direction.UP);
            mc.player.swing(InteractionHand.MAIN_HAND);
            this.count3++;
            if (this.count3 >= 20) {
               this.count3 = 0;
               this.count4++;
               mc.gameMode.stopDestroyBlock();
               if (this.count4 >= 2) {
                  this.count4 = 0;
                  this.startSearch2();
               }
            }
         }
      } else {
         this.reset22();
         this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      }
   }

   private BlockPos findNearest(BlockPos var1, int var2) {
      if (this.teleport.getValue() && this.isCurrentTarget(var1)) {
         BlockPos var3 = this.findTargetPos();
         if (var3 != null) {
            return var3;
         }
      }

      BlockPos var13 = null;
      double var4 = amount2;
      int var6 = Math.max(1, var2);

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -var6; var8 <= var6; var8++) {
            for (int var9 = -var6; var9 <= var6; var9++) {
               if (var8 != 0 || var7 != 0 || var9 != 0) {
                  BlockPos var10 = var1.offset(var8, var7, var9);
                  if (this.isPassable(var10)) {
                     double var11 = mc.player.distanceToSqr(Vec3.atCenterOf(var10));
                     if (var11 < var4) {
                        var4 = var11;
                        var13 = var10;
                     }
                  }
               }
            }
         }
      }

      if (var13 != null) {
         return var13;
      }

      BlockPos var14 = this.findOffset(var1, Math.max(4, var2 + 3), 4);
      return var14 != null ? var14 : var1;
   }

   private boolean isCurrentTarget(BlockPos var1) {
      if (var1 == null) {
         return false;
      } else {
         return this.blockPos != null ? this.blockPos.equals(var1) : this.minecartChest != null && this.minecartChest.blockPosition().equals(var1);
      }
   }

   private boolean isPathClear(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.raycast(var1, var2);
      if (this.blockPos == null) {
         return var3.getType() == Type.MISS ? true : var1.distanceTo(var3.getLocation()) + TEXT_47 >= var1.distanceTo(var2);
      } else {
         return var3.getType() == Type.BLOCK && var3.getBlockPos().equals(this.blockPos);
      }
   }

   private void resetState() {
      this.time2 = time20;
      this.blockPos4 = null;
      this.text3 = null;
      this.count2 = 0;
      this.releaseMovementKeys();
      if (this.shouldWalk() && mc.getConnection() != null) {
         mc.getConnection().sendChat(CANCEL2);
         this.stopwatch5.reset();
      }
   }

   private Vec3 getCenter(BlockPos var1) {
      return new Vec3(var1.getX() + TEXT_53, var1.getY() + TEXT_54, var1.getZ() + TEXT_55);
   }

   private void startPath(BlockPos var1, int var2) {
      this.rememberKey(var1, this.findNearest(var1, var2));
   }

   private void handleTarget(boolean var1) {
      if (this.blockPos3 != null) {
         if (this.teleport.getValue()) {
            this.releaseMovementKeys();
            this.time2 = this.blockPos3.asLong();
            this.blockPos4 = this.blockPos3;
            this.count7 = 0;
            this.stopwatch4.reset();
         } else {
            BlockPos var2 = this.findNearby(this.blockPos3, 8, 6, !var1);
            if (var2 != null) {
               this.blockPos3 = var2;
            }

            if (this.shouldWalk() && this.startSearch("" + this.blockPos3.getX() + this.blockPos3.getZ(), true)) {
               this.time2 = this.blockPos3.asLong();
               this.blockPos4 = this.blockPos3;
            }

            this.stopwatch4.reset();
         }
      }
   }

   private boolean isBaritoneAvailable() {
      return BaritoneBridge.isBaritoneLoaded();
   }

   private void releaseMovementKeys() {
      mc.options.keyUp.setDown(false);
      mc.options.keyDown.setDown(false);
      mc.options.keyLeft.setDown(false);
      mc.options.keyRight.setDown(false);
      mc.options.keySprint.setDown(false);
      mc.options.keyJump.setDown(false);
   }

   private BlockPos findNearby(BlockPos var1, int var2, int var3, boolean var4) {
      if (var1 == null) {
         return null;
      }

      BlockPos var5 = null;
      double var6 = amount4;
      int var8 = Math.max(1, var2);
      int var9 = Math.max(1, var3);

      for (int var10 = -var9; var10 <= var9; var10++) {
         for (int var11 = -var8; var11 <= var8; var11++) {
            for (int var12 = -var8; var12 <= var8; var12++) {
               BlockPos var13 = var1.offset(var11, var10, var12);
               if (this.isPassable(var13) && (!var4 || !this.isKeyNearby(var13))) {
                  double var14 = var11 * var11 + var10 * var10 + var12 * var12;
                  double var16 = mc.player.distanceToSqr(Vec3.atCenterOf(var13));
                  double var18 = var14 * TEXT_58 + var16;
                  if (var18 < var6) {
                     var6 = var18;
                     var5 = var13;
                  }
               }
            }
         }
      }

      return var5;
   }

   private void resetTask() {
      this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      this.reset();
      this.longSet.clear();
      this.blockPosSet.clear();
      this.blockPos5 = null;
      this.longSet2.clear();
      this.longSet3.clear();
      this.blockPos3 = null;
      this.blockPos4 = null;
      this.time2 = time21;
      this.enabled6 = false;
      this.time = 0L;
      this.count = 0;
      this.stopwatch.reset();
      this.stopwatch2.reset();
      this.stopwatch3.reset();
      this.stopwatch4.reset();
      this.stopwatch5.reset();
      this.stopwatch6.reset();
      this.stopwatch7.reset();
      this.enabled5 = false;
      this.text3 = null;
      this.count2 = 0;
      this.enabled8 = false;
      this.enabled9 = false;
      this.time3 = 0L;
      this.count7 = 0;
      this.reset22();
   }

   private boolean isChunkLoaded(double var1, double var3) {
      int var5 = (int)Math.floor(var1) >> 4;
      int var6 = (int)Math.floor(var3) >> 4;
      return mc.level.getChunkSource().getChunk(var5, var6, ChunkStatus.FULL, false) != null;
   }

   private long packPos(int var1, int var2) {
      return (var1 & TEXT_95) << 32 | var2 & TEXT_96;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (!this.teleport.getValue() && !this.isBaritoneAvailable()) {
         this.logStatus(BARITONE_MOD_NOT);
      }

      this.resetTask();
   }

   private void reset() {
      this.blockPos = null;
      this.minecartChest = null;
      this.blockPos2 = null;
      this.enabled10 = false;
      this.enabled22 = false;
      this.enabled3 = false;
      this.setEnabled4();
      this.count = 0;
      this.blockPos4 = null;
      this.reset40();
   }

   private void updateMinecart() {
      if (this.minecartChest != null && this.minecartChest.isAlive()) {
         if (System.currentTimeMillis() >= this.time) {
            this.longSet.add(this.minecartChest.blockPosition().asLong());
            this.reset();
            this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
         } else {
            this.lookAt(this.minecartChest.getEyePosition());
            if (this.stopwatch2.hasElapsed(Math.max(TEXT_41, this.getTakeDelay()), true) && mc.gameMode != null) {
               mc.gameMode.attack(mc.player, this.minecartChest);
               mc.player.swing(InteractionHand.MAIN_HAND);
            }
         }
      } else {
         if (this.minecartChest != null) {
            this.longSet.add(this.minecartChest.blockPosition().asLong());
         }

         this.reset();
         this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      }
   }

   private void moveToTarget() {
      Vec3 var1 = this.getTargetPosition();
      if (var1 != null) {
         this.lookAt(var1);
      }
   }

   private void processChest() {
      AbstractContainerMenu var1 = mc.player.containerMenu;
      if (!(var1 instanceof ChestMenu)) {
         this.finishSearch(false);
      } else {
         int var2 = Math.max(0, var1.slots.size() - 36);
         Slot var3 = this.findSlot3(var1, var2);
         if (var3 == null) {
            this.closeContainer(var1);
            this.finishSearch(true);
         } else if (this.stopwatch3.hasElapsed(TEXT_38)) {
            this.closeContainer(var1);
            this.finishSearch(false);
         } else if (this.stopwatch2.hasElapsed(this.getTakeDelay(), true) && mc.gameMode != null) {
            mc.gameMode.handleContainerInput(var1.containerId, var3.index, 0, ContainerInput.QUICK_MOVE, mc.player);
         }
      }
   }

   private boolean findTarget() {
      this.blockPos = null;
      this.minecartChest = null;
      double var1 = amount;
      if (this.searchVagonetok.getValue()) {
         double var3 = this.radiusPoiska.getValue() + TEXT_44;
         double var5 = var3 * var3;

         for (Entity var8 : mc.level.entitiesForRendering()) {
            if (var8 instanceof MinecartChest var9) {
               double var10 = mc.player.distanceToSqr(var8);
               if (!(var10 > var5)) {
                  BlockPos var12 = var9.blockPosition();
                  if (!this.longSet.contains(var12.asLong()) && !this.isNearKnown(var12) && var10 < var1) {
                     var1 = var10;
                     this.minecartChest = var9;
                     this.blockPos = null;
                  }
               }
            }
         }
      }

      if (this.searchSundukov.getValue()) {
         int var13 = this.radiusPoiska.getValue().intValue() + 16;
         BlockPos var4 = mc.player.blockPosition();
         ArrayList<BlockPos> var14 = new ArrayList<>();
         ArrayList var6 = new ArrayList();
         this.scanArea(var4, var13, this.onlyNearSpavnerom.getValue(), var14, var6);
         double var15 = TEXT_45;

         for (BlockPos var17 : var14) {
            if (!this.longSet.contains(var17.asLong()) && !this.isNearKnown(var17) && (!this.onlyNearSpavnerom.getValue() || this.isNearAny(var17, var6, var15))) {
               double var11 = mc.player.distanceToSqr(Vec3.atCenterOf(var17));
               if (var11 < var1) {
                  var1 = var11;
                  this.blockPos = var17;
                  this.minecartChest = null;
               }
            }
         }
      }

      return this.blockPos != null || this.minecartChest != null;
   }

   private void openEnderChest() {
      this.releaseMovementKeys();
      if (!this.enabled4) {
         if (mc.getConnection() == null) {
            this.finishSearch(false);
         } else {
            mc.getConnection().sendCommand(EC_F);
            this.enabled4 = true;
            this.stopwatch3.reset();
            this.logStatus(OPENING_EC);
         }
      } else if (mc.player.containerMenu instanceof ChestMenu) {
         this.stopwatch2.reset();
         this.stopwatch3.reset();
         this.keyFinderTask = KeyFinder.KeyFinderTask.EC_STORE;
      } else {
         if (this.stopwatch3.hasElapsed(TEXT_37)) {
            this.finishSearch(false);
         }
      }
   }

   private void tick() {
      this.releaseMovementKeys();
      if (this.stopwatch.hasElapsed(TEXT_33, true)) {
         if (this.findTarget()) {
            this.openTarget();
            this.logStatus(this.minecartChest != null ? FOUND_CHEST_MINECART : FOUND_CHEST);
            this.stopwatch4.reset();
            this.keyFinderTask = KeyFinder.KeyFinderTask.GOTO;
         } else {
            this.startSearch();
            this.keyFinderTask = KeyFinder.KeyFinderTask.EXPLORE;
         }
      }
   }

   private void handleContainer() {
      AbstractContainerMenu var1 = mc.player.containerMenu;
      if (var1 instanceof ChestMenu) {
         this.stopwatch2.reset();
         this.keyFinderTask = KeyFinder.KeyFinderTask.LOOT;
      } else if (this.canTeleport()) {
         if (!this.canReach()) {
            this.enabled10 = false;
            this.time2 = time11;
            this.blockPos4 = null;
            this.openTarget();
            this.stopwatch4.reset();
            this.keyFinderTask = KeyFinder.KeyFinderTask.GOTO;
         } else if (!this.enabled10) {
            this.moveToTarget();
            if (this.stopwatch3.hasElapsed(this.getDelay())) {
               this.interactMinecart();
               this.enabled10 = true;
               this.count++;
               this.stopwatch3.reset();
            }
         } else {
            if (this.stopwatch3.hasElapsed(this.minecartChest != null ? TEXT_35 : TEXT_36)) {
               int var2 = this.minecartChest != null ? 2 : 3;
               if (this.count < var2 && this.hasTarget()) {
                  if (this.minecartChest != null) {
                     this.releaseMovementKeys();
                     this.moveToTarget();
                     this.interactMinecart();
                     this.count++;
                     this.stopwatch3.reset();
                     return;
                  }

                  this.enabled10 = false;
                  this.time2 = time12;
                  this.blockPos4 = null;
                  this.openTarget();
                  this.stopwatch4.reset();
                  this.keyFinderTask = KeyFinder.KeyFinderTask.GOTO;
                  return;
               }

               this.recordFoundPos();
               this.reset();
               this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
            }
         }
      }
   }

   private boolean startSearch(String var1, boolean var2) {
      if (mc.getConnection() == null) {
         return false;
      }

      if (this.text3 != null) {
         return false;
      }

      if (!var2 && !this.stopwatch5.hasElapsed(TEXT_90, true)) {
         return false;
      }

      this.releaseMovementKeys();
      mc.options.keyLeft.setDown(false);
      mc.options.keyRight.setDown(false);
      mc.options.keyDown.setDown(false);
      this.text3 = var1;
      this.count2 = 5;
      this.stopwatch5.reset();
      return true;
   }

   private void scanArea(BlockPos var1, int var2, boolean var3, List<BlockPos> var4, List<BlockPos> var5) {
      int var6 = var1.getX() - var2;
      int var7 = var1.getX() + var2;
      int var8 = var1.getZ() - var2;
      int var9 = var1.getZ() + var2;
      int var10 = Math.max(mc.level.getMinY(), var1.getY() - var2);
      int var11 = Math.min(mc.level.getMaxY(), var1.getY() + var2);
      int var12 = var6 >> 4;
      int var13 = var7 >> 4;
      int var14 = var8 >> 4;
      int var15 = var9 >> 4;

      for (int var16 = var12; var16 <= var13; var16++) {
         for (int var17 = var14; var17 <= var15; var17++) {
            if (mc.level.hasChunk(var16, var17)) {
               LevelChunk var18 = (LevelChunk)mc.level.getChunk(var16, var17, ChunkStatus.FULL, false);
               if (var18 != null) {
                  int var19 = var16 << 4;
                  int var20 = var17 << 4;
                  LevelChunkSection[] var21 = var18.getSections();

                  for (int var22 = 0; var22 < var21.length; var22++) {
                     LevelChunkSection var23 = var21[var22];
                     if (var23 != null && !var23.hasOnlyAir()) {
                        int var24 = mc.level.getSectionYFromSectionIndex(var22) << 4;
                        if (var24 <= var11 && var24 + 15 >= var10) {
                           for (int var25 = 0; var25 < 16; var25++) {
                              int var26 = var24 + var25;
                              if (var26 >= var10 && var26 <= var11) {
                                 for (int var27 = 0; var27 < 16; var27++) {
                                    int var28 = var19 + var27;
                                    if (var28 >= var6 && var28 <= var7) {
                                       for (int var29 = 0; var29 < 16; var29++) {
                                          int var30 = var20 + var29;
                                          if (var30 >= var8 && var30 <= var9) {
                                             BlockState var31 = var23.getBlockState(var27, var25, var29);
                                             net.minecraft.world.level.block.Block var32 = var31.getBlock();
                                             if (var32 instanceof ChestBlock) {
                                                var4.add(new BlockPos(var28, var26, var30));
                                             } else if (var3 && var32 instanceof SpawnerBlock) {
                                                var5.add(new BlockPos(var28, var26, var30));
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void setEnabled4() {
      this.enabled4 = false;
   }

   private void closeContainer(AbstractContainerMenu var1) {
      mc.player.closeContainer();
   }

   private boolean isValidKeyPos(BlockPos var1) {
      BlockState var2 = mc.level.getBlockState(var1);
      BlockState var3 = mc.level.getBlockState(var1.above());
      BlockState var4 = mc.level.getBlockState(var1.below());
      double var5 = var1.getX() + TEXT_56;
      double var7 = var1.getZ() + TEXT_57;
      return var2.getCollisionShape(mc.level, var1).isEmpty()
         && var3.getCollisionShape(mc.level, var1.above()).isEmpty()
         && !var4.getCollisionShape(mc.level, var1.below()).isEmpty()
         && this.canPlace(var5, var1.getY() - 1.0, var7)
         && this.canStandAt(var5, var1.getY(), var7);
   }

   private boolean isKeyNearby(BlockPos var1) {
      long var2 = this.getChunkKey(var1);
      if (!this.longSet2.contains(var2) && !this.longSet3.contains(var2)) {
         int var4 = var1.getX() >> 3;
         int var5 = var1.getZ() >> 3;

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               long var8 = this.packPos(var4 + var6, var5 + var7);
               if (this.longSet2.contains(var8) || this.longSet3.contains(var8)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private BlockPos findOffset(BlockPos var1, int var2, int var3) {
      return this.findNearby(var1, var2, var3, false);
   }

   private void selectSlot(int var1) {
      if (mc.player != null && mc.getConnection() != null) {
         if (var1 >= 0 && var1 <= 8) {
            mc.player.getInventory().selected = var1;
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
         }
      }
   }

   private void breakChest() {
      if (this.blockPos != null && this.chtoBreakZa.isOptionEnabled(SUNDUKI2)) {
         this.blockPos2 = this.blockPos;
         this.reset22();
         this.count5 = mc.player.getInventory().selected;
         this.stopwatch2.reset();
         this.logStatus(BREAKING_CHEST);
         this.keyFinderTask = KeyFinder.KeyFinderTask.BREAK;
      } else if (this.minecartChest != null && this.chtoBreakZa.isOptionEnabled(VAGONETKI2)) {
         this.stopwatch2.reset();
         this.time = System.currentTimeMillis() + TEXT_40;
         this.logStatus(BREAKING_CHEST_MINECART);
         this.keyFinderTask = KeyFinder.KeyFinderTask.BREAK_CART;
      } else {
         this.recordFoundPos();
         this.reset();
         this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
      }
   }

   private Slot findSlot(AbstractContainerMenu var1, int var2) {
      for (int var3 = var2; var3 < var1.slots.size(); var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         ItemStack var5 = var4.getItem();
         if (!var5.isEmpty() && this.isKeyItem(var5)) {
            return var4;
         }
      }

      return null;
   }

   private KeyFinder.KeyFinderTarget findNearestTarget(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var13 = (int)Math.floor(var5);
      int var14 = (int)Math.floor(var7);
      KeyFinder.KeyFinderTarget var15 = null;
      double var16 = amount5;
      double var18 = Math.hypot(var9 - var1, var11 - var3);

      for (int var20 = -1; var20 <= 1; var20++) {
         for (int var21 = -1; var21 <= 1; var21++) {
            int var22 = var13 + var20;
            int var23 = var14 + var21;
            double var24 = var22 + TEXT_68;
            double var26 = var23 + TEXT_69;
            if (!(Math.hypot(var24 - var1, var26 - var3) > TEXT_70)
               && !(Math.hypot(var9 - var24, var11 - var26) > var18 - TEXT_71)
               && this.isChunkLoaded(var24, var26)) {
               Integer var28 = this.findSurfaceY(var22, var23);
               if (var28 != null && this.canPlace(var24, var28.intValue(), var26) && this.canStandAt(var24, var28.intValue() + 1.0, var26)) {
                  double var29 = var24 - var5;
                  double var31 = var26 - var7;
                  double var33 = var29 * var29 + var31 * var31;
                  if (var33 < var16) {
                     var16 = var33;
                     var15 = new KeyFinder.KeyFinderTarget(var24, var28.intValue(), var26);
                  }
               }
            }
         }
      }

      return var15;
   }

   private void enableTeleport() {
      this.handleTarget(true);
   }

   private void approach(BlockPos var1) {
      this.updateTarget();
      if (var1 != null && this.blockPos6 == null && this.isCooldownReady()) {
         this.releaseMovementKeys();
         double var2 = var1.getX() + TEXT_59;
         double var4 = var1.getZ() + TEXT_60;
         double var6 = var2 - mc.player.getX();
         double var8 = var4 - mc.player.getZ();
         double var10 = Math.hypot(var6, var8);
         if (var10 > TEXT_61) {
            KeyFinder.KeyFinderTarget var12 = this.findTarget(var2, var4);
            if (var12 == null) {
               this.handleTeleportFail(false);
            } else {
               this.teleportTo(var12);
            }
         } else if (!this.isChunkLoaded(var2, var4)) {
            this.handleTeleportFail(false);
         } else {
            this.setTarget(var1, new KeyFinder.KeyFinderTarget(var2, var1.getY() - 1.0, var4));
         }
      }
   }

   private BlockPos findSpawnPos(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = Math.max(1, var4);

      for (int var9 = 0; var9 < var5; var9++) {
         int var10 = ThreadLocalRandom.current().nextInt(-var8, var8 + 1);
         int var11 = ThreadLocalRandom.current().nextInt(-var8, var8 + 1);
         if (Math.abs(var10) >= 8 || Math.abs(var11) >= 8) {
            BlockPos var12 = new BlockPos(var1 + var10, var2, var3 + var11);
            if (!this.isKeyNearby(var12)) {
               BlockPos var13 = this.findNearby(var12, var6, var7, true);
               if (var13 != null && !this.isKeyNearby(var13)) {
                  return var13;
               }
            }
         }
      }

      return null;
   }

   private boolean canReach() {
      Vec3 var1 = this.getTargetPosition();
      if (var1 == null) {
         return false;
      }

      Vec3 var2 = mc.player.getEyePosition();
      return var2.distanceToSqr(var1) > TEXT_46 ? false : this.isPathClear(var2, var1);
   }

   private void updateTeleportMode() {
      boolean var1 = this.teleport.getValue();
      if (var1 != this.enabled8) {
         this.enabled8 = var1;
         this.text3 = null;
         this.count2 = 0;
         this.time2 = time10;
         this.blockPos4 = null;
         this.enabled9 = false;
         this.time3 = 0L;
         this.count7 = 0;
         this.reset40();
         this.releaseMovementKeys();
         if (var1 && this.isBaritoneAvailable() && mc.getConnection() != null) {
            mc.getConnection().sendChat(CANCEL);
         }

         if (!var1) {
            if (this.keyFinderTask != KeyFinder.KeyFinderTask.GOTO || this.minecartChest == null && this.blockPos == null) {
               if (this.keyFinderTask == KeyFinder.KeyFinderTask.EXPLORE && this.blockPos3 != null) {
                  this.enableTeleport();
               }
            } else {
               this.openTarget();
            }
         }
      }
   }

   private void rememberKey(BlockPos var1, BlockPos var2) {
      if (this.teleport.getValue()) {
         this.releaseMovementKeys();
         this.time2 = var1.asLong();
         this.blockPos4 = var2;
         this.count7 = 0;
      } else if (this.shouldWalk() && this.startSearch("" + var2.getX() + var2.getY() + var2.getZ(), true)) {
         this.time2 = var1.asLong();
         this.blockPos4 = var2;
      }
   }

   private boolean canInsertItem(AbstractContainerMenu var1, int var2, ItemStack var3) {
      for (int var4 = var2; var4 < var1.slots.size(); var4++) {
         ItemStack var5 = ((Slot)var1.slots.get(var4)).getItem();
         if (var5.isEmpty()) {
            return true;
         }

         if (ItemStack.isSameItemSameComponents(var5, var3) && var5.getCount() < var5.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   private boolean canStandAt(double var1, double var3, double var5) {
      AABB var7 = new AABB(var1 - TEXT_77, var3, var5 - TEXT_78, var1 + TEXT_79, var3 + TEXT_80, var5 + TEXT_81);
      return mc.level.noCollision(mc.player, var7);
   }

   private void handleTeleportFail(boolean var1) {
      this.count7++;
      if (this.count7 >= 100) {
         this.count7 = 0;
         if (var1) {
            this.logStatus(TELEPORT_AREA_UNAVAILABLE);
            this.blockPos3 = null;
            this.blockPos4 = null;
            this.time2 = time19;
         } else {
            this.logStatus(TELEPORT_TARGET_UNAVAILABLE);
            this.recordFoundPos();
            this.reset();
            this.keyFinderTask = KeyFinder.KeyFinderTask.SEARCH;
         }
      }
   }

   private long getChunkKey(int var1, int var2) {
      return this.packPos(var1 >> 3, var2 >> 3);
   }

   private void tick9() {
      if (mc.player != null && mc.getConnection() != null) {
         this.releaseMovementKeys();
         mc.gameMode.stopDestroyBlock();
         if (this.count6 > 0) {
            this.count6--;
         } else {
            this.selectSlot(this.count5);
            this.enabled7 = false;
            this.count6 = 0;
            this.count3 = 0;
            this.count4 = 0;
         }
      } else {
         this.reset22();
      }
   }

   private boolean isSearching() {
      return this.canReach();
   }

   private void openTarget() {
      if (this.minecartChest != null) {
         this.startPath(this.minecartChest.blockPosition(), 1);
      } else if (this.blockPos != null) {
         this.moveTo(this.blockPos);
      }
   }

   private boolean isKeyItem(ItemStack var1) {
      return itemSet.contains(var1.getItem());
   }

   private void lookAt(Vec3 var1) {
      Vec3 var2 = mc.player.getEyePosition();
      Vec3 var3 = var1.subtract(var2);
      double var4 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      float var6 = (float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - TEXT_92;
      float var7 = (float)(-Math.toDegrees(Math.atan2(var3.y, var4)));
      mc.player.setYRot(Mth.wrapDegrees(var6));
      mc.player.setXRot(Mth.clamp(var7, TEXT_93, TEXT_94));
   }

   private boolean canTeleport() {
      return !this.teleport.getValue() || !this.enabled9 || System.nanoTime() - this.time3 >= TEXT_48;
   }

   private void takeFromChest() {
      AbstractContainerMenu var1 = mc.player.containerMenu;
      if (!(var1 instanceof ChestMenu)) {
         this.breakChest();
      } else {
         int var2 = Math.max(0, var1.slots.size() - 36);
         Slot var3 = null;

         for (int var4 = 0; var4 < var2; var4++) {
            Slot var5 = (Slot)var1.slots.get(var4);
            ItemStack var6 = var5.getItem();
            if (!var6.isEmpty() && this.isTargetItem(var6)) {
               var3 = var5;
               break;
            }
         }

         if (var3 == null) {
            this.closeContainer(var1);
            this.breakChest();
         } else {
            if (this.vykidyvatMusor.getValue() && !this.canInsertItem(var1, var2, var3.getItem()) && this.hasEmptySlot(var1, var2)) {
               Slot var7 = this.findSlot(var1, var2);
               if (var7 != null) {
                  if (this.stopwatch2.hasElapsed(this.getTakeDelay(), true)) {
                     if (mc.gameMode != null) {
                        mc.gameMode.handleContainerInput(var1.containerId, var7.index, 0, ContainerInput.QUICK_MOVE, mc.player);
                     }

                     if (!this.enabled3) {
                        this.logStatus(DUMPING_JUNK_LOOT);
                     }

                     this.enabled3 = true;
                  }

                  return;
               }
            }

            if (this.stopwatch2.hasElapsed(this.getTakeDelay(), true)) {
               ItemStack var8 = var3.getItem();
               boolean var9 = this.isMapKey(var8);
               if (mc.gameMode != null) {
                  mc.gameMode.handleContainerInput(var1.containerId, var3.index, 0, ContainerInput.QUICK_MOVE, mc.player);
               }

               if (!this.enabled22) {
                  this.logStatus(var9 ? TAKING_KEY_CARD : TAKING_EXTRA_LOOT);
               }

               this.enabled22 = true;
            }
         }
      }
   }

   private boolean hasTarget() {
      return this.minecartChest != null ? this.minecartChest.isAlive() : this.blockPos != null && mc.level.getBlockState(this.blockPos).getBlock() instanceof ChestBlock;
   }

   private void autoHeal() {
      if (this.autoHeal.getValue()) {
         if (mc.player.getFoodData().getFoodLevel() < this.kogdaHealFood.getValue().intValue()) {
            if (this.stopwatch6.hasElapsed(TEXT_91, true)) {
               if (mc.getConnection() != null) {
                  mc.getConnection().sendCommand(HEAL);
               }

               this.logStatus(LOW_HUNGER_SENT);
            }
         }
      }
   }

   private boolean isNearXZ(BlockPos var1, double var2) {
      double var4 = mc.player.getX() - (var1.getX() + TEXT_97);
      double var6 = mc.player.getZ() - (var1.getZ() + TEXT_98);
      return var4 * var4 + var6 * var6 <= var2 * var2;
   }

   private boolean isTargetItem(ItemStack var1) {
      return this.chtoLutat.isOptionEnabled(KLYUCH_KARTY2) && this.isMapKey(var1)
         || this.chtoLutat.isOptionEnabled(ZACHAROVANNYE_YABLOKI2) && var1.is(Items.ENCHANTED_GOLDEN_APPLE)
         || this.chtoLutat.isOptionEnabled(ZOLOTYE_YABLOKI2) && var1.is(Items.GOLDEN_APPLE)
         || this.chtoLutat.isOptionEnabled(ZACHAR_KNIGI2) && var1.is(Items.ENCHANTED_BOOK);
   }

   private void teleportTo(KeyFinder.KeyFinderTarget var1) {
      this.count7 = 0;
      double var2 = Math.floor(var1.x()) + TEXT_83;
      double var4 = Math.floor(var1.z()) + TEXT_84;
      mc.player.setPos(var2, var1.y(), var4);
      this.enabled9 = true;
      this.time3 = System.nanoTime();
   }

   private void moveTo(BlockPos var1) {
      this.rememberKey(var1, this.findNearest(var1, 1));
   }

   private void processTeleport() {
      if (this.blockPos6 != null && System.nanoTime() >= this.time5) {
         BlockPos var1 = this.blockPos6;
         this.blockPos6 = null;
         this.time5 = 0L;
         if (this.teleport.getValue() && (this.blockPos != null || this.minecartChest != null)) {
            if (this.isReachable(var1)) {
               this.time6 = time13;
               this.count8 = 0;
            } else {
               long var2 = var1.asLong();
               if (this.time6 == var2) {
                  this.count8++;
               } else {
                  this.time6 = var2;
                  this.count8 = 1;
               }

               if (this.count8 >= 3) {
                  this.longSet4.add(var2);
                  if (var1.equals(this.blockPos4)) {
                     this.blockPos4 = null;
                     this.time2 = time14;
                  }

                  this.time6 = time15;
                  this.count8 = 0;
                  this.logStatus(TELEPORT_POINT_FAILED);
               }
            }
         }
      }
   }

   private void reset40() {
      this.time4 = time17;
      this.blockPos6 = null;
      this.time5 = 0L;
      this.time6 = time18;
      this.count8 = 0;
      this.longSet4.clear();
   }

   private BlockPos findTargetPos() {
      this.updateTarget();
      Vec3 var1 = this.getTargetPosition();
      BlockPos var2 = this.blockPos != null ? this.blockPos : (this.minecartChest != null ? this.minecartChest.blockPosition() : null);
      if (var1 != null && var2 != null) {
         BlockPos var3 = null;
         double var4 = amount3;

         for (int var6 = -2; var6 <= 2; var6++) {
            for (int var7 = -3; var7 <= 3; var7++) {
               for (int var8 = -3; var8 <= 3; var8++) {
                  BlockPos var9 = var2.offset(var7, var6, var8);
                  if (this.isValidPosition(var9)) {
                     Vec3 var10 = new Vec3(var9.getX() + TEXT_49, var9.getY() - 1.0, var9.getZ() + TEXT_50);
                     Vec3 var11 = this.getCenter(var9);
                     double var12 = var11.distanceToSqr(var1) * TEXT_51 + mc.player.distanceToSqr(var10);
                     if (var12 < var4) {
                        var4 = var12;
                        var3 = var9;
                     }
                  }
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   private boolean isReachable(BlockPos var1) {
      double var2 = mc.player.getX() - (var1.getX() + TEXT_86);
      double var4 = mc.player.getZ() - (var1.getZ() + TEXT_87);
      double var6 = var1.getY() - 1.0;
      double var8 = Math.min(Math.abs(mc.player.getY() - var6), Math.abs(mc.player.getY() - var1.getY()));
      return var2 * var2 + var4 * var4 <= TEXT_88 && var8 <= TEXT_89 && this.canReach();
   }

   private record KeyFinderTarget(double x, double y, double z) {
   }

   private enum KeyFinderTask {
      SEARCH,
      GOTO,
      OPEN,
      LOOT,
      EC_OPEN,
      EC_STORE,
      BREAK,
      BREAK_CART,
      EXPLORE;
   }
}
