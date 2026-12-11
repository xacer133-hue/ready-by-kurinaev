package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class StaffTracker extends HudElementBase {
   private final StaffList staffList = new StaffList();
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final Map<StaffList.StaffMemberEntry, CategoryAnimation[]> map;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private static final String STAFFLIST = "StaffList";
   private static final float TEXT_1 = 1720.0F;
   private static final float TEXT_2 = 645.0F;
   private static final float TEXT_3 = 120.0F;
   private static final float TEXT_4 = 35.0F;
   private static final float TEXT_5 = 15.0F;
   private static final float TEXT_6 = 15.0F;
   private static final float TEXT_7 = 10.0F;
   private static final String PERSONAL = "Персонал";
   private static final float TEXT_8 = 0.001F;
   private static final float TEXT_9 = 13.0F;
   private static final float TEXT_10 = 13.0F;
   private static final float TEXT_11 = 13.0F;
   private static final float TEXT_12 = 100.0F;
   private static final float TEXT_13 = 50.0F;
   private static final float TEXT_14 = 255.0F;
   private static final float TEXT_15 = 12.0F;
   private static final float TEXT_16 = 33.0F;
   private static final float TEXT_17 = 10.0F;
   private static final float TEXT_18 = 0.01F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.5F;
   private static final double TEXT_21 = 700.0;
   private static final float TEXT_22 = 0.55F;
   private static final float TEXT_23 = 10.0F;
   private static final float TEXT_24 = 33.0F;
   private static final float TEXT_25 = 20.0F;
   private static final float TEXT_26 = 1.4F;
   private static final String O = "O";
   private static final float TEXT_27 = 10.0F;
   private static final float TEXT_28 = 8.0F;
   private static final String STAFFLIST2 = "StaffList";
   private static final float TEXT_29 = 32.0F;
   private static final float TEXT_30 = 9.0F;
   private static final float TEXT_31 = -10.0F;
   private static final float TEXT_32 = 36.0F;
   private static final float TEXT_33 = 255.0F;
   private static final float TEXT_34 = 10.0F;
   private static final float TEXT_35 = 2.5F;
   private static final float TEXT_36 = 10.0F;
   private static final float TEXT_37 = 13.0F;
   private static final float TEXT_38 = 2.5F;
   private static final float TEXT_39 = 10.0F;
   private static final float TEXT_40 = 13.0F;
   private static final float TEXT_41 = 2.5F;
   private static final float TEXT_42 = 36.0F;
   private static final float TEXT_43 = 15.0F;
   private static final float TEXT_44 = -10.0F;
   private static final float TEXT_45 = 15.0F;
   private static final float TEXT_46 = 15.0F;

   public StaffTracker() {
      super(STAFFLIST, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
      this.animation = new CategoryAnimation(0.0F, TEXT_5);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_7);
      this.map = new HashMap<>();
      this.eventListener = var1 -> this.staffList.updateStaff();
      this.eventListener2 = this::onRender;
   }

   private List<StaffList.StaffMemberEntry> getStaffMembers() {
      return this.staffList.getStaffMemberEntryList();
   }

   public void onRender(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(PERSONAL)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         List var2 = this.getStaffMembers();
         boolean var3 = mc.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.animation3.setTargetValue(var3 ? 1.0F : 0.0F);
         if (!var3 && this.animation3.getValue() <= TEXT_8) {
            this.map.clear();
            this.setValue3(0.0F);
            this.setValue4(0.0F);
         } else {
            float var4 = this.getValue();
            float var5 = this.getLayoutY();
            float var6 = 0.0F;
            float var7 = 0.0F;
            float var8 = 0.0F;

            for (StaffList.StaffMemberEntry var10 : (Iterable<StaffList.StaffMemberEntry>) (Iterable) var2) {
               var6 = Math.max(var6, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.getText(), TEXT_9, 0.0F));
               var7 = Math.max(var7, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.getLabel().getString(), TEXT_10, 0.0F));
               var8 = Math.max(var8, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.getStaffDisplayMode().getText22(), TEXT_11, 0.0F));
            }

            float var23 = Math.max(TEXT_12, var6 + var7 + var8 + TEXT_13);
            this.animation.setTargetValue(var23);
            RenderContext.setValue(TEXT_14 * this.animation3.getValue());
            this.drawBackground();
            Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());

            try {
               Render2D.drawRect(var4, var5, this.animation.getValue(), this.animation2.getValue(), TEXT_15);
               float var24 = Math.clamp((this.animation2.getValue() - TEXT_16) / TEXT_17, 0.0F, 1.0F);
               if (var24 > TEXT_18) {
                  int var11 = ColorHelper.withAlpha(
                     ColorHelper.mixColors(
                        ThemeManager.getThemeColor2(ThemeColor.MAIN),
                        ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO),
                        TEXT_19 + TEXT_20 * (float)Math.sin(System.currentTimeMillis() / TEXT_21)
                     ),
                     TEXT_22 * var24
                  );
                  int var12 = ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), 0.0F);
                  Render2D.drawRoundedRectInternal(
                     var4 + TEXT_23, var5 + TEXT_24, this.animation.getValue() - TEXT_25, TEXT_26, new Vector4f(0.0F), new Vector4i(var12, var11, var11, var12)
                  );
               }

               Render2D.drawText(
                  Fonts.getIconFontPacket(), O, var4 + TEXT_27, var5 + TEXT_28, 16, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
               Render2D.drawText(
                  Fonts.getMediumFontPacket(), STAFFLIST2, var4 + TEXT_29, var5 + TEXT_30, 14, ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               );
               ArrayList var25 = new ArrayList();

               for (int var26 = 0; var26 < var2.size(); var26++) {
                  StaffList.StaffMemberEntry var13 = (StaffList.StaffMemberEntry)var2.get(var26);
                  int var14 = var26;
                  CategoryAnimation[] var15 = this.map
                     .computeIfAbsent(
                        var13,
                        var1x -> new CategoryAnimation[]{
                           new CategoryAnimation(0.0F, TEXT_43), new CategoryAnimation(TEXT_44, TEXT_45), new CategoryAnimation(var14 * 20, TEXT_46)
                        }
                     );
                  var15[0].setTargetValue(1.0F);
                  var15[1].setTargetValue(0.0F);
                  float var16 = var26 * 20;
                  var15[2].setTargetValue(var16);
               }

               for (Entry var29 : this.map.entrySet()) {
                  if (!var2.contains(var29.getKey())) {
                     CategoryAnimation[] var31 = (CategoryAnimation[])var29.getValue();
                     var31[0].setTargetValue(0.0F);
                     var31[1].setTargetValue(TEXT_31);
                     if (var31[0].isFinished() && var31[1].isFinished()) {
                        var25.add((StaffList.StaffMemberEntry)var29.getKey());
                     }
                  }
               }

               var25.forEach(this.map::remove);

               for (Entry var30 : this.map.entrySet()) {
                  StaffList.StaffMemberEntry var32 = (StaffList.StaffMemberEntry)var30.getKey();
                  CategoryAnimation[] var33 = (CategoryAnimation[])var30.getValue();
                  float var34 = var33[0].getValue();
                  if (!(var34 <= 0.0F) || !var33[0].isFinished()) {
                     float var17 = var5 + TEXT_32 + var33[2].getValue();
                     String var18 = var32.getText();
                     float var19 = var33[1].getValue();
                     RenderContext.setValue(var34 * TEXT_33);
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var32.getLabel(),
                        var4 + TEXT_34,
                        var17 + TEXT_35 + var19,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var18,
                        var4 + TEXT_36 + Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var32.getLabel().getString() + "", TEXT_37, 0.0F),
                        var17 + TEXT_38 + var19,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var32.getStaffDisplayMode().getText22(),
                        var4 + this.animation.getValue() - TEXT_39 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var32.getStaffDisplayMode().getText22(), TEXT_40, 0.0F),
                        var17 + TEXT_41 + var19,
                        13,
                        var32.getStaffDisplayMode().count4
                     );
                     RenderContext.resetValue();
                  }
               }
            } finally {
               Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
               RenderContext.resetValue();
               this.endBatch();
            }

            this.animation2.setTargetValue(var2.isEmpty() ? TEXT_42 : 36 + var2.size() * 20 + 7);
            this.setValue3(this.animation.getValue());
            this.setValue4(this.animation2.getValue());
         }
      }
   }

   public enum StaffDisplayMode {
      NONE("Active", "W", 195, 195, 195),
      VANISH("Spec", "i", 255, 95, 95),
      SPECTATOR("GM3", "d", 255, 190, 80);

      public final String text;
      public final String text2;
      public final int count;
      public final int count2;
      public final int count3;
      public final int count4;

      StaffDisplayMode(String var3, String var4, int var5, int var6, int var7) {
         this.text = var3;
         this.text2 = var4;
         this.count = var5;
         this.count2 = var6;
         this.count3 = var7;
         this.count4 = ColorHelper.packRgb(var5, var6, var7);
      }

      public String getText22() {
         return this.text;
      }

      public String getText2() {
         return this.text2;
      }

      public int getCount4() {
         return this.count4;
      }

      public int getCount() {
         return this.count;
      }

      public int getCount2() {
         return this.count2;
      }

      public int getCount3() {
         return this.count3;
      }
   }
}
