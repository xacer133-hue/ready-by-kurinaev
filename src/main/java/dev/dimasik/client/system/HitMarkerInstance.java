package dev.dimasik.client.system;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class HitMarkerInstance {
   public final Vec3 position;
   public final long time;
   public final long time2;
   public final boolean enabled;
   public final float value;
   public final int count;
   public float value2;
   public boolean enabled2;

   public HitMarkerInstance(Vec3 var1, long var2, long var4, boolean var6, float var7, int var8) {
      this.position = var1;
      this.time = var2;
      this.time2 = var4;
      this.enabled = var6;
      this.value = var7;
      this.count = var8;
   }

   public float getProgress(long var1) {
      return Mth.clamp((float)(var1 - this.time) / (float)this.time2, 0.0F, 1.0F);
   }

   public boolean isExpired(long var1) {
      return var1 - this.time > this.time2;
   }
}
