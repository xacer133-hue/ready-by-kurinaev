package dev.dimasik.client.system;

import lombok.Generated;
import net.minecraft.network.chat.Component;

public abstract class Notification {
   protected final Component label;
   protected final long time;
   protected final Stopwatch stopwatch = new Stopwatch();
   protected final CategoryAnimation animation;
   protected final CategoryAnimation animation2;
   protected boolean enabled;
   protected boolean enabled2;
   protected NotificationType notificationType;
   private static final long TEXT_1 = 1500L;
   private static final float TEXT_2 = 10.0F;
   private static final float TEXT_3 = 7.0F;

   @Generated
   public Component getLabel() {
      return this.label;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }

   @Generated
   public Stopwatch getStopwatch() {
      return this.stopwatch;
   }

   public abstract float getText12();

   public void setEnabled() {
      this.enabled = true;
   }

   protected void startAnimation(float var1) {
      if (!this.enabled2) {
         this.animation.snapTo(var1);
         this.enabled2 = true;
      }
   }

   public Notification(Component var1) {
      this(var1, TEXT_1);
   }

   public abstract void updateAnimation(float var1, float var2, float var3);

   @Generated
   public NotificationType getNotificationType() {
      return this.notificationType;
   }

   @Generated
   public CategoryAnimation getAnimation2() {
      return this.animation2;
   }

   public boolean isActive() {
      return this.enabled || this.stopwatch.hasElapsed(this.time);
   }

   @Generated
   public boolean getEnabled2() {
      return this.enabled2;
   }

   public abstract float getWidth();

   @Generated
   public long getTime() {
      return this.time;
   }

   public void update(float var1, float var2) {
      this.updateAnimation(var1, var2, 0.0F);
   }

   @Generated
   public void setNotificationType(NotificationType var1) {
      this.notificationType = var1;
   }

   public Notification(Component var1, long var2) {
      this.animation = new CategoryAnimation(0.0F, TEXT_2);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_3);
      this.enabled = false;
      this.enabled2 = false;
      this.notificationType = NotificationType.OTHER;
      this.label = var1;
      this.time = Math.max(1L, var2);
   }

   @Generated
   public boolean getEnabled() {
      return this.enabled;
   }
}
