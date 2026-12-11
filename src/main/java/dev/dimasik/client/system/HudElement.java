package dev.dimasik.client.system;

public interface HudElement {
   default void render20() {
   }

   boolean mouseClicked(float var1, float var2, int var3);

   default void render() {
   }
}
