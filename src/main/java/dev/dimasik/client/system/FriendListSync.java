package dev.dimasik.client.system;

public class FriendListSync extends PacketHandler<PartyUpdatePacket> {
   public void handleDebugMessage(PartyUpdatePacket var1) {
      String[] var2 = var1.getPacketId().getText2().split(":");
      IrcConnection.getIrcConnection().getManagerBundle().getStringEntryList().clear();

      for (String var6 : var2) {
         IrcConnection.getIrcConnection().getManagerBundle().getStringEntryList().add(new ChatMessage(var6));
      }
   }
}
