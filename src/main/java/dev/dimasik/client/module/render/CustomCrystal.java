package dev.dimasik.client.module.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.EntityRenderEvent;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.lwjgl.system.MemoryStack;

public final class CustomCrystal extends Module {
   private static final int TEXT_110 = -1;
   private final MultiChoiceSetting mode;
   private final SliderSetting size;
   private final CheckboxSetting outlineTemy;
   private final SliderSetting opacity;
   private final SliderSetting widthOutlayna;
   private final SliderSetting opacityOutlayna;
   private final SliderSetting strengthSvecheniya;
   private final RenderPipeline pipeline;
   private boolean enabled3;
   private final EventListener<EntityRenderEvent> eventListener;
   private static final String CUSTOMCRYSTAL = "CustomCrystal";
   private static final String SHEYDER_I_ANIMATION = "Шейдер и анимация кристалла";
   private static final String MODE = "Режим";
   private static final String SHEYDER = "Шейдер";
   private static final String ZALIVKA = "Заливка";
   private static final String SIZE = "Размер";
   private static final float TEXT_26 = 0.2F;
   private static final float TEXT_32 = 3.0F;
   private static final float TEXT_42 = 0.05F;
   private static final String OUTLINE_TEMY = "Обводка темы";
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_5 = 85.0F;
   private static final float TEXT_6 = 10.0F;
   private static final float TEXT_7 = 100.0F;
   private static final String WIDTH_OUTLAYNA = "Ширина оутлайна";
   private static final float TEXT_8 = 2.5F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 0.25F;
   private static final String OPACITY_OUTLAYNA = "Прозрачность оутлайна";
   private static final float TEXT_12 = 65.0F;
   private static final float TEXT_13 = 5.0F;
   private static final float TEXT_14 = 100.0F;
   private static final String STRENGTH_SVECHENIYA = "Сила свечения";
   private static final float TEXT_15 = 0.7F;
   private static final float TEXT_16 = 0.2F;
   private static final float TEXT_17 = 0.05F;
   private static final String DIMASIK_CUSTOM_CRYSTAL = "dimasik/custom_crystal_composite";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String CUSTOM_CRYSTAL_COMPOSITE = "custom_crystal_composite";
   private static final String CUSTOMCRYSTALCOMPOSITE = "CustomCrystalComposite";
   private static final String MASKSAMPLER = "MaskSampler";
   private static final float TEXT_18 = 24.0F;
   private static final float TEXT_19 = 255.0F;
   private static final float TEXT_20 = 255.0F;
   private static final float TEXT_21 = 255.0F;
   private static final float TEXT_22 = 100.0F;
   private static final long TEXT_23 = 100000L;
   private static final float TEXT_24 = 1000.0F;
   private static final String SHEYDER2 = "Шейдер";
   private static final float TEXT_25 = 100.0F;
   private static final String MASKSAMPLER2 = "MaskSampler";
   private static final String CUSTOMCRYSTALCOMPOSITE2 = "CustomCrystalComposite";
   private static final String CUSTOMCRYSTALCOMPOSITE3 = "customCrystalComposite";
   private static final String CUSTOMCRYSTALCOMPOSITE4 = "customCrystalComposite";

