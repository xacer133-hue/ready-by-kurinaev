package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;

public final class BitmapFont implements MinecraftAccess {
   private final String text2;
   private final AbstractTexture abstractTexture;
   private final MsdfFontData.MsdfMetrics msdfMetrics;
   private final MsdfFontData.MsdfFontMetrics msdfFontMetrics;
   private final Map<Integer, IconGlyph> map;
   private final Map<Integer, Map<Integer, Float>> map2;
   private static final float TEXT_3 = 255.0F;
   private static final float TEXT_4 = 255.0F;
   private static final float TEXT_5 = 255.0F;
   private static final float value = Float.MAX_VALUE;
   private static final float value2 = -Float.MAX_VALUE;

   private BitmapFont(
      String var1,
      AbstractTexture var2,
      MsdfFontData.MsdfMetrics var3,
      MsdfFontData.MsdfFontMetrics var4,
      Map<Integer, IconGlyph> var5,
      Map<Integer, Map<Integer, Float>> var6
   ) {
      this.text2 = var1;
      this.abstractTexture = var2;
      this.msdfMetrics = var3;
      this.msdfFontMetrics = var4;
      this.map = var5;
      this.map2 = var6;
   }

   @Generated
   public AbstractTexture getAbstractTexture() {
      return this.abstractTexture;
   }

   @Generated
   public String getText2() {
      return this.text2;
   }

   public void drawString(VertexConsumer var1, String var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      int var9 = -1;

      for (int var10 = 0; var10 < var2.length(); var10++) {
         char var11 = var2.charAt(var10);
         String var12 = RankRegistry.getName(var11);
         if (var12 != null) {
            float var19 = (var8 >> 24 & 0xFF) / TEXT_3;

            for (int var20 = 0; var20 < var12.length(); var20++) {
               char var15 = var12.charAt(var20);
               IconGlyph var16 = this.map.get(Integer.valueOf(var15));
               if (var16 != null) {
                  Map var17 = this.map2.get(var9);
                  if (var17 != null) {
                     var6 += ((Float)var17.getOrDefault(Integer.valueOf(var15), 0.0F)) * var3;
                  }

                  int var18 = RankRegistry.getRankColor(var11, var20, var12.length(), var19, var8);
                  var6 += var16.drawIcon(var1, var3, var6, var7, var18) + var4 + var5;
                  var9 = var15;
               }
            }
         } else {
            IconGlyph var13 = this.map.get(Integer.valueOf(var11));
            if (var13 != null) {
               Map var14 = this.map2.get(var9);
               if (var14 != null) {
                  var6 += ((Float)var14.getOrDefault(Integer.valueOf(var11), 0.0F)) * var3;
               }

               var6 += var13.drawIcon(var1, var3, var6, var7, var8) + var4 + var5;
               var9 = var11;
            }
         }
      }
   }

   public void drawText(VertexConsumer var1, String var2, float var3, float var4, int var5, float var6, float var7, float var8, int var9) {
      int var10 = -1;

      for (int var11 = 0; var11 < var2.length(); var11++) {
         char var12 = var2.charAt(var11);
         String var13 = RankRegistry.getName(var12);
         if (var13 != null) {
            float var20 = (var9 >> 24 & 0xFF) / TEXT_4;

            for (int var21 = 0; var21 < var13.length(); var21++) {
               char var16 = var13.charAt(var21);
               IconGlyph var17 = this.map.get(Integer.valueOf(var16));
               if (var17 != null) {
                  Map var18 = this.map2.get(var10);
                  if (var18 != null) {
                     var7 += ((Number)var18.getOrDefault(Integer.valueOf(var16), 0.0F)).floatValue() * var3;
                  }

                  int var19 = RankRegistry.getRankColor(var12, var21, var13.length(), var20, var9);
                  var7 += var17.draw(var1, var3, var4, var5, var7, var8, var19) + var6;
                  var10 = var16;
               }
            }
         } else {
            IconGlyph var14 = this.map.get(Integer.valueOf(var12));
            if (var14 != null) {
               Map var15 = this.map2.get(var10);
               if (var15 != null) {
                  var7 += ((Number)var15.getOrDefault(Integer.valueOf(var12), 0.0F)).floatValue() * var3;
               }

               var7 += var14.draw(var1, var3, var4, var5, var7, var8, var9) + var6;
               var10 = var12;
            }
         }
      }
   }

   @Generated
   public MsdfFontData.MsdfMetrics getMsdfMetrics() {
      return this.msdfMetrics;
   }

   public float getGlyphWidth(int var1, float var2) {
      IconGlyph var3 = this.map.get(var1);
      return var3 == null ? 0.0F : var3.getScaledWidth(var2);
   }

   @Generated
   public MsdfFontData.MsdfFontMetrics getMsdfFontMetrics() {
      return this.msdfFontMetrics;
   }

   public Vector4f getGlyphUv(int var1) {
      IconGlyph var2 = this.map.get(var1);
      return var2 == null ? null : var2.getBounds();
   }

   public float measureWidth(String var1, float var2, float var3, float var4) {
      int var5 = -1;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < var1.length(); var7++) {
         char var8 = var1.charAt(var7);
         if (var8 == 167 && var7 + 1 < var1.length()) {
            var7++;
         } else {
            String var9 = RankRegistry.getName(var8);
            if (var9 != null) {
               for (int var14 = 0; var14 < var9.length(); var14++) {
                  char var15 = var9.charAt(var14);
                  IconGlyph var12 = this.map.get(Integer.valueOf(var15));
                  if (var12 != null) {
                     Map var13 = this.map2.get(var5);
                     if (var13 != null) {
                        var6 += ((Float)var13.getOrDefault(Integer.valueOf(var15), 0.0F)) * var2;
                     }

                     var6 += var12.scaleValue(var2) * var4 + var3;
                     var5 = var15;
                  }
               }
            } else {
               IconGlyph var10 = this.map.get(Integer.valueOf(var8));
               if (var10 != null) {
                  Map var11 = this.map2.get(var5);
                  if (var11 != null) {
                     var6 += ((Float)var11.getOrDefault(Integer.valueOf(var8), 0.0F)) * var2;
                  }

                  var6 += var10.scaleValue(var2) * var4 + var3;
                  var5 = var8;
               }
            }
         }
      }

