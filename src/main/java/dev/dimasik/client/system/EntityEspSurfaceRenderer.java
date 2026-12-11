package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.mixin.RenderPipelinesMixin;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class EntityEspSurfaceRenderer implements MinecraftAccess, AutoCloseable {
   private static final double TEXT_1 = 22500.0;
   private static final int TEXT_2 = 48;
   private static final int TEXT_3 = 144;
   private static final int TEXT_4 = 6;
   private static final int TEXT_5 = 96;
   private static final int TEXT_6 = 16;
   private static final int TEXT_7 = 80;
   private static final int TEXT_8 = 64;
   private static final int TEXT_9 = 1056;
   private static final int TEXT_10 = 1088;
   private static final float TEXT_11 = 1.5F;
   private static final RenderPipeline pipeline = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN2))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_CATEGORY2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.CATEGORYMASK2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER9)
      .build2();
   private static final RenderPipeline pipeline2 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP2)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_MASK))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER10)
      .build2();
   private static final RenderPipeline pipeline3 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP3)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN4))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_PREVIEW4))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.PREVIEWMASK2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER11)
      .build2();
   private static final RenderPipeline pipeline4 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP4)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN5))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GAUSSIAN))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPBLUR2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER12)
      .build2();
   private static final RenderPipeline pipeline5 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP5)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN6))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_MODEL3))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPOUTERGLOW3, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.BLOOMSAMPLER2)
      .withSampler(EntityEspSurfaceRenderer.MASKSAMPLER5)
      .build2();
   private static final RenderPipeline pipeline6 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP6)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN7))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPOUTERGLOW4, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.MASKSAMPLER6)
      .withSampler(EntityEspSurfaceRenderer.SURFACESAMPLER3)
      .withSampler(EntityEspSurfaceRenderer.RADIUSSAMPLER2)
      .build2();
   private static final RenderPipeline pipeline7 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP7)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN8))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE))
      .withVertexFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER13)
      .build2();
   private static final RenderPipeline pipeline8 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP8)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN9))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_MODEL4))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE))
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPOUTERGLOW5, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.BLOOMSAMPLER3)
      .withSampler(EntityEspSurfaceRenderer.MASKSAMPLER7)
      .build2();
   private static final RenderPipeline pipeline9 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP9)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN10))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW3))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.GLOWBLUR2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER14)
      .build2();
   private static final RenderPipeline pipeline10 = createPipeline(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW4);
   private static final RenderPipeline pipeline11 = createPipeline(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW5);
   private static final RenderPipeline pipeline12 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP10)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN11))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_PREVIEW5))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.PREVIEWSURFACE2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.DEPTHSAMPLER2)
      .withSampler(EntityEspSurfaceRenderer.MASKSAMPLER8)
      .build2();
   private static final RenderPipeline pipeline13 = RenderPipelinesMixin.register(
      PipelineBuilder.create(RenderPipelinesMixin.getOutlineSnippet())
         .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP11)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW6))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW7))
         .withUniform(EntityEspSurfaceRenderer.ESPGLOWSURFACE2, UniformType.UNIFORM_BUFFER)
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(true)
         .withCull(false)
         .reset()
         .build2()
   );
   private static final RenderPipeline pipeline14 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP12)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW8))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_GLOW9))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withWriteFlags(true, true)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPGLOW2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.INSAMPLER15)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build2();
   private static final RenderPipeline pipeline15 = PipelineBuilder.create()
      .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP13)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.HANDS_FULLSCREEN12))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_CHAMS))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withUniform(EntityEspSurfaceRenderer.ESPCHAMSFILL2, UniformType.UNIFORM_BUFFER)
      .withSampler(EntityEspSurfaceRenderer.MASKSAMPLER9)
      .withSampler(EntityEspSurfaceRenderer.SURFACESAMPLER4)
      .withSampler(EntityEspSurfaceRenderer.SCENESAMPLER2)
      .build2();
   private final Function<Entity, EntityEspStyle> function;
   private final Supplier<? extends Collection<EntityEspStyle>> supplier;
   private final List<EntityEspStyle> entityEspStyleList;
   private final boolean[] enableds;
   private final int[] counts;
   private final float[][][] values;
   private Matrix4f matrix;
   private float value;
   private final Vector4f color = new Vector4f();
   private TextureTarget textureTarget;
   private TextureTarget textureTarget2;
   private GpuBuffer buffer;
   private TextureTarget textureTarget3;
   private TextureTarget textureTarget4;
   private final TextureTarget[][] textureTargets = new TextureTarget[2][3];
   private final TextureTarget[][] textureTargets2 = new TextureTarget[2][3];
   private GpuBuffer buffer2;
   private GpuBuffer buffer3;
   private int count = -1;
   private int count2 = -1;
   private float value2 = Float.NaN;
   private TextureTarget textureTarget5;
   private TextureTarget textureTarget6;
   private TextureTarget textureTarget7;
   private GpuBuffer buffer4;
   private boolean enabled;
   private GpuBuffer buffer5;
   private GpuBuffer buffer6;
   private GpuBuffer buffer7;
   private GpuBuffer buffer8;
   private GpuBuffer buffer9;
   private TextureTarget textureTarget8;
   private boolean enabled2;
   private final double[][] amounts = new double[64][4];
   private int count3;
   private GpuBuffer buffer10;
   private TextureTarget textureTarget9;
   private GpuBuffer buffer11;
   private boolean enabled3;
   private boolean enabled4;
   private static final RenderPipeline pipeline16 = RenderPipelinesMixin.register(
      PipelineBuilder.create(RenderPipelinesMixin.getOutlineSnippet())
         .withLocation(EntityEspSurfaceRenderer.DIMASIK_ENTITY_ESP14)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_SURFACE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(EntityEspSurfaceRenderer.ENTITY_ESP_SURFACE2))
         .withUniform(EntityEspSurfaceRenderer.ESPSURFACEANCHORS2, UniformType.UNIFORM_BUFFER)
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(true)
         .withCull(false)
         .reset()
         .build2()
   );
   private boolean enabled5;
   private boolean enabled6;
   private boolean enabled7;
   private final long time = System.nanoTime();
   private final ByteBuffer byteBuffer = ByteBuffer.allocate(144).limit(0);
   private float value3;
   private int count4;
   private int count5;
   private int count6 = -1;
   private int count7 = -1;
   private float value4 = Float.NaN;
   private int count8 = -1;
   private int count9 = -1;
   private float value5 = Float.NaN;
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String INSAMPLER = "InSampler";
   private static final String ENTITYESPSURFACE = "entityEspSurface";
   private static final String DYNAMICTRANSFORMS = "DynamicTransforms";
   private static final String ESPSURFACEANCHORS = "EspSurfaceAnchors";
   private static final String ENTITYESPGLOWSURFACE = "entityEspGlowSurface";
   private static final String ENTITYESPGLOWSURFACE2 = "entityEspGlowSurface";
   private static final String DYNAMICTRANSFORMS2 = "DynamicTransforms";
   private static final String ESPGLOWSURFACE = "EspGlowSurface";
   private static final String ENTITYESPSURFACEANCHORS = "entityEspSurfaceAnchors";
   private static final double TEXT_12 = 0.5;
   private static final double TEXT_13 = 0.5;
   private static final int TEXT_14 = -16777216;
   private static final String ENTITY_ESP_PREVIEW = "entity-esp-preview-surface";
   private static final String ENTITYESPPREVIEWSURFACE = "entityEspPreviewSurface";
   private static final String PREVIEWSURFACE = "PreviewSurface";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String MASKSAMPLER = "MaskSampler";
   private static final String INSAMPLER2 = "InSampler";
   private static final float TEXT_15 = 255.0F;
   private static final float TEXT_16 = 255.0F;
   private static final float TEXT_17 = 255.0F;
   private static final float TEXT_18 = 255.0F;
   private static final String INSAMPLER3 = "InSampler";
   private static final String PREVIEWMASK = "PreviewMask";
   private static final double TEXT_19 = 22500.0;
   private static final int TEXT_20 = -16711939;
   private static final float TEXT_21 = 0.1F;
   private static final float TEXT_22 = 0.5F;
   private static final float TEXT_23 = 0.05F;
   private static final float TEXT_24 = 0.03125F;
   private static final float TEXT_25 = 0.75F;
   private static final float TEXT_26 = 0.25F;
   private static final float TEXT_27 = 1.25F;
   private static final float TEXT_28 = 0.05F;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 0.5F;
   private static final float TEXT_31 = 0.5F;
   private static final float TEXT_32 = 0.5F;
   private static final double TEXT_33 = 2.0;
   private static final double TEXT_34 = 50.0;
   private static final String ENTITY_ESP_CATEGORY = "entity-esp-category-mask";
   private static final String ENTITYESPCATEGORYMASK = "entityEspCategoryMask";
   private static final String INSAMPLER4 = "InSampler";
   private static final String CATEGORYMASK = "CategoryMask";
   private static final float TEXT_35 = 0.002F;
   private static final float TEXT_36 = 8.0F;
   private static final String ENTITYESPMODELFILLUNIFORMS = "entityEspModelFillUniforms";
   private static final long TEXT_37 = 120000L;
   private static final float TEXT_38 = 1000.0F;
   private static final String MASKSAMPLER2 = "MaskSampler";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final String SURFACESAMPLER = "SurfaceSampler";
   private static final String ESPCHAMSFILL = "EspChamsFill";
   private static final float TEXT_39 = 25.0F;
   private static final float TEXT_40 = 6.0F;
   private static final float TEXT_41 = 12.0F;
   private static final String INSAMPLER5 = "InSampler";
   private static final float TEXT_42 = 0.01F;
   private static final float TEXT_43 = 25.0F;
   private static final float TEXT_44 = 12.0F;
   private static final float TEXT_45 = 6.0F;
   private static final float TEXT_46 = 45.0F;
   private static final float TEXT_47 = 9.0F;
   private static final float TEXT_48 = 0.2025F;
   private static final float value6 = 1.0E-4F;
   private static final float TEXT_49 = 0.81F;
   private static final String MASKSAMPLER3 = "MaskSampler";
   private static final String RADIUSSAMPLER = "RadiusSampler";
   private static final String SURFACESAMPLER2 = "SurfaceSampler";
   private static final String ESPOUTERGLOW = "EspOuterGlow";
   private static final String BLOOMSAMPLER = "BloomSampler";
   private static final String MASKSAMPLER4 = "MaskSampler";
   private static final String ESPOUTERGLOW2 = "EspOuterGlow";
   private static final String ENTITY_ESP_FILTERED = "entity-esp-filtered-glow";
   private static final String INSAMPLER6 = "InSampler";
   private static final String GLOWBLUR = "GlowBlur";
   private static final String ENTITYESPGLOWHORIZONTAL = "entityEspGlowHorizontal";
   private static final String ENTITYESPGLOWVERTICAL = "entityEspGlowVertical";
   private static final float value7 = Float.MIN_NORMAL;
   private static final float TEXT_50 = 3.0F;
   private static final float value8 = Float.MIN_NORMAL;
   private static final float TEXT_51 = 5.0F;
   private static final float value9 = Float.MIN_NORMAL;
   private static final float TEXT_52 = 7.0F;
   private static final float value10 = Float.MIN_NORMAL;
   private static final String INSAMPLER7 = "InSampler";
   private static final String ESPGLOW = "EspGlow";
   private static final String INSAMPLER8 = "InSampler";
   private static final String ESPBLUR = "EspBlur";
   private static final String TEXT_53 = "entityEspModelBlurHorizontalUniforms";
   private static final String ENTITYESPMODELBLURVERTICALUNIFORMS = "entityEspModelBlurVerticalUniforms";
   private static final float TEXT_54 = 0.2F;
   private static final float TEXT_55 = 0.5F;
   private static final String ENTITYESPMODELGLOWUNIFORMS = "entityEspModelGlowUniforms";
   private static final String ENERGOPOTOK = "Энергопоток";
   private static final String DYMCHATAYA_AURA = "Дымчатая аура";
   private static final String MYAGKIY_NEON = "Мягкий неон";
   private static final float value11 = 1.0E9F;
   private static final float TEXT_56 = 1.5F;
   private static final String ENTITYESPMODELOUTLINEUNIFORMS = "entityEspModelOutlineUniforms";
   private static final float TEXT_57 = 1.5F;
   private static final String ENTITY_ESP_MODEL = "entity-esp-model-blur-horizontal";
   private static final String ENTITY_ESP_MODEL2 = "entity-esp-model-blur-vertical";
   private static final String ENTITY_ESP_PREVIEW2 = "entity-esp-preview-source";
   private static final String ENTITY_ESP_PREVIEW3 = "entity-esp-preview-output";
   private static final String KOSMOS = "Космос";
   private static final String PLAZMA = "Плазма";
   private static final String STEKLO = "Стекло";
   private static final String DYMCHATAYA_AURA2 = "Дымчатая аура";
   private static final String ENERGOPOTOK2 = "Энергопоток";
   private static final double TEXT_58 = 0.25;
   private static final float TEXT_59 = 360.0F;
   private static final float TEXT_60 = 255.0F;
   private static final String ENTITYESPMODELBLUR = "entityEspModelBlur";
   private static final String ENTITYESPMODELOUTLINE = "entityEspModelOutline";
   private static final String ENTITYESPGLOWFILTER = "entityEspGlowFilter";
   private static final String ENTITYESPMODELGLOW = "entityEspModelGlow";
   private static final String ENTITYESPMODELMASK = "entityEspModelMask";
   private static final String ENTITYESPDISTANCEGLOW = "entityEspDistanceGlow";
   private static final String ENTITYESPMODELFILL = "entityEspModelFill";
   private static final String ENTITYESPCATEGORYMASK2 = "entityEspCategoryMask";
   private static final String ENTITYESPPREVIEWMASK = "entityEspPreviewMask";
   private static final String ENTITYESPPREVIEWMASKUNIFORMS = "entityEspPreviewMaskUniforms";
   private static final String ENTITYESPPREVIEWCOPY = "entityEspPreviewCopy";
   private static final String ENTITYESPPREVIEWSURFACE2 = "entityEspPreviewSurface";
   private static final String ENTITYESPGLOWSURFACE3 = "entityEspGlowSurface";
   private static final String ENTITYESPSURFACE2 = "entityEspSurface";
   private static final String DIMASIK_ENTITY_ESP = "dimasik/entity_esp_category_mask";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String ENTITY_ESP_CATEGORY2 = "entity_esp_category_mask";
   private static final String CATEGORYMASK2 = "CategoryMask";
   private static final String INSAMPLER9 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP2 = "dimasik/entity_esp_model_mask";
   private static final String HANDS_FULLSCREEN3 = "hands_fullscreen";
   private static final String ENTITY_ESP_MASK = "entity_esp_mask";
   private static final String INSAMPLER10 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP3 = "dimasik/entity_esp_preview_mask";
   private static final String HANDS_FULLSCREEN4 = "hands_fullscreen";
   private static final String ENTITY_ESP_PREVIEW4 = "entity_esp_preview_mask";
   private static final String PREVIEWMASK2 = "PreviewMask";
   private static final String INSAMPLER11 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP4 = "dimasik/entity_esp_model_blur";
   private static final String HANDS_FULLSCREEN5 = "hands_fullscreen";
   private static final String ENTITY_ESP_GAUSSIAN = "entity_esp_gaussian_blur";
   private static final String ESPBLUR2 = "EspBlur";
   private static final String INSAMPLER12 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP5 = "dimasik/entity_esp_model_glow";
   private static final String HANDS_FULLSCREEN6 = "hands_fullscreen";
   private static final String ENTITY_ESP_MODEL3 = "entity_esp_model_glow";
   private static final String ESPOUTERGLOW3 = "EspOuterGlow";
   private static final String BLOOMSAMPLER2 = "BloomSampler";
   private static final String MASKSAMPLER5 = "MaskSampler";
   private static final String DIMASIK_ENTITY_ESP6 = "dimasik/entity_esp_glow_seed";
   private static final String HANDS_FULLSCREEN7 = "hands_fullscreen";
   private static final String ENTITY_ESP_GLOW = "entity_esp_glow_seed";
   private static final String ESPOUTERGLOW4 = "EspOuterGlow";
   private static final String MASKSAMPLER6 = "MaskSampler";
   private static final String SURFACESAMPLER3 = "SurfaceSampler";
   private static final String RADIUSSAMPLER2 = "RadiusSampler";
   private static final String DIMASIK_ENTITY_ESP7 = "dimasik/entity_esp_glow_accumulate";
   private static final String HANDS_FULLSCREEN8 = "hands_fullscreen";
   private static final String ENTITY_ESP_GLOW2 = "entity_esp_glow_accumulate";
   private static final String INSAMPLER13 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP8 = "dimasik/entity_esp_preview_glow";
   private static final String HANDS_FULLSCREEN9 = "hands_fullscreen";
   private static final String ENTITY_ESP_MODEL4 = "entity_esp_model_glow";
   private static final String ESPOUTERGLOW5 = "EspOuterGlow";
   private static final String BLOOMSAMPLER3 = "BloomSampler";
   private static final String MASKSAMPLER7 = "MaskSampler";
   private static final String DIMASIK_ENTITY_ESP9 = "dimasik/entity_esp_glow_blur";
   private static final String HANDS_FULLSCREEN10 = "hands_fullscreen";
   private static final String ENTITY_ESP_GLOW3 = "entity_esp_glow_blur";
   private static final String GLOWBLUR2 = "GlowBlur";
   private static final String INSAMPLER14 = "InSampler";
   private static final String ENTITY_ESP_GLOW4 = "entity_esp_glow_downsample";
   private static final String ENTITY_ESP_GLOW5 = "entity_esp_glow_upsample";
   private static final String DIMASIK_ENTITY_ESP10 = "dimasik/entity_esp_preview_surface";
   private static final String HANDS_FULLSCREEN11 = "hands_fullscreen";
   private static final String ENTITY_ESP_PREVIEW5 = "entity_esp_preview_surface";
   private static final String PREVIEWSURFACE2 = "PreviewSurface";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String MASKSAMPLER8 = "MaskSampler";
   private static final String DIMASIK_ENTITY_ESP11 = "dimasik/entity_esp_glow_surface";
   private static final String ENTITY_ESP_GLOW6 = "entity_esp_glow_surface";
   private static final String ENTITY_ESP_GLOW7 = "entity_esp_glow_surface";
   private static final String ESPGLOWSURFACE2 = "EspGlowSurface";
   private static final String DIMASIK_ENTITY_ESP12 = "dimasik/entity_esp_model_outline";
   private static final String ENTITY_ESP_GLOW8 = "entity_esp_glow_blit";
   private static final String ENTITY_ESP_GLOW9 = "entity_esp_glow_blit";
   private static final String ESPGLOW2 = "EspGlow";
   private static final String INSAMPLER15 = "InSampler";
   private static final String DIMASIK_ENTITY_ESP13 = "dimasik/entity_esp_model_fill";
   private static final String HANDS_FULLSCREEN12 = "hands_fullscreen";
   private static final String ENTITY_ESP_CHAMS = "entity_esp_chams_fill";
   private static final String ESPCHAMSFILL2 = "EspChamsFill";
   private static final String MASKSAMPLER9 = "MaskSampler";
   private static final String SURFACESAMPLER4 = "SurfaceSampler";
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String DIMASIK_ENTITY_ESP14 = "dimasik/entity_esp_surface";
   private static final String ENTITY_ESP_SURFACE = "entity_esp_surface";
   private static final String ENTITY_ESP_SURFACE2 = "entity_esp_surface";
   private static final String ESPSURFACEANCHORS2 = "EspSurfaceAnchors";

   private TextureTarget ensureTarget(TextureTarget var1, int var2, int var3) {
      if (var1 == null) {
         return new TextureTarget(ENTITY_ESP_FILTERED, var2, var3, false, GpuFormat.RGBA16_FLOAT);
      }

      if (var1.width != var2 || var1.height != var3) {
         var1.resize(var2, var3);
      }

      return var1;
   }

   private boolean hasEnabledOption(EntityEspStyle var1) {
      return var1 != null && (var1.getCheckboxSetting7().getValue() || var1.getCheckboxSetting6().getValue() || var1.getCheckboxSetting8().getValue());
   }

   private static float getColorChannel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / TEXT_60;
   }

   private void createTargets(int var1, int var2, int var3, boolean var4) {
      int var5 = var4 ? 1 : 0;

      for (int var6 = 0; var6 <= var3; var6++) {
         int var7 = 2 << var6;
         int var8 = Math.max(1, (var1 + var7 - 1) / var7);
         int var9 = Math.max(1, (var2 + var7 - 1) / var7);
         this.textureTargets[var5][var6] = this.ensureTarget(this.textureTargets[var5][var6], var8, var9);
         if (var6 == var3) {
            this.textureTargets2[var5][var6] = this.ensureTarget(this.textureTargets2[var5][var6], var8, var9);
         }
      }
   }

   private void copyRegion(RenderPass var1, RenderTarget var2, float[] var3) {
      if (var3 != null) {
         int var4 = Math.max(0, (int)Math.floor(var3[0] * var2.width));
         int var5 = Math.max(0, (int)Math.floor(var3[1] * var2.height));
         int var6 = Math.min(var2.width, (int)Math.ceil(var3[2] * var2.width));
         int var7 = Math.min(var2.height, (int)Math.ceil(var3[3] * var2.height));
         var1.enableScissor(var4, var5, Math.max(1, var6 - var4), Math.max(1, var7 - var5));
      }
   }

   private int getStyleId(EntityEspStyle var1) {
      if (var1.getMultiChoiceSetting().matchesOption(KOSMOS)) {
         return 2;
      } else if (var1.getMultiChoiceSetting().matchesOption(PLAZMA)) {
         return 3;
      } else {
         return var1.getMultiChoiceSetting().matchesOption(STEKLO) ? 4 : 1;
      }
   }

   private boolean shouldRender(EntityEspStyle var1) {
      return var1.getCheckboxSetting().getValue() && this.hasEnabledOption(var1);
   }

   public void render(EntityRenderEvent var1) {
      if (this.isReady()) {
         Entity var2 = var1.getEntity();
         EntityEspStyle var3 = this.function.apply(var2);
         if (var3 != null) {
            if (!this.shouldRender(var2, var3)) {
               var1.getEntityRenderState().outlineColor = 0;
            } else {
               this.updateMatrix();
               this.enabled6 = true;
               int var4 = this.entityEspStyleList.indexOf(var3);
               if (var4 >= 0) {
                  this.enableds[var4] = true;
               }

               this.enabled4 = this.enabled4 | (var3.getCheckboxSetting8().getValue() && this.needsGlow(var3));
               if (this.count3 < 64) {
                  double[] var5 = this.amounts[this.count3++];
                  EntityRenderState var6 = var1.getEntityRenderState();
                  var5[0] = var6.x;
                  var5[1] = var6.y + var2.getBbHeight() * TEXT_12;
                  var5[2] = var6.z;
                  var5[3] = Math.max(TEXT_13, var2.getBbHeight());
               }

               if (var3.getCheckboxSetting6().getValue()) {
                  if (!this.enabled7) {
                     this.value3 = var3.getSliderSetting().getValue();
                     this.count4 = this.getStyleColor(var3);
                     this.count5 = this.getStyleId(var3);
                  }

                  this.enabled7 = true;
               }

               int var7 = this.encodeStyle(var3);
               if (var4 >= 0 && var3.getCheckboxSetting8().getValue()) {
                  int var8 = this.getColor(var2, var1.getEntityRenderState(), var4);
                  var7 = var7 & -256 | 253 - var8;
               }

               var1.getEntityRenderState().outlineColor = var7;
            }
         }
      }
   }

   public GpuTextureView renderSurface(GpuTextureView var1, int var2, int var3, EntityEspStyle var4, GpuTextureView var5, Matrix4f var6, float var7) {
      if (var1 != null && var2 > 0 && var3 > 0 && var4 != null && this.hasEnabledOption(var4)) {
         this.ensureTargets(var2, var3);
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         this.copyPreview(var8, var1, this.textureTarget6);
         this.drawTexture(var8, var1, this.textureTarget5, this.getOutlineColor(var4) | TEXT_14);
         this.enabled = false;
         if (var4.getCheckboxSetting8().getValue() && this.needsGlow(var4)) {
            this.renderPreviewTexture(var8, var5, var6, var7, var2, var3);
         }

         if (var4.getCheckboxSetting6().getValue()) {
            this.blitTextures(this.textureTarget5, this.textureTarget6, var4.getSliderSetting().getValue(), this.getStyleColor(var4), this.getStyleId(var4), true);
         }

         if (var4.getCheckboxSetting7().getValue() || var4.getCheckboxSetting8().getValue()) {
            if (var4.getCheckboxSetting8().getValue()) {
               this.renderSurface(
                  this.textureTarget5, this.textureTarget6, var4.getSliderSetting3().getValue(), var4.getSliderSetting4().getValue(), var4.getCheckboxSetting7().getValue() ? var4.getSliderSetting2().getValue() : 0.0F, var4, true
               );
            } else {
               this.copyTexture(this.textureTarget5, this.textureTarget6, var4.getSliderSetting2().getValue());
            }
         }

         return this.textureTarget6.getColorTextureView();
      } else {
         return null;
      }
   }

   private void renderGlowSurface(PreparedRenderType var1, GpuBuffer var2, GpuBuffer var3, IndexType var4, int var5, int var6, int var7) {
      Matrix4f var8 = WorldToScreen.getMatrix();
      if (var8 != null && this.count3 != 0) {
         RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
         if (this.textureTarget9 == null) {
            this.textureTarget9 = new TextureTarget(ENTITYESPGLOWSURFACE, var9.width, var9.height, true, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget9.width != var9.width || this.textureTarget9.height != var9.height) {
            this.textureTarget9.resize(var9.width, var9.height);
            this.enabled3 = false;
         }

         GpuTextureView var10 = this.textureTarget9.getColorTextureView();
         GpuTextureView var11 = this.textureTarget9.getDepthTextureView();
         if (var10 != null && !var10.isClosed() && var11 != null && !var11.isClosed()) {
            CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
            if (!this.enabled3) {
               this.buffer11 = this.getOrCreateBuffer(this.buffer11, 1088, ENTITYESPGLOWSURFACE2);
               Vec3 var13 = mc.gameRenderer.mainCamera().position();
               Vector4f var14 = new Vector4f(1.0F, 0.0F, 0.0F, 0.0F).mul(var8);
               Vector4f var15 = new Vector4f(0.0F, 1.0F, 0.0F, 0.0F).mul(var8);
               Vector4f var16 = new Vector4f(0.0F, 0.0F, 1.0F, 0.0F).mul(var8);
               Vector4f var17 = new Vector4f();
               MemoryStack var18 = MemoryStack.stackPush();

               try {
                  Std140Builder var19 = Std140Builder.onStack(var18, 1088)
                     .putVec4(this.count3, 0.0F, 0.0F, 0.0F)
                     .putVec4(var14.x, var14.y, var14.z, 0.0F)
                     .putVec4(var15.x, var15.y, var15.z, 0.0F)
                     .putVec4(var16.x, var16.y, var16.z, 0.0F);

                  for (int var20 = 0; var20 < 64; var20++) {
                     if (var20 < this.count3) {
                        double[] var21 = this.amounts[var20];
                        var17.set((float)(var21[0] - var13.x), (float)(var21[1] - var13.y), (float)(var21[2] - var13.z), 1.0F).mul(var8);
                        var19.putVec4(var17.x, var17.y, var17.z, (float)var21[3]);
                     } else {
                        var19.putVec4(0.0F, 0.0F, 0.0F, 1.0F);
                     }
                  }

                  var12.writeToBuffer(this.buffer11.slice(), var19.get());
               } catch (Throwable var25) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var23) {
                        var25.addSuppressed(var23);
                     }
                  }

                  throw var25;
               }

               if (var18 != null) {
                  var18.close();
               }
            }

            RenderPass var26 = var12.createRenderPass(
               () -> ENTITYESPGLOWSURFACE3,
               var10,
               this.enabled3 ? Optional.empty() : Optional.of(new Vector4f(0.0F)),
               var11,
               this.enabled3 ? OptionalDouble.empty() : OptionalDouble.of(0.0)
            );

            try {
               var26.setPipeline(pipeline13);
               ScissorState var27 = var1.scissorState();
               if (var27.enabled()) {
                  var26.enableScissor(var27.x(), var27.y(), var27.width(), var27.height());
               }

               RenderSystem.bindDefaultUniforms(var26);
               var26.setUniform(DYNAMICTRANSFORMS2, var1.dynamicTransforms());
               var26.setUniform(ESPGLOWSURFACE, this.buffer11);
               var26.setVertexBuffer(0, var2.slice());
               var26.setIndexBuffer(var3, var4);
               var1.textures().forEach(var1x -> var26.bindTexture(var1x.name(), var1x.textureView(), var1x.sampler()));
               var26.drawIndexed(var7, 1, var6, var5, 0);
            } catch (Throwable var24) {
               if (var26 != null) {
                  try {
                     var26.close();
                  } catch (Throwable var22) {
                     var24.addSuppressed(var22);
                  }
               }

               throw var24;
            }

            if (var26 != null) {
               var26.close();
            }

            this.enabled3 = true;
         }
      }
   }

   private void blurTarget(RenderTarget var1, RenderTarget var2, int var3, float var4, EntityEspStyle var5) {
      int var6 = this.counts[var3];
      if (var6 != 0) {
         this.textureTarget = this.ensureTarget(this.textureTarget, Math.max(1, (var1.width + 1) / 2), Math.max(1, (var1.height + 1) / 2));
         boolean var7 = true;

         for (int var8 = 0; var8 < 6; var8++) {
            if ((var6 & 1 << var8) != 0) {
               float var9 = Math.clamp(var5.getSliderSetting3().getValue(), 1.0F, TEXT_39) / (1 << var8);
               float[] var10 = this.values[var3][var8];
               float var11 = var9 * TEXT_40 + TEXT_41;
               var10[0] = Math.clamp(var10[0] - var11 / var1.width, 0.0F, 1.0F);
               var10[1] = Math.clamp(var10[1] - var11 / var1.height, 0.0F, 1.0F);
               var10[2] = Math.clamp(var10[2] + var11 / var1.width, 0.0F, 1.0F);
               var10[3] = Math.clamp(var10[3] + var11 / var1.height, 0.0F, 1.0F);
               if (!(var10[2] <= var10[0]) && !(var10[3] <= var10[1])) {
                  TextureTarget var12 = this.renderSurface(this.textureTarget2, var2, var9, var5.getSliderSetting4().getValue(), var4, var5, false, var1, var8, var3, var10);
                  if (var12 != null) {
                     RenderPass var13 = RenderSystem.getDevice()
                        .createCommandEncoder()
                        .createRenderPass(() -> ENTITYESPDISTANCEGLOW, this.textureTarget.getColorTextureView(), var7 ? Optional.of(new Vector4f(0.0F)) : Optional.empty());

                     try {
                        var13.setPipeline(pipeline7);
                        var13.bindTexture(INSAMPLER5, var12.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                        this.copyRegion(var13, this.textureTarget, var10);
                        var13.draw(3, 1, 0, 0);
                     } catch (Throwable var17) {
                        if (var13 != null) {
                           try {
                              var13.close();
                           } catch (Throwable var16) {
                              var17.addSuppressed(var16);
                           }
                        }

                        throw var17;
                     }

                     if (var13 != null) {
                        var13.close();
                     }

                     var7 = false;
                  }
               }
            }
         }

         if (!var7) {
            this.composite(this.textureTarget2, var2, this.textureTarget, false);
         }
      }
   }

   private int getStyleColor(EntityEspStyle var1) {
      return var1.getCheckboxSetting5().getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : var1.getColorSetting().getValue();
   }

   private int getColor(Entity var1, EntityRenderState var2, int var3) {
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 1.0F;
      float var7 = 1.0F;
      float var8 = 1.0F;
      if (this.matrix != null) {
         Vec3 var9 = mc.gameRenderer.mainCamera().position();
         float var10 = (float)(var2.x - var9.x);
         float var11 = (float)(var2.y - var9.y);
         float var12 = (float)(var2.z - var9.z);
         float var13 = Math.max(TEXT_21, var1.getBbHeight());
         this.color.set(var10, var11 + var13 * TEXT_22, var12, 1.0F).mul(this.matrix);
         var8 = Math.clamp(var13 * this.value / Math.max(this.color.w, TEXT_23), TEXT_24, 1.0F);
         float var14 = Math.max(var1.getBbWidth(), var13 * TEXT_25);
         var5 = 1.0F;
         var4 = 1.0F;
         var7 = 0.0F;
         var6 = 0.0F;

         for (int var15 = 0; var15 < 8; var15++) {
            this.color
               .set(
                  var10 + ((var15 & 1) == 0 ? -var14 : var14),
                  var11 + ((var15 & 2) == 0 ? -var13 * TEXT_26 : var13 * TEXT_27),
                  var12 + ((var15 & 4) == 0 ? -var14 : var14),
                  1.0F
               )
               .mul(this.matrix);
            if (this.color.w <= TEXT_28) {
               var5 = 0.0F;
               var4 = 0.0F;
               var7 = 1.0F;
               var6 = 1.0F;
               break;
            }

            float var16 = this.color.x / this.color.w * TEXT_29 + TEXT_30;
            float var17 = this.color.y / this.color.w * TEXT_31 + TEXT_32;
            var4 = Math.min(var4, var16);
            var5 = Math.min(var5, var17);
            var6 = Math.max(var6, var16);
            var7 = Math.max(var7, var17);
         }
      }

      int var18 = Math.clamp((int)Math.round(-Math.log(var8) / Math.log(TEXT_33) * TEXT_34), 0, 250);
      int var19 = var18 / 50;
      int var20 = Math.min(5, (var18 + 49) / 50);

      for (int var21 = var19; var21 <= var20; var21++) {
         this.counts[var3] = this.counts[var3] | 1 << var21;
         float[] var22 = this.values[var3][var21];
         var22[0] = Math.min(var22[0], var4);
         var22[1] = Math.min(var22[1], var5);
         var22[2] = Math.max(var22[2], var6);
         var22[3] = Math.max(var22[3], var7);
      }

      return var18;
   }

   public boolean shouldRender(Entity var1, EntityEspStyle var2) {
      if (var1 == null || var2 == null || !this.shouldRender(var2)) {
         return false;
      } else if (!var1.isAlive() && !(var1 instanceof ItemEntity)) {
         return false;
      } else if (!this.isFirstPersonSelf(var1) && !this.isNearCamera(var1)) {
         Entity var3 = mc.getCameraEntity();
         return var3 != null && var1.distanceToSqr(var3) <= TEXT_19;
      } else {
         return false;
      }
   }

   private void updateBlurUniforms(CommandEncoder var1, int var2, int var3, float var4) {
      GpuBuffer var5 = this.buffer5;
      GpuBuffer var6 = this.buffer6;
      this.buffer5 = this.getOrCreateBuffer(this.buffer5, 48, TEXT_53);
      this.buffer6 = this.getOrCreateBuffer(this.buffer6, 48, ENTITYESPMODELBLURVERTICALUNIFORMS);
      boolean var7 = var5 != this.buffer5 || var6 != this.buffer6 || this.count6 != var2 || this.count7 != var3 || Float.compare(this.value4, var4) != 0;
      if (var7) {
         float var8 = Math.max(var4, 1.0F) * TEXT_54;
         float var9 = Math.max(Math.max(var4, 1.0F) * TEXT_55, 1.0F);
         float[] var10 = new float[6];
         var10[0] = 1.0F;
         float var11 = 1.0F;

         for (int var12 = 1; var12 < var10.length; var12++) {
            float var13 = var8 * var12;
            var10[var12] = (float)Math.exp(-(var13 * var13) / (2.0F * var9 * var9));
            var11 += var10[var12] * 2.0F;
         }

         for (int var17 = 0; var17 < var10.length; var17++) {
            var10[var17] /= var11;
         }

         MemoryStack var18 = MemoryStack.stackPush();

         try {
            ByteBuffer var19 = Std140Builder.onStack(var18, 48)
               .putVec2(1.0F / var2, 1.0F / var3)
               .putVec2(1.0F, 0.0F)
               .putVec4(var8, var10[0], var10[1], var10[2])
               .putVec4(var10[3], var10[4], var10[5], 0.0F)
               .get();
            var1.writeToBuffer(this.buffer5.slice(), var19);
            ByteBuffer var14 = Std140Builder.onStack(var18, 48)
               .putVec2(1.0F / var2, 1.0F / var3)
               .putVec2(0.0F, 1.0F)
               .putVec4(var8, var10[0], var10[1], var10[2])
               .putVec4(var10[3], var10[4], var10[5], 0.0F)
               .get();
            var1.writeToBuffer(this.buffer6.slice(), var14);
         } catch (Throwable var16) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var15) {
                  var16.addSuppressed(var15);
               }
            }

            throw var16;
         }

         if (var18 != null) {
            var18.close();
         }

         this.count6 = var2;
         this.count7 = var3;
         this.value4 = var4;
      }
   }

   public int encodeStyle(EntityEspStyle var1) {
      if (var1 == null) {
         return 0;
      }

      int var2 = this.entityEspStyleList.indexOf(var1);
      return var2 < 0 ? 0 : TEXT_20 | var2 + 1 << 16;
   }

   private boolean needsGlow(EntityEspStyle var1) {
      return var1.getMultiChoiceSetting2().matchesOption(DYMCHATAYA_AURA2) || var1.getMultiChoiceSetting2().matchesOption(ENERGOPOTOK2) || var1.getCheckboxSetting9().getValue();
   }

   private void drawTexture(CommandEncoder var1, GpuTextureView var2, TextureTarget var3, int var4) {
      GpuTextureView var5 = var3.getColorTextureView();
      if (var5 != null && !var5.isClosed()) {
         GpuBuffer var6 = null;

         try {
            MemoryStack var7 = MemoryStack.stackPush();

            try {
               ByteBuffer var8 = Std140Builder.onStack(var7, 16)
                  .putVec4((var4 >> 16 & 0xFF) / TEXT_15, (var4 >> 8 & 0xFF) / TEXT_16, (var4 & 0xFF) / TEXT_17, (var4 >>> 24 & 0xFF) / TEXT_18)
                  .get();
               var6 = RenderSystem.getDevice().createBuffer(() -> ENTITYESPPREVIEWMASKUNIFORMS, 128, var8);
               RenderPass var9 = var1.createRenderPass(() -> ENTITYESPPREVIEWMASK, var5, Optional.of(new Vector4f(0.0F)));

               try {
                  var9.setPipeline(pipeline3);
                  var9.bindTexture(INSAMPLER3, var2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var9.setUniform(PREVIEWMASK, var6);
                  var9.draw(3, 1, 0, 0);
               } catch (Throwable var20) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                     }
                  }

                  throw var20;
               }

               if (var9 != null) {
                  var9.close();
               }
            } catch (Throwable var21) {
               if (var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var18) {
                     var21.addSuppressed(var18);
                  }
               }

               throw var21;
            }

            if (var7 != null) {
               var7.close();
            }
         } finally {
            if (var6 != null) {
               var6.close();
            }
         }
      }
   }

   private void clear() {
      this.byteBuffer.clear().limit(0);
      this.count6 = -1;
      this.count7 = -1;
      this.value4 = Float.NaN;
      this.count8 = -1;
      this.count9 = -1;
      this.value5 = Float.NaN;
   }

   private void updateGlowBuffers(CommandEncoder var1, int var2, int var3, float var4) {
      GpuBuffer var5 = this.buffer2;
      GpuBuffer var6 = this.buffer3;
      this.buffer2 = this.getOrCreateBuffer(this.buffer2, 48, ENTITYESPGLOWHORIZONTAL);
      this.buffer3 = this.getOrCreateBuffer(this.buffer3, 48, ENTITYESPGLOWVERTICAL);
      if (var5 != this.buffer2 || var6 != this.buffer3 || this.count != var2 || this.count2 != var3 || Float.compare(this.value2, var4) != 0) {
         float[] var7 = new float[9];
         var7[0] = 1.0F;
         float var8 = 1.0F;

         for (int var9 = 1; var9 < var7.length; var9++) {
            var7[var9] = (float)Math.exp(-var9 * var9 / (2.0F * var4 * var4));
            var8 += var7[var9] * 2.0F;
         }

         for (int var22 = 0; var22 < var7.length; var22++) {
            var7[var22] /= var8;
         }

         float var23 = var7[1] + var7[2];
         float var10 = var7[3] + var7[4];
         float var11 = var7[5] + var7[6];
         float var12 = var7[7] + var7[8];
         float var13 = 1.0F + var7[2] / Math.max(var23, value7);
         float var14 = TEXT_50 + var7[4] / Math.max(var10, value8);
         float var15 = TEXT_51 + var7[6] / Math.max(var11, value9);
         float var16 = TEXT_52 + var7[8] / Math.max(var12, value10);
         MemoryStack var17 = MemoryStack.stackPush();

         try {
            ByteBuffer var18 = Std140Builder.onStack(var17, 48)
               .putVec4(1.0F / var2, 0.0F, var7[0], 0.0F)
               .putVec4(var13, var23, var14, var10)
               .putVec4(var15, var11, var16, var12)
               .get();
            ByteBuffer var19 = Std140Builder.onStack(var17, 48)
               .putVec4(0.0F, 1.0F / var3, var7[0], 0.0F)
               .putVec4(var13, var23, var14, var10)
               .putVec4(var15, var11, var16, var12)
               .get();
            var1.writeToBuffer(this.buffer2.slice(), var18);
            var1.writeToBuffer(this.buffer3.slice(), var19);
         } catch (Throwable var21) {
            if (var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var17 != null) {
            var17.close();
         }

         this.count = var2;
         this.count2 = var3;
         this.value2 = var4;
      }
   }

   private void ensureTargets(int var1, int var2) {
      if (this.textureTarget5 == null || this.textureTarget6 == null) {
         this.textureTarget5 = new TextureTarget(ENTITY_ESP_PREVIEW2, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.textureTarget6 = new TextureTarget(ENTITY_ESP_PREVIEW3, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget5.width != var1 || this.textureTarget5.height != var2) {
         this.textureTarget5.resize(var1, var2);
         this.textureTarget6.resize(var1, var2);
         this.clear();
      }
   }

   private boolean isFirstPersonSelf(Entity var1) {
      return (var1 == mc.player || var1 == mc.getCameraEntity()) && mc.options.getCameraType().isFirstPerson();
   }

   private void renderBlur(CommandEncoder var1, RenderTarget var2, RenderTarget var3, GpuBuffer var4) {
      GpuTextureView var5 = var2.getColorTextureView();
      GpuTextureView var6 = var3.getColorTextureView();
      if (var5 != null && !var5.isClosed() && var6 != null && !var6.isClosed()) {
         RenderPass var7 = var1.createRenderPass(() -> ENTITYESPMODELBLUR, var6, Optional.of(new Vector4f(0.0F)));

         try {
            var7.setPipeline(pipeline4);
            var7.bindTexture(INSAMPLER8, var5, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var7.setUniform(ESPBLUR, var4);
            var7.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private void updateMatrix() {
      if (!this.enabled5) {
         Camera var1 = mc.gameRenderer.mainCamera();
         this.matrix = var1.isInitialized() ? var1.getViewRotationProjectionMatrix(new Matrix4f()) : null;
         if (this.matrix != null) {
            float var2 = this.matrix.m01();
            float var3 = this.matrix.m11();
            float var4 = this.matrix.m21();
            this.value = (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4) * mc.gameRenderer.mainRenderTarget().height / TEXT_59;
         } else {
            this.value = 1.0F;
         }

         Arrays.fill(this.counts, 0);

         for (float[][] var5 : this.values) {
            for (float[] var9 : var5) {
               var9[0] = var9[1] = 1.0F;
               var9[2] = var9[3] = 0.0F;
            }
         }

         this.count3 = 0;
         this.enabled2 = false;
         this.enabled5 = true;
         this.enabled3 = false;
         this.enabled4 = false;
         this.enabled6 = false;
         this.enabled7 = false;
         Arrays.fill(this.enableds, false);
         this.value3 = 0.0F;
         this.count4 = -1;
         this.count5 = 1;
      }
   }

   public boolean isReady() {
      return mc.player != null && mc.level != null && this.hasActiveStyle();
   }

   public EntityEspSurfaceRenderer(Function<Entity, EntityEspStyle> var1, Supplier<? extends Collection<EntityEspStyle>> var2) {
      this.function = var1;
      this.supplier = var2;
      this.entityEspStyleList = List.copyOf((Collection<? extends EntityEspStyle>)var2.get());
      this.enableds = new boolean[this.entityEspStyleList.size()];
      this.counts = new int[this.entityEspStyleList.size()];
      this.values = new float[this.entityEspStyleList.size()][6][4];
   }

   private int getOutlineColor(EntityEspStyle var1) {
      return var1.getCheckboxSetting5().getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : var1.getColorSetting2().getValue();
   }

   private void copyTexture(RenderTarget var1, RenderTarget var2, float var3) {
      GpuTextureView var4 = var1.getColorTextureView();
      GpuTextureView var5 = var2.getColorTextureView();
      if (var4 != null && !var4.isClosed() && var5 != null && !var5.isClosed()) {
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         this.updateOutlineUniforms(var6, var1.width, var1.height, var3);
         RenderPass var7 = var6.createRenderPass(() -> ENTITYESPMODELOUTLINE, var5, Optional.empty());

         try {
            var7.setPipeline(pipeline14);
            var7.bindTexture(INSAMPLER7, var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var7.setUniform(ESPGLOW, this.buffer8);
            var7.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   public boolean renderGlow(RenderTarget var1, RenderTarget var2) {
      if (this.enabled6 && var1 != null && var2 != null && var1.getColorTextureView() != null && var2.getColorTextureView() != null) {
         float var3 = this.value3;
         int var4 = this.count4;
         int var5 = this.count5;
         boolean var6 = this.enabled7;

         try {
            if (var6) {
               this.blitTextures(var1, var2, var3, var4, var5, false);
            }

            for (int var7 = 0; var7 < this.enableds.length; var7++) {
               if (this.enableds[var7]) {
                  EntityEspStyle var8 = this.entityEspStyleList.get(var7);
                  if (var8.getCheckboxSetting7().getValue() || var8.getCheckboxSetting8().getValue()) {
                     this.ensureTarget(var1, var8, var7);
                     float var9 = var8.getCheckboxSetting7().getValue() ? var8.getSliderSetting2().getValue() : 0.0F;
                     if (var8.getCheckboxSetting8().getValue()) {
                        this.blurTarget(var1, var2, var7, var9, var8);
                     } else {
                        this.copyTexture(this.textureTarget2, var2, var9);
                     }
                  }
               }
            }

            return true;
         } finally {
            this.reset();
         }
      } else {
         this.reset();
         return false;
      }
   }

   @Override
   public void close() {
      this.reset();
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      this.enabled = false;
      if (this.textureTarget7 != null) {
         this.textureTarget7.destroyBuffers();
         this.textureTarget7 = null;
      }

      if (this.buffer4 != null) {
         this.buffer4.close();
         this.buffer4 = null;
      }

      if (this.textureTarget9 != null) {
         this.textureTarget9.destroyBuffers();
         this.textureTarget9 = null;
      }

      if (this.buffer11 != null) {
         this.buffer11.close();
         this.buffer11 = null;
      }

      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
         this.textureTarget2 = null;
      }

      if (this.buffer != null) {
         this.buffer.close();
         this.buffer = null;
      }

      if (this.buffer10 != null) {
         this.buffer10.close();
         this.buffer10 = null;
      }

      if (this.textureTarget8 != null) {
         this.textureTarget8.destroyBuffers();
         this.textureTarget8 = null;
      }

      if (this.textureTarget3 != null) {
         this.textureTarget3.destroyBuffers();
         this.textureTarget3 = null;
      }

      if (this.textureTarget4 != null) {
         this.textureTarget4.destroyBuffers();
         this.textureTarget4 = null;
      }

      for (int var1 = 0; var1 < this.textureTargets.length; var1++) {
         for (int var2 = 0; var2 < this.textureTargets[var1].length; var2++) {
            if (this.textureTargets[var1][var2] != null) {
               this.textureTargets[var1][var2].destroyBuffers();
            }

            if (this.textureTargets2[var1][var2] != null) {
               this.textureTargets2[var1][var2].destroyBuffers();
            }

            this.textureTargets[var1][var2] = null;
            this.textureTargets2[var1][var2] = null;
         }
      }

      if (this.buffer2 != null) {
         this.buffer2.close();
         this.buffer2 = null;
      }

      if (this.buffer3 != null) {
         this.buffer3.close();
         this.buffer3 = null;
      }

      if (this.textureTarget5 != null) {
         this.textureTarget5.destroyBuffers();
         this.textureTarget5 = null;
      }

      if (this.textureTarget6 != null) {
         this.textureTarget6.destroyBuffers();
         this.textureTarget6 = null;
      }

      if (this.buffer5 != null) {
         this.buffer5.close();
         this.buffer5 = null;
      }

      if (this.buffer6 != null) {
         this.buffer6.close();
         this.buffer6 = null;
      }

      if (this.buffer7 != null) {
         this.buffer7.close();
         this.buffer7 = null;
      }

      if (this.buffer8 != null) {
         this.buffer8.close();
         this.buffer8 = null;
      }

      if (this.buffer9 != null) {
         this.buffer9.close();
         this.buffer9 = null;
      }

      this.clear();
   }

   private void copyPreview(CommandEncoder var1, GpuTextureView var2, TextureTarget var3) {
      GpuTextureView var4 = var3.getColorTextureView();
      if (var4 != null && !var4.isClosed()) {
         RenderPass var5 = var1.createRenderPass(() -> ENTITYESPPREVIEWCOPY, var4, Optional.of(new Vector4f(0.0F)));

         try {
            var5.setPipeline(pipeline2);
            var5.bindTexture(INSAMPLER2, var2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var5.draw(3, 1, 0, 0);
         } catch (Throwable var9) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var5 != null) {
            var5.close();
         }
      }
   }

   private void renderPreviewTexture(CommandEncoder var1, GpuTextureView var2, Matrix4f var3, float var4, int var5, int var6) {
      if (var2 != null && !var2.isClosed() && var3 != null) {
         if (this.textureTarget7 == null) {
            this.textureTarget7 = new TextureTarget(ENTITY_ESP_PREVIEW, var5, var6, false, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget7.width != var5 || this.textureTarget7.height != var6) {
            this.textureTarget7.resize(var5, var6);
         }

         this.buffer4 = this.getOrCreateBuffer(this.buffer4, 80, ENTITYESPPREVIEWSURFACE);
         MemoryStack var7 = MemoryStack.stackPush();

         try {
            ByteBuffer var8 = Std140Builder.onStack(var7, 80).putMat4f(var3).putVec4(var4, 0.0F, 0.0F, 0.0F).get();
            var1.writeToBuffer(this.buffer4.slice(), var8);
         } catch (Throwable var13) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var11) {
                  var13.addSuppressed(var11);
               }
            }

            throw var13;
         }

         if (var7 != null) {
            var7.close();
         }

         RenderPass var14 = var1.createRenderPass(() -> ENTITYESPPREVIEWSURFACE2, this.textureTarget7.getColorTextureView(), Optional.empty());

         try {
            var14.setPipeline(pipeline12);
            var14.setUniform(PREVIEWSURFACE, this.buffer4);
            var14.bindTexture(DEPTHSAMPLER, var2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.bindTexture(MASKSAMPLER, this.textureTarget5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var12) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var10) {
                  var12.addSuppressed(var10);
               }
            }

            throw var12;
         }

         if (var14 != null) {
            var14.close();
         }

         this.enabled = true;
      }
   }

   private void ensureTarget(RenderTarget var1, EntityEspStyle var2, int var3) {
      if (this.textureTarget2 == null) {
         this.textureTarget2 = new TextureTarget(ENTITY_ESP_CATEGORY, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget2.width != var1.width || this.textureTarget2.height != var1.height) {
         this.textureTarget2.resize(var1.width, var1.height);
      }

      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      this.buffer = this.getOrCreateBuffer(this.buffer, 32, ENTITYESPCATEGORYMASK);
      int var5 = this.getOutlineColor(var2);
      MemoryStack var6 = MemoryStack.stackPush();

      try {
         ByteBuffer var7 = Std140Builder.onStack(var6, 32)
            .putVec4(getColorChannel(var5, 16), getColorChannel(var5, 8), getColorChannel(var5, 0), 1.0F)
            .putVec4(var3 + 1, 0.0F, 0.0F, 0.0F)
            .get();
         var4.writeToBuffer(this.buffer.slice(), var7);
      } catch (Throwable var12) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (var6 != null) {
         var6.close();
      }

      RenderPass var13 = var4.createRenderPass(() -> ENTITYESPCATEGORYMASK2, this.textureTarget2.getColorTextureView(), Optional.empty());

      try {
         var13.setPipeline(pipeline);
         var13.bindTexture(INSAMPLER4, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var13.setUniform(CATEGORYMASK, this.buffer);
         var13.draw(3, 1, 0, 0);
      } catch (Throwable var11) {
         if (var13 != null) {
            try {
               var13.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }
         }

         throw var11;
      }

      if (var13 != null) {
         var13.close();
      }
   }

   private static RenderPipeline createPipeline(String var0) {
      return PipelineBuilder.create()
         .withLocation(var0 + "")
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(var0))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(GpuFormat.RGBA16_FLOAT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(INSAMPLER)
         .build2();
   }

   private void composite(RenderTarget var1, RenderTarget var2, RenderTarget var3, boolean var4) {
      CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
      GpuTextureView var6 = var2.getColorTextureView();
      GpuTextureView var7 = var1.getColorTextureView();
      GpuTextureView var8 = var3.getColorTextureView();
      RenderPass var9 = var5.createRenderPass(() -> ENTITYESPMODELGLOW, var6, Optional.empty());

      try {
         var9.setPipeline(var4 ? pipeline8 : pipeline5);
         var9.bindTexture(BLOOMSAMPLER, var8, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var9.bindTexture(MASKSAMPLER4, var7, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var9.setUniform(ESPOUTERGLOW2, this.buffer7);
         var9.draw(3, 1, 0, 0);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private boolean isNearCamera(Entity var1) {
      Vec3 var2 = mc.gameRenderer.mainCamera().position();
      return var1.getBoundingBox().inflate(TEXT_58).contains(var2);
   }

   private void updateOutlineUniforms(CommandEncoder var1, int var2, int var3, float var4) {
      GpuBuffer var5 = this.buffer8;
      this.buffer8 = this.getOrCreateBuffer(this.buffer8, 96, ENTITYESPMODELOUTLINEUNIFORMS);
      boolean var6 = var5 != this.buffer8 || this.count8 != var2 || this.count9 != var3 || Float.compare(this.value5, var4) != 0;
      if (var6) {
         MemoryStack var7 = MemoryStack.stackPush();

         try {
            ByteBuffer var8 = Std140Builder.onStack(var7, 96)
               .putVec4(0.0F, 0.0F, var4, 0.0F)
               .putVec4(1.0F, TEXT_57, 2.0F, 0.0F)
               .putVec4(1.0F, 1.0F, 1.0F, 1.0F)
               .putVec4(1.0F, 1.0F, 1.0F, 1.0F)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .putVec2(var2, var3)
               .get();
            var1.writeToBuffer(this.buffer8.slice(), var8);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }

         this.count8 = var2;
         this.count9 = var3;
         this.value5 = var4;
      }
   }

   private GpuBuffer getOrCreateBuffer(GpuBuffer var1, int var2, String var3) {
      return var1 != null && !var1.isClosed() ? var1 : RenderSystem.getDevice().createBuffer(() -> var3, 136, var2);
   }

   private void reset() {
      this.matrix = null;
      Arrays.fill(this.counts, 0);
      this.count3 = 0;
      this.enabled2 = false;
      this.enabled5 = false;
      this.enabled3 = false;
      this.enabled4 = false;
      this.enabled6 = false;
      this.enabled7 = false;
      Arrays.fill(this.enableds, false);
      this.value3 = 0.0F;
      this.count4 = -1;
      this.count5 = 1;
   }

   public void draw(PreparedRenderType var1, GpuBuffer var2, GpuBuffer var3, IndexType var4, int var5, int var6, int var7) {
      if (this.enabled4) {
         this.renderGlowSurface(var1, var2, var3, var4, var5, var6, var7);
      }

      if (this.enabled7 && (this.count5 == 2 || this.count5 == 3)) {
         if (!this.enabled2) {
            this.renderAnchors();
         }

         RenderTarget var8 = mc.gameRenderer.mainRenderTarget();
         if (this.textureTarget8 == null) {
            this.textureTarget8 = new TextureTarget(ENTITYESPSURFACE, var8.width, var8.height, true, GpuFormat.RGBA8_UNORM);
         } else if (this.textureTarget8.width != var8.width || this.textureTarget8.height != var8.height) {
            this.textureTarget8.resize(var8.width, var8.height);
            this.enabled2 = false;
         }

         GpuTextureView var9 = this.textureTarget8.getColorTextureView();
         GpuTextureView var10 = this.textureTarget8.getDepthTextureView();
         if (var9 != null && !var9.isClosed() && var10 != null && !var10.isClosed()) {
            RenderPass var11 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> ENTITYESPSURFACE2,
                  var9,
                  this.enabled2 ? Optional.empty() : Optional.of(new Vector4f(0.0F)),
                  var10,
                  this.enabled2 ? OptionalDouble.empty() : OptionalDouble.of(0.0)
               );

            try {
               var11.setPipeline(pipeline16);
               ScissorState var12 = var1.scissorState();
               if (var12.enabled()) {
                  var11.enableScissor(var12.x(), var12.y(), var12.width(), var12.height());
               }

               RenderSystem.bindDefaultUniforms(var11);
               var11.setUniform(DYNAMICTRANSFORMS, var1.dynamicTransforms());
               var11.setUniform(ESPSURFACEANCHORS, this.buffer10);
               var11.setVertexBuffer(0, var2.slice());
               var11.setIndexBuffer(var3, var4);
               var1.textures().forEach(var1x -> var11.bindTexture(var1x.name(), var1x.textureView(), var1x.sampler()));
               var11.drawIndexed(var7, 1, var6, var5, 0);
            } catch (Throwable var15) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (var11 != null) {
               var11.close();
            }

            this.enabled2 = true;
         }
      }
   }

   public boolean getEnabled6() {
      return this.enabled6;
   }

   private void blitTextures(RenderTarget var1, RenderTarget var2, float var3, int var4, int var5, boolean var6) {
      if (!(var3 <= TEXT_35)) {
         GpuTextureView var7 = var1.getColorTextureView();
         GpuTextureView var8 = var2.getColorTextureView();
         if (var7 != null && !var7.isClosed() && var8 != null && !var8.isClosed()) {
            CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
            GpuTextureView var10 = var7;
            if (var5 == 4) {
               int var11 = Math.max(1, var2.width / 2);
               int var12 = Math.max(1, var2.height / 2);
               this.ensureSurfaceTargets(var11, var12);
               this.updateBlurUniforms(var9, var11, var12, TEXT_36);
               this.renderBlur(var9, var2, this.textureTarget3, this.buffer5);
               this.renderBlur(var9, this.textureTarget3, this.textureTarget4, this.buffer6);
               var10 = this.textureTarget4.getColorTextureView();
               if (var10 == null || var10.isClosed()) {
                  return;
               }
            }

            this.buffer9 = this.getOrCreateBuffer(this.buffer9, 80, ENTITYESPMODELFILLUNIFORMS);
            GpuTextureView var22 = !var6 && this.enabled2 && this.textureTarget8 != null ? this.textureTarget8.getColorTextureView() : null;
            boolean var23 = var22 != null && !var22.isClosed();
            MemoryStack var13 = MemoryStack.stackPush();

            try {
               float var14 = getColorChannel(var4, 16);
               float var15 = getColorChannel(var4, 8);
               float var16 = getColorChannel(var4, 0);
               Std140Builder var17 = Std140Builder.onStack(var13, 80)
                  .putVec4(Math.clamp(var3, 0.0F, 1.0F), var6 ? 0.0F : 1.0F, 0.0F, var5)
                  .putVec4(var14, var15, var16, 1.0F)
                  .putVec4(var14, var15, var16, 1.0F)
                  .putVec4(var14, var15, var16, 1.0F)
                  .putVec4(var1.width, var1.height, var23 ? 1.0F : 0.0F, (float)(System.currentTimeMillis() % TEXT_37) / TEXT_38);
               var9.writeToBuffer(this.buffer9.slice(), var17.get());
            } catch (Throwable var21) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                  }
               }

               throw var21;
            }

            if (var13 != null) {
               var13.close();
            }

            RenderPass var24 = var9.createRenderPass(() -> ENTITYESPMODELFILL, var8, Optional.empty());

            try {
               var24.setPipeline(pipeline15);
               var24.bindTexture(MASKSAMPLER2, var7, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var24.bindTexture(SCENESAMPLER, var10, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var24.bindTexture(SURFACESAMPLER, var23 ? var22 : var7, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var24.setUniform(ESPCHAMSFILL, this.buffer9);
               var24.draw(3, 1, 0, 0);
            } catch (Throwable var20) {
               if (var24 != null) {
                  try {
                     var24.close();
                  } catch (Throwable var18) {
                     var20.addSuppressed(var18);
                  }
               }

               throw var20;
            }

            if (var24 != null) {
               var24.close();
            }
         }
      }
   }

   private void renderSurface(RenderTarget var1, RenderTarget var2, float var3, float var4, float var5, EntityEspStyle var6, boolean var7) {
      TextureTarget var8 = this.renderSurface(var1, var2, var3, var4, var5, var6, var7, var1, -1, -1, null);
      if (var8 != null) {
         this.composite(var1, var2, var8, var7);
      }
   }

   private void ensureSurfaceTargets(int var1, int var2) {
      if (this.textureTarget3 == null || this.textureTarget4 == null) {
         this.textureTarget3 = new TextureTarget(ENTITY_ESP_MODEL, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.textureTarget4 = new TextureTarget(ENTITY_ESP_MODEL2, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.clear();
      } else if (this.textureTarget3.width != var1 || this.textureTarget3.height != var2) {
         this.textureTarget3.resize(var1, var2);
         this.textureTarget4.resize(var1, var2);
         this.clear();
      }
   }

   private TextureTarget renderSurface(
      RenderTarget var1,
      RenderTarget var2,
      float var3,
      float var4,
      float var5,
      EntityEspStyle var6,
      boolean var7,
      RenderTarget var8,
      int var9,
      int var10,
      float[] var11
   ) {
      GpuTextureView var12 = var1.getColorTextureView();
      GpuTextureView var13 = var2.getColorTextureView();
      if (var12 != null && !var12.isClosed() && var13 != null && !var13.isClosed()) {
         var3 = Math.clamp(var3, var7 ? 1.0F : TEXT_42, TEXT_43);
         int var14 = var3 > TEXT_44 ? 2 : (var3 > TEXT_45 ? 1 : 0);
         this.createTargets(var1.width, var1.height, var14, var7);
         TextureTarget[] var15 = this.textureTargets[var7 ? 1 : 0];
         TextureTarget var16 = this.textureTargets2[var7 ? 1 : 0][var14];
         GpuTextureView var17 = var15[0].getColorTextureView();
         CommandEncoder var18 = RenderSystem.getDevice().createCommandEncoder();
         float var19 = 2 << var14;
         float var20 = var14 == 2 ? TEXT_46 : (var14 == 1 ? TEXT_47 : 0.0F);
         float var21 = (float)Math.sqrt(Math.max(var7 ? TEXT_48 : value6, (var3 * var3 * TEXT_49 - var20) / (var19 * var19)));
         this.updateGlowBuffers(var18, var15[var14].width, var15[var14].height, var21);
         this.updateModelGlow(var18, var1.width, var1.height, var4, var5, var6, var7, var9, var10, Math.min(1.0F, var3));
         RenderPass var22 = var18.createRenderPass(() -> ENTITYESPMODELMASK, var17, var11 != null ? Optional.of(new Vector4f(0.0F)) : Optional.empty());

         try {
            var22.setPipeline(pipeline6);
            var22.bindTexture(MASKSAMPLER3, var12, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var22.bindTexture(RADIUSSAMPLER, var8.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            GpuTextureView var23 = var7 ? (this.enabled ? this.textureTarget7.getColorTextureView() : var12) : (this.enabled3 ? this.textureTarget9.getColorTextureView() : var12);
            var22.bindTexture(SURFACESAMPLER2, var23, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var22.setUniform(ESPOUTERGLOW, this.buffer7);
            this.copyRegion(var22, var15[0], var11);
            var22.draw(3, 1, 0, 0);
         } catch (Throwable var26) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var25) {
                  var26.addSuppressed(var25);
               }
            }

            throw var26;
         }

         if (var22 != null) {
            var22.close();
         }

         for (int var28 = 1; var28 <= var14; var28++) {
            this.applyGlow(var18, var15[var28 - 1], var15[var28], pipeline10, null, var11);
         }

         this.applyGlow(var18, var15[var14], var16, pipeline9, this.buffer2, var11);
         this.applyGlow(var18, var16, var15[var14], pipeline9, this.buffer3, var11);

         for (int var29 = var14 - 1; var29 >= 0; var29--) {
            this.applyGlow(var18, var15[var29 + 1], var15[var29], pipeline11, null, var11);
         }

         return var15[0];
      } else {
         return null;
      }
   }

   private void applyGlow(CommandEncoder var1, RenderTarget var2, RenderTarget var3, RenderPipeline var4, GpuBuffer var5, float[] var6) {
      RenderPass var7 = var1.createRenderPass(() -> ENTITYESPGLOWFILTER, var3.getColorTextureView(), var6 != null ? Optional.of(new Vector4f(0.0F)) : Optional.empty());

      try {
         var7.setPipeline(var4);
         var7.bindTexture(INSAMPLER6, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         if (var5 != null) {
            var7.setUniform(GLOWBLUR, var5);
         }

         this.copyRegion(var7, var3, var6);
         var7.draw(3, 1, 0, 0);
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   public boolean renderStyle(RenderTarget var1, RenderTarget var2, EntityEspStyle var3) {
      this.enabled = false;
      if (var3 == null || !this.hasEnabledOption(var3)) {
         return false;
      }

      if (var1 != null && var2 != null && var1.getColorTextureView() != null && var2.getColorTextureView() != null) {
         if (var3.getCheckboxSetting6().getValue()) {
            this.blitTextures(var1, var2, var3.getSliderSetting().getValue(), this.getStyleColor(var3), this.getStyleId(var3), true);
         }

         if (var3.getCheckboxSetting7().getValue() || var3.getCheckboxSetting8().getValue()) {
            if (var3.getCheckboxSetting8().getValue()) {
               this.renderSurface(var1, var2, var3.getSliderSetting3().getValue(), var3.getSliderSetting4().getValue(), var3.getCheckboxSetting7().getValue() ? var3.getSliderSetting2().getValue() : 0.0F, var3, true);
            } else {
               this.copyTexture(var1, var2, var3.getSliderSetting2().getValue());
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void render() {
      this.reset();
   }

   private void updateModelGlow(
      CommandEncoder var1, int var2, int var3, float var4, float var5, EntityEspStyle var6, boolean var7, int var8, int var9, float var10
   ) {
      GpuBuffer var11 = this.buffer7;
      this.buffer7 = this.getOrCreateBuffer(this.buffer7, 144, ENTITYESPMODELGLOWUNIFORMS);
      int var12 = var6.getMultiChoiceSetting2().matchesOption(ENERGOPOTOK) ? 3 : (var6.getMultiChoiceSetting2().matchesOption(DYMCHATAYA_AURA) ? 2 : (var6.getMultiChoiceSetting2().matchesOption(MYAGKIY_NEON) ? 1 : 0));
      boolean var13 = var6.getCheckboxSetting9().getValue();
      boolean var14 = var6.getCheckboxSetting5().getValue();
      int var15 = var14 ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : var6.getColorSetting3().getValue();
      int var16 = var14 ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : var6.getColorSetting4().getValue();
      int var17 = this.getOutlineColor(var6);
      float var18 = var6.getSliderSetting9().getValue();
      float var19 = var6.getSliderSetting13().getValue();
      float var20 = var6.getSliderSetting10().getValue();
      float var21 = (var12 != 2 || !(var18 > 0.0F)) && (var12 != 3 || !(var20 > 0.0F)) && (!var13 || !(var19 > 0.0F))
         ? 0.0F
         : (float)(System.nanoTime() - this.time) / value11;
      MemoryStack var22 = MemoryStack.stackPush();

      label116: {
         try {
            ByteBuffer var23 = Std140Builder.onStack(var22, 144)
               .putVec4(var6.getSliderSetting5().getValue(), 2.0F, TEXT_56, var4)
               .putVec4(getColorChannel(var15, 16), getColorChannel(var15, 8), getColorChannel(var15, 0), getColorChannel(var15, 24))
               .putVec4(getColorChannel(var16, 16), getColorChannel(var16, 8), getColorChannel(var16, 0), getColorChannel(var16, 24))
               .putVec4(getColorChannel(var17, 16), getColorChannel(var17, 8), getColorChannel(var17, 0), 1.0F)
               .putVec4(var2, var3, var5, (var7 ? !this.enabled : !this.enabled3) ? 0.0F : 1.0F)
               .putVec4(var12, var6.getSliderSetting6().getValue(), var21, var18)
               .putVec4(var6.getSliderSetting8().getValue(), var6.getSliderSetting7().getValue(), var13 ? 1.0F : 0.0F, var19)
               .putVec4(var20, var6.getSliderSetting11().getValue(), var6.getSliderSetting12().getValue(), var7 ? 1.0F : 0.0F)
               .putVec4(var8, var8 >= 0 ? 1.0F : 0.0F, var10, var9 + 1)
               .get();
            if (var11 == this.buffer7 && this.byteBuffer.equals(var23)) {
               break label116;
            }

            this.byteBuffer.clear().put(var23).flip();
            var23.rewind();
            var1.writeToBuffer(this.buffer7.slice(), var23);
         } catch (Throwable var26) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var25) {
                  var26.addSuppressed(var25);
               }
            }

            throw var26;
         }

         if (var22 != null) {
            var22.close();
         }

         return;
      }

      if (var22 != null) {
         var22.close();
      }
   }

   private void renderAnchors() {
      this.buffer10 = this.getOrCreateBuffer(this.buffer10, 1056, ENTITYESPSURFACEANCHORS);
      Matrix4f var1 = WorldToScreen.getMatrix();
      Vec3 var2 = mc.gameRenderer.mainCamera().position();
      Vector4f var3 = new Vector4f();
      Vector4f var4 = new Vector4f(0.0F, 1.0F, 0.0F, 0.0F);
      if (var1 != null) {
         var4.mul(var1);
      }

      MemoryStack var5 = MemoryStack.stackPush();

      try {
         Std140Builder var6 = Std140Builder.onStack(var5, 1056)
            .putVec4(var1 == null ? 0.0F : this.count3, mc.gameRenderer.mainRenderTarget().width, mc.gameRenderer.mainRenderTarget().height, 0.0F)
            .putVec4(var4.x, var4.y, var4.z, 0.0F);

         for (int var7 = 0; var7 < 64; var7++) {
            if (var1 != null && var7 < this.count3) {
               double[] var8 = this.amounts[var7];
               var3.set((float)(var8[0] - var2.x), (float)(var8[1] - var2.y), (float)(var8[2] - var2.z), 1.0F).mul(var1);
               var6.putVec4(var3.x, var3.y, var3.z, (float)var8[3]);
            } else {
               var6.putVec4(0.0F, 0.0F, 0.0F, 1.0F);
            }
         }

         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.buffer10.slice(), var6.get());
      } catch (Throwable var10) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private boolean hasActiveStyle() {
      Collection var1 = this.supplier.get();
      if (var1 != null && !var1.isEmpty()) {
         for (EntityEspStyle var3 : (Iterable<EntityEspStyle>) (Iterable) var1) {
            if (this.shouldRender(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean shouldRender() {
      return this.isReady();
   }
}
