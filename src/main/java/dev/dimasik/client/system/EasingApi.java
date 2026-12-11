package dev.dimasik.client.system;

public class EasingApi {
   private static final double TEXT_1 = 1.70158F;
   private static final double TEXT_2 = 1.525F;
   private static final double TEXT_3 = 0.5;
   private static final double TEXT_4 = 2.0;
   private static final double TEXT_5 = 2.0;
   private static final double TEXT_6 = 2.0;
   private static final double TEXT_7 = 2.0;
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 2.0;
   private static final double TEXT_10 = 2.0;
   private static final double TEXT_11 = 2.0;
   private static final double TEXT_12 = 2.0;
   private static final double TEXT_13 = 2.0;
   private static final double TEXT_14 = 2.0;
   private static final double amount = Math.PI;
   private static final double TEXT_15 = 2.0;
   private static final double amount2 = Math.PI;
   private static final double TEXT_16 = 2.0;
   private static final double amount3 = Math.PI;
   private static final double TEXT_17 = 2.0;
   private static final double TEXT_18 = 0.5;
   private static final double TEXT_19 = 2.0;
   private static final double TEXT_20 = -2.0;
   private static final double TEXT_21 = 2.0;
   private static final double TEXT_22 = 2.0;
   private static final double TEXT_23 = 2.0;
   private static final double TEXT_24 = 3.0;
   private static final double TEXT_25 = 0.5;
   private static final double TEXT_26 = 4.0;
   private static final double TEXT_27 = -2.0;
   private static final double TEXT_28 = 2.0;
   private static final double TEXT_29 = 3.0;
   private static final double TEXT_30 = 2.0;
   private static final double TEXT_31 = 4.0;
   private static final double TEXT_32 = 0.5;
   private static final double TEXT_33 = 8.0;
   private static final double TEXT_34 = -2.0;
   private static final double TEXT_35 = 2.0;
   private static final double TEXT_36 = 4.0;
   private static final double TEXT_37 = 2.0;
   private static final double TEXT_38 = 5.0;
   private static final double TEXT_39 = 0.5;
   private static final double TEXT_40 = 16.0;
   private static final double TEXT_41 = -2.0;
   private static final double TEXT_42 = 2.0;
   private static final double TEXT_43 = 5.0;
   private static final double TEXT_44 = 2.0;
   private static final double TEXT_45 = 2.0;
   private static final double TEXT_46 = 10.0;
   private static final double TEXT_47 = 10.0;
   private static final double TEXT_48 = 2.0;
   private static final double TEXT_49 = -10.0;
   private static final double TEXT_50 = 0.5;
   private static final double TEXT_51 = 2.0;
   private static final double TEXT_52 = 20.0;
   private static final double TEXT_53 = 10.0;
   private static final double TEXT_54 = 2.0;
   private static final double TEXT_55 = 2.0;
   private static final double TEXT_56 = 2.0;
   private static final double TEXT_57 = -20.0;
   private static final double TEXT_58 = 10.0;
   private static final double TEXT_59 = 2.0;
   private static final double TEXT_60 = 2.0;
   private static final double TEXT_61 = 2.0;
   private static final double TEXT_62 = 0.5;
   private static final double TEXT_63 = 2.0;
   private static final double TEXT_64 = 2.0;
   private static final double TEXT_65 = 2.0;
   private static final double TEXT_66 = -2.0;
   private static final double TEXT_67 = 2.0;
   private static final double TEXT_68 = 2.0;
   private static final double TEXT_69 = 2.0;
   private static final double TEXT_70 = 1.70158F;
   private static final double TEXT_71 = 1.70158F;
   private static final double TEXT_72 = 3.0;
   private static final double TEXT_73 = 2.0;
   private static final double amount4 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_74 = 2.0;
   private static final double TEXT_75 = 10.0;
   private static final double TEXT_76 = 10.0;
   private static final double TEXT_77 = 10.0;
   private static final double TEXT_78 = 10.75;
   private static final double amount5 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_79 = 2.0;
   private static final double TEXT_80 = -10.0;
   private static final double TEXT_81 = 10.0;
   private static final double TEXT_82 = 0.75;
   private static final double amount6 = Math.PI * 4.0 / 9.0;
   private static final double TEXT_83 = 0.5;
   private static final double TEXT_84 = 2.0;
   private static final double TEXT_85 = 20.0;
   private static final double TEXT_86 = 10.0;
   private static final double TEXT_87 = 20.0;
   private static final double TEXT_88 = 11.125;
   private static final double TEXT_89 = 2.0;
   private static final double TEXT_90 = 2.0;
   private static final double TEXT_91 = -20.0;
   private static final double TEXT_92 = 10.0;
   private static final double TEXT_93 = 20.0;
   private static final double TEXT_94 = 11.125;
   private static final double TEXT_95 = 2.0;
   private static final double TEXT_96 = 7.5625;
   private static final double TEXT_97 = 2.75;
   private static final double TEXT_98 = 2.0;
   private static final double TEXT_99 = 1.5;
   private static final double TEXT_100 = 0.75;
   private static final double TEXT_101 = 2.5;
   private static final double TEXT_102 = 2.25;
   private static final double TEXT_103 = 0.9375;
   private static final double TEXT_104 = 2.625;
   private static final double TEXT_105 = 0.984375;
   private static final double TEXT_106 = 0.5;
   private static final double TEXT_107 = 2.0;
   private static final double TEXT_108 = 2.0;
   private static final double TEXT_109 = 2.0;
   private static final double TEXT_110 = 2.0;
   private static final double TEXT_111 = 3.0;
   private static final double TEXT_112 = 2.0;

