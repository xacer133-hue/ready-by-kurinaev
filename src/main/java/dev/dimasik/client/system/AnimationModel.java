package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

public final class AnimationModel {
   private final Map<String, AnimationModel.BoneAnimationTracks> map;
   private final float value;
   private final float value2;
   private final float value3;
   private final boolean enabled;
   private static final float TEXT_1 = 0.05F;
   private static final String DIMASIK = "dimasik";
   private static final String ANIMATIONS = "animations";
   private static final String BENDS = "_bends";
   private static final String OVERRIDES = "_overrides";
   private static final String ANIMATION_LENGTH = "animation_length";
   private static final String ANIMATION_LENGTH2 = "animation_length";
   private static final String LOOP_START = "loop_start";
   private static final String LOOP_START2 = "loop_start";
   private static final String LOOP_END = "loop_end";
   private static final String LOOP_END2 = "loop_end";
   private static final String LOOP_END3 = "loop_end";
   private static final String LOOP_END4 = "loop_end";
   private static final String EASING_BEFORE = "easing_before";
   private static final String EASING_BEFORE2 = "easing_before";
   private static final String EASING_BEFORE3 = "easing_before";
   private static final String EASING_BEFORE4 = "easing_before";
   private static final String BONES = "bones";
   private static final String BONES2 = "bones";
   private static final String BONES3 = "bones";
   private static final String ROTATION = "rotation";
   private static final String ROTATION2 = "rotation";
   private static final String ROTATION3 = "rotation";
   private static final String POSITION = "position";
   private static final String POSITION2 = "position";
   private static final String POSITION3 = "position";
   private static final String BEND_DIRECTION = "bend_direction";
   private static final String BENDDIRECTION = "bendDirection";
   private static final String BEND = "bend";
   private static final float TEXT_2 = 0.05F;
   private static final float TEXT_3 = 0.05F;
   private static final String DIMASIK2 = "dimasik";
   private static final String ANIMATIONS2 = "animations";
   private static final float value4 = 1.0E-4F;
   private static final String LINEAR = "linear";
   private static final String VECTOR = "vector";
   private static final String EASING = "easing";
   private static final String EASING2 = "easing";
   private static final String LINEAR2 = "linear";
   private static final String VECTOR2 = "vector";
   private static final String EASING3 = "easing";
   private static final String LINEAR3 = "linear";
   private static final String VECTOR3 = "vector";
   private static final String EASING4 = "easing";
   private static final String EASING5 = "easing";
   private static final String LINEAR4 = "linear";
   private static final String VALUE = "value";
   private static final String EASING6 = "easing";
   private static final String EASING7 = "easing";
   private static final String LINEAR5 = "linear";
   private static final String VALUE2 = "value";
   private static final String EASING8 = "easing";
   private static final String LINEAR6 = "linear";
   private static final String VALUE3 = "value";
   private static final String EASING9 = "easing";
   private static final String EASING10 = "easing";

   private AnimationModel(Map<String, AnimationModel.BoneAnimationTracks> var1, float var2, float var3, float var4, boolean var5) {
      this.map = var1;
      this.value = Math.max(TEXT_1, var2);
      this.value2 = Math.clamp(var3, 0.0F, this.value);
      this.value3 = Math.max(this.value, var4);
      this.enabled = var5;
   }

