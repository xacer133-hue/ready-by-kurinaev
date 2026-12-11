package dev.dimasik.client.system;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.EntityEspModule;
import dev.dimasik.mixin.RenderPipelinesMixin;
import dev.dimasik.mixin.RenderSetupMixin;
import dev.dimasik.mixin.RenderTypeMixin;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup.OutlineProperty;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public final class EspOutlineRenderType {
   private static final RenderPipeline pipeline = RenderPipelinesMixin.register(
      PipelineBuilder.create(RenderPipelinesMixin.getOutlineSnippet())
         .withLocation(Identifier.fromNamespaceAndPath(EspOutlineRenderType.DIMASIK, EspOutlineRenderType.PIPELINE_ENTITY_ESP1))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .build2()
   );
   private static final Function<Identifier, RenderType> function = Util.memoize(EspOutlineRenderType::create);
   private static final Map<RenderType, RenderType> map = new ConcurrentHashMap<>();
   private static final String DIMASIK_ENTITY_ESP1 = "dimasik_entity_esp1_outline_complete";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SAMPLER02 = "Sampler0";
   private static final String DIMASIK = "dimasik";
   private static final String PIPELINE_ENTITY_ESP1 = "pipeline/entity_esp1_outline_complete";

   public static void clear() {
      map.clear();
   }

   public static RenderType getRenderType(Identifier var0) {
      return function.apply(var0);
   }

   public static void drawOutline(PreparedRenderType var0, GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, int var5, int var6) {
      if (var0.pipeline() == pipeline && isOutlineEnabled()) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getModule2().getRenderer().draw(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   private EspOutlineRenderType() {
   }

   public static boolean isOutlineEnabled() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         EntityEspModule var0 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getModule2();
         return var0 != null && var0.isEnabled() && var0.getRenderer() != null && var0.getRenderer().shouldRender();
      } else {
         return false;
      }
   }

   public static RenderType getOutlineType(RenderType var0) {
      if (var0 != null && var0.isOutline() && isOutlineEnabled()) {
         RenderType var1 = map.get(var0);
         if (var1 != null) {
            return var1;
         }

         Identifier var2 = getTexture(var0);
         RenderType var3 = var2 == null ? var0 : getRenderType(var2);
         if (map.size() >= 1024) {
            map.clear();
         }

         map.put(var0, var3);
         map.put(var3, var3);
         return var3;
      } else {
         return var0;
      }
   }

   private static Identifier getTexture(RenderType var0) {
      RenderSetup var1 = ((RenderTypeMixin)var0).getRenderSetup();
      if (var1 == null) {
         return null;
      }

      Map var2 = ((RenderSetupMixin)(Object)var1).getTextures();
      if (var2 == null) {
         return null;
      }

      TextureBinding var3 = (TextureBinding)var2.get(SAMPLER02);
      return var3 == null ? null : var3.location();
   }

   private static RenderType create(Identifier var0) {
      return RenderTypeMixin.create(
         DIMASIK_ENTITY_ESP1,
         RenderSetup.builder(pipeline)
            .withTexture(SAMPLER0, var0)
            .setOutputTarget(OutputTarget.OUTLINE_TARGET)
            .setOutline(OutlineProperty.IS_OUTLINE)
            .createRenderSetup()
      );
   }
}
