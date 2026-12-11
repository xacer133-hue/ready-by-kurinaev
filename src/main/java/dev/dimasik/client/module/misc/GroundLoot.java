package dev.dimasik.client.module.misc;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Camera;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GroundLoot extends Module {
   private static final long TEXT_12 = 8000L;
   private final ItemListSetting items;
   private final SliderSetting radius;
   private final CheckboxSetting notification;
   private final Map<Integer, Long> map;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String GROUNDLOOT = "GroundLoot";
   private static final String HIGHLIGHT_I_TOST = "Подсветка и тост, если рядом на земле донат, осколки, элитры, тотем или голова";
   private static final String ITEMS = "Предметы";
   private static final String DONAT = "Донат";
   private static final String OSKOLKI = "Осколки";
   private static final String ELITRY = "Элитры";
   private static final String TOTEM = "Тотем";
   private static final String GOLOVA = "Голова";
   private static final String RADIUS = "Радиус";
   private static final float TEXT_22 = 24.0F;
   private static final float TEXT_32 = 8.0F;
   private static final float TEXT_42 = 48.0F;
   private static final String NOTIFICATION = "Уведомление";
   private static final long TEXT_5 = 8000L;
   private static final double TEXT_6 = 150.0;
   private static final double TEXT_7 = 70.0;
   private static final double TEXT_8 = 255.0;
   private static final double TEXT_9 = 0.18;
   private static final double TEXT_10 = 220.0;
   private static final String DONAT2 = "Донат";
   private static final String DONAT3 = "донат";
   private static final String OSKOLKI2 = "Осколки";
   private static final String OSKOLOK = "осколок";
   private static final String TOTEM2 = "Тотем";
   private static final String TOTEM3 = "тотем";
   private static final String ELITRY2 = "Элитры";
   private static final String ELITRY3 = "элитры";
   private static final String GOLOVA2 = "Голова";
   private static final String GOLOVA3 = "голова";
   private static final String LUT = "лут";
   private static final String OSKOLOK2 = "осколок";

   private void render(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = var1.getPosition();
         float var4 = var1.getValue();
         Camera var5 = mc.gameRenderer.mainCamera();
         Vec3 var6 = new Vec3(0.0, 0.0, TEXT_6).xRot((float)(-Math.toRadians(var5.xRot()))).yRot((float)(-Math.toRadians(var5.yRot())));
         VertexConsumer var7 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         VertexConsumer var8 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType2);

         for (ItemEntity var10 : mc.level
            .getEntitiesOfClass(ItemEntity.class, mc.player.getBoundingBox().inflate(this.radius.getValue().floatValue()), this::isValidLoot)) {
            int var11 = getColor(var10.getItem());
            int var12 = ColorHelper.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, TEXT_7);
            int var13 = ColorHelper.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, TEXT_8);
            AABB var14 = var10.getBoundingBox().inflate(TEXT_9);
            BoxRenderer.renderBox(var2, var8, var3, var14.minX, var14.minY, var14.minZ, var14.maxX, var14.maxY, var14.maxZ, var12, true);
            BoxRenderer.renderBox(var2, var7, var3, var14.minX, var14.minY, var14.minZ, var14.maxX, var14.maxY, var14.maxZ, var13);
            Vec3 var15 = new Vec3(Mth.lerp(var4, var10.xo, var10.getX()), Mth.lerp(var4, var10.yo, var10.getY()), Mth.lerp(var4, var10.zo, var10.getZ()))
               .subtract(var3);
            BoxRenderer.addLine(
               var2.last(),
               var7,
               (float)var6.x,
               (float)var6.y,
               (float)var6.z,
               (float)var15.x,
               (float)var15.y,
               (float)var15.z,
               ColorHelper.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, TEXT_10)
            );
         }
      }
   }

   private boolean isValidLoot(Entity var1) {
      if (!(var1 instanceof ItemEntity var2 && var2.isAlive() && !var2.isRemoved())) {
         return false;
      } else {
         return mc.player.distanceToSqr(var2) > this.radius.getValue() * this.radius.getValue() ? false : this.getCategory2(var2.getItem()) != null;
      }
   }

   private static int getColor(ItemStack var0) {
      int var1 = extractNameColor(var0);
      if (var1 != 0) {
         return var1;
      } else {
         Item var2 = var0.getItem();
         if (isShard(var0)) {
            return ColorHelper.packRgb(255, 230, 90);
         } else if (isTotem(var0)) {
            return ColorHelper.packRgb(255, 210, 70);
         } else if (var2 == Items.ELYTRA) {
            return ColorHelper.packRgb(90, 210, 255);
         } else {
            return isHeadItem(var2) ? ColorHelper.packRgb(255, 170, 210) : ColorHelper.packRgb(255, 40, 200);
         }
      }
   }

   private static boolean isHeadItem(Item var0) {
      return var0 == Items.PLAYER_HEAD
         || var0 == Items.ZOMBIE_HEAD
         || var0 == Items.CREEPER_HEAD
         || var0 == Items.SKELETON_SKULL
         || var0 == Items.WITHER_SKELETON_SKULL
         || var0 == Items.DRAGON_HEAD
         || var0 == Items.PIGLIN_HEAD;
   }

   private static int extractNameColor(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         AtomicInteger var1 = new AtomicInteger(0);
         var0.getHoverName().visit((var1x, var2) -> {
            if (var1.get() == 0 && var2 != null && !var2.isBlank()) {
               TextColor var3 = var1x.getColor();
               if (var3 == null) {
                  return Optional.empty();
               }

               var1.set(var3.getValue());
               return Optional.of(Boolean.TRUE);
            } else {
               return Optional.empty();
            }
         }, Style.EMPTY);
         return var1.get();
      } else {
         return 0;
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         long var2 = System.currentTimeMillis();
         double var4 = this.radius.getValue().floatValue();

         for (ItemEntity var7 : mc.level.getEntitiesOfClass(ItemEntity.class, mc.player.getBoundingBox().inflate(var4), this::isValidLoot)) {
            if (this.notification.getValue()) {
               Long var8 = this.map.get(var7.getId());
               if (var8 == null || var2 - var8 >= TEXT_5) {
                  this.map.put(var7.getId(), var2);
                  ItemStack var9 = var7.getItem();
                  String var10 = this.getItemName(var9);
                  NotificationManager.add("", Component.literal(var10 + ""), "", -1, var9.copy());
               }
            }
         }

         Iterator var11 = this.map.entrySet().iterator();

         while (var11.hasNext()) {
            int var12 = (Integer)((Entry)var11.next()).getKey();
            if (mc.level.getEntity(var12) == null) {
               var11.remove();
            }
         }
      } else {
         this.map.clear();
      }
   }

   private String getItemName(ItemStack var1) {
      String var2 = this.getCategory2(var1);
      if (var2 == null) {
         return LUT;
      }

      String var3 = StringUtil.stripColor(var1.getHoverName().getString()).trim();
      return var3.isEmpty() ? var2 : var3;
   }

   private String getCategory2(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Item var2 = var1.getItem();
         if (this.items.isOptionEnabled(DONAT2) && LootTracker.isLootItem(var1)) {
            return DONAT3;
         } else if (this.items.isOptionEnabled(OSKOLKI2) && isShard(var1)) {
            return OSKOLOK;
         } else if (this.items.isOptionEnabled(TOTEM2) && isTotem(var1)) {
            return TOTEM3;
         } else if (this.items.isOptionEnabled(ELITRY2) && var2 == Items.ELYTRA) {
            return ELITRY3;
         } else {
            return this.items.isOptionEnabled(GOLOVA2) && isHeadItem(var2) ? GOLOVA3 : null;
         }
      } else {
         return null;
      }
   }

   private static boolean isShard(ItemStack var0) {
      String var1 = StringUtil.stripColor(var0.getHoverName().getString()).trim();
      String var2 = var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
      if (!var2.contains(OSKOLOK2)) {
         return false;
      }

      String var3 = StringUtil.stripColor(Component.translatable(var0.getItem().getDescriptionId()).getString()).trim();
      return !var1.equalsIgnoreCase(var3);
   }

   private static boolean isTotem(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.is(Items.TOTEM_OF_UNDYING)) {
         String var1 = StringUtil.stripColor(var0.getHoverName().getString()).trim();
         String var2 = StringUtil.stripColor(Component.translatable(Items.TOTEM_OF_UNDYING.getDescriptionId()).getString()).trim();
         return !var1.equalsIgnoreCase(var2);
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   public GroundLoot() {
      super(GROUNDLOOT, HIGHLIGHT_I_TOST, Category.MISC);
      this.items = new ItemListSetting(
         ITEMS,
         new ModuleOption(DONAT, true),
         new ModuleOption(OSKOLKI, true),
         new ModuleOption(ELITRY, true),
         new ModuleOption(TOTEM, true),
         new ModuleOption(GOLOVA, true)
      );
      this.radius = new SliderSetting(RADIUS, TEXT_22, TEXT_32, TEXT_42).setValue4(1.0F);
      this.notification = new CheckboxSetting(NOTIFICATION, true);
      this.map = new HashMap<>();
      this.eventListener = this::tick;
      this.eventListener2 = this::render;
      this.addSettings(this.items, this.radius, this.notification);
   }
}
