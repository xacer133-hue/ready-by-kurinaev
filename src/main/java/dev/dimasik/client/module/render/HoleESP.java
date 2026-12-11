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
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ExplosionUtil;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.HealthHelper;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.IdentifierFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class HoleESP extends Module {
   private static final Direction[] directions = Direction.values();
   private static final int TEXT_110 = 5;
   private static final int TEXT_210 = 48;
   private static final int TEXT_310 = 24;
   private final SliderSetting kolVoLunok;
   private final SliderSetting radius;
   private final ColorSetting blagopriyatnyy;
   private final ColorSetting otritsatelnyy;
   private final SliderSetting kolVoDlya;
   private final List<HoleESP.HoleCandidate> holeCandidateList;
   private int count;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String HOLEESP = "HoleESP";
   private static final String POZITSII_UNDER_CRYSTAL = "Позиции под кристалл и обсидиан";
   private static final String KOL_VO_LUNOK = "Кол-во лунок";
   private static final float TEXT_47 = 20.0F;
   private static final float TEXT_5 = 64.0F;
   private static final String RADIUS = "Радиус";
   private static final float TEXT_6 = 12.0F;
   private static final float TEXT_7 = 4.0F;
   private static final float TEXT_8 = 24.0F;
   private static final String BLAGOPRIYATNYY = "Благоприятный";
   private static final int TEXT_9 = -14090476;
   private static final String OTRITSATELNYY = "Отрицательный";
   private static final int TEXT_10 = -55256;
   private static final String KOL_VO_DLYA = "Кол-во Для обсидиана";
   private static final float TEXT_11 = 3.0F;
   private static final String DIMASIK_HOLE_ESP = "dimasik/hole_esp";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final double TEXT_12 = 0.5;
   private static final double TEXT_13 = 0.5;
   private static final float TEXT_14 = 0.55F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 0.75F;
   private static final float TEXT_17 = 0.05F;
   private static final float TEXT_18 = 0.05F;
   private static final float TEXT_19 = 0.95F;
   private static final float TEXT_20 = 0.95F;
   private static final float TEXT_21 = 0.95F;
   private static final float TEXT_22 = 0.08F;
   private static final float TEXT_23 = 0.92F;
   private static final float TEXT_24 = 0.08F;
   private static final float TEXT_25 = 0.92F;
   private static final float TEXT_26 = 1.12F;
   private static final float TEXT_27 = 0.92F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 0.5F;
   private static final float TEXT_31 = 0.4F;
   private static final float TEXT_32 = 0.32F;
   private static final float TEXT_33 = 0.08F;
   private static final float TEXT_34 = 0.35F;
   private static final float TEXT_35 = 0.88F;
   private static final float TEXT_36 = 0.85F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 0.03F;
   private static final float TEXT_41 = 0.003F;
   private static final float TEXT_42 = 0.01F;
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.5F;
   private static final float TEXT_45 = 0.5F;
   private static final float TEXT_46 = 255.0F;
   private static final String HOLEESP2 = "holeEsp";
   private static final String HOLEESPVERTICES = "holeEspVertices";

   private void render(WorldRenderEvent var1) {
      if (!this.holeCandidateList.isEmpty() && mc.player != null && mc.level != null && mc.gameRenderer != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = mc.gameRenderer.mainCamera().position();
         BufferBuilder var4 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

         for (HoleESP.HoleCandidate var6 : this.holeCandidateList) {
            float var7;
            float var8;
            float var9;
            float var10;
            float var11;
            float var12;
            if (var6.type == HoleESP.HoleType.OBSIDIAN) {
               var7 = var6.pos.getX() + TEXT_17;
               var8 = var6.pos.getY();
               var9 = var6.pos.getZ() + TEXT_18;
               var10 = var6.pos.getX() + TEXT_19;
               var11 = var6.pos.getY() + TEXT_20;
               var12 = var6.pos.getZ() + TEXT_21;
            } else {
               var7 = var6.pos.getX() + TEXT_22;
               var8 = var6.pos.getY() + TEXT_23;
               var9 = var6.pos.getZ() + TEXT_24;
               var10 = var6.pos.getX() + TEXT_25;
               var11 = var6.pos.getY() + TEXT_26;
               var12 = var6.pos.getZ() + TEXT_27;
            }

            float var13 = var10 - var7;
            float var14 = var11 - var8;
            float var15 = var12 - var9;
            float var16 = (var7 + var10) * TEXT_28 - (float)var3.x;
            float var17 = (var8 + var11) * TEXT_29 - (float)var3.y;
            float var18 = (var9 + var12) * TEXT_30 - (float)var3.z;
            int var19 = var6.favorable ? this.blagopriyatnyy.getValue() : this.otritsatelnyy.getValue();
            float var20 = var6.type == HoleESP.HoleType.OBSIDIAN ? TEXT_31 : TEXT_32;
            int var21 = this.scaleAlpha(this.lighten(var19, TEXT_33), var20);
            int var22 = this.scaleAlpha(this.lighten(var19, TEXT_34), TEXT_35);
            var2.pushPose();
            var2.translate(var16, var17, var18);
            Matrix4f var23 = var2.last().pose();
            this.render(var4, var23, var13, var14, var15, var21);
            this.renderHole(var4, var23, var13, var14, var15, var22);
            var2.popPose();
         }

         this.drawMesh(var4);
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private boolean isHole2(MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      boolean var5 = this.isHoleBlock(mc.level.getBlockState(var1.set(var2 + 1, var3, var4)))
         || this.isHoleBlock(mc.level.getBlockState(var1.set(var2 - 1, var3, var4)))
         || this.isHoleBlock(mc.level.getBlockState(var1.set(var2, var3, var4 + 1)))
         || this.isHoleBlock(mc.level.getBlockState(var1.set(var2, var3, var4 - 1)))
         || this.isHoleBlock(mc.level.getBlockState(var1.set(var2, var3 - 1, var4)));
      var1.set(var2, var3, var4);
      return var5;
   }

   private void computeDamage(List<HoleESP.ScoredHole> var1, float var2) {
      if (!var1.isEmpty()) {
         float var3 = 0.0F;
         float var4 = Float.NEGATIVE_INFINITY;

         for (HoleESP.ScoredHole var6 : var1) {
            if (!(var6.score.selfDamage() >= var2 - 1.0F)) {
               var3 = Math.max(var3, var6.score.enemyDamage());
               var4 = Math.max(var4, var6.score.value());
            }
         }

         for (int var13 = 0; var13 < var1.size(); var13++) {
            HoleESP.ScoredHole var14 = (HoleESP.ScoredHole)var1.get(var13);
            HoleESP.HoleEspDamage var7 = var14.score;
            boolean var8 = var7.selfDamage() >= var2 - 1.0F;
            boolean var9 = var7.enemyDamage() < 1.0F;
            boolean var10;
            if (!var8 && !var9 && !(var3 <= 0.0F)) {
               boolean var11 = var7.enemyDamage() >= var3 * TEXT_14;
               boolean var12 = var7.value() >= var4 * TEXT_15 || var7.enemyDamage() >= var7.selfDamage() * TEXT_16;
               var10 = var11 && var12;
            } else {
               var10 = false;
            }

            var1.set(
               var13,
               new HoleESP.ScoredHole(var14.pos, var14.type, new HoleESP.HoleEspDamage(var10, var7.value(), var7.enemyDamage(), var7.selfDamage()))
            );
         }
      }
   }

   private boolean isHoleBlock(BlockState var1) {
      return var1.is(Blocks.OBSIDIAN) || var1.is(Blocks.BEDROCK);
   }

   private void render(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorHelper.toVector4f(var6);
      float var8 = var3 * TEXT_43;
      float var9 = var4 * TEXT_44;
      float var10 = var5 * TEXT_45;
      this.drawQuads(var1, var2, -var8, -var9, var10, -var8, var9, var10, var8, var9, var10, var8, -var9, var10, var7);
      this.drawQuads(var1, var2, var8, -var9, -var10, var8, var9, -var10, -var8, var9, -var10, -var8, -var9, -var10, var7);
      this.drawQuads(var1, var2, -var8, var9, var10, -var8, var9, -var10, var8, var9, -var10, var8, var9, var10, var7);
      this.drawQuads(var1, var2, -var8, -var9, -var10, -var8, -var9, var10, var8, -var9, var10, var8, -var9, -var10, var7);
      this.drawQuads(var1, var2, var8, -var9, var10, var8, var9, var10, var8, var9, -var10, var8, -var9, -var10, var7);
      this.drawQuads(var1, var2, -var8, -var9, -var10, -var8, var9, -var10, -var8, var9, var10, -var8, -var9, var10, var7);
   }

   private boolean hasOffhandItems() {
      return ItemActionUtil.findItemSlotInHotbar(Items.OBSIDIAN) == -1 && ItemActionUtil.findItemSlotInHotbar(Items.END_CRYSTAL) == -1
         ? mc.player.getOffhandItem().is(Items.OBSIDIAN) || mc.player.getOffhandItem().is(Items.END_CRYSTAL)
         : true;
   }

   private void scanArea(
      BlockPos var1,
      int var2,
      int var3,
      Vec3 var4,
      double var5,
      Set<Long> var7,
      List<HoleESP.HoleEntry> var8,
      List<HoleESP.HoleEntry> var9,
      MutableBlockPos var10,
      MutableBlockPos var11
   ) {
      for (int var12 = -var2; var12 <= var2; var12++) {
         for (int var13 = -var3; var13 <= var3; var13++) {
            for (int var14 = -var2; var14 <= var2; var14++) {
               var10.set(var1.getX() + var12, var1.getY() + var13, var1.getZ() + var14);
               long var15 = BlockPos.asLong(var10.getX(), var10.getY(), var10.getZ());
               if (var7.add(var15)) {
                  double var17 = var10.getX() + TEXT_12;
                  double var19 = var10.getY() + 1.0;
                  double var21 = var10.getZ() + TEXT_13;
                  if (!(var4.distanceToSqr(var17, var19, var21) > var5)) {
                     BlockState var23 = mc.level.getBlockState(var10);
                     var11.set(var10.getX(), var10.getY() + 1, var10.getZ());
                     if (this.isHoleBlock(var23)) {
                        if (mc.level.isEmptyBlock(var11)) {
                           var8.add(new HoleESP.HoleEntry(var10.immutable(), new Vec3(var17, var19, var21)));
                        }
                     } else if (var23.canBeReplaced() && mc.level.isEmptyBlock(var11) && this.isHole2(var10) && this.isHole(var10)) {
                        var9.add(new HoleESP.HoleEntry(var10.immutable(), new Vec3(var17, var19, var21)));
                     }
                  }
               }
            }
         }
      }
   }

   public HoleESP() {
      super(HOLEESP, POZITSII_UNDER_CRYSTAL, Category.RENDER);
      this.kolVoLunok = new SliderSetting(KOL_VO_LUNOK, TEXT_47, 1.0F, TEXT_5).setValue4(1.0F);
      this.radius = new SliderSetting(RADIUS, TEXT_6, TEXT_7, TEXT_8).setValue4(1.0F);
      this.blagopriyatnyy = new ColorSetting(BLAGOPRIYATNYY, false, TEXT_9);
      this.otritsatelnyy = new ColorSetting(OTRITSATELNYY, false, TEXT_10);
      this.kolVoDlya = new SliderSetting(KOL_VO_DLYA, 2.0F, 1.0F, TEXT_11).setValue4(1.0F);
      this.holeCandidateList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HOLE_ESP)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.eventListener = this::onTick;
      this.eventListener2 = this::render;
      this.addSettings(this.kolVoLunok, this.radius, this.blagopriyatnyy, this.otritsatelnyy, this.kolVoDlya);
   }

   private void drawMesh(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            if (var5 > 0) {
               AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
               GpuBuffer var7 = var6.getBuffer(var5);
               IndexType var8 = var6.type();
               var3 = RenderSystem.getDevice().createBuffer(() -> HOLEESPVERTICES, 32, var2.vertexBuffer());
               CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               RenderPass var11 = var9.createRenderPass(
                  () -> HOLEESP2, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var11);
                  var11.setPipeline(this.pipeline);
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

               return;
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private void renderTranslated(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.render(var1, new Matrix4f(var2).translate(var3, var4, var5), var6, var7, var8, var9);
   }

   @Override
   public void onDisable() {
      this.holeCandidateList.clear();
      this.count = 0;
   }

   private int packColor(int var1, int var2, int var3, int var4) {
      return var4 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   private int scaleAlpha(int var1, float var2) {
      return this.packColor(
         ColorHelper.getRed(var1),
         ColorHelper.getGreen(var1),
         ColorHelper.getBlue(var1),
         Math.round(TEXT_46 * Mth.clamp(var2, 0.0F, 1.0F))
      );
   }

   private List<LivingEntity> findTargets() {
      ArrayList<LivingEntity> var1 = new ArrayList<>(4);
      ArrayList<LivingEntity> var2 = new ArrayList<>(2);
      float var3 = this.radius.getValue() + 2.0F;

      for (Player var5 : mc.level.players()) {
         if (var5 != mc.player
            && var5.isAlive()
            && !var5.isSpectator()
            && !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiBot().playerList.contains(var5)
            && !(var5.distanceTo(mc.player) > var3)) {
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var5.getName().getString())) {
               var2.add(var5);
            } else {
               var1.add(var5);
            }
         }
      }

      ArrayList<LivingEntity> var6 = var1.isEmpty() ? var2 : var1;
      var6.sort(Comparator.comparingDouble(var0 -> var0.distanceToSqr(mc.player)));
      return var6.size() > 2 ? var6.subList(0, 2) : var6;
   }

   private void renderHole(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 * TEXT_37;
      float var8 = var4 * TEXT_38;
      float var9 = var5 * TEXT_39;
      float var10 = Mth.clamp(Math.min(var3, var5) * TEXT_40, TEXT_41, TEXT_42);

      for (int var11 = -1; var11 <= 1; var11 += 2) {
         for (int var12 = -1; var12 <= 1; var12 += 2) {
            this.renderTranslated(var1, var2, 0.0F, var11 * var8, var12 * var9, var3 + var10, var10, var10, var6);
         }
      }

      for (int var13 = -1; var13 <= 1; var13 += 2) {
         for (int var15 = -1; var15 <= 1; var15 += 2) {
            this.renderTranslated(var1, var2, var13 * var7, 0.0F, var15 * var9, var10, var4 + var10, var10, var6);
         }
      }

      for (int var14 = -1; var14 <= 1; var14 += 2) {
         for (int var16 = -1; var16 <= 1; var16 += 2) {
            this.renderTranslated(var1, var2, var14 * var7, var16 * var8, 0.0F, var10, var10, var5 + var10, var6);
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player == null || mc.level == null) {
         this.holeCandidateList.clear();
      } else if (!this.hasOffhandItems()) {
         this.holeCandidateList.clear();
      } else if (++this.count % 5 == 0) {
         List var2 = this.findTargets();
         LivingEntity var3 = var2.isEmpty() ? null : (LivingEntity)var2.getFirst();
         BlockPos var4 = mc.player.blockPosition();
         int var5 = Math.min(Math.round(this.radius.getValue()), 16);
         double var6 = this.radius.getValue() * this.radius.getValue();
         Vec3 var8 = mc.player.getEyePosition();
         float var9 = HealthHelper.getEntityHealth(mc.player);
         ArrayList<HoleESP.HoleEntry> var10 = new ArrayList<>();
         ArrayList<HoleESP.HoleEntry> var11 = new ArrayList<>();
         HashSet var12 = new HashSet();
         MutableBlockPos var13 = new MutableBlockPos();
         MutableBlockPos var14 = new MutableBlockPos();
         this.scanArea(var4, var5, 3, var8, var6, var12, var10, var11, var13, var14);
         if (var3 != null) {
            this.scanArea(var3.blockPosition(), 5, 2, var8, var6, var12, var10, var11, var13, var14);
         }

         Vec3 var15 = var3 != null ? var3.position() : mc.player.position();
         var10.sort(Comparator.comparingDouble(var1x -> var15.distanceToSqr(var1x.crystalCenter)));
         var11.sort(Comparator.comparingDouble(var1x -> var15.distanceToSqr(var1x.crystalCenter)));
         List<HoleESP.ScoredHole> var16 = this.scoreHoles(var10, HoleESP.HoleType.CRYSTAL, var2, 48);
         List<HoleESP.ScoredHole> var17 = this.scoreHoles(var11, HoleESP.HoleType.OBSIDIAN, var2, 24);
         this.computeDamage(var16, var9);
         this.computeDamage(var17, var9);
         var16.sort(
            Comparator.<HoleESP.ScoredHole, Boolean>comparing(var0 -> !var0.score.favorable())
               .thenComparing(var0 -> -var0.score.enemyDamage())
               .thenComparing(var0 -> -var0.score.value())
         );
         var17.sort(Comparator.<HoleESP.ScoredHole, Float>comparing(var0 -> -var0.score.enemyDamage()).thenComparing(var0 -> -var0.score.value()));
         ArrayList var18 = new ArrayList();
         HashSet var19 = new HashSet();
         int var20 = Math.round(this.kolVoLunok.getValue());

         for (HoleESP.ScoredHole var22 : var16) {
            if (var18.size() >= var20) {
               break;
            }

            if (var19.add(var22.pos)) {
               var18.add(new HoleESP.HoleCandidate(var22.pos, HoleESP.HoleType.CRYSTAL, var22.score.favorable()));
            }
         }

         int var25 = Math.round(this.kolVoDlya.getValue());
         int var26 = 0;

         for (HoleESP.ScoredHole var24 : var17) {
            if (var26 >= var25) {
               break;
            }

            if (var19.add(var24.pos)) {
               var18.add(new HoleESP.HoleCandidate(var24.pos, HoleESP.HoleType.OBSIDIAN, var24.score.favorable()));
               var26++;
            }
         }

         this.holeCandidateList.clear();
         this.holeCandidateList.addAll(var18);
      }
   }

   private void drawQuads(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      Vector4f var15
   ) {
      this.addVertex(var1, var2, var3, var4, var5, var15);
      this.addVertex(var1, var2, var6, var7, var8, var15);
      this.addVertex(var1, var2, var9, var10, var11, var15);
      this.addVertex(var1, var2, var12, var13, var14, var15);
   }

   private HoleESP.HoleEspDamage computeDamage(Vec3 var1, List<LivingEntity> var2) {
      float var3 = ExplosionUtil.getExposure(var1, mc.player);
      float var4 = 0.0F;
      int var5 = Math.min(var2.size(), 2);

      for (int var6 = 0; var6 < var5; var6++) {
         var4 = Math.max(var4, ExplosionUtil.getExposure(var1, (Entity)var2.get(var6)));
      }

      return new HoleESP.HoleEspDamage(false, var4 - var3 * TEXT_36, var4, var3);
   }

   private List<HoleESP.ScoredHole> scoreHoles(List<HoleESP.HoleEntry> var1, HoleESP.HoleType var2, List<LivingEntity> var3, int var4) {
      ArrayList var5 = new ArrayList(Math.min(var1.size(), var4));
      int var6 = Math.min(var1.size(), var4);

      for (int var7 = 0; var7 < var6; var7++) {
         HoleESP.HoleEntry var8 = (HoleESP.HoleEntry)var1.get(var7);
         var5.add(new HoleESP.ScoredHole(var8.pos, var2, this.computeDamage(var8.crystalCenter, var3)));
      }

      return var5;
   }

   private int lighten(int var1, float var2) {
      return this.packColor(
         Math.round(Mth.lerpInt(var2, ColorHelper.getRed(var1), 255)),
         Math.round(Mth.lerpInt(var2, ColorHelper.getGreen(var1), 255)),
         Math.round(Mth.lerpInt(var2, ColorHelper.getBlue(var1), 255)),
         255
      );
   }

   private boolean isHole(MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();

      for (Direction var8 : directions) {
         BlockState var9 = mc.level.getBlockState(var1.set(var2 + var8.getStepX(), var3 + var8.getStepY(), var4 + var8.getStepZ()));
         if (!var9.canBeReplaced() && !var9.getCollisionShape(mc.level, var1).isEmpty()) {
            var1.set(var2, var3, var4);
            return true;
         }
      }

      var1.set(var2, var3, var4);
      return false;
   }

   private record HoleCandidate(BlockPos pos, HoleESP.HoleType type, boolean favorable) {
   }

   private record HoleEntry(BlockPos pos, Vec3 crystalCenter) {
   }

   private enum HoleType {
      CRYSTAL,
      OBSIDIAN;
   }

   private record HoleEspDamage(boolean favorable, float value, float enemyDamage, float selfDamage) {
   }

   private record ScoredHole(BlockPos pos, HoleESP.HoleType type, HoleESP.HoleEspDamage score) {
   }
}
