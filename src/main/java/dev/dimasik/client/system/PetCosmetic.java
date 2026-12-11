package dev.dimasik.client.system;

import java.util.Map;
import net.minecraft.resources.Identifier;

public record PetCosmetic(
   String name,
   String displayName,
   CosmeticCategory category,
   float scale,
   float x,
   float y,
   float z,
   Identifier texture,
   BedrockModel model,
   BedrockAnimation animation,
   CosmeticSlot attach,
   Map<String, BedrockAnimation> clips
) {
   public BedrockAnimation clip(String var1) {
      if (this.clips != null && !this.clips.isEmpty()) {
         BedrockAnimation var2 = this.clips.get(var1);
         return var2 != null ? var2 : this.animation;
      } else {
         return this.animation;
      }
   }

   public CosmeticEntry preview() {
      return new CosmeticEntry(this.name, this.displayName, this.texture, this.model);
   }
}