   public static AnimationModel load(Emote var0, String var1) {
      Identifier var2 = Identifier.fromNamespaceAndPath(DIMASIK, var0.file() + "");

      try {
         BufferedReader var3 = ((Resource)Minecraft.getInstance().getResourceManager().getResource(var2).orElseThrow()).openAsReader();

         try (var3) {
            JsonObject var5 = JsonParser.parseReader(var3).getAsJsonObject();
            JsonObject var6 = var5.getAsJsonObject(ANIMATIONS).getAsJsonObject(var1);
            JsonObject var7 = loadAnimation(var0, var1, BENDS);
            JsonObject var8 = loadAnimation(var0, var1, OVERRIDES);
            HashMap var9 = new HashMap();
            float var10 = var6.has(ANIMATION_LENGTH) ? var6.get(ANIMATION_LENGTH2).getAsFloat() : 0.0F;
            float var11 = var6.has(LOOP_START) ? var6.get(LOOP_START2).getAsFloat() : 0.0F;
            float var12 = var6.has(LOOP_END) ? var6.get(LOOP_END2).getAsFloat() : (var7 != null && var7.has(LOOP_END3) ? var7.get(LOOP_END4).getAsFloat() : var10);
            boolean var13 = var6.has(EASING_BEFORE) ? var6.get(EASING_BEFORE2).getAsBoolean() : var7 == null || !var7.has(EASING_BEFORE3) || var7.get(EASING_BEFORE4).getAsBoolean();
            JsonObject var14 = var6.getAsJsonObject(BONES);
            JsonObject var15 = var7 == null ? null : var7.getAsJsonObject(BONES2);
            JsonObject var16 = var8 == null ? null : var8.getAsJsonObject(BONES3);

            for (Entry var18 : var14.entrySet()) {
               JsonObject var19 = ((JsonElement)var18.getValue()).getAsJsonObject();
               JsonObject var20 = var15 != null && var15.has((String)var18.getKey()) ? var15.getAsJsonObject((String)var18.getKey()) : var19;
               JsonObject var21 = var16 != null && var16.has((String)var18.getKey()) ? var16.getAsJsonObject((String)var18.getKey()) : null;
               AnimationModel.AnimationClip var22 = parseClip(var21 != null && var21.has(ROTATION) ? var21.get(ROTATION2) : var19.get(ROTATION3));
               AnimationModel.AnimationClip var23 = parseClip(var21 != null && var21.has(POSITION) ? var21.get(POSITION2) : var19.get(POSITION3));
               AnimationModel.AnimationBend var24 = parseBend(getOrFallback(var20, BEND_DIRECTION, BENDDIRECTION));
               AnimationModel.AnimationBend var25 = parseBend(var20.get(BEND));
               var9.put((String)var18.getKey(), new AnimationModel.BoneAnimationTracks(var22, var23, var24, var25));
               var10 = Math.max(var10, Math.max(var22.end(), var23.end()));
            }

            return new AnimationModel(var9, var10, var11, var12, var13);
         }
      } catch (Exception var28) {
         return new AnimationModel(Map.of(), TEXT_2, 0.0F, TEXT_3, true);
      }
   }

