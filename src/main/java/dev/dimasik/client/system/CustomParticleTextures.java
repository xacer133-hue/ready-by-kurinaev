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

public final class CustomParticleTextures implements MinecraftAccess {
   public static final File file = new File(System.getenv(CustomParticleTextures.SYSTEMDRIVE) + "", CustomParticleTextures.DIMASIK_PARTICLES);
   private static final String KASTOMNYE_FORMY_CHASTITS = "Кастомные формы частиц Dimasik\n==============================\n\nФормат файла: PNG или JPG/JPEG\n(можно даже JPG, переименованный в .png — тоже подхватит)\n\nИмя в меню: имя файла без расширения\n  abemish.png  ->  \"abemish\"\n  weslo.jpg    ->  \"weslo\"\n\nРазмер картинки:\n  - лучше квадрат (256x256, 512x512 или 1000x1000)\n  - можно меньше/больше — размер партикла задаётся слайдером в модуле\n  - слишком маленькие (<64) будут мыльными, слишком большие (>2048) зря жрут память\n\nКак рисовать:\n  - прозрачный фон (для PNG)\n  - сама форма — белая или светлая (цвет партикла красится сверху)\n  - чёрный/тёмный почти не видно (аддитивный бленд)\n\nПосле добавления файлов нажми «Загрузить свои» ещё раз, чтобы обновить список.\n";
   private static final Set<String> textSet = Set.of(
      CustomParticleTextures.KORONA,
      CustomParticleTextures.EXPLOSION_KUBA,
      CustomParticleTextures.DOLLAR,
      CustomParticleTextures.HEART,
      CustomParticleTextures.LIGHTNING,
      CustomParticleTextures.LINE,
      CustomParticleTextures.ROMB,
      CustomParticleTextures.SNEZHINKA,
      CustomParticleTextures.STAR,
      CustomParticleTextures.STAR_2,
      CustomParticleTextures.TREUGOLNIK,
      CustomParticleTextures.GLOW,
      CustomParticleTextures.RANDOM
   );
   private static final Map<String, Identifier> map = new LinkedHashMap<>();
   private static final List<Identifier> identifierList = new ArrayList<>();
   private static final AtomicInteger atomicInteger = new AtomicInteger();
   private static final String README_TXT = "README.txt";
   private static final String KASTOMNYE_FORMY_CHASTITS2 = "Кастомные формы частиц Dimasik\n==============================\n\nФормат файла: PNG или JPG/JPEG\n(можно даже JPG, переименованный в .png — тоже подхватит)\n\nИмя в меню: имя файла без расширения\n  abemish.png  ->  \"abemish\"\n  weslo.jpg    ->  \"weslo\"\n\nРазмер картинки:\n  - лучше квадрат (256x256, 512x512 или 1000x1000)\n  - можно меньше/больше — размер партикла задаётся слайдером в модуле\n  - слишком маленькие (<64) будут мыльными, слишком большие (>2048) зря жрут память\n\nКак рисовать:\n  - прозрачный фон (для PNG)\n  - сама форма — белая или светлая (цвет партикла красится сверху)\n  - чёрный/тёмный почти не видно (аддитивный бленд)\n\nПосле добавления файлов нажми «Загрузить свои» ещё раз, чтобы обновить список.\n";
   private static final String TEXTUREMANAGER_ESCHE_NE = "TextureManager ещё не готов";
   private static final String README_TXT2 = "README.txt";
   private static final String DIMASIK = "dimasik";
   private static final String TEXT_1 = ", ";
   private static final String PNG = "png";
   private static final String JPG = "jpg";
   private static final String JPEG = "jpeg";
   private static final String PUSTOY_FAYL = "пустой файл";
   private static final String NE_UDALOS_PROCHITAT = "не удалось прочитать изображение";
   private static final String PNG2 = "png";
   private static final String NE_UDALOS_KONVERTIROVAT = "не удалось конвертировать в PNG";
   private static final String DIMASIK_CUSTOM_PARTICLE = "dimasik-custom-particle";
   private static final String SYSTEMDRIVE = "SystemDrive";
   private static final String DIMASIK_PARTICLES = "dimasik/particles";
   private static final String KORONA = "корона";
   private static final String EXPLOSION_KUBA = "взрыв куба";
   private static final String DOLLAR = "доллар";
   private static final String HEART = "сердце";
   private static final String LIGHTNING = "молния";
   private static final String LINE = "линия";
   private static final String ROMB = "ромб";
   private static final String SNEZHINKA = "снежинка";
   private static final String STAR = "звезда";
   private static final String STAR_2 = "звезда 2";
   private static final String TREUGOLNIK = "треугольник";
   private static final String GLOW = "свечение";
   private static final String RANDOM = "рандом";

