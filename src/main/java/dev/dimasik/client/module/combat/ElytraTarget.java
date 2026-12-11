package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.movement.ElytraBooster;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.ElytraTargetPositionEvent;
import dev.dimasik.client.system.ElytraPathHelper;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.ElytraTargetEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.ResolvedRotation;
import lombok.Generated;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ElytraTarget extends Module {
   private final SliderSetting distanceAtaki;
   private final SliderSetting distanceObnaruzheniya;
   private final CheckboxSetting elytraLag;
   private final SliderSetting distanceOtleta;
   private final CheckboxSetting elytraPeregon;
   private final MultiChoiceSetting modePredikta;
   private final SliderSetting strengthPredikta;
   private final MultiChoiceSetting bitKogda;
   private final SliderSetting prediktitOtBps;
   private final CheckboxSetting avtomaticheskiUseFeyverk;
   private final CheckboxSetting momentalnyyOtklik;
   private final CheckboxSetting renderitPredict;
   public final Stopwatch stopwatch;
   private boolean enabled3;
   private EventListener<PlayerTickEvent> eventListener;
   private EventListener<WorldRenderEvent> eventListener2;
   private final EventListener<ElytraTargetEvent> eventListener3;
   private final EventListener<ElytraTargetPositionEvent> eventListener4;
   private static final String ELYTRATARGET = "ElytraTarget";
   private static final String PRESLEDUET_IGROKA_ELITRAKH = "Преследует игрока на элитрах";
   private static final String DISTANCE_ATAKI = "Дистанция атаки";
   private static final float TEXT_110 = 3.0F;
   private static final float TEXT_210 = 5.0F;
   private static final float TEXT_310 = 0.1F;
   private static final String DISTANCE_OBNARUZHENIYA = "Дистанция обнаружения";
   private static final float TEXT_42 = 30.0F;
   private static final float TEXT_5 = 15.0F;
   private static final float TEXT_6 = 120.0F;
   private static final float TEXT_7 = 0.1F;
   private static final String ELYTRA_LAG = "Элитра лаг";
   private static final String DISTANCE_OTLETA = "Дистанция отлета";
   private static final float TEXT_8 = 7.5F;
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 15.0F;
   private static final float TEXT_11 = 0.5F;
   private static final String ELYTRA_PEREGON = "Элитра перегон";
   private static final String MODE_PREDIKTA = "Режим предикта";
   private static final String OT_ROTATSII = "От ротации";
   private static final String OT_SKOROSTI = "От скорости";
   private static final String STRENGTH_PREDIKTA = "Сила предикта";
   private static final float TEXT_12 = 3.0F;
   private static final float TEXT_13 = 1.5F;
   private static final float TEXT_14 = 10.0F;
   private static final float TEXT_15 = 0.5F;
   private static final String BIT_KOGDA = "Бить когда";
   private static final String PEREGNAL = "Перегнал";
   private static final String ALWAYS = "Всегда";
   private static final String PREDIKTIT_OT_BPS = "Предиктить от бпс";
   private static final float TEXT_16 = 15.0F;
   private static final float TEXT_17 = 10.0F;
   private static final float TEXT_18 = 30.0F;
   private static final String AVTOMATICHESKI_USE_FEYVERK = "Автоматически использовать фейверк";
   private static final String MOMENTALNYY_OTKLIK = "Моментальный отклик";
   private static final String RENDERIT_PREDICT = "Рендерить предикт";
   private static final double TEXT_19 = 1000.0;
   private static final double TEXT_20 = 2.6F;
   private static final float TEXT_21 = 1.7F;
   private static final float TEXT_22 = 0.17F;
   private static final double TEXT_23 = 2.0;
   private static final double TEXT_24 = 3.2;
   private static final double amount = 1.0E-5F;
   private static final double amount2 = 1.0E-5F;
   private static final double amount3 = 1.0E-5F;
   private static final double TEXT_25 = 4.5;
   private static final float value = (float) (Math.PI / 180.0);
   private static final double TEXT_26 = 0.01;
   private static final double TEXT_27 = -1.0;
   private static final double TEXT_28 = 0.75;
   private static final double TEXT_29 = -0.1;
   private static final double TEXT_30 = 0.04;
   private static final double TEXT_31 = 0.1;
   private static final double TEXT_32 = 0.1;
   private static final double TEXT_33 = 0.99F;
   private static final double TEXT_34 = 0.98F;
   private static final double TEXT_35 = 0.99F;
   private static final float TEXT_36 = 0.5F;
   private static final double TEXT_37 = 0.75;
   private static final double TEXT_38 = 0.75;
   private static final double TEXT_39 = 0.75;
   private static final String OT_ROTATSII2 = "От ротации";

   public ElytraTarget() {
      super(ELYTRATARGET, PRESLEDUET_IGROKA_ELITRAKH, Category.COMBAT);
      this.distanceAtaki = new SliderSetting(DISTANCE_ATAKI, TEXT_110, 1.0F, TEXT_210).setValue4(TEXT_310);
      this.distanceObnaruzheniya = new SliderSetting(DISTANCE_OBNARUZHENIYA, TEXT_42, TEXT_5, TEXT_6).setValue4(TEXT_7);
      this.elytraLag = new CheckboxSetting(ELYTRA_LAG, false);
      this.distanceOtleta = new SliderSetting(DISTANCE_OTLETA, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11).visibleWhen(() -> this.elytraLag.getValue());
      this.elytraPeregon = new CheckboxSetting(ELYTRA_PEREGON, false);
      this.modePredikta = new MultiChoiceSetting(MODE_PREDIKTA, new ModuleOption(OT_ROTATSII), new ModuleOption(OT_SKOROSTI))
         .visibleWhen(() -> this.elytraPeregon.getValue());
      this.strengthPredikta = new SliderSetting(STRENGTH_PREDIKTA, TEXT_12, TEXT_13, TEXT_14).setValue4(TEXT_15).visibleWhen(() -> this.elytraPeregon.getValue());
      this.bitKogda = new MultiChoiceSetting(BIT_KOGDA, new ModuleOption(PEREGNAL), new ModuleOption(ALWAYS));
      this.prediktitOtBps = new SliderSetting(PREDIKTIT_OT_BPS, TEXT_16, TEXT_17, TEXT_18).setValue4(1.0F);
      this.avtomaticheskiUseFeyverk = new CheckboxSetting(AVTOMATICHESKI_USE_FEYVERK, true);
      this.momentalnyyOtklik = new CheckboxSetting(MOMENTALNYY_OTKLIK, true);
      this.renderitPredict = new CheckboxSetting(RENDERIT_PREDICT, true);
      this.stopwatch = new Stopwatch();
      this.eventListener = this::tick;
      this.eventListener2 = this::onWorldRender;
      this.eventListener3 = this::onElytraTarget;
      this.eventListener4 = this::handlePosition;
      this.addSettings(
         this.distanceAtaki,
         this.distanceObnaruzheniya,
         this.elytraLag,
         this.distanceOtleta,
         this.elytraPeregon,
         this.modePredikta,
         this.strengthPredikta,
         this.bitKogda,
         this.prediktitOtBps,
         this.avtomaticheskiUseFeyverk,
         this.momentalnyyOtklik,
         this.renderitPredict
      );
   }

   @Generated
   public Stopwatch getStopwatch() {
      return this.stopwatch;
   }

   @Generated
   public SliderSetting getDistanceOtleta() {
      return this.distanceOtleta;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   @Generated
   public SliderSetting getPrediktitOtBps() {
      return this.prediktitOtBps;
   }

   @Generated
   public EventListener<ElytraTargetEvent> getEventListener3() {
      return this.eventListener3;
   }

   @Generated
   public MultiChoiceSetting getBitKogda() {
      return this.bitKogda;
   }

   @Generated
   public CheckboxSetting getElytraLag() {
      return this.elytraLag;
   }

   @Generated
   public MultiChoiceSetting getModePredikta() {
      return this.modePredikta;
   }

   public void tick(PlayerTickEvent var1) {
      if (mc.player != null) {
         if (!mc.player.isFallFlying()) {
            this.enabled3 = false;
         }

         Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         if (var2.isEnabled() && mc.player.isFallFlying() && var2.getEntity() != null && this.avtomaticheskiUseFeyverk.getValue() && this.stopwatch.hasElapsed(TEXT_19)) {
            ItemActionUtil.useItem(Items.FIREWORK_ROCKET);
            this.stopwatch.reset();
         }
      }
   }

   @Generated
   public CheckboxSetting getRenderitPredict() {
      return this.renderitPredict;
   }

   private void handlePosition(ElytraTargetPositionEvent var1) {
      if (mc.player != null && this.momentalnyyOtklik.getValue()) {
         LivingEntity var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
         if (this.enabled3) {
            float var3 = TEXT_21;
            ElytraBooster var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraBooster();
            if (var4.isEnabled()) {
               var3 = var4.getTargetYaw() + TEXT_22;
            }

            if (var2 != null && mc.player.getEyePosition().distanceTo(this.predictPosition(var2)) < TEXT_23) {
               var3 = (float)var2.getDeltaMovement().length();
            }

            var1.setPosition2(this.computeTarget(Vec3.directionFromRotation(mc.player.getXRot(), mc.player.getYRot()).scale(var3), 1.0));
            this.enabled3 = false;
         } else if (var2 != null) {
            Vec3 var5 = this.computeTarget(mc.player.getDeltaMovement(), TEXT_24);
            Vec3 var6 = new Vec3(var2.getDeltaMovement().x * amount, var2.getDeltaMovement().y * amount2, var2.getDeltaMovement().z * amount3);
            if (mc.player.getEyePosition().distanceTo(this.predictPosition(var2)) < TEXT_25
               && var2.isFallFlying()
               && Math.hypot(var2.getDeltaMovement().x, var2.getDeltaMovement().z) != 0.0) {
               var1.setPosition2(var5.add(var6));
            }
         }
      }
   }

   public boolean isFlying(LivingEntity var1) {
      return mc.player.isFallFlying();
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.renderitPredict.getValue()) {
            LivingEntity var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
            if (var2 != null) {
               Aura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
               if (var3.isEnabled() && mc.player.isFallFlying() && var2.isFallFlying()) {
                  PoseStack var4 = var1.getPoseStack();
                  VertexConsumer var5 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
                  Vec3 var6 = var1.getPosition();
                  Vec3 var7 = var2.position().add(0.0, var2.getBbHeight() / 2.0F + (mc.player.isFallFlying() ? TEXT_36 : 0.0F), 0.0);
                  Vec3 var8 = this.adjustTarget(var2, var7);
                  AABB var9 = AABB.ofSize(var8, TEXT_37, TEXT_38, TEXT_39);
                  BoxRenderer.renderBox(var4, var5, var6, var9.minX, var9.minY, var9.minZ, var9.maxX, var9.maxY, var9.maxZ, -1);
               }
            }
         }
      }
   }

   @Generated
   public CheckboxSetting getElytraPeregon() {
      return this.elytraPeregon;
   }

   @Generated
   public SliderSetting getDistanceObnaruzheniya() {
      return this.distanceObnaruzheniya;
   }

   private Vec3 predictPosition(LivingEntity var1) {
      return var1.getEyePosition().add(var1.getDeltaMovement());
   }

   @Generated
   public SliderSetting getStrengthPredikta() {
      return this.strengthPredikta;
   }

   @Generated
   public SliderSetting getDistanceAtaki() {
      return this.distanceAtaki;
   }

   private void onElytraTarget(ElytraTargetEvent var1) {
      if (mc.player != null && this.momentalnyyOtklik.getValue()) {
         LivingEntity var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity();
         Vec3 var3 = var2 != null ? RotationMath.clampToBox(mc.player.getEyePosition(), var2.getBoundingBox()) : Vec3.ZERO;
         if (var1.getEntity() == mc.player
            && (var2 == null || !mc.player.isFallFlying() || var2.isFallFlying() || !(mc.player.getEyePosition().distanceTo(var3) < TEXT_20))) {
            this.enabled3 = true;
         }
      }
   }

   @Override
   public void onDisable() {
      this.enabled3 = false;
   }

   @Generated
   public CheckboxSetting getAvtomaticheskiUseFeyverk() {
      return this.avtomaticheskiUseFeyverk;
   }

   @Generated
   public EventListener<WorldRenderEvent> getEventListener2() {
      return this.eventListener2;
   }

   private Vec3 computeTarget(Vec3 var1, double var2) {
      Vec3 var4 = mc.player.getLookAngle();
      float var5 = mc.player.getXRot() * value;
      double var6 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
      double var8 = var1.horizontalDistance();
      boolean var10 = mc.player.getDeltaMovement().y <= 0.0;
      double var11 = var10 && mc.player.hasEffect(MobEffects.SLOW_FALLING) ? Math.min(mc.player.getGravity(), TEXT_26) : mc.player.getGravity();
      double var13 = Mth.square(Math.cos(var5));
      var1 = var1.add(0.0, var11 * (TEXT_27 + var13 * TEXT_28), 0.0);
      if (var1.y < 0.0 && var6 > 0.0) {
         double var15 = var1.y * TEXT_29 * var13;
         var1 = var1.add(var4.x * var15 / var6, var15, var4.z * var15 / var6);
      }

      if (var5 < 0.0F && var6 > 0.0) {
         double var18 = var8 * -Mth.sin(var5) * TEXT_30;
         var1 = var1.add(-var4.x * var18 / var6, var18 * var2, -var4.z * var18 / var6);
      }

      if (var6 > 0.0) {
         var1 = var1.add((var4.x / var6 * var8 - var1.x) * TEXT_31, 0.0, (var4.z / var6 * var8 - var1.z) * TEXT_32);
      }

      return var1.multiply(TEXT_33, TEXT_34, TEXT_35);
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   @Generated
   public CheckboxSetting getMomentalnyyOtklik() {
      return this.momentalnyyOtklik;
   }

   public Vec3 adjustTarget(LivingEntity var1, Vec3 var2) {
      if (this.isEnabled() && var1 != null && mc.player != null) {
         if (!this.isFlying(var1)
            || !this.elytraPeregon.getValue()
            || !var1.isFallFlying()
            || !(RotationMath.getEntitySpeed(var1) > this.prediktitOtBps.getValue().floatValue())) {
            return var2;
         } else {
            return this.modePredikta.matchesOption(OT_ROTATSII2)
               ? var2.add(
                  var1.calculateViewVector(((ResolvedRotation)var1).getResolvedPitch(), ((ResolvedRotation)var1).getResolvedYaw())
                     .scale(this.strengthPredikta.getValue().floatValue())
               )
               : var2.add(ElytraPathHelper.computeLookVector(var1, this.strengthPredikta.getValue()));
         }
      } else {
         return var2;
      }
   }

   @Generated
   public EventListener<ElytraTargetPositionEvent> getEventListener4() {
      return this.eventListener4;
   }
}
