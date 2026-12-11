package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.Aura;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;

public final class DatasetRecorder implements MinecraftAccess {
   private static final int TEXT_2 = 100;
   private static final float TEXT_3 = 7.0F;
   private static final double TEXT_4 = 0.82;
   private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(DatasetRecorder.YYYYMMDD_HHMMSS_SSS, Locale.ROOT);
   private static final String[] texts = new String[]{
      DatasetRecorder.SCHEMA_VERSION,
      DatasetRecorder.SESSION_ID,
      DatasetRecorder.WORLD_EPOCH,
      DatasetRecorder.SEGMENT_ID,
      DatasetRecorder.SAMPLE_INDEX,
      DatasetRecorder.SEGMENT_SAMPLE,
      DatasetRecorder.SAMPLE_TIME_NS,
      DatasetRecorder.TARGET_UUID
   };
   private static final String[] texts2 = new String[]{DatasetRecorder.PLAYER_YAW, DatasetRecorder.PLAYER_PITCH};
   private static final String[] texts3 = concatArrays(texts, texts2, AimFeatureSchema.texts);
   private final RateLimiter rateLimiter = new RateLimiter();
   private final AimSampleCollector aimSampleCollector = new AimSampleCollector();
   private Path path;
   private Path path2;
   private Path path3;
   private UUID uUID;
   private UUID uUID2;
   private BufferedWriter bufferedWriter;
   private AbstractClientPlayer abstractClientPlayer;
   private ClientLevel level;
   private long time;
   private long time2;
   private long time3;
   private long time4;
   private long time5;
   private long time6;
   private long time7;
   private static final String GRU_DATASETS_V3 = "gru-datasets-v3-60hz";
   private static final String TEXT_5 = ",";
   private static final String DATASET_60_HZ = "Dataset 60 Hz started";
   private static final String COMPLETED = "completed";
   private static final String FINALIZE_FAILED = "finalize_failed";
   private static final float TEXT_6 = 7.0F;
   private static final long TEXT_7 = 3L;
   private static final long TEXT_8 = 100L;
   private static final String SCHEMAVERSION = "schemaVersion";
   private static final String SESSIONID = "sessionId";
   private static final String CREATEDATUTC = "createdAtUtc";
   private static final String STATUS = "status";
   private static final String RECORDING = "recording";
   private static final String MINECRAFTVERSION = "minecraftVersion";
   private static final String TEXT_9 = "26.2";
   private static final String MAPPINGS = "mappings";
   private static final String OFFICIAL = "official";
   private static final String SAMPLERATEHZ = "sampleRateHz";
   private static final String SAMPLEINTERVALNANOS = "sampleIntervalNanos";
   private static final long TEXT_10 = 16666666L;
   private static final String SEQUENCELENGTH = "sequenceLength";
   private static final String HORIZON = "horizon";
   private static final String FEATURECOUNT = "featureCount";
   private static final String FEATURESCHEMASHA256 = "featureSchemaSha256";
   private static final String TEXT_11 = "6db7f03c9fc49d2646ba07998b7de71785de353143059a7dd937552c0d3a9752";
   private static final String TARGETHEIGHTRATIO = "targetHeightRatio";
   private static final double TEXT_12 = 0.82;
   private static final String VELOCITYUNIT = "velocityUnit";
   private static final String UNITS_PER_SECOND = "units per second";
   private static final String ANGULARVELOCITYUNIT = "angularVelocityUnit";
   private static final String DEGREES_PER_SECOND = "degrees per second";
   private static final String COLUMNS = "columns";
   private static final String TEXT_13 = ",";
   private static final String STATUS2 = "status";
   private static final String CLOSEDATUTC = "closedAtUtc";
   private static final String RECORDEDROWS = "recordedRows";
   private static final String LASTSEGMENTID = "lastSegmentId";
   private static final String WORLDEPOCHSSEEN = "worldEpochsSeen";
   private static final String GRU_DATASET_COLLECTOR = "GRU Dataset Collector 60 Hz";
   private static final String YYYYMMDD_HHMMSS_SSS = "yyyyMMdd_HHmmss_SSS";
   private static final String SCHEMA_VERSION = "schema_version";
   private static final String SESSION_ID = "session_id";
   private static final String WORLD_EPOCH = "world_epoch";
   private static final String SEGMENT_ID = "segment_id";
   private static final String SAMPLE_INDEX = "sample_index";
   private static final String SEGMENT_SAMPLE = "segment_sample";
   private static final String SAMPLE_TIME_NS = "sample_time_ns";
   private static final String TARGET_UUID = "target_uuid";
   private static final String PLAYER_YAW = "player_yaw";
   private static final String PLAYER_PITCH = "player_pitch";

