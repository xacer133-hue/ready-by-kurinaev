package dev.dimasik.client.module.render;

import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class ShulkerView extends Module {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(ShulkerView.SHULKER_3X9);
   private static final Vector4f color = new Vector4f(0.0F, 0.0F, ShulkerView.TEXT_30, ShulkerView.TEXT_31);
   private static final int TEXT_110 = 175;
   private static final int TEXT_210 = 70;
   private static final int TEXT_32 = 27;
   private static ShulkerView shulkerView;
   private final EventListener<Render2DEvent> eventListener = this::renderItems;
   private static final String SHULKERVIEW = "ShulkerView";
   private static final String POKAZYVAET_SODERZHIMOE_SHALKEROV = "Показывает содержимое шалкеров в инвентаре и на земле";
   private static final float TEXT_42 = 8.0F;
   private static final float TEXT_5 = 16.0F;
   private static final float TEXT_6 = 175.0F;
   private static final float TEXT_7 = 8.0F;
   private static final float TEXT_8 = 175.0F;
   private static final float TEXT_9 = 70.0F;
   private static final float TEXT_10 = 0.5F;
   private static final double TEXT_11 = 64.0;
   private static final double TEXT_12 = 0.5;
   private static final float TEXT_13 = 175.0F;
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 70.0F;
   private static final float TEXT_16 = 175.0F;
   private static final float TEXT_17 = 70.0F;
   private static final float TEXT_18 = 10.0F;
   private static final float TEXT_19 = 18.0F;
   private static final float TEXT_20 = 10.0F;
   private static final float TEXT_21 = 18.0F;
   private static final float TEXT_22 = 0.75F;
   private static final float TEXT_23 = 10.0F;
   private static final float TEXT_24 = 18.0F;
   private static final float TEXT_25 = 10.0F;
   private static final float TEXT_26 = 18.0F;
   private static final float TEXT_27 = 0.75F;
   private static final float TEXT_28 = 0.75F;
   private static final double TEXT_29 = 255.0;
   private static final String SHULKER_3X9 = "shulker/3x9";
   private static final float TEXT_30 = 0.68359375F;
   private static final float TEXT_31 = 0.2734375F;

   public ShulkerView() {
      super(SHULKERVIEW, POKAZYVAET_SODERZHIMOE_SHALKEROV, Category.RENDER);
      shulkerView = this;
   }

   private void renderItems(Render2DEvent var1) {
      if (var1.getGraphics() != null && mc.level != null && mc.player != null && mc.gui.screen() == null) {
         float var2 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var3 = TEXT_10 * mc.getWindow().getGuiScale();

         for (ItemEntity var5 : mc.level.getEntitiesOfClass(ItemEntity.class, mc.player.getBoundingBox().inflate(TEXT_11), var0 -> true)) {
            ItemStack var6 = var5.getItem();
            if (isShulkerBox(var6)) {
               ItemContainerContents var7 = (ItemContainerContents)var6.get(DataComponents.CONTAINER);
               if (var7 != null) {
                  List var8 = var7.allItemsCopyStream().toList();
                  if (!var8.isEmpty()) {
                     Vec3 var9 = new Vec3(var5.xo, var5.yo, var5.zo).lerp(var5.position(), var2).add(0.0, TEXT_12, 0.0);
                     Vector2f var10 = WorldToScreen.toScreen(var9);
                     if (var10 != null) {
                        float var11 = var10.x - TEXT_13 * var3 * TEXT_14;
                        float var12 = var10.y - TEXT_15 * var3;
                        this.renderItems(var1.getGraphics(), var6, var8, var11, var12, var3, false);
                     }
                  }
               }
            }
         }
      }
   }

   private ItemStack getStack(Slot var1) {
      if (var1 != null && var1.hasItem()) {
         return var1.getItem();
      }

      if (mc.player == null) {
         return ItemStack.EMPTY;
      }

      ItemStack var2 = mc.player.containerMenu.getCarried();
      return var2.isEmpty() ? ItemStack.EMPTY : var2;
   }

   private static int getItemColor(ItemStack var0) {
      if (var0.getItem() instanceof BlockItem var1) {
         int var3 = var1.getBlock().defaultMapColor().col;
         return ColorHelper.packArgb(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, TEXT_29);
      } else {
         return ColorHelper.packRgb(152, 106, 155);
      }
   }

   private static boolean isShulkerBox(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock;
   }

   private void renderTooltip(GuiGraphicsExtractor var1, Slot var2, int var3, int var4) {
      ItemStack var5 = this.getStack(var2);
      if (isShulkerBox(var5)) {
         ItemContainerContents var6 = (ItemContainerContents)var5.get(DataComponents.CONTAINER);
         if (var6 != null) {
            float var7 = var3 + TEXT_42;
            float var8 = var4 - 70 - TEXT_5;
            float var9 = mc.getWindow().getGuiScaledWidth();
            float var10 = mc.getWindow().getGuiScaledHeight();
            if (var7 + TEXT_6 > var9) {
               var7 = var3 - 175 - TEXT_7;
            }

            var7 = Math.clamp(var7, 0.0F, Math.max(0.0F, var9 - TEXT_8));
            var8 = Math.clamp(var8, 0.0F, Math.max(0.0F, var10 - TEXT_9));
            this.renderShulker(var1, var5, var6.allItemsCopyStream().toList(), var7, var8);
         }
      }
   }

   private void renderShulker(GuiGraphicsExtractor var1, ItemStack var2, List<ItemStack> var3, float var4, float var5) {
      var1.nextStratum();
      var1.pose().pushMatrix();
      var1.pose().translate(var4, var5);
      var1.blit(RenderPipelines.GUI_TEXTURED, identifier, 0, 0, 0.0F, 0.0F, 175, 70, 256, 256, getItemColor(var2));

      for (int var6 = 0; var6 < Math.min(var3.size(), 27); var6++) {
         ItemStack var7 = (ItemStack)var3.get(var6);
         if (var7 != null && !var7.isEmpty()) {
            float var8 = TEXT_23 + var6 % 9 * TEXT_24;
            float var9 = TEXT_25 + var6 / 9 * TEXT_26;
            var1.pose().pushMatrix();
            var1.pose().translate(var8, var9);
            var1.pose().scale(TEXT_27, TEXT_28);
            var1.item(var7, 0, 0);
            var1.itemDecorations(mc.font, var7, 0, 0);
            var1.pose().popMatrix();
         }
      }

      var1.pose().popMatrix();
   }

   public static void render(GuiGraphicsExtractor var0, Slot var1, int var2, int var3) {
      if (shulkerView != null && shulkerView.isEnabled()) {
         shulkerView.renderTooltip(var0, var1, var2, var3);
      }
   }

   private void renderItems(GuiGraphicsExtractor var1, ItemStack var2, List<ItemStack> var3, float var4, float var5, float var6, boolean var7) {
      RenderContext.setMatrix(new Matrix4f());
      RenderContext.drawRoundedTexture(var4, var5, TEXT_16 * var6, TEXT_17 * var6, 0.0F, color, getItemColor(var2), identifier, FilterMode.NEAREST);

      for (int var8 = 0; var8 < Math.min(var3.size(), 27); var8++) {
         ItemStack var9 = (ItemStack)var3.get(var8);
         if (var9 != null && !var9.isEmpty()) {
            float var10 = var4 + (TEXT_18 + var8 % 9 * TEXT_19) * var6;
            float var11 = var5 + (TEXT_20 + var8 / 9 * TEXT_21) * var6;
            RenderContext.renderItem(var1, var9, var10, var11, TEXT_22 * var6, var7);
         }
      }
   }
}
