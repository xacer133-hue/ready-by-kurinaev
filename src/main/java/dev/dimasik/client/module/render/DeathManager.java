package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class DeathManager extends Module {
   private static final float TEXT_310 = 12.0F;
   private static final float TEXT_44 = 10.0F;
   private static final float TEXT_5 = 22.0F;
   private static final float TEXT_6 = 18.0F;
   private static final float TEXT_7 = 1.4F;
   private final SliderSetting timeHealth;
   private final CheckboxSetting players;
   private final CheckboxSetting mobs;
   private final List<DeathManager.DeathWaypoint> deathWaypointList;
   private final Set<Integer> integerSet;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private static final String DEATHMANAGER = "DeathManager";
   private static final String METKA_MESTE_SMERTI = "Метка на месте смерти";
   private static final String TIME_HEALTH = "Время жизни";
   private static final float TEXT_8 = 15000.0F;
   private static final float TEXT_9 = 2000.0F;
   private static final float TEXT_10 = 20000.0F;
   private static final float TEXT_11 = 100.0F;
   private static final String PLAYERS = "Игроки";
   private static final String MOBS = "Мобы";
   private static final String TEXT_12 = "%.1f, %.1f, %.1f";
   private static final double TEXT_13 = 0.15;
   private static final float TEXT_14 = 0.12F;
   private static final String DEAD = "DEAD";
   private static final String XYZ = "XYZ";
   private static final float TEXT_15 = 13.0F;
   private static final float TEXT_16 = 12.0F;
   private static final float TEXT_17 = 14.0F;
   private static final String I3 = "I";
   private static final float TEXT_18 = 7.0F;
   private static final float TEXT_19 = 10.0F;
   private static final float TEXT_20 = 8.0F;
   private static final float TEXT_21 = 116.0F;
   private static final float TEXT_22 = 20.0F;
   private static final float TEXT_23 = 51.4F;
   private static final float TEXT_24 = 4.0F;
   private static final float TEXT_25 = 255.0F;
   private static final float TEXT_26 = 12.0F;
   private static final double TEXT_27 = 255.0;
   private static final float TEXT_28 = 10.0F;
   private static final float TEXT_29 = 5.0F;
   private static final String I2 = "I";
   private static final float TEXT_30 = 7.0F;
   private static final float TEXT_31 = 10.0F;
   private static final float TEXT_32 = 22.0F;
   private static final float TEXT_33 = 0.5F;
   private static final float TEXT_34 = 0.5F;
   private static final double TEXT_35 = 700.0;
   private static final float TEXT_36 = 0.55F;
   private static final float TEXT_37 = 10.0F;
   private static final float TEXT_38 = 20.0F;
   private static final float TEXT_39 = 1.4F;
   private static final float TEXT_40 = 1.4F;
   private static final float TEXT_41 = 5.0F;
   private static final float TEXT_42 = 10.0F;
   private static final float TEXT_43 = 10.0F;

   @Override
   public void onDisable() {
      this.deathWaypointList.clear();
      this.integerSet.clear();
   }

   private void trackDeaths(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         if (this.players.getValue() || this.mobs.getValue()) {
            HashSet var2 = new HashSet();

            for (Entity var4 : mc.level.entitiesForRendering()) {
               if (var4 instanceof LivingEntity var5) {
                  var2.add(var5.getId());
                  boolean var6 = var5 instanceof Player;
                  if ((!var6 || this.players.getValue())
                     && (var6 || this.mobs.getValue())
                     && (!(var5.getHealth() > 0.0F) || !var5.isAlive())
                     && this.integerSet.add(var5.getId())
                     && this.deathWaypointList.size() < 35) {
                     Vec3 var7 = var5.position();
                     float var8 = var5.getBbHeight();
                     String var9 = var5.getDisplayName().getString();
                     String var10 = String.format(TEXT_12, var7.x, var7.y, var7.z);
                     this.deathWaypointList
                        .add(
                           new DeathManager.DeathWaypoint(var5.getId(), var7.add(0.0, var8 + TEXT_13, 0.0), var9, var10, Math.round(this.timeHealth.getValue()))
                        );
                  }
               }
            }

            for (DeathManager.DeathWaypoint var13 : this.deathWaypointList) {
               var2.add(var13.count);
            }

            this.integerSet.retainAll(var2);
            long var12 = System.currentTimeMillis();
            this.deathWaypointList.removeIf(var2x -> var12 - var2x.time >= var2x.time2);
         }
      } else {
         this.deathWaypointList.clear();
         this.integerSet.clear();
      }
   }

   public DeathManager() {
      super(DEATHMANAGER, METKA_MESTE_SMERTI, Category.RENDER);
      this.timeHealth = new SliderSetting(TIME_HEALTH, TEXT_8, TEXT_9, TEXT_10).setValue4(TEXT_11);
      this.players = new CheckboxSetting(PLAYERS, true);
      this.mobs = new CheckboxSetting(MOBS, false);
      this.deathWaypointList = new ArrayList<>();
      this.integerSet = new HashSet<>();
      this.eventListener = this::trackDeaths;
      this.eventListener2 = this::renderWaypoints;
      this.addSettings(this.timeHealth, this.players, this.mobs);
   }

   private void renderWaypoints(Render2DEvent var1) {
      if (!this.deathWaypointList.isEmpty() && var1.getGraphics() != null) {
         long var2 = System.currentTimeMillis();

         for (DeathManager.DeathWaypoint var5 : this.deathWaypointList) {
            float var6 = var5.getFade(var2);
            var6 *= var6;
            if (!(var6 <= TEXT_14)) {
               Vector2f var7 = WorldToScreen.toScreen(var5.position);
               if (var7 != null) {
                  String var8 = DEAD;
                  String var9 = var5.text;
                  String var10 = XYZ;
                  String var11 = var5.text2;
                  float var12 = TEXT_15;
                  float var13 = TEXT_16;
                  float var14 = TEXT_17;
                  float var15 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var8, (int)var12);
                  float var16 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, (int)var12);
                  float var17 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var11, (int)var13);
                  float var18 = RenderContext.measureTextWidth(Fonts.getIconFontPacket(), I3, (int)var14);
                  float var19 = var18 + TEXT_18 + var15 + TEXT_19 + var16;
                  float var20 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var10, (int)var13) + TEXT_20 + var17;
                  float var21 = Math.max(TEXT_21, Math.max(var19, var20) + TEXT_22);
                  float var22 = TEXT_23;
                  float var23 = var7.x - var21 / 2.0F;
                  float var24 = var7.y - var22 - TEXT_24;
                  RenderContext.setValue(TEXT_25 * var6);
                  RenderContext.drawGlow(var23, var24, var21, var22, TEXT_26);
                  int var25 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
                  int var26 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_TEXT);
                  int var27 = ThemeManager.getThemeColor2(ThemeColor.WINDOW_SUR_TEXT);
                  int var28 = ColorHelper.packArgb(255, 72, 88, TEXT_27);
                  float var29 = var23 + TEXT_28;
                  float var30 = var24 + TEXT_29;
                  Render2D.renderBatch(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
                  Render2D.drawText(Fonts.getIconFontPacket(), I2, var29, var30 + 1.0F, (int)var14, var25);
                  var29 += var18 + TEXT_30;
                  Render2D.drawText(Fonts.getMediumFontPacket(), var8, var29, var30, (int)var12, var28);
                  var29 += var15 + TEXT_31;
                  Render2D.drawText(Fonts.getMediumFontPacket(), var9, var29, var30, (int)var12, var26);
                  float var31 = var24 + TEXT_32;
                  int var32 = ColorHelper.withAlpha(
                     ColorHelper.mixColors(
                        var25,
                        ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO),
                        TEXT_33 + TEXT_34 * (float)Math.sin(System.currentTimeMillis() / TEXT_35)
                     ),
                     TEXT_36
                  );
                  int var33 = ColorHelper.withAlpha(var25, 0.0F);
                  Render2D.drawRoundedRectInternal(var23 + TEXT_37, var31, var21 - TEXT_38, TEXT_39, new Vector4f(0.0F), new Vector4i(var33, var32, var32, var33));
                  float var34 = var31 + TEXT_40 + TEXT_41;
                  Render2D.drawText(Fonts.getMediumFontPacket(), var10, var23 + TEXT_42, var34, (int)var13, var25);
                  Render2D.drawText(Fonts.getMediumFontPacket(), var11, var23 + var21 - TEXT_43 - var17, var34, (int)var13, var27);
                  Render2D.drawTextPackets(Fonts.getMediumFontPacket(), Fonts.getIconFontPacket());
                  RenderContext.resetValue();
               }
            }
         }
      }
   }

   private static final class DeathWaypoint {
      public final Vec3 position;
      public final String text;
      public final String text2;
      public final long time = System.currentTimeMillis();
      public final long time2;
      public final int count;
      public static final float TEXT_1 = 0.08F;
      public static final float TEXT_2 = 0.2F;

      public DeathWaypoint(int var1, Vec3 var2, String var3, String var4, long var5) {
         this.count = var1;
         this.position = var2;
         this.text = var3;
         this.text2 = var4;
         this.time2 = var5;
      }

      public float getFade(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.time) / (float)this.time2, 0.0F, 1.0F);
         float var4 = Mth.clamp(var3 / TEXT_1, 0.0F, 1.0F);
         float var5 = Mth.clamp((1.0F - var3) / TEXT_2, 0.0F, 1.0F);
         return var4 * var5;
      }
   }
}
