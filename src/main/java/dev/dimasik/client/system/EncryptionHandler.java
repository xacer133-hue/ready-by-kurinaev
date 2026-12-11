package dev.dimasik.client.system;

import javax.crypto.spec.SecretKeySpec;

public class EncryptionHandler extends PacketHandler<EncryptionPacket> {
   public void handleDebugMessage(EncryptionPacket var1) {
      String var2 = var1.getPayload();
      byte[] var3 = var1.readBytes();
      SecretKeySpec var4 = new SecretKeySpec(var3, var2);
      IrcConnection.getIrcConnection().getConnectionHolder().getChannelPipeline().addBefore("inbound", "decrypt", new IrcMessageDecoder(var4));
      IrcConnection.getIrcConnection().getConnectionHolder().getChannelPipeline().addBefore("outbound", "encrypt", new IrcFrameEncoder(var4));
      System.out.println("Encryption enabled!");
   }
}
