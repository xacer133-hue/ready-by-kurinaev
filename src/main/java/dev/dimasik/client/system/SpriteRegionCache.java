package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.joml.Vector4f;

public final class SpriteRegionCache {
   private static final Map<Identifier, SpriteRegionCache.SpriteUvRegion> map = new HashMap<>();
   private static final SpriteRegionCache.SpriteUvRegion spriteUvRegion = new SpriteRegionCache.SpriteUvRegion(
      SpriteRegionCache.TEXT_4, SpriteRegionCache.TEXT_5, SpriteRegionCache.TEXT_6, SpriteRegionCache.TEXT_7, 1.0F
   );
   private static final float TEXT_1 = 0.5F;
   private static final float TEXT_2 = 0.5F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 0.15625F;
   private static final float TEXT_5 = 0.15625F;
   private static final float TEXT_6 = 0.15625F;
   private static final float TEXT_7 = 0.15625F;

   private static SpriteRegionCache.SpriteUvRegion loadRegion(Identifier var0) {
      Optional var1 = Minecraft.getInstance().getResourceManager().getResource(var0);
      if (var1.isEmpty()) {
         return spriteUvRegion;
      }

      try (InputStream var2 = ((Resource)var1.get()).open()) {
         NativeImage var3;
         SpriteRegionCache.SpriteUvRegion var21;
         label119: {
            var3 = NativeImage.read(var2);

            try {
               int var4 = var3.getWidth();
               int var5 = var3.getHeight();
               int var6 = (int)(var4 * spriteUvRegion.getU());
               int var7 = (int)(var5 * spriteUvRegion.getV());
               int var8 = Math.min(var4, (int)Math.ceil(var4 * (spriteUvRegion.getU() + spriteUvRegion.width())));
               int var9 = Math.min(var5, (int)Math.ceil(var5 * (spriteUvRegion.getV() + spriteUvRegion.height())));
               int var10 = var8;
               int var11 = var9;
               int var12 = var6 - 1;
               int var13 = var7 - 1;

               for (int var14 = var7; var14 < var9; var14++) {
                  for (int var15 = var6; var15 < var8; var15++) {
                     if (var3.getPixel(var15, var14) >>> 24 > 8) {
                        var10 = Math.min(var10, var15);
                        var11 = Math.min(var11, var14);
                        var12 = Math.max(var12, var15);
                        var13 = Math.max(var13, var14);
                     }
                  }
               }

               if (var12 < var10 || var13 < var11) {
                  var21 = spriteUvRegion;
                  break label119;
               }

               var21 = new SpriteRegionCache.SpriteUvRegion(
                  (float)var10 / var4,
                  (float)var11 / var5,
                  (float)(var12 - var10 + 1) / var4,
                  (float)(var13 - var11 + 1) / var5,
                  (float)(var12 - var10 + 1) / (var13 - var11 + 1)
               );
            } catch (Throwable var18) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var17) {
                     var18.addSuppressed(var17);
                  }
               }

               throw var18;
            }

            if (var3 != null) {
               var3.close();
            }

            return var21;
         }

         if (var3 != null) {
            var3.close();
         }

         return var21;
      } catch (IOException var20) {
         return spriteUvRegion;
      }
   }

   public static void drawSprite(EmoteFace var0, float var1, float var2, float var3, float var4, float var5) {
      SpriteRegionCache.SpriteUvRegion var6 = map.computeIfAbsent(var0.getIdentifier(), SpriteRegionCache::loadRegion);
      float var7 = Math.min(var3, var4 * var6.aspect());
      float var8 = var7 / var6.aspect();
      RenderContext.drawTexture(
         var1 + (var3 - var7) * TEXT_1,
         var2 + (var4 - var8) * TEXT_2,
         var7,
         var8,
         0.0F,
         new Vector4f(var6.getU(), var6.getV(), var6.width(), var6.height()),
         ColorHelper.packArgb(255, 255, 255, TEXT_3 * var5),
         var0.getIdentifier()
      );
   }

   private SpriteRegionCache() {
   }

   public static void clear() {
      map.clear();
   }

   private record SpriteUvRegion(float u, float v, float width, float height, float aspect) {
      public float getV() {
         return this.v;
      }

      public float getU() {
         return this.u;
      }
   }
}
