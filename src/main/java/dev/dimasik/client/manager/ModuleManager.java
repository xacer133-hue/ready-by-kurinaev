package dev.dimasik.client.manager;

import dev.dimasik.client.module.Module;
import dev.dimasik.client.module.autobuy.AutoBuy;
import dev.dimasik.client.module.combat.AiAimbot;
import dev.dimasik.client.module.combat.AiTester;
import dev.dimasik.client.module.combat.AimAssist;
import dev.dimasik.client.module.combat.Aimbot;
import dev.dimasik.client.module.combat.AntiBot;
import dev.dimasik.client.module.combat.AntiThors;
import dev.dimasik.client.module.combat.ArrowSwap;
import dev.dimasik.client.module.combat.Aura;
import dev.dimasik.client.module.combat.AutoAnchor;
import dev.dimasik.client.module.combat.AutoExplosion;
import dev.dimasik.client.module.combat.AutoPotion;
import dev.dimasik.client.module.combat.AutoShift;
import dev.dimasik.client.module.combat.AutoSwap;
import dev.dimasik.client.module.combat.AutoThrow;
import dev.dimasik.client.module.combat.AutoTotem;
import dev.dimasik.client.module.combat.AutoWebTrap;
import dev.dimasik.client.module.combat.Backtrack;
import dev.dimasik.client.module.combat.Blocker;
import dev.dimasik.client.module.combat.Criticals;
import dev.dimasik.client.module.combat.CrystalAura;
import dev.dimasik.client.module.combat.CrystalOptimizer;
import dev.dimasik.client.module.combat.ElytraTarget;
import dev.dimasik.client.module.combat.FastBow;
import dev.dimasik.client.module.combat.HitBox;
import dev.dimasik.client.module.combat.NoEntityTrace;
import dev.dimasik.client.module.combat.NoFriendDamage;
import dev.dimasik.client.module.combat.PvPHelper;
import dev.dimasik.client.module.combat.TargetPearl;
import dev.dimasik.client.module.combat.TriggerBot;
import dev.dimasik.client.module.combat.Velocity;
import dev.dimasik.client.module.misc.AhHelper;
import dev.dimasik.client.module.misc.AimingItems;
import dev.dimasik.client.module.misc.AntiServerSwap;
import dev.dimasik.client.module.misc.AnyDesk;
import dev.dimasik.client.module.misc.AppleFarmer;
import dev.dimasik.client.module.misc.AutoAccept;
import dev.dimasik.client.module.misc.AutoBrewerBuilder;
import dev.dimasik.client.module.misc.AutoContract;
import dev.dimasik.client.module.misc.AutoDuel;
import dev.dimasik.client.module.misc.AutoEvent;
import dev.dimasik.client.module.misc.AutoFish;
import dev.dimasik.client.module.misc.AutoInventory;
import dev.dimasik.client.module.misc.AutoJoiner;
import dev.dimasik.client.module.misc.AutoLeave;
import dev.dimasik.client.module.misc.AutoMessage;
import dev.dimasik.client.module.misc.AutoPotionSwap;
import dev.dimasik.client.module.misc.AutoRespawn;
import dev.dimasik.client.module.misc.AutoTool;
import dev.dimasik.client.module.misc.AutoWarden;
import dev.dimasik.client.module.misc.ChestStealer;
import dev.dimasik.client.module.misc.ClickFriend;
import dev.dimasik.client.module.misc.ClickPearl;
import dev.dimasik.client.module.misc.ClientSounds;
import dev.dimasik.client.module.misc.CreamyKeys;
import dev.dimasik.client.module.misc.DiscordPresenceModule;
import dev.dimasik.client.module.misc.EcExploit;
import dev.dimasik.client.module.misc.ElytraSwap;
import dev.dimasik.client.module.misc.FastBreak;
import dev.dimasik.client.module.misc.FreeCam;
import dev.dimasik.client.module.misc.FreeLook;
import dev.dimasik.client.module.misc.FuntimeHelper;
import dev.dimasik.client.module.misc.GroundLoot;
import dev.dimasik.client.module.misc.HeadSwap;
import dev.dimasik.client.module.misc.HolyWorldHelper;
import dev.dimasik.client.module.misc.HpHelper;
import dev.dimasik.client.module.misc.IRC;
import dev.dimasik.client.module.misc.InventorySort;
import dev.dimasik.client.module.misc.ItemScroller;
import dev.dimasik.client.module.misc.KeyFinder;
import dev.dimasik.client.module.misc.KillMessage;
import dev.dimasik.client.module.misc.KitHelper;
import dev.dimasik.client.module.misc.LeaveTracker;
import dev.dimasik.client.module.misc.LootTracker;
import dev.dimasik.client.module.misc.MusicPlayer;
import dev.dimasik.client.module.misc.NameProtect;
import dev.dimasik.client.module.misc.NoInteract;
import dev.dimasik.client.module.misc.OpenWalls;
import dev.dimasik.client.module.misc.Optimization;
import dev.dimasik.client.module.misc.PacketDebug;
import dev.dimasik.client.module.misc.Party;
import dev.dimasik.client.module.misc.PlayerEmotes;
import dev.dimasik.client.module.misc.PotionSwap;
import dev.dimasik.client.module.misc.PvpSafe;
import dev.dimasik.client.module.misc.ResourcePackSpoofer;
import dev.dimasik.client.module.misc.RWFixer;
import dev.dimasik.client.module.misc.RgExploit;
import dev.dimasik.client.module.misc.RwHelper;
import dev.dimasik.client.module.misc.ScoreboardHP;
import dev.dimasik.client.module.misc.TapeMouse;
import dev.dimasik.client.module.misc.UseTracker;
import dev.dimasik.client.module.movement.AirJump;
import dev.dimasik.client.module.movement.AirStuck;
import dev.dimasik.client.module.movement.AutoSprint;
import dev.dimasik.client.module.movement.BlockFly;
import dev.dimasik.client.module.movement.DragonFly;
import dev.dimasik.client.module.movement.ElytraBooster;
import dev.dimasik.client.module.movement.ElytraFly;
import dev.dimasik.client.module.movement.ElytraMotion;
import dev.dimasik.client.module.movement.FakeLag;
import dev.dimasik.client.module.movement.Fly;
import dev.dimasik.client.module.movement.GrimGlide;
import dev.dimasik.client.module.movement.GuiMove;
import dev.dimasik.client.module.movement.Jesus;
import dev.dimasik.client.module.movement.LongJump;
import dev.dimasik.client.module.movement.NoClip;
import dev.dimasik.client.module.movement.NoDelay;
import dev.dimasik.client.module.movement.NoFall;
import dev.dimasik.client.module.movement.NoPush;
import dev.dimasik.client.module.movement.NoSlow;
import dev.dimasik.client.module.movement.NoWeb;
import dev.dimasik.client.module.movement.NoWebController;
import dev.dimasik.client.module.movement.PearlBoost;
import dev.dimasik.client.module.movement.Speed;
import dev.dimasik.client.module.movement.Spider;
import dev.dimasik.client.module.movement.Strafe;
import dev.dimasik.client.module.movement.TPLoot;
import dev.dimasik.client.module.movement.TargetStrafe;
import dev.dimasik.client.module.movement.Timer;
import dev.dimasik.client.module.movement.TpBack;
import dev.dimasik.client.module.movement.WaterSpeed;
import dev.dimasik.client.module.movement.WindHop;
import dev.dimasik.client.module.render.Ambience;
import dev.dimasik.client.module.render.AntiAim;
import dev.dimasik.client.module.render.ArmorDurability;
import dev.dimasik.client.module.render.Arrows;
import dev.dimasik.client.module.render.AspectRatio;
import dev.dimasik.client.module.render.Beautiful;
import dev.dimasik.client.module.render.BetterMinecraft;
import dev.dimasik.client.module.render.BlockESP;
import dev.dimasik.client.module.render.BlockOverlay;
import dev.dimasik.client.module.render.CatPet;
import dev.dimasik.client.module.render.Chams;
import dev.dimasik.client.module.render.ChinaHat;
import dev.dimasik.client.module.render.ClickGui;
import dev.dimasik.client.module.render.Crosshair;
import dev.dimasik.client.module.render.CubeField;
import dev.dimasik.client.module.render.Cubes;
import dev.dimasik.client.module.render.Cursor;
import dev.dimasik.client.module.render.CustomCrystal;
import dev.dimasik.client.module.render.DeathManager;
import dev.dimasik.client.module.render.ESP;
import dev.dimasik.client.module.render.EntityEspModule;
import dev.dimasik.client.module.render.FakePlayer;
import dev.dimasik.client.module.render.FireFly;
import dev.dimasik.client.module.render.FireworkESP;
import dev.dimasik.client.module.render.FogAtmosphere;
import dev.dimasik.client.module.render.FullBright;
import dev.dimasik.client.module.render.GhostHit;
import dev.dimasik.client.module.render.Hands;
import dev.dimasik.client.module.render.HitEffect;
import dev.dimasik.client.module.render.HitMarkers;
import dev.dimasik.client.module.render.HitWave;
import dev.dimasik.client.module.render.HoleESP;
import dev.dimasik.client.module.render.Hud;
import dev.dimasik.client.module.render.ImpactNova;
import dev.dimasik.client.module.render.Invoker;
import dev.dimasik.client.module.render.ItemPhysics;
import dev.dimasik.client.module.render.JumpCircle;
import dev.dimasik.client.module.render.KillCards;
import dev.dimasik.client.module.render.KillEffects;
import dev.dimasik.client.module.render.KillSpray;
import dev.dimasik.client.module.render.LineGlyphs;
import dev.dimasik.client.module.render.MotionBlur;
import dev.dimasik.client.module.render.Particles;
import dev.dimasik.client.module.render.Picture;
import dev.dimasik.client.module.render.PlayerAlert;
import dev.dimasik.client.module.render.Prediction;
import dev.dimasik.client.module.render.Removals;
import dev.dimasik.client.module.render.Saturation;
import dev.dimasik.client.module.render.SeeInvisible;
import dev.dimasik.client.module.render.ShaderMist;
import dev.dimasik.client.module.render.ShulkerView;
import dev.dimasik.client.module.render.SkeletonESP;
import dev.dimasik.client.module.render.SwingAnimations;
import dev.dimasik.client.module.render.TNTEffect;
import dev.dimasik.client.module.render.TNTTimer;
import dev.dimasik.client.module.render.Tracers;
import dev.dimasik.client.module.render.Trails;
import dev.dimasik.client.module.render.TrapIndicator;
import dev.dimasik.client.module.render.ViewModel;
import dev.dimasik.client.module.render.VoidButterflies;
import dev.dimasik.client.module.render.WardenESP;
import dev.dimasik.client.module.render.WorldParticles;
import java.util.ArrayList;
import java.util.Comparator;
import lombok.Generated;
import net.fabricmc.loader.api.FabricLoader;

