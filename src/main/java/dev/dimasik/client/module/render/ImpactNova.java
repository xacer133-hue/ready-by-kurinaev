package dev.dimasik.client.module.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.EntityRenderEvent;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.lwjgl.system.MemoryStack;

public final class ImpactNova extends Module {
   public static final int TEXT_110 = -65282;
   private static final int TEXT_210 = 6;
   private static final int TEXT_310 = 336;
   private static final float TEXT_42 = 0.16F;
   private static final float TEXT_5 = 0.34F;
   private static final float TEXT_6 = 0.55F;
   private static final ImpactNova.ImpactNovaParams impactNovaParams = new ImpactNova.ImpactNovaParams(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   private final MultiChoiceSetting vid;
   private final CheckboxSetting colorTemy;
   private final ColorSetting color;
   private final SliderSetting masshtab;
   private final SliderSetting strength;
   private final SliderSetting dlitelnost;
   private final List<ImpactNova.NovaImpact> novaImpactList;
   private final Random random;
   private final RenderPipeline pipeline;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<EntityRenderEvent> eventListener2;
   private static final String IMPACTNOVA = "ImpactNova";
   private static final String SHEYDERNAYA_NAKLADKA_MODEL = "Шейдерная накладка на модель после удара";
   private static final String VID = "Вид";
   private static final String IMPULS = "Импульс";
   private static final String SZHIGANIE = "Сжигание";
   private static final String COLOR_TEMY = "Цвет темы";
   private static final String COLOR = "Цвет";
   private static final int TEXT_7 = -7643905;
   private static final String MASSHTAB = "Масштаб";
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 0.1F;
   private static final String STRENGTH = "Сила";
   private static final float TEXT_10 = 0.3F;
   private static final float TEXT_11 = 0.1F;
   private static final String DLITELNOST = "Длительность";
   private static final float TEXT_12 = 1.4F;
   private static final float TEXT_13 = 0.4F;
   private static final float TEXT_14 = 3.0F;
   private static final float TEXT_15 = 0.1F;
   private static final String DIMASIK_IMPACT_NOVA = "dimasik/impact_nova_model";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String IMPACT_NOVA_MODEL = "impact_nova_model";
   private static final String IMPACTNOVA2 = "ImpactNova";
   private static final String MASKSAMPLER = "MaskSampler";
   private static final double TEXT_16 = 0.001;
   private static final int TEXT_17 = -65282;
   private static final double TEXT_18 = 0.25;
   private static final float TEXT_19 = 0.1F;
   private static final float TEXT_20 = 1000.0F;
   private static final float TEXT_21 = 0.002F;
   private static final float TEXT_22 = 0.2F;
   private static final float TEXT_23 = 0.2F;
   private static final double TEXT_24 = 0.5;
   private static final float value = 1.0E-5F;
   private static final float TEXT_25 = 0.55F;
   private static final float TEXT_26 = 0.5F;
   private static final float TEXT_27 = 0.2F;
   private static final float TEXT_28 = 0.2F;
   private static final float TEXT_29 = 0.16F;
   private static final float TEXT_30 = 0.65999997F;
   private static final float TEXT_31 = 0.34F;
   private static final float TEXT_32 = 255.0F;
   private static final float TEXT_33 = 255.0F;
   private static final float TEXT_34 = 255.0F;
   private static final String MASKSAMPLER2 = "MaskSampler";
   private static final String IMPACTNOVA3 = "ImpactNova";
   private static final String SZHIGANIE2 = "Сжигание";
   private static final float TEXT_35 = 6.0F;
   private static final float TEXT_36 = 15.0F;
   private static final float TEXT_37 = 10.0F;
   private static final float TEXT_38 = 0.1F;
   private static final float TEXT_39 = 1000.0F;
   private static final String IMPACTNOVAOVERLAY = "impactNovaOverlay";
   private static final String IMPACTNOVAUNIFORMS = "impactNovaUniforms";

   private float easeOutCubic4(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * TEXT_35 - TEXT_36) + TEXT_37);
   }

   public ImpactNova() {
      super(IMPACTNOVA, SHEYDERNAYA_NAKLADKA_MODEL, Category.RENDER);
      this.vid = new MultiChoiceSetting(VID, new ModuleOption(IMPULS), new ModuleOption(SZHIGANIE));
      this.colorTemy = new CheckboxSetting(COLOR_TEMY, true);
      this.color = new ColorSetting(COLOR, false, TEXT_7).visibleWhen(() -> !this.colorTemy.getValue());
      this.masshtab = new SliderSetting(MASSHTAB, 1.0F, TEXT_8, 2.0F).setValue4(TEXT_9);
      this.strength = new SliderSetting(STRENGTH, 1.0F, TEXT_10, 2.0F).setValue4(TEXT_11);
      this.dlitelnost = new SliderSetting(DLITELNOST, TEXT_12, TEXT_13, TEXT_14).setValue4(TEXT_15);
      this.novaImpactList = new ArrayList<>();
      this.random = new Random();
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_IMPACT_NOVA)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(IMPACT_NOVA_MODEL))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(IMPACTNOVA2, UniformType.UNIFORM_BUFFER)
         .withSampler(MASKSAMPLER)
         .build2();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::applyOutline;
      this.addSettings(this.vid, this.colorTemy, this.color, this.masshtab, this.strength, this.dlitelnost);
   }

   private void render(RenderTarget var1, RenderTarget var2, List<ImpactNova.ImpactNovaParams> var3) {
      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      GpuBuffer var5 = null;

      try {
         MemoryStack var6 = MemoryStack.stackPush();

         try {
            int var7 = this.colorTemy.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.color.getValue();
            Std140Builder var8 = Std140Builder.onStack(var6, 336)
               .putVec4(this.getBurnFactor(), this.strength.getValue(), var3.size(), this.masshtab.getValue())
               .putVec4(
                  ColorHelper.getRed(var7) / TEXT_32,
                  ColorHelper.getGreen(var7) / TEXT_33,
                  ColorHelper.getBlue(var7) / TEXT_34,
                  1.0F
               )
               .putVec4(var1.width, var1.height, 0.0F, 0.0F);

            for (int var9 = 0; var9 < 6; var9++) {
               ImpactNova.ImpactNovaParams var10 = var9 < var3.size() ? (ImpactNova.ImpactNovaParams)var3.get(var9) : impactNovaParams;
               var8.putVec4(var10.centerU(), var10.centerV(), var10.blockScale(), var10.seed());
            }

            for (int var24 = 0; var24 < 6; var24++) {
               ImpactNova.ImpactNovaParams var27 = var24 < var3.size() ? (ImpactNova.ImpactNovaParams)var3.get(var24) : impactNovaParams;
               var8.putVec4(var27.hitLocalX(), var27.hitLocalY(), 0.0F, 0.0F);
            }

            for (int var25 = 0; var25 < 6; var25++) {
               ImpactNova.ImpactNovaParams var28 = var25 < var3.size() ? (ImpactNova.ImpactNovaParams)var3.get(var25) : impactNovaParams;
               var8.putVec4(var28.progress(), var28.age(), var28.envelope(), var28.growth());
            }

            ByteBuffer var26 = var8.get();
            var5 = RenderSystem.getDevice().createBuffer(() -> IMPACTNOVAUNIFORMS, 128, var26);
            RenderPass var29 = var4.createRenderPass(() -> IMPACTNOVAOVERLAY, var2.getColorTextureView(), Optional.empty());

            try {
               var29.setPipeline(this.pipeline);
               var29.bindTexture(MASKSAMPLER2, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var29.setUniform(IMPACTNOVA3, var5);
               var29.draw(3, 1, 0, 0);
            } catch (Throwable var21) {
               if (var29 != null) {
                  try {
                     var29.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var29 != null) {
               var29.close();
            }
         } catch (Throwable var22) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var19) {
                  var22.addSuppressed(var19);
               }
            }

            throw var22;
         }

         if (var6 != null) {
            var6.close();
         }
      } finally {
         if (var5 != null) {
            var5.close();
         }
      }
   }

   private boolean isNearCamera(Entity var1) {
      if (var1 != null && mc.gameRenderer != null) {
         Vec3 var2 = mc.gameRenderer.mainCamera().position();
         return var1.getBoundingBox().inflate(TEXT_18).contains(var2);
      } else {
         return false;
      }
   }

   private Vec3 getInterpolatedPosition(Entity var1) {
      float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      return new Vec3(Mth.lerp(var2, var1.xo, var1.getX()), Mth.lerp(var2, var1.yo, var1.getY()), Mth.lerp(var2, var1.zo, var1.getZ()));
   }

   private void update() {
      long var1 = System.currentTimeMillis();
      long var3 = (long)(Math.max(this.dlitelnost.getValue(), TEXT_38) * TEXT_39);
      Iterator var5 = this.novaImpactList.iterator();

      while (var5.hasNext()) {
         ImpactNova.NovaImpact var6 = (ImpactNova.NovaImpact)var5.next();
         if (var6.target == null || var6.target.isRemoved() || var1 - var6.startedAt >= var3) {
            var5.remove();
         }
      }
   }

   public boolean isImpacted(Entity var1) {
      if (this.isEnabled() && var1 != null) {
         if (this.isNearCamera(var1)) {
            return false;
         }

         this.update();

         for (ImpactNova.NovaImpact var3 : this.novaImpactList) {
            if (var3.target == var1) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean updateNova() {
      this.update();
      return this.isEnabled() && !this.novaImpactList.isEmpty();
   }

   private float computeScale(Vec3 var1, float var2, float var3) {
      float var4 = var2 * TEXT_26;
      float var5 = Float.POSITIVE_INFINITY;
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      int var9 = 0;

      for (float var13 : new float[]{0.0F, var3}) {
         for (float var17 : new float[]{-var4, var4}) {
            for (float var21 : new float[]{-var4, var4}) {
               Vector2f var22 = WorldToScreen.toNormalizedScreen(var1.add(var17, var13, var21), false);
               if (var22 != null) {
                  var5 = Math.min(var5, var22.x);
                  var6 = Math.min(var6, var22.y);
                  var7 = Math.max(var7, var22.x);
                  var8 = Math.max(var8, var22.y);
                  var9++;
               }
            }
         }
      }

      if (var9 < 2) {
         return 0.0F;
      }

      float var23 = (var7 - var5) / Math.max(var2, TEXT_27);
      float var24 = (var8 - var6) / Math.max(var3, TEXT_28);
      return Math.max(var23, var24);
   }

   @Override
   public void onDisable() {
      this.novaImpactList.clear();
   }

   public void render(RenderTarget var1, RenderTarget var2) {
      if (this.updateNova()) {
         long var3 = System.currentTimeMillis();
         float var5 = Math.max(this.dlitelnost.getValue(), TEXT_19);
         float var6 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var7 = (float)var1.width / Math.max(var1.height, 1);
         ArrayList var8 = new ArrayList(6);

         for (ImpactNova.NovaImpact var10 : List.copyOf(this.novaImpactList)) {
            if (var8.size() >= 6) {
               break;
            }

            if (!this.isNearCamera(var10.target)) {
               float var11 = (float)(var3 - var10.startedAt) / TEXT_20;
               float var12 = Math.clamp(var11 / var5, 0.0F, 1.0F);
               float var13 = this.getNovaAlpha(var12);
               if (!(var13 <= TEXT_21)) {
                  ImpactNova.ImpactNovaParams var14 = this.createParams(var10, var6, var7, var12, var11, var13);
                  if (var14 != null) {
                     var8.add(var14);
                  }
               }
            }
         }

         if (!var8.isEmpty()) {
            this.render(var1, var2, var8);
         }
      }
   }

   private float project(Vec3 var1, float var2) {
      float var3 = (float)Math.toRadians(var2);
      Vec3 var4 = new Vec3(Math.cos(var3), 0.0, Math.sin(var3));
      Vec3 var5 = new Vec3(-Math.sin(var3), 0.0, Math.cos(var3));
      Vec3 var6 = new Vec3(0.0, 1.0, 0.0);
      Vector2f var7 = WorldToScreen.toNormalizedScreen(var1, false);
      if (var7 == null) {
         return 0.0F;
      }

      float var8 = 0.0F;

      for (Vec3 var12 : new Vec3[]{var4, var6, var5}) {
         Vector2f var13 = WorldToScreen.toNormalizedScreen(var1.add(var12), false);
         if (var13 != null) {
            var8 = Math.max(var8, (float)Math.hypot(var13.x - var7.x, var13.y - var7.y));
         }
      }

      return var8;
   }

   private float easeOutCubic(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   private float getBurnFactor() {
      return this.vid.matchesOption(SZHIGANIE2) ? 1.0F : 0.0F;
   }

   private ImpactNova.ImpactNovaParams createParams(ImpactNova.NovaImpact var1, float var2, float var3, float var4, float var5, float var6) {
      Entity var7 = var1.target;
      Vec3 var8 = this.getInterpolatedPosition(var7);
      float var9 = Math.max(var7.getBbHeight(), TEXT_22);
      float var10 = Math.max(var7.getBbWidth(), TEXT_23);
      Vec3 var11 = var8.add(0.0, var9 * TEXT_24, 0.0);
      Vector2f var12 = WorldToScreen.toNormalizedScreen(var11, true);
      if (var12 == null) {
         return null;
      }

      float var13 = this.project(var11, var7.getYRot(var2));
      var13 = Math.max(var13, this.computeScale(var8, var10, var9));
      if (var13 < value) {
         return null;
      }

      Vector2f var14 = WorldToScreen.toNormalizedScreen(var8.add(var1.localHit), false);
      if (var14 == null) {
         return null;
      }

      float var15 = (var14.x - var12.x) * var3 / var13;
      float var16 = (var14.y - var12.y) / var13;
      return new ImpactNova.ImpactNovaParams(
         var12.x, var12.y, var13, var1.seed, var15, var16, var4, var5, var6, this.easeOutCubic(Math.clamp(var4 / TEXT_25, 0.0F, 1.0F))
      );
   }

   private void applyOutline(EntityRenderEvent var1) {
      if (this.isEnabled() && this.isImpacted(var1.getEntity())) {
         var1.getEntityRenderState().outlineColor = TEXT_17;
      }
   }

   private float getNovaAlpha(float var1) {
      float var2 = this.easeOutCubic4(Math.clamp(var1 / TEXT_29, 0.0F, 1.0F));
      float var3 = this.easeOutCubic4(Math.clamp((var1 - TEXT_30) / TEXT_31, 0.0F, 1.0F));
      return var2 * (1.0F - var3);
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getEntity() != null && var1.getPlayer() == mc.player) {
         Entity var2 = var1.getEntity();
         Vec3 var3 = this.findHitPosition(var1).subtract(this.getInterpolatedPosition(var2));
         this.novaImpactList.removeIf(var1x -> var1x.target == var2);
         this.novaImpactList.add(new ImpactNova.NovaImpact(var2, var3, System.currentTimeMillis(), this.random.nextFloat()));

         while (this.novaImpactList.size() > 6) {
            this.novaImpactList.removeFirst();
         }
      }
   }

   private Vec3 findHitPosition(InteractEvent var1) {
      if (mc.hitResult instanceof EntityHitResult var2 && var2.getEntity() == var1.getEntity()) {
         return var2.getLocation();
      } else {
         AABB var4 = var1.getEntity().getBoundingBox().inflate(TEXT_16);
         Vec3 var5 = var1.getPlayer().getEyePosition();
         return var4.clip(var5, var4.getCenter()).orElse(var4.getCenter());
      }
   }

   private record NovaImpact(Entity target, Vec3 localHit, long startedAt, float seed) {
   }

   private record ImpactNovaParams(
      float centerU, float centerV, float blockScale, float seed, float hitLocalX, float hitLocalY, float progress, float age, float envelope, float growth
   ) {
   }
}
