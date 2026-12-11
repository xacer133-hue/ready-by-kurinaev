package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.inventory.ContainerInput;

public class NamedTaskScheduler implements MinecraftAccess {
   private final CopyOnWriteArrayList<NamedTaskScheduler.NamedTask> namedTaskList = new CopyOnWriteArrayList<>();
   private static final CopyOnWriteArrayList<NamedTaskScheduler.ScheduledTaskEntry> scheduledTaskEntryList = new CopyOnWriteArrayList<>();
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<RotationRequest> eventListener2 = this::schedule;

   public void addNamedTask(String var1, int var2, Runnable... var3) {
      for (NamedTaskScheduler.NamedTask var5 : this.namedTaskList) {
         if (var5.getText().equals(var1)) {
            return;
         }
      }

      NamedTaskScheduler.NamedTask var6 = new NamedTaskScheduler.NamedTask(
         var1, var3, null, NamedTaskScheduler.SchedulerProfile.LEGIT
      );
      var6.setCount3(var2);
      this.namedTaskList.add(var6);
   }

   public void onTick(PlayerTickEvent var1) {
      if (!this.canRun()) {
         this.namedTaskList.clear();
      } else {
         for (NamedTaskScheduler.NamedTask var3 : this.namedTaskList) {
            if (var3.getSchedulerProfile().equals(NamedTaskScheduler.SchedulerProfile.LEGIT)) {
               this.runTask3(var3);
            } else if (var3.getSchedulerProfile().equals(NamedTaskScheduler.SchedulerProfile.MATRIX)) {
               this.runTask(var3);
            } else if (var3.getSchedulerProfile().equals(NamedTaskScheduler.SchedulerProfile.RAGE)) {
               this.runTask2(var3);
            }
         }
      }
   }

   public int getNextSlot() {
      return mc.player.getInventory().selected + 1 > 8 ? mc.player.getInventory().selected - 1 : mc.player.getInventory().selected + 1;
   }

   public void scheduleTask(String var1, int var2, Runnable... var3) {
      for (NamedTaskScheduler.NamedTask var5 : this.namedTaskList) {
         if (var5.getText().equals(var1)) {
            return;
         }
      }

      NamedTaskScheduler.NamedTask var6 = new NamedTaskScheduler.NamedTask(var1, var3, null, NamedTaskScheduler.SchedulerProfile.RAGE);
      var6.setCount3(var2);
      this.namedTaskList.add(var6);
   }

   private boolean canRun() {
      return mc.player != null && mc.level != null && mc.player.isAlive();
   }

   @Generated
   public static CopyOnWriteArrayList<NamedTaskScheduler.ScheduledTaskEntry> getScheduledTaskEntryList() {
      return scheduledTaskEntryList;
   }

