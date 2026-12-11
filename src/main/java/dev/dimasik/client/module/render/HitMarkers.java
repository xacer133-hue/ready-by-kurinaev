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
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.HitMarkerInstance;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class HitMarkers extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(HitMarkers.DIMASIK, HitMarkers.IMAGES_HITMARKERS_BLOOM);
   private static final double TEXT_191 = 0.3;
   private static final double TEXT_210 = 0.15;
   private static final double TEXT_310 = 0.55;
   private static final double TEXT_410 = 0.5;
   private static final float TEXT_5 = 0.01F;
   private static final float TEXT_6 = 0.01F;
   private static final float TEXT_7 = 0.01F;
   private static final float TEXT_8 = 1.70158F;
   private static final double TEXT_9 = 3.0;
   private static final double TEXT_10 = 2.0;
   private static final float TEXT_11 = 4.0F;
   private static final float TEXT_12 = 0.6F;
   private static final float TEXT_13 = 0.4F;
   private static final float TEXT_14 = 0.7F;
   private static final float TEXT_15 = 3.33F;
   private static final float TEXT_16 = 0.3F;
   private static final float TEXT_17 = 0.4F;
   private static final float TEXT_18 = 0.001F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 0.65F;
   private static final float TEXT_22 = 4.0F;
   private static final float TEXT_23 = 6.0F;
   private static final float TEXT_24 = 0.8F;
   private static final float TEXT_25 = 0.2F;
   private static final float TEXT_26 = 0.3F;
   private static final float TEXT_27 = 4.5F;
   private static final float TEXT_28 = 0.9F;
   private static final float TEXT_29 = 0.1F;
   private static final float TEXT_30 = 1.2F;
   private static final float TEXT_31 = 0.8F;
   private static final float TEXT_32 = 2.5F;
   private static final int TEXT_33 = -16777216;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 1.85F;
   private static final float TEXT_36 = 0.25F;
   private static final float TEXT_37 = 1.25F;
   private static final float TEXT_38 = 1.15F;
   private static final float TEXT_39 = 2.2F;
   private static final int TEXT_40 = -12779716;
   private static final int TEXT_41 = -50116;
   private static final int TEXT_42 = -3618616;
   private static final String MISS = "MISS";
   private static final float TEXT_43 = 0.001F;
   private static final String TEXT_44 = "-%.1f";
   private static final String TEXT_45 = "+%.1f";
   private static final float TEXT_46 = 0.01F;
   private static final float TEXT_47 = 0.001F;
   private static final float TEXT_48 = 8.0F;
   private static final float TEXT_49 = 0.6F;
   private static final float TEXT_50 = 2.5F;
   private static final double TEXT_51 = 0.3;
   private static final double TEXT_52 = 0.7;
   private static final float TEXT_53 = 0.88F;
   private static final float TEXT_54 = 0.14F;
   private static final float TEXT_55 = 5.0F;
   private static final float TEXT_56 = 0.18F;
   private static final float TEXT_57 = 7.0F;
   private static final float TEXT_58 = 0.65F;
   private static final float TEXT_59 = 0.7F;
   private static final float TEXT_60 = 7.0F;
   private static final float TEXT_61 = 0.65F;
   private static final float TEXT_62 = 0.7F;
   private static final float TEXT_63 = 0.6F;
   private static final float TEXT_64 = 0.7F;
   private static final float TEXT_65 = 0.01F;
   private static final int TEXT_66 = -10128;
   private static final float TEXT_67 = 0.45F;
   private static final int TEXT_68 = -16777216;
   private static final float TEXT_69 = 0.92F;
   private static final float TEXT_70 = 0.16F;
   private static final float TEXT_71 = 5.0F;
   private static final float TEXT_72 = 0.18F;
   private static final int TEXT_73 = -46518;
   private static final int TEXT_74 = -10944645;
   private static final float TEXT_75 = 0.35F;
   private static final int TEXT_76 = -7286;
   private static final float TEXT_77 = 0.45F;
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting color;
   private final ColorSetting statichnyyColor;
   private final ColorSetting colorKrita;
   private final SliderSetting size;
   private final SliderSetting dlitelnostMs;
   private final CheckboxSetting effectKrita;
   private final CheckboxSetting plavayuschiyDamage;
   private final List<HitMarkerInstance> hitMarkerInstanceList;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String HITMARKERS = "HitMarkers";
   private static final String MARKERY_POPADANIYA_I = "Маркеры попадания и плавающий урон";
   private static final String MODE = "Режим";
   private static final String TEXT_78 = "3D";
   private static final String TEXT_79 = "2D";
   private static final String TEXT = "Текст";
   private static final String COLOR = "Цвет";
   private static final String THEME = "Тема";
   private static final String STATICHNYY = "Статичный";
   private static final String KHP = "По ХП";
   private static final String STATICHNYY_COLOR = "Статичный цвет";
   private static final String COLOR_KRITA = "Цвет крита";
   private static final String SIZE = "Размер";
   private static final float TEXT_80 = 0.45F;
   private static final float TEXT_81 = 0.15F;
   private static final float TEXT_82 = 1.2F;
   private static final float TEXT_83 = 0.05F;
   private static final String DLITELNOST_MS = "Длительность (мс)";
   private static final float TEXT_84 = 550.0F;
   private static final float TEXT_85 = 200.0F;
   private static final float TEXT_86 = 1500.0F;
   private static final float TEXT_87 = 50.0F;
   private static final String EFFECT_KRITA = "Эффект крита";
   private static final String PLAVAYUSCHIY_DAMAGE = "Плавающий урон";
   private static final String DIMASIK_HIT_MARKERS = "dimasik/hit_markers_bloom";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_HIT_MARKERS2 = "dimasik/hit_markers_cross";
   private static final String SIXTH_SENSE = "sixth_sense";
   private static final String SIXTH_SENSE2 = "sixth_sense";
   private static final double TEXT_88 = 0.3;
   private static final double TEXT_89 = 0.15;
   private static final double TEXT_90 = 0.5;
   private static final double TEXT_91 = 0.55;
   private static final double TEXT_92 = 0.5;
   private static final double TEXT_93 = 0.5;
   private static final String TEXT_94 = "3D";
   private static final float TEXT_95 = 0.01F;
   private static final float TEXT_96 = 0.6F;
   private static final float TEXT_97 = 0.4F;
   private static final float TEXT_98 = 4.0F;
   private static final float TEXT_99 = 0.7F;
   private static final float TEXT_100 = 3.33F;
   private static final float TEXT_101 = 0.3F;
   private static final float TEXT_102 = 0.4F;
   private static final String HITMARKERSBLOOM = "hitMarkersBloom";
   private static final String TEXT_103 = "2D";
   private static final String TEXT2 = "Текст";
   private static final String TEXT3 = "Текст";
   private static final float TEXT_104 = 0.01F;
   private static final float TEXT_105 = 4.0F;
   private static final float TEXT_106 = 6.0F;
   private static final float TEXT_107 = 0.8F;
   private static final float TEXT_108 = 0.2F;
   private static final float TEXT_109 = 0.3F;
   private static final float TEXT_110 = 4.5F;
   private static final float TEXT_111 = 0.9F;
   private static final float TEXT_112 = 0.1F;
   private static final float TEXT_113 = 1.2F;
   private static final float TEXT_114 = 0.8F;
   private static final float TEXT_115 = 0.8F;
   private static final float TEXT_116 = 2.5F;
   private static final int TEXT_117 = -16777216;
   private static final float TEXT_118 = 0.5F;
   private static final float TEXT_119 = 1.85F;
   private static final float TEXT_120 = 1.85F;
   private static final float TEXT_121 = 0.25F;
   private static final float TEXT_122 = 1.25F;
   private static final float TEXT_123 = 1.15F;
   private static final float TEXT_124 = 2.2F;
   private static final String HITMARKERSCROSS = "hitMarkersCross";
   private static final float TEXT_125 = 8.0F;
   private static final float TEXT_126 = 0.6F;
   private static final float TEXT_127 = 2.5F;
   private static final float TEXT_128 = 0.01F;
   private static final double TEXT_129 = 0.3;
   private static final double TEXT_130 = 0.7;
   private static final int TEXT_131 = -16777216;
   private static final float TEXT_132 = 0.7F;
   private static final float TEXT_133 = 0.88F;
   private static final float TEXT_134 = 0.14F;
   private static final float TEXT_135 = 5.0F;
   private static final float TEXT_136 = 0.18F;
   private static final float TEXT_137 = 7.0F;
   private static final float TEXT_138 = 0.65F;
   private static final float TEXT_139 = 0.5F;
   private static final float TEXT_140 = 0.5F;
   private static final float TEXT_141 = 0.01F;
   private static final float TEXT_142 = 0.6F;
   private static final float TEXT_143 = 0.7F;
   private static final float TEXT_144 = 0.01F;
   private static final double TEXT_145 = 0.3;
   private static final double TEXT_146 = 0.7;
   private static final String TEXT_147 = "%.1f";
   private static final int TEXT_148 = -16777216;
   private static final float TEXT_149 = 0.7F;
   private static final float TEXT_150 = 0.92F;
   private static final float TEXT_151 = 0.16F;
   private static final float TEXT_152 = 5.0F;
   private static final float TEXT_153 = 0.18F;
   private static final float TEXT_154 = 7.0F;
   private static final float TEXT_155 = 0.65F;
   private static final float TEXT_156 = 0.5F;
   private static final float TEXT_157 = 0.5F;
   private static final float TEXT_158 = -0.65F;
   private static final float TEXT_159 = -0.65F;
   private static final float TEXT_160 = 0.65F;
   private static final float TEXT_161 = 0.65F;
   private static final float TEXT_162 = 0.001F;
   private static final float TEXT_163 = 0.5F;
   private static final float TEXT_164 = 0.5F;
   private static final float TEXT_165 = -1.0F;
   private static final String STATICHNYY2 = "Статичный";
   private static final String KHP2 = "По ХП";
   private static final int TEXT_166 = -46518;
   private static final int TEXT_167 = -10944645;
   private static final float TEXT_168 = 0.35F;
   private static final float TEXT_169 = 0.35F;
   private static final String STATICHNYY3 = "Статичный";
   private static final float TEXT_170 = 0.45F;
   private static final float TEXT_171 = 0.45F;
   private static final String MISS2 = "MISS";
   private static final int TEXT_172 = -3618616;
   private static final String TEXT_173 = "+";
   private static final int TEXT_174 = -50116;
   private static final String TEXT_175 = "-";
   private static final int TEXT_176 = -12779716;
   private static final String MISS3 = "MISS";
   private static final float TEXT_177 = 0.001F;
   private static final String TEXT_178 = "-%.1f";
   private static final float TEXT_179 = 0.001F;
   private static final String TEXT_180 = "+%.1f";
   private static final float TEXT_181 = 0.001F;
   private static final String TEXT_182 = "-%.1f";
   private static final float TEXT_183 = 0.01F;
   private static final String TEXT_184 = "-%.1f";
   private static final float TEXT_185 = 6.0F;
   private static final float TEXT_186 = 0.5F;
   private static final float TEXT_187 = 1.70158F;
   private static final double TEXT_188 = 3.0;
   private static final double TEXT_189 = 2.0;
   private static final float TEXT_190 = 3.0F;
   private static final String SAMPLER02 = "Sampler0";
   private static final String TEXT4 = "Текст";
   private static final String TEXT5 = "Текст";
   private static final String STATICHNYY4 = "Статичный";
   private static final String TEXT6 = "Текст";
   private static final String STATICHNYY5 = "Статичный";
   private static final String TEXT7 = "Текст";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_HITMARKERS_BLOOM = "images/hitmarkers/bloom.png";

   private void render(long var1) {
      float var3 = mc.getWindow().getGuiScaledWidth();
      float var4 = mc.getWindow().getGuiScaledHeight();
      float var5 = var3 / 2.0F;
      float var6 = var4 / 2.0F;
      BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
      int var8 = 0;

      for (HitMarkerInstance var10 : this.hitMarkerInstanceList) {
         float var11 = var10.getProgress(var1);
         float var12 = computeHitScale(var11);
         if (!(var12 <= TEXT_104)) {
            float var13 = easeBack(Math.min(1.0F, var11 * TEXT_105));
            float var14 = this.size.getValue() * TEXT_106 * (TEXT_107 + TEXT_108 * var13) * (1.0F + var11 * TEXT_109);
            float var15 = this.size.getValue() * TEXT_110 * (TEXT_111 + TEXT_112 * var13);
            float var16 = this.size.getValue() * TEXT_113 * Mth.clamp(TEXT_114, TEXT_115, TEXT_116);
            int var17 = ColorHelper.withAlpha(TEXT_117, var12 * TEXT_118);
            int var18 = ColorHelper.withAlpha(this.getMarkerColor(var10), var12);
            var8 += this.drawMarker(var7, var5, var6, var3, var4, var14 * TEXT_119, var15, var16 * TEXT_120, var17);
            var8 += this.drawMarker(var7, var5, var6, var3, var4, var14, var15, var16, var18);
            if (var10.enabled) {
               float var19 = var12 * TEXT_121 * (1.0F - var11);
               int var20 = ColorHelper.withAlpha(this.getMarkerColor2(var10), var19);
               var8 += this.drawMarker(var7, var5, var6, var3, var4, var14 * TEXT_122, var15 * TEXT_123, var16 * TEXT_124, var20);
            }
         }
      }

      this.drawMesh(var7, var8, this.pipeline2, HITMARKERSCROSS);
   }

   private void render18(long var1) {
      float var3 = Math.max(1.0F, mc.getWindow().getGuiScale());

      for (HitMarkerInstance var5 : this.hitMarkerInstanceList) {
         float var6 = var5.getProgress(var1);
         float var7 = smoothstep(Math.min(1.0F, var6 * TEXT_125)) * (1.0F - easeOutQuad(Math.max(0.0F, var6 - TEXT_126) * TEXT_127));
         var7 = clampProgress(var7);
         if (!(var7 <= TEXT_128)) {
            Vec3 var8 = var5.position.add(0.0, TEXT_129 + easeOutQuad(var6) * TEXT_130, 0.0);
            Vector2f var9 = WorldToScreen.toScreen(var8);
            if (var9 != null) {
               String var10 = this.formatLabel(var5);
               int var11 = ColorHelper.withAlpha(this.getIconIndex(var5, var10), var7);
               int var12 = ColorHelper.withAlpha(TEXT_131, var7 * TEXT_132);
               float var13 = TEXT_133 + (var5.enabled ? TEXT_134 : 0.0F) + (1.0F - easeOutQuad(Math.min(1.0F, var6 * TEXT_135))) * TEXT_136;
               float var14 = TEXT_137 * var3 * var13;
               float var15 = RenderContext.getTextWidth(Fonts.getRegularFont(), var10, var14, 1.0F);
               float var16 = TEXT_138 * var3;
               RenderContext.drawGradientText(
                  Fonts.getRegularFont(), var10, var9.x - var15 / 2.0F + var16, var9.y + var16, var14, var12, 0.0F, TEXT_139, 1.0F
               );
               RenderContext.drawGradientText(Fonts.getRegularFont(), var10, var9.x - var15 / 2.0F, var9.y, var14, var11, 0.0F, TEXT_140, 1.0F);
            }
         }
      }
   }

   private int getMarkerColor3(HitMarkerInstance var1) {
      return var1.enabled ? ColorHelper.mixColors(this.getMarkerColor(var1), -10128, TEXT_171) : this.getMarkerColor(var1);
   }

   private int getMarkerColor2(HitMarkerInstance var1) {
      return this.color.matchesOption(STATICHNYY3) ? this.colorKrita.getValue() : ColorHelper.mixColors(this.getMarkerColor(var1), -1, TEXT_170);
   }

   private static float easeBack(float var0) {
      float var1 = clampProgress(var0);
      float var2 = TEXT_187;
      float var3 = var2 + 1.0F;
      return 1.0F + var3 * (float)Math.pow(var1 - 1.0F, TEXT_188) + var2 * (float)Math.pow(var1 - 1.0F, TEXT_189);
   }

   private static void addQuad(
      BufferBuilder var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      Vector4f var12 = ColorHelper.toVector4f(var11);
      var0.addVertex(computeScale(var1, var9), getProgress(var2, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(computeScale(var3, var9), getProgress(var4, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(computeScale(var5, var9), getProgress(var6, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(computeScale(var7, var9), getProgress(var8, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
   }

   private static float smoothstep(float var0) {
      float var1 = clampProgress(var0);
      return var1 * var1 * (TEXT_190 - 2.0F * var1);
   }

   private float getScale(HitMarkerInstance var1) {
      float var2 = 1.0F;
      if (mc.level == null) {
         return var2;
      }

      if (mc.level.getEntity(var1.count) instanceof LivingEntity var4) {
         float var5 = Math.max(1.0F, var4.getMaxHealth() + Math.max(0.0F, var4.getAbsorptionAmount()));
         var2 = Mth.clamp(getTotalHealth(var4) / var5, 0.0F, 1.0F);
      }

      return var2;
   }

   private void update(long var1) {
      float var3 = Math.max(1.0F, mc.getWindow().getGuiScale());

      for (HitMarkerInstance var5 : this.hitMarkerInstanceList) {
         if (var5.enabled2 && !(var5.value2 <= TEXT_141)) {
            float var6 = var5.getProgress(var1);
            float var7 = 1.0F - easeOutQuad(var6 * TEXT_142);
            float var8 = 1.0F - easeSquare(Math.max(0.0F, var6 - TEXT_143) * 2.0F);
            float var9 = clampProgress(var7 * var8);
            if (!(var9 <= TEXT_144)) {
               Vec3 var10 = var5.position.add(0.0, TEXT_145 + easeOutQuad(var6) * TEXT_146, 0.0);
               Vector2f var11 = WorldToScreen.toScreen(var10);
               if (var11 != null) {
                  String var12 = String.format(Locale.US, TEXT_147, var5.value2);
                  int var13 = ColorHelper.withAlpha(this.getMarkerColor3(var5), var9);
                  int var14 = ColorHelper.withAlpha(TEXT_148, var9 * TEXT_149);
                  float var15 = TEXT_150 + (var5.enabled ? TEXT_151 : 0.0F) + (1.0F - easeOutQuad(Math.min(1.0F, var6 * TEXT_152))) * TEXT_153;
                  float var16 = TEXT_154 * var3 * var15;
                  float var17 = RenderContext.getTextWidth(Fonts.getRegularFont(), var12, var16, 1.0F);
                  float var18 = TEXT_155 * var3;
                  RenderContext.drawGradientText(
                     Fonts.getRegularFont(), var12, var11.x - var17 / 2.0F + var18, var11.y + var18, var16, var14, 0.0F, TEXT_156, 1.0F
                  );
                  RenderContext.drawGradientText(Fonts.getRegularFont(), var12, var11.x - var17 / 2.0F, var11.y, var16, var13, 0.0F, TEXT_157, 1.0F);
               }
            }
         }
      }
   }

   private int getIconIndex(HitMarkerInstance var1, String var2) {
      if (MISS2.equals(var2)) {
         return TEXT_172;
      } else if (var2.startsWith(TEXT_173)) {
         return TEXT_174;
      } else {
         return var2.startsWith(TEXT_175) ? TEXT_176 : this.getMarkerColor(var1);
      }
   }

   private static float computeHitScale(float var0) {
      float var1 = smoothstep(var0 * TEXT_185);
      float var2 = 1.0F - easeSquare(Math.max(0.0F, var0 - TEXT_186) * 2.0F);
      return clampProgress(var1 * var2);
   }

   private void update15(long var1) {
      Iterator var3 = this.hitMarkerInstanceList.iterator();

      while (var3.hasNext()) {
         HitMarkerInstance var4 = (HitMarkerInstance)var3.next();
         if (var4.isExpired(var1)) {
            var3.remove();
         } else if (!var4.enabled2 && mc.level != null) {
            Entity var5 = mc.level.getEntity(var4.count);
            if (var5 instanceof LivingEntity var6) {
               float var7 = getTotalHealth(var6);
               if (var7 < var4.value) {
                  var4.value2 = var4.value - var7;
                  var4.enabled2 = true;
               }
            } else if (var5 == null) {
               var4.value2 = var4.value;
               var4.enabled2 = true;
            }
         }
      }
   }

   private int getMarkerColor(HitMarkerInstance var1) {
      if (this.color.matchesOption(STATICHNYY2)) {
         return var1.enabled ? this.colorKrita.getValue() : this.statichnyyColor.getValue();
      } else if (this.color.matchesOption(KHP2)) {
         float var4 = this.getScale(var1);
         int var3 = ColorHelper.mixColors(TEXT_166, TEXT_167, var4);
         return var1.enabled ? ColorHelper.mixColors(var3, -7286, TEXT_168) : var3;
      } else {
         int var2 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
         return var1.enabled ? ColorHelper.mixColors(var2, -7286, TEXT_169) : var2;
      }
   }

   private static float easeSquare(float var0) {
      float var1 = clampProgress(var0);
      return var1 * var1;
   }

   private int drawMarker(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      return this.drawCross(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null && !this.hitMarkerInstanceList.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.update15(var2);
         if (!this.hitMarkerInstanceList.isEmpty() && this.mode.matchesOption(TEXT_94)) {
            Camera var4 = mc.gameRenderer.mainCamera();
            Vec3 var5 = var4.position();
            PoseStack var6 = var1.getPoseStack();
            BufferBuilder var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var8 = 0;

            for (HitMarkerInstance var10 : this.hitMarkerInstanceList) {
               float var11 = var10.getProgress(var2);
               float var12 = computeHitScale(var11);
               if (!(var12 <= TEXT_95)) {
                  float var13 = TEXT_96 + TEXT_97 * Math.min(1.0F, var11 * TEXT_98) * easeBack(var11);
                  float var14 = 1.0F - easeSquare(Math.max(0.0F, var11 - TEXT_99) * TEXT_100) * TEXT_101;
                  float var15 = this.size.getValue() * var13 * var14;
                  float var16 = easeOutQuad(var11) * TEXT_102;
                  int var17 = ColorHelper.withAlpha(this.getMarkerColor(var10), var12);
                  var6.pushPose();
                  var6.translate(var10.position.x - var5.x, var10.position.y - var5.y + var16, var10.position.z - var5.z);
                  var6.mulPose(Axis.YP.rotationDegrees(-var4.yRot()));
                  var6.mulPose(Axis.XP.rotationDegrees(var4.xRot()));
                  var6.scale(var15, var15, var15);
                  var8 += addVertex(var7, var6.last().pose(), var17);
                  var6.popPose();
               }
            }

            this.drawMesh(var7, identifier, var8, this.pipeline, HITMARKERSBLOOM);
         }
      }
   }

   private void onRender2D(Render2DEvent var1) {
      if (mc.level != null && mc.player != null && !this.hitMarkerInstanceList.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.update15(var2);
         if (!this.hitMarkerInstanceList.isEmpty()) {
            if (this.mode.matchesOption(TEXT_103)) {
               this.render(var2);
            }

            RenderContext.setMatrix(new Matrix4f());
            if (this.mode.matchesOption(TEXT2)) {
               this.render18(var2);
            }

            if (this.plavayuschiyDamage.getValue() && !this.mode.matchesOption(TEXT3)) {
               this.update(var2);
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.hitMarkerInstanceList.clear();
   }

   public HitMarkers() {
      super(HITMARKERS, MARKERY_POPADANIYA_I, Category.RENDER);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(TEXT_78), new ModuleOption(TEXT_79), new ModuleOption(TEXT));
      this.color = new MultiChoiceSetting(COLOR, new ModuleOption(THEME), new ModuleOption(STATICHNYY), new ModuleOption(KHP))
         .visibleWhen(() -> !this.mode.matchesOption(TEXT7));
      this.statichnyyColor = new ColorSetting(STATICHNYY_COLOR, false, -1).visibleWhen(() -> !this.mode.matchesOption(TEXT6) && this.color.matchesOption(STATICHNYY5));
      this.colorKrita = new ColorSetting(COLOR_KRITA, false, -10496).visibleWhen(() -> !this.mode.matchesOption(TEXT5) && this.color.matchesOption(STATICHNYY4));
      this.size = new SliderSetting(SIZE, TEXT_80, TEXT_81, TEXT_82).setValue4(TEXT_83);
      this.dlitelnostMs = new SliderSetting(DLITELNOST_MS, TEXT_84, TEXT_85, TEXT_86).setValue4(TEXT_87);
      this.effectKrita = new CheckboxSetting(EFFECT_KRITA, true);
      this.plavayuschiyDamage = new CheckboxSetting(PLAVAYUSCHIY_DAMAGE, true).visibleWhen(() -> !this.mode.matchesOption(TEXT4));
      this.hitMarkerInstanceList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_HIT_MARKERS)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_HIT_MARKERS2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(SIXTH_SENSE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SIXTH_SENSE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.eventListener = this::handleAttack;
      this.eventListener2 = this::onWorldRender;
      this.eventListener3 = this::onRender2D;
      this.addSettings(this.mode, this.color, this.statichnyyColor, this.colorKrita, this.size, this.dlitelnostMs, this.effectKrita, this.plavayuschiyDamage);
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
               RenderPass var14 = var13.createRenderPass(() -> var4, var12.getColorTextureView(), Optional.empty());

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

   private static int addVertex(BufferBuilder var0, Matrix4f var1, int var2) {
      Vector4f var3 = ColorHelper.toVector4f(var2);
      float var4 = TEXT_158;
      float var5 = TEXT_159;
      float var6 = TEXT_160;
      float var7 = TEXT_161;
      var0.addVertex(var1, var4, var5, 0.0F).setUv(0.0F, 0.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var4, var7, 0.0F).setUv(0.0F, 1.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var6, var7, 0.0F).setUv(1.0F, 1.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var6, var5, 0.0F).setUv(1.0F, 0.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      return 4;
   }

   private static float easeOutQuad(float var0) {
      float var1 = clampProgress(var0);
      return 1.0F - (1.0F - var1) * (1.0F - var1);
   }

   private String formatLabel(HitMarkerInstance var1) {
      String var2 = MISS3;
      if (mc.level == null) {
         return var2;
      }

      if (mc.level.getEntity(var1.count) instanceof LivingEntity var4) {
         float var5 = getTotalHealth(var4);
         if (var5 < var1.value - TEXT_177) {
            return String.format(Locale.US, TEXT_178, var1.value - var5);
         }

         if (var5 > var1.value + TEXT_179) {
            return String.format(Locale.US, TEXT_180, var5 - var1.value);
         }

         if (var1.enabled2 && var1.value2 > TEXT_181) {
            return String.format(Locale.US, TEXT_182, var1.value2);
         }
      } else if (var1.enabled2 && var1.value2 > TEXT_183) {
         return String.format(Locale.US, TEXT_184, var1.value2);
      }

      return var2;
   }

   private int drawCross(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = var6 - var7;
      float var11 = var6 - var8;
      int var12 = 0;
      var12 += this.renderLine(var1, var2 - var10, var3 - var11, var2 + var10, var3 + var11, var7, var8, var4, var5, var9);
      var12 += this.renderLine(var1, var2 - var10, var3 + var11, var2 + var10, var3 - var11, var7, var8, var4, var5, var9);
      var12 += this.renderLine(var1, var2 - var11, var3 - var10, var2 + var11, var3 + var10, var8, var7, var4, var5, var9);
      return var12 + this.renderLine(var1, var2 - var11, var3 + var10, var2 + var11, var3 - var10, var8, var7, var4, var5, var9);
   }

   private static float clampProgress(float var0) {
      return Mth.clamp(var0, 0.0F, 1.0F);
   }

   private static float getProgress(float var0, float var1) {
      return 1.0F - var0 * 2.0F / var1;
   }

   private int renderLine(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      float var11 = var4 - var2;
      float var12 = var5 - var3;
      float var13 = Mth.sqrt(var11 * var11 + var12 * var12);
      if (var13 <= TEXT_162) {
         return 0;
      }

      float var14 = -var12 / var13 * var6 * TEXT_163;
      float var15 = var11 / var13 * var7 * TEXT_164;
      addQuad(var1, var2 + var14, var3 + var15, var2 - var14, var3 - var15, var4 - var14, var5 - var15, var4 + var14, var5 + var15, var8, var9, var10);
      return 4;
   }

   private void drawMesh(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, String var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var3 == 0) {
            var6.close();
         } else {
            GpuBuffer var7 = null;

            try {
               DrawState var8 = var6.drawState();
               int var9 = var8.indexCount();
               AutoStorageIndexBuffer var10 = RenderSystem.getSequentialBuffer(var8.primitiveTopology());
               GpuBuffer var11 = var10.getBuffer(var9);
               IndexType var12 = var10.type();
               var7 = RenderSystem.getDevice().createBuffer(() -> var5 + "", 32, var6.vertexBuffer());
               RenderTarget var13 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var15 = mc.getTextureManager().getTexture(var2);
               RenderPass var16 = var14.createRenderPass(
                  () -> var5, var13.getColorTextureView(), Optional.empty(), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var4);
                  var16.bindTexture(SAMPLER02, var15.getTextureView(), var15.getSampler());
                  var16.setVertexBuffer(0, var7.slice());
                  var16.setIndexBuffer(var11, var12);
                  var16.drawIndexed(var9, 1, 0, 0, 0);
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
               if (var7 != null) {
                  var7.close();
               }

               var6.close();
            }
         }
      }
   }

   private static float computeScale(float var0, float var1) {
      return TEXT_165 + var0 * 2.0F / var1;
   }

   private boolean isCriticalHit() {
      return mc.player == null
         ? false
         : mc.player.fallDistance > 0.0
            && !mc.player.onGround()
            && !mc.player.onClimbable()
            && !mc.player.isInWater()
            && !mc.player.hasEffect(MobEffects.BLINDNESS)
            && !mc.player.isPassenger();
   }

   private static float getTotalHealth(LivingEntity var0) {
      return var0.getHealth() + Math.max(0.0F, var0.getAbsorptionAmount());
   }

   private void handleAttack(InteractEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.PRE && var1.getPlayer() == mc.player) {
            if (var1.getEntity() instanceof LivingEntity var2 && var1.getEntity() != mc.player) {
               double var13 = var2.getBbWidth() * TEXT_88;
               double var5 = var2.getBbHeight() * TEXT_89;
               Vec3 var7 = new Vec3(
                  var2.getX() + (Math.random() - TEXT_90) * var13,
                  var2.getY() + var2.getBbHeight() * TEXT_91 + (Math.random() - TEXT_92) * var5,
                  var2.getZ() + (Math.random() - TEXT_93) * var13
               );
               boolean var8 = this.isCriticalHit() && this.effectKrita.getValue();
               long var9 = this.dlitelnostMs.getValue().longValue();
               long var11 = System.currentTimeMillis();
               this.hitMarkerInstanceList.add(new HitMarkerInstance(var7, var11, var9, var8, getTotalHealth(var2), var2.getId()));
            }
         }
      }
   }
}
