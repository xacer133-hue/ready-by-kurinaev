package dev.dimasik.client.module.misc;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.InventoryAction;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ItemIconEntry;
import dev.dimasik.client.system.GroundItemEntry;
import dev.dimasik.client.system.CustomItemCatalog;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.ShopItemParser;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.Fonts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import org.joml.Vector2f;

public class FuntimeHelper extends Module {
   private final IntegerSetting buttonYavnoyPyli;
   private final IntegerSetting buttonDezorientatsiya;
   private final IntegerSetting buttonSnezhkaZamorozki;
   private final IntegerSetting buttonPlasta;
   private final IntegerSetting buttonTrapki;
   private final IntegerSetting buttonOgnennogoSmercha;
   private final IntegerSetting buttonBozheyAury;
   private final IntegerSetting buttonKhlopushki;
   private final IntegerSetting buttonSvyatoyVody;
   private final IntegerSetting buttonZelyaGneva;
   private final IntegerSetting buttonZelyaPalladina;
   private final IntegerSetting buttonZelyaAssasina;
   private final IntegerSetting buttonZelyaRadiatsii;
   private final IntegerSetting buttonSnotvornogo;
   private final CheckboxSetting timerStruktur;
   private final CheckboxSetting taymeryPlastaI;
   private final Queue<Map<BlockPos, BlockState>> queue;
   private final Queue<ShopItemParser.ShopItemSpawn> queue2;
   private final Map<BlockPos, FuntimeHelper.FuntimeBlockEntry> map;
   private final List<GroundItemEntry> groundItemEntryList;
   private final List<GroundItemEntry> groundItemEntryList2;
   private final Map<String, ItemStack> map2;
   private final Object object;
   private FuntimeHelper.FuntimeItemEntry funtimeItemEntry;
   private FuntimeHelper.FuntimePhase funtimePhase;
   private int count;
   private int count2;
   private int count3;
   private boolean enabled3;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private final EventListener<PacketReceiveEvent> eventListener3;
   private final EventListener<Render2DEvent> eventListener4;
   private static final String FUNTIME_HELPER = "Funtime Helper";
   private static final String POMOSCHNIK_DLYA_SERVERA = "Помощник для сервера Funtime";
   private static final String BUTTON_YAVNOY_PYLI = "Кнопка явной пыли";
   private static final String BUTTON_DEZORIENTATSIYA = "Кнопка дезориентация";
   private static final String BUTTON_SNEZHKA_ZAMOROZKI = "Кнопка снежка заморозки";
   private static final String BUTTON_PLASTA = "Кнопка пласта";
   private static final String BUTTON_TRAPKI = "Кнопка трапки";
   private static final String BUTTON_OGNENNOGO_SMERCHA = "Кнопка огненного смерча";
   private static final String BUTTON_BOZHEY_AURY = "Кнопка божьей ауры";
   private static final String BUTTON_KHLOPUSHKI = "Кнопка хлопушки";
   private static final String BUTTON_SVYATOY_VODY = "Кнопка святой воды";
   private static final String BUTTON_ZELYA_GNEVA = "Кнопка зелья гнева";
   private static final String BUTTON_ZELYA_PALLADINA = "Кнопка зелья палладина";
   private static final String BUTTON_ZELYA_ASSASINA = "Кнопка зелья ассасина";
   private static final String BUTTON_ZELYA_RADIATSII = "Кнопка зелья радиации";
   private static final String BUTTON_SNOTVORNOGO = "Кнопка снотворного";
   private static final String TIMER_STRUKTUR = "Таймер структур";
   private static final String TAYMERY_PLASTA_I = "Таймеры пласта и трапки";
   private static final String KHLOPUSHKA = "[★] Хлопушка";
   private static final String SVYATAYA_WATER = "[★] Святая вода";
   private static final String ZELE_GNEVA = "[★] Зелье Гнева";
   private static final String ZELE_PALLADINA = "[★] Зелье Палладина";
   private static final String ZELE_ASSASINA = "[★] Зелье Ассасина";
   private static final String ZELE_RADIATSII = "[★] Зелье Радиации";
   private static final String SNOTVORNOE = "[★] Снотворное";
   private static final double TEXT_110 = 15000.0;
   private static final double TEXT_25 = 30000.0;
   private static final double TEXT_32 = 1000.0;
   private static final String TEXT_42 = "%.1fs";
   private static final double TEXT_5 = 10.0;
   private static final double TEXT_6 = 10.0;
   private static final float TEXT_7 = 34.0F;
   private static final float TEXT_8 = 24.0F;
   private static final float TEXT_9 = 0.5F;
   private static final float TEXT_10 = 0.5F;
   private static final float TEXT_11 = 9.0F;
   private static final double TEXT_12 = 205.0;
   private static final float TEXT_13 = 7.0F;
   private static final double TEXT_14 = 140.0;
   private static final float TEXT_15 = 7.0F;
   private static final double TEXT_16 = 38.0;
   private static final float TEXT_17 = 6.0F;
   private static final float TEXT_18 = 4.0F;
   private static final float TEXT_19 = 27.0F;
   private static final float TEXT_20 = 4.0F;
   private static final double TEXT_21 = 255.0;
   private static final double TEXT_22 = 2.0;
   private static final String NULL = "null";
   private static final String D = "(?:-|#)(\\d+)";
   private static final String YAVNAYA_PYL = "Явная Пыль";
   private static final String DEZORIENTATSIYA = "Дезориентация";
   private static final String TRAPKA = "Трапка";
   private static final String SNEZHOK_ZAMOROZKI = "Снежок заморозки";
   private static final String PLAST = "Пласт";
   private static final String OGNENNYY_SMERCH = "Огненный смерч";
   private static final String BOZHYA_AURA = "Божья аура";
   private static final String KHLOPUSHKA2 = "[★] Хлопушка";
   private static final String SVYATAYA_WATER2 = "[★] Святая вода";
   private static final String ZELE_GNEVA2 = "[★] Зелье Гнева";
   private static final String ZELE_PALLADINA2 = "[★] Зелье Палладина";
   private static final String ZELE_ASSASINA2 = "[★] Зелье Ассасина";
   private static final String ZELE_RADIATSII2 = "[★] Зелье Радиации";
   private static final String SNOTVORNOE2 = "[★] Снотворное";
   private static final String TEXT_23 = "[★] ";
   private static final long TEXT_24 = 2500L;

