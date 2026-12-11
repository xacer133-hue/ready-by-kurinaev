package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.InventorySlots;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public class AutoTool extends Module {
   private final MultiChoiceSetting mode;
   private int count;
   private int count2;
   private final EventListener<PlayerTickEvent> eventListener;
   private static final String AUTOTOOL = "AutoTool";
   private static final String AVTOMATICHESKI_BERET_RUKU = "Автоматически берет в руку лучший инструмент для ломания блока";
   private static final String MODE = "Режим";
   private static final String NORMAL = "Обычный";
   private static final String SKRYTYY = "Скрытый";
   private static final String NORMAL2 = "Обычный";

   public void onTick(PlayerTickEvent var1) {
      if (this.tick()) {
         if (this.mode.matchesOption(NORMAL2)) {
            this.restoreSlot();
         }
      }
   }

   public AutoTool() {
      super(AUTOTOOL, AVTOMATICHESKI_BERET_RUKU, Category.MISC);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(NORMAL), new ModuleOption(SKRYTYY));
      this.count = -1;
      this.count2 = -1;
      this.eventListener = this::onTick;
      this.addSettings(this.mode);
   }

   private void restoreSlot() {
      mc.player.getInventory().setSelectedSlot(this.count);
      this.count = -1;
   }

   private boolean tick() {
      if (mc.options.keyAttack.isDown()) {
         if (mc.hitResult instanceof BlockHitResult var1 && var1.getType().equals(Type.BLOCK)) {
            this.count = InventorySlots.findBestTool(mc.level.getBlockState(var1.getBlockPos()));
            if (this.count2 == -1) {
               this.count2 = mc.player.getInventory().selected;
            }
         }
      } else if (this.count2 != -1) {
         this.count = this.count2;
         this.count2 = -1;
      }

      return this.count >= 0;
   }
}
