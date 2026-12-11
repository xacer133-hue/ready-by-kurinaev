package dev.dimasik.client.system;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.function.Consumer;

public final class PartyManager {
   private static final long TEXT_3 = 200000000L;
   private static final long TEXT_4 = 1000000000L;
   public static final long TEXT_5 = 30000000000L;
   private static final long TEXT_6 = 3000000000L;
   private static final long TEXT_7 = 300000000L;
   public static final int TEXT_8 = 32;
   private final String text5;
   private final Consumer<PartyPacket> consumer;
   private final Map<String, PartyManager.PartyMember> map = new HashMap<>();
   private final Map<UUID, Long> map2 = new HashMap<>();
   private final Map<UUID, PartyManager.PartyMemberTrack> map3 = new HashMap<>();
   private final Map<UUID, PartyManager.PartyMemberTrack> map4 = Collections.unmodifiableMap(this.map3);
   private final Map<String, PartyManager.PartyMemberState> map5 = new HashMap<>();
   private final Map<String, PartyManager.PartyMemberState> map6 = Collections.unmodifiableMap(this.map5);
   private PlayerTrackEntry playerTrackEntry2;
   private boolean enabled;
   private final LinkedHashSet<UUID> uUIDSet = new LinkedHashSet<>();
   private final LinkedHashMap<UUID, PartyManager.PartyChatEntry> map7 = new LinkedHashMap<>();
   private long time6;
   private long time7;
   private Set<String> textSet = Set.of();
   private String text6 = "";
   private final Queue<String> queue = new ArrayDeque<>();
   private UUID uUID3;
   private long time8;
   private long time9;
   private MemberPosition memberPosition2;
   private MemberPosition memberPosition3;
   private UserSession userSession2;
   private UserSession userSession3;
   private boolean enabled2;
   private long time10;
   private long time11;
   private static final String JOIN_REQUEST = "JOIN_REQUEST";
   private static final String PARTY = "party.";
   private static final String NOTICE_APPLY = "NOTICE_APPLY";
   private static final String PARTY_CREATED = "party.created";
   private static final String PARTY_JOINED = "party.joined";
   private static final String PARTY_LEAVED = "party.leaved";
   private static final String PARTY_DISBAND = "party.disband";
   private static final String PARTY_DISBANDED = "party.disbanded";
   private static final String PARTY_DELETED = "party.deleted";
   private static final String PARTY_NULL = "party.null";
   private static final String PARTY_KICKED = "party.kicked";
   private static final String PARTY_EXIST = "party.exist";
   private static final String PARTY_NOT_FOUND = "party.not.found";
   private static final String PARTY_PASSWORD_INCORRECT = "party.password.incorrect";
   private static final String PARTY_ALREADY = "party.already";
   private static final String JOIN_IGNORED = "JOIN_IGNORED";
   private static final String PARTY_CONFIRMED = "PARTY_CONFIRMED";
   private static final String TEXT_9 = ":";
   private static final String DIRECTORY_APPLY = "DIRECTORY_APPLY";
   private static final String PARTY_REMOVED = "PARTY_REMOVED";
   private static final String MEMBERS_CLEAR = "MEMBERS_CLEAR";
   private static final long TEXT_10 = 3000000000L;
   private static final long TEXT_11 = 300000000L;
   private static final long TEXT_12 = 1000000L;
   private static final String MARKER_PLACE = "MARKER_PLACE";
   private static final long TEXT_13 = 30000000000L;
   private static final long TEXT_14 = 30000000000L;
   private static final String LOCAL_CONTEXT = "LOCAL_CONTEXT";
   private static final long TEXT_15 = 200000000L;
   private static final long TEXT_16 = 1000000000L;
   private static final String NO_CONFIRMED_LOCAL = "no-confirmed-local-party";
   private static final String NULL_PRESENCE = "null-presence";
   private static final String INVALID_PRESENCE = "invalid-presence";
   private static final String PARTY_MISMATCH = "party-mismatch";
   private static final String SELF_IRC_NAME = "self-irc-name";
   private static final String RETIRED_PEER_SESSION = "retired-peer-session";
   private static final long TEXT_17 = 2000L;
   private static final String PRESENCE_DROP = "PRESENCE_DROP";
   private static final String NULL = "null";
   private static final String SESSION_RECEIVE = "session-receive";
   private static final String PRESENCE_APPLY = "PRESENCE_APPLY";
   private static final String PRESENCE_DROP2 = "PRESENCE_DROP";
   private static final String MEMBER_REMOVE = "MEMBER_REMOVE";
   private static final String MEMBER_INSERT = "MEMBER_INSERT";
   private static final String COORDINATE_DROP = "COORDINATE_DROP";
   private static final String COORDINATE_DROP2 = "COORDINATE_DROP";
   private static final String COORDINATE_INSERT = "COORDINATE_INSERT";
   private static final String COORDINATE_UPDATE = "COORDINATE_UPDATE";
   private static final long TEXT_18 = 1000000L;
   private static final String MARKER_RECEIVE = "MARKER_RECEIVE";
   private static final long TEXT_19 = 180000L;
   private static final long TEXT_20 = 1000000L;
   private static final String SESSION_SEND = "session-send";
   private static final String PRESENCE_SEND = "PRESENCE_SEND";
   private static final long TEXT_21 = 30000000000L;
   private static final String MEMBER_REMOVE2 = "MEMBER_REMOVE";
   private static final long TEXT_22 = 1000000L;
   private static final long TEXT_23 = 30000000000L;

