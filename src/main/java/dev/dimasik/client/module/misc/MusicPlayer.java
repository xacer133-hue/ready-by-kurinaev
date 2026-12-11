package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.MediaSessionManager;
import dev.dimasik.client.system.EventListener;

public class MusicPlayer extends Module {
   private final IntegerSetting buttonPleyPauza;
   private final IntegerSetting buttonSleduyuschegoTreka;
   private final IntegerSetting buttonPredyduschegoTreka;
   private final CheckboxSetting notifications;
   private final EventListener<KeyInputEvent> eventListener;
   private static final String MUSICPLAYER = "MusicPlayer";
   private static final String PLAYER_TOGO_CHTO = "Плеер того, что играет в браузере";
   private static final String BUTTON_PLEY_PAUZA = "Кнопка плей/пауза";
   private static final String BUTTON_SLEDUYUSCHEGO_TREKA = "Кнопка следующего трека";
   private static final String BUTTON_PREDYDUSCHEGO_TREKA = "Кнопка предыдущего трека";
   private static final String NOTIFICATIONS = "Уведомления";
   private static final String PAUZA = "Пауза";
   private static final String SLEDUYUSCHIY_TRACK = "Следующий трек";
   private static final String PREDYDUSCHIY_TRACK = "Предыдущий трек";
   private static final String VOSPROIZVEDENIE = "Воспроизведение";
   private static final String M = "M";
   private static final String MUSIC = "Музыка";

   private void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1) {
         int var2 = var1.getCount();
         if (var2 != -1) {
            if (var2 == this.buttonPleyPauza.getValue()) {
               this.togglePlayback();
            } else if (var2 == this.buttonSleduyuschegoTreka.getValue()) {
               this.playNext();
            } else if (var2 == this.buttonPredyduschegoTreka.getValue()) {
               this.playPrevious();
            }
         }
      }
   }

   public MusicPlayer() {
      super(MUSICPLAYER, PLAYER_TOGO_CHTO, Category.MISC);
      this.buttonPleyPauza = new IntegerSetting(BUTTON_PLEY_PAUZA, -1);
      this.buttonSleduyuschegoTreka = new IntegerSetting(BUTTON_SLEDUYUSCHEGO_TREKA, -1);
      this.buttonPredyduschegoTreka = new IntegerSetting(BUTTON_PREDYDUSCHEGO_TREKA, -1);
      this.notifications = new CheckboxSetting(NOTIFICATIONS, true);
      this.eventListener = this::onKeyInput;
      this.addSettings(this.buttonPleyPauza, this.buttonSleduyuschegoTreka, this.buttonPredyduschegoTreka, this.notifications);
   }

   private String getPlaybackStatus(MediaSessionManager var1) {
      return var1.hasTrack() ? var1.getTitle() : VOSPROIZVEDENIE;
   }

   public void playNext() {
      MediaSessionManager.getManager().next();
      this.notify(SLEDUYUSCHIY_TRACK);
   }

   private void notify(String var1) {
      if (this.notifications.getValue()) {
         NotificationManager.notify(M, var1, MUSIC, -1);
      }
   }

   public void togglePlayback() {
      MediaSessionManager var1 = MediaSessionManager.getManager();
      boolean var2 = var1.isPlaying();
      var1.togglePlayback();
      this.notify(var2 ? PAUZA : this.getPlaybackStatus(var1));
   }

   @Override
   public void onEnable() {
      MediaSessionManager.getManager().start();
   }

   public void setVolume(int var1) {
      MediaSessionManager.getManager().setVolume(var1);
   }

   @Override
   public void onDisable() {
      MediaSessionManager.getManager().stop();
   }

   public void playPrevious() {
      MediaSessionManager.getManager().previous();
      this.notify(PREDYDUSCHIY_TRACK);
   }
}
