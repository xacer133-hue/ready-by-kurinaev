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
import com.mojang.math.Axis;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.GeometryBatch;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.mixin.RenderTypeMixin;
import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;

public class GhostHit extends Module {
   private final SubmitNodeStorage submitNodeStorage = new SubmitNodeStorage();
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(GhostHit.DIMASIK, GhostHit.IMAGES_TARGETESP_GLOW);
   private static final int TEXT_110 = 65280;
   private static final long TEXT_210 = 2000000000L;
   private static final RenderPipeline pipeline = PipelineBuilder.create(RenderPipelines.ENTITY_SNIPPET)
      .withLocation(GhostHit.DIMASIK_GHOST_HIT2)
      .withShaderDefine(GhostHit.ALPHA_CUTOUT, GhostHit.TEXT_95)
      .addShaderDefine(GhostHit.PER_FACE_LIGHTING)
      .withSampler(GhostHit.SAMPLER1)
      .withBlend(BlendFunction.TRANSLUCENT)
      .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
      .setEnabled(false)
      .withCull(false)
      .build2();
   private static final Map<Identifier, RenderType> map = new HashMap<>();
   private static boolean enabled22;
   private static int count3 = GhostHit.TEXT_96;
   private static final Map<AvatarRenderState, Float> map2 = Collections.synchronizedMap(new IdentityHashMap<>());
   private final SliderSetting timeHealth;
   private final SliderSetting heightPodema;
   private final SliderSetting opacity;
   private final SliderSetting glow;
   private final SliderSetting sizeSvecheniya;
   private final CheckboxSetting glowKrayam;
   private final SliderSetting rezkostKraev;
   private final CheckboxSetting iskry;
   private final SliderSetting kolVoIskr;
   private final SliderSetting maxPrizrakov;
   private final CheckboxSetting totem;
   private final CheckboxSetting raduzhnoeGlow;
   private final CheckboxSetting colorTemy;
   private final ColorSetting color;
   private final CopyOnWriteArrayList<GhostHit.GhostHitInstance> ghostHitInstanceList;
   private int count4;
   private final RenderPipeline pipeline2;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<WorldRenderEvent> eventListener3;
   private static final String GHOSTHIT = "GhostHit";
   private static final String GHOST_TARGET_PRI = "Призрак цели при ударе и тотеме";
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_310 = 1450.0F;
   private static final float TEXT_410 = 300.0F;
   private static final float TEXT_5 = 4000.0F;
   private static final float TEXT_6 = 10.0F;
   private static final String HEIGHT_PODEMA = "Высота подъёма";
   private static final float TEXT_7 = 1.85F;
   private static final float TEXT_8 = 5.0F;
   private static final float TEXT_9 = 0.05F;
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_10 = 0.55F;
   private static final float TEXT_11 = 0.05F;
   private static final float TEXT_12 = 0.01F;
   private static final String GLOW = "Свечение";
   private static final float TEXT_13 = 0.05F;
   private static final String SIZE_SVECHENIYA = "Размер свечения";
   private static final float TEXT_14 = 1.15F;
   private static final float TEXT_15 = 0.4F;
   private static final float TEXT_16 = 2.5F;
   private static final float TEXT_17 = 0.05F;
   private static final String GLOW_KRAYAM = "Свечение по краям";
   private static final String REZKOST_KRAEV = "Резкость краёв";
   private static final float TEXT_18 = 2.5F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 6.0F;
   private static final float TEXT_21 = 0.1F;
   private static final String ISKRY = "Искры";
   private static final String KOL_VO_ISKR = "Кол-во искр";
   private static final float TEXT_22 = 14.0F;
   private static final float TEXT_23 = 40.0F;
   private static final String MAX_PRIZRAKOV = "Макс. призраков";
   private static final float TEXT_24 = 7.0F;
   private static final float TEXT_25 = 20.0F;
   private static final String TOTEM = "Тотем";
   private static final String RADUZHNOE_GLOW = "Радужное свечение";
   private static final String COLOR_TEMY = "Цвет темы";
   private static final String COLOR = "Цвет";
   private static final int TEXT_26 = -10962689;
   private static final String DIMASIK_GHOST_HIT = "dimasik/ghost_hit";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final long TEXT_27 = 2000000000L;
   private static final float TEXT_28 = 1000000.0F;
   private static final int TEXT_29 = 15728880;
   private static final float TEXT_30 = 1.35F;
   private static final float TEXT_31 = 0.01F;
   private static final float value2 = 1.0E9F;
   private static final int TEXT_32 = 16777215;
   private static final float TEXT_33 = 0.14F;
   private static final float TEXT_34 = 0.82F;
   private static final float TEXT_35 = 0.18F;
   private static final float TEXT_36 = 3.2F;
   private static final double TEXT_37 = 0.9;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 0.01F;
   private static final float TEXT_40 = 0.85F;
   private static final float TEXT_41 = 0.15F;
   private static final float TEXT_42 = 3.4F;
   private static final float TEXT_43 = 3.1F;
   private static final float TEXT_44 = 5.2F;
   private static final float TEXT_45 = 0.18F;
   private static final float TEXT_46 = 1.7F;
   private static final float TEXT_47 = 2.9F;
   private static final float TEXT_48 = 0.35F;
   private static final double TEXT_49 = 0.95;
   private static final double TEXT_50 = 0.18;
   private static final float TEXT_51 = 0.94F;
   private static final float TEXT_52 = 0.06F;
   private static final float TEXT_53 = 5.2F;
   private static final float TEXT_54 = 1.15F;
   private static final float TEXT_55 = 0.55F;
   private static final float TEXT_56 = 0.18F;
   private static final float TEXT_57 = 0.55F;
   private static final float TEXT_58 = 0.28F;
   private static final float TEXT_59 = 0.09F;
   private static final int TEXT_60 = 65382;
   private static final float TEXT_61 = 0.9F;
   private static final float TEXT_62 = 1.15F;
   private static final float TEXT_63 = 0.34F;
   private static final float TEXT_64 = 0.11F;
   private static final float TEXT_65 = 0.28F;
   private static final float TEXT_66 = 0.65F;
   private static final float TEXT_67 = 0.075F;
   private static final int TEXT_68 = 65348;
   private static final double amount = Math.PI * 2;
   private static final double TEXT_69 = 0.025;
   private static final long TEXT_70 = 9176L;
   private static final float TEXT_71 = 0.4F;
   private static final float TEXT_72 = 0.5F;
   private static final double amount2 = Math.PI;
   private static final double TEXT_73 = 2.0;
   private static final double TEXT_74 = 0.25;
   private static final double TEXT_75 = 0.45;
   private static final double TEXT_76 = 2.5;
   private static final double TEXT_77 = 0.12;
   private static final float TEXT_78 = 0.02F;
   private static final double TEXT_79 = 0.1;
   private static final double TEXT_80 = 2.1;
   private static final double TEXT_81 = 0.1;
   private static final double TEXT_82 = 0.1;
   private static final float TEXT_83 = 1.1F;
   private static final float TEXT_84 = 0.5F;
   private static final float TEXT_85 = 0.5F;
   private static final String SAMPLER02 = "Sampler0";
   private static final float value3 = 1.0E9F;
   private static final float TEXT_86 = 0.08F;
   private static final int TEXT_87 = 65280;
   private static final long TEXT_88 = 8000000L;
   private static final long TEXT_89 = 40L;
   private static final long TEXT_90 = 360L;
   private static final float TEXT_91 = 360.0F;
   private static final int TEXT_92 = 16777215;
   private static final int TEXT_93 = 16777215;
   private static final float TEXT_94 = -1.0F;
   private static final String GHOSTHIT2 = "ghostHit";
   private static final String GHOSTHITVERTICES = "ghostHitVertices";
   private static final String GHOST_HIT_MODEL = "ghost_hit_model";
   private static final String SAMPLER03 = "Sampler0";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_TARGETESP_GLOW = "images/targetesp/glow.png";
   private static final String DIMASIK_GHOST_HIT2 = "dimasik/ghost_hit_model";
   private static final String ALPHA_CUTOUT = "ALPHA_CUTOUT";
   private static final float TEXT_95 = 0.1F;
   private static final String PER_FACE_LIGHTING = "PER_FACE_LIGHTING";
   private static final String SAMPLER1 = "Sampler1";
   private static final int TEXT_96 = 654311423;