   private static boolean isSamePosition(MemberPosition var0, MemberPosition var1) {
      return var0 == var1
         || var0 != null && var1 != null && var0.uuid().equals(var1.uuid()) && var0.x() == var1.x() && var0.y() == var1.y() && var0.z() == var1.z();
   }

   public PlayerTrackEntry getPlayerTrackEntry2() {
      return this.playerTrackEntry2;
   }

   public void clearTrack(long var1) {
      if (this.playerTrackEntry2 != null) {
         this.playerTrackEntry2 = null;
         this.time6 = 0L;
         this.map5.remove(normalizeName(this.text5));
         if (this.hasUuid()) {
            this.updateTracking(PartyPacket.PartyPacketType.UPDATE, var1);
         }
      }
   }

   public List<PartyMessage> pollMessages(long var1) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = this.map7.values().iterator();

      while (var4.hasNext()) {
         PartyManager.PartyChatEntry var5 = (PartyManager.PartyChatEntry)var4.next();
         if (var1 - var5.received >= TEXT_10) {
            var4.remove();
         } else if (this.hasUuid() && this.isFromMember(var5.chat)) {
            var4.remove();
            if (this.isNewMessage(var5.chat)) {
               var3.add(var5.chat);
            }
         }
      }

      return var3;
   }

   public void setMembers(String var1) {
      HashSet var2 = new HashSet();
      if (var1 != null) {
         for (String var6 : var1.split(TEXT_9)) {
            if (!var6.isBlank()) {
               var2.add(normalizeName(var6));
            }
         }
      }

      this.textSet = var2;
      PartyTraceLogger.log(DIRECTORY_APPLY, var2 + this.buildDebugString());
      if (this.hasUuid()) {
         if (var2.contains(normalizeName(this.text6))) {
            this.enabled2 = true;
         } else if (this.enabled2) {
            PartyTraceLogger.log(PARTY_REMOVED, this.text6 + "");
            this.reset();
         }
      }
   }

   public Map<UUID, PartyManager.PartyMemberTrack> getMap4() {
      return this.map4;
   }

   public boolean isSameDimension(PlayerTrackEntry var1) {
      return this.memberPosition2 != null && this.memberPosition2.active() && var1 != null && this.memberPosition2.dimension().equals(var1.dimension());
   }

   public void updateMemberPosition(UUID var1, double var2, double var4, double var6) {
      if (this.playerTrackEntry2 != null && var1 != null && var1.equals(this.playerTrackEntry2.entityUuid())) {
         if (this.playerTrackEntry2.x() != var2 || this.playerTrackEntry2.y() != var4 || this.playerTrackEntry2.z() != var6) {
            PlayerTrackEntry var8 = this.playerTrackEntry2.position(var2, var4, var6);
            if (var8.valid()) {
               this.playerTrackEntry2 = var8;
               this.enabled = true;
               PartyManager.PartyMemberState var9 = this.map5.get(normalizeName(this.text5));
               if (var9 != null && var9.playerTrackEntry.getId().equals(var8.getId())) {
                  var9.playerTrackEntry = var8;
               }
            }
         }
      }
   }

   private void updateTracking(PartyPacket.PartyPacketType var1, long var2) {
      this.enabled = false;
      this.time9 = var2;
      this.memberPosition3 = this.memberPosition2;
      this.userSession3 = this.userSession2;
      PlayerTrackEntry var4 = this.playerTrackEntry2 != null && var1 != PartyPacket.PartyPacketType.LEAVE && var2 < this.time6
         ? this.playerTrackEntry2.remaining((int)Math.min(TEXT_19, Math.max(1L, (this.time6 - var2) / TEXT_20)))
         : null;
      PartyPacket var5 = new PartyPacket(
         2,
         this.text6,
         this.text5,
         this.uUID3,
         ++this.time8,
         var1,
         this.memberPosition2,
         var4,
         var1 == PartyPacket.PartyPacketType.LEAVE ? null : this.userSession2
      );
      if (PartyTraceLogger.logPartyMessage(SESSION_SEND, var5)) {
         PartyTraceLogger.log(PRESENCE_SEND, PartyTraceLogger.describePacket(var5));
      }

      this.consumer.accept(var5);
   }

   public PartyManager(String var1, Consumer<PartyPacket> var2) {
      this.text5 = var1;
      this.consumer = var2;
   }

   public void reset21() {
      this.queue.clear();
      this.textSet = Set.of();
      this.memberPosition2 = null;
      this.reset();
   }

   public boolean isMember(String var1, UUID var2, UUID var3) {
      if (this.hasUuid() && var1 != null && var2 != null && var3 != null) {
         PartyManager.PartyMember var4 = this.map.get(normalizeName(var1));
         return var4 != null && var3.equals(var4.uUID) && var2.equals(var4.uUID2);
      } else {
         return false;
      }
   }

   public PartyMessage createMessage(String var1) {
      if (!this.hasUuid()) {
         return null;
      }

      PartyMessage var2 = new PartyMessage(
         UUID.randomUUID(), this.text6, this.text5, this.uUID3, RoleBadges.getCredits(), var1
      );
      return var2.valid() ? var2 : null;
   }

   public UUID getUUID3() {
      return this.uUID3;
   }

   public boolean add(String var1, double var2, double var4, double var6, int var8, long var9) {
      return this.trackMember(var1, var2, var4, var6, var8, null, null, null, var9);
   }

   public void leaveParty(long var1) {
      if (this.hasUuid()) {
         this.updateTracking(PartyPacket.PartyPacketType.LEAVE, var1);
      }

      this.queue.clear();
      this.reset();
   }

   public void updateMember(MemberPosition var1, UserSession var2, long var3) {
      boolean var5 = this.memberPosition2 == null
         ? var1 != null
         : var1 == null
            || !this.memberPosition2.uuid().equals(var1.uuid())
            || !this.memberPosition2.server().equals(var1.server())
            || !this.memberPosition2.dimension().equals(var1.dimension());
      this.memberPosition2 = var1;
      this.userSession2 = var2;
      if (var5) {
         PartyTraceLogger.log(LOCAL_CONTEXT, PartyTraceLogger.describeMember(this.memberPosition2));
      }

      if (this.hasUuid()) {
         this.map2.values().removeIf(var2x -> var3 - var2x >= TEXT_23);
         this.map.entrySet().removeIf(var3x -> {
            PartyManager.PartyMember var4 = var3x.getValue();
            if (var3 - var4.time3 < TEXT_21) {
               return false;
            }

            PartyTraceLogger.log(MEMBER_REMOVE2, var3x.getKey() + var4.uUID2 + (var3 - var4.time3) / TEXT_22);
            if (var4.uUID2 != null) {
               this.map3.remove(var4.uUID2);
            }

            return true;
         });
         this.map5.values().removeIf(var2x -> var3 >= var2x.time5);
         boolean var6 = this.playerTrackEntry2 != null && var3 >= this.time6;
         if (var6) {
            this.playerTrackEntry2 = null;
         }

         if (var5) {
            this.map5.remove(normalizeName(this.text5));
            this.playerTrackEntry2 = null;
            this.time6 = 0L;
            this.updateTracking(PartyPacket.PartyPacketType.HELLO, var3);
         } else if (var6
            || var3 - this.time9 >= TEXT_15
               && (this.enabled || var3 - this.time9 >= TEXT_16 || !isSamePosition(this.memberPosition2, this.memberPosition3) || !Objects.equals(this.userSession2, this.userSession3))) {
            this.updateTracking(PartyPacket.PartyPacketType.UPDATE, var3);
         }
      }
   }

   public List<String> getOnlineMembers(long var1) {
      if (!this.hasUuid()) {
         return List.of();
      }

      TreeSet var3 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

      for (PartyManager.PartyMember var5 : this.map.values()) {
         if (var5.uUID2 != null && var5.text != null && !var5.text.isBlank() && var1 >= var5.time3 && var1 - var5.time3 < TEXT_13) {
            var3.add(var5.text);
         }
      }

      return List.copyOf(var3);
   }

   public String buildDebugString() {
      return this.hasUuid()
         + this.text6
         + this.text5
         + this.queue
         + this.map.size()
         + this.map.keySet()
         + this.map3.size()
         + this.time10
         + this.time11
         + this.time8;
   }

   private boolean isFromMember(PartyMessage var1) {
      if (this.text5.equalsIgnoreCase(var1.member())) {
         return this.uUID3.equals(var1.session());
      }

      PartyManager.PartyMember var2 = this.map.get(normalizeName(var1.member()));
      return var2 != null && var2.uUID.equals(var1.session());
   }

   public Map<String, PartyManager.PartyMemberState> getMap6() {
      return this.map6;
   }

   private static String normalizeName(String var0) {
      return var0.trim().toLowerCase(Locale.ROOT);
   }

   public void handleMessage(String var1, long var2) {
      if (var1.startsWith(PARTY)) {
         PartyTraceLogger.log(NOTICE_APPLY, var1 + this.buildDebugString());
      }

      switch (var1) {
         case PARTY_CREATED:
         case PARTY_JOINED:
            String var6 = this.queue.poll();
            if (var6 == null) {
               PartyTraceLogger.log(JOIN_IGNORED, var1 + "");
               return;
            }

            this.reset();
            this.text6 = var6;
            this.uUID3 = UUID.randomUUID();
            this.enabled2 = this.textSet.contains(normalizeName(this.text6));
            PartyTraceLogger.log(PARTY_CONFIRMED, this.buildDebugString() + "");
            this.updateTracking(PartyPacket.PartyPacketType.HELLO, var2);
            break;
         case PARTY_LEAVED:
         case PARTY_DISBAND:
         case PARTY_DISBANDED:
         case PARTY_DELETED:
         case PARTY_NULL:
         case PARTY_KICKED:
            this.reset();
            break;
         case PARTY_EXIST:
         case PARTY_NOT_FOUND:
         case PARTY_PASSWORD_INCORRECT:
         case PARTY_ALREADY:
            this.queue.poll();
      }
   }

   public String getText6() {
      return this.text6;
   }

   public long getRemainingTime(long var1) {
      return this.time7 == 0L ? 0L : Math.max(0L, TEXT_11 - (var1 - this.time7));
   }

   public boolean isSameDimension(MemberPosition var1) {
      return this.memberPosition2 != null && this.memberPosition2.active() && var1 != null && var1.active() && this.memberPosition2.dimension().equals(var1.dimension());
   }

   public String getMemberName(UUID var1, String var2) {
      if (!this.hasUuid()) {
         return null;
      }

      for (PartyManager.PartyMember var4 : this.map.values()) {
         if (var1 != null && var1.equals(var4.uUID2)) {
            return var4.text2;
         }
      }

      if (var2 != null) {
         for (PartyManager.PartyMember var6 : this.map.values()) {
            if (var2.equalsIgnoreCase(var6.text)) {
               return var6.text2;
            }
         }
      }

      return null;
   }

   private void reset() {
      PartyTraceLogger.log(MEMBERS_CLEAR, this.buildDebugString());
      this.text6 = "";
      this.uUID3 = null;
      this.time8 = 0L;
      this.time9 = 0L;
      this.memberPosition3 = null;
      this.userSession2 = null;
      this.userSession3 = null;
      this.enabled2 = false;
      this.map.clear();
      this.map2.clear();
      this.map3.clear();
      this.map5.clear();
      this.uUIDSet.clear();
      this.map7.clear();
      this.playerTrackEntry2 = null;
      this.time6 = 0L;
      this.time7 = 0L;
   }

   public boolean handleMessage(PartyMessage var1, long var2) {
      if (!this.hasUuid() || var1 == null || !var1.valid() || !this.text6.equalsIgnoreCase(var1.party()) || this.uUIDSet.contains(var1.getId())) {
         return false;
      }

      if (!this.isFromMember(var1)) {
         if (this.map7.size() < 128) {
            this.map7.putIfAbsent(var1.getId(), new PartyManager.PartyChatEntry(var1, var2));
         }

         return false;
      } else {
         this.map7.remove(var1.getId());
         return this.isNewMessage(var1);
      }
   }

   public MemberPosition findMember(String var1, long var2) {
      if (!this.isPartyMember(var1)) {
         return null;
      }

      for (PartyManager.PartyMemberTrack var5 : this.map3.values()) {
         MemberPosition var6 = var5.memberPosition;
         if (var1.equalsIgnoreCase(var6.name())
            && var6.active()
            && var6.valid()
            && var2 >= var5.time
            && var2 - var5.time < TEXT_14
            && this.isSameDimension(var6)
            && this.isMember(var6.uuid(), var6.name())) {
            return var6;
         }
      }

      return null;
   }

   public UserSession findMember(UUID var1, String var2) {
      if (!this.hasUuid()) {
         return null;
      }

      for (PartyManager.PartyMember var4 : this.map.values()) {
         if (var1 != null && var1.equals(var4.uUID2) || var2 != null && var2.equalsIgnoreCase(var4.text)) {
            return var4.userSession;
         }
      }

      return null;
   }

   public boolean hasUuid() {
      return this.uUID3 != null;
   }

   public boolean queueJoin(String var1) {
      if (this.queue.isEmpty() && PartyStateManager.isValidName(var1)) {
         this.queue.add(var1);
         PartyTraceLogger.log(JOIN_REQUEST, var1 + this.buildDebugString());
         return true;
      } else {
         return false;
      }
   }

   public boolean trackMember(String var1, double var2, double var4, double var6, int var8, UUID var9, String var10, String var11, long var12) {
      if (this.hasUuid() && this.memberPosition2 != null && this.memberPosition2.active() && this.getRemainingTime(var12) <= 0L) {
         PlayerTrackEntry var14 = new PlayerTrackEntry(
            UUID.randomUUID(), var1, this.memberPosition2.server(), this.memberPosition2.dimension(), var2, var4, var6, var8, var9, var10, var11
         );
         String var15 = normalizeName(this.text5);
         if (var14.valid() && (this.map5.containsKey(var15) || this.map5.size() < 32)) {
            this.playerTrackEntry2 = var14;
            this.time6 = var12 + var8 * TEXT_12;
            this.time7 = var12;
            this.map5.put(var15, new PartyManager.PartyMemberState(this.text5, this.memberPosition2.name(), var14, var12));
            PartyTraceLogger.log(MARKER_PLACE, this.text5 + var14.getId() + var14.name());
            this.updateTracking(PartyPacket.PartyPacketType.UPDATE, var12);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void clearQueue() {
      this.queue.clear();
   }

   public boolean isDuplicate(PartyMessage var1) {
      return this.handleMessage(var1, System.nanoTime());
   }

   public void handlePresence(PartyPacket var1, long var2) {
      this.time10++;
      String var4 = !this.hasUuid()
         ? NO_CONFIRMED_LOCAL
         : (
            var1 == null
               ? NULL_PRESENCE
               : (
                  !var1.valid()
                     ? INVALID_PRESENCE
                     : (
                        !this.text6.equalsIgnoreCase(var1.party())
                           ? PARTY_MISMATCH
                           : (this.text5.equalsIgnoreCase(var1.member()) ? SELF_IRC_NAME : (this.map2.containsKey(var1.session()) ? RETIRED_PEER_SESSION : null))
                     )
               )
         );
      if (var4 != null) {
         if (PartyTraceLogger.tryAcquire(var4 + "", TEXT_17)) {
            PartyTraceLogger.log(PRESENCE_DROP, var4 + this.buildDebugString() + (var1 == null ? NULL : PartyTraceLogger.describePacket(var1)));
         }
      } else {
         boolean var5 = PartyTraceLogger.logPartyMessage(SESSION_RECEIVE, var1);
         if (var5) {
            PartyTraceLogger.log(PRESENCE_APPLY, PartyTraceLogger.describePacket(var1));
         }

         String var6 = normalizeName(var1.member());
         PartyManager.PartyMember var7 = this.map.get(var6);
         if (var7 != null && var7.uUID.equals(var1.session()) && var1.sequence() <= var7.time2) {
            if (var5) {
               PartyTraceLogger.log(PRESENCE_DROP2, var7.time2 + PartyTraceLogger.describePacket(var1));
            }
         } else {
            this.time11++;
            if (var1.kind() == PartyPacket.PartyPacketType.LEAVE) {
               this.map2.put(var1.session(), var2);
               if (var7 == null || var7.uUID.equals(var1.session())) {
                  this.map5.remove(var6);
               }

               if (var7 != null && var7.uUID.equals(var1.session())) {
                  if (var7.uUID2 != null) {
                     this.map3.remove(var7.uUID2);
                  }

                  this.map.remove(var6);
                  this.map5.remove(var6);
                  PartyTraceLogger.log(MEMBER_REMOVE, var6 + var7.uUID2.toString());
               }
            } else {
               boolean var8 = var7 == null || !var7.uUID.equals(var1.session());
               if (var8) {
                  if (var7 != null) {
                     this.map2.put(var7.uUID, var2);
                     if (var7.uUID2 != null) {
                        this.map3.remove(var7.uUID2);
                     }

                     this.map5.remove(var6);
                  }

                  var7 = new PartyManager.PartyMember(var1.session());
                  this.map.put(var6, var7);
                  PartyTraceLogger.log(MEMBER_INSERT, var6 + var7.uUID + this.map.size());
               }

               var7.time2 = var1.sequence();
               var7.time3 = var2;
               var7.text2 = var1.member();
               var7.userSession = var1.cosmetics();
               MemberPosition var9 = var1.position();
               if (var9 != null && var9.active()) {
                  if (var7.uUID2 != null && !var7.uUID2.equals(var9.uuid())) {
                     this.map3.remove(var7.uUID2);
                  }

                  var7.uUID2 = var9.uuid();
                  var7.text = var9.name();
                  if (this.memberPosition2 != null && this.memberPosition2.uuid().equals(var9.uuid())) {
                     this.map3.remove(var9.uuid());
                     if (var5) {
                        PartyTraceLogger.log(COORDINATE_DROP2, var6 + PartyTraceLogger.describeMember(this.memberPosition2) + PartyTraceLogger.describeMember(var9));
                     }
                  } else {
                     PartyManager.PartyMemberTrack var10 = this.map3.get(var9.uuid());
                     if (var10 == null) {
                        this.map3.put(var9.uuid(), new PartyManager.PartyMemberTrack(var9, var2));
                     } else {
                        var10.updateMember(var9, var2);
                     }

                     if (var10 == null || var5) {
                        PartyTraceLogger.log(
                           var10 == null ? COORDINATE_INSERT : COORDINATE_UPDATE, var6 + var1.sequence() + this.map3.size() + PartyTraceLogger.describeMember(var9)
                        );
                     }
                  }
               } else {
                  if (var7.uUID2 != null) {
                     this.map3.remove(var7.uUID2);
                  }

                  var7.uUID2 = null;
                  var7.text = null;
                  if (var5) {
                     PartyTraceLogger.log(COORDINATE_DROP, var6 + "");
                  }
               }

               PlayerTrackEntry var12 = var1.marker();
               if (var12 == null) {
                  this.map5.remove(var6);
               } else {
                  PartyManager.PartyMemberState var11 = this.map5.get(var6);
                  if (var11 != null && var11.playerTrackEntry.getId().equals(var12.getId())) {
                     var11.time5 = Math.min(var11.time5, var2 + var12.remainingMillis() * TEXT_18);
                     if (var11.playerTrackEntry.entityUuid() != null
                        && var11.playerTrackEntry.entityUuid().equals(var12.entityUuid())
                        && var11.playerTrackEntry.entityType().equals(var12.entityType())
                        && var11.playerTrackEntry.dimension().equals(var12.dimension())) {
                        var11.playerTrackEntry = var12;
                     }
                  } else if (var11 != null || this.map5.size() < 32) {
                     this.map5.put(var6, new PartyManager.PartyMemberState(var1.member(), var9.name(), var12, var2));
                     PartyTraceLogger.log(MARKER_RECEIVE, var6 + var12.getId() + var12.name());
                  }
               }

               if (var1.kind() == PartyPacket.PartyPacketType.HELLO || var8) {
                  this.updateTracking(PartyPacket.PartyPacketType.UPDATE, var2);
               }
            }
         }
      }
   }

   public boolean isMember(UUID var1, String var2) {
      for (PartyManager.PartyMember var4 : this.map.values()) {
         if (var1.equals(var4.uUID2) || var2.equalsIgnoreCase(var4.text)) {
            return true;
         }
      }

      return false;
   }

   public boolean isPartyMember(String var1) {
      if (this.hasUuid() && var1 != null) {
         for (PartyManager.PartyMember var3 : this.map.values()) {
            if (var1.equalsIgnoreCase(var3.text)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void updateMember2(MemberPosition var1, long var2) {
      this.updateMember(var1, null, var2);
   }

   private boolean isNewMessage(PartyMessage var1) {
      if (!this.uUIDSet.add(var1.getId())) {
         return false;
      }

      if (this.uUIDSet.size() > 128) {
         this.uUIDSet.removeFirst();
      }

      return true;
   }

   public static final class PartyMemberTrack {
      public MemberPosition memberPosition;
      public double amount;
      public double amount2;
      public long time;
      public static final double TEXT_1 = 4096.0;
      public static final double amount3 = 2.0E8;

      public MemberPosition getMemberPosition() {
         return this.memberPosition;
      }

      public PartyMemberTrack(MemberPosition var1, long var2) {
         this.memberPosition = var1;
         this.amount = var1.x();
         this.amount2 = var1.z();
         this.time = var2;
      }

      public double getProgress(long var1) {
         return Math.clamp((var1 - this.time) / amount3, 0.0, 1.0);
      }

      public double getLerpedX(long var1) {
         return this.amount + (this.memberPosition.x() - this.amount) * this.getProgress(var1);
      }

      public double lerpZ(long var1) {
         return this.amount2 + (this.memberPosition.z() - this.amount2) * this.getProgress(var1);
      }

      public void updateMember(MemberPosition var1, long var2) {
         this.amount = this.getLerpedX(var2);
         this.amount2 = this.lerpZ(var2);
         double var4 = var1.x() - this.memberPosition.x();
         double var6 = var1.z() - this.memberPosition.z();
         if (!this.memberPosition.server().equals(var1.server()) || !this.memberPosition.dimension().equals(var1.dimension()) || var4 * var4 + var6 * var6 > TEXT_1) {
            this.amount = var1.x();
            this.amount2 = var1.z();
         }

         this.memberPosition = var1;
         this.time = var2;
      }
   }

   private record PartyChatEntry(PartyMessage chat, long received) {
   }

   private static final class PartyMember {
      public final UUID uUID;
      public long time2;
      public long time3;
      public UUID uUID2;
      public String text;
      public String text2;
      public UserSession userSession;

      public PartyMember(UUID var1) {
         this.uUID = var1;
      }
   }

   public static final class PartyMemberState {
      public final String text3;
      public final String text4;
      public PlayerTrackEntry playerTrackEntry;
      public final long time4;
      public long time5;
      public static final long TEXT_2 = 1000000L;

      public long getTime4() {
         return this.time4;
      }

      public PartyMemberState(String var1, String var2, PlayerTrackEntry var3, long var4) {
         this.text3 = var1;
         this.text4 = var2;
         this.playerTrackEntry = var3;
         this.time4 = var4;
         this.time5 = var4 + var3.remainingMillis() * TEXT_2;
      }

      public long getTime5() {
         return this.time5;
      }

      public String getText3() {
         return this.text3;
      }

      public PlayerTrackEntry getPlayerTrackEntry() {
         return this.playerTrackEntry;
      }

      public String getText4() {
         return this.text4;
      }
   }
}
