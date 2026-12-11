package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Pose;

public final class RouteWalker {
   private static final int TEXT_1 = 100;
   private static final Runnable runnable = () -> {};
   private final Minecraft mc;
   private final RaytraceHelper raytraceHelper;
   private final TeleportHelper teleportHelper;
   private RouteWalker.RouteWalkState routeWalkState;
   private RouteWalker.RouteWalkerPhase routeWalkerPhase2;
   private static final String TP_RW_SEYCHAS = "TP RW: сейчас маршрут недоступен";
   private static final String WORLD_ILI_SOSTOYANIE = "мир или состояние игрока изменились";
   private static final String TP_RW_MARSHRUT = "TP RW: маршрут остановлен";
   private static final String TP_RW_AKTIVNOGO = "TP RW: активного маршрута нет";
   private static final String ABOVE_SLEDUYUSCHEY_KOLONKOY = "над следующей колонкой нет твёрдой поверхности";
   private static final String SLEDUYUSCHIY_UCHASTOK_NE = "следующий участок не загрузился или на нём нет поверхности";
   private static final String TSELEVOY_CHANK_NE = "целевой чанк не загрузился";
   private static final String ABOVE_TSELEVOY_KOLONKOY = "над целевой колонкой нет твёрдой поверхности";
   private static final String TP_RW_SUKHOGO = "TP RW: сухого выхода нет, выхожу под водой";

   public void toggle() {
      boolean var1 = this.routeWalkState != null || this.teleportHelper.getEnabled();
      this.stop();
      ChatUtil.sendChatMessage(var1 ? TP_RW_MARSHRUT : TP_RW_AKTIVNOGO);
   }

   private void walkTo(double var1, double var3, double var5, Runnable var7) {
      RouteWalker.RouteWalkState var8 = this.routeWalkState;
      RouteWalker.RouteWalkerPhase var9 = var8.getRouteWalkerPhase();
      boolean var10 = this.teleportHelper.teleport(var1, var3, var5, () -> {
         if (this.routeWalkState == var8) {
            var7.run();
         }
      });
      if (var10) {
         this.routeWalkerPhase2 = var9;
      }
   }

   private boolean canWalk2() {
      return this.mc.player != null
         && this.mc.level != null
         && this.mc.level == this.routeWalkState.getLevel()
         && this.mc.getConnection() != null
         && this.mc.player.isAlive()
         && !this.mc.player.isPassenger()
         && this.mc.player.getPose() == Pose.STANDING
         && !this.isFreeCamActive();
   }

   public void startWalking(int var1, int var2) {
      if (!this.canWalk()) {
         ChatUtil.sendChatMessage(TP_RW_SEYCHAS);
      } else {
         this.stop();
         this.routeWalkState = new RouteWalker.RouteWalkState(this.mc.level, var1, var2);
         ChatUtil.sendChatMessage("" + var1 + var2);
      }
   }

   private void fail(String var1) {
      this.stop();
      ChatUtil.sendChatMessage(var1 + "");
   }

   public void stop() {
      this.routeWalkState = null;
      this.routeWalkerPhase2 = null;
      this.teleportHelper.reset();
   }

   private void tick() {
      if (!this.raytraceHelper.isChunkLoaded(this.routeWalkState.getLevel(), this.routeWalkState.getCount(), this.routeWalkState.getCount2())) {
         if (this.routeWalkState.nextIndex() >= 100) {
            this.fail(TSELEVOY_CHANK_NE);
         }
      } else {
         this.routeWalkState.resetProgress();
         RaytraceHelper.RaytraceHit var1 = this.raytraceHelper.traceColumn(this.routeWalkState.getLevel(), this.routeWalkState.getCount(), this.routeWalkState.getCount2());
         if (var1 == null) {
            this.fail(ABOVE_TSELEVOY_KOLONKOY);
         } else {
            this.routeWalkState.setCount3(var1.y());
            if (var1.underwater()) {
               ChatUtil.sendChatMessage(TP_RW_SUKHOGO);
            }

            this.routeWalkState.setRouteWalkerPhase(RouteWalker.RouteWalkerPhase.ASCEND);
         }
      }
   }

   private void update() {
      if (this.teleportHelper.isReady()) {
         if (!this.teleportHelper.isAtPosition()) {
            this.routeWalkState.setRouteWalkerPhase(RouteWalker.RouteWalkerPhase.ASCEND);
         } else {
            int var1 = this.mc.player.getBlockX();
            int var2 = this.mc.player.getBlockY();
            int var3 = this.mc.player.getBlockZ();
            this.stop();
            ChatUtil.sendChatMessage("" + var1 + var2 + var3);
         }
      }
   }