   public static synchronized CustomParticleTextures.ParticleTextureSet loadTextures() {
      ensureDirectory();
      releaseTextures();
      map.clear();
      CustomParticleTextures.ParticleTextureSet var0 = new CustomParticleTextures.ParticleTextureSet();
      File[] var1 = file.listFiles();
      if (var1 == null) {
         var0.textList2.add(file.getAbsolutePath() + "");
         return var0;
      }

      if (mc != null && mc.getTextureManager() != null) {
         for (File var5 : var1) {
            if (var5.isFile()) {
               String var6 = var5.getName();
               if (!var6.equalsIgnoreCase(README_TXT2)) {
                  int var7 = var6.lastIndexOf(46);
                  if (var7 > 0) {
                     String var8 = var6.substring(var7 + 1).toLowerCase(Locale.ROOT);
                     if (isImageFile(var8)) {
                        String var9 = var6.substring(0, var7).trim();
                        if (!var9.isEmpty()) {
                           if (textSet.contains(var9.toLowerCase(Locale.ROOT))) {
                              var0.textList2.add(var6 + "");
                           } else if (!map.containsKey(var9)) {
                              try {
                                 NativeImage var10 = loadImage(var5);
                                 Identifier var13 = Identifier.fromNamespaceAndPath(DIMASIK, atomicInteger.incrementAndGet() + "");
                                 mc.getTextureManager().register(var13, new DynamicTexture(() -> DIMASIK_CUSTOM_PARTICLE, var10));
                                 identifierList.add(var13);
                                 map.put(var9, var13);
                                 var0.textList.add(var9);
                              } catch (Exception var12) {
                                 String var11 = var12.getMessage() != null ? var12.getMessage() : var12.getClass().getSimpleName();
                                 var0.textList2.add(var6 + var11);
                              }
                           }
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

   private static void printTextures(CustomParticleTextures.ParticleTextureSet var0) {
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

   private static boolean isImageFile(String var0) {
      return var0.equals(PNG) || var0.equals(JPG) || var0.equals(JPEG);
   }

   public static synchronized List<Identifier> getTextures() {
      return Collections.unmodifiableList(new ArrayList<>(map.values()));
   }

   public static synchronized void reloadAsync(boolean var0, Runnable var1) {
      ensureDirectory();
      if (mc == null) {
         if (var1 != null) {
            var1.run();
         }
      } else {
         mc.execute(() -> {
            CustomParticleTextures.ParticleTextureSet var2 = loadTextures();
            if (var0) {
               printTextures(var2);
            }

            if (var1 != null) {
               var1.run();
            }
         });
      }
   }

   public static synchronized List<String> getTextureNames() {
      return Collections.unmodifiableList(new ArrayList<>(map.keySet()));
   }

   private static boolean isPngHeader(byte[] var0) {
      return var0.length >= 8 && (var0[0] & 255) == 137 && var0[1] == 80 && var0[2] == 78 && var0[3] == 71;
   }

   private static NativeImage loadImage(File var0) throws Exception {
      byte[] var1 = Files.readAllBytes(var0.toPath());
      if (var1.length < 4) {
         throw new IllegalArgumentException(PUSTOY_FAYL);
      } else if (isPngHeader(var1)) {
         return NativeImage.read(var1);
      } else {
         BufferedImage var2 = ImageIO.read(var0);
         if (var2 == null) {
            throw new IllegalArgumentException(NE_UDALOS_PROCHITAT);
         } else {
            BufferedImage var3 = new BufferedImage(var2.getWidth(), var2.getHeight(), 2);
            Graphics var4 = var3.getGraphics();
            var4.drawImage(var2, 0, 0, null);
            var4.dispose();
            ByteArrayOutputStream var5 = new ByteArrayOutputStream();
            if (!ImageIO.write(var3, PNG2, var5)) {
               throw new IllegalArgumentException(NE_UDALOS_KONVERTIROVAT);
            } else {
               return NativeImage.read(var5.toByteArray());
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
         Files.writeString(var0.toPath(), KASTOMNYE_FORMY_CHASTITS2, StandardCharsets.UTF_8);
      } catch (Exception var2) {
      }
   }

   private CustomParticleTextures() {
   }

   public static synchronized Identifier getTexture(String var0) {
      return map.get(var0);
   }

   public static synchronized boolean hasTexture(String var0) {
      return map.containsKey(var0);
   }

   public static final class ParticleTextureSet {
      public final List<String> textList = new ArrayList<>();
      public final List<String> textList2 = new ArrayList<>();
   }
}
