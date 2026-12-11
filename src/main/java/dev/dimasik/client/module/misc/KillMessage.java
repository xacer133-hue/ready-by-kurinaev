package dev.dimasik.client.module.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.HealthHelper;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.InteractEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class KillMessage extends Module {
   private static final long TEXT_32 = 3000L;
   private final CheckboxSetting pisatGlobal;
   private final CheckboxSetting soobscheniyaUbiystv;
   private final CheckboxSetting soobscheniyaTotema;
   private final List<String> textList;
   private final List<String> textList2;
   private final List<KillMessage.KillMessageEntry> killMessageEntryList;
   public LivingEntity entity2;
   private final EventListener<InteractEvent> eventListener;
   private final EventListener<PacketReceiveEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private static final String KILLMESSAGE = "KillMessage";
   private static final String PISHET_KASTOMNYE_SOOBSCHENIYA = "Пишет кастомные сообщения после убийства и сноса тотема";
   private static final String PISAT_GLOBAL = "Писать в глобал";
   private static final String SOOBSCHENIYA_UBIYSTV = "Сообщения убийств";
   private static final String SOOBSCHENIYA_TOTEMA = "Сообщения тотема";
   private static final long TEXT_42 = 300L;
   private static final String TEXT_5 = "!";
   private static final String TEXT_6 = "!";
   private static final String NAME = "{name}";
   private static final String NICK = "{nick}";
   private static final String NAME2 = "%name%";
   private static final String NAME3 = "{name}";
   private static final String NICK2 = "{nick}";
   private static final String NAME4 = "%name%";
   private static final String SETTINGS6 = "Settings";
   private static final String SETTINGS22 = "Settings";
   private static final String KILLMESSAGES = "KillMessages";
   private static final String TOTEMMESSAGES = "TotemMessages";
   private static final String SETTINGS32 = "Settings";
   private static final String SETTINGS4 = "Settings";
   private static final String SETTINGS5 = "Settings";
   private static final String KILLMESSAGES2 = "KillMessages";
   private static final String KILLMESSAGES3 = "KillMessages";
   private static final String KILLMESSAGES4 = "KillMessages";
   private static final String TOTEMMESSAGES2 = "TotemMessages";
   private static final String TOTEMMESSAGES3 = "TotemMessages";
   private static final String TOTEMMESSAGES4 = "TotemMessages";

   private boolean containsName(String var1) {
      return var1.contains(NAME) || var1.contains(NICK) || var1.contains(NAME2);
   }

   public boolean removeMessage(int var1) {
      if (var1 >= 0 && var1 < this.textList2.size()) {
         this.textList2.remove(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean removeMessage2(int var1) {
      if (var1 >= 0 && var1 < this.textList.size()) {
         this.textList.remove(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean removeMessageByName(String var1) {
      return this.textList2.removeIf(var1x -> var1x.equalsIgnoreCase(var1.trim()));
   }

   private String replaceName(String var1, String var2) {
      return var1.replace(NAME3, var2).replace(NICK2, var2).replace(NAME4, var2);
   }

   @Generated
   public List<String> getTextList2() {
      return this.textList2;
   }

   public KillMessage() {
      super(KILLMESSAGE, PISHET_KASTOMNYE_SOOBSCHENIYA, Category.MISC);
      this.pisatGlobal = new CheckboxSetting(PISAT_GLOBAL, true);
      this.soobscheniyaUbiystv = new CheckboxSetting(SOOBSCHENIYA_UBIYSTV, true);
      this.soobscheniyaTotema = new CheckboxSetting(SOOBSCHENIYA_TOTEMA, true);
      this.textList = new ArrayList<>();
      this.textList2 = new ArrayList<>();
      this.killMessageEntryList = new ArrayList<>();
      this.eventListener = this::onInteract;
      this.eventListener2 = this::onPacket;
      this.eventListener3 = this::tick;
      this.addSettings(this.pisatGlobal, this.soobscheniyaUbiystv, this.soobscheniyaTotema);
   }

   public boolean removeByText(String var1) {
      return this.textList.removeIf(var1x -> var1x.equalsIgnoreCase(var1.trim()));
   }

   @Generated
   public CheckboxSetting getSoobscheniyaUbiystv() {
      return this.soobscheniyaUbiystv;
   }

   @Generated
   public CheckboxSetting getPisatGlobal() {
      return this.pisatGlobal;
   }

   @Override
   public void onDisable() {
      this.killMessageEntryList.clear();
   }

   private void addKillMessage(LivingEntity var1) {
      KillMessage.KillMessageEntry var2 = this.findEntry(var1);
      if (var2 != null && var2.enabled && !var2.enabled2) {
         var2.enabled2 = true;
         if (!this.textList.isEmpty()) {
            String var3 = this.randomMessage(this.textList);
            String var4 = var1.getName().getString();
            ChatUtil.sendClientMessage(this.formatMessage(this.formatMessage(var3, var4)));
         }
      }
   }

   @Generated
   public CheckboxSetting getSoobscheniyaTotema() {
      return this.soobscheniyaTotema;
   }

   @Generated
   public List<String> getTextList() {
      return this.textList;
   }

   public boolean addMessage(String var1) {
      String var2 = this.normalizeName(var1);
      return var2 != null && !this.textList.contains(var2) ? this.textList.add(var2) : false;
   }

   private String formatMessage(String var1, String var2) {
      String var3 = this.replaceName(var1, var2);
      return this.containsName(var1) ? var3 : var2 + var3;
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.level != null && mc.player != null) {
         try {
            Aura var2 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
            if (var2 != null && var2.isEnabled() && var2.getEntity() instanceof Player var3 && var3.isAlive()) {
               this.trackKill(var3, false);
            }
         } catch (Throwable var7) {
         }

         Aura var8 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
         if (var8.isEnabled() && var8.getEntity() != null && var8.getEntity() != this.entity2) {
            this.entity2 = var8.getEntity();
         }

         Iterator var9 = this.killMessageEntryList.iterator();

         while (var9.hasNext()) {
            KillMessage.KillMessageEntry var10 = (KillMessage.KillMessageEntry)var9.next();
            if (!var10.isActive()) {
               var9.remove();
            } else {
               LivingEntity var5 = var10.entity;
               boolean var6 = mc.level.getEntity(var5.getId()) == null;
               if ((var5.getHealth() <= 0.0F || !var5.isAlive() || var6) && var10.enabled && !var10.enabled2) {
                  if (this.soobscheniyaUbiystv.getValue()) {
                     this.addKillMessage(var5);
                  }

                  var10.enabled2 = true;
                  var10.setTime(TEXT_42);
               }
            }
         }

         this.killMessageEntryList.removeIf(var0 -> !var0.isActive());
      } else {
         this.killMessageEntryList.clear();
      }
   }

   private KillMessage.KillMessageEntry findEntry(LivingEntity var1) {
      if (var1 == null) {
         return null;
      }

      for (KillMessage.KillMessageEntry var3 : this.killMessageEntryList) {
         if (var3.entity.getId() == var1.getId()) {
            return var3;
         }
      }

      return null;
   }

   @Generated
   public EventListener<PlayerTickEvent> getEventListener3() {
      return this.eventListener3;
   }

   private void trackKill(LivingEntity var1, boolean var2) {
      if (var1 != null && var1 != mc.player && var1 instanceof Player) {
         for (KillMessage.KillMessageEntry var4 : this.killMessageEntryList) {
            if (var4.entity.getId() == var1.getId()) {
               var4.setTarget(var1);
               if (var2) {
                  var4.trigger();
               }

               return;
            }
         }

         if (var2) {
            this.killMessageEntryList.clear();
            KillMessage.KillMessageEntry var5 = new KillMessage.KillMessageEntry(var1);
            var5.trigger();
            this.killMessageEntryList.add(var5);
         }
      }
   }

   public void clear() {
      this.textList.clear();
   }

   private String normalizeName(String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.trim();
      return var2.isEmpty() ? null : var2;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = super.toJson();
      JsonObject var2 = var1.has(SETTINGS6) ? var1.getAsJsonObject(SETTINGS22) : new JsonObject();
      JsonArray var3 = new JsonArray();

      for (String var5 : this.textList) {
         var3.add(var5);
      }

      var2.add(KILLMESSAGES, var3);
      JsonArray var7 = new JsonArray();

      for (String var6 : this.textList2) {
         var7.add(var6);
      }

      var2.add(TOTEMMESSAGES, var7);
      var1.add(SETTINGS32, var2);
      return var1;
   }

   @Generated
   public LivingEntity getEntity2() {
      return this.entity2;
   }

   private boolean isEntryEnabled(LivingEntity var1) {
      KillMessage.KillMessageEntry var2 = this.findEntry(var1);
      return var2 != null && var2.isActive() && var2.enabled;
   }

   private void onKill(LivingEntity var1) {
      KillMessage.KillMessageEntry var2 = this.findEntry(var1);
      if (var2 != null && var2.enabled) {
         if (!this.textList2.isEmpty()) {
            String var3 = this.randomMessage(this.textList2);
            String var4 = var1.getName().getString();
            ChatUtil.sendClientMessage(this.formatMessage(this.formatMessage(var3, var4)));
         }
      }
   }

   private String randomMessage(List<String> var1) {
      return (String)var1.get(ThreadLocalRandom.current().nextInt(var1.size()));
   }

   @Override
   public void fromJson(JsonObject var1) {
      super.fromJson(var1);
      if (var1 != null && var1.has(SETTINGS4)) {
         JsonObject var2 = var1.getAsJsonObject(SETTINGS5);
         this.textList.clear();
         this.textList2.clear();
         if (var2.has(KILLMESSAGES2) && var2.get(KILLMESSAGES3).isJsonArray()) {
            for (JsonElement var4 : var2.getAsJsonArray(KILLMESSAGES4)) {
               if (var4.isJsonPrimitive()) {
                  this.addMessage(var4.getAsString());
               }
            }
         }

         if (var2.has(TOTEMMESSAGES2) && var2.get(TOTEMMESSAGES3).isJsonArray()) {
            for (JsonElement var6 : var2.getAsJsonArray(TOTEMMESSAGES4)) {
               if (var6.isJsonPrimitive()) {
                  this.addPattern(var6.getAsString());
               }
            }
         }
      }
   }

   private void onInteract(InteractEvent var1) {
      if (this.isEnabled() && var1.getInteractPhase() == InteractEvent.InteractPhase.POST && var1.getPlayer() == mc.player) {
         if (var1.getEntity() instanceof LivingEntity var2 && var2.isAlive()) {
            if (var2 instanceof Player) {
               this.trackKill(var2, true);
            }
         }
      }
   }

   @Generated
   public EventListener<PacketReceiveEvent> getEventListener2() {
      return this.eventListener2;
   }

   @Generated
   public List<KillMessage.KillMessageEntry> getKillMessageEntryList() {
      return this.killMessageEntryList;
   }

   private void onPacket(PacketReceiveEvent var1) {
      if (this.isEnabled() && mc.level != null) {
         if (var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
            if (var2.getEntity(mc.level) instanceof Player var4 && var4 != mc.player) {
               if (this.isEntryEnabled(var4)) {
                  Aura var5 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura();
                  if (var2.getEventId() == 35) {
                     if (!this.soobscheniyaTotema.getValue()) {
                        return;
                     }

                     mc.execute(() -> this.onKill(var4));
                  } else if (this.entity2 != null && HealthHelper.getEntityHealth(this.entity2) <= 0.0F && !this.entity2.isAlive()) {
                     if (!this.soobscheniyaUbiystv.getValue()) {
                        return;
                     }

                     mc.execute(() -> this.addKillMessage(var4));
                  }
               }
            }
         }
      }
   }

   public void clear2() {
      this.textList2.clear();
   }

   @Generated
   public EventListener<InteractEvent> getEventListener() {
      return this.eventListener;
   }

   public boolean addPattern(String var1) {
      String var2 = this.normalizeName(var1);
      return var2 != null && !this.textList2.contains(var2) ? this.textList2.add(var2) : false;
   }

   private String formatMessage(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim();
         if (!this.pisatGlobal.getValue()) {
            return var2.startsWith(TEXT_6) ? var2.substring(1).trim() : var2;
         } else {
            return var2.startsWith(TEXT_5) ? var2 : var2 + "";
         }
      } else {
         return var1;
      }
   }

   private static final class KillMessageEntry {
      public LivingEntity entity;
      public long time;
      public long time2;
      public boolean enabled;
      public boolean enabled2;
      public static final long TEXT_1 = 3000L;
      public static final long TEXT_2 = 3000L;

      public void setTime(long var1) {
         this.time2 = var1;
         this.time = System.currentTimeMillis();
      }

      public boolean isActive() {
         return this.entity != null && System.currentTimeMillis() - this.time < this.time2;
      }

      public void trigger() {
         this.enabled = true;
         this.time = System.currentTimeMillis();
      }

      public void setTarget(LivingEntity var1) {
         this.entity = var1;
         this.time = System.currentTimeMillis();
         this.time2 = TEXT_2;
         if (var1.getHealth() > 0.0F) {
            this.enabled2 = false;
         }
      }

      public KillMessageEntry(LivingEntity var1) {
         this.time2 = TEXT_1;
         this.setTarget(var1);
      }
   }
}
