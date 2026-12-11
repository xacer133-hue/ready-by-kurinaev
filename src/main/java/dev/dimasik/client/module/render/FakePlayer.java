package dev.dimasik.client.module.render;

import com.mojang.authlib.GameProfile;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;

public final class FakePlayer extends Module {
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{
      EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
   };
   private final Map<String, RemotePlayer> map = new LinkedHashMap<>();
   private final EventListener<PlayerTickEvent> eventListener = this::onTick;
   private ClientLevel level;
   private boolean enabled3;
   private int count = 1;
   private static int count2 = -1;
   private static final String FAKEPLAYER = "FakePlayer";
   private static final String SOZDAET_I_NASTRAIVAET = "Создаёт и настраивает несколько фейковых игроков";
   private static final String ZA_Z0_9 = "[^A-Za-z0-9_]";

   private String nextName() {
      String var1;
      do {
         var1 = this.count++ + "";
      } while (this.getByName(var1) != null);

      return var1;
   }

   public boolean addItem(String var1, ItemStack var2) {
      RemotePlayer var3 = this.getByName(var1);
      return var3 != null && var2 != null && !var2.isEmpty() ? var3.addItem(var2.copy()) : false;
   }

   @Override
   public void onEnable() {
      if (!this.enabled3 && this.map.isEmpty() && mc.player != null && mc.level != null) {
         this.createFakePlayer(this.nextName());
      }

      this.enabled3 = false;
      super.onEnable();
   }

   public RemotePlayer getByName(String var1) {
      String var2 = this.normalizeName(var1);
      return var2 == null ? null : this.map.get(var2);
   }

   public RemotePlayer spawn(String var1) {
      if (mc.player != null && mc.level != null) {
         if (!this.isEnabled()) {
            this.enabled3 = true;
            this.enable();
         }

         String var2 = this.sanitizeName(var1);
         if (var2 == null) {
            var2 = this.nextName();
         }

         return this.getByName(var2) != null ? null : this.createFakePlayer(var2);
      } else {
         return null;
      }
   }

   public boolean removeByName(String var1) {
      RemotePlayer var2 = this.getByName(var1);
      if (var2 != null && mc.player != null) {
         this.copyInventory(var2);
         return true;
      } else {
         return false;
      }
   }

   private String sanitizeName(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().replaceAll(ZA_Z0_9, "");
         return var2.isEmpty() ? null : var2.substring(0, Math.min(16, var2.length()));
      } else {
         return null;
      }
   }

   public boolean remove(String var1) {
      String var2 = this.normalizeName(var1);
      if (var2 == null) {
         return false;
      }

      RemotePlayer var3 = this.map.remove(var2);
      if (var3 == null) {
         return false;
      }

      var3.remove(RemovalReason.DISCARDED);
      return true;
   }

   public boolean equipItem(String var1, EquipmentSlot var2, ItemStack var3) {
      RemotePlayer var4 = this.getByName(var1);
      if (var4 != null && var2 != null && var3 != null) {
         var4.setItemSlot(var2, var3.copy());
         return true;
      } else {
         return false;
      }
   }

   public FakePlayer() {
      super(FAKEPLAYER, SOZDAET_I_NASTRAIVAET, Category.RENDER);
   }

   private void onTick(PlayerTickEvent var1) {
      if (!this.map.isEmpty()) {
         if (mc.level != null && this.level == mc.level) {
            this.map.entrySet().removeIf(var0 -> var0.getValue() == null || var0.getValue().isRemoved());
         } else {
            this.removeAll();
         }
      }
   }

   public List<String> getNames() {
      ArrayList var1 = new ArrayList();

      for (RemotePlayer var3 : this.map.values()) {
         var1.add(var3.getGameProfile().name());
      }

      return List.copyOf(var1);
   }

   public int removeAll() {
      int var1 = this.map.size();

      for (RemotePlayer var3 : this.map.values()) {
         if (var3 != null && !var3.isRemoved()) {
            var3.remove(RemovalReason.DISCARDED);
         }
      }

      this.map.clear();
      this.level = null;
      return var1;
   }

   private void copyInventory(RemotePlayer var1) {
      var1.getInventory().replaceWith(mc.player.getInventory());

      for (EquipmentSlot var5 : equipmentSlots) {
         var1.setItemSlot(var5, mc.player.getItemBySlot(var5).copy());
      }
   }

   private String normalizeName(String var1) {
      String var2 = this.sanitizeName(var1);
      return var2 == null ? null : var2.toLowerCase(Locale.ROOT);
   }

   @Override
   public void onDisable() {
      this.removeAll();
      super.onDisable();
   }

   private RemotePlayer createFakePlayer(String var1) {
      UUID var2 = UUID.nameUUIDFromBytes((var1 + "").getBytes(StandardCharsets.UTF_8));
      RemotePlayer var3 = new RemotePlayer(mc.level, new GameProfile(var2, var1));

      while (mc.level.getEntity(count2) != null) {
         count2--;
      }

      var3.setId(count2--);
      var3.snapTo(mc.player.getX(), mc.player.getY(), mc.player.getZ(), mc.player.getYRot(), mc.player.getXRot());
      var3.yHeadRot = mc.player.yHeadRot;
      var3.yBodyRot = mc.player.yBodyRot;
      var3.setHealth(mc.player.getHealth());
      var3.setAbsorptionAmount(mc.player.getAbsorptionAmount());
      this.copyInventory(var3);
      mc.level.addEntity(var3);
      this.map.put(this.normalizeName(var1), var3);
      this.level = mc.level;
      return var3;
   }
}
