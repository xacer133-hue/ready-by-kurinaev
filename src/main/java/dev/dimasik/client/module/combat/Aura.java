package dev.dimasik.client.module.combat;

import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ModuleManager;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketQueue;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.RotationStateMachine;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.AttackEvent;
import dev.dimasik.client.system.RotationManager;
import dev.dimasik.client.system.HumanAimRotation;
import dev.dimasik.client.system.AttackConditionChecker;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.TargetManager;
import dev.dimasik.client.system.RotationEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.VisibilityChecker;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.Rotation;
import dev.dimasik.client.system.TargetSelector;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.AuraEffectsRenderer;
import dev.dimasik.client.system.AimEvent;
import dev.dimasik.client.system.MouseSensitivityModel;
import dev.dimasik.client.system.ThemeColor;
import java.util.HashSet;
import java.util.List;
import lombok.Generated;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class Aura extends Module {
   public final SliderSetting distanceAtaki; //>> src by @setsprinting @pointdlc
   public final SliderSetting distanceRotatsii;//>> src by @setsprinting @pointdlc
   private final MultiChoiceSetting typeRotatsii;//>> src by @setsprinting @pointdlc
   private final SliderSetting faktorVysoty;//>> src by @setsprinting @pointdlc
   private final SliderSetting speedGeneratsii;//>> src by @setsprinting @pointdlc
   private final MultiChoiceSetting vidRotatsii;//>> src by @setsprinting @pointdlc
   private final SliderSetting prediction;//>> src by @setsprinting @pointdlc
   private final SliderSetting speedAima;
   private final SliderSetting fovAima;//>> src by @setsprinting @pointdlc
   private final SliderSetting multiplierSkorosti;
   private final SliderSetting dolyaVertikali;//>> src by @setsprinting @pointdlc
   private final SliderSetting rezkostDovodki;
   private final SliderSetting smoothness;//>> src by @setsprinting @pointdlc
   private final SliderSetting drozhanieGoriz;
   private final SliderSetting drozhanieVert;//>> src by @setsprinting @pointdlc
   private final MultiChoiceSetting pointPritsela;//>> src by @setsprinting @pointdlc
   private final MultiChoiceSetting typeSortirovki;
   private final SliderSetting uskorenie;
   private final SliderSetting ticks;
   public ItemListSetting settings;
   private final MultiChoiceSetting korrektsiyaDvizheniya;
   private final ItemListSetting targety;
   private final CheckboxSetting enableClientlook;
   private final MultiChoiceSetting otobrazhenieTarget;
   private final CheckboxSetting throughWalls;
   private final SliderSetting sizeChastitsZhele;
   private final SliderSetting sloiZhele;
   private final MultiChoiceSetting typeKoltsa;
   private final MultiChoiceSetting typeKvadrata;
   private final MultiChoiceSetting typePrizrakov;
   private final MultiChoiceSetting typeKristallikov;
   private final CheckboxSetting prosvechivatKristally;
   private final MultiChoiceSetting typeMolniy;
   private final CheckboxSetting prosvechivat;
   private final CheckboxSetting osveschenie;
   private final SliderSetting speedKoltsa;
   private final SliderSetting kolVoDush;
   private final CheckboxSetting krasnyyPriUdare;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting colorOtobrazheniya;
   private final ColorSetting colorGradientaKristallov;
   private final CheckboxSetting glow;
   private final CheckboxSetting prosvechivat2;
   private final CheckboxSetting iskazhenie;
   private final SliderSetting strengthIskazheniya;
   private final Aura.AuraSmoothRotation auraSmoothRotation;
   private Rotation rotation;
   private LivingEntity entity;
   private boolean enabled5;
   private final EventListener<RotationRequest> eventListener;
   private final EventListener<PlayerTickEvent.PlayerTickUpdateEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<WorldRenderEvent> eventListener4;
   private final EventListener<AttackEvent> eventListener5;
   private final EventListener<AimEvent> eventListener6;
   private final EventListener<KeyInputEvent> eventListener7;
   private int count;
   private long time;
   private long time2;
   private int count2;
   private long time3;
   private float value;
   private float value2;
   private float value3;
   private float value4;
   private long time4;
   private float value5;
   private float value6;
   private float value7;
   private float value8;
   private boolean enabled22;
   private long time5;
   private boolean enabled3;
   private boolean enabled4;
   private final EventListener<RotationEvent> eventListener8;
   private static final String AURA = "Aura";
   private static final String AVTOMATICHESKI_NAVODITSYA_I = "Автоматически наводится и бьет таргетов";
   private static final String DISTANCE_ATAKI = "Дистанция атаки";
   private static final float TEXT_110 = 3.0F;
   private static final float TEXT_210 = 5.0F;
   private static final float TEXT_310 = 0.1F;
   private static final String DISTANCE_ROTATSII = "Дистанция ротации";
   private static final float TEXT_410 = 1.5F;
   private static final float TEXT_5 = 5.0F;
   private static final float TEXT_6 = 0.1F;
   private static final String TYPE_ROTATSII = "Тип ротации";
   private static final String SMOOTH = "Smooth";
   private static final String SNAP = "Snap";
   private static final String SLOTH = "Sloth";
   private static final String FUNTIMESNAP = "FuntimeSnap";
   private static final String BMW = "BMW";
   private static final String LEGIT = "Legit";
   private static final String HVH = "HvH";
   private static final String NEURO = "Neuro";
   private static final String FAKTOR_VYSOTY = "Фактор высоты";
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 0.05F;
   private static final String SPEED_GENERATSII = "Скорость Генерации";
   private static final float TEXT_9 = 1.5F;
   private static final float TEXT_10 = 6.0F;
   private static final float TEXT_11 = 0.1F;
   private static final String VID_ROTATSII = "Вид ротации";
   private static final String OBYCHNAYA = "Обычная";
   private static final String DEFENSIV = "Дефенсив";
   private static final String DZHITTER = "Джиттер";
   private static final String PREDICTION = "Предсказание";
   private static final float TEXT_12 = 0.15F;
   private static final float TEXT_13 = 0.01F;
   private static final String SPEED_AIMA = "Скорость аима";
   private static final float TEXT_14 = 3.5F;
   private static final float TEXT_15 = 0.5F;
   private static final float TEXT_16 = 20.0F;
   private static final float TEXT_17 = 0.1F;
   private static final String FOV_AIMA = "FOV аима";
   private static final float TEXT_18 = 40.0F;
   private static final float TEXT_19 = 5.0F;
   private static final float TEXT_20 = 120.0F;
   private static final String MULTIPLIER_SKOROSTI = "Множитель скорости";
   private static final float TEXT_21 = 4.3F;
   private static final float TEXT_22 = 5.0F;
   private static final float TEXT_23 = 60.0F;
   private static final float TEXT_24 = 0.1F;
   private static final String DOLYA_VERTIKALI = "Доля вертикали";
   private static final float TEXT_25 = 0.1F;
   private static final float TEXT_26 = 0.1F;
   private static final float TEXT_27 = 1.5F;
   private static final float TEXT_28 = 0.05F;
   private static final String REZKOST_DOVODKI = "Резкость доводки";
   private static final float TEXT_29 = 12.0F;
   private static final float TEXT_30 = 15.0F;
   private static final float TEXT_31 = 0.5F;
   private static final String SMOOTHNESS = "Плавность";
   private static final float TEXT_32 = 0.45F;
   private static final float TEXT_33 = 0.05F;
   private static final float TEXT_34 = 0.5F;
   private static final float TEXT_35 = 0.01F;
   private static final String DROZHANIE_GORIZ = "Дрожание гориз.";
   private static final float TEXT_36 = 3.0F;
   private static final float TEXT_37 = 0.1F;
   private static final String DROZHANIE_VERT = "Дрожание верт.";
   private static final float TEXT_38 = 3.0F;
   private static final float TEXT_39 = 3.0F;
   private static final float TEXT_40 = 0.1F;
   private static final String POINT_PRITSELA = "Точка прицела";
   private static final String PROEKTSIYA = "Проекция";
   private static final String CENTER_TELA = "Центр тела";
   private static final String GOLOVA = "Голова";
   private static final String BLIZHAYSHAYA_POINT = "Ближайшая точка";
   private static final String TYPE_SORTIROVKI = "Тип сортировки";
   private static final String UMNAYA = "Умная";
   private static final String DISTANCE = "Дистанция";
   private static final String HEALTH = "Здоровье";
   private static final String ARMOR = "Броня";
   private static final String USKORENIE = "Ускорение";
   private static final float TEXT_41 = 6.0F;
   private static final float TEXT_42 = 0.1F;
   private static final String TICKS = "Тики";
   private static final float TEXT_43 = 8.0F;
   private static final String SETTINGS4 = "Настройки";
   private static final String ONLY_KRITY = "Только криты";
   private static final String ONLY_PRYZHKE = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN = "Проверять кулдаун";
   private static final String PROVERYAT_NAVODKU = "Проверять наводку";
   private static final String BREAK_SCHIT = "Ломать щит";
   private static final String OTZHIMAT_SCHIT = "Отжимать щит";
   private static final String NE_BIT_KOGDA = "Не бить когда ешь";
   private static final String OBKHOD_CHEREZ_WALLS = "Обход через стены";
   private static final String TPS_SINKH = "Тпс синх";
   private static final String KORREKTSIYA_DVIZHENIYA = "Коррекция движения";
   private static final String POLNOTSENNAYA = "Полноценная";
   private static final String SFOKUSIROVANNAYA = "Сфокусированная";
   private static final String NEZAMETNAYA = "Незаметная";
   private static final String TARGETY = "Таргеты";
   private static final String PLAYERS = "Игроки";
   private static final String GOLYE = "Голые";
   private static final String DRUZYA = "Друзья";
   private static final String MOBS = "Мобы";
   private static final String ENABLE_CLIENTLOOK = "Включить ClientLook";
   private static final String OTOBRAZHENIE_TARGET = "Отображение цели";
   private static final String SQUARE = "Квадрат";
   private static final String RING = "Кольцо";
   private static final String CRYSTALS = "Кристалики";
   private static final String KUB = "Куб";
   private static final String LIGHTNING = "Молнии";
   private static final String OBRUCH = "Обруч";
   private static final String PENTOGRAMMA = "Пентограмма";
   private static final String GHOSTS = "Призраки";
   private static final String ROMBIKI = "Ромбики";
   private static final String TREUGOLNIK = "Треугольник";
   private static final String THROUGH_WALLS = "Сквозь стены";
   private static final String SIZE_CHASTITS_ZHELE = "Размер частиц желе";
   private static final float TEXT_44 = 0.2F;
   private static final float TEXT_45 = 0.08F;
   private static final float TEXT_46 = 0.45F;
   private static final float TEXT_47 = 0.01F;
   private static final String SLOI_ZHELE = "Слои желе";
   private static final float TEXT_48 = 14.0F;
   private static final float TEXT_49 = 6.0F;
   private static final float TEXT_50 = 22.0F;
   private static final String TYPE_KOLTSA = "Тип кольца";
   private static final String TYPE_1 = "Тип 1";
   private static final String TYPE_2 = "Тип 2";
   private static final String TYPE_3 = "Тип 3";
   private static final String TYPE_KVADRATA = "Тип квадрата";
   private static final String TYPE_12 = "Тип 1";
   private static final String TYPE_22 = "Тип 2";
   private static final String TYPE_PRIZRAKOV = "Тип призраков";
   private static final String TYPE_13 = "Тип 1";
   private static final String TYPE_23 = "Тип 2";
   private static final String TYPE_32 = "Тип 3";
   private static final String TYPE_4 = "Тип 4";
   private static final String TYPE_5 = "Тип 5";
   private static final String TYPE_6 = "Тип 6";
   private static final String TYPE_7 = "Тип 7";
   private static final String TYPE_8 = "Тип 8";
   private static final String TYPE_KRISTALLIKOV = "Тип кристалликов";
   private static final String TYPE_14 = "Тип 1";
   private static final String TYPE_24 = "Тип 2";
   private static final String TYPE_33 = "Тип 3";
   private static final String TYPE_42 = "Тип 4";
   private static final String PROSVECHIVAT_KRISTALLY = "Просвечивать кристаллы";
   private static final String TYPE_MOLNIY = "Тип молний";
   private static final String TYPE_15 = "Тип 1";
   private static final String TYPE_25 = "Тип 2";
   private static final String TYPE_34 = "Тип 3";
   private static final String PROSVECHIVAT = "Просвечивать";
   private static final String OSVESCHENIE = "Освещение";
   private static final String SPEED_KOLTSA = "Скорость кольца";
   private static final float TEXT_51 = 1.2F;
   private static final float TEXT_52 = 0.1F;
   private static final float TEXT_53 = 5.0F;
   private static final float TEXT_54 = 0.1F;
   private static final String KOL_VO_DUSH = "Кол-во душ";
   private static final float TEXT_55 = 3.0F;
   private static final float TEXT_56 = 4.0F;
   private static final String KRASNYY_PRI_UDARE = "Красный при ударе";
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR_OTOBRAZHENIYA = "Цвет отображения";
   private static final int TEXT_57 = -65400;
   private static final String COLOR_GRADIENTA_KRISTALLOV = "Цвет градиента кристаллов";
   private static final int TEXT_58 = -11486721;
   private static final String GLOW = "Свечение";
   private static final String PROSVECHIVAT2 = "Просвечивать";
   private static final String ISKAZHENIE = "Искажение";
   private static final String STRENGTH_ISKAZHENIYA = "Сила искажения";
   private static final float TEXT_59 = 12.0F;
   private static final float TEXT_60 = 3.0F;
   private static final float TEXT_61 = 30.0F;
   private static final String FUNTIMESNAP2 = "FuntimeSnap";
   private static final double TEXT_62 = 0.5;
   private static final double amount = 1.0E-6;
   private static final float TEXT_63 = -90.0F;
   private static final float TEXT_64 = 90.0F;
   private static final float value9 = 1.0E-9F;
   private static final float TEXT_65 = 0.05F;
   private static final float TEXT_66 = 7.5F;
   private static final float TEXT_67 = -7.5F;
   private static final float TEXT_68 = -90.0F;
   private static final float TEXT_69 = 90.0F;
   private static final String RING2 = "Кольцо";
   private static final String TYPE_35 = "Тип 3";
   private static final String ZHELE = "Желе";
   private static final String RING3 = "Кольцо";
   private static final String TYPE_36 = "Тип 3";
   private static final String FUNTIMESNAP3 = "FuntimeSnap";
   private static final float TEXT_70 = 6.0F;
   private static final String FUNTIMESNAP4 = "FuntimeSnap";
   private static final String LEGIT2 = "Legit";
   private static final String SPOOKY = "Spooky";
   private static final String BMW2 = "BMW";
   private static final String SNAP2 = "Snap";
   private static final String SNAP3 = "Snap";
   private static final String ONLY_KRITY2 = "Только криты";
   private static final String ONLY_PRYZHKE2 = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN2 = "Проверять кулдаун";
   private static final float TEXT_71 = 20.0F;
   private static final String MODEL_LOADED_SUCCESSFULLY = "Model loaded successfully!";
   private static final String FUNTIMESNAP5 = "FuntimeSnap";
   private static final String BMW3 = "BMW";
   private static final String SNAP4 = "Snap";
   private static final String FUNTIMESNAP6 = "FuntimeSnap";
   private static final String BMW4 = "BMW";
   private static final String SNAP5 = "Snap";
   private static final String LEGIT3 = "Legit";
   private static final String SFOKUSIROVANNAYA2 = "Сфокусированная";
   private static final String NEZAMETNAYA2 = "Незаметная";
   private static final String POLNOTSENNAYA2 = "Полноценная";
   private static final String SPOOKY2 = "Spooky";
   private static final String FUNTIMESNAP7 = "FuntimeSnap";
   private static final String HVH2 = "HvH";
   private static final String HVH3 = "HvH";
   private static final String SMOOTH2 = "Smooth";
   private static final String SNAP6 = "Snap";
   private static final String FUNTIMESNAP8 = "FuntimeSnap";
   private static final String SLOTH2 = "Sloth";
   private static final String FUNTIME = "Funtime";
   private static final String HUMAN = "Human";
   private static final String SMOOTH3 = "Smooth";
   private static final String SNAP7 = "Snap";
   private static final String NEURO2 = "Neuro";
   private static final String NE_BIT_KOGDA2 = "Не бить когда ешь";
   private static final String ONLY_KRITY3 = "Только криты";
   private static final String ONLY_PRYZHKE3 = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN3 = "Проверять кулдаун";
   private static final String OTZHIMAT_SCHIT2 = "Отжимать щит";
   private static final String HVH4 = "HvH";
   private static final String SMOOTH4 = "Smooth";
   private static final String BREAK_SCHIT2 = "Ломать щит";
   private static final String FUNTIMESNAP9 = "FuntimeSnap";
   private static final double amount2 = 1.0E-4;
   private static final double TEXT_72 = 1.25;
   private static final String HVH5 = "HvH";
   private static final String SMOOTH5 = "Smooth";
   private static final String ONLY_KRITY4 = "Только криты";
   private static final String ONLY_PRYZHKE4 = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN4 = "Проверять кулдаун";
   private static final String ONLY_KRITY5 = "Только криты";
   private static final String ONLY_PRYZHKE5 = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN5 = "Проверять кулдаун";
   private static final String FUNTIMESNAP10 = "FuntimeSnap";
   private static final double amount3 = 1.0E-8;
   private static final float TEXT_73 = 90.0F;
   private static final String PROVERYAT_NAVODKU2 = "Проверять наводку";
   private static final String PLAYERS2 = "Игроки";
   private static final String GOLYE2 = "Голые";
   private static final String DRUZYA2 = "Друзья";
   private static final String MOBS2 = "Мобы";
   private static final double amount4 = Double.MAX_VALUE;
   private static final double amount5 = 1.0E-6;
   private static final double TEXT_74 = 80.0;
   private static final double TEXT_75 = 0.01;
   private static final double TEXT_76 = 10000.0;
   private static final float TEXT_77 = 6.0F;
   private static final String PLAYERS3 = "Игроки";
   private static final String GOLYE3 = "Голые";
   private static final String DRUZYA3 = "Друзья";
   private static final String MOBS3 = "Мобы";
   private static final String PLAYERS4 = "Игроки";
   private static final String GOLYE4 = "Голые";
   private static final String DRUZYA4 = "Друзья";
   private static final String MOBS4 = "Мобы";
   private static final String NE_BIT_KOGDA3 = "Не бить когда ешь";
   private static final String ONLY_KRITY6 = "Только криты";
   private static final String ONLY_PRYZHKE6 = "Только в прыжке";
   private static final String PROVERYAT_COOLDOWN6 = "Проверять кулдаун";
   private static final float TEXT_78 = 0.5F;
   private static final float TEXT_79 = 0.5F;
   private static final double TEXT_80 = 90.0;
   private static final float value10 = 1.0E9F;
   private static final float TEXT_81 = 0.05F;
   private static final long TEXT_82 = 4166666L;
   private static final long TEXT_83 = 4166666L;
   private static final String LEGIT4 = "Legit";
   private static final String SPOOKY3 = "Spooky";
   private static final float value11 = 1.0E9F;
   private static final float TEXT_84 = 0.05F;
   private static final double TEXT_85 = 90.0;
   private static final long TEXT_86 = 140000000L;
   private static final float TEXT_87 = -1.1F;
   private static final float TEXT_88 = 1.1F;
   private static final float TEXT_89 = -0.9F;
   private static final float TEXT_90 = 0.9F;
   private static final float TEXT_91 = -90.0F;
   private static final float TEXT_92 = 90.0F;
   private static final float TEXT_93 = 650.0F;
   private static final float TEXT_94 = 11.0F;
   private static final float TEXT_95 = -9.5F;
   private static final float value12 = 1.0E-5F;
   private static final float TEXT_96 = -90.0F;
   private static final float TEXT_97 = 90.0F;
   private static final double TEXT_98 = 0.6;
   private static final double TEXT_99 = 0.6;
   private static final String CENTER_TELA2 = "Центр тела";
   private static final String GOLOVA2 = "Голова";
   private static final double TEXT_100 = 0.5;
   private static final double TEXT_101 = 0.15;
   private static final double TEXT_102 = 0.5;
   private static final String BLIZHAYSHAYA_POINT2 = "Ближайшая точка";
   private static final double amount6 = 1.0E-4;
   private static final double TEXT_103 = 0.5;
   private static final double TEXT_104 = 90.0;
   private static final double amount7 = Double.MAX_VALUE;
   private static final float TEXT_105 = -1.0F;
   private static final float TEXT_106 = -1.0F;
   private static final float TEXT_107 = 0.02F;
   private static final String OBKHOD_CHEREZ_WALLS2 = "Обход через стены";
   private static final String BMW5 = "BMW";
   private static final String HVH6 = "HvH";
   private static final String SMOOTH6 = "Smooth";
   private static final float TEXT_108 = 20.0F;
   private static final float TEXT_109 = 5.0F;
   private static final String GHOSTS2 = "Призраки";
   private static final String TYPE_26 = "Тип 2";
   private static final String TYPE_43 = "Тип 4";
   private static final String TYPE_52 = "Тип 5";
   private static final String GHOSTS3 = "Призраки";
   private static final String TYPE_27 = "Тип 2";
   private static final String TYPE_44 = "Тип 4";
   private static final String TYPE_53 = "Тип 5";
   private static final String GHOSTS4 = "Призраки";
   private static final String TYPE_28 = "Тип 2";
   private static final String TYPE_45 = "Тип 4";
   private static final String TYPE_54 = "Тип 5";
   private static final String GHOSTS5 = "Призраки";
   private static final String TYPE_29 = "Тип 2";
   private static final String ROMBIKI2 = "Ромбики";
   private static final String RING4 = "Кольцо";
   private static final String TYPE_210 = "Тип 2";
   private static final String GHOSTS6 = "Призраки";
   private static final String TYPE_211 = "Тип 2";
   private static final String TYPE_37 = "Тип 3";
   private static final String TYPE_46 = "Тип 4";
   private static final String TYPE_55 = "Тип 5";
   private static final String GHOSTS7 = "Призраки";
   private static final String TYPE_62 = "Тип 6";
   private static final String RING5 = "Кольцо";
   private static final String GHOSTS8 = "Призраки";
   private static final String CRYSTALS2 = "Кристалики";
   private static final String LIGHTNING2 = "Молнии";
   private static final String LIGHTNING3 = "Молнии";
   private static final String LIGHTNING4 = "Молнии";
   private static final String CRYSTALS3 = "Кристалики";
   private static final String CRYSTALS4 = "Кристалики";
   private static final String GHOSTS9 = "Призраки";
   private static final String SQUARE2 = "Квадрат";
   private static final String RING6 = "Кольцо";
   private static final String ONLY_KRITY7 = "Только криты";
   private static final String SNAP8 = "Snap";
   private static final String SLOTH3 = "Sloth";
   private static final String LEGIT5 = "Legit";
   private static final String LEGIT6 = "Legit";
   private static final String LEGIT7 = "Legit";
   private static final String LEGIT8 = "Legit";
   private static final String LEGIT9 = "Legit";
   private static final String LEGIT10 = "Legit";
   private static final String LEGIT11 = "Legit";
   private static final String LEGIT12 = "Legit";
   private static final String LEGIT13 = "Legit";
   private static final String HVH7 = "HvH";
   private static final String OBYCHNAYA2 = "Обычная";
   private static final String HVH8 = "HvH";
   private static final String NEURO3 = "Neuro";
   private static final String NEURO4 = "Neuro";

   public LivingEntity findTarget(float var1) {
      if (mc.player != null && mc.level != null && !(var1 <= 0.0F)) {
         List var2 = TargetSelector.findTargets3(
            var1, this.targety.isOptionEnabled(PLAYERS2), this.targety.isOptionEnabled(GOLYE2), this.targety.isOptionEnabled(DRUZYA2), this.targety.isOptionEnabled(MOBS2)
         );
         Vec3 var3 = mc.player.position();
         Vec3 var4 = mc.player.getDeltaMovement();
         LivingEntity var5 = null;
         double var6 = amount4;

         for (LivingEntity var9 : (Iterable<LivingEntity>) (Iterable) var2) {
            Vec3 var10 = var9.position().subtract(var3);
            Vec3 var11 = var9.getDeltaMovement().subtract(var4);
            double var12 = var11.lengthSqr();
            double var14 = var12 < amount5 ? 0.0 : -var10.dot(var11) / var12;
            var14 = Mth.clamp(var14, 0.0, TEXT_74);
            Vec3 var16 = var10.add(var11.scale(var14));
            double var17 = var10.dot(var4);
            double var19 = var16.lengthSqr() + var14 * TEXT_75 + (var17 <= 0.0 ? TEXT_76 : 0.0);
            if (var19 < var6) {
               var6 = var19;
               var5 = var9;
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   private void updateCounter() {
      long var1 = System.nanoTime();
      if (this.time2 == 0L) {
         this.time2 = var1;
      }

      long var3 = var1 - this.time2;
      this.count2 = this.count2 + (int)(var3 / TEXT_82);
      this.time2 = this.time2 + this.count2 * TEXT_83;

      for (this.count2 = Math.min(this.count2, 240); this.count2 > 0; this.count2--) {
         if (this.typeRotatsii.matchesOption(LEGIT4) && !this.enabled5) {
            this.rotateToTarget();
         }

         if (this.typeRotatsii.matchesOption(SPOOKY3) && !this.enabled5) {
            this.updateRotationTimer();
         }
      }
   }

   public double[] computeAngles(double var1, double var3) {
      if (mc.player != null && this.entity != null) {
         double var5 = this.entity.getX() - mc.player.getX();
         double var7 = this.entity.getZ() - mc.player.getZ();
         double var9 = Math.hypot(var5, var7);
         if (!(var9 < amount2) && !(var9 > this.distanceAtaki.getValue().floatValue() + TEXT_72)) {
            double var11 = var5 / var9;
            double var13 = var7 / var9;
            double var15 = var1 * var11 + var3 * var13;
            if (var15 < 0.0) {
               var1 -= var11 * var15;
               var3 -= var13 * var15;
            }

            return new double[]{var1, var3};
         } else {
            return new double[]{var1, var3};
         }
      } else {
         return new double[]{var1, var3};
      }
   }

   @Generated
   public CheckboxSetting getKrasnyyPriUdare() {
      return this.krasnyyPriUdare;
   }

   public boolean isRotationActive() {
      return this.isEnabled() && (this.typeRotatsii.matchesOption(HVH5) || this.typeRotatsii.matchesOption(SMOOTH5)) && this.entity != null;
   }

   private void resetRotation() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      if (this.rotation == var1.getPredictiveRotation() || var1.getRotation() == var1.getPredictiveRotation()) {
         RotationManager var2 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
         var2.getOffset4().set(var2.getOffset5());
         if (mc.player != null) {
            mc.player.setYRot(var2.getOffset5().x);
            mc.player.setXRot(var2.getOffset5().y);
         }
      }
   }

   @Generated
   public MultiChoiceSetting getKorrektsiyaDvizheniya() {
      return this.korrektsiyaDvizheniya;
   }

   @Generated
   public void setTime3(long var1) {
      this.time3 = var1;
   }

   private void updateRotationTimer() {
      if (this.entity != null && mc.gui.screen() == null) {
         long var1 = System.nanoTime();
         float var3 = this.time3 == 0L ? 0.0F : (float)(var1 - this.time3) / value11;
         this.time3 = var1;
         var3 = Mth.clamp(var3, 0.0F, TEXT_84);
         if (!(var3 <= 0.0F)) {
            Vec3 var4 = this.getTargetPoint(this.entity);
            float var5 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var4.z, var4.x)) - TEXT_85);
            float var6 = (float)(-Math.toDegrees(Math.atan2(var4.y, Math.hypot(var4.x, var4.z))));
            long var7 = TEXT_86;
            if (var1 - this.time4 >= var7) {
               this.value5 = RotationMath.randomGaussian(TEXT_87, TEXT_88);
               this.value6 = RotationMath.randomGaussian(TEXT_89, TEXT_90);
               this.time4 = var1;
            }

            float var9 = mc.player.getYRot();
            float var10 = mc.player.getXRot();
            float var11;
            float var12;
            if (VisibilityChecker.canSeeEntity(var9, var10, this.distanceAtaki.getValue().floatValue(), this.entity, false)) {
               var11 = 0.0F;
               var12 = 0.0F;
            } else {
               var11 = Mth.wrapDegrees(var5 + this.value5 - var9);
               var12 = Mth.wrapDegrees(var6 + this.value6 - var10);
               var12 = Mth.clamp(var10 + var12, TEXT_91, TEXT_92) - var10;
            }

            float var13 = TEXT_93;
            float var14 = TEXT_94;
            float var15 = Mth.clamp(Math.abs(var11) * var14, 0.0F, var13) * Math.signum(var11);
            float var16 = Mth.clamp(Math.abs(var12) * var14, 0.0F, var13) * Math.signum(var12);
            float var17 = 1.0F - (float)Math.exp(TEXT_95 * var3);
            this.value = this.value + (var15 - this.value) * var17;
            this.value2 = this.value2 + (var16 - this.value2) * var17;
            float var18 = this.value * var3;
            float var19 = this.value2 * var3;
            if (Math.abs(var18) > Math.abs(var11)) {
               var18 = var11;
            }

            if (Math.abs(var19) > Math.abs(var12)) {
               var19 = var12;
            }

            float var20 = MouseSensitivityModel.getSensitivity3();
            if (var20 > value12) {
               float var21 = var18 + this.value3;
               float var22 = Math.round(var21 / var20) * var20;
               this.value3 = var21 - var22;
               var18 = var22;
               float var23 = var19 + this.value4;
               float var24 = Math.round(var23 / var20) * var20;
               this.value4 = var23 - var24;
               var19 = var24;
            }

            float var27 = var9 + var18;
            float var28 = Mth.clamp(var10 + var19, TEXT_96, TEXT_97);
            this.auraSmoothRotation.setPosition(this.entity.position().add(0.0, this.entity.getBbHeight() * TEXT_98, 0.0));
            this.auraSmoothRotation.setOffset(var27, var28);
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().requestRotation(this.auraSmoothRotation, 1, 6)) {
               DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset5().set(var27, var28);
               mc.player.setYRot(var27);
               mc.player.setXRot(var28);
            }
         }
      } else {
         this.time3 = System.nanoTime();
         this.value = 0.0F;
         this.value2 = 0.0F;
         this.value3 = 0.0F;
         this.value4 = 0.0F;
      }
   }

   @Generated
   public SliderSetting getDrozhanieVert() {
      return this.drozhanieVert;
   }

   @Generated
   public SliderSetting getDistanceRotatsii() {
      return this.distanceRotatsii;
   }

   @Generated
   public float getValue2() {
      return this.value2;
   }

   @Override
   public void onDisable() {
      this.enabled5 = false;
      this.resetRotation();
      this.resetRotation2();
      this.entity = null;
      this.rotation = null;
      this.count = 0;
      this.time = 0L;
      this.time2 = 0L;
      this.count2 = 0;
      this.time3 = 0L;
      this.value = 0.0F;
      this.value2 = 0.0F;
      this.value3 = 0.0F;
      this.value4 = 0.0F;
      this.time4 = 0L;
      this.value5 = 0.0F;
      this.value6 = 0.0F;
      this.enabled22 = false;
      this.time5 = 0L;
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getAuraRotation().reset4();
      if (this.typeRotatsii.matchesOption(BMW5)) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(null);
      }
   }

   @Generated
   public SliderSetting getSmoothness() {
      return this.smoothness;
   }

   @Generated
   public EventListener<PlayerTickEvent.PlayerTickUpdateEvent> getEventListener2() {
      return this.eventListener2;
   }

   private boolean shouldRotate(float var1) {
      TargetManager var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      RotationStateMachine var3 = var2.getRotationStateMachine();
      if (!this.shouldRotate()) {
         if (var3.isRunning()) {
            return true;
         }

         var2.releaseRotation2(var3);
         DimasikClient.getDimasikClient().getSystemRegistry().getManager().clearRotation(var3);
         this.enabled4 = true;
         return false;
      } else {
         if (this.enabled4) {
            var3.reset3();
            this.enabled4 = false;
         }

         if (this.entity != null
            && !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getWindHop().isActive()
            && (!mc.player.isUsingItem() || mc.player.isBlocking() || !this.settings.isOptionEnabled(NE_BIT_KOGDA3))) {
            ElytraTarget var4 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
            float var5 = mc.player.isFallFlying()
                  && var4.isEnabled()
                  && this.entity.isFallFlying()
                  && RotationMath.getEntitySpeed(this.entity) > var4.getPrediktitOtBps().getValue().floatValue()
                  && var4.getElytraPeregon().getValue()
               ? var4.getDistanceAtaki().getValue()
               : var1;
            int var6 = AttackConditionChecker.checkConditions(this.entity, this.settings.isOptionEnabled(ONLY_KRITY6), this.settings.isOptionEnabled(ONLY_PRYZHKE6), true, var5, this.settings.isOptionEnabled(PROVERYAT_COOLDOWN6), 5);
            var3.updateTarget(this.entity, var6);
            return true;
         } else {
            var3.updateTarget(this.entity, -1);
            return true;
         }
      }
   }

   @Generated
   public void setEnabled4(boolean var1) {
      this.enabled4 = var1;
   }

   private boolean shouldIgnoreWalls() {
      ModuleManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager();
      return this.entity != null && this.settings.isOptionEnabled(OBKHOD_CHEREZ_WALLS2) && !mc.player.hasLineOfSight(this.entity) && !var1.getAirStuck().isEnabled() && !var1.getFreeCam().isEnabled();
   }

   @Generated
   public void setEnabled22(boolean var1) {
      this.enabled22 = var1;
   }

   @Generated
   public SliderSetting getFaktorVysoty() {
      return this.faktorVysoty;
   }

   @Generated
   public SliderSetting getPrediction() {
      return this.prediction;
   }

   @Generated
   public MultiChoiceSetting getTypeSortirovki() {
      return this.typeSortirovki;
   }

   @Generated
   public boolean getEnabled5() {
      return this.enabled5;
   }

   @Generated
   public void setValue7(float var1) {
      this.value7 = var1;
   }

   @Generated
   public CheckboxSetting getIskazhenie() {
      return this.iskazhenie;
   }

   @Generated
   public SliderSetting getSpeedAima() {
      return this.speedAima;
   }

   @Generated
   public float getValue5() {
      return this.value5;
   }

   @Generated
   public CheckboxSetting getProsvechivatKristally() {
      return this.prosvechivatKristally;
   }

   @Generated
   public void setEntity(LivingEntity var1) {
      this.entity = var1;
   }

   @Generated
   public EventListener<WorldRenderEvent> getEventListener4() {
      return this.eventListener4;
   }

   @Generated
   public ColorSetting getColorGradientaKristallov() {
      return this.colorGradientaKristallov;
   }

   public void applyEnabled(boolean var1) {
      this.enabled5 = var1;
      if (var1) {
         this.resetRotation2();
      }
   }

   @Generated
   public void setTime5(long var1) {
      this.time5 = var1;
   }

   private void applyRotation(RotationRequest var1) {
      float var2 = var1.getValue();
      float var3 = var1.getValue2();
      if (var2 != 0.0F || var3 != 0.0F) {
         double var4 = this.entity.getX() - mc.player.getX();
         double var6 = this.entity.getZ() - mc.player.getZ();
         float var8 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var6, var4)) - TEXT_104);
         double var9 = Mth.wrapDegrees(Math.toDegrees(RotationUtil.computeYaw(var8, var2, var3)));
         float var11 = var2;
         float var12 = var3;
         double var13 = amount7;

         for (float var15 = TEXT_105; var15 <= 1.0F; var15++) {
            for (float var16 = TEXT_106; var16 <= 1.0F; var16++) {
               if (var15 != 0.0F || var16 != 0.0F) {
                  double var17 = Mth.wrapDegrees(Math.toDegrees(RotationUtil.computeYaw(mc.player.getYRot(), var15, var16)));
                  double var19 = Math.abs(Mth.wrapDegrees(var9 - var17));
                  if (var19 < var13) {
                     var13 = var19;
                     var11 = var15;
                     var12 = var16;
                  }
               }
            }
         }

         var1.setValue(var11);
         var1.setValue2(var12);
      }
   }

   @Generated
   public CheckboxSetting getProsvechivat2() {
      return this.prosvechivat2;
   }

   @Generated
   public void setValue2(float var1) {
      this.value2 = var1;
   }

   @Generated
   public SliderSetting getMultiplierSkorosti() {
      return this.multiplierSkorosti;
   }

   @Generated
   public void setCount2(int var1) {
      this.count2 = var1;
   }

   private void applyElytraTarget() {
      if (this.rotation != null && this.entity != null && !this.enabled5) {
         ElytraTarget var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
         this.rotation
            .setPosition(
               var1.adjustTarget(this.entity, this.entity.position().add(0.0, this.entity.getBbHeight() / 2.0F + (mc.player.isFallFlying() ? TEXT_79 : 0.0F), 0.0))
            );
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(this.rotation);
      }
   }

   @Generated
   public SliderSetting getSizeChastitsZhele() {
      return this.sizeChastitsZhele;
   }

   @Generated
   public float getValue7() {
      return this.value7;
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener3() {
      return this.eventListener3;
   }

   private void updateAttackDistance() {
      ElytraTarget var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
      float var2 = this.distanceAtaki.getValue();
      if (var1.isEnabled()) {
         var2 = var1.getDistanceAtaki().getValue();
      }

      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled()) {
         var2 = TEXT_77;
      }

      if (mc.player.isFallFlying() && var1.isEnabled()) {
         this.entity = TargetSelector.selectTarget(
            this.entity,
            var2 + var1.getDistanceObnaruzheniya().getValue(),
            this.targety.isOptionEnabled(PLAYERS3),
            this.targety.isOptionEnabled(GOLYE3),
            this.targety.isOptionEnabled(DRUZYA3),
            this.targety.isOptionEnabled(MOBS3),
            this.typeSortirovki
         );
      } else {
         this.entity = TargetSelector.selectTarget(
            this.entity,
            var2 + this.distanceRotatsii.getValue(),
            this.targety.isOptionEnabled(PLAYERS4),
            this.targety.isOptionEnabled(GOLYE4),
            this.targety.isOptionEnabled(DRUZYA4),
            this.targety.isOptionEnabled(MOBS4),
            this.typeSortirovki
         );
      }
   }

   public void updateRotation(float var1) {
      if (!this.shouldClientLook()) {
         this.enabled22 = false;
         this.time5 = 0L;
      } else {
         Vec3 var2 = mc.player.getEyePosition(var1);
         Vec3 var3 = this.entity.getPosition(var1).add(0.0, this.entity.getBbHeight() * TEXT_62, 0.0);
         Vec3 var4 = var3.subtract(var2);
         double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
         float var7 = (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
         float var8 = (float)Math.toDegrees(-Math.atan2(var4.y, Math.max(var5, amount)));
         var8 = Mth.clamp(var8, TEXT_63, TEXT_64);
         long var9 = System.nanoTime();
         RotationManager var11 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
         if (!this.enabled22) {
            Vector2f var12 = var11.getOffset4();
            if (var11.getActiveRotation() != null) {
               this.value7 = var12.x;
               this.value8 = var12.y;
            } else {
               this.value7 = mc.player.getYRot();
               this.value8 = mc.player.getXRot();
            }

            this.enabled22 = true;
            this.time5 = var9;
         }

         float var16 = (float)(var9 - this.time5) * value9;
         this.time5 = var9;
         var16 = Mth.clamp(var16, 0.0F, TEXT_65);
         float var13 = TEXT_66;
         float var14 = 1.0F - (float)Math.exp(TEXT_67 * var16);
         this.value7 = this.value7 + Mth.wrapDegrees(var7 - this.value7) * var14;
         this.value8 = this.value8 + (var8 - this.value8) * var14;
         this.value8 = Mth.clamp(this.value8, TEXT_68, TEXT_69);
         var11.getOffset4().set(this.value7, this.value8);
      }
   }

   @Generated
   public void setValue3(float var1) {
      this.value3 = var1;
   }

   @Generated
   public MultiChoiceSetting getOtobrazhenieTarget() {
      return this.otobrazhenieTarget;
   }

   public Aura() {
      super(AURA, AVTOMATICHESKI_NAVODITSYA_I, Category.COMBAT);
      this.distanceAtaki = new SliderSetting(DISTANCE_ATAKI, TEXT_110, 1.0F, TEXT_210).setValue4(TEXT_310);
      this.distanceRotatsii = new SliderSetting(DISTANCE_ROTATSII, TEXT_410, 0.0F, TEXT_5).setValue4(TEXT_6);
      this.typeRotatsii = new MultiChoiceSetting(
         TYPE_ROTATSII,
         new ModuleOption(SMOOTH),
         new ModuleOption(SNAP),
         new ModuleOption(SLOTH),
         new ModuleOption(FUNTIMESNAP),
         new ModuleOption(BMW),
         new ModuleOption(LEGIT),
         new ModuleOption(HVH),
         new ModuleOption(NEURO)
      );
      this.faktorVysoty = new SliderSetting(FAKTOR_VYSOTY, TEXT_7, 0.0F, 1.0F).setValue4(TEXT_8).visibleWhen(() -> this.typeRotatsii.matchesOption(NEURO4));
      this.speedGeneratsii = new SliderSetting(SPEED_GENERATSII, TEXT_9, 1.0F, TEXT_10)
         .setValue4(TEXT_11)
         .visibleWhen(() -> this.typeRotatsii.matchesOption(NEURO3) && FabricLoader.getInstance().isDevelopmentEnvironment());
      this.vidRotatsii = new MultiChoiceSetting(VID_ROTATSII, new ModuleOption(OBYCHNAYA), new ModuleOption(DEFENSIV), new ModuleOption(DZHITTER))
         .visibleWhen(() -> this.typeRotatsii.matchesOption(HVH8));
      this.prediction = new SliderSetting(PREDICTION, TEXT_12, 0.0F, 1.0F).setValue4(TEXT_13).visibleWhen(() -> this.typeRotatsii.matchesOption(HVH7) && this.vidRotatsii.matchesOption(OBYCHNAYA2));
      this.speedAima = new SliderSetting(SPEED_AIMA, TEXT_14, TEXT_15, TEXT_16).setValue4(TEXT_17).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT13));
      this.fovAima = new SliderSetting(FOV_AIMA, TEXT_18, TEXT_19, TEXT_20).setValue4(1.0F).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT12));
      this.multiplierSkorosti = new SliderSetting(MULTIPLIER_SKOROSTI, TEXT_21, TEXT_22, TEXT_23).setValue4(TEXT_24).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT11));
      this.dolyaVertikali = new SliderSetting(DOLYA_VERTIKALI, TEXT_25, TEXT_26, TEXT_27).setValue4(TEXT_28).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT10));
      this.rezkostDovodki = new SliderSetting(REZKOST_DOVODKI, TEXT_29, 1.0F, TEXT_30).setValue4(TEXT_31).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT9));
      this.smoothness = new SliderSetting(SMOOTHNESS, TEXT_32, TEXT_33, TEXT_34).setValue4(TEXT_35).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT8));
      this.drozhanieGoriz = new SliderSetting(DROZHANIE_GORIZ, 1.0F, 0.0F, TEXT_36).setValue4(TEXT_37).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT7));
      this.drozhanieVert = new SliderSetting(DROZHANIE_VERT, TEXT_38, 0.0F, TEXT_39).setValue4(TEXT_40).visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT6));
      this.pointPritsela = new MultiChoiceSetting(
            POINT_PRITSELA,
            2,
            new ModuleOption(PROEKTSIYA),
            new ModuleOption(CENTER_TELA),
            new ModuleOption(GOLOVA),
            new ModuleOption(BLIZHAYSHAYA_POINT)
         )
         .visibleWhen(() -> this.typeRotatsii.matchesOption(LEGIT5));
      this.typeSortirovki = new MultiChoiceSetting(
         TYPE_SORTIROVKI, new ModuleOption(UMNAYA), new ModuleOption(DISTANCE), new ModuleOption(HEALTH), new ModuleOption(ARMOR)
      );
      this.uskorenie = new SliderSetting(USKORENIE, 1.0F, 1.0F, TEXT_41).setValue4(TEXT_42).visibleWhen(() -> this.typeRotatsii.matchesOption(SLOTH3));
      this.ticks = new SliderSetting(TICKS, 2.0F, 1.0F, TEXT_43).setValue4(1.0F).visibleWhen(() -> this.typeRotatsii.matchesOption(SNAP8));
      this.settings = new ItemListSetting(
         SETTINGS4,
         new ModuleOption(ONLY_KRITY, true),
         new ModuleOption(ONLY_PRYZHKE, true).setVisibleSupplier(() -> this.settings.isOptionEnabled(ONLY_KRITY7)),
         new ModuleOption(PROVERYAT_COOLDOWN, true),
         new ModuleOption(PROVERYAT_NAVODKU, false),
         new ModuleOption(BREAK_SCHIT, true),
         new ModuleOption(OTZHIMAT_SCHIT, true),
         new ModuleOption(NE_BIT_KOGDA, false),
         new ModuleOption(OBKHOD_CHEREZ_WALLS, false),
         new ModuleOption(TPS_SINKH, false)
      );
      this.korrektsiyaDvizheniya = new MultiChoiceSetting(KORREKTSIYA_DVIZHENIYA, new ModuleOption(POLNOTSENNAYA), new ModuleOption(SFOKUSIROVANNAYA), new ModuleOption(NEZAMETNAYA));
      this.targety = new ItemListSetting(
         TARGETY,
         new ModuleOption(PLAYERS, true),
         new ModuleOption(GOLYE, true),
         new ModuleOption(DRUZYA, false),
         new ModuleOption(MOBS, true)
      );
      this.enableClientlook = new CheckboxSetting(ENABLE_CLIENTLOOK, false);
      this.otobrazhenieTarget = new MultiChoiceSetting(
         OTOBRAZHENIE_TARGET,
         new ModuleOption(SQUARE),
         new ModuleOption(RING),
         new ModuleOption(CRYSTALS),
         new ModuleOption(KUB),
         new ModuleOption(LIGHTNING),
         new ModuleOption(OBRUCH),
         new ModuleOption(PENTOGRAMMA),
         new ModuleOption(GHOSTS),
         new ModuleOption(ROMBIKI),
         new ModuleOption(TREUGOLNIK)
      );
      this.throughWalls = new CheckboxSetting(THROUGH_WALLS, true).visibleWhen(this::isRingMode);
      this.sizeChastitsZhele = new SliderSetting(SIZE_CHASTITS_ZHELE, TEXT_44, TEXT_45, TEXT_46).setValue4(TEXT_47).visibleWhen(this::isRingMode);
      this.sloiZhele = new SliderSetting(SLOI_ZHELE, TEXT_48, TEXT_49, TEXT_50).setValue4(1.0F).visibleWhen(this::isRingMode);
      this.typeKoltsa = new MultiChoiceSetting(TYPE_KOLTSA, new ModuleOption(TYPE_1), new ModuleOption(TYPE_2), new ModuleOption(TYPE_3))
         .visibleWhen(() -> this.otobrazhenieTarget.matchesOption(RING6));
      this.typeKvadrata = new MultiChoiceSetting(TYPE_KVADRATA, new ModuleOption(TYPE_12), new ModuleOption(TYPE_22)).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(SQUARE2));
      this.typePrizrakov = new MultiChoiceSetting(
            TYPE_PRIZRAKOV,
            new ModuleOption(TYPE_13),
            new ModuleOption(TYPE_23),
            new ModuleOption(TYPE_32),
            new ModuleOption(TYPE_4),
            new ModuleOption(TYPE_5),
            new ModuleOption(TYPE_6),
            new ModuleOption(TYPE_7),
            new ModuleOption(TYPE_8)
         )
         .visibleWhen(() -> this.otobrazhenieTarget.matchesOption(GHOSTS9));
      this.typeKristallikov = new MultiChoiceSetting(
            TYPE_KRISTALLIKOV, new ModuleOption(TYPE_14), new ModuleOption(TYPE_24), new ModuleOption(TYPE_33), new ModuleOption(TYPE_42)
         )
         .visibleWhen(() -> this.otobrazhenieTarget.matchesOption(CRYSTALS4));
      this.prosvechivatKristally = new CheckboxSetting(PROSVECHIVAT_KRISTALLY, true).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(CRYSTALS3));
      this.typeMolniy = new MultiChoiceSetting(TYPE_MOLNIY, new ModuleOption(TYPE_15), new ModuleOption(TYPE_25), new ModuleOption(TYPE_34))
         .visibleWhen(() -> this.otobrazhenieTarget.matchesOption(LIGHTNING4));
      this.prosvechivat = new CheckboxSetting(PROSVECHIVAT, false).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(LIGHTNING3));
      this.osveschenie = new CheckboxSetting(OSVESCHENIE, true).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(GHOSTS8) || this.otobrazhenieTarget.matchesOption(CRYSTALS2) || this.otobrazhenieTarget.matchesOption(LIGHTNING2));
      this.speedKoltsa = new SliderSetting(SPEED_KOLTSA, TEXT_51, TEXT_52, TEXT_53).setValue4(TEXT_54).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(RING5) && !this.isRingMode());
      this.kolVoDush = new SliderSetting(KOL_VO_DUSH, TEXT_55, 2.0F, TEXT_56).setValue4(1.0F).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(GHOSTS7) && this.typePrizrakov.matchesOption(TYPE_62));
      this.krasnyyPriUdare = new CheckboxSetting(KRASNYY_PRI_UDARE, true);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true);
      this.colorOtobrazheniya = new ColorSetting(COLOR_OTOBRAZHENIYA, false, TEXT_57).visibleWhen(() -> !this.autoColorUnder.getValue());
      this.colorGradientaKristallov = new ColorSetting(COLOR_GRADIENTA_KRISTALLOV, false, TEXT_58)
         .visibleWhen(
            () -> (
                  this.otobrazhenieTarget.matchesOption(ROMBIKI2)
                     || this.otobrazhenieTarget.matchesOption(RING4) && this.typeKoltsa.matchesOption(TYPE_210)
                     || this.otobrazhenieTarget.matchesOption(GHOSTS6)
                        && (this.typePrizrakov.matchesOption(TYPE_211) || this.typePrizrakov.matchesOption(TYPE_37) || this.typePrizrakov.matchesOption(TYPE_46) || this.typePrizrakov.matchesOption(TYPE_55))
               )
               && !this.autoColorUnder.getValue()
         );
      this.glow = new CheckboxSetting(GLOW, false).visibleWhen(() -> this.otobrazhenieTarget.matchesOption(GHOSTS5) && this.typePrizrakov.matchesOption(TYPE_29));
      this.prosvechivat2 = new CheckboxSetting(PROSVECHIVAT2, true)
         .visibleWhen(() -> this.otobrazhenieTarget.matchesOption(GHOSTS4) && (this.typePrizrakov.matchesOption(TYPE_28) || this.typePrizrakov.matchesOption(TYPE_45) || this.typePrizrakov.matchesOption(TYPE_54)));
      this.iskazhenie = new CheckboxSetting(ISKAZHENIE, true)
         .visibleWhen(() -> !this.isRingMode() && (!this.otobrazhenieTarget.matchesOption(GHOSTS3) || !this.typePrizrakov.matchesOption(TYPE_27) && !this.typePrizrakov.matchesOption(TYPE_44) && !this.typePrizrakov.matchesOption(TYPE_53)));
      this.strengthIskazheniya = new SliderSetting(STRENGTH_ISKAZHENIYA, TEXT_59, TEXT_60, TEXT_61)
         .setValue4(1.0F)
         .visibleWhen(
            () -> !this.isRingMode()
               && (!this.otobrazhenieTarget.matchesOption(GHOSTS2) || !this.typePrizrakov.matchesOption(TYPE_26) && !this.typePrizrakov.matchesOption(TYPE_43) && !this.typePrizrakov.matchesOption(TYPE_52))
               && this.iskazhenie.getValue()
         );
      this.auraSmoothRotation = new Aura.AuraSmoothRotation();
      this.eventListener = this::handleRotationRequest;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::onTick;
      this.eventListener4 = this::onWorldRender;
      this.eventListener5 = this::onAttack;
      this.eventListener6 = this::onAim;
      this.eventListener7 = this::onKeyInput;
      this.enabled3 = false;
      this.eventListener8 = this::onRotation;
      this.distanceRotatsii.setValueSupplier(() -> !this.typeRotatsii.matchesOption(HVH6) && !this.typeRotatsii.matchesOption(SMOOTH6) ? TEXT_109 : TEXT_108);
      this.addSettings(
         this.typeRotatsii,
         this.vidRotatsii,
         this.speedGeneratsii,
         this.faktorVysoty,
         this.prediction,
         this.speedAima,
         this.fovAima,
         this.multiplierSkorosti,
         this.dolyaVertikali,
         this.rezkostDovodki,
         this.smoothness,
         this.drozhanieGoriz,
         this.drozhanieVert,
         this.pointPritsela,
         this.typeSortirovki,
         this.settings,
         this.distanceAtaki,
         this.distanceRotatsii,
         this.uskorenie,
         this.ticks,
         this.korrektsiyaDvizheniya,
         this.targety,
         this.enableClientlook,
         this.otobrazhenieTarget,
         this.typeKvadrata,
         this.typeKoltsa,
         this.typePrizrakov,
         this.typeKristallikov,
         this.prosvechivatKristally,
         this.typeMolniy,
         this.prosvechivat,
         this.osveschenie,
         this.speedKoltsa,
         this.kolVoDush,
         this.autoColorUnder,
         this.colorOtobrazheniya,
         this.colorGradientaKristallov,
         this.glow,
         this.prosvechivat2,
         this.iskazhenie,
         this.strengthIskazheniya,
         this.krasnyyPriUdare,
         this.throughWalls,
         this.sizeChastitsZhele,
         this.sloiZhele
      );
   }

   @Generated
   public MultiChoiceSetting getTypeKristallikov() {
      return this.typeKristallikov;
   }

   @Generated
   public void setTime4(long var1) {
      this.time4 = var1;
   }

   public boolean canAttack() {
      return false;
   }

   public boolean isTarget(Entity var1) {
      return this.isRotationActive() && var1 == this.entity;
   }

   @Generated
   public EventListener<AttackEvent> getEventListener5() {
      return this.eventListener5;
   }

   @Generated
   public SliderSetting getKolVoDush() {
      return this.kolVoDush;
   }

   @Generated
   public long getTime2() {
      return this.time2;
   }

   private void resetRotation2() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      if (this.rotation == this.auraSmoothRotation || var1.getRotation() == this.auraSmoothRotation || var1.isCurrentRotation(this.auraSmoothRotation)) {
         this.updateRotation();
      } else if (this.rotation != var1.getRotationStateMachine() && var1.getRotation() != var1.getRotationStateMachine() && !var1.isCurrentRotation(var1.getRotationStateMachine())) {
         if (this.rotation == var1.getAuraRotation() || var1.getRotation() == var1.getAuraRotation()) {
            var1.getAuraRotation().reset4();
         }

         var1.setRotation(null);
      } else {
         this.updateRotation2();
      }
   }

   @Generated
   public boolean getEnabled4() {
      return this.enabled4;
   }

   @Generated
   public boolean getEnabled22() {
      return this.enabled22;
   }

   @Generated
   public SliderSetting getStrengthIskazheniya() {
      return this.strengthIskazheniya;
   }

   private boolean shouldRotate() {
      if (!this.typeRotatsii.matchesOption(FUNTIMESNAP10)) {
         return true;
      }

      if (mc.player != null && this.entity != null) {
         Vec3 var1 = this.entity.getBoundingBox().getCenter().subtract(mc.player.getEyePosition());
         if (var1.x * var1.x + var1.z * var1.z < amount3) {
            return true;
         }

         float var2 = (float)Math.toDegrees(Math.atan2(-var1.x, var1.z));
         float var3 = DimasikClient.getDimasikClient().getSystemRegistry().getManager().getOffset4().x;
         return Math.abs(Mth.wrapDegrees(var2 - var3)) <= TEXT_73;
      } else {
         return false;
      }
   }

   @Generated
   public void setCount(int var1) {
      this.count = var1;
   }

   private boolean isRingMode() {
      return this.otobrazhenieTarget.matchesOption(RING2) && this.typeKoltsa.matchesOption(TYPE_35);
   }

   @Generated
   public void setValue4(float var1) {
      this.value4 = var1;
   }

   @Generated
   public long getTime4() {
      return this.time4;
   }

   @Generated
   public ColorSetting getColorOtobrazheniya() {
      return this.colorOtobrazheniya;
   }

   @Generated
   public MultiChoiceSetting getTypePrizrakov() {
      return this.typePrizrakov;
   }

   @Generated
   public long getTime3() {
      return this.time3;
   }

   @Generated
   public EventListener<KeyInputEvent> getEventListener7() {
      return this.eventListener7;
   }

   @Generated
   public CheckboxSetting getEnableClientlook() {
      return this.enableClientlook;
   }

   private void renderCrystal() {
      if (this.shouldIgnoreWalls()) {
         Vec3 var1 = mc.player.getEyePosition();
         Vec3 var2 = this.entity.position().add(0.0, this.entity.getBbHeight() / 2.0F, 0.0);
         double var3 = var1.distanceTo(var2);
         HashSet<BlockPos> var5 = new HashSet<>();

         for (float var6 = 0.0F; var6 <= 1.0F; var6 += TEXT_107) {
            Vec3 var7 = RotationMath.lerp(var1, var2, var6);
            BlockPos var8 = BlockPos.containing(var7);
            if (!mc.level.getBlockState(var8).isAir()) {
               var5.add(var8);
            }
         }

         BlockPos var11 = null;

         for (BlockPos var14 : var5) {
            if (var11 != null && var11.equals(var14)) {
               var5.remove(var14);
               var11 = var14;
            } else if (var11 == null) {
               var11 = var14;
            }
         }

         for (BlockPos var15 : var5) {
            Vec3 var9 = var1.subtract(var2);
            Direction var10 = Direction.getApproximateNearest(var9);
            PacketQueue.sendPacket(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var15, var10));
            PacketQueue.sendPacket(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var15, var10));
         }
      }
   }

   @Generated
   public SliderSetting getDrozhanieGoriz() {
      return this.drozhanieGoriz;
   }

   public void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && var1.getCount2() == 1 && var1.getCount() == 295 && this.rotation instanceof HumanAimRotation var2 && var2.initModel()) {
         ChatUtil.sendChatMessage(MODEL_LOADED_SUCCESSFULLY);
      }
   }

   @Generated
   public float getValue3() {
      return this.value3;
   }

   public void onAim(AimEvent var1) {
      if (!this.typeRotatsii.matchesOption(FUNTIMESNAP5)) {
         if (this.rotation != null
            && this.rotation.getRotationSpeed() == Rotation.RotationSpeed.MEDIUM
            && !this.typeRotatsii.matchesOption(BMW3)
            && !this.typeRotatsii.matchesOption(SNAP4)) {
            this.updateRotation3();
         }
      } else {
         TargetManager var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
         if (this.rotation != null
            && (this.rotation.getRotationSpeed() == Rotation.RotationSpeed.FAST || this.rotation == var2.getProjectionUtil())
            && this.shouldRotate(this.distanceAtaki.getValue())) {
            this.applyElytraTarget();
         }
      }
   }

   @Generated
   public long getTime5() {
      return this.time5;
   }

   @Generated
   public SliderSetting getSpeedGeneratsii() {
      return this.speedGeneratsii;
   }

   @Generated
   public ItemListSetting getItemList() {
      return this.settings;
   }

   private void updateRotation2() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      RotationManager var2 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
      Vector2f var3 = mc.player == null ? new Vector2f(var2.getOffset5()) : new Vector2f(mc.player.getYRot(), mc.player.getXRot());
      var2.getOffset4().set(var3);
      RotationStateMachine var4 = var1.getRotationStateMachine();
      var1.releaseRotation2(var4);
      var2.clearRotation(var4);
      var2.getOffset5().set(var3);
      var4.reset4();
      if (mc.player != null) {
         mc.player.setYRot(var3.x);
         mc.player.setXRot(var3.y);
      }
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   @Generated
   public void setTime2(long var1) {
      this.time2 = var1;
   }

   @Generated
   public void setEnabled3(boolean var1) {
      this.enabled3 = var1;
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      if (ZHELE.equals(this.otobrazhenieTarget.getText3())) {
         this.otobrazhenieTarget.handleMessage(RING3);
         this.typeKoltsa.handleMessage(TYPE_36);
      }
   }

   @Generated
   public MultiChoiceSetting getVidRotatsii() {
      return this.vidRotatsii;
   }

   @Generated
   public SliderSetting getTicks() {
      return this.ticks;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public CheckboxSetting getThroughWalls() {
      return this.throughWalls;
   }

   public void onTick(PlayerTickEvent.PlayerTickUpdateEvent var1) {
      if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isSlowFallingEnabled()) {
         this.updateElytra();
      }
   }

   @Generated
   public float getValue4() {
      return this.value4;
   }

   @Generated
   public CheckboxSetting getGlow() {
      return this.glow;
   }

   @Generated
   public SliderSetting getFovAima() {
      return this.fovAima;
   }

   @Generated
   public SliderSetting getSloiZhele() {
      return this.sloiZhele;
   }

   public boolean canAttack3() {
      return this.entity != null
         && this.shouldRotate()
         && AttackConditionChecker.canAttack(
            this.entity, this.settings.isOptionEnabled(ONLY_KRITY5), this.settings.isOptionEnabled(ONLY_PRYZHKE5), false, true, this.distanceAtaki.getValue(), this.shouldAim(), this.settings.isOptionEnabled(PROVERYAT_COOLDOWN5)
         );
   }

   @Generated
   public void setSettings(ItemListSetting var1) {
      this.settings = var1;
   }

   private void rotateToTarget() {
      if (this.entity != null && mc.gui.screen() == null) {
         Vec3 var1 = this.getAimPoint(this.entity);
         float var2 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var1.z, var1.x)) - TEXT_80);
         float var3 = (float)(-Math.toDegrees(Math.atan2(var1.y, Math.hypot(var1.x, var1.z))));
         float var4 = Mth.wrapDegrees(var2 - mc.player.getYRot());
         float var5 = Mth.wrapDegrees(var3 - mc.player.getXRot());
         if ((float)Math.hypot(var4, var5) > this.fovAima.getValue()) {
            this.time = System.nanoTime();
         } else {
            long var6 = System.nanoTime();
            float var8 = this.time == 0L ? 0.0F : (float)(var6 - this.time) / value10;
            this.time = var6;
            var8 = Mth.clamp(var8, 0.0F, TEXT_81);
            if (!(var8 <= 0.0F)) {
               if (this.drozhanieGoriz.getValue() > 0.0F) {
                  var4 += RotationMath.randomGaussian(-this.drozhanieGoriz.getValue(), this.drozhanieGoriz.getValue());
               }

               if (this.drozhanieVert.getValue() > 0.0F) {
                  var5 += RotationMath.randomGaussian(-this.drozhanieVert.getValue(), this.drozhanieVert.getValue());
               }

               float var9 = this.speedAima.getValue() * this.multiplierSkorosti.getValue();
               float var10 = var9 * this.dolyaVertikali.getValue();
               float var11 = this.rezkostDovodki.getValue();
               float var12 = Mth.clamp(var4 * var11, -var9, var9);
               float var13 = Mth.clamp(var5 * var11, -var10, var10);
               float var14 = this.smoothness.getValue();
               mc.player.turn(var12 * var8 / var14, var13 * var8 / var14);
            }
         }
      } else {
         this.time = System.nanoTime();
      }
   }

   @Generated
   public LivingEntity getEntity() {
      return this.entity;
   }

   @Generated
   public MultiChoiceSetting getTypeRotatsii() {
      return this.typeRotatsii;
   }

   @Generated
   public boolean getEnabled3() {
      return this.enabled3;
   }

   private Vec3 getTargetPoint(LivingEntity var1) {
      Vec3 var2 = mc.player.getEyePosition();
      AABB var3 = var1.getBoundingBox();
      double var4 = Mth.clamp(var2.x, var3.minX, var3.maxX);
      double var6 = Mth.clamp(var2.z, var3.minZ, var3.maxZ);
      double var8 = var3.minY + (var3.maxY - var3.minY) * TEXT_99;
      return new Vec3(var4, var8, var6).subtract(var2);
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public SliderSetting getDistanceAtaki() {
      return this.distanceAtaki;
   }

   private void onWorldRender(WorldRenderEvent var1) {
      this.updateCounter();
      AuraEffectsRenderer.setEnabled(this.iskazhenie.getValue(), this.strengthIskazheniya.getValue());
      AuraEffectsRenderer.setFlags(this.glow.getValue(), this.prosvechivat2.getValue());
      AuraEffectsRenderer.setParams(this.throughWalls.getValue(), this.sizeChastitsZhele.getValue(), this.sloiZhele.getValue().intValue());
      AuraEffectsRenderer.configure(
         this.speedKoltsa.getValue(),
         this.typeKoltsa.getModuleOption().getText(),
         this.kolVoDush.getValue().intValue(),
         this.krasnyyPriUdare.getValue(),
         this.typePrizrakov.getModuleOption().getText(),
         this.typeKristallikov.getModuleOption().getText(),
         this.prosvechivatKristally.getValue(),
         this.typeMolniy.getModuleOption().getText(),
         this.prosvechivat.getValue(),
         this.osveschenie.getValue(),
         this.typeKvadrata.getModuleOption().getText()
      );
      int var2 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorOtobrazheniya.getValue();
      int var3 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) : this.colorGradientaKristallov.getValue();
      AuraEffectsRenderer.renderEffect(var1, this.entity, this.otobrazhenieTarget.getModuleOption().getText(), var2, var3);
   }

   @Generated
   public EventListener<RotationRequest> getEventListener() {
      return this.eventListener;
   }

   @Generated
   public EventListener<RotationEvent> getEventListener8() {
      return this.eventListener8;
   }

   @Generated
   public Aura.AuraSmoothRotation getAuraSmoothRotation() {
      return this.auraSmoothRotation;
   }

   @Generated
   public SliderSetting getDolyaVertikali() {
      return this.dolyaVertikali;
   }

   public boolean shouldClientLook() {
      if (!this.isEnabled() || !this.enableClientlook.getValue() || this.entity == null || mc.player == null) {
         return false;
      } else {
         return this.typeRotatsii.matchesOption(FUNTIMESNAP2) && !this.shouldRotate() ? false : !DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled();
      }
   }

   private void moveToward(Vec3 var1) {
      if (mc.player != null && this.entity != null && var1 != null) {
         double var2 = var1.x;
         double var4 = var1.z;
         double[] var6 = this.computeAngles(var2, var4);
         mc.player.setDeltaMovement(var6[0], mc.player.getDeltaMovement().y, var6[1]);
      }
   }

   @Generated
   public void setValue5(float var1) {
      this.value5 = var1;
   }

   @Generated
   public float getValue8() {
      return this.value8;
   }

   private Vec3 getAimPoint(LivingEntity var1) {
      Vec3 var2 = mc.player.getEyePosition();
      AABB var3 = var1.getBoundingBox();
      if (this.pointPritsela.matchesOption(CENTER_TELA2)) {
         return var3.getCenter().subtract(var2);
      } else if (this.pointPritsela.matchesOption(GOLOVA2)) {
         Vec3 var16 = new Vec3((var3.minX + var3.maxX) * TEXT_100, var3.maxY - var1.getEyeHeight(var1.getPose()) * TEXT_101, (var3.minZ + var3.maxZ) * TEXT_102);
         return var16.subtract(var2);
      } else if (this.pointPritsela.matchesOption(BLIZHAYSHAYA_POINT2)) {
         double var15 = Mth.clamp(var2.x, var3.minX, var3.maxX);
         double var17 = Mth.clamp(var2.y, var3.minY, var3.maxY);
         double var18 = Mth.clamp(var2.z, var3.minZ, var3.maxZ);
         return new Vec3(var15, var17, var18).subtract(var2);
      } else {
         double var4 = Mth.clamp(var2.x, var3.minX, var3.maxX);
         double var6 = Mth.clamp(var2.z, var3.minZ, var3.maxZ);
         Vec3 var8 = mc.player.getViewVector(1.0F);
         double var9 = Math.hypot(var4 - var2.x, var6 - var2.z);
         double var11 = Math.hypot(var8.x, var8.z);
         double var13 = var11 > amount6 ? var2.y + var8.y * (var9 / var11) : var3.minY + (var3.maxY - var3.minY) * TEXT_103;
         var13 = Mth.clamp(var13, var3.minY, var3.maxY);
         return new Vec3(var4, var13, var6).subtract(var2);
      }
   }

   @Generated
   public CheckboxSetting getAutoColorUnder() {
      return this.autoColorUnder;
   }

   @Generated
   public MultiChoiceSetting getTypeMolniy() {
      return this.typeMolniy;
   }

   @Generated
   public void setTime(long var1) {
      this.time = var1;
   }

   private void updateRotationState() {
      if (!this.typeRotatsii.matchesOption(SPOOKY2) && this.rotation == this.auraSmoothRotation) {
         this.updateRotation();
         this.rotation = null;
      }

      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      if (!this.typeRotatsii.matchesOption(FUNTIMESNAP7) && (this.rotation == var1.getRotationStateMachine() || var1.getRotation() == var1.getRotationStateMachine())) {
         this.updateRotation2();
         this.rotation = null;
      }

      if (!this.typeRotatsii.matchesOption(HVH2) && (this.rotation == var1.getAuraRotation() || var1.getRotation() == var1.getAuraRotation())) {
         var1.getAuraRotation().reset4();
         if (var1.getRotation() == var1.getAuraRotation()) {
            var1.setRotation(null);
         }

         this.rotation = null;
      }

      if (this.typeRotatsii.matchesOption(HVH3)) {
         this.rotation = var1.getAuraRotation();
      } else if ((this.typeRotatsii.matchesOption(SMOOTH2) || this.typeRotatsii.matchesOption(SNAP6)) && !mc.player.isFallFlying()) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getCameraSmoother();
      } else if (this.typeRotatsii.matchesOption(FUNTIMESNAP8)) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotationStateMachine();
      } else if (this.typeRotatsii.matchesOption(SLOTH2)) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getJitterRotation();
      } else if (this.typeRotatsii.matchesOption(FUNTIME)) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getSmoothRotation();
      } else if (this.typeRotatsii.matchesOption(HUMAN)) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getPredictiveRotation();
      } else if ((this.typeRotatsii.matchesOption(SMOOTH3) || this.typeRotatsii.matchesOption(SNAP7)) && mc.player.isFallFlying()) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getProjectionUtil();
      } else if (this.typeRotatsii.matchesOption(NEURO2)) {
         this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getHumanAimRotation();
      }
   }

   @Generated
   public MultiChoiceSetting getTypeKvadrata() {
      return this.typeKvadrata;
   }

   @Generated
   public void setValue(float var1) {
      this.value = var1;
   }

   private boolean shouldAim() {
      ElytraTarget var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
      return this.settings.isOptionEnabled(PROVERYAT_NAVODKU2) && (!var1.isEnabled() || mc.player == null || !mc.player.isFallFlying());
   }

   @Generated
   public CheckboxSetting getProsvechivat() {
      return this.prosvechivat;
   }

   @Generated
   public void setValue6(float var1) {
      this.value6 = var1;
   }

   public void handleRotationRequest(RotationRequest var1) {
      if (!this.enabled5) {
         Rotation var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotation();
         if (var2 == null || !var2.getEnabled2()) {
            if (this.typeRotatsii.matchesOption(LEGIT3) && this.korrektsiyaDvizheniya.matchesOption(SFOKUSIROVANNAYA2) && this.entity != null) {
               this.applyRotation(var1);
            } else if (this.korrektsiyaDvizheniya.matchesOption(NEZAMETNAYA2)) {
               RotationUtil.applyRotation(var1);
            } else if (this.korrektsiyaDvizheniya.matchesOption(POLNOTSENNAYA2) && this.entity != null) {
               Vec3 var3 = mc.player.getEyePosition();
               Vec3 var4 = this.entity.position().add(0.0, this.entity.getBbHeight() / 2.0F, 0.0);
               Vec3 var5 = var4.subtract(var3).normalize();
               float var6 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
               RotationUtil.applyRotation(var1, var6);
            }
         }
      }
   }

   @Generated
   public SliderSetting getRezkostDovodki() {
      return this.rezkostDovodki;
   }

   @Generated
   public ItemListSetting getTargety() {
      return this.targety;
   }

   @Generated
   public float getValue6() {
      return this.value6;
   }

   @Generated
   public Rotation getRotation() {
      return this.rotation;
   }

   public int getAttackDelay(int var1) {
      if (this.entity != null && var1 >= 0 && this.shouldRotate()) {
         ElytraTarget var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
         float var3 = mc.player.isFallFlying()
               && var2.isEnabled()
               && this.entity.isFallFlying()
               && RotationMath.getEntitySpeed(this.entity) > var2.getPrediktitOtBps().getValue().floatValue()
               && var2.getElytraPeregon().getValue()
            ? var2.getDistanceAtaki().getValue()
            : this.distanceAtaki.getValue();
         return AttackConditionChecker.checkConditions(this.entity, this.settings.isOptionEnabled(ONLY_KRITY4), this.settings.isOptionEnabled(ONLY_PRYZHKE4), true, var3, this.settings.isOptionEnabled(PROVERYAT_COOLDOWN4), var1);
      } else {
         return -1;
      }
   }

   private void updateRotation3() {
      if (this.rotation != null && this.entity != null && !this.enabled5) {
         ElytraTarget var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
         this.rotation
            .setPosition(
               var1.adjustTarget(this.entity, this.entity.position().add(0.0, this.entity.getBbHeight() / 2.0F + (mc.player.isFallFlying() ? TEXT_78 : 0.0F), 0.0))
            );
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(this.rotation);
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (this.typeRotatsii.matchesOption(FUNTIMESNAP3)) {
         this.updateAttackDistance();
      }

      if (this.entity == null) {
         this.resetRotation();
         this.resetRotation2();
      } else if (this.enabled5) {
         this.resetRotation2();
         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isSlowFallingEnabled()) {
            this.updateElytra();
         }
      } else {
         this.updateRotationState();
         if (this.rotation != null) {
            float var2 = this.distanceAtaki.getValue();
            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAirStuck().isEnabled() || DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFreeCam().isEnabled()) {
               var2 = TEXT_70;
            }

            boolean var3 = !this.typeRotatsii.matchesOption(FUNTIMESNAP4) || this.shouldRotate(var2);
            if (this.typeRotatsii.matchesOption(LEGIT2)) {
               this.resetRotation2();
               this.rotation = null;
            } else if (this.typeRotatsii.matchesOption(SPOOKY)) {
               this.rotation = this.auraSmoothRotation;
            } else if (this.rotation.getRotationSpeed() == Rotation.RotationSpeed.SLOW && !this.typeRotatsii.matchesOption(BMW2) && !this.typeRotatsii.matchesOption(SNAP2) && var3) {
               this.updateRotation3();
            }

            if (this.typeRotatsii.matchesOption(SNAP3) && !mc.player.isFallFlying()) {
               if (AttackConditionChecker.canAttack(
                  this.entity, this.settings.isOptionEnabled(ONLY_KRITY2), this.settings.isOptionEnabled(ONLY_PRYZHKE2), false, true, var2, this.shouldAim(), this.settings.isOptionEnabled(PROVERYAT_COOLDOWN2)
               )) {
                  this.count = this.ticks.getValue().intValue();
               }

               if (this.count > 0) {
                  this.updateRotation3();
                  this.count--;
               } else {
                  this.resetRotation2();
               }
            }
         }

         if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getCriticals().isSlowFallingEnabled()) {
            this.updateElytra();
         }
      }
   }

   @Generated
   public void setValue8(float var1) {
      this.value8 = var1;
   }

   private void updateRotation() {
      TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
      RotationManager var2 = DimasikClient.getDimasikClient().getSystemRegistry().getManager();
      Vector2f var3 = mc.player == null ? new Vector2f(var2.getOffset5()) : new Vector2f(mc.player.getYRot(), mc.player.getXRot());
      var2.getOffset4().set(var3);
      var1.releaseRotation2(this.auraSmoothRotation);
      var2.clearRotation(this.auraSmoothRotation);
      var2.getOffset5().set(var3);
      if (mc.player != null) {
         mc.player.setYRot(var3.x);
         mc.player.setXRot(var3.y);
      }
   }

   @Generated
   public SliderSetting getUskorenie() {
      return this.uskorenie;
   }

   @Generated
   public MultiChoiceSetting getPointPritsela() {
      return this.pointPritsela;
   }

   @Generated
   public void setRotation(Rotation var1) {
      this.rotation = var1;
   }

   private void updateElytra() {
      if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getWindHop().isActive()) {
         if (!this.shouldRotate()) {
            this.enabled3 = false;
         } else {
            ElytraTarget var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getElytraTarget();
            float var2 = mc.player.isFallFlying()
                  && var1.isEnabled()
                  && this.entity.isFallFlying()
                  && RotationMath.getEntitySpeed(this.entity) > var1.getPrediktitOtBps().getValue().floatValue()
                  && var1.getElytraPeregon().getValue()
               ? var1.getDistanceAtaki().getValue()
               : this.distanceAtaki.getValue();
            boolean var3 = mc.player.getMainHandItem().is(Items.MACE);
            if (!mc.player.isUsingItem() || mc.player.isBlocking() || !this.settings.isOptionEnabled(NE_BIT_KOGDA2)) {
               this.enabled3 = AttackConditionChecker.canAttack(
                  this.entity, this.settings.isOptionEnabled(ONLY_KRITY3), this.settings.isOptionEnabled(ONLY_PRYZHKE3), true, true, var2, this.shouldAim(), this.settings.isOptionEnabled(PROVERYAT_COOLDOWN3)
               );
               if (this.enabled3) {
                  this.renderCrystal();
                  if (this.settings.isOptionEnabled(OTZHIMAT_SCHIT2) && mc.player.isBlocking()) {
                     mc.player.releaseUsingItem();
                  }

                  Vec3 var4 = mc.player.getDeltaMovement();
                  mc.gameMode.attack(mc.player, this.entity);
                  mc.player.swing(InteractionHand.MAIN_HAND);
                  if ((this.typeRotatsii.matchesOption(HVH4) || this.typeRotatsii.matchesOption(SMOOTH4))
                     && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getStrafe().isEnabled()
                     && !mc.player.isFallFlying()) {
                     this.moveToward(var4);
                  }

                  if (this.settings.isOptionEnabled(BREAK_SCHIT2)) {
                     this.swapToAxe();
                  }

                  if (this.typeRotatsii.matchesOption(FUNTIMESNAP9)) {
                     DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getRotationStateMachine().startRotation();
                  }
               }
            }
         }
      }
   }

   @Generated
   public SliderSetting getSpeedKoltsa() {
      return this.speedKoltsa;
   }

   @Generated
   public MultiChoiceSetting getTypeKoltsa() {
      return this.typeKoltsa;
   }

   @Generated
   public EventListener<AimEvent> getEventListener6() {
      return this.eventListener6;
   }

   private void swapToAxe() {
      int var1 = ItemActionUtil.findAxe();
      if (this.entity.getUseItem().getItem() == Items.SHIELD && var1 != -1) {
         if (var1 < 9) {
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
            mc.gameMode.attack(mc.player, this.entity);
            mc.player.swing(InteractionHand.MAIN_HAND);
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(mc.player.getInventory().selected));
         } else {
            mc.gameMode
               .handleContainerInput(
                  mc.player.inventoryMenu.containerId, var1, mc.player.getInventory().selected, ContainerInput.SWAP, mc.player
               );
            mc.gameMode.attack(mc.player, this.entity);
            mc.player.swing(InteractionHand.MAIN_HAND);
            mc.gameMode
               .handleContainerInput(
                  mc.player.inventoryMenu.containerId, var1, mc.player.getInventory().selected, ContainerInput.SWAP, mc.player
               );
         }
      }
   }

   @Generated
   public CheckboxSetting getOsveschenie() {
      return this.osveschenie;
   }

   @Generated
   public int getCount2() {
      return this.count2;
   }

   public void onAttack(AttackEvent var1) {
      if (!this.typeRotatsii.matchesOption(FUNTIMESNAP6)) {
         this.updateAttackDistance();
         if (this.rotation != null
            && this.rotation.getRotationSpeed() == Rotation.RotationSpeed.FAST
            && !this.typeRotatsii.matchesOption(BMW4)
            && !this.typeRotatsii.matchesOption(SNAP5)) {
            this.updateRotation3();
         }
      }
   }

   public void onRotation(RotationEvent var1) {
      if (this.shouldIgnoreWalls() && !this.enabled3) {
         Vector2f var10000 = var1.getOffset();
         var10000.x = var10000.x + TEXT_71;
      }
   }

   private static final class AuraSmoothRotation extends Rotation {
      public final Vector2f offset = new Vector2f();

      public AuraSmoothRotation() {
         super(Vec3.ZERO);
      }

      public void setOffset(float var1, float var2) {
         this.offset.set(var1, var2);
      }

      @Override
      public Vector2f calculateRotation(Vector2f var1, Vector2f var2) {
         return new Vector2f(var2);
      }

      @Override
      public Vector2f getRotationOffset() {
         return new Vector2f(this.offset);
      }
   }
}
