package dev.dimasik.client.system;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import lombok.Generated;

public class ConnectionHolder {
   private Channel channel;
   private ChannelPipeline channelPipeline;
   private String text;
   private String text2;

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   @Generated
   public void setText2(String var1) {
      this.text2 = var1;
   }

   @Generated
   public void setChannel(Channel var1) {
      this.channel = var1;
   }

   @Generated
   public void setChannelPipeline(ChannelPipeline var1) {
      this.channelPipeline = var1;
   }

   @Generated
   public Channel getChannel() {
      return this.channel;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public ChannelPipeline getChannelPipeline() {
      return this.channelPipeline;
   }
}
