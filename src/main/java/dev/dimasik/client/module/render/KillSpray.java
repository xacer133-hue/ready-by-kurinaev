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
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class KillSpray extends Module {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(KillSpray.KILLSPRAY_LOGO);
   private static final long TEXT_110 = 2500L;
   private final CheckboxSetting onlyPlayers;
   private final SliderSetting size;
   private final SliderSetting dlitelnost;
   private final List<KillSpray.KillSprayMark> killSprayMarkList;
   private final List<KillSpray.KillSprayTarget> killSprayTargetList;
   private final Map<Integer, Long> map;
   private final RenderPipeline pipeline;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private static final String KILLSPRAY = "KillSpray";
   private static final String SPREY_LOGOTIPOM_DIMASIK = "Спрей с логотипом ready by kurinaev на месте килла";
   private static final String ONLY_PLAYERS = "Только игроки";
   private static final String SIZE = "Размер";
   private static final float TEXT_25 = 1.2F;
   private static final float TEXT_32 = 0.5F;
   private static final float TEXT_42 = 2.5F;
   private static final float TEXT_5 = 0.05F;
   private static final String DLITELNOST = "Длительность";
   private static final float TEXT_6 = 5.0F;
   private static final float TEXT_7 = 12.0F;
   private static final float TEXT_8 = 0.5F;
   private static final String DIMASIK_KILLSPRAY = "dimasik/killspray";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final float TEXT_9 = 180.0F;
   private static final float TEXT_10 = 3.0F;
   private static final float TEXT_11 = 0.65F;
   private static final float TEXT_12 = 0.65F;
   private static final float TEXT_13 = 0.35F;
   private static final float TEXT_14 = 0.01F;
   private static final float TEXT_15 = 0.55F;
   private static final float TEXT_16 = 0.45F;
   private static final float TEXT_17 = 0.15F;
   private static final long TEXT_18 = 2500L;
   private static final long TEXT_19 = 2500L;
   private static final double TEXT_20 = 0.55;
   private static final double TEXT_21 = 0.9;
   private static final double TEXT_22 = 4.0;
   private static final float TEXT_23 = 1000.0F;
   private static final long TEXT_24 = 750L;
   private static final String SAMPLER02 = "Sampler0";
   private static final String KILLSPRAY2 = "killspray";
   private static final String KILLSPRAYVERTICES = "killSprayVertices";
   private static final String KILLSPRAY_LOGO = "killspray/logo";

   public KillSpray() {
      super(KILLSPRAY, SPREY_LOGOTIPOM_DIMASIK, Category.RENDER);
      this.onlyPlayers = new CheckboxSetting(ONLY_PLAYERS, true);
      this.size = new SliderSetting(SIZE, TEXT_25, TEXT_32, TEXT_42).setValue4(TEXT_5);
      this.dlitelnost = new SliderSetting(DLITELNOST, TEXT_6, 1.0F, TEXT_7).setValue4(TEXT_8);
      this.killSprayMarkList = new ArrayList<>();
      this.killSprayTargetList = new ArrayList<>();
      this.map = new HashMap<>();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_KILLSPRAY)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onPacket;
      this.eventListener3 = this::onTick;
      this.eventListener4 = this::render;
      this.addSettings(this.onlyPlayers, this.size, this.dlitelnost);
   }

   private synchronized void spawnSpray(LivingEntity var1) {
      if (this.isValidTarget(var1)) {
         long var2 = System.currentTimeMillis();
         Long var4 = this.map.get(var1.getId());
         if (var4 == null || var4 <= var2) {
            Vec3 var5 = var1.position().add(0.0, Math.max(var1.getBbHeight() * TEXT_20, TEXT_21), 0.0);

            for (KillSpray.KillSprayMark var7 : this.killSprayMarkList) {
               if (var7.position.distanceToSqr(var5) < TEXT_22) {
                  return;
               }
            }

            long var8 = (long)(this.dlitelnost.getValue() * TEXT_23);
            this.map.put(var1.getId(), var2 + var8 + TEXT_24);
            this.killSprayMarkList.clear();
            this.killSprayMarkList.add(new KillSpray.KillSprayMark(var5, this.size.getValue(), var8));
         }
      }
   }

   private void drawMesh(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
            GpuBuffer var7 = var6.getBuffer(var5);
            IndexType var8 = var6.type();
            var3 = RenderSystem.getDevice().createBuffer(() -> KILLSPRAYVERTICES, 32, var2.vertexBuffer());
            RenderTarget var9 = mc.gameRenderer.mainRenderTarget();
            AbstractTexture var10 = mc.getTextureManager().getTexture(identifier);
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> KILLSPRAY2, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(this.pipeline);
               var12.bindTexture(SAMPLER02, var10.getTextureView(), var10.getSampler());
               var12.setVertexBuffer(0, var3.slice());
               var12.setIndexBuffer(var7, var8);
               var12.drawIndexed(var5, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2 && mc.level != null) {
         if (var2.getEntity(mc.level) instanceof LivingEntity var4 && this.isValidTarget(var4)) {
            if (var2.getEventId() == 3) {
               if (this.hasTarget(var4)) {
                  mc.execute(() -> this.spawnSpray(var4));
               }
            }
         }
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(1.0F, 1.0F, 1.0F, var8);
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         try {
            Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
            if (var2 != null && var2.isEnabled() && var2.getEntity() != null && var2.getEntity().isAlive()) {
               this.addSpray(var2.getEntity());
            }
         } catch (Throwable var8) {
         }

         long var9 = System.currentTimeMillis();
         Iterator var4 = this.killSprayTargetList.iterator();

         while (var4.hasNext()) {
            KillSpray.KillSprayTarget var5 = (KillSpray.KillSprayTarget)var4.next();
            if (!var5.isActive(var9)) {
               var4.remove();
            } else {
               LivingEntity var6 = var5.entity;
               boolean var7 = mc.level.getEntity(var6.getId()) == null;
               if (var6.getHealth() <= 0.0F || !var6.isAlive() || var7) {
                  this.spawnSpray(var6);
               }
            }
         }

         this.killSprayMarkList.removeIf(var2x -> var9 - var2x.time2 > var2x.time);
         this.map.entrySet().removeIf(var2x -> var2x.getValue() < var9);
      } else {
         this.killSprayMarkList.clear();
         this.killSprayTargetList.clear();
         this.map.clear();
      }
   }

   private boolean hasTarget(LivingEntity var1) {
      long var2 = System.currentTimeMillis();

      for (KillSpray.KillSprayTarget var5 : this.killSprayTargetList) {
         if (var5.entity.getId() == var1.getId() && var5.isActive(var2)) {
            return true;
         }
      }

      return false;
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive()) {
            this.addSpray(var2);
         }
      }
   }

   private boolean isValidTarget(LivingEntity var1) {
      if (var1 == null || var1 == mc.player) {
         return false;
      } else {
         return this.onlyPlayers.getValue() ? var1 instanceof Player : true;
      }
   }

   private void render(WorldRenderEvent var1) {
      if (!this.killSprayMarkList.isEmpty() && mc.gameRenderer != null) {
         Camera var2 = mc.gameRenderer.mainCamera();
         long var3 = System.currentTimeMillis();

         for (KillSpray.KillSprayMark var6 : this.killSprayMarkList) {
            float var7 = (float)(var3 - var6.time2);
            if (!(var7 < 0.0F) && !(var7 > (float)var6.time)) {
               float var8 = var7 / (float)var6.time;
               float var9 = Mth.clamp(var7 / TEXT_9, 0.0F, 1.0F);
               var9 = var9 * var9 * (TEXT_10 - 2.0F * var9);
               float var10 = var8 > TEXT_11 ? 1.0F - (var8 - TEXT_12) / TEXT_13 : 1.0F;
               float var11 = Mth.clamp(var9 * var10, 0.0F, 1.0F);
               if (!(var11 <= TEXT_14)) {
                  float var12 = var6.value * (TEXT_15 + TEXT_16 * var9);
                  Vec3 var13 = var6.position;
                  PoseStack var14 = var1.getPoseStack();
                  var14.pushPose();
                  var14.translate(var13.x - var1.getPosition().x, var13.y - var1.getPosition().y, var13.z - var1.getPosition().z);
                  var14.mulPose(Axis.YP.rotationDegrees(-var2.yRot()));
                  var14.translate(0.0F, TEXT_17, 0.0F);
                  Matrix4f var15 = var14.last().pose();
                  BufferBuilder var16 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                  float var17 = var12 / 2.0F;
                  this.addVertex(var16, var15, -var17, -var17, 0.0F, 0.0F, 1.0F, var11);
                  this.addVertex(var16, var15, -var17, var17, 0.0F, 0.0F, 0.0F, var11);
                  this.addVertex(var16, var15, var17, var17, 0.0F, 1.0F, 0.0F, var11);
                  this.addVertex(var16, var15, var17, -var17, 0.0F, 1.0F, 1.0F, var11);
                  var14.popPose();
                  this.drawMesh(var16);
               }
            }
         }
      }
   }

   private void addSpray(LivingEntity var1) {
      if (this.isValidTarget(var1)) {
         long var2 = System.currentTimeMillis();

         for (KillSpray.KillSprayTarget var5 : this.killSprayTargetList) {
            if (var5.entity.getId() == var1.getId()) {
               var5.time3 = var2 + TEXT_18;
               return;
            }
         }

         this.killSprayTargetList.add(new KillSpray.KillSprayTarget(var1, var2 + TEXT_19));
      }
   }

   @Override
   public void onDisable() {
      this.killSprayMarkList.clear();
      this.killSprayTargetList.clear();
      this.map.clear();
   }

   private static final class KillSprayMark {
      public final Vec3 position;
      public final float value;
      public final long time;
      public final long time2 = System.currentTimeMillis();

      public KillSprayMark(Vec3 var1, float var2, long var3) {
         this.position = var1;
         this.value = var2;
         this.time = var3;
      }
   }

   private static final class KillSprayTarget {
      public final LivingEntity entity;
      public long time3;

      public boolean isActive(long var1) {
         return var1 <= this.time3 && this.entity != null;
      }

      public KillSprayTarget(LivingEntity var1, long var2) {
         this.entity = var1;
         this.time3 = var2;
      }
   }
}
