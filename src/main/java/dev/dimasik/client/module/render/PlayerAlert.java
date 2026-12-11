package dev.dimasik.client.module.render;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.PlayerSeenEvent;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class PlayerAlert extends Module {
   private final SliderSetting distanceOtPritsela;
   private final SliderSetting widthDugi;
   private final SliderSetting thickness;
   private final SliderSetting dlitelnostMs;
   private final SliderSetting radiusSobytiy;
   private final SliderSetting pokazyvatOtDistantsii;
   private final CheckboxSetting kogdaByutTebya;
   private final CheckboxSetting kogdaByutVraga;
   private final CheckboxSetting khilZelenym;
   private final CheckboxSetting ignoreFriends;
   private final CheckboxSetting sizeOtUrona;
   private final CheckboxSetting yarkostOtBlizosti;
   private final CheckboxSetting glow;
   private final MultiChoiceSetting color;
   private static final long TEXT_110 = 130L;
   private static final long TEXT_210 = 250L;
   private static final int TEXT_310 = 24;
   private static final int TEXT_410 = 0;
   private static final int TEXT_5 = 1;
   private final List<PlayerAlert.PlayerAlertEntry> playerAlertEntryList;
   private final Map<UUID, Float> map;
   private float value4;
   private float value5;
   private float value6;
   private long time2;
   private final RenderPipeline pipeline;
   private final EventListener<PlayerSeenEvent> eventListener;
   private final EventListener<Render2DEvent> eventListener2;
   private static final String PLAYERALERT = "PlayerAlert";
   private static final String DUGA_INDIKATOR_URONA = "Дуга-индикатор урона/хила вокруг прицела";
   private static final String DISTANCE_OT_PRITSELA = "Дистанция от прицела";
   private static final float TEXT_6 = 38.0F;
   private static final float TEXT_7 = 10.0F;
   private static final float TEXT_8 = 150.0F;
   private static final String WIDTH_DUGI = "Ширина дуги";
   private static final float TEXT_9 = 60.0F;
   private static final float TEXT_10 = 15.0F;
   private static final float TEXT_11 = 160.0F;
   private static final String THICKNESS = "Толщина";
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 25.0F;
   private static final float TEXT_14 = 0.5F;
   private static final String DLITELNOST_MS = "Длительность (мс)";
   private static final float TEXT_15 = 1500.0F;
   private static final float TEXT_16 = 250.0F;
   private static final float TEXT_17 = 5000.0F;
   private static final float TEXT_18 = 50.0F;
   private static final String RADIUS_SOBYTIY = "Радиус событий";
   private static final float TEXT_19 = 30.0F;
   private static final float TEXT_20 = 4.0F;
   private static final float TEXT_21 = 64.0F;
   private static final String POKAZYVAT_OT_DISTANTSII = "Показывать от дистанции";
   private static final float TEXT_22 = 80.0F;
   private static final String KOGDA_BYUT_TEBYA = "Когда бьют тебя";
   private static final String KOGDA_BYUT_VRAGA = "Когда бьют врага";
   private static final String KHIL_ZELENYM = "Хил (зелёным)";
   private static final String IGNORE_FRIENDS = "Игнорировать друзей";
   private static final String SIZE_OT_URONA = "Размер от урона";
   private static final String YARKOST_OT_BLIZOSTI = "Яркость от близости";
   private static final String GLOW = "Свечение";
   private static final String COLOR = "Цвет";
   private static final String DAMAGE_KHIL = "Урон/Хил";
   private static final String THEME_KLIENTA = "Тема клиента";
   private static final String DIMASIK_SIXTH_SENSE = "dimasik/sixth_sense";
   private static final String SIXTH_SENSE = "sixth_sense";
   private static final String SIXTH_SENSE2 = "sixth_sense";
   private static final float TEXT_23 = 0.5F;
   private static final float TEXT_24 = -0.05F;
   private static final float TEXT_25 = 0.05F;
   private static final float TEXT_26 = -0.05F;
   private static final float TEXT_27 = 0.05F;
   private static final float TEXT_28 = 0.5F;
   private static final double TEXT_29 = -1.0;
   private static final long TEXT_30 = 130L;
   private static final long TEXT_31 = 250L;
   private static final float TEXT_32 = 180.0F;
   private static final float TEXT_33 = 180.0F;
   private static final float TEXT_34 = 270.0F;
   private static final float TEXT_35 = 60.0F;
   private static final float TEXT_36 = 0.004F;
   private static final float TEXT_37 = 0.92F;
   private static final float TEXT_38 = 0.35F;
   private static final float TEXT_39 = 0.65F;
   private static final float TEXT_40 = 0.004F;
   private static final float TEXT_41 = 0.75F;
   private static final float TEXT_42 = 0.6F;
   private static final float TEXT_43 = 0.85F;
   private static final float TEXT_44 = 0.3F;
   private static final float TEXT_45 = 0.9F;
   private static final float TEXT_46 = 1.9F;
   private static final float TEXT_47 = 1.12F;
   private static final float TEXT_48 = 0.3F;
   private static final float TEXT_49 = 0.3F;
   private static final float TEXT_50 = 0.7F;
   private static final float TEXT_51 = 0.7F;
   private static final float TEXT_52 = 0.7F;
   private static final float TEXT_53 = 14.0F;
   private static final float TEXT_54 = 0.45F;
   private static final double TEXT_55 = 48.0;
   private static final float TEXT_56 = 0.85F;
   private static final float TEXT_57 = 0.25F;
   private static final float TEXT_58 = 0.75F;
   private static final String THEME_KLIENTA2 = "Тема клиента";
   private static final float TEXT_59 = 0.9F;
   private static final float TEXT_60 = 255.0F;
   private static final float TEXT_61 = 255.0F;
   private static final float TEXT_62 = 255.0F;
   private static final float TEXT_63 = 3.0F;
   private static final float TEXT_64 = -1.0F;
   private static final String SIXTHSENSE = "sixthSense";
   private static final String SIXTHSENSEVERTICES = "sixthSenseVertices";

   private static float getProgressX(float var0, float var1) {
      return TEXT_64 + var0 * 2.0F / var1;
   }

   private int renderAlert(
      BufferBuilder var1,
      PlayerAlert.PlayerAlertEntry var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      Vec3 var8,
      float var9,
      long var10,
      float var12
   ) {
      float var13 = (float)(var10 - var2.time);
      float var14 = Mth.clamp(var13 / var12, 0.0F, 1.0F);
      float var15 = Mth.clamp(var13 / TEXT_35, 0.0F, 1.0F);
      float var16 = (1.0F - var14) * (1.0F - var14);
      float var17 = var15 * var16;
      if (var17 <= TEXT_36) {
         return 0;
      }

      double var19 = var2.amount;
      float var18;
      if (var2.entity != null && var2.entity.isAlive() && !var2.entity.isRemoved()) {
         var18 = this.angleTo(var2.entity, var7, var8, var9);
         var19 = mc.player.distanceTo(var2.entity);
      } else if (var2.enabled2) {
         var18 = var2.value2;
      } else {
         var18 = var2.value2 + (var2.value3 - var7);
      }

      float var21 = this.computeAlpha(var2.value, var19);
      float var22 = TEXT_37 * var17 * (this.yarkostOtBlizosti.getValue() ? TEXT_38 + TEXT_39 * var21 : 1.0F);
      if (var22 <= TEXT_40) {
         return 0;
      }

      float var23 = this.sizeOtUrona.getValue() ? TEXT_41 + TEXT_42 * var21 : 1.0F;
      float var24 = this.distanceOtPritsela.getValue();
      float var25 = this.thickness.getValue() * var23;
      float var26 = this.widthDugi.getValue() * (TEXT_43 + TEXT_44 * var23);
      int var27 = this.getAlertColor(var2.enabled, var21);
      int var28 = 0;
      if (this.glow.getValue()) {
         var28 += this.renderBar(var1, var3, var4, var5, var6, var24 - var25 * TEXT_45, var24 + var25 * TEXT_46, var18, var26 * TEXT_47, var27, var22 * TEXT_48);
      }

      var28 += this.renderBar(var1, var3, var4, var5, var6, var24, var24 + var25, var18, var26, var27, var22);
      return var28
         + this.renderBar(var1, var3, var4, var5, var6, var24 + var25 * TEXT_49, var24 + var25 * TEXT_50, var18, var26 * TEXT_51, brighten(var27, 60), var22 * TEXT_52);
   }

   private void scanPlayers(long var1) {
      HashMap var3 = new HashMap();
      float var4 = this.radiusSobytiy.getValue();

      for (Player var6 : mc.level.players()) {
         if (var6 != mc.player
            && !(mc.player.distanceTo(var6) > var4)
            && (!this.ignoreFriends.getValue() || !DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var6.getName().getString()))) {
            UUID var7 = var6.getUUID();
            float var8 = var6.getHealth() + var6.getAbsorptionAmount();
            var3.put(var7, var8);
            Float var9 = this.map.get(var7);
            if (var9 != null) {
               float var10 = var8 - var9;
               if (var10 < TEXT_26 && this.kogdaByutVraga.getValue()) {
                  this.handleAlert(false, -var10, var6, 1, false);
               } else if (var10 > TEXT_27 && var9 > TEXT_28 && this.khilZelenym.getValue()) {
                  this.handleAlert(true, var10, var6, 1, false);
               }
            }
         }
      }

      this.map.clear();
      this.map.putAll(var3);
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   private void onPlayerSeen(PlayerSeenEvent var1) {
      if (mc.player != null && var1.getEntity() == mc.player) {
         this.value5 = var1.getValue();
         this.value6 = mc.player.getYRot();
         this.time2 = System.currentTimeMillis();
      }
   }

   private int getAlertColor(boolean var1, float var2) {
      if (this.color.matchesOption(THEME_KLIENTA2)) {
         return ThemeManager.getThemeColor2(ThemeColor.MAIN);
      } else {
         return var1
            ? ColorHelper.mixColors(ColorHelper.packRgb(18, 120, 40), ColorHelper.packRgb(60, 235, 110), var2)
            : ColorHelper.mixColors(ColorHelper.packRgb(160, 18, 14), ColorHelper.packRgb(255, 60, 48), var2);
      }
   }

   private void clear() {
      this.playerAlertEntryList.clear();
      this.map.clear();
      this.value4 = Float.NaN;
      this.time2 = 0L;
   }

   @Override
   public void onEnable() {
      this.clear();
   }

   private static float computeFade(float var0, float var1) {
      return 1.0F - var0 * 2.0F / var1;
   }

   private void render(Render2DEvent var1) {
      if (mc.player != null && mc.level != null && !mc.gui.hud.isHidden()) {
         long var2 = System.currentTimeMillis();
         this.updateHealth(var2);
         this.scanPlayers(var2);
         float var4 = this.dlitelnostMs.getValue();
         this.playerAlertEntryList.removeIf(var3 -> (float)(var2 - var3.time) >= var4);
         if (!this.playerAlertEntryList.isEmpty()) {
            Camera var5 = mc.gameRenderer.mainCamera();
            if (var5 != null) {
               float var6 = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
               float var7 = mc.getWindow().getGuiScaledWidth();
               float var8 = mc.getWindow().getGuiScaledHeight();
               float var9 = var7 / 2.0F;
               float var10 = var8 / 2.0F;
               float var11 = var5.yRot();
               Vec3 var12 = var5.position();
               BufferBuilder var13 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
               int var14 = 0;

               for (PlayerAlert.PlayerAlertEntry var16 : this.playerAlertEntryList) {
                  var14 += this.renderAlert(var13, var16, var9, var10, var7, var8, var11, var12, var6, var2, var4);
               }

               this.drawBuffer(var13, var14);
            }
         }
      }
   }

   public PlayerAlert() {
      super(PLAYERALERT, DUGA_INDIKATOR_URONA, Category.RENDER);
      this.distanceOtPritsela = new SliderSetting(DISTANCE_OT_PRITSELA, TEXT_6, TEXT_7, TEXT_8).setValue4(1.0F);
      this.widthDugi = new SliderSetting(WIDTH_DUGI, TEXT_9, TEXT_10, TEXT_11).setValue4(1.0F);
      this.thickness = new SliderSetting(THICKNESS, TEXT_12, 1.0F, TEXT_13).setValue4(TEXT_14);
      this.dlitelnostMs = new SliderSetting(DLITELNOST_MS, TEXT_15, TEXT_16, TEXT_17).setValue4(TEXT_18);
      this.radiusSobytiy = new SliderSetting(RADIUS_SOBYTIY, TEXT_19, TEXT_20, TEXT_21).setValue4(1.0F);
      this.pokazyvatOtDistantsii = new SliderSetting(POKAZYVAT_OT_DISTANTSII, 0.0F, 0.0F, TEXT_22).setValue4(1.0F);
      this.kogdaByutTebya = new CheckboxSetting(KOGDA_BYUT_TEBYA, true);
      this.kogdaByutVraga = new CheckboxSetting(KOGDA_BYUT_VRAGA, true);
      this.khilZelenym = new CheckboxSetting(KHIL_ZELENYM, true);
      this.ignoreFriends = new CheckboxSetting(IGNORE_FRIENDS, true);
      this.sizeOtUrona = new CheckboxSetting(SIZE_OT_URONA, true);
      this.yarkostOtBlizosti = new CheckboxSetting(YARKOST_OT_BLIZOSTI, true);
      this.glow = new CheckboxSetting(GLOW, true);
      this.color = new MultiChoiceSetting(COLOR, new ModuleOption(DAMAGE_KHIL), new ModuleOption(THEME_KLIENTA));
      this.playerAlertEntryList = new ArrayList<>();
      this.map = new HashMap<>();
      this.value4 = Float.NaN;
      this.value5 = 0.0F;
      this.value6 = 0.0F;
      this.time2 = 0L;
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_SIXTH_SENSE)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(SIXTH_SENSE))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SIXTH_SENSE2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.TRIANGLES)
         .build2();
      this.eventListener = this::onPlayerSeen;
      this.eventListener2 = this::render;
      this.addSettings(
         this.distanceOtPritsela,
         this.widthDugi,
         this.thickness,
         this.dlitelnostMs,
         this.radiusSobytiy,
         this.pokazyvatOtDistantsii,
         this.kogdaByutTebya,
         this.kogdaByutVraga,
         this.khilZelenym,
         this.ignoreFriends,
         this.sizeOtUrona,
         this.yarkostOtBlizosti,
         this.glow,
         this.color
      );
   }

   private void drawBuffer(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> SIXTHSENSEVERTICES, 32, var3.vertexBuffer());
               RenderTarget var10 = mc.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var12 = var11.createRenderPass(() -> SIXTHSENSE, var10.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var12);
                  var12.setPipeline(this.pipeline);
                  var12.setVertexBuffer(0, var4.slice());
                  var12.setIndexBuffer(var8, var9);
                  var12.drawIndexed(var6, 1, 0, 0, 0);
               } catch (Throwable var20) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                     }
                  }

                  throw var20;
               }

               if (var12 != null) {
                  var12.close();
               }
            } finally {
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   private static int brighten(int var0, int var1) {
      return ColorHelper.packRgb(
         Math.min(255, ColorHelper.getRed(var0) + var1),
         Math.min(255, ColorHelper.getGreen(var0) + var1),
         Math.min(255, ColorHelper.getBlue(var0) + var1)
      );
   }

   private void handleAlert(boolean var1, float var2, LivingEntity var3, int var4, boolean var5) {
      long var6 = System.currentTimeMillis();
      double var8 = var3 != null ? mc.player.distanceTo(var3) : TEXT_29;
      float var10 = this.pokazyvatOtDistantsii.getValue();
      if (!var5 || !(var10 > 0.0F) || !(var8 >= 0.0) || !(var8 < var10)) {
         if (!this.playerAlertEntryList.isEmpty()) {
            PlayerAlert.PlayerAlertEntry var11 = this.playerAlertEntryList.get(this.playerAlertEntryList.size() - 1);
            if (var6 - var11.time <= TEXT_30 && var11.enabled == var1 && var11.entity == var3) {
               var11.value += var2;
               if (var3 != null) {
                  var11.amount = var8;
               }

               return;
            }
         }

         PlayerAlert.PlayerAlertEntry var12 = new PlayerAlert.PlayerAlertEntry(var6, var1, var2, var8);
         var12.entity = var3;
         if (var3 == null) {
            if (var4 == 0 && var6 - this.time2 <= TEXT_31) {
               var12.value2 = this.value5 + TEXT_32;
               var12.value3 = this.value6;
            } else if (var4 == 0) {
               var12.value2 = mc.player.getHurtDir() + TEXT_33;
               var12.value3 = mc.player.getYRot();
            } else {
               var12.value2 = TEXT_34;
               var12.enabled2 = true;
            }
         }

         this.playerAlertEntryList.add(var12);

         while (this.playerAlertEntryList.size() > 24) {
            this.playerAlertEntryList.remove(0);
         }
      }
   }

   private float computeAlpha(float var1, double var2) {
      float var4 = Mth.clamp(var1 / TEXT_53, 0.0F, 1.0F);
      float var5 = var2 < 0.0 ? TEXT_54 : Mth.clamp(1.0F - (float)(var2 / TEXT_55), 0.0F, 1.0F);
      float var6 = Math.max(var4, var5 * TEXT_56);
      return Mth.clamp(TEXT_57 + TEXT_58 * var6, 0.0F, 1.0F);
   }

   private float angleTo(LivingEntity var1, float var2, Vec3 var3, float var4) {
      double var5 = Mth.lerp(var4, var1.xo, var1.getX()) - var3.x;
      double var7 = Mth.lerp(var4, var1.zo, var1.getZ()) - var3.z;
      double var9 = Math.toRadians(var2);
      double var11 = Math.sin(var9);
      double var13 = Math.cos(var9);
      double var15 = var5 * -var11 + var7 * var13;
      double var17 = var5 * -var13 + var7 * -var11;
      return (float)Math.toDegrees(Math.atan2(-var15, var17));
   }

   private static float easeOutBack(float var0) {
      float var1 = 1.0F - Math.abs(var0 * 2.0F - 1.0F);
      return var1 * var1 * (TEXT_63 - 2.0F * var1);
   }

   private int renderBar(
      BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float var11
   ) {
      if (var11 <= 0.0F) {
         return 0;
      }

      int var12 = Math.max(20, (int)(var9 * TEXT_59));
      float var13 = ColorHelper.getRed(var10) / TEXT_60;
      float var14 = ColorHelper.getGreen(var10) / TEXT_61;
      float var15 = ColorHelper.getBlue(var10) / TEXT_62;
      float var16 = var8 - var9 / 2.0F;
      byte var17 = 0;

      for (int var18 = 0; var18 < var12; var18++) {
         float var19 = (float)var18 / var12;
         float var20 = (float)(var18 + 1) / var12;
         float var21 = (float)Math.toRadians(var16 + var19 * var9);
         float var22 = (float)Math.toRadians(var16 + var20 * var9);
         float var23 = Mth.cos(var21);
         float var24 = Mth.sin(var21);
         float var25 = Mth.cos(var22);
         float var26 = Mth.sin(var22);
         float var27 = easeOutBack(var19);
         float var28 = easeOutBack(var20);
         float var29 = var11 * var27;
         float var30 = var11 * var28;
         float var31 = getProgressX(var2 + var23 * var7, var4);
         float var32 = computeFade(var3 + var24 * var7, var5);
         float var33 = getProgressX(var2 + var23 * var6, var4);
         float var34 = computeFade(var3 + var24 * var6, var5);
         float var35 = getProgressX(var2 + var25 * var7, var4);
         float var36 = computeFade(var3 + var26 * var7, var5);
         float var37 = getProgressX(var2 + var25 * var6, var4);
         float var38 = computeFade(var3 + var26 * var6, var5);
         var1.addVertex(var31, var32, 0.0F).setColor(var13, var14, var15, var29);
         var1.addVertex(var33, var34, 0.0F).setColor(var13, var14, var15, var29);
         var1.addVertex(var35, var36, 0.0F).setColor(var13, var14, var15, var30);
         var1.addVertex(var33, var34, 0.0F).setColor(var13, var14, var15, var29);
         var1.addVertex(var37, var38, 0.0F).setColor(var13, var14, var15, var30);
         var1.addVertex(var35, var36, 0.0F).setColor(var13, var14, var15, var30);
         var17 += 6;
      }

      return var17;
   }

   private LivingEntity findNearestPlayer() {
      Player var1 = null;
      double var2 = this.radiusSobytiy.getValue().floatValue();

      for (Player var5 : mc.level.players()) {
         if (var5 != mc.player
            && var5.isAlive()
            && (!this.ignoreFriends.getValue() || !DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var5.getName().getString()))) {
            double var6 = mc.player.distanceTo(var5);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private void updateHealth(long var1) {
      float var3 = mc.player.getHealth() + mc.player.getAbsorptionAmount();
      if (!Float.isNaN(this.value4) && mc.player.isAlive() && this.value4 > TEXT_23) {
         float var4 = var3 - this.value4;
         if (var4 < TEXT_24 && this.kogdaByutTebya.getValue()) {
            this.handleAlert(false, -var4, this.findNearestPlayer(), 0, true);
         } else if (var4 > TEXT_25 && this.khilZelenym.getValue()) {
            this.handleAlert(true, var4, this.findNearestPlayer(), 1, false);
         }
      }

      this.value4 = var3;
   }

   private static final class PlayerAlertEntry {
      public long time;
      public boolean enabled;
      public float value;
      public double amount;
      public LivingEntity entity;
      public float value2;
      public float value3;
      public boolean enabled2;

      public PlayerAlertEntry(long var1, boolean var3, float var4, double var5) {
         this.time = var1;
         this.enabled = var3;
         this.value = var4;
         this.amount = var5;
      }
   }
}
