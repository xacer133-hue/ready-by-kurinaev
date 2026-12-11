package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public record ViewModelEvent(PoseStack matrices, ItemStack stack, InteractionHand hand) implements EventMarker {
}
