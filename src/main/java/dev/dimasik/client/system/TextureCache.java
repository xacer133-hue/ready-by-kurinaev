package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class TextureCache {
   private static final Set<Identifier> identifierSet = ConcurrentHashMap.newKeySet();
   private static final String DIMASIK = "dimasik";
   private static final String PNG = ".png";

   private static boolean isValidTexture(Identifier var0) {
      return DIMASIK.equals(var0.getNamespace()) && var0.getPath().endsWith(PNG);
   }

   private TextureCache() {
   }

   public static AbstractTexture getTexture(Identifier var0) {
      TextureManager var1 = Minecraft.getInstance().getTextureManager();
      if (!isValidTexture(var0)) {
         return var1.getTexture(var0);
      }

      if (identifierSet.add(var0)) {
         try {
            var1.registerAndLoad(var0, new TextureCache.CachedReloadableTexture(var0));
         } catch (RuntimeException var3) {
            identifierSet.remove(var0);
            throw var3;
         }
      }

      return var1.getTexture(var0);
   }

   private static final class CachedReloadableTexture extends ReloadableTexture {
      public TextureContents loadContents(ResourceManager var1) throws IOException {
         try (
            InputStream var2 = var1.open(this.resourceId());
            InputStream var3 = AssetCipher.decryptStream(var2, this.resourceId().toString());
         ) {
            return new TextureContents(NativeImage.read(var3), null);
         } catch (GeneralSecurityException var10) {
            throw new IOException(this.resourceId() + "", var10);
         }
      }

      public CachedReloadableTexture(Identifier var1) {
         super(var1);
      }
   }
}
