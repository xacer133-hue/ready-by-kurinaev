package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class DynamicAtlas {
   private static final int TEXT_1 = 1;
   private final Identifier identifier;
   private final int count;
   private final DynamicTexture dynamicTexture;
   private final Map<Identifier, DynamicAtlas.AtlasRegion> map = new HashMap<>();
   private final Set<Identifier> identifierSet = ConcurrentHashMap.newKeySet();
   private final Set<Identifier> identifierSet2 = ConcurrentHashMap.newKeySet();
   private final Queue<DynamicAtlas.AtlasSprite> queue = new ConcurrentLinkedQueue<>();
   private final ExecutorService executorService = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0, ATLAS_LOADER);
      var1x.setDaemon(true);
      return var1x;
   });
   private int count2 = 1;
   private int count3 = 1;
   private int count4;
   private static final String ATLAS_FULL = "Atlas full";
   private static final String ATLAS_LOADER = "Atlas-Loader";

   private DynamicAtlas.AtlasSlotPos allocate(int var1, int var2) {
      if (this.count2 + var1 + 1 > this.count) {
         this.count2 = 1;
         this.count3 = this.count3 + this.count4 + 1;
         this.count4 = 0;
      }

      if (this.count3 + var2 + 1 > this.count) {
         throw new IllegalStateException(ATLAS_FULL);
      }

      DynamicAtlas.AtlasSlotPos var3 = new DynamicAtlas.AtlasSlotPos(this.count2, this.count3);
      this.count2 += var1 + 1;
      this.count4 = Math.max(this.count4, var2);
      return var3;
   }

   public Identifier getIdentifier() {
      return this.identifier;
   }

   public DynamicAtlas.AtlasRegion getRegion(Identifier var1) {
      DynamicAtlas.AtlasRegion var2 = this.map.get(var1);
      if (var2 != null || this.identifierSet2.contains(var1)) {
         return var2;
      }

      if (!this.identifierSet.add(var1)) {
         return null;
      }

      ResourceManager var3 = Minecraft.getInstance().getResourceManager();
      this.executorService.execute(() -> {
         try (
            InputStream var3x = var3.open(var1);
            InputStream var4 = AssetCipher.decryptStream(var3x, var1.toString());
         ) {
            this.queue.add(new DynamicAtlas.AtlasSprite(var1, NativeImage.read(var4)));
         } catch (Exception var11) {
            this.identifierSet2.add(var1);
            this.identifierSet.remove(var1);
         }
      });
      return null;
   }

   public DynamicAtlas(Identifier var1, int var2) {
      this.identifier = var1;
      this.count = var2;
      this.dynamicTexture = new DynamicTexture(var1.toString(), var2, var2, false);
      NativeImage var3 = this.dynamicTexture.getPixels();
      if (var3 != null) {
         var3.fillRect(0, 0, var2, var2, 0);
      }

      this.dynamicTexture.upload();
      Minecraft.getInstance().getTextureManager().register(var1, this.dynamicTexture);
   }

   public DynamicTexture getDynamicTexture() {
      return this.dynamicTexture;
   }

   public void close() {
      this.executorService.shutdownNow();

      DynamicAtlas.AtlasSprite var1;
      while ((var1 = this.queue.poll()) != null) {
         var1.image().close();
      }

      Minecraft.getInstance().getTextureManager().release(this.identifier);
   }

   public void processQueue(int var1) {
      if (!this.queue.isEmpty()) {
         for (int var2 = 0; var2 < var1; var2++) {
            DynamicAtlas.AtlasSprite var3 = this.queue.poll();
            if (var3 == null) {
               return;
            }

            try {
               NativeImage var4 = var3.image();

               try {
                  int var5 = var4.getWidth();
                  int var6 = var4.getHeight();
                  DynamicAtlas.AtlasSlotPos var7 = this.allocate(var5, var6);
                  RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.dynamicTexture.getTexture(), var4, 0, 0, var7.x(), var7.y());
                  this.map
                     .put(
                        var3.getId(),
                        new DynamicAtlas.AtlasRegion(
                           (float)var7.x() / this.count,
                           (float)var7.y() / this.count,
                           (float)(var7.x() + var5) / this.count,
                           (float)(var7.y() + var6) / this.count,
                           var5,
                           var6
                        )
                     );
               } catch (Throwable var14) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var13) {
                        var14.addSuppressed(var13);
                     }
                  }

                  throw var14;
               }

               if (var4 != null) {
                  var4.close();
               }
            } catch (Exception var15) {
               this.identifierSet2.add(var3.getId());
            } finally {
               this.identifierSet.remove(var3.getId());
            }
         }
      }
   }

   public record AtlasRegion(float u0, float v0, float u1, float v1, int width, int height) {
      public float getU1() {
         return this.u1;
      }

      public float getU0() {
         return this.u0;
      }

      public float getV1() {
         return this.v1;
      }

      public float getV0() {
         return this.v0;
      }
   }

   private record AtlasSlotPos(int x, int y) {
   }

   private record AtlasSprite(Identifier id, NativeImage image) {
      public Identifier getId() {
         return this.id;
      }
   }
}