public class ModuleManager extends ArrayList<Module> {
   private final AutoSprint autoSprint = new AutoSprint();
   private final ClickGui clickGui = new ClickGui();
   private final AirStuck airStuck = new AirStuck();
   private final PearlBoost pearlBoost = new PearlBoost();
   private final Aura aura = new Aura();
   private final Backtrack backtrack = new Backtrack();
   private final HitBox hitBox = new HitBox();
   private final Aimbot aimbot = new Aimbot();
   private final AimAssist aimAssist = new AimAssist();
   private final TargetPearl targetPearl = new TargetPearl();
   private final PacketDebug packetDebug = new PacketDebug();
   private final ScoreboardHP scoreboardHP = new ScoreboardHP();
   private final NameProtect nameProtect = new NameProtect();
   private final Saturation saturation = new Saturation();
   private final FullBright fullBright = new FullBright();
   private final Beautiful beautiful = new Beautiful();
   private final MotionBlur motionBlur = new MotionBlur();
   private final JumpCircle jumpCircle = new JumpCircle();
   private final CubeField cubeField = new CubeField();
   private final WorldParticles worldParticles = new WorldParticles();
   private final VoidButterflies voidButterflies = new VoidButterflies();
   private final Cubes cubes = new Cubes();
   private final Particles particles = new Particles();
   private final ImpactNova impactNova = new ImpactNova();
   private final FreeCam freeCam = new FreeCam();
   private final Criticals criticals = new Criticals();
   private final TriggerBot triggerBot = new TriggerBot();
   private final AutoShift autoShift = new AutoShift();
   private final AutoWebTrap autoWebTrap = new AutoWebTrap();
   private final AntiBot antiBot = new AntiBot();
   private final NoWeb noWeb = new NoWeb();
   private final NoWebController noWebController = new NoWebController();
   private final NoSlow noSlow = new NoSlow();
   private final ElytraBooster elytraBooster = new ElytraBooster();
   private final ElytraFly elytraFly = new ElytraFly();
   private final ElytraMotion elytraMotion = new ElytraMotion();
   private final Ambience ambience = new Ambience();
   private final ESP eSP = new ESP();
   private final BlockESP blockESP = new BlockESP();
   private final BlockOverlay blockOverlay = new BlockOverlay();
   private final CustomCrystal customCrystal = new CustomCrystal();
   private final ItemScroller itemScroller = new ItemScroller();
   private final Hands hands = new Hands();
   private final Hud hud = new Hud();
   private final Spider spider = new Spider();
   private final Jesus jesus = new Jesus();
   private final WaterSpeed waterSpeed = new WaterSpeed();
   private final Removals removals = new Removals();
   private final NoFriendDamage noFriendDamage = new NoFriendDamage();
   private final NoEntityTrace noEntityTrace = new NoEntityTrace();
   private final TapeMouse tapeMouse = new TapeMouse();
   private final AutoAccept autoAccept = new AutoAccept();
   private final AutoDuel autoDuel = new AutoDuel();
   private final AutoContract autoContract = new AutoContract();
   private final FakeLag fakeLag = new FakeLag();
   private final AutoFish autoFish = new AutoFish();
   private final ResourcePackSpoofer resourcePackSpoofer = new ResourcePackSpoofer();
   private final RWFixer rWFixer = new RWFixer();
   private final OpenWalls openWalls = new OpenWalls();
   private final NoPush noPush = new NoPush();
   private final NoDelay noDelay = new NoDelay();
   private final NoClip noClip = new NoClip();
   private final BlockFly blockFly = new BlockFly();
   private final DragonFly dragonFly = new DragonFly();
   private final WindHop windHop = new WindHop();
   private final FastBreak fastBreak = new FastBreak();
   private final SwingAnimations swingAnimations = new SwingAnimations();
   private final ViewModel viewModel = new ViewModel();
   private final GuiMove guiMove = new GuiMove();
   private final AutoSwap autoSwap = new AutoSwap();
   private final ArrowSwap arrowSwap = new ArrowSwap();
   private final FogAtmosphere fogAtmosphere = new FogAtmosphere();
   private final ShaderMist shaderMist = new ShaderMist();
   private final PvPHelper pvPHelper = new PvPHelper();
   private final Arrows arrows = new Arrows();
   private final Party party = new Party();
   private final PlayerAlert playerAlert = new PlayerAlert();
   private final Speed speed = new Speed();
   private final LongJump longJump = new LongJump();
   private final Fly fly = new Fly();
   private final Strafe strafe = new Strafe();
   private final TargetStrafe targetStrafe = new TargetStrafe();
   private final AirJump airJump = new AirJump();
   private final DiscordPresenceModule module = new DiscordPresenceModule();
   private final IRC iRC = new IRC();
   private final AnyDesk anyDesk = new AnyDesk();
   private final HolyWorldHelper holyWorldHelper = new HolyWorldHelper();
   private final RwHelper rwHelper = new RwHelper();
   private final FreeLook freeLook = new FreeLook();
   private final FuntimeHelper funtimeHelper = new FuntimeHelper();
   private final ClickPearl clickPearl = new ClickPearl();
   private final PotionSwap potionSwap = new PotionSwap();
   private final FakePlayer fakePlayer = new FakePlayer();
   private final AspectRatio aspectRatio = new AspectRatio();
   private final Trails trails = new Trails();
   private final NoInteract noInteract = new NoInteract();
   private final ElytraTarget elytraTarget = new ElytraTarget();
   private final AutoTotem autoTotem = new AutoTotem();
   private final AutoPotion autoPotion = new AutoPotion();
   private final AutoThrow autoThrow = new AutoThrow();
   private final ElytraSwap elytraSwap = new ElytraSwap();
   private final HeadSwap headSwap = new HeadSwap();
   private final AutoExplosion autoExplosion = new AutoExplosion();
   private final GrimGlide grimGlide = new GrimGlide();
   private final LeaveTracker leaveTracker = new LeaveTracker();
   private final UseTracker useTracker = new UseTracker();
   private final AutoLeave autoLeave = new AutoLeave();
   private final PvpSafe pvpSafe = new PvpSafe();
   private final AhHelper ahHelper = new AhHelper();
   private final AutoEvent event = new AutoEvent();
   private final AimingItems aimingItems = new AimingItems();
   private final AutoJoiner autoJoiner = new AutoJoiner();
   private final FireworkESP fireworkESP = new FireworkESP();
   private final ChestStealer chestStealer = new ChestStealer();
   private final AppleFarmer appleFarmer = new AppleFarmer();
   private final AutoWarden autoWarden = new AutoWarden();
   private final WardenESP wardenESP = new WardenESP();
   private final AiAimbot aiAimbot = new AiAimbot();
   private final AiTester aiTester = new AiTester();
   private final Blocker blocker = new Blocker();
   private final Picture picture = new Picture();
   private final AutoBuy autoBuy = new AutoBuy();
   private final AutoInventory autoInventory = new AutoInventory();
   private final InventorySort inventorySort = new InventorySort();
   private final Velocity velocity = new Velocity();
   private final AutoRespawn autoRespawn = new AutoRespawn();
   private final FastBow fastBow = new FastBow();
   private final RgExploit rgExploit = new RgExploit();
   private final AutoMessage autoMessage = new AutoMessage();
   private final CrystalAura crystalAura = new CrystalAura();
   private final AutoAnchor autoAnchor = new AutoAnchor();
   private final CrystalOptimizer crystalOptimizer = new CrystalOptimizer();
   private final EcExploit ecExploit = new EcExploit();
   private final ClickFriend clickFriend = new ClickFriend();
   private final AutoTool autoTool = new AutoTool();
   private final HitWave hitWave = new HitWave();
   private final AntiThors antiThors = new AntiThors();
   private final KeyFinder keyFinder = new KeyFinder();
   private final TPLoot tPLoot = new TPLoot();
   private final Optimization optimization = new Optimization();
   private final Timer timer = new Timer();
   private final MusicPlayer musicPlayer = new MusicPlayer();
   private final GhostHit ghostHit = new GhostHit();
   private final HitEffect hitEffect = new HitEffect();
   private final HitMarkers hitMarkers = new HitMarkers();
   private final AntiAim antiAim = new AntiAim();
   private final Prediction prediction = new Prediction();
   private final CatPet catPet = new CatPet();
   private final ChinaHat chinaHat = new ChinaHat();
   private final Invoker invoker = new Invoker();
   private final LineGlyphs lineGlyphs = new LineGlyphs();
   private final HoleESP holeESP = new HoleESP();
   private final ItemPhysics itemPhysics = new ItemPhysics();
   private final ClientSounds clientSounds = new ClientSounds();
   private final CreamyKeys creamyKeys = new CreamyKeys();
   private final LootTracker lootTracker = new LootTracker();
   private final FireFly fireFly = new FireFly();
   private final KillEffects killEffects = new KillEffects();
   private final KillSpray killSpray = new KillSpray();
   private final KillCards killCards = new KillCards();
   private final DeathManager manager = new DeathManager();
   private final TNTTimer tNTTimer = new TNTTimer();
   private final TNTEffect tNTEffect = new TNTEffect();
   private final TrapIndicator trapIndicator = new TrapIndicator();
   private final AutoBrewerBuilder autoBrewerBuilder = new AutoBrewerBuilder();
   private final Tracers tracers = new Tracers();
   private final SkeletonESP skeletonESP = new SkeletonESP();
   private final SeeInvisible seeInvisible = new SeeInvisible();
   private final ShulkerView shulkerView = new ShulkerView();
   private final Crosshair crosshair = new Crosshair();
   private final Cursor cursor = new Cursor();
   private final AntiServerSwap antiServerSwap = new AntiServerSwap();
   private final ArmorDurability armorDurability = new ArmorDurability();
   private final KillMessage killMessage = new KillMessage();
   private final HpHelper hpHelper = new HpHelper();
   private final KitHelper kitHelper = new KitHelper();
   private final GroundLoot groundLoot = new GroundLoot();
   private final PlayerEmotes playerEmotes = new PlayerEmotes();
   private final BetterMinecraft betterMinecraft = new BetterMinecraft();
   private final Chams chams = new Chams();
   private final AutoPotionSwap autoPotionSwap = new AutoPotionSwap();
   private final NoFall noFall = new NoFall();
   private final TpBack tpBack = new TpBack();
   private final EntityEspModule module2 = new EntityEspModule();

