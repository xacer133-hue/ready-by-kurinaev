package dev.dimasik.client.system;

import com.google.gson.Gson;
import java.util.UUID;

public record PartyPacket(
   int version,
   String party,
   String member,
   UUID session,
   long sequence,
   PartyPacket.PartyPacketType kind,
   MemberPosition position,
   PlayerTrackEntry marker,
   UserSession cosmetics
) {
   private static final Gson GSON = new Gson();

   public static PartyPacket decode(String var0) {
      if (var0 != null && var0.length() <= 4096) {
         try {
            PartyPacket var1 = (PartyPacket)GSON.fromJson(var0, PartyPacket.class);
            if (var1 != null && var1.valid()) {
               return var1;
            }

            if (PartyTraceLogger.tryAcquire("decode-invalid", 5000L)) {
               PartyTraceLogger.log(
                  "DECODE_DROP",
                  "reason=invalid-fields " + (var1 == null ? "presence=null" : "version=" + var1.version() + " " + PartyTraceLogger.describePacket(var1))
               );
            }

            return null;
         } catch (RuntimeException var2) {
            if (PartyTraceLogger.tryAcquire("decode-json", 5000L)) {
               PartyTraceLogger.log(
                  "DECODE_DROP",
                  "reason="
                     + var2.getClass().getSimpleName()
                     + " payloadLength="
                     + var0.length()
                     + " startsWithJsonObject="
                     + var0.stripLeading().startsWith("{")
               );
            }

            return null;
         }
      } else {
         if (PartyTraceLogger.tryAcquire("decode-size", 5000L)) {
            PartyTraceLogger.log("DECODE_DROP", "reason=null-or-oversized-payload");
         }

         return null;
      }
   }

   public PartyPacket(
      int var1, String var2, String var3, UUID var4, long var5, PartyPacket.PartyPacketType var7, MemberPosition var8
   ) {
      this(var1, var2, var3, var4, var5, var7, var8, null, null);
   }

   public String encode() {
      return GSON.toJson(this);
   }

   public boolean valid() {
      return this.version == 2
         && this.party != null
         && !this.party.isBlank()
         && this.party.length() <= 128
         && this.member != null
         && !this.member.isBlank()
         && this.member.length() <= 128
         && this.session != null
         && this.sequence > 0L
         && this.kind != null
         && (this.position == null || this.position.valid() && this.member.equalsIgnoreCase(this.position.member()))
         && (this.cosmetics == null || this.kind != PartyPacket.PartyPacketType.LEAVE && this.cosmetics.valid())
         && (
            this.marker == null
               || this.kind != PartyPacket.PartyPacketType.LEAVE
                  && this.marker.valid()
                  && this.position != null
                  && this.position.active()
                  && this.marker.server().equals(this.position.server())
                  && this.marker.dimension().equals(this.position.dimension())
         );
   }

   public PartyPacket(
      int var1,
      String var2,
      String var3,
      UUID var4,
      long var5,
      PartyPacket.PartyPacketType var7,
      MemberPosition var8,
      PlayerTrackEntry var9
   ) {
      this(var1, var2, var3, var4, var5, var7, var8, var9, null);
   }

   public enum PartyPacketType {
      HELLO,
      UPDATE,
      LEAVE;
   }
}
