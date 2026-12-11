package dev.dimasik.client.module.misc;

import com.google.gson.JsonObject;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.AnyDeskRelay;
import dev.dimasik.client.system.RemoteDesktopError;
import dev.dimasik.client.system.ChatUtil;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AnyDesk extends Module {
   private static final Logger logger = LoggerFactory.getLogger(AnyDesk.DIMASIK_ANYDESK);
   private volatile long time;
   private volatile String text3;
   private long time2;
   private AnyDeskRelay anyDeskRelay;
   private final MultiChoiceSetting oshibkaPodklyucheniya;
   private final StringSetting anydeskId;
   private final StringSetting sostoyanie;
   private final BooleanSetting skopirovatId;
   private static final String ANYDESK = "AnyDesk";
   private static final String OBKHOD_PROVEROK_CHEREZ = "Обход проверок через AnyDesk";
   private static final String DISABLED3 = "Выключен";
   private static final String OSHIBKA_PODKLYUCHENIYA = "Ошибка подключения";
   private static final String ANYDESK_ID = "AnyDesk ID";
   private static final String SOSTOYANIE = "Состояние";
   private static final String SKOPIROVAT_ID = "Скопировать ID";
   private static final String SETTINGS5 = "Settings";
   private static final String SETTINGS22 = "Settings";
   private static final String SETTINGS32 = "Settings";
   private static final String OSHIBKA_WAYLAND = "Ошибка Wayland";
   private static final String OSHIBKA_WAYLAND2 = "Ошибка Wayland";
   private static final String OSHIBKA_WAYLAND3 = "Ошибка Wayland";
   private static final String SETTINGS4 = "Settings";
   private static final String OSHIBKA_WAYLAND4 = "Ошибка Wayland";
   private static final String REGISTRATSIYA = "Регистрация…";
   private static final String DISABLED2 = "Выключен";
   private static final String PUBLICHNYY_IP_NE = " (публичный IP не передан)";
   private static final String REGISTRATSIYA2 = "Регистрация…";
   private static final String OZHIDANIE_PODKLYUCHENIYA = "Ожидание подключения";
   private static final String AVTOPRINYATIE_VKLYUCHENO = " · Автопринятие включено";
   private static final String FREEZE_OZHIDANIE_SOEDINENIYA = " · Freeze: ожидание соединения";
   private static final String ANYDESK_REGISTERED_ID = "AnyDesk registered with ID {}";
   private static final String PRINYATIE_OTPRAVLENO = "Принятие отправлено";
   private static final String IDET_SOEDINENIE = "Идёт соединение…";
   private static final String OSHIBKA_OTPRAVLENA = "Ошибка отправлена";
   private static final String PEREPODKLYUCHENIE = "Переподключение…";
   private static final String ANYDESK_RECONNECTING = "AnyDesk reconnecting: {}";
   private static final String OSHIBKA_ZAPUSKA = "Ошибка запуска";
   private static final String ANYDESK_OSHIBKA_ZAPUSKA = "AnyDesk: ошибка запуска, подробности в журнале";
   private static final String ANYDESK_FAILED = "AnyDesk failed: {}";
   private static final String OSTANOVLEN = "Остановлен";
   private static final String ANYDESK_DOZHDIS_REGISTRATSII = "AnyDesk: дождись регистрации";
   private static final String DIMASIK_ANYDESK = "dimasik-anydesk";

   private void sendUpdate() {
      AnyDeskRelay var1 = this.anyDeskRelay;
      if (var1 != null) {
         var1.setError(this.getConnectionError());
      }
   }

   @Override
   public void onDisable() {
      this.disable8();
   }

   public AnyDesk() {
      super(ANYDESK, OBKHOD_PROVEROK_CHEREZ, Category.MISC);
      this.text3 = DISABLED3;
      this.oshibkaPodklyucheniya = new MultiChoiceSetting(
         OSHIBKA_PODKLYUCHENIYA, Arrays.stream(RemoteDesktopError.values()).map(var0 -> new ModuleOption(var0.getText())).toArray(ModuleOption[]::new)
      ) {
         @Override
         public void update() {
            super.update();
            AnyDesk.this.sendUpdate();
         }

         @Override
         public void handleMessage(String var1) {
            super.handleMessage(var1);
            AnyDesk.this.sendUpdate();
         }

         @Override
         public void onOptionChanged(ModuleOption var1) {
            super.onOptionChanged(var1);
            AnyDesk.this.sendUpdate();
         }
      };
      this.anydeskId = new StringSetting(ANYDESK_ID) {
         public static final String TEXT_1 = "—";

         public String getTimeText() {
            return (AnyDesk.this.time == 0L ? TEXT_1 : AnyDesk.this.time) + "";
         }
      };
      this.sostoyanie = new StringSetting(SOSTOYANIE) {
         public String getStatusText() {
            return AnyDesk.this.text3;
         }
      };
      this.skopirovatId = new BooleanSetting(SKOPIROVAT_ID).disable().setRunnable(() -> {
         if (this.time != 0L) {
            mc.keyboardHandler.setClipboard(Long.toString(this.time));
            ChatUtil.sendChatMessage(this.time + "");
         } else {
            ChatUtil.sendChatMessage(ANYDESK_DOZHDIS_REGISTRATSII);
         }
      });
      this.addSettings(this.anydeskId, this.sostoyanie, this.skopirovatId, this.oshibkaPodklyucheniya);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1 -> this.disable8());
   }

   @Override
   public void onEnable() {
      this.disable8();
      long var1 = this.time2;
      this.text3 = REGISTRATSIYA;
      this.anyDeskRelay = new AnyDeskRelay(var3 -> mc.execute(() -> {
         if (var1 == this.time2 && this.isEnabled()) {
            this.updateSession(var3);
         }
      }));
      this.sendUpdate();
      this.anyDeskRelay.startWorker();
   }

   private void updateSession(AnyDeskRelay.RelayPeerSession var1) {
      boolean var2 = this.time != var1.clientId();
      this.time = var1.clientId();
      String var3 = var1.peerId() + (var1.peerIp() != null && !var1.peerIp().isBlank() ? var1.peerIp() + "" : PUBLICHNYY_IP_NE);
      switch (var1.state()) {
         case STARTING:
            this.text3 = REGISTRATSIYA2;
            break;
         case ONLINE:
            this.text3 = OZHIDANIE_PODKLYUCHENIYA;
            if (var2) {
               RemoteDesktopError var4 = this.getConnectionError();
               ChatUtil.sendChatMessage(
                  this.time + (var4 == RemoteDesktopError.NONE ? AVTOPRINYATIE_VKLYUCHENO : (var4 == RemoteDesktopError.FREEZE ? FREEZE_OZHIDANIE_SOEDINENIYA : var4.getText() + ""))
               );
               logger.info(ANYDESK_REGISTERED_ID, this.time);
            }
            break;
         case APPROVED:
            this.text3 = PRINYATIE_OTPRAVLENO;
            ChatUtil.sendChatMessage(var3 + "");
            break;
         case CONNECTING:
            this.text3 = IDET_SOEDINENIE;
            break;
         case SESSION_ERROR:
            this.text3 = OSHIBKA_OTPRAVLENA;
            ChatUtil.sendChatMessage(var3 + RemoteDesktopError.fromText(var1.detail()).getText());
            break;
         case DISCONNECTED:
            this.text3 = PEREPODKLYUCHENIE;
            logger.info(ANYDESK_RECONNECTING, var1.detail());
            break;
         case ERROR:
            this.text3 = OSHIBKA_ZAPUSKA;
            ChatUtil.sendChatMessage(ANYDESK_OSHIBKA_ZAPUSKA);
            logger.warn(ANYDESK_FAILED, var1.detail());
            this.disable();
            break;
         case STOPPED:
            this.text3 = OSTANOVLEN;
            this.disable();
      }
   }

   public long getTime() {
      return this.time;
   }

   @Override
   public void fromJson(JsonObject var1) {
      if (var1 != null && var1.has(SETTINGS5) && var1.get(SETTINGS22).isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject(SETTINGS32);
         if (!var2.has(this.oshibkaPodklyucheniya.getName()) && var2.has(OSHIBKA_WAYLAND) && var2.get(OSHIBKA_WAYLAND2).isJsonPrimitive() && var2.getAsJsonPrimitive(OSHIBKA_WAYLAND3).isBoolean()) {
            var1 = var1.deepCopy();
            var1.getAsJsonObject(SETTINGS4)
               .addProperty(this.oshibkaPodklyucheniya.getName(), (var2.get(OSHIBKA_WAYLAND4).getAsBoolean() ? RemoteDesktopError.WAYLAND : RemoteDesktopError.NONE).getText());
         }
      }

      super.fromJson(var1);
      this.sendUpdate();
   }

   private void disable8() {
      this.time2++;
      if (this.anyDeskRelay != null) {
         this.anyDeskRelay.close();
         this.anyDeskRelay = null;
      }

      this.time = 0L;
      this.text3 = DISABLED2;
   }

   private RemoteDesktopError getConnectionError() {
      ModuleOption var1 = this.oshibkaPodklyucheniya.getModuleOption();
      return var1 == null ? RemoteDesktopError.NONE : RemoteDesktopError.fromString(var1.getText());
   }
}
