package dev.dimasik.client.system;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class AimFeatureExtractor {
   public static final int TEXT_1 = 30;
   public static final int TEXT_2 = 0;
   public static final int TEXT_3 = 12;
   public static final int TEXT_4 = 13;
   private static final String[] texts = new String[]{
      AimFeatureExtractor.SAMPLE_DT_MS,
      AimFeatureExtractor.WORLD_TICK_CHANGED,
      AimFeatureExtractor.WORLD_TICK_PHASE,
      AimFeatureExtractor.REL_POS_RIGHT,
      AimFeatureExtractor.REL_POS_UP,
      AimFeatureExtractor.REL_POS_FORWARD,
      AimFeatureExtractor.DISTANCE,
      AimFeatureExtractor.REL_VEL_RIGHT,
      AimFeatureExtractor.REL_VEL_UP,
      AimFeatureExtractor.REL_VEL_FORWARD,
      AimFeatureExtractor.AIM_ERROR_YAW,
      AimFeatureExtractor.AIM_ERROR_PITCH,
      AimFeatureExtractor.YAW_VELOCITY,
      AimFeatureExtractor.PITCH_VELOCITY,
      AimFeatureExtractor.TARGET_RELATIVE_YAW,
      AimFeatureExtractor.TARGET_RELATIVE_YAW2,
      AimFeatureExtractor.TARGET_GROUND,
      AimFeatureExtractor.TARGET_SPRINTING,
      AimFeatureExtractor.TARGET_SNEAKING,
      AimFeatureExtractor.TARGET_HURT_TIME,
      AimFeatureExtractor.PLAYER_GROUND,
      AimFeatureExtractor.PLAYER_SPRINTING,
      AimFeatureExtractor.PLAYER_SNEAKING,
      AimFeatureExtractor.INPUT_FORWARD,
      AimFeatureExtractor.INPUT_BACK,
      AimFeatureExtractor.INPUT_LEFT,
      AimFeatureExtractor.INPUT_RIGHT,
      AimFeatureExtractor.INPUT_JUMP,
      AimFeatureExtractor.INPUT_ATTACK,
      AimFeatureExtractor.EXACT_CROSSHAIR
   };
   private static final String POLICY_BIN_HAS = "policy.bin has a different raw feature schema";
   private static final String EXPECTED_30_RAW = "Expected 30 raw features from Aim60FeatureExtractor";
   private static final String SAMPLE_DT_MS = "sample_dt_ms";
   private static final String WORLD_TICK_CHANGED = "world_tick_changed";
   private static final String WORLD_TICK_PHASE = "world_tick_phase";
   private static final String REL_POS_RIGHT = "rel_pos_right";
   private static final String REL_POS_UP = "rel_pos_up";
   private static final String REL_POS_FORWARD = "rel_pos_forward";
   private static final String DISTANCE = "distance";
   private static final String REL_VEL_RIGHT = "rel_vel_right";
   private static final String REL_VEL_UP = "rel_vel_up";
   private static final String REL_VEL_FORWARD = "rel_vel_forward";
   private static final String AIM_ERROR_YAW = "aim_error_yaw";
   private static final String AIM_ERROR_PITCH = "aim_error_pitch";
   private static final String YAW_VELOCITY = "yaw_velocity";
   private static final String PITCH_VELOCITY = "pitch_velocity";
   private static final String TARGET_RELATIVE_YAW = "target_relative_yaw_sin";
   private static final String TARGET_RELATIVE_YAW2 = "target_relative_yaw_cos";
   private static final String TARGET_GROUND = "target_on_ground";
   private static final String TARGET_SPRINTING = "target_sprinting";
   private static final String TARGET_SNEAKING = "target_sneaking";
   private static final String TARGET_HURT_TIME = "target_hurt_time";
   private static final String PLAYER_GROUND = "player_on_ground";
   private static final String PLAYER_SPRINTING = "player_sprinting";
   private static final String PLAYER_SNEAKING = "player_sneaking";
   private static final String INPUT_FORWARD = "input_forward";
   private static final String INPUT_BACK = "input_back";
   private static final String INPUT_LEFT = "input_left";
   private static final String INPUT_RIGHT = "input_right";
   private static final String INPUT_JUMP = "input_jump";
   private static final String INPUT_ATTACK = "input_attack";
   private static final String EXACT_CROSSHAIR = "exact_crosshair";

   public static void validateModel(FaceModelLoader var0, int var1) {
      if (!Arrays.equals(texts, var0.getTexts())) {
         throw new IllegalArgumentException(POLICY_BIN_HAS);
      }

      if (var1 != 30) {
         throw new IllegalArgumentException(var1 + "");
      }
   }

   public static Map<String, Float> extractFeatures(float[] var0) {
      if (var0 != null && var0.length == 30) {
         HashMap var1 = new HashMap(64);

         for (int var2 = 0; var2 < texts.length; var2++) {
            if (!Float.isFinite(var0[var2])) {
               throw new IllegalArgumentException(texts[var2] + "");
            }

            var1.put(texts[var2], var0[var2]);
         }

         return var1;
      } else {
         throw new IllegalArgumentException(EXPECTED_30_RAW);
      }
   }

   private AimFeatureExtractor() {
   }
}
