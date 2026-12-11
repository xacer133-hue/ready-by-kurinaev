package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.PlayerPositionEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.RotationManager;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.TrapRegistry;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class TargetPearl extends Module {
   private static final int TEXT_110 = 320;
   private static final double TEXT_210 = 0.03;
   private static final double TEXT_310 = 0.99;
   private static final double TEXT_410 = 0.8;
   private static final double TEXT_5 = 1.5;
   private static final double TEXT_6 = 0.1;
   private static final float value3 = (float) (Math.PI / 180.0);
   private static final double TEXT_7 = 0.42;
   private static final double TEXT_8 = 1.75;
   private static final double TEXT_9 = 16.0;
   private static final double TEXT_10 = 0.3;
   private final CheckboxSetting onlyZaTargetom;
   private final SliderSetting pamyatTargeta;
   private final SliderSetting minimalnayaDistance;
   private final CheckboxSetting kompensirovatPryzhkom;
   private final CheckboxSetting neThrowEntiti;
   private final CheckboxSetting uchityvatVodu;
   private final CheckboxSetting autoLovushka;
   private final MultiChoiceSetting typeLovushki;
   private final Set<Integer> integerSet;
   private final Set<Integer> integerSet2;
   private UUID uUID;
   private long time;
   private boolean enabled4;
   private boolean enabled5;
   private int count;
   private Vec3 position2;
   private int count2;
   private boolean enabled6;
   private Vec3 position3;
   private UUID uUID2;
   private long time2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerPositionEvent> eventListener3;
   private static final String TARGETPEARL = "TargetPearl";
   private static final String KIDAET_PERL_TRAEKTORIYU = "Кидает пёрл в траекторию чужого эндер жемчуга";
   private static final String ONLY_ZA_TARGETOM = "Только за таргетом";
   private static final String PAMYAT_TARGETA = "Память таргета";
   private static final float TEXT_11 = 12.0F;
   private static final float TEXT_12 = 30.0F;
   private static final String MINIMALNAYA_DISTANCE = "Минимальная дистанция";
   private static final float TEXT_13 = 10.0F;
   private static final float TEXT_14 = 8.0F;
   private static final float TEXT_15 = 20.0F;
   private static final String KOMPENSIROVAT_PRYZHKOM = "Компенсировать прыжком";
   private static final String NE_THROW_ENTITI = "Не кидать в энтити";
   private static final String UCHITYVAT_VODU = "Учитывать воду";
   private static final String AUTO_LOVUSHKA = "Авто ловушка";
   private static final String TYPE_LOVUSHKI = "Тип ловушки";
   private static final String ENDER_LOVUSHKA = "Эндер Ловушка";
   private static final String LOVUSHKA = "Ловушка";
   private static final String LYUBAYA = "Любая";
   private static final int count3 = Integer.MAX_VALUE;
   private static final double TEXT_16 = 0.35;
   private static final String LEGITNYY = "Легитный";
   private static final long TEXT_17 = 4000L;
   private static final double TEXT_18 = 25.0;
   private static final long TEXT_19 = 1500L;
   private static final float TEXT_20 = 6.0F;
   private static final double TEXT_21 = 0.5;
   private static final float TEXT_22 = -90.0F;
   private static final float TEXT_23 = 90.0F;
   private static final String ENDER = "ender";
   private static final String TRAP = "trap";
   private static final String ENDER_LOVUSHKA2 = "Эндер Ловушка";
   private static final String LOVUSHKA2 = "Ловушка";
   private static final String S = "\\s+";
   private static final String TEXT_24 = " ";
   private static final String ENDER_LOVUSHKA3 = "эндер ловушка";
   private static final String ENDER2 = "ender";
   private static final String LOVUSHKA3 = "ловушка";
   private static final String TRAP2 = "trap";
   private static final double TEXT_25 = 0.25;
   private static final float TEXT_26 = 25.0F;
   private static final float TEXT_27 = 25.0F;
   private static final float TEXT_28 = 0.35F;
   private static final float TEXT_29 = 25.0F;
   private static final float TEXT_30 = 25.0F;
   private static final float TEXT_31 = 0.35F;
   private static final float TEXT_32 = -70.0F;
   private static final float TEXT_33 = 70.0F;
   private static final float TEXT_34 = -70.0F;
   private static final float TEXT_35 = 70.0F;
   private static final float TEXT_36 = -90.0F;
   private static final float TEXT_37 = 90.0F;
   private static final float TEXT_38 = -90.0F;
   private static final float TEXT_39 = 90.0F;
   private static final float TEXT_40 = -0.6F;
   private static final float TEXT_41 = 0.6F;
   private static final float TEXT_42 = 0.1F;
   private static final float TEXT_43 = 0.05F;
   private static final double TEXT_44 = 1.75;
   private static final double TEXT_45 = 3.5;
   private static final float TEXT_46 = -90.0F;
   private static final float TEXT_47 = 90.0F;
   private static final double amount2 = 1.0E-4;
   private static final double TEXT_48 = 3.0;
   private static final double TEXT_49 = 2.0;
   private static final double TEXT_50 = 0.8;
   private static final double TEXT_51 = 0.99;
   private static final double TEXT_52 = -0.03;
   private static final double TEXT_53 = 0.1;
   private static final float value4 = (float) (Math.PI / 180.0);
   private static final float value5 = (float) (Math.PI / 180.0);
   private static final double TEXT_54 = 1.5;
   private static final double TEXT_55 = 0.1;
   private static final double TEXT_56 = 0.8;
   private static final double TEXT_57 = 0.99;
   private static final double TEXT_58 = -0.03;
   private static final double TEXT_59 = 1.3;
   private static final double amount3 = Double.MAX_VALUE;
   private static final double TEXT_60 = 0.3;
   private static final double amount4 = 1.0E-4;
   private static final double TEXT_61 = 3.0;
   private static final double TEXT_62 = 2.0;
   private static final double TEXT_63 = 256.0;
   private static final double TEXT_64 = 256.0;
   private static final double amount5 = 1.0E-4;
   private static final double TEXT_65 = 6.0;
   private static final double TEXT_66 = 4.0;
   private static final double TEXT_67 = 64.0;
   private static final float TEXT_68 = 1000.0F;
   private static final double TEXT_69 = 0.1;
   private static final double TEXT_70 = 0.42;

   private boolean isPearlNear(ThrownEnderpearl var1, LivingEntity var2) {
      Vec3 var3 = var1.position();
      Vec3 var4 = var1.getDeltaMovement();
      if (var2.distanceToSqr(var3) <= TEXT_64) {
         return true;
      }

      if (var4.lengthSqr() < amount5) {
         return false;
      }

      Vec3 var5 = var3.subtract(var4.normalize().scale(Math.min(TEXT_65, var4.length() * TEXT_66)));
      return var2.distanceToSqr(var5) <= TEXT_67;
   }

   private void reset() {
      this.releaseJump();
      this.setAuraEnabled(false);
      this.enabled4 = false;
      this.count = -1;
      this.position2 = null;
      this.count2 = 0;
   }

   private void tick() {
      this.count2++;
      if (this.uchityvatVodu.getValue() && this.isInWater()) {
         this.reset();
      } else if (mc.player.onGround()) {
         this.jump();
         if (this.count2 > 6) {
            this.reset();
         }
      } else {
         this.releaseJump();
         Vec3 var1 = this.position2;
         if (mc.level.getEntity(this.count) instanceof ThrownEnderpearl var3) {
            Vec3 var4 = this.simulatePearl(var3);
            if (var4 != null) {
               var1 = var4;
            }
         }

         TargetPearl.TargetPearlSettings var5 = this.findBestAngle(this.getEyePosition(), this.getMotion(false), var1);
         if (var5 == null) {
            var5 = this.calculateSettings(var1);
         }

         if (var5 == null) {
            this.reset();
         } else {
            this.enabled4 = false;
            this.count = -1;
            this.position2 = null;
            this.throwPearl(var1, var5.value, var5.value2);
         }
      }
   }

   private boolean isValidPearl(ThrownEnderpearl var1) {
      Entity var2 = this.resolveOwner(var1);
      if (var2 == mc.player) {
         return false;
      } else if (var2 != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var2.getName().getString())) {
         return false;
      } else if (!this.onlyZaTargetom.getValue()) {
         return true;
      } else {
         LivingEntity var3 = this.getTarget();
         if (var3 == null) {
            return false;
         } else {
            return var2 == null ? this.isPearlNear(var1, var3) : var2 == var3 || var2.getUUID().equals(var3.getUUID());
         }
      }
   }

   private Entity resolveOwner(ThrownEnderpearl var1) {
      Entity var2 = var1.getOwner();
      if (var2 != null) {
         return var2;
      }

      Vec3 var3 = var1.position();
      Vec3 var4 = var1.getDeltaMovement();
      Vec3 var5 = var4.lengthSqr() < amount4 ? var3 : var3.subtract(var4.normalize().scale(Math.min(TEXT_61, var4.length() * TEXT_62)));
      Player var6 = null;
      double var7 = TEXT_63;

      for (Player var10 : mc.level.players()) {
         if (var10 != mc.player && var10.isAlive()) {
            double var11 = var10.distanceToSqr(var5);
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }
      }

      return var6;
   }

   private void reset39() {
      this.enabled6 = false;
      this.position3 = null;
      this.uUID2 = null;
      this.time2 = 0L;
   }

   private TargetPearl.TargetPearlSettings calculateSettings(Vec3 var1) {
      Vec3 var2 = this.getEyePosition();
      Vec3 var3 = var1.subtract(var2);
      float var4 = (float)Math.toDegrees(Math.atan2(-var3.x, var3.z));
      double var5 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      float var7 = (float)(-Math.toDegrees(Math.atan2(var3.y, var5)));
      TargetPearl.TargetPearlSettings var8 = null;

      for (float var9 = var7 - TEXT_26; var9 <= var7 + TEXT_27; var9 += TEXT_28) {
         TargetPearl.TargetPearlSettings var10 = this.createSettings(var2, this.getMotion(false), var1, var4, var9);
         if (var10 != null && (!this.neThrowEntiti.getValue() || !var10.enabled2) && (var8 == null || var10.amount < var8.amount)) {
            var8 = var10;
         }
      }

      if (var8 != null) {
         return var8.withPrediction(false);
      }

      for (float var11 = var7 - TEXT_29; var11 <= var7 + TEXT_30; var11 += TEXT_31) {
         TargetPearl.TargetPearlSettings var12 = this.createSettings(var2, this.getMotion(false), var1, var4, var11);
         if (var12 != null && (var8 == null || var12.amount < var8.amount)) {
            var8 = var12;
         }
      }

      return var8 == null ? null : var8.withPrediction(false);
   }

   private boolean usePearl(int var1) {
      if (InventorySlots.isHotbarSlot(var1)) {
         int var3 = mc.player.getInventory().selected;
         InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(var1));
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(var3);
         return true;
      } else {
         int var2 = mc.player.getInventory().selected;
         InventorySlots.clickSlot(8, var1);
         InventorySlots.setSelectedSlot(8);
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(var2);
         InventorySlots.clickSlot(8, var1);
         return true;
      }
   }

   private void update() {
      if (this.enabled6) {
         if (this.autoLovushka.getValue() && TrapRegistry.getInstance().isReallyWorld()) {
            if (System.currentTimeMillis() > this.time2) {
               this.reset39();
            } else if (this.position3 == null || !(mc.player.distanceToSqr(this.position3) > TEXT_18)) {
               LivingEntity var1 = this.getTarget2();
               if (var1 != null && var1.isAlive()) {
                  float var2 = this.getRwDistance();
                  if (!(mc.player.distanceTo(var1) > var2)) {
                     if (this.canThrowAt(var1)) {
                        this.reset39();
                     }
                  }
               } else {
                  if (System.currentTimeMillis() + TEXT_19 > this.time2) {
                     this.reset39();
                  }
               }
            }
         } else {
            this.reset39();
         }
      }
   }

   private Vec3 findLanding(Vec3 var1, Vec3 var2) {
      AABB var3 = new AABB(var1, var2).inflate(TEXT_59);
      List var4 = mc.level.getEntities(mc.player, var3, this::canTarget);
      if (var4.isEmpty()) {
         return null;
      }

      Vec3 var5 = null;
      double var6 = amount3;

      for (Entity var9 : (Iterable<Entity>) (Iterable) var4) {
         Optional var10 = var9.getBoundingBox().inflate(TEXT_60).clip(var1, var2);
         if (!var10.isEmpty()) {
            double var11 = var1.distanceToSqr((Vec3)var10.get());
            if (!(var11 >= var6)) {
               var5 = (Vec3)var10.get();
               var6 = var11;
            }
         }
      }

      return var5;
   }

   private TargetPearl.TargetPearlSettings createSettings(Vec3 var1, Vec3 var2, Vec3 var3, float var4, float var5) {
      TargetPearl.TargetPearlState var6 = this.simulatePearl(var1, var2, var4, var5, true);
      return var6 == null
         ? null
         : new TargetPearl.TargetPearlSettings(var4, Mth.clamp(var5, TEXT_46, TEXT_47), var6.position.distanceTo(var3), false, var6.enabled3);
   }

   private void jump() {
      mc.options.keyJump.setDown(true);
      this.enabled5 = true;
   }

   private boolean isInWater() {
      return mc.player.isUnderWater() || mc.player.isEyeInFluid(FluidTags.WATER);
   }

   @Override
   public void onEnable() {
      this.reset27();
   }

   private void setAuraEnabled(boolean var1) {
      Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      if (var2 != null) {
         var2.applyEnabled(var1);
      }
   }

   private Entity findEntity(UUID var1) {
      for (Entity var3 : mc.level.entitiesForRendering()) {
         if (var3.getUUID().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void trackPearl(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundAddEntityPacket var2) {
         if (var2.getType() == EntityTypes.ENDER_PEARL) {
            this.integerSet2.add(var2.getId());
         }
      }
   }

   private TargetPearl.TargetPearlSettings mergeSettings(TargetPearl.TargetPearlSettings var1, TargetPearl.TargetPearlSettings var2) {
      if (var1 != null && var2 != null) {
         return var2.amount + TEXT_25 < var1.amount ? var2.withPrediction(true) : var1.withPrediction(false);
      } else if (var2 != null) {
         return var2.withPrediction(true);
      } else {
         return var1 == null ? null : var1.withPrediction(false);
      }
   }

   private static String getPearlName(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.is(Items.HEART_OF_THE_SEA)) {
         String var1 = StringUtil.stripColor(var0.getHoverName().getString()).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(S, TEXT_24).trim();
         if (var1.equals(ENDER_LOVUSHKA3)) {
            return ENDER2;
         } else {
            return var1.equals(LOVUSHKA3) ? TRAP2 : null;
         }
      } else {
         return null;
      }
   }

   private Vec3 getEyePosition() {
      return new Vec3(mc.player.getX(), mc.player.getEyeY() - TEXT_69, mc.player.getZ());
   }

   private void updateTarget() {
      LivingEntity var1 = this.getAuraTarget();
      if (var1 != null && var1.isAlive()) {
         this.uUID = var1.getUUID();
         this.time = System.currentTimeMillis();
      }
   }

   private int findPearlSlot() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < mc.player.getInventory().getNonEquipmentItems().size(); var3++) {
         ItemStack var4 = (ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var3);
         String var5 = getPearlName(var4);
         if (var5 != null) {
            int var6 = var3 < 9 ? var3 + 36 : var3;
            if (var5.equals(ENDER)) {
               var2 = var6;
            } else if (var5.equals(TRAP)) {
               var1 = var6;
            }
         }
      }

      if (this.typeLovushki.matchesOption(ENDER_LOVUSHKA2)) {
         return var2;
      } else if (this.typeLovushki.matchesOption(LOVUSHKA2)) {
         return var1;
      } else {
         return var2 != -1 ? var2 : var1;
      }
   }

   private Vec3 simulatePearl(ThrownEnderpearl var1) {
      Vec3 var2 = var1.position();
      Vec3 var3 = var1.getDeltaMovement();

      for (int var4 = 0; var4 < 320; var4++) {
         Vec3 var5 = var2;
         var2 = var2.add(var3);
         var3 = var3.scale(var1.isInWater() ? TEXT_50 : TEXT_51).add(0.0, TEXT_52, 0.0);
         BlockHitResult var6 = mc.level.clip(new ClipContext(var5.add(0.0, TEXT_53, 0.0), var2, Block.COLLIDER, Fluid.NONE, mc.player));
         if (var6.getType() == Type.BLOCK) {
            return var6.getLocation();
         }
      }

      return var2;
   }

   private void onPosition(PlayerPositionEvent var1) {
      if (this.enabled6) {
         this.update();
      }
   }

   private boolean isWaterAt(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      FluidState var3 = mc.level.getFluidState(var2);
      return var3.is(FluidTags.WATER) && var3.getHeight(mc.level, var2) > 0.0;
   }

   private void throwPearl() {
      if (InventorySlots.findItemSlot(Items.ENDER_PEARL) != -1) {
         if (mc.gui.screen() == null) {
            if (!this.uchityvatVodu.getValue() || !this.isInWater()) {
               ThrownEnderpearl var1 = null;
               Vec3 var2 = null;
               int var3 = count3;

               for (Integer var5 : Set.copyOf(this.integerSet2)) {
                  if (mc.level.getEntity(var5) instanceof ThrownEnderpearl var7) {
                     this.integerSet2.remove(var5);
                     if (!this.integerSet.contains(var7.getId()) && this.isValidPearl(var7)) {
                        Vec3 var8 = this.simulatePearl(var7);
                        if (var8 != null) {
                           if (this.isFarEnough(var7, var8)) {
                              var1 = var7;
                              var2 = var8;
                              var3 = -1;
                              break;
                           }

                           this.integerSet.add(var7.getId());
                        }
                     }
                  }
               }

               if (var1 == null) {
                  for (Entity var10 : mc.level.entitiesForRendering()) {
                     if (var10 instanceof ThrownEnderpearl var11 && !this.integerSet.contains(var11.getId()) && this.isValidPearl(var11)) {
                        Vec3 var12 = this.simulatePearl(var11);
                        if (var12 != null) {
                           if (!this.isFarEnough(var11, var12)) {
                              this.integerSet.add(var11.getId());
                           } else if (var11.tickCount < var3) {
                              var3 = var11.tickCount;
                              var1 = var11;
                              var2 = var12;
                           }
                        }
                     }
                  }
               }

               if (var1 != null && var2 != null) {
                  this.updateSettings(var1, var2);
               }
            }
         }
      }
   }

   private Vec3 predictPearl(ThrownEnderpearl var1) {
      Entity var2 = this.resolveOwner(var1);
      if (var2 != null) {
         return var2.position();
      }

      Vec3 var3 = var1.position();
      Vec3 var4 = var1.getDeltaMovement();
      return var4.lengthSqr() < amount2 ? var3 : var3.subtract(var4.normalize().scale(Math.min(TEXT_48, var4.length() * TEXT_49)));
   }

   private void reset27() {
      this.reset();
      this.reset39();
      this.integerSet.clear();
      this.integerSet2.clear();
      this.uUID = null;
      this.time = 0L;
   }

   public TargetPearl() {
      super(TARGETPEARL, KIDAET_PERL_TRAEKTORIYU, Category.COMBAT);
      this.onlyZaTargetom = new CheckboxSetting(ONLY_ZA_TARGETOM, true);
      this.pamyatTargeta = new SliderSetting(PAMYAT_TARGETA, TEXT_11, 1.0F, TEXT_12).setValue4(1.0F).visibleWhen(this.onlyZaTargetom::getValue);
      this.minimalnayaDistance = new SliderSetting(MINIMALNAYA_DISTANCE, TEXT_13, TEXT_14, TEXT_15).setValue4(1.0F);
      this.kompensirovatPryzhkom = new CheckboxSetting(KOMPENSIROVAT_PRYZHKOM, true);
      this.neThrowEntiti = new CheckboxSetting(NE_THROW_ENTITI, true);
      this.uchityvatVodu = new CheckboxSetting(UCHITYVAT_VODU, true);
      this.autoLovushka = new CheckboxSetting(AUTO_LOVUSHKA, false);
      this.typeLovushki = new MultiChoiceSetting(
            TYPE_LOVUSHKI, new ModuleOption(ENDER_LOVUSHKA), new ModuleOption(LOVUSHKA), new ModuleOption(LYUBAYA)
         )
         .visibleWhen(this.autoLovushka::getValue);
      this.integerSet = new HashSet<>();
      this.integerSet2 = new HashSet<>();
      this.count = -1;
      this.eventListener = this::onPlayerTick;
      this.eventListener2 = this::trackPearl;
      this.eventListener3 = this::onPosition;
      this.addSettings(this.onlyZaTargetom, this.pamyatTargeta, this.minimalnayaDistance, this.kompensirovatPryzhkom, this.neThrowEntiti, this.uchityvatVodu, this.autoLovushka, this.typeLovushki);
   }

   private LivingEntity getTarget2() {
      if (this.uUID2 != null) {
         for (Player var2 : mc.level.players()) {
            if (var2.getUUID().equals(this.uUID2) && var2.isAlive() && !var2.isSpectator()) {
               return var2;
            }
         }

         if (this.findEntity(this.uUID2) instanceof LivingEntity var4 && var4.isAlive() && !var4.isSpectator()) {
            return var4;
         }
      }

      return this.getTarget();
   }

   private Vec3 getMotion(boolean var1) {
      Vec3 var2 = mc.player.getDeltaMovement();
      if (var1) {
         return new Vec3(var2.x, TEXT_70, var2.z);
      } else {
         return mc.player.onGround() ? new Vec3(var2.x, 0.0, var2.z) : var2;
      }
   }

   private boolean canTarget(Entity var1) {
      if (var1 == null || var1 == mc.player || !var1.isAlive() || var1.isSpectator()) {
         return false;
      } else {
         return var1 instanceof ThrownEnderpearl ? false : var1.canBeHitByProjectile();
      }
   }

   @Override
   public void onDisable() {
      this.reset27();
   }

   private boolean isFarEnough(ThrownEnderpearl var1, Vec3 var2) {
      Vec3 var3 = this.predictPearl(var1);
      double var4 = var2.x - var3.x;
      double var6 = var2.z - var3.z;
      return Math.sqrt(var4 * var4 + var6 * var6) >= this.minimalnayaDistance.getValue().floatValue();
   }

   private float getRwDistance() {
      ModuleManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
      return var1.getRwHelper() != null ? var1.getRwHelper().getDistance() : TEXT_20;
   }

   private void updateSettings(ThrownEnderpearl var1, Vec3 var2) {
      TargetPearl.TargetPearlSettings var3 = this.findBestAngle(this.getEyePosition(), this.getMotion(false), var2);
      TargetPearl.TargetPearlSettings var4 = this.kompensirovatPryzhkom.getValue() && mc.player.onGround() ? this.findBestAngle(this.getEyePosition(), this.getMotion(true), var2) : null;
      TargetPearl.TargetPearlSettings var5 = this.mergeSettings(var3, var4);
      if (var5 == null) {
         var5 = this.calculateSettings(var2);
      }

      if (var5 != null) {
         if (this.neThrowEntiti.getValue() && var5.enabled2 && var5.amount > TEXT_16) {
            TargetPearl.TargetPearlSettings var6 = this.findBestAngle(this.getEyePosition(), this.getMotion(false), var2);
            if (var6 != null && !var6.enabled2) {
               var5 = var6;
            } else if (var5.enabled2) {
               return;
            }
         }

         if (var5.enabled && this.kompensirovatPryzhkom.getValue() && mc.player.onGround()) {
            this.integerSet.add(var1.getId());
            this.count = var1.getId();
            this.position2 = var2;
            this.enabled4 = true;
            this.count2 = 0;
            this.jump();
            this.setAuraEnabled(true);
         } else {
            this.integerSet.add(var1.getId());
            this.throwPearl(var2, var5.value, var5.value2);
         }
      }
   }

   private TargetPearl.TargetPearlState simulatePearl(Vec3 var1, Vec3 var2, float var3, float var4, boolean var5) {
      float var6 = var3 * value4;
      float var7 = var4 * value5;
      Vec3 var8 = new Vec3(-Mth.sin(var6) * Mth.cos(var7), -Mth.sin(var7), Mth.cos(var6) * Mth.cos(var7)).normalize();
      Vec3 var9 = var1;
      Vec3 var10 = var8.scale(TEXT_54).add(var2);

      for (int var11 = 0; var11 < 320; var11++) {
         Vec3 var12 = var9;
         var9 = var9.add(var10);
         if (var5) {
            Vec3 var13 = this.findLanding(var12, var9);
            if (var13 != null) {
               return new TargetPearl.TargetPearlState(var13, true);
            }
         }

         BlockHitResult var16 = mc.level.clip(new ClipContext(var12.add(0.0, TEXT_55, 0.0), var9, Block.COLLIDER, Fluid.NONE, mc.player));
         if (var16.getType() != Type.MISS) {
            return new TargetPearl.TargetPearlState(var16.getLocation(), false);
         }

         double var14 = this.isWaterAt(var9) ? TEXT_56 : TEXT_57;
         var10 = var10.scale(var14).add(0.0, TEXT_58, 0.0);
      }

      return new TargetPearl.TargetPearlState(var9, false);
   }

   private boolean canThrowAt(LivingEntity var1) {
      int var2 = this.findPearlSlot();
      if (var2 == -1) {
         return false;
      }

      Vec3 var3 = var1.position().add(0.0, var1.getBbHeight() * TEXT_21, 0.0);
      Vec3 var4 = mc.player.getEyePosition();
      Vec3 var5 = var3.subtract(var4);
      float var6 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
      float var7 = (float)(-Math.toDegrees(Math.atan2(var5.y, Math.sqrt(var5.x * var5.x + var5.z * var5.z))));
      var7 = Mth.clamp(var7, TEXT_22, TEXT_23);
      float var8 = mc.player.getYRot();
      float var9 = mc.player.getXRot();
      RotationManager var10 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
      this.setAuraEnabled(true);
      mc.player.setYRot(var6);
      mc.player.setXRot(var7);
      PacketQueue.sendPacket2(
         new PosRot(
            mc.player.getX(), mc.player.getY(), mc.player.getZ(), var6, var7, mc.player.onGround(), mc.player.horizontalCollision
         )
      );
      boolean var11 = this.usePearl(var2);
      mc.player.setYRot(var8);
      mc.player.setXRot(var9);
      var10.getOffset5().set(var8, var9);
      this.setAuraEnabled(false);
      return var11;
   }

   private LivingEntity getTarget() {
      LivingEntity var1 = this.getAuraTarget();
      if (var1 != null && var1.isAlive()) {
         return var1;
      }

      if (this.uUID == null) {
         return null;
      }

      long var2 = Math.round(this.pamyatTargeta.getValue() * TEXT_68);
      if (System.currentTimeMillis() - this.time > var2) {
         this.uUID = null;
         return null;
      }

      for (Player var5 : mc.level.players()) {
         if (var5.getUUID().equals(this.uUID) && var5.isAlive() && !var5.isSpectator()) {
            return var5;
         }
      }

      return this.findEntity(this.uUID) instanceof LivingEntity var7 && var7.isAlive() && !var7.isSpectator() ? var7 : null;
   }

   private void setTarget(Vec3 var1) {
      if (TrapRegistry.getInstance().isReallyWorld()) {
         if (this.findPearlSlot() != -1) {
            LivingEntity var2 = this.getTarget();
            this.enabled6 = true;
            this.position3 = var1;
            this.uUID2 = var2 != null ? var2.getUUID() : this.uUID;
            this.time2 = System.currentTimeMillis() + TEXT_17;
         }
      }
   }

   private LivingEntity getAuraTarget() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      return var1 != null && var1.isEnabled() ? var1.getEntity() : null;
   }

   private TargetPearl.TargetPearlSettings findBestAngle(Vec3 var1, Vec3 var2, Vec3 var3) {
      double var4 = var3.x - var1.x;
      double var6 = var3.z - var1.z;
      float var8 = (float)Math.toDegrees(Math.atan2(-var4, var6));
      TargetPearl.TargetPearlSettings var9 = null;

      for (float var10 = TEXT_32; var10 <= TEXT_33; var10++) {
         TargetPearl.TargetPearlSettings var11 = this.createSettings(var1, var2, var3, var8, var10);
         if (var11 != null && (!this.neThrowEntiti.getValue() || !var11.enabled2) && (var9 == null || var11.amount < var9.amount)) {
            var9 = var11;
         }
      }

      if (var9 == null) {
         for (float var15 = TEXT_34; var15 <= TEXT_35; var15++) {
            TargetPearl.TargetPearlSettings var17 = this.createSettings(var1, var2, var3, var8, var15);
            if (var17 != null && (var9 == null || var17.amount < var9.amount)) {
               var9 = var17;
            }
         }
      }

      if (var9 == null) {
         return null;
      }

      float var16 = Mth.clamp(var9.value2 - 1.0F, TEXT_36, TEXT_37);
      float var18 = Mth.clamp(var9.value2 + 1.0F, TEXT_38, TEXT_39);

      for (float var12 = var16; var12 <= var18; var12 += TEXT_43) {
         for (float var13 = TEXT_40; var13 <= TEXT_41; var13 += TEXT_42) {
            TargetPearl.TargetPearlSettings var14 = this.createSettings(var1, var2, var3, var8 + var13, var12);
            if (var14 != null && (!this.neThrowEntiti.getValue() || !var14.enabled2) && (var9 == null || var14.amount < var9.amount)) {
               var9 = var14;
            }
         }
      }

      if (var9 == null) {
         return null;
      } else if (var9.amount > TEXT_44) {
         return var9.amount < TEXT_45 ? var9 : null;
      } else {
         return var9;
      }
   }

   private void releaseJump() {
      if (this.enabled5) {
         mc.options.keyJump.setDown(false);
         this.enabled5 = false;
      }
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         this.updateTarget();
         this.integerSet.removeIf(var0 -> !(mc.level.getEntity(var0) instanceof ThrownEnderpearl));
         this.integerSet2.removeIf(var1x -> this.integerSet.contains(var1x));
         if (this.enabled4) {
            this.tick();
         } else {
            this.throwPearl();
            this.update();
         }
      } else {
         this.reset27();
      }
   }

   private void throwPearl(Vec3 var1, float var2, float var3) {
      this.setAuraEnabled(true);
      float var4 = mc.player.getYRot();
      float var5 = mc.player.getXRot();
      RotationManager var6 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
      mc.player.setYRot(var2);
      mc.player.setXRot(var3);
      PacketQueue.sendPacket2(
         new PosRot(
            mc.player.getX(), mc.player.getY(), mc.player.getZ(), var2, var3, mc.player.onGround(), mc.player.horizontalCollision
         )
      );
      boolean var7 = this.canThrow();
      mc.player.setYRot(var4);
      mc.player.setXRot(var5);
      var6.getOffset5().set(var4, var5);
      this.setAuraEnabled(false);
      this.releaseJump();
      if (var7 && this.autoLovushka.getValue()) {
         this.setTarget(var1);
      }
   }

   private boolean canThrow() {
      int var1 = InventorySlots.findItemSlot(Items.ENDER_PEARL);
      if (var1 == -1) {
         return false;
      }

      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY) && !InventorySlots.isHotbarSlot(var1)) {
      }

      if (InventorySlots.isHotbarSlot(var1)) {
         int var3 = mc.player.getInventory().selected;
         InventorySlots.setSelectedSlot(InventorySlots.normalizeSlot(var1));
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(var3);
         return true;
      } else {
         int var2 = mc.player.getInventory().selected;
         InventorySlots.clickSlot(8, var1);
         InventorySlots.setSelectedSlot(8);
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         InventorySlots.setSelectedSlot(var2);
         InventorySlots.clickSlot(8, var1);
         return true;
      }
   }

   private static final class TargetPearlSettings {
      public final float value;
      public final float value2;
      public final double amount;
      public final boolean enabled;
      public final boolean enabled2;

      public TargetPearlSettings(float var1, float var2, double var3, boolean var5, boolean var6) {
         this.value = var1;
         this.value2 = var2;
         this.amount = var3;
         this.enabled = var5;
         this.enabled2 = var6;
      }

      public TargetPearl.TargetPearlSettings withPrediction(boolean var1) {
         return new TargetPearl.TargetPearlSettings(this.value, this.value2, this.amount, var1, this.enabled2);
      }
   }

   private static final class TargetPearlState {
      public final Vec3 position;
      public final boolean enabled3;

      public TargetPearlState(Vec3 var1, boolean var2) {
         this.position = var1;
         this.enabled3 = var2;
      }
   }
}
