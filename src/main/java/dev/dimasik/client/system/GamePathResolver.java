package dev.dimasik.client.system;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.Minecraft;

public final class GamePathResolver {
   private static final String SK3DGUARDNEW = "Sk3dGuardNew";
   private static final String DIMAS = "Dimas";
   private static final String RESOURCEPACKS = "resourcepacks";
   private static final String MODS = "mods";
   private final List<GamePathResolver.GamePathPair> gamePathPairList = new ArrayList<>();
   private final List<GamePathResolver.GameDirectoryEntry> gameDirectoryEntryList = new ArrayList<>();
   private Path path;
   private Path path2;
   private boolean enabled;
   private static final String DIMAS2 = "Dimas";
   private static final String RESOURCEPACKS2 = "resourcepacks";
   private static final String APPDATA = "APPDATA";
   private static final String MINECRAFT = ".minecraft";
   private static final String MINECRAFT2 = "Minecraft";
   private static final String WINEPREFIX = "WINEPREFIX";
   private static final String STEAM_COMPAT_DATA = "STEAM_COMPAT_DATA_PATH";
   private static final String PFX = "pfx";
   private static final String USER_HOME = "user.home";
   private static final String MINECRAFT3 = ".minecraft";
   private static final String WINE = ".wine";
   private static final String MINECRAFT4 = ".minecraft";
   private static final String MINECRAFT5 = ".minecraft";
   private static final String DRIVE_C = "drive_c";
   private static final String USERS = "users";
   private static final String STEAMUSER = "steamuser";
   private static final String APPDATA2 = "AppData";
   private static final String ROAMING = "Roaming";
   private static final String MINECRAFT6 = ".minecraft";
   private static final String USER_NAME = "user.name";
   private static final String APPDATA3 = "AppData";
   private static final String ROAMING2 = "Roaming";
   private static final String MINECRAFT7 = ".minecraft";
   private static final String APPDATA4 = "AppData";
   private static final String ROAMING3 = "Roaming";
   private static final String MINECRAFT8 = ".minecraft";
   private static final String SK3DGUARDNEW2 = "Sk3dGuardNew";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String WINEPREFIX2 = "WINEPREFIX";
   private static final String DRIVE_C2 = "drive_c";
   private static final String STEAM_COMPAT_DATA2 = "STEAM_COMPAT_DATA_PATH";
   private static final String PFX2 = "pfx";
   private static final String DRIVE_C3 = "drive_c";
   private static final String USER_HOME2 = "user.home";
   private static final String WINE2 = ".wine";
   private static final String DRIVE_C4 = "drive_c";
   private static final String TEXT_1 = "/";
   private static final String STEAM_STEAM_STEAMAPPS = ".steam/steam/steamapps/compatdata";
   private static final String LOCAL_SHARE_STEAM = ".local/share/Steam/steamapps/compatdata";
   private static final String PFX3 = "pfx";
   private static final String DRIVE_C5 = "drive_c";
   private static final String RESOURCEPACKS3 = "resourcepacks";
   private static final String MODS2 = "mods";
   private static final String JAR = ".jar";
   private static final String ZIP = ".zip";
   private static final String PACK_MCMETA = "pack.mcmeta";
   private static final String FABRIC_MOD_JSON = "fabric.mod.json";
   private static final String QUILT_MOD_JSON = "quilt.mod.json";
   private static final String META_INF = "META-INF";
   private static final String MODS_TOML = "mods.toml";
   private static final String META_INF2 = "META-INF";
   private static final String NEOFORGE_MODS_TOML = "neoforge.mods.toml";
   private static final String FABRIC_MOD_JSON2 = "fabric.mod.json";
   private static final String QUILT_MOD_JSON2 = "quilt.mod.json";
   private static final String META_INF_MODS = "META-INF/mods.toml";
   private static final String META_INF_NEOFORGE = "META-INF/neoforge.mods.toml";
   private static final String PACK_MCMETA2 = "pack.mcmeta";
   private static final String TEXT_2 = ".";
   private static final String WINEPREFIX3 = "WINEPREFIX";
   private static final String STEAM_COMPAT_DATA3 = "STEAM_COMPAT_DATA_PATH";
   private static final String OS_NAME = "os.name";
   private static final String WIN = "win";
   private static final String RUN = "run";
   private static final String IDEAPROJECTS = "/ideaprojects/";
   private static final String PROJECTS = "/projects/";
   private static final String SRC = "/src/";
   private static final String BUILD_GRADLE = "build.gradle";
   private static final String SETTINGS_GRADLE = "settings.gradle";
   private static final String RESOURCEPACKS4 = "resourcepacks";
   private static final String MODS3 = "mods";

