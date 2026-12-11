package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RotationManager;
import dev.dimasik.client.system.MouseTurnEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.AimAssistRotationEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class AimingItems extends Module {
   private final ItemListSetting elementy;
   private ItemEntity itemEntity;
   private float value;
   private float value2;
   private boolean enabled3;
   private long time;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<AimAssistRotationEvent> eventListener2;
   private final EventListener<MouseTurnEvent> eventListener3;
   private static final String AIMINGITEMS = "AimingItems";
   private static final String TEXT_12 = "Автоматически прицеливается на ценные предметы";
   private static final String ELEMENTY = "Элементы";
   private static final String SHARY = "Шары";
   private static final String ELYTRA = "Элитра";
   private static final String CHARKI = "Чарки";
   private static final String OSKOLKI = "Осколки";
   private static final String AURY = "Ауры";
   private static final String SHARY2 = "Шары";
   private static final String OSKOLKI2 = "Осколки";
   private static final String OSKOLOK = "Осколок";
   private static final String ELYTRA2 = "Элитра";
   private static final String CHARKI2 = "Чарки";
   private static final String AURY2 = "Ауры";
   private static final float value3 = 1.0E-9F;
   private static final float TEXT_22 = 0.05F;
   private static final float TEXT_32 = -7.5F;
   private static final float TEXT_42 = -90.0F;
   private static final float TEXT_5 = 90.0F;
   private static final String AURA_OKHOTNIKA = "Аура Охотника";
   private static final String AURA_TVERDOSTI_BRONI = "Аура Твёрдости Брони";
   private static final String AURA_TELEPORTATSII = "Аура Телепортации";
   private static final String AURA_BOGACHA = "Аура Богача";
   private static final String AURA_ZASCHITY_OT = "Аура Защиты От Падения";
   private static final double TEXT_6 = 2.0;
   private static final double TEXT_7 = 90.0;

   @Override
   public void onDisable() {
      this.reset();
   }

   private boolean isAimingItem(ItemStack var1, String var2) {
      return var1.is(Items.SUNFLOWER) && var2.contains(AURA_OKHOTNIKA)
         || var1.is(Items.CLAY_BALL) && var2.contains(AURA_TVERDOSTI_BRONI)
         || var1.is(Items.POPPED_CHORUS_FRUIT) && var2.contains(AURA_TELEPORTATSII)
         || var1.is(Items.GOLD_NUGGET) && var2.contains(AURA_BOGACHA)
         || var1.is((Item)Items.DYE.white()) && var2.contains(AURA_ZASCHITY_OT);
   }

   public void onTick(PlayerTickEvent var1) {
      LocalPlayer var2 = mc.player;
      ClientLevel var3 = mc.level;
      if (var2 != null && var3 != null) {
         this.itemEntity = null;

         for (Entity var5 : var3.entitiesForRendering()) {
            if (var5 instanceof ItemEntity var6 && !var6.isRemoved()) {
               ItemStack var7 = var6.getItem();
               String var8 = var7.getHoverName().getString();
               boolean var9 = this.elementy.isOptionEnabled(SHARY2) && var7.is(Items.PLAYER_HEAD);
               boolean var10 = this.elementy.isOptionEnabled(OSKOLKI2) && var8.contains(OSKOLOK);
               boolean var11 = this.elementy.isOptionEnabled(ELYTRA2) && var7.is(Items.ELYTRA);
               boolean var12 = this.elementy.isOptionEnabled(CHARKI2) && var7.is(Items.ENCHANTED_GOLDEN_APPLE);
               boolean var13 = this.elementy.isOptionEnabled(AURY2) && this.isAimingItem(var7, var8);
               if (var9 || var10 || var11 || var12 || var13) {
                  this.itemEntity = var6;
               }
            }
         }

         if (!this.shouldAim()) {
            this.reset();
         }
      } else {
         this.reset();
      }
   }

   private void onMouseTurn(MouseTurnEvent var1) {
      if (this.shouldAim()) {
         var1.setEnabled(true);
      }
   }

   public AimingItems() {
      super(AIMINGITEMS, TEXT_12, Category.MISC);
      this.elementy = new ItemListSetting(
         ELEMENTY,
         new ModuleOption(SHARY, true),
         new ModuleOption(ELYTRA, true),
         new ModuleOption(CHARKI, true),
         new ModuleOption(OSKOLKI, true),
         new ModuleOption(AURY, true)
      );
      this.eventListener = this::onTick;
      this.eventListener2 = this::aim;
      this.eventListener3 = this::onMouseTurn;
      this.addSettings(this.elementy);
   }

   private UVPair computeUv(LocalPlayer var1, Entity var2, float var3) {
      Vec3 var4 = var1.getEyePosition(var3);
      Vec3 var5 = var2.getPosition(var3);
      double var6 = var5.x;
      double var8 = var5.y + var2.getBbHeight() / TEXT_6;
      double var10 = var5.z;
      double var12 = var6 - var4.x;
      double var14 = var8 - var4.y;
      double var16 = var10 - var4.z;
      double var18 = Math.sqrt(var12 * var12 + var16 * var16);
      float var20 = (float)(Math.toDegrees(Math.atan2(var16, var12)) - TEXT_7);
      float var21 = (float)(-Math.toDegrees(Math.atan2(var14, var18)));
      return new UVPair(var20, var21);
   }

   private boolean shouldAim() {
      if (mc.player != null
         && mc.level != null
         && !mc.isPaused()
         && this.itemEntity != null
         && !this.itemEntity.isRemoved()
         && this.itemEntity.level() == mc.level) {
         Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         return (var1 == null || var1.getEntity() == null) && !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
      } else {
         return false;
      }
   }

   private void aim(AimAssistRotationEvent var1) {
      if (!this.shouldAim()) {
         this.reset();
      } else {
         LocalPlayer var2 = mc.player;
         float var3 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         UVPair var4 = this.computeUv(var2, this.itemEntity, var3);
         RotationManager var5 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
         long var6 = System.nanoTime();
         if (!this.enabled3) {
            this.value = var5.getActiveRotation() != null ? var5.getOffset4().x : var2.getYRot();
            this.value2 = var5.getActiveRotation() != null ? var5.getOffset4().y : var2.getXRot();
            this.enabled3 = true;
            this.time = var6;
         }

         float var8 = Mth.clamp((float)(var6 - this.time) * value3, 0.0F, TEXT_22);
         this.time = var6;
         float var9 = 1.0F - (float)Math.exp(TEXT_32 * var8);
         this.value = this.value + Mth.wrapDegrees(var4.u() - this.value) * var9;
         this.value2 = this.value2 + (var4.v() - this.value2) * var9;
         this.value2 = Mth.clamp(this.value2, TEXT_42, TEXT_5);
         var2.setYRot(this.value);
         var2.setXRot(this.value2);
         var2.yRotO = this.value;
         var2.xRotO = this.value2;
         var5.getOffset4().set(this.value, this.value2);
         var5.getOffset5().set(this.value, this.value2);
         var1.setValue(this.value);
         var1.setValue2(this.value2);
      }
   }

   private void reset() {
      this.itemEntity = null;
      this.enabled3 = false;
      this.time = 0L;
   }
}
