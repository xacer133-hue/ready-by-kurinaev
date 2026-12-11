package dev.dimasik.client.system;

import lombok.Generated;

public final class GameEvents {
   @Generated
   private GameEvents() {
   }

   public static final class BetterMinecraftToggleEvent implements EventMarker {
      public boolean enabled;

      @Generated
      public void setEnabled(boolean var1) {
         this.enabled = var1;
      }

      @Generated
      public boolean getEnabled() {
         return this.enabled;
      }
   }

   public static final class BooleanQueryEvent implements EventMarker {
      public boolean enabled2;

      @Generated
      public boolean getEnabled2() {
         return this.enabled2;
      }

      @Generated
      public void setEnabled2(boolean var1) {
         this.enabled2 = var1;
      }
   }

   public static final class PerspectiveAnimationEvent implements EventMarker {
      public final float value;
      public boolean enabled3;
      public long time;
      public float value2;

      @Generated
      public void setTime(long var1) {
         this.time = var1;
      }

      @Generated
      public boolean getEnabled3() {
         return this.enabled3;
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public void setValue2(float var1) {
         this.value2 = var1;
      }

      @Generated
      public float getValue2() {
         return this.value2;
      }

      @Generated
      public void setEnabled3(boolean var1) {
         this.enabled3 = var1;
      }

      @Generated
      public float getValue() {
         return this.value;
      }

      @Generated
      public PerspectiveAnimationEvent(float var1) {
         this.value = var1;
      }
   }

   public static final class StageVisibilityEvent implements EventMarker {
      public final boolean enabled4;
      public boolean enabled5;
      public float value3 = 1.0F;

      @Generated
      public boolean getEnabled5() {
         return this.enabled5;
      }

      @Generated
      public boolean getEnabled4() {
         return this.enabled4;
      }

      @Generated
      public void setEnabled5(boolean var1) {
         this.enabled5 = var1;
      }

      @Generated
      public float getValue3() {
         return this.value3;
      }

      @Generated
      public void setValue3(float var1) {
         this.value3 = var1;
      }

      @Generated
      public StageVisibilityEvent(boolean var1) {
         this.enabled4 = var1;
      }
   }

   public static final class BetterMinecraftStageUpdate implements EventMarker {
      public final GameEventPhase gameEventPhase;
      public boolean enabled6;
      public float value4 = 1.0F;

      @Generated
      public float getValue4() {
         return this.value4;
      }

      @Generated
      public GameEventPhase getGameEventPhase() {
         return this.gameEventPhase;
      }

      @Generated
      public BetterMinecraftStageUpdate(GameEventPhase var1) {
         this.gameEventPhase = var1;
      }

      @Generated
      public void setEnabled6(boolean var1) {
         this.enabled6 = var1;
      }

      @Generated
      public void setValue4(float var1) {
         this.value4 = var1;
      }

      @Generated
      public boolean getEnabled6() {
         return this.enabled6;
      }
   }
}
