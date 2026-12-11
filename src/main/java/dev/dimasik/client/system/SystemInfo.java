package dev.dimasik.client.system;

import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class SystemInfo implements MinecraftAccess {
   private static final long TEXT_1 = 1048576L;
   private static final double TEXT_2 = 100.0;
   private static final double TEXT_3 = 100.0;
   private static final String TEXT_4 = "0.0";
   private static final String TEXT_5 = "%.2f";
   private static final double TEXT_6 = 20.0;
   private static final String EUROPE_MOSCOW = "Europe/Moscow";
   private static final String HH_MM = "HH:mm";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   @Generated
   private SystemInfo() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static String formatSpeed() {
      LocalPlayer var0 = mc.player;
      double var1 = var0.getX() - var0.xo;
      double var3 = var0.getZ() - var0.zo;
      double var5 = var0.getY() - var0.yo;
      double var7 = Math.hypot(var1, var3);
      var7 = Math.hypot(var7, var5);
      return var7 == 0.0 ? TEXT_4 : String.format(Locale.US, TEXT_5, var7 * TEXT_6);
   }

   public static String getInfo() {
      return "";
   }

   public static int getPing(Player var0) {
      PlayerInfo var1 = mc.getConnection().getPlayerInfo(var0.getUUID());
      return var1 != null ? var1.getLatency() : 0;
   }

   public static String getGpuUsage() {
      String var0 = mc.getGpuUtilization() > TEXT_2 ? ChatFormatting.RED + "" : Math.round(mc.getGpuUtilization()) + "";
      return var0 + "";
   }

   public static int getUsedMemory() {
      Runtime var0 = Runtime.getRuntime();
      long var1 = var0.totalMemory();
      long var3 = var0.freeMemory();
      long var5 = var1 - var3;
      return (int)(var5 / TEXT_1);
   }

   public static String getCurrentTime() {
      ZonedDateTime var0 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.of(EUROPE_MOSCOW));
      return var0.format(DateTimeFormatter.ofPattern(HH_MM));
   }

   public static int getCpuLoad() {
      OperatingSystemMXBean var0 = (OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean();
      double var1 = var0.getProcessCpuLoad();
      return var1 < 0.0 ? 0 : (int)Math.round(var1 * TEXT_3);
   }
}
