package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class CustomPictureManager implements MinecraftAccess {
   public static final File file = new File(System.getenv(CustomPictureManager.SYSTEMDRIVE) + "", CustomPictureManager.DIMASIK_PICTURES);
   private static final String POLZOVATELSKIE_KARTINKI_DLYA = "Пользовательские картинки для модуля Picture\n=============================================\n\nПоложите сюда PNG, JPG, JPEG или WebP.\nИмя файла без расширения появится в списке «Картинка».\n\nПосле добавления файлов нажмите «Загрузить свои» в настройках Picture ещё раз.\nЛучше использовать изображения не больше 4096x4096 пикселей.\n";
   private static final Set<String> textSet = Set.of(CustomPictureManager.SYUSYA, CustomPictureManager.MOGUCHIY_OREL);
   private static final Map<String, CustomPictureManager.CustomPicture> map = new LinkedHashMap<>();
   private static final List<Identifier> identifierList = new ArrayList<>();
   private static final AtomicInteger atomicInteger = new AtomicInteger();
   private static final String README_TXT = "README.txt";
   private static final String POLZOVATELSKIE_KARTINKI_DLYA2 = "Пользовательские картинки для модуля Picture\n=============================================\n\nПоложите сюда PNG, JPG, JPEG или WebP.\nИмя файла без расширения появится в списке «Картинка».\n\nПосле добавления файлов нажмите «Загрузить свои» в настройках Picture ещё раз.\nЛучше использовать изображения не больше 4096x4096 пикселей.\n";
   private static final String TEXTUREMANAGER_ESCHE_NE = "TextureManager ещё не готов";
   private static final String README_TXT2 = "README.txt";
   private static final String DIMASIK = "dimasik";
   private static final String PNG = "png";
   private static final String JPG = "jpg";
   private static final String JPEG = "jpeg";
   private static final String WEBP = "webp";
   private static final String NE_UDALOS_PROCHITAT = "не удалось прочитать изображение";
   private static final String SIZE_BOLSHE_4096X4096 = "размер больше 4096x4096";
   private static final String PNG2 = "png";
   private static final String NE_UDALOS_KONVERTIROVAT = "не удалось конвертировать в PNG";
   private static final String TEXT_1 = ", ";
   private static final String DIMASIK_CUSTOM_PICTURE = "dimasik-custom-picture";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String DIMASIK_PICTURES = "dimasik/pictures";
   private static final String SYUSYA = "сюся";
   private static final String MOGUCHIY_OREL = "могучий орёл";

   public static synchronized List<String> getNames() {
      return Collections.unmodifiableList(new ArrayList<>(map.keySet()));
   }

   public static synchronized void reloadAsync(boolean var0, Runnable var1) {
      ensureDirectory();
      if (mc == null) {
         if (var1 != null) {
            var1.run();
         }
      } else {
         mc.execute(() -> {
            CustomPictureManager.PictureSourceCache var2 = scan();
            if (var0) {
               printPictures(var2);
            }

            if (var1 != null) {
               var1.run();
            }
         });
      }
   }

   private CustomPictureManager() {
   }

   private static void releaseTextures() {
      if (mc != null && mc.getTextureManager() != null) {
         for (Identifier var1 : identifierList) {
            mc.getTextureManager().release(var1);
         }

         identifierList.clear();
      } else {
         identifierList.clear();
      }
   }

   private static boolean isSupportedImage(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      return var1.equals(PNG) || var1.equals(JPG) || var1.equals(JPEG) || var1.equals(WEBP);
   }

   private static synchronized CustomPictureManager.PictureSourceCache scan() {
      ensureDirectory();
      releaseTextures();
      map.clear();
      CustomPictureManager.PictureSourceCache var0 = new CustomPictureManager.PictureSourceCache();
      File[] var1 = file.listFiles();
      if (var1 == null) {
         var0.textList2.add(file.getAbsolutePath() + "");
         return var0;
      }

      if (mc != null && mc.getTextureManager() != null) {
         for (File var5 : var1) {
            if (var5.isFile() && !var5.getName().equalsIgnoreCase(README_TXT2)) {
               String var6 = var5.getName();
               int var7 = var6.lastIndexOf(46);
               if (var7 > 0 && isSupportedImage(var6.substring(var7 + 1))) {
                  String var8 = var6.substring(0, var7).trim();
                  if (!var8.isEmpty()) {
                     if (textSet.contains(var8.toLowerCase(Locale.ROOT))) {
                        var0.textList2.add(var6 + "");
                     } else if (!map.containsKey(var8)) {
                        try {
                           NativeImage var9 = loadImage(var5);
                           float var13 = (float)var9.getWidth() / var9.getHeight();
                           Identifier var11 = Identifier.fromNamespaceAndPath(DIMASIK, atomicInteger.incrementAndGet() + "");
                           mc.getTextureManager().register(var11, new DynamicTexture(() -> DIMASIK_CUSTOM_PICTURE, var9));
                           identifierList.add(var11);
                           map.put(var8, new CustomPictureManager.CustomPicture(var11, var13));
                           var0.textList.add(var8);
                        } catch (Exception var12) {
                           String var10 = var12.getMessage() != null ? var12.getMessage() : var12.getClass().getSimpleName();
                           var0.textList2.add(var6 + var10);
                        }
                     }
                  }
               }
            }
         }

         return var0;
      } else {
         var0.textList2.add(TEXTUREMANAGER_ESCHE_NE);
         return var0;
      }
   }

   private static void printPictures(CustomPictureManager.PictureSourceCache var0) {
      if (mc.player != null) {
         if (var0.textList.isEmpty() && var0.textList2.isEmpty()) {
            ChatUtil.sendChatMessage(file.getAbsolutePath() + "");
         } else {
            if (!var0.textList.isEmpty()) {
               ChatUtil.sendChatMessage(String.join(TEXT_1, var0.textList) + "");
            }

            for (String var2 : var0.textList2) {
               ChatUtil.sendChatMessage(var2 + "");
            }
         }
      }
   }

   public static void ensureDirectory() {
      if (!file.exists()) {
         file.mkdirs();
      }

      File var0 = new File(file, README_TXT);

      try {
         Files.writeString(var0.toPath(), POLZOVATELSKIE_KARTINKI_DLYA2, StandardCharsets.UTF_8);
      } catch (Exception var2) {
      }
   }

   public static synchronized CustomPictureManager.CustomPicture getPicture(String var0) {
      return map.get(var0);
   }

   private static NativeImage loadImage(File var0) throws Exception {
      BufferedImage var1 = ImageIO.read(var0);
      if (var1 == null) {
         throw new IllegalArgumentException(NE_UDALOS_PROCHITAT);
      }

      if (var1.getWidth() <= 4096 && var1.getHeight() <= 4096) {
         BufferedImage var2 = new BufferedImage(var1.getWidth(), var1.getHeight(), 2);
         Graphics var3 = var2.getGraphics();
         var3.drawImage(var1, 0, 0, null);
         var3.dispose();
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         if (!ImageIO.write(var2, PNG2, var4)) {
            throw new IllegalArgumentException(NE_UDALOS_KONVERTIROVAT);
         } else {
            return NativeImage.read(var4.toByteArray());
         }
      } else {
         throw new IllegalArgumentException(SIZE_BOLSHE_4096X4096);
      }
   }

   private static final class PictureSourceCache {
      public final List<String> textList = new ArrayList<>();
      public final List<String> textList2 = new ArrayList<>();

      public PictureSourceCache() {
      }
   }

   public record CustomPicture(Identifier texture, float aspectRatio) {
   }
}
