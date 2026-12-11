package dev.dimasik.mixin;

import dev.dimasik.client.system.NameProtectFormatter;
import dev.dimasik.client.system.NameObfuscator;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GuiGraphicsExtractor.class)
public class GuiGraphicsExtractorMixin {
   @ModifyVariable(method = "text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private Component protectCompleteText(Component var1) {
      if (!NameProtectFormatter.hasReplacements() && !NameProtectFormatter.isFormatting2()) {
         Component var2;
         if (NameProtectFormatter.isFormatting()) {
            var2 = var1;
         } else {
            var2 = NameProtectFormatter.isProtected() ? NameProtectFormatter.formatComponent4(var1) : NameProtectFormatter.formatName(var1);
         }

         return NameObfuscator.obfuscate(var2);
      } else {
         return var1;
      }
   }

   @ModifyVariable(method = "text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private String protectCompleteString(String var1) {
      if (!NameProtectFormatter.hasReplacements() && !NameProtectFormatter.isFormatting2()) {
         String var2 = NameProtectFormatter.isProtected() ? NameProtectFormatter.applyNameProtection(var1) : NameProtectFormatter.format(var1);
         return NameObfuscator.obfuscate2(var2);
      } else {
         return var1;
      }
   }

   @ModifyVariable(
      method = "text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private FormattedCharSequence protectCompleteOrderedText(FormattedCharSequence var1) {
      if (!NameProtectFormatter.hasReplacements() && !NameProtectFormatter.isFormatting2()) {
         return NameProtectFormatter.isProtected() ? var1 : NameProtectFormatter.formatName(var1);
      } else {
         return var1;
      }
   }
}
