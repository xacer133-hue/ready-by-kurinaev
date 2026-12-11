package dev.dimasik.client.system;

import java.util.Random;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

public interface MinecraftAccess {
   @NotNull
   Minecraft mc = Minecraft.getInstance();

   default float randomSigned(float var1) {
      return (new Random().nextFloat() * 2.0F - 1.0F) * var1;
   }
}
