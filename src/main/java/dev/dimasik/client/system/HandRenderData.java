package dev.dimasik.client.system;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class HandRenderData {
   @FieldName("bl")
   public boolean enabled;
   @FieldName("swingProgress")
   public float value;
   @FieldName("item")
   public ItemStack itemStack;
   @FieldName("player")
   public AbstractClientPlayer abstractClientPlayer;
   @FieldName("hand")
   public InteractionHand interactionHand;
   @FieldName("mainHand")
   public boolean enabled2;
   @FieldName("deltaTime")
   public float value2;
   @FieldName("equipProgress")
   public float value3;
   @FieldName("mainHandSwingProgress")
   public float value4;
   @FieldName("offHandSwingProgress")
   public float value5;
   @FieldName("mainHandSwitchEvent")
   public boolean enabled3;
   @FieldName("offHandSwitchEvent")
   public boolean enabled4;
   @FieldName("swingMHand")
   public boolean enabled5;
   @FieldName("swingOHand")
   public boolean enabled6;
   @FieldName("interact")
   public boolean enabled7;
   @FieldName("blockBreaking")
   public boolean enabled8;

   public void copyFrom(HandRenderData var1) {
      this.enabled = var1.enabled;
      this.value = var1.value;
      this.abstractClientPlayer = var1.abstractClientPlayer;
      this.interactionHand = var1.interactionHand;
      this.enabled2 = var1.enabled2;
      this.value2 = var1.value2;
      this.value3 = var1.value3;
      this.value4 = var1.value4;
      this.value5 = var1.value5;
      this.enabled3 = var1.enabled3;
      this.enabled4 = var1.enabled4;
      this.enabled5 = var1.enabled5;
      this.enabled6 = var1.enabled6;
      this.enabled7 = var1.enabled7;
      this.enabled8 = var1.enabled8;
      this.itemStack = var1.itemStack;
   }

   public HandRenderData(
      boolean var1,
      float var2,
      AbstractClientPlayer var3,
      InteractionHand var4,
      boolean var5,
      float var6,
      float var7,
      float var8,
      float var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      ItemStack var16
   ) {
      this.enabled = var1;
      this.value = var2;
      this.abstractClientPlayer = var3;
      this.interactionHand = var4;
      this.enabled2 = var5;
      this.value2 = var6;
      this.value3 = var7;
      this.value4 = var8;
      this.value5 = var9;
      this.enabled3 = var10;
      this.enabled4 = var11;
      this.enabled5 = var12;
      this.enabled6 = var13;
      this.enabled7 = var14;
      this.enabled8 = var15;
      this.itemStack = var16;
   }
}
