package dev.dimasik.client.system;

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
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import dev.dimasik.client.module.render.Rain;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class PartyMarkerRenderer implements MinecraftAccess {
   private final LinkedHashMap<UUID, PartyMarkerRenderer.PartyMarkerEntry> map = new LinkedHashMap<>();
   private final Matrix4f matrix = new Matrix4f();
   private final Matrix4f matrix2 = new Matrix4f();
   private final Vector4f color = new Vector4f();
   private final Vector4f color2 = new Vector4f();
   private final Vector3f vector = new Vector3f();
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private GpuBuffer buffer;
   private GpuBuffer buffer2;
   private int count2;
   private int count3;
   private ClientLevel level;
   private long time;
   private static final String DIMASIK_PARTY_MARKER = "dimasik/party_marker";
   private static final String PARTY_MARKER = "party_marker";
   private static final String PARTY_MARKER2 = "party_marker";
   private static final String DIMASIK_PARTY_MARKER2 = "dimasik/party_marker_label";
   private static final String PARTY_MARKER_LABEL = "party_marker_label";
   private static final String PARTY_MARKER_LABEL2 = "party_marker_label";
   private static final float TEXT_1 = 0.016666668F;
   private static final float value9 = 1.0E9F;
   private static final float TEXT_2 = 0.1F;
   private static final float TEXT_3 = 16.0F;
   private static final float TEXT_4 = 1.8F;
   private static final float TEXT_5 = 0.5F;
   private static final float value10 = 7.5E8F;
   private static final float TEXT_6 = 0.65F;
   private static final float TEXT_7 = 0.58F;
   private static final float TEXT_8 = 0.42F;
   private static final float TEXT_9 = 300.0F;
   private static final float TEXT_10 = 0.003F;
   private static final float TEXT_11 = 1.5F;
   private static final float TEXT_12 = 0.025F;
   private static final float TEXT_13 = 1.5F;
   private static final float TEXT_14 = 12.0F;
   private static final float TEXT_15 = 0.7F;
   private static final float TEXT_16 = 0.004F;
   private static final float TEXT_17 = 0.7F;
   private static final float TEXT_18 = 4.0F;
   private static final float TEXT_19 = 0.008F;
   private static final float TEXT_20 = 0.1F;
   private static final float TEXT_21 = 0.12F;
   private static final float TEXT_22 = 3.0F;
   private static final float TEXT_23 = 0.575F;
   private static final float TEXT_24 = 1.65F;
   private static final float TEXT_25 = 1.09F;
   private static final float TEXT_26 = 0.575F;
   private static final float TEXT_27 = 0.5F;
   private static final float TEXT_28 = 0.001F;
   private static final double amount4 = 1.0E9;
   private static final double amount5 = Math.PI;
   private static final double TEXT_29 = 2.0;
   private static final double TEXT_30 = 3.2;
   private static final float TEXT_31 = 0.01F;
   private static final float TEXT_32 = -1.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 0.5F;
   private static final float TEXT_36 = 32.0F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 32.0F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 0.001F;
   private static final float TEXT_41 = 0.5F;
   private static final float TEXT_42 = 0.001F;
   private static final float value11 = (float) (Math.PI / 2);
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.5F;
   private static final float TEXT_45 = 0.9F;
   private static final float TEXT_46 = 0.16F;
   private static final float TEXT_47 = 80.0F;
   private static final long TEXT_48 = 2147483647L;
   private static final float TEXT_49 = 0.003F;
   private static final double amount6 = 1.0E9;
   private static final double amount7 = Math.PI;
   private static final double TEXT_50 = 2.0;
   private static final double TEXT_51 = 3.2;
   private static final float TEXT_52 = 0.055F;
   private static final float TEXT_53 = 0.035F;
   private static final float TEXT_54 = 0.06F;
   private static final float TEXT_55 = 0.09F;
   private static final double TEXT_56 = 0.55;
   private static final double TEXT_57 = 0.55;
   private static final float TEXT_58 = 0.65F;
   private static final float TEXT_59 = 0.006F;
   private static final double amount8 = Math.PI;
   private static final float TEXT_60 = 0.32F;
   private static final float TEXT_61 = 0.5F;
   private static final float TEXT_62 = 0.5F;
   private static final float TEXT_63 = 0.68F;
   private static final float TEXT_64 = 0.1F;
   private static final long TEXT_65 = 200000000L;
   private static final float TEXT_66 = 0.003F;
   private static final float TEXT_67 = 30.0F;
   private static final String MINECRAFT_PLAYER2 = "minecraft:player";
   private static final float TEXT_68 = 32.0F;
   private static final float TEXT_69 = 0.5F;
   private static final float TEXT_70 = 12.0F;
   private static final float TEXT_71 = 12.0F;
   private static final float TEXT_72 = 12.0F;
   private static final float TEXT_73 = 6.0F;
   private static final float TEXT_74 = 16.0F;
   private static final float TEXT_75 = 16.0F;
   private static final float TEXT_76 = 12.0F;
   private static final float TEXT_77 = 16.0F;
   private static final float TEXT_78 = 12.0F;
   private static final float TEXT_79 = 16.0F;
   private static final float TEXT_80 = 16.0F;
   private static final float TEXT_81 = 0.5F;
   private static final float TEXT_82 = 16.0F;
   private static final float TEXT_83 = -1.0F;
   private static final float TEXT_84 = 0.5F;
   private static final float TEXT_85 = 32.0F;
   private static final float TEXT_86 = 12.0F;
   private static final float TEXT_87 = 5.0F;
   private static final float TEXT_88 = 4.0F;
   private static final float TEXT_89 = 9.0F;
   private static final float TEXT_90 = 10.0F;
   private static final float TEXT_91 = 9.5F;
   private static final float TEXT_92 = -1.0F;
   private static final float TEXT_93 = 10.0F;
   private static final float TEXT_94 = 10.0F;
   private static final float TEXT_95 = 20.0F;
   private static final float TEXT_96 = 20.0F;
   private static final float TEXT_97 = 0.88F;
   private static final float TEXT_98 = 0.12F;
   private static final float TEXT_99 = 24.0F;
   private static final float TEXT_100 = 24.0F;
   private static final float TEXT_101 = 5.0F;
   private static final float TEXT_102 = 0.125F;
   private static final float TEXT_103 = 24.0F;
   private static final float TEXT_104 = 24.0F;
   private static final float TEXT_105 = 5.0F;
   private static final float TEXT_106 = 0.625F;
   private static final float TEXT_107 = 0.125F;
   private static final float TEXT_108 = 0.125F;
   private static final float TEXT_109 = 0.125F;
   private static final float TEXT_110 = -1.0F;
   private static final float TEXT_111 = 0.5F;
   private static final float TEXT_112 = 0.5F;
   private static final float value12 = 1.0E-4F;
   private static final float value13 = 1.0E-4F;
   private static final float TEXT_113 = 0.9999F;
   private static final float TEXT_114 = 0.9999F;
   private static final int TEXT_115 = 16777215;
   private static final float TEXT_116 = 3.0F;
   private static final float TEXT_117 = 0.05F;
   private static final String PARTY_MARKERS = "party-markers";
   private static final String PARTY_LABELS = "party-labels";
   private static final String PARTY_MARKERS2 = "party-markers";

   private void uploadMesh(BufferBuilder var1, boolean var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         MeshData var4 = var3;

         try {
            int var5 = var3.vertexBuffer().remaining();
            GpuBuffer var6 = var2 ? this.buffer2 : this.buffer;
            if (var6 == null || var6.isClosed() || (var2 ? this.count3 : this.count2) < var5) {
               if (var6 != null && !var6.isClosed()) {
                  var6.close();
               }

               int var7 = Math.max(4096, Integer.highestOneBit(var5 - 1) << 1);
               var6 = RenderSystem.getDevice().createBuffer(() -> var2 ? PARTY_LABELS : PARTY_MARKERS2, 40, var7);
               if (var2) {
                  this.buffer2 = var6;
                  this.count3 = var7;
               } else {
                  this.buffer = var6;
                  this.count2 = var7;
               }
            }

            CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();
            var19.writeToBuffer(var6.slice(0L, var5), var3.vertexBuffer());
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
            int var9 = var3.drawState().indexCount();
            GpuBuffer var10 = var8.getBuffer(var9);
            RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
            RenderPass var12 = var19.createRenderPass(() -> PARTY_MARKERS, var11.getColorTextureView(), Optional.empty());

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var2 ? this.pipeline2 : this.pipeline);
               var12.setVertexBuffer(0, var6.slice());
               var12.setIndexBuffer(var10, var8.type());
               var12.drawIndexed(var9, 1, 0, 0, 0);
            } catch (Throwable var17) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (var12 != null) {
               var12.close();
            }
         } catch (Throwable var18) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var15) {
                  var18.addSuppressed(var15);
               }
            }

            throw var18;
         }

         if (var4 != null) {
            var4.close();
         }
      }
   }

   private static int applyAlpha(int var0, float var1) {
      return var0 & TEXT_115 | Math.round((var0 >>> 24) * Math.clamp(var1, 0.0F, 1.0F)) << 24;
   }

   public void cleanup() {
      this.map.clear();
      this.level = null;
      this.time = 0L;
      if (this.buffer != null && !this.buffer.isClosed()) {
         this.buffer.close();
      }

      this.buffer = null;
      this.count2 = 0;
      if (this.buffer2 != null && !this.buffer2.isClosed()) {
         this.buffer2.close();
      }

      this.buffer2 = null;
      this.count3 = 0;
   }

   private static void drawMarker(BufferBuilder var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = Math.max(1, mc.getWindow().getScreenWidth());
      float var8 = Math.max(1, mc.getWindow().getScreenHeight());
      addVertexQuad(
         var0,
         RenderContext.getMatrix(),
         TEXT_110 + (var1 + var3 * TEXT_111) * 2.0F / var7,
         1.0F - (var2 + var4 * TEXT_112) * 2.0F / var8,
         0.0F,
         var3 / var7,
         0.0F,
         0.0F,
         0.0F,
         var4 / var8,
         0.0F,
         var5,
         var6
      );
   }

   private static boolean isOnScreen(Vector4f var0) {
      return var0.w > TEXT_117 && Math.abs(var0.x) <= var0.w && Math.abs(var0.y) <= var0.w && var0.z <= var0.w;
   }

   private void updateMarker(PartyMarkerRenderer.PartyMarkerEntry var1, float var2, float var3) {
      PlayerTrackEntry var4 = var1.partyMemberState.getPlayerTrackEntry();
      if (var1.entity instanceof AbstractClientPlayer var5) {
         var1.identifier = var5.getSkin().body().texturePath();
      } else if (mc.getConnection() != null) {
         PlayerInfo var8 = mc.getConnection().getPlayerInfo(var4.entityUuid());
         if (var8 != null) {
            var1.identifier = var8.getSkin().body().texturePath();
         }
      }

      Identifier var7 = var1.identifier != null ? var1.identifier : DefaultPlayerSkin.get(var4.entityUuid()).body().texturePath();
      GpuTextureView var9 = mc.getTextureManager().getTexture(var7).getTextureView();
      Render2D.drawTexture3(var2, var3, TEXT_99, TEXT_100, new Vector4f(TEXT_101), new Vector4f(TEXT_102), new Vector4i(-1), var9);
      Render2D.drawTexture3(
         var2, var3, TEXT_103, TEXT_104, new Vector4f(TEXT_105), new Vector4f(TEXT_106, TEXT_107, TEXT_108, TEXT_109), new Vector4i(-1), var9
      );
   }

   public PartyMarkerRenderer() {
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_PARTY_MARKER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(PARTY_MARKER))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(PARTY_MARKER2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_PARTY_MARKER2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(PARTY_MARKER_LABEL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(PARTY_MARKER_LABEL2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
   }

   public void render(WorldRenderEvent var1, int var2) {
      if (!Rain.getEnabled6()) {
         if (this.level != mc.level) {
            this.cleanup();
            this.level = mc.level;
         }

         if (mc.level != null && mc.player != null && var1.getMatrix() != null && var1.getMatrix2() != null) {
            long var3 = System.nanoTime();
            float var5 = this.time == 0L ? TEXT_1 : Math.clamp((float)(var3 - this.time) / value9, 0.0F, TEXT_2);
            this.time = var3;

            for (PartyMarkerRenderer.PartyMarkerEntry var7 : this.map.values()) {
               var7.enabled = false;
            }

            String var53 = mc.level.dimension().identifier().toString();

            for (PartyManager.PartyMemberState var8 : IrcPartyManager.getManager().getMemberStates().values()) {
               if (var53.equals(var8.getPlayerTrackEntry().dimension()) && IrcPartyManager.getManager().isTracked(var8.getPlayerTrackEntry()) && var3 < var8.getTime5()) {
                  PartyMarkerRenderer.PartyMarkerEntry var9 = this.map.get(var8.getPlayerTrackEntry().getId());
                  if (var9 == null) {
                     if (this.map.size() >= 64) {
                        this.map.pollFirstEntry();
                     }

                     var9 = new PartyMarkerRenderer.PartyMarkerEntry(var8);
                     this.map.put(var8.getPlayerTrackEntry().getId(), var9);
                  }

                  var9.partyMemberState = var8;
                  var9.enabled = true;
               }
            }

            if (!this.map.isEmpty()) {
               float var55 = 1.0F - (float)Math.exp(-var5 * TEXT_3);
               int var56 = Math.max(1, mc.getWindow().getScreenWidth());
               int var57 = Math.max(1, mc.getWindow().getScreenHeight());
               Matrix4f var10 = var1.getMatrix2();
               this.matrix.set(var1.getMatrix()).mul(var10);
               Vec3 var11 = var1.getPosition();
               this.vector.set(1.0F, 0.0F, 0.0F).rotate(mc.gameRenderer.mainCamera().rotation());
               BufferBuilder var12 = null;
               Iterator var13 = this.map.values().iterator();

               while (var13.hasNext()) {
                  PartyMarkerRenderer.PartyMarkerEntry var14 = (PartyMarkerRenderer.PartyMarkerEntry)var13.next();
                  PlayerTrackEntry var15 = var14.partyMemberState.getPlayerTrackEntry();
                  boolean var16 = var15.entityUuid() != null;
                  var14.entity = var16 ? IrcPartyManager.getManager().getEntity(var15) : null;
                  if (var14.entity != null) {
                     var14.entity2 = var14.entity;
                  }

                  Vec3 var17 = var14.entity == null ? null : var14.entity.getPosition(var1.getValue());
                  double var18 = var17 == null ? var15.x() : var17.x;
                  double var20 = var17 == null ? var15.y() : var17.y;
                  double var22 = var17 == null ? var15.z() : var17.z;
                  if (var16) {
                     if (var14.entity != null) {
                        Vec3 var24 = var14.entity.getBoundingBox().getCenter();
                        var18 += var24.x - var14.entity.getX();
                        var20 += var24.y - var14.entity.getY();
                        var22 += var24.z - var14.entity.getZ();
                     } else {
                        EntityType var58 = (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(var15.entityType()));
                        float var25 = var14.entity2 != null ? var14.entity2.getBbHeight() : (var58 != null ? var58.getDimensions().height() : TEXT_4);
                        var20 += var25 * TEXT_5;
                        if (var14.enabled3) {
                           var18 = var14.amount + (var18 - var14.amount) * var55;
                           var20 = var14.amount2 + (var20 - var14.amount2) * var55;
                           var22 = var14.amount3 + (var22 - var14.amount3) * var55;
                        }
                     }

                     var14.amount = var18;
                     var14.amount2 = var20;
                     var14.amount3 = var22;
                     var14.enabled3 = true;
                  }

                  double var59 = var18 - mc.player.getX();
                  double var26 = var20 - mc.player.getY();
                  double var28 = var22 - mc.player.getZ();
                  double var30 = Math.sqrt(var59 * var59 + var26 * var26 + var28 * var28);
                  float var32 = var14.enabled
                     ? smoothstep((float)(var14.partyMemberState.getTime5() - var3) / value10)
                        * smoothstep((float)var30 / TEXT_6)
                        * (TEXT_7 + TEXT_8 / (1.0F + (float)var30 / TEXT_9))
                     : 0.0F;
                  var14.value2 = var14.value2 + (var32 - var14.value2) * var55;
                  if (!var14.enabled && var14.value2 < TEXT_10) {
                     var13.remove();
                  } else {
                     float var33 = (float)(var18 - var11.x);
                     float var34 = (float)(var20 - var11.y);
                     float var35 = (float)(var22 - var11.z);
                     float var36 = Math.clamp(TEXT_11 + (float)var30 * TEXT_12, TEXT_13, TEXT_14);
                     float var37 = Math.clamp(TEXT_15 + (float)var30 * TEXT_16, TEXT_17, TEXT_18);
                     if (var16) {
                        this.matrix.transform(this.color.set(var33, var34, var35, 1.0F));
                     } else {
                        this.matrix.transform(this.color.set(var33, var34 + var36, var35, 1.0F));
                     }

                     this.matrix.transform(this.color2.set(var33, var34, var35, 1.0F));
                     float var38 = Math.max(TEXT_19, Math.max(this.color.w, this.color2.w) * 2.0F / (var57 * Math.max(TEXT_20, var1.getMatrix().m11())));
                     float var39 = Math.max(TEXT_21, var38 * TEXT_22);
                     var14.enabled2 = var16
                        ? isOnScreen(this.color)
                        : isOnScreen(this.matrix, var33, var34 + var36 * TEXT_23, var35, Math.max(var37 * TEXT_24, var39 * TEXT_25), var36 * TEXT_26);
                     if (!var16 && !isOnScreen(this.color)) {
                        if (var14.enabled2 && !isOnScreen(this.color2)) {
                           this.color.add(this.color2).mul(TEXT_27);
                        } else {
                           this.color.set(this.color2);
                        }
                     }

                     float var40 = Math.max(Math.abs(this.color.w), TEXT_28);
                     float var41 = this.color.x / var40;
                     float var42 = this.color.y / var40;
                     var14.value7 = 0.0F;
                     if (!var16 && !var14.enabled2) {
                        double var43 = (var3 - var14.partyMemberState.getTime4()) / amount4;
                        var14.value7 = (float)Math.sin(var43 * amount5 * TEXT_29 / TEXT_30);
                        if (Math.abs(var41) + Math.abs(var42) < TEXT_31) {
                           var42 = TEXT_32;
                        }

                        float var45 = var41 * var56 * TEXT_33;
                        float var46 = -var42 * var57 * TEXT_34;
                        float var47 = Math.max(
                           Math.abs(var45) / Math.max(1.0F, var56 * TEXT_35 - TEXT_36), Math.abs(var46) / Math.max(1.0F, var57 * TEXT_37 - TEXT_38)
                        );
                        var14.value3 = var56 * TEXT_39 + var45 / Math.max(var47, TEXT_40);
                        var14.value4 = var57 * TEXT_41 + var46 / Math.max(var47, TEXT_42);
                        var14.value6 = (float)Math.atan2(var46, var45) + value11;
                     } else {
                        var14.value3 = (var41 + 1.0F) * var56 * TEXT_43;
                        var14.value4 = (1.0F - var42) * var57 * TEXT_44;
                     }

                     var14.value5 = TEXT_45 + TEXT_46 / (1.0F + (float)var30 / TEXT_47);
                     int var60 = (int)Math.min(TEXT_48, Math.round(var30));
                     if (var60 != var14.count) {
                        var14.count = var60;
                        var14.text2 = var60 + "";
                        var14.value8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var14.text2, 13);
                     }

                     if (!var16 && !(var14.value2 < TEXT_49)) {
                        double var44 = (var3 - var14.partyMemberState.getTime4()) / amount6;
                        float var61 = (float)Math.sin(var44 * amount7 * TEXT_50 / TEXT_51);
                        float var62 = var36 * (TEXT_52 + TEXT_53 * var61);
                        float var48 = var36 * (1.0F + TEXT_54 * var61);
                        float var49 = var39 * (1.0F + TEXT_55 * var61);
                        float var50 = (float)(var44 * TEXT_56 - Math.floor(var44 * TEXT_57));
                        int var51 = applyAlpha(var2, var14.value2);
                        if (var12 == null) {
                           var12 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                        }

                        addVertexQuad(var12, var10, var33, var34, var35, var37, 0.0F, 0.0F, 0.0F, 0.0F, var37, 0, var51);
                        float var52 = var37 * (1.0F + var50 * TEXT_58);
                        addVertexQuad(
                           var12,
                           var10,
                           var33,
                           var34 + TEXT_59,
                           var35,
                           var52,
                           0.0F,
                           0.0F,
                           0.0F,
                           0.0F,
                           var52,
                           0,
                           applyAlpha(var2, var14.value2 * (float)Math.sin(var50 * amount8) * TEXT_60)
                        );
                        addVertexQuad(
                           var12,
                           var10,
                           var33,
                           var34 + var62 + var48 * TEXT_61,
                           var35,
                           this.vector.x * var49,
                           this.vector.y * var49,
                           this.vector.z * var49,
                           0.0F,
                           var48 * TEXT_62,
                           0.0F,
                           4,
                           applyAlpha(var2, var14.value2 * (TEXT_63 + TEXT_64 * var61))
                        );
                     }
                  }
               }

               if (var12 != null) {
                  this.uploadMesh(var12, false);
               }
            }
         }
      }
   }

   private static boolean isBehind(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      return var0 * var4 + var1 * var5 + var2 * var6 + var3 + (Math.abs(var0) + Math.abs(var2)) * var7 + Math.abs(var1) * var8 < 0.0F;
   }

   private static boolean isOnScreen(Matrix4f var0, float var1, float var2, float var3, float var4, float var5) {
      return !isBehind(var0.m03() + var0.m00(), var0.m13() + var0.m10(), var0.m23() + var0.m20(), var0.m33() + var0.m30(), var1, var2, var3, var4, var5)
         && !isBehind(var0.m03() - var0.m00(), var0.m13() - var0.m10(), var0.m23() - var0.m20(), var0.m33() - var0.m30(), var1, var2, var3, var4, var5)
         && !isBehind(var0.m03() + var0.m01(), var0.m13() + var0.m11(), var0.m23() + var0.m21(), var0.m33() + var0.m31(), var1, var2, var3, var4, var5)
         && !isBehind(var0.m03() - var0.m01(), var0.m13() - var0.m11(), var0.m23() - var0.m21(), var0.m33() - var0.m31(), var1, var2, var3, var4, var5)
         && !isBehind(var0.m03() - var0.m02(), var0.m13() - var0.m12(), var0.m23() - var0.m22(), var0.m33() - var0.m32(), var1, var2, var3, var4, var5);
   }

   private static void addVertexQuad(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12
   ) {
      var0.addVertex(var1, var2 - var5 - var8, var3 - var6 - var9, var4 - var7 - var10).setUv(var11 + value12, 0.0F).setColor(var12);
      var0.addVertex(var1, var2 - var5 + var8, var3 - var6 + var9, var4 - var7 + var10).setUv(var11 + value13, 1.0F).setColor(var12);
      var0.addVertex(var1, var2 + var5 + var8, var3 + var6 + var9, var4 + var7 + var10).setUv(var11 + TEXT_113, 1.0F).setColor(var12);
      var0.addVertex(var1, var2 + var5 - var8, var3 + var6 - var9, var4 + var7 - var10).setUv(var11 + TEXT_114, 0.0F).setColor(var12);
   }

   private static float smoothstep(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (TEXT_116 - 2.0F * var1);
   }

   public void renderMarkers(int var1, GuiGraphicsExtractor var2) {
      if (mc.level != null
         && mc.player != null
         && !this.map.isEmpty()
         && !Rain.getEnabled6()
         && System.nanoTime() - this.time <= TEXT_65
         && !mc.gui.hud.isHidden()) {
         int var3 = Math.max(1, mc.getWindow().getScreenWidth());
         int var4 = Math.max(1, mc.getWindow().getScreenHeight());
         Matrix4f var5 = RenderContext.getMatrix();
         this.matrix2.set(var5);
         float var6 = RenderContext.getValue();
         BufferBuilder var7 = null;
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            for (PartyMarkerRenderer.PartyMarkerEntry var9 : this.map.values()) {
               if (!(var9.value2 < TEXT_66)) {
                  float var10 = var9.value + var9.value8 + TEXT_67;
                  boolean var11 = var9.partyMemberState.getPlayerTrackEntry().entityUuid() != null;
                  if (!var11 || var9.enabled2) {
                     boolean var12 = var11 && MINECRAFT_PLAYER2.equals(var9.partyMemberState.getPlayerTrackEntry().entityType());
                     if (var12) {
                        var10 += TEXT_68;
                     }

                     float var13 = var9.value5 * GuiScaleUtil.getGuiScale();
                     float var14 = var10 * var13 * TEXT_69;
                     float var15 = var11 ? var9.value3 : Math.clamp(var9.value3, TEXT_70 + var14, Math.max(TEXT_71 + var14, var3 - var14 - TEXT_72));
                     float var16 = var9.enabled2 ? TEXT_73 * var13 : TEXT_74;
                     float var17 = var11
                        ? var9.value4
                        : Math.clamp(
                           var9.value4 - var16 - TEXT_75 * var13, TEXT_76 + TEXT_77 * var13, Math.max(TEXT_78 + TEXT_79 * var13, var4 - 12 - TEXT_80 * var13)
                        );
                     float var18 = var15 - var10 * TEXT_81;
                     float var19 = var17 - TEXT_82;
                     float var20 = TEXT_83 + (var18 + var10 * TEXT_84) * 2.0F / var3;
                     float var21 = 1.0F - var17 * 2.0F / var4;
                     var5.identity().translate(var20, var21, 0.0F).scale(var13, var13, 1.0F).translate(-var20, -var21, 0.0F);
                     RenderContext.setValue(var6 * var9.value2);
                     Render2D.drawRect(var18, var19, var10, TEXT_85, TEXT_86);
                     if (var12) {
                        this.updateMarker(var9, var18 + TEXT_87, var19 + TEXT_88);
                     }

                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var9.text,
                        var18 + (var12 ? 42 : 10),
                        var19 + TEXT_89,
                        14,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var9.text2,
                        var18 + var10 - var9.value8 - TEXT_90,
                        var19 + TEXT_91,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
                     );
                     if (!var11 && !var9.enabled2) {
                        if (var7 == null) {
                           var7 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                        }

                        float var22 = TEXT_92 + var9.value3 * 2.0F / var3;
                        float var23 = 1.0F - var9.value4 * 2.0F / var4;
                        float var24 = (float)var3 / var4;
                        var5.identity()
                           .translate(var22, var23, 0.0F)
                           .scale(1.0F, var24, 1.0F)
                           .rotateZ(-var9.value6)
                           .scale(1.0F, 1.0F / var24, 1.0F)
                           .translate(-var22, -var23, 0.0F);
                        drawMarker(
                           var7,
                           var9.value3 - TEXT_93,
                           var9.value4 - TEXT_94 + var9.value7 * 2.0F,
                           TEXT_95,
                           TEXT_96,
                           8,
                           applyAlpha(var1, var9.value2 * (TEXT_97 + TEXT_98 * var9.value7))
                        );
                     }
                  }
               }
            }
         } finally {
            try {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket());
            } finally {
               var5.set(this.matrix2);
               RenderContext.setValue(var6);
            }
         }

         if (var7 != null) {
            this.uploadMesh(var7, true);
         }
      }
   }

   private static final class PartyMarkerEntry {
      public PartyManager.PartyMemberState partyMemberState;
      public final float value;
      public final String text;
      public boolean enabled;
      public boolean enabled2;
      public float value2;
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public float value7;
      public LivingEntity entity;
      public LivingEntity entity2;
      public Identifier identifier;
      public boolean enabled3;
      public double amount;
      public double amount2;
      public double amount3;
      public int count = -1;
      public String text2 = "";
      public float value8;
      public static final String MINECRAFT_PLAYER = "minecraft:player";

      public PartyMarkerEntry(PartyManager.PartyMemberState var1) {
         this.partyMemberState = var1;
         PlayerTrackEntry var2 = var1.getPlayerTrackEntry();
         EntityType var3 = var2.entityUuid() != null && !MINECRAFT_PLAYER.equals(var2.entityType())
            ? (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(var2.entityType()))
            : null;
         this.text = var3 != null ? var3.getDescription().getString() : var2.name();
         this.value = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), this.text, 14);
      }
   }
}
