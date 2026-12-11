package dev.dimasik.client.system;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class MsdfFontData {
   private MsdfFontData.MsdfMetrics atlas;
   private MsdfFontData.MsdfFontMetrics metrics;
   private List<MsdfFontData.MsdfGlyph> glyphs;
   @SerializedName("kerning")
   private List<MsdfFontData.MsdfGlyphRange> kernings;

   public List<MsdfFontData.MsdfGlyph> getGlyphs() {
      return this.glyphs;
   }

   public List<MsdfFontData.MsdfGlyphRange> getKernings() {
      return this.kernings;
   }

   public MsdfFontData.MsdfFontMetrics getMetrics() {
      return this.metrics;
   }

   public MsdfFontData.MsdfMetrics getAtlas() {
      return this.atlas;
   }

   public static final class MsdfGlyphRange {
      @SerializedName("unicode1")
      public int leftChar;
      @SerializedName("unicode2")
      public int rightChar;
      public float advance;

      public int getRightChar() {
         return this.rightChar;
      }

      public float getAdvance() {
         return this.advance;
      }

      public int getLeftChar() {
         return this.leftChar;
      }
   }

   public static final class MsdfGlyphBounds {
      public float left;
      public float top;
      public float right;
      public float bottom;

      public float getBottom() {
         return this.bottom;
      }

      public float getTop() {
         return this.top;
      }

      public float getRight() {
         return this.right;
      }

      public float getLeft() {
         return this.left;
      }
   }

   public static final class MsdfGlyph {
      public int unicode;
      public float advance;
      public MsdfFontData.MsdfGlyphBounds planeBounds;
      public MsdfFontData.MsdfGlyphBounds atlasBounds;

      public int getUnicode() {
         return this.unicode;
      }

      public float getAdvance2() {
         return this.advance;
      }

      public MsdfFontData.MsdfGlyphBounds getPlaneBounds() {
         return this.planeBounds;
      }

      public MsdfFontData.MsdfGlyphBounds getAtlasBounds() {
         return this.atlasBounds;
      }
   }

   public static final class MsdfMetrics {
      @SerializedName("distanceRange")
      public float range;
      public float width;
      public float height;

      public float getHeight() {
         return this.height;
      }

      public float getRange() {
         return this.range;
      }

      public float getWidth() {
         return this.width;
      }
   }

   public static final class MsdfFontMetrics {
      public float lineHeight;
      public float ascender;
      public float descender;

      public float getLineHeight() {
         return this.lineHeight;
      }

      public float getDescender() {
         return this.descender;
      }

      public float getAscender() {
         return this.ascender;
      }

      public float getBaselineHeight() {
         return this.lineHeight + this.descender;
      }
   }
}
