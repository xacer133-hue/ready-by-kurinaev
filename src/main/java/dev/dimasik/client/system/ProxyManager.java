package dev.dimasik.client.system;

import io.netty.channel.ChannelPipeline;
import lombok.Generated;

public class ProxyManager {
   private ProxyEntry proxyEntry = null;

   @Generated
   public ProxyEntry getProxyEntry() {
      return this.proxyEntry;
   }

   public void initChannel(ChannelPipeline var1) {
   }

   @Generated
   public void setProxyEntry(ProxyEntry var1) {
      this.proxyEntry = var1;
   }
}
