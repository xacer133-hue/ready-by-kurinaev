package dev.dimasik.client.system;

import io.netty.channel.Channel;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.world.entity.player.Player;

public final class PartySessionManager {
   private static final PartySessionManager manager = new PartySessionManager();
   private static final Map<String, Emote> map = Emote.ALL
      .stream()
      .collect(Collectors.toUnmodifiableMap(Emote::getId, var0 -> (Emote)var0));
   private final PartyStateCache partyStateCache = new PartyStateCache();
   private final UUID uUID = UUID.randomUUID();
   private BooleanSupplier booleanSupplier = () -> false;
   private BooleanSupplier booleanSupplier2 = () -> false;
   private BooleanSupplier booleanSupplier3 = () -> false;
   private boolean enabled;
   private boolean enabled2;
   private Channel channel;
   private PartySessionManager.PartySession partySession2;
   private EmoteData emoteData;
   private long time;
   private long time2;
   private long time3;
   private static final long TEXT_1 = 1000000000L;
   private static final String TEXT_2 = ":25565";
   private static final long TEXT_3 = 1000000000L;
   private static final String EMOTSIYA_VIDNA_ONLY = "Эмоция видна только вам: нет подтверждённой IRC-пати.";
   private static final String EMOTSIYA_VIDNA_ONLY2 = "Эмоция видна только вам: IRC не подключён или ещё проходит авторизацию.";
   private static final long TEXT_4 = 1000000L;
   private static final long TEXT_5 = 1000000L;
   private static final String ENCRYPT = "encrypt";
   private static final String DECRYPT = "decrypt";
   private static final long TEXT_6 = 3500L;
   private static final String text = "Не удалось отправить эмоцию в IRC; синхронизация временно недоступна.";

   public boolean evaluate() {
      return this.booleanSupplier.getAsBoolean();
   }

   public void updateConnection() {
      Minecraft var1 = Minecraft.getInstance();
      IrcConnection var2 = IrcConnection.getIrcConnection();
      Channel var3 = var2 == null ? null : var2.getConnectionHolder().getChannel();
      if (var3 != null && !var3.isActive()) {
         var3 = null;
      }

      if (this.channel != var3) {
         this.reset();
         this.channel = var3;
         if (var3 != null) {
            this.handleChannelReady(var2, var3, var1);
         }
      }

      if (var3 != null && System.nanoTime() - this.time3 >= TEXT_1) {
         this.time3 = System.nanoTime();
         this.handleChannelReady(var2, var3, var1);
      }

      PartySessionManager.PartySession var4 = this.createSession(var1, var2);
      if (!Objects.equals(this.partySession2, var4)) {
         this.reset();
         this.partySession2 = var4;
      }

      if (!this.evaluate()) {
         this.reset();
      } else if (this.emoteData != null && this.emoteData.scope() != this.getEmoteScope()) {
         this.clearEmote();
      }
   }

   private void sendEmote(Channel var1, EmoteData var2) {
      var1.writeAndFlush(new EmotePacket(var2.encode(), var2.scope(), null)).addListener(var2x -> Minecraft.getInstance().execute(() -> {
         if (this.channel == var1) {
            if (var2x.isSuccess()) {
               this.enabled2 = false;
            } else {
               this.notifyOnce(text);
            }
         }
      }));
   }

   public void clearEmote() {
      EmoteData var1 = this.emoteData;
      this.emoteData = null;
      this.time2 = 0L;
      if (var1 != null && this.isChannelReady(this.channel)) {
         if (var1.scope() != EmoteData.EmoteScope.PARTY
            || var1.party().equalsIgnoreCase(IrcPartyManager.getManager().getChannelName())
               && Objects.equals(var1.partySession(), IrcPartyManager.getManager().getLeaderUuid())) {
            this.sendEmote(
               this.channel,
               new EmoteData(
                  1,
                  this.uUID,
                  ++this.time,
                  var1.getId(),
                  var1.player(),
                  var1.name(),
                  var1.member(),
                  var1.server(),
                  var1.dimension(),
                  var1.party(),
                  var1.partySession(),
                  var1.scope(),
                  var1.emote(),
                  var1.variant(),
                  EmoteData.EmoteCommand.CLEAR,
                  var1.elapsedMillis(),
                  var1.stopAgeMillis(),
                  System.currentTimeMillis()
               )
            );
         }
      }
   }

