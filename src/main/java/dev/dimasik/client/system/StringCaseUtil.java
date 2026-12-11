package dev.dimasik.client.system;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class StringCaseUtil {
   private static final Map<String, String> map = Map.ofEntries(
      Map.entry(StringCaseUtil.ACCEPT, StringCaseUtil.AKTSEPT),
      Map.entry(StringCaseUtil.AIM, StringCaseUtil.AIM2),
      Map.entry(StringCaseUtil.AIMBOT, StringCaseUtil.AIMBOT2),
      Map.entry(StringCaseUtil.ALERT, StringCaseUtil.ALERT2),
      Map.entry(StringCaseUtil.AMBIENCE, StringCaseUtil.AMBIENS),
      Map.entry(StringCaseUtil.ANIMATION, StringCaseUtil.ANIMATION2),
      Map.entry(StringCaseUtil.ANIMATIONS, StringCaseUtil.ANIMATIONS2),
      Map.entry(StringCaseUtil.ANTI, StringCaseUtil.ANTI2),
      Map.entry(StringCaseUtil.ARMOR, StringCaseUtil.ARMOR2),
      Map.entry(StringCaseUtil.ARROW, StringCaseUtil.ARROU),
      Map.entry(StringCaseUtil.ARROWS, StringCaseUtil.ARROUS),
      Map.entry(StringCaseUtil.ATMOSPHERE, StringCaseUtil.ATMOSFERA),
      Map.entry(StringCaseUtil.AURA, StringCaseUtil.AURA2),
      Map.entry(StringCaseUtil.AUTO, StringCaseUtil.AUTO2),
      Map.entry(StringCaseUtil.BLOCK, StringCaseUtil.BLOCK2),
      Map.entry(StringCaseUtil.BOOST, StringCaseUtil.BUST),
      Map.entry(StringCaseUtil.BOOSTER, StringCaseUtil.BUSTER),
      Map.entry(StringCaseUtil.BOX, StringCaseUtil.BOX2),
      Map.entry(StringCaseUtil.BREAK, StringCaseUtil.BREYK),
      Map.entry(StringCaseUtil.BUY, StringCaseUtil.BUY2),
      Map.entry(StringCaseUtil.CHAT, StringCaseUtil.CHAT2),
      Map.entry(StringCaseUtil.CHINA, StringCaseUtil.CHAYNA),
      Map.entry(StringCaseUtil.CIRCLE, StringCaseUtil.SERKL),
      Map.entry(StringCaseUtil.CLICK, StringCaseUtil.KLIK),
      Map.entry(StringCaseUtil.CLIENT, StringCaseUtil.KLIENT),
      Map.entry(StringCaseUtil.CONTRACT, StringCaseUtil.KONTRAKT),
      Map.entry(StringCaseUtil.CONTROLLER, StringCaseUtil.KONTROLLER),
      Map.entry(StringCaseUtil.CRITICALS, StringCaseUtil.KRITIKALS),
      Map.entry(StringCaseUtil.CROSSHAIR, StringCaseUtil.KROSSKHAIR),
      Map.entry(StringCaseUtil.CRYSTAL, StringCaseUtil.CRYSTAL2),
      Map.entry(StringCaseUtil.CUBE, StringCaseUtil.KUB),
      Map.entry(StringCaseUtil.CURSOR, StringCaseUtil.KURSOR),
      Map.entry(StringCaseUtil.CUSTOM, StringCaseUtil.KASTOM),
      Map.entry(StringCaseUtil.DOWN, StringCaseUtil.DAUN),
      Map.entry(StringCaseUtil.DOWNLOADER, StringCaseUtil.DAUNLOADER),
      Map.entry(StringCaseUtil.DUEL, StringCaseUtil.DUEL2),
      Map.entry(StringCaseUtil.DURABILITY, StringCaseUtil.DYURABILITI),
      Map.entry(StringCaseUtil.EFFECT, StringCaseUtil.EFFECT2),
      Map.entry(StringCaseUtil.EFFECTS, StringCaseUtil.EFFECTS2),
      Map.entry(StringCaseUtil.ELYTRA, StringCaseUtil.ELYTRA2),
      Map.entry(StringCaseUtil.EMOTES, StringCaseUtil.EMOUTS),
      Map.entry(StringCaseUtil.ENTITY, StringCaseUtil.ENTITI),
      Map.entry(StringCaseUtil.ESP, StringCaseUtil.ESP2),
      Map.entry(StringCaseUtil.EVENT, StringCaseUtil.IVENT),
      Map.entry(StringCaseUtil.EXPLOIT, StringCaseUtil.EKSPLOIT),
      Map.entry(StringCaseUtil.FAKE, StringCaseUtil.FEYK),
      Map.entry(StringCaseUtil.FAST, StringCaseUtil.FAST2),
      Map.entry(StringCaseUtil.FIELD, StringCaseUtil.FILD),
      Map.entry(StringCaseUtil.FIRE, StringCaseUtil.FAER),
      Map.entry(StringCaseUtil.FIREWORK, StringCaseUtil.FAERVORK),
      Map.entry(StringCaseUtil.FISH, StringCaseUtil.FISH2),
      Map.entry(StringCaseUtil.FLY, StringCaseUtil.FLAY),
      Map.entry(StringCaseUtil.FOG, StringCaseUtil.FOG2),
      Map.entry(StringCaseUtil.FUN, StringCaseUtil.FAN),
      Map.entry(StringCaseUtil.FUNTIME, StringCaseUtil.FANTAYM),
      Map.entry(StringCaseUtil.GHOST, StringCaseUtil.GOST),
      Map.entry(StringCaseUtil.GHOUL, StringCaseUtil.GUL),
      Map.entry(StringCaseUtil.GLIDE, StringCaseUtil.GLAYD),
      Map.entry(StringCaseUtil.GUI, StringCaseUtil.GUI2),
      Map.entry(StringCaseUtil.HAT, StringCaseUtil.KHET),
      Map.entry(StringCaseUtil.HEAD, StringCaseUtil.KHED),
      Map.entry(StringCaseUtil.HELPER, StringCaseUtil.KHELPER),
      Map.entry(StringCaseUtil.HIT, StringCaseUtil.KHIT),
      Map.entry(StringCaseUtil.HOLY, StringCaseUtil.KHOLI),
      Map.entry(StringCaseUtil.HUD, StringCaseUtil.KHUD),
      Map.entry(StringCaseUtil.IMPACT, StringCaseUtil.IMPAKT),
      Map.entry(StringCaseUtil.INVISIBLE, StringCaseUtil.INVIZIBL),
      Map.entry(StringCaseUtil.ITEM, StringCaseUtil.AYTEM),
      Map.entry(StringCaseUtil.JOINER, StringCaseUtil.DZHOYNER),
      Map.entry(StringCaseUtil.JUMP, StringCaseUtil.DZHAMP),
      Map.entry(StringCaseUtil.KEY, StringCaseUtil.KEY2),
      Map.entry(StringCaseUtil.KILL, StringCaseUtil.KILL2),
      Map.entry(StringCaseUtil.LAG, StringCaseUtil.LAG2),
      Map.entry(StringCaseUtil.LEAVE, StringCaseUtil.LIV),
      Map.entry(StringCaseUtil.LOOT, StringCaseUtil.LUT),
      Map.entry(StringCaseUtil.MARKERS, StringCaseUtil.MARKERY),
      Map.entry(StringCaseUtil.MIST, StringCaseUtil.MIST2),
      Map.entry(StringCaseUtil.MODE, StringCaseUtil.MOD),
      Map.entry(StringCaseUtil.MODEL, StringCaseUtil.MODEL2),
      Map.entry(StringCaseUtil.MOTION, StringCaseUtil.MOUSHN),
      Map.entry(StringCaseUtil.MOVE, StringCaseUtil.MUV),
      Map.entry(StringCaseUtil.NAME, StringCaseUtil.NEYM),
      Map.entry(StringCaseUtil.NO, StringCaseUtil.NOU),
      Map.entry(StringCaseUtil.NOVA, StringCaseUtil.NOVA2),
      Map.entry(StringCaseUtil.OPTIMIZER, StringCaseUtil.OPTIMIZER2),
      Map.entry(StringCaseUtil.OVERLAY, StringCaseUtil.OVERLEY),
      Map.entry(StringCaseUtil.PARTICLE, StringCaseUtil.PARTIKL),
      Map.entry(StringCaseUtil.PARTICLES, StringCaseUtil.PARTIKLY),
      Map.entry(StringCaseUtil.PEARL, StringCaseUtil.PERL),
      Map.entry(StringCaseUtil.PICTURE, StringCaseUtil.PIKCHA),
      Map.entry(StringCaseUtil.PLAYER, StringCaseUtil.PLAYER2),
      Map.entry(StringCaseUtil.POTION, StringCaseUtil.POUSHN),
      Map.entry(StringCaseUtil.PREDICTION, StringCaseUtil.PREDICT),
      Map.entry(StringCaseUtil.PROTECT, StringCaseUtil.PROTEKT),
      Map.entry(StringCaseUtil.PUSH, StringCaseUtil.PUSH2),
      Map.entry(StringCaseUtil.SATURATION, StringCaseUtil.SATURATSIYA),
      Map.entry(StringCaseUtil.SCROLLER, StringCaseUtil.SKROLLER),
      Map.entry(StringCaseUtil.SEE, StringCaseUtil.SI),
      Map.entry(StringCaseUtil.SHADER, StringCaseUtil.SHEYDER),
      Map.entry(StringCaseUtil.SKELETON, StringCaseUtil.SKELETON2),
      Map.entry(StringCaseUtil.SLOW, StringCaseUtil.SLOU),
      Map.entry(StringCaseUtil.SOUND, StringCaseUtil.SAUND),
      Map.entry(StringCaseUtil.SOUNDS, StringCaseUtil.SAUNDS),
      Map.entry(StringCaseUtil.SPEED, StringCaseUtil.SPID),
      Map.entry(StringCaseUtil.SPIDER, StringCaseUtil.SPAYDER),
      Map.entry(StringCaseUtil.SWAP, StringCaseUtil.SVAP),
      Map.entry(StringCaseUtil.SWING, StringCaseUtil.SVING),
      Map.entry(StringCaseUtil.TAG, StringCaseUtil.TEG),
      Map.entry(StringCaseUtil.TAGS, StringCaseUtil.TEGI),
      Map.entry(StringCaseUtil.TARGET, StringCaseUtil.TARGET2),
      Map.entry(StringCaseUtil.TESTER, StringCaseUtil.TESTER2),
      Map.entry(StringCaseUtil.THORS, StringCaseUtil.TORS),
      Map.entry(StringCaseUtil.TIME, StringCaseUtil.TAYM),
      Map.entry(StringCaseUtil.TIMER, StringCaseUtil.TIMER2),
      Map.entry(StringCaseUtil.TOOL, StringCaseUtil.TUL),
      Map.entry(StringCaseUtil.TOTEM, StringCaseUtil.TOTEM2),
      Map.entry(StringCaseUtil.TRACER, StringCaseUtil.TREYSER),
      Map.entry(StringCaseUtil.TRACERS, StringCaseUtil.TREYSERY),
      Map.entry(StringCaseUtil.TRACKER, StringCaseUtil.TREKER),
      Map.entry(StringCaseUtil.TRAIL, StringCaseUtil.TRAIL2),
      Map.entry(StringCaseUtil.TRAILS, StringCaseUtil.TRAILS2),
      Map.entry(StringCaseUtil.TRAP, StringCaseUtil.TRAP2),
      Map.entry(StringCaseUtil.VELOCITY, StringCaseUtil.VELOSITI),
      Map.entry(StringCaseUtil.VIEW, StringCaseUtil.VYU),
      Map.entry(StringCaseUtil.VOICE, StringCaseUtil.VOYS),
      Map.entry(StringCaseUtil.WEB, StringCaseUtil.VEB),
      Map.entry(StringCaseUtil.WORLD, StringCaseUtil.VORLD)
   );
   private static final String S = "\\s+";
   private static final String Z_Z = "([a-z])([A-Z])";
   private static final String TEXT_1 = "$1 $2";
   private static final String Z_Z_Z = "([A-Z]+)([A-Z][a-z])";
   private static final String TEXT_2 = "$1 $2";
   private static final String P_L_D = "([\\p{L}])(\\d)";
   private static final String TEXT_3 = "$1 $2";
   private static final String D_P_L = "(\\d)([\\p{L}])";
   private static final String TEXT_4 = "$1 $2";
   private static final String P_L_P = "[^\\p{L}\\p{N}]+";
   private static final String TEXT_5 = " ";
   private static final String TEXT_6 = " ";
   private static final String ZH = "zh";
   private static final String TS = "ts";
   private static final String CH = "ch";
   private static final String SH = "sh";
   private static final String SCH = "sch";
   private static final String YU = "yu";
   private static final String YA = "ya";
   private static final String S2 = "\\s+";
   private static final String SCH2 = "sch";
   private static final String TCH = "tch";
   private static final String AUT = "aut";
   private static final String AVT = "авт";
   private static final String KV = "кв";
   private static final String DZHA = "джа";
   private static final String AU = "ау";
   private static final String OU = "оу";
   private static final String DZH = "дж";
   private static final String KS = "кс";
   private static final String S3 = "\\s+";
   private static final String TEXT_7 = " ";
   private static final String ACCEPT = "accept";
   private static final String AKTSEPT = "акцепт";
   private static final String AIM = "aim";
   private static final String AIM2 = "аим";
   private static final String AIMBOT = "aimbot";
   private static final String AIMBOT2 = "аимбот";
   private static final String ALERT = "alert";
   private static final String ALERT2 = "алерт";
   private static final String AMBIENCE = "ambience";
   private static final String AMBIENS = "амбиенс";
   private static final String ANIMATION = "animation";
   private static final String ANIMATION2 = "анимация";
   private static final String ANIMATIONS = "animations";
   private static final String ANIMATIONS2 = "анимации";
   private static final String ANTI = "anti";
   private static final String ANTI2 = "анти";
   private static final String ARMOR = "armor";
   private static final String ARMOR2 = "армор";
   private static final String ARROW = "arrow";
   private static final String ARROU = "арроу";
   private static final String ARROWS = "arrows";
   private static final String ARROUS = "арроус";
   private static final String ATMOSPHERE = "atmosphere";
   private static final String ATMOSFERA = "атмосфера";
   private static final String AURA = "aura";
   private static final String AURA2 = "аура";
   private static final String AUTO = "auto";
   private static final String AUTO2 = "авто";
   private static final String BLOCK = "block";
   private static final String BLOCK2 = "блок";
   private static final String BOOST = "boost";
   private static final String BUST = "буст";
   private static final String BOOSTER = "booster";
   private static final String BUSTER = "бустер";
   private static final String BOX = "box";
   private static final String BOX2 = "бокс";
   private static final String BREAK = "break";
   private static final String BREYK = "брейк";
   private static final String BUY = "buy";
   private static final String BUY2 = "бай";
   private static final String CHAT = "chat";
   private static final String CHAT2 = "чат";
   private static final String CHINA = "china";
   private static final String CHAYNA = "чайна";
   private static final String CIRCLE = "circle";
   private static final String SERKL = "серкл";
   private static final String CLICK = "click";
   private static final String KLIK = "клик";
   private static final String CLIENT = "client";
   private static final String KLIENT = "клиент";
   private static final String CONTRACT = "contract";
   private static final String KONTRAKT = "контракт";
   private static final String CONTROLLER = "controller";
   private static final String KONTROLLER = "контроллер";
   private static final String CRITICALS = "criticals";
   private static final String KRITIKALS = "критикалс";
   private static final String CROSSHAIR = "crosshair";
   private static final String KROSSKHAIR = "кроссхаир";
   private static final String CRYSTAL = "crystal";
   private static final String CRYSTAL2 = "кристалл";
   private static final String CUBE = "cube";
   private static final String KUB = "куб";
   private static final String CURSOR = "cursor";
   private static final String KURSOR = "курсор";
   private static final String CUSTOM = "custom";
   private static final String KASTOM = "кастом";
   private static final String DOWN = "down";
   private static final String DAUN = "даун";
   private static final String DOWNLOADER = "downloader";
   private static final String DAUNLOADER = "даунлоадер";
   private static final String DUEL = "duel";
   private static final String DUEL2 = "дуэль";
   private static final String DURABILITY = "durability";
   private static final String DYURABILITI = "дюрабилити";
   private static final String EFFECT = "effect";
   private static final String EFFECT2 = "эффект";
   private static final String EFFECTS = "effects";
   private static final String EFFECTS2 = "эффекты";
   private static final String ELYTRA = "elytra";
   private static final String ELYTRA2 = "элитра";
   private static final String EMOTES = "emotes";
   private static final String EMOUTS = "эмоутс";
   private static final String ENTITY = "entity";
   private static final String ENTITI = "энтити";
   private static final String ESP = "esp";
   private static final String ESP2 = "есп";
   private static final String EVENT = "event";
   private static final String IVENT = "ивент";
   private static final String EXPLOIT = "exploit";
   private static final String EKSPLOIT = "эксплоит";
   private static final String FAKE = "fake";
   private static final String FEYK = "фейк";
   private static final String FAST = "fast";
   private static final String FAST2 = "фаст";
   private static final String FIELD = "field";
   private static final String FILD = "филд";
   private static final String FIRE = "fire";
   private static final String FAER = "фаер";
   private static final String FIREWORK = "firework";
   private static final String FAERVORK = "фаерворк";
   private static final String FISH = "fish";
   private static final String FISH2 = "фиш";
   private static final String FLY = "fly";
   private static final String FLAY = "флай";
   private static final String FOG = "fog";
   private static final String FOG2 = "фог";
   private static final String FUN = "fun";
   private static final String FAN = "фан";
   private static final String FUNTIME = "funtime";
   private static final String FANTAYM = "фантайм";
   private static final String GHOST = "ghost";
   private static final String GOST = "гост";
   private static final String GHOUL = "ghoul";
   private static final String GUL = "гуль";
   private static final String GLIDE = "glide";
   private static final String GLAYD = "глайд";
   private static final String GUI = "gui";
   private static final String GUI2 = "гуи";
   private static final String HAT = "hat";
   private static final String KHET = "хэт";
   private static final String HEAD = "head";
   private static final String KHED = "хед";
   private static final String HELPER = "helper";
   private static final String KHELPER = "хелпер";
   private static final String HIT = "hit";
   private static final String KHIT = "хит";
   private static final String HOLY = "holy";
   private static final String KHOLI = "холи";
   private static final String HUD = "hud";
   private static final String KHUD = "худ";
   private static final String IMPACT = "impact";
   private static final String IMPAKT = "импакт";
   private static final String INVISIBLE = "invisible";
   private static final String INVIZIBL = "инвизибл";
   private static final String ITEM = "item";
   private static final String AYTEM = "айтем";
   private static final String JOINER = "joiner";
   private static final String DZHOYNER = "джойнер";
   private static final String JUMP = "jump";
   private static final String DZHAMP = "джамп";
   private static final String KEY = "key";
   private static final String KEY2 = "кей";
   private static final String KILL = "kill";
   private static final String KILL2 = "килл";
   private static final String LAG = "lag";
   private static final String LAG2 = "лаг";
   private static final String LEAVE = "leave";
   private static final String LIV = "лив";
   private static final String LOOT = "loot";
   private static final String LUT = "лут";
   private static final String MARKERS = "markers";
   private static final String MARKERY = "маркеры";
   private static final String MIST = "mist";
   private static final String MIST2 = "мист";
   private static final String MODE = "mode";
   private static final String MOD = "мод";
   private static final String MODEL = "model";
   private static final String MODEL2 = "модель";
   private static final String MOTION = "motion";
   private static final String MOUSHN = "моушн";
   private static final String MOVE = "move";
   private static final String MUV = "мув";
   private static final String NAME = "name";
   private static final String NEYM = "нейм";
   private static final String NO = "no";
   private static final String NOU = "ноу";
   private static final String NOVA = "nova";
   private static final String NOVA2 = "нова";
   private static final String OPTIMIZER = "optimizer";
   private static final String OPTIMIZER2 = "оптимизер";
   private static final String OVERLAY = "overlay";
   private static final String OVERLEY = "оверлей";
   private static final String PARTICLE = "particle";
   private static final String PARTIKL = "партикл";
   private static final String PARTICLES = "particles";
   private static final String PARTIKLY = "партиклы";
   private static final String PEARL = "pearl";
   private static final String PERL = "перл";
   private static final String PICTURE = "picture";
   private static final String PIKCHA = "пикча";
   private static final String PLAYER = "player";
   private static final String PLAYER2 = "плеер";
   private static final String POTION = "potion";
   private static final String POUSHN = "поушн";
   private static final String PREDICTION = "prediction";
   private static final String PREDICT = "предикт";
   private static final String PROTECT = "protect";
   private static final String PROTEKT = "протект";
   private static final String PUSH = "push";
   private static final String PUSH2 = "пуш";
   private static final String SATURATION = "saturation";
   private static final String SATURATSIYA = "сатурация";
   private static final String SCROLLER = "scroller";
   private static final String SKROLLER = "скроллер";
   private static final String SEE = "see";
   private static final String SI = "си";
   private static final String SHADER = "shader";
   private static final String SHEYDER = "шейдер";
   private static final String SKELETON = "skeleton";
   private static final String SKELETON2 = "скелетон";
   private static final String SLOW = "slow";
   private static final String SLOU = "слоу";
   private static final String SOUND = "sound";
   private static final String SAUND = "саунд";
   private static final String SOUNDS = "sounds";
   private static final String SAUNDS = "саундс";
   private static final String SPEED = "speed";
   private static final String SPID = "спид";
   private static final String SPIDER = "spider";
   private static final String SPAYDER = "спайдер";
   private static final String SWAP = "swap";
   private static final String SVAP = "свап";
   private static final String SWING = "swing";
   private static final String SVING = "свинг";
   private static final String TAG = "tag";
   private static final String TEG = "тег";
   private static final String TAGS = "tags";
   private static final String TEGI = "теги";
   private static final String TARGET = "target";
   private static final String TARGET2 = "таргет";
   private static final String TESTER = "tester";
   private static final String TESTER2 = "тестер";
   private static final String THORS = "thors";
   private static final String TORS = "торс";
   private static final String TIME = "time";
   private static final String TAYM = "тайм";
   private static final String TIMER = "timer";
   private static final String TIMER2 = "таймер";
   private static final String TOOL = "tool";
   private static final String TUL = "тул";
   private static final String TOTEM = "totem";
   private static final String TOTEM2 = "тотем";
   private static final String TRACER = "tracer";
   private static final String TREYSER = "трейсер";
   private static final String TRACERS = "tracers";
   private static final String TREYSERY = "трейсеры";
   private static final String TRACKER = "tracker";
   private static final String TREKER = "трекер";
   private static final String TRAIL = "trail";
   private static final String TRAIL2 = "трейл";
   private static final String TRAILS = "trails";
   private static final String TRAILS2 = "трейлы";
   private static final String TRAP = "trap";
   private static final String TRAP2 = "трап";
   private static final String VELOCITY = "velocity";
   private static final String VELOSITI = "велосити";
   private static final String VIEW = "view";
   private static final String VYU = "вью";
   private static final String VOICE = "voice";
   private static final String VOYS = "войс";
   private static final String WEB = "web";
   private static final String VEB = "веб";
   private static final String WORLD = "world";
   private static final String VORLD = "ворлд";

   public static boolean containsIgnoreCase(String var0, String var1) {
      return findBestMatch(var0, var1) >= 0;
   }

   private static void addWords(Set<String> var0, String var1) {
      if (!var1.isEmpty()) {
         String[] var2 = var1.split(S2);
         StringBuilder var3 = new StringBuilder();
         boolean var4 = false;

         for (String var8 : var2) {
            if (!var8.isEmpty()) {
               if (!var3.isEmpty()) {
                  var3.append(' ');
               }

               String var9 = map.get(var8);
               if (var9 != null) {
                  var3.append(var9);
                  var4 = true;
               } else {
                  var3.append(capitalize(var8, false));
               }
            }
         }

         if (var4) {
            addNormalized(var0, var3.toString());
            addNormalized(var0, toLowerCase(var3.toString()));
         }
      }
   }

   private static boolean matchesAt(String var0, int var1, String var2) {
      return var1 + var2.length() <= var0.length() && var0.regionMatches(var1, var2, 0, var2.length());
   }

   public static Set<String> variants(String var0, boolean var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      if (var0 != null && !var0.isEmpty()) {
         String var3 = normalize2(var0);
         addNormalized(var2, var0);
         addNormalized(var2, var3);
         addNormalized(var2, toLowerCase(var0));
         addNormalized(var2, toLowerCase(var3));
         if (!var1) {
            return var2;
         }

         for (boolean var7 : new boolean[]{false, true}) {
            String var8 = capitalize(normalize(var0), var7);
            String var9 = capitalize(normalize(var3), var7);
            addNormalized(var2, var8);
            addNormalized(var2, var9);
            addNormalized(var2, toLowerCase(var8));
            addNormalized(var2, toLowerCase(var9));
         }

         addWords(var2, normalize(var3));
         addNormalized(var2, transliterate(normalize(var0)));
         addNormalized(var2, transliterate(normalize(var3)));
         return var2;
      } else {
         return var2;
      }
   }

   public static String normalize(String var0) {
      return var0 != null && !var0.isEmpty() ? var0.toLowerCase(Locale.ROOT).replace('ё', 'е').trim() : "";
   }

   public static String toLowerCase(String var0) {
      return normalize(var0).replace(TEXT_6, "");
   }

   private static boolean containsWord(String var0, String var1) {
      if (!var0.equals(var1) && !var0.startsWith(var1)) {
         for (String var5 : var0.split(S3)) {
            if (var5.startsWith(var1)) {
               return true;
            }

            if (var1.length() >= 3 && var5.contains(var1)) {
               return true;
            }
         }

         String var6 = var0.replace(TEXT_7, "");
         return var6.startsWith(var1) ? true : var1.length() >= 3 && var6.contains(var1);
      } else {
         return true;
      }
   }

   private static boolean containsAny(Set<String> var0, String var1) {
      for (String var3 : getCaseVariants(var1)) {
         for (String var5 : var0) {
            if (containsWord(var5, var3)) {
               return true;
            }
         }
      }

      return false;
   }

   private StringCaseUtil() {
   }

   private static boolean isLowercase(char var0) {
      return var0 >= 'a' && var0 <= 'z';
   }

   private static boolean isWordEnd(String var0, int var1) {
      int var2 = var1 + 1;
      return var2 >= var0.length() || !Character.isLetter(var0.charAt(var2));
   }

   public static String capitalize(String var0, boolean var1) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var2 = new StringBuilder(var0.length());
         boolean var3 = true;
         int var4 = 0;

         while (var4 < var0.length()) {
            char var5 = var0.charAt(var4);
            if (!isLowercase(var5)) {
               if (var5 >= 1072 && var5 <= 1103) {
                  var2.append(var5);
                  var3 = false;
               } else if (var5 == 1105) {
                  var2.append('е');
                  var3 = false;
               } else {
                  var2.append(var5);
                  var3 = Character.isWhitespace(var5);
               }

               var4++;
            } else {
               int var6 = appendTransliterated(var2, var0, var4, var3, var1);
               var4 += var6;
               var3 = false;
            }
         }

         return var2.toString();
      } else {
         return "";
      }
   }

   private static void addNormalized(Set<String> var0, String var1) {
      String var2 = normalize(var1);
      if (!var2.isEmpty()) {
         var0.add(var2);
      }
   }

   public static String transliterate(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var1 = new StringBuilder(var0.length());

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            switch (var3) {
               case 'а':
                  var1.append('a');
                  break;
               case 'б':
                  var1.append('b');
                  break;
               case 'в':
                  var1.append('v');
                  break;
               case 'г':
                  var1.append('g');
                  break;
               case 'д':
                  var1.append('d');
                  break;
               case 'е':
               case 'э':
               case 'ё':
                  var1.append('e');
                  break;
               case 'ж':
                  var1.append(ZH);
                  break;
               case 'з':
                  var1.append('z');
                  break;
               case 'и':
               case 'й':
               case 'ы':
                  var1.append('i');
                  break;
               case 'к':
                  var1.append('k');
                  break;
               case 'л':
                  var1.append('l');
                  break;
               case 'м':
                  var1.append('m');
                  break;
               case 'н':
                  var1.append('n');
                  break;
               case 'о':
                  var1.append('o');
                  break;
               case 'п':
                  var1.append('p');
                  break;
               case 'р':
                  var1.append('r');
                  break;
               case 'с':
                  var1.append('s');
                  break;
               case 'т':
                  var1.append('t');
                  break;
               case 'у':
                  var1.append('u');
                  break;
               case 'ф':
                  var1.append('f');
                  break;
               case 'х':
                  var1.append('h');
                  break;
               case 'ц':
                  var1.append(TS);
                  break;
               case 'ч':
                  var1.append(CH);
                  break;
               case 'ш':
                  var1.append(SH);
                  break;
               case 'щ':
                  var1.append(SCH);
               case 'ъ':
               case 'ь':
                  break;
               case 'ю':
                  var1.append(YU);
                  break;
               case 'я':
                  var1.append(YA);
                  break;
               case 'ѐ':
               default:
                  var1.append(var3);
            }
         }

         return var1.toString();
      } else {
         return "";
      }
   }

   private static int getMatchScore(String var0, String var1) {
      if (var1.equals(var0)) {
         return 1000;
      }

      if (var1.startsWith(var0)) {
         return 800 - Math.min(var1.length(), 80);
      }

      int var2 = var1.indexOf(var0);
      return var2 >= 0 ? 600 - var2 : 0;
   }

   private static int appendTransliterated(StringBuilder var0, String var1, int var2, boolean var3, boolean var4) {
      int var5 = var1.length() - var2;
      char var6 = var1.charAt(var2);
      char var7 = var5 > 1 ? var1.charAt(var2 + 1) : '\u0000';
      if (matchesAt(var1, var2, SCH2)) {
         var0.append('щ');
         return 3;
      }

      if (matchesAt(var1, var2, TCH)) {
         var0.append('ч');
         return 3;
      }

      if (matchesAt(var1, var2, AUT)) {
         var0.append(AVT);
         return 3;
      }

      if (var6 == 'p' && var7 == 'h') {
         var0.append('ф');
         return 2;
      }

      if (var6 == 't' && var7 == 'h') {
         var0.append('т');
         return 2;
      }

      if (var6 == 'c' && var7 == 'h') {
         var0.append('ч');
         return 2;
      }

      if (var6 == 's' && var7 == 'h') {
         var0.append('ш');
         return 2;
      }

      if (var6 == 'c' && var7 == 'k') {
         var0.append('к');
         return 2;
      }

      if (var6 == 'q' && var7 == 'u') {
         var0.append(KV);
         return 2;
      }

      if (var6 == 'w' && var7 == 'h') {
         var0.append('в');
         return 2;
      }

      if (var6 == 'k' && var7 == 'h') {
         var0.append('х');
         return 2;
      }

      if (var6 == 'z' && var7 == 'h') {
         var0.append('ж');
         return 2;
      }

      if (var6 == 'g' && var7 == 'h') {
         var0.append('г');
         return 2;
      }

      if (var6 == 'j' && var7 == 'u') {
         var0.append(DZHA);
         return 2;
      }

      if (var6 == 'e' && var7 == 'e') {
         var0.append('и');
         return 2;
      }

      if (var6 == 'o' && var7 == 'o') {
         var0.append('у');
         return 2;
      }

      if (var6 == 'o' && var7 == 'u') {
         var0.append(AU);
         return 2;
      }

      if (var6 == 'e' && var7 == 'a') {
         var0.append('е');
         return 2;
      }

      if (var6 == 'o' && var7 == 'w') {
         var0.append(OU);
         return 2;
      }

      if (var6 == 'y' && var7 == 'o') {
         var0.append('е');
         return 2;
      }

      if (var6 == 'y' && var7 == 'u') {
         var0.append('ю');
         return 2;
      }

      if (var6 == 'y' && var7 == 'a') {
         var0.append('я');
         return 2;
      }

      if (var6 == 'y' && var7 == 'e') {
         var0.append('е');
         return 2;
      }

      switch (var6) {
         case 'a':
            var0.append('а');
            break;
         case 'b':
            var0.append('б');
            break;
         case 'c':
            var0.append((char)(var7 != 'e' && var7 != 'i' && var7 != 'y' ? 'к' : 'с'));
            break;
         case 'd':
            var0.append('д');
            break;
         case 'e':
            var0.append((char)(var3 && !var4 ? 'э' : 'е'));
            break;
         case 'f':
            var0.append('ф');
            break;
         case 'g':
            var0.append('г');
            break;
         case 'h':
            var0.append('х');
            break;
         case 'i':
            var0.append('и');
            break;
         case 'j':
            var0.append(DZH);
            break;
         case 'k':
            var0.append('к');
            break;
         case 'l':
            var0.append('л');
            break;
         case 'm':
            var0.append('м');
            break;
         case 'n':
            var0.append('н');
            break;
         case 'o':
            var0.append('о');
            break;
         case 'p':
            var0.append('п');
            break;
         case 'q':
            var0.append('к');
            break;
         case 'r':
            var0.append('р');
            break;
         case 's':
            var0.append('с');
            break;
         case 't':
            var0.append('т');
            break;
         case 'u':
            var0.append('у');
            break;
         case 'v':
            var0.append('в');
            break;
         case 'w':
            var0.append((char)(isWordEnd(var1, var2) ? 'у' : 'в'));
            break;
         case 'x':
            var0.append(KS);
            break;
         case 'y':
            var0.append('и');
            break;
         case 'z':
            var0.append('з');
            break;
         default:
            var0.append(var6);
      }

      return 1;
   }

   public static String normalize2(String var0) {
      return var0 != null && !var0.isEmpty()
         ? var0.replaceAll(Z_Z, TEXT_1)
            .replaceAll(Z_Z_Z, TEXT_2)
            .replaceAll(P_L_D, TEXT_3)
            .replaceAll(D_P_L, TEXT_4)
            .replaceAll(P_L_P, TEXT_5)
            .trim()
         : "";
   }

   private static Set<String> getCaseVariants(String var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      addNormalized(var1, var0);
      if (var0.length() < 2) {
         return var1;
      }

      addNormalized(var1, capitalize(var0, false));
      addNormalized(var1, capitalize(var0, true));
      addNormalized(var1, transliterate(var0));
      String var2 = map.get(var0);
      if (var2 != null) {
         addNormalized(var1, var2);
      }

      return var1;
   }

   public static Set<String> getVariants(String var0) {
      return variants(var0, true);
   }

   public static int findBestMatch(String var0, String... var1) {
      if (var0 != null && !var0.isEmpty() && var1 != null && var1.length != 0) {
         String var2 = normalize(var0);
         if (var2.isEmpty()) {
            return -1;
         }

         int var3 = toLowerCase(var2).length();
         boolean var4 = var3 >= 2;
         boolean var5 = var3 >= 3;
         LinkedHashSet var6 = new LinkedHashSet();
         LinkedHashSet var7 = new LinkedHashSet();
         boolean var8 = false;

         for (int var9 = 0; var9 < var1.length; var9++) {
            if (var9 <= 0 || var5) {
               String var10 = var1[var9];
               if (var10 != null && !var10.isEmpty()) {
                  var8 = true;
                  Set var11 = variants(var10, var4);
                  var6.addAll(var11);
                  if (var9 == 0) {
                     var7.addAll(var11);
                  }

                  String var12 = Translator.translate(var10);
                  if (var12 != null && !var12.isEmpty() && !var12.equals(var10)) {
                     Set var13 = variants(var12, var4);
                     var6.addAll(var13);
                     if (var9 == 0) {
                        var7.addAll(var13);
                     }
                  }
               }
            }
         }

         if (!var8) {
            return -1;
         }

         for (String var20 : var2.split(S)) {
            if (!var20.isEmpty() && !containsAny(var6, var20)) {
               return -1;
            }
         }

         int var15 = 0;

         for (Object var19_obj : var7) {
            String var19 = (String)var19_obj;
            var15 = Math.max(var15, getMatchScore(var2, var19));
         }

         return var15 > 0 ? var15 : 300;
      } else {
         return -1;
      }
   }
}
