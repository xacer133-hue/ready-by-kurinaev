package dev.dimasik.client.module.misc;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.RotationUtil;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public final class AutoAccept extends Module {
   private static final Pattern pattern = Pattern.compile(AutoAccept.TEXT_22);
   private static final Pattern pattern2 = Pattern.compile(AutoAccept.ZA_Z0_9);
   private static final Pattern pattern3 = Pattern.compile(AutoAccept.I_B_NIK);
   private static final long TEXT_12 = 250L;
   private final CheckboxSetting onlyDruzya;
   private int count;
   private boolean enabled3;
   private final EventListener<PacketReceiveEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private static final String AUTOACCEPT = "AutoAccept";
   private static final String AVTOMATICHESKI_PRINIMAET_ZAPROSY = "Автоматически принимает запросы телепортации";
   private static final String ONLY_DRUZYA = "Только друзья";
   private static final String REYDZHOVYY = "Рейджовый";
   private static final String TPACCEPT = "tpaccept";
   private static final String TPACCEPT2 = "tpaccept";
   private static final String TELEPORT = "телепорт";
   private static final String TELEPORT2 = "teleport";
   private static final String PROSIT = "просит";
   private static final String REQUEST = "request";
   private static final String WANT = "want";
   private static final String KHOCHET = "хочет";
   private static final String TEXT_22 = "§.";
   private static final String ZA_Z0_9 = "^([a-zA-Z0-9_]{3,16})\\b";
   private static final String I_B_NIK = "(?i)\\b(?:ник|nick)\\s*:?\\s*([a-zA-Z0-9_]{3,16})\\b";

   private void handlePacket(PacketReceiveEvent var1) {
      if (mc.player != null && mc.getConnection() != null) {
         if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
            String var6 = var2.content().getString();
            String var4 = normalize(var6);
            if (!isTeleportRequest(var4)) {
               return;
            }

            Optional var5 = parseName(var4);
            if (this.onlyDruzya.getValue()) {
               if (var5.isEmpty()) {
                  return;
               }

               if (!DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend((String)var5.get())) {
                  return;
               }
            }

            if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getModeSvapov().matchesOption(REYDZHOVYY)) {
               mc.getConnection().sendCommand(TPACCEPT);
            } else if (!this.enabled3) {
               this.enabled3 = true;
               this.count = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().getTicksOstanovki().getValue().intValue();
            }
         }
      }
   }

   public AutoAccept() {
      super(AUTOACCEPT, AVTOMATICHESKI_PRINIMAET_ZAPROSY, Category.MISC);
      this.onlyDruzya = new CheckboxSetting(ONLY_DRUZYA, false);
      this.count = 0;
      this.eventListener = this::handlePacket;
      this.eventListener2 = this::onTick;
      this.addSettings(this.onlyDruzya);
   }

   private void onTick(PlayerTickEvent var1) {
      if (this.enabled3) {
         KeyMapping[] var2 = new KeyMapping[]{
            mc.options.keyUp,
            mc.options.keyDown,
            mc.options.keyLeft,
            mc.options.keyRight,
            mc.options.keyJump,
            mc.options.keySprint
         };

         for (KeyMapping var6 : var2) {
            var6.setDown(false);
         }

         DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(true);
         if (!RotationUtil.hasMovementInput()) {
            if (this.count > 0) {
               this.count--;
               return;
            }

            mc.getConnection().sendCommand(TPACCEPT2);
            this.enabled3 = false;
            DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getGuiMove().setEnabled3(false);
            if (mc.gui.screen() == null) {
               for (KeyMapping var10 : var2) {
                  var10.setDown(InputConstants.isKeyDown(mc.getWindow(), var10.key.getValue()));
               }
            }
         }
      }
   }

   private static String normalize(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = pattern.matcher(var0).replaceAll("");
      return var1.replace('\n', ' ').trim().toLowerCase(Locale.ROOT);
   }

   private static boolean isTeleportRequest(String var0) {
      boolean var1 = var0.contains(TELEPORT) || var0.contains(TELEPORT2);
      if (!var1) {
         return false;
      } else {
         return !var0.contains(PROSIT) ? false : var0.contains(REQUEST) || var0.contains(WANT) || var0.contains(KHOCHET);
      }
   }

   private static Optional<String> parseName(String var0) {
      Matcher var1 = pattern3.matcher(var0);
      if (var1.find()) {
         return Optional.ofNullable(var1.group(1));
      }

      Matcher var2 = pattern2.matcher(var0);
      return var2.find() ? Optional.ofNullable(var2.group(1)) : Optional.empty();
   }
}
