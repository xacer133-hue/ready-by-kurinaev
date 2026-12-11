package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.BlendFactor;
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
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ShapeRenderer;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.mixin.RenderPipelinesMixin;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class ChinaHat extends Module {
   private static final int TEXT_131 = 64;
   private static final float TEXT_210 = 0.012F;
   private static final int TEXT_310 = 6;
   private static final int TEXT_410 = 5;
   private static final int TEXT_5 = 24;
   private static final int TEXT_6 = 8;
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(ChinaHat.DIMASIK, ChinaHat.IMAGES_FIREFLIES_BLOOM);
   private static final double TEXT_7 = 20.0;
   private final MultiChoiceSetting mode;
   private final ItemListSetting otobrazhat;
   private final SliderSetting radius;
   private final SliderSetting height;
   private final SliderSetting padding;
   private final SliderSetting speed;
   private final SliderSetting opacity;
   private final SliderSetting size;
   private final SliderSetting dlinaTreyla;
   private final SliderSetting smeschenieTsveta;
   private final CheckboxSetting alwaysPokazyvat;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private static final BlendFunction blendFunction = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final Map<Integer, LinkedList<Vec3>[]> map;
   private final Vector4f color2;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private final Matrix3f rotationMatrix;
   private final Vector4f color3;
   private final Vector4f color4;
   private long time;
   private final EventListener<WorldRenderEvent> eventListener;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private static final String CHINAHAT = "ChinaHat";
   private static final String KONUS_ABOVE_GOLOVOY = "Конус над головой игрока";
   private static final String MODE = "Режим";
   private static final String NORMAL = "Обычный";
   private static final String GRADIENT = "Градиент";
   private static final String KONTUR = "Контур";
   private static final String CYBER = "Cyber";
   private static final String GHOSTS_1 = "Призраки 1";
   private static final String GHOSTS_2 = "Призраки 2";
   private static final String GHOSTS_3 = "Призраки 3";
   private static final String OTOBRAZHAT = "Отображать";
   private static final String SELF = "Себя";
   private static final String FRIENDS = "Друзей";
   private static final String IGROKOV = "Игроков";
   private static final String RADIUS = "Радиус";
   private static final float TEXT_8 = 0.65F;
   private static final float TEXT_9 = 0.3F;
   private static final float TEXT_10 = 1.4F;
   private static final float TEXT_11 = 0.05F;
   private static final String HEIGHT = "Высота";
   private static final float TEXT_12 = 0.35F;
   private static final float TEXT_13 = 0.1F;
   private static final float TEXT_14 = 0.9F;
   private static final float TEXT_15 = 0.05F;
   private static final String PADDING = "Отступ";
   private static final float TEXT_16 = 0.08F;
   private static final float TEXT_17 = -0.2F;
   private static final float TEXT_18 = 0.4F;
   private static final float TEXT_19 = 0.01F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_20 = 45.0F;
   private static final float TEXT_21 = 180.0F;
   private static final String OPACITY = "Прозрачность";
   private static final float TEXT_22 = 0.75F;
   private static final float TEXT_23 = 0.15F;
   private static final float TEXT_24 = 0.05F;
   private static final String SIZE = "Размер";
   private static final float TEXT_25 = 0.3F;
   private static final float TEXT_26 = 0.05F;
   private static final float TEXT_27 = 0.01F;
   private static final String DLINA_TREYLA = "Длина трейла";
   private static final float TEXT_28 = 25.0F;
   private static final float TEXT_29 = 5.0F;
   private static final float TEXT_30 = 100.0F;
   private static final String SMESCHENIE_TSVETA = "Смещение цвета";
   private static final float TEXT_31 = 360.0F;
   private static final String ALWAYS_POKAZYVAT = "Всегда показывать";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_32 = -38006;
   private static final String DIMASIK_CHINA_HAT = "dimasik/china_hat";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final String DIMASIK_CHINA_HAT2 = "dimasik/china_hat_ghost3";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_PIPELINE_CHINAHAT = "dimasik/pipeline/chinahat_cyber_glass";
   private static final String CHINAHAT2 = "chinahat";
   private static final String CHINAHAT3 = "chinahat";
   private static final String DIMASIK_PIPELINE_CHINAHAT2 = "dimasik/pipeline/chinahat_cyber_bloom";
   private static final String CHINAHAT4 = "chinahat";
   private static final String CHINAHAT5 = "chinahat";
   private static final long TEXT_33 = -1L;
   private static final String GHOSTS = "Призраки";
   private static final String GHOSTS_12 = "Призраки 1";
   private static final String CYBER2 = "Cyber";
   private static final long TEXT_34 = -1L;
   private static final String GHOSTS_32 = "Призраки 3";
   private static final long TEXT_35 = -1L;
   private static final float TEXT_36 = 0.05F;
   private static final String GHOSTS_22 = "Призраки 2";
   private static final String GHOSTS_13 = "Призраки 1";
   private static final String KONTUR2 = "Контур";
   private static final int TEXT_37 = 9347071;
   private static final int TEXT_38 = 6061823;
   private static final float TEXT_39 = 0.9375F;
   private static final String CHINAHATCYBERGLASS = "chinaHatCyberGlass";
   private static final String CHINAHATCYBERBLOOM = "chinaHatCyberBloom";
   private static final double amount = Math.PI;
   private static final double TEXT_40 = 20.0;
   private static final double TEXT_41 = 1000.0;
   private static final float TEXT_42 = 10.0F;
   private static final float TEXT_43 = 0.3F;
   private static final float TEXT_44 = 1.6F;
   private static final float TEXT_45 = 0.5F;
   private static final float TEXT_46 = 0.26F;
   private static final float TEXT_47 = 0.42F;
   private static final float value7 = (float) (Math.PI * 2);
   private static final float TEXT_48 = 6.0F;
   private static final float TEXT_49 = 4.0F;
   private static final float TEXT_50 = 1.9F;
   private static final float TEXT_51 = 0.35F;
   private static final int TEXT_52 = -15394268;
   private static final float TEXT_53 = 0.45F;
   private static final float TEXT_54 = 1.25F;
   private static final float TEXT_55 = 0.5F;
   private static final float TEXT_56 = 0.22F;
   private static final float TEXT_57 = 0.42F;
   private static final float TEXT_58 = 0.38F;
   private static final float TEXT_59 = 0.22F;
   private static final float TEXT_60 = 0.44F;
   private static final float TEXT_61 = 0.02F;
   private static final float TEXT_62 = 0.42F;
   private static final float TEXT_63 = 0.18F;
   private static final float TEXT_64 = 0.36F;
   private static final float TEXT_65 = 0.4F;
   private static final float TEXT_66 = 0.2F;
   private static final float TEXT_67 = 0.28F;
   private static final float TEXT_68 = 0.06F;
   private static final float TEXT_69 = 0.48F;
   private static final float TEXT_70 = 0.34F;
   private static final float TEXT_71 = 0.06F;
   private static final float TEXT_72 = 0.48F;
   private static final float TEXT_73 = 0.2F;
   private static final float TEXT_74 = 0.28F;
   private static final float TEXT_75 = 0.36F;
   private static final float TEXT_76 = 0.4F;
   private static final float TEXT_77 = 0.42F;
   private static final float TEXT_78 = 0.18F;
   private static final float TEXT_79 = 0.44F;
   private static final float TEXT_80 = 0.02F;
   private static final float TEXT_81 = 0.38F;
   private static final float TEXT_82 = 0.22F;
   private static final float TEXT_83 = 0.22F;
   private static final float TEXT_84 = 0.42F;
   private static final float TEXT_85 = 0.05F;
   private static final float TEXT_86 = 0.13F;
   private static final float TEXT_87 = 0.14F;
   private static final float TEXT_88 = 0.07F;
   private static final float TEXT_89 = 0.11F;
   private static final float TEXT_90 = 0.13F;
   private static final float TEXT_91 = 0.14F;
   private static final float TEXT_92 = 0.07F;
   private static final float TEXT_93 = 0.11F;
   private static final float value8 = 1.0E-5F;
   private static final float value9 = 1.0E-5F;
   private static final float value10 = 1.0E-5F;
   private static final double TEXT_94 = 0.004;
   private static final float TEXT_95 = 45.0F;
   private static final double amount2 = Math.PI * 2;
   private static final double TEXT_96 = -1.0;
   private static final double TEXT_97 = 0.8;
   private static final double TEXT_98 = 0.04;
   private static final float TEXT_99 = 0.26F;
   private static final float TEXT_100 = 0.16F;
   private static final float TEXT_101 = 0.35F;
   private static final double TEXT_102 = 1.8;
   private static final float TEXT_103 = 0.12F;
   private static final float value11 = 1.0E-5F;
   private static final float value12 = (float) (Math.PI * 2);
   private static final float TEXT_104 = 8.0F;
   private static final float value13 = (float) (Math.PI * 2);
   private static final float TEXT_105 = 8.0F;
   private static final float TEXT_106 = 0.5F;
   private static final float TEXT_107 = 100.0F;
   private static final float TEXT_108 = 90.0F;
   private static final float TEXT_109 = 90.0F;
   private static final float TEXT_110 = 90.0F;
   private static final float TEXT_111 = 0.8333334F;
   private static final float TEXT_112 = 0.12F;
   private static final float TEXT_113 = -1.0F;
   private static final float TEXT_114 = 0.3F;
   private static final float TEXT_115 = -1.0F;
   private static final float TEXT_116 = 0.3F;
   private static final String GRADIENT2 = "Градиент";
   private static final float TEXT_117 = 0.95F;
   private static final float TEXT_118 = 0.9F;
   private static final float value14 = (float) (Math.PI * 2);
   private static final float TEXT_119 = 64.0F;
   private static final float value15 = (float) (Math.PI * 2);
   private static final float TEXT_120 = 64.0F;
   private static final float TEXT_121 = 0.01F;
   private static final float TEXT_122 = 0.030000001F;
   private static final float TEXT_123 = 0.012F;
   private static final float value16 = (float) (Math.PI * 2);
   private static final float TEXT_124 = 64.0F;
   private static final float value17 = (float) (Math.PI * 2);
   private static final float TEXT_125 = 64.0F;
   private static final float TEXT_126 = 0.012F;
   private static final float TEXT_127 = 0.012F;
   private static final float TEXT_128 = 0.012F;
   private static final float TEXT_129 = 0.012F;
   private static final String GRADIENT3 = "Градиент";
   private static final String GHOSTS_14 = "Призраки 1";
   private static final String GHOSTS_23 = "Призраки 2";
   private static final String GHOSTS_33 = "Призраки 3";
   private static final String SELF2 = "Себя";
   private static final String GHOSTS_34 = "Призраки 3";
   private static final String FRIENDS2 = "Друзей";
   private static final String IGROKOV2 = "Игроков";
   private static final String CHINAHAT6 = "chinaHat";
   private static final String SAMPLER02 = "Sampler0";
   private static final long TEXT_130 = -1L;
   private static final String CHINAHATGHOST3 = "chinaHatGhost3";
   private static final String CHINAHATGHOST3VERTICES = "chinaHatGhost3Vertices";
   private static final String GRADIENT4 = "Градиент";
   private static final String CYBER3 = "Cyber";
   private static final String GRADIENT5 = "Градиент";
   private static final String CYBER4 = "Cyber";
   private static final String GHOSTS_35 = "Призраки 3";
   private static final String GHOSTS_36 = "Призраки 3";
   private static final String GHOSTS_37 = "Призраки 3";
   private static final String GHOSTS_38 = "Призраки 3";
   private static final String CYBER5 = "Cyber";
   private static final String CYBER6 = "Cyber";
   private static final String CYBER7 = "Cyber";
   private static final String GHOSTS_39 = "Призраки 3";
   private static final String CYBER8 = "Cyber";
   private static final String CYBER9 = "Cyber";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_FIREFLIES_BLOOM = "images/fireflies/bloom.png";

   private void drawMesh(BufferBuilder var1, int var2) {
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
               var4 = RenderSystem.getDevice().createBuffer(() -> CHINAHATGHOST3VERTICES, 32, var3.vertexBuffer());
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = mc.getTextureManager().getTexture(identifier);
               RenderPass var13 = var11.createRenderPass(
                  () -> CHINAHATGHOST3, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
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

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private float getHatHeight(Player var1, ChinaHat.ChinaHatPose var2, boolean var3) {
      boolean var4 = var2.xRot != 0.0F || var2.swimShift > 0.0F || var1.isFallFlying() || var1.isVisuallySwimming() || var1.isVisuallyCrawling();
      float var5 = (var4 ? var1.getDimensions(Pose.STANDING).height() : var1.getBbHeight()) * var2.scale;
      return var3 ? var5 * TEXT_111 - TEXT_112 : var5 + this.padding.getValue();
   }

   private int renderRing(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      Vector4f var9 = ColorHelper.toVector4f(ColorHelper.withAlpha(var7, var8));
      Vector4f var10 = ColorHelper.toVector4f(ColorHelper.withAlpha(var7, 0.0F));
      byte var11 = 0;

      for (int var12 = 0; var12 < 8; var12++) {
         float var13 = value12 * var12 / TEXT_104;
         float var14 = value13 * (var12 + 1) / TEXT_105;
         float var15 = Mth.cos(var13);
         float var16 = Mth.sin(var13);
         float var17 = Mth.cos(var14);
         float var18 = Mth.sin(var14);
         this.addVertex(var1, var2, var3, var4, var5, var9);
         this.addVertex(
            var1,
            var2,
            var3 + this.color3.x * var15 * var6 + this.color4.x * var16 * var6,
            var4 + this.color3.y * var15 * var6 + this.color4.y * var16 * var6,
            var5 + this.color3.z * var15 * var6 + this.color4.z * var16 * var6,
            var10
         );
         this.addVertex(
            var1,
            var2,
            var3 + this.color3.x * var17 * var6 + this.color4.x * var18 * var6,
            var4 + this.color3.y * var17 * var6 + this.color4.y * var18 * var6,
            var5 + this.color3.z * var17 * var6 + this.color4.z * var18 * var6,
            var10
         );
         this.addVertex(var1, var2, var3, var4, var5, var9);
         var11 += 4;
      }

      return var11;
   }

   private float renderHat(PoseStack var1, Vec3 var2, Player var3, float var4, float var5) {
      ChinaHat.ChinaHatPose var6 = this.computePose(var3, var4);
      var1.pushPose();
      this.applyPose(var1, var2, var3, var4, var6, var5, this.getHatHeight(var3, var6, true));
      return var6.scale;
   }

   private static boolean normalize(Vector4f var0) {
      float var1 = Mth.sqrt(var0.x * var0.x + var0.y * var0.y + var0.z * var0.z);
      if (!(var1 < value11) && Float.isFinite(var1)) {
         var0.x /= var1;
         var0.y /= var1;
         var0.z /= var1;
         return true;
      } else {
         return false;
      }
   }

   private float renderHat2(PoseStack var1, Vec3 var2, Player var3, float var4, float var5) {
      ChinaHat.ChinaHatPose var6 = this.computePose(var3, var4);
      var1.pushPose();
      this.applyPose(var1, var2, var3, var4, var6, var5, this.getHatHeight(var3, var6, false));
      return var6.scale;
   }

   private int drawLayers(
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
      float var15,
      Vector4f var16
   ) {
      this.addVertex(var1, var2, var3, var4, var5, var6 - var8, var7 - var9, var10, var11, var12, var13, var14, var15, var16);
      this.addVertex(var1, var2, var3, var4, var5, var6 - var8, var7 + var9, var10, var11, var12, var13, var14, var15, var16);
      this.addVertex(var1, var2, var3, var4, var5, var6 + var8, var7 + var9, var10, var11, var12, var13, var14, var15, var16);
      this.addVertex(var1, var2, var3, var4, var5, var6 + var8, var7 - var9, var10, var11, var12, var13, var14, var15, var16);
      return 4;
   }

   private ChinaHat.ChinaHatPose computePose(Player var1, float var2) {
      float var3 = Mth.rotLerp(var2, var1.yBodyRotO, var1.yBodyRot);
      float var4 = Mth.lerp(var2, var1.xRotO, var1.getXRot());
      float var5 = var1.getSwimAmount(var2);
      float var6 = var1.isBaby() ? TEXT_106 : 1.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      if (var1.isFallFlying()) {
         float var9 = var1.getFallFlyingTicks() + var2;
         float var10 = Mth.clamp(var9 * var9 / TEXT_107, 0.0F, 1.0F);
         if (!var1.isAutoSpinAttack()) {
            var7 = var10 * (var4 + TEXT_108);
         }
      } else if (var5 > 0.0F) {
         float var11 = var1.isInWater() ? var4 + TEXT_109 : TEXT_110;
         var7 = Mth.lerp(var5, 0.0F, var11);
         if (var1.isVisuallySwimming()) {
            var8 = var5;
         }
      }

      return new ChinaHat.ChinaHatPose(var3, var7, var8, var6);
   }

   private int renderHat(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5) {
      float var6 = this.renderHat2(var2, var3, var4, var5, 0.0F);
      Matrix4f var7 = var2.last().pose();
      this.matrix2.set(var7).invert();
      this.color3.set(1.0F, 0.0F, 0.0F, 0.0F);
      this.matrix2.transform(this.color3);
      this.color4.set(0.0F, 1.0F, 0.0F, 0.0F);
      this.matrix2.transform(this.color4);
      if (normalize(this.color3) && normalize(this.color4)) {
         float var8 = this.radius.getValue() * var6;
         float var9 = this.height.getValue() * var6;
         float var10 = this.opacity.getValue();
         int var11 = this.getColor(0);
         int var12 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.getColor(48);
         double var13 = System.currentTimeMillis() * TEXT_94 * (this.speed.getValue() / TEXT_95);
         LinkedList[] var15 = this.getTrailLists(var4.getId());
         int var16 = 0;

         for (int var17 = 0; var17 < var15.length; var17++) {
            double var18 = var17 * (amount2 / var15.length);
            double var20 = Math.sin(var13 + var18) * var8;
            double var22 = Math.cos(var13 + var18) * var8;
            double var24 = var17 % 2 == 0 ? 1.0 : TEXT_96;
            double var26 = Math.sin((var13 + var18) * TEXT_97) * var24 * var9;
            LinkedList var28 = var15[var17];
            Vec3 var29 = new Vec3(var20, var26, var22);
            if (!var28.isEmpty()) {
               Vec3 var30 = (Vec3)var28.getFirst();
               double var31 = var30.distanceTo(var29);
               int var33 = Mth.clamp((int)Math.ceil(var31 / TEXT_98), 1, 6);

               for (int var34 = 1; var34 <= var33; var34++) {
                  var28.addFirst(var30.lerp(var29, (double)var34 / var33));
               }
            } else {
               var28.addFirst(var29);
            }

            while (var28.size() > 24) {
               var28.removeLast();
            }

            int var42 = 0;
            int var43 = var28.size();

            for (Vec3 var44 : (Iterable<Vec3>) (Iterable) var28) {
               float var45 = 1.0F - (float)var42 / var43;
               float var35 = (float)var44.x;
               float var36 = (float)var44.y;
               float var37 = (float)var44.z;
               int var38 = ColorHelper.lerpColor(var11, var12, var45);
               float var39 = var42 == 0 ? TEXT_99 : TEXT_100;
               float var40 = var39 * var45 * Math.max(var10, TEXT_101);
               float var41 = (float)(Math.pow(var45, TEXT_102) * var10);
               var16 += this.renderRing(var1, var7, var35, var36, var37, var40, var38, var41);
               if (var42 == 0) {
                  var16 += this.renderRing(var1, var7, var35, var36, var37, TEXT_103, -1, var10);
               }

               var42++;
            }
         }

         var2.popPose();
         return var16;
      } else {
         var2.popPose();
         return 0;
      }
   }

   private int addVertex(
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
      Vector4f var14
   ) {
      this.addVertex(var1, var2, var3 + var8 * var6 + var11 * var7, var4 + var9 * var6 + var12 * var7, var5 + var10 * var6 + var13 * var7, var14);
      return 1;
   }

   private boolean shouldRender(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.color2.x - var1;
      float var7 = this.color2.y - var2;
      float var8 = this.color2.z - var3;
      float var9 = Mth.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
      if (var9 < value8) {
         return false;
      }

      var6 /= var9;
      var7 /= var9;
      var8 /= var9;
      float var10 = var8;
      float var11 = 0.0F;
      float var12 = -var6;
      float var13 = Mth.sqrt(var10 * var10 + var12 * var12);
      if (var13 < value9) {
         var10 = var4;
         var11 = 0.0F;
         var12 = 0.0F;
      } else {
         float var14 = var4 / var13;
         var10 *= var14;
         var12 *= var14;
      }

      float var24 = var7 * var12 - var8 * var11;
      float var15 = var8 * var10 - var6 * var12;
      float var16 = var6 * var11 - var7 * var10;
      float var17 = Mth.sqrt(var24 * var24 + var15 * var15 + var16 * var16);
      if (var17 < value10) {
         return false;
      }

      float var18 = var5 / var17;
      this.value = var10;
      this.value2 = var11;
      this.value3 = var12;
      this.value4 = var24 * var18;
      this.value5 = var15 * var18;
      this.value6 = var16 * var18;
      return true;
   }

   public ChinaHat() {
      super(CHINAHAT, KONUS_ABOVE_GOLOVOY, Category.RENDER);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(NORMAL),
         new ModuleOption(GRADIENT),
         new ModuleOption(KONTUR),
         new ModuleOption(CYBER),
         new ModuleOption(GHOSTS_1),
         new ModuleOption(GHOSTS_2),
         new ModuleOption(GHOSTS_3)
      );
      this.otobrazhat = new ItemListSetting(
         OTOBRAZHAT, new ModuleOption(SELF, true), new ModuleOption(FRIENDS, false), new ModuleOption(IGROKOV, false)
      );
      this.radius = new SliderSetting(RADIUS, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11).visibleWhen(() -> !this.mode.matchesOption(CYBER9));
      this.height = new SliderSetting(HEIGHT, TEXT_12, TEXT_13, TEXT_14)
         .setValue4(TEXT_15)
         .visibleWhen(() -> !this.mode.matchesOption(GHOSTS_39) && !this.mode.matchesOption(CYBER8));
      this.padding = new SliderSetting(PADDING, TEXT_16, TEXT_17, TEXT_18).setValue4(TEXT_19).visibleWhen(() -> !this.mode.matchesOption(CYBER7));
      this.speed = new SliderSetting(SPEED, TEXT_20, 0.0F, TEXT_21).setValue4(1.0F).visibleWhen(() -> !this.mode.matchesOption(CYBER6));
      this.opacity = new SliderSetting(OPACITY, TEXT_22, TEXT_23, 1.0F).setValue4(TEXT_24).visibleWhen(() -> !this.mode.matchesOption(CYBER5));
      this.size = new SliderSetting(SIZE, TEXT_25, TEXT_26, 1.0F).setValue4(TEXT_27).visibleWhen(() -> this.mode.matchesOption(GHOSTS_38));
      this.dlinaTreyla = new SliderSetting(DLINA_TREYLA, TEXT_28, TEXT_29, TEXT_30).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(GHOSTS_37));
      this.smeschenieTsveta = new SliderSetting(SMESCHENIE_TSVETA, 0.0F, 0.0F, TEXT_31).setValue4(1.0F).visibleWhen(() -> this.mode.matchesOption(GHOSTS_36));
      this.alwaysPokazyvat = new CheckboxSetting(ALWAYS_POKAZYVAT, false).visibleWhen(() -> this.mode.matchesOption(GHOSTS_35));
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> !this.mode.matchesOption(GRADIENT5) && !this.mode.matchesOption(CYBER4));
      this.color = new ColorSetting(COLOR, false, TEXT_32)
         .visibleWhen(() -> !this.autoColorUnder.getValue() && !this.mode.matchesOption(GRADIENT4) && !this.mode.matchesOption(CYBER3));
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CHINA_HAT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CHINA_HAT2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline3 = RenderPipelinesMixin.register(
         PipelineBuilder.create(PipelineBuilder.snippet, RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(DIMASIK_PIPELINE_CHINAHAT)
            .withVertexShader(IdentifierFactory.getCoreIdentifier(CHINAHAT2))
            .withFragmentShader(IdentifierFactory.getCoreIdentifier(CHINAHAT3))
            .setCompareOp(CompareOp.ALWAYS_PASS)
            .setEnabled(false)
            .withCull(false)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
            .build2()
      );
      this.pipeline4 = RenderPipelinesMixin.register(
         PipelineBuilder.create(PipelineBuilder.snippet, RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(DIMASIK_PIPELINE_CHINAHAT2)
            .withVertexShader(IdentifierFactory.getCoreIdentifier(CHINAHAT4))
            .withFragmentShader(IdentifierFactory.getCoreIdentifier(CHINAHAT5))
            .setCompareOp(CompareOp.ALWAYS_PASS)
            .setEnabled(false)
            .withCull(false)
            .withBlend(blendFunction)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
            .build2()
      );
      this.map = new HashMap<>();
      this.color2 = new Vector4f();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
      this.rotationMatrix = new Matrix3f();
      this.color3 = new Vector4f();
      this.color4 = new Vector4f();
      this.time = TEXT_33;
      this.eventListener = this::render;
      this.addSettings(
         this.mode,
         this.otobrazhat,
         this.radius,
         this.height,
         this.padding,
         this.speed,
         this.opacity,
         this.size,
         this.dlinaTreyla,
         this.smeschenieTsveta,
         this.alwaysPokazyvat,
         this.autoColorUnder,
         this.color
      );
   }

   private int renderHat(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7) {
      Vector4f var8 = ColorHelper.toVector4f(var7);
      Vector4f var9 = ColorHelper.toVector4f(ColorHelper.withAlpha(TEXT_52, Math.max(TEXT_53, var8.w)));
      float var10 = var6;
      float var11 = var6 * TEXT_54;
      float[] var12 = new float[]{
         0.0F,
         var11 * TEXT_55,
         var10 * TEXT_56,
         var11 * TEXT_57,
         var10 * TEXT_58,
         var11 * TEXT_59,
         var10 * TEXT_60,
         var11 * TEXT_61,
         var10 * TEXT_62,
         -var11 * TEXT_63,
         var10 * TEXT_64,
         -var11 * TEXT_65,
         var10 * TEXT_66,
         -var11 * TEXT_67,
         var10 * TEXT_68,
         -var11 * TEXT_69,
         0.0F,
         -var11 * TEXT_70,
         -var10 * TEXT_71,
         -var11 * TEXT_72,
         -var10 * TEXT_73,
         -var11 * TEXT_74,
         -var10 * TEXT_75,
         -var11 * TEXT_76,
         -var10 * TEXT_77,
         -var11 * TEXT_78,
         -var10 * TEXT_79,
         var11 * TEXT_80,
         -var10 * TEXT_81,
         var11 * TEXT_82,
         -var10 * TEXT_83,
         var11 * TEXT_84
      };
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      float var17 = 0.0F;
      float var18 = 0.0F;
      if (!this.shouldRender(var3, var4, var5, 1.0F, 1.0F)) {
         var13 = 1.0F;
         var17 = 1.0F;
      } else {
         var13 = this.value;
         var14 = this.value2;
         var15 = this.value3;
         var16 = this.value4;
         var17 = this.value5;
         var18 = this.value6;
      }

      int var19 = var12.length / 2;
      int var20 = 0;
      float var21 = 0.0F;
      float var22 = var11 * TEXT_85;

      for (int var23 = 0; var23 < var19; var23++) {
         int var24 = (var23 + 1) % var19;
         var20 += this.addVertex(var1, var2, var3, var4, var5, var21, var22, var13, var14, var15, var16, var17, var18, var8);
         var20 += this.addVertex(var1, var2, var3, var4, var5, var12[var23 * 2], var12[var23 * 2 + 1], var13, var14, var15, var16, var17, var18, var8);
         var20 += this.addVertex(var1, var2, var3, var4, var5, var12[var24 * 2], var12[var24 * 2 + 1], var13, var14, var15, var16, var17, var18, var8);
         var20 += this.addVertex(var1, var2, var3, var4, var5, var21, var22, var13, var14, var15, var16, var17, var18, var8);
      }

      var20 += this.drawLayers(
         var1, var2, var3, var4, var5, -var10 * TEXT_86, var11 * TEXT_87, var10 * TEXT_88, var11 * TEXT_89, var13, var14, var15, var16, var17, var18, var9
      );
      return var20
         + this.drawLayers(
            var1, var2, var3, var4, var5, var10 * TEXT_90, var11 * TEXT_91, var10 * TEXT_92, var11 * TEXT_93, var13, var14, var15, var16, var17, var18, var9
         );
   }

   private static Vec3 lerpPosition(Player var0, float var1) {
      return new Vec3(Mth.lerp(var1, var0.xo, var0.getX()), Mth.lerp(var1, var0.yo, var0.getY()), Mth.lerp(var1, var0.zo, var0.getZ()));
   }

   @Override
   public void onDisable() {
      this.time = TEXT_130;
      this.map.clear();
      super.onDisable();
   }

   private int buildHat2(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5) {
      byte var6 = 0;
      boolean var7 = this.mode.matchesOption(GRADIENT2);
      Vector4f var8 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(0), var5 * (var7 ? TEXT_117 : TEXT_118)));

      for (int var9 = 0; var9 < 64; var9++) {
         float var10 = value14 * var9 / TEXT_119;
         float var11 = value15 * (var9 + 1) / TEXT_120;
         float var12 = Mth.cos(var10) * var3;
         float var13 = Mth.sin(var10) * var3;
         float var14 = Mth.cos(var11) * var3;
         float var15 = Mth.sin(var11) * var3;
         Vector4f var16 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(var9), var5));
         Vector4f var17 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(var9 + 1), var5));
         this.addVertex(var1, var2, 0.0F, var4, 0.0F, var8);
         this.addVertex(var1, var2, var12, 0.0F, var13, var16);
         this.addVertex(var1, var2, var14, 0.0F, var15, var17);
         this.addVertex(var1, var2, 0.0F, var4, 0.0F, var8);
         var6 += 4;
      }

      return var6;
   }

   private void renderHat(WorldRenderEvent var1, float var2, Vec3 var3) {
      if (this.time < 0L) {
         this.time = System.currentTimeMillis();
      }

      Camera var4 = mc.gameRenderer.mainCamera();
      float var5 = this.radius.getValue();
      float var6 = this.size.getValue();
      float var7 = this.speed.getValue();
      float var8 = this.opacity.getValue();
      int var9 = this.dlinaTreyla.getValue().intValue();
      float var10 = this.smeschenieTsveta.getValue();
      long var11 = System.currentTimeMillis();
      PoseStack var13 = var1.getPoseStack();
      BufferBuilder var14 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var15 = 0;

      for (Player var17 : mc.level.players()) {
         if (this.shouldRender(var17)) {
            ChinaHat.ChinaHatPose var18 = this.computePose(var17, var2);
            this.applyPose(this.matrix, var3, var17, var2, var18, 0.0F, this.getHatHeight(var17, var18, false));
            float var19 = var5 * var18.scale;
            float var20 = var6 * var18.scale;

            for (int var21 = 0; var21 < 2; var21++) {
               double var22 = var21 * amount;

               for (int var24 = 0; var24 < var9; var24++) {
                  float var25 = (1.0F - (float)var24 / var9) * var8;
                  float var26 = var20 * (1.0F - (float)var24 / var9);
                  double var27 = (var11 - this.time - var24 * TEXT_40) / TEXT_41;
                  double var29 = var27 * (var7 / TEXT_42) + var22;
                  this.color2.set((float)(Math.sin(var29) * var19), 0.0F, (float)(Math.cos(var29) * var19), 1.0F);
                  this.matrix.transform(this.color2);
                  float var31 = this.color2.x;
                  float var32 = this.color2.y;
                  float var33 = this.color2.z;
                  int var34 = (int)(var10 + var24 * 30);
                  int var35 = this.autoColorUnder.getValue() ? ColorHelper.getRainbowColor(var34) : this.color.getValue();
                  int var36 = ColorHelper.withAlpha(var35, var25);
                  int var37 = ColorHelper.withAlpha(ColorHelper.lerpColor(var35, -1, TEXT_43), var25);
                  var13.pushPose();
                  var13.translate(var31, var32, var33);
                  var13.mulPose(Axis.YP.rotationDegrees(-var4.yRot()));
                  var13.mulPose(Axis.XP.rotationDegrees(var4.xRot()));
                  Matrix4f var38 = var13.last().pose();
                  var15 += addQuad(var14, var38, var26, var36);
                  var15 += addQuad(var14, var38, var26 * TEXT_44, var37);
                  var13.popPose();
               }
            }
         }
      }

      this.drawMesh(var14, var15);
   }

   private int buildHat(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5) {
      byte var6 = 0;
      float var7 = Math.max(TEXT_121, var3 - TEXT_122);
      float var8 = TEXT_123;

      for (int var9 = 0; var9 < 64; var9++) {
         float var10 = value16 * var9 / TEXT_124;
         float var11 = value17 * (var9 + 1) / TEXT_125;
         Vector4f var12 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(var9), var5));
         Vector4f var13 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(var9 + 1), var5));
         float var14 = Mth.cos(var10) * var3;
         float var15 = Mth.sin(var10) * var3;
         float var16 = Mth.cos(var11) * var3;
         float var17 = Mth.sin(var11) * var3;
         float var18 = Mth.cos(var10) * var7;
         float var19 = Mth.sin(var10) * var7;
         float var20 = Mth.cos(var11) * var7;
         float var21 = Mth.sin(var11) * var7;
         this.addVertex(var1, var2, var14, 0.0F, var15, var12);
         this.addVertex(var1, var2, var16, 0.0F, var17, var13);
         this.addVertex(var1, var2, var20, 0.0F, var21, var13);
         this.addVertex(var1, var2, var18, 0.0F, var19, var12);
         var6 += 4;
         if (var9 % 4 == 0) {
            float var22 = -Mth.sin(var10);
            float var23 = Mth.cos(var10);
            Vector4f var24 = ColorHelper.toVector4f(ColorHelper.withAlpha(this.getColor(var9), var5));
            this.addVertex(var1, var2, var22 * var8, var4, var23 * var8, var24);
            this.addVertex(var1, var2, var14 + var22 * TEXT_126, 0.0F, var15 + var23 * TEXT_127, var12);
            this.addVertex(var1, var2, var14 - var22 * TEXT_128, 0.0F, var15 - var23 * TEXT_129, var12);
            this.addVertex(var1, var2, -var22 * var8, var4, -var23 * var8, var24);
            var6 += 4;
         }
      }

      return var6;
   }

   private void render(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (GHOSTS.equals(this.mode.getText3())) {
            this.mode.handleMessage(GHOSTS_12);
         }

         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = var1.getPosition();
         if (this.mode.matchesOption(CYBER2)) {
            this.map.clear();
            this.time = TEXT_34;
            this.renderHatMeshes(var1, var2, var3);
         } else if (this.mode.matchesOption(GHOSTS_32)) {
            this.map.clear();
            this.renderHat(var1, var2, var3);
         } else {
            this.time = TEXT_35;
            float var4 = (float)Math.toRadians(((float)mc.level.getGameTime() + var2) * this.speed.getValue() * TEXT_36);
            boolean var5 = this.mode.matchesOption(GHOSTS_22);
            if (!var5) {
               this.map.clear();
            }

            BufferBuilder var6 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var7 = 0;
            HashSet var8 = var5 ? new HashSet() : null;
            PoseStack var9 = var1.getPoseStack();

            for (Player var11 : mc.level.players()) {
               if (this.shouldRender(var11)) {
                  if (var5) {
                     var8.add(var11.getId());
                     var7 += this.renderHat(var6, var9, var3, var11, var2);
                  } else if (this.mode.matchesOption(GHOSTS_13)) {
                     var7 += this.render(var6, var9, var3, var11, var2, var4);
                  } else {
                     var7 += this.renderScaledHat(var6, var9, var3, var11, var2, var4);
                  }
               }
            }

            if (var8 != null) {
               this.map.keySet().removeIf(var1x -> !var8.contains(var1x));
            }

            this.drawMeshWithPipeline(var6, var7);
         }
      }
   }

   private int render(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5, float var6) {
      float var7 = this.renderHat2(var2, var3, var4, var5, var6);
      this.render(var3, var4, var5, var6);
      Matrix4f var8 = var2.last().pose();
      float var9 = this.radius.getValue() * var7;
      float var10 = this.height.getValue() * var7;
      float var11 = this.opacity.getValue();
      float var12 = Mth.clamp(var9 * TEXT_45, TEXT_46, TEXT_47);
      int var13 = 0;

      for (int var14 = 0; var14 < 6; var14++) {
         float var15 = value7 * var14 / TEXT_48;
         float var16 = Mth.sin(var6 * TEXT_49 + var14 * TEXT_50) * var10 * TEXT_51;
         var13 += this.renderHat(
            var1, var8, Mth.cos(var15) * var9, var16, Mth.sin(var15) * var9, var12, ColorHelper.withAlpha(this.getColor(var14 * 8), var11)
         );
      }

      var2.popPose();
      return var13;
   }

   private void render(Vec3 var1, Player var2, float var3, float var4) {
      ChinaHat.ChinaHatPose var5 = this.computePose(var2, var3);
      this.applyPose(this.matrix, var1, var2, var3, var5, var4, this.getHatHeight(var2, var5, false));
      this.matrix.invert();
      this.color2.set(0.0F, 0.0F, 0.0F, 1.0F);
      this.matrix.transform(this.color2);
   }

   private boolean shouldRender(Player var1) {
      if (var1 != mc.player) {
         return DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getName().getString()) ? this.otobrazhat.isOptionEnabled(FRIENDS2) : this.otobrazhat.isOptionEnabled(IGROKOV2);
      } else if (!this.otobrazhat.isOptionEnabled(SELF2)) {
         return false;
      } else {
         return !mc.options.getCameraType().isFirstPerson() ? true : this.mode.matchesOption(GHOSTS_34) && this.alwaysPokazyvat.getValue();
      }
   }

   private static int addQuad(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      Vector4f var4 = ColorHelper.toVector4f(var3);
      var0.addVertex(var1, -var2, -var2, 0.0F).setUv(0.0F, 0.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, -var2, var2, 0.0F).setUv(0.0F, 1.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, var2, var2, 0.0F).setUv(1.0F, 1.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, var2, -var2, 0.0F).setUv(1.0F, 0.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      return 4;
   }

   private void drawMesh(BufferBuilder var1, int var2, RenderPipeline var3, String var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> var4 + "", 32, var5.vertexBuffer());
               RenderTarget var12 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var14 = var13.createRenderPass(
                  () -> var4, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(var3);
                  var14.setVertexBuffer(0, var6.slice());
                  var14.setIndexBuffer(var10, var11);
                  var14.drawIndexed(var8, 1, 0, 0, 0);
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
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         }
      }
   }

   private LinkedList<Vec3>[] getTrailLists(int var1) {
      return this.map.computeIfAbsent(var1, var0 -> {
         LinkedList[] var1x = new LinkedList[5];

         for (int var2 = 0; var2 < var1x.length; var2++) {
            var1x[var2] = new LinkedList();
         }

         return var1x;
      });
   }

   private void drawMeshWithPipeline(BufferBuilder var1, int var2) {
      this.drawMesh(var1, var2, this.pipeline, CHINAHAT6);
   }

   private void applyPose(Matrix4f var1, Vec3 var2, Player var3, float var4, ChinaHat.ChinaHatPose var5, float var6, float var7) {
      Vec3 var8 = lerpPosition(var3, var4);
      var1.translation((float)(var8.x - var2.x), (float)(var8.y - var2.y), (float)(var8.z - var2.z));
      var1.rotate(Axis.YP.rotationDegrees(-var5.bodyYaw));
      if (var5.xRot != 0.0F) {
         var1.rotate(Axis.XP.rotationDegrees(var5.xRot));
      }

      if (var5.swimShift > 0.0F) {
         var1.translate(0.0F, TEXT_115 * var5.swimShift * var5.scale, TEXT_116 * var5.swimShift * var5.scale);
      }

      var1.translate(0.0F, var7, 0.0F);
      if (var6 != 0.0F) {
         var1.rotate(Axis.YP.rotation(var6));
      }
   }

   private void renderHatMeshes(WorldRenderEvent var1, float var2, Vec3 var3) {
      int var4 = TEXT_37;
      int var5 = TEXT_38;
      PoseStack var6 = var1.getPoseStack();
      BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      BufferBuilder var8 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      int var9 = 0;
      int var10 = 0;

      for (Player var12 : mc.level.players()) {
         if (this.shouldRender(var12)) {
            float var13 = this.renderHat(var6, var3, var12, var2, 0.0F) * TEXT_39;
            Matrix4f var14 = var6.last().pose();
            this.rotationMatrix.set(var6.last().normal());
            var9 += ShapeRenderer.render(var7, var14, this.rotationMatrix, var4, var5, 1.0F, var13, var13);
            var10 += ShapeRenderer.renderShape(var8, var14, this.rotationMatrix, var4, var5, 1.0F, var13, var13);
            var6.popPose();
         }
      }

      this.drawMesh(var7, var9, this.pipeline3, CHINAHATCYBERGLASS);
      this.drawMesh(var8, var10, this.pipeline4, CHINAHATCYBERBLOOM);
   }

   private int getColor(int var1) {
      if (!this.mode.matchesOption(GRADIENT3) && (!this.isGhostMode() || !this.autoColorUnder.getValue())) {
         return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
      } else {
         return ColorHelper.getRainbowColor(var1 * 3);
      }
   }

   private void applyPose(PoseStack var1, Vec3 var2, Player var3, float var4, ChinaHat.ChinaHatPose var5, float var6, float var7) {
      Vec3 var8 = lerpPosition(var3, var4);
      var1.translate(var8.x - var2.x, var8.y - var2.y, var8.z - var2.z);
      var1.mulPose(Axis.YP.rotationDegrees(-var5.bodyYaw));
      if (var5.xRot != 0.0F) {
         var1.mulPose(Axis.XP.rotationDegrees(var5.xRot));
      }

      if (var5.swimShift > 0.0F) {
         var1.translate(0.0F, TEXT_113 * var5.swimShift * var5.scale, TEXT_114 * var5.swimShift * var5.scale);
      }

      var1.translate(0.0F, var7, 0.0F);
      if (var6 != 0.0F) {
         var1.mulPose(Axis.YP.rotation(var6));
      }
   }

   private int renderScaledHat(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5, float var6) {
      float var7 = this.renderHat2(var2, var3, var4, var5, var6);
      Matrix4f var8 = var2.last().pose();
      float var9 = this.radius.getValue() * var7;
      float var10 = this.height.getValue() * var7;
      float var11 = this.opacity.getValue();
      int var12 = this.mode.matchesOption(KONTUR2) ? this.buildHat(var1, var8, var9, var10, var11) : this.buildHat2(var1, var8, var9, var10, var11);
      var2.popPose();
      return var12;
   }

   private boolean isGhostMode() {
      return this.mode.matchesOption(GHOSTS_14) || this.mode.matchesOption(GHOSTS_23) || this.mode.matchesOption(GHOSTS_33);
   }

   private record ChinaHatPose(float bodyYaw, float xRot, float swimShift, float scale) {
   }
}