   public static float getAlpha(AvatarRenderState var0) {
      Float var1 = map2.get(var0);
      return var1 == null ? TEXT_94 : var1;
   }

   private void removeInstance(int var1) {
      for (GhostHit.GhostHitInstance var3 : this.ghostHitInstanceList) {
         if (var3.count2 == var1) {
            this.removeInstance(var3);
         }
      }
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (this.isEnabled() && this.totem.getValue() && mc.level != null) {
         if (var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
            if (var2.getEventId() == 35) {
               if (var2.getEntity(mc.level) instanceof AbstractClientPlayer var4 && var4 != mc.player) {
                  mc.execute(() -> {
                     if (this.isEnabled() && this.totem.getValue() && mc.level != null) {
                        if (var4.level() == mc.level && var4.isAlive()) {
                           this.removeInstance(var4.getId());
                           this.captureGhost(var4, true);
                        }
                     }
                  });
               }
            }
         }
      }
   }

   private float getProgress(GhostHit.GhostHitInstance var1, long var2) {
      return (float)(var2 - var1.time) / value3;
   }

   private int render(
      BufferBuilder var1, PoseStack var2, GhostHit.GhostHitInstance var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      float var11 = this.glow.getValue();
      float var12 = this.sizeSvecheniya.getValue();
      float var13 = TEXT_40 + TEXT_41 * Mth.sin(var9 * TEXT_42 + var3.count);
      double var14 = var3.position.x - var4.x;
      double var16 = var3.position.y + var7 + 1.0 - var4.y;
      double var18 = var3.position.z - var4.z;
      int var20 = 0;
      var20 += this.renderBillboard(
         var1,
         var2,
         var14,
         var16,
         var18,
         TEXT_43 * var12 * var13,
         TEXT_44 * var12 * var13,
         0.0F,
         var5,
         var6,
         ColorHelper.withAlpha(var10, Mth.clamp(var11 * var8 * TEXT_45, 0.0F, 1.0F))
      );
      return var20
         + this.renderBillboard(
            var1,
            var2,
            var14,
            var16,
            var18,
            TEXT_46 * var12 * var13,
            TEXT_47 * var12 * var13,
            0.0F,
            var5,
            var6,
            ColorHelper.withAlpha(var10, Mth.clamp(var11 * var8 * TEXT_48, 0.0F, 1.0F))
         );
   }

