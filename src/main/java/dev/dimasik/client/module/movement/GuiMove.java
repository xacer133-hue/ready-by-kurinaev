package dev.dimasik.client.module.movement;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.ui.screen.Screen_7;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;

public class GuiMove extends Module {
   private final MultiChoiceSetting obkhod;
   private final MultiChoiceSetting modeSvapov;
   private final SliderSetting ticksOstanovki;
   private boolean enabled3;
   private final Set<Object> objectSet;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String GUIMOVE = "GuiMove";
   private static final String SVOBODNOE_PEREMESCHENIE_GUISHKAKH = "Свободное перемещение в гуишках";
   private static final String OBKHOD = "Обход";
   private static final String NIKAKOY = "Никакой";
   private static final String GRIM = "Grim";
   private static final String MODE_SVAPOV = "Режим свапов";
   private static final String REYDZHOVYY = "Рейджовый";
   private static final String LEGITNYY = "Легитный";
   private static final String TICKS_OSTANOVKI = "Тики остановки";
   private static final float TEXT_12 = 4.0F;
   private static final float TEXT_22 = 20.0F;
   private static final String LEGITNYY2 = "Легитный";

   public boolean isActive() {
      return this.enabled3 || !this.objectSet.isEmpty();
   }

   @Generated
   public Set<Object> getObjectSet() {
      return this.objectSet;
   }

   public void onPlayerTick(PlayerTickEvent var1) {
      KeyMapping[] var2 = new KeyMapping[]{
         mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft, mc.options.keyRight, mc.options.keyJump
      };
      if (mc.gui.screen() instanceof Screen_7) {
         for (KeyMapping var11 : var2) {
            var11.setDown(false);
         }
      } else if (!this.isActive() && !(mc.gui.screen() instanceof ChatScreen) && !(mc.gui.screen() instanceof SignEditScreen)) {
         for (KeyMapping var6 : var2) {
            boolean var7 = InputConstants.isKeyDown(mc.getWindow(), var6.key.getValue());
            var6.setDown(var7);
         }
      }
   }

   @Generated
   public MultiChoiceSetting getModeSvapov() {
      return this.modeSvapov;
   }

   @Generated
   public SliderSetting getTicksOstanovki() {
      return this.ticksOstanovki;
   }

   public GuiMove() {
      super(GUIMOVE, SVOBODNOE_PEREMESCHENIE_GUISHKAKH, Category.MOVEMENT);
      this.obkhod = new MultiChoiceSetting(OBKHOD, new ModuleOption(NIKAKOY), new ModuleOption(GRIM));
      this.modeSvapov = new MultiChoiceSetting(MODE_SVAPOV, new ModuleOption(REYDZHOVYY), new ModuleOption(LEGITNYY));
      this.ticksOstanovki = new SliderSetting(TICKS_OSTANOVKI, TEXT_12, 0.0F, TEXT_22).setValue4(1.0F).visibleWhen(() -> this.modeSvapov.matchesOption(LEGITNYY2));
      this.enabled3 = false;
      this.objectSet = Collections.newSetFromMap(new IdentityHashMap<>());
      this.eventListener = this::onPlayerTick;
      this.addSettings(this.obkhod, this.modeSvapov, this.ticksOstanovki);
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener() {
      return this.eventListener;
   }

   public void remove(Object var1) {
      if (var1 != null) {
         this.objectSet.remove(var1);
      }
   }

   public void addScreen(Object var1) {
      if (var1 != null) {
         this.objectSet.add(var1);
      }
   }

   @Generated
   public MultiChoiceSetting getObkhod() {
      return this.obkhod;
   }

   @Generated
   public void setEnabled3(boolean var1) {
      this.enabled3 = var1;
   }
}
