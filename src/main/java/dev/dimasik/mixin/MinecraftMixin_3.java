package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.combat.CrystalAura;
import dev.dimasik.client.module.misc.OpenWalls;
import dev.dimasik.client.module.misc.PvpSafe;
import dev.dimasik.client.system.ExplosionEvent;
import dev.dimasik.client.system.BlockRaycast;
import dev.dimasik.client.system.TickScheduler;
import dev.dimasik.client.system.BlockBreakData;
import dev.dimasik.client.system.AttackEvent;
import dev.dimasik.client.system.RenderHooks;
import dev.dimasik.client.system.EmbeddedPackState;
import dev.dimasik.client.system.SwingAccessor;
import dev.dimasik.client.system.AimEvent;
import dev.dimasik.client.system.GenericEvent;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin_3 {
   @Unique
   private final TickScheduler frame$60 = new TickScheduler(false);
   @Unique
   private final TickScheduler frame$240 = new TickScheduler(false);
   @Shadow
   public @Nullable ClientLevel level;
   @Shadow
   private int rightClickDelay;

   @Inject(method = "updateTitle", at = @At("HEAD"), cancellable = true)
   private void dimasik$unhookWindowTitle(CallbackInfo var1) {
      if (true) {
         Minecraft.getInstance().getWindow().setTitle("ready by kurinaev");
         var1.cancel();
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void tick(CallbackInfo var1) {
      DimasikClient.getDimasikClient().getEventBus().post(new GenericEvent());
   }

   @Inject(method = "runTick", at = @At("HEAD"))
   private void render(boolean var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null) {
         this.frame$60.schedule(60, () -> DimasikClient.getDimasikClient().getEventBus().post(new AimEvent()));
         this.frame$240.schedule(240, () -> DimasikClient.getDimasikClient().getEventBus().post(new AttackEvent()));
      }
   }

   @WrapOperation(
      method = "startUseItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;"
      )
   )
   private InteractionResult openWallsInteract(
      MultiPlayerGameMode var1, LocalPlayer var2, InteractionHand var3, BlockHitResult var4, Operation<InteractionResult> var5
   ) {
      OpenWalls var6 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getOpenWalls();
      if (var6.isEnabled() && !var2.getItemInHand(var3).is(Items.EXPERIENCE_BOTTLE)) {
         BlockHitResult var7 = BlockRaycast.raycast(
            var2, var2.blockInteractionRange(), var1x -> var6.getClassSet().stream().anyMatch(var1xx -> var1xx.isInstance(var1x))
         );
         if (var7.getType() == Type.BLOCK) {
            InteractionResult var8 = (InteractionResult)var5.call(new Object[]{var1, var2, var3, var7});
            return InteractionResult.SUCCESS;
         } else {
            return (InteractionResult)var5.call(new Object[]{var1, var2, var3, var4});
         }
      } else {
         return (InteractionResult)var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void retainCrystalMining(boolean var1, CallbackInfo var2) {
      CrystalAura var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCrystalAura();
      if (var3 != null && var3.canWork()) {
         var2.cancel();
      }
   }

   @Redirect(
      method = "continueAttack",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;continueDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"
      )
   )
   private boolean hookBlockDamage(MultiPlayerGameMode var1, BlockPos var2, Direction var3) {
      BlockState var4 = this.level.getBlockState(var2);
      BlockBreakData var5 = new BlockBreakData(var4, var2, BlockBreakData.BreakPhase.START, var3);
      DimasikClient.getDimasikClient().getEventBus().post(var5);
      if (var5.getEnabled()) {
         return false;
      }

      boolean var6 = var1.continueDestroyBlock(var2, var3);
      DimasikClient.getDimasikClient().getEventBus().post(new BlockBreakData(var4, var2, BlockBreakData.BreakPhase.STOP, var3));
      return var6;
   }

   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"))
   private boolean freecamambassador(KeyMapping var1, Operation<Boolean> var2) {
      boolean var3 = (Boolean)var2.call(new Object[]{var1});
      return var1 == ((Minecraft)(Object)this).options.keyTogglePerspective
            && DimasikClient.getDimasikClient() != null
            && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled()
         ? false
         : var3;
   }

   @Inject(
      method = "startAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;swing(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void hmiAttackSwing(CallbackInfoReturnable<Boolean> var1) {
      Minecraft var2 = (Minecraft)(Object)this;
      if (EmbeddedPackState.isSwingAnimationEnabled() && var2.player instanceof SwingAccessor var3) {
         var3.hMI5_0$resetMainHandSwing(false);
      }
   }

   @Redirect(
      method = "startUseItem",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;swing(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void hmiUseSwing(LocalPlayer var1, InteractionHand var2) {
      if (EmbeddedPackState.isSwingAnimationEnabled() && var1 instanceof SwingAccessor var3) {
         if (var2 == InteractionHand.MAIN_HAND) {
            var3.hMI5_0$resetMainHandSwing(true);
         } else {
            var3.hMI5_0$resetOffHandSwing(true);
         }
      }

      var1.swing(var2);
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void onUseItem(CallbackInfo var1) {
      ExplosionEvent var2 = new ExplosionEvent();
      DimasikClient.getDimasikClient().getEventBus().post(var2);
      if (var2.getEnabled()) {
         this.rightClickDelay = 4;
         var1.cancel();
      }
   }

   @Inject(method = {"disconnectWithProgressScreen()V", "disconnectWithSavingScreen()V"}, at = @At("HEAD"), cancellable = true)
   private void blockPvpDisconnect(CallbackInfo var1) {
      if (PvpSafe.isSafe()) {
         var1.cancel();
      }
   }

   @Inject(method = "disconnectWithProgressScreen(Z)V", at = @At("HEAD"), cancellable = true)
   private void blockPvpTransferDisconnect(boolean var1, CallbackInfo var2) {
      if (PvpSafe.isSafe()) {
         var2.cancel();
      }
   }

   @Inject(method = {"disconnectWithProgressScreen()V", "disconnectWithSavingScreen()V", "disconnectWithProgressScreen(Z)V"}, at = @At("RETURN"))
   private void resetWorldRenderResources(CallbackInfo var1) {
      if (!var1.isCancelled()) {
         RenderHooks.renderEffects();
      }
   }
}
