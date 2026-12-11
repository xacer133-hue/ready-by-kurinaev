package dev.dimasik.client.system;

import java.util.Arrays;
import net.minecraft.world.entity.Entity;

public final class TickTimeTracker extends ClientListener implements MinecraftAccess {
   private static final int TEXT_1 = 120;
   private static final TickTimeTracker tickTimeTracker = new TickTimeTracker();
   private final float[] values = new float[120];
   private int count;
   private int count2;
   private long time;
   private long time2;
   private float value;
   private int count3;
   private int count4;
   private int count5;
   private int count6;
   private long time3;
   private final EventListener<Render2DEvent> eventListener = new EventListener<Render2DEvent>() {
      @Override
      public int getDefaultPitch() {
         return 10000;
      }

      public void onAimTarget(Render2DEvent var1) {
         TickTimeTracker.this.time2 = System.nanoTime();
         TickTimeTracker.this.recordTick();
         TickTimeTracker.this.update();
      }
   };
   private final EventListener<Render2DEvent> eventListener2 = new EventListener<Render2DEvent>() {
      public static final float NANOS_PER_MILLI = 1000000.0F;

      @Override
      public int getDefaultPitch() {
         return -10000;
      }

      public void onAimTarget(Render2DEvent var1) {
         if (TickTimeTracker.this.time2 != 0L) {
            TickTimeTracker.this.value = (float)(System.nanoTime() - TickTimeTracker.this.time2) / NANOS_PER_MILLI;
         }
      }
   };
   private final EventListener<PacketReceiveEvent> eventListener3 = var1 -> this.count3++;
   private final EventListener<PacketSendEvent> eventListener4 = var1 -> this.count4++;
   private static final float TEXT_2 = 250.0F;
   private static final float TEXT_3 = 1000000.0F;
   private static final long TEXT_4 = 1000L;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 1000.0F;
   private static final long TEXT_7 = 1048576L;
   private static final long TEXT_8 = 1048576L;

   public int getFps() {
      return mc == null ? 0 : mc.getFps();
   }

   public static TickTimeTracker getTickTimeTracker() {
      return tickTimeTracker;
   }

   private void recordTick() {
      long var1 = System.nanoTime();
      if (this.time != 0L) {
         float var3 = Math.min(TEXT_2, (float)(var1 - this.time) / TEXT_3);
         this.values[this.count] = var3;
         this.count = (this.count + 1) % 120;
         this.count2 = Math.min(120, this.count2 + 1);
      }

      this.time = var1;
   }

   public float[] getSamples() {
      float[] var1 = new float[this.count2];
      int var2 = (this.count - this.count2 + 120) % 120;

      for (int var3 = 0; var3 < this.count2; var3++) {
         var1[var3] = this.values[(var2 + var3) % 120];
      }

      return var1;
   }

   public int getPing() {
      return mc != null && mc.player != null ? SystemInfo.getPing(mc.player) : 0;
   }

   public float getTps() {
      if (this.count2 == 0) {
         return 0.0F;
      }

      float[] var1 = this.getSamples();
      Arrays.sort(var1);
      int var2 = Math.max(0, var1.length - 1 - Math.max(1, var1.length / 100));
      float var3 = Math.max(TEXT_5, var1[var2]);
      return TEXT_6 / var3;
   }

   public long getMaxHeap() {
      return Runtime.getRuntime().maxMemory() / TEXT_8;
   }

   public long getUsedMemory() {
      Runtime var1 = Runtime.getRuntime();
      return (var1.totalMemory() - var1.freeMemory()) / TEXT_7;
   }

   public int countEntities() {
      if (mc != null && mc.level != null) {
         int var1 = 0;

         for (Entity var3 : mc.level.entitiesForRendering()) {
            var1++;
         }

         return var1;
      } else {
         return 0;
      }
   }

   public int getCount6() {
      return this.count6;
   }

   private TickTimeTracker() {
   }

   private void update() {
      long var1 = System.currentTimeMillis();
      if (this.time3 == 0L) {
         this.time3 = var1;
      }

      if (var1 - this.time3 >= TEXT_4) {
         this.count5 = this.count3;
         this.count6 = this.count4;
         this.count3 = 0;
         this.count4 = 0;
         this.time3 = var1;
      }
   }

   public float getAverage() {
      if (this.count2 == 0) {
         return 0.0F;
      }

      float var1 = 0.0F;

      for (int var2 = 0; var2 < this.count2; var2++) {
         var1 += this.values[var2];
      }

      return var1 / this.count2;
   }

   public float getValue() {
      return this.value;
   }

   public int getCount5() {
      return this.count5;
   }
}
