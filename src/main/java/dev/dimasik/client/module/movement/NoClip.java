package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.FlyMotionTracker;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.PacketSendEvent;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.NoClipBlockCache;
import dev.dimasik.mixin.MinecraftMixin;
import dev.dimasik.mixin.MultiPlayerGameModeMixin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NoClip extends Module {
   private static final int TEXT_110 = 1;
   private static final int TEXT_29 = 2;
   private static final long TEXT_32 = 8000L;
   private static final Set<BlockPos> blockPosSet = ConcurrentHashMap.newKeySet();
   private final MultiChoiceSetting mode;
   private final SliderSetting delay;
   private final SliderSetting delayPryzhka;
   private final SliderSetting speedLomaniya;
   private final SliderSetting delayRmbMs;
   private final CheckboxSetting uvelichivatPing;
   private final SliderSetting ping;
   private final CheckboxSetting menyatOrderLomaniya;
   private final CheckboxSetting breakOnlyOdin;
   private final CheckboxSetting throughLyuki;
   private final CheckboxSetting burmalda;
   private final CheckboxSetting antiLezhak;
   private final CheckboxSetting baypassikDorogoy;
   private final CheckboxSetting burmaldayats;
   private final CheckboxSetting breakBlocksKotorykh;
   private final CheckboxSetting antiFantom;
   private final CheckboxSetting fiksUsadkiKhitboksa;
   private final EventListener<PlayerTickEvent.PlayerTickUpdateEvent> eventListener;
   private final SliderSetting intervalPerelomaMs;
   private final Stopwatch stopwatch;
   private final Stopwatch stopwatch2;
   private final Stopwatch stopwatch3;
   private final List<BlockPos> blockPosList;
   private final SliderSetting bps;
   private final CheckboxSetting skryvatLomanie;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final List<BlockPos> blockPosList2;
   private final Map<BlockPos, Long> map;
   private final Stopwatch stopwatch4;
   private final CopyOnWriteArrayList<Packet<?>> packetList;
   private final Stopwatch stopwatch5;
   private final EventListener<AimTargetEvent> eventListener3;
   private BlockPos blockPos;
   private long time;
   private int count2;
   private boolean enabled7;
   private BlockPos blockPos2;
   private long time2;
   private long time3;
   private boolean enabled22;
   private boolean enabled3;
   private int count3;
   private BlockPos blockPos3;
   private boolean enabled4;
   private final EventListener<PacketSendEvent> eventListener4;
   private boolean enabled5;
   private boolean enabled6;
   private final EventListener<RotationRequest> eventListener5;
   private long time4;
   private final EventListener<PlayerTickEvent> eventListener6;
   private static final String NOCLIP = "NoClip";
   private static final String POZVOLYAET_VAM_KHODIT = "Позволяет вам ходить через стены и двери";
   private static final String MODE = "Режим";
   private static final String BLOCKS2 = "Блоки";
   private static final String FLAY_RW = "Флай (RW)";
   private static final String DVERI = "Двери";
   private static final String DELAY = "Задержка";
   private static final float TEXT_42 = 500.0F;
   private static final float TEXT_5 = 500.0F;
   private static final float TEXT_6 = 50.0F;
   private static final String DELAY_PRYZHKA = "Задержка прыжка";
   private static final float TEXT_7 = 10.0F;
   private static final String SPEED_LOMANIYA = "Скорость ломания";
   private static final float TEXT_8 = 0.1F;
   private static final float TEXT_9 = 0.05F;
   private static final String DELAY_RMB_MS = "Задержка ПКМ (мс)";
   private static final float TEXT_10 = 400.0F;
   private static final float TEXT_11 = 2000.0F;
   private static final float TEXT_12 = 10.0F;
   private static final String UVELICHIVAT_PING = "Увеличивать пинг";
   private static final String PING = "Пинг)";
   private static final float TEXT_13 = 200.0F;
   private static final float TEXT_14 = 50.0F;
   private static final float TEXT_15 = 2000.0F;
   private static final float TEXT_16 = 25.0F;
   private static final String MENYAT_ORDER_LOMANIYA = "Менять порядок ломания";
   private static final String BREAK_ONLY_ODIN = "Ломать только один блок перед собой в позе лежа";
   private static final String THROUGH_LYUKI = "Сквозь люки";
   private static final String BURMALDA = "Бурмалда";
   private static final String ANTI_LEZHAK = "Анти-лежак";
   private static final String BAYPASSIK_DOROGOY = "Байпассик дорогой";
   private static final String BURMALDAYATS = "Бурмалдаяц";
   private static final String BREAK_BLOCKS_KOTORYKH = "Ломать блоки в которых ты находишься";
   private static final String ANTI_FANTOM = "Анти-фантом";
   private static final String FIKS_USADKI_KHITBOKSA = "Фикс усадки хитбокса";
   private static final String INTERVAL_PERELOMA_MS = "Интервал перелома (мс)";
   private static final float TEXT_17 = 200.0F;
   private static final float TEXT_18 = 2000.0F;
   private static final float TEXT_19 = 10.0F;
   private static final String BPS = "БПС";
   private static final float TEXT_20 = 12.0F;
   private static final float TEXT_21 = 20.0F;
   private static final String SKRYVAT_LOMANIE = "Скрывать ломание";
   private static final String BLOCKS3 = "Блоки";
   private static final String BLOCKS_22 = "Блоки 2";
   private static final String BLOCKS4 = "Блоки";
   private static final String BLOCKS_23 = "Блоки 2";
   private static final String DVERI2 = "Двери";
   private static final String BLOCKS5 = "Блоки";
   private static final String BLOCKS_24 = "Блоки 2";
   private static final String BLOCKS6 = "Блоки";
   private static final String BLOCKS_25 = "Блоки 2";
   private static final String FLAY_RW2 = "Флай (RW)";
   private static final String BLOCKS7 = "Блоки";
   private static final String BLOCKS_26 = "Блоки 2";
   private static final String DVERI3 = "Двери";
   private static final String BLOCKS8 = "Блоки";
   private static final long TEXT_22 = 50L;
   private static final String BLOCKS9 = "Блоки";
   private static final String BLOCKS_27 = "Блоки 2";
   private static final String BLOCKS10 = "Блоки";
   private static final String BLOCKS_28 = "Блоки 2";
   private static final String BLOCKS11 = "Блоки";
   private static final String BLOCKS12 = "Блоки";
   private static final String FLAY_RW3 = "Флай (RW)";
   private static final String BLOCKS13 = "Блоки";
   private static final String BLOCKS_29 = "Блоки 2";
   private static final String DVERI4 = "Двери";
   private static final String BLOCKS14 = "Блоки";
   private static final String BLOCKS15 = "Блоки";
   private static final String BLOCKS_210 = "Блоки 2";
   private static final long TEXT_23 = 8000L;
   private static final String BLOCKS16 = "Блоки";
   private static final String BLOCKS_211 = "Блоки 2";
   private static final String PREDMETE_NO_ZACHAROVANIYA = "На предмете нет зачарования \"Эффективность 7\", будьте аккуратны тк есть шанс кика.";
   private static final String VNIMANIE = "ВНИМАНИЕ !!! ";
   private static final String DLYA_ISPOLZOVANIYA_MODULYA = "Для использования модуля нужно зачарование на кирке/топоре/лопате эффективность 7. Иначе модуль будет работать хуже.";
   private static final long TEXT_24 = 3000L;
   private static final long TEXT_25 = 8000L;
   private static final long TEXT_26 = 200L;
   private static final double TEXT_27 = 1000.0;
   private static final long TEXT_28 = 4000L;
   private static final double amount = Double.MAX_VALUE;
   private static final String BLOCKS17 = "Блоки";
   private static final String BLOCKS_212 = "Блоки 2";
   private static final String BLOCKS_213 = "Блоки 2";
   private static final String BLOCKS18 = "Блоки";
   private static final String BLOCKS_214 = "Блоки 2";
   private static final String BLOCKS19 = "Блоки";
   private static final String BLOCKS_215 = "Блоки 2";
   private static final String BLOCKS20 = "Блоки";
   private static final String BLOCKS_216 = "Блоки 2";
   private static final String BLOCKS21 = "Блоки";
   private static final String BLOCKS22 = "Блоки";
   private static final String BLOCKS23 = "Блоки";
   private static final String BLOCKS24 = "Блоки";
   private static final String DVERI5 = "Двери";
   private static final String DVERI6 = "Двери";
   private static final String BLOCKS25 = "Блоки";
   private static final String BLOCKS26 = "Блоки";
   private static final String BLOCKS27 = "Блоки";
   private static final String DVERI7 = "Двери";
   private static final String BLOCKS28 = "Блоки";
   private static final String FLAY_RW4 = "Флай (RW)";

   private void restoreSlot() {
      if (this.count2 != -1) {
         if (mc.player != null && mc.gameMode != null) {
            mc.player.getInventory().setSelectedSlot(this.count2);
            mc.gameMode.ensureHasSentCarriedItem();
         }

         this.count2 = -1;
      }
   }

   private boolean isPassable2(BlockState var1) {
      Block var2 = var1.getBlock();
      if (var2 instanceof DoorBlock) {
         return (Boolean)var1.getValue(DoorBlock.OPEN);
      } else if (var2 instanceof FenceGateBlock) {
         return (Boolean)var1.getValue(FenceGateBlock.OPEN);
      } else {
         return var2 instanceof TrapDoorBlock ? (Boolean)var1.getValue(TrapDoorBlock.OPEN) : false;
      }
   }

   private void useItemOn(BlockPos var1) {
      ((MinecraftMixin)mc).setItemUseCooldown(0);
      BlockHitResult var2 = new BlockHitResult(Vec3.atCenterOf(var1), Direction.UP, var1, false);
      mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, var2);
      mc.player.swing(InteractionHand.MAIN_HAND);
   }

   private boolean isTool(ItemStack var1) {
      return var1.is(ItemTags.PICKAXES) || var1.is(ItemTags.AXES) || var1.is(ItemTags.SHOVELS);
   }

   private Component getWarning() {
      return Component.literal(VNIMANIE)
         .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
         .append(Component.literal(DLYA_ISPOLZOVANIYA_MODULYA).withStyle(ChatFormatting.YELLOW));
   }

   private void releaseKeys() {
      mc.player.setShiftKeyDown(false);
      if (mc.player.input != null && mc.player.input.keyPresses != null) {
         Input var1 = mc.player.input.keyPresses;
         mc.player.input.keyPresses = new Input(var1.forward(), var1.backward(), var1.left(), var1.right(), var1.jump(), false, var1.sprint());
      }
   }

   private void updateClip() {
      this.restoreSlot();
      this.blockPos2 = null;
      this.time3 = System.currentTimeMillis() + (long)(TEXT_27 / this.bps.getValue().floatValue());
   }

   private void startBreaking(BlockPos var1) {
      if (var1 != null && !mc.level.isEmptyBlock(var1) && this.tryMineBlock(var1)) {
         this.addBlockPos(var1);
         Direction var2 = this.findEscapeDirection(var1);
         mc.gameMode.startDestroyBlock(var1, var2);
         this.swingHand();
         MultiPlayerGameModeMixin var3 = (MultiPlayerGameModeMixin)mc.gameMode;
         var3.setBlockBreakingCooldown(0);
         var3.setCurrentBreakingProgress(this.speedLomaniya.getValue());
         mc.gameMode.continueDestroyBlock(var1, var2);
      }
   }

   private void update() {
      if (!this.enabled3) {
         if (!this.enabled22) {
            this.collectBlocksAhead(this.count3);
            this.blockPos3 = this.getBlockPos();
            this.enabled22 = true;
         }

         this.tickBreaking();
         if (this.blockPosList2.isEmpty() && this.blockPos2 == null) {
            this.enabled22 = false;
            this.enabled3 = true;
            this.stopwatch4.reset();
         }
      } else {
         int var1 = this.getDirectionOffset(this.getBlockPos());
         if (var1 >= this.count3 || this.stopwatch4.hasElapsed(TEXT_28)) {
            this.enabled3 = false;
            if (this.burmaldayats.getValue()) {
               this.count3 = this.count3 == 1 ? 2 : 1;
            }
         }
      }
   }

   private void swingHand() {
      if (mc.player != null) {
         mc.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   private void cleanup() {
      long var1 = System.currentTimeMillis() - TEXT_23;
      this.map.forEach((var3, var4) -> {
         if (var4 < var1 && this.map.remove(var3, var4)) {
            blockPosSet.remove(var3);
         }
      });
   }

   private boolean isTrapdoorAbove() {
      BlockPos var1 = this.getBlockPos().below();
      return mc.level.getBlockState(var1).getBlock() instanceof TrapDoorBlock;
   }

   private void collectBlocksAhead(int var1) {
      this.blockPosList2.clear();
      BlockPos var2 = this.getBlockPos();
      Direction var3 = mc.player.getDirection();

      for (int var4 = 1; var4 <= var1; var4++) {
         BlockPos var5 = var2.relative(var3, var4);

         for (int var6 = 0; var6 < 2; var6++) {
            BlockPos var7 = var5.above(var6);
            if (!mc.level.isEmptyBlock(var7)) {
               this.blockPosList2.add(var7);
            }
         }
      }

      if (this.breakBlocksKotorykh.getValue()) {
         for (int var8 = 0; var8 < 2; var8++) {
            BlockPos var9 = var2.above(var8);
            if (!mc.level.isEmptyBlock(var9)) {
               this.blockPosList2.add(var9);
            }
         }
      }
   }

   private void handleRotation(RotationRequest var1) {
      if (!this.isEnabled()) {
         this.enabled6 = false;
      } else if (this.mode.matchesOption(FLAY_RW3)) {
         this.enabled6 = false;
         var1.setEnabled6(false);
      } else {
         boolean var2 = this.mode.matchesOption(BLOCKS13) || this.mode.matchesOption(BLOCKS_29);
         boolean var3 = this.mode.matchesOption(DVERI4);
         if (!var2 && !var3) {
            this.enabled6 = false;
         } else {
            if (var3 && this.burmalda.getValue()) {
               var1.setEnabled6(true);
            }

            if (var2 && this.fiksUsadkiKhitboksa.getValue()) {
               var1.setEnabled6(false);
            }

            if (this.enabled6) {
               var1.setEnabled5(true);
               this.enabled6 = false;
            }
         }
      }
   }

   public NoClip() {
      super(NOCLIP, POZVOLYAET_VAM_KHODIT, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(BLOCKS2), new ModuleOption(FLAY_RW), new ModuleOption(DVERI));
      this.delay = new SliderSetting(DELAY, TEXT_42, 0.0F, TEXT_5).setValue4(TEXT_6).visibleWhen(() -> this.mode.matchesOption(FLAY_RW4));
      this.delayPryzhka = new SliderSetting(DELAY_PRYZHKA, 0.0F, 0.0F, TEXT_7).setValue4(1.0F);
      this.speedLomaniya = new SliderSetting(SPEED_LOMANIYA, 1.0F, TEXT_8, 1.0F).setValue4(TEXT_9).visibleWhen(() -> this.mode.matchesOption(BLOCKS28));
      this.delayRmbMs = new SliderSetting(DELAY_RMB_MS, TEXT_10, 0.0F, TEXT_11).setValue4(TEXT_12).visibleWhen(() -> this.mode.matchesOption(DVERI7));
      this.uvelichivatPing = new CheckboxSetting(UVELICHIVAT_PING, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS27));
      this.ping = new SliderSetting(PING, TEXT_13, TEXT_14, TEXT_15).setValue4(TEXT_16).visibleWhen(this.uvelichivatPing::getValue);
      this.menyatOrderLomaniya = new CheckboxSetting(MENYAT_ORDER_LOMANIYA, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS26));
      this.breakOnlyOdin = new CheckboxSetting(BREAK_ONLY_ODIN, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS25));
      this.throughLyuki = new CheckboxSetting(THROUGH_LYUKI, false).visibleWhen(() -> this.mode.matchesOption(DVERI6));
      this.burmalda = new CheckboxSetting(BURMALDA, false).visibleWhen(() -> this.mode.matchesOption(DVERI5));
      this.antiLezhak = new CheckboxSetting(ANTI_LEZHAK, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS24));
      this.baypassikDorogoy = new CheckboxSetting(BAYPASSIK_DOROGOY, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS23));
      this.burmaldayats = new CheckboxSetting(BURMALDAYATS, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS22));
      this.breakBlocksKotorykh = new CheckboxSetting(BREAK_BLOCKS_KOTORYKH, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS21));
      this.antiFantom = new CheckboxSetting(ANTI_FANTOM, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS20) || this.mode.matchesOption(BLOCKS_216));
      this.fiksUsadkiKhitboksa = new CheckboxSetting(FIKS_USADKI_KHITBOKSA, false).visibleWhen(() -> this.mode.matchesOption(BLOCKS19) || this.mode.matchesOption(BLOCKS_215));
      this.eventListener = this::onPlayerTick;
      this.intervalPerelomaMs = new SliderSetting(INTERVAL_PERELOMA_MS, TEXT_17, 0.0F, TEXT_18).setValue4(TEXT_19).visibleWhen(() -> this.mode.matchesOption(BLOCKS18) || this.mode.matchesOption(BLOCKS_214));
      this.stopwatch = new Stopwatch();
      this.stopwatch2 = new Stopwatch();
      this.stopwatch3 = new Stopwatch();
      this.blockPosList = new ArrayList<>();
      this.bps = new SliderSetting(BPS, TEXT_20, 1.0F, TEXT_21).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(BLOCKS_213));
      this.skryvatLomanie = new CheckboxSetting(SKRYVAT_LOMANIE, true).visibleWhen(() -> this.mode.matchesOption(BLOCKS17) || this.mode.matchesOption(BLOCKS_212));
      this.eventListener2 = this::onPacketReceive;
      this.blockPosList2 = new ArrayList<>();
      this.map = new ConcurrentHashMap<>();
      this.stopwatch4 = new Stopwatch();
      this.packetList = new CopyOnWriteArrayList<>();
      this.stopwatch5 = new Stopwatch();
      this.eventListener3 = new EventListener<AimTargetEvent>() {
         public static final String BLOCKS = "Блоки";
         public static final String BLOCKS_2 = "Блоки 2";
         public static final int count = Integer.MIN_VALUE;

         @Override
         public int getDefaultPitch() {
            return count;
         }

         public void onAimTarget(AimTargetEvent var1) {
            if (NoClip.this.isEnabled() && (NoClip.this.mode.matchesOption(BLOCKS) || NoClip.this.mode.matchesOption(BLOCKS_2))) {
               var1.setValue2(0.0F);
            }
         }
      };
      this.count2 = -1;
      this.count3 = 1;
      this.blockPos3 = BlockPos.ZERO;
      this.eventListener4 = this::onPacketSend;
      this.eventListener5 = this::handleRotation;
      this.eventListener6 = this::handleTick;
      this.addSettings(
         this.mode,
         this.delay,
         this.delayPryzhka,
         this.speedLomaniya,
         this.delayRmbMs,
         this.burmalda,
         this.throughLyuki,
         this.antiLezhak,
         this.bps,
         this.skryvatLomanie,
         this.fiksUsadkiKhitboksa,
         this.intervalPerelomaMs
      );
   }

   private int findBestTool(BlockState var1) {
      int var2 = -1;
      float var3 = 1.0F;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = mc.player.getInventory().getItem(var4);
         if (!var5.isEmpty() && this.isToolItem(var5)) {
            float var6 = var5.getDestroySpeed(var1);
            int var7 = this.getEfficiencyLevel(var5);
            if (var6 > 1.0F && var7 > 0) {
               var6 += var7 * var7 + 1.0F;
            }

            if (var6 > var3) {
               var3 = var6;
               var2 = var4;
            }
         }
      }

      return var2;
   }

   private void breakBlock() {
      if (this.stopwatch2.hasElapsed(this.delayRmbMs.getValue().longValue())) {
         BlockPos var1 = this.getHitPos();
         if (var1 != null && !mc.level.isEmptyBlock(var1)) {
            BlockState var2 = mc.level.getBlockState(var1);
            if (this.isPassable(var2) && !this.isPassable2(var2)) {
               this.useItemOn(var1);
            }

            this.stopwatch2.reset();
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (mc.player != null) {
         mc.player.noPhysics = false;
      }

      FlyMotionTracker.reset();
      this.reset();
      this.blockPosList2.clear();
      this.blockPos2 = null;
      blockPosSet.clear();
      this.map.clear();
      NoClipBlockCache.blockPosSet.clear();
      this.enabled6 = false;
      this.enabled22 = false;
      this.enabled3 = false;
      this.count3 = 1;
      this.blockPos3 = BlockPos.ZERO;
      this.restoreSlot();
      this.flushPackets();
      if (mc.player != null && (this.mode.matchesOption(BLOCKS4) || this.mode.matchesOption(BLOCKS_23) || this.mode.matchesOption(DVERI2))) {
         this.releaseKeys();
      }
   }

   private boolean isToolItem(ItemStack var1) {
      return var1.is(ItemTags.PICKAXES) || var1.is(ItemTags.AXES) || var1.is(ItemTags.SHOVELS) || var1.is(ItemTags.HOES);
   }

   private Component getDisplayName() {
      return Component.literal(PREDMETE_NO_ZACHAROVANIYA).withStyle(ChatFormatting.GOLD);
   }

   private void tickBreaking() {
      long var1 = System.currentTimeMillis();
      if (this.blockPos2 != null) {
         if (mc.level.isEmptyBlock(this.blockPos2)) {
            this.updateClip();
         } else if (var1 - this.time2 > TEXT_26) {
            mc.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, this.blockPos2, this.findEscapeDirection(this.blockPos2)));
            this.updateClip();
         }
      } else if (var1 >= this.time3) {
         while (!this.blockPosList2.isEmpty()) {
            BlockPos var3 = this.blockPosList2.removeFirst();
            if (!mc.level.isEmptyBlock(var3)) {
               int var4 = mc.player.getInventory().getSelectedSlot();
               int var5 = this.findBestTool(mc.level.getBlockState(var3));
               if (var5 != -1 && var5 != var4) {
                  this.count2 = var4;
                  mc.player.getInventory().setSelectedSlot(var5);
                  mc.gameMode.ensureHasSentCarriedItem();
               } else {
                  this.count2 = -1;
               }

               this.addBlockPos(var3);
               mc.getConnection().send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var3, this.findEscapeDirection(var3)));
               this.swingHand();
               this.blockPos2 = var3;
               this.time2 = var1;
               return;
            }
         }
      }
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (this.isEnabled() && this.uvelichivatPing.getValue() && this.mode.matchesOption(BLOCKS14) && !this.enabled4) {
         Packet var2 = var1.getPacket();
         if (!(var2 instanceof ServerboundKeepAlivePacket) && !(var2 instanceof ServerboundPongPacket)) {
            var1.setEnabled(true);
            this.packetList.add(var2);
         }
      }
   }

   private int getDirectionOffset(BlockPos var1) {
      int var2 = var1.getX() - this.blockPos3.getX();
      int var3 = var1.getZ() - this.blockPos3.getZ();

      return switch (mc.player.getDirection()) {
         case EAST -> var2;
         case WEST -> -var2;
         case SOUTH -> var3;
         case NORTH -> -var3;
         default -> 0;
      };
   }

   private void addBlockPos(BlockPos var1) {
      if (var1 != null) {
         BlockPos var2 = var1.immutable();
         this.map.put(var2, System.currentTimeMillis());
         if (this.skryvatLomanie.getValue()) {
            blockPosSet.add(var2);
         }
      }
   }

   private boolean isTracked(BlockPos var1) {
      return this.map.containsKey(var1) || blockPosSet.contains(var1) || NoClipBlockCache.blockPosSet.contains(var1);
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (this.isEnabled() && (this.mode.matchesOption(BLOCKS15) || this.mode.matchesOption(BLOCKS_210))) {
         Packet var2 = var1.getPacket();
         if (var2 instanceof ClientboundBlockDestructionPacket var3) {
            if (this.skryvatLomanie.getValue() && blockPosSet.contains(var3.getPos())) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundLevelEventPacket var4) {
            if (this.skryvatLomanie.getValue() && var4.getType() == 2001 && blockPosSet.contains(var4.getPos())) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundSoundPacket var5) {
            BlockPos var8 = BlockPos.containing(var5.getX(), var5.getY(), var5.getZ());
            if (this.skryvatLomanie.getValue() && blockPosSet.contains(var8)) {
               var1.setEnabled(true);
            }
         } else if (var2 instanceof ClientboundBlockUpdatePacket var6) {
            BlockPos var9 = var6.getPos().immutable();
            if (this.isTracked(var9)) {
               if (var6.getBlockState().isAir()) {
                  this.removeBlock2(var9);
                  if (this.skryvatLomanie.getValue()) {
                     var1.setEnabled(true);
                  }
               } else {
                  this.removeBlock(var9);
                  if (this.antiFantom.getValue()) {
                     var1.setEnabled(true);
                     this.breakBlock(var9);
                  }
               }
            }
         } else if (var2 instanceof ClientboundSectionBlocksUpdatePacket var7) {
            boolean[] var10 = new boolean[]{false};
            var7.runUpdates((var2x, var3x) -> {
               BlockPos var4x = var2x.immutable();
               if (this.isTracked(var4x)) {
                  if (var3x.isAir()) {
                     this.removeBlock2(var4x);
                     if (this.skryvatLomanie.getValue()) {
                        var10[0] = true;
                     }
                  } else {
                     this.removeBlock(var4x);
                     if (this.antiFantom.getValue()) {
                        var10[0] = true;
                        this.breakBlock(var4x);
                     }
                  }
               }
            });
            if (var10[0]) {
               var1.setEnabled(true);
            }
         }
      }
   }

   private int getEfficiencyLevel(ItemStack var1) {
      return EnchantmentHelper.getItemEnchantmentLevel(
         (Holder)mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(Enchantments.EFFICIENCY).orElseThrow(), var1
      );
   }

   private void processNext() {
      if (this.blockPosList.isEmpty()) {
         this.reset();
      } else {
         this.blockPos = this.blockPosList.removeFirst();
         if (!this.tryMineBlock(this.blockPos)) {
            this.blockPos = null;
            if (this.blockPosList.isEmpty()) {
               this.reset();
            } else {
               this.processNext();
            }
         } else {
            this.addBlockPos(this.blockPos);
            mc.gameMode.startDestroyBlock(this.blockPos, this.findEscapeDirection(this.blockPos));
            this.swingHand();
         }
      }
   }

   private void handleTick(PlayerTickEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null && mc.gameMode != null) {
         this.enabled6 = false;
         if (this.mode.matchesOption(FLAY_RW2)) {
            boolean var13 = mc.options.keyUp.isDown();
            boolean var14 = mc.options.keyJump.isDown();
            boolean var15 = mc.options.keyShift.isDown();
            if (!mc.player.onGround()) {
               double var16 = (var14 ? 1.0 : 0.0) - (var15 ? 1.0 : 0.0);
               if (var13 || var16 != 0.0) {
                  if (this.stopwatch.hasElapsed(this.delay.getValue().longValue())) {
                     double var17 = Math.toRadians(mc.player.getYRot());
                     double var9 = var13 ? -Math.sin(var17) : 0.0;
                     double var11 = var13 ? Math.cos(var17) : 0.0;
                     if (mc.options.getCameraType().isFirstPerson()) {
                        FlyMotionTracker.update(mc.player);
                     } else {
                        FlyMotionTracker.reset();
                     }

                     mc.player.setPos(mc.player.getX() + var9, mc.player.getY() + var16, mc.player.getZ() + var11);
                     this.stopwatch.reset();
                  }
               }
            }
         } else {
            boolean var2 = this.mode.matchesOption(BLOCKS7) || this.mode.matchesOption(BLOCKS_26);
            boolean var3 = this.mode.matchesOption(DVERI3);
            if (var2 || var3) {
               if (var2 && this.fiksUsadkiKhitboksa.getValue()) {
                  this.tick();
               }

               boolean var4 = var2 && this.skryvatLomanie.getValue();
               mc.player.noPhysics = false;
               if (!var4) {
                  blockPosSet.clear();
                  NoClipBlockCache.blockPosSet.clear();
               }

               this.cleanup();
               if (this.mode.matchesOption(BLOCKS8) && this.antiLezhak.getValue() && this.isSwimming()) {
                  this.breakBlocks();
               }

               if (var3) {
                  ((MinecraftMixin)mc).setItemUseCooldown(0);
               }

               if (var2) {
                  ((MultiPlayerGameModeMixin)mc.gameMode).setBlockBreakingCooldown(0);
               }

               if (var3 && this.throughLyuki.getValue() && this.isTrapdoorAbove()) {
                  this.tickTrapdoor();
               } else {
                  mc.player.noJumpDelay = 0;
                  boolean var5 = mc.player.horizontalCollision;
                  boolean var6 = false;
                  long var7 = this.delayPryzhka.getValue().longValue() * TEXT_22;
                  if (mc.player.onGround() && this.stopwatch.hasElapsed(var7)) {
                     this.enabled6 = true;
                     this.stopwatch.reset();
                     var6 = true;
                  }

                  if (var6) {
                     if (var3 && var5) {
                        this.breakBlock();
                     }

                     if (this.mode.matchesOption(BLOCKS9) && !this.baypassikDorogoy.getValue()) {
                        this.updateBreaking2();
                     }

                     if (this.mode.matchesOption(BLOCKS_27) && !this.baypassikDorogoy.getValue()) {
                        this.collectBlocks();
                     }
                  }
               }

               if (this.mode.matchesOption(BLOCKS10)) {
                  if (this.baypassikDorogoy.getValue()) {
                     this.update();
                  } else if (this.enabled7) {
                     this.updateBreaking();
                  }
               }

               if (this.mode.matchesOption(BLOCKS_28)) {
                  if (this.baypassikDorogoy.getValue()) {
                     this.update();
                  } else {
                     this.collectBlocks();
                     this.tickBreaking();
                  }
               }

               if (var2 && !this.baypassikDorogoy.getValue() && this.intervalPerelomaMs.getValue() > 0.0F && !this.enabled7 && this.stopwatch3.hasElapsed(this.intervalPerelomaMs.getValue().longValue())) {
                  if (this.mode.matchesOption(BLOCKS11)) {
                     this.updateBreaking2();
                  } else {
                     this.collectBlocks();
                  }

                  this.stopwatch3.reset();
               }

               if (this.uvelichivatPing.getValue() && this.mode.matchesOption(BLOCKS12)) {
                  if (!this.packetList.isEmpty() && this.stopwatch5.getElapsed() > this.ping.getValue().longValue()) {
                     this.flushPackets();
                  }
               } else if (!this.packetList.isEmpty()) {
                  this.flushPackets();
               }
            }
         }
      }
   }

   private void tickTrapdoor() {
      if (this.stopwatch2.hasElapsed(this.delayRmbMs.getValue().longValue())) {
         BlockPos var1 = this.getBlockPos().below();
         if (!mc.level.isEmptyBlock(var1) && mc.level.getBlockState(var1).getBlock() instanceof TrapDoorBlock) {
            this.useItemOn(var1);
            this.stopwatch2.reset();
         }
      }
   }

   private void removeBlock(BlockPos var1) {
      this.map.remove(var1);
      NoClipBlockCache.blockPosSet.remove(var1);
      if (!this.antiFantom.getValue()) {
         blockPosSet.remove(var1);
      }
   }

   private void removeBlock2(BlockPos var1) {
      this.map.remove(var1);
      if (this.skryvatLomanie.getValue()) {
         blockPosSet.add(var1);
         NoClipBlockCache.blockPosSet.add(var1);
      } else {
         blockPosSet.remove(var1);
         NoClipBlockCache.blockPosSet.remove(var1);
      }
   }

   private boolean isSwimming() {
      return mc.player != null && mc.player.getPose() == Pose.SWIMMING;
   }

   private Direction findEscapeDirection(BlockPos var1) {
      BlockState var2 = mc.level.getBlockState(var1);
      VoxelShape var3 = var2.getCollisionShape(mc.level, var1);
      AABB var4 = var3.isEmpty() ? new AABB(var1) : var3.bounds().move(var1);
      Vec3 var5 = mc.player.getEyePosition();
      Direction var6 = null;
      double var7 = amount;
      if (var5.x <= var4.minX) {
         var7 = var4.minX - var5.x;
         var6 = Direction.WEST;
      }

      if (var5.x >= var4.maxX && var5.x - var4.maxX < var7) {
         var7 = var5.x - var4.maxX;
         var6 = Direction.EAST;
      }

      if (var5.z <= var4.minZ && var4.minZ - var5.z < var7) {
         var7 = var4.minZ - var5.z;
         var6 = Direction.NORTH;
      }

      if (var5.z >= var4.maxZ && var5.z - var4.maxZ < var7) {
         var6 = Direction.SOUTH;
      }

      if (var6 != null) {
         return var6;
      } else if (var5.y >= var4.maxY) {
         return Direction.UP;
      } else {
         return var5.y <= var4.minY ? Direction.DOWN : mc.player.getDirection().getOpposite();
      }
   }

   private BlockPos getHitPos() {
      return mc.hitResult instanceof BlockHitResult var2 ? var2.getBlockPos() : null;
   }

   private boolean tryMineBlock(BlockPos var1) {
      if (var1 != null && !mc.level.isEmptyBlock(var1)) {
         int var2 = this.findBestTool(mc.level.getBlockState(var1));
         if (var2 == -1) {
            return false;
         }

         ItemStack var3 = mc.player.getInventory().getItem(var2);
         if (!this.isTool(var3)) {
            return false;
         }

         mc.player.getInventory().setSelectedSlot(var2);
         mc.gameMode.ensureHasSentCarriedItem();
         return true;
      } else {
         return false;
      }
   }

   private void tick() {
      if (this.isEnabled() && (this.mode.matchesOption(BLOCKS16) || this.mode.matchesOption(BLOCKS_211)) && mc.player != null && mc.level != null) {
         this.releaseKeys();
         AABB var1 = mc.player.getDimensions(Pose.STANDING).makeBoundingBox(mc.player.position());
         if (mc.player.getPose() != Pose.STANDING && mc.level.noCollision(mc.player, var1)) {
            mc.player.setPose(Pose.STANDING);
         }
      }
   }

   private void updateBreaking2() {
      if (!this.enabled7) {
         Direction var1 = mc.player.getDirection();
         BlockPos var2 = this.getBlockPos();
         this.blockPosList.clear();
         if (this.breakOnlyOdin.getValue() && this.isSwimming()) {
            BlockPos var9 = var2.relative(var1);
            if (!mc.level.isEmptyBlock(var9)) {
               this.blockPosList.add(var9);
            }
         } else {
            int var3 = this.burmaldayats.getValue() ? 2 : 1;

            for (int var4 = 1; var4 <= var3; var4++) {
               BlockPos var5 = var2.relative(var1, var4);

               for (int var6 = 0; var6 < 2; var6++) {
                  BlockPos var7 = var5.above(var6);
                  if (!mc.level.isEmptyBlock(var7)) {
                     this.blockPosList.add(var7);
                  }
               }
            }
         }

         if (this.breakBlocksKotorykh.getValue()) {
            for (int var10 = 0; var10 < 2; var10++) {
               BlockPos var12 = var2.above(var10);
               if (!mc.level.isEmptyBlock(var12)) {
                  this.blockPosList.add(var12);
               }
            }
         }

         if (!this.blockPosList.isEmpty()) {
            boolean var11 = true;

            for (BlockPos var14 : this.blockPosList) {
               BlockState var15 = mc.level.getBlockState(var14);
               int var16 = this.findBestTool(var15);
               if (var16 == -1) {
                  var11 = false;
               } else {
                  ItemStack var8 = mc.player.getInventory().getItem(var16);
                  if (!this.isTool(var8) || this.getEfficiencyLevel(var8) < 7) {
                     var11 = false;
                  }
               }
            }

            this.enabled5 = var11;
            if (!this.enabled5 && System.currentTimeMillis() - this.time4 > TEXT_24) {
               ChatUtil.sendChatMessage(this.getDisplayName());
               this.time4 = System.currentTimeMillis();
            }

            if (this.menyatOrderLomaniya.getValue()) {
               this.blockPosList
                  .sort(
                     Comparator.<BlockPos>comparingInt(var1x -> Math.abs(var1x.getX() - var2.getX()) + Math.abs(var1x.getZ() - var2.getZ()))
                        .thenComparingInt(Vec3i::getY)
                  );
            }

            this.count2 = mc.player.getInventory().getSelectedSlot();
            this.enabled7 = true;
            this.time = System.currentTimeMillis();
            mc.gameMode.ensureHasSentCarriedItem();
            this.processNext();
         }
      }
   }

   private void onPlayerTick(PlayerTickEvent.PlayerTickUpdateEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null) {
         if ((this.mode.matchesOption(BLOCKS6) || this.mode.matchesOption(BLOCKS_25)) && this.fiksUsadkiKhitboksa.getValue()) {
            this.tick();
         }
      }
   }

   private void breakBlocks() {
      int var1 = mc.player.getInventory().getSelectedSlot();
      BlockPos var2 = this.getBlockPos();
      this.startBreaking(var2);
      this.startBreaking(var2.above());
      mc.player.getInventory().setSelectedSlot(var1);
      mc.gameMode.ensureHasSentCarriedItem();
   }

   private boolean isPassable(BlockState var1) {
      Block var2 = var1.getBlock();
      return var2 instanceof DoorBlock || var2 instanceof FenceGateBlock || var2 instanceof TrapDoorBlock;
   }

   private void breakBlock(BlockPos var1) {
      if (mc.player != null && mc.getConnection() != null && mc.level != null && !mc.level.isEmptyBlock(var1)) {
         this.addBlockPos(var1);
         Direction var2 = this.findEscapeDirection(var1);
         mc.getConnection().send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2));
         mc.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1, var2));
         this.swingHand();
      }
   }

   public static boolean isBlocked(BlockPos var0) {
      return var0 != null && blockPosSet.contains(var0);
   }

   private void updateBreaking() {
      if (System.currentTimeMillis() - this.time > TEXT_25) {
         this.reset();
      } else if (!this.enabled5) {
         if (this.blockPos != null && !mc.level.isEmptyBlock(this.blockPos)) {
            ((MultiPlayerGameModeMixin)mc.gameMode).setBlockBreakingCooldown(0);
            boolean var3 = mc.gameMode.continueDestroyBlock(this.blockPos, this.findEscapeDirection(this.blockPos));
            this.swingHand();
            if (var3) {
               mc.gameMode.stopDestroyBlock();
               this.blockPos = null;
               if (this.blockPosList.isEmpty()) {
                  this.reset();
               } else {
                  this.processNext();
               }
            }
         } else {
            this.blockPos = null;
            if (this.blockPosList.isEmpty()) {
               this.reset();
            } else {
               this.processNext();
            }
         }
      } else {
         if (this.blockPos != null) {
            this.startBreaking(this.blockPos);
         }

         for (BlockPos var2 : this.blockPosList) {
            this.startBreaking(var2);
         }

         this.reset();
      }
   }

   public static boolean isEnabledForSlot(int var0) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         NoClip var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getNoClip();
         return var1 != null
            && var1.isEnabled()
            && (var1.mode.matchesOption(BLOCKS3) || var1.mode.matchesOption(BLOCKS_22))
            && Minecraft.getInstance().player != null
            && Minecraft.getInstance().player.getId() == var0;
      } else {
         return false;
      }
   }

   private void flushPackets() {
      if (!this.packetList.isEmpty()) {
         this.enabled4 = true;

         for (Packet var2 : this.packetList) {
            PacketQueue.sendPacket(var2);
         }

         this.enabled4 = false;
         this.packetList.clear();
         this.stopwatch5.reset();
      }
   }

   private void collectBlocks() {
      if (this.blockPosList2.isEmpty()) {
         BlockPos var1 = this.getBlockPos();
         Direction var2 = mc.player.getDirection();

         for (int var3 = 1; var3 <= 2; var3++) {
            BlockPos var4 = var1.relative(var2, var3);

            for (int var5 = 0; var5 < 3; var5++) {
               BlockPos var6 = var4.above(var5);
               if (!mc.level.isEmptyBlock(var6)) {
                  this.blockPosList2.add(var6);
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.stopwatch.reset();
      this.enabled6 = false;
      FlyMotionTracker.reset();
      if (this.mode.matchesOption(BLOCKS5) || this.mode.matchesOption(BLOCKS_24)) {
         ChatUtil.sendChatMessage(this.getWarning());
      }
   }

   private BlockPos getBlockPos() {
      return BlockPos.containing(mc.player.position());
   }

   private void reset() {
      this.enabled7 = false;
      this.blockPos = null;
      this.blockPosList.clear();
      this.restoreSlot();
   }
}
