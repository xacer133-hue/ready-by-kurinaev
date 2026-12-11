package dev.dimasik.client.system;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

public class IrcFrameEncoder extends MessageToByteEncoder<ByteBuf> {
   private final SecretKey secretKey;
   private final SecureRandom secureRandom = new SecureRandom();

   public IrcFrameEncoder(SecretKey var1) {
      this.secretKey = var1;
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      byte[] var4 = new byte[12];
      this.secureRandom.nextBytes(var4);
      byte[] var5 = new byte[var2.readableBytes()];
      var2.readBytes(var5);
      Cipher var6 = Cipher.getInstance("AES/GCM/NoPadding");
      var6.init(1, this.secretKey, new GCMParameterSpec(128, var4));
      var3.writeBytes(var4);
      var3.writeBytes(var6.doFinal(var5));
   }
}
