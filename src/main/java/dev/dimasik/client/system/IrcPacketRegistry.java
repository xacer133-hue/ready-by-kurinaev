package dev.dimasik.client.system;

import java.util.ArrayList;

public class IrcPacketRegistry extends ArrayList<IrcPacket> {
   public IrcPacketRegistry() {
      this.add(new AuthPacket(""));
      this.add(new PingPacket());
      this.add(new MessageCommand(""));
      this.add(new EncryptionPacket());
      this.add(new DebugMessageEvent());
      this.add(new PartyUpdatePacket());
      this.add(new ClientUpdatePacket());
   }
}
