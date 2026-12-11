package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.module.render.Hud;
import java.util.Arrays;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public final class InventoryHud extends HudElementBase {
   private final Matrix4f matrix = new Matrix4f();
   private final CategoryAnimation[] animations = new CategoryAnimation[27];
   private final CategoryAnimation[] animations2 = new CategoryAnimation[27];
   private final int[] counts = new int[27];
   private final BatchedItemAtlas.BatchedItemEntry[] batchedItemEntrys = new BatchedItemAtlas.BatchedItemEntry[27];
   private final EventListener<Render2DEvent> eventListener = this::render;
   private static final String INVENTORY = "Inventory";
   private static final float TEXT_1 = 28.0F;
   private static final float TEXT_2 = 190.0F;
   private static final float TEXT_3 = 290.0F;
   private static final float TEXT_4 = 104.0F;
   private static final float TEXT_5 = 12.0F;
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 290.0F;
   private static final float TEXT_8 = 104.0F;
   private static final float TEXT_9 = 7.0F;
   private static final float TEXT_10 = 28.0F;
   private static final float TEXT_11 = 3.0F;
   private static final float TEXT_12 = 14.0F;
   private static final float TEXT_13 = 0.01F;
   private static final float TEXT_14 = 1.25F;
   private static final float TEXT_15 = 0.72F;
   private static final float TEXT_16 = 0.28F;
   private static final float TEXT_17 = 0.1F;
   private static final float TEXT_18 = 16.0F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final String INVENTORY2 = "Инвентарь";

   private void render(Render2DEvent var1) {
      if (!this.shouldRender()) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else if (mc.gui.hud.isHidden() && !(mc.gui.screen() instanceof ChatScreen)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         float var2 = Math.round(this.getValue());
         float var3 = Math.round(this.getLayoutY());
         float var4 = TEXT_7;
         float var5 = TEXT_8;
         float var6 = TEXT_9;
         float var7 = TEXT_10;
         float var8 = TEXT_11;
         RenderContext.setMatrix(this.matrix.identity());
         this.drawBackground();
         Render2D.renderBatch(Fonts.getMediumFontPacket());

         try {
            Render2D.drawRect(var2, var3, var4, var5, TEXT_12);
            Inventory var9 = mc.player.getInventory();

            for (int var10 = 0; var10 < this.animations.length; var10++) {
               int var11 = var10 % 9;
               int var12 = var10 / 9;
               float var13 = var2 + var6 + var11 * (var7 + var8);
               float var14 = var3 + var6 + var12 * (var7 + var8);
               ItemStack var15 = var9.getItem(9 + var10);
               boolean var16 = var15 != null && !var15.isEmpty();
               this.animations[var10].setTargetValue(var16 ? 1.0F : 0.0F);
               float var17 = Math.clamp(this.animations[var10].getValue(), 0.0F, 1.0F);
               int var18 = var16 ? var15.getCount() : 0;
               if (this.counts[var10] != var18) {
                  this.counts[var10] = var18;
                  this.animations2[var10].snapTo(1.0F);
               }

               this.animations2[var10].setTargetValue(0.0F);
               float var19 = Math.clamp(this.animations2[var10].getValue(), 0.0F, 1.0F);
               if (var16 && !(var17 <= TEXT_13)) {
                  float var20 = TEXT_14 * (TEXT_15 + var17 * TEXT_16 + var19 * TEXT_17);
                  float var21 = TEXT_18 * var20;
                  Render2D.drawItem(
                     var13 + (var7 - var21) * TEXT_19, var14 + (var7 - var21) * TEXT_20, var21, var21, var15, false, this.batchedItemEntrys[var10]
                  );
               }
            }
         } finally {
            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
            this.endBatch();
         }

         this.setValue3(var4);
         this.setValue4(var5);
      }
   }

   public InventoryHud() {
      super(INVENTORY, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
      Arrays.fill(this.counts, -1);

      for (int var1 = 0; var1 < this.animations.length; var1++) {
         this.animations[var1] = new CategoryAnimation(0.0F, TEXT_5, EasingCurves.doubleTransform6);
         this.animations2[var1] = new CategoryAnimation(0.0F, TEXT_6, EasingCurves.doubleTransform6);
         this.batchedItemEntrys[var1] = new BatchedItemAtlas.BatchedItemEntry();
      }
   }

   private boolean shouldRender() {
      try {
         if (mc.player != null && mc.level != null) {
            ClientManagerRegistry var1 = DimasikClient.getDimasikClient().getClientManagerRegistry();
            if (var1 != null && var1.getHudEditor().getEnabled()) {
               Hud var2 = var1.getManager().getHud();
               return var2 != null && var2.isEnabled() && var2.getElementy().isOptionEnabled(INVENTORY2);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } catch (Throwable var3) {
         return false;
      }
   }
}
