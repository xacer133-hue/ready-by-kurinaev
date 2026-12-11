package dev.dimasik.client.module.render;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.MemberPosition;
import dev.dimasik.client.system.PartyTraceLogger;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PartyManager;
import dev.dimasik.client.system.Render2D;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.client.system.IrcPartyManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class Arrows extends Module {
   private static final Pattern pattern = Pattern.compile(Arrows.W_3_16);
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(Arrows.HUD_ARROW);
   private static final Vector4f color = new Vector4f(0.0F);
   private static final Vector4f color2 = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);
   private final ItemListSetting settings;
   private final SliderSetting size;
   private final CheckboxSetting playersGruppy;
   private final ColorSetting colorIgrokovGruppy;
   private final Map<Integer, Vec3> map;
   private final Map<Integer, Vec3> map2;
   private final List<Arrows.ArrowTrailEntry> arrowTrailEntryList;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private final Vector4i vector4i;
   private long time;
   private int count6;
   private int count7;
   private int count8;
   private String text3;
   private final CategoryAnimation animation2;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private static final String ARROWS = "Arrows";
   private static final String UKAZATELI_IGROKOV = "Указатели на игроков";
   private static final String SETTINGS4 = "Настройки";
   private static final String NAME = "Имя";
   private static final String DISTANCE = "Дистанция";
   private static final String SIZE = "Размер";
   private static final float TEXT_110 = 5.0F;
   private static final float TEXT_25 = 0.1F;
   private static final String PLAYERS_GRUPPY = "Игроки группы";
   private static final String COLOR_IGROKOV_GRUPPY = "Цвет игроков группы";
   private static final int TEXT_32 = -9840385;
   private static final String NEVER_RENDERED = "never-rendered";
   private static final float TEXT_42 = 6.6667F;
   private static final String ARROWS_FRAME = "arrows-frame";
   private static final long TEXT_5 = 5000L;
   private static final String NO_WORLD_PLAYER = "no-world-or-player";
   private static final String ARROWS_SKIP = "ARROWS_SKIP";
   private static final float TEXT_6 = 0.1F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 0.5F;
   private static final float TEXT_9 = 30.0F;
   private static final float TEXT_10 = 6.0F;
   private static final String NAME2 = "Имя";
   private static final String DISTANCE2 = "Дистанция";
   private static final String RENDERING = "rendering";
   private static final String PARTY_VISIBILITY_OFF = "party-visibility-off";
   private static final String ARROWS_READ = "ARROWS_READ";
   private static final String ARROW_FILTER = "ARROW_FILTER";
   private static final String ARROW_FILTER2 = "ARROW_FILTER";
   private static final String ARROW_QUEUE = "ARROW_QUEUE";
   private static final String ARROW_FILTER3 = "ARROW_FILTER";
   private static final String ARROW_FILTER4 = "ARROW_FILTER";
   private static final String ARROW_DEDUP = "ARROW_DEDUP";
   private static final String ARROW_QUEUE2 = "ARROW_QUEUE";
   private static final String LOADED_ENTITY = "loaded-entity";
   private static final String STORED_IRC_POSITION = "stored-irc-position";
   private static final String NO_ARROW_ENTRIES = "no-arrow-entries";
   private static final String PARTY_VISIBILITY_OFF2 = "party-visibility-off";
   private static final String ARROWS_EMPTY = "ARROWS_EMPTY";
   private static final float TEXT_11 = -1.0F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 0.5F;
   private static final String ARROW_SUBMIT = "ARROW_SUBMIT";
   private static final float TEXT_14 = 0.5F;
   private static final float TEXT_15 = 14.0F;
   private static final float TEXT_16 = 0.5F;
   private static final float TEXT_17 = 6.0F;
   private static final String BATCH_COMPLETED = "batch-completed";
   private static final String ARROWS_BATCH_END = "ARROWS_BATCH_END";
   private static final String ARROWS_ENABLE = "ARROWS_ENABLE";
   private static final String ARROWS_DISABLE = "ARROWS_DISABLE";
   private static final double TEXT_18 = 90.0;
   private static final float TEXT_19 = 60.0F;
   private static final float TEXT_20 = 1.15F;
   private static final float TEXT_21 = 0.5F;
   private static final String ARROW_FILTER5 = "ARROW_FILTER";
   private static final double TEXT_22 = 150.0;
   private static final String ARROW_FILTER6 = "ARROW_FILTER";
   private static final long TEXT_23 = -1L;
   private static final long TEXT_24 = 1000000L;
   private static final String W_3_16 = "^\\w{3,16}$";
   private static final String HUD_ARROW = "hud/arrow";

   private int renderArrow(
      int var1,
      String var2,
      String var3,
      double var4,
      double var6,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      int var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20
   ) {
      float var21 = (float)(Math.toDegrees(Math.atan2(var6, var4)) - var8 - TEXT_18);
      double var22 = Math.toRadians(var21);
      float var24 = TEXT_19 * var11 * (var19 ? TEXT_20 : 1.0F);
      float var25 = var9 + var24 * (float)Math.sin(var22);
      float var26 = var10 - var24 * (float)Math.cos(var22);
      float var27 = (var12 + 1.0F) * TEXT_21;
      if (!(var25 + var27 <= 0.0F) && !(var25 - var27 >= var13) && !(var26 + var27 <= 0.0F) && !(var26 - var27 >= var14)) {
         int var28 = var19
            ? this.colorIgrokovGruppy.getValue()
            : (DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var2) ? ColorHelper.packArgb(0, 255, 0, TEXT_22) : var15);
         if (var28 >>> 24 == 0) {
            if (var20) {
               PartyTraceLogger.log(ARROW_FILTER6, var2 + "");
            }

            return var1;
         } else {
            Arrows.ArrowTrailEntry var29;
            if (var1 < this.arrowTrailEntryList.size()) {
               var29 = this.arrowTrailEntryList.get(var1);
            } else {
               var29 = new Arrows.ArrowTrailEntry();
               this.arrowTrailEntryList.add(var29);
            }

            var29.setArrowData(
               var25,
               var26,
               var12,
               var21,
               var11,
               var28,
               var16,
               var3,
               (int)Mth.sqrt((float)(var4 * var4 + var6 * var6)),
               var17 && var3 != null && !var3.isBlank(),
               var18
            );
            return var1 + 1;
         }
      } else {
         if (var20) {
            PartyTraceLogger.log(ARROW_FILTER5, var2 + var25 + var26);
         }

         return var1;
      }
   }

   public Arrows() {
      super(ARROWS, UKAZATELI_IGROKOV, Category.RENDER);
      this.settings = new ItemListSetting(SETTINGS4, new ModuleOption(NAME, true), new ModuleOption(DISTANCE, true));
      this.size = new SliderSetting(SIZE, 2.0F, 1.0F, TEXT_110).setValue4(TEXT_25);
      this.playersGruppy = new CheckboxSetting(PLAYERS_GRUPPY, true);
      this.colorIgrokovGruppy = new ColorSetting(COLOR_IGROKOV_GRUPPY, true, TEXT_32).visibleWhen(this.playersGruppy::getValue);
      this.map = new HashMap<>();
      this.map2 = new HashMap<>();
      this.arrowTrailEntryList = new ArrayList<>();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
      this.vector4i = new Vector4i();
      this.text3 = NEVER_RENDERED;
      this.animation2 = new CategoryAnimation(0.0F, TEXT_42, EasingCurves.doubleTransform3);
      this.eventListener = this::onTick;
      this.eventListener2 = this::onRender2D;
      this.addSettings(this.settings, this.playersGruppy, this.colorIgrokovGruppy, this.size);
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         for (Player var3 : mc.level.players()) {
            if (var3 != mc.player) {
               this.map.put(var3.getId(), this.map2.getOrDefault(var3.getId(), var3.position()));
               this.map2.put(var3.getId(), var3.position());
            }
         }

         this.map.keySet().removeIf(var0 -> mc.level.getEntity(var0) == null);
         this.map2.keySet().removeIf(var0 -> mc.level.getEntity(var0) == null);
      }
   }

   public String toDebugString() {
      return ""
         + this.isEnabled()
         + this.playersGruppy.getValue()
         + this.count6
         + this.count7
         + this.count8
         + this.text3
         + (this.time == 0L ? TEXT_23 : (System.nanoTime() - this.time) / TEXT_24);
   }

   private void onRender2D(Render2DEvent var1) {
      this.time = System.nanoTime();
      this.count7 = 0;
      this.count8 = 0;
      boolean var2 = PartyTraceLogger.tryAcquire(ARROWS_FRAME, TEXT_5);
      if (mc.level != null && mc.player != null) {
         this.animation2.setTargetValue(this.animation2.getValue2());
         float var3 = mc.gameRenderer.mainCamera().yRot();
         if (Math.abs(var3 - this.animation2.getValue2()) >= TEXT_6) {
            this.animation2.setTargetValue(var3);
         }

         float var4 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         double var5 = Mth.lerp(var4, mc.player.xOld, mc.player.getX());
         double var7 = Mth.lerp(var4, mc.player.zOld, mc.player.getZ());
         float var9 = this.size.getValue();
         int var10 = mc.getWindow().getScreenWidth();
         int var11 = mc.getWindow().getScreenHeight();
         float var12 = var10 * TEXT_7;
         float var13 = var11 * TEXT_8;
         float var14 = TEXT_9 * var9;
         float var15 = (float)var10 / var11;
         float var16 = this.animation2.getValue();
         int var17 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
         int var18 = Math.max(1, Math.round(TEXT_10 * var9));
         boolean var19 = this.settings.isOptionEnabled(NAME2);
         boolean var20 = this.settings.isOptionEnabled(DISTANCE2);
         int var21 = 0;
         IrcPartyManager var22 = IrcPartyManager.getManager();
         boolean var23 = this.playersGruppy.getValue();
         this.count6 = var22.getMemberTracks().size();
         this.text3 = var23 ? RENDERING : PARTY_VISIBILITY_OFF;
         if (var2) {
            PartyTraceLogger.log(ARROWS_READ, this.toDebugString() + var10 + var11);
         }

         HashSet var24 = new HashSet();

         for (Player var26 : mc.level.players()) {
            if (var26 != mc.player && var26.getId() != 1337 && !var26.isRemoved()) {
               String var27 = var26.getGameProfile().name();
               boolean var28 = var22.isMember(var26.getUUID(), var27);
               if (var28) {
                  var24.add(var26.getUUID());
               }

               if (var28 && !var23) {
                  if (var2) {
                     PartyTraceLogger.log(ARROW_FILTER, var26.getUUID() + "");
                  }
               } else if (var28 || var26.isAlive() && !var26.isSpectator() && !var26.isInvisible()) {
                  if (!pattern.matcher(var27).matches()) {
                     if (var2 && var28) {
                        PartyTraceLogger.log(ARROW_FILTER2, var27 + "");
                     }
                  } else {
                     Vec3 var29 = this.map2.getOrDefault(var26.getId(), var26.position());
                     Vec3 var30 = this.map.getOrDefault(var26.getId(), var29);
                     double var31 = Mth.lerp(var4, var30.x, var29.x) - var5;
                     double var33 = Mth.lerp(var4, var30.z, var29.z) - var7;
                     int var35 = var21;
                     String var36 = var28 ? var22.getSession(var26.getUUID(), var27) : var27;
                     var21 = this.renderArrow(
                        var21, var27, var36, var31, var33, var16, var12, var13, var9, var14, var10, var11, var17, var18, var19, var20, var28, var2 && var28
                     );
                     if (var21 > var35 && var28) {
                        this.arrowTrailEntryList.get(var35).enabled3 = true;
                        this.count7++;
                        if (var2) {
                           PartyTraceLogger.log(ARROW_QUEUE, var26.getUUID() + var27);
                        }
                     }
                  }
               }
            }
         }

         long var38 = System.nanoTime();

         for (PartyManager.PartyMemberTrack var41 : var22.getMemberTracks().values()) {
            if (!var23) {
               if (var2) {
                  PartyTraceLogger.log(ARROW_FILTER3, this.count6 + "");
               }
               break;
            }

            MemberPosition var43 = var41.getMemberPosition();
            if (var43.uuid().equals(mc.player.getUUID())) {
               if (var2) {
                  PartyTraceLogger.log(ARROW_FILTER4, var43.uuid() + "");
               }
            } else if (var24.contains(var43.uuid())) {
               if (var2) {
                  PartyTraceLogger.log(ARROW_DEDUP, var43.uuid() + "");
               }
            } else {
               boolean var46 = var22.isSameDimension(var43);
               if (var46) {
                  Player var49 = var46 ? mc.level.getPlayerByUUID(var43.uuid()) : null;
                  double var32 = var41.getLerpedX(var38);
                  double var34 = var41.lerpZ(var38);
                  if (var49 != null && !var49.isRemoved()) {
                     Vec3 var55 = this.map2.getOrDefault(var49.getId(), var49.position());
                     Vec3 var37 = this.map.getOrDefault(var49.getId(), var55);
                     var32 = Mth.lerp(var4, var37.x, var55.x);
                     var34 = Mth.lerp(var4, var37.z, var55.z);
                  }

                  int var56 = var21;
                  var21 = this.renderArrow(
                     var21,
                     var43.name(),
                     var43.member(),
                     var32 - var5,
                     var34 - var7,
                     var16,
                     var12,
                     var13,
                     var9,
                     var14,
                     var10,
                     var11,
                     var17,
                     var18,
                     var19,
                     var20,
                     true,
                     var2
                  );
                  if (var21 > var56) {
                     Arrows.ArrowTrailEntry var57 = this.arrowTrailEntryList.get(var56);
                     var57.enabled3 = true;
                     this.count7++;
                     if (var2) {
                        PartyTraceLogger.log(
                           ARROW_QUEUE2,
                           var43.member()
                              + var43.uuid()
                              + (var49 != null && !var49.isRemoved() ? LOADED_ENTITY : STORED_IRC_POSITION)
                              + var46
                              + var32
                              + var34
                              + var57.value
                              + var57.value2
                              + var57.value4
                              + (var57.count >>> 24)
                        );
                     }
                  }
               }
            }
         }

         if (var21 == 0) {
            this.text3 = var23 ? NO_ARROW_ENTRIES : PARTY_VISIBILITY_OFF2;
            if (var2) {
               PartyTraceLogger.log(ARROWS_EMPTY, this.toDebugString());
            }
         } else {
            RenderContext.setMatrix(this.matrix.identity());
            this.matrix2.set(RenderContext.getMatrix());
            Render2D.renderBatch(Fonts.getMediumFontPacket());
            Render2D.setBlend(true);
            GpuTextureView var40 = mc.getTextureManager().getTexture(identifier).getTextureView();
            Matrix4f var42 = RenderContext.getMatrix();

            for (int var44 = 0; var44 < var21; var44++) {
               Arrows.ArrowTrailEntry var47 = this.arrowTrailEntryList.get(var44);
               float var50 = TEXT_11 + var47.value * 2.0F / var10;
               float var53 = 1.0F - var47.value2 * 2.0F / var11;
               var42.set(this.matrix2)
                  .translate(var50, var53, 0.0F)
                  .scale(1.0F, var15, 1.0F)
                  .rotateZ((float)(-Math.toRadians(var47.value4)))
                  .scale(1.0F, 1.0F / var15, 1.0F)
                  .translate(-var50, -var53, 0.0F);
               this.vector4i.set(var47.count);
               Render2D.drawTexture(
                  var47.value - var47.value3 * TEXT_12,
                  var47.value2 - var47.value3 * TEXT_13,
                  var47.value3 + 1.0F,
                  var47.value3 + 1.0F,
                  color,
                  color2,
                  this.vector4i,
                  var40
               );
               if (var47.enabled3) {
                  this.count8++;
                  if (var2) {
                     PartyTraceLogger.log(ARROW_SUBMIT, var47.text + var47.value + var47.value2 + (var47.count >>> 24));
                  }
               }
            }

            var42.set(this.matrix2);
            Render2D.setBlend(false);

            for (int var45 = 0; var45 < var21; var45++) {
               Arrows.ArrowTrailEntry var48 = this.arrowTrailEntryList.get(var45);
               if (var48.enabled) {
                  float var51 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var48.text, var48.count2);
                  Render2D.drawText(
                     Fonts.getMediumFontPacket(), var48.text, var48.value - var51 * TEXT_14, var48.value2 - TEXT_15 * var48.value5, var48.count2, -1
                  );
               }

               if (var48.enabled2) {
                  String var52 = var48.getCountText();
                  float var54 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var52, var48.count2);
                  Render2D.drawText(
                     Fonts.getMediumFontPacket(), var52, var48.value - var54 * TEXT_16, var48.value2 + TEXT_17 * var48.value5, var48.count2, -1
                  );
               }
            }

            Render2D.drawTextPackets(Fonts.getMediumFontPacket());
            var42.set(this.matrix2);
            this.text3 = BATCH_COMPLETED;
            if (var2) {
               PartyTraceLogger.log(ARROWS_BATCH_END, var21 + this.toDebugString());
            }
         }
      } else {
         this.text3 = NO_WORLD_PLAYER;
         if (var2) {
            PartyTraceLogger.log(ARROWS_SKIP, this.toDebugString());
         }
      }
   }

   @Override
   public void onEnable() {
      PartyTraceLogger.log(ARROWS_ENABLE, this.toDebugString());
   }

   @Override
   public void onDisable() {
      PartyTraceLogger.log(ARROWS_DISABLE, this.toDebugString());
      this.map.clear();
      this.map2.clear();
   }

   private static final class ArrowTrailEntry {
      public float value;
      public float value2;
      public float value3;
      public float value4;
      public float value5;
      public int count;
      public int count2;
      public String text;
      public int count3;
      public int count4;
      public String text2;
      public boolean enabled;
      public boolean enabled2;
      public boolean enabled3;
      public static final int count5 = Integer.MIN_VALUE;

      public ArrowTrailEntry() {
         this.count4 = count5;
      }

      public void setArrowData(float var1, float var2, float var3, float var4, float var5, int var6, int var7, String var8, int var9, boolean var10, boolean var11) {
         this.value = var1;
         this.value2 = var2;
         this.value3 = var3;
         this.value4 = var4;
         this.value5 = var5;
         this.count = var6;
         this.count2 = var7;
         this.text = var8;
         this.count3 = var9;
         this.enabled = var10;
         this.enabled2 = var11;
         this.enabled3 = false;
      }

      public String getCountText() {
         if (this.count3 != this.count4) {
            this.count4 = this.count3;
            this.text2 = this.count3 + "";
         }

         return this.text2;
      }
   }
}
