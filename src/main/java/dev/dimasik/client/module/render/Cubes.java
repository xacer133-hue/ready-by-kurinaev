package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class Cubes extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(Cubes.DIMASIK, Cubes.IMAGES_FIREFLIES_BLOOM);
   private static final float TEXT_110 = 12.0F;
   private static final float TEXT_210 = 0.18F;
   private static final float TEXT_310 = 0.25F;
   private static final float TEXT_410 = 1.7F;
   private static final float TEXT_5 = 900.0F;
   private static final long TEXT_6 = 65536L;
   private static final byte[][] values = new byte[][]{
      {-1, -1, -1, 1, -1, -1},
      {1, -1, -1, 1, -1, 1},
      {1, -1, 1, -1, -1, 1},
      {-1, -1, 1, -1, -1, -1},
      {-1, 1, -1, 1, 1, -1},
      {1, 1, -1, 1, 1, 1},
      {1, 1, 1, -1, 1, 1},
      {-1, 1, 1, -1, 1, -1},
      {-1, -1, -1, -1, 1, -1},
      {1, -1, -1, 1, 1, -1},
      {1, -1, 1, 1, 1, 1},
      {-1, -1, 1, -1, 1, 1}
   };
   private static final byte[][] values2 = new byte[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}, {1, 2}, {2, 3}, {3, 4}, {4, 1}};
   private static final float[] values3 = new float[]{Cubes.TEXT_95, Cubes.TEXT_96, Cubes.TEXT_97};
   private static final float[] values4 = new float[]{Cubes.TEXT_98, Cubes.TEXT_99, Cubes.TEXT_100};
   private final MultiChoiceSetting animation2;
   private final MultiChoiceSetting forma;
   private final SliderSetting count3;
   private final SliderSetting size;
   private final SliderSetting speed;
   private final List<Cubes.CubeInstance> cubeInstanceList;
   private final List<Cubes.CubeInstance> cubeInstanceList2;
   private final Random random;
   private boolean enabled3;
   private float value13;
   private float value14;
   private float value15;
   private int count4;
   private int count5;
   private ClientLevel level;
   private final GpuBuffer[] buffers;
   private final long[] times;
   private float value16;
   private float[] values5;
   private float[] values6;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final EventListener<WorldRenderEvent> eventListener;
   private final EventListener<InteractEvent> eventListener2;
   private static final String CUBES = "Cubes";
   private static final String PARYASCHIE_KUBY_I = "Парящие кубы и треугольники вокруг игрока";
   private static final String ANIMATION = "Анимация";
   private static final String RAZLET = "Разлет";
   private static final String FALL = "Падение";
   private static final String FORMA = "Форма";
   private static final String KUBY = "Кубы";
   private static final String TREUGOLNIKI = "Треугольники";
   private static final String COUNT = "Количество";
   private static final float TEXT_7 = 30.0F;
   private static final float TEXT_8 = 5.0F;
   private static final float TEXT_9 = 1000.0F;
   private static final String SIZE = "Размер";
   private static final float TEXT_10 = 0.1F;
   private static final float TEXT_11 = 3.0F;
   private static final float TEXT_12 = 0.1F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_13 = 0.1F;
   private static final float TEXT_14 = 5.0F;
   private static final float TEXT_15 = 0.1F;
   private static final int count6 = Integer.MIN_VALUE;
   private static final String DIMASIK_CUBES_GLOW = "dimasik/cubes_glow";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_CUBES_FACES = "dimasik/cubes_faces";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final String DIMASIK_CUBES_TRIANGLE = "dimasik/cubes_triangle_faces";
   private static final String TARGET_ESP_CRYSTAL3 = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL4 = "target_esp_crystal";
   private static final String DIMASIK_CUBES_EDGES = "dimasik/cubes_edges";
   private static final String TARGET_ESP_CRYSTAL5 = "target_esp_crystal";
   private static final String CUBES_EDGES = "cubes_edges";
   private static final double amount4 = Double.MAX_VALUE;
   private static final double TEXT_16 = 128.0;
   private static final double TEXT_17 = 1.32;
   private static final double TEXT_18 = 0.08;
   private static final double TEXT_19 = 0.02;
   private static final float TEXT_20 = 0.25F;
   private static final float TEXT_21 = 12.0F;
   private static final String FALL2 = "Падение";
   private static final double TEXT_22 = 6.25;
   private static final float TEXT_23 = 0.06F;
   private static final double TEXT_24 = 0.0024F;
   private static final float TEXT_25 = 0.8F;
   private static final double TEXT_26 = 0.002F;
   private static final float value17 = 8.0E-5F;
   private static final float TEXT_27 = -0.032F;
   private static final float TEXT_28 = 0.2F;
   private static final float TEXT_29 = 0.2F;
   private static final float TEXT_30 = 0.2F;
   private static final float TEXT_31 = 0.995F;
   private static final float TEXT_32 = 0.995F;
   private static final float TEXT_33 = 0.995F;
   private static final double TEXT_34 = 2.5;
   private static final float TEXT_35 = 0.18F;
   private static final float TEXT_36 = 1.7F;
   private static final float TEXT_37 = 255.0F;
   private static final float TEXT_38 = 255.0F;
   private static final float TEXT_39 = 255.0F;
   private static final double TEXT_40 = 900.0;
   private static final double TEXT_41 = -1.0;
   private static final float TEXT_42 = 0.001F;
   private static final String KUBY2 = "Кубы";
   private static final float TEXT_43 = 0.5F;
   private static final String CUBESGLOW = "cubesGlow";
   private static final float TEXT_44 = 20.0F;
   private static final float TEXT_45 = 0.4F;
   private static final float TEXT_46 = 0.001F;
   private static final String CUBESFACES = "cubesFaces";
   private static final float TEXT_47 = 0.4F;
   private static final float TEXT_48 = 0.001F;
   private static final String CUBESTRIANGLEFACES = "cubesTriangleFaces";
   private static final float TEXT_49 = 0.0025F;
   private static final float TEXT_50 = 0.866F;
   private static final float TEXT_51 = 0.5F;
   private static final float TEXT_52 = 0.5F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 0.5F;
   private static final String CUBESEDGES = "cubesEdges";
   private static final String CUBESTRIANGLEEDGES = "cubesTriangleEdges";
   private static final float TEXT_55 = 1.5F;
   private static final float TEXT_56 = 1.5F;
   private static final float TEXT_57 = 1.5F;
   private static final float TEXT_58 = 1.5F;
   private static final float TEXT_59 = 1.5F;
   private static final float TEXT_60 = 1.5F;
   private static final float TEXT_61 = 0.3F;
   private static final float TEXT_62 = 0.25F;
   private static final float TEXT_63 = 0.866F;
   private static final float TEXT_64 = 0.001F;
   private static final float TEXT_65 = 12.0F;
   private static final String FALL3 = "Падение";
   private static final double TEXT_66 = 2.0;
   private static final double TEXT_67 = 4.0;
   private static final double TEXT_68 = 0.55;
   private static final double TEXT_69 = 2.0;
   private static final double TEXT_70 = 0.8;
   private static final double TEXT_71 = 2.0;
   private static final float TEXT_72 = 0.5F;
   private static final float TEXT_73 = 0.008F;
   private static final float TEXT_74 = -0.012F;
   private static final float TEXT_75 = 0.012F;
   private static final float TEXT_76 = 0.5F;
   private static final float TEXT_77 = 0.008F;
   private static final float TEXT_78 = 360.0F;
   private static final float TEXT_79 = 0.01F;
   private static final float TEXT_80 = 0.02F;
   private static final float TEXT_81 = 0.5F;
   private static final float TEXT_82 = 0.01F;
   private static final float TEXT_83 = 360.0F;
   private static final float TEXT_84 = 360.0F;
   private static final float TEXT_85 = 360.0F;
   private static final float TEXT_86 = 0.5F;
   private static final float TEXT_87 = 1.5F;
   private static final float TEXT_88 = 0.5F;
   private static final float TEXT_89 = 1.5F;
   private static final float TEXT_90 = 0.5F;
   private static final float TEXT_91 = 1.5F;
   private static final double amount5 = Math.PI;
   private static final double TEXT_92 = 2.0;
   private static final float TEXT_93 = 10.0F;
   private static final String SAMPLER02 = "Sampler0";
   private static final long TEXT_94 = 65536L;
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_FIREFLIES_BLOOM = "images/fireflies/bloom.png";
   private static final float TEXT_95 = 10.0F;
   private static final float TEXT_96 = 6.0F;
   private static final float TEXT_97 = 3.5F;
   private static final float TEXT_98 = 0.06F;
   private static final float TEXT_99 = 0.14F;
   private static final float TEXT_100 = 0.25F;

   private int drawCube(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      this.addVertex(var1, var2, -var3, -var3, var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, -var3, var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, var3, var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, var3, var3, 0.0F, 1.0F, var4);
      this.addVertex(var1, var2, var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var3, var3, -var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, var3, var3, -var3, 0.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, var3, var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, var3, var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, var3, -var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, var3, -var3, 0.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, -var3, var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, -var3, var3, 0.0F, 1.0F, var4);
      this.addVertex(var1, var2, var3, -var3, var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, var3, var3, -var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, var3, var3, var3, 0.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var3, -var3, var3, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var3, var3, var3, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var3, var3, -var3, 0.0F, 1.0F, var4);
      return 24;
   }

   private void render14(float var1, CommandEncoder var2) {
      if (this.hasActiveCube()) {
         BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var4 = 0;
         int var5 = this.cubeInstanceList2.size();

         for (int var6 = 0; var6 < var5; var6++) {
            Cubes.CubeInstance var7 = this.cubeInstanceList2.get(var6);
            float var8 = var7.value12 * TEXT_47;
            if (!(var8 <= TEXT_48)) {
               var4 += this.renderCube(var3, var7.matrix, var1, var8);
            }
         }

         this.drawMesh(var3, var4, this.pipeline3, CUBESTRIANGLEFACES, var2);
      }
   }

   private void render13(float var1, CommandEncoder var2) {
      if (this.hasActiveCube()) {
         BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var4 = 0;
         int var5 = this.cubeInstanceList2.size();

         for (int var6 = 0; var6 < var5; var6++) {
            Cubes.CubeInstance var7 = this.cubeInstanceList2.get(var6);
            float var8 = var7.value12 * TEXT_45;
            if (!(var8 <= TEXT_46)) {
               var4 += this.drawCube(var3, var7.matrix, var1, var8);
            }
         }

         this.drawMesh(var3, var4, this.pipeline2, CUBESFACES, var2);
      }
   }

   private void render(float var1, float var2, CommandEncoder var3) {
      BufferBuilder var4 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      byte var5 = 0;
      int var6 = this.cubeInstanceList2.size();

      for (int var7 = 0; var7 < var6; var7++) {
         Cubes.CubeInstance var8 = this.cubeInstanceList2.get(var7);
         float var9 = var8.value12;
         Matrix4f var10 = var8.matrix2;

         for (int var11 = 0; var11 < 3; var11++) {
            float var12 = var1 * values3[var11] * var2;
            float var13 = var9 * values4[var11] * var2;
            float var14 = var12 * TEXT_43;
            var4.addVertex(var10, -var14, var14, 0.0F).setUv(0.0F, 1.0F).setColor(this.value13, this.value14, this.value15, var13);
            var4.addVertex(var10, var14, var14, 0.0F).setUv(1.0F, 1.0F).setColor(this.value13, this.value14, this.value15, var13);
            var4.addVertex(var10, var14, -var14, 0.0F).setUv(1.0F, 0.0F).setColor(this.value13, this.value14, this.value15, var13);
            var4.addVertex(var10, -var14, -var14, 0.0F).setUv(0.0F, 0.0F).setColor(this.value13, this.value14, this.value15, var13);
            var5 += 4;
         }
      }

      this.drawMesh(var4, identifier, var5, this.pipeline, CUBESGLOW, var3);
   }

   private float signedValue(int var1, float var2) {
      if (var1 == 1 || var1 == 2) {
         return var2;
      } else {
         return var1 != 3 && var1 != 4 ? 0.0F : -var2;
      }
   }

   private int addQuads(BufferBuilder var1, Matrix4f var2, float[] var3, float var4, float var5, float var6, float var7) {
      for (int var8 = 0; var8 < var3.length; var8 += 6) {
         var1.addVertex(var2, var3[var8], var3[var8 + 1], var3[var8 + 2]).setUv(0.0F, 0.0F).setColor(var4, var5, var6, var7);
         var1.addVertex(var2, var3[var8 + 3], var3[var8 + 4], var3[var8 + 5]).setUv(1.0F, 1.0F).setColor(var4, var5, var6, var7);
      }

      return var3.length / 3;
   }

   private int addCube(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var5 = Math.min(1.0F, this.value13 * TEXT_58);
      float var6 = Math.min(1.0F, this.value14 * TEXT_59);
      float var7 = Math.min(1.0F, this.value15 * TEXT_60);
      this.setScale(var3);
      return this.addQuads(var1, var2, this.values6, var5, var6, var7, var4);
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(this.value13, this.value14, this.value15, var8);
   }

   @Override
   public void onEnable() {
      this.cubeInstanceList.clear();
      this.cubeInstanceList2.clear();
      this.enabled3 = false;
      this.count5 = 0;
   }

   private void addCylinder(ArrayList<Float> var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = var5 - var2;
      float var11 = var6 - var3;
      float var12 = var7 - var4;
      float var13 = Mth.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
      if (!(var13 < TEXT_64)) {
         float var14 = var10 / var13;
         float var15 = var11 / var13;
         float var16 = var12 / var13;
         float var17 = 0.0F;

         for (boolean var18 = true; var17 < var13; var18 = !var18) {
            float var19 = var18 ? var8 : var9;
            float var20 = Math.min(var17 + var19, var13);
            if (var18) {
               var1.add(var2 + var14 * var17);
               var1.add(var3 + var15 * var17);
               var1.add(var4 + var16 * var17);
               var1.add(var2 + var14 * var20);
               var1.add(var3 + var15 * var20);
               var1.add(var4 + var16 * var20);
            }

            var17 = var20;
         }
      }
   }

   private void closeBuffers() {
      for (int var1 = 0; var1 < this.buffers.length; var1++) {
         GpuBuffer var2 = this.buffers[var1];
         if (var2 != null && !var2.isClosed()) {
            var2.close();
         }

         this.buffers[var1] = null;
         this.times[var1] = 0L;
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.level != null && this.level != mc.level) {
            this.cubeInstanceList.clear();
         }

         this.level = mc.level;
         if (mc.player.tickCount == 1) {
            this.cubeInstanceList.clear();
         }

         boolean var2 = mc.options.keyAttack.isDown();
         if (var2 && !this.enabled3) {
            this.render();
         }

         this.enabled3 = var2;
         this.count5++;
         if (this.count5 % 2 == 0) {
            this.spawnCubes();
         }

         this.render(var1);
      } else {
         this.cubeInstanceList.clear();
         this.level = null;
      }
   }

   private int renderCube(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var5 = var3;
      float var6 = -var3;
      float var7 = var3 * TEXT_50;
      this.addVertex(var1, var2, 0.0F, var5, 0.0F, TEXT_51, 1.0F, var4);
      this.addVertex(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var7, var6, var7, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, 0.0F, var5, 0.0F, TEXT_52, 1.0F, var4);
      this.addVertex(var1, var2, var7, var6, var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var7, var6, -var7, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, 0.0F, var5, 0.0F, TEXT_53, 1.0F, var4);
      this.addVertex(var1, var2, var7, var6, -var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var7, var6, -var7, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, 0.0F, var5, 0.0F, TEXT_54, 1.0F, var4);
      this.addVertex(var1, var2, -var7, var6, -var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var7, var6, var7, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var7, var6, var7, 1.0F, 0.0F, var4);
      this.addVertex(var1, var2, var7, var6, -var7, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.addVertex(var1, var2, var7, var6, -var7, 1.0F, 1.0F, var4);
      this.addVertex(var1, var2, -var7, var6, -var7, 0.0F, 1.0F, var4);
      return 18;
   }

   private GpuBuffer getBuffer(int var1, int var2, String var3) {
      GpuBuffer var4 = this.buffers[var1];
      if (var4 != null && !var4.isClosed() && this.times[var1] >= var2) {
         return var4;
      }

      if (var4 != null && !var4.isClosed()) {
         var4.close();
      }

      long var5 = TEXT_94;

      while (var5 < var2) {
         var5 <<= 1;
      }

      var4 = RenderSystem.getDevice().createBuffer(() -> var3 + "", 40, var5);
      this.buffers[var1] = var4;
      this.times[var1] = var5;
      return var4;
   }

   private static float[] toFloatArray(ArrayList<Float> var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = (Float)var0.get(var2);
      }

      return var1;
   }

   private int render(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var5 = Math.min(1.0F, this.value13 * TEXT_55);
      float var6 = Math.min(1.0F, this.value14 * TEXT_56);
      float var7 = Math.min(1.0F, this.value15 * TEXT_57);
      this.setScale(var3);
      return this.addQuads(var1, var2, this.values5, var5, var6, var7, var4);
   }

   public Cubes() {
      super(CUBES, PARYASCHIE_KUBY_I, Category.RENDER);
      this.animation2 = new MultiChoiceSetting(ANIMATION, new ModuleOption(RAZLET), new ModuleOption(FALL));
      this.forma = new MultiChoiceSetting(FORMA, new ModuleOption(KUBY), new ModuleOption(TREUGOLNIKI));
      this.count3 = new SliderSetting(COUNT, TEXT_7, TEXT_8, TEXT_9).setValue4(1.0F);
      this.size = new SliderSetting(SIZE, 1.0F, TEXT_10, TEXT_11).setValue4(TEXT_12);
      this.speed = new SliderSetting(SPEED, 1.0F, TEXT_13, TEXT_14).setValue4(TEXT_15);
      this.cubeInstanceList = new ArrayList<>();
      this.cubeInstanceList2 = new ArrayList<>();
      this.random = new Random();
      this.count4 = count6;
      this.buffers = new GpuBuffer[3];
      this.times = new long[3];
      this.value16 = Float.NaN;
      this.values5 = new float[0];
      this.values6 = new float[0];
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CUBES_GLOW)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CUBES_FACES)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CUBES_TRIANGLE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL4))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
         .build2();
      this.pipeline4 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CUBES_EDGES)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL5))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(CUBES_EDGES))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.DEBUG_LINES)
         .build2();
      this.eventListener = this::onWorldRender;
      this.eventListener2 = this::onInteract;
      this.addSettings(this.animation2, this.forma, this.count3, this.size, this.speed);
   }

   private void render(float var1, CommandEncoder var2) {
      BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;
      int var5 = this.cubeInstanceList2.size();

      for (int var6 = 0; var6 < var5; var6++) {
         Cubes.CubeInstance var7 = this.cubeInstanceList2.get(var6);
         var4 += this.addCube(var3, var7.matrix, var1, var7.value12);
      }

      this.drawMesh(var3, var4, this.pipeline4, CUBESTRIANGLEEDGES, var2);
   }

   private void render(WorldRenderEvent var1) {
      if (mc.player != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = var1.getPosition();
         double var4 = var3.x;
         double var6 = var3.y;
         double var8 = var3.z;
         float var10 = TEXT_35 * this.size.getValue();
         float var11 = TEXT_36;
         int var12 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
         if (var12 != this.count4) {
            this.count4 = var12;
            this.value13 = (var12 >> 16 & 0xFF) / TEXT_37;
            this.value14 = (var12 >> 8 & 0xFF) / TEXT_38;
            this.value15 = (var12 & 0xFF) / TEXT_39;
         }

         this.cubeInstanceList2.clear();
         Camera var13 = mc.gameRenderer.mainCamera();
         float var14 = (float)Math.toRadians(var13.yRot());
         float var15 = (float)Math.toRadians(var13.xRot());
         double var16 = -Mth.sin(var14) * Mth.cos(var15);
         double var18 = -Mth.sin(var15);
         double var20 = Mth.cos(var14) * Mth.cos(var15);
         int var22 = this.cubeInstanceList.size();

         for (int var23 = 0; var23 < var22; var23++) {
            Cubes.CubeInstance var24 = this.cubeInstanceList.get(var23);
            double var25 = var24.amount - var4;
            double var27 = var24.amount2 - var6;
            double var29 = var24.amount3 - var8;
            double var31 = var25 * var25 + var27 * var27 + var29 * var29;
            if (!(var31 > TEXT_40) && !(var25 * var16 + var27 * var18 + var29 * var20 < TEXT_41)) {
               var24.value12 = this.getAlpha(var24);
               if (!(var24.value12 <= TEXT_42)) {
                  var24.matrix
                     .set(var2.last().pose())
                     .translate((float)var25, (float)var27, (float)var29)
                     .rotateX((float)Math.toRadians(var24.value4))
                     .rotateY((float)Math.toRadians(var24.value5))
                     .rotateZ((float)Math.toRadians(var24.value6));
                  var24.matrix2
                     .set(var2.last().pose())
                     .translate((float)var25, (float)var27, (float)var29)
                     .rotateY((float)Math.toRadians(-var13.yRot()))
                     .rotateX((float)Math.toRadians(var13.xRot()));
                  this.cubeInstanceList2.add(var24);
               }
            }
         }

         if (!this.cubeInstanceList2.isEmpty()) {
            CommandEncoder var33 = RenderSystem.getDevice().createCommandEncoder();
            this.render(var10, var11, var33);
            boolean var34 = this.forma.matchesOption(KUBY2);
            if (var34) {
               this.render13(var10, var33);
               this.renderInstances(var10, var33);
            } else {
               this.render14(var10, var33);
               this.render(var10, var33);
            }
         }
      }
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.PRE) {
         this.render();
      }
   }

   private void setScale(float var1) {
      if (Float.compare(this.value16, var1) != 0) {
         this.value16 = var1;
         ArrayList var2 = new ArrayList();
         float var3 = var1 * TEXT_61;
         float var4 = var1 * TEXT_62;

         for (byte[] var8 : values) {
            this.addCylinder(var2, var8[0] * var1, var8[1] * var1, var8[2] * var1, var8[3] * var1, var8[4] * var1, var8[5] * var1, var3, var4);
         }

         this.values5 = toFloatArray(var2);
         ArrayList var15 = new ArrayList();
         float var16 = var1;
         float var17 = -var1;
         float var18 = var1 * TEXT_63;

         for (byte[] var12 : values2) {
            byte var13 = var12[0];
            byte var14 = var12[1];
            this.addCylinder(
               var15,
               this.faceOffset(var13, var18),
               var13 == 0 ? var16 : var17,
               this.signedValue(var13, var18),
               this.faceOffset(var14, var18),
               var14 == 0 ? var16 : var17,
               this.signedValue(var14, var18),
               var3,
               var4
            );
         }

         this.values6 = toFloatArray(var15);
      }
   }

   @Override
   public void onDisable() {
      this.cubeInstanceList.clear();
      this.cubeInstanceList2.clear();
      this.level = null;
      this.closeBuffers();
   }

   private void render() {
      Camera var1 = mc.gameRenderer.mainCamera();
      if (!this.cubeInstanceList.isEmpty() && var1 != null) {
         Vec3 var2 = var1.position();
         double var3 = var2.x;
         double var5 = var2.y;
         double var7 = var2.z;
         float var9 = (float)Math.toRadians(var1.yRot());
         float var10 = (float)Math.toRadians(var1.xRot());
         double var11 = -Mth.sin(var9) * Mth.cos(var10);
         double var13 = -Mth.sin(var10);
         double var15 = Mth.cos(var9) * Mth.cos(var10);
         Cubes.CubeInstance var17 = null;
         double var18 = amount4;
         int var20 = this.cubeInstanceList.size();

         for (int var21 = 0; var21 < var20; var21++) {
            Cubes.CubeInstance var22 = this.cubeInstanceList.get(var21);
            double var23 = var22.amount - var3;
            double var25 = var22.amount2 - var5;
            double var27 = var22.amount3 - var7;
            double var29 = var23 * var11 + var25 * var13 + var27 * var15;
            if (!(var29 < 0.0) && !(var29 > TEXT_16)) {
               double var31 = var3 + var11 * var29;
               double var33 = var5 + var13 * var29;
               double var35 = var7 + var15 * var29;
               double var37 = var22.amount - var31;
               double var39 = var22.amount2 - var33;
               double var41 = var22.amount3 - var35;
               double var43 = var37 * var37 + var39 * var39 + var41 * var41;
               if (!(var43 > TEXT_17) && !(var29 >= var18)) {
                  var18 = var29;
                  var17 = var22;
               }
            }
         }

         if (var17 != null) {
            double var45 = TEXT_18 * this.speed.getValue().floatValue();
            var17.value += (float)(var11 * var45);
            var17.value2 = var17.value2 + (float)(var13 * var45 + TEXT_19);
            var17.value3 += (float)(var15 * var45);
         }
      }
   }

   private void drawMesh(BufferBuilder var1, int var2, RenderPipeline var3, String var4, CommandEncoder var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var2 == 0) {
            var6.close();
         } else {
            try {
               DrawState var7 = var6.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               int var12 = var3 == this.pipeline4 ? 2 : 1;
               int var13 = var6.vertexBuffer().remaining();
               GpuBuffer var14 = this.getBuffer(var12, var13, var4);
               var5.writeToBuffer(var14.slice(0L, var13), var6.vertexBuffer());
               RenderTarget var15 = mc.gameRenderer.mainRenderTarget();
               RenderPass var16 = var5.createRenderPass(
                  () -> var4, var15.getColorTextureView(), Optional.empty(), var15.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var3);
                  var16.setVertexBuffer(0, var14.slice());
                  var16.setIndexBuffer(var10, var11);
                  var16.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var24) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var16 != null) {
                  var16.close();
               }
            } finally {
               var6.close();
            }
         }
      }
   }

   private void renderInstances(float var1, CommandEncoder var2) {
      BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;
      int var5 = this.cubeInstanceList2.size();

      for (int var6 = 0; var6 < var5; var6++) {
         Cubes.CubeInstance var7 = this.cubeInstanceList2.get(var6);
         var4 += this.render(var3, var7.matrix, var1, var7.value12);
      }

      this.drawMesh(var3, var4, this.pipeline4, CUBESEDGES, var2);
   }

   private Cubes.CubeInstance spawnCube() {
      float var1 = TEXT_65;
      boolean var2 = this.animation2.matchesOption(FALL3);
      int var3 = var2 ? 260 + this.random.nextInt(220) : 420 + this.random.nextInt(420);
      double var4 = mc.player.getX() + (this.random.nextDouble() * TEXT_66 - 1.0) * var1;
      double var6 = var2
         ? mc.player.getY() + TEXT_67 + this.random.nextDouble() * (var1 * TEXT_68)
         : mc.player.getY() + TEXT_69 + this.random.nextDouble() * (var1 * TEXT_70);
      double var8 = mc.player.getZ() + (this.random.nextDouble() * TEXT_71 - 1.0) * var1;
      float var10 = this.speed.getValue();
      float var11;
      float var12;
      float var13;
      if (var2) {
         var11 = (this.random.nextFloat() - TEXT_72) * TEXT_73 * var10;
         var12 = (TEXT_74 - this.random.nextFloat() * TEXT_75) * var10;
         var13 = (this.random.nextFloat() - TEXT_76) * TEXT_77 * var10;
      } else {
         float var14 = this.random.nextFloat() * TEXT_78;
         float var15 = (TEXT_79 + this.random.nextFloat() * TEXT_80) * var10;
         var11 = -Mth.sin((float)Math.toRadians(var14)) * var15;
         var13 = Mth.cos((float)Math.toRadians(var14)) * var15;
         var12 = (this.random.nextFloat() - TEXT_81) * TEXT_82 * var10;
      }

      return new Cubes.CubeInstance(
         var4,
         var6,
         var8,
         var11,
         var12,
         var13,
         this.random.nextFloat() * TEXT_83,
         this.random.nextFloat() * TEXT_84,
         this.random.nextFloat() * TEXT_85,
         (this.random.nextFloat() - TEXT_86) * TEXT_87,
         (this.random.nextFloat() - TEXT_88) * TEXT_89,
         (this.random.nextFloat() - TEXT_90) * TEXT_91,
         var3,
         (float)(this.random.nextDouble() * amount5 * TEXT_92),
         this.random.nextFloat() * TEXT_93
      );
   }

   private boolean hasActiveCube() {
      int var1 = this.cubeInstanceList2.size();

      for (int var2 = 0; var2 < var1; var2++) {
         if (this.cubeInstanceList2.get(var2).value12 > TEXT_49) {
            return true;
         }
      }

      return false;
   }

   private void spawnCubes() {
      int var1 = this.count3.getValue().intValue();
      int var2 = this.cubeInstanceList.size();
      if (var2 < var1) {
         int var3 = Math.min(var1 - var2, 5);

         for (int var4 = 0; var4 < var3; var4++) {
            this.cubeInstanceList.add(this.spawnCube());
         }
      } else if (var2 > var1) {
         this.cubeInstanceList.subList(var1, var2).clear();
      }

      float var24 = TEXT_20 * this.speed.getValue();
      float var25 = TEXT_21;
      boolean var5 = this.animation2.matchesOption(FALL2);
      double var6 = mc.player.getX();
      double var8 = mc.player.getY();
      double var10 = mc.player.getZ();
      double var12 = var25 * var25 * TEXT_22;

      for (int var14 = this.cubeInstanceList.size() - 1; var14 >= 0; var14--) {
         Cubes.CubeInstance var15 = this.cubeInstanceList.get(var14);
         if (var5) {
            var15.value10 = var15.value10 + TEXT_23 * var24;
            var15.amount = var15.amount + (var15.value * var24 + Math.sin(var15.value10 + var15.value11) * TEXT_24 * var24);
            var15.amount2 = var15.amount2 + var15.value2 * var24;
            var15.amount3 = var15.amount3 + (var15.value3 * var24 + Math.cos(var15.value10 * TEXT_25 + var15.value11) * TEXT_26 * var24);
            var15.value2 = Math.max(var15.value2 - value17 * var24, TEXT_27);
            var15.value4 = var15.value4 + var15.value7 * TEXT_28 * var24;
            var15.value5 = var15.value5 + var15.value8 * TEXT_29 * var24;
            var15.value6 = var15.value6 + var15.value9 * TEXT_30 * var24;
         } else {
            var15.amount = var15.amount + var15.value * var24;
            var15.amount2 = var15.amount2 + var15.value2 * var24;
            var15.amount3 = var15.amount3 + var15.value3 * var24;
            var15.value4 = var15.value4 + var15.value7 * var24;
            var15.value5 = var15.value5 + var15.value8 * var24;
            var15.value6 = var15.value6 + var15.value9 * var24;
            var15.value = var15.value * TEXT_31;
            var15.value2 = var15.value2 * TEXT_32;
            var15.value3 = var15.value3 * TEXT_33;
         }

         var15.count--;
         double var16 = var15.amount - var6;
         double var18 = var15.amount2 - var8;
         double var20 = var15.amount3 - var10;
         double var22 = var16 * var16 + var18 * var18 + var20 * var20;
         if (var15.count <= 0 || var22 > var12 || var5 && var15.amount2 < var8 - TEXT_34) {
            this.cubeInstanceList.remove(var14);
            this.cubeInstanceList.add(this.spawnCube());
         }
      }
   }

   private float getAlpha(Cubes.CubeInstance var1) {
      float var2 = Mth.clamp((float)var1.count / var1.count2, 0.0F, 1.0F);
      float var3 = Math.min(1.0F, (var1.count2 - var1.count) / TEXT_44);
      return var2 * var3;
   }

   private void drawMesh(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, String var5, CommandEncoder var6) {
      MeshData var7 = var1.build();
      if (var7 != null) {
         if (var3 == 0) {
            var7.close();
         } else {
            try {
               DrawState var8 = var7.drawState();
               int var9 = var8.indexCount();
               AutoStorageIndexBuffer var10 = RenderSystem.getSequentialBuffer(var8.primitiveTopology());
               GpuBuffer var11 = var10.getBuffer(var9);
               IndexType var12 = var10.type();
               int var13 = var7.vertexBuffer().remaining();
               GpuBuffer var14 = this.getBuffer(0, var13, var5);
               var6.writeToBuffer(var14.slice(0L, var13), var7.vertexBuffer());
               RenderTarget var15 = mc.gameRenderer.mainRenderTarget();
               AbstractTexture var16 = mc.getTextureManager().getTexture(var2);
               RenderPass var17 = var6.createRenderPass(
                  () -> var5, var15.getColorTextureView(), Optional.empty(), var15.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var17);
                  var17.setPipeline(var4);
                  var17.bindTexture(SAMPLER02, var16.getTextureView(), var16.getSampler());
                  var17.setVertexBuffer(0, var14.slice());
                  var17.setIndexBuffer(var11, var12);
                  var17.drawIndexed(var9, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var24) {
                        var25.addSuppressed(var24);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } finally {
               var7.close();
            }
         }
      }
   }

   private float faceOffset(int var1, float var2) {
      if (var1 == 1 || var1 == 4) {
         return -var2;
      } else {
         return var1 != 2 && var1 != 3 ? 0.0F : var2;
      }
   }

   private static class CubeInstance {
      public double amount;
      public double amount2;
      public double amount3;
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public float value7;
      public float value8;
      public float value9;
      public float value10;
      public float value11;
      public float value12;
      public final Matrix4f matrix = new Matrix4f();
      public final Matrix4f matrix2 = new Matrix4f();
      public int count;
      public int count2;

      public CubeInstance(
         double var1,
         double var3,
         double var5,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         int var16,
         float var17,
         float var18
      ) {
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.value = var7;
         this.value2 = var8;
         this.value3 = var9;
         this.value4 = var10;
         this.value5 = var11;
         this.value6 = var12;
         this.value7 = var13;
         this.value8 = var14;
         this.value9 = var15;
         this.count = this.count2 = var16;
         this.value10 = var17;
         this.value11 = var18;
      }
   }
}
