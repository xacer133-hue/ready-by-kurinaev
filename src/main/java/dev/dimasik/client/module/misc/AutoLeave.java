package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.StaffTracker;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.AttackEntityEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.BaritoneBridge;
import dev.dimasik.client.system.StaffList;
import net.minecraft.world.entity.player.Player;

public final class AutoLeave extends Module {
   private static final long TEXT_12 = 15000L;
   private final ItemListSetting livatIf;
   private final MultiChoiceSetting typeUkhoda;
   private final CheckboxSetting livatOnlyKontse;
   private final SliderSetting health;
   private final SliderSetting radius;
   private final CheckboxSetting otklyuchatBaritone;
   private final StaffList staffList;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<AttackEntityEvent> eventListener2;
   private long time;
   private boolean enabled3;
   private String text3;
   private static final String AUTOLEAVE = "AutoLeave";
   private static final String UKHODIT_SERVERA_PRI = "Уходит с сервера при опасных условиях выбранным способом";
   private static final String LIVAT_IF = "Ливать если";
   private static final String MALO_ZDOROVYA = "Мало здоровья";
   private static final String NEAR_PLAYER = "Рядом игрок";
   private static final String ADMINISTRATOR_VANISHE = "Администратор в ванише";
   private static final String TYPE_UKHODA = "Тип ухода";
   private static final String SPAVN = "Спавн";
   private static final String DOMOY = "Домой";
   private static final String KHAB = "Хаб";
   private static final String LIVAT_ONLY_KONTSE = "Ливать только в конце PvP";
   private static final String HEALTH = "Здоровье";
   private static final float TEXT_22 = 15.0F;
   private static final float TEXT_32 = 20.0F;
   private static final String RADIUS = "Радиус";
   private static final float TEXT_42 = 10.0F;
   private static final float TEXT_5 = 50.0F;
   private static final String OTKLYUCHAT_BARITONE = "Отключать Baritone";
   private static final String MALO_ZDOROVYA2 = "Мало здоровья";
   private static final String MALO_ZDOROVYA3 = "мало здоровья";
   private static final String NEAR_PLAYER2 = "Рядом игрок";
   private static final String ADMINISTRATOR_VANISHE2 = "Администратор в ванише";
   private static final String DOMOY2 = "Домой";
   private static final String HOME = "home";
   private static final String KHAB2 = "Хаб";
   private static final String HUB = "hub";
   private static final String SPAWN = "spawn";
   private static final String MALO_ZDOROVYA4 = "Мало здоровья";
   private static final String NEAR_PLAYER3 = "Рядом игрок";
   private static final String ADMINISTRATOR_VANISHE3 = "Администратор в ванише";
   private static final long TEXT_6 = 15000L;
   private static final String NEAR_PLAYER4 = "Рядом игрок";
   private static final String MALO_ZDOROVYA5 = "Мало здоровья";

   private boolean shouldLeave() {
      return this.livatIf.isOptionEnabled(MALO_ZDOROVYA4) || this.livatIf.isOptionEnabled(NEAR_PLAYER3) || this.livatIf.isOptionEnabled(ADMINISTRATOR_VANISHE3);
   }