   @FieldName("easeInQuart")
   public double easeInQuart2(double var1) {
      return var1 * var1 * var1 * var1;
   }

   @FieldName
   public double easeOutCubic3(double var1) {
      return 1.0 - Math.pow(1.0 - var1, TEXT_24);
   }

   @FieldName
   public double easeOutQuad(double var1) {
      return 1.0 - Math.sqrt(1.0 - Math.pow(var1, TEXT_60));
   }

   @FieldName
   public double easeInQuint(double var1) {
      return var1 * var1 * var1 * var1 * var1;
   }

   @FieldName
   public double easeOutExpo(double var1) {
      return var1 == 0.0 ? 0.0 : Math.pow(TEXT_45, TEXT_46 * var1 - TEXT_47);
   }

   @FieldName("easeInOutBack")
   public double easeInOutBack(double var1) {
      double var3 = TEXT_1;
      double var5 = var3 * TEXT_2;
      return var1 < TEXT_3
         ? Math.pow(TEXT_4 * var1, TEXT_5) * ((var5 + 1.0) * TEXT_6 * var1 - var5) / TEXT_7
         : (Math.pow(TEXT_8 * var1 - TEXT_9, TEXT_10) * ((var5 + 1.0) * (var1 * TEXT_11 - TEXT_12) + var5) + TEXT_13) / TEXT_14;
   }

   @FieldName
   public double easeInOut3(double var1) {
      return var1 < TEXT_39 ? TEXT_40 * var1 * var1 * var1 * var1 * var1 : 1.0 - Math.pow(TEXT_41 * var1 + TEXT_42, TEXT_43) / TEXT_44;
   }

   @FieldName("easeInSine")
   public double easeInSine2(double var1) {
      return 1.0 - Math.cos(var1 * amount / TEXT_15);
   }

   @FieldName
   public double easeInOut(double var1) {
      return var1 < TEXT_106 ? (1.0 - this.easeInOut2(1.0 - TEXT_107 * var1)) / TEXT_108 : (1.0 + this.easeInOut2(TEXT_109 * var1 - 1.0)) / TEXT_110;
   }

   @FieldName("easeOutQuart")
   public double easeOutCubic(double var1) {
      return 1.0 - Math.pow(1.0 - var1, TEXT_31);
   }

   @FieldName("cubicEase")
   public double smoothstep(double var1) {
      return var1 * var1 * (TEXT_111 - TEXT_112 * var1);
   }

   @FieldName("easeOutBack")
   public double easeOutBack(double var1) {
      double var3 = TEXT_71;
      double var5 = var3 + 1.0;
      return 1.0 + var5 * Math.pow(var1 - 1.0, TEXT_72) + var3 * Math.pow(var1 - 1.0, TEXT_73);
   }

   @FieldName
   public double easeInSine(double var1) {
      return Math.sin(var1 * amount2 / TEXT_16);
   }

   @FieldName
   public double easeInOutElastic(double var1) {
      double var3 = amount4;
      return var1 == 0.0 ? 0.0 : (var1 == 1.0 ? 1.0 : -Math.pow(TEXT_74, TEXT_75 * var1 - TEXT_76) * Math.sin((var1 * TEXT_77 - TEXT_78) * var3));
   }

