package dev.dimasik.client.system;

import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientSoundEvent;
import de.maxhenkel.voicechat.api.events.ClientVoicechatConnectionEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MergeClientSoundEvent;
import de.maxhenkel.voicechat.api.events.VoicechatDisableEvent;

public final class VoiceChatPlugin implements VoicechatPlugin {
   private static final String DIMASIK = "dimasik";

   private static void onClientSound(ClientSoundEvent var0) {
      short[] var1 = VoiceAudioCapture.drain();
      if (var1 != null) {
         var0.setRawAudio(var1);
      }
   }

   private static void onConnection(ClientVoicechatConnectionEvent var0) {
      VoiceChatState.setEnabled8(var0.isConnected());
      VoiceChatState.setEnabled(var0.isConnected() && var0.getVoicechat().isDisabled());
      if (!var0.isConnected()) {
         VoiceAudioCapture.flush();
      }
   }

   private static void onDisabled(VoicechatDisableEvent var0) {
      VoiceChatState.setEnabled(var0.isDisabled());
      if (var0.isDisabled()) {
         VoiceAudioCapture.flush();
      }
   }

   private static void onMergeClientSound(MergeClientSoundEvent var0) {
      if (VoiceAudioCapture.isEnabled()) {
         if (var0.getVoicechat().isDisconnected()) {
            VoiceChatState.setEnabled8(false);
            VoiceAudioCapture.flush();
         } else if (var0.getVoicechat().isDisabled()) {
            VoiceChatState.setEnabled(true);
            VoiceAudioCapture.flush();
         } else {
            VoiceChatState.setEnabled8(true);
            VoiceChatState.setEnabled(false);
            short[] var1 = VoiceAudioCapture.readSamples(960);
            if (var1 != null) {
               var0.mergeAudio(var1);
            }
         }
      }
   }

   public String getPluginId() {
      return DIMASIK;
   }

   public void initialize(VoicechatApi var1) {
      VoiceChatState.setEnabled9(true);
   }

   public void registerEvents(EventRegistration var1) {
      var1.registerEvent(MergeClientSoundEvent.class, VoiceChatPlugin::onMergeClientSound);
      var1.registerEvent(ClientSoundEvent.class, VoiceChatPlugin::onClientSound);
      var1.registerEvent(ClientVoicechatConnectionEvent.class, VoiceChatPlugin::onConnection);
      var1.registerEvent(VoicechatDisableEvent.class, VoiceChatPlugin::onDisabled);
   }
}
