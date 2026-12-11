package dev.dimasik.client.system;

import net.minecraft.resources.Identifier;

public record CosmeticEntry(String key, String displayName, Identifier texture, BedrockModel model) {
}
