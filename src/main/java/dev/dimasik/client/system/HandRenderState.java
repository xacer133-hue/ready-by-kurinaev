package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class HandRenderState {
   @FieldName("matrices")
   public PoseStack poseStack;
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
   @FieldName("particles")
   public List<ScriptedParticle> scriptedParticleList;

   public void set(
      PoseStack var1,
      boolean var2,
      float var3,
      ItemStack var4,
      AbstractClientPlayer var5,
      InteractionHand var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      List<ScriptedParticle> var18
   ) {
      this.poseStack = var1;
      this.enabled = var2;
      this.value = var3;
      this.itemStack = var4;
      this.abstractClientPlayer = var5;
      this.interactionHand = var6;
      this.enabled2 = var7;
      this.value2 = var8;
      this.value3 = var9;
      this.value4 = var10;
      this.value5 = var11;
      this.enabled3 = var12;
      this.enabled4 = var13;
      this.enabled5 = var14;
      this.enabled6 = var15;
      this.enabled7 = var16;
      this.enabled8 = var17;
      this.scriptedParticleList = var18;
   }
}
