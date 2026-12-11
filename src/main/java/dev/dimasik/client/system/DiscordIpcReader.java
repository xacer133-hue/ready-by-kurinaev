package dev.dimasik.client.system;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.util.function.Consumer;

public class DiscordIpcReader extends DiscordPipe {
   private final Selector selector = Selector.open();
   private final SocketChannel socketChannel;
   private final Consumer<IrcFrame> consumer;

   public DiscordIpcReader(String var1, Consumer<IrcFrame> var2) throws IOException {
      this.socketChannel = SocketChannel.open(UnixDomainSocketAddress.of(var1));
      this.consumer = var2;
      this.socketChannel.configureBlocking(false);
      this.socketChannel.register(this.selector, 1);
      Thread var3 = new Thread(this::run);
      var3.setName("Discord IPC - Read thread");
      var3.start();
   }

   private void run() {
      DiscordIpcReader.DiscordIpcReadStage var1 = DiscordIpcReader.DiscordIpcReadStage.Opcode;
      ByteBuffer var2 = ByteBuffer.allocate(4);
      ByteBuffer var3 = null;
      IrcFrameType var4 = null;

      try {
         while (true) {
            this.selector.select();
            switch (var1) {
               case Opcode:
                  this.socketChannel.read(var2);
                  if (!var2.hasRemaining()) {
                     var4 = IrcFrameType.byId(Integer.reverseBytes(var2.getInt(0)));
                     var1 = DiscordIpcReader.DiscordIpcReadStage.Length;
                     var2.rewind();
                  }
                  break;
               case Length:
                  this.socketChannel.read(var2);
                  if (!var2.hasRemaining()) {
                     var3 = ByteBuffer.allocate(Integer.reverseBytes(var2.getInt(0)));
                     var1 = DiscordIpcReader.DiscordIpcReadStage.Data;
                     var2.rewind();
                  }
                  break;
               case Data:
                  this.socketChannel.read(var3);
                  if (!var3.hasRemaining()) {
                     String var5 = Charset.defaultCharset().decode(var3.rewind()).toString();
                     this.consumer.accept(new IrcFrame(var4, JsonParser.parseString(var5).getAsJsonObject()));
                     var3 = null;
                     var1 = DiscordIpcReader.DiscordIpcReadStage.Opcode;
                  }
            }
         }
      } catch (Exception var6) {
      }
   }

   @Override
   public void close() {
      try {
         this.selector.close();
         this.socketChannel.close();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   @Override
   protected void write(ByteBuffer var1) {
      try {
         this.socketChannel.write(var1);
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   private enum DiscordIpcReadStage {
      Opcode,
      Length,
      Data;
   }
}
