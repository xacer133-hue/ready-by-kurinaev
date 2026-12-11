package dev.dimasik.client.system;

import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PartyTraceLogger {
   private static final Logger logger = LoggerFactory.getLogger(PartyTraceLogger.DIMASIK_PARTY);
   private static final ConcurrentHashMap<String, Long> map = new ConcurrentHashMap<>();
   private static final boolean enabled = Boolean.getBoolean(PartyTraceLogger.DIMASIK_PARTYTRACE);
   private static final long TEXT_1 = 1000000L;
   private static final long TEXT_2 = 2000L;
   private static final String PARTYTRACE = "[PartyTrace] {} {}";
   private static final String NULL = "null";
   private static final String NO_WORLD = "no-world";
   private static final String DIMASIK_PARTY = "ready by kurinaev/Party";
   private static final String DIMASIK_PARTYTRACE = "dimasik.partyTrace";

   public static boolean tryAcquire(String var0, long var1) {
      if (!enabled) {
         return false;
      }

      long var3 = System.nanoTime();
      Long var5 = map.get(var0);
      if (var5 != null && var3 - var5 < var1 * TEXT_1) {
         return false;
      }

      if (map.size() >= 512) {
         map.clear();
      }

      map.put(var0, var3);
      return true;
   }

   public static boolean getEnabled() {
      return enabled;
   }

   public static String describeMember(MemberPosition var0) {
      return var0 == null ? NO_WORLD : var0.server() + var0.dimension() + var0.name() + var0.x() + var0.y() + var0.z();
   }

   private PartyTraceLogger() {
   }

   public static void log(String var0, String var1) {
      if (enabled) {
         logger.info(PARTYTRACE, var0, var1 == null ? "" : var1);
      }
   }

   public static boolean logPartyMessage(String var0, PartyPacket var1) {
      return var1 != null && tryAcquire(var0 + var1.member(), TEXT_2);
   }

   public static String describePacket(PartyPacket var0) {
      return var0 == null ? NULL : var0.party() + var0.member() + var0.session() + var0.sequence() + var0.kind();
   }
}
