package dev.dimasik.client.system;

public abstract class CancellableEvent implements EventMarker, Cancellable {
   private boolean enabled;

   @Override
   public boolean getEnabled() {
      return this.enabled;
   }

   @Override
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
