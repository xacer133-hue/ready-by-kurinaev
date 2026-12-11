package dev.dimasik.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.system.FireworkRotation;
import dev.dimasik.client.system.ElytraTargetEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FireworkRocketEntity.class)
public abstract class FireworkRocketEntityMixin extends Projectile {
   @Unique
   private Vec3 rotation;
   @Shadow
   private LivingEntity attachedToEntity;
   private static final float TEXT_1 = 1.5F;
   private static final float TEXT_2 = 1.5F;
   private static final float TEXT_3 = 1.5F;
   private static final double TEXT_4 = 0.1;
   private static final double TEXT_5 = 0.5;
   private static final double TEXT_6 = 0.1;
   private static final double TEXT_7 = 0.5;
   private static final double TEXT_8 = 0.1;
   private static final double TEXT_9 = 0.5;

   public FireworkRocketEntityMixin(EntityType<? extends Projectile> var1, Level var2) {
      super(var1, var2);
   }

   @ModifyExpressionValue(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")
   )
   public Vec3 tick(Vec3 var1) {
      if (this.attachedToEntity == Minecraft.getInstance().player) {
         FireworkRotation var2 = new FireworkRotation(this.attachedToEntity.getYRot(), this.attachedToEntity.getXRot());
         DimasikClient.getDimasikClient().getEventBus().post(var2);
         this.rotation = this.calculateViewVector(var2.getValue2(), var2.getValue());
      } else {
         this.rotation = var1;
      }

      return this.rotation;
   }

   @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;add(DDD)Lnet/minecraft/world/phys/Vec3;", ordinal = 0))
   public Vec3 tick(Vec3 var1, double var2, double var4, double var6) {
      ElytraTargetEvent var8 = new ElytraTargetEvent(this.attachedToEntity, TEXT_1, TEXT_2, TEXT_3);
      DimasikClient.getDimasikClient().getEventBus().post(var8);
      return var1.add(
         this.rotation.x * TEXT_4 + (this.rotation.x * var8.getValue() - var1.x) * TEXT_5,
         this.rotation.y * TEXT_6 + (this.rotation.y * var8.getValue2() - var1.y) * TEXT_7,
         this.rotation.z * TEXT_8 + (this.rotation.z * var8.getValue3() - var1.z) * TEXT_9
      );
   }
}
