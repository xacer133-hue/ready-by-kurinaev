package dev.dimasik.client.system;

import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.Identifier;

public final class ShaderSourceLoader {
   private static final ShaderSource shaderSource = ShaderSourceLoader::loadShader;
   private static final String VSH = ".vsh";
   private static final String FSH = ".fsh";
   private static final String TEXT_1 = "/";
   private static final String TEXT_2 = ".";
   private static final String TEXT_3 = "..";
   private static final String SHADER_PATH_ESCAPES = "Shader path escapes its namespace";
   private static final String TEXT_4 = "/";

   private static String resolvePath(String var0) {
      ArrayDeque var1 = new ArrayDeque();

      for (String var5 : var0.replace('\\', '/').split(TEXT_1)) {
         if (!var5.isEmpty() && !var5.equals(TEXT_2)) {
            if (var5.equals(TEXT_3)) {
               if (var1.isEmpty()) {
                  throw new IllegalArgumentException(SHADER_PATH_ESCAPES);
               }

               var1.removeLast();
            } else {
               var1.addLast(var5);
            }
         }
      }

      return String.join(TEXT_4, var1);
   }

   public static ShaderSource getShaderSource() {
      return shaderSource;
   }

   private ShaderSourceLoader() {
   }

   private static String loadShader(final Identifier var0, ShaderType var1) {
      String var2 = var1 == ShaderType.VERTEX ? VSH : FSH;
      String var3 = resolvePath(var0.getPath() + var2);
      String var4 = loadShaderSource(var0.getNamespace(), var3);
      if (var4 == null) {
         return null;
      }

      int var5 = var3.lastIndexOf(47);
      final String var6 = var5 < 0 ? "" : var3.substring(0, var5 + 1);
      GlslPreprocessor var7 = new GlslPreprocessor() {
         public final Set<String> textSet = new HashSet<>();

         public String applyImport(boolean var1, String var2x) {
            Identifier var3x;
            String var4x;
            try {
               if (var1) {
                  var3x = var0;
                  var4x = ShaderSourceLoader.resolvePath(var6 + var2x);
               } else {
                  var3x = Identifier.parse(var2x);
                  var4x = ShaderSourceLoader.resolvePath("include/" + var3x.getPath());
               }
            } catch (RuntimeException var7x) {
               return var7x.getMessage() + "";
            }

            String var5x = var3x.getNamespace() + ":shaders/" + var4x;
            if (!this.textSet.add(var5x)) {
               return null;
            }

            String var6x = ShaderSourceLoader.loadShaderSource(var3x.getNamespace(), var4x);
            return var6x == null ? "#error Missing GLSL import " + var5x : var6x;
         }
      };
      return ShaderPreprocessor.processShader(var0, String.join("", var7.process(var4)));
   }

   private static String loadShaderSource(String var0, String var1) {
      String var2 = "/assets/" + var0 + "/shaders/" + var1;
      InputStream var3 = ShaderSourceLoader.class.getResourceAsStream(var2);
      if (var3 == null) {
         try {
            var rm = net.minecraft.client.Minecraft.getInstance().getResourceManager();
            if (rm != null) {
               Identifier id = Identifier.fromNamespaceAndPath(var0, "shaders/" + var1);
               var res = rm.getResource(id);
               if (res.isPresent()) {
                  var3 = res.get().open();
               }
            }
         } catch (Throwable ignored) {
         }
      }

      if (var3 == null) {
         return null;
      }

      try (InputStream stream = var3; InputStream var4 = AssetCipher.decryptStream(stream, var0 + ":shaders/" + var1)) {
         return new String(var4.readAllBytes(), StandardCharsets.UTF_8);
      } catch (IOException | GeneralSecurityException var11) {
         return null;
      }
   }
}
