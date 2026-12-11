package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.WorldToScreen;
import dev.dimasik.client.system.ItemIconEntry;
import dev.dimasik.client.system.GroundItem;
import dev.dimasik.client.system.RenderContext;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.Render2DEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.RotationRequest;
import dev.dimasik.client.system.HolyWorldBloom;
import dev.dimasik.client.system.Fonts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import org.joml.Vector2f;

public class HolyWorldHelper extends Module {
   private final IntegerSetting shtuchka;
   private final IntegerSetting stan;
   private final IntegerSetting vzryvnayaTrapka;
   private final IntegerSetting trapkaKhorus;
   private final IntegerSetting snezhok;
   private final IntegerSetting backpackShalker;
   private final CheckboxSetting polnayaOstanovka;
   private final CheckboxSetting taymeryEffektov;
   private final Queue<HolyWorldHelper.HolyWorldDrop> queue;
   private final List<GroundItem> groundItemList;
   private final HolyWorldBloom holyWorldBloom;
   private ClientLevel level;
   private HolyWorldHelper.HolyWorldState holyWorldState;
   private Item item;
   private int count;
   private int count2;
   private long time;
   private final EventListener<KeyInputEvent> eventListener;
   private final EventListener<PlayerTickEvent> eventListener2;
   private final EventListener<RotationRequest> eventListener3;
   private final EventListener<PacketReceiveEvent> eventListener4;
   private final EventListener<Render2DEvent> eventListener5;
   private final EventListener<WorldRenderEvent> eventListener6;
   private static final String HOLYWORLD_HELPER = "HolyWorld Helper";
   private static final String POMOSCHNIK_DLYA_SERVERA = "Помощник для сервера HolyWorld";
   private static final String SHTUCHKA = "Штучка";
   private static final String STAN = "Стан";
   private static final String VZRYVNAYA_TRAPKA = "Взрывная трапка";
   private static final String TRAPKA_KHORUS = "Трапка (Хорус)";
   private static final String SNEZHOK = "Снежок";
   private static final String BACKPACK_SHALKER = "Рюкзак (Шалкер)";
   private static final String POLNAYA_OSTANOVKA = "Полная остановка";
   private static final String TAYMERY_EFFEKTOV = "Таймеры эффектов";
   private static final String MINECRAFT_ENTITY_GENERIC = "minecraft:entity.generic.explode";
   private static final long TEXT_110 = 15000L;
   private static final long TEXT_27 = 11000L;
   private static final String MINECRAFT_BLOCK_BEACON = "minecraft:block.beacon.deactivate";
   private static final float TEXT_32 = 1.5F;
   private static final long TEXT_42 = 15000L;
   private static final long TEXT_5 = 11000L;
   private static final double TEXT_6 = 1000.0;
   private static final String TEXT_7 = "%.1fs";
   private static final double TEXT_8 = 10.0;
   private static final double TEXT_9 = 10.0;
   private static final float TEXT_10 = 34.0F;
   private static final float TEXT_11 = 24.0F;
   private static final float TEXT_12 = 0.5F;
   private static final float TEXT_13 = 0.5F;
   private static final float TEXT_14 = 9.0F;
   private static final double TEXT_15 = 205.0;
   private static final float TEXT_16 = 7.0F;
   private static final double TEXT_17 = 140.0;
   private static final float TEXT_18 = 7.0F;
   private static final double TEXT_19 = 38.0;
   private static final float TEXT_20 = 6.0F;
   private static final float TEXT_21 = 4.0F;
   private static final float TEXT_22 = 27.0F;
   private static final float TEXT_23 = 4.0F;
   private static final double TEXT_24 = 255.0;
   private static final String NULL = "null";
   private static final String D = "(?:-|#)(\\d+)";
   private static final long TEXT_25 = 100L;
   private static final double TEXT_26 = 2.25;

   private int toHotbarSlot(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private void useItem() {
      int var1 = this.findItemSlot(this.item);
      if (var1 == -1) {
         this.reset();
      } else {
         int var2 = mc.player.getInventory().selected;
         mc.player.setSprinting(false);
         this.count = this.toHotbarSlot(var1);
         this.count2 = var2;
         mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, this.count, this.count2, ContainerInput.SWAP, mc.player);
         mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
         mc.player.swing(InteractionHand.MAIN_HAND);
         if (mc.gui.screen() == null) {
            mc.player.connection.send(new ServerboundContainerClosePacket(mc.player.containerMenu.containerId));
         }

         this.time = System.currentTimeMillis() + TEXT_25;
         this.holyWorldState = HolyWorldHelper.HolyWorldState.RESTORE;
      }
   }

