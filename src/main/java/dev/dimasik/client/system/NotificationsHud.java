package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.ItemListSetting;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

public final class NotificationsHud extends HudElementBase implements HudElement {
   private final ItemListSetting itemListSetting;
   private final ArrayList<NotificationType> notificationTypeList = new ArrayList<>();
   private final SettingsPopup notifications;
   private Notification notification;
   private Notification notification2;
   private NotificationType notificationType;
   private long time;
   private static final String NOTIFICATIONS = "Notifications";
   private static final float TEXT_1 = -1.0F;
   private static final String NOTIFICATIONS2 = "Уведомления";
   private static final String POKAZYVAT = "Показывать";
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 0.5F;
   private static final float TEXT_4 = 42.0F;
   private static final long TEXT_5 = 2000000000L;
   private static final String VYBERITE_NOTIFICATIONS_CHEREZ = "Выберите уведомления через ПКМ";
   private static final String PLAYER = "Player";
   private static final String TNT_NEAR_VZORVETSYA = "TNT рядом — взорвётся через 2 сек.";
   private static final String H = "H";
   private static final String MODULE_BEAUTIFUL_ENABLED = "Модуль Beautiful включён";
   private static final String H2 = "H";
   private static final String INVENTORY_OTSORTIROVAN = "Инвентарь отсортирован";
   private static final long TEXT_6 = 2000L;

   public float getWidth() {
      return this.value2;
   }

   @Override
   public void render() {
      this.notifications.resetToggles();
      this.clear();
   }

   @Override
   public void render20() {
      this.notifications.reset();
   }

   @Override
   public float getLayoutY() {
      return this.getValue2() + HudLayoutScaler.getOffset(this);
   }

   public NotificationsHud(ItemListSetting var1) {
      super(NOTIFICATIONS, 0.0F, TEXT_1, 0.0F, 0.0F);
      this.itemListSetting = var1;
      this.notifications = new SettingsPopup(NOTIFICATIONS2, POKAZYVAT, var1);
   }

   private Notification createNotification(NotificationType var1) {
      ItemStack var2 = ItemStack.EMPTY;
      String var3 = "";
      int var5 = ColorHelper.getRainbowColor(0);
      String var4;
      if (var1 == null) {
         var4 = VYBERITE_NOTIFICATIONS_CHEREZ;
      } else {
         switch (var1) {
            case ARMOR:
               var2 = new ItemStack(ThreadLocalRandom.current().nextBoolean() ? Items.DIAMOND_HELMET : Items.DIAMOND_CHESTPLATE);
               int var7 = ThreadLocalRandom.current().nextBoolean() ? 5 : 10;
               var2.setDamageValue(var2.getMaxDamage() - Math.max(1, var2.getMaxDamage() * var7 / 100));
               var4 = var2.getHoverName().getString() + var7;
               var5 = ColorHelper.packRgb(255, 180, 65);
               break;
            case EFFECTS:
               var2 = new ItemStack(Items.POTION);
               var2.set(DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(MobEffects.SPEED, 40)));
               var4 = PotionContents.getPotionDescription(MobEffects.SPEED, 0).getString() + "";
               break;
            case SELF_USE:
            case PLAYER_USE:
               var2 = new ItemStack(ThreadLocalRandom.current().nextBoolean() ? Items.GOLDEN_APPLE : Items.ENCHANTED_GOLDEN_APPLE);
               String var6 = var1 == NotificationType.SELF_USE ? mc.player.getName().getString() : PLAYER;
               var4 = var6 + var2.getHoverName().getString();
               break;
            case TNT:
               var2 = new ItemStack(Items.TNT);
               var4 = TNT_NEAR_VZORVETSYA;
               var5 = ColorHelper.packRgb(255, 70, 70);
               break;
            case MODULES:
               var3 = H;
               var4 = MODULE_BEAUTIFUL_ENABLED;
               break;
            default:
               var3 = H2;
               var4 = INVENTORY_OTSORTIROVAN;
         }
      }

      return new NotificationEntry(var3, Component.literal(var4), var5, var2, TEXT_6);
   }

   @Generated
   public Notification getNotification() {
      return this.notification;
   }

   @Override
   public void setValue(float var1) {
   }

   @Override
   public float getValue() {
      return (mc.getWindow().getScreenWidth() - this.getScaledWidth()) * TEXT_2;
   }

   @Override
   public float getValue2() {
      float var1 = this.value2 < 0.0F ? mc.getWindow().getScreenHeight() * TEXT_3 + TEXT_4 : this.value2;
      return Math.clamp(var1, 0.0F, Math.max(0.0F, mc.getWindow().getScreenHeight() - this.getScaledValue()));
   }

   public void clear() {
      this.notification = null;
      this.notification2 = null;
      this.notificationType = null;
      this.time = 0L;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!(mc.gui.screen() instanceof ChatScreen) || !this.isVisible()) {
         return false;
      } else if (this.notifications.onMouseClicked(var1, var2, var3)) {
         return true;
      } else if (var3 == 1 && WorldToScreen.isPointInRect(var1, var2, this.getValue(), this.getLayoutY(), this.getScaledWidth(), this.getScaledValue())) {
         this.notifications.updatePosition(this.getValue(), this.getLayoutY(), this.getScaledWidth());
         return true;
      } else {
         return false;
      }
   }

   @Generated
   public Notification getNotification2() {
      return this.notification2;
   }

   public void updateNotification() {
      if (mc.gui.screen() instanceof ChatScreen && mc.player != null) {
         long var1 = System.nanoTime();
         if (this.notification == null
            || var1 >= this.time
            || this.notificationType != null && !this.notificationType.isEnabledFor(this.itemListSetting)
            || this.notificationType == null && !this.itemListSetting.getValue().stream().noneMatch(var0 -> var0.getEnabled())) {
            this.notificationTypeList.clear();

            for (NotificationType var6 : NotificationType.values()) {
               if (var6.isEnabledFor(this.itemListSetting)) {
                  this.notificationTypeList.add(var6);
               }
            }

            if (this.notificationTypeList.size() > 1) {
               this.notificationTypeList.remove(this.notificationType);
            }

            NotificationType var7 = this.notificationTypeList.isEmpty() ? null : this.notificationTypeList.get(ThreadLocalRandom.current().nextInt(this.notificationTypeList.size()));
            this.notification2 = this.notification;
            if (this.notification2 != null) {
               this.notification2.setEnabled();
            }

            this.notification = this.createNotification(var7);
            this.notificationType = var7;
            this.time = var1 + TEXT_5;
         }
      } else {
         this.clear();
      }
   }

   @Generated
   public SettingsPopup getNotifications() {
      return this.notifications;
   }
}
