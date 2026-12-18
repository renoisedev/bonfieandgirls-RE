package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.class_11;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1316;
import net.minecraft.class_1320;
import net.minecraft.class_1321;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1329;
import net.minecraft.class_1330;
import net.minecraft.class_1333;
import net.minecraft.class_1347;
import net.minecraft.class_1399;
import net.minecraft.class_1403;
import net.minecraft.class_1406;
import net.minecraft.class_1408;
import net.minecraft.class_1429;
import net.minecraft.class_1480;
import net.minecraft.class_1542;
import net.minecraft.class_1548;
import net.minecraft.class_1569;
import net.minecraft.class_1588;
import net.minecraft.class_1593;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1923;
import net.minecraft.class_1924;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2244;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2354;
import net.minecraft.class_238;
import net.minecraft.class_2390;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2482;
import net.minecraft.class_2487;
import net.minecraft.class_2510;
import net.minecraft.class_2544;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3230;
import net.minecraft.class_3321;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3955;
import net.minecraft.class_3956;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_4135;
import net.minecraft.class_4255;
import net.minecraft.class_5134;
import net.minecraft.class_5251;
import net.minecraft.class_5321;
import net.minecraft.class_5354;
import net.minecraft.class_5762;
import net.minecraft.class_7924;
import net.minecraft.class_8103;
import net.minecraft.class_8111;
import net.minecraft.class_1297.class_4738;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_5132.class_5133;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.BonfieWanderRange;
import ru.bonfiemod.entity.SpecialGift;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.face.FaceTemperament;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.entity.software.GirlSoftware;
import ru.bonfiemod.home.RoomStatus;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;
import ru.bonfiemod.novel.NovelPose;
import ru.bonfiemod.profile.PlayerAction;
import ru.bonfiemod.scene.ContactGesture;
import ru.bonfiemod.sound.BonfieSong;
import ru.bonfiemod.world.BodyFactoryRuntime;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.animation.AnimationProcessor.QueuedAnimation;
import software.bernie.geckolib.core.animation.RawAnimation.Stage;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class GirlEntity extends class_1321 implements GeoEntity, class_1316 {
   public static final byte WORK_DUST_HIGH = 21;
   private final AC work;
   private static final int IDLE_VOICE_MIN = 1200;
   private static final class_2940<Byte> FACE_STATE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final int ACTION_DEFAULT_HOLD_TICKS = 30;
   private double contactReach;
   private int repairReadyAge;
   private static final class_2940<Byte> MODE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Integer> LAP_STROKE = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final class_2940<Byte> PATTY_GAME = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final int PET_COOLDOWN_TICKS = 60;
   public static final byte WORK_WATER = 12;
   private static final String[] FLAMETHROWER_MODULE_LINES = new String[]{"bonfie.module.flamethrower.bonfie.1"};
   private static final class_3230<class_1923> WORKER_LOADER = class_3230.method_20628("bonfie_worker", Comparator.comparingLong(class_1923::method_8324), 100);
   private static final float SIT_YAW_NONE = Float.NaN;
   private int thoughtFaceTicks;
   private static final int BUNNY_PAWS_GAP = 3600;
   private static final class_2940<Byte> FOLLOW_POLICY = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final int SLOW_APPROACH_TIMEOUT = 240;
   private int buffReadyAge;
   private int preludeSeen;
   private static final int BONFIE_SCENE_END_EXTRA_TICKS = 80;
   private static final String[] PUNCH_ANIMS = new String[]{"hit_left", "hit_right", "uppercut"};
   private int awakeningTicks;
   public static final int MAX_STORED_XP = 5000;
   private static final class_2940<Boolean> FROZEN = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private boolean crawlSeen;
   private static final RawAnimation ANIM_PUNCH_ATTACK = RawAnimation.begin().thenPlay("animation.bonfie.hit_right");
   private static final class_2940<Byte> STYLE_VARIANT = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int choreReleaseAge;
   public static final byte CHORE_NONE = 0;
   private int idleVoiceTimer;
   private int nightWatchCount;
   public static final int SCENE_LOOP_STEP_SECONDS = 15;
   public static final byte FISH_REEL = 5;
   private int contactPhase;
   private static final class_2940<Byte> WORK_ANIM = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private boolean hasGreeted;
   public static final byte WORK_MINE = 2;
   private class_243 novelTarget;
   private int fexaLieRequestUntil;
   public static final byte HELD_FLOWER = 4;
   public static final double CRAWL_SLOW_AMOUNT = -0.645;
   private final ArrayDeque<String> gestureBag;
   private final xs weapons;
   private double lastPathX;
   public static final int CONTACT_NONE = 0;
   private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
   private static final float TALK_TICKS_PER_CHAR = 1.5F;
   private int waterReadyAge;
   private int locoPendingTicks;
   private static final class_2940<Byte> OUTFIT_COLOR = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final int DYNAMIC_SMILE_FALL_TICKS = 20;
   private int lastGiftLine_NETHERITE;
   private static final String[] COLD_LINES = new String[]{"bonfie.entity.83", "bonfie.entity.84", "bonfie.entity.85", "bonfie.entity.86", "bonfie.entity.87"};
   private static final double IDLE_VOICE_RANGE_SQ = 256.0;
   private static final byte COMPLEX_TOUCH_LIE = 5;
   private int lapGlanceUntil;
   private GK prelude;
   public static final byte COOK_PLACE_1 = 3;
   private double lyingBedY;
   public static final int FORCE_SHIELD_REARM_CHARGES = 10;
   private int detectRadiusIdx;
   private static final class_1322 DUCK_SLOW = new class_1322(GirlEntity.DUCK_SLOW_ID, "bonfie_duck_slow", -0.645, class_1323.field_6331);
   private boolean moodDecayFrozen;
   private static final double MELON_AURA_RADIUS = 15.0;
   private int blushFaceTicks;
   public static final byte FISH_LANDED = 6;
   private int airKissHeartAt;
   @Nullable
   private class_2338 sleepWalkTarget;
   private static final String[] MARKER_ARRIVED_LINES = new String[]{"bonfie.entity.7", "bonfie.entity.8", "bonfie.entity.9"};
   private static final class_2940<Optional<class_2338>> MARKER_POS = class_2945.method_12791(GirlEntity.class, class_2943.field_13315);
   private int pupilLineTarget;
   private static final int ACTION_CLIENT_TAIL = actionBlendTicks(false) + 2 + 6;
   private byte liftWork;
   private static final class_2940<Boolean> LOOT_PICKUP = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private int bellyStageStartAge;
   private static final class_2940<Boolean> RIDE_RUN = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final String[] EAR_LINES = new String[]{"bonfie.entity.71", "bonfie.entity.72", "bonfie.entity.73", "bonfie.entity.74", "bonfie.entity.75"};
   private boolean contactSlowApproach;
   private static final int DYNAMIC_SMILE_HOLD_TICKS = 60;
   private int stormEarTimer;
   private static final class_2940<Optional<class_2338>> FISH_BOBBER = class_2945.method_12791(GirlEntity.class, class_2943.field_13315);
   private static final class_1322 CRAWL_KNEEL = new class_1322(GirlEntity.CRAWL_KNEEL_ID, "bonfie_crawl_kneel", -0.85, class_1323.field_6331);
   @Nullable
   private ContactGesture.Face contactFace;
   private static final class_2940<Boolean> AWAITING_BOOT = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Long> SHOW_TONGUE_UNTIL = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   private static final RawAnimation ANIM_UPPERCUT = RawAnimation.begin().thenPlay("animation.bonfie.uppercut");
   private static final String[] MARKER_REUNION_LINES = new String[]{"bonfie.entity.10", "bonfie.entity.11", "bonfie.entity.12"};
   private static final double FOLLOW_ATTACK_RANGE_SQ = 196.0;
   private BonfieSong currentSong;
   public static final byte COOK_NONE = 0;
   private int nextSceneLine;
   public static final byte WORK_DUST_LOW = 19;
   public final tH snack;
   private int carrotChewNext;
   private final vv freeWill;
   private double lastPathZ;
   public static final int SIT_POSE_COUNT = GirlEntity.FLOOR_SIT_POSES.length + GirlEntity.RIG_SIT_POSES.length;
   private byte thighStrength;
   public static final byte WORK_COOK = 7;
   public boolean sleepingWithOwnerTonight;
   private static final class_2940<Byte> SCENE_CLIP = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int nextPunchAnim;
   private static final int EMBARRASSED_GESTURE_ROLL_INTERVAL = 240;
   private String contactRepeatAnim;
   private static final int MELON_AURA_DURATION = 100;
   private static final class_2940<Byte> LEGENDARY_EFFECTS = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Boolean> AA_MODE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private final FB music;
   private final yA goldieAura;
   private boolean clientGestureBeforeWork;
   private int sceneFadeTicks;
   private static final class_2940<Integer> HAND_INTRO = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private UUID novelPartner;
   private long choreBusyUntil;
   private int danceSongTicks;
   private static final String[] TASK_REFUSE_LINES = new String[]{
      "bonfie.entity.38", "bonfie.entity.39", "bonfie.entity.40", "bonfie.entity.41", "bonfie.entity.42"
   };
   private static final class_2940<Byte> CARE_TASK = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int edgeStandTicks;
   private static final float PROTECTION_MAX_REDUCTION = 0.9F;
   private static final String[] RIDE_FIRE_LINES = new String[]{
      "bonfie.ride.fire.bonfie.1", "bonfie.ride.fire.bonfie.2", "bonfie.ride.fire.bonfie.3", "bonfie.ride.fire.bonfie.4"
   };
   private long nextAmbientGestureTick;
   private static final String[] HUG_LINES = new String[]{"bonfie.entity.46", "bonfie.entity.47", "bonfie.entity.48", "bonfie.entity.49", "bonfie.entity.50"};
   public static final int ROOM_LINES = 10;
   private boolean forceShieldRearming;
   private static final String[] LOOT_MODULE_LINES = new String[]{"bonfie.module.loot.bonfie.1"};
   private xt combatPose;
   private static final String[] FLOOR_SIT_POSES = new String[]{
      "animation.bonfie.sit_floor_1",
      "animation.bonfie.sit_floor_2",
      "animation.bonfie.sit_floor_3",
      "animation.bonfie.sit_floor_4",
      "animation.bonfie.sit_floor_5"
   };
   private int contactRepeatAt;
   private int nextIdleSmileTick;
   private int nextLapGlance;
   public static final byte HELD_CARROT = 8;
   private static final int EMBARRASSED_GESTURE_COOLDOWN = 600;
   private static final class_2940<Boolean> ESCORT_SLOW_FALL = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private boolean contactPromptOpen;
   public static final class_2960 CHAT_FONT_ID = GirlEntity.CHAT_FONT;
   private UUID sceneAsker;
   private final ty energy;
   private boolean hasBeacon;
   private static final String[] PAT_ME_LINES = new String[]{
      "bonfie.contact.pat_me.bonfie.1", "bonfie.contact.pat_me.bonfie.2", "bonfie.contact.pat_me.bonfie.3"
   };
   private static final int IDLE_VOICE_EXTRA = 1800;
   private static final class_2940<Boolean> STORM_SCARED = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Byte> LAP_STROKE_SPOT = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private String dayPlanActivity;
   private static final class_2940<Byte> FORCE_SHIELD_CHARGES = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   public static final int WRENCH_PERCENT = 5;
   private static final class_2940<Boolean> MARKER_HOSTILE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private RawAnimation clientGestureRaw;
   private static final String[] REACTOR_LINES = new String[]{
      "bonfie.entity.135", "bonfie.entity.136", "bonfie.entity.137", "bonfie.entity.138", "bonfie.entity.139"
   };
   private int playerDeathsSeen;
   private static final class_2940<Integer> DANCE_START = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   public static final byte WORK_MOP_CRAWL = 18;
   private double lyingBedZ;
   private int sceneNumber;
   private float contactSoundPitch;
   private FaceEmotion testFaceEmotion;
   private static final class_2940<Byte> POPPI_FOLDED_EARS = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> LAP_KIND = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private boolean stormSeated;
   public static final int CHARACTER_INSTRUCTION_MAX_CHARS = 1000;
   private static final int RUBIE_END_TICKS = 173;
   private class_243 pattyAnchor;
   private int duckClearTicks;
   private int crawlTransTicks;
   private static final String[] SLEEP_WALK_LINES = new String[]{
      "bonfie.sleep.walk.bonfie.1",
      "bonfie.sleep.walk.bonfie.2",
      "bonfie.sleep.walk.bonfie.3",
      "bonfie.sleep.walk.bonfie.4",
      "bonfie.sleep.walk.bonfie.5",
      "bonfie.sleep.walk.bonfie.6"
   };
   private int ticksWithOwner;
   private static final int RUBIE_LOOP_TICKS = 1200;
   private int contactFaceAt;
   private int giftFaceTicks;
   private static final int[][] FRENNI_SCENE_TICKS = new int[][]{
      {180, 810, 43, 400, 144},
      {60, 420, 850, 580, 580, 60, 30, 85, 310, 700, 735, 425, 50, 30, 115, 563, 1014, 840, 615, 140},
      {85, 360, 50, 300, 53, 370, 47, 330, 136},
      {87, 765, 20, 390, 120}
   };
   private static final int STARE_BLUSH_TICKS = 100;
   private int nextLapStroke;
   private static final int LOCO_RUN = 2;
   private static final class_2940<Long> ELECTRIC_PULSE_END = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   private static final String[] SLEEP_REFUSE_LINES = new String[]{"bonfie.entity.43", "bonfie.entity.44", "bonfie.entity.45"};
   private static final int AMBIENT_GESTURE_INTERVAL = 400;
   private static final class_2940<Integer> CARRY_TICK = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final class_2940<Byte> HAIR_COLOR = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int nextEmbarrassedGestureRollTick;
   private int oreSmeltReadyAge;
   private long ownerLeftAt;
   private int slyFaceTicks;
   public static final byte WORK_MOP_HARD = 22;
   private final List<tg> contactEvents;
   private static final String[] GIFT_LINES_NETHERITE = new String[]{
      "bonfie.entity.114", "bonfie.entity.115", "bonfie.entity.116", "bonfie.entity.117", "bonfie.entity.118", "bonfie.entity.119"
   };
   public final tI tea;
   private static final class_2940<Integer> HAND_HOLDER = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final class_2940<class_1799> COOK_HELD = class_2945.method_12791(GirlEntity.class, class_2943.field_13322);
   private static final class_2940<Boolean> BIRTHDAY_ACTIVE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   public static final byte COOK_MIX = 5;
   private boolean dynamicSmileQueued;
   private static final int MOOD_REASON_TTL = 12000;
   private static final class_2940<Byte> SOFTWARE_VERSION = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> LAP_MOMENT = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   public static final int DUCK_STAND_CLEAR_TICKS = 8;
   private int lastDamagedTick;
   private float poweredOffYaw;
   private int talkTicksLeft;
   private int sceneStageElapsed;
   private static final double EMPATHY_RANGE = 6.0;
   private static final int[][] CELESTIA_SCENE_TICKS = new int[][]{{300, 920, 235, 360, 400}, {537, 990, 359, 300, 611}, {384, 902, 269, 450, 444}};
   private int requestedSitPose;
   private boolean hasAnvil;
   private int directTouchUntil;
   private int nextCombatLineTick;
   private static final int LOCO_IDLE = 0;
   private UUID lastCommentedTarget;
   private static final Set<String> ROOTED_GESTURES = Set.of(
      "join_greeting",
      "join_greeting2",
      "pickup_item",
      "carrot_snack",
      "berry_snack",
      "salmon_snack",
      "pizza_snack",
      "wine_glass_drink",
      "wine_bottle_drink",
      "ballora_dance_solo"
   );
   private static final int PUPIL_SURPRISE_HOLD = 70;
   private static final int TALK_MIN_TICKS = 25;
   private static final int[][] CHIKU_SCENE_TICKS = new int[][]{{78, 821, 403, 155}};
   private static final UUID DUCK_SLOW_ID = UUID.fromString("7b1e2c40-9d55-4a31-8f6e-3c2a41d0b7e1");
   private int lastPetLine;
   public static final byte WORK_SWEEP_TIGHT = 15;
   private UUID carrotSnackPlayer;
   private final Ad softwareInstall;
   private int nextLapMoment;
   private float lyingBedPitch;
   private static final class_2940<Boolean> FESTIVE_HAT_HIDDEN = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final RawAnimation ANIM_HIT_RIGHT = RawAnimation.begin().thenPlay("animation.bonfie.hit_right");
   private long bunnyPawsAt;
   private static final String[] RIDE_LINES = new String[]{
      "bonfie.ride.talk.bonfie.1",
      "bonfie.ride.talk.bonfie.2",
      "bonfie.ride.talk.bonfie.3",
      "bonfie.ride.talk.bonfie.4",
      "bonfie.ride.talk.bonfie.5",
      "bonfie.ride.talk.bonfie.6",
      "bonfie.ride.talk.bonfie.7",
      "bonfie.ride.talk.bonfie.8",
      "bonfie.ride.talk.bonfie.9",
      "bonfie.ride.talk.bonfie.10",
      "bonfie.ride.talk.bonfie.11",
      "bonfie.ride.talk.bonfie.12",
      "bonfie.ride.talk.bonfie.13",
      "bonfie.ride.talk.bonfie.14"
   };
   private static final byte COMPLEX_RUBIE_INTRO = 2;
   private static final double PUPIL_DANGER_RANGE = 20.0;
   private static final double OWNER_VISIBILITY_RANGE_SQ = 576.0;
   private byte lastSitKind;
   private static final int FACE_POWER_FLOOR = 35;
   private final Dm memory;
   private static final int CARROT_COOLDOWN_TICKS = 600;
   private static final String[] AA_PATROL_LINES = new String[]{
      "bonfie.aa.patrol.bonfie.1",
      "bonfie.aa.patrol.bonfie.2",
      "bonfie.aa.patrol.bonfie.3",
      "bonfie.aa.patrol.bonfie.4",
      "bonfie.aa.patrol.bonfie.5",
      "bonfie.aa.patrol.bonfie.6",
      "bonfie.aa.patrol.bonfie.7",
      "bonfie.aa.patrol.bonfie.8",
      "bonfie.aa.patrol.bonfie.9",
      "bonfie.aa.patrol.bonfie.10",
      "bonfie.aa.patrol.bonfie.11",
      "bonfie.aa.patrol.bonfie.12",
      "bonfie.aa.patrol.bonfie.13",
      "bonfie.aa.patrol.bonfie.14",
      "bonfie.aa.patrol.bonfie.15"
   };
   private static final String[] MISSILE_LINES = new String[]{
      "bonfie.entity.140", "bonfie.entity.141", "bonfie.entity.142", "bonfie.entity.143", "bonfie.entity.144"
   };
   private int pupilDangerTicks;
   public static final int CONTACT_APPROACH = 1;
   private int autoLieTicks;
   private static final float PET_MOOD = 6.0F;
   private static final UUID SOFTWARE_HEALTH_ID = UUID.fromString("47ad0f7c-e90d-4492-87b5-7bf59fd71083");
   public static final byte WORK_FISH = 3;
   public static final byte WORK_DUST_BOX = 23;
   private static final int MELON_AURA_PERIOD = 40;
   private static final class_2940<Integer> TALK = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private MoodReason moodReason;
   private static final int COMPANION_SUPER_TICKS = 4320000;
   private final tz frostWalk;
   private int petFaceTicks;
   private int baseTierSeen;
   private static final String[] FORCE_SHIELD_MODULE_LINES = new String[]{"bonfie.module.force_shield.bonfie.1"};
   private int menuFocusUntil;
   private class_5321<class_1937> chargeWorld;
   private static final UUID UNIVERSAL_MODULE_DAMAGE_ID = UUID.fromString("47ad0f7c-e90d-4492-87b5-7bf59fd71082");
   private static final byte COMPLEX_TOUCH_RISE = 6;
   private static final class_2940<Boolean> LIVSY_WALK = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Boolean> EAR_LOWERED = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Boolean> ALWAYS_LOOK_AT_OWNER = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private long lastActionTick;
   public static final byte WORK_CHOP = 1;
   public static final int TOUCH_SIDE_RISE_TICKS = 36;
   private static final class_2940<Float> LAP_YAW = class_2945.method_12791(GirlEntity.class, class_2943.field_13320);
   public static final byte FISH_NIBBLE = 3;
   private static final int SCENE_END_EXTRA_TICKS = 60;
   private float smoothTurnTarget;
   private static final byte COMPLEX_BELLY_UP = 8;
   private static final byte CHORE_MASK = 7;
   private int squintFaceTicks;
   public static final boolean CRAWL_GAIT = true;
   public static final byte WORK_DIG = 8;
   private int baseBuiltSeen;
   private int locoPending;
   private boolean hasLyingBedPose;
   private static final String[] KISS_LINES = new String[]{"bonfie.entity.61", "bonfie.entity.62", "bonfie.entity.63", "bonfie.entity.64", "bonfie.entity.65"};
   private static final int PET_SATIATION_RECOVERY = 9600;
   private static final String[] FAST_ROCKETS_MODULE_LINES = new String[]{"bonfie.module.fast_rockets.bonfie.1"};
   private int stormTalkTimer;
   public static final byte COOK_PLACE_0 = 2;
   private static final class_2940<Boolean> SLEEPING = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private final Fw relationship;
   private int lastSpeechTick;
   private static final double AIR_KISS_MOUTH_HEIGHT = 0.7;
   private static final String[] RIDE_RAIN_LINES = new String[]{"bonfie.ride.rain.bonfie.1", "bonfie.ride.rain.bonfie.2", "bonfie.ride.rain.bonfie.3"};
   private boolean sceneClosing;
   private static final String[] GIFT_LINES_FLOWER = new String[]{
      "bonfie.entity.96", "bonfie.entity.97", "bonfie.entity.98", "bonfie.entity.99", "bonfie.entity.100", "bonfie.entity.101"
   };
   private static final double STARE_RANGE = 6.0;
   private static final String[] SLEEP_INVITE_LINES = new String[]{
      "bonfie.sleep.invite.bonfie.1",
      "bonfie.sleep.invite.bonfie.2",
      "bonfie.sleep.invite.bonfie.3",
      "bonfie.sleep.invite.bonfie.4",
      "bonfie.sleep.invite.bonfie.5",
      "bonfie.sleep.invite.bonfie.6"
   };
   public static final int LIE_BELLY_UP_TICKS = 56;
   private static final class_2940<Byte> NOVEL_POSE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private boolean waitingInPlace;
   private final AG trip;
   private static final Set<String> NON_AMBIENT_ANIMS = Set.of(
      "femmi_trail_guard",
      "femmi_safety_line",
      "femmi_horn_ram",
      "femmi_hoof_stomp",
      "femmi_quarry_rhythm",
      "femmi_stone_listen",
      "femmi_flock_call",
      "femmi_camp_check",
      "makima_order",
      "makima_bang",
      "makima_verdict",
      "makima_contract",
      "makima_survey",
      "makima_formation",
      "hug",
      "hug_long",
      "hold_hands",
      "scratch_ear_scene",
      "touch_chest_scene",
      "kiss_scene",
      "pet",
      "pet_kneel",
      "pet_kneel_long",
      "spank_scene",
      "kiss",
      "hold_hands_rubie",
      "hug_long_rubie",
      "kiss_scene_rubie",
      "touch_chest_scene_rubie",
      "kiss_scene_poppi",
      "scratch_ear_scene_poppi",
      "kiss_scene_celestia",
      "cel_spank_scene",
      "cel_pet_scene",
      "handshake",
      "belly_rub",
      "rub_belly_scene",
      "scratch_tail_scene",
      "fexa_tail_scene",
      "pat_me_scene",
      "sleep_sit_bed",
      "sleep_sit_turn_l",
      "sleep_sit_turn_r",
      "sleep_lie_down",
      "blow_kiss",
      "wink",
      "air_kiss",
      "warm_hands",
      "ear_twitch_right",
      "ear_twitch_left",
      "wave",
      "wave_return",
      "nod_smile",
      "refuse",
      "laugh",
      "cry",
      "join_greeting",
      "join_greeting2",
      "gift_soft",
      "gift_wow",
      "gift_love",
      "eat",
      "eat_cake",
      "drink",
      "carrot_snack",
      "berry_snack",
      "salmon_snack",
      "pizza_snack",
      "wine_glass_drink",
      "wine_bottle_drink",
      "punch_attack",
      "hit_left",
      "hit_right",
      "uppercut",
      "fexa_stomp",
      "bang",
      "pose",
      "fexa_lie",
      "show_tongue",
      "pickup_item",
      "jump",
      "sit",
      "lie_bed",
      "lean",
      "feed_pet",
      "throw_potion",
      "sort_items",
      "harvest",
      "smelt",
      "cook",
      "lean_side",
      "embarrassed",
      "software"
   );
   private int carrotCooldownUntil;
   private static final String[] SPANK_LINES = new String[]{"bonfie.entity.35", "bonfie.entity.36", "bonfie.entity.37"};
   private int markerParticleTick;
   private float smoothTurnMaxStep;
   private static final String[] CARROT_LINES = new String[]{
      "bonfie.entity.121", "bonfie.entity.122", "bonfie.entity.123", "bonfie.entity.124", "bonfie.entity.125", "bonfie.entity.126"
   };
   private boolean jukeboxDancing;
   public static final byte FISH_FLY = 1;
   public static final int SCENE_LOOP_STEPS_MAX = 40;
   private static final class_2940<Integer> PATTY_START = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final Set<String> WORK_PASS_ANIMS = Set.of(
      "hug",
      "hug_long",
      "hold_hands",
      "scratch_ear_scene",
      "touch_chest_scene",
      "kiss_scene",
      "pet",
      "pet_kneel",
      "pet_kneel_long",
      "spank_scene",
      "kiss",
      "hold_hands_rubie",
      "hug_long_rubie",
      "kiss_scene_rubie",
      "touch_chest_scene_rubie",
      "kiss_scene_poppi",
      "scratch_ear_scene_poppi",
      "kiss_scene_celestia",
      "cel_spank_scene",
      "cel_pet_scene",
      "handshake",
      "belly_rub",
      "rub_belly_scene",
      "scratch_tail_scene",
      "fexa_tail_scene",
      "pat_me_scene",
      "sleep_sit_bed",
      "sleep_sit_turn_l",
      "sleep_sit_turn_r",
      "sleep_lie_down",
      "gift_soft",
      "gift_wow",
      "gift_love",
      "eat",
      "eat_cake",
      "drink",
      "carrot_snack",
      "berry_snack",
      "salmon_snack",
      "pizza_snack",
      "wine_glass_drink",
      "wine_bottle_drink",
      "punch_attack",
      "hit_left",
      "hit_right",
      "uppercut",
      "fexa_stomp",
      "throw_potion",
      "sort_items",
      "harvest",
      "smelt",
      "cook",
      "lean_side",
      "feed_pet",
      "software"
   );
   private static final int DYNAMIC_SMILE_TOTAL_TICKS = 100;
   private static final byte COMPLEX_BELLY = 7;
   private boolean invulnerableToPlayers;
   private int coldTalkTimer;
   private boolean deepTalk;
   private class_5321<class_1937> homeWorld;
   private int shiverTimer;
   private final Dg attention;
   private final List<GX> sceneParts;
   private static final UUID CRAWL_KNEEL_ID = UUID.fromString("3c9d7a12-5e84-4b6f-9a21-7d0e5b8c4f63");
   private final uv attentionMemory;
   private static final String[] PET_CONTACT_LINES = new String[]{
      "bonfie.entity.51", "bonfie.entity.52", "bonfie.entity.53", "bonfie.entity.54", "bonfie.entity.55"
   };
   private static final class_2940<Integer> STORED_XP = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private int petReadyTick;
   private final up abilityState;
   private static final class_2940<Byte> FACE_POWER = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int squishHeldUntil;
   private static final String[] CHEST_LINES = new String[]{"bonfie.entity.66", "bonfie.entity.67", "bonfie.entity.68", "bonfie.entity.69", "bonfie.entity.70"};
   private static final class_2940<Integer> SCENE_LOOPS = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private UUID markerTargetUuid;
   private static final class_2940<Boolean> GLOWING_EYES = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   public static final int CONTACT_GESTURE = 2;
   private int settlingInTicks;
   public static final byte CHORE_MOP = 4;
   private float novelReturnYaw;
   private static final class_2940<Integer> STYLE = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final UUID UNIVERSAL_MODULE_HEALTH_ID = UUID.fromString("47ad0f7c-e90d-4492-87b5-7bf59fd71081");
   private static final class_2940<Long> ELECTRIC_AEGIS_END = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   public static final byte WORK_SORT = 6;
   public static final byte CHORE_SWEEP = 1;
   public static final byte WORK_MOP = 13;
   public static final byte WORK_NONE = 0;
   private static final int[][] SCENE_STAGE_TICKS = new int[][]{{99, 1200, 233}, {1203, 82, 114}, {1202, 66, 105}};
   public static final int PROTECTION_MAX = 100;
   private static final long REUNION_ABSENCE_TICKS = 12000L;
   private int crawlEdgeAge;
   public static final byte WORK_FLOWER = 4;
   public static final byte CHORE_WATER = 3;
   private static final class_2940<Byte> PROTECTION = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> SOFTWARE_INSTALL = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   public static final int DUCK_MIN_TICKS = 36;
   private static final double REST_WARMTH_RANGE_SQ = 100.0;
   private long currentSongUntil;
   private boolean energyDrainFrozen;
   private static final class_2940<Byte> WANDER_RANGE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private boolean lastActionAmbient;
   private static final int BELOVED_TICKS = 144000;
   private int[] contactSoundTicks;
   private final Dq facts;
   private static final class_2940<Integer> LAP_PLAYER = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private int lastInteractionTick;
   private static final String[] ARMOR_LINES = new String[]{
      "bonfie.entity.130", "bonfie.entity.131", "bonfie.entity.132", "bonfie.entity.133", "bonfie.entity.134"
   };
   private UUID contactPlayer;
   private static final class_2940<Boolean> AA_MISSILE_VIEW = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private final tw durability;
   private static final double TARGET_LEASH_SQ = 1024.0;
   private int moodReasonTick;
   private class_3414 contactSound;
   private static final int COMPLEX_COME_ON_ATTACK_TICKS = 340;
   public static final String[] RIG_SIT_POSES = new String[]{"hug_knees", "w_sit", "dreamy", "side_sit"};
   private static final int SCENE_TIMED_SKIP_BIT = 16777216;
   public static final byte HELD_NONE = 0;
   private int pupilLineTicks;
   public static final byte COOK_LIFT = 6;
   private String characterInstruction;
   public static final int DANCE_LOOPS = 1;
   private int complexAnimTicks;
   private int angryFaceTicks;
   private static final class_2940<Byte> CHORE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<class_1799> FISH_CATCH = class_2945.method_12791(GirlEntity.class, class_2943.field_13322);
   private int staredTicks;
   private static final byte COMPLEX_RUBIE_END = 4;
   private static final class_2940<class_2487> AUTHORED_REST = class_2945.method_12791(GirlEntity.class, class_2943.field_13318);
   private static final byte COMPLEX_RUBIE_LOOP = 3;
   @Nullable
   private String contactLineOverride;
   private int embarrassedGesturePendingUntil;
   private static final int TALK_MAX_TICKS = 600;
   private static final int LOCO_MOVE = 1;
   private int musicReadyAge;
   public static final int TOUCH_RISE_TICKS = 80;
   private static final class_2940<Byte> MAKEUP_COLOR = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int liftWorkAge;
   private int combatCrawlReadyAge;
   private static final int DYNAMIC_SMILE_FRAMES = 5;
   private static final double LYING_POS_EPSILON = 1.0E-4;
   public static final byte HELD_POTION = 6;
   public static final int TOUCH_SIDE_TRANSITION = 10;
   private final xw electric;
   private long nextNovelTouchTick;
   private static final int EMBARRASSED_GESTURE_QUEUE_TICKS = 200;
   private static final class_2940<Boolean> SNIPER_MODULE_INSTALLED = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   public static final byte WORK_WIPE_WALL = 16;
   public static final byte COOK_FURNACE = 7;
   private int sitOnBlockRequestTicks;
   public static final byte WORK_BREW = 5;
   private String lastActionAnim;
   private int lastCarrotLine;
   private static final int[][] BONFIE_SCENE_TICKS = new int[][]{{118, 1260, 570, 210}, {120, 1200, 600, 210}, {1200, 650, 226}};
   private final tm inventory;
   private static final int[][] MARIE_SCENE_TICKS = new int[][]{{107, 122, 1342, 217, 977, 85, 244}, {270, 350, 1160, 1139, 180}, {160, 286, 1033, 953, 125}};
   private static final class_2940<Boolean> RANGED_WEAPON = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Byte> PUPIL_DILATION = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Long> ELECTRIC_PULSE_START = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   public static final byte WORK_SWEEP = 10;
   public static final int FORCE_SHIELD_MAX_CHARGES = 15;
   private int pupilBrightItemLight;
   private boolean reactorUpgraded;
   private static final class_2940<Boolean> SNIPER_MODE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private int waterSafetyCooldown;
   private static final int COMBAT_LINE_INTERVAL = 160;
   private float sitBodyYaw;
   private boolean uniqueChecked;
   private final Dr thoughts;
   private UUID menuFocusPlayer;
   private static final double FOLLOW_ATTACK_RANGE_RANGED_SQ = 625.0;
   private int dynamicSmileTicks;
   public static final double DUCK_LOOKAHEAD = 2.4;
   private final FU ride;
   private int poseRequestUntil;
   private static final class_2940<Byte> FACE_BLUSH = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Float> MOOD = class_2945.method_12791(GirlEntity.class, class_2943.field_13320);
   private int sceneStage;
   private static final String[] MARKER_TIRED_LINES = new String[]{"bonfie.entity.13", "bonfie.entity.14", "bonfie.entity.15"};
   private boolean hasMelon;
   private static final class_2940<Byte> DYNAMIC_SMILE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Boolean> DAILY_ROUTINE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private float danceYaw;
   private static final int DYNAMIC_SMILE_RISE_TICKS = 20;
   private static final String EMBARRASSED_GESTURE = "embarrassed";
   private static final byte CHORE_OWN_OFF = 8;
   public static final byte COOK_TAKE_OUT = 9;
   private boolean allowDisagreement;
   private static final class_2940<Boolean> DUCKING = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Float> PATTY_YAW = class_2945.method_12791(GirlEntity.class, class_2943.field_13320);
   private int forceShieldRechargeTicks;
   private static final class_2940<Byte> SIT_POSE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private byte pendingInteractionKind;
   private static final String[] HANDSHAKE_LINES = new String[]{
      "bonfie.entity.56", "bonfie.entity.57", "bonfie.entity.58", "bonfie.entity.59", "bonfie.entity.60"
   };
   private int duckedTicks;
   private static final int REGEN_COMBAT_PAUSE_TICKS = 100;
   private static final class_2940<Boolean> FROST_WALK = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private int choreMoveUntil;
   private static final String[] AA_LINES = new String[]{"bonfie.aa.bonfie.1", "bonfie.aa.bonfie.2", "bonfie.aa.bonfie.3", "bonfie.aa.bonfie.4"};
   private int kissFaceTicks;
   public static final byte CHORE_WIPE = 2;
   private int eyeRollFaceTicks;
   private static final class_2940<Integer> FORCE_SHIELD_FLASH_UNTIL = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private int contactFaceTicks;
   private static final class_2940<Boolean> OWNER_GLANCE = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private boolean carrotSnackGold;
   private int duckMoveUntil;
   private static final class_2940<Boolean> LEGENDARY = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Integer> ELECTRIC_BOLT_TARGET = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final class_2940<Integer> LAP_MOMENT_START = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private long dayPlanDay;
   private int leaningTicks;
   private static final Map<class_1792, class_1792> RAW_TO_COOKED = Map.of(
      class_1802.field_8046,
      class_1802.field_8176,
      class_1802.field_8389,
      class_1802.field_8261,
      class_1802.field_8726,
      class_1802.field_8544,
      class_1802.field_8748,
      class_1802.field_8347,
      class_1802.field_8504,
      class_1802.field_8752,
      class_1802.field_8429,
      class_1802.field_8373,
      class_1802.field_8209,
      class_1802.field_8509
   );
   private float lyingBedYaw;
   private static final class_2940<Boolean> HAND_JOINED = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Integer> PATTY_SEED = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   public static final byte COOK_PLACE_2 = 4;
   private int healReadyAge;
   private static final int PUPIL_DANGER_HOLD = 60;
   private static final class_2940<Integer> FESTIVE_HAT_COLOR = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final int RUBIE_INTRO_TICKS = 99;
   private final ud standStill;
   private final wq nightSleep;
   private static final Map<UUID, GirlEntity> SCENE_VIEWERS = new ConcurrentHashMap<>();
   private static final float DUCK_HEIGHT = 1.9F;
   private boolean poweredOffPoseLocked;
   private boolean chatEnabled;
   private int sadFaceTicks;
   private static final String[] GIFT_LINES_DIAMOND = new String[]{
      "bonfie.entity.108", "bonfie.entity.109", "bonfie.entity.110", "bonfie.entity.111", "bonfie.entity.112", "bonfie.entity.113"
   };
   private static final String[] STORM_FEAR_LINES = new String[]{
      "bonfie.entity.88", "bonfie.entity.89", "bonfie.entity.90", "bonfie.entity.91", "bonfie.entity.92", "bonfie.entity.93"
   };
   private final sn directorHold;
   private static final String[] WAKE_HUG_LINES = new String[]{
      "bonfie.sleep.wakehug.bonfie.1", "bonfie.sleep.wakehug.bonfie.2", "bonfie.sleep.wakehug.bonfie.3"
   };
   private static final int SIDE_SIT_POSE = FLOOR_SIT_POSES.length + 3;
   private int lastGiftLine_DIAMOND;
   private boolean stormSoothed;
   private static final int[][] FEXA_SCENE_TICKS = new int[][]{{35, 140, 45, 800, 10, 400, 100}};
   public static final byte WORK_STATION = 24;
   public boolean carryWalkingClient;
   private int veilReadyAge;
   private static final class_2940<Byte> SMOOTH_TURN_DIRECTION = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> SCENE_LOOK = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private int lastGiftLine_EMERALD;
   public static final byte FISH_BITE = 4;
   private static final String[] SLEEP_SETTLE_LINES = new String[]{
      "bonfie.sleep.settle.bonfie.1",
      "bonfie.sleep.settle.bonfie.2",
      "bonfie.sleep.settle.bonfie.3",
      "bonfie.sleep.settle.bonfie.4",
      "bonfie.sleep.settle.bonfie.5",
      "bonfie.sleep.settle.bonfie.6"
   };
   public static final byte HELD_DIAMOND = 7;
   private int stuckTicks;
   private static final class_2940<Byte> DANCING = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private boolean wasOnGroundLastTick;
   private static final String[] PET_LINES = new String[]{
      "bonfie.entity.149", "bonfie.entity.150", "bonfie.entity.151", "bonfie.entity.152", "bonfie.entity.153", "bonfie.entity.154"
   };
   public static final byte WORK_MOP_UP = 14;
   private static final class_2940<Long> ELECTRIC_BOLT_END = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   private static final int SCRATCH_REQUEST_TTL = 200;
   private int personalGestureTimer;
   private int choreGoalTickAge;
   public static final byte COOK_TASTE = 10;
   private boolean immortal;
   private int carrotSnackStart;
   private static final int REST_WARMTH_INTERVAL = 600;
   private int pendingInteractionPlayer;
   private static final int AIR_KISS_HEART_TICK = 26;
   private static final String[] TONGUE_LINES = new String[]{
      "bonfie.request.tongue.bonfie.1", "bonfie.request.tongue.bonfie.2", "bonfie.request.tongue.bonfie.3"
   };
   public static final int ARMOR_PER_BLOCK = 10;
   private boolean danceTestHold;
   private static final String[] SNIPER_MODULE_LINES = new String[]{
      "bonfie.module.sniper.bonfie.1", "bonfie.module.sniper.bonfie.2", "bonfie.module.sniper.bonfie.3"
   };
   private static final String[] UNIVERSAL_MODULE_LINES = new String[]{"bonfie.module.universal.bonfie.1"};
   private static final class_2940<Boolean> GLOWING_HEARTS = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final int ORDER_REACH = 64;
   private static final class_2940<Float> LYING_POSE_YAW = class_2945.method_12791(GirlEntity.class, class_2943.field_13320);
   private static final int HOME_RADIUS = 40;
   private static final class_2940<Boolean> CLOSE_FOLLOW = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private int winkFaceTicks;
   private long lastOwnerVisibleTime;
   private final Ae techIntervention;
   private int lastGiftLine_FLOWER;
   private String contactAction;
   private boolean preludeFiring;
   public static final byte HELD_GOLD_CARROT = 9;
   private byte pendingInteraction;
   private double lyingBedX;
   private int autoSitTicks;
   private byte requestedChore;
   public static final int REACTOR_REDSTONE_COST = 5;
   public static final int REPAIR_KIT_PERCENT = 15;
   public static final double CRAWL_KNEEL_AMOUNT = -0.85;
   private boolean voiceEnabled;
   private int lastHurtMoodTick;
   private static final int GIFT_SATIATION_RECOVERY = 36000;
   private static final double FOLLOW_ATTACK_RANGE_RANGED = 25.0;
   private static final int FACE_POWER_FULL = 70;
   private boolean hasShield;
   private static final double SCENE_HUSH_RANGE_SQ = 1024.0;
   public static final int[] DETECT_RADII = new int[]{16, 32, 64, 84};
   private static final byte COMPLEX_COME_ON_ATTACK = 1;
   private int physicalBreathTicks;
   public static final byte CHORE_DUST = 5;
   private static final class_2940<Byte> COMPLEX_ANIM = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Float> AFFECTION = class_2945.method_12791(GirlEntity.class, class_2943.field_13320);
   private static final class_2940<Byte> HELD_VISUAL = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Integer> LAP_START = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private class_2338 homePos = null;
   private int pupilSurpriseTicks;
   private float contactSoundVolume;
   private int testFaceTicks;
   private static final class_2940<Long> CRY_UNTIL = class_2945.method_12791(GirlEntity.class, class_2943.field_39965);
   private int feedReadyAge;
   private static final int HURT_MOOD_COOLDOWN = 20;
   private int smoothTurnTargetUntil;
   private static final class_2940<Byte> LAP_PHASE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final Map<String, Integer> ACTION_LENGTH_TICKS = buildActionLengths();
   private int treasureReadyAge;
   private final Fp profile;
   public static final byte COOK_TAKE = 1;
   private int applesReadyAge;
   private float complexAnimYaw;
   private int fearFaceTicks;
   public static final int FORCE_SHIELD_RECHARGE_TICKS = 400;
   private int pendingInteractionUntil;
   private int surpriseFaceTicks;
   public static final int LIE_BELLY_DOWN_TICKS = 56;
   private class_2338 chargePos;
   private class_243 novelReturnTarget;
   private static final class_2940<Integer> GAZE_ENTITY = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final Map<UUID, ti> MENU_FOCUS_BY_PLAYER = new HashMap<>();
   private static final float HURT_MOOD_MAX_DROP = 2.5F;
   private byte thighPace;
   private static final class_2940<Byte> GATHER_TASK = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> ENERGY = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private long actionBusyUntilTick;
   private int flirtFaceTicks;
   private int pupilThreatId;
   private static final double CONTACT_LEVEL_TOLERANCE = 0.34;
   public static final byte WORK_MOP_SCRUB = 17;
   private boolean sceneAdvanceQueued;
   private final AB walkOrder;
   private static final class_2940<Byte> PATTY_STATE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final RawAnimation ANIM_HIT_LEFT = RawAnimation.begin().thenPlay("animation.bonfie.hit_left");
   public static final byte FISH_FLOAT = 2;
   public static final double DUCK_SLOW_AMOUNT = -0.4;
   private int nextBreathTick;
   private int contactHoldTicks;
   private static final class_2940<Boolean> ETERNAL_COMPANION = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final class_2940<Optional<class_2338>> GAZE_POS = class_2945.method_12791(GirlEntity.class, class_2943.field_13315);
   private static final String[] MARKER_GO_LINES = new String[]{"bonfie.entity.1", "bonfie.entity.2", "bonfie.entity.3"};
   private boolean carrotSnackGoldPending;
   public static final byte WORK_WIPE = 11;
   private static final String[] BELLY_LINES = new String[]{"bonfie.entity.76", "bonfie.entity.77", "bonfie.entity.78", "bonfie.entity.79", "bonfie.entity.80"};
   private static final int[][] ELORA_SCENE_TICKS = new int[][]{{80, 800, 400, 100}, {120, 810, 68, 400, 147}, {129, 798, 48, 403, 153}};
   public static final byte COOK_WAIT = 8;
   private int contactPromptAt;
   private final Ab modules;
   private boolean cookScene;
   public static final byte WORK_APPLE = 9;
   private final Dh talkNotes;
   private static final class_2940<Byte> FORCE_SHIELD_RECHARGE_PROGRESS = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final class_2940<Byte> COOK_STAGE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   private static final String[] MARKER_ATTACK_LINES = new String[]{"bonfie.entity.4", "bonfie.entity.5", "bonfie.entity.6"};
   public static final byte FISH_NONE = 0;
   private static final double TOGETHER_RANGE_SQ = 576.0;
   private int locoState;
   private static final class_2940<Integer> BIRTHDAY_FESTIVITY = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final class_2940<Byte> FISH_STATE = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   final tA gestureCues;
   private static final class_2940<Boolean> IN_CONTACT = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final int JUKEBOX_DANCE_ARM = 400;
   private int idleStance;
   private int contactTicks;
   private static final class_2940<Integer> TECH_FAULTS = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);
   private static final int STARE_TICKS = 100;
   private static final class_2940<Boolean> AUTONOMOUS = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private static final String[] GIFT_LINES_EMERALD = new String[]{
      "bonfie.entity.102", "bonfie.entity.103", "bonfie.entity.104", "bonfie.entity.105", "bonfie.entity.106", "bonfie.entity.107"
   };
   private final KR wishes;
   private static final class_2960 CHAT_FONT = new class_2960("minecraft", "uniform");
   private int rootedUntil;
   public static final byte WORK_DUST_MID = 20;
   private float poweredOffPitch;
   private static final double KEEP_LOADED_RANGE = 512.0;
   private static final class_2940<Byte> DURABILITY = class_2945.method_12791(GirlEntity.class, class_2943.field_13319);
   public static final int SCENE_LOOP_STEPS_MIN = 1;
   private static final class_2940<Boolean> LYING_IN_BED = class_2945.method_12791(GirlEntity.class, class_2943.field_13323);
   private boolean sleepHold;
   private static final String[] TAIL_LINES = new String[]{"bonfie.contact.tail.bonfie.1", "bonfie.contact.tail.bonfie.2", "bonfie.contact.tail.bonfie.3"};
   private static final class_2940<Integer> PATTY_PLAYER = class_2945.method_12791(GirlEntity.class, class_2943.field_13327);

   public void setPattyYaw(float yaw) {
      this.field_6011.method_12778(PATTY_YAW, yaw);
   }

   public void dismantle(class_3222 player) {
      if (!this.isBeingDismantled()) {
         this.softwareInstall.cancel();
         this.method_5942().method_6340();
         this.method_5980(null);
         this.clearWorkState();
         if (!Gz.start(this, player)) {
            this.finishDismantle(player);
         }
      }
   }

   public void setSleepSceneYaw(float yaw) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(LYING_POSE_YAW, yaw);
      }
   }

   public int getDynamicSmileFrame() {
      return Byte.toUnsignedInt((Byte)this.field_6011.method_12789(DYNAMIC_SMILE));
   }

   public void setGazePoint(class_2338 pos) {
      Optional var2 = pos == null ? Optional.empty() : Optional.of(pos.method_10062());
      if (!((Optional)this.field_6011.method_12789(GAZE_POS)).equals(var2)) {
         this.field_6011.method_12778(GAZE_POS, var2);
      }

      if (pos != null && (Integer)this.field_6011.method_12789(GAZE_ENTITY) != 0) {
         this.field_6011.method_12778(GAZE_ENTITY, 0);
      }
   }

   public int getBaseTierSeen() {
      return this.baseTierSeen;
   }

   public void beginContactGesture(class_3222 player, String action, int holdTicks, @Nullable String repeatAnim, int repeatAt) {
      if (!Gn.active(this)) {
         this.contactPlayer = player.method_5667();
         this.contactAction = action;
         this.contactPhase = 2;
         this.contactTicks = 0;
         this.contactHoldTicks = holdTicks;
         this.contactRepeatAnim = repeatAnim;
         this.contactRepeatAt = repeatAt;
         this.field_6011.method_12778(IN_CONTACT, true);
         this.field_6011.method_12778(SCENE_CLIP, (byte)1);
         Ht.scheduleGesture(this, ContactGesture.byId(action));
      }
   }

   public int getHomeRadius() {
      return 40;
   }

   public int getSceneLoopSteps(int scene) {
      return scene >= 1 && scene <= 4 ? (Integer)this.field_6011.method_12789(SCENE_LOOPS) >>> sceneLoopShift(scene) & sceneLoopMask(scene) : 0;
   }

   public void setDigTask(BonfieDigTask task) {
      this.work.setDigTask(task);
   }

   public void triggerPupilLine(int target, int ticks) {
      if (ticks > 0 && target > 0) {
         int var3 = zV.clamp(target);
         boolean var4 = this.pupilLineTicks <= 0 || Math.abs(var3 - 56) >= Math.abs(this.pupilLineTarget - 56);
         if (var4) {
            this.pupilLineTarget = var3;
         }

         this.pupilLineTicks = Math.max(this.pupilLineTicks, ticks);
      }
   }

   public void cycleSceneLook() {
      this.field_6011.method_12778(SCENE_LOOK, (byte)((this.getSceneLook() + 1) % 4));
   }

   public void setInvulnerableToPlayers(boolean value) {
      this.invulnerableToPlayers = value;
   }

   protected float method_6107() {
      return 0.8F;
   }

   public void setThighSettings(byte strength, byte pace) {
      this.thighStrength = strength;
      this.thighPace = pace;
   }

   public void setSleepHold(boolean value) {
      this.sleepHold = value;
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(IN_CONTACT, value || this.sleepWalkTarget != null);
         if (!value && (Byte)this.field_6011.method_12789(SCENE_CLIP) >= 2) {
            this.field_6011.method_12778(SCENE_CLIP, (byte)0);
         }
      }
   }

   private void reviveAtHome() {
      this.method_6033(this.method_6063() * 0.5F);
      this.method_6012();
      this.method_5646();
      this.method_5980(null);
      this.method_19540(false);
      this.setStormScared(false);
      class_2338 var1 = this.homePos;
      if (var1 != null) {
         this.method_5942().method_6340();
         this.method_5808(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, this.method_36454(), 0.0F);
      }

      this.method_24346(true);
      this.method_6179(true);
      if (this.method_37908() instanceof class_3218 var2) {
         var2.method_14199(class_2398.field_11220, this.method_23317(), this.method_23323(0.6), this.method_23321(), 30, 0.4, 0.5, 0.4, 0.2);
      }

      Ed.decayMood(this, 15.0F);
      this.speakToOwner("bonfie.entity.147", 0);
   }

   public void releaseCombatRestPose() {
      this.autoSitTicks = 0;
      this.autoLieTicks = 0;
      this.clearPoseRequest();
      this.method_24346(false);
      this.method_6179(false);
      if (this.isLyingInBed()) {
         this.setLyingInBed(false);
      }

      this.stopLeaning();
   }

   public int countInventoryItems() {
      return this.inventory.totalItemCount();
   }

   private void tickScareMobs() {
      if (this.method_5968() instanceof class_1548) {
         this.method_5980(null);
         this.method_19540(false);
      }

      if (this.field_6012 % 10 == 0) {
         double var1 = 10.0;

         for (class_1308 var5 : this.method_37908()
            .method_8390(class_1308.class, this.method_5829().method_1009(var1, 5.0, var1), e -> e instanceof class_1548 || e instanceof class_1593)) {
            if (var5 instanceof class_1548 var6) {
               var6.method_5980(null);
            }

            class_243 var8 = var5.method_19538().method_1020(this.method_19538());
            if (!(var8.method_1027() < 1.0E-4)) {
               class_243 var7 = var5.method_19538().method_1019(var8.method_1029().method_1021(8.0));
               if (var5 instanceof class_1593) {
                  var5.method_18799(var8.method_1029().method_1021(0.4).method_1031(0.0, 0.1, 0.0));
                  var5.field_6037 = true;
               } else {
                  var5.method_5942().method_6337(var7.field_1352, var7.field_1351, var7.field_1350, 1.4);
               }
            }
         }
      }
   }

   private boolean usesLivsyWalk(int locomotion) {
      if (!this.isLivsyWalk()) {
         return false;
      } else if (locomotion != 2) {
         return true;
      } else if (this.getMode() != BonfieMode.FOLLOW) {
         return false;
      } else {
         class_1309 var2 = this.method_35057();
         return var2 == null || !var2.method_5624();
      }
   }

   public int getSmoothTurnDirection() {
      return (Byte)this.field_6011.method_12789(SMOOTH_TURN_DIRECTION);
   }

   private void tickMelonAura() {
      if (this.hasMelon && this.field_6012 % 40 == 0) {
         for (class_1657 var2 : this.method_37908()
            .method_8390(class_1657.class, this.method_5829().method_1014(15.0), p -> p.method_5805() && !p.method_7325() && p.method_5858(this) <= 225.0)) {
            var2.method_6092(new class_1293(class_1294.field_5924, 100, 0, true, false, true));
         }
      }
   }

   public void setCookStage(byte stage) {
      if ((Byte)this.field_6011.method_12789(COOK_STAGE) != stage) {
         this.field_6011.method_12778(COOK_STAGE, stage);
      }
   }

   public Dr getThoughts() {
      return this.thoughts;
   }

   public Dq getFacts() {
      return this.facts;
   }

   public boolean hasBeacon() {
      return this.hasBeacon;
   }

   public static boolean isAquatic(class_1297 e) {
      return e instanceof class_1480 || e instanceof class_5762;
   }

   private void hideForScene(boolean hidden) {
      if (hidden) {
         this.method_6092(new class_1293(class_1294.field_5905, -1, 0, false, false, false));
      } else {
         this.method_6016(class_1294.field_5905);
      }

      this.method_5648(hidden);
   }

   public boolean hasLegendaryEffect(int effect) {
      return this.isLegendary() && (this.getLegendaryEffects() & effect) != 0;
   }

   public void triggerAngryFace(int ticks) {
      this.angryFaceTicks = Math.max(this.angryFaceTicks, Math.round(ticks * this.faceTemperament().angerGain()));
      this.updateFaceFromMood();
   }

   private void setBlushLevel(int level) {
      int var2 = Math.max(0, Math.min(100, level));
      if (var2 != this.getBlushLevel()) {
         this.field_6011.method_12778(FACE_BLUSH, (byte)var2);
      }
   }

   public void clearChargePos() {
      this.chargePos = null;
      this.chargeWorld = null;
   }

   public void onJukeboxNearby(boolean playing) {
      if (playing && this.canDanceToJukebox()) {
         if (!this.isDancing() || this.jukeboxDancing) {
            if (this.jukeboxDancing) {
               this.danceSongTicks = 400;
            } else {
               this.jukeboxDancing = true;
               this.startDancing(400);
            }
         }
      } else {
         if (this.jukeboxDancing) {
            this.stopDancing();
         }
      }
   }

   public boolean isSceneSkipTimed() {
      return ((Integer)this.field_6011.method_12789(SCENE_LOOPS) & 16777216) != 0;
   }

   public void setWanderRange(BonfieWanderRange range) {
      this.field_6011.method_12778(WANDER_RANGE, (byte)range.getId());
      this.method_5942().method_6340();
   }

   public double method_26825(class_1320 attribute) {
      double var2 = super.method_26825(attribute);
      if (attribute == class_5134.field_23716 && attribute instanceof class_1329 var4) {
         if (!Double.isFinite(var2)) {
            return var4.method_35061();
         } else if (var2 < var4.method_35062()) {
            return var2;
         } else {
            class_1324 var5 = this.method_5996(attribute);
            if (var5 == null) {
               return var2;
            } else {
               double var6 = var5.method_6201();

               for (class_1322 var9 : var5.method_6193(class_1323.field_6328)) {
                  var6 += var9.method_6186();
               }

               double var12 = var6;

               for (class_1322 var11 : var5.method_6193(class_1323.field_6330)) {
                  var12 += var6 * var11.method_6186();
               }

               for (class_1322 var14 : var5.method_6193(class_1323.field_6331)) {
                  var12 *= 1.0 + var14.method_6186();
               }

               return !Double.isFinite(var12) ? var2 : Math.min(Float.MAX_VALUE, Math.max(var4.method_35061(), var12));
            }
         }
      } else {
         return var2;
      }
   }

   public byte getLapPhase() {
      return (Byte)this.field_6011.method_12789(LAP_PHASE);
   }

   public void setContactSlowApproach(boolean value) {
      this.contactSlowApproach = value;
   }

   public boolean hasEndlessCharge() {
      return false;
   }

   public void triggerContactFace(ContactGesture.Face face, int ticks) {
      switch (face) {
         case PET:
            this.triggerPetFace(ticks);
            break;
         case KISS:
            this.triggerKissFace(ticks);
            break;
         case LAUGH:
            this.triggerGiftWowFace(ticks);
      }
      this.triggerPupilLine(switch (face) {
         case KISS -> 96;
         case LAUGH -> 78;
         default -> 82;
      }, ticks);
      this.triggerBlushFace(ticks);
   }

   private void receiveCakeGift(class_1657 player, class_1799 stack) {
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.USEFUL), 45.0F);
      this.requestAction("eat_cake");
      this.triggerGiftWowFace(160);
      this.sayTo(player, "bonfie.entity.120");
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.1F);
   }

   public boolean requestScene1(class_1657 asker) {
      return this.requestScene(1, asker);
   }

   public void triggerBlushFace(int ticks) {
      this.applyBlushFace(ticks);
      this.maybeQueueEmbarrassedGesture(0.32F * this.faceTemperament().blushGain());
   }

   public boolean method_5655() {
      return this.isDlcDormant() || super.method_5655();
   }

   public void nextSceneStage() {
      if (this.sceneNumber > 0 && this.isComplexAnimationPlaying() && !this.sceneClosing) {
         if (this.sceneFadeTicks <= 0 && !this.sceneAdvanceQueued) {
            byte var1 = this.sceneGirl();
            int var2 = Math.max(this.sceneStageTicks(this.sceneNumber).length, GX.stageCount(var1, this.sceneNumber));
            if (this.sceneStage >= var2) {
               this.advanceSceneStage();
            } else {
               boolean var3 = GX.isLoopStage(var1, this.sceneNumber, this.sceneStage);
               boolean var4 = GX.isLoopStage(var1, this.sceneNumber, this.sceneStage + 1);
               double var5 = GX.loopClipSeconds(var1, this.sceneNumber, this.sceneStage) * 20.0;
               if (var1 != 5 && var3 && !var4 && var5 > 0.0) {
                  double var9 = Math.floor(this.sceneStageElapsed / var5) + 1.0;
                  this.complexAnimTicks = Math.max(1, (int)Math.ceil(var9 * var5 - this.sceneStageElapsed - 1.0E-6));
                  this.sceneAdvanceQueued = true;
               } else {
                  this.sceneFadeTicks = 26;
                  if (this.method_37908() instanceof class_3218 var7 && this.sceneAsker != null) {
                     class_3222 var10 = var7.method_8503().method_3760().method_14602(this.sceneAsker);
                     if (var10 != null) {
                        Ev.sendSceneStageFade(var10);
                     }
                  }
               }
            }
         }
      }
   }

   public boolean supportsSpontaneousChatter() {
      return true;
   }

   private void tickStormFear() {
      if (this.isHeldStill()) {
         if (this.isStormScared()) {
            this.calmDownFromStorm();
         }
      } else {
         if (!this.method_37908().method_8546()) {
            this.stormSoothed = false;
         }

         boolean var1 = this.method_37908().method_8546() && this.method_37908().method_8419() && this.method_37908().method_8311(this.method_24515());
         if (var1 && !this.isStormScared() && this.method_6181() && !this.stormSoothed && !this.isInPairScene()) {
            this.setStormScared(true);
            this.method_5942().method_6340();
            if (!this.method_24345()) {
               this.stormSeated = true;
               this.method_24346(true);
               this.method_6179(true);
            }

            this.updateFaceFromMood();
         } else if (!var1 && this.isStormScared() && this.method_37908().method_8546()) {
            this.calmDownFromStorm();
         } else if (!this.method_37908().method_8546() && this.isStormScared()) {
            this.calmDownFromStorm();
         }

         if (this.isStormScared()) {
            this.method_5942().method_6340();
            if (this.field_6012 % 60 == 0 && this.method_37908() instanceof class_3218 var2) {
               var2.method_14199(class_2398.field_11202, this.method_23317(), this.method_23318() + 0.5, this.method_23321(), 3, 0.2, 0.2, 0.2, 0.01);
            }

            this.tickStormFearReactions();
         } else {
            this.stormTalkTimer = 0;
            this.stormEarTimer = 0;
         }
      }
   }

   private void receiveChestGift(class_1657 player, class_1799 stack) {
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      this.inventory.setExpanded(true);
      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.TRINKET), 20.0F);
      this.requestAction("nod_smile");
      this.triggerGiftWowFace(120);
      this.sayTo(player, "bonfie.entity.128");
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
   }

   private void receiveRepairKit(class_1657 player, class_1799 stack) {
      if (!this.refuseRepair(player)) {
         boolean var3 = this.method_6032() >= this.method_6063();
         boolean var4 = this.getDurability() >= 100;
         if (var3 && var4) {
            this.sayTo(player, "bonfie.entity.145");
         } else if (!var4 && !this.durability.allowsSurfaceRepair()) {
            this.sayTo(player, class_2561.method_43469(this.durability.surfaceRefusalKey(), new Object[]{this.girlDisplayName()}));
         } else {
            this.method_6025(this.method_6063());
            this.durability.repair(15);
            if (!player.method_31549().field_7477) {
               stack.method_7934(1);
            }

            Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.TRINKET), 8.0F);
            this.requestAction("nod_smile");
            this.method_5783(class_3417.field_14559, 0.7F, 1.2F);
            if (this.method_37908() instanceof class_3218 var5) {
               var5.method_14199(EW.CONTACT_HEART, this.method_23317(), this.method_23323(0.8), this.method_23321(), 12, 0.35, 0.5, 0.35, 0.02);
            }

            this.sayTo(player, "bonfie.entity.146");
         }
      }
   }

   private void noticeSister() {
      if (this.getFaceEmotion() == FaceEmotion.NEUTRAL) {
         for (GirlEntity var3 : this.method_37908()
            .method_8390(GirlEntity.class, this.method_5829().method_1014(6.0), other -> other != this && other.method_5805())) {
            FaceEmotion var4 = var3.getFaceEmotion();
            if (var4 == FaceEmotion.SAD || var4 == FaceEmotion.FEAR) {
               this.triggerThoughtfulFace(45);
               return;
            }
         }
      }
   }

   public int nextStyleVariant() {
      int var1 = this.getStyle().getVariants();
      return var1 <= 1 ? 0 : (this.getStyleVariant() + 1) % var1;
   }

   public void setSleeping(boolean value) {
      if (this.method_6113() != value) {
         this.field_6011.method_12778(SLEEPING, value);
         this.updateFaceFromMood();
         if (value) {
            this.method_5942().method_6340();
            this.actionBusyUntilTick = 0L;
            this.lastActionAnim = null;
            if (!this.method_37908().field_9236 && this.talkTicksLeft > 0) {
               this.talkTicksLeft = 0;
               this.field_6011.method_12778(TALK, 0);
            }
         }
      }
   }

   public void setSceneLoopSteps(int scene, int steps) {
      if (scene >= 1 && scene <= 4) {
         int var3 = steps <= 0 ? 0 : Math.max(1, Math.min(40, steps));
         int var4 = sceneLoopShift(scene);
         int var5 = sceneLoopMask(scene);
         int var6 = (Integer)this.field_6011.method_12789(SCENE_LOOPS) & ~(var5 << var4);
         this.field_6011.method_12778(SCENE_LOOPS, var6 | (var3 & var5) << var4);
      }
   }

   public class_4048 method_18377(class_4050 pose) {
      class_4048 var2 = super.method_18377(pose);
      float var3 = "bonfie_overhaul".equals(this.rigId()) ? 1.0F : this.modelScale();
      return class_4048.method_18384(var2.field_18067 * var3, (this.isDucking() ? 1.9F : var2.field_18068) * var3);
   }

   public void method_5674(class_2940<?> data) {
      if (SCENE_CLIP.equals(data) && this.method_37908().field_9236 && this.geoCache != null) {
         byte var2 = (Byte)this.field_6011.method_12789(SCENE_CLIP);
         if (var2 != 1) {
            ((AnimationController)this.geoCache.getManagerForId(this.method_5628()).getAnimationControllers().get("action"))
               .transitionLength(var2 == 3 ? 0 : 5);
         }
      }

      if (DUCKING.equals(data) || STYLE.equals(data)) {
         this.method_18382();
      }

      if (COMPLEX_ANIM.equals(data)) {
         this.bellyStageStartAge = this.field_6012;
      }

      super.method_5674(data);
   }

   private boolean workBlocksAction(String anim) {
      return this.isWorkBusy() && !WORK_PASS_ANIMS.contains(anim) && !tI.isClip(anim)
         ? !"pickup_item".equals(anim) || this.getWorkAnim() != 0 || this.getMode() == BonfieMode.GATHER
         : false;
   }

   public void designateTunnelQuietly(class_2338 pos, class_2350 facing) {
      this.work.designateTunnelQuietly(pos, facing);
   }

   public void startContactApproach(class_3222 player, String action, double reach) {
      if (!Gn.active(this)) {
         if (!this.method_24345() && !this.method_6172() && !this.isLyingInBed()) {
            this.contactPlayer = player.method_5667();
            this.contactAction = action;
            this.contactReach = reach;
            this.contactPhase = 1;
            this.contactTicks = 0;
            this.field_6011.method_12778(IN_CONTACT, true);
         } else {
            Ev.performContactGesture(this, player, action);
         }
      }
   }

   public double shoulderDrop() {
      return "bonfie_overhaul".equals(this.rigId()) ? -0.188 : 0.0;
   }

   public void startMusicCooldown(int ticks) {
      this.musicReadyAge = this.field_6012 + ticks;
   }

   public static String chatEmojiFor(String girlId) {
      return switch (girlId) {
         case "chiku" -> "\ud83d\udc25";
         case "fexa" -> "\ud83e\udd8a";
         case "frenni" -> "\ud83d\udc3b";
         case "marie" -> "\ud83d\udc31";
         case "elora" -> "\ud83d\udc3a";
         case "lucia" -> "\ud83d\udee1";
         case "rubie" -> "\ud83d\udc8e";
         case "goldie" -> "\ud83d\udca1";
         case "malo" -> "\ud83d\udc41";
         case "renamon" -> "\ud83c\udf19";
         case "roxy" -> "\ud83d\udc3a";
         case "miko" -> "\ud83e\udd8a";
         case "nile" -> "☥";
         case "celestia" -> "♛";
         case "ballora" -> "♫";
         case "ffreddy" -> "★";
         case "ffoxy" -> "✧";
         case "lolbit" -> "▣";
         case "ankha" -> "☀";
         case "vilma" -> "↺";
         case "eliza" -> "✪";
         case "enni" -> "⚙";
         case "fluttershy" -> "❀";
         case "rorre" -> "◇";
         case "tsira" -> "☘";
         case "tangle" -> "◉";
         case "nyx" -> "✦";
         case "skelliga" -> "≋";
         case "kaboom" -> "✹";
         default -> "\ud83d\udc30";
      };
   }

   public String pickPersonalGesture() {
      return this.peekIdleGesture();
   }

   private boolean isFlightBreath(String anim) {
      return "nyx_breath".equals(anim) && this instanceof xY var2 && FD.isNyx(var2) && var2.nyxFlight().active();
   }

   public void playPreludeGesture(String anim) {
      this.preludeFiring = true;

      try {
         this.requestActionForced(anim);
      } finally {
         this.preludeFiring = false;
      }
   }

   public boolean isSleepHeld() {
      return this.sleepHold;
   }

   public Fw getRelationship() {
      return this.relationship;
   }

   public static int movementBlendTicks(boolean jump) {
      return jump ? 0 : 8;
   }

   public boolean choresOnOwn() {
      return ((Byte)this.field_6011.method_12789(CHORE) & 8) == 0;
   }

   public class_5251 chatTextColor() {
      return class_5251.method_27718(this.chatColor());
   }

   public Optional<class_2338> getMarkerPos() {
      return (Optional<class_2338>)this.field_6011.method_12789(MARKER_POS);
   }

   public Av getGatherSettings() {
      return this.work.getGatherSettings();
   }

   public BonfieFollowPolicy getFollowPolicy() {
      return BonfieFollowPolicy.byId((Byte)this.field_6011.method_12789(FOLLOW_POLICY));
   }

   public boolean isStormScared() {
      return (Boolean)this.field_6011.method_12789(STORM_SCARED);
   }

   public void startWaterCooldown(int ticks) {
      this.waterReadyAge = this.field_6012 + ticks;
   }

   public tm getBonfieInventory() {
      return this.inventory;
   }

   private void applySoftware(GirlSoftware software) {
      this.field_6011.method_12778(SOFTWARE_VERSION, (byte)software.version());
      this.syncSoftwareAttributes();
   }

   private String tangleLoop(String clip) {
      if (this.isTangle()) {
         return zK.loop(clip);
      } else if ("bonfie_overhaul".equals(this.rigId())) {
         return zb.loop(clip);
      } else if ("ari".equals(this.rigId())) {
         return xD.loop(clip);
      } else {
         return "siera".equals(this.rigId()) ? zo.loop(clip) : clip;
      }
   }

   public int waterSecondsLeft() {
      return Math.max(0, (this.waterReadyAge - this.field_6012) / 20);
   }

   public int nextSceneLine() {
      return this.nextSceneLine;
   }

   private void beginCarrotSnack() {
      this.carrotSnackStart = this.field_6012;
      this.carrotSnackGold = this.carrotSnackGoldPending;
      this.triggerGiftWowFace(32);
      this.triggerBlushFace(46);
   }

   public void setFishCatch(class_1799 stack) {
      if (!class_1799.method_7973((class_1799)this.field_6011.method_12789(FISH_CATCH), stack)) {
         this.field_6011.method_12778(FISH_CATCH, stack.method_7972());
      }
   }

   public byte getOutfitColor() {
      return (Byte)this.field_6011.method_12789(OUTFIT_COLOR);
   }

   private String variantOf(String anim) {
      return "stretch".equals(anim) && this.method_6051().method_43056() ? "stretch2" : anim;
   }

   public void setContactLineOverride(@Nullable String key) {
      this.contactLineOverride = key;
   }

   @Nullable
   private UUID readSavedOwner(class_2487 nbt) {
      UUID var2 = this.readOwnerKey(nbt, "Owner");
      if (var2 != null) {
         return var2;
      } else {
         var2 = this.readOwnerKey(nbt, "BonfieOwner");
         if (var2 != null) {
            return var2;
         } else {
            var2 = this.readOwnerKey(nbt, "OwnerUUID");
            return var2 != null ? var2 : this.readOwnerKey(nbt, "OwnerUuid");
         }
      }
   }

   private int[] defaultSceneStageTicks(int scene) {
      byte var2 = this.sceneGirl();
      int[][] var3 = var2 == 1
         ? MARIE_SCENE_TICKS
         : (
            var2 == 2
               ? BONFIE_SCENE_TICKS
               : (
                  var2 == 3
                     ? ELORA_SCENE_TICKS
                     : (
                        var2 == 4
                           ? FRENNI_SCENE_TICKS
                           : (var2 == 5 ? CELESTIA_SCENE_TICKS : (var2 == 6 ? FEXA_SCENE_TICKS : (var2 == 7 ? CHIKU_SCENE_TICKS : SCENE_STAGE_TICKS)))
                     )
               )
         );
      return var3[Math.max(1, Math.min(var3.length, scene)) - 1];
   }

   public void triggerEyeRollFace(int ticks) {
      this.eyeRollFaceTicks = Math.max(this.eyeRollFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public int sceneCount() {
      byte var1 = this.sceneGirl();
      return var1 < 0 ? 0 : GX.sceneCount(var1);
   }

   public static boolean isBonfieRig(String rig) {
      return "bonfie".equals(rig) || "bonfie_overhaul".equals(rig);
   }

   public boolean method_6049(class_1293 effect) {
      class_1291 var2 = effect.method_5579();
      return var2 != class_1294.field_5915
            && var2 != class_1294.field_5921
            && var2 != class_1294.field_5920
            && var2 != class_1294.field_5924
            && var2 != class_1294.field_5899
            && var2 != class_1294.field_5911
         ? super.method_6049(effect)
         : false;
   }

   public boolean startBellyLie(int lyingTicks) {
      if (this.method_37908().field_9236) {
         return false;
      } else if (!this.isComplexAnimationPlaying() && this.canStartComplexAnimation() && !this.isActionPlaying()) {
         this.complexAnimTicks = 56 + Math.max(20, lyingTicks);
         this.setComplexAnimation((byte)7);
         this.complexAnimYaw = this.method_36454();
         this.enforceComplexAnimationStillness();
         this.method_5942().method_6340();
         return true;
      } else {
         return false;
      }
   }

   public void setBlockMarker(class_2338 pos) {
      this.field_6011.method_12778(MARKER_POS, Optional.of(pos.method_10062()));
      this.field_6011.method_12778(MARKER_HOSTILE, false);
      this.markerTargetUuid = null;
      this.method_5942().method_6340();
   }

   public AC getWork() {
      return this.work;
   }

   public void testFaceEmotion(FaceEmotion emotion, int ticks) {
      this.testFaceEmotion = emotion;
      this.testFaceTicks = ticks;
      this.updateFaceFromMood();
   }

   private String sitRigSuffix() {
      String var1 = this.rigId();
      return "bonfie".equals(var1) ? "" : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","_">(var1);
   }

   public boolean hasOwnEyes() {
      return this.hasLampEyes();
   }

   public void setWatchingNearbyOwner(boolean watching) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(OWNER_GLANCE, watching);
      }
   }

   public void setNextLapMoment(int worldTime) {
      this.nextLapMoment = worldTime;
   }

   public int applesMinutesLeft() {
      return Math.max(1, (this.applesReadyAge - this.field_6012 + 1200 - 1) / 20 / 60);
   }

   public void receiveMenuPet(class_1657 player) {
      this.receivePet(player, true);
   }

   public boolean isCombatShotAnimationPlaying() {
      return this.isActionPlaying() && "bang".equals(this.lastActionAnim);
   }

   public boolean canDanceToJukebox() {
      if (!this.method_6181() || this.isHeldStill() || this.hasRider() || this.method_5968() != null) {
         return false;
      } else if (this.method_24345() || this.method_6172() || this.isLyingInBed() || this.isStormScared() || this.isDucking()) {
         return false;
      } else if (this.getWorkAnim() == 0 && !this.isComplexAnimationPlaying()) {
         BonfieMode var1 = this.getMode();
         if (var1 == BonfieMode.WANDER || var1 == BonfieMode.REST || var1 == BonfieMode.GUARD) {
            return true;
         } else if (var1 != BonfieMode.FOLLOW) {
            return false;
         } else {
            class_1309 var2 = this.method_35057();
            return var2 != null && var2.method_37908() == this.method_37908() && this.method_5858(var2) < 64.0;
         }
      } else {
         return false;
      }
   }

   public void onCareReceived() {
   }

   public String taskRefuseLine() {
      return this.pickFrom(TASK_REFUSE_LINES);
   }

   public byte getHeldVisual() {
      return (Byte)this.field_6011.method_12789(HELD_VISUAL);
   }

   private void tickEmbarrassedGesture() {
      if (this.embarrassedGesturePendingUntil < this.field_6012) {
         this.embarrassedGesturePendingUntil = -1;
      } else if (this.canTakeFloorGesture()
         && !this.isMenuFocused()
         && !this.isActionPlaying()
         && !this.isComplexAnimationPlaying()
         && !this.isDancing()
         && this.method_5968() == null
         && this.getWorkAnim() == 0
         && this.method_5942().method_6357()
         && !(this.method_18798().method_37268() > 0.0025)) {
         this.embarrassedGesturePendingUntil = -1;
         this.method_5942().method_6340();
         this.requestAction("embarrassed");
      }
   }

   public boolean isAwakening() {
      return this.awakeningTicks > 0;
   }

   public FU getRide() {
      return this.ride;
   }

   public void beginNovelScene(class_3222 player, class_243 target) {
      if (!this.method_37908().field_9236) {
         this.novelPartner = player.method_5667();
         this.novelTarget = target;
         this.clearWorkState();
         this.stopDancing();
         this.stopLeaning();
         this.clearContactSequence();
         this.method_5980(null);
         this.method_19540(false);
         this.method_24346(false);
         this.method_6179(false);
         this.setLyingInBed(false);
         this.method_5942().method_6340();
         this.setNovelPose(NovelPose.NEUTRAL.id());
      }
   }

   public int getPattySeed() {
      return (Integer)this.field_6011.method_12789(PATTY_SEED);
   }

   protected void acceptVariantGift(class_1657 player, class_1799 stack, boolean consume, String anim, SpecialGift value, float mood, String line) {
      boolean var8 = this.isFavoriteFactoryGift(stack);
      this.onGiftAccepted(player, stack);
      if (consume && !player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(value), mood);
      Fo.recordFor(this, player, PlayerAction.GIFT);
      this.requestAction(anim);
      this.triggerGiftWowFace(140);
      this.sayTo(player, line);
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
      if (var8) {
         BodyFactoryRuntime.favoriteGift(this);
      }
   }

   public void refuseWithMessage(String messageKey) {
      this.refuseWithMessage(class_2561.method_43471(messageKey));
   }

   public void cancelAllTasks(boolean acknowledge) {
      this.clearSitOnBlockRequest();
      tL.stop(this);
      tP.stop(this);
      Fb.stop(this);
      xU.cancel(this);
      if (this instanceof xY var2) {
         xL.stopDance(var2);
      }

      boolean var4 = this.isBellyLying() || (Byte)this.field_6011.method_12789(COMPLEX_ANIM) == 8;
      if (this.isBellyLying()) {
         this.riseFromBelly();
      }

      this.setFrozen(false);
      this.clearWorkState();
      this.requestedChore = 0;
      this.setChore((byte)0);
      this.stopDancing();
      this.stopLeaning();
      this.clearContactSequence();
      this.method_5980(null);
      this.method_19540(false);
      this.method_24346(false);
      this.method_6179(false);
      this.setLyingInBed(false);
      this.waitingInPlace = false;
      this.method_5942().method_6340();
      this.setModeSilent(BonfieMode.FOLLOW);
      this.walkOrder.clear();
      if (!var4 && acknowledge) {
         this.requestAction("nod_smile");
      }
   }

   public void finishNovelReturn() {
      this.novelReturnTarget = null;
      this.method_5942().method_6340();
   }

   public boolean isImmortal() {
      return this.immortal;
   }

   public boolean isBeyondRepair() {
      return false;
   }

   private static boolean isTransientSceneInvisibility(class_1293 effect) {
      return effect != null && effect.method_48559() && effect.method_5578() == 0 && !effect.method_5591() && !effect.method_5581() && !effect.method_5592();
   }

   public boolean sceneHushed() {
      if (!this.sceneParts.isEmpty()) {
         return true;
      } else if (SCENE_VIEWERS.isEmpty()) {
         return false;
      } else {
         for (class_1657 var2 : this.method_37908().method_18456()) {
            GirlEntity var3 = SCENE_VIEWERS.get(var2.method_5667());
            if (var3 != null) {
               if (!var3.method_31481() && !var3.sceneParts.isEmpty()) {
                  if (this.method_5858(var2) < 1024.0) {
                     return true;
                  }
               } else {
                  SCENE_VIEWERS.remove(var2.method_5667(), var3);
               }
            }
         }

         return false;
      }
   }

   public void setOnDailyRoutine(boolean value) {
      this.field_6011.method_12778(DAILY_ROUTINE, value);
   }

   public boolean method_6474(class_1429 other) {
      return false;
   }

   private void tickChunkLoading() {
      BonfieMode var1 = this.getMode();
      if (var1 == BonfieMode.GATHER || var1 == BonfieMode.CARETAKER) {
         if (this.method_37908() instanceof class_3218 var2) {
            if (this.field_6012 % 20 == 0) {
               if (var2.method_18460(this, 512.0) != null) {
                  class_1923 var4 = this.method_31476();
                  var2.method_14178().method_17297(WORKER_LOADER, var4, 3, var4);
               }
            }
         }
      }
   }

   public boolean canRecoverCombatPose() {
      return this.method_5805()
         && !this.isDlcDormant()
         && !this.isPoweredOff()
         && !this.isHeldStill()
         && !this.method_6113()
         && !this.hasRider()
         && !this.isCarryingInArms()
         && !this.isComplexAnimationPlaying()
         && !this.isInPairScene()
         && !this.isInNovelScene()
         && !this.getDirectorHold().isActive()
         && !this.isStormScared()
         && !rV.playing(this)
         && !rC.playing(this);
   }

   public boolean isAaMode() {
      return (Boolean)this.field_6011.method_12789(AA_MODE);
   }

   public boolean requestNovelTouch(int part) {
      if (this.isInNovelScene() && part >= 0 && part <= 4 && this.field_6012 >= this.nextNovelTouchTick) {
         String var2 = switch (part) {
            case 0 -> "novel_touch_face";
            case 1 -> "novel_touch_hands";
            case 2 -> "novel_touch_legs";
            case 3 -> "novel_touch_body";
            default -> "novel_touch_chest";
         };
         this.nextNovelTouchTick = this.field_6012 + 26;
         this.triggerAnim("action", var2);
         switch (part) {
            case 0:
            case 3:
               this.triggerPetFace(34);
               break;
            case 1:
               this.triggerBlushFace(28);
               this.triggerDynamicSmile();
               break;
            case 2:
               this.triggerSurpriseFace(22);
               break;
            case 4:
               this.triggerBlushFace(46);
               this.triggerSurpriseFace(24);
         }

         return true;
      } else {
         return false;
      }
   }

   public void startDanceTest(byte number, int ticks) {
      if (number >= 1 && number <= rX.count()) {
         this.startDancing(ticks);
         this.beginDance(number);
         this.danceTestHold = true;
      }
   }

   public void fireAaVolley() {
      this.weapons.fireAaVolley();
   }

   public void setFoldedEars(int mask) {
      this.field_6011.method_12778(POPPI_FOLDED_EARS, (byte)("poppi".equals(this.girlAssetId()) ? mask & 3 : 0));
   }

   public void clearPendingInteraction() {
      this.pendingInteraction = 0;
      this.pendingInteractionPlayer = -1;
   }

   public int getWanderRadius() {
      return this.getWanderRange().getRadius();
   }

   public void designateTunnelCenter(class_2338 pos, class_2350 facing) {
      this.work.designateTunnelCenter(pos, facing);
   }

   public void setLapMoment(byte moment, int worldTime) {
      this.field_6011.method_12778(LAP_MOMENT, moment);
      this.field_6011.method_12778(LAP_MOMENT_START, worldTime);
   }

   public Dm getMemory() {
      return this.memory;
   }

   public String rideInviteKey() {
      return "bonfie.ride.invite.bonfie";
   }

   public boolean remember(MemoryKind kind) {
      if (!this.memory.remember(kind)) {
         return false;
      } else {
         this.relationship.onEpisode(kind);
         Dj.onEpisode(this, kind);
         return true;
      }
   }

   public BonfieCareTask getCareTask() {
      return BonfieCareTask.byId((Byte)this.field_6011.method_12789(CARE_TASK));
   }

   public void stopLeaning() {
      this.leaningTicks = 0;
   }

   private boolean duckMoving() {
      double var1 = this.method_23317() - this.field_6014;
      double var3 = this.method_23321() - this.field_5969;
      if (var1 * var1 + var3 * var3 > 3.6E-5) {
         this.duckMoveUntil = this.field_6012 + 6;
      }

      return this.field_6012 < this.duckMoveUntil;
   }

   public float jumpVelocityMultiplier() {
      return this.method_23313();
   }

   private xt combatPoseRecovery() {
      if (this.combatPose == null) {
         this.combatPose = new xt(this);
      }

      return this.combatPose;
   }

   public void clearMenuFocus(class_1657 player) {
      if (this.menuFocusPlayer != null && this.menuFocusPlayer.equals(player.method_5667())) {
         this.menuFocusUntil = -1;
         this.menuFocusPlayer = null;
         if (!this.method_37908().field_9236) {
            ti var2 = MENU_FOCUS_BY_PLAYER.get(player.method_5667());
            if (var2 != null && var2.girlId().equals(this.method_5667())) {
               MENU_FOCUS_BY_PLAYER.remove(player.method_5667());
            }
         }

         this.method_5942().method_6340();
      }
   }

   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      class_1799 var3 = player.method_5998(hand);
      boolean var4 = this.method_37908().field_9236;
      if (this.isAwaitingBoot()) {
         if (!var4 && player instanceof class_3222 var14 && this.method_6171(player)) {
            Ev.sendOpenConsole(var14, this);
         }

         return class_1269.field_5812;
      } else if (this.method_6181() && this.method_6113()) {
         if (var4) {
            player.method_7353(class_2561.method_43469("bonfie.energy.asleep", new Object[]{this.girlDisplayName()}), true);
         }

         return class_1269.field_5812;
      } else if (this.method_6181() && this.isBrokenDown() && !var3.method_31574(CH.WRENCH)) {
         if (var4) {
            player.method_7353(class_2561.method_43469("bonfie.durability.broken_hint", new Object[]{this.girlDisplayName()}), true);
         }

         return class_1269.field_5812;
      } else if (!this.method_6181()) {
         return this.interactUntamed(player, hand, var3, var4);
      } else if (!this.method_6171(player)) {
         return super.method_5992(player, hand);
      } else if (!var4 && this.method_6181() && this.method_35057() == player && this.wishes.offerItem(player, var3)) {
         return class_1269.field_5812;
      } else if (!var4 && this.method_6181() && this.method_35057() == player && player instanceof class_3222 var5 && HE.offerItem(var5, this, var3)) {
         return class_1269.field_5812;
      } else if (!var4 && this.method_6181() && this.method_35057() == player && this.wishes.handIn(player)) {
         return class_1269.field_5812;
      } else if (!var4 && this.method_6181() && this.method_35057() == player && player instanceof class_3222 var9 && HE.offerFromInventory(var9, this)) {
         return class_1269.field_5812;
      } else if (var3.method_7909() instanceof Ca var13) {
         if (!var4 && player instanceof class_3222 var20) {
            Cc.offer(var20, this, var13, var3);
         }

         return class_1269.field_5812;
      } else {
         if (this.acceptsSpecialGifts()) {
            if (var3.method_31574(class_1802.field_17534)) {
               if (!var4) {
                  this.receiveCakeGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8137)) {
               if (!var4) {
                  this.receiveNetherStarGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8597) && !this.hasMelon) {
               if (!var4) {
                  this.receiveMelonGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if ((var3.method_31574(class_1802.field_8071) || var3.method_31574(class_1802.field_8179))
               && this.acceptsSpecialGifts()
               && this.field_6012 < this.carrotCooldownUntil) {
               if (!var4) {
                  this.sayTo(player, "bonfie.carrot.wait");
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8071)) {
               if (!var4) {
                  this.receiveGoldenCarrotGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8179)) {
               if (!var4) {
                  this.receiveCarrotGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8106) && !this.inventory.isExpanded()) {
               if (!var4) {
                  this.receiveChestGift(player, var3);
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8255) && !this.hasShield) {
               if (!var4) {
                  this.hasShield = true;
                  this.acceptVariantGift(player, var3, true, "gift_wow", SpecialGift.TRINKET, 18.0F, "bonfie.entity.94");
               }

               return class_1269.field_5812;
            }

            if (var3.method_31574(class_1802.field_8782) && !this.hasAnvil) {
               if (!var4) {
                  this.hasAnvil = true;
                  this.acceptVariantGift(player, var3, true, "gift_wow", SpecialGift.USEFUL, 18.0F, "bonfie.entity.95");
               }

               return class_1269.field_5812;
            }
         }

         if (var3.method_31574(class_1802.field_8668) && !this.hasBeacon) {
            if (!var4) {
               this.receiveBeaconGift(player, var3);
            }

            return class_1269.field_5812;
         } else if (var3.method_7909() instanceof Kn var12) {
            if (!var4) {
               this.tea.offer(player, var3, var12);
            }

            return class_1269.field_5812;
         } else if (!var4 && this.tryVariantGift(player, var3)) {
            return class_1269.field_5812;
         } else if (var4 && this.peekVariantGift(player, var3)) {
            return class_1269.field_5812;
         } else if (var3.method_31574(bs.REINFORCED_IRON.method_8389())) {
            if (!var4) {
               this.receiveArmorGift(player, var3, 10);
            }

            return class_1269.field_5812;
         } else if (var3.method_31574(class_1802.field_8793) && !this.reactorUpgraded && var3.method_7947() >= 5) {
            if (!var4) {
               this.receiveReactorGift(player, var3);
            }

            return class_1269.field_5812;
         } else if (var3.method_31574(CH.REPAIR_KIT)) {
            if (!var4) {
               this.receiveRepairKit(player, var3);
            }

            return class_1269.field_5812;
         } else if (var3.method_7909() instanceof CC var11) {
            return var11.method_7847(var3, player, this, hand);
         } else {
            Cw var10 = Cw.of(var3);
            if (var10 != null) {
               if (var4) {
                  return class_1269.field_5812;
               } else if (!this.method_6171(player)) {
                  this.refuseWithMessage("bonfie.software.not_yours");
                  return class_1269.field_5812;
               } else if (!var10.getGirlId().equals(ci.girlId(this))) {
                  this.refuseWithMessage("bonfie.software.wrong_girl");
                  return class_1269.field_5812;
               } else if (var10.getSoftware().version() <= this.getSoftware().version()) {
                  this.refuseWithMessage("bonfie.software.already");
                  return class_1269.field_5812;
               } else if (player instanceof class_3222 var19 && this.softwareInstall.begin(var19, var10.getSoftware())) {
                  Ad.consume((class_3222)player, var3);
                  return class_1269.field_5812;
               } else {
                  this.refuseWithMessage("bonfie.software.busy");
                  return class_1269.field_5812;
               }
            } else if (var3.method_31574(CH.AREA_SELECTOR)) {
               if (!var4 && player instanceof class_3222 var18 && this.method_6171(player)) {
                  BF.confirmSelection(var18, this, var3);
               }

               return class_1269.field_5812;
            } else if (var3.method_31574(CH.WRENCH)) {
               if (!var4) {
                  LF.beginHold(player, this, hand);
               }

               player.method_6019(hand);
               return class_1269.field_5812;
            } else {
               th var17 = getGiftTier(var3);
               if (var17 != null) {
                  if (!var4) {
                     this.receiveGift(player, var3, var17);
                  }

                  return class_1269.field_5812;
               } else if (this.isStormScared() && var3.method_31574(this.getTamingItem())) {
                  if (!var4) {
                     this.sootheFromStorm();
                  }

                  return class_1269.field_5812;
               } else if (opensMenuWith(var3)) {
                  if (!var4 && player instanceof class_3222 var21) {
                     this.markMenuFocus(var21);
                     Ev.sendOpenMenu(var21, this);
                  }

                  return class_1269.field_5812;
               } else if (var3.method_7960()) {
                  if (player.method_5715()) {
                     if (!var4) {
                        this.receivePet(player, false);
                     }

                     return class_1269.field_5812;
                  } else {
                     if (!var4 && player instanceof class_3222 var7) {
                        if (!this.hasGreeted) {
                           this.hasGreeted = true;
                           this.markInteraction();
                           this.playTalkSound();
                           this.requestAction("wave");
                           sc var8 = rZ.getNode(this.firstGreetingNodeId());
                           this.markMenuFocus(var7);
                           Ev.sendDialogueLine(var7, this.method_5628(), var8);
                        } else {
                           this.markMenuFocus(var7);
                           if (this.method_6051().method_43048(3) == 0) {
                              this.playIdleGesture();
                           }

                           Ev.sendOpenMenu(var7, this);
                        }
                     }

                     return class_1269.field_5812;
                  }
               } else {
                  return super.method_5992(player, hand);
               }
            }
         }
      }
   }

   public boolean isAwaitingBoot() {
      return (Boolean)this.field_6011.method_12789(AWAITING_BOOT);
   }

   public boolean method_5810() {
      return !this.isHeldStill() && !this.isInPairScene() && !GW.collisionHeld(this) && !this.isDlcDormant() && super.method_5810();
   }

   public boolean isFearFaceActive() {
      return this.fearFaceTicks > 0;
   }

   public int getProtection() {
      return (Byte)this.field_6011.method_12789(PROTECTION) & 0xFF;
   }

   public int getForceShieldCharges() {
      return (Byte)this.field_6011.method_12789(FORCE_SHIELD_CHARGES) & 0xFF;
   }

   public String[] aaPatrolLinePool() {
      return AA_PATROL_LINES;
   }

   private void setDancing(byte variant) {
      if ((Byte)this.field_6011.method_12789(DANCING) != variant) {
         this.field_6011.method_12778(DANCING, variant);
      }
   }

   public String[] idleGesturePool() {
      LinkedHashSet var1 = new LinkedHashSet<>(Arrays.asList(this.personalGestures()));
      var1.addAll(Arrays.asList(tA.personal("*")));
      return var1.toArray(new String[0]);
   }

   public void markPreludeSeen(int bit) {
      this.preludeSeen |= bit;
   }

   public class_1792 getTamingItem() {
      return class_1802.field_17527;
   }

   public void setMoodDecayFrozen(boolean v) {
      this.moodDecayFrozen = v;
   }

   private void tickStormFearReactions() {
      if (--this.stormTalkTimer <= 0) {
         this.stormTalkTimer = 500 + this.method_6051().method_43048(400);
         this.speakToOwner(STORM_FEAR_LINES[this.method_6051().method_43048(STORM_FEAR_LINES.length)], 300);
      }

      if (--this.stormEarTimer <= 0) {
         this.stormEarTimer = 100 + this.method_6051().method_43048(120);
         this.requestAction("ear_twitch_both");
      }
   }

   public static double actionPlaybackSpeed(boolean punch) {
      return punch ? 4.0 : 1.0;
   }

   public boolean isDisagreementAllowed() {
      return this.allowDisagreement;
   }

   public void clearSitOnBlockRequest() {
      this.sitOnBlockRequestTicks = 0;
   }

   public Optional<class_2338> getFishBobber() {
      return (Optional<class_2338>)this.field_6011.method_12789(FISH_BOBBER);
   }

   private void tickFaceTimers() {
      boolean var1 = false;
      if (this.flirtFaceTicks > 0) {
         this.flirtFaceTicks--;
         if (this.flirtFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.kissFaceTicks > 0) {
         this.kissFaceTicks--;
         if (this.kissFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.giftFaceTicks > 0) {
         this.giftFaceTicks--;
         if (this.giftFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.petFaceTicks > 0) {
         this.petFaceTicks--;
         if (this.petFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.winkFaceTicks > 0) {
         this.winkFaceTicks--;
         if (this.winkFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.angryFaceTicks > 0) {
         this.angryFaceTicks--;
         if (this.angryFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.surpriseFaceTicks > 0) {
         this.surpriseFaceTicks--;
         if (this.surpriseFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.fearFaceTicks > 0) {
         this.fearFaceTicks--;
         if (this.fearFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.thoughtFaceTicks > 0) {
         this.thoughtFaceTicks--;
         if (this.thoughtFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.sadFaceTicks > 0) {
         this.sadFaceTicks--;
         if (this.sadFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.squintFaceTicks > 0) {
         this.squintFaceTicks--;
         if (this.squintFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.eyeRollFaceTicks > 0) {
         this.eyeRollFaceTicks--;
         if (this.eyeRollFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.slyFaceTicks > 0) {
         this.slyFaceTicks--;
         if (this.slyFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.testFaceTicks > 0) {
         this.testFaceTicks--;
         if (this.testFaceTicks == 0) {
            var1 = true;
         }
      }

      if (this.leaningTicks > 0) {
         this.leaningTicks--;
      }

      if (var1) {
         this.updateFaceFromMood();
      }

      this.tickBlush();
      this.tickNoticing();
      this.tickEmbarrassedGesture();
   }

   private void tickFrostWalk() {
      this.frostWalk.tick();
   }

   public byte getPattyGame() {
      return (Byte)this.field_6011.method_12789(PATTY_GAME);
   }

   public tz getFrostWalk() {
      return this.frostWalk;
   }

   private void tickComplexAnimation() {
      if (this.isComplexAnimationPlaying()) {
         if (!this.hasRider() && this.method_5968() == null && !this.isInNovelScene()) {
            this.method_5942().method_6340();
            this.enforceComplexAnimationStillness();
            if (this.sceneNumber > 0 && !this.sceneClosing) {
               this.sceneStageElapsed++;
               if (this.sceneFadeTicks > 0) {
                  if (--this.sceneFadeTicks == 0) {
                     this.advanceSceneStage();
                  }

                  return;
               }

               if (!this.isSceneSkipTimed() && !this.sceneAdvanceQueued && GX.isTimedLoop(this.sceneGirl(), this.sceneNumber, this.sceneStage)) {
                  return;
               }
            }

            if (--this.complexAnimTicks <= 0) {
               if (this.sceneNumber <= 0) {
                  if (this.isBellyLying()) {
                     this.riseFromBelly();
                     return;
                  }

                  this.stopComplexAnimation();
                  return;
               }

               if (this.sceneClosing) {
                  this.endScene1();
                  return;
               }

               this.advanceSceneStage();
            }
         } else {
            this.endScene1();
         }
      }
   }

   public boolean installLegendaryUpgrade() {
      if (!this.method_37908().field_9236 && !this.isLegendary() && this.getSoftware() == GirlSoftware.UPDATE_2) {
         this.field_6011.method_12778(LEGENDARY, true);
         tQ.syncAttributes(this);
         return true;
      } else {
         return false;
      }
   }

   public void noteLongAbsenceReunion(class_1657 player) {
      if (player instanceof class_3222 var2 && this.method_6171(var2) && var2.method_37908() == this.method_37908()) {
         if (!(this.method_5858(var2) > 576.0)) {
            long var3 = this.method_37908().method_8510();
            if (this.lastOwnerVisibleTime != Long.MIN_VALUE && var3 - this.lastOwnerVisibleTime >= 12000L) {
               this.celebrateReunion();
               this.lastOwnerVisibleTime = var3;
            }
         }
      }
   }

   private int pickFacePower(FaceEmotion emotion) {
      int var2 = switch (emotion) {
         case PET -> this.petFaceTicks;
         case LAUGH -> this.giftFaceTicks;
         case WINK -> this.winkFaceTicks;
         case FLIRT -> this.flirtFaceTicks;
         case ANGRY -> this.angryFaceTicks;
         case SURPRISE -> this.surpriseFaceTicks;
         case THOUGHTFUL -> this.thoughtFaceTicks;
         case KISS -> this.kissFaceTicks;
         case SQUINT_STRONG -> this.squintFaceTicks;
         case EYE_ROLL -> this.eyeRollFaceTicks;
         case SLY_GAZE -> this.slyFaceTicks;
         case SAD -> this.sadFaceTicks;
         default -> 0;
      };
      if (var2 > 0) {
         return Math.max(35, Math.min(100, Math.round(var2 * 100.0F / 70.0F)));
      } else if (emotion != FaceEmotion.HAPPY && emotion != FaceEmotion.SAD) {
         return 100;
      } else {
         float var3 = Math.abs(this.getMood() - 50.0F) / 50.0F;
         return Math.max(35, Math.min(100, Math.round(var3 * 100.0F)));
      }
   }

   public void method_6091(class_243 movementInput) {
      class_243 var2 = this.ride.steer(movementInput);
      super.method_6091(var2 != null ? var2 : movementInput);
   }

   private void receiveCarrotGift(class_1657 player, class_1799 stack) {
      this.carrotCooldownUntil = this.field_6012 + 600;
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.TRINKET), 15.0F);
      this.method_5783(Hn.GIFT, 1.0F, 1.1F);
      if (!this.startCarrotSnack(player, false)) {
         this.requestAction("eat");
         this.triggerFlirtFace(80);
         this.sayTo(player, this.nextCarrotLine());
         this.spawnHeartParticles();
      }
   }

   public boolean isLootPickup() {
      return (Boolean)this.field_6011.method_12789(LOOT_PICKUP);
   }

   private String pickGiftLine(th tier) {
      String[] var2 = this.giftLinePool(tier);

      int var3 = switch (tier) {
         case FLOWER -> this.lastGiftLine_FLOWER;
         case EMERALD -> this.lastGiftLine_EMERALD;
         case DIAMOND -> this.lastGiftLine_DIAMOND;
         default -> this.lastGiftLine_NETHERITE;
      };
      int var4;
      if (var2.length <= 1) {
         var4 = 0;
      } else {
         do {
            var4 = this.method_6051().method_43048(var2.length);
         } while (var4 == var3);
      }

      switch (tier) {
         case FLOWER:
            this.lastGiftLine_FLOWER = var4;
            break;
         case EMERALD:
            this.lastGiftLine_EMERALD = var4;
            break;
         case DIAMOND:
            this.lastGiftLine_DIAMOND = var4;
            break;
         case NETHERITE:
            this.lastGiftLine_NETHERITE = var4;
      }

      return var2[var4];
   }

   public void startTreasureCooldown(int ticks) {
      this.treasureReadyAge = this.field_6012 + ticks;
   }

   public AB walkOrder() {
      return this.walkOrder;
   }

   public void setPendingInteraction(byte what, byte kind, int playerId, int until) {
      this.pendingInteraction = what;
      this.pendingInteractionKind = kind;
      this.pendingInteractionPlayer = playerId;
      this.pendingInteractionUntil = until;
   }

   public void triggerSquintFace(int ticks) {
      this.squintFaceTicks = Math.max(this.squintFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public boolean isAlwaysLookingAtOwner() {
      return (Boolean)this.field_6011.method_12789(ALWAYS_LOOK_AT_OWNER);
   }

   public void stopComplexAnimation() {
      this.complexAnimTicks = 0;
      this.complexAnimYaw = Float.NaN;
      this.setComplexAnimation((byte)0);
   }

   public String[] aaLinePool() {
      return AA_LINES;
   }

   private boolean touchSideSit() {
      return "bonfie_overhaul".equals(this.rigId());
   }

   @Nullable
   public class_3222 getContactPlayer() {
      if (this.contactPlayer == null) {
         return null;
      } else {
         return this.method_37908().method_18470(this.contactPlayer) instanceof class_3222 var1 ? var1 : null;
      }
   }

   private void throwCarrotStub() {
      if (this.method_37908() instanceof class_3218 var1) {
         double var19 = Math.toRadians(this.field_6283);
         double var4 = -Math.sin(var19);
         double var6 = Math.cos(var19);
         double var8 = -Math.cos(var19);
         double var10 = -Math.sin(var19);
         double var12 = this.method_23317() + var8 * 0.78 + var4 * 0.5;
         double var14 = this.method_23318() + 1.73;
         double var16 = this.method_23321() + var10 * 0.78 + var6 * 0.5;
         class_1799 var18 = new class_1799(this.carrotSnackGold ? class_1802.field_8071 : class_1802.field_8179);
         var1.method_14199(new class_2392(class_2398.field_11218, var18), var12, var14, var16, 0, var8 * 0.9 - var4 * 0.2, 0.35, var10 * 0.9 - var6 * 0.2, 0.25);
         var1.method_14199(new class_2392(class_2398.field_11218, var18), var12, var14, var16, 4, 0.05, 0.05, 0.05, 0.08);
         this.method_5783(class_3417.field_15197, 0.35F, 0.6F);
      }
   }

   public void requestSitPose(int pose) {
      this.requestedSitPose = pose >= 0 && pose < SIT_POSE_COUNT ? pose : -1;
      if (this.method_6172() && !this.method_37908().field_9236) {
         this.field_6011.method_12778(SIT_POSE, (byte)this.rollSitPose());
      }
   }

   public class_238 method_5830() {
      class_238 var1 = super.method_5830();
      if (FD.isNyx(this)) {
         var1 = FN.include(
            var1,
            this.method_23317(),
            this.method_23318(),
            this.method_23321(),
            this.field_6038,
            this.field_5971,
            this.field_5989,
            this.field_6014,
            this.field_6036,
            this.field_5969
         );
      }

      class_238 var2 = Gn.renderBounds(this);
      return var2 == null ? var1 : var1.method_991(var2);
   }

   public int getLapStart() {
      return (Integer)this.field_6011.method_12789(LAP_START);
   }

   private boolean canStandAt(class_2338 foot) {
      class_1937 var2 = this.method_37908();
      boolean var3 = !var2.method_8320(foot.method_10074()).method_26220(var2, foot.method_10074()).method_1110();
      boolean var4 = var2.method_8320(foot).method_26220(var2, foot).method_1110();
      boolean var5 = var2.method_8320(foot.method_10084()).method_26220(var2, foot.method_10084()).method_1110();
      return var3 && var4 && var5;
   }

   public void noteNightWatchEnemy() {
      if (this.nightWatchCount >= 0) {
         this.nightWatchCount++;
      }
   }

   public boolean isHeldStill() {
      return (Boolean)this.field_6011.method_12789(FROZEN);
   }

   public boolean fireRiderMissile(class_1657 rider) {
      return this.ride.fireMissile(rider);
   }

   public void enforceComplexAnimationStillness() {
      if (Float.isNaN(this.complexAnimYaw)) {
         this.complexAnimYaw = this.method_36454();
      }

      this.method_36456(this.complexAnimYaw);
      this.method_5636(this.complexAnimYaw);
      this.method_5847(this.complexAnimYaw);
      this.field_5982 = this.complexAnimYaw;
      this.field_6220 = this.complexAnimYaw;
   }

   public float bellyLiftBlocks(float partialTick) {
      if (GW.rigShown(this)) {
         return GW.lift(this, partialTick);
      } else if (this.getLapPhase() != 0) {
         return tP.liftBlocks(this, partialTick);
      } else {
         byte var2 = this.getWorkAnim();
         if (var2 != this.liftWork) {
            this.liftWork = var2;
            this.liftWorkAge = this.field_6012;
         }

         if (this.getChore() == 4 && isMopKneelWork(var2)) {
            float var6 = this.field_6012 - this.liftWorkAge + partialTick - movementBlendTicks(false);
            float var7 = var2 == 13 ? tp.kneelDown(var6) : (var2 == 14 ? tp.kneelUp(var6) : 1.0F);
            return tp.mopLift(this.rigId()) * var7;
         } else {
            byte var3 = (Byte)this.field_6011.method_12789(COMPLEX_ANIM);
            if (var3 != 7 && var3 != 8) {
               return 0.0F;
            } else {
               float var4 = Math.min(2.8F, Math.max(0.0F, (this.field_6012 - this.bellyStageStartAge + partialTick) / 20.0F));
               float var5 = var3 == 7 ? var4 : 2.8F - var4;
               return tR.liftBlocks(this.rigId(), var5);
            }
         }
      }
   }

   public void setLastSitKind(byte kind) {
      this.lastSitKind = kind;
   }

   public boolean usesSmoothTurning() {
      return true;
   }

   public class_243 getPattyAnchor() {
      return this.pattyAnchor;
   }

   private void tickDucking() {
      if (this.field_6012 % 2 == 0) {
         if (this.crawlTransTicks > 0) {
            this.crawlTransTicks -= 2;
         }

         this.syncDuckSpeed();
         if (this.isDucking()) {
            this.duckedTicks += 2;
         }

         boolean var1 = this.canDuck() && (this.needsDuckHere() || this.lowCeilingAhead());
         if (var1) {
            this.duckClearTicks = 0;
            if (!this.isDucking()) {
               this.duckedTicks = 0;
               this.setDucking(true);
            }
         } else if (this.isDucking()) {
            this.duckClearTicks += 2;
            if (!this.canDuck()) {
               if (this.hasFullHeadroom(this.method_23317(), this.method_23321())) {
                  this.setDucking(false);
               }
            } else {
               if (this.duckClearTicks >= 8 && this.duckedTicks >= 36 && this.hasFullHeadroom(this.method_23317(), this.method_23321())) {
                  this.setDucking(false);
               }
            }
         }
      }
   }

   public double lyingLift() {
      if ("bonfie_overhaul".equals(this.rigId())) {
         return 0.11875;
      } else {
         return "bunnysuit".equals(this.getStyle().getId()) ? 0.011875 : 0.0;
      }
   }

   private void setBedOccupied(class_2338 pos, class_2680 state, boolean occupied) {
      if ((Boolean)state.method_11654(class_2244.field_9968) != occupied) {
         this.method_37908().method_8652(pos, (class_2680)state.method_11657(class_2244.field_9968, occupied), 3);
      }
   }

   public void setAwaitingBoot(boolean value) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(AWAITING_BOOT, value);
         this.setSleeping(value);
         if (!value) {
            this.updateFaceFromMood();
         }
      }
   }

   public boolean isRepairReady() {
      return this.field_6012 >= this.repairReadyAge;
   }

   public void speakRoomLine(RoomStatus status) {
      if (status != null && status != RoomStatus.UNSET) {
         String var2 = ci.girlId(this);
         String[] var3 = new String[10];

         for (int var4 = 0; var4 < 10; var4++) {
            var3[var4] = status.id() + var2 + (var4 + 1);
         }

         this.speakAmbient(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","room/">(status.id()), var3, 3600);
      }
   }

   public void speakToOwner(class_2561 text, int minGapTicks, SpeechPriority priority, String tag) {
      if (!this.method_37908().field_9236) {
         if (this.chatEnabled) {
            if (this.field_6012 - this.lastSpeechTick >= minGapTicks) {
               if (this.method_35057() instanceof class_3222 var5) {
                  if (co.say(this, var5, text, priority, tag)) {
                     this.lastSpeechTick = this.field_6012;
                  }
               }
            }
         }
      }
   }

   public boolean isVoiceEnabled() {
      return this.voiceEnabled;
   }

   public void doubleMobDrops(class_1309 victim) {
      if ((this.hasLootModule() || this.hasUniversalModule()) && this.method_37908() instanceof class_3218 var2) {
         class_238 var9 = victim.method_5829().method_1014(1.5);

         for (class_1542 var5 : var2.method_8390(class_1542.class, var9, candidate -> candidate.method_5805() && candidate.field_6012 <= 1)) {
            class_1799 var6 = var5.method_6983().method_7972();
            if (!var6.method_7960()) {
               int var7 = this.hasLootModule() ? 1 : 0;
               if (this.hasUniversalModule()) {
                  var7 += this.method_6051().method_43048(4);
               }

               for (int var8 = 0; var8 < var7; var8++) {
                  var2.method_8649(new class_1542(var2, var5.method_23317(), var5.method_23318(), var5.method_23321(), var6.method_7972()));
               }
            }
         }
      }
   }

   public boolean resetSoftware() {
      if (this.getSoftware() == GirlSoftware.BASE) {
         return false;
      } else {
         this.field_6011.method_12778(LEGENDARY, false);
         tQ.syncAttributes(this);
         tQ.releaseExtraSlots(this);
         this.applySoftware(GirlSoftware.BASE);
         return true;
      }
   }

   public void setChargePos(class_2338 pos) {
      this.chargePos = pos;
      this.chargeWorld = this.method_37908().method_27983();
   }

   public Dg getAttention() {
      return this.attention;
   }

   public void setGazeEntity(class_1297 target) {
      int var2 = target == null ? 0 : target.method_5628();
      if ((Integer)this.field_6011.method_12789(GAZE_ENTITY) != var2) {
         this.field_6011.method_12778(GAZE_ENTITY, var2);
      }

      if (var2 != 0) {
         this.setGazePoint(null);
      }
   }

   public String sleepWalkLine() {
      return co.pick(this, "sleep_walk", this.sleepWalkPool());
   }

   public void finishDismantle(class_3222 player) {
      if (this.method_37908() instanceof class_3218 var2) {
         class_1792 var10 = this.dismantleEgg();

         for (class_3955 var5 : var2.method_8433().method_30027(class_3956.field_17545)) {
            if (var5.method_8110(var2.method_30349()).method_31574(var10)) {
               for (class_1856 var7 : var5.method_8117()) {
                  class_1799[] var8 = var7.method_8105();
                  if (var8.length != 0) {
                     class_1799 var9 = var8[0].method_7972();
                     var9.method_7939(1);
                     player.method_31548().method_7398(var9);
                  }
               }
               break;
            }
         }

         this.modules.returnContents(player);
         String var11 = this.dismantleChatLine();
         if (var11 != null) {
            player.method_7353(this.chatLine(class_2561.method_43471(var11)), false);
         }

         var2.method_14199(class_2398.field_11251, this.method_23317(), this.method_23323(0.6), this.method_23321(), 25, 0.3, 0.6, 0.3, 0.02);
         var2.method_43128(null, this.method_23317(), this.method_23318(), this.method_23321(), class_3417.field_19344, this.method_5634(), 1.0F, 0.7F);
         co.forget(this.method_5667());
         tE.forget(var2.method_8503(), this.method_5667());
         this.method_31472();
      }
   }

   public void setAffection(float value) {
      this.field_6011.method_12778(AFFECTION, value);
   }

   public int getBirthdayFestivity() {
      return (Integer)this.field_6011.method_12789(BIRTHDAY_FESTIVITY);
   }

   public void interruptNyxRideAction() {
      if (this.blocksNyxRideAction()) {
         boolean var1 = "nyx_breath_flight".equals(this.lastActionAnim) && ((xY)this).nyxFlight().active();
         if (!var1) {
            this.actionBusyUntilTick = 0L;
            this.lastActionAnim = null;
            this.lastActionAmbient = false;
         }

         AnimationController var2 = (AnimationController)this.getAnimatableInstanceCache()
            .getManagerForId(this.method_5628())
            .getAnimationControllers()
            .get("action");
         if (var2 instanceof FM var3) {
            var3.interruptIncompatible();
         }
      }
   }

   public boolean hasEscortSlowFall() {
      return (Boolean)this.field_6011.method_12789(ESCORT_SLOW_FALL);
   }

   public tw getDurabilityComponent() {
      return this.durability;
   }

   public void setBirthdayActive(boolean value) {
      this.field_6011.method_12778(BIRTHDAY_ACTIVE, value);
   }

   private void celebrateReunion() {
      this.triggerGiftWowFace(90);
      this.triggerWarmBlushFace(160);
   }

   public void turnToFace(class_1297 target) {
      if (target != null) {
         double var2 = target.method_23317() - this.method_23317();
         double var4 = target.method_23321() - this.method_23321();
         float var6 = (float)(class_3532.method_15349(var4, var2) * (180.0 / Math.PI)) - 90.0F;
         if (this.usesSmoothTurning()) {
            this.requestSmoothTurnYaw(var6, 8.0F, 40);
            this.method_5988().method_6226(target, 16.0F, this.method_5978());
         } else {
            this.method_36456(var6);
            this.field_5982 = var6;
            this.method_5636(var6);
            this.field_6220 = var6;
            this.method_5847(var6);
            this.field_6259 = var6;
            this.method_5988().method_6226(target, 360.0F, 360.0F);
         }
      }
   }

   public void setCarryTick(int value) {
      this.field_6011.method_12778(CARRY_TICK, value);
   }

   public boolean sayTo(class_1657 player, class_2561 text, SpeechPriority priority, String tag) {
      return co.say(this, player, text, priority, tag);
   }

   private static boolean isPupilThreat(class_1309 entity) {
      if (entity == null) {
         return false;
      } else {
         class_1299 var1 = entity.method_5864();
         return var1 == class_1299.field_38095 || var1 == class_1299.field_6116 || var1 == class_1299.field_6119 || var1 == class_1299.field_6147;
      }
   }

   protected void method_23733(@Nullable class_1309 adversary) {
      if (this.method_37908() instanceof class_3218 && !this.method_37908().field_9236) {
         for (class_1799 var3 : this.inventory.removeAllStoredItems()) {
            this.method_5775(var3);
         }
      }

      super.method_23733(adversary);
   }

   private void advanceSceneStage() {
      int[] var1 = this.sceneStageTicks(this.sceneNumber);
      int var2 = Math.max(var1.length, GX.stageCount(this.sceneGirl(), this.sceneNumber));
      if (this.sceneStage >= var2) {
         if (GX.closesWithFade(this.sceneGirl(), this.sceneNumber)) {
            this.beginSceneClosing();
         } else {
            this.endScene1();
         }
      } else {
         this.sceneStage++;
         this.sceneStageElapsed = 0;
         this.sceneAdvanceQueued = false;
         this.sceneFadeTicks = 0;
         this.complexAnimTicks = this.sceneStage <= var1.length ? var1[this.sceneStage - 1] : 1200;
         this.setComplexAnimation((byte)(this.sceneStage >= var1.length ? 4 : 3));

         for (GX var4 : this.sceneParts) {
            var4.setStage((byte)this.sceneStage);
         }
      }
   }

   public void scheduleContactSounds(class_3414 sound, float volume, float pitch, int... ticks) {
      this.contactSound = sound;
      this.contactSoundVolume = volume;
      this.contactSoundPitch = pitch;
      this.contactSoundTicks = ticks;
   }

   public boolean snackOwnsHead() {
      byte var1 = this.getHeldVisual();
      return var1 == 8 || var1 == 9 || tH.isHeld(var1) || tI.isHeld(var1);
   }

   private int dynamicSmileFrameFor(int ticksLeft) {
      int var2 = 100 - Math.max(0, ticksLeft);
      if (var2 < 20) {
         return 1 + var2 * 4 / 20;
      } else if (var2 < 80) {
         return 5;
      } else {
         int var3 = var2 - 20 - 60;
         if (var3 >= 20) {
            return 0;
         } else {
            int var4 = (var3 * 4 + 20 - 1) / 20;
            return 5 - var4;
         }
      }
   }

   public void setSleepWalkTarget(@Nullable class_2338 pos) {
      this.sleepWalkTarget = pos;
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(IN_CONTACT, pos != null || this.sleepHold);
      }
   }

   public void cancelAllTasks() {
      this.cancelAllTasks(true);
   }

   public static int lengthOf(String anim) {
      return ACTION_LENGTH_TICKS.getOrDefault(anim, 30);
   }

   public boolean method_5767() {
      return this.isDlcDormant() || super.method_5767();
   }

   public void setLapYaw(float yaw) {
      this.field_6011.method_12778(LAP_YAW, yaw);
   }

   public boolean isDancing() {
      return this.getDancing() != 0;
   }

   public boolean isBrokenDown() {
      return this.method_6181() && this.getDurability() <= 0;
   }

   public boolean isLyingInBed() {
      return (Boolean)this.field_6011.method_12789(LYING_IN_BED);
   }

   public void endNovelScene() {
      this.endNovelScene(null, this.method_36454());
   }

   public int healSecondsLeft() {
      return Math.max(0, (this.healReadyAge - this.field_6012) / 20);
   }

   public void setImmortal(boolean v) {
      this.immortal = v;
   }

   public Ab getModuleInventory() {
      return this.modules;
   }

   public void triggerSurpriseFace(int ticks) {
      this.surpriseFaceTicks = Math.max(this.surpriseFaceTicks, ticks);
      this.triggerPupilSurprise(Math.min(70, ticks));
      this.updateFaceFromMood();
   }

   public int controlledMissileCooldownLeft() {
      return this.weapons.controlCooldownLeft();
   }

   private int[] sceneStageTicks(int scene) {
      int[] var2 = this.defaultSceneStageTicks(scene);
      int var3 = this.getSceneLoopSteps(scene);
      if (var3 <= 0) {
         return var2;
      } else {
         byte var4 = this.sceneGirl();
         int var5 = 0;

         for (int var6 = 1; var6 <= var2.length; var6++) {
            if (GX.isTimedLoop(var4, scene, var6)) {
               var5 += var2[var6 - 1];
            }
         }

         if (var5 <= 0) {
            return var2;
         } else {
            double var16 = var3 * 15 * 20.0;
            int[] var8 = (int[])var2.clone();

            for (int var9 = 1; var9 <= var2.length; var9++) {
               if (GX.isTimedLoop(var4, scene, var9)) {
                  double var10 = var16 * var2[var9 - 1] / var5;
                  double var12 = GX.loopClipSeconds(var4, scene, var9) * 20.0;
                  if (var12 <= 0.0) {
                     var8[var9 - 1] = (int)Math.round(var10);
                  } else {
                     long var14 = Math.max(1L, Math.round(var10 / var12));
                     var8[var9 - 1] = (int)Math.ceil(var14 * var12 - 1.0E-6);
                  }
               }
            }

            return var8;
         }
      }
   }

   public Ae getTechIntervention() {
      return this.techIntervention;
   }

   public float modelScale() {
      return "bonfie_overhaul".equals(this.rigId()) ? 0.92F : 1.0F;
   }

   public void triggerKissFace(int ticks) {
      this.kissFaceTicks = Math.max(this.kissFaceTicks, ticks);
      this.triggerPhysicalBreath(ticks);
      this.updateFaceFromMood();
      this.triggerDynamicSmile();
   }

   public float getVoicePitch() {
      return 1.0F;
   }

   public void setMineTask(BonfieMineTask task) {
      this.work.setMineTask(task);
   }

   public void markMenuFocus(class_1657 player) {
      this.menuFocusUntil = this.field_6012 + 60;
      this.menuFocusPlayer = player.method_5667();
      if (!this.method_37908().field_9236) {
         MENU_FOCUS_BY_PLAYER.put(player.method_5667(), new ti(this.method_5667(), player.method_37908().method_8510() + 60L));
      }
   }

   public boolean canDuck() {
      return !this.method_24345() && !this.isLyingInBed() && !this.isHeldStill() && !this.method_6172() && !this.hasRider();
   }

   public void requestSmoothTurnToward(double x, double z, float maxStep) {
      double var6 = x - this.method_23317();
      double var8 = z - this.method_23321();
      if (!(var6 * var6 + var8 * var8 < 1.0E-4)) {
         float var10 = (float)(class_3532.method_15349(var8, var6) * (180.0 / Math.PI)) - 90.0F;
         this.requestSmoothTurnYaw(var10, maxStep, 3);
         this.method_5988().method_6230(x, this.method_23320(), z, 16.0F, this.method_5978());
      }
   }

   private void setFacePower(int power) {
      if (!this.method_37908().field_9236) {
         byte var2 = (byte)Math.max(0, Math.min(100, power));
         if ((Byte)this.field_6011.method_12789(FACE_POWER) != var2) {
            this.field_6011.method_12778(FACE_POWER, var2);
         }
      }
   }

   public void startLeaning(int ticks) {
      this.leaningTicks = Math.max(this.leaningTicks, ticks);
      this.method_5942().method_6340();
      this.requestAction("lean_side");
   }

   public void setOutfitColor(byte color) {
      this.field_6011.method_12778(OUTFIT_COLOR, color);
   }

   public float specialGiftAffection(SpecialGift value) {
      return this.relationship
         .routineAffection(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","special_">(value.name()), value.affection, 36000
         );
   }

   public void setAutonomous(boolean value) {
      this.field_6011.method_12778(AUTONOMOUS, value);
   }

   public boolean preludeSeen(int bit) {
      return (this.preludeSeen & bit) != 0;
   }

   private static String careLoop(String clip, String rig) {
      return !"ari".equals(rig) && !"siera".equals(rig) ? clip : clip + rig;
   }

   public void requestAction(String anim) {
      if (!this.blocksUnforcedAction(anim)) {
         this.startAction(anim);
      }
   }

   public boolean hasRangedWeapon() {
      return (Boolean)this.field_6011.method_12789(RANGED_WEAPON);
   }

   public boolean hasMelon() {
      return this.hasMelon;
   }

   public boolean method_5874(class_3218 world, class_1309 other) {
      boolean var3 = super.method_5874(world, other);
      byte var4;
      if (other.method_6063() >= 100.0F) {
         var4 = 50;
         this.remember(MemoryKind.BOSS);
      } else if (other instanceof class_1588) {
         var4 = 5;
      } else {
         var4 = 1;
      }

      int var5 = Math.min(5000, this.getStoredXp() + var4);
      this.field_6011.method_12778(STORED_XP, var5);
      return var3;
   }

   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      this.abilityState.write(nbt);
      tC.writeVersion(nbt);
      if (this.sceneNumber > 0 && isTransientSceneInvisibility(this.method_6112(class_1294.field_5905))) {
         nbt.method_10556("BonfieSceneHidden", true);
      }

      UUID var2 = this.method_6139();
      if (var2 != null) {
         nbt.method_25927("BonfieOwner", var2);
      }

      nbt.method_10567("BonfieMode", (byte)this.getMode().getId());
      nbt.method_10548("BonfieMood", this.getMood());
      nbt.method_10548("BonfieAffection", this.getAffection());
      nbt.method_10556("BonfieFrozen", this.isHeldStill() && !rV.playing(this) && !rC.playing(this) && !Bn.playing(this));
      nbt.method_10556("BonfieChatEnabled", this.chatEnabled);
      nbt.method_10556("BonfieVoiceOn", this.voiceEnabled);
      nbt.method_10556("BonfieDeepTalk", this.deepTalk);
      nbt.method_10556("BonfieAllowDisagreement", this.allowDisagreement);
      nbt.method_10556("BonfieAlwaysLookAtOwner", this.isAlwaysLookingAtOwner());
      if (!this.characterInstruction.isBlank()) {
         nbt.method_10582("BonfieCharacterInstruction", this.characterInstruction);
      }

      nbt.method_10567("BonfieDetectRadiusIdx", (byte)this.detectRadiusIdx);
      nbt.method_10567("BonfieFollowPolicy", (byte)this.getFollowPolicy().getId());
      nbt.method_10567("BonfieGatherTask", (byte)this.getGatherTask().getId());
      nbt.method_10556("BonfieAutonomous", this.isAutonomous());
      nbt.method_10556("BonfieDailyRoutine", this.isOnDailyRoutine());
      nbt.method_10569("BonfieDeathsSeen", this.playerDeathsSeen);
      nbt.method_10569("BonfieBaseBuilt", this.baseBuiltSeen);
      nbt.method_10569("BonfieBaseTier", this.baseTierSeen);
      this.work.writeNbt(nbt);
      this.freeWill.writeNbt(nbt);
      this.nightSleep.writeNbt(nbt);
      nbt.method_10567("BonfieSoftware", (byte)this.getSoftware().version());
      nbt.method_10556("BonfieLegendary", this.isLegendary());
      nbt.method_10567("BonfieLegendaryEffects", (byte)this.getLegendaryEffects());
      if (this.isAwaitingBoot()) {
         nbt.method_10556("BonfieAwaitingBoot", true);
      }

      this.softwareInstall.writeNbt(nbt);
      this.walkOrder.writeNbt(nbt);
      nbt.method_10567("BonfieEnergy", (byte)this.getEnergy());
      this.energy.writeNbt(nbt);
      nbt.method_10567("BonfieDurability", (byte)this.getDurability());
      this.durability.writeNbt(nbt);
      this.memory.writeNbt(nbt);
      this.wishes.writeNbt(nbt);
      this.facts.writeNbt(nbt);
      this.attention.writeNbt(nbt);
      this.thoughts.writeNbt(nbt);
      this.talkNotes.writeNbt(nbt);
      if (this.ownerLeftAt > 0L) {
         nbt.method_10544("BonfieOwnerLeftAt", this.ownerLeftAt);
      }

      if (this.dayPlanDay >= 0L) {
         nbt.method_10544("BonfieDayPlanDay", this.dayPlanDay);
         nbt.method_10582("BonfieDayPlan", this.dayPlanActivity);
      }

      this.relationship.writeNbt(nbt);
      this.profile.writeNbt(nbt);
      int var3 = 12000 - (this.field_6012 - this.moodReasonTick);
      if (var3 > 0 && this.moodReason != MoodReason.NONE) {
         nbt.method_10582("BonfieMoodReason", this.moodReason.getId());
         nbt.method_10569("BonfieMoodReasonLeft", var3);
      }

      nbt.method_10567("BonfieCareTask", (byte)this.getCareTask().getId());
      nbt.method_10556("BonfieChoresOff", !this.choresOnOwn());
      nbt.method_10567("BonfieChoreRequest", this.requestedChore);
      nbt.method_10567("BonfieWanderRange", (byte)this.getWanderRange().getId());
      nbt.method_10567("BonfieOutfitColor", this.getOutfitColor());
      nbt.method_10567("BonfieMakeupColor", this.getMakeupColor());
      nbt.method_10567("BonfieHairColor", this.getHairColor());
      if (this.homePos != null) {
         nbt.method_10569("HomeX", this.homePos.method_10263());
         nbt.method_10569("HomeY", this.homePos.method_10264());
         nbt.method_10569("HomeZ", this.homePos.method_10260());
         if (this.homeWorld != null) {
            nbt.method_10582("HomeWorld", this.homeWorld.method_29177().toString());
         }
      }

      if (this.chargePos != null) {
         nbt.method_10569("ChargeX", this.chargePos.method_10263());
         nbt.method_10569("ChargeY", this.chargePos.method_10264());
         nbt.method_10569("ChargeZ", this.chargePos.method_10260());
         if (this.chargeWorld != null) {
            nbt.method_10582("ChargeWorld", this.chargeWorld.method_29177().toString());
         }
      }

      nbt.method_10556("BonfieInvExpanded", this.inventory.isExpanded());
      nbt.method_10566("BonfieItems", this.inventory.writeNbt());
      this.inventory.writeExtraNbt(nbt);
      this.modules.writeNbt(nbt);
      nbt.method_10556("BonfieLyingInBed", this.isLyingInBed());
      nbt.method_10556("BonfieSleepingWithOwnerTonight", this.sleepingWithOwnerTonight);
      nbt.method_10556("BonfieInvulnToPlayers", this.invulnerableToPlayers);
      nbt.method_10556("BonfieHasGreeted", this.hasGreeted);
      nbt.method_10556("BonfieHasBeacon", this.hasBeacon);
      nbt.method_10556("BonfieHasMelon", this.hasMelon);
      nbt.method_10569("BonfieStoredXp", this.getStoredXp());
      nbt.method_10556("BonfieLootPickup", this.isLootPickup());
      nbt.method_10556("BonfieShield", this.hasShield);
      nbt.method_10556("BonfieAnvil", this.hasAnvil);
      nbt.method_10556("BonfieGlowHearts", this.hasGlowingHearts());
      nbt.method_10556("BonfieGlowEyes", this.hasGlowingEyes());
      nbt.method_10556("BonfieGlowEyes2", this.hasGlowingEyes());
      nbt.method_10556("BonfieEarLowered", this.isEarLowered());
      nbt.method_10567("PoppiFoldedEars", (byte)this.getFoldedEars());
      nbt.method_10556("BonfieLivsyWalk", this.isLivsyWalk());
      nbt.method_10569("BonfieFestiveHatColor", this.getFestiveHatColor());
      nbt.method_10556("BonfieFestiveHatHidden", this.isFestiveHatHidden());
      nbt.method_10556("BonfieEternalCompanion", this.isEternalCompanion());
      nbt.method_10582("BonfieStyle", GirlStyle.atIndex(this.getStyleIndex()).getId());
      nbt.method_10567("BonfieStyleVariant", (byte)this.getStyleVariant());
      nbt.method_10567("BonfieSceneLook", (byte)this.getSceneLook());
      nbt.method_10569("BonfieSceneLoops", (Integer)this.field_6011.method_12789(SCENE_LOOPS));
      nbt.method_10569("BonfiePreludeSeen", this.preludeSeen);
      nbt.method_10556("BonfieReactor", this.reactorUpgraded);
      nbt.method_10567("BonfieProtection", (byte)this.getProtection());
      nbt.method_10556("BonfieRangedWeapon", this.hasRangedWeapon());
      nbt.method_10556("BonfieSniperMode", this.isSniperMode());
      nbt.method_10567("BonfieForceShieldCharges", (byte)this.getForceShieldCharges());
      nbt.method_10569("BonfieForceShieldRecharge", this.forceShieldRechargeTicks);
      nbt.method_10556("BonfieForceShieldRearming", this.forceShieldRearming);
      this.electric.writeNbt(nbt);
      nbt.method_10556("BonfieCloseFollow", this.isCloseFollow());
      nbt.method_10569("BonfieTicksWithOwner", this.ticksWithOwner);
      if (this.lastOwnerVisibleTime != Long.MIN_VALUE) {
         nbt.method_10544("BonfieLastOwnerVisible", this.lastOwnerVisibleTime);
      }

      nbt.method_10556("BonfieFrostWalk", this.hasFrostWalk());
      nbt.method_10556("BonfieEscortSlowFall", this.hasEscortSlowFall());
      nbt.method_10569("BonfieTechFaults", this.getTechFaults());
      this.frostWalk.writeNbt(nbt);
      nbt.method_10556("BonfieAaMode", this.isAaMode());
      nbt.method_10556("BonfieAaMissileView", this.isAaMissileView());
      nbt.method_10556("BonfieMoodFrozen", this.moodDecayFrozen);
      nbt.method_10556("BonfieImmortal", this.immortal);
      nbt.method_10556("BonfieEnergyFrozen", this.energyDrainFrozen);
   }

   public String markerTiredLine() {
      return MARKER_TIRED_LINES[this.field_5974.method_43048(MARKER_TIRED_LINES.length)];
   }

   public class_2561 chatBody(class_2561 text) {
      return text.method_27661().method_27694(style -> style.method_10977(class_124.field_1068).method_10978(true).method_27704(CHAT_FONT));
   }

   public String[] personalGestures() {
      String[] var1 = new String[]{"bonfie_twirl", "bonfie_curtsy", "bonfie_reach_up", "bonfie_shy_sway", "bonfie_sparkle_jump", "hand_flex", "bunny_paws"};
      String[] var2 = tA.personal("bonfie");
      String[] var3 = Arrays.copyOf(var1, var1.length + var2.length);
      System.arraycopy(var2, 0, var3, var1.length, var2.length);
      return var3;
   }

   public String markerAttackLine() {
      return MARKER_ATTACK_LINES[this.field_5974.method_43048(MARKER_ATTACK_LINES.length)];
   }

   public boolean hasBrowBones() {
      return false;
   }

   public void beginAwakening() {
      this.awakeningTicks = 451;
   }

   public boolean isTreasureReady() {
      return this.field_6012 >= this.treasureReadyAge;
   }

   public void enforceStandStillness() {
      this.standStill.enforce();
   }

   public void activateForOwner(class_1657 player) {
      this.method_6173(true);
      this.method_6170(player);
      this.field_6189.method_6340();
      this.method_5980(null);
      this.setMode(BonfieMode.FOLLOW);
      this.remember(MemoryKind.FIRST_MEETING);
      this.beginAwakening();
      this.hasGreeted = true;
      this.setMood(90.0F);
      this.setAffection(20.0F);
      this.method_37908().method_8421(this, (byte)7);
      this.spawnHeartParticles();
      if (!this.method_37908().field_9236) {
         tE.update(this);
      }

      if (player instanceof class_3222 var2) {
         uk.issueInitial(this, var2);
      }
   }

   public void nextRideTrack(class_1657 rider) {
      this.ride.nextTrack(rider);
   }

   public boolean hasSitOnBlockRequest() {
      return this.sitOnBlockRequestTicks > 0;
   }

   public GK getPrelude() {
      return this.prelude;
   }

   public void stopDancing() {
      this.currentSong = null;
      this.danceSongTicks = 0;
      this.jukeboxDancing = false;
      this.danceTestHold = false;
      this.setDancing((byte)0);
   }

   public void sootheFromStorm() {
      if (this.isStormScared()) {
         this.calmDownFromStorm();
         this.stormSoothed = true;
      }
   }

   public void setLegendaryEffects(int effects) {
      this.field_6011.method_12778(LEGENDARY_EFFECTS, (byte)(effects & 7));
   }

   private void syncUniversalModuleAttributes() {
      boolean var1 = this.hasUniversalModule();
      this.syncUniversalAttribute(class_5134.field_23716, UNIVERSAL_MODULE_HEALTH_ID, "universal_module_health", 15.0, var1);
      this.syncUniversalAttribute(class_5134.field_23721, UNIVERSAL_MODULE_DAMAGE_ID, "universal_module_damage", 3.0, var1);
      if (this.method_6032() > this.method_6063()) {
         this.method_6033(this.method_6063());
      }
   }

   private void dismountFromBed() {
      class_2338 var1 = this.method_24515();

      for (class_2350 var3 : class_2353.field_11062) {
         for (int var4 = 0; var4 >= -1; var4--) {
            class_2338 var5 = var1.method_10093(var3).method_10086(var4);
            if (this.canStandAt(var5)) {
               this.method_5808(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5, this.method_36454(), 0.0F);
               this.method_18799(class_243.field_1353);
               return;
            }
         }
      }

      this.method_5808(var1.method_10263() + 0.5, var1.method_10264() + 1, var1.method_10260() + 0.5, this.method_36454(), 0.0F);
   }

   public static double movementPlaybackSpeed(boolean jump) {
      return jump ? 2.0 : 1.0;
   }

   public void setHeldVisual(byte held) {
      if ((Byte)this.field_6011.method_12789(HELD_VISUAL) != held) {
         this.field_6011.method_12778(HELD_VISUAL, held);
      }
   }

   public class_1799 getCookHeld() {
      return (class_1799)this.field_6011.method_12789(COOK_HELD);
   }

   protected String dismantleChatLine() {
      return null;
   }

   public boolean hasOtherMenuFocusFor(class_1657 player) {
      ti var2 = MENU_FOCUS_BY_PLAYER.get(player.method_5667());
      if (var2 == null) {
         return false;
      } else if (player.method_37908().method_8510() >= var2.until()) {
         MENU_FOCUS_BY_PLAYER.remove(player.method_5667());
         return false;
      } else {
         return !var2.girlId().equals(this.method_5667());
      }
   }

   public boolean installSoftware(GirlSoftware software) {
      if (software == null) {
         return false;
      } else if (software.version() <= this.getSoftware().version()) {
         return false;
      } else {
         this.applySoftware(software);
         return true;
      }
   }

   public boolean isLeaningOnBlock() {
      return this.leaningTicks > 0;
   }

   public BonfieDigTask getDigTask() {
      return this.work.getDigTask();
   }

   public void markChoreBusy(long untilWorldTime) {
      this.choreBusyUntil = untilWorldTime;
   }

   public boolean isReturningFromNovel() {
      return this.novelReturnTarget != null && !this.isInNovelScene();
   }

   public int method_5850() {
      return 24;
   }

   public boolean isAutonomous() {
      return (Boolean)this.field_6011.method_12789(AUTONOMOUS);
   }

   public void setHandHolding(int playerId, boolean joined) {
      this.field_6011.method_12778(HAND_HOLDER, playerId);
      this.field_6011.method_12778(HAND_JOINED, joined);
      if (playerId < 0 || joined) {
         this.field_6011.method_12778(HAND_INTRO, 0);
      }
   }

   public boolean isEternalCompanion() {
      return (Boolean)this.field_6011.method_12789(ETERNAL_COMPANION);
   }

   public boolean requestScene(int scene, class_1657 asker) {
      byte var3 = this.sceneGirl();
      if (var3 < 0) {
         return false;
      } else if (scene < 1 || scene > this.sceneCount()) {
         return false;
      } else if (!this.sceneUnlocked(scene)) {
         return false;
      } else if (this.isComplexAnimationPlaying()) {
         return false;
      } else if (!this.canStartComplexAnimation()) {
         return false;
      } else if (this.method_37908().field_9236) {
         return false;
      } else {
         this.sceneAsker = asker == null ? null : asker.method_5667();
         if (this.sceneAsker != null) {
            SCENE_VIEWERS.put(this.sceneAsker, this);
         }

         float var4 = asker == null ? this.method_36454() : this.yawToward(asker.method_23317(), asker.method_23321());
         byte[] var5 = !GX.hasPlayer(var3, scene) ? new byte[]{0} : new byte[]{0, 1, 2};

         for (byte var9 : var5) {
            GX var10 = (GX)tU.RUBIE_SCENE.method_5883(this.method_37908());
            if (var10 == null) {
               break;
            }

            var10.method_5808(this.method_23317(), this.method_23318(), this.method_23321(), var4, 0.0F);
            var10.setGirl(var3);
            var10.setLook(this.getSceneLook());
            var10.setStage((byte)1);
            var10.setScene(scene);
            var10.setOwnerId(asker == null ? -1 : asker.method_5628());
            var10.setPart(var9);
            if (this.method_37908().method_8649(var10)) {
               this.sceneParts.add(var10);
            }
         }

         if (this.sceneParts.isEmpty()) {
            return false;
         } else {
            this.sceneNumber = scene;
            this.sceneStage = 1;
            this.sceneClosing = false;
            this.sceneStageElapsed = 0;
            this.sceneFadeTicks = 0;
            this.sceneAdvanceQueued = false;
            this.complexAnimTicks = this.sceneStageTicks(scene)[0];
            this.setComplexAnimation((byte)2);
            this.complexAnimYaw = var4;
            this.enforceComplexAnimationStillness();
            this.method_5942().method_6340();
            this.hideForScene(true);
            if (asker instanceof class_3222 var11) {
               Ev.sendSceneBegin(var11, this.sceneParts.get(0).method_5628(), this.isSceneSkipTimed());
            }

            return true;
         }
      }
   }

   public class_5321<class_1937> getHomeWorld() {
      return this.homeWorld;
   }

   public byte lastSitKind() {
      return this.lastSitKind;
   }

   private void triggerPhysicalBreath(int ticks) {
      this.physicalBreathTicks = Math.max(this.physicalBreathTicks, Math.max(20, ticks));
   }

   public int getPattyStart() {
      return (Integer)this.field_6011.method_12789(PATTY_START);
   }

   public AG getTrip() {
      return this.trip;
   }

   protected String[] armorLinePool() {
      return ARMOR_LINES;
   }

   public int getHandIntroTicks() {
      return (Integer)this.field_6011.method_12789(HAND_INTRO);
   }

   private static RawAnimation cookAnimation(byte stage, String sfx) {
      return switch (stage) {
         case 1 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_take">(sfx));
         case 2 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_place_0">(sfx));
         case 3 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_place_1">(sfx));
         case 4 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_place_2">(sfx));
         case 5 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_mix">(sfx));
         case 6 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_lift">(sfx));
         case 7 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_furnace">(sfx));
         case 8 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_wait">(sfx));
         case 9 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_take_out">(sfx));
         case 10 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.cook_taste">(sfx));
         default -> null;
      };
   }

   private float yawToward(double x, double z) {
      return (float)(class_3532.method_15349(z - this.method_23321(), x - this.method_23317()) * (180.0 / Math.PI)) - 90.0F;
   }

   private void receiveGoldenCarrotGift(class_1657 player, class_1799 stack) {
      boolean var3 = this.isFavoriteFactoryGift(stack);
      this.carrotCooldownUntil = this.field_6012 + 600;
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.USEFUL), 50.0F);
      if (!this.startCarrotSnack(player, true)) {
         this.requestAction("gift_love");
         this.triggerGiftWowFace(180);
         this.triggerFlirtFace(240);
         this.sayTo(player, "bonfie.entity.127");
      }

      if (this.method_37908() instanceof class_3218 var4) {
         var4.method_14199(EW.CONTACT_HEART, this.method_23317(), this.method_23323(0.9), this.method_23321(), 16, 0.5, 0.5, 0.5, 0.04);
         var4.method_14199(EW.CONTACT_HEART, this.method_23317(), this.method_23323(0.7), this.method_23321(), 20, 0.5, 0.6, 0.5, 0.05);
      }

      this.method_5783(Hn.GIFT, 1.0F, 1.2F);
      if (var3) {
         BodyFactoryRuntime.favoriteGift(this);
      }
   }

   public boolean isSmoothTurnStepping() {
      return this.usesSmoothTurning() && !this.isSmoothTurnLocked() && this.getSmoothTurnDirection() != 0;
   }

   public void triggerCryFace(int ticks) {
      this.triggerSadFace(ticks);
      this.field_6011.method_12778(CRY_UNTIL, this.method_37908().method_8510() + ticks);
   }

   protected void setHasAnvil(boolean value) {
      this.hasAnvil = value;
   }

   private void igniteNearbyEnemies(class_1308 directTarget) {
      if (this.method_37908() instanceof class_3218 var2) {
         List var7 = var2.method_8390(class_1308.class, this.method_5829().method_1014(4.0), mob -> mob.method_5805() && mob instanceof class_1569);
         if (!var7.isEmpty()) {
            for (class_1308 var5 : var7) {
               var5.method_5639(9);
               boolean var6 = var5.method_5643(this.method_48923().method_48794(), 14.0F * this.legendaryMultiplier());
               if (var6 && !var5.method_5805() && var5 != directTarget) {
                  this.doubleMobDrops(var5);
               }

               var2.method_14199(class_2398.field_11240, var5.method_23317(), var5.method_23323(0.48), var5.method_23321(), 18, 0.32, 0.45, 0.32, 0.015);
               var2.method_14199(class_2398.field_22246, var5.method_23317(), var5.method_23323(0.48), var5.method_23321(), 5, 0.18, 0.25, 0.18, 0.005);
            }

            var2.method_14199(class_2398.field_11240, this.method_23317(), this.method_23323(0.52), this.method_23321(), 28, 0.85, 0.55, 0.85, 0.02);
            var2.method_43128(
               null,
               this.method_23317(),
               this.method_23318(),
               this.method_23321(),
               class_3417.field_15013,
               this.method_5634(),
               0.9F,
               0.85F + this.method_6051().method_43057() * 0.12F
            );
         }
      }
   }

   public boolean fireRiderBullet(class_1657 rider) {
      return this instanceof xY var2 && var2.getVariant() == CompanionVariant.SKELLIGA && this.hasRider()
         ? this.weapons.fireMountedSonic(rider)
         : this.ride.fireBullet(rider);
   }

   public static boolean knowsAction(String anim) {
      return ACTION_LENGTH_TICKS.containsKey(anim);
   }

   public boolean sayTo(class_1657 player, String key, SpeechPriority priority, String tag) {
      return this.sayTo(player, class_2561.method_43471(key), priority, tag);
   }

   public GirlEntity(class_1299<? extends class_1321> entityType, class_1937 world) {
      super(entityType, world);
      this.homeWorld = null;
      this.chargePos = null;
      this.chargeWorld = null;
      this.lastHurtMoodTick = -100;
      this.hasLyingBedPose = false;
      this.inventory = new tm(this);
      this.modules = new Ab();
      this.sleepingWithOwnerTonight = false;
      this.hasGreeted = false;
      this.hasBeacon = false;
      this.hasShield = false;
      this.hasAnvil = false;
      this.hasMelon = false;
      this.reactorUpgraded = false;
      this.frostWalk = new tz(this);
      this.techIntervention = new Ae(this);
      this.goldieAura = new yA(this);
      this.nightWatchCount = -1;
      this.standStill = new ud(this);
      this.directorHold = new sn(this);
      this.ride = new FU(this);
      this.abilityState = new up();
      this.music = new FB(this);
      this.weapons = new xs(this);
      this.electric = new xw(this);
      this.work = new AC(this);
      this.memory = new Dm(this);
      this.wishes = new KR(this);
      this.facts = new Dq(this);
      this.attention = new Dg(this);
      this.thoughts = new Dr(this);
      this.talkNotes = new Dh();
      this.ownerLeftAt = 0L;
      this.dayPlanDay = -1L;
      this.dayPlanActivity = "";
      this.attentionMemory = new uv(this);
      this.playerDeathsSeen = -1;
      this.baseBuiltSeen = -1;
      this.baseTierSeen = -1;
      this.relationship = new Fw(this);
      this.profile = new Fp(this);
      this.markerTargetUuid = null;
      this.markerParticleTick = 0;
      this.uniqueChecked = false;
      this.moodDecayFrozen = false;
      this.immortal = false;
      this.energyDrainFrozen = false;
      this.invulnerableToPlayers = false;
      this.flirtFaceTicks = 0;
      this.kissFaceTicks = 0;
      this.giftFaceTicks = 0;
      this.blushFaceTicks = 0;
      this.physicalBreathTicks = 0;
      this.nextBreathTick = 0;
      this.petFaceTicks = 0;
      this.winkFaceTicks = 0;
      this.angryFaceTicks = 0;
      this.surpriseFaceTicks = 0;
      this.fearFaceTicks = 0;
      this.thoughtFaceTicks = 0;
      this.sadFaceTicks = 0;
      this.squintFaceTicks = 0;
      this.eyeRollFaceTicks = 0;
      this.slyFaceTicks = 0;
      this.testFaceTicks = 0;
      this.leaningTicks = 0;
      this.lastGiftLine_FLOWER = -1;
      this.lastGiftLine_EMERALD = -1;
      this.lastGiftLine_DIAMOND = -1;
      this.lastGiftLine_NETHERITE = -1;
      this.wasOnGroundLastTick = true;
      this.lastActionAnim = "";
      this.lastActionTick = -1000L;
      this.actionBusyUntilTick = -1000L;
      this.embarrassedGesturePendingUntil = -1;
      this.nextEmbarrassedGestureRollTick = -1;
      this.nextAmbientGestureTick = -1000L;
      this.lastSpeechTick = -1000;
      this.lastInteractionTick = 0;
      this.menuFocusUntil = -1;
      this.menuFocusPlayer = null;
      this.directTouchUntil = -1;
      this.contactPhase = 0;
      this.contactAction = null;
      this.contactPlayer = null;
      this.contactReach = 1.0;
      this.contactTicks = 0;
      this.contactHoldTicks = 0;
      this.contactRepeatAnim = null;
      this.contactRepeatAt = -1;
      this.contactSound = null;
      this.contactSoundTicks = null;
      this.contactSoundVolume = 0.8F;
      this.contactSoundPitch = 1.35F;
      this.contactFace = null;
      this.contactFaceAt = -1;
      this.contactFaceTicks = 0;
      this.contactEvents = new ArrayList<>();
      this.contactPromptAt = -1;
      this.contactPromptOpen = false;
      this.sleepWalkTarget = null;
      this.sleepHold = false;
      this.contactSlowApproach = false;
      this.thighStrength = 1;
      this.thighPace = 1;
      this.pattyAnchor = class_243.field_1353;
      this.lastSitKind = -1;
      this.pendingInteractionPlayer = -1;
      this.autoSitTicks = 0;
      this.autoLieTicks = 0;
      this.repairReadyAge = 0;
      this.buffReadyAge = 0;
      this.healReadyAge = 0;
      this.waterReadyAge = 0;
      this.veilReadyAge = 0;
      this.applesReadyAge = 0;
      this.treasureReadyAge = 0;
      this.musicReadyAge = 0;
      this.oreSmeltReadyAge = 0;
      this.feedReadyAge = 0;
      this.gestureBag = new ArrayDeque<>();
      this.bunnyPawsAt = -3600L;
      this.awakeningTicks = 0;
      this.contactLineOverride = null;
      this.smoothTurnTarget = Float.NaN;
      this.smoothTurnMaxStep = 8.0F;
      this.smoothTurnTargetUntil = Integer.MIN_VALUE;
      this.detectRadiusIdx = 2;
      this.chatEnabled = true;
      this.energy = new ty(this);
      this.durability = new tw(this);
      this.voiceEnabled = true;
      this.deepTalk = false;
      this.characterInstruction = "";
      this.settlingInTicks = 1200;
      this.liftWork = 0;
      this.complexAnimYaw = Float.NaN;
      this.lastOwnerVisibleTime = Long.MIN_VALUE;
      this.sceneParts = new ArrayList<>(3);
      this.requestedChore = 0;
      this.choreGoalTickAge = -1073741824;
      this.trip = new AG(this);
      this.freeWill = new vv(this);
      this.nightSleep = new wq(this);
      this.walkOrder = new AB();
      this.sitBodyYaw = Float.NaN;
      this.moodReason = MoodReason.NONE;
      this.moodReasonTick = -12000;
      this.airKissHeartAt = -1;
      this.requestedSitPose = -1;
      this.sitOnBlockRequestTicks = 0;
      this.poseRequestUntil = -1;
      this.fexaLieRequestUntil = -1;
      this.shiverTimer = 0;
      this.coldTalkTimer = 0;
      this.idleVoiceTimer = 1200;
      this.staredTicks = 0;
      this.personalGestureTimer = 400;
      this.lastDamagedTick = -100000;
      this.stormTalkTimer = 0;
      this.stormEarTimer = 0;
      this.lastCarrotLine = -1;
      this.carrotSnackStart = -1;
      this.snack = new tH(this);
      this.tea = new tI(this);
      this.gestureCues = new tA(this);
      this.softwareInstall = new Ad(this);
      this.lastPetLine = -1;
      this.locoState = 0;
      this.idleStance = 0;
      this.locoPending = 0;
      this.locoPendingTicks = 0;
      this.field_6207 = new wU(this);
      this.method_6173(false);
   }

   public Ad getSoftwareInstall() {
      return this.softwareInstall;
   }

   public boolean isTalking() {
      boolean var1 = (Integer)this.field_6011.method_12789(TALK) > 0;
      return this.method_37908().field_9236 ? sq.talking(this, var1) : var1;
   }

   public void addToInventoryOrDrop(class_1799 stack) {
      if (!stack.method_7960()) {
         if (this.huntCookedFood()) {
            class_1792 var2 = RAW_TO_COOKED.get(stack.method_7909());
            if (var2 != null) {
               stack = new class_1799(var2, stack.method_7947());
            }
         }

         class_1799 var3 = this.inventory.method_5491(stack);
         if (!var3.method_7960()) {
            this.method_5775(var3);
         }
      }
   }

   private void triggerPupilSurprise(int ticks) {
      if (ticks > 0) {
         this.pupilSurpriseTicks = Math.max(this.pupilSurpriseTicks, ticks);
      }
   }

   public String getDayPlanActivity() {
      return this.dayPlanActivity;
   }

   public void startRepairCooldown(int ticks) {
      this.repairReadyAge = this.field_6012 + ticks;
   }

   private void applyBlushFace(int ticks) {
      float var2 = this.faceTemperament().blushGain();
      this.blushFaceTicks = Math.max(this.blushFaceTicks, Math.round(ticks * var2));
      this.setBlushLevel(Math.round(100.0F * Math.min(1.0F, var2)));
   }

   public wq getNightSleep() {
      return this.nightSleep;
   }

   private int pickLocomotion() {
      float var1 = this.field_42108.method_48566();
      double var2 = this.method_23317() - this.field_6014;
      double var4 = this.method_23321() - this.field_5969;
      boolean var6 = var2 * var2 + var4 * var4 > 4.0E-4;
      int var7 = this.locoState;

      var7 = switch (this.locoState) {
         case 1 -> {
            if (var1 > 0.75F) {
               yield 2;
            } else if (var1 < 0.06F && !var6) {
               yield 0;
            }
         }
         case 2 -> {
            if (var1 < 0.45F) {
               yield 1;
            }
         }
         default -> {
            if (var1 > 0.18F || var6) {
               yield 1;
            }
         }
      };

      if (var7 == this.locoState) {
         this.locoPendingTicks = 0;
         return this.locoState;
      } else {
         if (var7 != this.locoPending) {
            this.locoPending = var7;
            this.locoPendingTicks = 0;
         }

         if (++this.locoPendingTicks >= 3) {
            if (var7 == 0 && this.locoState != 0) {
               this.idleStance = this.method_6051().method_43048(3);
            }

            this.locoState = var7;
            this.locoPendingTicks = 0;
         }

         return this.locoState;
      }
   }

   public void faceBodyToward(double tx, double tz, float maxStep) {
      if (this.usesSmoothTurning()) {
         this.requestSmoothTurnToward(tx, tz, maxStep);
      } else {
         double var6 = tx - this.method_23317();
         double var8 = tz - this.method_23321();
         if (!(var6 * var6 + var8 * var8 < 1.0E-4)) {
            float var10 = (float)(class_3532.method_15349(var8, var6) * (180.0 / Math.PI)) - 90.0F;
            float var11 = class_3532.method_15393(var10 - this.field_6283);
            var11 = class_3532.method_15363(var11, -maxStep, maxStep);
            this.field_6283 = class_3532.method_15393(this.field_6283 + var11);
            this.field_6220 = this.field_6283;
         }
      }
   }

   public int getFestiveHatColor() {
      return (Integer)this.field_6011.method_12789(FESTIVE_HAT_COLOR);
   }

   private void receiveNetherStarGift(class_1657 player, class_1799 stack) {
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.RELIC), 30.0F);
      this.requestAction("gift_love");
      this.triggerGiftWowFace(180);
      this.triggerFlirtFace(240);
      this.sayTo(player, "bonfie.entity.148");
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 0.9F);
   }

   public void enforceSittingStillness() {
      boolean var1 = (this.method_24345() || this.method_6172()) && !this.isLyingInBed() && !this.inContactSequence() && !this.hasRider();
      if (!var1) {
         this.sitBodyYaw = Float.NaN;
      } else {
         if (Float.isNaN(this.sitBodyYaw)) {
            this.sitBodyYaw = this.field_6283;
         }

         this.field_6283 = this.sitBodyYaw;
         this.field_6220 = this.sitBodyYaw;
         this.method_36456(this.sitBodyYaw);
         this.field_5982 = this.sitBodyYaw;
      }
   }

   public BonfieSong[] songs() {
      return new BonfieSong[]{BonfieSong.SONG_1, BonfieSong.SONG_2, BonfieSong.SONG_3};
   }

   public int buffSecondsLeft() {
      return Math.max(0, (this.buffReadyAge - this.field_6012) / 20);
   }

   public String girlAssetId() {
      return "bonfie";
   }

   public long getElectricPulseEnd() {
      return (Long)this.field_6011.method_12789(ELECTRIC_PULSE_END);
   }

   public int getPlayerDeathsSeen() {
      return this.playerDeathsSeen;
   }

   public void setDetectRadiusIdx(int idx) {
      this.detectRadiusIdx = Math.floorMod(idx, DETECT_RADII.length);
      class_1324 var2 = this.method_5996(class_5134.field_23717);
      if (var2 != null) {
         var2.method_6192(this.getDetectRadius());
      }
   }

   public boolean hasGlowingEyes() {
      return (Boolean)this.field_6011.method_12789(GLOWING_EYES);
   }

   public boolean spawnsNaturally() {
      return false;
   }

   public void setDucking(boolean ducking) {
      if (ducking != this.isDucking()) {
         this.crawlTransTicks = 18;
         this.combatCrawlReadyAge = this.field_6012 + 18 + 2;
      }

      this.field_6011.method_12778(DUCKING, ducking);
      this.method_18382();
      this.method_5942().method_6356();
      this.syncDuckSpeed();
   }

   public boolean method_6153() {
      return this.ride.canJump();
   }

   public void clearWorkState() {
      this.setWorkAnim((byte)0);
      this.setHeldVisual((byte)0);
      this.setCookStage((byte)0);
      this.setCookHeld(class_1799.field_8037);
   }

   public boolean buffBoosted() {
      return false;
   }

   private static boolean isFreeForLegs(class_1937 world, class_2338 pos) {
      return world.method_8320(pos).method_26220(world, pos).method_1110();
   }

   public boolean hasLampEyes() {
      return false;
   }

   public String firstGreetingNodeIdPublic() {
      return this.firstGreetingNodeId();
   }

   public byte getNovelPose() {
      return (Byte)this.field_6011.method_12789(NOVEL_POSE);
   }

   public boolean isRunMouthActive() {
      return this.locoState == 2 && !this.usesLivsyWalk(2) && this.method_5642() == null;
   }

   public boolean isOreSmeltReady() {
      return this.field_6012 >= this.oreSmeltReadyAge;
   }

   public void speakToOwner(String key, int minGapTicks, SpeechPriority priority) {
      this.speakToOwner(class_2561.method_43471(key), minGapTicks, priority, null);
   }

   public void setStyleIndex(int value) {
      if (Gn.active(this) && value != this.getStyle().ordinal()) {
         Gn.requestStyleChange(this);
      } else {
         if (value != (Integer)this.field_6011.method_12789(STYLE)) {
            this.setStyleVariant(0);
         }

         this.field_6011.method_12778(STYLE, value);
      }
   }

   public boolean hasFastRocketsModule() {
      return this.modules.has(Ct.FAST_ROCKETS);
   }

   public boolean orderToRoom(BM room) {
      if (room == null) {
         return false;
      } else {
         class_2338 var2 = room.center();
         if (var2.method_10262(this.method_24515()) > 4096.0) {
            return false;
         } else {
            this.walkOrder.give(var2, AA.ROOM, room.label());
            this.setFrozen(false);
            return true;
         }
      }
   }

   public int feedSecondsLeft() {
      return Math.max(0, (this.feedReadyAge - this.field_6012) / 20);
   }

   public void method_6155(int height) {
      this.ride.chargeJump(height);
   }

   public boolean hasFlamethrowerModule() {
      return this.modules.has(Ct.FLAMETHROWER);
   }

   public double seatedHipDrop() {
      return 0.451;
   }

   public boolean isMoodDecayFrozen() {
      return this.moodDecayFrozen;
   }

   public boolean isFeedReady() {
      return this.field_6012 >= this.feedReadyAge;
   }

   public void setHandIntroTicks(int ticks) {
      this.field_6011.method_12778(HAND_INTRO, Math.max(0, ticks));
   }

   public int ticksSinceInteraction() {
      return this.field_6012 - this.lastInteractionTick;
   }

   public int getNightWatchCount() {
      return this.nightWatchCount;
   }

   public void setFaceEmotion(FaceEmotion emotion) {
      this.setFaceState((byte)emotion.ordinal());
   }

   public void markInteraction() {
      this.lastInteractionTick = this.field_6012;
      this.durability.onCare();
   }

   public void requestPunch() {
      String var1 = this.punchOverride();
      if (var1 != null) {
         this.actionBusyUntilTick = 0L;
         this.lastActionAnim = null;
         this.requestActionForced(var1);
      } else {
         String var2 = PUNCH_ANIMS[this.nextPunchAnim];
         this.nextPunchAnim = (this.nextPunchAnim + 1) % PUNCH_ANIMS.length;
         this.actionBusyUntilTick = 0L;
         this.lastActionAnim = null;
         this.requestAction(var2);
      }
   }

   public void scheduleContactFace(ContactGesture.Face face, int at, int ticks) {
      this.contactFace = face;
      this.contactFaceAt = at;
      this.contactFaceTicks = ticks;
   }

   public void setPattyState(byte state) {
      this.field_6011.method_12778(PATTY_STATE, state);
   }

   private void noticeOwnFocus() {
      if (this.getGazeEntityId() == 0) {
         class_1333 var1 = this.method_5988();
         if (!var1.method_38970()) {
            this.setGazePoint(null);
         } else {
            double var2 = var1.method_6225();
            double var4 = var1.method_6227();
            double var6 = var1.method_6228();
            class_1657 var8 = this.method_35057() instanceof class_1657 var9 ? var9 : null;
            if (var8 != null && var8.method_37908() == this.method_37908() && var8.method_5649(var2, var4, var6) < 6.25) {
               this.setGazePoint(null);
            } else {
               this.setGazePoint(class_2338.method_49637(var2, var4, var6));
            }
         }
      }
   }

   public void setBirthdayFestivity(int value) {
      this.field_6011.method_12778(BIRTHDAY_FESTIVITY, Math.max(0, Math.min(100, value)));
   }

   public void setCookHeld(class_1799 stack) {
      class_1799 var2 = (class_1799)this.field_6011.method_12789(COOK_HELD);
      if (!class_1799.method_7973(var2, stack)) {
         this.field_6011.method_12778(COOK_HELD, stack.method_7972());
      }
   }

   public void setEternalCompanion(boolean value) {
      this.field_6011.method_12778(ETERNAL_COMPANION, value);
   }

   public boolean isWaitingInPlace() {
      return this.waitingInPlace || this.field_6012 < this.rootedUntil;
   }

   public void triggerSadFace(int ticks) {
      this.sadFaceTicks = Math.max(this.sadFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public boolean hasGlowingHearts() {
      return (Boolean)this.field_6011.method_12789(GLOWING_HEARTS);
   }

   public byte pendingInteractionKind() {
      return this.pendingInteractionKind;
   }

   private void startDynamicSmile() {
      this.dynamicSmileQueued = false;
      this.dynamicSmileTicks = 100;
      this.setDynamicSmileFrame(this.dynamicSmileFrameFor(this.dynamicSmileTicks));
      this.armNextIdleSmile();
   }

   private boolean looksAtSun() {
      class_1937 var1 = this.method_37908();
      if (var1.method_8597().comp_642() && var1.method_8311(this.method_24515())) {
         class_243 var2 = this.method_5631(this.method_36455(), this.method_5791());
         return zV.sunInView(var1.method_8442(1.0F), var2);
      } else {
         return false;
      }
   }

   public void addTouchBlush() {
      float var1 = this.faceTemperament().blushGain();
      int var2 = Math.max(7, Math.round(15.0F * var1));
      this.setBlushLevel(Math.min(100, this.getBlushLevel() + var2));
      this.blushFaceTicks = Math.max(this.blushFaceTicks, Math.round(75.0F * var1));
      this.maybeQueueEmbarrassedGesture(0.2F * var1);
   }

   public void setMakeupColor(byte color) {
      this.field_6011.method_12778(MAKEUP_COLOR, color);
   }

   public void setAlwaysLookingAtOwner(boolean value) {
      this.field_6011.method_12778(ALWAYS_LOOK_AT_OWNER, value);
   }

   public void armContactRepeat(int promptAt) {
      this.contactPromptAt = promptAt;
      this.contactPromptOpen = false;
   }

   public boolean isEnergyDrainFrozen() {
      return this.energyDrainFrozen;
   }

   private void fireAction(String anim) {
      if (!"show_tongue".equals(anim)) {
         this.field_6011.method_12778(SHOW_TONGUE_UNTIL, 0L);
      }

      if ("wink".equals(anim)) {
         this.triggerWinkFace(lengthOf(anim));
      }

      if ("air_kiss".equals(anim)) {
         this.airKissHeartAt = this.field_6012 + 26;
      }

      if ("carrot_snack".equals(anim)) {
         if (this.carrotSnackStart < 0) {
            this.beginCarrotSnack();
         }
      } else {
         this.endCarrotSnack();
      }

      this.snack.onAction(anim);
      this.tea.onAction(anim);
      if (anim.startsWith("ear_twitch_") && !anim.endsWith("_head") && !isBonfieRig(this.rigId())) {
         anim = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_head">(anim);
      }

      this.gestureCues.onAction(anim);
      if ("bunny_paws".equals(anim)) {
         this.triggerDynamicSmile();
         this.bunnyPawsAt = this.field_6012;
      }

      if ("think_pose".equals(anim)) {
         this.triggerThoughtfulFace(lengthOf(anim));
      }

      if ("laugh".equals(anim)) {
         this.triggerGiftWowFace(lengthOf(anim));
      }

      if (this.isTangle()) {
         anim = zK.rename(anim);
      } else if ("bonfie_overhaul".equals(this.rigId())) {
         anim = zb.rename(anim);
      } else {
         String var2 = this.rigId();
         anim = tA.rigVariant(var2, anim);
         if ("ari".equals(var2)) {
            anim = xD.rename(anim);
         } else if ("siera".equals(var2)) {
            anim = zo.rename(anim);
         }
      }

      this.triggerAnim("action", anim);
   }

   public void setOwnerLeftAt(long millis) {
      this.ownerLeftAt = millis;
   }

   public boolean isFexa() {
      return this instanceof xY var1 && var1.getVariant() == CompanionVariant.FEXA;
   }

   @Nullable
   public th receiveNovelGift(class_3222 player) {
      if (this.method_6181() && this.method_6171(player) && this.isInNovelScene()) {
         class_1799 var2 = player.method_6047();
         th var3 = getGiftTier(var2);
         if (var3 == null) {
            return null;
         } else {
            this.receiveGift(player, var2, var3, false);
            return var3;
         }
      } else {
         return null;
      }
   }

   public boolean isContactApproaching() {
      return this.contactPhase == 1;
   }

   public byte getHairColor() {
      return (Byte)this.field_6011.method_12789(HAIR_COLOR);
   }

   public int getStyleIndex() {
      return (Integer)this.field_6011.method_12789(STYLE);
   }

   private void setDynamicSmileFrame(int frame) {
      byte var2 = (byte)Math.max(0, Math.min(5, frame));
      if ((Byte)this.field_6011.method_12789(DYNAMIC_SMILE) != var2) {
         this.field_6011.method_12778(DYNAMIC_SMILE, var2);
      }
   }

   public Optional<class_2338> getHomePos() {
      return Optional.ofNullable(this.homePos);
   }

   public boolean orderToCharge() {
      if (this.hasEndlessCharge()) {
         return false;
      } else if (this.getEnergy() >= 100) {
         return false;
      } else if (this.getEnergy() <= 0) {
         return false;
      } else if (!this.nightSleep.isBusy() && !this.hasRider()) {
         class_2338 var1 = this.chargeSpotHere();
         if (var1 == null || var1.method_10262(this.method_24515()) > 4096.0) {
            var1 = this.method_24515();
         }

         this.walkOrder.give(var1, AA.CHARGE, class_2561.method_43471("bonfie.order.charge_point"));
         this.setFrozen(false);
         return true;
      } else {
         return false;
      }
   }

   public int pendingInteractionPlayer() {
      return this.pendingInteractionPlayer;
   }

   public void triggerGiftWowFace(int ticks) {
      this.giftFaceTicks = Math.max(this.giftFaceTicks, ticks);
      this.triggerPupilSurprise(Math.min(70, ticks));
      this.updateFaceFromMood();
      this.triggerDynamicSmile();
   }

   public int getGazeEntityId() {
      return (Integer)this.field_6011.method_12789(GAZE_ENTITY);
   }

   public void setGatherTask(BonfieGatherTask task) {
      if (!this.method_37908().field_9236 && task != BonfieGatherTask.NONE && task != this.getGatherTask()) {
         this.getGatherSettings().beginTask(this.method_24515());
      }

      this.field_6011.method_12778(GATHER_TASK, (byte)task.getId());
      this.method_5942().method_6340();
   }

   public String[] rideLinePool() {
      return RIDE_LINES;
   }

   private void maybeQueueEmbarrassedGesture(float chance) {
      if (!this.method_37908().field_9236 && this.field_6012 >= this.nextEmbarrassedGestureRollTick && this.embarrassedGesturePendingUntil < this.field_6012) {
         this.nextEmbarrassedGestureRollTick = this.field_6012 + 240;
         if (!(this.field_5974.method_43057() >= Math.min(0.48F, chance))) {
            this.embarrassedGesturePendingUntil = this.field_6012 + 200;
            this.nextEmbarrassedGestureRollTick = this.field_6012 + 600;
         }
      }
   }

   public boolean canTakeFloorGesture() {
      if (!this.method_5805() || !this.method_6181()) {
         return false;
      } else if (this.hasRider() || this.isHeldStill() || this.method_6113()) {
         return false;
      } else if (this.isInNovelScene()) {
         return false;
      } else if (this.isLyingInBed() || this.inContactSequence()) {
         return false;
      } else {
         return !this.method_24345() && !this.method_6172() && !this.isStormScared() ? !this.method_5799() && this.method_24828() : false;
      }
   }

   public void setMoodReason(MoodReason reason) {
      if (reason != null && reason != MoodReason.NONE) {
         this.moodReason = reason;
         this.moodReasonTick = this.field_6012;
      }
   }

   public boolean prepareCombatPose() {
      return this.combatPoseRecovery().request();
   }

   public double riderGripLift() {
      return this.isCarryingInArms() && "bonfie_overhaul".equals(this.rigId()) ? 0.04600000083446503 : 0.0;
   }

   private void tickCarrotSnack() {
      if (this.carrotSnackStart >= 0) {
         int var1 = this.field_6012 - this.carrotSnackStart;
         if (var1 < 36 || var1 >= 204) {
            class_1657 var2 = this.carrotSnackPlayer == null ? null : this.method_37908().method_18470(this.carrotSnackPlayer);
            if (var2 != null) {
               this.method_5988().method_6226(var2, 30.0F, 30.0F);
            }
         }

         if (var1 == 26) {
            this.setHeldVisual((byte)(this.carrotSnackGold ? 9 : 8));
         }

         if (var1 == 34) {
            this.triggerThoughtfulFace(44);
         }

         if (var1 == 78) {
            this.triggerSurpriseFace(14);
            this.method_5783(class_3417.field_18063, 0.6F, 1.25F);
         }

         if (var1 > 107 && var1 < 178 && var1 != 134 && var1 != 160 && var1 >= this.carrotChewNext) {
            int var4 = var1 - (var1 >= 160 ? 160 : (var1 >= 134 ? 134 : 107));
            float var3 = Math.max(0.35F, 1.0F - var4 / 30.0F);
            this.method_5783(class_3417.field_20614, 0.32F * var3, 1.35F + this.method_6051().method_43057() * 0.3F);
            this.carrotChewNext = var1 + 5 + this.method_6051().method_43048(3);
         }

         if (var1 == 107 || var1 == 134 || var1 == 160) {
            this.method_5783(class_3417.field_20614, 0.8F, 1.15F + this.method_6051().method_43057() * 0.2F);
            this.method_5783(class_3417.field_18060, 0.7F, 1.3F + this.method_6051().method_43057() * 0.2F);
            this.carrotChewNext = var1 + 6;
            int var5 = var1 == 160 ? 178 : (var1 == 107 ? 134 : 160);
            this.extendTalking(Math.max(4, var5 - var1 - 4));
            this.triggerPetFace(var5 - var1);
            this.triggerWarmBlushFace(var5 - var1 + 10);
         }

         if (var1 == 197) {
            this.setHeldVisual((byte)0);
         }

         if (var1 == 197) {
            this.throwCarrotStub();
         }

         if (var1 == 204) {
            class_1657 var6 = this.carrotSnackPlayer == null ? null : this.method_37908().method_18470(this.carrotSnackPlayer);
            if (this.carrotSnackGold) {
               this.triggerGiftWowFace(120);
               this.triggerFlirtFace(200);
            } else {
               this.triggerFlirtFace(120);
            }

            if (var6 != null && var6.method_5858(this) < 576.0) {
               this.method_5988().method_6226(var6, 30.0F, 30.0F);
               this.sayTo(var6, this.carrotSnackGold ? "bonfie.entity.127" : this.nextCarrotLine());
            }

            this.spawnHeartParticles();
         }

         if (var1 >= 246) {
            this.endCarrotSnack();
         }
      }
   }

   private void noticeStare() {
      class_1657 var1 = this.method_35057() instanceof class_1657 var2 ? var2 : null;
      if (var1 != null && var1.method_37908() == this.method_37908()) {
         double var7 = this.method_5858(var1);
         boolean var4 = false;
         if (var7 < 36.0) {
            class_243 var5 = var1.method_5828(1.0F).method_1029();
            class_243 var6 = this.method_19538().method_1031(0.0, this.method_17682() * 0.75, 0.0).method_1020(var1.method_33571()).method_1029();
            var4 = var5.method_1026(var6) > 0.985;
         }

         if (var4) {
            this.staredTicks += 10;
            if (this.staredTicks >= 100) {
               this.staredTicks = 0;
               this.triggerStareBlushFace();
            }
         } else {
            this.staredTicks = Math.max(0, this.staredTicks - 20);
         }
      } else {
         this.staredTicks = Math.max(0, this.staredTicks - 20);
      }
   }

   public boolean cookBatchBoosted() {
      return false;
   }

   public boolean isLegendary() {
      return (Boolean)this.field_6011.method_12789(LEGENDARY);
   }

   public int displayedDurability() {
      return this.isBeyondRepair() ? 0 : this.getDurability();
   }

   public boolean silkTouchEnabled() {
      return false;
   }

   public byte getFishState() {
      return (Byte)this.field_6011.method_12789(FISH_STATE);
   }

   private void levelWithPlayer(class_3222 player) {
      class_2338 var2 = xq.standingSpotNear(this, player.method_24515());
      if (var2 != null) {
         this.method_5808(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5, this.method_36454(), this.method_36455());
      }
   }

   public void setCurrentSong(BonfieSong song) {
      this.currentSong = song;
      this.currentSongUntil = song == null ? 0L : this.method_37908().method_8510() + song.getLengthTicks();
   }

   public int getShownFestiveHatColor() {
      return this.isFestiveHatHidden() ? 0 : this.getFestiveHatColor();
   }

   private String nextCarrotLine() {
      int var1;
      if (CARROT_LINES.length <= 1) {
         var1 = 0;
      } else {
         do {
            var1 = this.method_6051().method_43048(CARROT_LINES.length);
         } while (var1 == this.lastCarrotLine);
      }

      this.lastCarrotLine = var1;
      return CARROT_LINES[var1];
   }

   public void setFrozen(boolean value) {
      boolean var2 = this.isHeldStill();
      this.field_6011.method_12778(FROZEN, value);
      if (!this.method_37908().field_9236) {
         if (value && !var2) {
            this.standStill.begin();
         } else if (!value && var2) {
            this.standStill.forget();
         }
      }
   }

   public boolean method_5863() {
      return !this.isDlcDormant() && super.method_5863();
   }

   private void tickModuleStates() {
      this.syncModuleState();
      this.syncSoftwareAttributes();
      if (!this.hasSniperModule() && (Boolean)this.field_6011.method_12789(SNIPER_MODE)) {
         this.setSniperMode(false);
      }

      if (!this.modules.has(Ct.FORCE_SHIELD)) {
         this.forceShieldRechargeTicks = 0;
         this.field_6011.method_12778(FORCE_SHIELD_RECHARGE_PROGRESS, (byte)0);
      } else if (this.getForceShieldCharges() >= 15) {
         this.forceShieldRechargeTicks = 0;
         this.field_6011.method_12778(FORCE_SHIELD_RECHARGE_PROGRESS, (byte)100);
      } else {
         if (++this.forceShieldRechargeTicks >= 400) {
            this.forceShieldRechargeTicks = 0;
            this.setForceShieldCharges(this.getForceShieldCharges() + 1);
            if (this.getForceShieldCharges() >= 10) {
               this.forceShieldRearming = false;
            }
         }

         this.field_6011.method_12778(FORCE_SHIELD_RECHARGE_PROGRESS, (byte)Math.min(100, this.forceShieldRechargeTicks * 100 / 400));
      }
   }

   public void clearContactSequence() {
      class_3222 var1 = this.method_37908().field_9236 ? null : this.getContactPlayer();
      boolean var2 = this.contactPromptOpen;
      this.contactPhase = 0;
      this.contactAction = null;
      this.contactPlayer = null;
      this.contactRepeatAnim = null;
      this.contactRepeatAt = -1;
      this.contactSound = null;
      this.contactSoundTicks = null;
      this.contactSoundVolume = 0.8F;
      this.contactSoundPitch = 1.35F;
      this.contactFace = null;
      this.contactFaceAt = -1;
      this.contactFaceTicks = 0;
      this.contactEvents.clear();
      this.contactPromptAt = -1;
      this.contactPromptOpen = false;
      this.contactSlowApproach = false;
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(IN_CONTACT, false);
      }

      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(SCENE_CLIP, (byte)0);
      }

      if (var1 != null && var2) {
         Ev.sendContactPrompt(var1, false);
      }
   }

   public byte getPattyState() {
      return (Byte)this.field_6011.method_12789(PATTY_STATE);
   }

   private FaceEmotion pickFaceEmotion() {
      FaceEmotion[] var1 = FaceEmotion.values();
      if (this.method_6113()) {
         return FaceEmotion.SLEEP;
      } else if (this.testFaceTicks > 0 && this.testFaceEmotion != null) {
         return this.testFaceEmotion;
      } else if (this.kissFaceTicks > 0) {
         return FaceEmotion.KISS;
      } else if (this.isStormScared()) {
         return FaceEmotion.FEAR;
      } else if (this.fearFaceTicks > 0) {
         return FaceEmotion.FEAR;
      } else if (this.petFaceTicks > 0) {
         return FaceEmotion.PET;
      } else if (this.giftFaceTicks > 0) {
         return FaceEmotion.LAUGH;
      } else if (this.winkFaceTicks > 0) {
         return FaceEmotion.WINK;
      } else if (this.slyFaceTicks > 0) {
         return FaceEmotion.SLY_GAZE;
      } else if (this.flirtFaceTicks > 0) {
         return FaceEmotion.FLIRT;
      } else if (this.eyeRollFaceTicks > 0) {
         return FaceEmotion.EYE_ROLL;
      } else if (this.angryFaceTicks > 0) {
         return FaceEmotion.ANGRY;
      } else if (this.squintFaceTicks > 0) {
         return FaceEmotion.SQUINT_STRONG;
      } else if (this.surpriseFaceTicks > 0) {
         return FaceEmotion.SURPRISE;
      } else if (this.thoughtFaceTicks > 0) {
         return FaceEmotion.THOUGHTFUL;
      } else if (this.sadFaceTicks > 0) {
         return FaceEmotion.SAD;
      } else if (Ed.isHappy(this)) {
         return FaceEmotion.HAPPY;
      } else {
         return Ed.isSad(this) ? FaceEmotion.SAD : var1[0];
      }
   }

   public void method_6179(boolean sitting) {
      boolean var2 = this.method_6172();
      super.method_6179(sitting);
      if (sitting && !var2 && !this.method_37908().field_9236) {
         this.field_6011.method_12778(SIT_POSE, (byte)this.rollSitPose());
      }
   }

   public void startBuffCooldown(int ticks) {
      this.buffReadyAge = this.field_6012 + ticks;
   }

   private void receivePet(class_1657 player, boolean inMenu) {
      if (this.field_6012 < this.petReadyTick) {
         player.method_7353(class_2561.method_43471("bonfie.msg.pet_cooldown").method_27692(class_124.field_1080), false);
      } else {
         this.petReadyTick = this.field_6012 + 60;
         Ht.play(this, Hp.HAIR_STROKE);
         float var3 = this.relationship.diminish("pet", 6.0F, 9600);
         Ed.onPositiveInteraction(this, var3);
         this.setMoodReason(MoodReason.PETTED);
         this.playGiggleSound();
         if (inMenu) {
            this.requestActionForced("nod_smile");
         } else {
            this.requestAction("pet");
         }

         this.triggerBlushFace(80);
         this.triggerPhysicalBreath(80);
         this.triggerDynamicSmile();
         String[] var4 = this.petLinePool();
         int var5;
         if (var4.length <= 1) {
            var5 = 0;
         } else {
            do {
               var5 = this.method_6051().method_43048(var4.length);
            } while (var5 == this.lastPetLine);
         }

         this.lastPetLine = var5;
         this.sayTo(player, var4[var5]);
         this.sootheFromStorm();
         this.spawnPetHeartParticle();
      }
   }

   public boolean isInvulnerableToPlayers() {
      return this.invulnerableToPlayers;
   }

   public boolean isMusicReady() {
      return this.field_6012 >= this.musicReadyAge;
   }

   public byte pendingInteraction() {
      return this.pendingInteraction;
   }

   public byte getLapMoment() {
      return (Byte)this.field_6011.method_12789(LAP_MOMENT);
   }

   private void receiveBeaconGift(class_1657 player, class_1799 stack) {
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      this.hasBeacon = true;
      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.RELIC), 25.0F);
      this.requestAction("gift_love");
      this.triggerGiftWowFace(160);
      this.sayTo(player, this.beaconGiftLine());
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
   }

   public boolean repairBoosted() {
      return this.hasAnvil;
   }

   public boolean isChoreBusy() {
      return this.getChore() != 0 || this.requestedChore != 0 || this.method_37908().method_8510() < this.choreBusyUntil;
   }

   public boolean isHandInHand() {
      return (Boolean)this.field_6011.method_12789(HAND_JOINED);
   }

   public boolean isCarryingInArms() {
      return this.carryTick() > 0;
   }

   public boolean allowsJealousy() {
      return true;
   }

   public void setNovelPose(byte pose) {
      this.field_6011.method_12778(NOVEL_POSE, pose);
   }

   private boolean startAction(String anim) {
      if (!this.actionPoseAllowed(anim)) {
         return false;
      } else {
         boolean var2 = this.isFlightBreath(anim);
         long var3 = this.field_6012;
         if (anim.equals(this.lastActionAnim)) {
            this.actionBusyUntilTick = var3 + lengthOf(anim) + ACTION_CLIENT_TAIL;
            this.lastActionTick = var3;
            this.fireAction(anim);
            return true;
         } else if (var3 >= this.actionBusyUntilTick || this.lastActionAmbient && this.isWorkBusy()) {
            boolean var5 = !NON_AMBIENT_ANIMS.contains(anim) && !tI.isClip(anim) && !yR.ability(anim);
            if (var5 && var3 < this.nextAmbientGestureTick) {
               return false;
            } else {
               boolean var6 = this.isWorkBusy();
               if (var5 && var6) {
                  return false;
               } else if (this.workBlocksAction(anim)) {
                  return false;
               } else {
                  anim = this.variantOf(anim);
                  if (var2) {
                     anim = "nyx_breath_flight";
                  }

                  this.lastActionAnim = anim;
                  this.lastActionAmbient = var5;
                  this.lastActionTick = var3;
                  this.actionBusyUntilTick = var3 + lengthOf(anim) + ACTION_CLIENT_TAIL;
                  if (var5) {
                     this.nextAmbientGestureTick = var3 + 400L;
                  }

                  this.fireAction(anim);
                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }

   public GirlStyle getStyle() {
      return GirlStyle.byIndex(this.getStyleIndex(), this.girlAssetId());
   }

   public void noteChoreGoalTick() {
      this.choreGoalTickAge = this.field_6012;
   }

   public void setPlayerDeathsSeen(int value) {
      this.playerDeathsSeen = value;
   }

   public void setLapStroke(int worldTime) {
      this.field_6011.method_12778(LAP_STROKE, worldTime);
   }

   public void fireBullet(class_1309 target) {
      this.weapons.fireBullet(target);
   }

   public boolean supportsShoulderRide() {
      return true;
   }

   private class_238 box(double x, double z, double height) {
      double var7 = this.method_5864().method_17685() / 2.0 - 0.02;
      double var9 = this.method_23318() + 0.51;
      return new class_238(x - var7, var9, z - var7, x + var7, this.method_23318() + height, z + var7);
   }

   public boolean method_5987() {
      return super.method_5987() || this.isDlcDormant();
   }

   public int getStoredXp() {
      return (Integer)this.field_6011.method_12789(STORED_XP);
   }

   public String touchLieRefusalKey() {
      if (this.isHeldStill()) {
         return "bonfie.touch.lie_refused.frozen";
      } else if (this.method_6113() || this.isLyingInBed()) {
         return "bonfie.touch.lie_refused.sleeping";
      } else if (this.method_24345() || this.method_6172()) {
         return "bonfie.touch.lie_refused.sitting";
      } else if (this.hasRider()) {
         return "bonfie.touch.lie_refused.rider";
      } else if (this.method_5968() != null || this.isStormScared()) {
         return "bonfie.touch.lie_refused.alarm";
      } else if (!this.method_24828()) {
         return "bonfie.touch.lie_refused.ground";
      } else {
         return !this.isComplexAnimationPlaying() && !this.isDancing() && this.getWorkAnim() == 0 && !this.inContactSequence() && !this.isInNovelScene()
            ? null
            : "bonfie.touch.lie_refused.busy";
      }
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(HAND_HOLDER, -1);
      this.field_6011.method_12784(HAND_JOINED, false);
      this.field_6011.method_12784(HAND_INTRO, 0);
      this.field_6011.method_12784(LAP_PLAYER, -1);
      this.field_6011.method_12784(LAP_PHASE, (byte)0);
      this.field_6011.method_12784(LAP_START, 0);
      this.field_6011.method_12784(LAP_YAW, 0.0F);
      this.field_6011.method_12784(LAP_STROKE, -1);
      this.field_6011.method_12784(LAP_STROKE_SPOT, (byte)0);
      this.field_6011.method_12784(LAP_MOMENT, (byte)0);
      this.field_6011.method_12784(LAP_MOMENT_START, -1);
      this.field_6011.method_12784(LAP_KIND, (byte)0);
      this.field_6011.method_12784(PATTY_PLAYER, -1);
      this.field_6011.method_12784(PATTY_STATE, (byte)0);
      this.field_6011.method_12784(PATTY_SEED, 0);
      this.field_6011.method_12784(PATTY_START, 0);
      this.field_6011.method_12784(PATTY_YAW, 0.0F);
      this.field_6011.method_12784(PATTY_GAME, (byte)0);
      this.field_6011.method_12784(COOK_STAGE, (byte)0);
      this.field_6011.method_12784(COOK_HELD, class_1799.field_8037);
      this.field_6011.method_12784(FISH_BOBBER, Optional.empty());
      this.field_6011.method_12784(FISH_STATE, (byte)0);
      this.field_6011.method_12784(FISH_CATCH, class_1799.field_8037);
      this.field_6011.method_12784(MODE, (byte)BonfieMode.FOLLOW.getId());
      this.field_6011.method_12784(MOOD, 80.0F);
      this.field_6011.method_12784(AFFECTION, 10.0F);
      this.field_6011.method_12784(FACE_STATE, (byte)0);
      this.field_6011.method_12784(FACE_BLUSH, (byte)0);
      this.field_6011.method_12784(PUPIL_DILATION, (byte)56);
      this.field_6011.method_12784(SMOOTH_TURN_DIRECTION, (byte)0);
      this.field_6011.method_12784(DYNAMIC_SMILE, (byte)0);
      this.field_6011.method_12784(GAZE_ENTITY, 0);
      this.field_6011.method_12784(GAZE_POS, Optional.empty());
      this.field_6011.method_12784(OWNER_GLANCE, false);
      this.field_6011.method_12784(ALWAYS_LOOK_AT_OWNER, false);
      this.field_6011.method_12784(FOLLOW_POLICY, (byte)BonfieFollowPolicy.HOSTILE_ONLY.getId());
      this.field_6011.method_12784(STORM_SCARED, false);
      this.field_6011.method_12784(LYING_IN_BED, false);
      this.field_6011.method_12784(LYING_POSE_YAW, 0.0F);
      this.field_6011.method_12784(GATHER_TASK, (byte)BonfieGatherTask.CHOP.getId());
      this.field_6011.method_12784(CARE_TASK, (byte)BonfieCareTask.ALL.getId());
      this.field_6011.method_12784(WANDER_RANGE, (byte)BonfieWanderRange.FAR.getId());
      this.field_6011.method_12784(HELD_VISUAL, (byte)0);
      this.field_6011.method_12784(STORED_XP, 0);
      this.field_6011.method_12784(LOOT_PICKUP, false);
      this.field_6011.method_12784(OUTFIT_COLOR, (byte)0);
      this.field_6011.method_12784(MAKEUP_COLOR, (byte)0);
      this.field_6011.method_12784(HAIR_COLOR, (byte)0);
      this.field_6011.method_12784(PROTECTION, (byte)0);
      this.field_6011.method_12784(RANGED_WEAPON, false);
      this.field_6011.method_12784(SNIPER_MODE, false);
      this.field_6011.method_12784(SNIPER_MODULE_INSTALLED, false);
      this.field_6011.method_12784(SOFTWARE_VERSION, (byte)GirlSoftware.BASE.version());
      this.field_6011.method_12784(SOFTWARE_INSTALL, (byte)-1);
      this.field_6011.method_12784(LEGENDARY, false);
      this.field_6011.method_12784(SHOW_TONGUE_UNTIL, 0L);
      this.field_6011.method_12784(CRY_UNTIL, 0L);
      this.field_6011.method_12784(LEGENDARY_EFFECTS, (byte)7);
      this.field_6011.method_12784(FACE_POWER, (byte)100);
      this.field_6011.method_12784(AWAITING_BOOT, false);
      this.field_6011.method_12784(FORCE_SHIELD_CHARGES, (byte)15);
      this.field_6011.method_12784(FORCE_SHIELD_FLASH_UNTIL, 0);
      this.field_6011.method_12784(FORCE_SHIELD_RECHARGE_PROGRESS, (byte)100);
      this.field_6011.method_12784(ELECTRIC_PULSE_START, 0L);
      this.field_6011.method_12784(ELECTRIC_PULSE_END, 0L);
      this.field_6011.method_12784(ELECTRIC_AEGIS_END, 0L);
      this.field_6011.method_12784(ELECTRIC_BOLT_TARGET, -1);
      this.field_6011.method_12784(ELECTRIC_BOLT_END, 0L);
      this.field_6011.method_12784(CLOSE_FOLLOW, false);
      this.field_6011.method_12784(GLOWING_HEARTS, false);
      this.field_6011.method_12784(GLOWING_EYES, false);
      this.field_6011.method_12784(LIVSY_WALK, false);
      this.field_6011.method_12784(STYLE, GirlStyle.DEFAULT.ordinal());
      this.field_6011.method_12784(STYLE_VARIANT, (byte)0);
      this.field_6011.method_12784(SCENE_LOOK, (byte)0);
      this.field_6011.method_12784(SCENE_LOOPS, 0);
      this.field_6011.method_12784(FROST_WALK, false);
      this.field_6011.method_12784(ESCORT_SLOW_FALL, true);
      this.field_6011.method_12784(TECH_FAULTS, 0);
      this.field_6011.method_12784(AA_MODE, false);
      this.field_6011.method_12784(AA_MISSILE_VIEW, false);
      this.field_6011.method_12784(DUCKING, false);
      this.field_6011.method_12784(RIDE_RUN, false);
      this.field_6011.method_12784(CARRY_TICK, 0);
      this.field_6011.method_12784(AUTONOMOUS, false);
      this.field_6011.method_12784(DAILY_ROUTINE, false);
      this.field_6011.method_12784(BIRTHDAY_ACTIVE, false);
      this.field_6011.method_12784(BIRTHDAY_FESTIVITY, 0);
      this.field_6011.method_12784(FESTIVE_HAT_COLOR, 0);
      this.field_6011.method_12784(FESTIVE_HAT_HIDDEN, false);
      this.field_6011.method_12784(ETERNAL_COMPANION, false);
      this.field_6011.method_12784(MARKER_POS, Optional.empty());
      this.field_6011.method_12784(MARKER_HOSTILE, false);
      this.field_6011.method_12784(EAR_LOWERED, false);
      this.field_6011.method_12784(POPPI_FOLDED_EARS, (byte)0);
      this.field_6011.method_12784(WORK_ANIM, (byte)0);
      this.field_6011.method_12784(CHORE, (byte)0);
      this.field_6011.method_12784(NOVEL_POSE, (byte)0);
      this.field_6011.method_12784(DANCING, (byte)0);
      this.field_6011.method_12784(DANCE_START, 0);
      this.field_6011.method_12784(COMPLEX_ANIM, (byte)0);
      this.field_6011.method_12784(SIT_POSE, (byte)0);
      this.field_6011.method_12784(FROZEN, false);
      this.field_6011.method_12784(SLEEPING, false);
      this.field_6011.method_12784(ENERGY, (byte)100);
      this.field_6011.method_12784(DURABILITY, (byte)100);
      this.field_6011.method_12784(IN_CONTACT, false);
      this.field_6011.method_12784(SCENE_CLIP, (byte)0);
      this.field_6011.method_12784(AUTHORED_REST, new class_2487());
      this.field_6011.method_12784(TALK, 0);
   }

   public boolean canTouchLie() {
      return true;
   }

   public static boolean opensMenuWith(class_1799 stack) {
      return !stack.method_7960() && (stack.method_7963() || stack.method_7942());
   }

   public void fireSniperShot(class_1309 target) {
      this.weapons.fireSniperShot(target);
   }

   public int getDanceStart() {
      return (Integer)this.field_6011.method_12789(DANCE_START);
   }

   public AD getMineSite() {
      return this.work.getMine();
   }

   private void tickMarker() {
      if (!this.getMarkerPos().isEmpty()) {
         if (this.isMarkerHostile()) {
            class_1309 var1 = this.method_5968();
            boolean var2 = var1 != null && var1.method_5805() && this.markerTargetUuid != null && var1.method_5667().equals(this.markerTargetUuid);
            if (!var2) {
               this.clearMarker();
               return;
            }

            this.field_6011.method_12778(MARKER_POS, Optional.of(var1.method_24515()));
         }

         if (this.method_37908() instanceof class_3218 var6 && ++this.markerParticleTick % 5 == 0) {
            class_2338 var8 = this.getMarkerPos().get();
            Vector3f var3 = this.isMarkerHostile() ? new Vector3f(1.0F, 0.15F, 0.15F) : new Vector3f(0.2F, 0.5F, 1.0F);
            class_2390 var4 = new class_2390(var3, 1.5F);

            for (int var5 = 0; var5 < 5; var5++) {
               var6.method_14199(var4, var8.method_10263() + 0.5, var8.method_10264() + 0.6 + var5 * 0.6, var8.method_10260() + 0.5, 1, 0.05, 0.05, 0.05, 0.0);
            }
         }
      }
   }

   public void releaseStandStillness() {
      this.standStill.forget();
   }

   private void tickDancing() {
      if (this.isDancing()) {
         if (!this.isDucking() && !this.hasRider() && !this.isLyingInBed() && !this.isHeldStill()) {
            this.method_5942().method_6340();
            this.method_36456(this.danceYaw);
            this.field_6283 = this.danceYaw;
            this.field_6241 = this.danceYaw;
            int var1 = rX.lengthTicks(this.getDancing()) * 1;
            int var2 = (int)this.method_37908().method_8510() - this.getDanceStart();
            boolean var3 = var1 > 0 && var2 > 0 && var2 % var1 == 0;
            if (this.danceSongTicks > 0) {
               this.danceSongTicks--;
            }

            if (this.danceSongTicks > 0) {
               if (var3 && !this.danceTestHold) {
                  this.beginDance(this.pickDance());
               }
            } else {
               if (var3 || var2 >= var1) {
                  this.stopDancing();
               }
            }
         } else {
            this.stopDancing();
         }
      }
   }

   private void enforceUniqueness() {
      if (this.method_37908() instanceof class_3218 var1) {
         boolean var9 = this.method_6139() != null;
         ArrayList var3 = new ArrayList();

         for (class_1297 var5 : var1.method_27909()) {
            if (var5 != this && var5.method_5805() && var5.method_5864() == this.method_5864() && var5 instanceof GirlEntity var6) {
               boolean var7 = var6.method_6139() != null;
               if (!var9 || var7) {
                  if (var9 != var7 || var6.method_5628() < this.method_5628()) {
                     if (var9 || !this.spawnsNaturally()) {
                        class_1657 var8 = var1.method_18460(this, 128.0);
                        if (var8 != null) {
                           var8.method_7353(
                              class_2561.method_43469("bonfie.msg.duplicate_girl", new Object[]{this.girlDisplayName()}).method_27692(class_124.field_1080),
                              false
                           );
                        }
                     }

                     tE.forget(var1.method_8503(), this.method_5667());
                     this.method_31472();
                     return;
                  }
               } else {
                  var3.add(var6);
               }
            }
         }

         for (GirlEntity var11 : var3) {
            tE.forget(var1.method_8503(), var11.method_5667());
            var11.method_31472();
         }
      }
   }

   @Nullable
   public class_243 getNovelTarget() {
      return this.novelTarget;
   }

   public void playTalkSound() {
      if (!this.isPoweredOff()) {
         float var1 = (0.95F + this.method_6051().method_43057() * 0.12F) * this.getVoicePitch();
         this.method_5783(Hn.TALK, 1.0F, var1);
      }
   }

   public void faceYawToward(float yaw, float maxStep) {
      if (!this.usesSmoothTurning()) {
         this.method_36456(yaw);
         this.method_5636(yaw);
         this.method_5847(yaw);
      } else {
         this.requestSmoothTurnYaw(yaw, maxStep, 30);
         double var3 = Math.toRadians(yaw + 90.0F);
         this.method_5988()
            .method_6230(this.method_23317() + Math.cos(var3), this.method_23320(), this.method_23321() + Math.sin(var3), 16.0F, this.method_5978());
      }
   }

   public boolean hasSniperModule() {
      return this.method_37908().field_9236 ? (Boolean)this.field_6011.method_12789(SNIPER_MODULE_INSTALLED) : this.modules.hasSniperModule();
   }

   public boolean refuseRepair(class_1657 player) {
      return false;
   }

   public class_1924 method_48926() {
      return this.method_37908();
   }

   public void triggerWinkFace(int ticks) {
      this.winkFaceTicks = Math.max(this.winkFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public void setSceneSkipTimed(boolean timed) {
      int var2 = (Integer)this.field_6011.method_12789(SCENE_LOOPS);
      this.field_6011.method_12778(SCENE_LOOPS, timed ? var2 | 16777216 : var2 & -16777217);
   }

   public void setWaitingInPlace(boolean waiting) {
      this.waitingInPlace = waiting;
      if (waiting) {
         this.method_5942().method_6340();
      }
   }

   private PlayState tangleLimb(AnimationState<GirlEntity> state, boolean doll) {
      if (this instanceof xY var3 && var3.getVariant() == CompanionVariant.TANGLE && (Byte)this.field_6011.method_12789(SCENE_CLIP) == 0) {
         AnimationController var4 = state.getController();
         if (var4.isPlayingTriggeredAnimation()) {
            QueuedAnimation var6 = var4.getCurrentAnimation();
            if (var6 != null && var6.animation().name().endsWith("arm_middle_finger")) {
               return PlayState.CONTINUE;
            } else {
               return zL.free(this) ? PlayState.CONTINUE : PlayState.STOP;
            }
         } else {
            String var5 = doll ? zL.dollClip(this) : zL.clip(this);
            return state.setAndContinue(RawAnimation.begin().thenLoop(var5));
         }
      } else {
         return PlayState.STOP;
      }
   }

   @Nullable
   public static th getGiftTier(class_1799 stack) {
      if (stack.method_7960()) {
         return null;
      } else {
         class_1792 var1 = stack.method_7909();
         if (var1 == class_1802.field_22020 || var1 == class_1802.field_22021) {
            return th.NETHERITE;
         } else if (var1 == class_1802.field_8477) {
            return th.DIAMOND;
         } else if (var1 == class_1802.field_8687) {
            return th.EMERALD;
         } else {
            return !stack.method_31573(class_3489.field_15543) && !stack.method_31573(class_3489.field_20344) ? null : th.FLOWER;
         }
      }
   }

   public void onModuleInstalled(class_3222 owner, Ct kind) {
      String var3 = switch (kind) {
         case SNIPER -> "module/sniper";
         case LOOT -> "module/loot";
         case FLAMETHROWER -> "module/flamethrower";
         case FAST_ROCKETS -> "module/fast_rockets";
         case FORCE_SHIELD -> "module/force_shield";
         case UNIVERSAL -> "module/universal";
      };
      this.sayTo(owner, co.pick(this, var3, this.moduleLinePool(kind)));
      this.triggerDynamicSmile();
      this.requestAction("nod_smile");
   }

   public void setGlowingEyes(boolean value) {
      this.field_6011.method_12778(GLOWING_EYES, value);
   }

   public byte thighPace() {
      return this.thighPace;
   }

   private String chatEmoji() {
      return chatEmojiFor(this.girlAssetId());
   }

   public boolean isAaMissileView() {
      return (Boolean)this.field_6011.method_12789(AA_MISSILE_VIEW);
   }

   public KR getWishes() {
      return this.wishes;
   }

   public void requestPose() {
      this.poseRequestUntil = this.field_6012 + 200;
   }

   public void riseFromBelly() {
      if (!this.method_37908().field_9236 && this.isBellyLying()) {
         this.complexAnimTicks = 56;
         this.setComplexAnimation((byte)8);
      }
   }

   public boolean huntCookedFood() {
      return false;
   }

   protected boolean tryVariantGift(class_1657 player, class_1799 stack) {
      return false;
   }

   public float getAffection() {
      return (Float)this.field_6011.method_12789(AFFECTION);
   }

   public String restyleHelpLine(String line) {
      return line;
   }

   public static int actionBlendTicks(boolean punch) {
      return punch ? 0 : 5;
   }

   public int getStyleVariant() {
      return (Byte)this.field_6011.method_12789(STYLE_VARIANT) & 0xFF;
   }

   public BonfieChopTask getChopTask() {
      return this.work.getChopTask();
   }

   public void setEnergy(int value) {
      if (this.hasEndlessCharge()) {
         value = 100;
      }

      this.field_6011.method_12778(ENERGY, (byte)class_3532.method_15340(value, 0, 100));
   }

   public void endAwakening() {
      this.awakeningTicks = 0;
   }

   public void setEarLowered(boolean lowered) {
      this.field_6011.method_12778(EAR_LOWERED, "bonfie".equals(this.girlAssetId()) && lowered);
   }

   public String rideMountKey() {
      return "bonfie.ride.mount.bonfie";
   }

   private boolean actionPoseAllowed(String anim) {
      if (anim == null) {
         return false;
      } else if (this.isDucking() || this.isCrawlTransitioning()) {
         return false;
      } else if (yR.personal(anim)
         && !anim.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(this.girlAssetId()))) {
         return false;
      } else {
         boolean var2 = this.isFlightBreath(anim);
         if (anim.startsWith("femmi_") && !"femmi".equals(this.girlAssetId())) {
            return false;
         } else if (anim.startsWith("makima_") && !"makima".equals(this.girlAssetId())) {
            return false;
         } else if (this.sceneBlocksAction(anim)) {
            return false;
         } else if (this.isInNovelScene()) {
            return false;
         } else if (this.isPoweredOff()) {
            return false;
         } else if (this.isHeldStill()) {
            return false;
         } else if (this.directorHold.isActive()) {
            return false;
         } else if (this.method_6113()) {
            return false;
         } else if (this.hasRider() && !var2) {
            return false;
         } else if (this.getHandHolderId() >= 0) {
            return false;
         } else if (this.getLapPhase() != 0) {
            return false;
         } else if (Fb.active(this)) {
            return false;
         } else if (this.getChore() != 0) {
            return false;
         } else if (this.cookScene) {
            return false;
         } else if (rV.playing(this)) {
            return false;
         } else if (rC.playing(this)) {
            return false;
         } else {
            return !this.method_24345() && !this.method_6172() && !this.isLyingInBed() && !this.isStormScared() ? !this.workBlocksAction(anim) : false;
         }
      }
   }

   public boolean hasCombatWorkPose() {
      return this.getWorkAnim() != 0 || this.getChore() != 0 || this.cookScene;
   }

   private void tickInventoryWaterSafety() {
      if (this.waterSafetyCooldown > 0) {
         this.waterSafetyCooldown--;
      }

      if (this.method_5809() && !this.method_5771() && this.waterSafetyCooldown <= 0) {
         if (this.inventory.consumeWaterLitre()) {
            this.waterSafetyCooldown = 100;
            this.method_5646();
            if (this.method_37908() instanceof class_3218 var1) {
               var1.method_14199(class_2398.field_11202, this.method_23317(), this.method_23323(0.55), this.method_23321(), 22, 0.45, 0.65, 0.45, 0.06);
               var1.method_43128(null, this.method_23317(), this.method_23318(), this.method_23321(), class_3417.field_14834, this.method_5634(), 0.75F, 1.2F);
            }
         }
      }
   }

   public Fp getProfile() {
      return this.profile;
   }

   public class_1799 getFishCatch() {
      return (class_1799)this.field_6011.method_12789(FISH_CATCH);
   }

   protected boolean peekVariantGift(class_1657 player, class_1799 stack) {
      return false;
   }

   public int fireControlledMissile(class_3222 owner) {
      return this.weapons.fireControlledMissile(owner);
   }

   private boolean tickPupilDanger() {
      class_1309 var1 = null;
      class_1309 var2 = this.method_5968();
      if (isPupilThreat(var2) && this.method_6057(var2)) {
         var1 = var2;
      } else if (this.field_6012 % 10 == 0) {
         var1 = this.nearestPupilThreat();
      }

      if (var1 != null) {
         if (this.pupilThreatId != var1.method_5628()) {
            this.pupilThreatId = var1.method_5628();
            this.triggerSurpriseFace(50);
         }

         this.pupilDangerTicks = 60;
      } else if (this.pupilDangerTicks > 0) {
         this.pupilDangerTicks--;
      } else {
         this.pupilThreatId = 0;
      }

      return this.pupilDangerTicks > 0;
   }

   public void setTechFaults(int mask) {
      this.field_6011.method_12778(TECH_FAULTS, mask & 4095);
   }

   public void setRideRunning(boolean value) {
      this.field_6011.method_12778(RIDE_RUN, value);
   }

   public boolean isApplesReady() {
      return this.field_6012 >= this.applesReadyAge;
   }

   public void setLivsyWalk(boolean value) {
      this.field_6011.method_12778(LIVSY_WALK, value);
   }

   public BonfieMineTask getMineTask() {
      return this.work.getMineTask();
   }

   public boolean isSettlingIn() {
      return this.settlingInTicks > 0;
   }

   public boolean hasShield() {
      return this.hasShield;
   }

   public String[] ownTouchLines(DirectTouchPart part, boolean squeezed) {
      return null;
   }

   public String[] chatterPool(String kind) {
      return null;
   }

   public class_2338 chargeSpotHere() {
      if (this.chargePos == null || this.chargeWorld != null && !this.chargeWorld.equals(this.method_37908().method_27983())) {
         class_2338 var1 = this.roomCentre(RoomStatus.BEDROOM);
         if (var1 != null) {
            return var1;
         } else {
            return this.isHomeInThisWorld() ? this.homePos : null;
         }
      } else {
         return this.chargePos;
      }
   }

   public boolean hasEyePatch() {
      return false;
   }

   public boolean isTrulyAggressive(class_1297 e) {
      if (!(e instanceof class_1569)) {
         return false;
      } else if (!(e instanceof class_5354 var2)) {
         return true;
      } else if (var2.method_29507() > 0) {
         return true;
      } else if (!(e instanceof class_1308 var3)) {
         return false;
      } else {
         class_1309 var4 = var3.method_5968();
         return var4 != null && (var4 == this || var4 == this.method_35057());
      }
   }

   public String punchOverride() {
      return null;
   }

   public int meleeCooldownTicks() {
      return 20;
   }

   private void syncSoftwareAttributes() {
      double var1 = this.getSoftware().bonusHealth();
      class_1324 var3 = this.method_5996(class_5134.field_23716);
      if (var3 != null) {
         class_1322 var4 = var3.method_6199(SOFTWARE_HEALTH_ID);
         if (var1 <= 0.0) {
            if (var4 != null) {
               var3.method_6200(SOFTWARE_HEALTH_ID);
            }
         } else if (var4 == null || var4.method_6186() != var1) {
            if (var4 != null) {
               var3.method_6200(SOFTWARE_HEALTH_ID);
            }

            var3.method_26837(new class_1322(SOFTWARE_HEALTH_ID, "software_health", var1, class_1323.field_6328));
         }

         if (this.method_6032() > this.method_6063()) {
            this.method_6033(this.method_6063());
         }
      }
   }

   public String[] missileLinePool() {
      return MISSILE_LINES;
   }

   public zW pupilReach() {
      return zW.DEFAULT;
   }

   public boolean blocksNyxRideAction() {
      return FD.isNyx(this) && !this.isCarryingInArms() && (this.hasRider() || ((xY)this).nyxFlight().active()) && !Gn.active(this) && !GW.active(this);
   }

   public void setStormScared(boolean value) {
      this.field_6011.method_12778(STORM_SCARED, value);
      if (value) {
         this.setMoodReason(MoodReason.SCARED);
      }
   }

   private void tickAirKissHeart() {
      if (this.airKissHeartAt >= 0) {
         int var1 = this.field_6012 - this.airKissHeartAt;
         if (var1 >= 0) {
            if (var1 > 8) {
               this.airKissHeartAt = -1;
            } else if (var1 % 4 == 0) {
               if (this.method_37908() instanceof class_3218 var2) {
                  double var19 = Math.toRadians(this.field_6283);
                  double var5 = -Math.sin(var19);
                  double var7 = Math.cos(var19);
                  class_1657 var9 = this.method_35057() instanceof class_1657 var10 && var10.method_5858(this) < 576.0 ? var10 : null;
                  if (var9 != null) {
                     double var20 = var9.method_23317() - this.method_23317();
                     double var12 = var9.method_23321() - this.method_23321();
                     double var14 = Math.max(0.001, Math.sqrt(var20 * var20 + var12 * var12));
                     var5 = var20 / var14;
                     var7 = var12 / var14;
                  }

                  double var21 = 0.35 + var1 * 0.12;
                  double var22 = this.method_23317() + var5 * var21;
                  double var23 = this.method_23318() + this.method_17682() * 0.7 + var1 * 0.03;
                  double var16 = this.method_23321() + var7 * var21;

                  for (int var18 = 0; var18 < 2; var18++) {
                     var2.method_14199(
                        EW.CONTACT_HEART,
                        var22 + (this.method_6051().method_43058() - 0.5) * 0.15,
                        var23 + var18 * 0.08,
                        var16 + (this.method_6051().method_43058() - 0.5) * 0.15,
                        0,
                        var5,
                        0.15,
                        var7,
                        0.035
                     );
                  }
               }
            }
         }
      }
   }

   public void setPattyAnchor(class_243 at) {
      this.pattyAnchor = at;
   }

   private boolean fitsDucked(double x, double z) {
      return this.method_37908().method_8587(this, this.box(x, z, 1.9F));
   }

   public boolean bunnyPawsReady() {
      return this.field_6012 - this.bunnyPawsAt >= 3600L && this.method_6051().method_43048(3) == 0;
   }

   protected void method_5627(class_1297 passenger) {
      super.method_5627(passenger);
      if (passenger instanceof class_1657) {
         this.interruptNyxRideAction();
      }
   }

   public void setHairColor(byte color) {
      this.field_6011.method_12778(HAIR_COLOR, color);
   }

   protected String beaconGiftLine() {
      return "bonfie.entity.34";
   }

   public void method_5980(class_1309 target) {
      if (target == null && !this.method_37908().field_9236 && this.getGazeEntityId() != 0) {
         this.clearGaze();
      }

      if (target == null || !this.isInNovelScene()) {
         if (target == null || !this.method_6113() || !this.nightSleep.isForcedCharge() && target == this.method_6065()) {
            if (!(target instanceof GirlEntity)) {
               if (target == null || !isAquatic(target)) {
                  if (target instanceof Je && "bonfie".equals(ci.girlId(this))) {
                     if (!this.method_37908().field_9236) {
                        Ix.rabbitRefused(this);
                     }
                  } else if (target == null || !this.hasRider()) {
                     if (target == null || !this.isInPairScene() || this.getHandHolderId() >= 0 || target == this.method_6065()) {
                        class_1309 var2 = this.method_5968();
                        super.method_5980(target);
                        if (!this.method_37908().field_9236 && target != null && target != var2) {
                           if (this.durability.onBossTarget(target)) {
                              this.triggerSurpriseFace(70);
                           }

                           this.setGazeEntity(target);
                           this.noteNightWatchEnemy();
                           this.commentOnTarget(target);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void speakToOwner(class_2561 text, int minGapTicks) {
      this.speakToOwner(text, minGapTicks, SpeechPriority.WORK, null);
   }

   public FaceEmotion getFaceEmotion() {
      FaceEmotion var1 = FaceEmotion.byIndex(this.getFaceState());
      return this.method_37908().field_9236 ? sq.emotion(this, var1) : var1;
   }

   public MoodReason getMoodReason() {
      return this.field_6012 - this.moodReasonTick > 12000 ? MoodReason.NONE : this.moodReason;
   }

   public String chargeOrderRefusalKey() {
      if (this.getEnergy() >= 100) {
         return "bonfie.order.charge_full";
      } else if (this.method_6113() || this.nightSleep.isBusy() || this.getEnergy() <= 0) {
         return "bonfie.order.charge_already";
      } else {
         return this.hasRider() ? "bonfie.order.charge_rider" : "bonfie.order.charge_refused";
      }
   }

   protected class_1330 method_5963() {
      return new wT(this);
   }

   public boolean startComplexAnimation(int ticks) {
      if (!this.canStartComplexAnimation()) {
         return false;
      } else {
         this.complexAnimTicks = Math.max(this.complexAnimTicks, Math.max(340, ticks));
         this.setComplexAnimation((byte)1);
         this.complexAnimYaw = this.method_36454();
         this.enforceComplexAnimationStillness();
         this.method_5942().method_6340();
         return true;
      }
   }

   public void requestFexaLie() {
      this.fexaLieRequestUntil = this.field_6012 + 200;
   }

   public void requestJoinGreeting() {
      if (this.isBaseBonfie()) {
         this.requestActionForced("join_greeting");
      }
   }

   public int pendingInteractionUntil() {
      return this.pendingInteractionUntil;
   }

   protected class_3414 method_6011(class_1282 source) {
      return Hn.HURT;
   }

   public long getDayPlanDay() {
      return this.dayPlanDay;
   }

   public boolean isHealReady() {
      return this.field_6012 >= this.healReadyAge;
   }

   public up abilityState() {
      return this.abilityState;
   }

   public class_2561 chatPrefixText() {
      return class_2561.method_43470("[")
         .method_10852(class_2561.method_43470(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002"," ">(this.chatEmoji())))
         .method_10852(this.girlDisplayName())
         .method_27693("] ")
         .method_27694(style -> style.method_27703(this.chatTextColor()).method_10982(true).method_27704(CHAT_FONT));
   }

   public boolean isMenuFocused() {
      return this.field_6012 < this.menuFocusUntil;
   }

   public byte getCookStage() {
      return (Byte)this.field_6011.method_12789(COOK_STAGE);
   }

   public boolean isInPairScene() {
      return this.inContactSequence() || this.getHandHolderId() >= 0 || tP.active(this) || Fb.active(this) || Gn.active(this) || GW.active(this);
   }

   public void startOreSmeltCooldown(int ticks) {
      this.oreSmeltReadyAge = this.field_6012 + ticks;
   }

   private void tickDynamicSmile() {
      if (this.method_6113()) {
         this.dynamicSmileQueued = false;
         this.dynamicSmileTicks = 0;
         this.setDynamicSmileFrame(0);
      } else if (this.dynamicSmileTicks > 0) {
         if (!this.isTalking() && this.getFaceEmotion() != FaceEmotion.KISS) {
            this.dynamicSmileTicks--;
            this.setDynamicSmileFrame(this.dynamicSmileFrameFor(this.dynamicSmileTicks));
         }
      } else if (this.dynamicSmileQueued && !this.isTalking() && this.getFaceEmotion() != FaceEmotion.KISS) {
         this.startDynamicSmile();
      } else {
         if (this.nextIdleSmileTick == 0) {
            this.armNextIdleSmile();
         }

         if (this.field_6012 >= this.nextIdleSmileTick) {
            this.armNextIdleSmile();
            if (this.isCalmForIdleSmile()) {
               this.triggerDynamicSmile();
            }
         }
      }
   }

   public boolean isContactSlowApproach() {
      return this.contactSlowApproach;
   }

   public void triggerFearFace(int ticks) {
      this.fearFaceTicks = Math.max(this.fearFaceTicks, ticks);
      this.triggerPupilSurprise(Math.min(70, ticks));
      this.updateFaceFromMood();
   }

   public boolean canWatchNearbyOwner() {
      BonfieMode var1 = this.getMode();
      if (var1 != BonfieMode.FOLLOW && var1 != BonfieMode.WANDER && var1 != BonfieMode.REST) {
         return false;
      } else if (this.method_5968() == null
         && !this.isActionPlaying()
         && !this.inContactSequence()
         && !this.isLyingInBed()
         && !this.method_6113()
         && !this.isHeldStill()
         && !this.isAwaitingBoot()
         && !this.hasRider()) {
         class_1309 var2 = this.method_35057();
         return var2 != null && var2.method_5805() && var2.method_37908() == this.method_37908() && this.method_5858(var2) <= 64.0 && this.method_6057(var2);
      } else {
         return false;
      }
   }

   @Nullable
   public String getContactAction() {
      return this.contactAction;
   }

   public boolean ownsSong(BonfieSong song) {
      for (BonfieSong var5 : this.songs()) {
         if (var5 == song) {
            return true;
         }
      }

      return false;
   }

   public void setChopTask(BonfieChopTask task) {
      this.work.setChopTask(task);
   }

   public void method_5650(class_5529 reason) {
      tL.stop(this);
      this.goldieAura.release();
      if (!this.method_37908().field_9236) {
         for (class_4135 var3 : this.field_6201.method_35115()) {
            if (var3.method_19058() instanceof uX var4) {
               var4.abandon();
            }
         }
      }

      super.method_5650(reason);
   }

   public void fireMissileVolley(class_1309 primary) {
      this.weapons.fireMissileVolley(primary);
   }

   public boolean isWanderLife() {
      BonfieMode var1 = this.getMode();
      return var1 == BonfieMode.WANDER || var1 == BonfieMode.REST;
   }

   public ty getEnergyComponent() {
      return this.energy;
   }

   public void requestSitOnBlock() {
      this.sitOnBlockRequestTicks = 800;
   }

   public int treasureMinutesLeft() {
      return Math.max(0, (this.treasureReadyAge - this.field_6012) / 20 / 60);
   }

   public void setLap(int playerId, byte phase) {
      this.field_6011.method_12778(LAP_PLAYER, playerId);
      this.field_6011.method_12778(LAP_PHASE, phase);
      this.field_6011.method_12778(LAP_START, (int)this.method_37908().method_8510());
      if (phase != 4) {
         this.squishHeldUntil = 0;
      }

      if (phase == 0) {
         this.field_6011.method_12778(LAP_STROKE, -1);
         this.field_6011.method_12778(LAP_MOMENT, (byte)0);
         this.nextLapMoment = 0;
      }
   }

   @Nullable
   public class_1657 getMenuFocusPlayer() {
      return this.isMenuFocused() && this.menuFocusPlayer != null ? this.method_37908().method_18470(this.menuFocusPlayer) : null;
   }

   private byte pickDance() {
      int[] var1 = rY.of(this.girlAssetId()).dances();
      byte var2 = this.getDancing();
      byte var3 = (byte)var1[this.method_6051().method_43048(var1.length)];

      for (int var4 = 0; var3 == var2 && var1.length > 1 && var4 < 8; var4++) {
         var3 = (byte)var1[this.method_6051().method_43048(var1.length)];
      }

      return var3;
   }

   public boolean hasChargePos() {
      return this.chargePos != null;
   }

   public boolean hasEyelids() {
      return true;
   }

   private void receiveArmorGift(class_1657 player, class_1799 stack, int percent) {
      if (this.getProtection() >= 100) {
         this.sayTo(player, class_2561.method_43469("bonfie.msg.armor_max", new Object[]{100}));
      } else {
         int var4 = this.getProtection();
         this.setProtection(var4 + percent);
         if (!player.method_31549().field_7477) {
            stack.method_7934(1);
         }

         Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.USEFUL), 4.0F);
         this.requestAction("nod_smile");
         this.method_5783(class_3417.field_14559, 0.6F, 1.4F);
         String[] var5 = this.armorLinePool();
         this.sayTo(
            player,
            class_2561.method_43469(
               "bonfie.msg.armor_gain", new Object[]{class_2561.method_43471(var5[this.field_5974.method_43048(var5.length)]), var4, this.getProtection()}
            )
         );
      }
   }

   public void setMood(float value) {
      this.field_6011.method_12778(MOOD, value);
      this.updateFaceFromMood();
   }

   public boolean isDlcDormant() {
      return this instanceof xY var1 && !var1.getVariant().isAvailable();
   }

   public static class_5133 createBonfieAttributes() {
      return class_1321.method_26828()
         .method_26868(class_5134.field_23716, 100.0)
         .method_26868(class_5134.field_23724, 15.0)
         .method_26868(class_5134.field_23721, 15.0)
         .method_26868(class_5134.field_23719, 0.32)
         .method_26868(class_5134.field_23717, 48.0)
         .method_26868(class_5134.field_23718, 1.0);
   }

   public int getTalkTicksLeft() {
      return this.talkTicksLeft;
   }

   private void tickPoweredOff() {
      if (!this.poweredOffPoseLocked) {
         this.poweredOffPoseLocked = true;
         this.poweredOffYaw = this.method_36454();
         this.poweredOffPitch = this.method_36455();
      }

      this.method_5942().method_6340();
      this.method_18800(0.0, this.method_18798().field_1351, 0.0);
      this.method_36456(this.poweredOffYaw);
      this.method_36457(this.poweredOffPitch);
      this.method_5636(this.poweredOffYaw);
      this.method_5847(this.poweredOffYaw);
      this.nightSleep.tick();
      this.energy.tick();
      if (this.energy.isDrained() && !this.nightSleep.isForcedCharge() && this.nightSleep.canBeginForcedCharge()) {
         this.nightSleep.beginForcedCharge(12000);
      }

      if (!this.isPoweredOff() || this.field_6012 % 20 == 0 || this.energy.isDrained()) {
         BodyFactoryRuntime.syncGirl(this);
      }
   }

   public boolean isDeepTalk() {
      return this.deepTalk;
   }

   public String playIdleGesture() {
      String var1 = this.peekIdleGesture();
      if (var1 != null && this.startAction(var1)) {
         this.gestureBag.remove(var1);
         return var1;
      } else {
         return null;
      }
   }

   public void setEscortSlowFall(boolean value) {
      this.field_6011.method_12778(ESCORT_SLOW_FALL, value);
   }

   public void method_5749(class_2487 nbt) {
      nbt = tC.prepareRead(nbt);
      UUID var2 = this.readSavedOwner(nbt);
      super.method_5749(nbt);
      this.abilityState.read(nbt);
      class_1293 var3 = this.method_6112(class_1294.field_5905);
      if (nbt.method_10577("BonfieSceneHidden") || isTransientSceneInvisibility(var3)) {
         this.hideForScene(false);
      }

      class_1324 var4 = this.method_5996(class_5134.field_23718);
      if (var4 != null) {
         var4.method_6192(1.0);
      }

      if (var2 == null && this.method_5682() != null) {
         var2 = tE.ownerOf(this.method_5682(), this.method_5667());
      }

      this.method_24346(false);
      this.method_6179(false);
      this.setModeSilent(BonfieMode.byId(nbt.method_10545("BonfieMode") ? nbt.method_10571("BonfieMode") : 0));
      this.setMood(nbt.method_10545("BonfieMood") ? nbt.method_10583("BonfieMood") : 80.0F);
      this.setAffection(nbt.method_10545("BonfieAffection") ? nbt.method_10583("BonfieAffection") : 10.0F);
      this.setFollowPolicy(
         BonfieFollowPolicy.byId(nbt.method_10545("BonfieFollowPolicy") ? nbt.method_10571("BonfieFollowPolicy") : BonfieFollowPolicy.HOSTILE_ONLY.getId())
      );
      this.field_6011.method_12778(FROZEN, nbt.method_10577("BonfieFrozen"));
      this.chatEnabled = !nbt.method_10545("BonfieChatEnabled") || nbt.method_10577("BonfieChatEnabled");
      this.voiceEnabled = !nbt.method_10545("BonfieVoiceOn") || nbt.method_10577("BonfieVoiceOn");
      this.setAlwaysLookingAtOwner(nbt.method_10577("BonfieAlwaysLookAtOwner"));
      this.deepTalk = nbt.method_10577("BonfieDeepTalk");
      this.allowDisagreement = nbt.method_10577("BonfieAllowDisagreement");
      this.setCharacterInstruction(nbt.method_10573("BonfieCharacterInstruction", 8) ? nbt.method_10558("BonfieCharacterInstruction") : "");
      this.settlingInTicks = 0;
      this.setDetectRadiusIdx(nbt.method_10545("BonfieDetectRadiusIdx") ? nbt.method_10571("BonfieDetectRadiusIdx") : 2);
      this.field_6011
         .method_12778(GATHER_TASK, (byte)BonfieGatherTask.byId(nbt.method_10545("BonfieGatherTask") ? nbt.method_10571("BonfieGatherTask") : 0).getId());
      this.setAutonomous(nbt.method_10577("BonfieAutonomous"));
      this.setOnDailyRoutine(nbt.method_10577("BonfieDailyRoutine"));
      this.playerDeathsSeen = nbt.method_10545("BonfieDeathsSeen") ? nbt.method_10550("BonfieDeathsSeen") : -1;
      this.baseBuiltSeen = nbt.method_10545("BonfieBaseBuilt") ? nbt.method_10550("BonfieBaseBuilt") : -1;
      this.baseTierSeen = nbt.method_10545("BonfieBaseTier") ? nbt.method_10550("BonfieBaseTier") : -1;
      this.work.readNbt(nbt);
      this.freeWill.readNbt(nbt);
      this.setEnergy(nbt.method_10545("BonfieEnergy") ? nbt.method_10571("BonfieEnergy") & 255 : 100);
      this.energy.readNbt(nbt);
      this.setDurability(nbt.method_10545("BonfieDurability") ? nbt.method_10571("BonfieDurability") & 255 : 100);
      this.durability.readNbt(nbt);
      this.nightSleep.readNbt(nbt);
      this.softwareInstall.readNbt(nbt);
      if (nbt.method_10577("BonfieAwaitingBoot")) {
         this.field_6011.method_12778(AWAITING_BOOT, true);
         this.setSleeping(true);
      }

      this.field_6011
         .method_12778(
            SOFTWARE_VERSION,
            (byte)GirlSoftware.byVersion(nbt.method_10545("BonfieSoftware") ? nbt.method_10571("BonfieSoftware") : GirlSoftware.BASE.version()).version()
         );
      this.field_6011.method_12778(LEGENDARY, nbt.method_10577("BonfieLegendary") && this.getSoftware() == GirlSoftware.UPDATE_2);
      this.setLegendaryEffects(nbt.method_10545("BonfieLegendaryEffects") ? nbt.method_10571("BonfieLegendaryEffects") : 7);
      tQ.syncAttributes(this);
      this.syncSoftwareAttributes();
      this.walkOrder.readNbt(nbt);
      this.memory.readNbt(nbt);
      this.wishes.readNbt(nbt);
      this.facts.readNbt(nbt);
      this.attention.readNbt(nbt);
      this.thoughts.readNbt(nbt);
      this.talkNotes.readNbt(nbt);
      this.ownerLeftAt = nbt.method_10537("BonfieOwnerLeftAt");
      this.dayPlanDay = nbt.method_10545("BonfieDayPlanDay") ? nbt.method_10537("BonfieDayPlanDay") : -1L;
      this.dayPlanActivity = nbt.method_10558("BonfieDayPlan");
      this.relationship.readNbt(nbt);
      this.profile.readNbt(nbt);
      if (nbt.method_10545("BonfieMoodReason")) {
         this.moodReason = MoodReason.byId(nbt.method_10558("BonfieMoodReason"));
         this.moodReasonTick = this.field_6012 - (12000 - nbt.method_10550("BonfieMoodReasonLeft"));
      }

      this.field_6011.method_12778(CARE_TASK, (byte)BonfieCareTask.byId(nbt.method_10545("BonfieCareTask") ? nbt.method_10571("BonfieCareTask") : 0).getId());
      this.setChoresOnOwn(!nbt.method_10577("BonfieChoresOff"));
      this.requestedChore = nbt.method_10571("BonfieChoreRequest");
      this.field_6011
         .method_12778(
            WANDER_RANGE,
            (byte)BonfieWanderRange.byId(nbt.method_10545("BonfieWanderRange") ? nbt.method_10571("BonfieWanderRange") : BonfieWanderRange.FAR.getId()).getId()
         );
      this.setOutfitColor(nbt.method_10545("BonfieOutfitColor") ? nbt.method_10571("BonfieOutfitColor") : 0);
      this.setMakeupColor(nbt.method_10545("BonfieMakeupColor") ? nbt.method_10571("BonfieMakeupColor") : 0);
      this.setHairColor(nbt.method_10545("BonfieHairColor") ? nbt.method_10571("BonfieHairColor") : 0);
      this.setHeldVisual((byte)0);
      if (nbt.method_10545("HomeX")) {
         this.homePos = new class_2338(nbt.method_10550("HomeX"), nbt.method_10550("HomeY"), nbt.method_10550("HomeZ"));
         if (nbt.method_10545("HomeWorld")) {
            this.homeWorld = class_5321.method_29179(class_7924.field_41223, new class_2960(nbt.method_10558("HomeWorld")));
         }
      }

      if (nbt.method_10545("ChargeX")) {
         this.chargePos = new class_2338(nbt.method_10550("ChargeX"), nbt.method_10550("ChargeY"), nbt.method_10550("ChargeZ"));
         if (nbt.method_10545("ChargeWorld")) {
            this.chargeWorld = class_5321.method_29179(class_7924.field_41223, new class_2960(nbt.method_10558("ChargeWorld")));
         }
      }

      this.inventory.setExpanded(nbt.method_10577("BonfieInvExpanded"));
      if (nbt.method_10573("BonfieItems", 9)) {
         this.inventory.readNbt(nbt.method_10554("BonfieItems", 10));
      }

      this.inventory.readExtraNbt(nbt);
      this.modules.readNbt(nbt);
      this.syncModuleState();
      if (nbt.method_10545("BonfieLyingInBed")) {
         this.setLyingInBed(nbt.method_10577("BonfieLyingInBed"));
      } else {
         this.setLyingInBed(false);
      }

      this.sleepingWithOwnerTonight = nbt.method_10577("BonfieSleepingWithOwnerTonight");
      this.invulnerableToPlayers = nbt.method_10577("BonfieInvulnToPlayers");
      this.hasGreeted = nbt.method_10577("BonfieHasGreeted");
      this.hasBeacon = nbt.method_10577("BonfieHasBeacon");
      this.hasMelon = nbt.method_10577("BonfieHasMelon");
      this.field_6011.method_12778(STORED_XP, Math.min(5000, Math.max(0, nbt.method_10550("BonfieStoredXp"))));
      this.setLootPickup(nbt.method_10577("BonfieLootPickup"));
      this.hasShield = nbt.method_10577("BonfieShield");
      this.reactorUpgraded = nbt.method_10577("BonfieReactor");
      this.setProtection(nbt.method_10571("BonfieProtection"));
      this.setRangedWeapon(nbt.method_10577("BonfieRangedWeapon"));
      this.setSniperMode(nbt.method_10577("BonfieSniperMode"));
      this.setForceShieldCharges(nbt.method_10545("BonfieForceShieldCharges") ? nbt.method_10571("BonfieForceShieldCharges") & 255 : 15);
      this.forceShieldRechargeTicks = nbt.method_10545("BonfieForceShieldRecharge") ? Math.max(0, nbt.method_10550("BonfieForceShieldRecharge")) : 0;
      this.forceShieldRearming = nbt.method_10577("BonfieForceShieldRearming");
      this.electric.readNbt(nbt);
      this.setCloseFollow(nbt.method_10577("BonfieCloseFollow"));
      this.ticksWithOwner = nbt.method_10550("BonfieTicksWithOwner");
      this.lastOwnerVisibleTime = nbt.method_10573("BonfieLastOwnerVisible", 4) ? nbt.method_10537("BonfieLastOwnerVisible") : Long.MIN_VALUE;
      this.setFrostWalk(nbt.method_10577("BonfieFrostWalk"));
      this.setEscortSlowFall(!nbt.method_10545("BonfieEscortSlowFall") || nbt.method_10577("BonfieEscortSlowFall"));
      this.setTechFaults(nbt.method_10550("BonfieTechFaults"));
      this.frostWalk.readNbt(nbt);
      this.setAaMode(nbt.method_10577("BonfieAaMode"));
      this.setAaMissileView(nbt.method_10577("BonfieAaMissileView"));
      this.hasAnvil = nbt.method_10577("BonfieAnvil");
      if (nbt.method_10545("BonfieGlowHearts")) {
         this.setGlowingHearts(nbt.method_10577("BonfieGlowHearts"));
      }

      this.setGlowingEyes(nbt.method_10577("BonfieGlowEyes2"));
      this.setEarLowered(nbt.method_10577("BonfieEarLowered"));
      this.setFoldedEars(nbt.method_10571("PoppiFoldedEars"));
      this.setLivsyWalk(false);
      this.setFestiveHatColor(nbt.method_10550("BonfieFestiveHatColor"));
      this.setFestiveHatHidden(nbt.method_10577("BonfieFestiveHatHidden"));
      this.setEternalCompanion(nbt.method_10577("BonfieEternalCompanion"));
      this.setStyleIndex(GirlStyle.byId(nbt.method_10558("BonfieStyle"), this.girlAssetId()).ordinal());
      this.setStyleVariant(this.getStyle().clampVariant(nbt.method_10571("BonfieStyleVariant") & 255));
      this.field_6011.method_12778(SCENE_LOOK, nbt.method_10571("BonfieSceneLook"));

      for (int var5 = 1; var5 <= 4; var5++) {
         this.setSceneLoopSteps(var5, nbt.method_10550("BonfieSceneLoops") >>> sceneLoopShift(var5) & sceneLoopMask(var5));
      }

      this.setSceneSkipTimed((nbt.method_10550("BonfieSceneLoops") & 16777216) != 0);
      this.preludeSeen = nbt.method_10550("BonfiePreludeSeen");
      this.moodDecayFrozen = nbt.method_10577("BonfieMoodFrozen");
      this.immortal = nbt.method_10577("BonfieImmortal");
      this.energyDrainFrozen = nbt.method_10577("BonfieEnergyFrozen");
      if (var2 != null && (!var2.equals(this.method_6139()) || !this.method_6181())) {
         this.method_6174(var2);
         this.method_6173(true);
      }
   }

   public String girlNameKey() {
      return "entity.bonfie.bonfie";
   }

   public int musicSecondsLeft() {
      return Math.max(0, (this.musicReadyAge - this.field_6012) / 20);
   }

   private boolean needsDuckHere() {
      return !this.hasFullHeadroom(this.method_23317(), this.method_23321()) && this.fitsDucked(this.method_23317(), this.method_23321());
   }

   public void syncModuleState() {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(SNIPER_MODULE_INSTALLED, this.modules.hasSniperModule());
         this.syncUniversalModuleAttributes();
      }
   }

   public boolean mayDisturb(class_1657 player) {
      return !this.hasOtherMenuFocusFor(player) && Ev.canDisturb(player);
   }

   private void tickBreath() {
      if (this.physicalBreathTicks > 0) {
         this.physicalBreathTicks--;
      }

      if (this.method_37908() instanceof class_3218 var1) {
         long var8 = var1.method_8532() % 24000L;
         boolean var4 = var8 >= 12000L && var8 < 23000L;
         boolean var5 = this.isTalking() || this.inContactSequence() || this.physicalBreathTicks > 0;
         if (var4 && var5) {
            if (this.field_6012 >= this.nextBreathTick) {
               this.nextBreathTick = this.field_6012 + 80;
               class_243 var6 = class_243.method_1030(0.0F, this.method_5791());
               if (var6.method_1027() < 0.001) {
                  var6 = new class_243(0.0, 0.0, 1.0);
               } else {
                  var6 = var6.method_1029();
               }

               class_243 var7 = this.method_19538().method_1019(var6.method_1021(0.48)).method_1031(0.0, this.method_17682() * 0.82, 0.0);
               var1.method_14199(
                  EW.BREATH_MIST, var7.field_1352, var7.field_1351, var7.field_1350, 0, var6.field_1352 * 5.0E-4, 0.001, var6.field_1350 * 5.0E-4, 1.0
               );
            }
         }
      }
   }

   public boolean hasActiveForceShield() {
      return this.modules.has(Ct.FORCE_SHIELD) && this.getForceShieldCharges() > 0 && (!this.forceShieldRearming || this.getForceShieldCharges() >= 10);
   }

   public static boolean isMopKneelWork(byte work) {
      return workx == 13 || workx == 14 || workx == 17 || workx == 18 || workx == 22;
   }

   public void setCharacterInstruction(String value) {
      String var2 = value == null ? "" : value.replace("\r\n", "\n").replace('\r', '\n').trim();
      this.characterInstruction = var2.length() > 1000 ? var2.substring(0, 1000) : var2;
   }

   public void clearMarker() {
      this.field_6011.method_12778(MARKER_POS, Optional.empty());
      this.field_6011.method_12778(MARKER_HOSTILE, false);
      this.markerTargetUuid = null;
   }

   public boolean method_5643(class_1282 source, float amount) {
      if (xz.blocks(this, source)) {
         return false;
      } else if ((this.isHeldStill() || this.immortal || this.electric.isAegisActive()) && !source.method_48789(class_8103.field_42242)) {
         return false;
      } else if (source.method_48789(class_8103.field_42246) || source.method_48789(class_8103.field_42250) || source.method_49708(class_8111.field_42353)) {
         return false;
      } else if (source.method_49708(class_8111.field_42349) || source.method_49708(class_8111.field_42329)) {
         return false;
      } else if (this.hasShield && source.method_48789(class_8103.field_42247)) {
         this.method_5783(class_3417.field_15150, 0.8F, 1.0F);
         if (this.method_37908() instanceof class_3218 var6) {
            var6.method_14199(class_2398.field_11205, this.method_23317(), this.method_23323(0.7), this.method_23321(), 4, 0.25, 0.25, 0.25, 0.05);
         }

         return false;
      } else if (source.method_48789(class_8103.field_42249) || source.method_49708(class_8111.field_42324)) {
         return false;
      } else if (amount > 0.0F && source.method_5529() instanceof class_1308 && this.hasActiveForceShield()) {
         int var5 = this.getForceShieldCharges() - 1;
         this.setForceShieldCharges(var5);
         if (var5 == 0) {
            this.forceShieldRearming = true;
         }

         this.forceShieldRechargeTicks = 0;
         this.field_6011.method_12778(FORCE_SHIELD_RECHARGE_PROGRESS, (byte)0);
         this.field_6011.method_12778(FORCE_SHIELD_FLASH_UNTIL, this.field_6012 + 60);
         return false;
      } else if (this.invulnerableToPlayers && source.method_5529() instanceof class_1657) {
         return false;
      } else {
         if (this.getProtection() > 0 && amount > 0.0F && !source.method_48789(class_8103.field_42242)) {
            amount *= this.damageMultiplier();
         }

         if (this.hasBeacon && !this.method_37908().field_9236 && amount >= this.method_6032() && !source.method_48789(class_8103.field_42242)) {
            this.reviveAtHome();
            return false;
         } else {
            boolean var3 = super.method_5643(source, amount);
            if (var3 && amount > 0.0F) {
               this.lastDamagedTick = this.field_6012;
            }

            if (var3 && amount > 0.0F && !this.method_37908().field_9236) {
               this.showHurtFace(source);
            }

            if (var3 && amount > 0.0F && !this.method_37908().field_9236) {
               this.durability.onDamage(amount);
            }

            if (var3 && !this.method_37908().field_9236 && this.method_6032() > 0.0F && this.method_6032() <= this.method_6063() * 0.1F) {
               this.remember(MemoryKind.CLOSE_CALL);
            }

            if (var3 && !this.method_37908().field_9236 && amount > 0.0F && this.field_6012 - this.lastHurtMoodTick >= 20 * this.legendaryMultiplier()) {
               this.lastHurtMoodTick = this.field_6012;
               float var4 = Math.min(2.5F, 0.4F + amount * 0.12F);
               Ed.decayMood(this, var4);
               this.setMoodReason(MoodReason.HURT);
            }

            return var3;
         }
      }
   }

   public float getSmoothTurnMaxStep() {
      return this.smoothTurnMaxStep;
   }

   public void setChoresOnOwn(boolean on) {
      byte var2 = (byte)(on ? (Byte)this.field_6011.method_12789(CHORE) & -9 : (Byte)this.field_6011.method_12789(CHORE) | 8);
      if ((Byte)this.field_6011.method_12789(CHORE) != var2) {
         this.field_6011.method_12778(CHORE, var2);
      }
   }

   private static int sceneLoopMask(int scene) {
      return scene <= 3 ? 255 : 63;
   }

   private void tickTalking() {
      if (this.talkTicksLeft > 0) {
         if (--this.talkTicksLeft <= 0 || this.method_6113()) {
            this.talkTicksLeft = 0;
            this.field_6011.method_12778(TALK, 0);
         }
      }
   }

   public int getLapMomentStart() {
      return (Integer)this.field_6011.method_12789(LAP_MOMENT_START);
   }

   public void setNextSceneLine(int age) {
      this.nextSceneLine = age;
   }

   public float getLapYaw() {
      return (Float)this.field_6011.method_12789(LAP_YAW);
   }

   public BonfieMode getMode() {
      return BonfieMode.byId((Byte)this.field_6011.method_12789(MODE));
   }

   public int cookIntervalTicks() {
      return 300;
   }

   public void requestKiss() {
      if (this.canTakeFloorGesture()) {
         if (this.method_35057() instanceof class_3222 var1) {
            Ev.runPhysicalContact(this, var1, "kiss");
         }
      }
   }

   public boolean isCloseFollow() {
      return (Boolean)this.field_6011.method_12789(CLOSE_FOLLOW);
   }

   void spawnHeartParticles() {
      if (this.method_37908() instanceof class_3218 var1) {
         var1.method_14199(EW.CONTACT_HEART, this.method_23317(), this.method_23323(0.8), this.method_23321(), 2, 0.24, 0.24, 0.24, 0.012);
      }
   }

   public String markerReunionLine() {
      return MARKER_REUNION_LINES[this.field_5974.method_43048(MARKER_REUNION_LINES.length)];
   }

   public void setFollowPolicy(BonfieFollowPolicy policy) {
      this.field_6011.method_12778(FOLLOW_POLICY, (byte)policy.getId());
   }

   protected void onGiftAccepted(class_1657 player, class_1799 stack) {
   }

   @Nullable
   public class_2338 getSleepWalkTarget() {
      return this.sleepWalkTarget;
   }

   public float getSmoothTurnTarget() {
      return this.field_6012 <= this.smoothTurnTargetUntil ? this.smoothTurnTarget : Float.NaN;
   }

   public boolean isCombatPoseReady() {
      return this.combatPoseRecovery().ready();
   }

   public void startFeedCooldown(int ticks) {
      this.feedReadyAge = this.field_6012 + ticks;
   }

   private void tickBlush() {
      if (this.blushFaceTicks > 0) {
         this.blushFaceTicks--;
      } else {
         int var1 = this.getBlushLevel();
         if (var1 > 0) {
            int var2 = Math.max(1, Math.round(var1 * 0.693F / 26.0F));
            this.setBlushLevel(var1 - var2);
         }
      }
   }

   protected class_1792 dismantleEgg() {
      return CH.BONFIE_SPAWN_EGG;
   }

   public boolean isComplexAnimationPlaying() {
      return (Byte)this.field_6011.method_12789(COMPLEX_ANIM) != 0;
   }

   protected class_3414 method_6002() {
      return Hn.DEATH;
   }

   public boolean sceneHasLoop(int scene) {
      byte var2 = this.sceneGirl();
      if (var2 < 0) {
         return false;
      } else {
         int var3 = GX.stageCount(var2, scene);

         for (int var4 = 1; var4 <= var3; var4++) {
            if (GX.isTimedLoop(var2, scene, var4)) {
               return true;
            }
         }

         return false;
      }
   }

   public void setDayPlan(long day, String activity) {
      this.dayPlanDay = day;
      this.dayPlanActivity = activity == null ? "" : activity;
   }

   public void beginContactRepeatRound() {
      this.contactTicks = 0;
      this.contactPromptOpen = false;
      this.field_6011.method_12778(SCENE_CLIP, (byte)1);
      Ht.scheduleGesture(this, ContactGesture.byId(this.contactAction));
   }

   public int carryTick() {
      return (Integer)this.field_6011.method_12789(CARRY_TICK);
   }

   public double method_5621() {
      return this.ride.mountedHeightOffset();
   }

   public boolean hasFreeWill() {
      return this.freeWill.isEnabled();
   }

   public boolean playsImmediateJump() {
      return !this.isDucking() && !this.isCarryingInArms() && !this.method_24828() && this.method_18798().field_1351 > 0.08 && !this.method_5799();
   }

   private void triggerStareBlushFace() {
      float var1 = this.faceTemperament().blushGain();
      this.blushFaceTicks = Math.max(this.blushFaceTicks, 100);
      int var2 = Math.max(6, Math.round(18.0F * var1));
      this.setBlushLevel(Math.min(100, this.getBlushLevel() + var2));
      this.maybeQueueEmbarrassedGesture(0.28F * var1);
   }

   public boolean isChatEnabled() {
      return this.chatEnabled;
   }

   public byte getFaceState() {
      return (Byte)this.field_6011.method_12789(FACE_STATE);
   }

   public boolean enchantBoosted() {
      return false;
   }

   public BonfieSong getCurrentSong() {
      return this.currentSong != null && this.method_37908().method_8510() < this.currentSongUntil ? this.currentSong : null;
   }

   private void receiveMelonGift(class_1657 player, class_1799 stack) {
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      this.hasMelon = true;
      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.USEFUL), 22.0F);
      this.requestAction("gift_love");
      this.triggerGiftWowFace(160);
      this.sayTo(player, "bonfie.entity.129");
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
   }

   public void setCookScene(boolean on) {
      this.cookScene = on;
   }

   private String peekIdleGesture() {
      if (this.gestureBag.isEmpty()) {
         ArrayList var1 = new ArrayList<>(Arrays.asList(this.idleGesturePool()));
         Collections.shuffle(var1, new Random(this.method_6051().method_43055()));
         if (var1.size() > 1 && ((String)var1.get(0)).equals(this.lastActionAnim)) {
            var1.add((String)var1.remove(0));
         }

         this.gestureBag.addAll(var1);
      }

      String var2 = this.gestureBag.peekFirst();
      if ("bunny_paws".equals(var2) && this.gestureBag.size() > 1 && !this.bunnyPawsReady()) {
         this.gestureBag.addLast(this.gestureBag.pollFirst());
         var2 = this.gestureBag.peekFirst();
      }

      return var2;
   }

   public void clearGaze() {
      this.setGazeEntity(null);
      this.setGazePoint(null);
   }

   public int legendaryMultiplier() {
      return this.isLegendary() ? 2 : 1;
   }

   public byte thighStrength() {
      return this.thighStrength;
   }

   public void calmDownFromStorm() {
      if (this.isStormScared()) {
         this.setStormScared(false);
         if (this.stormSeated) {
            this.stormSeated = false;
            this.method_24346(false);
            this.method_6179(false);
         }

         this.updateFaceFromMood();
         this.requestAction("nod_smile");
      }
   }

   public boolean canPerformMobAbility(String action) {
      return yR.ability(action) && !this.isComplexAnimationPlaying() && this.actionPoseAllowed(action);
   }

   public void endScene1() {
      for (GX var2 : this.sceneParts) {
         var2.method_31472();
      }

      this.sceneParts.clear();
      if (this.sceneAsker != null) {
         SCENE_VIEWERS.remove(this.sceneAsker, this);
      }

      this.sceneAsker = null;
      this.sceneNumber = 0;
      this.sceneStage = 0;
      this.sceneClosing = false;
      this.sceneFadeTicks = 0;
      this.sceneAdvanceQueued = false;
      this.hideForScene(false);
      if (this.isComplexAnimationPlaying()) {
         this.stopComplexAnimation();
      }
   }

   public int getHandHolderId() {
      return (Integer)this.field_6011.method_12789(HAND_HOLDER);
   }

   public boolean hasMarker() {
      return this.getMarkerPos().isPresent();
   }

   public int takeStoredXp() {
      int var1 = this.getStoredXp();
      this.field_6011.method_12778(STORED_XP, 0);
      return var1;
   }

   public boolean isBellyLying() {
      return (Byte)this.field_6011.method_12789(COMPLEX_ANIM) == 7;
   }

   public void stopRideMusic() {
      this.ride.stopMusic();
   }

   private RawAnimation floorSitAnimation() {
      int var1 = this.sitPose();
      if (var1 < FLOOR_SIT_POSES.length) {
         return RawAnimation.begin().thenPlayAndHold(FLOOR_SIT_POSES[var1] + this.sitRigSuffix());
      } else {
         String var2 = RIG_SIT_POSES[var1 - FLOOR_SIT_POSES.length];
         return RawAnimation.begin().thenPlay(var2 + this.rigId()).thenLoop(var2 + this.rigId());
      }
   }

   public void clearDirectTouch(class_1657 player) {
      this.directTouchUntil = -1;
      this.clearMenuFocus(player);
   }

   protected String[] petLinePool() {
      return PET_LINES;
   }

   protected class_1408 method_5965(class_1937 world) {
      vL var2 = new vL(this, world);
      var2.method_6363(true);
      return var2;
   }

   protected String[] sleepWalkPool() {
      return SLEEP_WALK_LINES;
   }

   public boolean isWorkBusy() {
      if (this.getWorkAnim() == 0 && this.getChore() == 0 && this.getCookStage() == 0) {
         BonfieMode var1 = this.getMode();
         if (var1 == BonfieMode.GATHER) {
            return this.getGatherTask() != BonfieGatherTask.NONE;
         } else {
            return var1 == BonfieMode.CARETAKER ? this.getCareTask() != BonfieCareTask.NONE : false;
         }
      } else {
         return true;
      }
   }

   private int randomSitPose() {
      if ("bonfie_overhaul".equals(this.rigId())) {
         return this.method_6051().method_43048(5) < 3 ? SIDE_SIT_POSE : FLOOR_SIT_POSES.length + this.method_6051().method_43048(RIG_SIT_POSES.length);
      } else {
         return this.method_6051().method_43048(SIT_POSE_COUNT);
      }
   }

   public long getElectricAegisEnd() {
      return (Long)this.field_6011.method_12789(ELECTRIC_AEGIS_END);
   }

   private void tickEdgeSlip() {
      if (this.method_24828()
         && !this.method_5765()
         && !this.hasRider()
         && !this.isHeldStill()
         && !this.method_24345()
         && !this.method_6172()
         && !this.isLyingInBed()
         && !this.isBellyLying()
         && this.getLapPhase() == 0
         && this.method_5942().method_6357()) {
         class_2338 var1 = class_2338.method_49637(this.method_23317(), this.method_23318() - 0.05, this.method_23321());
         if (!this.method_37908().method_8320(var1).method_26220(this.method_37908(), var1).method_1110()) {
            this.edgeStandTicks = 0;
         } else if (++this.edgeStandTicks >= 10) {
            double var2 = var1.method_10263() + 0.5;
            double var4 = var1.method_10260() + 0.5;
            double var6 = 0.0;
            double var8 = 0.0;

            for (class_2350 var11 : class_2353.field_11062) {
               class_2338 var12 = var1.method_10093(var11);
               if (!this.method_37908().method_8320(var12).method_26220(this.method_37908(), var12).method_1110()) {
                  var6 -= var11.method_10148();
                  var8 -= var11.method_10165();
               }
            }

            if (var6 == 0.0 && var8 == 0.0) {
               var6 = var2 - this.method_23317();
               var8 = var4 - this.method_23321();
            }

            double var13 = Math.sqrt(var6 * var6 + var8 * var8);
            if (!(var13 < 1.0E-4)) {
               this.method_5762(var6 / var13 * 0.06, 0.0, var8 / var13 * 0.06);
               this.field_6037 = true;
            }
         }
      } else {
         this.edgeStandTicks = 0;
      }
   }

   public void startTempSit(int ticks) {
      this.autoSitTicks = Math.max(this.autoSitTicks, ticks);
      this.method_5942().method_6340();
      this.method_24346(true);
      this.method_6179(true);
   }

   public boolean isWatchingNearbyOwner() {
      return (Boolean)this.field_6011.method_12789(OWNER_GLANCE) && this.canWatchNearbyOwner();
   }

   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236) {
         tL.tick(this);
         tP.tick(this);
         Fb.tick(this);
         tM.tick(this);
         if (this.isDlcDormant()) {
            if (!this.uniqueChecked) {
               this.uniqueChecked = true;
               if (this.enforceDlc()) {
                  return;
               }
            }

            this.method_5942().method_6340();
            this.method_18799(class_243.field_1353);
            return;
         }

         tQ.tick(this);
         uk.tick(this);
         if (this.awakeningTicks > 0) {
            Gp.tick(this, 451 - this.awakeningTicks);
            this.awakeningTicks--;
         }

         this.tickChoreRelease();
         if (this.isPoweredOff()) {
            this.tickPoweredOff();
            return;
         }

         this.poweredOffPoseLocked = false;
         Ed.tick(this);
         this.profile.tick();
         this.tickFaceTimers();
         this.tickPupilDilation();
         this.tickPassiveRegen();
         this.tickStormFear();
         this.tickJumpTrigger();
         this.tickTargetLeash();
         this.tickPathClearing();
         this.tickScareMobs();
         this.tickTempPoses();
         this.tickColdRain();
         this.tickComplexAnimation();
         this.tickAirKissHeart();
         this.tickCarrotSnack();
         this.snack.tick();
         this.tea.tick();
         this.gestureCues.tick();
         this.tickWaitingInPlace();
         this.tickOwnerVisibility();
         this.tickTalking();
         this.tickDynamicSmile();
         this.tickBreath();
         this.tickModuleStates();
         this.softwareInstall.tick();
         this.weapons.tick();
         this.tickIdleVoice();
         this.tickPersonalGesture();
         this.tickMelonAura();
         this.tickChunkLoading();
         this.tickEdgeSlip();
         if (this.field_6012 % 100 == 1) {
            tE.update(this);
         }

         this.tickContactSequence();
         this.tickMarker();
         this.tickDucking();
         this.combatPoseRecovery().serverTick();
         this.tickDancing();
         this.tickFrostWalk();
         this.goldieAura.tick();
         if (this.field_6012 % 40 == 0) {
            this.techIntervention.refresh();
         }

         this.tickCarryingRider();
         this.tickRestWarmth();
         if (this.settlingInTicks > 0) {
            this.settlingInTicks--;
         }

         if (this.getHandHolderId() < 0) {
            this.freeWill.tick();
         }

         if (this.field_6012 % 20 == 0) {
            Fj.enforce(this);
         }

         if (this.getHandHolderId() < 0) {
            this.nightSleep.tick();
         }

         this.energy.tick();
         this.durability.tick();
         this.electric.tick();
         this.tickInventoryWaterSafety();
         if (this.energy.isDrained() && !this.nightSleep.isForcedCharge() && this.nightSleep.canBeginForcedCharge()) {
            this.energy.announceShutdown();
            this.nightSleep.beginForcedCharge(12000);
         }

         if (this.field_6012 % 20 == 0 || this.isPoweredOff()) {
            BodyFactoryRuntime.syncGirl(this);
         }

         if (this.isPoweredOff()) {
            if (!this.isAwaitingBoot()) {
               this.wishes.tickWhileOff();
            }

            return;
         }

         if (this.getHandHolderId() < 0) {
            uz.tick(this);
            vb.tick(this);
         }

         this.trip.tick();
         this.wishes.tick();
         uB.tick(this);
         vO.tick(this);
         this.tickAchievements();
         if (!this.uniqueChecked) {
            this.uniqueChecked = true;
            if (this.enforceDlc()) {
               return;
            }

            this.enforceUniqueness();
            if (this instanceof xY var1) {
               var1.rememberBirthHouse();
            }
         }

         if (this.isLyingInBed()) {
            this.enforceLyingStillness();
         }

         this.enforceSittingStillness();
      }

      if (this.method_37908().field_9236) {
         this.enforceSittingStillness();
      }

      if (this.method_37908().field_9236
         && (this.isLyingInBed() || (Byte)this.field_6011.method_12789(SCENE_CLIP) == 1 || (Byte)this.field_6011.method_12789(SCENE_CLIP) == 3)) {
         float var3 = !this.isLyingInBed() && this.field_6011.method_12789(SCENE_CLIP) != 3
            ? this.method_36454()
            : (Float)this.field_6011.method_12789(LYING_POSE_YAW);
         this.method_36456(var3);
         this.field_5982 = var3;
         this.method_5636(var3);
         this.field_6220 = var3;
         this.method_5847(var3);
         this.field_6259 = var3;
      }
   }

   private void tickOwnerVisibility() {
      if (this.method_35057() instanceof class_3222 var1) {
         if (var1.method_37908() == this.method_37908()) {
            if (this.method_5858(var1) <= 576.0) {
               long var4 = this.method_37908().method_8510();
               if (this.lastOwnerVisibleTime != Long.MIN_VALUE && var4 - this.lastOwnerVisibleTime >= 12000L) {
                  this.celebrateReunion();
               }

               this.lastOwnerVisibleTime = var4;
            }
         }
      }
   }

   public void clearFexaLieRequest() {
      this.fexaLieRequestUntil = -1;
   }

   public boolean isOnDailyRoutine() {
      return (Boolean)this.field_6011.method_12789(DAILY_ROUTINE);
   }

   public String[] rideRainLinePool() {
      return RIDE_RAIN_LINES;
   }

   public void registerControllers(ControllerRegistrar controllers) {
      long[] var2 = new long[]{0L, 0L};
      long[] var3 = new long[]{0L, 0L};
      int[] var4 = new int[]{-1};
      int[] var5 = new int[]{-1};
      controllers.add(
         new AnimationController[]{
            new FX(
               this,
               "movement",
               8,
               state -> {
                  if (this instanceof xY var5x && FD.isNyx(var5x) && var5x.nyxFlight().active()) {
                     return var5x.nyxFlight().animation(state);
                  } else {
                     GV var17 = GW.snapshot(this);
                     if (var17 != null && GW.rigShown(this)) {
                        if (var3[0] != var17.nonce() || var3[1] != var17.started()) {
                           state.getController().forceAnimationReset();
                           var3[0] = var17.nonce();
                           var3[1] = var17.started();
                        }

                        state.getController().setAnimationSpeed(1.0);
                        state.getController().transitionLength(0);
                        return state.setAndContinue(GW.animation(this));
                     } else {
                        if (var3[0] != 0L) {
                           var3[0] = 0L;
                           state.getController().forceAnimationReset();
                        }

                        Gm var6 = Gn.snapshot(this);
                        if (var6 != null && Gn.rigShown(this)) {
                           if (var2[0] != var6.nonce() || var2[1] != var6.started()) {
                              state.getController().forceAnimationReset();
                              var2[0] = var6.nonce();
                              var2[1] = var6.started();
                           }

                           state.getController().setAnimationSpeed(1.0);
                           state.getController().transitionLength(var6.interrupted() ? 6 : 0);
                           return state.setAndContinue(Gn.animation(this));
                        } else {
                           if (var2[0] != 0L) {
                              var2[0] = 0L;
                              state.getController().forceAnimationReset();
                           }

                           int var7 = tP.squish(this) && this.getLapPhase() == 4 && tP.hisStroke(this, 0.0F) ? this.getLapStroke() : -1;
                           if (var7 >= 0 && var7 != var4[0]) {
                              state.getController().forceAnimationReset();
                           }

                           var4[0] = var7;
                           timeMovement(state.getController(), false);
                           byte var8 = Fb.phase(this);
                           if (var8 == 2) {
                              return state.setAndContinue(
                                 RawAnimation.begin()
                                    .thenPlayAndHold(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.pattycake_kneel_">(
                                          this.rigId()
                                       )
                                    )
                              );
                           } else if (var8 == 3 && (int)this.method_37908().method_8510() - this.getPattyStart() < 26) {
                              return state.setAndContinue(
                                 RawAnimation.begin()
                                    .thenPlayAndHold(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.pattycake_rise_">(
                                          this.rigId()
                                       )
                                    )
                              );
                           } else if (tP.squish(this) && tP.rigShown(this)) {
                              state.getController().transitionLength(this.getLapStroke() < 0 ? 4 : 0);
                              String var20 = this.rigId();
                              return this.getLapPhase() == 4 && tP.hisStroke(this, 0.0F)
                                 ? state.setAndContinue(RawAnimation.begin().thenPlayAndHold(tP.strokeSpotName(this) + var20))
                                 : state.setAndContinue(
                                    RawAnimation.begin()
                                       .thenLoop(
                                          StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.squish_loop_">(
                                             var20
                                          )
                                       )
                                 );
                           } else if (tP.thighs(this) && tP.rigShown(this)) {
                              String var19 = this.rigId();
                              if (this.getLapPhase() == 4) {
                                 if (tP.hisStroke(this, 0.0F)) {
                                    return state.setAndContinue(
                                       RawAnimation.begin()
                                          .thenPlayAndHold(
                                             StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.thighs_pet_">(
                                                var19
                                             )
                                          )
                                    );
                                 }

                                 String var22 = tP.actName(this.getLapKind(), tP.moment(this, 0.0F));
                                 if (var22 != null) {
                                    return state.setAndContinue(RawAnimation.begin().thenPlayAndHold(var22 + var19));
                                 }
                              }

                              return state.setAndContinue(
                                 RawAnimation.begin()
                                    .thenLoop(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.thighs_loop_">(
                                          var19
                                       )
                                    )
                              );
                           } else {
                              switch (tP.blackout(this) ? 0 : this.getLapPhase()) {
                                 case 1:
                                    return state.setAndContinue(RawAnimation.begin().thenPlayAndHold(this.tangleLoop("animation.bonfie.lap_sit")));
                                 case 2:
                                    if (this.getLapKind() == 2 && !tP.ownSit(this)) {
                                       return state.setAndContinue(
                                          RawAnimation.begin()
                                             .thenPlayAndHold(
                                                StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.sit_hug_wait_">(
                                                   this.rigId()
                                                )
                                             )
                                       );
                                    }

                                    return state.setAndContinue(RawAnimation.begin().thenLoop(this.tangleLoop("animation.bonfie.lap_hold")));
                                 case 3:
                                 case 4:
                                 case 5:
                                    String var18 = tP.kindName(this.getLapKind());
                                    if (var18 != null) {
                                       String var21 = tP.sceneId(this);

                                       return state.setAndContinue(
                                          switch (this.getLapPhase()) {
                                             case 3 -> RawAnimation.begin().thenPlayAndHold(var18 + var21);
                                             case 4 -> {
                                                if (tP.hisStroke(this, 0.0F)) {
                                                   yield RawAnimation.begin().thenLoop(var18 + tP.strokeSpotName(this) + var21);
                                                } else {
                                                   String var23 = tP.hasActs(this) ? tP.actName(this.getLapKind(), tP.moment(this, 0.0F)) : null;
                                                   yield var23 != null
                                                      ? RawAnimation.begin().thenPlayAndHold(var18 + var23 + var21)
                                                      : RawAnimation.begin().thenLoop(var18 + var21);
                                                }
                                             }
                                             default -> RawAnimation.begin().thenPlayAndHold(var18 + var21);
                                          }
                                       );
                                    }

                                    return state.setAndContinue(RawAnimation.begin().thenLoop(this.tangleLoop("animation.bonfie.lap_hold")));
                                 case 6:
                                    return state.setAndContinue(RawAnimation.begin().thenPlayAndHold(this.tangleLoop("animation.bonfie.lap_stand")));
                                 default:
                                    if (this.getHandIntroTicks() > 0) {
                                       return state.setAndContinue(RawAnimation.begin().thenPlayAndHold("animation.bonfie.hand_offer"));
                                    } else if (this.isHandInHand()) {
                                       return state.setAndContinue(
                                          RawAnimation.begin()
                                             .thenLoop(this.tangleLoop(this.pickLocomotion() != 0 ? "animation.bonfie.hand_walk" : "animation.bonfie.idle"))
                                       );
                                    } else {
                                       byte var9 = (Byte)this.field_6011.method_12789(SCENE_CLIP);
                                       if (var9 == 1 || var9 == 3) {
                                          return PlayState.STOP;
                                       } else if (var9 == 2) {
                                          return state.setAndContinue(RawAnimation.begin().thenPlayAndHold("animation.bonfie.sleep_sit_bed"));
                                       } else if (!this.method_6113() || this.getChore() == 4 && isMopKneelWork(this.getWorkAnim())) {
                                          if (this.isHeldStill()) {
                                             return PlayState.STOP;
                                          } else {
                                             NovelPose var10 = NovelPose.byId(this.getNovelPose());
                                             if (this.isInNovelScene() && var10 != NovelPose.NONE) {
                                                return state.setAndContinue(RawAnimation.begin().thenLoop(this.tangleLoop(var10.animation())));
                                             } else if (this.isLyingInBed()) {
                                                return state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.lie_bed"));
                                             } else if (!this.isStormScared() && !this.method_6172()) {
                                                boolean var11 = this.hasRider();
                                                byte var12 = this.getWorkAnim();
                                                if (!var11 && this.getChore() != 0) {
                                                   RawAnimation var13 = choreAnimation(this.getChore(), var12, this.choreMoving(), this.rigId());
                                                   if (var13 != null) {
                                                      return state.setAndContinue(var13);
                                                   }
                                                }

                                                boolean var24 = !this.choreMoving();
                                                if (!var11 && this.getCookStage() != 0 && var24) {
                                                   String var14 = this.rigId();
                                                   RawAnimation var15 = cookAnimation(
                                                      this.getCookStage(),
                                                      !"bonfie_overhaul".equals(var14) && !"ari".equals(var14) && !"siera".equals(var14)
                                                         ? ""
                                                         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","_">(var14)
                                                   );
                                                   if (var15 != null) {
                                                      return state.setAndContinue(var15);
                                                   }
                                                }

                                                if (!var11 && var12 != 0 && var24) {
                                                   String var25 = switch (var12) {
                                                      case 1 -> "animation.bonfie.chop";
                                                      case 2 -> "animation.bonfie.mine";
                                                      case 3 -> "animation.bonfie.fish_sit";
                                                      case 4 -> "animation.bonfie.flower_look";
                                                      case 5 -> "animation.bonfie.brew";
                                                      case 6 -> "animation.bonfie.sort_items";
                                                      case 7 -> "animation.bonfie.cook";
                                                      case 8 -> "animation.girl.bonfie_dig";
                                                      case 9 -> "animation.girl.chiku_apple";
                                                      default -> var12 >= 24 && var12 < 24 + Ay.TICKS.length
                                                         ? Ay.clip(this.bodyId(), var12 - 24)
                                                         : vz.clip(this.bodyId(), var12);
                                                   };
                                                   if (var25 != null) {
                                                      return state.setAndContinue(RawAnimation.begin().thenLoop(this.tangleLoop(var25)));
                                                   }
                                                }

                                                if (!var11 && this.isLeaningOnBlock()) {
                                                   return state.setAndContinue(RawAnimation.begin().thenLoop(this.tangleLoop("animation.bonfie.lean_side")));
                                                } else {
                                                   if (!var11) {
                                                      boolean var26 = this.isDucking();
                                                      if (var26 != this.crawlSeen) {
                                                         this.crawlSeen = var26;
                                                         this.crawlEdgeAge = this.field_6012;
                                                         state.getController().forceAnimationReset();
                                                      }

                                                      int var30 = this.field_6012 - this.crawlEdgeAge;
                                                      String var16 = this.rigId();
                                                      if (var26) {
                                                         if (var30 <= 18) {
                                                            state.getController().transitionLength(0);
                                                            return state.setAndContinue(RawAnimation.begin().thenPlay(ts.down(var16)).thenLoop(ts.idle(var16)));
                                                         }

                                                         return state.setAndContinue(
                                                            RawAnimation.begin().thenLoop(this.duckMoving() ? ts.walk(var16) : ts.idle(var16))
                                                         );
                                                      }

                                                      if (var30 <= 18 && this.crawlEdgeAge > 0) {
                                                         state.getController().transitionLength(0);
                                                         return state.setAndContinue(RawAnimation.begin().thenPlay(ts.up(var16)));
                                                      }
                                                   }

                                                   if (!var11 && this.isDucking()) {
                                                      String var29 = this.rigId();
                                                      return this.duckMoving()
                                                         ? state.setAndContinue(RawAnimation.begin().thenLoop(tu.walk(var29)))
                                                         : state.setAndContinue(RawAnimation.begin().thenLoop(tu.idle(var29)));
                                                   } else if (!var11 && this.playsImmediateJump()) {
                                                      timeMovement(state.getController(), true);
                                                      return state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.jump"));
                                                   } else if (var11 && this.isCarryingInArms()) {
                                                      String var36;
                                                      if ("bonfie_overhaul".equals(this.rigId())) {
                                                         var36 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","_">(
                                                            this.rigId()
                                                         );
                                                      } else {
                                                         String var31 = this.girlAssetId();
                                                         switch (var31) {
                                                            case "nile":
                                                            case "sammy":
                                                            case "poppi":
                                                            case "ari":
                                                            case "siera":
                                                               var36 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","_">(
                                                                  this.girlAssetId()
                                                               );
                                                               break;
                                                            case "celestia":
                                                               var36 = "_sammy";
                                                               break;
                                                            default:
                                                               var36 = "";
                                                         }
                                                      }

                                                      String var28 = var36;
                                                      if (this.isCarryLifting()) {
                                                         this.carryWalkingClient = false;
                                                         return state.setAndContinue(
                                                            RawAnimation.begin()
                                                               .thenPlay(
                                                                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.carry_lift">(
                                                                     var28
                                                                  )
                                                               )
                                                         );
                                                      } else {
                                                         this.carryWalkingClient = this.pickLocomotion() != 0;
                                                         String var32 = (this.carryWalkingClient ? "carry_walk" : "carry_hold") + var28;
                                                         return state.setAndContinue(RawAnimation.begin().thenLoop(var32));
                                                      }
                                                   } else if (var11 && this.playsImmediateJump()) {
                                                      timeMovement(state.getController(), true);
                                                      return state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.ride_jump"));
                                                   } else if (!var11 && this.isSmoothTurnStepping()) {
                                                      return state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.move"));
                                                   } else {
                                                      int var27 = this.pickLocomotion();
                                                      if (!var11) {
                                                         return switch (var27) {
                                                            case 1 -> state.setAndContinue(
                                                               RawAnimation.begin()
                                                                  .thenLoop(
                                                                     this.tangleLoop(
                                                                        this.usesLivsyWalk(var27) ? this.livsyAnimation() : "animation.bonfie.move"
                                                                     )
                                                                  )
                                                            );
                                                            case 2 -> state.setAndContinue(
                                                               RawAnimation.begin()
                                                                  .thenLoop(
                                                                     this.tangleLoop(this.usesLivsyWalk(var27) ? this.livsyAnimation() : "animation.bonfie.run")
                                                                  )
                                                            );
                                                            default -> {
                                                               yield state.setAndContinue(
                                                                  RawAnimation.begin().thenLoop(this.tangleLoop(switch (this.idleStance) {
                                                                     case 1 -> "animation.bonfie.idle_left";
                                                                     case 2 -> "animation.bonfie.idle_right";
                                                                     default -> "animation.bonfie.idle";
                                                                  }))
                                                               );
                                                            }
                                                         };
                                                      } else {
                                                         if (var27 == 2 && !this.isRideRunning()) {
                                                            var27 = 1;
                                                         } else if (var27 == 1 && this.isRideRunning()) {
                                                            var27 = 2;
                                                         }
                                                         return switch (var27) {
                                                            case 1 -> state.setAndContinue(
                                                               RawAnimation.begin().thenLoop(this.tangleLoop("animation.bonfie.ride_move"))
                                                            );
                                                            case 2 -> state.setAndContinue(
                                                               RawAnimation.begin().thenLoop(this.tangleLoop("animation.bonfie.ride_run"))
                                                            );
                                                            default -> state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.ride_idle"));
                                                         };
                                                      }
                                                   }
                                                }
                                             } else if (this.isSittingOnLedge()) {
                                                return state.setAndContinue(
                                                   RawAnimation.begin()
                                                      .thenPlay(
                                                         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.sit_edge_start">(
                                                            this.sitRigSuffix()
                                                         )
                                                      )
                                                      .thenLoop(
                                                         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.sit_edge">(
                                                            this.sitRigSuffix()
                                                         )
                                                      )
                                                );
                                             } else {
                                                return this.isSittingOnFloor()
                                                   ? state.setAndContinue(this.floorSitAnimation())
                                                   : state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.sit_pose"));
                                             }
                                          }
                                       } else {
                                          return state.setAndContinue(RawAnimation.begin().thenLoop("animation.girl.sleep_stand"));
                                       }
                                    }
                              }
                           }
                        }
                     }
                  }
               },
               () -> this
            )
         }
      );
      controllers.add(
         new AnimationController[]{
            new AnimationController(
               this,
               "ears",
               0,
               state -> {
                  if (Gn.rigShown(this)) {
                     return PlayState.STOP;
                  } else {
                     int var3x = tP.squish(this) && this.getLapPhase() == 4 && tP.hisStroke(this, 0.0F) && this.getLapStrokeSpot() == 1
                        ? this.getLapStroke()
                        : -1;
                     if (var3x >= 0 && var3x != var5[0]) {
                        state.getController().forceAnimationReset();
                     }

                     var5[0] = var3x;
                     if ((Byte)this.field_6011.method_12789(SCENE_CLIP) != 0) {
                        return PlayState.STOP;
                     } else if (this instanceof xY) {
                        return PlayState.STOP;
                     } else {
                        state.getController().transitionLength(8);
                        if (tP.squish(this) && tP.rigShown(this) && isBonfieRig(this.rigId())) {
                           state.getController().transitionLength(this.getLapStroke() < 0 ? 4 : 0);
                           return this.getLapPhase() == 4 && tP.hisStroke(this, 0.0F) && this.getLapStrokeSpot() == 1
                              ? state.setAndContinue(
                                 RawAnimation.begin()
                                    .thenPlayAndHold(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.squish_ears_">(
                                          this.rigId()
                                       )
                                    )
                              )
                              : state.setAndContinue(
                                 RawAnimation.begin()
                                    .thenLoop(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.squish_ears_loop_">(
                                          this.rigId()
                                       )
                                    )
                              );
                        } else {
                           return tP.rigShown(this) && tZ.ears(this.getLapKind(), this.rigId())
                              ? state.setAndContinue(RawAnimation.begin().thenLoop(tP.kindName(this.getLapKind()) + this.rigId()))
                              : state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.ear_wind"));
                        }
                     }
                  }
               }
            )
         }
      );
      controllers.add(
         new AnimationController[]{
            zI.armClips(new AnimationController(this, "tangle_arm", 6, state -> this.tangleLimb(state, false)).receiveTriggeredAnimations())
         }
      );
      controllers.add(
         new AnimationController[]{
            zI.dollClips(new AnimationController(this, "tangle_doll", 6, state -> this.tangleLimb(state, true)).receiveTriggeredAnimations())
         }
      );
      controllers.add(
         new AnimationController[]{
            zt.clips(
               new AnimationController(
                     this,
                     "sister_face",
                     3,
                     state -> {
                        if ((Byte)this.field_6011.method_12789(SCENE_CLIP) != 0) {
                           return PlayState.STOP;
                        } else if (state.getController().isPlayingTriggeredAnimation()) {
                           return PlayState.CONTINUE;
                        } else if (this instanceof xY var2x && var2x.isFaceHeldOpen()) {
                           return state.setAndContinue(zt.holdLoop(var2x.girlAssetId()));
                        } else {
                           return this instanceof xY var4x && !var4x.pinnedFaceAct().isEmpty()
                              ? state.setAndContinue(zt.pinLoop(var4x.girlAssetId(), var4x.pinnedFaceAct()))
                              : PlayState.STOP;
                        }
                     }
                  )
                  .receiveTriggeredAnimations()
            )
         }
      );
      controllers.add(
         new AnimationController[]{
            yR.withClips(
               xD.withClips(
                  zo.withClips(
                     zb.withClips(
                        zK.withClips(
                           tA.withClips(
                              tI.withClips(
                                 new FM(this, "action", 5, state -> {
                                       if (!Gn.rigShown(this) && !GW.active(this)) {
                                          AnimationController var2x = state.getController();
                                          boolean var3x = isPunchAnimation(var2x.getCurrentRawAnimation());
                                          int var4x = var3x
                                             ? actionBlendTicks(true)
                                             : (this.field_6011.method_12789(SCENE_CLIP) == 3 ? 0 : actionBlendTicks(false));
                                          var2x.transitionLength(var4x);
                                          var2x.setAnimationSpeed(actionPlaybackSpeed(var3x));
                                          if (!var2x.isPlayingTriggeredAnimation()) {
                                             this.clientGestureRaw = null;
                                             return PlayState.STOP;
                                          } else {
                                             boolean var5x = this.isWorkBusy();
                                             RawAnimation var6 = var2x.getCurrentRawAnimation();
                                             if (var6 != this.clientGestureRaw) {
                                                this.clientGestureRaw = var6;
                                                this.clientGestureBeforeWork = !var5x;
                                             }

                                             if (var5x && this.clientGestureBeforeWork) {
                                                this.clientGestureRaw = null;
                                                return PlayState.STOP;
                                             } else {
                                                return PlayState.CONTINUE;
                                             }
                                          }
                                       } else {
                                          return PlayState.STOP;
                                       }
                                    }, this::blocksNyxRideAction, () -> FD.isNyx(this) && ((xY)this).nyxFlight().active())
                                    .receiveTriggeredAnimations()
                                    .triggerableAnim("sit", RawAnimation.begin().thenPlay("animation.bonfie.sit"))
                                    .triggerableAnim("lean", RawAnimation.begin().thenPlay("animation.bonfie.lean"))
                                    .triggerableAnim("drink", RawAnimation.begin().thenPlay("animation.bonfie.drink_potion"))
                                    .triggerableAnim("eat", RawAnimation.begin().thenPlay("animation.bonfie.eat"))
                                    .triggerableAnim("lie_bed", RawAnimation.begin().thenPlay("animation.bonfie.lie_bed"))
                                    .triggerableAnim("scratch_self", RawAnimation.begin().thenPlay("animation.bonfie.scratch_self"))
                                    .triggerableAnim("sleep_sit_bed", RawAnimation.begin().thenPlay("animation.bonfie.sleep_sit_bed"))
                                    .triggerableAnim("sleep_sit_turn_l", RawAnimation.begin().thenPlay("animation.bonfie.sleep_sit_turn_l"))
                                    .triggerableAnim("sleep_sit_turn_r", RawAnimation.begin().thenPlay("animation.bonfie.sleep_sit_turn_r"))
                                    .triggerableAnim("sleep_lie_down", RawAnimation.begin().thenPlay("animation.bonfie.sleep_lie_down"))
                                    .triggerableAnim("look_around", RawAnimation.begin().thenPlay("animation.bonfie.look_around"))
                                    .triggerableAnim("software", RawAnimation.begin().thenPlay("animation.bonfie.software"))
                                    .triggerableAnim("feed_pet", RawAnimation.begin().thenPlay("animation.bonfie.feed_pet"))
                                    .triggerableAnim("wave", RawAnimation.begin().thenPlay("animation.bonfie.wave"))
                                    .triggerableAnim("blow_kiss", RawAnimation.begin().thenPlay("animation.bonfie.blow_kiss"))
                                    .triggerableAnim("air_kiss", RawAnimation.begin().thenPlay("animation.bonfie.air_kiss"))
                                    .triggerableAnim("carrot_snack", RawAnimation.begin().thenPlay("animation.bonfie.carrot_snack"))
                                    .triggerableAnim("berry_snack", RawAnimation.begin().thenPlay("animation.bonfie.berry_snack"))
                                    .triggerableAnim("salmon_snack", RawAnimation.begin().thenPlay("animation.bonfie.salmon_snack"))
                                    .triggerableAnim("pizza_snack", RawAnimation.begin().thenPlay("animation.bonfie.pizza_snack"))
                                    .triggerableAnim("wine_glass_drink", RawAnimation.begin().thenPlay("animation.bonfie.wine_glass_drink"))
                                    .triggerableAnim("wine_bottle_drink", RawAnimation.begin().thenPlay("animation.bonfie.wine_bottle_drink"))
                                    .triggerableAnim("bunny_paws", RawAnimation.begin().thenPlay("animation.bonfie.bunny_paws"))
                                    .triggerableAnim("ballora_dance_solo", RawAnimation.begin().thenPlay("animation.girl.ballora_dance_solo"))
                                    .triggerableAnim("wink", RawAnimation.begin().thenPlay("animation.bonfie.wink"))
                                    .triggerableAnim("hug", RawAnimation.begin().thenPlay("animation.bonfie.hug"))
                                    .triggerableAnim("hug_long", RawAnimation.begin().thenPlay("animation.bonfie.hug_long"))
                                    .triggerableAnim("pet", RawAnimation.begin().thenPlay("animation.bonfie.pet_receive"))
                                    .triggerableAnim("pet_kneel", RawAnimation.begin().thenPlay("animation.bonfie.pet_kneel"))
                                    .triggerableAnim("pet_kneel_long", RawAnimation.begin().thenPlay("animation.bonfie.pet_kneel_long"))
                                    .triggerableAnim("bang", RawAnimation.begin().thenPlay("animation.bonfie.bang"))
                                    .triggerableAnim("pose", RawAnimation.begin().thenPlay("animation.bonfie.pose"))
                                    .triggerableAnim("fexa_lie", RawAnimation.begin().thenPlay("animation.bonfie.fexa_lie"))
                                    .triggerableAnim("show_tongue", RawAnimation.begin().thenPlay("animation.bonfie.show_tongue"))
                                    .triggerableAnim("handshake", RawAnimation.begin().thenPlay("animation.bonfie.handshake"))
                                    .triggerableAnim("hold_hands", RawAnimation.begin().thenPlay("animation.bonfie.hold_hands"))
                                    .triggerableAnim("scratch_ear_scene", RawAnimation.begin().thenPlay("animation.bonfie.scratch_ear_scene"))
                                    .triggerableAnim("scratch_ear_scene_poppi", RawAnimation.begin().thenPlay("animation.bonfie.scratch_ear_scene_poppi"))
                                    .triggerableAnim("touch_chest_scene", RawAnimation.begin().thenPlay("animation.bonfie.touch_chest_scene"))
                                    .triggerableAnim("novel_touch_face", RawAnimation.begin().thenPlay("animation.novel.touch_face"))
                                    .triggerableAnim("novel_touch_hands", RawAnimation.begin().thenPlay("animation.novel.touch_hands"))
                                    .triggerableAnim("novel_touch_legs", RawAnimation.begin().thenPlay("animation.novel.touch_legs"))
                                    .triggerableAnim("novel_touch_body", RawAnimation.begin().thenPlay("animation.novel.touch_body"))
                                    .triggerableAnim("novel_touch_chest", RawAnimation.begin().thenPlay("animation.novel.touch_chest"))
                                    .triggerableAnim("kiss_scene", RawAnimation.begin().thenPlay("animation.bonfie.kiss_scene"))
                                    .triggerableAnim("kiss_scene_poppi", RawAnimation.begin().thenPlay("animation.bonfie.kiss_scene_poppi"))
                                    .triggerableAnim("kiss_scene_celestia", RawAnimation.begin().thenPlay("animation.bonfie.kiss_scene_celestia"))
                                    .triggerableAnim("cel_spank_scene", RawAnimation.begin().thenPlay("animation.bonfie.cel_spank_scene"))
                                    .triggerableAnim("cel_pet_scene", RawAnimation.begin().thenPlay("animation.bonfie.cel_pet_scene"))
                                    .triggerableAnim("hold_hands_rubie", RawAnimation.begin().thenPlay("animation.bonfie.hold_hands_rubie"))
                                    .triggerableAnim("hug_long_rubie", RawAnimation.begin().thenPlay("animation.bonfie.hug_long_rubie"))
                                    .triggerableAnim("kiss_scene_rubie", RawAnimation.begin().thenPlay("animation.bonfie.kiss_scene_rubie"))
                                    .triggerableAnim("touch_chest_scene_rubie", RawAnimation.begin().thenPlay("animation.bonfie.touch_chest_scene_rubie"))
                                    .triggerableAnim("rub_belly_scene", RawAnimation.begin().thenPlay("animation.bonfie.rub_belly_scene"))
                                    .triggerableAnim("spank_scene", RawAnimation.begin().thenPlay("animation.bonfie.spank_scene"))
                                    .triggerableAnim("scratch_tail_scene", RawAnimation.begin().thenPlay("animation.bonfie.scratch_tail_scene"))
                                    .triggerableAnim("fexa_tail_scene", RawAnimation.begin().thenPlay("animation.girl.fexa_tail_scene"))
                                    .triggerableAnim("pat_me_scene", RawAnimation.begin().thenPlay("animation.bonfie.pat_me_scene"))
                                    .triggerableAnim("kiss", RawAnimation.begin().thenPlay("animation.bonfie.kiss"))
                                    .triggerableAnim("cry", RawAnimation.begin().thenPlay("animation.bonfie.cry"))
                                    .triggerableAnim("laugh", RawAnimation.begin().thenPlay("animation.bonfie.laugh"))
                                    .triggerableAnim("sort_items", RawAnimation.begin().thenLoop("animation.bonfie.sort_items"))
                                    .triggerableAnim("harvest", RawAnimation.begin().thenLoop("animation.bonfie.harvest"))
                                    .triggerableAnim("think_pose", RawAnimation.begin().thenPlay("animation.bonfie.think_pose"))
                                    .triggerableAnim("nod_smile", RawAnimation.begin().thenPlay("animation.bonfie.nod_smile"))
                                    .triggerableAnim("her_hug", RawAnimation.begin().thenPlay("animation.bonfie.her_hug"))
                                    .triggerableAnim("her_hug_long", RawAnimation.begin().thenPlay("animation.bonfie.her_hug_long"))
                                    .triggerableAnim("her_hug_final", RawAnimation.begin().thenPlay("animation.bonfie.her_hug_final"))
                                    .triggerableAnim("gift_soft", RawAnimation.begin().thenPlay("animation.bonfie.gift_soft"))
                                    .triggerableAnim("join_greeting", RawAnimation.begin().thenPlay("animation.bonfie.join_greeting"))
                                    .triggerableAnim("join_greeting2", RawAnimation.begin().thenPlay("animation.bonfie.join_greeting2"))
                                    .triggerableAnim("gift_wow", RawAnimation.begin().thenPlay("animation.bonfie.gift_wow"))
                                    .triggerableAnim("gift_love", RawAnimation.begin().thenPlay("animation.bonfie.gift_love"))
                                    .triggerableAnim("ear_twitch_right", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_right"))
                                    .triggerableAnim("ear_twitch_left", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_left"))
                                    .triggerableAnim("ear_twitch_both", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_both"))
                                    .triggerableAnim("ear_twitch_right_head", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_right_head"))
                                    .triggerableAnim("ear_twitch_left_head", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_left_head"))
                                    .triggerableAnim("ear_twitch_both_head", RawAnimation.begin().thenPlay("animation.bonfie.ear_twitch_both_head"))
                                    .triggerableAnim("jump", RawAnimation.begin().thenPlay("animation.bonfie.jump"))
                                    .triggerableAnim("hit_left", ANIM_HIT_LEFT)
                                    .triggerableAnim("hit_right", ANIM_HIT_RIGHT)
                                    .triggerableAnim("uppercut", ANIM_UPPERCUT)
                                    .triggerableAnim("punch_attack", ANIM_PUNCH_ATTACK)
                                    .triggerableAnim("lean_side", RawAnimation.begin().thenPlay("animation.bonfie.lean_side"))
                                    .triggerableAnim("stargaze", RawAnimation.begin().thenPlay("animation.bonfie.stargaze"))
                                    .triggerableAnim("warm_hands", RawAnimation.begin().thenPlay("animation.bonfie.warm_hands"))
                                    .triggerableAnim("eat_cake", RawAnimation.begin().thenPlay("animation.bonfie.eat_cake"))
                                    .triggerableAnim("smelt", RawAnimation.begin().thenLoop("animation.bonfie.smelt"))
                                    .triggerableAnim("cook", RawAnimation.begin().thenLoop("animation.bonfie.cook"))
                                    .triggerableAnim("throw_potion", RawAnimation.begin().thenPlay("animation.bonfie.throw_potion"))
                                    .triggerableAnim("wave_return", RawAnimation.begin().thenPlay("animation.bonfie.wave_return"))
                                    .triggerableAnim("pickup_item", RawAnimation.begin().thenPlay("animation.bonfie.pickup_item"))
                                    .triggerableAnim("refuse", RawAnimation.begin().thenPlay("animation.bonfie.refuse"))
                                    .triggerableAnim("shiver", RawAnimation.begin().thenPlay("animation.bonfie.shiver"))
                                    .triggerableAnim("head_tilt_left", RawAnimation.begin().thenPlay("animation.bonfie.head_tilt_left"))
                                    .triggerableAnim("head_tilt_right", RawAnimation.begin().thenPlay("animation.bonfie.head_tilt_right"))
                                    .triggerableAnim("stretch", RawAnimation.begin().thenPlay("animation.bonfie.stretch"))
                                    .triggerableAnim("stretch2", RawAnimation.begin().thenPlay("animation.bonfie.stretch2"))
                                    .triggerableAnim("fix_hair", RawAnimation.begin().thenPlay("animation.bonfie.fix_hair"))
                                    .triggerableAnim("examine_ground", RawAnimation.begin().thenPlay("animation.bonfie.examine_ground"))
                                    .triggerableAnim("belly_rub", RawAnimation.begin().thenPlay("animation.bonfie.belly_rub"))
                                    .triggerableAnim("fix_dress", RawAnimation.begin().thenPlay("animation.bonfie.fix_dress"))
                                    .triggerableAnim("smell_flower", RawAnimation.begin().thenPlay("animation.bonfie.smell_flower"))
                                    .triggerableAnim("femmi_trail_guard", RawAnimation.begin().thenPlay("animation.femmi.trail_guard"))
                                    .triggerableAnim("femmi_safety_line", RawAnimation.begin().thenPlay("animation.femmi.safety_line"))
                                    .triggerableAnim("femmi_horn_ram", RawAnimation.begin().thenPlay("animation.femmi.horn_ram"))
                                    .triggerableAnim("femmi_hoof_stomp", RawAnimation.begin().thenPlay("animation.femmi.hoof_stomp"))
                                    .triggerableAnim("femmi_quarry_rhythm", RawAnimation.begin().thenPlay("animation.femmi.quarry_rhythm"))
                                    .triggerableAnim("femmi_stone_listen", RawAnimation.begin().thenPlay("animation.femmi.stone_listen"))
                                    .triggerableAnim("femmi_flock_call", RawAnimation.begin().thenPlay("animation.femmi.flock_call"))
                                    .triggerableAnim("femmi_camp_check", RawAnimation.begin().thenPlay("animation.femmi.camp_check"))
                                    .triggerableAnim("femmi_ridge_greeting", RawAnimation.begin().thenPlay("animation.femmi.ridge_greeting"))
                                    .triggerableAnim("makima_greeting", RawAnimation.begin().thenPlay("animation.girl.makima_greeting"))
                                    .triggerableAnim("makima_order", RawAnimation.begin().thenPlay("animation.girl.makima_order"))
                                    .triggerableAnim("makima_bang", RawAnimation.begin().thenPlay("animation.girl.makima_bang"))
                                    .triggerableAnim("makima_verdict", RawAnimation.begin().thenPlay("animation.girl.makima_verdict"))
                                    .triggerableAnim("makima_contract", RawAnimation.begin().thenPlay("animation.girl.makima_contract"))
                                    .triggerableAnim("makima_survey", RawAnimation.begin().thenPlay("animation.girl.makima_survey"))
                                    .triggerableAnim("makima_formation", RawAnimation.begin().thenPlay("animation.girl.makima_formation"))
                                    .triggerableAnim("makima_adjust_tie", RawAnimation.begin().thenPlay("animation.girl.makima_adjust_tie"))
                                    .triggerableAnim("makima_quiet_smile", RawAnimation.begin().thenPlay("animation.girl.makima_quiet_smile"))
                                    .triggerableAnim("chiku_bounce", RawAnimation.begin().thenPlay("animation.girl.chiku_bounce"))
                                    .triggerableAnim("chiku_taste", RawAnimation.begin().thenPlay("animation.girl.chiku_taste"))
                                    .triggerableAnim("chiku_flap", RawAnimation.begin().thenPlay("animation.girl.chiku_flap"))
                                    .triggerableAnim("chiku_spin", RawAnimation.begin().thenPlay("animation.girl.chiku_spin"))
                                    .triggerableAnim("chiku_peck", RawAnimation.begin().thenPlay("animation.girl.chiku_peck"))
                                    .triggerableAnim("fexa_ear_flick", RawAnimation.begin().thenPlay("animation.girl.fexa_ear_flick"))
                                    .triggerableAnim("fexa_prowl", RawAnimation.begin().thenPlay("animation.girl.fexa_prowl"))
                                    .triggerableAnim("fexa_salute", RawAnimation.begin().thenPlay("animation.girl.fexa_salute"))
                                    .triggerableAnim("fexa_swagger", RawAnimation.begin().thenPlay("animation.girl.fexa_swagger"))
                                    .triggerableAnim("fexa_pounce", RawAnimation.begin().thenPlay("animation.girl.fexa_pounce"))
                                    .triggerableAnim("frenni_slow_nod", RawAnimation.begin().thenPlay("animation.girl.frenni_slow_nod"))
                                    .triggerableAnim("frenni_hug_self", RawAnimation.begin().thenPlay("animation.girl.frenni_hug_self"))
                                    .triggerableAnim("frenni_sway", RawAnimation.begin().thenPlay("animation.girl.frenni_sway"))
                                    .triggerableAnim("frenni_wave_slow", RawAnimation.begin().thenPlay("animation.girl.frenni_wave_slow"))
                                    .triggerableAnim("frenni_sleepy", RawAnimation.begin().thenPlay("animation.girl.frenni_sleepy"))
                                    .triggerableAnim("bonfie_twirl", RawAnimation.begin().thenPlay("animation.girl.bonfie_twirl"))
                                    .triggerableAnim("bonfie_curtsy", RawAnimation.begin().thenPlay("animation.girl.bonfie_curtsy"))
                                    .triggerableAnim("bonfie_reach_up", RawAnimation.begin().thenPlay("animation.girl.bonfie_reach_up"))
                                    .triggerableAnim("bonfie_shy_sway", RawAnimation.begin().thenPlay("animation.girl.bonfie_shy_sway"))
                                    .triggerableAnim("bonfie_sparkle_jump", RawAnimation.begin().thenPlay("animation.girl.bonfie_sparkle_jump"))
                                    .triggerableAnim("embarrassed", RawAnimation.begin().thenPlay("animation.girl.embarrassed"))
                                    .triggerableAnim("hand_flex", RawAnimation.begin().thenPlay("animation.girl.hand_flex"))
                                    .triggerableAnim("chiku_sniff", RawAnimation.begin().thenPlay("animation.girl.chiku_sniff"))
                                    .triggerableAnim("chiku_stir", RawAnimation.begin().thenPlay("animation.girl.chiku_stir"))
                                    .triggerableAnim("chiku_wing_shake", RawAnimation.begin().thenPlay("animation.girl.chiku_wing_shake"))
                                    .triggerableAnim("chiku_tiptoe", RawAnimation.begin().thenPlay("animation.girl.chiku_tiptoe"))
                                    .triggerableAnim("chiku_clap", RawAnimation.begin().thenPlay("animation.girl.chiku_clap"))
                                    .triggerableAnim("fexa_lookout", RawAnimation.begin().thenPlay("animation.girl.fexa_lookout"))
                                    .triggerableAnim("fexa_coin_flip", RawAnimation.begin().thenPlay("animation.girl.fexa_coin_flip"))
                                    .triggerableAnim("fexa_sharpen", RawAnimation.begin().thenPlay("animation.girl.fexa_sharpen"))
                                    .triggerableAnim("fexa_stomp", RawAnimation.begin().thenPlay("animation.girl.fexa_stomp"))
                                    .triggerableAnim("fexa_knock", RawAnimation.begin().thenPlay("animation.girl.fexa_knock"))
                                    .triggerableAnim("frenni_bee_wave", RawAnimation.begin().thenPlay("animation.girl.frenni_bee_wave"))
                                    .triggerableAnim("frenni_berry_pick", RawAnimation.begin().thenPlay("animation.girl.frenni_berry_pick"))
                                    .triggerableAnim("frenni_listen", RawAnimation.begin().thenPlay("animation.girl.frenni_listen"))
                                    .triggerableAnim("frenni_snow_catch", RawAnimation.begin().thenPlay("animation.girl.frenni_snow_catch"))
                                    .triggerableAnim("frenni_moss_touch", RawAnimation.begin().thenPlay("animation.girl.frenni_moss_touch"))
                              )
                           )
                        )
                     )
                  )
               )
            )
         }
      );
      controllers.add(
         new AnimationController[]{
            new AnimationController(
               this,
               "complex",
               5,
               state -> {
                  if ((Byte)this.field_6011.method_12789(SCENE_CLIP) != 0) {
                     return PlayState.STOP;
                  } else {
                     byte var2x = (Byte)this.field_6011.method_12789(COMPLEX_ANIM);
                     state.getController().transitionLength(var2x != 7 && var2x != 8 ? ((var2x == 5 || var2x == 6) && this.touchSideSit() ? 10 : 5) : 0);

                     return switch (var2x) {
                        case 1 -> state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.romantic_attack"));
                        case 2, 3, 4 -> PlayState.STOP;
                        case 5 -> state.setAndContinue(
                           this.touchSideSit()
                              ? RawAnimation.begin()
                                 .thenPlay("animation.bonfie.touch_lie_bonfie_overhaul")
                                 .thenLoop("animation.bonfie.touch_lie_loop_bonfie_overhaul")
                              : RawAnimation.begin().thenPlayAndHold("animation.bonfie.touch_lie")
                        );
                        case 6 -> state.setAndContinue(
                           RawAnimation.begin()
                              .thenPlayAndHold(this.touchSideSit() ? "animation.bonfie.touch_rise_bonfie_overhaul" : "animation.bonfie.touch_rise")
                        );
                        case 7 -> state.setAndContinue(
                           RawAnimation.begin()
                              .thenPlay(this.tangleLoop("animation.bonfie.lie_belly_down"))
                              .thenLoop(this.tangleLoop("animation.bonfie.lie_belly_kick"))
                        );
                        case 8 -> state.setAndContinue(RawAnimation.begin().thenPlayAndHold(this.tangleLoop("animation.bonfie.lie_belly_up")));
                        default -> PlayState.STOP;
                     };
                  }
               }
            )
         }
      );
      controllers.add(new AnimationController[]{new AnimationController(this, "hair", 0, state -> {
         if (this.method_37908().field_9236 && !dl.detail(this, dk.HAIR_DYNAMICS)) {
            return PlayState.STOP;
         } else if ((Byte)this.field_6011.method_12789(SCENE_CLIP) != 0) {
            return PlayState.STOP;
         } else {
            String var2x = "animation.bonfie.hair_wind";
            if (this instanceof xY var3x) {
               var2x = switch (var3x.getVariant()) {
                  case FRENNI -> "animation.girl.frenni_hair";
                  case FEXA -> "animation.girl.fexa_hair";
                  case CHIKU -> null;
                  case MARIE -> "animation.girl.marie_hair";
                  case ELORA -> "animation.girl.elora_hair";
                  case LUCIA -> "animation.girl.fexa_hair";
                  case RUBIE -> null;
                  case GOLDIE -> null;
                  case MALO -> "animation.girl.fexa_hair";
                  case RENAMON -> null;
                  case ROXY -> "animation.girl.fexa_hair";
                  case MIKO -> null;
                  case NILE -> null;
                  case SAMMY -> "animation.girl.sammy_hair";
                  case POPPI -> "animation.girl.poppi_hair";
                  case CELESTIA -> null;
                  case BALLORA, FFREDDY, FFOXY, LOLBIT -> null;
                  case TANGLE -> null;
                  case ANKHA -> "animation.girl.fexa_hair";
                  case VILMA, ELIZA, ENNI, FLUTTERSHY, RORRE, TSIRA, ARI, SIERA, FEMMI, MAKIMA, NYX, SKELLIGA, KABOOM -> null;
               };
            }

            return var2x == null ? PlayState.STOP : state.setAndContinue(RawAnimation.begin().thenLoop(var2x));
         }
      })});
      controllers.add(new AnimationController[]{new AnimationController(this, "face", 0, state -> PlayState.STOP)});
   }

   private void markBedOccupied(boolean occupied) {
      if (!this.method_37908().field_9236) {
         class_2338 var2 = this.method_24515();
         class_2680 var3 = this.method_37908().method_8320(var2);
         if (var3.method_26204() instanceof class_2244) {
            this.setBedOccupied(var2, var3, occupied);
            class_2350 var4 = (class_2350)var3.method_11654(class_2244.field_11177);
            class_2338 var5 = var3.method_11654(class_2244.field_9967) == class_2742.field_12560
               ? var2.method_10093(var4.method_10153())
               : var2.method_10093(var4);
            class_2680 var6 = this.method_37908().method_8320(var5);
            if (var6.method_26204() instanceof class_2244) {
               this.setBedOccupied(var5, var6, occupied);
            }
         }
      }
   }

   public boolean isDirectTouched() {
      return this.field_6012 < this.directTouchUntil;
   }

   public int getBlushLevel() {
      int var1 = (Byte)this.field_6011.method_12789(FACE_BLUSH) & 255;
      return this.method_37908().field_9236 ? sq.blush(this, var1) : var1;
   }

   public int getFacePower() {
      return (Byte)this.field_6011.method_12789(FACE_POWER) & 0xFF;
   }

   public boolean isMarkerHostile() {
      return (Boolean)this.field_6011.method_12789(MARKER_HOSTILE);
   }

   public boolean isCrawlTransitioning() {
      return this.crawlTransTicks > 0 || this.field_6012 < this.combatCrawlReadyAge;
   }

   public String[] jealousLines() {
      return null;
   }

   public void setWorkAnim(byte work) {
      if (workx == 0 || !Gn.active(this)) {
         if ((Byte)this.field_6011.method_12789(WORK_ANIM) != workx) {
            this.field_6011.method_12778(WORK_ANIM, workx);
         }
      }
   }

   public void setCloseFollow(boolean value) {
      this.field_6011.method_12778(CLOSE_FOLLOW, value);
   }

   public void triggerThoughtfulFace(int ticks) {
      this.thoughtFaceTicks = Math.max(this.thoughtFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public int nextLapGlance() {
      return this.nextLapGlance;
   }

   public void setChatEnabled(boolean value) {
      this.chatEnabled = value;
   }

   public void method_6156() {
      this.ride.cancelJump();
   }

   public void method_5783(class_3414 sound, float volume, float pitch) {
      if (this.method_37908().field_9236 || !this.sceneHushed()) {
         super.method_5783(sound, volume, pitch);
      }
   }

   public void setModeSilent(BonfieMode mode) {
      this.field_6011.method_12778(MODE, (byte)mode.getId());
   }

   public void triggerSlyFace(int ticks) {
      this.slyFaceTicks = Math.max(this.slyFaceTicks, ticks);
      this.updateFaceFromMood();
   }

   public int sceneLoopSeconds(int scene) {
      int var2 = this.getSceneLoopSteps(scene);
      if (var2 > 0) {
         return var2 * 15;
      } else {
         byte var3 = this.sceneGirl();
         int[] var4 = this.defaultSceneStageTicks(scene);
         int var5 = 0;

         for (int var6 = 1; var6 <= var4.length; var6++) {
            if (GX.isTimedLoop(var3, scene, var6)) {
               var5 += var4[var6 - 1];
            }
         }

         return Math.round(var5 / 20.0F);
      }
   }

   public byte getLapStrokeSpot() {
      return (Byte)this.field_6011.method_12789(LAP_STROKE_SPOT);
   }

   public boolean canBeginScene(int scene) {
      byte var2 = this.sceneGirl();
      return var2 >= 0
         && scene >= 1
         && scene <= this.sceneCount()
         && this.sceneUnlocked(scene)
         && !this.isComplexAnimationPlaying()
         && this.canStartComplexAnimation()
         && this.prelude == null
         && !this.method_37908().field_9236;
   }

   public int getBaseBuiltSeen() {
      return this.baseBuiltSeen;
   }

   private boolean startCarrotSnack(class_1657 player, boolean gold) {
      if (!this.isBaseBonfie()) {
         return false;
      } else {
         this.carrotSnackGoldPending = gold;
         this.requestActionForced("carrot_snack");
         if (this.carrotSnackStart != this.field_6012) {
            return false;
         } else {
            this.carrotSnackPlayer = player.method_5667();
            this.method_5988().method_6226(player, 30.0F, 30.0F);
            return true;
         }
      }
   }

   public GirlSoftware getSoftware() {
      return GirlSoftware.byVersion((Byte)this.field_6011.method_12789(SOFTWARE_VERSION));
   }

   public boolean isRisingFromKnees() {
      return this.choreReleaseAge > 0 && this.field_6012 < this.choreReleaseAge && isMopKneelWork(this.getWorkAnim());
   }

   protected boolean blocksUnforcedAction(String anim) {
      return false;
   }

   public void startTalking(class_2561 text) {
      if (!this.method_37908().field_9236) {
         int var2 = cp.of(text);
         if (var2 > 0) {
            int var3 = Math.round(var2 * 1.5F);
            this.talkTicksLeft = Math.max(25, Math.min(600, var3));
            this.field_6011.method_12778(TALK, this.talkTicksLeft);
         }
      }
   }

   public String[] rideFireLinePool() {
      return RIDE_FIRE_LINES;
   }

   public boolean isGestureCrying() {
      return this.method_37908().method_8510() < (Long)this.field_6011.method_12789(CRY_UNTIL);
   }

   public int getLegendaryEffects() {
      return (Byte)this.field_6011.method_12789(LEGENDARY_EFFECTS) & 7;
   }

   public An getCareSettings() {
      return this.work.getCareSettings();
   }

   public boolean hasFrostWalk() {
      return (Boolean)this.field_6011.method_12789(FROST_WALK);
   }

   public int squishHeldUntil() {
      return this.squishHeldUntil;
   }

   private void tickWaitingInPlace() {
      if (this.waitingInPlace && this.field_6012 % 20 == 0) {
         if (this.method_35057() instanceof class_3222 var1) {
            if (var1.method_37908() == this.method_37908() && !(this.method_5858(var1) > 576.0)) {
               if (!LD.isInside(var1) && !Lj.isInside(var1)) {
                  this.waitingInPlace = false;
               }
            }
         }
      }
   }

   public boolean hasAnvil() {
      return this.hasAnvil;
   }

   public boolean isVeilReady() {
      return this.field_6012 >= this.veilReadyAge;
   }

   private boolean choreMoving() {
      double var1 = this.method_23317() - this.field_6014;
      double var3 = this.method_23321() - this.field_5969;
      if (var1 * var1 + var3 * var3 > 2.5E-5 || this.field_42108.method_48566() > 0.1F || this.getSmoothTurnDirection() != 0) {
         this.choreMoveUntil = this.field_6012 + 8;
      }

      return this.field_6012 < this.choreMoveUntil;
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.geoCache;
   }

   public int displayedEnergy() {
      return this.hasEndlessCharge() ? 101 : this.getEnergy();
   }

   @Nullable
   public class_1296 method_5613(class_3218 world, class_1296 entity) {
      return null;
   }

   public yA getGoldieAura() {
      return this.goldieAura;
   }

   public String wakeHugLine() {
      return this.pickFrom(WAKE_HUG_LINES);
   }

   public void startHealCooldown(int ticks) {
      this.healReadyAge = this.field_6012 + ticks;
   }

   private void tickAchievements() {
      if (this.field_6012 % 20 == 0) {
         if (this.method_35057() instanceof class_3222 var1) {
            if (var1.method_37908() == this.method_37908()) {
               if (this.getMood() >= 100.0F && this.getAffection() >= 100.0F) {
                  e.grant(var1, e.CARING_CREATOR);
               }

               if (this.method_5858(var1) <= 576.0) {
                  this.ticksWithOwner += 20;
                  if (this.ticksWithOwner >= 144000) {
                     e.grant(var1, e.BELOVED_ROBOT);
                  }

                  if (this.ticksWithOwner >= 4320000) {
                     g.celebrate(var1, g.COMPANION, false);
                  }
               }
            }
         }
      }
   }

   public boolean hasCombatHeadroom(class_2338 spot) {
      return this.hasCombatHeadroom(class_243.method_24955(spot));
   }

   public void setDeepTalk(boolean value) {
      this.deepTalk = value;
   }

   public boolean isCarryLifting() {
      int var1 = this.carryTick();
      return var1 > 0 && var1 <= 60;
   }

   private void tickColdRain() {
      boolean var1 = this.method_37908().method_8419()
         && this.method_37908().method_8311(this.method_24515())
         && !this.isHeldStill()
         && !this.isLyingInBed()
         && !this.method_6172()
         && !this.isStormScared()
         && this.method_5968() == null
         && this.getWorkAnim() == 0
         && this.method_5942().method_6357();
      if (!var1) {
         this.shiverTimer = 0;
      } else {
         if (--this.shiverTimer <= 0) {
            this.shiverTimer = 80;
            this.requestAction("shiver");
         }

         if (--this.coldTalkTimer <= 0) {
            this.coldTalkTimer = 800 + this.method_6051().method_43048(1000);
            this.speakToOwner(COLD_LINES[this.method_6051().method_43048(COLD_LINES.length)], 600);
         }
      }
   }

   public String[] moduleLinePool(Ct kind) {
      return switch (kind) {
         case SNIPER -> this.sniperModuleLinePool();
         case LOOT -> LOOT_MODULE_LINES;
         case FLAMETHROWER -> FLAMETHROWER_MODULE_LINES;
         case FAST_ROCKETS -> FAST_ROCKETS_MODULE_LINES;
         case FORCE_SHIELD -> FORCE_SHIELD_MODULE_LINES;
         case UNIVERSAL -> UNIVERSAL_MODULE_LINES;
      };
   }

   private void setPupilDilation(int dilation) {
      int var2 = zV.clamp(dilation);
      if (var2 != this.getPupilDilation()) {
         this.field_6011.method_12778(PUPIL_DILATION, (byte)var2);
      }
   }

   public void setProtection(int value) {
      this.field_6011.method_12778(PROTECTION, (byte)class_3532.method_15340(value, 0, 100));
   }

   public byte getChore() {
      return (byte)((Byte)this.field_6011.method_12789(CHORE) & 7);
   }

   public void scheduleContactEvent(int at, Consumer<class_3222> run) {
      this.contactEvents.add(new tg(at, run));
   }

   public void method_6043() {
      if (!this.method_6172() && !this.method_24345() && !this.isLyingInBed() && !this.isHeldStill()) {
         if (!this.isDucking()) {
            super.method_6043();
         }
      }
   }

   public String rigId() {
      return this.bodyId();
   }

   public float getEyelidLowerCloseY() {
      return -1.2F;
   }

   public boolean isBuffReady() {
      return this.field_6012 >= this.buffReadyAge;
   }

   protected String[] giftLinePool(th tier) {
      return switch (tier) {
         case FLOWER -> GIFT_LINES_FLOWER;
         case EMERALD -> GIFT_LINES_EMERALD;
         case DIAMOND -> GIFT_LINES_DIAMOND;
         case NETHERITE -> GIFT_LINES_NETHERITE;
      };
   }

   public void applyStyleDefaults(GirlStyle style) {
      if (style == GirlStyle.FEXA_ROCKSTAR) {
         this.setGlowingHearts(true);
      }
   }

   private void beginSceneClosing() {
      if (!this.sceneClosing) {
         this.sceneClosing = true;
         this.complexAnimTicks = 30;
         if (this.method_37908() instanceof class_3218 var1 && this.sceneAsker != null) {
            class_3222 var3 = var1.method_8503().method_3760().method_14602(this.sceneAsker);
            if (var3 != null) {
               Ev.sendSceneEnd(var3);
            }
         }
      }
   }

   private int focusedBlockLight() {
      class_1937 var1 = this.method_37908();
      class_2338 var2 = this.pupilFocusPos();
      class_2680 var3 = var1.method_8320(var2);
      return Math.max(var1.method_8314(class_1944.field_9282, var2), var3.method_26213());
   }

   private static RawAnimation choreAnimation(byte chore, byte work, boolean moving, String girl) {
      String var4 = tp.mopRig(girl);

      return switch (workx) {
         case 10 -> RawAnimation.begin().thenLoop(careLoop(moving ? "animation.bonfie.clean_sweep_walk" : "animation.bonfie.clean_sweep", girl));
         case 11 -> RawAnimation.begin().thenLoop(careLoop("animation.bonfie.clean_wipe", girl));
         case 12 -> RawAnimation.begin().thenLoop(careLoop("animation.bonfie.clean_water", girl));
         case 13 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_mop_down_">(var4));
         case 14 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_mop_up_">(var4));
         case 15 -> RawAnimation.begin().thenLoop(careLoop(moving ? "animation.bonfie.clean_sweep_tight_walk" : "animation.bonfie.clean_sweep_tight", girl));
         case 16 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_wipe_wall_">(girl));
         case 17 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_mop_">(var4));
         case 18 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_mop_crawl_">(var4));
         case 19 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_dust_low_">(girl));
         case 20 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_dust_mid_">(girl));
         case 21 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_dust_high_">(girl));
         case 22 -> RawAnimation.begin()
            .thenPlayAndHold(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_mop_hard_">(var4));
         case 23 -> RawAnimation.begin()
            .thenLoop(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_dust_box_">(girl));
         default -> {
            switch (chore) {
               case 1:
                  yield RawAnimation.begin().thenLoop(careLoop(moving ? "animation.bonfie.clean_sweep_walk" : "animation.bonfie.clean_sweep", girl));
                  break;
               case 2:
               case 4:
                  yield RawAnimation.begin().thenLoop(careLoop(moving ? "animation.bonfie.clean_cloth_walk" : "animation.bonfie.clean_cloth_hold", girl));
                  break;
               case 3:
                  yield RawAnimation.begin().thenLoop(careLoop(moving ? "animation.bonfie.clean_can_walk" : "animation.bonfie.clean_can_hold", girl));
                  break;
               case 5:
                  yield RawAnimation.begin()
                     .thenLoop(
                        moving
                           ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_duster_walk_">(girl)
                           : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.clean_duster_hold_">(girl)
                     );
                  break;
               default:
                  yield null;
            }
         }
      };
   }

   public class_2350 getTunnelDirection() {
      return this.work.getTunnelDirection();
   }

   private int brightestVisibleItem() {
      int var1 = 0;
      class_1657 var2 = this.method_35057() instanceof class_1657 var3 ? var3 : null;
      if (var2 != null && var2.method_37908() == this.method_37908() && this.method_6057(var2) && this.looksAt(var2.method_33571(), 0.92)) {
         var1 = Math.max(pupilItemLight(var2.method_6047()), pupilItemLight(var2.method_6079()));
      }

      for (class_1542 var5 : this.method_37908()
         .method_8390(
            class_1542.class,
            this.method_5829().method_1014(8.0),
            item -> item.method_5805()
               && !item.method_6983().method_7960()
               && pupilItemLight(item.method_6983()) > 0
               && this.method_6057(item)
               && this.looksAt(item.method_19538().method_1031(0.0, item.method_17682() * 0.5, 0.0), 0.9)
         )) {
         var1 = Math.max(var1, pupilItemLight(var5.method_6983()));
      }

      return var1;
   }

   public int getFoldedEars() {
      return (Byte)this.field_6011.method_12789(POPPI_FOLDED_EARS) & 3;
   }

   public boolean method_6113() {
      return (Boolean)this.field_6011.method_12789(SLEEPING);
   }

   public void startTempLie(int ticks) {
      this.autoLieTicks = Math.max(this.autoLieTicks, ticks);
   }

   public boolean isBirthdayActive() {
      return (Boolean)this.field_6011.method_12789(BIRTHDAY_ACTIVE);
   }

   public String[] tongueLinePool() {
      return TONGUE_LINES;
   }

   public boolean isReactorUpgraded() {
      return this.reactorUpgraded;
   }

   public boolean isContactRepeatOpen() {
      return this.contactPromptOpen;
   }

   public boolean setTouchLying(boolean lie) {
      if (this.method_37908().field_9236 || !this.canTouchLie()) {
         return false;
      } else if (lie) {
         if (!this.isComplexAnimationPlaying() && this.canStartComplexAnimation()) {
            this.complexAnimTicks = Integer.MAX_VALUE;
            this.complexAnimYaw = this.field_6283;
            this.setComplexAnimation((byte)5);
            this.enforceComplexAnimationStillness();
            this.method_5942().method_6340();
            return true;
         } else {
            return false;
         }
      } else if (!this.isTouchLying()) {
         return false;
      } else {
         this.complexAnimTicks = this.touchSideSit() ? 49 : 88;
         this.setComplexAnimation((byte)6);
         return true;
      }
   }

   public byte sceneGirlId() {
      return this.sceneGirl();
   }

   private void tickContactSequence() {
      if (this.contactPhase == 0) {
         boolean var9 = this.sleepWalkTarget != null || this.sleepHold;
         if ((Boolean)this.field_6011.method_12789(IN_CONTACT) != var9) {
            this.field_6011.method_12778(IN_CONTACT, var9);
         }
      } else {
         class_3222 var1 = this.getContactPlayer();
         if (var1 != null && var1.method_5805() && !(this.method_5858(var1) > 576.0)) {
            this.contactTicks++;
            if (this.contactPhase == 1) {
               double var2 = var1.method_23317() - this.method_23317();
               double var4 = var1.method_23321() - this.method_23321();
               boolean var6 = Math.abs(var1.method_23318() - this.method_23318()) <= 0.34;
               boolean var7 = var2 * var2 + var4 * var4 <= this.contactReach * this.contactReach && var6;
               int var8 = this.contactSlowApproach ? 240 : 60;
               if (var7 || this.contactTicks > var8) {
                  this.method_5942().method_6340();
                  if (!var7) {
                     this.levelWithPlayer(var1);
                  }

                  Ev.performContactGesture(this, var1, this.contactAction);
               }
            } else {
               if (this.contactTicks == this.contactRepeatAt && this.contactRepeatAnim != null) {
                  this.requestActionForced(this.contactRepeatAnim);
               }

               if (this.contactFace != null && this.contactTicks == this.contactFaceAt) {
                  this.triggerContactFace(this.contactFace, this.contactFaceTicks);
               }

               for (tg var3 : List.copyOf(this.contactEvents)) {
                  if (var3.at() == this.contactTicks) {
                     var3.run().accept(var1);
                  }
               }

               if (this.contactSound != null && this.contactSoundTicks != null) {
                  for (int var5 : this.contactSoundTicks) {
                     if (this.contactTicks == var5) {
                        this.method_37908()
                           .method_43128(
                              null,
                              this.method_23317(),
                              this.method_23318(),
                              this.method_23321(),
                              this.contactSound,
                              class_3419.field_15254,
                              this.contactSoundVolume,
                              this.contactSoundPitch
                           );
                     }
                  }
               }

               if (this.contactPromptAt >= 0 && this.contactTicks == this.contactPromptAt && !this.contactPromptOpen) {
                  this.contactPromptOpen = true;
                  Ev.sendContactPrompt(var1, true);
               }

               if (this.contactPromptAt >= 0 && this.contactTicks >= this.contactPromptAt && (Byte)this.field_6011.method_12789(SCENE_CLIP) == 1) {
                  this.field_6011.method_12778(SCENE_CLIP, (byte)0);
               }

               if (this.contactTicks >= this.contactHoldTicks) {
                  this.clearContactSequence();
               }
            }
         } else {
            this.clearContactSequence();
         }
      }
   }

   public class_2338 roomCentre(RoomStatus status) {
      BI var2 = BL.forOwner(this);
      return var2 == null ? null : var2.nearestRoom(status, this.method_24515());
   }

   public float getEyelidCloseY() {
      return 1.4F;
   }

   public void setFestiveHatHidden(boolean value) {
      this.field_6011.method_12778(FESTIVE_HAT_HIDDEN, value);
   }

   public Dh getTalkNotes() {
      return this.talkNotes;
   }

   public void skipScene(int ticks) {
      if (this.sceneNumber > 0 && this.isComplexAnimationPlaying() && !this.sceneClosing) {
         if (ticks > 0 && this.sceneGirl() == 5 && GX.isLoopStage(this.sceneGirl(), this.sceneNumber, this.sceneStage)) {
            this.nextSceneStage();
         } else {
            int var2 = ticks;

            while (var2 > 0 && this.sceneNumber > 0) {
               if (this.complexAnimTicks > var2) {
                  this.complexAnimTicks -= var2;
                  return;
               }

               var2 -= Math.max(0, this.complexAnimTicks);
               this.advanceSceneStage();
               if (this.sceneClosing) {
                  return;
               }
            }
         }
      }
   }

   public void setFestiveHatColor(int value) {
      this.field_6011.method_12778(FESTIVE_HAT_COLOR, Math.max(0, Math.min(Cd.values().length, value)));
   }

   private void receiveGift(class_1657 player, class_1799 stack, th tier) {
      this.receiveGift(player, stack, tier, true);
   }

   protected void showHurtFace(class_1282 source) {
      this.triggerAngryFace(source.method_5529() instanceof class_1657 ? 90 : 45);
   }

   public int oreSmeltSecondsLeft() {
      return Math.max(0, (this.oreSmeltReadyAge - this.field_6012) / 20);
   }

   private void tickNoticing() {
      if (!this.method_37908().field_9236) {
         if (this.field_6012 % 10 == 0) {
            if (!this.method_6113() && !this.isLyingInBed() && !this.inContactSequence()) {
               this.noticeStare();
               this.noticeSister();
               this.noticeOwnFocus();
            }
         }
      }
   }

   public Optional<class_2338> getGazePoint() {
      return (Optional<class_2338>)this.field_6011.method_12789(GAZE_POS);
   }

   public void setRangedWeapon(boolean value) {
      this.field_6011.method_12778(RANGED_WEAPON, value);
   }

   public void setPattyGame(byte game) {
      this.field_6011.method_12778(PATTY_GAME, game);
   }

   public void setPattySeed(int seed) {
      this.field_6011.method_12778(PATTY_SEED, seed);
   }

   public class_124 chatColor() {
      return class_124.field_1076;
   }

   public void requestSmoothTurnYaw(float yaw, float maxStep, int holdTicks) {
      if (this.usesSmoothTurning()) {
         this.smoothTurnTarget = class_3532.method_15393(yaw);
         this.smoothTurnMaxStep = class_3532.method_15363(maxStep, 3.0F, 8.0F);
         this.smoothTurnTargetUntil = this.field_6012 + Math.max(1, holdTicks);
      }
   }

   protected String pickFrom(String[] pool) {
      return pool[this.method_6051().method_43048(pool.length)];
   }

   private class_2338 pupilFocusPos() {
      class_1297 var1 = this.method_37908().method_8469(this.getGazeEntityId());
      return var1 != null
         ? var1.method_24515()
         : this.getGazePoint().orElseGet(() -> class_2338.method_49638(this.method_33571().method_1019(this.method_5828(1.0F).method_1021(3.0))));
   }

   public void extendTalking(int ticks) {
      if (!this.method_37908().field_9236 && ticks > 0) {
         this.talkTicksLeft = Math.min(600, Math.max(0, this.talkTicksLeft) + ticks);
         this.field_6011.method_12778(TALK, this.talkTicksLeft);
      }
   }

   public byte getDancing() {
      return (Byte)this.field_6011.method_12789(DANCING);
   }

   public AD getSawmillSite() {
      return this.work.getSawmill();
   }

   public boolean inContactSequence() {
      return (Boolean)this.field_6011.method_12789(IN_CONTACT);
   }

   public int lapGlanceUntil() {
      return this.lapGlanceUntil;
   }

   public sn getDirectorHold() {
      return this.directorHold;
   }

   public void clearPoseRequest() {
      this.poseRequestUntil = -1;
   }

   private boolean enforceDlc() {
      if (this.method_37908() instanceof class_3218 var1) {
         if (this instanceof xY var4) {
            if (var4.getVariant().isAvailable()) {
               return false;
            } else if (this.method_6139() != null) {
               return false;
            } else {
               tE.forget(var1.method_8503(), this.method_5667());
               this.method_31472();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void clearTunnelCenter() {
      this.work.clearTunnelCenter();
   }

   public void scheduleContactSounds(class_3414 sound, int... ticks) {
      this.scheduleContactSounds(sound, 0.8F, 1.35F, ticks);
   }

   public boolean isHomeInThisWorld() {
      return this.homePos != null && (this.homeWorld == null || this.homeWorld.equals(this.method_37908().method_27983()));
   }

   private void syncUniversalAttribute(class_1320 attribute, UUID id, String name, double amount, boolean installed) {
      class_1324 var7 = this.method_5996(attribute);
      if (var7 != null) {
         class_1322 var8 = var7.method_6199(id);
         if (installed && (var8 == null || var8.method_6186() != amount)) {
            if (var8 != null) {
               var7.method_6200(id);
            }

            var7.method_26837(new class_1322(id, name, amount, class_1323.field_6328));
         } else if (!installed && var8 != null) {
            var7.method_6200(id);
         }
      }
   }

   public void setSmoothTurnDirection(int direction) {
      if (!this.method_37908().field_9236) {
         byte var2 = (byte)class_3532.method_15340(direction, -1, 1);
         if ((Byte)this.field_6011.method_12789(SMOOTH_TURN_DIRECTION) != var2) {
            this.field_6011.method_12778(SMOOTH_TURN_DIRECTION, var2);
         }
      }
   }

   public int sceneAffectionNeeded(int scene) {
      return Math.round(GX.requiredAffection(this.sceneGirl(), scene));
   }

   private boolean sceneBlocksAction(String anim) {
      if (Gn.active(this)) {
         return true;
      } else if (GW.active(this)) {
         return true;
      } else if (this.prelude != null && !this.preludeFiring) {
         return true;
      } else {
         byte var2 = (Byte)this.field_6011.method_12789(SCENE_CLIP);
         if (var2 == 3) {
            return !anim.equals("sleep_lie_down");
         } else if (var2 == 2) {
            return !anim.equals("sleep_sit_bed") && !anim.equals("sleep_sit_turn_l") && !anim.equals("sleep_sit_turn_r");
         } else if (this.contactPhase != 2) {
            return false;
         } else {
            ContactGesture var3 = ContactGesture.byId(this.contactAction);
            return (var3 == null || !anim.equals(var3.girlClipFor(this))) && !anim.equals(this.contactRepeatAnim);
         }
      }
   }

   public void setAuthoredRestState(class_2487 state) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(AUTHORED_REST, state.method_10553());
      }
   }

   public FaceTemperament faceTemperament() {
      return FaceTemperament.forGirl(this.girlAssetId());
   }

   public boolean isEarLowered() {
      return (Boolean)this.field_6011.method_12789(EAR_LOWERED);
   }

   public byte getLapKind() {
      return (Byte)this.field_6011.method_12789(LAP_KIND);
   }

   public void updateFaceFromMood() {
      FaceEmotion var1 = this.pickFaceEmotion();
      this.setFaceEmotion(var1);
      this.setFacePower(this.pickFacePower(var1));
   }

   public boolean hasCurrentCombatHeadroom() {
      return this.hasFullHeadroom(this.method_23317(), this.method_23321());
   }

   public class_2561 chatLine(class_2561 text) {
      return class_2561.method_43473().method_10852(this.chatPrefixText()).method_10852(this.chatBody(text));
   }

   public byte getMakeupColor() {
      return (Byte)this.field_6011.method_12789(MAKEUP_COLOR);
   }

   private void tickTargetLeash() {
      if (this.field_6012 % 20 == 0) {
         class_1309 var1 = this.method_5968();
         if (var1 != null) {
            if (!var1.method_5805()) {
               this.method_5980(null);
            } else {
               class_1309 var2 = this.method_35057();
               if (var2 != null && !this.isMarkerHostile() && this.method_5858(var2) > 1024.0) {
                  this.method_5980(null);
                  this.method_19540(false);
               }
            }
         }
      }
   }

   public float damageMultiplier() {
      return (1.0F - 0.9F * (this.getProtection() / 100.0F)) / this.legendaryMultiplier();
   }

   private byte sceneGirl() {
      if (this.isBaseBonfie()) {
         return 2;
      } else if ("chiku".equals(this.girlAssetId())) {
         return 7;
      } else {
         if (this instanceof xY var1) {
            if (var1.getVariant() == CompanionVariant.MARIE) {
               return 1;
            }

            if (var1.getVariant() == CompanionVariant.RUBIE) {
               return 0;
            }

            if (var1.getVariant() == CompanionVariant.ELORA) {
               return 3;
            }

            if (var1.getVariant() == CompanionVariant.FRENNI) {
               return 4;
            }

            if (var1.getVariant() == CompanionVariant.CELESTIA) {
               return 5;
            }

            if (var1.getVariant() == CompanionVariant.FEXA) {
               return 6;
            }
         }

         return -1;
      }
   }

   public boolean hasRideMusic() {
      return this.ride.hasMusic();
   }

   public boolean isInPrelude() {
      return this.prelude != null;
   }

   public void endNovelScene(@Nullable class_243 returnTarget, float returnYaw) {
      this.novelPartner = null;
      this.novelTarget = null;
      this.novelReturnTarget = returnTarget;
      this.novelReturnYaw = returnYaw;
      this.setNovelPose((byte)0);
      this.method_5942().method_6340();
   }

   public boolean wantsFexaLie() {
      return this.field_6012 < this.fexaLieRequestUntil;
   }

   private void tickPathClearing() {
      if (this.method_5942().method_6357()) {
         this.stuckTicks = 0;
         this.lastPathX = this.method_23317();
         this.lastPathZ = this.method_23321();
      } else {
         boolean var1 = this.method_5968() != null;
         boolean var2 = this.getMode() == BonfieMode.GATHER;
         if (!var1 && !var2) {
            this.stuckTicks = 0;
         } else {
            double var3 = Math.hypot(this.method_23317() - this.lastPathX, this.method_23321() - this.lastPathZ);
            this.lastPathX = this.method_23317();
            this.lastPathZ = this.method_23321();
            if (var3 > 0.02) {
               this.stuckTicks = 0;
            } else if (++this.stuckTicks >= 12) {
               this.stuckTicks = 0;
               double var5;
               double var7;
               if (var1) {
                  var5 = this.method_5968().method_23317();
                  var7 = this.method_5968().method_23321();
               } else {
                  class_2338 var9 = this.method_5942().method_6355();
                  if (var9 != null) {
                     var5 = var9.method_10263() + 0.5;
                     var7 = var9.method_10260() + 0.5;
                  } else {
                     class_243 var10 = this.method_5720();
                     var5 = this.method_23317() + var10.field_1352;
                     var7 = this.method_23321() + var10.field_1350;
                  }
               }

               double var14 = var5 - this.method_23317();
               double var11 = var7 - this.method_23321();
               class_2350 var13 = Math.abs(var14) > Math.abs(var11)
                  ? (var14 > 0.0 ? class_2350.field_11034 : class_2350.field_11039)
                  : (var11 > 0.0 ? class_2350.field_11035 : class_2350.field_11043);
               xq.clearObstacleAhead(this, var13);
            }
         }
      }
   }

   public int veilSecondsLeft() {
      return Math.max(0, (this.veilReadyAge - this.field_6012) / 20);
   }

   protected void method_5865(class_1297 passenger, class_4738 positionUpdater) {
      if (this.method_5626(passenger)) {
         this.ride.placePassenger(passenger, positionUpdater);
      }
   }

   public boolean hasUniversalModule() {
      return this.modules.has(Ct.UNIVERSAL);
   }

   private void tickRestWarmth() {
      if (this.field_6012 % 600 == 0) {
         if (this.getMode() == BonfieMode.REST) {
            class_1309 var1 = this.method_35057();
            if (var1 != null && var1.method_5805()) {
               if (!(this.method_5858(var1) > 100.0)) {
                  Ed.onPositiveInteraction(this, 1.0F);
                  this.setMoodReason(MoodReason.TOGETHER);
               }
            }
         }
      }
   }

   public int getElectricBoltTarget() {
      return (Integer)this.field_6011.method_12789(ELECTRIC_BOLT_TARGET);
   }

   private void receiveReactorGift(class_1657 player, class_1799 stack) {
      this.reactorUpgraded = true;
      if (!player.method_31549().field_7477) {
         stack.method_7934(5);
      }

      Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.USEFUL), 15.0F);
      this.requestAction("gift_wow");
      this.triggerGiftWowFace(140);
      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
      String[] var3 = this.reactorLinePool();
      this.sayTo(player, var3[this.field_5974.method_43048(var3.length)]);
   }

   public void startApplesCooldown(int ticks) {
      this.applesReadyAge = this.field_6012 + ticks;
   }

   public int getSoftwareInstallPercent() {
      return (Byte)this.field_6011.method_12789(SOFTWARE_INSTALL);
   }

   public boolean isSmoothTurnLocked() {
      return this.isHeldStill()
         || this.method_6113()
         || this.isLyingInBed()
         || this.method_24345()
         || this.method_6172()
         || this.isStormScared()
         || this.isDancing()
         || this.isLeaningOnBlock()
         || this.hasRider()
         || this.isComplexAnimationPlaying()
         || this.isInNovelScene()
         || this.isHandInHand()
         || Gn.rigShown(this);
   }

   private class_1309 nearestPupilThreat() {
      List var1 = this.method_37908()
         .method_8390(
            class_1309.class,
            this.method_5829().method_1014(20.0),
            other -> other != this && other.method_5805() && isPupilThreat(other) && this.method_6057(other)
         );
      class_1309 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_1309 var6 : var1) {
         double var7 = this.method_5858(var6);
         if (var7 < var3) {
            var2 = var6;
            var3 = var7;
         }
      }

      return var2;
   }

   public void setFrostWalk(boolean value) {
      this.field_6011.method_12778(FROST_WALK, value);
   }

   public void resetPreludeSeen() {
      this.preludeSeen = 0;
   }

   public void showElectricBolt(int entityId, long endTick) {
      this.field_6011.method_12778(ELECTRIC_BOLT_TARGET, entityId);
      this.field_6011.method_12778(ELECTRIC_BOLT_END, endTick);
   }

   private void commentOnTarget(class_1309 target) {
      if (this.field_6012 >= this.nextCombatLineTick) {
         if (!target.method_5667().equals(this.lastCommentedTarget)) {
            if (tr.knows(target)) {
               if (!tr.isPeaceful(target.method_5864()) && (!(target instanceof class_1429) || target instanceof class_1569)) {
                  CompanionVariant var2 = this instanceof xY var3 ? var3.getVariant() : null;
                  String var5 = tr.pick(target, var2, this.method_6051());
                  if (var5 != null) {
                     this.lastCommentedTarget = target.method_5667();
                     this.nextCombatLineTick = this.field_6012 + 160;
                     this.speakToOwner(var5, 0);
                  }
               }
            }
         }
      }
   }

   public boolean method_6121(class_1297 target) {
      if (!this.prepareCombatPose()) {
         return false;
      } else {
         boolean var2 = super.method_6121(target);
         if (!this.method_37908().field_9236) {
            this.requestPunch();
            if (var2 && target instanceof class_1308 var3) {
               if (this.hasFlamethrowerModule()) {
                  this.igniteNearbyEnemies(var3);
               }

               if (!var3.method_5805()) {
                  this.doubleMobDrops(var3);
               }
            }
         }

         return var2;
      }
   }

   public void setChore(byte chore) {
      byte var2 = (byte)((Byte)this.field_6011.method_12789(CHORE) & -8 | chore & 7);
      if ((Byte)this.field_6011.method_12789(CHORE) != var2) {
         this.field_6011.method_12778(CHORE, var2);
      }
   }

   public void startVeilCooldown(int ticks) {
      this.veilReadyAge = this.field_6012 + ticks;
   }

   public boolean fishingTreasureMode() {
      return false;
   }

   public void setAaMode(boolean value) {
      this.field_6011.method_12778(AA_MODE, value);
   }

   public void sayTo(class_1657 player, class_2561 text) {
      this.sayTo(player, text, SpeechPriority.RESPONSE, null);
   }

   public boolean isInNovelScene() {
      return this.novelPartner != null;
   }

   public void onTimeSkipped(long ticks) {
      if (ticks > 0L && !this.method_37908().field_9236) {
         this.energy.addSkippedTicks(ticks);
         this.nightSleep.onTimeSkipped(ticks);
      }
   }

   public double getBoneResetTime() {
      return 4.0;
   }

   public void setFaceState(byte state) {
      this.field_6011.method_12778(FACE_STATE, state);
   }

   public int getSceneLook() {
      byte var1 = (Byte)this.field_6011.method_12789(SCENE_LOOK);
      return var1 >= 0 && var1 < 4 ? var1 : 0;
   }

   public boolean isElectricAegisVisible() {
      return this.method_37908().method_8510() < (Long)this.field_6011.method_12789(ELECTRIC_AEGIS_END);
   }

   private void tickIdleVoice() {
      if (--this.idleVoiceTimer <= 0) {
         this.idleVoiceTimer = 1200 + this.method_6051().method_43048(1800);
         if (this.method_6181()) {
            if (!this.isLyingInBed() && !this.isStormScared() && !this.isDancing()) {
               if (this.method_5968() == null && this.getWorkAnim() == 0) {
                  class_1657 var1 = this.method_37908().method_18460(this, 16.0);
                  if (var1 != null && !var1.method_7325() && !(this.method_5858(var1) > 256.0)) {
                     float var2 = 0.95F + this.method_6051().method_43057() * 0.12F;
                     this.method_5783(Hn.IDLE, 0.7F, var2);
                  }
               }
            }
         }
      }
   }

   public class_2487 getAuthoredRestState() {
      return (class_2487)this.field_6011.method_12789(AUTHORED_REST);
   }

   public long getElectricPulseStart() {
      return (Long)this.field_6011.method_12789(ELECTRIC_PULSE_START);
   }

   public void playGiggleSound() {
      float var1 = (0.95F + this.method_6051().method_43057() * 0.12F) * this.getVoicePitch();
      this.method_5783(Hn.GIGGLE, 0.9F, var1);
   }

   public int getTechFaults() {
      return (Integer)this.field_6011.method_12789(TECH_FAULTS);
   }

   private void spawnPetHeartParticle() {
      if (this.method_37908() instanceof class_3218 var1) {
         var1.method_14199(EW.CONTACT_HEART, this.method_23317(), this.method_23323(0.8), this.method_23321(), 1, 0.16, 0.16, 0.16, 0.008);
      }
   }

   public class_2338 getTunnelCenter() {
      return this.work.getTunnelCenter();
   }

   public boolean isLivsyWalk() {
      return (Boolean)this.field_6011.method_12789(LIVSY_WALK);
   }

   private boolean hasFullHeadroom(double x, double z) {
      return this.method_37908().method_8587(this, this.box(x, z, this.method_5864().method_17686()));
   }

   public class_1309 method_5642() {
      return this.method_31483() instanceof class_1657 var1 && var1 == this.method_35057() ? var1 : null;
   }

   public void setCareTask(BonfieCareTask task) {
      this.field_6011.method_12778(CARE_TASK, (byte)task.getId());
      this.method_5942().method_6340();
   }

   public void setLapStrokeSpot(byte spot) {
      this.field_6011.method_12778(LAP_STROKE_SPOT, spot);
   }

   public BonfieGatherTask getGatherTask() {
      return BonfieGatherTask.byId((Byte)this.field_6011.method_12789(GATHER_TASK));
   }

   public vv getFreeWill() {
      return this.freeWill;
   }

   public int getDetectRadiusIdx() {
      return this.detectRadiusIdx;
   }

   public void method_6154(int strength) {
      this.ride.chargeJump(strength);
   }

   public void setSquishHeldUntil(int until) {
      this.squishHeldUntil = until;
   }

   public void releaseCombatGestureWait() {
      this.rootedUntil = 0;
   }

   private static boolean isPunchAnimation(RawAnimation animation) {
      if (animation != ANIM_HIT_LEFT && animation != ANIM_HIT_RIGHT && animation != ANIM_UPPERCUT && animation != ANIM_PUNCH_ATTACK) {
         if (animation != null) {
            for (Stage var2 : animation.getAnimationStages()) {
               if ("animation.ari.fit_hit_left".equals(var2.animationName()) || "animation.ari.fit_hit_right".equals(var2.animationName())) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public void triggerShyBlush() {
      this.applyBlushFace(60);
   }

   public void setSoftwareInstallPercent(int percent) {
      if (!this.method_37908().field_9236) {
         byte var2 = (byte)Math.max(-1, Math.min(100, percent));
         if ((Byte)this.field_6011.method_12789(SOFTWARE_INSTALL) != var2) {
            this.field_6011.method_12778(SOFTWARE_INSTALL, var2);
         }
      }
   }

   private void tickCarryingRider() {
      this.ride.tick();
   }

   public String sleepInviteLine() {
      return this.pickFrom(SLEEP_INVITE_LINES);
   }

   public String[] adminHintLines() {
      return new String[]{
         "bonfie.entity.17",
         "bonfie.entity.18",
         "bonfie.entity.19",
         "bonfie.entity.20",
         "bonfie.entity.21",
         "bonfie.entity.22",
         "bonfie.entity.23",
         "bonfie.entity.24",
         "bonfie.entity.25",
         "bonfie.entity.26",
         "bonfie.entity.27",
         "bonfie.entity.28",
         "bonfie.entity.29",
         "bonfie.entity.30",
         "bonfie.entity.31",
         "bonfie.entity.32",
         "bonfie.entity.33"
      };
   }

   private boolean lowCeilingAlong(class_243 from, class_243 dir, double length) {
      for (double var5 = 0.4; var5 <= length + 1.0E-6; var5 += 0.4) {
         double var7 = from.field_1352 + dir.field_1352 * var5;
         double var9 = from.field_1350 + dir.field_1350 * var5;
         if (!this.hasFullHeadroom(var7, var9) && this.fitsDucked(var7, var9)) {
            return true;
         }
      }

      return false;
   }

   public String getCharacterInstruction() {
      return this.characterInstruction;
   }

   public void requestShowTongue() {
      if (this.canTakeFloorGesture()) {
         this.requestActionForced("show_tongue");
         this.field_6011.method_12778(SHOW_TONGUE_UNTIL, this.method_37908().method_8510() + lengthOf("show_tongue"));
         this.triggerKissFace(lengthOf("show_tongue"));
         this.triggerBlushFace(lengthOf("show_tongue"));
         if (this.method_35057() instanceof class_3222 var1) {
            String[] var3 = this.tongueLinePool();
            this.sayTo(var1, var3[this.method_6051().method_43048(var3.length)]);
         }
      }
   }

   public void speakAmbient(String poolId, String[] pool, int minGapTicks) {
      String var4 = co.pick(this, poolId, pool);
      if (var4 != null) {
         this.speakToOwner(class_2561.method_43471(var4), minGapTicks, SpeechPriority.AMBIENT, poolId);
      }
   }

   private void tickPupilDilation() {
      if (this.pupilSurpriseTicks > 0) {
         this.pupilSurpriseTicks--;
      }

      if (this.pupilLineTicks > 0 && --this.pupilLineTicks == 0) {
         this.pupilLineTarget = 0;
      }

      boolean var1 = this.tickPupilDanger();
      if (this.field_6012 % 10 == 0) {
         this.pupilBrightItemLight = this.brightestVisibleItem();
      }

      int var2 = this.method_37908().method_22339(this.method_24515());
      int var3 = Math.max(this.focusedBlockLight(), this.pupilBrightItemLight);
      int var4 = zV.target(var2, var3, this.looksAtSun(), this.pupilSurpriseTicks > 0, var1, this.pupilFeelingTarget());
      this.setPupilDilation(zV.step(this.getPupilDilation(), var4));
   }

   @Nullable
   public class_3222 getNovelPartner() {
      return this.novelPartner != null && this.method_37908() instanceof class_3218 var1
         ? var1.method_8503().method_3760().method_14602(this.novelPartner)
         : null;
   }

   private void tickTempPoses() {
      if (this.sitOnBlockRequestTicks > 0) {
         this.sitOnBlockRequestTicks--;
      }

      if (this.autoSitTicks > 0) {
         if (this.method_24345()) {
            if (--this.autoSitTicks <= 0) {
               this.method_24346(false);
               this.method_6179(false);
            }
         } else {
            this.autoSitTicks = 0;
         }
      }

      if (this.autoLieTicks > 0) {
         if (this.isLyingInBed()) {
            if (--this.autoLieTicks <= 0) {
               this.setLyingInBed(false);
            }
         } else {
            this.autoLieTicks = 0;
         }
      }
   }

   public void awaitTunnelDesignation() {
      this.work.awaitTunnelDesignation();
   }

   public boolean sceneUnlocked(int scene) {
      return this.getAffection() + 0.001F >= GX.requiredAffection(this.sceneGirl(), scene);
   }

   public int repairSecondsLeft() {
      return Math.max(0, (this.repairReadyAge - this.field_6012) / 20);
   }

   public void setStyleVariant(int value) {
      if (Gn.active(this) && value != this.getStyleVariant()) {
         Gn.requestStyleChange(this);
      } else {
         this.field_6011.method_12778(STYLE_VARIANT, (byte)Math.max(0, value));
      }
   }

   public float getMood() {
      return (Float)this.field_6011.method_12789(MOOD);
   }

   public void requestActionForced(String anim) {
      if (!this.sceneBlocksAction(anim)) {
         long var2 = this.actionBusyUntilTick;
         String var4 = this.lastActionAnim;
         long var5 = this.nextAmbientGestureTick;
         this.actionBusyUntilTick = 0L;
         this.lastActionAnim = null;
         this.nextAmbientGestureTick = 0L;
         if (!this.startAction(anim)) {
            this.actionBusyUntilTick = var2;
            this.lastActionAnim = var4;
            this.nextAmbientGestureTick = var5;
         } else {
            boolean var7 = yR.flightPreview(anim);
            if (ROOTED_GESTURES.contains(anim) || tI.isClip(anim) || var7) {
               this.rootedUntil = this.field_6012 + lengthOf(anim) + (var7 ? ACTION_CLIENT_TAIL : 0);
               this.method_5942().method_6340();
            }
         }
      }
   }

   public void enforceLyingStillness() {
      if (this.isLyingInBed()) {
         if (!this.hasLyingBedPose) {
            this.lyingBedX = this.method_23317();
            this.lyingBedY = this.method_23318();
            this.lyingBedZ = this.method_23321();
            this.lyingBedYaw = this.method_36454();
            this.lyingBedPitch = this.method_36455();
            this.hasLyingBedPose = true;
         }

         this.method_5942().method_6340();
         this.method_5980(null);
         this.method_19540(false);
         this.method_18799(class_243.field_1353);
         double var1 = this.method_23317() - this.lyingBedX;
         double var3 = this.method_23318() - this.lyingBedY;
         double var5 = this.method_23321() - this.lyingBedZ;
         if (var1 * var1 + var3 * var3 + var5 * var5 > 1.0E-4) {
            this.method_5808(this.lyingBedX, this.lyingBedY, this.lyingBedZ, this.lyingBedYaw, this.lyingBedPitch);
         } else {
            this.method_36456(this.lyingBedYaw);
            this.method_36457(this.lyingBedPitch);
         }

         this.method_5636(this.lyingBedYaw);
         this.method_5847(this.lyingBedYaw);
         this.field_5982 = this.lyingBedYaw;
         this.field_6004 = this.lyingBedPitch;
      }
   }

   private static int sceneLoopShift(int scene) {
      return scene <= 3 ? (scene - 1) * 8 : 25;
   }

   private boolean isTangle() {
      return this instanceof xY var1 && var1.getVariant() == CompanionVariant.TANGLE;
   }

   public void setElectricPulseWindow(long start, long end) {
      this.field_6011.method_12778(ELECTRIC_PULSE_START, start);
      this.field_6011.method_12778(ELECTRIC_PULSE_END, end);
   }

   public float getForceShieldRechargeProgress() {
      return ((Byte)this.field_6011.method_12789(FORCE_SHIELD_RECHARGE_PROGRESS) & 255) / 100.0F;
   }

   private int pupilFeelingTarget() {
      if (this.pupilLineTicks > 0) {
         return this.pupilLineTarget;
      } else if (this.kissFaceTicks > 0) {
         return 96;
      } else if (this.giftFaceTicks > 0) {
         return 88;
      } else if (this.petFaceTicks > 0 || this.physicalBreathTicks > 0) {
         return 82;
      } else if (this.flirtFaceTicks > 0 || this.slyFaceTicks > 0) {
         return 74;
      } else if (this.angryFaceTicks > 0) {
         return 26;
      } else {
         return this.thoughtFaceTicks > 0 ? 44 : 0;
      }
   }

   public int getPattyPlayer() {
      return (Integer)this.field_6011.method_12789(PATTY_PLAYER);
   }

   public void setLyingInBed(boolean value) {
      boolean var2 = this.isLyingInBed();
      if (value && !this.method_37908().field_9236) {
         this.field_6011.method_12778(LYING_POSE_YAW, this.method_36454());
      }

      this.field_6011.method_12778(LYING_IN_BED, value);
      if (value) {
         this.method_24346(false);
         this.method_6179(false);
         this.lyingBedX = this.method_23317();
         this.lyingBedY = this.method_23318();
         this.lyingBedZ = this.method_23321();
         this.lyingBedYaw = this.method_36454();
         this.lyingBedPitch = this.method_36455();
         this.hasLyingBedPose = true;
         this.method_5875(true);
         this.markBedOccupied(true);
         this.enforceLyingStillness();
      } else {
         this.hasLyingBedPose = false;
         this.method_5875(false);
         if (var2 && !this.method_37908().field_9236) {
            this.markBedOccupied(false);
            this.dismountFromBed();
         }
      }
   }

   protected String firstGreetingNodeId() {
      return "greet_first_1";
   }

   private double followAttackRangeSq() {
      return this.hasRangedWeapon() ? 625.0 : 196.0;
   }

   public int getLapStroke() {
      return (Integer)this.field_6011.method_12789(LAP_STROKE);
   }

   public FB getMusic() {
      return this.music;
   }

   public void setAaMissileView(boolean value) {
      this.field_6011.method_12778(AA_MISSILE_VIEW, value);
   }

   public void setPrelude(GK session) {
      this.prelude = session;
      if (session == null) {
         this.testFaceEmotion(null, 0);
      } else {
         this.method_5942().method_6340();
      }
   }

   public void setForceShieldCharges(int value) {
      this.field_6011.method_12778(FORCE_SHIELD_CHARGES, (byte)class_3532.method_15340(value, 0, 15));
   }

   private void beginDance(byte number) {
      this.setDancing(number);
      this.field_6011.method_12778(DANCE_START, (int)this.method_37908().method_8510());
   }

   public int getLapPlayerId() {
      return (Integer)this.field_6011.method_12789(LAP_PLAYER);
   }

   public String markerGoLine() {
      return MARKER_GO_LINES[this.field_5974.method_43048(MARKER_GO_LINES.length)];
   }

   private void receiveGift(class_1657 player, class_1799 stack, th tier, boolean announce) {
      this.onGiftAccepted(player, stack);
      if (!player.method_31549().field_7477) {
         stack.method_7934(1);
      }

      float var5 = this.relationship
         .diminish(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","gift_">(tier.name()), tier.mood, 36000);
      Ed.onPositiveInteraction(this, var5);
      Fo.recordFor(this, player, PlayerAction.GIFT);
      this.setMoodReason(MoodReason.GIFT);
      this.requestAction(tier.anim);
      if (announce) {
         this.sayTo(player, this.pickGiftLine(tier));
      }

      this.spawnHeartParticles();
      this.method_5783(Hn.GIFT, 1.0F, 1.0F);
      this.triggerPupilLine(88, 40 + Math.round(Math.min(120.0F, Math.max(0.0F, var5) * 8.0F)));
      if (tier == th.DIAMOND) {
         this.triggerFlirtFace(120);
      }

      if (tier == th.NETHERITE) {
         this.triggerGiftWowFace(160);
         this.triggerFlirtFace(240);
      }

      if (tier == th.DIAMOND || tier == th.NETHERITE) {
         this.remember(MemoryKind.GIFT);
      }
   }

   public String[] sniperModuleLinePool() {
      return SNIPER_MODULE_LINES;
   }

   public int getPupilDilation() {
      return (Byte)this.field_6011.method_12789(PUPIL_DILATION) & 0xFF;
   }

   public void method_6078(class_1282 source) {
      this.softwareInstall.cancel();
      if (!this.method_37908().field_9236 && this.method_37908() instanceof class_3218 var2) {
         tE.forget(var2.method_8503(), this.method_5667());
      }

      super.method_6078(source);
   }

   private void tickPersonalGesture() {
      if (--this.personalGestureTimer <= 0) {
         this.personalGestureTimer = 100;
         BonfieMode var1 = this.getMode();
         if (var1 == BonfieMode.FOLLOW || var1 == BonfieMode.GUARD || var1 == BonfieMode.CARETAKER || var1 == BonfieMode.GATHER) {
            if (!this.isHeldStill() && !this.method_24345() && !this.method_6172() && !this.isLyingInBed() && !this.isDancing()) {
               if (this.method_5942().method_6357() && this.method_5968() == null) {
                  if (this.getWorkAnim() == 0 && this.getChore() == 0 && !this.cookScene) {
                     class_1309 var2 = this.method_35057();
                     if (var2 != null && var2.method_37908() == this.method_37908() && !(this.method_5858(var2) > 256.0)) {
                        if (this.playIdleGesture() != null) {
                           this.personalGestureTimer = 500 + this.method_6051().method_43048(500);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void setSleepScenePose(int pose) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(SCENE_CLIP, (byte)pose);
      }
   }

   public boolean isBeingDismantled() {
      return this.prelude != null && this.prelude.isDismantle();
   }

   public boolean hasCombatHeadroom(class_243 feet) {
      double var2 = this.method_5864().method_17685() * 0.5 - 0.02;
      return this.method_37908()
         .method_8587(
            this,
            new class_238(
               feet.field_1352 - var2,
               feet.field_1351 + 0.51,
               feet.field_1350 - var2,
               feet.field_1352 + var2,
               feet.field_1351 + this.method_5864().method_17686(),
               feet.field_1350 + var2
            )
         );
   }

   public void setLootPickup(boolean on) {
      this.field_6011.method_12778(LOOT_PICKUP, on);
   }

   public double rangedFollowAttackRange() {
      return 25.0;
   }

   public boolean isDucking() {
      return (Boolean)this.field_6011.method_12789(DUCKING);
   }

   private void tickPassiveRegen() {
      if (this.field_6012 % (20 / this.legendaryMultiplier()) == 0) {
         if (this.field_6012 - this.lastDamagedTick >= 100) {
            if (this.method_6032() < this.method_6063()) {
               this.method_6025(this.reactorUpgraded ? 4.0F : 2.0F);
            }
         }
      }
   }

   public void triggerWarmBlushFace(int ticks) {
      this.applyBlushFace(ticks);
   }

   public boolean isActionPlaying() {
      return this.field_6012 < this.actionBusyUntilTick;
   }

   public boolean wantsPose() {
      return this.field_6012 < this.poseRequestUntil;
   }

   public uv getAttentionMemory() {
      return this.attentionMemory;
   }

   public void markDirectTouch(class_1657 player) {
      this.markMenuFocus(player);
      this.directTouchUntil = this.field_6012 + 60;
   }

   public boolean isPoweredOff() {
      return this.isAwaitingBoot() || this.getEnergy() <= 0 || this.method_6113();
   }

   public void setNightWatchCount(int value) {
      this.nightWatchCount = value;
   }

   public xw getElectric() {
      return this.electric;
   }

   public String sleepSettleLine() {
      return this.pickFrom(SLEEP_SETTLE_LINES);
   }

   public boolean isTouchLying() {
      return (Byte)this.field_6011.method_12789(COMPLEX_ANIM) == 5;
   }

   public void setLapGlanceUntil(int worldTime) {
      this.lapGlanceUntil = worldTime;
   }

   public byte getRequestedChore() {
      return this.requestedChore;
   }

   private int rollSitPose() {
      int var1 = this.requestedSitPose >= 0 ? this.requestedSitPose : this.randomSitPose();
      this.requestedSitPose = -1;
      return var1;
   }

   public float getPattyYaw() {
      return (Float)this.field_6011.method_12789(PATTY_YAW);
   }

   public byte getWorkAnim() {
      return (Byte)this.field_6011.method_12789(WORK_ANIM);
   }

   private boolean lowCeilingAhead() {
      class_243 var1 = new class_243(this.method_23317(), 0.0, this.method_23321());
      double var2 = 2.4;
      class_11 var4 = this.method_5942().method_6345();
      if (var4 != null && !var4.method_46()) {
         for (int var10 = var4.method_39(); var10 < var4.method_38() && var2 > 0.0; var10++) {
            class_243 var11 = var4.method_47(this, var10);
            class_243 var7 = new class_243(var11.field_1352, 0.0, var11.field_1350);
            double var8 = var7.method_1022(var1);
            if (!(var8 < 0.001)) {
               if (this.lowCeilingAlong(var1, var7.method_1020(var1).method_1021(1.0 / var8), Math.min(var8, var2))) {
                  return true;
               }

               var2 -= var8;
               var1 = var7;
            }
         }

         return false;
      } else {
         class_243 var5 = this.method_18798();
         double var6 = Math.sqrt(var5.field_1352 * var5.field_1352 + var5.field_1350 * var5.field_1350);
         return var6 < 0.02 ? false : this.lowCeilingAlong(var1, new class_243(var5.field_1352 / var6, 0.0, var5.field_1350 / var6), 1.6);
      }
   }

   public boolean isBaseBonfie() {
      return this.method_5864() == tU.BONFIE;
   }

   public void setRequestedChore(byte chore) {
      this.requestedChore = chore;
   }

   public boolean acceptsSpecialGifts() {
      return true;
   }

   public void setFishState(byte state, @Nullable class_2338 bobber) {
      if ((Byte)this.field_6011.method_12789(FISH_STATE) != state) {
         this.field_6011.method_12778(FISH_STATE, state);
      }

      Optional var3 = Optional.ofNullable(bobber);
      if (!((Optional)this.field_6011.method_12789(FISH_BOBBER)).equals(var3)) {
         this.field_6011.method_12778(FISH_BOBBER, var3);
      }
   }

   private void setComplexAnimation(byte animation) {
      if ((Byte)this.field_6011.method_12789(COMPLEX_ANIM) != animation) {
         this.field_6011.method_12778(COMPLEX_ANIM, animation);
      }
   }

   public int nextLapStroke() {
      return this.nextLapStroke;
   }

   public boolean testCarrotSnack(class_1657 player, boolean gold) {
      return this.startCarrotSnack(player, gold);
   }

   public boolean isSittingOnLedge() {
      class_1937 var1 = this.method_37908();
      class_2338 var2 = this.method_24515().method_10074();
      if (!var1.method_8320(var2).method_26206(var1, var2, class_2350.field_11036)) {
         return false;
      } else {
         class_2350 var3 = class_2350.method_10150(this.field_6283);
         class_2338 var4 = this.method_24515().method_10093(var3);
         return isFreeForLegs(var1, var4) && isFreeForLegs(var1, var4.method_10074());
      }
   }

   public boolean isSceneOwner(class_1657 player) {
      return !this.sceneParts.isEmpty() && this.sceneAsker != null && player != null && this.sceneAsker.equals(player.method_5667());
   }

   protected boolean method_5818(class_1297 passenger) {
      if (!this.supportsShoulderRide() && !this.isCarryingInArms()) {
         return false;
      } else if (passenger instanceof FT) {
         return this.hasRider();
      } else {
         for (class_1297 var3 : this.method_5685()) {
            if (!(var3 instanceof FT)) {
               return false;
            }
         }

         return true;
      }
   }

   public void setDisagreementAllowed(boolean value) {
      this.allowDisagreement = value;
   }

   public boolean isSniperMode() {
      return this.hasSniperModule() && (Boolean)this.field_6011.method_12789(SNIPER_MODE);
   }

   private static int pupilItemLight(class_1799 stack) {
      if (stack.method_7960()) {
         return 0;
      } else {
         class_1792 var1 = stack.method_7909();
         int var2 = var1 instanceof class_1747 var3 ? var3.method_7711().method_9564().method_26213() : 0;
         if (var1 == class_1802.field_8601
            || var1 == class_1802.field_28659
            || var1 == class_1802.field_28410
            || var1 == class_1802.field_8894
            || var1 == class_1802.field_8183
            || var1 == class_1802.field_8135
            || var1 == class_1802.field_8137
            || var1 == class_1802.field_8301
            || var1 == class_1802.field_8814
            || var1 == class_1802.field_8187) {
            var2 = Math.max(var2, 12);
         }

         return var2;
      }
   }

   public void setMode(BonfieMode mode) {
      this.field_6011.method_12778(MODE, (byte)mode.getId());
      if (this.method_5942() != null) {
         this.method_5942().method_6340();
      }

      this.stopLeaning();
      if (this.homePos == null && mode != BonfieMode.FOLLOW && mode != BonfieMode.RIDE) {
         this.setHomePos(this.method_24515());
      }
   }

   public float getNovelReturnYaw() {
      return this.novelReturnYaw;
   }

   public boolean isSmoothTurnAligned(float yaw, float tolerance) {
      return !this.usesSmoothTurning() || wV.isAligned(this.method_43078(), yaw, tolerance) && wV.isAligned(this.method_36454(), yaw, tolerance);
   }

   public boolean method_5753() {
      return true;
   }

   public void speakToOwner(String key, int minGapTicks) {
      this.speakToOwner(class_2561.method_43471(key), minGapTicks);
   }

   protected void method_6087(class_1297 entity) {
      if (!this.isInPairScene() && !GW.collisionHeld(this)) {
         super.method_6087(entity);
      }
   }

   public int getEnergy() {
      return (Byte)this.field_6011.method_12789(ENERGY) & 0xFF;
   }

   public void setSniperMode(boolean value) {
      this.field_6011.method_12778(SNIPER_MODE, value && this.hasSniperModule());
   }

   public boolean isRideRunning() {
      return (Boolean)this.field_6011.method_12789(RIDE_RUN);
   }

   public void setMobMarker(class_1309 mob) {
      this.field_6011.method_12778(MARKER_POS, Optional.of(mob.method_24515()));
      this.field_6011.method_12778(MARKER_HOSTILE, true);
      this.markerTargetUuid = mob.method_5667();
      this.method_5980(mob);
   }

   public void setLapKind(byte kind) {
      this.field_6011.method_12778(LAP_KIND, kind);
   }

   public boolean hasLootModule() {
      return this.modules.has(Ct.LOOT);
   }

   public void sayTo(class_1657 player, String key) {
      this.sayTo(player, class_2561.method_43471(key));
   }

   public boolean isFestiveHatHidden() {
      return (Boolean)this.field_6011.method_12789(FESTIVE_HAT_HIDDEN);
   }

   public void setDurability(int value) {
      this.field_6011.method_12778(DURABILITY, (byte)class_3532.method_15340(value, 0, 100));
   }

   public void setPattyStart(int worldTime) {
      this.field_6011.method_12778(PATTY_START, worldTime);
   }

   protected String[] reactorLinePool() {
      return REACTOR_LINES;
   }

   public boolean tellRideStory(class_1657 rider) {
      return this.ride.tellStory(rider);
   }

   public boolean isForceShieldFlashing() {
      return this.field_6012 < (Integer)this.field_6011.method_12789(FORCE_SHIELD_FLASH_UNTIL);
   }

   public void setEnergyDrainFrozen(boolean v) {
      this.energyDrainFrozen = v;
   }

   public String contactLine(String action) {
      if (this.contactLineOverride != null) {
         String var2 = this.contactLineOverride;
         this.contactLineOverride = null;
         return var2;
      } else {
         return switch (action) {
            case "hug", "her_hug" -> this.pickFrom(HUG_LINES);
            case "pet" -> this.pickFrom(PET_CONTACT_LINES);
            case "handshake" -> this.pickFrom(HANDSHAKE_LINES);
            case "kiss" -> this.pickFrom(KISS_LINES);
            case "touch_chest" -> this.pickFrom(CHEST_LINES);
            case "scratch_ear" -> this.pickFrom(EAR_LINES);
            case "rub_belly" -> this.pickFrom(BELLY_LINES);
            case "spank" -> this.pickFrom(SPANK_LINES);
            case "scratch_tail" -> this.pickFrom(TAIL_LINES);
            case "pat_me" -> this.pickFrom(PAT_ME_LINES);
            default -> null;
         };
      }
   }

   public long getElectricBoltEnd() {
      return (Long)this.field_6011.method_12789(ELECTRIC_BOLT_END);
   }

   private void tickChoreRelease() {
      byte var1 = this.getChore();
      boolean var2 = isMopKneelWork(this.getWorkAnim());
      if (var1 == 0 && !var2) {
         this.choreReleaseAge = 0;
      } else {
         boolean var3 = this.choreReleaseAge > 0 && this.field_6012 >= this.choreReleaseAge;
         boolean var4 = this.choreReleaseAge <= 0 && this.field_6012 - this.choreGoalTickAge > 10;
         boolean var5 = this.choreReleaseAge > 0 && this.isInPairScene();
         if (var3 || var4 || var5) {
            this.choreReleaseAge = 0;
            if (var1 != 0) {
               this.setChore((byte)0);
            }

            if (var2) {
               this.setWorkAnim((byte)0);
            }
         }
      }
   }

   public boolean isTouchPoseActive() {
      byte var1 = (Byte)this.field_6011.method_12789(COMPLEX_ANIM);
      return var1 == 5 || var1 == 6;
   }

   public boolean hasRider() {
      return this.method_5642() != null;
   }

   private void armNextIdleSmile() {
      this.nextIdleSmileTick = this.field_6012 + 20 * (15 + this.method_6051().method_43048(6));
   }

   public void refuseWithMessage(class_2561 message) {
      this.setMoodReason(MoodReason.REFUSED);
      this.requestAction("refuse");
      if (this.method_35057() instanceof class_3222 var2) {
         this.sayTo(var2, message);
      }
   }

   public void triggerDynamicSmile() {
      if (!this.method_37908().field_9236 && !this.method_6113()) {
         this.dynamicSmileQueued = true;
         if (!this.isTalking() && this.getFaceEmotion() != FaceEmotion.KISS) {
            this.startDynamicSmile();
         }
      }
   }

   public void setPattyPlayer(int id) {
      this.field_6011.method_12778(PATTY_PLAYER, id);
   }

   private static Map<String, Integer> buildActionLengths() {
      HashMap var0 = new HashMap();
      String[] var1 = new String[]{
         "belly_rub",
         "blow_kiss",
         "bonfie_curtsy",
         "bonfie_reach_up",
         "bonfie_shy_sway",
         "bonfie_sparkle_jump",
         "bonfie_twirl",
         "chiku_bounce",
         "chiku_clap",
         "chiku_flap",
         "chiku_peck",
         "chiku_sniff",
         "chiku_spin",
         "chiku_stir",
         "chiku_taste",
         "chiku_tiptoe",
         "chiku_wing_shake",
         "cook",
         "cry",
         "her_hug",
         "her_hug_long",
         "drink",
         "ear_twitch_both",
         "ear_twitch_left",
         "ear_twitch_right",
         "eat",
         "eat_cake",
         "examine_ground",
         "feed_pet",
         "fexa_coin_flip",
         "fexa_ear_flick",
         "fexa_knock",
         "fexa_lookout",
         "fexa_pounce",
         "fexa_prowl",
         "fexa_salute",
         "fexa_sharpen",
         "fexa_stomp",
         "fexa_swagger",
         "fix_dress",
         "fix_hair",
         "frenni_bee_wave",
         "frenni_berry_pick",
         "frenni_hug_self",
         "frenni_listen",
         "frenni_moss_touch",
         "frenni_sleepy",
         "frenni_slow_nod",
         "frenni_snow_catch",
         "frenni_sway",
         "frenni_wave_slow",
         "gift_love",
         "gift_soft",
         "gift_wow",
         "hand_flex",
         "handshake",
         "harvest",
         "head_tilt_left",
         "head_tilt_right",
         "hug",
         "jump",
         "kiss",
         "laugh",
         "lean",
         "lean_side",
         "lie_bed",
         "look_around",
         "nod_smile",
         "pet",
         "pickup_item",
         "punch_attack",
         "refuse",
         "shiver",
         "sit",
         "smell_flower",
         "smelt",
         "sort_items",
         "stargaze",
         "stretch",
         "think_pose",
         "throw_potion",
         "warm_hands",
         "wave",
         "wave_return",
         "wink",
         "pet_kneel",
         "pet_kneel_long",
         "hug_long",
         "hold_hands",
         "scratch_ear_scene",
         "touch_chest_scene",
         "kiss_scene",
         "rub_belly_scene",
         "spank_scene",
         "scratch_tail_scene",
         "fexa_tail_scene",
         "sleep_sit_bed",
         "sleep_sit_turn_l",
         "sleep_sit_turn_r",
         "sleep_lie_down",
         "bang",
         "scratch_self",
         "pat_me_scene",
         "pose",
         "fexa_lie",
         "show_tongue",
         "her_hug_final",
         "join_greeting",
         "novel_touch_face",
         "novel_touch_hands",
         "novel_touch_legs",
         "novel_touch_body",
         "novel_touch_chest",
         "embarrassed",
         "software",
         "join_greeting2",
         "hit_left",
         "hit_right",
         "uppercut",
         "stretch2",
         "air_kiss",
         "hold_hands_rubie",
         "hug_long_rubie",
         "kiss_scene_rubie",
         "touch_chest_scene_rubie",
         "kiss_scene_poppi",
         "scratch_ear_scene_poppi",
         "carrot_snack",
         "bunny_paws",
         "kiss_scene_celestia",
         "cel_spank_scene",
         "cel_pet_scene",
         "berry_snack",
         "salmon_snack",
         "pizza_snack",
         "wine_glass_drink",
         "wine_bottle_drink",
         "ear_twitch_right_head",
         "ear_twitch_left_head",
         "ear_twitch_both_head",
         "ballora_dance_solo",
         "femmi_trail_guard",
         "femmi_safety_line",
         "femmi_horn_ram",
         "femmi_hoof_stomp",
         "femmi_quarry_rhythm",
         "femmi_stone_listen",
         "femmi_flock_call",
         "femmi_camp_check",
         "femmi_ridge_greeting",
         "makima_greeting",
         "makima_order",
         "makima_bang",
         "makima_verdict",
         "makima_contract",
         "makima_survey",
         "makima_formation",
         "makima_adjust_tie",
         "makima_quiet_smile"
      };
      int[] var2 = new int[]{
         60,
         52,
         48,
         52,
         68,
         44,
         46,
         44,
         52,
         40,
         36,
         56,
         40,
         64,
         52,
         56,
         44,
         48,
         76,
         78,
         150,
         40,
         32,
         50,
         50,
         48,
         80,
         88,
         56,
         56,
         44,
         56,
         68,
         52,
         56,
         44,
         64,
         48,
         60,
         72,
         66,
         72,
         72,
         72,
         64,
         92,
         76,
         56,
         72,
         76,
         58,
         48,
         28,
         32,
         76,
         48,
         40,
         40,
         40,
         56,
         31,
         60,
         52,
         52,
         80,
         64,
         84,
         40,
         52,
         28,
         31,
         36,
         36,
         16,
         107,
         48,
         48,
         104,
         118,
         68,
         18,
         84,
         120,
         52,
         34,
         80,
         150,
         150,
         142,
         155,
         161,
         218,
         150,
         150,
         150,
         150,
         400,
         400,
         400,
         30,
         77,
         270,
         150,
         132,
         120,
         120,
         310,
         75,
         26,
         29,
         27,
         30,
         32,
         80,
         124,
         96,
         33,
         31,
         33,
         65,
         47,
         142,
         150,
         218,
         161,
         218,
         155,
         246,
         84,
         218,
         150,
         150,
         312,
         308,
         306,
         324,
         438,
         50,
         50,
         32,
         260,
         48,
         52,
         36,
         44,
         60,
         60,
         60,
         60,
         56,
         76,
         72,
         72,
         92,
         92,
         104,
         84,
         96,
         84
      };

      for (int var3 = 0; var3 < var1.length; var3++) {
         var0.put(var1[var3], var2[var3]);
      }

      tI.putLengths(var0);
      tA.putLengths(var0);
      var0.putAll(yR.lengths());
      return var0;
   }

   private void endCarrotSnack() {
      if (this.carrotSnackStart >= 0) {
         this.carrotSnackStart = -1;
         byte var1 = this.getHeldVisual();
         if (var1 == 8 || var1 == 9) {
            this.setHeldVisual((byte)0);
         }
      }
   }

   private void tickJumpTrigger() {
      boolean var1 = this.method_24828();
      if (this.wasOnGroundLastTick
         && !var1
         && this.method_18798().field_1351 > 0.1
         && !this.method_6172()
         && !this.method_24345()
         && !this.isLyingInBed()
         && !this.isLeaningOnBlock()
         && !this.method_5799()
         && this.method_5968() == null
         && this.getWorkAnim() == 0) {
         this.requestAction("jump");
      }

      this.wasOnGroundLastTick = var1;
   }

   private boolean isCalmForIdleSmile() {
      return !this.isTalking()
         && !this.isHeldStill()
         && !this.method_6113()
         && !this.isStormScared()
         && !this.inContactSequence()
         && !this.isInNovelScene()
         && this.method_5968() == null
         && this.getFaceEmotion() == FaceEmotion.NEUTRAL;
   }

   public String markerArrivedLine() {
      return MARKER_ARRIVED_LINES[this.field_5974.method_43048(MARKER_ARRIVED_LINES.length)];
   }

   public String sleepRefuseLine() {
      return this.pickFrom(SLEEP_REFUSE_LINES);
   }

   public int getDurability() {
      return (Byte)this.field_6011.method_12789(DURABILITY) & 0xFF;
   }

   private String livsyAnimation() {
      return "malo".equals(this.girlAssetId()) ? "animation.girl.malo_fun" : "animation.bonfie.fun";
   }

   public void setGlowingHearts(boolean value) {
      this.field_6011.method_12778(GLOWING_HEARTS, value);
   }

   public String bodyId() {
      String var1 = this.girlAssetId();
      return this.getStyle().isBonfieOverhaul(var1) ? "bonfie_overhaul" : var1;
   }

   protected boolean isFavoriteFactoryGift(class_1799 stack) {
      return this.acceptsSpecialGifts() && stack.method_31574(class_1802.field_8071);
   }

   private void syncDuckSpeed() {
      class_1324 var1 = this.method_5996(class_5134.field_23719);
      if (var1 != null) {
         boolean var2 = var1.method_6199(DUCK_SLOW_ID) != null;
         if (this.isDucking() && !var2) {
            var1.method_26835(DUCK_SLOW);
         } else if (!this.isDucking() && var2) {
            var1.method_6200(DUCK_SLOW_ID);
         }

         boolean var3 = var1.method_6199(CRAWL_KNEEL_ID) != null;
         if (this.crawlTransTicks > 0 && !var3) {
            var1.method_26835(CRAWL_KNEEL);
         } else if (this.crawlTransTicks <= 0 && var3) {
            var1.method_6200(CRAWL_KNEEL_ID);
         }
      }
   }

   @Nullable
   public class_243 getNovelReturnTarget() {
      return this.novelReturnTarget;
   }

   public boolean prefersRangedAttack() {
      return Fj.isSimple(this) ? false : this.weapons.prefersRanged();
   }

   @Nullable
   private UUID readOwnerKey(class_2487 nbt, String key) {
      if (nbt.method_25928(key)) {
         return nbt.method_25926(key);
      } else if (!nbt.method_10573(key, 8)) {
         return null;
      } else {
         String var3 = nbt.method_10558(key);

         try {
            return UUID.fromString(var3);
         } catch (IllegalArgumentException var5) {
            return class_3321.method_14546(this.method_5682(), var3);
         }
      }
   }

   public void setBaseSeen(int built, int tier) {
      this.baseBuiltSeen = built;
      this.baseTierSeen = tier;
   }

   private static void timeMovement(AnimationController<?> controller, boolean jump) {
      controller.setAnimationSpeed(movementPlaybackSpeed(jump));
      controller.transitionLength(movementBlendTicks(jump));
   }

   public void triggerFlirtFace(int ticks) {
      this.flirtFaceTicks = Math.max(this.flirtFaceTicks, ticks);
      this.updateFaceFromMood();
      this.triggerDynamicSmile();
   }

   public void startDancing(int ticks) {
      this.danceSongTicks = ticks;
      this.danceTestHold = false;
      this.beginDance(this.pickDance());
      class_1309 var2 = this.method_35057();
      this.danceYaw = var2 != null && var2.method_37908() == this.method_37908()
         ? (float)Math.toDegrees(Math.atan2(var2.method_23321() - this.method_23321(), var2.method_23317() - this.method_23317())) - 90.0F
         : this.field_6283;
      this.method_5942().method_6340();
      this.method_24346(false);
      this.method_6179(false);
   }

   public void triggerPetFace(int ticks) {
      this.petFaceTicks = Math.max(this.petFaceTicks, ticks);
      this.triggerPhysicalBreath(ticks);
      this.updateFaceFromMood();
      this.triggerDynamicSmile();
   }

   public boolean refuseCharge(class_1657 player) {
      return false;
   }

   public boolean isWaterReady() {
      return this.field_6012 >= this.waterReadyAge;
   }

   private boolean canStartComplexAnimation() {
      return this.method_5805()
         && !Gn.active(this)
         && !this.isHeldStill()
         && !this.method_6113()
         && !this.isStormScared()
         && !this.isLyingInBed()
         && !this.method_24345()
         && !this.method_6172()
         && !this.isDancing()
         && this.getWorkAnim() == 0
         && !this.inContactSequence()
         && !this.isInNovelScene()
         && !this.hasRider()
         && this.method_5968() == null
         && this.method_24828();
   }

   public boolean isSittingOnFloor() {
      class_2338 var1 = this.method_24515().method_10074();
      class_2680 var2 = this.method_37908().method_8320(var1);
      class_2248 var3 = var2.method_26204();
      if (var3 instanceof class_2510) {
         return false;
      } else if (var3 instanceof class_2482) {
         return false;
      } else if (var3 instanceof class_2354) {
         return false;
      } else {
         return var3 instanceof class_2544 ? false : var2.method_26206(this.method_37908(), var1, class_2350.field_11036);
      }
   }

   public int nextLapMoment() {
      return this.nextLapMoment;
   }

   public void setVoiceEnabled(boolean value) {
      this.voiceEnabled = value;
   }

   public long getOwnerLeftAt() {
      return this.ownerLeftAt;
   }

   public float getEyelidCloseScale() {
      return 2.3F;
   }

   public BonfieWanderRange getWanderRange() {
      return BonfieWanderRange.byId((Byte)this.field_6011.method_12789(WANDER_RANGE));
   }

   public void scheduleLapMoments(int glanceIn, int strokeIn) {
      int var3 = (int)this.method_37908().method_8510();
      if (glanceIn > 0) {
         this.nextLapGlance = var3 + glanceIn;
      }

      if (strokeIn > 0) {
         this.nextLapStroke = var3 + strokeIn;
      }
   }

   public int getDetectRadius() {
      return DETECT_RADII[this.detectRadiusIdx];
   }

   public boolean isShowingTongue() {
      return this.method_37908().method_8510() < (Long)this.field_6011.method_12789(SHOW_TONGUE_UNTIL);
   }

   public boolean cookQualityBoosted() {
      return false;
   }

   public void setHomePos(class_2338 pos) {
      if (!In.isVirtual(this.method_37908())) {
         this.homePos = pos;
         this.homeWorld = this.method_37908().method_27983();
         if (this.method_37908() instanceof class_3218 var2) {
            sO.get(var2.method_8503()).remember(this);
         }
      }
   }

   public boolean sendHomeAndWait() {
      class_2338 var1 = this.homePos;
      if (var1 != null && this.isHomeInThisWorld()) {
         this.clearWorkState();
         this.stopDancing();
         this.stopLeaning();
         this.method_5980(null);
         this.method_19540(false);
         this.setLyingInBed(false);
         this.method_5942().method_6340();
         this.method_5808(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, this.method_36454(), 0.0F);
         this.method_24346(true);
         this.method_6179(true);
         if (this.method_37908() instanceof class_3218 var2) {
            var2.method_14199(class_2398.field_11214, this.method_23317(), this.method_23323(0.6), this.method_23321(), 24, 0.4, 0.6, 0.4, 0.1);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean looksAt(class_243 position, double threshold) {
      class_243 var4 = position.method_1020(this.method_33571());
      return var4.method_1027() < 1.0E-4 || this.method_5828(1.0F).method_1029().method_1026(var4.method_1029()) > threshold;
   }

   protected void method_5959() {
      this.field_6201.method_6277(0, this.combatPoseRecovery());
      this.field_6201.method_6277(0, new xb(this));
      this.field_6201.method_6277(0, new so(this));
      this.field_6201.method_6277(0, new wB(this));
      this.field_6201.method_6277(0, new vP(this));
      this.field_6201.method_6277(0, new vY(this));
      this.field_6201.method_6277(0, new wH(this));
      this.field_6201.method_6277(0, new uw(this));
      this.field_6201.method_6277(0, new Fd(this));
      this.field_6201.method_6277(0, new uQ(this));
      this.field_6201.method_6277(0, new EC(this));
      this.field_6201.method_6277(0, new EB(this));
      this.field_6201.method_6277(0, new uG(this));
      this.field_6201.method_6277(0, new wr(this));
      this.field_6201.method_6277(0, new uD(this));
      this.field_6201.method_6277(0, new xh(this));
      this.field_6201.method_6277(0, new wA(this));
      this.field_6201.method_6277(0, new vn(this));
      this.field_6185.method_6277(0, new uD(this));
      this.field_6201.method_6277(0, new class_1347(this));
      this.field_6201.method_6277(0, new class_4255(this, true));
      this.field_6201.method_6277(0, new wb(this));
      this.field_6201.method_6277(0, new uF(this));
      this.field_6201.method_6277(0, new wL(this));
      this.field_6201.method_6277(0, new uR(this));
      this.field_6201.method_6277(0, new wO(this));
      this.field_6201.method_6277(1, new wh(this));
      this.field_6201.method_6277(1, new uq(this));
      this.field_6201.method_6277(1, new wX(this));
      this.field_6201.method_6277(1, new vd(this));
      this.field_6201.method_6277(1, new vj(this));
      this.field_6201.method_6277(2, new wD(this));
      this.field_6201.method_6277(2, new uE(this, 1.15, true));
      this.field_6201.method_6277(2, new vk(this));
      this.field_6201.method_6277(2, new wc(this));
      this.field_6201.method_6277(2, new xi(this));
      this.field_6201.method_6277(2, new wM(this, true));
      this.field_6201.method_6277(2, new vV(this, true));
      this.field_6201.method_6277(2, new vM(this));
      this.field_6201.method_6277(2, new xa(this));
      this.field_6201.method_6277(3, new vW(this));
      this.field_6201.method_6277(3, new uL(this));
      this.field_6201.method_6277(3, new wn(this));
      this.field_6201.method_6277(3, new wl(this));
      this.field_6201.method_6277(3, new vr(this));
      this.field_6201.method_6277(3, new wj(this));
      this.field_6201.method_6277(3, new wK(this));
      this.field_6201.method_6277(3, new vf(this));
      this.field_6201.method_6277(3, new vA(this));
      this.field_6201.method_6277(3, new vB(this));
      this.field_6201.method_6277(3, new ww(this));
      this.field_6201.method_6277(3, new uI(this));
      this.field_6201.method_6277(3, new vc(this));
      this.field_6201.method_6277(3, new vl(this));
      this.field_6201.method_6277(3, new uS(this));
      this.field_6201.method_6277(3, new wR(this));
      this.field_6201.method_6277(3, new uY(this));
      this.field_6201.method_6277(3, new uX(this));
      this.field_6201.method_6277(3, new xd(this));
      if (!(this instanceof xY)) {
         this.field_6201.method_6277(3, new wZ(this));
      }

      this.field_6201.method_6277(3, new wS(this));
      this.field_6201.method_6277(3, new wY(this));
      this.field_6201.method_6277(3, new wI(this));
      this.field_6201.method_6277(3, new vh(this));
      this.field_6201.method_6277(3, new uH(this));
      this.field_6201.method_6277(3, new wt(this));
      this.field_6201.method_6277(3, new vy(this));
      this.field_6201.method_6277(3, new ut(this));
      this.field_6201.method_6277(3, new xg(this));
      this.field_6201.method_6277(3, new xm(this));
      this.field_6201.method_6277(3, new vZ(this));
      this.field_6201.method_6277(3, new vQ(this));
      this.field_6201.method_6277(3, new wJ(this));
      this.field_6201.method_6277(3, new vm(this));
      this.field_6201.method_6277(3, new xf(this));
      this.field_6201.method_6277(3, new uC(this));
      this.field_6201.method_6277(3, new wu(this));
      this.field_6201.method_6277(3, new ur(this));
      this.field_6201.method_6277(3, new xo(this));
      this.field_6201.method_6277(3, new wM(this, false));
      this.field_6201.method_6277(3, new uZ(this));
      this.field_6201.method_6277(3, new wG(this));
      this.field_6201.method_6277(3, new wd(this));
      this.field_6201.method_6277(3, new xp(this));
      this.field_6201.method_6277(3, new wg(this));
      this.field_6201.method_6277(3, new wC(this));
      this.field_6201.method_6277(3, new vV(this, false));
      this.field_6201.method_6277(3, new vw(this));
      this.field_6201.method_6277(3, new wE(this));
      this.field_6201.method_6277(3, new wz(this));
      this.field_6201.method_6277(3, new xl(this));
      this.field_6201.method_6277(4, new vs(this));
      this.field_6201.method_6277(4, new wv(this, 1.0));
      this.field_6201.method_6277(4, new xe(this));
      this.field_6201.method_6277(4, new vX(this));
      this.field_6201.method_6277(6, new vK(this));
      this.field_6185.method_6277(1, new class_1403(this));
      this.field_6185.method_6277(2, new class_1406(this));
      this.field_6185.method_6277(3, new class_1399(this, new Class[0]).method_6318(new Class[0]));
      this.field_6185.method_6277(4, new vN(this));
      this.field_6185
         .method_6277(
            5,
            new wN(
               this,
               class_1308.class,
               10,
               true,
               false,
               e -> !this.isLyingInBed()
                  && this.getMode() == BonfieMode.FOLLOW
                  && this.getFollowPolicy() != BonfieFollowPolicy.PASSIVE
                  && this.isTrulyAggressive(e)
                  && !(e instanceof class_1548)
                  && this.method_5858(e) <= this.followAttackRangeSq()
            )
         );
      this.field_6185.method_6277(6, new wN(this, class_1308.class, 10, true, false, e -> {
         if (this.isLyingInBed()) {
            return false;
         } else if (this.getMode() != BonfieMode.FOLLOW) {
            return false;
         } else if (this.getFollowPolicy() != BonfieFollowPolicy.ALL) {
            return false;
         } else if (e == null) {
            return false;
         } else if (e instanceof class_1548) {
            return false;
         } else if (isAquatic(e)) {
            return false;
         } else if (e instanceof class_1321 var2 && this.method_35057() != null && this.method_35057().equals(var2.method_35057())) {
            return false;
         } else {
            return this.method_5858(e) > this.followAttackRangeSq() ? false : !(e instanceof GirlEntity);
         }
      }));
   }

   public int sitPose() {
      return Math.floorMod((Byte)this.field_6011.method_12789(SIT_POSE), SIT_POSE_COUNT);
   }

   public void setElectricAegisEnd(long end) {
      this.field_6011.method_12778(ELECTRIC_AEGIS_END, end);
   }

   public class_2561 girlDisplayName() {
      GirlStyle var1 = this.getStyle();
      return class_2561.method_43471(var1.renamesGirl() ? var1.getNameKey() : this.girlNameKey()).method_27694(s -> s.method_27703(this.chatTextColor()));
   }

   public void releaseChoreAfterRise(int age) {
      this.choreReleaseAge = Math.max(0, age);
   }

   protected class_1269 interactUntamed(class_1657 player, class_1268 hand, class_1799 stack, boolean client) {
      return class_1269.field_5811;
   }
}
