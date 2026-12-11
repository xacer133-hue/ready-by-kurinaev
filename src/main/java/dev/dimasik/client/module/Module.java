package dev.dimasik.client.module;

import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.PositionSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.setting.impl.StringSetting;
import dev.dimasik.client.system.Translator;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.NotificationManager;
import dev.dimasik.client.system.ConfigLoadingState;
import dev.dimasik.client.system.NotificationType;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.CategoryAnimation;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.joml.Vector2f;

public class Module implements MinecraftAccess {
   private final ArrayList<Setting<?>> settingList = new ArrayList<>();
   private final Consumer<Throwable> consumer = Throwable::printStackTrace;
   private final KeyBind keyBind = new KeyBind(KeybindMode.TOGGLE, -1);
   private final CategoryAnimation animation;
   private final String text;
   private final String text2;
   private final Category category;
   public boolean enabled;
   private boolean enabled2;
   private static final float TEXT_1 = 15.0F;
   private static final String MODULE = "Модуль ";
   private static final String ENABLED = " включён";
   private static final String H = "H";
   private static final String MODULE2 = "Модуль ";
   private static final String DISABLED = " выключен";
   private static final String I = "I";
   private static final String STATE = "State";
   private static final String FAVORITE = "Favorite";
   private static final String KEY = "Key";
   private static final String TYPE = "Type";
   private static final String TEXT_2 = ":";
   private static final String SETTINGS = "Settings";
   private static final String STATE2 = "State";
   private static final String STATE3 = "State";
   private static final String FAVORITE2 = "Favorite";
   private static final String FAVORITE3 = "Favorite";
   private static final String KEY2 = "Key";
   private static final String KEY3 = "Key";
   private static final String TYPE2 = "Type";
   private static final String TYPE3 = "Type";
   private static final String SETTINGS2 = "Settings";
   private static final String SETTINGS3 = "Settings";
   private static final String TEXT_3 = ":";
   private static final String TEXT_4 = ":";

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   public void disable() {
      this.enabled = false;

      try {
         this.onDisable();
      } catch (Throwable var2) {
         this.consumer.accept(var2);
      }

      DimasikClient.getDimasikClient().getEventBus().unregister(this);
      if (!ConfigLoadingState.isLoading() && mc.level != null && mc.player != null) {
         MutableComponent var1 = Component.empty()
            .append(Component.literal(Translator.translate(MODULE2)))
            .append(Component.literal(this.text))
            .append(Component.literal(Translator.translate(DISABLED)));
         NotificationManager.addNotification(I, var1, -1, NotificationType.MODULES);
         ClientSounds.setEnabled4(false);
      }
   }

   public void onEnable() {
   }

   @Generated
   public KeyBind getKeyBind() {
      return this.keyBind;
   }

   @Generated
   public ArrayList<Setting<?>> getSettingList() {
      return this.settingList;
   }

   public void toggleFavorite() {
      this.enabled2 = !this.enabled2;
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      var1.addProperty(STATE, this.enabled);
      var1.addProperty(FAVORITE, this.enabled2);
      var1.addProperty(KEY, this.keyBind.getKey());
      var1.addProperty(TYPE, this.keyBind.getMode().getName());

      for (Setting var4 : this.settingList) {
         if (var4 instanceof CheckboxSetting var5) {
            var2.addProperty(var5.getName(), var5.getValue());
            var2.addProperty(var5.getName() + "", var5.getKeyBind().getKey());
         } else if (var4 instanceof ColorSetting var6) {
            var2.addProperty(var6.getName(), var6.getValue());
         } else if (var4 instanceof SliderSetting var7) {
            var2.addProperty(var7.getName(), Math.clamp(var7.getValue(), var7.getOffsetX(), var7.getSliderValue()));
         } else if (var4 instanceof ModeSetting var8) {
            var2.addProperty(var8.getName(), var8.getValue());
         } else if (var4 instanceof IntegerSetting var9) {
            var2.addProperty(var9.getName(), var9.getValue());
         } else if (var4 instanceof PositionSetting var10) {
            var2.addProperty(var10.getName(), "" + var10.getValue().x + var10.getValue().y);
         } else if (var4 instanceof MultiChoiceSetting var11) {
            JsonObject var17 = new JsonObject();
            var2.addProperty(var11.getName(), var11.getModuleOption().getText());

            for (ModuleOption var19 : var11.getValue()) {
               var17.addProperty(var19.getText(), var19.getKeyBind().getKey());
            }

            var2.add(var11.getName() + "", var17);
         } else if (var4 instanceof ItemListSetting var12) {
            JsonObject var13 = new JsonObject();
            StringBuilder var14 = new StringBuilder();

            for (ModuleOption var16 : var12.getValue()) {
               var13.addProperty(var16.getText(), var16.getKeyBind().getKey());
               if (var16.getEnabled()) {
                  var14.append(var16.getText());
                  if (var16 != var12.getValue().getLast()) {
                     var14.append(TEXT_2);
                  }
               }
            }

            var2.addProperty(var12.getName(), var14.toString());
            var2.add(var12.getName() + "", var13);
         }
      }

      var1.add(SETTINGS, var2);
      return var1;
   }

   @Generated
   public CategoryAnimation getAnimation() {
      return this.animation;
   }

   public List<Setting<?>> getSettings() {
      return this.settingList;
   }

