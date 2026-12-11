package dev.dimasik.client.system;

import lombok.Generated;

public class PacketId {
   private final String text;
   private final PacketScope packetScope;
   private String text2 = "";

   @Generated
   public void setText2(String var1) {
      this.text2 = var1;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof PacketId var2) ? super.equals(var1) : this.text.equals(var2.getText()) && this.packetScope.equals(var2.getPacketScope());
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public PacketScope getPacketScope() {
      return this.packetScope;
   }

   @Generated
   public PacketId(String var1, PacketScope var2, String var3) {
      this.text = var1;
      this.packetScope = var2;
      this.text2 = var3;
   }

   @Generated
   public PacketId(String var1, PacketScope var2) {
      this.text = var1;
      this.packetScope = var2;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }
}
