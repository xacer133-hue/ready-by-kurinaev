package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.AimRaycaster;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.ProjectileSimulator;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.Rotation;
import dev.dimasik.client.system.PacketSendEvent;
import dev.dimasik.client.system.MotionPredictor;
import dev.dimasik.client.system.PlayerBoxTracker;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.mixin.FireworkRocketEntityMixin_2;
import java.util.HashMap;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;
import org.joml.Vector4i;

public final class Aimbot extends Module {
   private final MotionPredictor motionPredictor = new MotionPredictor();
   private final ProjectileSimulator projectileSimulator = new ProjectileSimulator();
   private final Aimbot.AimbotRotation aimbotRotation = new Aimbot.AimbotRotation();
   private ProjectileSimulator.ProjectileSimRequest projectileSimRequest;
   private Aimbot.AimbotShotContext aimbotShotContext;
   private ClientLevel level;
   private Player player;
   private int count = -1;
   private int count2 = -1;
   private boolean enabled3;
   private Player player2;
   private final EventListener<PlayerTickEvent> eventListener = this::onPlayerTick;
   private final EventListener<PacketSendEvent> eventListener2 = this::onPacketSend;
   private final EventListener<AimTargetEvent> eventListener3 = new EventListener<AimTargetEvent>() {
      @Override
      public int getDefaultPitch() {
         return -120;
      }

      public void onAimTarget(AimTargetEvent var1) {
         Aimbot.this.handleAimEvent(var1);
      }
   };
   private final EventListener<AimTargetEvent.AimTargetUpdateEvent> eventListener4 = new EventListener<AimTargetEvent.AimTargetUpdateEvent>(
      
   ) {
      public void onAimTarget(AimTargetEvent.AimTargetUpdateEvent var1) {
         if (Aimbot.this.enabled3) {
            Aimbot.this.finishShot();
         }
      }

      @Override
      public int getDefaultPitch() {
         return 100;
      }
   };
   private final EventListener<Render2DEvent> eventListener5 = this::render;
   private static final String AIMBOT = "Aimbot";
   private static final String AVTOMATICHESKI_NAVODITSYA_ENTITI = "Автоматически наводится на энтити при спуске стрелы";
   private static final double TEXT_19 = -0.1;
   private static final double TEXT_22 = -0.1;
   private static final double TEXT_32 = 0.1;
   private static final double TEXT_42 = 0.3;
   private static final double TEXT_5 = 256.0;
   private static final double TEXT_6 = 0.91F;
   private static final double TEXT_7 = 0.98F;
   private static final double TEXT_8 = 50.0;
   private static final double TEXT_9 = 6.0;
   private static final double TEXT_10 = 4.0;
   private static final double TEXT_11 = 1024.0;
   private static final double TEXT_12 = 1024.0;
   private static final float TEXT_13 = 0.1F;
   private static final float TEXT_14 = 3.0F;
   private static final float TEXT_15 = 16.0F;
   private static final float TEXT_16 = 16.0F;
   private static final float TEXT_17 = 32.0F;
   private static final float TEXT_18 = 32.0F;
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_WORLD_CUBE = "textures/world/cube.png";

   private Player findClosestTarget(Player var1) {
      if (this.isValidTarget(var1)) {
         return var1;
      }

      Player var2 = null;
      double var3 = TEXT_11;

      for (Player var6 : mc.level.players()) {
         if (this.isValidTarget(var6)) {
            double var7 = mc.player.distanceToSqr(var6);
            if (var7 < var3 || var7 == var3 && (var2 == null || var6.getId() < var2.getId())) {
               var2 = var6;
               var3 = var7;
            }
         }
      }

      if (var2 != var1) {
         this.motionPredictor.reset();
      }

      return var2;
   }

