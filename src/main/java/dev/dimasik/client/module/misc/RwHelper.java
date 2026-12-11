package dev.dimasik.client.module.misc;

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
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.ItemIconEntry;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.TrapRegistry;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class RwHelper extends Module {
   private static final float TEXT_16 = 8.0F;
   private static final long TEXT_17 = 6000L;
   private static final long TEXT_18 = 420L;
   private static final long TEXT_19 = 380L;
   private static final long TEXT_20 = 60000L;
   private static final float TEXT_21 = 0.012F;
   private static final List<BlockPos> blockPosList = collectPositions();
   private static final Set<Long> longSet = toLongSet(blockPosList);
   private static final List<RwHelper.RegionBlockOffset> regionBlockOffsetList = collectOffsets();
   private static final List<RwHelper.RwBounds> rwBoundsList = computeBounds();
   private static final float value2;
   private static final float value3;
   private final InventoryAction inventoryAction = new InventoryAction();
   private final IntegerSetting lovushka;
   private final IntegerSetting enderLovushka;
   private final IntegerSetting kamennayaLovushkaBravohvh;
   private final IntegerSetting adskayaLovushkaBravohvh;
   private final IntegerSetting antipolet;
   private final IntegerSetting temnyyPuls;
   private final SliderSetting distanceTarget;
   private final CheckboxSetting prevyuLovushki;
   private final CheckboxSetting renderAntipoleta;
   private final CheckboxSetting corddropper;
   private final IntegerSetting bindCorddropper;
   private final RenderPipeline pipeline;
   private RwHelper.RwHelperPhase rwHelperPhase;
   private TrapRegistry.TrapDefinition trapDefinition;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private long time4;
   private boolean enabled4;
   private ChunkPos chunkPos;
   private double amount4;
   private boolean enabled22;
   private boolean enabled3;
   private long time5;
   private long time6;
   private TrapRegistry.TrapDefinition trapDefinition2;
   private final List<RwHelper.RwHelperState> rwHelperStateList;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<InteractEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private static final String RWHELPER = "RwHelper";
   private static final String POMOSCHNIK_DONAT_PREDMETOV = "Помощник донат-предметов ReallyWorld";
   private static final String LOVUSHKA = "Ловушка";
   private static final String ENDER_LOVUSHKA = "Эндер Ловушка";
   private static final String KAMENNAYA_LOVUSHKA_BRAVOHVH = "Каменная ловушка (BravoHvH)";
   private static final String ADSKAYA_LOVUSHKA_BRAVOHVH = "Адская ловушка (BravoHvH)";
   private static final String ANTIPOLET = "АнтиПолёт";
   private static final String TEMNYY_PULS = "Тёмный Пульс";
   private static final String DISTANCE_TARGET = "Дистанция цели";
   private static final float TEXT_22 = 6.0F;
   private static final float TEXT_23 = 12.0F;
   private static final float TEXT_24 = 0.5F;
   private static final String PREVYU_LOVUSHKI = "Превью ловушки";
   private static final String RENDER_ANTIPOLETA = "Рендер АнтиПолёта";
   private static final String CORDDROPPER = "CordDropper";
   private static final String BIND_CORDDROPPER = "Бинд CordDropper";
   private static final String DIMASIK_RW_HELPER = "dimasik/rw_helper";
   private static final String TARGET_ESP_CRYSTAL = "target_esp_crystal";
   private static final String TARGET_ESP_CRYSTAL2 = "target_esp_crystal";
   private static final long TEXT_25 = -1L;
   private static final String HUD_ENDER_TRAP = "hud/ender_trap";
   private static final float TEXT_26 = 1.5F;
   private static final long TEXT_27 = -1L;
   private static final long TEXT_28 = 60000L;
   private static final long TEXT_29 = 380L;
   private static final long TEXT_30 = -1L;
   private static final float TEXT_31 = 8.0F;
   private static final long TEXT_32 = 6000L;
   private static final long TEXT_33 = 350L;
   private static final long TEXT_34 = 120L;
   private static final long TEXT_35 = 60L;
   private static final float TEXT_36 = 8.0F;
   private static final float TEXT_37 = 420.0F;
   private static final float TEXT_38 = 380.0F;
   private static final float TEXT_39 = 0.01F;
   private static final float TEXT_40 = 0.18F;
   private static final float TEXT_41 = 0.82F;
   private static final float TEXT_42 = 0.85F;
   private static final float value4 = (float) Math.PI;
   private static final float TEXT_43 = 0.04F;
   private static final float TEXT_44 = 0.18F;
   private static final float TEXT_45 = 0.35F;
   private static final float TEXT_46 = 0.65F;
   private static final float TEXT_47 = 0.08F;
   private static final int TEXT_48 = -10696449;
   private static final float TEXT_49 = 0.35F;
   private static final float TEXT_50 = 0.02F;
   private static final float TEXT_51 = 0.02F;
   private static final float TEXT_52 = 0.02F;
   private static final float TEXT_53 = 0.02F;
   private static final float TEXT_54 = 0.1F;
   private static final float TEXT_55 = 0.03F;
   private static final float TEXT_56 = 0.03F;
   private static final float TEXT_57 = 0.03F;
   private static final float TEXT_58 = 0.03F;
   private static final float TEXT_59 = 0.55F;
   private static final float TEXT_60 = 0.03F;
   private static final float TEXT_61 = 0.03F;
   private static final float TEXT_62 = 0.03F;
   private static final float TEXT_63 = 0.03F;
   private static final float TEXT_64 = 0.55F;
   private static final float TEXT_65 = 0.03F;
   private static final float TEXT_66 = 0.03F;
   private static final float TEXT_67 = 0.03F;
   private static final float TEXT_68 = 0.03F;
   private static final float TEXT_69 = 0.55F;
   private static final float TEXT_70 = 0.03F;
   private static final float TEXT_71 = 0.03F;
   private static final float TEXT_72 = 0.03F;
   private static final float TEXT_73 = 0.03F;
   private static final float TEXT_74 = 0.55F;
   private static final float TEXT_75 = 0.5F;
   private static final float TEXT_76 = 0.5F;
   private static final float TEXT_77 = 2.2F;
   private static final float TEXT_78 = 0.28F;
   private static final float TEXT_79 = 0.08F;
   private static final float TEXT_80 = 0.02F;
   private static final float TEXT_81 = 0.12F;
   private static final float TEXT_82 = 0.09F;
   private static final int TEXT_83 = -4162305;
   private static final int TEXT_84 = -10696449;
   private static final float TEXT_85 = 0.62F;
   private static final int TEXT_86 = -1521409;
   private static final int TEXT_87 = -4657921;
   private static final float TEXT_88 = 0.5F;
   private static final float TEXT_89 = 0.001F;
   private static final float TEXT_90 = 0.01F;
   private static final float TEXT_91 = 0.01F;
   private static final float TEXT_92 = 0.5F;
   private static final float TEXT_93 = 0.5F;
   private static final float TEXT_94 = 0.5F;
   private static final float TEXT_95 = 0.62F;
   private static final float TEXT_96 = 0.38F;
   private static final float TEXT_97 = 2.15F;
   private static final float TEXT_98 = 0.31F;
   private static final float TEXT_99 = 0.5F;
   private static final float TEXT_100 = 0.01F;
   private static final float TEXT_101 = 0.55F;
   private static final float TEXT_102 = 0.45F;
   private static final float TEXT_103 = 2.8F;
   private static final float TEXT_104 = 0.4F;
   private static final float TEXT_105 = 0.25F;
   private static final float TEXT_106 = 0.35F;
   private static final float TEXT_107 = 0.055F;
   private static final float TEXT_108 = 0.04F;
   private static final float TEXT_109 = 0.5F;
   private static final float TEXT_110 = 0.01F;
   private static final float TEXT_111 = 0.012F;
   private static final float TEXT_112 = 0.7F;
   private static final float TEXT_113 = 0.3F;
   private static final float TEXT_114 = 0.22F;
   private static final float TEXT_115 = 0.18F;
   private static final float TEXT_116 = 0.72F;
   private static final float TEXT_117 = 0.22F;
   private static final float TEXT_118 = 0.18F;
   private static final float TEXT_119 = 0.04F;
   private static final float value5 = 1.0E-4F;
   private static final float TEXT_120 = 0.9F;
   private static final float TEXT_121 = 0.9F;
   private static final float value6 = 1.0E-4F;
   private static final float value7 = 1.0E-4F;
   private static final float TEXT_122 = 0.38F;
   private static final float TEXT_123 = 6.0F;
   private static final float TEXT_124 = 15.0F;
   private static final float TEXT_125 = 10.0F;
   private static final float TEXT_126 = 255.0F;
   private static final int TEXT_127 = 16777215;
   private static final long TEXT_128 = 4294967295L;
   private static final long TEXT_129 = 4294967295L;
   private static final long TEXT_130 = 1023L;
   private static final long TEXT_131 = 1023L;
   private static final long TEXT_132 = 1023L;
   private static final double TEXT_133 = 3.5;
   private static final String RWHELPER2 = "rwHelper";
   private static final String RWHELPERVERTICES = "rwHelperVertices";

   private void placeTrap() {
      if (this.trapDefinition == null) {
         this.reset26();
      } else {
         if (this.count3 == -1) {
            int var1 = this.findTrapSlot(this.trapDefinition);
            if (var1 == -1) {
               this.reset26();
               return;
            }

            if (var1 == 40) {
               mc.gameMode.useItem(mc.player, InteractionHand.OFF_HAND);
               mc.player.swing(InteractionHand.OFF_HAND);
               this.reset26();
               return;
            }

            this.count3 = mc.player.getInventory().selected;
            if (var1 < 9) {
               this.count4 = var1;
            } else {
               this.count2 = this.toHotbarSlot(var1);
            }
         }

         InventoryAction.ActionResult var2 = this.inventoryAction.runWithDelay(() -> {
            if (this.count4 != -1) {
               mc.player.getInventory().selected = this.count4;
            } else {
               InventorySlots.clickSlot(this.count3, this.count2);
            }

            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
            mc.player.swing(InteractionHand.MAIN_HAND);
         }, true);
         if (var2 == InventoryAction.ActionResult.SUCCESS) {
            this.rwHelperPhase = RwHelper.RwHelperPhase.RESTORE_TRAP;
         }
      }
   }

   private static List<BlockPos> collectPositions() {
      LinkedHashSet var0 = new LinkedHashSet();
      double var1 = TEXT_133;
      double var3 = 1.0 / var1;
      int var5 = (int)Math.ceil(var1);

      label49:
      for (int var6 = 0; var6 <= var5; var6++) {
         double var7 = var6 * var3;
         double var9 = (var6 + 1) * var3;

         for (int var11 = 0; var11 <= var5; var11++) {
            double var12 = var11 * var3;
            double var14 = (var11 + 1) * var3;

            for (int var16 = 0; var16 <= var5; var16++) {
               double var17 = var16 * var3;
               double var19 = (var16 + 1) * var3;
               if (lengthSquared(var7, var12, var17) > 1.0) {
                  if (var16 == 0) {
                     if (var11 == 0) {
                        return List.copyOf(var0);
                     }
                     continue label49;
                  }
                  break;
               }

               if (!(lengthSquared(var9, var12, var17) <= 1.0) || !(lengthSquared(var7, var14, var17) <= 1.0) || !(lengthSquared(var7, var12, var19) <= 1.0)) {
                  var0.add(new BlockPos(var6, var11, var16));
                  var0.add(new BlockPos(-var6, var11, var16));
                  var0.add(new BlockPos(var6, -var11, var16));
                  var0.add(new BlockPos(var6, var11, -var16));
                  var0.add(new BlockPos(-var6, -var11, var16));
                  var0.add(new BlockPos(var6, -var11, -var16));
                  var0.add(new BlockPos(-var6, var11, -var16));
                  var0.add(new BlockPos(-var6, -var11, -var16));
               }
            }
         }
      }

      return List.copyOf(var0);
   }

   private Player getPlayerByUuid(UUID var1) {
      if (mc.level != null && var1 != null) {
         for (Player var3 : mc.level.players()) {
            if (var3.getUUID().equals(var1) && var3 != mc.player) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private void uploadMesh(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 <= 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               if (var6 > 0) {
                  AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
                  GpuBuffer var8 = var7.getBuffer(var6);
                  IndexType var9 = var7.type();
                  var4 = RenderSystem.getDevice().createBuffer(() -> RWHELPERVERTICES, 32, var3.vertexBuffer());
                  CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
                  RenderTarget var11 = mc.gameRenderer.mainRenderTarget();
                  RenderPass var12 = var10.createRenderPass(
                     () -> RWHELPER2, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var12);
                     var12.setPipeline(this.pipeline);
                     var12.setVertexBuffer(0, var4.slice());
                     var12.setIndexBuffer(var8, var9);
                     var12.drawIndexed(var6, 1, 0, 0, 0);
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

                  return;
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

   private static long packPos(int var0, int var1, int var2) {
      return (var0 + 512 & TEXT_130) << 20 | (var1 + 512 & TEXT_131) << 10 | var2 + 512 & TEXT_132;
   }

   private static List<RwHelper.RwBounds> computeBounds() {
      LinkedHashSet var0 = new LinkedHashSet();
      ArrayList var1 = new ArrayList();

      for (RwHelper.RegionBlockOffset var3 : regionBlockOffsetList) {
         float var4 = var3.getOx();
         float var5 = var3.getOy();
         float var6 = var3.getOz();
         float[][] var7 = getFaceVertices(var3);

         for (int var8 = 0; var8 < 4; var8++) {
            float[] var9 = var7[var8];
            float[] var10 = var7[var8 + 1 & 3];
            long var11 = hashPosition(var4 + var9[0], var5 + var9[1], var6 + var9[2], var4 + var10[0], var5 + var10[1], var6 + var10[2]);
            if (var0.add(var11)) {
               var1.add(new RwHelper.RwBounds(var4 + var9[0], var5 + var9[1], var6 + var9[2], var4 + var10[0], var5 + var10[1], var6 + var10[2]));
            }
         }
      }

      return List.copyOf(var1);
   }

   private float computeProgress(float var1, float var2) {
      float var3 = TEXT_118;
      return Mth.clamp((var2 + var3 - var1) / var3, 0.0F, 1.0F);
   }

   private int drawLine(
      BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11
   ) {
      float var12 = var6 - var3;
      float var13 = var7 - var4;
      float var14 = var8 - var5;
      float var15 = Mth.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
      if (var15 < value5) {
         return 0;
      }

      float var16 = Math.abs(var12) < TEXT_120 ? 1.0F : 0.0F;
      float var17 = Math.abs(var12) < TEXT_121 ? 0.0F : 1.0F;
      float var18 = var17 * var14;
      float var19 = -var16 * var14;
      float var20 = var16 * var13 - var17 * var12;
      float var21 = Mth.sqrt(var18 * var18 + var19 * var19 + var20 * var20);
      if (var21 < value6) {
         return 0;
      }

      var18 = var18 / var21 * var9;
      var19 = var19 / var21 * var9;
      var20 = var20 / var21 * var9;
      float var22 = var13 * var20 - var14 * var19;
      float var23 = var14 * var18 - var12 * var20;
      float var24 = var12 * var19 - var13 * var18;
      float var25 = Mth.sqrt(var22 * var22 + var23 * var23 + var24 * var24);
      if (var25 < value7) {
         return 0;
      }

      var22 = var22 / var25 * var9;
      var23 = var23 / var25 * var9;
      var24 = var24 / var25 * var9;
      Vector4f var26 = ColorHelper.toVector4f(var10);
      Vector4f var27 = ColorHelper.toVector4f(var11);
      this.addQuadVertices(
         var1,
         var2,
         var3 + var18,
         var4 + var19,
         var5 + var20,
         var3 - var18,
         var4 - var19,
         var5 - var20,
         var6 - var18,
         var7 - var19,
         var8 - var20,
         var6 + var18,
         var7 + var19,
         var8 + var20,
         var26
      );
      this.addQuadVertices(
         var1,
         var2,
         var3 + var22,
         var4 + var23,
         var5 + var24,
         var3 - var22,
         var4 - var23,
         var5 - var24,
         var6 - var22,
         var7 - var23,
         var8 - var24,
         var6 + var22,
         var7 + var23,
         var8 + var24,
         var26
      );
      float var28 = TEXT_122;
      this.addQuadVertices(
         var1,
         var2,
         var3 + var18 * var28,
         var4 + var19 * var28,
         var5 + var20 * var28,
         var3 - var18 * var28,
         var4 - var19 * var28,
         var5 - var20 * var28,
         var6 - var18 * var28,
         var7 - var19 * var28,
         var8 - var20 * var28,
         var6 + var18 * var28,
         var7 + var19 * var28,
         var8 + var20 * var28,
         var27
      );
      return 12;
   }

   private int drawQuad(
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
      int var15
   ) {
      Vector4f var16 = ColorHelper.toVector4f(var15);
      this.addColoredVertex(var1, var2, var3, var4, var5, var16);
      this.addColoredVertex(var1, var2, var6, var7, var8, var16);
      this.addColoredVertex(var1, var2, var9, var10, var11, var16);
      this.addColoredVertex(var1, var2, var12, var13, var14, var16);
      return 4;
   }

   private void render(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameRenderer != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = mc.gameRenderer.mainCamera().position();
         Matrix4f var4 = var1.getPoseStack().last().pose();
         BufferBuilder var5 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var6 = 0;
         if (this.renderAntipoleta.getValue() && this.shouldRender()) {
            var6 += this.drawChunkQuad(var5, var4, var3, var2);
         }

         if (this.prevyuLovushki.getValue() && !this.rwHelperStateList.isEmpty()) {
            TrapRegistry.TrapDefinition var7 = this.getHeldTrap();
            if (var7 != null) {
               this.trapDefinition2 = var7;
            }

            TrapRegistry.TrapDefinition var8 = this.trapDefinition2 != null ? this.trapDefinition2 : TrapRegistry.TrapDefinition.TRAP;
            var6 += this.renderTrap(var5, var4, var3, var2, var8);
         }

         this.uploadMesh(var5, var6);
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (var1.getCount2() == 1 && var1.getCount() >= 0 && mc.gui.screen() == null) {
         if (this.corddropper.getValue() && this.matchesValue(this.bindCorddropper, var1.getCount())) {
            this.printPosition();
         } else if (this.rwHelperPhase == RwHelper.RwHelperPhase.IDLE) {
            TrapRegistry.TrapDefinition var2 = this.getTrap(var1.getCount());
            if (var2 != null) {
               int var3 = this.findTrapSlot(var2);
               if (var3 == -1) {
                  ChatUtil.sendChatMessage(var2.getText() + "");
               } else {
                  this.trapDefinition = var2;
                  if (var2.getTrapTriggerMode() == TrapRegistry.TrapTriggerMode.USE) {
                     this.rwHelperPhase = RwHelper.RwHelperPhase.USE_TRAP;
                  } else {
                     this.rwHelperPhase = RwHelper.RwHelperPhase.SWAP_OFFHAND;
                  }

                  this.time4 = System.currentTimeMillis();
               }
            }
         }
      }
   }

   private TrapRegistry.TrapDefinition getTrap(int var1) {
      if (this.matchesValue(this.lovushka, var1)) {
         return TrapRegistry.TrapDefinition.TRAP;
      } else if (this.matchesValue(this.enderLovushka, var1)) {
         return TrapRegistry.TrapDefinition.ENDER_TRAP;
      } else if (this.matchesValue(this.kamennayaLovushkaBravohvh, var1)) {
         return TrapRegistry.TrapDefinition.STONE_TRAP;
      } else if (this.matchesValue(this.adskayaLovushkaBravohvh, var1)) {
         return TrapRegistry.TrapDefinition.HELL_TRAP;
      } else if (this.matchesValue(this.antipolet, var1)) {
         return TrapRegistry.TrapDefinition.ANTI_FLIGHT;
      } else {
         return this.matchesValue(this.temnyyPuls, var1) ? TrapRegistry.TrapDefinition.DARK_PULSE : null;
      }
   }

   private void addQuadVertices(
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
      Vector4f var15
   ) {
      this.addColoredVertex(var1, var2, var3, var4, var5, var15);
      this.addColoredVertex(var1, var2, var6, var7, var8, var15);
      this.addColoredVertex(var1, var2, var9, var10, var11, var15);
      this.addColoredVertex(var1, var2, var12, var13, var14, var15);
   }

   private void releaseShift() {
      if (this.enabled4) {
         if (mc.options != null) {
            mc.options.keyShift.setDown(false);
         }

         this.enabled4 = false;
      }
   }

   private static int applyAlpha(int var0, float var1) {
      return Math.round(TEXT_126 * Mth.clamp(var1, 0.0F, 1.0F)) << 24 | var0 & TEXT_127;
   }

   private int renderTrap(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, TrapRegistry.TrapDefinition var5) {
      float var6 = ((float)mc.level.getGameTime() + var4) * TEXT_82;
      boolean var7 = var5 == TrapRegistry.TrapDefinition.ENDER_TRAP;
      int var8 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var9 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);
      int var10 = ColorHelper.mixColors(var8, var7 ? TEXT_83 : TEXT_84, TEXT_85);
      int var11 = ColorHelper.mixColors(var9, var7 ? TEXT_86 : TEXT_87, TEXT_88);
      float var12 = Math.max(TEXT_89, value3 - value2);
      int var13 = 0;

      for (RwHelper.RwHelperState var15 : this.rwHelperStateList) {
         if (!var15.isTimeout()) {
            float var16 = var15.getFadeValue();
            if (!(var16 <= TEXT_90)) {
               float var17 = var15.getHeight();
               float var18 = var15.easeOutCubic() * (1.0F - this.easeOut(var15.getProgress()));
               if (!(var18 <= TEXT_91)) {
                  Player var19 = this.getPlayerByUuid(var15.uUID);
                  double var20;
                  double var22;
                  double var24;
                  if (var19 != null) {
                     var20 = Mth.lerp(var4, var19.xo, var19.getX());
                     var22 = Mth.lerp(var4, var19.yo, var19.getY());
                     var24 = Mth.lerp(var4, var19.zo, var19.getZ());
                     var15.setPosition(var20, var22, var24, var19.getId());
                  } else {
                     var20 = var15.amount;
                     var22 = var15.amount2;
                     var24 = var15.amount3;
                  }

                  BlockPos var26 = BlockPos.containing(var20, var22, var24).above();
                  float var27 = var26.getX() + TEXT_92;
                  float var28 = var26.getY() + (value2 + value3) * TEXT_93;
                  float var29 = var26.getZ() + TEXT_94;
                  float var30 = TEXT_95 + TEXT_96 * Mth.sin(var6 * TEXT_97 + var15.count * TEXT_98);

                  for (RwHelper.RegionBlockOffset var32 : regionBlockOffsetList) {
                     float var33 = (var32.getOy() + TEXT_99 - value2) / var12;
                     float var34 = this.computeProgress(var33, var18);
                     if (!(var34 <= TEXT_100)) {
                        BlockPos var35 = var26.offset(var32.getOx(), var32.getOy(), var32.getOz());
                        float var36 = TEXT_101
                           + TEXT_102 * Mth.sin(var6 * TEXT_103 + var32.getOx() * TEXT_104 + var32.getOy() * TEXT_105 + var32.getOz() * TEXT_106);
                        var13 += this.renderBlockOutline(
                           var1,
                           var2,
                           var3,
                           var35,
                           var32.axis(),
                           var32.positive(),
                           var27,
                           var28,
                           var29,
                           var17,
                           applyAlpha(var10, (TEXT_107 + TEXT_108 * var36 * var30) * var16 * var34)
                        );
                     }
                  }

                  for (RwHelper.RwBounds var43 : rwBoundsList) {
                     float var44 = (var43.getY1() + var43.getY2()) * TEXT_109;
                     float var45 = (var44 - value2) / var12;
                     float var46 = this.computeProgress(var45, var18);
                     if (!(var46 <= TEXT_110)) {
                        float var47 = this.lerpValue(var26.getX() + var43.getX1(), var27, var17) - (float)var3.x;
                        float var37 = this.lerpValue(var26.getY() + var43.getY1(), var28, var17) - (float)var3.y;
                        float var38 = this.lerpValue(var26.getZ() + var43.getZ1(), var29, var17) - (float)var3.z;
                        float var39 = this.lerpValue(var26.getX() + var43.getX2(), var27, var17) - (float)var3.x;
                        float var40 = this.lerpValue(var26.getY() + var43.getY2(), var28, var17) - (float)var3.y;
                        float var41 = this.lerpValue(var26.getZ() + var43.getZ2(), var29, var17) - (float)var3.z;
                        var13 += this.drawLine(
                           var1,
                           var2,
                           var47,
                           var37,
                           var38,
                           var39,
                           var40,
                           var41,
                           TEXT_111 * (TEXT_112 + TEXT_113 * var17),
                           applyAlpha(var11, (TEXT_114 + TEXT_115 * var30) * var16 * var46),
                           applyAlpha(var10, (TEXT_116 + TEXT_117 * var30) * var16 * var46)
                        );
                     }
                  }
               }
            }
         }
      }

      return var13;
   }

   private static boolean isTrapDefinition(TrapRegistry.TrapDefinition var0) {
      return var0 == TrapRegistry.TrapDefinition.TRAP
         || var0 == TrapRegistry.TrapDefinition.ENDER_TRAP
         || var0 == TrapRegistry.TrapDefinition.STONE_TRAP
         || var0 == TrapRegistry.TrapDefinition.HELL_TRAP;
   }

   private int renderBlockOutline(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, BlockPos var4, int var5, boolean var6, float var7, float var8, float var9, float var10, int var11
   ) {
      float var12 = TEXT_119;
      float var13 = this.lerpValue(var4.getX() + var12, var7, var10) - (float)var3.x;
      float var14 = this.lerpValue(var4.getX() + 1.0F - var12, var7, var10) - (float)var3.x;
      float var15 = this.lerpValue(var4.getY() + var12, var8, var10) - (float)var3.y;
      float var16 = this.lerpValue(var4.getY() + 1.0F - var12, var8, var10) - (float)var3.y;
      float var17 = this.lerpValue(var4.getZ() + var12, var9, var10) - (float)var3.z;
      float var18 = this.lerpValue(var4.getZ() + 1.0F - var12, var9, var10) - (float)var3.z;
      Vector4f var19 = ColorHelper.toVector4f(var11);
      switch (var5) {
         case 0:
            float var22 = var6 ? var14 : var13;
            this.addQuadVertices(var1, var2, var22, var15, var17, var22, var16, var17, var22, var16, var18, var22, var15, var18, var19);
            break;
         case 1:
            float var21 = var6 ? var16 : var15;
            this.addQuadVertices(var1, var2, var13, var21, var17, var14, var21, var17, var14, var21, var18, var13, var21, var18, var19);
            break;
         default:
            float var20 = var6 ? var18 : var17;
            this.addQuadVertices(var1, var2, var13, var15, var20, var14, var15, var20, var14, var16, var20, var13, var16, var20, var19);
      }

      return 4;
   }

   public RwHelper() {
      super(RWHELPER, POMOSCHNIK_DONAT_PREDMETOV, Category.MISC);
      this.lovushka = new IntegerSetting(LOVUSHKA);
      this.enderLovushka = new IntegerSetting(ENDER_LOVUSHKA);
      this.kamennayaLovushkaBravohvh = new IntegerSetting(KAMENNAYA_LOVUSHKA_BRAVOHVH);
      this.adskayaLovushkaBravohvh = new IntegerSetting(ADSKAYA_LOVUSHKA_BRAVOHVH);
      this.antipolet = new IntegerSetting(ANTIPOLET);
      this.temnyyPuls = new IntegerSetting(TEMNYY_PULS);
      this.distanceTarget = new SliderSetting(DISTANCE_TARGET, TEXT_22, 2.0F, TEXT_23).setValue4(TEXT_24);
      this.prevyuLovushki = new CheckboxSetting(PREVYU_LOVUSHKI, true);
      this.renderAntipoleta = new CheckboxSetting(RENDER_ANTIPOLETA, true);
      this.corddropper = new CheckboxSetting(CORDDROPPER, true);
      this.bindCorddropper = new IntegerSetting(BIND_CORDDROPPER, -1, this.corddropper::getValue);
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_RW_HELPER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(TARGET_ESP_CRYSTAL2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.rwHelperPhase = RwHelper.RwHelperPhase.IDLE;
      this.count2 = -1;
      this.count3 = -1;
      this.count4 = -1;
      this.count5 = -1;
      this.time6 = TEXT_25;
      this.rwHelperStateList = new ArrayList<>(2);
      this.eventListener = this::onKeyInput;
      this.eventListener2 = this::tick;
      this.eventListener3 = this::onInteract;
      this.eventListener4 = this::render;
      this.addSettings(
         this.lovushka,
         this.enderLovushka,
         this.kamennayaLovushkaBravohvh,
         this.adskayaLovushkaBravohvh,
         this.antipolet,
         this.temnyyPuls,
         this.distanceTarget,
         this.prevyuLovushki,
         this.renderAntipoleta,
         this.corddropper,
         this.bindCorddropper
      );
   }

   private void trackPlayer(UUID var1) {
      for (RwHelper.RwHelperState var3 : this.rwHelperStateList) {
         if (var3.uUID.equals(var1)) {
            var3.startTimer();
            return;
         }
      }

      this.rwHelperStateList.add(new RwHelper.RwHelperState(var1));
      int var5 = 0;

      for (RwHelper.RwHelperState var4 : this.rwHelperStateList) {
         if (!var4.isActive()) {
            var5++;
         }
      }

      if (var5 > 2) {
         for (RwHelper.RwHelperState var8 : this.rwHelperStateList) {
            if (!var8.isActive()) {
               var8.ensureTimer();
               break;
            }
         }
      }
   }

   private float lerpValue(float var1, float var2, float var3) {
      return var2 + (var1 - var2) * var3;
   }

   private boolean matchesValue(IntegerSetting var1, int var2) {
      return var1.getValue() >= 0 && var1.getValue() == var2;
   }

   private int toHotbarSlot(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private void reset26() {
      if (this.enabled4) {
         this.releaseShift();
      }

      this.rwHelperPhase = RwHelper.RwHelperPhase.IDLE;
      this.trapDefinition = null;
      this.count2 = -1;
      this.count3 = -1;
      this.count4 = -1;
      this.count5 = -1;
      this.time4 = 0L;
   }

   private static double lengthSquared(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   private void update14() {
      if (this.trapDefinition == null) {
         this.reset26();
      } else {
         TrapRegistry.TrapDefinition var1 = TrapRegistry.findDefinition(mc.player.getOffhandItem());
         if (var1 != this.trapDefinition) {
            if (System.currentTimeMillis() - this.time4 > TEXT_33) {
               this.reset26();
            }
         } else {
            this.startSneak();
            if (System.currentTimeMillis() - this.time4 >= TEXT_34) {
               this.releaseShift();
               if (this.count5 != -1) {
                  this.rwHelperPhase = RwHelper.RwHelperPhase.RESTORE_OFFHAND;
                  this.time4 = System.currentTimeMillis();
               } else {
                  this.reset26();
               }
            }
         }
      }
   }

   private float easeInOutQuint(float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return var1 * var1 * var1 * (var1 * (var1 * TEXT_123 - TEXT_124) + TEXT_125);
   }

   static {
      float var0 = Float.POSITIVE_INFINITY;
      float var1 = Float.NEGATIVE_INFINITY;

      for (BlockPos var3 : blockPosList) {
         var0 = Math.min(var0, var3.getY());
         var1 = Math.max(var1, var3.getY() + 1.0F);
      }

      value2 = var0;
      value3 = var1;
   }

   private int drawGradientQuad(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      Vector4f var11 = ColorHelper.toVector4f(var9);
      Vector4f var12 = ColorHelper.toVector4f(var10);
      this.addColoredVertex(var1, var2, var3, var4, var5, var11);
      this.addColoredVertex(var1, var2, var6, var4, var8, var11);
      this.addColoredVertex(var1, var2, var6, var7, var8, var12);
      this.addColoredVertex(var1, var2, var3, var7, var5, var12);
      return 4;
   }

   private void swapItems() {
      if (this.count3 != -1 && (this.count2 != -1 || this.count4 != -1)) {
         InventoryAction.ActionResult var1 = this.inventoryAction.runWithDelay(() -> {
            if (this.count4 != -1) {
               mc.player.getInventory().selected = this.count3;
            } else {
               InventorySlots.clickSlot(this.count3, this.count2);
            }
         }, true);
         if (var1 == InventoryAction.ActionResult.SUCCESS) {
            this.reset26();
         }
      } else {
         this.reset26();
      }
   }

   private static List<RwHelper.RegionBlockOffset> collectOffsets() {
      ArrayList var0 = new ArrayList();
      int[][] var1 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

      for (BlockPos var3 : blockPosList) {
         for (int var4 = 0; var4 < var1.length; var4++) {
            int var5 = var3.getX() + var1[var4][0];
            int var6 = var3.getY() + var1[var4][1];
            int var7 = var3.getZ() + var1[var4][2];
            if (!longSet.contains(BlockPos.asLong(var5, var6, var7))) {
               int var8 = var4 / 2;
               boolean var9 = var4 % 2 == 0;
               var0.add(new RwHelper.RegionBlockOffset(var3.getX(), var3.getY(), var3.getZ(), var8, var9));
            }
         }
      }

      return List.copyOf(var0);
   }

   private void onInteract(InteractEvent var1) {
      if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST) {
         if (var1.getPlayer() == mc.player) {
            if (var1.getEntity() instanceof Player var2) {
               if (var2.isAlive() && !var2.isSpectator()) {
                  if (this.getHeldTrap() != null) {
                     if (!(mc.player.distanceTo(var2) > this.distanceTarget.getValue() + TEXT_26)) {
                        this.trackPlayer(var2.getUUID());
                     }
                  }
               }
            }
         }
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         this.updateTrapState();
         this.updateTargets();
         if (this.enabled4 && this.rwHelperPhase == RwHelper.RwHelperPhase.IDLE) {
            this.releaseShift();
         }

         switch (this.rwHelperPhase) {
            case USE_TRAP:
               this.placeTrap();
               break;
            case RESTORE_TRAP:
               this.swapItems();
               break;
            case SWAP_OFFHAND:
               this.update();
               break;
            case SNEAK:
               this.update14();
               break;
            case RESTORE_OFFHAND:
               this.swapItem();
         }
      } else {
         this.reset26();
         this.reset();
         this.enabled3 = false;
         this.rwHelperStateList.clear();
      }
   }

   private int drawChunkQuad(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4) {
      ChunkPos var5 = this.chunkPos;
      double var6 = this.amount4;
      float var8 = (var5.x() << 4) - (float)var3.x;
      float var9 = (var5.x() << 4) + 16 - (float)var3.x;
      float var10 = (var5.z() << 4) - (float)var3.z;
      float var11 = (var5.z() << 4) + 16 - (float)var3.z;
      float var12 = (float)(var6 - var3.y);
      float var13 = var12 - 1.0F;
      float var14 = var12 + TEXT_36;
      float var15 = Mth.clamp((float)(System.currentTimeMillis() - this.time5) / TEXT_37, 0.0F, 1.0F);
      float var16 = this.easeInOutQuint(var15);
      float var17 = this.easeOut(var15);
      float var18 = this.time6 < 0L ? 0.0F : Mth.clamp((float)(System.currentTimeMillis() - this.time6) / TEXT_38, 0.0F, 1.0F);
      float var19 = var16 * (1.0F - this.easeInOutQuint(var18));
      if (var19 <= TEXT_39) {
         return 0;
      }

      float var20 = (TEXT_40 + TEXT_41 * var17) * (1.0F - var18 * TEXT_42);
      float var21 = var13 + (var14 - var13) * var20;
      float var22 = Mth.sin(var15 * value4) * TEXT_43;
      float var23 = TEXT_44 * (TEXT_45 + TEXT_46 * var17);
      float var24 = ((float)mc.level.getGameTime() + var4) * TEXT_47;
      int var25 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      int var26 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);
      int var27 = ColorHelper.mixColors(var25, TEXT_48, TEXT_49);
      int var28 = 0;
      var28 += this.drawQuad(
         var1,
         var2,
         var8,
         var13 + TEXT_50,
         var10,
         var9,
         var13 + TEXT_51,
         var10,
         var9,
         var13 + TEXT_52,
         var11,
         var8,
         var13 + TEXT_53,
         var11,
         applyAlpha(var27, TEXT_54 * var19)
      );
      var28 += this.drawQuad(
         var1,
         var2,
         var8,
         var13 + TEXT_55,
         var10,
         var8 + var23,
         var13 + TEXT_56,
         var10,
         var8 + var23,
         var13 + TEXT_57,
         var11,
         var8,
         var13 + TEXT_58,
         var11,
         applyAlpha(var25, TEXT_59 * var19)
      );
      var28 += this.drawQuad(
         var1,
         var2,
         var9 - var23,
         var13 + TEXT_60,
         var10,
         var9,
         var13 + TEXT_61,
         var10,
         var9,
         var13 + TEXT_62,
         var11,
         var9 - var23,
         var13 + TEXT_63,
         var11,
         applyAlpha(var25, TEXT_64 * var19)
      );
      var28 += this.drawQuad(
         var1,
         var2,
         var8,
         var13 + TEXT_65,
         var10,
         var9,
         var13 + TEXT_66,
         var10,
         var9,
         var13 + TEXT_67,
         var10 + var23,
         var8,
         var13 + TEXT_68,
         var10 + var23,
         applyAlpha(var25, TEXT_69 * var19)
      );
      var28 += this.drawQuad(
         var1,
         var2,
         var8,
         var13 + TEXT_70,
         var11 - var23,
         var9,
         var13 + TEXT_71,
         var11 - var23,
         var9,
         var13 + TEXT_72,
         var11,
         var8,
         var13 + TEXT_73,
         var11,
         applyAlpha(var25, TEXT_74 * var19)
      );
      float var29 = TEXT_75 + TEXT_76 * Mth.sin(var24 * TEXT_77);
      int var30 = applyAlpha(var27, (TEXT_78 + TEXT_79 * var29) * var19);
      int var31 = applyAlpha(var26, TEXT_80 * var19);
      var28 += this.drawGradientQuad(var1, var2, var8, var13, var10, var9, var21, var10, var30, var31);
      var28 += this.drawGradientQuad(var1, var2, var9, var13, var10, var9, var21, var11, var30, var31);
      var28 += this.drawGradientQuad(var1, var2, var9, var13, var11, var8, var21, var11, var30, var31);
      var28 += this.drawGradientQuad(var1, var2, var8, var13, var11, var8, var21, var10, var30, var31);
      return var28
         + this.drawQuad(
            var1,
            var2,
            var8,
            var21 + var22,
            var10,
            var9,
            var21 + var22,
            var10,
            var9,
            var21 + var22,
            var11,
            var8,
            var21 + var22,
            var11,
            applyAlpha(var25, TEXT_81 * var19)
         );
   }

   private void update() {
      if (this.trapDefinition == null) {
         this.reset26();
      } else {
         TrapRegistry.TrapDefinition var1 = TrapRegistry.findDefinition(mc.player.getOffhandItem());
         if (var1 == this.trapDefinition) {
            this.rwHelperPhase = RwHelper.RwHelperPhase.SNEAK;
            this.time4 = System.currentTimeMillis();
         } else {
            int var2 = this.findTrapSlot(this.trapDefinition);
            if (var2 == -1) {
               ChatUtil.sendChatMessage(this.trapDefinition.getText() + "");
               this.reset26();
            } else if (var2 == 40) {
               this.rwHelperPhase = RwHelper.RwHelperPhase.SNEAK;
               this.time4 = System.currentTimeMillis();
            } else {
               this.count5 = this.toHotbarSlot(var2);
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, this.count5, 40, ContainerInput.SWAP, mc.player);
               if (mc.gui.screen() == null) {
                  mc.player.connection.send(new ServerboundContainerClosePacket(mc.player.containerMenu.containerId));
               }

               this.rwHelperPhase = RwHelper.RwHelperPhase.SNEAK;
               this.time4 = System.currentTimeMillis();
            }
         }
      }
   }

   private void updateTrapState() {
      boolean var1 = TrapRegistry.getInstance().isTrapActive(TrapRegistry.TrapDefinition.ANTI_FLIGHT);
      long var2 = System.currentTimeMillis();
      if (var1 && !this.enabled3 && mc.player != null) {
         this.enabled22 = true;
         this.time5 = var2;
         this.time6 = TEXT_27;
         this.chunkPos = mc.player.chunkPosition();
         this.amount4 = mc.player.getY();
      }

      this.enabled3 = var1;
      if (this.enabled22 || this.time6 >= 0L) {
         boolean var4 = this.enabled22 && var2 - this.time5 < TEXT_28;
         if (var4 && mc.player != null) {
            this.chunkPos = mc.player.chunkPosition();
            this.amount4 = mc.player.getY();
         } else {
            if (this.enabled22) {
               this.enabled22 = false;
               this.time6 = var2;
            }

            if (this.time6 >= 0L && var2 - this.time6 >= TEXT_29) {
               this.reset();
            }
         }
      }
   }

   private void reset() {
      this.chunkPos = null;
      this.enabled22 = false;
      this.time5 = 0L;
      this.time6 = TEXT_30;
   }

   private static float[][] getFaceVertices(RwHelper.RegionBlockOffset var0) {
      return switch (var0.axis()) {
         case 0 -> {
            float var3 = var0.positive() ? 1.0F : 0.0F;
            yield new float[][]{{var3, 0.0F, 0.0F}, {var3, 1.0F, 0.0F}, {var3, 1.0F, 1.0F}, {var3, 0.0F, 1.0F}};
         }
         case 1 -> {
            float var2 = var0.positive() ? 1.0F : 0.0F;
            yield new float[][]{{0.0F, var2, 0.0F}, {1.0F, var2, 0.0F}, {1.0F, var2, 1.0F}, {0.0F, var2, 1.0F}};
         }
         default -> {
            float var1 = var0.positive() ? 1.0F : 0.0F;
            yield new float[][]{{0.0F, 0.0F, var1}, {1.0F, 0.0F, var1}, {1.0F, 1.0F, var1}, {0.0F, 1.0F, var1}};
         }
      };
   }

   private void swapItem() {
      if (this.count5 != -1 && mc.player != null) {
         if (System.currentTimeMillis() - this.time4 >= TEXT_35) {
            mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, this.count5, 40, ContainerInput.SWAP, mc.player);
            if (mc.gui.screen() == null) {
               mc.player.connection.send(new ServerboundContainerClosePacket(mc.player.containerMenu.containerId));
            }

            this.reset26();
         }
      } else {
         this.reset26();
      }
   }

   public float getDistance() {
      return this.distanceTarget.getValue();
   }

   private void updateTargets() {
      long var1 = System.currentTimeMillis();
      boolean var3 = this.getHeldTrap() != null;
      float var4 = this.distanceTarget.getValue() + TEXT_31;
      Iterator var5 = this.rwHelperStateList.iterator();

      while (var5.hasNext()) {
         RwHelper.RwHelperState var6 = (RwHelper.RwHelperState)var5.next();
         if (var6.isTimeout()) {
            var5.remove();
         } else {
            Player var7 = this.getPlayerByUuid(var6.uUID);
            boolean var8 = !var3
               || var7 == null
               || !var7.isAlive()
               || var7.isSpectator()
               || mc.player.distanceTo(var7) > var4
               || var1 - var6.time2 > TEXT_32;
            if (var8) {
               if (!var6.isActive()) {
                  var6.ensureTimer();
               }

               if (var6.isTimeout()) {
                  var5.remove();
               }
            }
         }
      }
   }

   private TrapRegistry.TrapDefinition getHeldTrap() {
      if (mc.player == null) {
         return null;
      }

      TrapRegistry.TrapDefinition var1 = TrapRegistry.findDefinition(mc.player.getMainHandItem());
      if (isTrapDefinition(var1)) {
         return var1;
      }

      TrapRegistry.TrapDefinition var2 = TrapRegistry.findDefinition(mc.player.getOffhandItem());
      return isTrapDefinition(var2) ? var2 : null;
   }

   private boolean shouldRender() {
      return this.renderAntipoleta.getValue() && this.chunkPos != null && (this.enabled22 || this.time6 >= 0L);
   }

   private int findTrapSlot(TrapRegistry.TrapDefinition var1) {
      if (mc.player != null && var1 != null) {
         if (TrapRegistry.findDefinition(mc.player.getOffhandItem()) == var1) {
            return 40;
         }

         for (int var2 = 0; var2 < 36; var2++) {
            if (TrapRegistry.findDefinition(mc.player.getInventory().getItem(var2)) == var1) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private float easeOut(float var1) {
      float var2 = 1.0F - Mth.clamp(var1, 0.0F, 1.0F);
      return 1.0F - var2 * var2 * var2;
   }

   private static Set<Long> toLongSet(List<BlockPos> var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (BlockPos var3 : var0) {
         var1.add(BlockPos.asLong(var3.getX(), var3.getY(), var3.getZ()));
      }

      return Set.copyOf(var1);
   }

   @Override
   public void onDisable() {
      this.reset26();
      this.reset();
      this.enabled3 = false;
      this.rwHelperStateList.clear();
   }

   private void printPosition() {
      if (mc.player != null) {
         BlockPos var1 = mc.player.blockPosition();
         ChatUtil.sendClientMessage("" + var1.getX() + var1.getY() + var1.getZ());
      }
   }

   public List<ItemIconEntry> getIconEntries() {
      return List.of(
         new ItemIconEntry(TrapRegistry.TrapDefinition.TRAP.getItem(), this.lovushka.getValue()),
         new ItemIconEntry(TrapRegistry.TrapDefinition.ENDER_TRAP.getItem(), this.enderLovushka.getValue(), IdentifierFactory.getImageIdentifier(HUD_ENDER_TRAP)),
         new ItemIconEntry(TrapRegistry.TrapDefinition.STONE_TRAP.getItem(), this.kamennayaLovushkaBravohvh.getValue()),
         new ItemIconEntry(TrapRegistry.TrapDefinition.HELL_TRAP.getItem(), this.adskayaLovushkaBravohvh.getValue()),
         new ItemIconEntry(TrapRegistry.TrapDefinition.ANTI_FLIGHT.getItem(), this.antipolet.getValue()),
         new ItemIconEntry(TrapRegistry.TrapDefinition.DARK_PULSE.getItem(), this.temnyyPuls.getValue())
      );
   }

   private void addColoredVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private static long hashPosition(float var0, float var1, float var2, float var3, float var4, float var5) {
      int var6 = Math.round(var0 * 2.0F);
      int var7 = Math.round(var1 * 2.0F);
      int var8 = Math.round(var2 * 2.0F);
      int var9 = Math.round(var3 * 2.0F);
      int var10 = Math.round(var4 * 2.0F);
      int var11 = Math.round(var5 * 2.0F);
      long var12 = packPos(var6, var7, var8);
      long var14 = packPos(var9, var10, var11);
      return var12 <= var14 ? var12 << 32 | var14 & TEXT_128 : var14 << 32 | var12 & TEXT_129;
   }

   private void startSneak() {
      if (mc.options != null) {
         this.enabled4 = true;
         mc.options.keyShift.setDown(true);
      }
   }

   private enum RwHelperPhase {
      IDLE,
      USE_TRAP,
      RESTORE_TRAP,
      SWAP_OFFHAND,
      SNEAK,
      RESTORE_OFFHAND;
   }

   private record RegionBlockOffset(int ox, int oy, int oz, int axis, boolean positive) {
      public int getOz() {
         return this.oz;
      }

      public int getOx() {
         return this.ox;
      }

      public int getOy() {
         return this.oy;
      }
   }

   private record RwBounds(float x1, float y1, float z1, float x2, float y2, float z2) {
      public float getZ1() {
         return this.z1;
      }

      public float getY1() {
         return this.y1;
      }

      public float getX2() {
         return this.x2;
      }

      public float getY2() {
         return this.y2;
      }

      public float getX1() {
         return this.x1;
      }

      public float getZ2() {
         return this.z2;
      }
   }

   private static final class RwHelperState {
      public final UUID uUID;
      public final long time;
      public long time2;
      public long time3;
      public double amount;
      public double amount2;
      public double amount3;
      public int count;
      public static final long TEXT_1 = -1L;
      public static final long TEXT_2 = -1L;
      public static final long TEXT_3 = 380L;
      public static final float TEXT_4 = 420.0F;
      public static final float TEXT_5 = 380.0F;
      public static final float TEXT_6 = 6.0F;
      public static final float TEXT_7 = 15.0F;
      public static final float TEXT_8 = 10.0F;
      public static final float TEXT_9 = 6.0F;
      public static final float TEXT_10 = 15.0F;
      public static final float TEXT_11 = 10.0F;
      public static final float value = (float) Math.PI;
      public static final float TEXT_12 = 0.035F;
      public static final float TEXT_13 = 0.72F;
      public static final float TEXT_14 = 0.28F;
      public static final float TEXT_15 = 0.08F;

      public float getProgress() {
         return this.time3 < 0L ? 0.0F : Mth.clamp((float)(System.currentTimeMillis() - this.time3) / TEXT_5, 0.0F, 1.0F);
      }

      public boolean isTimeout() {
         return this.time3 >= 0L && System.currentTimeMillis() - this.time3 >= TEXT_3;
      }

      public float getHeight() {
         float var1 = this.getFadeProgress();
         float var2 = 1.0F - var1;
         float var3 = 1.0F - var2 * var2 * var2;
         float var4 = Mth.sin(var1 * value) * TEXT_12;
         return TEXT_13 + var3 * TEXT_14 + var4 + this.getProgress() * TEXT_15;
      }

      public RwHelperState(UUID var1) {
         this.time3 = TEXT_1;
         this.uUID = var1;
         long var2 = System.currentTimeMillis();
         this.time = var2;
         this.time2 = var2;
      }

      public boolean isActive() {
         return this.time3 >= 0L;
      }

      public void ensureTimer() {
         if (this.time3 < 0L) {
            this.time3 = System.currentTimeMillis();
         }
      }

      public void startTimer() {
         this.time2 = System.currentTimeMillis();
         this.time3 = TEXT_2;
      }

      public float easeOutCubic() {
         float var1 = this.getFadeProgress();
         float var2 = 1.0F - var1;
         return 1.0F - var2 * var2 * var2;
      }

      public float getFadeProgress() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.time) / TEXT_4, 0.0F, 1.0F);
      }

      public void setPosition(double var1, double var3, double var5, int var7) {
         this.amount = var1;
         this.amount2 = var3;
         this.amount3 = var5;
         this.count = var7;
      }

      public float getFadeValue() {
         float var1 = this.getFadeProgress();
         var1 = var1 * var1 * var1 * (var1 * (var1 * TEXT_6 - TEXT_7) + TEXT_8);
         float var2 = this.getProgress();
         var2 = var2 * var2 * var2 * (var2 * (var2 * TEXT_9 - TEXT_10) + TEXT_11);
         return var1 * (1.0F - var2);
      }
   }
}