   @Generated
   public Category getCategory() {
      return this.category;
   }

   @Generated
   public boolean isFavorite() {
      return this.enabled2;
   }

   public void onDisable() {
   }

   public void setFavorite(boolean var1) {
      this.enabled2 = var1;
   }

   @Generated
   public Consumer<Throwable> getErrorHandler() {
      return this.consumer;
   }

   public void toggle() {
      if (this.enabled) {
         this.disable();
      } else {
         this.enable();
      }
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public void fromJson(JsonObject var1) {
      if (var1 != null) {
         if (var1.has(STATE2) && this.enabled != var1.get(STATE3).getAsBoolean()) {
            this.toggle();
         }

         if (var1.has(FAVORITE2)) {
            this.enabled2 = var1.get(FAVORITE3).getAsBoolean();
         }

         if (var1.has(KEY2)) {
            this.keyBind.setKey(var1.get(KEY3).getAsInt());
         } else {
            this.keyBind.setKey(-1);
         }

         if (var1.has(TYPE2)) {
            this.keyBind.setMode(KeybindMode.fromName(var1.get(TYPE3).getAsString()));
         }

         if (var1.has(SETTINGS2)) {
            JsonObject var2 = var1.getAsJsonObject(SETTINGS3);

            for (Setting var4 : this.settingList) {
               if (!(var4 instanceof StringSetting) && var2.has(var4.getName())) {
                  try {
                     switch (var4) {
                        case CheckboxSetting var7:
                           var7.setValue(var2.get(var4.getName()).getAsBoolean());
                           var7.getKeyBind().setKey(-1);
                           if (var2.has(var7.getName() + "")) {
                              var7.getKeyBind().setKey(var2.get(var7.getName() + "").getAsInt());
                           }
                           break;
                        case ColorSetting var8:
                           var8.setValue(var2.get(var4.getName()).getAsInt());
                           break;
                        case SliderSetting var9:
                           var9.setValue3(var2.get(var9.getName()).getAsFloat());
                           break;
                        case ModeSetting var10:
                           var10.setValue(var2.get(var4.getName()).getAsString());
                           break;
                        case IntegerSetting var11:
                           var11.setValue(var2.get(var4.getName()).getAsInt());
                           break;
                        case PositionSetting var12:
                           String[] var23 = var2.get(var4.getName()).getAsString().split(TEXT_3);
                           Vector2f var25 = new Vector2f(Float.parseFloat(var23[0]), Float.parseFloat(var23[1]));
                           var12.setValue(var25);
                           break;
                        case MultiChoiceSetting var13:
                           String var24 = var2.get(var4.getName()).getAsString();

                           for (ModuleOption var29 : var13.getValue()) {
                              var29.getKeyBind().setKey(-1);
                           }

                           var13.handleMessage(var24);
                           if (var2.has(var13.getName() + "")) {
                              JsonObject var27 = var2.getAsJsonObject(var13.getName() + "");

                              for (ModuleOption var32 : var13.getValue()) {
                                 if (var27.has(var32.getText())) {
                                    var32.getKeyBind().setKey(var27.get(var32.getText()).getAsInt());
                                 }
                              }
                           }
                           break;
                        case ItemListSetting var14:
                           String[] var15 = var2.get(var4.getName()).getAsString().split(TEXT_4);

                           for (ModuleOption var17 : var14.getValue()) {
                              var17.setEnabled(false);
                              var17.getKeyBind().setKey(-1);

                              for (String var21 : var15) {
                                 if (var17.getText().equals(var21)) {
                                    var17.setEnabled(true);
                                 }
                              }
                           }

                           if (var2.has(var14.getName() + "")) {
                              JsonObject var28 = var2.getAsJsonObject(var14.getName() + "");

                              for (ModuleOption var33 : var14.getValue()) {
                                 if (var28.has(var33.getText())) {
                                    var33.getKeyBind().setKey(var28.get(var33.getText()).getAsInt());
                                 }
                              }
                           }
                           continue;
                        default:
                     }
                  } catch (Exception var22) {
                     System.out.println(var22.getMessage());
                  }
               }
            }
         }
      }
   }

   public void enable() {
      this.enabled = true;

      try {
         this.onEnable();
      } catch (Throwable var2) {
         this.consumer.accept(var2);
      }

      DimasikClient.getDimasikClient().getEventBus().registerListener(this);
      if (!ConfigLoadingState.isLoading() && mc.level != null && mc.player != null) {
         MutableComponent var1 = Component.empty()
            .append(Component.literal(Translator.translate(MODULE)))
            .append(Component.literal(this.text))
            .append(Component.literal(Translator.translate(ENABLED)));
         NotificationManager.addNotification(H, var1, -1, NotificationType.MODULES);
         ClientSounds.setEnabled4(true);
      }
   }

   @Generated
   public String getName() {
      return this.text;
   }

   public Module(String var1, String var2, Category var3) {
      this.animation = new CategoryAnimation(0.0F, TEXT_1);
      this.enabled = false;
      this.enabled2 = false;
      this.text = var1;
      this.text2 = var2;
      this.category = var3;
   }

   @Generated
   public String getDescription() {
      return this.text2;
   }

   public void addSettings(Setting<?>... var1) {
      this.settingList.addAll(List.of(var1));
   }
}
