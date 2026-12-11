package dev.dimasik.client.system;

import com.google.common.collect.ArrayListMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.phys.Vec3;

public final class ShopItemParser {
   private static final Pattern pattern = Pattern.compile(ShopItemParser.PRODAVETS_S);
   private static final Pattern pattern2 = Pattern.compile(ShopItemParser.I_0_9A);
   private static final Pattern pattern3 = Pattern.compile(ShopItemParser.IU_PODOZHDITE_S);
   private static final Map<String, String> map = new HashMap<>();
   private static final Map<String, ItemStack> map2 = new HashMap<>();
   private static final Map<String, Item> map3 = new HashMap<>();
   private static final Map<String, ShopItemParser.ParsedShopItem> map4 = new HashMap<>();
   private static final Map<String, ShopItemParser.ShopAttributeValues> map5 = new HashMap<>();
   private static final String TEXT_1 = "$";
   private static final String PRICE = "Цена";
   private static final String TEXT_2 = "[^0-9]";
   private static final String MLN = "млн";
   private static final String M = "m";
   private static final String M2 = "м";
   private static final long TEXT_3 = 1000000L;
   private static final String TYS = "тыс";
   private static final String K = "k";
   private static final String K2 = "к";
   private static final long TEXT_4 = 1000L;
   private static final String TEXT_5 = "[^0-9]";
   private static final double TEXT_6 = 100.0;
   private static final long TEXT_7 = -1L;
   private static final String VY_USPESHNO_KUPILI = "Вы успешно купили ";
   private static final String ZA = " за ";
   private static final long TEXT_8 = -1L;
   private static final String D = "[^\\d]";
   private static final long TEXT_9 = -1L;
   private static final long TEXT_10 = -1L;
   private static final long TEXT_11 = -1L;
   private static final long TEXT_12 = -1L;
   private static final long TEXT_13 = -1L;
   private static final String I = "(?i)§.";
   private static final String I2 = "(?i)&.";
   private static final String TEXT_14 = "\\[[^\\]]*]";
   private static final String TEXT_15 = " ";
   private static final String TEXT_16 = "[★✦✧✪✫✬✭✮✯✰❄☃⚒☠❤❣♕♛♜♞♟]";
   private static final String TEXT_17 = " ";
   private static final String XXX = "xxx";
   private static final String TEXT_18 = " ";
   private static final String S = "\\s+";
   private static final String TEXT_19 = " ";
   private static final String TEXTURES = "textures";
   private static final String TEXTURES2 = "textures";
   private static final String FUNTIMEHEAD = "FunTimeHead";
   private static final double amount = 1.0E-4;
   private static final String MINECRAFT_BLOCK_ANVIL = "minecraft:block.anvil.place";
   private static final float TEXT_20 = 0.5F;
   private static final float TEXT_21 = 0.7F;
   private static final float TEXT_22 = 1.1F;
   private static final float TEXT_23 = 0.5F;
   private static final long TEXT_24 = 20000L;
   private static final String MINECRAFT_ENTITY_WITHER = "minecraft:entity.wither.break_block";
   private static final String MINECRAFT_BLOCK_ANVIL2 = "minecraft:block.anvil.place";
   private static final float TEXT_25 = 0.7F;
   private static final float TEXT_26 = 0.2F;
   private static final long TEXT_27 = 15000L;
   private static final String I3 = "(?i)§.";
   private static final int TEXT_28 = 65306;
   private static final String S_S = "\\s*:\\s*";
   private static final String TEXT_29 = ":";
   private static final String AUKTSION = "аукцион";
   private static final String AUCTION = "auction";
   private static final String SEARCH = "поиск:";
   private static final String SEARCH2 = "search:";
   private static final String P = "п:";
   private static final String TEXT_30 = "漢:";
   private static final String UD83D_UDD0E = "\ud83d\udd0e:";
   private static final String UD83D_UDD0D = "\ud83d\udd0d:";
   private static final String PRODAVETS_S = "Продавец:\\s*(.+)";
   private static final String I_0_9A = "(?i)§[0-9A-FK-OR]";
   private static final String IU_PODOZHDITE_S = "(?iu)подождите\\s+(\\d+)\\s*сек";
   private static final String SFERA_KHAOSA = "Сфера Хаоса";
   private static final String TEXT_31 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODY0MTkwMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2E3YWU3Y2RjZjYxNmU4YjdhNDIyMWE2MjFiMjQzNTc1M2M2MGVkNmEyNThlYTA2MGRhZTMwMDJmZmU5ZTI4IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=";
   private static final String SFERA_TITANA = "Сфера Титана";
   private static final String TEXT_32 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM1NDQ1NTE5MiwKICAicHJvZmlsZUlkIiA6ICJkOTcwYzEzZTM4YWI0NzlhOTY1OGM1ZDQ1MjZkMTM0YiIsCiAgInByb2ZpbGVOYW1lIiA6ICJDcmltcHlMYWNlODUxMjciLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFlOTY5ODQ1OGI3ODQxYzk2YWU0ZjI0ZWM4NGFlMDE3MjQxMDA2NDFjNTY0ZTJhN2IxODVmNDA2ZThlZDIzIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=";
   private static final String SFERA_ARESA = "Сфера Ареса";
   private static final String TEXT_33 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzc3NDI1NSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJqdXNhbXUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE2YWRjNmJhZmNiNTdmZDcwN2RlZTdkZDZhNzM2ZmUxMjY3MTFkNTNhMWZkNmNlNzg5ZGE0MWIzYmUxM2YyYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";
   private static final String SFERA_BESTII = "Сфера Бестии";
   private static final String TEXT_34 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0MzgzNDkzMCwKICAicHJvZmlsZUlkIiA6ICI1MzUzNWIxN2M0ZDY0NWQ0YWUwY2U2ZjM4Zjk0NTFjYSIsCiAgInByb2ZpbGVOYW1lIiA6ICJVYml2aXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQxMWFjMTczODFiOWZjZTliYWIzYzcyYWZkYjdmMTk4NTcwZGFmNDczMmJkODExZDMxYzIyN2Q4MGZhMzliMSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";
   private static final String SFERA_GIDRY = "Сфера Гидры";
   private static final String TEXT_35 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODUzMjE4MywKICAicHJvZmlsZUlkIiA6ICI1OGZmZWI5NTMxNGQ0ODcwYTQwYjVjYjQyZDRlYTU5OCIsCiAgInByb2ZpbGVOYW1lIiA6ICJTa2luREJuZXQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UzYzExOGQ2OTZkOTEwZTU0ZGUwMmNhNGQ4MDc1NDNmOWIxOGMwMDhjOTgzOGQyZmY2OTM3NzYyMmZiMWQzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";
   private static final String SFERA_IKARA = "Сфера Икара";
   private static final String TEXT_36 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODU4MjQ5MSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJSb2RyaVgyMDc1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M2ODAzZTZkNTY2N2EyZDYxMDYyOGJjM2IzMmY4NjNjZGE0OTVjNDY1NjE2ZGU2NTVjYjMyOTkzM2I2MWFmNzciLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==";
   private static final String SFERA_ERIDA = "Сфера Эрида";
   private static final String TEXT_37 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJ0aGVEZXZKYWRlIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZlNGUyZjEwNDdmM2VjNmU5ZTQ1OTE4NDczOWUzM2I3YzFmYzYzYWQ4MjAyYmRhYjlmMDI0NTA4YWRkMjNlNWIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==";
   private static final String SFERA_SATIRA = "Сфера Сатира";
   private static final String TEXT_38 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODYwODUyOCwKICAicHJvZmlsZUlkIiA6ICJkMTQ4NjFiM2UwZmM0Njk5OTFlMTcyNTllMzdiZjZhZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJyYXhpdG9jbCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83NzFhOWE0OThiNGZhNWVjNDkzNjJmOWJjODhlZGE0ZjUyYjA0ZGU0OWQ3NWFhM2NhMzMyYTFmZWExYWEwZTU3IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=";
   private static final String DEZORIENTATSIYA = "Дезориентация";
   private static final String YAVNAYA_PYL = "Явная Пыль";
   private static final String BOZHYA_AURA = "Божья Аура";
   private static final String TRAPKA = "Трапка";
   private static final String PLAST = "Пласт";
   private static final String SNEZHOK_ZAMOROZKA = "Снежок Заморозка";
   private static final String SNOTVORNOE = "Снотворное";
   private static final String SVYATAYA_WATER = "Святая Вода";
   private static final String KHLOPUSHKA = "Хлопушка";
   private static final String ZELE_ASSASINA = "Зелье Ассасина";
   private static final String ZELE_GNEVA = "Зелье Гнева";
   private static final String ZELE_PALLADINA = "Зелье Палладина";
   private static final String ZELE_RADIATSII = "Зелье Радиации";
   private static final String TALISMAN_DEMONA = "Талисман Демона";
   private static final String TALISMAN_KARATELYA = "Талисман Карателя";
   private static final String TALISMAN_KRUSHITELYA = "Талисман Крушителя";
   private static final String TALISMAN_MRAKA = "Талисман Мрака";
   private static final String TALISMAN_RAZDORA = "Талисман Раздора";
   private static final String TALISMAN_SARA = "Талисман Сара";
   private static final String TALISMAN_SARY = "Талисман Сары";
   private static final String TALISMAN_TIRANA = "Талисман Тирана";
   private static final String TALISMAN_YAROSTI = "Талисман Ярости";
   private static final String BOZHE_KASANIE = "Божье Касание";
   private static final String BLOCK_DAMAGER = "Блок дамагер";
   private static final String MEGA_BULDOZER = "Мега Бульдозер";
   private static final String OGNENNYY_SMERCH = "Огненный Смерч";
   private static final String PROKLYATAYA_DUSHA = "Проклятая Душа";
   private static final String OTMYCHKA_K_SFERAM = "Отмычка к Сферам";
   private static final String NERUSHIMYE_ELITRY = "Нерушимые Элитры";
   private static final String MAYAK = "Маяк";
   private static final String SEREBRO = "Серебро";
   private static final String DRAKONIY_SKIN = "Драконий Скин";
   private static final String SHLEM_KRUSHITELYA = "Шлем Крушителя";
   private static final String NAGRUDNIK_KRUSHITELYA = "Нагрудник Крушителя";
   private static final String PONOZHI_KRUSHITELYA = "Поножи Крушителя";
   private static final String BOTINKI_KRUSHITELYA = "Ботинки Крушителя";
   private static final String MECH_KRUSHITELYA = "Меч Крушителя";
   private static final String KIRKA_KRUSHITELYA = "Кирка Крушителя";
   private static final String BULAVA_KRUSHITELYA = "Булава Крушителя";
   private static final String TREZUBETS_KRUSHITELYA = "Трезубец Крушителя";
   private static final String LUK_KRUSHITELYA = "Лук Крушителя";
   private static final String ARBALET_KRUSHITELYA = "Арбалет Крушителя";
   private static final String UDOCHKA_KRUSHITELYA = "Удочка Крушителя";
   private static final String ELITRY_KRUSHITELYA = "Элитры Крушителя";
   private static final String EXPERIENCE_15 = "Опыт 15";
   private static final String EXPERIENCE_30 = "Опыт 30";
   private static final String EXPERIENCE_45 = "Опыт 45";
   private static final String EXPERIENCE_50 = "Опыт 50";
   private static final String SHLEM_KRUSHITELYA2 = "Шлем Крушителя";
   private static final String NAGRUDNIK_KRUSHITELYA2 = "Нагрудник Крушителя";
   private static final String PONOZHI_KRUSHITELYA2 = "Поножи Крушителя";
   private static final String BOTINKI_KRUSHITELYA2 = "Ботинки Крушителя";
   private static final String MECH_KRUSHITELYA2 = "Меч Крушителя";
   private static final String KIRKA_KRUSHITELYA2 = "Кирка Крушителя";
   private static final String BULAVA_KRUSHITELYA2 = "Булава Крушителя";
   private static final String TREZUBETS_KRUSHITELYA2 = "Трезубец Крушителя";
   private static final String ARBALET_KRUSHITELYA2 = "Арбалет Крушителя";
   private static final String LUK_KRUSHITELYA2 = "Лук Крушителя";
   private static final String ELITRY_KRUSHITELYA2 = "Элитры Крушителя";
   private static final String UDOCHKA_KRUSHITELYA2 = "Удочка Крушителя";
   private static final String SFERA_KHAOSA2 = "Сфера Хаоса";
   private static final double TEXT_39 = 2.5;
   private static final double TEXT_40 = 0.07;
   private static final double TEXT_41 = 0.13;
   private static final double TEXT_42 = 1.5;
   private static final double TEXT_43 = -4.0;
   private static final double TEXT_44 = 0.09;
   private static final String SFERA_TITANA2 = "Сфера Титана";
   private static final double TEXT_45 = 2.5;
   private static final double TEXT_46 = 2.5;
   private static final double TEXT_47 = -0.15;
   private static final String SFERA_ARESA2 = "Сфера Ареса";
   private static final double TEXT_48 = 6.0;
   private static final double TEXT_49 = -2.0;
   private static final double TEXT_50 = -2.0;
   private static final String SFERA_BESTII2 = "Сфера Бестии";
   private static final double TEXT_51 = 4.0;
   private static final double TEXT_52 = 0.1;
   private static final double TEXT_53 = 0.1;
   private static final String SFERA_GIDRY2 = "Сфера Гидры";
   private static final double TEXT_54 = 2.0;
   private static final double TEXT_55 = 4.0;
   private static final double TEXT_56 = 0.5;
   private static final double TEXT_57 = 0.5;
   private static final String SFERA_IKARA2 = "Сфера Икара";
   private static final double TEXT_58 = 2.0;
   private static final double TEXT_59 = 2.0;
   private static final String SFERA_ERIDA2 = "Сфера Эрида";
   private static final double TEXT_60 = 2.0;
   private static final String SFERA_SATIRA2 = "Сфера Сатира";
   private static final double TEXT_61 = 2.0;
   private static final double TEXT_62 = -0.1;
   private static final double TEXT_63 = 0.15;
   private static final String TALISMAN_DEMONA2 = "Талисман Демона";
   private static final double TEXT_64 = 2.5;
   private static final double TEXT_65 = 0.1;
   private static final String TALISMAN_KARATELYA2 = "Талисман Карателя";
   private static final double TEXT_66 = 7.0;
   private static final double TEXT_67 = -4.0;
   private static final double TEXT_68 = 0.1;
   private static final String TALISMAN_MRAKA2 = "Талисман Мрака";
   private static final double TEXT_69 = 1.5;
   private static final double TEXT_70 = 1.5;
   private static final String TALISMAN_YAROSTI2 = "Талисман Ярости";
   private static final double TEXT_71 = 5.0;
   private static final double TEXT_72 = -4.0;
   private static final String TALISMAN_TIRANA2 = "Талисман Тирана";
   private static final double TEXT_73 = 2.0;
   private static final double TEXT_74 = 2.0;
   private static final double TEXT_75 = -4.0;
   private static final String TALISMAN_KRUSHITELYA2 = "Талисман Крушителя";
   private static final double TEXT_76 = 4.0;
   private static final double TEXT_77 = 3.0;
   private static final double TEXT_78 = 2.0;
   private static final double TEXT_79 = 2.0;
   private static final String TALISMAN_RAZDORA2 = "Талисман Раздора";
   private static final double TEXT_80 = 4.0;
   private static final double TEXT_81 = 2.0;
   private static final double TEXT_82 = 0.1;
   private static final double TEXT_83 = 0.1;
   private static final double TEXT_84 = -3.0;
   private static final String TALISMAN_SARA2 = "Талисман Сара";
   private static final double TEXT_85 = 2.0;
   private static final String TALISMAN_SARY2 = "Талисман Сары";
   private static final double TEXT_86 = 2.0;

