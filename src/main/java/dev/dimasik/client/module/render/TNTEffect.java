package dev.dimasik.client.module.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class TNTEffect extends Module {
   private static final int TEXT_110 = 8;
   private static final int TEXT_210 = 24;
   private static final int TEXT_310 = 36;
   private static final int TEXT_46 = 144;
   private final SliderSetting strength;
   private final SliderSetting radius;
   private final SliderSetting dlitelnost;
   private final List<TNTEffect.TntEffectMarker> tntEffectMarkerList;
   private final Map<Integer, TNTEffect.TntPrimed> map;
   private TextureTarget textureTarget;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<WorldRenderEvent> eventListener3;
   private static final String TNTEFFECT = "TNTEffect";
   private static final String UDARNAYA_VOLNA_PRI = "Ударная волна при взрыве TNT";
   private static final String STRENGTH = "Сила";
   private static final float TEXT_5 = 1.35F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 2.5F;
   private static final float TEXT_8 = 0.05F;
   private static final String RADIUS = "Радиус";
   private static final float TEXT_9 = 16.0F;
   private static final float TEXT_10 = 8.0F;
   private static final float TEXT_11 = 28.0F;
   private static final float TEXT_12 = 0.5F;
   private static final String DLITELNOST = "Длительность";
   private static final float TEXT_13 = 0.9F;
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 1.6F;
   private static final float TEXT_16 = 0.05F;
   private static final String DIMASIK_TNT_EFFECT = "dimasik/tnt_effect";
   private static final String TNT_EFFECT = "tnt_effect";
   private static final String TNT_EFFECT2 = "tnt_effect";
   private static final String TNTSPHERE = "TNTSphere";
   private static final String SCENESAMPLER = "SceneSampler";
   private static final double TEXT_17 = 128.0;
   private static final double TEXT_18 = 16.0;
   private static final long TEXT_19 = 1000L;
   private static final double TEXT_20 = 0.25;
   private static final long TEXT_21 = 150000000L;
   private static final float TEXT_22 = 4.0F;
   private static final float TEXT_23 = 0.75F;
   private static final float TEXT_24 = 0.1F;
   private static final float value = 1.0E9F;
   private static final double TEXT_25 = 3.4;
   private static final float TEXT_26 = 0.35F;
   private static final float TEXT_27 = 0.045F;
   private static final float TEXT_28 = 0.52F;
   private static final float TEXT_29 = 0.18F;
   private static final float TEXT_30 = 0.022F;
   private static final float TEXT_31 = 0.038F;
   private static final int TEXT_32 = -16777216;
   private static final float TEXT_33 = 1.15F;
   private static final float TEXT_34 = 0.58F;
   private static final float TEXT_35 = 0.05F;
   private static final float TEXT_36 = 1.05F;
   private static final float TEXT_37 = 0.52F;
   private static final String SCENESAMPLER2 = "SceneSampler";
   private static final String TNTSPHERE2 = "TNTSphere";
   private static final float TEXT_38 = 24.0F;
   private static final float TEXT_39 = 24.0F;
   private static final float TEXT_40 = 0.5F;
   private static final float value2 = (float) Math.PI;
   private static final float TEXT_41 = 0.5F;
   private static final float value3 = (float) Math.PI;
   private static final float TEXT_42 = 36.0F;
   private static final float TEXT_43 = 36.0F;
   private static final float value4 = (float) (Math.PI * 2);
   private static final float value5 = (float) (Math.PI * 2);
   private static final String TNT_EFFECT_SCENE = "tnt-effect-scene";
   private static final float TEXT_44 = 3.0F;
   private static final String TNT_SHOCKWAVE_SPHERES = "TNT shockwave spheres";
   private static final String TNT_SHOCKWAVE_SPHERE = "TNT shockwave sphere uniforms";
   private static final String TNT_SHOCKWAVE_SPHERE2 = "TNT shockwave sphere vertices";
   private static final float value6 = 1.0E9F;
   private static final long TEXT_45 = 1000L;

   private void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         long var2 = System.currentTimeMillis();

         for (PrimedTnt var5 : mc.level.getEntitiesOfClass(PrimedTnt.class, mc.player.getBoundingBox().inflate(TEXT_17), var0 -> true)) {
            this.map.put(var5.getId(), new TNTEffect.TntPrimed(var5.position(), var2));
         }

         this.map.values().removeIf(var2x -> var2 - var2x.lastSeen > TEXT_45);
      } else {
         this.tntEffectMarkerList.clear();
         this.map.clear();
      }
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundExplodePacket var2) {
         Vec3 var5 = var2.center();
         float var4 = var2.radius();
         mc.execute(() -> this.render(var5, var4));
      }
   }

   private void render(Vec3 var1, float var2) {
      if (this.isEnabled() && mc.level != null && mc.player != null) {
         long var3 = System.currentTimeMillis();
         Integer var5 = null;
         double var6 = TEXT_18;

         for (Entry var9 : this.map.entrySet()) {
            TNTEffect.TntPrimed var10 = (TNTEffect.TntPrimed)var9.getValue();
            if (var3 - var10.lastSeen <= TEXT_19) {
               double var11 = var10.position.distanceToSqr(var1);
               if (var11 < var6) {
                  var6 = var11;
                  var5 = (Integer)var9.getKey();
               }
            }
         }

         if (var5 != null) {
            this.map.remove(var5);
            long var13 = System.nanoTime();

            for (TNTEffect.TntEffectMarker var16 : this.tntEffectMarkerList) {
               if (var16.position.distanceToSqr(var1) < TEXT_20 && var13 - var16.startedAt < TEXT_21) {
                  return;
               }
            }

            float var15 = Mth.clamp(var2 / TEXT_22, TEXT_23, 2.0F);
            this.tntEffectMarkerList.add(new TNTEffect.TntEffectMarker(var1, var13, var15));

            while (this.tntEffectMarkerList.size() > 8) {
               this.tntEffectMarkerList.removeFirst();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.tntEffectMarkerList.clear();
      this.map.clear();
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }
   }

   private void renderShockwaves(RenderTarget var1, List<TNTEffect.TntShockwave> var2, Matrix4f var3, Matrix4f var4) {
      TextureTarget var5 = this.getTarget(var1);
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      var6.copyTextureToTexture(var1.getColorTexture(), var5.getColorTexture(), 0, 0, 0, 0, 0, var1.width, var1.height);
      Vector4f var7 = ColorHelper.toVector4f(ThemeManager.getThemeColor2(ThemeColor.MAIN) | TEXT_32);
      BufferBuilder var8 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      Matrix4f var9 = new Matrix4f();
      int var10 = 0;

      for (TNTEffect.TntShockwave var12 : var2) {
         float var13 = var12.centerX * var12.centerX + var12.centerY * var12.centerY + var12.centerZ * var12.centerZ;
         boolean var14 = var13 < (var12.radius + var12.thickness) * (var12.radius + var12.thickness);
         var10 += this.renderShockwave(var8, var9, var12, var12.radius + var12.thickness * TEXT_33, var12.strength * TEXT_34, var14, var7);
         var10 += this.renderShockwave(var8, var9, var12, Math.max(TEXT_35, var12.radius - var12.thickness * TEXT_36), -var12.strength * TEXT_37, var14, var7);
         var10 += this.renderShockwave(var8, var9, var12, var12.radius, var12.strength, var14, var7);
      }

      MeshData var35 = var8.build();
      if (var35 != null && var10 != 0) {
         MeshData var36 = var35;

         try {
            MemoryStack var37 = MemoryStack.stackPush();

            try {
               DrawState var38 = var35.drawState();
               AutoStorageIndexBuffer var15 = RenderSystem.getSequentialBuffer(var38.primitiveTopology());
               GpuBuffer var16 = var15.getBuffer(var38.indexCount());
               ByteBuffer var17 = Std140Builder.onStack(var37, 144)
                  .putMat4f(var3)
                  .putMat4f(var4)
                  .putVec4(var1.width, var1.height, var3.m00(), var3.m11())
                  .get();
               GpuBuffer var18 = RenderSystem.getDevice().createBuffer(() -> TNT_SHOCKWAVE_SPHERE2, 32, var35.vertexBuffer());

               try {
                  GpuBuffer var19 = RenderSystem.getDevice().createBuffer(() -> TNT_SHOCKWAVE_SPHERE, 128, var17);

                  try {
                     RenderPass var20 = var6.createRenderPass(
                        () -> TNT_SHOCKWAVE_SPHERES, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty()
                     );

                     try {
                        var20.setPipeline(this.pipeline);
                        var20.bindTexture(SCENESAMPLER2, var5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                        var20.setUniform(TNTSPHERE2, var19);
                        var20.setVertexBuffer(0, var18.slice());
                        var20.setIndexBuffer(var16, var15.type());
                        var20.drawIndexed(var38.indexCount(), 1, 0, 0, 0);
                     } catch (Throwable var28) {
                        if (var20 != null) {
                           try {
                              var20.close();
                           } catch (Throwable var27) {
                              var28.addSuppressed(var27);
                           }
                        }

                        throw var28;
                     }

                     if (var20 != null) {
                        var20.close();
                     }
                  } catch (Throwable var29) {
                     if (var19 != null) {
                        try {
                           var19.close();
                        } catch (Throwable var26) {
                           var29.addSuppressed(var26);
                        }
                     }

                     throw var29;
                  }

                  if (var19 != null) {
                     var19.close();
                  }
               } catch (Throwable var30) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var25) {
                        var30.addSuppressed(var25);
                     }
                  }

                  throw var30;
               }

               if (var18 != null) {
                  var18.close();
               }
            } catch (Throwable var31) {
               if (var37 != null) {
                  try {
                     var37.close();
                  } catch (Throwable var24) {
                     var31.addSuppressed(var24);
                  }
               }

               throw var31;
            }

            if (var37 != null) {
               var37.close();
            }
         } catch (Throwable var32) {
            if (var36 != null) {
               try {
                  var36.close();
               } catch (Throwable var23) {
                  var32.addSuppressed(var23);
               }
            }

            throw var32;
         }

         if (var36 != null) {
            var36.close();
         }
      } else {
         if (var35 != null) {
            var35.close();
         }
      }
   }

   @Override
   public void onEnable() {
      this.tntEffectMarkerList.clear();
      this.map.clear();
   }

   private int renderShockwave(
      BufferBuilder var1,
      Matrix4f var2,
      TNTEffect.TntShockwave var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      Vector4f var9,
      float var10,
      float var11
   ) {
      float var12 = Mth.cos(var6);
      float var13 = var12 * Mth.cos(var5);
      float var14 = Mth.sin(var6);
      float var15 = var12 * Mth.sin(var5);
      var1.addVertex(var2, var3.centerX + var13 * var4, var3.centerY + var14 * var4, var3.centerZ + var15 * var4)
         .setUv(var7, var8 ? -var4 : var4)
         .setColor(var9.x, var9.y, var9.z, var3.alpha)
         .setNormal(var13, var14, var15);
      return 1;
   }

   private TextureTarget getTarget(RenderTarget var1) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(TNT_EFFECT_SCENE, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1.width || this.textureTarget.height != var1.height) {
         this.textureTarget.resize(var1.width, var1.height);
      }

      return this.textureTarget;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null && !this.tntEffectMarkerList.isEmpty()) {
         long var2 = System.nanoTime();
         float var4 = Math.max(TEXT_24, this.dlitelnost.getValue());
         this.tntEffectMarkerList.removeIf(var3 -> (float)(var2 - var3.startedAt) / value6 >= var4);
         if (!this.tntEffectMarkerList.isEmpty()) {
            RenderTarget var5 = mc.gameRenderer.mainRenderTarget();
            if (var5 != null && var5.getColorTexture() != null && var5.getDepthTexture() != null && !var5.getDepthTexture().isClosed()) {
               ArrayList var6 = new ArrayList(8);

               for (TNTEffect.TntEffectMarker var8 : this.tntEffectMarkerList) {
                  TNTEffect.TntShockwave var9 = this.createShockwave(var8, var1.getPosition(), var2, var4);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               if (!var6.isEmpty()) {
                  this.renderShockwaves(var5, var6, var1.getMatrix(), var1.getMatrix2());
               }
            }
         }
      }
   }

   private int renderShockwave(BufferBuilder var1, Matrix4f var2, TNTEffect.TntShockwave var3, float var4, float var5, boolean var6, Vector4f var7) {
      int var8 = 0;

      for (int var9 = 0; var9 < 24; var9++) {
         float var10 = var9 / TEXT_38;
         float var11 = (var9 + 1.0F) / TEXT_39;
         float var12 = (var10 - TEXT_40) * value2;
         float var13 = (var11 - TEXT_41) * value3;

         for (int var14 = 0; var14 < 36; var14++) {
            float var15 = var14 / TEXT_42;
            float var16 = (var14 + 1.0F) / TEXT_43;
            float var17 = var15 * value4;
            float var18 = var16 * value5;
            var8 += this.renderShockwave(var1, var2, var3, var4, var17, var12, var5, var6, var7, var15, var10);
            var8 += this.renderShockwave(var1, var2, var3, var4, var18, var13, var5, var6, var7, var16, var11);
            var8 += this.renderShockwave(var1, var2, var3, var4, var18, var12, var5, var6, var7, var16, var10);
            var8 += this.renderShockwave(var1, var2, var3, var4, var17, var12, var5, var6, var7, var15, var10);
            var8 += this.renderShockwave(var1, var2, var3, var4, var17, var13, var5, var6, var7, var15, var11);
            var8 += this.renderShockwave(var1, var2, var3, var4, var18, var13, var5, var6, var7, var16, var11);
         }
      }

      return var8;
   }

   public TNTEffect() {
      super(TNTEFFECT, UDARNAYA_VOLNA_PRI, Category.RENDER);
      this.strength = new SliderSetting(STRENGTH, TEXT_5, TEXT_6, TEXT_7).setValue4(TEXT_8);
      this.radius = new SliderSetting(RADIUS, TEXT_9, TEXT_10, TEXT_11).setValue4(TEXT_12);
      this.dlitelnost = new SliderSetting(DLITELNOST, TEXT_13, TEXT_14, TEXT_15).setValue4(TEXT_16);
      this.tntEffectMarkerList = new ArrayList<>();
      this.map = new HashMap<>();
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_TNT_EFFECT)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TNT_EFFECT))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TNT_EFFECT2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
         .withUniform(TNTSPHERE, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENESAMPLER)
         .build2();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.eventListener3 = this::onWorldRender;
      this.addSettings(this.strength, this.radius, this.dlitelnost);
   }

   private TNTEffect.TntShockwave createShockwave(TNTEffect.TntEffectMarker var1, Vec3 var2, long var3, float var5) {
      float var6 = Mth.clamp((float)(var3 - var1.startedAt) / value / var5, 0.0F, 1.0F);
      float var7 = 1.0F - (float)Math.pow(1.0F - var6, TEXT_25);
      float var8 = (TEXT_26 + var7 * this.radius.getValue()) * var1.power;
      Vec3 var9 = var1.position.subtract(var2);
      float var10 = smoothstep(0.0F, TEXT_27, var6);
      float var11 = 1.0F - smoothstep(TEXT_28, 1.0F, var6);
      float var12 = var10 * var11;
      float var13 = Math.max(TEXT_29, var8 * (TEXT_30 + TEXT_31 * (1.0F - var6)));
      float var14 = this.strength.getValue() * var1.power * var12;
      return new TNTEffect.TntShockwave((float)var9.x, (float)var9.y, (float)var9.z, var8, var13, var14, var12, var6);
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (TEXT_44 - 2.0F * var3);
   }

   private record TntShockwave(
      float centerX, float centerY, float centerZ, float radius, float thickness, float strength, float alpha, float progress
   ) {
   }

   private record TntEffectMarker(Vec3 position, long startedAt, float power) {
   }

   private record TntPrimed(Vec3 position, long lastSeen) {
   }
}
