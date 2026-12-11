package dev.dimasik.client.module.render;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.BooleanSetting;
import dev.dimasik.client.system.EntityRenderEvent;
import dev.dimasik.client.system.EntityEspEvent;
import dev.dimasik.client.system.EntityEspSurfaceRenderer;
import dev.dimasik.client.system.EntityEspOverlay;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.EntityEspStyle;
import dev.dimasik.client.ui.screen.ClickGuiScreen;
import java.util.List;
import lombok.Generated;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

public class EntityEspModule extends Module {
   private final EntityEspStyle entityEspStyle;
   private final EntityEspStyle entityEspStyle2;
   private final EntityEspStyle entityEspStyle3;
   private final EntityEspStyle entityEspStyle4;
   private final EntityEspStyle entityEspStyle5;
   private final EntityEspStyle entityEspStyle6;
   private final List<EntityEspStyle> entityEspStyleList;
   private final EntityEspOverlay entityEspOverlay;
   private final EntityEspSurfaceRenderer renderer;
   private final BooleanSetting otkrytSettings;
   private final EventListener<Render2DEvent> eventListener;
   private final EventListener<EntityEspEvent> eventListener2;
   private final EventListener<EntityRenderEvent> eventListener3;
   private static final String ENTITYESPMODULE = "EntityEspModule";
   private static final String PODSVECHIVAET_VYBRANNYE_SUSCHNOSTI = "Подсвечивает выбранные сущности";
   private static final String SELF = "Себя";
   private static final String PLAYERS_SELF = "players_self";
   private static final String FRIENDS = "Друзей";
   private static final String PLAYERS_FRIENDS = "players_friends";
   private static final String IGROKOV = "Игроков";
   private static final String PLAYERS_ALL = "players_all";
   private static final String MOBS = "Мобы";
   private static final String MOBS2 = "mobs";
   private static final String ZHITELI = "Жители";
   private static final String VILLAGERS = "villagers";
   private static final String ITEMS = "Предметы";
   private static final String ITEMS2 = "items";
   private static final String OTKRYT_SETTINGS = "Открыть настройки";
   private static final String CATEGORIES = "Categories";
   private static final String CATEGORIES2 = "Categories";

   private void openEditor() {
      if (mc.player != null && mc.level != null) {
         if (mc.gui.screen() instanceof ClickGuiScreen var1) {
            var1.openEntityEsp1Editor(this);
         }
      }
   }

   @Generated
   public EventListener<EntityRenderEvent> getEventListener3() {
      return this.eventListener3;
   }

   @Generated
   public EntityEspStyle getEntityEspStyle4() {
      return this.entityEspStyle4;
   }

   @Generated
   public EntityEspSurfaceRenderer getRenderer() {
      return this.renderer;
   }

   @Generated
   public List<EntityEspStyle> getEntityEspStyleList() {
      return this.entityEspStyleList;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = super.toJson();
      JsonObject var2 = new JsonObject();

      for (EntityEspStyle var4 : this.entityEspStyleList) {
         var2.add(var4.getText2(), var4.serialize());
      }

      var1.add(CATEGORIES, var2);
      return var1;
   }

   @Generated
   public EntityEspStyle getEntityEspStyle2() {
      return this.entityEspStyle2;
   }

   @Generated
   public BooleanSetting getOtkrytSettings() {
      return this.otkrytSettings;
   }

   @Generated
   public EntityEspStyle getEntityEspStyle() {
      return this.entityEspStyle;
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      if (var1 != null) {
         JsonElement var2 = var1.get(CATEGORIES2);
         if (var2 != null && var2.isJsonObject()) {
            for (EntityEspStyle var4 : this.entityEspStyleList) {
               JsonElement var5 = var2.getAsJsonObject().get(var4.getText2());
               if (var5 != null && var5.isJsonObject()) {
                  var4.loadConfig(var5.getAsJsonObject());
               }
            }
         }
      }
   }

   @Generated
   public EventListener<EntityEspEvent> getEventListener2() {
      return this.eventListener2;
   }

   @Generated
   public EntityEspStyle getEntityEspStyle3() {
      return this.entityEspStyle3;
   }

   @Generated
   public EntityEspStyle getEntityEspStyle5() {
      return this.entityEspStyle5;
   }

   public void onRender2D(Render2DEvent var1) {
      this.entityEspOverlay.onRender(var1);
   }

   @Generated
   public EventListener<Render2DEvent> getEventListener() {
      return this.eventListener;
   }

   private EntityEspStyle getStyleFor(Entity var1) {
      if (var1 == mc.player) {
         return this.entityEspStyle;
      } else if (var1 instanceof Player var2) {
         return DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var2.getGameProfile().name()) ? this.entityEspStyle2 : this.entityEspStyle3;
      } else if (var1 instanceof Villager) {
         return this.entityEspStyle5;
      } else if (var1 instanceof ItemEntity) {
         return this.entityEspStyle6;
      } else {
         return var1 instanceof LivingEntity ? this.entityEspStyle4 : null;
      }
   }

   @Generated
   public EntityEspOverlay getEntityEspOverlay() {
      return this.entityEspOverlay;
   }

   public EntityEspModule() {
      super(ENTITYESPMODULE, PODSVECHIVAET_VYBRANNYE_SUSCHNOSTI, Category.RENDER);
      this.entityEspStyle = new EntityEspStyle(SELF, PLAYERS_SELF, EntityEspStyle.EspEntityKind.PLAYER, false);
      this.entityEspStyle2 = new EntityEspStyle(FRIENDS, PLAYERS_FRIENDS, EntityEspStyle.EspEntityKind.PLAYER, true);
      this.entityEspStyle3 = new EntityEspStyle(IGROKOV, PLAYERS_ALL, EntityEspStyle.EspEntityKind.PLAYER, true);
      this.entityEspStyle4 = new EntityEspStyle(MOBS, MOBS2, EntityEspStyle.EspEntityKind.LIVING, false);
      this.entityEspStyle5 = new EntityEspStyle(ZHITELI, VILLAGERS, EntityEspStyle.EspEntityKind.LIVING, false);
      this.entityEspStyle6 = new EntityEspStyle(ITEMS, ITEMS2, EntityEspStyle.EspEntityKind.ITEM, true);
      this.entityEspStyleList = List.of(this.entityEspStyle, this.entityEspStyle2, this.entityEspStyle3, this.entityEspStyle4, this.entityEspStyle5, this.entityEspStyle6);
      this.entityEspOverlay = new EntityEspOverlay(this::getStyleFor);
      this.renderer = new EntityEspSurfaceRenderer(this::getStyleFor, this::getEntityEspStyleList);
      this.otkrytSettings = new BooleanSetting(OTKRYT_SETTINGS).setRunnable(this::openEditor).disable();
      this.eventListener = new EventListener<Render2DEvent>() {
         @Override
         public int getDefaultPitch() {
            return -60;
         }

         public void onAimTarget(Render2DEvent var1) {
            EntityEspModule.this.onRender2D(var1);
         }
      };
      this.eventListener2 = this::onEntityEsp;
      this.eventListener3 = this.renderer::render;
      this.addSettings(this.otkrytSettings);
   }

   public void onEntityEsp(EntityEspEvent var1) {
      var1.setEnabled(true);
   }

   @Generated
   public EntityEspStyle getEntityEspStyle6() {
      return this.entityEspStyle6;
   }
}
