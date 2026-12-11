package dev.dimasik.client.system;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class CustomItemCatalog implements MinecraftAccess {
   public static final List<CustomItemCatalog.CatalogItemDefinition> catalogItemDefinitionList = List.of(
      createPotionItem(
         CustomItemCatalog.KHLOPUSHKA,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.SLOWNESS, 10, 200),
         createPotionEffect(MobEffects.SPEED, 5, 300),
         createPotionEffect(MobEffects.BLINDNESS, 10, 100),
         createPotionEffect(MobEffects.GLOWING, 1, 3600)
      ),
      createPotionItem(
         CustomItemCatalog.SVYATAYA_WATER,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.REGENERATION, 2, 900),
         createPotionEffect(MobEffects.INVISIBILITY, 2, 12000),
         createPotionEffect(MobEffects.INSTANT_HEALTH, 2, 0)
      ),
      createPotionItem(CustomItemCatalog.ZELE_GNEVA, Items.SPLASH_POTION, createPotionEffect(MobEffects.STRENGTH, 5, 600), createPotionEffect(MobEffects.SLOWNESS, 4, 600)),
      createPotionItem(
         CustomItemCatalog.ZELE_PALLADINA,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.RESISTANCE, 1, 12000),
         createPotionEffect(MobEffects.FIRE_RESISTANCE, 1, 12000),
         createPotionEffect(MobEffects.HEALTH_BOOST, 3, 1200),
         createPotionEffect(MobEffects.INVISIBILITY, 1, 18000)
      ),
      createPotionItem(
         CustomItemCatalog.ZELE_ASSASINA,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.STRENGTH, 4, 1200),
         createPotionEffect(MobEffects.SPEED, 3, 6000),
         createPotionEffect(MobEffects.HASTE, 1, 1200),
         createPotionEffect(MobEffects.INSTANT_DAMAGE, 2, 0)
      ),
      createPotionItem(
         CustomItemCatalog.ZELE_RADIATSII,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.POISON, 2, 300),
         createPotionEffect(MobEffects.WITHER, 2, 300),
         createPotionEffect(MobEffects.SLOWNESS, 3, 300),
         createPotionEffect(MobEffects.HUNGER, 5, 300),
         createPotionEffect(MobEffects.GLOWING, 1, 300)
      ),
      createPotionItem(
         CustomItemCatalog.SNOTVORNOE,
         Items.SPLASH_POTION,
         createPotionEffect(MobEffects.WEAKNESS, 2, 1800),
         createPotionEffect(MobEffects.MINING_FATIGUE, 2, 200),
         createPotionEffect(MobEffects.WITHER, 3, 1800),
         createPotionEffect(MobEffects.BLINDNESS, 1, 200)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_KRUSHITELYA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_8, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_9, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR_TOUGHNESS, CustomItemCatalog.TEXT_10, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_11, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_RAZDORA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_12, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_13, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_14, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_15, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_16, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_TIRANA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_17, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_18, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_19, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_YAROSTI,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_20, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_21, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_VIKHRYA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_22, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_23, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_24, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_MRAKA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_25, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_26, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_DEMONA,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_27, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_28, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.TALISMAN_KARATELYA_XXX,
         Items.TOTEM_OF_UNDYING,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_29, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_30, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_31, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_KHAOSA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_32, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_33, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_34, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_35, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_36, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.GRAVITY, CustomItemCatalog.TEXT_37, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_SATIRA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_38, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.JUMP_STRENGTH, CustomItemCatalog.TEXT_39, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_40, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_BESTII,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.ARMOR, 1.0, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_41, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_42, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.ATTACK_SPEED, CustomItemCatalog.TEXT_43, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_ARESA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_44, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_45, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_46, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_GIDRY,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_47, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_48, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.SUBMERGED_MINING_SPEED, CustomItemCatalog.TEXT_49, Operation.ADD_MULTIPLIED_BASE),
         createAttributeModifier(Attributes.OXYGEN_BONUS, CustomItemCatalog.TEXT_50, Operation.ADD_MULTIPLIED_BASE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_IKARA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.ATTACK_DAMAGE, CustomItemCatalog.TEXT_51, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_52, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_ERIDA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.LUCK, 1.0, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MAX_HEALTH, CustomItemCatalog.TEXT_53, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE, 1.0, Operation.ADD_VALUE)
      ),
      createDefinition(
         CustomItemCatalog.SFERA_TITANA,
         Items.PLAYER_HEAD,
         createAttributeModifier(Attributes.ARMOR, CustomItemCatalog.TEXT_54, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.ARMOR_TOUGHNESS, CustomItemCatalog.TEXT_55, Operation.ADD_VALUE),
         createAttributeModifier(Attributes.MOVEMENT_SPEED, CustomItemCatalog.TEXT_56, Operation.ADD_MULTIPLIED_BASE)
      ),
      createCustomItem(CustomItemCatalog.TRAPKA, Items.NETHERITE_SCRAP, createDefaultItem(CustomItemCatalog.KAST_NERUSHIMAYA_KLETKA)),
      createCustomItem(CustomItemCatalog.YAVNAYA_PYL, Items.SUGAR, createDefaultItem(CustomItemCatalog.KAST_SVETOVAYA_VSPYSHKA)),
      createCustomItem(CustomItemCatalog.SNEZHOK_ZAMOROZKA, Items.SNOWBALL, createDefaultItem(CustomItemCatalog.KAST_LEDYANAYA_SFERA)),
      createCustomItem(CustomItemCatalog.BOZHYA_AURA, Items.PHANTOM_MEMBRANE, createDefaultItem(CustomItemCatalog.KAST_BOZHESTVENNAYA_AURA)),
      createCustomItem(CustomItemCatalog.DEZORIENTATSIYA, Items.ENDER_EYE, createDefaultItem(CustomItemCatalog.KAST_ZVUKOVAYA_VOLNA)),
      createCustomItem(CustomItemCatalog.PLAST, Items.DRIED_KELP, createDefaultItem(CustomItemCatalog.KAST_NERUSHIMAYA_WALL)),
      createItemDefinition(
         CustomItemCatalog.XXX_MECH_KRUSHITELYA,
         Items.NETHERITE_SWORD,
         List.of(),
         List.of(createEnchantEntry2(Enchantments.KNOCKBACK, 0)),
         List.of(
            createDefaultItem(CustomItemCatalog.ORIGINALNYY_ITEM),
            createItem(CustomItemCatalog.OPYTNYY, 3),
            createItem(CustomItemCatalog.VAMPIRIZM, 2),
            createItem(CustomItemCatalog.OKISLENIE, 2),
            createItem(CustomItemCatalog.YAD, 3),
            createItem(CustomItemCatalog.DETEKTSIYA, 3)
         ),
         List.of(),
         List.of()
      ),
      createCustomItem(
         CustomItemCatalog.XXX_BULAVA_KRUSHITELYA,
         Items.MACE,
         createDefaultItem(CustomItemCatalog.ORIGINALNYY_ITEM2),
         createItem(CustomItemCatalog.OPYTNYY2, 3),
         createItem(CustomItemCatalog.VAMPIRIZM2, 2),
         createItem(CustomItemCatalog.OKISLENIE2, 2),
         createItem(CustomItemCatalog.YAD2, 3),
         createItem(CustomItemCatalog.DETEKTSIYA2, 3)
      ),
      createCustomItem(
         CustomItemCatalog.XXX_TREZUBETS_KRUSHITELYA,
         Items.TRIDENT,
         createDefaultItem(CustomItemCatalog.ORIGINALNYY_ITEM3),
         createItem(CustomItemCatalog.SKAUT, 3),
         createItem(CustomItemCatalog.STUPOR, 3),
         createItem(CustomItemCatalog.GRAVITY, 2),
         createDefaultItem(CustomItemCatalog.VOZVRASCHENIE),
         createDefaultItem(CustomItemCatalog.PODRYVNIK)
      ),
      createCustomItem(
         CustomItemCatalog.XXX_KIRKA_KRUSHITELYA,
         Items.NETHERITE_PICKAXE,
         createDefaultItem(CustomItemCatalog.ORIGINALNYY_ITEM4),
         createItem(CustomItemCatalog.BULDOZER, 2),
         createItem(CustomItemCatalog.OPYTNYY3, 3),
         createDefaultItem(CustomItemCatalog.MAGNIT),
         createDefaultItem(CustomItemCatalog.AUTO_PLAVKA),
         createDefaultItem(CustomItemCatalog.PAUTINA),
         createDefaultItem(CustomItemCatalog.PINGER)
      ),
      createCustomItem(CustomItemCatalog.XXX_ARBALET_KRUSHITELYA, Items.CROSSBOW, createDefaultItem(CustomItemCatalog.ORIGINALNYY_ITEM5)),
      createItem(
         CustomItemCatalog.XXX_SHLEM_KRUSHITELYA,
         Items.NETHERITE_HELMET,
         createEnchantEntry(Enchantments.PROTECTION, 5),
         createEnchantEntry(Enchantments.FIRE_PROTECTION, 5),
         createEnchantEntry(Enchantments.BLAST_PROTECTION, 5),
         createEnchantEntry(Enchantments.PROJECTILE_PROTECTION, 5),
         createEnchantEntry(Enchantments.UNBREAKING, 5),
         createEnchantEntry(Enchantments.MENDING, 1),
         createEnchantEntry(Enchantments.AQUA_AFFINITY, 1),
         createEnchantEntry(Enchantments.RESPIRATION, 3),
         createEnchantEntry2(Enchantments.THORNS, 0)
      ),
      createItem(
         CustomItemCatalog.XXX_NAGRUDNIK_KRUSHITELYA,
         Items.NETHERITE_CHESTPLATE,
         createEnchantEntry(Enchantments.PROTECTION, 5),
         createEnchantEntry(Enchantments.FIRE_PROTECTION, 5),
         createEnchantEntry(Enchantments.BLAST_PROTECTION, 5),
         createEnchantEntry(Enchantments.PROJECTILE_PROTECTION, 5),
         createEnchantEntry(Enchantments.UNBREAKING, 5),
         createEnchantEntry(Enchantments.MENDING, 1),
         createEnchantEntry2(Enchantments.THORNS, 0)
      ),
      createItem(
         CustomItemCatalog.XXX_PONOZHI_KRUSHITELYA,
         Items.NETHERITE_LEGGINGS,
         createEnchantEntry(Enchantments.PROTECTION, 5),
         createEnchantEntry(Enchantments.FIRE_PROTECTION, 5),
         createEnchantEntry(Enchantments.BLAST_PROTECTION, 5),
         createEnchantEntry(Enchantments.PROJECTILE_PROTECTION, 5),
         createEnchantEntry(Enchantments.UNBREAKING, 5),
         createEnchantEntry(Enchantments.MENDING, 1),
         createEnchantEntry2(Enchantments.THORNS, 0)
      ),
      createItem(
         CustomItemCatalog.XXX_BOTINKI_KRUSHITELYA,
         Items.NETHERITE_BOOTS,
         createEnchantEntry(Enchantments.PROTECTION, 5),
         createEnchantEntry(Enchantments.FIRE_PROTECTION, 5),
         createEnchantEntry(Enchantments.BLAST_PROTECTION, 5),
         createEnchantEntry(Enchantments.PROJECTILE_PROTECTION, 5),
         createEnchantEntry(Enchantments.UNBREAKING, 5),
         createEnchantEntry(Enchantments.MENDING, 1),
         createEnchantEntry(Enchantments.FEATHER_FALLING, 4),
         createEnchantEntry(Enchantments.SOUL_SPEED, 3),
         createEnchantEntry(Enchantments.DEPTH_STRIDER, 3),
         createEnchantEntry2(Enchantments.THORNS, 0)
      ),
      createCustomItem(CustomItemCatalog.OTMYCHKA_K_SFERAM, Items.TRIPWIRE_HOOK, createDefaultItem(CustomItemCatalog.SFERAMI)),
      createCustomItem(CustomItemCatalog.BOZHE_KASANIE, Items.GOLDEN_PICKAXE, createDefaultItem(CustomItemCatalog.MOZHET_DOBYT_SPAVNER)),
      createCustomItem(CustomItemCatalog.MOSCHNYY_HIT, Items.GOLDEN_PICKAXE, createDefaultItem(CustomItemCatalog.MOZHET_RAZRUSHIT_BEDROK)),
      createCustomItem(CustomItemCatalog.NORMAL_MIST, Items.CAMPFIRE, createDefaultItem(CustomItemCatalog.LEVEL_LUTA_NORMAL)),
      createCustomItem(CustomItemCatalog.BOGATYY_MIST, Items.CAMPFIRE, createDefaultItem(CustomItemCatalog.LEVEL_LUTA_BOGATYY)),
      createCustomItem(CustomItemCatalog.LEGENDARNYY_MIST, Items.SOUL_CAMPFIRE, createDefaultItem(CustomItemCatalog.LEVEL_LUTA_LEGENDARNYY)),
      createCustomItem(CustomItemCatalog.NEIZBEZHNYY_SKIN, Items.PAPER, createDefaultItem(CustomItemCatalog.POLUCHAETE_NEIZBEZHNYY_SKIN)),
      createCustomItem(CustomItemCatalog.DRAKONIY_SKIN, Items.PAPER, createDefaultItem(CustomItemCatalog.POLUCHAETE_DRAKONIY_SKIN)),
      createCustomItem(CustomItemCatalog.PROGRUZCHIK_CHANKOV_1X1, Items.STRUCTURE_BLOCK, createDefaultItem(CustomItemCatalog.PROGRUZHAEMOY_OBLASTI_1X1)),
      createCustomItem(CustomItemCatalog.PROGRUZCHIK_CHANKOV_3X3, Items.STRUCTURE_BLOCK, createDefaultItem(CustomItemCatalog.PROGRUZHAEMOY_OBLASTI_3X3)),
      createCustomItem(CustomItemCatalog.PROGRUZCHIK_CHANKOV_5X5, Items.STRUCTURE_BLOCK, createDefaultItem(CustomItemCatalog.PROGRUZHAEMOY_OBLASTI_5X5)),
      createCustomItem(CustomItemCatalog.REGION_25X25, Items.CHAIN_COMMAND_BLOCK, createDefaultItem(CustomItemCatalog.SIZE_25X25_BLOKOV)),
      createCustomItem(CustomItemCatalog.AIRDROP, Items.REDSTONE_TORCH, createDefaultItem(CustomItemCatalog.PRIZYVA_AIRDROPA)),
      createCustomItem(CustomItemCatalog.BLOCK_DAMAGER, Items.JIGSAW, createDefaultItem(CustomItemCatalog.KAST_NANESENIE_URONA)),
      createCustomItem(CustomItemCatalog.MODIFIKATOR_POLETA, Items.FEATHER, createDefaultItem(CustomItemCatalog.DOSTUP_K_FLY)),
      createCustomItem(CustomItemCatalog.MODIFIKATOR_POCHINKI, Items.AMETHYST_SHARD, createDefaultItem(CustomItemCatalog.DOSTUP_K_FIX)),
      createCustomItem(CustomItemCatalog.KLYUCH_OT_KEYSA, Items.TRIAL_KEY, createDefaultItem(CustomItemCatalog.OTKRYVAET_KEYS_PRIVILEGIYAMI)),
      createCustomItem(CustomItemCatalog.KLYUCH_OT_KEYSA2, Items.TRIAL_KEY, createDefaultItem(CustomItemCatalog.OTKRYVAET_KEYS_TOKENAMI)),
      createCustomItem(CustomItemCatalog.VAYT, Items.TNT, createDefaultItem(CustomItemCatalog.TEXT_57), createItem(CustomItemCatalog.SPOSOBEN_VZORVAT_OBSIDIAN)),
      createCustomItem(CustomItemCatalog.BLEK, Items.TNT, createDefaultItem(CustomItemCatalog.SPOSOBEN_VZORVAT_OBSIDIAN2)),
      createPotionItem(
         CustomItemCatalog.KROVAVAYA_STRELA,
         Items.TIPPED_ARROW,
         createPotionEffect(MobEffects.WEAKNESS, 3, 60),
         createPotionEffect(MobEffects.BLINDNESS, 1, 40),
         createPotionEffect(MobEffects.MINING_FATIGUE, 1, 40),
         createPotionEffect(MobEffects.NAUSEA, 1, 100)
      ),
      createPotionItem(CustomItemCatalog.STRELA_OBLEDENENIYA, Items.TIPPED_ARROW, createPotionEffect(MobEffects.SLOWNESS, 10, 100), createPotionEffect(MobEffects.MINING_FATIGUE, 3, 40)),
      createPotionItem(
         CustomItemCatalog.MUCHITELNAYA_STRELA,
         Items.TIPPED_ARROW,
         createPotionEffect(MobEffects.SLOWNESS, 3, 100),
         createPotionEffect(MobEffects.WITHER, 3, 100),
         createPotionEffect(MobEffects.POISON, 3, 100)
      ),
      createItem(CustomItemCatalog.ZOLOTOE_YABLOKO, Items.GOLDEN_APPLE),
      createItem(CustomItemCatalog.CHARKA, Items.ENCHANTED_GOLDEN_APPLE),
      createItem(CustomItemCatalog.SPAVNER, Items.SPAWNER),
      createItem(CustomItemCatalog.IZUMRUDNAYA_RUDA, Items.EMERALD_ORE),
      createItem(CustomItemCatalog.GOLOVA_DRAKONA, Items.DRAGON_HEAD),
      createItem(CustomItemCatalog.YAYTSO_DRAKONA, Items.DRAGON_EGG),
      createItem(CustomItemCatalog.ELITRY, Items.ELYTRA),
      createItem(CustomItemCatalog.MAYAK, Items.BEACON),
      createItem(CustomItemCatalog.YAYTSO_PRIZYVA_KRESTYANINA, Items.VILLAGER_SPAWN_EGG),
      createItem(CustomItemCatalog.YAYTSO_PRIZYVA_ENDERMENA, Items.ENDERMAN_SPAWN_EGG),
      createItem(CustomItemCatalog.OTDELKA_NEZERITOVAYA, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
      createItem(CustomItemCatalog.ALMAZ, Items.DIAMOND),
      createItem(CustomItemCatalog.STAR_NEZERA, Items.NETHER_STAR),
      createItem(CustomItemCatalog.DREVNIE_OBLOMKI, Items.ANCIENT_DEBRIS),
      createItem(CustomItemCatalog.NEZERITOVYY_SLITOK, Items.NETHERITE_INGOT)
   );
   private static final String TEXT_1 = "§.";
   private static final String S = "\\s+";
   private static final String D_X_D = "\\[\\d+x\\d+]";
   private static final String TEXT_2 = "⚡";
   private static final String XXX = "xxx";
   private static final String TEXT_3 = "[";
   private static final String TEXT_4 = "]";
   private static final String TEXT_5 = "★";
   private static final String TEXT_6 = "§.";
   private static final String S2 = "\\s+";
   private static final String I = "i";
   private static final String II = "ii";
   private static final String III = "iii";
   private static final String IV = "iv";
   private static final String V = "v";
   private static final String VI = "vi";
   private static final String VII = "vii";
   private static final String VIII = "viii";
   private static final String IX = "ix";
   private static final String X = "x";
   private static final String TEXT_7 = "[^0-9]";
   private static final String KHLOPUSHKA = "[★] Хлопушка";
   private static final String SVYATAYA_WATER = "[★] Святая вода";
   private static final String ZELE_GNEVA = "[★] Зелье Гнева";
   private static final String ZELE_PALLADINA = "[★] Зелье Палладина";
   private static final String ZELE_ASSASINA = "[★] Зелье Ассасина";
   private static final String ZELE_RADIATSII = "[★] Зелье Радиации";
   private static final String SNOTVORNOE = "[★] Снотворное";
   private static final String TALISMAN_KRUSHITELYA = "[★] Талисман Крушителя";
   private static final double TEXT_8 = 4.0;
   private static final double TEXT_9 = 3.0;
   private static final double TEXT_10 = 2.0;
   private static final double TEXT_11 = 2.0;
   private static final String TALISMAN_RAZDORA = "[★] Талисман Раздора";
   private static final double TEXT_12 = 4.0;
   private static final double TEXT_13 = 2.0;
   private static final double TEXT_14 = 0.10000001817743467;
   private static final double TEXT_15 = 0.10000001817743467;
   private static final double TEXT_16 = -3.0;
   private static final String TALISMAN_TIRANA = "[★] Талисман Тирана";
   private static final double TEXT_17 = 2.0;
   private static final double TEXT_18 = 2.0;
   private static final double TEXT_19 = -4.0;
   private static final String TALISMAN_YAROSTI = "[★] Талисман Ярости";
   private static final double TEXT_20 = 5.0;
   private static final double TEXT_21 = -4.0;
   private static final String TALISMAN_VIKHRYA = "[★] Талисман Вихря";
   private static final double TEXT_22 = 2.0;
   private static final double TEXT_23 = 0.1500000347540806;
   private static final double TEXT_24 = 0.1500000347540806;
   private static final String TALISMAN_MRAKA = "[★] Талисман Мрака";
   private static final double TEXT_25 = 1.5;
   private static final double TEXT_26 = 1.5;
   private static final String TALISMAN_DEMONA = "[★] Талисман Демона";
   private static final double TEXT_27 = 2.5;
   private static final double TEXT_28 = 0.10000001817743467;
   private static final String TALISMAN_KARATELYA_XXX = "[★] Талисман Карателя xxx";
   private static final double TEXT_29 = 7.0;
   private static final double TEXT_30 = -4.0;
   private static final double TEXT_31 = 0.10000001817743467;
   private static final String SFERA_KHAOSA = "[★] Сфера Хаоса";
   private static final double TEXT_32 = -4.0;
   private static final double TEXT_33 = 1.5;
   private static final double TEXT_34 = 2.5;
   private static final double TEXT_35 = 0.07000004566537438;
   private static final double TEXT_36 = 0.13000000024761527;
   private static final double TEXT_37 = 0.09000001839414021;
   private static final String SFERA_SATIRA = "[★] Сфера Сатира";
   private static final double TEXT_38 = 2.0;
   private static final double TEXT_39 = -0.10000000768432185;
   private static final double TEXT_40 = 0.1500000347540806;
   private static final String SFERA_BESTII = "[★] Сфера Бестии";
   private static final double TEXT_41 = 4.0;
   private static final double TEXT_42 = 0.10000001817743467;
   private static final double TEXT_43 = 0.10000001817743467;
   private static final String SFERA_ARESA = "[★] Сфера Ареса";
   private static final double TEXT_44 = 6.0;
   private static final double TEXT_45 = -2.0;
   private static final double TEXT_46 = -2.0;
   private static final String SFERA_GIDRY = "[★] Сфера Гидры";
   private static final double TEXT_47 = 4.0;
   private static final double TEXT_48 = 2.0;
   private static final double TEXT_49 = 0.5;
   private static final double TEXT_50 = 0.5;
   private static final String SFERA_IKARA = "[★] Сфера Икара";
   private static final double TEXT_51 = 2.0;
   private static final double TEXT_52 = 2.0;
   private static final String SFERA_ERIDA = "[★] Сфера Эрида";
   private static final double TEXT_53 = 2.0;
   private static final String SFERA_TITANA = "[★] Сфера Титана";
   private static final double TEXT_54 = 2.5;
   private static final double TEXT_55 = 2.5;
   private static final double TEXT_56 = -0.15000007945819008;
   private static final String TRAPKA = "[★] Трапка";
   private static final String KAST_NERUSHIMAYA_KLETKA = "Каст: Нерушимая клетка";
   private static final String YAVNAYA_PYL = "[★] Явная пыль";
   private static final String KAST_SVETOVAYA_VSPYSHKA = "Каст: Световая вспышка";
   private static final String SNEZHOK_ZAMOROZKA = "[★] Снежок заморозка";
   private static final String KAST_LEDYANAYA_SFERA = "Каст: Ледяная сфера";
   private static final String BOZHYA_AURA = "[★] Божья аура";
   private static final String KAST_BOZHESTVENNAYA_AURA = "Каст: Божественная аура";
   private static final String DEZORIENTATSIYA = "[★] Дезориентация";
   private static final String KAST_ZVUKOVAYA_VOLNA = "Каст: Звуковая волна";
   private static final String PLAST = "[★] Пласт";
   private static final String KAST_NERUSHIMAYA_WALL = "Каст: Нерушимая стена";
   private static final String XXX_MECH_KRUSHITELYA = "xxx Меч Крушителя xxx";
   private static final String ORIGINALNYY_ITEM = "[★] Оригинальный предмет";
   private static final String OPYTNYY = "Опытный";
   private static final String VAMPIRIZM = "Вампиризм";
   private static final String OKISLENIE = "Окисление";
   private static final String YAD = "Яд";
   private static final String DETEKTSIYA = "Детекция";
   private static final String XXX_BULAVA_KRUSHITELYA = "xxx Булава Крушителя xxx";
   private static final String ORIGINALNYY_ITEM2 = "[★] Оригинальный предмет";
   private static final String OPYTNYY2 = "Опытный";
   private static final String VAMPIRIZM2 = "Вампиризм";
   private static final String OKISLENIE2 = "Окисление";
   private static final String YAD2 = "Яд";
   private static final String DETEKTSIYA2 = "Детекция";
   private static final String XXX_TREZUBETS_KRUSHITELYA = "xxx Трезубец Крушителя xxx";
   private static final String ORIGINALNYY_ITEM3 = "[★] Оригинальный предмет";
   private static final String SKAUT = "Скаут";
   private static final String STUPOR = "Ступор";
   private static final String GRAVITY = "Притяжение";
   private static final String VOZVRASCHENIE = "Возвращение";
   private static final String PODRYVNIK = "Подрывник";
   private static final String XXX_KIRKA_KRUSHITELYA = "xxx Кирка Крушителя xxx";
   private static final String ORIGINALNYY_ITEM4 = "[★] Оригинальный предмет";
   private static final String BULDOZER = "Бульдозер";
   private static final String OPYTNYY3 = "Опытный";
   private static final String MAGNIT = "Магнит";
   private static final String AUTO_PLAVKA = "Авто-Плавка";
   private static final String PAUTINA = "Паутина";
   private static final String PINGER = "Пингер";
   private static final String XXX_ARBALET_KRUSHITELYA = "xxx Арбалет Крушителя xxx";
   private static final String ORIGINALNYY_ITEM5 = "[★] Оригинальный предмет";
   private static final String XXX_SHLEM_KRUSHITELYA = "xxx Шлем Крушителя xxx";
   private static final String XXX_NAGRUDNIK_KRUSHITELYA = "xxx Нагрудник Крушителя xxx";
   private static final String XXX_PONOZHI_KRUSHITELYA = "xxx Поножи Крушителя xxx";
   private static final String XXX_BOTINKI_KRUSHITELYA = "xxx Ботинки Крушителя xxx";
   private static final String OTMYCHKA_K_SFERAM = "[★] Отмычка к Сферам";
   private static final String SFERAMI = "С Сферами";
   private static final String BOZHE_KASANIE = "[★] Божье касание";
   private static final String MOZHET_DOBYT_SPAVNER = "Может добыть спавнер";
   private static final String MOSCHNYY_HIT = "[★] Мощный удар";
   private static final String MOZHET_RAZRUSHIT_BEDROK = "Может разрушить бедрок";
   private static final String NORMAL_MIST = "Обычный мист";
   private static final String LEVEL_LUTA_NORMAL = "Уровень лута: Обычный";
   private static final String BOGATYY_MIST = "Богатый мист";
   private static final String LEVEL_LUTA_BOGATYY = "Уровень лута: Богатый";
   private static final String LEGENDARNYY_MIST = "Легендарный мист";
   private static final String LEVEL_LUTA_LEGENDARNYY = "Уровень лута: Легендарный";
   private static final String NEIZBEZHNYY_SKIN = "[★] Неизбежный скин";
   private static final String POLUCHAETE_NEIZBEZHNYY_SKIN = "получаете Неизбежный скин";
   private static final String DRAKONIY_SKIN = "[★] Драконий скин";
   private static final String POLUCHAETE_DRAKONIY_SKIN = "получаете Драконий скин";
   private static final String PROGRUZCHIK_CHANKOV_1X1 = "[★] Прогрузчик чанков [1x1]";
   private static final String PROGRUZHAEMOY_OBLASTI_1X1 = "прогружаемой области (1x1)";
   private static final String PROGRUZCHIK_CHANKOV_3X3 = "[★] Прогрузчик чанков [3x3]";
   private static final String PROGRUZHAEMOY_OBLASTI_3X3 = "прогружаемой области (3x3)";
   private static final String PROGRUZCHIK_CHANKOV_5X5 = "[★] Прогрузчик чанков [5x5]";
   private static final String PROGRUZHAEMOY_OBLASTI_5X5 = "прогружаемой области (5x5)";
   private static final String REGION_25X25 = "[★] Регион 25x25";
   private static final String SIZE_25X25_BLOKOV = "Размер: 25x25 блоков";
   private static final String AIRDROP = "[★] Аирдроп";
   private static final String PRIZYVA_AIRDROPA = "призыва Аирдропа";
   private static final String BLOCK_DAMAGER = "[★] Блок дамагер";
   private static final String KAST_NANESENIE_URONA = "Каст: Нанесение урона";
   private static final String MODIFIKATOR_POLETA = "[⚡] Модификатор полёта";
   private static final String DOSTUP_K_FLY = "Доступ к /fly";
   private static final String MODIFIKATOR_POCHINKI = "[⚡] Модификатор починки";
   private static final String DOSTUP_K_FIX = "Доступ к /fix";
   private static final String KLYUCH_OT_KEYSA = "[★] Ключ от кейса с Привилегиями";
   private static final String OTKRYVAET_KEYS_PRIVILEGIYAMI = "Открывает: Кейс с Привилегиями";
   private static final String KLYUCH_OT_KEYSA2 = "[★] Ключ от кейса с Токенами";
   private static final String OTKRYVAET_KEYS_TOKENAMI = "Открывает: Кейс с Токенами";
   private static final String VAYT = "[★] Вайт";
   private static final String TEXT_57 = "в 10 раз сильнее обычного";
   private static final String SPOSOBEN_VZORVAT_OBSIDIAN = "способен взорвать обсидиан";
   private static final String BLEK = "[★] Блэк";
   private static final String SPOSOBEN_VZORVAT_OBSIDIAN2 = "способен взорвать обсидиан";
   private static final String KROVAVAYA_STRELA = "Кровавая стрела";
   private static final String STRELA_OBLEDENENIYA = "Стрела обледенения";
   private static final String MUCHITELNAYA_STRELA = "Мучительная стрела";
   private static final String ZOLOTOE_YABLOKO = "Золотое яблоко";
   private static final String CHARKA = "Чарка";
   private static final String SPAVNER = "Спавнер";
   private static final String IZUMRUDNAYA_RUDA = "Изумрудная руда";
   private static final String GOLOVA_DRAKONA = "Голова дракона";
   private static final String YAYTSO_DRAKONA = "Яйцо дракона";
   private static final String ELITRY = "Элитры";
   private static final String MAYAK = "Маяк";
   private static final String YAYTSO_PRIZYVA_KRESTYANINA = "Яйцо призыва крестьянина";
   private static final String YAYTSO_PRIZYVA_ENDERMENA = "Яйцо призыва эндермена";
   private static final String OTDELKA_NEZERITOVAYA = "Отделка незеритовая";
   private static final String ALMAZ = "Алмаз";
   private static final String STAR_NEZERA = "Звезда Незера";
   private static final String DREVNIE_OBLOMKI = "Древние обломки";
   private static final String NEZERITOVYY_SLITOK = "Незеритовый слиток";

   private static CustomItemCatalog.CatalogEnchantEntry createEnchantEntry2(ResourceKey<Enchantment> var0, int var1) {
      return new CustomItemCatalog.CatalogEnchantEntry(var0, var1, true);
   }

   private static CustomItemCatalog.CatalogEnchantEntry createEnchantEntry(ResourceKey<Enchantment> var0, int var1) {
      return new CustomItemCatalog.CatalogEnchantEntry(var0, var1, false);
   }

   private static CustomItemCatalog.CustomCatalogItem createItem(String var0) {
      return new CustomItemCatalog.CustomCatalogItem(var0, 0, true);
   }

   private static CustomItemCatalog.CatalogItemDefinition createDefinition(String var0, Item var1, CustomItemCatalog.AttributeModifierSpec... var2) {
      return createItemDefinition(var0, var1, List.of(var2), List.of(), List.of(), List.of(), List.of());
   }

   private static String normalizeId(String var0) {
      return var0.replaceAll(D_X_D, "")
         .replace(TEXT_2, "")
         .replace(XXX, "")
         .replace(TEXT_3, "")
         .replace(TEXT_4, "")
         .replace(TEXT_5, "")
         .replaceAll(TEXT_6, "")
         .toLowerCase()
         .replaceAll(S2, "")
         .trim();
   }

   private static CustomItemCatalog.CatalogItemDefinition createItem(String var0, Item var1) {
      return createItemDefinition(var0, var1, List.of(), List.of(), List.of(), List.of(), List.of());
   }

   private static CustomItemCatalog.CatalogItemDefinition createPotionItem(String var0, Item var1, CustomItemCatalog.CustomPotionEffect... var2) {
      return createItemDefinition(var0, var1, List.of(), List.of(), List.of(), List.of(), List.of(var2));
   }

   private CustomItemCatalog() {
   }

   private static CustomItemCatalog.AttributeModifierSpec createAttributeModifier(Holder<Attribute> var0, double var1, Operation var3) {
      return new CustomItemCatalog.AttributeModifierSpec(var0, var1, var3);
   }

   private static String normalizeName(String var0) {
      return var0.replaceAll(TEXT_1, "").toLowerCase().replaceAll(S, "").trim();
   }

   private static CustomItemCatalog.CustomPotionEffect createPotionEffect(Holder<MobEffect> var0, int var1, int var2) {
      return new CustomItemCatalog.CustomPotionEffect(var0, var1, var2);
   }

   public static CustomItemCatalog.CatalogItemDefinition findDefinition(ItemStack var0) {
      for (CustomItemCatalog.CatalogItemDefinition var2 : catalogItemDefinitionList) {
         if (var2.matches(var0)) {
            return var2;
         }
      }

      if (var0.getCustomName() == null) {
         return null;
      }

      String var4 = normalizeId(var0.getCustomName().getString());

      for (CustomItemCatalog.CatalogItemDefinition var3 : catalogItemDefinitionList) {
         if (var0.is(var3.item()) && normalizeId(var3.name()).equals(var4)) {
            return var3;
         }
      }

      return null;
   }

   private static CustomItemCatalog.CustomCatalogItem createItem(String var0, int var1) {
      return new CustomItemCatalog.CustomCatalogItem(var0, var1, false);
   }

   private static CustomItemCatalog.CatalogItemDefinition createCustomItem(String var0, Item var1, CustomItemCatalog.CustomCatalogItem... var2) {
      return createItemDefinition(var0, var1, List.of(), List.of(), List.of(var2), List.of(), List.of());
   }

   private static int parseLevel(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = normalizeName(var0);
         String[] var2 = new String[]{I, II, III, IV, V, VI, VII, VIII, IX, X};

         for (int var3 = var2.length - 1; var3 >= 0; var3--) {
            if (var1.contains(var2[var3])) {
               return var3 + 1;
            }
         }

         String var5 = var1.replaceAll(TEXT_7, "");
         if (!var5.isEmpty()) {
            int var4 = Integer.parseInt(var5);
            if (var4 >= 1 && var4 <= 10) {
               return var4;
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   private static CustomItemCatalog.CustomCatalogItem createDefaultItem(String var0) {
      return new CustomItemCatalog.CustomCatalogItem(var0, 0, false);
   }

   private static CustomItemCatalog.CatalogItemDefinition createItem(String var0, Item var1, CustomItemCatalog.CatalogEnchantEntry... var2) {
      return createItemDefinition(var0, var1, List.of(), List.of(var2), List.of(), List.of(), List.of());
   }

   private static CustomItemCatalog.CatalogItemDefinition createItemDefinition(
      String var0,
      Item var1,
      List<CustomItemCatalog.AttributeModifierSpec> var2,
      List<CustomItemCatalog.CatalogEnchantEntry> var3,
      List<CustomItemCatalog.CustomCatalogItem> var4,
      List<CustomItemCatalog.CatalogItemId> var5,
      List<CustomItemCatalog.CustomPotionEffect> var6
   ) {
      return new CustomItemCatalog.CatalogItemDefinition(var0, var1, var2, var3, var4, var5, var6);
   }

   private record CatalogItemId(String value) {
      public boolean matches(ItemStack var1) {
         if (MinecraftAccess.mc.level == null) {
            return false;
         }

         Tag var2 = (Tag)ItemStack.CODEC
            .encodeStart(MinecraftAccess.mc.level.registryAccess().createSerializationContext(NbtOps.INSTANCE), var1)
            .result()
            .orElse(null);
         return var2 != null && CustomItemCatalog.normalizeName(var2.toString()).contains(CustomItemCatalog.normalizeName(this.value));
      }
   }

   public record CatalogItemDefinition(
      String name,
      Item item,
      List<CustomItemCatalog.AttributeModifierSpec> attributes,
      List<CustomItemCatalog.CatalogEnchantEntry> enchantments,
      List<CustomItemCatalog.CustomCatalogItem> descriptions,
      List<CustomItemCatalog.CatalogItemId> nbt,
      List<CustomItemCatalog.CustomPotionEffect> potions
   ) {
      public ItemStack stack() {
         ItemStack var1 = new ItemStack(this.item);
         if (this.potions.isEmpty()) {
            return var1;
         }

         Optional var2 = switch (this.name) {
            case "[★] Хлопушка" -> Optional.of(16711680);
            case "[★] Святая вода" -> Optional.of(16777215);
            case "[★] Зелье Гнева" -> Optional.of(10040115);
            case "[★] Зелье Палладина" -> Optional.of(65535);
            case "[★] Зелье Ассасина" -> Optional.of(3355443);
            case "[★] Зелье Радиации" -> Optional.of(3329330);
            case "[★] Снотворное" -> Optional.of(4737096);
            default -> Optional.empty();
         };
         List var5 = this.potions.stream().map(var0 -> new MobEffectInstance(var0.effect(), var0.duration(), var0.level() - 1)).toList();
         var1.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), var2, var5, Optional.empty()));
         return var1;
      }

      public boolean matches(ItemStack var1) {
         if (!var1.is(this.item)) {
            return false;
         }

         for (CustomItemCatalog.AttributeModifierSpec var3 : this.attributes) {
            if (!var3.matches(var1)) {
               return false;
            }
         }

         for (CustomItemCatalog.CatalogEnchantEntry var8 : this.enchantments) {
            if (!var8.matches(var1)) {
               return false;
            }
         }

         for (CustomItemCatalog.CustomCatalogItem var9 : this.descriptions) {
            if (!var9.matches(var1)) {
               return false;
            }
         }

         for (CustomItemCatalog.CatalogItemId var10 : this.nbt) {
            if (!var10.matches(var1)) {
               return false;
            }
         }

         for (CustomItemCatalog.CustomPotionEffect var11 : this.potions) {
            if (!var11.matches(var1)) {
               return false;
            }
         }

         return true;
      }
   }

   private record CatalogEnchantEntry(ResourceKey<Enchantment> enchantment, int level, boolean denied) {
      public boolean matches(ItemStack var1) {
         Reference var2 = MinecraftAccess.mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(this.enchantment);
         ItemEnchantments var3 = (ItemEnchantments)var1.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
         int var4 = var3.getLevel(var2);
         int var5 = this.level == 0 ? 1 : this.level;
         return this.denied ? var4 < var5 : !var3.isEmpty() && var4 >= var5;
      }
   }

   private record CustomPotionEffect(Holder<MobEffect> effect, int level, int duration) {
      public boolean matches(ItemStack var1) {
         PotionContents var2 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         return var2 == null
            ? false
            : StreamSupport.<MobEffectInstance>stream(var2.getAllEffects().spliterator(), false)
               .anyMatch(var1x -> var1x.getEffect().equals(this.effect) && var1x.getAmplifier() + 1 == this.level && var1x.getDuration() >= this.duration);
      }
   }

   private record CustomCatalogItem(String description, int level, boolean denied) {
      public boolean matches(ItemStack var1) {
         String var2 = var1.getTooltipLines(TooltipContext.EMPTY, MinecraftAccess.mc.player, TooltipFlag.NORMAL)
            .stream()
            .skip(1L)
            .map(var0 -> CustomItemCatalog.normalizeName(var0.getString()))
            .collect(Collectors.joining(""));
         String var3 = CustomItemCatalog.normalizeName(this.description);
         if (this.denied) {
            return !var2.contains(var3);
         }

         if (!var2.contains(var3)) {
            return false;
         }

         if (this.level == 0) {
            return true;
         }

         String var4 = var2.substring(var2.indexOf(var3) + var3.length()).trim();
         int var5 = var4.indexOf(32);
         int var6 = var4.isEmpty() ? 0 : CustomItemCatalog.parseLevel(var5 > 0 ? var4.substring(0, var5) : var4);
         return Math.max(1, var6) >= this.level;
      }
   }

   private record AttributeModifierSpec(Holder<Attribute> attribute, double amount, Operation operation) {
      public boolean matches(ItemStack var1) {
         ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);

         for (Entry var4 : var2.modifiers()) {
            if (var4.attribute().equals(this.attribute)
               && Math.abs(var4.modifier().amount() - this.amount) < 9.9999942618434E-4
               && var4.modifier().operation() == this.operation) {
               return true;
            }
         }

         return false;
      }
   }
}
