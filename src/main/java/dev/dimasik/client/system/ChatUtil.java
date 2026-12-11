package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.mixin.ChatComponentMixin_2;
import java.awt.Color;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import lombok.Generated;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public final class ChatUtil implements MinecraftAccess {
   private static final Set<Component> labelSet = Collections.newSetFromMap(new IdentityHashMap<>());
   private static final String DIMASIK = "ready by kurinaev";
   private static final String TEXT_1 = " > ";
   private static final String TEXT_2 = "/";
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void sendMessage(String var0) {
      if (!mc.isSameThread()) {
         mc.execute(() -> sendMessage(var0));
      } else if (mc.player != null && !ConfigLoadingState.isLoading()) {
         addChatMessage(Component.nullToEmpty(var0));
      }
   }

   public static void sendClientMessage(String var0) {
      if (mc.player != null) {
         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
            var0 = ChatMessageFormatter.formatCommand(var0);
            if (var0.startsWith(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().getCharacter().toString())) {
               DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().handleCommand(var0);
            } else if (var0.startsWith(TEXT_2)) {
               mc.player.connection.sendCommand(var0.substring(1));
            } else {
               mc.player.connection.sendChat(var0);
            }
         }
      }
   }

   public static void sendDelayed(Object var0, long var1) {
      if (!mc.isSameThread()) {
         mc.execute(() -> sendDelayed(var0, var1));
      } else if (mc.player != null && mc.gui.hud != null) {
         Component var3 = addChatMessage(buildPrefix(var0));
         if (var3 != null) {
            CompletableFuture.delayedExecutor(Math.max(0L, var1), TimeUnit.MILLISECONDS).execute(() -> mc.execute(() -> {
               if (mc.gui.hud != null && mc.gui.hud.getChat() instanceof ChatComponentMixin_2 var1x) {
                  if (var1x.getMessages().removeIf(var1xx -> var1xx.content() == var3)) {
                     var1x.invokeRefreshTrimmedMessages();
                  }

                  labelSet.remove(var3);
               }
            }));
         }
      }
   }

   public static void clearChat() {
      if (!mc.isSameThread()) {
         mc.execute(ChatUtil::clearChat);
      } else {
         if (mc.gui.hud != null
            && mc.gui.hud.getChat() instanceof ChatComponentMixin_2 var0
            && var0.getMessages().removeIf(var0x -> labelSet.contains(var0x.content()))) {
            var0.invokeRefreshTrimmedMessages();
         }

         labelSet.clear();
      }
   }

   public static void sendChatMessage(Object var0) {
      if (!mc.isSameThread()) {
         mc.execute(() -> sendChatMessage(var0));
      } else if (mc.player != null && !ConfigLoadingState.isLoading()) {
         addChatMessage(buildPrefix(var0));
      }
   }

   @Generated
   private ChatUtil() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   private static Component addChatMessage(Component var0) {
      if (mc.player != null && mc.gui.hud != null) {
         ChatComponentMixin_2 var1 = (ChatComponentMixin_2)mc.gui.hud.getChat();
         GuiMessage var2 = var1.getMessages().isEmpty() ? null : var1.getMessages().getFirst();
         mc.gui.hud.getChat().addClientSystemMessage(var0);
         labelSet.removeIf(var1x -> var1.getMessages().stream().noneMatch(var1xx -> var1xx.content() == var1x));
         if (!var1.getMessages().isEmpty() && var1.getMessages().getFirst() != var2) {
            Component var3 = var1.getMessages().getFirst().content();
            labelSet.add(var3);
            return var3;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static MutableComponent buildPrefix(Object var0) {
      MutableComponent var1 = Component.literal("");
      var1.append(ColorHelper.toGradientText(DIMASIK)).setStyle(Style.EMPTY.withBold(true));
      var1.append(Component.literal(TEXT_1).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB()))));
      if (var0 instanceof Component var2) {
         var1.append(var2).setStyle(Style.EMPTY.withBold(false));
      } else {
         var1.append(
            Component.literal(String.valueOf(var0)).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB())))
         );
      }

      return var1;
   }
}