   private void render(
      GhostHit.GhostHitInstance var1,
      EntityRenderDispatcher var2,
      LevelRenderState var3,
      SubmitNodeCollector var4,
      PoseStack var5,
      Vec3 var6,
      Vec3 var7,
      float var8,
      int var9
   ) {
      if (var9 >>> 24 != 0) {
         var1.avatarRenderState.scale = var8;
         count3 = var9;
         enabled22 = true;

         try {
            var2.submit(var1.avatarRenderState, var3.cameraRenderState, var6.x - var7.x, var6.y - var7.y, var6.z - var7.z, var5, var4);
         } finally {
            enabled22 = false;
         }
      }
   }

   private void captureGhost(AbstractClientPlayer var1, boolean var2) {
      float var3 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      if (mc.getEntityRenderDispatcher().extractEntity(var1, var3) instanceof AvatarRenderState var5) {
         this.hideEntity(var5);
         GhostHit.GhostHitInstance var6 = new GhostHit.GhostHitInstance(
            var5,
            new Vec3(var5.x, var5.y, var5.z),
            System.nanoTime(),
            var5.scale,
            mc.level,
            this.count4++,
            var1.getId(),
            var2,
            var2 ? TEXT_27 : (long)(this.timeHealth.getValue() * TEXT_28)
         );
         this.ghostHitInstanceList.add(var6);
         map2.put(var5, 0.0F);
         this.trimInstances();
      }
   }

