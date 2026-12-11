package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.HumanoidArm;

public class SwingRenderEvent extends CancellableEvent implements EventMarker {
   public final PoseStack poseStack;
   public final HumanoidArm humanoidArm;
   public final float value;

   public SwingRenderEvent(PoseStack var1, HumanoidArm var2, float var3) {
      this.poseStack = var1;
      this.humanoidArm = var2;
      this.value = var3;
   }
}
