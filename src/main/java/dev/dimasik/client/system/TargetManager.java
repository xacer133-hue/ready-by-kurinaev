package dev.dimasik.client.system;

import java.util.ArrayList;
import lombok.Generated;

public class TargetManager extends ArrayList<Rotation> {
   private final CameraSmoother cameraSmoother = new CameraSmoother(null);
   private final JitterRotation jitterRotation = new JitterRotation(null);
   private final SmoothRotation smoothRotation = new SmoothRotation(null);
   private final RotationStateMachine rotationStateMachine = new RotationStateMachine(null);
   private final PredictiveRotation predictiveRotation = new PredictiveRotation(null);
   private final ProjectionUtil projectionUtil = new ProjectionUtil(null);
   private final RotationSmoother rotationSmoother = new RotationSmoother(null);
   private final AuraRotation auraRotation = new AuraRotation(null);
   private final HumanAimRotation humanAimRotation = new HumanAimRotation(null);
   private Rotation rotation = null;
   private Rotation rotation2 = null;
   private int count = 0;
   private int count2 = 0;
   private int count3 = 0;
   private boolean enabled = false;

   @Generated
   public AuraRotation getAuraRotation() {
      return this.auraRotation;
   }

   @Generated
   public int getCount3() {
      return this.count3;
   }

   public boolean setRotation(Rotation var1) {
      if (this.count > 0) {
         return false;
      }

      this.rotation = var1;
      return true;
   }

   @Generated
   public SmoothRotation getSmoothRotation() {
      return this.smoothRotation;
   }

   public boolean releaseRotation2(Rotation var1) {
      if (this.rotation != var1 && this.rotation2 != var1) {
         return false;
      }

      this.rotation = null;
      this.rotation2 = null;
      this.count = 0;
      this.count2 = 0;
      this.count3 = 0;
      this.enabled = false;
      return true;
   }

   @Generated
   public HumanAimRotation getHumanAimRotation() {
      return this.humanAimRotation;
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }

   public void updateRelease() {
      if (this.rotation2 != null && !this.enabled && this.rotation == this.rotation2) {
         if (++this.count3 > this.count2) {
            this.rotation = null;
            this.enabled = true;
         }
      }
   }

   @Generated
   public RotationSmoother getRotationSmoother() {
      return this.rotationSmoother;
   }

   @Generated
   public ProjectionUtil getProjectionUtil() {
      return this.projectionUtil;
   }

   @Generated
   public JitterRotation getJitterRotation() {
      return this.jitterRotation;
   }

   @Generated
   public PredictiveRotation getPredictiveRotation() {
      return this.predictiveRotation;
   }

   public boolean clearRotation(Rotation var1) {
      if (!this.isCurrentRotation(var1)) {
         return false;
      }

      this.rotation2 = null;
      this.count = 0;
      this.count2 = 0;
      this.count3 = 0;
      this.enabled = false;
      return true;
   }

   @Generated
   public int getCount2() {
      return this.count2;
   }

   public boolean isCurrentRotation(Rotation var1) {
      return this.enabled && this.rotation2 == var1;
   }

   public TargetManager() {
      this.add(this.cameraSmoother);
      this.add(this.jitterRotation);
      this.add(this.rotationSmoother);
      this.add(this.smoothRotation);
      this.add(this.rotationStateMachine);
      this.add(this.predictiveRotation);
      this.add(this.auraRotation);
      this.add(this.projectionUtil);
      this.add(this.humanAimRotation);
   }

   public boolean releaseRotation(Rotation var1) {
      if (this.rotation == var1 && this.rotation2 == var1) {
         this.rotation = null;
         this.enabled = true;
         return true;
      } else {
         return false;
      }
   }

   @Generated
   public RotationStateMachine getRotationStateMachine() {
      return this.rotationStateMachine;
   }

   public boolean requestRotation(Rotation var1, int var2, int var3) {
      if (this.count > var3) {
         return false;
      }

      this.rotation = var1;
      this.rotation2 = var1;
      this.count = var3;
      this.count2 = var2;
      this.count3 = -1;
      this.enabled = false;
      return true;
   }

   @Generated
   public CameraSmoother getCameraSmoother() {
      return this.cameraSmoother;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public Rotation getRotation() {
      return this.rotation;
   }

   @Generated
   public Rotation getRotation2() {
      return this.rotation2;
   }
}
