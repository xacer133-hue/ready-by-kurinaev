package dev.dimasik.client.system;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public final class PresenceInboundHandler extends ChannelInboundHandlerAdapter {
   private final Consumer<String> consumer3;
   private final Consumer<String> consumer4;
   private final Runnable runnable;
   private static final String TEXT_4 = ":";
   private static final String PARTY = "party.";
   private static final String NOTICE_RX = "NOTICE_RX";
   private static final String PARTY_UPDATE_RX = "PARTY_UPDATE_RX";
   private static final String IRC_CHANNEL_INACTIVE = "IRC_CHANNEL_INACTIVE";

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      PartyTraceLogger.log(IRC_CHANNEL_INACTIVE, var1.channel().id() + "");
      this.runnable.run();
      super.channelInactive(var1);
   }

   public PresenceInboundHandler(Consumer<String> var1, Consumer<String> var2, Runnable var3) {
      this.consumer3 = var1;
      this.consumer4 = var2;
      this.runnable = var3;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof DebugMessageEvent var3) {
         String var5 = var3.getPacketId().getText2();
         if (var5 != null) {
            String[] var6 = var5.split(TEXT_4, 3);
            if (var6.length >= 2) {
               String var7 = var6[1].trim();
               if (var7.startsWith(PARTY)) {
                  PartyTraceLogger.log(NOTICE_RX, var5 + "");
               }

               this.consumer3.accept(var7);
            }
         }
      } else if (var2 instanceof PartyUpdatePacket var4) {
         PartyTraceLogger.log(PARTY_UPDATE_RX, var4.getPacketId().getText2() + "");
         this.consumer4.accept(var4.getPacketId().getText2());
      }

      super.channelRead(var1, var2);
   }

   public static final class PartyPresencePacketHandler extends IrcOutboundPacket {
      public final Consumer<PartyPacket> consumer;
      public static final String DIMASIK_PARTY_PRESENCE = "dimasik_party_presence_v2";
      public static final String PRESENCE_DISPATCH = "presence-dispatch";
      public static final long TEXT_1 = 2000L;
      public static final String PRESENCE_DISPATCH2 = "PRESENCE_DISPATCH";
      public static final String DECODED = "decoded";
      public static final String PRESENCE_DECODED = "PRESENCE_DECODED";

      @Override
      public void applyEmote() {
         if (PartyTraceLogger.tryAcquire(PRESENCE_DISPATCH, TEXT_1)) {
            PartyTraceLogger.log(PRESENCE_DISPATCH2, this.getThemeEntry().getText() + this.getThemeEntry().getMessageVisibility().getText() + (this.consumer != null));
         }

         PartyPacket var1 = PartyPacket.decode(this.getThemeEntry().getText2());
         if (var1 != null && this.consumer != null) {
            if (PartyTraceLogger.logPartyMessage(DECODED, var1)) {
               PartyTraceLogger.log(PRESENCE_DECODED, PartyTraceLogger.describePacket(var1));
            }

            this.consumer.accept(var1);
         }
      }

      public PartyPresencePacketHandler(String var1, Consumer<PartyPacket> var2) {
         super(new ThemeEntry(DIMASIK_PARTY_PRESENCE, MessageVisibility.PARTY_ONLY, var1));
         this.consumer = var2;
      }
   }

   public static final class PartyPresenceFrame extends IrcFrameValidator {
      public static final String CUSTOM = "custom_";
      public static final String PARTY_UPDATE = "party_update";
      public static final String DEBUG_MESSAGE = "debug_message";
      public static final long TEXT_2 = 2000L;
      public static final String WIRE_RX = "WIRE_RX";
      public static final String CUSTOM_DIMASIK_PARTY = "custom_dimasik_party_presence_v2";
      public static final String PARTY_ONLY = "party_only";
      public static final String WIRE_ERROR = "wire-error";
      public static final long TEXT_3 = 5000L;
      public static final String WIRE_PROBE_ERROR = "WIRE_PROBE_ERROR";

      public static String field(ByteBuf var0, int var1, int var2) {
         if (var1 + 4 > var0.writerIndex()) {
            return null;
         }

         int var3 = var0.getInt(var1);
         return var3 >= 0 && var3 <= var2 && var1 + 4 + var3 <= var0.writerIndex() ? var0.toString(var1 + 4, var3, StandardCharsets.UTF_8) : null;
      }

      public static void traceFrame(ByteBuf var0) {
         try {
            int var1 = var0.readerIndex();
            String var2 = field(var0, var1, 160);
            if (var2 == null || !var2.startsWith(CUSTOM) && !var2.equals(PARTY_UPDATE) && !var2.equals(DEBUG_MESSAGE)) {
               return;
            }

            var1 += 4 + var0.getInt(var1);
            String var3 = field(var0, var1, 80);
            if (var3 == null) {
               return;
            }

            var1 += 4 + var0.getInt(var1);
            if (var1 + 4 > var0.writerIndex()) {
               return;
            }

            if (PartyTraceLogger.tryAcquire(var2 + var3, TEXT_2)) {
               PartyTraceLogger.log(WIRE_RX, var2 + var3 + var0.getInt(var1) + (var2.equals(CUSTOM_DIMASIK_PARTY) && var3.equals(PARTY_ONLY)));
            }
         } catch (RuntimeException var4) {
            if (PartyTraceLogger.tryAcquire(WIRE_ERROR, TEXT_3)) {
               PartyTraceLogger.log(WIRE_PROBE_ERROR, var4.getClass().getSimpleName());
            }
         }
      }

      @Override
      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         if (PartyTraceLogger.getEnabled() && var2 instanceof ByteBuf var3) {
            traceFrame(var3);
         }

         super.channelRead(var1, var2);
      }
   }

   public static final class PartyChatOutboundPacket extends IrcOutboundPacket {
      public final Consumer<PartyMessage> consumer2;
      public static final String DIMASIK_PARTY_CHAT = "dimasik_party_chat_v1";

      @Override
      public void applyEmote() {
         PartyMessage var1 = PartyMessage.decode(this.getThemeEntry().getText2());
         if (var1 != null && this.consumer2 != null) {
            this.consumer2.accept(var1);
         }
      }

      public PartyChatOutboundPacket(String var1, Consumer<PartyMessage> var2) {
         super(new ThemeEntry(DIMASIK_PARTY_CHAT, MessageVisibility.PARTY_ONLY, var1));
         this.consumer2 = var2;
      }
   }
}
