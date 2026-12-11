package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.Party;
import io.netty.channel.Channel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class IrcPartyManager {
   private static final IrcPartyManager manager = new IrcPartyManager();
   private final PartyStateManager manager2 = new PartyStateManager();
   private final ArrayBlockingQueue<IrcPartyManager.PartyPacketEnvelope> arrayBlockingQueue = new ArrayBlockingQueue<>(512);
   private final Map<UUID, LivingEntity> map = new HashMap<>();
   private Channel channel;
   private PartyManager manager3;
   private boolean enabled;
   private boolean enabled2;
   private IrcPartyManager.PartyJoinRequest partyJoinRequest;
   private static final long TEXT_1 = 999999L;
   private static final long TEXT_2 = 1000000L;
   private static final String DOZHDITES_OTVETA_PREDYDUSCHUYU = "Дождитесь ответа на предыдущую операцию с группой.";
   private static final String NAME_I_PAROL = "Название и пароль группы: до 128 символов, латиница, цифры, _, -, + и точка.";
   private static final String SNACHALA_POKINTE_TEKUSCHUYU = "Сначала покиньте текущую группу.";
   private static final String IRC_ESCHE_NE = "IRC ещё не инициализирован.";
   private static final String text = "Ожидаю готовности IRC; запрос группы поставлен в очередь.";
   private static final String IRC_NEDOSTUPEN_OPERATSIYA = "IRC недоступен. Операция с группой не отправлена.";
   private static final String OPERATSIYA_GRUPPOY_UZHE = "Операция с группой уже выполняется или содержит неверные данные.";
   private static final String IRC_NEDOSTUPEN_ILI = "IRC недоступен или ещё проходит авторизацию. Сообщение не отправлено.";
   private static final String VY_NE_SOSTOITE = "Вы не состоите в подтверждённой группе.";
   private static final String DOZHDITES_ZAVERSHENIYA_OPERATSII = "Дождитесь завершения операции с группой.";
   private static final String MESSAGE_DOLZHNO_SODERZHAT = "Сообщение должно содержать от 1 до 512 символов без управляющих кодов и §.";
   private static final String IRC_NEDOSTUPEN_ILI2 = "IRC недоступен или ещё проходит авторизацию. Сообщение не отправлено.";
   private static final String MESSAGE_DOLZHNO_SODERZHAT2 = "Сообщение должно содержать от 1 до 512 символов без управляющих кодов и §.";
   private static final String P_CNTRL = "[\\p{Cntrl}]";
   private static final String SOEDINENIE_POTERYANO_OTVETA = "Соединение потеряно до ответа на операцию с группой. Результат неизвестен.";
   private static final String TEXT_3 = ":25565";
   private static final long TEXT_4 = 30000000000L;
   private static final String text2 = "IRC не подтвердил операцию с группой. Результат неизвестен; соединение будет обновлено.";
   private static final long TEXT_5 = 30000000000L;
   private static final String NE_UDALOS_DOZHDATSYA = "Не удалось дождаться IRC. Запрос группы отменён.";
   private static final String TRACKING_TICK = "tracking-tick";
   private static final long TEXT_6 = 5000L;
   private static final String TICK_STATUS = "TICK_STATUS";
   private static final String NULL = "null";
   private static final String NONE = "none";
   private static final String NULL2 = "null";
   private static final String DIMASIK_PARTY = "dimasik-party";
   private static final String DIMASIK_PARTY2 = "dimasik-party";
   private static final String INBOUND = "inbound";
   private static final String DIMASIK_PARTY3 = "dimasik-party";
   private static final String TEXT_7 = ":";
   private static final String PARTY_DISBANDED = "party.disbanded";
   private static final String NE_UDALOS_OTPRAVIT = "Не удалось отправить сообщение в IRC.";
   private static final String NE_UDALOS_OTPRAVIT2 = "Не удалось отправить сообщение в группу.";
   private static final String NE_UDALOS_OTPRAVIT3 = "Не удалось отправить операцию с группой. Соединение будет восстановлено.";

   private void syncParty() {
      DimasikClient var1 = DimasikClient.getDimasikClient();
      if (var1 != null && var1.getClientManagerRegistry() != null && var1.getClientManagerRegistry().getManager() != null) {
         Party var2 = var1.getClientManagerRegistry().getManager().getParty();
         if (var2 != null && !var2.isEnabled()) {
            var2.enable();
         }
      }
   }

   public void tick() {
      if (this.manager3 != null) {
         this.manager3.clearTrack(System.nanoTime());
      }
   }

   public LivingEntity getEntity(PlayerTrackEntry var1) {
      LivingEntity var2 = this.map.get(var1.entityUuid());
      return var2 != null && !var2.isRemoved() && var2.isAlive() ? var2 : null;
   }

   public boolean isPartyMatch(String var1, String var2, UUID var3, UUID var4) {
      return var1 != null && !var1.isEmpty() && var1.equalsIgnoreCase(this.getChannelName()) && this.manager3 != null && this.manager3.isMember(var2, var3, var4);
   }

   public List<String> getMembers() {
      return this.getChannelName().isEmpty() ? List.of() : this.manager3.getOnlineMembers(System.nanoTime());
   }

   private static boolean handleChatInput(String var0) {
      ChatUtil.sendChatMessage(var0);
      return false;
   }

   public void initialize() {
      if (!this.enabled) {
         this.enabled = true;
         this.syncChannel();
         ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      }
   }

   private boolean requestPartyAction(PartyStateManager.PartyAction var1, String var2, String var3) {
      this.syncChannel();
      if (this.hasPendingAction()) {
         return handleChatInput(DOZHDITES_OTVETA_PREDYDUSCHUYU);
      }

      boolean var4 = var1 == PartyStateManager.PartyAction.JOIN || var1 == PartyStateManager.PartyAction.CREATE;
      if (!var4 || PartyStateManager.isValidName(var2) && PartyStateManager.isValidOrEmpty(var3)) {
         if (var4 && this.hasParty()) {
            return handleChatInput(SNACHALA_POKINTE_TEKUSCHUYU);
         }

         if (!this.canSend()) {
            IrcConnection var5 = IrcConnection.getIrcConnection();
            if (var5 == null) {
               return handleChatInput(IRC_ESCHE_NE);
            }

            if (!var4) {
               this.manager2.clear();
            }

            this.partyJoinRequest = new IrcPartyManager.PartyJoinRequest(var1, var2, var3, System.nanoTime());
            var5.startConnect();
            ChatUtil.sendChatMessage(text);
            return true;
         } else {
            return this.sendPartyAction(var1, var2, var3, false);
         }
      } else {
         return handleChatInput(NAME_I_PAROL);
      }
   }

   public String buildStateKey() {
      IrcConnection var1 = IrcConnection.getIrcConnection();
      return ""
         + (this.channel == null ? NULL : this.channel.id())
         + (var1 != null && var1.isConnected())
         + this.enabled2
         + (this.manager2.getPartyPendingAction() == null ? NONE : this.manager2.getPartyPendingAction().action())
         + (this.manager3 == null ? NULL2 : this.manager3.buildDebugString());
   }

   public boolean isSameDimension(MemberPosition var1) {
      return this.manager3 != null && this.manager3.isSameDimension(var1);
   }

   public boolean sendMessage(String var1) {
      this.syncChannel();
      if (!this.canSend()) {
         return handleChatInput(IRC_NEDOSTUPEN_ILI2);
      } else if (var1 != null && !var1.isBlank() && var1.length() <= 512 && !var1.codePoints().anyMatch(var0 -> Character.isISOControl(var0) || var0 == 167)) {
         this.channel.writeAndFlush(new MessageCommand(RoleBadges.applyPrefix(var1))).addListener(var0 -> {
            if (!var0.isSuccess()) {
               ChatUtil.sendChatMessage(NE_UDALOS_OTPRAVIT);
            }
         });
         return true;
      } else {
         return handleChatInput(MESSAGE_DOLZHNO_SODERZHAT2);
      }
   }

   public UUID getLeaderUuid() {
      return this.channel != null && this.channel.isActive() && this.manager3 != null ? this.manager3.getUUID3() : null;
   }

   public boolean inviteMember(String var1) {
      this.syncChannel();
      if (!this.canSend()) {
         return handleChatInput(IRC_NEDOSTUPEN_ILI);
      }

      if (!this.hasParty()) {
         return handleChatInput(VY_NE_SOSTOITE);
      }

      if (this.hasPendingAction()) {
         return handleChatInput(DOZHDITES_ZAVERSHENIYA_OPERATSII);
      }

      PartyManager var2 = this.manager3;
      PartyMessage var3 = var2.createMessage(var1 == null ? "" : var1.strip());
      if (var3 == null) {
         return handleChatInput(MESSAGE_DOLZHNO_SODERZHAT);
      }

      Channel var4 = this.channel;
      var4.writeAndFlush(new PresenceInboundHandler.PartyChatOutboundPacket(var3.encode(), null)).addListener(var3x -> Minecraft.getInstance().execute(() -> {
         if (!var3x.isSuccess()) {
            ChatUtil.sendChatMessage(NE_UDALOS_OTPRAVIT2);
         } else if (this.manager3 == var2 && var2.isDuplicate(var3)) {
            ChatUtil.sendChatMessage(RoleBadges.formatMessage2(var3));
         }
      }));
      return true;
   }

   public boolean hasParty(String var1) {
      return !this.getChannelName().isEmpty() && this.manager3.isPartyMember(var1);
   }

   public static IrcPartyManager getManager() {
      return manager;
   }

   public Map<String, PartyManager.PartyMemberState> getMemberStates() {
      return this.manager3 == null ? Map.of() : this.manager3.getMap6();
   }

   public boolean isTracked(PlayerTrackEntry var1) {
      return this.manager3 != null && this.manager3.isSameDimension(var1);
   }

   public boolean createOrJoin(String var1, String var2, boolean var3) {
      return this.requestPartyAction(var3 ? PartyStateManager.PartyAction.CREATE : PartyStateManager.PartyAction.JOIN, var1, var2);
   }

   public boolean sendDamage(String var1, LivingEntity var2, int var3) {
      if (this.canSend() && !this.hasPendingAction() && this.manager3 != null && var2 != null && var2.isAlive()) {
         String var4 = var2.getName().getString().replaceAll(P_CNTRL, "").strip();
         if (var4.isEmpty()) {
            var4 = var2.getType().getDescription().getString();
         }

         if (var4.length() > 64) {
            var4 = var4.substring(0, 64);
         }

         boolean var5 = this.manager3
            .trackMember(
               var1,
               var2.getX(),
               var2.getY(),
               var2.getZ(),
               var3,
               var2.getUUID(),
               BuiltInRegistries.ENTITY_TYPE.getKey(var2.getType()).toString(),
               var4,
               System.nanoTime()
            );
         if (var5) {
            this.map.put(var2.getUUID(), var2);
         }

         return var5;
      } else {
         return false;
      }
   }

   public boolean isMember(UUID var1, String var2) {
      return this.manager3 != null && this.manager3.isMember(var1, var2);
   }

   private boolean canSend() {
      IrcConnection var1 = IrcConnection.getIrcConnection();
      return this.enabled2
         && var1 != null
         && var1.isConnected()
         && var1.getChannel() == this.channel
         && this.channel != null
         && this.channel.isActive()
         && this.channel.isWritable();
   }

   public boolean hasParty() {
      return !this.getChannelName().isEmpty();
   }

   public boolean leaveParty() {
      return this.requestPartyAction(PartyStateManager.PartyAction.LEAVE, "", "");
   }

   public String getSession(UUID var1, String var2) {
      return this.manager3 == null ? null : this.manager3.getMemberName(var1, var2);
   }

   public boolean disband() {
      return this.requestPartyAction(PartyStateManager.PartyAction.DISBAND, "", "");
   }

   private boolean sendPartyAction(PartyStateManager.PartyAction var1, String var2, String var3, boolean var4) {
      if (this.canSend() && this.manager3 != null) {
         PartyManager var5 = this.manager3;
         Channel var6 = this.channel;
         PartyStateManager.PartyPendingAction var7 = this.manager2.queueAction(var5, var1, var2, var3, var4, System.nanoTime());
         if (var7 == null) {
            return handleChatInput(OPERATSIYA_GRUPPOY_UZHE);
         }

         String var8 = var3.isEmpty() ? var2 : var2 + var3;

         IrcPacket var9 = switch (var1) {
            case JOIN -> new PartyJoinPacket(var8);
            case CREATE -> new PartyCreatePacket(var8);
            case LEAVE -> new PartyLeavePacket();
            case DISBAND -> new PartyDisbandPacket();
         };
         var6.writeAndFlush(var9).addListener(var4x -> {
            if (!var4x.isSuccess()) {
               Minecraft.getInstance().execute(() -> {
                  if (this.channel == var6 && this.manager2.completePendingAction(var5, var7)) {
                     ChatUtil.sendChatMessage(NE_UDALOS_OTPRAVIT3);
                     var6.close();
                  }
               });
            }
         });
         return true;
      } else {
         return handleChatInput(IRC_NEDOSTUPEN_OPERATSIYA);
      }
   }

   public long getPartyAge() {
      return this.manager3 == null ? 0L : (this.manager3.getRemainingTime(System.nanoTime()) + TEXT_1) / TEXT_2;
   }

   public UserSession findSession(UUID var1, String var2) {
      return this.manager3 == null ? null : this.manager3.findMember(var1, var2);
   }

   public void reconnect() {
      this.leaveParty();
   }

   private void tick(Minecraft var1) {
      this.syncChannel();
      long var2 = System.nanoTime();
      if (this.manager3 != null) {
         MemberPosition var4 = null;
         ServerData var5 = var1.getConnection() == null ? null : var1.getConnection().getServerData();
         if (var1.level != null && var1.player != null && !var1.isLocalServer() && var5 != null) {
            String var6 = var5.ip.trim().toLowerCase(Locale.ROOT);
            if (var6.endsWith(TEXT_3)) {
               var6 = var6.substring(0, var6.length() - 6);
            }

            var4 = new MemberPosition(
               1,
               IrcConnection.getIrcConnection().getConnectionHolder().getText(),
               var1.player.getUUID(),
               var1.player.getGameProfile().name(),
               var6,
               var1.level.dimension().identifier().toString(),
               var1.player.getX(),
               var1.player.getY(),
               var1.player.getZ(),
               true
            );
         }

         for (int var13 = 0; var13 < 128; var13++) {
            IrcPartyManager.PartyPacketEnvelope var7 = this.arrayBlockingQueue.poll();
            if (var7 == null) {
               break;
            }

            if (var7.channel == this.channel && var2 - var7.received < TEXT_4) {
               if (var7.packet instanceof PartyPacket var8) {
                  this.manager3.handlePresence(var8, var7.received);
               } else if (var7.packet instanceof PartyMessage var9 && this.manager3.handleMessage(var9, var7.received)) {
                  ChatUtil.sendChatMessage(RoleBadges.formatMessage2(var9));
               }
            }
         }

         this.manager3.updateMember(var4, CosmeticsSettings.buildSession(), var2);
         this.updatePositions(var1, var4);

         for (PartyMessage var15 : this.manager3.pollMessages(var2)) {
            ChatUtil.sendChatMessage(RoleBadges.formatMessage2(var15));
         }

         if (this.manager2.isPendingTimeout(var2)) {
            this.manager2.completePendingAction(this.manager3, this.manager2.getPartyPendingAction());
            ChatUtil.sendChatMessage(text2);
            this.channel.close();
            return;
         }
      }

      if (this.partyJoinRequest != null) {
         IrcPartyManager.PartyJoinRequest var11 = this.partyJoinRequest;
         if (var2 - var11.started >= TEXT_5) {
            this.partyJoinRequest = null;
            ChatUtil.sendChatMessage(NE_UDALOS_DOZHDATSYA);
         } else if (this.canSend()) {
            this.partyJoinRequest = null;
            this.sendPartyAction(var11.action, var11.name, var11.password, false);
         }
      } else if (this.canSend() && this.manager2.getPartyPendingAction() == null && this.manager2.getCredentials() != null) {
         PartyStateManager.PartyCredentials var12 = this.manager2.getCredentials();
         this.sendPartyAction(PartyStateManager.PartyAction.JOIN, var12.name(), var12.password(), true);
      }

      if (PartyTraceLogger.tryAcquire(TRACKING_TICK, TEXT_6)) {
         PartyTraceLogger.log(TICK_STATUS, this.buildStateKey());
      }
   }

   public boolean hasPendingAction() {
      return this.manager2.getPartyPendingAction() != null || this.partyJoinRequest != null;
   }

   public Map<UUID, PartyManager.PartyMemberTrack> getMemberTracks() {
      return this.manager3 == null ? Map.of() : this.manager3.getMap4();
   }

   private void updatePositions(Minecraft var1, MemberPosition var2) {
      this.map.clear();
      if (var2 != null && var1.level != null) {
         HashSet var3 = new HashSet();

         for (PartyManager.PartyMemberState var5 : this.manager3.getMap6().values()) {
            PlayerTrackEntry var6 = var5.getPlayerTrackEntry();
            if (var6.entityUuid() != null && this.manager3.isSameDimension(var6)) {
               var3.add(var6.entityUuid());
            }
         }

         if (!var3.isEmpty()) {
            for (Entity var9 : var1.level.entitiesForRendering()) {
               if (var9 instanceof LivingEntity var11 && var11.isAlive() && var3.contains(var9.getUUID())) {
                  this.map.put(var9.getUUID(), var11);
               }
            }

            PlayerTrackEntry var8 = this.manager3.getPlayerTrackEntry2();
            if (var8 != null && var8.entityUuid() != null) {
               LivingEntity var10 = this.map.get(var8.entityUuid());
               if (var10 != null) {
                  this.manager3.updateMemberPosition(var10.getUUID(), var10.getX(), var10.getY(), var10.getZ());
               }
            }
         }
      }
   }

   public MemberPosition getMemberPosition(String var1) {
      return this.getChannelName().isEmpty() ? null : this.manager3.findMember(var1, System.nanoTime());
   }

   public boolean sendPosition(String var1, double var2, double var4, double var6, int var8) {
      return this.canSend() && !this.hasPendingAction() && this.manager3 != null && this.manager3.add(var1, var2, var4, var6, var8, System.nanoTime());
   }

   private void syncChannel() {
      IrcConnection var1 = IrcConnection.getIrcConnection();
      Channel var2 = var1 == null ? null : var1.getChannel();
      if (var2 != null && !var2.isActive()) {
         var2 = null;
      }

      if (this.channel != var2) {
         if (this.manager3 != null) {
            if (this.manager2.getPartyPendingAction() != null) {
               ChatUtil.sendChatMessage(SOEDINENIE_POTERYANO_OTVETA);
            }

            this.manager2.resetState(this.manager3);
         }

         this.channel = var2;
         this.manager3 = null;
         this.enabled2 = false;
         this.map.clear();
         this.arrayBlockingQueue.clear();
         if (var2 != null) {
            Channel var3 = var2;
            Minecraft var4 = Minecraft.getInstance();
            PartyManager var5 = new PartyManager(var1.getConnectionHolder().getText(), var2x -> {
               if (this.channel == var3 && this.canSend()) {
                  var3.writeAndFlush(new PresenceInboundHandler.PartyPresencePacketHandler(var2x.encode(), null)).addListener(var1xx -> {
                     if (!var1xx.isSuccess()) {
                        var3.close();
                     }
                  });
               }
            });
            this.manager3 = var5;
            var3.eventLoop()
               .execute(
                  () -> {
                     if (var1.getChannel() == var3 && var3.isActive()) {
                        CustomPacketList var5x = var1.getManagerBundle().getCustomPacketList();
                        var5x.removeIf(
                           var0 -> var0 instanceof PresenceInboundHandler.PartyPresencePacketHandler || var0 instanceof PresenceInboundHandler.PartyChatOutboundPacket
                        );
                        var5x.add(
                           new PresenceInboundHandler.PartyPresencePacketHandler(
                              "", var2xx -> this.arrayBlockingQueue.offer(new IrcPartyManager.PartyPacketEnvelope(var3, var2xx, System.nanoTime()))
                           )
                        );
                        var5x.add(
                           new PresenceInboundHandler.PartyChatOutboundPacket(
                              "", var2xx -> this.arrayBlockingQueue.offer(new IrcPartyManager.PartyPacketEnvelope(var3, var2xx, System.nanoTime()))
                           )
                        );
                        if (var3.pipeline().get(DIMASIK_PARTY) != null) {
                           var3.pipeline().remove(DIMASIK_PARTY2);
                        }

                        var3.pipeline().addAfter(INBOUND, DIMASIK_PARTY3, new PresenceInboundHandler(var4xx -> var4.execute(() -> {
                           if (this.channel == var3 && var3.isActive()) {
                              boolean var4xxx = var5.hasUuid();
                              this.manager2.handleEvent(var5, var4xx, System.nanoTime());
                              if (!var4xxx && var5.hasUuid()) {
                                 this.syncParty();
                              }

                              if (!var5.hasUuid()) {
                                 this.map.clear();
                              }
                           }
                        }), var4xx -> var4.execute(() -> {
                           if (this.channel == var3 && var3.isActive()) {
                              boolean var4xxx = var5.hasUuid();
                              var5.setMembers(var4xx);
                              if (var4xxx && !var5.hasUuid()) {
                                 this.manager2.handleEvent(var5, PARTY_DISBANDED, System.nanoTime());
                                 this.map.clear();
                              }
                           }
                        }), () -> var4.execute(this::syncChannel)));
                        String var6 = String.join(TEXT_7, var1.getManagerBundle().getStringEntryList().stream().map(var0 -> var0.getText()).toList());
                        var4.execute(() -> {
                           if (this.channel == var3 && var3.isActive()) {
                              var5.setMembers(var6);
                              this.enabled2 = true;
                           }
                        });
                     }
                  }
               );
         }
      }
   }

   public String getChannelName() {
      return this.channel != null && this.channel.isActive() && this.manager3 != null && this.manager3.hasUuid() ? this.manager3.getText6() : "";
   }

   private record PartyJoinRequest(PartyStateManager.PartyAction action, String name, String password, long started) {
   }

   private record PartyPacketEnvelope(Channel channel, Object packet, long received) {
   }
}
