package dev.dimasik.client.system;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import dev.dimasik.mixin.RenderPipelinesMixin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class AuraEffectsRenderer implements MinecraftAccess {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK, AuraEffectsRenderer.ICONS_WORLD_RENDER);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK2, AuraEffectsRenderer.ICONS_WORLD_RENDER2);
   private static final Identifier identifier3 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK3, AuraEffectsRenderer.ICONS_WORLD_RENDER3);
   private static final Identifier identifier4 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK4, AuraEffectsRenderer.TEXTURES_TARGETESP_ZENITH);
   private static final Identifier identifier5 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK5, AuraEffectsRenderer.ICONS_WORLD_RENDER4);
   private static final Identifier identifier6 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK6, AuraEffectsRenderer.IMAGES_PARTICLES_BLOOM);
   private static final Identifier identifier7 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK7, AuraEffectsRenderer.IMAGES_PARTICLES_BLOOM2);
   private static final Identifier identifier8 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK8, AuraEffectsRenderer.IMAGES_TARGETESP_GLOW);
   private static final Identifier identifier9 = Identifier.fromNamespaceAndPath(AuraEffectsRenderer.DIMASIK9, AuraEffectsRenderer.TEXTURES_TARGETESP_LIGHTNING);
   private static final RenderPipeline pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER02)
      .build2();
   private static final RenderPipeline pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP2)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.ZENITH_TARGET_ESP))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.ZENITH_TARGET_ESP2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(true)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER03)
      .build2();
   private static final RenderPipeline pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP3)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.ZENITH_TARGET_ESP3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.ZENITH_TARGET_ESP4))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(true)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER04)
      .build2();
   private static final RenderPipeline pipeline4 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP4)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL2))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(true)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline5 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP5)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL4))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(true)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline6 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP6)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS4))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER05)
      .build2();
   private static final RenderPipeline pipeline7 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP7)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL5))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL6))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
      .build2();
   private static final RenderPipeline pipeline8 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP8)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL7))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CRYSTAL8))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
      .build2();
   private static final RenderPipeline pipeline9 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP9)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_ORBIT))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_ORBIT2))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER06)
      .build2();
   private static final RenderPipeline pipeline10 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP10)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_ORBIT3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_ORBIT4))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER07)
      .build2();
   private static final RenderPipeline pipeline11 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP11)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_RING))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_RING2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline12 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP12)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_RING3))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_RING4))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline13 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP13)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CUBE2))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CUBE3))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.OVERLAY)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline14 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP14)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CUBE4))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CUBE5))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .reset()
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline15 = PipelineBuilder.create()
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP15)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.HANDS_FULLSCREEN))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_CUBE6))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withSampler(AuraEffectsRenderer.INSAMPLER3)
      .build2();
   private static final RenderPipeline pipeline16 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP16)
      .withBlend(1.0F, 1.0F)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS5))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS6))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER08)
      .build2();
   private static final RenderPipeline pipeline17 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP17)
      .withBlend(1.0F, 1.0F)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS7))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.DEAD_CHAMS8))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(true)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(AuraEffectsRenderer.SAMPLER09)
      .build2();
   private static final RenderPipeline pipeline18 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP18)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_LIGHTNING2))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_LIGHTNING3))
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final RenderPipeline pipeline19 = PipelineBuilder.create()
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP19)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.HANDS_FULLSCREEN2))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_LIGHTNING4))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
      .withSampler(AuraEffectsRenderer.INSAMPLER4)
      .build2();
   private static final RenderPipeline pipeline20 = PipelineBuilder.create(RenderPipelinesMixin.getPositionColorSnippet())
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP20)
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.DEBUG_LINES)
      .build2();
   private static final RenderPipeline pipeline21 = PipelineBuilder.create(PipelineBuilder.snippet)
      .withLocation(AuraEffectsRenderer.DIMASIK_TARGET_ESP21)
      .withUniform(AuraEffectsRenderer.GLOBALS, UniformType.UNIFORM_BUFFER)
      .withVertexShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_PENTAGRAM))
      .withFragmentShader(IdentifierFactory.getCoreIdentifier(AuraEffectsRenderer.TARGET_ESP_PENTAGRAM2))
      .setCompareOp(CompareOp.ALWAYS_PASS)
      .setEnabled(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build2();
   private static final float TEXT_4 = 0.82F;
   private static final float TEXT_5 = 0.7F;
   private static LivingEntity entity;
   private static float value22;
   private static float value23;
   private static long time12;
   private static String text = "";
   private static final List<Vector3f> vectorList = new ArrayList<>();
   private static final float[][] values = new float[][]{
      {0.0F, AuraEffectsRenderer.TEXT_1111, 0.0F},
      {0.0F, AuraEffectsRenderer.TEXT_1112, 0.0F},
      {1.0F, 0.0F, 0.0F},
      {AuraEffectsRenderer.TEXT_1113, 0.0F, 0.0F},
      {0.0F, 0.0F, 1.0F},
      {0.0F, 0.0F, AuraEffectsRenderer.TEXT_1114}
   };
   private static final int[][] counts = new int[][]{{0, 4, 2}, {0, 3, 4}, {0, 5, 3}, {0, 2, 5}, {1, 2, 4}, {1, 4, 3}, {1, 3, 5}, {1, 5, 2}};
   private static final float[] values2 = new float[]{
      1.0F,
      AuraEffectsRenderer.TEXT_1115,
      AuraEffectsRenderer.TEXT_1116,
      AuraEffectsRenderer.TEXT_1117,
      AuraEffectsRenderer.TEXT_1118,
      AuraEffectsRenderer.TEXT_1119,
      AuraEffectsRenderer.TEXT_1120,
      AuraEffectsRenderer.TEXT_1121
   };
   private static int count6 = AuraEffectsRenderer.count32;
   private static float value24;
   private static float value25;
   private static final List<Vector3f> vectorList2 = new ArrayList<>();
   private static int count7 = AuraEffectsRenderer.count33;
   private static final Random random = new Random();
   private static final List<AuraEffectsRenderer.AuraRingBurst> auraRingBurstList = new ArrayList<>();
   private static long time13;
   private static TextureTarget textureTarget;
   private static final LinkedList<Vec3>[] positionLists = new LinkedList[]{new LinkedList(), new LinkedList(), new LinkedList(), new LinkedList(), new LinkedList()};
   private static final List<AuraEffectsRenderer.AuraParticlePoint> auraParticlePointList = new ArrayList<>();
   private static double amount7;
   private static final long time14 = System.currentTimeMillis();
   private static float value26;
   private static long time15 = System.nanoTime();
   private static long time16;
   private static int count8 = -1;
   private static int count9 = AuraEffectsRenderer.TEXT_1122;
   private static float value27 = AuraEffectsRenderer.TEXT_1123;
   private static String text2 = AuraEffectsRenderer.TYPE_16;
   private static String text3 = AuraEffectsRenderer.TYPE_17;
   private static final double[] amounts = buildCircleTable(true);
   private static final double[] amounts2 = buildCircleTable(false);
   private static final int TEXT_6 = 3;
   private static final int TEXT_7 = 20;
   private static final float TEXT_8 = 1.0F;
   private static final double TEXT_9 = 0.0035;
   private static final double TEXT_10 = 0.1;
   private static final float TEXT_11 = 1.0F;
   private static final double TEXT_12 = 1.15;
   private static final double TEXT_13 = 9.0;
   private static final float TEXT_14 = 0.18F;
   private static final double TEXT_15 = 1.7;
   private static final float TEXT_16 = 0.25F;
   private static final float TEXT_17 = 0.22F;
   private static final float TEXT_18 = 0.12F;
   private static final int TEXT_19 = 26;
   private static final double TEXT_20 = 3.1;
   private static float value28 = 1.0F;
   private static float value29;
   private static double amount8;
   private static boolean enabled;
   private static int count10 = AuraEffectsRenderer.count34;
   private static int count11 = 3;
   private static boolean enabled2 = true;
   private static String text4 = AuraEffectsRenderer.TYPE_18;
   private static long time17;
   private static float value30;
   private static float value31;
   private static String text5 = AuraEffectsRenderer.TYPE_19;
   private static boolean enabled3;
   private static String text6 = AuraEffectsRenderer.TYPE_26;
   private static boolean enabled4;
   private static boolean enabled5 = true;
   private static String text7 = "";
   private static String text8 = "";
   private static String text9 = "";
   private static final LinkedList<AuraEffectsRenderer.AuraSpark> auraSparkList = new LinkedList<>();
   private static long time18;
   private static int count12 = AuraEffectsRenderer.count35;
   private static final int TEXT_21 = 3;
   private static final long TEXT_22 = 200L;
   private static final int TEXT_23 = 28;
   private static final int TEXT_24 = 4;
   private static final long TEXT_25 = 90L;
   private static final List<AuraEffectsRenderer.AuraParticleSpawn> auraParticleSpawnList = new ArrayList<>();
   private static long time19;
   private static final int TEXT_26 = 18;
   private static final int TEXT_27 = 2;
   private static final long TEXT_28 = 60L;
   private static final int TEXT_29 = 3;
   private static final List<AuraEffectsRenderer.AuraBurst> auraBurstList = new ArrayList<>();
   private static long time20;
   private static int count13 = AuraEffectsRenderer.count36;
   private static float value32;
   private static TextureTarget textureTarget2;
   private static boolean enabled6;
   private static float value33 = AuraEffectsRenderer.TEXT_1124;
   private static boolean enabled7;
   private static boolean enabled8 = true;
   private static boolean enabled9;
   private static int count14 = -1;
   private static float value34 = 1.0F;
   private static float value35;
   private static boolean enabled10;
   private static boolean enabled11;
   private static double amount9;
   private static double amount10;
   private static double amount11;
   private static double amount12;
   private static double amount13;
   private static double amount14;
   private static boolean enabled12;
   private static WorldRenderEvent event;
   private static LivingEntity entity2;
   private static String text10;
   private static int count15;
   private static int count16;
   private static GpuBufferSlice gpuBufferSlice;
   private static ProjectionType projectionType;
   private static final Identifier identifier10 = IdentifierFactory.getImageIdentifier(AuraEffectsRenderer.PRIVATE_GLOW);
   private static final RenderPipeline pipeline22 = GlowPipelineFactory.createGlowPipeline(AuraEffectsRenderer.DIMASIK_TARGET_ESP22, CompareOp.GREATER_THAN_OR_EQUAL);
   private static final RenderPipeline pipeline23 = GlowPipelineFactory.createGlowPipeline(AuraEffectsRenderer.DIMASIK_TARGET_ESP23, CompareOp.ALWAYS_PASS);
   private static float value36 = AuraEffectsRenderer.TEXT_1125;
   private static int count17 = 14;
   private static boolean enabled13 = true;
   private static float value37;
   private static long time21;
   private static int count18 = AuraEffectsRenderer.count37;
   private static int count19;
   private static final float TEXT_30 = 0.1F;
   private static final float TEXT_31 = 5.0F;
   private static final String TYPE_1 = "Тип 1";
   private static final String TYPE_12 = "Тип 1";
   private static final String TYPE_13 = "Тип 1";
   private static final String TYPE_14 = "Тип 1";
   private static final String TYPE_2 = "Тип 2";
   private static final int count20 = Integer.MIN_VALUE;
   private static final int count21 = Integer.MIN_VALUE;
   private static final int count22 = Integer.MIN_VALUE;
   private static final int count23 = Integer.MIN_VALUE;
   private static final float TEXT_32 = 0.01F;
   private static final float TEXT_33 = 0.01F;
   private static final float TEXT_34 = 5.5F;
   private static final String INSAMPLER = "InSampler";
   private static final String GHOSTS = "Призраки";
   private static final String CRYSTALS = "Кристалики";
   private static final String LIGHTNING = "Молнии";
   private static final float TEXT_35 = 0.1F;
   private static final float TEXT_36 = 1000.0F;
   private static final String RING = "Кольцо";
   private static final String TYPE_3 = "Тип 3";
   private static final String KUB = "Куб";
   private static final float TEXT_37 = 1.05F;
   private static final float TEXT_38 = 0.3F;
   private static final String LIGHTNING2 = "Молнии";
   private static final String TYPE_32 = "Тип 3";
   private static final int count24 = Integer.MIN_VALUE;
   private static final int count25 = Integer.MIN_VALUE;
   private static final int count26 = Integer.MIN_VALUE;
   private static final int count27 = Integer.MIN_VALUE;
   private static final String CRYSTALS2 = "Кристалики";
   private static final String TYPE_4 = "Тип 4";
   private static final float TEXT_39 = 1000.0F;
   private static final float TEXT_40 = 0.15F;
   private static final double amount15 = Math.PI;
   private static final double TEXT_41 = 2.0;
   private static final float TEXT_42 = 0.001F;
   private static final float TEXT_43 = 0.01F;
   private static final int TEXT_44 = -65536;
   private static final int TEXT_45 = -65536;
   private static final String GHOSTS2 = "Призраки";
   private static final String CRYSTALS3 = "Кристалики";
   private static final String LIGHTNING3 = "Молнии";
   private static final String RING2 = "Кольцо";
   private static final String OBRUCH = "Обруч";
   private static final String GHOSTS3 = "Призраки";
   private static final String CRYSTALS4 = "Кристалики";
   private static final String ROMBIKI = "Ромбики";
   private static final String LIGHTNING4 = "Молнии";
   private static final String KUB2 = "Куб";
   private static final String SQUARE = "Квадрат";
   private static final String TREUGOLNIK = "Треугольник";
   private static final String PENTOGRAMMA = "Пентограмма";
   private static final String TYPE_33 = "Тип 3";
   private static final String TYPE_22 = "Тип 2";
   private static final int count28 = Integer.MIN_VALUE;
   private static final String TYPE_23 = "Тип 2";
   private static final String TYPE_34 = "Тип 3";
   private static final String TYPE_42 = "Тип 4";
   private static final String TYPE_5 = "Тип 5";
   private static final String TYPE_6 = "Тип 6";
   private static final String TYPE_7 = "Тип 7";
   private static final String TYPE_8 = "Тип 8";
   private static final int count29 = Integer.MIN_VALUE;
   private static final int count30 = Integer.MIN_VALUE;
   private static final String TYPE_24 = "Тип 2";
   private static final String TYPE_35 = "Тип 3";
   private static final String TYPE_43 = "Тип 4";
   private static final String TYPE_36 = "Тип 3";
   private static final String TYPE_15 = "Тип 1";
   private static final String TYPE_37 = "Тип 3";
   private static final String NEVER = "Never";
   private static final String AUTO = "Auto";
   private static final String LIGHTNING5 = "Молнии";
   private static final String CRYSTALS5 = "Кристалики";
   private static final long TEXT_46 = 360000L;
   private static final float TEXT_47 = 11.5F;
   private static final float TEXT_48 = 0.001F;
   private static final float TEXT_49 = 1.18F;
   private static final float TEXT_50 = 0.18F;
   private static final double TEXT_51 = 0.035;
   private static final double TEXT_52 = 1.7;
   private static final double TEXT_53 = 2.41;
   private static final float TEXT_54 = 0.68F;
   private static final float TEXT_55 = 0.3F;
   private static final float TEXT_56 = 0.36F;
   private static final float TEXT_57 = 0.28F;
   private static final float TEXT_58 = 0.42F;
   private static final double TEXT_59 = 0.035;
   private static final double TEXT_60 = 1.7;
   private static final double TEXT_61 = 2.41;
   private static final float TEXT_62 = 1.15F;
   private static final float TEXT_63 = -0.9F;
   private static final float TEXT_64 = 37.7F;
   private static final float TEXT_65 = 91.345F;
   private static final float TEXT_66 = 12.17F;
   private static final float TEXT_67 = 43758.547F;
   private static final float TEXT_68 = 0.075F;
   private static final float TEXT_69 = 0.115F;
   private static final float TEXT_70 = 0.03F;
   private static final float TEXT_71 = 0.8F;
   private static final float TEXT_72 = 1.73F;
   private static final float TEXT_73 = 0.06F;
   private static final float TEXT_74 = 255.0F;
   private static final float TEXT_75 = 155.0F;
   private static final float TEXT_76 = 0.7F;
   private static final float TEXT_77 = 1.08F;
   private static final long TEXT_78 = 360000L;
   private static final float TEXT_79 = 40.0F;
   private static final long TEXT_80 = 360000L;
   private static final float TEXT_81 = 11.5F;
   private static final float TEXT_82 = 0.001F;
   private static final float TEXT_83 = 1.27F;
   private static final float TEXT_84 = 0.08F;
   private static final float TEXT_85 = 0.85F;
   private static final float TEXT_86 = 0.55F;
   private static final float TEXT_87 = 1.18F;
   private static final float TEXT_88 = 0.18F;
   private static final float TEXT_89 = 0.18F;
   private static final float TEXT_90 = 3.6F;
   private static final float TEXT_91 = 0.09F;
   private static final float TEXT_92 = 1.8F;
   private static final float TEXT_93 = 0.24F;
   private static final float TEXT_94 = 0.28F;
   private static final float TEXT_95 = 0.34F;
   private static final float TEXT_96 = 255.0F;
   private static final float TEXT_97 = 155.0F;
   private static final float TEXT_98 = 1.08F;
   private static final float TEXT_99 = 0.82F;
   private static final float TEXT_100 = 1.18F;
   private static final float value38 = 1.0E-5F;
   private static final float TEXT_101 = 1.7F;
   private static final float TEXT_102 = 2.41F;
   private static final float TEXT_103 = 0.035F;
   private static final float TEXT_104 = 6.8F;
   private static final float TEXT_105 = 0.88F;
   private static final float TEXT_106 = 0.5F;
   private static final float TEXT_107 = 1.15F;
   private static final float TEXT_108 = -0.9F;
   private static final float TEXT_109 = 37.7F;
   private static final float TEXT_110 = 360.0F;
   private static final float TEXT_111 = 0.82F;
   private static final float TEXT_112 = 0.42F;
   private static final float TEXT_113 = 0.18F;
   private static final float TEXT_114 = 1.75F;
   private static final float TEXT_115 = 0.02F;
   private static final float TEXT_116 = 0.08F;
   private static final float TEXT_117 = 0.82F;
   private static final float TEXT_118 = 0.82F;
   private static final float TEXT_119 = 1.35F;
   private static final float TEXT_120 = 0.45F;
   private static final float TEXT_121 = 1.5F;
   private static final float TEXT_122 = 14.0F;
   private static final float TEXT_123 = 0.85F;
   private static final float TEXT_124 = 0.12F;
   private static final float TEXT_125 = 18.0F;
   private static final float TEXT_126 = 0.16F;
   private static final float TEXT_127 = 0.42F;
   private static final float TEXT_128 = 205.0F;
   private static final float TEXT_129 = 0.78F;
   private static final float TEXT_130 = 0.95F;
   private static final float TEXT_131 = 112.0F;
   private static final float TEXT_132 = 0.35F;
   private static final float TEXT_133 = 0.6F;
   private static final float TEXT_134 = 300.0F;
   private static final float TEXT_135 = 0.58F;
   private static final float TEXT_136 = 0.82F;
   private static final float TEXT_137 = 55.0F;
   private static final float TEXT_138 = 0.48F;
   private static final float TEXT_139 = 0.35F;
   private static final float TEXT_140 = 238.0F;
   private static final float TEXT_141 = 0.2F;
   private static final float TEXT_142 = 1.05F;
   private static final float TEXT_143 = 150.0F;
   private static final float TEXT_144 = 0.68F;
   private static final float TEXT_145 = 0.58F;
   private static final float TEXT_146 = 342.0F;
   private static final float TEXT_147 = 0.88F;
   private static final float TEXT_148 = 0.9F;
   private static final float TEXT_149 = 88.0F;
   private static final float TEXT_150 = 0.55F;
   private static final float TEXT_151 = 0.48F;
   private static final float TEXT_152 = 275.0F;
   private static final float TEXT_153 = 0.4F;
   private static final float TEXT_154 = 1.12F;
   private static final float TEXT_155 = 24.0F;
   private static final float TEXT_156 = 0.72F;
   private static final float TEXT_157 = 0.68F;
   private static final float TEXT_158 = 190.0F;
   private static final float TEXT_159 = 0.3F;
   private static final float TEXT_160 = 0.38F;
   private static final float TEXT_161 = 128.0F;
   private static final float TEXT_162 = 0.62F;
   private static final float TEXT_163 = 0.94F;
   private static final float TEXT_164 = 318.0F;
   private static final float TEXT_165 = 0.83F;
   private static final float TEXT_166 = 0.55F;
   private static final float TEXT_167 = 63.0F;
   private static final float TEXT_168 = 0.12F;
   private static final float TEXT_169 = 0.76F;
   private static final float TEXT_170 = 224.0F;
   private static final float TEXT_171 = 0.5F;
   private static final float TEXT_172 = 1.08F;
   private static final float TEXT_173 = 165.0F;
   private static final float TEXT_174 = 0.92F;
   private static final float TEXT_175 = 0.45F;
   private static final float TEXT_176 = 355.0F;
   private static final float TEXT_177 = 0.26F;
   private static final float TEXT_178 = 0.87F;
   private static final float TEXT_179 = 98.0F;
   private static final float TEXT_180 = 0.66F;
   private static final float TEXT_181 = 0.62F;
   private static final float TEXT_182 = 260.0F;
   private static final float TEXT_183 = 0.44F;
   private static final float TEXT_184 = 38.0F;
   private static final float TEXT_185 = 0.76F;
   private static final float TEXT_186 = 0.52F;
   private static final float TEXT_187 = 208.0F;
   private static final float TEXT_188 = 0.57F;
   private static final float TEXT_189 = 0.72F;
   private static final float TEXT_190 = 330.0F;
   private static final float TEXT_191 = 0.14F;
   private static final float TEXT_192 = 0.58F;
   private static final float TEXT_193 = 82.0F;
   private static final float TEXT_194 = 0.32F;
   private static final float TEXT_195 = 0.5F;
   private static final float TEXT_196 = 176.0F;
   private static final float TEXT_197 = 0.5F;
   private static final float TEXT_198 = 0.68F;
   private static final float TEXT_199 = 286.0F;
   private static final float TEXT_200 = 0.7F;
   private static final float TEXT_201 = 0.56F;
   private static final float TEXT_202 = 44.0F;
   private static final float TEXT_203 = 0.88F;
   private static final float TEXT_204 = 0.74F;
   private static final float TEXT_205 = 0.08F;
   private static final float TEXT_206 = 0.04F;
   private static final double amount16 = Math.PI / 2;
   private static final double amount17 = Math.PI / 2;
   private static final double amount18 = Math.PI / 2;
   private static final double amount19 = Math.PI / 2;
   private static final float TEXT_207 = 0.22F;
   private static final float TEXT_208 = 1.08F;
   private static final double TEXT_209 = 0.18;
   private static final double TEXT_210 = 0.82;
   private static final double TEXT_211 = 0.34;
   private static final double TEXT_212 = 0.155;
   private static final double TEXT_213 = 0.031;
   private static final double TEXT_214 = 0.2;
   private static final double TEXT_215 = 0.8;
   private static final double TEXT_216 = 0.58;
   private static final double TEXT_217 = 0.58;
   private static final int TEXT_218 = -65536;
   private static final float TEXT_219 = 0.76F;
   private static final float TEXT_220 = 0.24F;
   private static final float TEXT_221 = 0.35F;
   private static final double TEXT_222 = 3.0;
   private static final double TEXT_223 = 0.19;
   private static final double TEXT_224 = 0.02;
   private static final double TEXT_225 = 0.014;
   private static final double TEXT_226 = 0.3;
   private static final double TEXT_227 = 0.12;
   private static final double TEXT_228 = 0.05;
   private static final double TEXT_229 = 2.45;
   private static final double TEXT_230 = 0.05;
   private static final double TEXT_231 = 0.04;
   private static final double TEXT_232 = 0.045;
   private static final double TEXT_233 = 0.018;
   private static final double TEXT_234 = 0.96;
   private static final double TEXT_235 = 0.04;
   private static final double TEXT_236 = 0.065;
   private static final double TEXT_237 = 0.018;
   private static final double amount20 = Math.PI;
   private static final double TEXT_238 = 2.15;
   private static final double TEXT_239 = 0.9;
   private static final double amount21 = Math.PI * 2;
   private static final double amount22 = Math.PI * 2;
   private static final double amount23 = -Math.PI / 2;
   private static final double amount24 = Math.PI;
   private static final double amount25 = -Math.PI / 2;
   private static final double amount26 = Math.PI;
   private static final double amount27 = Math.PI * 2;
   private static final double amount28 = Math.PI * 2;
   private static final String TARGET_ESP_CUBE = "target-esp-cube-core";
   private static final float TEXT_240 = 1.4F;
   private static final long TEXT_241 = 100000L;
   private static final float TEXT_242 = 1.5F;
   private static final float TEXT_243 = 360.0F;
   private static final float TEXT_244 = 80.0F;
   private static final float TEXT_245 = 0.08F;
   private static final float TEXT_246 = 0.002F;
   private static final float TEXT_247 = 0.3F;
   private static final float TEXT_248 = 0.007F;
   private static final float TEXT_249 = 0.5F;
   private static final float TEXT_250 = 1.2F;
   private static final float TEXT_251 = 0.5F;
   private static final float TEXT_252 = 0.15F;
   private static final float TEXT_253 = -0.15F;
   private static final float TEXT_254 = 5.0F;
   private static final float TEXT_255 = 0.62F;
   private static final float TEXT_256 = 6.0F;
   private static final float TEXT_257 = 0.05F;
   private static final double TEXT_258 = 2.0;
   private static final float TEXT_259 = 20.0F;
   private static final float TEXT_260 = 0.7F;
   private static final double TEXT_261 = 0.15;
   private static final double TEXT_262 = 10.0;
   private static final double TEXT_263 = 25.0;
   private static final double TEXT_264 = 0.285;
   private static final double TEXT_265 = -1.0;
   private static final double TEXT_266 = -1.0;
   private static final double TEXT_267 = -1.0;
   private static final double TEXT_268 = -1.0;
   private static final double TEXT_269 = -1.0;
   private static final int count31 = Integer.MIN_VALUE;
   private static final float TEXT_270 = 0.22F;
   private static final float TEXT_271 = 0.22F;
   private static final float TEXT_272 = 0.22F;
   private static final float TEXT_273 = 0.78F;
   private static final float TEXT_274 = 0.01F;
   private static final float TEXT_275 = 0.12F;
   private static final double TEXT_276 = 9.0;
   private static final double TEXT_277 = 0.5;
   private static final float TEXT_278 = 0.65F;
   private static final float TEXT_279 = 0.45F;
   private static final double TEXT_280 = 0.7;
   private static final double TEXT_281 = 1.15;
   private static final float TEXT_282 = 0.18F;
   private static final float TEXT_283 = 0.001F;
   private static final float TEXT_284 = 0.8F;
   private static final float TEXT_285 = 0.5F;
   private static final double TEXT_286 = 0.1;
   private static final double TEXT_287 = 1.7;
   private static final float TEXT_288 = 0.7F;
   private static final float TEXT_289 = 0.25F;
   private static final float TEXT_290 = 20.0F;
   private static final double TEXT_291 = 0.0035;
   private static final float TEXT_292 = 4.0F;
   private static final float TEXT_293 = 0.12F;
   private static final float TEXT_294 = 0.21F;
   private static final float TEXT_295 = 0.01F;
   private static final double TEXT_296 = 3.1;
   private static final float TEXT_297 = 0.4F;
   private static final float TEXT_298 = 0.12F;
   private static final float TEXT_299 = 0.24F;
   private static final double TEXT_300 = 0.55;
   private static final double amount29 = Math.PI * 2;
   private static final double TEXT_301 = 26.0;
   private static final double TEXT_302 = 0.15;
   private static final double TEXT_303 = 3.0;
   private static final float TEXT_304 = 6.0F;
   private static final double TEXT_305 = 0.35;
   private static final float TEXT_306 = 1.5F;
   private static final long TEXT_307 = 900L;
   private static final float TEXT_308 = 900.0F;
   private static final float TEXT_309 = 1.25F;
   private static final float TEXT_310 = 1.05F;
   private static final float TEXT_311 = 0.4F;
   private static final long TEXT_312 = 25L;
   private static final double TEXT_313 = 0.15;
   private static final double TEXT_314 = 25.0;
   private static final double TEXT_315 = -1.0;
   private static final float TEXT_316 = 0.2F;
   private static final double TEXT_317 = -1.0;
   private static final double TEXT_318 = -1.0;
   private static final float TEXT_319 = 0.2F;
   private static final double TEXT_320 = -1.0;
   private static final double TEXT_321 = -1.0;
   private static final float TEXT_322 = 0.2F;
   private static final double TEXT_323 = 0.14;
   private static final double amount30 = 1.0E-5;
   private static final double TEXT_324 = 5.0;
   private static final double TEXT_325 = 0.5;
   private static final double TEXT_326 = 1.5;
   private static final double TEXT_327 = 0.1;
   private static final double TEXT_328 = 0.65;
   private static final double TEXT_329 = 0.1;
   private static final double TEXT_330 = 0.65;
   private static final double TEXT_331 = 0.1;
   private static final double TEXT_332 = 0.65;
   private static final float TEXT_333 = 2.1F;
   private static final float TEXT_334 = 0.7F;
   private static final float TEXT_335 = 0.24F;
   private static final float TEXT_336 = 0.14F;
   private static final float TEXT_337 = 2.1F;
   private static final float TEXT_338 = 0.48F;
   private static final double TEXT_339 = 0.7;
   private static final double TEXT_340 = 0.7;
   private static final double TEXT_341 = -1.0;
   private static final double TEXT_342 = -1.0;
   private static final double TEXT_343 = -1.0;
   private static final float TEXT_344 = 2.70158F;
   private static final float TEXT_345 = 1.70158F;
   private static final long TEXT_346 = 200L;
   private static final float TEXT_347 = 0.01F;
   private static final float TEXT_348 = 0.6F;
   private static final float TEXT_349 = 0.5F;
   private static final float TEXT_350 = 0.2F;
   private static final float TEXT_351 = 0.38F;
   private static final float TEXT_352 = 0.45F;
   private static final float TEXT_353 = 0.85F;
   private static final float TEXT_354 = 0.02F;
   private static final long TEXT_355 = 90L;
   private static final float TEXT_356 = 0.02F;
   private static final float TEXT_357 = 0.38F;
   private static final float TEXT_358 = 0.14F;
   private static final float TEXT_359 = 0.2F;
   private static final float TEXT_360 = 0.22F;
   private static final float TEXT_361 = 0.02F;
   private static final float TEXT_362 = 0.14F;
   private static final float TEXT_363 = 2.2F;
   private static final float TEXT_364 = 0.55F;
   private static final float TEXT_365 = 1.35F;
   private static final float TEXT_366 = 0.75F;
   private static final float TEXT_367 = 0.02F;
   private static final float TEXT_368 = 0.14F;
   private static final float TEXT_369 = 0.45F;
   private static final float TEXT_370 = 0.6F;
   private static final float TEXT_371 = 0.25F;
   private static final float TEXT_372 = 0.45F;
   private static final float TEXT_373 = 0.12F;
   private static final float TEXT_374 = 0.16F;
   private static final float TEXT_375 = 0.5F;
   private static final float TEXT_376 = 0.5F;
   private static final float TEXT_377 = 1.05F;
   private static final float TEXT_378 = 0.55F;
   private static final float TEXT_379 = 0.82F;
   private static final float TEXT_380 = 0.1F;
   private static final float TEXT_381 = 0.12F;
   private static final float TEXT_382 = 0.55F;
   private static final float TEXT_383 = 0.25F;
   private static final float TEXT_384 = 1.25F;
   private static final float TEXT_385 = 0.55F;
   private static final float TEXT_386 = 0.9F;
   private static final float TEXT_387 = 0.1F;
   private static final float TEXT_388 = 0.25F;
   private static final float TEXT_389 = 0.2F;
   private static final float TEXT_390 = 1.25F;
   private static final float TEXT_391 = 0.55F;
   private static final double amount31 = Math.PI;
   private static final double TEXT_392 = 2.0;
   private static final float TEXT_393 = 1.2F;
   private static final float TEXT_394 = 0.35F;
   private static final float TEXT_395 = 0.03F;
   private static final float TEXT_396 = 100.0F;
   private static final float TEXT_397 = 100.0F;
   private static final float TEXT_398 = 0.12F;
   private static final float TEXT_399 = 0.78F;
   private static final float TEXT_400 = 0.22F;
   private static final float TEXT_401 = 0.92F;
   private static final float TEXT_402 = 0.08F;
   private static final long TEXT_403 = 90L;
   private static final float TEXT_404 = 19.37F;
   private static final float TEXT_405 = 0.5F;
   private static final float TEXT_406 = 0.35F;
   private static final float TEXT_407 = 0.5F;
   private static final float TEXT_408 = 0.1F;
   private static final float TEXT_409 = 0.5F;
   private static final float TEXT_410 = 0.07F;
   private static final double amount32 = Math.PI;
   private static final double TEXT_411 = 2.0;
   private static final float TEXT_412 = 0.92F;
   private static final float TEXT_413 = 1.1F;
   private static final double TEXT_414 = 0.14;
   private static final long TEXT_415 = 31L;
   private static final long TEXT_416 = 97L;
   private static final double amount33 = 1.0E-6;
   private static final double TEXT_417 = 0.55;
   private static final float TEXT_418 = 27.0F;
   private static final double TEXT_419 = 0.015;
   private static final double amount34 = 1.0E-8;
   private static final double TEXT_420 = 0.85;
   private static final double amount35 = 1.0E-8;
   private static final double TEXT_421 = 0.5;
   private static final double TEXT_422 = 2.0;
   private static final double TEXT_423 = 0.5;
   private static final double TEXT_424 = 2.0;
   private static final double TEXT_425 = 0.35;
   private static final double TEXT_426 = 0.5;
   private static final double TEXT_427 = 0.5;
   private static final double TEXT_428 = 0.5;
   private static final float value39 = 1.0E-4F;
   private static final double amount36 = 1.0E-10;
   private static final double TEXT_429 = 0.5;
   private static final double amount37 = 1.0E-8;
   private static final double amount38 = 1.0E-8;
   private static final double amount39 = 1.0E-8;
   private static final double TEXT_430 = -1.0;
   private static final double amount40 = 1.0E-8;
   private static final float TEXT_431 = 0.5F;
   private static final float TEXT_432 = 0.5F;
   private static final float TEXT_433 = 0.5F;
   private static final float TEXT_434 = 0.5F;
   private static final float value40 = 1.0E-4F;
   private static final float TEXT_435 = 0.001F;
   private static final double amount41 = 1.0E-9;
   private static final double TEXT_436 = 0.9;
   private static final double amount42 = 1.0E-9;
   private static final double TEXT_437 = -1.0;
   private static final double amount43 = 1.0E-9;
   private static final float TEXT_438 = 4.0F;
   private static final float TEXT_439 = 0.25F;
   private static final float TEXT_440 = 0.001F;
   private static final float TEXT_441 = 2.4F;
   private static final float TEXT_442 = 2.4F;
   private static final double amount44 = Math.PI * 2;
   private static final double TEXT_443 = 6.0;
   private static final double amount45 = Math.PI * 2;
   private static final double TEXT_444 = 6.0;
   private static final float TEXT_445 = 6.0F;
   private static final float TEXT_446 = 6.0F;
   private static final float TEXT_447 = 0.72F;
   private static final float TEXT_448 = 0.28F;
   private static final double amount46 = Math.PI;
   private static final double TEXT_449 = 0.75;
   private static final float TEXT_450 = 6.0F;
   private static final float TEXT_451 = 15.0F;
   private static final float TEXT_452 = 10.0F;
   private static final float TEXT_453 = 0.5F;
   private static final float TEXT_454 = 0.5F;
   private static final int TEXT_455 = 374761393;
   private static final int TEXT_456 = 668265263;
   private static final int TEXT_457 = 1274126177;
   private static final float TEXT_458 = 0.5F;
   private static final float TEXT_459 = 2.03F;
   private static final float TEXT_460 = 0.5F;
   private static final double amount47 = 1.0E-9;
   private static final double TEXT_461 = 0.75;
   private static final long TEXT_462 = 60L;
   private static final float TEXT_463 = 0.01F;
   private static final float TEXT_464 = 0.4F;
   private static final float TEXT_465 = 0.9F;
   private static final double amount48 = Math.PI;
   private static final float TEXT_466 = 0.02F;
   private static final double amount49 = 1.0E-9;
   private static final float TEXT_467 = 0.3F;
   private static final float TEXT_468 = 0.34F;
   private static final float TEXT_469 = 0.18F;
   private static final float TEXT_470 = 0.18F;
   private static final float TEXT_471 = 0.3F;
   private static final float TEXT_472 = 0.09F;
   private static final float TEXT_473 = 0.42F;
   private static final float TEXT_474 = 0.05F;
   private static final float TEXT_475 = 0.6F;
   private static final float TEXT_476 = 0.028F;
   private static final float TEXT_477 = 0.85F;
   private static final float TEXT_478 = 0.014F;
   private static final float TEXT_479 = 0.006F;
   private static final double TEXT_480 = 0.6;
   private static final double TEXT_481 = 0.5;
   private static final double TEXT_482 = 0.2;
   private static final double TEXT_483 = 0.22;
   private static final double TEXT_484 = 0.18;
   private static final float TEXT_485 = 1.6F;
   private static final float TEXT_486 = 1.2F;
   private static final float TEXT_487 = 0.85F;
   private static final float TEXT_488 = 0.9F;
   private static final float value41 = (float) Math.PI;
   private static final float TEXT_489 = 0.82F;
   private static final float TEXT_490 = 0.1F;
   private static final float TEXT_491 = 0.18F;
   private static final double TEXT_492 = 0.06;
   private static final double TEXT_493 = 0.4;
   private static final float TEXT_494 = 0.55F;
   private static final float TEXT_495 = 0.35F;
   private static final float TEXT_496 = 100.0F;
   private static final float TEXT_497 = 0.85F;
   private static final float TEXT_498 = 0.55F;
   private static final double amount50 = Math.PI;
   private static final double TEXT_499 = 2.0;
   private static final double TEXT_500 = 0.5;
   private static final double TEXT_501 = 0.35;
   private static final double TEXT_502 = 0.92;
   private static final double TEXT_503 = 0.16;
   private static final double TEXT_504 = 0.06;
   private static final double TEXT_505 = 0.88;
   private static final double TEXT_506 = 0.5;
   private static final double TEXT_507 = 0.05;
   private static final double TEXT_508 = 0.5;
   private static final double TEXT_509 = 0.5;
   private static final double TEXT_510 = 2.0;
   private static final double TEXT_511 = 0.5;
   private static final double TEXT_512 = 0.5;
   private static final double TEXT_513 = 0.9;
   private static final double amount51 = Math.PI;
   private static final double TEXT_514 = 2.0;
   private static final long TEXT_515 = 80L;
   private static final float TEXT_516 = 0.4F;
   private static final long TEXT_517 = 30L;
   private static final float TEXT_518 = 0.35F;
   private static final float TEXT_519 = 0.85F;
   private static final float TEXT_520 = 0.2F;
   private static final float TEXT_521 = 0.4F;
   private static final float TEXT_522 = 0.6F;
   private static final float TEXT_523 = 0.07F;
   private static final float TEXT_524 = 0.8F;
   private static final float TEXT_525 = 0.2F;
   private static final double TEXT_526 = 0.05;
   private static final float TEXT_527 = 0.015F;
   private static final float TEXT_528 = 0.001F;
   private static final float TEXT_529 = 0.001F;
   private static final float TEXT_530 = 0.5F;
   private static final float TEXT_531 = 0.5F;
   private static final float TEXT_532 = 0.5F;
   private static final float TEXT_533 = 0.5F;
   private static final float TEXT_534 = 0.045F;
   private static final float TEXT_535 = 0.6F;
   private static final float TEXT_536 = 0.5F;
   private static final float TEXT_537 = 0.024F;
   private static final float TEXT_538 = 11.0F;
   private static final float TEXT_539 = 0.012F;
   private static final float TEXT_540 = 0.55F;
   private static final float TEXT_541 = 0.45F;
   private static final float TEXT_542 = 23.0F;
   private static final double TEXT_543 = 0.55;
   private static final double TEXT_544 = 0.5;
   private static final double TEXT_545 = 0.18;
   private static final double amount52 = Math.PI;
   private static final double TEXT_546 = 2.0;
   private static final double TEXT_547 = 0.2;
   private static final double TEXT_548 = 0.55;
   private static final double TEXT_549 = 0.2;
   private static final double TEXT_550 = 0.55;
   private static final double TEXT_551 = 0.5;
   private static final double TEXT_552 = 1.25;
   private static final double TEXT_553 = 0.9;
   private static final double TEXT_554 = 1.6;
   private static final double TEXT_555 = 2.4;
   private static final double TEXT_556 = 2.6;
   private static final double TEXT_557 = 0.55;
   private static final double TEXT_558 = 0.35;
   private static final double amount53 = 1.0E-6;
   private static final double TEXT_559 = -1.0;
   private static final double amount54 = 1.0E-8;
   private static final double TEXT_560 = -1.0;
   private static final double TEXT_561 = 0.5;
   private static final double TEXT_562 = 0.35;
   private static final double TEXT_563 = 0.55;
   private static final double TEXT_564 = 0.15;
   private static final double TEXT_565 = 0.4;
   private static final float TEXT_566 = 0.5F;
   private static final float TEXT_567 = 0.05F;
   private static final float TEXT_568 = 0.5F;
   private static final double TEXT_569 = 0.22;
   private static final double TEXT_570 = 0.18;
   private static final float TEXT_571 = 0.45F;
   private static final float TEXT_572 = 0.3F;
   private static final float TEXT_573 = 0.5F;
   private static final double amount55 = Math.PI;
   private static final double TEXT_574 = 0.4;
   private static final double TEXT_575 = 0.35;
   private static final double TEXT_576 = 0.3;
   private static final double TEXT_577 = 0.4;
   private static final double TEXT_578 = 0.16;
   private static final double TEXT_579 = 0.12;
   private static final float TEXT_580 = 0.35F;
   private static final float TEXT_581 = 0.3F;
   private static final float TEXT_582 = 100.0F;
   private static final double TEXT_583 = -1.0;
   private static final float TEXT_584 = 0.4F;
   private static final float TEXT_585 = 0.6F;
   private static final double TEXT_586 = 0.5;
   private static final double amount56 = 1.0E-8;
   private static final double amount57 = 1.0E-8;
   private static final double amount58 = 1.0E-8;
   private static final double amount59 = 1.0E-8;
   private static final double TEXT_587 = 0.5;
   private static final double TEXT_588 = 2.0;
   private static final double TEXT_589 = 0.5;
   private static final double TEXT_590 = 0.55;
   private static final double TEXT_591 = 0.52;
   private static final double TEXT_592 = 0.52;
   private static final float value42 = 1.0E-4F;
   private static final float TEXT_593 = 0.75F;
   private static final float TEXT_594 = 0.28F;
   private static final float TEXT_595 = 0.01F;
   private static final double amount60 = 1.0E-8;
   private static final double TEXT_596 = 0.88;
   private static final double amount61 = 1.0E-8;
   private static final double TEXT_597 = 0.45;
   private static final double TEXT_598 = 0.45;
   private static final float TEXT_599 = 0.5F;
   private static final float TEXT_600 = 1.18F;
   private static final float TEXT_601 = 0.52F;
   private static final float TEXT_602 = 1.18F;
   private static final float TEXT_603 = 0.72F;
   private static final float TEXT_604 = 0.12F;
   private static final float TEXT_605 = 0.88F;
   private static final float TEXT_606 = 0.12F;
   private static final double amount62 = Math.PI * 2;
   private static final double amount63 = Math.PI * 2;
   private static final double TEXT_607 = 0.5;
   private static final double TEXT_608 = 2.0;
   private static final double TEXT_609 = 2.0;
   private static final double TEXT_610 = 5.0;
   private static final double TEXT_611 = 4.0;
   private static final double TEXT_612 = 3.0;
   private static final double TEXT_613 = 3.0;
   private static final double TEXT_614 = 0.5;
   private static final double TEXT_615 = 2.0;
   private static final double TEXT_616 = 2.0;
   private static final double TEXT_617 = 5.0;
   private static final double TEXT_618 = 4.0;
   private static final double TEXT_619 = 3.0;
   private static final double TEXT_620 = 3.0;
   private static final double TEXT_621 = 0.5;
   private static final double TEXT_622 = 2.0;
   private static final double TEXT_623 = 2.0;
   private static final double TEXT_624 = 5.0;
   private static final double TEXT_625 = 4.0;
   private static final double TEXT_626 = 3.0;
   private static final double TEXT_627 = 3.0;
   private static final float TEXT_628 = 4.0F;
   private static final float TEXT_629 = 1.25F;
   private static final String INSAMPLER2 = "InSampler";
   private static final String TARGET_ESP_LIGHTNING = "target-esp-lightning-glow-mask";
   private static final double TEXT_630 = 12.9898;
   private static final double TEXT_631 = 78.233;
   private static final float TEXT_632 = 43758.547F;
   private static final float TEXT_633 = 0.001F;
   private static final double TEXT_634 = 0.58;
   private static final float TEXT_635 = 0.95F;
   private static final float TEXT_636 = 0.05F;
   private static final float TEXT_637 = 2.6667F;
   private static final float TEXT_638 = 58.0F;
   private static final float TEXT_639 = 58.0F;
   private static final float TEXT_640 = 16.0F;
   private static final float TEXT_641 = 5.5F;
   private static final float TEXT_642 = -4.2F;
   private static final float TEXT_643 = 7.4F;
   private static final float TEXT_644 = 130.0F;
   private static final float TEXT_645 = 250.0F;
   private static final float TEXT_646 = 0.9F;
   private static final float TEXT_647 = 0.35F;
   private static final float TEXT_648 = 0.16F;
   private static final float TEXT_649 = 0.4F;
   private static final float TEXT_650 = 0.6F;
   private static final float TEXT_651 = 0.34F;
   private static final float TEXT_652 = 6.0F;
   private static final float TEXT_653 = 0.1F;
   private static final float TEXT_654 = 0.08F;
   private static final float TEXT_655 = 0.82F;
   private static final float TEXT_656 = -7.0F;
   private static final float TEXT_657 = 7.0F;
   private static final float TEXT_658 = 0.095F;
   private static final float TEXT_659 = 0.88F;
   private static final float TEXT_660 = 0.2F;
   private static final float TEXT_661 = 0.5F;
   private static final float TEXT_662 = 0.32F;
   private static final float TEXT_663 = 0.0628F;
   private static final double TEXT_664 = 0.98;
   private static final String TYPE_25 = "Тип 2";
   private static final float TEXT_665 = 1.5F;
   private static final float TEXT_666 = 1.2F;
   private static final double TEXT_667 = 1.667;
   private static final float TEXT_668 = 180.0F;
   private static final float TEXT_669 = 255.0F;
   private static final double TEXT_670 = 0.5;
   private static final float TEXT_671 = 3.0F;
   private static final float TEXT_672 = 0.08F;
   private static final float TEXT_673 = 0.04F;
   private static final float TEXT_674 = 0.42F;
   private static final float TEXT_675 = 0.32F;
   private static final float TEXT_676 = 0.001F;
   private static final double TEXT_677 = 0.85F;
   private static final float TEXT_678 = 0.3F;
   private static final float TEXT_679 = 0.1764706F;
   private static final float TEXT_680 = 2.1F;
   private static final float TEXT_681 = -0.95F;
   private static final float TEXT_682 = 0.6F;
   private static final float TEXT_683 = 0.95F;
   private static final float TEXT_684 = 0.6F;
   private static final float TEXT_685 = -1.05F;
   private static final float TEXT_686 = 5.0F;
   private static final float TEXT_687 = 0.85F;
   private static final float TEXT_688 = 3.0F;
   private static final float TEXT_689 = 3.0F;
   private static final float TEXT_690 = 0.5F;
   private static final float TEXT_691 = 0.7F;
   private static final float TEXT_692 = 3.0F;
   private static final float TEXT_693 = 0.08F;
   private static final float TEXT_694 = 3.0F;
   private static final float TEXT_695 = 3.0F;
   private static final float TEXT_696 = 0.9F;
   private static final float TEXT_697 = 80.0F;
   private static final float TEXT_698 = 175.0F;
   private static final float TEXT_699 = 255.0F;
   private static final float TEXT_700 = 0.95F;
   private static final float TEXT_701 = 1.9F;
   private static final float TEXT_702 = 0.002F;
   private static final float TEXT_703 = 0.35F;
   private static final float TEXT_704 = 2.2F;
   private static final float TEXT_705 = 0.45F;
   private static final float TEXT_706 = 1.3F;
   private static final float TEXT_707 = 3.0F;
   private static final double amount64 = Math.PI * 2;
   private static final double amount65 = Math.PI;
   private static final float TEXT_708 = 0.15F;
   private static final float TEXT_709 = 0.5F;
   private static final float TEXT_710 = 0.5F;
   private static final double amount66 = Math.PI;
   private static final double TEXT_711 = 3.0;
   private static final float TEXT_712 = 0.6F;
   private static final float TEXT_713 = 1.65F;
   private static final float TEXT_714 = 0.55F;
   private static final float TEXT_715 = 0.5F;
   private static final float TEXT_716 = 0.16F;
   private static final float TEXT_717 = 12.9898F;
   private static final float TEXT_718 = 43758.547F;
   private static final float TEXT_719 = 0.01F;
   private static final float TEXT_720 = 0.52F;
   private static final float TEXT_721 = 0.18F;
   private static final float TEXT_722 = 0.04F;
   private static final double TEXT_723 = 3.1;
   private static final float TEXT_724 = 0.68F;
   private static final float TEXT_725 = 1.14F;
   private static final float TEXT_726 = 0.15F;
   private static final double TEXT_727 = 0.55;
   private static final double TEXT_728 = 0.035;
   private static final float TEXT_729 = 1.32F;
   private static final float TEXT_730 = 0.18F;
   private static final float TEXT_731 = 0.4F;
   private static final double TEXT_732 = 1.28;
   private static final double TEXT_733 = 0.17;
   private static final double TEXT_734 = 34.0;
   private static final double TEXT_735 = 9.0;
   private static final double TEXT_736 = 0.7;
   private static final double TEXT_737 = 0.82;
   private static final double TEXT_738 = 0.48;
   private static final float TEXT_739 = 0.88F;
   private static final float TEXT_740 = 0.12F;
   private static final float TEXT_741 = 0.85365856F;
   private static final float TEXT_742 = 0.55F;
   private static final float TEXT_743 = 0.22F;
   private static final float TEXT_744 = 0.42F;
   private static final float TEXT_745 = 0.16F;
   private static final float TEXT_746 = 0.14F;
   private static final float TEXT_747 = 0.22F;
   private static final float TEXT_748 = 0.78F;
   private static final float TEXT_749 = 0.28F;
   private static final float TEXT_750 = 0.2F;
   private static final float TEXT_751 = 0.72F;
   private static final float TEXT_752 = 0.28F;
   private static final double TEXT_753 = 4.2;
   private static final double TEXT_754 = 1.256637;
   private static final float TEXT_755 = 0.11F;
   private static final float TEXT_756 = 0.88F;
   private static final float TEXT_757 = 0.9F;
   private static final float TEXT_758 = 0.2F;
   private static final float TEXT_759 = 0.5F;
   private static final float TEXT_760 = 0.32F;
   private static final float TEXT_761 = 0.42F;
   private static final float TEXT_762 = 3.0F;
   private static final float TEXT_763 = 5.0F;
   private static final float TEXT_764 = 0.09F;
   private static final float TEXT_765 = 0.015F;
   private static final float TEXT_766 = 0.92F;
   private static final float TEXT_767 = 0.7F;
   private static final float TEXT_768 = 0.16F;
   private static final float TEXT_769 = 2.1F;
   private static final float TEXT_770 = 0.55F;
   private static final float TEXT_771 = 0.28F;
   private static final float TEXT_772 = 0.06F;
   private static final double TEXT_773 = 1.55;
   private static final double amount67 = Math.PI;
   private static final double TEXT_774 = 2.0;
   private static final double TEXT_775 = 5.0;
   private static final double TEXT_776 = 1.04;
   private static final double TEXT_777 = 1.04;
   private static final float TEXT_778 = 0.07F;
   private static final float TEXT_779 = 0.7F;
   private static final float TEXT_780 = 0.48F;
   private static final float TEXT_781 = 0.82F;
   private static final double amount68 = Math.PI / 2;
   private static final double amount69 = Math.PI;
   private static final double TEXT_782 = 2.0;
   private static final double TEXT_783 = 5.0;
   private static final double amount70 = 1.0E-6;
   private static final float TEXT_784 = 0.68F;
   private static final float TEXT_785 = 0.72F;
   private static final float TEXT_786 = 1.15F;
   private static final float TEXT_787 = 0.16F;
   private static final double TEXT_788 = 2.0;
   private static final double TEXT_789 = 0.17;
   private static final double TEXT_790 = 22.0;
   private static final float TEXT_791 = 0.46F;
   private static final float TEXT_792 = 2.72F;
   private static final float TEXT_793 = 0.22F;
   private static final float TEXT_794 = 2.6667F;
   private static final float TEXT_795 = 0.48F;
   private static final float TEXT_796 = 0.94F;
   private static final double TEXT_797 = 5.0;
   private static final float TEXT_798 = 13.0F;
   private static final double TEXT_799 = 0.075;
   private static final float TEXT_800 = 0.42F;
   private static final float TEXT_801 = 0.07F;
   private static final float TEXT_802 = 0.105F;
   private static final float TEXT_803 = 0.72F;
   private static final float TEXT_804 = 0.9F;
   private static final float TEXT_805 = 0.5F;
   private static final float TEXT_806 = 0.4F;
   private static final double amount71 = Math.PI * 2;
   private static final float TEXT_807 = 360.0F;
   private static final float TEXT_808 = 0.13F;
   private static final float TEXT_809 = 0.52F;
   private static final float TEXT_810 = 0.82F;
   private static final float TEXT_811 = 0.17F;
   private static final float TEXT_812 = 0.115F;
   private static final float TEXT_813 = 0.085F;
   private static final float TEXT_814 = 0.65F;
   private static final float TEXT_815 = 0.01F;
   private static final double TEXT_816 = 1550.0;
   private static final double amount72 = Math.PI;
   private static final double TEXT_817 = 2.0;
   private static final float TEXT_818 = 10.0F;
   private static final float TEXT_819 = 0.25F;
   private static final double TEXT_820 = 0.5;
   private static final double TEXT_821 = 0.5;
   private static final double TEXT_822 = 0.2875;
   private static final float TEXT_823 = 0.005F;
   private static final float TEXT_824 = 0.008F;
   private static final float TEXT_825 = 0.3F;
   private static final float TEXT_826 = 0.75F;
   private static final float TEXT_827 = 0.65F;
   private static final float TEXT_828 = 0.65F;
   private static final int TEXT_829 = -3329486;
   private static final double TEXT_830 = 5.0;
   private static final float TEXT_831 = 5.0F;
   private static final float TEXT_832 = 0.1F;
   private static final float TEXT_833 = 0.8F;
   private static final double TEXT_834 = 0.5;
   private static final float TEXT_835 = 0.3F;
   private static final float TEXT_836 = 0.2F;
   private static final float TEXT_837 = 0.2F;
   private static final float TEXT_838 = 0.8F;
   private static final float TEXT_839 = 50.0F;
   private static final float TEXT_840 = 0.005F;
   private static final float TEXT_841 = 1800.0F;
   private static final long TEXT_842 = 1500L;
   private static final double TEXT_843 = 2.0;
   private static final double TEXT_844 = 2.0;
   private static final float TEXT_845 = 0.5F;
   private static final double TEXT_846 = -2.0;
   private static final double TEXT_847 = 2.0;
   private static final double TEXT_848 = 2.0;
   private static final double TEXT_849 = 2.0;
   private static final double TEXT_850 = 2.0;
   private static final float TEXT_851 = 0.5F;
   private static final float TEXT_852 = 2000000.0F;
   private static final float TEXT_853 = 10.0F;
   private static final float TEXT_854 = 2.5F;
   private static final float TEXT_855 = 0.7F;
   private static final float TEXT_856 = 14.0F;
   private static final float TEXT_857 = 0.5F;
   private static final float TEXT_858 = 0.5F;
   private static final float TEXT_859 = 0.5F;
   private static final float TEXT_860 = 0.2F;
   private static final float TEXT_861 = 3.5F;
   private static final float TEXT_862 = 15.0F;
   private static final float TEXT_863 = 0.5F;
   private static final double amount73 = Math.PI;
   private static final double TEXT_864 = 2.0;
   private static final long TEXT_865 = 12345L;
   private static final double TEXT_866 = 0.5;
   private static final double TEXT_867 = 0.5;
   private static final double TEXT_868 = 0.5;
   private static final float TEXT_869 = 10.0F;
   private static final float TEXT_870 = 0.15F;
   private static final float TEXT_871 = 0.5882353F;
   private static final double TEXT_872 = 0.5;
   private static final float TEXT_873 = 1.5F;
   private static final float TEXT_874 = 1.5F;
   private static final float TEXT_875 = 1.5F;
   private static final double TEXT_876 = 4.0;
   private static final float TEXT_877 = 8.0F;
   private static final float TEXT_878 = 0.55F;
   private static final float TEXT_879 = 0.2F;
   private static final float TEXT_880 = 0.5F;
   private static final double TEXT_881 = 125.0;
   private static final double TEXT_882 = 0.2;
   private static final double TEXT_883 = 10.0;
   private static final double TEXT_884 = 15.0;
   private static final double TEXT_885 = 0.45;
   private static final double TEXT_886 = 0.45;
   private static final float TEXT_887 = 0.045F;
   private static final double TEXT_888 = 0.35F;
   private static final float TEXT_889 = 0.045F;
   private static final double TEXT_890 = 0.35F;
   private static final float TEXT_891 = 0.045F;
   private static final float TEXT_892 = 0.2F;
   private static final float TEXT_893 = 0.35F;
   private static final float TEXT_894 = 1.5F;
   private static final float TEXT_895 = 2.25F;
   private static final float TEXT_896 = 0.2F;
   private static final long TEXT_897 = 16L;
   private static final double TEXT_898 = 4.0;
   private static final double TEXT_899 = 360.0;
   private static final float TEXT_900 = 0.6F;
   private static final float TEXT_901 = 0.5F;
   private static final float TEXT_902 = 0.4F;
   private static final double TEXT_903 = 360.0;
   private static final double TEXT_904 = 2.0;
   private static final float TEXT_905 = 0.4F;
   private static final float TEXT_906 = 100.0F;
   private static final float TEXT_907 = 0.01F;
   private static final float TEXT_908 = 400.0F;
   private static final float TEXT_909 = 400.0F;
   private static final float TEXT_910 = 800.0F;
   private static final float TEXT_911 = 400.0F;
   private static final float TEXT_912 = 0.01F;
   private static final float TEXT_913 = 0.01F;
   private static final double TEXT_914 = 0.004;
   private static final double amount74 = Math.PI * 2;
   private static final double TEXT_915 = 0.15;
   private static final double TEXT_916 = -1.0;
   private static final double TEXT_917 = 0.8;
   private static final double TEXT_918 = 0.55;
   private static final double TEXT_919 = 0.5;
   private static final double TEXT_920 = 0.04;
   private static final float TEXT_921 = 0.34F;
   private static final float TEXT_922 = 0.21F;
   private static final double TEXT_923 = 1.8;
   private static final float TEXT_924 = 0.2F;
   private static final double amount75 = Math.PI;
   private static final double TEXT_925 = 10.0;
   private static final float TEXT_926 = 0.1F;
   private static final double amount76 = Math.PI;
   private static final double TEXT_927 = 2.0;
   private static final long TEXT_928 = 10L;
   private static final long TEXT_929 = 360L;
   private static final float TEXT_930 = 0.75F;
   private static final float TEXT_931 = 0.75F;
   private static final float TEXT_932 = 0.75F;
   private static final double TEXT_933 = 255.0;
   private static final float TEXT_934 = 180.0F;
   private static final int TEXT_935 = -39836;
   private static final int TEXT_936 = 16777215;
   private static final double TEXT_937 = 2000.0;
   private static final float TEXT_938 = 360.0F;
   private static final float TEXT_939 = 20.0F;
   private static final float TEXT_940 = 0.3F;
   private static final double TEXT_941 = 1.5;
   private static final double TEXT_942 = 0.7F;
   private static final double TEXT_943 = 1.5;
   private static final double TEXT_944 = 0.7F;
   private static final double TEXT_945 = 10430.378350470453;
   private static final int TEXT_946 = 65535;
   private static final double amount77 = Math.PI;
   private static final double TEXT_947 = 2.0;
   private static final double TEXT_948 = 65536.0;
   private static final float TEXT_949 = 0.3F;
   private static final float TEXT_950 = 0.35F;
   private static final float TEXT_951 = 255.0F;
   private static final float TEXT_952 = 0.06F;
   private static final float TEXT_953 = 0.2F;
   private static final float TEXT_954 = 255.0F;
   private static final float TEXT_955 = 0.06F;
   private static final float TEXT_956 = 255.0F;
   private static final long TEXT_957 = 360000L;
   private static final float TEXT_958 = 7.25F;
   private static final float TEXT_959 = 0.001F;
   private static final float TEXT_960 = 1.5F;
   private static final float TEXT_961 = 1.25F;
   private static final float TEXT_962 = 0.5F;
   private static final double TEXT_963 = 0.05;
   private static final float TEXT_964 = 0.15F;
   private static final float TEXT_965 = 19.3F;
   private static final float TEXT_966 = 0.9625F;
   private static final float TEXT_967 = 0.2F;
   private static final float TEXT_968 = 0.4375F;
   private static final float TEXT_969 = 0.22F;
   private static final double TEXT_970 = 2.0;
   private static final float TEXT_971 = 1.5F;
   private static final float TEXT_972 = 1.25F;
   private static final float TEXT_973 = 0.5F;
   private static final long TEXT_974 = 360000L;
   private static final float TEXT_975 = 2.5F;
   private static final float TEXT_976 = 0.3F;
   private static final float TEXT_977 = 0.1F;
   private static final float TEXT_978 = 0.1F;
   private static final float TEXT_979 = 0.3F;
   private static final float TEXT_980 = 0.1F;
   private static final float TEXT_981 = 1.5F;
   private static final float TEXT_982 = 0.2F;
   private static final float TEXT_983 = 0.6F;
   private static final float TEXT_984 = 0.2F;
   private static final float TEXT_985 = 1.5F;
   private static final long TEXT_986 = 133769420L;
   private static final float TEXT_987 = 12.0F;
   private static final float TEXT_988 = -1.0F;
   private static final float TEXT_989 = 360.0F;
   private static final float value43 = Float.MAX_VALUE;
   private static final double TEXT_990 = 240.0;
   private static final float TEXT_991 = 260.0F;
   private static final double TEXT_992 = 0.9;
   private static final float TEXT_993 = 60.0F;
   private static final float TEXT_994 = 0.05F;
   private static final int TEXT_995 = -52686;
   private static final float TEXT_996 = 0.5F;
   private static final float TEXT_997 = 0.5F;
   private static final float TEXT_998 = 0.5F;
   private static final float TEXT_999 = 0.5F;
   private static final float value44 = 1.0E-8F;
   private static final float TEXT_1000 = -1.0F;
   private static final float TEXT_1001 = 1.3F;
   private static final float TEXT_1002 = 1.3F;
   private static final float TEXT_1003 = 1.3F;
   private static final float TEXT_1004 = 0.92F;
   private static final float TEXT_1005 = 1.7F;
   private static final float TEXT_1006 = 0.16F;
   private static final float TEXT_1007 = 0.54F;
   private static final float TEXT_1008 = 0.76F;
   private static final float TEXT_1009 = 0.92F;
   private static final float TEXT_1010 = 4.3F;
   private static final float TEXT_1011 = 0.16F;
   private static final float TEXT_1012 = 1.12F;
   private static final float TEXT_1013 = 0.92F;
   private static final float TEXT_1014 = 8.1F;
   private static final float TEXT_1015 = 0.12F;
   private static final float TEXT_1016 = 12.6F;
   private static final float TEXT_1017 = 0.5F;
   private static final float TEXT_1018 = 0.07F;
   private static final float TEXT_1019 = 17.2F;
   private static final float TEXT_1020 = 0.5F;
   private static final float TEXT_1021 = 0.07F;
   private static final float TEXT_1022 = 0.58F;
   private static final float TEXT_1023 = 0.42F;
   private static final float TEXT_1024 = 0.18F;
   private static final float TEXT_1025 = 0.45F;
   private static final float TEXT_1026 = 0.45F;
   private static final float TEXT_1027 = 0.45F;
   private static final float TEXT_1028 = 0.45F;
   private static final float TEXT_1029 = 0.45F;
   private static final float TEXT_1030 = 0.45F;
   private static final float TEXT_1031 = 0.45F;
   private static final float TEXT_1032 = 0.45F;
   private static final float TEXT_1033 = 0.61F;
   private static final float TEXT_1034 = 23.0F;
   private static final float TEXT_1035 = 1.27F;
   private static final float TEXT_1036 = 51.0F;
   private static final float TEXT_1037 = 17.0F;
   private static final float TEXT_1038 = 1.3F;
   private static final float TEXT_1039 = 1.3F;
   private static final float TEXT_1040 = 1.3F;
   private static final float TEXT_1041 = 0.62F;
   private static final float TEXT_1042 = 0.92F;
   private static final float TEXT_1043 = 1.7F;
   private static final float TEXT_1044 = 0.16F;
   private static final float TEXT_1045 = 0.76F;
   private static final float TEXT_1046 = 0.92F;
   private static final float TEXT_1047 = 4.3F;
   private static final float TEXT_1048 = 0.16F;
   private static final float TEXT_1049 = 0.76F;
   private static final float TEXT_1050 = 0.92F;
   private static final float TEXT_1051 = 8.1F;
   private static final float TEXT_1052 = 0.16F;
   private static final float TEXT_1053 = 12.6F;
   private static final float TEXT_1054 = 0.5F;
   private static final float TEXT_1055 = 0.08F;
   private static final float TEXT_1056 = 17.2F;
   private static final float TEXT_1057 = 0.5F;
   private static final float TEXT_1058 = 0.08F;
   private static final float TEXT_1059 = 0.58F;
   private static final float TEXT_1060 = 0.6F;
   private static final float TEXT_1061 = 0.6F;
   private static final float TEXT_1062 = 0.6F;
   private static final float TEXT_1063 = 0.6F;
   private static final float TEXT_1064 = 0.6F;
   private static final float TEXT_1065 = 0.6F;
   private static final float TEXT_1066 = 0.6F;
   private static final float TEXT_1067 = 0.6F;
   private static final float TEXT_1068 = 78.233F;
   private static final float TEXT_1069 = 43758.547F;
   private static final float TEXT_1070 = 0.5F;
   private static final float value45 = 1.0E-8F;
   private static final float TEXT_1071 = -1.0F;
   private static final float TEXT_1072 = 1.34F;
   private static final float TEXT_1073 = 1.34F;
   private static final float TEXT_1074 = 0.84F;
   private static final float TEXT_1075 = 0.36F;
   private static final float TEXT_1076 = 1.12F;
   private static final float TEXT_1077 = 0.5F;
   private static final float TEXT_1078 = 0.5F;
   private static final float TEXT_1079 = 0.5F;
   private static final float TEXT_1080 = 0.5F;
   private static final float TEXT_1081 = 0.5F;
   private static final float TEXT_1082 = 0.5F;
   private static final float TEXT_1083 = 0.5F;
   private static final float TEXT_1084 = 0.5F;
   private static final float TEXT_1085 = 0.5F;
   private static final float TEXT_1086 = 0.5F;
   private static final float TEXT_1087 = 0.5F;
   private static final float TEXT_1088 = 0.5F;
   private static final float TEXT_1089 = 0.5F;
   private static final float TEXT_1090 = 0.5F;
   private static final float TEXT_1091 = 0.5F;
   private static final float TEXT_1092 = 0.5F;
   private static final float TEXT_1093 = 0.5F;
   private static final float TEXT_1094 = 0.5F;
   private static final float TEXT_1095 = 0.5F;
   private static final float TEXT_1096 = 0.5F;
   private static final float TEXT_1097 = 0.5F;
   private static final float TEXT_1098 = 0.5F;
   private static final float TEXT_1099 = 255.0F;
   private static final float TEXT_1100 = 0.5F;
   private static final float TEXT_1101 = 255.0F;
   private static final float TEXT_1102 = 10.0F;
   private static final float TEXT_1103 = 360.0F;
   private static final float TEXT_1104 = 0.5F;
   private static final long TEXT_1105 = 4L;
   private static final long TEXT_1106 = 360L;
   private static final float TEXT_1107 = 180.0F;
   private static final float TEXT_1108 = 0.85F;
   private static final float TEXT_1109 = 3.0F;
   private static final String SAMPLER0 = "Sampler0";
   private static final String TARGETESPMASK = "targetEspMask";
   private static final String TARGETESPMASKVERTICES = "targetEspMaskVertices";
   private static final String TARGETESPCOLOR = "targetEspColor";
   private static final String TARGETESPCOLORVERTICES = "targetEspColorVertices";
   private static final String TARGETESP = "targetEsp";
   private static final String TARGETESPVERTICES = "targetEspVertices";
   private static final int TEXT_1110 = 16777215;
   private static final String TARGETESPTRIANGLELINES = "targetEspTriangleLines";
   private static final String TARGETESPTRIANGLELINES2 = "targetEspTriangleLines";
   private static final String TARGETESPLIGHTNINGCORE = "targetEspLightningCore";
   private static final String TARGETESPCUBECOMPOSITE = "targetEspCubeComposite";
   private static final String DIMASIK = "dimasik";
   private static final String ICONS_WORLD_RENDER = "icons/world_render/target.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String ICONS_WORLD_RENDER2 = "icons/world_render/target1.png";
   private static final String DIMASIK3 = "dimasik";
   private static final String ICONS_WORLD_RENDER3 = "icons/world_render/firepart2.png";
   private static final String DIMASIK4 = "dimasik";
   private static final String TEXTURES_TARGETESP_ZENITH = "textures/targetesp/zenith_ghost.png";
   private static final String DIMASIK5 = "dimasik";
   private static final String ICONS_WORLD_RENDER4 = "icons/world_render/bloom.png";
   private static final String DIMASIK6 = "dimasik";
   private static final String IMAGES_PARTICLES_BLOOM = "images/particles/bloom.png";
   private static final String DIMASIK7 = "dimasik";
   private static final String IMAGES_PARTICLES_BLOOM2 = "images/particles/bloom.png";
   private static final String DIMASIK8 = "dimasik";
   private static final String IMAGES_TARGETESP_GLOW = "images/targetesp/glow.png";
   private static final String DIMASIK9 = "dimasik";
   private static final String TEXTURES_TARGETESP_LIGHTNING = "textures/targetesp/lightning_arc.png";
   private static final String DIMASIK_TARGET_ESP = "dimasik/target_esp";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER02 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP2 = "dimasik/target_esp_ghost_no_depth";
   private static final String ZENITH_TARGET_ESP = "zenith_target_esp";
   private static final String ZENITH_TARGET_ESP2 = "zenith_target_esp";
   private static final String SAMPLER03 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP3 = "dimasik/target_esp_ghost_depth";
   private static final String ZENITH_TARGET_ESP3 = "zenith_target_esp";
   private static final String ZENITH_TARGET_ESP4 = "zenith_target_esp";
   private static final String SAMPLER04 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP4 = "dimasik/target_esp_crystal_color";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final String DIMASIK_TARGET_ESP5 = "dimasik/target_esp_crystal_color_no_depth";
   private static final String TARGET_ESP_CRYSTAL3 = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL4 = "target_esp_crystal";
   private static final String DIMASIK_TARGET_ESP6 = "dimasik/target_esp_crystal_glow_depth";
   private static final String DEAD_CHAMS3 = "dead_chams";
   private static final String DEAD_CHAMS4 = "dead_chams";
   private static final String SAMPLER05 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP7 = "dimasik/target_esp_orbit_crystal_depth";
   private static final String TARGET_ESP_CRYSTAL5 = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL6 = "target_esp_crystal";
   private static final String DIMASIK_TARGET_ESP8 = "dimasik/target_esp_orbit_crystal_no_depth";
   private static final String TARGET_ESP_CRYSTAL7 = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL8 = "target_esp_crystal";
   private static final String DIMASIK_TARGET_ESP9 = "dimasik/target_esp_orbit_glow_depth";
   private static final String TARGET_ESP_ORBIT = "target_esp_orbit_glow";
   private static final String TARGET_ESP_ORBIT2 = "target_esp_orbit_glow";
   private static final String SAMPLER06 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP10 = "dimasik/target_esp_orbit_glow_no_depth";
   private static final String TARGET_ESP_ORBIT3 = "target_esp_orbit_glow";
   private static final String TARGET_ESP_ORBIT4 = "target_esp_orbit_glow";
   private static final String SAMPLER07 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP11 = "dimasik/target_esp_ring";
   private static final String TARGET_ESP_RING = "target_esp_ring";
   private static final String TARGET_ESP_RING2 = "target_esp_ring";
   private static final String DIMASIK_TARGET_ESP12 = "dimasik/target_esp_hoop";
   private static final String TARGET_ESP_RING3 = "target_esp_ring";
   private static final String TARGET_ESP_RING4 = "target_esp_ring";
   private static final String DIMASIK_TARGET_ESP13 = "dimasik/target_esp_ring_wave";
   private static final String TARGET_ESP_CUBE2 = "target_esp_cube";
   private static final String TARGET_ESP_CUBE3 = "target_esp_cube";
   private static final String DIMASIK_TARGET_ESP14 = "dimasik/target_esp_cube";
   private static final String TARGET_ESP_CUBE4 = "target_esp_cube";
   private static final String TARGET_ESP_CUBE5 = "target_esp_cube";
   private static final String DIMASIK_TARGET_ESP15 = "dimasik/target_esp_cube_composite";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String TARGET_ESP_CUBE6 = "target_esp_cube_composite";
   private static final String INSAMPLER3 = "InSampler";
   private static final String DIMASIK_TARGET_ESP16 = "dimasik/target_esp_lightning_arc";
   private static final String DEAD_CHAMS5 = "dead_chams";
   private static final String DEAD_CHAMS6 = "dead_chams";
   private static final String SAMPLER08 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP17 = "dimasik/target_esp_lightning_arc_depth";
   private static final String DEAD_CHAMS7 = "dead_chams";
   private static final String DEAD_CHAMS8 = "dead_chams";
   private static final String SAMPLER09 = "Sampler0";
   private static final String DIMASIK_TARGET_ESP18 = "dimasik/target_esp_lightning";
   private static final String TARGET_ESP_LIGHTNING2 = "target_esp_lightning";
   private static final String TARGET_ESP_LIGHTNING3 = "target_esp_lightning";
   private static final String DIMASIK_TARGET_ESP19 = "dimasik/target_esp_lightning_core";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String TARGET_ESP_LIGHTNING4 = "target_esp_lightning_core";
   private static final String INSAMPLER4 = "InSampler";
   private static final String DIMASIK_TARGET_ESP20 = "dimasik/target_esp_triangle_lines";
   private static final String DIMASIK_TARGET_ESP21 = "dimasik/target_esp_pentagram";
   private static final String GLOBALS = "Globals";
   private static final String TARGET_ESP_PENTAGRAM = "target_esp_pentagram";
   private static final String TARGET_ESP_PENTAGRAM2 = "target_esp_pentagram";
   private static final float TEXT_1111 = 1.5F;
   private static final float TEXT_1112 = -1.5F;
   private static final float TEXT_1113 = -1.0F;
   private static final float TEXT_1114 = -1.0F;
   private static final float TEXT_1115 = 0.8F;
   private static final float TEXT_1116 = 0.6F;
   private static final float TEXT_1117 = 0.9F;
   private static final float TEXT_1118 = 0.7F;
   private static final float TEXT_1119 = 0.5F;
   private static final float TEXT_1120 = 0.4F;
   private static final float TEXT_1121 = 0.6F;
   private static final int count32 = Integer.MIN_VALUE;
   private static final int count33 = Integer.MIN_VALUE;
   private static final int TEXT_1122 = -11486721;
   private static final float TEXT_1123 = 1.2F;
   private static final String TYPE_16 = "Тип 1";
   private static final String TYPE_17 = "Тип 1";
   private static final int count34 = Integer.MIN_VALUE;
   private static final String TYPE_18 = "Тип 1";
   private static final String TYPE_19 = "Тип 1";
   private static final String TYPE_26 = "Тип 2";
   private static final int count35 = Integer.MIN_VALUE;
   private static final int count36 = Integer.MIN_VALUE;
   private static final float TEXT_1124 = 12.0F;
   private static final String PRIVATE_GLOW = "private/glow";
   private static final String DIMASIK_TARGET_ESP22 = "dimasik/target_esp_private_depth";
   private static final String DIMASIK_TARGET_ESP23 = "dimasik/target_esp_private_no_depth";
   private static final float TEXT_1125 = 0.2F;
   private static final int count37 = Integer.MIN_VALUE;

   public static boolean isActive() {
      return entity != null && value22 > TEXT_33;
   }

   private static void renderAura(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      float var6 = easeOutCubic(var4);
      if (!(var6 <= TEXT_719)) {
         float var7 = var2.getBbHeight();
         float var8 = Mth.lerp(var6, TEXT_720, 1.0F) * easeOutBack(value22);
         var8 *= 1.0F + var5 * TEXT_721;
         float var9 = 1.0F + TEXT_722 * (float)Math.sin(value23 * TEXT_723);
         float var10 = Math.max(TEXT_724, var2.getBbWidth() * TEXT_725 + TEXT_726) * var8 * var9;
         Matrix4f var11 = var0.getPoseStack().last().pose();
         BufferBuilder var12 = getQuadBuffer();
         Vec3[] var13 = rotatePlane(buildBasis(new Vec3(0.0, 1.0, 0.0)), -value23 * TEXT_727);
         renderBeam(var12, var11, var1.add(0.0, TEXT_728, 0.0), var13[0], var13[1], var10 * TEXT_729, applyAlpha(lerpColorToWhite(var3, TEXT_730), var6 * TEXT_731));
         double var14 = value23 * TEXT_732 + var2.getId() * TEXT_733;
         double var16 = Math.toRadians(TEXT_734 + TEXT_735 * Math.sin(value23 * TEXT_736));
         Vec3 var18 = new Vec3(Math.sin(var16) * Math.cos(var14), Math.cos(var16), Math.sin(var16) * Math.sin(var14));
         Vec3[] var19 = rotatePlane(buildBasis(var18), value23 * TEXT_737);
         Vec3 var20 = var1.add(0.0, var7 * TEXT_738, 0.0);
         renderBeam(var12, var11, var20, var19[0], var19[1], var10, applyAlpha(var3, var6 * (TEXT_739 + var5 * TEXT_740)));
         drawMesh(var12, pipeline21, true);
         float var21 = var10 * TEXT_741;
         BufferBuilder var22 = getQuadBuffer();
         renderBillboard(var22, var11, var20.x, var20.y, var20.z, var10 * (TEXT_742 + var5 * TEXT_743), applyAlpha(lerpColorToWhite(var3, TEXT_744), var6 * (TEXT_745 + var5 * TEXT_746)));
         renderBillboard(var22, var11, var20.x, var20.y, var20.z, var10 * TEXT_747, applyAlpha(lerpColorToWhite(var3, TEXT_748), var6 * (TEXT_749 + var5 * TEXT_750)));

         for (int var23 = 0; var23 < 5; var23++) {
            Vec3 var24 = computeSpiralPoint(var20, var19[0], var19[1], var21, var23);
            float var25 = TEXT_751 + TEXT_752 * (float)Math.sin(value23 * TEXT_753 + var23 * TEXT_754);
            renderBillboard(var22, var11, var24.x, var24.y, var24.z, TEXT_755 * var25, applyAlpha(lerpColorToWhite(var3, TEXT_756), var6 * TEXT_757));
            renderBillboard(var22, var11, var24.x, var24.y, var24.z, TEXT_758 * var25, applyAlpha(lerpColorToWhite(var3, TEXT_759), var6 * TEXT_760));
         }

         int[] var35 = new int[]{0, 2, 4, 1, 3};

         for (int var36 = 0; var36 < 3; var36++) {
            float var38 = (value23 * TEXT_761 + var36 / TEXT_762) % 1.0F;
            float var26 = var38 * TEXT_763;
            int var27 = Math.min(4, (int)var26);
            float var28 = var26 - var27;
            Vec3 var29 = computeSpiralPoint(var20, var19[0], var19[1], var21, var35[var27]);
            Vec3 var30 = computeSpiralPoint(var20, var19[0], var19[1], var21, var35[(var27 + 1) % 5]);
            Vec3 var31 = var29.lerp(var30, var28);
            float var32 = TEXT_764 - var36 * TEXT_765;
            renderBillboard(var22, var11, var31.x, var31.y, var31.z, var32, applyAlpha(lerpColorToWhite(var3, TEXT_766), var6 * (TEXT_767 - var36 * TEXT_768)));
            renderBillboard(var22, var11, var31.x, var31.y, var31.z, var32 * TEXT_769, applyAlpha(lerpColorToWhite(var3, TEXT_770), var6 * (TEXT_771 - var36 * TEXT_772)));
         }

         for (int var37 = 0; var37 < 5; var37++) {
            double var39 = value23 * TEXT_773 + var37 * amount67 * TEXT_774 / TEXT_775;
            Vec3 var40 = var20.add(var19[0].scale(Math.cos(var39) * var10 * TEXT_776)).add(var19[1].scale(Math.sin(var39) * var10 * TEXT_777));
            renderBillboard(var22, var11, var40.x, var40.y, var40.z, TEXT_778, applyAlpha(lerpColorToWhite(var3, TEXT_779), var6 * TEXT_780));
         }

         renderTextured(var22, identifier5, true);
      }
   }

   private static void renderSpark(BufferBuilder var0, PoseStack var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      float var9 = var7 * TEXT_1070;
      float var10 = -var2;
      float var11 = var9 - var3;
      float var12 = -var4;
      float var13 = var10 * var10 + var11 * var11 + var12 * var12;
      if (var13 > value45) {
         float var14 = 1.0F / (float)Math.sqrt(var13);
         float var15 = Mth.clamp(var11 * var14, TEXT_1071, 1.0F);
         float var16 = (float)Math.toDegrees(Math.atan2(var10, var12));
         float var17 = -((float)Math.toDegrees(Math.asin(var15)));
         var1.mulPose(Axis.YP.rotationDegrees(var16));
         var1.mulPose(Axis.XP.rotationDegrees(var17));
      }

      var1.mulPose(Axis.ZP.rotationDegrees(var8));
      var1.scale(var5 * TEXT_1072, var5 * TEXT_1073, var5 * TEXT_1074);
      Matrix4f var18 = var1.last().pose();
      float var19 = TEXT_1075;
      float var20 = TEXT_1076;
      drawTriangle(var0, var18, 0.0F, 0.0F, var20, -var19, 0.0F, 0.0F, 0.0F, var19, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, var20, 0.0F, var19, 0.0F, var19, 0.0F, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, var20, var19, 0.0F, 0.0F, 0.0F, -var19, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, var20, 0.0F, -var19, 0.0F, -var19, 0.0F, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, -var20, 0.0F, var19, 0.0F, -var19, 0.0F, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, -var20, var19, 0.0F, 0.0F, 0.0F, var19, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, -var20, 0.0F, -var19, 0.0F, var19, 0.0F, 0.0F, var6);
      drawTriangle(var0, var18, 0.0F, 0.0F, -var20, -var19, 0.0F, 0.0F, 0.0F, -var19, 0.0F, var6);
      var1.popPose();
   }

   private static float getWaveProgress(int var0, int var1) {
      float var2 = (float)var0 / Math.max(1, var1 - 1);
      return TEXT_447 + TEXT_448 * (float)Math.sin(amount46 * Math.pow(var2, TEXT_449));
   }

   private static void renderAura(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      updateTargetPoints(var2);
      float var8 = (float)(var6 % TEXT_46) / TEXT_47;
      float var9 = (float)var6 * TEXT_48;
      float var10 = TEXT_49 - TEXT_50 * var5;
      float var11 = (float)Math.sin(Math.toRadians(var8));
      float var12 = (float)Math.cos(Math.toRadians(var8));
      BufferBuilder var13 = getQuadBuffer();
      PoseStack var14 = var0.getPoseStack();

      for (int var15 = 0; var15 < vectorList2.size(); var15++) {
         Vector3f var16 = vectorList2.get(var15);
         float var17 = var16.x * var12 - var16.z * var11;
         float var18 = var16.x * var11 + var16.z * var12;
         float var19 = var17 * var10;
         float var20 = var18 * var10;
         float var21 = var16.y + (float)(TEXT_51 * Math.sin(var9 * TEXT_52 + var15 * TEXT_53));
         renderBillboard(var13, var14, var1.x + var19, var1.y + var21, var1.z + var20, TEXT_54, applyAlpha(var3, var5 * TEXT_55));
         renderBillboard(var13, var14, var1.x + var19, var1.y + var21, var1.z + var20, TEXT_56, applyAlpha(lerpColorToWhite(var3, TEXT_57), var5 * TEXT_58));
      }

      drawMesh(var13, identifier5, true, getPipeline3());
      BufferBuilder var32 = getQuadBuffer();

      for (int var33 = 0; var33 < vectorList2.size(); var33++) {
         Vector3f var34 = vectorList2.get(var33);
         float var35 = var34.x * var12 - var34.z * var11;
         float var36 = var34.x * var11 + var34.z * var12;
         float var37 = var35 * var10;
         float var38 = var36 * var10;
         float var22 = var34.y + (float)(TEXT_59 * Math.sin(var9 * TEXT_60 + var33 * TEXT_61));
         float var23 = var8 * (var33 % 2 == 0 ? TEXT_62 : TEXT_63) + var33 * TEXT_64;
         float var24 = (float)Math.sin(var33 * TEXT_65 + TEXT_66) * TEXT_67;
         var24 -= (float)Math.floor(var24);
         float var25 = TEXT_68 + var24 * TEXT_69;
         float var26 = TEXT_70 + ((float)Math.sin(var9 * TEXT_71 + var33 * TEXT_72) + 1.0F) * TEXT_73;
         int var27 = ColorHelper.packArgb(
            ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), Math.round(TEXT_74 * var5)
         );
         int var28 = ColorHelper.packArgb(
            ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), Math.round(TEXT_75 * var5)
         );
         int var29 = lerpColorToWhite(var27, var26);
         int var30 = ColorHelper.lerpColor(var29, -1, TEXT_76);
         var14.pushPose();
         var14.translate(var1.x, var1.y, var1.z);
         renderParticle(var32, var14, var37, var22, var38, var25 * TEXT_77, var29, var30, var23, true, var33, true);
         renderParticle(var32, var14, var37, var22, var38, var25, var29, var30, var23, true, var33, false);
         var14.popPose();
      }

      drawMeshOverlay(var32, getPipeline());
   }

   private static void renderColoredQuad(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      addColoredVertex(var0, var1, var2, var3, var4, var5, var6, ColorHelper.toVector4f(var7));
   }

   private static void renderGlow(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, int var8, float var9) {
      if (!(var9 <= TEXT_295)) {
         float var10 = smoothstep(value28);
         double var11 = TEXT_296 * var10;
         int var13 = applyAlpha(var8, var9);
         int var14 = applyAlpha(var8, var9 * TEXT_297);
         float var15 = TEXT_298 + TEXT_299 * (1.0F - var10);
         double var16 = TEXT_300 * var10;

         for (int var18 = 0; var18 < 26; var18++) {
            double var19 = amount29 * var18 / TEXT_301 + amount8 * TEXT_302;
            double var21 = var2 + Math.cos(var19) * var11;
            double var23 = var6 + Math.sin(var19) * var11;
            double var25 = var4 + Math.sin(var19 * TEXT_303 + value28 * TEXT_304) * var16 * TEXT_305;
            renderBillboard(var0, var1, var21, var25, var23, var15, var13);
            renderBillboard(var0, var1, var21, var25, var23, var15 * TEXT_306, var14);
         }
      }
   }

   private static void renderRing(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      BufferBuilder var5 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      Vec3 var6 = var1.subtract(mc.gameRenderer.mainCamera().position());
      PoseStack var7 = new PoseStack();
      var7.mulPose(var0.getPoseStack().last().pose());
      double var8 = value23 * TEXT_990;
      Quaternionf var10 = mc.gameRenderer.mainCamera().rotation();
      SpiralParticles.renderSpiral(var2.getBbWidth(), var2.getBbHeight(), var8, var4, value36, count17, (var5x, var6x, var7x, var8x, var9) -> {
         if (var9 != 0) {
            var7.pushPose();
            var7.translate(var6.x + var5x, var6.y + var6x, var6.z + var7x);
            var7.mulPose(var10);
            GlowPipelineFactory.addQuad(var5, var7.last().pose(), var8x, var3 & TEXT_1110 | var9 << 24);
            var7.popPose();
         }
      });
      drawMesh(var5, identifier10, false, enabled13 ? pipeline23 : pipeline22);
   }

   private static float fbm(float var0, float var1) {
      float var2 = 0.0F;
      float var3 = TEXT_458;
      float var4 = 1.0F;

      for (int var5 = 0; var5 < 4; var5++) {
         var2 += sampleNoise(var0 * var4, var1 * var4) * var3;
         var4 *= TEXT_459;
         var3 *= TEXT_460;
      }

      return Mth.clamp(var2, 0.0F, 1.0F);
   }

   private static void renderSpark(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      if (count12 != var2.getId()) {
         auraSparkList.clear();
         time18 = 0L;
         count12 = var2.getId();
      }

      Vec3 var5 = mc.gameRenderer.mainCamera().position();
      double var6 = var1.x;
      double var8 = var1.y + var2.getBbHeight() / TEXT_258;
      double var10 = var1.z;
      double var12 = var6 - var5.x;
      double var14 = var8 - var5.y;
      double var16 = var10 - var5.z;
      long var18 = System.currentTimeMillis();
      PoseStack var20 = var0.getPoseStack();
      BufferBuilder var21 = getQuadBuffer();
      updateSparks(var20, var21, var5, var4, var3);

      for (int var22 = 0; var22 < 20; var22++) {
         float var23 = 1.0F - var22 / TEXT_259 * TEXT_260;
         double var24 = TEXT_261 * (var18 - var22 * TEXT_262) / TEXT_263;
         float var26 = (float)(TEXT_264 * var23);
         renderBeam(var20, var21, var12, var14, var16, var24, 1.0, 1.0, TEXT_265, var26, var4, var3);
         renderBeam(var20, var21, var12, var14, var16, var24, TEXT_266, 1.0, TEXT_267, var26, var4, var3);
         renderBeam(var20, var21, var12, var14, var16, var24, TEXT_268, TEXT_269, 1.0, var26, var4, var3);
      }

      renderParticles(var6, var8, var10, var18, var4);
      renderTextured(var21, identifier3, true);
   }

   private static int lerpColorToWhite(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorHelper.packArgb(
         Math.round(Mth.lerpInt(var1, ColorHelper.getRed(var0), 255)),
         Math.round(Mth.lerpInt(var1, ColorHelper.getGreen(var0), 255)),
         Math.round(Mth.lerpInt(var1, ColorHelper.getBlue(var0), 255)),
         ColorHelper.getAlpha(var0)
      );
   }

   private static void renderCube(
      BufferBuilder var0,
      Matrix4f var1,
      Vec3 var2,
      Vec3 var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      float var16,
      int var17
   ) {
      for (int var18 = -1; var18 <= 1; var18 += 2) {
         for (int var19 = -1; var19 <= 1; var19 += 2) {
            for (int var20 = -1; var20 <= 1; var20 += 2) {
               double var21 = 1.0 - Math.pow(1.0F - var16, TEXT_222);
               Vec3 var23 = rotateVec(new Vec3(var18 * var8, var19 * var8, var20 * var8), var4, var6, 0.0);
               Vec3 var24 = new Vec3(var23.x, 0.0, var23.z).normalize();
               double var25 = var21 * (TEXT_223 + (var19 > 0 ? TEXT_224 : 0.0) + (var18 * var20 > 0 ? TEXT_225 : 0.0));
               double var27 = predictMotion(var23.y, var14, var16, var18, var19, var20);
               Vec3 var29 = new Vec3(var23.x + var24.x * var25, var27, var23.z + var24.z * var25);
               double var30 = var21 * (TEXT_226 + (var18 * var19 * var20 > 0 ? TEXT_227 : TEXT_228));
               Vec3 var32 = rotateVec(new Vec3(-var18, 0.0, 0.0), var4, var6, 0.0);
               Vec3 var33 = rotateVec(new Vec3(0.0, -var19, 0.0), var4, var6, 0.0);
               Vec3 var34 = rotateVec(new Vec3(0.0, 0.0, -var20), var4, var6, 0.0);
               var32 = rotateVec(var32, var30 * var20, var30 * var19, var30 * var18);
               var33 = rotateVec(var33, var30 * var20, var30 * var19, var30 * var18);
               var34 = rotateVec(var34, var30 * var20, var30 * var19, var30 * var18);
               renderBeams(var0, var1, var2, var3, var29, var32, var33, var34, var10, var12, var17);
            }
         }
      }
   }

   private static int pulseColor(int var0, int var1, float var2) {
      float var3 = ((float)System.currentTimeMillis() / TEXT_1102 + var2) % TEXT_1103;
      float var4 = ((float)Math.sin(Math.toRadians(var3)) + 1.0F) * TEXT_1104;
      return ColorHelper.lerpColor(var0, var1, var4);
   }

   private static Vec3[] rotatePlane(Vec3[] var0, double var1) {
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      Vec3 var7 = var0[0];
      Vec3 var8 = var0[1];
      return new Vec3[]{var7.scale(var3).add(var8.scale(var5)), var7.scale(-var5).add(var8.scale(var3))};
   }

   private static RenderPipeline getPipeline() {
      return enabled3 ? pipeline5 : pipeline4;
   }

   private static void renderCircle(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, float var8, float var9, float var10, int var11) {
      Vector4f var12 = ColorHelper.toVector4f(var11);
      float var13 = var8 * TEXT_998;
      float var14 = (float)Math.toRadians(var9);
      float var15 = (float)Math.toRadians(var10);
      float var16 = (float)Math.cos(var14) * var13;
      float var17 = (float)Math.sin(var14) * var13;
      float var18 = (float)Math.sin(var14) * (float)Math.sin(var15) * var13;
      float var19 = (float)Math.cos(var15) * var13;
      float var20 = -((float)Math.cos(var14)) * (float)Math.sin(var15) * var13;
      addColoredVertex(var0, var1, (float)var2 - var16 - var18, (float)var4 - var19, (float)var6 - var17 - var20, 0.0F, 1.0F, var12);
      addColoredVertex(var0, var1, (float)var2 - var16 + var18, (float)var4 + var19, (float)var6 - var17 + var20, 0.0F, 0.0F, var12);
      addColoredVertex(var0, var1, (float)var2 + var16 + var18, (float)var4 + var19, (float)var6 + var17 + var20, 1.0F, 0.0F, var12);
      addColoredVertex(var0, var1, (float)var2 + var16 - var18, (float)var4 - var19, (float)var6 + var17 - var20, 1.0F, 1.0F, var12);
   }

   private static Vec3 computeSpiralPoint(Vec3 var0, Vec3 var1, Vec3 var2, float var3, int var4) {
      double var5 = amount68 + var4 * amount69 * TEXT_782 / TEXT_783;
      return var0.add(var1.scale(Math.cos(var5) * var3)).add(var2.scale(Math.sin(var5) * var3));
   }

   private static TextureTarget ensureTextureTarget(int var0, int var1) {
      if (textureTarget == null) {
         textureTarget = new TextureTarget(TARGET_ESP_LIGHTNING, var0, var1, true, GpuFormat.RGBA8_UNORM);
      } else if (textureTarget.width != var0 || textureTarget.height != var1) {
         textureTarget.resize(var0, var1);
      }

      return textureTarget;
   }

   private static void drawMeshOverlay(BufferBuilder var0, RenderPipeline var1) {
      drawMesh(var0, var1, false);
   }

   private static int applyHurtFlash(LivingEntity var0, int var1, float var2, long var3) {
      if (count18 != var0.getId()) {
         count18 = var0.getId();
         count19 = var0.hurtTime;
         time21 = 0L;
         value37 = 0.0F;
      }

      if (var0.hurtTime > count19) {
         time21 = var3;
      }

      count19 = var0.hurtTime;
      if (!enabled2) {
         value37 = 0.0F;
         return var1;
      } else {
         float var5 = Mth.clamp((float)(var3 - time21) / TEXT_991, 0.0F, 1.0F);
         float var6 = 1.0F - easeOutCubic(var5);
         float var7 = 1.0F - (float)Math.pow(TEXT_992, var2 * TEXT_993);
         value37 = Mth.lerp(var7, value37, var6);
         return value37 < TEXT_994 ? var1 : ColorHelper.lerpColor(var1, TEXT_995, value37);
      }
   }

   private static float easeInOutQuint(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * TEXT_450 - TEXT_451) + TEXT_452);
   }

   private static List<Vec3> buildLightningPoints(Vec3 var0, Vec3 var1, int var2, double var3) {
      if (var2 <= 0) {
         ArrayList var13 = new ArrayList(2);
         var13.add(var0);
         var13.add(var1);
         return var13;
      } else {
         Vec3 var5 = var1.subtract(var0);
         Vec3 var6 = var0.add(var5.scale(TEXT_508));
         Vec3 var7 = randomTangent(var5);
         double var8 = (random.nextDouble() - TEXT_509) * TEXT_510 * var3;
         Vec3 var10 = var6.add(var7.scale(var8));
         List var11 = buildLightningPoints(var0, var10, var2 - 1, var3 * TEXT_511);
         List var12 = buildLightningPoints(var10, var1, var2 - 1, var3 * TEXT_512);
         var11.remove(var11.size() - 1);
         var11.addAll(var12);
         return var11;
      }
   }

   private static RenderPipeline getPipeline2() {
      return enabled3 ? pipeline8 : pipeline7;
   }

   private static void drawMesh(BufferBuilder var0, Identifier var1, boolean var2, RenderPipeline var3) {
      MeshData var4 = var0.build();
      if (var4 != null) {
         GpuBuffer var5 = null;

         try {
            DrawState var6 = var4.drawState();
            int var7 = var6.indexCount();
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
            GpuBuffer var9 = var8.getBuffer(var7);
            IndexType var10 = var8.type();
            var5 = RenderSystem.getDevice().createBuffer(() -> TARGETESPVERTICES, 32, var4.vertexBuffer());
            if (var2 && enabled6) {
               GlowDistortionRenderer.renderer.drawQuads(var5, var9, var10, var7, value33);
            }

            RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
            CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
            AbstractTexture var13 = mc.getTextureManager().getTexture(var1);
            RenderPass var14 = var12.createRenderPass(
               () -> TARGETESP, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var14);
               var14.setPipeline(var3);
               var14.bindTexture(SAMPLER0, var13.getTextureView(), var13.getSampler());
               var14.setVertexBuffer(0, var5.slice());
               var14.setIndexBuffer(var9, var10);
               var14.drawIndexed(var7, 1, 0, 0, 0);
            } catch (Throwable var22) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var21) {
                     var22.addSuppressed(var21);
                  }
               }

               throw var22;
            }

            if (var14 != null) {
               var14.close();
            }
         } finally {
            if (var5 != null) {
               var5.close();
            }

            var4.close();
         }
      }
   }

   private static RenderPipeline getPipeline3() {
      return enabled3 ? pipeline : pipeline6;
   }

   private static float smoothstep(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (TEXT_1109 - 2.0F * var0);
   }

   private static void drawEffectSimple(BufferBuilder var0, Identifier var1) {
      renderTextured(var0, var1, false);
   }

   private static void renderTrail(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, float var4, int var5, float var6, float var7) {
      int var8 = var2.size() - 1;
      if (var8 > 0 && !(var3 <= 0.0F) && !(var4 <= value42)) {
         float var9 = var3 * var8;

         for (int var10 = 0; var10 < var8 && !(var9 <= var10); var10++) {
            float var11 = Mth.clamp(var9 - var10, 0.0F, 1.0F);
            float var12 = pseudoRandom2(var10 + 1, var6);
            float var13 = 1.0F - smoothstep(Mth.clamp((var7 - var12 * TEXT_593) / TEXT_594, 0.0F, 1.0F));
            if (!(var13 <= TEXT_595)) {
               Vec3 var14 = (Vec3)var2.get(var10);
               Vec3 var15 = (Vec3)var2.get(var10 + 1);
               Vec3 var16 = var11 < 1.0F ? var14.lerp(var15, var11) : var15;
               Vec3 var17 = var16.subtract(var14);
               if (!(var17.lengthSqr() < amount60)) {
                  var17 = var17.normalize();
                  Vec3 var18 = Math.abs(var17.y) < TEXT_596 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
                  Vec3 var19 = var17.cross(var18);
                  if (var19.lengthSqr() < amount61) {
                     var19 = new Vec3(0.0, 0.0, 1.0);
                  }

                  var19 = var19.normalize();
                  Vec3 var20 = var17.cross(var19).normalize();
                  if (var10 > 0) {
                     var14 = var14.subtract(var17.scale(var4 * TEXT_597));
                  }

                  if (var11 >= 1.0F && var10 < var8 - 1) {
                     var16 = var16.add(var17.scale(var4 * TEXT_598));
                  }

                  float var21 = (var10 + var11 * TEXT_599) / var8;
                  float var22 = Mth.lerp(var21, TEXT_600, TEXT_601);
                  float var23 = var11 < 1.0F ? TEXT_602 : 1.0F;
                  float var24 = var4 * var22 * var23;
                  float var25 = var24 * Mth.lerp(var11, 1.0F, TEXT_603);
                  float var26 = (1.0F - var21 * TEXT_604) * (TEXT_605 + var12 * TEXT_606) * var13;
                  int var27 = applyAlpha(var5, var26);
                  byte var28 = 6;

                  for (int var29 = 0; var29 < var28; var29++) {
                     double var30 = amount62 * var29 / var28;
                     double var32 = amount63 * (var29 + 1) / var28;
                     Vec3 var34 = var14.add(var19.scale(Math.cos(var30) * var24)).add(var20.scale(Math.sin(var30) * var24));
                     Vec3 var35 = var14.add(var19.scale(Math.cos(var32) * var24)).add(var20.scale(Math.sin(var32) * var24));
                     Vec3 var36 = var16.add(var19.scale(Math.cos(var30) * var25)).add(var20.scale(Math.sin(var30) * var25));
                     Vec3 var37 = var16.add(var19.scale(Math.cos(var32) * var25)).add(var20.scale(Math.sin(var32) * var25));
                     renderColoredQuad(var0, var1, (float)var34.x, (float)var34.y, (float)var34.z, 0.0F, (float)var29 / var28, var27);
                     renderColoredQuad(var0, var1, (float)var35.x, (float)var35.y, (float)var35.z, 0.0F, (var29 + 1.0F) / var28, var27);
                     renderColoredQuad(var0, var1, (float)var37.x, (float)var37.y, (float)var37.z, var11, (var29 + 1.0F) / var28, var27);
                     renderColoredQuad(var0, var1, (float)var36.x, (float)var36.y, (float)var36.z, var11, (float)var29 / var28, var27);
                  }
               }
            }
         }
      }
   }

   private static void renderCylinder(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, double var5, int var7, int var8, int var9) {
      for (int var10 = 0; var10 < var7; var10++) {
         double var11 = amount23 + amount24 * var10 / var7;
         double var13 = amount25 + amount26 * (var10 + 1) / var7;

         for (int var15 = 0; var15 < var8; var15++) {
            double var16 = amount27 * var15 / var8;
            double var18 = amount28 * (var15 + 1) / var8;
            Vec3 var20 = offsetSpherical(var4, var5, var11, var16);
            Vec3 var21 = offsetSpherical(var4, var5, var11, var18);
            Vec3 var22 = offsetSpherical(var4, var5, var13, var18);
            Vec3 var23 = offsetSpherical(var4, var5, var13, var16);
            drawQuad(var0, var1, combinePositions(var20, var2, var3), combinePositions(var21, var2, var3), combinePositions(var22, var2, var3), combinePositions(var23, var2, var3), var9);
         }
      }
   }

   private static void renderAura(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5) {
      Vec3 var6 = mc.gameRenderer.mainCamera().position();
      Vec3 var7 = var1.add(0.0, var2.getBbHeight() * TEXT_872, 0.0).subtract(var6);
      BufferBuilder var8 = getQuadBuffer();
      PoseStack var9 = var0.getPoseStack();
      var9.pushPose();
      var9.translate(var7.x, var7.y, var7.z);
      var9.scale(TEXT_873, TEXT_874, TEXT_875);
      double var10 = (System.currentTimeMillis() - time14) / TEXT_876;

      for (int var12 = 0; var12 < 4; var12++) {
         for (int var13 = 0; var13 < 9; var13++) {
            var9.pushPose();
            float var14 = var13 / TEXT_877;
            float var15 = (TEXT_878 * (1.0F - var14) + TEXT_879 * var14) * TEXT_880;
            double var16 = var10 - var12 * TEXT_881;
            double var18 = TEXT_882 * (var16 - var13 * TEXT_883) / TEXT_884;
            double var20 = 0.0;
            double var22 = -Math.cos(var18) * TEXT_885;
            double var24 = Math.sin(var18) * TEXT_886;
            switch (var12) {
               case 0:
                  var20 += var13 * TEXT_887;
                  var9.translate(var22, var20 + TEXT_888, var24);
                  break;
               case 1:
               case 3:
                  var20 -= var13 * TEXT_889;
                  var9.translate(var22, var20 - TEXT_890, var24);
                  break;
               case 2:
               default:
                  var20 += var13 * TEXT_891;
                  var9.translate(var22, var20, var24);
            }

            int var26 = applyAlpha(getRainbowColor(var3, var4, var13 * 25, false), var5);
            var9.mulPose(mc.gameRenderer.mainCamera().rotation());
            Matrix4f var27 = var9.last().pose();
            renderQuadCross(var8, var27, var15, brightenColor(var26));
            if (enabled7) {
               int var28 = applyAlpha(lerpColorToWhite(var26, TEXT_892), TEXT_893);
               renderQuadCross(var8, var27, var15 * TEXT_894, brightenColor(var28));
               renderQuadCross(var8, var27, var15 * TEXT_895, brightenColor(applyAlpha(var28, TEXT_896)));
            }

            var9.popPose();
         }
      }

      var9.popPose();
      drawEffect(var8, identifier4);
   }

   private static Vec3 getOrbitVector(double var0, double var2, double var4, double var6) {
      double var8 = Math.sin(var0) * TEXT_339;
      double var10 = Math.cos(var0) * TEXT_340;
      if (var2 == 1.0 && var4 == 1.0 && var6 == TEXT_341) {
         return new Vec3(var8, var10, -var10);
      } else {
         return var2 == TEXT_342 && var4 == 1.0 && var6 == TEXT_343 ? new Vec3(-var8, var8, -var10) : new Vec3(-var8, -var8, var10);
      }
   }

   private static void renderSpiral(
      BufferBuilder var0,
      Matrix4f var1,
      double var2,
      double var4,
      double var6,
      long var8,
      double var10,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16
   ) {
      double var17 = TEXT_286 * (1.0 + TEXT_287 * var13);
      float var19 = TEXT_288 + TEXT_289 * var13;

      for (int var20 = 0; var20 < 20; var20++) {
         float var21 = 1.0F - var20 / TEXT_290 * var19;
         double var22 = var8 * TEXT_291 - var20 * var17 + amount8;
         double var24 = Math.sin(var22) * var10;
         double var26 = Math.cos(var22) * var10;
         double var28 = var2;
         double var30 = var4;
         double var32 = var6;
         switch (var16) {
            case 0:
               var28 += var24;
               var30 += var26;
               var32 -= var26;
               break;
            case 1:
               var28 -= var24;
               var30 += var24;
               var32 -= var26;
               break;
            default:
               var28 -= var24;
               var30 -= var24;
               var32 += var26;
         }

         float var34 = TEXT_292 * var21 * var12;
         renderBillboard(var0, var1, var28, var30, var32, var34 * TEXT_293, var14);
         renderBillboard(var0, var1, var28, var30, var32, var34 * TEXT_294, var15);
      }
   }

   private static void updateSparks(PoseStack var0, BufferBuilder var1, Vec3 var2, float var3, int var4) {
      long var5 = System.currentTimeMillis();
      Iterator var7 = auraSparkList.iterator();

      while (var7.hasNext()) {
         AuraEffectsRenderer.AuraSpark var8 = (AuraEffectsRenderer.AuraSpark)var7.next();
         long var9 = var5 - var8.time;
         if (var9 > TEXT_307) {
            var7.remove();
         } else {
            float var11 = 1.0F - (float)var9 / TEXT_308;
            if (var11 <= 0.0F) {
               var7.remove();
            } else {
               float var12 = Mth.clamp(var3 * var8.value2 * var11 * TEXT_309, 0.0F, 1.0F);
               float var13 = var8.value * (TEXT_310 + TEXT_311 * var11);
               renderGlow(var0, var1, var8.position.x - var2.x, var8.position.y - var2.y, var8.position.z - var2.z, var13, var12, var4);
            }
         }
      }
   }

   private static boolean isEffectEnabled(String var0) {
      if (LIGHTNING5.equals(var0)) {
         return enabled4;
      } else {
         return CRYSTALS5.equals(var0) ? enabled3 : true;
      }
   }

   private static BufferBuilder getBuffer() {
      return BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   private static void renderParticles(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      float var5 = value23 * value27;
      float var6 = var2.getBbWidth() * TEXT_804;
      float var7 = var2.getBbHeight();
      float var8 = easeOutCubic(var4);
      int var9 = scaleColor(var3, TEXT_805);
      short var10 = 144;
      byte var11 = 32;
      Matrix4f var12 = var0.getPoseStack().last().pose();
      BufferBuilder var13 = getQuadBuffer();
      double var14 = Math.abs(Math.sin(var5)) * var7;
      double var16 = Math.abs(Math.sin(var5 - TEXT_806)) * var7;

      for (int var18 = 0; var18 < var10; var18++) {
         double var19 = amount71 * var18 / var10;
         double var21 = var1.x + Math.cos(var19) * var6;
         double var23 = var1.z + Math.sin(var19) * var6;
         int var25 = pulseColor(var3, var9, var18 * (TEXT_807 / var10));
         renderBillboard(var13, var12, var21, var1.y + var14, var23, TEXT_808, applyAlpha(var25, var8 * TEXT_809));

         for (int var26 = 1; var26 <= var11; var26++) {
            float var27 = (float)var26 / var11;
            double var28 = var14 + (var16 - var14) * var27;
            float var30 = var8 * (1.0F - var27 * TEXT_810) * TEXT_811;
            float var31 = Mth.lerp(var27, TEXT_812, TEXT_813);
            renderBillboard(var13, var12, var21, var1.y + var28, var23, var31, applyAlpha(var25, var30));
         }
      }

      renderTextured(var13, identifier8, true);
   }

   private static void renderTrailSegment(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = var2.size() - 1;
      if (var8 > 0 && !(var4 <= value40) && !(var3 <= TEXT_435)) {
         float var9 = var3 * var8;
         int var10 = Math.min(var8 - 1, (int)var9);
         Vec3[] var11 = new Vec3[var10 + 2];
         Vec3[] var12 = new Vec3[var10 + 2];
         Vec3[] var13 = new Vec3[var10 + 2];
         Vec3 var14 = null;

         for (int var15 = 0; var15 < var11.length; var15++) {
            Vec3 var16 = (Vec3)var2.get(Math.max(0, var15 - 1));
            Vec3 var17 = (Vec3)var2.get(Math.min(var2.size() - 1, var15 + 1));
            Vec3 var18 = var17.subtract(var16);
            if (var18.lengthSqr() < amount41) {
               var18 = new Vec3(0.0, 1.0, 0.0);
            }

            var18 = var18.normalize();
            Vec3 var19 = Math.abs(var18.y) < TEXT_436 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
            Vec3 var20 = var18.cross(var19);
            if (var20.lengthSqr() < amount42) {
               var20 = new Vec3(1.0, 0.0, 0.0);
            }

            var20 = var20.normalize();
            if (var14 != null && var20.dot(var14) < 0.0) {
               var20 = var20.scale(TEXT_437);
            }

            if (var14 != null) {
               var20 = var14.add(var20).normalize();
               if (var20.lengthSqr() < amount43) {
                  var20 = var14;
               }
            }

            Vec3 var21 = var18.cross(var20).normalize();
            var11[var15] = var18;
            var12[var15] = var20;
            var13[var15] = var21;
            var14 = var20;
         }

         float var45 = var6 / TEXT_438;
         float var46 = var45 + TEXT_439;
         byte var47 = 6;
         float var49 = var4;

         for (int var50 = 0; var50 <= var10; var50++) {
            float var52 = Mth.clamp(var9 - var50, 0.0F, 1.0F);
            if (var52 <= TEXT_440) {
               break;
            }

            float var53 = var49 * getWaveProgress(var50, var2.size());
            float var22 = var49 * getWaveProgress(var50 + 1, var2.size());
            if (var52 < 1.0F) {
               var22 = Mth.lerp(var52, var53, var22);
            }

            Vec3 var23 = (Vec3)var2.get(var50);
            Vec3 var24 = (Vec3)var2.get(var50 + 1);
            if (var52 < 1.0F) {
               var24 = var23.lerp(var24, var52);
            }

            Vec3 var25 = var12[var50];
            Vec3 var26 = var13[var50];
            Vec3 var27 = var50 + 1 < var12.length ? var12[var50 + 1] : var12[var50];
            Vec3 var28 = var50 + 1 < var13.length ? var13[var50 + 1] : var13[var50];
            if (var52 < 1.0F) {
               var27 = var25.lerp(var27, var52).normalize();
               var28 = var26.lerp(var28, var52).normalize();
            }

            float var29 = (float)var50 / var8 * TEXT_441 + var7;
            float var30 = (var50 + var52) / var8 * TEXT_442 + var7;
            int var31 = var52 < 1.0F ? applyAlpha(var5, var52) : var5;

            for (int var32 = 0; var32 < 6; var32++) {
               float var33 = (float)(amount44 * var32 / TEXT_443);
               float var34 = (float)(amount45 * (var32 + 1) / TEXT_444);
               float var35 = (float)Math.cos(var33);
               float var36 = (float)Math.sin(var33);
               float var37 = (float)Math.cos(var34);
               float var38 = (float)Math.sin(var34);
               Vec3 var39 = var23.add(var25.scale(var35 * var53)).add(var26.scale(var36 * var53));
               Vec3 var40 = var23.add(var25.scale(var37 * var53)).add(var26.scale(var38 * var53));
               Vec3 var41 = var24.add(var27.scale(var37 * var22)).add(var28.scale(var38 * var22));
               Vec3 var42 = var24.add(var27.scale(var35 * var22)).add(var28.scale(var36 * var22));
               float var43 = Mth.lerp(var32 / TEXT_445, var45, var46);
               float var44 = Mth.lerp((var32 + 1) / TEXT_446, var45, var46);
               renderColoredQuad(var0, var1, (float)var39.x, (float)var39.y, (float)var39.z, var29, var43, var5);
               renderColoredQuad(var0, var1, (float)var40.x, (float)var40.y, (float)var40.z, var29, var44, var5);
               renderColoredQuad(var0, var1, (float)var41.x, (float)var41.y, (float)var41.z, var30, var44, var31);
               renderColoredQuad(var0, var1, (float)var42.x, (float)var42.y, (float)var42.z, var30, var43, var31);
            }
         }
      }
   }

   private static void drawTriangle(
      BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      Vector4f var12 = ColorHelper.toVector4f(var11);
      addColoredVertex(var0, var1, var2, var3, var4, TEXT_1083, TEXT_1084, var12);
      addColoredVertex(var0, var1, var5, var6, var7, TEXT_1085, TEXT_1086, var12);
      addColoredVertex(var0, var1, var8, var9, var10, TEXT_1087, TEXT_1088, var12);
      addColoredVertex(var0, var1, var8, var9, var10, TEXT_1089, TEXT_1090, var12);
   }

   private static int getTargetColor(int var0, int var1, int var2, float var3, float var4) {
      int var5 = ThemeManager.isCustomThemeEnabled() ? ColorHelper.getRainbowColor(var2) : getRainbowColor(var0, var1, var2, false);
      int var6 = lerpColorToWhite(var5, 1.0F - var4);
      if (var3 > 0.0F) {
         int var7 = ColorHelper.getRainbowColor(TEXT_829, -29556, var2, 4);
         var6 = ColorHelper.lerpColor(var6, var7, var3);
      }

      return var6;
   }

   private static void renderHitFlash(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, boolean var6) {
      if (!(var4 <= TEXT_274)) {
         if (count10 != var2.getId()) {
            count10 = var2.getId();
            value28 = 1.0F;
            value29 = 0.0F;
            enabled = false;
         }

         boolean var7 = var6 && var2.hurtTime > 7;
         if (var7 && !enabled) {
            value28 = 0.0F;
            enabled = true;
         } else if (!var7) {
            enabled = false;
         }

         if (value28 < 1.0F) {
            value28 = Math.min(1.0F, value28 + var5 / 1.0F);
         }

         value29 = approach(value29, computeEnvelope(value28), var5 / TEXT_275);
         float var8 = value29;
         amount8 = amount8 + var5 * var8 * TEXT_276;
         Vec3 var9 = var1.subtract(mc.gameRenderer.mainCamera().position());
         double var10 = var9.x;
         double var12 = var9.y + var2.getBbHeight() * TEXT_277;
         double var14 = var9.z;
         long var16 = System.currentTimeMillis();
         int var18 = ColorHelper.lerpColor(var3, -1, var8 * TEXT_278);
         int var19 = applyAlpha(var18, Math.min(1.0F, var4 * (1.0F + var8)));
         int var20 = applyAlpha(var18, var4 * TEXT_279);
         double var21 = TEXT_280 * (1.0 + TEXT_281 * var8);
         float var23 = 1.0F * (1.0F + TEXT_282 * var8);
         Matrix4f var24 = var0.getPoseStack().last().pose();
         BufferBuilder var25 = getQuadBuffer();

         for (int var26 = 0; var26 < 3; var26++) {
            renderSpiral(var25, var24, var10, var12, var14, var16, var21, var23, var8, var19, var20, var26);
         }

         if (var8 > TEXT_283) {
            renderGlow(var25, var24, var10, var12, var14, var18, var4 * var8);
            renderBillboard(var25, var24, var10, var12, var14, TEXT_284 * var8, applyAlpha(var18, var4 * var8 * TEXT_285));
         }

         renderTextured(var25, identifier8, true);
      }
   }

   private static void spawnParticles(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7) {
      auraParticleSpawnList.removeIf(var2x -> var5 - var2x.time5 > var2x.time6);
      auraParticleSpawnList.removeIf(var0x -> var0x.value6 < 1.0F);
      if (var7) {
         while (auraParticleSpawnList.size() < 2) {
            auraParticleSpawnList.add(createParticleSpawn(var5 - random.nextInt(120)));
         }

         if (var5 - time19 >= TEXT_346 && auraParticleSpawnList.size() < 3) {
            auraParticleSpawnList.add(createParticleSpawn(var5));
            time19 = var5;
         }
      }

      if (!auraParticleSpawnList.isEmpty() && !(var4 <= TEXT_347)) {
         Vec3 var8 = var1.subtract(mc.gameRenderer.mainCamera().position());
         float var9 = Math.max(var2.getBbHeight(), TEXT_348);
         float var10 = Math.max(var2.getBbWidth() * TEXT_349, TEXT_350);
         float var11 = var10 + TEXT_351;
         Matrix4f var12 = var0.getPoseStack().last().pose();
         PoseStack var13 = var0.getPoseStack();
         int var14 = lerpColorToWhite(var3, TEXT_352);
         int var15 = lerpColorToWhite(var3, TEXT_353);
         ArrayList var16 = new ArrayList(auraParticleSpawnList.size());
         float[] var17 = new float[auraParticleSpawnList.size()];

         for (int var18 = 0; var18 < auraParticleSpawnList.size(); var18++) {
            AuraEffectsRenderer.AuraParticleSpawn var19 = auraParticleSpawnList.get(var18);
            float var20 = getParticleAlpha(var19, var5, var4);
            var17[var18] = var20;
            ArrayList var21 = new ArrayList(28);
            if (var20 > TEXT_354) {
               int var22 = (int)((var5 - var19.time5) / TEXT_355);
               buildPath(var19, var8, var9, var11, var22, var21);
            }

            var16.add(var21);
         }

         BufferBuilder var26 = getQuadBuffer();

         for (int var27 = 0; var27 < auraParticleSpawnList.size(); var27++) {
            float var29 = var17[var27];
            List var32 = (List)var16.get(var27);
            if (!(var29 <= TEXT_356) && var32.size() >= 2) {
               AuraEffectsRenderer.AuraParticleSpawn var35 = auraParticleSpawnList.get(var27);

               for (int var23 = 0; var23 < var32.size(); var23++) {
                  Vec3 var24 = (Vec3)var32.get(var23);
                  float var25 = getWaveProgress(var23, var32.size()) * var35.value10;
                  renderBillboard(var26, var13, var24.x, var24.y, var24.z, TEXT_357 * var25, applyAlpha(var3, var29 * TEXT_358));
                  renderBillboard(var26, var13, var24.x, var24.y, var24.z, TEXT_359 * var25, applyAlpha(var14, var29 * TEXT_360));
               }
            }
         }

         drawMesh(var26, identifier5, false, pipeline16);
         BufferBuilder var28 = getQuadBuffer();

         for (int var30 = 0; var30 < auraParticleSpawnList.size(); var30++) {
            float var33 = var17[var30];
            List var36 = (List)var16.get(var30);
            if (!(var33 <= TEXT_361) && var36.size() >= 2) {
               float var38 = TEXT_362 * auraParticleSpawnList.get(var30).value10;
               renderTrail(var28, var12, var36, var38 * TEXT_363, applyAlpha(var3, var33 * TEXT_364));
               renderTrail(var28, var12, var36, var38 * TEXT_365, applyAlpha(var14, var33 * TEXT_366));
            }
         }

         drawMesh(var28, identifier8, false, pipeline16);
         BufferBuilder var31 = getQuadBuffer();

         for (int var34 = 0; var34 < auraParticleSpawnList.size(); var34++) {
            float var37 = var17[var34];
            List var39 = (List)var16.get(var34);
            if (!(var37 <= TEXT_367) && var39.size() >= 2) {
               float var40 = TEXT_368 * auraParticleSpawnList.get(var34).value10;
               renderTrail(var31, var12, var39, var40, applyAlpha(var15, var37));
               renderTrail(var31, var12, var39, var40 * TEXT_369, applyAlpha(-1, var37));
            }
         }

         drawMesh(var31, identifier8, false, pipeline16);
      }
   }

   private static void renderEffects(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      updateTargetPoints(var2);
      byte var8 = 12;
      byte var9 = 20;
      int var10 = var8 + var9;
      float var11 = (float)(var6 % TEXT_78) / TEXT_79;
      float var12 = (float)(var6 % TEXT_80) / TEXT_81;
      float var13 = (float)var6 * TEXT_82;
      float var14 = var2.getBbWidth() * TEXT_83;
      float var15 = TEXT_84 * (TEXT_85 + TEXT_86 * var5);
      float var16 = var2.getBbHeight();
      float var17 = TEXT_87 - TEXT_88 * var5;
      PoseStack var18 = var0.getPoseStack();
      BufferBuilder var19 = getQuadBuffer();

      for (int var20 = 0; var20 < var10; var20++) {
         AuraEffectsRenderer.AuraParticle var21 = createParticle(var20, var8, var9, var11, var12, var13, var14, var16, var15, var17);
         float var22 = TEXT_89 + var21.size() * TEXT_90;
         float var23 = TEXT_91 + var21.size() * TEXT_92;
         renderBillboard(var19, var18, var1.x + var21.x(), var1.y + var21.y(), var1.z + var21.z(), var22, applyAlpha(var3, var5 * TEXT_93));
         renderBillboard(var19, var18, var1.x + var21.x(), var1.y + var21.y(), var1.z + var21.z(), var23, applyAlpha(lerpColorToWhite(var3, TEXT_94), var5 * TEXT_95));
      }

      renderTextured(var19, identifier5, true);
      int var26 = ColorHelper.packArgb(
         ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), Math.round(TEXT_96 * var5)
      );
      int var27 = ColorHelper.packArgb(
         ColorHelper.getRed(var3), ColorHelper.getGreen(var3), ColorHelper.getBlue(var3), Math.round(TEXT_97 * var5)
      );
      BufferBuilder var28 = getQuadBuffer();
      var18.pushPose();
      var18.translate(var1.x, var1.y, var1.z);

      for (int var29 = 0; var29 < var10; var29++) {
         AuraEffectsRenderer.AuraParticle var24 = createParticle(var29, var8, var9, var11, var12, var13, var14, var16, var15, var17);
         renderBeam(var28, var18, var24.x(), var24.y(), var24.z(), var24.size() * TEXT_98, var27, var4, var24.spin(), var29, var16, true);
         renderBeam(var28, var18, var24.x(), var24.y(), var24.z(), var24.size(), var26, var4, var24.spin(), var29, var16, false);
      }

      var18.popPose();
      drawMeshOverlay(var28, pipeline4);
   }

   private static void renderQuadCross(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      TargetLightingRenderer.renderGlow(var1, 0.0F, 0.0F, 0.0F, var2 * 2.0F, var3);
      Vector4f var4 = ColorHelper.toVector4f(var3);
      addColoredVertex(var0, var1, -var2, -var2, 0.0F, 1.0F, 1.0F, var4);
      addColoredVertex(var0, var1, var2, -var2, 0.0F, 0.0F, 1.0F, var4);
      addColoredVertex(var0, var1, var2, var2, 0.0F, 0.0F, 0.0F, var4);
      addColoredVertex(var0, var1, -var2, var2, 0.0F, 1.0F, 0.0F, var4);
   }

   private static void render(PoseStack var0, int var1, float var2, long var3) {
      byte var5 = 5;
      float[] var6 = new float[]{TEXT_681, TEXT_682};
      float[] var7 = new float[]{TEXT_683, TEXT_684};
      float[] var8 = new float[]{0.0F, TEXT_685};
      float[][][] var9 = new float[6][][];

      for (int var10 = 0; var10 <= 5; var10++) {
         float var11 = var10 / TEXT_686;
         float var12 = var6[0] + (var8[0] - var6[0]) * var11;
         float var13 = var6[1] + (var8[1] - var6[1]) * var11;
         float var14 = var7[0] + (var8[0] - var7[0]) * var11;
         float var15 = var7[1] + (var8[1] - var7[1]) * var11;
         int var16 = 5 - var10;
         var9[var10] = new float[var16 + 1][2];

         for (int var17 = 0; var17 <= var16; var17++) {
            float var18 = var16 == 0 ? 0.0F : (float)var17 / var16;
            var9[var10][var17][0] = var12 + (var14 - var12) * var18;
            var9[var10][var17][1] = var13 + (var15 - var13) * var18;
         }
      }

      ArrayList var25 = new ArrayList();

      for (int var26 = 0; var26 < 5; var26++) {
         int var28 = 5 - var26;

         for (int var30 = 0; var30 < var28; var30++) {
            var25.add(new float[][]{var9[var26][var30], var9[var26][var30 + 1], var9[var26 + 1][var30]});
            if (var30 < var28 - 1) {
               var25.add(new float[][]{var9[var26][var30 + 1], var9[var26 + 1][var30 + 1], var9[var26 + 1][var30]});
            }
         }
      }

      Matrix4f var27 = var0.last().pose();
      int var29 = ColorHelper.mixColors(var1, -1, TEXT_687);
      BufferBuilder var31 = getQuadBuffer();

      for (int var32 = 0; var32 < var25.size(); var32++) {
         float[][] var34 = (float[][])var25.get(var32);
         float var37 = (var34[0][0] + var34[1][0] + var34[2][0]) / TEXT_688;
         float var40 = (var34[0][1] + var34[1][1] + var34[2][1]) / TEXT_689;
         float[] var43 = computeColors(var37, var3);
         float var19 = var43[0];
         float var20 = var43[1];
         float var21 = var43[2];
         float var22 = var43[3];
         Matrix4f var23 = createBillboardMatrix(var27, var37, var40, var19, var20);
         int var24 = fadeColor(var40, var32, var1);
         if (var21 > 0.0F) {
            var24 = ColorHelper.mixColors(var24, -1, var21 * TEXT_690);
         }

         if (var22 > 0.0F) {
            var24 = ColorHelper.mixColors(var24, var29, Mth.clamp(var22 * TEXT_691, 0.0F, 1.0F));
         }

         drawTriangle(var31, var23, var34[0][0], var34[0][1], 0.0F, var34[1][0], var34[1][1], 0.0F, var34[2][0], var34[2][1], 0.0F, applyAlpha(var24, var2));
      }

      drawMesh(var31, pipeline14, true);
      ArrayList var33 = new ArrayList();

      for (int var35 = 0; var35 < var25.size(); var35++) {
         float[][] var38 = (float[][])var25.get(var35);
         float var41 = (var38[0][0] + var38[1][0] + var38[2][0]) / TEXT_692;
         if (computeColors(var41, var3)[2] > TEXT_693) {
            var33.add(var35);
         }
      }

      if (!var33.isEmpty()) {
         BufferBuilder var36 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);

         for (Object var42_obj : var33) {
            int var42 = (Integer)var42_obj;
            float[][] var44 = (float[][])var25.get(var42);
            float var45 = (var44[0][0] + var44[1][0] + var44[2][0]) / TEXT_694;
            float var46 = (var44[0][1] + var44[1][1] + var44[2][1]) / TEXT_695;
            float[] var47 = computeColors(var45, var3);
            Matrix4f var48 = createBillboardMatrix(var27, var45, var46, var47[0], var47[1]);
            int var49 = applyAlpha(ColorHelper.mixColors(var1, -1, TEXT_696), (TEXT_697 + TEXT_698 * var47[2]) / TEXT_699 * var2);
            Vector4f var50 = ColorHelper.toVector4f(var49);
            drawQuad(var36, var48, var44[0][0], var44[0][1], 0.0F, var44[1][0], var44[1][1], 0.0F, var50);
            drawQuad(var36, var48, var44[1][0], var44[1][1], 0.0F, var44[2][0], var44[2][1], 0.0F, var50);
            drawQuad(var36, var48, var44[2][0], var44[2][1], 0.0F, var44[0][0], var44[0][1], 0.0F, var50);
         }

         drawMeshWithPipeline(var36, pipeline20);
      }
   }

   private static void renderLightning(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, float var6) {
      Vec3 var7 = mc.gameRenderer.mainCamera().position();
      float var8 = var2.getBbHeight();
      long var9 = TEXT_842;
      double var11 = System.currentTimeMillis() % var9;
      boolean var13 = var11 > var9 / TEXT_843;
      float var14 = (float)(var11 / (var9 / TEXT_844));
      if (var13) {
         var14--;
      } else {
         var14 = 1.0F - var14;
      }

      var14 = var14 < TEXT_845 ? 2.0F * var14 * var14 : (float)(1.0 - Math.pow(TEXT_846 * var14 + TEXT_847, TEXT_848) / TEXT_849);
      double var15 = var8 / TEXT_850 * (var14 > TEXT_851 ? 1.0 - var14 : var14) * (var13 ? -1 : 1);
      long var17 = System.nanoTime();
      float var19 = (float)(var17 - time15) / TEXT_852;
      time15 = var17;
      float var20 = var2.hurtTime <= 0 ? 0.0F : (var2.hurtTime - var6) / TEXT_853;
      value26 = value26 + Math.max(0.0F, var20) * var19;
      float var21 = (float)(System.currentTimeMillis() - time14) / TEXT_854 + value26;
      BufferBuilder var22 = getQuadBuffer();
      PoseStack var23 = var0.getPoseStack();
      var23.pushPose();
      var23.translate(var1.x - var7.x, var1.y - var7.y + var8 * var14 + var15, var1.z - var7.z);
      float var24 = TEXT_855;

      for (int var25 = 0; var25 < 4; var25++) {
         for (int var26 = 0; var26 < 15; var26++) {
            var23.pushPose();
            float var27 = var26 / TEXT_856;
            float var28 = (TEXT_857 * (1.0F - var27) + TEXT_858 * var27) * var5 * TEXT_859;
            float var29 = TEXT_860 * (var21 - var26 * TEXT_861) / TEXT_862;
            boolean var30 = var27 < TEXT_863;
            float var31 = var30 ? var27 * 2.0F : (1.0F - var27) * 2.0F;
            double var32 = Math.sin(var31 * amount73) * TEXT_864;
            Random var34 = new Random(var26 * TEXT_865);
            double var35 = (var34.nextDouble() - TEXT_866) * var32;
            double var37 = (var34.nextDouble() - TEXT_867) * var32;
            double var39 = (var34.nextDouble() - TEXT_868) * var32;
            var35 = var35 * var5 - var35;
            var37 = var37 * var5 - var37;
            var39 = var39 * var5 - var39;
            switch (var25) {
               case 0:
                  var23.translate(Math.cos(var29) * var24 + var35, var37, Math.sin(var29) * var24 + var39);
                  break;
               case 1:
                  var23.translate(-Math.sin(var29) * var24 + var35, var37, Math.cos(var29) * var24 + var39);
                  break;
               case 2:
                  var23.translate(-Math.cos(var29) * var24 + var35, var37, -Math.sin(var29) * var24 + var39);
                  break;
               default:
                  var23.translate(Math.sin(var29) * var24 + var35, var37, -Math.cos(var29) * var24 + var39);
            }

            int var41 = lerpColorToWhite(pulseColor(var3, var4, var26 * TEXT_869), TEXT_870);
            int var42 = applyAlpha(var41, var5 * TEXT_871);
            var23.mulPose(mc.gameRenderer.mainCamera().rotation());
            renderQuadCross(var22, var23.last().pose(), var28, brightenColor(var42));
            var23.popPose();
         }
      }

      var23.popPose();
      drawEffect(var22, identifier4);
   }

   private static void drawMesh(BufferBuilder var0, RenderPipeline var1, boolean var2) {
      MeshData var3 = var0.build();
      if (var3 != null) {
         GpuBuffer var4 = null;

         try {
            DrawState var5 = var3.drawState();
            int var6 = var5.indexCount();
            AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
            GpuBuffer var8 = var7.getBuffer(var6);
            IndexType var9 = var7.type();
            var4 = RenderSystem.getDevice().createBuffer(() -> TARGETESPCOLORVERTICES, 32, var3.vertexBuffer());
            if (var2 && enabled6) {
               GlowDistortionRenderer.renderer.drawQuads(var4, var8, var9, var6, value33);
            }

            RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> TARGETESPCOLOR, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var1);
               var12.setVertexBuffer(0, var4.slice());
               var12.setIndexBuffer(var8, var9);
               var12.drawIndexed(var6, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var4 != null) {
               var4.close();
            }

            var3.close();
         }
      }
   }

   private static void renderTargetGlow(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      TargetLightingRenderer.renderGlow(var1, 0.0F, 0.0F, 0.0F, var2, var3);
      Vector4f var4 = ColorHelper.toVector4f(var3);
      float var5 = var2 * TEXT_996;
      addColoredVertex(var0, var1, -var5, -var5, 0.0F, 0.0F, 1.0F, var4);
      addColoredVertex(var0, var1, -var5, var5, 0.0F, 0.0F, 0.0F, var4);
      addColoredVertex(var0, var1, var5, var5, 0.0F, 1.0F, 0.0F, var4);
      addColoredVertex(var0, var1, var5, -var5, 0.0F, 1.0F, 1.0F, var4);
   }

   private static AuraEffectsRenderer.AuraBurst createBurst(LivingEntity var0, Vec3 var1, long var2, float var4) {
      double var5 = Math.max(var0.getBbHeight(), TEXT_480);
      double var7 = Math.max(var0.getBbWidth() * TEXT_481, TEXT_482) + TEXT_483 + random.nextDouble() * TEXT_484;
      int var9 = random.nextBoolean() ? 1 : -1;
      float var10 = TEXT_485 + random.nextFloat() * TEXT_486;
      float var11 = var4 * (TEXT_487 + random.nextFloat() * TEXT_488) + random.nextFloat() * value41 * 2.0F;
      float var12 = random.nextFloat() * TEXT_489;
      float var13 = Math.min(1.0F, var12 + TEXT_490 + random.nextFloat() * TEXT_491);
      Vec3 var14 = offsetPosition(var1, var5, var7, var11, var10, var9, var12);
      Vec3 var15 = offsetPosition(var1, var5, var7, var11, var10, var9, var13);
      double var16 = var14.distanceTo(var15);
      List var18 = buildLightningPoints(var14, var15, 3, Math.max(TEXT_492, var16 * TEXT_493));
      ArrayList var19 = new ArrayList(var18.size());

      for (Object var21_obj : var18) {
         Vec3 var21 = (Vec3)var21_obj;
         var19.add(var21.subtract(var1));
      }

      float var22 = TEXT_494 + random.nextFloat() * TEXT_495;
      return new AuraEffectsRenderer.AuraBurst(
         var19, var2, System.nanoTime(), 520 + random.nextInt(260), random.nextFloat() * TEXT_496, TEXT_497 + random.nextFloat() * TEXT_498, var9, var22
      );
   }

   public static void endRender() {
      enabled12 = false;
      if (event != null && text10 != null) {
         GpuBufferSlice var0 = RenderSystem.getProjectionMatrixBuffer();
         ProjectionType var1 = RenderSystem.getProjectionType();
         WorldRenderEvent var2 = event;
         LivingEntity var3 = entity2;
         String var4 = text10;
         int var5 = count15;
         int var6 = count16;
         event = null;
         entity2 = null;
         text10 = null;

         try {
            RenderSystem.setProjectionMatrix(gpuBufferSlice, projectionType);
            renderEffect(var2, var3, var4, var5, var6);
            if (enabled9) {
               applyGlowBlur();
            }
         } finally {
            RenderSystem.setProjectionMatrix(var0, var1);
         }
      }
   }

   private static float pseudoRandom2(int var0, float var1) {
      float var2 = (float)Math.sin(var0 * TEXT_630 + var1 * TEXT_631);
      var2 *= TEXT_632;
      return var2 - (float)Math.floor(var2);
   }

   private static AuraEffectsRenderer.AuraParticle createParticle(
      int var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      if (var0 >= var1) {
         int var25 = var0 - var1;
         int var26 = var25 * vectorList2.size() / var2;
         Vector3f var27 = vectorList2.get(var26);
         float var28 = (float)Math.toRadians(var4);
         float var29 = Mth.sin(var28);
         float var30 = Mth.cos(var28);
         float var31 = var27.x * var30 - var27.z * var29;
         float var33 = var27.x * var29 + var27.z * var30;
         float var35 = Mth.sqrt(var31 * var31 + var33 * var33);
         float var36 = var6 * TEXT_99;
         float var20 = Math.max(var35 * TEXT_100, var36);
         if (var35 > value38) {
            float var21 = var20 / var35;
            var31 *= var21;
            var33 *= var21;
         }

         var31 *= var9;
         var33 *= var9;
         float var37 = var27.y + (float)Math.sin(var5 * TEXT_101 + var25 * TEXT_102) * TEXT_103;
         float var22 = pseudoRandom(var25, TEXT_104);
         float var23 = var8 * (TEXT_105 + var22 * TEXT_106);
         float var24 = var4 * (var25 % 2 == 0 ? TEXT_107 : TEXT_108) + var25 * TEXT_109;
         return new AuraEffectsRenderer.AuraParticle(var31, var37, var33, var23, var24);
      } else {
         float var10 = TEXT_110 * var0 / var1;
         float var11 = (float)Math.toRadians(var10 + var3);
         float var12 = TEXT_111 + Math.abs((float)Math.sin(var11 * 2.0F)) * TEXT_112;
         float var13 = var6 * var12 * var9;
         float var14 = (float)Math.sin(var11) * var13;
         float var15 = (float)Math.cos(var11) * var13;
         float var16 = TEXT_113 + Math.abs((float)Math.sin(var11 * TEXT_114 + var3 * TEXT_115));
         float var17 = var7 * (TEXT_116 + TEXT_117 * var16);
         float var18 = var8 * (TEXT_118 + Math.abs((float)Math.sin(var11 * TEXT_119)) * TEXT_120);
         float var19 = var3 * TEXT_121 + var10 * TEXT_122;
         return new AuraEffectsRenderer.AuraParticle(var14, var17, var15, var18, var19);
      }
   }

   private static Vec3[] computeBasis(Vec3 var0) {
      Vec3 var1 = Math.abs(var0.y) > TEXT_664 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
      Vec3 var2 = var1.cross(var0).normalize();
      Vec3 var3 = var0.cross(var2).normalize();
      return new Vec3[]{var2, var3};
   }

   private static AuraEffectsRenderer.AuraRingBurst createRingBurst(LivingEntity var0, Vec3 var1, long var2) {
      double var4 = Math.max(var0.getBbHeight(), TEXT_543);
      double var6 = Math.max(var0.getBbWidth() * TEXT_544, TEXT_545);
      double var8 = random.nextDouble() * amount52 * TEXT_546;
      double var10 = var6 * (TEXT_547 + random.nextDouble() * TEXT_548);
      double var12 = var4 * (TEXT_549 + random.nextDouble() * TEXT_550);
      Vec3 var14 = var1.add(Math.cos(var8) * var10, var12, Math.sin(var8) * var10);
      double var15 = var8 + (random.nextDouble() - TEXT_551) * TEXT_552;
      double var17 = var6 + TEXT_553 + random.nextDouble() * TEXT_554;
      double var19 = var4 + TEXT_555 + random.nextDouble() * TEXT_556;
      Vec3 var21 = var1.add(Math.cos(var15) * var17, var19, Math.sin(var15) * var17);
      ArrayList var22 = new ArrayList();
      List var23 = subdivideCurve(var21, var14, 4, TEXT_557 + random.nextDouble() * TEXT_558);
      var22.add(new AuraEffectsRenderer.AuraTrail(var23, 1.0F, 0.0F));
      int var24 = 1 + random.nextInt(3);

      for (int var25 = 0; var25 < var24; var25++) {
         int var26 = 3 + random.nextInt(Math.max(1, var23.size() - 6));
         Vec3 var27 = (Vec3)var23.get(var26);
         Vec3 var28 = var14.subtract(var21);
         if (var28.lengthSqr() < amount53) {
            var28 = new Vec3(0.0, TEXT_559, 0.0);
         }

         var28 = var28.normalize();
         Vec3 var29 = var28.cross(new Vec3(0.0, 1.0, 0.0));
         if (var29.lengthSqr() < amount54) {
            var29 = new Vec3(1.0, 0.0, 0.0);
         }

         var29 = var29.normalize();
         Vec3 var30 = var29.scale(random.nextBoolean() ? 1.0 : TEXT_560).add(0.0, random.nextDouble() * TEXT_561 - TEXT_562, 0.0).normalize();
         double var31 = TEXT_563 + random.nextDouble() * 1.0;
         Vec3 var33 = var27.add(var30.scale(var31)).add(var28.scale(TEXT_564 + random.nextDouble() * TEXT_565));
         float var34 = Mth.clamp((float)var26 / (var23.size() - 1) * TEXT_566, TEXT_567, TEXT_568);
         var22.add(
            new AuraEffectsRenderer.AuraTrail(
               subdivideCurve(var27, var33, 3, TEXT_569 + random.nextDouble() * TEXT_570), TEXT_571 + random.nextFloat() * TEXT_572, var34
            )
         );
      }

      if (random.nextFloat() < TEXT_573) {
         double var35 = var8 + amount55 * (TEXT_574 + random.nextDouble() * TEXT_575) * (random.nextBoolean() ? 1 : -1);
         Vec3 var36 = var1.add(Math.cos(var35) * var6, var4 * (TEXT_576 + random.nextDouble() * TEXT_577), Math.sin(var35) * var6);
         var22.add(new AuraEffectsRenderer.AuraTrail(subdivideCurve(var14, var36, 3, TEXT_578 + random.nextDouble() * TEXT_579), TEXT_580, TEXT_581));
      }

      return new AuraEffectsRenderer.AuraRingBurst(
         var22, var14, var1, var2, 560 + random.nextInt(340), random.nextFloat() * TEXT_582, -1, 0.0, TEXT_583, TEXT_584, TEXT_585
      );
   }

   private static void subdivideCurve(Vec3[] var0, int var1, int var2, double var3, Random var5) {
      if (var2 - var1 > 1) {
         int var6 = var1 + var2 >>> 1;
         Vec3 var7 = var0[var1];
         Vec3 var8 = var0[var2];
         Vec3 var9 = var7.add(var8).scale(TEXT_586);
         Vec3 var10 = var8.subtract(var7);
         if (var10.lengthSqr() < amount56) {
            var0[var6] = var9;
         } else {
            Vec3 var11 = var10.cross(new Vec3(0.0, 1.0, 0.0));
            if (var11.lengthSqr() < amount57) {
               var11 = var10.cross(new Vec3(1.0, 0.0, 0.0));
            }

            if (var11.lengthSqr() < amount58) {
               var11 = new Vec3(1.0, 0.0, 0.0);
            }

            var11 = var11.normalize();
            Vec3 var12 = var10.cross(var11);
            if (var12.lengthSqr() < amount59) {
               var12 = new Vec3(0.0, 1.0, 0.0);
            } else {
               var12 = var12.normalize();
            }

            double var13 = (var5.nextDouble() - TEXT_587) * TEXT_588 * var3;
            double var15 = (var5.nextDouble() - TEXT_589) * var3 * TEXT_590;
            var0[var6] = var9.add(var11.scale(var13)).add(var12.scale(var15));
            subdivideCurve(var0, var1, var6, var3 * TEXT_591, var5);
            subdivideCurve(var0, var6, var2, var3 * TEXT_592, var5);
         }
      }
   }

   private static void renderBeams(
      BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, Vec3 var7, double var8, double var10, int var12
   ) {
      renderCylinder(var0, var1, var2, var3, var4, var10, 3, 6, var12);
      Vec3[] var13 = new Vec3[]{var5, var6, var7};

      for (Vec3 var17 : var13) {
         Vec3 var18 = var4.add(var17.scale(var8));
         drawBillboard(var0, var1, var2, var3, var4, var18, var10, 6, var12);
         renderCylinder(var0, var1, var2, var3, var18, var10, 3, 6, var12);
      }
   }

   private static void renderParticles(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, boolean var5) {
      long var6 = System.currentTimeMillis();
      if (var5 && var6 - time16 >= TEXT_897) {
         time16 = var6;
         amount7 = amount7 + TEXT_898;
         double var8 = amount7 % TEXT_899;
         float var10 = TEXT_900 + var2.getBbWidth() * TEXT_901;
         float var11 = var2.getBbHeight() / 2.0F;

         for (int var12 = 0; var12 < 4; var12++) {
            float var13 = (var12 - 1) * TEXT_902;
            double var14 = var8 + var13 * TEXT_903;
            double var16 = Math.toRadians(-var14);
            double var18 = Math.sin(var16 + TEXT_904) * var13;
            double var20 = Math.cos(var16) * var10;
            double var22 = Math.sin(var16) * var10;
            int var24 = getRainbowColor(var3, var4, (int)var8 + 90 * var12, false);
            auraParticlePointList.add(new AuraEffectsRenderer.AuraParticlePoint(var1.x + var20, var1.y + var11 + var18, var1.z + var22, var6, var24));
         }
      }

      Vec3 var25 = mc.gameRenderer.mainCamera().position();
      BufferBuilder var9 = getQuadBuffer();
      PoseStack var26 = var0.getPoseStack();
      float var27 = TEXT_905;
      Iterator var28 = auraParticlePointList.iterator();

      while (var28.hasNext()) {
         AuraEffectsRenderer.AuraParticlePoint var29 = (AuraEffectsRenderer.AuraParticlePoint)var28.next();
         float var30 = (float)(var6 - var29.time2);
         var29.updateAnimation(var6);
         if (var30 > TEXT_906 && var29.value3 < TEXT_907) {
            var28.remove();
         } else {
            float var15;
            if (var30 < TEXT_908) {
               var15 = 1.0F - var30 / TEXT_909;
            } else if (var30 < TEXT_910) {
               var15 = var30 / TEXT_911 - 1.0F;
            } else {
               var15 = 1.0F;
            }

            var15 = Mth.clamp(var15, 0.0F, 1.0F);
            if (!(var29.value3 <= TEXT_912)) {
               var26.pushPose();
               var26.translate(var29.amount - var25.x, var29.amount2 - var25.y, var29.amount3 - var25.z);
               var26.mulPose(mc.gameRenderer.mainCamera().rotation());
               renderQuadCross(var9, var26.last().pose(), var27 * var15, brightenColor(applyAlpha(var29.count, var29.value3)));
               var26.popPose();
            }
         }
      }

      drawEffect(var9, identifier4);
   }

   private static void drawQuad(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var0.addVertex(var1, var2, var3, var4).setColor(var8.x, var8.y, var8.z, var8.w);
      var0.addVertex(var1, var5, var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private static void renderTrail(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, int var4) {
      if (var2.size() >= 2 && !(var3 <= value39)) {
         Vec3 var5 = Vec3.ZERO;
         Vec3[] var6 = new Vec3[var2.size() - 1];

         for (int var7 = 0; var7 < var2.size() - 1; var7++) {
            Vec3 var8 = (Vec3)var2.get(var7);
            Vec3 var9 = (Vec3)var2.get(var7 + 1);
            Vec3 var10 = var9.subtract(var8);
            if (var10.lengthSqr() < amount36) {
               var6[var7] = var7 > 0 ? var6[var7 - 1] : new Vec3(1.0, 0.0, 0.0);
            } else {
               var10 = var10.normalize();
               Vec3 var11 = var8.add(var9).scale(TEXT_429);
               Vec3 var12 = var5.subtract(var11);
               if (var12.lengthSqr() < amount37) {
                  var12 = new Vec3(0.0, 0.0, 1.0);
               }

               Vec3 var13 = var10.cross(var12.normalize());
               if (var13.lengthSqr() < amount38) {
                  var13 = var10.cross(new Vec3(0.0, 1.0, 0.0));
                  if (var13.lengthSqr() < amount39) {
                     var13 = new Vec3(1.0, 0.0, 0.0);
                  }
               }

               var13 = var13.normalize();
               if (var7 > 0 && var13.dot(var6[var7 - 1]) < 0.0) {
                  var13 = var13.scale(TEXT_430);
               }

               var6[var7] = var13;
            }
         }

         Vec3[] var15 = new Vec3[var2.size()];

         for (int var16 = 0; var16 < var2.size(); var16++) {
            Vec3 var18;
            if (var16 == 0) {
               var18 = var6[0];
            } else if (var16 == var2.size() - 1) {
               var18 = var6[var6.length - 1];
            } else {
               Vec3 var22 = var6[var16 - 1];
               Vec3 var24 = var6[var16];
               var18 = var22.add(var24);
               if (var18.lengthSqr() < amount40) {
                  var18 = var22;
               } else {
                  var18 = var18.normalize();
               }
            }

            var15[var16] = var18.scale(var3 * getWaveProgress(var16, var2.size()));
         }

         for (int var17 = 0; var17 < var2.size() - 1; var17++) {
            Vec3 var20 = (Vec3)var2.get(var17);
            Vec3 var23 = (Vec3)var2.get(var17 + 1);
            Vec3 var25 = var20.subtract(var15[var17]);
            Vec3 var26 = var20.add(var15[var17]);
            Vec3 var28 = var23.subtract(var15[var17 + 1]);
            Vec3 var14 = var23.add(var15[var17 + 1]);
            renderColoredQuad(var0, var1, (float)var25.x, (float)var25.y, (float)var25.z, 0.0F, TEXT_431, var4);
            renderColoredQuad(var0, var1, (float)var26.x, (float)var26.y, (float)var26.z, 1.0F, TEXT_432, var4);
            renderColoredQuad(var0, var1, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, TEXT_433, var4);
            renderColoredQuad(var0, var1, (float)var28.x, (float)var28.y, (float)var28.z, 0.0F, TEXT_434, var4);
         }
      }
   }

   public static void reset() {
      time17 = 0L;
      value30 = 0.0F;
      value31 = 0.0F;
      entity = null;
      value22 = 0.0F;
      value23 = 0.0F;
      time12 = 0L;
      text = "";
      vectorList.clear();
      count6 = count20;
      vectorList2.clear();
      count7 = count21;
      auraRingBurstList.clear();
      time13 = 0L;
      if (textureTarget != null) {
         textureTarget.destroyBuffers();
         textureTarget = null;
      }

      auraParticleSpawnList.clear();
      time19 = 0L;
      auraBurstList.clear();
      time20 = 0L;
      text7 = "";
      text8 = "";
      text9 = "";
      auraSparkList.clear();
      time18 = 0L;
      count12 = count22;
      reset17();
      LightningEspRenderer.reset();
      clearPositions();
      count13 = count23;
      enabled9 = false;
      value35 = 0.0F;
      enabled10 = false;
      enabled11 = false;
      amount9 = 0.0;
      amount10 = 0.0;
      amount11 = 0.0;
      amount12 = 0.0;
      amount13 = 0.0;
      amount14 = 0.0;
   }

   private static float[] computeColors(float var0, long var1) {
      float var3 = 1.0F - Mth.clamp((var0 + TEXT_700) / TEXT_701, 0.0F, 1.0F);
      float var4 = (float)var1 * TEXT_702;
      var4 -= (float)Math.floor(var4);
      float var5 = TEXT_703;
      float var6 = TEXT_704;
      float var7 = TEXT_705;
      float var8 = TEXT_706;
      if (var4 >= var5) {
         return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      } else {
         float var9 = var4 / var5 * var6;
         float var10 = (var9 - var3) / var7;
         if (var10 > 0.0F && var10 < 1.0F) {
            float var15 = var10 * var10 * (TEXT_707 - 2.0F * var10);
            float var16 = (float)(amount64 * var15);
            float var17 = (float)Math.sin(amount65 * var10);
            return new float[]{var16, var17 * TEXT_708, Math.abs((float)Math.sin(var16)), 0.0F};
         } else if (var10 >= 1.0F && var10 < 1.0F + var8) {
            float var11 = (var10 - 1.0F) / var8;
            float var12 = 1.0F - var11;
            float var13 = TEXT_709 + TEXT_710 * (float)Math.sin(var11 * amount66 * TEXT_711);
            return new float[]{0.0F, 0.0F, 0.0F, var12 * var13};
         } else {
            return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
         }
      }
   }

   private static RenderPipeline getPipeline4() {
      return enabled3 ? pipeline10 : pipeline9;
   }

   private static Vec3 combinePositions(Vec3 var0, Vec3 var1, Vec3 var2) {
      return var0.add(var1).subtract(var2);
   }

   private static void updateTargetPoints(LivingEntity var0) {
      if (count7 != var0.getId()) {
         count7 = var0.getId();
         vectorList2.clear();
         float var1 = var0.getBbWidth() * TEXT_123 + TEXT_124;
         float var2 = var0.getBbHeight();
         float[][] var3 = new float[][]{
            {TEXT_125, TEXT_126, TEXT_127},
            {TEXT_128, TEXT_129, TEXT_130},
            {TEXT_131, TEXT_132, TEXT_133},
            {TEXT_134, TEXT_135, TEXT_136},
            {TEXT_137, TEXT_138, TEXT_139},
            {TEXT_140, TEXT_141, TEXT_142},
            {TEXT_143, TEXT_144, TEXT_145},
            {TEXT_146, TEXT_147, TEXT_148},
            {TEXT_149, TEXT_150, TEXT_151},
            {TEXT_152, TEXT_153, TEXT_154},
            {TEXT_155, TEXT_156, TEXT_157},
            {TEXT_158, TEXT_159, TEXT_160},
            {TEXT_161, TEXT_162, TEXT_163},
            {TEXT_164, TEXT_165, TEXT_166},
            {TEXT_167, TEXT_168, TEXT_169},
            {TEXT_170, TEXT_171, TEXT_172},
            {TEXT_173, TEXT_174, TEXT_175},
            {TEXT_176, TEXT_177, TEXT_178},
            {TEXT_179, TEXT_180, TEXT_181},
            {TEXT_182, TEXT_183, 1.0F},
            {TEXT_184, TEXT_185, TEXT_186},
            {TEXT_187, TEXT_188, TEXT_189},
            {TEXT_190, TEXT_191, TEXT_192},
            {TEXT_193, TEXT_194, TEXT_195},
            {TEXT_196, TEXT_197, TEXT_198},
            {TEXT_199, TEXT_200, TEXT_201},
            {TEXT_202, TEXT_203, TEXT_204}
         };

         for (float[] var7 : var3) {
            float var8 = (float)Math.toRadians(var7[0]);
            float var9 = var1 * var7[2];
            vectorList2.add(new Vector3f(Mth.cos(var8) * var9, Mth.clamp(var7[1] * var2, TEXT_205, var2 - TEXT_206), Mth.sin(var8) * var9));
         }
      }
   }

   private static void drawEffect(BufferBuilder var0, Identifier var1) {
      drawMesh(var0, var1, false, enabled8 ? pipeline2 : pipeline3);
   }

   private static void renderBeam(
      PoseStack var0,
      BufferBuilder var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      float var16,
      float var17,
      int var18
   ) {
      Vec3 var19 = getOrbitVector(var8, var10, var12, var14);
      Vec3 var20 = getOrbitVector(var8 + TEXT_323, var10, var12, var14);
      double var21 = var20.x - var19.x;
      double var23 = var20.y - var19.y;
      double var25 = var20.z - var19.z;
      double var27 = Math.sqrt(var21 * var21 + var23 * var23 + var25 * var25);
      double var29 = var27 > amount30 ? 1.0 / var27 : 0.0;
      double var31 = var21 * var29;
      double var33 = var23 * var29;
      double var35 = var25 * var29;
      float var37 = (float)Mth.clamp(var27 * TEXT_324, TEXT_325, TEXT_326);
      var0.pushPose();
      var0.translate(
         var2 + var19.x - var31 * (TEXT_327 + var16 * TEXT_328),
         var4 + var19.y - var33 * (TEXT_329 + var16 * TEXT_330),
         var6 + var19.z - var35 * (TEXT_331 + var16 * TEXT_332)
      );
      var0.mulPose(mc.gameRenderer.mainCamera().rotation());
      Matrix4f var38 = var0.last().pose();
      float var39 = var16 * (TEXT_333 + TEXT_334 * var37);
      renderTargetGlow(var1, var38, var39, applyAlpha(var18, var17 * (TEXT_335 + TEXT_336 * var37)));
      renderTargetGlow(var1, var38, var16, applyAlpha(var18, var17));
      var0.popPose();
   }

   private static Matrix4f createBillboardMatrix(Matrix4f var0, float var1, float var2, float var3, float var4) {
      Matrix4f var5 = new Matrix4f(var0);
      var5.translate(var1, var2, var4);
      var5.rotate(var3, 0.0F, 1.0F, 0.0F);
      var5.translate(-var1, -var2, 0.0F);
      return var5;
   }

   private static List<Vec3> subdivideCurve(Vec3 var0, Vec3 var1, int var2, double var3) {
      int var5 = (1 << var2) + 1;
      Vec3[] var6 = new Vec3[var5];
      var6[0] = var0;
      var6[var5 - 1] = var1;
      subdivideCurve(var6, 0, var5 - 1, var3, random);
      ArrayList var7 = new ArrayList(var5);

      for (Vec3 var11 : var6) {
         var7.add(var11);
      }

      return var7;
   }

   public static void applyGlowBlur() {
      if (enabled9 && textureTarget2 != null) {
         enabled9 = false;
         RenderTarget var0 = mc.gameRenderer.mainRenderTarget();
         if (var0 != null && var0.getColorTextureView() != null) {
            EspGlowBlurPipeline.blur(textureTarget2, var0, count14, TEXT_34, value34, 1.0F);
            CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var2 = var1.createRenderPass(() -> TARGETESPCUBECOMPOSITE, var0.getColorTextureView(), Optional.empty());

            try {
               var2.setPipeline(pipeline15);
               var2.bindTexture(INSAMPLER, textureTarget2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var2.draw(3, 1, 0, 0);
            } catch (Throwable var6) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }
         }
      }
   }

   private static Vec3 offsetSpherical(Vec3 var0, double var1, double var3, double var5) {
      double var7 = Math.cos(var3) * var1;
      return var0.add(Math.cos(var5) * var7, Math.sin(var3) * var1, Math.sin(var5) * var7);
   }

   private static float computeEnvelope(float var0) {
      if (var0 <= 0.0F || var0 >= 1.0F) {
         return 0.0F;
      } else {
         return var0 < TEXT_270 ? smoothstep(var0 / TEXT_271) : smoothstep(1.0F - (var0 - TEXT_272) / TEXT_273);
      }
   }

   private static AuraEffectsRenderer.AuraParticleSpawn createParticleSpawn(long var0) {
      float var2 = random.nextFloat();
      float var3;
      float var4;
      float var5;
      if (var2 < TEXT_370) {
         float var6 = TEXT_371 + random.nextFloat() * TEXT_372;
         float var7 = TEXT_373 + random.nextFloat() * TEXT_374;
         var4 = var6 - var7 * TEXT_375;
         var3 = var6 + var7 * TEXT_376;
         var5 = TEXT_377 + random.nextFloat() * TEXT_378;
      } else if (var2 < TEXT_379) {
         var4 = TEXT_380 + random.nextFloat() * TEXT_381;
         var3 = TEXT_382 + random.nextFloat() * TEXT_383;
         var5 = TEXT_384 + random.nextFloat() * TEXT_385;
      } else {
         var4 = TEXT_386 - random.nextFloat() * TEXT_387;
         var3 = TEXT_388 + random.nextFloat() * TEXT_389;
         var5 = TEXT_390 + random.nextFloat() * TEXT_391;
      }

      return new AuraEffectsRenderer.AuraParticleSpawn(
         random.nextDouble() * amount31 * TEXT_392,
         random.nextBoolean() ? 1 : -1,
         var5,
         var3,
         var4,
         1.0F,
         TEXT_393 + random.nextFloat() * TEXT_394,
         TEXT_395,
         random.nextInt(4),
         random.nextFloat() * TEXT_396,
         var0,
         1500 + random.nextInt(500),
         random.nextFloat() * TEXT_397
      );
   }

   private AuraEffectsRenderer() {
   }

   private static void renderBeam(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      updatePhase(var2);
      float var8 = (float)var6 * TEXT_633 + value32;
      float var9 = var2.getBbHeight();
      Vec3 var10 = var1.add(0.0, var9 * TEXT_634, 0.0);
      Matrix4f var11 = var0.getPoseStack().last().pose();
      float var12 = var2.getBbWidth() * TEXT_635 + TEXT_636;
      float var13 = var12 * TEXT_637;
      float[] var14 = new float[]{TEXT_638, TEXT_639, TEXT_640};
      float[] var15 = new float[]{TEXT_641, TEXT_642, TEXT_643};
      float[] var16 = new float[]{0.0F, TEXT_644, TEXT_645};
      BufferBuilder var17 = getQuadBuffer();
      BufferBuilder var18 = getQuadBuffer();
      renderBillboard(var18, var11, var10.x, var10.y, var10.z, var12 * TEXT_646, applyAlpha(lerpColorToWhite(var3, TEXT_647), var5 * TEXT_648));
      renderBillboard(var18, var11, var10.x, var10.y, var10.z, var12 * TEXT_649, applyAlpha(lerpColorToWhite(var3, TEXT_650), var5 * TEXT_651));

      for (int var19 = 0; var19 < var14.length; var19++) {
         float var20 = var8 * var15[var19] * TEXT_652 + var16[var19];
         double var21 = Math.toRadians(var20);
         double var23 = Math.toRadians(var14[var19]);
         Vec3 var25 = new Vec3(Math.sin(var23) * Math.cos(var21), Math.cos(var23), Math.sin(var23) * Math.sin(var21));
         Vec3[] var26 = computeBasis(var25);
         int var27 = var19 == var14.length - 1 ? lerpColorToWhite(var4, TEXT_653) : lerpColorToWhite(var3, TEXT_654);
         addBillboardQuad(var17, var11, var10, var26[0], var26[1], var13, applyAlpha(var27, var5 * TEXT_655));
         double var28 = Math.toRadians(var20 * (var15[var19] < 0.0F ? TEXT_656 : TEXT_657) + var16[var19]);
         Vec3 var30 = var10.add(var26[0].scale(Math.cos(var28) * var12)).add(var26[1].scale(Math.sin(var28) * var12));
         renderBillboard(var18, var11, var30.x, var30.y, var30.z, TEXT_658, applyAlpha(lerpColorToWhite(var3, TEXT_659), var5));
         renderBillboard(var18, var11, var30.x, var30.y, var30.z, TEXT_660, applyAlpha(lerpColorToWhite(var3, TEXT_661), var5 * TEXT_662));
      }

      drawMeshOverlay(var17, pipeline11);
      renderTextured(var18, identifier5, true);
   }

   private static void renderAuraRing(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, float var6) {
      float var7 = var5 * TEXT_814;
      if (!(var7 <= TEXT_815)) {
         Vec3 var8 = mc.gameRenderer.mainCamera().position();
         float var9 = var2.getBbHeight();
         long var10 = Math.max(1L, Math.round(TEXT_816 / value27));
         double var12 = (double)(System.currentTimeMillis() % var10) / var10 * amount72 * TEXT_817;
         float var14 = 0.0F;
         if (enabled2 && var2.hurtTime > 0) {
            var14 = Mth.clamp((var2.hurtTime - var6) / TEXT_818, 0.0F, 1.0F);
         }

         float var15 = var2.getBbWidth() * TEXT_819;
         float var16 = var2.getBbWidth() + var15 - var15 * var7;
         float var17 = (float)(var1.x - var8.x);
         float var18 = (float)(var1.y - var8.y);
         float var19 = (float)(var1.z - var8.z);
         float var20 = var18 + var9 * (float)(TEXT_820 + TEXT_821 * Math.cos(var12));
         float var21 = (float)(Math.sin(var12) * var9 * TEXT_822);
         Matrix4f var22 = var0.getPoseStack().last().pose();
         BufferBuilder var23 = getQuadBuffer();
         byte var24 = 2;
         float var25 = TEXT_823;
         float var26 = TEXT_824;

         for (int var27 = 0; var27 < var24; var27++) {
            float var28 = var20 + var25 / var24 * var27;
            float var29 = var7 * (1.0F - (float)var27 / var24 * TEXT_825);
            int var30 = var27 * 10;

            for (int var31 = 0; var31 < 360; var31 += 5) {
               int var32 = var31 / 5;
               int var33 = getTargetColor(var3, var4, var31 * 5 + var30, var14, TEXT_826);
               Vector4f var34 = ColorHelper.toVector4f(applyAlpha(var33, var29));
               float var35 = var17 + (float)(amounts[var32] * var16);
               float var36 = var19 + (float)(amounts2[var32] * var16);
               float var37 = var17 + (float)(amounts[var32 + 1] * var16);
               float var38 = var19 + (float)(amounts2[var32 + 1] * var16);
               float var39 = var37 - var35;
               float var40 = var38 - var36;
               float var41 = Mth.sqrt(var39 * var39 + var40 * var40);
               float var42 = var41 == 0.0F ? var26 : -var40 / var41 * var26;
               float var43 = var41 == 0.0F ? 0.0F : var39 / var41 * var26;
               addColoredVertex(var23, var22, var35 + var42, var28, var36 + var43, 0.0F, 0.0F, var34);
               addColoredVertex(var23, var22, var37 + var42, var28, var38 + var43, 0.0F, 1.0F, var34);
               addColoredVertex(var23, var22, var37 - var42, var28, var38 - var43, 1.0F, 1.0F, var34);
               addColoredVertex(var23, var22, var35 - var42, var28, var36 - var43, 1.0F, 0.0F, var34);
            }
         }

         for (int var44 = 0; var44 < 360; var44 += 5) {
            int var45 = var44 / 5;
            int var46 = getTargetColor(var3, var4, var44 * 20, var14, TEXT_827);
            int var47 = getTargetColor(var3, var4, (var44 + 5) * 20, var14, TEXT_828);
            Vector4f var48 = ColorHelper.toVector4f(applyAlpha(var46, var7));
            Vector4f var49 = ColorHelper.toVector4f(applyAlpha(var46, 0.0F));
            Vector4f var50 = ColorHelper.toVector4f(applyAlpha(var47, var7));
            Vector4f var51 = ColorHelper.toVector4f(applyAlpha(var47, 0.0F));
            float var52 = var17 + (float)(amounts[var45] * var16);
            float var53 = var19 + (float)(amounts2[var45] * var16);
            float var54 = var17 + (float)(amounts[var45 + 1] * var16);
            float var55 = var19 + (float)(amounts2[var45 + 1] * var16);
            float var56 = var20 + var21;
            addColoredVertex(var23, var22, var52, var20, var53, 0.0F, 0.0F, var48);
            addColoredVertex(var23, var22, var52, var56, var53, 0.0F, 1.0F, var49);
            addColoredVertex(var23, var22, var54, var56, var55, 1.0F, 1.0F, var51);
            addColoredVertex(var23, var22, var54, var20, var55, 1.0F, 0.0F, var50);
         }

         drawMeshOverlay(var23, pipeline13);
      }
   }

   private static void renderTrail(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5) {
      if (var5 <= TEXT_913) {
         clearPositions();
      } else {
         var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
         long var6 = System.currentTimeMillis();
         PoseStack var8 = var0.getPoseStack();
         BufferBuilder var9 = getQuadBuffer();

         for (int var10 = 0; var10 < positionLists.length; var10++) {
            double var11 = var6 * TEXT_914;
            double var13 = var10 * (amount74 / positionLists.length);
            double var15 = var2.getBbWidth() + TEXT_915;
            double var17 = Math.sin(var11 + var13) * var15;
            double var19 = Math.cos(var11 + var13) * var15;
            double var21 = var10 % 2 == 0 ? 1.0 : TEXT_916;
            double var23 = Math.sin((var11 + var13) * TEXT_917) * var21;
            double var25 = var23 * (var2.getBbHeight() * TEXT_918) + var2.getBbHeight() * TEXT_919;
            LinkedList var27 = positionLists[var10];
            Vec3 var28 = new Vec3(var17, var25, var19);
            if (!var27.isEmpty()) {
               Vec3 var29 = (Vec3)var27.getFirst();
               double var30 = var29.distanceTo(var28);
               int var32 = Mth.clamp((int)Math.ceil(var30 / TEXT_920), 1, 6);

               for (int var33 = 1; var33 <= var32; var33++) {
                  double var34 = (double)var33 / var32;
                  var27.addFirst(var29.lerp(var28, var34));
               }
            } else {
               var27.addFirst(var28);
            }

            while (var27.size() > 34) {
               var27.removeLast();
            }

            int var42 = 0;
            int var43 = var27.size();

            for (Object var44_obj : var27) {
               Vec3 var44 = (Vec3)var44_obj;
               float var45 = 1.0F - (float)var42 / var43;
               float var46 = (float)(var1.x + var44.x);
               float var35 = (float)(var1.y + var44.y);
               float var36 = (float)(var1.z + var44.z);
               int var37 = ColorHelper.lerpColor(var3, var4, var45);
               float var38 = var42 == 0 ? TEXT_921 : TEXT_922;
               float var39 = var38 * var45 * var5;
               float var40 = (float)(Math.pow(var45, TEXT_923) * var5);
               renderBillboard(var9, var8, var46, var35, var36, var39, applyAlpha(var37, var40));
               if (var42 == 0) {
                  renderBillboard(var9, var8, var46, var35, var36, TEXT_924 * var5, applyAlpha(-1, var5));
               }

               var42++;
            }
         }

         renderTextured(var9, identifier6, false);
      }
   }

   private static float approach(float var0, float var1, float var2) {
      if (var0 < var1) {
         return Math.min(var0 + var2, var1);
      } else {
         return var0 > var1 ? Math.max(var0 - var2, var1) : var0;
      }
   }

   private static int applyAlpha(int var0, float var1) {
      return ColorHelper.packArgb(
         ColorHelper.getRed(var0),
         ColorHelper.getGreen(var0),
         ColorHelper.getBlue(var0),
         ColorHelper.getAlpha(var0) * Mth.clamp(var1, 0.0F, 1.0F)
      );
   }

   private static void renderSphere(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      Vec3 var7 = mc.gameRenderer.mainCamera().position();
      Vec3 var8 = var2.position().add(0.0, var2.getBbHeight() / TEXT_970, 0.0);
      float var9 = var2.getBbWidth() * TEXT_971;
      float var10 = var2.getBbHeight();
      float var11 = TEXT_972 - TEXT_973 * var4;
      float var12 = (float)(var5 % TEXT_974) / TEXT_975 + var4;
      PoseStack var13 = var0.getPoseStack();
      BufferBuilder var14 = getBuffer();

      for (int var15 = 0; var15 < 360; var15 += 20) {
         double var16 = Math.toRadians(var15 + var12 * TEXT_976);
         float var18 = (float)Math.sin(var16) * var9 * var11;
         float var19 = (float)Math.cos(var16) * var9 * var11;
         float var20 = TEXT_977 + var10 * Math.abs((float)Math.sin(var15));
         Vec3 var21 = var1.add(var18, var20, var19);
         var13.pushPose();
         var13.translate(var21.x - var7.x, var21.y - var7.y, var21.z - var7.z);
         Vector3f var22 = new Vector3f((float)(var8.x - var21.x), (float)(var8.y - var21.y), (float)(var8.z - var21.z)).normalize();
         var13.mulPose(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), var22));
         drawDots(var14, var13, TEXT_978, applyAlpha(var3, var4));
         var13.popPose();
      }

      drawMeshOverlay(var14, getPipeline2());
      BufferBuilder var23 = getQuadBuffer();

      for (int var24 = 0; var24 < 360; var24 += 20) {
         double var17 = Math.toRadians(var24 + var12 * TEXT_979);
         float var25 = (float)Math.sin(var17) * var9 * var11;
         float var26 = (float)Math.cos(var17) * var9 * var11;
         float var27 = TEXT_980 + var10 * Math.abs((float)Math.sin(var24));
         Vec3 var28 = var1.add(var25, var27, var26);
         renderBillboard(var23, var13, var28.x - var7.x, var28.y - var7.y, var28.z - var7.z, TEXT_981 * var4, applyAlpha(var3, var4 * TEXT_982));
         renderBillboard(var23, var13, var28.x - var7.x, var28.y - var7.y, var28.z - var7.z, TEXT_983 * var4, applyAlpha(var3, var4 * TEXT_984));
      }

      drawMesh(var23, identifier7, false, getPipeline4());
   }

   public static void setParams(boolean var0, float var1, int var2) {
      enabled13 = var0;
      value36 = var1;
      count17 = var2;
   }

   private static float hashNoise(int var0) {
      float var1 = (float)Math.sin(var0 * TEXT_717) * TEXT_718;
      return var1 - (float)Math.floor(var1);
   }

   private static void clearPositions() {
      for (LinkedList var3 : positionLists) {
         var3.clear();
      }
   }

   private static void renderBillboard(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, float var8, int var9) {
      PoseStack var10 = new PoseStack();
      var10.mulPose(var1);
      var10.translate(var2, var4, var6);
      var10.mulPose(mc.gameRenderer.mainCamera().rotation());
      renderTargetGlow(var0, var10.last().pose(), var8, var9);
   }

   private static Vec3 rotateVec(Vec3 var0, double var1, double var3, double var5) {
      double var7 = Math.sin(var1);
      double var9 = Math.cos(var1);
      double var11 = var0.y * var9 - var0.z * var7;
      double var13 = var0.y * var7 + var0.z * var9;
      var0 = new Vec3(var0.x, var11, var13);
      double var15 = Math.sin(var3);
      double var17 = Math.cos(var3);
      double var19 = var0.x * var17 - var0.z * var15;
      var13 = var0.x * var15 + var0.z * var17;
      var0 = new Vec3(var19, var0.y, var13);
      double var21 = Math.sin(var5);
      double var23 = Math.cos(var5);
      var19 = var0.x * var23 - var0.y * var21;
      var11 = var0.x * var21 + var0.y * var23;
      return new Vec3(var19, var11, var0.z);
   }

   private static void renderGlow(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, long var6) {
      float var8 = (float)Math.sin(var2.hurtTime * amount75 / TEXT_925);
      value31 = value31 + (var8 - value31) * (float)Math.sin(Math.min(var5 / TEXT_926, 1.0F) * amount76 / TEXT_927);
      int var9 = (int)((var6 / TEXT_928 + 1L) % TEXT_929);
      var9 = var9 >= 180 ? 360 - var9 : var9;
      int var10 = ColorHelper.packArgb(
         Math.min(255, Math.round(ColorHelper.getRed(var3) / TEXT_930)),
         Math.min(255, Math.round(ColorHelper.getGreen(var3) / TEXT_931)),
         Math.min(255, Math.round(ColorHelper.getBlue(var3) / TEXT_932)),
         TEXT_933
      );
      int var11 = ColorHelper.lerpColor(var3, var10, var9 / TEXT_934);
      if (enabled2) {
         var11 = ColorHelper.lerpColor(var11, TEXT_935, value31);
      }

      var11 &= TEXT_936;
      float var12 = (float)Math.cos(var6 / TEXT_937) * TEXT_938 + value31 * TEXT_939;
      float var13 = (1.0F - TEXT_940 * value31) * var4;
      Camera var14 = mc.gameRenderer.mainCamera();
      Vec3 var15 = var14.position();
      PoseStack var16 = var0.getPoseStack();

      for (int var17 = 0; var17 < 3; var17++) {
         BufferBuilder var18 = CubeFieldRenderer.getBuffer(var17 == 2, var17 == 0);

         for (int var19 = 0; var19 < 360; var19 += 12) {
            float var20 = (float)Math.toRadians(var19 + var12);
            float var21 = (float)(Math.sin(var20) * var2.getBbWidth() * TEXT_941 * TEXT_942);
            float var22 = (float)(Math.cos(var20) * var2.getBbWidth() * TEXT_943 * TEXT_944);
            double var23 = var2.getBbHeight() * Math.abs(Math.sin(((int)(var19 * TEXT_945) & TEXT_946) * amount77 * TEXT_947 / TEXT_948));
            var16.pushPose();
            var16.translate(var1.x + var21 - var15.x, var1.y + var23 - var15.y, var1.z + var22 - var15.z);
            if (var17 == 0) {
               var16.mulPose(var14.rotation());
               CubeFieldRenderer.addQuad(var18, var16.last().pose(), TEXT_949 * var13, var11 | (int)(var4 * TEXT_950 * TEXT_951) << 24);
            } else {
               var16.mulPose(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f(-var21, (float)(-var23), -var22).normalize()));
               if (var17 == 1) {
                  CubeFieldRenderer.drawCubeFaces(var18, var16.last().pose(), TEXT_952 * var13, var11 | (int)(var4 * TEXT_953 * TEXT_954) << 24);
               } else {
                  CubeFieldRenderer.drawCube(var18, var16.last().pose(), TEXT_955 * var13, var11 | (int)(var4 * TEXT_956) << 24);
               }
            }

            var16.popPose();
         }

         CubeFieldRenderer.drawMesh(var18, var17 == 2, var17 == 0 ? CubeFieldRenderer.identifier : null, !enabled3);
      }
   }

   private static void spawnSpark(double var0, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15) {
      Vec3 var16 = getOrbitVector(var6, var8, var10, var12);
      auraSparkList.addLast(
         new AuraEffectsRenderer.AuraSpark(new Vec3(var0 + var16.x, var2 + var16.y, var4 + var16.z), System.currentTimeMillis(), var14, var15)
      );

      while (auraSparkList.size() > 130) {
         auraSparkList.pollFirst();
      }
   }

   private static void renderGround(WorldRenderEvent var0, Vec3 var1, int var2, float var3) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      BufferBuilder var4 = getQuadBuffer();
      PoseStack var5 = var0.getPoseStack();
      float var6 = value23 * TEXT_831;
      float var7 = smoothstep(value22);

      for (int var8 = 0; var8 < 9; var8 += 3) {
         for (int var9 = 0; var9 < 12; var9++) {
            float var10 = var6 + var9 * TEXT_832;
            int var11 = var8 * var8;
            double var12 = var1.x + TEXT_833 * Mth.sin(var10 + var11);
            double var14 = var1.y + TEXT_834 + TEXT_835 * Mth.sin(var6 + var9 * TEXT_836) + TEXT_837 * var8;
            double var16 = var1.z + TEXT_838 * Mth.cos(var10 - var11);
            float var18 = TEXT_839 * var7 * (TEXT_840 + var9 / TEXT_841);
            var5.pushPose();
            var5.translate(var12, var14, var16);
            var5.mulPose(mc.gameRenderer.mainCamera().rotation());
            renderTargetGlow(var4, var5.last().pose(), var18, applyAlpha(var2, var3));
            var5.popPose();
         }
      }

      renderTextured(var4, identifier3, true);
   }

   private static int scaleColor(int var0, float var1) {
      return ColorHelper.packArgb(
         Math.min(255, Math.round(ColorHelper.getRed(var0) * var1)),
         Math.min(255, Math.round(ColorHelper.getGreen(var0) * var1)),
         Math.min(255, Math.round(ColorHelper.getBlue(var0) * var1)),
         ColorHelper.getAlpha(var0)
      );
   }

   private static void renderBeam(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      addBillboardQuad(var0, var1, var2, var3, var4, var5 * 2.0F / TEXT_781, var6);
   }

   private static float computeOffset(int var0, float var1, float var2) {
      return switch (var0 & 3) {
         case 0 -> var1 + var2;
         case 1 -> -var1 + var2;
         case 2 -> var1 - var2;
         default -> -var1 - var2;
      };
   }

   public static void beginFrame() {
      TargetLightingRenderer.reset();
      enabled12 = true;
      event = null;
      entity2 = null;
      text10 = null;
      gpuBufferSlice = RenderSystem.getProjectionMatrixBuffer();
      projectionType = RenderSystem.getProjectionType();
   }

   private static Vec3 offsetPosition(Vec3 var0, double var1, double var3, float var5, float var6, int var7, float var8) {
      double var9 = var5 + var7 * var6 * amount50 * TEXT_499 * var8 + (random.nextDouble() - TEXT_500) * TEXT_501;
      double var11 = var3 * (TEXT_502 + random.nextDouble() * TEXT_503);
      double var13 = var1 * (TEXT_504 + var8 * TEXT_505) + (random.nextDouble() - TEXT_506) * var1 * TEXT_507;
      return var0.add(Math.cos(var9) * var11, var13, Math.sin(var9) * var11);
   }

   private static void drawSegments(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13
   ) {
      Vector4f var14 = ColorHelper.toVector4f(var11);
      Vector4f var15 = ColorHelper.toVector4f(var12);
      Vector4f var16 = ColorHelper.toVector4f(var13);
      addColoredVertex(var0, var1, var2, var3, var4, TEXT_1091, TEXT_1092, var14);
      addColoredVertex(var0, var1, var8, var9, var10, TEXT_1093, TEXT_1094, var16);
      addColoredVertex(var0, var1, var5, var6, var7, TEXT_1095, TEXT_1096, var15);
      addColoredVertex(var0, var1, var5, var6, var7, TEXT_1097, TEXT_1098, var15);
   }

   public static void setEnabled(boolean var0, float var1) {
      enabled6 = var0;
      value33 = var1;
   }

   private static float easeOutBack(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F) - 1.0F;
      return 1.0F + TEXT_344 * var1 * var1 * var1 + TEXT_345 * var1 * var1;
   }

   private static void renderBursts(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7) {
      double var8 = System.nanoTime() * amount47;
      float var10 = (float)(var8 * TEXT_461);
      if (var7 && var5 - time20 >= TEXT_462 && auraBurstList.size() < 18) {
         for (int var11 = 0; var11 < 2 && auraBurstList.size() < 18; var11++) {
            auraBurstList.add(createBurst(var2, var1, var5, var10));
         }

         time20 = var5;
      }

      auraBurstList.removeIf(var2x -> var5 - var2x.time7 > var2x.time9);
      if (!auraBurstList.isEmpty() && !(var4 <= TEXT_463)) {
         Vec3 var35 = mc.gameRenderer.mainCamera().position();
         Matrix4f var12 = var0.getPoseStack().last().pose();
         PoseStack var13 = var0.getPoseStack();
         int var14 = lerpColorToWhite(var3, TEXT_464);
         int var15 = lerpColorToWhite(var3, TEXT_465);
         BufferBuilder var16 = getQuadBuffer();
         BufferBuilder var17 = getQuadBuffer();

         for (AuraEffectsRenderer.AuraBurst var19 : auraBurstList) {
            float var20 = (float)(var5 - var19.time7) / (float)var19.time9;
            if (!(var20 < 0.0F) && !(var20 > 1.0F)) {
               float var21 = (float)Math.sin(amount48 * Mth.clamp(var20, 0.0F, 1.0F));
               var21 = smoothstep(var21);
               float var22 = var4 * var21;
               if (!(var22 <= TEXT_466)) {
                  double var23 = (System.nanoTime() - var19.time8) * amount49;
                  float var25 = (float)(var23 * var19.value18 * var19.count4);
                  float var26 = (float)Math.cos(var25);
                  float var27 = (float)Math.sin(var25);
                  ArrayList var28 = new ArrayList(var19.positionList2.size());

                  for (Vec3 var30 : var19.positionList2) {
                     double var31 = var30.x * var26 - var30.z * var27;
                     double var33 = var30.x * var27 + var30.z * var26;
                     var28.add(var1.add(var31, var30.y, var33).subtract(var35));
                  }

                  if (var28.size() >= 2) {
                     for (int var37 = 0; var37 < var28.size(); var37++) {
                        Vec3 var38 = (Vec3)var28.get(var37);
                        float var39 = 1.0F - (float)var37 / Math.max(1, var28.size() - 1) * TEXT_467;
                        renderBillboard(var16, var13, var38.x, var38.y, var38.z, TEXT_468 * var39 * var19.value17, applyAlpha(var3, var22 * TEXT_469));
                        renderBillboard(var16, var13, var38.x, var38.y, var38.z, TEXT_470 * var39 * var19.value17, applyAlpha(var14, var22 * TEXT_471));
                        renderBillboard(var16, var13, var38.x, var38.y, var38.z, TEXT_472 * var39 * var19.value17, applyAlpha(var15, var22 * TEXT_473));
                     }

                     renderTrail(var17, var12, var28, TEXT_474 * var19.value17, applyAlpha(var3, var22 * TEXT_475));
                     renderTrail(var17, var12, var28, TEXT_476 * var19.value17, applyAlpha(var14, var22 * TEXT_477));
                     renderTrail(var17, var12, var28, TEXT_478 * var19.value17, applyAlpha(var15, var22));
                     renderTrail(var17, var12, var28, TEXT_479 * var19.value17, applyAlpha(-1, var22));
                  }
               }
            }
         }

         drawMesh(var16, identifier5, false, pipeline16);
         drawMesh(var17, identifier8, false, pipeline16);
      }
   }

   private static double[] buildCircleTable(boolean var0) {
      double[] var1 = new double[73];

      for (int var2 = 0; var2 <= 72; var2++) {
         double var3 = Math.toRadians(var2 * TEXT_830);
         var1[var2] = var0 ? Math.cos(var3) : Math.sin(var3);
      }

      return var1;
   }

   private static int getRainbowColor(int var0, int var1, int var2, boolean var3) {
      int var4 = (int)((System.currentTimeMillis() / TEXT_1105 + var2) % TEXT_1106);
      if (var4 >= 180) {
         var4 = 360 - var4;
      }

      int var5 = ColorHelper.lerpColor(var0, var1, var4 / TEXT_1107);
      return var3 ? lerpColorToWhite(var5, TEXT_1108) : var5;
   }

   private static void reset17() {
      value28 = 1.0F;
      value29 = 0.0F;
      amount8 = 0.0;
      enabled = false;
      count10 = count31;
   }

   private static void draw(BufferBuilder var0, BufferBuilder var1, RenderPipeline var2) {
      renderTargetPass(var0, var1, var2, -1);
   }

   private static void renderOrb(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      float var5 = var2.getBbWidth() * TEXT_240;
      float var6 = (float)(System.currentTimeMillis() % TEXT_241) / TEXT_242;
      int var7 = Mth.clamp(count11, 2, 4);
      float var8 = TEXT_243 / var7;
      float var9 = TEXT_244;
      float var10 = var8 - var9;
      byte var11 = 0;
      int var12 = 0;
      int var13 = 0;
      Matrix4f var14 = var0.getPoseStack().last().pose();
      BufferBuilder var15 = getQuadBuffer();

      for (int var16 = 0; var16 < 360; var16 += 2) {
         if (var12 > 0) {
            var12 -= 2;
            if (var12 <= 0) {
               var13++;
            }
         } else {
            float var17 = TEXT_245 + TEXT_246 * var11;
            float var18 = TEXT_247 + TEXT_248 * var11;
            var11 += 2;
            if (var11 > var9) {
               var12 = (int)var10;
               var11 = 0;
            } else {
               float var19 = Math.max(TEXT_249, TEXT_250 - TEXT_251 * var4);
               float var20 = (float)Math.toRadians(var16 + var6);
               float var21 = (float)(var1.x + Math.sin(var20) * var5 * var19);
               float var22 = (float)(var1.z + Math.cos(var20) * var5 * var19);
               float var23 = (var13 % 2 == 0 ? TEXT_252 : TEXT_253) * var2.getBbHeight();
               float var24 = (float)Math.sin(Math.toRadians(var16 / 2.0F + var6 / TEXT_254));
               float var25 = (float)(var1.y + var2.getBbHeight() * TEXT_255 + var2.getBbHeight() / TEXT_256 * var24 + var23);
               renderBillboard(var15, var14, var21, var25, var22, var18, applyAlpha(var3, var4 * TEXT_257));
               renderBillboard(var15, var14, var21, var25, var22, var17, applyAlpha(var3, var4));
            }
         }
      }

      renderTextured(var15, identifier8, true);
   }

   private static void renderTargetPass(BufferBuilder var0, BufferBuilder var1, RenderPipeline var2, int var3) {
      RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
      if (var4 != null && var4.getColorTextureView() != null && var4.getDepthTextureView() != null) {
         TextureTarget var5 = ensureTextureTarget(var4.width, var4.height);
         var5.copyDepthFrom(var4);
         drawMeshToTarget(var1, var2, var5, true);
         EspGlowBlurPipeline.blur(var5, var4, var3, TEXT_628, TEXT_629, 1.0F);
         drawMeshOverlay(var0, var2);
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var7 = var6.createRenderPass(() -> TARGETESPLIGHTNINGCORE, var4.getColorTextureView(), Optional.empty());

         try {
            var7.setPipeline(pipeline19);
            var7.bindTexture(INSAMPLER2, var5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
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

   public static void renderEffect(WorldRenderEvent var0, LivingEntity var1, String var2, int var3, int var4) {
      if (enabled12 && enabled5 && (var2.equals(GHOSTS) || var2.equals(CRYSTALS) || var2.equals(LIGHTNING)) && (var1 != null && var1.isAlive() || isActive())) {
         TargetLightingRenderer.ensureTargets();
      }

      if (enabled12 && isEffectEnabled(var2)) {
         event = var0;
         entity2 = var1;
         text10 = var2;
         count15 = var3;
         count16 = var4;
      } else {
         long var5 = System.currentTimeMillis();
         float var7 = time12 == 0L ? 0.0F : Math.min(TEXT_35, (float)(var5 - time12) / TEXT_36);
         time12 = var5;
         boolean var8 = var1 != null && var1.isAlive();
         if (var8) {
            count8 = var3;
            count9 = var4;
         }

         boolean var9 = var2.equals(RING) && text2.equals(TYPE_3);
         float var10 = var9 ? 1.0F : (!var8 && var2.equals(KUB) ? TEXT_37 : TEXT_38);
         value22 = approach(value22, var8 ? 1.0F : 0.0F, var7 / var10);
         if (var8) {
            entity = var1;
         }

         if (!text.equals(var2)) {
            if (LIGHTNING2.equals(text) && TYPE_32.equals(text9)) {
               LightningEspRenderer.reset();
            }

            value23 = 0.0F;
            vectorList2.clear();
            count7 = count24;
            vectorList.clear();
            count6 = count25;
            auraRingBurstList.clear();
            time13 = 0L;
            auraParticleSpawnList.clear();
            time19 = 0L;
            auraBurstList.clear();
            time20 = 0L;
            clearPositions();
            auraParticlePointList.clear();
            amount7 = 0.0;
            count13 = count26;
            enabled9 = false;
            value35 = 0.0F;
            enabled10 = false;
            enabled11 = false;
            amount9 = 0.0;
            amount10 = 0.0;
            amount11 = 0.0;
            amount12 = 0.0;
            amount13 = 0.0;
            amount14 = 0.0;
            text7 = "";
            text8 = "";
            text9 = "";
            auraSparkList.clear();
            time18 = 0L;
            count12 = count27;
            reset17();
            text = var2;
         }

         boolean var11 = var2.equals(CRYSTALS2) && text5.equals(TYPE_4);
         float var12 = time17 == 0L ? 0.0F : (float)(var5 - time17) / TEXT_39;
         if (var11) {
            value30 = value30 + ((var8 ? 1.0F : 0.0F) - value30) * (float)Math.sin(Math.min(var12 / TEXT_40, 1.0F) * amount15 / TEXT_41);
            value22 = value30;
            time17 = var5;
         } else {
            time17 = 0L;
            value30 = 0.0F;
            value31 = 0.0F;
         }

         if (entity != null && !(value22 <= (var11 ? TEXT_42 : TEXT_43))) {
            value23 += var7;
            float var13 = var0.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Vec3 var14 = new Vec3(
               Mth.lerp(var13, entity.xo, entity.getX()), Mth.lerp(var13, entity.yo, entity.getY()), Mth.lerp(var13, entity.zo, entity.getZ())
            );
            float var15 = entity.hurtDuration <= 0 ? 0.0F : Mth.clamp((float)entity.hurtTime / entity.hurtDuration, 0.0F, 1.0F);
            int var16 = enabled2 ? ColorHelper.lerpColor(var3, TEXT_44, var15) : var3;
            int var17 = enabled2 ? ColorHelper.lerpColor(var4, TEXT_45, var15) : var4;
            float var18 = var11 ? value22 : smoothstep(value22);
            TargetLightingRenderer.beginFrame(enabled5 && (var2.equals(GHOSTS2) || var2.equals(CRYSTALS3) || var2.equals(LIGHTNING3)), var0.getPoseStack().last().pose());

            try {
               switch (var2) {
                  case RING2:
                     if (TYPE_33.equals(text2)) {
                        float var29 = var8 ? easeOutCubic(value22) : 1.0F - (1.0F - value22) * (1.0F - value22);
                        renderRing(var0, var14, entity, applyHurtFlash(entity, var3, var7, var5), var29);
                     } else if (TYPE_22.equals(text2)) {
                        renderAuraRing(var0, var14, entity, var3, var4, var18, var13);
                     } else {
                        renderParticles(var0, var14, entity, var16, var18);
                     }
                     break;
                  case OBRUCH:
                     renderRipple(var0, var14, entity, var16, var18);
                     break;
                  case GHOSTS3:
                     if (!text7.equals(text4)) {
                        clearPositions();
                        auraParticlePointList.clear();
                        amount7 = 0.0;
                        auraSparkList.clear();
                        time18 = 0L;
                        count12 = count28;
                        reset17();
                        text7 = text4;
                     }

                     switch (text4) {
                        case TYPE_23:
                           renderAura(var0, var14, entity, var16, var17, var18);
                           return;
                        case TYPE_34:
                           renderTrail(var0, var14, entity, var16, var17, var18);
                           return;
                        case TYPE_42:
                           renderParticles(var0, var14, entity, var16, var17, var8);
                           return;
                        case TYPE_5:
                           renderLightning(var0, var14, entity, var16, var17, value22, var13);
                           return;
                        case TYPE_6:
                           renderOrb(var0, var14, entity, var16, var18);
                           return;
                        case TYPE_7:
                           renderSpark(var0, var14, entity, var16, var18);
                           return;
                        case TYPE_8:
                           renderHitFlash(var0, var14, entity, var16, var18, var7, var8);
                           return;
                        default:
                           renderGround(var0, var14, var16, var18);
                           return;
                     }
                  case CRYSTALS4:
                     if (!text8.equals(text5)) {
                        vectorList2.clear();
                        count7 = count29;
                        vectorList.clear();
                        count6 = count30;
                        text8 = text5;
                     }

                     switch (text5) {
                        case TYPE_24:
                           renderAuraParticles(var0, var14, entity, var16, var18, var5);
                           return;
                        case TYPE_35:
                           renderSphere(var0, var14, entity, var16, var18, var5);
                           return;
                        case TYPE_43:
                           renderGlow(var0, var14, entity, var3, var18, var12, var5);
                           return;
                        default:
                           renderAura(var0, var14, entity, var16, var4, var18, var5);
                           return;
                     }
                  case ROMBIKI:
                     renderEffects(var0, var14, entity, var16, var4, var18, var5);
                     break;
                  case LIGHTNING4:
                     try {
                        if (!text9.equals(text6)) {
                           if (TYPE_36.equals(text9)) {
                              LightningEspRenderer.reset();
                           }

                           auraRingBurstList.clear();
                           auraParticleSpawnList.clear();
                           auraBurstList.clear();
                           time13 = 0L;
                           time19 = 0L;
                           time20 = 0L;
                           text9 = text6;
                        }

                        if (TYPE_15.equals(text6)) {
                           spawnBurst(var0, var14, entity, var16, var18, var5, var8, var15);
                        } else if (TYPE_37.equals(text6)) {
                           LightningEspRenderer.render(mc.gameRenderer.mainCamera(), var13, entity, var18, var3, enabled2, enabled4 ? NEVER : AUTO);
                        } else {
                           renderBursts(var0, var14, entity, var16, var18, var5, var8);
                        }
                     } catch (Throwable var26) {
                        var26.printStackTrace();
                        auraRingBurstList.clear();
                        auraParticleSpawnList.clear();
                        auraBurstList.clear();
                        time13 = 0L;
                        time19 = 0L;
                        time20 = 0L;
                     }
                     break;
                  case KUB2:
                     renderAura(var0, var14, entity, var16, value22, var7, var8, var15);
                     break;
                  case SQUARE:
                     renderHurtOverlay(var0, var14, entity, var16, var18);
                     break;
                  case TREUGOLNIK:
                     renderSpiral(var0, var14, entity, var16, var18, var5);
                     break;
                  case PENTOGRAMMA:
                     renderAura(var0, var14, entity, var16, var18, var15);
               }
            } finally {
               TargetLightingRenderer.render(var0.getMatrix());
            }
         } else {
            if (!var8) {
               entity = null;
            }

            clearPositions();
            auraParticlePointList.clear();
            auraSparkList.clear();
         }
      }
   }

   private static void renderHurtOverlay(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      boolean var5 = TYPE_25.equals(text3);
      float var6 = var2.hurtDuration <= 0 ? 0.0F : Mth.clamp((float)var2.hurtTime / var2.hurtDuration, 0.0F, 1.0F);
      float var7 = Mth.lerpInt(value22, 2, 1) * (var5 ? TEXT_665 : TEXT_666);
      float var8 = (float)Math.sin(value23 * TEXT_667) * TEXT_668;
      int var9 = var3;
      if (var5) {
         int var10 = Mth.clamp((int)(ColorHelper.getRed(var3) * (1.0F - var6) + TEXT_669 * var6), 0, 255);
         int var11 = Mth.clamp((int)(ColorHelper.getGreen(var3) * (1.0F - var6)), 0, 255);
         int var12 = Mth.clamp((int)(ColorHelper.getBlue(var3) * (1.0F - var6)), 0, 255);
         var9 = ColorHelper.packArgb(var10, var11, var12, ColorHelper.getAlpha(var3));
      }

      BufferBuilder var14 = getQuadBuffer();
      PoseStack var15 = var0.getPoseStack();
      var15.pushPose();
      var15.translate(var1.x, var1.y + var2.getBbHeight() * TEXT_670, var1.z);
      var15.mulPose(mc.gameRenderer.mainCamera().rotation());
      var15.mulPose(Axis.ZP.rotationDegrees(var8));
      renderTargetGlow(var14, var15.last().pose(), var7, applyAlpha(var9, var4));
      var15.popPose();
      renderTextured(var14, var5 ? identifier2 : identifier, true);
   }

   private static void spawnBurst(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7, float var8) {
      if (var7 && var5 - time13 >= TEXT_515 && auraRingBurstList.size() < 5) {
         auraRingBurstList.add(createRingBurst(var2, var1, var5));
         if (random.nextFloat() < TEXT_516 && auraRingBurstList.size() < 5) {
            auraRingBurstList.add(createRingBurst(var2, var1, var5 + TEXT_517));
         }

         time13 = var5;
      }

      Iterator var9 = auraRingBurstList.iterator();

      while (var9.hasNext()) {
         AuraEffectsRenderer.AuraRingBurst var10 = (AuraEffectsRenderer.AuraRingBurst)var9.next();
         if (var5 - var10.time10 > var10.time11) {
            var9.remove();
         }
      }

      if (!auraRingBurstList.isEmpty()) {
         int var34 = lerpColorToWhite(var3, TEXT_518);
         int var11 = lerpColorToWhite(var3, TEXT_519);
         BufferBuilder var12 = getQuadBuffer();
         BufferBuilder var13 = getQuadBuffer();
         Matrix4f var14 = var0.getPoseStack().last().pose();
         Vec3 var15 = mc.gameRenderer.mainCamera().position();

         for (AuraEffectsRenderer.AuraRingBurst var17 : auraRingBurstList) {
            float var18 = (float)(var5 - var17.time10) / (float)var17.time11;
            if (!(var18 < 0.0F)) {
               float var19 = easeOutCubic(Mth.clamp(var18 / TEXT_520, 0.0F, 1.0F));
               float var20 = 1.0F - smoothstep(Mth.clamp((var18 - TEXT_521) / TEXT_522, 0.0F, 1.0F));
               float var21 = 1.0F - smoothstep(Mth.clamp(var18 / TEXT_523, 0.0F, 1.0F));
               float var22 = TEXT_524 + TEXT_525 * (float)Math.sin(var5 * TEXT_526 + var17.value19);
               float var23 = var4 * var20 * var22;
               if (!(var23 <= TEXT_527)) {
                  Vec3 var24 = var1.subtract(var17.position3);

                  for (AuraEffectsRenderer.AuraTrail var26 : var17.auraTrailList) {
                     float var27 = Mth.clamp((var19 - var26.value15) / Math.max(TEXT_528, 1.0F - var26.value15), 0.0F, 1.0F);
                     if (!(var27 <= TEXT_529)) {
                        ArrayList var28 = new ArrayList(var26.positionList.size());

                        for (Vec3 var30 : var26.positionList) {
                           var28.add(var30.add(var24).subtract(var15));
                        }

                        float var35 = var23 * (TEXT_530 + var26.value14 * TEXT_531);

                        for (int var36 = 1; var36 <= 2; var36++) {
                           float var31 = (var28.size() - 1) * var27 * var36 * TEXT_532;
                           int var32 = Math.min((int)var31, var28.size() - 1);
                           Vec3 var33 = ((Vec3)var28.get(var32)).lerp((Vec3)var28.get(Math.min(var32 + 1, var28.size() - 1)), var31 - var32);
                           TargetLightingRenderer.draw((float)var33.x, (float)var33.y, (float)var33.z, TEXT_533 * var26.value14, applyAlpha(var3, var35));
                        }

                        renderTrail(var12, var14, var28, var27, var26.value14 * TEXT_534, applyAlpha(var34, var35 * (TEXT_535 + var21 * TEXT_536)), var17.value19, 0.0F);
                        renderTrail(
                           var13,
                           var14,
                           var28,
                           var27,
                           var26.value14 * TEXT_537,
                           applyAlpha(var11, Math.min(1.0F, var35 * (1.0F + var21))),
                           var17.value19 + TEXT_538,
                           0.0F
                        );
                        renderTrail(
                           var12,
                           var14,
                           var28,
                           var27,
                           var26.value14 * TEXT_539,
                           applyAlpha(-1, Math.min(1.0F, var35 * (TEXT_540 + var21 * TEXT_541))),
                           var17.value19 + TEXT_542,
                           0.0F
                        );
                     }
                  }
               }
            }
         }

         renderTargetPass(var12, var13, pipeline18, var3);
      }
   }

   private static void renderRipple(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      float var5 = easeOutCubic(var4);
      float var6 = var2.getBbHeight();
      float var7 = Mth.lerp(var5, TEXT_784, 1.0F);
      float var8 = Math.max(TEXT_785, var2.getBbWidth() * TEXT_786 + TEXT_787) * var7;
      double var9 = value23 * TEXT_788 + var2.getId() * TEXT_789;
      double var11 = Math.toRadians(TEXT_790);
      Vec3 var13 = new Vec3(Math.sin(var11) * Math.cos(var9), Math.cos(var11), Math.sin(var11) * Math.sin(var9));
      Vec3[] var14 = computeBasis(var13);
      Vec3 var15 = var1.add(0.0, var6 * TEXT_791, 0.0);
      Matrix4f var16 = var0.getPoseStack().last().pose();
      BufferBuilder var17 = getQuadBuffer();
      addBillboardQuad(var17, var16, var15, var14[0], var14[1], var8 * TEXT_792, applyAlpha(var3, var5 * TEXT_793));
      addBillboardQuad(var17, var16, var15, var14[0], var14[1], var8 * TEXT_794, applyAlpha(lerpColorToWhite(var3, TEXT_795), var5 * TEXT_796));
      drawMeshOverlay(var17, pipeline12);
      BufferBuilder var18 = getQuadBuffer();
      double var19 = value23 * TEXT_797;

      for (int var21 = 0; var21 < 13; var21++) {
         float var22 = 1.0F - var21 / TEXT_798;
         double var23 = var19 - var21 * TEXT_799;
         Vec3 var25 = var15.add(var14[0].scale(Math.cos(var23) * var8)).add(var14[1].scale(Math.sin(var23) * var8));
         float var26 = var5 * var22 * var22 * TEXT_800;
         float var27 = TEXT_801 + var22 * TEXT_802;
         renderBillboard(var18, var16, var25.x, var25.y, var25.z, var27, applyAlpha(lerpColorToWhite(var3, TEXT_803), var26));
      }

      renderTextured(var18, identifier5, true);
   }

   private static int hash(int var0) {
      int var1 = var0 * TEXT_455 + TEXT_456;
      var1 = (var1 ^ var1 >> 13) * TEXT_457;
      return var1 & 0xFF;
   }

   public static void setFlags(boolean var0, boolean var1) {
      enabled7 = var0;
      enabled8 = var1;
   }

   private static int brightenColor(int var0) {
      float var1 = ColorHelper.getAlpha(var0) / TEXT_1099;
      float var2 = ColorHelper.getRed(var0) * var1;
      float var3 = ColorHelper.getGreen(var0) * var1;
      float var4 = ColorHelper.getBlue(var0) * var1;
      float var5 = Math.max(var2, Math.max(var3, var4)) * TEXT_1100;
      if (var5 <= 0.0F) {
         return 0;
      }

      int var6 = Mth.clamp(Math.round(var5), 1, 255);
      float var7 = TEXT_1101 / (var6 * 2.0F);
      return ColorHelper.packArgb(
         Mth.clamp(Math.round(var2 * var7), 0, 255), Mth.clamp(Math.round(var3 * var7), 0, 255), Mth.clamp(Math.round(var4 * var7), 0, 255), var6
      );
   }

   public static void configure(
      float var0, String var1, int var2, boolean var3, String var4, String var5, boolean var6, String var7, boolean var8, boolean var9, String var10
   ) {
      value27 = Mth.clamp(var0, TEXT_30, TEXT_31);
      text2 = var1 != null && !var1.isEmpty() ? var1 : TYPE_1;
      text3 = var10 != null && !var10.isEmpty() ? var10 : TYPE_12;
      count11 = Mth.clamp(var2, 2, 4);
      enabled2 = var3;
      text4 = var4 != null && !var4.isEmpty() ? var4 : TYPE_13;
      text5 = var5 != null && !var5.isEmpty() ? var5 : TYPE_14;
      enabled3 = var6;
      text6 = var7 != null && !var7.isEmpty() ? var7 : TYPE_2;
      enabled4 = var8;
      enabled5 = var9;
   }

   private static int fadeColor(float var0, int var1, int var2) {
      float var3 = Mth.clamp((TEXT_712 - var0) / TEXT_713, 0.0F, 1.0F);
      int var4 = ColorHelper.mixColors(var2, -1, TEXT_714);
      int var5 = ColorHelper.mixColors(var4, var2, var3);
      float var6 = (hashNoise(var1) - TEXT_715) * TEXT_716;
      return ColorHelper.mixColors(var5, var6 >= 0.0F ? -1 : var2, Math.abs(var6));
   }

   private static void drawMeshWithPipeline(BufferBuilder var0, RenderPipeline var1) {
      MeshData var2 = var0.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
            GpuBuffer var7 = var6.getBuffer(var5);
            IndexType var8 = var6.type();
            var3 = RenderSystem.getDevice().createBuffer(() -> TARGETESPTRIANGLELINES2, 32, var2.vertexBuffer());
            RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
            CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var11 = var10.createRenderPass(
               () -> TARGETESPTRIANGLELINES, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var11);
               var11.setPipeline(var1);
               var11.setVertexBuffer(0, var3.slice());
               var11.setIndexBuffer(var7, var8);
               var11.drawIndexed(var5, 1, 0, 0, 0);
            } catch (Throwable var19) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (var11 != null) {
               var11.close();
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private static float sampleNoise(float var0, float var1) {
      int var2 = (int)Math.floor(var0) & 0xFF;
      int var3 = (int)Math.floor(var1) & 0xFF;
      float var4 = var0 - (float)Math.floor(var0);
      float var5 = var1 - (float)Math.floor(var1);
      float var6 = easeInOutQuint(var4);
      float var7 = easeInOutQuint(var5);
      int var8 = hash(var2) + var3;
      int var9 = hash(var2) + var3 + 1;
      int var10 = hash(var2 + 1) + var3;
      int var11 = hash(var2 + 1) + var3 + 1;
      float var12 = Mth.lerp(var6, computeOffset(hash(var8), var4, var5), computeOffset(hash(var10), var4 - 1.0F, var5));
      float var13 = Mth.lerp(var6, computeOffset(hash(var9), var4, var5 - 1.0F), computeOffset(hash(var11), var4 - 1.0F, var5 - 1.0F));
      return Mth.clamp(Mth.lerp(var7, var12, var13) * TEXT_453 + TEXT_454, 0.0F, 1.0F);
   }

   public static void render(WorldRenderEvent var0) {
      if (entity != null && value22 > TEXT_32) {
         renderEffect(var0, null, text, count8, count9);
      }
   }

   private static void rebuildPoints(LivingEntity var0) {
      float var1 = var0.getBbWidth() * TEXT_985;
      float var2 = var0.getBbHeight();
      if (count6 != var0.getId() || value24 != var1 || value25 != var2) {
         count6 = var0.getId();
         value24 = var1;
         value25 = var2;
         vectorList.clear();
         Random var3 = new Random(var0.getId() * TEXT_986);
         int var4 = (int)(var1 + var2 * TEXT_987);

         for (int var5 = 0; var5 < var4; var5++) {
            Vector3f var6 = null;
            float var7 = TEXT_988;

            for (int var8 = 0; var8 < 15; var8++) {
               float var9 = var3.nextFloat() * TEXT_989;
               float var10 = var3.nextFloat() * var2;
               float var11 = (float)Math.toRadians(var9);
               float var12 = (float)Math.sin(var11) * var1;
               float var13 = (float)Math.cos(var11) * var1;
               if (vectorList.isEmpty()) {
                  var6 = new Vector3f(var12, var10, var13);
                  break;
               }

               float var14 = value43;

               for (Vector3f var16 : vectorList) {
                  float var17 = var16.x - var12;
                  float var18 = var16.y - var10;
                  float var19 = var16.z - var13;
                  var14 = Math.min(var14, var17 * var17 + var18 * var18 + var19 * var19);
               }

               if (var14 > var7) {
                  var7 = var14;
                  var6 = new Vector3f(var12, var10, var13);
               }
            }

            if (var6 != null) {
               vectorList.add(var6);
            }
         }
      }
   }

   private static Vec3 randomTangent(Vec3 var0) {
      Vec3 var1 = var0.normalize();
      Vec3 var2 = Math.abs(var1.y) < TEXT_513 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var3 = var1.cross(var2).normalize();
      Vec3 var4 = var1.cross(var3).normalize();
      double var5 = random.nextDouble() * amount51 * TEXT_514;
      return var3.scale(Math.cos(var5)).add(var4.scale(Math.sin(var5)));
   }

   private static void drawMeshToTarget(BufferBuilder var0, RenderPipeline var1, RenderTarget var2, boolean var3) {
      MeshData var4 = var0.build();
      if (var4 != null) {
         GpuBuffer var5 = null;

         try {
            DrawState var6 = var4.drawState();
            int var7 = var6.indexCount();
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
            GpuBuffer var9 = var8.getBuffer(var7);
            IndexType var10 = var8.type();
            var5 = RenderSystem.getDevice().createBuffer(() -> TARGETESPMASKVERTICES, 32, var4.vertexBuffer());
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> TARGETESPMASK,
               var2.getColorTextureView(),
               var3 ? Optional.of(new Vector4f(0.0F)) : Optional.empty(),
               var2.getDepthTextureView(),
               OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var1);
               var12.setVertexBuffer(0, var5.slice());
               var12.setIndexBuffer(var9, var10);
               var12.drawIndexed(var7, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var5 != null) {
               var5.close();
            }

            var4.close();
         }
      }
   }

   private static void addColoredVertex(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, Vector4f var7) {
      var0.addVertex(var1, var2, var3, var4).setUv(var5, var6).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private static double predictMotion(double var0, double var2, float var4, int var5, int var6, int var7) {
      double var8 = TEXT_229 + (var5 > 0 ? TEXT_230 : 0.0) + (var7 > 0 ? TEXT_231 : 0.0);
      double var10 = TEXT_232 + (var6 > 0 ? TEXT_233 : 0.0);
      double var12 = var0 + var10 * var4 - var8 * var4 * var4;
      if (var12 >= var2) {
         return var12;
      }

      double var14 = Mth.clamp(Math.sqrt(Math.max(0.0, (var0 - var2) / var8)), 0.0, TEXT_234);
      double var16 = Mth.clamp((var4 - var14) / Math.max(TEXT_235, 1.0 - var14), 0.0, 1.0);
      double var18 = TEXT_236 + (var5 * var7 > 0 ? TEXT_237 : 0.0);
      double var20 = Math.abs(Math.sin(var16 * amount20 * TEXT_238)) * var18 * (1.0 - var16) * (1.0 - var16);
      return var2 + var20;
   }

   private static List<Vec3> smoothPath(List<Vec3> var0, int var1) {
      if (var0.size() >= 3 && var1 > 1) {
         ArrayList var2 = new ArrayList((var0.size() - 1) * var1 + 1);

         for (int var3 = 0; var3 < var0.size() - 1; var3++) {
            Vec3 var4 = (Vec3)var0.get(Math.max(0, var3 - 1));
            Vec3 var5 = (Vec3)var0.get(var3);
            Vec3 var6 = (Vec3)var0.get(var3 + 1);
            Vec3 var7 = (Vec3)var0.get(Math.min(var0.size() - 1, var3 + 2));

            for (int var8 = 0; var8 < var1; var8++) {
               double var9 = (double)var8 / var1;
               var2.add(computeBezier(var4, var5, var6, var7, var9));
            }
         }

         var2.add((Vec3)var0.get(var0.size() - 1));
         return var2;
      } else {
         return new ArrayList<>(var0);
      }
   }

   private static void renderAuraParticles(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      rebuildPoints(var2);
      float var7 = (float)(var5 % TEXT_957) / TEXT_958;
      float var8 = (float)var5 * TEXT_959;
      float var9 = var2.getBbWidth() * TEXT_960;
      float var10 = var2.getBbHeight();
      float var11 = TEXT_961 - TEXT_962 * var4;
      float var12 = (float)Math.sin(Math.toRadians(var7));
      float var13 = (float)Math.cos(Math.toRadians(var7));
      int var14 = applyAlpha(var3, var4);
      PoseStack var15 = var0.getPoseStack();
      BufferBuilder var16 = getQuadBuffer();

      for (int var17 = 0; var17 < vectorList.size(); var17++) {
         Vector3f var18 = vectorList.get(var17);
         float var19 = var18.x * var13 - var18.z * var12;
         float var20 = var18.x * var12 + var18.z * var13;
         float var21 = var19 * var11;
         float var22 = var20 * var11;
         float var23 = var18.y + (float)(TEXT_963 * Math.sin(var8 * 2.0F + var17 * 1337));
         var15.pushPose();
         var15.translate(var1.x, var1.y, var1.z);
         renderSpark(var16, var15, var21, var23, var22, TEXT_964, var14, var10, var7 + var17 * TEXT_965);
         var15.popPose();
         renderBillboard(var16, var15, var1.x + var21, var1.y + var23, var1.z + var22, TEXT_966, applyAlpha(var3, var4 * TEXT_967));
         renderBillboard(var16, var15, var1.x + var21, var1.y + var23, var1.z + var22, TEXT_968, applyAlpha(var3, var4 * TEXT_969));
      }

      drawMesh(var16, identifier5, true, getPipeline3());
   }

   private static float easeOutCubic(float var0) {
      float var1 = 1.0F - Mth.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1;
   }

   private static void renderBeam(
      BufferBuilder var0, PoseStack var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, int var9, float var10, boolean var11
   ) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      float var12 = var10 * TEXT_999;
      float var13 = -var2;
      float var14 = var12 - var3;
      float var15 = -var4;
      float var16 = var13 * var13 + var14 * var14 + var15 * var15;
      if (var16 > value44) {
         float var17 = 1.0F / (float)Math.sqrt(var16);
         float var18 = Mth.clamp(var14 * var17, TEXT_1000, 1.0F);
         float var19 = (float)Math.toDegrees(Math.atan2(var13, var15));
         float var20 = -((float)Math.toDegrees(Math.asin(var18)));
         var1.mulPose(Axis.YP.rotationDegrees(var19));
         var1.mulPose(Axis.XP.rotationDegrees(var20));
      }

      var1.mulPose(Axis.ZP.rotationDegrees(var8));
      var1.scale(var5 * TEXT_1001, var5 * TEXT_1002, var5 * TEXT_1003);
      Matrix4f var29 = var1.last().pose();
      float var30 = TEXT_1004 + pseudoRandom(var9, TEXT_1005) * TEXT_1006;
      float var31 = TEXT_1007 * var30;
      float var32 = TEXT_1008 * (TEXT_1009 + pseudoRandom(var9, TEXT_1010) * TEXT_1011);
      float var21 = TEXT_1012 * (TEXT_1013 + pseudoRandom(var9, TEXT_1014) * TEXT_1015);
      float var22 = (pseudoRandom(var9, TEXT_1016) - TEXT_1017) * TEXT_1018;
      float var23 = (pseudoRandom(var9, TEXT_1019) - TEXT_1020) * TEXT_1021;
      int var24 = ColorHelper.getAlpha(var6);
      int var25 = ColorHelper.packArgb(
         ColorHelper.getRed(var7), ColorHelper.getGreen(var7), ColorHelper.getBlue(var7), var24
      );
      int var26 = var11 ? lerpColorToWhite(var6, TEXT_1022) : var6;
      int var27 = var11 ? lerpColorToWhite(var25, TEXT_1023) : var25;
      int var28 = var11 ? lerpColorToWhite(var6, TEXT_1024) : var6;
      drawSegments(var0, var29, var22, var23, var32, -var31, 0.0F, 0.0F, 0.0F, var31, 0.0F, var26, var28, var28);
      drawSegments(var0, var29, var22, var23, var32, 0.0F, var31, 0.0F, var31, 0.0F, 0.0F, var26, var28, var28);
      drawSegments(var0, var29, var22, var23, var32, var31, 0.0F, 0.0F, 0.0F, -var31, 0.0F, var26, var28, var28);
      drawSegments(var0, var29, var22, var23, var32, 0.0F, -var31, 0.0F, -var31, 0.0F, 0.0F, var26, var28, var28);
      drawSegments(var0, var29, -var22 * TEXT_1025, -var23 * TEXT_1026, -var21, 0.0F, var31, 0.0F, -var31, 0.0F, 0.0F, var27, var28, var28);
      drawSegments(var0, var29, -var22 * TEXT_1027, -var23 * TEXT_1028, -var21, var31, 0.0F, 0.0F, 0.0F, var31, 0.0F, var27, var28, var28);
      drawSegments(var0, var29, -var22 * TEXT_1029, -var23 * TEXT_1030, -var21, 0.0F, -var31, 0.0F, var31, 0.0F, 0.0F, var27, var28, var28);
      drawSegments(var0, var29, -var22 * TEXT_1031, -var23 * TEXT_1032, -var21, -var31, 0.0F, 0.0F, 0.0F, -var31, 0.0F, var27, var28, var28);
      var1.popPose();
   }

   private static void drawBillboard(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8, int var9) {
      Vec3 var10 = var5.subtract(var4).normalize();
      Vec3 var11 = Math.abs(var10.y) < TEXT_239 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var12 = var10.cross(var11).normalize().scale(var6);
      Vec3 var13 = var10.cross(var12).normalize().scale(var6);

      for (int var14 = 0; var14 < var8; var14++) {
         double var15 = amount21 * var14 / var8;
         double var17 = amount22 * (var14 + 1) / var8;
         Vec3 var19 = var12.scale(Math.cos(var15)).add(var13.scale(Math.sin(var15)));
         Vec3 var20 = var12.scale(Math.cos(var17)).add(var13.scale(Math.sin(var17)));
         drawQuad(
            var0,
            var1,
            combinePositions(var4.add(var19), var2, var3),
            combinePositions(var4.add(var20), var2, var3),
            combinePositions(var5.add(var20), var2, var3),
            combinePositions(var5.add(var19), var2, var3),
            var9
         );
      }
   }

   public static boolean getEnabled9() {
      return enabled9;
   }

   private static void renderOutline(BufferBuilder var0, BufferBuilder var1) {
      renderTargetPass(var0, var1, pipeline18, -1);
   }

   private static void renderTextured(BufferBuilder var0, Identifier var1, boolean var2) {
      drawMesh(var0, var1, var2, pipeline);
   }

   private static void renderSpiral(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      var1 = var1.subtract(mc.gameRenderer.mainCamera().position());
      float var7 = (float)Math.sin(value23 * TEXT_671) * TEXT_672;
      float var8 = 1.0F + TEXT_673 * (float)Math.sin(value23 * 2.0F);
      float var9 = (TEXT_674 + var2.getBbWidth() * TEXT_675) * var4 * easeOutBack(value22) * var8;
      if (!(var9 <= TEXT_676)) {
         double var10 = var1.x;
         double var12 = var1.y + var2.getBbHeight() + TEXT_677 + var7;
         double var14 = var1.z;
         float var16 = -mc.gameRenderer.mainCamera().yRot();
         PoseStack var17 = var0.getPoseStack();
         BufferBuilder var18 = getQuadBuffer();
         var17.pushPose();
         var17.translate(var10, var12, var14);
         var17.mulPose(Axis.YP.rotationDegrees(var16));
         int var19 = applyAlpha(ColorHelper.mixColors(var3, -1, TEXT_678), TEXT_679 * var4);
         renderTargetGlow(var18, var17.last().pose(), var9 * TEXT_680, var19);
         var17.popPose();
         renderTextured(var18, identifier8, true);
         var17.pushPose();
         var17.translate(var10, var12, var14);
         var17.mulPose(Axis.YP.rotationDegrees(var16));
         var17.scale(var9, var9, var9);
         render(var17, var3, var4, var5);
         var17.popPose();
      }
   }

   private static void renderParticle(
      BufferBuilder var0,
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      float var8,
      boolean var9,
      int var10,
      boolean var11
   ) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      var1.mulPose(Axis.XP.rotationDegrees(var8 * TEXT_1033 + TEXT_1034));
      var1.mulPose(Axis.YP.rotationDegrees(var8 * TEXT_1035 + TEXT_1036));
      var1.mulPose(Axis.ZP.rotationDegrees(var8 + TEXT_1037));
      var1.scale(var5 * TEXT_1038, var5 * TEXT_1039, var5 * TEXT_1040);
      Matrix4f var12 = var1.last().pose();
      float var13 = TEXT_1041 * (TEXT_1042 + pseudoRandom(var10, TEXT_1043) * TEXT_1044);
      float var14 = TEXT_1045 * (TEXT_1046 + pseudoRandom(var10, TEXT_1047) * TEXT_1048);
      float var15 = TEXT_1049 * (TEXT_1050 + pseudoRandom(var10, TEXT_1051) * TEXT_1052);
      float var16 = (pseudoRandom(var10, TEXT_1053) - TEXT_1054) * TEXT_1055;
      float var17 = (pseudoRandom(var10, TEXT_1056) - TEXT_1057) * TEXT_1058;
      int var18 = var9 ? lerpColorToWhite(var6, TEXT_1059) : var6;
      int var19 = var6;
      int var20 = var9
         ? ColorHelper.packArgb(
            ColorHelper.getRed(var7), ColorHelper.getGreen(var7), ColorHelper.getBlue(var7), ColorHelper.getAlpha(var6)
         )
         : var6;
      int var21 = var11 ? var20 : var18;
      int var22 = var11 ? var18 : var20;
      drawSegments(var0, var12, var16, var17, var14, -var13, 0.0F, 0.0F, 0.0F, var13, 0.0F, var21, var19, var19);
      drawSegments(var0, var12, var16, var17, var14, 0.0F, var13, 0.0F, var13, 0.0F, 0.0F, var21, var19, var19);
      drawSegments(var0, var12, var16, var17, var14, var13, 0.0F, 0.0F, 0.0F, -var13, 0.0F, var21, var19, var19);
      drawSegments(var0, var12, var16, var17, var14, 0.0F, -var13, 0.0F, -var13, 0.0F, 0.0F, var21, var19, var19);
      drawSegments(var0, var12, -var16 * TEXT_1060, -var17 * TEXT_1061, -var15, 0.0F, var13, 0.0F, -var13, 0.0F, 0.0F, var22, var19, var19);
      drawSegments(var0, var12, -var16 * TEXT_1062, -var17 * TEXT_1063, -var15, var13, 0.0F, 0.0F, 0.0F, var13, 0.0F, var22, var19, var19);
      drawSegments(var0, var12, -var16 * TEXT_1064, -var17 * TEXT_1065, -var15, 0.0F, -var13, 0.0F, var13, 0.0F, 0.0F, var22, var19, var19);
      drawSegments(var0, var12, -var16 * TEXT_1066, -var17 * TEXT_1067, -var15, -var13, 0.0F, 0.0F, 0.0F, -var13, 0.0F, var22, var19, var19);
      var1.popPose();
   }

   private static void drawQuad(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6) {
      renderColoredQuad(var0, var1, (float)var2.x, (float)var2.y, (float)var2.z, 0.0F, 0.0F, var6);
      renderColoredQuad(var0, var1, (float)var3.x, (float)var3.y, (float)var3.z, 1.0F, 0.0F, var6);
      renderColoredQuad(var0, var1, (float)var4.x, (float)var4.y, (float)var4.z, 1.0F, 1.0F, var6);
      renderColoredQuad(var0, var1, (float)var5.x, (float)var5.y, (float)var5.z, 0.0F, 1.0F, var6);
   }

   private static void drawDots(BufferBuilder var0, PoseStack var1, float var2, int var3) {
      var1.pushPose();
      var1.scale(var2, var2, var2);
      Matrix4f var4 = var1.last().pose();

      for (int var5 = 0; var5 < counts.length; var5++) {
         int var6 = ColorHelper.packArgb(
            Math.round(ColorHelper.getRed(var3) * values2[var5]),
            Math.round(ColorHelper.getGreen(var3) * values2[var5]),
            Math.round(ColorHelper.getBlue(var3) * values2[var5]),
            ColorHelper.getAlpha(var3)
         );
         float[] var7 = values[counts[var5][0]];
         float[] var8 = values[counts[var5][1]];
         float[] var9 = values[counts[var5][2]];
         Vector4f var10 = ColorHelper.toVector4f(var6);
         addColoredVertex(var0, var4, var7[0], var7[1], var7[2], TEXT_1077, TEXT_1078, var10);
         addColoredVertex(var0, var4, var8[0], var8[1], var8[2], TEXT_1079, TEXT_1080, var10);
         addColoredVertex(var0, var4, var9[0], var9[1], var9[2], TEXT_1081, TEXT_1082, var10);
      }

      var1.popPose();
   }

   private static float pseudoRandom(int var0, float var1) {
      float var2 = (float)Math.sin(var0 * TEXT_1068 + var1) * TEXT_1069;
      return var2 - (float)Math.floor(var2);
   }

   private static void renderGlow(PoseStack var0, BufferBuilder var1, double var2, double var4, double var6, float var8, float var9, int var10) {
      var0.pushPose();
      var0.translate(var2, var4, var6);
      var0.mulPose(mc.gameRenderer.mainCamera().rotation());
      Matrix4f var11 = var0.last().pose();
      renderTargetGlow(var1, var11, var8 * TEXT_337, applyAlpha(var10, var9 * TEXT_338));
      renderTargetGlow(var1, var11, var8, applyAlpha(var10, var9));
      var0.popPose();
   }

   private static void subdivideSegments(Vec3[] var0, int var1, int var2, double var3, int var5, Random var6) {
      if (var2 - var1 >= 2 && !(var3 < TEXT_419) && var5 <= 3) {
         int var7 = (var1 + var2) / 2;
         Vec3 var8 = var0[var1];
         Vec3 var9 = var0[var2];
         Vec3 var10 = var9.subtract(var8);
         if (!(var10.lengthSqr() < amount34)) {
            var10 = var10.normalize();
            Vec3 var11 = var10.cross(Math.abs(var10.y) < TEXT_420 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0));
            if (var11.lengthSqr() < amount35) {
               var11 = new Vec3(0.0, 0.0, 1.0);
            }

            var11 = var11.normalize();
            Vec3 var12 = var10.cross(var11).normalize();
            double var13 = (var6.nextDouble() - TEXT_421) * TEXT_422 * var3;
            double var15 = (var6.nextDouble() - TEXT_423) * TEXT_424 * var3 * TEXT_425;
            var0[var7] = var8.lerp(var9, TEXT_426).add(var11.scale(var13)).add(var12.scale(var15));
            subdivideSegments(var0, var1, var7, var3 * TEXT_427, var5 + 1, var6);
            subdivideSegments(var0, var7, var2, var3 * TEXT_428, var5 + 1, var6);
         }
      }
   }

   private static void renderParticles(double var0, double var2, double var4, long var6, float var8) {
      long var9 = System.currentTimeMillis();
      if (var9 - time18 >= TEXT_312) {
         time18 = var9;
         double var11 = TEXT_313 * var6 / TEXT_314;
         spawnSpark(var0, var2, var4, var11, 1.0, 1.0, TEXT_315, TEXT_316, var8);
         spawnSpark(var0, var2, var4, var11, TEXT_317, 1.0, TEXT_318, TEXT_319, var8);
         spawnSpark(var0, var2, var4, var11, TEXT_320, TEXT_321, 1.0, TEXT_322, var8);
      }
   }

   private static BufferBuilder getQuadBuffer() {
      return BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   private static void renderBillboard(BufferBuilder var0, PoseStack var1, double var2, double var4, double var6, float var8, int var9) {
      var1.pushPose();
      var1.translate(var2, var4, var6);
      var1.mulPose(mc.gameRenderer.mainCamera().rotation());
      renderTargetGlow(var0, var1.last().pose(), var8, var9);
      var1.popPose();
   }

   private static void addBillboardQuad(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      Vector4f var7 = ColorHelper.toVector4f(var6);
      float var8 = var5 * TEXT_997;
      Vec3 var9 = var2.subtract(var3.scale(var8)).subtract(var4.scale(var8));
      Vec3 var10 = var2.subtract(var3.scale(var8)).add(var4.scale(var8));
      Vec3 var11 = var2.add(var3.scale(var8)).add(var4.scale(var8));
      Vec3 var12 = var2.add(var3.scale(var8)).subtract(var4.scale(var8));
      addColoredVertex(var0, var1, (float)var9.x, (float)var9.y, (float)var9.z, 0.0F, 0.0F, var7);
      addColoredVertex(var0, var1, (float)var10.x, (float)var10.y, (float)var10.z, 0.0F, 1.0F, var7);
      addColoredVertex(var0, var1, (float)var11.x, (float)var11.y, (float)var11.z, 1.0F, 1.0F, var7);
      addColoredVertex(var0, var1, (float)var12.x, (float)var12.y, (float)var12.z, 1.0F, 0.0F, var7);
   }

   private static Vec3[] buildBasis(Vec3 var0) {
      Vec3 var1 = new Vec3(0.0, 1.0, 0.0).subtract(var0.scale(var0.y));
      if (var1.lengthSqr() < amount70) {
         return computeBasis(var0);
      }

      Vec3 var2 = var1.normalize();
      Vec3 var3 = var2.cross(var0).normalize();
      return new Vec3[]{var3, var2};
   }

   private static void updatePhase(LivingEntity var0) {
      if (count13 != var0.getId()) {
         count13 = var0.getId();
         value32 = var0.getId() % 1000 * TEXT_663;
      }
   }

   private static void renderAura(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, boolean var6, float var7) {
      Matrix4f var8 = var0.getPoseStack().last().pose();
      Vec3 var9 = mc.gameRenderer.mainCamera().position();
      boolean var10 = var6 && var2.hurtTime > 7;
      if (var10 && !enabled10) {
         amount11 = amount9;
         amount12 = amount10;
         amount13 = amount11;
         amount14 = amount12;
         switch (random.nextInt(4)) {
            case 0:
               amount14 = amount14 + amount16;
               break;
            case 1:
               amount14 = amount14 - amount17;
               break;
            case 2:
               amount13 = amount13 + amount18;
               break;
            default:
               amount13 = amount13 - amount19;
         }

         value35 = 0.0F;
         enabled11 = true;
         enabled10 = true;
      } else if (!var10) {
         enabled10 = false;
      }

      if (!var6 && enabled11) {
         float var11 = smoothstep(value35);
         amount9 = Mth.lerp(var11, amount11, amount13);
         amount10 = Mth.lerp(var11, amount12, amount14);
         enabled11 = false;
      }

      if (enabled11) {
         value35 = Math.min(1.0F, value35 + var5 / TEXT_207);
         if (value35 >= 1.0F) {
            amount9 = amount13;
            amount10 = amount14;
            enabled11 = false;
         }
      }

      float var39 = smoothstep(value35);
      float var12 = 0.0F;
      var12 = smoothstep(var12);
      float var13 = var6 ? Mth.clamp(var4, 0.0F, 1.0F) : 1.0F;
      float var14 = var6 ? Math.min(TEXT_208, easeOutBack(smoothstep(var13))) : 1.0F;
      float var15 = var6 ? 0.0F : Mth.clamp(1.0F - var4, 0.0F, 1.0F);
      double var16 = 1.0;
      double var18 = TEXT_209 + var14 * TEXT_210;
      double var20 = TEXT_211 * var16 * var18;
      double var22 = TEXT_212 * var16 * var18;
      double var24 = TEXT_213 * var16 * (TEXT_214 + var14 * TEXT_215);
      double var26 = enabled11 ? Mth.lerp(var39, amount11, amount13) : amount9;
      double var28 = enabled11 ? Mth.lerp(var39, amount12, amount14) : amount10;
      Vec3 var30 = var1.add(0.0, var2.getBbHeight() * TEXT_216, 0.0);
      double var31 = -var2.getBbHeight() * TEXT_217 + var24;
      int var33 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var34 = enabled2 ? ColorHelper.lerpColor(var33, TEXT_218, var7) : var33;
      float var35 = var6 ? 1.0F : 1.0F - smoothstep(Mth.clamp((var15 - TEXT_219) / TEXT_220, 0.0F, 1.0F));
      int var36 = applyAlpha(var34, var35);
      RenderTarget var37 = mc.gameRenderer.mainRenderTarget();
      ensureTarget(var37.width, var37.height);
      BufferBuilder var38 = getQuadBuffer();
      renderCube(var38, var8, var30, var9, var26, var28, var20, var22, var24, var31, var15, var36);
      drawMeshToTarget(var38, pipeline14, textureTarget2, true);
      if (enabled6) {
         GlowDistortionRenderer.renderer.render(textureTarget2, value33);
      }

      count14 = var34;
      value34 = 1.0F + var12 * TEXT_221;
      enabled9 = true;
   }

   private static float getParticleAlpha(AuraEffectsRenderer.AuraParticleSpawn var0, long var1, float var3) {
      float var4 = (float)(var1 - var0.time5) / (float)var0.time6;
      if (!(var4 < 0.0F) && !(var4 > 1.0F)) {
         float var5 = easeOutCubic(Mth.clamp(var4 / TEXT_398, 0.0F, 1.0F));
         float var6 = 1.0F - smoothstep(Mth.clamp((var4 - TEXT_399) / TEXT_400, 0.0F, 1.0F));
         float var7 = TEXT_401 + TEXT_402 * pseudoRandom2((int)((var1 - var0.time5) / TEXT_403) + 1, var0.value13);
         return var3 * var5 * var6 * var7;
      } else {
         return 0.0F;
      }
   }

   private static void buildPath(AuraEffectsRenderer.AuraParticleSpawn var0, Vec3 var1, float var2, float var3, int var4, List<Vec3> var5) {
      var5.clear();
      byte var6 = 12;
      Vec3[] var7 = new Vec3[var6];
      float var8 = var0.value12 + var4 * TEXT_404;
      float var9 = Math.max(var0.value6, 1.0F);

      for (int var10 = 0; var10 < var6; var10++) {
         float var11 = (float)var10 / (var6 - 1);
         float var12 = (pseudoRandom2(var10 + 3 + var4 * 11, var8) - TEXT_405) * TEXT_406;
         float var13 = (pseudoRandom2(var10 + 71 + var4 * 5, var8) - TEXT_407) * TEXT_408;
         float var14 = (pseudoRandom2(var10 + 19 + var4, var8) - TEXT_409) * TEXT_410;
         double var15 = var0.amount4 + var0.count2 * var9 * amount32 * TEXT_411 * var11 + var12;
         double var17 = var3 * var0.value9 * (1.0F + var13);
         var17 = Mth.clamp((float)var17, var3 * TEXT_412, var3 * TEXT_413);
         double var19 = var2 * Mth.lerp(var11, var0.value8, var0.value7) + var2 * var14;
         var7[var10] = var1.add(Math.cos(var15) * var17, var19, Math.sin(var15) * var17);
      }

      subdivideSegments(var7, 0, var6 - 1, var3 * TEXT_414, 0, new Random(Float.floatToIntBits(var8) * TEXT_415 + var4 * TEXT_416));

      for (int var21 = 0; var21 < var6; var21++) {
         Vec3 var23 = var7[var21].subtract(var1);
         double var25 = Math.sqrt(var23.x * var23.x + var23.z * var23.z);
         if (var25 > amount33) {
            double var28 = var3 * var0.value9;
            double var16 = var28 / var25;
            double var18 = TEXT_417;
            var7[var21] = var1.add(var23.x * (1.0 - var18 + var18 * var16), var23.y, var23.z * (1.0 - var18 + var18 * var16));
         }
      }

      for (int var22 = 0; var22 < 28; var22++) {
         float var24 = var22 / TEXT_418;
         float var26 = var24 * (var6 - 1);
         int var27 = Math.min(var6 - 2, (int)var26);
         float var29 = var26 - var27;
         var5.add(var7[var27].lerp(var7[var27 + 1], var29));
      }
   }

   private static Vec3 computeBezier(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4) {
      double var6 = var4 * var4;
      double var8 = var6 * var4;
      return new Vec3(
         TEXT_607
            * (
               TEXT_608 * var1.x
                  + (-var0.x + var2.x) * var4
                  + (TEXT_609 * var0.x - TEXT_610 * var1.x + TEXT_611 * var2.x - var3.x) * var6
                  + (-var0.x + TEXT_612 * var1.x - TEXT_613 * var2.x + var3.x) * var8
            ),
         TEXT_614
            * (
               TEXT_615 * var1.y
                  + (-var0.y + var2.y) * var4
                  + (TEXT_616 * var0.y - TEXT_617 * var1.y + TEXT_618 * var2.y - var3.y) * var6
                  + (-var0.y + TEXT_619 * var1.y - TEXT_620 * var2.y + var3.y) * var8
            ),
         TEXT_621
            * (
               TEXT_622 * var1.z
                  + (-var0.z + var2.z) * var4
                  + (TEXT_623 * var0.z - TEXT_624 * var1.z + TEXT_625 * var2.z - var3.z) * var6
                  + (-var0.z + TEXT_626 * var1.z - TEXT_627 * var2.z + var3.z) * var8
            )
      );
   }

   private static void ensureTarget(int var0, int var1) {
      if (textureTarget2 == null) {
         textureTarget2 = new TextureTarget(TARGET_ESP_CUBE, var0, var1, false, GpuFormat.RGBA8_UNORM);
      } else if (textureTarget2.width != var0 || textureTarget2.height != var1) {
         textureTarget2.resize(var0, var1);
      }
   }

   private static final class AuraSpark {
      public final Vec3 position;
      public final long time;
      public final float value;
      public final float value2;

      public AuraSpark(Vec3 var1, long var2, float var4, float var5) {
         this.position = var1;
         this.time = var2;
         this.value = var4;
         this.value2 = var5;
      }
   }

   private record AuraParticle(float x, float y, float z, float size, float spin) {
   }

   private static final class AuraParticlePoint {
      public final double amount;
      public final double amount2;
      public final double amount3;
      public final long time2;
      public final int count;
      public float value3;
      public float value4;
      public float value5 = 1.0F;
      public long time3;
      public long time4;
      public static final long TEXT_1 = 100L;
      public static final long TEXT_2 = 200L;
      public static final long TEXT_3 = 50L;

      public void updateAnimation(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.time3) / (float)this.time4, 0.0F, 1.0F);
         this.value3 = Mth.lerp(var3, this.value4, this.value5);
         this.value4 = this.value3;
         this.value5 = var1 - this.time2 < TEXT_2 ? 1.0F : 0.0F;
         this.time3 = var1;
         this.time4 = TEXT_3;
      }

      public AuraParticlePoint(double var1, double var3, double var5, long var7, int var9) {
         this.time4 = TEXT_1;
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.time2 = var7;
         this.count = var9;
         this.time3 = var7;
      }
   }

   private static final class AuraParticleSpawn {
      public final double amount4;
      public final int count2;
      public final float value6;
      public final float value7;
      public final float value8;
      public final float value9;
      public final float value10;
      public final float value11;
      public final int count3;
      public final float value12;
      public final long time5;
      public final long time6;
      public final float value13;

      public AuraParticleSpawn(
         double var1,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         int var10,
         float var11,
         long var12,
         long var14,
         float var16
      ) {
         this.amount4 = var1;
         this.count2 = var3;
         this.value6 = var4;
         this.value7 = var5;
         this.value8 = var6;
         this.value9 = var7;
         this.value10 = var8;
         this.value11 = var9;
         this.count3 = var10;
         this.value12 = var11;
         this.time5 = var12;
         this.time6 = var14;
         this.value13 = var16;
      }
   }

   private static final class AuraTrail {
      public final List<Vec3> positionList;
      public final float value14;
      public final float value15;

      public AuraTrail(List<Vec3> var1, float var2, float var3) {
         this.positionList = var1;
         this.value14 = var2;
         this.value15 = var3;
      }
   }

   private static final class AuraBurst {
      public final List<Vec3> positionList2;
      public final long time7;
      public final long time8;
      public final long time9;
      public final float value16;
      public final float value17;
      public final int count4;
      public final float value18;

      public AuraBurst(List<Vec3> var1, long var2, long var4, long var6, float var8, float var9, int var10, float var11) {
         this.positionList2 = var1;
         this.time7 = var2;
         this.time8 = var4;
         this.time9 = var6;
         this.value16 = var8;
         this.value17 = var9;
         this.count4 = var10;
         this.value18 = var11;
      }
   }

   private static final class AuraRingBurst {
      public final List<AuraEffectsRenderer.AuraTrail> auraTrailList;
      public final Vec3 position2;
      public final Vec3 position3;
      public final long time10;
      public final long time11;
      public final float value19;
      public final int count5;
      public final double amount5;
      public final double amount6;
      public final float value20;
      public final float value21;

      public AuraRingBurst(
         List<AuraEffectsRenderer.AuraTrail> var1,
         Vec3 var2,
         Vec3 var3,
         long var4,
         long var6,
         float var8,
         int var9,
         double var10,
         double var12,
         float var14,
         float var15
      ) {
         this.auraTrailList = var1;
         this.position2 = var2;
         this.position3 = var3;
         this.time10 = var4;
         this.time11 = var6;
         this.value19 = var8;
         this.count5 = var9;
         this.amount5 = var10;
         this.amount6 = var12;
         this.value20 = var14;
         this.value21 = var15;
      }
   }
}
