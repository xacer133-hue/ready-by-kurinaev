package dev.dimasik.client.system;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import org.joml.Vector2f;

public class ClientTickTracker extends ClientListener {
   private final Queue<String> queue = new ConcurrentLinkedQueue<>();
   private int count = 0;
   private final Vector2f offset = new Vector2f();
   private final EventListener<PlayerTickEvent> eventListener = this::tick;
   private final EventListener<PacketReceiveEvent> eventListener2 = this::handlePacket;

   public void tick(PlayerTickEvent var1) {
      VoiceAudioCapture.hasAudio();
      this.offset.y = this.offset.x;
      this.offset.x = mc.player.getXRot();
      this.count++;

      String var2;
      while ((var2 = this.queue.poll()) != null) {
         ChatUtil.sendChatMessage(var2);
      }
   }

   public void handlePacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ServerboundSetCarriedItemPacket var2) {
         InventorySlots.setTargetSlot(var2.getSlot());
      }
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public Vector2f getOffset() {
      return this.offset;
   }

   @Generated
   public Queue<String> getQueue() {
      return this.queue;
   }
}
