package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class TrapIndicator extends Module {
   private static final Identifier identifier = IdentifierFactory.getImageIdentifier(TrapIndicator.HUD_ARROW);
   private static final int TEXT_110 = 3;
   private static final int TEXT_210 = 70000;
   private static final int TEXT_310 = 40;
   private static final int TEXT_49 = 4;
   private final MultiChoiceSetting oblast;
   private final SliderSetting radius;
   private final SliderSetting porog;
   private final ItemListSetting iskat;
   private final CheckboxSetting metka;
   private final CheckboxSetting gpsUkazatel;
   private final SliderSetting sizeUkazatelya;
   private final CheckboxSetting ignorGologrammy;
   private final Map<Long, TrapIndicator.TrapMarker> map2;
   private final List<TrapIndicator.TrapScore> trapScoreList;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private ClientLevel level;
   private TrapIndicator.TrapIndicatorState trapIndicatorState;
   private int count15;
   private int count16;
   private int count17;
   private int count18;
   private static final String TRAPINDICATOR = "TrapIndicator";
   private static final String UKAZYVAET_DIRECTION_TRAPKI = "Указывает направление на трапки рядом";
   private static final String OBLAST = "Область";
   private static final String RADIUS = "Радиус";
   private static final String CHANK = "Чанк";
   private static final String RADIUS2 = "Радиус";
   private static final float TEXT_5 = 50.0F;
   private static final float TEXT_6 = 16.0F;
   private static final float TEXT_7 = 80.0F;
   private static final String POROG = "Порог";
   private static final float TEXT_8 = 20.0F;
   private static final float TEXT_9 = 8.0F;
   private static final float TEXT_10 = 80.0F;
   private static final String ISKAT = "Искать";
   private static final String STOYKI = "Стойки";
   private static final String PORSHNI = "Поршни";
   private static final String VERSTAKI = "Верстаки";
   private static final String VOROTA = "Ворота";
   private static final String METKA = "Метка";
   private static final String GPS_UKAZATEL = "GPS-указатель";
   private static final String SIZE_UKAZATELYA = "Размер указателя";
   private static final float TEXT_11 = 5.0F;
   private static final float TEXT_12 = 0.1F;
   private static final String IGNOR_GOLOGRAMMY = "Игнор. голограммы";
   private static final int count19 = Integer.MIN_VALUE;
   private static final int count20 = Integer.MIN_VALUE;
   private static final String TRAP = "TRAP";
   private static final String TRAPKA = "Трапка";
   private static final float TEXT_13 = 16.0F;
   private static final float TEXT_14 = 12.0F;
   private static final float TEXT_15 = 12.0F;
   private static final float TEXT_16 = 16.0F;
   private static final float TEXT_17 = 32.0F;
   private static final float TEXT_18 = 0.5F;
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 10.0F;
   private static final float TEXT_21 = 16.0F;
   private static final float TEXT_22 = 11.0F;
   private static final float TEXT_23 = 13.0F;
   private static final float TEXT_24 = 9.0F;
   private static final double TEXT_25 = 255.0;
   private static final float TEXT_26 = 12.0F;
   private static final float TEXT_27 = 11.0F;
   private static final float TEXT_28 = 0.5F;
   private static final float TEXT_29 = 90.0F;
   private static final float TEXT_30 = 0.5F;
   private static final float TEXT_31 = 0.5F;
   private static final float TEXT_32 = 60.0F;
   private static final float TEXT_33 = 60.0F;
   private static final float TEXT_34 = 30.0F;
   private static final float TEXT_35 = -1.0F;
   private static final float TEXT_36 = 0.5F;
   private static final float TEXT_37 = 0.5F;
   private static final float TEXT_38 = 6.0F;
   private static final String TRAPKA2 = "Трапка";
   private static final float TEXT_39 = 0.5F;
   private static final float TEXT_40 = 14.0F;
   private static final float TEXT_41 = 0.5F;
   private static final float TEXT_42 = 6.0F;
   private static final String CHANK2 = "Чанк";
   private static final String PORSHNI2 = "Поршни";
   private static final String VERSTAKI2 = "Верстаки";
   private static final String VOROTA2 = "Ворота";
   private static final int TEXT_43 = 70000;
   private static final int TEXT_44 = 70000;
   private static final double TEXT_45 = 0.5;
   private static final double TEXT_46 = 0.5;
   private static final double TEXT_47 = 0.5;
   private static final String STOYKI2 = "Стойки";
   private static final String CHANK3 = "Чанк";
   private static final String CHANK4 = "Чанк";
   private static final String CHANK5 = "Чанк";
   private static final long TEXT_48 = 4294967295L;
   private static final int count21 = Integer.MIN_VALUE;
   private static final int count22 = Integer.MIN_VALUE;
   private static final String RADIUS3 = "Радиус";
   private static final String HUD_ARROW = "hud/arrow";

   private static void updateLinked(Map<Long, Long> var0, long var1, long var3) {
      if (var0.containsKey(var3)) {
         long var5 = resolveChain(var0, var1);
         long var7 = resolveChain(var0, var3);
         if (var5 != var7) {
            var0.put(var5, var7);
         }
      }
   }

   private void scanTraps(Map<Long, TrapIndicator.TrapMarker> var1, BlockPos var2, int var3) {
      if (this.iskat.isOptionEnabled(STOYKI2) && mc.level != null && mc.player != null) {
         int var4 = Math.max(mc.level.getMinY(), var2.getY() - var3);
         int var5 = Math.min(mc.level.getMaxY(), var2.getY() + var3);
         AABB var6;
         if (this.oblast.matchesOption(CHANK3)) {
            int var7 = var2.getX() >> 4 << 4;
            int var8 = var2.getZ() >> 4 << 4;
            var6 = new AABB(var7, var4, var8, var7 + 16, var5 + 1, var8 + 16);
         } else {
            var6 = mc.player.getBoundingBox().inflate(var3);
         }

         boolean var13 = this.ignorGologrammy.getValue();
         double var14 = (double)var3 * var3;

         for (ArmorStand var11 : mc.level.getEntitiesOfClass(ArmorStand.class, var6, var0 -> true)) {
            if (var11.isAlive()
               && (!var13 || var11.getCustomName() == null)
               && (
                  this.oblast.matchesOption(CHANK4)
                     ? var11.getBlockX() >> 4 == var2.getX() >> 4 && var11.getBlockZ() >> 4 == var2.getZ() >> 4
                     : !(var11.distanceToSqr(mc.player) > var14)
               )) {
               Vec3 var12 = var11.position();
               var1.computeIfAbsent(packChunkPos(var11.getBlockX(), var11.getBlockZ()), var0 -> new TrapIndicator.TrapMarker())
                  .accumulate(var12.x, var12.y, var12.z, TrapIndicator.TrapType.STAND);
            }
         }
      }
   }

   private int getRadius() {
      return this.oblast.matchesOption(CHANK5) ? 16 : Math.round(this.radius.getValue());
   }

   private void updateIndicator() {
      if (this.trapIndicatorState != null && mc.level != null) {
         boolean var1 = this.iskat.isOptionEnabled(PORSHNI2);
         boolean var2 = this.iskat.isOptionEnabled(VERSTAKI2);
         boolean var3 = this.iskat.isOptionEnabled(VOROTA2);
         int var4 = 0;

         while (var4 < TEXT_43 && this.trapIndicatorState.count7 < this.trapIndicatorState.chunkPosList.size()) {
            ChunkPos var5 = this.trapIndicatorState.chunkPosList.get(this.trapIndicatorState.count7);
            if (!mc.level.hasChunk(var5.x(), var5.z())) {
               this.trapIndicatorState.count7++;
               this.trapIndicatorState.count8 = 0;
               this.trapIndicatorState.count9 = 0;
            } else {
               LevelChunk var6 = (LevelChunk)mc.level.getChunk(var5.x(), var5.z(), ChunkStatus.FULL, false);
               if (var6 == null) {
                  this.trapIndicatorState.count7++;
                  this.trapIndicatorState.count8 = 0;
                  this.trapIndicatorState.count9 = 0;
               } else {
                  LevelChunkSection[] var7 = var6.getSections();
                  if (this.trapIndicatorState.count8 >= var7.length) {
                     this.trapIndicatorState.count7++;
                     this.trapIndicatorState.count8 = 0;
                     this.trapIndicatorState.count9 = 0;
                  } else {
                     LevelChunkSection var8 = var7[this.trapIndicatorState.count8];
                     int var9 = mc.level.getSectionYFromSectionIndex(this.trapIndicatorState.count8) << 4;
                     if (var8 != null && !var8.hasOnlyAir() && var9 <= this.trapIndicatorState.count5 && var9 + 15 >= this.trapIndicatorState.count2) {
                        int var10 = var5.x() << 4;
                        int var11 = var5.z() << 4;

                        while (var4 < TEXT_44 && this.trapIndicatorState.count9 < 4096) {
                           int var12 = this.trapIndicatorState.count9++;
                           var4++;
                           int var13 = var12 & 15;
                           int var14 = var12 >> 4 & 15;
                           int var15 = var12 >> 8;
                           int var16 = var10 + var13;
                           int var17 = var9 + var15;
                           int var18 = var11 + var14;
                           if (var16 >= this.trapIndicatorState.count
                              && var16 <= this.trapIndicatorState.count4
                              && var17 >= this.trapIndicatorState.count2
                              && var17 <= this.trapIndicatorState.count5
                              && var18 >= this.trapIndicatorState.count3
                              && var18 <= this.trapIndicatorState.count6) {
                              BlockState var19 = var8.getBlockState(var13, var15, var14);
                              if (!var19.isAir()) {
                                 TrapIndicator.TrapType var20 = resolveType(var19.getBlock(), var1, var2, var3);
                                 if (var20 != null) {
                                    this.trapIndicatorState
                                       .map
                                       .computeIfAbsent(packChunkPos(var16, var18), var0 -> new TrapIndicator.TrapMarker())
                                       .accumulate(var16 + TEXT_45, var17 + TEXT_46, var18 + TEXT_47, var20);
                                 }
                              }
                           }
                        }

                        if (this.trapIndicatorState.count9 >= 4096) {
                           this.trapIndicatorState.count8++;
                           this.trapIndicatorState.count9 = 0;
                        }
                     } else {
                        this.trapIndicatorState.count8++;
                        this.trapIndicatorState.count9 = 0;
                     }
                  }
               }
            }
         }

         if (this.trapIndicatorState.count7 >= this.trapIndicatorState.chunkPosList.size()) {
            this.map2.clear();
            this.map2.putAll(this.trapIndicatorState.map);
            this.trapIndicatorState = null;
            this.count18 = 0;
         }
      }
   }

   private void markArea(BlockPos var1, int var2) {
      if (mc.level != null) {
         int var3;
         int var4;
         int var5;
         int var6;
         if (this.oblast.matchesOption(CHANK2)) {
            var3 = var1.getX() >> 4 << 4;
            var5 = var1.getZ() >> 4 << 4;
            var4 = var3 + 15;
            var6 = var5 + 15;
         } else {
            var3 = var1.getX() - var2;
            var4 = var1.getX() + var2;
            var5 = var1.getZ() - var2;
            var6 = var1.getZ() + var2;
         }

         int var7 = Math.max(mc.level.getMinY(), var1.getY() - var2);
         int var8 = Math.min(mc.level.getMaxY(), var1.getY() + var2);
         ArrayList var9 = new ArrayList();

         for (int var10 = var3 >> 4; var10 <= var4 >> 4; var10++) {
            for (int var11 = var5 >> 4; var11 <= var6 >> 4; var11++) {
               var9.add(new ChunkPos(var10, var11));
            }
         }

         this.trapIndicatorState = new TrapIndicator.TrapIndicatorState(var9, var3, var7, var5, var4, var8, var6);
         this.count18 = 0;
      }
   }

   private void renderIndicator(TrapIndicator.TrapScore var1, Vec3 var2, float var3) {
      double var4 = var1.pos.x - var2.x;
      double var6 = var1.pos.z - var2.z;
      int var8 = (int)Math.round(Math.sqrt(var4 * var4 + var6 * var6));
      float var9 = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var6, var4)) - var3 - TEXT_29);
      float var10 = this.sizeUkazatelya.getValue();
      float var11 = mc.getWindow().getScreenWidth() * TEXT_30;
      float var12 = mc.getWindow().getScreenHeight() * TEXT_31;
      float var13 = var11 + TEXT_32 * var10 * (float)Math.sin(Math.toRadians(var9));
      float var14 = var12 - TEXT_33 * var10 * (float)Math.cos(Math.toRadians(var9));
      float var15 = TEXT_34 * var10;
      int var16 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      Matrix4f var17 = RenderContext.getMatrix();
      float var18 = TEXT_35 + var13 * 2.0F / mc.getWindow().getScreenWidth();
      float var19 = 1.0F - var14 * 2.0F / mc.getWindow().getScreenHeight();
      float var20 = (float)mc.getWindow().getScreenWidth() / mc.getWindow().getScreenHeight();
      var17.translate(var18, var19, 0.0F)
         .scale(1.0F, var20, 1.0F)
         .rotateZ((float)(-Math.toRadians(var9)))
         .scale(1.0F, 1.0F / var20, 1.0F)
         .translate(-var18, -var19, 0.0F);
      RenderContext.drawWhiteTexture(var13 - var15 * TEXT_36, var14 - var15 * TEXT_37, var15 + 1.0F, var15 + 1.0F, new Vector4f(0.0F), new Vector4i(var16), identifier);
      RenderContext.setMatrix(new Matrix4f());
      int var21 = Math.max(1, Math.round(TEXT_38 * var10));
      String var22 = TRAPKA2;
      String var23 = var8 + "";
      float var24 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var22, var21);
      float var25 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var23, var21);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var22, var13 - var24 * TEXT_39, var14 - TEXT_40 * var10, var21, -1);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var23, var13 - var25 * TEXT_41, var14 + TEXT_42 * var10, var21, -1);
   }

   private void renderLabel(Vector2f var1, TrapIndicator.TrapScore var2, Vec3 var3) {
      String var4 = TRAP;
      String var5 = TRAPKA;
      String var6 = Math.round(var3.distanceTo(var2.pos)) + "";
      float var7 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var4, 10);
      float var8 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var5, 13);
      float var9 = RenderContext.measureTextWidth(Fonts.getRegularFont(), var6, 11);
      float var10 = TEXT_13 + var7 + TEXT_14 + var8 + TEXT_15 + var9 + TEXT_16;
      float var11 = TEXT_17;
      float var12 = var1.x - var10 * TEXT_18;
      float var13 = var1.y - var11 * TEXT_19;
      RenderContext.drawGlow(var12, var13, var10, var11, TEXT_20);
      float var14 = var12 + TEXT_21;
      int var15 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      RenderContext.drawText(Fonts.getMediumFontPacket(), var4, var14, var13 + TEXT_22, 11, var15);
      float var16 = var14 + var7 + TEXT_23;
      RenderContext.drawText(Fonts.getMediumFontPacket(), var5, var16, var13 + TEXT_24, 13, ColorHelper.packArgb(235, 239, 247, TEXT_25));
      RenderContext.drawText(
         Fonts.getRegularFont(), var6, var16 + var8 + TEXT_26, var13 + TEXT_27, 11, ColorHelper.withAlpha(var15, TEXT_28)
      );
   }

   private static boolean isPiston(Block var0) {
      return var0 instanceof PistonBaseBlock || var0 instanceof PistonHeadBlock || var0 == Blocks.MOVING_PISTON;
   }

   private void reset() {
      this.map2.clear();
      this.trapScoreList.clear();
      this.trapIndicatorState = null;
      this.level = null;
      this.count15 = count21;
      this.count16 = count22;
      this.count17 = -1;
      this.count18 = 0;
   }

   private void updateMarkers(BlockPos var1, int var2) {
      this.trapScoreList.clear();
      HashMap<Long, TrapIndicator.TrapMarker> var3 = new HashMap<>(this.map2.size() + 8);

      for (Entry var5 : this.map2.entrySet()) {
         var3.put((Long)var5.getKey(), ((TrapIndicator.TrapMarker)var5.getValue()).createMarker());
      }

      this.scanTraps(var3, var1, var2);
      int var13 = Math.round(this.porog.getValue());
      ArrayList<Long> var14 = new ArrayList<>();

      for (Entry<Long, TrapIndicator.TrapMarker> var7 : var3.entrySet()) {
         if (((TrapIndicator.TrapMarker)var7.getValue()).isDetected(var13)) {
            var14.add((Long)var7.getKey());
         }
      }

      if (!var14.isEmpty()) {
         HashMap var15 = new HashMap();

         for (long var8 : var14) {
            var15.put(var8, var8);
         }

         for (long var19 : var14) {
            int var10 = (int)(var19 >> 32);
            int var11 = (int)var19;
            updateLinked(var15, var19, packChunkPos(var10 + 1 << 3, var11 << 3));
            updateLinked(var15, var19, packChunkPos(var10 - 1 << 3, var11 << 3));
            updateLinked(var15, var19, packChunkPos(var10 << 3, var11 + 1 << 3));
            updateLinked(var15, var19, packChunkPos(var10 << 3, var11 - 1 << 3));
         }

         HashMap<Long, TrapIndicator.TrapMarker> var18 = new HashMap<>();

         for (long var9 : var14) {
            long var25 = resolveChain(var15, var9);
            var18.computeIfAbsent(var25, var0 -> new TrapIndicator.TrapMarker()).add(var3.get(var9));
         }

         Vec3 var21 = mc.player.position();
         ArrayList<TrapIndicator.TrapScore> var22 = new ArrayList<>(var18.size());

         for (TrapIndicator.TrapMarker var26 : var18.values()) {
            var22.add(var26.computeScore());
         }

         var22.sort(Comparator.comparingDouble(var1x -> var1x.pos.distanceToSqr(var21)));
         int var24 = Math.min(4, var22.size());

         for (int var27 = 0; var27 < var24; var27++) {
            this.trapScoreList.add((TrapIndicator.TrapScore)var22.get(var27));
         }
      }
   }

   private static long packChunkPos(int var0, int var1) {
      return (long)(var0 >> 3) << 32 | var1 >> 3 & TEXT_48;
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private void render(Render2DEvent var1) {
      if (var1.getGraphics() != null && mc.player != null && mc.level != null && !this.trapScoreList.isEmpty()) {
         float var2 = mc.gameRenderer.mainCamera().yRot();
         float var3 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var4 = new Vec3(
            Mth.lerp(var3, mc.player.xOld, mc.player.getX()),
            Mth.lerp(var3, mc.player.yOld, mc.player.getY()),
            Mth.lerp(var3, mc.player.zOld, mc.player.getZ())
         );
         RenderContext.setMatrix(new Matrix4f());

         for (TrapIndicator.TrapScore var6 : this.trapScoreList) {
            if (this.gpsUkazatel.getValue()) {
               this.renderIndicator(var6, var4, var2);
            }

            Vector2f var7 = WorldToScreen.toScreen(var6.pos);
            if (var7 != null && this.metka.getValue()) {
               this.renderLabel(var7, var6, var4);
            }
         }
      }
   }

   public TrapIndicator() {
      super(TRAPINDICATOR, UKAZYVAET_DIRECTION_TRAPKI, Category.RENDER);
      this.oblast = new MultiChoiceSetting(OBLAST, new ModuleOption(RADIUS), new ModuleOption(CHANK));
      this.radius = new SliderSetting(RADIUS2, TEXT_5, TEXT_6, TEXT_7).setValue4(1.0F).visibleWhen(() -> this.oblast.matchesOption(RADIUS3));
      this.porog = new SliderSetting(POROG, TEXT_8, TEXT_9, TEXT_10).setValue4(1.0F);
      this.iskat = new ItemListSetting(
         ISKAT,
         new ModuleOption(STOYKI, true),
         new ModuleOption(PORSHNI, true),
         new ModuleOption(VERSTAKI, true),
         new ModuleOption(VOROTA, true)
      );
      this.metka = new CheckboxSetting(METKA, true);
      this.gpsUkazatel = new CheckboxSetting(GPS_UKAZATEL, true);
      this.sizeUkazatelya = new SliderSetting(SIZE_UKAZATELYA, 2.0F, 1.0F, TEXT_11).setValue4(TEXT_12).visibleWhen(this.gpsUkazatel::getValue);
      this.ignorGologrammy = new CheckboxSetting(IGNOR_GOLOGRAMMY, true);
      this.map2 = new HashMap<>();
      this.trapScoreList = new ArrayList<>();
      this.eventListener = this::tick;
      this.eventListener2 = this::render;
      this.count15 = count19;
      this.count16 = count20;
      this.count17 = -1;
      this.addSettings(this.oblast, this.radius, this.porog, this.iskat, this.metka, this.gpsUkazatel, this.sizeUkazatelya, this.ignorGologrammy);
   }

   private static long resolveChain(Map<Long, Long> var0, long var1) {
      long var3 = var0.getOrDefault(var1, var1);
      if (var3 != var1) {
         var3 = resolveChain(var0, var3);
         var0.put(var1, var3);
      }

      return var3;
   }

   private static TrapIndicator.TrapType resolveType(Block var0, boolean var1, boolean var2, boolean var3) {
      if (var1 && isPiston(var0)) {
         return TrapIndicator.TrapType.PISTON;
      } else if (var2 && var0 == Blocks.CRAFTING_TABLE) {
         return TrapIndicator.TrapType.TABLE;
      } else {
         return var3 && var0 instanceof FenceGateBlock ? TrapIndicator.TrapType.GATE : null;
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (this.level != mc.level) {
            this.reset();
            this.level = mc.level;
         }

         int var2 = this.getRadius();
         BlockPos var3 = mc.player.blockPosition();
         int var4 = var3.getX() >> 4;
         int var5 = var3.getZ() >> 4;
         boolean var6 = var4 != this.count15 || var5 != this.count16 || var2 != this.count17;
         if (var6) {
            this.count15 = var4;
            this.count16 = var5;
            this.count17 = var2;
            this.markArea(var3, var2);
         }

         this.updateIndicator();
         if (this.trapIndicatorState == null && ++this.count18 >= 40) {
            this.markArea(var3, var2);
         }

         this.updateMarkers(var3, var2);
      } else {
         this.reset();
      }
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   private enum TrapType {
      STAND,
      PISTON,
      TABLE,
      GATE;
   }

   private record TrapScore(Vec3 pos, int score) {
   }

   private static final class TrapIndicatorState {
      public final List<ChunkPos> chunkPosList;
      public final Map<Long, TrapIndicator.TrapMarker> map = new HashMap<>();
      public final int count;
      public final int count2;
      public final int count3;
      public final int count4;
      public final int count5;
      public final int count6;
      public int count7;
      public int count8;
      public int count9;

      public TrapIndicatorState(List<ChunkPos> var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this.chunkPosList = var1;
         this.count = var2;
         this.count2 = var3;
         this.count3 = var4;
         this.count4 = var5;
         this.count5 = var6;
         this.count6 = var7;
      }
   }

   private static final class TrapMarker {
      public int count10;
      public int count11;
      public int count12;
      public int count13;
      public double amount;
      public double amount2;
      public double amount3;
      public int count14;

      public void accumulate(double var1, double var3, double var5, TrapIndicator.TrapType var7) {
         switch (var7) {
            case STAND:
               this.count10++;
               break;
            case PISTON:
               this.count11++;
               break;
            case TABLE:
               this.count12++;
               break;
            case GATE:
               this.count13++;
         }

         this.amount += var1;
         this.amount2 += var3;
         this.amount3 += var5;
         this.count14++;
      }

      public int getScore() {
         return this.count10 * 3 + this.count11 * 2 + this.count12 * 2 + this.count13;
      }

      public TrapMarker() {
      }

      public boolean isDetected(int var1) {
         return this.count14 > 0 && this.getScore() >= var1 ? this.count11 > 0 || this.count12 > 0 || this.count10 >= 4 : false;
      }

      public void add(TrapIndicator.TrapMarker var1) {
         if (var1 != null) {
            this.count10 = this.count10 + var1.count10;
            this.count11 = this.count11 + var1.count11;
            this.count12 = this.count12 + var1.count12;
            this.count13 = this.count13 + var1.count13;
            this.amount = this.amount + var1.amount;
            this.amount2 = this.amount2 + var1.amount2;
            this.amount3 = this.amount3 + var1.amount3;
            this.count14 = this.count14 + var1.count14;
         }
      }

      public TrapIndicator.TrapScore computeScore() {
         double var1 = this.count14 == 0 ? 1.0 : 1.0 / this.count14;
         return new TrapIndicator.TrapScore(new Vec3(this.amount * var1, this.amount2 * var1, this.amount3 * var1), this.getScore());
      }

      public TrapIndicator.TrapMarker createMarker() {
         TrapIndicator.TrapMarker var1 = new TrapIndicator.TrapMarker();
         var1.add(this);
         return var1;
      }
   }
}