   public static long applyDiscount(long var0, int var2) {
      double var3 = var2 / TEXT_6;
      long var5 = (long)(var0 * var3);
      return Math.max(1L, var0 - var5);
   }

   public static boolean matchesFilter(String var0, ItemStack var1) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      }

      if (map4.containsKey(var0)) {
         return matches(var0, var1);
      }

      ShopItemParser.ShopAttributeValues var2 = map5.get(var0);
      return var2 != null ? matchesAttributes(var2, var1) : hasLore(var1);
   }

   private static boolean hasLore(ItemStack var0) {
      return var0.get(DataComponents.LORE) != null || var0.get(DataComponents.CUSTOM_DATA) != null;
   }

   private ShopItemParser() {
   }

   static {
      map.put(SFERA_KHAOSA, TEXT_31);
      map.put(SFERA_TITANA, TEXT_32);
      map.put(SFERA_ARESA, TEXT_33);
      map.put(SFERA_BESTII, TEXT_34);
      map.put(SFERA_GIDRY, TEXT_35);
      map.put(SFERA_IKARA, TEXT_36);
      map.put(SFERA_ERIDA, TEXT_37);
      map.put(SFERA_SATIRA, TEXT_38);
      map3.put(DEZORIENTATSIYA, Items.ENDER_EYE);
      map3.put(YAVNAYA_PYL, Items.SUGAR);
      map3.put(BOZHYA_AURA, Items.PHANTOM_MEMBRANE);
      map3.put(TRAPKA, Items.NETHERITE_SCRAP);
      map3.put(PLAST, Items.DRIED_KELP);
      map3.put(SNEZHOK_ZAMOROZKA, Items.SNOWBALL);
      map3.put(SNOTVORNOE, Items.SPLASH_POTION);
      map3.put(SVYATAYA_WATER, Items.SPLASH_POTION);
      map3.put(KHLOPUSHKA, Items.SPLASH_POTION);
      map3.put(ZELE_ASSASINA, Items.SPLASH_POTION);
      map3.put(ZELE_GNEVA, Items.SPLASH_POTION);
      map3.put(ZELE_PALLADINA, Items.SPLASH_POTION);
      map3.put(ZELE_RADIATSII, Items.SPLASH_POTION);
      map3.put(TALISMAN_DEMONA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_KARATELYA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_KRUSHITELYA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_MRAKA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_RAZDORA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_SARA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_SARY, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_TIRANA, Items.TOTEM_OF_UNDYING);
      map3.put(TALISMAN_YAROSTI, Items.TOTEM_OF_UNDYING);
      map3.put(BOZHE_KASANIE, Items.GOLDEN_PICKAXE);
      map3.put(BLOCK_DAMAGER, Items.JIGSAW);
      map3.put(MEGA_BULDOZER, Items.NETHERITE_PICKAXE);
      map3.put(OGNENNYY_SMERCH, Items.FIRE_CHARGE);
      map3.put(PROKLYATAYA_DUSHA, Items.SOUL_LANTERN);
      map3.put(OTMYCHKA_K_SFERAM, Items.TRIPWIRE_HOOK);
      map3.put(NERUSHIMYE_ELITRY, Items.ELYTRA);
      map3.put(MAYAK, Items.BEACON);
      map3.put(SEREBRO, Items.IRON_NUGGET);
      map3.put(DRAKONIY_SKIN, Items.PAPER);
      map3.put(SHLEM_KRUSHITELYA, Items.NETHERITE_HELMET);
      map3.put(NAGRUDNIK_KRUSHITELYA, Items.NETHERITE_CHESTPLATE);
      map3.put(PONOZHI_KRUSHITELYA, Items.NETHERITE_LEGGINGS);
      map3.put(BOTINKI_KRUSHITELYA, Items.NETHERITE_BOOTS);
      map3.put(MECH_KRUSHITELYA, Items.NETHERITE_SWORD);
      map3.put(KIRKA_KRUSHITELYA, Items.NETHERITE_PICKAXE);
      map3.put(BULAVA_KRUSHITELYA, Items.MACE);
      map3.put(TREZUBETS_KRUSHITELYA, Items.TRIDENT);
      map3.put(LUK_KRUSHITELYA, Items.BOW);
      map3.put(ARBALET_KRUSHITELYA, Items.CROSSBOW);
      map3.put(UDOCHKA_KRUSHITELYA, Items.FISHING_ROD);
      map3.put(ELITRY_KRUSHITELYA, Items.ELYTRA);
      map3.put(EXPERIENCE_15, Items.EXPERIENCE_BOTTLE);
      map3.put(EXPERIENCE_30, Items.EXPERIENCE_BOTTLE);
      map3.put(EXPERIENCE_45, Items.EXPERIENCE_BOTTLE);
      map3.put(EXPERIENCE_50, Items.EXPERIENCE_BOTTLE);
      addEnchantments(
         SHLEM_KRUSHITELYA2,
         Items.NETHERITE_HELMET,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.AQUA_AFFINITY,
         1,
         Enchantments.RESPIRATION,
         3,
         Enchantments.PROTECTION,
         5
      );
      addEnchantments(
         NAGRUDNIK_KRUSHITELYA2,
         Items.NETHERITE_CHESTPLATE,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      addEnchantments(
         PONOZHI_KRUSHITELYA2,
         Items.NETHERITE_LEGGINGS,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      addEnchantments(
         BOTINKI_KRUSHITELYA2,
         Items.NETHERITE_BOOTS,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.DEPTH_STRIDER,
         3,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.FEATHER_FALLING,
         4,
         Enchantments.SOUL_SPEED,
         3,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      addEnchantments(
         MECH_KRUSHITELYA2,
         Items.NETHERITE_SWORD,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.SMITE,
         7,
         Enchantments.SWEEPING_EDGE,
         3,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.BANE_OF_ARTHROPODS,
         7,
         Enchantments.SHARPNESS,
         7,
         Enchantments.LOOTING,
         5
      );
      addEnchantments(KIRKA_KRUSHITELYA2, Items.NETHERITE_PICKAXE, Enchantments.UNBREAKING, 5, Enchantments.MENDING, 1, Enchantments.EFFICIENCY, 10, Enchantments.FORTUNE, 5);
      addEnchantments(
         BULAVA_KRUSHITELYA2,
         Items.MACE,
         Enchantments.SHARPNESS,
         7,
         Enchantments.SMITE,
         7,
         Enchantments.BANE_OF_ARTHROPODS,
         7,
         Enchantments.DENSITY,
         5,
         Enchantments.BREACH,
         3,
         Enchantments.SWEEPING_EDGE,
         3,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.LOOTING,
         5,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1
      );
      addEnchantments(
         TREZUBETS_KRUSHITELYA2,
         Items.TRIDENT,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.CHANNELING,
         1,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.IMPALING,
         5,
         Enchantments.SHARPNESS,
         7,
         Enchantments.LOYALTY,
         3
      );
      addEnchantments(
         ARBALET_KRUSHITELYA2,
         Items.CROSSBOW,
         Enchantments.QUICK_CHARGE,
         3,
         Enchantments.MENDING,
         1,
         Enchantments.PIERCING,
         5,
         Enchantments.UNBREAKING,
         3,
         Enchantments.MULTISHOT,
         1
      );
      addItem(LUK_KRUSHITELYA2, Items.BOW);
      addItem(ELITRY_KRUSHITELYA2, Items.ELYTRA);
      addItem(UDOCHKA_KRUSHITELYA2, Items.FISHING_ROD);
      parsePotionEntry(
         SFERA_KHAOSA2,
         Items.PLAYER_HEAD,
         Attributes.ATTACK_DAMAGE,
         TEXT_39,
         Attributes.MOVEMENT_SPEED,
         TEXT_40,
         Attributes.ATTACK_SPEED,
         TEXT_41,
         Attributes.ARMOR,
         TEXT_42,
         Attributes.MAX_HEALTH,
         TEXT_43,
         Attributes.GRAVITY,
         TEXT_44
      );
      parsePotionEntry(SFERA_TITANA2, Items.PLAYER_HEAD, Attributes.ARMOR, TEXT_45, Attributes.ARMOR_TOUGHNESS, TEXT_46, Attributes.MOVEMENT_SPEED, TEXT_47);
      parsePotionEntry(SFERA_ARESA2, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, TEXT_48, Attributes.ARMOR, TEXT_49, Attributes.MAX_HEALTH, TEXT_50);
      parsePotionEntry(
         SFERA_BESTII2,
         Items.PLAYER_HEAD,
         Attributes.ARMOR,
         1.0,
         Attributes.MAX_HEALTH,
         TEXT_51,
         Attributes.MOVEMENT_SPEED,
         TEXT_52,
         Attributes.ATTACK_SPEED,
         TEXT_53
      );
      parsePotionEntry(
         SFERA_GIDRY2,
         Items.PLAYER_HEAD,
         Attributes.ARMOR,
         TEXT_54,
         Attributes.MAX_HEALTH,
         TEXT_55,
         Attributes.SUBMERGED_MINING_SPEED,
         TEXT_56,
         Attributes.OXYGEN_BONUS,
         TEXT_57
      );
      parsePotionEntry(SFERA_IKARA2, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, TEXT_58, Attributes.MAX_HEALTH, TEXT_59);
      parsePotionEntry(SFERA_ERIDA2, Items.PLAYER_HEAD, Attributes.LUCK, 1.0, Attributes.MAX_HEALTH, TEXT_60, Attributes.BLOCK_INTERACTION_RANGE, 1.0);
      parsePotionEntry(SFERA_SATIRA2, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, TEXT_61, Attributes.JUMP_STRENGTH, TEXT_62, Attributes.ATTACK_SPEED, TEXT_63);
      parsePotionEntry(TALISMAN_DEMONA2, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, TEXT_64, Attributes.ATTACK_SPEED, TEXT_65);
      parsePotionEntry(TALISMAN_KARATELYA2, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, TEXT_66, Attributes.MAX_HEALTH, TEXT_67, Attributes.MOVEMENT_SPEED, TEXT_68);
      parsePotionEntry(TALISMAN_MRAKA2, Items.TOTEM_OF_UNDYING, Attributes.ARMOR, TEXT_69, Attributes.MAX_HEALTH, TEXT_70);
      parsePotionEntry(TALISMAN_YAROSTI2, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, TEXT_71, Attributes.MAX_HEALTH, TEXT_72);
      parsePotionEntry(TALISMAN_TIRANA2, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, TEXT_73, Attributes.ARMOR, TEXT_74, Attributes.MAX_HEALTH, TEXT_75);
      parsePotionEntry(
         TALISMAN_KRUSHITELYA2,
         Items.TOTEM_OF_UNDYING,
         Attributes.MAX_HEALTH,
         TEXT_76,
         Attributes.ATTACK_DAMAGE,
         TEXT_77,
         Attributes.ARMOR_TOUGHNESS,
         TEXT_78,
         Attributes.ARMOR,
         TEXT_79
      );
      parsePotionEntry(
         TALISMAN_RAZDORA2,
         Items.TOTEM_OF_UNDYING,
         Attributes.ATTACK_DAMAGE,
         TEXT_80,
         Attributes.MAX_HEALTH,
         TEXT_81,
         Attributes.MOVEMENT_SPEED,
         TEXT_82,
         Attributes.ATTACK_SPEED,
         TEXT_83,
         Attributes.ARMOR,
         TEXT_84
      );
      parsePotionEntry(TALISMAN_SARA2, Items.TOTEM_OF_UNDYING, Attributes.MAX_HEALTH, TEXT_85);
      parsePotionEntry(TALISMAN_SARY2, Items.TOTEM_OF_UNDYING, Attributes.MAX_HEALTH, TEXT_86);
   }

   public static String getEntry(String var0) {
      return map.get(var0);
   }

   public static long parsePriceFromText(String var0) {
      if (var0 == null) {
         return TEXT_11;
      }

      Matcher var1 = pattern3.matcher(pattern2.matcher(var0).replaceAll(""));
      if (!var1.find()) {
         return TEXT_12;
      }

      try {
         return Long.parseLong(var1.group(1));
      } catch (NumberFormatException var3) {
         return TEXT_13;
      }
   }

   public static boolean isAuctionLine(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.replaceAll(I3, "").replace(' ', ' ').replace((char)TEXT_28, ':').replaceAll(S_S, TEXT_29).trim().toLowerCase(Locale.ROOT);
      return var1.contains(AUKTSION)
         || var1.contains(AUCTION)
         || var1.contains(SEARCH)
         || var1.contains(SEARCH2)
         || var1.contains(P)
         || var1.contains(TEXT_30)
         || var1.contains(UD83D_UDD0E)
         || var1.contains(UD83D_UDD0D);
   }

   private static void parsePotionEntry(String var0, Item var1, Object... var2) {
      Holder[] var3 = new Holder[var2.length / 2];
      double[] var4 = new double[var2.length / 2];

      for (int var5 = 0; var5 < var2.length; var5 += 2) {
         var3[var5 / 2] = (Holder)var2[var5];
         var4[var5 / 2] = ((Number)var2[var5 + 1]).doubleValue();
      }

      map5.put(var0, new ShopItemParser.ShopAttributeValues(var1, var3, var4));
   }

   private static int getEnchantLevel(ItemStack var0, ResourceKey<Enchantment> var1) {
      ItemEnchantments var2 = (ItemEnchantments)var0.get(DataComponents.ENCHANTMENTS);
      if (var2 == null) {
         return 0;
      }

      for (Entry var4 : var2.entrySet()) {
         if (((Holder)var4.getKey()).is(var1)) {
            return var4.getIntValue();
         }
      }

      return 0;
   }

   private static void addEnchantments(String var0, Item var1, Object... var2) {
      ResourceKey[] var3 = new ResourceKey[var2.length / 2];
      int[] var4 = new int[var2.length / 2];

      for (int var5 = 0; var5 < var2.length; var5 += 2) {
         var3[var5 / 2] = (ResourceKey)var2[var5];
         var4[var5 / 2] = (Integer)var2[var5 + 1];
      }

      map4.put(var0, new ShopItemParser.ParsedShopItem(var1, var3, var4, false));
   }

   public static long parsePrice(String var0) {
      if (var0 == null) {
         return TEXT_7;
      }

      String var1 = VY_USPESHNO_KUPILI;
      String var2 = ZA;
      int var3 = var0.indexOf(var1);
      int var4 = var0.indexOf(var2);
      if (var3 != -1 && var4 != -1) {
         String var5 = var0.substring(var4 + var2.length()).replaceAll(D, "").trim();
         if (var5.isEmpty()) {
            return TEXT_9;
         }

         try {
            return Long.parseLong(var5);
         } catch (NumberFormatException var7) {
            return TEXT_10;
         }
      } else {
         return TEXT_8;
      }
   }

   private static void addItem(String var0, Item var1) {
      map4.put(var0, new ShopItemParser.ParsedShopItem(var1, new ResourceKey[0], new int[0], true));
   }

   public static long parsePrice2(String var0) {
      if (var0 == null) {
         return 0L;
      }

      String var1 = var0.replace(' ', ' ').toLowerCase(Locale.ROOT).trim();
      long var2 = 1L;
      if (var1.contains(MLN) || var1.endsWith(M) || var1.endsWith(M2)) {
         var2 = TEXT_3;
      } else if (var1.contains(TYS) || var1.endsWith(K) || var1.endsWith(K2)) {
         var2 = TEXT_4;
      }

      String var4 = var1.replaceAll(TEXT_5, "");
      if (var4.isEmpty()) {
         return 0L;
      }

      try {
         return Math.multiplyExact(Long.parseLong(var4), var2);
      } catch (ArithmeticException | NumberFormatException var6) {
         return 0L;
      }
   }

   public static long parsePrice(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         ItemLore var1 = (ItemLore)var0.getComponents().get(DataComponents.LORE);
         if (var1 == null) {
            return 0L;
         }

         for (Component var3 : var1.lines()) {
            String var4 = var3.getString();
            if (var4.contains(TEXT_1) || var4.contains(PRICE)) {
               String var5 = var4.replaceAll(TEXT_2, "");
               if (!var5.isEmpty()) {
                  try {
                     return Long.parseLong(var5);
                  } catch (NumberFormatException var7) {
                     return 0L;
                  }
               }
            }
         }

         return 0L;
      } else {
         return 0L;
      }
   }

   public static boolean matches(String var0, ItemStack var1) {
      ShopItemParser.ParsedShopItem var2 = map4.get(var0);
      if (var2 == null) {
         return true;
      }

      if (var1 != null && !var1.isEmpty() && var1.is(var2.item())) {
         if (var2.needGlint() && !var1.isEnchanted()) {
            return false;
         }

         for (int var3 = 0; var3 < var2.enchants().length; var3++) {
            if (getEnchantLevel(var1, var2.enchants()[var3]) < var2.levels()[var3]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean matchesAttributes(ShopItemParser.ShopAttributeValues var0, ItemStack var1) {
      if (!var1.is(var0.item())) {
         return false;
      }

      ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.get(DataComponents.ATTRIBUTE_MODIFIERS);
      if (var2 == null) {
         return var0.attributes().length == 0;
      }

      HashMap var3 = new HashMap();
      int var4 = 0;

      for (net.minecraft.world.item.component.ItemAttributeModifiers.Entry var6 : var2.modifiers()) {
         var4++;
         var3.put(var6.attribute(), var6.modifier().amount());
      }

      if (var4 == var0.attributes().length && var3.size() == var0.attributes().length) {
         for (int var7 = 0; var7 < var0.attributes().length; var7++) {
            Double var8 = (Double)var3.get(var0.attributes()[var7]);
            if (var8 == null || Math.abs(var8 - var0.values()[var7]) > amount) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static ItemStack getItem(String var0) {
      if (var0 == null) {
         return null;
      } else if (map2.containsKey(var0)) {
         return map2.get(var0);
      } else {
         String var1 = map.get(var0);
         if (var1 == null) {
            map2.put(var0, null);
            return null;
         } else {
            ItemStack var2 = new ItemStack(Items.PLAYER_HEAD);
            ArrayListMultimap var3 = ArrayListMultimap.create();
            var3.put(TEXTURES, new Property(TEXTURES2, var1));
            GameProfile var4 = new GameProfile(UUID.randomUUID(), FUNTIMEHEAD, new PropertyMap(var3));
            var2.set(DataComponents.PROFILE, ResolvableProfile.createResolved(var4));
            map2.put(var0, var2);
            return var2;
         }
      }
   }

   public static String cleanText(String var0) {
      return var0 == null
         ? ""
         : var0.replaceAll(I, "")
            .replaceAll(I2, "")
            .replaceAll(TEXT_14, TEXT_15)
            .replaceAll(TEXT_16, TEXT_17)
            .replace(XXX, TEXT_18)
            .replaceAll(S, TEXT_19)
            .trim();
   }

   public static List<ShopItemParser.ShopItemSpawn> parse(ClientboundSoundPacket var0) {
      ArrayList var1 = new ArrayList(2);
      if (var0 == null) {
         return var1;
      }

      String var2 = getSoundId(var0);
      float var3 = var0.getVolume();
      float var4 = var0.getPitch();
      Vec3 var5 = Vec3.atCenterOf(BlockPos.containing(var0.getX(), var0.getY(), var0.getZ()).above());
      if (var2.contains(MINECRAFT_BLOCK_ANVIL) && (var3 == TEXT_20 || var3 == TEXT_21) && (var4 == TEXT_22 || var4 == TEXT_23)) {
         var1.add(new ShopItemParser.ShopItemSpawn(Items.DRIED_KELP, var5, TEXT_24));
      }

      if ((var2.contains(MINECRAFT_ENTITY_WITHER) || var2.contains(MINECRAFT_BLOCK_ANVIL2)) && var3 == TEXT_25 || var3 == TEXT_26 && var4 == 1.0F) {
         var1.add(new ShopItemParser.ShopItemSpawn(Items.NETHERITE_SCRAP, var5, TEXT_27));
      }

      return var1;
   }

   public static ItemStack parseItem(String var0) {
      ItemStack var1 = getItem(var0);
      if (var1 != null) {
         return var1.copy();
      }

      Item var2 = map3.get(var0);
      return var2 == null ? null : new ItemStack(var2);
   }

   private static String getSoundId(ClientboundSoundPacket var0) {
      Identifier var1 = ((SoundEvent)var0.getSound().value()).location();
      return var1 == null ? "" : var1.toString();
   }

   public static String parseItemName(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         ItemLore var1 = (ItemLore)var0.getComponents().get(DataComponents.LORE);
         if (var1 == null) {
            return null;
         }

         for (Component var3 : var1.lines()) {
            String var4 = pattern2.matcher(var3.getString()).replaceAll("");
            Matcher var5 = pattern.matcher(var4);
            if (var5.find()) {
               return var5.group(1).trim();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public record ShopItemSpawn(Item item, Vec3 position, long durationMs) {
   }

   private record ShopAttributeValues(Item item, Holder<Attribute>[] attributes, double[] values) {
   }

   private record ParsedShopItem(Item item, ResourceKey<Enchantment>[] enchants, int[] levels, boolean needGlint) {
   }
}
