package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class AvatarCosmeticsRenderer {
   private static final Map<AvatarRenderState, UUID> map = new WeakHashMap<>();
   private static final Map<String, Integer> map2 = new HashMap<>();
   private static final Map<UUID, AvatarCosmeticsRenderer.AvatarEmotePlayback> map3 = new HashMap<>();
   private static AvatarCosmeticsRenderer.AvatarEmotePlayback avatarEmotePlayback;
   private static final float value3 = 1.0E-4F;
   private static final float value4 = 1.0E9F;
   private static final long TEXT_1 = 180L;
   private static final String HEAD = "head";
   private static final String TORSO = "torso";
   private static final String RIGHT_ARM = "right_arm";
   private static final float TEXT_2 = -5.0F;
   private static final String LEFT_ARM = "left_arm";
   private static final float TEXT_3 = 5.0F;
   private static final String RIGHT_LEG = "right_leg";
   private static final float TEXT_4 = -1.9F;
   private static final float TEXT_5 = 12.0F;
   private static final float TEXT_6 = 0.1F;
   private static final String LEFT_LEG = "left_leg";
   private static final float TEXT_7 = 1.9F;
   private static final float TEXT_8 = 12.0F;
   private static final float TEXT_9 = 0.1F;
   private static final String BODY = "body";
   private static final float TEXT_10 = 16.0F;
   private static final float TEXT_11 = 16.0F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 0.7F;
   private static final float TEXT_14 = -0.7F;
   private static final String LEFT_ARM2 = "left_arm";
   private static final String RIGHT_ARM2 = "right_arm";
   private static final float value5 = 1.0E-4F;
   private static final float TEXT_15 = 0.25F;
   private static final float TEXT_16 = -0.25F;
   private static final String LEFT_LEG2 = "left_leg";
   private static final String RIGHT_LEG2 = "right_leg";
   private static final float TEXT_17 = 0.375F;
   private static final String BODY2 = "body";
   private static final String TORSO2 = "torso";
   private static final float TEXT_18 = 0.375F;
   private static final float value6 = 1.0E-4F;
   private static final float value7 = (float) (Math.PI / 180.0);
   private static final String BODY3 = "body";
   private static final String TORSO3 = "torso";
   private static final String RIGHT_ARM3 = "right_arm";
   private static final String LEFT_ARM3 = "left_arm";
   private static final String RIGHT_LEG3 = "right_leg";
   private static final String LEFT_LEG3 = "left_leg";

   private static void renderBonePose(AvatarRenderState var0, String var1, float var2, PoseStack var3) {
      long var4 = System.nanoTime();
      AvatarCosmeticsRenderer.AvatarEmotePlayback var6 = getEmotePlayback(var0, var4);
      if (var6 != null) {
         AnimationModel.AnimationPose var7 = var6.animationModel.getPose(var1, var6.getEmoteProgress(var4));
         rotateAround(var7.bendDirection(), var7.bend() * var6.getFadeAlpha(var4), var2, var3);
      }
   }

   public static void renderLeg(AvatarRenderState var0, boolean var1, PoseStack var2) {
      renderBonePose(var0, var1 ? LEFT_LEG2 : RIGHT_LEG2, TEXT_17, var2);
   }

   private static void resetBender(HumanoidModel<?> var0) {
      ModelPartBender.clearPart(var0.body);
      ModelPartBender.clearPart(var0.rightArm);
      ModelPartBender.clearPart(var0.leftArm);
      ModelPartBender.clearPart(var0.rightLeg);
      ModelPartBender.clearPart(var0.leftLeg);
      ModelPartBender.clearBend(var0.head);
      ModelPartBender.clearBend(var0.rightArm);
      ModelPartBender.clearBend(var0.leftArm);
      if (var0 instanceof PlayerModel var1) {
         ModelPartBender.clearPart(var1.jacket);
         ModelPartBender.clearPart(var1.rightSleeve);
         ModelPartBender.clearPart(var1.leftSleeve);
         ModelPartBender.clearPart(var1.rightPants);
         ModelPartBender.clearPart(var1.leftPants);
      }
   }

   public static void renderEmote2(AvatarRenderState var0, PoseStack var1) {
      long var2 = System.nanoTime();
      AvatarCosmeticsRenderer.AvatarEmotePlayback var4 = getEmotePlayback(var0, var2);
      if (var4 != null) {
         AnimationModel var5 = var4.animationModel;
         float var6 = var4.getEmoteProgress(var2);
         float var7 = var4.getFadeAlpha(var2);
         AnimationModel.AnimationPose var8 = var5.getPose(BODY2, var6);
         AnimationModel.AnimationPose var9 = var5.getPose(TORSO2, var6);
         rotateAround(var8.bendDirection() + var9.bendDirection(), (var8.bend() + var9.bend()) * var7, TEXT_18, var1);
      }
   }

   private static void applyPose(ModelPart var0, AnimationModel.AnimationPose var1, float var2, float var3, float var4, float var5) {
      Vector3f var6 = var1.rotation();
      Vector3f var7 = var1.position();
      float var8 = value7;
      if (var1.hasRotation()) {
         var0.xRot = Mth.lerp(var2, var0.xRot, var6.x * var8);
         var0.yRot = Mth.lerp(var2, var0.yRot, var6.y * var8);
         var0.zRot = Mth.lerp(var2, var0.zRot, var6.z * var8);
      }

      if (var1.hasPosition()) {
         var0.x = Mth.lerp(var2, var0.x, var3 + var7.x);
         var0.y = Mth.lerp(var2, var0.y, var4 - var7.y);
         var0.z = Mth.lerp(var2, var0.z, var5 + var7.z);
      }
   }

   public static void startEmote() {
      if (avatarEmotePlayback != null && avatarEmotePlayback.fadeTimeline.time2 == 0L) {
         avatarEmotePlayback.fadeTimeline.start(System.nanoTime());
         PartySessionManager.getManager().resetSession();
      }
   }

   public static void cleanup(boolean var0) {
      long var1 = System.nanoTime();
      map3.entrySet().removeIf(var2 -> !PartySessionManager.getManager().hasEmote(var2.getKey(), var1) || var2.getValue().fadeTimeline.isFadeComplete(var1));
      if (avatarEmotePlayback != null) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.player != null && var3.level != null) {
            if (!var0
               && (
                  var3.player.input.getMoveVector().lengthSquared() > value3
                     || var3.player.input.keyPresses.jump()
                     || var3.player.input.keyPresses.shift()
                     || var3.player.isFallFlying()
                     || var3.player.isSwimming()
               )) {
               startEmote();
            }

            if (avatarEmotePlayback != null) {
               float var4 = (float)(var1 - avatarEmotePlayback.fadeTimeline.time) / value4;
               if (!avatarEmotePlayback.emote.loop() && var4 >= avatarEmotePlayback.animationModel.getValue()) {
                  startEmote();
               }

               if (avatarEmotePlayback != null && avatarEmotePlayback.fadeTimeline.isFadeComplete(var1)) {
                  clearPlayback();
               }
            }
         } else {
            clearPlayback();
         }
      }
   }

   public static AvatarCosmeticsRenderer.AvatarEmotePlayback getAvatarEmotePlayback() {
      return avatarEmotePlayback;
   }

   private AvatarCosmeticsRenderer() {
   }

   private static void rotateAround(float var0, float var1, float var2, PoseStack var3) {
      if (!(Math.abs(var1) < value6)) {
         float var4 = -var0;
         var3.translate(0.0F, var2, 0.0F);
         var3.mulPose(new Quaternionf().rotateAxis(var1, (float)Math.cos(var4), 0.0F, (float)Math.sin(var4)));
         var3.translate(0.0F, -var2, 0.0F);
      }
   }

   private static AvatarCosmeticsRenderer.AvatarEmotePlayback getEmotePlayback(AvatarRenderState var0, long var1) {
      UUID var3 = map.get(var0);
      Minecraft var4 = Minecraft.getInstance();
      if (var3 != null && var4.player != null && PartySessionManager.getManager().evaluate()) {
         AvatarCosmeticsRenderer.AvatarEmotePlayback var5 = var3.equals(var4.player.getUUID())
            ? avatarEmotePlayback
            : (PartySessionManager.getManager().hasEmote(var3, var1) ? map3.get(var3) : null);
         if (var5 == null) {
            return null;
         }

         var5.updateEmote(var1);
         return var5.fadeTimeline.isFadeComplete(var1) ? null : var5;
      } else {
         return null;
      }
   }

   public static void renderEmote(AvatarRenderState var0, PoseStack var1) {
      long var2 = System.nanoTime();
      AvatarCosmeticsRenderer.AvatarEmotePlayback var4 = getEmotePlayback(var0, var2);
      if (var4 != null) {
         AnimationModel var5 = var4.animationModel;
         float var6 = var4.getEmoteProgress(var2);
         float var7 = var4.getFadeAlpha(var2);
         AnimationModel.AnimationPose var8 = var5.getPose(BODY, var6);
         Vector3f var9 = var8.position();
         Vector3f var10 = var8.rotation();
         float var11 = var8.hasPosition() ? -var9.x * var7 / TEXT_10 : 0.0F;
         float var12 = var8.hasPosition() ? var9.y * var7 / TEXT_11 : 0.0F;
         float var13 = var8.hasPosition() ? var9.z * var7 / TEXT_12 : 0.0F;
         float var14 = var8.hasRotation() ? -var10.x * var7 : 0.0F;
         float var15 = var8.hasRotation() ? -var10.y * var7 : 0.0F;
         float var16 = var8.hasRotation() ? var10.z * var7 : 0.0F;
         var1.translate(var11, var12 + TEXT_13, var13);
         var1.mulPose(Axis.ZP.rotationDegrees(var16));
         var1.mulPose(Axis.YP.rotationDegrees(var15));
         var1.mulPose(Axis.XP.rotationDegrees(var14));
         var1.translate(0.0F, TEXT_14, 0.0F);
      }
   }

   public static void clearPlayback() {
      avatarEmotePlayback = null;
      PartySessionManager.getManager().clearEmote();
   }

   public static void updateEmote(UUID var0, EmoteData var1, Emote var2, long var3, long var5) {
      if (var1.state() != EmoteData.EmoteCommand.CLEAR
         && (var1.state() != EmoteData.EmoteCommand.STOP || var1.stopAgeMillis() + var5 < TEXT_1)) {
         long var7 = var1.elapsedMillis() + var5;
         AvatarCosmeticsRenderer.AvatarEmotePlayback var9 = map3.get(var0);
         if (var9 == null || !var9.uUID.equals(var1.getId()) || var9.emote != var2 || !var9.text.equals(var1.variant())) {
            var9 = new AvatarCosmeticsRenderer.AvatarEmotePlayback(var1.getId(), var2, var1.variant(), var3, var7);
            map3.put(var0, var9);
         }

         var9.fadeTimeline.update(var3, var7, var1.state() == EmoteData.EmoteCommand.STOP, var1.stopAgeMillis() + var5);
         var9.updateEmote(var3);
      } else {
         map3.remove(var0);
      }
   }

   public static void playEmote(Emote var0) {
      PartySessionManager.getManager().updateConnection();
      int var1 = map2.getOrDefault(var0.getId(), 0);
      String var2 = var0.animations().get(var1 % var0.animations().size());
      map2.put(var0.getId(), (var1 + 1) % var0.animations().size());
      avatarEmotePlayback = new AvatarCosmeticsRenderer.AvatarEmotePlayback(UUID.randomUUID(), var0, var2, System.nanoTime(), 0L);
      avatarEmotePlayback.fadeTimeline.time = System.nanoTime();
      PartySessionManager.getManager().resetSession();
   }

   public static void register(AvatarRenderState var0, UUID var1) {
      map.put(var0, var1);
   }

   private static void applyAnimation(HumanoidModel<?> var0, AnimationModel var1, float var2, float var3) {
      Object var4 = ModelPartBender.getBendState(var0.root());
      AnimationModel.AnimationPose var5 = var1.getPose(BODY3, var2);
      AnimationModel.AnimationPose var6 = var1.getPose(TORSO3, var2);
      AnimationModel.AnimationPose var7 = var1.getPose(RIGHT_ARM3, var2);
      AnimationModel.AnimationPose var8 = var1.getPose(LEFT_ARM3, var2);
      AnimationModel.AnimationPose var9 = var1.getPose(RIGHT_LEG3, var2);
      AnimationModel.AnimationPose var10 = var1.getPose(LEFT_LEG3, var2);
      float var11 = var6.bendDirection() + var5.bendDirection();
      float var12 = (var6.bend() + var5.bend()) * var3;
      ModelPartBender.applyBend(var0.body, var4, true, var11, var12);
      ModelPartBender.applyBend(var0.rightArm, var4, false, var7.bendDirection(), var7.bend() * var3);
      ModelPartBender.applyBend(var0.leftArm, var4, false, var8.bendDirection(), var8.bend() * var3);
      ModelPartBender.applyBend(var0.rightLeg, var4, false, var9.bendDirection(), var9.bend() * var3);
      ModelPartBender.applyBend(var0.leftLeg, var4, false, var10.bendDirection(), var10.bend() * var3);
      ModelPartBender.setBend(var0.head, var4, var11, var12);
      ModelPartBender.setBend(var0.rightArm, var4, var11, var12);
      ModelPartBender.setBend(var0.leftArm, var4, var11, var12);
      if (var0 instanceof PlayerModel var13) {
         ModelPartBender.applyBend(var13.jacket, var4, true, var11, var12);
         ModelPartBender.applyBend(var13.rightSleeve, var4, false, var7.bendDirection(), var7.bend() * var3);
         ModelPartBender.applyBend(var13.leftSleeve, var4, false, var8.bendDirection(), var8.bend() * var3);
         ModelPartBender.applyBend(var13.rightPants, var4, false, var9.bendDirection(), var9.bend() * var3);
         ModelPartBender.applyBend(var13.leftPants, var4, false, var10.bendDirection(), var10.bend() * var3);
      }
   }

   public static void clearEmotes() {
      avatarEmotePlayback = null;
      map3.clear();
      map.clear();
   }

   public static void renderEmote(AvatarRenderState var0, HumanoidArm var1, PoseStack var2) {
      long var3 = System.nanoTime();
      AvatarCosmeticsRenderer.AvatarEmotePlayback var5 = getEmotePlayback(var0, var3);
      if (var5 != null) {
         AnimationModel var6 = var5.animationModel;
         float var7 = var5.getEmoteProgress(var3);
         float var8 = var5.getFadeAlpha(var3);
         AnimationModel.AnimationPose var9 = var6.getPose(var1 == HumanoidArm.LEFT ? LEFT_ARM2 : RIGHT_ARM2, var7);
         float var10 = var9.bend() * var8;
         if (!(Math.abs(var10) < value5)) {
            float var11 = -var9.bendDirection();
            var2.translate(0.0F, TEXT_15, 0.0F);
            var2.mulPose(new Quaternionf().rotateAxis(var10, (float)Math.cos(var11), 0.0F, (float)Math.sin(var11)));
            var2.translate(0.0F, TEXT_16, 0.0F);
         }
      }
   }

   public static boolean hasPlayback() {
      return avatarEmotePlayback != null;
   }

   public static void renderEmote(HumanoidModel<?> var0, AvatarRenderState var1) {
      resetBender(var0);
      long var2 = System.nanoTime();
      AvatarCosmeticsRenderer.AvatarEmotePlayback var4 = getEmotePlayback(var1, var2);
      if (var4 != null) {
         AnimationModel var5 = var4.animationModel;
         float var6 = var4.getEmoteProgress(var2);
         float var7 = var4.getFadeAlpha(var2);
         applyPose(var0.head, var5.getPose(HEAD, var6), var7, 0.0F, 0.0F, 0.0F);
         applyPose(var0.body, var5.getPose(TORSO, var6), var7, 0.0F, 0.0F, 0.0F);
         applyPose(var0.rightArm, var5.getPose(RIGHT_ARM, var6), var7, TEXT_2, 2.0F, 0.0F);
         applyPose(var0.leftArm, var5.getPose(LEFT_ARM, var6), var7, TEXT_3, 2.0F, 0.0F);
         applyPose(var0.rightLeg, var5.getPose(RIGHT_LEG, var6), var7, TEXT_4, TEXT_5, TEXT_6);
         applyPose(var0.leftLeg, var5.getPose(LEFT_LEG, var6), var7, TEXT_7, TEXT_8, TEXT_9);
         applyAnimation(var0, var5, var6, var7);
      }
   }

   static final class AvatarEmotePlayback {
      public final UUID uUID;
      public final Emote emote;
      public final String text;
      public final AnimationModel animationModel;
      public final FadeTimeline fadeTimeline;
      public static final float value = 1.0E9F;
      public static final float value2 = 1.0E9F;

      public void updateEmote(long var1) {
         if (!this.emote.loop() && this != AvatarCosmeticsRenderer.avatarEmotePlayback) {
            long var3 = this.fadeTimeline.time + (long)(this.animationModel.getValue() * value);
            if (var1 >= var3 && (this.fadeTimeline.time2 == 0L || this.fadeTimeline.time2 > var3)) {
               this.fadeTimeline.time2 = var3;
            }
         }
      }

      public float getFadeAlpha(long var1) {
         return this.fadeTimeline.getFadeProgress(var1);
      }

      public float getEmoteProgress(long var1) {
         return this.animationModel.wrapTime((float)(var1 - this.fadeTimeline.time) / value2, this.emote.loop());
      }

      public AvatarEmotePlayback(UUID var1, Emote var2, String var3, long var4, long var6) {
         this.uUID = var1;
         this.emote = var2;
         this.text = var3;
         this.animationModel = AnimationModel.load(var2, var3);
         this.fadeTimeline = new FadeTimeline(var4, var6);
      }
   }
}
