package dev.dimasik.client.system;

public class IrcChannelUpdater extends PacketHandler<ClientUpdatePacket> {
   public void handleDebugMessage(ClientUpdatePacket var1) {
      String[] var2 = var1.getPacketId().getText2().split(":");
      IrcConnection.getIrcConnection().getManagerBundle().getNicknameList().clear();

      for (String var6 : var2) {
         IrcConnection.getIrcConnection().getManagerBundle().getNicknameList().add(new ChatMessageEntry(var6));
      }
   }
}