   public void openWriter() {
      if (this.bufferedWriter == null) {
         UUID var1 = UUID.randomUUID();
         String var2 = dateTimeFormatter.format(LocalDateTime.now()) + var1.toString().substring(0, 8);
         Path var3 = mc.gameDirectory.toPath().resolve(GRU_DATASETS_V3);
         Path var4 = var3.resolve(var2 + "");
         Path var5 = var3.resolve(var2 + "");
         Path var6 = var3.resolve(var2 + "");

         try {
            Files.createDirectories(var3);
            this.bufferedWriter = Files.newBufferedWriter(var4, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            this.bufferedWriter.write(String.join(TEXT_5, texts3));
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
            this.path = var4;
            this.path2 = var5;
            this.path3 = var6;
            this.uUID = var1;
            this.time = System.nanoTime();
            this.level = mc.level;
            this.time2 = this.level == null ? 0L : 1L;
            this.time3 = this.time4 = this.time5 = this.time6 = this.time7 = 0L;
            this.abstractClientPlayer = null;
            this.rateLimiter.reset();
            this.reset();
            this.writeMetadata();
            ChatUtil.sendChatMessage(DATASET_60_HZ);
         } catch (IOException var8) {
            close(this.bufferedWriter);
            this.bufferedWriter = null;
            System.err.println(var8.getMessage() + "");
         }
      }
   }

   private void saveProperties(Properties var1, boolean var2) {
      StandardOpenOption[] var3 = var2
         ? new StandardOpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE}
         : new StandardOpenOption[]{StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE};

      try (BufferedWriter var4 = Files.newBufferedWriter(this.path3, StandardCharsets.UTF_8, var3)) {
         var1.store(var4, GRU_DATASET_COLLECTOR);
      } catch (IOException var9) {
         System.err.println(var9.getMessage());
      }
   }

   private void startSession(UUID var1) {
      this.time3++;
      this.time4 = 0L;
      this.uUID2 = var1;
      this.aimSampleCollector.reset13();
   }

   private boolean canRecord() {
      return mc.level != null
         && mc.player != null
         && mc.player.isAlive()
         && mc.gui.screen() == null
         && mc.isWindowActive()
         && mc.mouseHandler.isMouseGrabbed();
   }

   private void record() {
      Aura var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
      this.abstractClientPlayer = TargetSelector.selectTarget(this.abstractClientPlayer, TEXT_6, true, true, false, false, var1.getTypeSortirovki()) instanceof AbstractClientPlayer var3
         ? var3
         : null;
   }

