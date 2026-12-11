package dev.dimasik.client.module.movement;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.TimerSpeed;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

public class LongJump extends Module {
   private final MultiChoiceSetting mode;
   private final CheckboxSetting useTimer;
   private final SliderSetting speedTaymera;
   private final CheckboxSetting otklyuchatAfterPryzhka;
   private final CheckboxSetting beskonechnayaDistance;
   private final SliderSetting maxDistance;
   private final SliderSetting speed;
   private final SliderSetting speedNezametnyy;
   private final CheckboxSetting bustY;
   private final SliderSetting strengthBustaY;
   private int count;
   private double amount;
   private double amount2;
   private double amount3;
   private double amount4;
   private double amount5;
   private boolean enabled3;
   private boolean enabled22;
   private long time;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String LONGJUMP = "LongJump";
   private static final String UVELICHIVAET_RANGE_PRYZHKA = "Увеличивает дальность прыжка";
   private static final String MODE = "Режим";
   private static final String NORMAL = "Обычный";
   private static final String NEZAMETNYY = "Незаметный";
   private static final String USE_TIMER = "Использовать таймер";
   private static final String SPEED_TAYMERA = "Скорость таймера";
   private static final float TEXT_110 = 0.5F;
   private static final float TEXT_210 = 3.0F;
   private static final float TEXT_32 = 0.1F;
   private static final String OTKLYUCHAT_AFTER_PRYZHKA = "Отключать после прыжка";
   private static final String BESKONECHNAYA_DISTANCE = "Бесконечная дистанция";
   private static final String MAX_DISTANCE = "Макс. дистанция";
   private static final float TEXT_42 = 10.0F;
   private static final float TEXT_5 = 5.0F;
   private static final float TEXT_6 = 40.0F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_7 = 1.35F;
   private static final float TEXT_8 = 0.1F;
   private static final float TEXT_9 = 10.0F;
   private static final float TEXT_10 = 0.1F;
   private static final String SPEED_NEZAMETNYY = "Скорость (Незаметный)";
   private static final float TEXT_11 = 0.45F;
   private static final float TEXT_12 = 0.1F;
   private static final float TEXT_13 = 0.01F;
   private static final String BUST_Y = "Буст по Y";
   private static final String STRENGTH_BUSTA_Y = "Сила буста Y";
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 0.1F;
   private static final float TEXT_16 = 0.1F;
   private static final String NEZAMETNYY2 = "Незаметный";
   private static final double TEXT_17 = 0.42;
   private static final double TEXT_18 = 2.149;
   private static final double TEXT_19 = 0.66;
   private static final long TEXT_20 = 10L;
   private static final double TEXT_21 = 0.4;
   private static final double TEXT_22 = 0.2873;
   private static final float TEXT_23 = 0.2F;
   private static final float TEXT_24 = -45.0F;
   private static final float TEXT_25 = 45.0F;
   private static final float TEXT_26 = 45.0F;
   private static final float TEXT_27 = -45.0F;
   private static final float TEXT_28 = -1.0F;
   private static final float TEXT_29 = 90.0F;
   private static final String NORMAL2 = "Обычный";
   private static final String NORMAL3 = "Обычный";
   private static final String NEZAMETNYY3 = "Незаметный";
   private static final String NORMAL4 = "Обычный";
   private static final String NORMAL5 = "Обычный";
   private static final String NORMAL6 = "Обычный";
   private static final String NORMAL7 = "Обычный";
   private static final String NORMAL8 = "Обычный";
   private static final String NORMAL9 = "Обычный";

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         double var2 = mc.player.getX() - mc.player.xo;
         double var4 = mc.player.getZ() - mc.player.zo;
         this.amount2 = Math.sqrt(var2 * var2 + var4 * var4);
         if (this.mode.matchesOption(NEZAMETNYY2)) {
            this.tick();
         } else {
            this.onTick();
         }
      }
   }

   private void jump(double var1) {
      float var3 = mc.player.getYRot();
      float var4 = mc.player.input.getMoveVector().y;
      float var5 = mc.player.input.getMoveVector().x;
      if (var4 != 0.0F || var5 != 0.0F) {
         if (var4 != 0.0F) {
            if (var5 > 0.0F) {
               var3 += var4 > 0.0F ? TEXT_24 : TEXT_25;
            } else if (var5 < 0.0F) {
               var3 += var4 > 0.0F ? TEXT_26 : TEXT_27;
            }

            var5 = 0.0F;
            var4 = var4 > 0.0F ? 1.0F : TEXT_28;
         }

         double var6 = Math.toRadians(var3 + TEXT_29);
         double var8 = var4 * var1 * Math.cos(var6) + var5 * var1 * Math.sin(var6);
         double var10 = var4 * var1 * Math.sin(var6) - var5 * var1 * Math.cos(var6);
         mc.player.setDeltaMovement(var8, mc.player.getDeltaMovement().y, var10);
      }
   }

   private void onTick() {
      if (!this.beskonechnayaDistance.getValue()) {
         double var1 = mc.player.distanceToSqr(this.amount3, this.amount4, this.amount5);
         float var3 = this.maxDistance.getValue();
         if (var1 > var3 * var3) {
            this.disable();
            return;
         }
      }

      if (!RotationUtil.hasMovementInput()) {
         this.count = 0;
         this.amount = 0.0;
      } else {
         if (this.useTimer.getValue()) {
            TimerSpeed.setValue(this.speedTaymera.getValue());
         }

         switch (this.count) {
            case 0:
               this.amount = this.speed.getValue().floatValue() * this.getText22();
               this.count = 1;
               break;
            case 1:
               double var4 = TEXT_17 + this.getJumpBoost();
               if (this.bustY.getValue()) {
                  var4 += this.strengthBustaY.getValue().floatValue();
               }

               Vec3 var5 = mc.player.getDeltaMovement();
               mc.player.setDeltaMovement(var5.x, var4, var5.z);
               this.amount = this.amount * TEXT_18;
               if (this.otklyuchatAfterPryzhka.getValue() && !this.enabled22) {
                  this.time = System.currentTimeMillis();
                  this.enabled22 = true;
               }

               this.count = 2;
               break;
            case 2:
               this.amount = this.amount2 - TEXT_19 * (this.amount2 - this.getText22());
               if (mc.player.getDeltaMovement().y < 0.0) {
                  this.count = 3;
               }
               break;
            case 3:
               this.amount = Math.max(this.getText22(), this.amount);
               if (mc.player.onGround()) {
                  if (this.otklyuchatAfterPryzhka.getValue()) {
                     this.disable();
                  }

                  this.count = 0;
               }
         }

         this.jump(this.amount);
         if (this.isEnabled() && this.enabled22 && this.time > 0L && System.currentTimeMillis() - this.time >= TEXT_20) {
            this.disable();
         }
      }
   }

   private double getText22() {
      return TEXT_22;
   }

   private void tick() {
      if (mc.player.onGround() && mc.options.keyJump.isDown()) {
         mc.player.jumpFromGround();
         this.enabled3 = true;
         this.count = 1;
      }

      if (this.enabled3) {
         float var1 = this.speedNezametnyy.getValue();
         switch (this.count) {
            case 1:
               this.jump(var1 * this.getText22());
               Vec3 var2 = mc.player.getDeltaMovement();
               mc.player.setDeltaMovement(var2.x, TEXT_21 + this.getJumpBoost(), var2.z);
               this.count = 2;
               break;
            case 2:
               if (mc.player.getDeltaMovement().y < 0.0) {
                  this.count = 3;
               }
               break;
            case 3:
               if (mc.player.onGround()) {
                  this.enabled3 = false;
                  this.count = 0;
                  if (this.otklyuchatAfterPryzhka.getValue()) {
                     this.disable();
                  }
               }
         }
      }
   }

   public LongJump() {
      super(LONGJUMP, UVELICHIVAET_RANGE_PRYZHKA, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(NORMAL), new ModuleOption(NEZAMETNYY));
      this.useTimer = new CheckboxSetting(USE_TIMER, false).visibleWhen(() -> this.mode.matchesOption(NORMAL9));
      this.speedTaymera = new SliderSetting(SPEED_TAYMERA, 1.0F, TEXT_110, TEXT_210).setValue4(TEXT_32).visibleWhen(() -> this.mode.matchesOption(NORMAL8) && this.useTimer.getValue());
      this.otklyuchatAfterPryzhka = new CheckboxSetting(OTKLYUCHAT_AFTER_PRYZHKA, true).visibleWhen(() -> this.mode.matchesOption(NORMAL7));
      this.beskonechnayaDistance = new CheckboxSetting(BESKONECHNAYA_DISTANCE, false).visibleWhen(() -> this.mode.matchesOption(NORMAL6));
      this.maxDistance = new SliderSetting(MAX_DISTANCE, TEXT_42, TEXT_5, TEXT_6).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(NORMAL5) && !this.beskonechnayaDistance.getValue());
      this.speed = new SliderSetting(SPEED, TEXT_7, TEXT_8, TEXT_9).setValue4(TEXT_10).visibleWhen(() -> this.mode.matchesOption(NORMAL4));
      this.speedNezametnyy = new SliderSetting(SPEED_NEZAMETNYY, TEXT_11, TEXT_12, 2.0F).setValue4(TEXT_13).visibleWhen(() -> this.mode.matchesOption(NEZAMETNYY3));
      this.bustY = new CheckboxSetting(BUST_Y, false).visibleWhen(() -> this.mode.matchesOption(NORMAL3));
      this.strengthBustaY = new SliderSetting(STRENGTH_BUSTA_Y, TEXT_14, TEXT_15, 2.0F).setValue4(TEXT_16).visibleWhen(() -> this.mode.matchesOption(NORMAL2) && this.bustY.getValue());
      this.eventListener = this::onTick;
      this.addSettings(this.mode, this.useTimer, this.speedTaymera, this.otklyuchatAfterPryzhka, this.beskonechnayaDistance, this.maxDistance, this.speed, this.speedNezametnyy, this.bustY, this.strengthBustaY);
   }

   private float getJumpBoost() {
      return mc.player.hasEffect(MobEffects.JUMP_BOOST) ? TEXT_23 : 0.0F;
   }

   @Override
   public void onDisable() {
      TimerSpeed.setValue(1.0F);
      this.count = 0;
      this.amount = 0.0;
      this.amount2 = 0.0;
      this.enabled3 = false;
      this.enabled22 = false;
      super.onDisable();
   }

   @Override
   public void onEnable() {
      this.count = 0;
      this.amount = 0.0;
      this.amount2 = 0.0;
      if (mc.player != null) {
         this.amount3 = mc.player.getX();
         this.amount4 = mc.player.getY();
         this.amount5 = mc.player.getZ();
      }

      this.enabled3 = false;
      this.enabled22 = false;
      this.time = 0L;
      TimerSpeed.setValue(1.0F);
      super.onEnable();
   }
}
