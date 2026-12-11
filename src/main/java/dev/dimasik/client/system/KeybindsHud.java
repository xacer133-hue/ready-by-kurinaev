package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.KeyBind;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class KeybindsHud extends HudElementBase {
   private final CategoryAnimation animation;
   private final CategoryAnimation animation2;
   private final CategoryAnimation animation3;
   private final Map<KeybindsHud.KeybindEntry, CategoryAnimation[]> map;
   private final List<KeybindsHud.KeybindEntry> keybindEntryList;
   private final List<KeybindsHud.KeybindHudEntry> keybindHudEntryList;
   private final Map<Module, Integer> map2;
   private List<Module> moduleList;
   private long time;
   private final EventListener<Render2DEvent> eventListener;
   private static final String KEYBINDS = "Keybinds";
   private static final float TEXT_1 = 239.0F;
   private static final float TEXT_2 = 820.0F;
   private static final float TEXT_3 = 120.0F;
   private static final float TEXT_4 = 35.0F;
   private static final float TEXT_5 = 15.0F;
   private static final float TEXT_6 = 15.0F;
   private static final float TEXT_7 = 10.0F;
   private static final long time2 = Long.MIN_VALUE;
   private static final String GORYACHIE_KLAVISHI = "Горячие клавиши";
   private static final float TEXT_8 = 0.001F;
   private static final float TEXT_9 = 13.0F;
   private static final float TEXT_10 = 13.0F;
   private static final float TEXT_11 = 13.0F;
   private static final float TEXT_12 = 110.0F;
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
   private static final String TEXT_27 = "@";
   private static final float TEXT_28 = 10.0F;
   private static final float TEXT_29 = 8.0F;
   private static final String KEYBINDS2 = "Keybinds";
   private static final float TEXT_30 = 32.0F;
   private static final float TEXT_31 = 9.0F;
   private static final float TEXT_32 = -10.0F;
   private static final float TEXT_33 = 36.0F;
   private static final float TEXT_34 = 255.0F;
   private static final float TEXT_35 = 32.0F;
   private static final float TEXT_36 = 2.5F;
   private static final float TEXT_37 = 10.0F;
   private static final float TEXT_38 = 13.0F;
   private static final float TEXT_39 = 2.5F;
   private static final float TEXT_40 = 10.0F;
   private static final float TEXT_41 = 3.0F;
   private static final float TEXT_42 = 36.0F;
   private static final float TEXT_43 = 15.0F;
   private static final float TEXT_44 = -10.0F;
   private static final float TEXT_45 = 15.0F;
   private static final float TEXT_46 = 15.0F;

   private List<KeybindsHud.KeybindEntry> getEntries() {
      ModuleManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
      long var2 = KeyBind.getRevision();
      boolean var4 = this.time != var2 || !this.moduleList.equals(var1);
      if (!var4) {
         for (Module var6 : var1) {
            if (this.map2.get(var6) != var6.getSettingList().size()) {
               var4 = true;
               break;
            }
         }
      }

      if (var4) {
         this.rebuild(var1, var2);
      }

      this.keybindEntryList.clear();

      for (KeybindsHud.KeybindHudEntry var8 : this.keybindHudEntryList) {
         if (var8.module().isEnabled() && (var8.setting() == null || var8.setting().getValue())) {
            this.keybindEntryList.add(var8.item());
         }
      }

      return this.keybindEntryList;
   }

   private void rebuild(List<Module> var1, long var2) {
      this.keybindHudEntryList.clear();
      this.map2.clear();
      this.moduleList = List.copyOf(var1);
      this.time = var2;

      for (Module var5 : var1) {
         this.map2.put(var5, var5.getSettingList().size());
         if (var5.getKeyBind().getKey() != -1) {
            this.keybindHudEntryList
               .add(
                  new KeybindsHud.KeybindHudEntry(
                     var5, null, new KeybindsHud.KeybindEntry(var5.getName() + "", var5.getName(), var5.getCategory().getIcon(), var5.getKeyBind().getKey())
                  )
               );
         }

         for (Setting var7 : var5.getSettingList()) {
            if (var7 instanceof CheckboxSetting var8) {
               int var9 = var8.getKeyBind().getKey();
               if (var9 >= 0) {
                  this.keybindHudEntryList
                     .add(
                        new KeybindsHud.KeybindHudEntry(
                           var5, var8, new KeybindsHud.KeybindEntry(var5.getName() + var8.getName(), var8.getName(), var5.getCategory().getIcon(), var9)
                        )
                     );
               }
            }
         }
      }
   }

   public KeybindsHud() {
      super(KEYBINDS, TEXT_1, TEXT_2, TEXT_3, TEXT_4);
      this.animation = new CategoryAnimation(0.0F, TEXT_5);
      this.animation2 = new CategoryAnimation(0.0F, TEXT_6);
      this.animation3 = new CategoryAnimation(0.0F, TEXT_7);
      this.map = new HashMap<>();
      this.keybindEntryList = new ArrayList<>();
      this.keybindHudEntryList = new ArrayList<>();
      this.map2 = new IdentityHashMap<>();
      this.moduleList = List.of();
      this.time = time2;
      this.eventListener = this::render;
   }

   public void render(Render2DEvent var1) {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(GORYACHIE_KLAVISHI)) {
         this.setValue3(0.0F);
         this.setValue4(0.0F);
      } else {
         List var2 = this.getEntries();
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

            for (Object var10_obj : var2) {
            KeybindsHud.KeybindEntry var10 = (KeybindsHud.KeybindEntry)var10_obj;
               var6 = Math.max(var6, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.name(), TEXT_9, 0.0F));
               var7 = Math.max(var7, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(KeyNames.getKeyName(var10.key()), TEXT_10, 0.0F));
               var8 = Math.max(var8, Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var10.icon(), TEXT_11, 0.0F));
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
                  Fonts.getIconFontPacket(), TEXT_27, var4 + TEXT_28, var5 + TEXT_29, 16, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
               Render2D.drawText(
                  Fonts.getMediumFontPacket(),
                  KEYBINDS2,
                  var4 + TEXT_30,
                  var5 + TEXT_31,
                  14,
                  ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
               );
               ArrayList var25 = new ArrayList();

               for (int var26 = 0; var26 < var2.size(); var26++) {
                  KeybindsHud.KeybindEntry var13 = (KeybindsHud.KeybindEntry)var2.get(var26);
                  int var14 = var26;
                  CategoryAnimation[] var15 = this.map
                     .computeIfAbsent(
                        var13,
                        var1x -> new CategoryAnimation[]{
                           new CategoryAnimation(0.0F, TEXT_43),
                           new CategoryAnimation(TEXT_44, TEXT_45),
                           new CategoryAnimation(var14 * 20, TEXT_46)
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
                     var31[1].setTargetValue(TEXT_32);
                     if (var31[0].isFinished() && var31[1].isFinished()) {
                        var25.add((KeybindsHud.KeybindEntry)var29.getKey());
                     }
                  }
               }

               var25.forEach(this.map::remove);

               for (Entry var30 : this.map.entrySet()) {
                  KeybindsHud.KeybindEntry var32 = (KeybindsHud.KeybindEntry)var30.getKey();
                  CategoryAnimation[] var33 = (CategoryAnimation[])var30.getValue();
                  float var34 = var33[0].getValue();
                  if (!(var34 <= 0.0F) || !var33[0].isFinished()) {
                     float var17 = var5 + TEXT_33 + var33[2].getValue();
                     String var18 = KeyNames.getKeyName(var32.key());
                     float var19 = var33[1].getValue();
                     RenderContext.setValue(var34 * TEXT_34);
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var32.name(),
                        var4 + TEXT_35,
                        var17 + TEXT_36 + var19,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getMediumFontPacket(),
                        var18,
                        var4 + this.animation.getValue() - TEXT_37 - Fonts.getMediumFontPacket().getBitmapFont().getTextWidth(var18, TEXT_38, 0.0F),
                        var17 + TEXT_39 + var19,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT)
                     );
                     Render2D.drawText(
                        Fonts.getIconFontPacket(),
                        var32.icon(),
                        var4 + TEXT_40,
                        var17 + TEXT_41 + var19,
                        13,
                        ThemeManager.getThemeColor2(ThemeColor.MAIN)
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

   private record KeybindEntry(String id, String name, String icon, int key) {
      public String getId() {
         return this.id;
      }
   }

   private record KeybindHudEntry(Module module, CheckboxSetting setting, KeybindsHud.KeybindEntry item) {
   }
}
