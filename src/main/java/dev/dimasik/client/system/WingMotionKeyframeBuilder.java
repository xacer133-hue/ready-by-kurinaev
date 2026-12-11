package dev.dimasik.client.system;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.minecraft.world.phys.Vec3;

public final class WingMotionKeyframeBuilder {
   public final Builder<Integer, Vec3> builder = ImmutableMap.builder();

   public WingMotion.WingPathCache buildCache() {
      return new WingMotion.WingPathCache(this.builder.build());
   }

   public WingMotionKeyframeBuilder addKeyframe(int var1, double var2, double var4, double var6) {
      this.builder.put(var1, new Vec3(var2, var4, var6));
      return this;
   }
}
