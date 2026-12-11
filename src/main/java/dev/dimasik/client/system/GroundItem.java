package dev.dimasik.client.system;

import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

public record GroundItem(Item item, Vec3 position, String world, int anarchy, long expiresAt) {
}
