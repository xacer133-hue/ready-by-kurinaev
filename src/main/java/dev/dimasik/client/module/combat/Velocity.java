package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;

public class Velocity extends Module {
   private final ItemListSetting rabotat;
   private final EventListener<PacketReceiveEvent> eventListener;
   private static final String VELOCITY = "Velocity";
   private static final String OTKLYUCHAET_OTKIDYVANIE = "Отключает откидывание";
   private static final String RABOTAT = "Работать";
   private static final String ELYTRA = "Элитра";
   private static final String ZEMLYA = "Земля";
   private static final String WATER = "Вода";
   private static final String ELYTRA2 = "Элитра";
   private static final String WATER2 = "Вода";
   private static final String ZEMLYA2 = "Земля";

   public void onPacket(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSetEntityMotionPacket var2 && this.shouldModify() && var2.id() == mc.player.getId()) {
         var1.setEnabled(true);
      }
   }

   public Velocity() {
      super(VELOCITY, OTKLYUCHAET_OTKIDYVANIE, Category.COMBAT);
      this.rabotat = new ItemListSetting(RABOTAT, new ModuleOption(ELYTRA), new ModuleOption(ZEMLYA), new ModuleOption(WATER));
      this.eventListener = this::onPacket;
      this.addSettings(this.rabotat);
   }

   private boolean shouldModify() {
      boolean var1 = mc.player.isFallFlying() && this.rabotat.isOptionEnabled(ELYTRA2);
      boolean var2 = mc.player.isInWater() && this.rabotat.isOptionEnabled(WATER2);
      return var1 || var2 || this.rabotat.isOptionEnabled(ZEMLYA2);
   }
}
