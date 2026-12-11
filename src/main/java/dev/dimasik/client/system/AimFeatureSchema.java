package dev.dimasik.client.system;

public final class AimFeatureSchema {
   public static final int TEXT_1 = 3;
   public static final int TEXT_2 = 60;
   public static final int TEXT_3 = 60;
   public static final int TEXT_4 = 15;
   public static final long TEXT_5 = 16666666L;
   public static final String TEXT_6 = "6db7f03c9fc49d2646ba07998b7de71785de353143059a7dd937552c0d3a9752";
   public static final String[] texts = new String[]{
      AimFeatureSchema.SAMPLE_DT_MS,
      AimFeatureSchema.WORLD_TICK_CHANGED,
      AimFeatureSchema.WORLD_TICK_PHASE,
      AimFeatureSchema.REL_POS_RIGHT,
      AimFeatureSchema.REL_POS_UP,
      AimFeatureSchema.REL_POS_FORWARD,
      AimFeatureSchema.DISTANCE,
      AimFeatureSchema.REL_VEL_RIGHT,
      AimFeatureSchema.REL_VEL_UP,
      AimFeatureSchema.REL_VEL_FORWARD,
      AimFeatureSchema.AIM_ERROR_YAW,
      AimFeatureSchema.AIM_ERROR_PITCH,
      AimFeatureSchema.YAW_VELOCITY,
      AimFeatureSchema.PITCH_VELOCITY,
      AimFeatureSchema.TARGET_RELATIVE_YAW,
      AimFeatureSchema.TARGET_RELATIVE_YAW2,
      AimFeatureSchema.TARGET_GROUND,
      AimFeatureSchema.TARGET_SPRINTING,
      AimFeatureSchema.TARGET_SNEAKING,
      AimFeatureSchema.TARGET_HURT_TIME,
      AimFeatureSchema.PLAYER_GROUND,
      AimFeatureSchema.PLAYER_SPRINTING,
      AimFeatureSchema.PLAYER_SNEAKING,
      AimFeatureSchema.INPUT_FORWARD,
      AimFeatureSchema.INPUT_BACK,
      AimFeatureSchema.INPUT_LEFT,
      AimFeatureSchema.INPUT_RIGHT,
      AimFeatureSchema.INPUT_JUMP,
      AimFeatureSchema.INPUT_ATTACK,
      AimFeatureSchema.EXACT_CROSSHAIR
   };
   public static final int count = texts.length;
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

   private AimFeatureSchema() {
   }
}