   private static boolean isInside(Path var0, Path var1) {
      Path var2 = normalizePath(var0);
      Path var3 = normalizePath(var1);
      return var2 != null && var3 != null && var2.startsWith(var3);
   }

   private static boolean isWine() {
      return !isWindows() ? true : hasEnvVar(WINEPREFIX3) || hasEnvVar(STEAM_COMPAT_DATA3);
   }

   private static boolean isModJar(Path var0) {
      return hasEntries(var0, FABRIC_MOD_JSON2, QUILT_MOD_JSON2, META_INF_MODS, META_INF_NEOFORGE);
   }

   private static boolean hasEntries(Path var0, String... var1) {
      try (ZipFile var2 = new ZipFile(var0.toFile())) {
         for (String var6 : var1) {
            ZipEntry var7 = var2.getEntry(var6);
            if (var7 != null) {
               return true;
            }
         }
      } catch (IOException var11) {
      }

      return false;
   }

   public synchronized void findPaths() {
      this.refresh(() -> false);
   }

   private static Path resolveGamePath(Path var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null && var1.gameDirectory != null) {
         Path var2 = normalizePath(var1.gameDirectory.toPath());
         if (!isInside(var2, var0) && !isRunDirectory(var2)) {
            return var2;
         }
      }

      LinkedHashSet var9 = new LinkedHashSet();
      String var3 = System.getenv(APPDATA);
      if (var3 != null && !var3.isBlank()) {
         var9.add(Path.of(var3).resolve(MINECRAFT));
         var9.add(Path.of(var3).resolve(MINECRAFT2));
      }

      collectPaths(var9, System.getenv(WINEPREFIX));
      String var4 = System.getenv(STEAM_COMPAT_DATA);
      if (var4 != null && !var4.isBlank()) {
         collectPaths(var9, Path.of(var4).resolve(PFX).toString());
      }

      String var5 = System.getProperty(USER_HOME);
      if (var5 != null && !var5.isBlank()) {
         Path var6 = Path.of(var5);
         var9.add(var6.resolve(MINECRAFT3));
         collectPaths(var9, var6.resolve(WINE).toString());
      }

      for (Path var7 : (Iterable<Path>) (Iterable) var9) {
         Path var8 = normalizePath(var7);
         if (var8 != null && !isInside(var8, var0) && Files.isDirectory(var8)) {
            return var8;
         }
      }

      if (var3 != null && !var3.isBlank()) {
         Path var11 = normalizePath(Path.of(var3).resolve(MINECRAFT4));
         if (!isInside(var11, var0)) {
            return var11;
         }
      }

      if (var5 != null && !var5.isBlank()) {
         Path var12 = normalizePath(Path.of(var5).resolve(MINECRAFT5));
         if (!isInside(var12, var0)) {
            return var12;
         }
      }

