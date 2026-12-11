package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public class AutoJoiner extends Module {
   private static final String CHOICE_SERVERA = "выбор сервера";
   private static final String GRIF_VYZHIVANIE_1 = "гриф выживание (1.16.5)";
   private static final String GRIF_VYZHIVANIE_12 = "гриф выживание (1.21.11)";
   private static final String SLEDUYUSCHAYA_STRANITSA = "следующая страница";
   private static final String CHOICE_MIRA_GRIFA = "выбор мира грифа";
   private static final String CHOICE_MIRA_GRIFA2 = "выбор мира грифа 1/3";
   private static final String CHOICE_MIRA_GRIFA3 = "выбор мира грифа 2/3";
   private static final String CHOICE_MIRA_GRIFA4 = "выбор мира грифа 3/3";
   private static final Pattern pattern = Pattern.compile(AutoJoiner.I_GRIF_S);
   private static final Pattern pattern2 = Pattern.compile(AutoJoiner.S_D);
   private static final Pattern pattern3 = Pattern.compile(AutoJoiner.D_1_16);
   private final MultiChoiceSetting mode;
   private final SliderSetting grif;
   private final SliderSetting grif121;
   private final SliderSetting speed;
   private final Stopwatch stopwatch;
   private final Stopwatch stopwatch2;
   private boolean enabled8;
   private boolean enabled22;
   private boolean enabled3;
   private boolean enabled4;
   private AutoJoiner.AutoJoinerServer autoJoinerServer;
   private AutoJoiner.AutoJoinTarget autoJoinTarget;
   private AutoJoiner.AutoJoinerPhase autoJoinerPhase;
   private int count;
   private ContainerScreen containerScreen;
   private ClientLevel level;
   private ClientLevel level2;
   private boolean enabled5;
   private boolean enabled6;
   private ClientLevel level3;
   private long time;
   private long time2;
   private volatile int count2;
   private volatile boolean enabled7;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String AUTOJOINER = "AutoJoiner";
   private static final String AUTO_ZAKHOD_GRIF = "Авто заход на гриф RW";
   private static final String MODE = "Режим";
   private static final String REALLYWORLD_1_16 = "Reallyworld 1.16.5";
   private static final String REALLYWORLD_1_21 = "Reallyworld 1.21.11";
   private static final String GRIF = "Гриф";
   private static final float TEXT_12 = 96.0F;
   private static final String GRIF_1_21 = "Гриф 1.21.11";
   private static final float TEXT_22 = 24.0F;
   private static final String SPEED = "Скорость";
   private static final float TEXT_32 = 3.0F;
   private static final float TEXT_42 = 20.0F;
   private static final long TEXT_5 = 1000L;
   private static final long TEXT_6 = 400L;
   private static final long TEXT_7 = 100L;
   private static final long TEXT_8 = 100L;
   private static final String CHOICE_SERVERA2 = "выбор сервера";
   private static final String GRIF_VYZHIVANIE_13 = "гриф выживание (1.21.11)";
   private static final String GRIF_VYZHIVANIE_14 = "гриф выживание (1.16.5)";
   private static final String SLEDUYUSCHAYA_STRANITSA2 = "следующая страница";
   private static final String HUB = "hub";
   private static final String HUB2 = "hub";
   private static final String LAYT = "лайт";
   private static final String LIGHT = "light";
   private static final String ANARKH = "анарх";
   private static final String ANARCH = "anarch";
   private static final String CHOICE_SERVERA3 = "выбор сервера";
   private static final String CHOICE_MIRA_GRIFA5 = "выбор мира грифа";
   private static final String GRIF_VYZHIVANIE_15 = "гриф выживание (1.16.5)";
   private static final String GRIF_VYZHIVANIE_16 = "гриф выживание (1.21.11)";
   private static final String N = "\\n";
   private static final String TEXT_9 = " ";
   private static final String NE_UDALOS_PODKLYUCHITSYA = "не удалось подключиться к серверу newgrief-";
   private static final String NE_UDALOS_PODKLYUCHITSYA2 = "не удалось подключиться к серверу grief-";
   private static final String BOLSHOY_POTOK_IGROKOV = "большой поток игроков";
   private static final String SERVER_PEREPOLNEN = "сервер переполнен";
   private static final String REALLYWORLD = "reallyworld";
   private static final String PODOZHDITE_NESKOLKO_SECONDS = "подождите несколько секунд";
   private static final String PODKLYUCHENIEM = "подключением";
   private static final long TEXT_10 = 3000L;
   private static final long TEXT_11 = 100L;
   private static final String AUTOJOINER_OSHIBKA_PRI = "AutoJoiner -> Ошибка при заходе на гриф. Ошибка: большой поток.";
   private static final String AUTOJOINER_OSHIBKA_PRI2 = "AutoJoiner -> Ошибка при заходе на гриф. Ошибка: сервер переполнен.";
   private static final String REALLYWORLD_1_212 = "Reallyworld 1.21.11";
   private static final String CHOICE_MIRA_GRIFA6 = "выбор мира грифа";
   private static final String CHOICE_MIRA_GRIFA7 = "выбор мира грифа 2/3";
   private static final String CHOICE_MIRA_GRIFA8 = "выбор мира грифа 3/3";
   private static final String CHOICE_MIRA_GRIFA9 = "выбор мира грифа 1/3";
   private static final String I_GRIF_S = "(?i)гриф\\s*#\\s*(\\d+)";
   private static final String S_D = "(?:#|№)\\s*(\\d+)";
   private static final String D_1_16 = "(?<!\\d)1[.,]16(?!\\d)";

   private void block(AutoJoiner.JoinBlockReason var1) {
      long var2 = var1 == AutoJoiner.JoinBlockReason.COOLDOWN ? TEXT_10 : this.speed.getValue().intValue() * TEXT_11;
      this.time2 = Math.max(this.time2, System.currentTimeMillis() + var2);
      this.stopwatch.reset();
      this.stopwatch2.reset();
      if (var1 == AutoJoiner.JoinBlockReason.BUSY) {
         ChatUtil.sendMessage(AUTOJOINER_OSHIBKA_PRI);
      } else if (var1 == AutoJoiner.JoinBlockReason.FULL) {
         ChatUtil.sendMessage(AUTOJOINER_OSHIBKA_PRI2);
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.reset();
      this.stopwatch.reset();
      this.stopwatch2.reset();
      this.enabled8 = false;
      this.enabled4 = false;
      this.count = -1;
      if (!this.enabled22) {
         this.enabled3 = true;
         if (mc.player != null && mc.level != null) {
            this.updateScreen();
         }

         if (this.enabled3) {
            this.useCompass();
         }
      }
   }

   private void handleMenu(ChestMenu var1) {
      if (this.autoJoinTarget != null && this.autoJoinerPhase != AutoJoiner.AutoJoinerPhase.IDLE && this.autoJoinerPhase != AutoJoiner.AutoJoinerPhase.WAITING_FOR_HUB) {
         if (var1.containerId != this.count) {
            Slot var2 = this.findItemSlot(var1, true);
            if (var2 == null) {
               var2 = this.findItemSlot(var1, false);
            }

            if (var2 != null) {
               if (this.autoJoinerPhase == AutoJoiner.AutoJoinerPhase.SELECT_SERVER) {
                  this.start();
               }

               this.clickSlotTwice(var2.index);
               this.count = var1.containerId;
               this.stopwatch.reset();

               this.autoJoinerPhase = switch (this.autoJoinerPhase) {
                  case SELECT_LIGHT -> AutoJoiner.AutoJoinerPhase.SELECT_CATEGORY;
                  case SELECT_CATEGORY -> AutoJoiner.AutoJoinerPhase.SELECT_SERVER;
                  case SELECT_SERVER -> AutoJoiner.AutoJoinerPhase.COMPLETE;
                  default -> this.autoJoinerPhase;
               };
            }
         }
      }
   }

   private static String normalize(String var0) {
      String var1 = StringUtil.stripColor(var0);
      if (var1 == null) {
         var1 = var0;
      }

      return var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
   }

   private static String getItemDescription(ItemStack var0) {
      StringBuilder var1 = new StringBuilder(var0.getHoverName().getString());
      ItemLore var2 = (ItemLore)var0.getComponents().get(DataComponents.LORE);
      if (var2 != null) {
         for (Component var4 : var2.lines()) {
            var1.append(' ').append(var4.getString());
         }
      }

      return normalize(var1.toString());
   }

   public boolean startJoin(AutoJoiner.AutoJoinTarget var1) {
      if (var1 != null && var1.number() >= 1) {
         this.autoJoinerServer = AutoJoiner.AutoJoinerServer.HOLY_WORLD;
         this.autoJoinTarget = var1;
         this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.WAITING_FOR_HUB;
         this.reset();
         this.count = -1;
         this.enabled22 = true;
         this.enabled3 = true;
         this.enabled4 = false;
         this.enabled8 = false;
         this.stopwatch.reset();
         this.stopwatch2.reset();
         if (!this.isEnabled()) {
            this.enable();
         }

         return true;
      } else {
         return false;
      }
   }

   public AutoJoiner() {
      super(AUTOJOINER, AUTO_ZAKHOD_GRIF, Category.MISC);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(REALLYWORLD_1_16), new ModuleOption(REALLYWORLD_1_21));
      this.grif = new SliderSetting(GRIF, 1.0F, 1.0F, TEXT_12).setValue4(1.0F).visibleWhen(() -> !this.isReallyWorld());
      this.grif121 = new SliderSetting(GRIF_1_21, 1.0F, 1.0F, TEXT_22).setValue4(1.0F).visibleWhen(this::isReallyWorld);
      this.speed = new SliderSetting(SPEED, TEXT_32, 1.0F, TEXT_42).setValue4(1.0F);
      this.stopwatch = new Stopwatch();
      this.stopwatch2 = new Stopwatch();
      this.autoJoinerServer = AutoJoiner.AutoJoinerServer.REALLY_WORLD;
      this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.IDLE;
      this.count = -1;
      this.eventListener = this::onPacket;
      this.eventListener2 = this::onTick;
      this.addSettings(this.mode, this.grif, this.grif121, this.speed);
   }

   private void clickSlotTwice(int var1) {
      this.clickSlot(var1);
      AbstractContainerMenu var2 = mc.player.containerMenu;
      if (!var2.getCarried().isEmpty()) {
         this.clickSlot(var1);
      }
   }

   private void updateChoice(String var1) {
      int var2 = this.getDelaySetting().getValue().intValue();
      String var3 = this.normalizeText(var1);
      if (this.isReallyWorld()) {
         this.enabled8 = var3.contains(CHOICE_MIRA_GRIFA6);
      } else {
         if (var2 >= 33 && var2 <= 64) {
            this.enabled8 = var3.contains(CHOICE_MIRA_GRIFA7);
         } else if (var2 >= 65) {
            this.enabled8 = var3.contains(CHOICE_MIRA_GRIFA8);
         } else {
            this.enabled8 = var3.contains(CHOICE_MIRA_GRIFA9);
         }
      }
   }

   public boolean joinHub(int var1) {
      if (mc.player == null || mc.player.connection == null) {
         return false;
      }

      if (!this.joinServer(var1)) {
         return false;
      }

      this.enabled6 = true;
      this.level3 = mc.level;
      mc.player.connection.sendCommand(HUB);
      return true;
   }

   private void reset() {
      this.count2++;
      this.containerScreen = null;
      this.level = null;
      this.level2 = null;
      this.enabled6 = false;
      this.level3 = null;
      this.time = 0L;
      this.enabled5 = false;
      this.time2 = 0L;
      this.enabled7 = this.isEnabled() && this.autoJoinerServer == AutoJoiner.AutoJoinerServer.REALLY_WORLD;
   }

   private static boolean matchesServerId(String var0, int var1) {
      Matcher var2 = pattern2.matcher(var0);

      while (var2.find()) {
         try {
            if (Integer.parseInt(var2.group(1)) == var1) {
               return true;
            }
         } catch (NumberFormatException var4) {
            return false;
         }
      }

      return false;
   }

   private static boolean matchesPattern(String var0) {
      return pattern3.matcher(var0).find();
   }

   public boolean canHandleScreen(AbstractContainerScreen<?> var1) {
      return this.isEnabled()
         && mc.player != null
         && mc.level != null
         && mc.player.isAlive()
         && !mc.player.isRemoved()
         && !this.enabled5
         && !this.enabled6
         && (!this.enabled4 || this.level2 == mc.level)
         && mc.player.containerMenu == var1.getMenu()
         && this.shouldHandleScreen(var1);
   }

   public boolean joinServer(int var1) {
      SliderSetting var2 = this.getDelaySetting();
      if (!(var1 < var2.getOffsetX()) && !(var1 > var2.getSliderValue())) {
         var2.setValue((float)var1);
         this.autoJoinerServer = AutoJoiner.AutoJoinerServer.REALLY_WORLD;
         this.autoJoinTarget = null;
         this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.IDLE;
         this.reset();
         this.count = -1;
         this.enabled22 = true;
         this.enabled3 = true;
         this.enabled4 = false;
         this.enabled8 = false;
         this.stopwatch.reset();
         this.stopwatch2.reset();
         if (!this.isEnabled()) {
            this.enable();
         }

         return true;
      } else {
         return false;
      }
   }

   private void start() {
      if (!this.enabled4) {
         this.level2 = mc.level;
         this.time = System.currentTimeMillis();
      }

      this.enabled4 = true;
   }

   private String normalizeText(String var1) {
      return normalize(var1);
   }

   private int findHotbarSlot(Item var1) {
      if (mc.player == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (mc.player.getInventory().getItem(var2).is(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean isLobbyText(String var0) {
      return var0.contains(LAYT) || var0.contains(LIGHT);
   }

   private static AutoJoiner.AutoJoinTarget parseTarget(Scoreboard var0, Objective var1) {
      if (var1 == null) {
         return null;
      }

      AutoJoiner.AutoJoinTarget var2 = parseTarget(var1.getDisplayName().getString());
      if (var2 != null) {
         return var2;
      }

      for (PlayerScoreEntry var4 : var0.listPlayerScores(var1)) {
         var2 = parseTarget(var4.ownerName().getString());
         if (var2 != null) {
            return var2;
         }

         MutableComponent var5 = PlayerTeam.formatNameForTeam(var0.getPlayersTeam(var4.owner()), var4.ownerName());
         var2 = parseTarget(var5.getString());
         if (var2 != null) {
            return var2;
         }

         var2 = parseTarget(var4.owner());
         if (var2 != null) {
            return var2;
         }
      }

      return null;
   }

   private static AutoJoiner.AutoJoinTarget parseTarget(String var0) {
      String var1 = normalize(var0);
      if (!isLobbyText(var1)) {
         return null;
      }

      AutoJoiner.TeamMode var2 = AutoJoiner.TeamMode.findTeamMode(var1);
      if (var2 == null) {
         return null;
      }

      Matcher var3 = pattern2.matcher(var1);
      if (!var3.find()) {
         return null;
      }

      try {
         return new AutoJoiner.AutoJoinTarget(var2, Integer.parseInt(var3.group(1)));
      } catch (NumberFormatException var5) {
         return null;
      }
   }

   public static int parseObjective() {
      if (mc.level == null) {
         return -1;
      }

      for (Objective var1 : mc.level.getScoreboard().getObjectives()) {
         String var2 = var1.getDisplayName().getString();
         String var3 = StringUtil.stripColor(var2);
         if (var3 == null) {
            var3 = var2;
         }

         Matcher var4 = pattern.matcher(var3);
         if (var4.find()) {
            try {
               return Integer.parseInt(var4.group(1));
            } catch (NumberFormatException var6) {
               return -1;
            }
         }
      }

      return -1;
   }

   private boolean shouldHandleScreen(AbstractContainerScreen<?> var1) {
      if (!(var1 instanceof ContainerScreen)) {
         return false;
      }

      if (this.autoJoinerServer == AutoJoiner.AutoJoinerServer.HOLY_WORLD) {
         return this.enabled22 && this.autoJoinerPhase != AutoJoiner.AutoJoinerPhase.IDLE && this.autoJoinerPhase != AutoJoiner.AutoJoinerPhase.WAITING_FOR_HUB;
      }

      String var2 = this.normalizeText(var1.getTitle().getString());
      return var2.contains(CHOICE_SERVERA3) || var2.contains(CHOICE_MIRA_GRIFA5) || var2.contains(GRIF_VYZHIVANIE_15) || var2.contains(GRIF_VYZHIVANIE_16);
   }

   private boolean isReallyWorld() {
      return this.mode.matchesOption(REALLYWORLD_1_212);
   }

   public static AutoJoiner.AutoJoinTarget findTarget() {
      if (mc.level == null) {
         return null;
      }

      Scoreboard var0 = mc.level.getScoreboard();
      Objective var1 = var0.getDisplayObjective(DisplaySlot.SIDEBAR);
      AutoJoiner.AutoJoinTarget var2 = parseTarget(var0, var1);
      if (var2 != null) {
         return var2;
      }

      for (Objective var4 : var0.getObjectives()) {
         if (var4 != var1) {
            var2 = parseTarget(var0, var4);
            if (var2 != null) {
               return var2;
            }
         }
      }

      return null;
   }

   private boolean isOnTargetServer() {
      return this.autoJoinerServer != AutoJoiner.AutoJoinerServer.HOLY_WORLD
         ? parseObjective() == this.getDelaySetting().getValue().intValue()
         : this.autoJoinTarget != null && this.autoJoinTarget.equals(findTarget());
   }

   private SliderSetting getDelaySetting() {
      return this.isReallyWorld() ? this.grif121 : this.grif;
   }

   private static boolean isAnarchy(String var0) {
      return var0.contains(ANARKH) || var0.contains(ANARCH);
   }

   private Slot findItemSlot(ChestMenu var1, boolean var2) {
      for (Slot var4 : var1.slots) {
         if (var4.container != mc.player.getInventory() && var4.hasItem()) {
            String var5 = var2 ? normalize(var4.getItem().getHoverName().getString()) : getItemDescription(var4.getItem());

            boolean var6 = switch (this.autoJoinerPhase) {
               case SELECT_LIGHT -> isLobbyText(var5) && isAnarchy(var5) && matchesPattern(var5);
               case SELECT_CATEGORY -> this.autoJoinTarget.category().matchesKeyword(var5);
               case SELECT_SERVER -> this.autoJoinTarget.category().matchesKeyword(var5) && matchesServerId(var5, this.autoJoinTarget.number());
               default -> false;
            };
            if (var6) {
               return var4;
            }
         }
      }

      return null;
   }

   private boolean useCompass() {
      if (mc.player != null && mc.gameMode != null) {
         int var1 = this.findHotbarSlot(Items.COMPASS);
         if (var1 == -1) {
            return false;
         }

         mc.player.getInventory().setSelectedSlot(var1);
         mc.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         return true;
      } else {
         return false;
      }
   }

   private void updateScreen() {
      if (mc.gui.screen() instanceof ContainerScreen var1 && var1.getMenu() == mc.player.containerMenu && this.shouldHandleScreen(var1)) {
         this.containerScreen = var1;
         this.level = mc.level;
         this.enabled3 = false;
      } else if (this.containerScreen != null && this.level == mc.level && mc.player.containerMenu == this.containerScreen.getMenu()) {
         mc.gui.setScreen(this.containerScreen);
      } else {
         this.containerScreen = null;
         this.level = null;
         if (!this.enabled3) {
            this.enabled3 = true;
            this.stopwatch2.reset();
         }
      }
   }

   @Override
   public void onDisable() {
      this.enabled7 = false;
      this.count2++;
      this.containerScreen = null;
      this.level = null;
      this.level2 = null;
      this.enabled6 = false;
      this.level3 = null;
      this.enabled5 = false;
      this.time = 0L;
      this.time2 = 0L;
      this.stopwatch.reset();
      this.stopwatch2.reset();
      this.enabled8 = false;
      this.enabled22 = false;
      this.enabled3 = false;
      this.enabled4 = false;
      this.autoJoinerServer = AutoJoiner.AutoJoinerServer.REALLY_WORLD;
      this.autoJoinTarget = null;
      this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.IDLE;
      this.count = -1;
      super.onDisable();
   }

   public void onPacket(PacketReceiveEvent var1) {
      int var2 = this.count2;
      if (this.enabled7 && var1.getPacket() instanceof ClientboundSystemChatPacket var3 && !var3.overlay()) {
         AutoJoiner.JoinBlockReason var5 = parseBlockReason(var3.content().getString());
         if (var5 != null) {
            var1.setEnabled(true);
            mc.execute(() -> {
               if (this.isEnabled() && this.count2 == var2) {
                  this.block(var5);
               }
            });
         }
      } else {
         if (var1.getPacket() instanceof ClientboundLoginPacket || var1.getPacket() instanceof ClientboundRespawnPacket) {
            mc.execute(() -> {
               if (this.isEnabled() && this.count2 == var2) {
                  this.enabled5 = this.enabled4;
                  this.containerScreen = null;
                  this.level = null;
                  if (!this.enabled4) {
                     this.enabled6 = false;
                     this.enabled3 = true;
                     this.enabled8 = false;
                     if (this.autoJoinerServer == AutoJoiner.AutoJoinerServer.HOLY_WORLD) {
                        this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.WAITING_FOR_HUB;
                     }

                     this.stopwatch2.reset();
                  }
               }
            });
         }
      }
   }

   private void clickSlot(int var1) {
      if (mc.gameMode != null && mc.player != null) {
         mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, var1, 0, ContainerInput.PICKUP, mc.player);
      }
   }

   private static AutoJoiner.JoinBlockReason parseBlockReason(String var0) {
      String var1 = normalize(var0).replace(N, TEXT_9).strip();
      boolean var2 = var1.startsWith(NE_UDALOS_PODKLYUCHITSYA) || var1.startsWith(NE_UDALOS_PODKLYUCHITSYA2);
      if (var2 && var1.contains(BOLSHOY_POTOK_IGROKOV)) {
         return AutoJoiner.JoinBlockReason.BUSY;
      } else if (var2 && var1.contains(SERVER_PEREPOLNEN)) {
         return AutoJoiner.JoinBlockReason.FULL;
      } else {
         return var1.startsWith(REALLYWORLD) && var1.contains(PODOZHDITE_NESKOLKO_SECONDS) && var1.contains(PODKLYUCHENIEM) ? AutoJoiner.JoinBlockReason.COOLDOWN : null;
      }
   }

   public void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         if (!this.enabled4
            || !this.enabled5
               && this.level2 == mc.level
               && (this.autoJoinerServer != AutoJoiner.AutoJoinerServer.HOLY_WORLD || System.currentTimeMillis() - this.time < TEXT_5 || !this.isOnTargetServer())) {
            if (mc.player.isAlive() && !mc.player.isRemoved()) {
               if (this.enabled6) {
                  if (mc.level == this.level3) {
                     return;
                  }

                  this.enabled6 = false;
                  this.stopwatch2.reset();
               }

               this.updateScreen();
               if (System.currentTimeMillis() >= this.time2) {
                  if (this.enabled3) {
                     long var13 = Math.max(TEXT_6, this.speed.getValue().intValue() * TEXT_7);
                     if (this.stopwatch2.hasElapsed(var13) && this.useCompass()) {
                        this.count = -1;
                        if (this.autoJoinerServer == AutoJoiner.AutoJoinerServer.HOLY_WORLD) {
                           this.autoJoinerPhase = AutoJoiner.AutoJoinerPhase.SELECT_LIGHT;
                        }

                        this.stopwatch2.reset();
                        this.stopwatch.reset();
                     }
                  } else if (mc.gui.screen() instanceof ContainerScreen) {
                     if (mc.player.containerMenu instanceof ChestMenu var2) {
                        if (this.stopwatch.hasElapsed(this.speed.getValue().intValue() * TEXT_8)) {
                           if (this.autoJoinerServer == AutoJoiner.AutoJoinerServer.HOLY_WORLD) {
                              this.handleMenu(var2);
                           } else {
                              String var14 = this.normalizeText(mc.gui.screen().getTitle().getString());
                              this.updateChoice(var14);
                              boolean var4 = var14.contains(CHOICE_SERVERA2);
                              boolean var5 = this.isReallyWorld();
                              Item var6 = var5 ? Items.TNT : Items.CRAFTING_TABLE;
                              String var7 = var5 ? GRIF_VYZHIVANIE_13 : GRIF_VYZHIVANIE_14;
                              String var8 = String.valueOf(this.getDelaySetting().getValue().intValue());

                              for (Slot var10 : var2.slots) {
                                 if (var10.container != mc.player.getInventory() && var10.hasItem()) {
                                    if (var4 && var10.getItem().is(var6)) {
                                       this.clickSlot(var10.index);
                                       this.stopwatch.reset();
                                       return;
                                    }

                                    String var11 = this.normalizeText(var10.getItem().getHoverName().getString());
                                    if (var11.contains(var7)) {
                                       this.clickSlot(var10.index);
                                       this.stopwatch.reset();
                                       return;
                                    }

                                    if (!var5 && !this.enabled8 && var11.contains(SLEDUYUSCHAYA_STRANITSA2)) {
                                       this.clickSlot(var10.index);
                                       this.stopwatch.reset();
                                       return;
                                    }

                                    Matcher var12 = pattern.matcher(var11);
                                    if (this.enabled8 && var12.find() && var12.group(1).equals(var8)) {
                                       this.start();
                                       this.clickSlotTwice(var10.index);
                                       this.stopwatch.reset();
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.disable();
         }
      }
   }

   public boolean joinServer(AutoJoiner.AutoJoinTarget var1) {
      if (mc.player == null || mc.player.connection == null) {
         return false;
      }

      if (!this.startJoin(var1)) {
         return false;
      }

      this.enabled6 = true;
      this.level3 = mc.level;
      mc.player.connection.sendCommand(HUB2);
      return true;
   }

   public enum TeamMode {
      SOLO("соло", "solo"),
      DUO("дуо", "duo"),
      TRIO("трио", "trio"),
      CLAN("клан", "clan");

      public final String[] texts;

      TeamMode(String... var3) {
         this.texts = var3;
      }

      public boolean matchesKeyword(String var1) {
         for (String var5 : this.texts) {
            if (var1.contains(var5)) {
               return true;
            }
         }

         return false;
      }

      public static AutoJoiner.TeamMode findTeamMode(String var0) {
         for (AutoJoiner.TeamMode var4 : values()) {
            if (var4.matchesKeyword(var0)) {
               return var4;
            }
         }

         return null;
      }
   }

   public record AutoJoinTarget(AutoJoiner.TeamMode category, int number) {
   }

   private enum AutoJoinerServer {
      REALLY_WORLD,
      HOLY_WORLD;
   }

   private enum AutoJoinerPhase {
      IDLE,
      WAITING_FOR_HUB,
      SELECT_LIGHT,
      SELECT_CATEGORY,
      SELECT_SERVER,
      COMPLETE;
   }

   private enum JoinBlockReason {
      BUSY,
      FULL,
      COOLDOWN;
   }
}
