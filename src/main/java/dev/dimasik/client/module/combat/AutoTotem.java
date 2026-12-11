package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.NamedTaskScheduler;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.TickCooldown;
import dev.dimasik.client.system.TotemHandlerList;
import lombok.Generated;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoTotem extends Module {
   private final ItemListSetting proverki;
   private final SliderSetting health;
   private final SliderSetting healthObratnogoSvapa;
   private final SliderSetting healthElitre;
   private final SliderSetting distanceKristalla;
   private final SliderSetting distanceYakorya;
   private final SliderSetting distancePadeniya;
   private final SliderSetting distanceDinamita;
   private final SliderSetting ticksZaderzhkiSvapa;
   private final CheckboxSetting neSvapatShar;
   private final CheckboxSetting sokhranyatZacharovannyyTotem;
   private final CheckboxSetting neSvapatDrakonitki;
   private final CheckboxSetting kastomnoeHealthSharom;
   private final SliderSetting healthSharom;
   private final SliderSetting delaySvapaKristal;
   private final SliderSetting delaySvapaYakor;
   private final NamedTaskScheduler namedTaskScheduler;
   private final TotemHandlerList totemHandlerList;
   private final TickCooldown tickCooldown;
   private String text3;
   private int count;
   private int count2;
   private boolean enabled4;
   private boolean enabled22;
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private static final String AUTOTOTEM = "AutoTotem";
   private static final String AVTOMATICHESKI_BERET_TOTEM = "Автоматически берет тотем при различных факторах";
   private static final String PROVERKI = "Проверки";
   private static final String ZOLOTYE_SERDTSA = "Золотые сердца";
   private static final String KRISTALLY = "Кристаллы";
   private static final String YAKOR = "Якорь";
   private static final String FALL = "Падение";
   private static final String DINAMIT = "Динамит";
   private static final String ARMOR = "Броня";
   private static final String HEALTH = "Здоровье";
   private static final float TEXT_110 = 5.0F;
   private static final float TEXT_25 = 20.0F;
   private static final String HEALTH_OBRATNOGO_SVAPA = "Здоровье обратного свапа";
   private static final float TEXT_32 = 20.0F;
   private static final String HEALTH_ELITRE = "Здоровье на элитре";
   private static final float TEXT_42 = 5.0F;
   private static final float TEXT_5 = 20.0F;
   private static final String DISTANCE_KRISTALLA = "Дистанция до кристалла";
   private static final float TEXT_6 = 5.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 0.1F;
   private static final String DISTANCE_YAKORYA = "Дистанция до якоря";
   private static final float TEXT_9 = 5.0F;
   private static final float TEXT_10 = 10.0F;
   private static final float TEXT_11 = 0.1F;
   private static final String DISTANCE_PADENIYA = "Дистанция падения";
   private static final float TEXT_12 = 20.0F;
   private static final float TEXT_13 = 50.0F;
   private static final String DISTANCE_DINAMITA = "Дистанция до динамита";
   private static final float TEXT_14 = 5.0F;
   private static final float TEXT_15 = 10.0F;
   private static final float TEXT_16 = 0.1F;
   private static final String TICKS_ZADERZHKI_SVAPA = "Тики задержки свапа";
   private static final float TEXT_17 = 4.0F;
   private static final float TEXT_18 = 20.0F;
   private static final String NE_SVAPAT_SHAR = "Не свапать шар";
   private static final String SOKHRANYAT_ZACHAROVANNYY_TOTEM = "Сохранять зачарованный тотем";
   private static final String NE_SVAPAT_DRAKONITKI = "Не свапать драконитки";
   private static final String KASTOMNOE_HEALTH_SHAROM = "Кастомное здоровье с шаром";
   private static final String HEALTH_SHAROM = "Здоровье с шаром";
   private static final float TEXT_19 = 5.0F;
   private static final float TEXT_20 = 20.0F;
   private static final String DELAY_SVAPA_KRISTAL = "Задержка свапа на кристал";
   private static final float TEXT_21 = 4.0F;
   private static final float TEXT_22 = 60.0F;
   private static final String DELAY_SVAPA_YAKOR = "Задержка свапа на якорь";
   private static final float TEXT_23 = 4.0F;
   private static final float TEXT_24 = 60.0F;
   private static final String LEGITNYY = "Легитный";
   private static final String TOTEM = "totem";
   private static final String BACK = "back";
   private static final String ZOLOTYE_SERDTSA2 = "Золотые сердца";
   private static final String YAKOR2 = "Якорь";
   private static final String KRISTALLY2 = "Кристаллы";
   private static final String DINAMIT2 = "Динамит";
   private static final String FALL2 = "Падение";
   private static final String YAKOR3 = "Якорь";
   private static final String KRISTALLY3 = "Кристаллы";

   @Generated
   public SliderSetting getDistanceKristalla() {
      return this.distanceKristalla;
   }

   private void scheduleSwap() {
      int var1 = this.count;
      Runnable var2 = () -> {
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
         this.namedTaskScheduler.sendCloseContainer();
         InventorySlots.setSelectedSlot(this.namedTaskScheduler.getNextSlot());
         this.namedTaskScheduler.swapOffhand();
         InventorySlots.setSelectedSlot(mc.player.getInventory().selected);
         this.namedTaskScheduler.queueTask(this.namedTaskScheduler.getNextSlot(), var1);
         this.namedTaskScheduler.sendCloseContainer();
      };
      this.namedTaskScheduler.addTask(this.text3, var2);
      this.count = -1;
   }

   @Generated
   public boolean getEnabled4() {
      return this.enabled4;
   }

   private void finish() {
      this.namedTaskScheduler.queueTask(40, this.count);
      this.namedTaskScheduler.sendCloseContainer();
      this.enabled4 = false;
      this.count = -1;
   }

   @Generated
   public SliderSetting getHealth() {
      return this.health;
   }

   @Generated
   public EventListener<PacketReceiveEvent> getEventListener2() {
      return this.eventListener2;
   }

   @Generated
   public CheckboxSetting getSokhranyatZacharovannyyTotem() {
      return this.sokhranyatZacharovannyyTotem;
   }

   private boolean hasTotem() {
      return this.totemHandlerList.hasActiveHandler();
   }

   @Generated
   public NamedTaskScheduler getNamedTaskScheduler() {
      return this.namedTaskScheduler;
   }

   @Generated
   public boolean getEnabled22() {
      return this.enabled22;
   }

   @Generated
   public SliderSetting getDelaySvapaKristal() {
      return this.delaySvapaKristal;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public SliderSetting getHealthElitre() {
      return this.healthElitre;
   }

   @Generated
   public ItemListSetting getProverki() {
      return this.proverki;
   }

   @Generated
   public String getText3() {
      return this.text3;
   }

   private int findTotemSlot() {
      for (int var1 = 0; var1 < mc.player.getInventory().getNonEquipmentItems().size(); var1++) {
         ItemStack var2 = (ItemStack)mc.player.getInventory().getNonEquipmentItems().get(var1);
         if (var2.getItem().equals(Items.TOTEM_OF_UNDYING)) {
            return var1 < 9 ? var1 + 36 : var1;
         }
      }

      return -1;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   @Generated
   public SliderSetting getDistanceDinamita() {
      return this.distanceDinamita;
   }

   @Generated
   public CheckboxSetting getNeSvapatDrakonitki() {
      return this.neSvapatDrakonitki;
   }

   private boolean trySwapTotem() {
      if (this.hasTotem()) {
         if (mc.player.getOffhandItem().getItem().equals(Items.TOTEM_OF_UNDYING) || this.enabled22) {
            return false;
         }

         this.count = this.findTotemSlot();
         if (this.count == -1) {
            return false;
         }

         if (this.count2 == -1) {
            this.count2 = this.count;
         }

         this.text3 = TOTEM;
         this.enabled22 = true;
         this.enabled3 = false;
         this.tickCooldown.reset();
      } else if (this.shouldEquip()) {
         if (this.enabled3 || this.count2 == -1) {
            return false;
         }

         this.count = this.count2;
         this.count2 = -1;
         this.text3 = BACK;
         this.enabled22 = false;
         this.enabled3 = true;
         this.tickCooldown.reset();
      }

      return this.count >= 0 && this.text3 != null;
   }

   @Generated
   public SliderSetting getDistancePadeniya() {
      return this.distancePadeniya;
   }

   @Generated
   public SliderSetting getDelaySvapaYakor() {
      return this.delaySvapaYakor;
   }

   @Generated
   public CheckboxSetting getNeSvapatShar() {
      return this.neSvapatShar;
   }

   public void onTick(PlayerTickEvent var1) {
      this.tickTotem();
      if (this.trySwapTotem()) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(LEGITNYY)) {
            this.scheduleRestore();
         } else {
            this.finish();
         }
      }
   }

   private void scheduleRestore() {
      int var1 = this.count;
      this.namedTaskScheduler.addTask(this.text3, () -> this.namedTaskScheduler.queueTask(40, var1), this.namedTaskScheduler::sendCloseContainer);
      this.enabled4 = false;
      this.count = -1;
   }

   @Generated
   public CheckboxSetting getKastomnoeHealthSharom() {
      return this.kastomnoeHealthSharom;
   }

   @Generated
   public SliderSetting getDistanceYakorya() {
      return this.distanceYakorya;
   }

   private boolean shouldEquip() {
      float var1 = mc.player.getHealth();
      if (this.proverki.isOptionEnabled(ZOLOTYE_SERDTSA2) && mc.player.hasEffect(MobEffects.ABSORPTION)) {
         var1 += mc.player.getAbsorptionAmount();
      }

      return this.enabled4 ? mc.player.getOffhandItem().isEmpty() : var1 > this.health.getValue() + this.healthObratnogoSvapa.getValue();
   }

   @Generated
   public SliderSetting getHealthObratnogoSvapa() {
      return this.healthObratnogoSvapa;
   }

   @Override
   public void onDisable() {
      this.namedTaskScheduler.getNamedTaskList().clear();
   }

   @Generated
   public int getCount2() {
      return this.count2;
   }

   public void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2 && var2.getEventId() == 35 && var2.getEntity(mc.level) instanceof LocalPlayer) {
         this.enabled4 = true;
         this.enabled22 = false;
         this.enabled3 = false;
      }
   }

   private void tickTotem() {
      if (this.tickCooldown.hasElapsed(this.ticksZaderzhkiSvapa.getValue().intValue())) {
         if (mc.player.getOffhandItem().getItem().equals(Items.TOTEM_OF_UNDYING)) {
            this.enabled22 = false;
         }

         if (!mc.player.getOffhandItem().getItem().equals(Items.AIR) && !mc.player.getOffhandItem().getItem().equals(Items.TOTEM_OF_UNDYING)) {
            this.enabled3 = false;
         }
      }
   }

   @Generated
   public SliderSetting getHealthSharom() {
      return this.healthSharom;
   }

   @Generated
   public SliderSetting getTicksZaderzhkiSvapa() {
      return this.ticksZaderzhkiSvapa;
   }

   @Generated
   public TotemHandlerList getTotemHandlerList() {
      return this.totemHandlerList;
   }

   public AutoTotem() {
      super(AUTOTOTEM, AVTOMATICHESKI_BERET_TOTEM, Category.COMBAT);
      this.proverki = new ItemListSetting(
         PROVERKI,
         new ModuleOption(ZOLOTYE_SERDTSA),
         new ModuleOption(KRISTALLY),
         new ModuleOption(YAKOR),
         new ModuleOption(FALL),
         new ModuleOption(DINAMIT),
         new ModuleOption(ARMOR)
      );
      this.health = new SliderSetting(HEALTH, TEXT_110, 1.0F, TEXT_25).setValue4(1.0F);
      this.healthObratnogoSvapa = new SliderSetting(HEALTH_OBRATNOGO_SVAPA, 2.0F, 1.0F, TEXT_32).setValue4(1.0F);
      this.healthElitre = new SliderSetting(HEALTH_ELITRE, TEXT_42, 1.0F, TEXT_5).setValue4(1.0F);
      this.distanceKristalla = new SliderSetting(DISTANCE_KRISTALLA, TEXT_6, 1.0F, TEXT_7).setValue4(TEXT_8).visibleWhen(() -> this.proverki.isOptionEnabled(KRISTALLY3));
      this.distanceYakorya = new SliderSetting(DISTANCE_YAKORYA, TEXT_9, 1.0F, TEXT_10).setValue4(TEXT_11).visibleWhen(() -> this.proverki.isOptionEnabled(YAKOR3));
      this.distancePadeniya = new SliderSetting(DISTANCE_PADENIYA, TEXT_12, 1.0F, TEXT_13).setValue4(1.0F).visibleWhen(() -> this.proverki.isOptionEnabled(FALL2));
      this.distanceDinamita = new SliderSetting(DISTANCE_DINAMITA, TEXT_14, 1.0F, TEXT_15).setValue4(TEXT_16).visibleWhen(() -> this.proverki.isOptionEnabled(DINAMIT2));
      this.ticksZaderzhkiSvapa = new SliderSetting(TICKS_ZADERZHKI_SVAPA, TEXT_17, 1.0F, TEXT_18).setValue4(1.0F);
      this.neSvapatShar = new CheckboxSetting(NE_SVAPAT_SHAR, true);
      this.sokhranyatZacharovannyyTotem = new CheckboxSetting(SOKHRANYAT_ZACHAROVANNYY_TOTEM, false);
      this.neSvapatDrakonitki = new CheckboxSetting(NE_SVAPAT_DRAKONITKI, true);
      this.kastomnoeHealthSharom = new CheckboxSetting(KASTOMNOE_HEALTH_SHAROM, true).visibleWhen(this.neSvapatShar::getValue);
      this.healthSharom = new SliderSetting(HEALTH_SHAROM, TEXT_19, 1.0F, TEXT_20).setValue4(1.0F).visibleWhen(() -> this.neSvapatShar.getValue() && this.kastomnoeHealthSharom.getValue());
      this.delaySvapaKristal = new SliderSetting(DELAY_SVAPA_KRISTAL, TEXT_21, 0.0F, TEXT_22).setValue4(1.0F).visibleWhen(() -> this.proverki.isOptionEnabled(KRISTALLY2));
      this.delaySvapaYakor = new SliderSetting(DELAY_SVAPA_YAKOR, TEXT_23, 0.0F, TEXT_24).setValue4(1.0F).visibleWhen(() -> this.proverki.isOptionEnabled(YAKOR2));
      this.namedTaskScheduler = new NamedTaskScheduler();
      this.totemHandlerList = new TotemHandlerList(this);
      this.tickCooldown = new TickCooldown();
      this.text3 = null;
      this.count = -1;
      this.count2 = -1;
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.addSettings(
         this.proverki,
         this.health,
         this.healthObratnogoSvapa,
         this.healthElitre,
         this.distanceKristalla,
         this.distanceYakorya,
         this.distancePadeniya,
         this.ticksZaderzhkiSvapa,
         this.sokhranyatZacharovannyyTotem,
         this.neSvapatDrakonitki,
         this.neSvapatShar,
         this.kastomnoeHealthSharom,
         this.healthSharom,
         this.delaySvapaKristal,
         this.delaySvapaYakor
      );
   }

   @Generated
   public TickCooldown getTickCooldown() {
      return this.tickCooldown;
   }
}
