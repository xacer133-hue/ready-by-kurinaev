package dev.dimasik.client.module.render;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.system.EntityRenderEvent;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.EventListener;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;

public class SeeInvisible extends Module {
   private final MultiChoiceSetting mode;
   private final EventListener<EntityRenderEvent> eventListener;
   private static final String SEEINVISIBLE = "SeeInvisible";
   private static final String POKAZYVAET_NEVIDIMYKH_SUSCHNOSTEY = "Показывает невидимых сущностей";
   private static final String MODE = "Режим";
   private static final String PROZRACHNYY = "Прозрачный";
   private static final String NEPROZRACHNYY = "Непрозрачный";
   private static final String NEPROZRACHNYY2 = "Непрозрачный";

   public SeeInvisible() {
      super(SEEINVISIBLE, POKAZYVAET_NEVIDIMYKH_SUSCHNOSTEY, Category.RENDER);
      this.mode = new MultiChoiceSetting(MODE, new ModuleOption(PROZRACHNYY), new ModuleOption(NEPROZRACHNYY));
      this.eventListener = this::onEntityRender;
      this.addSettings(this.mode);
   }

   private void onEntityRender(EntityRenderEvent var1) {
      if (this.isEnabled() && mc.player != null && mc.level != null) {
         if (var1.getEntity() instanceof LivingEntity var3 && var3 != mc.player && var3.isInvisible()) {
            if (var1.getEntityRenderState() instanceof LivingEntityRenderState var4) {
               if (this.mode.matchesOption(NEPROZRACHNYY2)) {
                  var4.isInvisible = false;
                  var4.isInvisibleToPlayer = false;
               } else {
                  var4.isInvisible = true;
                  var4.isInvisibleToPlayer = false;
               }
            }
         }
      }
   }
}