   public void schedule(RotationRequest var1) {
      boolean var2 = true;
      boolean var3 = true;

      for (NamedTaskScheduler.NamedTask var5 : this.namedTaskList) {
         if (var5.getSchedulerProfile().equals(NamedTaskScheduler.SchedulerProfile.LEGIT)) {
            var2 = false;
            var3 = false;
            break;
         }

         if (var5.getSchedulerProfile().equals(NamedTaskScheduler.SchedulerProfile.MATRIX)) {
            var3 = false;
         }
      }

      if (!var2) {
         var1.setEnabled8(false);
         var1.setEnabled2(false);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
         var1.setEnabled5(false);
         var1.setEnabled6(false);
         var1.setValue(KeyboardInput.calculateImpulse(var1.getEnabled8(), var1.getEnabled2()));
         var1.setValue2(KeyboardInput.calculateImpulse(var1.getEnabled3(), var1.getEnabled4()));
      }

      if (!var3) {
         var1.setEnabled7(false);
      }
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   public NamedTaskScheduler() {
      DimasikClient.getDimasikClient().getEventBus().registerListener(this);
   }

   private void runTask3(NamedTaskScheduler.NamedTask var1) {
      if (!RotationUtil.hasMovementInput()) {
         if (var1.getRunnables().length > 1) {
            if (var1.getScheduledTaskPhase() == NamedTaskScheduler.ScheduledTaskPhase.START && var1.getTickCooldown2().hasElapsed(var1.getCount3())) {
               var1.getRunnables()[var1.getCount4()].run();
               var1.getTickCooldown2().reset();
               var1.getTickCooldown3().reset();
               var1.setCount4(var1.getCount4() + 1);
               if (var1.getCount4() >= var1.getRunnables().length) {
                  var1.setScheduledTaskPhase(NamedTaskScheduler.ScheduledTaskPhase.END);
               }
            }
         } else if (var1.getScheduledTaskPhase() == NamedTaskScheduler.ScheduledTaskPhase.START) {
            var1.getRunnables()[var1.getCount4()].run();
            var1.setScheduledTaskPhase(NamedTaskScheduler.ScheduledTaskPhase.END);
            var1.getTickCooldown3().reset();
         }

         if (var1.getScheduledTaskPhase() == NamedTaskScheduler.ScheduledTaskPhase.END
            && var1.getTickCooldown3().hasElapsed(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue())) {
            if (var1.getRunnable() != null) {
               var1.getRunnable().run();
            }

            this.namedTaskList.remove(var1);
         }
      }
   }

   @Generated
   public CopyOnWriteArrayList<NamedTaskScheduler.NamedTask> getNamedTaskList() {
      return this.namedTaskList;
   }

   private void runTask2(NamedTaskScheduler.NamedTask var1) {
      if (var1.getRunnables().length > 1) {
         if (var1.getTickCooldown2().hasElapsed(var1.getCount3())) {
            var1.getRunnables()[var1.getCount4()].run();
            var1.setCount4(var1.getCount4() + 1);
            var1.getTickCooldown2().reset();
         }
      } else {
         var1.getRunnables()[var1.getCount4()].run();
         this.namedTaskList.remove(var1);
      }

      if (var1.getCount4() >= var1.getRunnables().length) {
         this.namedTaskList.remove(var1);
      }
   }

   @Generated
   public EventListener<RotationRequest> getEventListener2() {
      return this.eventListener2;
   }

   private void runTask(NamedTaskScheduler.NamedTask var1) {
      if (!RotationUtil.getEnabled()) {
         if (var1.getRunnables().length > 1) {
            if (var1.getTickCooldown2().hasElapsed(var1.getCount3())) {
               var1.getRunnables()[var1.getCount4()].run();
               var1.setCount4(var1.getCount4() + 1);
               var1.getTickCooldown2().reset();
            }
         } else {
            var1.getRunnables()[var1.getCount4()].run();
            this.namedTaskList.remove(var1);
         }

         if (var1.getCount4() >= var1.getRunnables().length) {
            this.namedTaskList.remove(var1);
         }
      }
   }

   public void schedule(String var1, Runnable var2) {
      this.addTask(var1, var2, null);
   }

   public void addTask(String var1, int var2, Runnable var3, Runnable... var4) {
      for (NamedTaskScheduler.NamedTask var6 : this.namedTaskList) {
         if (var6.getText().equals(var1)) {
            return;
         }
      }

      NamedTaskScheduler.NamedTask var7 = new NamedTaskScheduler.NamedTask(
         var1, var4, var3, NamedTaskScheduler.SchedulerProfile.LEGIT
      );
      var7.setCount3(var2);
      this.namedTaskList.add(var7);
   }

   public void swapOffhand() {
      PacketQueue.sendPacket2(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
   }

   public void sendCloseContainer() {
      if (mc.gui.screen() == null) {
         mc.player.connection.send(new ServerboundContainerClosePacket(0));
      }
   }

   public void addTask(String var1, int var2, Runnable... var3) {
      for (NamedTaskScheduler.NamedTask var5 : this.namedTaskList) {
         if (var5.getText().equals(var1)) {
            return;
         }
      }

      NamedTaskScheduler.NamedTask var6 = new NamedTaskScheduler.NamedTask(
         var1, var3, null, NamedTaskScheduler.SchedulerProfile.MATRIX
      );
      var6.setCount3(var2);
      this.namedTaskList.add(var6);
   }

   public void addTask(String var1, Runnable var2, Runnable var3) {
      for (NamedTaskScheduler.NamedTask var5 : this.namedTaskList) {
         if (var5.getText().equals(var1)) {
            return;
         }
      }

      this.namedTaskList.add(new NamedTaskScheduler.NamedTask(var1, var2, var3, NamedTaskScheduler.SchedulerProfile.LEGIT));
   }

   public void addTask(String var1, Runnable var2) {
      for (NamedTaskScheduler.NamedTask var4 : this.namedTaskList) {
         if (var4.getText().equals(var1)) {
            return;
         }
      }

      this.namedTaskList.add(new NamedTaskScheduler.NamedTask(var1, var2, null, NamedTaskScheduler.SchedulerProfile.MATRIX));
   }

   public void queueTask(int var1, int var2) {
      boolean var3 = false;

      for (NamedTaskScheduler.ScheduledTaskEntry var5 : getScheduledTaskEntryList()) {
         if (var5.getCount() == var1 && var5.getCount2() == var2) {
            var3 = true;
            break;
         }
      }

      if (!var3) {
         int var6 = var1;
         if (var6 < 9) {
            var6 += 36;
         } else if (var6 == 40) {
            var6 = 45;
         }

         NamedTaskScheduler.ScheduledTaskEntry var7 = new NamedTaskScheduler.ScheduledTaskEntry(var6, var2);
         var7.getTickCooldown().reset();
         getScheduledTaskEntryList().add(var7);
      }

      mc.gameMode.handleContainerInput(0, var2, var1, ContainerInput.SWAP, mc.player);
   }

   public enum ScheduledTaskPhase {
      START,
      END;
   }

   public static class ScheduledTaskEntry {
      public final int count;
      public final int count2;
      public final TickCooldown tickCooldown = new TickCooldown();

      @Generated
      public TickCooldown getTickCooldown() {
         return this.tickCooldown;
      }

      @Generated
      public int getCount() {
         return this.count;
      }

      @Generated
      public int getCount2() {
         return this.count2;
      }

      @Generated
      public ScheduledTaskEntry(int var1, int var2) {
         this.count = var1;
         this.count2 = var2;
      }
   }

   public static class NamedTask {
      public final String text;
      public final Runnable[] runnables;
      public final Runnable runnable;
      public final NamedTaskScheduler.SchedulerProfile schedulerProfile;
      public NamedTaskScheduler.ScheduledTaskPhase scheduledTaskPhase = NamedTaskScheduler.ScheduledTaskPhase.START;
      public int count3;
      public int count4 = 0;
      public final TickCooldown tickCooldown2 = new TickCooldown();
      public final TickCooldown tickCooldown3 = new TickCooldown();

      @Generated
      public void setCount4(int var1) {
         this.count4 = var1;
      }

      @Generated
      public NamedTaskScheduler.ScheduledTaskPhase getScheduledTaskPhase() {
         return this.scheduledTaskPhase;
      }

      @Generated
      public void setScheduledTaskPhase(NamedTaskScheduler.ScheduledTaskPhase var1) {
         this.scheduledTaskPhase = var1;
      }

      @Generated
      public TickCooldown getTickCooldown3() {
         return this.tickCooldown3;
      }

      @Generated
      public Runnable[] getRunnables() {
         return this.runnables;
      }

      @Generated
      public NamedTaskScheduler.SchedulerProfile getSchedulerProfile() {
         return this.schedulerProfile;
      }

      @Generated
      public int getCount3() {
         return this.count3;
      }

      @Generated
      public TickCooldown getTickCooldown2() {
         return this.tickCooldown2;
      }

      @Generated
      public void setCount3(int var1) {
         this.count3 = var1;
      }

      public NamedTask(String var1, Runnable[] var2, Runnable var3, NamedTaskScheduler.SchedulerProfile var4) {
         this.text = var1;
         this.runnables = var2;
         this.runnable = var3;
         this.schedulerProfile = var4;
      }

      @Generated
      public int getCount4() {
         return this.count4;
      }

      public NamedTask(String var1, Runnable var2, Runnable var3, NamedTaskScheduler.SchedulerProfile var4) {
         this.text = var1;
         this.runnables = new Runnable[]{var2};
         this.runnable = var3;
         this.schedulerProfile = var4;
      }

      @Generated
      public Runnable getRunnable() {
         return this.runnable;
      }

      @Generated
      public String getText() {
         return this.text;
      }
   }

   public enum SchedulerProfile {
      LEGIT,
      MATRIX,
      RAGE;
   }
}
