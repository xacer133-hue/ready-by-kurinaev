package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.ARGB;

public final class OutlineQueue {
   private static final List<OutlineQueue.OutlineQueueEntry> outlineQueueEntryList = new ArrayList<>();
   private static final int TEXT_1 = 15728880;
   private static final float TEXT_2 = 255.0F;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 255.0F;

   public static void clear() {
      outlineQueueEntryList.clear();
   }

   public static void submitOutlines(SubmitNodeCollector var0) {
      if (!outlineQueueEntryList.isEmpty() && var0 != null) {
         PoseStack var1 = new PoseStack();

         for (OutlineQueue.OutlineQueueEntry var3 : outlineQueueEntryList) {
            var1.last().set(var3.matricesEntry);
            var0.submitCustomGeometry(
               var1,
               RenderTypes.outline(var3.type.getIdentifier()),
               (var1x, var2) -> {
                  PoseStack var3x = new PoseStack();
                  var3x.last().set(var1x);
                  var3.type
                     .getWingModel()
                     .renderWings(
                        var3.animator,
                        var3.tickDelta,
                        var3x,
                        var2,
                        TEXT_1,
                        OverlayTexture.NO_OVERLAY,
                        ARGB.red(var3.outlineColor) / TEXT_2,
                        ARGB.green(var3.outlineColor) / TEXT_3,
                        ARGB.blue(var3.outlineColor) / TEXT_4,
                        ARGB.alpha(var3.outlineColor) / TEXT_5
                     );
               }
            );
         }

         outlineQueueEntryList.clear();
      }
   }

   private OutlineQueue() {
   }

   public static void addEntry(Pose var0, WingType var1, WingAnimator var2, float var3, int var4) {
      if (var4 != 0) {
         outlineQueueEntryList.add(new OutlineQueue.OutlineQueueEntry(var0.copy(), var1, var2, var3, var4));
      }
   }

   private record OutlineQueueEntry(Pose matricesEntry, WingType type, WingAnimator animator, float tickDelta, int outlineColor) {
   }
}
