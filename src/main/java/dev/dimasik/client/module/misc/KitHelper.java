package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.Fonts;
import java.util.ArrayList;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.joml.Matrix4f;

public class KitHelper extends Module {
   private static final int TEXT_16 = 10;
   private static final int TEXT_22 = 3;
   private static final int TEXT_32 = 2;
   private static final int TEXT_42 = 2;
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final ItemListSetting proveryat;
   private final CategoryAnimation animation2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private String text3;
   private static final String KITHELPER = "KitHelper";
   private static final String PREDUPREZHDAET_IF_NO = "Предупреждает, если нет тотема или мало гепла, перлов и бафов";
   private static final String PROVERYAT = "Проверять";
   private static final String TOTEM = "Тотем";
   private static final String GEPL = "Гепл";
   private static final String PERLY = "Перлы";
   private static final String ZELYA = "Зелья";
   private static final float TEXT_5 = 12.0F;
   private static final float TEXT_6 = 0.01F;
   private static final float TEXT_7 = 0.82F;
   private static final float TEXT_8 = 0.18F;
   private static final float TEXT_9 = 280.0F;
   private static final float TEXT_10 = 18.0F;
   private static final float TEXT_11 = 11.0F;
   private static final float TEXT_12 = 0.18F;
   private static final float TEXT_13 = 200.0F;
   private static final float TEXT_14 = 255.0F;
   private static final String TOTEM2 = "Тотем";
   private static final String TOTEM3 = "тотем";
   private static final String GEPL2 = "Гепл";
   private static final String GEPL3 = "гепл";
   private static final String PERLY2 = "Перлы";
   private static final String PERLY3 = "перлы";
   private static final String ZELYA2 = "Зелья";
   private static final String BAFY = "бафы";
   private static final String TEXT_15 = ", ";

   private String getMissingItems() {
      if (mc.player == null) {
         return "";
      }

      ArrayList var1 = new ArrayList();
      if (this.proveryat.isOptionEnabled(TOTEM2) && this.countItems(Items.TOTEM_OF_UNDYING) <= 0) {
         var1.add(TOTEM3);
      }

      if (this.proveryat.isOptionEnabled(GEPL2) && this.countItems(Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE) < 10) {
         var1.add(GEPL3);
      }

      if (this.proveryat.isOptionEnabled(PERLY2) && this.countItems(Items.ENDER_PEARL) < 3) {
         var1.add(PERLY3);
      }

      if (this.proveryat.isOptionEnabled(ZELYA2) && this.countItems(Items.SPLASH_POTION, Items.LINGERING_POTION, Items.POTION) < 2) {
         var1.add(BAFY);
      }

      return var1.isEmpty() ? "" : String.join(TEXT_15, var1) + "";
   }

   public KitHelper() {
      super(KITHELPER, PREDUPREZHDAET_IF_NO, Category.MISC);
      this.proveryat = new ItemListSetting(
         PROVERYAT,
         new ModuleOption(TOTEM, true),
         new ModuleOption(GEPL, true),
         new ModuleOption(PERLY, true),
         new ModuleOption(ZELYA, true)
      );
      this.animation2 = new CategoryAnimation(0.0F, TEXT_5, EasingCurves.doubleTransform6);
      this.eventListener = this::update;
      this.eventListener2 = this::render;
      this.text3 = "";
      this.addSettings(this.proveryat);
   }

   private int getProtectionLevel(ItemStack var1) {
      if (mc.level == null) {
         return 0;
      }

      try {
         Reference var2 = mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION);
         return EnchantmentHelper.getItemEnchantmentLevel(var2, var1);
      } catch (Throwable var3) {
         return 0;
      }
   }

   private boolean hasFullKit() {
      for (EquipmentSlot var4 : equipmentSlots) {
         if (!this.canUse(mc.player.getItemBySlot(var4))) {
            return false;
         }
      }

      return true;
   }

   private boolean isInventoryOpen() {
      return mc.gui.screen() instanceof InventoryScreen;
   }

   private static int countItems(ItemStack var0, Item... var1) {
      if (var0 != null && !var0.isEmpty()) {
         for (Item var5 : var1) {
            if (var0.is(var5)) {
               return var0.getCount();
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   private void update(PlayerTickEvent var1) {
      this.text3 = this.getMissingItems();
      this.animation2.setTargetValue(this.canUseKit() ? 1.0F : 0.0F);
   }

   private void render(Render2DEvent var1) {
      this.text3 = this.getMissingItems();
      this.animation2.setTargetValue(this.canUseKit() ? 1.0F : 0.0F);
      float var2 = this.animation2.getValue();
      if (!(var2 <= TEXT_6) && !this.text3.isBlank()) {
         float var3 = TEXT_7 + TEXT_8 * Mth.sin((float)System.currentTimeMillis() / TEXT_9);
         float var4 = var2 * var3;
         float var5 = mc.getWindow().getScreenWidth();
         float var6 = mc.getWindow().getScreenHeight();
         byte var7 = 16;
         float var8 = Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(this.text3, var7, 0.0F);
         float var9 = RenderContext.getTextWidth(Fonts.getMediumFontPacket(), var7);
         float var10 = TEXT_10;
         float var11 = TEXT_11;
         float var12 = var8 + var10 * 2.0F;
         float var13 = var9 + var11 * 2.0F;
         float var14 = (var5 - var12) / 2.0F;
         float var15 = var6 * TEXT_12;
         float var16 = var14 + var10;
         float var17 = RenderContext.getRightAlignedX(Fonts.getMediumFontPacket(), this.text3, var15 + var13 / 2.0F, var7);
         RenderContext.setMatrix(new Matrix4f());
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            Render2D.drawRoundedRect4(var14, var15, var12, var13, var13 / 2.0F, ColorHelper.packArgb(28, 16, 4, (int)(TEXT_13 * var2)));
            Render2D.drawText(
               Fonts.getMediumFontPacket(), this.text3, var16, var17, var7, ColorHelper.packArgb(255, 196, 72, (int)(TEXT_14 * var4))
            );
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
         }
      }
   }

   @Override
   public void onDisable() {
      this.animation2.snapTo(0.0F);
      this.text3 = "";
   }

   private boolean canUseKit() {
      if (mc.player == null || mc.level == null) {
         return false;
      } else if (mc.player.isCreative() || mc.player.isSpectator()) {
         return false;
      } else {
         return this.text3.isBlank() ? false : this.hasFullKit() || this.isInventoryOpen();
      }
   }

   private static boolean isArmorItem(Item var0) {
      return var0 == Items.DIAMOND_HELMET
         || var0 == Items.DIAMOND_CHESTPLATE
         || var0 == Items.DIAMOND_LEGGINGS
         || var0 == Items.DIAMOND_BOOTS
         || var0 == Items.NETHERITE_HELMET
         || var0 == Items.NETHERITE_CHESTPLATE
         || var0 == Items.NETHERITE_LEGGINGS
         || var0 == Items.NETHERITE_BOOTS;
   }

   private int countItems(Item... var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < mc.player.getInventory().getContainerSize(); var3++) {
         var2 += countItems(mc.player.getInventory().getItem(var3), var1);
      }

      return var2;
   }

   private boolean canUse(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && isArmorItem(var1.getItem()) ? this.getProtectionLevel(var1) >= 2 : false;
   }
}
