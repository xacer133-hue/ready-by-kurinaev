package dev.dimasik.mixin;

import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.GamePathResolver;
import java.nio.file.Path;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PackSelectionScreen.class)
public abstract class PackSelectionScreenMixin {
   private static final String RESOURCEPACKS = "resourcepacks";

   @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static Path dimasik$redirectResourcePackFolder(Path var0) {
      if (ConfigLoadingState.isLoading() && var0 != null) {
         Path var1 = var0.getFileName();
         if (var1 != null && RESOURCEPACKS.equalsIgnoreCase(var1.toString())) {
            Path var2 = GamePathResolver.getResourcePacksDir();
            return var2 == null ? var0 : var2;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }
}
