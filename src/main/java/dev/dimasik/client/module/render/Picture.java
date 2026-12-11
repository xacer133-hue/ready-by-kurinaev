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
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.CustomPictureManager;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.GuiRenderable;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class Picture extends Module implements GuiRenderable {
   private static final float TEXT_12 = 0.7F;
   private static final float TEXT_22 = 0.45F;
   private static final CustomPictureManager.CustomPicture customPicture = new CustomPictureManager.CustomPicture(
      Identifier.fromNamespaceAndPath(Picture.DIMASIK, Picture.TEXTURES_TEST_SOCA), 1.0F
   );
   private static final CustomPictureManager.CustomPicture customPicture2 = new CustomPictureManager.CustomPicture(
      Identifier.fromNamespaceAndPath(Picture.DIMASIK2, Picture.TEXTURES_PICTURE_MIGHTY), Picture.TEXT_7
   );
   private final ModuleOption moduleOption;
   private final ModuleOption moduleOption2;
   private final Map<String, ModuleOption> map;
   private final MultiChoiceSetting image;
   private final MultiChoiceSetting target;
   private final BooleanSetting zagruzitSvoi;
   private final RenderPipeline pipeline;
   private final EventListener<WorldRenderEvent> eventListener;
   private static final String PICTURE = "Picture";
   private static final String RISUET_KARTINKU_ABOVE = "Рисует картинку над головой";
   private static final String SYUSYA = "Сюся";
   private static final String MOGUCHIY_OREL = "Могучий Орёл";
   private static final String IMAGE = "Картинка";
   private static final String TARGET = "Цель";
   private static final String SELF = "На себя";
   private static final String VSEKH = "На всех";
   private static final String FRIENDS = "На друзей";
   private static final String ZAGRUZIT_SVOI = "Загрузить свои";
   private static final String DIMASIK_PICTURE = "dimasik/picture";
   private static final String DEAD_CHAMS = "dead_chams";
   private static final String DEAD_CHAMS2 = "dead_chams";
   private static final String SAMPLER0 = "Sampler0";
   private static final String SELF2 = "На себя";
   private static final String FRIENDS2 = "На друзей";
   private static final float TEXT_32 = 0.7F;
   private static final float TEXT_42 = 90.0F;
   private static final float TEXT_5 = 90.0F;
   private static final float TEXT_6 = 0.45F;
   private static final String EXPLORER_EXE = "explorer.exe";
   private static final String SYUSYA2 = "Сюся";
   private static final String MOGUCHIY_OREL2 = "Могучий Орёл";
   private static final String SAMPLER02 = "Sampler0";
   private static final String PICTURE2 = "picture";
   private static final String PICTUREVERTICES = "pictureVertices";
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_TEST_SOCA = "textures/test/soca.png";
   private static final String DIMASIK2 = "dimasik";
   private static final String TEXTURES_PICTURE_MIGHTY = "textures/picture/mighty_eagle.png";
   private static final float TEXT_7 = 1.9543568F;

   private CustomPictureManager.CustomPicture getPicture() {
      if (this.image.matchesOption(SYUSYA2)) {
         return customPicture;
      }

      if (this.image.matchesOption(MOGUCHIY_OREL2)) {
         return customPicture2;
      }

      ModuleOption var1 = this.image.getModuleOption();
      CustomPictureManager.CustomPicture var2 = var1 == null ? null : CustomPictureManager.getPicture(var1.getText());
      return var2 != null ? var2 : customPicture;
   }

   public Picture() {
      super(PICTURE, RISUET_KARTINKU_ABOVE, Category.RENDER);
      this.moduleOption = new ModuleOption(SYUSYA);
      this.moduleOption2 = new ModuleOption(MOGUCHIY_OREL);
      this.map = new LinkedHashMap<>();
      this.image = new MultiChoiceSetting(IMAGE, this.moduleOption, this.moduleOption2);
      this.target = new MultiChoiceSetting(
         TARGET, new ModuleOption(SELF), new ModuleOption(VSEKH), new ModuleOption(FRIENDS)
      );
      this.zagruzitSvoi = new BooleanSetting(ZAGRUZIT_SVOI).setRunnable(this::openFolder).disable();
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_PICTURE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(DEAD_CHAMS2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.eventListener = this::onWorldRender;
      this.addSettings(this.image, this.target, this.zagruzitSvoi);
      CustomPictureManager.ensureDirectory();
      CustomPictureManager.reloadAsync(false, this::refreshPictures);
   }

   private void refreshPictures() {
      ArrayList var1 = new ArrayList<>(List.of(this.moduleOption, this.moduleOption2));
      HashSet var2 = new HashSet<>(CustomPictureManager.getNames());
      this.map.keySet().removeIf(var1x -> !var2.contains(var1x));

      for (String var4 : CustomPictureManager.getNames()) {
         var1.add(this.map.computeIfAbsent(var4, ModuleOption::new));
      }

      this.image.setSelectedOptions(var1);
   }

   private void renderPicture(WorldRenderEvent var1, CustomPictureManager.CustomPicture var2, Player var3, float var4) {
      Vec3 var5 = new Vec3(Mth.lerp(var4, var3.xo, var3.getX()), Mth.lerp(var4, var3.yo, var3.getY()), Mth.lerp(var4, var3.zo, var3.getZ()));
      float var6 = Mth.rotLerp(var4, var3.yBodyRotO, var3.yBodyRot);
      float var7 = Mth.lerp(var4, var3.xRotO, var3.getXRot());
      boolean var8 = var3.isFallFlying() || var3.isVisuallySwimming() || var3.isVisuallyCrawling();
      float var9 = TEXT_32;
      float var10 = var9 / var2.aspectRatio();
      float var11 = var8 ? var3.getDimensions(Pose.STANDING).height() : var3.getBbHeight();
      PoseStack var12 = var1.getPoseStack();
      var12.pushPose();
      var12.translate(var5.x - var1.getPosition().x, var5.y - var1.getPosition().y, var5.z - var1.getPosition().z);
      var12.mulPose(Axis.YP.rotationDegrees(-var6));
      if (var8) {
         var12.mulPose(Axis.XP.rotationDegrees(var7 + TEXT_42));
      }

      var12.translate(0.0F, var11, 0.0F);
      if (var8) {
         var12.mulPose(Axis.XP.rotationDegrees(-var7 - TEXT_5));
      }

      var12.translate(0.0F, TEXT_6 + var10 / 2.0F, 0.0F);
      Matrix4f var13 = var12.last().pose();
      BufferBuilder var14 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      float var15 = var9 / 2.0F;
      float var16 = var10 / 2.0F;
      this.addVertex(var14, var13, -var15, -var16, 0.0F, 0.0F, 1.0F);
      this.addVertex(var14, var13, -var15, var16, 0.0F, 0.0F, 0.0F);
      this.addVertex(var14, var13, var15, var16, 0.0F, 1.0F, 0.0F);
      this.addVertex(var14, var13, var15, -var16, 0.0F, 1.0F, 1.0F);
      var12.popPose();
      this.drawMesh(var14, var2.texture());
   }

   private boolean matchesTarget(Player var1) {
      if (this.target.matchesOption(SELF2)) {
         return var1 == mc.player;
      } else {
         return this.target.matchesOption(FRIENDS2) ? DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var1.getGameProfile().name()) : true;
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null) {
         CustomPictureManager.CustomPicture var2 = this.getPicture();
         float var3 = var1.getValue();

         for (Player var5 : mc.level.players()) {
            if (this.matchesTarget(var5)) {
               this.renderPicture(var1, var2, var5, var3);
            }
         }
      }
   }

   @Override
   public void onEnable() {
      CustomPictureManager.reloadAsync(false, this::refreshPictures);
   }

   private void drawMesh(BufferBuilder var1, Identifier var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         GpuBuffer var4 = null;

         try {
            DrawState var5 = var3.drawState();
            int var6 = var5.indexCount();
            AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
            GpuBuffer var8 = var7.getBuffer(var6);
            IndexType var9 = var7.type();
            var4 = RenderSystem.getDevice().createBuffer(() -> PICTUREVERTICES, 32, var3.vertexBuffer());
            RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
            AbstractTexture var11 = mc.getTextureManager().getTexture(var2);
            CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var13 = var12.createRenderPass(
               () -> PICTURE2, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var13);
               var13.setPipeline(this.pipeline);
               var13.bindTexture(SAMPLER02, var11.getTextureView(), var11.getSampler());
               var13.setVertexBuffer(0, var4.slice());
               var13.setIndexBuffer(var8, var9);
               var13.drawIndexed(var6, 1, 0, 0, 0);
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
            if (var4 != null) {
               var4.close();
            }

            var3.close();
         }
      }
   }

   private void openFolder() {
      try {
         CustomPictureManager.ensureDirectory();
         new ProcessBuilder(EXPLORER_EXE, CustomPictureManager.file.getAbsolutePath()).start();
         CustomPictureManager.reloadAsync(true, this::refreshPictures);
      } catch (Exception var3) {
         String var2 = var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName();
         if (mc.player != null) {
            ChatUtil.sendChatMessage(var2 + "");
            ChatUtil.sendChatMessage(CustomPictureManager.file.getAbsolutePath() + "");
         }
      }
   }

   private void addVertex(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
