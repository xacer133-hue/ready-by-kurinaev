package dev.dimasik.mixin;

import dev.dimasik.client.system.ChunkAnimation;
import dev.dimasik.mixin.annotation.IfModLoaded;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

@IfModLoaded("sodium")
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion", remap = false)
public class RenderRegionMixin implements ChunkAnimation.ChunkMeshProvider {
   @Unique
   private final ChunkAnimation.ChunkAnimationSection[] dimasik$animatedSections = new ChunkAnimation.ChunkAnimationSection[256];

   @Override
   public ChunkAnimation.ChunkAnimationSection[] dimasik$sections() {
      return this.dimasik$animatedSections;
   }
}
