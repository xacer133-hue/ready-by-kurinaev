package dev.dimasik.mixin;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.ChatMessageFormatter;
import dev.dimasik.client.system.NameObfuscator;
import dev.dimasik.client.system.NameTagRenderEvent;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.ChatScreenCloseEvent;
import dev.dimasik.client.system.ChatScreenInitEvent;
import dev.dimasik.client.system.ChatCopyHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.InputQuirks;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public class ChatScreenMixin {
   @Shadow
   protected EditBox input;

   @ModifyVariable(method = "handleChatInput", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private String replaceFriendAliasInServerTeleport(String var1) {
      return ConfigLoadingState.isLoading() ? var1 : ChatMessageFormatter.formatCommand(var1);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void onInit(CallbackInfo var1) {
      if (!ConfigLoadingState.isLoading()) {
         ChatScreenInitEvent var2 = new ChatScreenInitEvent();
         DimasikClient.getDimasikClient().getEventBus().post(var2);
      }
   }

   @Inject(
      method = "handleChatInput",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ChatScreen;normalizeChatMessage(Ljava/lang/String;)Ljava/lang/String;",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void sendMessage(String var1, boolean var2, CallbackInfo var3) {
      var1 = ((ChatScreen)(Object)this).normalizeChatMessage(var1);
      if (!var1.isEmpty()) {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().checkPhrase(var1)) {
            var3.cancel();
         } else if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
            if (var1.startsWith(DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().getCharacter().toString())) {
               if (var2) {
                  Minecraft.getInstance().gui.hud.getChat().addRecentChat(var1);
               }

               DimasikClient.getDimasikClient().getClientManagerRegistry().getManager2().handleCommand(var1);
               var3.cancel();
            }
         }
      }
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
   private void mouseClicked(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (!ConfigLoadingState.isLoading()) {
         Vector2f var4 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
         NameTagRenderEvent var5 = new NameTagRenderEvent(var4.x, var4.y, var1.button(), var2);
         DimasikClient.getDimasikClient().getEventBus().post(var5);
         if (var5.getEnabled()) {
            var3.setReturnValue(true);
         } else {
            boolean var6 = var1.button() == 2;
            boolean var7 = var1.button() == 0 && (var1.buttonInfo().modifiers() & InputQuirks.EDIT_SHORTCUT_KEY_MODIFIER) != 0;
            if ((var6 || var7) && ChatCopyHelper.canCopy()) {
               var3.setReturnValue(true);
            }
         }
      }
   }

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   private void keyPressed(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      if (!ConfigLoadingState.isLoading()) {
         if (NameObfuscator.handleKey(var1.key())) {
            var2.setReturnValue(true);
         } else {
            if (var1.isCopy() && !this.hasChatFieldSelection() && ChatCopyHelper.canCopy()) {
               var2.setReturnValue(true);
            }
         }
      }
   }

   private boolean hasChatFieldSelection() {
      EditBox var1 = this.input;
      if (var1 == null) {
         return false;
      }

      String var2 = var1.getHighlighted();
      return var2 != null && !var2.isEmpty();
   }

   @Inject(method = "removed", at = @At("HEAD"))
   private void removed(CallbackInfo var1) {
      if (!ConfigLoadingState.isLoading()) {
         ChatScreenCloseEvent var2 = new ChatScreenCloseEvent();
         DimasikClient.getDimasikClient().getEventBus().post(var2);
      }
   }
}
