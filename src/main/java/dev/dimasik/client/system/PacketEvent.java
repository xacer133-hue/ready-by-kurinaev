package dev.dimasik.client.system;

import net.minecraft.network.protocol.Packet;

public record PacketEvent(Packet<?> packet) implements EventMarker {
}
