package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class WardenTimer implements MinecraftAccess {
   private static final Pattern pattern = Pattern.compile(WardenTimer.D_2_D);
   private final List<BlockPos> blockPosList = new ArrayList<>();
   private final List<WardenTimer.WardenTimerEntry> wardenTimerEntryList = new ArrayList<>();
   private int count2;
   private static final int count3 = Integer.MIN_VALUE;
   private static final int count4 = Integer.MIN_VALUE;
   private static final long TEXT_4 = -1L;
   private static final long TEXT_5 = -1L;
   private static final long TEXT_6 = -1L;
   private static final long TEXT_7 = 60L;
   private static final long TEXT_8 = 1000L;
   private static final String D_2_D = "(\\d{2}):(\\d{2})";

   public List<BlockPos> getBlockPosList() {
      return this.blockPosList;
   }

   private void scan() {
      if (LevelSearchUtil.isOverworld(mc.level)) {
         for (Entity var2 : mc.level.entitiesForRendering()) {
            if (var2 instanceof ArmorStand var3) {
               long var4 = parseTimer(var3);
               if (var4 >= 0L) {
                  BlockPos var6 = this.findTrackedPos(var3.blockPosition());
                  if (var6 != null) {
                     WardenTimer.WardenTimerEntry var7 = this.findEntry(var6);
                     if (var7 != null) {
                        var7.updateTime(var4);
                     } else {
                        this.wardenTimerEntryList.add(new WardenTimer.WardenTimerEntry(var6, var4));
                     }
                  }
               }
            }
         }

         this.wardenTimerEntryList.removeIf(var0 -> var0.getRemainingTime() <= 0L);
      }
   }

   public WardenTimer() {
      this.count2 = count3;
   }

   private static long parseTimer(ArmorStand var0) {
      String var1 = var0.getCustomName() == null ? "" : var0.getCustomName().getString();
      Matcher var2 = pattern.matcher(var1);
      return !var2.find() ? TEXT_6 : (Integer.parseInt(var2.group(1)) * TEXT_7 + Integer.parseInt(var2.group(2))) * TEXT_8;
   }

   private void scan2() {
      this.blockPosList.clear();
      if (LevelSearchUtil.isOverworld(mc.level)) {
         short var1 = -130;
         byte var2 = -121;
         short var3 = -130;
         byte var4 = -121;

         for (int var5 = var1; var5 <= var2; var5++) {
            for (int var6 = var3; var6 <= var4; var6++) {
               if (mc.level.hasChunk(var5, var6)) {
                  LevelChunk var7 = (LevelChunk)mc.level.getChunk(var5, var6, ChunkStatus.FULL, false);
                  if (var7 != null) {
                     for (BlockEntity var9 : var7.getBlockEntities().values()) {
                        BlockPos var10 = var9.getBlockPos();
                        if (LevelSearchUtil.isInRegion(var10)) {
                           BlockEntityType var11 = var9.getType();
                           if (var11 == BlockEntityTypes.CHEST || var11 == BlockEntityTypes.TRAPPED_CHEST) {
                              this.blockPosList.add(var10.immutable());
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void tick() {
      if (mc.player == null || mc.level == null) {
         this.blockPosList.clear();
         this.wardenTimerEntryList.clear();
         this.count2 = count4;
      } else if (mc.player.tickCount != this.count2) {
         this.count2 = mc.player.tickCount;
         this.scan2();
         this.scan();
      }
   }

   public WardenTimer.WardenTimerEntry findEntry(BlockPos var1) {
      int var2 = ServerNumberParser.parseServerNumber();

      for (WardenTimer.WardenTimerEntry var4 : this.wardenTimerEntryList) {
         if (var4.blockPos.equals(var1) && var4.count == var2) {
            return var4;
         }
      }

      return null;
   }

   private BlockPos findTrackedPos(BlockPos var1) {
      for (BlockPos var3 : this.blockPosList) {
         if (var1.getX() == var3.getX() && var1.getZ() == var3.getZ()) {
            return var3;
         }
      }

      return null;
   }

   public long getTimerFor(BlockPos var1) {
      if (var1 != null && mc.level != null) {
         for (Entity var3 : mc.level.entitiesForRendering()) {
            if (var3 instanceof ArmorStand var4 && var4.blockPosition().getX() == var1.getX() && var4.blockPosition().getZ() == var1.getZ()) {
               long var5 = parseTimer(var4);
               if (var5 >= 0L) {
                  return var5;
               }
            }
         }

         WardenTimer.WardenTimerEntry var7 = this.findEntry(var1);
         return var7 == null ? TEXT_5 : var7.getRemainingTime();
      } else {
         return TEXT_4;
      }
   }

   public static final class WardenTimerEntry {
      public final BlockPos blockPos;
      public long time;
      public long time2;
      public int count;
      public static final long TEXT_1 = 1000L;
      public static final long TEXT_2 = 1000L;
      public static final long TEXT_3 = 5L;

      public void updateTime(long var1) {
         if (Math.abs(var1 / TEXT_1 - this.getRemainingTime() / TEXT_2) > TEXT_3) {
            this.time = var1;
            this.time2 = System.currentTimeMillis();
            this.count = ServerNumberParser.parseServerNumber();
         }
      }

      public long getRemainingTime() {
         return Math.max(0L, this.time - (System.currentTimeMillis() - this.time2));
      }

      public WardenTimerEntry(BlockPos var1, long var2) {
         this.blockPos = var1.immutable();
         this.time = var2;
         this.time2 = System.currentTimeMillis();
         this.count = ServerNumberParser.parseServerNumber();
      }
   }
}
