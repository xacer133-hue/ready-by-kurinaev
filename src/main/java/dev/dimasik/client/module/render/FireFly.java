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
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class FireFly extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(FireFly.DIMASIK, FireFly.IMAGES_FIREFLIES_FIREPART);
   private static final Identifier identifier2 = Identifier.fromNamespaceAndPath(FireFly.DIMASIK2, FireFly.IMAGES_FIREFLIES_BLOOM);
   private static final long TEXT_24 = 5500L;
   private static final long TEXT_25 = 400L;
   private static final long TEXT_26 = 450L;
   private static final int TEXT_27 = 40;
   private static final int TEXT_28 = 8;
   private static final int TEXT_29 = 6;
   private static final int TEXT_30 = 8;
   private final MultiChoiceSetting modeTsveta;
   private final ColorSetting color;
   private final CheckboxSetting temnyySled;
   private final CheckboxSetting glow;
   private final SliderSetting delaySpavna;
   private final List<FireFly.FireFlyTrail> fireFlyTrailList;
   private float value12;
   private float value13;
   private float value14;
   private float value15;
   private float value16;
   private float value17;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private static final String FIREFLY = "FireFly";
   private static final String SVETLYACHKI_AROUND_IGROKA = "Светлячки вокруг игрока";
   private static final String MODE_TSVETA = "Режим цвета";
   private static final String SLUCHAYNYY = "Случайный";
   private static final String SVOY = "Свой";
   private static final String KLIENT = "Клиент";
   private static final String COLOR = "Цвет";
   private static final int TEXT_31 = -47616;
   private static final String TEMNYY_SLED = "Тёмный след";
   private static final String GLOW = "Свечение";
   private static final String DELAY_SPAVNA = "Задержка спавна";
   private static final float TEXT_32 = 3.0F;
   private static final float TEXT_33 = 10.0F;
   private static final String DIMASIK_FIRE_FLY = "dimasik/fire_fly_add";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final double TEXT_34 = 10.0;
   private static final double TEXT_35 = 4.0;
   private static final double TEXT_36 = 6.0;
   private static final double TEXT_37 = 5.0;
   private static final String SLUCHAYNYY2 = "Случайный";
   private static final int TEXT_38 = -16777216;
   private static final String KLIENT2 = "Клиент";
   private static final double TEXT_39 = 3.0;
   private static final double TEXT_40 = 3.0;
   private static final double TEXT_41 = 3.0;
   private static final float TEXT_42 = 0.004F;
   private static final double TEXT_43 = 1.6;
   private static final float TEXT_44 = 255.0F;
   private static final float TEXT_45 = 0.3F;
   private static final float value18 = 1.0E-5F;
   private static final float TEXT_46 = 5.5F;
   private static final float TEXT_47 = 3.0F;
   private static final float TEXT_48 = 20.0F;
   private static final float TEXT_49 = 0.012F;
   private static final float TEXT_50 = 255.0F;
   private static final float TEXT_51 = 0.25F;
   private static final float TEXT_52 = 255.0F;
   private static final float TEXT_53 = 255.0F;
   private static final float TEXT_54 = 0.25F;
   private static final float TEXT_55 = 5.0F;
   private static final float TEXT_56 = 3.0F;
   private static final float TEXT_57 = 10.0F;
   private static final float TEXT_58 = 0.012F;
   private static final float TEXT_59 = 255.0F;
   private static final float TEXT_60 = 255.0F;
   private static final float TEXT_61 = 255.0F;
   private static final float TEXT_62 = 0.3F;
   private static final float TEXT_63 = 255.0F;
   private static final float TEXT_64 = 0.1F;
   private static final float TEXT_65 = 255.0F;
   private static final float TEXT_66 = 0.25F;
   private static final float TEXT_67 = 0.5F;
   private static final float TEXT_68 = 5.0F;
   private static final float TEXT_69 = 0.004F;
   private static final float TEXT_70 = 255.0F;
   private static final float TEXT_71 = 0.5F;
   private static final float TEXT_72 = 255.0F;
   private static final float TEXT_73 = 0.3F;
   private static final float TEXT_74 = 255.0F;
   private static final double amount8 = 1.0E-8;
   private static final double amount9 = 1.0E-8;
   private static final float TEXT_75 = 255.0F;
   private static final float TEXT_76 = 255.0F;
   private static final float TEXT_77 = 255.0F;
   private static final float TEXT_78 = 255.0F;
   private static final float TEXT_79 = 0.5F;
   private static final float TEXT_80 = 0.5F;
   private static final float TEXT_81 = 255.0F;
   private static final float TEXT_82 = 255.0F;
   private static final float TEXT_83 = 255.0F;
   private static final float TEXT_84 = 255.0F;
   private static final String SAMPLER02 = "Sampler0";
   private static final float TEXT_85 = 765.0F;
   private static final float TEXT_86 = 0.5F;
   private static final float TEXT_87 = -2.0F;
   private static final double TEXT_88 = 2.0;
   private static final String FIREFLY2 = "fireFly";
   private static final String FIREFLY3 = "fireFly";
   private static final String SVOY2 = "Свой";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_FIREFLIES_FIREPART = "images/fireflies/firepart.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String IMAGES_FIREFLIES_BLOOM = "images/fireflies/bloom.png";

   private void renderFireFly(BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, float var9, float var10, int var11) {
      float var12 = var9 * TEXT_79;
      float var13 = var10 * TEXT_80;
      float var14 = ColorHelper.getRed(var11) / TEXT_81;
      float var15 = ColorHelper.getGreen(var11) / TEXT_82;
      float var16 = ColorHelper.getBlue(var11) / TEXT_83;
      float var17 = ColorHelper.getAlpha(var11) / TEXT_84;
      float var18 = this.value12 * var12;
      float var19 = this.value13 * var12;
      float var20 = this.value14 * var12;
      float var21 = this.value15 * var13;
      float var22 = this.value16 * var13;
      float var23 = this.value17 * var13;
      float var24 = (float)var3;
      float var25 = (float)var5;
      float var26 = (float)var7;
      var1.addVertex(var2, var24 - var18 - var21, var25 - var19 - var22, var26 - var20 - var23).setUv(0.0F, 0.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 - var18 + var21, var25 - var19 + var22, var26 - var20 + var23).setUv(0.0F, 1.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 + var18 + var21, var25 + var19 + var22, var26 + var20 + var23).setUv(1.0F, 1.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 + var18 - var21, var25 + var19 - var22, var26 + var20 - var23).setUv(1.0F, 0.0F).setColor(var14, var15, var16, var17);
   }

   private static float randomRange(double var0, double var2) {
      return randomRange(ThreadLocalRandom.current(), var0, var2);
   }

   private static float randomRange(ThreadLocalRandom var0, double var1, double var3) {
      return (float)(var1 + var0.nextDouble() * (var3 - var1));
   }

   @Override
   public void onDisable() {
      this.fireFlyTrailList.clear();
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (mc.player.tickCount == 1) {
            for (FireFly.FireFlyTrail var3 : this.fireFlyTrailList) {
               var3.enabled = true;
            }
         }

         long var7 = System.currentTimeMillis();
         int var4 = mc.player.tickCount;
         int var5 = 0;

         for (int var6 = this.fireFlyTrailList.size(); var5 < var6; var5++) {
            this.fireFlyTrailList.get(var5).update(var7, var4);
         }

         this.fireFlyTrailList.removeIf(var0 -> var0.enabled);
         var5 = Math.round(this.delaySpavna.getValue());
         if (var4 % (var5 + 1) == 0 && this.fireFlyTrailList.size() < 40) {
            int var9 = this.getColor();
            this.fireFlyTrailList.add(new FireFly.FireFlyTrail(this.randomPosition(TEXT_34, TEXT_35), var9));
            if (this.fireFlyTrailList.size() < 40) {
               this.fireFlyTrailList.add(new FireFly.FireFlyTrail(this.randomPosition(TEXT_36, TEXT_37), var9));
            }
         }
      } else {
         this.fireFlyTrailList.clear();
      }
   }

   private int addTrailSegment(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16, int var17
   ) {
      double var18 = var10 - var4;
      double var20 = var12 - var6;
      double var22 = var14 - var8;
      if (var18 * var18 + var20 * var20 + var22 * var22 < amount8) {
         return 0;
      }

      double var24 = -var22;
      double var26 = var18;
      double var28 = Math.sqrt(var24 * var24 + var26 * var26);
      if (var28 < amount9) {
         var24 = var16;
         var26 = 0.0;
      } else {
         var24 = var24 / var28 * var16;
         var26 = var26 / var28 * var16;
      }

      float var30 = ColorHelper.getRed(var17) / TEXT_75;
      float var31 = ColorHelper.getGreen(var17) / TEXT_76;
      float var32 = ColorHelper.getBlue(var17) / TEXT_77;
      float var33 = ColorHelper.getAlpha(var17) / TEXT_78;
      var1.addVertex(var2, (float)(var4 - var3.x + var24), (float)(var6 - var3.y), (float)(var8 - var3.z + var26))
         .setUv(0.0F, 0.0F)
         .setColor(var30, var31, var32, var33);
      var1.addVertex(var2, (float)(var4 - var3.x - var24), (float)(var6 - var3.y), (float)(var8 - var3.z - var26))
         .setUv(0.0F, 1.0F)
         .setColor(var30, var31, var32, var33);
      var1.addVertex(var2, (float)(var10 - var3.x - var24), (float)(var12 - var3.y), (float)(var14 - var3.z - var26))
         .setUv(1.0F, 1.0F)
         .setColor(var30, var31, var32, var33);
      var1.addVertex(var2, (float)(var10 - var3.x + var24), (float)(var12 - var3.y), (float)(var14 - var3.z + var26))
         .setUv(1.0F, 0.0F)
         .setColor(var30, var31, var32, var33);
      return 4;
   }

   private Vec3 randomPosition(double var1, double var3) {
      Vec3 var5 = mc.player.position();
      ThreadLocalRandom var6 = ThreadLocalRandom.current();
      Vec3 var7 = var5.add(randomRange(var6, -var1, var1), randomRange(var6, -var3 / TEXT_39, var3), randomRange(var6, -var1, var1));
      double var8 = var1 / TEXT_40;

      for (int var10 = 0; var10 < 8; var10++) {
         BlockPos var11 = BlockPos.containing(var7);
         boolean var12 = !mc.level.getBlockState(var11).getCollisionShape(mc.level, var11).isEmpty();
         double var13 = Math.hypot(var7.x - var5.x, var7.z - var5.z);
         if (!var12 && var13 >= var8) {
            break;
         }

         var7 = var5.add(randomRange(var6, -var1, var1), randomRange(var6, -var3 / TEXT_41, var3), randomRange(var6, -var1, var1));
      }

      return var7;
   }

   private static float easeIn(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < TEXT_86 ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow(TEXT_87 * var0 + 2.0F, TEXT_88) / 2.0F;
   }

   public FireFly() {
      super(FIREFLY, SVETLYACHKI_AROUND_IGROKA, Category.RENDER);
      this.modeTsveta = new MultiChoiceSetting(
         MODE_TSVETA, new ModuleOption(SLUCHAYNYY), new ModuleOption(SVOY), new ModuleOption(KLIENT)
      );
      this.color = new ColorSetting(COLOR, false, TEXT_31).visibleWhen(() -> this.modeTsveta.matchesOption(SVOY2));
      this.temnyySled = new CheckboxSetting(TEMNYY_SLED, false);
      this.glow = new CheckboxSetting(GLOW, false);
      this.delaySpavna = new SliderSetting(DELAY_SPAVNA, TEXT_32, 1.0F, TEXT_33).setValue4(1.0F);
      this.fireFlyTrailList = new ArrayList<>(40);
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_FIRE_FLY)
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
      this.eventListener2 = this::render;
      this.addSettings(this.modeTsveta, this.color, this.temnyySled, this.glow, this.delaySpavna);
   }

   private void render(WorldRenderEvent var1) {
      if (!this.fireFlyTrailList.isEmpty() && mc.player != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = mc.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         this.setDirection(var3.yRot(), var3.xRot());
         long var5 = System.currentTimeMillis();
         Vec3 var7 = mc.player.getEyePosition();
         Matrix4f var8 = var1.getPoseStack().last().pose();
         boolean var9 = this.temnyySled.getValue();
         boolean var10 = this.glow.getValue();
         int var11 = this.fireFlyTrailList.size() > 24 ? 2 : 1;
         BufferBuilder var12 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var13 = 0;

         for (FireFly.FireFlyTrail var15 : this.fireFlyTrailList) {
            float var16 = var15.value5;
            if (!(var16 < TEXT_42)) {
               double var17 = var15.position2.x - var7.x;
               double var19 = var15.position2.y + TEXT_43 - var7.y;
               double var21 = var15.position2.z - var7.z;
               float var23 = (float)(var17 * var17 + var19 * var19 + var21 * var21);
               float var24 = Mth.sqrt(var23);
               int var25 = var15.count;
               if (var25 >= 2) {
                  int var26 = ColorHelper.withAlpha(var15.count3, ColorHelper.getAlpha(var15.count3) / TEXT_44 * var16);
                  int var27 = var9 ? scaleColor(var26, TEXT_45) : var26;
                  float var28 = value18 + TEXT_46 * Mth.clamp(1.0F - (var24 - TEXT_47) / TEXT_48, 0.0F, 1.0F) * TEXT_49;

                  for (int var29 = var11; var29 < var25; var29 += var11) {
                     int var30 = var29 - var11;
                     float var31 = (float)var29 / var25;
                     float var32 = easeIn(var31);
                     int var33 = ColorHelper.withAlpha(var27, ColorHelper.getAlpha(var27) / TEXT_50 * var16 * var32);
                     float var34 = getBrightness(var33) * TEXT_51 * var31 * (ColorHelper.getAlpha(var33) / TEXT_52);
                     var33 = ColorHelper.lerpColor(var33, ColorHelper.withAlpha(-1, ColorHelper.getAlpha(var33) / TEXT_53), var34);
                     var13 += this.addTrailSegment(
                        var12,
                        var8,
                        var4,
                        var15.amounts[var30],
                        var15.amounts2[var30],
                        var15.amounts3[var30],
                        var15.amounts[var29],
                        var15.amounts2[var29],
                        var15.amounts3[var29],
                        var28,
                        var33
                     );
                  }
               }

               float var44 = (TEXT_54 + TEXT_55 * Mth.clamp(1.0F - (var24 - TEXT_56) / TEXT_57, 0.0F, 1.0F)) * TEXT_58;

               for (int var46 = 0; var46 < var15.count2; var46++) {
                  FireFly.FireFlySpark var49 = var15.fireFlySparks[var46];
                  float var52 = (float)var49.getProgress(var5);
                  if (!(var52 >= 1.0F)) {
                     int var54 = ColorHelper.lerpColor(-1, var15.count3, var52);
                     var54 = ColorHelper.withAlpha(
                        var54, ColorHelper.getAlpha(var15.count3) / TEXT_59 * var16 * (1.0F - var52 * var52 * var52)
                     );
                     double var58 = Mth.lerp(var2, var49.amount4, var49.amount) - var4.x;
                     double var61 = Mth.lerp(var2, var49.amount5, var49.amount2) - var4.y;
                     double var35 = Mth.lerp(var2, var49.amount6, var49.amount3) - var4.z;
                     this.renderFireFly(var12, var8, var58, var61, var35, var44, var44, var54);
                     var13 += 4;
                  }
               }

               if (var10) {
                  int var47 = ColorHelper.withAlpha(var15.count3, ColorHelper.getAlpha(var15.count3) / TEXT_60 * var16);
                  float var50 = ColorHelper.getAlpha(var47) / TEXT_61 * getBrightness(var47) * TEXT_62;
                  int var53 = ColorHelper.lerpColor(var47, ColorHelper.withAlpha(-1, ColorHelper.getAlpha(var47) / TEXT_63), var50);
                  int var56 = scaleColor(var53, TEXT_64);
                  var56 = ColorHelper.withAlpha(var56, ColorHelper.getAlpha(var56) / TEXT_65 * TEXT_66);
                  double var59 = Mth.lerp(var2, var15.position.x, var15.position2.x) - var4.x;
                  double var62 = Mth.lerp(var2, var15.position.y, var15.position2.y) - var4.y;
                  double var63 = Mth.lerp(var2, var15.position.z, var15.position2.z) - var4.z;
                  float var37 = TEXT_67 * var16 * TEXT_68;
                  this.renderFireFly(var12, var8, var59, var62, var63, var37, var37, var56);
                  var13 += 4;
               }
            }
         }

         this.uploadMesh(var12, identifier2, var13);
         BufferBuilder var38 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         byte var39 = 0;

         for (FireFly.FireFlyTrail var41 : this.fireFlyTrailList) {
            float var18 = var41.value5;
            if (!(var18 < TEXT_69)) {
               int var42 = ColorHelper.withAlpha(var41.count3, ColorHelper.getAlpha(var41.count3) / TEXT_70 * var18);
               double var20 = Mth.lerp(var2, var41.position.x, var41.position2.x) - var4.x;
               double var22 = Mth.lerp(var2, var41.position.y, var41.position2.y) - var4.y;
               double var43 = Mth.lerp(var2, var41.position.z, var41.position2.z) - var4.z;
               float var45 = TEXT_71 * var18;
               float var48 = ColorHelper.getAlpha(var42) / TEXT_72 * getBrightness(var42) * TEXT_73;
               int var51 = ColorHelper.lerpColor(var42, ColorHelper.withAlpha(-1, ColorHelper.getAlpha(var42) / TEXT_74), var48);
               this.renderFireFly(var38, var8, var20, var22, var43, var45, var45, var51);
               var39 += 4;
            }
         }

         this.uploadMesh(var38, identifier, var39);
      }
   }

   private int getColor() {
      if (this.modeTsveta.matchesOption(SLUCHAYNYY2)) {
         return Color.getHSBColor(ThreadLocalRandom.current().nextFloat(), 1.0F, 1.0F).getRGB() | TEXT_38;
      } else {
         return this.modeTsveta.matchesOption(KLIENT2) ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
      }
   }

   private void setDirection(float var1, float var2) {
      float var3 = (float)Math.toRadians(-var1);
      float var4 = (float)Math.toRadians(var2);
      float var5 = Mth.cos(var3);
      float var6 = Mth.sin(var3);
      float var7 = Mth.cos(var4);
      float var8 = Mth.sin(var4);
      this.value12 = var5;
      this.value13 = 0.0F;
      this.value14 = -var6;
      this.value15 = var8 * var6;
      this.value16 = var7;
      this.value17 = var8 * var5;
   }

   private void uploadMesh(BufferBuilder var1, Identifier var2, int var3) {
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
               var5 = RenderSystem.getDevice().createBuffer(() -> FIREFLY3, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = mc.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> FIREFLY2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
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

   private static int scaleColor(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorHelper.packArgb(
         (int)(ColorHelper.getRed(var0) * var1),
         (int)(ColorHelper.getGreen(var0) * var1),
         (int)(ColorHelper.getBlue(var0) * var1),
         ColorHelper.getAlpha(var0)
      );
   }

   private static float getBrightness(int var0) {
      return (ColorHelper.getRed(var0) + ColorHelper.getGreen(var0) + ColorHelper.getBlue(var0)) / TEXT_85;
   }

   private final class FireFlyTrail {
      public final double[] amounts = new double[8];
      public final double[] amounts2 = new double[8];
      public final double[] amounts3 = new double[8];
      public final long[] times = new long[8];
      public int count;
      public final FireFly.FireFlySpark[] fireFlySparks = new FireFly.FireFlySpark[6];
      public int count2;
      public Vec3 position;
      public Vec3 position2;
      public final int count3;
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public final long time;
      public long time2;
      public int count4;
      public float value5;
      public float value6;
      public boolean enabled;
      public float value7;
      public int count5;
      public static final double TEXT_1 = 360.0;
      public static final double TEXT_2 = 0.08;
      public static final double TEXT_3 = 0.175;
      public static final double TEXT_4 = -0.075;
      public static final double TEXT_5 = 0.1;
      public static final double TEXT_6 = 300.5;
      public static final double TEXT_7 = 900.5;
      public static final float TEXT_8 = 5500.0F;
      public static final float TEXT_9 = 0.02F;
      public static final double TEXT_10 = 300.5;
      public static final double TEXT_11 = 900.5;
      public static final double TEXT_12 = 360.0;
      public static final float TEXT_13 = 0.065F;
      public static final float TEXT_14 = 1.005F;
      public static final float TEXT_15 = 1.02F;
      public static final float TEXT_16 = 0.1F;
      public static final float TEXT_17 = 0.3F;
      public static final float TEXT_18 = 0.003921569F;
      public static final long TEXT_19 = 400L;

      public void pushHistory(double var1, double var3, double var5, long var7) {
         if (this.count == 8) {
            System.arraycopy(this.amounts, 1, this.amounts, 0, 7);
            System.arraycopy(this.amounts2, 1, this.amounts2, 0, 7);
            System.arraycopy(this.amounts3, 1, this.amounts3, 0, 7);
            System.arraycopy(this.times, 1, this.times, 0, 7);
            this.count = 7;
         }

         this.amounts[this.count] = var1;
         this.amounts2[this.count] = var3;
         this.amounts3[this.count] = var5;
         this.times[this.count] = var7;
         this.count++;
      }

      public void update(long var1, int var3) {
         this.update();
         if (var1 - this.time2 >= this.count4) {
            this.count4 = (int)FireFly.randomRange(TEXT_10, TEXT_11);
            this.time2 = var1;
            this.value = FireFly.randomRange(0.0, TEXT_12);
         }

         this.value2 = Mth.lerp(TEXT_13, this.value2, this.value);
         this.value3 = this.value3 / TEXT_14;
         this.value4 = this.value4 / TEXT_15;
         float var4 = -Mth.sin((float)Math.toRadians(this.value2)) * this.value3;
         float var5 = Mth.cos((float)Math.toRadians(this.value2)) * this.value3;
         this.position = this.position2;
         if (--this.count5 <= 0) {
            this.count5 = 3;
            if (MinecraftAccess.mc.level != null) {
               float var6 = TEXT_16;
               AABB var7 = new AABB(
                  this.position2.x - var6 / 2.0F,
                  this.position2.y,
                  this.position2.z - var6 / 2.0F,
                  this.position2.x + var6 / 2.0F,
                  this.position2.y + var6,
                  this.position2.z + var6 / 2.0F
               );
               this.value7 = MinecraftAccess.mc.level.noCollision(var7) ? 1.0F : TEXT_17;
            } else {
               this.value7 = 1.0F;
            }
         }

         this.position2 = this.position2.add(var4 / this.value7, this.value4 / this.value7, var5 / this.value7);
         if (this.getFadeProgress(var1) >= 1.0F) {
            this.value6 = 0.0F;
            if (this.value5 < TEXT_18) {
               this.enabled = true;
            }
         }

         this.pushHistory(this.position2.x, this.position2.y, this.position2.z, var1 + TEXT_19);
         this.removeExpired(var1);
         if ((var3 & 1) == 0) {
            this.addSpark(this.position2, var1);
         }

         for (int var8 = 0; var8 < this.count2; var8++) {
            this.fireFlySparks[var8].updatePosition();
         }

         this.updateSparks(var1);
      }

      public FireFlyTrail(Vec3 var2, int var3) {
         this.value = FireFly.randomRange(0.0, TEXT_1);
         this.value2 = this.value;
         this.value3 = FireFly.randomRange(TEXT_2, TEXT_3);
         this.value4 = FireFly.randomRange(TEXT_4, TEXT_5);
         this.time = System.currentTimeMillis();
         this.time2 = this.time;
         this.count4 = (int)FireFly.randomRange(TEXT_6, TEXT_7);
         this.value5 = 0.0F;
         this.value6 = 1.0F;
         this.value7 = 1.0F;
         this.position2 = var2;
         this.position = var2;
         this.count3 = var3;

         for (int var4 = 0; var4 < 6; var4++) {
            this.fireFlySparks[var4] = new FireFly.FireFlySpark();
         }
      }

      public void addSpark(Vec3 var1, long var2) {
         if (this.count2 >= 6) {
            FireFly.FireFlySpark var4 = this.fireFlySparks[0];
            System.arraycopy(this.fireFlySparks, 1, this.fireFlySparks, 0, 5);
            this.fireFlySparks[5] = var4;
            this.count2 = 5;
         }

         this.fireFlySparks[this.count2++].spawn(var1, var2, 450);
      }

      public void update() {
         float var1 = TEXT_9;
         if (this.value5 < this.value6) {
            this.value5 = Math.min(this.value6, this.value5 + var1);
         } else if (this.value5 > this.value6) {
            this.value5 = Math.max(this.value6, this.value5 - var1);
         }
      }

      public void removeExpired(long var1) {
         int var3 = 0;

         for (int var4 = 0; var4 < this.count; var4++) {
            if (this.times[var4] > var1) {
               if (var3 != var4) {
                  this.amounts[var3] = this.amounts[var4];
                  this.amounts2[var3] = this.amounts2[var4];
                  this.amounts3[var3] = this.amounts3[var4];
                  this.times[var3] = this.times[var4];
               }

               var3++;
            }
         }

         this.count = var3;
      }

      public float getFadeProgress(long var1) {
         return Mth.clamp((float)(var1 - this.time) / TEXT_8, 0.0F, 1.0F);
      }

      public void updateSparks(long var1) {
         int var3 = 0;

         for (int var4 = 0; var4 < this.count2; var4++) {
            FireFly.FireFlySpark var5 = this.fireFlySparks[var4];
            if (!var5.canSpawn(var1)) {
               if (var3 != var4) {
                  FireFly.FireFlySpark var6 = this.fireFlySparks[var3];
                  this.fireFlySparks[var3] = var5;
                  this.fireFlySparks[var4] = var6;
               }

               var3++;
            }
         }

         this.count2 = var3;
      }
   }

   private static final class FireFlySpark {
      public double amount;
      public double amount2;
      public double amount3;
      public double amount4;
      public double amount5;
      public double amount6;
      public double amount7;
      public float value8;
      public float value9;
      public float value10;
      public long time3;
      public int count6;
      public static final float value11 = (float) (Math.PI * 2);
      public static final float TEXT_20 = -135.0F;
      public static final float TEXT_21 = 90.0F;
      public static final double TEXT_22 = 50.0;
      public static final double TEXT_23 = 1.2;

      public double getProgress(long var1) {
         return Mth.clamp((float)(var1 - this.time3) / this.count6, 0.0F, 1.0F);
      }

      public void updatePosition() {
         this.amount4 = this.amount;
         this.amount5 = this.amount2;
         this.amount6 = this.amount3;
         this.amount = this.amount + this.value8 * this.amount7;
         this.amount2 = this.amount2 + this.value9 * this.amount7;
         this.amount3 = this.amount3 + this.value10 * this.amount7;
         this.amount7 = this.amount7 / TEXT_23;
      }

      public FireFlySpark() {
      }

      public boolean canSpawn(long var1) {
         return var1 - this.time3 >= this.count6;
      }

      public void spawn(Vec3 var1, long var2, int var4) {
         ThreadLocalRandom var5 = ThreadLocalRandom.current();
         float var6 = var5.nextFloat() * value11;
         float var7 = (float)Math.toRadians(TEXT_20 + var5.nextFloat() * TEXT_21);
         this.value8 = Mth.sin(var6);
         this.value9 = Mth.cos(var7);
         this.value10 = Mth.cos(var6);
         this.time3 = var2;
         this.count6 = var4;
         this.amount7 = var5.nextDouble() / TEXT_22;
         this.amount = this.amount4 = var1.x;
         this.amount2 = this.amount5 = var1.y;
         this.amount3 = this.amount6 = var1.z;
      }
   }
}
