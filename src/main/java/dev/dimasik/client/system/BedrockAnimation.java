package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class BedrockAnimation {
   private final float value2;
   private final boolean enabled;
   private final Map<String, BedrockAnimation.BedrockBoneAnimation> map;
   private static final float TEXT_1 = 0.001F;
   private static final String ANIMATIONS = "animations";
   private static final String ANIMATIONS2 = "animations";
   private static final String ANIMATION_LENGTH = "animation_length";
   private static final String ANIMATION_LENGTH2 = "animation_length";
   private static final String LOOP = "loop";
   private static final String LOOP2 = "loop";
   private static final String LOOP3 = "loop";
   private static final String LOOP4 = "loop";
   private static final String LOOP5 = "loop";
   private static final String LOOP6 = "loop";
   private static final String BONES = "bones";
   private static final String BONES2 = "bones";
   private static final String ROTATION = "rotation";
   private static final String POSITION = "position";
   private static final String SCALE = "scale";
   private static final String VECTOR = "vector";
   private static final String POST = "post";
   private static final String PRE = "pre";
   private static final String POST2 = "post";
   private static final String POST3 = "post";
   private static final String VECTOR2 = "vector";
   private static final String VECTOR3 = "vector";
   private static final String PRE2 = "pre";
   private static final String PRE3 = "pre";
   private static final float value3 = 1.0E-4F;

   public BedrockAnimation.BedrockBoneTransform getBoneTransform(String var1, float var2) {
      BedrockAnimation.BedrockBoneAnimation var3 = this.map.get(var1);
      if (var3 == null) {
         return BedrockAnimation.BedrockBoneTransform.EMPTY;
      }

      float var4 = this.enabled ? var2 % this.value2 : Math.min(var2, this.value2);
      return new BedrockAnimation.BedrockBoneTransform(sampleKeyframes(var3.rotation, var4), sampleKeyframes(var3.position, var4), sampleKeyframes(var3.scale, var4));
   }

   private BedrockAnimation(float var1, boolean var2, Map<String, BedrockAnimation.BedrockBoneAnimation> var3) {
      this.value2 = Math.max(TEXT_1, var1);
      this.enabled = var2;
      this.map = var3;
   }

   private static BedrockAnimation parse(JsonObject var0) {
      float var1 = var0.has(ANIMATION_LENGTH) ? var0.get(ANIMATION_LENGTH2).getAsFloat() : 1.0F;
      boolean var2 = var0.has(LOOP)
         && var0.get(LOOP2).isJsonPrimitive()
         && (var0.get(LOOP3).getAsJsonPrimitive().isBoolean() ? var0.get(LOOP4).getAsBoolean() : LOOP5.equalsIgnoreCase(var0.get(LOOP6).getAsString()));
      HashMap var3 = new HashMap();
      if (var0.has(BONES)) {
         for (Entry var5 : var0.getAsJsonObject(BONES2).entrySet()) {
            JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
            var3.put(
               (String)var5.getKey(),
               new BedrockAnimation.BedrockBoneAnimation(parseKeyframes(var6.get(ROTATION)), parseKeyframes(var6.get(POSITION)), parseKeyframes(var6.get(SCALE)))
            );
         }
      }

      return new BedrockAnimation(var1, var2, var3);
   }

   public static BedrockAnimation loadFirstAnimation(InputStream var0) {
      Map var1 = parseAnimations(var0);
      return var1.isEmpty() ? null : (BedrockAnimation)var1.values().iterator().next();
   }

   private static List<BedrockAnimation.BoneAnimationKeyframe> parseKeyframes(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return List.of();
      }

      if (var0.isJsonArray()) {
         return List.of(new BedrockAnimation.BoneAnimationKeyframe(0.0F, readVector(var0)));
      }

      JsonObject var1 = var0.getAsJsonObject();
      if (!var1.has(VECTOR) && !var1.has(POST) && !var1.has(PRE)) {
         ArrayList var2 = new ArrayList();

         for (Entry var4 : var1.entrySet()) {
            try {
               var2.add(new BedrockAnimation.BoneAnimationKeyframe(Float.parseFloat((String)var4.getKey()), readVector((JsonElement)var4.getValue())));
            } catch (NumberFormatException var6) {
            }
         }

         var2.sort(Comparator.comparingDouble(BedrockAnimation.BoneAnimationKeyframe::time));
         return var2;
      } else {
         return List.of(new BedrockAnimation.BoneAnimationKeyframe(0.0F, readVector(var1)));
      }
   }

   private static float[] readVector(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return new float[]{0.0F, 0.0F, 0.0F};
      } else if (var0.isJsonArray()) {
         JsonArray var2 = var0.getAsJsonArray();
         return new float[]{
            var2.size() > 0 ? readFloat(var2.get(0)) : 0.0F, var2.size() > 1 ? readFloat(var2.get(1)) : 0.0F, var2.size() > 2 ? readFloat(var2.get(2)) : 0.0F
         };
      } else {
         JsonObject var1 = var0.getAsJsonObject();
         if (var1.has(POST2)) {
            return readVector(var1.get(POST3));
         } else if (var1.has(VECTOR2)) {
            return readVector(var1.get(VECTOR3));
         } else {
            return var1.has(PRE2) ? readVector(var1.get(PRE3)) : new float[]{0.0F, 0.0F, 0.0F};
         }
      }
   }

   private static float[] sampleKeyframes(List<BedrockAnimation.BoneAnimationKeyframe> var0, float var1) {
      if (var0.isEmpty()) {
         return null;
      }

      if (var0.size() != 1 && !(var1 <= ((BedrockAnimation.BoneAnimationKeyframe)var0.getFirst()).time)) {
         if (var1 >= ((BedrockAnimation.BoneAnimationKeyframe)var0.getLast()).time) {
            return (float[])((BedrockAnimation.BoneAnimationKeyframe)var0.getLast()).value.clone();
         }

         for (int var2 = 0; var2 < var0.size() - 1; var2++) {
            BedrockAnimation.BoneAnimationKeyframe var3 = (BedrockAnimation.BoneAnimationKeyframe)var0.get(var2);
            BedrockAnimation.BoneAnimationKeyframe var4 = (BedrockAnimation.BoneAnimationKeyframe)var0.get(var2 + 1);
            if (!(var1 < var3.time) && !(var1 > var4.time)) {
               float var5 = (var1 - var3.time) / Math.max(value3, var4.time - var3.time);
               return new float[]{
                  var3.value[0] + (var4.value[0] - var3.value[0]) * var5,
                  var3.value[1] + (var4.value[1] - var3.value[1]) * var5,
                  var3.value[2] + (var4.value[2] - var3.value[2]) * var5
               };
            }
         }

         return (float[])((BedrockAnimation.BoneAnimationKeyframe)var0.getLast()).value.clone();
      } else {
         return (float[])((BedrockAnimation.BoneAnimationKeyframe)var0.getFirst()).value.clone();
      }
   }

   private static float readFloat(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive()) {
         try {
            return var0.getAsFloat();
         } catch (Exception var2) {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public static Map<String, BedrockAnimation> parseAnimations(InputStream var0) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
      LinkedHashMap var2 = new LinkedHashMap();
      if (!var1.has(ANIMATIONS)) {
         return var2;
      }

      JsonObject var3 = var1.getAsJsonObject(ANIMATIONS2);

      for (Entry var5 : var3.entrySet()) {
         if (((JsonElement)var5.getValue()).isJsonObject()) {
            BedrockAnimation var6 = parse(((JsonElement)var5.getValue()).getAsJsonObject());
            if (var6 != null) {
               var2.put((String)var5.getKey(), var6);
            }
         }
      }

      return var2;
   }

   private record BedrockBoneAnimation(
      List<BedrockAnimation.BoneAnimationKeyframe> rotation,
      List<BedrockAnimation.BoneAnimationKeyframe> position,
      List<BedrockAnimation.BoneAnimationKeyframe> scale
   ) {
   }

   private record BoneAnimationKeyframe(float time, float[] value) {
   }

   public record BedrockBoneTransform(float[] rotation, float[] position, float[] scale) {
      private static final BedrockAnimation.BedrockBoneTransform EMPTY = new BedrockAnimation.BedrockBoneTransform(null, null, null);
   }
}
