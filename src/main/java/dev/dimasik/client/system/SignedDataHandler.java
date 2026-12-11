package dev.dimasik.client.system;

public class SignedDataHandler extends PacketHandler<AuthPacket> {
   public void handleDebugMessage(AuthPacket var1) {
      try {
         byte[] var2 = var1.readBytes();
         byte[] var3 = SignatureUtil.sign(var2);
         if (var3 == null) {
            System.out.println("Signed data is null!");
            return;
         }

         var1.setPayload(IrcConnection.getIrcConnection().getConnectionHolder().getText());
         var1.setPayload(IrcConnection.getIrcConnection().getConnectionHolder().getText2());
         var1.writeBytes(var2);
         var1.writeBytes(var3);
         PacketSender.send(var1);
      } catch (Exception var4) {
         System.out.println(var4.getMessage());
      }
   }
}
