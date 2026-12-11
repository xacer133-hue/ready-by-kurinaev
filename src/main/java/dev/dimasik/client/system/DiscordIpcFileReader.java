package dev.dimasik.client.system;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.function.Consumer;

public class DiscordIpcFileReader extends DiscordPipe {
   private final RandomAccessFile randomAccessFile;
   private final Consumer<IrcFrame> consumer;

   private void readInto(ByteBuffer var1) throws IOException {
      var1.rewind();

      while (this.randomAccessFile.length() < var1.remaining()) {
         Thread.onSpinWait();

         try {
            Thread.sleep(100L);
         } catch (InterruptedException var3) {
            var3.printStackTrace();
         }
      }

      while (var1.hasRemaining()) {
         this.randomAccessFile.getChannel().read(var1);
      }
   }

   public DiscordIpcFileReader(String var1, Consumer<IrcFrame> var2) throws IOException {
      this.randomAccessFile = new RandomAccessFile(var1, "rw");
      this.consumer = var2;
      Thread var3 = new Thread(this::readLoop);
      var3.setName("Discord IPC - Read thread");
      var3.start();
   }

   @Override
   public void close() {
      try {
         this.randomAccessFile.close();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   private void readLoop() {
      ByteBuffer var1 = ByteBuffer.allocate(4);

      try {
         while (true) {
            this.readInto(var1);
            IrcFrameType var2 = IrcFrameType.byId(Integer.reverseBytes(var1.getInt(0)));
            this.readInto(var1);
            int var3 = Integer.reverseBytes(var1.getInt(0));
            ByteBuffer var4 = ByteBuffer.allocate(var3);
            this.readInto(var4);
            String var5 = Charset.defaultCharset().decode(var4.rewind()).toString();
            this.consumer.accept(new IrcFrame(var2, JsonParser.parseString(var5).getAsJsonObject()));
         }
      } catch (Exception var6) {
      }
   }

   @Override
   protected void write(ByteBuffer var1) {
      try {
         this.randomAccessFile.write(var1.array());
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }
}