   private boolean isChannelReady(Channel var1) {
      return var1 != null && var1.isActive() && var1.isWritable() && var1.pipeline().get(ENCRYPT) != null && var1.pipeline().get(DECRYPT) != null;
   }

   private void notifyOnce(String var1) {
      if (!this.enabled2) {
         this.enabled2 = true;
         ChatUtil.sendChatMessage(var1);
      }
   }

   public void resetSession() {
      this.updateConnection();
      this.syncEmote(true);
   }

   public boolean hasEmote(UUID var1, long var2) {
      EmoteData var4 = this.partyStateCache.getRecentMessage(var1, var2);
      return var4 != null && var1.equals(this.getEmoteOwner(var4));
   }

   private UUID getEmoteOwner(EmoteData var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (this.evaluate()
         && this.partySession2 != null
         && this.partySession2.world == var2.level
         && var2.player != null
         && !var1.player().equals(var2.player.getUUID())
         && this.partySession2.server.equals(var1.server())
         && this.partySession2.dimension.equals(var1.dimension())) {
         Player var3 = var2.level.getPlayerByUUID(var1.player());
         if (var3 == null || !var3.getGameProfile().name().equalsIgnoreCase(var1.name())) {
            var3 = var2.level.players().stream().filter(var1x -> var1x.getGameProfile().name().equalsIgnoreCase(var1.name())).findFirst().orElse(null);
         }

         if (var3 != null && var3 != var2.player && !var3.getUUID().equals(var2.player.getUUID())) {
            boolean var4 = IrcPartyManager.getManager().isPartyMatch(var1.party(), var1.member(), var1.player(), var1.partySession());
            return var1.visibleTo(this.booleanSupplier2.getAsBoolean(), var4) ? var3.getUUID() : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private PartySessionManager.PartySession createSession(Minecraft var1, IrcConnection var2) {
      if (var1.player != null && var1.level != null) {
         ServerData var3 = var1.getConnection() == null ? null : var1.getConnection().getServerData();
         String var4 = var3 != null && !var1.isLocalServer() ? var3.ip.trim().toLowerCase(Locale.ROOT) : "";
         if (var4.endsWith(TEXT_2)) {
            var4 = var4.substring(0, var4.length() - 6);
         }

         IrcPartyManager var5 = IrcPartyManager.getManager();
         String var6 = var5.getChannelName();
         return new PartySessionManager.PartySession(
            var1.level,
            var1.player.getUUID(),
            var1.player.getGameProfile().name(),
            var2 == null ? "" : var2.getConnectionHolder().getText(),
            var4,
            var1.level.dimension().identifier().toString(),
            var6,
            var6.isEmpty() ? null : var5.getLeaderUuid()
         );
      } else {
         return null;
      }
   }

   private void handleChannelReady(IrcConnection var1, Channel var2, Minecraft var3) {
      var2.eventLoop()
         .execute(
            () -> {
               if (var1.getConnectionHolder().getChannel() == var2 && var2.isActive()) {
                  CustomPacketList var4 = var1.getManagerBundle().getCustomPacketList();
                  boolean var5 = var4.stream()
                     .anyMatch(var0 -> var0 instanceof EmotePacket var1xx && var1xx.getEmoteScope() == EmoteData.EmoteScope.ALL);
                  boolean var6 = var4.stream()
                     .anyMatch(var0 -> var0 instanceof EmotePacket var1xx && var1xx.getEmoteScope() == EmoteData.EmoteScope.PARTY);
                  if (!var5 || !var6) {
                     var4.removeIf(var0 -> var0 instanceof EmotePacket);

                     for (EmoteData.EmoteScope var10 : EmoteData.EmoteScope.values()) {
                        var4.add(new EmotePacket("", var10, var3xx -> {
                           long var4x = System.currentTimeMillis();
                           var3.execute(() -> {
                              if (this.channel == var2 && var2.isActive()) {
                                 this.playEmote(var3xx, var4x);
                              }
                           });
                        }));
                     }
                  }
               }
            }
         );
   }

   private boolean isCurrentSession(PartySessionManager.PartySession var1) {
      IrcPartyManager var2 = IrcPartyManager.getManager();
      return !var1.party.isEmpty() && var1.party.equalsIgnoreCase(var2.getChannelName()) && Objects.equals(var1.partySession, var2.getLeaderUuid());
   }

   public void start(BooleanSupplier var1, BooleanSupplier var2, BooleanSupplier var3) {
      this.booleanSupplier = var1;
      this.booleanSupplier2 = var2;
      this.booleanSupplier3 = var3;
      if (!this.enabled) {
         this.enabled = true;
         ClientTickEvents.END_CLIENT_TICK.register(this::update);
      }
   }

   public void reset() {
      this.clearEmote();
      AvatarCosmeticsRenderer.clearEmotes();
      this.partyStateCache.clear();
      this.enabled2 = false;
   }

   public static PartySessionManager getManager() {
      return manager;
   }

   private void playEmote(EmoteData var1, long var2) {
      UUID var4 = this.getEmoteOwner(var1);
      if (var4 != null) {
         Emote var5 = map.get(var1.emote());
         if (var5 != null && var5.animations().contains(var1.variant())) {
            long var6 = Math.max(0L, System.currentTimeMillis() - var2);
            if (var6 < TEXT_6) {
               long var8 = System.nanoTime();
               if (this.partyStateCache.acceptMessage(var4, var1, var8)) {
                  AvatarCosmeticsRenderer.updateEmote(var4, var1, var5, var8, var1.transitMillis(var2) + var6);
               }
            }
         }
      }
   }

   private void syncEmote(boolean var1) {
      AvatarCosmeticsRenderer.AvatarEmotePlayback var2 = AvatarCosmeticsRenderer.getAvatarEmotePlayback();
      if (this.evaluate() && var2 != null && this.partySession2 != null) {
         long var3 = System.nanoTime();
         if (var1 || this.emoteData == null || var3 - this.time2 >= TEXT_3) {
            if (this.getEmoteScope() == EmoteData.EmoteScope.PARTY && !this.isCurrentSession(this.partySession2)) {
               if (var1) {
                  this.notifyOnce(EMOTSIYA_VIDNA_ONLY);
               }
            } else if (!this.isChannelReady(this.channel)) {
               if (var1) {
                  this.notifyOnce(EMOTSIYA_VIDNA_ONLY2);
               }
            } else {
               EmoteData.EmoteScope var5 = this.getEmoteScope();
               String var6 = var5 == EmoteData.EmoteScope.PARTY ? this.partySession2.party : "";
               UUID var7 = var5 == EmoteData.EmoteScope.PARTY ? this.partySession2.partySession : null;
               EmoteData var8 = new EmoteData(
                  1,
                  this.uUID,
                  ++this.time,
                  var2.uUID,
                  this.partySession2.player,
                  this.partySession2.name,
                  this.partySession2.member,
                  this.partySession2.server,
                  this.partySession2.dimension,
                  var6,
                  var7,
                  var5,
                  var2.emote.getId(),
                  var2.text,
                  var2.fadeTimeline.time2 == 0L ? EmoteData.EmoteCommand.PLAY : EmoteData.EmoteCommand.STOP,
                  Math.max(0L, (var3 - var2.fadeTimeline.time) / TEXT_4),
                  var2.fadeTimeline.time2 == 0L ? 0L : Math.max(0L, (var3 - var2.fadeTimeline.time2) / TEXT_5),
                  System.currentTimeMillis()
               );
               if (var8.valid()) {
                  this.emoteData = var8;
                  this.time2 = var3;
                  this.sendEmote(this.channel, var8);
               }
            }
         }
      }
   }

   private EmoteData.EmoteScope getEmoteScope() {
      return this.booleanSupplier2.getAsBoolean() ? EmoteData.EmoteScope.PARTY : EmoteData.EmoteScope.ALL;
   }

   private void update(Minecraft var1) {
      this.updateConnection();
      if (this.evaluate() && this.partySession2 != null) {
         AvatarCosmeticsRenderer.cleanup(this.booleanSupplier3.getAsBoolean());
         this.syncEmote(false);
         this.partyStateCache.prune(System.nanoTime());
      }
   }

   private record PartySession(Object world, UUID player, String name, String member, String server, String dimension, String party, UUID partySession) {
   }
}
