package dev.dimasik.client.module.misc;

import com.mojang.authlib.GameProfile;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.Stopwatch;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;

public final class AutoDuel extends Module {
   private static final Pattern pattern = Pattern.compile(AutoDuel.W_3_16);
   private final MultiChoiceSetting mode;
   private final IntegerSetting klavishaOtklyucheniya;
   private final List<String> textList;
   private final Stopwatch stopwatch;
   private int count;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<KeyInputEvent> eventListener3;
   private static final String AUTODUEL = "AutoDuel";
   private static final String AVTOMATICHESKI_OTPRAVLYAET_VYZOV = "Автоматически отправляет вызов на дуэль игрокам";
   private static final String MODE = "Режим";
   private static final String BALL = "Ball";
   private static final String SHIELD = "Shield";
   private static final String SPIKES = "Spikes";
   private static final String NETHERITE = "Netherite";
   private static final String CHEATPARADISE = "CheatParadise";
   private static final String BOW = "Bow";
   private static final String CLASSIC = "Classic";
   private static final String TOTEMS = "Totems";
   private static final String NODEBUFF = "NoDebuff";
   private static final String KLAVISHA_OTKLYUCHENIYA = "Клавиша отключения";
   private static final long TEXT_12 = 800L;
   private static final long TEXT_22 = 1000L;
   private static final String CHOICE_NABORA_1 = "Выбор набора (1/1)";
   private static final long TEXT_32 = 150L;
   private static final String SETTING_POEDINKA = "Настройка поединка";
   private static final long TEXT_42 = 150L;
   private static final String NACHALO = "начало";
   private static final String CHEREZ = "через";
   private static final String SECONDS = "секунд!";
   private static final String W_3_16 = "^\\w{3,16}$";

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
         if (var4.contains(NACHALO) && var4.contains(CHEREZ) && var4.contains(SECONDS) || var4.isEmpty()) {
            this.toggle();
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (mc.player != null && mc.getConnection() != null && mc.gameMode != null) {
         List var2 = mc.getConnection()
            .getOnlinePlayers()
            .stream()
            .map(PlayerInfo::getProfile)
            .<String>map(GameProfile::name)
            .filter(var0 -> pattern.matcher(var0).matches())
            .collect(Collectors.toList());
         if (this.stopwatch.hasElapsed(TEXT_12 * var2.size())) {
            this.textList.clear();
            this.count = 0;
            this.stopwatch.reset();
         }

         if (!var2.isEmpty() && this.stopwatch.hasElapsed(TEXT_22)) {
            if (this.count >= var2.size()) {
               this.count = 0;
            }

            String var3 = (String)var2.get(this.count);
            String var4 = mc.player.getGameProfile().name();
            if (!this.textList.contains(var3) && !var3.equals(var4)) {
               mc.getConnection().sendCommand(var3 + "");
               this.textList.add(var3);
            }

            this.count++;
            this.stopwatch.reset();
         }

         if (mc.player.containerMenu instanceof ChestMenu var6) {
            if (mc.gui.screen() != null) {
               String var8 = mc.gui.screen().getTitle().getString();
               if (var8.contains(CHOICE_NABORA_1)) {
                  if (!this.stopwatch.hasElapsed(TEXT_32)) {
                     return;
                  }

                  AutoDuel.AutoDuelKit var5 = AutoDuel.AutoDuelKit.valueOf(this.mode.getModuleOption().getText());
                  mc.gameMode.handleContainerInput(var6.containerId, var5.ordinal(), 0, ContainerInput.QUICK_MOVE, mc.player);
                  this.stopwatch.reset();
               } else if (var8.contains(SETTING_POEDINKA)) {
                  if (!this.stopwatch.hasElapsed(TEXT_42)) {
                     return;
                  }

                  mc.gameMode.handleContainerInput(var6.containerId, 0, 0, ContainerInput.QUICK_MOVE, mc.player);
                  this.stopwatch.reset();
               }
            }
         }
      }
   }

   public AutoDuel() {
      super(AUTODUEL, AVTOMATICHESKI_OTPRAVLYAET_VYZOV, Category.MISC);
      this.mode = new MultiChoiceSetting(
         MODE,
         new ModuleOption(BALL),
         new ModuleOption(SHIELD),
         new ModuleOption(SPIKES),
         new ModuleOption(NETHERITE),
         new ModuleOption(CHEATPARADISE),
         new ModuleOption(BOW),
         new ModuleOption(CLASSIC),
         new ModuleOption(TOTEMS),
         new ModuleOption(NODEBUFF)
      );
      this.klavishaOtklyucheniya = new IntegerSetting(KLAVISHA_OTKLYUCHENIYA, -1);
      this.textList = new ArrayList<>();
      this.stopwatch = new Stopwatch();
      this.eventListener = this::onTick;
      this.eventListener2 = this::onPacketReceive;
      this.eventListener3 = this::onKeyInput;
      this.addSettings(this.mode, this.klavishaOtklyucheniya);
   }

   @Override
   public void onEnable() {
      this.textList.clear();
      this.count = 0;
      this.stopwatch.reset();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.textList.clear();
      this.count = 0;
      this.stopwatch.reset();
      super.onDisable();
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (this.klavishaOtklyucheniya.getValue() == var1.getCount() && var1.getCount2() == 1) {
         this.toggle();
      }
   }

   public enum AutoDuelKit {
      Shield,
      Spikes,
      Bow,
      Totems,
      NoDebuff,
      Ball,
      Classic,
      CheatParadise,
      Netherite;
   }
}