   private static String[] concatArrays(String[]... var0) {
      int var1 = 0;

      for (String[] var5 : var0) {
         var1 += var5.length;
      }

      String[] var8 = new String[var1];
      int var9 = 0;

      for (String[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   public boolean isRecording() {
      return this.bufferedWriter != null;
   }

   public void record(float var1) {
      if (this.bufferedWriter != null) {
         long var2 = System.nanoTime();
         if (!this.rateLimiter.check(var2, 55)) {
            this.reset();
         } else {
            this.update(var1, var2);
         }
      }
   }

   private void recordRow(AimSampleCollector.AimSampleInput var1, long var2, UUID var4) throws IOException {
      DatasetRecorder.CsvRow var5 = new DatasetRecorder.CsvRow();
      var5.addTimestamp(TEXT_7);
      var5.addLine(this.uUID.toString());
      var5.addTimestamp(this.time2);
      var5.addTimestamp(this.time3);
      var5.addTimestamp(this.time5);
      var5.addTimestamp(this.time4);
      var5.addTimestamp(var2);
      var5.addLine(var4.toString());
      var5.addValue(var1.playerYaw());
      var5.addValue(var1.playerPitch());

      for (float var9 : var1.features()) {
         var5.addValue(var9);
      }

      if (var5.getSize() != texts3.length) {
         throw new IllegalStateException("" + var5.getSize() + texts3.length);
      }

      this.bufferedWriter.write(var5.getDataset());
      this.bufferedWriter.newLine();
      this.time6++;
      if (++this.time7 >= TEXT_8) {
         this.bufferedWriter.flush();
         this.time7 = 0L;
      }
   }

   private void loadProperties(String var1) {
      if (this.path3 != null) {
         Properties var2 = new Properties();
         if (Files.isRegularFile(this.path3)) {
            try (BufferedReader var3 = Files.newBufferedReader(this.path3, StandardCharsets.UTF_8)) {
               var2.load(var3);
            } catch (IOException var8) {
               System.err.println(var8.getMessage());
            }
         }

         var2.setProperty(STATUS2, var1);
         var2.setProperty(CLOSEDATUTC, Instant.now().toString());
         var2.setProperty(RECORDEDROWS, Long.toString(this.time6));
         var2.setProperty(LASTSEGMENTID, Long.toString(this.time3));
         var2.setProperty(WORLDEPOCHSSEEN, Long.toString(this.time2));
         this.saveProperties(var2, true);
      }
   }

   private void update(float var1, long var2) {
      if (mc.level != this.level) {
         this.level = mc.level;
         if (this.level != null) {
            this.time2++;
         }

         this.abstractClientPlayer = null;
         this.reset();
      }

      if (!this.canRecord()) {
         this.reset();
      } else {
         this.record();
         if (this.abstractClientPlayer != null && this.abstractClientPlayer.isAlive() && !this.abstractClientPlayer.isRemoved() && !this.abstractClientPlayer.isSpectator()) {
            UUID var4 = this.abstractClientPlayer.getUUID();
            boolean var5 = !var4.equals(this.uUID2);
            if (var5) {
               this.startSession(var4);
            }

            AimSampleCollector.AimSampleInput var6 = this.aimSampleCollector.createSample(mc.player, this.abstractClientPlayer, var1, var2);
            if (var6.resetHistory()) {
               if (!var5) {
                  this.time3++;
                  this.time4 = 0L;
               }

               if (var6.features() == null) {
                  return;
               }
            }

            if (var6.features() != null) {
               try {
                  this.recordRow(var6, var2 - this.time, var4);
                  this.time5++;
                  this.time4++;
               } catch (IOException | RuntimeException var8) {
                  System.err.println(var8.getMessage() + "");
                  this.reset();
               }
            }
         } else {
            this.reset();
         }
      }
   }

   public void finish() {
      if (this.bufferedWriter != null) {
         this.reset();

         try {
            this.bufferedWriter.flush();
            this.bufferedWriter.close();
            this.bufferedWriter = null;
            this.loadProperties(COMPLETED);
            moveFile(this.path, this.path2);
            ChatUtil.sendChatMessage("" + this.time6 + this.time3);
         } catch (IOException var5) {
            close(this.bufferedWriter);
            this.bufferedWriter = null;
            this.loadProperties(FINALIZE_FAILED);
            System.err.println(var5.getMessage() + "");
         } finally {
            this.path = this.path2 = this.path3 = null;
            this.uUID = null;
            this.abstractClientPlayer = null;
            this.rateLimiter.reset();
         }
      }
   }

   private static void close(BufferedWriter var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var2) {
         }
      }
   }

   private void reset() {
      this.uUID2 = null;
      this.time4 = 0L;
      this.aimSampleCollector.reset13();
   }

   private static void moveFile(Path var0, Path var1) throws IOException {
      try {
         Files.move(var0, var1, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var3) {
         Files.move(var0, var1);
      }
   }

   private void writeMetadata() {
      Properties var1 = new Properties();
      var1.setProperty(SCHEMAVERSION, Integer.toString(3));
      var1.setProperty(SESSIONID, this.uUID.toString());
      var1.setProperty(CREATEDATUTC, Instant.now().toString());
      var1.setProperty(STATUS, RECORDING);
      var1.setProperty(MINECRAFTVERSION, TEXT_9);
      var1.setProperty(MAPPINGS, OFFICIAL);
      var1.setProperty(SAMPLERATEHZ, Integer.toString(60));
      var1.setProperty(SAMPLEINTERVALNANOS, Long.toString(TEXT_10));
      var1.setProperty(SEQUENCELENGTH, Integer.toString(60));
      var1.setProperty(HORIZON, Integer.toString(15));
      var1.setProperty(FEATURECOUNT, Integer.toString(AimFeatureSchema.count));
      var1.setProperty(FEATURESCHEMASHA256, TEXT_11);
      var1.setProperty(TARGETHEIGHTRATIO, Double.toString(TEXT_12));
      var1.setProperty(VELOCITYUNIT, UNITS_PER_SECOND);
      var1.setProperty(ANGULARVELOCITYUNIT, DEGREES_PER_SECOND);
      var1.setProperty(COLUMNS, String.join(TEXT_13, texts3));
      this.saveProperties(var1, false);
   }

   private static final class CsvRow {
      public final List<String> textList = new ArrayList<>(DatasetRecorder.texts3.length);
      public static final String NON_FINITE_CSV = "Non-finite CSV value";
      public static final String TEXT_1 = ",";

      public void addValue(double var1) {
         if (!Double.isFinite(var1)) {
            throw new IllegalArgumentException(NON_FINITE_CSV);
         }

         this.textList.add(Double.toString(var1));
      }

      public String getDataset() {
         return String.join(TEXT_1, this.textList);
      }

      public int getSize() {
         return this.textList.size();
      }

      public void addLine(String var1) {
         this.textList.add(var1);
      }

      public CsvRow() {
      }

      public void addTimestamp(long var1) {
         this.textList.add(Long.toString(var1));
      }
   }
}
