package dev.dimasik.mixin;

import dev.dimasik.client.system.AssetCipher;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.FallbackResourceManager;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FallbackResourceManager.class)
public abstract class FallbackResourceManagerMixin {
   private static final String DIMASIK = "dimasik";
   private static final String PNG = ".png";
   private static final String VSH = ".vsh";
   private static final String FSH = ".fsh";
   private static final String GLSL = ".glsl";

   @Inject(method = "createResource", at = @At("RETURN"), cancellable = true)
   private static void decryptDimasikResource(
      PackResources var0, Identifier var1, IoSupplier<InputStream> var2, IoSupplier<ResourceMetadata> var3, CallbackInfoReturnable<Resource> var4
   ) {
      if (shouldDecrypt(var1)) {
         Resource var5 = (Resource)var4.getReturnValue();
         Resource var6 = new Resource(var5.source(), () -> decrypt(var5, var1), var5::metadata);
         var4.setReturnValue(var6);
      }
   }

   private static InputStream decrypt(Resource var0, Identifier var1) throws IOException {
      try (InputStream var2 = var0.open()) {
         try {
            return AssetCipher.decryptStream(var2, var1.toString());
         } catch (GeneralSecurityException var6) {
            throw new IOException("Failed to decrypt resource: " + var1, var6);
         }
      }
   }

   private static boolean shouldDecrypt(Identifier var0) {
      if (!DIMASIK.equals(var0.getNamespace())) {
         return false;
      }

      String var1 = var0.getPath();
      return var1.endsWith(PNG) || var1.endsWith(VSH) || var1.endsWith(FSH) || var1.endsWith(GLSL);
   }
}
