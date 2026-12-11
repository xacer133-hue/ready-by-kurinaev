package dev.dimasik.client.module.combat;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public final class HitBox extends Module {
   private final SliderSetting sizeX;
   private final SliderSetting sizeY;
   private final CheckboxSetting vidimye;
   private static final String HITBOX = "HitBox";
   private static final String RASSHIRYAET_KHITBOKSY_IGROKOV = "Расширяет хитбоксы игроков по X и Y";
   private static final String SIZE_X = "Размер X";
   private static final float TEXT_12 = 0.25F;
   private static final float TEXT_22 = 0.05F;
   private static final String SIZE_Y = "Размер Y";
   private static final float TEXT_32 = 0.05F;
   private static final String VIDIMYE = "Видимые";

   public AABB getRenderBox(Entity var1, AABB var2) {
      return this.vidimye.getValue() ? var2 : this.expandHitBox(var1, var2);
   }

   public AABB getHitBox(Entity var1, AABB var2) {
      return !this.vidimye.getValue() ? var2 : this.expandHitBox(var1, var2);
   }

   private boolean isValidPlayer(Entity var1) {
      return var1 instanceof Player && var1 != mc.player && var1.isAlive() && !var1.isSpectator();
   }

   private AABB expandHitBox(Entity var1, AABB var2) {
      if (this.isEnabled() && var2 != null && this.isValidPlayer(var1)) {
         double var3 = Math.max(0.0, this.sizeX.getValue().floatValue());
         double var5 = Math.max(0.0, this.sizeY.getValue().floatValue());
         return var3 == 0.0 && var5 == 0.0
            ? var2
            : new AABB(var2.minX - var3, var2.minY - var5, var2.minZ - var3, var2.maxX + var3, var2.maxY + var5, var2.maxZ + var3);
      } else {
         return var2;
      }
   }

   public HitBox() {
      super(HITBOX, RASSHIRYAET_KHITBOKSY_IGROKOV, Category.COMBAT);
      this.sizeX = new SliderSetting(SIZE_X, TEXT_12, 0.0F, 2.0F).setValue4(TEXT_22);
      this.sizeY = new SliderSetting(SIZE_Y, 0.0F, 0.0F, 2.0F).setValue4(TEXT_32);
      this.vidimye = new CheckboxSetting(VIDIMYE, false);
      this.addSettings(this.sizeX, this.sizeY, this.vidimye);
   }
}
