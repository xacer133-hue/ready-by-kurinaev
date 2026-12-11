package dev.dimasik.client.system;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MediaSessionManager implements MinecraftAccess {
   private static final Logger logger = LoggerFactory.getLogger(MediaSessionManager.DIMASIK_MUSIC);
   private static final MediaSessionManager manager = new MediaSessionManager();
   private static final String ASSETS_DIMASIK_MEDIA = "/assets/dimasik/media/media_session.ps1";
   private static final long TEXT_1 = 400L;
   private static final int TEXT_2 = 3;
   private final ExecutorService executorService = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, DIMASIK_MEDIA_COMMAND);
      var1.setDaemon(true);
      return var1;
   });
   private final Path path;
   private final Path path2;
   private final Path path3;
   private final AtomicInteger atomicInteger;
   private volatile Process process;
   private volatile boolean enabled;
   private volatile int count;
   private volatile int count2;
   private volatile MediaSessionManager.MediaPlaybackState mediaPlaybackState;
   private volatile String text;
   private volatile String text2;
   private volatile Identifier identifier;
   private volatile String text3;
   private volatile int count3;
   private volatile long time;
   private volatile long time2;
   private static final String DIMASIK_MEDIA_SESSION = "dimasik_media_session.ps1";
   private static final String DIMASIK_MEDIA_ART = "dimasik_media_art.png";
   private static final String DIMASIK_MEDIA_CMD = "dimasik_media_cmd.txt";
   private static final long TEXT_3 = -1L;
   private static final long TEXT_4 = -1L;
   private static final String JAVA_IO_TMPDIR = "java.io.tmpdir";
   private static final String TEXT_5 = ".";
   private static final String OS_NAME = "os.name";
   private static final String WIN = "win";
   private static final String DOSTUPNO_ONLY_WINDOWS = "Доступно только на Windows";
   private static final long TEXT_6 = -1L;
   private static final long TEXT_7 = -1L;
   private static final String POWERSHELL_EXE = "powershell.exe";
   private static final String NOPROFILE = "-NoProfile";
   private static final String NONINTERACTIVE = "-NonInteractive";
   private static final String WINDOWSTYLE = "-WindowStyle";
   private static final String HIDDEN = "Hidden";
   private static final String EXECUTIONPOLICY = "-ExecutionPolicy";
   private static final String BYPASS = "Bypass";
   private static final String FILE = "-File";
   private static final String INTERVALMS = "-IntervalMs";
   private static final long TEXT_8 = 400L;
   private static final String ARTPATH = "-ArtPath";
   private static final String COMMANDPATH = "-CommandPath";
   private static final String DIMASIK_MEDIA = "ready by kurinaev-Media";
   private static final String DIMASIK_MEDIA_ERRORS = "ready by kurinaev-Media-Errors";
   private static final String MEDIAPLEER_MOST_NE = "Медиаплеер: мост не запустился";
   private static final String ASSETS_DIMASIK_MEDIA2 = "/assets/dimasik/media/media_session.ps1";
   private static final String SKRIPT_MOSTA_OTSUTSTVUET = "скрипт моста отсутствует в ресурсах";
   private static final String MEDIAPLEER_CHTENIE_SOSTOYANIYA = "Медиаплеер: чтение состояния прервано: {}";
   private static final String TEXT_9 = "#<";
   private static final String OBJS = "<Objs";
   private static final String MEDIAPLEER_MOST = "Медиаплеер (мост): {}";
   private static final String MOST_MEDIASEANSA_NE = "Мост медиасеанса не отвечает";
   private static final String MEDIAPLEER_MOST_ZAVERSHILSYA = "Медиаплеер: мост завершился, перезапуск {}/{}";
   private static final long TEXT_10 = 3000L;
   private static final String OK = "ok";
   private static final String REASON = "reason";
   private static final String REASON2 = "reason";
   private static final String VOLUME = "volume";
   private static final long TEXT_11 = -1L;
   private static final long TEXT_12 = -1L;
   private static final String NO_SESSION = "no-session";
   private static final String THUMBID = "thumbId";
   private static final String THUMB = "thumb";
   private static final String PLAYING = "Playing";
   private static final String STATUS = "status";
   private static final String POSITION = "position";
   private static final String AGE = "age";
   private static final long TEXT_13 = 2000L;
   private static final String TITLE = "title";
   private static final String ARTIST = "artist";
   private static final String DURATION = "duration";
   private static final String APP = "app";
   private static final String CANSEEK = "canSeek";
   private static final String CANNEXT = "canNext";
   private static final String CANPREV = "canPrev";
   private static final String VOLUME2 = "volume";
   private static final String MEDIAPLEER_NE_RAZOBRAL = "Медиаплеер: не разобрал строку состояния: {}";
   private static final long TEXT_14 = 80L;
   private static final long TEXT_15 = -1L;
   private static final long TEXT_16 = -1L;
   private static final long TEXT_17 = 400L;
   private static final long TEXT_18 = -1L;
   private static final long TEXT_19 = 350L;
   private static final long TEXT_20 = -1L;
   private static final long TEXT_21 = 200L;
   private static final long TEXT_22 = 2500L;
   private static final long TEXT_23 = -1L;
   private static final long TEXT_24 = 20000L;
   private static final long TEXT_25 = 20000L;
   private static final long TEXT_26 = 5000L;
   private static final String DIMASIK = "dimasik";
   private static final String PAUSE = "pause";
   private static final String PLAY = "play";
   private static final String NEXT = "next";
   private static final String PREVIOUS = "previous";
   private static final String SEEK = "seek";
   private static final String VOLUME3 = "volume";
   private static final String EXE = ".exe";
   private static final long TEXT_27 = 1000000L;
   private static final long TEXT_28 = 60000L;
   private static final long TEXT_29 = -1L;
   private static final long TEXT_30 = -1L;
   private static final String MEDIAPLEER_COMMAND_NE = "Медиаплеер: команда {} не отправлена: {}";
   private static final String DIMASIK_ARTWORK = "dimasik-artwork";
   private static final String MEDIAPLEER_OBLOZHKA_NE = "Медиаплеер: обложка не прочитана: {}";
   private static final String DIMASIK_MEDIA_COMMAND = "ready by kurinaev-Media-Command";
   private static final String DIMASIK_MUSIC = "ready by kurinaev/Music";

   private static String buildKey(String var0, String var1) {
      return (var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT)) + "";
   }

   public boolean canSeek() {
      return this.mediaPlaybackState.present() && this.mediaPlaybackState.seekable() && this.mediaPlaybackState.durationMs() > 0L;
   }

   public boolean isPaused() {
      return this.mediaPlaybackState.present() && !this.mediaPlaybackState.playing();
   }

   private void handleResponse(String var1) {
      try {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (!var2.get(OK).getAsBoolean()) {
            String var23 = var2.has(REASON) ? var2.get(REASON2).getAsString() : "";
            this.mediaPlaybackState = new MediaSessionManager.MediaPlaybackState(
               false, "", "", "", false, 0L, 0L, false, false, false, readInt(var2, VOLUME, -1), System.nanoTime()
            );
            this.text3 = "";
            this.count3 = 0;
            this.time = TEXT_11;
            this.time2 = TEXT_12;
            this.text = NO_SESSION.equals(var23) ? "" : var23;
            this.text2 = "";
            this.releaseTexture();
            return;
         }

         this.text = "";
         String var3 = getString(var2, THUMBID);
         String var4 = getString(var2, THUMB);
         boolean var5 = PLAYING.equalsIgnoreCase(getString(var2, STATUS));
         long var6 = Math.max(0L, var2.get(POSITION).getAsLong());
         long var8 = var5 ? Math.clamp(getLong(var2, AGE, 0L), 0L, TEXT_13) : 0L;
         long var10 = var6 + var8;
         String var12 = getString(var2, TITLE);
         String var13 = getString(var2, ARTIST);
         String var14 = buildKey(var12, var13);
         long var15 = this.getPositionMs();
         boolean var17 = this.mediaPlaybackState.present() && (var14.equals(this.text3) || matchesTrack(this.text3, var14));
         long var18 = this.resolveDuration(Math.max(0L, var2.get(DURATION).getAsLong()), var15);
         long var20 = this.syncPosition(var5, var17, var10, var15);
         this.text3 = var14;
         this.time2 = var10;
         this.mediaPlaybackState = new MediaSessionManager.MediaPlaybackState(
            true,
            var12,
            var13,
            getString(var2, APP),
            var5,
            var20,
            var18,
            var2.get(CANSEEK).getAsBoolean(),
            var2.get(CANNEXT).getAsBoolean(),
            var2.get(CANPREV).getAsBoolean(),
            readInt(var2, VOLUME2, -1),
            System.nanoTime()
         );
         if (!var3.equals(this.text2)) {
            this.text2 = var3;
            if (var4.isBlank()) {
               this.releaseTexture();
            } else {
               this.loadCover(var4, var3);
            }
         }
      } catch (Exception var22) {
         logger.warn(MEDIAPLEER_NE_RAZOBRAL, var22.getMessage());
      }
   }

   private long resolveDuration(long var1, long var3) {
      if (var1 >= TEXT_24) {
         return var1;
      }

      long var5 = this.mediaPlaybackState.durationMs();
      return var5 >= TEXT_25 && var3 < var5 + TEXT_26 ? var5 : 0L;
   }

   private static String getString(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   private static Path getTempPath(String var0) {
      return Path.of(System.getProperty(JAVA_IO_TMPDIR, TEXT_5), var0);
   }

   public String getText() {
      return this.text;
   }

   public synchronized void stop() {
      if (this.count > 0) {
         this.count--;
      }

      if (this.count <= 0) {
         this.enabled = false;
         Process var1 = this.process;
         this.process = null;
         if (var1 != null) {
            var1.destroy();
         }

         this.mediaPlaybackState = MediaSessionManager.MediaPlaybackState.EMPTY;
         this.text3 = "";
         this.count3 = 0;
         this.time = TEXT_6;
         this.time2 = TEXT_7;
         this.text = "";
         this.releaseTexture();
      }
   }

   private static boolean isWindows() {
      return System.getProperty(OS_NAME, "").toLowerCase().contains(WIN);
   }

   public void previous() {
      this.writeState(PREVIOUS, 0L);
   }

   public boolean hasTrack() {
      return this.mediaPlaybackState.present() && !this.mediaPlaybackState.title().isBlank();
   }

   private void releaseTexture() {
      Identifier var1 = this.identifier;
      this.identifier = null;
      if (var1 != null) {
         mc.execute(() -> mc.getTextureManager().release(var1));
      }
   }

   private void startProcess() {
      try {
         this.loadBridgeScript();
         ProcessBuilder var1 = new ProcessBuilder(
            POWERSHELL_EXE,
            NOPROFILE,
            NONINTERACTIVE,
            WINDOWSTYLE,
            HIDDEN,
            EXECUTIONPOLICY,
            BYPASS,
            FILE,
            this.path.toString(),
            INTERVALMS,
            String.valueOf(TEXT_8),
            ARTPATH,
            this.path2.toString(),
            COMMANDPATH,
            this.path3.toString()
         );
         Files.deleteIfExists(this.path3);
         Process var2 = var1.start();
         this.process = var2;
         this.startThread(DIMASIK_MEDIA, () -> this.readProcessOutput(var2));
         this.startThread(DIMASIK_MEDIA_ERRORS, () -> this.drainErrors(var2));
         this.text = "";
      } catch (Exception var3) {
         this.text = var3.getMessage() + "";
         logger.error(MEDIAPLEER_MOST_NE, var3);
      }
   }

   public synchronized void start() {
      if (!isWindows()) {
         this.text = DOSTUPNO_ONLY_WINDOWS;
      } else {
         this.count++;
         if (!this.enabled) {
            this.enabled = true;
            this.count2 = 0;
            this.startProcess();
         }
      }
   }

   public long getPositionMs() {
      MediaSessionManager.MediaPlaybackState var1 = this.mediaPlaybackState;
      if (!var1.present()) {
         return 0L;
      }

      long var2 = var1.basePositionMs();
      if (var1.playing()) {
         var2 += Math.max(0L, (System.nanoTime() - var1.receivedAt()) / TEXT_27);
      }

      long var4 = var1.durationMs();
      return var4 > 0L && var2 > var4 && var4 >= TEXT_28 ? var4 : Math.max(0L, var2);
   }

   public void next() {
      this.writeState(NEXT, 0L);
   }

   private void loadCover(String var1, String var2) {
      this.executorService.execute(() -> {
         try {
            byte[] var3 = Files.readAllBytes(Path.of(var1));
            NativeImage var4 = NativeImage.read(var3);
            mc.execute(() -> this.applyCover(var2, var4));
         } catch (Exception var5) {
            logger.warn(MEDIAPLEER_OBLOZHKA_NE, var5.getMessage());
         }
      });
   }

   private void loadBridgeScript() throws IOException {
      try (InputStream var1 = MediaSessionManager.class.getResourceAsStream(ASSETS_DIMASIK_MEDIA2)) {
         if (var1 == null) {
            throw new IOException(SKRIPT_MOSTA_OTSUTSTVUET);
         }

         byte[] var2 = var1.readAllBytes();
         boolean var3 = var2.length >= 3 && (var2[0] & 255) == 239 && (var2[1] & 255) == 187 && (var2[2] & 255) == 191;

         try (OutputStream var4 = Files.newOutputStream(this.path)) {
            if (!var3) {
               var4.write(new byte[]{-17, -69, -65});
            }

            var4.write(var2);
         }
      }
   }

   public String getAppName() {
      String var1 = this.mediaPlaybackState.app();
      if (var1.isBlank()) {
         return "";
      }

      String var2 = var1.endsWith(EXE) ? var1.substring(0, var1.length() - 4) : var1;
      int var3 = Math.max(var2.lastIndexOf(92), var2.lastIndexOf(33));
      if (var3 >= 0 && var3 + 1 < var2.length()) {
         var2 = var2.substring(var3 + 1);
      }

      return var2;
   }

   public Identifier getIdentifier() {
      return this.identifier;
   }

   public boolean hasVolume() {
      return this.mediaPlaybackState.volume() >= 0;
   }

   public static MediaSessionManager getManager() {
      return manager;
   }

   private void writeState(String var1, long var2) {
      if (this.process != null) {
         this.executorService.execute(() -> {
            try {
               Path var4 = Path.of(this.path3 + "");
               Files.writeString(var4, var1 + var2 + System.lineSeparator(), StandardCharsets.UTF_8);
               Files.move(var4, this.path3, StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception var5) {
               logger.warn(MEDIAPLEER_COMMAND_NE, var1, var5.getMessage());
            }
         });
      }
   }

   private static long getLong(JsonObject var0, String var1, long var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsLong() : var2;
   }

   public void stop2() {
      synchronized (this) {
         this.count = 0;
         this.enabled = false;
         Process var2 = this.process;
         this.process = null;
         if (var2 != null) {
            var2.destroy();
         }

         this.mediaPlaybackState = MediaSessionManager.MediaPlaybackState.EMPTY;
         this.text3 = "";
         this.count3 = 0;
         this.time = TEXT_29;
         this.time2 = TEXT_30;
         this.text = "";
         this.releaseTexture();
      }

      this.executorService.shutdownNow();
   }

   public void updateState() {
      if (!this.isPlaying()) {
         this.togglePlayback();
      }
   }

   private MediaSessionManager() {
      this.path = getTempPath(DIMASIK_MEDIA_SESSION);
      this.path2 = getTempPath(DIMASIK_MEDIA_ART);
      this.path3 = getTempPath(DIMASIK_MEDIA_CMD);
      this.atomicInteger = new AtomicInteger();
      this.mediaPlaybackState = MediaSessionManager.MediaPlaybackState.EMPTY;
      this.text = "";
      this.text2 = "";
      this.text3 = "";
      this.time = TEXT_3;
      this.time2 = TEXT_4;
   }

   public int getVolume() {
      return Math.max(0, this.mediaPlaybackState.volume());
   }

   private void readProcessOutput(Process var1) {
      String var3;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream(), StandardCharsets.UTF_8))) {
         while ((var3 = var2.readLine()) != null) {
            if (!this.enabled) {
               return;
            }

            this.handleResponse(var3);
         }
      } catch (IOException var7) {
         if (this.enabled) {
            logger.warn(MEDIAPLEER_CHTENIE_SOSTOYANIYA, var7.getMessage());
         }
      }

      if (this.enabled) {
         this.handleFailure();
      }
   }

   public void update() {
      if (this.isPlaying()) {
         this.togglePlayback();
      }
   }

   private long syncPosition(boolean var1, boolean var2, long var3, long var5) {
      boolean var7 = this.time2 < 0L || var3 > this.time2 + TEXT_14;
      if (!var2) {
         this.count3 = 0;
         this.time = TEXT_15;
         return var3;
      }

      if (!var1) {
         this.count3 = 0;
         this.time = TEXT_16;
         return var5;
      }

      if (var7 && var5 > var3 + TEXT_17) {
         this.count3 = 0;
         this.time = TEXT_18;
         return var3;
      }

      if (var3 >= var5 - TEXT_19) {
         this.count3 = 0;
         this.time = TEXT_20;
         return Math.max(var5, var3);
      }

      boolean var8 = this.time >= 0L && var3 > this.time + TEXT_21;
      int var9 = var3 < TEXT_22 ? 3 : 2;
      if (var8) {
         this.count3++;
         this.time = var3;
         if (this.count3 >= var9) {
            this.count3 = 0;
            this.time = TEXT_23;
            return var3;
         } else {
            return var5;
         }
      } else {
         this.count3 = 0;
         this.time = var3;
         return var5;
      }
   }

   public String getTitle() {
      return this.mediaPlaybackState.title();
   }

   public String getArtist() {
      return this.mediaPlaybackState.artist();
   }

   private void startThread(String var1, Runnable var2) {
      Thread var3 = new Thread(var2, var1);
      var3.setDaemon(true);
      var3.start();
   }

   private static boolean matchesTrack(String var0, String var1) {
      if (var0 == null || var0.isEmpty() || var1 == null) {
         return false;
      }

      if (var0.equals(var1)) {
         return true;
      }

      int var2 = var0.indexOf(1);
      int var3 = var1.indexOf(1);
      String var4 = var2 < 0 ? var0 : var0.substring(0, var2);
      String var5 = var3 < 0 ? var1 : var1.substring(0, var3);
      return var4.length() >= 3 && var5.length() >= 3 ? var4.equals(var5) || var4.contains(var5) || var5.contains(var4) : false;
   }

   private void applyCover(String var1, NativeImage var2) {
      if (!var1.equals(this.text2)) {
         var2.close();
      } else {
         Identifier var3 = this.identifier;
         Identifier var4 = Identifier.fromNamespaceAndPath(DIMASIK, this.atomicInteger.incrementAndGet() + "");
         mc.getTextureManager().register(var4, new DynamicTexture(() -> DIMASIK_ARTWORK, var2));
         this.identifier = var4;
         if (var3 != null) {
            mc.getTextureManager().release(var3);
         }
      }
   }

   public void seek(long var1) {
      long var3 = this.getDuration();
      long var5 = Math.max(0L, var3 > 0L ? Math.min(var1, var3) : var1);
      MediaSessionManager.MediaPlaybackState var7 = this.mediaPlaybackState;
      this.mediaPlaybackState = new MediaSessionManager.MediaPlaybackState(
         var7.present(),
         var7.title(),
         var7.artist(),
         var7.app(),
         var7.playing(),
         var5,
         var7.durationMs(),
         var7.seekable(),
         var7.canNext(),
         var7.canPrevious(),
         var7.volume(),
         System.nanoTime()
      );
      this.writeState(SEEK, var5);
   }

   public boolean isPlaying() {
      return this.mediaPlaybackState.playing();
   }

   private void drainErrors(Process var1) {
      String var3;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getErrorStream(), StandardCharsets.UTF_8))) {
         while ((var3 = var2.readLine()) != null) {
            if (!var3.isBlank() && !var3.startsWith(TEXT_9) && !var3.startsWith(OBJS)) {
               logger.warn(MEDIAPLEER_MOST, var3);
            }
         }
      } catch (IOException var7) {
      }
   }

   public boolean canSkip() {
      return this.mediaPlaybackState.canNext() || this.mediaPlaybackState.canPrevious();
   }

   private synchronized void handleFailure() {
      if (this.enabled) {
         if (++this.count2 > 3) {
            this.text = MOST_MEDIASEANSA_NE;
            this.enabled = false;
         } else {
            logger.warn(MEDIAPLEER_MOST_ZAVERSHILSYA, this.count2, 3);

            try {
               Thread.sleep(TEXT_10);
            } catch (InterruptedException var2) {
               Thread.currentThread().interrupt();
               return;
            }

            if (this.enabled) {
               this.startProcess();
            }
         }
      }
   }

   public void setVolume(int var1) {
      int var2 = Math.max(0, Math.min(100, var1));
      MediaSessionManager.MediaPlaybackState var3 = this.mediaPlaybackState;
      this.mediaPlaybackState = new MediaSessionManager.MediaPlaybackState(
         var3.present(),
         var3.title(),
         var3.artist(),
         var3.app(),
         var3.playing(),
         var3.basePositionMs(),
         var3.durationMs(),
         var3.seekable(),
         var3.canNext(),
         var3.canPrevious(),
         var2,
         var3.receivedAt()
      );
      this.writeState(VOLUME3, var2);
   }

   private static int readInt(JsonObject var0, String var1, int var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : var2;
   }

   public void togglePlayback() {
      boolean var1 = this.isPlaying();
      MediaSessionManager.MediaPlaybackState var2 = this.mediaPlaybackState;
      this.mediaPlaybackState = new MediaSessionManager.MediaPlaybackState(
         var2.present(),
         var2.title(),
         var2.artist(),
         var2.app(),
         !var1,
         this.getPositionMs(),
         var2.durationMs(),
         var2.seekable(),
         var2.canNext(),
         var2.canPrevious(),
         var2.volume(),
         System.nanoTime()
      );
      this.writeState(var1 ? PAUSE : PLAY, 0L);
   }

   public long getDuration() {
      return this.mediaPlaybackState.durationMs();
   }

   private record MediaPlaybackState(
      boolean present,
      String title,
      String artist,
      String app,
      boolean playing,
      long basePositionMs,
      long durationMs,
      boolean seekable,
      boolean canNext,
      boolean canPrevious,
      int volume,
      long receivedAt
   ) {
      private static final MediaSessionManager.MediaPlaybackState EMPTY = new MediaSessionManager.MediaPlaybackState(
         false, "", "", "", false, 0L, 0L, false, false, false, -1, 0L
      );
   }
}
