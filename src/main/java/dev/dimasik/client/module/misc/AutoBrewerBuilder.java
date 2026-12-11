package dev.dimasik.client.module.misc;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.system.XrayRenderTypes;
import dev.dimasik.client.system.KeyInputEvent;
import dev.dimasik.client.system.BrewRecipe;
import dev.dimasik.client.system.WorldRenderEvent;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.BoxRenderer;
import dev.dimasik.client.system.ChatUtil;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.BaritoneBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class AutoBrewerBuilder extends Module {
   public static volatile boolean enabled6 = false;
   public static volatile boolean enabled22 = false;
   private static final int TEXT_12 = -16718337;
   private static final int TEXT_22 = -26624;
   private static final int TEXT_32 = -2080517;
   private final CheckboxSetting zamenyatTravuSnow;
   private final IntegerSetting klavishaOtklyucheniya;
   private final EventListener<PlayerTickEvent> eventListener;
   private final EventListener<KeyInputEvent> eventListener2;
   private final EventListener<WorldRenderEvent> eventListener3;
   private AutoBrewerBuilder.BrewBuildState brewBuildState;
   private BrewRecipe brewRecipe;
   private BlockPos blockPos;
   private int count;
   private boolean enabled3;
   private String text3;
   private boolean enabled4;
   private boolean enabled5;
   private static final String AUTOBREWERBUILDER = "AutoBrewerBuilder";
   private static final String KARKAS_AVTOZELEVARKI_CHEREZ = "Каркас автозельеварки через Baritone (сундуки/воронки/стойки — руками)";
   private static final String ZAMENYAT_TRAVU_SNOW = "Заменять траву/снег";
   private static final String KLAVISHA_OTKLYUCHENIYA = "Клавиша отключения";
   private static final String VYKLYUCHENO_BINDOM = "Выключено биндом.";
   private static final int TEXT_42 = -16718337;
   private static final int TEXT_5 = -2080517;
   private static final String NO_IGROKA_ILI = "Нет игрока или мира";
   private static final String NUZHEN_BARITONE_MODS = "Нужен Baritone в mods";
   private static final String ALLOWBREAK = "allowBreak";
   private static final String ALLOWPLACE = "allowPlace";
   private static final String ALLOWINVENTORY = "allowInventory";
   private static final String BUILDINLAYERS = "buildInLayers";
   private static final String LAYERORDER = "layerOrder";
   private static final String DISTANCETRIM = "distanceTrim";
   private static final String RIGHTCLICKCONTAINERONARRIVAL = "rightClickContainerOnArrival";
   private static final String AUTOBREWER = "AutoBrewer";
   private static final String BARITONE_BULYZHNIK_REDSTOUN = "Baritone: булыжник / редстоун / повторители / рычаг / факела.";
   private static final String SUNDUKI_GOLUBOY_VORONKI = "Сундуки(голубой) / воронки(оранж) / стойки(розовый) — ставь сам.";
   private static final String AUTOBREWER2 = "AutoBrewer";
   private static final String TEXT_6 = "?";
   private static final String KARKAS_GOTOV_SUNDUKI = "Каркас готов. Сундуки / воронки / стойки — по цвету, руками.";
   private static final String TEXT_7 = ", ";

   private void build() {
      if (!BaritoneBridge.isBaritoneLoaded()) {
         this.stopBuild(NUZHEN_BARITONE_MODS);
      } else {
         BrewRecipe.BrewRecipeType var1 = BrewRecipe.BrewRecipeType.OBYCHNAYA_PITEVYE;
         Direction var2 = mc.player.getDirection();

         try {
            this.brewRecipe = BrewRecipe.create(var1, mc.player.blockPosition(), var2);
            this.blockPos = this.brewRecipe.getBlockPos();
         } catch (Throwable var5) {
            var5.printStackTrace();
            this.stopBuild(var5.getMessage() + "");
            return;
         }

         String var3 = this.validateRecipe();
         if (var3 != null) {
            this.stopBuild(var3);
         } else {
            var3 = this.buildRecipeList();
            if (var3 != null) {
               this.stopBuild(var3);
            } else {
               try {
                  BaritoneBridge.applySettings();
                  BaritoneBridge.setBooleanSetting(ALLOWBREAK, true);
                  BaritoneBridge.setBooleanSetting(ALLOWPLACE, true);
                  BaritoneBridge.setBooleanSetting(ALLOWINVENTORY, true);
                  BaritoneBridge.setBooleanSetting(BUILDINLAYERS, true);
                  BaritoneBridge.setBooleanSetting(LAYERORDER, false);
                  BaritoneBridge.setBooleanSetting(DISTANCETRIM, false);
                  BaritoneBridge.setBooleanSetting(RIGHTCLICKCONTAINERONARRIVAL, false);
                  BaritoneBridge.cancelPathing();
                  var3 = BaritoneBridge.buildSchematic(AUTOBREWER, this.brewRecipe, this.blockPos);
                  if (var3 != null) {
                     this.stopBuild(var3);
                     return;
                  }

                  BaritoneBridge.resume();
               } catch (Throwable var6) {
                  var6.printStackTrace();
                  this.stopBuild(var6.getMessage() + "");
                  return;
               }

               this.enabled3 = true;
               this.count = 0;
               this.enabled5 = false;
               this.brewBuildState = AutoBrewerBuilder.BrewBuildState.BUILD_STRUCTURE;
               this.sendChatMessage(var1.text2 + var2.name() + this.brewRecipe.getCount() + this.brewRecipe.getCount2() + this.brewRecipe.getCount3());
               this.sendChatMessage(BARITONE_BULYZHNIK_REDSTOUN);
               this.sendChatMessage(SUNDUKI_GOLUBOY_VORONKI);
            }
         }
      }
   }

   private boolean isSameState(BlockState var1, BlockState var2) {
      if (BrewRecipe.isRedstoneTorch(var2)) {
         return BrewRecipe.isRedstoneTorch(var1);
      } else if (var1.getBlock() != var2.getBlock()) {
         return false;
      } else {
         return !var2.is(Blocks.REDSTONE_WIRE) && !var2.is(Blocks.REPEATER) && !var2.is(Blocks.LEVER) ? var1.equals(var2) : true;
      }
   }

   private boolean isBlock(BlockPos var1, Block var2) {
      return mc.level.getBlockState(var1).is(var2);
   }

   @Override
   public void onDisable() {
      enabled6 = false;
      enabled22 = false;
      if (this.enabled3) {
         try {
            BaritoneBridge.clearAllKeys();
            BaritoneBridge.cancelPathing();
         } catch (Throwable var2) {
         }
      }

      this.reset();
      super.onDisable();
   }

   private void moveItemToHotbar(Item var1) {
      try {
         for (int var2 = 0; var2 < 9; var2++) {
            if (mc.player.getInventory().getItem(var2).is(var1)) {
               return;
            }
         }

         for (int var6 = 9; var6 < 36; var6++) {
            if (mc.player.getInventory().getItem(var6).is(var1)) {
               int var3 = 0;

               for (int var4 = 0; var4 < 9; var4++) {
                  if (mc.player.getInventory().getItem(var4).isEmpty()) {
                     var3 = var4;
                     break;
                  }
               }

               mc.gameMode.handleContainerInput(mc.player.inventoryMenu.containerId, var6, var3, ContainerInput.SWAP, mc.player);
               return;
            }
         }
      } catch (Throwable var5) {
      }
   }

   public AutoBrewerBuilder() {
      super(AUTOBREWERBUILDER, KARKAS_AVTOZELEVARKI_CHEREZ, Category.MISC);
      this.zamenyatTravuSnow = new CheckboxSetting(ZAMENYAT_TRAVU_SNOW, true);
      this.klavishaOtklyucheniya = new IntegerSetting(KLAVISHA_OTKLYUCHENIYA, -1);
      this.eventListener = this::onTick;
      this.eventListener2 = this::onKeyInput;
      this.eventListener3 = this::onRender;
      this.brewBuildState = AutoBrewerBuilder.BrewBuildState.IDLE;
      this.addSettings(this.zamenyatTravuSnow, this.klavishaOtklyucheniya);
   }

   private void onKeyInput(KeyInputEvent var1) {
      int var2 = this.klavishaOtklyucheniya.getValue();
      if (var2 != -1 && var2 == var1.getCount() && var1.getCount2() == 1) {
         if (this.isEnabled()) {
            this.sendChatMessage(VYKLYUCHENO_BINDOM);
            this.stopBuild(null);
         }
      }
   }

   private void reset() {
      enabled6 = false;
      enabled22 = false;
      this.brewBuildState = AutoBrewerBuilder.BrewBuildState.IDLE;
      this.brewRecipe = null;
      this.blockPos = null;
      this.count = 0;
      this.enabled3 = false;
      this.text3 = null;
      this.enabled4 = false;
      this.enabled5 = false;
   }

   private void stopBuild(String var1) {
      enabled6 = false;
      enabled22 = false;
      this.text3 = var1;
      this.brewBuildState = AutoBrewerBuilder.BrewBuildState.STOP_PENDING;
   }

   private int countItem(Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = mc.player.getInventory().getItem(var3);
         if (var4.is(var1)) {
            var2 += var4.getCount();
         }
      }

      ItemStack var5 = mc.player.getOffhandItem();
      if (var5.is(var1)) {
         var2 += var5.getCount();
      }

      return var2;
   }

   private void onRender(WorldRenderEvent var1) {
      if (this.isEnabled() && this.brewRecipe != null && mc.level != null) {
         try {
            VertexConsumer var2 = var1.getGeometryBatch().getConsumer(XrayRenderTypes.renderType);
            Vec3 var3 = var1.getPosition();

            for (BlockPos var5 : this.brewRecipe.getBlockPosList2()) {
               if (!this.isBlock(var5, Blocks.CHEST)) {
                  this.drawBox(var1, var2, var3, var5, TEXT_42);
               }
            }

            for (BlockPos var9 : this.brewRecipe.getBlockPosList4()) {
               if (!this.isBlock(var9, Blocks.HOPPER)) {
                  this.drawBox(var1, var2, var3, var9, -26624);
               }
            }

            for (BlockPos var10 : this.brewRecipe.getBlockPosList5()) {
               if (!this.isBlock(var10, Blocks.BREWING_STAND)) {
                  this.drawBox(var1, var2, var3, var10, TEXT_5);
               }
            }
         } catch (Throwable var6) {
         }
      }
   }

   private void onTick(PlayerTickEvent var1) {
      if (!this.enabled4 && this.isEnabled()) {
         try {
            if (mc.player == null || mc.level == null) {
               this.stopBuild(NO_IGROKA_ILI);
               return;
            }

            switch (this.brewBuildState) {
               case START_PENDING:
                  this.build();
                  break;
               case BUILD_STRUCTURE:
                  this.build3();
                  break;
               case STOP_PENDING:
                  this.stop();
            }
         } catch (Throwable var3) {
            var3.printStackTrace();
            this.stopBuild(var3.getClass().getSimpleName() + var3.getMessage());
         }
      }
   }

   private void stop() {
      if (!this.enabled4) {
         this.enabled4 = true;
         enabled6 = false;
         enabled22 = false;

         try {
            if (this.enabled3) {
               BaritoneBridge.clearAllKeys();
               BaritoneBridge.cancelPathing();
            }
         } catch (Throwable var2) {
         }

         if (this.text3 != null && !this.text3.isEmpty()) {
            this.sendChatMessage(this.text3 + "");
         }

         if (this.isEnabled()) {
            this.disable();
         }
      }
   }

   private List<BlockPos> findMissingBlocks(int var1) {
      ArrayList var2 = new ArrayList();

      for (BlockPos var4 : this.brewRecipe.getBlockPosList()) {
         BlockState var5 = this.brewRecipe.getBlockState(var4);
         if (var5 != null && !BrewRecipe.isContainer(var5) && !this.isSameState(mc.level.getBlockState(var4), var5)) {
            var2.add(var4.immutable());
            if (var2.size() >= var1) {
               break;
            }
         }
      }

      return var2;
   }

   private void drawBox(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3, BlockPos var4, int var5) {
      BoxRenderer.renderBox(
         var1.getPoseStack(), var2, var3, var4.getX(), var4.getY(), var4.getZ(), var4.getX() + 1, var4.getY() + 1, var4.getZ() + 1, var5, false
      );
   }

   private void build3() {
      boolean var1 = BaritoneBridge.isPaused();
      if (var1) {
         if (!this.enabled5) {
            this.moveItemToHotbar(Items.COBBLESTONE);
            this.moveItemToHotbar(Items.REPEATER);
            this.moveItemToHotbar(Items.REDSTONE);
            this.moveItemToHotbar(Items.LEVER);
            this.moveItemToHotbar(Items.REDSTONE_TORCH);
         }

         BaritoneBridge.resume();
      }

      this.enabled5 = var1;
      List var2 = this.findMissingBlocks(20);
      boolean var3 = BaritoneBridge.isActive() && !var1;
      if (!var2.isEmpty()) {
         if (var3) {
            this.count = 0;
         } else {
            this.count++;
            if (this.count == 60 || this.count == 140) {
               try {
                  this.moveItemToHotbar(Items.COBBLESTONE);
                  this.moveItemToHotbar(Items.REPEATER);
                  this.moveItemToHotbar(Items.REDSTONE);
                  this.moveItemToHotbar(Items.REDSTONE_TORCH);
                  BaritoneBridge.resume();
                  BaritoneBridge.buildSchematic(AUTOBREWER2, this.brewRecipe, this.blockPos);
               } catch (Throwable var6) {
               }
            }

            if (this.count > 500) {
               BlockPos var4 = (BlockPos)var2.get(0);
               BlockState var5 = this.brewRecipe.getBlockState(var4);
               this.stopBuild((var5 == null ? TEXT_6 : var5.getBlock().getName().getString()) + var4.toShortString());
            }
         }
      } else {
         BaritoneBridge.cancelPathing();
         BaritoneBridge.clearAllKeys();
         this.sendChatMessage(KARKAS_GOTOV_SUNDUKI);
         this.stopBuild(null);
      }
   }

   private String buildRecipeList() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : this.brewRecipe.getMap2().entrySet()) {
         Item var4 = (Item)var3.getKey();
         if (var4 != Items.CHEST && var4 != Items.HOPPER && var4 != Items.BREWING_STAND) {
            int var5 = this.countItem(var4);
            if (var4 == Items.REDSTONE_TORCH) {
               for (BlockPos var7 : this.brewRecipe.getBlockPosList3()) {
                  if (BrewRecipe.isRedstoneTorch(mc.level.getBlockState(var7))) {
                     var5++;
                  }
               }
            }

            if (var5 < (Integer)var3.getValue()) {
               var1.add(var4.getDefaultInstance().getItemName().getString() + ((Integer)var3.getValue() - var5));
            }
         }
      }

      return var1.isEmpty() ? null : String.join(TEXT_7, var1) + "";
   }

   private String validateRecipe() {
      for (BlockPos var2 : this.brewRecipe.getBlockPosList()) {
         BlockState var3 = mc.level.getBlockState(var2);
         if (!var3.isAir() && (!this.zamenyatTravuSnow.getValue() || !var3.canBeReplaced())) {
            BlockState var4 = this.brewRecipe.getBlockState(var2);
            if ((var4 == null || var3.getBlock() != var4.getBlock()) && (var4 == null || !BrewRecipe.isContainer(var4))) {
               return var3.getBlock().getName().getString() + var2.toShortString();
            }
         }
      }

      return null;
   }

   private void sendChatMessage(String var1) {
      try {
         if (mc.player != null) {
            ChatUtil.sendChatMessage(var1);
         }
      } catch (Throwable var3) {
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.reset();
      this.brewBuildState = AutoBrewerBuilder.BrewBuildState.START_PENDING;
   }

   private enum BrewBuildState {
      IDLE,
      START_PENDING,
      BUILD_STRUCTURE,
      STOP_PENDING;
   }
}