   public boolean tryUse() {
      if (this.isInGame() && this.holyWorldState == HolyWorldHelper.HolyWorldState.IDLE && this.findItemSlot(Items.POPPED_CHORUS_FRUIT) != -1) {
         this.item = Items.POPPED_CHORUS_FRUIT;
         this.holyWorldState = HolyWorldHelper.HolyWorldState.USE;
         return true;
      } else {
         return false;
      }
   }

   private void reset() {
      this.holyWorldState = HolyWorldHelper.HolyWorldState.IDLE;
      this.item = null;
      this.count = -1;
      this.count2 = -1;
      this.time = 0L;
   }

   private void onTick(PlayerTickEvent var1) {
      if (!this.isInGame()) {
         this.reset();
         this.queue.clear();
         this.groundItemList.clear();
         this.holyWorldBloom.clear();
         this.level = null;
      } else {
         if (this.level != mc.level) {
            this.queue.clear();
            this.groundItemList.clear();
            this.holyWorldBloom.clear();
            this.level = mc.level;
         }

         HolyWorldHelper.HolyWorldDrop var2;
         while ((var2 = this.queue.poll()) != null) {
            this.addDrop(var2);
         }

         long var3 = System.currentTimeMillis();
         Iterator var5 = this.groundItemList.iterator();

         while (var5.hasNext()) {
            GroundItem var6 = (GroundItem)var5.next();
            if (var6.expiresAt() <= var3) {
               if (var6.item() == Items.NETHER_STAR) {
                  this.holyWorldBloom.addBloom(var6.position());
               }

               var5.remove();
            }
         }

         if (this.holyWorldState == HolyWorldHelper.HolyWorldState.USE) {
            this.useItem();
         } else if (this.holyWorldState == HolyWorldHelper.HolyWorldState.RESTORE && System.currentTimeMillis() >= this.time) {
            this.swapItem();
         }
      }
   }

   @Override
   public void onDisable() {
      this.queue.clear();
      this.groundItemList.clear();
      this.holyWorldBloom.clear();
      this.level = null;
      if (this.holyWorldState == HolyWorldHelper.HolyWorldState.RESTORE && this.isInGame()) {
         this.swapItem();
      } else {
         this.reset();
      }
   }

   private String getDimensionPath() {
      return mc.level == null ? NULL : mc.level.dimension().identifier().getPath();
   }

   private static String getSoundId(ClientboundSoundPacket var0) {
      Identifier var1 = ((SoundEvent)var0.getSound().value()).location();
      return var1 == null ? "" : var1.toString();
   }

