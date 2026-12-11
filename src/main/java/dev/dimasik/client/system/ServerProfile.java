package dev.dimasik.client.system;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class ServerProfile {
   private final long time;
   private final String text;
   private final String text2;
   private final String text3;
   private final String text4;
   private final String text5;
   private final String text6;
   private final boolean enabled;
   private final boolean enabled2;
   private final long time2;
   private final long time3;
   private final List<LinkEntry> linkEntryList;
   private static final String SINGLEPLAYER = "Singleplayer";

   public String getText2() {
      return this.text2;
   }

   public String getText4() {
      return this.text4;
   }

   public ServerProfile(
      long var1,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      boolean var9,
      boolean var10,
      long var11,
      long var13,
      List<LinkEntry> var15
   ) {
      this.time = var1;
      this.text = var3;
      this.text2 = var4;
      this.text3 = var5;
      this.text4 = var6;
      this.text5 = var7;
      this.text6 = var8;
      this.enabled = var9;
      this.enabled2 = var10;
      this.time2 = var11;
      this.time3 = var13;
      this.linkEntryList = List.copyOf(var15);
   }

   public String getText() {
      return this.text;
   }

   public String getProfileName(Minecraft var1) {
      if (!this.enabled2) {
         return this.text2;
      } else {
         String var2 = this.getServerName(var1);
         if (LinkEntry.isBlank(var2)) {
            return this.text2;
         } else {
            return LinkEntry.isBlank(this.text2) ? var2 : this.text2;
         }
      }
   }

   public String getText5() {
      return this.text5;
   }

   public boolean isActive() {
      return this.time > 0L;
   }

   public long getTime2() {
      return this.time2;
   }

   public long getTime3() {
      return this.time3;
   }

   public String getText3() {
      return this.text3;
   }

   public String getText6() {
      return this.text6;
   }

   public List<LinkEntry> getLinkEntryList() {
      return this.linkEntryList;
   }

   private String getServerName(Minecraft var1) {
      if (var1 == null || var1.level == null) {
         return "";
      }

      if (var1.isLocalServer()) {
         return SINGLEPLAYER;
      }

      if (var1.getConnection() == null) {
         return "";
      }

      ServerData var2 = var1.getConnection().getServerData();
      return var2 == null ? "" : var2.ip;
   }

   public long getTime() {
      return this.time;
   }

   public boolean getEnabled() {
      return this.enabled;
   }
}
