package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class RankRegistry {
   private static final Map<Integer, String> map = new HashMap<>();
   private static final Map<Integer, int[]> map2 = new HashMap<>();
   private static final boolean[] enableds = new boolean[RankRegistry.TEXT_2];
   private static final LinkedHashMap<Character, String> map3 = new LinkedHashMap<>();
   private static final int[] counts = new int[]{
      RankRegistry.TEXT_3,
      RankRegistry.TEXT_4,
      RankRegistry.TEXT_5,
      RankRegistry.TEXT_6,
      RankRegistry.TEXT_7,
      RankRegistry.TEXT_8,
      RankRegistry.TEXT_9,
      RankRegistry.TEXT_10,
      RankRegistry.TEXT_11,
      RankRegistry.TEXT_12,
      RankRegistry.TEXT_13,
      RankRegistry.TEXT_14,
      RankRegistry.TEXT_15,
      RankRegistry.TEXT_16,
      RankRegistry.TEXT_17,
      RankRegistry.TEXT_18,
      RankRegistry.TEXT_19,
      RankRegistry.TEXT_20,
      RankRegistry.TEXT_21,
      RankRegistry.TEXT_22,
      RankRegistry.TEXT_23,
      RankRegistry.TEXT_24,
      RankRegistry.TEXT_25,
      RankRegistry.TEXT_26,
      RankRegistry.TEXT_27,
      RankRegistry.TEXT_28,
      RankRegistry.TEXT_29,
      RankRegistry.TEXT_30
   };
   private static final int TEXT_1 = 42240;
   private static final String RANK = "rank";
   private static final int TEXT_2 = 65536;
   private static final int TEXT_3 = 42240;
   private static final int TEXT_4 = 42244;
   private static final int TEXT_5 = 42248;
   private static final int TEXT_6 = 42258;
   private static final int TEXT_7 = 42262;
   private static final int TEXT_8 = 42272;
   private static final int TEXT_9 = 42276;
   private static final int TEXT_10 = 42280;
   private static final int TEXT_11 = 42336;
   private static final int TEXT_12 = 42290;
   private static final int TEXT_13 = 42294;
   private static final int TEXT_14 = 42308;
   private static final int TEXT_15 = 42326;
   private static final int TEXT_16 = 42312;
   private static final int TEXT_17 = 42304;
   private static final int TEXT_18 = 42322;
   private static final int TEXT_19 = 42249;
   private static final int TEXT_20 = 42259;
   private static final int TEXT_21 = 42263;
   private static final int TEXT_22 = 42273;
   private static final int TEXT_23 = 42277;
   private static final int TEXT_24 = 42281;
   private static final int TEXT_25 = 42291;
   private static final int TEXT_26 = 42295;
   private static final int TEXT_27 = 42241;
   private static final int TEXT_28 = 42245;
   private static final int TEXT_29 = 42313;
   private static final int TEXT_30 = 42313;
   private static final int TEXT_31 = 42240;
   private static final String PLAYER = "PLAYER";
   private static final int TEXT_32 = 42244;
   private static final String HERO = "HERO";
   private static final int TEXT_33 = 42248;
   private static final String TITAN = "TITAN";
   private static final int TEXT_34 = 42258;
   private static final String AVENGER = "AVENGER";
   private static final int TEXT_35 = 42262;
   private static final String OVERLORD = "OVERLORD";
   private static final int TEXT_36 = 42272;
   private static final String MAGISTER = "MAGISTER";
   private static final int TEXT_37 = 42276;
   private static final String IMPERATOR = "IMPERATOR";
   private static final int TEXT_38 = 42280;
   private static final String DRAGON = "DRAGON";
   private static final int TEXT_39 = 42336;
   private static final String D_HELPER = "D.HELPER";
   private static final int TEXT_40 = 42290;
   private static final String BULL = "BULL";
   private static final int TEXT_41 = 42294;
   private static final String TIGER = "TIGER";
   private static final int TEXT_42 = 42308;
   private static final String DRACULA = "DRACULA";
   private static final int TEXT_43 = 42326;
   private static final String BUNNY = "BUNNY";
   private static final int TEXT_44 = 42312;
   private static final String COBRA = "COBRA";
   private static final int TEXT_45 = 42304;
   private static final String HYDRA = "HYDRA";
   private static final int TEXT_46 = 42322;
   private static final String RABBIT = "RABBIT";
   private static final int TEXT_47 = 42249;
   private static final String HELPER = "HELPER";
   private static final int TEXT_48 = 42259;
   private static final String ML_MODER = "ML.MODER";
   private static final int TEXT_49 = 42263;
   private static final String MODER = "MODER";
   private static final int TEXT_50 = 42273;
   private static final String MODER2 = "MODER+";
   private static final int TEXT_51 = 42277;
   private static final String ST_MODER = "ST.MODER";
   private static final int TEXT_52 = 42281;
   private static final String GL_MODER = "GL.MODER";
   private static final int TEXT_53 = 42291;
   private static final String ML_ADMIN = "ML.ADMIN";
   private static final int TEXT_54 = 42295;
   private static final String ADMIN = "ADMIN";
   private static final int TEXT_55 = 42241;
   private static final String MEDIA = "MEDIA";
   private static final int TEXT_56 = 42245;
   private static final String YT = "YT";
   private static final int TEXT_57 = 42305;
   private static final String GOD = "GOD";
   private static final int TEXT_58 = 42313;
   private static final String PEGAS = "PEGAS";
   private static final int TEXT_59 = 42309;
   private static final String VAMPIRE = "VAMPIRE";
   private static final String TEXT_60 = "~";
   private static final String TEXT_61 = "&";
   private static final String TEXT_62 = "A";
   private static final String B = "B";
   private static final String C = "C";
   private static final String D = "D";
   private static final String E = "E";
   private static final int TEXT_63 = 42800;
   private static final String F = "F";
   private static final String G = "G";
   private static final String H = "H";
   private static final String I = "I";
   private static final String J = "J";
   private static final String K = "K";
   private static final String L = "L";
   private static final String M = "M";
   private static final String N = "N";
   private static final String O = "O";
   private static final String P = "P";
   private static final String Q = "Q";
   private static final String R = "R";
   private static final String T = "T";
   private static final String U = "U";
   private static final int TEXT_64 = 42801;
   private static final String S = "S";
   private static final String V = "V";
   private static final String W = "W";
   private static final String X = "X";
   private static final String Y = "Y";
   private static final String Z = "Z";
   private static final int TEXT_65 = 42240;
   private static final int TEXT_66 = 42244;
   private static final int TEXT_67 = 42248;
   private static final int TEXT_68 = 42258;
   private static final int TEXT_69 = 42262;
   private static final int TEXT_70 = 42272;
   private static final int TEXT_71 = 42276;
   private static final int TEXT_72 = 42280;
   private static final int TEXT_73 = 42336;
   private static final int TEXT_74 = 42290;
   private static final int TEXT_75 = 42294;
   private static final int TEXT_76 = 42308;
   private static final int TEXT_77 = 42326;
   private static final int TEXT_78 = 42312;
   private static final int TEXT_79 = 42304;
   private static final int TEXT_80 = 42322;
   private static final int TEXT_81 = 42249;
   private static final int TEXT_82 = 42259;
   private static final int TEXT_83 = 42263;
   private static final int TEXT_84 = 42273;
   private static final int TEXT_85 = 42277;
   private static final int TEXT_86 = 42281;
   private static final int TEXT_87 = 42291;
   private static final int TEXT_88 = 42295;
   private static final int TEXT_89 = 42241;
   private static final int TEXT_90 = 42245;
   private static final int TEXT_91 = 42305;
   private static final int TEXT_92 = 42309;
   private static final int TEXT_93 = 42313;
   private static final int TEXT_94 = 42240;
   private static final String PLAYER2 = "PLAYER";
   private static final int TEXT_95 = 42244;
   private static final String HERO2 = "HERO";
   private static final int TEXT_96 = 42248;
   private static final String TITAN2 = "TITAN";
   private static final int TEXT_97 = 42258;
   private static final String AVENGER2 = "AVENGER";
   private static final int TEXT_98 = 42262;
   private static final String OVERLORD2 = "OVERLORD";
   private static final int TEXT_99 = 42272;
   private static final String MAGISTER2 = "MAGISTER";
   private static final int TEXT_100 = 42276;
   private static final String IMPERATOR2 = "IMPERATOR";
   private static final int TEXT_101 = 42280;
   private static final String DRAGON2 = "DRAGON";
   private static final int TEXT_102 = 42336;
   private static final String D_HELPER2 = "D.HELPER";
   private static final int TEXT_103 = 42290;
   private static final String BULL2 = "BULL";
   private static final int TEXT_104 = 42294;
   private static final String TIGER2 = "TIGER";
   private static final int TEXT_105 = 42308;
   private static final String DRACULA2 = "DRACULA";
   private static final int TEXT_106 = 42326;
   private static final String BUNNY2 = "BUNNY";
   private static final int TEXT_107 = 42312;
   private static final String COBRA2 = "COBRA";
   private static final int TEXT_108 = 42304;
   private static final String HYDRA2 = "HYDRA";
   private static final int TEXT_109 = 42322;
   private static final String RABBIT2 = "RABBIT";
   private static final int TEXT_110 = 42249;
   private static final String HELPER2 = "HELPER";
   private static final int TEXT_111 = 42259;
   private static final String ML_MODER2 = "ML.MODER";
   private static final int TEXT_112 = 42263;
   private static final String MODER3 = "MODER";
   private static final int TEXT_113 = 42273;
   private static final String MODER4 = "MODER+";
   private static final int TEXT_114 = 42277;
   private static final String ST_MODER2 = "ST.MODER";
   private static final int TEXT_115 = 42281;
   private static final String GL_MODER2 = "GL.MODER";
   private static final int TEXT_116 = 42291;
   private static final String ML_ADMIN2 = "ML.ADMIN";
   private static final int TEXT_117 = 42295;
   private static final String ADMIN2 = "ADMIN";
   private static final int TEXT_118 = 42241;
   private static final String MEDIA2 = "MEDIA";
   private static final int TEXT_119 = 42245;
   private static final String YT2 = "YT";
   private static final int TEXT_120 = 42305;
   private static final String GOD2 = "GOD";
   private static final int TEXT_121 = 42313;
   private static final String PEGAS2 = "PEGAS";
   private static final int TEXT_122 = 42309;
   private static final String VAMPIRE2 = "VAMPIRE";

   public static String getName(int var0) {
      return map.get(var0);
   }

   public static boolean hasRank(char var0) {
      return map3.containsKey(var0);
   }

   public static String[] getRanks() {
      return map3.values().toArray(new String[0]);
   }

   public static boolean isValidRankId(int var0) {
      int var1 = var0 - TEXT_1;
      if (var1 >= 0 && var1 <= 99) {
         int var2 = var1 >>> 4;
         int var3 = var1 & 15;
         return var2 < 6 ? var3 <= 9 : var2 == 6 && var3 <= 3;
      } else {
         return false;
      }
   }

   public static String getRankName(int var0) {
      return map3.getOrDefault((char)var0, RANK);
   }

   public static int getRankColor(int var0, int var1, int var2, float var3, int var4) {
      if (var0 >= 0 && var0 < enableds.length && enableds[var0]) {
         int[] var5 = map2.get(var0);
         if (var5 == null) {
            return ColorHelper.withAlpha(var4, var3);
         }

         int var6 = var5[0];
         int var7 = var5[1];
         float var8 = var2 <= 1 ? 0.0F : (float)var1 / (var2 - 1);
         int var9 = ColorHelper.lerpColor(var6, var7, var8);
         return ColorHelper.withAlpha(var9, var3);
      } else {
         return ColorHelper.withAlpha(var4, var3);
      }
   }

   private static void putRankColors(char var0, int var1, int var2) {
      map2.put(Integer.valueOf(var0), new int[]{var1, var2});
   }

   static {
      for (int var3 : counts) {
         if (var3 >= 0 && var3 < enableds.length) {
            enableds[var3] = true;
         }
      }

      map.put(TEXT_31, PLAYER);
      map.put(TEXT_32, HERO);
      map.put(TEXT_33, TITAN);
      map.put(TEXT_34, AVENGER);
      map.put(TEXT_35, OVERLORD);
      map.put(TEXT_36, MAGISTER);
      map.put(TEXT_37, IMPERATOR);
      map.put(TEXT_38, DRAGON);
      map.put(TEXT_39, D_HELPER);
      map.put(TEXT_40, BULL);
      map.put(TEXT_41, TIGER);
      map.put(TEXT_42, DRACULA);
      map.put(TEXT_43, BUNNY);
      map.put(TEXT_44, COBRA);
      map.put(TEXT_45, HYDRA);
      map.put(TEXT_46, RABBIT);
      map.put(TEXT_47, HELPER);
      map.put(TEXT_48, ML_MODER);
      map.put(TEXT_49, MODER);
      map.put(TEXT_50, MODER2);
      map.put(TEXT_51, ST_MODER);
      map.put(TEXT_52, GL_MODER);
      map.put(TEXT_53, ML_ADMIN);
      map.put(TEXT_54, ADMIN);
      map.put(TEXT_55, MEDIA);
      map.put(TEXT_56, YT);
      map.put(TEXT_57, GOD);
      map.put(TEXT_58, PEGAS);
      map.put(TEXT_59, VAMPIRE);
      map.put(9679, TEXT_60);
      map.put(9733, TEXT_61);
      map.put(7424, TEXT_62);
      map.put(665, B);
      map.put(7428, C);
      map.put(7429, D);
      map.put(7431, E);
      map.put(TEXT_63, F);
      map.put(610, G);
      map.put(668, H);
      map.put(618, I);
      map.put(7434, J);
      map.put(7435, K);
      map.put(671, L);
      map.put(7437, M);
      map.put(628, N);
      map.put(7439, O);
      map.put(7448, P);
      map.put(491, Q);
      map.put(640, R);
      map.put(7451, T);
      map.put(7452, U);
      map.put(TEXT_64, S);
      map.put(7456, V);
      map.put(7457, W);
      map.put(7521, X);
      map.put(655, Y);
      map.put(7458, Z);
      putRankColors((char)TEXT_65, ColorHelper.packRgb(160, 160, 160), ColorHelper.packRgb(90, 90, 90));
      putRankColors((char)TEXT_66, ColorHelper.packRgb(130, 145, 255), ColorHelper.packRgb(70, 85, 200));
      putRankColors((char)TEXT_67, ColorHelper.packRgb(250, 235, 90), ColorHelper.packRgb(170, 145, 20));
      putRankColors((char)TEXT_68, ColorHelper.packRgb(140, 220, 90), ColorHelper.packRgb(60, 140, 40));
      putRankColors((char)TEXT_69, ColorHelper.packRgb(120, 255, 255), ColorHelper.packRgb(30, 170, 200));
      putRankColors((char)TEXT_70, ColorHelper.packRgb(230, 160, 90), ColorHelper.packRgb(150, 90, 30));
      putRankColors((char)TEXT_71, ColorHelper.packRgb(230, 90, 90), ColorHelper.packRgb(140, 30, 30));
      putRankColors((char)TEXT_72, ColorHelper.packRgb(255, 90, 245), ColorHelper.packRgb(170, 30, 160));
      putRankColors((char)TEXT_73, ColorHelper.packRgb(250, 235, 90), ColorHelper.packRgb(170, 145, 20));
      putRankColors((char)TEXT_74, ColorHelper.packRgb(160, 110, 230), ColorHelper.packRgb(80, 40, 150));
      putRankColors((char)TEXT_75, ColorHelper.packRgb(230, 160, 90), ColorHelper.packRgb(150, 90, 30));
      putRankColors((char)TEXT_76, ColorHelper.packRgb(230, 90, 90), ColorHelper.packRgb(140, 30, 30));
      putRankColors((char)TEXT_77, ColorHelper.packRgb(110, 110, 110), ColorHelper.packRgb(40, 40, 40));
      putRankColors((char)TEXT_78, ColorHelper.packRgb(160, 240, 110), ColorHelper.packRgb(80, 160, 50));
      putRankColors((char)TEXT_79, ColorHelper.packRgb(150, 190, 40), ColorHelper.packRgb(60, 90, 5));
      putRankColors((char)TEXT_80, ColorHelper.packRgb(160, 160, 160), ColorHelper.packRgb(90, 90, 90));
      putRankColors((char)TEXT_81, ColorHelper.packRgb(250, 235, 90), ColorHelper.packRgb(170, 145, 20));
      putRankColors((char)TEXT_82, ColorHelper.packRgb(130, 145, 255), ColorHelper.packRgb(70, 85, 200));
      putRankColors((char)TEXT_83, ColorHelper.packRgb(130, 145, 255), ColorHelper.packRgb(70, 85, 200));
      putRankColors((char)TEXT_84, ColorHelper.packRgb(160, 110, 230), ColorHelper.packRgb(80, 40, 150));
      putRankColors((char)TEXT_85, ColorHelper.packRgb(130, 145, 255), ColorHelper.packRgb(70, 85, 200));
      putRankColors((char)TEXT_86, ColorHelper.packRgb(160, 110, 230), ColorHelper.packRgb(80, 40, 150));
      putRankColors((char)TEXT_87, ColorHelper.packRgb(100, 190, 240), ColorHelper.packRgb(30, 100, 160));
      putRankColors((char)TEXT_88, ColorHelper.packRgb(230, 90, 90), ColorHelper.packRgb(140, 30, 30));
      putRankColors((char)TEXT_89, ColorHelper.packRgb(160, 110, 230), ColorHelper.packRgb(80, 40, 150));
      putRankColors((char)TEXT_90, ColorHelper.packRgb(255, 255, 255), ColorHelper.packRgb(180, 180, 180));
      putRankColors((char)TEXT_91, ColorHelper.packRgb(250, 235, 90), ColorHelper.packRgb(170, 145, 20));
      putRankColors((char)TEXT_92, ColorHelper.packRgb(200, 30, 30), ColorHelper.packRgb(90, 0, 0));
      putRankColors((char)TEXT_93, ColorHelper.packRgb(255, 230, 90), ColorHelper.packRgb(180, 130, 0));
      map3.put(Character.valueOf((char)TEXT_94), PLAYER2);
      map3.put(Character.valueOf((char)TEXT_95), HERO2);
      map3.put(Character.valueOf((char)TEXT_96), TITAN2);
      map3.put(Character.valueOf((char)TEXT_97), AVENGER2);
      map3.put(Character.valueOf((char)TEXT_98), OVERLORD2);
      map3.put(Character.valueOf((char)TEXT_99), MAGISTER2);
      map3.put(Character.valueOf((char)TEXT_100), IMPERATOR2);
      map3.put(Character.valueOf((char)TEXT_101), DRAGON2);
      map3.put(Character.valueOf((char)TEXT_102), D_HELPER2);
      map3.put(Character.valueOf((char)TEXT_103), BULL2);
      map3.put(Character.valueOf((char)TEXT_104), TIGER2);
      map3.put(Character.valueOf((char)TEXT_105), DRACULA2);
      map3.put(Character.valueOf((char)TEXT_106), BUNNY2);
      map3.put(Character.valueOf((char)TEXT_107), COBRA2);
      map3.put(Character.valueOf((char)TEXT_108), HYDRA2);
      map3.put(Character.valueOf((char)TEXT_109), RABBIT2);
      map3.put(Character.valueOf((char)TEXT_110), HELPER2);
      map3.put(Character.valueOf((char)TEXT_111), ML_MODER2);
      map3.put(Character.valueOf((char)TEXT_112), MODER3);
      map3.put(Character.valueOf((char)TEXT_113), MODER4);
      map3.put(Character.valueOf((char)TEXT_114), ST_MODER2);
      map3.put(Character.valueOf((char)TEXT_115), GL_MODER2);
      map3.put(Character.valueOf((char)TEXT_116), ML_ADMIN2);
      map3.put(Character.valueOf((char)TEXT_117), ADMIN2);
      map3.put(Character.valueOf((char)TEXT_118), MEDIA2);
      map3.put(Character.valueOf((char)TEXT_119), YT2);
      map3.put(Character.valueOf((char)TEXT_120), GOD2);
      map3.put(Character.valueOf((char)TEXT_121), PEGAS2);
      map3.put(Character.valueOf((char)TEXT_122), VAMPIRE2);
   }

   public static char getSymbol(String var0) {
      for (Entry var2 : map3.entrySet()) {
         if (((String)var2.getValue()).equalsIgnoreCase(var0)) {
            return (Character)var2.getKey();
         }
      }

      return map3.keySet().iterator().next();
   }
}