   private void handleAttack(AttackEntityEvent var1) {
      if (mc.player != null && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof Player var2) {
            if (!this.isFriend(var2)) {
               this.markTime();
            }
         }
      }
   }

   private Player findNearbyPlayer() {
      double var1 = this.radius.getValue() * this.radius.getValue();

      for (Player var4 : mc.level.players()) {
         if (var4 != mc.player && var4.isAlive() && !var4.isSpectator() && !this.isFriend(var4) && mc.player.distanceToSqr(var4) <= var1) {
            return var4;
         }
      }

      return null;
   }

   private void handleLeave(String var1) {
      if (this.livatOnlyKontse.getValue() && this.isRecentlyTriggered()) {
         this.enabled3 = true;
         this.text3 = var1;
         ChatUtil.sendChatMessage(var1 + "");
      } else {
         this.leaveServer(var1);
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.player.connection != null) {
         if (mc.player.hurtTime > 0 && mc.player.getLastHurtByMob() instanceof Player var2 && !this.isFriend(var2)) {
            this.markTime();
         }

         if (!this.enabled3) {
            if (this.livatIf.isOptionEnabled(MALO_ZDOROVYA2) && mc.player.getHealth() <= this.health.getValue()) {
               this.handleLeave(MALO_ZDOROVYA3);
            } else {
               if (this.livatIf.isOptionEnabled(NEAR_PLAYER2)) {
                  Player var4 = this.findNearbyPlayer();
                  if (var4 != null) {
                     this.handleLeave(var4.getGameProfile().name() + "");
                     return;
                  }
               }

               if (this.livatIf.isOptionEnabled(ADMINISTRATOR_VANISHE2)) {
                  this.staffList.updateStaff();
                  StaffList.StaffMemberEntry var5 = this.staffList
                     .getStaffMemberEntryList2()
                     .stream()
                     .filter(var0 -> var0.getStaffDisplayMode() == StaffTracker.StaffDisplayMode.VANISH)
                     .findFirst()
                     .orElse(null);
                  if (var5 != null) {
                     this.handleLeave(var5.getText() + "");
                  }
               }
            }
         } else {
            if (!this.livatOnlyKontse.getValue() || !this.isRecentlyTriggered()) {
               this.leaveServer(this.text3);
            }
         }
      }
   }

   private void markTime() {
      this.time = System.currentTimeMillis();
   }

   private void leaveServer(String var1) {
      if (mc.player != null && mc.player.connection != null) {
         if (this.otklyuchatBaritone.getValue() && BaritoneBridge.isBaritoneLoaded()) {
            BaritoneBridge.cancelPathing();
         }

         String var2;
         if (this.typeUkhoda.matchesOption(DOMOY2)) {
            var2 = HOME;
         } else if (this.typeUkhoda.matchesOption(KHAB2)) {
            var2 = HUB;
         } else {
            var2 = SPAWN;
         }

         mc.player.connection.sendCommand(var2);
         ChatUtil.sendChatMessage(var2 + var1);
         this.disable();
      }
   }

   private boolean isFriend(Player var1) {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name());
   }

   @Override
   public void onDisable() {
      this.time = 0L;
      this.enabled3 = false;
      this.text3 = "";
      super.onDisable();
   }

   public AutoLeave() {
      super(AUTOLEAVE, UKHODIT_SERVERA_PRI, Category.MISC);
      this.livatIf = new ItemListSetting(
         LIVAT_IF, new ModuleOption(MALO_ZDOROVYA, true), new ModuleOption(NEAR_PLAYER, true), new ModuleOption(ADMINISTRATOR_VANISHE, true)
      );
      this.typeUkhoda = new MultiChoiceSetting(TYPE_UKHODA, new ModuleOption(SPAVN), new ModuleOption(DOMOY), new ModuleOption(KHAB))
         .visibleWhen(this::shouldLeave);
      this.livatOnlyKontse = new CheckboxSetting(LIVAT_ONLY_KONTSE, false).visibleWhen(this::shouldLeave);
      this.health = new SliderSetting(HEALTH, TEXT_22, 1.0F, TEXT_32).setValue4(1.0F).visibleWhen(() -> this.livatIf.isOptionEnabled(MALO_ZDOROVYA5));
      this.radius = new SliderSetting(RADIUS, TEXT_42, 1.0F, TEXT_5).setValue4(1.0F).visibleWhen(() -> this.livatIf.isOptionEnabled(NEAR_PLAYER4));
      this.otklyuchatBaritone = new CheckboxSetting(OTKLYUCHAT_BARITONE, true).visibleWhen(this::shouldLeave);
      this.staffList = new StaffList();
      this.eventListener = this::onTick;
      this.eventListener2 = this::handleAttack;
      this.text3 = "";
      this.addSettings(this.livatIf, this.typeUkhoda, this.livatOnlyKontse, this.health, this.radius, this.otklyuchatBaritone);
   }

   @Override
   public void onEnable() {
      this.time = 0L;
      this.enabled3 = false;
      this.text3 = "";
      super.onEnable();
   }

   private boolean isRecentlyTriggered() {
      return this.time > 0L && System.currentTimeMillis() - this.time < TEXT_6;
   }
}