   private void trimInstances() {
      int var1 = Math.round(this.maxPrizrakov.getValue());

      while (this.ghostHitInstanceList.size() > var1) {
         GhostHit.GhostHitInstance var2 = this.ghostHitInstanceList.get(0);
         this.ghostHitInstanceList.remove(var2);
         map2.remove(var2.avatarRenderState);
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.level != null && !this.ghostHitInstanceList.isEmpty() && !Rain.getEnabled6()) {
         this.renderGhosts(var1.getMatrix2());
         boolean var2 = this.glow.getValue() > 0.0F;
         boolean var3 = this.iskry.getValue();
         boolean var4 = false;

         for (GhostHit.GhostHitInstance var6 : this.ghostHitInstanceList) {
            if (var6.enabled) {
               var4 = true;
               break;
            }
         }

         if (var2 || var3 || var4) {
            long var19 = System.nanoTime();
            Vec3 var7 = mc.gameRenderer.mainCamera().position();
            float var8 = mc.gameRenderer.mainCamera().yRot();
            float var9 = mc.gameRenderer.mainCamera().xRot();
            BufferBuilder var10 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var11 = 0;

            for (GhostHit.GhostHitInstance var13 : this.ghostHitInstanceList) {
               if (var13.level == mc.level) {
                  float var14 = (float)(var19 - var13.time) / (float)var13.time2;
                  if (!(var14 >= 1.0F)) {
                     float var15 = this.easeOut2(var14);
                     if (!(var15 <= TEXT_39)) {
                        float var16 = this.easeOut(var14);
                        float var17 = this.getProgress(var13, var19);
                        int var18 = this.getColor(var13, var19);
                        if (var2) {
                           var11 += this.render(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }

                        if (var3) {
                           var11 += this.renderSparks(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }

                        if (var13.enabled) {
                           var11 += this.renderGhost(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }
                     }
                  }
               }
            }

            this.uploadMesh(var10, var11);
         }
      }
   }

   private void renderGhosts(Matrix4f var1) {
      GeometryBatch.GeometryBatchImpl var2 = GeometryBatch.getImpl();
      var2.flush();
      Matrix4fStack var3 = RenderSystem.getModelViewStack();
      var3.pushMatrix();

      try {
         var3.mul(var1);
         this.render(new PoseStack(), mc.gameRenderer.gameRenderState().levelRenderState, this.submitNodeStorage, mc.getEntityRenderDispatcher());
         mc.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.submitNodeStorage);
         var2.flush();
      } finally {
         var3.popMatrix();
      }
   }

   private int renderBillboard(
      BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, int var14
   ) {
      if (var14 >>> 24 <= 1) {
         return 0;
      }

      Vector4f var15 = ColorHelper.toVector4f(var14);
      float var16 = var9 * TEXT_84;
      float var17 = var10 * TEXT_85;
      var2.pushPose();
      var2.translate(var3, var5, var7);
      var2.mulPose(Axis.YP.rotationDegrees(-var12));
      var2.mulPose(Axis.XP.rotationDegrees(var13));
      var2.mulPose(Axis.ZP.rotationDegrees(var11));
      Matrix4f var18 = var2.last().pose();
      this.addVertex(var1, var18, -var16, -var17, 0.0F, 0.0F, 0.0F, var15);
      this.addVertex(var1, var18, -var16, var17, 0.0F, 0.0F, 1.0F, var15);
      this.addVertex(var1, var18, var16, var17, 0.0F, 1.0F, 1.0F, var15);
      this.addVertex(var1, var18, var16, -var17, 0.0F, 1.0F, 0.0F, var15);
      var2.popPose();
      return 4;
   }

   public static RenderType getRenderType(Identifier var0) {
      return map.computeIfAbsent(
         var0,
         var0x -> RenderTypeMixin.create(
            GHOST_HIT_MODEL, RenderSetup.builder(pipeline).withTexture(SAMPLER03, var0x).useLightmap().useOverlay().sortOnUpload().createRenderSetup()
         )
      );
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   @Override
   public void onEnable() {
      this.clear();
   }

   public static boolean hasGhost(AvatarRenderState var0) {
      return map2.containsKey(var0);
   }

   private void uploadMesh(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> GHOSTHITVERTICES, 32, var3.vertexBuffer());
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = mc.getTextureManager().getTexture(identifier);
               RenderPass var13 = var11.createRenderPass(
                  () -> GHOSTHIT2, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(this.pipeline2);
                  var13.bindTexture(SAMPLER02, var12.getTextureView(), var12.getSampler());
                  var13.setVertexBuffer(0, var4.slice());
                  var13.setIndexBuffer(var8, var9);
                  var13.drawIndexed(var6, 1, 0, 0, 0);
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
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   private int renderRing(
      BufferBuilder var1,
      PoseStack var2,
      GhostHit.GhostHitInstance var3,
      Vec3 var4,
      float var5,
      float var6,
      double var7,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      float var14
   ) {
      int var15 = 0;

      for (int var16 = 0; var16 < var12; var16++) {
         double var17 = var10 + var16 * (amount / var12);
         double var19 = var3.position.x + Math.cos(var17) * var9 - var4.x;
         double var21 = var7 + Math.sin(var17) * TEXT_69 - var4.y;
         double var23 = var3.position.z + Math.sin(var17) * var9 - var4.z;
         var15 += this.renderBillboard(var1, var2, var19, var21, var23, var11, var11, 0.0F, var5, var6, ColorHelper.withAlpha(var13, var14));
      }

      return var15;
   }

   private float easeOut(float var1) {
      float var2 = 1.0F - var1;
      return this.heightPodema.getValue() * (1.0F - var2 * var2 * var2);
   }

   public GhostHit() {
      super(GHOSTHIT, GHOST_TARGET_PRI, Category.RENDER);
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_310, TEXT_410, TEXT_5).setValue4(TEXT_6);
      this.heightPodema = new SliderSetting(HEIGHT_PODEMA, TEXT_7, 0.0F, TEXT_8).setValue4(TEXT_9);
      this.opacity = new SliderSetting(OPACITY, TEXT_10, TEXT_11, 1.0F).setValue4(TEXT_12);
      this.glow = new SliderSetting(GLOW, 1.0F, 0.0F, 2.0F).setValue4(TEXT_13);
      this.sizeSvecheniya = new SliderSetting(SIZE_SVECHENIYA, TEXT_14, TEXT_15, TEXT_16).setValue4(TEXT_17).visibleWhen(() -> this.glow.getValue() > 0.0F);
      this.glowKrayam = new CheckboxSetting(GLOW_KRAYAM, true);
      this.rezkostKraev = new SliderSetting(REZKOST_KRAEV, TEXT_18, TEXT_19, TEXT_20).setValue4(TEXT_21).visibleWhen(() -> this.glowKrayam.getValue());
      this.iskry = new CheckboxSetting(ISKRY, true);
      this.kolVoIskr = new SliderSetting(KOL_VO_ISKR, TEXT_22, 2.0F, TEXT_23).setValue4(1.0F).visibleWhen(() -> this.iskry.getValue());
      this.maxPrizrakov = new SliderSetting(MAX_PRIZRAKOV, TEXT_24, 1.0F, TEXT_25).setValue4(1.0F);
      this.totem = new CheckboxSetting(TOTEM, true);
      this.raduzhnoeGlow = new CheckboxSetting(RADUZHNOE_GLOW, false);
      this.colorTemy = new CheckboxSetting(COLOR_TEMY, true).visibleWhen(() -> !this.raduzhnoeGlow.getValue());
      this.color = new ColorSetting(COLOR, false, TEXT_26).visibleWhen(() -> !this.raduzhnoeGlow.getValue() && !this.colorTemy.getValue());
      this.ghostHitInstanceList = new CopyOnWriteArrayList<>();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_GHOST_HIT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.eventListener = this::handleInteract;
      this.eventListener2 = this::handlePacket;
      this.eventListener3 = this::onWorldRender;
      this.addSettings(
         this.timeHealth,
         this.heightPodema,
         this.opacity,
         this.glow,
         this.sizeSvecheniya,
         this.glowKrayam,
         this.rezkostKraev,
         this.iskry,
         this.kolVoIskr,
         this.maxPrizrakov,
         this.totem,
         this.raduzhnoeGlow,
         this.colorTemy,
         this.color
      );
   }

   private void handleInteract(InteractEvent var1) {
      if (this.isEnabled() && mc.level != null && var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof AbstractClientPlayer var2 && var2.isAlive()) {
            this.captureGhost(var2, false);
         }
      }
   }

   private void hideEntity(AvatarRenderState var1) {
      var1.isInvisible = true;
      var1.isInvisibleToPlayer = false;
      var1.displayFireAnimation = false;
      var1.outlineColor = 0;
      var1.nameTag = null;
      var1.nameTagAttachment = null;
      var1.scoreText = null;
      var1.leashStates = null;
      var1.shadowPieces.clear();
      var1.arrowCount = 0;
      var1.stingerCount = 0;
      var1.showHat = false;
      var1.showJacket = false;
      var1.showLeftPants = false;
      var1.showRightPants = false;
      var1.showLeftSleeve = false;
      var1.showRightSleeve = false;
      var1.showCape = false;
      var1.showExtraEars = false;
      var1.parrotOnLeftShoulder = null;
      var1.parrotOnRightShoulder = null;
      var1.headEquipment = ItemStack.EMPTY;
      var1.chestEquipment = ItemStack.EMPTY;
      var1.legsEquipment = ItemStack.EMPTY;
      var1.feetEquipment = ItemStack.EMPTY;
      var1.leftHandItemStack = ItemStack.EMPTY;
      var1.rightHandItemStack = ItemStack.EMPTY;
      var1.headItem.clear();
      var1.leftHandItemState.clear();
      var1.rightHandItemState.clear();
      var1.heldOnHead.clear();
      var1.lightCoords = TEXT_29;
      var1.isPassenger = false;
      var1.isAutoSpinAttack = false;
      var1.attackTime = 0.0F;
   }

   private float easeOut2(float var1) {
      float var2 = Mth.clamp(var1 / TEXT_86, 0.0F, 1.0F);
      float var3 = 1.0F - var1;
      return var2 * var3 * var3;
   }

   private int renderGhost(
      BufferBuilder var1, PoseStack var2, GhostHit.GhostHitInstance var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      double var11 = var3.position.y + var7 + var3.avatarRenderState.boundingBoxHeight * TEXT_49 + TEXT_50;
      double var13 = var3.position.x - var4.x;
      double var15 = var11 - var4.y;
      double var17 = var3.position.z - var4.z;
      float var19 = TEXT_51 + TEXT_52 * Mth.sin(var9 * TEXT_53 + var3.count);
      float var20 = Mth.clamp(var8 * TEXT_54, 0.0F, 1.0F);
      int var21 = 0;
      var21 += this.renderBillboard(
         var1,
         var2,
         var13,
         var15,
         var17,
         TEXT_55 * var19,
         TEXT_56 * var19,
         0.0F,
         var5,
         var6,
         ColorHelper.withAlpha(var10, Mth.clamp(var8 * TEXT_57, 0.0F, 1.0F))
      );
      var21 += this.renderBillboard(
         var1,
         var2,
         var13,
         var15,
         var17,
         TEXT_58 * var19,
         TEXT_59 * var19,
         0.0F,
         var5,
         var6,
         ColorHelper.withAlpha(TEXT_60, Mth.clamp(var8 * TEXT_61, 0.0F, 1.0F))
      );
      byte var22 = 32;
      float var23 = var9 * TEXT_62;
      var21 += this.renderRing(var1, var2, var3, var4, var5, var6, var11, TEXT_63, var23, TEXT_64, var22, var10, var20);
      return var21 + this.renderRing(var1, var2, var3, var4, var5, var6, var11, TEXT_65, -var23 * TEXT_66, TEXT_67, var22, TEXT_68, var20);
   }

   private void render(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3, EntityRenderDispatcher var4) {
      if (mc.level != null && !this.ghostHitInstanceList.isEmpty()) {
         long var5 = System.nanoTime();
         Vec3 var7 = var2.cameraRenderState.pos;

         for (GhostHit.GhostHitInstance var9 : this.ghostHitInstanceList) {
            if (var9.level != mc.level) {
               this.removeInstance(var9);
            } else {
               float var10 = (float)(var5 - var9.time) / (float)var9.time2;
               if (var10 >= 1.0F) {
                  this.removeInstance(var9);
               } else {
                  float var11 = (var9.enabled ? Math.min(1.0F, this.opacity.getValue() * TEXT_30) : this.opacity.getValue()) * this.easeOut2(var10);
                  if (!(var11 <= TEXT_31)) {
                     Vec3 var12 = var9.position.add(0.0, this.easeOut(var10), 0.0);
                     map2.put(var9.avatarRenderState, (float)(var5 - var9.time) / value2);
                     int var13 = var9.enabled ? this.getColor(var9, var5) : TEXT_32;
                     if (this.glowKrayam.getValue()) {
                        float var14 = TEXT_33 / this.rezkostKraev.getValue();
                        float var15 = TEXT_34 + TEXT_35 * Mth.sin(this.getProgress(var9, var5) * TEXT_36 + var9.count);
                        this.render(
                           var9,
                           var4,
                           var2,
                           var3,
                           var1,
                           var12.subtract(0.0, var14 * TEXT_37, 0.0),
                           var7,
                           var9.value * (1.0F + var14),
                           ColorHelper.withAlpha(this.getColor(var9, var5), var11 * TEXT_38 * var15)
                        );
                     }

                     this.render(var9, var4, var2, var3, var1, var12, var7, var9.value, ColorHelper.withAlpha(var13, var11));
                  }
               }
            }
         }
      }
   }

   private void clear() {
      this.ghostHitInstanceList.clear();
      map2.clear();
      map.clear();
   }

   public static int overrideCount(int var0) {
      return enabled22 ? count3 : var0;
   }

   private int renderSparks(
      BufferBuilder var1, PoseStack var2, GhostHit.GhostHitInstance var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      int var11 = Math.round(this.kolVoIskr.getValue());
      Random var12 = new Random(var3.count * TEXT_70 + 1L);
      int var13 = 0;

      for (int var14 = 0; var14 < var11; var14++) {
         float var15 = var12.nextFloat();
         float var16 = (var9 * (TEXT_71 + var12.nextFloat() * TEXT_72) + var15) % 1.0F;
         double var17 = var12.nextFloat() * amount2 * TEXT_73;
         double var19 = TEXT_74 + var12.nextFloat() * TEXT_75;
         double var21 = Math.sin(var9 * TEXT_76 + var14) * TEXT_77;
         float var23 = (1.0F - var16) * var8;
         if (!(var23 <= TEXT_78)) {
            double var24 = var3.position.x + Math.cos(var17) * var19 + var21 - var4.x;
            double var26 = var3.position.y + TEXT_79 + var16 * (var7 + TEXT_80) - var4.y;
            double var28 = var3.position.z + Math.sin(var17) * var19 - var4.z;
            float var30 = (float)(TEXT_81 + TEXT_82 * (1.0F - var16));
            var13 += this.renderBillboard(
               var1, var2, var24, var26, var28, var30, var30, 0.0F, var5, var6, ColorHelper.withAlpha(var10, Mth.clamp(var23 * TEXT_83, 0.0F, 1.0F))
            );
         }
      }

      return var13;
   }

   private int getColor(GhostHit.GhostHitInstance var1, long var2) {
      if (var1.enabled) {
         return TEXT_87;
      } else if (this.raduzhnoeGlow.getValue()) {
         float var4 = (float)((var2 / TEXT_88 + var1.count * TEXT_89) % TEXT_90) / TEXT_91;
         return Color.HSBtoRGB(var4, 1.0F, 1.0F) & TEXT_92;
      } else {
         return (this.colorTemy.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue()) & TEXT_93;
      }
   }

   @Override
   public void onDisable() {
      this.clear();
      enabled22 = false;
   }

   private void removeInstance(GhostHit.GhostHitInstance var1) {
      this.ghostHitInstanceList.remove(var1);
      map2.remove(var1.avatarRenderState);
   }

   private static final class GhostHitInstance {
      public final AvatarRenderState avatarRenderState;
      public final Vec3 position;
      public final long time;
      public final float value;
      public final ClientLevel level;
      public final int count;
      public final int count2;
      public final boolean enabled;
      public final long time2;

      public GhostHitInstance(AvatarRenderState var1, Vec3 var2, long var3, float var5, ClientLevel var6, int var7, int var8, boolean var9, long var10) {
         this.avatarRenderState = var1;
         this.position = var2;
         this.time = var3;
         this.value = var5;
         this.level = var6;
         this.count = var7;
         this.count2 = var8;
         this.enabled = var9;
         this.time2 = var10;
      }
   }
}
