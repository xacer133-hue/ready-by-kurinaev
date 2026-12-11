package dev.dimasik.client.system;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class SoundPlayer {
   @FieldName("playSound")
   public void playSound(String var1, double var2) {
      Minecraft.getInstance().player.playSound(SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace(var1)), (float)var2, 1.0F);
   }
}
