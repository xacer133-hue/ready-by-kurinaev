package dev.dimasik.client.system;

import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.util.List;
import java.util.function.BooleanSupplier;

public class TimeSetting extends MultiChoiceSetting {
   private static final String OBYCHNOE = "Обычное";
   private static final String MORNING = "Утро";
   private static final String DAY = "День";
   private static final String EVENING = "Вечер";
   private static final String ZAKAT = "Закат";
   private static final String NIGHT = "Ночь";
   private static final long TEXT_1 = 1000L;
   private static final long TEXT_2 = 6000L;
   private static final long TEXT_3 = 10000L;
   private static final long TEXT_4 = 12000L;
   private static final long TEXT_5 = 21000L;
   private static final long TEXT_6 = 24000L;
   private static final float TEXT_7 = 24000.0F;
   private static final String OBYCHNOE2 = "Обычное";
   private static final String MORNING2 = "Утро";
   private static final String AUTO = "Авто";
   private static final String RASSVET = "Рассвет";
   private static final float value = Float.MAX_VALUE;
   private static final String MORNING3 = "Утро";
   private static final String DAY2 = "День";
   private static final String EVENING2 = "Вечер";
   private static final String ZAKAT2 = "Закат";
   private static final String NIGHT2 = "Ночь";
   private static final long TEXT_8 = 1000L;
   private static final long TEXT_9 = 6000L;
   private static final long TEXT_10 = 10000L;
   private static final long TEXT_11 = 12000L;
   private static final long TEXT_12 = 21000L;
   private static final long TEXT_13 = -1L;
   private static final float TEXT_14 = 24000.0F;

   public boolean isNormal() {
      return this.matchesOption(OBYCHNOE);
   }

   public void cycleOption(int var1) {
      List var2 = this.getValue();
      if (!var2.isEmpty()) {
         int var3 = Math.max(0, var2.indexOf(this.getModuleOption()));
         this.onOptionChanged((ModuleOption)var2.get(Math.floorMod(var3 + var1, var2.size())));
      }
   }

   public long getTime(long var1) {
      return switch (this.getModuleOption().getText()) {
         case MORNING -> TEXT_1;
         case DAY -> TEXT_2;
         case EVENING -> TEXT_3;
         case ZAKAT -> TEXT_4;
         case NIGHT -> TEXT_5;
         default -> Math.floorMod(var1, TEXT_6);
      };
   }

   public TimeSetting(String var1, ModuleOption... var2) {
      super(var1, var2);
   }

   public TimeSetting visibleWhen(BooleanSupplier var1) {
      this.setVisiblePredicate(var1);
      return this;
   }

   public String getModeText() {
      return switch (this.getModuleOption().getText()) {
         case OBYCHNOE2 -> AUTO;
         case MORNING2 -> RASSVET;
         default -> this.getModuleOption().getText();
      };
   }

   public float getProgress(long var1) {
      return (float)this.getTime(var1) / TEXT_7;
   }

   public void setTime(float var1) {
      float var2 = var1 - (float)Math.floor(var1);
      ModuleOption var3 = null;
      float var4 = value;

      for (ModuleOption var6 : this.getValue()) {
         long var7 = switch (var6.getText()) {
            case MORNING3 -> TEXT_8;
            case DAY2 -> TEXT_9;
            case EVENING2 -> TEXT_10;
            case ZAKAT2 -> TEXT_11;
            case NIGHT2 -> TEXT_12;
            default -> TEXT_13;
         };
         if (var7 >= 0L) {
            float var11 = (float)var7 / TEXT_14;
            float var12 = Math.abs(var11 - var2);
            var12 = Math.min(var12, 1.0F - var12);
            if (var12 < var4) {
               var4 = var12;
               var3 = var6;
            }
         }
      }

      if (var3 != null) {
         this.onOptionChanged(var3);
      }
   }
}
