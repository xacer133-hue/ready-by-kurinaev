package dev.dimasik.client.module.combat;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.RotationManager;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.MouseTurnEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.AimAssistRotationEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Rotation;
import lombok.Generated;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class AimAssist extends Module {
   private final SliderSetting distance;
   private final SliderSetting fovZakhvata;
   private final SliderSetting strengthNavodki;
   private final MultiChoiceSetting pointPritsela;
   private final CheckboxSetting onlyPriLmb;
   private final CheckboxSetting ignoreFriends;
   private final CheckboxSetting ignoreBots;
   private final CheckboxSetting throughWalls;
   private final CheckboxSetting boxTarget;
   private final CheckboxSetting lineKTarget;
   private final CheckboxSetting marker;
   private final CheckboxSetting clientlookCamera;
   private final ColorSetting color;
   private final AimAssist.AimAssistStepRotation aimAssistStepRotation;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private final EventListener<AimAssistRotationEvent> eventListener4;
   private final EventListener<MouseTurnEvent> eventListener5;
   private Player player;
   private Vec3 position;
   private boolean enabled3;
   private long time;
   private float value;
   private float value2;
   private static final String AIMASSIST = "AimAssist";
   private static final String AGRESSIVNO_NAVODIT_CROSSHAIR = "Агрессивно наводит прицел на ближайшего игрока в зоне захвата";
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_5 = 8.0F;
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 0.5F;
   private static final String FOV_ZAKHVATA = "FOV захвата";
   private static final float TEXT_8 = 90.0F;
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 180.0F;
   private static final String STRENGTH_NAVODKI = "Сила наводки";
   private static final float TEXT_11 = 60.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 180.0F;
   private static final String POINT_PRITSELA = "Точка прицела";
   private static final String GOLOVA = "Голова";
   private static final String TELO = "Тело";
   private static final String NOGI = "Ноги";
   private static final String ONLY_PRI_LMB = "Только при ЛКМ";
   private static final String IGNORE_FRIENDS = "Игнорировать друзей";
   private static final String IGNORE_BOTS = "Игнорировать ботов";
   private static final String THROUGH_WALLS = "Сквозь стены";
   private static final String BOX_TARGET = "Бокс цели";
   private static final String LINE_K_TARGET = "Линия к цели";
   private static final String MARKER = "Маркер";
   private static final String CLIENTLOOK_CAMERA = "ClientLook (камера)";
   private static final String COLOR = "Цвет";
   private static final int TEXT_14 = -11486721;
   private static final double amount = 1.0E-6;
   private static final float TEXT_15 = -90.0F;
   private static final float TEXT_16 = 90.0F;
   private static final double amount2 = Double.MAX_VALUE;
   private static final double amount3 = 1.0E-6;
   private static final String GOLOVA2 = "Голова";
   private static final double TEXT_17 = 0.5;
   private static final double TEXT_18 = 0.5;
   private static final double TEXT_19 = 0.15;
   private static final String NOGI2 = "Ноги";
   private static final double TEXT_20 = 0.5;
   private static final double TEXT_21 = 0.5;
   private static final double TEXT_22 = 0.1;
   private static final double TEXT_23 = 0.1;
   private static final double amount4 = 1.0E-6;
   private static final float TEXT_24 = -90.0F;
   private static final float TEXT_25 = 90.0F;
   private static final float value3 = 1.0E-9F;
   private static final float TEXT_26 = 0.05F;
   private static final float TEXT_27 = 12.0F;
   private static final float TEXT_28 = -12.0F;
   private static final float TEXT_29 = -90.0F;
   private static final float TEXT_30 = 90.0F;

   private void onPlayerTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.onlyPriLmb.getValue() && !mc.options.keyAttack.isDown()) {
            this.player = null;
            this.applyRotation();
         } else {
            Player var2 = this.findTarget();
            this.player = var2;
            if (var2 == null) {
               this.applyRotation();
               this.position = null;
            } else {
               Vec3 var3 = this.getAimPoint(var2);
               this.position = var3;
               Vec3 var4 = mc.player.getEyePosition();
               Vec3 var5 = var3.subtract(var4);
               double var6 = Math.hypot(var5.x, var5.z);
               float var8 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
               float var9 = (float)(-Math.toDegrees(Math.atan2(var5.y, Math.max(var6, amount))));
               var9 = Mth.clamp(var9, TEXT_15, TEXT_16);
               this.aimAssistStepRotation.setOffset(var8, var9);
               this.aimAssistStepRotation.setPosition(var3);
               DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.aimAssistStepRotation, 1, 5);
            }
         }
      }
   }

   private Player findTarget() {
      float var1 = mc.player.getYRot();
      float var2 = mc.player.getXRot();
      Player var3 = null;
      double var4 = amount2;

      for (Player var7 : mc.level.players()) {
         if (this.isValidTarget(var7)) {
            Vec3 var8 = this.getAimPoint(var7);
            Vec3 var9 = var8.subtract(mc.player.getEyePosition());
            double var10 = Math.hypot(var9.x, var9.z);
            float var12 = (float)Math.toDegrees(Math.atan2(-var9.x, var9.z));
            float var13 = (float)(-Math.toDegrees(Math.atan2(var9.y, Math.max(var10, amount3))));
            float var14 = Mth.wrapDegrees(var12 - var1);
            float var15 = Mth.wrapDegrees(var13 - var2);
            double var16 = Math.hypot(var14, var15);
            if (!(var16 > this.fovZakhvata.getValue().floatValue()) && var16 < var4) {
               var4 = var16;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   @Generated
   public CheckboxSetting getIgnoreBots() {
      return this.ignoreBots;
   }

   public AimAssist() {
      super(AIMASSIST, AGRESSIVNO_NAVODIT_CROSSHAIR, Category.COMBAT);
      this.distance = new SliderSetting(DISTANCE, TEXT_5, 1.0F, TEXT_6).setValue4(TEXT_7);
      this.fovZakhvata = new SliderSetting(FOV_ZAKHVATA, TEXT_8, TEXT_9, TEXT_10).setValue4(1.0F);
      this.strengthNavodki = new SliderSetting(STRENGTH_NAVODKI, TEXT_11, TEXT_12, TEXT_13).setValue4(1.0F);
      this.pointPritsela = new MultiChoiceSetting(
         POINT_PRITSELA, new ModuleOption(GOLOVA), new ModuleOption(TELO), new ModuleOption(NOGI)
      );
      this.onlyPriLmb = new CheckboxSetting(ONLY_PRI_LMB, false);
      this.ignoreFriends = new CheckboxSetting(IGNORE_FRIENDS, true);
      this.ignoreBots = new CheckboxSetting(IGNORE_BOTS, true);
      this.throughWalls = new CheckboxSetting(THROUGH_WALLS, true);
      this.boxTarget = new CheckboxSetting(BOX_TARGET, true);
      this.lineKTarget = new CheckboxSetting(LINE_K_TARGET, true);
      this.marker = new CheckboxSetting(MARKER, true);
      this.clientlookCamera = new CheckboxSetting(CLIENTLOOK_CAMERA, true);
      this.color = new ColorSetting(COLOR, false, TEXT_14);
      this.aimAssistStepRotation = new AimAssist.AimAssistStepRotation();
      this.eventListener = this::onPlayerTick;
      this.eventListener2 = this::render;
      this.eventListener3 = this::renderMarker;
      this.eventListener4 = this::onRotation;
      this.eventListener5 = this::onMouseTurn;
      this.addSettings(
         this.distance,
         this.fovZakhvata,
         this.strengthNavodki,
         this.pointPritsela,
         this.onlyPriLmb,
         this.ignoreFriends,
         this.ignoreBots,
         this.throughWalls,
         this.boxTarget,
         this.lineKTarget,
         this.marker,
         this.clientlookCamera,
         this.color
      );
   }

   @Generated
   public SliderSetting getDistance() {
      return this.distance;
   }

   @Generated
   public MultiChoiceSetting getPointPritsela() {
      return this.pointPritsela;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   private void render(WorldRenderEvent var1) {
      if (this.isEnabled() && this.player != null && this.position != null) {
         int var2 = this.color.getValue();
         VertexConsumer var3 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         if (this.boxTarget.getValue()) {
            AABB var4 = this.player.getBoundingBox().inflate(TEXT_23);
            BoxRenderer.renderBox(var1.getPoseStack(), var3, var1.getPosition(), var4.minX, var4.minY, var4.minZ, var4.maxX, var4.maxY, var4.maxZ, var2);
         }

         if (this.lineKTarget.getValue()) {
            Vec3 var5 = var1.getPosition();
            BoxRenderer.addLineNormalized(
               var1.getPoseStack().last(),
               var3,
               (float)(var5.x - var5.x),
               (float)(var5.y - var5.y),
               (float)(var5.z - var5.z),
               (float)(this.position.x - var5.x),
               (float)(this.position.y - var5.y),
               (float)(this.position.z - var5.z),
               var2
            );
         }
      }
   }

   @Generated
   public ColorSetting getColor() {
      return this.color;
   }

   @Generated
   public CheckboxSetting getBoxTarget() {
      return this.boxTarget;
   }

   private boolean canAim() {
      return this.isEnabled() && this.clientlookCamera.getValue() && this.player != null && this.position != null
         ? !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled()
         : false;
   }

   @Generated
   public SliderSetting getStrengthNavodki() {
      return this.strengthNavodki;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   private void renderMarker(Render2DEvent var1) {
      if (this.isEnabled() && this.player != null && this.position != null) {
         if (this.marker.getValue()) {
            Vector2f var2 = WorldToScreen.toScreen(this.position);
            if (var2 != null) {
               int var3 = this.color.getValue();
               int var4 = (int)var2.x;
               int var5 = (int)var2.y;
               var1.getGraphics().fill(var4 - 3, var5 - 3, var4 + 3, var5 + 3, var3);
            }
         }
      }
   }

   private void applyRotation() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().releaseRotation2(this.aimAssistStepRotation);
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   @Generated
   public AimAssist.AimAssistStepRotation getAimAssistStepRotation() {
      return this.aimAssistStepRotation;
   }

   @Generated
   public SliderSetting getFovZakhvata() {
      return this.fovZakhvata;
   }

   private void onRotation(AimAssistRotationEvent var1) {
      if (!this.canAim()) {
         this.enabled3 = false;
         this.time = 0L;
      } else {
         float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = mc.player.getEyePosition(var2);
         Vec3 var4 = this.position.subtract(var3);
         double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
         float var7 = (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
         float var8 = (float)Math.toDegrees(-Math.atan2(var4.y, Math.max(var5, amount4)));
         var8 = Mth.clamp(var8, TEXT_24, TEXT_25);
         long var9 = System.nanoTime();
         RotationManager var11 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
         if (!this.enabled3) {
            this.value = mc.player.getYRot();
            this.value2 = mc.player.getXRot();
            this.enabled3 = true;
            this.time = var9;
         }

         float var12 = (float)(var9 - this.time) * value3;
         this.time = var9;
         var12 = Mth.clamp(var12, 0.0F, TEXT_26);
         float var13 = TEXT_27;
         float var14 = 1.0F - (float)Math.exp(TEXT_28 * var12);
         this.value = this.value + Mth.wrapDegrees(var7 - this.value) * var14;
         this.value2 = this.value2 + (var8 - this.value2) * var14;
         this.value2 = Mth.clamp(this.value2, TEXT_29, TEXT_30);
         var11.getOffset4().set(this.value, this.value2);
         var1.setValue(this.value);
         var1.setValue2(this.value2);
      }
   }

   @Generated
   public CheckboxSetting getThroughWalls() {
      return this.throughWalls;
   }

   @Generated
   public CheckboxSetting getMarker() {
      return this.marker;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }

   @Generated
   public CheckboxSetting getOnlyPriLmb() {
      return this.onlyPriLmb;
   }

   @Override
   public void onDisable() {
      this.player = null;
      this.position = null;
      this.enabled3 = false;
      this.time = 0L;
      this.applyRotation();
   }

   private void onMouseTurn(MouseTurnEvent var1) {
      if (this.canAim()) {
         var1.setEnabled(true);
      }
   }

   @Generated
   public CheckboxSetting getClientlookCamera() {
      return this.clientlookCamera;
   }

   @Generated
   public EventListener<MouseTurnEvent> getEventListener5() {
      return this.eventListener5;
   }

   @Generated
   public EventListener<Render2DEvent> getEventListener3() {
      return this.eventListener3;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   private boolean isValidTarget(Player var1) {
      if (var1 != null && var1 != mc.player && var1.isAlive() && !var1.isSpectator()) {
         if (mc.player.distanceTo(var1) > this.distance.getValue()) {
            return false;
         }

         if (!this.throughWalls.getValue() && !mc.player.hasLineOfSight(var1)) {
            return false;
         }

         DimasikClient var2 = DimasikClient.getDimasikClient();
         return this.ignoreFriends.getValue() && var2.getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name())
            ? false
            : !this.ignoreBots.getValue() || !var2.getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var1);
      } else {
         return false;
      }
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public CheckboxSetting getLineKTarget() {
      return this.lineKTarget;
   }

   @Generated
   public CheckboxSetting getIgnoreFriends() {
      return this.ignoreFriends;
   }

   @Generated
   public EventListener<AimAssistRotationEvent> getEventListener4() {
      return this.eventListener4;
   }

   @Generated
   public EventListener<WorldRenderEvent> getEventListener2() {
      return this.eventListener2;
   }

   private Vec3 getAimPoint(Player var1) {
      AABB var2 = var1.getBoundingBox();
      if (this.pointPritsela.matchesOption(GOLOVA2)) {
         double var9 = (var2.minX + var2.maxX) * TEXT_17;
         double var10 = (var2.minZ + var2.maxZ) * TEXT_18;
         double var7 = var2.maxY - var1.getEyeHeight(var1.getPose()) * TEXT_19;
         return new Vec3(var9, var7, var10);
      } else if (this.pointPritsela.matchesOption(NOGI2)) {
         double var3 = (var2.minX + var2.maxX) * TEXT_20;
         double var5 = (var2.minZ + var2.maxZ) * TEXT_21;
         return new Vec3(var3, var2.minY + TEXT_22, var5);
      } else {
         return var2.getCenter();
      }
   }

   private final class AimAssistStepRotation extends Rotation {
      public final Vector2f offset = new Vector2f();
      public static final float TEXT_1 = -90.0F;
      public static final float TEXT_2 = 90.0F;
      public static final float TEXT_3 = -90.0F;
      public static final float TEXT_4 = 90.0F;

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         return this.limitStep(var1, var2, AimAssist.this.strengthNavodki.getValue());
      }

      @Override
      public Vector2f computeAimStep(Vector2f var1, Vector2f var2) {
         return this.limitStep(var1, var2, AimAssist.this.strengthNavodki.getValue());
      }

      @Override
      public Vector2f getRotationOffset() {
         return new Vector2f(this.offset);
      }

      public AimAssistStepRotation() {
         super(Vec3.ZERO);
      }

      public Vector2f limitStep(Vector2f var1, Vector2f var2, float var3) {
         float var4 = Mth.wrapDegrees(var2.x - var1.x);
         float var5 = var2.y - var1.y;
         double var6 = Math.hypot(var4, var5);
         if (!(var6 <= var3) && var6 != 0.0) {
            float var8 = var3 / (float)var6;
            return new Vector2f(var1.x + var4 * var8, Mth.clamp(var1.y + var5 * var8, TEXT_3, TEXT_4));
         } else {
            return new Vector2f(var2.x, Mth.clamp(var2.y, TEXT_1, TEXT_2));
         }
      }

      public void setOffset(float var1, float var2) {
         this.offset.set(var1, var2);
      }
   }
}
