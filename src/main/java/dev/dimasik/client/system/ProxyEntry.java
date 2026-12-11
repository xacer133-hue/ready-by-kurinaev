package dev.dimasik.client.system;

import lombok.Generated;

public class ProxyEntry {
   private final ProxyEntry.ProxyType proxyType;
   private final String text;
   private final int count;
   private final String text2;
   private final String text3;

   @Generated
   public ProxyEntry.ProxyType getProxyType() {
      return this.proxyType;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public String getText3() {
      return this.text3;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   @Generated
   public ProxyEntry(ProxyEntry.ProxyType var1, String var2, int var3, String var4, String var5) {
      this.proxyType = var1;
      this.text = var2;
      this.count = var3;
      this.text2 = var4;
      this.text3 = var5;
   }

   public enum ProxyType {
      HTTP,
      SOCKS4,
      SOCKS5;
   }
}