   private void addGroundItem(Item var1, Vec3 var2, double var3) {
      if (this.groundItemEntryList.stream().noneMatch(var1x -> var1x.getPosition().equals(var2))) {
         this.groundItemEntryList.add(new GroundItemEntry(var1, var2, this.getDimension(), this.parseServerNumber(), var3));
      }
   }

   private void scanBlocks(Map<BlockPos, BlockState> var1) {
      for (BlockPos var3 : var1.keySet()) {
         Vec3 var4 = Vec3.atCenterOf(var3);
         if (this.isEnclosed(var3.above(2), var1)) {
            this.addGroundItem(Items.NETHERITE_SCRAP, var4, System.currentTimeMillis() + TEXT_110);
         } else if (this.isChestArea(var3.above(3), var1)) {
            this.addGroundItem(Items.NETHERITE_SCRAP, var4, System.currentTimeMillis() + TEXT_25);
         }
      }
   }

   public FuntimeHelper() {
      super(FUNTIME_HELPER, POMOSCHNIK_DLYA_SERVERA, Category.MISC);
      this.buttonYavnoyPyli = new IntegerSetting(BUTTON_YAVNOY_PYLI);
      this.buttonDezorientatsiya = new IntegerSetting(BUTTON_DEZORIENTATSIYA);
      this.buttonSnezhkaZamorozki = new IntegerSetting(BUTTON_SNEZHKA_ZAMOROZKI);
      this.buttonPlasta = new IntegerSetting(BUTTON_PLASTA);
      this.buttonTrapki = new IntegerSetting(BUTTON_TRAPKI);
      this.buttonOgnennogoSmercha = new IntegerSetting(BUTTON_OGNENNOGO_SMERCHA);
      this.buttonBozheyAury = new IntegerSetting(BUTTON_BOZHEY_AURY);
      this.buttonKhlopushki = new IntegerSetting(BUTTON_KHLOPUSHKI);
      this.buttonSvyatoyVody = new IntegerSetting(BUTTON_SVYATOY_VODY);
      this.buttonZelyaGneva = new IntegerSetting(BUTTON_ZELYA_GNEVA);
      this.buttonZelyaPalladina = new IntegerSetting(BUTTON_ZELYA_PALLADINA);
      this.buttonZelyaAssasina = new IntegerSetting(BUTTON_ZELYA_ASSASINA);
      this.buttonZelyaRadiatsii = new IntegerSetting(BUTTON_ZELYA_RADIATSII);
      this.buttonSnotvornogo = new IntegerSetting(BUTTON_SNOTVORNOGO);
      this.timerStruktur = new CheckboxSetting(TIMER_STRUKTUR, true);
      this.taymeryPlastaI = new CheckboxSetting(TAYMERY_PLASTA_I, true);
      this.queue = new ConcurrentLinkedQueue<>();
      this.queue2 = new ConcurrentLinkedQueue<>();
      this.map = new HashMap<>();
      this.groundItemEntryList = new ArrayList<>();
      this.groundItemEntryList2 = new ArrayList<>();
      this.map2 = new HashMap<>();
      this.object = new Object();
      this.funtimePhase = FuntimeHelper.FuntimePhase.IDLE;
      this.count2 = -1;
      this.count3 = -1;
      this.eventListener = this::tick;
      this.eventListener2 = this::onKeyInput;
      this.eventListener3 = this::handlePacket;
      this.eventListener4 = this::onRender2D;
      this.addSettings(
         this.buttonYavnoyPyli,
         this.buttonDezorientatsiya,
         this.buttonSnezhkaZamorozki,
         this.buttonPlasta,
         this.buttonTrapki,
         this.buttonOgnennogoSmercha,
         this.buttonBozheyAury,
         this.buttonKhlopushki,
         this.buttonSvyatoyVody,
         this.buttonZelyaGneva,
         this.buttonZelyaPalladina,
         this.buttonZelyaAssasina,
         this.buttonZelyaRadiatsii,
         this.buttonSnotvornogo,
         this.timerStruktur,
         this.taymeryPlastaI
      );
   }

