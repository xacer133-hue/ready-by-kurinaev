package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.ItemModelFixer;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.RankIconProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import net.minecraft.client.resources.server.PackLoadFeedback.FinalResult;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action;
import net.minecraft.server.packs.DownloadQueue.BatchResult;
import net.minecraft.server.packs.DownloadQueue.DownloadRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RWFixer extends Module {
   private static final File file = new File(System.getenv(RWFixer.SYSTEMDRIVE) + "", RWFixer.DIMASIK_RESOURCEPACKS);
   private static final Logger logger = LoggerFactory.getLogger(RWFixer.DIMASIK_RWFIXER);
   private static volatile RWFixer rWFixer;
   private static final byte[] values = new byte[]{80, 75, 3, 4};
   private static final Pattern pattern = Pattern.compile(RWFixer.TEXTURES_S_S, 32);
   private static final Pattern pattern2 = Pattern.compile(RWFixer.S_S);
   private static final String N_SOURCES_N = "{\n  \"sources\": [\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"item/\",\n      \"source\": \"item\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"archangel_set_texture/\",\n      \"source\": \"archangel_set_texture\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"gui/\",\n      \"source\": \"gui\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"custom/\",\n      \"source\": \"custom\"\n    },\n    {\n      \"type\": \"minecraft:paletted_permutations\",\n      \"palette_key\": \"minecraft:trims/color_palettes/trim_palette\",\n      \"permutations\": {\n        \"amethyst\": \"minecraft:trims/color_palettes/amethyst\",\n        \"copper\": \"minecraft:trims/color_palettes/copper\",\n        \"copper_darker\": \"minecraft:trims/color_palettes/copper_darker\",\n        \"diamond\": \"minecraft:trims/color_palettes/diamond\",\n        \"diamond_darker\": \"minecraft:trims/color_palettes/diamond_darker\",\n        \"emerald\": \"minecraft:trims/color_palettes/emerald\",\n        \"gold\": \"minecraft:trims/color_palettes/gold\",\n        \"gold_darker\": \"minecraft:trims/color_palettes/gold_darker\",\n        \"iron\": \"minecraft:trims/color_palettes/iron\",\n        \"iron_darker\": \"minecraft:trims/color_palettes/iron_darker\",\n        \"lapis\": \"minecraft:trims/color_palettes/lapis\",\n        \"netherite\": \"minecraft:trims/color_palettes/netherite\",\n        \"netherite_darker\": \"minecraft:trims/color_palettes/netherite_darker\",\n        \"quartz\": \"minecraft:trims/color_palettes/quartz\",\n        \"redstone\": \"minecraft:trims/color_palettes/redstone\",\n        \"resin\": \"minecraft:trims/color_palettes/resin\"\n      },\n      \"textures\": [\n        \"minecraft:trims/items/helmet_trim\",\n        \"minecraft:trims/items/chestplate_trim\",\n        \"minecraft:trims/items/leggings_trim\",\n        \"minecraft:trims/items/boots_trim\"\n      ]\n    }\n  ]\n}\n";
   private final CheckboxSetting spufStatusa;
   private final CheckboxSetting notifications;
   private final BooleanSetting otkrytPapku;
   private final ExecutorService executorService;
   private final Map<UUID, RWFixer.RewrittenUrl> map;
   private volatile Connection connection;
   private static final String RWFIXER = "RWFixer";
   private static final String TEXT_12 = "Автоматически исправляет ресурспак на ReallyWorld и PlayRW";
   private static final String SPUF_STATUSA = "Спуф статуса";
   private static final String NOTIFICATIONS = "Уведомления";
   private static final String OTKRYT_PAPKU = "Открыть папку";
   private static final int TEXT_22 = 65535;
   private static final String TEXT_32 = ".";
   private static final String REALLYWORLD_ME = "reallyworld.me";
   private static final String REALLYWORLD_ME2 = ".reallyworld.me";
   private static final String REALLYWORLD_RU = "reallyworld.ru";
   private static final String REALLYWORLD_RU2 = ".reallyworld.ru";
   private static final String PLAYRW_RU = "playrw.ru";
   private static final String PLAYRW_RU2 = ".playrw.ru";
   private static final String PLAYRW_ME = "playrw.me";
   private static final String PLAYRW_ME2 = ".playrw.me";
   private static final String RWFIXED_APPLIED_RESOURCE = "RwFixed applied for resource pack {}";
   private static final String RWFIXED_ZAGRUZHEN_I = "RwFixed загружен и применён.";
   private static final String RWFIXED_COULD_NOT = "RwFixed could not be applied for resource pack {}: {}";
   private static final String NE_UDALOS_ZAGRUZIT = "Не удалось загрузить РП. Причина записана в latest.log.";
   private static final String NE_UDALOS_PRIMENIT = "Не удалось применить RwFixed. Причина записана в latest.log.";
   private static final String RWFIXED = "RwFixed";
   private static final String PODGOTAVLIVAYU_RWFIXED_DLYA = "Подготавливаю RwFixed для ресурспака ReallyWorld...";
   private static final String COULD_NOT_UPDATE = "Could not update ReallyWorld rank icons";
   private static final String PACK_MCMETA = "pack.mcmeta";
   private static final String RWFIXED2 = "rwfixed-";
   private static final String WRITING = ".writing";
   private static final String RP_RAW = "rp-raw-";
   private static final String ZIP = ".zip";
   private static final String RP_OUT = "rp-out-";
   private static final String ZIP2 = ".zip";
   private static final String ASSETS = "assets/";
   private static final String MODELS_ITEM = "/models/item/";
   private static final String JSON = ".json";
   private static final String MODELS = "/models/";
   private static final String ITEMS = "/items/";
   private static final String TEXT_42 = "/";
   private static final String PACK_MCMETA2 = "pack.mcmeta";
   private static final String ASSETS2 = "assets/";
   private static final String MODELS2 = "/models/";
   private static final String JSON2 = ".json";
   private static final String PACK_MCMETA3 = "pack.mcmeta";
   private static final String PACK_MCMETA4 = "pack.mcmeta";
   private static final String MODELS3 = "/models/";
   private static final String ITEMS2 = "/items/";
   private static final String ASSETS_MINECRAFT_ATLASES = "assets/minecraft/atlases/items.json";
   private static final String ASSETS_MINECRAFT_ATLASES2 = "assets/minecraft/atlases/items.json";
   private static final String N_SOURCES_N2 = "{\n  \"sources\": [\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"item/\",\n      \"source\": \"item\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"archangel_set_texture/\",\n      \"source\": \"archangel_set_texture\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"gui/\",\n      \"source\": \"gui\"\n    },\n    {\n      \"type\": \"minecraft:directory\",\n      \"prefix\": \"custom/\",\n      \"source\": \"custom\"\n    },\n    {\n      \"type\": \"minecraft:paletted_permutations\",\n      \"palette_key\": \"minecraft:trims/color_palettes/trim_palette\",\n      \"permutations\": {\n        \"amethyst\": \"minecraft:trims/color_palettes/amethyst\",\n        \"copper\": \"minecraft:trims/color_palettes/copper\",\n        \"copper_darker\": \"minecraft:trims/color_palettes/copper_darker\",\n        \"diamond\": \"minecraft:trims/color_palettes/diamond\",\n        \"diamond_darker\": \"minecraft:trims/color_palettes/diamond_darker\",\n        \"emerald\": \"minecraft:trims/color_palettes/emerald\",\n        \"gold\": \"minecraft:trims/color_palettes/gold\",\n        \"gold_darker\": \"minecraft:trims/color_palettes/gold_darker\",\n        \"iron\": \"minecraft:trims/color_palettes/iron\",\n        \"iron_darker\": \"minecraft:trims/color_palettes/iron_darker\",\n        \"lapis\": \"minecraft:trims/color_palettes/lapis\",\n        \"netherite\": \"minecraft:trims/color_palettes/netherite\",\n        \"netherite_darker\": \"minecraft:trims/color_palettes/netherite_darker\",\n        \"quartz\": \"minecraft:trims/color_palettes/quartz\",\n        \"redstone\": \"minecraft:trims/color_palettes/redstone\",\n        \"resin\": \"minecraft:trims/color_palettes/resin\"\n      },\n      \"textures\": [\n        \"minecraft:trims/items/helmet_trim\",\n        \"minecraft:trims/items/chestplate_trim\",\n        \"minecraft:trims/items/leggings_trim\",\n        \"minecraft:trims/items/boots_trim\"\n      ]\n    }\n  ]\n}\n";
   private static final String ASSETS3 = "assets/";
   private static final String JSON3 = ".json";
   private static final String ASSETS4 = "assets/";
   private static final String MODELS4 = "models/";
   private static final String MODELS5 = "models/";
   private static final String ASSETS5 = "assets/";
   private static final String TEXTURES = "/textures/";
   private static final String PNG = ".png";
   private static final String ASSETS6 = "assets/";
   private static final String TEXTURES2 = "textures/";
   private static final String TEXTURES3 = "textures/";
   private static final String TEXT_5 = "/";
   private static final String MINECRAFT = "minecraft";
   private static final String TEXTURES4 = "\"textures\":{";
   private static final String TEXT_6 = "\":\"";
   private static final String TEXT_7 = "/";
   private static final String ASSETS7 = "assets/";
   private static final String SHA_1 = "SHA-1";
   private static final String EXPLORER_EXE = "explorer.exe";
   private static final String FAILED_PREPARE_REALLYWORLD = "Failed to prepare ReallyWorld resource pack {}";
   private static final String RWFIXER2 = "RWFixer";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String DIMASIK_RESOURCEPACKS = "dimasik/resourcepacks";
   private static final String DIMASIK_RWFIXER = "ready by kurinaev/RWFixer";
   private static final String TEXTURES_S_S = "\"textures\"\\s*:\\s*\\{([^}]*)}";
   private static final String S_S = "\"([^\"]+)\"\\s*:\\s*\"([^\"]+)\"";

   private byte[] stripHeader(byte[] var1) {
      int var2 = this.indexOf(var1, values);
      if (var2 <= 0) {
         return var1;
      }

      byte[] var3 = new byte[var1.length - var2];
      System.arraycopy(var1, var2, var3, 0, var3.length);
      return var3;
   }

   private Set<String> collectEntries(File var1) throws Exception {
      HashSet var2 = new HashSet();

      try (ZipFile var3 = new ZipFile(var1)) {
         Enumeration var4 = var3.entries();

         while (var4.hasMoreElements()) {
            String var5 = this.stripAssetsPrefix(this.normalizeEntryName((ZipEntry)var4.nextElement()));
            if (var5.startsWith(ASSETS5) && var5.contains(TEXTURES) && var5.endsWith(PNG)) {
               String var6 = var5.substring(ASSETS6.length());
               int var7 = var6.indexOf(47);
               if (var7 >= 0) {
                  String var8 = var6.substring(0, var7);
                  String var9 = var6.substring(var7 + 1);
                  if (var9.startsWith(TEXTURES2)) {
                     String var10 = var9.substring(TEXTURES3.length(), var9.length() - 4);
                     var2.add(var8 + var10);
                  }
               }
            }
         }
      }

      return var2;
   }

   @Override
   public void disable() {
   }

   private String stripAssetsPrefix(String var1) {
      int var2 = var1.indexOf(ASSETS7);
      return var2 > 0 && var1.charAt(var2 - 1) == '/' ? var1.substring(var2) : var1;
   }

   @Override
   public void enable() {
      if (!this.isEnabled()) {
         super.enable();
      }
   }

   private int indexOf(byte[] var1, byte[] var2) {
      label24:
      for (int var3 = 0; var3 <= var1.length - var2.length; var3++) {
         for (int var4 = 0; var4 < var2.length; var4++) {
            if (var1[var3 + var4] != var2[var4]) {
               continue label24;
            }
         }

         return var3;
      }

      return -1;
   }

   public void handleResult(Connection var1, UUID var2, FinalResult var3) {
      if (this.connection == var1 && this.map.containsKey(var2)) {
         if (var3 == FinalResult.APPLIED) {
            logger.info(RWFIXED_APPLIED_RESOURCE, var2);
            this.notify(RWFIXED_ZAGRUZHEN_I);
         } else if (var3 == FinalResult.DOWNLOAD_FAILED || var3 == FinalResult.ACTIVATION_FAILED) {
            logger.warn(RWFIXED_COULD_NOT, var2, var3);
            this.notify(var3 == FinalResult.DOWNLOAD_FAILED ? NE_UDALOS_ZAGRUZIT : NE_UDALOS_PRIMENIT);
         }
      }
   }

   private String sha1Hex(byte[] var1) throws Exception {
      byte[] var2 = MessageDigest.getInstance(SHA_1).digest(var1);
      return HexFormat.of().formatHex(var2);
   }

   public void handleBatch(Map<UUID, DownloadRequest> var1, Connection var2, BatchResult var3, Consumer<BatchResult> var4, Executor var5) {
      if (var2 != null && this.connection == var2) {
         HashMap var6 = new HashMap();

         for (Entry var8 : var3.downloaded().entrySet()) {
            DownloadRequest var9 = (DownloadRequest)var1.get(var8.getKey());
            RWFixer.RewrittenUrl var10 = this.map.get(var8.getKey());
            if (var9 != null && var10 != null && var10.url().equals(var9.url().toExternalForm())) {
               var6.put((UUID)var8.getKey(), (Path)var8.getValue());
            }
         }

         if (var6.isEmpty()) {
            var4.accept(var3);
         } else {
            this.executorService.execute(() -> {
               HashMap var6x = new HashMap(var3.downloaded());
               HashSet var7 = new HashSet(var3.failed());

               for (Object var9xObj : var6.entrySet()) {
                  Entry var9x = (Entry) var9xObj;
                  if (this.connection != var2) {
                     break;
                  }

                  try {
                     var6x.put((UUID)var9x.getKey(), this.fixFile((Path)var9x.getValue()));
                  } catch (Exception var12) {
                     var6x.remove(var9x.getKey());
                     var7.add((UUID)var9x.getKey());
                     logger.error(FAILED_PREPARE_REALLYWORLD, var9x.getKey(), var12);
                     String var11 = var12.getMessage() != null ? var12.getMessage() : var12.getClass().getSimpleName();
                     this.notify(var11 + "");
                  }
               }

               BatchResult var13 = new BatchResult(var6x, var7);
               var5.execute(() -> var4.accept(this.connection == var2 ? var13 : var3));
            });
         }
      } else {
         var4.accept(var3);
      }
   }

   public static RWFixer getRWFixer() {
      return rWFixer;
   }

   public RWFixer() {
      super(RWFIXER, TEXT_12, Category.MISC);
      this.spufStatusa = new CheckboxSetting(SPUF_STATUSA, true);
      this.notifications = new CheckboxSetting(NOTIFICATIONS, true);
      this.otkrytPapku = new BooleanSetting(OTKRYT_PAPKU).setRunnable(this::openFolder).disable();
      this.executorService = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1 = new Thread(var0, RWFIXER2);
         var1.setDaemon(true);
         return var1;
      });
      this.map = new HashMap<>();
      this.addSettings(this.spufStatusa, this.notifications, this.otkrytPapku);
      rWFixer = this;
   }

   private byte[] rewriteZip(byte[] var1) throws Exception {
      Path var2 = Files.createTempFile(RP_RAW, ZIP);
      Path var3 = Files.createTempFile(RP_OUT, ZIP2);

      try {
         Files.write(var2, var1);
         Set var4 = this.collectEntries(var2.toFile());
         HashSet var5 = new HashSet();
         ArrayList var6 = new ArrayList();

         try (ZipFile var7 = new ZipFile(var2.toFile())) {
            Enumeration var8 = var7.entries();

            while (var8.hasMoreElements()) {
               String var9 = this.normalizeEntryName((ZipEntry)var8.nextElement());
               var5.add(var9);
            }

            for (String var10 : (Iterable<String>) (Iterable) var5) {
               if (this.stripAssetsPrefix(var10).startsWith(ASSETS) && var10.contains(MODELS_ITEM) && var10.endsWith(JSON)) {
                  String var11 = var10.replace(MODELS, ITEMS);
                  if (!var5.contains(var11)) {
                     var6.add(var10);
                  }
               }
            }
         }

         try (
            ZipFile var42 = new ZipFile(var2.toFile());
            ZipOutputStream var43 = new ZipOutputStream(Files.newOutputStream(var3));
         ) {
            var43.setLevel(-1);
            byte[] var45 = new byte[8192];

            for (Enumeration var46 = var42.entries(); var46.hasMoreElements(); var43.closeEntry()) {
               ZipEntry var47 = (ZipEntry)var46.nextElement();
               String var12 = this.normalizeEntryName(var47);
               ZipEntry var13 = new ZipEntry(var12);
               if (var47.getTime() >= 0L) {
                  var13.setTime(var47.getTime());
               }

               var43.putNextEntry(var13);
               if (!var12.endsWith(TEXT_42)) {
                  byte[] var14;
                  try (
                     InputStream var15 = var42.getInputStream(var47);
                     ByteArrayOutputStream var16 = new ByteArrayOutputStream();
                  ) {
                     int var17;
                     while ((var17 = var15.read(var45)) >= 0) {
                        var16.write(var45, 0, var17);
                     }

                     var14 = var16.toByteArray();
                  }

                  if (var12.equals(PACK_MCMETA2)) {
                     var14 = ItemModelFixer.fixModel(var14);
                  } else if (ItemModelFixer.isItemModel(var12)) {
                     var14 = ItemModelFixer.fixModel2(var14);
                  } else if (this.stripAssetsPrefix(var12).startsWith(ASSETS2) && var12.contains(MODELS2) && var12.endsWith(JSON2)) {
                     var14 = this.fixPack(var12, var14, var4);
                  }

                  var43.write(var14);
               }
            }

            if (!var5.contains(PACK_MCMETA3)) {
               var43.putNextEntry(new ZipEntry(PACK_MCMETA4));
               var43.write(ItemModelFixer.buildPack());
               var43.closeEntry();
            }

            for (String var49 : (Iterable<String>) (Iterable) var6) {
               String var50 = var49.replace(MODELS3, ITEMS2);
               String var51 = this.remapPath(var49);
               if (var51 != null) {
                  byte[] var52 = (var51 + "").getBytes(StandardCharsets.UTF_8);
                  var43.putNextEntry(new ZipEntry(var50));
                  var43.write(var52);
                  var43.closeEntry();
               }
            }

            if (!var5.contains(ASSETS_MINECRAFT_ATLASES)) {
               var43.putNextEntry(new ZipEntry(ASSETS_MINECRAFT_ATLASES2));
               var43.write(N_SOURCES_N2.getBytes(StandardCharsets.UTF_8));
               var43.closeEntry();
            }
         }

         return Files.readAllBytes(var3);
      } finally {
         Files.deleteIfExists(var2);
         Files.deleteIfExists(var3);
      }
   }

   public void reset() {
      this.connection = null;
      this.map.clear();
   }

   private Path fixFile(Path var1) throws Exception {
      byte[] var2 = Files.readAllBytes(var1);
      Path var3 = file.toPath().resolve(RWFIXED);
      Files.createDirectories(var3);
      Path var4 = var3.resolve(ItemModelFixer.identity(this.sha1Hex(var2)));
      if (Files.isRegularFile(var4) && this.isPatchedPack(var4)) {
         return var4;
      }

      this.notify(PODGOTAVLIVAYU_RWFIXED_DLYA);
      this.writeAtomically(var4, this.rewriteZip(this.stripHeader(var2)));

      try {
         RankIconProvider.extractIcons(var4);
      } catch (Exception var6) {
         logger.warn(COULD_NOT_UPDATE, var6);
      }

      return var4;
   }

   public static boolean isValidUrl(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            URI var1 = URI.create(var0.strip() + "");
            if (var1.getUserInfo() == null && var1.getQuery() == null && var1.getFragment() == null && var1.getRawPath().isEmpty() && var1.getPort() <= TEXT_22
               )
             {
               String var2 = var1.getHost();
               if (var2 == null) {
                  return false;
               }

               var2 = var2.toLowerCase(Locale.ROOT);
               if (var2.endsWith(TEXT_32)) {
                  var2 = var2.substring(0, var2.length() - 1);
               }

               return var2.equals(REALLYWORLD_ME)
                  || var2.endsWith(REALLYWORLD_ME2)
                  || var2.equals(REALLYWORLD_RU)
                  || var2.endsWith(REALLYWORLD_RU2)
                  || var2.equals(PLAYRW_RU)
                  || var2.endsWith(PLAYRW_RU2)
                  || var2.equals(PLAYRW_ME)
                  || var2.endsWith(PLAYRW_ME2);
            } else {
               return false;
            }
         } catch (IllegalArgumentException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private byte[] fixPack(String var1, byte[] var2, Set<String> var3) {
      String[] var4 = this.stripAssetsPrefix(var1).split(TEXT_5);
      if (var4.length < 3) {
         return var2;
      }

      String var5 = var4[1];
      if (MINECRAFT.equals(var5)) {
         return var2;
      }

      String var6 = new String(var2, StandardCharsets.UTF_8);
      Matcher var7 = pattern.matcher(var6);
      StringBuilder var8 = new StringBuilder();
      int var9 = 0;
      boolean var10 = false;

      while (var7.find()) {
         var8.append(var6, var9, var7.start());
         String var11 = var7.group(1);
         String var12 = this.rewritePaths(var11, var5, var3);
         if (!var12.equals(var11)) {
            var10 = true;
         }

         var8.append(TEXTURES4).append(var12).append('}');
         var9 = var7.end();
      }

      if (!var10) {
         return var2;
      }

      var8.append(var6.substring(var9));
      return var8.toString().getBytes(StandardCharsets.UTF_8);
   }

   public Connection getConnection() {
      return this.connection;
   }

   private void notify(String var1) {
      if (this.notifications.getValue()) {
         mc.execute(() -> {
            if (mc.player != null && mc.getCurrentServer() != null && isValidUrl(mc.getCurrentServer().ip)) {
               ChatUtil.sendChatMessage(var1 + "");
            }
         });
      }
   }

   private String fixId(String var1, String var2, Set<String> var3) {
      if (var1.isEmpty() || var1.charAt(0) == '#' || var1.indexOf(58) >= 0) {
         return var1;
      } else if (var3.contains(var2 + var1)) {
         return var1;
      } else {
         return var3.contains(var1 + "") ? var1 + "" : var1;
      }
   }

   private String remapPath(String var1) {
      var1 = this.stripAssetsPrefix(var1);
      if (var1.startsWith(ASSETS3) && var1.endsWith(JSON3)) {
         String var2 = var1.substring(ASSETS4.length(), var1.length() - 5);
         int var3 = var2.indexOf(47);
         if (var3 < 0) {
            return null;
         }

         String var4 = var2.substring(0, var3);
         String var5 = var2.substring(var3 + 1);
         return !var5.startsWith(MODELS4) ? null : var4 + var5.substring(MODELS5.length());
      } else {
         return null;
      }
   }

   private void writeAtomically(Path var1, byte[] var2) throws Exception {
      Path var3 = Files.createTempFile(var1.getParent(), RWFIXED2, WRITING);

      try {
         Files.write(var3, var2);

         try {
            Files.move(var3, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(var3, var1, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var3);
      }
   }

   private void openFolder() {
      try {
         if (!file.exists()) {
            file.mkdirs();
         }

         new ProcessBuilder(EXPLORER_EXE, file.getAbsolutePath()).start();
      } catch (Exception var3) {
         String var2 = var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName();
         ChatUtil.sendChatMessage(var2 + "");
         ChatUtil.sendChatMessage(file.getAbsolutePath() + "");
      }
   }

   private String normalizeEntryName(ZipEntry var1) {
      String var2 = var1.getName().replace('\\', '/');
      if (var1.getSize() > 0L) {
         while (var2.endsWith(TEXT_7)) {
            var2 = var2.substring(0, var2.length() - 1);
         }
      }

      return var2;
   }

   public boolean isSpoofed(Connection var1, UUID var2) {
      if (this.connection != var1) {
         return false;
      }

      RWFixer.RewrittenUrl var3 = this.map.get(var2);
      return var3 != null && var3.spoofed();
   }

   private String rewritePaths(String var1, String var2, Set<String> var3) {
      Matcher var4 = pattern2.matcher(var1);
      StringBuilder var5 = new StringBuilder();

      int var6;
      for (var6 = 0; var4.find(); var6 = var4.end()) {
         var5.append(var1, var6, var4.start());
         String var7 = var4.group(1);
         String var8 = var4.group(2);
         String var9 = this.fixId(var8, var2, var3);
         var5.append('"').append(var7).append(TEXT_6).append(var9).append('"');
      }

      var5.append(var1.substring(var6));
      return var5.toString();
   }

   private boolean isPatchedPack(Path var1) {
      try (ZipFile var2 = new ZipFile(var1.toFile())) {
         ZipEntry var3 = var2.getEntry(PACK_MCMETA);
         if (var3 == null) {
            return false;
         }

         try (InputStream var4 = var2.getInputStream(var3)) {
            return ItemModelFixer.needsFix(var4.readAllBytes());
         }
      } catch (Exception var11) {
         return false;
      }
   }

   public void handleUrl(Connection var1, String var2, UUID var3, String var4) {
      if (isValidUrl(var2)) {
         if (this.connection != var1) {
            this.reset();
            this.connection = var1;
         }

         boolean var5 = this.spufStatusa.getValue();
         this.map.put(var3, new RWFixer.RewrittenUrl(var4, var5));
         if (var5) {
            var1.send(new ServerboundResourcePackPacket(var3, Action.ACCEPTED));
            var1.send(new ServerboundResourcePackPacket(var3, Action.SUCCESSFULLY_LOADED));
         }
      }
   }

   private record RewrittenUrl(String url, boolean spoofed) {
   }
}