   public void renderCrystal(RenderTarget var1, RenderTarget var2) {
      if (this.isEnabled() && var1 != null && var2 != null && var1.getColorTextureView() != null) {
         Color var3 = new Color(ThemeManager.getThemeColor2(ThemeColor.MAIN), true);
         CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer var5 = null;

         try {
            MemoryStack var6 = MemoryStack.stackPush();

            try {
               ByteBuffer var7 = Std140Builder.onStack(var6, 64)
                  .putVec4(var3.getRed() / TEXT_19, var3.getGreen() / TEXT_20, var3.getBlue() / TEXT_21, this.opacity.getValue() / TEXT_22)
                  .putVec4(
                     (float)(System.currentTimeMillis() % TEXT_23) / TEXT_24, this.outlineTemy.getValue() ? 1.0F : 0.0F, this.mode.matchesOption(SHEYDER2) ? 1.0F : 0.0F, 0.0F
                  )
                  .putVec4(this.widthOutlayna.getValue(), this.opacityOutlayna.getValue() / TEXT_25, this.strengthSvecheniya.getValue(), 0.0F)
                  .putVec2(var1.width, var1.height)
                  .get();
               var5 = RenderSystem.getDevice().createBuffer(() -> CUSTOMCRYSTALCOMPOSITE4, 128, var7);
               RenderPass var8 = var4.createRenderPass(() -> CUSTOMCRYSTALCOMPOSITE3, var2.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var8);
                  var8.bindTexture(MASKSAMPLER2, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var8.setUniform(CUSTOMCRYSTALCOMPOSITE2, var5);
                  var8.setPipeline(this.pipeline);
                  var8.draw(3, 1, 0, 0);
               } catch (Throwable var19) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var18) {
                        var19.addSuppressed(var18);
                     }
                  }

                  throw var19;
               }

               if (var8 != null) {
                  var8.close();
               }
            } catch (Throwable var20) {
               if (var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var17) {
                     var20.addSuppressed(var17);
                  }
               }

               throw var20;
            }

            if (var6 != null) {
               var6.close();
            }
         } finally {
            if (var5 != null) {
               var5.close();
            }
         }
      }
   }

   public void applyScale(PoseStack var1) {
      float var2 = this.size.getValue();
      var1.scale(var2, var2, var2);
   }

   @Override
   public void onDisable() {
      this.enabled3 = false;
   }

   public boolean consumeEnabled() {
      boolean var1 = this.enabled3;
      this.enabled3 = false;
      return var1;
   }

   public void hideVanilla(EndCrystalModel var1) {
      var1.cube.visible = false;
      var1.base.visible = false;
      var1.outerGlass.y = TEXT_18;
   }

   public void updateModel(EndCrystalModel var1, boolean var2, boolean var3, float var4) {
      var1.cube.visible = var2;
      var1.base.visible = var3;
      var1.outerGlass.y = var4;
   }

   private void onEntityRender(EntityRenderEvent var1) {
      if (this.isEnabled() && var1.getEntity() instanceof EndCrystal) {
         var1.getEntityRenderState().outlineColor = -1;
         var1.getEntityRenderState().isInvisible = true;
         this.enabled3 = true;
      }
   }

   public CustomCrystal() {
      super(CUSTOMCRYSTAL, SHEYDER_I_ANIMATION, Category.RENDER);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(SHEYDER), new ModuleOption(ZALIVKA));
      this.size = new SliderSetting(SIZE, 1.0F, TEXT_26, TEXT_32).setValue4(TEXT_42);
      this.outlineTemy = new CheckboxSetting(OUTLINE_TEMY, true);
      this.opacity = new SliderSetting(OPACITY, TEXT_5, TEXT_6, TEXT_7).setValue4(1.0F);
      this.widthOutlayna = new SliderSetting(WIDTH_OUTLAYNA, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11).visibleWhen(this.outlineTemy::getValue);
      this.opacityOutlayna = new SliderSetting(OPACITY_OUTLAYNA, TEXT_12, TEXT_13, TEXT_14).setValue4(1.0F).visibleWhen(this.outlineTemy::getValue);
      this.strengthSvecheniya = new SliderSetting(STRENGTH_SVECHENIYA, TEXT_15, TEXT_16, 2.0F).setValue4(TEXT_17).visibleWhen(this.outlineTemy::getValue);
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_CUSTOM_CRYSTAL)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(CUSTOM_CRYSTAL_COMPOSITE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(CUSTOMCRYSTALCOMPOSITE, UniformType.UNIFORM_BUFFER)
         .withSampler(MASKSAMPLER)
         .build2();
      this.eventListener = this::onEntityRender;
      this.addSettings(this.mode, this.size, this.outlineTemy, this.opacity, this.widthOutlayna, this.opacityOutlayna, this.strengthSvecheniya);
   }
}