   private boolean isEnclosed(BlockPos var1, Map<BlockPos, BlockState> var2) {
      int var3 = 0;

      for (BlockPos var5 : this.collectAreaBlocks(var1, 2)) {
         if (Vec3.atCenterOf(var5).distanceTo(Vec3.atCenterOf(var1)) < TEXT_22) {
            BlockState var6 = (BlockState)var2.get(var5);
            if (var6 != null && !var6.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var1.above(2).north().east())
            && !var5.equals(var1.above(2).north().west())
            && !var5.equals(var1.above(2).south().east())
            && !var5.equals(var1.above(2).south().west())) {
            BlockState var7 = (BlockState)var2.get(var5);
            if (var7 == null || var7.isAir()) {
               var3++;
            }
         }

         if (var3 > 5) {
            return false;
         }
      }

      return true;
   }

   public List<ItemIconEntry> getIconEntries() {
      return List.of(
         new ItemIconEntry(Items.SUGAR, this.buttonYavnoyPyli.getValue()),
         new ItemIconEntry(Items.ENDER_EYE, this.buttonDezorientatsiya.getValue()),
         new ItemIconEntry(Items.SNOWBALL, this.buttonSnezhkaZamorozki.getValue()),
         new ItemIconEntry(Items.DRIED_KELP, this.buttonPlasta.getValue()),
         new ItemIconEntry(Items.NETHERITE_SCRAP, this.buttonTrapki.getValue()),
         new ItemIconEntry(Items.FIRE_CHARGE, this.buttonOgnennogoSmercha.getValue()),
         new ItemIconEntry(Items.PHANTOM_MEMBRANE, this.buttonBozheyAury.getValue()),
         new ItemIconEntry(this.getSplashPotion(KHLOPUSHKA), this.buttonKhlopushki.getValue()),
         new ItemIconEntry(this.getSplashPotion(SVYATAYA_WATER), this.buttonSvyatoyVody.getValue()),
         new ItemIconEntry(this.getSplashPotion(ZELE_GNEVA), this.buttonZelyaGneva.getValue()),
         new ItemIconEntry(this.getSplashPotion(ZELE_PALLADINA), this.buttonZelyaPalladina.getValue()),
         new ItemIconEntry(this.getSplashPotion(ZELE_ASSASINA), this.buttonZelyaAssasina.getValue()),
         new ItemIconEntry(this.getSplashPotion(ZELE_RADIATSII), this.buttonZelyaRadiatsii.getValue()),
         new ItemIconEntry(this.getSplashPotion(SNOTVORNOE), this.buttonSnotvornogo.getValue())
      );
   }

