package dev.dimasik.client.system;

import lombok.Generated;

public final class EasingCurves {
   public static final double TEXT_1 = 1.70158;
   public static final double TEXT_2 = 2.5949095;
   public static final double TEXT_3 = 2.70158;
   public static final double amount = Math.PI * 2.0 / 3.0;
   public static final double amount2 = Math.PI * 4.0 / 9.0;
   public static final DoubleTransform doubleTransform = var0 -> var0;
   public static final DoubleTransform doubleTransform2 = getTransform(2);
   public static final DoubleTransform doubleTransform3 = getTransform2(2);
   public static final DoubleTransform doubleTransform4 = easeInOutPow(EasingCurves.TEXT_101);
   public static final DoubleTransform doubleTransform5 = getTransform(3);
   public static final DoubleTransform doubleTransform6 = getTransform2(3);
   public static final DoubleTransform doubleTransform7 = easeInOutPow(EasingCurves.TEXT_102);
   public static final DoubleTransform doubleTransform8 = getTransform(4);
   public static final DoubleTransform doubleTransform9 = getTransform2(4);
   public static final DoubleTransform doubleTransform10 = easeInOutPow(EasingCurves.TEXT_103);
   public static final DoubleTransform doubleTransform11 = getTransform(5);
   public static final DoubleTransform doubleTransform12 = getTransform2(5);
   public static final DoubleTransform doubleTransform13 = easeInOutPow(EasingCurves.TEXT_104);
   public static final DoubleTransform doubleTransform14 = var0 -> 1.0 - Math.cos(var0 * EasingCurves.amount9 / EasingCurves.TEXT_100);
   public static final DoubleTransform doubleTransform15 = var0 -> Math.sin(var0 * EasingCurves.amount8 / EasingCurves.TEXT_99);
   public static final DoubleTransform doubleTransform16 = var0 -> -(Math.cos(EasingCurves.amount7 * var0) - 1.0) / EasingCurves.TEXT_98;
   public static final DoubleTransform doubleTransform17 = var0 -> 1.0 - Math.sqrt(1.0 - Math.pow(var0, EasingCurves.TEXT_97));
   public static final DoubleTransform doubleTransform18 = var0 -> Math.sqrt(1.0 - Math.pow(var0 - 1.0, EasingCurves.TEXT_96));
   public static final DoubleTransform doubleTransform19 = var0 -> var0 < EasingCurves.TEXT_88
      ? (1.0 - Math.sqrt(1.0 - Math.pow(EasingCurves.TEXT_89 * var0, EasingCurves.TEXT_90))) / EasingCurves.TEXT_91
      : (Math.sqrt(1.0 - Math.pow(EasingCurves.TEXT_92 * var0 + EasingCurves.TEXT_93, EasingCurves.TEXT_94)) + 1.0)
         / EasingCurves.TEXT_95;
   public static final DoubleTransform doubleTransform20 = var0 -> var0 != 0.0 && var0 != 1.0
      ? Math.pow(EasingCurves.TEXT_83, EasingCurves.TEXT_84 * var0 - EasingCurves.TEXT_85)
         * Math.sin((var0 * EasingCurves.TEXT_86 - EasingCurves.TEXT_87) * EasingCurves.amount6)
      : var0;
   public static final DoubleTransform doubleTransform21 = var0 -> var0 != 0.0 && var0 != 1.0
      ? Math.pow(EasingCurves.TEXT_79, EasingCurves.TEXT_80 * var0)
            * Math.sin((var0 * EasingCurves.TEXT_81 - EasingCurves.TEXT_82) * EasingCurves.amount5)
         + 1.0
      : var0;
   public static final DoubleTransform doubleTransform22 = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < EasingCurves.TEXT_66
            ? -(
                  Math.pow(EasingCurves.TEXT_67, EasingCurves.TEXT_68 * var0 - EasingCurves.TEXT_69)
                     * Math.sin((EasingCurves.TEXT_70 * var0 - EasingCurves.TEXT_71) * EasingCurves.amount3)
               )
               / EasingCurves.TEXT_72
            : Math.pow(EasingCurves.TEXT_73, EasingCurves.TEXT_74 * var0 + EasingCurves.TEXT_75)
                  * Math.sin((EasingCurves.TEXT_76 * var0 - EasingCurves.TEXT_77) * EasingCurves.amount4)
                  / EasingCurves.TEXT_78
               + 1.0;
      } else {
         return var0;
      }
   };
   public static final DoubleTransform doubleTransform23 = var0 -> var0 != 0.0
      ? Math.pow(EasingCurves.TEXT_63, EasingCurves.TEXT_64 * var0 - EasingCurves.TEXT_65)
      : var0;
   public static final DoubleTransform doubleTransform24 = var0 -> var0 != 1.0
      ? 1.0 - Math.pow(EasingCurves.TEXT_61, EasingCurves.TEXT_62 * var0)
      : var0;
   public static final DoubleTransform doubleTransform25 = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < EasingCurves.TEXT_51
            ? Math.pow(EasingCurves.TEXT_52, EasingCurves.TEXT_53 * var0 - EasingCurves.TEXT_54) / EasingCurves.TEXT_55
            : (
                  EasingCurves.TEXT_56
                     - Math.pow(EasingCurves.TEXT_57, EasingCurves.TEXT_58 * var0 + EasingCurves.TEXT_59)
               )
               / EasingCurves.TEXT_60;
      } else {
         return var0;
      }
   };
   public static final DoubleTransform doubleTransform26 = var0 -> EasingCurves.TEXT_47 * Math.pow(var0, EasingCurves.TEXT_48)
      - EasingCurves.TEXT_49 * Math.pow(var0, EasingCurves.TEXT_50);
   public static final DoubleTransform doubleTransform27 = var0 -> 1.0
      + EasingCurves.TEXT_43 * Math.pow(var0 - 1.0, EasingCurves.TEXT_44)
      + EasingCurves.TEXT_45 * Math.pow(var0 - 1.0, EasingCurves.TEXT_46);
   public static final DoubleTransform doubleTransform28 = var0 -> var0 < EasingCurves.TEXT_28
      ? Math.pow(EasingCurves.TEXT_29 * var0, EasingCurves.TEXT_30)
         * (EasingCurves.TEXT_31 * var0 - EasingCurves.TEXT_32)
         / EasingCurves.TEXT_33
      : (
            Math.pow(EasingCurves.TEXT_34 * var0 - EasingCurves.TEXT_35, EasingCurves.TEXT_36)
                  * (EasingCurves.TEXT_37 * (var0 * EasingCurves.TEXT_38 - EasingCurves.TEXT_39) + EasingCurves.TEXT_40)
               + EasingCurves.TEXT_41
         )
         / EasingCurves.TEXT_42;
   public static final DoubleTransform doubleTransform29 = var0 -> {
      double var2 = EasingCurves.TEXT_14;
      double var4 = EasingCurves.TEXT_15;
      if (var0 < 1.0 / var4) {
         return var2 * Math.pow(var0, EasingCurves.TEXT_16);
      } else if (var0 < EasingCurves.TEXT_17 / var4) {
         return var2 * Math.pow(var0 - EasingCurves.TEXT_18 / var4, EasingCurves.TEXT_19) + EasingCurves.TEXT_20;
      } else {
         return var0 < EasingCurves.TEXT_21 / var4
            ? var2 * Math.pow(var0 - EasingCurves.TEXT_22 / var4, EasingCurves.TEXT_23) + EasingCurves.TEXT_24
            : var2 * Math.pow(var0 - EasingCurves.TEXT_25 / var4, EasingCurves.TEXT_26) + EasingCurves.TEXT_27;
      }
   };
   public static final DoubleTransform doubleTransform30 = var0 -> 1.0 - doubleTransform29.apply(1.0 - var0);
   public static final DoubleTransform doubleTransform31 = var0 -> var0 < EasingCurves.TEXT_9
      ? (1.0 - doubleTransform29.apply(1.0 - EasingCurves.TEXT_10 * var0)) / EasingCurves.TEXT_11
      : (1.0 + doubleTransform29.apply(EasingCurves.TEXT_12 * var0 - 1.0)) / EasingCurves.TEXT_13;
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";
   private static final double TEXT_4 = 0.5;
   private static final double TEXT_5 = 2.0;
   private static final double TEXT_6 = -2.0;
   private static final double TEXT_7 = 2.0;
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 0.5;
   private static final double TEXT_10 = 2.0;
   private static final double TEXT_11 = 2.0;
   private static final double TEXT_12 = 2.0;
   private static final double TEXT_13 = 2.0;
   private static final double TEXT_14 = 7.5625;
   private static final double TEXT_15 = 2.75;
   private static final double TEXT_16 = 2.0;
   private static final double TEXT_17 = 2.0;
   private static final double TEXT_18 = 1.5;
   private static final double TEXT_19 = 2.0;
   private static final double TEXT_20 = 0.75;
   private static final double TEXT_21 = 2.5;
   private static final double TEXT_22 = 2.25;
   private static final double TEXT_23 = 2.0;
   private static final double TEXT_24 = 0.9375;
   private static final double TEXT_25 = 2.625;
   private static final double TEXT_26 = 2.0;
   private static final double TEXT_27 = 0.984375;
   private static final double TEXT_28 = 0.5;
   private static final double TEXT_29 = 2.0;
   private static final double TEXT_30 = 2.0;
   private static final double TEXT_31 = 7.189819;
   private static final double TEXT_32 = 2.5949095;
   private static final double TEXT_33 = 2.0;
   private static final double TEXT_34 = 2.0;
   private static final double TEXT_35 = 2.0;
   private static final double TEXT_36 = 2.0;
   private static final double TEXT_37 = 3.5949095;
   private static final double TEXT_38 = 2.0;
   private static final double TEXT_39 = 2.0;
   private static final double TEXT_40 = 2.5949095;
   private static final double TEXT_41 = 2.0;
   private static final double TEXT_42 = 2.0;
   private static final double TEXT_43 = 2.70158;
   private static final double TEXT_44 = 3.0;
   private static final double TEXT_45 = 1.70158;
   private static final double TEXT_46 = 2.0;
   private static final double TEXT_47 = 2.70158;
   private static final double TEXT_48 = 3.0;
   private static final double TEXT_49 = 1.70158;
   private static final double TEXT_50 = 2.0;
   private static final double TEXT_51 = 0.5;
   private static final double TEXT_52 = 2.0;
   private static final double TEXT_53 = 20.0;
   private static final double TEXT_54 = 10.0;
   private static final double TEXT_55 = 2.0;
   private static final double TEXT_56 = 2.0;
   private static final double TEXT_57 = 2.0;
   private static final double TEXT_58 = -20.0;
   private static final double TEXT_59 = 10.0;
   private static final double TEXT_60 = 2.0;
   private static final double TEXT_61 = 2.0;
   private static final double TEXT_62 = -10.0;
   private static final double TEXT_63 = 2.0;
   private static final double TEXT_64 = 10.0;
   private static final double TEXT_65 = 10.0;
   private static final double TEXT_66 = 0.5;
   private static final double TEXT_67 = 2.0;
   private static final double TEXT_68 = 20.0;
   private static final double TEXT_69 = 10.0;
   private static final double TEXT_70 = 20.0;
   private static final double TEXT_71 = 11.125;
   private static final double amount3 = Math.PI * 4.0 / 9.0;
   private static final double TEXT_72 = 2.0;
   private static final double TEXT_73 = 2.0;
   private static final double TEXT_74 = -20.0;
   private static final double TEXT_75 = 10.0;
   private static final double TEXT_76 = 20.0;
   private static final double TEXT_77 = 11.125;
   private static final double amount4 = Math.PI * 4.0 / 9.0;
   private static final double TEXT_78 = 2.0;
   private static final double TEXT_79 = 2.0;
   private static final double TEXT_80 = -10.0;
   private static final double TEXT_81 = 10.0;
   private static final double TEXT_82 = 0.75;
   private static final double amount5 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_83 = -2.0;
   private static final double TEXT_84 = 10.0;
   private static final double TEXT_85 = 10.0;
   private static final double TEXT_86 = 10.0;
   private static final double TEXT_87 = 10.75;
   private static final double amount6 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_88 = 0.5;
   private static final double TEXT_89 = 2.0;
   private static final double TEXT_90 = 2.0;
   private static final double TEXT_91 = 2.0;
   private static final double TEXT_92 = -2.0;
   private static final double TEXT_93 = 2.0;
   private static final double TEXT_94 = 2.0;
   private static final double TEXT_95 = 2.0;
   private static final double TEXT_96 = 2.0;
   private static final double TEXT_97 = 2.0;
   private static final double amount7 = Math.PI;
   private static final double TEXT_98 = 2.0;
   private static final double amount8 = Math.PI;
   private static final double TEXT_99 = 2.0;
   private static final double amount9 = Math.PI;
   private static final double TEXT_100 = 2.0;
   private static final double TEXT_101 = 2.0;
   private static final double TEXT_102 = 3.0;
   private static final double TEXT_103 = 4.0;
   private static final double TEXT_104 = 5.0;

   public static DoubleTransform createEaseOut(double var0) {
      return var2 -> 1.0 - Math.pow(1.0 - var2, var0);
   }

   public static DoubleTransform getTransform(int var0) {
      return power(var0);
   }

   public static DoubleTransform power(double var0) {
      return var2 -> Math.pow(var2, var0);
   }

   @Generated
   private EasingCurves() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }

   public static DoubleTransform easeInOutPow(double var0) {
      return var2 -> var2 < TEXT_4 ? Math.pow(TEXT_5, var0 - 1.0) * Math.pow(var2, var0) : 1.0 - Math.pow(TEXT_6 * var2 + TEXT_7, var0) / TEXT_8;
   }

   public static DoubleTransform getTransform2(int var0) {
      return createEaseOut(var0);
   }
}
