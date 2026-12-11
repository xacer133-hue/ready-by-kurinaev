package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.render.Hands;
import dev.dimasik.client.module.render.SwingAnimations;
import dev.dimasik.client.module.render.ViewModel;
import dev.dimasik.client.system.ItemFeatureQueue;
import dev.dimasik.client.system.SwingRenderEvent;
import dev.dimasik.client.system.SwingProgressEvent;
import dev.dimasik.client.system.GlobalStateCache;
import dev.dimasik.client.system.HandRenderData;
import dev.dimasik.client.system.ViewModelEvent;
import dev.dimasik.client.system.BlockInHandRenderer;
import dev.dimasik.client.system.EmbeddedPackState;
import dev.dimasik.client.system.SwingAccessor;
import dev.dimasik.client.system.ItemTransformAccess;
import dev.dimasik.client.system.ItemRenderQueue;
import dev.dimasik.client.system.EmbeddedPackInitializer;
import dev.dimasik.client.system.ScriptedParticle;
import dev.dimasik.client.system.HandParticleRenderer;
import dev.dimasik.client.system.LuaApiRegistry;
import dev.dimasik.client.system.LuaPoseModel;
import dev.dimasik.client.system.ItemModelOverride;
import dev.dimasik.client.system.ArmedEntityStateHolder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BellRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.entity.BellBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BellAttachType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemInHandRenderer.class, priority = 1100)
public abstract class ItemInHandRendererMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Unique
   private boolean hmiMainHandSwitchEvent;
   @Unique
   private boolean hmiOffHandSwitchEvent;
   @Unique
   private Item hmiPrevMainHand = Items.AIR;
   @Unique
   private Item hmiPrevOffHand = Items.AIR;
   @Unique
   private final ArrayList<ScriptedParticle> hmiParticles = new ArrayList<>();
   @Unique
   private boolean hmiSwingMHand;
   @Unique
   private boolean hmiSwingOHand;
   @Unique
   private float hmiMainHandSwingProgress;
   @Unique
   private float hmiOffHandSwingProgress;
   private static final double TEXT_1 = 0.22;
   private static final double TEXT_2 = 0.25;
   private static final double TEXT_3 = 0.2;
   private static final String TORCH = "torch";
   private static final double TEXT_4 = -0.05;
   private static final float TEXT_5 = 1.75F;
   private static final float TEXT_6 = 1.75F;
   private static final float TEXT_7 = 1.75F;
   private static final double TEXT_8 = -0.25;
   private static final double TEXT_9 = -0.05;
   private static final float TEXT_10 = 0.3F;
   private static final float TEXT_11 = 0.3F;
   private static final float TEXT_12 = 0.3F;
   private static final double TEXT_13 = -0.9;
   private static final double TEXT_14 = -0.45;
   private static final double TEXT_15 = -0.7;
   private static final float TEXT_16 = -0.3F;
   private static final float TEXT_17 = 0.3F;
   private static final float TEXT_18 = 0.3F;
   private static final float TEXT_19 = 0.3F;
   private static final double TEXT_20 = -0.9;
   private static final double TEXT_21 = -0.45;
   private static final double TEXT_22 = -0.7;
   private static final String ITEM = "ITEM";
   private static final double TEXT_23 = -0.05;
   private static final double TEXT_24 = 0.2;
   private static final double TEXT_25 = 0.1;
   private static final float TEXT_26 = -12.0F;
   private static final String ITEM2 = "ITEM";
   private static final String SCREEN = "SCREEN";
   private static final double TEXT_27 = -0.35;
   private static final double TEXT_28 = 0.2;
   private static final double TEXT_29 = 1.5;
   private static final double TEXT_30 = -0.3;
   private static final double TEXT_31 = -0.6;
   private static final float TEXT_32 = 15.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 0.5F;
   private static final float TEXT_36 = 35.0F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 0.5F;
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = -65.0F;
   private static final float TEXT_41 = 0.5F;
   private static final float TEXT_42 = 0.5F;
   private static final float TEXT_43 = 0.5F;
   private static final float TEXT_44 = 0.9F;
   private static final float TEXT_45 = 0.9F;
   private static final float TEXT_46 = 0.9F;
   private static final double TEXT_47 = 0.5;
   private static final double TEXT_48 = -0.15;
   private static final double TEXT_49 = -0.85;
   private static final float TEXT_50 = 15.0F;
   private static final float TEXT_51 = 0.5F;
   private static final float TEXT_52 = 0.5F;
   private static final float TEXT_53 = 0.5F;
   private static final float TEXT_54 = 0.9F;
   private static final float TEXT_55 = 0.9F;
   private static final float TEXT_56 = 0.9F;
   private static final float TEXT_57 = -1.0F;
   private static final float TEXT_58 = -0.3F;
   private static final float value = (float) Math.PI;
   private static final float TEXT_59 = 0.4F;
   private static final float value2 = (float) (Math.PI * 2);
   private static final float TEXT_60 = -0.4F;
   private static final float value3 = (float) Math.PI;
   private static final float TEXT_61 = 0.64000005F;
   private static final float TEXT_62 = 0.6F;
   private static final float TEXT_63 = -0.6F;
   private static final float TEXT_64 = 0.71999997F;
   private static final float TEXT_65 = 45.0F;
   private static final float value4 = (float) Math.PI;
   private static final float value5 = (float) Math.PI;
   private static final float TEXT_66 = 70.0F;
   private static final float TEXT_67 = -20.0F;
   private static final float TEXT_68 = -1.0F;
   private static final float TEXT_69 = 3.6F;
   private static final float TEXT_70 = 3.5F;
   private static final float TEXT_71 = 120.0F;
   private static final float TEXT_72 = 200.0F;
   private static final float TEXT_73 = -135.0F;
   private static final float TEXT_74 = 5.6F;
   private static final String NORMAL = "Обычный";
   private static final String HMI = "HMI";

   @Shadow
   protected abstract void renderPlayerArm(PoseStack var1, SubmitNodeCollector var2, int var3, float var4, float var5, HumanoidArm var6);

   @Shadow
   protected abstract void submitArmWithItem(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10
   );

   @Shadow
   protected abstract void renderMap(PoseStack var1, SubmitNodeCollector var2, int var3, ItemStack var4);

   @Shadow
   public abstract void renderItem(LivingEntity var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, SubmitNodeCollector var5, int var6);

   @ModifyVariable(method = "submitArmWithItem", at = @At("HEAD"), argsOnly = true)
   private ItemStack replaceCosmeticItem(ItemStack var1) {
      return ItemModelOverride.applyOverride(var1);
   }

   @Inject(
      method = "submitArmWithItem",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0, shift = Shift.AFTER)
   )
   private void applyViewModel(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getEventBus() != null) {
         DimasikClient.getDimasikClient().getEventBus().post(new ViewModelEvent(var8, var6, var4));
      }

      ViewModel var12 = this.hmiViewModel();
      if (var12 != null && !EmbeddedPackState.isSwingAnimationEnabled()) {
         var12.apply(var4, !var6.isEmpty(), var8);
      }
   }

   @Inject(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )
   )
   private void applyViewModelScale(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         ViewModel var12 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getViewModel();
         if (var12 != null && var12.isEnabled()) {
            var12.applyHandScale(var4, var8);
         }
      }
   }

   @WrapOperation(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderPlayerArm(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IFFLnet/minecraft/world/entity/HumanoidArm;)V"
      )
   )
   private void applyVanillaHandPartOffset(
      ItemInHandRenderer var1, PoseStack var2, SubmitNodeCollector var3, int var4, float var5, float var6, HumanoidArm var7, Operation<Void> var8
   ) {
      ViewModel var9 = this.hmiViewModel();
      if (var9 != null && !EmbeddedPackState.isSwingAnimationEnabled()) {
         if (!ViewModel.isItemPart()) {
            var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         }
      } else {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @WrapOperation(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )
   )
   private void applyVanillaItemPartOffset(
      ItemInHandRenderer var1,
      LivingEntity var2,
      ItemStack var3,
      ItemDisplayContext var4,
      PoseStack var5,
      SubmitNodeCollector var6,
      int var7,
      Operation<Void> var8
   ) {
      ViewModel var9 = this.hmiViewModel();
      if (var9 != null && !EmbeddedPackState.isSwingAnimationEnabled()) {
         if (!ViewModel.isHand()) {
            var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         }
      } else {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @Unique
   private ViewModel hmiViewModel() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         ViewModel var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getViewModel();
         return var1 != null && var1.isEnabled() ? var1 : null;
      } else {
         return null;
      }
   }

   @Unique
   private InteractionHand hmiHand(HumanoidArm var1) {
      return this.minecraft.player != null && var1 == this.minecraft.player.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
   }

   @Redirect(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )
   )
   private void hmiRenderOverhaul(
      ItemInHandRenderer var1,
      AbstractClientPlayer var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11
   ) {
      if (!EmbeddedPackState.isSwingAnimationEnabled()) {
         this.submitArmWithItem(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } else if (!var2.isScoping()) {
         var7 = ItemModelOverride.applyOverride(var7);
         ((ItemTransformAccess)(Object)var7).hMI5_0$setTransform(-1);
         boolean var12 = var5 == InteractionHand.MAIN_HAND;
         boolean var13 = false;
         boolean var14 = false;
         if (var12 && var2.isUsingItem() && var2.getUsedItemHand() != var5) {
            ItemStack var15 = var2.getOffhandItem();
            if (var15.getUseAnimation() == ItemUseAnimation.BOW
               || var15.getUseAnimation() == ItemUseAnimation.BOW
               || var15.getUseAnimation() == ItemUseAnimation.CROSSBOW && !CrossbowItem.isCharged(var15)) {
               var7 = Items.AIR.getDefaultInstance();
            }
         }

         if (!var12 && var2.isUsingItem() && var2.getUsedItemHand() != var5) {
            ItemStack var32 = var2.getMainHandItem();
            if (var32.getUseAnimation() == ItemUseAnimation.BOW || var32.getUseAnimation() == ItemUseAnimation.CROSSBOW && !CrossbowItem.isCharged(var32)) {
               var7 = Items.AIR.getDefaultInstance();
            }
         }

         if (var12) {
            this.hmiMainHandSwitchEvent = var7.getItem() != this.hmiPrevMainHand;
         } else {
            this.hmiOffHandSwitchEvent = var7.getItem() != this.hmiPrevOffHand;
         }

         var9.pushPose();
         ViewModel var33 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getViewModel();
         boolean var16 = var33 != null && var33.isEnabled();
         if (var16) {
            var33.applyHandTransform(var5, var7, var9);
         }

         if (var2 instanceof SwingAccessor var17) {
            this.hmiMainHandSwingProgress = var17.hMI5_0$getMainHandSwingProgress(var3);
            this.hmiOffHandSwingProgress = var17.hMI5_0$getOffHandSwingProgress(var3);
            var6 = var12 ? this.hmiMainHandSwingProgress : this.hmiOffHandSwingProgress;
            this.hmiSwingMHand = var17.hMI5_0$getMHandEvent();
            this.hmiSwingOHand = var17.hMI5_0$getOHandEvent();
            var13 = var12 ? var17.hMI5_0$getMInteract() : var17.hMI5_0$getOInteract();
            var14 = var17.hMI5_0$getBlockBreak();
         }

         HumanoidArm var34 = var12 ? var2.getMainArm() : var2.getMainArm().getOpposite();
         boolean var18 = var34 == HumanoidArm.RIGHT;
         int var19 = var18 ? 1 : -1;
         this.hmiScenePose(
            var9,
            var7,
            var18,
            var6,
            var8,
            var2,
            var12,
            var5,
            this.hmiMainHandSwingProgress,
            this.hmiOffHandSwingProgress,
            this.hmiMainHandSwitchEvent,
            this.hmiOffHandSwitchEvent,
            this.hmiSwingMHand,
            this.hmiSwingOHand,
            var13,
            var14,
            this.hmiParticles
         );
         var9.pushPose();
         this.hmiHandRelativePose(
            var9,
            var7,
            var18,
            var6,
            var8,
            var2,
            var12,
            var5,
            this.hmiMainHandSwingProgress,
            this.hmiOffHandSwingProgress,
            this.hmiMainHandSwitchEvent,
            this.hmiOffHandSwitchEvent,
            this.hmiSwingMHand,
            this.hmiSwingOHand,
            var13,
            var14,
            this.hmiParticles
         );
         int var20 = LightCoordsUtil.lightCoordsWithEmission(var11, Block.byItem(var7.getItem()).defaultBlockState().getLightEmission());
         if (!ViewModel.isItemPart()) {
            if (var16) {
               var33.applyItemOffset(var5, false, var9);
            }

            if (var2.isInvisible()) {
               this.hmiApplyArmMatrices(var9, var20, 0.0F, 0.0F, var34);
            } else {
               this.renderPlayerArm(var9, var10, var20, 0.0F, 0.0F, var34);
            }
         }

         var9.popPose();
         var9.pushPose();
         if (var16) {
            var33.applyItemOffset(var5, true, var9);
         }

         Block var21 = Block.byItem(var7.getItem());
         BlockState var22 = var21.defaultBlockState();
         boolean var23 = var21 != Blocks.AIR
            && !var22.is(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
            && !var22.is(BlockTags.CROPS)
            && var7.getUseAnimation() != ItemUseAnimation.EAT
            && !var7.is(Items.REDSTONE)
            && !var7.is(ItemTags.BANNERS)
            && !var7.is(ItemTags.SKULLS)
            && GlobalStateCache.map.getOrDefault(var7.getItem().toString(), true);
         if (!ViewModel.isHand() && var23) {
            var6 = 0.0F;
            BlockState var36 = var22;
            this.hmiItemPose(
               var9,
               var7,
               var18,
               var6,
               var2,
               var12,
               var5,
               var8,
               this.hmiMainHandSwingProgress,
               this.hmiOffHandSwingProgress,
               this.hmiMainHandSwitchEvent,
               this.hmiOffHandSwitchEvent,
               this.hmiSwingMHand,
               this.hmiSwingOHand,
               var13,
               var14,
               this.hmiParticles
            );
            var9.translate(TEXT_1 * var19, TEXT_2, TEXT_3);
            if (var7.is(Items.LEVER) || var36.is(BlockTags.BUTTONS)) {
               var36 = (BlockState)var36.setValue(BlockStateProperties.ATTACH_FACE, AttachFace.FLOOR);
            }

            String var37 = var7.getHoverName().toString().toLowerCase();
            if (!var37.contains(TORCH) && !(var21 instanceof LanternBlock) && !var36.is(BlockTags.ALL_HANGING_SIGNS)) {
               var9.translate(TEXT_8 * var19, TEXT_9, 0.0);
            } else {
               var9.translate(TEXT_4 * var19, 0.0, 0.0);
               var9.scale(TEXT_5, TEXT_6, TEXT_7);
            }

            var9.pushPose();
            var9.scale(TEXT_10, TEXT_11, TEXT_12);
            var9.translate(TEXT_13 * var19, TEXT_14, TEXT_15);
            var9.popPose();
            if (!var18) {
               var9.translate(TEXT_16, 0.0F, 0.0F);
            }

            var9.scale(TEXT_17, TEXT_18, TEXT_19);
            var9.translate(TEXT_20 * var19, TEXT_21, TEXT_22);
            if (var16) {
               var33.applyHandScale(var5, var9);
            }

            if (var7.is(Items.BELL)) {
               BellBlockEntity var26 = new BellBlockEntity(BlockPos.ZERO, Blocks.BELL.defaultBlockState());
               BellRenderState var27 = new BellRenderState();
               var27.lightCoords = var11;
               BlockEntityRenderer var28 = this.minecraft.getBlockEntityRenderDispatcher().getRenderer(var26);
               var28.submit(var27, var9, var10, new CameraRenderState());
               BlockState var29 = (BlockState)Blocks.BELL.defaultBlockState().setValue(BlockStateProperties.BELL_ATTACHMENT, BellAttachType.CEILING);
               BlockInHandRenderer.renderer.updateBlockModel(var29, var9, var10, var11, this.minecraft.level, var2);
            } else {
               if (var36.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
                  var9.pushPose();
                  var9.translate(0.0F, 1.0F, 0.0F);
                  BlockInHandRenderer.renderer
                     .updateBlockModel(
                        (BlockState)var36.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER),
                        var9,
                        var10,
                        var11,
                        this.minecraft.level,
                        var2
                     );
                  var9.popPose();
               }

               BlockInHandRenderer.renderer.updateBlockModel(var36, var9, var10, var11, this.minecraft.level, var2);
            }

            var9.pushPose();
            if (!var18) {
               var9.translate(1.0F, 0.0F, 0.0F);
            }

            HandParticleRenderer.updateParticles(this.hmiParticles, var9, var10, ITEM, var5, var11, var2, var3);
            var9.popPose();
         } else if (!ViewModel.isHand()
            && (
               var7.getUseAnimation() == ItemUseAnimation.BLOCK
                  || var7.getUseAnimation() == ItemUseAnimation.BRUSH
                  || var7.getUseAnimation() == ItemUseAnimation.TRIDENT
            )) {
            this.hmiItemPose(
               var9,
               var7,
               var18,
               var6,
               var2,
               var12,
               var5,
               var8,
               this.hmiMainHandSwingProgress,
               this.hmiOffHandSwingProgress,
               this.hmiMainHandSwitchEvent,
               this.hmiOffHandSwitchEvent,
               this.hmiSwingMHand,
               this.hmiSwingOHand,
               var13,
               var14,
               this.hmiParticles
            );
            if (var16) {
               var33.applyHandScale(var5, var9);
            }

            ItemStack var35 = new ItemStack(var7.getItem(), var7.getCount());
            this.hmiCopyAppearanceComponents(var7, var35);
            ItemStack var25 = var12 ? GlobalStateCache.itemStack : GlobalStateCache.itemStack2;
            if (!var25.is(Items.AIR)) {
               var35 = var25;
            }

            ItemRenderQueue.add(var7);
            ItemFeatureQueue.queueHandRender(this.hmiContext(var18, var6, var2, var5, var12, var8, var13, var14, var7), var7);
            this.renderItem(var2, var35, var18 ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND, var9, var10, var11);
         } else if (!ViewModel.isHand()) {
            this.hmiItemPose(
               var9,
               var7,
               var18,
               var6,
               var2,
               var12,
               var5,
               var8,
               this.hmiMainHandSwingProgress,
               this.hmiOffHandSwingProgress,
               this.hmiMainHandSwitchEvent,
               this.hmiOffHandSwitchEvent,
               this.hmiSwingMHand,
               this.hmiSwingOHand,
               var13,
               var14,
               this.hmiParticles
            );
            if (var7.has(DataComponents.MAP_ID)) {
               var9.pushPose();
               var9.translate(TEXT_23 * var19, TEXT_24, TEXT_25);
               var9.mulPose(Axis.YP.rotationDegrees(TEXT_26 * var19));
               if (var16) {
                  var33.applyHandScale(var5, var9);
               }

               this.renderMap(var9, var10, var11, var7);
               var9.popPose();
            } else {
               ItemStack var24 = var12 ? GlobalStateCache.itemStack : GlobalStateCache.itemStack2;
               if (var24.is(Items.AIR)) {
                  var24 = var7;
               }

               ItemRenderQueue.add(var7);
               ItemFeatureQueue.queueHandRender(this.hmiContext(var18, var6, var2, var5, var12, var8, var13, var14, var7), var7);
               if (var16) {
                  var33.applyHandScale(var5, var9);
               }

               this.renderItem(var2, var24, var18 ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND, var9, var10, var11);
            }

            if (var18) {
               EmbeddedPackInitializer.matrix.set(var9.last().pose());
            } else {
               EmbeddedPackInitializer.matrix2.set(var9.last().pose());
            }

            var9.pushPose();
            HandParticleRenderer.updateParticles(this.hmiParticles, var9, var10, ITEM2, var5, var11, var2, var3);
            var9.popPose();
         }

         var9.popPose();
         var9.popPose();
         if (var12) {
            this.hmiPrevMainHand = var7.getItem();
         } else {
            this.hmiPrevOffHand = var7.getItem();
         }

         if (!ViewModel.enabled5 && !Hands.enabled3) {
            var9.pushPose();
            HandParticleRenderer.updateParticles(this.hmiParticles, var9, var10, SCREEN, var5, var11, var2, var3);
            var9.popPose();
         }

         EmbeddedPackInitializer.value = var3;
         GlobalStateCache.itemStack2 = Items.AIR.getDefaultInstance();
         GlobalStateCache.itemStack = Items.AIR.getDefaultInstance();
      }
   }

   @Unique
   private HandRenderData hmiContext(
      boolean var1, float var2, AbstractClientPlayer var3, InteractionHand var4, boolean var5, float var6, boolean var7, boolean var8, ItemStack var9
   ) {
      return new HandRenderData(
         var1,
         var2,
         var3,
         var4,
         var5,
         EmbeddedPackInitializer.value3,
         var6,
         this.hmiMainHandSwingProgress,
         this.hmiOffHandSwingProgress,
         this.hmiMainHandSwitchEvent,
         this.hmiOffHandSwitchEvent,
         this.hmiSwingMHand,
         this.hmiSwingOHand,
         var7,
         var8,
         var9
      );
   }

   @Unique
   private void hmiScenePose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      float var5,
      AbstractClientPlayer var6,
      boolean var7,
      InteractionHand var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptedParticle> var17
   ) {
      this.hmiExecute(
         LuaApiRegistry.luaPoseModel, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17
      );

      for (LuaPoseModel var19 : LuaApiRegistry.luaPoseModelList) {
         this.hmiExecute(var19, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }

      if (!var2.isEmpty()) {
         var1.translate(0.0, TEXT_27, TEXT_28);
      }
   }

   @Unique
   private void hmiHandRelativePose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      float var5,
      AbstractClientPlayer var6,
      boolean var7,
      InteractionHand var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptedParticle> var17
   ) {
      int var18 = var3 ? 1 : -1;
      this.hmiExecute(
         LuaApiRegistry.luaPoseModel2, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17
      );

      for (LuaPoseModel var20 : LuaApiRegistry.luaPoseModelList2) {
         this.hmiExecute(var20, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }

      if (!var2.isEmpty()) {
         var1.translate(TEXT_29 * var18, TEXT_30, TEXT_31);
         var1.rotateAround(Axis.XP.rotationDegrees(TEXT_32), TEXT_33 * var18, TEXT_34, TEXT_35);
         var1.rotateAround(Axis.YP.rotationDegrees(TEXT_36 * var18), TEXT_37 * var18, TEXT_38, TEXT_39);
         var1.rotateAround(Axis.ZP.rotationDegrees(TEXT_40 * var18), TEXT_41 * var18, TEXT_42, TEXT_43);
         var1.scale(TEXT_44, TEXT_45, TEXT_46);
      }
   }

   @Unique
   private void hmiItemPose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      AbstractClientPlayer var5,
      boolean var6,
      InteractionHand var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptedParticle> var17
   ) {
      int var18 = var3 ? 1 : -1;
      var1.translate(TEXT_47 * var18, TEXT_48, TEXT_49);
      var1.rotateAround(Axis.XP.rotationDegrees(TEXT_50), TEXT_51, TEXT_52, TEXT_53);
      var1.scale(TEXT_54, TEXT_55, TEXT_56);
      this.hmiExecute(
         LuaApiRegistry.luaPoseModel3, var1, var2, var3, var4, var8, var5, var6, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17
      );

      for (LuaPoseModel var20 : LuaApiRegistry.luaPoseModelList3) {
         this.hmiExecute(var20, var1, var2, var3, var4, var8, var5, var6, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }
   }

   @Unique
   private void hmiExecute(
      LuaPoseModel var1,
      PoseStack var2,
      ItemStack var3,
      boolean var4,
      float var5,
      float var6,
      AbstractClientPlayer var7,
      boolean var8,
      InteractionHand var9,
      float var10,
      float var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      List<ScriptedParticle> var18
   ) {
      if (var1 != null) {
         var1.render(
            var2,
            var4,
            GlobalStateCache.map7,
            var5,
            var3,
            var7,
            var9,
            var8,
            EmbeddedPackInitializer.value3,
            var6,
            var10,
            var11,
            var12,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18
         );
      }
   }

   @Unique
   private void hmiApplyArmMatrices(PoseStack var1, int var2, float var3, float var4, HumanoidArm var5) {
      boolean var6 = var5 != HumanoidArm.LEFT;
      float var7 = var6 ? 1.0F : TEXT_57;
      float var8 = Mth.sqrt(var4);
      float var9 = TEXT_58 * Mth.sin(var8 * value);
      float var10 = TEXT_59 * Mth.sin(var8 * value2);
      float var11 = TEXT_60 * Mth.sin(var4 * value3);
      var1.translate(var7 * (var9 + TEXT_61), var10 - TEXT_62 + var3 * TEXT_63, var11 - TEXT_64);
      var1.mulPose(Axis.YP.rotationDegrees(var7 * TEXT_65));
      float var12 = Mth.sin(var4 * var4 * value4);
      float var13 = Mth.sin(var8 * value5);
      var1.mulPose(Axis.YP.rotationDegrees(var7 * var13 * TEXT_66));
      var1.mulPose(Axis.ZP.rotationDegrees(var7 * var12 * TEXT_67));
      var1.translate(var7 * TEXT_68, TEXT_69, TEXT_70);
      var1.mulPose(Axis.ZP.rotationDegrees(var7 * TEXT_71));
      var1.mulPose(Axis.XP.rotationDegrees(TEXT_72));
      var1.mulPose(Axis.YP.rotationDegrees(var7 * TEXT_73));
      var1.translate(var7 * TEXT_74, 0.0F, 0.0F);
   }

   @Unique
   private void hmiCopyAppearanceComponents(ItemStack var1, ItemStack var2) {
      hmiCopyComponent(var1, var2, DataComponents.ENCHANTMENTS);
      hmiCopyComponent(var1, var2, DataComponents.ITEM_MODEL);
      hmiCopyComponent(var1, var2, DataComponents.CUSTOM_MODEL_DATA);
      hmiCopyComponent(var1, var2, DataComponents.CUSTOM_DATA);
   }

   @Unique
   private static <T> void hmiCopyComponent(ItemStack var0, ItemStack var1, DataComponentType<T> var2) {
      if (var0.has(var2)) {
         var1.set(var2, var0.get(var2));
      }
   }

   @ModifyExpressionValue(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer$HandRenderSelection;renderMainHand:Z")
   )
   private boolean hmiRenderMainHand(boolean var1) {
      return EmbeddedPackState.isSwingAnimationEnabled() || var1;
   }

   @ModifyExpressionValue(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer$HandRenderSelection;renderOffHand:Z")
   )
   private boolean hmiRenderOffHand(boolean var1) {
      return EmbeddedPackState.isSwingAnimationEnabled() || var1;
   }

   @Redirect(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getViewYRot(F)F")
   )
   public float redirectYaw(LocalPlayer var1, float var2) {
      return DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset3().x;
   }

   @Redirect(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getViewXRot(F)F")
   )
   public float redirectPitch(LocalPlayer var1, float var2) {
      return DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset3().y;
   }

   @Redirect(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;lerp(FFF)F", ordinal = 0)
   )
   public float redirectRenderPitch(float var1, float var2, float var3) {
      return Mth.lerp(var1, DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset().y, DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset2().y);
   }

   @Redirect(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;lerp(FFF)F", ordinal = 1)
   )
   public float redirectRenderYaw(float var1, float var2, float var3) {
      return Mth.lerp(var1, DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset().x, DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset2().x);
   }

   @Inject(
      method = "submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V",
      at = @At("HEAD")
   )
   private void beginHandsCapture(float var1, PoseStack var2, SubmitNodeCollector var3, LocalPlayer var4, int var5, CallbackInfo var6) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         Hands var7 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHands();
         ViewModel var8 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getViewModel();
         boolean var9 = var8 != null && var8.shouldRender();
         if (!var9 && var7 != null) {
            var7.renderTrail();
         }
      }
   }

   @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
   private void swingArm(float var1, PoseStack var2, int var3, HumanoidArm var4, CallbackInfo var5) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getEventBus() != null) {
         SwingRenderEvent var6 = new SwingRenderEvent(var2, var4, var1);
         DimasikClient.getDimasikClient().getEventBus().post(var6);
         if (var6.getEnabled()) {
            var5.cancel();
         }
      }
   }

   @Inject(method = "applyItemArmAttackTransform", at = @At("HEAD"), cancellable = true)
   private void cancelVanillaSwingOffset(PoseStack var1, HumanoidArm var2, float var3, CallbackInfo var4) {
      if (this.isSwingAnimationsEnabled()) {
         var4.cancel();
      }
   }

   @ModifyVariable(method = "applyItemArmTransform", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private float removeEquipProgress(float var1) {
      return this.isSwingAnimationsEnabled() ? 0.0F : var1;
   }

   @Unique
   private boolean isSwingAnimationsEnabled() {
      DimasikClient var1 = DimasikClient.getDimasikClient();
      if (var1 != null && var1.getClientManagerRegistry() != null && var1.getClientManagerRegistry().getManager() != null) {
         SwingAnimations var2 = var1.getClientManagerRegistry().getManager().getSwingAnimations();
         if (var2 == null || !var2.isEnabled() || var2.svingi.matchesOption(NORMAL)) {
            return false;
         } else if (var2.svingi.matchesOption(HMI)) {
            return true;
         } else {
            return !var2.shouldAnimate() ? false : !var2.onlyAuroy.getValue() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() != null;
         }
      } else {
         return false;
      }
   }

   @ModifyConstant(method = "applyEatTransform", constant = @Constant(floatValue = 0.1F))
   private float modifyEatBobbing(float var1) {
      SwingProgressEvent var2 = new SwingProgressEvent(var1);
      DimasikClient.getDimasikClient().getEventBus().post(var2);
      return var2.getValue();
   }

   @ModifyExpressionValue(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;")
   )
   private ItemStack replaceMainHandStack(ItemStack var1) {
      if (this.minecraft.player == null) {
         return var1;
      }

      ArmedEntityStateHolder var2 = ArmedEntityStateHolder.armedEntityStateHolder.init(this.minecraft.player, var1);
      DimasikClient.getDimasikClient().getEventBus().post(var2);
      return var2.getItemStack();
   }

}
