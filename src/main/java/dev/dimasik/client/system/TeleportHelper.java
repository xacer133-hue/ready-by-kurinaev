package dev.dimasik.client.system;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class TeleportHelper {
   private static final long TEXT_1 = 200000000L;
   private static final long TEXT_2 = 10L;
   private static final double TEXT_3 = 0.001;
   private final Minecraft mc;
   private boolean enabled;
   private boolean enabled2;
   private long time;
   private int count;
   private Vec3 position;
   private Runnable runnable;
   private static final double TEXT_4 = 0.5;
   private static final double TEXT_5 = 0.5;
   private static final long TEXT_6 = 10L;
   private static final long TEXT_7 = 200000000L;
   private static final double TEXT_8 = 0.001;
   private static final double TEXT_9 = 0.001;
   private static final double TEXT_10 = 0.001;

   public boolean isReady() {
      return !this.enabled2 || System.nanoTime() - this.time >= TEXT_7;
   }

   private void onTick(int var1) {
      if (this.enabled && var1 == this.count) {
         this.enabled = false;
         Runnable var2 = this.runnable;
         this.runnable = null;
         if (this.isAtPosition() && var2 != null) {
            var2.run();
         }
      }
   }

   public boolean teleport(double var1, double var3, double var5, Runnable var7) {
      if (this.mc.player != null && !this.enabled && this.isReady()) {
         double var8 = Math.floor(var1) + TEXT_4;
         double var10 = Math.floor(var5) + TEXT_5;
         this.position = new Vec3(var8, var3, var10);
         this.runnable = var7;
         this.enabled = true;
         int var12 = ++this.count;
         this.mc.player.setPos(var8, var3, var10);
         this.enabled2 = true;
         this.time = System.nanoTime();
         CompletableFuture.delayedExecutor(TEXT_6, TimeUnit.MILLISECONDS).execute(() -> this.mc.execute(() -> this.onTick(var12)));
         return true;
      } else {
         return false;
      }
   }

   public boolean isAtPosition() {
      return this.mc.player != null && this.position != null
         ? Math.abs(this.mc.player.getX() - this.position.x) <= TEXT_8
            && Math.abs(this.mc.player.getY() - this.position.y) <= TEXT_9
            && Math.abs(this.mc.player.getZ() - this.position.z) <= TEXT_10
         : false;
   }

   public void reset() {
      this.stop();
      this.position = null;
      this.enabled2 = false;
      this.time = 0L;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public TeleportHelper(Minecraft var1) {
      this.mc = var1;
   }

   public void stop() {
      this.enabled = false;
      this.runnable = null;
      this.count++;
   }
}
