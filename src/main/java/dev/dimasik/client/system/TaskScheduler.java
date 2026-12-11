package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class TaskScheduler implements MinecraftAccess {
   private static final CopyOnWriteArrayList<TaskScheduler.DelayedTaskEntry> delayedTaskEntryList = new CopyOnWriteArrayList<>();
   private static final TaskScheduler.SchedulerListeners schedulerListeners = new TaskScheduler.SchedulerListeners();
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void scheduleGuiTask(Runnable var0, Runnable var1) {
      schedule(var0, var1, DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue());
   }

   public static void schedule(Runnable var0, int var1) {
      scheduleDelayed(null, var0, null, TaskScheduler.TaskStopMode.STOP, var1);
   }

   private static void tick() {
      if (!delayedTaskEntryList.isEmpty()) {
         if (!canRun()) {
            delayedTaskEntryList.clear();
         } else {
            long var0 = System.nanoTime();
            delayedTaskEntryList.removeIf(var2 -> var2.player != mc.player || var2.level != mc.level || var0 - var2.time >= var2.time2);
         }
      }
   }

   public static void scheduleAfterStop(Runnable var0) {
      schedule(var0, DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue());
   }

   @Generated
   private TaskScheduler() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void onPlayerTick(PlayerTickEvent var0) {
   }

   public static void onRotationRequest(RotationRequest var0) {
   }

   public static void cancelTask(Object var0) {
      delayedTaskEntryList.removeIf(var1 -> var1.object == var0);
   }

   private static boolean scheduleDelayed(Object var0, Runnable var1, Runnable var2, TaskScheduler.TaskStopMode var3, int var4) {
      tick();
      if (canRun() && (var0 == null || !hasTask(var0))) {
         delayedTaskEntryList.add(new TaskScheduler.DelayedTaskEntry(var0, var1, var2, var3, var4));
         return true;
      } else {
         return false;
      }
   }

   public static boolean hasTask(Object var0) {
      tick();
      return delayedTaskEntryList.stream().anyMatch(var1 -> var1.object == var0);
   }

   private static boolean canRun() {
      return mc.player != null
         && mc.level != null
         && mc.gameMode != null
         && mc.player.isAlive()
         && !mc.player.isRemoved()
         && !mc.player.isSpectator()
         && mc.player.containerMenu == mc.player.inventoryMenu
         && mc.player.inventoryMenu.getCarried().isEmpty();
   }

   static {
      DimasikClient.getDimasikClient().getEventBus().registerListener(schedulerListeners);
   }

   public static void schedule(Runnable var0, Runnable var1, int var2) {
      scheduleDelayed(null, var0, var1, TaskScheduler.TaskStopMode.STOP, var2);
   }

   public static boolean scheduleTask(Object var0, Runnable var1, int var2) {
      return scheduleDelayed(var0, var1, null, TaskScheduler.TaskStopMode.STOP, var2);
   }

   public static void schedule(Runnable var0) {
      scheduleDelayed(null, var0, null, TaskScheduler.TaskStopMode.STOP_SPRINT, 1);
   }

   private static class SchedulerListeners {
      public final EventListener<RotationRequest> eventListener = TaskScheduler::onRotationRequest;
      public final EventListener<PlayerTickEvent> eventListener2 = TaskScheduler::onPlayerTick;

      public SchedulerListeners() {
      }
   }

   private static class DelayedTaskEntry {
      public final TickCooldown tickCooldown = new TickCooldown();
      public final Object object;
      public final LocalPlayer player = MinecraftAccess.mc.player;
      public final ClientLevel level = MinecraftAccess.mc.level;
      public final long time = System.nanoTime();
      public final long time2;
      public final Runnable runnable;
      public final Runnable runnable2;
      public final int count;
      public TaskScheduler.TaskSlotState taskSlotState = TaskScheduler.TaskSlotState.ACTIVE;
      public final TaskScheduler.TaskStopMode taskStopMode;
      public static final long TEXT_1 = 3000000000L;
      public static final long TEXT_2 = 40L;
      public static final long TEXT_3 = 50000000L;

      @Generated
      public int getCount() {
         return this.count;
      }

      @Generated
      public void setTaskSlotState(TaskScheduler.TaskSlotState var1) {
         this.taskSlotState = var1;
      }

      @Generated
      public long getTime2() {
         return this.time2;
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      public DelayedTaskEntry(Object var1, Runnable var2, Runnable var3, TaskScheduler.TaskStopMode var4, int var5) {
         this.object = var1;
         this.runnable = var2;
         this.count = Math.max(0, var5);
         this.time2 = Math.max(TEXT_1, (this.count + TEXT_2) * TEXT_3);
         this.taskStopMode = var4;
         this.runnable2 = var3;
      }

      @Generated
      public LocalPlayer getPlayer() {
         return this.player;
      }

      @Generated
      public TaskScheduler.TaskStopMode getTaskStopMode() {
         return this.taskStopMode;
      }

      @Generated
      public Runnable getRunnable2() {
         return this.runnable2;
      }

      @Generated
      public Runnable getRunnable() {
         return this.runnable;
      }

      @Generated
      public Object getObject() {
         return this.object;
      }

      @Generated
      public TickCooldown getTickCooldown() {
         return this.tickCooldown;
      }

      @Generated
      public TaskScheduler.TaskSlotState getTaskSlotState() {
         return this.taskSlotState;
      }

      @Generated
      public ClientLevel getLevel() {
         return this.level;
      }
   }

   private enum TaskSlotState {
      ACTIVE,
      WAIT;
   }

   private enum TaskStopMode {
      STOP_SPRINT,
      STOP;
   }
}