   private boolean canWalk() {
      return this.mc.player != null
         && this.mc.level != null
         && this.mc.getConnection() != null
         && this.mc.player.isAlive()
         && !this.mc.player.isPassenger()
         && this.mc.player.getPose() == Pose.STANDING
         && !this.isFreeCamActive();
   }

   private void updateRoute() {
      if (this.raytraceHelper.isNearColumn(this.mc.player.getX(), this.mc.player.getZ(), this.routeWalkState.getCount(), this.routeWalkState.getCount2())) {
         this.routeWalkState.setRouteWalkerPhase(RouteWalker.RouteWalkerPhase.WAIT_TARGET_CHUNK);
      } else {
         RaytraceHelper.SurfaceColumnHit var1 = this.raytraceHelper
            .traceSurface(
               this.routeWalkState.getLevel(), this.mc.player, this.mc.player.getX(), this.mc.player.getZ(), this.routeWalkState.getCount(), this.routeWalkState.getCount2()
            );
         if (var1 == null) {
            if (this.routeWalkState.nextIndex() >= 100) {
               this.fail(SLEDUYUSCHIY_UCHASTOK_NE);
            }
         } else {
            this.routeWalkState.resetProgress();
            this.walkTo(var1.x(), var1.surface().y(), var1.z(), runnable);
         }
      }
   }

   private void walkStep() {
      this.walkTo(
         this.raytraceHelper.asDouble(this.routeWalkState.getCount()),
         this.routeWalkState.getCount3(),
         this.raytraceHelper.asDouble(this.routeWalkState.getCount2()),
         () -> this.routeWalkState.setRouteWalkerPhase(RouteWalker.RouteWalkerPhase.FINAL_CONFIRM)
      );
   }

   public void update13() {
      if (this.routeWalkState != null) {
         if (!this.canWalk2()) {
            this.fail(WORLD_ILI_SOSTOYANIE);
         } else if (!this.teleportHelper.getEnabled()) {
            switch (this.routeWalkState.getRouteWalkerPhase()) {
               case ALIGN_SURFACE:
                  this.checkGround();
                  break;
               case MOVE_HORIZONTAL:
                  this.updateRoute();
                  break;
               case WAIT_TARGET_CHUNK:
                  this.tick();
                  break;
               case ASCEND:
                  this.walkStep();
                  break;
               case FINAL_CONFIRM:
                  this.update();
            }
         }
      }
   }

   public RouteWalker(Minecraft var1) {
      this.mc = var1;
      this.raytraceHelper = new RaytraceHelper();
      this.teleportHelper = new TeleportHelper(var1);
   }

   private void checkGround() {
      RaytraceHelper.RaytraceHit var1 = this.raytraceHelper
         .traceColumn(this.routeWalkState.getLevel(), (int)Math.floor(this.mc.player.getX()), (int)Math.floor(this.mc.player.getZ()));
      if (var1 == null) {
         this.fail(ABOVE_SLEDUYUSCHEY_KOLONKOY);
      } else {
         this.walkTo(
            this.mc.player.getX(),
            var1.y(),
            this.mc.player.getZ(),
            () -> this.routeWalkState.setRouteWalkerPhase(RouteWalker.RouteWalkerPhase.MOVE_HORIZONTAL)
         );
      }
   }

   private boolean isFreeCamActive() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
   }

   public void reset() {
      if (this.routeWalkState != null) {
         this.teleportHelper.stop();
         if (this.routeWalkerPhase2 != null) {
            this.routeWalkState.setRouteWalkerPhase(this.routeWalkerPhase2);
         }
      }
   }

   private enum RouteWalkerPhase {
      ALIGN_SURFACE,
      MOVE_HORIZONTAL,
      WAIT_TARGET_CHUNK,
      ASCEND,
      FINAL_CONFIRM;
   }

   private static final class RouteWalkState {
      public final ClientLevel level;
      public final int count;
      public final int count2;
      public RouteWalker.RouteWalkerPhase routeWalkerPhase = RouteWalker.RouteWalkerPhase.ALIGN_SURFACE;
      public int count3;
      public int count4;

      public int getCount() {
         return this.count;
      }

      public RouteWalkState(ClientLevel var1, int var2, int var3) {
         this.level = var1;
         this.count = var2;
         this.count2 = var3;
      }

      public ClientLevel getLevel() {
         return this.level;
      }

      public int nextIndex() {
         return ++this.count4;
      }

      public RouteWalker.RouteWalkerPhase getRouteWalkerPhase() {
         return this.routeWalkerPhase;
      }

      public void resetProgress() {
         this.count4 = 0;
      }

      public int getCount2() {
         return this.count2;
      }

      public int getCount3() {
         return this.count3;
      }

      public void setCount3(int var1) {
         this.count3 = var1;
      }

      public void setRouteWalkerPhase(RouteWalker.RouteWalkerPhase var1) {
         this.routeWalkerPhase = var1;
      }
   }
}