   private static AnimationModel.AnimationClip parseClip(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         if (var0.isJsonArray()) {
            return new AnimationModel.AnimationClip(List.of(new AnimationModel.AnimationKeyframe(0.0F, parseVector(var0), LINEAR)));
         }

         JsonObject var1 = var0.getAsJsonObject();
         if (var1.has(VECTOR)) {
            String var9 = var1.has(EASING) ? var1.get(EASING2).getAsString() : LINEAR2;
            return new AnimationModel.AnimationClip(List.of(new AnimationModel.AnimationKeyframe(0.0F, parseVector(var1.get(VECTOR2)), var9)));
         }

         ArrayList var2 = new ArrayList();

         for (Entry var4 : var1.entrySet()) {
            if (!((String)var4.getKey()).equals(EASING3)) {
               JsonElement var5 = (JsonElement)var4.getValue();
               String var7 = LINEAR3;
               Vector3f var6;
               if (var5.isJsonObject()) {
                  JsonObject var8 = var5.getAsJsonObject();
                  var6 = parseVector(var8.get(VECTOR3));
                  if (var8.has(EASING4)) {
                     var7 = var8.get(EASING5).getAsString();
                  }
               } else {
                  var6 = parseVector(var5);
               }

               var2.add(new AnimationModel.AnimationKeyframe(Float.parseFloat((String)var4.getKey()), var6, var7));
            }
         }

         var2.sort(Comparator.comparingDouble(AnimationModel.AnimationKeyframe::time));
         return new AnimationModel.AnimationClip(var2);
      } else {
         return AnimationModel.AnimationClip.EMPTY;
      }
   }

   private static AnimationModel.AnimationBend parseBend(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         if (var0.isJsonPrimitive()) {
            return new AnimationModel.AnimationBend(List.of(new AnimationModel.AnimationKeyframeEntry(0.0F, var0.getAsFloat(), LINEAR4)));
         }

         JsonObject var1 = var0.getAsJsonObject();
         if (var1.has(VALUE)) {
            String var9 = var1.has(EASING6) ? var1.get(EASING7).getAsString() : LINEAR5;
            return new AnimationModel.AnimationBend(List.of(new AnimationModel.AnimationKeyframeEntry(0.0F, var1.get(VALUE2).getAsFloat(), var9)));
         }

         ArrayList var2 = new ArrayList();

         for (Entry var4 : var1.entrySet()) {
            if (!((String)var4.getKey()).equals(EASING8)) {
               JsonElement var5 = (JsonElement)var4.getValue();
               String var7 = LINEAR6;
               float var6;
               if (var5.isJsonObject()) {
                  JsonObject var8 = var5.getAsJsonObject();
                  var6 = var8.get(VALUE3).getAsFloat();
                  if (var8.has(EASING9)) {
                     var7 = var8.get(EASING10).getAsString();
                  }
               } else {
                  var6 = var5.getAsFloat();
               }

               var2.add(new AnimationModel.AnimationKeyframeEntry(Float.parseFloat((String)var4.getKey()), var6, var7));
            }
         }

         var2.sort(Comparator.comparingDouble(AnimationModel.AnimationKeyframeEntry::time));
         return new AnimationModel.AnimationBend(var2);
      } else {
         return AnimationModel.AnimationBend.EMPTY;
      }
   }

   public float getValue() {
      return this.value;
   }

   public AnimationModel.AnimationPose getPose(String var1, float var2) {
      AnimationModel.BoneAnimationTracks var3 = this.map.get(var1);
      return var3 == null
         ? AnimationModel.AnimationPose.ZERO
         : new AnimationModel.AnimationPose(
            var3.rotation.sample(var2, this.value2, this.value3, this.enabled),
            var3.position.sample(var2, this.value2, this.value3, this.enabled),
            var3.bendDirection.sample(var2, this.value2, this.value3, this.enabled),
            var3.bend.sample(var2, this.value2, this.value3, this.enabled),
            !var3.rotation.frames().isEmpty(),
            !var3.position.frames().isEmpty(),
            !var3.bend.frames().isEmpty()
         );
   }

   private static JsonElement getOrFallback(JsonObject var0, String var1, String var2) {
      return var0.has(var1) ? var0.get(var1) : var0.get(var2);
   }

   private static JsonObject loadAnimation(Emote var0, String var1, String var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath(DIMASIK2, var0.file() + var2);

      try {
         BufferedReader var4 = ((Resource)Minecraft.getInstance().getResourceManager().getResource(var3).orElseThrow()).openAsReader();

         try (var4) {
            JsonObject var6 = JsonParser.parseReader(var4).getAsJsonObject();
            return var6.getAsJsonObject(ANIMATIONS2).getAsJsonObject(var1);
         }
      } catch (Exception var10) {
         return null;
      }
   }

   private static Vector3f parseVector(JsonElement var0) {
      if (var0 != null && var0.isJsonArray()) {
         JsonArray var1 = var0.getAsJsonArray();
         return new Vector3f(var1.get(0).getAsFloat(), var1.get(1).getAsFloat(), var1.get(2).getAsFloat());
      } else {
         return new Vector3f();
      }
   }

   public float wrapTime(float var1, boolean var2) {
      if (!var2) {
         return Math.min(var1, this.value);
      }

      if (var1 < this.value3) {
         return var1;
      }

      float var3 = this.value3 - this.value2;
      return var3 <= value4 ? this.value : this.value2 + (var1 - this.value2) % var3;
   }

   private record BoneAnimationTracks(
      AnimationModel.AnimationClip rotation,
      AnimationModel.AnimationClip position,
      AnimationModel.AnimationBend bendDirection,
      AnimationModel.AnimationBend bend
   ) {
   }

   private record AnimationKeyframeEntry(float time, float value, String easing) {
   }

   private record AnimationClip(List<AnimationModel.AnimationKeyframe> frames) {
      private static final AnimationModel.AnimationClip EMPTY = new AnimationModel.AnimationClip(List.of());

      public static float ease(String var0, float var1) {
         return switch (var0) {
            case "easeInQuad" -> var1 * var1;
            case "easeOutQuad" -> 1.0F - (1.0F - var1) * (1.0F - var1);
            case "easeInOutQuad" -> var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0) * 0.5F;
            case "easeInCubic" -> var1 * var1 * var1;
            case "easeOutCubic" -> 1.0F - (float)Math.pow(1.0F - var1, 3.0);
            case "easeInOutCubic" -> var1 < 0.5F ? 4.0F * var1 * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 3.0) * 0.5F;
            case "easeInSine" -> 1.0F - (float)Math.cos(var1 * Math.PI * 0.5);
            case "easeInOutSine" -> -((float)Math.cos(Math.PI * var1) - 1.0F) * 0.5F;
            case "step" -> 0.0F;
            default -> var1;
         };
      }

      public Vector3f sample(float var1, float var2, float var3, boolean var4) {
         if (this.frames.isEmpty()) {
            return new Vector3f();
         }

         if (this.frames.size() != 1 && !(var1 <= this.frames.getFirst().time)) {
            for (int var5 = 1; var5 < this.frames.size(); var5++) {
               AnimationModel.AnimationKeyframe var6 = this.frames.get(var5);
               if (var1 <= var6.time) {
                  AnimationModel.AnimationKeyframe var7 = this.frames.get(var5 - 1);
                  float var8 = (var1 - var7.time) / Math.max(1.0E-4F, var6.time - var7.time);
                  var8 = ease(var4 ? var6.easing : var7.easing, Math.clamp(var8, 0.0F, 1.0F));
                  return new Vector3f(var7.value).lerp(var6.value, var8);
               }
            }

            if (var3 > this.frames.getLast().time) {
               AnimationModel.AnimationKeyframe var9 = this.frames.stream().filter(var1x -> var1x.time >= var2).findFirst().orElse(null);
               if (var9 != null) {
                  AnimationModel.AnimationKeyframe var10 = this.frames.getLast();
                  float var11 = var9.time + var3 - var2;
                  float var13 = (var1 - var10.time) / Math.max(1.0E-4F, var11 - var10.time);
                  var13 = ease(var4 ? var9.easing : var10.easing, Math.clamp(var13, 0.0F, 1.0F));
                  return new Vector3f(var10.value).lerp(var9.value, var13);
               }
            }

            return new Vector3f(this.frames.getLast().value);
         } else {
            return new Vector3f(this.frames.getFirst().value);
         }
      }

      public float end() {
         return this.frames.isEmpty() ? 0.0F : this.frames.getLast().time;
      }
   }

   private record AnimationBend(List<AnimationModel.AnimationKeyframeEntry> frames) {
      private static final AnimationModel.AnimationBend EMPTY = new AnimationModel.AnimationBend(List.of());

      public float sample(float var1, float var2, float var3, boolean var4) {
         if (this.frames.isEmpty()) {
            return 0.0F;
         }

         if (this.frames.size() != 1 && !(var1 <= this.frames.getFirst().time)) {
            for (int var5 = 1; var5 < this.frames.size(); var5++) {
               AnimationModel.AnimationKeyframeEntry var6 = this.frames.get(var5);
               if (var1 <= var6.time) {
                  AnimationModel.AnimationKeyframeEntry var7 = this.frames.get(var5 - 1);
                  float var8 = (var1 - var7.time) / Math.max(1.0E-4F, var6.time - var7.time);
                  var8 = AnimationModel.AnimationClip.ease(var4 ? var6.easing : var7.easing, Math.clamp(var8, 0.0F, 1.0F));
                  return Mth.lerp(var8, var7.value, var6.value);
               }
            }

            if (var3 > this.frames.getLast().time) {
               AnimationModel.AnimationKeyframeEntry var9 = this.frames.stream().filter(var1x -> var1x.time >= var2).findFirst().orElse(null);
               if (var9 != null) {
                  AnimationModel.AnimationKeyframeEntry var10 = this.frames.getLast();
                  float var11 = var9.time + var3 - var2;
                  float var13 = (var1 - var10.time) / Math.max(1.0E-4F, var11 - var10.time);
                  var13 = AnimationModel.AnimationClip.ease(var4 ? var9.easing : var10.easing, Math.clamp(var13, 0.0F, 1.0F));
                  return Mth.lerp(var13, var10.value, var9.value);
               }
            }

            return this.frames.getLast().value;
         } else {
            return this.frames.getFirst().value;
         }
      }
   }

   private record AnimationKeyframe(float time, Vector3f value, String easing) {
   }

   public record AnimationPose(
      Vector3f rotation, Vector3f position, float bendDirection, float bend, boolean hasRotation, boolean hasPosition, boolean hasBend
   ) {
      private static final AnimationModel.AnimationPose ZERO = new AnimationModel.AnimationPose(
         new Vector3f(), new Vector3f(), 0.0F, 0.0F, false, false, false
      );
   }
}
