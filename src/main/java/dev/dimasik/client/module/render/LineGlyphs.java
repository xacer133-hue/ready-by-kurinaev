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
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class LineGlyphs extends Module {
   private static final Vec3i[] blockPos2 = new Vec3i[]{
      new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 1, 0), new Vec3i(0, -1, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1)
   };
   private static final float TEXT_11 = 0.02F;
   private final SliderSetting countLiniy;
   private final CheckboxSetting medlennayaSpeed;
   private final CheckboxSetting punktirnyeLinii;
   private final SliderSetting stepPunktira;
   private final Random random;
   private final List<LineGlyphs.LineGlyphBatch> lineGlyphBatchList;
   private final List<LineGlyphs.LineGlyphBatch> lineGlyphBatchList2;
   private final List<LineGlyphs.GlyphVertex> glyphVertexList;
   private int count8;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final LineGlyphs.LineGlyphStyle[] lineGlyphStyles;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String LINEGLYPHS = "LineGlyphs";
   private static final String NEONOVYE_LOMANYE_LINII = "Неоновые ломаные линии вокруг игрока";
   private static final String COUNT_LINIY = "Количество Линий";
   private static final float TEXT_12 = 70.0F;
   private static final float TEXT_13 = 5.0F;
   private static final float TEXT_14 = 200.0F;
   private static final float TEXT_15 = 5.0F;
   private static final String MEDLENNAYA_SPEED = "Медленная Скорость";
   private static final String PUNKTIRNYE_LINII = "Пунктирные Линии";
   private static final String STEP_PUNKTIRA = "Шаг Пунктира";
   private static final float TEXT_16 = 3.0F;
   private static final float TEXT_17 = 0.5F;
   private static final float TEXT_18 = 20.0F;
   private static final float TEXT_19 = 0.5F;
   private static final long TEXT_20 = 93882L;
   private static final String DIMASIK_LINE_GLYPHS = "dimasik/line_glyphs_glow";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final String DIMASIK_LINE_GLYPHS2 = "dimasik/line_glyphs_core";
   private static final String TARGET_ESP_CRYSTAL3 = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL4 = "target_esp_crystal";
   private static final float TEXT_21 = 4.0F;
   private static final float TEXT_22 = 0.08F;
   private static final float TEXT_23 = 2.5F;
   private static final float TEXT_24 = 0.15F;
   private static final float TEXT_25 = 1.5F;
   private static final float TEXT_26 = 0.25F;
   private static final float TEXT_27 = 0.01F;
   private static final float TEXT_28 = 0.04F;
   private static final float TEXT_29 = 0.08F;
   private static final float TEXT_30 = 0.85F;
   private static final float TEXT_31 = 0.01F;
   private static final float TEXT_32 = 0.25F;
   private static final float TEXT_33 = 1.75F;
   private static final float TEXT_34 = 0.018F;
   private static final float TEXT_35 = 0.01F;
   private static final float TEXT_36 = 0.25F;
   private static final float TEXT_37 = 1.75F;
   private static final float TEXT_38 = 255.0F;
   private static final double amount4 = 1.0E-4;
   private static final float TEXT_39 = -135.0F;
   private static final float TEXT_40 = 135.0F;
   private static final float TEXT_41 = 0.02F;
   private static final float TEXT_42 = 0.5F;
   private static final double amount5 = 1.0E-10;
   private static final double TEXT_43 = 0.5;
   private static final double TEXT_44 = 0.5;
   private static final double TEXT_45 = 0.5;
   private static final double amount6 = 1.0E-8;
   private static final double amount7 = 1.0E-8;
   private static final float TEXT_46 = 255.0F;
   private static final float TEXT_47 = 255.0F;
   private static final float TEXT_48 = 255.0F;
   private static final float TEXT_49 = 255.0F;
   private static final String LINEGLYPHS2 = "lineGlyphs";
   private static final String LINEGLYPHSVERTICES = "lineGlyphsVertices";

   private void addCross(List<LineGlyphs.GlyphVertex> var1, Vec3 var2, int var3, float var4) {
      var1.add(new LineGlyphs.GlyphVertex(var2.x - var4, var2.y, var2.z, var3));
      var1.add(new LineGlyphs.GlyphVertex(var2.x + var4, var2.y, var2.z, var3));
      var1.add(new LineGlyphs.GlyphVertex(var2.x, var2.y - var4, var2.z, var3));
      var1.add(new LineGlyphs.GlyphVertex(var2.x, var2.y + var4, var2.z, var3));
      var1.add(new LineGlyphs.GlyphVertex(var2.x, var2.y, var2.z - var4, var3));
      var1.add(new LineGlyphs.GlyphVertex(var2.x, var2.y, var2.z + var4, var3));
   }

   private void updateBatches2() {
      Iterator var1 = this.lineGlyphBatchList.iterator();

      while (var1.hasNext()) {
         LineGlyphs.LineGlyphBatch var2 = (LineGlyphs.LineGlyphBatch)var1.next();
         var2.tick11();
         if (var2.shouldRender()) {
            var1.remove();
         }
      }
   }

   private List<LineGlyphs.GlyphVertex> buildGlyphs(List<LineGlyphs.LineGlyphBatch> var1, float var2, float var3) {
      boolean var4 = this.punktirnyeLinii.getValue();
      float var5 = Math.max(TEXT_28, this.stepPunktira.getValue() * TEXT_29);
      float var6 = var5 * TEXT_30;
      List var7 = this.glyphVertexList;
      var7.clear();

      for (LineGlyphs.LineGlyphBatch var9 : var1) {
         float var10 = var9.getAlpha() * var3;
         if (!(var10 <= TEXT_31)) {
            List var11 = var9.positionList;
            int var12 = var11.size();
            if (var12 >= 2) {
               for (int var13 = 0; var13 < var12 - 1; var13++) {
                  Vec3 var14 = (Vec3)var11.get(var13);
                  Vec3 var15 = (Vec3)var11.get(var13 + 1);
                  float var16 = var10 * (TEXT_32 + (float)var13 / var12 / TEXT_33);
                  int var17 = this.applyAlpha(var16);
                  if (var4) {
                     this.addLineGlyph(var7, var14, var15, var17, var5, var6);
                  } else {
                     this.addLine(var7, var14, var15, var17);
                  }
               }
            }
         }
      }

      float var18 = TEXT_34 * var2;

      for (LineGlyphs.LineGlyphBatch var20 : var1) {
         float var21 = var20.getAlpha() * var3;
         if (!(var21 <= TEXT_35)) {
            List var22 = var20.positionList;
            int var23 = var22.size();
            if (var23 >= 2) {
               for (int var24 = 0; var24 < var23; var24++) {
                  Vec3 var25 = (Vec3)var22.get(var24);
                  float var26 = var21 * (TEXT_36 + (float)var24 / var23 / TEXT_37);
                  int var27 = this.applyAlpha(var26);
                  this.addCross(var7, var25, var27, var18);
               }
            }
         }
      }

      return var7;
   }

   private void addLineGlyph(List<LineGlyphs.GlyphVertex> var1, Vec3 var2, Vec3 var3, int var4, float var5, float var6) {
      double var7 = var3.x - var2.x;
      double var9 = var3.y - var2.y;
      double var11 = var3.z - var2.z;
      double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
      if (!(var13 < amount4)) {
         double var15 = var7 / var13;
         double var17 = var9 / var13;
         double var19 = var11 / var13;
         double var21 = 0.0;

         for (boolean var23 = true; var21 < var13; var23 = !var23) {
            double var24 = var23 ? var5 : var6;
            double var26 = Math.min(var13, var21 + var24);
            if (var23) {
               var1.add(new LineGlyphs.GlyphVertex(var2.x + var15 * var21, var2.y + var17 * var21, var2.z + var19 * var21, var4));
               var1.add(new LineGlyphs.GlyphVertex(var2.x + var15 * var26, var2.y + var17 * var26, var2.z + var19 * var26, var4));
            }

            var21 = var26;
         }
      }
   }

   @Override
   public void onDisable() {
      this.lineGlyphBatchList.clear();
      this.lineGlyphBatchList2.clear();
      this.glyphVertexList.clear();
   }

   private boolean isPassable(Vec3i var1) {
      if (mc.level == null) {
         return true;
      } else {
         BlockPos var2 = new BlockPos(var1.getX(), var1.getY(), var1.getZ());
         BlockState var3 = mc.level.getBlockState(var2);
         if (var3.isAir()) {
            return true;
         } else {
            return !var3.getFluidState().isEmpty() ? false : var3.getCollisionShape(mc.level, var2).isEmpty();
         }
      }
   }

   private Vec3 getCameraPosition() {
      Camera var1 = mc.gameRenderer.mainCamera();
      return var1 != null ? var1.position() : mc.player.position();
   }

   private void tick() {
      if (mc.player == null || mc.level == null) {
         this.lineGlyphBatchList.clear();
         this.count8 = -1;
      } else if (mc.player.tickCount != this.count8) {
         this.count8 = mc.player.tickCount;
         this.updateBatches2();
         this.updateBatches();
      }
   }

   @Override
   public void onEnable() {
      this.lineGlyphBatchList.clear();
      this.lineGlyphBatchList2.clear();
      this.glyphVertexList.clear();
      this.count8 = -1;
   }

   private void renderGlyphs(List<LineGlyphs.GlyphVertex> var1, Matrix4f var2, Vec3 var3, float var4, RenderPipeline var5) {
      if (var1.size() >= 2) {
         float var6 = TEXT_41 * var4 * TEXT_42;
         BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var8 = 0;

         for (int var9 = 0; var9 + 1 < var1.size(); var9 += 2) {
            var8 += this.drawLine(var7, var2, var3, (LineGlyphs.GlyphVertex)var1.get(var9), (LineGlyphs.GlyphVertex)var1.get(var9 + 1), var6);
         }

         this.draw(var7, var8, var5);
      }
   }

   private float randomFloat(float var1, float var2) {
      return var2 <= var1 ? var1 : var1 + this.random.nextFloat() * (var2 - var1);
   }

   private static double lerp(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      this.lineGlyphBatchList2.clear();
      this.glyphVertexList.clear();
      if (mc.player != null && mc.level != null) {
         this.tick();
         float var2 = var1.getValue();

         for (LineGlyphs.LineGlyphBatch var4 : this.lineGlyphBatchList) {
            if (var4.getAlpha() > TEXT_27 && var4.size() >= 2) {
               var4.rebuildPositions(var2);
               this.lineGlyphBatchList2.add(var4);
            }
         }

         if (!this.lineGlyphBatchList2.isEmpty()) {
            Matrix4f var13 = var1.getPoseStack().last().pose();
            Vec3 var14 = var1.getPosition();

            try {
               for (LineGlyphs.LineGlyphStyle var8 : this.lineGlyphStyles) {
                  List var9 = this.buildGlyphs(this.lineGlyphBatchList2, var8.widthMul, var8.alphaMul);
                  this.renderGlyphs(var9, var13, var14, var8.widthMul, var8.pipeline);
               }
            } finally {
               this.lineGlyphBatchList2.clear();
               this.glyphVertexList.clear();
            }
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      this.tick();
   }

   private int drawLine(BufferBuilder var1, Matrix4f var2, Vec3 var3, LineGlyphs.GlyphVertex var4, LineGlyphs.GlyphVertex var5, float var6) {
      double var7 = var4.amount - var3.x;
      double var9 = var4.amount2 - var3.y;
      double var11 = var4.amount3 - var3.z;
      double var13 = var5.amount - var3.x;
      double var15 = var5.amount2 - var3.y;
      double var17 = var5.amount3 - var3.z;
      double var19 = var13 - var7;
      double var21 = var15 - var9;
      double var23 = var17 - var11;
      double var25 = var19 * var19 + var21 * var21 + var23 * var23;
      if (var25 < amount5) {
         return 0;
      }

      double var27 = (var7 + var13) * TEXT_43;
      double var29 = (var9 + var15) * TEXT_44;
      double var31 = (var11 + var17) * TEXT_45;
      double var33 = var21 * var31 - var23 * var29;
      double var35 = var23 * var27 - var19 * var31;
      double var37 = var19 * var29 - var21 * var27;
      double var39 = Math.sqrt(var33 * var33 + var35 * var35 + var37 * var37);
      if (var39 < amount6) {
         var33 = -var23;
         var35 = 0.0;
         var37 = var19;
         var39 = Math.sqrt(var33 * var33 + var37 * var37);
         if (var39 < amount7) {
            var33 = var6;
            var35 = 0.0;
            var37 = 0.0;
            var39 = var6;
         }
      }

      float var41 = (float)(var6 / var39);
      float var42 = (float)(var33 * var41);
      float var43 = (float)(var35 * var41);
      float var44 = (float)(var37 * var41);
      float var45 = var4.count / TEXT_46;
      float var46 = var4.count2 / TEXT_47;
      float var47 = var4.count3 / TEXT_48;
      float var48 = var4.count4 / TEXT_49;
      var1.addVertex(var2, (float)var7 - var42, (float)var9 - var43, (float)var11 - var44).setUv(0.0F, 0.0F).setColor(var45, var46, var47, var48);
      var1.addVertex(var2, (float)var7 + var42, (float)var9 + var43, (float)var11 + var44).setUv(1.0F, 0.0F).setColor(var45, var46, var47, var48);
      var1.addVertex(var2, (float)var13 + var42, (float)var15 + var43, (float)var17 + var44).setUv(1.0F, 1.0F).setColor(var45, var46, var47, var48);
      var1.addVertex(var2, (float)var13 - var42, (float)var15 - var43, (float)var17 - var44).setUv(0.0F, 1.0F).setColor(var45, var46, var47, var48);
      return 4;
   }

   private Vec3i findPerpendicular(Vec3i var1) {
      for (int var2 = 0; var2 < 12; var2++) {
         Vec3i var3 = this.randomBlockPos();
         int var4 = var3.getX() * var1.getX() + var3.getY() * var1.getY() + var3.getZ() * var1.getZ();
         if (var4 == 0) {
            return var3;
         }
      }

      return this.randomBlockPos();
   }

   private int applyAlpha(float var1) {
      int var2 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      float var3 = Mth.clamp(var1, 0.0F, 1.0F);
      int var4 = var2 >> 16 & 0xFF;
      int var5 = var2 >> 8 & 0xFF;
      int var6 = var2 & 0xFF;
      int var7 = (int)(var3 * TEXT_38);
      return var7 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   private float getProgress(int var1, int var2, float var3) {
      if (var1 <= 0) {
         return 1.0F;
      }

      float var4 = 1.0F - (var2 - var3) / var1;
      return Mth.clamp(var4, 0.0F, 1.0F);
   }

   private void addLine(List<LineGlyphs.GlyphVertex> var1, Vec3 var2, Vec3 var3, int var4) {
      var1.add(new LineGlyphs.GlyphVertex(var2.x, var2.y, var2.z, var4));
      var1.add(new LineGlyphs.GlyphVertex(var3.x, var3.y, var3.z, var4));
   }

   private int getLineCount() {
      return Math.max(1, Math.round(this.countLiniy.getValue()));
   }

   private int randomInt(int var1, int var2) {
      return var2 <= var1 ? var1 : this.random.nextInt(var2 - var1) + var1;
   }

   public LineGlyphs() {
      super(LINEGLYPHS, NEONOVYE_LOMANYE_LINII, Category.RENDER);
      this.countLiniy = new SliderSetting(COUNT_LINIY, TEXT_12, TEXT_13, TEXT_14).setValue4(TEXT_15);
      this.medlennayaSpeed = new CheckboxSetting(MEDLENNAYA_SPEED, false);
      this.punktirnyeLinii = new CheckboxSetting(PUNKTIRNYE_LINII, false);
      this.stepPunktira = new SliderSetting(STEP_PUNKTIRA, TEXT_16, TEXT_17, TEXT_18).setValue4(TEXT_19).visibleWhen(() -> this.punktirnyeLinii.getValue());
      this.random = new Random(TEXT_20);
      this.lineGlyphBatchList = new ArrayList<>();
      this.lineGlyphBatchList2 = new ArrayList<>();
      this.glyphVertexList = new ArrayList<>();
      this.count8 = -1;
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_LINE_GLYPHS)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline3 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_LINE_GLYPHS2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL4))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.lineGlyphStyles = new LineGlyphs.LineGlyphStyle[]{
         new LineGlyphs.LineGlyphStyle(TEXT_21, TEXT_22, this.pipeline2),
         new LineGlyphs.LineGlyphStyle(TEXT_23, TEXT_24, this.pipeline2),
         new LineGlyphs.LineGlyphStyle(TEXT_25, TEXT_26, this.pipeline2),
         new LineGlyphs.LineGlyphStyle(1.0F, 1.0F, this.pipeline3)
      };
      this.eventListener = this::onTick;
      this.eventListener2 = this::onWorldRender;
      this.addSettings(this.countLiniy, this.medlennayaSpeed, this.punktirnyeLinii, this.stepPunktira);
   }

   private Vec3i randomBlockPos() {
      return blockPos2[this.random.nextInt(blockPos2.length)];
   }

   private Vec3i getGlyphOffset() {
      Vec3 var1 = this.getCameraPosition();

      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = this.randomInt(6, 25);
         float var4 = mc.player != null ? mc.player.getYRot() : 0.0F;
         float var5 = var4 + this.randomFloat(TEXT_39, TEXT_40);
         float var6 = (float)Math.toRadians(var5);
         int var7 = (int)(-(Mth.sin(var6) * var3));
         int var8 = this.randomInt(0, 13);
         int var9 = (int)(Mth.cos(var6) * var3);
         Vec3i var10 = new Vec3i((int)Math.floor(var1.x) + var7, (int)Math.floor(var1.y) + var8, (int)Math.floor(var1.z) + var9);
         if (this.isPassable(var10)) {
            return var10;
         }
      }

      return new Vec3i((int)Math.floor(var1.x), (int)Math.floor(var1.y), (int)Math.floor(var1.z));
   }

   private int countInactive() {
      int var1 = 0;

      for (LineGlyphs.LineGlyphBatch var3 : this.lineGlyphBatchList) {
         if (!var3.getEnabled()) {
            var1++;
         }
      }

      return var1;
   }

   private void updateBatches() {
      int var1 = this.getLineCount();

      int var2;
      for (var2 = this.countInactive(); var2 < var1; var2++) {
         this.lineGlyphBatchList.add(new LineGlyphs.LineGlyphBatch(this.getGlyphOffset(), this.randomInt(7, 13)));
      }

      if (var2 > var1) {
         for (LineGlyphs.LineGlyphBatch var4 : this.lineGlyphBatchList) {
            if (var2 <= var1) {
               break;
            }

            if (!var4.getEnabled()) {
               var4.start();
               var2--;
            }
         }
      }
   }

   private void draw(BufferBuilder var1, int var2, RenderPipeline var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var2 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> LINEGLYPHSVERTICES, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var13 = var12.createRenderPass(
                  () -> LINEGLYPHS2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(var3);
                  var13.setVertexBuffer(0, var5.slice());
                  var13.setIndexBuffer(var9, var10);
                  var13.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private record LineGlyphStyle(float widthMul, float alphaMul, RenderPipeline pipeline) {
   }

   private static class GlyphVertex {
      public final double amount;
      public final double amount2;
      public final double amount3;
      public final int count;
      public final int count2;
      public final int count3;
      public final int count4;

      public GlyphVertex(double var1, double var3, double var5, int var7) {
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.count4 = var7 >> 24 & 0xFF;
         this.count = var7 >> 16 & 0xFF;
         this.count2 = var7 >> 8 & 0xFF;
         this.count3 = var7 & 0xFF;
      }
   }

   private class LineGlyphBatch {
      public final List<Vec3i> blockPosList = new ArrayList<>();
      public final List<Vec3> positionList = new ArrayList<>();
      public Vec3i blockPos;
      public int count5;
      public int count6;
      public int count7;
      public boolean enabled;
      public final long time = System.currentTimeMillis();
      public long time2;
      public static final double TEXT_1 = 0.5;
      public static final double TEXT_2 = 0.5;
      public static final double TEXT_3 = 0.5;
      public static final double TEXT_4 = 0.5;
      public static final double TEXT_5 = 0.5;
      public static final double TEXT_6 = 0.5;
      public static final float TEXT_7 = 0.33F;
      public static final float TEXT_8 = 400.0F;
      public static final float TEXT_9 = 600.0F;
      public static final float TEXT_10 = 0.03F;

      public void start() {
         if (!this.enabled) {
            this.enabled = true;
            this.time2 = System.currentTimeMillis();
         }
      }

      public void tick11() {
         if (!this.enabled) {
            if (this.count7 <= 0) {
               this.start();
            } else if (this.count5 > 0) {
               this.count5 = this.count5 - (LineGlyphs.this.medlennayaSpeed.getValue() ? 1 : 2);
               if (this.count5 < 0) {
                  this.count5 = 0;
               }
            } else {
               Vec3i var1 = this.blockPosList.get(this.blockPosList.size() - 1);
               boolean var2 = false;

               for (int var3 = 0; var3 < 8; var3++) {
                  Vec3i var4 = LineGlyphs.this.findPerpendicular(this.blockPos);
                  int var5 = LineGlyphs.this.randomInt(1, 4);
                  Vec3i var6 = new Vec3i(var1.getX() + var4.getX() * var5, var1.getY() + var4.getY() * var5, var1.getZ() + var4.getZ() * var5);
                  if (LineGlyphs.this.isPassable(var6)) {
                     this.blockPos = var4;
                     this.count6 = var5;
                     this.count5 = var5;
                     this.blockPosList.add(var6);
                     this.count7--;
                     var2 = true;
                     break;
                  }
               }

               if (!var2) {
                  this.start();
               }
            }
         }
      }

      public void rebuildPositions(float var1) {
         this.positionList.clear();
         float var2 = LineGlyphs.this.getProgress(this.count6, this.count5, var1);

         for (int var3 = 0; var3 < this.blockPosList.size(); var3++) {
            Vec3i var4 = this.blockPosList.get(var3);
            double var5 = var4.getX() + TEXT_1;
            double var7 = var4.getY() + TEXT_2;
            double var9 = var4.getZ() + TEXT_3;
            if (this.blockPosList.size() >= 2 && var3 == this.blockPosList.size() - 1) {
               Vec3i var11 = this.blockPosList.get(this.blockPosList.size() - 2);
               var5 = LineGlyphs.lerp(var11.getX() + TEXT_4, var5, var2);
               var7 = LineGlyphs.lerp(var11.getY() + TEXT_5, var7, var2);
               var9 = LineGlyphs.lerp(var11.getZ() + TEXT_6, var9, var2);
            }

            this.positionList.add(new Vec3(var5, var7, var9));
         }
      }

      public int size() {
         return this.blockPosList.size();
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public float getAlpha() {
         float var1 = LineGlyphs.this.medlennayaSpeed.getValue() ? TEXT_7 : 1.0F;
         if (this.enabled) {
            long var4 = System.currentTimeMillis() - this.time2;
            return Math.max(0.0F, 1.0F - (float)var4 * var1 / TEXT_8);
         } else {
            long var2 = System.currentTimeMillis() - this.time;
            return Math.min(1.0F, (float)var2 * var1 / TEXT_9);
         }
      }

      public LineGlyphBatch(Vec3i var2, int var3) {
         this.blockPosList.add(var2);
         this.blockPos = LineGlyphs.this.randomBlockPos();
         this.count7 = var3;
         this.tick11();
      }

      public boolean shouldRender() {
         return this.enabled && this.getAlpha() <= TEXT_10;
      }
   }
}