   private void selectSlot(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         mc.player.getInventory().selected = var1;
         InventorySlots.setSelectedSlot(var1);
      }
   }

   private int parseServerNumber() {
      if (mc.level == null) {
         return -1;
      }

      Objective var1 = mc.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
      if (var1 == null) {
         return -1;
      }

      Matcher var2 = Pattern.compile(D).matcher(var1.getDisplayName().getString());
      return var2.find() ? Integer.parseInt(var2.group(1)) : -1;
   }

   private List<BlockPos> collectAreaBlocks(BlockPos var1, int var2) {
      ArrayList var3 = new ArrayList();

      for (int var4 = var1.getX() - var2; var4 <= var1.getX() + var2; var4++) {
         for (int var5 = var1.getZ() - var2; var5 <= var1.getZ() + var2; var5++) {
            for (int var6 = var1.getY() - var2; var6 < var1.getY() + var2; var6++) {
               var3.add(new BlockPos(var4, var6, var5));
            }
         }
      }

      return var3;
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null) {
         HashMap var2 = new HashMap();

         Map var3;
         while ((var3 = this.queue.poll()) != null) {
            var2.putAll(var3);
         }

         long var4 = System.currentTimeMillis();
         this.map.entrySet().removeIf(var2x -> var4 - var2x.getValue().time() > TEXT_24);
         var2.forEach((var3x, var4x) -> this.map.put((BlockPos) var3x, new FuntimeHelper.FuntimeBlockEntry((BlockState) var4x, var4)));
         if (!var2.isEmpty() && this.map.size() > 35 && this.map.size() < 1600) {
            HashMap var6 = new HashMap();
            this.map.forEach((var1x, var2x) -> var6.put(var1x, var2x.state()));
            this.scanBlocks(var6);
         }

         ShopItemParser.ShopItemSpawn var7;
         while ((var7 = this.queue2.poll()) != null) {
            this.addGroundItem(var7);
         }

         this.groundItemEntryList2.removeIf(var0 -> var0.getAmount() <= System.currentTimeMillis());
         this.groundItemEntryList.removeIf(var0 -> var0.getAmount() <= System.currentTimeMillis());
         this.onTick();
      }
   }

   private ItemStack getSplashPotion(String var1) {
      return this.map2
         .computeIfAbsent(
            var1,
            var0 -> CustomItemCatalog.catalogItemDefinitionList
               .stream()
               .filter(var1x -> var1x.name().equals(var0) && var1x.item() == Items.SPLASH_POTION)
               .findFirst()
               .map(CustomItemCatalog.CatalogItemDefinition::stack)
               .orElseGet(Items.SPLASH_POTION::getDefaultInstance)
         );
   }

   private boolean isChestArea(BlockPos var1, Map<BlockPos, BlockState> var2) {
      int var3 = 0;

      for (BlockPos var5 : this.collectAreaBlocks(var1, 3)) {
         if (Math.abs(var5.getX() - var1.getX()) <= 2 && Math.abs(var5.getY() - var1.getY()) <= 2 && Math.abs(var5.getZ() - var1.getZ()) <= 2) {
            BlockState var7 = (BlockState)var2.get(var5);
            if (var7 != null && !var7.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var1.above(3))) {
            BlockState var6 = (BlockState)var2.get(var5);
            if (var6 == null || var6.isAir()) {
               var3++;
            }
         }

         if (var3 > 5) {
            return false;
         }
      }

      return true;
   }

   private void processGroundItem(GroundItemEntry var1) {
      String var2 = this.getDimension();
      int var3 = this.parseServerNumber();
      if (var1.getText().equals(var2) && (var1.getCount7() < 0 || var3 < 0 || var1.getCount7() == var3)) {
         Vector2f var4 = WorldToScreen.toScreen(var1.getPosition());
         if (var4 != null) {
            double var5 = Math.max(0.0, (var1.getAmount() - System.currentTimeMillis()) / TEXT_32);
            String var7 = String.format(Locale.US, TEXT_42, Math.round(var5 * TEXT_5) / TEXT_6);
            float var8 = TEXT_7 + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var7, 12);
            float var9 = TEXT_8;
            float var10 = var4.x - var8 * TEXT_9;
            float var11 = var4.y - var9 * TEXT_10;
            RenderContext.drawRoundedRect5(var10, var11, var8, var9, TEXT_11, ColorHelper.packArgb(0, 0, 0, TEXT_12));
            RenderContext.drawRoundedRect(var10, var11, var8, var9, TEXT_13, ColorHelper.packArgb(9, 14, 22, TEXT_14));
            RenderContext.drawRoundedRect(var10, var11, var8, var9, 1.0F, TEXT_15, ColorHelper.packArgb(93, 184, 255, TEXT_16));
            RenderContext.drawItem(var1.getItem().getDefaultInstance(), var10 + TEXT_17, var11 + TEXT_18, 1.0F, false);
            RenderContext.drawText(
               Fonts.getMediumFontPacket(), var7, var10 + TEXT_19, var11 + TEXT_20, 12, ColorHelper.packArgb(232, 246, 255, TEXT_21)
            );
         }
      }
   }

   private void start(FuntimeHelper.FuntimeItemEntry var1) {
      if (mc.player != null && this.funtimeItemEntry == null && this.funtimePhase == FuntimeHelper.FuntimePhase.IDLE) {
         int var2 = this.findItemSlot(var1);
         if (var2 == -1) {
            ChatUtil.sendChatMessage(var1.name() + "");
         } else {
            this.funtimeItemEntry = var1;
            this.count3 = var2;
            this.count2 = mc.player.getInventory().selected;
            this.funtimePhase = FuntimeHelper.FuntimePhase.ACQUIRE;
         }
      }
   }

   private void pressKeys() {
      if (mc.gui.screen() == null) {
         KeyMapping[] var1 = new KeyMapping[]{
            mc.options.keyUp,
            mc.options.keyDown,
            mc.options.keyLeft,
            mc.options.keyRight,
            mc.options.keyJump,
            mc.options.keySprint
         };

         for (KeyMapping var5 : var1) {
            var5.setDown(InputConstants.isKeyDown(mc.getWindow(), var5.key.getValue()));
         }
      }
   }

   private void onKeyInput(KeyInputEvent var1) {
      boolean var2 = var1.getCount2() == 1;
      if (mc.gui.screen() == null) {
         if (var2 && var1.getCount() == this.buttonYavnoyPyli.getValue()) {
            this.addItem(Items.SUGAR, YAVNAYA_PYL);
         }

         if (var2 && var1.getCount() == this.buttonDezorientatsiya.getValue()) {
            this.addItem(Items.ENDER_EYE, DEZORIENTATSIYA);
         }

         if (var2 && var1.getCount() == this.buttonTrapki.getValue()) {
            this.addItem(Items.NETHERITE_SCRAP, TRAPKA);
         }

         if (var2 && var1.getCount() == this.buttonSnezhkaZamorozki.getValue()) {
            this.addItem(Items.SNOWBALL, SNEZHOK_ZAMOROZKI);
         }

         if (var2 && var1.getCount() == this.buttonPlasta.getValue()) {
            this.addItem(Items.DRIED_KELP, PLAST);
         }

         if (var2 && var1.getCount() == this.buttonOgnennogoSmercha.getValue()) {
            this.addItem(Items.FIRE_CHARGE, OGNENNYY_SMERCH);
         }

         if (var2 && var1.getCount() == this.buttonBozheyAury.getValue()) {
            this.addItem(Items.PHANTOM_MEMBRANE, BOZHYA_AURA);
         }

         if (var2 && var1.getCount() == this.buttonKhlopushki.getValue()) {
            this.addPotionEntry(KHLOPUSHKA2);
         }

         if (var2 && var1.getCount() == this.buttonSvyatoyVody.getValue()) {
            this.addPotionEntry(SVYATAYA_WATER2);
         }

         if (var2 && var1.getCount() == this.buttonZelyaGneva.getValue()) {
            this.addPotionEntry(ZELE_GNEVA2);
         }

         if (var2 && var1.getCount() == this.buttonZelyaPalladina.getValue()) {
            this.addPotionEntry(ZELE_PALLADINA2);
         }

         if (var2 && var1.getCount() == this.buttonZelyaAssasina.getValue()) {
            this.addPotionEntry(ZELE_ASSASINA2);
         }

         if (var2 && var1.getCount() == this.buttonZelyaRadiatsii.getValue()) {
            this.addPotionEntry(ZELE_RADIATSII2);
         }

         if (var2 && var1.getCount() == this.buttonSnotvornogo.getValue()) {
            this.addPotionEntry(SNOTVORNOE2);
         }
      }
   }

   private void onRender2D(Render2DEvent var1) {
      if (var1.getGraphics() != null && mc.level != null) {
         if (this.timerStruktur.getValue()) {
            for (GroundItemEntry var3 : this.groundItemEntryList) {
               this.processGroundItem(var3);
            }
         }

         if (this.taymeryPlastaI.getValue()) {
            for (GroundItemEntry var5 : this.groundItemEntryList2) {
               this.processGroundItem(var5);
            }
         }
      }
   }

   private void addPotionEntry(String var1) {
      CustomItemCatalog.CatalogItemDefinition var2 = CustomItemCatalog.catalogItemDefinitionList
         .stream()
         .filter(var1x -> var1x.name().equals(var1))
         .findFirst()
         .orElse(null);
      this.start(new FuntimeHelper.FuntimeItemEntry(Items.SPLASH_POTION, var2, var1.replace(TEXT_23, "")));
   }

   @Override
   public void onDisable() {
      this.groundItemEntryList.clear();
      this.groundItemEntryList2.clear();
      this.queue.clear();
      this.queue2.clear();
      this.map.clear();
      this.restoreSlot();
      this.reset();
   }

   private String getDimension() {
      return mc.level == null ? NULL : mc.level.dimension().identifier().getPath();
   }

   private void restoreSlot() {
      if (mc.player != null && mc.gameMode != null && this.count2 >= 0) {
         if (this.enabled3 && this.count3 >= 9) {
            InventorySlots.clickSlot(this.count2, this.count3);
         }

         this.selectSlot(this.count2);
      }
   }

   private void onTick() {
      if (this.funtimePhase != FuntimeHelper.FuntimePhase.IDLE && mc.player != null && mc.gameMode != null) {
         if (mc.gui.screen() == null) {
            if (this.funtimePhase == FuntimeHelper.FuntimePhase.ACQUIRE) {
               if (!InventoryAction.isSameObject(this.object)) {
                  return;
               }

               this.setGuiMove(true);
               this.funtimePhase = FuntimeHelper.FuntimePhase.WAIT_MOVEMENT;
               this.count = this.getStopTicks();
            }

            this.releaseKeys();
            if (this.count > 0) {
               this.count--;
            } else {
               switch (this.funtimePhase) {
                  case WAIT_MOVEMENT:
                     this.count3 = this.findItemSlot(this.funtimeItemEntry);
                     if (this.count3 == -1) {
                        ChatUtil.sendChatMessage(this.funtimeItemEntry.name() + "");
                        this.reset();
                        return;
                     }

                     if (this.count3 < 9) {
                        this.selectSlot(this.count3);
                     } else {
                        InventorySlots.clickSlot(this.count2, this.count3);
                        this.enabled3 = true;
                     }

                     this.funtimePhase = FuntimeHelper.FuntimePhase.USE;
                     this.count = this.getStopTicks();
                     break;
                  case USE:
                     mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                     this.funtimePhase = FuntimeHelper.FuntimePhase.RESTORE;
                     this.count = this.getStopTicks();
                     break;
                  case RESTORE:
                     if (this.enabled3) {
                        InventorySlots.clickSlot(this.count2, this.count3);
                     }

                     this.selectSlot(this.count2);
                     this.funtimePhase = FuntimeHelper.FuntimePhase.FINISH;
                     this.count = this.getStopTicks();
                     break;
                  case FINISH:
                     this.reset();
               }
            }
         }
      }
   }

   private int getStopTicks() {
      return DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue();
   }

   private void addGroundItem(ShopItemParser.ShopItemSpawn var1) {
      this.groundItemEntryList2.removeIf(var1x -> var1x.getPosition().distanceToSqr(var1.position()) < 1.0);
      this.groundItemEntryList2.add(new GroundItemEntry(var1.item(), var1.position(), this.getDimension(), this.parseServerNumber(), System.currentTimeMillis() + var1.durationMs()));
   }

   private void addItem(Item var1, String var2) {
      this.start(new FuntimeHelper.FuntimeItemEntry(var1, null, var2));
   }

   private int findItemSlot(FuntimeHelper.FuntimeItemEntry var1) {
      if (mc.player != null && var1 != null) {
         NonNullList var2 = mc.player.getInventory().getNonEquipmentItems();

         for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
            ItemStack var4 = (ItemStack)var2.get(var3);
            if (!var4.isEmpty() && var4.is(var1.item()) && (var1.catalogEntry() == null || var1.catalogEntry().matches(var4))) {
               return var3;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void reset() {
      this.setGuiMove(false);
      InventoryAction.clearIfSame(this.object);
      this.pressKeys();
      this.funtimeItemEntry = null;
      this.funtimePhase = FuntimeHelper.FuntimePhase.IDLE;
      this.count = 0;
      this.count2 = -1;
      this.count3 = -1;
      this.enabled3 = false;
   }

   private void handlePacket(PacketReceiveEvent var1) {
      if (this.taymeryPlastaI.getValue() && var1.getPacket() instanceof ClientboundSoundPacket var2) {
         this.queue2.addAll(ShopItemParser.parse(var2));
      }

      if (this.timerStruktur.getValue()) {
         HashMap var6 = new HashMap();
         if (var1.getPacket() instanceof ClientboundSectionBlocksUpdatePacket var4) {
            var4.runUpdates((var1x, var2x) -> var6.put(var1x.immutable(), var2x));
         } else {
            if (!(var1.getPacket() instanceof ClientboundBlockUpdatePacket var7)) {
               return;
            }

            var6.put(var7.getPos().immutable(), var7.getBlockState());
         }

         if (!var6.isEmpty()) {
            this.queue.add(var6);
         }
      }
   }

   private void releaseKeys() {
      KeyMapping[] var1 = new KeyMapping[]{
         mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft, mc.options.keyRight, mc.options.keyJump, mc.options.keySprint
      };

      for (KeyMapping var5 : var1) {
         var5.setDown(false);
      }
   }

   public List<GroundItemEntry> getGroundItemEntryList() {
      return this.groundItemEntryList;
   }

   private void setGuiMove(boolean var1) {
      if (var1) {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().addScreen(this.object);
      } else {
         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().remove(this.object);
      }
   }

   private record FuntimeItemEntry(Item item, CustomItemCatalog.CatalogItemDefinition catalogEntry, String name) {
   }

   private record FuntimeBlockEntry(BlockState state, long time) {
   }

   private enum FuntimePhase {
      IDLE,
      ACQUIRE,
      WAIT_MOVEMENT,
      USE,
      RESTORE,
      FINISH;
   }
}