   @Generated
   public AiAimbot getAiAimbot() {
      return this.aiAimbot;
   }

   @Generated
   public FastBow getFastBow() {
      return this.fastBow;
   }

   public ModuleManager() {
      this.add(this.aura);
      this.add(this.backtrack);
      this.add(this.hitBox);
      this.add(this.musicPlayer);
      this.add(this.ghostHit);
      this.add(this.hitEffect);
      this.add(this.hitMarkers);
      this.add(this.antiAim);
      this.add(this.optimization);
      this.add(this.keyFinder);
      this.add(this.tPLoot);
      this.add(this.ecExploit);
      this.add(this.hitWave);
      this.add(this.aimbot);
      this.add(this.aimAssist);
      this.add(this.targetPearl);
      this.add(this.fastBreak);
      this.add(this.autoRespawn);
      this.add(this.grimGlide);
      this.add(this.windHop);
      this.add(this.eSP);
      this.add(this.blockESP);
      this.add(this.blockOverlay);
      this.add(this.customCrystal);
      this.add(this.fastBow);
      this.add(this.noDelay);
      this.add(this.autoPotionSwap);
      this.add(this.noClip);
      this.add(this.blockFly);
      this.add(this.antiServerSwap);
      this.add(this.aimingItems);
      this.add(this.tapeMouse);
      this.add(this.event);
      this.add(this.fireworkESP);
      this.add(this.guiMove);
      this.add(this.autoJoiner);
      this.add(this.fakeLag);
      this.add(this.chestStealer);
      this.add(this.appleFarmer);
      this.add(this.autoWarden);
      this.add(this.blocker);
      this.add(this.wardenESP);
      this.add(this.dragonFly);
      this.add(this.module);
      this.add(this.iRC);
      this.add(this.anyDesk);
      this.iRC.enable();
      if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
         this.add(this.aiAimbot);
         this.add(this.aiTester);
      }

