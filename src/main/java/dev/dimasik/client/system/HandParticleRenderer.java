package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;

public class HandParticleRenderer {
   public static void updateParticles(
      ArrayList<ScriptedParticle> var0,
      PoseStack var1,
      SubmitNodeCollector var2,
      String var3,
      InteractionHand var4,
      int var5,
      AbstractClientPlayer var6,
      float var7
   ) {
      Iterator var8 = var0.iterator();

      while (var8.hasNext()) {
         ScriptedParticle var9 = (ScriptedParticle)var8.next();
         if (var9.enabled) {
            var8.remove();
         } else if (var9.text2 == var3 && var9.interactionHand == var4) {
            if (var9.poseStack != null) {
               var9.render(var9.poseStack, var2, var5, var6, var7);
            } else {
               var9.render(var1, var2, var5, var6, var7);
            }

            var9.update();
         }
      }
   }
}
