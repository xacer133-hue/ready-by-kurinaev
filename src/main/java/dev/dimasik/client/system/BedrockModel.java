package dev.dimasik.client.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class BedrockModel {
   public int count2 = 64;
   public int count3 = 64;
   public boolean enabled3;
   public final List<BedrockModel.BedrockBone> bedrockBoneList2 = new ArrayList<>();
   private BedrockModel.BedrockCuboid bedrockCuboid;
   private static final String MINECRAFT_GEOMETRY = "minecraft:geometry";
   private static final String MINECRAFT_GEOMETRY2 = "minecraft:geometry";
   private static final String BONES = "bones";
   private static final String BONES2 = "bones";
   private static final String NAME = "name";
   private static final String NAME2 = "name";
   private static final String BONE = "bone";
   private static final String PIVOT = "pivot";
   private static final String ROTATION = "rotation";
   private static final String MIRROR = "mirror";
   private static final String MIRROR2 = "mirror";
   private static final String CUBES = "cubes";
   private static final String CUBES2 = "cubes";
   private static final String ROTATION2 = "rotation";
   private static final String PIVOT2 = "pivot";
   private static final String PIVOT3 = "pivot";
   private static final String ROTATION3 = "rotation";
   private static final String PARENT = "parent";
   private static final String PARENT2 = "parent";
   private static final String MINECRAFT_GEOMETRY3 = "minecraft:geometry";
   private static final String MINECRAFT_GEOMETRY4 = "minecraft:geometry";
   private static final String BONES3 = "bones";
   private static final String BONES4 = "bones";
   private static final String NAME3 = "name";
   private static final String NAME4 = "name";
   private static final String BONE2 = "bone";
   private static final String PIVOT4 = "pivot";
   private static final String ROTATION4 = "rotation";
   private static final String DIMASIK_TINT = "dimasik_tint";
   private static final String DIMASIK_TINT2 = "dimasik_tint";
   private static final String TEXT_2 = "#";
   private static final String MIRROR3 = "mirror";
   private static final String MIRROR4 = "mirror";
   private static final String CUBES3 = "cubes";
   private static final String CUBES4 = "cubes";
   private static final String PARENT3 = "parent";
   private static final String PARENT4 = "parent";
   private static final String DESCRIPTION = "description";
   private static final String DESCRIPTION2 = "description";
   private static final String TEXTURE_WIDTH = "texture_width";
   private static final String TEXTURE_WIDTH2 = "texture_width";
   private static final String TEXTURE_HEIGHT = "texture_height";
   private static final String TEXTURE_HEIGHT2 = "texture_height";
   private static final String ORIGIN = "origin";
   private static final String SIZE = "size";
   private static final String ORIGIN2 = "origin";
   private static final String SIZE2 = "size";
   private static final String PIVOT5 = "pivot";
   private static final String ROTATION5 = "rotation";
   private static final String INFLATE = "inflate";
   private static final String INFLATE2 = "inflate";
   private static final String MIRROR5 = "mirror";
   private static final String MIRROR6 = "mirror";
   private static final String UV = "uv";
   private static final String UV2 = "uv";
   private static final String UV3 = "uv";
   private static final String UV4 = "uv";
   private static final String EAST = "east";
   private static final String WEST = "west";
   private static final String UP = "up";
   private static final String DOWN = "down";
   private static final String UV_SIZE = "uv_size";
   private static final String UV_SIZE2 = "uv_size";
   private static final float TEXT_3 = -0.5F;
   private static final float TEXT_4 = -0.5F;
   private static final float TEXT_5 = -0.5F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 16.0F;
   private static final float TEXT_10 = 16.0F;
   private static final float TEXT_11 = 16.0F;
   private static final float TEXT_12 = 16.0F;
   private static final float TEXT_13 = 16.0F;
   private static final float TEXT_14 = 16.0F;
   private static final float TEXT_15 = 16.0F;
   private static final float TEXT_16 = 16.0F;
   private static final float TEXT_17 = 16.0F;
   private static final float TEXT_18 = 16.0F;
   private static final float TEXT_19 = 16.0F;
   private static final float TEXT_20 = 16.0F;
   private static final float TEXT_21 = 16.0F;
   private static final float TEXT_22 = 16.0F;
   private static final float TEXT_23 = 16.0F;
   private static final float TEXT_24 = 16.0F;
   private static final float TEXT_25 = 16.0F;
   private static final float TEXT_26 = 16.0F;
   private static final float TEXT_27 = 16.0F;
   private static final float TEXT_28 = 16.0F;
   private static final float TEXT_29 = 16.0F;
   private static final float TEXT_30 = 16.0F;
   private static final float TEXT_31 = 16.0F;
   private static final float TEXT_32 = 16.0F;
   private static final float TEXT_33 = 16.0F;
   private static final float TEXT_34 = 16.0F;
   private static final float TEXT_35 = 16.0F;

   private static BedrockModel.BedrockCube parseCube(JsonObject var0) {
      BedrockModel.BedrockCube var1 = new BedrockModel.BedrockCube();
      float[] var2 = readFloatArray(var0, ORIGIN2);
      float[] var3 = readFloatArray(var0, SIZE2);
      var1.value7 = -var2[0] - var3[0];
      var1.value8 = var2[1];
      var1.value9 = var2[2];
      var1.value10 = var3[0];
      var1.value11 = var3[1];
      var1.value12 = var3[2];
      float[] var4 = readFloatArray(var0, PIVOT5);
      var1.value15 = -var4[0];
      var1.value16 = var4[1];
      var1.value17 = var4[2];
      float[] var5 = readFloatArray(var0, ROTATION5);
      var1.value18 = -var5[0];
      var1.value19 = -var5[1];
      var1.value20 = var5[2];
      parseCube(var1, var0);
      return var1;
   }

   private static void parseCube(BedrockModel.BedrockCube var0, JsonObject var1) {
      float var2 = var1.has(INFLATE) ? var1.get(INFLATE2).getAsFloat() : 0.0F;
      var0.value21 = var2;
      var0.value22 = var2;
      var0.value23 = var2;
      var0.enabled2 = var1.has(MIRROR5) && var1.get(MIRROR6).getAsBoolean();
      if (var1.has(UV)) {
         JsonElement var3 = var1.get(UV2);
         if (var3.isJsonArray()) {
            JsonArray var4 = var3.getAsJsonArray();
            var0.value13 = var4.get(0).getAsFloat();
            var0.value14 = var4.get(1).getAsFloat();
         } else if (var3.isJsonObject()) {
            JsonObject var13 = var3.getAsJsonObject();

            for (Entry var6 : var13.entrySet()) {
               if (((JsonElement)var6.getValue()).isJsonObject()) {
                  JsonObject var7 = ((JsonElement)var6.getValue()).getAsJsonObject();
                  if (var7.has(UV3)) {
                     JsonArray var8 = var7.getAsJsonArray(UV4);

                     float var9 = switch ((String)var6.getKey()) {
                        case EAST, WEST -> var0.value12;
                        default -> var0.value10;
                     };

                     float var14 = switch ((String)var6.getKey()) {
                        case UP, DOWN -> var0.value12;
                        default -> var0.value11;
                     };
                     if (var7.has(UV_SIZE)) {
                        JsonArray var16 = var7.getAsJsonArray(UV_SIZE2);
                        var9 = var16.get(0).getAsFloat();
                        var14 = var16.get(1).getAsFloat();
                     }

                     var0.map
                        .put(
                           (String)var6.getKey(), new BedrockModel.BedrockUvRect(var8.get(0).getAsFloat(), var8.get(1).getAsFloat(), var9, var14)
                        );
                  }
               }
            }
         }
      }
   }

   private static BedrockModel.BedrockCube parseCube(JsonObject var0, float[] var1) {
      BedrockModel.BedrockCube var2 = new BedrockModel.BedrockCube();
      float[] var3 = readFloatArray(var0, ORIGIN);
      var2.value7 = var3[0] - var1[0];
      var2.value8 = var3[1] - var1[1];
      var2.value9 = var3[2] - var1[2];
      float[] var4 = readFloatArray(var0, SIZE);
      var2.value10 = var4[0];
      var2.value11 = var4[1];
      var2.value12 = var4[2];
      parseCube(var2, var0);
      return var2;
   }

   private static float[] readFloatArray(JsonObject var0, String var1) {
      if (var0.has(var1) && var0.get(var1).isJsonArray()) {
         JsonArray var2 = var0.getAsJsonArray(var1);
         return new float[]{
            var2.size() > 0 ? var2.get(0).getAsFloat() : 0.0F,
            var2.size() > 1 ? var2.get(1).getAsFloat() : 0.0F,
            var2.size() > 2 ? var2.get(2).getAsFloat() : 0.0F
         };
      } else {
         return new float[]{0.0F, 0.0F, 0.0F};
      }
   }

   private static void computeCorners(Matrix4f var0, float[] var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      for (int var8 = 0; var8 < 2; var8++) {
         for (int var9 = 0; var9 < 2; var9++) {
            for (int var10 = 0; var10 < 2; var10++) {
               Vector3f var11 = var0.transformPosition(new Vector3f(var8 == 0 ? var2 : var5, var9 == 0 ? var3 : var6, var10 == 0 ? var4 : var7));
               var1[0] = Math.min(var1[0], var11.x);
               var1[1] = Math.min(var1[1], var11.y);
               var1[2] = Math.min(var1[2], var11.z);
               var1[3] = Math.max(var1[3], var11.x);
               var1[4] = Math.max(var1[4], var11.y);
               var1[5] = Math.max(var1[5], var11.z);
            }
         }
      }
   }

   private static void applyBoneTransform2(BedrockModel.BedrockBone var0, Matrix4f var1, float[] var2) {
      Matrix4f var3 = new Matrix4f(var1)
         .translate(var0.value / TEXT_18, var0.value2 / TEXT_19, var0.value3 / TEXT_20)
         .rotateZ((float)Math.toRadians(var0.value6))
         .rotateY((float)Math.toRadians(var0.value5))
         .rotateX((float)Math.toRadians(var0.value4))
         .translate(-var0.value / TEXT_21, -var0.value2 / TEXT_22, -var0.value3 / TEXT_23);

      for (BedrockModel.BedrockCube var5 : var0.bedrockCubeList) {
         Matrix4f var6 = new Matrix4f(var3)
            .translate(var5.value15 / TEXT_24, var5.value16 / TEXT_25, var5.value17 / TEXT_26)
            .rotateZ((float)Math.toRadians(var5.value20))
            .rotateY((float)Math.toRadians(var5.value19))
            .rotateX((float)Math.toRadians(var5.value18))
            .translate(-var5.value15 / TEXT_27, -var5.value16 / TEXT_28, -var5.value17 / TEXT_29);
         computeCubeBounds(var5, var6, var2);
      }

      for (BedrockModel.BedrockBone var8 : var0.bedrockBoneList) {
         applyBoneTransform2(var8, var3, var2);
      }
   }

   private static void computeCubeBounds(BedrockModel.BedrockCube var0, Matrix4f var1, float[] var2) {
      float var3 = (var0.value7 - var0.value21) / TEXT_30;
      float var4 = (var0.value8 - var0.value22) / TEXT_31;
      float var5 = (var0.value9 - var0.value23) / TEXT_32;
      float var6 = (var0.value7 + var0.value10 + var0.value21) / TEXT_33;
      float var7 = (var0.value8 + var0.value11 + var0.value22) / TEXT_34;
      float var8 = (var0.value9 + var0.value12 + var0.value23) / TEXT_35;
      computeCorners(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public BedrockModel.BedrockCuboid getCuboid() {
      if (this.bedrockCuboid != null) {
         return this.bedrockCuboid;
      }

      float[] var1 = new float[]{
         Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY
      };
      Matrix4f var2 = new Matrix4f();

      for (BedrockModel.BedrockBone var4 : this.bedrockBoneList2) {
         if (this.enabled3) {
            applyBoneTransform2(var4, var2, var1);
         } else {
            applyBoneTransform(var4, var2, var1);
         }
      }

      if (!Float.isFinite(var1[0])) {
         this.bedrockCuboid = new BedrockModel.BedrockCuboid(TEXT_3, TEXT_4, TEXT_5, TEXT_6, TEXT_7, TEXT_8);
      } else {
         this.bedrockCuboid = new BedrockModel.BedrockCuboid(var1[0], var1[1], var1[2], var1[3], var1[4], var1[5]);
      }

      return this.bedrockCuboid;
   }

   private static void parseGeometry(BedrockModel var0, JsonObject var1) {
      if (var1.has(DESCRIPTION)) {
         JsonObject var2 = var1.getAsJsonObject(DESCRIPTION2);
         var0.count2 = var2.has(TEXTURE_WIDTH) ? var2.get(TEXTURE_WIDTH2).getAsInt() : 64;
         var0.count3 = var2.has(TEXTURE_HEIGHT) ? var2.get(TEXTURE_HEIGHT2).getAsInt() : 64;
      }
   }

   private static void applyBoneTransform(BedrockModel.BedrockBone var0, Matrix4f var1, float[] var2) {
      Matrix4f var3 = new Matrix4f(var1)
         .translate(var0.value / TEXT_9, -var0.value2 / TEXT_10, var0.value3 / TEXT_11)
         .rotateZ((float)Math.toRadians(var0.value6))
         .rotateY((float)Math.toRadians(var0.value5))
         .rotateX((float)Math.toRadians(var0.value4));

      for (BedrockModel.BedrockCube var5 : var0.bedrockCubeList) {
         transformCube(var5, var3, var2);
      }

      for (BedrockModel.BedrockBone var7 : var0.bedrockBoneList) {
         applyBoneTransform(var7, var3, var2);
      }
   }

   public static BedrockModel parse(InputStream var0) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
      BedrockModel var2 = new BedrockModel();
      if (!var1.has(MINECRAFT_GEOMETRY)) {
         return var2;
      }

      JsonArray var3 = var1.getAsJsonArray(MINECRAFT_GEOMETRY2);
      if (var3.size() == 0) {
         return var2;
      }

      JsonObject var4 = var3.get(0).getAsJsonObject();
      parseGeometry(var2, var4);
      if (!var4.has(BONES)) {
         return var2;
      }

      LinkedHashMap<String, BedrockModel.BedrockBone> var5 = new LinkedHashMap<>();
      LinkedHashMap<String, float[]> var6 = new LinkedHashMap<>();
      LinkedHashMap<String, String> var7 = new LinkedHashMap<>();

      for (JsonElement var9 : var4.getAsJsonArray(BONES2)) {
         JsonObject var10 = var9.getAsJsonObject();
         BedrockModel.BedrockBone var11 = new BedrockModel.BedrockBone();
         var11.text = var10.has(NAME) ? var10.get(NAME2).getAsString() : BONE;
         float[] var12 = readFloatArray(var10, PIVOT);
         var6.put(var11.text, var12);
         float[] var13 = readFloatArray(var10, ROTATION);
         var11.value4 = var13[0];
         var11.value5 = var13[1];
         var11.value6 = var13[2];
         var11.enabled = var10.has(MIRROR) && var10.get(MIRROR2).getAsBoolean();
         if (var10.has(CUBES)) {
            for (JsonElement var15 : var10.getAsJsonArray(CUBES2)) {
               JsonObject var16 = var15.getAsJsonObject();
               if (!var16.has(ROTATION2) && !var16.has(PIVOT2)) {
                  var11.bedrockCubeList.add(parseCube(var16, var12));
               } else {
                  float[] var17 = readFloatArray(var16, PIVOT3);
                  float[] var18 = readFloatArray(var16, ROTATION3);
                  BedrockModel.BedrockBone var19 = new BedrockModel.BedrockBone();
                  var19.text = var11.text + var11.bedrockBoneList.size();
                  var19.value = var17[0] - var12[0];
                  var19.value2 = var17[1] - var12[1];
                  var19.value3 = var17[2] - var12[2];
                  var19.value4 = var18[0];
                  var19.value5 = var18[1];
                  var19.value6 = var18[2];
                  var19.bedrockCubeList.add(parseCube(var16, var17));
                  var11.bedrockBoneList.add(var19);
               }
            }
         }

         if (var10.has(PARENT)) {
            var7.put(var11.text, var10.get(PARENT2).getAsString());
         }

         var5.put(var11.text, var11);
      }

      for (Entry<String, BedrockModel.BedrockBone> var21 : var5.entrySet()) {
         BedrockModel.BedrockBone var22 = (BedrockModel.BedrockBone)var21.getValue();
         String var23 = (String)var7.get(var21.getKey());
         float[] var24 = var6.getOrDefault(var21.getKey(), new float[]{0.0F, 0.0F, 0.0F});
         if (var23 == null) {
            var22.value = var24[0];
            var22.value2 = var24[1];
            var22.value3 = var24[2];
            var2.bedrockBoneList2.add(var22);
         } else {
            float[] var25 = var6.getOrDefault(var23, new float[]{0.0F, 0.0F, 0.0F});
            var22.value = var24[0] - var25[0];
            var22.value2 = var24[1] - var25[1];
            var22.value3 = var24[2] - var25[2];
            BedrockModel.BedrockBone var26 = (BedrockModel.BedrockBone)var5.get(var23);
            if (var26 == null) {
               var2.bedrockBoneList2.add(var22);
            } else {
               var26.bedrockBoneList.add(var22);
            }
         }
      }

      return var2;
   }

   private static void transformCube(BedrockModel.BedrockCube var0, Matrix4f var1, float[] var2) {
      float var3 = (var0.value7 - var0.value21) / TEXT_12;
      float var4 = (-var0.value8 - var0.value11 - var0.value22) / TEXT_13;
      float var5 = (var0.value9 - var0.value23) / TEXT_14;
      float var6 = (var0.value7 + var0.value10 + var0.value21) / TEXT_15;
      float var7 = (-var0.value8 + var0.value22) / TEXT_16;
      float var8 = (var0.value9 + var0.value12 + var0.value23) / TEXT_17;
      computeCorners(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static BedrockModel parseModel(InputStream var0) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
      BedrockModel var2 = new BedrockModel();
      var2.enabled3 = true;
      if (!var1.has(MINECRAFT_GEOMETRY3)) {
         return var2;
      }

      JsonArray var3 = var1.getAsJsonArray(MINECRAFT_GEOMETRY4);
      if (var3.size() == 0) {
         return var2;
      }

      JsonObject var4 = var3.get(0).getAsJsonObject();
      parseGeometry(var2, var4);
      if (!var4.has(BONES3)) {
         return var2;
      }

      LinkedHashMap<String, BedrockModel.BedrockBone> var5 = new LinkedHashMap<>();
      LinkedHashMap<String, String> var6 = new LinkedHashMap<>();

      for (JsonElement var8 : var4.getAsJsonArray(BONES4)) {
         JsonObject var9 = var8.getAsJsonObject();
         BedrockModel.BedrockBone var10 = new BedrockModel.BedrockBone();
         var10.text = var9.has(NAME3) ? var9.get(NAME4).getAsString() : BONE2;
         float[] var11 = readFloatArray(var9, PIVOT4);
         var10.value = -var11[0];
         var10.value2 = var11[1];
         var10.value3 = var11[2];
         float[] var12 = readFloatArray(var9, ROTATION4);
         var10.value4 = -var12[0];
         var10.value5 = -var12[1];
         var10.value6 = var12[2];
         if (var9.has(DIMASIK_TINT)) {
            var10.count = (int)Long.parseLong(var9.get(DIMASIK_TINT2).getAsString().replace(TEXT_2, ""), 16);
         }

         var10.enabled = var9.has(MIRROR3) && var9.get(MIRROR4).getAsBoolean();
         if (var9.has(CUBES3)) {
            for (JsonElement var14 : var9.getAsJsonArray(CUBES4)) {
               JsonObject var15 = var14.getAsJsonObject();
               var10.bedrockCubeList.add(parseCube(var15));
            }
         }

         if (var9.has(PARENT3)) {
            var6.put(var10.text, var9.get(PARENT4).getAsString());
         }

         var5.put(var10.text, var10);
      }

      for (Entry<String, BedrockModel.BedrockBone> var17 : var5.entrySet()) {
         String var18 = (String)var17.getKey();
         BedrockModel.BedrockBone var19 = (BedrockModel.BedrockBone)var17.getValue();
         String var20 = (String)var6.get(var18);
         if (var20 == null) {
            var2.bedrockBoneList2.add(var19);
         } else {
            BedrockModel.BedrockBone var21 = (BedrockModel.BedrockBone)var5.get(var20);
            if (var21 == null) {
               var2.bedrockBoneList2.add(var19);
            } else {
               var21.bedrockBoneList.add(var19);
            }
         }
      }

      return var2;
   }

   public static final class BedrockBone {
      public int count;
      public String text;
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public float value5;
      public float value6;
      public boolean enabled;
      public final List<BedrockModel.BedrockCube> bedrockCubeList;
      public final List<BedrockModel.BedrockBone> bedrockBoneList;
      public static final int TEXT_1 = 16777215;

      public BedrockBone() {
         this.count = TEXT_1;
         this.text = "";
         this.bedrockCubeList = new ArrayList<>();
         this.bedrockBoneList = new ArrayList<>();
      }
   }

   public record BedrockUvRect(float u, float v, float width, float height) {
      public float getU() {
         return this.u;
      }

      public float getV() {
         return this.v;
      }
   }

   public record BedrockCuboid(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
      public float centerZ() {
         return (this.minZ + this.maxZ) * 0.5F;
      }

      public float centerY() {
         return (this.minY + this.maxY) * 0.5F;
      }

      public float largestSize() {
         return Math.max(this.maxX - this.minX, Math.max(this.maxY - this.minY, this.maxZ - this.minZ));
      }

      public float centerX() {
         return (this.minX + this.maxX) * 0.5F;
      }
   }

   public static final class BedrockCube {
      public float value7;
      public float value8;
      public float value9;
      public float value10;
      public float value11;
      public float value12;
      public float value13;
      public float value14;
      public float value15;
      public float value16;
      public float value17;
      public float value18;
      public float value19;
      public float value20;
      public float value21;
      public float value22;
      public float value23;
      public boolean enabled2;
      public final Map<String, BedrockModel.BedrockUvRect> map = new LinkedHashMap<>();
   }
}