      this.add(this.noPush);
      this.add(this.openWalls);
      this.add(this.autoAccept);
      this.add(this.autoDuel);
      this.add(this.autoContract);
      this.add(this.autoFish);
      this.add(this.picture);
      this.add(this.resourcePackSpoofer);
      this.add(this.rWFixer);
      this.rWFixer.enable();
      this.add(this.autoSprint);
      this.add(this.autoSwap);
      this.add(this.arrowSwap);
      this.add(this.prediction);
      this.add(this.elytraTarget);
      this.add(this.noEntityTrace);
      this.add(this.fakePlayer);
      this.add(this.noFriendDamage);
      this.add(this.leaveTracker);
      this.add(this.useTracker);
      this.add(this.autoLeave);
      this.add(this.pvpSafe);
      this.add(this.ahHelper);
      this.add(this.clickPearl);
      this.add(this.autoInventory);
      this.add(this.inventorySort);
      this.add(this.autoMessage);
      this.add(this.itemScroller);
      this.add(this.clickGui);
      this.add(this.airStuck);
      this.add(this.pvPHelper);
      this.add(this.trails);
      this.add(this.freeLook);
      this.add(this.spider);
      this.add(this.jesus);
      this.add(this.waterSpeed);
      this.add(this.pearlBoost);
      this.add(this.elytraSwap);
      this.add(this.headSwap);
      this.add(this.fogAtmosphere);
      this.add(this.rgExploit);
      this.add(this.arrows);
      this.add(this.party);
      this.add(this.playerAlert);
      this.add(this.noInteract);
      this.add(this.aspectRatio);
      this.add(this.packetDebug);
      this.add(this.scoreboardHP);
      this.add(this.nameProtect);
      this.add(this.potionSwap);
      this.add(this.saturation);
      this.add(this.fullBright);
      this.add(this.beautiful);
      this.add(this.motionBlur);
      this.add(this.jumpCircle);
      this.add(this.cubeField);
      this.add(this.speed);
      this.add(this.longJump);
      this.add(this.fly);
      this.add(this.strafe);
      this.add(this.targetStrafe);
      this.add(this.airJump);
      this.add(this.autoTotem);
      this.add(this.autoPotion);
      this.add(this.autoThrow);
      this.add(this.worldParticles);
      this.add(this.voidButterflies);
      this.add(this.cubes);
      this.add(this.particles);
      this.add(this.impactNova);
      this.add(this.freeCam);
      this.add(this.criticals);
      this.add(this.triggerBot);
      this.add(this.autoShift);
      this.add(this.antiBot);
      this.add(this.autoWebTrap);
      this.add(this.noWeb);
      this.add(this.noWebController);
      this.add(this.noSlow);
      this.add(this.elytraBooster);
      this.add(this.elytraFly);
      this.add(this.elytraMotion);
      this.add(this.ambience);
      this.add(this.hands);
      this.add(this.hud);
      this.add(this.removals);
      this.add(this.swingAnimations);
      this.add(this.viewModel);
      this.add(this.holyWorldHelper);
      this.add(this.rwHelper);
      this.add(this.funtimeHelper);
      this.add(this.autoExplosion);
      this.add(this.velocity);
      this.add(this.crystalAura);
      this.add(this.autoAnchor);
      this.add(this.crystalOptimizer);
      this.add(this.autoTool);
      this.add(this.antiThors);
      this.add(this.timer);
      this.add(this.catPet);
      this.add(this.chinaHat);
      this.add(this.invoker);
      this.add(this.holeESP);
      this.add(this.itemPhysics);
      this.add(this.clientSounds);
      this.add(this.creamyKeys);
      this.add(this.lootTracker);
      this.add(this.fireFly);
      this.add(this.killEffects);
      this.add(this.killSpray);
      this.add(this.killCards);
      this.add(this.manager);
      this.add(this.tNTTimer);
      this.add(this.tNTEffect);
      this.add(this.trapIndicator);
      this.add(this.autoBrewerBuilder);
      this.add(this.tracers);
      this.add(this.skeletonESP);
      this.add(this.seeInvisible);
      this.add(this.shulkerView);
      this.add(this.crosshair);
      this.add(this.cursor);
      this.add(this.armorDurability);
      this.add(this.killMessage);
      this.add(this.hpHelper);
      this.add(this.kitHelper);
      this.add(this.groundLoot);
      this.add(this.playerEmotes);
      this.add(this.betterMinecraft);
      this.add(this.chams);
      this.add(this.noFall);
      this.add(this.module2);
      this.sortModules();
   }

   @Generated
   public BlockESP getBlockESP() {
      return this.blockESP;
   }

   @Generated
   public HitMarkers getHitMarkers() {
      return this.hitMarkers;
   }

   @Generated
   public ClickPearl getClickPearl() {
      return this.clickPearl;
   }

   @Generated
   public Removals getRemovals() {
      return this.removals;
   }

   @Generated
   public CrystalOptimizer getCrystalOptimizer() {
      return this.crystalOptimizer;
   }

   @Generated
   public KillSpray getKillSpray() {
      return this.killSpray;
   }

   @Generated
   public PvPHelper getPvPHelper() {
      return this.pvPHelper;
   }

   @Generated
   public AspectRatio getAspectRatio() {
      return this.aspectRatio;
   }

   @Generated
   public IRC getIRC() {
      return this.iRC;
   }

   @Generated
   public NoFall getNoFall() {
      return this.noFall;
   }

   @Generated
   public ElytraBooster getElytraBooster() {
      return this.elytraBooster;
   }

   @Generated
   public ItemPhysics getItemPhysics() {
      return this.itemPhysics;
   }

   @Generated
   public FastBreak getFastBreak() {
      return this.fastBreak;
   }

   @Generated
   public AutoThrow getAutoThrow() {
      return this.autoThrow;
   }

   @Generated
   public HitEffect getHitEffect() {
      return this.hitEffect;
   }

   @Generated
   public CatPet getCatPet() {
      return this.catPet;
   }

   @Generated
   public TNTEffect getTNTEffect() {
      return this.tNTEffect;
   }

   @Generated
   public Cursor getCursor() {
      return this.cursor;
   }

   @Generated
   public ItemScroller getItemScroller() {
      return this.itemScroller;
   }

   @Generated
   public BlockOverlay getBlockOverlay() {
      return this.blockOverlay;
   }

   @Generated
   public RgExploit getRgExploit() {
      return this.rgExploit;
   }

   @Generated
   public AutoSwap getAutoSwap() {
      return this.autoSwap;
   }

   @Generated
   public FireworkESP getFireworkESP() {
      return this.fireworkESP;
   }

   @Generated
   public Timer getTimer() {
      return this.timer;
   }

   @Generated
   public ESP getESP() {
      return this.eSP;
   }

   @Generated
   public Hud getHud() {
      return this.hud;
   }

   @Generated
   public KillEffects getKillEffects() {
      return this.killEffects;
   }

   @Generated
   public ElytraSwap getElytraSwap() {
      return this.elytraSwap;
   }

   @Generated
   public EntityEspModule getModule2() {
      return this.module2;
   }

   @Generated
   public AntiThors getAntiThors() {
      return this.antiThors;
   }

   @Generated
   public AntiServerSwap getAntiServerSwap() {
      return this.antiServerSwap;
   }

   @Generated
   public FullBright getFullBright() {
      return this.fullBright;
   }

   @Generated
   public DiscordPresenceModule getModule() {
      return this.module;
   }

   @Generated
   public ClientSounds getClientSounds() {
      return this.clientSounds;
   }

   @Generated
   public ClickGui getClickGui() {
      return this.clickGui;
   }

   @Generated
   public ShulkerView getShulkerView() {
      return this.shulkerView;
   }

   @Generated
   public CrystalAura getCrystalAura() {
      return this.crystalAura;
   }

   @Generated
   public NoFriendDamage getNoFriendDamage() {
      return this.noFriendDamage;
   }

   @Generated
   public LongJump getLongJump() {
      return this.longJump;
   }

   @Generated
   public AutoFish getAutoFish() {
      return this.autoFish;
   }

   @Generated
   public AutoPotionSwap getAutoPotionSwap() {
      return this.autoPotionSwap;
   }

   @Generated
   public AimAssist getAimAssist() {
      return this.aimAssist;
   }

   @Generated
   public ShaderMist getShaderMist() {
      return this.shaderMist;
   }

   @Generated
   public AutoJoiner getAutoJoiner() {
      return this.autoJoiner;
   }

   @Generated
   public AppleFarmer getAppleFarmer() {
      return this.appleFarmer;
   }

   @Generated
   public Crosshair getCrosshair() {
      return this.crosshair;
   }

   @Generated
   public Saturation getSaturation() {
      return this.saturation;
   }

   @Generated
   public GuiMove getGuiMove() {
      return this.guiMove;
   }

   @Generated
   public AnyDesk getAnyDesk() {
      return this.anyDesk;
   }

   @Generated
   public AutoExplosion getAutoExplosion() {
      return this.autoExplosion;
   }

   @Generated
   public TPLoot getTPLoot() {
      return this.tPLoot;
   }

   @Generated
   public PlayerAlert getPlayerAlert() {
      return this.playerAlert;
   }

   @Generated
   public FreeCam getFreeCam() {
      return this.freeCam;
   }

   @Generated
   public EcExploit getEcExploit() {
      return this.ecExploit;
   }

   @Generated
   public DeathManager getManager() {
      return this.manager;
   }

   @Generated
   public KillMessage getKillMessage() {
      return this.killMessage;
   }

   @Generated
   public FogAtmosphere getFogAtmosphere() {
      return this.fogAtmosphere;
   }

   @Generated
   public AutoInventory getAutoInventory() {
      return this.autoInventory;
   }

   @Generated
   public HeadSwap getHeadSwap() {
      return this.headSwap;
   }

   @Generated
   public ClickFriend getClickFriend() {
      return this.clickFriend;
   }

   @Generated
   public Blocker getBlocker() {
      return this.blocker;
   }

   @Generated
   public ElytraFly getElytraFly() {
      return this.elytraFly;
   }

   @Generated
   public AutoEvent getEvent() {
      return this.event;
   }

   @Generated
   public PlayerEmotes getPlayerEmotes() {
      return this.playerEmotes;
   }

   @Generated
   public AiTester getAiTester() {
      return this.aiTester;
   }

   @Generated
   public Optimization getOptimization() {
      return this.optimization;
   }

   @Generated
   public Arrows getArrows() {
      return this.arrows;
   }

   @Generated
   public Velocity getVelocity() {
      return this.velocity;
   }

   @Generated
   public GroundLoot getGroundLoot() {
      return this.groundLoot;
   }

   @Generated
   public ArmorDurability getArmorDurability() {
      return this.armorDurability;
   }

   @Generated
   public BetterMinecraft getBetterMinecraft() {
      return this.betterMinecraft;
   }

   @Generated
   public FuntimeHelper getFuntimeHelper() {
      return this.funtimeHelper;
   }

   @Generated
   public DragonFly getDragonFly() {
      return this.dragonFly;
   }

   @Generated
   public TapeMouse getTapeMouse() {
      return this.tapeMouse;
   }

   @Generated
   public AutoTotem getAutoTotem() {
      return this.autoTotem;
   }

   @Generated
   public AutoTool getAutoTool() {
      return this.autoTool;
   }

   @Generated
   public NameProtect getNameProtect() {
      return this.nameProtect;
   }

   @Generated
   public Beautiful getBeautiful() {
      return this.beautiful;
   }

   @Generated
   public JumpCircle getJumpCircle() {
      return this.jumpCircle;
   }

   @Generated
   public ScoreboardHP getScoreboardHP() {
      return this.scoreboardHP;
   }

   @Generated
   public TpBack getTpBack() {
      return this.tpBack;
   }

   @Generated
   public Chams getChams() {
      return this.chams;
   }

   @Generated
   public PearlBoost getPearlBoost() {
      return this.pearlBoost;
   }

   @Generated
   public NoClip getNoClip() {
      return this.noClip;
   }

   @Generated
   public ChinaHat getChinaHat() {
      return this.chinaHat;
   }

   @Generated
   public Prediction getPrediction() {
      return this.prediction;
   }

   @Generated
   public Picture getPicture() {
      return this.picture;
   }

   @Generated
   public TrapIndicator getTrapIndicator() {
      return this.trapIndicator;
   }

   @Generated
   public KillCards getKillCards() {
      return this.killCards;
   }

   @Generated
   public AutoLeave getAutoLeave() {
      return this.autoLeave;
   }

   @Generated
   public Trails getTrails() {
      return this.trails;
   }

   @Generated
   public FakePlayer getFakePlayer() {
      return this.fakePlayer;
   }

   @Generated
   public ImpactNova getImpactNova() {
      return this.impactNova;
   }

   @Generated
   public NoEntityTrace getNoEntityTrace() {
      return this.noEntityTrace;
   }

   @Generated
   public AutoDuel getAutoDuel() {
      return this.autoDuel;
   }

   @Generated
   public AutoBuy getAutoBuy() {
      return this.autoBuy;
   }

   @Generated
   public Particles getParticles() {
      return this.particles;
   }

   @Generated
   public ElytraMotion getElytraMotion() {
      return this.elytraMotion;
   }

   @Generated
   public ResourcePackSpoofer getResourcePackSpoofer() {
      return this.resourcePackSpoofer;
   }

   @Generated
   public AntiAim getAntiAim() {
      return this.antiAim;
   }

   @Generated
   public TargetPearl getTargetPearl() {
      return this.targetPearl;
   }

   @Generated
   public TargetStrafe getTargetStrafe() {
      return this.targetStrafe;
   }

   @Generated
   public AutoWebTrap getAutoWebTrap() {
      return this.autoWebTrap;
   }

   @Generated
   public Ambience getAmbience() {
      return this.ambience;
   }

   @Generated
   public NoSlow getNoSlow() {
      return this.noSlow;
   }

   @Generated
   public Fly getFly() {
      return this.fly;
   }

   @Generated
   public InventorySort getInventorySort() {
      return this.inventorySort;
   }

   @Generated
   public CubeField getCubeField() {
      return this.cubeField;
   }

   @Generated
   public NoWeb getNoWeb() {
      return this.noWeb;
   }

   @Generated
   public HpHelper getHpHelper() {
      return this.hpHelper;
   }

   @Generated
   public HolyWorldHelper getHolyWorldHelper() {
      return this.holyWorldHelper;
   }

   @Generated
   public HitWave getHitWave() {
      return this.hitWave;
   }

   @Generated
   public Invoker getInvoker() {
      return this.invoker;
   }

   @Generated
   public CustomCrystal getCustomCrystal() {
      return this.customCrystal;
   }

   @Generated
   public OpenWalls getOpenWalls() {
      return this.openWalls;
   }

   @Generated
   public NoDelay getNoDelay() {
      return this.noDelay;
   }

   @Generated
   public LootTracker getLootTracker() {
      return this.lootTracker;
   }

   @Generated
   public WaterSpeed getWaterSpeed() {
      return this.waterSpeed;
   }

   @Generated
   public MotionBlur getMotionBlur() {
      return this.motionBlur;
   }

   @Generated
   public Aimbot getAimbot() {
      return this.aimbot;
   }

   @Generated
   public AirJump getAirJump() {
      return this.airJump;
   }

   @Generated
   public Speed getSpeed() {
      return this.speed;
   }

   @Generated
   public Cubes getCubes() {
      return this.cubes;
   }

   @Generated
   public FakeLag getFakeLag() {
      return this.fakeLag;
   }

   @Generated
   public KeyFinder getKeyFinder() {
      return this.keyFinder;
   }

   @Generated
   public ChestStealer getChestStealer() {
      return this.chestStealer;
   }

   @Generated
   public CreamyKeys getCreamyKeys() {
      return this.creamyKeys;
   }

   @Generated
   public WorldParticles getWorldParticles() {
      return this.worldParticles;
   }

   @Generated
   public TriggerBot getTriggerBot() {
      return this.triggerBot;
   }

   @Generated
   public AutoContract getAutoContract() {
      return this.autoContract;
   }

   @Generated
   public TNTTimer getTNTTimer() {
      return this.tNTTimer;
   }

   @Generated
   public Backtrack getBacktrack() {
      return this.backtrack;
   }

   @Generated
   public SkeletonESP getSkeletonESP() {
      return this.skeletonESP;
   }

   @Generated
   public SeeInvisible getSeeInvisible() {
      return this.seeInvisible;
   }

   @Generated
   public NoPush getNoPush() {
      return this.noPush;
   }

   @Generated
   public RwHelper getRwHelper() {
      return this.rwHelper;
   }

   @Generated
   public WindHop getWindHop() {
      return this.windHop;
   }

   @Generated
   public PacketDebug getPacketDebug() {
      return this.packetDebug;
   }

   @Generated
   public ViewModel getViewModel() {
      return this.viewModel;
   }

   @Generated
   public WardenESP getWardenESP() {
      return this.wardenESP;
   }

   @Generated
   public Criticals getCriticals() {
      return this.criticals;
   }

   @Generated
   public KitHelper getKitHelper() {
      return this.kitHelper;
   }

   @Generated
   public AutoRespawn getAutoRespawn() {
      return this.autoRespawn;
   }

   @Generated
   public GhostHit getGhostHit() {
      return this.ghostHit;
   }

   @Generated
   public Strafe getStrafe() {
      return this.strafe;
   }

   @Generated
   public AutoAccept getAutoAccept() {
      return this.autoAccept;
   }

   @Generated
   public AutoSprint getAutoSprint() {
      return this.autoSprint;
   }

   @Generated
   public BlockFly getBlockFly() {
      return this.blockFly;
   }

   @Generated
   public Jesus getJesus() {
      return this.jesus;
   }

   @Generated
   public LineGlyphs getLineGlyphs() {
      return this.lineGlyphs;
   }

   @Generated
   public AutoBrewerBuilder getAutoBrewerBuilder() {
      return this.autoBrewerBuilder;
   }

   @Generated
   public AhHelper getAhHelper() {
      return this.ahHelper;
   }

   @Generated
   public FireFly getFireFly() {
      return this.fireFly;
   }

   @Generated
   public HitBox getHitBox() {
      return this.hitBox;
   }

   @Generated
   public AutoShift getAutoShift() {
      return this.autoShift;
   }

   @Generated
   public SwingAnimations getSwingAnimations() {
      return this.swingAnimations;
   }

   @Generated
   public Tracers getTracers() {
      return this.tracers;
   }

   @Generated
   public AutoWarden getAutoWarden() {
      return this.autoWarden;
   }

   @Generated
   public AutoPotion getAutoPotion() {
      return this.autoPotion;
   }

   @Generated
   public UseTracker getUseTracker() {
      return this.useTracker;
   }

   @Generated
   public PvpSafe getPvpSafe() {
      return this.pvpSafe;
   }

   @Generated
   public ArrowSwap getArrowSwap() {
      return this.arrowSwap;
   }

   @Generated
   public AimingItems getAimingItems() {
      return this.aimingItems;
   }

   @Generated
   public LeaveTracker getLeaveTracker() {
      return this.leaveTracker;
   }

   @Generated
   public GrimGlide getGrimGlide() {
      return this.grimGlide;
   }

   @Generated
   public Party getParty() {
      return this.party;
   }

   @Generated
   public ElytraTarget getElytraTarget() {
      return this.elytraTarget;
   }

   @Generated
   public AutoMessage getAutoMessage() {
      return this.autoMessage;
   }

   @Generated
   public Aura getAura() {
      return this.aura;
   }

   @Generated
   public Hands getHands() {
      return this.hands;
   }

   private void sortModules() {
      this.sort(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER));
   }

   @Generated
   public VoidButterflies getVoidButterflies() {
      return this.voidButterflies;
   }

   @Generated
   public FreeLook getFreeLook() {
      return this.freeLook;
   }

   @Generated
   public AntiBot getAntiBot() {
      return this.antiBot;
   }

   @Generated
   public MusicPlayer getMusicPlayer() {
      return this.musicPlayer;
   }

   @Generated
   public HoleESP getHoleESP() {
      return this.holeESP;
   }

   @Generated
   public RWFixer getRWFixer() {
      return this.rWFixer;
   }

   @Generated
   public AutoAnchor getAutoAnchor() {
      return this.autoAnchor;
   }

   @Generated
   public NoInteract getNoInteract() {
      return this.noInteract;
   }

   @Generated
   public PotionSwap getPotionSwap() {
      return this.potionSwap;
   }

   @Generated
   public NoWebController getNoWebController() {
      return this.noWebController;
   }

   @Generated
   public Spider getSpider() {
      return this.spider;
   }

   @Generated
   public AirStuck getAirStuck() {
      return this.airStuck;
   }
}
