package dev.dimasik.client.module.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.mixin.RenderPipelinesMixin;
import dev.dimasik.mixin.RenderTypeMixin;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class Invoker extends Module {
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(Invoker.DIMASIK, Invoker.IMAGES_PARTICLES_BLOOM);
   private static final BlendFunction blendFunction = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);
   private static final int TEXT_110 = 3;
   private static final int TEXT_210 = 10;
   private static final int TEXT_310 = 16;
   private static final int TEXT_410 = 640;
   private static final float TEXT_5 = 0.1F;
   private static final float TEXT_6 = 1.0F;
   private static final float TEXT_7 = 380.0F;
   private static final float[] values = new float[]{0.0F, Invoker.value4, Invoker.value5};
   private static final float[] values2 = new float[]{1.0F, Invoker.TEXT_65, Invoker.TEXT_66};
   private static final float[] values3 = new float[]{Invoker.TEXT_67, Invoker.TEXT_68, Invoker.TEXT_69};
   private static final float[] values4 = new float[]{Invoker.TEXT_70, 1.0F, 1.0F};
   private static final float TEXT_8 = 0.8627451F;
   private static final float[] values5 = new float[640];
   private static final float[] values6 = new float[640];
   private static final float[] values7 = new float[640];
   private static final float[] values8 = new float[640];
   private static final RenderPipeline pipeline;
   public static final RenderType renderType;
   private static final RenderPipeline pipeline2;
   public static final RenderType renderType2;
   private final CheckboxSetting self;
   private final CheckboxSetting drugikh;
   private final CheckboxSetting otPervogoLitsa;
   private final CheckboxSetting kast;
   private final MultiChoiceSetting sled;
   private final SliderSetting dlinaSleda;
   private final SliderSetting strengthSleda;
   private final Map<UUID, ArrayDeque<Invoker.InvokerPosition>[]> map;
   private final Set<UUID> uUIDSet;
   private final Invoker.InvokerTargetState[] invokerTargetStates;
   private int count3;
   private final int[] counts;
   private final float[] values9;
   private final float[] values10;
   private long time;
   private boolean enabled3;
   private int count4;
   private float value2;
   private float value3;
   private final EventListener<WorldRenderEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private static final float TEXT_9 = 0.1F;
   private static final float TEXT_10 = 0.1F;
   private static final float TEXT_11 = 0.1F;
   private static final double TEXT_12 = 0.56;
   private static final double TEXT_13 = 0.44;
   private static final double TEXT_14 = 0.65;
   private static final double TEXT_15 = 0.35;
   private static final String INVOKER = "Invoker";
   private static final String TRI_SFERY_AROUND = "Три сферы вокруг игрока";
   private static final String SELF = "Себя";
   private static final String DRUGIKH = "Других";
   private static final String OT_PERVOGO_LITSA = "От первого лица";
   private static final String KAST = "Каст";
   private static final String SLED = "След";
   private static final String NONE = "None";
   private static final String TRAIL = "Trail";
   private static final String FIRE = "Fire";
   private static final String DLINA_SLEDA = "Длина следа";
   private static final float TEXT_16 = 40.0F;
   private static final float TEXT_17 = 6.0F;
   private static final float TEXT_18 = 48.0F;
   private static final String STRENGTH_SLEDA = "Сила следа";
   private static final float TEXT_19 = 0.7F;
   private static final float TEXT_20 = 0.3F;
   private static final float TEXT_21 = 0.1F;
   private static final long TEXT_22 = -1L;
   private static final long TEXT_23 = -1L;
   private static final float TEXT_24 = 380.0F;
   private static final float TEXT_25 = 1.70158F;
   private static final String NONE2 = "None";
   private static final String FIRE2 = "Fire";
   private static final long TEXT_26 = 1000000L;
   private static final float TEXT_27 = 1000.0F;
   private static final float TEXT_28 = 0.12F;
   private static final float TEXT_29 = 0.88F;
   private static final float TEXT_30 = 2.1F;
   private static final double TEXT_31 = 0.08F;
   private static final float TEXT_32 = 3.0F;
   private static final float TEXT_33 = 1.2F;
   private static final float TEXT_34 = 0.1F;
   private static final float TEXT_35 = 2.8F;
   private static final double TEXT_36 = 0.085;
   private static final float TEXT_37 = 0.45F;
   private static final float TEXT_38 = 2.1F;
   private static final double TEXT_39 = 0.08F;
   private static final float TEXT_40 = 3.0F;
   private static final float TEXT_41 = 1.2F;
   private static final float TEXT_42 = 0.1F;
   private static final float TEXT_43 = 2.8F;
   private static final double TEXT_44 = 0.085;
   private static final float TEXT_45 = 0.01F;
   private static final float TEXT_46 = 0.02F;
   private static final float TEXT_47 = 0.8627451F;
   private static final float TEXT_48 = 0.01F;
   private static final float TEXT_49 = 0.02F;
   private static final float TEXT_50 = 0.6F;
   private static final float TEXT_51 = 0.534902F;
   private static final float TEXT_52 = 0.09F;
   private static final float TEXT_53 = 0.64F;
   private static final float TEXT_54 = 0.09F;
   private static final float TEXT_55 = 0.55F;
   private static final float TEXT_56 = 0.02F;
   private static final float TEXT_57 = 0.5F;
   private static final float TEXT_58 = 0.01F;
   private static final float TEXT_59 = 0.5176471F;
   private static final float TEXT_60 = 0.74509805F;
   private static final float TEXT_61 = 0.25490198F;
   private static final float TEXT_62 = 0.48000002F;
   private static final float TEXT_63 = 0.55F;
   private static final float TEXT_64 = 0.7F;
   private static final String NONE3 = "None";
   private static final String NONE4 = "None";
   private static final String DIMASIK = "dimasik";
   private static final String IMAGES_PARTICLES_BLOOM = "images/particles/bloom.png";
   private static final float value4 = (float) (Math.PI * 2.0 / 3.0);
   private static final float value5 = (float) (Math.PI * 4.0 / 3.0);
   private static final float TEXT_65 = 0.2509804F;
   private static final float TEXT_66 = 0.54901963F;
   private static final float TEXT_67 = 0.32156864F;
   private static final float TEXT_68 = 0.8235294F;
   private static final float TEXT_69 = 0.3529412F;
   private static final float TEXT_70 = 0.14117648F;
   private static final double TEXT_71 = 10.0;
   private static final double amount7 = Math.PI;
   private static final double amount8 = Math.PI / 2;
   private static final double TEXT_72 = 10.0;
   private static final double amount9 = Math.PI;
   private static final double amount10 = Math.PI / 2;
   private static final double TEXT_73 = 16.0;
   private static final double amount11 = Math.PI;
   private static final double TEXT_74 = 2.0;
   private static final double TEXT_75 = 16.0;
   private static final double amount12 = Math.PI;
   private static final double TEXT_76 = 2.0;
   private static final String DIMASIK_PIPELINE_INVOKER = "dimasik/pipeline/invoker_sphere";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final String DIMASIK_INVOKER_SPHERE = "dimasik_invoker_sphere";
   private static final String DIMASIK_PIPELINE_INVOKER2 = "dimasik/pipeline/invoker_bloom";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_INVOKER_BLOOM = "dimasik_invoker_bloom";
   private static final String SAMPLER02 = "Sampler0";

   private float getProgress() {
      return this.time < 0L ? 1.0F : Mth.clamp((float)(System.currentTimeMillis() - this.time) / TEXT_24, 0.0F, 1.0F);
   }

   private void addCircle(VertexConsumer var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (!(var6 < TEXT_56)) {
         for (int var11 = 0; var11 < 640; var11++) {
            float var12 = values8[var11];
            var1.addVertex(var2, var3 + values5[var11] * var6, var4 + values6[var11] * var6, var5 + values7[var11] * var6)
               .setUv(0.0F, 0.0F)
               .setColor(var7 * var12, var8 * var12, var9 * var12, var10);
         }
      }
   }

   private void renderTargets(VertexConsumer var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, boolean var12) {
      for (int var13 = 0; var13 < this.count3; var13++) {
         Invoker.InvokerTargetState var14 = this.invokerTargetStates[var13];
         ArrayDeque[] var15 = this.map.get(var14.uUID);
         if (var15 != null && var14.count >= 0) {
            ArrayDeque var16 = var15[var14.count];
            if (!var16.isEmpty()) {
               int var17 = var16.size();
               int var18 = 0;
               float var19 = values2[var14.count2];
               float var20 = values3[var14.count2];
               float var21 = values4[var14.count2];

               for (Invoker.InvokerPosition var23 : (Iterable<Invoker.InvokerPosition>) (Iterable) var16) {
                  float var24 = (float)(var23.amount - var3);
                  float var25 = (float)(var23.amount2 - var5);
                  float var26 = (float)(var23.amount3 - var7);
                  float var27 = fadeByLength(var24, var25, var26);
                  if (var27 <= TEXT_58) {
                     var18++;
                  } else {
                     float var28 = var17 <= 1 ? 0.0F : (float)var18 / (var17 - 1);
                     float var29 = (1.0F - var28) * (1.0F - var28);
                     float var30 = Mth.clamp(TEXT_59 * var29 * var11 * var27, 0.0F, 1.0F);
                     float var31 = var19;
                     float var32 = var20;
                     float var33 = var21;
                     if (var12) {
                        var31 = Math.min(1.0F, Mth.lerp(var29, var31, 1.0F));
                        var32 = Math.min(1.0F, Mth.lerp(var29, var32, TEXT_60));
                        var33 = Math.min(1.0F, Mth.lerp(var29, var33, TEXT_61));
                     }

                     this.drawTriangle(var1, var2, var24, var25, var26, var9, var10, TEXT_62 * (TEXT_63 + TEXT_64 * var29), var31, var32, var33, var30);
                     var18++;
                  }
               }
            }
         }
      }
   }

   private void handleKey(KeyInputEvent var1) {
      if (this.kast.getValue() && mc.player != null && mc.gui.screen() == null) {
         if (var1.getCount2() == 1) {
            byte var2 = switch (var1.getCount()) {
               case 65 -> 1;
               case 68 -> 2;
               case 87 -> 0;
               default -> -1;
            };
            if (var2 >= 0) {
               this.applyPose(var2);
            }
         }
      }
   }

   private void addPosition(UUID var1, int var2, double var3, double var5, double var7, int var9) {
      ArrayDeque[] var10 = this.map.computeIfAbsent(var1, var0 -> createQueues());
      ArrayDeque var11 = var10[var2];
      Invoker.InvokerPosition var12 = var11.size() >= var9 ? (Invoker.InvokerPosition)var11.removeLast() : null;
      if (var12 == null) {
         var12 = new Invoker.InvokerPosition();
      }

      var12.amount = var3;
      var12.amount2 = var5;
      var12.amount3 = var7;
      var11.addFirst(var12);

      while (var11.size() > var9) {
         var11.removeLast();
      }
   }

   private static ArrayDeque<Invoker.InvokerPosition>[] createQueues() {
      ArrayDeque[] var0 = new ArrayDeque[3];

      for (int var1 = 0; var1 < 3; var1++) {
         var0[var1] = new ArrayDeque();
      }

      return var0;
   }

   private void applyPose(int var1) {
      float var2 = easeOutCubic(this.getProgress());
      float[] var3 = new float[3];
      float[] var4 = new float[3];

      for (int var5 = 0; var5 < 3; var5++) {
         var3[var5] = Mth.lerp(var2, this.values9[var5], values[var5]);
         var4[var5] = Mth.lerp(var2, this.values10[var5], 1.0F);
      }

      this.count4 = this.counts[0];
      this.value2 = var3[0];
      this.value3 = var4[0];
      this.values9[0] = var3[1];
      this.values9[1] = var3[2];
      this.values9[2] = values[2];
      this.values10[0] = var4[1];
      this.values10[1] = var4[2];
      this.values10[2] = 0.0F;
      this.counts[0] = this.counts[1];
      this.counts[1] = this.counts[2];
      this.counts[2] = var1;
      this.enabled3 = true;
      this.time = System.currentTimeMillis();
   }

   @Override
   public void onDisable() {
      this.map.clear();
      this.counts[0] = 0;
      this.counts[1] = 1;
      this.counts[2] = 2;
      this.reset();
      super.onDisable();
   }

   private void onRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = var1.getPosition();
         Camera var4 = mc.gameRenderer.mainCamera();
         PoseStack var5 = var1.getPoseStack();
         Matrix4f var6 = var5.last().pose();
         boolean var7 = mc.options.getCameraType().isFirstPerson();
         boolean var8 = !this.sled.matchesOption(NONE2);
         boolean var9 = this.sled.matchesOption(FIRE2);
         int var10 = this.dlinaSleda.getValue().intValue();
         float var11 = this.strengthSleda.getValue();
         float var12 = (float)(System.currentTimeMillis() % TEXT_26) / TEXT_27;
         double var13 = var3.x;
         double var15 = var3.y;
         double var17 = var3.z;
         float var19 = var4.yRot();
         float var20 = var4.xRot();
         this.uUIDSet.clear();
         this.count3 = 0;

         for (Player var22 : mc.level.players()) {
            if (var22 != null && !var22.isSpectator()) {
               boolean var23 = var22 == mc.player;
               if (var23 ? this.self.getValue() && (!var7 || this.otPervogoLitsa.getValue()) : this.drugikh.getValue()) {
                  UUID var24 = var22.getUUID();
                  this.uUIDSet.add(var24);
                  double var25 = Mth.lerp(var2, var22.xo, var22.getX());
                  double var27 = Mth.lerp(var2, var22.yo, var22.getY());
                  double var29 = Mth.lerp(var2, var22.zo, var22.getZ());
                  float var31 = Mth.lerp(var2, var22.yBodyRotO, var22.yBodyRot);
                  double var32 = Math.toRadians(var31);
                  double var34 = var27 + var22.getBbHeight();
                  float var36 = this.kast.getValue() && var23 ? easeOutCubic(this.getProgress()) : 1.0F;
                  float var37 = this.kast.getValue() && var23 ? easeOutBack(this.getProgress()) : 1.0F;

                  for (int var38 = 0; var38 < 3 && this.count3 < this.invokerTargetStates.length; var38++) {
                     float var39 = values[var38];
                     float var40 = 1.0F;
                     float var41 = 1.0F;
                     if (this.kast.getValue() && var23) {
                        var39 = Mth.lerp(var36, this.values9[var38], values[var38]);
                        var40 = Mth.lerp(var36, this.values10[var38], 1.0F);
                        if (this.enabled3 && var38 == 2) {
                           var41 = TEXT_28 + TEXT_29 * var37;
                        }
                     }

                     float var42 = 1.0F * var40 * (1.0F + (float)(Math.sin(var12 * TEXT_30 + var39) * TEXT_31));
                     float var43 = var12 * 2.0F + var39 + (float)var32;
                     float var44 = (float)Math.sin(var43 * TEXT_32 + var12 * TEXT_33);
                     double var45 = var25 + Math.cos(var43) * var42;
                     double var47 = var34 + var44 * TEXT_34 * var40 + Math.sin(var12 * TEXT_35 + var39) * TEXT_36 * var40;
                     double var49 = var29 + Math.sin(var43) * var42;
                     if (var8 && var40 > TEXT_37) {
                        this.addPosition(var24, var38, var45, var47, var49, var10);
                     }

                     Invoker.InvokerTargetState var51 = this.invokerTargetStates[this.count3++];
                     var51.uUID = var24;
                     var51.count = var38;
                     var51.count2 = this.kast.getValue() && var23 ? this.counts[var38] : var38;
                     var51.value = var41;
                     var51.amount4 = var45;
                     var51.amount5 = var47;
                     var51.amount6 = var49;
                  }

                  if (this.kast.getValue() && var23 && this.count4 >= 0 && var36 < 1.0F && this.count3 < this.invokerTargetStates.length) {
                     float var64 = Mth.lerp(var36, this.value3, 0.0F);
                     float var65 = this.value2;
                     float var66 = 1.0F * var64 * (1.0F + (float)(Math.sin(var12 * TEXT_38 + var65) * TEXT_39));
                     float var67 = var12 * 2.0F + var65 + (float)var32;
                     float var68 = (float)Math.sin(var67 * TEXT_40 + var12 * TEXT_41);
                     Invoker.InvokerTargetState var69 = this.invokerTargetStates[this.count3++];
                     var69.uUID = var24;
                     var69.count = -1;
                     var69.count2 = this.count4;
                     var69.value = 1.0F - var36;
                     var69.amount4 = var25 + Math.cos(var67) * var66;
                     var69.amount5 = var34 + var68 * TEXT_42 * var64 + Math.sin(var12 * TEXT_43 + var65) * TEXT_44 * var64;
                     var69.amount6 = var29 + Math.sin(var67) * var66;
                  }
               }
            }
         }

         this.map.keySet().removeIf(var1x -> !this.uUIDSet.contains(var1x));
         if (this.getProgress() >= 1.0F) {
            this.enabled3 = false;
            this.count4 = -1;
         }

         if (this.count3 != 0) {
            VertexConsumer var52 = var1.getGeometryBatch().getConsumer(renderType);

            for (int var53 = 0; var53 < this.count3; var53++) {
               Invoker.InvokerTargetState var55 = this.invokerTargetStates[var53];
               float var57 = (float)(var55.amount4 - var13);
               float var59 = (float)(var55.amount5 - var15);
               float var26 = (float)(var55.amount6 - var17);
               float var62 = fadeByLength(var57, var59, var26);
               if (!(var62 <= TEXT_45) && !(var55.value < TEXT_46)) {
                  this.addCircle(
                     var52, var6, var57, var59, var26, var55.value, values2[var55.count2], values3[var55.count2], values4[var55.count2], TEXT_47 * var62
                  );
               }
            }

            VertexConsumer var54 = var1.getGeometryBatch().getConsumer(renderType2);

            for (int var56 = 0; var56 < this.count3; var56++) {
               Invoker.InvokerTargetState var58 = this.invokerTargetStates[var56];
               float var60 = (float)(var58.amount4 - var13);
               float var61 = (float)(var58.amount5 - var15);
               float var63 = (float)(var58.amount6 - var17);
               float var28 = fadeByLength(var60, var61, var63);
               if (!(var28 <= TEXT_48) && !(var58.value < TEXT_49)) {
                  this.drawTriangle(
                     var54,
                     var5,
                     var60,
                     var61,
                     var63,
                     var19,
                     var20,
                     TEXT_50 * var58.value,
                     values2[var58.count2],
                     values3[var58.count2],
                     values4[var58.count2],
                     TEXT_51 * var28
                  );
               }
            }

            if (var8) {
               this.renderTargets(var54, var5, var13, var15, var17, var19, var20, var11, var9);
            }
         }
      }
   }

   public Invoker() {
      super(INVOKER, TRI_SFERY_AROUND, Category.RENDER);
      this.self = new CheckboxSetting(SELF, true);
      this.drugikh = new CheckboxSetting(DRUGIKH, false);
      this.otPervogoLitsa = new CheckboxSetting(OT_PERVOGO_LITSA, false);
      this.kast = new CheckboxSetting(KAST, false);
      this.sled = new MultiChoiceSetting(
         SLED, new ModuleOption(NONE), new ModuleOption(TRAIL), new ModuleOption(FIRE)
      );
      this.dlinaSleda = new SliderSetting(DLINA_SLEDA, TEXT_16, TEXT_17, TEXT_18).setValue4(1.0F).visibleWhen(() -> !this.sled.matchesOption(NONE4));
      this.strengthSleda = new SliderSetting(STRENGTH_SLEDA, TEXT_19, TEXT_20, 2.0F).setValue4(TEXT_21).visibleWhen(() -> !this.sled.matchesOption(NONE3));
      this.map = new HashMap<>();
      this.uUIDSet = new HashSet<>();
      this.invokerTargetStates = new Invoker.InvokerTargetState[96];
      this.counts = new int[]{0, 1, 2};
      this.values9 = new float[]{values[0], values[1], values[2]};
      this.values10 = new float[]{1.0F, 1.0F, 1.0F};
      this.time = TEXT_22;
      this.count4 = -1;
      this.eventListener = this::onRender;
      this.eventListener2 = this::handleKey;
      this.addSettings(this.self, this.drugikh, this.otPervogoLitsa, this.kast, this.sled, this.dlinaSleda, this.strengthSleda);

      for (int var1 = 0; var1 < this.invokerTargetStates.length; var1++) {
         this.invokerTargetStates[var1] = new Invoker.InvokerTargetState();
      }
   }

   private void drawTriangle(
      VertexConsumer var1,
      PoseStack var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      float var13 = var8 * TEXT_57;
      var2.pushPose();
      var2.translate(var3, var4, var5);
      var2.mulPose(Axis.YP.rotationDegrees(-var6));
      var2.mulPose(Axis.XP.rotationDegrees(var7));
      Matrix4f var14 = var2.last().pose();
      var1.addVertex(var14, -var13, var13, 0.0F).setUv(0.0F, 1.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, var13, var13, 0.0F).setUv(1.0F, 1.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, var13, -var13, 0.0F).setUv(1.0F, 0.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, -var13, -var13, 0.0F).setUv(0.0F, 0.0F).setColor(var9, var10, var11, var12);
      var2.popPose();
   }

   private void reset() {
      for (int var1 = 0; var1 < 3; var1++) {
         this.values9[var1] = values[var1];
         this.values10[var1] = 1.0F;
      }

      this.time = TEXT_23;
      this.enabled3 = false;
      this.count4 = -1;
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 10; var1++) {
         double var2 = var1 / TEXT_71 * amount7 - amount8;
         double var4 = (var1 + 1) / TEXT_72 * amount9 - amount10;

         for (int var6 = 0; var6 < 16; var6++) {
            double var7 = var6 / TEXT_73 * amount11 * TEXT_74;
            double var9 = (var6 + 1) / TEXT_75 * amount12 * TEXT_76;
            var0 = computeDirection(var0, var2, var7);
            var0 = computeDirection(var0, var4, var7);
            var0 = computeDirection(var0, var4, var9);
            var0 = computeDirection(var0, var2, var9);
         }
      }

      pipeline = RenderPipelinesMixin.register(
         PipelineBuilder.create(PipelineBuilder.snippet)
            .withLocation(DIMASIK_PIPELINE_INVOKER)
            .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
            .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
            .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
            .setEnabled(true)
            .withCull(true)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
            .build2()
      );
      renderType = RenderTypeMixin.create(DIMASIK_INVOKER_SPHERE, RenderSetup.builder(pipeline).createRenderSetup());
      pipeline2 = RenderPipelinesMixin.register(
         PipelineBuilder.create(PipelineBuilder.snippet)
            .withLocation(DIMASIK_PIPELINE_INVOKER2)
            .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
            .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
            .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
            .setEnabled(false)
            .withCull(false)
            .withBlend(blendFunction)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
            .withSampler(SAMPLER0)
            .build2()
      );
      renderType2 = RenderTypeMixin.create(DIMASIK_INVOKER_BLOOM, RenderSetup.builder(pipeline2).withTexture(SAMPLER02, identifier).createRenderSetup());
   }

   private static float fadeByLength(float var0, float var1, float var2) {
      float var3 = var0 * var0 + var1 * var1 + var2 * var2;
      if (var3 < TEXT_52) {
         return 0.0F;
      } else {
         return var3 >= TEXT_53 ? 1.0F : (var3 - TEXT_54) / TEXT_55;
      }
   }

   private static int computeDirection(int var0, double var1, double var3) {
      float var5 = (float)(Math.cos(var3) * Math.cos(var1));
      float var6 = (float)Math.sin(var1);
      float var7 = (float)(Math.sin(var3) * Math.cos(var1));
      values5[var0] = var5 * TEXT_9;
      values6[var0] = var6 * TEXT_10;
      values7[var0] = var7 * TEXT_11;
      values8[var0] = (float)Mth.clamp(TEXT_12 + TEXT_13 * Math.max(0.0, var6 * TEXT_14 + var7 * TEXT_15), 0.0, 1.0);
      return var0 + 1;
   }

   private static float easeOutCubic(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float easeOutBack(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = TEXT_25;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   private static final class InvokerPosition {
      public double amount;
      public double amount2;
      public double amount3;

      public InvokerPosition() {
      }
   }

   private static final class InvokerTargetState {
      public UUID uUID;
      public int count;
      public int count2;
      public float value;
      public double amount4;
      public double amount5;
      public double amount6;

      public InvokerTargetState() {
      }
   }
}
