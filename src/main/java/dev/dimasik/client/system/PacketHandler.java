package dev.dimasik.client.system;

public abstract class PacketHandler<T extends IrcPacket> {
   public abstract void handleDebugMessage(T var1);
}