   private void render(Render2DEvent var1) {
      if (!this.isAirStuck() && this.projectileSimRequest != null && this.player2 != null && (this.isUsingBow() || this.aimbotShotContext != null)) {
         Vector2f var2 = WorldToScreen.toScreen(this.projectileSimRequest.targetPosition());
         if (var2 != null) {
            RenderContext.drawTextureRegion(
               var2.x - TEXT_15,
               var2.y - TEXT_16,
               TEXT_17,
               TEXT_18,
               0.0F,
               new Vector4i(
                  ThemeManager.getThemeColor2(ThemeColor.MAIN),
                  ThemeManager.getThemeColor2(ThemeColor.MAIN),
                  ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO),
                  ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO)
               ),
               Identifier.fromNamespaceAndPath(DIMASIK, TEXTURES_WORLD_CUBE)
            );
         }
      }
   }

   private double getPing() {
      if (mc.getConnection() == null) {
         return 0.0;
      }

      PlayerInfo var1 = mc.getConnection().getPlayerInfo(mc.player.getUUID());
      return var1 == null ? 0.0 : Math.clamp(var1.getLatency() / TEXT_8, 0.0, TEXT_9);
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (!var1.getEnabled()) {
         if (var1.getPacket() instanceof ServerboundPlayerActionPacket || var1.getPacket() instanceof ServerboundSetCarriedItemPacket) {
            this.reset38();
            if (this.aimbotShotContext != null && var1.getPacket() instanceof ServerboundSetCarriedItemPacket) {
               this.finishShot();
            }

            if (var1.getPacket() instanceof ServerboundPlayerActionPacket var2
               && var2.getAction() == Action.RELEASE_USE_ITEM
               && this.isUsingBow()
               && !this.isAirStuck()
               && this.aimbotShotContext == null) {
               this.player2 = this.findClosestTarget(this.player2);
               int var4 = mc.player.getTicksUsingItem();
               if (this.tryProjectile(this.player2, getArrowVelocity(var4), mc.player.getEyePosition().add(0.0, TEXT_22, 0.0), mc.player.onGround())) {
                  this.aimbotShotContext = new Aimbot.AimbotShotContext(
                     var2,
                     mc.level,
                     mc.player,
                     mc.player.getUsedItemHand(),
                     var4,
                     mc.player.tickCount,
                     mc.player.getYRot(),
                     mc.player.getXRot()
                  );
                  this.enabled3 = false;
                  var1.setEnabled(true);
                  this.aimbotRotation.applyProjectileRequest(this.projectileSimRequest);
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.aimbotRotation, 2, 45);
               }
            }
         }
      }
   }

   private boolean isAirStuck() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled();
   }

   private void finishShot() {
      Aimbot.AimbotShotContext var1 = this.aimbotShotContext;
      boolean var2 = this.hasValidShotContext();
      this.aimbotShotContext = null;
      this.enabled3 = false;

      try {
         if (var2) {
            this.count2 = mc.player.tickCount;
            PacketQueue.sendPacket2(var1.packet());
         }
      } finally {
         this.applyAimbotRotation();
      }
   }

   public boolean canAim() {
      return this.isEnabled()
         && mc.player != null
         && this.level == mc.level
         && this.player == mc.player
         && (this.aimbotShotContext != null || this.count2 == mc.player.tickCount);
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      this.reset38();
      if (mc.player != null && mc.level != null) {
         this.count = mc.player.tickCount;
         if (this.aimbotShotContext == null) {
            if (!this.isAirStuck() && this.isUsingBow()) {
               this.player2 = this.findClosestTarget(this.player2);
               this.tryProjectile(
                  this.player2, getArrowVelocity(mc.player.getTicksUsingItem()), mc.player.getEyePosition().add(0.0, TEXT_19, 0.0), mc.player.onGround()
               );
            } else {
               this.reset();
            }
         } else {
            if (this.isAirStuck() || mc.player.tickCount - this.aimbotShotContext.tick() > 2) {
               this.finishShot();
            }
         }
      }
   }

   @Generated
   public Player getPlayer2() {
      return this.player2;
   }

   private boolean tryProjectile(Player var1, double var2, Vec3 var4, boolean var5) {
      this.projectileSimRequest = null;
      if (this.isValidTarget(var1) && !(var2 < TEXT_42)) {
         Vec3 var6 = var1.getPositionCodec().getBase();
         if (var6.distanceToSqr(var1.position()) > TEXT_5) {
            var6 = var1.position();
         }

         float var7 = var1.getInterpolation().yRot();
         float var8 = var1.getInterpolation().xRot();
         MotionPredictor.MotionState var9 = this.motionPredictor.update(var1.getId(), mc.player.tickCount, var6, var1.getKnownMovement(), var7, var8);
         double var10 = this.getPing() + var9.age();
         AABB var12 = var1.getBoundingBox().move(var9.position().subtract(var1.position()));
         MobEffectInstance var13 = var1.getEffect(MobEffects.LEVITATION);
         AimRaycaster.AimMovementState var14 = new AimRaycaster.AimMovementState(
            var1.onGround(),
            var1.isFallFlying(),
            var1.getAbilities().flying,
            var1.isInWater() || var1.isInLava(),
            var1.onClimbable(),
            var1.hasEffect(MobEffects.SLOW_FALLING),
            var13 == null ? -1 : var13.getAmplifier(),
            this.isElytraFlying(var1),
            var1.isNoGravity() ? 0.0 : var1.getGravity(),
            TEXT_6,
            TEXT_7,
            var1.maxUpStep(),
            var7,
            var8
         );
         List var15 = AimRaycaster.collectPositions(
            var12,
            var9,
            var14,
            64 + (int)Math.ceil(var10) + 1,
            (var1x, var2x) -> Entity.collideBoundingBox(var1, var2x, var1x, mc.level, List.of()),
            PlayerBoxTracker::isBoxBlocked
         );
         Vec3 var16 = mc.player.getKnownMovement();
         Vec3 var17 = new Vec3(var16.x, var5 ? 0.0 : var16.y, var16.z);
         final HashMap<BlockPos, Boolean> var18 = new HashMap<>();
         ProjectileSimulator.ProjectileCollisionPredicate var19 = new ProjectileSimulator.ProjectileCollisionPredicate() {
            @Override
            public double getRayDistance(Vec3 var1, Vec3 var2x) {
               BlockHitResult var3 = MinecraftAccess.mc
                  .level
                  .clipIncludingBorder(new ClipContext(var1, var2x, Block.COLLIDER, Fluid.NONE, MinecraftAccess.mc.player));
               return var3.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var1.distanceTo(var3.getLocation());
            }

            @Override
            public boolean isWaterAt(Vec3 var1) {
               BlockPos var2x = BlockPos.containing(var1);
               return var18.computeIfAbsent(var2x, var0 -> MinecraftAccess.mc.level.getFluidState(var0).is(FluidTags.WATER));
            }
         };
         this.projectileSimRequest = this.projectileSimulator.simulate(var4, var17, var2, var3 -> AimRaycaster.interpolateBox(var15, var10 + var3), var19);
         return this.projectileSimRequest != null;
      } else {
         return false;
      }
   }

   private void handleAimEvent(AimTargetEvent var1) {
      if (this.aimbotShotContext != null && !var1.getEnabled()) {
         if (!this.hasValidShotContext()) {
            this.aimbotShotContext = null;
            this.enabled3 = false;
            this.applyAimbotRotation();
         } else {
            this.enabled3 = true;
            var1.setValue(this.aimbotShotContext.originalYaw());
            var1.setValue2(this.aimbotShotContext.originalPitch());
            if (!this.isAirStuck() && mc.player.getItemInHand(this.aimbotShotContext.hand()).is(Items.BOW)) {
               int var2 = Math.max(0, mc.player.tickCount - this.aimbotShotContext.tick());
               Vec3 var3 = var1.getPosition().add(0.0, mc.player.getEyeHeight() - TEXT_32, 0.0);
               if (this.tryProjectile(this.player2, getArrowVelocity(this.aimbotShotContext.drawTicks() + var2), var3, var1.getEnabled2())) {
                  this.aimbotRotation.applyProjectileRequest(this.projectileSimRequest);
                  DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.aimbotRotation, 2, 45);
                  var1.setValue(this.projectileSimRequest.yaw());
                  var1.setValue2(this.projectileSimRequest.pitch());
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.level = mc.level;
      this.player = mc.player;
      this.count = mc.player == null ? -1 : mc.player.tickCount;
      this.aimbotShotContext = null;
      this.enabled3 = false;
      this.count2 = -1;
      this.reset();
   }

   private boolean hasValidShotContext() {
      return this.aimbotShotContext != null && this.aimbotShotContext.world() == mc.level && this.aimbotShotContext.shooter() == mc.player && mc.getConnection() != null;
   }

   private void reset38() {
      if (this.level != mc.level || this.player != mc.player || mc.player != null && mc.player.tickCount < this.count) {
         this.aimbotShotContext = null;
         this.enabled3 = false;
         this.count2 = -1;
         this.reset();
         this.applyAimbotRotation();
         this.level = mc.level;
         this.player = mc.player;
         this.count = mc.player == null ? -1 : mc.player.tickCount;
      }
   }

   private void applyAimbotRotation() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.aimbotRotation);
      DimasikClient.getDimasikClient().getSystemRegistry().getManager().clearRotation(this.aimbotRotation);
   }

   private boolean isValidTarget(Player var1) {
      if (mc.player != null
         && mc.level != null
         && var1 != null
         && var1 != mc.player
         && var1.level() == mc.level
         && var1.isAlive()
         && !var1.isRemoved()
         && !var1.isSpectator()
         && !(mc.player.distanceToSqr(var1) > TEXT_12)) {
         ClientManagerRegistry var2 = DimasikClient.getDimasikClient().getClientManagerRegistry();
         return !var2.getFriendList().isFriend(var1.getGameProfile().name()) && !var2.getManager().getAntiBot().playerList.contains(var1);
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.finishShot();
      this.reset();
   }

   private boolean isUsingBow() {
      return mc.player != null && mc.level != null && mc.player.isUsingItem() && mc.player.getUseItem().is(Items.BOW);
   }

   private boolean isElytraFlying(Player var1) {
      if (!var1.isFallFlying()) {
         return false;
      }

      for (FireworkRocketEntity var3 : mc.level.getEntitiesOfClass(FireworkRocketEntity.class, var1.getBoundingBox().inflate(TEXT_10), Entity::isAlive)) {
         if (((FireworkRocketEntityMixin_2)var3).dimasik$getAttachedEntity() == var1) {
            return true;
         }
      }

      return false;
   }

   private void reset() {
      this.player2 = null;
      this.projectileSimRequest = null;
      this.motionPredictor.reset();
   }

   private static double getArrowVelocity(int var0) {
      float var1 = BowItem.getPowerForTime(var0);
      return var1 < TEXT_13 ? 0.0 : var1 * TEXT_14;
   }

   public Aimbot() {
      super(AIMBOT, AVTOMATICHESKI_NAVODITSYA_ENTITI, Category.COMBAT);
   }

   private record AimbotShotContext(
      ServerboundPlayerActionPacket packet,
      ClientLevel world,
      Player shooter,
      InteractionHand hand,
      int drawTicks,
      int tick,
      float originalYaw,
      float originalPitch
   ) {
   }

   private static final class AimbotRotation extends Rotation {
      public final Vector2f offset = new Vector2f();

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         return new Vector2f(var2);
      }

      public void applyProjectileRequest(ProjectileSimulator.ProjectileSimRequest var1) {
         this.offset.set(var1.yaw(), var1.pitch());
         this.setPosition(var1.targetPosition());
      }

      public AimbotRotation() {
         super(Vec3.ZERO);
      }

      @Override
      public Vector2f getRotationOffset() {
         return this.offset;
      }
   }
}
