package dev.dimasik.client.module.render;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.WatermarkElement;
import dev.dimasik.client.system.NotificationType;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.BatchedItemAtlas;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class Hud extends Module {
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final BatchedItemAtlas.BatchedItemEntry[] batchedItemEntrys = new BatchedItemAtlas.BatchedItemEntry[equipmentSlots.length];
   private final BatchedItemAtlas.BatchedItemEntry batchedItemEntry = new BatchedItemAtlas.BatchedItemEntry();
   private ItemStack itemStack;
   public ItemListSetting elementy;
   private final SliderSetting size;
   public CheckboxSetting glow;
   public CheckboxSetting razmytie;
   private final CheckboxSetting steklo;
   private final CheckboxSetting pokazPeremescheniya;
   private final ItemListSetting itemListSetting;
   private final ItemListSetting itemListSetting2;
   private final CheckboxSetting otGolovy;
   private final CheckboxSetting otPoloski;
   private final MultiChoiceSetting targethud;
   private final MultiChoiceSetting potions;
   private final SliderSetting countChastits;
   private final MultiChoiceSetting partiklyTarget;
   private final CheckboxSetting zamenitSkin;
   private final CheckboxSetting checkboxSetting;
   private final SliderSetting size3d;
   private final SliderSetting porogBroni;
   private final SliderSetting smenaPodskazok;
   private final SliderSetting sizePvpPomoschnika;
   private final SliderSetting sizeLutTrekera;
   private final SliderSetting sizeIndikatoraPredmetov;
   private final CheckboxSetting zakrepitKhotbar;
   private EventListener<Render2DEvent> eventListener;
   private CategoryAnimation animation2;
   private static final String HUD = "Hud";
   private static final String INTERFEYS_KLIENTA = "Интерфейс клиента";
   private static final String ELEMENTY = "Элементы";
   private static final String LOGO = "Логотип";
   private static final String GORYACHIE_KLAVISHI = "Горячие клавиши";
   private static final String AKTIVNYE_ZELYA = "Активные зелья";
   private static final String PERSONAL = "Персонал";
   private static final String ZADERZHKI = "Задержки";
   private static final String INFORMATSIYA_O_TARGET = "Информация о цели";
   private static final String KOL_VO_TOTEMOV = "Кол-во тотемов";
   private static final String ARMOR = "Броня";
   private static final String SPEED = "Скорость";
   private static final String COORDINATES = "Координаты";
   private static final String TIMER = "Таймер";
   private static final String INDIKATOR_PREDMETOV = "Индикатор предметов";
   private static final String INVENTORY = "Инвентарь";
   private static final String PVP_POMOSCHNIK = "PvP помощник";
   private static final String NOTIFICATIONS = "Уведомления";
   private static final String SIZE = "Размер";
   private static final float TEXT_110 = 4.0F;
   private static final String GLOW = "Свечение";
   private static final String RAZMYTIE = "Размытие";
   private static final String STEKLO = "Стекло";
   private static final String POKAZ_PEREMESCHENIYA = "Показ Перемещения";
   private static final String OT_GOLOVY = "От головы";
   private static final String OT_POLOSKI = "От полоски";
   private static final String TARGETHUD = "TargetHUD";
   private static final String TEXT_210 = "1";
   private static final String TEXT_310 = "2";
   private static final String POTIONS = "Potions";
   private static final String TEXT_45 = "1";
   private static final String TEXT_5 = "2";
   private static final String COUNT_CHASTITS = "Количество частиц";
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 67.0F;
   private static final String PARTIKLY_TARGET = "Партиклы цели";
   private static final String KLASSIKA = "Классика";
   private static final String SVETLYACHKI = "Светлячки";
   private static final String ZAMENIT_SKIN = "Заменить Скин";
   private static final String TEXT_8 = "3D модель";
   private static final String SIZE_3D = "Размер 3D";
   private static final float TEXT_9 = 0.6F;
   private static final float TEXT_10 = 0.05F;
   private static final String POROG_BRONI = "Порог брони";
   private static final float TEXT_11 = 35.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 90.0F;
   private static final String SMENA_PODSKAZOK = "Смена подсказок";
   private static final float TEXT_14 = 2.5F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 10.0F;
   private static final float TEXT_17 = 0.5F;
   private static final String SIZE_PVP_POMOSCHNIKA = "Размер PvP помощника";
   private static final float TEXT_18 = 0.6F;
   private static final float TEXT_19 = 0.05F;
   private static final String SIZE_LUT_TREKERA = "Размер лут трекера";
   private static final float TEXT_20 = 0.6F;
   private static final float TEXT_21 = 0.05F;
   private static final String SIZE_INDIKATORA_PREDMETOV = "Размер индикатора предметов";
   private static final float TEXT_22 = 1.9F;
   private static final float TEXT_23 = 0.6F;
   private static final float TEXT_24 = 0.05F;
   private static final String ZAKREPIT_KHOTBAR = "Закрепить хотбар";
   private static final float TEXT_25 = 15.0F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 0.25F;
   private static final String KOL_VO_TOTEMOV2 = "Кол-во тотемов";
   private static final float TEXT_28 = 0.01F;
   private static final float TEXT_29 = 8.0F;
   private static final float TEXT_30 = 8.0F;
   private static final float TEXT_31 = 8.0F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_33 = 8.0F;
   private static final float TEXT_34 = 8.0F;
   private static final float TEXT_35 = 9.0F;
   private static final float TEXT_36 = 17.0F;
   private static final float TEXT_37 = 17.0F;
   private static final String ARMOR2 = "Броня";
   private static final float TEXT_38 = 16.0F;
   private static final float TEXT_39 = 3.0F;
   private static final float TEXT_40 = 17.0F;
   private static final float TEXT_41 = 56.0F;
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 56.0F;
   private static final String KHOTBAR = "Хотбар";
   private static final String INDIKATOR_PREDMETOV2 = "Индикатор предметов";
   private static final String PVP_POMOSCHNIK2 = "PvP помощник";
   private static final String PVP_POMOSCHNIK3 = "PvP помощник";
   private static final String PVP_POMOSCHNIK4 = "PvP помощник";
   private static final String INFORMATSIYA_O_TARGET2 = "Информация о цели";
   private static final String INFORMATSIYA_O_TARGET3 = "Информация о цели";
   private static final String INFORMATSIYA_O_TARGET4 = "Информация о цели";
   private static final String AKTIVNYE_ZELYA2 = "Активные зелья";
   private static final String INFORMATSIYA_O_TARGET5 = "Информация о цели";

   @Generated
   public SliderSetting getSizeLutTrekera() {
      return this.sizeLutTrekera;
   }

   @Generated
   public CheckboxSetting getGlow() {
      return this.glow;
   }

   @Generated
   public ItemListSetting getItemListSetting() {
      return this.itemListSetting;
   }

   @Generated
   public SliderSetting getSizeIndikatoraPredmetov() {
      return this.sizeIndikatoraPredmetov;
   }

   @Generated
   public CheckboxSetting getSteklo() {
      return this.steklo;
   }

   @Generated
   public MultiChoiceSetting getPartiklyTarget() {
      return this.partiklyTarget;
   }

   public float getSizeOffset() {
      return TEXT_26 + this.size.getValue() * TEXT_27;
   }

   public Hud() {
      super(HUD, INTERFEYS_KLIENTA, Category.RENDER);
      this.elementy = new ItemListSetting(
         ELEMENTY,
         new ModuleOption(LOGO, true),
         new ModuleOption(GORYACHIE_KLAVISHI, true),
         new ModuleOption(AKTIVNYE_ZELYA, true),
         new ModuleOption(PERSONAL, true),
         new ModuleOption(ZADERZHKI, true),
         new ModuleOption(INFORMATSIYA_O_TARGET, true),
         new ModuleOption(KOL_VO_TOTEMOV, true),
         new ModuleOption(ARMOR, true),
         new ModuleOption(SPEED, true),
         new ModuleOption(COORDINATES, true),
         new ModuleOption(TIMER, false),
         new ModuleOption(INDIKATOR_PREDMETOV, true),
         new ModuleOption(INVENTORY, false),
         new ModuleOption(PVP_POMOSCHNIK, true),
         new ModuleOption(NOTIFICATIONS, true)
      );
      this.size = new SliderSetting(SIZE, 1.0F, 1.0F, TEXT_110).setValue4(1.0F);
      this.glow = new CheckboxSetting(GLOW, true) {
         public void setValue7(Boolean var1) {
            super.setValue(var1);
            if (Boolean.TRUE.equals(var1)) {
               Hud.this.steklo.setValue(false);
            }
         }
      };
      this.razmytie = new CheckboxSetting(RAZMYTIE, false) {
         public void setGlassEnabled(Boolean var1) {
            super.setValue(var1);
            if (Boolean.TRUE.equals(var1)) {
               Hud.this.steklo.setValue(false);
            }
         }
      };
      this.steklo = new CheckboxSetting(STEKLO, true) {
         public void setValue(Boolean var1) {
            super.setValue(var1);
            if (Boolean.TRUE.equals(var1)) {
               Hud.this.razmytie.setValue(false);
               Hud.this.glow.setValue(false);
            }
         }
      };
      this.pokazPeremescheniya = new CheckboxSetting(POKAZ_PEREMESCHENIYA, true);
      this.itemListSetting = NotificationType.createSetting();
      this.itemListSetting2 = WatermarkElement.createSetting();
      this.otGolovy = new CheckboxSetting(OT_GOLOVY, true);
      this.otPoloski = new CheckboxSetting(OT_POLOSKI, true);
      this.targethud = new MultiChoiceSetting(TARGETHUD, 1, new ModuleOption(TEXT_210), new ModuleOption(TEXT_310))
         .visibleWhen(() -> this.elementy.isOptionEnabled(INFORMATSIYA_O_TARGET5));
      this.potions = new MultiChoiceSetting(POTIONS, new ModuleOption(TEXT_45), new ModuleOption(TEXT_5))
         .visibleWhen(() -> this.elementy.isOptionEnabled(AKTIVNYE_ZELYA2));
      this.countChastits = new SliderSetting(COUNT_CHASTITS, TEXT_6, 1.0F, TEXT_7).setValue4(1.0F).visibleWhen(this::isOffsetEnabled);
      this.partiklyTarget = new MultiChoiceSetting(PARTIKLY_TARGET, 1, new ModuleOption(KLASSIKA), new ModuleOption(SVETLYACHKI)).visibleWhen(this::isOffsetEnabled);
      this.zamenitSkin = new CheckboxSetting(ZAMENIT_SKIN, false).visibleWhen(() -> this.elementy.isOptionEnabled(INFORMATSIYA_O_TARGET4));
      this.checkboxSetting = new CheckboxSetting(TEXT_8, false).visibleWhen(() -> this.elementy.isOptionEnabled(INFORMATSIYA_O_TARGET3));
      this.size3d = new SliderSetting(SIZE_3D, 1.0F, TEXT_9, 2.0F).setValue4(TEXT_10).visibleWhen(() -> this.elementy.isOptionEnabled(INFORMATSIYA_O_TARGET2) && this.checkboxSetting.getValue());
      this.porogBroni = new SliderSetting(POROG_BRONI, TEXT_11, TEXT_12, TEXT_13).setValue4(1.0F).visibleWhen(() -> this.elementy.isOptionEnabled(PVP_POMOSCHNIK4));
      this.smenaPodskazok = new SliderSetting(SMENA_PODSKAZOK, TEXT_14, TEXT_15, TEXT_16).setValue4(TEXT_17).visibleWhen(() -> this.elementy.isOptionEnabled(PVP_POMOSCHNIK3));
      this.sizePvpPomoschnika = new SliderSetting(SIZE_PVP_POMOSCHNIKA, 1.0F, TEXT_18, 2.0F).setValue4(TEXT_19).visibleWhen(() -> this.elementy.isOptionEnabled(PVP_POMOSCHNIK2));
      this.sizeLutTrekera = new SliderSetting(SIZE_LUT_TREKERA, 1.0F, TEXT_20, 2.0F).setValue4(TEXT_21);
      this.sizeIndikatoraPredmetov = new SliderSetting(SIZE_INDIKATORA_PREDMETOV, TEXT_22, TEXT_23, 2.0F).setValue4(TEXT_24).visibleWhen(() -> this.elementy.isOptionEnabled(INDIKATOR_PREDMETOV2));
      this.zakrepitKhotbar = new CheckboxSetting(ZAKREPIT_KHOTBAR, false).visibleWhen(() -> this.elementy.isOptionEnabled(KHOTBAR));
      this.eventListener = this::onRender2D;
      this.animation2 = new CategoryAnimation(0.0F, TEXT_25);

      for (int var1 = 0; var1 < this.batchedItemEntrys.length; var1++) {
         this.batchedItemEntrys[var1] = new BatchedItemAtlas.BatchedItemEntry();
      }

      this.addSettings(
         this.elementy,
         this.size,
         this.glow,
         this.razmytie,
         this.steklo,
         this.pokazPeremescheniya,
         this.itemListSetting2,
         this.otGolovy,
         this.otPoloski,
         this.targethud,
         this.potions,
         this.countChastits,
         this.partiklyTarget,
         this.zamenitSkin,
         this.checkboxSetting,
         this.size3d,
         this.porogBroni,
         this.smenaPodskazok,
         this.sizePvpPomoschnika,
         this.sizeLutTrekera,
         this.sizeIndikatoraPredmetov,
         this.zakrepitKhotbar,
         this.itemListSetting
      );
   }

   @Generated
   public SliderSetting getSizePvpPomoschnika() {
      return this.sizePvpPomoschnika;
   }

   @Generated
   public MultiChoiceSetting getTargethud() {
      return this.targethud;
   }

   @Generated
   public CheckboxSetting getOtPoloski() {
      return this.otPoloski;
   }

   @Generated
   public SliderSetting getPorogBroni() {
      return this.porogBroni;
   }

   @Override
   public void onDisable() {
      DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor().disableElements();
   }

   @Generated
   public CheckboxSetting getCheckboxSetting() {
      return this.checkboxSetting;
   }

   public boolean isOffsetEnabled() {
      return this.otGolovy.getValue() || this.otPoloski.getValue();
   }

   @Generated
   public CheckboxSetting getZakrepitKhotbar() {
      return this.zakrepitKhotbar;
   }

   public void onRender2D(Render2DEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.elementy.isOptionEnabled(KOL_VO_TOTEMOV2)) {
            boolean var2 = (
                  mc.gui.screen() != null && mc.gui.screen() instanceof ChatScreen || ItemActionUtil.findItemSlotInHotbar(Items.TOTEM_OF_UNDYING) != -1
               )
               && !mc.player.isCreative();
            this.animation2.setTargetValue(var2 ? 1.0F : 0.0F);
            float var3 = this.animation2.getValue();
            if (var3 > TEXT_28) {
               if (this.itemStack == null) {
                  this.itemStack = Items.TOTEM_OF_UNDYING.getDefaultInstance();
               }

               float var4 = mc.getWindow().getGuiScale();
               float var5 = (mc.getWindow().getGuiScaledWidth() / 2 - 8 + (TEXT_29 - TEXT_30 * var3)) * var4;
               float var6 = (mc.getWindow().getGuiScaledHeight() - 58 + (TEXT_31 - TEXT_32 * var3)) * var4;
               float var7 = var5 + TEXT_33 * var3 * var4;
               float var8 = var6 + TEXT_34 * var3 * var4;
               RenderContext.pushMatrix(var7, var8);
               Render2D.renderBatch(Fonts.getMediumFontPacket());

               try {
                  Render2D.drawItemWithCount(this.itemStack, var5, var6, var3 * var4, false, this.batchedItemEntry);
                  String var9 = ItemActionUtil.countItem(Items.TOTEM_OF_UNDYING) + "";
                  int var10 = Math.max(7, Math.round(TEXT_35 * var3 * var4));
                  float var11 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, var10);
                  Render2D.drawText(
                     Fonts.getMediumFontPacket(), var9, var5 + TEXT_36 * var3 * var4 - var11, var6 + TEXT_37 * var3 * var4 - var10, var10, -1
                  );
               } finally {
                  Render2D.drawTextPackets(Fonts.getMediumFontPacket());
                  RenderContext.popMatrices();
               }
            }
         }

         if (this.elementy.isOptionEnabled(ARMOR2)) {
            float var21 = TEXT_38;
            float var22 = TEXT_39;
            int var23 = mc.getWindow().getGuiScaledWidth() / 2;
            int var24 = mc.getWindow().getGuiScaledHeight();
            if (mc.player.isCreative()) {
               var24 = (int)(var24 + TEXT_40);
            }

            float var25 = mc.getWindow().getGuiScale();
            float var26 = (var23 + 74 - (equipmentSlots.length - 1) * (var21 + var22)) * var25;
            float var27 = (var23 + 74 + var21) * var25;
            float var28 = (var24 - TEXT_41) * var25;
            RenderContext.pushMatrix((var26 + var27) * TEXT_42, var28 + var21 * var25 * TEXT_43);
            Render2D.renderBatch(Fonts.getMediumFontPacket());

            try {
               for (int var29 = 0; var29 < equipmentSlots.length; var29++) {
                  ItemStack var30 = mc.player.getItemBySlot(equipmentSlots[var29]);
                  if (!var30.isEmpty()) {
                     float var12 = (var23 + 74 - var29 * (var21 + var22)) * var25;
                     float var13 = (var24 - TEXT_44) * var25;
                     Render2D.drawItemWithCount(var30, var12, var13, var25, true, this.batchedItemEntrys[var29]);
                  }
               }
            } finally {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket());
               RenderContext.popMatrices();
            }
         }
      }
   }

   @Generated
   public ItemListSetting getElementy() {
      return this.elementy;
   }

   @Generated
   public SliderSetting getSize() {
      return this.size;
   }

   @Override
   public List<Setting<?>> getSettings() {
      return List.of(this.elementy, this.size, this.glow, this.razmytie, this.steklo);
   }

   @Generated
   public CheckboxSetting getOtGolovy() {
      return this.otGolovy;
   }

   @Generated
   public CheckboxSetting getZamenitSkin() {
      return this.zamenitSkin;
   }

   @Override
   public void onEnable() {
      try {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager5().applyTheme();
      } catch (Throwable var2) {
      }

      DimasikClient.getDimasikClient().getClientManagerRegistry().getHudEditor().enable();
   }

   @Generated
   public ItemListSetting getItemListSetting2() {
      return this.itemListSetting2;
   }

   @Generated
   public MultiChoiceSetting getPotions() {
      return this.potions;
   }

   @Generated
   public CheckboxSetting getRazmytie() {
      return this.razmytie;
   }

   @Generated
   public SliderSetting getCountChastits() {
      return this.countChastits;
   }

   @Generated
   public CheckboxSetting getPokazPeremescheniya() {
      return this.pokazPeremescheniya;
   }

   @Generated
   public SliderSetting getSmenaPodskazok() {
      return this.smenaPodskazok;
   }

   @Generated
   public SliderSetting getSize3d() {
      return this.size3d;
   }
}
