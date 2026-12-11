package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.MotionEvent;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import dev.dimasik.client.system.PacketSendEvent;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class Fly extends Module {
   private final MultiChoiceSetting mode;
   private final SliderSetting horizontal;
   private final SliderSetting vertical;
   private final CheckboxSetting yJitter;
   private final MultiChoiceSetting type;
   private final MultiChoiceSetting phase;
   private final CheckboxSetting limit;
   private final CheckboxSetting antikick;
   private final SliderSetting antikickoffset;
   private final SliderSetting speed;
   private final SliderSetting upspeed;
   private final SliderSetting timer;
   private final SliderSetting increaseticks;
   private final SliderSetting factor;
   private final SliderSetting offset;
   private int count;
   private final ConcurrentHashMap<Integer, Fly.FlyPositionSample> map;
   private int count2;
   private boolean enabled3;
   private boolean enabled22;
   private float value;
   private float value2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<MotionEvent> eventListener2;
   private final EventListener<AimTargetEvent> eventListener3;
   private final EventListener<PacketSendEvent> eventListener4;
   private final EventListener<PacketReceiveEvent> eventListener5;
   private static final String FLY = "Fly";
   private static final String POLET = "Полет";
   private static final String MODE = "Mode";
   private static final String VANILLA = "Vanilla";
   private static final String METAHVH = "Metahvh";
   private static final String HORIZONTAL = "Horizontal";
   private static final float TEXT_110 = 0.1F;
   private static final float TEXT_210 = 5.0F;
   private static final float TEXT_310 = 0.1F;
   private static final String VERTICAL = "Vertical";
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_5 = 3.0F;
   private static final float TEXT_6 = 0.1F;
   private static final String Y_JITTER = "Y-Jitter";
   private static final String TYPE4 = "Type";
   private static final String BOUNDS = "Bounds";
   private static final String PHASE = "Phase";
   private static final String FULL = "Full";
   private static final String OFF = "Off";
   private static final String SEMI = "Semi";
   private static final String LIMIT = "Limit";
   private static final String ANTIKICK = "AntiKick";
   private static final String ANTIKICKOFFSET = "AntiKickOffset";
   private static final float TEXT_7 = 0.04F;
   private static final float TEXT_8 = 0.008F;
   private static final float TEXT_9 = 0.001F;
   private static final String SPEED = "Speed";
   private static final float TEXT_10 = 0.5F;
   private static final float TEXT_11 = 10.0F;
   private static final float TEXT_12 = 0.01F;
   private static final String UPSPEED = "UpSpeed";
   private static final float TEXT_13 = 0.06F;
   private static final float TEXT_14 = 0.01F;
   private static final float TEXT_15 = 0.01F;
   private static final String TIMER = "Timer";
   private static final float TEXT_16 = 0.1F;
   private static final float TEXT_17 = 5.0F;
   private static final float TEXT_18 = 0.1F;
   private static final String INCREASETICKS = "IncreaseTicks";
   private static final float TEXT_19 = 20.0F;
   private static final String FACTOR = "Factor";
   private static final float TEXT_20 = 10.0F;
   private static final String OFFSET = "Offset";
   private static final float TEXT_21 = 1337.0F;
   private static final float TEXT_22 = 1337.0F;
   private static final String VANILLA2 = "Vanilla";
   private static final double TEXT_23 = 0.1;
   private static final double TEXT_24 = -0.1;
   private static final String METAHVH2 = "Metahvh";
   private static final String METAHVH3 = "Metahvh";
   private static final String METAHVH4 = "Metahvh";
   private static final double TEXT_25 = -0.0625;
   private static final String FULL2 = "Full";
   private static final double TEXT_26 = 2.5;
   private static final double TEXT_27 = 1.5;
   private static final String FULL3 = "Full";
   private static final double TEXT_28 = 0.034444444444444444;
   private static final double TEXT_29 = 0.26;
   private static final double TEXT_30 = 20.0;
   private static final double TEXT_31 = 20.0;
   private static final String OFF2 = "Off";
   private static final String SEMI2 = "Semi";
   private static final double TEXT_32 = 10.0;
   private static final double TEXT_33 = 255.0;
   private static final float TEXT_34 = -45.0F;
   private static final float TEXT_35 = 45.0F;
   private static final float TEXT_36 = 45.0F;
   private static final float TEXT_37 = -45.0F;
   private static final float TEXT_38 = -1.0F;
   private static final float TEXT_39 = 90.0F;
   private static final float TEXT_40 = 90.0F;
   private static final String METAHVH5 = "Metahvh";
   private static final String METAHVH6 = "Metahvh";
   private static final long TEXT_41 = 30000L;
   private static final String METAHVH7 = "Metahvh";
   private static final String METAHVH8 = "Metahvh";
   private static final String METAHVH9 = "Metahvh";
   private static final String METAHVH10 = "Metahvh";
   private static final String METAHVH11 = "Metahvh";
   private static final String METAHVH12 = "Metahvh";
   private static final String METAHVH13 = "Metahvh";
   private static final String METAHVH14 = "Metahvh";
   private static final String METAHVH15 = "Metahvh";
   private static final String METAHVH16 = "Metahvh";
   private static final String METAHVH17 = "Metahvh";
   private static final String VANILLA3 = "Vanilla";
   private static final String VANILLA4 = "Vanilla";
   private static final String VANILLA5 = "Vanilla";

   public Fly() {
      super(FLY, POLET, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(VANILLA), new ModuleOption(METAHVH));
      this.horizontal = new SliderSetting(HORIZONTAL, 1.0F, TEXT_110, TEXT_210).setValue4(TEXT_310).visibleWhen(() -> this.mode.matchesOption(VANILLA5));
      this.vertical = new SliderSetting(VERTICAL, TEXT_42, 0.0F, TEXT_5).setValue4(TEXT_6).visibleWhen(() -> this.mode.matchesOption(VANILLA4));
      this.yJitter = new CheckboxSetting(Y_JITTER, false).visibleWhen(() -> this.mode.matchesOption(VANILLA3));
      this.type = new MultiChoiceSetting(TYPE4, new ModuleOption(BOUNDS)).visibleWhen(() -> this.mode.matchesOption(METAHVH17));
      this.phase = new MultiChoiceSetting(
            PHASE, new ModuleOption(FULL), new ModuleOption(OFF), new ModuleOption(SEMI)
         )
         .visibleWhen(() -> this.mode.matchesOption(METAHVH16));
      this.limit = new CheckboxSetting(LIMIT, true).visibleWhen(() -> this.mode.matchesOption(METAHVH15));
      this.antikick = new CheckboxSetting(ANTIKICK, true).visibleWhen(() -> this.mode.matchesOption(METAHVH14));
      this.antikickoffset = new SliderSetting(ANTIKICKOFFSET, TEXT_7, TEXT_8, 1.0F).setValue4(TEXT_9).visibleWhen(() -> this.mode.matchesOption(METAHVH13) && this.antikick.getValue());
      this.speed = new SliderSetting(SPEED, TEXT_10, 0.0F, TEXT_11).setValue4(TEXT_12).visibleWhen(() -> this.mode.matchesOption(METAHVH12));
      this.upspeed = new SliderSetting(UPSPEED, TEXT_13, TEXT_14, 1.0F).setValue4(TEXT_15).visibleWhen(() -> this.mode.matchesOption(METAHVH11));
      this.timer = new SliderSetting(TIMER, 1.0F, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(() -> this.mode.matchesOption(METAHVH10));
      this.increaseticks = new SliderSetting(INCREASETICKS, 1.0F, 1.0F, TEXT_19).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(METAHVH9));
      this.factor = new SliderSetting(FACTOR, 1.0F, 1.0F, TEXT_20).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(METAHVH8));
      this.offset = new SliderSetting(OFFSET, TEXT_21, 1.0F, TEXT_22).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(METAHVH7));
      this.count = -1;
      this.map = new ConcurrentHashMap<>();
      this.eventListener = this::handleTick;
      this.eventListener2 = this::onMotion;
      this.eventListener3 = this::handleMeta;
      this.eventListener4 = this::onPacketSend;
      this.eventListener5 = this::onPacket;
      this.addSettings(
         this.mode,
         this.horizontal,
         this.vertical,
         this.yJitter,
         this.type,
         this.phase,
         this.limit,
         this.antikick,
         this.antikickoffset,
         this.speed,
         this.upspeed,
         this.timer,
         this.increaseticks,
         this.factor,
         this.offset
      );
   }

   private void onMotion(MotionEvent var1) {
      if (this.mode.matchesOption(METAHVH3) && mc.player != null) {
         mc.player.setDeltaMovement(Vec3.ZERO);
         var1.setPosition3(Vec3.ZERO);
      }
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (this.mode.matchesOption(METAHVH6) && mc.player != null && mc.level != null) {
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket var2) {
            Fly.FlyPositionSample var6 = this.map.remove(var2.id());
            Vec3 var4 = var2.change().position();
            boolean var5 = mc.level.hasChunk((int)mc.player.getX() >> 4, (int)mc.player.getZ() >> 4);
            if (mc.player.isAlive() && var5 && var6 != null && var6.x == var4.x && var6.y == var4.y && var6.z == var4.z) {
               var1.setEnabled(true);
            } else {
               this.value = mc.player.getYRot();
               this.value2 = mc.player.getXRot();
               this.enabled22 = true;
               this.count = var2.id();
            }
         }
      }
   }

   private void onPacketSend(PacketSendEvent var1) {
      if (this.mode.matchesOption(METAHVH5)) {
         if (var1.getPacket() instanceof ServerboundMovePlayerPacket) {
            var1.setEnabled(true);
         }
      }
   }

   @Override
   public void onEnable() {
      TimerSpeed.setValue(1.0F);
      this.count = -1;
      this.map.clear();
      this.count2 = 0;
      this.enabled3 = false;
      this.enabled22 = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      TimerSpeed.setValue(1.0F);
      if (mc.player != null) {
         mc.player.getAbilities().flying = false;
         mc.player.noPhysics = false;
         mc.player.setDeltaMovement(Vec3.ZERO);
      }

      super.onDisable();
   }

   private Vec3 modifyMotion(Vec3 var1) {
      return new Vec3(var1.x, mc.player.getY() <= TEXT_32 ? TEXT_33 : 1.0, var1.z);
   }

   private double[] getMotion(double var1) {
      float var3 = mc.player.input.getMoveVector().y;
      float var4 = mc.player.input.getMoveVector().x;
      float var5 = mc.player.getYRot();
      if (var3 != 0.0F) {
         if (var4 > 0.0F) {
            var5 += var3 > 0.0F ? TEXT_34 : TEXT_35;
         } else if (var4 < 0.0F) {
            var5 += var3 > 0.0F ? TEXT_36 : TEXT_37;
         }

         var4 = 0.0F;
         if (var3 > 0.0F) {
            var3 = 1.0F;
         } else if (var3 < 0.0F) {
            var3 = TEXT_38;
         }
      }

      double var6 = Math.sin(Math.toRadians(var5 + TEXT_39));
      double var8 = Math.cos(Math.toRadians(var5 + TEXT_40));
      return new double[]{var3 * var1 * var8 + var4 * var1 * var6, var3 * var1 * var6 - var4 * var1 * var8};
   }

   private void handleTick(PlayerTickEvent var1) {
      if (mc.player != null) {
         if (this.enabled22) {
            mc.player.setYRot(this.value);
            mc.player.setXRot(this.value2);
            this.enabled22 = false;
         }

         if (this.mode.matchesOption(VANILLA2)) {
            RotationUtil.applyMotion(this.horizontal.getValue().floatValue());
            double var2 = 0.0;
            if (mc.options.keyJump.isDown()) {
               var2 = this.vertical.getValue().floatValue();
            }

            if (mc.options.keyShift.isDown()) {
               var2 = -this.vertical.getValue();
            }

            if (this.yJitter.getValue()) {
               var2 += mc.player.tickCount % 2 == 0 ? TEXT_23 : TEXT_24;
            }

            Vec3 var4 = mc.player.getDeltaMovement();
            mc.player.setDeltaMovement(var4.x, var2, var4.z);
         } else {
            if (this.mode.matchesOption(METAHVH2)) {
               this.map.entrySet().removeIf(var0 -> System.currentTimeMillis() - var0.getValue().time > TEXT_41);
            }
         }
      }
   }

   private void handleMeta(AimTargetEvent var1) {
      if (this.mode.matchesOption(METAHVH4) && mc.player != null && mc.level != null) {
         if (!var1.getEnabled()) {
            if (this.count != 0) {
               if (this.timer.getValue() != 1.0F) {
                  TimerSpeed.setValue(this.timer.getValue());
               }

               boolean var2 = mc.level.getBlockCollisions(mc.player, mc.player.getBoundingBox().inflate(TEXT_25)).iterator().hasNext();
               Vec2 var3 = mc.player.input.getMoveVector();
               boolean var4 = var3.y == 0.0F && var3.x == 0.0F;
               double var5 = 0.0;
               if (!mc.options.keyJump.isDown() || !var2 && !var4) {
                  if (mc.options.keyShift.isDown()) {
                     var5 = -this.upspeed.getValue();
                  } else if (this.antikick.getValue() && !var2 && mc.player.tickCount % 20 == 0) {
                     var5 = -this.antikickoffset.getValue();
                  }
               } else {
                  var5 = this.upspeed.getValue().floatValue();
               }

               if (this.phase.matchesOption(FULL2) && var2 && !var4 && var5 != 0.0) {
                  var5 = mc.options.keyJump.isDown() ? var5 / TEXT_26 : var5 / TEXT_27;
               }

               double var7 = this.phase.matchesOption(FULL3) && var2 ? TEXT_28 : this.speed.getValue().floatValue() * TEXT_29;
               double[] var9 = this.getMotion(var7);
               int var10 = 1;
               if (mc.player.tickCount % this.increaseticks.getValue().intValue() == 0) {
                  var10 = (int)Math.floor(this.factor.getValue().floatValue());
                  this.count2++;
                  double var11 = this.factor.getValue() - var10;
                  if (var11 != 0.0) {
                     double var13 = TEXT_30 / (var11 * TEXT_31);
                     if (this.count2 > (int)var13) {
                        var10++;
                        this.count2 = 0;
                     }
                  }
               }

               for (int var18 = 1; var18 <= var10; var18++) {
                  double var12 = var9[0] * var18;
                  double var14 = var5 * var18;
                  double var16 = var9[1] * var18;
                  if (this.limit.getValue()) {
                     if (mc.player.tickCount % 2 == 0) {
                        if (this.enabled3 && var14 >= 0.0) {
                           this.enabled3 = false;
                           var14 = -this.upspeed.getValue() / 2.0F;
                        }

                        mc.player.setDeltaMovement(var12, var14, var16);
                        this.move(var12, var14, var16, false);
                     } else if (var14 < 0.0) {
                        this.enabled3 = true;
                     }
                  } else {
                     mc.player.setDeltaMovement(var12, var14, var16);
                     this.move(var12, var14, var16, true);
                  }
               }

               if (!this.phase.matchesOption(OFF2) && !this.phase.matchesOption(SEMI2) && var2) {
                  mc.player.noPhysics = true;
               }

               var1.setPosition(mc.player.position());
               var1.setValue(mc.player.getYRot());
               var1.setValue2(mc.player.getXRot());
               var1.setEnabled2(mc.player.onGround());
               var1.setEnabled(true);
            }
         }
      }
   }

   private void move(double var1, double var3, double var5, boolean var7) {
      Vec3 var8 = mc.player.position().add(var1, var3, var5);
      Vec3 var9 = this.modifyMotion(var8);
      boolean var10 = mc.player.onGround();
      boolean var11 = mc.player.horizontalCollision;
      PacketQueue.sendPacket2(new Pos(var8.x, var8.y, var8.z, var10, var11));
      PacketQueue.sendPacket2(new Pos(var9.x, var9.y, var9.z, var10, var11));
      if (var7) {
         PacketQueue.sendPacket2(new ServerboundAcceptTeleportationPacket(++this.count));
         this.map.put(this.count, new Fly.FlyPositionSample(var8.x, var8.y, var8.z, System.currentTimeMillis()));
      }
   }

   private record FlyPositionSample(double x, double y, double z, long time) {
   }
}
