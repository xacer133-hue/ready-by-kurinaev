package dev.dimasik.client.system;

public class EasingFunctions {
   public static final double TEXT_1 = 1.70158;
   public static final double TEXT_2 = 2.5949095;
   public static final double TEXT_3 = 2.70158;
   public static final double amount = Math.PI * 2.0 / 3.0;
   public static final double amount2 = Math.PI * 4.0 / 9.0;
   public static final EasingFunctions.EasingFunction easingFunction = var0 -> (float)(
      1.0 - Math.cos(var0 * EasingFunctions.amount9 / EasingFunctions.TEXT_106)
   );
   public static final EasingFunctions.EasingFunction easingFunction2 = var0 -> (float)Math.sin(
      var0 * EasingFunctions.amount8 / EasingFunctions.TEXT_105
   );
   public static final EasingFunctions.EasingFunction easingFunction3 = var0 -> (float)(
      -(Math.cos(EasingFunctions.amount7 * var0) - 1.0) / EasingFunctions.TEXT_104
   );
   public static final EasingFunctions.EasingFunction easingFunction4 = var0 -> (float)(1.0 - Math.sqrt(1.0 - Math.pow(var0, EasingFunctions.TEXT_103)));
   public static final EasingFunctions.EasingFunction easingFunction5 = var0 -> (float)Math.sqrt(1.0 - Math.pow(var0 - 1.0, EasingFunctions.TEXT_102));
   public static final EasingFunctions.EasingFunction easingFunction6 = var0 -> (float)(
      var0 < EasingFunctions.TEXT_94
         ? (1.0 - Math.sqrt(1.0 - Math.pow(EasingFunctions.TEXT_95 * var0, EasingFunctions.TEXT_96))) / EasingFunctions.TEXT_97
         : (Math.sqrt(1.0 - Math.pow(EasingFunctions.TEXT_98 * var0 + EasingFunctions.TEXT_99, EasingFunctions.TEXT_100)) + 1.0)
            / EasingFunctions.TEXT_101
   );
   public static final EasingFunctions.EasingFunction easingFunction7 = var0 -> var0 != 0.0 && var0 != 1.0
      ? (float)(
         Math.pow(EasingFunctions.TEXT_89, EasingFunctions.TEXT_90 * var0 - EasingFunctions.TEXT_91)
            * Math.sin((var0 * EasingFunctions.TEXT_92 - EasingFunctions.TEXT_93) * EasingFunctions.amount6)
      )
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction8 = var0 -> var0 != 0.0 && var0 != 1.0
      ? (float)(
         Math.pow(EasingFunctions.TEXT_85, EasingFunctions.TEXT_86 * var0)
               * Math.sin((var0 * EasingFunctions.TEXT_87 - EasingFunctions.TEXT_88) * EasingFunctions.amount5)
            + 1.0
      )
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction9 = var0 -> var0 != 0.0 && var0 != 1.0
      ? (float)(
         var0 < EasingFunctions.TEXT_72
            ? -(
                  Math.pow(EasingFunctions.TEXT_73, EasingFunctions.TEXT_74 * var0 - EasingFunctions.TEXT_75)
                     * Math.sin((EasingFunctions.TEXT_76 * var0 - EasingFunctions.TEXT_77) * EasingFunctions.amount3)
               )
               / EasingFunctions.TEXT_78
            : Math.pow(EasingFunctions.TEXT_79, EasingFunctions.TEXT_80 * var0 + EasingFunctions.TEXT_81)
                  * Math.sin((EasingFunctions.TEXT_82 * var0 - EasingFunctions.TEXT_83) * EasingFunctions.amount4)
                  / EasingFunctions.TEXT_84
               + 1.0
      )
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction10 = var0 -> var0 != 0.0
      ? (float)Math.pow(EasingFunctions.TEXT_69, EasingFunctions.TEXT_70 * var0 - EasingFunctions.TEXT_71)
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction11 = var0 -> var0 != 1.0
      ? (float)(1.0 - Math.pow(EasingFunctions.TEXT_67, EasingFunctions.TEXT_68 * var0))
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction12 = var0 -> var0 != 0.0 && var0 != 1.0
      ? (float)(
         var0 < EasingFunctions.TEXT_57
            ? Math.pow(EasingFunctions.TEXT_58, EasingFunctions.TEXT_59 * var0 - EasingFunctions.TEXT_60) / EasingFunctions.TEXT_61
            : (EasingFunctions.TEXT_62 - Math.pow(EasingFunctions.TEXT_63, EasingFunctions.TEXT_64 * var0 + EasingFunctions.TEXT_65))
               / EasingFunctions.TEXT_66
      )
      : var0;
   public static final EasingFunctions.EasingFunction easingFunction13 = var0 -> (float)(
      EasingFunctions.TEXT_53 * Math.pow(var0, EasingFunctions.TEXT_54)
         - EasingFunctions.TEXT_55 * Math.pow(var0, EasingFunctions.TEXT_56)
   );
   public static final EasingFunctions.EasingFunction easingFunction14 = var0 -> (float)(
      1.0
         + EasingFunctions.TEXT_49 * Math.pow(var0 - 1.0, EasingFunctions.TEXT_50)
         + EasingFunctions.TEXT_51 * Math.pow(var0 - 1.0, EasingFunctions.TEXT_52)
   );
   public static final EasingFunctions.EasingFunction easingFunction15 = var0 -> var0;
   public static final EasingFunctions.EasingFunction easingFunction16 = var0 -> (float)(
      var0 < EasingFunctions.TEXT_34
         ? Math.pow(EasingFunctions.TEXT_35 * var0, EasingFunctions.TEXT_36)
            * (EasingFunctions.TEXT_37 * var0 - EasingFunctions.TEXT_38)
            / EasingFunctions.TEXT_39
         : (
               Math.pow(EasingFunctions.TEXT_40 * var0 - EasingFunctions.TEXT_41, EasingFunctions.TEXT_42)
                     * (EasingFunctions.TEXT_43 * (var0 * EasingFunctions.TEXT_44 - EasingFunctions.TEXT_45) + EasingFunctions.TEXT_46)
                  + EasingFunctions.TEXT_47
            )
            / EasingFunctions.TEXT_48
   );
   public static final EasingFunctions.EasingFunction easingFunction17 = var0 -> {
      float var1 = EasingFunctions.TEXT_20;
      float var2 = EasingFunctions.TEXT_21;
      if (var0 < 1.0 / var2) {
         return (float)(var1 * Math.pow(var0, EasingFunctions.TEXT_22));
      } else {
         return var0 < EasingFunctions.TEXT_23 / var2
            ? (float)(var1 * Math.pow(var0 - EasingFunctions.TEXT_24 / var2, EasingFunctions.TEXT_25) + EasingFunctions.TEXT_26)
            : (float)(
               var0 < EasingFunctions.TEXT_27 / var2
                  ? var1 * Math.pow(var0 - EasingFunctions.TEXT_28 / var2, EasingFunctions.TEXT_29) + EasingFunctions.TEXT_30
                  : var1 * Math.pow(var0 - EasingFunctions.TEXT_31 / var2, EasingFunctions.TEXT_32) + EasingFunctions.TEXT_33
            );
      }
   };
   public static final EasingFunctions.EasingFunction easingFunction18 = var0 -> (float)(1.0 - easingFunction17.ease((float)(1.0 - var0)));
   public static final EasingFunctions.EasingFunction easingFunction19 = var0 -> (float)(
      var0 < EasingFunctions.TEXT_15
         ? (1.0 - easingFunction17.ease((float)(1.0 - EasingFunctions.TEXT_16 * var0))) / EasingFunctions.TEXT_17
         : (1.0 + easingFunction17.ease((float)(EasingFunctions.TEXT_18 * var0 - 1.0))) / EasingFunctions.TEXT_19
   );
   public static final EasingFunctions.EasingFunction easingFunction20 = var0 -> var0 < EasingFunctions.TEXT_10
      ? EasingFunctions.TEXT_11 * var0 * var0 * var0 * var0 * var0
      : (float)(1.0 - Math.pow(EasingFunctions.TEXT_12 * var0 + 2.0F, EasingFunctions.TEXT_13) / EasingFunctions.TEXT_14);
   public static final EasingFunctions.EasingFunction easingFunction21 = var0 -> (float)(
      var0 < EasingFunctions.TEXT_4
         ? EasingFunctions.TEXT_5 * var0 * var0 * var0
         : (var0 - 1.0)
               * (EasingFunctions.TEXT_6 * var0 - EasingFunctions.TEXT_7)
               * (EasingFunctions.TEXT_8 * var0 - EasingFunctions.TEXT_9)
            + 1.0
   );
   private static final double TEXT_4 = 0.5;
   private static final double TEXT_5 = 4.0;
   private static final double TEXT_6 = 2.0;
   private static final double TEXT_7 = 2.0;
   private static final double TEXT_8 = 2.0;
   private static final double TEXT_9 = 2.0;
   private static final double TEXT_10 = 0.5;
   private static final float TEXT_11 = 16.0F;
   private static final float TEXT_12 = -2.0F;
   private static final double TEXT_13 = 5.0;
   private static final double TEXT_14 = 2.0;
   private static final double TEXT_15 = 0.5;
   private static final double TEXT_16 = 2.0;
   private static final double TEXT_17 = 2.0;
   private static final double TEXT_18 = 2.0;
   private static final double TEXT_19 = 2.0;
   private static final float TEXT_20 = 7.5625F;
   private static final float TEXT_21 = 2.75F;
   private static final double TEXT_22 = 2.0;
   private static final double TEXT_23 = 2.0;
   private static final double TEXT_24 = 1.5;
   private static final double TEXT_25 = 2.0;
   private static final double TEXT_26 = 0.75;
   private static final double TEXT_27 = 2.5;
   private static final double TEXT_28 = 2.25;
   private static final double TEXT_29 = 2.0;
   private static final double TEXT_30 = 0.9375;
   private static final double TEXT_31 = 2.625;
   private static final double TEXT_32 = 2.0;
   private static final double TEXT_33 = 0.984375;
   private static final double TEXT_34 = 0.5;
   private static final double TEXT_35 = 2.0;
   private static final double TEXT_36 = 2.0;
   private static final double TEXT_37 = 7.189819;
   private static final double TEXT_38 = 2.5949095;
   private static final double TEXT_39 = 2.0;
   private static final double TEXT_40 = 2.0;
   private static final double TEXT_41 = 2.0;
   private static final double TEXT_42 = 2.0;
   private static final double TEXT_43 = 3.5949095;
   private static final double TEXT_44 = 2.0;
   private static final double TEXT_45 = 2.0;
   private static final double TEXT_46 = 2.5949095;
   private static final double TEXT_47 = 2.0;
   private static final double TEXT_48 = 2.0;
   private static final double TEXT_49 = 2.70158;
   private static final double TEXT_50 = 3.0;
   private static final double TEXT_51 = 1.70158;
   private static final double TEXT_52 = 2.0;
   private static final double TEXT_53 = 2.70158;
   private static final double TEXT_54 = 3.0;
   private static final double TEXT_55 = 1.70158;
   private static final double TEXT_56 = 2.0;
   private static final double TEXT_57 = 0.5;
   private static final double TEXT_58 = 2.0;
   private static final double TEXT_59 = 20.0;
   private static final double TEXT_60 = 10.0;
   private static final double TEXT_61 = 2.0;
   private static final double TEXT_62 = 2.0;
   private static final double TEXT_63 = 2.0;
   private static final double TEXT_64 = -20.0;
   private static final double TEXT_65 = 10.0;
   private static final double TEXT_66 = 2.0;
   private static final double TEXT_67 = 2.0;
   private static final double TEXT_68 = -10.0;
   private static final double TEXT_69 = 2.0;
   private static final double TEXT_70 = 10.0;
   private static final double TEXT_71 = 10.0;
   private static final double TEXT_72 = 0.5;
   private static final double TEXT_73 = 2.0;
   private static final double TEXT_74 = 20.0;
   private static final double TEXT_75 = 10.0;
   private static final double TEXT_76 = 20.0;
   private static final double TEXT_77 = 11.125;
   private static final double amount3 = Math.PI * 4.0 / 9.0;
   private static final double TEXT_78 = 2.0;
   private static final double TEXT_79 = 2.0;
   private static final double TEXT_80 = -20.0;
   private static final double TEXT_81 = 10.0;
   private static final double TEXT_82 = 20.0;
   private static final double TEXT_83 = 11.125;
   private static final double amount4 = Math.PI * 4.0 / 9.0;
   private static final double TEXT_84 = 2.0;
   private static final double TEXT_85 = 2.0;
   private static final double TEXT_86 = -10.0;
   private static final double TEXT_87 = 10.0;
   private static final double TEXT_88 = 0.75;
   private static final double amount5 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_89 = -2.0;
   private static final double TEXT_90 = 10.0;
   private static final double TEXT_91 = 10.0;
   private static final double TEXT_92 = 10.0;
   private static final double TEXT_93 = 10.75;
   private static final double amount6 = Math.PI * 2.0 / 3.0;
   private static final double TEXT_94 = 0.5;
   private static final double TEXT_95 = 2.0;
   private static final double TEXT_96 = 2.0;
   private static final double TEXT_97 = 2.0;
   private static final double TEXT_98 = -2.0;
   private static final double TEXT_99 = 2.0;
   private static final double TEXT_100 = 2.0;
   private static final double TEXT_101 = 2.0;
   private static final double TEXT_102 = 2.0;
   private static final double TEXT_103 = 2.0;
   private static final double amount7 = Math.PI;
   private static final double TEXT_104 = 2.0;
   private static final double amount8 = Math.PI;
   private static final double TEXT_105 = 2.0;
   private static final double amount9 = Math.PI;
   private static final double TEXT_106 = 2.0;

   @FunctionalInterface
   public interface EasingFunction {
      float ease(float var1);
   }
}
