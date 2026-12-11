package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.module.render.Hud;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class NotificationManager extends ClientListener implements MinecraftAccess {
   private static final float TEXT_1 = 16.0F;
   private static final List<Notification> notificationList = new LinkedList<>();
   private final ArrayList<Notification> notificationList2 = new ArrayList<>(10);
   private boolean enabled;
   private final DurabilityNotifier durabilityNotifier = new DurabilityNotifier();
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private final EventListener<Render2DEvent> eventListener2 = new EventListener<Render2DEvent>() {
      @Override
      public int getDefaultPitch() {
         return -90;
      }

      public void onAimTarget(Render2DEvent var1) {
         NotificationManager.this.renderNotifications(var1);
      }
   };
   private static final String NOTIFICATIONS = "Уведомления";
   private static final long TEXT_2 = 3500L;
   private static final String NOTIFICATIONS2 = "Уведомления";
   private static final double amount = Double.MAX_VALUE;
   private static final double TEXT_3 = 16.0;
   private static final double TEXT_4 = 16.0;
   private static final String TNT_NEAR_RASSTOYANIE = "TNT рядом — расстояние %.1f блоков, взорвётся через %.1f сек.";
   private static final float TEXT_5 = 20.0F;
   private static final String NOTIFICATIONS3 = "Уведомления";
   private static final float TEXT_6 = 0.001F;
   private static final float TEXT_7 = 36.0F;
   private static final float TEXT_8 = 4.0F;
   private static final float TEXT_9 = 0.001F;
   private static final float TEXT_10 = 36.0F;
   private static final float TEXT_11 = 36.0F;
   private static final float TEXT_12 = 0.5F;

   private static void addNotification(Notification var0) {
      addNotification(var0, NotificationType.OTHER);
   }

   public static boolean canShow(NotificationType var0) {
      if (!ConfigLoadingState.isLoading() && mc.player != null && mc.level != null) {
         ClientManagerRegistry var1 = DimasikClient.getDimasikClient().getClientManagerRegistry();
         if (var1 == null) {
            return false;
         }

         Hud var2 = var1.getManager().getHud();
         return var2.isEnabled() && var2.getElementy().isOptionEnabled(NOTIFICATIONS) && var0.isEnabledFor(var2.getItemListSetting());
      } else {
         return false;
      }
   }

   public static void addNotification(String var0, Component var1, int var2, NotificationType var3) {
      if (canShow(var3)) {
         addNotification(new NotificationEntry(var0, var1, var2), var3);
      }
   }

   public static void notify(String var0, String var1, String var2, int var3) {
      addNotification(var0, var1, var3);
   }

   public static void addEntry(String var0, Component var1, int var2) {
      addNotification(new NotificationEntry(var0, var1, var2));
   }

   public static void addItemNotification(Component var0, ItemStack var1, int var2) {
      pushNotification(var0, var1, var2, NotificationType.OTHER);
   }

   public void renderNotifications(Render2DEvent var1) {
      if (mc.getWindow() != null) {
         ClientManagerRegistry var2 = DimasikClient.getDimasikClient().getClientManagerRegistry();
         if (var2 != null) {
            NotificationsHud var3 = var2.getHudEditor().getNotificationsHud();
            Hud var4 = var2.getManager().getHud();
            if (!ConfigLoadingState.isLoading() && mc.player != null && mc.level != null && var4.isEnabled() && var4.getElementy().isOptionEnabled(NOTIFICATIONS3)) {
               synchronized (notificationList) {
                  notificationList.removeIf(var1x -> !var1x.getNotificationType().isEnabledFor(var4.getItemListSetting()) || var1x.isActive() && var1x.getAnimation2().isFinished());
                  this.notificationList2.clear();
                  this.notificationList2.addAll(notificationList);
               }

               var3.updateNotification();
               Notification var22 = var3.getNotification();
               Notification var6 = var3.getNotification2();
               float var7 = var22 == null ? 0.0F : var22.getWidth();
               if (var6 != null && var6.getAnimation2().getValue() > TEXT_6) {
                  var7 = Math.max(var7, var6.getWidth());
               }

               for (Notification var9 : this.notificationList2) {
                  var7 = Math.max(var7, var9.getWidth());
               }

               int var23 = this.notificationList2.size() + (var22 == null ? 0 : 1);
               var3.setValue3(var7);
               var3.setValue4(var23 == 0 ? 0.0F : var23 * TEXT_7 - TEXT_8);
               if (var23 != 0) {
                  float var24 = GuiScaleUtil.getGuiScale();
                  float var10 = var3.getLayoutY();
                  float var11 = 0.0F;
                  Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

                  try {
                     if (var22 != null) {
                        if (var6 != null && var6.getAnimation2().getValue() > TEXT_9) {
                           this.render(var6, var10, var24, var11);
                        }

                        this.render(var22, var10, var24, var11);
                        var11 += TEXT_10;
                     }

                     for (Notification var13 : this.notificationList2) {
                        this.render(var13, var10, var24, var11);
                        var11 += TEXT_11;
                     }
                  } finally {
                     Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
                     GuiShapeBatcher.flushRoundedRects();
                  }
               }
            } else {
               synchronized (notificationList) {
                  notificationList.clear();
               }

               var3.setValue3(0.0F);
               var3.setValue4(0.0F);
               var3.render();
            }
         }
      }
   }

   private void render(Notification var1, float var2, float var3, float var4) {
      float var5 = (mc.getWindow().getScreenWidth() - var1.getWidth() * var3) * TEXT_12;
      RenderContext.pushMatrix(var5, var2);

      try {
         var1.updateAnimation(var5, var2, var4);
      } finally {
         RenderContext.popMatrices();
      }
   }

   public static void pushNotification(Component var0, ItemStack var1, int var2, NotificationType var3) {
      if (canShow(var3)) {
         addNotification(new NotificationEntry("", var0, var2, var1, TEXT_2), var3);
      }
   }

   public static void addNotification(String var0, String var1, int var2) {
      addNotification(new NotificationEntry(var0, var1, var2));
   }

   private static void addNotification(Notification var0, NotificationType var1) {
      if (canShow(var1)) {
         var0.setNotificationType(var1);
         synchronized (notificationList) {
            notificationList.add(0, var0);

            for (int var3 = 10; var3 < notificationList.size(); var3++) {
               notificationList.get(var3).setEnabled();
            }
         }
      }
   }

   public static boolean hasNotifications() {
      return !notificationList.isEmpty();
   }

   public static void add(String var0, Component var1, String var2, int var3, ItemStack var4) {
      addNotification(new NotificationEntry(var0, var1, var3, var4));
   }

   private void onTick(PlayerTickEvent var1) {
      if (ConfigLoadingState.isLoading()) {
         this.enabled = false;
         this.durabilityNotifier.reset();
      } else if (mc.player != null && mc.level != null) {
         Hud var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud();
         if (var2.isEnabled() && var2.getElementy().isOptionEnabled(NOTIFICATIONS2)) {
            this.durabilityNotifier.update(mc.player, canShow(NotificationType.ARMOR), canShow(NotificationType.EFFECTS));
            if (!canShow(NotificationType.TNT)) {
               this.enabled = false;
            } else {
               PrimedTnt var3 = null;
               double var4 = amount;

               for (PrimedTnt var7 : mc.level.getEntitiesOfClass(PrimedTnt.class, mc.player.getBoundingBox().inflate(TEXT_3), var0 -> true)) {
                  double var8 = var7.distanceTo(mc.player);
                  if (!(var8 > TEXT_4) && !(var8 >= var4)) {
                     var3 = var7;
                     var4 = var8;
                  }
               }

               if (var3 == null) {
                  this.enabled = false;
               } else {
                  if (!this.enabled) {
                     this.enabled = true;
                     String var10 = String.format(Locale.ROOT, TNT_NEAR_RASSTOYANIE, var4, Math.max(0, var3.getFuse()) / TEXT_5);
                     pushNotification(Component.literal(var10), new ItemStack(Items.TNT), ColorHelper.packRgb(255, 55, 55), NotificationType.TNT);
                  }
               }
            }
         } else {
            this.enabled = false;
            this.durabilityNotifier.reset();
         }
      } else {
         this.enabled = false;
         this.durabilityNotifier.reset();
      }
   }

   public static void addMessage(String var0, Component var1, String var2, int var3) {
      addEntry(var0, var1, var3);
   }
}