      return var6;
   }

   public float getWidth(String var1, float var2) {
      float var3 = this.msdfFontMetrics.getBaselineHeight() * var2;
      float var4 = value;
      float var5 = value2;

      for (int var6 = 0; var6 < var1.length(); var6++) {
         IconGlyph var7 = this.map.get(Integer.valueOf(var1.charAt(var6)));
         if (var7 != null && !(var7.getValue8() <= 0.0F)) {
            float var8 = var3 - var7.getValue6() * var2;
            var4 = Math.min(var4, var8);
            var5 = Math.max(var5, var8 + var7.getValue8() * var2);
         }
      }

      return var4 > var5 ? var3 : (var4 + var5) / 2.0F;
   }

   public void drawText(
      VertexConsumer var1, String var2, float var3, float var4, int var5, float var6, float var7, float var8, int var9, float var10, float var11
   ) {
      int var12 = -1;

      for (int var13 = 0; var13 < var2.length(); var13++) {
         char var14 = var2.charAt(var13);
         String var15 = RankRegistry.getName(var14);
         if (var15 != null) {
            float var22 = (var9 >> 24 & 0xFF) / TEXT_5;

            for (int var23 = 0; var23 < var15.length(); var23++) {
               char var18 = var15.charAt(var23);
               IconGlyph var19 = this.map.get(Integer.valueOf(var18));
               if (var19 != null) {
                  Map var20 = this.map2.get(var12);
                  if (var20 != null) {
                     var7 += ((Number)var20.getOrDefault(Integer.valueOf(var18), 0.0F)).floatValue() * var3;
                  }

                  int var21 = RankRegistry.getRankColor(var14, var23, var15.length(), var22, var9);
                  var7 += var19.draw(var1, var3, var4, var5, var7, var8, var21, var10, var11) + var6;
                  var12 = var18;
               }
            }
         } else {
            IconGlyph var16 = this.map.get(Integer.valueOf(var14));
            if (var16 != null) {
               Map var17 = this.map2.get(var12);
               if (var17 != null) {
                  var7 += ((Number)var17.getOrDefault(Integer.valueOf(var14), 0.0F)).floatValue() * var3;
               }

               var7 += var16.draw(var1, var3, var4, var5, var7, var8, var9, var10, var11) + var6;
               var12 = var14;
            }
         }
      }
   }

   public float getBaseline(float var1) {
      return this.msdfFontMetrics.getBaselineHeight() * var1 - this.getAscender(var1) / 2.0F;
   }

   public float getTextWidth(String var1, float var2, float var3) {
      return this.measureWidth(var1, var2, var3, 1.0F);
   }

   public float getAscender(float var1) {
      IconGlyph var2 = this.map.get(72);
      return (var2 != null ? var2.getValue6() : this.msdfFontMetrics.getAscender()) * var1;
   }

   public static BitmapFont.BitmapFontBuilder createBuilder() {
      return new BitmapFont.BitmapFontBuilder();
   }

   public static class BitmapFontBuilder {
      public String text;
      public Identifier identifier;
      public Identifier identifier2;
      public static final String TEXT_1 = "?";
      public static final String MEDIUM = "medium";
      public static final float TEXT_2 = -0.085F;

      public BitmapFont.BitmapFontBuilder withTexture(String var1) {
         this.identifier = IdentifierFactory.getFontIdentifier(var1.endsWith(".json") ? var1 : var1 + ".json");
         return this;
      }

      public BitmapFont load() {
         MsdfFontData var1 = ResourceJsonLoader.loadJson(this.identifier, MsdfFontData.class);
         AbstractTexture var2 = MinecraftAccess.mc.getTextureManager().getTexture(this.identifier2);
         if (var1 == null) {
            throw new RuntimeException(this.identifier.toString() + "");
         }

         float var3 = var1.getAtlas().getWidth();
         float var4 = var1.getAtlas().getHeight();
         Map var5 = var1.getGlyphs()
            .stream()
            .collect(Collectors.toMap(MsdfFontData.MsdfGlyph::getUnicode, var2x -> new IconGlyph(var2x, var3, var4)));
         HashMap var6 = new HashMap();
         var1.getKernings().forEach(var1x -> {
            Map var2x = (Map)var6.computeIfAbsent(var1x.getLeftChar(), var0x -> new HashMap());
            var2x.put(var1x.getRightChar(), var1x.getAdvance());
         });
         if (MEDIUM.equals(this.text)) {
            ((Map)var6.computeIfAbsent(75, var0 -> new HashMap<>())).put(101, TEXT_2);
         }

         return new BitmapFont(this.text, var2, var1.getAtlas(), var1.getMetrics(), var5, var6);
      }

      public BitmapFont.BitmapFontBuilder setTexture(String var1) {
         this.identifier2 = IdentifierFactory.getFontIdentifier(var1.endsWith(".png") ? var1 : var1 + ".png");
         return this;
      }

      public BitmapFont.BitmapFontBuilder setText(String var1) {
         this.text = var1;
         return this;
      }

      public BitmapFontBuilder() {
         this.text = TEXT_1;
      }
   }
}
