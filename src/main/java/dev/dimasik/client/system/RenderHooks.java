package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.Party;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.Beautiful;
import dev.dimasik.client.module.render.CubeField;
import dev.dimasik.client.module.render.MotionBlur;

public final class RenderHooks {
   public static void renderEffects() {
      TargetLightingRenderer.destroyTargets();
      LightningEspRenderer.reset();
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Beautiful var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getBeautiful();
         if (var0 != null) {
            var0.flush();
         }

         MotionBlur var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getMotionBlur();
         if (var1 != null) {
            var1.cleanup();
         }

         CubeField var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCubeField();
         if (var2 != null) {
            var2.reset();
         }

         Party var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getParty();
         if (var3 != null) {
            var3.render();
         }

         Ambience var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAmbience();
         if (var4 != null) {
            var4.closeResources();
         }
      }
   }

   public static void flush() {
      TargetLightingRenderer.reset();
      LightningEspRenderer.endFrame();
      GeometryBatch.getImpl().endFrame();
   }

   private RenderHooks() {
   }

   public static void endBatch() {
      renderEffects();
      GeometryBatch.getImpl().close();
   }
}