   @FieldName
   public double easeInOutElastic2(double var1) {
      double var3 = amount6;
      if (var1 == 0.0) {
         return 0.0;
      } else if (var1 == 1.0) {
         return 1.0;
      } else {
         return var1 < TEXT_83
            ? -(Math.pow(TEXT_84, TEXT_85 * var1 - TEXT_86) * Math.sin((TEXT_87 * var1 - TEXT_88) * var3)) / TEXT_89
            : Math.pow(TEXT_90, TEXT_91 * var1 + TEXT_92) * Math.sin((TEXT_93 * var1 - TEXT_94) * var3) / TEXT_95 + 1.0;
      }
   }

   @FieldName
   public double easeInExpo(double var1) {
      return var1 < TEXT_18 ? TEXT_19 * var1 * var1 : 1.0 - Math.pow(TEXT_20 * var1 + TEXT_21, TEXT_22) / TEXT_23;
   }

   @FieldName("easeInOutSine")
   public double easeInOutSine(double var1) {
      return -(Math.cos(amount3 * var1) - 1.0) / TEXT_17;
   }

   @FieldName
   public double easeOutExpo2(double var1) {
      return var1 == 1.0 ? 1.0 : 1.0 - Math.pow(TEXT_48, TEXT_49 * var1);
   }

   @FieldName
   public double easeInOutSine2(double var1) {
      return var1 < TEXT_62
         ? (1.0 - Math.sqrt(1.0 - Math.pow(TEXT_63 * var1, TEXT_64))) / TEXT_65
         : (Math.sqrt(1.0 - Math.pow(TEXT_66 * var1 + TEXT_67, TEXT_68)) + 1.0) / TEXT_69;
   }

   @FieldName("easeInBack")
   public double easeOutCubic5(double var1) {
      double var3 = TEXT_70;
      double var5 = var3 + 1.0;
      return var5 * var1 * var1 * var1 - var3 * var1 * var1;
   }

   @FieldName
   public double easeInOut2(double var1) {
      double var3 = TEXT_96;
      double var5 = TEXT_97;
      if (var1 < 1.0 / var5) {
         return var3 * var1 * var1;
      } else if (var1 < TEXT_98 / var5) {
         var1 -= TEXT_99 / var5;
         return var3 * var1 * var1 + TEXT_100;
      } else if (var1 < TEXT_101 / var5) {
         var1 -= TEXT_102 / var5;
         return var3 * var1 * var1 + TEXT_103;
      } else {
         var1 -= TEXT_104 / var5;
         return var3 * var1 * var1 + TEXT_105;
      }
   }

   @FieldName
   public double easeInCubic(double var1) {
      return var1 * var1 * var1;
   }

   @FieldName
   public double easeOutQuad2(double var1) {
      return 1.0 - (1.0 - var1) * (1.0 - var1);
   }

   @FieldName
   public double square(double var1) {
      return var1 * var1;
   }

   @FieldName
   public double easeInOutCubic(double var1) {
      return var1 < TEXT_25 ? TEXT_26 * var1 * var1 * var1 : 1.0 - Math.pow(TEXT_27 * var1 + TEXT_28, TEXT_29) / TEXT_30;
   }

   @FieldName
   public double easeOutCirc(double var1) {
      return Math.sqrt(1.0 - Math.pow(var1 - 1.0, TEXT_61));
   }

   @FieldName
   public double easeOutElastic(double var1) {
      double var3 = amount5;
      return var1 == 0.0 ? 0.0 : (var1 == 1.0 ? 1.0 : Math.pow(TEXT_79, TEXT_80 * var1) * Math.sin((var1 * TEXT_81 - TEXT_82) * var3) + 1.0);
   }

   @FieldName
   public double easeOutBack3(double var1) {
      return 1.0 - this.easeInOut2(1.0 - var1);
   }

   @FieldName
   public double easeInQuart(double var1) {
      return var1 < TEXT_32 ? TEXT_33 * var1 * var1 * var1 * var1 : 1.0 - Math.pow(TEXT_34 * var1 + TEXT_35, TEXT_36) / TEXT_37;
   }

   @FieldName
   public double easeOutCubic2(double var1) {
      return 1.0 - Math.pow(1.0 - var1, TEXT_38);
   }

   @FieldName("easeInOutExpo")
   public double easeInOutExpo(double var1) {
      if (var1 == 0.0) {
         return 0.0;
      } else if (var1 == 1.0) {
         return 1.0;
      } else {
         return var1 < TEXT_50 ? Math.pow(TEXT_51, TEXT_52 * var1 - TEXT_53) / TEXT_54 : (TEXT_55 - Math.pow(TEXT_56, TEXT_57 * var1 + TEXT_58)) / TEXT_59;
      }
   }
}
