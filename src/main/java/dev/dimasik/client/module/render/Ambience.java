package dev.dimasik.client.module.render;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.module.Category;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.misc.HpHelper;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.ColorSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import dev.dimasik.client.setting.impl.SliderSetting;
import dev.dimasik.client.system.ModuleOption;
import dev.dimasik.client.system.RainRoofTexture;
import dev.dimasik.client.system.ColorHelper;
import dev.dimasik.client.system.PipelineBuilder;
import dev.dimasik.client.system.ThemeManager;
import dev.dimasik.client.system.MinecraftAccess;
import dev.dimasik.client.system.BufferBuilderPool;
import dev.dimasik.client.system.TimeSetting;
import dev.dimasik.client.system.EventListener;
import dev.dimasik.client.system.CameraUpdateEvent;
import dev.dimasik.client.system.VolumeFogRenderer;
import dev.dimasik.client.system.AuroraRenderer;
import dev.dimasik.client.system.GenericEvent;
import dev.dimasik.client.system.IdentifierFactory;
import dev.dimasik.client.system.ThemeColor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class Ambience extends Module {
   private final AuroraRenderer renderer = new AuroraRenderer();
   private final VolumeFogRenderer renderer2 = new VolumeFogRenderer();
   private final RainRoofTexture rainRoofTexture = new RainRoofTexture();
   private static final BlendFunction blendFunction = new BlendFunction(BlendFactor.DST_COLOR, BlendFactor.SRC_COLOR, BlendFactor.ZERO, BlendFactor.ONE);
   private static final int TEXT_310 = 240;
   private static final int TEXT_410 = 80;
   private static final int TEXT_5 = 160;
   private static final int TEXT_6 = 32;
   private static final int TEXT_7 = 48;
   private static final int TEXT_8 = 144;
   private static final long TEXT_9 = 131072L;
   private static final int TEXT_10 = 1;
   private static final int TEXT_11 = 64;
   private static final int TEXT_12 = 8192;
   private static final int TEXT_13 = 400;
   private static final int TEXT_14 = 2;
   private final RenderPipeline pipeline;
   private final RenderPipeline pipeline2;
   private final RenderPipeline pipeline3;
   private final RenderPipeline pipeline4;
   private final RenderPipeline pipeline5;
   private final RenderPipeline pipeline6;
   private final RenderPipeline pipeline7;
   private final RenderPipeline pipeline8;
   private final RenderPipeline pipeline9;
   private final RenderPipeline pipeline10;
   private final RenderPipeline pipeline11;
   private final RenderPipeline pipeline12;
   private final RenderPipeline pipeline13;
   private final RenderPipeline pipeline14;
   private final RenderPipeline pipeline15;
   private final RenderPipeline pipeline16;
   private final RenderPipeline pipeline17;
   private final RenderPipeline pipeline18;
   private GpuBuffer buffer;
   private int count;
   private float value;
   private TextureTarget textureTarget;
   private GpuBuffer buffer2;
   private GpuBuffer buffer3;
   private GpuBuffer buffer4;
   private GpuBuffer buffer5;
   private TextureTarget textureTarget2;
   private GpuBuffer buffer6;
   private int count2;
   private long time;
   private TextureTarget textureTarget3;
   private TextureTarget textureTarget4;
   private TextureTarget textureTarget5;
   private GpuBuffer buffer7;
   private GpuBuffer buffer8;
   private GpuBuffer buffer9;
   private GpuBuffer buffer10;
   private final GpuBuffer[] buffers;
   private final long[] times;
   private final GpuBuffer[] buffers2;
   private final List<Ambience.AmbienceBeam> ambienceBeamList;
   private final Matrix4f matrix;
   private final Matrix4f matrix2;
   private final Matrix4f matrix3;
   private final Matrix4f matrix4;
   private double amount;
   private long time2;
   private double amount2;
   private double amount3;
   private double amount4;
   private double amount5;
   private long time3;
   private long time4;
   private Vec3 position;
   private Vec3 position2;
   private int count3;
   private Vec3 position3;
   private Ambience.AmbienceSound ambienceSound;
   private final MultiChoiceSetting tuman;
   private final SliderSetting konetsTumana;
   private final SliderSetting nachaloTumana;
   private final CheckboxSetting autoColorUnder;
   private final ColorSetting colorTumana;
   private final MultiChoiceSetting sheyderNeba;
   private final SliderSetting intensivnostSheydera;
   private final SliderSetting speedSheydera;
   private final CheckboxSetting zvezdy;
   private final SliderSetting speedNeba;
   private final SliderSetting sizeNeba;
   private final SliderSetting intensivnostNeba;
   private final SliderSetting opacityNeba;
   private final SliderSetting strengthAvrory;
   private final SliderSetting speedAvrory;
   private final SliderSetting masshtabAvrory;
   private final SliderSetting zvezdyAvrory;
   private final ColorSetting colorAvrory1;
   private final ColorSetting colorAvrory2;
   private final CheckboxSetting vanilnoeSky;
   private final MultiChoiceSetting pogoda;
   private final TimeSetting time5;
   private final MultiChoiceSetting colorMira;
   private final ColorSetting ottenokMira;
   private final SliderSetting strengthTsvetaMira;
   private final SliderSetting intensivnostPogody;
   private final SliderSetting rangePogody;
   private final SliderSetting speedPadeniya;
   private final SliderSetting sizeChastitsPogody;
   private final SliderSetting speedVetra;
   private final SliderSetting directionVetra;
   private final CheckboxSetting effectsPogodyZemle;
   private final SliderSetting timeEffektaZemle;
   private final SliderSetting sizeEffektaZemle;
   private final ColorSetting colorDozhdya;
   private final ColorSetting colorSnega;
   private final CheckboxSetting lightning;
   private final SliderSetting speedPoyavleniya;
   private final SliderSetting countMolniy;
   private final CheckboxSetting soundsGroma;
   private final SliderSetting volumeGroma;
   private final CheckboxSetting udalyatClouds;
   private final EventListener<CameraUpdateEvent> eventListener;
   private final EventListener<GenericEvent> eventListener2;
   private static final String AMBIENCE = "Ambience";
   private static final String IZMENENIE_POGODY_MIRA = "Изменение погоды мира";
   private static final String DIMASIK_WEATHER_PARTICLES = "dimasik/weather_particles";
   private static final String WEATHER_PARTICLES = "weather_particles";
   private static final String WEATHER_PARTICLES2 = "weather_particles";
   private static final String WEATHER = "Weather";
   private static final String FOG = "Fog";
   private static final String DIMASIK_WEATHER_RAIN = "dimasik/weather_rain";
   private static final String WEATHER_PARTICLES3 = "weather_particles";
   private static final String WEATHER_PARTICLES4 = "weather_particles";
   private static final String DIMASIK_RAIN = "DIMASIK_RAIN";
   private static final String WEATHER2 = "Weather";
   private static final String FOG2 = "Fog";
   private static final String RAINROOF = "RainRoof";
   private static final String ROOFSAMPLER = "RoofSampler";
   private static final String DIMASIK_WEATHER_RAIN2 = "dimasik/weather_rain_ground";
   private static final String WEATHER_GROUND = "weather_ground";
   private static final String WEATHER_GROUND2 = "weather_ground";
   private static final String DIMASIK_RAIN2 = "DIMASIK_RAIN";
   private static final String WEATHER3 = "Weather";
   private static final String FOG3 = "Fog";
   private static final String RAINROOF2 = "RainRoof";
   private static final String DEPTHSAMPLER = "DepthSampler";
   private static final String ROOFSAMPLER2 = "RoofSampler";
   private static final String DIMASIK_WEATHER_GROUND = "dimasik/weather_ground";
   private static final String WEATHER_GROUND3 = "weather_ground";
   private static final String WEATHER_GROUND4 = "weather_ground";
   private static final String WEATHER4 = "Weather";
   private static final String FOG4 = "Fog";
   private static final String DEPTHSAMPLER2 = "DepthSampler";
   private static final String DIMASIK_AMBIENCE_BLIZZARD = "dimasik/ambience_blizzard";
   private static final String HANDS_FULLSCREEN = "hands_fullscreen";
   private static final String AMBIENCE_BLIZZARD = "ambience_blizzard";
   private static final String BLIZZARD = "Blizzard";
   private static final String DEPTHSAMPLER3 = "DepthSampler";
   private static final String DIMASIK_AMBIENCE_SHADER = "dimasik/ambience_shader_fog";
   private static final String HANDS_FULLSCREEN2 = "hands_fullscreen";
   private static final String AMBIENCE_SHADER_FOG = "ambience_shader_fog";
   private static final String SHADERFOG = "ShaderFog";
   private static final String DEPTHSAMPLER4 = "DepthSampler";
   private static final String DIMASIK_SHADER_MIST = "dimasik/shader_mist_pulsar";
   private static final String HANDS_FULLSCREEN3 = "hands_fullscreen";
   private static final String SHADER_MIST_PULSAR = "shader_mist_pulsar";
   private static final String SHADERMIST = "ShaderMist";
   private static final String DEPTHSAMPLER5 = "DepthSampler";
   private static final String DIMASIK_SHADER_MIST2 = "dimasik/shader_mist_galaxy";
   private static final String HANDS_FULLSCREEN4 = "hands_fullscreen";
   private static final String SHADER_MIST_GALAXY = "shader_mist_galaxy";
   private static final String SHADERMIST2 = "ShaderMist";
   private static final String DEPTHSAMPLER6 = "DepthSampler";
   private static final String DIMASIK_SHADER_MIST3 = "dimasik/shader_mist_juice";
   private static final String HANDS_FULLSCREEN5 = "hands_fullscreen";
   private static final String SHADER_MIST_JUICE = "shader_mist_juice";
   private static final String SKYSHADERDATA = "SkyShaderData";
   private static final String DEPTHSAMPLER7 = "DepthSampler";
   private static final String DIMASIK_AMBIENCE_SHADER2 = "dimasik/ambience_shader_sky_composite";
   private static final String HANDS_FULLSCREEN6 = "hands_fullscreen";
   private static final String AMBIENCE_SHADER_SKY = "ambience_shader_sky_composite";
   private static final String SKYSAMPLER = "SkySampler";
   private static final String DEPTHSAMPLER8 = "DepthSampler";
   private static final String DIMASIK_AMBIENCE_WORLD = "dimasik/ambience_world_color";
   private static final String HANDS_FULLSCREEN7 = "hands_fullscreen";
   private static final String AMBIENCE_WORLD_COLOR = "ambience_world_color";
   private static final String WORLDCOLOR = "WorldColor";
   private static final String DIMASIK_AMBIENCE_LIGHTNING = "dimasik/ambience_lightning";
   private static final String AMBIENCE_LIGHTNING = "ambience_lightning";
   private static final String AMBIENCE_LIGHTNING2 = "ambience_lightning";
   private static final String LIGHTNING = "Lightning";
   private static final String DIMASIK_AMBIENCE_LIGHTNING2 = "dimasik/ambience_lightning_core";
   private static final String AMBIENCE_LIGHTNING3 = "ambience_lightning";
   private static final String AMBIENCE_LIGHTNING_CORE = "ambience_lightning_core";
   private static final String LIGHTNING2 = "Lightning";
   private static final String DIMASIK_AMBIENCE_LIGHTNING3 = "dimasik/ambience_lightning_flash";
   private static final String HANDS_FULLSCREEN8 = "hands_fullscreen";
   private static final String AMBIENCE_LIGHTNING_FLASH = "ambience_lightning_flash";
   private static final String LIGHTNINGFLASH = "LightningFlash";
   private static final String DEPTHSAMPLER9 = "DepthSampler";
   private static final String DIMASIK_WEATHER_GROUND2 = "dimasik/weather_ground_composite";
   private static final String HANDS_PASS = "hands_pass";
   private static final String WEATHER_GROUND_COMPOSITE = "weather_ground_composite";
   private static final String SAMPLER0 = "Sampler0";
   private static final String DIMASIK_AMBIENCE_LIGHTNING4 = "dimasik/ambience_lightning_glow_mask";
   private static final String HANDS_FULLSCREEN9 = "hands_fullscreen";
   private static final String AMBIENCE_LIGHTNING_GLOW = "ambience_lightning_glow_mask";
   private static final String INSAMPLER = "InSampler";
   private static final String DIMASIK_AMBIENCE_LIGHTNING5 = "dimasik/ambience_lightning_glow_blur";
   private static final String HANDS_FULLSCREEN10 = "hands_fullscreen";
   private static final String AMBIENCE_LIGHTNING_GLOW2 = "ambience_lightning_glow_blur";
   private static final String LIGHTNINGGLOWBLUR = "LightningGlowBlur";
   private static final String INSAMPLER2 = "InSampler";
   private static final String DIMASIK_AMBIENCE_LIGHTNING6 = "dimasik/ambience_lightning_glow_composite";
   private static final String HANDS_FULLSCREEN11 = "hands_fullscreen";
   private static final String AMBIENCE_LIGHTNING_GLOW3 = "ambience_lightning_glow_composite";
   private static final String LIGHTNINGGLOWCOMPOSITE = "LightningGlowComposite";
   private static final String BLOOMSAMPLER = "BloomSampler";
   private static final int count4 = Integer.MIN_VALUE;
   private static final long TEXT_15 = -1L;
   private static final String TUMAN = "Туман";
   private static final String NONE_NE_DELAT = "Ничего не делать";
   private static final String OCHISTIT = "Очистить";
   private static final String PEREOPREDELIT = "Переопределить";
   private static final String KONETS_TUMANA = "Конец тумана";
   private static final float TEXT_16 = 0.1F;
   private static final float TEXT_17 = 1.5F;
   private static final float TEXT_18 = 0.1F;
   private static final String NACHALO_TUMANA = "Начало тумана";
   private static final float TEXT_19 = 0.5F;
   private static final float TEXT_20 = 0.1F;
   private static final float TEXT_21 = 1.4F;
   private static final float TEXT_22 = 0.1F;
   private static final String AUTO_COLOR_UNDER = "Авто цвет под тему";
   private static final String COLOR_TUMANA = "Цвет тумана";
   private static final String SHEYDER_NEBA = "Шейдер неба";
   private static final String NONE = "Ничего";
   private static final String PULSAR = "Пульсар";
   private static final String GALAKTIKA = "Галактика";
   private static final String SOK = "Сок";
   private static final String KOSMOS = "Космос";
   private static final String MLECHNYY_PUT = "Млечный Путь";
   private static final String PURPLE = "Purple";
   private static final String AVRORA = "Аврора";
   private static final String AVRORA_2 = "Аврора 2";
   private static final String TUMANNOST = "Туманность";
   private static final String PLAZMA = "Плазма";
   private static final String ISTOCHNIK = "Источник";
   private static final String NEBULA = "Небула";
   private static final String INTENSIVNOST_SHEYDERA = "Интенсивность шейдера";
   private static final float TEXT_23 = 1.5F;
   private static final float TEXT_24 = 0.05F;
   private static final String SPEED_SHEYDERA = "Скорость шейдера";
   private static final float TEXT_25 = 0.1F;
   private static final float TEXT_26 = 5.0F;
   private static final float TEXT_27 = 0.05F;
   private static final String ZVEZDY = "Звёзды";
   private static final String SPEED_NEBA = "Скорость неба";
   private static final float TEXT_28 = 0.1F;
   private static final float TEXT_29 = 5.0F;
   private static final float TEXT_30 = 0.1F;
   private static final String SIZE_NEBA = "Размер неба";
   private static final float TEXT_31 = 5.0F;
   private static final float TEXT_32 = 20.0F;
   private static final float TEXT_33 = 0.5F;
   private static final String INTENSIVNOST_NEBA = "Интенсивность неба";
   private static final float TEXT_34 = 0.01F;
   private static final float TEXT_35 = 0.001F;
   private static final float TEXT_36 = 0.05F;
   private static final float TEXT_37 = 0.001F;
   private static final String OPACITY_NEBA = "Прозрачность неба";
   private static final float TEXT_38 = 0.3F;
   private static final float TEXT_39 = 0.05F;
   private static final String STRENGTH_AVRORY = "Сила Авроры";
   private static final float TEXT_40 = 0.1F;
   private static final float TEXT_41 = 0.05F;
   private static final String SPEED_AVRORY = "Скорость Авроры";
   private static final float TEXT_42 = 0.1F;
   private static final float TEXT_43 = 3.0F;
   private static final float TEXT_44 = 0.1F;
   private static final String MASSHTAB_AVRORY = "Масштаб Авроры";
   private static final float TEXT_45 = 1.1F;
   private static final float TEXT_46 = 0.45F;
   private static final float TEXT_47 = 3.0F;
   private static final float TEXT_48 = 0.05F;
   private static final String ZVEZDY_AVRORY = "Звёзды Авроры";
   private static final float TEXT_49 = 0.75F;
   private static final float TEXT_50 = 0.05F;
   private static final String COLOR_AVRORY_1 = "Цвет Авроры 1";
   private static final int TEXT_51 = -8788225;
   private static final String COLOR_AVRORY_2 = "Цвет Авроры 2";
   private static final int TEXT_52 = -34074;
   private static final String VANILNOE_SKY = "Ванильное небо";
   private static final String POGODA = "Погода";
   private static final String NONE_NE_DELAT2 = "Ничего не делать";
   private static final String OCHISTIT2 = "Очистить";
   private static final String RAIN = "Дождь";
   private static final String SNOW = "Снег";
   private static final String PURGA = "Пурга";
   private static final String TIME = "Время";
   private static final String OBYCHNOE = "Обычное";
   private static final String MORNING = "Утро";
   private static final String DAY = "День";
   private static final String EVENING = "Вечер";
   private static final String ZAKAT = "Закат";
   private static final String NIGHT = "Ночь";
   private static final String COLOR_MIRA = "Цвет мира";
   private static final String NONE2 = "Ничего";
   private static final String THEME = "Тема";
   private static final String SVOY = "Свой";
   private static final String OTTENOK_MIRA = "Оттенок мира";
   private static final String STRENGTH_TSVETA_MIRA = "Сила цвета мира";
   private static final float TEXT_53 = 0.08F;
   private static final float TEXT_54 = 0.25F;
   private static final float TEXT_55 = 0.01F;
   private static final String INTENSIVNOST_POGODY = "Интенсивность погоды";
   private static final float TEXT_56 = 0.65F;
   private static final float TEXT_57 = 0.1F;
   private static final float TEXT_58 = 0.05F;
   private static final String RANGE_POGODY = "Дальность погоды";
   private static final float TEXT_59 = 32.0F;
   private static final float TEXT_60 = 12.0F;
   private static final float TEXT_61 = 64.0F;
   private static final String SPEED_PADENIYA = "Скорость падения";
   private static final float TEXT_62 = 0.25F;
   private static final float TEXT_63 = 0.05F;
   private static final String SIZE_CHASTITS_POGODY = "Размер частиц погоды";
   private static final float TEXT_64 = 0.5F;
   private static final float TEXT_65 = 0.05F;
   private static final String SPEED_VETRA = "Скорость ветра";
   private static final float TEXT_66 = 1.5F;
   private static final float TEXT_67 = 12.0F;
   private static final float TEXT_68 = 0.1F;
   private static final String DIRECTION_VETRA = "Направление ветра";
   private static final float TEXT_69 = -180.0F;
   private static final float TEXT_70 = 180.0F;
   private static final float TEXT_71 = 5.0F;
   private static final String EFFECTS_POGODY_ZEMLE = "Эффекты погоды на земле";
   private static final String TIME_EFFEKTA_ZEMLE = "Время эффекта на земле";
   private static final float TEXT_72 = 0.6F;
   private static final float TEXT_73 = 0.15F;
   private static final float TEXT_74 = 1.5F;
   private static final float TEXT_75 = 0.05F;
   private static final String SIZE_EFFEKTA_ZEMLE = "Размер эффекта на земле";
   private static final float TEXT_76 = 0.45F;
   private static final float TEXT_77 = 0.15F;
   private static final float TEXT_78 = 1.2F;
   private static final float TEXT_79 = 0.05F;
   private static final String COLOR_DOZHDYA = "Цвет дождя";
   private static final int TEXT_80 = -4799020;
   private static final String COLOR_SNEGA = "Цвет снега";
   private static final String LIGHTNING3 = "Молнии";
   private static final String SPEED_POYAVLENIYA = "Скорость появления";
   private static final float TEXT_81 = 0.25F;
   private static final float TEXT_82 = 4.0F;
   private static final float TEXT_83 = 0.05F;
   private static final String COUNT_MOLNIY = "Количество молний";
   private static final float TEXT_84 = 6.0F;
   private static final String SOUNDS_GROMA = "Звуки грома";
   private static final String VOLUME_GROMA = "Громкость грома";
   private static final float TEXT_85 = 0.5F;
   private static final float TEXT_86 = 0.05F;
   private static final String UDALYAT_CLOUDS = "Удалять Облака";
   private static final String SETTINGS4 = "Settings";
   private static final String SETTINGS22 = "Settings";
   private static final String SHEYDERNOE_SKY = "Шейдерное небо";
   private static final String SHEYDERNOE_SKY2 = "Шейдерное небо";
   private static final String PULSAR2 = "Пульсар";
   private static final String SHEYDER_TUMANA = "Шейдер тумана";
   private static final String SHEYDER_TUMANA2 = "Шейдер тумана";
   private static final String NONE3 = "Ничего";
   private static final String OCHISTIT3 = "Очистить";
   private static final String PEREOPREDELIT2 = "Переопределить";
   private static final String NONE_NE_DELAT3 = "Ничего не делать";
   private static final String RAIN2 = "Дождь";
   private static final float TEXT_87 = 0.4F;
   private static final String RAIN3 = "Дождь";
   private static final String SNOW2 = "Снег";
   private static final String PURGA2 = "Пурга";
   private static final String PURGA3 = "Пурга";
   private static final String NONE_NE_DELAT4 = "Ничего не делать";
   private static final float value2 = 1.0E7F;
   private static final float value3 = 1.0E7F;
   private static final float TEXT_88 = 16.0F;
   private static final float value4 = 1.0E7F;
   private static final float value5 = 1.0000001E7F;
   private static final int TEXT_89 = -16777216;
   private static final float TEXT_90 = 0.1F;
   private static final float TEXT_91 = 0.85F;
   private static final float TEXT_92 = 0.38F;
   private static final float TEXT_93 = 0.12F;
   private static final int TEXT_94 = -3418914;
   private static final float TEXT_95 = 96.0F;
   private static final float TEXT_96 = 16.0F;
   private static final float TEXT_97 = 16.0F;
   private static final float TEXT_98 = 4.0F;
   private static final float TEXT_99 = 8.0F;
   private static final long TEXT_100 = 240000L;
   private static final float TEXT_101 = 20.0F;
   private static final long TEXT_102 = -1L;
   private static final String THEME2 = "Тема";
   private static final int TEXT_103 = -16777216;
   private static final float TEXT_104 = 0.2126F;
   private static final float TEXT_105 = 0.7152F;
   private static final float TEXT_106 = 0.0722F;
   private static final float TEXT_107 = 0.08F;
   private static final float TEXT_108 = 0.32F;
   private static final float TEXT_109 = 0.32F;
   private static final float TEXT_110 = 0.32F;
   private static final String WORLDCOLOR2 = "WorldColor";
   private static final String NONE4 = "Ничего";
   private static final long TEXT_111 = 16L;
   private static final int count5 = Integer.MIN_VALUE;
   private static final int count6 = Integer.MIN_VALUE;
   private static final float TEXT_112 = 0.25F;
   private static final float TEXT_113 = 0.25F;
   private static final float TEXT_114 = 0.25F;
   private static final double TEXT_115 = 255.0;
   private static final String SKYSAMPLER2 = "SkySampler";
   private static final String DEPTHSAMPLER10 = "DepthSampler";
   private static final float TEXT_116 = 1000.0F;
   private static final float TEXT_117 = 0.999999F;
   private static final String DEPTHSAMPLER11 = "DepthSampler";
   private static final String SHADERMIST3 = "ShaderMist";
   private static final float TEXT_118 = 1000.0F;
   private static final int TEXT_119 = -16777216;
   private static final int TEXT_120 = -16777216;
   private static final float TEXT_121 = 0.5F;
   private static final int TEXT_122 = -16777216;
   private static final String DEPTHSAMPLER12 = "DepthSampler";
   private static final String SKYSHADERDATA2 = "SkyShaderData";
   private static final String AMBIENCE_SHADER_SKY2 = "Ambience shader sky layer";
   private static final long TEXT_123 = 80L;
   private static final long TEXT_124 = 240L;
   private static final long TEXT_125 = 160L;
   private static final long TEXT_126 = -1L;
   private static final long TEXT_127 = 240000L;
   private static final float TEXT_128 = 20.0F;
   private static final String ISTOCHNIK2 = "Источник";
   private static final String NEBULA2 = "Небула";
   private static final String KOSMOS2 = "Космос";
   private static final String PURPLE2 = "Purple";
   private static final String AVRORA2 = "Аврора";
   private static final String PLAZMA2 = "Плазма";
   private static final String MLECHNYY_PUT2 = "Млечный Путь";
   private static final int TEXT_129 = -16777216;
   private static final int TEXT_130 = -16777216;
   private static final float TEXT_131 = 0.5F;
   private static final int TEXT_132 = -16777216;
   private static final int TEXT_133 = -16777216;
   private static final long TEXT_134 = 1000000L;
   private static final float TEXT_135 = 1000.0F;
   private static final float TEXT_136 = 0.999999F;
   private static final float TEXT_137 = 0.5222222F;
   private static final String DEPTHSAMPLER13 = "DepthSampler";
   private static final String SHADERFOG2 = "ShaderFog";
   private static final String PURGA4 = "Пурга";
   private static final float TEXT_138 = 4.0F;
   private static final float TEXT_139 = 3.5F;
   private static final float TEXT_140 = 0.7F;
   private static final float TEXT_141 = 2.2F;
   private static final float TEXT_142 = 0.23F;
   private static final float TEXT_143 = 1.7F;
   private static final float TEXT_144 = 3.0F;
   private static final float TEXT_145 = 0.11F;
   private static final float TEXT_146 = 14.0F;
   private static final float TEXT_147 = 12.0F;
   private static final float TEXT_148 = 0.55F;
   private static final float TEXT_149 = 1.25F;
   private static final double TEXT_150 = 4096.0;
   private static final double TEXT_151 = 4096.0;
   private static final double TEXT_152 = 4096.0;
   private static final double TEXT_153 = 4096.0;
   private static final String DEPTHSAMPLER14 = "DepthSampler";
   private static final String BLIZZARD2 = "Blizzard";
   private static final float value6 = 2.0E9F;
   private static final float TEXT_154 = 0.52F;
   private static final float TEXT_155 = 0.001F;
   private static final int TEXT_156 = -16777216;
   private static final float TEXT_157 = 0.28F;
   private static final float TEXT_158 = 0.72F;
   private static final float TEXT_159 = 0.34F;
   private static final float TEXT_160 = 3.8F;
   private static final float TEXT_161 = 4.6F;
   private static final float TEXT_162 = 0.105F;
   private static final float TEXT_163 = 0.034F;
   private static final float TEXT_164 = 0.27F;
   private static final long TEXT_165 = 48L;
   private static final String DEPTHSAMPLER15 = "DepthSampler";
   private static final String LIGHTNINGFLASH2 = "LightningFlash";
   private static final float value7 = 1.0E-4F;
   private static final float TEXT_166 = 0.5F;
   private static final float TEXT_167 = 0.5F;
   private static final float TEXT_168 = 0.5F;
   private static final float TEXT_169 = 0.5F;
   private static final String AMBIENCE_LIGHTNING_GLOW4 = "Ambience lightning glow";
   private static final float TEXT_170 = 0.001F;
   private static final String INSAMPLER3 = "InSampler";
   private static final String BLOOMSAMPLER2 = "BloomSampler";
   private static final String LIGHTNINGGLOWCOMPOSITE2 = "LightningGlowComposite";
   private static final String INSAMPLER4 = "InSampler";
   private static final String LIGHTNINGGLOWBLUR2 = "LightningGlowBlur";
   private static final float TEXT_171 = 12.0F;
   private static final float TEXT_172 = 10.0F;
   private static final float TEXT_173 = 12.0F;
   private static final float TEXT_174 = 10.0F;
   private static final int TEXT_175 = -16777216;
   private static final int TEXT_176 = -16777216;
   private static final String AMBIENCE_LIGHTNING_GLOW5 = "Ambience lightning glow horizontal";
   private static final String AMBIENCE_LIGHTNING_GLOW6 = "Ambience lightning glow vertical";
   private static final long TEXT_177 = 32L;
   private static final long TEXT_178 = 32L;
   private static final long TEXT_179 = 48L;
   private static final double amount6 = 1.0E-8;
   private static final double TEXT_180 = 0.5;
   private static final double amount7 = 1.0E-8;
   private static final double amount8 = 1.0E-8;
   private static final double TEXT_181 = 2.0;
   private static final float TEXT_182 = 0.1F;
   private static final float TEXT_183 = 1.35F;
   private static final float TEXT_184 = 1.5F;
   private static final float TEXT_185 = -1.0F;
   private static final float TEXT_186 = -1.0F;
   private static final String LIGHTNING4 = "Lightning";
   private static final long TEXT_187 = 131072L;
   private static final long TEXT_188 = 144L;
   private static final double TEXT_189 = 343.0;
   private static final double TEXT_190 = 20.0;
   private static final double TEXT_191 = -1.7278759594743864;
   private static final double TEXT_192 = 1.7278759594743864;
   private static final double TEXT_193 = 52.0;
   private static final double TEXT_194 = 96.0;
   private static final double TEXT_195 = 6.0;
   private static final double TEXT_196 = 58.0;
   private static final double TEXT_197 = 92.0;
   private static final double TEXT_198 = 36.0;
   private static final double TEXT_199 = -8.0;
   private static final double TEXT_200 = 8.0;
   private static final double TEXT_201 = -8.0;
   private static final double TEXT_202 = 8.0;
   private static final double TEXT_203 = 0.5;
   private static final double TEXT_204 = 8.5;
   private static final double TEXT_205 = 8.5;
   private static final double TEXT_206 = 0.5;
   private static final float TEXT_207 = 0.68F;
   private static final double amount9 = Math.PI * 2;
   private static final float TEXT_208 = 0.7F;
   private static final double TEXT_209 = 1.35;
   private static final double TEXT_210 = 0.34;
   private static final double TEXT_211 = -0.65;
   private static final double TEXT_212 = 0.65;
   private static final double TEXT_213 = 1.7;
   private static final double TEXT_214 = 3.5;
   private static final double TEXT_215 = -0.65;
   private static final double TEXT_216 = 0.65;
   private static final float TEXT_217 = 0.18F;
   private static final double TEXT_218 = 0.5;
   private static final double TEXT_219 = 2.0;
   private static final double TEXT_220 = 0.57;
   private static final double TEXT_221 = 0.57;
   private static final double TEXT_222 = 0.82;
   private static final double TEXT_223 = 1.18;
   private static final float TEXT_224 = 0.25F;
   private static final float TEXT_225 = 0.25F;
   private static final double amount10 = 1.0E9;
   private static final float TEXT_226 = 0.045F;
   private static final float TEXT_227 = 0.045F;
   private static final float TEXT_228 = 0.095F;
   private static final float TEXT_229 = 0.165F;
   private static final float TEXT_230 = 0.095F;
   private static final float TEXT_231 = 0.07F;
   private static final float TEXT_232 = 0.58F;
   private static final float TEXT_233 = 0.52F;
   private static final float TEXT_234 = 0.165F;
   private static final float TEXT_235 = 0.355F;
   private static final float TEXT_236 = 0.58F;
   private static final float TEXT_237 = 3.0F;
   private static final String RAIN4 = "Дождь";
   private static final String SNOW3 = "Снег";
   private static final float value8 = 1.0E9F;
   private static final float TEXT_238 = 0.05F;
   private static final float TEXT_239 = 4.0F;
   private static final float TEXT_240 = 3.5F;
   private static final float TEXT_241 = 0.7F;
   private static final float TEXT_242 = 2.2F;
   private static final float TEXT_243 = 0.23F;
   private static final float TEXT_244 = 1.7F;
   private static final float TEXT_245 = 3.0F;
   private static final float TEXT_246 = 0.11F;
   private static final float TEXT_247 = 14.0F;
   private static final float TEXT_248 = -18.0F;
   private static final float TEXT_249 = -4.5F;
   private static final float TEXT_250 = 0.01F;
   private static final float TEXT_251 = 0.35F;
   private static final float value9 = 1.0E-4F;
   private static final float TEXT_252 = 18.0F;
   private static final float TEXT_253 = 4.5F;
   private static final float TEXT_254 = 1.8F;
   private static final float TEXT_255 = 0.001F;
   private static final float TEXT_256 = 1.1F;
   private static final float TEXT_257 = 20.0F;
   private static final float TEXT_258 = 48.0F;
   private static final float TEXT_259 = 64.0F;
   private static final float TEXT_260 = 0.5F;
   private static final double TEXT_261 = 32.0;
   private static final double TEXT_262 = 32.0;
   private static final double TEXT_263 = 4096.0;
   private static final double TEXT_264 = 4096.0;
   private static final float TEXT_265 = 0.85F;
   private static final float TEXT_266 = 2.6F;
   private static final float TEXT_267 = 1.25F;
   private static final double TEXT_268 = 4096.0;
   private static final float TEXT_269 = 0.12F;
   private static final float TEXT_270 = 0.88F;
   private static final float TEXT_271 = 8192.0F;
   private static final double TEXT_272 = 4096.0;
   private static final double TEXT_273 = 4096.0;
   private static final double TEXT_274 = 4096.0;
   private static final float TEXT_275 = 0.38F;
   private static final float TEXT_276 = 0.39999998F;
   private static final String RAIN5 = "Дождь";
   private static final String WEATHER5 = "Weather";
   private static final String FOG5 = "Fog";
   private static final String RAIN6 = "Дождь";
   private static final String DEPTHSAMPLER16 = "DepthSampler";
   private static final String WEATHER6 = "Weather";
   private static final String FOG6 = "Fog";
   private static final String SAMPLER02 = "Sampler0";
   private static final long TEXT_277 = 400L;
   private static final String AMBIENCE_WEATHER_GROUND = "Ambience weather ground layer";
   private static final String NONE5 = "Ничего";
   private static final String ORIGIN = "Origin";
   private static final String ISTOCHNIK3 = "Источник";
   private static final String NEBULA3 = "Nebula";
   private static final String NEBULA4 = "Небула";
   private static final String ORIGIN2 = "Origin";
   private static final String ISTOCHNIK4 = "Источник";
   private static final String NEBULA5 = "Nebula";
   private static final String NEBULA6 = "Небула";
   private static final String ISTOCHNIK5 = "Источник";
   private static final String NEBULA7 = "Небула";
   private static final String PULSAR3 = "Пульсар";
   private static final String GALAKTIKA2 = "Галактика";
   private static final String AVRORA_22 = "Аврора 2";
   private static final String SOK2 = "Сок";
   private static final float value10 = 1.0E-4F;
   private static final float TEXT_278 = 70.0F;
   private static final double TEXT_279 = 2.0;
   private static final float TEXT_280 = -1.0F;
   private static final float TEXT_281 = -1.0F;
   private static final float TEXT_282 = -1.0F;
   private static final float TEXT_283 = -1.0F;
   private static final String AMBIENCE_SHARED_FULLSCREEN = "Ambience shared fullscreen quad";
   private static final String AMBIENCE_CUSTOM_WEATHER = "Ambience custom weather uniforms";
   private static final String AMBIENCE_CUSTOM_WEATHER2 = "Ambience custom weather ground composite";
   private static final String AMBIENCE_CUSTOM_WEATHER3 = "Ambience custom weather ground effects";
   private static final String AMBIENCE_CUSTOM_WEATHER4 = "Ambience custom weather particles";
   private static final String AMBIENCE_LIGHTNING4 = "Ambience lightning";
   private static final String AMBIENCE_LIGHTNING_GLOW7 = "Ambience lightning glow composite uniforms";
   private static final String AMBIENCE_LIGHTNING_VERTICAL = "Ambience lightning vertical glow uniforms";
   private static final String AMBIENCE_LIGHTNING_HORIZONTAL = "Ambience lightning horizontal glow uniforms";
   private static final String AMBIENCE_LIGHTNING_DUAL = "Ambience lightning dual glow blur";
   private static final String AMBIENCE_LIGHTNING_GLOW8 = "Ambience lightning glow composite";
   private static final String AMBIENCE_LIGHTNING_GLOW9 = "Ambience lightning glow mask";
   private static final String AMBIENCE_LIGHTNING_FLASH2 = "Ambience lightning flash";
   private static final String AMBIENCE_LIGHTNING_FLASH3 = "Ambience lightning flash uniforms";
   private static final String AMBIENCE_BLIZZARD_OVERLAY = "Ambience blizzard overlay";
   private static final String AMBIENCE_BLIZZARD_OVERLAY2 = "Ambience blizzard overlay uniforms";
   private static final String AMBIENCE_PROCEDURAL_SKY = "Ambience procedural sky";
   private static final String AMBIENCE_JUICE_SKY = "Ambience juice sky uniforms";
   private static final String AMBIENCE_PROCEDURAL_SKY2 = "Ambience procedural sky uniforms";
   private static final String AMBIENCE_SHADER_SKY3 = "Ambience shader sky uniforms";
   private static final String AMBIENCE_JUICE_SKY2 = "Ambience juice sky";
   private static final String AMBIENCE_SHADER_SKY4 = "Ambience shader sky";
   private static final String AMBIENCE_SHADER_SKY5 = "Ambience shader sky composite";
   private static final String AMBIENCE_WORLD_COLOR2 = "Ambience world color uniforms";
   private static final String AMBIENCE_WORLD_COLOR3 = "Ambience world color";
   private static final String SNOW4 = "Снег";
   private static final String PURGA5 = "Пурга";
   private static final String RAIN7 = "Дождь";
   private static final String NONE6 = "Ничего";
   private static final String SVOY2 = "Свой";
   private static final String PEREOPREDELIT3 = "Переопределить";
   private static final String PEREOPREDELIT4 = "Переопределить";
   private static final String PEREOPREDELIT5 = "Переопределить";

   public boolean isOverlayEnabled() {
      return this.isEnabled() && this.tuman.matchesOption(PEREOPREDELIT2);
   }

   private void migrateConfig(JsonObject var1) {
      if (var1.has(this.sheyderNeba.getName())) {
         com.google.gson.JsonElement el = var1.get(this.sheyderNeba.getName());
         if (el != null && el.isJsonPrimitive()) {
            String var2 = el.getAsString();
            if (ORIGIN.equals(var2)) {
               var1.addProperty(this.sheyderNeba.getName(), ISTOCHNIK3);
            } else if (NEBULA3.equals(var2)) {
               var1.addProperty(this.sheyderNeba.getName(), NEBULA4);
            }
         }
      }

      String var4 = this.sheyderNeba.getName() + "";
      if (var1.has(var4) && var1.get(var4).isJsonObject()) {
         JsonObject var3 = var1.getAsJsonObject(var4);
         migrateKey(var3, ORIGIN2, ISTOCHNIK4);
         migrateKey(var3, NEBULA5, NEBULA6);
      }
   }

   private void destroyTarget() {
      if (this.textureTarget2 != null) {
         this.textureTarget2.destroyBuffers();
         this.textureTarget2 = null;
      }
   }

   private void ensureBuffers() {
      if (this.buffer3 == null || this.buffer3.isClosed()) {
         this.buffer3 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_SHADER_SKY3, 136, TEXT_123);
      }

      if (this.buffer2 == null || this.buffer2.isClosed()) {
         this.buffer2 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_PROCEDURAL_SKY2, 136, TEXT_124);
      }

      if (this.buffer4 == null || this.buffer4.isClosed()) {
         this.buffer4 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_JUICE_SKY, 136, TEXT_125);
      }
   }

   private void renderWeather(RenderTarget var1, GpuBuffer var2, GpuBufferSlice var3, CommandEncoder var4, int var5) {
      RenderPass var6 = var4.createRenderPass(() -> AMBIENCE_CUSTOM_WEATHER4, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty());

      try {
         boolean var7 = this.pogoda.matchesOption(RAIN5);
         var6.setPipeline(var7 ? this.pipeline2 : this.pipeline);
         if (var7) {
            this.rainRoofTexture.bind(var6);
         }

         var6.setUniform(WEATHER5, var2);
         var6.setUniform(FOG5, var3);
         this.draw(var6, var5);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private boolean isSkyShader() {
      return this.sheyderNeba.matchesOption(SOK2);
   }

   private void render(RenderTarget var1, CommandEncoder var2, Matrix4f var3, Matrix4f var4, DeltaTracker var5, int var6, int var7, float var8) {
      this.matrix.set(var3).invert();
      this.matrix2.set(var4).invert();
      float var9 = ((float)(mc.level.getGameTime() % TEXT_127) + var5.getGameTimeDeltaPartialTick(false)) / TEXT_128;
      float var10 = (float)Math.toRadians(-mc.gameRenderer.mainCamera().yRot());
      float var11 = (float)Math.toRadians(mc.gameRenderer.mainCamera().xRot());
      float var12 = var8;
      boolean var13 = this.sheyderNeba.matchesOption(ISTOCHNIK2);
      boolean var14 = this.sheyderNeba.matchesOption(NEBULA2);
      int var15 = this.sheyderNeba.matchesOption(KOSMOS2)
         ? 1
         : (
            this.sheyderNeba.matchesOption(PURPLE2)
               ? 2
               : (this.sheyderNeba.matchesOption(AVRORA2) ? 3 : (this.sheyderNeba.matchesOption(PLAZMA2) ? 5 : (this.sheyderNeba.matchesOption(MLECHNYY_PUT2) ? 6 : (var13 ? 7 : (var14 ? 8 : 4)))))
         );
      int var16 = ThemeManager.getThemeColor2(ThemeColor.MAIN) | TEXT_129;
      int var17 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) | TEXT_130;
      Vector4f var18 = ColorHelper.toVector4f(var16);
      Vector4f var19 = ColorHelper.toVector4f(var17);
      Vector4f var20 = ColorHelper.toVector4f(ColorHelper.mixColors(var16, var17, TEXT_131));
      float var21 = this.isNebulaShader2() && this.zvezdy.getValue() ? 1.0F : 0.0F;
      if (var13 || var14) {
         Vector4f var22 = ColorHelper.toVector4f(var16 | TEXT_132);
         Vector4f var23 = ColorHelper.toVector4f(var17 | TEXT_133);
         var19 = var22;
         var20 = var22;
         var18 = var23;
      }

      float var34 = this.time5.getProgress(mc.level.getOverworldClockTime());
      float var35 = mc.level.getRainLevel(var5.getGameTimeDeltaPartialTick(false));
      float var24 = !var13 && !var14 ? (float)(System.currentTimeMillis() % TEXT_134) / TEXT_135 : var21;
      MemoryStack var25 = MemoryStack.stackPush();

      try {
         ByteBuffer var26 = Std140Builder.onStack(var25, 240)
            .putMat4f(this.matrix)
            .putMat4f(this.matrix2)
            .putVec4(var10, var11, var12, var9)
            .putVec4(var6, var7, var15, this.intensivnostSheydera.getValue())
            .putVec4(var18.x, var18.y, var18.z, var18.w)
            .putVec4(this.speedSheydera.getValue(), TEXT_136, 1.0F, var24)
            .putVec4(var19.x, var19.y, var19.z, var19.w)
            .putVec4(var20.x, var20.y, var20.z, var20.w)
            .putVec4(var21, var34, var35, TEXT_137)
            .get();
         var2.writeToBuffer(this.buffer2.slice(), var26);
         RenderPass var27 = var2.createRenderPass(() -> AMBIENCE_PROCEDURAL_SKY, this.textureTarget.getColorTextureView(), Optional.empty());

         try {
            var27.setPipeline(this.pipeline6);
            var27.bindTexture(DEPTHSAMPLER13, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var27.setUniform(SHADERFOG2, this.buffer2);
            var27.draw(3, 1, 0, 0);
         } catch (Throwable var32) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var31) {
                  var32.addSuppressed(var31);
               }
            }

            throw var32;
         }

         if (var27 != null) {
            var27.close();
         }
      } catch (Throwable var33) {
         if (var25 != null) {
            try {
               var25.close();
            } catch (Throwable var30) {
               var33.addSuppressed(var30);
            }
         }

         throw var33;
      }

      if (var25 != null) {
         var25.close();
      }
   }

   private boolean isCustomSky() {
      return !this.sheyderNeba.matchesOption(NONE5);
   }

   private Vector4f projectPoint(Vec3 var1, Vec3 var2, Matrix4f var3, Matrix4f var4) {
      Vec3 var5 = var1.subtract(var2);
      Vector4f var6 = new Vector4f((float)var5.x, (float)var5.y, (float)var5.z, 1.0F).mul(var4).mul(var3);
      if (var6.w <= value7) {
         return null;
      }

      var6.div(var6.w);
      return new Vector4f(var6.x * TEXT_166 + TEXT_167, var6.y * TEXT_168 + TEXT_169, 0.0F, 0.0F);
   }

   private int getColor(int var1) {
      return this.getThemeColor(var1, ThemeColor.MAIN);
   }

   private boolean isBlizzard() {
      return this.pogoda.matchesOption(PURGA3) && this.tuman.matchesOption(NONE_NE_DELAT4);
   }

   private void renderLightning(RenderTarget var1, Matrix4f var2, Matrix4f var3, Vec3 var4, float var5, Vector4f var6) {
      if (this.position != null && this.position2 != null) {
         Vector4f var7 = this.projectPoint(this.position, var4, var2, var3);
         Vector4f var8 = this.projectPoint(this.position2, var4, var2, var3);
         if (var7 != null && var8 != null) {
            MemoryStack var9 = MemoryStack.stackPush();

            try {
               ByteBuffer var10 = Std140Builder.onStack(var9, 48)
                  .putVec4(var7.x, var7.y, var8.x, var8.y)
                  .putVec4(var5, (float)var1.width / Math.max(1, var1.height), TEXT_164, 0.0F)
                  .putVec4(var6.x, var6.y, var6.z, 1.0F)
                  .get();
               if (this.buffer10 == null || this.buffer10.isClosed()) {
                  this.buffer10 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_LIGHTNING_FLASH3, 136, TEXT_165);
               }

               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               var11.writeToBuffer(this.buffer10.slice(), var10);
               RenderPass var12 = var11.createRenderPass(() -> AMBIENCE_LIGHTNING_FLASH2, var1.getColorTextureView(), Optional.empty());

               try {
                  var12.setPipeline(this.pipeline14);
                  var12.bindTexture(DEPTHSAMPLER15, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var12.setUniform(LIGHTNINGFLASH2, this.buffer10);
                  var12.draw(3, 1, 0, 0);
               } catch (Throwable var17) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var12 != null) {
                  var12.close();
               }
            } catch (Throwable var18) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var15) {
                     var18.addSuppressed(var15);
                  }
               }

               throw var18;
            }

            if (var9 != null) {
               var9.close();
            }
         }
      }
   }

   private boolean isActive() {
      return this.isCustomSky() && !this.isAnyEnabled() && !this.isSkyShader() && !this.isNebulaShader();
   }

   private void stopSound() {
      this.count3 = -1;
      this.position3 = null;
      if (this.ambienceSound != null) {
         this.ambienceSound.finish();
         mc.getSoundManager().stop(this.ambienceSound);
         this.ambienceSound = null;
      }
   }

   private GpuBuffer getBuffer(int var1) {
      GpuBuffer var2 = this.buffers2[var1];
      if (var2 != null && !var2.isClosed()) {
         return var2;
      }

      var2 = RenderSystem.getDevice().createBuffer(() -> var1 + "", 136, TEXT_188);
      this.buffers2[var1] = var2;
      return var2;
   }

   private void renderPass(RenderPass var1) {
      this.draw(var1, 1);
   }

   private GpuBuffer getBuffer() {
      if (this.buffer5 == null || this.buffer5.isClosed()) {
         this.buffer5 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_CUSTOM_WEATHER, 136, TEXT_277);
      }

      return this.buffer5;
   }

   private static void migrateKey(JsonObject var0, String var1, String var2) {
      if (var0.has(var1) && !var0.has(var2)) {
         var0.add(var2, var0.get(var1));
         var0.remove(var1);
      }
   }

   public long getTime(long var1) {
      return this.isEnabled() && !this.time5.isNormal() ? this.time5.getTime(var1) : var1;
   }

   private void draw(RenderPass var1, int var2) {
      GpuBuffer var3 = this.getQuadBuffer();
      AutoStorageIndexBuffer var4 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
      GpuBuffer var5 = var4.getBuffer(this.count2);
      var1.setVertexBuffer(0, var3.slice());
      var1.setIndexBuffer(var5, var4.type());
      var1.drawIndexed(this.count2, var2, 0, 0, 0);
   }

   private GpuBuffer getBuffer(int var1, int var2) {
      GpuBuffer var3 = this.buffers[var1];
      if (var3 != null && !var3.isClosed() && this.times[var1] >= var2) {
         return var3;
      }

      if (var3 != null && !var3.isClosed()) {
         var3.close();
      }

      long var4 = TEXT_187;

      while (var4 < var2) {
         var4 <<= 1;
      }

      var3 = RenderSystem.getDevice().createBuffer(() -> var1 + "", 40, var4);
      this.buffers[var1] = var3;
      this.times[var1] = var4;
      return var3;
   }

   public boolean shouldRenderWeather() {
      return this.isEnabled() && !this.pogoda.matchesOption(NONE_NE_DELAT3);
   }

   private void closeBuffer2() {
      if (this.buffer != null) {
         this.buffer.close();
         this.buffer = null;
      }

      this.count = count6;
      this.value = Float.NaN;
   }

   private int applyFogColor(int var1) {
      int var2 = this.getColor(var1);
      return this.shouldRender() && this.autoColorUnder.getValue() ? ColorHelper.mixColors(var1, var2, TEXT_87) : var2;
   }

   private boolean isNebulaShader2() {
      return this.sheyderNeba.matchesOption(ISTOCHNIK5) || this.sheyderNeba.matchesOption(NEBULA7);
   }

   public boolean isFogEnabled() {
      return this.isEnabled() && this.tuman.matchesOption(OCHISTIT3);
   }

   private static float getFogDensity(float var0) {
      if (var0 < TEXT_226) {
         return smoothStep(var0 / TEXT_227);
      } else if (var0 < TEXT_228) {
         return 1.0F;
      } else if (var0 < TEXT_229) {
         float var2 = smoothStep((var0 - TEXT_230) / TEXT_231);
         return Mth.lerp(var2, 1.0F, TEXT_232);
      } else if (var0 < TEXT_233) {
         float var1 = smoothStep((var0 - TEXT_234) / TEXT_235);
         return TEXT_236 * (1.0F - var1);
      } else {
         return 0.0F;
      }
   }

   public boolean isRainShader() {
      return this.isEnabled() && this.pogoda.matchesOption(RAIN2);
   }

   public boolean shouldRenderSky() {
      return this.isEnabled() && (this.udalyatClouds.getValue() || this.isCustomSky());
   }

   private void closeBuffer() {
      if (this.buffer5 != null && !this.buffer5.isClosed()) {
         this.buffer5.close();
      }

      this.buffer5 = null;
   }

   private void renderBeams(RenderTarget var1, Matrix4f var2, Matrix4f var3, Vec3 var4, float var5, Vector4f var6, int var7) {
      BufferBuilder var8 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
      Matrix4f var9 = new Matrix4f();

      for (Ambience.AmbienceBeam var11 : this.ambienceBeamList) {
         Vec3 var12 = var11.start.subtract(var4);
         Vec3 var13 = var11.end.subtract(var4);
         Vec3 var14 = var13.subtract(var12);
         if (!(var14.lengthSqr() < amount6)) {
            Vec3 var15 = var12.add(var13).scale(TEXT_180);
            Vec3 var16 = var15.lengthSqr() > amount7 ? var15.normalize() : new Vec3(0.0, 0.0, 1.0);
            Vec3 var17 = var14.normalize().cross(var16);
            var17 = var17.lengthSqr() < amount8 ? new Vec3(1.0, 0.0, 0.0) : var17.normalize();
            float var18 = (float)(TEXT_181 * Math.max(1.0, var15.length()) / Math.max(1.0, Math.abs(var2.m11()) * var1.height));
            float var19 = var5 <= TEXT_182 ? TEXT_183 : TEXT_184;
            float var20 = Math.max(var5 * var11.strength, var18 * var19);
            Vec3 var21 = var17.scale(var20);
            Vec3 var22 = var12.subtract(var21);
            Vec3 var23 = var12.add(var21);
            Vec3 var24 = var13.add(var21);
            Vec3 var25 = var13.subtract(var21);
            var8.addVertex(var9, (float)var22.x, (float)var22.y, (float)var22.z).setUv(TEXT_185, 0.0F);
            var8.addVertex(var9, (float)var23.x, (float)var23.y, (float)var23.z).setUv(1.0F, 0.0F);
            var8.addVertex(var9, (float)var24.x, (float)var24.y, (float)var24.z).setUv(1.0F, 1.0F);
            var8.addVertex(var9, (float)var25.x, (float)var25.y, (float)var25.z).setUv(TEXT_186, 1.0F);
         }
      }

      MeshData var32 = var8.buildOrThrow();

      try {
         MemoryStack var33 = MemoryStack.stackPush();

         try {
            DrawState var34 = var32.drawState();
            AutoStorageIndexBuffer var35 = RenderSystem.getSequentialBuffer(var34.primitiveTopology());
            GpuBuffer var36 = var35.getBuffer(var34.indexCount());
            ByteBuffer var37 = Std140Builder.onStack(var33, 144).putMat4f(var2).putMat4f(var3).putVec4(var6).get();
            ByteBuffer var38 = var32.vertexBuffer();
            int var40 = var38.remaining();
            GpuBuffer var41 = this.getBuffer(var7, var40);
            GpuBuffer var42 = this.getBuffer(var7);
            CommandEncoder var43 = RenderSystem.getDevice().createCommandEncoder();
            var43.writeToBuffer(var41.slice(0L, var40), var38);
            var43.writeToBuffer(var42.slice(), var37);
            RenderPass var44 = var43.createRenderPass(
               () -> AMBIENCE_LIGHTNING4, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               var44.setPipeline(var7 == 2 ? this.pipeline13 : this.pipeline12);
               var44.setUniform(LIGHTNING4, var42);
               var44.setVertexBuffer(0, var41.slice());
               var44.setIndexBuffer(var36, var35.type());
               var44.drawIndexed(var34.indexCount(), 1, 0, 0, 0);
            } catch (Throwable var29) {
               if (var44 != null) {
                  try {
                     var44.close();
                  } catch (Throwable var28) {
                     var29.addSuppressed(var28);
                  }
               }

               throw var29;
            }

            if (var44 != null) {
               var44.close();
            }
         } catch (Throwable var30) {
            if (var33 != null) {
               try {
                  var33.close();
               } catch (Throwable var27) {
                  var30.addSuppressed(var27);
               }
            }

            throw var30;
         }

         if (var33 != null) {
            var33.close();
         }
      } catch (Throwable var31) {
         if (var32 != null) {
            try {
               var32.close();
            } catch (Throwable var26) {
               var31.addSuppressed(var26);
            }
         }

         throw var31;
      }

      if (var32 != null) {
         var32.close();
      }
   }

   private void destroyBuffer() {
      if (this.buffer6 != null && !this.buffer6.isClosed()) {
         this.buffer6.close();
      }

      this.buffer6 = null;
      this.count2 = 0;
   }

   private void renderSky(Matrix4f var1, Matrix4f var2, GpuBufferSlice var3) {
      if (this.shouldRender2() && var1 != null && var2 != null && var3 != null) {
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
            Camera var5 = mc.gameRenderer.mainCamera();
            Vec3 var6 = var5.position();
            Matrix4f var7 = this.matrix3.set(var1).invert();
            Matrix4f var8 = this.matrix4.set(var2).invert();
            int var9 = this.pogoda.matchesOption(RAIN4) ? 1 : (this.pogoda.matchesOption(SNOW3) ? 2 : 3);
            long var10 = System.nanoTime();
            float var12 = this.time2 == 0L ? 0.0F : Math.clamp((float)(var10 - this.time2) / value8, 0.0F, TEXT_238);
            this.time2 = var10;
            float var13 = !mc.isPaused() && !mc.level.tickRateManager().isFrozen() ? var12 : 0.0F;
            this.amount += var13;
            float var14 = (float)this.amount;
            float var15 = this.speedVetra.getValue();
            float var16 = this.directionVetra.getValue();
            if (var9 == 3) {
               var15 = Math.max(var15, TEXT_239) + TEXT_240 + (float)Math.sin(var14 * TEXT_241) * TEXT_242 + (float)Math.sin(var14 * TEXT_243 + TEXT_244) * TEXT_245;
               var16 += (float)Math.sin(var14 * TEXT_246) * TEXT_247;
            }

            float var17 = (float)Math.toRadians(var16);
            float var18 = (float)Math.sin(var17) * var15;
            float var19 = (float)Math.cos(var17) * var15;
            float var20 = (var9 == 1 ? TEXT_248 : TEXT_249) * Math.max(this.speedPadeniya.getValue(), TEXT_250);
            float var21 = var9 == 1 ? TEXT_251 : 1.0F;
            float var22 = var18 * var21;
            float var23 = var19 * var21;
            float var24 = (float)Math.sqrt(var22 * var22 + var20 * var20 + var23 * var23);
            float var25 = 1.0F / Math.max(var24, value9);
            float var26 = var22 * var25;
            float var27 = var20 * var25;
            float var28 = var23 * var25;
            float var29 = (float)Math.sqrt(var18 * var18 + var19 * var19);
            Vector4f var30 = ColorHelper.toVector4f(this.applyFogColor(var9 == 1 ? this.colorDozhdya.getValue() : this.colorSnega.getValue()));
            float var31 = var9 == 1 ? TEXT_252 : (var9 == 3 ? TEXT_253 : TEXT_254);
            this.amount2 = this.amount2 + var31 * this.speedPadeniya.getValue() * var13;
            this.amount3 += var22 * var13;
            this.amount4 += var23 * var13;
            this.amount5 = this.amount5 + this.speedPadeniya.getValue() * var13;
            if (!(var30.w <= TEXT_255)) {
               float var32 = this.rangePogody.getValue();
               float var33 = Math.clamp(var32 * TEXT_256, TEXT_257, TEXT_258);
               float var34 = var32 * 2.0F / TEXT_259;
               float var35 = mod(var6.y + var33 * TEXT_260, var33);
               double var36 = Math.floor((var6.x - this.amount3) / var34) - TEXT_261;
               double var38 = Math.floor((var6.z - this.amount4) / var34) - TEXT_262;
               float var40 = (float)(var36 * var34 + this.amount3 - var6.x);
               float var41 = (float)(var38 * var34 + this.amount4 - var6.z);
               float var42 = mod(var36, TEXT_263);
               float var43 = mod(var38, TEXT_264);
               float var44 = var9 == 1 ? Math.max(TEXT_265, this.sizeEffektaZemle.getValue() * TEXT_266) : TEXT_267;
               double var45 = var44 * TEXT_268;
               float var47 = mod(var6.x, var45);
               float var48 = mod(var6.z, var45);
               int var49 = Math.max(1, var4.width);
               int var50 = Math.max(1, var4.height);
               float var51 = TEXT_269 + TEXT_270 * Math.clamp(this.intensivnostPogody.getValue(), 0.0F, 1.0F);
               int var52 = Math.clamp(Math.round(TEXT_271 * var51), 1, 8192);
               MemoryStack var53 = MemoryStack.stackPush();

               try {
                  ByteBuffer var54 = Std140Builder.onStack(var53, 400)
                     .putMat4f(var1)
                     .putMat4f(var2)
                     .putMat4f(var7)
                     .putMat4f(var8)
                     .putVec4(var47, (float)var6.y, var48, var14)
                     .putVec4(var49, var50, var9, this.intensivnostPogody.getValue())
                     .putVec4(this.speedPadeniya.getValue(), this.sizeChastitsPogody.getValue(), this.rangePogody.getValue(), this.shouldRender() ? 1.0F : 0.0F)
                     .putVec4(var18, var19, this.timeEffektaZemle.getValue(), this.sizeEffektaZemle.getValue())
                     .putVec4(var30)
                     .putVec4(mod(this.amount2, var33), (float)(this.amount3 % TEXT_272), (float)(this.amount4 % TEXT_273), mod(this.amount5, TEXT_274))
                     .putVec4(var40, var41, var42, var43)
                     .putVec4(var26, var27, var28, var29)
                     .putVec4(var33, var34, var35, (TEXT_275 + TEXT_276 * this.intensivnostPogody.getValue()) * var30.w)
                     .get();
                  CommandEncoder var55 = RenderSystem.getDevice().createCommandEncoder();
                  if (var9 == 1) {
                     this.rainRoofTexture.update(mc.level, var6, var55);
                  } else {
                     this.rainRoofTexture.close();
                  }

                  this.buffer5 = this.getBuffer();
                  var55.writeToBuffer(this.buffer5.slice(), var54);
                  if (this.effectsPogodyZemle.getValue()) {
                     this.renderWeather(var4, this.buffer5, var3, var55);
                  }

                  this.renderWeather(var4, this.buffer5, var3, var55, var52);
               } catch (Throwable var57) {
                  if (var53 != null) {
                     try {
                        var53.close();
                     } catch (Throwable var56) {
                        var57.addSuppressed(var56);
                     }
                  }

                  throw var57;
               }

               if (var53 != null) {
                  var53.close();
               }
            }
         } else {
            this.time2 = 0L;
         }
      } else {
         this.time2 = 0L;
         this.rainRoofTexture.close();
      }
   }

   private void updateFog(CameraUpdateEvent var1) {
      if (this.shouldRender(var1.getCamera())) {
         if (this.isFogEnabled()) {
            var1.set(value2, value3);
         } else {
            float var2 = Math.max(TEXT_88, var1.getValue());
            if (this.isOverlayEnabled()) {
               var1.set(value4, value5);
               var1.setTicks(this.colorTumana.getValue() | TEXT_89);
            } else {
               float var3 = Math.clamp(this.intensivnostPogody.getValue(), TEXT_90, 1.0F);
               float var4 = var2 * Mth.lerp(var3, TEXT_91, TEXT_92);
               var1.set(var4 * TEXT_93, var4);
               var1.setTicks(TEXT_94);
            }
         }
      }
   }

   private void render(Matrix4f var1, Matrix4f var2) {
      if (this.shouldRender2() && this.pogoda.matchesOption(PURGA4) && var1 != null && var2 != null) {
         RenderTarget var3 = mc.gameRenderer.mainRenderTarget();
         if (var3 != null && var3.getColorTexture() != null && var3.getDepthTexture() != null && !var3.getDepthTexture().isClosed()) {
            Vec3 var4 = mc.gameRenderer.mainCamera().position();
            Matrix4f var5 = this.matrix3.set(var1).invert();
            Matrix4f var6 = this.matrix4.set(var2).invert();
            float var7 = (float)this.amount;
            float var8 = Math.max(this.speedVetra.getValue(), TEXT_138)
               + TEXT_139
               + (float)Math.sin(var7 * TEXT_140) * TEXT_141
               + (float)Math.sin(var7 * TEXT_142 + TEXT_143) * TEXT_144;
            float var9 = this.directionVetra.getValue() + (float)Math.sin(var7 * TEXT_145) * TEXT_146;
            float var10 = (float)Math.toRadians(var9);
            float var11 = (float)Math.sin(var10);
            float var12 = (float)Math.cos(var10);
            float var13 = Math.clamp(var8 / TEXT_147, TEXT_148, TEXT_149);
            Vector4f var14 = ColorHelper.toVector4f(this.applyFogColor(this.colorSnega.getValue()));
            MemoryStack var15 = MemoryStack.stackPush();

            try {
               ByteBuffer var16 = Std140Builder.onStack(var15, 208)
                  .putMat4f(var5)
                  .putMat4f(var6)
                  .putVec4(mod(var4.x, TEXT_150), (float)var4.y, mod(var4.z, TEXT_151), var7)
                  .putVec4(this.intensivnostPogody.getValue(), var13, this.rangePogody.getValue(), 0.0F)
                  .putVec4((float)(this.amount3 % TEXT_152), (float)(this.amount4 % TEXT_153), var11, var12)
                  .putVec4(var14.x, var14.y, var14.z, 1.0F)
                  .get();
               GpuBuffer var17 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_BLIZZARD_OVERLAY2, 128, var16);

               try {
                  RenderPass var18 = RenderSystem.getDevice()
                     .createCommandEncoder()
                     .createRenderPass(() -> AMBIENCE_BLIZZARD_OVERLAY, var3.getColorTextureView(), Optional.empty());

                  try {
                     var18.setPipeline(this.pipeline5);
                     var18.bindTexture(DEPTHSAMPLER14, var3.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var18.setUniform(BLIZZARD2, var17);
                     var18.draw(3, 1, 0, 0);
                  } catch (Throwable var24) {
                     if (var18 != null) {
                        try {
                           var18.close();
                        } catch (Throwable var23) {
                           var24.addSuppressed(var23);
                        }
                     }

                     throw var24;
                  }

                  if (var18 != null) {
                     var18.close();
                  }
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var22) {
                        var25.addSuppressed(var22);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } catch (Throwable var26) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var21) {
                     var26.addSuppressed(var21);
                  }
               }

               throw var26;
            }

            if (var15 != null) {
               var15.close();
            }
         }
      }
   }

   public void renderWorld(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (this.shouldRender() && var1 != null && var2 != null && var3 != null) {
         RenderTarget var4 = mc.gameRenderer.mainRenderTarget();
         if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
            if (this.time < 0L) {
               this.time = System.currentTimeMillis();
            }

            int var5 = Math.max(1, (var4.width + 1 - 1) / 1);
            int var6 = Math.max(1, (var4.height + 1 - 1) / 1);
            this.ensureTarget(var5, var6);
            this.ensureBuffers();
            CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
            var7.clearColorTexture(this.textureTarget.getColorTexture(), new Vector4f(0.0F));
            float var8 = getFov(var1);
            if (this.isPulsarShader()) {
               this.render(var4, var7, var5, var6, var8, this.pipeline7);
            } else if (this.isGalaxySky()) {
               this.render(var4, var7, var5, var6, var8, this.pipeline8);
            } else if (this.isNebulaShader()) {
               int var9 = this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.colorAvrory1.getValue();
               int var10 = this.autoColorUnder.getValue()
                  ? ColorHelper.packArgb(
                     Math.round(ColorHelper.getRed(var9) * TEXT_112),
                     Math.round(ColorHelper.getGreen(var9) * TEXT_113),
                     Math.round(ColorHelper.getBlue(var9) * TEXT_114),
                     TEXT_115
                  )
                  : this.colorAvrory2.getValue();
               this.renderer
                  .render(
                     this.textureTarget,
                     var1,
                     var2,
                     this.time,
                     this.strengthAvrory.getValue(),
                     this.speedAvrory.getValue(),
                     this.masshtabAvrory.getValue(),
                     this.zvezdyAvrory.getValue(),
                     var9,
                     var10,
                     this.vanilnoeSky.getValue()
                  );
            } else if (this.isSkyShader()) {
               this.renderGlow(var4, var7, var5, var6, var8);
            } else {
               this.render(var4, var7, var1, var2, var3, var5, var6, var8);
            }

            RenderPass var14 = var7.createRenderPass(() -> AMBIENCE_SHADER_SKY5, var4.getColorTextureView(), Optional.empty());

            try {
               var14.setPipeline(this.pipeline10);
               var14.bindTexture(SKYSAMPLER2, this.textureTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var14.bindTexture(DEPTHSAMPLER10, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var14.draw(3, 1, 0, 0);
            } catch (Throwable var13) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var12) {
                     var13.addSuppressed(var12);
                  }
               }

               throw var13;
            }

            if (var14 != null) {
               var14.close();
            }
         }
      } else {
         this.close();
      }
   }

   private boolean isAnyEnabled() {
      return this.isPulsarShader() || this.isGalaxySky();
   }

   private boolean isPulsarShader() {
      return this.sheyderNeba.matchesOption(PULSAR3);
   }

   private TextureTarget getTarget(int var1, int var2) {
      if (this.textureTarget2 == null || this.textureTarget2.width != var1 || this.textureTarget2.height != var2) {
         this.destroyTarget();
         this.textureTarget2 = new TextureTarget(AMBIENCE_WEATHER_GROUND, var1, var2, false, GpuFormat.RGBA8_UNORM);
      }

      return this.textureTarget2;
   }

   private void ensureBuffer() {
      if (this.buffer == null || this.buffer.isClosed()) {
         this.buffer = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_WORLD_COLOR2, 136, TEXT_111);
         this.count = count5;
         this.value = Float.NaN;
      }
   }

   private static float smoothStep(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (TEXT_237 - 2.0F * var0);
   }

   private void playThunder(Vec3 var1) {
      if (this.soundsGroma.getValue() && !(this.volumeGroma.getValue() <= 0.0F) && !mc.isPaused() && !Rain.getEnabled6() && this.position2 != null) {
         if (this.count3 < 0 && (this.ambienceSound == null || !mc.getSoundManager().isActive(this.ambienceSound))) {
            this.position3 = this.position2;
            this.count3 = Math.clamp((int)Math.ceil(var1.distanceTo(this.position2) / TEXT_189 * TEXT_190), 2, 12);
         }
      }
   }

   public float getFogEnd() {
      return this.konetsTumana.getValue();
   }

   private boolean shouldRender2() {
      return this.isEnabled()
         && this.isBadWeather()
         && mc.player != null
         && mc.level != null
         && mc.gameRenderer != null
         && mc.gameRenderer.mainCamera() != null
         && mc.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   private boolean isBadWeather() {
      return this.pogoda.matchesOption(RAIN3) || this.pogoda.matchesOption(SNOW2) || this.pogoda.matchesOption(PURGA2);
   }

   public boolean shouldRenderSky2() {
      return this.isEnabled() && this.isCustomSky() && (!this.isNebulaShader() || !this.vanilnoeSky.getValue());
   }

   private boolean isGalaxySky() {
      return this.sheyderNeba.matchesOption(GALAKTIKA2);
   }

   private boolean shouldRender() {
      return HpHelper.isHpHelperActive()
         ? false
         : this.isEnabled()
            && this.isCustomSky()
            && (!this.isActive() && !this.isSkyShader() || this.intensivnostSheydera.getValue() > 0.0F)
            && mc.player != null
            && mc.level != null
            && mc.gameRenderer != null
            && isFogVisible(mc.gameRenderer.mainCamera());
   }

   private void renderSky(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (this.isOverlayEnabled() && mc.level != null && mc.player != null && this.shouldRender(mc.gameRenderer.mainCamera()) && !Rain.getEnabled6()) {
         float var4 = Math.min(TEXT_95, Math.max(TEXT_96, mc.options.getEffectiveRenderDistance() * TEXT_97));
         float var5 = this.getFogStart() * TEXT_98;
         float var6 = Math.max(var5 + TEXT_99, this.getFogEnd() * var4);
         float var7 = ((float)(mc.level.getGameTime() % TEXT_100) + var3.getGameTimeDeltaPartialTick(false)) / TEXT_101;
         this.renderer2
            .renderFog(mc.gameRenderer.mainRenderTarget(), var1, var2, mc.gameRenderer.mainCamera().position(), var7, this.colorTumana.getValue(), var5, var6);
      } else {
         this.renderer2.close();
      }
   }

   private void ensureBuffers2() {
      if (this.buffer7 == null || this.buffer7.isClosed()) {
         this.buffer7 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_LIGHTNING_HORIZONTAL, 136, TEXT_177);
      }

      if (this.buffer8 == null || this.buffer8.isClosed()) {
         this.buffer8 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_LIGHTNING_VERTICAL, 136, TEXT_178);
      }

      if (this.buffer9 == null || this.buffer9.isClosed()) {
         this.buffer9 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_LIGHTNING_GLOW7, 136, TEXT_179);
      }
   }

   private void renderWeather(RenderTarget var1, GpuBuffer var2, GpuBufferSlice var3, CommandEncoder var4) {
      TextureTarget var5 = this.getTarget(Math.max(1, (var1.width + 2 - 1) / 2), Math.max(1, (var1.height + 2 - 1) / 2));
      RenderPass var6 = var4.createRenderPass(() -> AMBIENCE_CUSTOM_WEATHER3, var5.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

      try {
         boolean var7 = this.pogoda.matchesOption(RAIN6);
         var6.setPipeline(var7 ? this.pipeline3 : this.pipeline4);
         if (var7) {
            this.rainRoofTexture.bind(var6);
         }

         var6.bindTexture(DEPTHSAMPLER16, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var6.setUniform(WEATHER6, var2);
         var6.setUniform(FOG6, var3);
         this.draw(var6, 1);
      } catch (Throwable var12) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (var6 != null) {
         var6.close();
      }

      var6 = var4.createRenderPass(() -> AMBIENCE_CUSTOM_WEATHER2, var1.getColorTextureView(), Optional.empty());

      try {
         var6.setPipeline(this.pipeline15);
         var6.bindTexture(SAMPLER02, var5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         this.renderPass(var6);
      } catch (Throwable var11) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }
         }

         throw var11;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.stopSound();
      this.amount = 0.0;
      this.time2 = 0L;
      this.amount2 = 0.0;
      this.amount3 = 0.0;
      this.amount4 = 0.0;
      this.amount5 = 0.0;
      this.ambienceBeamList.clear();
      this.time3 = 0L;
      this.time4 = 0L;
      this.position = null;
      this.position2 = null;
      if (this.textureTarget3 != null) {
         this.textureTarget3.destroyBuffers();
         this.textureTarget3 = null;
      }

      this.cleanup();
      this.closeBuffers();
      this.close();
      this.closeBuffer2();
      this.renderer2.close();
      this.rainRoofTexture.close();
      this.closeBuffer();
      this.destroyTarget();
      this.destroyBuffer();
   }

   @Override
   public void fromJson(JsonObject var1) {
      String var2 = null;
      if (var1 != null && var1.has(SETTINGS4)) {
         JsonObject var3 = var1.getAsJsonObject(SETTINGS22);
         this.migrateConfig(var3);
         if (!var3.has(this.sheyderNeba.getName())) {
            if (var3.has(SHEYDERNOE_SKY) && var3.get(SHEYDERNOE_SKY2).getAsBoolean()) {
               var2 = PULSAR2;
            } else if (var3.has(SHEYDER_TUMANA)) {
               String var4 = var3.get(SHEYDER_TUMANA2).getAsString();
               if (!var4.equals(NONE3)) {
                  var2 = var4;
               }
            }
         }
      }

      super.fromJson(var1);
      if (var2 != null) {
         this.selectSkyShader(var2);
      }
   }

   private static boolean isFogVisible(Camera var0) {
      if (var0 == null) {
         return false;
      }

      FogType var1 = var0.getFluidInCamera();
      return var1 == FogType.NONE || var1 == FogType.WATER;
   }

   private void selectSkyShader(String var1) {
      for (ModuleOption var3 : this.sheyderNeba.getValue()) {
         if (var3.getText().equals(var1)) {
            this.sheyderNeba.onOptionChanged(var3);
            return;
         }
      }
   }

   private void render(RenderTarget var1, CommandEncoder var2, int var3, int var4, float var5, RenderPipeline var6) {
      float var7 = (float)(System.currentTimeMillis() - this.time) / TEXT_116;
      Vector4f var8 = ColorHelper.toVector4f(ThemeManager.getThemeColor2(ThemeColor.MAIN));
      float var9 = (float)Math.toRadians(-mc.gameRenderer.mainCamera().yRot());
      float var10 = (float)Math.toRadians(mc.gameRenderer.mainCamera().xRot());
      float var11 = var5;
      MemoryStack var12 = MemoryStack.stackPush();

      try {
         ByteBuffer var13 = Std140Builder.onStack(var12, 80)
            .putVec4(var3, var4, var7, var11)
            .putVec4(var8.x, var8.y, var8.z, this.opacityNeba.getValue())
            .putVec4(this.speedNeba.getValue(), this.sizeNeba.getValue(), this.intensivnostNeba.getValue(), 0.0F)
            .putVec4(var9, var10, 0.0F, 0.0F)
            .putVec4(0.0F, TEXT_117, 1.0F, 0.0F)
            .get();
         var2.writeToBuffer(this.buffer3.slice(), var13);
         RenderPass var14 = var2.createRenderPass(() -> AMBIENCE_SHADER_SKY4, this.textureTarget.getColorTextureView(), Optional.empty());

         try {
            var14.setPipeline(var6);
            var14.bindTexture(DEPTHSAMPLER11, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.setUniform(SHADERMIST3, this.buffer3);
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var19) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var14 != null) {
            var14.close();
         }
      } catch (Throwable var20) {
         if (var12 != null) {
            try {
               var12.close();
            } catch (Throwable var17) {
               var20.addSuppressed(var17);
            }
         }

         throw var20;
      }

      if (var12 != null) {
         var12.close();
      }
   }

   private static float mod(double var0, double var2) {
      return (float)(var0 - Math.floor(var0 / var2) * var2);
   }

   private static void generateNoise(double[] var0, int var1, int var2, double var3, Random var5) {
      if (var2 - var1 > 1) {
         int var6 = var1 + var2 >>> 1;
         var0[var6] = (var0[var1] + var0[var2]) * TEXT_218 + (var5.nextDouble() * TEXT_219 - 1.0) * var3;
         generateNoise(var0, var1, var6, var3 * TEXT_220, var5);
         generateNoise(var0, var6, var2, var3 * TEXT_221, var5);
      }
   }

   private TextureTarget getGlowTarget(int var1, int var2) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      if (this.textureTarget3 == null) {
         this.textureTarget3 = new TextureTarget(AMBIENCE_LIGHTNING_GLOW4, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget3.width != var1 || this.textureTarget3.height != var2) {
         this.textureTarget3.resize(var1, var2);
      }

      return this.textureTarget3;
   }

   private static float getFov(Matrix4f var0) {
      float var1 = Math.abs(var0.m11());
      return var1 < value10 ? TEXT_278 : (float)Math.toDegrees(TEXT_279 * Math.atan(1.0 / var1));
   }

   public boolean shouldRender(Camera var1) {
      return this.isEnabled() && !this.isFogEnabled2() && isFogVisible(var1) && (this.isFogEnabled() || this.isOverlayEnabled() || var1.getFluidInCamera() == FogType.NONE && this.isBlizzard());
   }

   public void renderComposite(Matrix4f var1, Matrix4f var2) {
      this.update(var1, var2);
   }

   private void scheduleNext(long var1) {
      double var3 = ThreadLocalRandom.current().nextDouble(TEXT_222, TEXT_223);
      float var5 = Math.max(TEXT_224, 2.0F / Math.max(TEXT_225, this.speedPoyavleniya.getValue()));
      this.time4 = var1 + (long)(var5 * var3 * amount10);
   }

   private void apply(RenderTarget var1, RenderTarget var2, int var3, int var4, float var5, float var6) {
      if (var1 != null && var2 != null && var1.getColorTextureView() != null && var2.getColorTextureView() != null && !(Math.max(var5, var6) <= TEXT_170)) {
         int var7 = Math.max(1, var1.width / 2);
         int var8 = Math.max(1, var1.height / 2);
         this.ensureLightningTargets(var7, var8);
         this.ensureBuffers2();
         CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
         this.writeUniforms(var9, var7, var8, var3, var4, var5, var6);
         RenderPass var10 = var9.createRenderPass(() -> AMBIENCE_LIGHTNING_GLOW9, this.textureTarget4.getColorTextureView(), Optional.empty());

         try {
            var10.setPipeline(this.pipeline16);
            var10.bindTexture(INSAMPLER3, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var10.draw(3, 1, 0, 0);
         } catch (Throwable var16) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var14) {
                  var16.addSuppressed(var14);
               }
            }

            throw var16;
         }

         if (var10 != null) {
            var10.close();
         }

         this.applyLightning(var9, this.textureTarget4, this.textureTarget5, this.buffer7);
         this.applyLightning(var9, this.textureTarget5, this.textureTarget4, this.buffer8);
         var10 = var9.createRenderPass(() -> AMBIENCE_LIGHTNING_GLOW8, var2.getColorTextureView(), Optional.empty());

         try {
            var10.setPipeline(this.pipeline18);
            var10.bindTexture(BLOOMSAMPLER2, this.textureTarget4.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var10.setUniform(LIGHTNINGGLOWCOMPOSITE2, this.buffer9);
            var10.draw(3, 1, 0, 0);
         } catch (Throwable var15) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var13) {
                  var15.addSuppressed(var13);
               }
            }

            throw var15;
         }

         if (var10 != null) {
            var10.close();
         }
      }
   }

   private void render() {
      if (!this.shouldTintWorld()) {
         this.closeBuffer2();
      } else {
         RenderTarget var1 = mc.gameRenderer.mainRenderTarget();
         if (var1 != null && var1.getColorTexture() != null && var1.getColorTextureView() != null) {
            this.ensureBuffer();
            CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
            int var3 = this.colorMira.matchesOption(THEME2) ? ThemeManager.getThemeColor2(ThemeColor.MAIN) : this.ottenokMira.getValue();
            float var4 = this.strengthTsvetaMira.getValue();
            if (var3 != this.count || Float.compare(var4, this.value) != 0) {
               Vector4f var5 = ColorHelper.toVector4f(var3 | TEXT_103);
               float var6 = Math.max(var5.x * TEXT_104 + var5.y * TEXT_105 + var5.z * TEXT_106, TEXT_107);
               float var7 = Mth.lerp(TEXT_108, 1.0F, var5.x / var6);
               float var8 = Mth.lerp(TEXT_109, 1.0F, var5.y / var6);
               float var9 = Mth.lerp(TEXT_110, 1.0F, var5.z / var6);
               MemoryStack var10 = MemoryStack.stackPush();

               try {
                  ByteBuffer var11 = Std140Builder.onStack(var10, 16)
                     .putVec4(Mth.lerp(var4, 1.0F, var7), Mth.lerp(var4, 1.0F, var8), Mth.lerp(var4, 1.0F, var9), 1.0F)
                     .get();
                  var2.writeToBuffer(this.buffer.slice(), var11);
               } catch (Throwable var16) {
                  if (var10 != null) {
                     try {
                        var10.close();
                     } catch (Throwable var14) {
                        var16.addSuppressed(var14);
                     }
                  }

                  throw var16;
               }

               if (var10 != null) {
                  var10.close();
               }

               this.count = var3;
               this.value = var4;
            }

            RenderPass var17 = var2.createRenderPass(() -> AMBIENCE_WORLD_COLOR3, var1.getColorTextureView(), Optional.empty());

            try {
               var17.setPipeline(this.pipeline11);
               var17.setUniform(WORLDCOLOR2, this.buffer);
               var17.draw(3, 1, 0, 0);
            } catch (Throwable var15) {
               if (var17 != null) {
                  try {
                     var17.close();
                  } catch (Throwable var13) {
                     var15.addSuppressed(var13);
                  }
               }

               throw var15;
            }

            if (var17 != null) {
               var17.close();
            }
         }
      }
   }

   public float getFogStart() {
      return this.nachaloTumana.getValue();
   }

   private void ensureLightningTargets(int var1, int var2) {
      if (this.textureTarget4 == null || this.textureTarget5 == null) {
         this.textureTarget4 = new TextureTarget(AMBIENCE_LIGHTNING_GLOW5, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.textureTarget5 = new TextureTarget(AMBIENCE_LIGHTNING_GLOW6, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget4.width != var1 || this.textureTarget4.height != var2) {
         this.textureTarget4.resize(var1, var2);
         this.textureTarget5.resize(var1, var2);
      }
   }

   public Ambience() {
      super(AMBIENCE, IZMENENIE_POGODY_MIRA, Category.RENDER);
      this.pipeline = PipelineBuilder.create()
         .withLocation(DIMASIK_WEATHER_PARTICLES)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(WEATHER_PARTICLES))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WEATHER_PARTICLES2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WEATHER, UniformType.UNIFORM_BUFFER)
         .withUniform(FOG, UniformType.UNIFORM_BUFFER)
         .build2();
      this.pipeline2 = PipelineBuilder.create()
         .withLocation(DIMASIK_WEATHER_RAIN)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(WEATHER_PARTICLES3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WEATHER_PARTICLES4))
         .addShaderDefine(DIMASIK_RAIN)
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WEATHER2, UniformType.UNIFORM_BUFFER)
         .withUniform(FOG2, UniformType.UNIFORM_BUFFER)
         .withUniform(RAINROOF, UniformType.UNIFORM_BUFFER)
         .withSampler(ROOFSAMPLER)
         .build2();
      this.pipeline3 = PipelineBuilder.create()
         .withLocation(DIMASIK_WEATHER_RAIN2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(WEATHER_GROUND))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WEATHER_GROUND2))
         .addShaderDefine(DIMASIK_RAIN2)
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WEATHER3, UniformType.UNIFORM_BUFFER)
         .withUniform(FOG3, UniformType.UNIFORM_BUFFER)
         .withUniform(RAINROOF2, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER)
         .withSampler(ROOFSAMPLER2)
         .build2();
      this.pipeline4 = PipelineBuilder.create()
         .withLocation(DIMASIK_WEATHER_GROUND)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(WEATHER_GROUND3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WEATHER_GROUND4))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(WEATHER4, UniformType.UNIFORM_BUFFER)
         .withUniform(FOG4, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER2)
         .build2();
      this.pipeline5 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_BLIZZARD)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_BLIZZARD))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(BLIZZARD, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER3)
         .build2();
      this.pipeline6 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_SHADER)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN2))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_SHADER_FOG))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(SHADERFOG, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER4)
         .build2();
      this.pipeline7 = PipelineBuilder.create()
         .withLocation(DIMASIK_SHADER_MIST)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SHADER_MIST_PULSAR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(SHADERMIST, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER5)
         .build2();
      this.pipeline8 = PipelineBuilder.create()
         .withLocation(DIMASIK_SHADER_MIST2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN4))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SHADER_MIST_GALAXY))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(SHADERMIST2, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER6)
         .build2();
      this.pipeline9 = PipelineBuilder.create()
         .withLocation(DIMASIK_SHADER_MIST3)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN5))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(SHADER_MIST_JUICE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(SKYSHADERDATA, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER7)
         .build2();
      this.pipeline10 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_SHADER2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN6))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_SHADER_SKY))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(SKYSAMPLER)
         .withSampler(DEPTHSAMPLER8)
         .build2();
      this.pipeline11 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_WORLD)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN7))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_WORLD_COLOR))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(blendFunction)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(WORLDCOLOR, UniformType.UNIFORM_BUFFER)
         .build2();
      this.pipeline12 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING2))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(LIGHTNING, UniformType.UNIFORM_BUFFER)
         .build2();
      this.pipeline13 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING3))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING_CORE))
         .setCompareOp(CompareOp.GREATER_THAN_OR_EQUAL)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(LIGHTNING2, UniformType.UNIFORM_BUFFER)
         .build2();
      this.pipeline14 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING3)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN8))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING_FLASH))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(LIGHTNINGFLASH, UniformType.UNIFORM_BUFFER)
         .withSampler(DEPTHSAMPLER9)
         .build2();
      this.pipeline15 = PipelineBuilder.create()
         .withLocation(DIMASIK_WEATHER_GROUND2)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_PASS))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(WEATHER_GROUND_COMPOSITE))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER0)
         .build2();
      this.pipeline16 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING4)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN9))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING_GLOW))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withSampler(INSAMPLER)
         .build2();
      this.pipeline17 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING5)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN10))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING_GLOW2))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .reset()
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(LIGHTNINGGLOWBLUR, UniformType.UNIFORM_BUFFER)
         .withSampler(INSAMPLER2)
         .build2();
      this.pipeline18 = PipelineBuilder.create()
         .withLocation(DIMASIK_AMBIENCE_LIGHTNING6)
         .withVertexShader(IdentifierFactory.getCoreIdentifier(HANDS_FULLSCREEN11))
         .withFragmentShader(IdentifierFactory.getCoreIdentifier(AMBIENCE_LIGHTNING_GLOW3))
         .setCompareOp(CompareOp.ALWAYS_PASS)
         .setEnabled(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(PipelineBuilder.vertexFormat, PrimitiveTopology.TRIANGLES)
         .withUniform(LIGHTNINGGLOWCOMPOSITE, UniformType.UNIFORM_BUFFER)
         .withSampler(BLOOMSAMPLER)
         .build2();
      this.count = count4;
      this.value = Float.NaN;
      this.time = TEXT_15;
      this.buffers = new GpuBuffer[3];
      this.times = new long[3];
      this.buffers2 = new GpuBuffer[3];
      this.ambienceBeamList = new ArrayList<>();
      this.matrix = new Matrix4f();
      this.matrix2 = new Matrix4f();
      this.matrix3 = new Matrix4f();
      this.matrix4 = new Matrix4f();
      this.count3 = -1;
      this.tuman = new MultiChoiceSetting(TUMAN, new ModuleOption(NONE_NE_DELAT), new ModuleOption(OCHISTIT), new ModuleOption(PEREOPREDELIT));
      this.konetsTumana = new SliderSetting(KONETS_TUMANA, 1.0F, TEXT_16, TEXT_17).setValue4(TEXT_18).visibleWhen(() -> this.tuman.matchesOption(PEREOPREDELIT5));
      this.nachaloTumana = new SliderSetting(NACHALO_TUMANA, TEXT_19, TEXT_20, TEXT_21).setValue4(TEXT_22).visibleWhen(() -> this.tuman.matchesOption(PEREOPREDELIT4)).linkTo(this.konetsTumana);
      this.autoColorUnder = new CheckboxSetting(AUTO_COLOR_UNDER, true);
      this.colorTumana = new ColorSetting(COLOR_TUMANA, false, -1).visibleWhen(() -> this.tuman.matchesOption(PEREOPREDELIT3));
      this.sheyderNeba = new MultiChoiceSetting(
         SHEYDER_NEBA,
         new ModuleOption(NONE),
         new ModuleOption(PULSAR),
         new ModuleOption(GALAKTIKA),
         new ModuleOption(SOK),
         new ModuleOption(KOSMOS),
         new ModuleOption(MLECHNYY_PUT),
         new ModuleOption(PURPLE),
         new ModuleOption(AVRORA),
         new ModuleOption(AVRORA_2),
         new ModuleOption(TUMANNOST),
         new ModuleOption(PLAZMA),
         new ModuleOption(ISTOCHNIK),
         new ModuleOption(NEBULA)
      );
      this.intensivnostSheydera = new SliderSetting(INTENSIVNOST_SHEYDERA, 1.0F, 0.0F, TEXT_23).setValue4(TEXT_24).visibleWhen(() -> this.isActive() || this.isSkyShader());
      this.speedSheydera = new SliderSetting(SPEED_SHEYDERA, TEXT_25, 0.0F, TEXT_26).setValue4(TEXT_27).visibleWhen(this::isActive);
      this.zvezdy = new CheckboxSetting(ZVEZDY, false).visibleWhen(this::isNebulaShader2);
      this.speedNeba = new SliderSetting(SPEED_NEBA, 1.0F, TEXT_28, TEXT_29).setValue4(TEXT_30).visibleWhen(() -> this.isAnyEnabled() || this.isSkyShader());
      this.sizeNeba = new SliderSetting(SIZE_NEBA, TEXT_31, 1.0F, TEXT_32).setValue4(TEXT_33).visibleWhen(this::isPulsarShader);
      this.intensivnostNeba = new SliderSetting(INTENSIVNOST_NEBA, TEXT_34, TEXT_35, TEXT_36).setValue4(TEXT_37).visibleWhen(this::isPulsarShader);
      this.opacityNeba = new SliderSetting(OPACITY_NEBA, 1.0F, TEXT_38, 1.0F).setValue4(TEXT_39).visibleWhen(() -> this.isAnyEnabled() || this.isSkyShader());
      this.strengthAvrory = new SliderSetting(STRENGTH_AVRORY, 1.0F, TEXT_40, 1.0F).setValue4(TEXT_41).visibleWhen(this::isNebulaShader);
      this.speedAvrory = new SliderSetting(SPEED_AVRORY, 1.0F, TEXT_42, TEXT_43).setValue4(TEXT_44).visibleWhen(this::isNebulaShader);
      this.masshtabAvrory = new SliderSetting(MASSHTAB_AVRORY, TEXT_45, TEXT_46, TEXT_47).setValue4(TEXT_48).visibleWhen(this::isNebulaShader);
      this.zvezdyAvrory = new SliderSetting(ZVEZDY_AVRORY, TEXT_49, 0.0F, 1.0F).setValue4(TEXT_50).visibleWhen(this::isNebulaShader);
      this.colorAvrory1 = new ColorSetting(COLOR_AVRORY_1, false, TEXT_51).visibleWhen(() -> this.isNebulaShader() && !this.autoColorUnder.getValue());
      this.colorAvrory2 = new ColorSetting(COLOR_AVRORY_2, false, TEXT_52).visibleWhen(() -> this.isNebulaShader() && !this.autoColorUnder.getValue());
      this.vanilnoeSky = new CheckboxSetting(VANILNOE_SKY, false).visibleWhen(this::isNebulaShader);
      this.pogoda = new MultiChoiceSetting(
         POGODA,
         new ModuleOption(NONE_NE_DELAT2),
         new ModuleOption(OCHISTIT2),
         new ModuleOption(RAIN),
         new ModuleOption(SNOW),
         new ModuleOption(PURGA)
      );
      this.time5 = new TimeSetting(
         TIME,
         new ModuleOption(OBYCHNOE),
         new ModuleOption(MORNING),
         new ModuleOption(DAY),
         new ModuleOption(EVENING),
         new ModuleOption(ZAKAT),
         new ModuleOption(NIGHT)
      );
      this.colorMira = new MultiChoiceSetting(COLOR_MIRA, new ModuleOption(NONE2), new ModuleOption(THEME), new ModuleOption(SVOY));
      this.ottenokMira = new ColorSetting(OTTENOK_MIRA, false, -1).visibleWhen(() -> this.colorMira.matchesOption(SVOY2));
      this.strengthTsvetaMira = new SliderSetting(STRENGTH_TSVETA_MIRA, TEXT_53, 0.0F, TEXT_54).setValue4(TEXT_55).visibleWhen(() -> !this.colorMira.matchesOption(NONE6));
      this.intensivnostPogody = new SliderSetting(INTENSIVNOST_POGODY, TEXT_56, TEXT_57, 1.0F).setValue4(TEXT_58).visibleWhen(this::isBadWeather);
      this.rangePogody = new SliderSetting(RANGE_POGODY, TEXT_59, TEXT_60, TEXT_61).setValue4(1.0F).visibleWhen(this::isBadWeather);
      this.speedPadeniya = new SliderSetting(SPEED_PADENIYA, 1.0F, TEXT_62, 2.0F).setValue4(TEXT_63).visibleWhen(this::isBadWeather);
      this.sizeChastitsPogody = new SliderSetting(SIZE_CHASTITS_POGODY, 1.0F, TEXT_64, 2.0F).setValue4(TEXT_65).visibleWhen(this::isBadWeather);
      this.speedVetra = new SliderSetting(SPEED_VETRA, TEXT_66, 0.0F, TEXT_67).setValue4(TEXT_68).visibleWhen(this::isBadWeather);
      this.directionVetra = new SliderSetting(DIRECTION_VETRA, 0.0F, TEXT_69, TEXT_70).setValue4(TEXT_71).visibleWhen(this::isBadWeather);
      this.effectsPogodyZemle = new CheckboxSetting(EFFECTS_POGODY_ZEMLE, true).visibleWhen(this::isBadWeather);
      this.timeEffektaZemle = new SliderSetting(TIME_EFFEKTA_ZEMLE, TEXT_72, TEXT_73, TEXT_74).setValue4(TEXT_75).visibleWhen(() -> this.isBadWeather() && this.effectsPogodyZemle.getValue());
      this.sizeEffektaZemle = new SliderSetting(SIZE_EFFEKTA_ZEMLE, TEXT_76, TEXT_77, TEXT_78).setValue4(TEXT_79).visibleWhen(() -> this.isBadWeather() && this.effectsPogodyZemle.getValue());
      this.colorDozhdya = new ColorSetting(COLOR_DOZHDYA, false, TEXT_80).visibleWhen(() -> this.pogoda.matchesOption(RAIN7) && !this.autoColorUnder.getValue());
      this.colorSnega = new ColorSetting(COLOR_SNEGA, false, -1).visibleWhen(() -> (this.pogoda.matchesOption(SNOW4) || this.pogoda.matchesOption(PURGA5)) && !this.autoColorUnder.getValue());
      this.lightning = new CheckboxSetting(LIGHTNING3, true);
      this.speedPoyavleniya = new SliderSetting(SPEED_POYAVLENIYA, 1.0F, TEXT_81, TEXT_82).setValue4(TEXT_83).visibleWhen(this.lightning::getValue);
      this.countMolniy = new SliderSetting(COUNT_MOLNIY, 1.0F, 1.0F, TEXT_84).setValue4(1.0F).visibleWhen(this.lightning::getValue);
      this.soundsGroma = new CheckboxSetting(SOUNDS_GROMA, false).visibleWhen(this.lightning::getValue);
      this.volumeGroma = new SliderSetting(VOLUME_GROMA, TEXT_85, 0.0F, 1.0F).setValue4(TEXT_86).visibleWhen(() -> this.lightning.getValue() && this.soundsGroma.getValue());
      this.udalyatClouds = new CheckboxSetting(UDALYAT_CLOUDS, false);
      this.eventListener = this::updateFog;
      this.eventListener2 = var1 -> this.updateThunderSounds();
      this.addSettings(
         this.tuman,
         this.nachaloTumana,
         this.konetsTumana,
         this.autoColorUnder,
         this.colorTumana,
         this.sheyderNeba,
         this.intensivnostSheydera,
         this.speedSheydera,
         this.zvezdy,
         this.speedNeba,
         this.sizeNeba,
         this.intensivnostNeba,
         this.opacityNeba,
         this.strengthAvrory,
         this.speedAvrory,
         this.masshtabAvrory,
         this.zvezdyAvrory,
         this.colorAvrory1,
         this.colorAvrory2,
         this.vanilnoeSky,
         this.time5,
         this.colorMira,
         this.ottenokMira,
         this.strengthTsvetaMira,
         this.pogoda,
         this.intensivnostPogody,
         this.rangePogody,
         this.speedPadeniya,
         this.sizeChastitsPogody,
         this.speedVetra,
         this.directionVetra,
         this.effectsPogodyZemle,
         this.timeEffektaZemle,
         this.sizeEffektaZemle,
         this.colorDozhdya,
         this.colorSnega,
         this.lightning,
         this.speedPoyavleniya,
         this.countMolniy,
         this.soundsGroma,
         this.volumeGroma,
         this.udalyatClouds
      );
   }

   public void closeResources() {
      this.renderer.close();
      if (this.isNebulaShader()) {
         this.time = TEXT_102;
      }

      this.stopSound();
      this.renderer2.close();
      this.rainRoofTexture.close();
      this.time2 = 0L;
   }

   private boolean shouldTintWorld() {
      return this.isEnabled() && !this.colorMira.matchesOption(NONE4) && this.strengthTsvetaMira.getValue() > 0.0F && mc.level != null;
   }

   private void spawnLightning(Vec3 var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      double var3 = Math.toRadians(-mc.gameRenderer.mainCamera().yRot());
      double var5 = var3 + var2.nextDouble(TEXT_191, TEXT_192);
      double var7 = var2.nextDouble(TEXT_193, TEXT_194);
      double var9 = var1.x + Math.sin(var5) * var7;
      double var11 = var1.z + Math.cos(var5) * var7;
      int var13 = mc.level.getHeight(Types.WORLD_SURFACE, Mth.floor(var9), Mth.floor(var11));
      if (var13 <= mc.level.getMinY() + 2) {
         var13 = Mth.floor(var1.y - TEXT_195);
      }

      double var14 = Math.max(var13 + var2.nextDouble(TEXT_196, TEXT_197), var1.y + TEXT_198);
      double var16 = var9 + var2.nextDouble(TEXT_199, TEXT_200);
      double var18 = var11 + var2.nextDouble(TEXT_201, TEXT_202);
      this.position = new Vec3(var16, var14, var18);
      this.position2 = new Vec3(var9, var13 + TEXT_203, var11);
      byte var20 = 25;
      double[] var21 = new double[var20];
      double[] var22 = new double[var20];
      Random var23 = new Random(var2.nextLong());
      generateNoise(var21, 0, var20 - 1, TEXT_204, var23);
      generateNoise(var22, 0, var20 - 1, TEXT_205, var23);
      ArrayList var24 = new ArrayList(var20);

      for (int var25 = 0; var25 < var20; var25++) {
         double var26 = (double)var25 / (var20 - 1);
         double var28 = Mth.lerp(var26, var16, var9) + var21[var25];
         double var30 = Mth.lerp(var26, var14, var13 + TEXT_206);
         double var32 = Mth.lerp(var26, var18, var11) + var22[var25];
         var24.add(new Vec3(var28, var30, var32));
         if (var25 > 0) {
            this.ambienceBeamList.add(new Ambience.AmbienceBeam((Vec3)var24.get(var25 - 1), (Vec3)var24.get(var25), 1.0F));
         }
      }

      for (int var35 = 3; var35 < var20 - 3; var35 += var2.nextInt(3, 6)) {
         if (!(var2.nextFloat() > TEXT_207)) {
            Vec3 var36 = (Vec3)var24.get(var35);
            double var27 = var2.nextDouble(0.0, amount9);
            int var29 = var2.nextInt(3, 7);

            for (int var37 = 0; var37 < var29; var37++) {
               float var31 = TEXT_208 * (1.0F - (float)var37 / var29);
               double var38 = TEXT_209 + var37 * TEXT_210;
               Vec3 var34 = var36.add(
                  Math.sin(var27) * var38 + var2.nextDouble(TEXT_211, TEXT_212),
                  -var2.nextDouble(TEXT_213, TEXT_214),
                  Math.cos(var27) * var38 + var2.nextDouble(TEXT_215, TEXT_216)
               );
               this.ambienceBeamList.add(new Ambience.AmbienceBeam(var36, var34, Math.max(TEXT_217, var31)));
               var36 = var34;
            }
         }
      }
   }

   private void update(Matrix4f var1, Matrix4f var2) {
      if (this.canRenderLightning() && var1 != null && var2 != null) {
         long var3 = System.nanoTime();
         if (this.time4 == 0L) {
            this.scheduleNext(var3);
         }

         if (this.time3 == 0L && var3 >= this.time4) {
            this.spawnLightning(mc.gameRenderer.mainCamera().position(), var3);
         }

         if (this.time3 != 0L && !this.ambienceBeamList.isEmpty()) {
            float var5 = (float)(var3 - this.time3) / value6;
            if (var5 >= TEXT_154) {
               this.ambienceBeamList.clear();
               this.time3 = 0L;
               this.position = null;
               this.position2 = null;
               this.scheduleNext(var3);
            } else {
               float var6 = getFogDensity(var5);
               if (!(var6 <= TEXT_155)) {
                  RenderTarget var7 = mc.gameRenderer.mainRenderTarget();
                  if (var7 != null && var7.getColorTexture() != null && var7.getDepthTexture() != null && !var7.getDepthTexture().isClosed()) {
                     Vec3 var8 = mc.gameRenderer.mainCamera().position();
                     int var9 = ThemeManager.getThemeColor2(ThemeColor.MAIN) | TEXT_156;
                     int var10 = ColorHelper.mixColors(var9, ColorHelper.packRgb(255, 255, 255), TEXT_157);
                     int var11 = ColorHelper.mixColors(var9, ColorHelper.packRgb(255, 255, 255), TEXT_158);
                     Vector4f var12 = ColorHelper.toVector4f(var9);
                     Vector4f var13 = ColorHelper.toVector4f(var10);
                     Vector4f var14 = ColorHelper.toVector4f(var11);
                     this.renderLightning(var7, var1, var2, var8, var6, var12);
                     TextureTarget var15 = this.getGlowTarget(var7.width, var7.height);
                     CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
                     float var17 = smoothStep(var6);
                     var16.clearColorTexture(var15.getColorTexture(), new Vector4f(0.0F));
                     var15.copyDepthFrom(var7);
                     this.renderBeams(var15, var1, var2, var8, TEXT_159, new Vector4f(var12.x, var12.y, var12.z, 1.0F), 0);
                     this.apply(var15, var7, var9, var10, TEXT_160 * var17, TEXT_161 * var17);
                     this.renderBeams(var7, var1, var2, var8, TEXT_162, new Vector4f(var13.x, var13.y, var13.z, var6), 1);
                     this.renderBeams(var7, var1, var2, var8, TEXT_163, new Vector4f(var14.x, var14.y, var14.z, var6), 2);
                  }
               }
            }
         }
      } else {
         this.ambienceBeamList.clear();
         this.time3 = 0L;
         this.time4 = 0L;
         this.position = null;
         this.position2 = null;
      }
   }

   private void cleanup() {
      if (this.textureTarget4 != null) {
         this.textureTarget4.destroyBuffers();
      }

      if (this.textureTarget5 != null) {
         this.textureTarget5.destroyBuffers();
      }

      this.textureTarget4 = null;
      this.textureTarget5 = null;
      if (this.buffer7 != null && !this.buffer7.isClosed()) {
         this.buffer7.close();
      }

      if (this.buffer8 != null && !this.buffer8.isClosed()) {
         this.buffer8.close();
      }

      if (this.buffer9 != null && !this.buffer9.isClosed()) {
         this.buffer9.close();
      }

      this.buffer7 = null;
      this.buffer8 = null;
      this.buffer9 = null;
   }

   private void renderGlow(RenderTarget var1, CommandEncoder var2, int var3, int var4, float var5) {
      float var6 = (float)(System.currentTimeMillis() - this.time) / TEXT_118;
      Quaternionf var7 = mc.gameRenderer.mainCamera().rotation();
      int var8 = ThemeManager.getThemeColor2(ThemeColor.MAIN) | TEXT_119;
      int var9 = ThemeManager.getThemeColor2(ThemeColor.MAIN_TWO) | TEXT_120;
      Vector4f var10 = ColorHelper.toVector4f(var8);
      Vector4f var11 = ColorHelper.toVector4f(var9);
      Vector4f var12 = ColorHelper.toVector4f(ColorHelper.mixColors(var8, -8054, TEXT_121));
      Vector4f var13 = ColorHelper.toVector4f(this.getColor(this.colorTumana.getValue()) | TEXT_122);
      MemoryStack var14 = MemoryStack.stackPush();

      try {
         ByteBuffer var15 = Std140Builder.onStack(var14, 160)
            .putVec4(var3, var4, var6, this.speedNeba.getValue())
            .putVec4(this.intensivnostSheydera.getValue(), this.opacityNeba.getValue(), var5, 0.0F)
            .putVec4(var7.x, var7.y, var7.z, var7.w)
            .putVec4(var10.x, var10.y, var10.z, var10.w)
            .putVec4(var11.x, var11.y, var11.z, var11.w)
            .putVec4(var10.x, var10.y, var10.z, var10.w)
            .putVec4(var11.x, var11.y, var11.z, var11.w)
            .putVec4(var12.x, var12.y, var12.z, var12.w)
            .putVec4(var13.x, var13.y, var13.z, var13.w)
            .putVec4(this.nachaloTumana.getValue(), this.konetsTumana.getValue(), 0.0F, 0.0F)
            .get();
         var2.writeToBuffer(this.buffer4.slice(), var15);
         RenderPass var16 = var2.createRenderPass(() -> AMBIENCE_JUICE_SKY2, this.textureTarget.getColorTextureView(), Optional.empty());

         try {
            var16.setPipeline(this.pipeline9);
            var16.bindTexture(DEPTHSAMPLER12, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var16.setUniform(SKYSHADERDATA2, this.buffer4);
            var16.draw(3, 1, 0, 0);
         } catch (Throwable var21) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var16 != null) {
            var16.close();
         }
      } catch (Throwable var22) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var19) {
               var22.addSuppressed(var19);
            }
         }

         throw var22;
      }

      if (var14 != null) {
         var14.close();
      }
   }

   private boolean canRenderLightning() {
      return this.isEnabled()
         && this.lightning.getValue()
         && mc.player != null
         && mc.level != null
         && mc.gameRenderer != null
         && mc.gameRenderer.mainCamera() != null
         && mc.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   private void writeUniforms(CommandEncoder var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      MemoryStack var8 = MemoryStack.stackPush();

      try {
         ByteBuffer var9 = Std140Builder.onStack(var8, 32).putVec2(1.0F / var2, 1.0F / var3).putVec2(1.0F, 0.0F).putVec2(TEXT_171, TEXT_172).align(16).get();
         var1.writeToBuffer(this.buffer7.slice(), var9);
         ByteBuffer var10 = Std140Builder.onStack(var8, 32).putVec2(1.0F / var2, 1.0F / var3).putVec2(0.0F, 1.0F).putVec2(TEXT_173, TEXT_174).align(16).get();
         var1.writeToBuffer(this.buffer8.slice(), var10);
         Vector4f var11 = ColorHelper.toVector4f(var4 | TEXT_175);
         Vector4f var12 = ColorHelper.toVector4f(var5 | TEXT_176);
         ByteBuffer var13 = Std140Builder.onStack(var8, 48)
            .putVec4(var6, var7, 0.0F, 0.0F)
            .putVec4(var11.x, var11.y, var11.z, 1.0F)
            .putVec4(var12.x, var12.y, var12.z, 1.0F)
            .get();
         var1.writeToBuffer(this.buffer9.slice(), var13);
      } catch (Throwable var15) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private void ensureTarget(int var1, int var2) {
      if (this.textureTarget == null) {
         this.textureTarget = new TextureTarget(AMBIENCE_SHADER_SKY2, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.textureTarget.width != var1 || this.textureTarget.height != var2) {
         this.textureTarget.resize(var1, var2);
      }
   }

   private void applyLightning(CommandEncoder var1, RenderTarget var2, RenderTarget var3, GpuBuffer var4) {
      RenderPass var5 = var1.createRenderPass(() -> AMBIENCE_LIGHTNING_DUAL, var3.getColorTextureView(), Optional.empty());

      try {
         var5.setPipeline(this.pipeline17);
         var5.bindTexture(INSAMPLER4, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var5.setUniform(LIGHTNINGGLOWBLUR2, var4);
         var5.draw(3, 1, 0, 0);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private boolean isNebulaShader() {
      return this.sheyderNeba.matchesOption(AVRORA_22);
   }

   public void render(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      this.render(var1, var2);
      this.render();
      this.renderSky(var1, var2, var3);
   }

   private boolean isFogEnabled2() {
      if (DimasikClient.getDimasikClient() != null && DimasikClient.getDimasikClient().getClientManagerRegistry() != null && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager() != null) {
         FogAtmosphere var1 = DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getFogAtmosphere();
         return var1 != null && var1.isEnabled();
      } else {
         return false;
      }
   }

   private int getThemeColor(int var1, ThemeColor var2) {
      return this.autoColorUnder.getValue() ? ThemeManager.getThemeColor2(var2) : var1;
   }

   private GpuBuffer getQuadBuffer() {
      if (this.buffer6 == null || this.buffer6.isClosed()) {
         Matrix4f var1 = new Matrix4f();
         BufferBuilder var2 = BufferBuilderPool.getPooledBufferBuilder().createBuffer(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         var2.addVertex(var1, TEXT_280, TEXT_281, 0.0F);
         var2.addVertex(var1, 1.0F, TEXT_282, 0.0F);
         var2.addVertex(var1, 1.0F, 1.0F, 0.0F);
         var2.addVertex(var1, TEXT_283, 1.0F, 0.0F);
         MeshData var3 = var2.buildOrThrow();

         try {
            this.count2 = var3.drawState().indexCount();
            this.buffer6 = RenderSystem.getDevice().createBuffer(() -> AMBIENCE_SHARED_FULLSCREEN, 32, var3.vertexBuffer());
         } catch (Throwable var7) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var3 != null) {
            var3.close();
         }
      }

      return this.buffer6;
   }

   private void updateThunderSounds() {
      if (!this.canRenderLightning() || !this.soundsGroma.getValue() || this.volumeGroma.getValue() <= 0.0F) {
         this.stopSound();
      } else if (!mc.isPaused() && this.count3 >= 0) {
         if (this.count3-- <= 0) {
            this.ambienceSound = new Ambience.AmbienceSound(this.position3);
            this.position3 = null;
            mc.getSoundManager().play(this.ambienceSound);
         }
      }
   }

   private void spawnLightning(Vec3 var1, long var2) {
      this.ambienceBeamList.clear();
      int var4 = Math.max(1, Math.round(this.countMolniy.getValue()));

      for (int var5 = 0; var5 < var4; var5++) {
         this.spawnLightning(var1);
      }

      this.time3 = var2;
      this.playThunder(var1);
   }

   private void closeBuffers() {
      for (int var1 = 0; var1 < this.buffers.length; var1++) {
         GpuBuffer var2 = this.buffers[var1];
         if (var2 != null && !var2.isClosed()) {
            var2.close();
         }

         this.buffers[var1] = null;
         this.times[var1] = 0L;
         GpuBuffer var3 = this.buffers2[var1];
         if (var3 != null && !var3.isClosed()) {
            var3.close();
         }

         this.buffers2[var1] = null;
      }

      if (this.buffer10 != null && !this.buffer10.isClosed()) {
         this.buffer10.close();
      }

      this.buffer10 = null;
   }

   public void renderComposite(Matrix4f var1, Matrix4f var2, GpuBufferSlice var3) {
      this.renderSky(var1, var2, var3);
   }

   private void close() {
      this.renderer.close();
      this.time = TEXT_126;
      if (this.textureTarget != null) {
         this.textureTarget.destroyBuffers();
         this.textureTarget = null;
      }

      if (this.buffer3 != null) {
         this.buffer3.close();
         this.buffer3 = null;
      }

      if (this.buffer2 != null) {
         this.buffer2.close();
         this.buffer2 = null;
      }

      if (this.buffer4 != null) {
         this.buffer4.close();
         this.buffer4 = null;
      }
   }

   private record AmbienceBeam(Vec3 start, Vec3 end, float strength) {
   }

   private final class AmbienceSound extends AbstractTickableSoundInstance {
      public final ClientLevel level = MinecraftAccess.mc.level;
      public static final float TEXT_1 = 0.85F;
      public static final float TEXT_2 = 0.2F;

      public AmbienceSound(Vec3 var2) {
         super(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.MASTER, RandomSource.create());
         this.x = var2.x;
         this.y = var2.y;
         this.z = var2.z;
         this.volume = Ambience.this.volumeGroma.getValue();
         this.pitch = TEXT_1 + this.random.nextFloat() * TEXT_2;
         this.attenuation = Attenuation.NONE;
      }

      public void tick() {
         if (MinecraftAccess.mc.level == this.level && Ambience.this.canRenderLightning() && Ambience.this.soundsGroma.getValue()) {
            this.volume = Ambience.this.volumeGroma.getValue();
         } else {
            this.stop();
         }
      }

      public void finish() {
         this.stop();
      }
   }
}
