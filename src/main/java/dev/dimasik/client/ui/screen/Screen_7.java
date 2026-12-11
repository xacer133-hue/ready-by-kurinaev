package dev.dimasik.client.ui.screen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.textures.FilterMode;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.ChatIconRenderer;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.ClickGuiConfig;
import dev.dimasik.client.system.EasingCurves;
import dev.dimasik.client.system.RoleBadges;
import dev.dimasik.client.system.CategoryAnimation;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.IrcMessenger;
import dev.dimasik.client.system.Fonts;
import dev.dimasik.client.system.ThemeColor;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class Screen_7 extends Screen {
   private static final float TEXT_6 = 0.7F;
   private static final float TEXT_7 = 20.0F;
   private static final float TEXT_8 = 27.0F;
   private static final float TEXT_9 = 16.0F;
   private static final float TEXT_10 = 38.0F;
   private static final float TEXT_11 = 34.0F;
   private static final float TEXT_12 = 24.0F;
   private static final float TEXT_13 = 16.0F;
   private static final float TEXT_14 = 6.0F;
   private static final float TEXT_15 = 15.0F;
   private static final float TEXT_16 = 28.0F;
   private static final float TEXT_17 = 18.0F;
   private static final float TEXT_18 = 12.0F;
   private static final int TEXT_19 = -1;
   private int count;
   private int count2;
   private int count3;
   private int count4;
   private int count5;
   private int count6;
   private int count7;
   private int count8;
   private int count9;
   private int count10;
   private int count11;
   private int count12;
   private int count13;
   private int count14;
   private final Map<String, String> map = new HashMap<>();
   private final Map<String, JsonObject> map2 = new HashMap<>();
   private long time2;
   private final long time3;
   private float value;
   private static final Map<String, Identifier> map3 = new HashMap<>();
   private final Map<Long, String> map4;
   private static final String[] texts = new String[]{
      Screen_7.TEXT_691, Screen_7.UD83D_UDC4D, Screen_7.UD83D_UDC4E, Screen_7.UD83D_UDD25, Screen_7.UD83E_UDD70, Screen_7.UD83D_UDC4F, Screen_7.UD83D_UDE01
   };
   private static final Identifier[] identifiers = IntStream.range(0, 7).mapToObj(var0 -> IdentifierFactory.getImageIdentifier("messenger/reaction_" + var0)).toArray(Identifier[]::new);
   private static final Vector4f[] colors = new Vector4f[]{
      new Vector4f(Screen_7.TEXT_692, Screen_7.TEXT_693, Screen_7.TEXT_694, Screen_7.TEXT_695).div(Screen_7.TEXT_696),
      new Vector4f(Screen_7.TEXT_697, 0.0F, Screen_7.TEXT_698, Screen_7.TEXT_699).div(Screen_7.TEXT_700),
      new Vector4f(Screen_7.TEXT_701, 0.0F, Screen_7.TEXT_702, Screen_7.TEXT_703).div(Screen_7.TEXT_704),
      new Vector4f(Screen_7.TEXT_705, 0.0F, Screen_7.TEXT_706, Screen_7.TEXT_707).div(Screen_7.TEXT_708),
      new Vector4f(Screen_7.TEXT_709, 0.0F, Screen_7.TEXT_710, Screen_7.TEXT_711).div(Screen_7.TEXT_712),
      new Vector4f(Screen_7.TEXT_713, 2.0F, Screen_7.TEXT_714, Screen_7.TEXT_715).div(Screen_7.TEXT_716),
      new Vector4f(Screen_7.TEXT_717, 0.0F, Screen_7.TEXT_718, Screen_7.TEXT_719).div(Screen_7.TEXT_720)
   };
   private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(Screen_7.HH_MM);
   private final Screen screen;
   private final IrcMessenger ircMessenger;
   private final List<Screen_7.SliderRow> sliderRowList;
   private final Map<String, EditBox> map5;
   private final Map<String, Identifier> map6;
   private final Set<String> textSet;
   private final Set<Long> longSet;
   private static final Map<String, List<String>> map7 = new LinkedHashMap<>();
   private EditBox editBox;
   private EditBox editBox2;
   private EditBox editBox3;
   private String text3;
   private String text4;
   private JsonObject json3;
   private JsonObject json4;
   private JsonObject json5;
   private JsonObject json6;
   private JsonObject json7;
   private float value2;
   private float value3;
   private float value4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private float value9;
   private float value10;
   private float value11;
   private float value12;
   private float value13;
   private float value14;
   private long time4;
   private float value15;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private boolean enabled5;
   private final CategoryAnimation animation3;
   private final CategoryAnimation animation4;
   private final CategoryAnimation animation5;
   private final CategoryAnimation animation6;
   private final Screen_7.ChatPeerEntry chatPeerEntry;
   private final Screen_7.ChatPeerEntry chatPeerEntry2;
   private final Screen_7.ChatPeerEntry chatPeerEntry3;
   private final CategoryAnimation[] animations;
   private String text5;
   private final List<Screen_7.EmoteEntry> emoteEntryList;
   private static final String MESSENDZHER = "Мессенджер";
   private static final long TEXT_20 = -1L;
   private static final String GLOBAL = "global";
   private static final long TEXT_21 = -1L;
   private static final float TEXT_22 = 10.0F;
   private static final float TEXT_23 = 12.0F;
   private static final float TEXT_24 = 12.0F;
   private static final float TEXT_25 = 12.0F;
   private static final float TEXT_26 = 0.28F;
   private static final float TEXT_27 = 0.2F;
   private static final float TEXT_28 = 0.55F;
   private static final float TEXT_29 = 0.22F;
   private static final float TEXT_30 = 255.0F;
   private static final float TEXT_31 = 0.12F;
   private static final String CHATS = "chats";
   private static final String PROFILE = "profile";
   private static final String PEOPLE = "people";
   private static final String PEER = "peer";
   private static final String SELF = "self";
   private static final String ID4 = "id";
   private static final String ROLE = "role";
   private static final String ROLE2 = "role";
   private static final String AUTHOR = "author";
   private static final String DEFAULT = "DEFAULT";
   private static final String MEDIA = "MEDIA";
   private static final String YOUTUBER = "YOUTUBER";
   private static final float TEXT_32 = 15.0F;
   private static final float TEXT_33 = 1.5F;
   private static final String ADMIN = "ADMIN";
   private static final String BETA = "BETA";
   private static final String YOUTUBER2 = "YOUTUBER";
   private static final int TEXT_34 = -36495;
   private static final int TEXT_35 = -10101362;
   private static final int TEXT_36 = -8992001;
   private static final String AUTHOR2 = "author";
   private static final String ID5 = "id";
   private static final String ID6 = "id";
   private static final String ID7 = "id";
   private static final String DELETED = "deleted";
   private static final String ADMIN2 = "ADMIN";
   private static final String BETA2 = "BETA";
   private static final String YOUTUBER3 = "YOUTUBER";
   private static final int TEXT_37 = -2424858;
   private static final int TEXT_38 = -2494209;
   private static final float TEXT_39 = 15.0F;
   private static final float TEXT_40 = 15.0F;
   private static final String NAME = "name";
   private static final String AUTHOR3 = "author";
   private static final float TEXT_41 = 8.0F;
   private static final float TEXT_42 = 15.0F;
   private static final float TEXT_43 = 8.0F;
   private static final float TEXT_44 = 15.0F;
   private static final float TEXT_45 = 0.001F;
   private static final long TEXT_46 = 2000000000L;
   private static final float value16 = 2.0E9F;
   private static final float TEXT_47 = 32.0F;
   private static final float TEXT_48 = 800.0F;
   private static final float TEXT_49 = 32.0F;
   private static final float TEXT_50 = 504.0F;
   private static final float TEXT_51 = 0.1F;
   private static final float TEXT_52 = 0.7F;
   private static final float TEXT_53 = 0.97F;
   private static final float TEXT_54 = 0.03F;
   private static final float TEXT_55 = 1142.8572F;
   private static final float TEXT_56 = 720.0F;
   private static final float TEXT_57 = 330.0F;
   private static final float TEXT_58 = 12.0F;
   private static final float TEXT_59 = 255.0F;
   private static final float TEXT_60 = 24.0F;
   private static final float TEXT_61 = 31.428572F;
   private static final float TEXT_62 = 28.571428F;
   private static final float TEXT_63 = 28.571428F;
   private static final float TEXT_64 = 28.571428F;
   private static final float TEXT_65 = 0.001F;
   private static final float TEXT_66 = 18.0F;
   private static final float TEXT_67 = 36.0F;
   private static final float TEXT_68 = 16.0F;
   private static final float TEXT_69 = 19.0F;
   private static final float TEXT_70 = 44.0F;
   private static final String BACK = "back";
   private static final String CHATY = "Чаты";
   private static final float TEXT_71 = 30.0F;
   private static final float TEXT_72 = 22.0F;
   private static final float TEXT_73 = 62.0F;
   private static final float TEXT_74 = 19.0F;
   private static final float TEXT_75 = 46.0F;
   private static final String COMPOSE = "compose";
   private static final float TEXT_76 = 16.0F;
   private static final float TEXT_77 = 78.0F;
   private static final float TEXT_78 = 32.0F;
   private static final float TEXT_79 = 38.0F;
   private static final String NAYTI_POLZOVATELYA = "Найти пользователя";
   private static final String SEARCH = "Поиск";
   private static final String SEARCH2 = "search";
   private static final float TEXT_80 = 128.0F;
   private static final float TEXT_81 = 87.0F;
   private static final String CHAT = "chat";
   private static final float TEXT_82 = 79.0F;
   private static final float TEXT_83 = 78.0F;
   private static final float TEXT_84 = 78.0F;
   private static final String PROFILE2 = "profile";
   private static final float TEXT_85 = 16.0F;
   private static final float TEXT_86 = 8.0F;
   private static final float TEXT_87 = 60.0F;
   private static final String GLOBAL2 = "global";
   private static final String TITLE = "title";
   private static final float TEXT_88 = 151.0F;
   private static final float TEXT_89 = 17.0F;
   private static final float TEXT_90 = 89.0F;
   private static final float TEXT_91 = 10.0F;
   private static final float TEXT_92 = 17.0F;
   private static final String PREVIEW = "preview";
   private static final String NACHNITE_PEREPISKU = "Начните переписку";
   private static final float TEXT_93 = 126.0F;
   private static final float TEXT_94 = 15.0F;
   private static final float TEXT_95 = 89.0F;
   private static final float TEXT_96 = 37.0F;
   private static final float TEXT_97 = 15.0F;
   private static final String UNREAD = "unread";
   private static final float TEXT_98 = 42.0F;
   private static final float TEXT_99 = 38.0F;
   private static final float TEXT_100 = 25.0F;
   private static final float TEXT_101 = 20.0F;
   private static final float TEXT_102 = 10.0F;
   private static final long TEXT_103 = 99L;
   private static final String TEXT_104 = "99+";
   private static final float TEXT_105 = 29.5F;
   private static final float TEXT_106 = 41.0F;
   private static final float TEXT_107 = 12.0F;
   private static final String TIME = "time";
   private static final String TIME2 = "time";
   private static final float TEXT_108 = 54.0F;
   private static final float TEXT_109 = 12.0F;
   private static final float TEXT_110 = 12.0F;
   private static final float TEXT_111 = 78.0F;
   private static final float TEXT_112 = 89.0F;
   private static final float TEXT_113 = 78.0F;
   private static final float TEXT_114 = 105.0F;
   private static final float TEXT_115 = 0.7F;
   private static final float TEXT_116 = 79.0F;
   private static final String NIKOGO_NE_NAYDENO = "Никого не найдено";
   private static final String PODKLYUCHENIE = "Подключение…";
   private static final float TEXT_117 = 22.0F;
   private static final float TEXT_118 = 25.0F;
   private static final float TEXT_119 = 12.0F;
   private static final float TEXT_120 = 77.0F;
   private static final float TEXT_121 = 16.0F;
   private static final float TEXT_122 = 32.0F;
   private static final float TEXT_123 = 61.0F;
   private static final float TEXT_124 = 30.0F;
   private static final float TEXT_125 = 4.0F;
   private static final float TEXT_126 = 3.0F;
   private static final float TEXT_127 = 4.0F;
   private static final float TEXT_128 = 3.0F;
   private static final float TEXT_129 = 8.0F;
   private static final float TEXT_130 = 53.0F;
   private static final float TEXT_131 = 16.0F;
   private static final float TEXT_132 = 3.0F;
   private static final String PEOPLE2 = "people";
   private static final String KONTAKTY = "Контакты";
   private static final float TEXT_133 = 3.0F;
   private static final float TEXT_134 = 3.0F;
   private static final String CHAT2 = "chat";
   private static final String CHATY2 = "Чаты";
   private static final float TEXT_135 = 3.0F;
   private static final float TEXT_136 = 3.0F;
   private static final String PERSON = "person";
   private static final String PROFIL = "Профиль";
   private static final String CHATS2 = "chats";
   private static final String TITLE2 = "title";
   private static final String CHAT3 = "chat";
   private static final String GLOBAL3 = "global";
   private static final String CHAT4 = "chat";
   private static final String GLOBAL4 = "global";
   private static final String TITLE3 = "title";
   private static final String OBSCHIY_CHAT = "Общий чат";
   private static final String PREVIEW2 = "preview";
   private static final String ALL_POLZOVATELI_DIMASIK = "Все пользователи Dimasik";
   private static final String PEOPLE3 = "people";
   private static final String ID8 = "id";
   private static final String CHAT5 = "chat";
   private static final String TITLE4 = "title";
   private static final String NAME2 = "name";
   private static final String PREVIEW3 = "preview";
   private static final String ONLINE = "online";
   private static final String SETI = "В сети";
   private static final String SEEN = "seen";
   private static final String PROFILE3 = "profile";
   private static final String GLOBAL5 = "global";
   private static final String CHAT6 = "chat";
   private static final String PEER2 = "peer";
   private static final String OBSCHIY_CHAT2 = "Общий чат";
   private static final String NAME3 = "name";
   private static final String PINNED = "pinned";
   private static final String ID9 = "id";
   private static final String MESSAGES = "messages";
   private static final String AUTHOR4 = "author";
   private static final String ID10 = "id";
   private static final String MIDDLE = "middle";
   private static final String BOTTOM = "bottom";
   private static final String TOP = "top";
   private static final String SINGLE = "single";
   private static final String HASMORE = "hasMore";
   private static final float TEXT_137 = 44.0F;
   private static final float TEXT_138 = 8.0F;
   private static final float TEXT_139 = 38.0F;
   private static final float TEXT_140 = 35.0F;
   private static final float TEXT_141 = 7.0F;
   private static final float TEXT_142 = 14.0F;
   private static final float TEXT_143 = 14.0F;
   private static final String HASMORE2 = "hasMore";
   private static final float TEXT_144 = 85.0F;
   private static final float TEXT_145 = 170.0F;
   private static final float TEXT_146 = 30.0F;
   private static final String RANNIE_SOOBSCHENIYA = "Ранние сообщения";
   private static final float TEXT_147 = 44.0F;
   private static final float TEXT_148 = 8.0F;
   private static final String TIME3 = "time";
   private static final float TEXT_149 = 12.0F;
   private static final float TEXT_150 = 26.0F;
   private static final float TEXT_151 = 25.0F;
   private static final float TEXT_152 = 13.0F;
   private static final float TEXT_153 = 6.0F;
   private static final float TEXT_154 = 12.0F;
   private static final float TEXT_155 = 38.0F;
   private static final String ZAGRUZHAEM_PEREPISKU = "Загружаем переписку…";
   private static final String POKA_NO_SOOBSCHENIY = "Пока нет сообщений";
   private static final float TEXT_156 = 15.0F;
   private static final float TEXT_157 = 36.0F;
   private static final float TEXT_158 = 22.0F;
   private static final float TEXT_159 = 42.0F;
   private static final float TEXT_160 = 21.0F;
   private static final float TEXT_161 = 8.0F;
   private static final float TEXT_162 = 15.0F;
   private static final float TEXT_163 = 4.0F;
   private static final float TEXT_164 = 95.0F;
   private static final float TEXT_165 = 220.0F;
   private static final float TEXT_166 = 330.0F;
   private static final float TEXT_167 = 18.0F;
   private static final float TEXT_168 = 85.0F;
   private static final float TEXT_169 = 18.0F;
   private static final float TEXT_170 = 54.0F;
   private static final float TEXT_171 = 27.0F;
   private static final float TEXT_172 = 28.0F;
   private static final float TEXT_173 = 18.0F;
   private static final float TEXT_174 = 25.0F;
   private static final float TEXT_175 = 18.0F;
   private static final String SOOBSCHESTVO_DIMASIK = "Сообщество Dimasik";
   private static final float TEXT_176 = 49.0F;
   private static final float TEXT_177 = 13.0F;
   private static final float TEXT_178 = 18.0F;
   private static final float TEXT_179 = 54.0F;
   private static final float TEXT_180 = 70.0F;
   private static final float TEXT_181 = 18.0F;
   private static final float TEXT_182 = 54.0F;
   private static final float TEXT_183 = 54.0F;
   private static final float TEXT_184 = 27.0F;
   private static final float TEXT_185 = 66.0F;
   private static final float TEXT_186 = 22.0F;
   private static final float TEXT_187 = 46.0F;
   private static final float TEXT_188 = 70.0F;
   private static final float TEXT_189 = 18.0F;
   private static final float TEXT_190 = 54.0F;
   private static final float TEXT_191 = 54.0F;
   private static final String ID11 = "id";
   private static final float TEXT_192 = 20.0F;
   private static final float TEXT_193 = 88.0F;
   private static final float TEXT_194 = 40.0F;
   private static final float TEXT_195 = 50.0F;
   private static final float TEXT_196 = 25.0F;
   private static final float TEXT_197 = 39.0F;
   private static final float TEXT_198 = 98.0F;
   private static final float TEXT_199 = 8.0F;
   private static final String ZAKREPLENNOE_MESSAGE = "Закреплённое сообщение";
   private static final float TEXT_200 = 51.0F;
   private static final float TEXT_201 = 95.0F;
   private static final float TEXT_202 = 15.0F;
   private static final String TEXT = "text";
   private static final float TEXT_203 = 135.0F;
   private static final float TEXT_204 = 13.0F;
   private static final float TEXT_205 = 51.0F;
   private static final float TEXT_206 = 116.0F;
   private static final float TEXT_207 = 13.0F;
   private static final String PIN = "pin";
   private static final float TEXT_208 = 58.0F;
   private static final float TEXT_209 = 101.0F;
   private static final float TEXT_210 = 24.0F;
   private static final float TEXT_211 = 20.0F;
   private static final float TEXT_212 = 88.0F;
   private static final float TEXT_213 = 40.0F;
   private static final float TEXT_214 = 50.0F;
   private static final float TEXT_215 = 197.0F;
   private static final float TEXT_216 = 39.0F;
   private static final float TEXT_217 = 176.0F;
   private static final float TEXT_218 = 31.0F;
   private static final String K_NOVYM_SOOBSCHENIYAM = "К новым сообщениям";
   private static final float TEXT_219 = 100.0F;
   private static final float TEXT_220 = 61.0F;
   private static final float TEXT_221 = 47.0F;
   private static final float TEXT_222 = 39.0F;
   private static final String DOWN = "down";
   private static final float TEXT_223 = 8.0F;
   private static final String ID12 = "id";
   private static final float TEXT_224 = 109.0F;
   private static final float TEXT_225 = 108.0F;
   private static final float TEXT_226 = 76.0F;
   private static final float TEXT_227 = 117.0F;
   private static final float TEXT_228 = 153.0F;
   private static final float TEXT_229 = 37.0F;
   private static final float TEXT_230 = 15.0F;
   private static final String EDIT = "edit";
   private static final String SELECT = "select";
   private static final String REPLY = "reply";
   private static final float TEXT_231 = 88.0F;
   private static final float TEXT_232 = 108.0F;
   private static final float TEXT_233 = 19.0F;
   private static final String IZMENIT = "Изменить: ";
   private static final String OTVET = "Ответ: ";
   private static final String TEXT2 = "text";
   private static final float TEXT_234 = 245.0F;
   private static final float TEXT_235 = 12.0F;
   private static final float TEXT_236 = 119.0F;
   private static final float TEXT_237 = 105.0F;
   private static final float TEXT_238 = 12.0F;
   private static final float TEXT_239 = 76.0F;
   private static final float TEXT_240 = 117.0F;
   private static final float TEXT_241 = 195.0F;
   private static final float TEXT_242 = 37.0F;
   private static final float TEXT_243 = 111.0F;
   private static final float TEXT_244 = 111.0F;
   private static final float TEXT_245 = 25.0F;
   private static final String CLOSE = "close";
   private static final float TEXT_246 = 20.0F;
   private static final float TEXT_247 = 69.0F;
   private static final float TEXT_248 = 47.0F;
   private static final String SMILE = "smile";
   private static final float TEXT_249 = 76.0F;
   private static final float TEXT_250 = 69.0F;
   private static final float TEXT_251 = 153.0F;
   private static final float TEXT_252 = 47.0F;
   private static final String MESSAGE = "Сообщение";
   private static final float TEXT_253 = 67.0F;
   private static final float TEXT_254 = 69.0F;
   private static final float TEXT_255 = 47.0F;
   private static final String MORE = "more";
   private static final String SEND = "send";
   private static final String MUTED = "muted";
   private static final String MUTEUNTIL = "muteUntil";
   private static final String PODKLYUCHENIE2 = "Подключение…";
   private static final String MUTEUNTIL2 = "muteUntil";
   private static final String MUTEREASON = "muteReason";
   private static final float TEXT_256 = 45.0F;
   private static final float TEXT_257 = 10.0F;
   private static final float TEXT_258 = 16.0F;
   private static final float TEXT_259 = 10.0F;
   private static final String AUTHOR5 = "author";
   private static final float TEXT_260 = 540.0F;
   private static final float TEXT_261 = 125.0F;
   private static final float TEXT_262 = 32.0F;
   private static final String DELETED2 = "deleted";
   private static final String MESSAGE_UDALENO = "Сообщение удалено";
   private static final String TEXT3 = "text";
   private static final float TEXT_263 = 38.0F;
   private static final float TEXT_264 = 20.0F;
   private static final float TEXT_265 = 27.0F;
   private static final float TEXT_266 = 20.0F;
   private static final float TEXT_267 = 210.0F;
   private static final float TEXT_268 = 28.0F;
   private static final float TEXT_269 = 15.0F;
   private static final float TEXT_270 = 8.0F;
   private static final String NAME4 = "name";
   private static final String AUTHOR6 = "author";
   private static final float TEXT_271 = 15.0F;
   private static final String FORWARDED = "forwarded";
   private static final float TEXT_272 = 24.0F;
   private static final float TEXT_273 = 240.0F;
   private static final String REPLY2 = "reply";
   private static final float TEXT_274 = 51.0F;
   private static final float TEXT_275 = 260.0F;
   private static final String EDITED = "edited";
   private static final String RED = "ред. ";
   private static final String TIME4 = "time";
   private static final float TEXT_276 = 12.0F;
   private static final float TEXT_277 = 12.0F;
   private static final float TEXT_278 = 12.0F;
   private static final String REACTIONS = "reactions";
   private static final String COUNT = "count";
   private static final float TEXT_279 = 58.0F;
   private static final float TEXT_280 = 46.0F;
   private static final float TEXT_281 = 16.0F;
   private static final float TEXT_282 = 40.0F;
   private static final String EMOJI = "emoji";
   private static final String MINE = "mine";
   private static final float TEXT_283 = 6.0F;
   private static final float TEXT_284 = 34.0F;
   private static final float TEXT_285 = 22.0F;
   private static final float TEXT_286 = 8.0F;
   private static final String AUTHOR7 = "author";
   private static final float TEXT_287 = 22.0F;
   private static final String GLOBAL6 = "global";
   private static final float TEXT_288 = 18.0F;
   private static final float TEXT_289 = 24.0F;
   private static final String PENDING = "pending";
   private static final float TEXT_290 = 0.999F;
   private static final String GLOBAL7 = "global";
   private static final float TEXT_291 = 30.0F;
   private static final float TEXT_292 = 18.0F;
   private static final float TEXT_293 = 32.0F;
   private static final float TEXT_294 = 30.0F;
   private static final float TEXT_295 = 17.0F;
   private static final float TEXT_296 = 32.0F;
   private static final float TEXT_297 = 32.0F;
   private static final float TEXT_298 = 32.0F;
   private static final float TEXT_299 = 9.0F;
   private static final float TEXT_300 = 18.0F;
   private static final float TEXT_301 = 12.0F;
   private static final float TEXT_302 = 28.0F;
   private static final float TEXT_303 = 8.0F;
   private static final float TEXT_304 = 16.0F;
   private static final float TEXT_305 = 34.0F;
   private static final float TEXT_306 = 34.0F;
   private static final String AUTHOR8 = "author";
   private static final String DELETED3 = "deleted";
   private static final String ID13 = "id";
   private static final String EXTRACTED = "extracted";
   private static final String ID14 = "id";
   private static final String SINGLE2 = "single";
   private static final float TEXT_307 = 12.0F;
   private static final float TEXT_308 = 16.0F;
   private static final float TEXT_309 = 32.0F;
   private static final float TEXT_310 = 28.0F;
   private static final String FORWARDED2 = "forwarded";
   private static final String FORWARDED3 = "forwarded";
   private static final float TEXT_311 = 32.0F;
   private static final float TEXT_312 = 14.0F;
   private static final float TEXT_313 = 16.0F;
   private static final float TEXT_314 = 14.0F;
   private static final float TEXT_315 = 24.0F;
   private static final String REPLY3 = "reply";
   private static final float TEXT_316 = 9.0F;
   private static final float TEXT_317 = 18.0F;
   private static final float TEXT_318 = 44.0F;
   private static final float TEXT_319 = 5.0F;
   private static final float TEXT_320 = 9.0F;
   private static final float TEXT_321 = 44.0F;
   private static final String REPLYNAME = "replyName";
   private static final float TEXT_322 = 38.0F;
   private static final float TEXT_323 = 13.0F;
   private static final float TEXT_324 = 18.0F;
   private static final float TEXT_325 = 4.0F;
   private static final float TEXT_326 = 13.0F;
   private static final String REPLYTEXT = "replyText";
   private static final float TEXT_327 = 38.0F;
   private static final float TEXT_328 = 15.0F;
   private static final float TEXT_329 = 18.0F;
   private static final float TEXT_330 = 24.0F;
   private static final float TEXT_331 = 15.0F;
   private static final float TEXT_332 = 51.0F;
   private static final float TEXT_333 = 16.0F;
   private static final float TEXT_334 = 12.0F;
   private static final String EDITED2 = "edited";
   private static final String RED2 = "ред. ";
   private static final String TIME5 = "time";
   private static final float TEXT_335 = 16.0F;
   private static final float TEXT_336 = 12.0F;
   private static final float TEXT_337 = 12.0F;
   private static final String PENDING2 = "pending";
   private static final String MORE2 = "more";
   private static final String READ = "read";
   private static final String CHECKS = "checks";
   private static final String CHECK = "check";
   private static final float TEXT_338 = 16.0F;
   private static final float TEXT_339 = 18.0F;
   private static final float TEXT_340 = 3.0F;
   private static final float TEXT_341 = 18.0F;
   private static final float TEXT_342 = 8.0F;
   private static final float TEXT_343 = 16.0F;
   private static final float TEXT_344 = 34.0F;
   private static final float TEXT_345 = 17.0F;
   private static final float TEXT_346 = 8.0F;
   private static final float TEXT_347 = 5.0F;
   private static final float TEXT_348 = 24.0F;
   private static final float TEXT_349 = 8.0F;
   private static final float TEXT_350 = 6.0F;
   private static final float TEXT_351 = 16.0F;
   private static final float TEXT_352 = 17.0F;
   private static final String TEXT_353 = "0";
   private static final float TEXT_354 = 16.0F;
   private static final float TEXT_355 = 8.0F;
   private static final float TEXT_356 = 24.0F;
   private static final float TEXT_357 = 6.0F;
   private static final float TEXT_358 = 16.0F;
   private static final String TIME6 = "time";
   private static final String TIME7 = "time";
   private static final float TEXT_359 = 3.0F;
   private static final float TEXT_360 = 9.0F;
   private static final String AUTHOR9 = "author";
   private static final String AUTHOR10 = "author";
   private static final String TIME8 = "time";
   private static final String TIME9 = "time";
   private static final long TEXT_361 = 300000L;
   private static final String TIME10 = "time";
   private static final String TIME11 = "time";
   private static final String OUT = "out_";
   private static final String TEXT_362 = "in_";
   private static final float TEXT_363 = 18.0F;
   private static final float TEXT_364 = 24.0F;
   private static final float TEXT_365 = 42.0F;
   private static final float TEXT_366 = 10.0F;
   private static final float TEXT_367 = 4.0F;
   private static final float TEXT_368 = 43.0F;
   private static final float TEXT_369 = 19.0F;
   private static final float TEXT_370 = 20.0F;
   private static final float TEXT_371 = 37.0F;
   private static final float TEXT_372 = 19.0F;
   private static final float TEXT_373 = 17.0F;
   private static final float TEXT_374 = 43.0F;
   private static final float TEXT_375 = 37.0F;
   private static final float TEXT_376 = 43.0F;
   private static final float TEXT_377 = 37.0F;
   private static final String SEGODNYA = "Сегодня";
   private static final String VCHERA = "Вчера";
   private static final String D_MMMM = "d MMMM";
   private static final String RU = "ru";
   private static final String ONLINE2 = "online";
   private static final String SETI2 = "в сети";
   private static final String SEEN2 = "seen";
   private static final String BYL_NEDAVNO = "был(а) недавно";
   private static final long TEXT_378 = 60000L;
   private static final String BYL_ONLY_CHTO = "был(а) только что";
   private static final long TEXT_379 = 60L;
   private static final String AUTHOR11 = "author";
   private static final String DELETED4 = "deleted";
   private static final float TEXT_380 = 24.0F;
   private static final float TEXT_381 = 26.0F;
   private static final float TEXT_382 = 26.0F;
   private static final int TEXT_383 = -1862270976;
   private static final String REPLY4 = "reply";
   private static final String OTVETIT = "Ответить";
   private static final String COPY = "copy";
   private static final String KOPIROVAT = "Копировать";
   private static final String EDIT2 = "edit";
   private static final String IZMENIT2 = "Изменить";
   private static final String CANPIN = "canPin";
   private static final String PINNED2 = "pinned";
   private static final String ID15 = "id";
   private static final String ID16 = "id";
   private static final String PIN2 = "pin";
   private static final String OTKREPIT = "Открепить";
   private static final String ZAKREPIT = "Закрепить";
   private static final String FORWARD = "forward";
   private static final String PERESLAT = "Переслать";
   private static final String ADMIN3 = "admin";
   private static final String GLOBAL8 = "global";
   private static final String DELETE = "delete";
   private static final String UDALIT = "Удалить";
   private static final String SELECT2 = "select";
   private static final String VYBRAT = "Выбрать";
   private static final float TEXT_384 = 240.0F;
   private static final float TEXT_385 = 510.0F;
   private static final float TEXT_386 = 124.0F;
   private static final String TEXT4 = "text";
   private static final String N = "\n";
   private static final String REACTIONS2 = "reactions";
   private static final String REPLY5 = "reply";
   private static final String FORWARDED4 = "forwarded";
   private static final float TEXT_387 = 510.0F;
   private static final float TEXT_388 = 358.0F;
   private static final float TEXT_389 = 12.0F;
   private static final float TEXT_390 = 16.0F;
   private static final float TEXT_391 = 20.0F;
   private static final float TEXT_392 = 56.0F;
   private static final float TEXT_393 = 18.0F;
   private static final float TEXT_394 = 18.0F;
   private static final float TEXT_395 = 12.0F;
   private static final float TEXT_396 = 46.0F;
   private static final float TEXT_397 = 23.0F;
   private static final float TEXT_398 = 6.0F;
   private static final float TEXT_399 = 4.0F;
   private static final float TEXT_400 = 44.0F;
   private static final float TEXT_401 = 46.0F;
   private static final float TEXT_402 = 30.0F;
   private static final float TEXT_403 = 14.0F;
   private static final float TEXT_404 = 36.0F;
   private static final float TEXT_405 = 5.0F;
   private static final float TEXT_406 = 36.0F;
   private static final float TEXT_407 = 4.0F;
   private static final float TEXT_408 = 44.0F;
   private static final float TEXT_409 = 46.0F;
   private static final float TEXT_410 = 42.0F;
   private static final float TEXT_411 = 7.0F;
   private static final float TEXT_412 = 32.0F;
   private static final float TEXT_413 = 32.0F;
   private static final float TEXT_414 = 16.0F;
   private static final String DOWN2 = "down";
   private static final float TEXT_415 = 36.0F;
   private static final float TEXT_416 = 13.0F;
   private static final float TEXT_417 = 20.0F;
   private static final float TEXT_418 = 42.0F;
   private static final float TEXT_419 = 7.0F;
   private static final float TEXT_420 = 32.0F;
   private static final float TEXT_421 = 32.0F;
   private static final float TEXT_422 = 56.0F;
   private static final float TEXT_423 = 12.0F;
   private static final float TEXT_424 = 30.0F;
   private static final float TEXT_425 = 11.0F;
   private static final String READ2 = "read";
   private static final String CHECKS2 = "checks";
   private static final String CHECK2 = "check";
   private static final float TEXT_426 = 24.5F;
   private static final float TEXT_427 = 11.0F;
   private static final float TEXT_428 = 23.0F;
   private static final String READ3 = "read";
   private static final String PROCHITANO = "Прочитано";
   private static final String DOSTAVLENO = "Доставлено";
   private static final float TEXT_429 = 60.0F;
   private static final float TEXT_430 = 14.0F;
   private static final float TEXT_431 = 14.0F;
   private static final float TEXT_432 = 22.0F;
   private static final float TEXT_433 = 44.0F;
   private static final float TEXT_434 = 44.0F;
   private static final float TEXT_435 = 0.8F;
   private static final float TEXT_436 = 53.0F;
   private static final float TEXT_437 = 22.0F;
   private static final float TEXT_438 = 44.0F;
   private static final float TEXT_439 = 0.8F;
   private static final float TEXT_440 = 8.0F;
   private static final float TEXT_441 = 7.0F;
   private static final float TEXT_442 = 14.0F;
   private static final float TEXT_443 = 43.0F;
   private static final float TEXT_444 = 7.0F;
   private static final float TEXT_445 = 14.0F;
   private static final float TEXT_446 = 43.0F;
   private static final float TEXT_447 = 12.0F;
   private static final int TEXT_448 = -43687;
   private static final float TEXT_449 = 24.0F;
   private static final float TEXT_450 = 10.0F;
   private static final float TEXT_451 = 24.0F;
   private static final float TEXT_452 = 60.0F;
   private static final float TEXT_453 = 13.0F;
   private static final float TEXT_454 = 17.0F;
   private static final float TEXT_455 = 7.0F;
   private static final float TEXT_456 = 14.0F;
   private static final float TEXT_457 = 43.0F;
   private static final float TEXT_458 = 44.0F;
   private static final float TEXT_459 = 425.0F;
   private static final float TEXT_460 = 133.0F;
   private static final float TEXT_461 = 10.0F;
   private static final float TEXT_462 = 330.0F;
   private static final float TEXT_463 = 54.0F;
   private static final float TEXT_464 = 27.0F;
   private static final float TEXT_465 = 7.0F;
   private static final float TEXT_466 = 5.0F;
   private static final float TEXT_467 = 11.0F;
   private static final float TEXT_468 = 32.0F;
   private static final float TEXT_469 = 4.0F;
   private static final float TEXT_470 = 44.0F;
   private static final float TEXT_471 = 46.0F;
   private static final float TEXT_472 = 22.0F;
   private static final float TEXT_473 = 26.0F;
   private static final float TEXT_474 = 26.0F;
   private static final int TEXT_475 = -1862270976;
   private static final float TEXT_476 = 185.0F;
   private static final float TEXT_477 = 35.0F;
   private static final float TEXT_478 = 14.0F;
   private static final float TEXT_479 = 370.0F;
   private static final float TEXT_480 = 70.0F;
   private static final float TEXT_481 = 28.0F;
   private static final String PERESLAT_MESSAGE = "Переслать сообщение";
   private static final float TEXT_482 = 22.0F;
   private static final float TEXT_483 = 20.0F;
   private static final float TEXT_484 = 18.0F;
   private static final float TEXT_485 = 370.0F;
   private static final float TEXT_486 = 70.0F;
   private static final float TEXT_487 = 322.0F;
   private static final float TEXT_488 = 15.0F;
   private static final float TEXT_489 = 30.0F;
   private static final String CLOSE2 = "close";
   private static final float TEXT_490 = 64.0F;
   private static final String CHATS3 = "chats";
   private static final String CHAT7 = "chat";
   private static final String PEOPLE4 = "people";
   private static final String ID17 = "id";
   private static final String CHAT8 = "chat";
   private static final String TITLE5 = "title";
   private static final String NAME5 = "name";
   private static final float TEXT_491 = 45.0F;
   private static final float TEXT_492 = 10.0F;
   private static final float TEXT_493 = 350.0F;
   private static final String CHAT9 = "chat";
   private static final String GLOBAL9 = "global";
   private static final float TEXT_494 = 36.0F;
   private static final float TEXT_495 = 16.0F;
   private static final float TEXT_496 = 338.0F;
   private static final float TEXT_497 = 36.0F;
   private static final String TITLE6 = "title";
   private static final float TEXT_498 = 43.0F;
   private static final float TEXT_499 = 22.0F;
   private static final float TEXT_500 = 26.0F;
   private static final float TEXT_501 = 26.0F;
   private static final int count15 = Integer.MIN_VALUE;
   private static final float TEXT_502 = 510.0F;
   private static final float TEXT_503 = 642.0F;
   private static final float TEXT_504 = 15.0F;
   private static final float TEXT_505 = 14.0F;
   private static final float TEXT_506 = 29.0F;
   private static final float TEXT_507 = 0.28F;
   private static final float TEXT_508 = 0.16F;
   private static final float TEXT_509 = 338.0F;
   private static final float TEXT_510 = 28.0F;
   private static final float TEXT_511 = 310.0F;
   private static final float TEXT_512 = 28.0F;
   private static final float TEXT_513 = 22.0F;
   private static final float TEXT_514 = 19.0F;
   private static final float TEXT_515 = 44.0F;
   private static final String BACK2 = "back";
   private static final String ID18 = "id";
   private static final float TEXT_516 = 92.0F;
   private static final float TEXT_517 = 21.0F;
   private static final float TEXT_518 = 71.0F;
   private static final float TEXT_519 = 40.0F;
   private static final String PRAVIT = "Править";
   private static final String CHAT10 = "Чат";
   private static final float TEXT_520 = 60.0F;
   private static final float TEXT_521 = 38.0F;
   private static final float TEXT_522 = 120.0F;
   private static final String NAME6 = "name";
   private static final String PROFIL2 = "Профиль";
   private static final float TEXT_523 = 50.0F;
   private static final float TEXT_524 = 30.0F;
   private static final float TEXT_525 = 178.0F;
   private static final float TEXT_526 = 30.0F;
   private static final float TEXT_527 = 219.0F;
   private static final float TEXT_528 = 17.0F;
   private static final float TEXT_529 = 66.0F;
   private static final float TEXT_530 = 3.0F;
   private static final float TEXT_531 = 21.0F;
   private static final float TEXT_532 = 265.0F;
   private static final String CHAT11 = "chat";
   private static final String MOI_CHATY = "Мои чаты";
   private static final String MESSAGE2 = "Сообщение";
   private static final float TEXT_533 = 33.0F;
   private static final float TEXT_534 = 265.0F;
   private static final String COPY2 = "copy";
   private static final String KOPIROVAT_NIK = "Копировать ник";
   private static final float TEXT_535 = 45.0F;
   private static final float TEXT_536 = 265.0F;
   private static final String EDIT3 = "edit";
   private static final String SEARCH3 = "search";
   private static final String STATUS = "Статус";
   private static final String NAYTI = "Найти";
   private static final float TEXT_537 = 365.0F;
   private static final float TEXT_538 = 21.0F;
   private static final float TEXT_539 = 42.0F;
   private static final float TEXT_540 = 172.0F;
   private static final float TEXT_541 = 24.0F;
   private static final String NAME_POLZOVATELYA = "имя пользователя";
   private static final float TEXT_542 = 42.0F;
   private static final float TEXT_543 = 19.0F;
   private static final float TEXT_544 = 15.0F;
   private static final String ID19 = "id";
   private static final float TEXT_545 = 42.0F;
   private static final float TEXT_546 = 46.0F;
   private static final float TEXT_547 = 18.0F;
   private static final float TEXT_548 = 65.0F;
   private static final float TEXT_549 = 30.0F;
   private static final float TEXT_550 = 27.0F;
   private static final String COPY3 = "copy";
   private static final float TEXT_551 = 42.0F;
   private static final float TEXT_552 = 81.0F;
   private static final float TEXT_553 = 84.0F;
   private static final float TEXT_554 = 0.7F;
   private static final String STATUS2 = "статус";
   private static final float TEXT_555 = 42.0F;
   private static final float TEXT_556 = 99.0F;
   private static final float TEXT_557 = 15.0F;
   private static final float TEXT_558 = 32.0F;
   private static final float TEXT_559 = 122.0F;
   private static final float TEXT_560 = 64.0F;
   private static final float TEXT_561 = 37.0F;
   private static final String VASH_STATUS = "Ваш статус";
   private static final String STATUS3 = "status";
   private static final String NE_UKAZAN = "Не указан";
   private static final String STATUS4 = "status";
   private static final float TEXT_562 = 86.0F;
   private static final float TEXT_563 = 16.0F;
   private static final float TEXT_564 = 42.0F;
   private static final float TEXT_565 = 128.0F;
   private static final float TEXT_566 = 16.0F;
   private static final float TEXT_567 = 21.0F;
   private static final float TEXT_568 = 566.0F;
   private static final float TEXT_569 = 42.0F;
   private static final float TEXT_570 = 48.0F;
   private static final String SOKHRANIT_STATUS = "Сохранить статус";
   private static final float TEXT_571 = 21.0F;
   private static final float TEXT_572 = 566.0F;
   private static final float TEXT_573 = 42.0F;
   private static final float TEXT_574 = 49.0F;
   private static final float TEXT_575 = 25.0F;
   private static final float TEXT_576 = 26.0F;
   private static final float TEXT_577 = 571.0F;
   private static final float TEXT_578 = 54.0F;
   private static final float TEXT_579 = 39.0F;
   private static final float TEXT_580 = 14.0F;
   private static final String PROFIL3 = "Профиль";
   private static final float TEXT_581 = 21.0F;
   private static final float TEXT_582 = 42.0F;
   private static final float TEXT_583 = 4.0F;
   private static final float TEXT_584 = 581.0F;
   private static final float TEXT_585 = 16.0F;
   private static final String PEREPISKA = "Переписка";
   private static final float TEXT_586 = 21.0F;
   private static final float TEXT_587 = 42.0F;
   private static final float TEXT_588 = 3.0F;
   private static final float TEXT_589 = 4.0F;
   private static final float TEXT_590 = 581.0F;
   private static final float TEXT_591 = 16.0F;
   private static final float TEXT_592 = 566.0F;
   private static final float TEXT_593 = 21.0F;
   private static final float TEXT_594 = 49.0F;
   private static final float TEXT_595 = 29.0F;
   private static final float TEXT_596 = 62.0F;
   private static final float TEXT_597 = 20.0F;
   private static final float TEXT_598 = 62.0F;
   private static final float TEXT_599 = 27.0F;
   private static final float TEXT_600 = 8.0F;
   private static final float TEXT_601 = 27.0F;
   private static final float TEXT_602 = 42.0F;
   private static final float TEXT_603 = 12.0F;
   private static final float TEXT_604 = 62.0F;
   private static final String AUTHOR12 = "author";
   private static final String SELF2 = "self";
   private static final String PEER3 = "peer";
   private static final String ID20 = "id";
   private static final String PEOPLE5 = "people";
   private static final String ID21 = "id";
   private static final String ID22 = "id";
   private static final String NAME7 = "name";
   private static final String NAME8 = "name";
   private static final String ID23 = "id";
   private static final String AUTHOR13 = "author";
   private static final String SELF3 = "self";
   private static final String PEER4 = "peer";
   private static final String ID24 = "id";
   private static final String PEOPLE6 = "people";
   private static final String ID25 = "id";
   private static final String BAN_MUTE_S = "(?is)^/(ban|mute)(?:\\s.*)?$";
   private static final String GLOBAL10 = "global";
   private static final String KOMANDY_BAN_I = "Команды /ban и /mute доступны только ADMIN в общем чате";
   private static final String GLOBAL11 = "global";
   private static final String MUTED2 = "muted";
   private static final String MUTEUNTIL3 = "muteUntil";
   private static final String MUTEUNTIL4 = "muteUntil";
   private static final String MUTEREASON2 = "muteReason";
   private static final String TEXT5 = "text";
   private static final String ID26 = "id";
   private static final String ID27 = "id";
   private static final String REPLY6 = "reply";
   private static final String ID28 = "id";
   private static final String ID29 = "id";
   private static final String AUTHOR14 = "author";
   private static final String NAME9 = "name";
   private static final String SELF4 = "self";
   private static final String NAME10 = "name";
   private static final String ROLE3 = "role";
   private static final String TIME12 = "time";
   private static final String PENDING3 = "pending";
   private static final String REPLYTEXT2 = "replyText";
   private static final String TEXT6 = "text";
   private static final String REPLYNAME2 = "replyName";
   private static final String NAME11 = "name";
   private static final String EDIT4 = "edit";
   private static final String SEND2 = "send";
   private static final String NONCE = "nonce";
   private static final String ID30 = "id";
   private static final String ID31 = "id";
   private static final String EMOJI2 = "emoji";
   private static final String REACT = "react";
   private static final String ID32 = "id";
   private static final String N2 = "\n";
   private static final float TEXT_605 = 16.0F;
   private static final float TEXT_606 = 40.0F;
   private static final float TEXT_607 = 12.0F;
   private static final float TEXT_608 = 19.0F;
   private static final float TEXT_609 = 19.0F;
   private static final float TEXT_610 = 20.0F;
   private static final float TEXT_611 = 18.0F;
   private static final float TEXT_612 = 14.0F;
   private static final float TEXT_613 = 20.0F;
   private static final float TEXT_614 = 4.0F;
   private static final float TEXT_615 = 9.0F;
   private static final float TEXT_616 = 8.0F;
   private static final float TEXT_617 = 20.0F;
   private static final float TEXT_618 = 9.0F;
   private static final float TEXT_619 = 20.0F;
   private static final float TEXT_620 = 18.0F;
   private static final float TEXT_621 = 20.0F;
   private static final float TEXT_622 = 20.0F;
   private static final long TEXT_623 = 1000L;
   private static final long TEXT_624 = 600L;
   private static final float TEXT_625 = 20.0F;
   private static final float TEXT_626 = 10.0F;
   private static final float TEXT_627 = 1.2F;
   private static final float TEXT_628 = 20.0F;
   private static final String GLOBE = "globe";
   private static final float TEXT_629 = 0.23F;
   private static final float TEXT_630 = 0.23F;
   private static final float TEXT_631 = 0.54F;
   private static final String SKIN = "skin";
   private static final float TEXT_632 = 0.125F;
   private static final float TEXT_633 = 0.625F;
   private static final float TEXT_634 = 0.125F;
   private static final float TEXT_635 = 0.125F;
   private static final float TEXT_636 = 0.125F;
   private static final String NAME12 = "name";
   private static final String TEXT_637 = "?";
   private static final String TEXT_638 = "?";
   private static final float TEXT_639 = 0.3F;
   private static final float TEXT_640 = 0.25F;
   private static final float TEXT_641 = 0.45F;
   private static final String ONLINE3 = "online";
   private static final float TEXT_642 = 11.0F;
   private static final float TEXT_643 = 11.0F;
   private static final float TEXT_644 = 12.0F;
   private static final float TEXT_645 = 12.0F;
   private static final float TEXT_646 = 6.0F;
   private static final float TEXT_647 = 9.0F;
   private static final float TEXT_648 = 9.0F;
   private static final float TEXT_649 = 8.0F;
   private static final float TEXT_650 = 8.0F;
   private static final float TEXT_651 = 4.0F;
   private static final int TEXT_652 = -10037428;
   private static final float TEXT_653 = 18.0F;
   private static final float TEXT_654 = 37.0F;
   private static final float TEXT_655 = 15.0F;
   private static final float TEXT_656 = 12.0F;
   private static final float TEXT_657 = 37.0F;
   private static final float TEXT_658 = 37.0F;
   private static final float TEXT_659 = 15.0F;
   private static final float TEXT_660 = 12.0F;
   private static final String PERSON2 = "person";
   private static final String PEOPLE7 = "people";
   private static final float TEXT_661 = 61.0F;
   private static final float TEXT_662 = 24.0F;
   private static final float TEXT_663 = 9.0F;
   private static final float TEXT_664 = 24.0F;
   private static final float TEXT_665 = 39.0F;
   private static final float TEXT_666 = 11.0F;
   private static final float TEXT_667 = 61.0F;
   private static final float TEXT_668 = 0.23F;
   private static final float TEXT_669 = 0.23F;
   private static final float TEXT_670 = 0.54F;
   private static final float TEXT_671 = 0.8F;
   private static final float TEXT_672 = 17.142857F;
   private static final float TEXT_673 = 0.7F;
   private static final int TEXT_674 = -16777216;
   private static final int TEXT_675 = 16777215;
   private static final float TEXT_676 = 3.0F;
   private static final String H = "H";
   private static final float TEXT_677 = 0.5F;
   private static final int TEXT_678 = 65039;
   private static final float TEXT_679 = 0.5F;
   private static final float TEXT_680 = 3.0F;
   private static final int TEXT_681 = 65039;
   private static final int TEXT_682 = 65039;
   private static final String N3 = "\n";
   private static final String TEXT_683 = " ";
   private static final String NEDAVNO = "недавно";
   private static final float TEXT_684 = 43.0F;
   private static final double TEXT_685 = 42.0;
   private static final float TEXT_686 = 46.0F;
   private static final float TEXT_687 = 14.0F;
   private static final String NAME13 = "name";
   private static final String PLAYER = "Player";
   private static final float TEXT_688 = 20.0F;
   private static final String NAME14 = "name";
   private static final String TEXT7 = "text";
   private static final String ID33 = "id";
   private static final String RESULTID = "resultId";
   private static final String ID34 = "id";
   private static final String STATUS5 = "status";
   private static final String PROFILE4 = "profile";
   private static final String SELF5 = "self";
   private static final String ID35 = "id";
   private static final String STATUS6 = "status";
   private static final String ID36 = "id";
   private static final String NAME15 = "name";
   private static final String ID37 = "id";
   private static final String STATUS7 = "status";
   private static final String ID38 = "id";
   private static final String CHAT12 = "chat";
   private static final String SOURCECHAT = "sourceChat";
   private static final String ID39 = "id";
   private static final String ID40 = "id";
   private static final String FORWARD2 = "forward";
   private static final String ID41 = "id";
   private static final String DELETE2 = "delete";
   private static final String HIDE = "hide";
   private static final String ID42 = "id";
   private static final String PIN3 = "pin";
   private static final String ID43 = "id";
   private static final String TEXT8 = "text";
   private static final String TEXT9 = "text";
   private static final String ID44 = "id";
   private static final float TEXT_689 = 0.999F;
   private static final String CHAT13 = "chat";
   private static final String GLOBAL12 = "global";
   private static final String SELF6 = "self";
   private static final float TEXT_690 = 16.0F;
   private static final String TEXT_691 = "❤";
   private static final String UD83D_UDC4D = "\ud83d\udc4d";
   private static final String UD83D_UDC4E = "\ud83d\udc4e";
   private static final String UD83D_UDD25 = "\ud83d\udd25";
   private static final String UD83E_UDD70 = "\ud83e\udd70";
   private static final String UD83D_UDC4F = "\ud83d\udc4f";
   private static final String UD83D_UDE01 = "\ud83d\ude01";
   private static final float TEXT_692 = 9.0F;
   private static final float TEXT_693 = 12.0F;
   private static final float TEXT_694 = 78.0F;
   private static final float TEXT_695 = 68.0F;
   private static final float TEXT_696 = 96.0F;
   private static final float TEXT_697 = 17.0F;
   private static final float TEXT_698 = 62.0F;
   private static final float TEXT_699 = 75.0F;
   private static final float TEXT_700 = 96.0F;
   private static final float TEXT_701 = 18.0F;
   private static final float TEXT_702 = 61.0F;
   private static final float TEXT_703 = 75.0F;
   private static final float TEXT_704 = 96.0F;
   private static final float TEXT_705 = 17.0F;
   private static final float TEXT_706 = 59.0F;
   private static final float TEXT_707 = 75.0F;
   private static final float TEXT_708 = 96.0F;
   private static final float TEXT_709 = 7.0F;
   private static final float TEXT_710 = 83.0F;
   private static final float TEXT_711 = 80.0F;
   private static final float TEXT_712 = 96.0F;
   private static final float TEXT_713 = 9.0F;
   private static final float TEXT_714 = 78.0F;
   private static final float TEXT_715 = 78.0F;
   private static final float TEXT_716 = 96.0F;
   private static final float TEXT_717 = 9.0F;
   private static final float TEXT_718 = 78.0F;
   private static final float TEXT_719 = 78.0F;
   private static final float TEXT_720 = 96.0F;
   private static final String HH_MM = "HH:mm";

   private void closeProfile() {
      this.json7 = null;
      this.focus(this.editBox);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (this.enabled5) {
         return true;
      }

      Vector2f var3 = WorldToScreen.toGuiCoords(var1.x(), var1.y());
      this.value7 = var3.x / this.value15;
      this.value8 = var3.y / this.value15;

      for (int var4 = this.sliderRowList.size() - 1; var4 >= 0; var4--) {
         Screen_7.SliderRow var5 = this.sliderRowList.get(var4);
         if (this.hovered(var5.x, var5.y, var5.w, var5.h)) {
            Runnable var6 = var1.button() == 1 ? var5.right : (var1.button() == 0 ? var5.left : null);
            if (var6 != null) {
               var6.run();
               return true;
            }
         }
      }

      return true;
   }

   public void removed() {
      this.map5.forEach((var1, var2) -> this.ircMessenger.map.put(var1, var2.getValue()));
   }

   private void button(float var1, float var2, float var3, float var4, String var5, Runnable var6) {
      this.pill(var1, var2, var3, var4, var5, var6);
   }

   private void drawForward() {
      float var1 = RenderContext.getValue();
      float var2 = this.chatPeerEntry2.animation.getValue();
      RenderContext.setValue(var1 * var2);
      JsonObject var3 = this.chatPeerEntry2.json;
      this.sliderRowList.clear();
      this.blur(this.value2, this.value3, this.value4, this.value5, TEXT_472, TEXT_473);
      this.rect(this.value2, this.value3, this.value4, this.value5, TEXT_474, TEXT_475);
      this.hit(this.value2, this.value3, this.value4, this.value5, () -> this.json6 = null, null);
      float var4 = this.value2 + this.value4 / 2.0F - TEXT_476;
      float var5 = this.value3 + TEXT_477 + TEXT_478 * (1.0F - var2);
      this.glass(var4, var5, TEXT_479, this.value5 - TEXT_480, TEXT_481);
      this.text(PERESLAT_MESSAGE, var4 + TEXT_482, var5 + TEXT_483, TEXT_484, this.count);
      this.hit(var4, var5, TEXT_485, this.value5 - TEXT_486, () -> {}, null);
      this.iconButton(var4 + TEXT_487, var5 + TEXT_488, TEXT_489, CLOSE2, () -> this.json6 = null);
      float var6 = var5 + TEXT_490;
      HashSet var7 = new HashSet();
      ArrayList var8 = new ArrayList();

      for (JsonElement var10 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), CHATS3)) {
         JsonObject var11 = var10.getAsJsonObject();
         if (var7.add(IrcMessenger.getJsonString(var11, CHAT7, ""))) {
            var8.add(var11);
         }
      }

      for (JsonElement var17 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), PEOPLE4)) {
         JsonObject var19 = var17.getAsJsonObject();
         String var12 = IrcMessenger.getJsonString(var19, ID17, "");
         if (var7.add(var12)) {
            JsonObject var13 = new JsonObject();
            var13.addProperty(CHAT8, var12);
            var13.addProperty(TITLE5, IrcMessenger.getJsonString(var19, NAME5, var12));
            var8.add(var13);
         }
      }

      float var16 = var6;
      float var18 = this.value3 + this.value5 - TEXT_491;
      this.value14 = Math.clamp(this.value14, 0.0F, Math.max(0.0F, var8.size() * 43 - (var18 - var16)));
      var6 -= this.value14;
      this.scissor(var4 + TEXT_492, var16, TEXT_493, var18 - var16);

      for (Object var21_obj : var8) {
          JsonObject var21 = (JsonObject)var21_obj;
         String var22 = IrcMessenger.getJsonString(var21, CHAT9, GLOBAL9);
         if (var6 >= var16 && var6 + TEXT_494 <= var18) {
            this.button(var4 + TEXT_495, var6, TEXT_496, TEXT_497, IrcMessenger.getJsonString(var21, TITLE6, var22), () -> {
               JsonObject var3x = new JsonObject();
               var3x.addProperty(CHAT12, var22);
               var3x.addProperty(SOURCECHAT, this.ircMessenger.getText2());
               var3x.addProperty(ID39, IrcMessenger.getLongOrDefault(var3, ID40));
               this.ircMessenger.sendRequest(FORWARD2, var3x, () -> {
                  this.json6 = null;
                  this.choose(var22);
               });
            });
         }

         var6 += TEXT_498;
      }

      RenderContext.popState();
      RenderContext.setValue(var1);
   }

   private void glass(float var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.min(var5, TEXT_672);
      this.rect(var1, var2, var3, var4, var6, this.count7);
      RenderContext.drawRoundedRect(
         var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15, this.value15 / TEXT_673, var6 * this.value15, this.count8
      );
   }

   private boolean hasProfileOverlay() {
      return this.json7 != null || this.chatPeerEntry3.json != null;
   }

   private void scissor(float var1, float var2, float var3, float var4) {
      RenderContext.pushClipRect(var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15);
   }

   public Screen_7(Screen var1) {
      super(Component.literal(MESSENDZHER));
      this.time2 = TEXT_20;
      this.time3 = System.nanoTime();
      this.map4 = new HashMap<>();
      this.ircMessenger = IrcMessenger.getIrcMessenger();
      this.sliderRowList = new ArrayList<>();
      this.map5 = new HashMap<>();
      this.map6 = new HashMap<>();
      this.textSet = new HashSet<>();
      this.longSet = new LinkedHashSet<>();
      this.text3 = GLOBAL;
      this.text4 = "";
      this.time4 = TEXT_21;
      this.value15 = 1.0F;
      this.animation3 = new CategoryAnimation(0.0F, TEXT_22, EasingCurves.doubleTransform6);
      this.animation4 = new CategoryAnimation(1.0F, TEXT_23, EasingCurves.doubleTransform6);
      this.animation5 = new CategoryAnimation(1.0F, TEXT_24, EasingCurves.doubleTransform6);
      this.animation6 = new CategoryAnimation(0.0F, TEXT_25, EasingCurves.doubleTransform6);
      this.chatPeerEntry = new Screen_7.ChatPeerEntry();
      this.chatPeerEntry2 = new Screen_7.ChatPeerEntry();
      this.chatPeerEntry3 = new Screen_7.ChatPeerEntry();
      this.animations = IntStream.range(0, 7)
         .mapToObj(var0 -> new CategoryAnimation(0.0F, TEXT_690, EasingCurves.doubleTransform6))
         .toArray(CategoryAnimation[]::new);
      this.emoteEntryList = new ArrayList<>();
      this.screen = var1;
   }

   private void choose(String var1) {
      if (!var1.equals(this.ircMessenger.getText2())) {
         this.text5 = null;
         this.animation4.snapTo(0.0F);
      }

      this.map5.put(this.text3, this.editBox);
      this.editBox.setFocused(false);
      this.ircMessenger.setStatus2(var1);
      this.text3 = var1;
      this.editBox = this.map5.computeIfAbsent(var1, this::draft);
      this.focus(this.editBox);
      this.value9 = 0.0F;
      this.enabled4 = false;
      this.json4 = this.json5 = this.json3 = null;
      this.enabled = false;
      this.longSet.clear();
   }

   private void drawContext() {
      JsonObject var1 = this.chatPeerEntry.json;
      float var2 = RenderContext.getValue();
      float var3 = this.chatPeerEntry.animation.getValue();
      RenderContext.setValue(var2 * var3);
      boolean var4 = IrcMessenger.getJsonString(var1, AUTHOR11, "").equals(this.ircMessenger.getSelfName());
      boolean var5 = IrcMessenger.getBoolean(var1, DELETED4);
      this.sliderRowList.clear();
      this.blur(this.value2, this.value3, this.value4, this.value5, TEXT_380, TEXT_381);
      this.rect(this.value2, this.value3, this.value4, this.value5, TEXT_382, TEXT_383);
      this.hit(this.value2, this.value3, this.value4, this.value5, () -> this.json3 = null, () -> this.json3 = null);
      ArrayList var6 = new ArrayList();
      if (!var5) {
         var6.add(new Screen_7.MenuActionEntry(REPLY4, OTVETIT, () -> {
            this.json4 = var1;
            this.json5 = null;
            this.focus(this.editBox);
         }, false));
         var6.add(
            new Screen_7.MenuActionEntry(
               COPY, KOPIROVAT, () -> this.minecraft.keyboardHandler.setClipboard(IrcMessenger.getJsonString(var1, TEXT9, "")), false
            )
         );
         if (var4) {
            var6.add(new Screen_7.MenuActionEntry(EDIT2, IZMENIT2, () -> {
               this.json5 = var1;
               this.json4 = null;
               this.editBox.setValue(IrcMessenger.getJsonString(var1, TEXT8, ""));
               this.focus(this.editBox);
            }, false));
         }

         if (IrcMessenger.getBoolean(this.ircMessenger.getJson(), CANPIN)) {
            boolean var7 = IrcMessenger.getLongOrDefault(IrcMessenger.getJsonObject(this.ircMessenger.getJson(), PINNED2), ID15)
               == IrcMessenger.getLongOrDefault(var1, ID16);
            var6.add(
               new Screen_7.MenuActionEntry(
                  PIN2, var7 ? OTKREPIT : ZAKREPIT, () -> this.command(PIN3, IrcMessenger.getLongOrDefault(var1, ID43), null), false
               )
            );
         }

         var6.add(new Screen_7.MenuActionEntry(FORWARD, PERESLAT, () -> {
            this.json6 = var1;
            this.value14 = 0.0F;
         }, false));
         boolean var24 = var4 || IrcMessenger.getBoolean(this.ircMessenger.getJson(), ADMIN3) && this.ircMessenger.getText2().equals(GLOBAL8);
         var6.add(
            new Screen_7.MenuActionEntry(
               DELETE, UDALIT, () -> this.command(var24 ? DELETE2 : HIDE, IrcMessenger.getLongOrDefault(var1, ID42), null), true
            )
         );
      }

      var6.add(new Screen_7.MenuActionEntry(SELECT2, VYBRAT, () -> {
         this.enabled = true;
         this.toggle(IrcMessenger.getLongOrDefault(var1, ID41));
      }, false));
      float var25 = TEXT_384;
      float var8 = var6.size() * 44 + 30 + (var4 && !var5 ? 53 : 0);
      Screen_7.ChatMessageLayout var9 = this.bubbleLayout(var1, TEXT_385);
      JsonObject var10 = var1.deepCopy();
      if (var9.height > TEXT_386) {
         if (var9.lines.size() > 3) {
            var10.addProperty(TEXT4, String.join(N, var9.lines.subList(0, 3)) + "");
         }

         var10.remove(REACTIONS2);
         var10.remove(REPLY5);
         var10.remove(FORWARDED4);
      }

      Screen_7.ChatMessageLayout var11 = this.bubbleLayout(var10, TEXT_387);
      float var12 = TEXT_388;
      float var13 = Math.max(var12, var11.width);
      float var14 = (var5 ? 0 : 56) + var11.height + TEXT_389 + var8;
      float var15 = Math.clamp(this.value11, this.value2 + this.value6 + var13 + TEXT_390, this.value2 + this.value4 - TEXT_391);
      float var16 = var15 - var13;
      float var17 = Math.clamp(this.value12 - TEXT_392, this.value3 + TEXT_393, this.value3 + this.value5 - var14 - TEXT_394) + TEXT_395 * (1.0F - var3);
      if (!var5) {
         this.glass(var15 - var12, var17, var12, TEXT_396, TEXT_397);

         for (int var18 = 0; var18 < texts.length; var18++) {
            String var19 = texts[var18];
            float var20 = var15 - var12 + TEXT_398 + var18 * 44;
            this.animations[var18].setTargetValue(this.json3 != null && this.hovered(var20 - TEXT_399, var17, TEXT_400, TEXT_401) ? 1.0F : 0.0F);
            float var21 = TEXT_402 + TEXT_403 * this.animations[var18].getValue();
            this.emoji(var18, var20 + (TEXT_404 - var21) / 2.0F, var17 + TEXT_405 + (TEXT_406 - var21), var21, -1);
            this.hit(var20 - TEXT_407, var17, TEXT_408, TEXT_409, () -> {
               this.react(var1, var19);
               this.json3 = null;
            }, null);
         }

         this.rect(var15 - TEXT_410, var17 + TEXT_411, TEXT_412, TEXT_413, TEXT_414, this.count6);
         this.icon(DOWN2, var15 - TEXT_415, var17 + TEXT_416, TEXT_417, this.count);
         this.hit(var15 - TEXT_418, var17 + TEXT_419, TEXT_420, TEXT_421, () -> this.json3 = null, null);
         var17 += TEXT_422;
      }

      this.bubbleBody(var10, var4 ? var15 - var11.width : var16, var17, var11, true);
      var17 += var11.height + TEXT_423;
      float var27 = var4 ? var15 - var25 : var16;
      this.glass(var27, var17, var25, var8, TEXT_424);
      this.hit(var27, var17, var25, var8, () -> {}, null);
      float var28 = var17 + TEXT_425;
      if (var4 && !var5) {
         this.icon(IrcMessenger.getBoolean(var1, READ2) ? CHECKS2 : CHECK2, var27 + TEXT_426, var28 + TEXT_427, TEXT_428, this.count);
         this.text(IrcMessenger.getBoolean(var1, READ3) ? PROCHITANO : DOSTAVLENO, var27 + TEXT_429, var28 + TEXT_430, TEXT_431, this.count);
         this.rect(var27 + TEXT_432, var28 + TEXT_433, var25 - TEXT_434, TEXT_435, 0.0F, this.count9);
         var28 += TEXT_436;
      }

      for (int var29 = 0; var29 < var6.size(); var29++) {
         Screen_7.MenuActionEntry var30 = (Screen_7.MenuActionEntry)var6.get(var29);
         if (var29 == var6.size() - 1) {
            this.rect(var27 + TEXT_437, var28 + 1.0F, var25 - TEXT_438, TEXT_439, 0.0F, this.count9);
            var28 += TEXT_440;
         }

         float var22 = var28;
         if (this.hovered(var27 + TEXT_441, var28, var25 - TEXT_442, TEXT_443)) {
            this.rect(var27 + TEXT_444, var28, var25 - TEXT_445, TEXT_446, TEXT_447, this.count12);
         }

         int var23 = var30.danger ? TEXT_448 : this.count;
         this.icon(var30.icon, var27 + TEXT_449, var28 + TEXT_450, TEXT_451, var23);
         this.text(var30.label, var27 + TEXT_452, var28 + TEXT_453, TEXT_454, var23);
         this.hit(var27 + TEXT_455, var22, var25 - TEXT_456, TEXT_457, () -> {
            this.json3 = null;
            var30.action.run();
         }, null);
         var28 += TEXT_458;
      }

      RenderContext.setValue(var2);
   }

   private void drawSidebar() {
      this.rect(this.value2 + this.value6 - 1.0F, this.value3 + TEXT_66, 1.0F, this.value5 - TEXT_67, 0.0F, this.count9);
      this.iconButton(this.value2 + TEXT_68, this.value3 + TEXT_69, TEXT_70, BACK, this::onClose);
      this.centered(CHATY, this.value2 + this.value6 / 2.0F, this.value3 + TEXT_71, TEXT_72, this.count);
      this.iconButton(this.value2 + this.value6 - TEXT_73, this.value3 + TEXT_74, TEXT_75, COMPOSE, () -> {
         this.enabled2 = !this.enabled2;
         this.focus(this.editBox2);
      });
      this.input(this.editBox2, this.value2 + TEXT_76, this.value3 + TEXT_77, this.value6 - TEXT_78, TEXT_79, this.enabled2 ? NAYTI_POLZOVATELYA : SEARCH, SEARCH2);
      if (!this.editBox2.getValue().equals(this.text4)) {
         this.text4 = this.editBox2.getValue();
         this.ircMessenger.setStatusText(this.text4);
         this.value10 = 0.0F;
      }

      float var1 = this.value3 + TEXT_80;
      float var2 = this.value3 + this.value5 - TEXT_81;
      List var3 = this.rows();
      this.value10 = Math.clamp(this.value10, 0.0F, Math.max(0.0F, var3.size() * 79 - (var2 - var1)));
      this.scissor(this.value2 + 1.0F, var1, this.value6 - 2.0F, var2 - var1);
      float var4 = var1 - this.value10;

      for (Object var6_obj : var3) {
          JsonObject var6 = (JsonObject)var6_obj;
         String var7 = IrcMessenger.getJsonString(var6, CHAT, "");
         if (var4 + TEXT_82 >= var1 && var4 <= var2) {
            boolean var8 = var7.equals(this.ircMessenger.getText2());
            if (var8 || this.hovered(this.value2 + 1.0F, var4, this.value6 - 2.0F, TEXT_83)) {
               this.rect(this.value2 + 1.0F, var4, this.value6 - 2.0F, TEXT_84, 0.0F, var8 ? this.count11 : this.count12);
            }

            this.avatar(IrcMessenger.getJsonObject(var6, PROFILE2), this.value2 + TEXT_85, var4 + TEXT_86, TEXT_87, var7.equals(GLOBAL2));
            this.text(
               trim(IrcMessenger.getJsonString(var6, TITLE, var7), this.value6 - TEXT_88, TEXT_89),
               this.value2 + TEXT_90,
               var4 + TEXT_91,
               TEXT_92,
               this.count
            );
            this.text(
               trim(IrcMessenger.getJsonString(var6, PREVIEW, NACHNITE_PEREPISKU), this.value6 - TEXT_93, TEXT_94),
               this.value2 + TEXT_95,
               var4 + TEXT_96,
               TEXT_97,
               this.count2
            );
            long var9 = IrcMessenger.getLongOrDefault(var6, UNREAD);
            if (var9 > 0L) {
               this.rect(this.value2 + this.value6 - TEXT_98, var4 + TEXT_99, TEXT_100, TEXT_101, TEXT_102, this.count11);
               this.centered(var9 > TEXT_103 ? TEXT_104 : var9 + "", this.value2 + this.value6 - TEXT_105, var4 + TEXT_106, TEXT_107, this.count3);
            }

            if (IrcMessenger.getLongOrDefault(var6, TIME) > 0L) {
               this.text(time(IrcMessenger.getLongOrDefault(var6, TIME2)), this.value2 + this.value6 - TEXT_108, var4 + TEXT_109, TEXT_110, this.count2);
            }

            this.hit(
               this.value2 + 1.0F,
               Math.max(var1, var4),
               this.value6 - 2.0F,
               Math.min(var2, var4 + TEXT_111) - Math.max(var1, var4),
               () -> this.choose(var7),
               null
            );
            this.rect(this.value2 + TEXT_112, var4 + TEXT_113, this.value6 - TEXT_114, TEXT_115, 0.0F, this.count9);
         }

         var4 += TEXT_116;
      }

      if (var3.isEmpty()) {
         this.text(this.ircMessenger.hasSelf() ? NIKOGO_NE_NAYDENO : PODKLYUCHENIE, this.value2 + TEXT_117, var1 + TEXT_118, TEXT_119, this.count2);
      }

      RenderContext.popState();
      float var11 = this.value3 + this.value5 - TEXT_120;
      float var12 = this.value2 + TEXT_121;
      float var13 = this.value6 - TEXT_122;
      this.glass(var12, var11, var13, TEXT_123, TEXT_124);
      this.rect(var12 + TEXT_125 + this.animation5.getValue() * var13 / TEXT_126, var11 + TEXT_127, var13 / TEXT_128 - TEXT_129, TEXT_130, TEXT_131, this.count11);
      this.nav(var12, var11, var13 / TEXT_132, PEOPLE2, KONTAKTY, () -> {
         this.enabled2 = true;
         this.focus(this.editBox2);
      });
      this.nav(var12 + var13 / TEXT_133, var11, var13 / TEXT_134, CHAT2, CHATY2, () -> {
         this.enabled2 = false;
         this.editBox2.setValue("");
         this.focus(this.editBox);
      });
      this.nav(
         var12 + var13 * 2.0F / TEXT_135,
         var11,
         var13 / TEXT_136,
         PERSON,
         PROFIL,
         () -> this.showProfile(IrcMessenger.getJsonObject(this.ircMessenger.getJson(), SELF6))
      );
   }

   protected void extractMenuBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
   }

   private void text(String var1, float var2, float var3, float var4, int var5) {
      StringBuilder var6 = new StringBuilder();
      float var7 = var2;

      for (int var11 : var1.codePoints().toArray()) {
         int var12 = reactionIndex(var11);
         if (var12 < 0 && !fallbackPunctuation(var11)) {
            if (var11 != TEXT_678) {
               var6.appendCodePoint(var11);
            }
         } else {
            if (!var6.isEmpty()) {
               String var13 = var6.toString();
               this.plainText(var13, var7, var3, var4, var5);
               var7 += width(var13, var4);
               var6.setLength(0);
            }

            if (var12 >= 0) {
               float var15 = var4 + TEXT_676;
               float var14 = var3 + Fonts.getMainMenuFontPacket().getBitmapFont().getWidth(H, var4) - var15 / 2.0F;
               this.emoji(var12, var7, var14, var15, var5);
               var7 += var15;
            } else {
               String var16 = Character.toString(var11);
               RenderContext.drawGradientText(
                  Fonts.getMediumFontPacket(), var16, var7 * this.value15, var3 * this.value15, var4 * this.value15, var5, 0.0F, TEXT_677, 1.0F
               );
               var7 += RenderContext.getTextWidth(Fonts.getMediumFontPacket(), var16, var4, 1.0F);
            }
         }
      }

      if (!var6.isEmpty()) {
         this.plainText(var6.toString(), var7, var3, var4, var5);
      }
   }

   private void profileTile(float var1, float var2, float var3, String var4, String var5, Runnable var6) {
      this.rect(var1, var2, var3, TEXT_596, TEXT_597, this.hovered(var1, var2, var3, TEXT_598) ? this.count11 : this.count6);
      this.icon(var4, var1 + (var3 - TEXT_599) / 2.0F, var2 + TEXT_600, TEXT_601, this.count);
      this.centered(var5, var1 + var3 / 2.0F, var2 + TEXT_602, TEXT_603, this.count);
      this.hit(var1, var2, var3, TEXT_604, var6, null);
   }

   private boolean hasMessageOverlay() {
      return this.json3 != null || this.json6 != null || this.chatPeerEntry.json != null || this.chatPeerEntry2.json != null;
   }

   protected void extractPanorama(GuiGraphicsExtractor var1, float var2) {
   }

   private static boolean emojiOnly(String var0) {
      int var1 = 0;
      int var2 = 0;

      while (var2 < var0.length()) {
         int var3 = var0.codePointAt(var2);
         var2 += Character.charCount(var3);
         if (var3 != TEXT_682 && !Character.isWhitespace(var3)) {
            if (reactionIndex(var3) < 0 || ++var1 > 3) {
               return false;
            }
         }
      }

      return var1 > 0;
   }

   private boolean hovered(float var1, float var2, float var3, float var4) {
      return this.value7 >= var1 && this.value7 <= var1 + var3 && this.value8 >= var2 && this.value8 <= var2 + var4;
   }

   private void gradient(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      RenderContext.drawRect(
         var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15, var5 * this.value15, new Vector4i(var7, var6, var7, var6)
      );
   }

   private void messageAuthor(JsonObject var1, float var2, float var3, float var4) {
      String var5 = this.roleLabel(var1);
      float var6 = width(var5, TEXT_32);
      float var7 = var3 + TEXT_33;

      int var8 = switch (var5) {
         case ADMIN -> TEXT_34;
         case BETA -> TEXT_35;
         case YOUTUBER2 -> -30065;
         default -> TEXT_36;
      };
      JsonObject var13 = this.map2.get(IrcMessenger.getJsonString(var1, AUTHOR2, ""));
      if (var13 != null
         && (
            var13 == var1
               || IrcMessenger.getLongOrDefault(var1, ID5) > 0L
                  && IrcMessenger.getLongOrDefault(var13, ID6) == IrcMessenger.getLongOrDefault(var1, ID7)
         )
         && !IrcMessenger.getBoolean(var1, DELETED)) {
         int var14 = switch (var5) {
            case ADMIN2 -> -11309;
            case BETA2 -> TEXT_37;
            case YOUTUBER3 -> -8992;
            default -> TEXT_38;
         };
         RenderContext.drawText(
            Fonts.getMainMenuFontPacket(), var5, var2 * this.value15, var7 * this.value15, TEXT_39 * this.value15, var8, var14, this.value
         );
      } else {
         this.text(var5, var2, var7, TEXT_40, var8);
      }

      String var15 = IrcMessenger.getJsonString(var1, NAME, IrcMessenger.getJsonString(var1, AUTHOR3, ""));
      this.text(trim(var15, Math.max(0.0F, var4 - var6 - TEXT_41), TEXT_42), var2 + var6 + TEXT_43, var7, TEXT_44, this.count3);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.screen != null && !(this.screen instanceof ClickGuiScreen)) {
         this.screen.extractRenderState(var1, var2, var3, var4);
      }

      RenderContext.setMatrix(new Matrix4f());
      RenderContext.disable();
      RenderContext.resetValue();
      this.animation3.setTargetValue(this.enabled5 ? 0.0F : 1.0F);
      if (this.enabled5 && this.animation3.getValue() < TEXT_45) {
         this.minecraft.gui.setScreen(this.screen);
      } else {
         this.chatPeerEntry.updateMessage(this.json3);
         this.chatPeerEntry2.updateMessage(this.json6);
         this.chatPeerEntry3.updateMessage(this.json7);
         this.animation6.setTargetValue(this.enabled4 && !this.hasMessageOverlay() && !this.hasProfileOverlay() ? 1.0F : 0.0F);
         this.animation5.setTargetValue(this.json7 != null ? 2.0F : (this.enabled2 ? 0.0F : 1.0F));
         float var5 = this.animation3.getValue();
         this.updateColors();
         this.updateRoles();
         this.value = (float)((System.nanoTime() - this.time3) % TEXT_46) / value16;
         if (this.screen instanceof ClickGuiScreen var6) {
            var6.renderBackdrop(var2, var3, var5);
         }

         float var15 = this.minecraft.getWindow().getScreenWidth();
         float var16 = this.minecraft.getWindow().getScreenHeight();
         float var8 = Math.min((var15 - TEXT_47) / TEXT_48, (var16 - TEXT_49) / TEXT_50);
         float var9 = this.screen instanceof ClickGuiScreen var10 ? var10.getInterfaceScale() : Math.max(TEXT_51, Math.min(ClickGuiConfig.getValue(), var8));
         this.value15 = var9 * TEXT_52 * (TEXT_53 + TEXT_54 * var5);
         Vector2f var17 = WorldToScreen.toGuiCoords(var2, var3);
         this.value7 = var17.x / this.value15;
         this.value8 = var17.y / this.value15;
         this.value4 = TEXT_55;
         this.value5 = TEXT_56;
         this.value6 = TEXT_57;
         this.value2 = (var15 / this.value15 - this.value4) / 2.0F;
         this.value3 = (var16 / this.value15 - this.value5) / 2.0F + TEXT_58 * (1.0F - var5);
         this.sliderRowList.clear();
         RenderContext.setValue(TEXT_59 * var5);

         try {
            RenderContext.drawRoundedRect5(
               this.value2 * this.value15, this.value3 * this.value15, this.value4 * this.value15, this.value5 * this.value15, TEXT_60 * var9, this.count10
            );
            this.blur(this.value2, this.value3, this.value4, this.value5, TEXT_61, TEXT_62);
            this.rect(this.value2, this.value3, this.value4, this.value5, TEXT_63, this.count5);
            this.drawSidebar();
            this.drawConversation();
            this.outline(this.value2, this.value3, this.value4, this.value5, TEXT_64, this.count8);
            if (this.animation6.getValue() > TEXT_65) {
               int var18 = this.sliderRowList.size();
               this.drawEmojiPicker();
               if (!this.enabled4) {
                  this.sliderRowList.subList(var18, this.sliderRowList.size()).clear();
               }
            }

            if (this.chatPeerEntry.json != null) {
               this.drawContext();
               if (this.json3 == null) {
                  this.sliderRowList.clear();
               }
            }

            if (this.chatPeerEntry2.json != null) {
               this.drawForward();
               if (this.json6 == null) {
                  this.sliderRowList.clear();
               }
            }

            if (this.chatPeerEntry3.json != null) {
               this.drawProfile();
               if (this.json7 == null) {
                  this.sliderRowList.clear();
               }
            }
         } finally {
            RenderContext.resetValue();
            RenderContext.disable();
            RenderContext.setMatrix(new Matrix4f());
         }
      }
   }

   private EditBox draft(String var1) {
      EditBox var2 = this.field(2000);
      var2.setValue(this.ircMessenger.map.getOrDefault(var1, ""));
      return var2;
   }

   private void command(String var1, long var2, Runnable var4) {
      JsonObject var5 = new JsonObject();
      var5.addProperty(ID32, var2);
      this.ircMessenger.sendRequest(var1, var5, var4);
   }

   private Screen_7.ChatMessageLayout bubbleLayout(JsonObject var1, float var2) {
      boolean var3 = IrcMessenger.getJsonString(var1, AUTHOR5, "").equals(this.ircMessenger.getSelfName());
      float var4 = Math.min(TEXT_260, var2 - TEXT_261);
      float var5 = TEXT_262;
      String var6 = IrcMessenger.getBoolean(var1, DELETED2) ? MESSAGE_UDALENO : IrcMessenger.getJsonString(var1, TEXT3, "");
      float var7 = emojiOnly(var6) ? TEXT_263 : TEXT_264;
      float var8 = TEXT_265 + var7 - TEXT_266;
      List var9 = wrap(var6, var4, var7);
      float var10 = TEXT_267;

      for (Object var12_obj : var9) {
          String var12 = (String)var12_obj;
         var10 = Math.max(var10, width(var12, var7) + var5);
      }

      float var27 = TEXT_268;
      float var28 = width(this.roleLabel(var1), TEXT_269)
         + TEXT_270
         + width(IrcMessenger.getJsonString(var1, NAME4, IrcMessenger.getJsonString(var1, AUTHOR6, "")), TEXT_271);
      var10 = Math.max(var10, (float)Math.ceil(var28 + var5) + 2.0F);
      if (!IrcMessenger.getJsonString(var1, FORWARDED, "").isEmpty()) {
         var27 += TEXT_272;
         var10 = Math.max(var10, TEXT_273);
      }

      if (IrcMessenger.getLongOrDefault(var1, REPLY2) > 0L) {
         var27 += TEXT_274;
         var10 = Math.max(var10, TEXT_275);
      }

      float var13 = width((IrcMessenger.getLongOrDefault(var1, EDITED) > 0L ? RED : "") + time(IrcMessenger.getLongOrDefault(var1, TIME4)), TEXT_276)
         + (var3 ? 25 : 0);
      float var14 = width((String)var9.getLast(), var7);
      boolean var15 = var14 + var13 + TEXT_277 <= var4;
      if (var15) {
         var10 = Math.max(var10, var14 + var13 + TEXT_278 + var5);
      }

      JsonArray var16 = IrcMessenger.getJsonArray(var1, REACTIONS);
      List var17 = var16.isEmpty() ? List.of() : new ArrayList(var16.size());
      float var18 = 0.0F;
      float var19 = 0.0F;
      float var20 = 0.0F;

      for (JsonElement var22 : var16) {
         JsonObject var23 = var22.getAsJsonObject();
         String var24 = Long.toString(IrcMessenger.getLongOrDefault(var23, COUNT));
         float var25 = Math.min(var4, Math.max(TEXT_279, TEXT_280 + width(var24, TEXT_281)));
         if (var18 > 0.0F && var18 + var25 > var4) {
            var18 = 0.0F;
            var19 += TEXT_282;
         }

         var17.add(
            new Screen_7.ReactionBadge(
               IrcMessenger.getJsonString(var23, EMOJI, ""), var24, IrcMessenger.getBoolean(var23, MINE), var18, var19, var25
            )
         );
         var10 = Math.max(var10, var18 + var25 + var5);
         var18 += var25 + TEXT_283;
         var20 = var19 + TEXT_284;
      }

      float var29 = TEXT_285 + var27 + var9.size() * var8 + (var15 ? 0 : 18) + (var17.isEmpty() ? 0.0F : var20 + TEXT_286);
      return new Screen_7.ChatMessageLayout(var9, Math.min(var4 + var5, var10), var29, var7, var8, var15, var17, var20);
   }

   private void nav(float var1, float var2, float var3, String var4, String var5, Runnable var6) {
      boolean var7 = var4.equals(PERSON2) ? this.json7 != null : this.json7 == null && (var4.equals(PEOPLE7) ? this.enabled2 : !this.enabled2);
      int var8 = var7 ? this.count3 : (this.hovered(var1, var2, var3, TEXT_661) ? this.count : this.count2);
      this.icon(var4, var1 + (var3 - TEXT_662) / 2.0F, var2 + TEXT_663, TEXT_664, var8);
      this.centered(var5, var1 + var3 / 2.0F, var2 + TEXT_665, TEXT_666, var8);
      this.hit(var1, var2, var3, TEXT_667, var6, null);
   }

   private static String time(long var0) {
      return var0 <= 0L ? NEDAVNO : dateTimeFormatter.format(Instant.ofEpochMilli(var0).atZone(ZoneId.systemDefault()));
   }

   private void showProfile(JsonObject var1) {
      if (var1.has(ID23)) {
         this.enabled4 = false;
         this.json7 = var1;
         this.enabled3 = false;
         this.json3 = null;
      }
   }

   private void drawBubble(JsonObject var1, float var2, float var3, float var4, Screen_7.ChatMessageLayout var5, float var6, float var7) {
      boolean var8 = IrcMessenger.getJsonString(var1, AUTHOR7, "").equals(this.ircMessenger.getSelfName());
      float var9 = var8 ? var2 + var4 - var5.width - TEXT_287 : var2 + (this.ircMessenger.getText2().equals(GLOBAL6) ? 57 : 22);
      float var10 = this.sendProgress(var1);
      float var11 = RenderContext.getValue();
      RenderContext.setValue(var11 * var10);

      try {
         this.bubbleBody(var1, var9 + TEXT_288 * (1.0F - var10), var3 + TEXT_289 * (1.0F - var10), var5, false);
      } finally {
         RenderContext.setValue(var11);
      }

      if (!IrcMessenger.getBoolean(var1, PENDING) && !(var10 < TEXT_290)) {
         float var12 = Math.max(var6, var3);
         float var13 = Math.min(var7, var3 + var5.height);
         this.hit(var9, var12, var5.width, var13 - var12, () -> {
            if (this.enabled) {
               this.toggle(IrcMessenger.getLongOrDefault(var1, ID44));
            }
         }, () -> {
            this.json3 = var1;
            this.value11 = var9 + var5.width;
            this.value12 = var3;
         });
         if (this.ircMessenger.getText2().equals(GLOBAL7) && !var8) {
            JsonObject var14 = this.author(var1);
            if (var3 >= var6 && var3 + TEXT_291 <= var7) {
               this.avatar(var14, var2 + TEXT_292, var3 + var5.height - TEXT_293, TEXT_294, false);
               this.hit(var2 + TEXT_295, var3 + var5.height - TEXT_296, TEXT_297, TEXT_298, () -> this.showProfile(var14), null);
            }

            this.hit(
               var9 + TEXT_299,
               Math.max(var6, var3),
               var5.width - TEXT_300,
               Math.max(0.0F, Math.min(var7, var3 + TEXT_301 + TEXT_302) - Math.max(var6, var3)),
               () -> this.showAuthor(var1),
               null
            );
         }

         float var21 = var3 + var5.height - var5.reactionHeight - TEXT_303;

         for (Screen_7.ReactionBadge var16 : var5.reactions) {
            float var17 = var9 + TEXT_304 + var16.x;
            float var18 = var21 + var16.y;
            if (var18 >= var6 && var18 + TEXT_305 <= var7) {
               this.hit(var17, var18, var16.width, TEXT_306, () -> this.react(var1, var16.emoji), null);
            }
         }
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.enabled5 || this.hasMessageOverlay()) {
         return true;
      }

      if (this.hasProfileOverlay()) {
         if (this.json7 != null && this.enabled3) {
            this.editBox3.charTyped(var1);
         }

         return true;
      } else {
         return this.editBox2.isFocused() ? this.editBox2.charTyped(var1) : this.editBox.charTyped(var1);
      }
   }

   private void bubbleBody(JsonObject var1, float var2, float var3, Screen_7.ChatMessageLayout var4, boolean var5) {
      boolean var6 = IrcMessenger.getJsonString(var1, AUTHOR8, "").equals(this.ircMessenger.getSelfName());
      boolean var7 = IrcMessenger.getBoolean(var1, DELETED3);
      int var8 = this.longSet.contains(IrcMessenger.getLongOrDefault(var1, ID13)) ? this.count11 : (var6 ? this.count13 : this.count14);
      String var9 = var5 ? EXTRACTED : this.map4.getOrDefault(IrcMessenger.getLongOrDefault(var1, ID14), SINGLE2);
      this.bubbleShape(var2, var3, var4.width, var4.height, var6, var9, var8);
      float var10 = var3 + TEXT_307;
      this.messageAuthor(var1, var2 + TEXT_308, var10, var4.width - TEXT_309);
      var10 += TEXT_310;
      if (!IrcMessenger.getJsonString(var1, FORWARDED2, "").isEmpty()) {
         this.text(trim(IrcMessenger.getJsonString(var1, FORWARDED3, "") + "", var4.width - TEXT_311, TEXT_312), var2 + TEXT_313, var10, TEXT_314, this.count3);
         var10 += TEXT_315;
      }

      if (IrcMessenger.getLongOrDefault(var1, REPLY3) > 0L) {
         this.rect(var2 + TEXT_316, var10, var4.width - TEXT_317, TEXT_318, TEXT_319, this.count12);
         this.rect(var2 + TEXT_320, var10, 2.0F, TEXT_321, 1.0F, this.count3);
         this.text(
            trim(IrcMessenger.getJsonString(var1, REPLYNAME, ""), var4.width - TEXT_322, TEXT_323), var2 + TEXT_324, var10 + TEXT_325, TEXT_326, this.count3
         );
         this.text(
            trim(IrcMessenger.getJsonString(var1, REPLYTEXT, ""), var4.width - TEXT_327, TEXT_328), var2 + TEXT_329, var10 + TEXT_330, TEXT_331, this.count
         );
         var10 += TEXT_332;
      }

      for (String var12 : var4.lines) {
         this.text(var12, var2 + TEXT_333, var10, var4.font, var7 ? this.count2 : this.count);
         var10 += var4.lineHeight;
      }

      float var21 = var10 + (var4.inlineStamp ? -var4.lineHeight + var4.font - TEXT_334 : 0.0F);
      String var22 = (IrcMessenger.getLongOrDefault(var1, EDITED2) > 0L ? RED2 : "") + time(IrcMessenger.getLongOrDefault(var1, TIME5));
      this.text(var22, var2 + var4.width - TEXT_335 - width(var22, TEXT_336) - (var6 ? 25 : 0), var21, TEXT_337, this.count2);
      if (var6) {
         this.icon(
            IrcMessenger.getBoolean(var1, PENDING2) ? MORE2 : (IrcMessenger.getBoolean(var1, READ) ? CHECKS : CHECK),
            var2 + var4.width - TEXT_338 - TEXT_339,
            var21 - TEXT_340,
            TEXT_341,
            this.count3
         );
      }

      float var13 = var3 + var4.height - var4.reactionHeight - TEXT_342;

      for (Screen_7.ReactionBadge var15 : var4.reactions) {
         float var16 = var2 + TEXT_343 + var15.x;
         float var17 = var13 + var15.y;
         this.rect(var16, var17, var15.width, TEXT_344, TEXT_345, var15.mine ? this.count11 : this.count6);
         int var18 = var15.emoji.isEmpty() ? -1 : reactionIndex(var15.emoji.codePointAt(0));
         if (var18 >= 0) {
            this.emoji(var18, var16 + TEXT_346, var17 + TEXT_347, TEXT_348, -1);
         } else {
            this.text(var15.emoji, var16 + TEXT_349, var17 + TEXT_350, TEXT_351, this.count);
         }

         float var19 = var17 + TEXT_352 - Fonts.getMainMenuFontPacket().getBitmapFont().getWidth(TEXT_353, TEXT_354);
         this.text(var15.count, var16 + TEXT_355 + TEXT_356 + TEXT_357, var19, TEXT_358, this.count);
      }
   }

   private void toggle(long var1) {
      if (!this.longSet.remove(var1)) {
         this.longSet.add(var1);
      }
   }

   private void updateColors() {
      this.count = ThemeManager.getThemeColor2(ThemeColor.ACTIVE_TEXT);
      this.count2 = ThemeManager.getThemeColor2(ThemeColor.DEACTIVE_TEXT);
      this.count3 = ThemeManager.getThemeColor2(ThemeColor.MAIN);
      this.count4 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO);
      this.count5 = ThemeManager.getThemeColor2(ThemeColor.BACKGROUND);
      this.count8 = ThemeManager.getThemeColor2(ThemeColor.OUTLINE);
      this.count9 = ThemeManager.getThemeColor2(ThemeColor.LINE);
      this.count10 = ThemeManager.getThemeColor2(ThemeColor.SHADOW);
      this.count11 = ThemeManager.getThemeColor2(ThemeColor.SELECTED);
      this.count6 = ColorHelper.lerpColor(this.count5, this.count11, TEXT_26);
      this.count7 = ColorHelper.withAlpha(this.count5, TEXT_27);
      this.count14 = ColorHelper.lerpColor(this.count5, this.count11, TEXT_28);
      this.count13 = ColorHelper.lerpColor(this.count5, this.count3, TEXT_29);
      this.count12 = ColorHelper.withAlpha(this.count3, (this.count3 >>> 24) / TEXT_30 * TEXT_31);
   }

   private void centered(String var1, float var2, float var3, float var4, int var5) {
      this.text(var1, var2 - width(var1, var4) / 2.0F, var3, var4, var5);
   }

   private static String presence(JsonObject var0) {
      if (IrcMessenger.getBoolean(var0, ONLINE2)) {
         return SETI2;
      }

      long var1 = IrcMessenger.getLongOrDefault(var0, SEEN2);
      if (var1 <= 0L) {
         return BYL_NEDAVNO;
      }

      long var3 = Math.max(0L, (System.currentTimeMillis() - var1) / TEXT_378);
      return var3 < 1L ? BYL_ONLY_CHTO : (var3 < TEXT_379 ? var3 + "" : time(var1) + "");
   }

   private float sendProgress(JsonObject var1) {
      for (Screen_7.EmoteEntry var3 : this.emoteEntryList) {
         if (var3.text.equals(this.ircMessenger.getText2()) && var3.matchesId(var1)) {
            return var3.animation2.getValue();
         }
      }

      return 1.0F;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.enabled5) {
         return true;
      }

      if (this.json6 != null) {
         this.value14 = Math.max(0.0F, this.value14 - (float)var7 * TEXT_684);
         return true;
      }

      if (!this.hasMessageOverlay() && !this.hasProfileOverlay()) {
         Vector2f var9 = WorldToScreen.toGuiCoords(var1, var3);
         if (var9.x / this.value15 < this.value2 + this.value6) {
            this.value10 = (float)(this.value10 - var7 * TEXT_685);
         } else {
            this.value9 = Math.max(0.0F, this.value9 + (float)var7 * TEXT_686);
         }

         return true;
      } else {
         return true;
      }
   }

   private static float width(String var0, float var1) {
      float var2 = 0.0F;
      StringBuilder var3 = new StringBuilder();

      for (int var7 : var0.codePoints().toArray()) {
         if (reactionIndex(var7) >= 0) {
            var2 += var1 + TEXT_680;
         } else if (fallbackPunctuation(var7)) {
            var2 += RenderContext.getTextWidth(Fonts.getMediumFontPacket(), Character.toString(var7), var1, 1.0F);
         } else if (var7 != TEXT_681) {
            var3.appendCodePoint(var7);
         }
      }

      return var2 + RenderContext.getTextWidth(Fonts.getMainMenuFontPacket(), var3.toString(), var1, 1.0F);
   }

   private void plainText(String var1, float var2, float var3, float var4, int var5) {
      RenderContext.drawGradientText(
         Fonts.getMainMenuFontPacket(), var1, var2 * this.value15, var3 * this.value15, var4 * this.value15, var5, 0.0F, TEXT_679, 1.0F
      );
   }

   private void send() {
      if (!this.editBox.getValue().isBlank()) {
         EditBox var1 = this.editBox;
         String var2 = this.editBox.getValue();
         boolean var3 = var2.stripLeading().matches(BAN_MUTE_S);
         if (!var3 || this.ircMessenger.getText2().equals(GLOBAL10) && RoleBadges.isEnabled()) {
            if (!var3
               && this.ircMessenger.getText2().equals(GLOBAL11)
               && IrcMessenger.getBoolean(this.ircMessenger.getJson(), MUTED2)
               && IrcMessenger.getLongOrDefault(this.ircMessenger.getJson(), MUTEUNTIL3) > System.currentTimeMillis()) {
               this.ircMessenger
                  .setText(
                     time(IrcMessenger.getLongOrDefault(this.ircMessenger.getJson(), MUTEUNTIL4)) + IrcMessenger.getJsonString(this.ircMessenger.getJson(), MUTEREASON2, "")
                  );
            } else {
               JsonObject var4 = new JsonObject();
               var4.addProperty(TEXT5, var2);
               if (this.json5 != null) {
                  var4.addProperty(ID26, IrcMessenger.getLongOrDefault(this.json5, ID27));
               }

               if (this.json4 != null) {
                  var4.addProperty(REPLY6, IrcMessenger.getLongOrDefault(this.json4, ID28));
               }

               JsonObject var5 = var4.deepCopy();
               var5.addProperty(ID29, -1);
               var5.addProperty(AUTHOR14, this.ircMessenger.getSelfName());
               var5.addProperty(NAME9, IrcMessenger.getJsonString(IrcMessenger.getJsonObject(this.ircMessenger.getJson(), SELF4), NAME10, ""));
               var5.addProperty(ROLE3, this.map.getOrDefault(this.ircMessenger.getSelfName(), RoleBadges.getCredits()));
               var5.addProperty(TIME12, System.currentTimeMillis());
               var5.addProperty(PENDING3, true);
               if (this.json4 != null) {
                  var5.addProperty(REPLYTEXT2, IrcMessenger.getJsonString(this.json4, TEXT6, ""));
                  var5.addProperty(REPLYNAME2, IrcMessenger.getJsonString(this.json4, NAME11, ""));
               }

               Screen_7.EmoteEntry var6 = this.json5 == null && !var3 ? new Screen_7.EmoteEntry(this.ircMessenger.getText2(), var5) : null;
               boolean var7 = this.ircMessenger.sendRequest(this.json5 != null ? EDIT4 : SEND2, var4, () -> {
                  if (var6 != null) {
                     var6.setTime(IrcMessenger.getLongOrDefault(this.ircMessenger.getJson(), RESULTID));
                  }

                  if (var1.getValue().equals(var2)) {
                     var1.setValue("");
                  }

                  if (this.editBox == var1) {
                     this.json4 = this.json5 = null;
                     this.value9 = 0.0F;
                     this.ircMessenger.resetTimers();
                  }
               });
               if (var7 && var6 != null) {
                  var6.text2 = IrcMessenger.getJsonString(var4, NONCE, "");
                  this.emoteEntryList.add(var6);
                  this.value9 = 0.0F;
                  this.ircMessenger.resetTimers();
               }
            }
         } else {
            this.ircMessenger.setText(KOMANDY_BAN_I);
         }
      }
   }

   private void input(EditBox var1, float var2, float var3, float var4, float var5, String var6, String var7) {
      this.glass(var2, var3, var4, var5, var5 / 2.0F);
      float var8 = var7 == null ? TEXT_605 : TEXT_606;
      if (var7 != null) {
         this.icon(var7, var2 + TEXT_607, var3 + (var5 - TEXT_608) / 2.0F, TEXT_609, this.count2);
      }

      String var9 = var1.getValue();
      int var10 = var1.getCursorPosition();
      int var11 = 0;

      while (var11 < var10 && width(var9.substring(var11, var10), TEXT_610) > var4 - var8 - TEXT_611) {
         var11 = var9.offsetByCodePoints(var11, 1);
      }

      String var12 = trim(var9.substring(var11), var4 - var8 - TEXT_612, TEXT_613);
      this.scissor(var2 + var8, var3 + TEXT_614, var4 - var8 - TEXT_615, var5 - TEXT_616);
      if (var1.isFocused()) {
         String var13 = var1.getHighlighted();
         if (!var13.isEmpty()) {
            int var14 = var9.indexOf(var13, Math.max(0, var10 - var13.length()));
            if (var14 >= var11) {
               this.rect(var2 + var8 + width(var9.substring(var11, var14), TEXT_617), var3 + TEXT_618, width(var13, TEXT_619), var5 - TEXT_620, 2.0F, this.count11);
            }
         }
      }

      this.text(var9.isEmpty() ? var6 : var12, var2 + var8, var3 + (var5 - TEXT_621) / 2.0F, TEXT_622, var9.isEmpty() ? this.count2 : this.count);
      if (var1.isFocused() && System.currentTimeMillis() % TEXT_623 < TEXT_624) {
         this.rect(var2 + var8 + width(var9.substring(var11, var10), TEXT_625), var3 + TEXT_626, TEXT_627, var5 - TEXT_628, 0.0F, this.count);
      }

      RenderContext.popState();
      int var15 = var11;
      this.hit(var2, var3, var4, var5, () -> {
         this.focus(var1);
         int var6x = var15;

         while (var6x < var9.length() && width(var9.substring(var15, var6x), TEXT_688) < this.value7 - var2 - var8) {
            var6x = var9.offsetByCodePoints(var6x, 1);
         }

         var1.moveCursorTo(var6x, false);
      }, null);
   }

   private JsonObject author(JsonObject var1) {
      String var2 = IrcMessenger.getJsonString(var1, AUTHOR12, "");
      if (var2.equals(this.ircMessenger.getSelfName())) {
         return IrcMessenger.getJsonObject(this.ircMessenger.getJson(), SELF2);
      }

      JsonObject var3 = IrcMessenger.getJsonObject(this.ircMessenger.getJson(), PEER3);
      if (var2.equals(IrcMessenger.getJsonString(var3, ID20, ""))) {
         return var3;
      }

      for (JsonElement var5 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), PEOPLE5)) {
         if (var2.equals(IrcMessenger.getJsonString(var5.getAsJsonObject(), ID21, ""))) {
            return var5.getAsJsonObject();
         }
      }

      JsonObject var6 = new JsonObject();
      var6.addProperty(ID22, var2);
      var6.addProperty(NAME7, IrcMessenger.getJsonString(var1, NAME8, var2));
      return var6;
   }

   protected void init() {
      if (this.editBox2 == null) {
         this.editBox2 = this.field(64);
         this.editBox3 = this.field(80);
         this.editBox = this.map5.computeIfAbsent(this.ircMessenger.getText2(), this::draft);
         this.text3 = this.ircMessenger.getText2();
         this.editBox.setFocused(true);
      }

      for (KeyMapping var4 : new KeyMapping[]{
         this.minecraft.options.keyUp,
         this.minecraft.options.keyDown,
         this.minecraft.options.keyLeft,
         this.minecraft.options.keyRight,
         this.minecraft.options.keyJump,
         this.minecraft.options.keyShift,
         this.minecraft.options.keySprint
      }) {
         var4.setDown(false);
      }

      this.ircMessenger.reconnect();
   }

   private void copySelection(List<JsonObject> var1) {
      StringJoiner var2 = new StringJoiner(N2);
      var1.stream()
         .filter(var1x -> this.longSet.contains(IrcMessenger.getLongOrDefault(var1x, ID33)))
         .forEach(var1x -> var2.add(IrcMessenger.getJsonString(var1x, NAME14, "") + IrcMessenger.getJsonString(var1x, TEXT7, "")));
      this.minecraft.keyboardHandler.setClipboard(var2.toString());
   }

   private void blur(float var1, float var2, float var3, float var4, float var5, float var6) {
      if (ClickGuiConfig.getCount() > 0) {
         RenderContext.drawRoundedRectColored(
            var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15, var5 * this.value15, var6 * this.value15, -1
         );
      }
   }

   private void hit(float var1, float var2, float var3, float var4, Runnable var5, Runnable var6) {
      if (var4 > 0.0F) {
         this.sliderRowList.add(new Screen_7.SliderRow(var1, var2, var3, var4, var5, var6));
      }
   }

   private void plainIconButton(float var1, float var2, float var3, String var4, Runnable var5) {
      if (this.hovered(var1, var2, var3, var3)) {
         this.rect(var1, var2, var3, var3, var3 / 2.0F, this.count12);
      }

      this.icon(var4, var1 + var3 * TEXT_668, var2 + var3 * TEXT_669, var3 * TEXT_670, this.count);
      this.hit(var1, var2, var3, var3, var5, null);
   }

   private void focus(EditBox var1) {
      this.editBox2.setFocused(var1 == this.editBox2);
      this.editBox.setFocused(var1 == this.editBox);
      this.editBox3.setFocused(var1 == this.editBox3);
   }

   private void icon(String var1, float var2, float var3, float var4, int var5) {
      ChatIconRenderer.drawIcon(var1, var2 * this.value15, var3 * this.value15, var4 * this.value15, var5);
   }

   private void texture(float var1, float var2, float var3, float var4, float var5, int var6, Identifier var7) {
      RenderContext.drawTexture(
         var1 * this.value15,
         var2 * this.value15,
         var3 * this.value15,
         var4 * this.value15,
         var5 * this.value15,
         new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
         var6,
         var7
      );
   }

   private void bubbleShape(float var1, float var2, float var3, float var4, boolean var5, String var6, int var7) {
      String var8 = (var5 ? OUT : TEXT_362) + var6;
      Identifier var9 = map3.computeIfAbsent(var8, var0 -> IdentifierFactory.getImageIdentifier("messenger/reaction_" + var0));
      float var10 = var5 ? TEXT_363 : TEXT_364;
      float var11 = TEXT_365 - var10;
      float var12 = var3 + TEXT_366;
      float var13 = var4 + TEXT_367;
      float[] var14 = new float[]{0.0F, var10, var10 + 1.0F, TEXT_368};
      float[] var15 = new float[]{0.0F, TEXT_369, TEXT_370, TEXT_371};
      float[] var16 = new float[]{0.0F, var10, var12 - var11, var12};
      float[] var17 = new float[]{0.0F, TEXT_372, var13 - TEXT_373, var13};
      float var18 = var1 - (var5 ? 2 : 8);
      float var19 = var2 - 2.0F;

      for (int var20 = 0; var20 < 3; var20++) {
         for (int var21 = 0; var21 < 3; var21++) {
            RenderContext.drawTexture(
               (var18 + var16[var21]) * this.value15,
               (var19 + var17[var20]) * this.value15,
               (var16[var21 + 1] - var16[var21]) * this.value15,
               (var17[var20 + 1] - var17[var20]) * this.value15,
               0.0F,
               new Vector4f(
                  var14[var21] / TEXT_374, var15[var20] / TEXT_375, (var14[var21 + 1] - var14[var21]) / TEXT_376, (var15[var20 + 1] - var15[var20]) / TEXT_377
               ),
               var7,
               var9
            );
         }
      }
   }

   private static List<String> wrap(String var0, float var1, float var2) {
      String var3 = "" + var1 + var2 + var0;
      List var4 = map7.get(var3);
      if (var4 != null) {
         return var4;
      }

      ArrayList var5 = new ArrayList();

      for (String var9 : var0.split(N3, -1)) {
         StringBuilder var10 = new StringBuilder();

         for (int var14 : var9.codePoints().toArray()) {
            String var15 = new String(Character.toChars(var14));

            while (!var10.isEmpty() && width(var10 + var15, var2) > var1) {
               int var16 = var10.lastIndexOf(TEXT_683);
               if (var16 > 0) {
                  var5.add(var10.substring(0, var16));
                  var10.delete(0, var16 + 1);
               } else {
                  var5.add(var10.toString());
                  var10.setLength(0);
               }
            }

            var10.append(var15);
         }

         var5.add(var10.toString());
      }

      if (map7.size() > 512) {
         map7.clear();
      }

      map7.put(var3, var5);
      return var5;
   }

   public void onClose() {
      if (!this.enabled5) {
         this.enabled5 = true;
         this.animation3.setDuration(TEXT_687);
      }
   }

   private void drawConversation() {
      float var1 = this.value2 + this.value6;
      float var2 = this.value4 - this.value6;
      JsonObject var3 = this.ircMessenger.getJson();
      boolean var4 = this.ircMessenger.getText2().equals(GLOBAL5);
      boolean var5 = this.ircMessenger.getText2().equals(IrcMessenger.getJsonString(var3, CHAT6, ""));
      if (var5 && !this.ircMessenger.getText2().equals(this.text5)) {
         this.text5 = this.ircMessenger.getText2();
         this.animation4.snapTo(0.0F);
      }

      this.animation4.setTargetValue(1.0F);
      JsonObject var6 = var5 ? IrcMessenger.getJsonObject(var3, PEER2) : new JsonObject();
      String var7 = var4 ? OBSCHIY_CHAT2 : IrcMessenger.getJsonString(var6, NAME3, this.ircMessenger.getText2());
      JsonObject var8 = var5 ? IrcMessenger.getJsonObject(var3, PINNED) : new JsonObject();
      boolean var9 = this.json4 != null || this.json5 != null || this.enabled;
      float var10 = this.value3 + (var8.has(ID9) ? 144 : 88);
      float var11 = this.value3 + this.value5 - (var9 ? 123 : 86);
      ArrayList var12 = new ArrayList();
      if (var5) {
         for (JsonElement var14 : IrcMessenger.getJsonArray(var3, MESSAGES)) {
            var12.add(var14.getAsJsonObject());
         }
      }

      this.emoteEntryList.forEach(var0 -> var0.animation2.setTargetValue(1.0F));
      this.emoteEntryList
         .removeIf(var1x -> var1x.time < 0L || var1x.isExpired() && !this.ircMessenger.isNonceValid(var1x.text2) || !var1x.isExpired() && var1x.animation2.getValue() >= TEXT_689);
      if (var5) {
         for (Screen_7.EmoteEntry var25 : this.emoteEntryList) {
            if (var25.isExpired() && var25.text.equals(this.ircMessenger.getText2())) {
               var12.add(var25.json2);
            }
         }
      }

      this.map4.clear();
      this.map2.clear();

      for (int var23 = 0; var23 < var12.size(); var23++) {
         JsonObject var26 = (JsonObject)var12.get(var23);
         String var15 = IrcMessenger.getJsonString(var26, AUTHOR4, "");
         if (!var15.isEmpty()) {
            this.map2.put(var15, var26);
         }

         boolean var16 = var23 > 0 && joined((JsonObject)var12.get(var23 - 1), (JsonObject)var12.get(var23));
         boolean var17 = var23 + 1 < var12.size() && joined((JsonObject)var12.get(var23), (JsonObject)var12.get(var23 + 1));
         this.map4
            .put(IrcMessenger.getLongOrDefault((JsonObject)var12.get(var23), ID10), var16 ? (var17 ? MIDDLE : BOTTOM) : (var17 ? TOP : SINGLE));
      }

      float var24 = IrcMessenger.getBoolean(var3, HASMORE) ? TEXT_137 : TEXT_138;

      for (int var27 = 0; var27 < var12.size(); var27++) {
         float var29 = this.sendProgress((JsonObject)var12.get(var27));
         if (dayStart(var12, var27)) {
            var24 += TEXT_139 * var29;
         }

         var24 += (this.bubbleLayout((JsonObject)var12.get(var27), var2).height + messageGap(var12, var27)) * var29;
      }

      this.value13 = var24;
      if (this.time4 != this.ircMessenger.getTime3()) {
         this.time4 = this.ircMessenger.getTime3();
         if (this.value9 < TEXT_140) {
            this.value9 = 0.0F;
         }
      }

      this.value9 = Math.clamp(this.value9, 0.0F, Math.max(0.0F, var24 - (var11 - var10)));
      float var28 = RenderContext.getValue();
      RenderContext.setValue(var28 * this.animation4.getValue());
      this.scissor(var1 + TEXT_141, var10, var2 - TEXT_142, var11 - var10);
      float var30 = var11 - var24 + this.value9 + TEXT_143 * (1.0F - this.animation4.getValue());
      if (var5 && IrcMessenger.getBoolean(var3, HASMORE2)) {
         this.pill(var1 + var2 / 2.0F - TEXT_144, Math.max(var10, var30), TEXT_145, TEXT_146, RANNIE_SOOBSCHENIYA, () -> {
            this.ircMessenger.handleMessage();
            this.value9 = 0.0F;
         });
         var30 += TEXT_147;
      } else {
         var30 += TEXT_148;
      }

      for (int var32 = 0; var32 < var12.size(); var32++) {
         JsonObject var35 = (JsonObject)var12.get(var32);
         float var18 = this.sendProgress(var35);
         if (dayStart(var12, var32)) {
            String var19 = date(IrcMessenger.getLongOrDefault(var35, TIME3));
            float var20 = width(var19, TEXT_149) + TEXT_150;
            float var21 = RenderContext.getValue();
            RenderContext.setValue(var21 * var18);
            this.rect(var1 + (var2 - var20) / 2.0F, var30, var20, TEXT_151, TEXT_152, this.count6);
            this.centered(var19, var1 + var2 / 2.0F, var30 + TEXT_153, TEXT_154, this.count2);
            var30 += TEXT_155 * var18;
            RenderContext.setValue(var21);
         }

         Screen_7.ChatMessageLayout var41 = this.bubbleLayout(var35, var2);
         if (var30 + var41.height > var10 && var30 < var11) {
            this.drawBubble(var35, var1, var30, var2, var41, var10, var11);
         }

         var30 += (var41.height + messageGap(var12, var32)) * var18;
      }

      if (var12.isEmpty()) {
         String var33 = !var5 ? ZAGRUZHAEM_PEREPISKU : POKA_NO_SOOBSCHENIY;
         float var36 = width(var33, TEXT_156) + TEXT_157;
         this.rect(var1 + (var2 - var36) / 2.0F, this.value3 + this.value5 / 2.0F - TEXT_158, var36, TEXT_159, TEXT_160, this.count6);
         this.centered(var33, var1 + var2 / 2.0F, this.value3 + this.value5 / 2.0F - TEXT_161, TEXT_162, this.count);
      }

      RenderContext.popState();
      RenderContext.setValue(var28);
      this.gradient(var1 + 2.0F, this.value3 + 1.0F, var2 - TEXT_163, TEXT_164, 0.0F, this.count5, ColorHelper.withAlpha(this.count5, 0.0F));
      float var34 = Math.max(TEXT_165, Math.min(TEXT_166, width(var7, TEXT_167) + TEXT_168));
      float var37 = var1 + (var2 - var34) / 2.0F;
      this.glass(var37, this.value3 + TEXT_169, var34, TEXT_170, TEXT_171);
      this.centered(trim(var7, var34 - TEXT_172, TEXT_173), var1 + var2 / 2.0F, this.value3 + TEXT_174, TEXT_175, this.count);
      this.centered(var4 ? SOOBSCHESTVO_DIMASIK : presence(var6), var1 + var2 / 2.0F, this.value3 + TEXT_176, TEXT_177, this.count2);
      if (!var4) {
         this.hit(var37, this.value3 + TEXT_178, var34, TEXT_179, () -> this.showProfile(var6), null);
      }

      this.glass(var1 + var2 - TEXT_180, this.value3 + TEXT_181, TEXT_182, TEXT_183, TEXT_184);
      this.avatar(var6, var1 + var2 - TEXT_185, this.value3 + TEXT_186, TEXT_187, var4);
      this.hit(var1 + var2 - TEXT_188, this.value3 + TEXT_189, TEXT_190, TEXT_191, () -> {
         if (!var4) {
            this.showProfile(var6);
         }
      }, null);
      if (var8.has(ID11)) {
         this.glass(var1 + TEXT_192, this.value3 + TEXT_193, var2 - TEXT_194, TEXT_195, TEXT_196);

         for (int var38 = 0; var38 < 3; var38++) {
            this.rect(var1 + TEXT_197, this.value3 + TEXT_198 + var38 * 11, 2.0F, TEXT_199, 1.0F, this.count3);
         }

         this.text(ZAKREPLENNOE_MESSAGE, var1 + TEXT_200, this.value3 + TEXT_201, TEXT_202, this.count);
         this.text(
            trim(IrcMessenger.getJsonString(var8, TEXT, ""), var2 - TEXT_203, TEXT_204), var1 + TEXT_205, this.value3 + TEXT_206, TEXT_207, this.count2
         );
         this.icon(PIN, var1 + var2 - TEXT_208, this.value3 + TEXT_209, TEXT_210, this.count);
         this.hit(var1 + TEXT_211, this.value3 + TEXT_212, var2 - TEXT_213, TEXT_214, () -> {
            this.json3 = var8;
            this.value11 = this.value7;
            this.value12 = this.value8;
         }, null);
      }

      if (this.ircMessenger.isConnecting()) {
         this.pill(var1 + var2 - TEXT_215, var11 - TEXT_216, TEXT_217, TEXT_218, K_NOVYM_SOOBSCHENIYAM, () -> {
            this.ircMessenger.resetTimers();
            this.value9 = 0.0F;
         });
      } else if (this.value9 > TEXT_219) {
         this.iconButton(var1 + var2 - TEXT_220, var11 - TEXT_221, TEXT_222, DOWN, () -> this.value9 = 0.0F);
      }

      if (var5 && !var12.isEmpty() && this.value9 < TEXT_223 && !this.enabled5 && !this.hasMessageOverlay() && !this.hasProfileOverlay()) {
         this.ircMessenger.update(IrcMessenger.getLongOrDefault((JsonObject)var12.getLast(), ID12));
      }

      this.gradient(
         var1 + 1.0F, this.value3 + this.value5 - TEXT_224, var2 - 2.0F, TEXT_225, 0.0F, ColorHelper.withAlpha(this.count5, 0.0F), this.count5
      );
      if (var9) {
         this.glass(var1 + TEXT_226, this.value3 + this.value5 - TEXT_227, var2 - TEXT_228, TEXT_229, TEXT_230);
         this.icon(
            this.json5 != null ? EDIT : (this.enabled ? SELECT : REPLY), var1 + TEXT_231, this.value3 + this.value5 - TEXT_232, TEXT_233, this.count3
         );
         String var39 = this.enabled
            ? this.longSet.size() + ""
            : (this.json5 != null ? IZMENIT : OTVET) + IrcMessenger.getJsonString(this.json5 != null ? this.json5 : this.json4, TEXT2, "");
         this.text(trim(var39, var2 - TEXT_234, TEXT_235), var1 + TEXT_236, this.value3 + this.value5 - TEXT_237, TEXT_238, this.count);
         this.hit(var1 + TEXT_239, this.value3 + this.value5 - TEXT_240, var2 - TEXT_241, TEXT_242, () -> {
            if (this.enabled) {
               this.copySelection(var12);
            }
         }, null);
         this.plainIconButton(var1 + var2 - TEXT_243, this.value3 + this.value5 - TEXT_244, TEXT_245, CLOSE, () -> {
            this.json4 = this.json5 = null;
            this.enabled = false;
            this.longSet.clear();
         });
      }

      this.iconButton(var1 + TEXT_246, this.value3 + this.value5 - TEXT_247, TEXT_248, SMILE, () -> this.enabled4 = !this.enabled4);
      this.input(this.editBox, var1 + TEXT_249, this.value3 + this.value5 - TEXT_250, var2 - TEXT_251, TEXT_252, MESSAGE, null);
      this.iconButton(var1 + var2 - TEXT_253, this.value3 + this.value5 - TEXT_254, TEXT_255, this.ircMessenger.hasJson() ? MORE : SEND, this::send);
      boolean var40 = var5 && var4 && IrcMessenger.getBoolean(var3, MUTED) && IrcMessenger.getLongOrDefault(var3, MUTEUNTIL) > System.currentTimeMillis();
      if (!this.ircMessenger.getText().isEmpty() || !this.ircMessenger.hasSelf() || var40 || !this.ircMessenger.getNotice().isEmpty()) {
         String var42 = !this.ircMessenger.getText().isEmpty()
            ? this.ircMessenger.getText()
            : (
               !this.ircMessenger.hasSelf()
                  ? PODKLYUCHENIE2
                  : (
                     !this.ircMessenger.getNotice().isEmpty()
                        ? this.ircMessenger.getNotice()
                        : time(IrcMessenger.getLongOrDefault(var3, MUTEUNTIL2)) + IrcMessenger.getJsonString(var3, MUTEREASON, "")
                  )
            );
         this.centered(
            trim(var42, var2 - TEXT_256, TEXT_257),
            var1 + var2 / 2.0F,
            this.value3 + this.value5 - TEXT_258,
            TEXT_259,
            this.ircMessenger.getText().isEmpty() ? this.count2 : -27500
         );
      }
   }

   private static String trim(String var0, float var1, float var2) {
      if (var1 <= 0.0F) {
         return "";
      }

      if (width(var0, var2) <= var1) {
         return var0;
      }

      int var3 = var0.length();

      while (var3 > 0 && width(var0.substring(0, var3) + "", var2) > var1) {
         var3 = var0.offsetByCodePoints(var3, -1);
      }

      return var0.substring(0, var3) + "";
   }

   private static boolean fallbackPunctuation(int var0) {
      return var0 == 8230 || var0 == 183;
   }

   private void rect(float var1, float var2, float var3, float var4, float var5, int var6) {
      RenderContext.drawRoundedRect(var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15, var5 * this.value15, var6);
   }

   private void rememberRole(JsonObject var1) {
      String var2 = IrcMessenger.getJsonString(var1, ID4, "");
      String var3 = IrcMessenger.getJsonString(var1, ROLE, "");
      if (!var2.isEmpty() && !var3.isBlank()) {
         this.map.put(var2, var3);
      }
   }

   private void avatar(JsonObject var1, float var2, float var3, float var4, boolean var5) {
      if (var5) {
         this.gradient(var2, var3, var4, var4, var4 / 2.0F, this.count3, this.count4);
         this.icon(GLOBE, var2 + var4 * TEXT_629, var3 + var4 * TEXT_630, var4 * TEXT_631, this.count);
      } else {
         String var6 = IrcMessenger.getJsonString(var1, SKIN, "");
         Identifier var7 = this.map6.get(var6);
         if (var7 == null && !var6.isEmpty()) {
            try {
               UUID var8 = UUID.fromString(var6);
               var7 = DefaultPlayerSkin.get(var8).body().texturePath();
               if (this.textSet.add(var6)) {
                  CompletableFuture.<GameProfile>supplyAsync(
                        () -> this.minecraft
                           .services()
                           .profileResolver()
                           .fetchById(var8)
                           .orElse(new GameProfile(var8, IrcMessenger.getJsonString(var1, NAME13, PLAYER)))
                     )
                     .thenCompose(var1x -> this.minecraft.getSkinManager().get(var1x))
                     .thenAccept(var2x -> this.minecraft.execute(() -> var2x.ifPresent(var2xxx -> this.map6.put(var6, var2xxx.body().texturePath()))))
                     .exceptionally(var0 -> null);
               }
            } catch (RuntimeException var9) {
            }
         }

         this.gradient(var2, var3, var4, var4, var4 / 2.0F, this.count3, this.count4);
         if (var7 != null) {
            RenderContext.drawTexture(
               var2 * this.value15,
               var3 * this.value15,
               var4 * this.value15,
               var4 * this.value15,
               new Vector4f(var4 * this.value15 / 2.0F),
               new Vector4f(TEXT_632),
               new Vector4i(-1),
               var7,
               FilterMode.NEAREST
            );
            RenderContext.drawTexture(
               var2 * this.value15,
               var3 * this.value15,
               var4 * this.value15,
               var4 * this.value15,
               new Vector4f(var4 * this.value15 / 2.0F),
               new Vector4f(TEXT_633, TEXT_634, TEXT_635, TEXT_636),
               new Vector4i(-1),
               var7,
               FilterMode.NEAREST
            );
         } else {
            String var10 = IrcMessenger.getJsonString(var1, NAME12, TEXT_637);
            if (var10.isBlank()) {
               var10 = TEXT_638;
            }

            this.text(
               var10.substring(0, var10.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT),
               var2 + var4 * TEXT_639,
               var3 + var4 * TEXT_640,
               var4 * TEXT_641,
               this.count
            );
         }

         if (IrcMessenger.getBoolean(var1, ONLINE3)) {
            this.rect(var2 + var4 - TEXT_642, var3 + var4 - TEXT_643, TEXT_644, TEXT_645, TEXT_646, this.count5);
            this.rect(var2 + var4 - TEXT_647, var3 + var4 - TEXT_648, TEXT_649, TEXT_650, TEXT_651, TEXT_652);
         }
      }
   }

   private static int reactionIndex(int var0) {
      for (int var1 = 0; var1 < texts.length; var1++) {
         if (texts[var1].codePointAt(0) == var0) {
            return var1;
         }
      }

      return -1;
   }

   private void updateRoles() {
      if (this.time2 != this.ircMessenger.getTime3()) {
         this.time2 = this.ircMessenger.getTime3();
         this.map.clear();
         JsonObject var1 = this.ircMessenger.getJson();

         for (JsonElement var3 : IrcMessenger.getJsonArray(var1, CHATS)) {
            this.rememberRole(IrcMessenger.getJsonObject(var3.getAsJsonObject(), PROFILE));
         }

         for (JsonElement var5 : IrcMessenger.getJsonArray(var1, PEOPLE)) {
            this.rememberRole(var5.getAsJsonObject());
         }

         this.rememberRole(IrcMessenger.getJsonObject(var1, PEER));
         this.rememberRole(IrcMessenger.getJsonObject(var1, SELF));
         if (!this.ircMessenger.getSelfName().isEmpty()) {
            this.map.putIfAbsent(this.ircMessenger.getSelfName(), RoleBadges.getCredits());
         }
      }
   }

   private static String date(long var0) {
      LocalDate var2 = Instant.ofEpochMilli(var0).atZone(ZoneId.systemDefault()).toLocalDate();
      if (var2.equals(LocalDate.now())) {
         return SEGODNYA;
      } else {
         return var2.equals(LocalDate.now().minusDays(1L)) ? VCHERA : DateTimeFormatter.ofPattern(D_MMMM, Locale.forLanguageTag(RU)).format(var2);
      }
   }

   private void iconButton(float var1, float var2, float var3, String var4, Runnable var5) {
      this.glass(var1, var2, var3, var3, var3 / 2.0F);
      this.plainIconButton(var1, var2, var3, var4, var5);
   }

   private void pill(float var1, float var2, float var3, float var4, String var5, Runnable var6) {
      this.glass(var1, var2, var3, var4, var4 / 2.0F);
      if (this.hovered(var1, var2, var3, var4)) {
         this.rect(var1, var2, var3, var4, var4 / 2.0F, this.count12);
      }

      String var7 = trim(var5, var3 - TEXT_653, var4 > TEXT_654 ? TEXT_655 : TEXT_656);
      this.centered(var7, var1 + var3 / 2.0F, var2 + (var4 - (var4 > TEXT_657 ? 15 : 12)) / 2.0F, var4 > TEXT_658 ? TEXT_659 : TEXT_660, this.count);
      this.hit(var1, var2, var3, var4, var6, null);
   }

   private void outline(float var1, float var2, float var3, float var4, float var5, int var6) {
      RenderContext.drawRoundedRect(
         var1 * this.value15, var2 * this.value15, var3 * this.value15, var4 * this.value15, TEXT_671 * this.value15, var5 * this.value15, var6
      );
   }

   private List<JsonObject> rows() {
      ArrayList var1 = new ArrayList();
      HashSet var2 = new HashSet();

      for (JsonElement var4 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), CHATS2)) {
         JsonObject var5 = var4.getAsJsonObject();
         if (!this.enabled2 && IrcMessenger.getJsonString(var5, TITLE2, "").toLowerCase(Locale.ROOT).contains(this.text4.toLowerCase(Locale.ROOT))) {
            var1.add(var5);
            var2.add(IrcMessenger.getJsonString(var5, CHAT3, ""));
         }
      }

      if (!var2.contains(GLOBAL3) && this.text4.isEmpty() && !this.enabled2) {
         JsonObject var8 = new JsonObject();
         var8.addProperty(CHAT4, GLOBAL4);
         var8.addProperty(TITLE3, OBSCHIY_CHAT);
         var8.addProperty(PREVIEW2, ALL_POLZOVATELI_DIMASIK);
         var1.addFirst(var8);
      }

      if (this.enabled2 || !this.text4.isBlank()) {
         for (JsonElement var10 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), PEOPLE3)) {
            JsonObject var11 = var10.getAsJsonObject();
            String var6 = IrcMessenger.getJsonString(var11, ID8, "");
            if (var2.add(var6)) {
               JsonObject var7 = new JsonObject();
               var7.addProperty(CHAT5, var6);
               var7.addProperty(TITLE4, IrcMessenger.getJsonString(var11, NAME2, var6));
               var7.addProperty(PREVIEW3, IrcMessenger.getBoolean(var11, ONLINE) ? SETI : time(IrcMessenger.getLongOrDefault(var11, SEEN)) + "");
               var7.add(PROFILE3, var11);
               var1.add(var7);
            }
         }
      }

      var1.sort(Comparator.comparingInt(var0 -> IrcMessenger.getJsonString((JsonObject)var0, CHAT13, "").equals(GLOBAL12) ? 0 : 1));
      return var1;
   }

   private void drawEmojiPicker() {
      float var1 = RenderContext.getValue();
      float var2 = this.animation6.getValue();
      RenderContext.setValue(var1 * var2);
      float var3 = this.value2 + this.value4 - TEXT_459;
      float var4 = this.value3 + this.value5 - TEXT_460 + TEXT_461 * (1.0F - var2);
      this.glass(var3, var4, TEXT_462, TEXT_463, TEXT_464);

      for (int var5 = 0; var5 < texts.length; var5++) {
         String var6 = texts[var5];
         float var7 = var3 + TEXT_465 + var5 * 45;
         this.emoji(var5, var7 + TEXT_466, var4 + TEXT_467, TEXT_468, -1);
         this.hit(var7, var4 + TEXT_469, TEXT_470, TEXT_471, () -> {
            this.editBox.insertText(var6);
            this.enabled4 = false;
            this.focus(this.editBox);
         }, null);
      }

      RenderContext.setValue(var1);
   }

   private EditBox field(int var1) {
      EditBox var2 = new EditBox(this.minecraft.font, Component.empty());
      var2.setMaxLength(var1);
      var2.setBordered(false);
      return var2;
   }

   public boolean isPauseScreen() {
      return false;
   }

   private static boolean dayStart(List<JsonObject> var0, int var1) {
      return var1 == 0
         || !date(IrcMessenger.getLongOrDefault((JsonObject)var0.get(var1 - 1), TIME6))
            .equals(date(IrcMessenger.getLongOrDefault((JsonObject)var0.get(var1), TIME7)));
   }

   private static boolean joined(JsonObject var0, JsonObject var1) {
      return IrcMessenger.getJsonString(var0, AUTHOR9, "").equals(IrcMessenger.getJsonString(var1, AUTHOR10, ""))
         && Math.abs(IrcMessenger.getLongOrDefault(var0, TIME8) - IrcMessenger.getLongOrDefault(var1, TIME9)) < TEXT_361
         && date(IrcMessenger.getLongOrDefault(var0, TIME10)).equals(date(IrcMessenger.getLongOrDefault(var1, TIME11)));
   }

   private String roleLabel(JsonObject var1) {
      String var2 = IrcMessenger.getJsonString(var1, ROLE2, "");
      if (var2.isBlank()) {
         var2 = this.map.getOrDefault(IrcMessenger.getJsonString(var1, AUTHOR, ""), DEFAULT);
      }

      String var3 = RoleBadges.getRoleName(var2);
      return var3.equals(MEDIA) ? YOUTUBER : var3;
   }

   private void drawProfile() {
      float var1 = RenderContext.getValue();
      float var2 = this.chatPeerEntry3.animation.getValue();
      RenderContext.setValue(var1 * var2);
      JsonObject var3 = this.chatPeerEntry3.json;
      this.sliderRowList.clear();
      this.blur(this.value2, this.value3, this.value4, this.value5, TEXT_499, TEXT_500);
      this.rect(this.value2, this.value3, this.value4, this.value5, TEXT_501, count15);
      this.hit(this.value2, this.value3, this.value4, this.value5, this::closeProfile, null);
      float var4 = TEXT_502;
      float var5 = TEXT_503;
      float var6 = this.value2 + this.value6 + (this.value4 - this.value6 - var4) / TEXT_504;
      float var7 = this.value3 + (this.value5 - var5) / 2.0F + TEXT_505 * (1.0F - var2);
      this.rect(var6, var7, var4, var5, TEXT_506, this.count5);
      this.hit(var6, var7, var4, var5, () -> {}, null);
      int var8 = ColorHelper.lerpColor(this.count5, this.count3, TEXT_507);
      int var9 = ColorHelper.lerpColor(this.count5, this.count4, TEXT_508);
      this.gradient(var6, var7, var4, TEXT_509, TEXT_510, var8, var9);
      this.rect(var6, var7 + TEXT_511, var4, TEXT_512, 0.0F, var9);
      this.iconButton(var6 + TEXT_513, var7 + TEXT_514, TEXT_515, BACK2, this::closeProfile);
      boolean var10 = IrcMessenger.getJsonString(var3, ID18, "").equals(this.ircMessenger.getSelfName());
      this.pill(var6 + var4 - TEXT_516, var7 + TEXT_517, TEXT_518, TEXT_519, var10 ? PRAVIT : CHAT10, () -> {
         if (var10) {
            this.enabled3 = true;
            this.editBox3.setValue(IrcMessenger.getJsonString(var3, STATUS7, ""));
            this.focus(this.editBox3);
         } else {
            this.choose(IrcMessenger.getJsonString(var3, ID38, ""));
            this.json7 = null;
         }
      });
      this.avatar(var3, var6 + var4 / 2.0F - TEXT_520, var7 + TEXT_521, TEXT_522, false);
      String var11 = trim(IrcMessenger.getJsonString(var3, NAME6, PROFIL2), var4 - TEXT_523, TEXT_524);
      this.centered(var11, var6 + var4 / 2.0F, var7 + TEXT_525, TEXT_526, this.count);
      this.centered(presence(var3), var6 + var4 / 2.0F, var7 + TEXT_527, TEXT_528, this.count2);
      float var12 = (var4 - TEXT_529) / TEXT_530;
      this.profileTile(var6 + TEXT_531, var7 + TEXT_532, var12, CHAT11, var10 ? MOI_CHATY : MESSAGE2, () -> {
         if (!var10) {
            this.choose(IrcMessenger.getJsonString(var3, ID37, ""));
         }

         this.json7 = null;
      });
      this.profileTile(
         var6 + TEXT_533 + var12,
         var7 + TEXT_534,
         var12,
         COPY2,
         KOPIROVAT_NIK,
         () -> this.minecraft.keyboardHandler.setClipboard(IrcMessenger.getJsonString(var3, NAME15, ""))
      );
      this.profileTile(var6 + TEXT_535 + var12 * 2.0F, var7 + TEXT_536, var12, var10 ? EDIT3 : SEARCH3, var10 ? STATUS : NAYTI, () -> {
         if (var10) {
            this.enabled3 = true;
            this.editBox3.setValue(IrcMessenger.getJsonString(var3, STATUS6, ""));
            this.focus(this.editBox3);
         } else {
            this.editBox2.setValue(IrcMessenger.getJsonString(var3, ID36, ""));
            this.enabled2 = true;
            this.focus(this.editBox2);
            this.json7 = null;
         }
      });
      float var13 = var7 + TEXT_537;
      this.rect(var6 + TEXT_538, var13, var4 - TEXT_539, TEXT_540, TEXT_541, this.count6);
      this.text(NAME_POLZOVATELYA, var6 + TEXT_542, var13 + TEXT_543, TEXT_544, this.count);
      this.text(IrcMessenger.getJsonString(var3, ID19, "") + "", var6 + TEXT_545, var13 + TEXT_546, TEXT_547, this.count2);
      this.plainIconButton(
         var6 + var4 - TEXT_548,
         var13 + TEXT_549,
         TEXT_550,
         COPY3,
         () -> this.minecraft.keyboardHandler.setClipboard(IrcMessenger.getJsonString(var3, ID35, ""))
      );
      this.rect(var6 + TEXT_551, var13 + TEXT_552, var4 - TEXT_553, TEXT_554, 0.0F, this.count9);
      this.text(STATUS2, var6 + TEXT_555, var13 + TEXT_556, TEXT_557, this.count);
      if (var10 && this.enabled3) {
         this.input(this.editBox3, var6 + TEXT_558, var13 + TEXT_559, var4 - TEXT_560, TEXT_561, VASH_STATUS, null);
      } else {
         this.text(
            trim(
               IrcMessenger.getJsonString(var3, STATUS3, "").isBlank() ? NE_UKAZAN : IrcMessenger.getJsonString(var3, STATUS4, ""), var4 - TEXT_562, TEXT_563
            ),
            var6 + TEXT_564,
            var13 + TEXT_565,
            TEXT_566,
            this.count2
         );
      }

      if (var10 && this.enabled3) {
         this.pill(var6 + TEXT_567, var7 + TEXT_568, var4 - TEXT_569, TEXT_570, SOKHRANIT_STATUS, () -> {
            JsonObject var1x = new JsonObject();
            var1x.addProperty(STATUS5, this.editBox3.getValue());
            this.ircMessenger.sendRequest(PROFILE4, var1x, () -> {
               this.json7 = IrcMessenger.getJsonObject(this.ircMessenger.getJson(), SELF5);
               this.enabled3 = false;
            });
         });
      } else {
         this.glass(var6 + TEXT_571, var7 + TEXT_572, var4 - TEXT_573, TEXT_574, TEXT_575);
         this.rect(var6 + TEXT_576, var7 + TEXT_577, (var4 - TEXT_578) / 2.0F, TEXT_579, TEXT_580, this.count11);
         this.centered(PROFIL3, var6 + TEXT_581 + (var4 - TEXT_582) / TEXT_583, var7 + TEXT_584, TEXT_585, this.count);
         this.centered(PEREPISKA, var6 + TEXT_586 + (var4 - TEXT_587) * TEXT_588 / TEXT_589, var7 + TEXT_590, TEXT_591, this.count);
         this.hit(var6 + var4 / 2.0F, var7 + TEXT_592, var4 / 2.0F - TEXT_593, TEXT_594, () -> {
            if (!var10) {
               this.choose(IrcMessenger.getJsonString(var3, ID34, ""));
            }

            this.json7 = null;
         }, null);
      }

      this.outline(var6, var7, var4, var5, TEXT_595, this.count8);
      RenderContext.setValue(var1);
   }

   private static float messageGap(List<JsonObject> var0, int var1) {
      return var1 + 1 < var0.size() && joined((JsonObject)var0.get(var1), (JsonObject)var0.get(var1 + 1)) ? TEXT_359 : TEXT_360;
   }

   private void react(JsonObject var1, String var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty(ID30, IrcMessenger.getLongOrDefault(var1, ID31));
      var3.addProperty(EMOJI2, var2);
      this.ircMessenger.sendRequest(REACT, var3, null);
   }

   private void emoji(int var1, float var2, float var3, float var4, int var5) {
      Vector4f var6 = colors[var1];
      float var7 = var4 / Math.max(var6.z, var6.w);
      float var8 = var6.z * var7;
      float var9 = var6.w * var7;
      RenderContext.drawRoundedTexture(
         (var2 + (var4 - var8) / 2.0F) * this.value15,
         (var3 + (var4 - var9) / 2.0F) * this.value15,
         var8 * this.value15,
         var9 * this.value15,
         0.0F,
         var6,
         var5 & TEXT_674 | TEXT_675,
         identifiers[var1],
         FilterMode.LINEAR
      );
   }

   private void showAuthor(JsonObject var1) {
      String var2 = IrcMessenger.getJsonString(var1, AUTHOR13, "");
      if (var2.equals(this.ircMessenger.getSelfName())) {
         this.showProfile(IrcMessenger.getJsonObject(this.ircMessenger.getJson(), SELF3));
      } else {
         JsonObject var3 = IrcMessenger.getJsonObject(this.ircMessenger.getJson(), PEER4);
         if (var2.equals(IrcMessenger.getJsonString(var3, ID24, ""))) {
            this.showProfile(var3);
         } else {
            for (JsonElement var5 : IrcMessenger.getJsonArray(this.ircMessenger.getJson(), PEOPLE6)) {
               if (var2.equals(IrcMessenger.getJsonString(var5.getAsJsonObject(), ID25, ""))) {
                  this.showProfile(var5.getAsJsonObject());
                  return;
               }
            }
         }
      }
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.enabled5) {
         return true;
      }

      if (var1.key() != 256) {
         if (this.hasMessageOverlay()) {
            return true;
         }

         if (this.hasProfileOverlay()) {
            if (this.json7 != null && this.enabled3) {
               this.editBox3.keyPressed(var1);
            }

            return true;
         } else {
            if (var1.key() != 257 && var1.key() != 335) {
               return this.editBox2.isFocused() ? this.editBox2.keyPressed(var1) : this.editBox.keyPressed(var1);
            }

            if (this.editBox.isFocused()) {
               this.send();
            }

            return true;
         }
      } else {
         if (this.json7 != null) {
            this.closeProfile();
         } else if (this.json6 != null) {
            this.json6 = null;
         } else if (this.json3 != null) {
            this.json3 = null;
         } else {
            if (this.hasMessageOverlay() || this.hasProfileOverlay()) {
               return true;
            }

            if (this.enabled4) {
               this.enabled4 = false;
            } else if (this.enabled) {
               this.enabled = false;
               this.longSet.clear();
            } else {
               this.onClose();
            }
         }

         return true;
      }
   }

   private record ReactionBadge(String emoji, String count, boolean mine, float x, float y, float width) {
   }

   private record SliderRow(float x, float y, float w, float h, Runnable left, Runnable right) {
      public float getH() {
         return this.h;
      }

      public float getW() {
         return this.w;
      }
   }

   private record ChatMessageLayout(
      List<String> lines,
      float width,
      float height,
      float font,
      float lineHeight,
      boolean inlineStamp,
      List<Screen_7.ReactionBadge> reactions,
      float reactionHeight
   ) {
   }

   private static final class ChatPeerEntry {
      public final CategoryAnimation animation;
      public JsonObject json;
      public static final float TEXT_1 = 12.0F;
      public static final String ID = "id";
      public static final String ID2 = "id";
      public static final float TEXT_2 = 0.001F;

      public ChatPeerEntry() {
         this.animation = new CategoryAnimation(0.0F, TEXT_1, EasingCurves.doubleTransform6);
      }

      public void updateMessage(JsonObject var1) {
         if (var1 != null) {
            if (this.json != null && !IrcMessenger.getJsonString(this.json, ID, "").equals(IrcMessenger.getJsonString(var1, ID2, ""))) {
               this.animation.snapTo(0.0F);
            }

            this.json = var1;
         }

         this.animation.setTargetValue(var1 == null ? 0.0F : 1.0F);
         if (var1 == null && this.animation.getValue() < TEXT_2) {
            this.json = null;
         }
      }
   }

   private static final class EmoteEntry {
      public final String text;
      public final JsonObject json2;
      public final CategoryAnimation animation2;
      public long time;
      public String text2;
      public static final float TEXT_3 = 7.0F;
      public static final long TEXT_4 = -1L;
      public static final String ID3 = "id";
      public static final long TEXT_5 = -1L;

      public boolean isExpired() {
         return this.time == 0L;
      }

      public EmoteEntry(String var1, JsonObject var2) {
         this.animation2 = new CategoryAnimation(0.0F, TEXT_3, EasingCurves.doubleTransform6);
         this.text2 = "";
         this.text = var1;
         this.json2 = var2;
      }

      public void setTime(long var1) {
         this.time = var1 > 0L ? var1 : TEXT_4;
      }

      public boolean matchesId(JsonObject var1) {
         return IrcMessenger.getLongOrDefault(var1, ID3) == (this.isExpired() ? TEXT_5 : this.time);
      }
   }

   private record MenuActionEntry(String icon, String label, Runnable action, boolean danger) {
   }
}
