package dev.dimasik.client.module.misc;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.AutoContractCommand;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.util.StringUtil;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;

public final class AutoContract extends Module {
   private final SliderSetting grif;
   private final IntegerSetting klavishaOtklyucheniya;
   private final Stopwatch stopwatch;
   private boolean enabled4;
   private boolean enabled22;
   private boolean enabled3;
   private UUID uUID;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<KeyInputEvent> eventListener3;
   private static final String AUTOCONTRACT = "AutoContract";
   private static final String AVTOMATICHESKI_ISCHET_TARGET = "Автоматически ищет цель, на указанном вами грифе";
   private static final String GRIF = "Гриф";
   private static final float TEXT_12 = 96.0F;
   private static final String KLAVISHA_OTKLYUCHENIYA = "Клавиша отключения";
   private static final String VY_NAKHODITES_PVP = "Вы находитесь в PVP-режиме!";
   private static final String UKAZHITE_TARGET_AUTOCONTRACT = "Укажите цель! .autocontract <name> | .act <name>";
   private static final String VASHA_TARGET = "Ваша цель";
   private static final String NAYDEN_NUZHNYY_PLAYER = "Найден нужный игрок";
   private static final String VASHA_TARGET2 = "Ваша цель";
   private static final String NE_SPAM = "Не спамь!";
   private static final String NE_POLUCHILOS = "Не получилось";
   private static final String K_SOZHALENIYU_SERVER = "К сожалению сервер переполнен";
   private static final String PODOZHDITE_20_SECONDS = "Подождите 20 секунд!";
   private static final String BOLSHOY_POTOK_IGROKOV = "большой поток игроков";
   private static final long TEXT_22 = 600L;
   private static final String CONTRACT_GET = "contract get";

   @Override
   public void onEnable() {
      this.enabled4 = false;
      this.enabled22 = false;
      this.stopwatch.reset();
      if (AutoContractCommand.text3 != null) {
         this.startAutoJoin();
      }

      super.onEnable();
   }

   private void startAutoJoin() {
      AutoJoiner var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAutoJoiner();
      var1.joinHub(this.grif.getValue().intValue());
   }

   @Override
   public void onDisable() {
      this.enabled4 = false;
      this.enabled22 = false;
      this.stopwatch.reset();
      super.onDisable();
   }

   private void handleKey(KeyInputEvent var1) {
      if (this.klavishaOtklyucheniya.getValue() == var1.getCount() && var1.getCount2() == 1) {
         this.toggle();
      }
   }

   private void handlePacket(ClientboundBossEventPacket var1) {
      var1.dispatch(new Handler() {
         public static final String PVP = "pvp";
         public static final String U_VAS_OSTALOS = "у вас осталось";

         public void add(UUID var1, Component var2, float var3, BossBarColor var4, BossBarOverlay var5, boolean var6, boolean var7, boolean var8) {
            String var9 = StringUtil.stripColor(var2.getString()).toLowerCase(Locale.ROOT);
            if (var9.contains(PVP) || var9.contains(U_VAS_OSTALOS)) {
               AutoContract.this.enabled3 = true;
               AutoContract.this.uUID = var1;
            }
         }

         public void remove(UUID var1) {
            if (AutoContract.this.uUID != null && AutoContract.this.uUID.equals(var1)) {
               AutoContract.this.enabled3 = false;
               AutoContract.this.uUID = null;
            }
         }
      });
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundBossEventPacket var2) {
         this.handlePacket(var2);
      }

      if (this.getEnabled3()) {
         ChatUtil.sendChatMessage(VY_NAKHODITES_PVP);
         this.toggle();
      } else if (AutoContractCommand.text3 == null) {
         ChatUtil.sendChatMessage(UKAZHITE_TARGET_AUTOCONTRACT);
         this.toggle();
      } else {
         if (var1.getPacket() instanceof ClientboundLoginPacket) {
            this.enabled22 = true;
         }

         if (var1.getPacket() instanceof ClientboundSystemChatPacket var5) {
            String var7 = StringUtil.stripColor(var5.content().getString());
            if (var7 == null) {
               var7 = var5.content().getString();
            }

            String var4 = AutoContractCommand.text3;
            if (var7.contains(VASHA_TARGET) && var7.contains(var4)) {
               ChatUtil.sendChatMessage(NAYDEN_NUZHNYY_PLAYER);
               this.toggle();
            } else if (!var7.contains(VASHA_TARGET2) && !var7.contains(NE_SPAM) && !var7.contains(NE_POLUCHILOS)) {
               if (var7.contains(K_SOZHALENIYU_SERVER) || var7.contains(PODOZHDITE_20_SECONDS) || var7.contains(BOLSHOY_POTOK_IGROKOV)) {
                  this.enabled4 = true;
                  this.stopwatch.reset();
               }
            } else {
               this.enabled22 = false;
               this.enabled4 = true;
               this.stopwatch.reset();
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.getConnection() != null) {
         if (this.enabled4 && this.stopwatch.hasElapsed(TEXT_22)) {
            this.startAutoJoin();
            this.enabled4 = false;
         }

         boolean var2 = true;
         String var3 = AutoContractCommand.text3;
         if (var3 != null) {
            for (PlayerInfo var5 : mc.getConnection().getOnlinePlayers()) {
               if (var5.getProfile().name().equals(var3)) {
                  var2 = false;
                  break;
               }
            }
         }

         if (this.enabled22 && !var2) {
            mc.player.connection.sendCommand(CONTRACT_GET);
            this.enabled22 = false;
         }
      }
   }

   private boolean getEnabled3() {
      return this.enabled3;
   }

   public AutoContract() {
      super(AUTOCONTRACT, AVTOMATICHESKI_ISCHET_TARGET, Category.MISC);
      this.grif = new SliderSetting(GRIF, 1.0F, 1.0F, TEXT_12).setValue4(1.0F);
      this.klavishaOtklyucheniya = new IntegerSetting(KLAVISHA_OTKLYUCHENIYA, -1);
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onPacket;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::handleKey;
      this.addSettings(this.grif, this.klavishaOtklyucheniya);
   }
}
