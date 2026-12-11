package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.ui.screen.Screen_7;
import io.netty.channel.Channel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class IrcMessenger {
   private static final IrcMessenger ircMessenger = new IrcMessenger();
   private Channel channel;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private JsonObject json = new JsonObject();
   private JsonObject json2;
   private JsonObject json3;
   public final Map<String, String> map = new HashMap<>();
   private Runnable runnable;
   private long time;
   private long time2;
   private long time3;
   private String text = "";
   private String text2;
   private String text3;
   private String text4;
   private String text5;
   private long time4;
   private long time5;
   private long time6;
   private long time7;
   private static final String GLOBAL = "global";
   private static final String NONCE = "nonce";
   private static final String SELF = "self";
   private static final String SELF2 = "self";
   private static final String ID = "id";
   private static final String CHATS = "chats";
   private static final String UNREAD = "unread";
   private static final String MESSAGES = "messages";
   private static final String HASMORE = "hasMore";
   private static final String ID2 = "id";
   private static final String NO_SOEDINENIYA_MESSENDZHEROM = "Нет соединения с мессенджером";
   private static final String DOZHDITES_OTVETA_SERVERA = "Дождитесь ответа сервера";
   private static final String ACTION = "action";
   private static final String CHAT = "chat";
   private static final String CHAT2 = "chat";
   private static final String ACTION2 = "action";
   private static final String CHAT3 = "chat";
   private static final String TEXT = "text";
   private static final String ID3 = "id";
   private static final String REPLY = "reply";
   private static final String SOURCECHAT = "sourceChat";
   private static final String NONCE2 = "nonce";
   private static final String NONCE3 = "nonce";
   private static final String SEND = "send";
   private static final String FORWARD = "forward";
   private static final String V = "v";
   private static final String REQUEST = "request";
   private static final String ROLE = "role";
   private static final String CHAT4 = "chat";
   private static final String CHAT5 = "chat";
   private static final String BEFORE = "before";
   private static final String QUERY = "query";
   private static final String CHAT6 = "chat";
   private static final String READ = "read";
   private static final int TEXT_1 = 1000000;
   private static final String EVENT = "event";
   private static final String BANNED = "banned";
   private static final String UNTIL = "until";
   private static final String NOTICE = "notice";
   private static final String DOSTUP_K_IRC = "Доступ к IRC заблокирован";
   private static final String NOTICE2 = "notice";
   private static final String NOTICE3 = "notice";
   private static final String REQUEST2 = "request";
   private static final String REQUEST3 = "request";
   private static final String TEXT_2 = "!";
   private static final String NONCE4 = "nonce";
   private static final String NONCE5 = "nonce";
   private static final String ERROR = "error";
   private static final String ERROR2 = "error";
   private static final String OSHIBKA_SERVERA = "Ошибка сервера";
   private static final long TEXT_3 = 4000L;
   private static final String MESSAGES2 = "messages";
   private static final String SELF3 = "self";
   private static final String NESOVMESTIMAYA_VERSIYA_SERVERA = "Несовместимая версия сервера";
   private static final String NOTICE4 = "notice";
   private static final String NOTICE5 = "notice";
   private static final String NEKORREKTNYY_OTVET_SERVERA = "Некорректный ответ сервера";
   private static final long TEXT_4 = 8000L;
   private static final long TEXT_5 = 12000L;
   private static final String SERVER_NE_OTVETIL = "Сервер не ответил. Нужна новая сборка Netty-сервера";
   private static final long TEXT_6 = 8000L;
   private static final String ACTION3 = "action";
   private static final String PROFILE = "profile";
   private static final String SKIN = "skin";
   private static final String ACTION4 = "action";
   private static final String SYNC = "sync";
   private static final String NE_UDALOS_OTPRAVIT = "Не удалось отправить. Текст сохранён в поле ввода";

   public static long getLongOrDefault(JsonObject var0, String var1) {
      return var0.has(var1) ? var0.get(var1).getAsLong() : 0L;
   }

   public String getText() {
      return this.text;
   }

   public String getSelfName() {
      return getJsonString(getJsonObject(this.json, SELF2), ID, "");
   }

   public boolean isConnecting() {
      return this.time6 > 0L;
   }

   public static JsonObject getJsonObject(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : new JsonObject();
   }

   public boolean hasSelf() {
      return this.isReady() && this.json.has(SELF);
   }

   public JsonObject getJson() {
      return this.json;
   }

   public void reconnect() {
      this.init();
      this.time2 = 0L;
      IrcConnection var1 = IrcConnection.getIrcConnection();
      if (var1 != null && !var1.isConnected() && System.currentTimeMillis() >= this.time5) {
         var1.startConnect();
      }
   }

   public void handleMessage() {
      JsonArray var1 = getJsonArray(this.json, MESSAGES);
      if (!var1.isEmpty() && getBoolean(this.json, HASMORE)) {
         this.time6 = getLongOrDefault(var1.get(0).getAsJsonObject(), ID2);
         this.time2 = 0L;
      }
   }

   public static String getJsonString(JsonObject var0, String var1, String var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
   }

   public boolean isReady() {
      return this.enabled2 && this.channel != null && this.channel.isActive() && IrcConnection.getIrcConnection().isConnected();
   }

   public void setStatusText(String var1) {
      this.text3 = var1;
      this.time2 = 0L;
   }

   public long getTime3() {
      return this.time3;
   }

   public int countUnread() {
      int var1 = 0;

      for (JsonElement var3 : getJsonArray(this.json, CHATS)) {
         var1 += (int)getLongOrDefault(var3.getAsJsonObject(), UNREAD);
      }

      return var1;
   }

   private void fillMessage(JsonObject var1, Runnable var2) {
      var1.addProperty(V, 1);
      var1.addProperty(REQUEST, UUID.randomUUID().toString());
      var1.addProperty(ROLE, RoleBadges.getCredits());
      if (!var1.has(CHAT4)) {
         var1.addProperty(CHAT5, this.text2);
      }

      var1.addProperty(BEFORE, this.time6);
      var1.addProperty(QUERY, this.text3);
      if (Minecraft.getInstance().gui.screen() instanceof Screen_7 && this.time7 > 0L && this.text2.equals(getJsonString(var1, CHAT6, ""))) {
         var1.addProperty(READ, this.time7);
      }

      this.json2 = var1;
      this.runnable = var2;
      this.time = System.currentTimeMillis();
      this.text = "";
      Channel var3 = this.channel;
      var3.writeAndFlush(new IrcMessenger.MessengerOutboundPacket(var1.toString(), null)).addListener(var3x -> {
         if (!var3x.isSuccess()) {
            Minecraft.getInstance().execute(() -> {
               if (this.channel == var3 && this.json2 == var1) {
                  this.json2 = null;
                  this.runnable = null;
                  this.text = NE_UDALOS_OTPRAVIT;
               }
            });
         }
      });
   }

   public static boolean getBoolean(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).getAsBoolean();
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public IrcMessenger() {
      this.text2 = GLOBAL;
      this.text3 = "";
      this.text4 = "";
      this.text5 = "";
   }

   public static IrcMessenger getIrcMessenger() {
      return ircMessenger;
   }

   public boolean isNonceValid(String var1) {
      return this.json2 != null && var1.equals(getJsonString(this.json2, NONCE, ""));
   }

   public void setStatus2(String var1) {
      this.text2 = var1;
      this.time6 = this.time7 = 0L;
      this.time2 = 0L;
      this.text = "";
   }

   private void setStatus(String var1) {
      this.text4 = var1;
      this.time4 = System.currentTimeMillis() + TEXT_4;
   }

   private void handleMessage(Channel var1, String var2) {
      if (this.channel == var1 && var2 != null && var2.length() <= TEXT_1) {
         try {
            JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
            String var4 = getJsonString(var3, EVENT, "");
            if (var4.equals(BANNED)) {
               this.time5 = getLongOrDefault(var3, UNTIL);
               this.text5 = getJsonString(var3, NOTICE, DOSTUP_K_IRC);
               this.json2 = null;
               this.runnable = null;
               this.text = this.text5;
               this.json = new JsonObject();
               this.time3++;
               ChatUtil.sendChatMessage(this.text5);
               return;
            }

            if (var4.equals(NOTICE2)) {
               this.setStatus(getJsonString(var3, NOTICE3, ""));
               ChatUtil.sendChatMessage(this.text4);
               return;
            }

            if (this.json2 == null || !getJsonString(this.json2, REQUEST2, "").equals(getJsonString(var3, REQUEST3, TEXT_2))) {
               return;
            }

            Runnable var5 = this.runnable;
            if (this.json3 != null && Objects.equals(this.json2.get(NONCE4), this.json3.get(NONCE5))) {
               this.json3 = null;
            }

            this.json2 = null;
            this.runnable = null;
            if (var3.has(ERROR)) {
               this.text = getJsonString(var3, ERROR2, OSHIBKA_SERVERA);
               this.time2 = System.currentTimeMillis() + TEXT_3;
               return;
            }

            if (!var3.has(MESSAGES2) || !var3.has(SELF3)) {
               this.text = NESOVMESTIMAYA_VERSIYA_SERVERA;
               return;
            }

            this.json = var3;
            this.time3++;
            this.text = "";
            if (var3.has(NOTICE4)) {
               this.setStatus(getJsonString(var3, NOTICE5, ""));
            }

            if (var5 != null) {
               var5.run();
            }
         } catch (RuntimeException var6) {
            this.json2 = null;
            this.runnable = null;
            this.text = NEKORREKTNYY_OTVET_SERVERA;
         }
      }
   }

   public boolean sendRequest(String var1, JsonObject var2, Runnable var3) {
      if (System.currentTimeMillis() < this.time5) {
         this.text = this.text5;
         return false;
      }

      if (!this.isReady()) {
         this.text = NO_SOEDINENIYA_MESSENDZHEROM;
         return false;
      }

      if (this.json2 != null) {
         this.text = DOZHDITES_OTVETA_SERVERA;
         return false;
      }

      var2.addProperty(ACTION, var1);
      if (!var2.has(CHAT)) {
         var2.addProperty(CHAT2, this.text2);
      }

      boolean var4 = this.json3 != null;

      for (String var6 : List.of(ACTION2, CHAT3, TEXT, ID3, REPLY, SOURCECHAT)) {
         if (var4 && !Objects.equals(var2.get(var6), this.json3.get(var6))) {
            var4 = false;
         }
      }

      var2.addProperty(NONCE2, var4 ? getJsonString(this.json3, NONCE3, UUID.randomUUID().toString()) : UUID.randomUUID().toString());
      if (var1.equals(SEND) || var1.equals(FORWARD)) {
         this.json3 = var2.deepCopy();
         this.time6 = 0L;
      }

      this.fillMessage(var2, var3);
      return true;
   }

   private void updateChannel(Minecraft var1) {
      IrcConnection var2 = IrcConnection.getIrcConnection();
      Channel var3 = var2 == null ? null : var2.getChannel();
      if (var3 != null && !var3.isActive()) {
         var3 = null;
      }

      if (var3 != this.channel) {
         this.channel = var3;
         this.enabled2 = this.enabled3 = false;
         this.json2 = null;
         this.runnable = null;
         this.json = new JsonObject();
         this.time3++;
         this.time7 = this.time6 = 0L;
         if (var3 != null) {
            Channel var4 = var3;
            var4.eventLoop().execute(() -> {
               if (var2.getChannel() == var4) {
                  CustomPacketList var4x = var2.getManagerBundle().getCustomPacketList();
                  var4x.removeIf(var0 -> var0 instanceof IrcMessenger.MessengerOutboundPacket);
                  var4x.add(new IrcMessenger.MessengerOutboundPacket("", var3xx -> var1.execute(() -> this.handleMessage(var4, var3xx))));
                  var1.execute(() -> {
                     if (this.channel == var4) {
                        this.enabled2 = true;
                        this.time2 = 0L;
                     }
                  });
               }
            });
         }
      }

      long var7 = System.currentTimeMillis();
      if (var7 < this.time5) {
         this.text = this.text5;
      } else {
         if (this.time5 > 0L) {
            this.time5 = 0L;
            this.text5 = "";
            this.text = "";
            this.time2 = 0L;
         }

         if (this.json2 != null && var7 - this.time > TEXT_5) {
            this.json2 = null;
            this.runnable = null;
            this.text = SERVER_NE_OTVETIL;
            this.time2 = var7 + TEXT_6;
         }

         if (this.isReady() && this.json2 == null && var7 >= this.time2) {
            this.time2 = var7 + (var1.gui.screen() instanceof Screen_7 ? 2000 : 10000);
            JsonObject var6 = new JsonObject();
            if (!this.enabled3) {
               this.enabled3 = true;
               var6.addProperty(ACTION3, PROFILE);
               var6.addProperty(SKIN, var1.getUser().getProfileId().toString());
            } else {
               var6.addProperty(ACTION4, SYNC);
            }

            this.fillMessage(var6, null);
         }
      }
   }

   public static JsonArray getJsonArray(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonArray() ? var0.getAsJsonArray(var1) : new JsonArray();
   }

   public String getNotice() {
      return System.currentTimeMillis() < this.time4 ? this.text4 : "";
   }

   public boolean hasJson() {
      return this.json2 != null;
   }

   public void resetTimers() {
      this.time6 = 0L;
      this.time2 = 0L;
   }

   public void init() {
      if (!this.enabled) {
         this.enabled = true;
         ClientTickEvents.END_CLIENT_TICK.register(this::updateChannel);
      }
   }

   public void update(long var1) {
      if (this.time6 == 0L && var1 > this.time7) {
         this.time7 = var1;
         this.time2 = 0L;
      }
   }

   public String getText2() {
      return this.text2;
   }

   private static final class MessengerOutboundPacket extends IrcOutboundPacket {
      public final Consumer<String> consumer;
      public static final String DIMASIK_MESSENGER_V1 = "dimasik_messenger_v1";

      @Override
      public void applyEmote() {
         if (this.consumer != null) {
            this.consumer.accept(this.getThemeEntry().getText2());
         }
      }

      public MessengerOutboundPacket(String var1, Consumer<String> var2) {
         super(new ThemeEntry(DIMASIK_MESSENGER_V1, MessageVisibility.USER_ONLY, var1));
         this.consumer = var2;
      }
   }
}
