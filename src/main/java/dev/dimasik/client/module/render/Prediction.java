package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.NativeImage;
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
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.GuiScaleUtil;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class Prediction extends Module {
   private static final float value = (float) (Math.PI / 180.0);
   private static final int TEXT_210 = 44;
   private static final double TEXT_310 = 0.1;
   private static final int TEXT_410 = 12;
   private static final int TEXT_5 = 400;
   private static final double TEXT_6 = 128.0;
   private static final float TEXT_7 = 10.0F;
   private static final float[] values = new float[]{Prediction.TEXT_105, 0.0F, Prediction.TEXT_106};
   private static final int count = ColorHelper.packArgb(255, 0, 0, Prediction.TEXT_107);
   private static final Prediction.PredictionProfile predictionProfile = new Prediction.PredictionProfile(
      Prediction.ENDER_ZHEMCHUG, Prediction.ProjectileKind.THROWN, Prediction.TEXT_108, Prediction.TEXT_109, Prediction.TEXT_110, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile2 = new Prediction.PredictionProfile(
      Prediction.SNEZHKI_I_YAYTSA, Prediction.ProjectileKind.THROWN, Prediction.TEXT_111, Prediction.TEXT_112, Prediction.TEXT_113, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile3 = new Prediction.PredictionProfile(
      Prediction.ZELYA, Prediction.ProjectileKind.THROWN, Prediction.TEXT_114, Prediction.TEXT_115, Prediction.TEXT_116, Prediction.TEXT_117, false
   );
   private static final Prediction.PredictionProfile predictionProfile4 = new Prediction.PredictionProfile(
      Prediction.BUTYLKI_OPYTA, Prediction.ProjectileKind.THROWN, Prediction.TEXT_118, Prediction.TEXT_119, Prediction.TEXT_120, Prediction.TEXT_121, false
   );
   private static final Prediction.PredictionProfile predictionProfile5 = new Prediction.PredictionProfile(
      Prediction.VETROZARYAD, Prediction.ProjectileKind.STRAIGHT, 0.0, 1.0, Prediction.TEXT_122, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile6 = new Prediction.PredictionProfile(
      Prediction.TREZUBETS, Prediction.ProjectileKind.ARROW, Prediction.TEXT_123, Prediction.TEXT_124, Prediction.TEXT_125, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile7 = new Prediction.PredictionProfile(
      Prediction.ARBALET, Prediction.ProjectileKind.ARROW, Prediction.TEXT_126, Prediction.TEXT_127, Prediction.TEXT_128, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile8 = new Prediction.PredictionProfile(
      Prediction.LUK, Prediction.ProjectileKind.ARROW, Prediction.TEXT_129, Prediction.TEXT_130, 0.0F, 0.0F, false
   );
   private static final Prediction.PredictionProfile predictionProfile9 = new Prediction.PredictionProfile(
      Prediction.UDOCHKA, Prediction.ProjectileKind.BOBBER, Prediction.TEXT_131, Prediction.TEXT_132, 0.0F, 0.0F, true
   );
   private static final float TEXT_8 = 0.5F;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final EventListener<WorldRenderEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private final List<Prediction.PredictionResult> predictionResultList;
   private final List<Prediction.PredictionResult> predictionResultList2;
   private long time;
   private ClientLevel level;
   private final Map<Integer, Prediction.PredictionTrailEntry> map;
   private static final Identifier identifier = Identifier.fromNamespaceAndPath(Prediction.DIMASIK, Prediction.DYNAMIC_PREDICTION_VANILLA);
   private static final String TEXT_9 = "iVBORw0KGgoAAAANSUhEUgAAABAAAAAQBAMAAADt3eJSAAAAIVBMVEUAAACM9OIszbE0mYglhHQbe2sQXlELTUIMNzAGOTEDJiC5a2thAAAAAXRSTlMAQObYZgAAAFtJREFUeNpjwAo4OqB0swmE1WyS5rIAJGAiVJ7mBWIYas4szwLJOM1aNb0MKLc4HchwAzKWgBhmQAaXe+XMIisGIMOtvFwRpJhhabozUAYktCxtFZACsVYh2wwA2BYa2KT1S0MAAAAASUVORK5CYII=";
   private DynamicTexture dynamicTexture;
   private static final String PREDICTION = "Prediction";
   private static final String TRAEKTORIYA_METATELNYKH_PREDMETOV = "Траектория метательных предметов";
   private static final String DIMASIK_PREDICTION_TRAIL = "dimasik/prediction_trail";
   private static final String DIMASIK_PREDICTION_BOX = "dimasik/prediction_box";
   private static final String DIMASIK_PREDICTION_POTIONS = "dimasik/prediction_potions";
   private static final long time2 = Long.MIN_VALUE;
   private static final String PREDICTION_TRAIL = "prediction_trail";
   private static final String PREDICTION_TRAIL2 = "prediction_trail";
   private static final String PREDICTION_TRAIL3 = "prediction_trail";
   private static final String PREDICTION_BOX = "prediction_box";
   private static final long time3 = Long.MIN_VALUE;
   private static final float value2 = (float) (Math.PI / 180.0);
   private static final float value3 = (float) (Math.PI / 180.0);
   private static final float value4 = (float) (Math.PI / 180.0);
   private static final float value5 = (float) (Math.PI / 180.0);
   private static final float value6 = (float) (Math.PI / 180.0);
   private static final double TEXT_10 = 0.1;
   private static final float value7 = (float) (Math.PI / 180.0);
   private static final float value8 = (float) Math.PI;
   private static final float value9 = (float) (Math.PI / 180.0);
   private static final float value10 = (float) Math.PI;
   private static final float value11 = (float) (Math.PI / 180.0);
   private static final float value12 = (float) (Math.PI / 180.0);
   private static final float TEXT_11 = -5.0F;
   private static final float TEXT_12 = 5.0F;
   private static final double amount = 1.0E-6;
   private static final double TEXT_13 = 0.3;
   private static final double TEXT_14 = 0.3;
   private static final double TEXT_15 = 0.6;
   private static final double TEXT_16 = 0.5;
   private static final float TEXT_17 = 0.1F;
   private static final double TEXT_18 = 0.05;
   private static final double TEXT_19 = 0.99;
   private static final float TEXT_20 = 3.0F;
   private static final double amount2 = 1.0E-4;
   private static final double TEXT_21 = 16384.0;
   private static final double TEXT_22 = 0.8;
   private static final double amount3 = Double.MAX_VALUE;
   private static final double TEXT_23 = 0.3;
   private static final double amount4 = Double.MAX_VALUE;
   private static final double amount5 = Double.MAX_VALUE;
   private static final double amount6 = Double.MAX_VALUE;
   private static final double amount7 = -Double.MAX_VALUE;
   private static final double amount8 = -Double.MAX_VALUE;
   private static final double amount9 = -Double.MAX_VALUE;
   private static final double TEXT_24 = 2.0;
   private static final long TEXT_25 = 600000L;
   private static final float TEXT_26 = 1000.0F;
   private static final double amount10 = 1.0E-8;
   private static final float TEXT_27 = 0.25F;
   private static final double TEXT_28 = 0.025;
   private static final float TEXT_29 = 0.5F;
   private static final float TEXT_30 = 0.5F;
   private static final double TEXT_31 = 0.035;
   private static final double TEXT_32 = 0.035;
   private static final float TEXT_33 = 3.0F;
   private static final float TEXT_34 = 4.0F;
   private static final String INSTANT_DAMAGE = "instant_damage";
   private static final String POISON = "poison";
   private static final String SLOWNESS = "slowness";
   private static final String WEAKNESS = "weakness";
   private static final String INVISIBILITY = "invisibility";
   private static final String INSTANT_HEALTH = "instant_health";
   private static final String REGENERATION = "regeneration";
   private static final String FIRE_RESISTANCE = "fire_resistance";
   private static final String STRENGTH = "strength";
   private static final String WATER_BREATHING = "water_breathing";
   private static final String NIGHT_VISION = "night_vision";
   private static final String JUMP_BOOST = "jump_boost";
   private static final String SPEED = "speed";
   private static final int TEXT_35 = -44976;
   private static final int TEXT_36 = -11468976;
   private static final int TEXT_37 = -11513601;
   private static final int TEXT_38 = -6908266;
   private static final int TEXT_39 = -16726016;
   private static final int TEXT_40 = -38476;
   private static final int TEXT_41 = -16738616;
   private static final int TEXT_42 = -10223416;
   private static final int TEXT_43 = -16711786;
   private static final int TEXT_44 = -10158081;
   private static final int TEXT_45 = -16777216;
   private static final String TEXT_46 = ", ";
   private static final double TEXT_47 = 0.92;
   private static final double amount11 = 1.0E-8;
   private static final double TEXT_48 = 0.02;
   private static final double TEXT_49 = 0.55F;
   private static final float TEXT_50 = 0.93F;
   private static final float TEXT_51 = 0.07F;
   private static final float TEXT_52 = 4.0F;
   private static final double TEXT_53 = 0.78;
   private static final double TEXT_54 = 0.004;
   private static final double TEXT_55 = 0.58;
   private static final float TEXT_56 = 0.5F;
   private static final float TEXT_57 = 0.9F;
   private static final double TEXT_58 = 0.65;
   private static final double TEXT_59 = 1.15;
   private static final double TEXT_60 = 0.93;
   private static final float TEXT_61 = 200.0F;
   private static final float value13 = (float) (Math.PI * 2);
   private static final float TEXT_62 = 44.0F;
   private static final float value14 = (float) (Math.PI * 2);
   private static final float TEXT_63 = 44.0F;
   private static final float TEXT_64 = 44.0F;
   private static final float TEXT_65 = 44.0F;
   private static final double TEXT_66 = 0.06;
   private static final double amount12 = 1.0E-8;
   private static final double amount13 = 1.0E-6;
   private static final double TEXT_67 = 0.012;
   private static final double TEXT_68 = 0.007;
   private static final float TEXT_69 = 0.05F;
   private static final float TEXT_70 = 0.45F;
   private static final float TEXT_71 = 1.1F;
   private static final float TEXT_72 = 0.58F;
   private static final float TEXT_73 = 0.42F;
   private static final float TEXT_74 = 13.0F;
   private static final float TEXT_75 = 6.0F;
   private static final float TEXT_76 = 255.0F;
   private static final String NEIZVESTNO = "Неизвестно";
   private static final float TEXT_77 = 0.01F;
   private static final float TEXT_78 = 0.01F;
   private static final float TEXT_79 = 20.0F;
   private static final float TEXT_80 = 255.0F;
   private static final String TEXT_81 = "%.1fс";
   private static final String TEXT_82 = "%.1f блоков";
   private static final String TEXT_83 = "%.1fс";
   private static final float TEXT_84 = 20.0F;
   private static final String TEXT_85 = " · ";
   private static final float TEXT_86 = 34.0F;
   private static final float TEXT_87 = 8.0F;
   private static final float TEXT_88 = 26.0F;
   private static final float TEXT_89 = 14.0F;
   private static final float TEXT_90 = 8.0F;
   private static final float TEXT_91 = 26.0F;
   private static final float TEXT_92 = 8.0F;
   private static final float TEXT_93 = 5.0F;
   private static final float TEXT_94 = 16.0F;
   private static final float TEXT_95 = 16.0F;
   private static final float TEXT_96 = 8.0F;
   private static final float TEXT_97 = 5.0F;
   private static final float TEXT_98 = 16.0F;
   private static final float TEXT_99 = 16.0F;
   private static final float TEXT_100 = 6.0F;
   private static final float TEXT_101 = 8.0F;
   private static final float TEXT_102 = 6.0F;
   private static final String TEXT_103 = "iVBORw0KGgoAAAANSUhEUgAAABAAAAAQBAMAAADt3eJSAAAAIVBMVEUAAACM9OIszbE0mYglhHQbe2sQXlELTUIMNzAGOTEDJiC5a2thAAAAAXRSTlMAQObYZgAAAFtJREFUeNpjwAo4OqB0swmE1WyS5rIAJGAiVJ7mBWIYas4szwLJOM1aNb0MKLc4HchwAzKWgBhmQAaXe+XMIisGIMOtvFwRpJhhabozUAYktCxtFZACsVYh2wwA2BYa2KT1S0MAAAAASUVORK5CYII=";
   private static final String CANNOT_DECODE_BUNDLED = "Cannot decode bundled vanilla pearl";
   private static final String PREDICTION_VANILLA_PEARL = "Prediction vanilla pearl";
   private static final String PREDICTION2 = "prediction";
   private static final String PREDICTIONVERTICES = "predictionVertices";
   private static final double TEXT_104 = 0.3;
   private static final float TEXT_105 = -10.0F;
   private static final float TEXT_106 = 10.0F;
   private static final double TEXT_107 = 255.0;
   private static final String ENDER_ZHEMCHUG = "Эндер жемчуг";
   private static final double TEXT_108 = 0.03;
   private static final double TEXT_109 = 0.99;
   private static final float TEXT_110 = 1.5F;
   private static final String SNEZHKI_I_YAYTSA = "Снежки и яйца";
   private static final double TEXT_111 = 0.03;
   private static final double TEXT_112 = 0.99;
   private static final float TEXT_113 = 1.5F;
   private static final String ZELYA = "Зелья";
   private static final double TEXT_114 = 0.05;
   private static final double TEXT_115 = 0.99;
   private static final float TEXT_116 = 0.5F;
   private static final float TEXT_117 = -20.0F;
   private static final String BUTYLKI_OPYTA = "Бутыльки опыта";
   private static final double TEXT_118 = 0.07;
   private static final double TEXT_119 = 0.99;
   private static final float TEXT_120 = 0.7F;
   private static final float TEXT_121 = -20.0F;
   private static final String VETROZARYAD = "Ветрозаряд";
   private static final float TEXT_122 = 1.5F;
   private static final String TREZUBETS = "Трезубец";
   private static final double TEXT_123 = 0.05;
   private static final double TEXT_124 = 0.99;
   private static final float TEXT_125 = 2.5F;
   private static final String ARBALET = "Арбалет";
   private static final double TEXT_126 = 0.05;
   private static final double TEXT_127 = 0.99;
   private static final float TEXT_128 = 3.15F;
   private static final String LUK = "Лук";
   private static final double TEXT_129 = 0.05;
   private static final double TEXT_130 = 0.99;
   private static final String UDOCHKA = "Удочка";
   private static final double TEXT_131 = 0.03;
   private static final double TEXT_132 = 0.92;
   private static final String DIMASIK = "dimasik";
   private static final String DYNAMIC_PREDICTION_VANILLA = "dynamic/prediction_vanilla_pearl";

   private int renderBox(BufferBuilder var1, Matrix4f var2, Vec3 var3, Entity var4) {
      AABB var5 = var4.getBoundingBox().inflate(TEXT_66);
      int var6 = count;
      Vec3[] var7 = new Vec3[]{
         new Vec3(var5.minX, var5.minY, var5.minZ),
         new Vec3(var5.maxX, var5.minY, var5.minZ),
         new Vec3(var5.maxX, var5.minY, var5.maxZ),
         new Vec3(var5.minX, var5.minY, var5.maxZ)
      };
      Vec3[] var8 = new Vec3[]{
         new Vec3(var5.minX, var5.maxY, var5.minZ),
         new Vec3(var5.maxX, var5.maxY, var5.minZ),
         new Vec3(var5.maxX, var5.maxY, var5.maxZ),
         new Vec3(var5.minX, var5.maxY, var5.maxZ)
      };
      int var9 = 0;

      for (int var10 = 0; var10 < 4; var10++) {
         int var11 = (var10 + 1) % 4;
         var9 += this.renderTrajectory(var1, var2, var3, var7[var10], var7[var11], var6);
         var9 += this.renderTrajectory(var1, var2, var3, var8[var10], var8[var11], var6);
         var9 += this.renderTrajectory(var1, var2, var3, var7[var10], var8[var10], var6);
      }

      return var9;
   }

   private int renderPath(BufferBuilder var1, Matrix4f var2, Vec3 var3, Prediction.PredictionResult var4, float var5) {
      List var6 = var4.path();
      int var7 = var6.size();
      Vec3[] var8 = new Vec3[var7];
      int[] var9 = new int[var7];

      for (int var10 = 0; var10 < var7; var10++) {
         Vec3 var11 = (Vec3)var6.get(var10);
         Vec3 var12 = ((Vec3)var6.get(Math.min(var7 - 1, var10 + 1))).subtract((Vec3)var6.get(Math.max(0, var10 - 1)));
         Vec3 var13 = var11.subtract(var3);
         Vec3 var14 = var12.cross(var13);
         double var15 = var13.length();
         var8[var10] = (var14.lengthSqr() < amount10 ? new Vec3(1.0, 0.0, 0.0) : var14.normalize())
            .scale(this.getGravity(var15) * (var4.spec() == predictionProfile3 ? TEXT_27 : 1.0F));
         var9[var10] = var4.spec() == predictionProfile3 ? this.getGradientColor((float)var10 / (var7 - 1)) : this.getTrailColor((float)var10 / (var7 - 1), var5, var15, var4.handheld());
      }

      byte var17 = 0;

      for (int var18 = 0; var18 < var7 - 1; var18++) {
         if (ColorHelper.getAlpha(var9[var18]) > 1 || ColorHelper.getAlpha(var9[var18 + 1]) > 1) {
            float var19 = (float)var18 / (var7 - 1);
            float var20 = (float)(var18 + 1) / (var7 - 1);
            Vec3 var21 = ((Vec3)var6.get(var18)).subtract(var3);
            Vec3 var22 = ((Vec3)var6.get(var18 + 1)).subtract(var3);
            this.addVertex(var1, var2, var21.add(var8[var18]), var19, 0.0F, var9[var18]);
            this.addVertex(var1, var2, var21.subtract(var8[var18]), var19, 1.0F, var9[var18]);
            this.addVertex(var1, var2, var22.subtract(var8[var18 + 1]), var20, 1.0F, var9[var18 + 1]);
            this.addVertex(var1, var2, var22.add(var8[var18 + 1]), var20, 0.0F, var9[var18 + 1]);
            var17 += 4;
         }
      }

      return var17;
   }

   private void clearTrails() {
      for (Prediction.PredictionTrailEntry var2 : this.map.values()) {
         var2.enabled = false;
      }

      for (Prediction.PredictionResult var11 : this.predictionResultList) {
         if (var11.spec() != predictionProfile3 && !var11.handheld() && var11.source() != null && !var11.source().isRemoved() && var11.impact() != null) {
            Prediction.PredictionTrailEntry var3 = this.map
               .computeIfAbsent(var11.source().getId(), var2x -> new Prediction.PredictionTrailEntry(this.getItemStack(var11.source())));
            var3.predictionResult = var11;
            var3.enabled = true;
            Entity var4 = ((Projectile)var11.source()).getOwner();
            var3.text = var4 == null ? NEIZVESTNO : var4.getName().getString();
         }
      }

      Iterator var10 = this.map.values().iterator();

      while (var10.hasNext()) {
         Prediction.PredictionTrailEntry var12 = (Prediction.PredictionTrailEntry)var10.next();
         var12.animation.setTargetValue(var12.enabled ? 1.0F : 0.0F);
         if (!var12.enabled && var12.animation.getValue() <= TEXT_77) {
            var10.remove();
         } else {
            Vector2f var13 = WorldToScreen.toScreen(var12.predictionResult.impact());
            if (var13 != null && !(var12.animation.getValue() <= TEXT_78)) {
               float var14 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
               float var5 = var12.enabled ? Math.max(0.0F, var12.predictionResult.ticks() - var14) / TEXT_79 : 0.0F;
               RenderContext.setValue(TEXT_80 * var12.animation.getValue());

               try {
                  this.renderItemRow(var13, var12.text, String.format(Locale.ROOT, TEXT_81, var5), var12.itemStack);
               } finally {
                  RenderContext.resetValue();
               }
            }
         }
      }

      this.renderImpacts();
   }

   private Prediction.PredictionRequest simulate(Prediction.PredictionProfile var1, Vec3 var2, double var3, float var5, float var6) {
      float var7 = Mth.cos(-var6 * value7 - value8);
      float var8 = Mth.sin(-var6 * value9 - value10);
      float var9 = -Mth.cos(-var5 * value11);
      float var10 = Mth.sin(-var5 * value12);
      Vec3 var11 = new Vec3(-var8, Mth.clamp(-(var10 / var9), TEXT_11, TEXT_12), -var7);
      double var12 = var11.length();
      if (var12 < amount) {
         return null;
      }

      Vec3 var14 = new Vec3(var2.x - var8 * TEXT_13, var2.y + var3, var2.z - var7 * TEXT_14);
      return new Prediction.PredictionRequest(var1, var14, var11.scale(TEXT_15 / var12 + TEXT_16), true, false);
   }

   public Prediction() {
      super(PREDICTION, TRAEKTORIYA_METATELNYKH_PREDMETOV, Category.RENDER);
      this.pipeline = createPipeline(DIMASIK_PREDICTION_TRAIL, CompareOp.GREATER_THAN_OR_EQUAL);
      this.pipeline2 = createPipeline2(DIMASIK_PREDICTION_BOX, CompareOp.GREATER_THAN_OR_EQUAL);
      this.pipeline3 = createPipeline2(DIMASIK_PREDICTION_POTIONS, CompareOp.ALWAYS_PASS);
      this.eventListener = this::render16;
      this.eventListener2 = this::render;
      this.predictionResultList = new ArrayList<>();
      this.predictionResultList2 = new ArrayList<>();
      this.time = time2;
      this.map = new LinkedHashMap<>();
   }

   private void renderTrails(Matrix4f var1, Vec3 var2) {
      BufferBuilder var3 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;

      for (Prediction.PredictionResult var6 : this.predictionResultList) {
         if (var6.spec() != predictionProfile3 && var6.victim() != null) {
            var4 += this.renderBox(var3, var1, var2, var6.victim());
         }
      }

      this.uploadMesh(var3, var4, this.pipeline2);
   }

   private void update(float var1) {
      for (Prediction.PredictionRequest var3 : this.buildRequests(var1)) {
         this.addResult(this.predictionResultList, var3);
      }

      long var6 = mc.level.getGameTime();
      if (var6 != this.time) {
         this.time = var6;
         this.update();
      }

      for (Prediction.PredictionResult var5 : this.predictionResultList2) {
         if (var5.source() == null || !var5.source().isRemoved()) {
            this.predictionResultList.add(var5);
         }
      }
   }

   private boolean hasMultishot(ItemStack var1) {
      if (mc.level != null && var1 != null && !var1.isEmpty()) {
         Reference var2 = mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MULTISHOT);
         return EnchantmentHelper.getItemEnchantmentLevel(var2, var1) > 0;
      } else {
         return false;
      }
   }

   private int renderMarker(BufferBuilder var1, Matrix4f var2, Vec3 var3, Prediction.PredictionResult var4) {
      Prediction.PredictionMarker var5 = this.parseMarker(var4.item());
      Vec3 var6 = var4.impact().subtract(var3).add(0.0, TEXT_28, 0.0);
      Vec3 var7 = new Vec3(1.0, 0.0, 0.0);
      Vec3 var8 = new Vec3(0.0, 0.0, 1.0);
      double var9 = var5.radius();
      int var11 = this.renderArc(var1, var2, var6, var7, var8, 0.0, var9, TEXT_29, TEXT_30, this.withAlpha(var5.color(), 24));
      return var11 + this.renderArc(var1, var2, var6, var7, var8, var9 - TEXT_31, var9 + TEXT_32, 0.0F, 1.0F, this.withAlpha(var5.color(), 200));
   }

   private void renderPredictions(Matrix4f var1, Vec3 var2, float var3) {
      BufferBuilder var4 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var5 = 0;

      for (Prediction.PredictionResult var7 : this.predictionResultList) {
         if (var7.spec() == predictionProfile3) {
            var5 += this.renderPath(var4, var1, var2, var7, var3);
            if (var7.impact() != null && this.isValidPotion(var7)) {
               var5 += this.renderMarker(var4, var1, var2, var7);
            }
         }
      }

      this.uploadMesh(var4, var5, this.pipeline3);
   }

   private static RenderPipeline createPipeline(String var0, CompareOp var1) {
      return PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(var0)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(PREDICTION_TRAIL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(PREDICTION_TRAIL2))
         .setCompareOp(var1)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
   }

   private List<Prediction.PredictionRequest> buildRequests(float var1) {
      LocalPlayer var2 = mc.player;
      if (var2.isUsingItem()) {
         List var3 = this.predict(var2.getItemInHand(var2.getUsedItemHand()), true, var1);
         if (!var3.isEmpty()) {
            return var3;
         }
      }

      List var4 = this.predict(var2.getMainHandItem(), false, var1);
      return var4.isEmpty() ? this.predict(var2.getOffhandItem(), false, var1) : var4;
   }

   private int getGradientColor(float var1) {
      int var2 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var3 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);
      return ColorHelper.lerpColor(var2, var3, Mth.clamp(var1, 0.0F, 1.0F));
   }

   private int render(BufferBuilder var1, Matrix4f var2, Vec3 var3, Prediction.PredictionResult var4, float var5) {
      Vec3 var6 = var4.normal() == null ? this.computeDirection(var4.impact(), var3) : var4.normal();
      Vec3 var7 = var6.cross(Math.abs(var6.y) > TEXT_47 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0));
      if (var7.lengthSqr() < amount11) {
         return 0;
      }

      var7 = var7.normalize();
      Vec3 var8 = var6.cross(var7).normalize();
      Vec3 var9 = var4.impact().add(var6.scale(TEXT_48)).subtract(var3);
      double var10 = TEXT_49;
      int var12 = this.getGradientColor(1.0F);
      int var13 = 0;
      float var14 = TEXT_50 + TEXT_51 * Mth.sin(var5 * TEXT_52);
      var13 += this.renderArc(var1, var2, var9, var7, var8, var10 * TEXT_53 * var14, var10 * var14, 0.0F, 1.0F, this.withAlpha(var12, 235));
      var13 += this.renderArc(var1, var2, var9, var7, var8, TEXT_54, var10 * TEXT_55, TEXT_56, 0.0F, this.withAlpha(var12, 110));
      float var15 = var5 * TEXT_57 % 1.0F;
      float var16 = 1.0F - var15;
      double var17 = var10 * (TEXT_58 + var15 * TEXT_59);
      return var13 + this.renderArc(var1, var2, var9, var7, var8, var17 * TEXT_60, var17, 0.0F, 1.0F, this.withAlpha(var12, Math.round(TEXT_61 * var16 * var16)));
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorHelper.toVector4f(var6);
      var1.addVertex(var2, (float)var3.x, (float)var3.y, (float)var3.z).setUv(var4, var5).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private ItemStack getItemStack(Entity var1) {
      if (var1 instanceof ThrownEnderpearl) {
         return new ItemStack(Items.ENDER_PEARL);
      } else if (var1 instanceof ThrowableItemProjectile var3) {
         return var3.getItem().copyWithCount(1);
      } else if (var1 instanceof AbstractArrow var2) {
         return var2.getPickupItemStackOrigin().copyWithCount(1);
      } else if (var1 instanceof AbstractWindCharge) {
         return new ItemStack(Items.WIND_CHARGE);
      } else {
         return var1 instanceof FishingHook ? new ItemStack(Items.FISHING_ROD) : ItemStack.EMPTY;
      }
   }

   private int renderArc(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, double var8, float var10, float var11, int var12) {
      if (ColorHelper.getAlpha(var12) <= 1) {
         return 0;
      }

      byte var13 = 0;

      for (int var14 = 0; var14 < 44; var14++) {
         float var15 = value13 * var14 / TEXT_62;
         float var16 = value14 * (var14 + 1) / TEXT_63;
         Vec3 var17 = var4.scale(Mth.cos(var15)).add(var5.scale(Mth.sin(var15)));
         Vec3 var18 = var4.scale(Mth.cos(var16)).add(var5.scale(Mth.sin(var16)));
         float var19 = var14 / TEXT_64;
         float var20 = (var14 + 1) / TEXT_65;
         this.addVertex(var1, var2, var3.add(var17.scale(var6)), var19, var10, var12);
         this.addVertex(var1, var2, var3.add(var17.scale(var8)), var19, var11, var12);
         this.addVertex(var1, var2, var3.add(var18.scale(var8)), var20, var11, var12);
         this.addVertex(var1, var2, var3.add(var18.scale(var6)), var20, var10, var12);
         var13 += 4;
      }

      return var13;
   }

   private void reset() {
      this.predictionResultList.clear();
      this.map.clear();
      this.level = mc.level;
      this.predictionResultList2.clear();
      this.time = time3;
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private void uploadMesh(BufferBuilder var1, int var2, RenderPipeline var3) {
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
               var5 = RenderSystem.getDevice().createBuffer(() -> PREDICTIONVERTICES, 32, var4.vertexBuffer());
               RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var13 = var12.createRenderPass(
                  () -> PREDICTION2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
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

   private Prediction.PredictionRequest createRequest(Prediction.PredictionProfile var1, Vec3 var2, double var3, float var5, float var6) {
      LocalPlayer var7 = mc.player;
      Vec3 var8 = var7.getDeltaMovement();
      Vec3 var9 = new Vec3(
         -Mth.sin(var6 * value2) * Mth.cos(var5 * value3), -Mth.sin((var5 + var1.roll()) * value4), Mth.cos(var6 * value5) * Mth.cos(var5 * value6)
      );
      Vec3 var10 = var9.normalize().scale(var1.speed()).add(var8.x, var7.onGround() ? 0.0 : var8.y, var8.z);
      return new Prediction.PredictionRequest(var1, var2.add(0.0, var3 - TEXT_10, 0.0), var10, true, false);
   }

   private int getTrailColor(float var1, float var2, double var3, boolean var5) {
      float var6 = var5 ? Mth.clamp(var1 / TEXT_69, 0.0F, 1.0F) : 1.0F;
      float var7 = Mth.clamp(((float)var3 - TEXT_70) / TEXT_71, 0.0F, 1.0F);
      float var8 = TEXT_72 + TEXT_73 * Mth.sin(var1 * TEXT_74 - var2 * TEXT_75);
      return this.withAlpha(this.getGradientColor(var1), Math.round(TEXT_76 * var6 * var7 * var8));
   }

   private void render(Render2DEvent var1) {
      if (mc.level != null && mc.player != null && this.level == mc.level) {
         RenderContext.setMatrix(new Matrix4f());
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            this.clearTrails();
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
         }
      } else {
         this.reset();
      }
   }

   private void render(WorldRenderEvent var1) {
      Vec3 var2 = mc.gameRenderer.mainCamera().position();
      Matrix4f var3 = var1.getPoseStack().last().pose();
      float var4 = (float)(System.currentTimeMillis() % TEXT_25) / TEXT_26;
      BufferBuilder var5 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var6 = 0;

      for (Prediction.PredictionResult var8 : this.predictionResultList) {
         if (var8.spec() != predictionProfile3) {
            var6 += this.renderPath(var5, var3, var2, var8, var4);
            if (var8.impact() != null) {
               var6 += this.render(var5, var3, var2, var8, var4);
            }
         }
      }

      this.uploadMesh(var5, var6, this.pipeline);
      this.renderTrails(var3, var2);
      this.renderPredictions(var3, var2, var4);
   }

   private Prediction.PredictionStep simulateStep(List<Vec3> var1, Prediction.PredictionRequest var2) {
      Entity var3 = var2.source();
      Object var4 = var3 instanceof Projectile var5 ? var5.getOwner() : mc.player;
      List var18 = mc.level
         .getEntities(
            (Entity)(var3 == null ? mc.player : var3),
            this.computeBounds(var1),
            var3x -> this.isValidTarget(var3x) && (var3x != var4 || !var3x.getBoundingBox().inflate(TEXT_104).contains(var2.origin()))
         );
      if (var18.isEmpty()) {
         return null;
      }

      for (int var6 = 0; var6 < var1.size() - 1; var6++) {
         Vec3 var7 = (Vec3)var1.get(var6);
         Vec3 var8 = (Vec3)var1.get(var6 + 1);
         Entity var9 = null;
         Vec3 var10 = null;
         double var11 = amount3;

         for (Entity var14 : (Iterable<Entity>) (Iterable) var18) {
            Optional var15 = var14.getBoundingBox().inflate(TEXT_23).clip(var7, var8);
            if (!var15.isEmpty()) {
               double var16 = var7.distanceToSqr((Vec3)var15.get());
               if (!(var16 >= var11)) {
                  var9 = var14;
                  var10 = (Vec3)var15.get();
                  var11 = var16;
               }
            }
         }

         if (var9 != null) {
            return new Prediction.PredictionStep(var9, var10, var6);
         }
      }

      return null;
   }

   private AABB computeBounds(List<Vec3> var1) {
      double var2 = amount4;
      double var4 = amount5;
      double var6 = amount6;
      double var8 = amount7;
      double var10 = amount8;
      double var12 = amount9;

      for (Vec3 var15 : var1) {
         var2 = Math.min(var2, var15.x);
         var4 = Math.min(var4, var15.y);
         var6 = Math.min(var6, var15.z);
         var8 = Math.max(var8, var15.x);
         var10 = Math.max(var10, var15.y);
         var12 = Math.max(var12, var15.z);
      }

      return new AABB(var2, var4, var6, var8, var10, var12).inflate(TEXT_24);
   }

   private boolean isValidPotion(Prediction.PredictionResult var1) {
      return !var1.handheld() && var1.source() instanceof AbstractThrownPotion && !var1.source().isRemoved();
   }

   private Vec3 computeDirection(Vec3 var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(var1);
      return var3.lengthSqr() < amount13 ? new Vec3(0.0, 1.0, 0.0) : var3.normalize();
   }

   private Prediction.PredictionMarker parseMarker(ItemStack var1) {
      PotionContents var2 = (PotionContents)var1.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
      ArrayList var3 = new ArrayList();
      String var4 = "";

      for (MobEffectInstance var6 : var2.getAllEffects()) {
         if (var3.isEmpty()) {
            var4 = BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)var6.getEffect().value()).getPath();
         }

         var3.add(((MobEffect)var6.getEffect().value()).getDisplayName().getString() + (var6.getAmplifier() > 0 ? var6.getAmplifier() + 1 + "" : ""));
      }

      float var9 = var1.is(Items.LINGERING_POTION) ? TEXT_33 : TEXT_34;

      int var10 = switch (var4) {
         case INSTANT_DAMAGE -> TEXT_35;
         case POISON -> TEXT_36;
         case SLOWNESS -> TEXT_37;
         case WEAKNESS, INVISIBILITY -> TEXT_38;
         case INSTANT_HEALTH -> TEXT_39;
         case REGENERATION -> TEXT_40;
         case FIRE_RESISTANCE, STRENGTH -> -29696;
         case WATER_BREATHING -> TEXT_41;
         case NIGHT_VISION -> TEXT_42;
         case JUMP_BOOST -> TEXT_43;
         case SPEED -> TEXT_44;
         default -> TEXT_45 | var2.getColor();
      };
      return new Prediction.PredictionMarker(var3.isEmpty() ? var1.getHoverName().getString() : String.join(TEXT_46, var3), var9, var10);
   }

   private void renderItemRow(Vector2f var1, String var2, String var3, ItemStack var4) {
      byte var5 = 12;
      byte var6 = 12;
      float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var2, var5);
      float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var3, var6);
      float var9 = TEXT_86 + var7 + TEXT_87 + var8;
      float var10 = TEXT_88;
      float var11 = GuiScaleUtil.getGuiScale();
      float var12 = var1.x - var9 * var11 / 2.0F;
      float var13 = var1.y - var10 * var11 - TEXT_89;
      RenderContext.pushMatrix(var12, var13);
      Render2D.renderBatch(Fonts.getMediumFontPacket());

      try {
         Render2D.drawRect(var12, var13, var9, var10, TEXT_90);
         float var14 = var12 + TEXT_91;
         if (var4.is(Items.ENDER_PEARL)) {
            Render2D.drawTexture(
               var12 + TEXT_92,
               var13 + TEXT_93,
               TEXT_94,
               TEXT_95,
               new Vector4f(0.0F),
               new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
               new Vector4i(-1),
               this.getTexture().getTextureView()
            );
         } else {
            Render2D.drawItem3(var12 + TEXT_96, var13 + TEXT_97, TEXT_98, TEXT_99, new Vector4f(0.0F), new Vector4i(-1), var4);
         }

         Render2D.drawText(
            Fonts.getMediumFontPacket(), var2, var14 + 2.0F, var13 + TEXT_100, var5, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
         );
         Render2D.drawText(
            Fonts.getMediumFontPacket(),
            var3,
            var14 + var7 + TEXT_101,
            var13 + TEXT_102,
            var6,
            ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
         );
      } finally {
         Render2D.drawTextPackets(Fonts.getMediumFontPacket());
         RenderContext.popMatrices();
      }
   }

   private int renderTrajectory(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6) {
      Vec3 var7 = var4.subtract(var3);
      Vec3 var8 = var5.subtract(var3);
      Vec3 var9 = var8.subtract(var7).cross(var7);
      if (var9.lengthSqr() < amount12) {
         return 0;
      }

      var9 = var9.normalize();
      Vec3 var10 = var9.scale(this.getGravity(var7.length()));
      Vec3 var11 = var9.scale(this.getGravity(var8.length()));
      this.addVertex(var1, var2, var7.add(var10), 0.0F, 0.0F, var6);
      this.addVertex(var1, var2, var7.subtract(var10), 0.0F, 1.0F, var6);
      this.addVertex(var1, var2, var8.subtract(var11), 1.0F, 1.0F, var6);
      this.addVertex(var1, var2, var8.add(var11), 1.0F, 0.0F, var6);
      return 4;
   }

   private void renderImpacts() {
      for (Prediction.PredictionResult var2 : this.predictionResultList) {
         if (var2.spec() == predictionProfile3 && var2.impact() != null && !var2.item().isEmpty() && (var2.source() == null || !var2.source().isRemoved())) {
            Vector2f var3 = WorldToScreen.toScreen(var2.impact());
            if (var3 != null) {
               Prediction.PredictionMarker var4 = this.parseMarker(var2.item());
               ArrayList var5 = new ArrayList();
               if (this.isValidPotion(var2)) {
                  var5.add(String.format(Locale.ROOT, TEXT_82, var4.radius()));
               }

               float var6 = var2.handheld() ? 0.0F : mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
               var5.add(String.format(Locale.ROOT, TEXT_83, Math.max(0.0F, var2.ticks() - var6) / TEXT_84));
               this.renderItemRow(var3, var4.name(), String.join(TEXT_85, var5), var2.item());
            }
         }
      }
   }

   private double getGravity(double var1) {
      return Math.max(TEXT_67, TEXT_68 * var1);
   }

   private void addResult(List<Prediction.PredictionResult> var1, Prediction.PredictionRequest var2) {
      if (var2 != null) {
         Prediction.PredictionResult var3 = this.simulate(var2);
         if (var3.path().size() >= 2) {
            var1.add(var3);
         }
      }
   }

   private Prediction.PredictionResult simulate(Prediction.PredictionRequest var1) {
      Prediction.PredictionProfile var2 = var1.spec();
      Prediction.ProjectileKind var3 = var2.physics();
      ArrayList var4 = new ArrayList();
      var4.add(var1.origin());
      Vec3 var5 = var1.origin();
      Vec3 var6 = var1.velocity();
      Vec3 var7 = null;
      Fluid var8 = var2.stopsInWater() ? Fluid.ANY : Fluid.NONE;

      for (int var9 = 0; var9 < 400; var9++) {
         double var10 = var1.source() != null && var1.source().isNoGravity() ? 0.0 : var2.gravity();
         if (var3.enabled2) {
            var6 = var6.add(0.0, -var10, 0.0);
         }

         double var12 = (var2 == predictionProfile || var2 == predictionProfile3) && mc.level.getFluidState(BlockPos.containing(var5)).is(FluidTags.WATER)
            ? TEXT_22
            : var2.drag();
         if (var3.enabled3) {
            var6 = var6.scale(var12);
         }

         Vec3 var14 = var5.add(var6);
         BlockHitResult var15 = mc.level.clip(new ClipContext(var5, var14, Block.COLLIDER, var8, mc.player));
         boolean var16 = var15.getType() != Type.MISS;
         var5 = var16 ? var15.getLocation() : var14;
         var4.add(var5);
         if (var16) {
            var7 = var15.getDirection().getUnitVec3();
            break;
         }

         if (!var3.enabled3) {
            var6 = var6.scale(var12);
         }

         if (!var3.enabled2) {
            var6 = var6.add(0.0, -var10, 0.0);
         }

         if (var5.y < mc.level.getMinY() - 16) {
            break;
         }
      }

      Prediction.PredictionStep var17 = this.simulateStep(var4, var1);
      if (var17 != null) {
         ArrayList var18 = new ArrayList(var4.subList(0, var17.step() + 1));
         var18.add(var17.position());
         return new Prediction.PredictionResult(
            var2, var18, var17.position(), null, var17.entity(), var17.step() + 1, var1.handheld(), var1.info(), var1.source(), var1.item()
         );
      } else {
         return new Prediction.PredictionResult(
            var2, var4, var7 == null ? null : var5, var7, null, var4.size() - 1, var1.handheld(), var1.info(), var1.source(), var1.item()
         );
      }
   }

   private Prediction.PredictionRequest buildRequest(Entity var1) {
      Prediction.PredictionProfile var2 = this.getProfile(var1);
      if (var2 == null) {
         return null;
      } else {
         Vec3 var3 = var1.getDeltaMovement();
         if (var3.lengthSqr() < amount2) {
            return null;
         } else if (!var2.stopsInWater() || !var1.isInWater() && !var1.onGround()) {
            return var1.distanceToSqr(mc.player) > TEXT_21
               ? null
               : new Prediction.PredictionRequest(
                  var2, var1.position(), var3, false, true, var1, var1 instanceof ThrowableItemProjectile var4 ? var4.getItem().copy() : ItemStack.EMPTY
               );
         } else {
            return null;
         }
      }
   }

   private void update() {
      this.predictionResultList2.clear();

      for (Entity var2 : mc.level.entitiesForRendering()) {
         if (this.predictionResultList2.size() >= 12) {
            break;
         }

         Prediction.PredictionRequest var3 = this.buildRequest(var2);
         if (var3 != null) {
            this.addResult(this.predictionResultList2, var3.withInfo(true));
         }
      }
   }

   private Prediction.PredictionProfile getProfile(Entity var1) {
      if (var1 instanceof ThrownEnderpearl) {
         return predictionProfile;
      } else if (var1 instanceof Snowball || var1 instanceof ThrownEgg) {
         return predictionProfile2;
      } else if (var1 instanceof AbstractThrownPotion) {
         return predictionProfile3;
      } else if (var1 instanceof ThrownExperienceBottle) {
         return predictionProfile4;
      } else if (var1 instanceof AbstractWindCharge) {
         return predictionProfile5;
      } else if (var1 instanceof ThrownTrident) {
         return predictionProfile6;
      } else if (var1 instanceof AbstractArrow) {
         return predictionProfile8;
      } else {
         return var1 instanceof FishingHook ? predictionProfile9 : null;
      }
   }

   private static RenderPipeline createPipeline2(String var0, CompareOp var1) {
      return PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(var0)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(PREDICTION_TRAIL3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(PREDICTION_BOX))
         .setCompareOp(var1)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
   }

   private Prediction.PredictionProfile getProfile(ItemStack var1, boolean var2) {
      Item var3 = var1.getItem();
      if (var3 == Items.ENDER_PEARL) {
         return predictionProfile;
      }

      if (var3 == Items.SNOWBALL || var3 == Items.EGG) {
         return predictionProfile2;
      }

      if (var3 == Items.SPLASH_POTION || var3 == Items.LINGERING_POTION) {
         return predictionProfile3;
      }

      if (var3 == Items.EXPERIENCE_BOTTLE) {
         return predictionProfile4;
      }

      if (var3 == Items.WIND_CHARGE) {
         return predictionProfile5;
      }

      if (var3 == Items.TRIDENT) {
         return predictionProfile6;
      }

      if (var3 == Items.FISHING_ROD) {
         return predictionProfile9;
      }

      if (var3 instanceof BowItem) {
         if (mc.player.getProjectile(var1).isEmpty() && !mc.player.hasInfiniteMaterials()) {
            return null;
         }

         float var5 = var2 ? BowItem.getPowerForTime(mc.player.getTicksUsingItem()) : 1.0F;
         return var5 < TEXT_17
            ? null
            : new Prediction.PredictionProfile(predictionProfile8.group(), Prediction.ProjectileKind.ARROW, TEXT_18, TEXT_19, var5 * TEXT_20, 0.0F, false);
      } else {
         if (!(var3 instanceof CrossbowItem)) {
            return null;
         }

         if (!CrossbowItem.isCharged(var1)) {
            return null;
         }

         ChargedProjectiles var4 = (ChargedProjectiles)var1.get(DataComponents.CHARGED_PROJECTILES);
         return var4 != null && var4.contains(Items.FIREWORK_ROCKET) ? null : predictionProfile7;
      }
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   private void render16(WorldRenderEvent var1) {
      if (this.level != mc.level || mc.player == null || mc.level == null) {
         this.reset();
      }

      this.predictionResultList.clear();
      if (mc.player != null && mc.level != null) {
         this.update(var1.getDeltaTracker().getGameTimeDeltaPartialTick(true));
         if (!this.predictionResultList.isEmpty()) {
            this.render(var1);
         }
      }
   }

   private List<Prediction.PredictionRequest> predict(ItemStack var1, boolean var2, float var3) {
      Prediction.PredictionProfile var4 = this.getProfile(var1, var2);
      if (var4 == null) {
         return List.of();
      }

      LocalPlayer var5 = mc.player;
      float var6 = var5.getXRot();
      float var7 = var5.getYRot();
      Vec3 var8 = new Vec3(Mth.lerp(var3, var5.xo, var5.getX()), Mth.lerp(var3, var5.yo, var5.getY()), Mth.lerp(var3, var5.zo, var5.getZ()));
      double var9 = var5.getEyeY() - var5.getY();
      if (var4.physics() == Prediction.ProjectileKind.BOBBER) {
         Prediction.PredictionRequest var19 = this.simulate(var4, var8, var9, var6, var7);
         return var19 == null ? List.of() : List.of(var19.withInfo(true));
      }

      boolean var11 = var4 == predictionProfile7 && this.hasMultishot(var1);
      float[] var12 = var11 ? values : new float[]{0.0F};
      ArrayList var13 = new ArrayList(var12.length);

      for (float var17 : var12) {
         Prediction.PredictionRequest var18 = this.createRequest(var4, var8, var9, var6, var7 + var17);
         if (var18 != null) {
            var13.add(var18.withInfo(var17 == 0.0F).withItem(var1));
         }
      }

      return var13;
   }

   private boolean isValidTarget(Entity var1) {
      return var1.isAlive() && !var1.isSpectator() && var1.canBeHitByProjectile();
   }

   private DynamicTexture getTexture() {
      if (this.dynamicTexture == null) {
         try (ByteArrayInputStream var1 = new ByteArrayInputStream(Base64.getDecoder().decode(TEXT_103))) {
            NativeImage var2 = NativeImage.read(var1);
            this.dynamicTexture = new DynamicTexture(() -> PREDICTION_VANILLA_PEARL, var2);
            mc.getTextureManager().register(identifier, this.dynamicTexture);
         } catch (IOException var6) {
            throw new IllegalStateException(CANNOT_DECODE_BUNDLED, var6);
         }
      }

      return this.dynamicTexture;
   }

   private int withAlpha(int var1, int var2) {
      return ColorHelper.packArgb(
         ColorHelper.getRed(var1), ColorHelper.getGreen(var1), ColorHelper.getBlue(var1), Mth.clamp(var2, 0, 255)
      );
   }

   private record PredictionStep(Entity entity, Vec3 position, int step) {
   }

   private static final class PredictionTrailEntry {
      public final CategoryAnimation animation;
      public final ItemStack itemStack;
      public Prediction.PredictionResult predictionResult;
      public String text;
      public boolean enabled;
      public static final float TEXT_1 = 10.0F;

      public PredictionTrailEntry(ItemStack var1) {
         this.animation = new CategoryAnimation(0.0F, TEXT_1);
         this.itemStack = var1;
      }
   }

   private record PredictionProfile(
      String group, Prediction.ProjectileKind physics, double gravity, double drag, float speed, float roll, boolean stopsInWater
   ) {
   }

   private record PredictionRequest(Prediction.PredictionProfile spec, Vec3 origin, Vec3 velocity, boolean handheld, boolean info, Entity source, ItemStack item) {
      public Prediction.PredictionRequest withItem(ItemStack var1) {
         return new Prediction.PredictionRequest(this.spec, this.origin, this.velocity, this.handheld, this.info, this.source, var1.copy());
      }

      public Prediction.PredictionRequest withInfo(boolean var1) {
         return new Prediction.PredictionRequest(this.spec, this.origin, this.velocity, this.handheld, var1, this.source, this.item);
      }

      public PredictionRequest(Prediction.PredictionProfile var1, Vec3 var2, Vec3 var3, boolean var4, boolean var5) {
         this(var1, var2, var3, var4, var5, null, ItemStack.EMPTY);
      }
   }

   private record PredictionResult(
      Prediction.PredictionProfile spec,
      List<Vec3> path,
      Vec3 impact,
      Vec3 normal,
      Entity victim,
      int ticks,
      boolean handheld,
      boolean info,
      Entity source,
      ItemStack item
   ) {
   }

   private record PredictionMarker(String name, float radius, int color) {
   }

   private enum ProjectileKind {
      THROWN(true, true),
      ARROW(false, false),
      STRAIGHT(false, true),
      BOBBER(true, false);

      public final boolean enabled2;
      public final boolean enabled3;

      ProjectileKind(boolean var3, boolean var4) {
         this.enabled2 = var3;
         this.enabled3 = var4;
      }
   }
}
