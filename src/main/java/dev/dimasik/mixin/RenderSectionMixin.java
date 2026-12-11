package dev.dimasik.mixin;

import dev.dimasik.client.module.render.BetterMinecraft;
import dev.dimasik.client.system.ChunkAnimation;
import dev.dimasik.mixin.annotation.IfModLoaded;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModLoaded("sodium")
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.RenderSection", remap = false)
public abstract class RenderSectionMixin implements ChunkAnimation.ChunkAnimationSection {
   @Unique
   private BlockPos dimasik$blockOrigin;
   @Unique
   private ChunkAnimation.ChunkMeshProvider dimasik$animationRegion;

   @Shadow
   public abstract int getSectionIndex();

   @Shadow
   public abstract boolean isBuilt();

   @Shadow
   public abstract boolean isDisposed();

   @Inject(method = "<init>", at = @At("TAIL"))
   private void dimasik$trackSection(@Coerce Object var1, int var2, int var3, int var4, CallbackInfo var5) {
      this.dimasik$blockOrigin = new BlockPos(var2 << 4, var3 << 4, var4 << 4);
      this.dimasik$animationRegion = (ChunkAnimation.ChunkMeshProvider)var1;
      this.dimasik$animationRegion.dimasik$sections()[this.getSectionIndex()] = this;
      BetterMinecraft var6 = ChunkAnimation.getModule();
      if (var6 != null && var6.isEnabled() && var6.animationChankov.getValue()) {
         var6.blockAnimOrigin.registerOrigin(this, this.dimasik$blockOrigin);
      }
   }

   @Inject(method = "delete", at = @At("TAIL"))
   private void dimasik$forgetSection(CallbackInfo var1) {
      if (this.dimasik$animationRegion != null) {
         ChunkAnimation.ChunkAnimationSection[] var2 = this.dimasik$animationRegion.dimasik$sections();
         if (var2[this.getSectionIndex()] == (Object)this) {
            var2[this.getSectionIndex()] = null;
         }
      }
   }

   @Override
   public BlockPos dimasik$origin() {
      return this.dimasik$blockOrigin;
   }

   @Override
   public int dimasik$index() {
      return this.getSectionIndex();
   }

   @Override
   public boolean dimasik$hasMesh() {
      return this.isBuilt() && !this.isDisposed();
   }
}
