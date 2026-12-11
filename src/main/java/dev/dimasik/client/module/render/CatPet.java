package dev.dimasik.client.module.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aimbot;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.CatPetNavigator;
import dev.dimasik.client.system.CatModelBuffer;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.CatPetSkin;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.CatPetRenderer;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CatPetAnimator;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.InteractEvent;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class CatPet extends Module {
   private static final float TEXT_110 = 0.0625F;
   private final MultiChoiceSetting okras;
   private final MultiChoiceSetting golos;
   private final SliderSetting speed;
   private final SliderSetting size;
   private final SliderSetting distance;
   private final SliderSetting udarovDlyaMyau;
   private final SliderSetting volume;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final CatPetNavigator catPetNavigator;
   private final CatPetAnimator catPetAnimator;
   private final CatPetRenderer renderer;
   private final CatModelBuffer catModelBuffer;
   private final CategoryAnimation animation2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<InteractEvent> eventListener2;
   private final EventListener<WorldRenderEvent> eventListener3;
   private int count;
   private static final String CATPET = "CatPet";
   private static final String KOT_POMOSCHNIK_MACHKIN = "Кот-помощник Мачкин";
   private static final String OKRAS = "Окрас";
   private static final String MACHKIN = "Machkin";
   private static final String JELLIE = "Jellie";
   private static final String TABBY = "Tabby";
   private static final String BLACK = "Black";
   private static final String RED = "Red";
   private static final String SIAMESE = "Siamese";
   private static final String BRITISH = "British";
   private static final String CALICO = "Calico";
   private static final String PERSIAN = "Persian";
   private static final String RAGDOLL = "Ragdoll";
   private static final String WHITE = "White";
   private static final String ALL_BLACK = "All Black";
   private static final String GOLOS = "Голос";
   private static final String SPEED = "Скорость";
   private static final float TEXT_27 = 0.15F;
   private static final float TEXT_32 = 0.05F;
   private static final float TEXT_42 = 0.3F;
   private static final float TEXT_5 = 0.01F;
   private static final String SIZE = "Размер";
   private static final float TEXT_6 = 0.95F;
   private static final float TEXT_7 = 0.3F;
   private static final float TEXT_8 = 1.5F;
   private static final float TEXT_9 = 0.05F;
   private static final String DISTANCE = "Дистанция";
   private static final float TEXT_10 = 1.5F;
   private static final float TEXT_11 = 0.5F;
   private static final float TEXT_12 = 4.0F;
   private static final float TEXT_13 = 0.25F;
   private static final String UDAROV_DLYA_MYAU = "Ударов для мяу";
   private static final float TEXT_14 = 5.0F;
   private static final float TEXT_15 = 20.0F;
   private static final String VOLUME = "Громкость";
   private static final float TEXT_16 = 0.05F;
   private static final String DIMASIK_CAT_PET = "dimasik/cat_pet_skin";
   private static final String CAT_PET = "cat_pet";
   private static final String CAT_PET_SKIN = "cat_pet_skin";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_CAT_PET2 = "dimasik/cat_pet_shadow";
   private static final String CAT_PET2 = "cat_pet";
   private static final String CAT_PET_SHADOW = "cat_pet_shadow";
   private static final float TEXT_17 = 2.6F;
   private static final float TEXT_18 = 0.02F;
   private static final float TEXT_19 = 0.0625F;
   private static final float TEXT_20 = 0.86F;
   private static final float TEXT_21 = 0.14F;
   private static final float TEXT_22 = 20.0F;
   private static final String JELLIE2 = "Jellie";
   private static final String TABBY2 = "Tabby";
   private static final String BLACK2 = "Black";
   private static final String RED2 = "Red";
   private static final String SIAMESE2 = "Siamese";
   private static final String BRITISH2 = "British";
   private static final String CALICO2 = "Calico";
   private static final String PERSIAN2 = "Persian";
   private static final String RAGDOLL2 = "Ragdoll";
   private static final String WHITE2 = "White";
   private static final String ALL_BLACK2 = "All Black";
   private static final String MINECRAFT = "minecraft";
   private static final String TEXTURES_ENTITY_CAT = "textures/entity/cat/cat_jellie.png";
   private static final String MINECRAFT2 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT2 = "textures/entity/cat/cat_tabby.png";
   private static final String MINECRAFT3 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT3 = "textures/entity/cat/cat_black.png";
   private static final String MINECRAFT4 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT4 = "textures/entity/cat/cat_red.png";
   private static final String MINECRAFT5 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT5 = "textures/entity/cat/cat_siamese.png";
   private static final String MINECRAFT6 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT6 = "textures/entity/cat/cat_british_shorthair.png";
   private static final String MINECRAFT7 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT7 = "textures/entity/cat/cat_calico.png";
   private static final String MINECRAFT8 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT8 = "textures/entity/cat/cat_persian.png";
   private static final String MINECRAFT9 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT9 = "textures/entity/cat/cat_ragdoll.png";
   private static final String MINECRAFT10 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT10 = "textures/entity/cat/cat_white.png";
   private static final String MINECRAFT11 = "minecraft";
   private static final String TEXTURES_ENTITY_CAT11 = "textures/entity/cat/cat_all_black.png";
   private static final String DIMASIK = "dimasik";
   private static final String TEXTURES_ENTITY_CAT12 = "textures/entity/cat/machkin.png";
   private static final double TEXT_23 = 0.5;
   private static final float TEXT_24 = 0.55F;
   private static final float TEXT_25 = 0.45F;
   private static final float TEXT_26 = 15.0F;

   private Identifier getTexture2() {
      return switch (this.okras.getModuleOption().getText()) {
         case JELLIE2 -> Identifier.fromNamespaceAndPath(MINECRAFT, TEXTURES_ENTITY_CAT);
         case TABBY2 -> Identifier.fromNamespaceAndPath(MINECRAFT2, TEXTURES_ENTITY_CAT2);
         case BLACK2 -> Identifier.fromNamespaceAndPath(MINECRAFT3, TEXTURES_ENTITY_CAT3);
         case RED2 -> Identifier.fromNamespaceAndPath(MINECRAFT4, TEXTURES_ENTITY_CAT4);
         case SIAMESE2 -> Identifier.fromNamespaceAndPath(MINECRAFT5, TEXTURES_ENTITY_CAT5);
         case BRITISH2 -> Identifier.fromNamespaceAndPath(MINECRAFT6, TEXTURES_ENTITY_CAT6);
         case CALICO2 -> Identifier.fromNamespaceAndPath(MINECRAFT7, TEXTURES_ENTITY_CAT7);
         case PERSIAN2 -> Identifier.fromNamespaceAndPath(MINECRAFT8, TEXTURES_ENTITY_CAT8);
         case RAGDOLL2 -> Identifier.fromNamespaceAndPath(MINECRAFT9, TEXTURES_ENTITY_CAT9);
         case WHITE2 -> Identifier.fromNamespaceAndPath(MINECRAFT10, TEXTURES_ENTITY_CAT10);
         case ALL_BLACK2 -> Identifier.fromNamespaceAndPath(MINECRAFT11, TEXTURES_ENTITY_CAT11);
         default -> Identifier.fromNamespaceAndPath(DIMASIK, TEXTURES_ENTITY_CAT12);
      };
   }

   private void handleInteract(InteractEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
            if (++this.count >= Math.round(this.udarovDlyaMyau.getValue())) {
               this.count = 0;
               this.catPetAnimator.jump();
               CatPetSkin.fromName(this.golos.getModuleOption().getText()).setAlpha(this.volume.getValue());
            }
         }
      }
   }

   public CatPet() {
      super(CATPET, KOT_POMOSCHNIK_MACHKIN, Category.RENDER);
      this.okras = new MultiChoiceSetting(
         OKRAS,
         new ModuleOption(MACHKIN),
         new ModuleOption(JELLIE),
         new ModuleOption(TABBY),
         new ModuleOption(BLACK),
         new ModuleOption(RED),
         new ModuleOption(SIAMESE),
         new ModuleOption(BRITISH),
         new ModuleOption(CALICO),
         new ModuleOption(PERSIAN),
         new ModuleOption(RAGDOLL),
         new ModuleOption(WHITE),
         new ModuleOption(ALL_BLACK)
      );
      this.golos = new MultiChoiceSetting(GOLOS, CatPetSkin.getOptions());
      this.speed = new SliderSetting(SPEED, TEXT_27, TEXT_32, TEXT_42).setValue4(TEXT_5);
      this.size = new SliderSetting(SIZE, TEXT_6, TEXT_7, TEXT_8).setValue4(TEXT_9);
      this.distance = new SliderSetting(DISTANCE, TEXT_10, TEXT_11, TEXT_12).setValue4(TEXT_13);
      this.udarovDlyaMyau = new SliderSetting(UDAROV_DLYA_MYAU, TEXT_14, 1.0F, TEXT_15).setValue4(1.0F);
      this.volume = new SliderSetting(VOLUME, 1.0F, 0.0F, 2.0F).setValue4(TEXT_16);
      this.pipeline = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CAT_PET)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(CAT_PET))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(CAT_PET_SKIN))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(true)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline2 = PipelineBuilder.create(PipelineBuilder.snippet)
         .withLocation(DIMASIK_CAT_PET2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(CAT_PET2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(CAT_PET_SHADOW))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build2();
      this.catPetNavigator = new CatPetNavigator();
      this.catPetAnimator = new CatPetAnimator();
      this.renderer = new CatPetRenderer();
      this.catModelBuffer = new CatModelBuffer();
      this.animation2 = new CategoryAnimation(0.0F, TEXT_17, EasingCurves.doubleTransform6);
      this.eventListener = this::onPlayerTick;
      this.eventListener2 = this::handleInteract;
      this.eventListener3 = this::render;
      this.addSettings(this.okras, this.golos, this.speed, this.size, this.distance, this.udarovDlyaMyau, this.volume);
   }

   private boolean isValidTarget(LivingEntity var1) {
      return var1 != null && var1 != mc.player && var1.isAlive() && !var1.isRemoved();
   }

   private LivingEntity getOwner() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null) {
         ModuleManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
         if (var1 == null) {
            return null;
         }

         Aimbot var2 = var1.getAimbot();
         Aura var3 = var1.getAura();
         return var3 != null && var3.isEnabled() && this.isValidTarget(var3.getEntity()) ? var3.getEntity() : null;
      } else {
         return null;
      }
   }

   private void render(WorldRenderEvent var1) {
      if (mc.player != null && mc.level != null && this.catPetNavigator.getEnabled()) {
         this.animation2.setTargetValue(1.0F);
         float var2 = this.animation2.getValue();
         if (!(var2 <= TEXT_18)) {
            float var3 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            CatPet.CatPetRenderState var4 = new CatPet.CatPetRenderState(
               var1.getPoseStack().last().pose(),
               mc.gameRenderer.mainCamera().position(),
               var3,
               TEXT_19 * this.size.getValue() * (TEXT_20 + TEXT_21 * var2),
               var2,
               ((float)mc.level.getGameTime() + var3) / TEXT_22,
               this.getLight(var3)
            );
            this.renderCat(CatModelBuffer.CatTextureLayer.SHADOW, this.pipeline2, var4, null);
            this.renderCat(CatModelBuffer.CatTextureLayer.SKIN, this.pipeline, var4, this.getTexture());
         }
      }
   }

   private AbstractTexture getTexture() {
      return mc.getTextureManager().getTexture(this.getTexture2());
   }

   private void renderCat(CatModelBuffer.CatTextureLayer var1, RenderPipeline var2, CatPet.CatPetRenderState var3, AbstractTexture var4) {
      this.catModelBuffer.begin(var1, var3.matrix(), var3.show(), var3.luminance());

      try {
         this.catModelBuffer
            .translate(
               (float)(this.catPetNavigator.lerp(var3.delta()) - var3.camera().x),
               (float)(this.catPetNavigator.lerpAmount(var3.delta()) - var3.camera().y),
               (float)(this.catPetNavigator.lerpValue(var3.delta()) - var3.camera().z)
            );
         this.catModelBuffer.rotateY(this.catPetNavigator.interpolate(var3.delta()));
         this.catModelBuffer.scale(var3.scale());
         this.renderer.render(this.catModelBuffer, this.catPetAnimator, var3.delta(), var3.time());
      } finally {
         this.catModelBuffer.flush(var2, var4);
      }
   }

   private float getLight(float var1) {
      BlockPos var2 = BlockPos.containing(this.catPetNavigator.lerp(var1), this.catPetNavigator.lerpAmount(var1) + TEXT_23, this.catPetNavigator.lerpValue(var1));
      int var3 = mc.level.getBrightness(LightLayer.BLOCK, var2);
      int var4 = mc.level.getBrightness(LightLayer.SKY, var2);
      return TEXT_24 + TEXT_25 * (Math.max(var3, var4) / TEXT_26);
   }

   @Override
   public void onEnable() {
      this.count = 0;
      this.catPetNavigator.setEnabled();
      this.catPetAnimator.resetValues();
      this.animation2.snapTo(0.0F);
   }

   @Override
   public void onDisable() {
      this.catPetNavigator.setEnabled();
   }

   private void onPlayerTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         this.catPetAnimator.pushHistory();
         double var2 = this.catPetNavigator.navigate(this.getOwner(), this.speed.getValue(), this.distance.getValue());
         this.catPetAnimator.update(var2, this.speed.getValue());
      }
   }

   private record CatPetRenderState(Matrix4f matrix, Vec3 camera, float delta, float scale, float show, float time, float luminance) {
   }
}
