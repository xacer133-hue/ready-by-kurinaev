package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import lombok.Generated;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class WorldRenderEvent implements EventMarker {
   private final DeltaTracker deltaTracker;
   private final PoseStack poseStack;
   private final GeometryBatch geometryBatch;
   private final Vec3 position;
   private final float value;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public DeltaTracker getDeltaTracker() {
      return this.deltaTracker;
   }

   @Generated
   public PoseStack getPoseStack() {
      return this.poseStack;
   }

   @Generated
   public Matrix4f getMatrix2() {
      return this.matrix2;
   }

   @Generated
   public WorldRenderEvent(DeltaTracker var1, PoseStack var2, GeometryBatch var3, Vec3 var4, float var5, Matrix4f var6, Matrix4f var7) {
      this.deltaTracker = var1;
      this.poseStack = var2;
      this.geometryBatch = var3;
      this.position = var4;
      this.value = var5;
      this.matrix = var6;
      this.matrix2 = var7;
   }

   @Generated
   public GeometryBatch getGeometryBatch() {
      return this.geometryBatch;
   }

   @Generated
   public Matrix4f getMatrix() {
      return this.matrix;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }
}
