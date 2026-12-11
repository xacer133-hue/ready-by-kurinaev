package dev.dimasik.client.system;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class ScriptedParticle {
   private int count = 0;
   private Consumer<ScriptedParticle> consumer = null;
   public String text;
   public String text2;
   public boolean enabled = false;
   private boolean enabled2 = true;
   private final String text3;
   private double amount = 0.0;
   private double amount2 = 0.0;
   private double amount3 = 0.0;
   public double amount4;
   public double amount5;
   public double amount6;
   public double amount7;
   public double amount8;
   public double amount9;
   private double amount10;
   private double amount11;
   public double amount12;
   public double amount13;
   public double amount14;
   public double amount15;
   public double amount16;
   public double amount17;
   public double amount18;
   private boolean enabled3;
   public InteractionHand interactionHand;
   private double amount19;
   private Identifier identifier;
   private List<Identifier> identifierList;
   public PoseStack poseStack;
   public Iterator<Identifier> iterator;
   private static final double TEXT_1 = 255.0;
   private static final float TEXT_2 = 30.0F;
   private static final float TEXT_3 = 0.1F;
   private static final double TEXT_4 = 9999.0;
   private static final float TEXT_5 = 0.1F;
   private static final double TEXT_6 = 0.9;
   private static final double TEXT_7 = 0.01;
   private static final String SCALE = "SCALE";
   private static final double TEXT_8 = 0.03;
   private static final double TEXT_9 = 0.07;
   private static final String OPACITY = "OPACITY";
   private static final float TEXT_10 = 10.0F;
   private static final double TEXT_11 = 255.0;
   private static final String SPAWN = "SPAWN";
   private static final String KEYFRAME = "KEYFRAME";
   private static final String ADDITIVE = "ADDITIVE";
   private static final String CUTOUT_L = "CUTOUT_L";
   private static final double TEXT_12 = 0.25;

   public ScriptedParticle(
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26,
      Identifier var28,
      String var29,
      InteractionHand var30,
      String var31,
      String var32,
      double var33,
      double var35,
      Consumer<ScriptedParticle> var37,
      PoseStack var38
   ) {
      this(
         var1,
         var2,
         var4,
         var6,
         var8,
         var10,
         var12,
         var14,
         var16,
         var18,
         var20,
         var22,
         var24,
         var26,
         var28,
         new ArrayList<>(),
         var29,
         var30,
         var31,
         var32,
         var33,
         var35,
         var37,
         var38
      );
   }

   private ScriptedParticle(
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26,
      Identifier var28,
      List<Identifier> var29,
      String var30,
      InteractionHand var31,
      String var32,
      String var33,
      double var34,
      double var36,
      Consumer<ScriptedParticle> var38,
      PoseStack var39
   ) {
      this.amount10 = TEXT_1;
      this.amount11 = 0.0;
      this.amount12 = 1.0;
      this.amount19 = 0.0;
      this.identifierList = new ArrayList<>();
      this.poseStack = null;
      this.amount3 = var34;
      this.enabled3 = var1;
      this.text = var32;
      this.text3 = var33;
      this.text2 = var30;
      this.interactionHand = var31;
      this.consumer = var38;
      this.amount4 = var2;
      this.amount5 = var4;
      this.amount6 = var6;
      this.amount10 = var36;
      this.amount7 = var8;
      this.amount8 = var10;
      this.amount9 = var12;
      this.amount13 = var14;
      this.amount14 = var16;
      this.amount15 = var18;
      this.amount16 = var20;
      this.amount17 = var22;
      this.amount18 = var24;
      this.amount12 = var26;
      this.identifier = var28;
      this.identifierList = var29;
      this.iterator = var29.iterator();
      this.poseStack = var39;
   }

   public ScriptedParticle(
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26,
      Identifier var28,
      String var29,
      InteractionHand var30,
      String var31,
      String var32,
      double var33,
      double var35
   ) {
      this(
         var1,
         var2,
         var4,
         var6,
         var8,
         var10,
         var12,
         var14,
         var16,
         var18,
         var20,
         var22,
         var24,
         var26,
         var28,
         new ArrayList<>(),
         var29,
         var30,
         var31,
         var32,
         var33,
         var35,
         null,
         null
      );
   }

   public ScriptedParticle(
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26,
      Identifier var28,
      String var29,
      InteractionHand var30,
      String var31,
      String var32,
      double var33,
      double var35,
      Consumer<ScriptedParticle> var37
   ) {
      this(
         var1,
         var2,
         var4,
         var6,
         var8,
         var10,
         var12,
         var14,
         var16,
         var18,
         var20,
         var22,
         var24,
         var26,
         var28,
         new ArrayList<>(),
         var29,
         var30,
         var31,
         var32,
         var33,
         var35,
         var37,
         null
      );
   }

   public ScriptedParticle(
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26,
      Identifier var28,
      List<Identifier> var29,
      String var30,
      InteractionHand var31,
      String var32,
      String var33,
      double var34,
      double var36,
      Consumer<ScriptedParticle> var38
   ) {
      this(
         var1,
         var2,
         var4,
         var6,
         var8,
         var10,
         var12,
         var14,
         var16,
         var18,
         var20,
         var22,
         var24,
         var26,
         var28,
         var29,
         var30,
         var31,
         var32,
         var33,
         var34,
         var36,
         var38,
         null
      );
   }

   public void render(PoseStack var1, SubmitNodeCollector var2, int var3, AbstractClientPlayer var4, float var5) {
      if (!this.enabled) {
         var1.pushPose();
         var1.translate(this.amount4, this.amount5, this.amount6);
         var1.scale((float)this.amount11, (float)this.amount11, (float)this.amount11);
         RenderType var6 = ADDITIVE.equals(this.text3) ? FireScreenEffect.getRenderType(this.identifier) : RenderTypes.breezeWind(this.identifier, 0.0F, 0.0F);
         Matrix4f var7 = var1.last().pose();
         Vector3f var8 = new Vector3f();
         Vector3f var9 = new Vector3f();
         Quaternionf var10 = new Quaternionf();
         var7.getTranslation(var8);
         var7.getUnnormalizedRotation(var10);
         var7.getScale(var9);
         var7.identity().translate(var8).scale(var9).rotate(Minecraft.getInstance().gameRenderer.mainCamera().rotation());
         var7.rotate(new Quaternionf().rotateX((float)Math.toRadians(this.amount13)));
         var7.rotate(new Quaternionf().rotateY((float)Math.toRadians(this.amount14)));
         var7.rotate(new Quaternionf().rotateZ((float)Math.toRadians(this.amount15)));
         Matrix3f var11 = var1.last().normal();
         if (Objects.equals(this.text3, CUTOUT_L)) {
            var3 = LightCoordsUtil.pack(15, 15);
         }

         double var12 = TEXT_12;
         Vector3f var14 = new Vector3f(0.0F, 0.0F, 1.0F);
         var14.mul(var11);
         int var15 = var3;
         var2.submitCustomGeometry(
            var1,
            var6,
            (var5x, var6x) -> {
               int var7x = Math.clamp((int)this.amount10, 0, 255);
               var6x.addVertex(var5x, (float)var12, (float)var12, 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(1.0F, 0.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(var15)
                  .setNormal(var14.x, var14.y, var14.z);
               var6x.addVertex(var5x, (float)(-var12), (float)var12, 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(0.0F, 0.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(var15)
                  .setNormal(var14.x, var14.y, var14.z);
               var6x.addVertex(var5x, (float)(-var12), (float)(-var12), 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(0.0F, 1.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(var15)
                  .setNormal(var14.x, var14.y, var14.z);
               var6x.addVertex(var5x, (float)var12, (float)(-var12), 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(1.0F, 1.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(var15)
                  .setNormal(var14.x, var14.y, var14.z);
            }
         );
         var1.popPose();
      }
   }

   public void update() {
      if (!this.enabled) {
         float var1 = EmbeddedPackInitializer.value3 * TEXT_2;
         this.amount3 = this.amount3 - TEXT_3 * var1;
         this.amount3 = Math.clamp(this.amount3, 0.0, TEXT_4);
         this.amount19 = this.amount19 + TEXT_5 * var1;
         this.amount4 = this.amount4 + this.amount7 * var1;
         this.amount5 = this.amount5 + this.amount8 * var1;
         this.amount6 = this.amount6 + this.amount9 * var1;
         double var2 = Math.pow(TEXT_6, var1);
         this.amount7 *= var2;
         this.amount8 *= var2;
         this.amount9 *= var2;
         LocalPlayer var4 = Minecraft.getInstance().player;
         double var5 = var4.getYRot();
         double var7 = Math.toRadians(var5);
         double var9 = -Math.sin(var7);
         double var11 = Math.cos(var7);
         Vec3 var13 = var4.getDeltaMovement();
         double var14 = var13.x * var9 + var13.z * var11;
         double var16 = var4.getDeltaMovement().normalize().x * var11 - var13.z * var9;
         if (this.enabled3) {
            this.amount8 = this.amount8 - TEXT_7 * var1;
         }

         this.amount13 = this.amount13 + this.amount16 * var1;
         this.amount14 = this.amount14 + this.amount17 * var1;
         this.amount15 = this.amount15 + this.amount18 * var1;
         if (!this.identifierList.isEmpty() && this.iterator.hasNext() && Minecraft.getInstance().player.tickCount % 4 == 0 && var4.tickCount != this.count) {
            this.identifier = this.iterator.next();
         }

         if (this.text == SCALE) {
            if (!this.enabled2 && this.amount3 == 0.0) {
               this.amount11 = this.amount11 - TEXT_8 * var1;
               if (this.amount11 <= 0.0) {
                  this.enabled = true;
               }
            } else {
               this.amount11 = this.amount11 + TEXT_9 * var1;
               if (this.amount11 >= this.amount12) {
                  this.amount11 = this.amount12;
                  this.enabled2 = false;
               }
            }
         } else if (this.text == OPACITY) {
            if (!this.enabled2 && this.amount3 == 0.0) {
               this.amount10 = this.amount10 - TEXT_10 * var1;
               if (this.amount10 <= 0.0) {
                  this.enabled = true;
                  this.amount10 = 0.0;
               }
            } else {
               this.amount11 = this.amount12;
               this.enabled2 = false;
               this.amount10 = TEXT_11;
            }
         } else if (this.text == SPAWN) {
            if (!this.enabled2 && this.amount3 == 0.0) {
               this.enabled = true;
            } else {
               this.amount11 = this.amount12;
               this.enabled2 = false;
            }
         } else if (this.text == KEYFRAME) {
            if (!this.enabled2 && !this.iterator.hasNext()) {
               this.enabled = true;
            } else {
               this.amount11 = this.amount12;
               this.enabled2 = false;
            }
         }

         if (this.consumer != null) {
            this.consumer.accept(this);
         }

         this.count = var4.tickCount;
      }
   }
}
