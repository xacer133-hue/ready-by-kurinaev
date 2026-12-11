package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TrapRegistry implements MinecraftAccess {
   private static TrapRegistry trapRegistry;
   private final Map<TrapRegistry.TrapDefinition, Long> map = new EnumMap<>(TrapRegistry.TrapDefinition.class);
   private boolean enabled2;
   private static final String REALLYWORLD = "reallyworld";
   private static final float TEXT_1 = 1000.0F;
   private static final long TEXT_2 = 500L;
   private static final float TEXT_3 = 1000.0F;
   private static final String S = "\\s+";
   private static final String TEXT_4 = " ";

   public void tick() {
      if (this.isReallyWorld() && mc.player != null && mc.gui.screen() == null) {
         TrapRegistry.TrapDefinition var1 = getTrapByMode(mc.player.getMainHandItem(), TrapRegistry.TrapTriggerMode.USE);
         if (var1 == null) {
            var1 = getTrapByMode(mc.player.getOffhandItem(), TrapRegistry.TrapTriggerMode.USE);
         }

         if (var1 != null) {
            this.markCooldown(var1);
         }
      }
   }

   public boolean isTrapActive(Item var1) {
      if (!this.isReallyWorld()) {
         return false;
      }

      long var2 = System.currentTimeMillis();

      for (TrapRegistry.TrapDefinition var7 : TrapRegistry.TrapDefinition.values()) {
         if (var7.item == var1) {
            Long var8 = this.map.get(var7);
            if (var8 != null && var8 > var2) {
               return true;
            }
         }
      }

      return false;
   }

   public List<TrapRegistry.TrapEntry> getActiveTraps() {
      ArrayList var1 = new ArrayList();
      if (this.isReallyWorld() && mc.player != null) {
         long var2 = System.currentTimeMillis();

         for (TrapRegistry.TrapDefinition var7 : TrapRegistry.TrapDefinition.values()) {
            Long var8 = this.map.get(var7);
            if (var8 != null) {
               float var9 = (float)(var8 - var2) / TEXT_1;
               if (!(var9 <= 0.0F)) {
                  var1.add(new TrapRegistry.TrapEntry(var7, Component.literal(var7.text), var9, var7.item));
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static String normalizeName(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(S, TEXT_4).trim();
   }

   public static TrapRegistry getInstance() {
      if (trapRegistry == null) {
         trapRegistry = new TrapRegistry();
      }

      return trapRegistry;
   }

   private TrapRegistry() {
   }

   public static TrapRegistry.TrapDefinition findDefinition(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = normalizeName(StringUtil.stripColor(var0.getHoverName().getString()));
         if (var1.isEmpty()) {
            return null;
         }

         for (TrapRegistry.TrapDefinition var5 : TrapRegistry.TrapDefinition.values()) {
            if (var0.getItem() == var5.item && var5.matchesName(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public boolean isReallyWorld() {
      if (mc.getConnection() == null) {
         return false;
      }

      ServerData var1 = mc.getConnection().getServerData();
      return var1 != null && var1.ip != null ? var1.ip.toLowerCase(Locale.ROOT).contains(REALLYWORLD) : false;
   }

   private static TrapRegistry.TrapDefinition getTrapByMode(ItemStack var0, TrapRegistry.TrapTriggerMode var1) {
      TrapRegistry.TrapDefinition var2 = findDefinition(var0);
      return var2 != null && var2.trapTriggerMode == var1 ? var2 : null;
   }

   private void markCooldown(TrapRegistry.TrapDefinition var1) {
      Long var2 = this.map.get(var1);
      long var3 = System.currentTimeMillis();
      if (var2 == null || var2 <= var3 + TEXT_2) {
         this.map.put(var1, var3 + (long)(var1.value * TEXT_3));
      }
   }

   public boolean isTrapActive(TrapRegistry.TrapDefinition var1) {
      if (var1 != null && this.isReallyWorld()) {
         Long var2 = this.map.get(var1);
         return var2 != null && var2 > System.currentTimeMillis();
      } else {
         return false;
      }
   }

   public void update() {
      if (this.isReallyWorld() && mc.player != null) {
         boolean var1 = mc.player.isShiftKeyDown() || mc.options.keyShift.isDown();
         if (var1 && !this.enabled2 && mc.gui.screen() == null) {
            TrapRegistry.TrapDefinition var2 = getTrapByMode(mc.player.getOffhandItem(), TrapRegistry.TrapTriggerMode.SNEAK_OFFHAND);
            if (var2 != null) {
               this.markCooldown(var2);
            }
         }

         this.enabled2 = var1;
         long var4 = System.currentTimeMillis();
         this.map.entrySet().removeIf(var2x -> var2x.getValue() <= var4);
      } else {
         this.enabled2 = false;
         this.map.clear();
      }
   }

   public record TrapEntry(TrapRegistry.TrapDefinition item, Component name, float remaining, Item icon) {
   }

   public enum TrapTriggerMode {
      USE,
      SNEAK_OFFHAND;
   }

   public enum TrapDefinition {
      TRAP("Ловушка", Items.HEART_OF_THE_SEA, TrapRegistry.TrapTriggerMode.USE, 60.0F),
      ENDER_TRAP("Эндер Ловушка", Items.HEART_OF_THE_SEA, TrapRegistry.TrapTriggerMode.USE, 60.0F),
      ANTI_FLIGHT("Анти Полет", Items.FIREWORK_STAR, TrapRegistry.TrapTriggerMode.SNEAK_OFFHAND, 1800.0F),
      DARK_PULSE("Тёмный Пульс", Items.FIREWORK_STAR, TrapRegistry.TrapTriggerMode.SNEAK_OFFHAND, 180.0F),
      STONE_TRAP("Каменная ловушка", Items.FIREWORK_STAR, TrapRegistry.TrapTriggerMode.USE, 90.0F, true),
      HELL_TRAP("Адская ловушка", Items.NETHERITE_SCRAP, TrapRegistry.TrapTriggerMode.USE, 120.0F, true);

      public final String text;
      public final String text2;
      public final Item item;
      public final TrapRegistry.TrapTriggerMode trapTriggerMode;
      public final float value;
      public final boolean enabled;

      TrapDefinition(String var3, Item var4, TrapRegistry.TrapTriggerMode var5, float var6) {
         this(var3, var4, var5, var6, false);
      }

      TrapDefinition(String var3, Item var4, TrapRegistry.TrapTriggerMode var5, float var6, boolean var7) {
         this.text = var3;
         this.text2 = TrapRegistry.normalizeName(var3);
         this.item = var4;
         this.trapTriggerMode = var5;
         this.value = var6;
         this.enabled = var7;
      }

      public boolean matchesName(String var1) {
         return this.enabled ? var1.contains(this.text2) : var1.equals(this.text2);
      }

      public String getText() {
         return this.text;
      }

      public Item getItem() {
         return this.item;
      }

      public TrapRegistry.TrapTriggerMode getTrapTriggerMode() {
         return this.trapTriggerMode;
      }
   }
}
