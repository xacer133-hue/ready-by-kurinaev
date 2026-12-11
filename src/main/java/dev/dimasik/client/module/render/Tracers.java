package dev.dimasik.client.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.misc.LootTracker;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.TrapRegistry;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class Tracers extends Module {
   private final ColorSetting color;
   private final ColorSetting colorFriends;
   private final CheckboxSetting rabotatLyudey;
   private final CheckboxSetting rabotatDonItems;
   private final EventListener<WorldRenderEvent> eventListener;
   private static final String TRACERS = "Tracers";
   private static final String RISUET_LINII_K = "Рисует линии к энтити";
   private static final String COLOR = "Цвет";
   private static final String COLOR_FRIENDS = "Цвет Друзей";
   private static final String RABOTAT_LYUDEY = "Работать на людей";
   private static final String RABOTAT_DON_ITEMS = "Работать на дон предметы";
   private static final double TEXT_12 = 150.0;
   private static final int TEXT_22 = -16777216;
   private static final long TEXT_32 = 255L;
   private static final long TEXT_42 = 255L;
   private static final long TEXT_5 = 255L;

   private int getTextWidth(Component var1, int var2) {
      long[] var3 = new long[4];
      var1.visit((var1x, var2x) -> {
         TextColor var3x = var1x.getColor();
         if (var3x != null && !var2x.isEmpty()) {
            int var4x = var3x.getValue();
            int var5x = var2x.codePointCount(0, var2x.length());
            var3[0] += (var4x >> 16 & TEXT_32) * var5x;
            var3[1] += (var4x >> 8 & TEXT_42) * var5x;
            var3[2] += (var4x & TEXT_5) * var5x;
            var3[3] += var5x;
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (var3[3] == 0L) {
         return var2;
      }

      int var4 = (int)(var3[0] / var3[3]);
      int var5 = (int)(var3[1] / var3[3]);
      int var6 = (int)(var3[2] / var3[3]);
      return TEXT_22 | var4 << 16 | var5 << 8 | var6;
   }

   public Tracers() {
      super(TRACERS, RISUET_LINII_K, Category.RENDER);
      this.color = new ColorSetting(COLOR, false, -1);
      this.colorFriends = new ColorSetting(COLOR_FRIENDS, false, -1);
      this.rabotatLyudey = new CheckboxSetting(RABOTAT_LYUDEY, true);
      this.rabotatDonItems = new CheckboxSetting(RABOTAT_DON_ITEMS, false);
      this.eventListener = this::render;
      this.addSettings(this.color, this.colorFriends, this.rabotatLyudey, this.rabotatDonItems);
   }

   private void renderLootLines(PoseStack var1, VertexConsumer var2, Vec3 var3, Vec3 var4, float var5) {
      for (Entity var7 : mc.level.entitiesForRendering()) {
         if (var7 instanceof ItemEntity var8 && var8.isAlive() && !var8.isRemoved()) {
            ItemStack var9 = var8.getItem();
            if (LootTracker.isLootItem(var9)) {
               Vec3 var10 = new Vec3(Mth.lerp(var5, var8.xo, var8.getX()), Mth.lerp(var5, var8.yo, var8.getY()), Mth.lerp(var5, var8.zo, var8.getZ()))
                  .subtract(var4);
               int var11 = this.getTextWidth(var8.getCustomName() != null ? var8.getCustomName() : var9.getHoverName(), this.color.getValue());
               BoxRenderer.addLine(
                  var1.last(), var2, (float)var3.x, (float)var3.y, (float)var3.z, (float)var10.x, (float)var10.y, (float)var10.z, var11
               );
            }
         }
      }
   }

   private void render(WorldRenderEvent var1) {
      if (mc.level != null && mc.player != null) {
         PoseStack var2 = var1.getPoseStack();
         VertexConsumer var3 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
         Vec3 var4 = var1.getPosition();
         float var5 = var1.getValue();
         Camera var6 = mc.gameRenderer.mainCamera();
         Vec3 var7 = new Vec3(0.0, 0.0, TEXT_12).xRot((float)(-Math.toRadians(var6.xRot()))).yRot((float)(-Math.toRadians(var6.yRot())));
         if (this.rabotatLyudey.getValue()) {
            for (AbstractClientPlayer var9 : mc.level.players()) {
               if (var9 != mc.player && var9.isAlive() && !var9.isRemoved()) {
                  double var10 = Mth.lerp(var5, var9.xo, var9.getX());
                  double var12 = Mth.lerp(var5, var9.yo, var9.getY());
                  double var14 = Mth.lerp(var5, var9.zo, var9.getZ());
                  Vec3 var16 = new Vec3(var10, var12, var14).subtract(var4);
                  int var17 = this.color.getValue();
                  if (DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var9.getGameProfile().name())) {
                     var17 = this.colorFriends.getValue();
                  }

                  BoxRenderer.addLine(
                     var2.last(), var3, (float)var7.x, (float)var7.y, (float)var7.z, (float)var16.x, (float)var16.y, (float)var16.z, var17
                  );
               }
            }
         }

         if (this.rabotatDonItems.getValue() && TrapRegistry.getInstance().isReallyWorld()) {
            this.renderLootLines(var2, var3, var7, var4, var5);
         }
      }
   }
}
