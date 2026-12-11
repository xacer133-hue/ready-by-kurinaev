package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.TextWidthCache;
import dev.dimasik.client.system.NameObfuscator;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Font.class)
public class FontMixin {
   @Unique
   private final TextWidthCache<Integer> dimas$scoreboardWidths = new TextWidthCache<>(128);

   @WrapMethod(method = "width(Lnet/minecraft/network/chat/FormattedText;)I")
   private int dimas$cacheScoreboardWidth(FormattedText var1, Operation<Integer> var2) {
      if (NameProtectFormatter.isFormatting() && !NameProtectFormatter.isFormatting2() && var1 instanceof Component var3) {
         Component var4 = NameObfuscator.obfuscate(NameProtectFormatter.protectComponent2(var3));
         return this.dimas$scoreboardWidths.getCached(var4, var1x -> {
            NameProtectFormatter.incrementDepth2();

            try {
               return (Integer)var2.call(new Object[]{var1x});
            } finally {
               NameProtectFormatter.popDepth2();
            }
         });
      } else {
         return (Integer)var2.call(new Object[]{var1});
      }
   }

   @ModifyVariable(
      method = {
            "width(Lnet/minecraft/network/chat/FormattedText;)I",
            "wordWrapHeight(Lnet/minecraft/network/chat/FormattedText;I)I",
            "split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;",
            "splitIgnoringLanguage(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"
      },
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private FormattedText protectCompleteText(FormattedText var1) {
      if (NameProtectFormatter.hasReplacements() || NameProtectFormatter.isFormatting2()) {
         return var1;
      }

      if (var1 instanceof Component var2) {
         if (NameProtectFormatter.isFormatting()) {
            return NameObfuscator.obfuscate(NameProtectFormatter.protectComponent2(var2));
         } else {
            return NameObfuscator.isActive() ? NameObfuscator.obfuscate(NameProtectFormatter.formatName(var2)) : NameProtectFormatter.formatComponent4(var2);
         }
      } else {
         return var1;
      }
   }
}
