package dev.dimasik.client.module.render;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class AntiAim extends Module {
   private final MultiChoiceSetting mode;
   private final MultiChoiceSetting pitch;
   private final SliderSetting speedSpina;
   private final SliderSetting yawOffset;
   private final SliderSetting pitchValue;
   private final SliderSetting golovaOffset;
   private final SliderSetting jitterDiapazon;
   private final SliderSetting smenaMs;
   private final CheckboxSetting onlyTelo;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private long time;
   private long time2;
   private static final String ANTIAIM = "AntiAim";
   private static final String VIZUALNYE_ANTIAIMY_KAK = "Визуальные антиаимы как в HVH читах";
   private static final String MODE = "Режим";
   private static final String SPIN = "Spin";
   private static final String JITTER = "Jitter";
   private static final String STATIC = "Static";
   private static final String SIDEWAYS = "Sideways";
   private static final String BACKWARDS = "Backwards";
   private static final String FAKE_DOWN = "Fake Down";
   private static final String FAKE_UP = "Fake Up";
   private static final String SPIN_PITCH = "Spin Pitch";
   private static final String RANDOM = "Random";
   private static final String LEGIT = "Legit";
   private static final String PITCH = "Питч";
   private static final String REZHIMA = "Режима";
   private static final String DOWN = "Down";
   private static final String UP = "Up";
   private static final String ZERO = "Zero";
   private static final String CUSTOM = "Custom";
   private static final String JITTER2 = "Jitter";
   private static final String SPEED_SPINA = "Скорость спина";
   private static final float TEXT_110 = 40.0F;
   private static final float TEXT_210 = 100.0F;
   private static final String YAW_OFFSET = "Yaw оффсет";
   private static final float TEXT_310 = 180.0F;
   private static final float TEXT_410 = -180.0F;
   private static final float TEXT_5 = 180.0F;
   private static final String PITCH_VALUE = "Питч значение";
   private static final float TEXT_6 = 89.0F;
   private static final float TEXT_7 = -90.0F;
   private static final float TEXT_8 = 90.0F;
   private static final String GOLOVA_OFFSET = "Голова оффсет";
   private static final float TEXT_9 = -180.0F;
   private static final float TEXT_10 = 180.0F;
   private static final String JITTER_DIAPAZON = "Jitter диапазон";
   private static final float TEXT_11 = 45.0F;
   private static final float TEXT_12 = 5.0F;
   private static final float TEXT_13 = 180.0F;
   private static final String SMENA_MS = "Смена (мс)";
   private static final float TEXT_14 = 120.0F;
   private static final float TEXT_15 = 20.0F;
   private static final float TEXT_16 = 500.0F;
   private static final float TEXT_17 = 10.0F;
   private static final String ONLY_TELO = "Только тело";
   private static final String SPIN2 = "Spin";
   private static final String JITTER3 = "Jitter";
   private static final String STATIC2 = "Static";
   private static final String SIDEWAYS2 = "Sideways";
   private static final String BACKWARDS2 = "Backwards";
   private static final String FAKE_DOWN2 = "Fake Down";
   private static final String FAKE_UP2 = "Fake Up";
   private static final String SPIN_PITCH2 = "Spin Pitch";
   private static final String RANDOM2 = "Random";
   private static final String LEGIT2 = "Legit";
   private static final float TEXT_18 = 0.45F;
   private static final float TEXT_19 = 89.0F;
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 0.5F;
   private static final float TEXT_22 = 0.15F;
   private static final float TEXT_23 = -89.0F;
   private static final float TEXT_24 = 89.0F;
   private static final float TEXT_25 = -90.0F;
   private static final float TEXT_26 = 90.0F;
   private static final float TEXT_27 = 180.0F;
   private static final float TEXT_28 = 180.0F;
   private static final float TEXT_29 = 89.0F;
   private static final float TEXT_30 = 180.0F;
   private static final float TEXT_31 = -89.0F;
   private static final float TEXT_32 = 0.45F;
   private static final double TEXT_33 = 180.0;
   private static final float TEXT_34 = 89.0F;
   private static final float TEXT_35 = -180.0F;
   private static final float TEXT_36 = 180.0F;
   private static final float TEXT_37 = -89.0F;
   private static final float TEXT_38 = 89.0F;
   private static final float TEXT_39 = 30.0F;
   private static final float TEXT_40 = 89.0F;
   private static final float TEXT_41 = -89.0F;
   private static final float TEXT_42 = 35.0F;
   private static final float TEXT_43 = 0.35F;
   private static final double TEXT_44 = 420.0;
   private static final float TEXT_45 = 12.0F;
   private static final double TEXT_46 = 510.0;
   private static final float TEXT_47 = 8.0F;
   private static final float TEXT_48 = -45.0F;
   private static final float TEXT_49 = 45.0F;
   private static final String DOWN2 = "Down";
   private static final String UP2 = "Up";
   private static final String ZERO2 = "Zero";
   private static final String CUSTOM2 = "Custom";
   private static final String JITTER4 = "Jitter";
   private static final float TEXT_50 = 89.0F;
   private static final float TEXT_51 = -89.0F;
   private static final float TEXT_52 = -89.0F;
   private static final float TEXT_53 = 89.0F;
   private static final String JITTER5 = "Jitter";
   private static final String RANDOM3 = "Random";
   private static final String JITTER6 = "Jitter";
   private static final String JITTER7 = "Jitter";
   private static final String RANDOM4 = "Random";
   private static final String JITTER8 = "Jitter";
   private static final String CUSTOM3 = "Custom";
   private static final String STATIC3 = "Static";
   private static final String FAKE_DOWN3 = "Fake Down";
   private static final String FAKE_UP3 = "Fake Up";
   private static final String STATIC4 = "Static";
   private static final String SIDEWAYS3 = "Sideways";
   private static final String BACKWARDS3 = "Backwards";
   private static final String LEGIT3 = "Legit";
   private static final String SPIN3 = "Spin";
   private static final String SPIN_PITCH3 = "Spin Pitch";
   private static final String JITTER9 = "Jitter";

   public AntiAim() {
      super(ANTIAIM, VIZUALNYE_ANTIAIMY_KAK, Category.RENDER);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(SPIN),
         new ModuleOption(JITTER),
         new ModuleOption(STATIC),
         new ModuleOption(SIDEWAYS),
         new ModuleOption(BACKWARDS),
         new ModuleOption(FAKE_DOWN),
         new ModuleOption(FAKE_UP),
         new ModuleOption(SPIN_PITCH),
         new ModuleOption(RANDOM),
         new ModuleOption(LEGIT)
      );
      this.pitch = new MultiChoiceSetting(
         PITCH,
         new ModuleOption(REZHIMA),
         new ModuleOption(DOWN),
         new ModuleOption(UP),
         new ModuleOption(ZERO),
         new ModuleOption(CUSTOM),
         new ModuleOption(JITTER2)
      );
      this.speedSpina = new SliderSetting(SPEED_SPINA, TEXT_110, 1.0F, TEXT_210)
         .setValue4(1.0F)
         .visibleWhen(() -> this.mode.matchesOption(SPIN3) || this.mode.matchesOption(SPIN_PITCH3) || this.mode.matchesOption(JITTER9));
      this.yawOffset = new SliderSetting(YAW_OFFSET, TEXT_310, TEXT_410, TEXT_5)
         .setValue4(1.0F)
         .visibleWhen(() -> this.mode.matchesOption(STATIC4) || this.mode.matchesOption(SIDEWAYS3) || this.mode.matchesOption(BACKWARDS3) || this.mode.matchesOption(LEGIT3));
      this.pitchValue = new SliderSetting(PITCH_VALUE, TEXT_6, TEXT_7, TEXT_8)
         .setValue4(1.0F)
         .visibleWhen(() -> this.pitch.matchesOption(CUSTOM3) || this.mode.matchesOption(STATIC3) || this.mode.matchesOption(FAKE_DOWN3) || this.mode.matchesOption(FAKE_UP3));
      this.golovaOffset = new SliderSetting(GOLOVA_OFFSET, 0.0F, TEXT_9, TEXT_10).setValue4(1.0F);
      this.jitterDiapazon = new SliderSetting(JITTER_DIAPAZON, TEXT_11, TEXT_12, TEXT_13)
         .setValue4(1.0F)
         .visibleWhen(() -> this.mode.matchesOption(JITTER7) || this.mode.matchesOption(RANDOM4) || this.pitch.matchesOption(JITTER8));
      this.smenaMs = new SliderSetting(SMENA_MS, TEXT_14, TEXT_15, TEXT_16)
         .setValue4(TEXT_17)
         .visibleWhen(() -> this.mode.matchesOption(JITTER5) || this.mode.matchesOption(RANDOM3) || this.pitch.matchesOption(JITTER6));
      this.onlyTelo = new CheckboxSetting(ONLY_TELO, false);
      this.addSettings(this.mode, this.pitch, this.speedSpina, this.yawOffset, this.pitchValue, this.golovaOffset, this.jitterDiapazon, this.smenaMs, this.onlyTelo);
   }

   private void applyAntiAim(LivingEntity var1, LivingEntityRenderState var2) {
      if (mc.player != null && var1 == mc.player) {
         float var3 = mc.player.getYRot();
         float var4 = mc.player.getXRot();
         long var5 = System.currentTimeMillis();
         float var7 = var3;
         float var8 = var4;
         switch (this.mode.getModuleOption().getText()) {
            case SPIN2:
               this.value = Mth.wrapDegrees(this.value + this.speedSpina.getValue() * TEXT_18);
               var7 = this.value;
               var8 = this.getPitchValue(TEXT_19);
               break;
            case JITTER3:
               if ((float)(var5 - this.time) >= this.smenaMs.getValue()) {
                  float var16 = this.jitterDiapazon.getValue();
                  this.value2 = ThreadLocalRandom.current().nextFloat(-var16, var16);
                  this.value3 = ThreadLocalRandom.current().nextFloat(-var16 * TEXT_20, var16 * TEXT_21);
                  this.time = var5;
               }

               this.value = Mth.wrapDegrees(this.value + this.speedSpina.getValue() * TEXT_22);
               var7 = Mth.wrapDegrees(var3 + this.value + this.value2);
               var8 = this.getPitchValue(Mth.clamp(this.value3, TEXT_23, TEXT_24));
               break;
            case STATIC2:
               var7 = Mth.wrapDegrees(var3 + this.yawOffset.getValue());
               var8 = this.getPitchValue(this.pitchValue.getValue());
               break;
            case SIDEWAYS2:
               float var15 = this.yawOffset.getValue() < 0.0F ? TEXT_25 : TEXT_26;
               var7 = Mth.wrapDegrees(var3 + var15);
               var8 = this.getPitchValue(0.0F);
               break;
            case BACKWARDS2:
               var7 = Mth.wrapDegrees(var3 + TEXT_27 + this.yawOffset.getValue());
               var8 = this.getPitchValue(0.0F);
               break;
            case FAKE_DOWN2:
               var7 = Mth.wrapDegrees(var3 + TEXT_28);
               var8 = this.getPitchValue(this.pitchValue.getValue() >= 0.0F ? this.pitchValue.getValue() : TEXT_29);
               break;
            case FAKE_UP2:
               var7 = Mth.wrapDegrees(var3 + TEXT_30);
               float var14 = this.pitchValue.getValue() <= 0.0F ? this.pitchValue.getValue() : TEXT_31;
               var8 = this.getPitchValue(var14);
               break;
            case SPIN_PITCH2:
               this.value = Mth.wrapDegrees(this.value + this.speedSpina.getValue() * TEXT_32);
               var7 = this.value;
               float var13 = (float)Math.sin(var5 / TEXT_33) * TEXT_34;
               var8 = this.getPitchValue(var13);
               break;
            case RANDOM2:
               if ((float)(var5 - this.time) >= this.smenaMs.getValue()) {
                  this.value4 = ThreadLocalRandom.current().nextFloat(TEXT_35, TEXT_36);
                  this.value5 = ThreadLocalRandom.current().nextFloat(TEXT_37, TEXT_38);
                  if (Math.abs(this.value5) < TEXT_39) {
                     this.value5 = ThreadLocalRandom.current().nextBoolean() ? TEXT_40 : TEXT_41;
                  }

                  this.time = var5;
               }

               var7 = Mth.wrapDegrees(var3 + this.value4);
               var8 = this.getPitchValue(this.value5);
               break;
            case LEGIT2:
               float var11 = this.yawOffset.getValue() == 0.0F ? TEXT_42 : this.yawOffset.getValue() * TEXT_43;
               float var12 = (float)Math.sin(var5 / TEXT_44) * TEXT_45;
               var7 = Mth.wrapDegrees(var3 + var11 + var12);
               var8 = this.getPitchValue(Mth.clamp(var4 + (float)Math.sin(var5 / TEXT_46) * TEXT_47, TEXT_48, TEXT_49));
         }

         var2.bodyRot = var7;
         if (this.onlyTelo.getValue()) {
            var2.yRot = Mth.wrapDegrees(var3 - var7);
            var2.xRot = var4;
         } else {
            var2.yRot = this.golovaOffset.getValue();
            var2.xRot = var8;
         }
      }
   }

   private float getPitchValue(float var1) {
      return switch (this.pitch.getModuleOption().getText()) {
         case DOWN2 -> TEXT_50;
         case UP2 -> TEXT_51;
         case ZERO2 -> 0.0F;
         case CUSTOM2 -> this.pitchValue.getValue();
         case JITTER4 -> {
            long var4 = System.currentTimeMillis();
            if ((float)(var4 - this.time2) >= this.smenaMs.getValue()) {
               float var6 = this.jitterDiapazon.getValue();
               this.value3 = ThreadLocalRandom.current().nextFloat(-var6, var6);
               this.time2 = var4;
            }

            yield Mth.clamp(this.value3, TEXT_52, TEXT_53);
         }
         default -> var1;
      };
   }

   @Override
   public void onEnable() {
      this.value = mc.player != null ? mc.player.getYRot() : 0.0F;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      this.value4 = 0.0F;
      this.value5 = 0.0F;
      this.time = 0L;
      this.time2 = 0L;
   }

   public static void render(LivingEntity var0, LivingEntityRenderState var1) {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         AntiAim var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAntiAim();
         if (var2 != null && var2.isEnabled()) {
            var2.applyAntiAim(var0, var1);
         }
      }
   }
}
