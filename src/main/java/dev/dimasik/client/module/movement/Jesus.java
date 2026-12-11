package dev.dimasik.client.module.movement;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.MotionEvent;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AimTargetEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class Jesus extends Module {
   private final MultiChoiceSetting mode;
   private final ItemListSetting dopolneniya;
   private final SliderSetting intervalBustov;
   private final SliderSetting strengthAutoBusta;
   private final SliderSetting dlitelnostBusta;
   private final SliderSetting antiflag;
   private long time;
   private long time2;
   private float value;
   private long time3;
   private boolean enabled3;
   private Boolean booleanValue;
   private long time4;
   private float value2;
   private float value3;
   private int count;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<MotionEvent> eventListener3;
   private final EventListener<AimTargetEvent> eventListener4;
   private static final String JESUS = "Jesus";
   private static final String KHODBA_VODE = "Ходьба по воде";
   private static final String MODE = "Mode";
   private static final String METAHVH = "MetaHvH";
   private static final String DOPOLNENIYA = "Дополнения";
   private static final String AUTO_BUST = "Авто буст";
   private static final String INTERVAL_BUSTOV = "Интервал бустов";
   private static final float TEXT_110 = 1200.0F;
   private static final float TEXT_210 = 800.0F;
   private static final float TEXT_310 = 2000.0F;
   private static final float TEXT_42 = 50.0F;
   private static final String STRENGTH_AUTO_BUSTA = "Сила авто буста";
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 0.05F;
   private static final float TEXT_7 = 1.5F;
   private static final float TEXT_8 = 0.01F;
   private static final String DLITELNOST_BUSTA = "Длительность буста";
   private static final float TEXT_9 = 300.0F;
   private static final float TEXT_10 = 200.0F;
   private static final float TEXT_11 = 1000.0F;
   private static final float TEXT_12 = 50.0F;
   private static final String ANTIFLAG = "Антифлаг";
   private static final float TEXT_13 = 4000.0F;
   private static final float TEXT_14 = 2000.0F;
   private static final float TEXT_15 = 15000.0F;
   private static final float TEXT_16 = 500.0F;
   private static final String MINECRAFT_GENERIC_ARMOR = "minecraft:generic.armor";
   private static final String MINECRAFT_ARMOR = "minecraft:armor";
   private static final String GENERIC_ARMOR = "generic.armor";
   private static final double TEXT_17 = 3.5;
   private static final String MINECRAFT_GENERIC_ARMOR2 = "minecraft:generic.armor_toughness";
   private static final String MINECRAFT_ARMOR_TOUGHNESS = "minecraft:armor_toughness";
   private static final String GENERIC_ARMOR_TOUGHNESS = "generic.armor_toughness";
   private static final double TEXT_18 = 3.0;
   private static final String MINECRAFT_GENERIC_ATTACK = "minecraft:generic.attack_damage";
   private static final String MINECRAFT_ATTACK_DAMAGE = "minecraft:attack_damage";
   private static final String GENERIC_ATTACK_DAMAGE = "generic.attack_damage";
   private static final double TEXT_19 = 3.0;
   private static final String MINECRAFT_GENERIC_MOVEMENT = "minecraft:generic.movement_speed";
   private static final String MINECRAFT_MOVEMENT_SPEED = "minecraft:movement_speed";
   private static final String GENERIC_MOVEMENT_SPEED = "generic.movement_speed";
   private static final double TEXT_20 = 0.1;
   private static final String MINECRAFT_GENERIC_MOVEMENT2 = "minecraft:generic.movement_speed";
   private static final String MINECRAFT_MOVEMENT_SPEED2 = "minecraft:movement_speed";
   private static final String GENERIC_MOVEMENT_SPEED2 = "generic.movement_speed";
   private static final float TEXT_21 = 2.1F;
   private static final long TEXT_22 = 30L;
   private static final float TEXT_23 = 0.36F;
   private static final float TEXT_24 = 0.2F;
   private static final float TEXT_25 = 0.15F;
   private static final float TEXT_26 = 1.25F;
   private static final float TEXT_27 = 0.8F;
   private static final String AUTO_BUST2 = "Авто буст";
   private static final long TEXT_28 = 1500L;
   private static final double TEXT_29 = 0.25;
   private static final long TEXT_30 = 30L;
   private static final float TEXT_31 = 0.25F;
   private static final float TEXT_32 = 0.9445F;
   private static final float TEXT_33 = 1.012F;
   private static final float TEXT_34 = 0.595F;
   private static final float TEXT_35 = 0.2F;
   private static final float TEXT_36 = 0.15F;
   private static final float TEXT_37 = 1.25F;
   private static final String METAHVH2 = "MetaHvH";
   private static final double TEXT_38 = -0.01;
   private static final String METAHVH3 = "MetaHvH";
   private static final double TEXT_39 = 0.3F;
   private static final String SMOOTH = "Smooth";
   private static final String METAHVH4 = "MetaHvH";
   private static final double TEXT_40 = -0.01;
   private static final double TEXT_41 = 0.1;
   private static final double amount = 1.0E-4;
   private static final String ATTRIBUTEMODIFIERS = "AttributeModifiers";
   private static final String ATTRIBUTENAME = "AttributeName";
   private static final String AMOUNT = "Amount";
   private static final String OPERATION = "Operation";
   private static final String AUTO_BUST3 = "Авто буст";
   private static final String AUTO_BUST4 = "Авто буст";
   private static final String AUTO_BUST5 = "Авто буст";
   private static final String AUTO_BUST6 = "Авто буст";

   private boolean hasBoots() {
      ItemStack var1 = mc.player.getItemBySlot(EquipmentSlot.FEET);
      return var1 != null && !var1.isEmpty();
   }

   private void update() {
      if (!this.dopolneniya.isOptionEnabled(AUTO_BUST2) || this.hasDolphinsGrace()) {
         this.value = 0.0F;
      } else if (this.count <= 0) {
         long var1 = System.currentTimeMillis();
         if (this.isCooldownActive(var1)) {
            this.value = 0.0F;
         } else {
            long var3 = this.enabled3 ? TEXT_28 : this.intervalBustov.getValue().longValue();
            if (var1 - this.time >= var3) {
               this.time = var1;
               this.time2 = var1 + this.dlitelnostBusta.getValue().longValue();
               this.value = this.strengthAutoBusta.getValue();
               this.enabled3 = false;
            }

            if (this.time2 > 0L && var1 >= this.time2) {
               this.value = 0.0F;
            }
         }
      }
   }

   private boolean isInWater() {
      BlockPos var1 = mc.player.blockPosition();
      return mc.level.getBlockState(var1).is(Blocks.WATER);
   }

   private void onMotion(MotionEvent var1, double var2) {
      if (!RotationUtil.hasMovementInput()) {
         this.applyMotion(var1, 0.0, 0.0);
      } else {
         RotationUtil.applyMotion(var2);
         Vec3 var4 = mc.player.getDeltaMovement();
         this.applyMotion(var1, var4.x, var4.z);
      }
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (mc.player != null) {
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.time3 = System.currentTimeMillis();
            this.value = 0.0F;
            this.count = 5;
            this.enabled3 = true;
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.hasBoots()) {
            boolean var2 = this.isInWater() && this.mode.matchesOption(METAHVH2) && this.canWalkOnWater() && !mc.player.isSwimming();
            if (var2) {
               this.update();
               this.setVerticalMotion(TEXT_38);
            }

            this.setJump(var2);
         }
      }
   }

   private boolean canWalkOnWater() {
      MobEffectInstance var1 = mc.player.getEffect(MobEffects.SLOWNESS);
      int var2 = var1 != null ? var1.getAmplifier() + 1 : 0;
      return var2 < 4;
   }

   private boolean isCooldownActive(long var1) {
      long var3 = this.antiflag.getValue().longValue();
      return var3 > 0L && var1 - this.time3 < var3;
   }

   private List<Jesus.AttributeModifierEntry> collectModifiers(ItemStack var1) {
      ArrayList var2 = new ArrayList();
      if (var1 != null && !var1.isEmpty()) {
         ItemAttributeModifiers var3 = (ItemAttributeModifiers)var1.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (var3 != null) {
            for (Entry var5 : var3.modifiers()) {
               String var6 = var5.attribute().unwrapKey().map(var0 -> var0.identifier().toString()).orElse("");
               var2.add(new Jesus.AttributeModifierEntry(var6, var5.modifier().amount(), this.getOperationIndex(var5.modifier().operation())));
            }
         }

         CustomData var7 = (CustomData)var1.get(DataComponents.CUSTOM_DATA);
         if (var7 != null) {
            this.readModifiers(var7.copyTag(), var2);
         }

         return var2;
      } else {
         return var2;
      }
   }

   private float getEffectMultiplier(Holder<MobEffect> var1, float var2) {
      MobEffectInstance var3 = mc.player.getEffect(var1);
      return var3 != null ? var2 * (var3.getAmplifier() + 1) : 0.0F;
   }

   private void readModifiers(CompoundTag var1, List<Jesus.AttributeModifierEntry> var2) {
      Optional var3 = var1.getList(ATTRIBUTEMODIFIERS);
      if (!var3.isEmpty()) {
         for (Tag var5 : (ListTag)var3.get()) {
            if (var5 instanceof CompoundTag var6) {
               String var7 = var6.getString(ATTRIBUTENAME).orElse("");
               double var8 = var6.getDouble(AMOUNT).orElse(0.0);
               int var10 = var6.getInt(OPERATION).orElse(0);
               var2.add(new Jesus.AttributeModifierEntry(var7, var8, var10));
            }
         }
      }
   }

   private float getOffhandSpeed() {
      ItemStack var1 = mc.player.getOffhandItem();
      if (var1.isEmpty()) {
         return 0.0F;
      }

      for (Jesus.AttributeModifierEntry var3 : this.collectModifiers(var1)) {
         if (var3.matchesName(MINECRAFT_GENERIC_MOVEMENT, MINECRAFT_MOVEMENT_SPEED, GENERIC_MOVEMENT_SPEED)) {
            return switch (var3.operation()) {
               case 0 -> (float)(var3.amount() / TEXT_20);
               case 1, 2 -> (float)var3.amount();
               default -> 0.0F;
            };
         }
      }

      return 0.0F;
   }

   private void onAimTarget(AimTargetEvent var1) {
      if (mc.player != null && mc.level != null) {
         boolean var2 = this.isInWater() && this.mode.matchesOption(METAHVH4) && this.canWalkOnWater() && !mc.player.isSwimming();
         if (var2) {
            this.update();
            this.setVerticalMotion(TEXT_40);
         }

         this.setJump(var2);
      }
   }

   private void handleMotion(MotionEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.isInWater() && this.mode.matchesOption(METAHVH3) && this.canWalkOnWater() && !mc.player.isSwimming()) {
            double var2 = this.getMotion();
            if (var2 == TEXT_39 && !this.hasDolphinsGrace()) {
               this.applyMotion(var1, 0.0, 0.0);
            }

            Aura var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
            if (mc.options.keyUp.isDown() && var4 != null && var4.getEntity() != null && var4.getTypeRotatsii().matchesOption(SMOOTH)) {
               double[] var5 = this.getWaterOffset(var4.getEntity());
               this.applyMotion(var1, var5[0] * var2, var5[1] * var2);
            } else {
               this.onMotion(var1, var2);
            }
         }
      }
   }

   private float getSpeedBonus() {
      ItemStack var1 = mc.player.getItemBySlot(EquipmentSlot.HEAD);
      if (var1 != null && !var1.isEmpty()) {
         for (Jesus.AttributeModifierEntry var3 : this.collectModifiers(var1)) {
            if (var3.matchesName(MINECRAFT_GENERIC_MOVEMENT2, MINECRAFT_MOVEMENT_SPEED2, GENERIC_MOVEMENT_SPEED2) && var3.amount() < 0.0) {
               return (float)Math.abs(var3.amount());
            }
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   private int getOperationIndex(Operation var1) {
      return switch (var1) {
         case ADD_VALUE -> 0;
         case ADD_MULTIPLIED_BASE -> 1;
         case ADD_MULTIPLIED_TOTAL -> 2;
         default -> throw new MatchException(null, null);
      };
   }

   private boolean isWaterHead(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         boolean var2 = false;
         boolean var3 = false;
         boolean var4 = false;

         for (Jesus.AttributeModifierEntry var6 : this.collectModifiers(var1)) {
            if (var6.matchesName(MINECRAFT_GENERIC_ARMOR, MINECRAFT_ARMOR, GENERIC_ARMOR) && var6.amount() == TEXT_17) {
               var2 = true;
            }

            if (var6.matchesName(MINECRAFT_GENERIC_ARMOR2, MINECRAFT_ARMOR_TOUGHNESS, GENERIC_ARMOR_TOUGHNESS) && var6.amount() == TEXT_18) {
               var3 = true;
            }

            if (var6.matchesName(MINECRAFT_GENERIC_ATTACK, MINECRAFT_ATTACK_DAMAGE, GENERIC_ATTACK_DAMAGE) && var6.amount() == TEXT_19) {
               var4 = true;
            }
         }

         return var2 && var3 && var4;
      } else {
         return false;
      }
   }

   private void setJump(boolean var1) {
      if (mc.options == null) {
         this.booleanValue = null;
      } else {
         if (var1) {
            if (this.booleanValue == null) {
               this.booleanValue = mc.options.keyJump.isDown();
            }

            mc.options.keyJump.setDown(true);
         } else if (this.booleanValue != null) {
            mc.options.keyJump.setDown(this.booleanValue);
            this.booleanValue = null;
         }
      }
   }

   private double[] getWaterOffset(LivingEntity var1) {
      if (var1 == null) {
         return new double[]{0.0, 0.0};
      }

      double var2 = TEXT_41;
      float var4 = var1.getYRot();
      double var5 = Math.toRadians(var4);
      double var7 = var1.getX() - Math.sin(var5) * var2;
      double var9 = var1.getZ() + Math.cos(var5) * var2;
      double var11 = var7 - mc.player.getX();
      double var13 = var9 - mc.player.getZ();
      double var15 = Math.hypot(var11, var13);
      return var15 < amount ? new double[]{0.0, 0.0} : new double[]{var11 / var15, var13 / var15};
   }

   private double getMotion() {
      long var1 = System.currentTimeMillis();
      if (this.isCooldownActive(var1)) {
         return this.getWaveHeight();
      }

      if (this.count > 0) {
         this.count--;
         return TEXT_29;
      }

      this.update();
      if (this.hasDolphinsGrace()) {
         return this.getWaveHeight();
      }

      if (var1 - this.time4 >= TEXT_30) {
         this.value2 = this.getOffhandSpeed();
         this.value3 = this.getSpeedBonus();
         this.time4 = var1;
      }

      float var3 = TEXT_31;
      if (var1 < this.time2) {
         float var4 = this.value;
         MobEffectInstance var5 = mc.player.getEffect(MobEffects.SPEED);
         if (var5 != null && var5.getAmplifier() >= 2) {
            var4 *= TEXT_32;
         }

         var4 *= TEXT_33 + this.value2 * TEXT_34;
         var4 += var4 * this.getEffectMultiplier(MobEffects.SPEED, TEXT_35);
         var4 -= var4 * this.getEffectMultiplier(MobEffects.SLOWNESS, TEXT_36);
         var4 -= var4 * this.value3 * TEXT_37;
         return var3 + var4;
      } else {
         return var3;
      }
   }

   public Jesus() {
      super(JESUS, KHODBA_VODE, Category.MOVEMENT);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(METAHVH));
      this.dopolneniya = new ItemListSetting(DOPOLNENIYA, new ModuleOption(AUTO_BUST, false));
      this.intervalBustov = new SliderSetting(INTERVAL_BUSTOV, TEXT_110, TEXT_210, TEXT_310).setValue4(TEXT_42).visibleWhen(() -> this.dopolneniya.isOptionEnabled(AUTO_BUST6));
      this.strengthAutoBusta = new SliderSetting(STRENGTH_AUTO_BUSTA, TEXT_5, TEXT_6, TEXT_7).setValue4(TEXT_8).visibleWhen(() -> this.dopolneniya.isOptionEnabled(AUTO_BUST5));
      this.dlitelnostBusta = new SliderSetting(DLITELNOST_BUSTA, TEXT_9, TEXT_10, TEXT_11).setValue4(TEXT_12).visibleWhen(() -> this.dopolneniya.isOptionEnabled(AUTO_BUST4));
      this.antiflag = new SliderSetting(ANTIFLAG, TEXT_13, TEXT_14, TEXT_15).setValue4(TEXT_16).visibleWhen(() -> this.dopolneniya.isOptionEnabled(AUTO_BUST3));
      this.eventListener = this::handlePacket;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::handleMotion;
      this.eventListener4 = this::onAimTarget;
      this.addSettings(this.mode, this.dopolneniya, this.strengthAutoBusta, this.dlitelnostBusta, this.intervalBustov, this.antiflag);
   }

   private boolean hasDolphinsGrace() {
      return mc.player.hasEffect(MobEffects.DOLPHINS_GRACE);
   }

   @Override
   public void onDisable() {
      this.setJump(false);
      this.value = 0.0F;
      this.time4 = 0L;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      super.onDisable();
   }

   private void setVerticalMotion(double var1) {
      Vec3 var3 = mc.player.getDeltaMovement();
      mc.player.setDeltaMovement(var3.x, var1, var3.z);
   }

   private float getWaveHeight() {
      if (this.hasDolphinsGrace()) {
         return TEXT_21;
      }

      long var1 = System.currentTimeMillis();
      if (var1 - this.time4 >= TEXT_22) {
         this.value2 = this.getOffhandSpeed();
         this.value3 = this.getSpeedBonus();
         this.time4 = var1;
      }

      float var3 = TEXT_23;
      var3 *= 1.0F + this.value2;
      var3 += var3 * this.getEffectMultiplier(MobEffects.SPEED, TEXT_24);
      var3 -= var3 * this.getEffectMultiplier(MobEffects.SLOWNESS, TEXT_25);
      var3 -= var3 * this.value3 * TEXT_26;
      if (this.value == 0.0F) {
         ItemStack var4 = mc.player.getItemBySlot(EquipmentSlot.HEAD);
         if (this.isWaterHead(var4)) {
            var3 *= TEXT_27;
         }
      }

      return var3;
   }

   private void applyMotion(MotionEvent var1, double var2, double var4) {
      Vec3 var6 = mc.player.getDeltaMovement();
      mc.player.setDeltaMovement(var2, var6.y, var4);
      Vec3 var7 = var1.getPosition();
      var1.setPosition3(new Vec3(var2, var7.y, var4));
   }

   private record AttributeModifierEntry(String name, double amount, int operation) {
      public boolean matchesName(String... var1) {
         String var2 = this.name == null ? "" : this.name.toLowerCase(Locale.ROOT);

         for (String var6 : var1) {
            String var7 = var6.toLowerCase(Locale.ROOT);
            if (var2.equals(var7) || var2.endsWith(":" + var7) || var2.endsWith("." + var7)) {
               return true;
            }
         }

         return false;
      }
   }
}
