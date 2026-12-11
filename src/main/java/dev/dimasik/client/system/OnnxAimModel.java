package dev.dimasik.client.system;

import com.mojang.blaze3d.platform.InputConstants;
import dev.dimasik.client.DimasikClient;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OnnxAimModel implements MinecraftAccess {
   private static final Logger logger = LoggerFactory.getLogger(OnnxAimModel.STANDALONE_ONNX_AIM);
   private static OnnxAimModel onnxAimModel;
   private final FramePacer framePacer = new FramePacer();
   private final RateLimiter rateLimiter = new RateLimiter();
   private AimModelConfig aimModelConfig;
   private OnnxModelRunner onnxModelRunner;
   private ClientLevel level;
   private boolean enabled;
   private boolean enabled2;
   private boolean enabled3;
   private boolean enabled4;
   private static final String ONNX_AIM_INITIALIZED = "ONNX Aim initialized: rate={} Hz, sequence={}, horizon={}, features={}";
   private static final String DISABLED = "выключен";
   private static final String STANDALONE_ONNX_AIM = "standalone-onnx-aim-60hz";

   private void onRender(float var1) {
      if (this.enabled
         && mc.player != null
         && mc.level != null
         && mc.gui.screen() == null
         && mc.isWindowActive()
         && mc.mouseHandler.isMouseGrabbed()) {
         long var2 = System.nanoTime();
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getAura().getEntity() instanceof AbstractClientPlayer var4) {
            this.onnxModelRunner.updateTarget(var4, var1, var2);
         } else {
            this.onnxModelRunner.reset();
         }
      } else {
         this.shutdown();
      }
   }

   private void handleKeys() {
      boolean var1 = InputConstants.isKeyDown(mc.getWindow(), 295);
      boolean var2 = InputConstants.isKeyDown(mc.getWindow(), 298);
      if (var1 && !this.enabled2) {
         this.toggle();
      }

      if (var2 && !this.enabled3) {
         this.disable();
      }

      this.enabled2 = var1;
      this.enabled3 = var2;
   }

   private void showMessage(String var1) {
      if (mc.player != null) {
         mc.player.sendOverlayMessage(Component.literal(var1 + ""));
      }
   }

   public static void setYaw(float var0) {
      OnnxAimModel var1 = onnxAimModel;
      if (var1 != null) {
         var1.onRender(var0);
      }
   }

   public void close() {
      this.enabled = false;
      if (this.onnxModelRunner != null) {
         this.onnxModelRunner.close();
      }

      if (onnxAimModel == this) {
         onnxAimModel = null;
      }
   }

   public void initialize() {
      onnxAimModel = this;
      this.reload(false);
      logger.info(ONNX_AIM_INITIALIZED, new Object[]{60, 60, 15, AimFeatureSchema.count});
   }

   private void disable() {
      boolean var1 = this.enabled;
      this.enabled = false;
      this.reload(var1);
      this.showMessage(this.onnxModelRunner.hasModel() ? this.onnxModelRunner.getModelKind() + "" : this.onnxModelRunner.getText() + "");
   }

   public void update() {
      this.handleKeys();
      if (mc.level != this.level) {
         this.level = mc.level;
         this.shutdown();
      }
   }

   private void reload(boolean var1) {
      if (this.onnxModelRunner != null) {
         this.onnxModelRunner.close();
      }

      this.aimModelConfig = AimModelConfig.load(logger);
      this.onnxModelRunner = new OnnxModelRunner(this.aimModelConfig, logger);
      boolean var2 = this.onnxModelRunner.loadModel();
      this.enabled = var2 && (var1 || this.aimModelConfig.enabled);
      this.shutdown();
   }

   private void toggle() {
      if (this.enabled) {
         this.enabled = false;
         this.shutdown();
         this.showMessage(DISABLED);
      } else if (!this.onnxModelRunner.hasModel() && !this.onnxModelRunner.loadModel()) {
         this.showMessage(this.onnxModelRunner.getText() + "");
      } else {
         this.enabled = true;
         this.shutdown();
         this.showMessage(this.onnxModelRunner.getModelKind() + "");
      }
   }

   private void shutdown() {
      this.framePacer.reset();
      this.rateLimiter.reset();
      this.enabled4 = false;
      if (this.onnxModelRunner != null) {
         this.onnxModelRunner.reset();
      }
   }
}
