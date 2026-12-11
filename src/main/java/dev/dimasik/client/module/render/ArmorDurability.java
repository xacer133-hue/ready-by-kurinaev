package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Fonts;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;

public final class ArmorDurability extends Module {
   private static ArmorDurability armorDurability;
   private final CheckboxSetting sebe;
   private final CheckboxSetting vragakh;
   private static final String ARMORDURABILITY = "ArmorDurability";
   private static final String POKAZYVAET_DURABILITY_BRONI = "Показывает прочность брони";
   private static final String SEBE = "На себе";
   private static final String VRAGAKH = "На врагах";
   private static final double TEXT_12 = 255.0;
   private static final double TEXT_22 = 100.0;
   private static final float TEXT_32 = 9.0F;
   private static final float TEXT_42 = 8.0F;
   private static final float TEXT_5 = 0.5F;
   private static final float TEXT_6 = 16.0F;

   public int getDurabilityPercent(ItemStack var1) {
      int var2 = var1.getMaxDamage();
      return var2 <= 0 ? 100 : (int)Math.round((var2 - var1.getDamageValue()) * TEXT_22 / var2);
   }

   public void render(ItemStack var1, float var2, float var3, float var4, boolean var5) {
      String var6 = this.getDurabilityPercent(var1) + "";
      int var7 = Math.max(7, Math.round(TEXT_32 * var4));
      float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var6, var7);
      float var9 = var2 + TEXT_42 * var4 - var8 * TEXT_5;
      float var10 = var5 ? var3 - var7 - 1.0F * var4 : var3 + TEXT_6 * var4 + 1.0F * var4;
      RenderContext.drawText(Fonts.getMediumFontPacket(), var6, var9, var10, var7, this.getDurabilityColor(var1));
   }

   public int getDurabilityColor(ItemStack var1) {
      int var2 = var1.getBarColor();
      return ColorHelper.packArgb(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, TEXT_12);
   }

   public boolean shouldShow(ItemStack var1, boolean var2) {
      if (!this.isEnabled() || var1 == null || var1.isEmpty()) {
         return false;
      } else {
         return !var1.is(ItemTags.DURABILITY_ENCHANTABLE) ? false : var2 ? this.sebe.getValue() : this.vragakh.getValue();
      }
   }

   public ArmorDurability() {
      super(ARMORDURABILITY, POKAZYVAET_DURABILITY_BRONI, Category.RENDER);
      this.sebe = new CheckboxSetting(SEBE, true);
      this.vragakh = new CheckboxSetting(VRAGAKH, true);
      armorDurability = this;
      this.addSettings(this.sebe, this.vragakh);
   }

   public static ArmorDurability getArmorDurability() {
      return armorDurability;
   }
}
