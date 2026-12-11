package dev.dimasik.client.system;

import net.minecraft.core.BlockPos;

public record CrystalPlacement(BlockPos pos, boolean crystal, long createdAt) {
}