      return null;
   }

   public static Path getResourcePacksDir() {
      Path var0 = getGuardPath();
      Path var1 = resolveGamePath(var0);
      if (var1 == null) {
         return null;
      }

      Path var2 = var1.resolve(RESOURCEPACKS2);

      try {
         Files.createDirectories(var2);
      } catch (IOException var4) {
      }

      return var2;
   }

   private void ensureDirectories(Path var1, Path var2, BooleanSupplier var3) {
      if (!var3.getAsBoolean()) {
         Path var4 = var2.resolve(RESOURCEPACKS3);
         Path var5 = var2.resolve(MODS2);

         try {
            Files.createDirectories(var4);
            Files.createDirectories(var5);
         } catch (IOException var15) {
            return;
         }

         HashSet var6 = new HashSet();

         try (Stream<Path> var7 = Files.walk(var1)) {
            var7.takeWhile(var1x -> !var3.getAsBoolean()).filter(var0 -> Files.isDirectory(var0)).forEach(var5x -> {
               Path var6x = var5x.getFileName();
               if (var6x != null && !var5x.equals(var1)) {
                  String var7x = var6x.toString().toLowerCase(Locale.ROOT);
                  Path var8x;
                  if (RESOURCEPACKS4.equals(var7x)) {
                     var8x = var4;
                  } else {
                     if (!MODS3.equals(var7x)) {
                        return;
                     }

                     var8x = var5;
                  }

                  var6.add(normalizePath(var5x));
                  copyDirectory(var5x, var8x, var3);
               }
            });
         } catch (IOException var19) {
         }

         List var20;
         try (Stream var8 = Files.walk(var1)) {
            var20 = var8.takeWhile(var1x -> !var3.getAsBoolean())
               .filter(var1x -> !var1x.equals(var1))
               .sorted(Comparator.comparingInt(Path::getNameCount))
               .toList();
         } catch (IOException var17) {
            return;
         }

         HashSet var21 = new HashSet();

         for (Path var10 : (Iterable<Path>) (Iterable) var20) {
            if (var3.getAsBoolean()) {
               return;
            }

            Path var11 = normalizePath(var10);
            if (var11 != null && !isInsideAny(var11, var6) && !isInsideAny(var11, var21)) {
               if (Files.isDirectory(var10)) {
                  if (isModFile(var10)) {
                     copyDirectory(var10, var4.resolve(var10.getFileName()));
                     var21.add(var11);
                  } else if (isModFile2(var10)) {
                     copyDirectory(var10, var5.resolve(var10.getFileName()));
                     var21.add(var11);
                  }
               } else if (Files.isRegularFile(var10)) {
                  String var12 = var10.getFileName().toString().toLowerCase(Locale.ROOT);
                  if (var12.endsWith(JAR) && isModJar(var10)) {
                     copyDirectory(var10, var5.resolve(var10.getFileName()));
                  } else if (var12.endsWith(ZIP) && isPackArchive(var10)) {
                     copyDirectory(var10, var4.resolve(var10.getFileName()));
                  }
               }
            }
         }
      }
   }

   private static void copyDirectory(Path var0, Path var1, BooleanSupplier var2) {
      try (DirectoryStream var3 = Files.newDirectoryStream(var0)) {
         for (Path var5 : (Iterable<Path>) (Iterable) var3) {
            if (var2.getAsBoolean()) {
               return;
            }

            copyDirectory(var5, var1.resolve(var5.getFileName()));
         }
      } catch (IOException var8) {
      }
   }

   private static boolean isPackArchive(Path var0) {
      return hasEntries(var0, PACK_MCMETA2);
   }

   private static boolean hasEnvVar(String var0) {
      String var1 = System.getenv(var0);
      return var1 != null && !var1.isBlank();
   }

   private static boolean isRunDirectory(Path var0) {
      Path var1 = normalizePath(var0);
      if (var1 == null) {
         return false;
      } else {
         Path var2 = var1.getFileName();
         if (var2 != null && RUN.equalsIgnoreCase(var2.toString())) {
            String var3 = var1.toString().replace('\\', '/').toLowerCase(Locale.ROOT);
            return var3.contains(IDEAPROJECTS)
               || var3.contains(PROJECTS)
               || var3.contains(SRC)
               || Files.exists(var1.getParent() == null ? var1 : var1.getParent().resolve(BUILD_GRADLE))
               || Files.exists(var1.getParent() == null ? var1 : var1.getParent().resolve(SETTINGS_GRADLE));
         } else {
            return false;
         }
      }
   }

   private static boolean isModFile(Path var0) {
      return Files.isRegularFile(var0.resolve(PACK_MCMETA));
   }

   public synchronized void reset() {
      if (!this.enabled && this.gamePathPairList.isEmpty() && this.gameDirectoryEntryList.isEmpty()) {
         this.path = null;
         this.path2 = null;
      } else {
         this.cleanPairs();
         this.removeMissingEntries();
         this.enabled = false;
         this.path = null;
         this.path2 = null;
      }
   }

   private static boolean isModFile2(Path var0) {
      return Files.isRegularFile(var0.resolve(FABRIC_MOD_JSON))
         || Files.isRegularFile(var0.resolve(QUILT_MOD_JSON))
         || Files.isRegularFile(var0.resolve(META_INF).resolve(MODS_TOML))
         || Files.isRegularFile(var0.resolve(META_INF2).resolve(NEOFORGE_MODS_TOML));
   }

   private void removeMissingEntries() {
      Iterator var1 = this.gameDirectoryEntryList.iterator();

      while (var1.hasNext()) {
         GamePathResolver.GameDirectoryEntry var2 = (GamePathResolver.GameDirectoryEntry)var1.next();
         if (!Files.exists(var2.path(), LinkOption.NOFOLLOW_LINKS)) {
            var1.remove();
         } else {
            DosFileAttributeView var3 = Files.getFileAttributeView(var2.path(), DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
            if (var3 == null) {
               throw new IllegalStateException(var2.path() + "");
            }

            try {
               var3.setHidden(var2.hidden());
               var3.setSystem(var2.system());
               var1.remove();
            } catch (IOException var5) {
               throw new UncheckedIOException(var2.path() + "", var5);
            }
         }
      }
   }

   private void cleanPairs() {
      for (int var1 = this.gamePathPairList.size() - 1; var1 >= 0; var1--) {
         GamePathResolver.GamePathPair var2 = this.gamePathPairList.get(var1);
         if (!Files.exists(var2.hidden(), LinkOption.NOFOLLOW_LINKS)) {
            this.gamePathPairList.remove(var1);
         } else {
            try {
               if (Files.exists(var2.original(), LinkOption.NOFOLLOW_LINKS)) {
                  throw new IOException(var2.original() + "");
               }

               Files.move(var2.hidden(), var2.original());
               this.gamePathPairList.remove(var1);
            } catch (IOException var4) {
               throw new UncheckedIOException(var2.original() + "", var4);
            }
         }
      }
   }

   private static void scanLibraries(Set<Path> var0, Path var1, String var2) {
      for (Path var5 : List.of(var1.resolve(STEAM_STEAM_STEAMAPPS), var1.resolve(LOCAL_SHARE_STEAM))) {
         if (Files.isDirectory(var5)) {
            try (DirectoryStream var6 = Files.newDirectoryStream(var5)) {
               for (Path var8 : (Iterable<Path>) (Iterable) var6) {
                  Path var9 = var8.resolve(PFX3).resolve(DRIVE_C5).resolve(var2);
                  if (Files.isDirectory(var9)) {
                     var0.add(var9);
                  }
               }
            } catch (IOException var12) {
            }
         }
      }
   }

   private static Path normalizePath(Path var0) {
      return var0 == null ? null : var0.toAbsolutePath().normalize();
   }

   private static void collectPaths(Set<Path> var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         Path var2 = Path.of(var1).resolve(DRIVE_C).resolve(USERS);
         var0.add(var2.resolve(STEAMUSER).resolve(APPDATA2).resolve(ROAMING).resolve(MINECRAFT6));
         String var3 = System.getProperty(USER_NAME);
         if (var3 != null && !var3.isBlank()) {
            var0.add(var2.resolve(var3).resolve(APPDATA3).resolve(ROAMING2).resolve(MINECRAFT7));
         }

         if (Files.isDirectory(var2)) {
            try (DirectoryStream var4 = Files.newDirectoryStream(var2)) {
               for (Path var6 : (Iterable<Path>) (Iterable) var4) {
                  if (Files.isDirectory(var6)) {
                     var0.add(var6.resolve(APPDATA4).resolve(ROAMING3).resolve(MINECRAFT8));
                  }
               }
            } catch (IOException var9) {
            }
         }
      }
   }

   private static Path getGuardPath() {
      return resolveGamePath(SK3DGUARDNEW2);
   }

   private static Path resolveGamePath(String var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null && var1.gameDirectory != null) {
         for (Path var2 = normalizePath(var1.gameDirectory.toPath()); var2 != null; var2 = var2.getParent()) {
            Path var3 = var2.getFileName();
            if (var3 != null && var0.equalsIgnoreCase(var3.toString())) {
               return var2;
            }
         }
      }

      LinkedHashSet var10 = new LinkedHashSet();
      String var11 = System.getenv(SYSTEMDRIVE);
      if (var11 != null && !var11.isBlank()) {
         var10.add(Path.of(var11 + var0));
      }

      if (isWindows()) {
         var10.add(Path.of(var0 + ""));
      }

      String var4 = System.getenv(WINEPREFIX2);
      if (var4 != null && !var4.isBlank()) {
         var10.add(Path.of(var4).resolve(DRIVE_C2).resolve(var0));
      }

      String var5 = System.getenv(STEAM_COMPAT_DATA2);
      if (var5 != null && !var5.isBlank()) {
         var10.add(Path.of(var5).resolve(PFX2).resolve(DRIVE_C3).resolve(var0));
      }

      String var6 = System.getProperty(USER_HOME2);
      if (var6 != null && !var6.isBlank()) {
         Path var7 = Path.of(var6);
         var10.add(var7.resolve(var0));
         var10.add(var7.resolve(WINE2).resolve(DRIVE_C4).resolve(var0));
         scanLibraries(var10, var7, var0);
      }

      var10.add(Path.of(TEXT_1).resolve(var0));

      for (Path var8 : (Iterable<Path>) (Iterable) var10) {
         Path var9 = normalizePath(var8);
         if (var9 != null && Files.isDirectory(var9)) {
            return var9;
         }
      }

      return null;
   }

   private void clearReadOnly(Path var1, BooleanSupplier var2) {
      if (!var2.getAsBoolean()) {
         try (Stream var3 = Files.walk(var1)) {
            Iterator var4 = var3.iterator();

            while (!var2.getAsBoolean() && var4.hasNext()) {
               Path var5 = (Path)var4.next();
               DosFileAttributeView var6 = Files.getFileAttributeView(var5, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
               if (var6 != null) {
                  try {
                     DosFileAttributes var7 = var6.readAttributes();
                     this.gameDirectoryEntryList.add(new GamePathResolver.GameDirectoryEntry(var5, var7.isHidden(), var7.isSystem()));
                     var6.setHidden(true);
                     var6.setSystem(true);
                  } catch (IOException var9) {
                  }
               }
            }
         } catch (IOException var11) {
         }
      }
   }

   public synchronized void refresh(BooleanSupplier var1) {
      if (!this.enabled && !var1.getAsBoolean()) {
         this.path = getGuardPath();
         this.path2 = resolveGamePath(DIMAS2);
         this.gamePathPairList.clear();
         this.gameDirectoryEntryList.clear();
         if (this.path != null && Files.isDirectory(this.path)) {
            Path var2 = resolveGamePath(this.path);
            if (var2 != null) {
               this.ensureDirectories(this.path, var2, var1);
            }
         }

         if (isWine()) {
            if (this.path != null && Files.isDirectory(this.path)) {
               this.deleteDirectories(this.path, var1);
            }

            if (this.path2 != null && Files.isDirectory(this.path2)) {
               this.deleteDirectories(this.path2, var1);
            }
         } else {
            if (this.path != null && Files.isDirectory(this.path)) {
               this.clearReadOnly(this.path, var1);
            }

            if (this.path2 != null && Files.isDirectory(this.path2)) {
               this.clearReadOnly(this.path2, var1);
            }
         }

         this.enabled = !this.gamePathPairList.isEmpty() || !this.gameDirectoryEntryList.isEmpty();
      }
   }

   private static void copyDirectory(Path var0, Path var1) {
      if (!Files.exists(var1, LinkOption.NOFOLLOW_LINKS)) {
         try {
            if (Files.isDirectory(var0, LinkOption.NOFOLLOW_LINKS)) {
               Files.createDirectory(var1);

               try (DirectoryStream var2 = Files.newDirectoryStream(var0)) {
                  for (Path var4 : (Iterable<Path>) (Iterable) var2) {
                     copyDirectory(var4, var1.resolve(var4.getFileName()));
                  }
               }
            } else if (Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS)) {
               Files.copy(var0, var1);
            }
         } catch (IOException var7) {
         }
      }
   }

   private void deleteDirectories(Path var1, BooleanSupplier var2) {
      if (!var2.getAsBoolean()) {
         List var3;
         try (Stream var4 = Files.walk(var1)) {
            var3 = var4.takeWhile(var1x -> !var2.getAsBoolean()).sorted(Comparator.comparingInt(Path::getNameCount).reversed()).toList();
         } catch (IOException var12) {
            return;
         }

         for (Path var5 : (Iterable<Path>) (Iterable) var3) {
            if (var2.getAsBoolean()) {
               return;
            }

            Path var6 = var5.getFileName();
            if (var6 != null && !var6.toString().startsWith(TEXT_2)) {
               Path var7 = var5.resolveSibling(var6 + "");
               if (Files.exists(var7, LinkOption.NOFOLLOW_LINKS)) {
                  var7 = var5.resolveSibling(UUID.randomUUID().toString().substring(0, 8) + var6);
               }

               try {
                  Files.move(var5, var7);
                  this.gamePathPairList.add(new GamePathResolver.GamePathPair(var5, var7));
               } catch (IOException var10) {
               }
            }
         }
      }
   }

   private static boolean isInsideAny(Path var0, Set<Path> var1) {
      for (Path var3 : var1) {
         if (isInside(var0, var3)) {
            return true;
         }
      }

      return false;
   }

   private static boolean isWindows() {
      return System.getProperty(OS_NAME, "").toLowerCase(Locale.ROOT).contains(WIN);
   }

   private record GameDirectoryEntry(Path path, boolean hidden, boolean system) {
   }

   private record GamePathPair(Path original, Path hidden) {
   }
}
