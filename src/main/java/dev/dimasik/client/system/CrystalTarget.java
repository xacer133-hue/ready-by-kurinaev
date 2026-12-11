package dev.dimasik.client.system;

import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public record CrystalTarget(EndCrystal crystal, float enemyDamage, float selfDamage) {
}
