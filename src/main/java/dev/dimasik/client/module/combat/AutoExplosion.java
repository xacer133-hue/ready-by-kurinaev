package dev.dimasik.client.module.combat;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.system.ExplosionEvent;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RotationMath;
import dev.dimasik.client.system.BlockInteractEvent;
import dev.dimasik.client.system.TargetManager;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.ItemActionUtil;
import dev.dimasik.client.system.BlockUpdateEvent;
import dev.dimasik.client.system.Rotation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class AutoExplosion extends Module {
   public final CheckboxSetting ustanavlivatRmb;
   public final ItemListSetting settings;
   private BlockPos blockPos;
   private int count;
   private boolean enabled5;
   private int count2;
   private boolean enabled22;
   private AABB bounds;
   private final EventListener<BlockInteractEvent> eventListener;
   private boolean enabled3;
   private boolean enabled4;
   private int count3;
   private BlockPos blockPos2;
   private BlockHitResult blockHitResult;
   private Rotation rotation;
   private final EventListener<BlockUpdateEvent> eventListener2;
   private final EventListener<PlayerTickEvent> eventListener3;
   private final EventListener<ExplosionEvent> eventListener4;
   private static final String AUTO_EXPLOSION = "Auto Explosion";
   private static final String AVTOMATICHESKI_USTANAVLIVAET_I = "Автоматически устанавливает и взрывает кристаллы";
   private static final String USTANAVLIVAT_RMB = "Устанавливать по ПКМ";
   private static final String SETTINGS4 = "Настройки";
   private static final String NE_VZRYVAT_SELF = "Не взрывать себя";
   private static final String NE_VZRYVAT_FRIENDS = "Не взрывать друзей";
   private static final String NE_VZRYVAT_ITEMS = "Не взрывать предметы";
   private static final String NE_VZRYVAT_SELF2 = "Не взрывать себя";
   private static final String NE_VZRYVAT_FRIENDS2 = "Не взрывать друзей";
   private static final String NE_VZRYVAT_ITEMS2 = "Не взрывать предметы";
   private static final double TEXT_12 = 3.0;
   private static final String NE_VZRYVAT_FRIENDS3 = "Не взрывать друзей";
   private static final String NE_VZRYVAT_ITEMS3 = "Не взрывать предметы";
   private static final double TEXT_22 = 0.1;

   private void onExplosion(ExplosionEvent var1) {
      if (this.ustanavlivatRmb.getValue()) {
         if (mc.player != null && mc.level != null && mc.gameMode != null) {
            ItemStack var2 = mc.player.getMainHandItem();
            ItemStack var3 = mc.player.getOffhandItem();
            if (!var2.has(DataComponents.FOOD) && !var3.has(DataComponents.FOOD)) {
               if (mc.hitResult instanceof BlockHitResult var4) {
                  BlockPos var9 = var4.getBlockPos();
                  BlockState var6 = mc.level.getBlockState(var9);
                  if (!var6.is(Blocks.OBSIDIAN) && !var6.is(Blocks.BEDROCK) && !var6.isAir()) {
                     BlockPos var7 = var9.relative(var4.getDirection());
                     if (mc.level.getBlockState(var7).canBeReplaced()) {
                        int var8 = ItemActionUtil.findItemSlotInHotbar(Items.OBSIDIAN);
                        if (var8 >= 0 && var8 <= 8) {
                           var1.setEnabled(true);
                           this.count3 = mc.player.getInventory().selected;
                           this.blockPos2 = var7;
                           this.blockHitResult = new BlockHitResult(var4.getLocation(), var4.getDirection(), var9, false);
                           this.enabled4 = true;
                           this.rotateTo(var4.getLocation());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void onBlockUpdate(BlockUpdateEvent var1) {
      if (!mc.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance())) {
         int var2 = this.findItemSlot(Items.END_CRYSTAL, true);
         if (var2 != -1) {
            this.blockPos = var1.getBlockPos();
            this.count = var2;
            this.enabled3 = true;
            this.rotateTo(this.getAimPoint(this.blockPos));
         }
      }
   }

   private void onBlockInteract(BlockInteractEvent var1) {
      if (var1.getInteractionHand() == InteractionHand.OFF_HAND && mc.player.getOffhandItem().getItem() == Items.PLAYER_HEAD) {
         var1.setEnabled(true);
      }

      if (!mc.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance())) {
         BlockPos var2 = var1.getBlockHitResult().getBlockPos();
         Block var3 = mc.level.getBlockState(var2).getBlock();
         if (var3 == Blocks.OBSIDIAN || var3 == Blocks.BEDROCK) {
            this.bounds = new AABB(var2.above()).inflate(TEXT_22);
         }
      }
   }

   private void placeObsidian() {
      if (this.enabled4 && this.blockPos2 != null && this.blockHitResult != null) {
         int var1 = ItemActionUtil.findItemSlotInHotbar(Items.OBSIDIAN);
         if (var1 >= 0 && var1 <= 8 && mc.level.getBlockState(this.blockPos2).canBeReplaced()) {
            this.rotateTo(this.blockHitResult.getLocation());
            mc.player.getInventory().selected = var1;
            InteractionResult var2 = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, this.blockHitResult);
            if (var2.consumesAction()) {
               mc.player.swing(InteractionHand.MAIN_HAND);
            }

            this.restoreState();
         } else {
            this.restoreState();
         }
      }
   }

   private void update() {
      if (this.bounds != null) {
         for (Entity var2 : mc.level.entitiesForRendering()) {
            if (var2 instanceof EndCrystal && this.bounds.contains(var2.position())) {
               if (this.settings.isOptionEnabled(NE_VZRYVAT_SELF2)) {
                  double var3 = mc.player.getY();
                  double var5 = var2.getY();
                  if (Math.abs(var3 - var5) < 1.0) {
                     this.bounds = null;
                     return;
                  }
               }

               if (this.settings.isOptionEnabled(NE_VZRYVAT_FRIENDS2) || this.settings.isOptionEnabled(NE_VZRYVAT_ITEMS2)) {
                  for (Entity var4 : mc.level.entitiesForRendering()) {
                     if (!(var2.distanceTo(var4) > TEXT_12)) {
                        if (this.settings.isOptionEnabled(NE_VZRYVAT_FRIENDS3)
                           && var4 instanceof Player var8
                           && var8 != mc.player
                           && DimasikClient.getDimasikClient().getClientManagerRegistry().getFriendList().isFriend(var8.getName().getString())) {
                           this.bounds = null;
                           return;
                        }

                        if (this.settings.isOptionEnabled(NE_VZRYVAT_ITEMS3) && var4 instanceof ItemEntity) {
                           this.bounds = null;
                           return;
                        }
                     }
                  }
               }

               this.rotateTo(var2.getBoundingBox().getCenter());
               mc.gameMode.attack(mc.player, var2);
               mc.player.swing(InteractionHand.MAIN_HAND);
               this.bounds = null;
               this.clearRotation();
               return;
            }
         }
      }
   }

   private void clearRotation() {
      if (this.rotation != null) {
         TargetManager var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4();
         if (var1.getRotation() == this.rotation) {
            var1.setRotation(null);
         }

         this.rotation = null;
      }
   }

   private void tick(PlayerTickEvent var1) {
      if (mc.player != null && mc.level != null && mc.gameMode != null) {
         this.placeObsidian();
         this.update();
         if (this.enabled22) {
            this.enabled22 = false;
            mc.player.getInventory().selected = this.count2;
            mc.gameMode.ensureHasSentCarriedItem();
            this.clearRotation();
         } else if (this.blockPos != null) {
            if (mc.level.getBlockState(this.blockPos).isAir()) {
               this.blockPos = null;
               this.enabled3 = false;
               this.clearRotation();
            } else {
               Vec3 var2 = this.getAimPoint(this.blockPos);
               this.rotateTo(var2);
               if (this.enabled3) {
                  this.enabled3 = false;
               } else {
                  this.count2 = mc.player.getInventory().selected;
                  mc.player.getInventory().selected = this.count;
                  mc.gameMode.ensureHasSentCarriedItem();
                  Vec3 var3 = mc.player.getEyePosition().subtract(var2);
                  InteractionResult var4 = mc.gameMode
                     .useItemOn(
                        mc.player,
                        InteractionHand.MAIN_HAND,
                        new BlockHitResult(var2, Direction.getApproximateNearest((float)var3.x, (float)var3.y, (float)var3.z), this.blockPos, false)
                     );
                  if (var4.consumesAction()) {
                     mc.player.swing(InteractionHand.MAIN_HAND);
                  }

                  this.enabled22 = true;
                  if (this.enabled5) {
                     this.count = this.count2;
                     this.enabled5 = false;
                  } else {
                     this.blockPos = null;
                  }
               }
            }
         }
      }
   }

   public AutoExplosion() {
      super(AUTO_EXPLOSION, AVTOMATICHESKI_USTANAVLIVAET_I, Category.COMBAT);
      this.ustanavlivatRmb = new CheckboxSetting(USTANAVLIVAT_RMB, true);
      this.settings = new ItemListSetting(
         SETTINGS4, new ModuleOption(NE_VZRYVAT_SELF, true), new ModuleOption(NE_VZRYVAT_FRIENDS, true), new ModuleOption(NE_VZRYVAT_ITEMS, true)
      );
      this.eventListener = this::onBlockInteract;
      this.count3 = -1;
      this.eventListener2 = this::onBlockUpdate;
      this.eventListener3 = this::tick;
      this.eventListener4 = this::onExplosion;
      this.addSettings(this.settings, this.ustanavlivatRmb);
   }

   private int findItemSlot(Item var1, boolean var2) {
      int var3 = var2 ? 9 : 36;

      for (int var4 = 0; var4 < var3; var4++) {
         if (mc.player.getInventory().getItem(var4).is(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private Vec3 getAimPoint(BlockPos var1) {
      return RotationMath.clampToBox(mc.player.getEyePosition(), new AABB(var1));
   }

   private void rotateTo(Vec3 var1) {
      this.rotation = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().getCameraSmoother();
      this.rotation.setPosition(var1);
      DimasikClient.getDimasikClient().getClientManagerRegistry().getManager4().setRotation(this.rotation);
   }

   private void restoreState() {
      if (this.count3 >= 0 && this.count3 <= 8) {
         mc.player.getInventory().selected = this.count3;
      }

      this.count3 = -1;
      this.blockPos2 = null;
      this.blockHitResult = null;
      this.enabled4 = false;
      if (this.blockPos == null) {
         this.clearRotation();
      }
   }

   @Override
   public void onDisable() {
      this.clearRotation();
      this.blockPos = null;
      this.count = -1;
      this.enabled5 = false;
      this.enabled22 = false;
      this.enabled3 = false;
      this.bounds = null;
      this.enabled4 = false;
      this.count3 = -1;
      this.blockPos2 = null;
      this.blockHitResult = null;
   }
}
