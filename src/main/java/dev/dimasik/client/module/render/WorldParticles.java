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
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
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
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class WorldParticles extends Module {
   private static final float TEXT_43 = 1.4142135F;
   private static final float[] values = new float[]{WorldParticles.TEXT_125, WorldParticles.TEXT_126, WorldParticles.TEXT_127};
   private static final float[] values2 = new float[]{WorldParticles.TEXT_128, WorldParticles.TEXT_129, WorldParticles.TEXT_130};
   private static final int[] counts = new int[]{
      WorldParticles.TEXT_131,
      -19361,
      -142,
      WorldParticles.TEXT_132,
      WorldParticles.TEXT_133,
      WorldParticles.TEXT_134,
      WorldParticles.TEXT_135,
      WorldParticles.TEXT_136,
      -1,
      WorldParticles.TEXT_137
   };
   private final MultiChoiceSetting forma;
   private final MultiChoiceSetting animation2;
   private final SliderSetting speedAnimations;
   private final SliderSetting strengthAnimations;
   private final SliderSetting count3;
   private final SliderSetting timeHealth;
   private final SliderSetting size;
   private final MultiChoiceSetting typeSvecheniya;
   private final SliderSetting glow;
   private final SliderSetting sizeSvecheniya;
   private final SliderSetting range;
   private final CheckboxSetting fizika;
   private final CheckboxSetting animirovannayaAlfa;
   private final CheckboxSetting sluchaynyyColor;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting color;
   private final List<WorldParticles.WorldParticle> worldParticleList;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private Vec3 position;
   private WorldParticles.ParticleShape particleShape2;
   private final float[] values3;
   private final float[] values4;
   private static final String WORLDPARTICLES = "WorldParticles";
   private static final String PARTICLES_AROUND_IGROKA = "Частицы вокруг игрока";
   private static final String FORMA = "Форма";
   private static final String KORONA = "Корона";
   private static final String EXPLOSION_KUBA = "Взрыв куба";
   private static final String DOLLAR = "Доллар";
   private static final String HEART = "Сердце";
   private static final String LIGHTNING = "Молния";
   private static final String LINE = "Линия";
   private static final String ROMB = "Ромб";
   private static final String SNEZHINKA = "Снежинка";
   private static final String STAR = "Звезда";
   private static final String STAR_2 = "Звезда 2";
   private static final String TREUGOLNIK = "Треугольник";
   private static final String GLOW = "Свечение";
   private static final String RANDOM = "Рандом";
   private static final String ANIMATION = "Анимация";
   private static final String OBYCHNAYA = "Обычная";
   private static final String PARENIE = "Парение";
   private static final String MAYATNIK = "Маятник";
   private static final String KUVYROK = "Кувырок";
   private static final String PULSATSIYA = "Пульсация";
   private static final String SPEED_ANIMATIONS = "Скорость анимации";
   private static final float TEXT_44 = 0.25F;
   private static final float TEXT_45 = 3.0F;
   private static final float TEXT_46 = 0.05F;
   private static final String STRENGTH_ANIMATIONS = "Сила анимации";
   private static final float TEXT_47 = 0.2F;
   private static final float TEXT_48 = 0.05F;
   private static final String COUNT = "Количество";
   private static final float TEXT_49 = 100.0F;
   private static final float TEXT_50 = 10.0F;
   private static final float TEXT_51 = 300.0F;
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_52 = 10.0F;
   private static final float TEXT_53 = 60.0F;
   private static final String SIZE = "Размер";
   private static final float TEXT_54 = 1.5F;
   private static final float TEXT_55 = 0.1F;
   private static final float TEXT_56 = 1.5F;
   private static final float TEXT_57 = 0.05F;
   private static final String TYPE_SVECHENIYA = "Тип свечения";
   private static final String TYPE_1 = "Тип 1";
   private static final String TYPE_2 = "Тип 2";
   private static final String GLOW2 = "Свечение";
   private static final float TEXT_58 = 1.5F;
   private static final float TEXT_59 = 0.1F;
   private static final float TEXT_60 = 5.0F;
   private static final float TEXT_61 = 0.1F;
   private static final String SIZE_SVECHENIYA = "Размер свечения";
   private static final float TEXT_62 = 3.0F;
   private static final String RANGE = "Дальность";
   private static final float TEXT_63 = 48.0F;
   private static final float TEXT_64 = 16.0F;
   private static final float TEXT_65 = 96.0F;
   private static final String FIZIKA = "Физика";
   private static final String ANIMIROVANNAYA_ALFA = "Анимированная альфа";
   private static final String SLUCHAYNYY_COLOR = "Случайный цвет";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR = "Цвет";
   private static final int TEXT_66 = -10962689;
   private static final String DIMASIK_WORLD_PARTICLES = "dimasik/world_particles";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String PARENIE2 = "Парение";
   private static final String MAYATNIK2 = "Маятник";
   private static final String KUVYROK2 = "Кувырок";
   private static final String PULSATSIYA2 = "Пульсация";
   private static final float TEXT_67 = 0.25F;
   private static final float TEXT_68 = 0.22F;
   private static final float TEXT_69 = 12.0F;
   private static final String TYPE_22 = "Тип 2";
   private static final float TEXT_70 = 0.25F;
   private static final float TEXT_71 = 0.25F;
   private static final float TEXT_72 = 0.36F;
   private static final float TEXT_73 = 1.4142135F;
   private static final double TEXT_74 = 0.08;
   private static final double TEXT_75 = 0.015;
   private static final double TEXT_76 = 3.0;
   private static final double TEXT_77 = 5.0;
   private static final double TEXT_78 = 0.72;
   private static final double amount12 = Math.PI * 2;
   private static final double TEXT_79 = 0.015;
   private static final double amount13 = 1.0E-4;
   private static final double TEXT_80 = 0.45;
   private static final double TEXT_81 = 0.45;
   private static final double TEXT_82 = -1.25;
   private static final double TEXT_83 = 1.25;
   private static final double TEXT_84 = 4.0;
   private static final double TEXT_85 = 20.0;
   private static final float TEXT_86 = 0.25F;
   private static final double TEXT_87 = -0.035;
   private static final double TEXT_88 = 0.035;
   private static final double TEXT_89 = -0.006;
   private static final double TEXT_90 = 0.018;
   private static final double TEXT_91 = -0.035;
   private static final double TEXT_92 = 0.035;
   private static final float TEXT_93 = 1000.0F;
   private static final String KORONA2 = "Корона";
   private static final String EXPLOSION_KUBA2 = "Взрыв куба";
   private static final String DOLLAR2 = "Доллар";
   private static final String HEART2 = "Сердце";
   private static final String LIGHTNING2 = "Молния";
   private static final String LINE2 = "Линия";
   private static final String ROMB2 = "Ромб";
   private static final String SNEZHINKA2 = "Снежинка";
   private static final String STAR2 = "Звезда";
   private static final String STAR_22 = "Звезда 2";
   private static final String TREUGOLNIK2 = "Треугольник";
   private static final String GLOW3 = "Свечение";
   private static final String RANDOM2 = "Рандом";
   private static final String TYPE_23 = "Тип 2";
   private static final String TYPE_24 = "Тип 2";
   private static final double TEXT_94 = 0.04;
   private static final double TEXT_95 = 200.0;
   private static final double TEXT_96 = 2.0;
   private static final float TEXT_97 = 0.01F;
   private static final float value7 = (float) (Math.PI / 180.0);
   private static final float TEXT_98 = 0.001F;
   private static final float TEXT_99 = 0.22F;
   private static final float TEXT_100 = 2.4F;
   private static final float TEXT_101 = 0.72F;
   private static final float TEXT_102 = 0.5F;
   private static final float TEXT_103 = 1.4142135F;
   private static final float TEXT_104 = 0.01F;
   private static final float TEXT_105 = 0.34F;
   private static final float TEXT_106 = 255.0F;
   private static final float TEXT_107 = 0.001F;
   private static final float TEXT_108 = 18.0F;
   private static final float TEXT_109 = 0.8F;
   private static final float TEXT_110 = 0.001F;
   private static final float TEXT_111 = 55.0F;
   private static final float TEXT_112 = 0.001F;
   private static final float TEXT_113 = 150.0F;
   private static final float TEXT_114 = 75.0F;
   private static final float TEXT_115 = 1.7F;
   private static final float TEXT_116 = 0.001F;
   private static final float TEXT_117 = 150.0F;
   private static final float TEXT_118 = 95.0F;
   private static final float TEXT_119 = 1.1F;
   private static final String SAMPLER02 = "Sampler0";
   private static final float value8 = (float) (Math.PI / 180.0);
   private static final float value9 = (float) (Math.PI / 180.0);
   private static final float TEXT_120 = 0.5F;
   private static final float TEXT_121 = 255.0F;
   private static final float TEXT_122 = 255.0F;
   private static final float TEXT_123 = 255.0F;
   private static final float TEXT_124 = 255.0F;
   private static final String WORLDPARTICLES2 = "worldParticles";
   private static final String WORLDPARTICLESVERTICES = "worldParticlesVertices";
   private static final String TYPE_25 = "Тип 2";
   private static final String TYPE_26 = "Тип 2";
   private static final String OBYCHNAYA2 = "Обычная";
   private static final String OBYCHNAYA3 = "Обычная";
   private static final float TEXT_125 = 1.5F;
   private static final float TEXT_126 = 2.25F;
   private static final float TEXT_127 = 3.375F;
   private static final float TEXT_128 = 0.7F;
   private static final float TEXT_129 = 0.45F;
   private static final float TEXT_130 = 0.28F;
   private static final int TEXT_131 = -41121;
   private static final int TEXT_132 = -9830517;
   private static final int TEXT_133 = -9901825;
   private static final int TEXT_134 = -9202689;
   private static final int TEXT_135 = -5018625;
   private static final int TEXT_136 = -35610;
   private static final int TEXT_137 = -10092590;

   private void reset() {
      this.worldParticleList.clear();
      this.position = null;
      this.particleShape2 = null;

      for (int var1 = 0; var1 < this.values3.length; var1++) {
         this.values3[var1] = this.values4[var1] = var1 == 0 ? 1.0F : 0.0F;
      }
   }

   private void drawBuffer(BufferBuilder var1, Identifier var2, int var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var3 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> WORLDPARTICLESVERTICES, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = mc.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> WORLDPARTICLES2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(this.pipeline);
                  var14.bindTexture(SAMPLER02, var13.getTextureView(), var13.getSampler());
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
   }

   private void addParticleVertex(BufferBuilder var1, Matrix4f var2, float var3, int var4) {
      float var5 = var3 * TEXT_120;
      float var6 = ColorHelper.getRed(var4) / TEXT_121;
      float var7 = ColorHelper.getGreen(var4) / TEXT_122;
      float var8 = ColorHelper.getBlue(var4) / TEXT_123;
      float var9 = ColorHelper.getAlpha(var4) / TEXT_124;
      var1.addVertex(var2, -var5, -var5, 0.0F).setUv(0.0F, 0.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, -var5, var5, 0.0F).setUv(0.0F, 1.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, var5, var5, 0.0F).setUv(1.0F, 1.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, var5, -var5, 0.0F).setUv(1.0F, 0.0F).setColor(var6, var7, var8, var9);
   }

   private void render(
      BufferBuilder var1,
      Matrix4f var2,
      Matrix4f var3,
      Matrix4f var4,
      double var5,
      double var7,
      double var9,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15
   ) {
      var4.set(var2).translate((float)var5, (float)var7, (float)var9).mul(var3).rotateZ((float)Math.toRadians(var12));
      if (var13 != 0.0F) {
         var4.rotateX(var13 * value8);
      }

      if (var14 != 0.0F) {
         var4.rotateY(var14 * value9);
      }

      this.addParticleVertex(var1, var4, var11, var15);
   }

   private void renderParticles(
      Identifier var1,
      WorldParticles.ParticleShape var2,
      boolean var3,
      float var4,
      Vec3 var5,
      double var6,
      float var8,
      boolean var9,
      boolean var10,
      int var11,
      long var12,
      Matrix4f var14,
      Matrix4f var15,
      Matrix4f var16
   ) {
      BufferBuilder var17 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      byte var18 = 0;
      float var19 = this.strengthAnimations.getValue();
      float var20 = Mth.lerp(var4, this.values4[1], this.values3[1]) * var19;
      float var21 = Mth.lerp(var4, this.values4[2], this.values3[2]);
      float var22 = Mth.lerp(var4, this.values4[3], this.values3[3]);
      float var23 = Mth.lerp(var4, this.values4[4], this.values3[4]) * var19;
      int var24 = !var3 && this.typeSvecheniya.matchesOption(TYPE_24) ? this.getGlowSize() : 0;

      for (WorldParticles.WorldParticle var26 : this.worldParticleList) {
         if (var2 == null || var26.particleShape == var2) {
            double var27 = Mth.lerp(var4, var26.amount4, var26.amount);
            double var29 = Mth.lerp(var4, var26.amount5, var26.amount2);
            double var31 = Mth.lerp(var4, var26.amount6, var26.amount3);
            double var33 = var27 - var5.x;
            double var35 = var29 - var5.y;
            double var37 = var31 - var5.z;
            double var39 = var33 * var33 + var35 * var35 + var37 * var37;
            if (!(var39 > var6) && !(var39 < TEXT_94)) {
               float var41 = var26.computeAlpha(var12);
               if (var9) {
                  var41 *= (float)((Math.sin((var12 - var26.getTime()) / TEXT_95) + 1.0) / TEXT_96);
               }

               if (!(var41 <= TEXT_97)) {
                  float var42 = Mth.lerp(var4, var26.value6, var26.value5);
                  float var43 = var26.value2 * value7;
                  float var44 = var23 > TEXT_98 ? 1.0F + TEXT_99 * var23 * (float)Math.sin(var42 * TEXT_100 + var43) : 1.0F;
                  float var45 = var3 ? var26.value * var8 * TEXT_101 : var26.value * TEXT_102;
                  var45 *= var44;
                  var45 = Math.min(var45, var26.value4 * TEXT_103);
                  if (!(var45 <= TEXT_104)) {
                     float var46 = var3 ? var41 * TEXT_105 : var41;
                     int var47 = var26.getCount(var11, var10);
                     var47 = ColorHelper.packArgb(
                        ColorHelper.getRed(var47), ColorHelper.getGreen(var47), ColorHelper.getBlue(var47), TEXT_106 * var46
                     );
                     float var48 = var26.getParticleSize(var12);
                     if (var20 > TEXT_107) {
                        var48 += var20 * TEXT_108 * (float)Math.sin(var42 * TEXT_109 + var43);
                     }

                     if (var21 > TEXT_110) {
                        float var49 = var26.value2 + TEXT_111 * var19 * (float)Math.sin(var42 * 2.0F + var43);
                        var48 += Mth.wrapDegrees(var49 - var48) * var21;
                     }

                     float var57 = !var3 && var22 > TEXT_112 ? var22 * Math.min(TEXT_113, TEXT_114 * var19) * (float)Math.sin(var42 * TEXT_115 + var43) : 0.0F;
                     float var50 = !var3 && var22 > TEXT_116 ? var22 * Math.min(TEXT_117, TEXT_118 * var19) * (float)Math.cos(var42 * TEXT_119 + var43) : 0.0F;
                     this.render(var17, var14, var15, var16, var33, var35, var37, var45, var48, var57, var50, var47);
                     var18 += 4;

                     for (int var51 = 0; var51 < var24; var51++) {
                        float var52 = var45 * values[var51];
                        int var53 = ColorHelper.withAlpha(var47, var46 * values2[var51]);
                        if (ColorHelper.getAlpha(var53) != 0) {
                           this.addParticleVertex(var17, var16, var52, var53);
                           var18 += 4;
                        }
                     }
                  }
               }
            }
         }
      }

      this.drawBuffer(var17, var1, var18);
   }

   private int getGlowSize() {
      return Math.clamp(Math.round(this.sizeSvecheniya.getValue()), 1, values.length);
   }

   public WorldParticles() {
      super(WORLDPARTICLES, PARTICLES_AROUND_IGROKA, Category.RENDER);
      this.forma = new MultiChoiceSetting(
         FORMA,
         8,
         new ModuleOption(KORONA),
         new ModuleOption(EXPLOSION_KUBA),
         new ModuleOption(DOLLAR),
         new ModuleOption(HEART),
         new ModuleOption(LIGHTNING),
         new ModuleOption(LINE),
         new ModuleOption(ROMB),
         new ModuleOption(SNEZHINKA),
         new ModuleOption(STAR),
         new ModuleOption(STAR_2),
         new ModuleOption(TREUGOLNIK),
         new ModuleOption(GLOW),
         new ModuleOption(RANDOM)
      );
      this.animation2 = new MultiChoiceSetting(
         ANIMATION,
         new ModuleOption(OBYCHNAYA),
         new ModuleOption(PARENIE),
         new ModuleOption(MAYATNIK),
         new ModuleOption(KUVYROK),
         new ModuleOption(PULSATSIYA)
      );
      this.speedAnimations = new SliderSetting(SPEED_ANIMATIONS, 1.0F, TEXT_44, TEXT_45).setValue4(TEXT_46).visibleWhen(() -> !this.animation2.matchesOption(OBYCHNAYA3));
      this.strengthAnimations = new SliderSetting(STRENGTH_ANIMATIONS, 1.0F, TEXT_47, 2.0F).setValue4(TEXT_48).visibleWhen(() -> !this.animation2.matchesOption(OBYCHNAYA2));
      this.count3 = new SliderSetting(COUNT, TEXT_49, TEXT_50, TEXT_51).setValue4(1.0F);
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_52, 2.0F, TEXT_53).setValue4(1.0F);
      this.size = new SliderSetting(SIZE, TEXT_54, TEXT_55, TEXT_56).setValue4(TEXT_57);
      this.typeSvecheniya = new MultiChoiceSetting(TYPE_SVECHENIYA, new ModuleOption(TYPE_1), new ModuleOption(TYPE_2));
      this.glow = new SliderSetting(GLOW2, TEXT_58, TEXT_59, TEXT_60).setValue4(TEXT_61).visibleWhen(() -> !this.typeSvecheniya.matchesOption(TYPE_26));
      this.sizeSvecheniya = new SliderSetting(SIZE_SVECHENIYA, 2.0F, 1.0F, TEXT_62).setValue4(1.0F).visibleWhen(() -> this.typeSvecheniya.matchesOption(TYPE_25));
      this.range = new SliderSetting(RANGE, TEXT_63, TEXT_64, TEXT_65).setValue4(1.0F);
      this.fizika = new CheckboxSetting(FIZIKA, false);
      this.animirovannayaAlfa = new CheckboxSetting(ANIMIROVANNAYA_ALFA, false);
      this.sluchaynyyColor = new CheckboxSetting(SLUCHAYNYY_COLOR, false);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true).visibleWhen(() -> !this.sluchaynyyColor.getValue());
      this.color = new ColorSetting(COLOR, false, TEXT_66).visibleWhen(() -> !this.sluchaynyyColor.getValue() && !this.autoColorUnder.getValue());
      this.worldParticleList = new ArrayList<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_WORLD_PARTICLES)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onWorldRender;
      this.values3 = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F};
      this.values4 = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F};
      this.addSettings(
         this.forma,
         this.animation2,
         this.speedAnimations,
         this.strengthAnimations,
         this.count3,
         this.timeHealth,
         this.size,
         this.typeSvecheniya,
         this.glow,
         this.sizeSvecheniya,
         this.range,
         this.fizika,
         this.animirovannayaAlfa,
         this.sluchaynyyColor,
         this.autoColorUnder,
         this.color
      );
   }

   private WorldParticles.ParticleShape getShape() {
      return switch (this.forma.getModuleOption().getText()) {
         case KORONA2 -> WorldParticles.ParticleShape.CROWN;
         case EXPLOSION_KUBA2 -> WorldParticles.ParticleShape.CUBE_BLAST;
         case DOLLAR2 -> WorldParticles.ParticleShape.DOLLAR;
         case HEART2 -> WorldParticles.ParticleShape.HEART;
         case LIGHTNING2 -> WorldParticles.ParticleShape.LIGHTNING;
         case LINE2 -> WorldParticles.ParticleShape.LINE;
         case ROMB2 -> WorldParticles.ParticleShape.RHOMBUS;
         case SNEZHINKA2 -> WorldParticles.ParticleShape.SNOWFLAKE;
         case STAR2 -> WorldParticles.ParticleShape.STAR;
         case STAR_22 -> WorldParticles.ParticleShape.STAR_ALT;
         case TREUGOLNIK2 -> WorldParticles.ParticleShape.TRIANGLE;
         case GLOW3 -> WorldParticles.ParticleShape.GLOW;
         case RANDOM2 -> WorldParticles.ParticleShape.RANDOM;
         default -> WorldParticles.ParticleShape.STAR;
      };
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (!this.worldParticleList.isEmpty() && mc.player != null) {
         WorldParticles.ParticleShape var2 = this.particleShape2;
         float var3 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var4 = mc.gameRenderer.mainCamera().position();
         float var5 = mc.gameRenderer.mainCamera().yRot();
         float var6 = mc.gameRenderer.mainCamera().xRot();
         double var7 = this.range.getValue().floatValue();
         double var9 = var7 * var7;
         float var11 = this.glow.getValue();
         boolean var12 = this.animirovannayaAlfa.getValue();
         boolean var13 = this.sluchaynyyColor.getValue();
         int var14 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
         long var15 = System.currentTimeMillis();
         Matrix4f var17 = var1.getPoseStack().last().pose();
         Matrix4f var18 = new Matrix4f().rotateY((float)Math.toRadians(-var5)).rotateX((float)Math.toRadians(var6));
         Matrix4f var19 = new Matrix4f();
         if (var2 == WorldParticles.ParticleShape.RANDOM) {
            for (WorldParticles.ParticleShape var23 : WorldParticles.ParticleShape.particleShapes) {
               this.renderParticles(var23.identifier2, var23, false, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
            }
         } else if (var2 != null) {
            this.renderParticles(var2.identifier2, var2, false, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
         }

         if (!this.typeSvecheniya.matchesOption(TYPE_23)) {
            this.renderParticles(WorldParticles.ParticleShape.identifier, null, true, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         long var2 = System.currentTimeMillis();

         byte var4 = switch (this.animation2.getModuleOption().getText()) {
            case PARENIE2 -> 1;
            case MAYATNIK2 -> 2;
            case KUVYROK2 -> 3;
            case PULSATSIYA2 -> 4;
            default -> 0;
         };

         for (int var21 = 0; var21 < this.values3.length; var21++) {
            this.values4[var21] = this.values3[var21];
            this.values3[var21] = this.values3[var21] + ((var21 == var4 ? 1 : 0) - this.values3[var21]) * TEXT_67;
         }

         float var22 = this.strengthAnimations.getValue();
         float var23 = 1.0F + TEXT_68 * var22 * this.values3[4];
         Vec3 var7 = mc.player.position();
         Vec3 var8 = this.position == null ? Vec3.ZERO : var7.subtract(this.position);
         this.position = var7;
         WorldParticles.ParticleShape var9 = this.getShape();
         if (this.particleShape2 != var9) {
            this.worldParticleList.clear();
            this.particleShape2 = var9;
         }

         double var10 = this.range.getValue() + TEXT_69;
         double var12 = var10 * var10;
         float var14 = this.typeSvecheniya.matchesOption(TYPE_22) ? TEXT_70 * values[this.getGlowSize() - 1] : Math.max(TEXT_71, this.glow.getValue() * TEXT_72);
         Iterator var15 = this.worldParticleList.iterator();

         while (var15.hasNext()) {
            WorldParticles.WorldParticle var16 = (WorldParticles.WorldParticle)var15.next();
            var16.update(this.fizika.getValue(), var16.value * var14 * TEXT_73 * var23, this.speedAnimations.getValue(), this.values3[1] * var22);
            if (var16.isExpired(var2) || var16.distanceToSqr(var7) > var12) {
               var15.remove();
            }
         }

         int var24 = Math.round(this.count3.getValue());
         if (this.worldParticleList.size() < var24) {
            double var17 = var8.horizontalDistance();
            int var19 = var17 > TEXT_74 ? 3 : (var17 > TEXT_75 ? 2 : 1);
            var19 = Math.min(var19, var24 - this.worldParticleList.size());

            for (int var20 = 0; var20 < var19; var20++) {
               this.spawnParticles(var7, var8, var17, var9, var2);
            }
         }
      } else {
         this.reset();
      }
   }

   private void spawnParticles(Vec3 var1, Vec3 var2, double var3, WorldParticles.ParticleShape var5, long var6) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      WorldParticles.ParticleShape var9 = var5 == WorldParticles.ParticleShape.RANDOM ? WorldParticles.ParticleShape.getRandomShape() : var5;
      int var10 = counts[var8.nextInt(counts.length)];
      float var11 = this.size.getValue();

      for (int var12 = 0; var12 < 8; var12++) {
         double var13 = TEXT_76 + var8.nextDouble() * Math.max(TEXT_77, this.range.getValue().floatValue() * TEXT_78);
         double var15 = var8.nextDouble(amount12);
         double var17 = var1.x;
         double var19 = var1.z;
         if (var3 > TEXT_79) {
            double var21 = Math.max(var2.horizontalDistance(), amount13);
            var17 += var2.x / var21 * var13 * TEXT_80;
            var19 += var2.z / var21 * var13 * TEXT_81;
            double var23 = Math.atan2(var2.z, var2.x);
            var15 = var23 + var8.nextDouble(TEXT_82, TEXT_83);
         }

         double var27 = var17 + Math.cos(var15) * var13;
         double var28 = var1.y - TEXT_84 + var8.nextDouble(TEXT_85);
         double var25 = var19 + Math.sin(var15) * var13;
         if (WorldParticles.WorldParticle.hasNoCollision(var27, var28, var25, var11 * TEXT_86)) {
            this.worldParticleList
               .add(
                  new WorldParticles.WorldParticle(
                     var27,
                     var28,
                     var25,
                     var8.nextDouble(TEXT_87, TEXT_88),
                     var8.nextDouble(TEXT_89, TEXT_90),
                     var8.nextDouble(TEXT_91, TEXT_92),
                     var6,
                     (long)(this.timeHealth.getValue() * TEXT_93),
                     var11,
                     var10,
                     var9
                  )
               );
            return;
         }
      }
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private enum ParticleShape {
      CROWN("crown.png"),
      CUBE_BLAST("cubeblast1.png"),
      DOLLAR("dollar.png"),
      HEART("heart.png"),
      LIGHTNING("lightning.png"),
      LINE("line.png"),
      RHOMBUS("rhombus.png"),
      SNOWFLAKE("snowflake.png"),
      STAR("star.png"),
      STAR_ALT("star1.png"),
      TRIANGLE("triangle.png"),
      GLOW("glow.png"),
      RANDOM(null);

      public static final WorldParticles.ParticleShape[] particleShapes = new WorldParticles.ParticleShape[]{
         CROWN, CUBE_BLAST, DOLLAR, HEART, LIGHTNING, LINE, RHOMBUS, SNOWFLAKE, STAR, STAR_ALT, TRIANGLE, GLOW
      };
      public static final Identifier identifier = Identifier.fromNamespaceAndPath("dimasik", "textures/world/dashbloomsample.png");
      public final Identifier identifier2;

      ParticleShape(String var3) {
         this.identifier2 = var3 == null ? null : Identifier.fromNamespaceAndPath("dimasik", "textures/world/" + var3);
      }

      public static WorldParticles.ParticleShape getRandomShape() {
         return particleShapes[ThreadLocalRandom.current().nextInt(particleShapes.length)];
      }
   }

   private static final class WorldParticle {
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public double amount8;
      public double amount9;
      public final long time;
      public final long time2;
      public final float value;
      public final int count;
      public final WorldParticles.ParticleShape particleShape;
      public final float value2;
      public final float value3;
      public float value4;
      public int count2;
      public float value5;
      public float value6;
      public static final float TEXT_1 = 360.0F;
      public static final float TEXT_2 = 0.5F;
      public static final float TEXT_3 = 1.5F;
      public static final float TEXT_4 = 0.25F;
      public static final float TEXT_5 = 1.4142135F;
      public static final float TEXT_6 = 0.05F;
      public static final double amount10 = 5.94E-4;
      public static final float TEXT_7 = 0.25F;
      public static final double TEXT_8 = 2.9701;
      public static final double TEXT_9 = 2.9701;
      public static final double TEXT_10 = 2.9701;
      public static final float TEXT_11 = 0.001F;
      public static final double amount11 = Math.PI;
      public static final double TEXT_12 = 180.0;
      public static final double TEXT_13 = 0.9;
      public static final double TEXT_14 = 0.9;
      public static final double TEXT_15 = 0.8;
      public static final double TEXT_16 = 1.3;
      public static final double TEXT_17 = 1.3;
      public static final double TEXT_18 = 0.55;
      public static final double TEXT_19 = 0.7;
      public static final double TEXT_20 = 0.7;
      public static final double TEXT_21 = 0.65;
      public static final double TEXT_22 = -0.32;
      public static final double TEXT_23 = 0.003;
      public static final double TEXT_24 = 0.28;
      public static final double TEXT_25 = 0.012;
      public static final double TEXT_26 = 0.28;
      public static final double TEXT_27 = 0.88;
      public static final double TEXT_28 = 0.88;
      public static final double TEXT_29 = -0.32;
      public static final double TEXT_30 = 0.970299;
      public static final double TEXT_31 = 0.970299;
      public static final double TEXT_32 = 0.970299;
      public static final float TEXT_33 = 0.5F;
      public static final float TEXT_34 = 0.92F;
      public static final float TEXT_35 = 600.0F;
      public static final float TEXT_36 = 400.0F;
      public static final long TEXT_37 = 400L;
      public static final float TEXT_38 = 0.06F;
      public static final float TEXT_39 = 0.5F;
      public static final float TEXT_40 = -2.0F;
      public static final double TEXT_41 = 2.0;
      public static final float TEXT_42 = 0.5F;

      public float getParticleSize(long var1) {
         return this.value2 + this.value3 * (float)(var1 - this.time) * TEXT_38;
      }

      public static float findValue(double var0, double var2, double var4, float var6) {
         if (hasNoCollision(var0, var2, var4, var6)) {
            return var6;
         }

         float var7 = 0.0F;
         float var8 = var6;

         for (int var9 = 0; var9 < 5; var9++) {
            float var10 = (var7 + var8) * TEXT_33;
            if (hasNoCollision(var0, var2, var4, var10)) {
               var7 = var10;
            } else {
               var8 = var10;
            }
         }

         return var7 * TEXT_34;
      }

      public static boolean hasNoCollision(double var0, double var2, double var4, double var6) {
         return MinecraftAccess.mc.level == null
            ? false
            : MinecraftAccess.mc.level.noCollision(new AABB(var0 - var6, var2 - var6, var4 - var6, var0 + var6, var2 + var6, var4 + var6));
      }

      public float computeAlpha(long var1) {
         long var3 = var1 - this.time;
         float var5 = this.easeInOut(Mth.clamp((float)var3 / TEXT_35, 0.0F, 1.0F));
         float var6 = 1.0F - this.easeInOut(Mth.clamp((float)(var3 - this.time2) / TEXT_36, 0.0F, 1.0F));
         return var5 * var6;
      }

      public int getCount(int var1, boolean var2) {
         return var2 ? this.count : var1;
      }

      public WorldParticle(
         double var1,
         double var3,
         double var5,
         double var7,
         double var9,
         double var11,
         long var13,
         long var15,
         float var17,
         int var18,
         WorldParticles.ParticleShape var19
      ) {
         this.value2 = ThreadLocalRandom.current().nextFloat() * TEXT_1;
         this.value3 = TEXT_2 + ThreadLocalRandom.current().nextFloat() * TEXT_3;
         this.amount = this.amount4 = var1;
         this.amount2 = this.amount5 = var3;
         this.amount3 = this.amount6 = var5;
         this.amount7 = var7;
         this.amount8 = var9;
         this.amount9 = var11;
         this.time = var13;
         this.time2 = var15;
         this.value = var17;
         this.count = var18;
         this.particleShape = var19;
         this.value4 = var17 * TEXT_4 * TEXT_5;
      }

      public void update(boolean var1, float var2, float var3, float var4) {
         this.amount4 = this.amount;
         this.amount5 = this.amount2;
         this.amount6 = this.amount3;
         this.value6 = this.value5;
         this.value5 = this.value5 + TEXT_6 * var3;
         if (var1) {
            this.amount8 = this.amount8 - amount10;
         }

         double var5 = this.value * TEXT_7;
         double var7 = this.amount7 * TEXT_8;
         double var9 = this.amount8 * TEXT_9;
         double var11 = this.amount9 * TEXT_10;
         if (var4 > TEXT_11) {
            double var13 = this.value2 * amount11 / TEXT_12;
            var7 += (Math.sin(this.value5 * TEXT_13 + var13) - Math.sin(this.value6 * TEXT_14 + var13)) * TEXT_15 * var4;
            var9 += (Math.sin(this.value5 * TEXT_16 + var13) - Math.sin(this.value6 * TEXT_17 + var13)) * TEXT_18 * var4;
            var11 += (Math.cos(this.value5 * TEXT_19 + var13) - Math.cos(this.value6 * TEXT_20 + var13)) * TEXT_21 * var4;
         }

         if (hasNoCollision(this.amount + var7, this.amount2 + var9, this.amount3 + var11, var5)) {
            this.amount += var7;
            this.amount2 += var9;
            this.amount3 += var11;
         } else {
            if (hasNoCollision(this.amount + var7, this.amount2, this.amount3, var5)) {
               this.amount += var7;
            } else {
               this.amount7 = this.amount7 * TEXT_22;
            }

            if (hasNoCollision(this.amount, this.amount2 + var9, this.amount3, var5)) {
               this.amount2 += var9;
            } else {
               double var15 = Math.abs(this.amount8);
               this.amount8 = !(var9 < 0.0) || !var1 ? -this.amount8 * TEXT_26 : (var15 > TEXT_23 ? Math.min(var15 * TEXT_24, TEXT_25) : 0.0);
               this.amount7 = this.amount7 * TEXT_27;
               this.amount9 = this.amount9 * TEXT_28;
            }

            if (hasNoCollision(this.amount, this.amount2, this.amount3 + var11, var5)) {
               this.amount3 += var11;
            } else {
               this.amount9 = this.amount9 * TEXT_29;
            }
         }

         this.amount7 = this.amount7 * TEXT_30;
         this.amount8 = this.amount8 * TEXT_31;
         this.amount9 = this.amount9 * TEXT_32;
         if (this.count2-- <= 0) {
            this.value4 = findValue(this.amount, this.amount2, this.amount3, Math.max((float)var5, var2));
            this.count2 = 4;
         }
      }

      public boolean isExpired(long var1) {
         return var1 - this.time > this.time2 + TEXT_37;
      }

      public long getTime() {
         return this.time;
      }

      public float easeInOut(float var1) {
         return var1 < TEXT_39 ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(TEXT_40 * var1 + 2.0F, TEXT_41) * TEXT_42;
      }

      public double distanceToSqr(Vec3 var1) {
         double var2 = this.amount - var1.x;
         double var4 = this.amount2 - var1.y;
         double var6 = this.amount3 - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }
   }
}
