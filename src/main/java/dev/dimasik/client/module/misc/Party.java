package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ModeSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.PartyMarkerRenderer;
import dev.dimasik.client.system.ThemeColor;
import dev.dimasik.client.system.IrcPartyManager;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class Party extends Module {
   private final IntegerSetting postavitMetku;
   private final IntegerSetting ubratSvoyuMetku;
   private final ModeSetting nameMetki;
   private final SliderSetting timeMetkiSek;
   private final PartyMarkerRenderer renderer;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<WorldRenderEvent> eventListener2;
   private final EventListener<Render2DEvent> eventListener3;
   private static final String PARTY = "Party";
   private static final String OBSCHIE_SVETYASCHIESYA_METKI = "Общие светящиеся метки для участников IRC-группы";
   private static final String POSTAVIT_METKU = "Поставить метку";
   private static final String UBRAT_SVOYU_METKU = "Убрать свою метку";
   private static final String NAME_METKI = "Название метки";
   private static final String METKA = "Метка";
   private static final String TIME_METKI_SEK = "Время метки (сек)";
   private static final float TEXT_14 = 60.0F;
   private static final float TEXT_22 = 15.0F;
   private static final float TEXT_32 = 180.0F;
   private static final float TEXT_42 = 5.0F;
   private static final String METKA_NE_OTPRAVLENA = "Метка не отправлена: вы не состоите в .party.";
   private static final double TEXT_5 = 256.0;
   private static final double TEXT_6 = 256.0;
   private static final double TEXT_7 = 65536.0;
   private static final double TEXT_8 = 0.035;
   private static final double TEXT_9 = 0.035;
   private static final double TEXT_10 = 0.035;
   private static final double TEXT_11 = 0.035;
   private static final long TEXT_12 = 32L;
   private static final String METKA2 = "Метка";
   private static final float TEXT_13 = 1000.0F;
   private static final String METKA_NE_OTPRAVLENA2 = "Метка не отправлена: данные игрока или группы ещё не готовы.";

   public void render() {
      this.renderer.cleanup();
   }

   public Party() {
      super(PARTY, OBSCHIE_SVETYASCHIESYA_METKI, Category.MISC);
      this.postavitMetku = new IntegerSetting(POSTAVIT_METKU);
      this.ubratSvoyuMetku = new IntegerSetting(UBRAT_SVOYU_METKU);
      this.nameMetki = new ModeSetting(NAME_METKI, METKA);
      this.timeMetkiSek = new SliderSetting(TIME_METKI_SEK, TEXT_14, TEXT_22, TEXT_32).setValue4(TEXT_42);
      this.renderer = new PartyMarkerRenderer();
      this.eventListener = this::onKeyInput;
      this.eventListener2 = var1 -> this.renderer.render(var1, ThemeManager.getThemeColor2(ThemeColor.MAIN));
      this.eventListener3 = var1 -> this.renderer.renderMarkers(ThemeManager.getThemeColor2(ThemeColor.MAIN), var1.getGraphics());
      this.addSettings(this.postavitMetku, this.ubratSvoyuMetku, this.nameMetki, this.timeMetkiSek);
   }

   private void onKeyInput(KeyInputEvent var1) {
      if (mc.gui.screen() == null && mc.player != null && mc.level != null && var1.getCount2() == 1) {
         if (this.ubratSvoyuMetku.getValue() >= 0 && var1.getCount() == this.ubratSvoyuMetku.getValue()) {
            IrcPartyManager.getManager().tick();
         } else if (this.postavitMetku.getValue() >= 0 && var1.getCount() == this.postavitMetku.getValue()) {
            IrcPartyManager var2 = IrcPartyManager.getManager();
            if (!var2.hasParty()) {
               ChatUtil.sendChatMessage(METKA_NE_OTPRAVLENA);
            } else {
               long var3 = var2.getPartyAge();
               if (var3 > 0L) {
                  ChatUtil.sendChatMessage(var3 + "");
               } else {
                  HitResult var5 = mc.player.pick(TEXT_5, 1.0F, false);
                  Vec3 var6 = mc.player.getEyePosition();
                  Vec3 var7 = mc.player.getViewVector(1.0F).scale(TEXT_6);
                  double var8 = var5.getType() == Type.BLOCK ? var6.distanceToSqr(var5.getLocation()) : TEXT_7;
                  EntityHitResult var10 = ProjectileUtil.getEntityHitResult(
                     mc.player,
                     var6,
                     var6.add(var7),
                     mc.player.getBoundingBox().expandTowards(var7).inflate(1.0),
                     var0 -> var0 instanceof LivingEntity var1x && var1x.isAlive() && !var0.isSpectator(),
                     var8
                  );
                  Vec3 var11 = mc.player.position().add(0.0, TEXT_8, 0.0);
                  if (var5 instanceof BlockHitResult var12 && var5.getType() == Type.BLOCK) {
                     var11 = var12.getLocation()
                        .add(var12.getDirection().getStepX() * TEXT_9, var12.getDirection().getStepY() * TEXT_10, var12.getDirection().getStepZ() * TEXT_11);
                  }

                  StringBuilder var17 = new StringBuilder();
                  this.nameMetki.getValue().strip().codePoints().filter(var0 -> !Character.isISOControl(var0) && var0 != 167).limit(TEXT_12).forEach(var1x -> {
                     if (var17.length() + Character.charCount(var1x) <= 32) {
                        var17.appendCodePoint(var1x);
                     }
                  });
                  if (var17.isEmpty()) {
                     var17.append(METKA2);
                  }

                  int var13 = Math.round(this.timeMetkiSek.getValue() * TEXT_13);
                  boolean var14 = var10 != null && var10.getEntity() instanceof LivingEntity var15
                     ? var2.sendDamage(var17.toString(), var15, var13)
                     : var2.sendPosition(var17.toString(), var11.x, var11.y, var11.z, var13);
                  if (!var14) {
                     ChatUtil.sendChatMessage(METKA_NE_OTPRAVLENA2);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.renderer.cleanup();
   }
}
