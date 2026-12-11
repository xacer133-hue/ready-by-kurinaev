package dev.dimasik.client.system;

public interface EventListener<T extends EventMarker> {
   void onAimTarget(T var1);

   default int getDefaultPitch() {
      return 0;
   }
}
