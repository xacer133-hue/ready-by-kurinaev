package dev.dimasik.client.system;

import lombok.Generated;

public class RemovalFeatureEvent extends CancellableEvent implements EventMarker {
   private final RemovalFeatureEvent.RemovableFeature removableFeature;

   @Generated
   public RemovalFeatureEvent.RemovableFeature getRemovableFeature() {
      return this.removableFeature;
   }

   @Generated
   public RemovalFeatureEvent(RemovalFeatureEvent.RemovableFeature var1) {
      this.removableFeature = var1;
   }

   public enum RemovableFeature {
      FIRE,
      BOSSBAR,
      SCOREBOARD,
      TITLE,
      TOTEM,
      HURT_TIME,
      DESTROY_PARTICLES,
      RAIN,
      CAMERA_CLIP,
      SHADOWS,
      SMOKE,
      VIGNETTE,
      HOLOGRAMS,
      GRASS,
      HEALTH,
      BAD_EFFECTS,
      GLOWING,
      UNDERWATER_BLUR,
      DYNAMIC_FOV,
      POWDER_SNOW;
   }
}