   private int findItemSlot(Item var1) {
      if (mc.player != null && var1 != null) {
         for (int var2 = 0; var2 < 36; var2++) {
            if (mc.player.getInventory().getItem(var2).is(var1)) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void lockRotation(RotationRequest var1) {
      if (this.holyWorldState != HolyWorldHelper.HolyWorldState.IDLE && this.polnayaOstanovka.getValue()) {
         var1.setValue(0.0F);
         var1.setValue2(0.0F);
         var1.setEnabled8(false);
         var1.setEnabled2(false);
         var1.setEnabled3(false);
         var1.setEnabled4(false);
      }
   }

   private boolean isInGame() {
      return mc.player != null && mc.level != null && mc.gameMode != null && mc.getConnection() != null;
   }

   private int getAnarchyNumber() {
      if (mc.level == null) {
         return -1;
      }

      Objective var1 = mc.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
      if (var1 == null) {
         return -1;
      }

      Matcher var2 = Pattern.compile(D).matcher(var1.getDisplayName().getString());
      return var2.find() ? Integer.parseInt(var2.group(1)) : -1;
   }

   private boolean isSettingValue(IntegerSetting var1, int var2) {
      return var1.getValue() >= 0 && var1.getValue() == var2;
   }

   private boolean isExplosionParticle(ClientboundLevelParticlesPacket var1) {
      return var1.getParticle().getType() == ParticleTypes.POOF
         || var1.getParticle().getType() == ParticleTypes.EXPLOSION
         || var1.getParticle().getType() == ParticleTypes.EXPLOSION_EMITTER;
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (this.taymeryEffektov.getValue()) {
         if (!(var1.getPacket() instanceof ClientboundSoundPacket var2)) {
            if (var1.getPacket() instanceof ClientboundLevelParticlesPacket var7 && this.isExplosionParticle(var7)) {
               this.queue.add(new HolyWorldHelper.HolyWorldDrop(Items.PRISMARINE_SHARD, new Vec3(var7.getX(), var7.getY(), var7.getZ()), TEXT_5));
            }
         } else {
            String var8 = getSoundId(var2);
            float var4 = var2.getVolume();
            float var5 = var2.getPitch();
            BlockPos var6 = BlockPos.containing(var2.getX(), var2.getY(), var2.getZ());
            if (var8.contains(MINECRAFT_ENTITY_GENERIC) && (var4 == 1.0F || var5 == 1.0F)) {
               this.queue.add(new HolyWorldHelper.HolyWorldDrop(Items.NETHER_STAR, Vec3.atCenterOf(var6), TEXT_110));
               this.queue.add(new HolyWorldHelper.HolyWorldDrop(Items.PRISMARINE_SHARD, Vec3.atCenterOf(var6.above()), TEXT_27));
            }

            if (var8.contains(MINECRAFT_BLOCK_BEACON) && (var4 == TEXT_32 || var5 == 1.0F)) {
               this.queue.add(new HolyWorldHelper.HolyWorldDrop(Items.NETHER_STAR, Vec3.atCenterOf(var6), TEXT_42));
            }
         }
      }
   }

   public HolyWorldHelper() {
      super(HOLYWORLD_HELPER, POMOSCHNIK_DLYA_SERVERA, Category.MISC);
      this.shtuchka = new IntegerSetting(SHTUCHKA);
      this.stan = new IntegerSetting(STAN);
      this.vzryvnayaTrapka = new IntegerSetting(VZRYVNAYA_TRAPKA);
      this.trapkaKhorus = new IntegerSetting(TRAPKA_KHORUS);
      this.snezhok = new IntegerSetting(SNEZHOK);
      this.backpackShalker = new IntegerSetting(BACKPACK_SHALKER);
      this.polnayaOstanovka = new CheckboxSetting(POLNAYA_OSTANOVKA, false);
      this.taymeryEffektov = new CheckboxSetting(TAYMERY_EFFEKTOV, true);
      this.queue = new ConcurrentLinkedQueue<>();
      this.groundItemList = new ArrayList<>();
      this.holyWorldBloom = new HolyWorldBloom();
      this.holyWorldState = HolyWorldHelper.HolyWorldState.IDLE;
      this.count = -1;
      this.count2 = -1;
      this.eventListener = this::handleKey;
      this.eventListener2 = this::onTick;
      this.eventListener3 = this::lockRotation;
      this.eventListener4 = this::onPacketReceive;
      this.eventListener5 = this::onRender2D;
      this.eventListener6 = this::onWorldRender;
      this.addSettings(this.shtuchka, this.stan, this.vzryvnayaTrapka, this.trapkaKhorus, this.snezhok, this.backpackShalker, this.polnayaOstanovka, this.taymeryEffektov);
   }

   private void onRender2D(Render2DEvent var1) {
      if (this.taymeryEffektov.getValue() && var1.getGraphics() != null && mc.level != null) {
         String var2 = this.getDimensionPath();
         int var3 = this.getAnarchyNumber();

         for (GroundItem var5 : this.groundItemList) {
            if (var5.world().equals(var2) && (var5.anarchy() < 0 || var3 < 0 || var5.anarchy() == var3)) {
               Vector2f var6 = WorldToScreen.toScreen(var5.position());
               if (var6 != null) {
                  double var7 = Math.max(0.0, (var5.expiresAt() - System.currentTimeMillis()) / TEXT_6);
                  String var9 = String.format(Locale.US, TEXT_7, Math.round(var7 * TEXT_8) / TEXT_9);
                  float var10 = TEXT_10 + RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 12);
                  float var11 = TEXT_11;
                  float var12 = var6.x - var10 * TEXT_12;
                  float var13 = var6.y - var11 * TEXT_13;
                  RenderContext.drawRoundedRect5(var12, var13, var10, var11, TEXT_14, ColorHelper.packArgb(0, 0, 0, TEXT_15));
                  RenderContext.drawRoundedRect(var12, var13, var10, var11, TEXT_16, ColorHelper.packArgb(9, 14, 22, TEXT_17));
                  RenderContext.drawRoundedRect(var12, var13, var10, var11, 1.0F, TEXT_18, ColorHelper.packArgb(93, 184, 255, TEXT_19));
                  RenderContext.drawItem(var5.item().getDefaultInstance(), var12 + TEXT_20, var13 + TEXT_21, 1.0F, false);
                  RenderContext.drawText(
                     Fonts.getMediumFontPacket(), var9, var12 + TEXT_22, var13 + TEXT_23, 12, ColorHelper.packArgb(232, 246, 255, TEXT_24)
                  );
               }
            }
         }
      }
   }

   private void swapItem() {
      if (this.count != -1 && this.count2 != -1) {
         mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, this.count, this.count2, ContainerInput.SWAP, mc.player);
         if (mc.gui.screen() == null) {
            mc.player.connection.send(new ServerboundContainerClosePacket(mc.player.containerMenu.containerId));
         }
      }

      this.reset();
   }

   public List<ItemIconEntry> getIconEntries() {
      return List.of(
         new ItemIconEntry(Items.FIRE_CHARGE, this.shtuchka.getValue()),
         new ItemIconEntry(Items.NETHER_STAR, this.stan.getValue()),
         new ItemIconEntry(Items.PRISMARINE_SHARD, this.vzryvnayaTrapka.getValue()),
         new ItemIconEntry(Items.POPPED_CHORUS_FRUIT, this.trapkaKhorus.getValue()),
         new ItemIconEntry(Items.SNOWBALL, this.snezhok.getValue()),
         new ItemIconEntry(Items.SHULKER_BOX, this.backpackShalker.getValue())
      );
   }

   private void addDrop(HolyWorldHelper.HolyWorldDrop var1) {
      if (!this.groundItemList.stream().anyMatch(var1x -> var1x.item() == var1.item() && var1x.position().distanceToSqr(var1.position()) < TEXT_26)) {
         this.groundItemList.add(new GroundItem(var1.item(), var1.position(), this.getDimensionPath(), this.getAnarchyNumber(), System.currentTimeMillis() + var1.duration()));
      }
   }

   private void handleKey(KeyInputEvent var1) {
      if (var1.getCount2() == 1 && var1.getCount() >= 0 && mc.gui.screen() == null && this.isInGame() && this.holyWorldState == HolyWorldHelper.HolyWorldState.IDLE) {
         Item var2 = this.getItemForSlot(var1.getCount());
         if (var2 != null && this.findItemSlot(var2) != -1) {
            this.item = var2;
            this.holyWorldState = HolyWorldHelper.HolyWorldState.USE;
         }
      }
   }

   private void onWorldRender(WorldRenderEvent var1) {
      if (this.taymeryEffektov.getValue() && mc.level != null) {
         ArrayList var2 = new ArrayList();
         String var3 = this.getDimensionPath();
         int var4 = this.getAnarchyNumber();

         for (GroundItem var6 : this.groundItemList) {
            if (var6.item() == Items.NETHER_STAR && var6.world().equals(var3) && (var6.anarchy() < 0 || var4 < 0 || var6.anarchy() == var4)) {
               var2.add(var6.position());
            }
         }

         this.holyWorldBloom.renderBloom(var1, var2);
      }
   }

   private Item getItemForSlot(int var1) {
      if (this.isSettingValue(this.shtuchka, var1)) {
         return Items.FIRE_CHARGE;
      } else if (this.isSettingValue(this.stan, var1)) {
         return Items.NETHER_STAR;
      } else if (this.isSettingValue(this.vzryvnayaTrapka, var1)) {
         return Items.PRISMARINE_SHARD;
      } else if (this.isSettingValue(this.trapkaKhorus, var1)) {
         return Items.POPPED_CHORUS_FRUIT;
      } else if (this.isSettingValue(this.snezhok, var1)) {
         return Items.SNOWBALL;
      } else {
         return this.isSettingValue(this.backpackShalker, var1) ? Items.SHULKER_BOX : null;
      }
   }

   private enum HolyWorldState {
      IDLE,
      USE,
      RESTORE;
   }

   private record HolyWorldDrop(Item item, Vec3 position, long duration) {
   }
}
