package dev.dimasik.mixin;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.ProtocolVersionResolver;
import dev.dimasik.client.system.Rotation;
import dev.dimasik.client.system.RotationRequest;
import net.minecraft.client.Options;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
   @Final
   @Shadow
   private Options options;

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   public void tick(CallbackInfo var1) {
      var1.cancel();
      RotationRequest var2 = new RotationRequest(
         KeyboardInput.calculateImpulse(this.options.keyUp.isDown(), this.options.keyDown.isDown()),
         KeyboardInput.calculateImpulse(this.options.keyLeft.isDown(), this.options.keyRight.isDown()),
         this.options.keyUp.isDown(),
         this.options.keyDown.isDown(),
         this.options.keyLeft.isDown(),
         this.options.keyRight.isDown(),
         this.options.keyJump.isDown(),
         this.options.keyShift.isDown(),
         this.options.keySprint.isDown()
      );
      DimasikClient.getDimasikClient().getEventBus().post(var2);
      if (!var2.getEnabled()) {
         Rotation var3 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation();
         if (var3 != null && var3.getEnabled2()) {
            RotationUtil.applyRotation(var2);
         }

         ((KeyboardInput)(Object)this).keyPresses = new Input(var2.getEnabled8(), var2.getEnabled2(), var2.getEnabled3(), var2.getEnabled4(), var2.getEnabled5(), var2.getEnabled6(), var2.getEnabled7());
         if (ProtocolVersionResolver.getTargetVersion() != null && ProtocolVersionResolver.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
            ((KeyboardInput)(Object)this).moveVector = new Vec2(var2.getValue2(), var2.getValue());
         } else {
            ((KeyboardInput)(Object)this).moveVector = new Vec2(var2.getValue2(), var2.getValue()).normalized();
         }
      }
   }
}
