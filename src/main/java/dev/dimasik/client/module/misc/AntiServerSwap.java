package dev.dimasik.client.module.misc;

import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.system.NamedTaskScheduler;
import dev.dimasik.client.system.PlayerTickEvent;
import dev.dimasik.client.system.PacketReceiveEvent;
import dev.dimasik.client.system.EventListener;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AntiServerSwap extends Module {
   private final EventListener<PacketReceiveEvent> eventListener = this::onPacketReceive;
   private final EventListener<PlayerTickEvent> eventListener2 = this::onTick;
   private static final String ANTISERVERSWAP = "AntiServerSwap";
   private static final String EKSPEREMENTALNAYA_FUNKTSIYA_DLYA = "Эксперементальная функция для предотврашения визуальных несоответсвий между сервером и клиентом";

   public AntiServerSwap() {
      super(ANTISERVERSWAP, EKSPEREMENTALNAYA_FUNKTSIYA_DLYA, Category.MISC);
   }

   public void onTick(PlayerTickEvent var1) {
      NamedTaskScheduler.getScheduledTaskEntryList().removeIf(var0 -> var0.getTickCooldown().hasElapsed(20));
   }

   @Override
   public void onEnable() {
      NamedTaskScheduler.getScheduledTaskEntryList().clear();
   }

   public void onPacketReceive(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var2) {
         if (var2.getContainerId() != 0) {
            return;
         }

         boolean var20 = false;

         for (NamedTaskScheduler.ScheduledTaskEntry var10 : NamedTaskScheduler.getScheduledTaskEntryList()) {
            if (var10.getCount2() == var2.getSlot() || var10.getCount() == var2.getSlot()) {
               var20 = true;
               break;
            }
         }

         var1.setEnabled(var20);
      } else if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var3) {
         int var4 = var3.containerId();
         int var5 = var3.stateId();
         List<ItemStack> var6 = var3.items();

         if (var4 != 0) {
            return;
         }

         boolean var22 = false;
         ArrayList<Integer> var26 = new ArrayList<>();

               for (NamedTaskScheduler.ScheduledTaskEntry var11 : NamedTaskScheduler.getScheduledTaskEntryList()) {
                  for (int var12 = 0; var12 < var6.size(); var12++) {
                     if (var12 == var11.getCount() || var12 == var11.getCount2()) {
                        var11.getTickCooldown().reset();
                        var22 = true;
                        var26.add(var12);
                     }
                  }
               }

               for (int var28 = 0; var28 < var6.size(); var28++) {
                  ItemStack var29 = (ItemStack)var6.get(var28);
                  ItemStack var30 = mc.player.inventoryMenu.getSlot(var28).getItem();
                  if (ItemStack.isSameItemSameComponents(var29, var30) && var29.getCount() != var30.getCount()) {
                     var30.setCount(var29.getCount());
                  }

                  if (!var26.contains(var28)) {
                     mc.player.inventoryMenu.setItem(var28, var5, (ItemStack)var6.get(var28));
                  } else {
                     boolean var13 = false;

                     for (int var15 : var26) {
                        if (!((ItemStack)var6.get(var15)).getItem().equals(Items.AIR)) {
                           var13 = false;
                           break;
                        }

                        var13 = true;
                     }

                     if (var13 && !((ItemStack)var6.get(var28)).getItem().equals(Items.PLAYER_HEAD)) {
                        mc.player.inventoryMenu.setItem(var28, var5, (ItemStack)var6.get(var28));
                     }
                  }
               }

               var1.setEnabled(var22);
            }
         }
      }
