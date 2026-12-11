package dev.dimasik.client.system;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.lang.management.ManagementFactory;
import java.util.function.BiConsumer;

public class DiscordIpcClient {
   private static final Gson gson = new Gson();
   private static BiConsumer<Integer, String> consumer = DiscordIpcClient::logError;
   private static DiscordPipe discordPipe;
   private static Runnable runnable;
   private static boolean enabled;
   private static JsonObject json;
   private static DiscordUser discordUser;

   public static void setCallback(BiConsumer<Integer, String> var0) {
      consumer = var0;
   }

   public static boolean isConnected() {
      return discordPipe != null;
   }

   private static void logError(int var0, String var1) {
      System.err.println("Discord IPC error " + var0 + " with message: " + var1);
   }

   private static int getPid() {
      String var0 = ManagementFactory.getRuntimeMXBean().getName();
      return Integer.parseInt(var0.substring(0, var0.indexOf(64)));
   }

   private static void sendActivity() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("pid", getPid());
      var0.add("activity", json);
      JsonObject var1 = new JsonObject();
      var1.addProperty("cmd", "SET_ACTIVITY");
      var1.add("args", var0);
      discordPipe.sendFrame(IrcFrameType.Frame, var1);
      json = null;
   }

   private static void handleFrame(IrcFrame var0) {
      if (var0.opcode() == IrcFrameType.Close) {
         if (consumer != null) {
            consumer.accept(var0.data().get("code").getAsInt(), var0.data().get("message").getAsString());
         }

         close();
      } else if (var0.opcode() == IrcFrameType.Frame) {
         if (var0.data().has("evt") && var0.data().get("evt").getAsString().equals("ERROR")) {
            JsonObject var1 = var0.data().getAsJsonObject("data");
            if (consumer != null) {
               consumer.accept(var1.get("code").getAsInt(), var1.get("message").getAsString());
            }
         } else if (var0.data().has("cmd") && var0.data().get("cmd").getAsString().equals("DISPATCH")) {
            enabled = true;
            discordUser = (DiscordUser)gson.fromJson(var0.data().getAsJsonObject("data").getAsJsonObject("user"), DiscordUser.class);
            if (runnable != null) {
               runnable.run();
            }

            if (json != null) {
               sendActivity();
            }
         }
      }
   }

   public static DiscordUser getDiscordUser() {
      return discordUser;
   }

   public static void updatePresence(RichPresenceBuilder var0) {
      if (discordPipe != null) {
         json = var0.build();
         if (enabled) {
            sendActivity();
         }
      }
   }

   public static boolean connect(long var0, Runnable var2) {
      discordPipe = DiscordPipe.connect(DiscordIpcClient::handleFrame);
      if (discordPipe == null) {
         return false;
      }

      runnable = var2;
      JsonObject var3 = new JsonObject();
      var3.addProperty("v", 1);
      var3.addProperty("client_id", Long.toString(var0));
      discordPipe.sendFrame(IrcFrameType.Handshake, var3);
      return true;
   }

   public static void close() {
      if (discordPipe != null) {
         discordPipe.close();
         discordPipe = null;
         runnable = null;
         enabled = false;
         json = null;
         discordUser = null;
      }
   }
}
