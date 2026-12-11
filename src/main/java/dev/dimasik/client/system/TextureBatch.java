package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class TextureBatch {
   private static final List<TextureBatch.TextureDrawCommand> textureDrawCommandList = new ArrayList<>();
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";

   public static void flush() {
      if (!textureDrawCommandList.isEmpty()) {
         Matrix4f var0 = new Matrix4f(RenderContext.getMatrix());

         try {
            for (TextureBatch.TextureDrawCommand var2 : textureDrawCommandList) {
               RenderContext.setMatrix(var2.matrix);
               RenderContext.drawTexture(
                  var2.x, var2.y, var2.width, var2.height, var2.round, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), var2.color, var2.texture
               );
            }
         } finally {
            RenderContext.setMatrix(var0);
            textureDrawCommandList.clear();
         }
      }
   }

   @Generated
   private TextureBatch() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static void draw(Identifier var0, float var1, float var2, float var3, float var4, int var5) {
      addTexture(var0, var1, var2, var3, var4, 0.0F, var5);
   }

   public static void clear() {
      textureDrawCommandList.clear();
   }

   public static void addTexture(Identifier var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var0 != null && !(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         if (var6 >>> 24 > 0) {
            textureDrawCommandList.add(new TextureBatch.TextureDrawCommand(var0, var1, var2, var3, var4, var5, var6, new Matrix4f(RenderContext.getMatrix())));
         }
      }
   }

   private record TextureDrawCommand(Identifier texture, float x, float y, float width, float height, float round, int color, Matrix4f matrix) {
   }
}
