package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_124;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_5575;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.ai.AiProvider;
import ru.bonfiemod.ai.AiTask;
import ru.bonfiemod.ai.AiTaskOffer;
import ru.bonfiemod.config.ChatVerbosity;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.BonfieOutfit;
import ru.bonfiemod.entity.BonfieWanderRange;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.entity.software.GirlSoftware;
import ru.bonfiemod.entity.tech.TechFault;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.home.HomeFocus;
import ru.bonfiemod.home.RoomStatus;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;
import ru.bonfiemod.mood.MoodReason;
import ru.bonfiemod.novel.NovelPose;
import ru.bonfiemod.profile.PlayerAction;
import ru.bonfiemod.scene.ContactGesture;
import ru.bonfiemod.sound.BonfieSong;
import ru.bonfiemod.survival.SecretEvent;
import ru.bonfiemod.survival.SurvivalEvent;
import ru.bonfiemod.voice.VoiceAudience;

public final class Ev {
   public static final byte SETTING_SOUND = 0;
   public static final byte SETTING_FREE_WILL = 11;
   public static final byte ADMIN_NOVEL_MOOD = 16;
   public static final class_2960 REQUEST_HOME_MAP = new class_2960("bonfie", "request_home_map");
   public static final class_2960 DISMANTLE_BEGIN = new class_2960("bonfie", "dismantle_begin");
   public static final byte ADMIN_BIRTHDAY_FESTIVITY_DOWN = 28;
   public static final byte ADMIN_ENERGY_DOWN = 10;
   public static final class_2960 CONTACT_CUTSCENE = new class_2960("bonfie", "contact_cutscene");
   public static final class_2960 LAP_STROKE = new class_2960("bonfie", "lap_stroke");
   public static final class_2960 INNER_SHAKE = new class_2960("bonfie", "inner_shake");
   public static final byte SETTING_SCENE_DURATION_4 = 28;
   public static final class_2960 GO_HOME = new class_2960("bonfie", "go_home");
   public static final int CONTACT_WINDOW = 80;
   public static final class_2960 REMOTE_OPEN = new class_2960("bonfie", "remote_open");
   public static final class_2960 SET_CHORE = new class_2960("bonfie", "set_chore");
   public static final byte SETTING_GAZE = 17;
   private static final String[] MOON_PHASES = new String[]{
      "bonfie.networking.44",
      "bonfie.networking.45",
      "bonfie.networking.46",
      "bonfie.networking.47",
      "bonfie.networking.48",
      "bonfie.networking.49",
      "bonfie.networking.50",
      "bonfie.networking.51"
   };
   public static final class_2960 TELL_TIME = new class_2960("bonfie", "tell_time");
   public static final class_2960 OPEN_MENU = new class_2960("bonfie", "open_menu");
   public static final class_2960 RENAME_HOME = new class_2960("bonfie", "rename_home");
   public static final class_2960 REQUEST_SCREENSHOT = new class_2960("bonfie", "request_screenshot");
   public static final class_2960 VOICE_CHUNK = new class_2960("bonfie", "voice_chunk");
   public static final byte HELP_ENCHANT = 0;
   public static final byte HELP_REPAIR = 1;
   public static final class_2960 NOVEL_REPLY = new class_2960("bonfie", "novel_reply");
   public static final class_2960 PLAY_SONG = new class_2960("bonfie", "play_song");
   public static final class_2960 NOVEL_GIFT = new class_2960("bonfie", "novel_gift");
   public static final class_2960 TOGGLE_FROST_WALK = new class_2960("bonfie", "toggle_frost_walk");
   public static final class_2960 MINIGAME_MOVE = new class_2960("bonfie", "minigame_move");
   public static final byte REMOTE_TOGGLE_RANGED = 4;
   public static final byte HELP_SCENT = 16;
   public static final class_2960 AUTO_ROOMS = new class_2960("bonfie", "auto_rooms");
   public static final class_2960 DANCE_QUIT = new class_2960("bonfie", "dance_quit");
   public static final byte HELP_HOME_COMPASS = 6;
   public static final class_2960 AWAKENING_CINEMA = new class_2960("bonfie", "awakening_cinema");
   public static final class_2960 SAVE_BIRTHDAY_PROFILE = new class_2960("bonfie", "save_birthday_profile");
   public static final byte HELP_FEED_ME = 12;
   public static final class_2960 DIRECT_TOUCH_POSE = new class_2960("bonfie", "direct_touch_pose");
   public static final byte REMOTE_TOGGLE_LOOT = 5;
   public static final byte ADMIN_EFFECT_SOUL_PEACE = 45;
   public static final class_2960 INNER_PUZZLE = new class_2960("bonfie", "inner_puzzle");
   public static final class_2960 CONCERT_END = new class_2960("bonfie", "concert_end");
   public static final class_2960 DANCE_END = new class_2960("bonfie", "dance_end");
   public static final class_2960 DELETE_ROOM = new class_2960("bonfie", "delete_room");
   public static final class_2960 VOICE_REPLY = new class_2960("bonfie", "voice_reply");
   public static final class_2960 START_NOVEL = new class_2960("bonfie", "start_novel");
   public static final class_2960 CONVERT = new class_2960("bonfie", "convert");
   public static final byte AI_SET_MODEL = 1;
   public static final byte ADMIN_MOOD_DOWN = 3;
   public static final class_2960 GUITAR_HIT = new class_2960("bonfie", "guitar_hit");
   private static final Map<GirlEntity, Integer> PORTRAIT_IDLE_READY = new WeakHashMap<>();
   public static final byte SETTING_SCENE_DURATION_1 = 19;
   public static final byte SETTING_FESTIVE_HAT = 25;
   public static final int SCENE_FADE_TICKS = 20;
   public static final class_2960 SURVIVAL_ROCKET = new class_2960("bonfie", "survival_rocket");
   public static final class_2960 LAP_EXIT = new class_2960("bonfie", "lap_exit");
   public static final class_2960 REQUEST_AI_STATUS = new class_2960("bonfie", "request_ai_status");
   public static final class_2960 TOGGLE_ESCORT_FALL = new class_2960("bonfie", "toggle_escort_fall");
   public static final class_2960 SCREENSHOT_CHUNK = new class_2960("bonfie", "screenshot_chunk");
   public static final class_2960 HAND_RPS_START = new class_2960("bonfie", "hand_rps_start");
   public static final class_2960 CONTACT_REPEAT = new class_2960("bonfie", "contact_repeat");
   public static final class_2960 RESET_SOFTWARE = new class_2960("bonfie", "reset_software");
   public static final class_2960 SET_NOVEL_SETTING = new class_2960("bonfie", "set_novel_setting");
   public static final class_2960 SET_DIG_TASK = new class_2960("bonfie", "set_dig_task");
   public static final class_2960 SET_WORK_SITE = new class_2960("bonfie", "set_work_site");
   public static final byte ADMIN_DURABILITY_DOWN = 8;
   public static final class_2960 SET_FOLLOW_POLICY = new class_2960("bonfie", "set_follow_policy");
   public static final class_2960 MERGE_ROOMS = new class_2960("bonfie", "merge_rooms");
   public static final class_2960 AI_TASK_OFFER = new class_2960("bonfie", "ai_task_offer");
   public static final byte ADMIN_EFFECT_HACKED = 34;
   public static final class_2960 OPEN_CALENDAR = new class_2960("bonfie", "open_calendar");
   public static final class_2960 START_MINIGAME = new class_2960("bonfie", "start_minigame");
   public static final class_2960 OPEN_GUIDEBOOK = new class_2960("bonfie", "open_guidebook");
   public static final byte HELP_WATER = 8;
   public static final byte ADMIN_NOVEL_SCENE = 20;
   public static final class_2960 TALK_NOTES = new class_2960("bonfie", "talk_notes");
   public static final byte AI_SET_FAILOVER = 4;
   public static final class_2960 MISSILE_CONTROL = new class_2960("bonfie", "missile_control");
   public static final byte ADMIN_DURABILITY_UP = 9;
   public static final class_2960 REMOTE_ACTION = new class_2960("bonfie", "remote_action");
   public static final byte ADMIN_BIRTHDAY_FINISH = 29;
   public static final byte AI_SET_VOICE_KEY = 10;
   public static final class_2960 DIARY_PHOTO = new class_2960("bonfie", "diary_photo");
   public static final byte SETTING_SCENE_DURATION_2 = 20;
   public static final class_2960 TOGGLE_RANGED = new class_2960("bonfie", "toggle_ranged");
   public static final byte RIDE_STORY = 3;
   public static final class_2960 MISSILE_STEER = new class_2960("bonfie", "missile_steer");
   public static final class_2960 START_SIT_TOGETHER = new class_2960("bonfie", "start_sit_together");
   public static final class_2960 SET_WANDER_RANGE = new class_2960("bonfie", "set_wander_range");
   public static final class_2960 SET_CHOP_TASK = new class_2960("bonfie", "set_chop_task");
   public static final double VOICE_RANGE = 48.0;
   public static final class_2960 CLIENT_LANGUAGE = new class_2960("bonfie", "client_language");
   public static final class_2960 REQUEST_ACTION = new class_2960("bonfie", "request_action");
   public static final byte SETTING_DEEP_TALK = 12;
   public static final class_2960 OPEN_ACCESSORIES = new class_2960("bonfie", "open_accessories");
   public static final byte ADMIN_EFFECT_FAME = 35;
   public static final byte ADMIN_SUPER_CHALLENGE = 42;
   public static final byte SETTING_SILK = 4;
   public static final byte AI_SET_TEMPERATURE = 8;
   public static final byte HELP_HOME_WAY = 18;
   public static final class_2960 DIRECT_TOUCH_GESTURE = new class_2960("bonfie", "direct_touch_gesture");
   public static final byte AI_CLEAR_FALLBACK = 6;
   public static final class_2960 DELETE_ROOM_KIND = new class_2960("bonfie", "delete_room_kind");
   public static final class_2960 MENU_FOCUS = new class_2960("bonfie", "menu_focus");
   public static final byte SETTING_LEGENDARY_EFFECTS = 23;
   public static final class_2960 STOP_TRACK = new class_2960("bonfie", "stop_track");
   public static final class_2960 PATTY_START = new class_2960("bonfie", "patty_start");
   public static final byte HELP_CRAFTING = 4;
   public static final class_2960 BIRTHDAY_REPLY = new class_2960("bonfie", "birthday_reply");
   public static final byte ADMIN_SURVIVAL_STATS = 39;
   public static final class_2960 REQUEST_AI_SETTINGS = new class_2960("bonfie", "request_ai_settings");
   public static final byte ADMIN_HINT = 6;
   public static final class_2960 RENAME_ROOM = new class_2960("bonfie", "rename_room");
   public static final class_2960 SUPER_CHALLENGE = new class_2960("bonfie", "super_challenge");
   public static final byte AI_SET_EVENT_LINES = 12;
   public static final byte REMOTE_LAUNCH_MISSILE = 9;
   public static final byte HELP_HEAL = 3;
   public static final class_2960 SET_ROOM_STATUS = new class_2960("bonfie", "set_room_status");
   public static final class_2960 SET_GATHER_TASK = new class_2960("bonfie", "set_gather_task");
   public static final class_2960 SIT_CHOICE = new class_2960("bonfie", "sit_choice");
   public static final class_2960 START_RIDE = new class_2960("bonfie", "start_ride");
   public static final class_2960 PRELUDE_STEP = new class_2960("bonfie", "prelude_step");
   public static final class_2960 FORGET_TALK_NOTE = new class_2960("bonfie", "forget_talk_note");
   public static final byte REMOTE_FOLLOW = 1;
   public static final byte ADMIN_EFFECT_ENCHANTED = 33;
   public static final class_2960 SURVIVAL_SCENE = new class_2960("bonfie", "survival_scene");
   public static final class_2960 PLAY_LOCAL_TRACK = new class_2960("bonfie", "play_local_track");
   public static final class_2960 TEST_ANIM = new class_2960("bonfie", "test_anim");
   public static final byte ADMIN_ENERGY_UP = 11;
   public static final byte SETTING_SCENE_DURATION_3 = 21;
   public static final byte HELP_SMELT_ORES = 11;
   public static final class_2960 CONCERT_START = new class_2960("bonfie", "concert_start");
   public static final class_2960 CUTSCENE_WALK = new class_2960("bonfie", "cutscene_walk");
   public static final class_2960 AI_SETTINGS = new class_2960("bonfie", "ai_settings");
   public static final byte ADMIN_SURVIVAL_RESET = 38;
   public static final byte AI_SET_PROVIDER = 0;
   public static final class_2960 START_CARRY = new class_2960("bonfie", "start_carry");
   public static final class_2960 GUITAR_START = new class_2960("bonfie", "guitar_start");
   public static final class_2960 NOVEL_TOUCH = new class_2960("bonfie", "novel_touch");
   public static final class_2960 PLACE_MARKER = new class_2960("bonfie", "place_marker");
   public static final byte ADMIN_COMPLEX_ANIM_STOP = 22;
   public static final class_2960 INNER_PUZZLE_MOVE = new class_2960("bonfie", "inner_puzzle_move");
   public static final class_2960 GATHER_CFG = new class_2960("bonfie", "gather_cfg");
   public static final class_2960 TOGGLE_MISSILE_VIEW = new class_2960("bonfie", "toggle_missile_view");
   public static final class_2960 MENU_PORTRAIT_PET = new class_2960("bonfie", "menu_portrait_pet");
   public static final class_2960 OPEN_MINIGAMES = new class_2960("bonfie", "open_minigames");
   public static final class_2960 GATHER_START = new class_2960("bonfie", "gather_start");
   public static final int SCENE_STAGE_FADE_TICKS = 26;
   public static final class_2960 INNER_PUZZLE_DONE = new class_2960("bonfie", "inner_puzzle_done");
   public static final byte ADMIN_EFFECT_HEARTH_KEEPER = 46;
   public static final class_2960 SURVIVAL_GEAR = new class_2960("bonfie", "survival_gear");
   public static final class_2960 CONCERT_QUIT = new class_2960("bonfie", "concert_quit");
   public static final class_2960 BIRTHDAY_FINALE = new class_2960("bonfie", "birthday_finale");
   public static final class_2960 BIRTHDAY_PROFILE = new class_2960("bonfie", "birthday_profile");
   public static final byte HELP_REPAIR_ALL = 15;
   public static final class_2960 SET_MINE_TASK = new class_2960("bonfie", "set_mine_task");
   public static final class_2960 SET_STAKE = new class_2960("bonfie", "set_stake");
   public static final class_2960 CONTACT_PROMPT = new class_2960("bonfie", "contact_prompt");
   private static final int MAX_VOICE_FRAME = 8192;
   public static final class_2960 SIT_AND_WAIT = new class_2960("bonfie", "sit_and_wait");
   public static final class_2960 RESET_HOME = new class_2960("bonfie", "reset_home");
   public static final byte SETTING_OUTFIT = 5;
   public static final class_2960 PRELUDE_END = new class_2960("bonfie", "prelude_end");
   public static final class_2960 GUITAR_END = new class_2960("bonfie", "guitar_end");
   public static final class_2960 TOGGLE_SIT = new class_2960("bonfie", "toggle_sit");
   public static final byte AI_SET_ENDPOINT = 2;
   public static final String PLAY_PREFIX = "play:";
   public static final class_2960 OPEN_SOFTWARE_UPDATE = new class_2960("bonfie", "open_software_update");
   public static final class_2960 CONCERT_BEGIN = new class_2960("bonfie", "concert_begin");
   public static final class_2960 SLEEP_FADE = new class_2960("bonfie", "sleep_fade");
   public static final byte AI_ADD_FALLBACK = 5;
   public static final class_2960 DIALOGUE_LINE = new class_2960("bonfie", "dialogue_line");
   public static final byte HELP_GOLDIE_APPLES = 21;
   public static final class_2960 DIRECT_TOUCH_KISS = new class_2960("bonfie", "direct_touch_kiss");
   public static final byte ADMIN_BIRTHDAY_RESET_GIRLS = 26;
   public static final class_2960 INNER_TASKS = new class_2960("bonfie", "inner_tasks");
   public static final int SCENE_SKIP_TICKS = 200;
   public static final class_2960 SET_CARE_TASK = new class_2960("bonfie", "set_care_task");
   public static final class_2960 ADD_ROOM_KIND = new class_2960("bonfie", "add_room_kind");
   public static final byte HELP_GOLDIE_VEIL = 20;
   public static final class_2960 BIRTHDAY_SCENE = new class_2960("bonfie", "birthday_scene");
   public static final class_2960 OPEN_CONSOLE = new class_2960("bonfie", "open_console");
   public static final class_2960 AI_REPLY_TEXT = new class_2960("bonfie", "ai_reply_text");
   public static final class_2960 SET_SETTING = new class_2960("bonfie", "set_setting");
   public static final class_2960 DANCE_START = new class_2960("bonfie", "dance_start");
   public static final class_2960 OPEN_MODULES = new class_2960("bonfie", "open_modules");
   public static final class_2960 STOP_SONG = new class_2960("bonfie", "stop_song");
   public static final byte ADMIN_EFFECT_RELAXED = 44;
   public static final class_2960 SLEEP_TOGETHER = new class_2960("bonfie", "sleep_together");
   public static final byte AI_SET_MAIL_LETTERS = 14;
   public static final byte SETTING_SCENE_SKIP_MODE = 27;
   public static final class_2960 TOGGLE_HAND_HOLD = new class_2960("bonfie", "toggle_hand_hold");
   public static final class_2960 GATHER_CFG_REQ = new class_2960("bonfie", "gather_cfg_req");
   public static final class_2960 SCENE_QUIT = new class_2960("bonfie", "scene_quit");
   public static final class_2960 MINIGAME_REACT = new class_2960("bonfie", "minigame_react");
   public static final class_2960 MINIGAME_STATE = new class_2960("bonfie", "minigame_state");
   public static final class_2960 RIDE_MISSILE = new class_2960("bonfie", "ride_missile");
   public static final class_2960 HOME_MAP = new class_2960("bonfie", "home_map");
   public static final byte SETTING_EAR = 22;
   public static final class_2960 START_LAP_REST = new class_2960("bonfie", "start_lap_rest");
   public static final byte ADMIN_EFFECT_INTERVENTION = 31;
   public static final byte ADMIN_SURVIVAL_SET_DAY = 37;
   public static final class_2960 NOVEL_STATE = new class_2960("bonfie", "novel_state");
   public static final byte HELP_CAMPFIRE = 7;
   public static final byte RIDE_MUSIC_NEXT = 1;
   public static final byte ADMIN_COMPLEX_ANIM_START = 21;
   public static final byte SETTING_HEARTS = 13;
   public static final class_2960 STAKE_STATE = new class_2960("bonfie", "stake_state");
   public static final byte ADMIN_EFFECT_HAPPINESS = 32;
   public static final class_2960 SKIP_AWAKENING = new class_2960("bonfie", "skip_awakening");
   public static final byte RIDE_MUSIC_START = 4;
   public static final int ADMIN_STEP = 20;
   public static final byte RIDE_BULLET = 0;
   public static final class_2960 PATTY_JUDGE = new class_2960("bonfie", "patty_judge");
   public static final byte ADMIN_SURVIVAL_QUEST = 41;
   public static final class_2960 PLAY_TRACK = new class_2960("bonfie", "play_track");
   public static final class_2960 SELECT_STYLE = new class_2960("bonfie", "select_style");
   public static final class_2960 START_THIGHS = new class_2960("bonfie", "start_thighs");
   public static final byte MUSIC_NEXT = 0;
   public static final class_2960 GATHER_CFG_SYNC = new class_2960("bonfie", "gather_cfg_sync");
   public static final byte HELP_ENDER_CHEST = 9;
   public static final byte REMOTE_POLICY_ALL = 8;
   public static final class_2960 DIALOGUE_CHOICE = new class_2960("bonfie", "dialogue_choice");
   public static final byte HELP_LARDER = 19;
   public static final class_2960 HAND_INTRO_SKIP = new class_2960("bonfie", "hand_intro_skip");
   public static final byte REMOTE_POLICY_PASSIVE = 6;
   public static final byte HELP_DISASSEMBLE = 13;
   public static final byte MUSIC_STOP = 2;
   public static final byte ADMIN_NO_DISCHARGE = 43;
   public static final int CONTACT_CLIP = 150;
   public static final class_2960 CUTSCENE_LINE = new class_2960("bonfie", "cutscene_line");
   public static final class_2960 SCENE_END = new class_2960("bonfie", "scene_end");
   public static final class_2960 REQUEST_NOVEL_SETTINGS = new class_2960("bonfie", "request_novel_settings");
   public static final byte SETTING_MAKEUP = 6;
   public static final byte SETTING_VERBOSITY = 9;
   public static final byte AI_SET_VOICE_ENGINE = 9;
   public static final class_2960 DIRECT_TOUCH_MODE = new class_2960("bonfie", "direct_touch_mode");
   public static final byte ADMIN_IMMORTAL = 5;
   public static final class_2960 TOGGLE_AUTONOMY = new class_2960("bonfie", "toggle_autonomy");
   public static final byte HELP_BUFF = 2;
   public static final byte SETTING_FROZEN = 1;
   public static final byte SETTING_RADIUS = 2;
   public static final byte AI_TEST = 7;
   public static final class_2960 PHYSICAL_CONTACT = new class_2960("bonfie", "physical_contact");
   public static final class_2960 MENU_PORTRAIT_IDLE = new class_2960("bonfie", "menu_portrait_idle");
   public static final class_2960 SCENE_BEGIN = new class_2960("bonfie", "scene_begin");
   public static final class_2960 SURVIVAL_REPLY = new class_2960("bonfie", "survival_reply");
   public static final byte AI_SET_FREE_MODELS = 3;
   public static final class_2960 LAP_SQUISH_HOLD = new class_2960("bonfie", "lap_squish_hold");
   private static final double SONG_AUDIBLE_RADIUS = 80.0;
   public static final class_2960 PLAYER_BUSY = new class_2960("bonfie", "player_busy");
   public static final byte ADMIN_MOOD_MAX = 0;
   public static final byte HELP_MALO_PHOTO = 22;
   public static final byte ADMIN_NOVEL_AFFECTION = 17;
   public static final class_2960 TOGGLE_AA = new class_2960("bonfie", "toggle_aa");
   public static final byte HELP_COLLECT_XP = 14;
   public static final byte HELP_TROPHIES = 17;
   public static final byte CHORE_TOGGLE_OWN = 15;
   public static final class_2960 TOGGLE_ROUTINE = new class_2960("bonfie", "toggle_routine");
   public static final byte AI_SET_ALLOW_DISAGREEMENT = 13;
   public static final byte ADMIN_SURVIVAL_SECRET = 40;
   public static final class_2960 CONSOLE_DONE = new class_2960("bonfie", "console_done");
   public static final byte MUSIC_PREV = 1;
   public static final class_2960 GUITAR_BEGIN = new class_2960("bonfie", "guitar_begin");
   public static final class_2960 TOGGLE_LOOT = new class_2960("bonfie", "toggle_loot");
   public static final class_2960 GUITAR_JUDGE = new class_2960("bonfie", "guitar_judge");
   public static final class_2960 NOVEL_SETTINGS = new class_2960("bonfie", "novel_settings");
   public static final byte ADMIN_NOVEL_LOVE = 18;
   public static final class_2960 PATTY_QUIT = new class_2960("bonfie", "patty_quit");
   public static final class_2960 VOICE_LIVE = new class_2960("bonfie", "voice_live");
   public static final class_2960 DIALOGUE_REQUEST = new class_2960("bonfie", "dialogue_request");
   public static final class_2960 GUITAR_HEALTH = new class_2960("bonfie", "guitar_health");
   public static final class_2960 END_NOVEL = new class_2960("bonfie", "end_novel");
   public static final byte REMOTE_TOGGLE_SNIPER = 3;
   public static final byte SETTING_SCENE_LOOK = 18;
   public static final class_2960 AI_TASK_ACCEPT = new class_2960("bonfie", "ai_task_accept");
   public static final byte ADMIN_AFFECTION_DOWN = 4;
   public static final class_2960 MENU_STATE = new class_2960("bonfie", "menu_state");
   public static final class_2960 QUEST_LIST = new class_2960("bonfie", "quest_list");
   public static final class_2960 QUEST_RECHECK = new class_2960("bonfie", "quest_recheck");
   public static final byte AI_SET_CHARACTER = 11;
   public static final byte HELP_RENAMON_AGILITY = 23;
   public static final class_2960 DIRECT_TOUCH_CONTACT = new class_2960("bonfie", "direct_touch_contact");
   public static final byte SETTING_STYLE_VARIANT = 15;
   public static final class_2960 ADMIN_ACTION = new class_2960("bonfie", "admin_action");
   public static final byte RIDE_MUSIC_STOP = 2;
   public static final class_2960 RIDE_ACTION = new class_2960("bonfie", "ride_action");
   public static final byte ADMIN_EFFECT_SPRINGY = 47;
   public static final class_2960 GATHER_BLOCK = new class_2960("bonfie", "gather_block");
   public static final byte SETTING_HAIR = 7;
   public static final class_2960 INNER_TITLE = new class_2960("bonfie", "inner_title");
   public static final byte ADMIN_SURVIVAL_RUN = 36;
   public static final class_2960 MISSILE_VIEW = new class_2960("bonfie", "missile_view");
   public static final byte ADMIN_BIRTHDAY_UNLOCK_PROFILE = 25;
   public static final class_2960 DANCE_BEGIN = new class_2960("bonfie", "dance_begin");
   public static final class_2960 PRELUDE_BEGIN = new class_2960("bonfie", "prelude_begin");
   public static final byte SETTING_STYLE = 14;
   public static final byte HELP_MUSIC_DISC = 10;
   public static final class_2960 HACKED_APPEARANCE = new class_2960("bonfie", "hacked_appearance");
   public static final class_2960 LAUNCH_CONTROLLED_MISSILE = new class_2960("bonfie", "launch_controlled_missile");
   public static final class_2960 END_MINIGAME = new class_2960("bonfie", "end_minigame");
   public static final class_2960 CHRONICLE = new class_2960("bonfie", "chronicle");
   public static final class_2960 PLAYER_CONTACT_ANIM = new class_2960("bonfie", "player_contact_anim");
   public static final class_2960 SET_HOME_FOCUS = new class_2960("bonfie", "set_home_focus");
   public static final byte ADMIN_INNER_WORLD = 7;
   public static final byte ADMIN_NOVEL_POSE = 19;
   public static final byte ADMIN_BIRTHDAY_GIRL = 23;
   public static final class_2960 OPEN_INVENTORY = new class_2960("bonfie", "open_inventory");
   public static final byte REMOTE_POLICY_HOSTILE = 7;
   public static final class_2960 SET_MODE = new class_2960("bonfie", "set_mode");
   public static final byte SITE_SAWMILL = 1;
   public static final byte SETTING_PRELUDE_RESET = 26;
   public static final class_2960 DANCE_HIT = new class_2960("bonfie", "dance_hit");
   public static final class_2960 VOICE_LIVE_FROM = new class_2960("bonfie", "voice_live_from");
   public static final class_2960 TOGGLE_RIDE_RUN = new class_2960("bonfie", "toggle_ride_run");
   public static final byte HELP_MIKO_TENKO = 24;
   public static final byte REMOTE_STAY = 2;
   public static final byte SETTING_VOICE_REPLY = 10;
   public static final class_2960 DISMANTLE = new class_2960("bonfie", "dismantle");
   public static final class_2960 REQUEST_QUESTS = new class_2960("bonfie", "request_quests");
   public static final byte ADMIN_BIRTHDAY_PLAYER = 24;
   public static final byte REMOTE_TELEPORT = 0;
   public static final byte ADMIN_AFFECTION_MAX = 1;
   public static final class_2960 HAND_PAIR_YAW = new class_2960("bonfie", "hand_pair_yaw");
   public static final class_2960 DANCE_JUDGE = new class_2960("bonfie", "dance_judge");
   public static final class_2960 SET_AI_SETTING = new class_2960("bonfie", "set_ai_setting");
   public static final class_2960 REQUEST_TALK_NOTES = new class_2960("bonfie", "request_talk_notes");
   public static final class_2960 STOP_SLEEPING = new class_2960("bonfie", "stop_sleeping");
   public static final byte SETTING_EYE_GLOW = 24;
   public static final byte ADMIN_BIRTHDAY_FESTIVITY_UP = 27;
   public static final class_2960 REQUEST_STAKE = new class_2960("bonfie", "request_stake");
   public static final class_2960 HAND_RPS_JUDGE = new class_2960("bonfie", "hand_rps_judge");
   public static final class_2960 CUSTOM_MUSIC_LIBRARY = new class_2960("bonfie", "custom_music_library");
   public static final class_2960 SET_ROOM_KIND = new class_2960("bonfie", "set_room_kind");
   public static final byte SITE_MINE = 0;
   public static final class_2960 REQUEST_DIARY = new class_2960("bonfie", "request_diary");
   public static final byte ADMIN_NO_DECAY = 2;
   public static final class_2960 TECH_REPAIR = new class_2960("bonfie", "tech_repair");
   public static final byte SETTING_LIVSY_WALK = 16;
   public static final byte SETTING_CHAT = 3;
   public static final class_2960 TOGGLE_SNIPER = new class_2960("bonfie", "toggle_sniper");
   public static final byte HELP_MAP = 5;
   public static final class_2960 REQUEST_BIRTHDAY_PROFILE = new class_2960("bonfie", "request_birthday_profile");
   public static final class_2960 MISSILE_VIEW_OFF = new class_2960("bonfie", "missile_view_off");
   public static final class_2960 SET_AI_KEY = new class_2960("bonfie", "set_ai_key");
   public static final class_2960 AI_STATUS = new class_2960("bonfie", "ai_status");
   public static final class_2960 TOGGLE_CLOSE_FOLLOW = new class_2960("bonfie", "toggle_close_follow");
   public static final class_2960 SET_HOME = new class_2960("bonfie", "set_home");
   public static final class_2960 SCENE_SKIP = new class_2960("bonfie", "scene_skip");
   public static final class_2960 DIARY_LIST = new class_2960("bonfie", "diary_list");
   public static final class_2960 MUSIC_ACTION = new class_2960("bonfie", "music_action");
   public static final class_2960 TOGGLE_INVULN = new class_2960("bonfie", "toggle_invuln");
   public static final class_2960 SCENE_STAGE_FADE = new class_2960("bonfie", "scene_stage_fade");
   public static final class_2960 HELP_ACTION = new class_2960("bonfie", "help_action");
   public static final byte ADMIN_BIRTHDAY_HAT = 30;
   public static final class_2960 GUITAR_QUIT = new class_2960("bonfie", "guitar_quit");
   public static final class_2960 START_SQUISH = new class_2960("bonfie", "start_squish");
   public static final class_2960 SET_CHARGE = new class_2960("bonfie", "set_charge");
   public static final class_2960 MENU_SYNC = new class_2960("bonfie", "menu_sync");
   public static final class_2960 CANCEL_TASKS = new class_2960("bonfie", "cancel_tasks");
   public static final byte SETTING_LOOK_RESET = 8;

   private static void adminScaleReport(class_3222 player, GirlEntity bonfie, String key, int value) {
      player.method_7353(class_2561.method_43469(key, new Object[]{bonfie.girlDisplayName(), value}).method_27692(class_124.field_1080), false);
   }

   public static void sendNovelClosed(class_3222 player) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeBoolean(false);
      ServerPlayNetworking.send(player, NOVEL_STATE, var1);
   }

   private static int secondsSince(long now, long moment) {
      return moment <= 0L ? -1 : (int)Math.max(0L, (now - moment) / 1000L);
   }

   public static void sendDialogueLine(class_3222 player, int entityId, sc node) {
      if (canInterrupt(player)) {
         if (node == null) {
            Gp.onDialogueClosed(player);
         }

         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(entityId);
         boolean var4 = node != null;
         var3.writeBoolean(var4);
         if (var4) {
            var3.method_10814(node.id);
            var3.method_10814(node.text);
            List var5 = node.options != null ? node.options : List.of();
            var3.writeInt(var5.size());

            for (sb var7 : var5) {
               var3.method_10814(var7.label);
            }
         }

         ServerPlayNetworking.send(player, DIALOGUE_LINE, var3);
      }
   }

   public static void playLocalTrackAround(class_3218 world, class_2960 sound, class_243 pos, float volume) {
      for (class_3222 var5 : world.method_18456()) {
         if (Eh.has(var5.method_5667(), sound)) {
            playLocalTrackAt(var5, sound, pos, volume);
         }
      }
   }

   public static void sendOpenCalendar(class_3222 player) {
      GirlEntity var1 = null;
      double var2 = Double.MAX_VALUE;
      if (player.method_37908() instanceof class_3218 var4) {
         for (GirlEntity var6 : var4.method_8390(
            GirlEntity.class, player.method_5829().method_1014(16.0), g -> g.method_5805() && g.method_6181() && g.method_35057() == player
         )) {
            double var7 = var6.method_5858(player);
            if (var7 < var2) {
               var2 = var7;
               var1 = var6;
            }
         }
      }

      class_2540 var10 = PacketByteBufs.create();
      var10.writeBoolean(var1 != null);
      if (var1 != null) {
         var10.method_10805(var1.girlDisplayName());
         var10.method_10788(var1.girlAssetId(), 32);
      }

      aM var12 = aM.get(player.method_5682());
      aD var13 = var12.getPlayer(player.method_5667());
      var10.writeBoolean(var13.isConfigured());
      var10.writeBoolean(var13.getMode() == aB.YEARLY);
      var10.method_10804(var13.getDayOfMonth());
      var10.method_10804(var13.getRealDay());
      var10.method_10804(var13.getRealMonth());
      long var14 = player.method_5682().method_30002().method_8532() / 24000L;
      int var9 = var1 == null ? 0 : var12.getOrCreateGirl(player.method_5667(), var1.girlAssetId(), var14).getBirthdayDay();
      var10.method_10804(var9);
      ServerPlayNetworking.send(player, OPEN_CALENDAR, var10);
   }

   public static void sendSleepCutsceneEnd(class_3222 player) {
      Gt.send(0, player, 0, false, null, Float.NaN);
   }

   private Ev() {
   }

   public static boolean canDisturb(class_3222 player) {
      return canInterrupt(player) && !cj.isBusy(player);
   }

   private static void sendSurvivalStats(MinecraftServer server, class_3222 player, GirlEntity bonfie) {
      long var3 = server.method_30002().method_8532() / 24000L;
      HN var5 = HN.get(server);
      var5.getOrCreate(player.method_5667(), bonfie.girlAssetId(), var3);
      int var6 = var5.dayOf(player.method_5667(), bonfie.girlAssetId(), var3);
      SurvivalEvent var7 = SurvivalEvent.after(var6);
      player.method_7353(class_2561.method_43469("bonfie.admin.survival.stat_day", new Object[]{var6}), false);
      if (var7 == null) {
         player.method_7353(class_2561.method_43471("bonfie.admin.survival.stat_done"), false);
      } else {
         player.method_7353(class_2561.method_43469("bonfie.admin.survival.stat_next", new Object[]{var7.day()}), false);
         player.method_7353(class_2561.method_43469("bonfie.admin.survival.stat_left", new Object[]{var7.day() - var6}), false);
      }
   }

   public static void broadcastSleepLieDown(class_3222 player, GirlEntity girl) {
      broadcastPlayerContactAnim(player, girl, "sleep_together");
   }

   private static void setRemoteFollowPolicy(GirlEntity bonfie, BonfieFollowPolicy policy) {
      bonfie.setFollowPolicy(policy);
      bonfie.setMode(BonfieMode.FOLLOW);
      bonfie.requestAction("nod_smile");
   }

   public static boolean declinesOrder(GirlEntity bonfie) {
      if (Ed.refusesTasks(bonfie)) {
         bonfie.refuseWithMessage(bonfie.taskRefuseLine());
         return true;
      } else if (bonfie.getFreeWill().refusesOrder()) {
         return true;
      } else {
         bonfie.getFreeWill().beginShift();
         return false;
      }
   }

   public static void sendConcertEnd(class_3222 player, boolean aborted) {
      if (!player.method_31481()) {
         class_2540 var2 = PacketByteBufs.create();
         var2.writeBoolean(aborted);
         ServerPlayNetworking.send(player, CONCERT_END, var2);
      }
   }

   public static void sendOpenGuidebook(class_3222 player) {
      ServerPlayNetworking.send(player, OPEN_GUIDEBOOK, PacketByteBufs.create());
   }

   public static void sendMissileView(class_3222 player, GirlEntity girl, List<Integer> missiles) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10804(girl.method_5628());
      var3.method_10804(missiles.size());

      for (int var5 : missiles) {
         var3.method_10804(var5);
      }

      ServerPlayNetworking.send(player, MISSILE_VIEW, var3);
   }

   public static boolean canEditModConfig(class_3222 player) {
      return player.method_5682() != null && (player.method_5682().method_3724() || player.method_5687(2));
   }

   public static void sendCutsceneWalk(class_3222 player, class_243 target, float endYaw) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeDouble(target.field_1352);
      var3.writeDouble(target.field_1351);
      var3.writeDouble(target.field_1350);
      var3.writeFloat(endYaw);
      ServerPlayNetworking.send(player, CUTSCENE_WALK, var3);
   }

   private static void tellTime(GirlEntity bonfie, class_3222 player) {
      if (bonfie.isChatEnabled()) {
         long var2 = bonfie.method_37908().method_8532();
         long var4 = var2 % 24000L;
         long var6 = var2 / 24000L;
         int var8 = (int)((var4 / 1000L + 6L) % 24L);
         int var9 = (int)(var4 % 1000L * 60L / 1000L);
         String var10 = MOON_PHASES[bonfie.method_37908().method_30273()];
         class_2338 var11 = bonfie.method_24515();
         sayRaw(
            bonfie,
            player,
            class_2561.method_43469(
               "bonfie.time.clock", new Object[]{String.format("%02d:%02d", var8, var9), class_2561.method_43471(dayPartRu(var4)), var6 + 1L}
            )
         );
         sayRaw(bonfie, player, class_2561.method_43469("bonfie.time.moon", new Object[]{class_2561.method_43471(var10)}));
         sayRaw(bonfie, player, class_2561.method_43469("bonfie.time.position", new Object[]{var11.method_10263(), var11.method_10264(), var11.method_10260()}));
      }
   }

   public static void sendOpenMenu(class_3222 player, GirlEntity bonfie) {
      if (canInterrupt(player)) {
         ServerPlayNetworking.send(player, OPEN_MENU, menuPayload(player, bonfie));
      }
   }

   public static void sendSurvivalGear(class_3222 player, boolean amulet, boolean ring) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeBoolean(amulet);
      var3.writeBoolean(ring);
      ServerPlayNetworking.send(player, SURVIVAL_GEAR, var3);
   }

   public static void sendBirthdayProfile(class_3222 player, int entityId) {
      if (player.method_5682() != null) {
         aD var2 = aM.get(player.method_5682()).getPlayer(player.method_5667());
         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(entityId);
         var3.writeBoolean(var2.isConfigured());
         var3.method_10788(var2.getName(), 48);
         var3.method_10804(var2.getAge());
         var3.method_10788(var2.getGender().getId(), 16);
         var3.method_10788(var2.getMode().getId(), 16);
         var3.method_10804(var2.getDayOfMonth());
         var3.method_10804(var2.getRealDay());
         var3.method_10804(var2.getRealMonth());
         var3.method_10788(var2.getFavoriteColor().getId(), 20);
         var3.method_10788(var2.getFavoriteAnimal().getId(), 20);
         var3.method_10788(var2.getLikesInGirl().getId(), 20);
         var3.method_10788(var2.getFear().getId(), 20);
         var3.method_10788(var2.getFavoriteBiome().getId(), 20);
         var3.method_10788(var2.getFavoriteFood().getId(), 20);
         var3.method_10804(var2.getChangesLeft());
         var3.writeBoolean(var2.canEdit());
         ServerPlayNetworking.send(player, BIRTHDAY_PROFILE, var3);
      }
   }

   public static void sendGuitarEnd(class_3222 player, int outcome, float health, int hits, int misses, int maxCombo, int perfects) {
      if (player.field_13987 != null) {
         class_2540 var7 = PacketByteBufs.create();
         var7.method_10804(outcome);
         var7.writeFloat(health);
         var7.method_10804(hits);
         var7.method_10804(misses);
         var7.method_10804(maxCombo);
         var7.method_10804(perfects);
         ServerPlayNetworking.send(player, GUITAR_END, var7);
      }
   }

   private static String dayPartRu(long timeOfDay) {
      if (timeOfDay < 1000L) {
         return "bonfie.networking.52";
      } else if (timeOfDay < 6000L) {
         return "bonfie.networking.53";
      } else if (timeOfDay < 9000L) {
         return "bonfie.networking.54";
      } else if (timeOfDay < 12000L) {
         return "bonfie.networking.55";
      } else if (timeOfDay < 13000L) {
         return "bonfie.networking.56";
      } else if (timeOfDay < 18000L) {
         return "bonfie.networking.57";
      } else {
         return timeOfDay < 22000L ? "bonfie.networking.58" : "bonfie.networking.59";
      }
   }

   public static void sendPreludeBegin(class_3222 player, int girlId, byte sceneGirl, int scene) {
      if (player.field_13987 != null) {
         class_2540 var4 = PacketByteBufs.create();
         var4.method_10804(girlId);
         var4.writeByte(sceneGirl);
         var4.method_10804(scene);
         ServerPlayNetworking.send(player, PRELUDE_BEGIN, var4);
      }
   }

   public static void playPlayerClip(class_3222 actor, GirlEntity bonfie, String clip) {
      broadcastPlayerContactAnim(actor, bonfie, clip);
   }

   private static String providerId(A credentials) {
      return credentials.provider().name().toLowerCase(Locale.ROOT);
   }

   public static void sendGuitarJudge(class_3222 player, int grade, int combo) {
      if (player.field_13987 != null) {
         class_2540 var3 = PacketByteBufs.create();
         var3.method_10804(grade);
         var3.method_10804(combo);
         ServerPlayNetworking.send(player, GUITAR_JUDGE, var3);
      }
   }

   public static void sendScreenshotRequest(class_3222 player, int token) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(token);
      ServerPlayNetworking.send(player, REQUEST_SCREENSHOT, var2);
   }

   public static void sendAwakeningCinema(class_3222 player, GirlEntity girl) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(girl.method_5628());
      ServerPlayNetworking.send(player, AWAKENING_CINEMA, var2);
   }

   public static boolean repeatContactGesture(GirlEntity bonfie, class_3222 player) {
      if (!bonfie.isContactRepeatOpen()) {
         return false;
      } else if (bonfie.getContactPlayer() != player) {
         return false;
      } else {
         ContactGesture var2 = ContactGesture.byId(bonfie.getContactAction());
         if (var2 == null) {
            return false;
         } else {
            bonfie.beginContactRepeatRound();
            startContactRound(bonfie, player, var2);
            sendContactPrompt(player, false);
            Gt.extend(bonfie, player, var2.promptTicks() + 80);
            return true;
         }
      }
   }

   public static boolean canDisturb(class_1657 player) {
      return player instanceof class_3222 var1 && canDisturb(var1);
   }

   private static void launchControlledMissile(MinecraftServer server, class_3222 player, GirlEntity bonfie) {
      if (!server.method_3724() || server.method_3860()) {
         player.method_7353(class_2561.method_43471("bonfie.msg.missile_control_multiplayer"), false);
      } else if (isInControlledMissileRange(player, bonfie)) {
         if (!bonfie.method_24345() && !bonfie.isLyingInBed() && !bonfie.isHeldStill()) {
            int var3 = bonfie.controlledMissileCooldownLeft();
            if (var3 > 0) {
               int var6 = (var3 + 19) / 20;
               bonfie.sayTo(player, class_2561.method_43469("bonfie.msg.missile_control_cooldown", new Object[]{var6}));
            } else {
               int var4 = bonfie.fireControlledMissile(player);
               if (var4 >= 0) {
                  bonfie.sayTo(player, "bonfie.msg.missile_control_launch");
                  class_2540 var5 = PacketByteBufs.create();
                  var5.method_10804(var4);
                  ServerPlayNetworking.send(player, MISSILE_CONTROL, var5);
               }
            }
         } else {
            bonfie.sayTo(player, "bonfie.msg.missile_control_busy");
         }
      }
   }

   public static void sendHomeLayout(class_3222 player, int girlEntityId, BI layout) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girlEntityId);
      layout.write(var3);
      ServerPlayNetworking.send(player, HOME_MAP, var3);
   }

   public static void sendGatherCfg(class_3222 player, GirlEntity bonfie) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(bonfie.method_5628());
      class_2487 var3 = bonfie.getGatherSettings().toSyncNbt();
      var3.method_10569("ChopKind", bonfie.getChopTask().getId());
      var3.method_10569("MineKind", bonfie.getMineTask().getId());
      var3.method_10569("DigKind", bonfie.getDigTask().getId());
      var3.method_10569("Task", bonfie.getMode() == BonfieMode.GATHER ? bonfie.getGatherTask().getId() : -1);
      var2.method_10794(var3);
      ServerPlayNetworking.send(player, GATHER_CFG_SYNC, var2);
   }

   private static void sayRaw(GirlEntity bonfie, class_3222 player, class_2561 text) {
      if (bonfie.isChatEnabled()) {
         bonfie.startTalking(text);
         player.method_7353(bonfie.chatLine(text), false);
      }
   }

   public static void sendSceneQuit() {
      ClientPlayNetworking.send(SCENE_QUIT, PacketByteBufs.create());
   }

   private static void registerHomeReceivers() {
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_HOME_MAP, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "home");
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_ROOM_STATUS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         RoomStatus var6 = RoomStatus.byIndex(buf.readByte());
         int var7 = Math.min(buf.method_10816(), 64);
         int[] var8 = new int[var7];

         for (int var9 = 0; var9 < var7; var9++) {
            var8[var9] = buf.method_10816();
         }

         server.execute(() -> {
            if (getOwnedBonfie(player, var5) != null) {
               BF.applyStatus(player, var8, var6);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RENAME_ROOM, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         String var7 = buf.method_10800(64);
         server.execute(() -> {
            if (getOwnedBonfie(player, var5) != null) {
               BF.renameRoom(player, var6, var7);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RENAME_HOME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(64);
         server.execute(() -> {
            if (getOwnedBonfie(player, var5) != null) {
               BF.renameHome(player, var6);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DELETE_ROOM, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         server.execute(() -> {
            if (getOwnedBonfie(player, var5) != null) {
               BF.removeRoom(player, var6);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(MERGE_ROOMS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         server.execute(() -> {
            if (getOwnedBonfie(player, var5) != null) {
               BF.mergeRooms(player, var6, var7);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(ADD_ROOM_KIND, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(24);
         int var7 = buf.readInt();
         boolean var8 = buf.readBoolean();
         byte var9 = buf.readByte();
         server.execute(() -> {
            GirlEntity var7x = getOwnedBonfie(player, var5);
            if (var7x != null) {
               BO var8x = BF.addKind(player, var6, var7, var8, BonfieCareTask.byId(var9));
               if (var8x == null) {
                  player.method_7353(class_2561.method_43469("bonfie.home.kind.full", new Object[]{8}), false);
               }

               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DELETE_ROOM_KIND, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               BF.removeKind(player, var6);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_ROOM_KIND, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         int var7 = Math.min(buf.method_10816(), 64);
         int[] var8 = new int[var7];

         for (int var9 = 0; var9 < var7; var9++) {
            var8[var9] = buf.method_10816();
         }

         server.execute(() -> {
            GirlEntity var5x = getOwnedBonfie(player, var5);
            if (var5x != null) {
               BF.applyKind(player, var8, var6);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(AUTO_ROOMS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               int var4 = BF.autoAssign(player);
               player.method_7353(class_2561.method_43469(var4 > 0 ? "bonfie.home.auto.done" : "bonfie.home.auto.none", new Object[]{var4}), false);
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CONSOLE_DONE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && var2.isAwaitingBoot()) {
               var2.setAwaitingBoot(false);
               var2.requestActionForced("look_around");
               var2.playTalkSound();
               var2.triggerDynamicSmile();
               sendDialogueLine(player, var2.method_5628(), rZ.getNode(var2.firstGreetingNodeIdPublic()));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         RESET_SOFTWARE,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            server.execute(
               () -> {
                  GirlEntity var2 = getOwnedBonfie(player, var5);
                  if (var2 != null) {
                     if (var2.getSoftwareInstall().isRunning()) {
                        var2.sayTo(player, "bonfie.software.busy");
                     } else if (!var2.resetSoftware()) {
                        var2.sayTo(player, "bonfie.software.reset_none");
                     } else {
                        var2.sayTo(
                           player,
                           class_2561.method_43469("bonfie.software.reset_done", new Object[]{GirlSoftware.systemName(var2.method_5476(), var2.getSoftware())})
                        );
                        sendMenuState(player, var2);
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(SET_HOME_FOCUS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               BL var4 = BL.get(server);
               BI var5x = var4.layoutOf(player);
               var5x.setFocus(var5x.focus().next());
               var4.touch();
               var3.sayTo(player, class_2561.method_43469("bonfie.home.focus_set", new Object[]{var5x.focus().displayName()}));
               sendMenuState(player, var3);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RESET_HOME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               BF.reset(player);
               var3.sayTo(player, "bonfie.home.reset_done");
               sendHomeLayout(player, var5, BL.get(server).layoutOf(player));
            }
         });
      });
   }

   private static void sendPlayerContactAnim(class_3222 viewer, class_3222 actor, GirlEntity bonfie, String clip) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeInt(actor.method_5628());
      var4.writeInt(bonfie.method_5628());
      var4.method_10814(clip);
      ServerPlayNetworking.send(viewer, PLAYER_CONTACT_ANIM, var4);
   }

   public static void sendNovelSettings(class_3222 player, GirlEntity girl) {
      EG var2 = girl.getRelationship().getNovel();
      Dm var3 = girl.getMemory();
      long var4 = var3.firstDayOf(MemoryKind.FIRST_MEETING);
      long var6 = var4 < 0L ? 0L : Math.max(1L, var3.today() - var4 + 1L);
      class_2540 var8 = PacketByteBufs.create();
      var8.writeInt(girl.method_5628());
      var8.writeByte(var2.getStyle().ordinal());
      var8.writeByte(var2.getDepth());
      var8.writeByte(var2.getReplyLength());
      var8.writeByte(var2.getInitiative());
      var8.writeFloat(girl.getMood());
      var8.writeFloat(girl.getAffection());
      var8.writeFloat(var2.getLove(girl.getAffection()));
      var8.writeInt(var2.getTrust());
      var8.writeLong(var2.getTotalMessages());
      var8.writeInt(var2.getCompliments());
      var8.writeInt(var3.count(MemoryKind.GIFT));
      var8.writeInt(novelAdventureCount(var3));
      var8.writeLong(var6);
      var8.writeByte(girl.getRelationship().getStage().ordinal());
      var8.writeInt(var2.getMilestones().size());
      ServerPlayNetworking.send(player, NOVEL_SETTINGS, var8);
   }

   public static void sendAiSettings(class_3222 player, GirlEntity girl) {
      u var2 = u.get();
      O var3 = P.get(player.method_5667());
      A var4 = var2.resolveFor(player.method_5667());
      class_2540 var5 = PacketByteBufs.create();
      var5.writeInt(girl.method_5628());
      var5.writeByte(var2.menuStateFor(player.method_5667()));
      var5.writeBoolean(var3 != null && var3.hasKey());
      var5.method_10788((var3 != null ? var3.provider() : var4.provider()).getId(), 64);
      var5.method_10788(var3 == null ? "" : var3.model(), 128);
      var5.method_10788(var3 == null ? "" : var3.endpoint(), 256);
      var5.writeBoolean(var3 == null || var3.useFreeModels());
      var5.writeBoolean(var3 == null || var3.autoFailover());
      var5.writeInt(var3 == null ? 0 : var3.fallbackCount());
      var5.writeDouble(var3 == null ? var2.getTemperature() : var3.temperature(var2.getTemperature()));
      var5.writeBoolean(var3 != null && var3.hasOwnTemperature());
      var5.method_10788(var2.getVoiceEngine(), 16);
      var5.writeBoolean(var3 != null && var3.hasVoiceKey());
      var5.writeBoolean((var3 != null ? var3.provider() : var4.provider()).supportsSpeech());
      var5.method_10788(girl.getCharacterInstruction(), 1000);
      var5.writeBoolean(var2.isEventLines());
      var5.writeBoolean(girl.isDisagreementAllowed());
      var5.writeBoolean(P.isMailLetters(player.method_5667()));
      ServerPlayNetworking.send(player, AI_SETTINGS, var5);
   }

   public static void sendDanceEnd(class_3222 player, int score, int rank, int maxCombo, int perfects, int greats, int goods, int misses) {
      if (player.field_13987 != null) {
         class_2540 var8 = PacketByteBufs.create();
         var8.method_10804(score);
         var8.method_10804(rank);
         var8.method_10804(maxCombo);
         var8.method_10804(perfects);
         var8.method_10804(greats);
         var8.method_10804(goods);
         var8.method_10804(misses);
         ServerPlayNetworking.send(player, DANCE_END, var8);
      }
   }

   public static void playPlayerContactAnim(class_3222 player, GirlEntity girl, String clip) {
      broadcastPlayerContactAnim(player, girl, clip);
   }

   public static class_2248 gatherableBlock(String id) {
      class_2960 var1 = class_2960.method_12829(id == null ? "" : id.trim());
      if (var1 != null && class_7923.field_41175.method_10250(var1)) {
         class_2248 var2 = (class_2248)class_7923.field_41175.method_10223(var1);
         if (!var2.method_9564().method_26215() && !(var2 instanceof class_2404)) {
            if (var2.method_36555() < 0.0F) {
               return null;
            } else {
               return var2.method_8389() == class_1802.field_8162 ? null : var2;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void sendQuestList(class_3222 player) {
      KM.send(player, null);
   }

   public static void sendGuitarHealth(class_3222 player, float health) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeFloat(health);
      ServerPlayNetworking.send(player, GUITAR_HEALTH, var2);
   }

   public static void sendCutsceneLine(class_3222 player, GirlEntity girl, class_2561 text) {
      if (Gu.watching(player)) {
         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(girl.method_5628());
         var3.method_10805(girl.girlDisplayName());
         var3.method_10805(text);
         ServerPlayNetworking.send(player, CUTSCENE_LINE, var3);
      }
   }

   public static void sendDanceBegin(class_3222 player, int girlId, GameDifficulty difficulty, rW song, float facing, boolean auto) {
      class_2540 var6 = PacketByteBufs.create();
      var6.method_10804(girlId);
      var6.method_10804(difficulty.ordinal());
      var6.method_10804(song.ordinal());
      var6.writeFloat(facing);
      var6.writeBoolean(auto);
      ServerPlayNetworking.send(player, DANCE_BEGIN, var6);
   }

   public static void sendMiniGameTurn(class_3222 player, Dw session, int[] afterPlayer, int[] afterGirl, List<class_2561> lines) {
      class_2540 var5 = PacketByteBufs.create();
      var5.method_10788(session.getGame().getId(), 32);
      var5.writeLong(session.getClientSessionId());
      var5.writeInt(afterPlayer.length);

      for (int var9 : afterPlayer) {
         var5.writeInt(var9);
      }

      var5.writeBoolean(afterGirl != null);
      if (afterGirl != null) {
         for (int var17 : afterGirl) {
            var5.writeInt(var17);
         }
      }

      var5.writeByte(session.outcome());
      Dx var11 = session.getStake();
      var5.method_10788(var11 == null ? "" : var11.item().getId(), 32);
      var5.writeInt(var11 == null ? 0 : var11.amount());
      ArrayList var13 = new ArrayList();

      for (class_2561 var18 : lines) {
         if (var18 != null) {
            var13.add(var18);
         }
      }

      var5.writeInt(var13.size());

      for (class_2561 var19 : var13) {
         var5.method_10805(var19);
      }

      ServerPlayNetworking.send(player, MINIGAME_STATE, var5);
   }

   private static SurvivalEvent survivalEventAt(int index) {
      SurvivalEvent[] var1 = SurvivalEvent.values();
      return index >= 0 && index < var1.length ? var1[index] : null;
   }

   public static void playTrackFor(class_3222 listener, GirlEntity girl, class_2960 sound) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.method_10812(sound);
      ServerPlayNetworking.send(listener, PLAY_TRACK, var3);
   }

   public static void sendSceneStageFade(class_3222 player) {
      if (player.field_13987 != null) {
         ServerPlayNetworking.send(player, SCENE_STAGE_FADE, PacketByteBufs.create());
      }
   }

   public static void sendStakeState(class_3222 player) {
      StakeItem var1 = DB.get(player);
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10788(var1 == null ? "" : var1.getId(), 32);
      ServerPlayNetworking.send(player, STAKE_STATE, var2);
   }

   public static void sendSoftwareUpdate(class_3222 player, GirlEntity girl, GirlSoftware previous, GirlSoftware installed) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeInt(girl.method_5628());
      var4.writeByte(previous.version());
      var4.writeByte(installed.version());
      ServerPlayNetworking.send(player, OPEN_SOFTWARE_UPDATE, var4);
   }

   public static void sendSceneEnd(class_3222 player) {
      if (player.field_13987 != null) {
         ServerPlayNetworking.send(player, SCENE_END, PacketByteBufs.create());
      }
   }

   public static void sendSurvivalScene(class_3222 player, GirlEntity girl, byte stage, HH script, byte choice, List<HI> recalls) {
      class_2540 var6 = PacketByteBufs.create();
      var6.writeInt(girl.method_5628());
      var6.writeByte(stage);
      var6.method_10788(script.id(), 32);
      var6.method_10804(script.days());
      var6.method_10804(script.lines());
      var6.writeBoolean(script.prophecy());
      var6.method_10788(player.method_5477().getString(), 48);
      var6.writeByte(choice);
      var6.method_10804(recalls.size());

      for (HI var8 : recalls) {
         var6.method_10788(var8.kind(), 32);
         var6.method_10804(var8.variant());
      }

      ServerPlayNetworking.send(player, SURVIVAL_SCENE, var6);
   }

   private static void startContactRound(GirlEntity bonfie, class_3222 player, ContactGesture gesture) {
      bonfie.requestActionForced(gesture.girlClipFor(bonfie));
      if (gesture == ContactGesture.SCRATCH_TAIL) {
         bonfie.playGiggleSound();
      }

      bonfie.triggerDynamicSmile();
      int var3 = gesture.faceTicks();
      if (gesture.faceDelayTicks() > 0) {
         bonfie.scheduleContactFace(gesture.face(), gesture.faceDelayTicks(), var3);
      } else {
         bonfie.triggerContactFace(gesture.face(), var3);
      }

      broadcastPlayerContactAnim(player, bonfie, gesture.playerClipFor(bonfie));
   }

   public static void sendSleepCutscene(class_3222 player, GirlEntity girl, int duration, class_243 walkTo, float endYaw) {
      Gt.send(girl.method_5628(), player, duration, false, walkTo, endYaw);
   }

   public static void sendDismantleBegin(class_3222 player, int girlId, String girlKey, List<String> recalls) {
      if (player.field_13987 != null) {
         class_2540 var4 = PacketByteBufs.create();
         var4.method_10804(girlId);
         var4.method_10788(girlKey, 32);
         var4.method_10804(recalls.size());

         for (String var6 : recalls) {
            var4.method_10788(var6, 128);
         }

         ServerPlayNetworking.send(player, DISMANTLE_BEGIN, var4);
      }
   }

   public static void sendBirthdayScene(
      class_3222 player, GirlEntity girl, byte stage, aD profile, boolean hasMemory, byte choice, int girlAgeMonths, boolean playerBirthday, int facts
   ) {
      class_2540 var9 = PacketByteBufs.create();
      var9.writeInt(girl.method_5628());
      var9.writeByte(stage);
      String var10 = profile.isConfigured() ? profile.getName() : player.method_5477().getString();
      var9.method_10788(var10, 48);
      var9.method_10804(profile.getAge());
      var9.method_10804(girlAgeMonths);
      var9.method_10788(profile.getFavoriteColor().getId(), 20);
      var9.method_10788(profile.getFavoriteAnimal().getId(), 20);
      var9.writeBoolean(hasMemory);
      var9.writeByte(choice);
      var9.writeBoolean(playerBirthday);
      var9.method_10804(facts);
      ServerPlayNetworking.send(player, BIRTHDAY_SCENE, var9);
   }

   private static void broadcastPlayerContactAnim(class_3222 actor, GirlEntity bonfie, String clip) {
      for (class_3222 var4 : PlayerLookup.tracking(actor)) {
         sendPlayerContactAnim(var4, actor, bonfie, clip);
      }

      sendPlayerContactAnim(actor, actor, bonfie, clip);
   }

   public static void sendAiTaskOffer(class_3222 player, GirlEntity bonfie, AiTask task) {
      if (canInterrupt(player)) {
         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(bonfie.method_5628());
         var3.method_10805(task.displayName());
         ServerPlayNetworking.send(player, AI_TASK_OFFER, var3);
      }
   }

   public static void performContactGesture(GirlEntity bonfie, class_3222 player, String action) {
      if ("tohug".equalsIgnoreCase(action) || "back_hug".equals(action)) {
         bonfie.clearContactSequence();
         Gn.start(bonfie, player, Ge.BACK_HUG);
      } else if (!Gn.active(bonfie)) {
         if (!"birthday_morning".equals(action) && !"birthday_player_morning".equals(action)) {
            if ("survival_event".equals(action)) {
               if (!HK.completeApproach(bonfie, player)) {
                  bonfie.clearContactSequence();
               }
            } else if ("bonfie_hack_approach".equals(action)) {
               sV.completeHackApproach(player, bonfie);
               bonfie.clearContactSequence();
            } else if (action.startsWith("play:")) {
               String var8 = action.substring("play:".length());
               bonfie.requestActionForced("nod_smile");
               bonfie.beginContactGesture(player, action, 20, null, -1);
               sendOpenMiniGames(player, bonfie, var8);
            } else {
               ContactGesture var3 = ContactGesture.byId(action);
               if (var3 == null) {
                  bonfie.requestActionForced(action);
                  bonfie.triggerBlushFace(90);
                  sayContactLine(bonfie, player, action);
               } else {
                  sV.recordPhysicalContact(player, bonfie);
                  if (var3 == ContactGesture.HUG || var3 == ContactGesture.KISS) {
                     bonfie.sootheFromStorm();
                  }

                  startContactRound(bonfie, player, var3);
                  if (var3 == ContactGesture.BIRTHDAY_HUG) {
                     aI.onFinaleHugStarted(bonfie, player);
                  }

                  int var4 = var3.promptTicks();
                  boolean var5 = var3.repeatableFor(bonfie);
                  int var6 = !var5 && var3.repeatable() ? 0 : 80;
                  bonfie.beginContactGesture(player, action, var4 + var6, null, -1);
                  if (var5) {
                     bonfie.armContactRepeat(var4);
                  }

                  if (var3 == ContactGesture.SPANK && var3.celestiaClip(bonfie) != null) {
                     scheduleCelestiaSlap(bonfie);
                  } else if (var3 == ContactGesture.KISS) {
                     bonfie.scheduleContactSounds(Hn.CONTACT_KISS, 0.9F, 1.0F, 107);
                  }

                  FV var7 = FV.byClip(var3.playerClipFor(bonfie));
                  if (var7 != null) {
                     Gt.beginAuthored(bonfie, player, var7, var4 + var6);
                  } else {
                     Gt.begin(
                        bonfie, player, var3.distanceFor(bonfie), var3.faceYFor(bonfie), var4 + var6, var3.sideOffsetFor(bonfie), var3.aimDepthFor(bonfie)
                     );
                  }

                  if (var3 != ContactGesture.HUG || !aI.consumeMorningHug(player)) {
                     sayContactLine(bonfie, player, action);
                  }
               }
            }
         } else {
            if (!aI.completeApproach(bonfie, player)) {
               bonfie.clearContactSequence();
            }
         }
      }
   }

   private static boolean homeConfigured(GirlEntity bonfie) {
      BI var1 = BL.forOwner(bonfie);
      return var1 != null && var1.isConfigured();
   }

   public static void sendDiary(class_3222 player) {
      ArrayList var1 = new ArrayList();

      for (class_3218 var3 : player.method_5682().method_3738()) {
         for (GirlEntity var5 : var3.method_18198(
            class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.method_6181() && g.method_6171(player) && !g.isDlcDormant()
         )) {
            Dm var6 = var5.getMemory();
            String var7 = ci.girlId(var5);

            for (Dk var9 : var6.all()) {
               var1.add(new Es(var5.girlDisplayName(), var7, Dm.noteKey(var9, var7, 2), var6.daysSince(var9), var9.photo(), var9.weight()));
            }
         }
      }

      var1.sort((a, b) -> a.daysAgo() != b.daysAgo() ? Long.compare(a.daysAgo(), b.daysAgo()) : Integer.compare(b.weight(), a.weight()));
      class_2540 var10 = PacketByteBufs.create();
      var10.writeInt(var1.size());

      for (Es var12 : var1) {
         var10.method_10805(var12.girl());
         var10.method_10788(var12.girlId(), 32);
         var10.method_10788(var12.noteKey(), 128);
         var10.writeLong(var12.daysAgo());
         var10.writeLong(var12.photo());
      }

      ServerPlayNetworking.send(player, DIARY_LIST, var10);
   }

   public static void sendAiStatus(class_3222 player) {
      u var1 = u.get();
      A var2 = var1.resolveFor(player.method_5667());
      A var3 = var1.resolveVoiceFor(player.method_5667());
      class_2540 var4 = PacketByteBufs.create();
      var4.writeByte(var1.menuStateFor(player.method_5667()));
      var4.method_10788(var2.isUsable() ? providerId(var2) : "", 64);
      var4.method_10788(var2.isUsable() ? var2.modelName() : "", 128);
      byte var5 = (byte)(!var1.isVoiceReply() ? 0 : (var1.isLocalVoice() ? 2 : 1));
      var4.writeByte(var5);
      var4.method_10788(var5 == 1 && var3.isUsable() ? providerId(var3) : "", 64);
      var4.method_10788(var5 == 1 && var3.isUsable() ? var1.ttsModelName(var3.provider()) : "", 128);
      var4.writeBoolean(var1.isEventLines());
      var4.writeLong(X.micros());
      var4.writeLong(X.inputTokens());
      var4.writeLong(X.outputTokens());
      var4.writeLong(X.countedRequests());
      var4.writeBoolean(X.isIncomplete());
      long var6 = System.currentTimeMillis();

      for (C var11 : C.values()) {
         D var12 = F.report(var11);
         var4.writeInt(var12.total());
         var4.writeInt(var12.failed());
         var4.writeInt(var12.lastErrorCode());
         var4.method_10788(var12.lastError(), 256);
         var4.writeInt(secondsSince(var6, var12.lastErrorAt()));
         var4.writeInt(secondsSince(var6, var12.lastOkAt()));
      }

      ServerPlayNetworking.send(player, AI_STATUS, var4);
   }

   public static void sendNovelState(
      class_3222 player,
      GirlEntity girl,
      String line,
      List<String> choices,
      boolean waiting,
      float mood,
      float affection,
      float love,
      int trust,
      String sceneId,
      class_2561 memoryCard
   ) {
      class_2540 var11 = PacketByteBufs.create();
      var11.writeBoolean(true);
      var11.writeInt(girl.method_5628());
      var11.method_10788(sceneId == null ? "" : sceneId, 48);
      var11.method_10805((class_2561)(memoryCard == null ? class_2561.method_43473() : memoryCard));
      var11.method_10788(line == null ? "" : line, 800);
      var11.writeInt(Math.min(3, choices.size()));

      for (int var12 = 0; var12 < choices.size() && var12 < 3; var12++) {
         var11.method_10788((String)choices.get(var12), 180);
      }

      var11.writeBoolean(waiting);
      var11.writeFloat(mood);
      var11.writeFloat(affection);
      var11.writeFloat(love);
      var11.writeInt(trust);
      ServerPlayNetworking.send(player, NOVEL_STATE, var11);
   }

   private static void sayContactLine(GirlEntity bonfie, class_3222 player, String action) {
      String var3 = bonfie.contactLine(action);
      if (var3 != null) {
         bonfie.sayTo(player, var3);
      }
   }

   public static void playLocalTrackAt(class_3222 listener, class_2960 sound, class_243 pos, float volume) {
      class_2540 var4 = PacketByteBufs.create();
      var4.method_10812(sound);
      var4.writeDouble(pos.field_1352);
      var4.writeDouble(pos.field_1351);
      var4.writeDouble(pos.field_1350);
      var4.writeFloat(volume);
      ServerPlayNetworking.send(listener, PLAY_LOCAL_TRACK, var4);
   }

   public static void stopTrackAround(class_3218 world, class_3414 sound) {
      stopTrackAround(world, sound.method_14833());
   }

   public static void sendGuitarBegin(class_3222 player, int sceneId, int girlId, GameDifficulty difficulty, GuitarSong song) {
      class_2540 var5 = PacketByteBufs.create();
      var5.method_10804(sceneId);
      var5.method_10804(girlId);
      var5.method_10804(difficulty.ordinal());
      var5.method_10804(song.ordinal());
      ServerPlayNetworking.send(player, GUITAR_BEGIN, var5);
   }

   public static void sendConcertBegin(class_3222 player, int[] girls, class_243[] spots, float facing) {
      class_2540 var4 = PacketByteBufs.create();
      var4.method_10804(girls.length);

      for (int var5 = 0; var5 < girls.length; var5++) {
         var4.method_10804(girls[var5]);
         var4.writeDouble(spots[var5].field_1352);
         var4.writeDouble(spots[var5].field_1351);
         var4.writeDouble(spots[var5].field_1350);
      }

      var4.writeFloat(facing);
      ServerPlayNetworking.send(player, CONCERT_BEGIN, var4);
   }

   private static GirlEntity nearestFollowGirl(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         GirlEntity var9 = null;
         double var3 = Double.MAX_VALUE;

         for (GirlEntity var6 : var1.method_8390(
            GirlEntity.class, player.method_5829().method_1014(48.0), g -> g.method_5805() && g.method_6171(player) && g.getMode() == BonfieMode.FOLLOW
         )) {
            double var7 = var6.method_5858(player);
            if (var7 < var3) {
               var3 = var7;
               var9 = var6;
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   public static void broadcastSleepSit(class_3222 player, GirlEntity girl) {
      broadcastPlayerContactAnim(player, girl, "sleep_sit");
   }

   public static void sendSceneBegin(class_3222 player, int sceneId, boolean timedSkip) {
      if (player.field_13987 != null) {
         class_2540 var3 = PacketByteBufs.create();
         var3.method_10804(sceneId);
         var3.writeBoolean(timedSkip);
         ServerPlayNetworking.send(player, SCENE_BEGIN, var3);
      }
   }

   public static void sendDanceJudge(class_3222 player, int grade, int combo, float gauge, int score) {
      if (player.field_13987 != null) {
         class_2540 var5 = PacketByteBufs.create();
         var5.method_10804(grade);
         var5.method_10804(combo);
         var5.writeFloat(gauge);
         var5.method_10804(score);
         ServerPlayNetworking.send(player, DANCE_JUDGE, var5);
      }
   }

   private static void menuTour(class_3222 player, GirlEntity girl, String feature) {
      d.note(player, girl, feature);
   }

   public static void stopTrackAround(class_3218 world, class_2960 sound) {
      for (class_3222 var3 : world.method_18456()) {
         class_2540 var4 = PacketByteBufs.create();
         var4.method_10812(sound);
         ServerPlayNetworking.send(var3, STOP_TRACK, var4);
      }
   }

   private static int novelAdventureCount(Dm memory) {
      return memory.count(MemoryKind.CAVE)
         + memory.count(MemoryKind.RAID)
         + memory.count(MemoryKind.NETHER)
         + memory.count(MemoryKind.END)
         + memory.count(MemoryKind.RESCUE)
         + memory.count(MemoryKind.BOSS)
         + memory.count(MemoryKind.DRAGON)
         + memory.count(MemoryKind.RIDE)
         + memory.count(MemoryKind.SLEEP)
         + memory.count(MemoryKind.NIGHT_HORDE)
         + memory.count(MemoryKind.DEEP_MINING)
         + memory.count(MemoryKind.STORM);
   }

   private static void scheduleCelestiaSlap(GirlEntity bonfie) {
      bonfie.scheduleContactSounds(Hn.CONTACT_SLAP, 0.75F, 1.0F, 44);
      bonfie.scheduleContactEvent(
         52,
         p -> {
            bonfie.method_37908()
               .method_43128(null, bonfie.method_23317(), bonfie.method_23318(), bonfie.method_23321(), Hn.HURT, class_3419.field_15254, 0.55F, 0.82F);
            bonfie.triggerAngryFace(90);
         }
      );
      bonfie.scheduleContactEvent(
         88,
         p -> bonfie.method_37908()
            .method_43128(null, p.method_23317(), p.method_23320(), p.method_23321(), Hn.CONTACT_SLAP, class_3419.field_15254, 1.0F, 1.0F)
      );
      bonfie.scheduleContactEvent(90, p -> {
         double var2 = p.method_23317() - bonfie.method_23317();
         double var4 = p.method_23321() - bonfie.method_23321();
         double var6 = Math.max(1.0E-4, Math.hypot(var2, var4));
         p.method_18800(var2 / var6 * 0.55, 0.22, var4 / var6 * 0.55);
         p.field_6037 = true;
      });
   }

   public static void registerServerReceivers() {
      bV.register();
      N.register();
      Eh.register();
      ServerPlayNetworking.registerGlobalReceiver(INNER_PUZZLE_MOVE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            if (var5 < 0) {
               Ly.close(player);
            } else {
               Ly.move(player, var5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_QUESTS, (server, player, handler, buf, sender) -> server.execute(() -> sendQuestList(player)));
      ServerPlayNetworking.registerGlobalReceiver(QUEST_RECHECK, (server, player, handler, buf, sender) -> {
         UUID var5 = buf.method_10790();
         server.execute(() -> KM.recheck(player, var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_DIARY, (server, player, handler, buf, sender) -> server.execute(() -> sendDiary(player)));
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_BIRTHDAY_PROFILE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "profile");
               sendBirthdayProfile(player, var5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         SAVE_BIRTHDAY_PROFILE,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            az var6 = new az(
               buf.method_10800(48),
               buf.method_10816(),
               ay.byId(buf.method_10800(16)),
               aB.byId(buf.method_10800(16)),
               buf.method_10816(),
               buf.method_10816(),
               buf.method_10816(),
               av.byId(buf.method_10800(20)),
               at.byId(buf.method_10800(20)),
               aA.byId(buf.method_10800(20)),
               ax.byId(buf.method_10800(20)),
               au.byId(buf.method_10800(20)),
               aw.byId(buf.method_10800(20))
            );
            server.execute(
               () -> {
                  if (getOwnedBonfie(player, var5) != null) {
                     aL var4 = aM.get(server).savePlayer(player.method_5667(), var6);
                     if (var4 == aL.SAVED) {
                        Fu.setGender(player, var6.gender() == ay.FEMALE);
                     }

                     String var5x = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.result.">(
                        var4.name().toLowerCase(Locale.ROOT)
                     );
                     player.method_7353(class_2561.method_43471(var5x), false);
                     sendBirthdayProfile(player, var5);
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(BIRTHDAY_REPLY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> aI.reply(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(SURVIVAL_REPLY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> HK.reply(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(SURVIVAL_ROCKET, (server, player, handler, buf, sender) -> server.execute(() -> Hz.fire(player)));
      ServerPlayNetworking.registerGlobalReceiver(OPEN_ACCESSORIES, (server, player, handler, buf, sender) -> server.execute(() -> Hy.openScreen(player)));
      ServerPlayNetworking.registerGlobalReceiver(START_MINIGAME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(32);
         String var7 = buf.method_10800(16);
         long var8 = buf.readLong();
         server.execute(() -> {
            GirlEntity var6x = getOwnedBonfie(player, var5);
            if (var6x != null) {
               menuTour(player, var6x, "minigame");
               Dw.start(player, var6x, MiniGame.byId(var6), GameDifficulty.byId(var7), var8);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(START_NOVEL, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            if (!EE.isActive(player)) {
               GirlEntity var2 = getOwnedBonfie(player, var5);
               if (var2 != null) {
                  menuTour(player, var2, "novel");
                  EE.start(player, var2);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(NOVEL_REPLY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         String var7 = buf.method_10800(400);
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               EE.reply(player, var4, var6, var7);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(NOVEL_TOUCH, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               EE.touch(player, var3, var6);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(NOVEL_GIFT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               EE.gift(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(END_NOVEL, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               EE.end(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_NOVEL_SETTINGS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "novel");
               sendNovelSettings(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_NOVEL_SETTING, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               EG var5x = var4.getRelationship().getNovel();
               switch (var6) {
                  case 0:
                     var5x.setStyle(switch (var7) {
                        case 1 -> EF.PLAYFUL;
                        case 2 -> EF.SERIOUS;
                        case 3 -> EF.INTELLECTUAL;
                        default -> EF.ROMANTIC;
                     });
                     break;
                  case 1:
                     var5x.setDepth(var7);
                     break;
                  case 2:
                     var5x.setReplyLength(var7);
                     break;
                  case 3:
                     var5x.setInitiative(var7);
                     break;
                  case 4:
                     var5x.clearHistory();
                     break;
                  default:
                     return;
               }

               sendNovelSettings(player, var4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_STAKE, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(32);
         server.execute(() -> {
            DB.set(player, StakeItem.byId(var5));
            sendStakeState(player);
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_STAKE, (server, player, handler, buf, sender) -> server.execute(() -> sendStakeState(player)));
      ServerPlayNetworking.registerGlobalReceiver(MINIGAME_MOVE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            Dw var2 = Dw.of(player);
            if (var2 != null) {
               if (var2.isRealtime()) {
                  var2.realtimeInput(var5);
               } else {
                  GirlEntity var3 = findOwnedGirl(player, var2.getGirlId());
                  if (var3 != null) {
                     var2.play(player, var3, var5);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(MINIGAME_REACT, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         server.execute(() -> {
            Dw var2 = Dw.of(player);
            if (var2 != null) {
               Dw.react(findOwnedGirl(player, var2.getGirlId()), var5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(END_MINIGAME, (server, player, handler, buf, sender) -> {
         long var5 = buf.readLong();
         server.execute(() -> {
            Dw var3 = Dw.of(player);
            if (var3 != null) {
               Dw.end(player, findOwnedGirl(player, var3.getGirlId()), var5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_AI_STATUS, (server, player, handler, buf, sender) -> server.execute(() -> sendAiStatus(player)));
      ServerPlayNetworking.registerGlobalReceiver(MENU_FOCUS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.markMenuFocus(player);
               sendMenuState(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SKIP_AWAKENING, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               Gp.skip(var2, player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(PLAYER_BUSY, (server, player, handler, buf, sender) -> {
         boolean var5 = buf.readBoolean();
         server.execute(() -> {
            if (var5) {
               cj.beat(player);
            } else {
               cj.free(player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIRECT_TOUCH_MODE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         boolean var6 = buf.readBoolean();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (var6) {
                  if (var3.method_5858(player) <= 25.0) {
                     var3.markDirectTouch(player);
                  }
               } else {
                  var3.clearDirectTouch(player);
                  var3.setTouchLying(false);
                  var3.setAutonomous(false);
                  var3.setMode(BonfieMode.FOLLOW);
                  var3.markInteraction();
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIRECT_TOUCH_CONTACT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         short var6 = buf.readUnsignedByte();
         boolean var7 = buf.readBoolean();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            DirectTouchPart var5x = DirectTouchPart.byId(var6);
            if (var4 != null && var5x != null) {
               zZ.react(player, var4, var5x, var7);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIRECT_TOUCH_POSE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         boolean var6 = buf.readBoolean();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!(var3.method_5858(player) > 25.0) && var3.isMenuFocused()) {
                  if (!var3.setTouchLying(var6) && var6 && !var3.isTouchLying()) {
                     String var4 = var3.touchLieRefusalKey();
                     player.method_7353(class_2561.method_43471(var4 != null ? var4 : "bonfie.touch.lie_refused.busy"), true);
                  }
               } else {
                  if (var6) {
                     player.method_7353(class_2561.method_43471("bonfie.touch.lie_refused.far"), true);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIRECT_TOUCH_KISS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         short var6 = buf.readUnsignedByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            DirectTouchPart var4 = DirectTouchPart.byId(var6);
            if (var3 != null && var4 != null && var3.canTouchLie()) {
               zZ.kiss(player, var3, var4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIRECT_TOUCH_GESTURE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.readUnsignedByte() - 1;
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null && !(var3.method_5858(player) > 25.0)) {
               DirectTouchPart var4 = DirectTouchPart.byId(var6);
               if (var6 < 0 || var4 != null) {
                  if (var4 == null || var3.isMenuFocused()) {
                     playPlayerContactAnim(player, var3, var4 == null ? "" : var4.playerGestureClip());
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(MENU_PORTRAIT_IDLE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && var2.isMenuFocused() && var2.canTakeFloorGesture()) {
               int var3 = PORTRAIT_IDLE_READY.getOrDefault(var2, 0);
               if (var2.field_6012 >= var3) {
                  PORTRAIT_IDLE_READY.put(var2, var2.field_6012 + 80);
                  switch (var2.method_6051().method_43048(5)) {
                     case 0:
                        var2.requestAction("wink");
                        break;
                     case 1:
                        var2.requestAction("nod_smile");
                        var2.triggerDynamicSmile();
                        break;
                     case 2:
                        var2.requestAction("ear_twitch_left");
                        break;
                     case 3:
                        var2.requestAction("ear_twitch_right");
                        break;
                     default:
                        var2.triggerDynamicSmile();
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(MENU_PORTRAIT_PET, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && var2.isMenuFocused()) {
               var2.receiveMenuPet(player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         SELECT_STYLE,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            short var6 = buf.readUnsignedByte();
            short var7 = buf.readUnsignedByte();
            server.execute(
               () -> {
                  GirlEntity var4 = getOwnedBonfie(player, var5);
                  if (var4 != null && var4.isMenuFocused()) {
                     GirlStyle var5x = GirlStyle.byIndex(var6, var4.girlAssetId());
                     if (var5x.ordinal() == var6 && var7 < var5x.getVariants()) {
                        if (var4.getStyle() != var5x || var4.getStyleVariant() != var7) {
                           var4.setStyleIndex(var6);
                           var4.setStyleVariant(var7);
                           var4.applyStyleDefaults(var5x);
                           var4.sayTo(
                              player,
                              class_2561.method_43469(
                                 var5x.renamesGirl() ? "bonfie.networking.62" : "bonfie.networking.62b", new Object[]{var5x.getDisplayName()}
                              )
                           );
                           menuTour(player, var4, "style");
                           sendMenuState(player, var4);
                        }
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(
         SET_SETTING,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            byte var6 = buf.readByte();
            byte var7 = buf.readByte();
            server.execute(
               () -> {
                  GirlEntity var4 = getOwnedBonfie(player, var5);
                  if (var4 != null) {
                     switch (var6) {
                        case 0:
                           var4.method_5803(var7 == 0);
                           var4.sayTo(player, var7 == 0 ? "bonfie.networking.1" : "bonfie.networking.2");
                           break;
                        case 1:
                           boolean var17 = var7 != 0;
                           if (!var17) {
                              var4.setFrozen(false);
                           }

                           var4.sayTo(player, var17 ? "bonfie.networking.3" : "bonfie.networking.4");
                           if (var17) {
                              var4.setFrozen(true);
                           }
                           break;
                        case 2:
                           var4.setDetectRadiusIdx(var7);
                           var4.sayTo(player, class_2561.method_43469("bonfie.msg.sensors_set", new Object[]{var4.getDetectRadius()}));
                           break;
                        case 3:
                           boolean var16 = var7 != 0;
                           if (var16) {
                              var4.setChatEnabled(true);
                              var4.sayTo(player, "bonfie.networking.5");
                           } else {
                              var4.sayTo(player, "bonfie.networking.6");
                              var4.setChatEnabled(false);
                           }
                           break;
                        case 4:
                           if (var4 instanceof xY var15 && var15.getVariant() == CompanionVariant.FRENNI) {
                              var15.setSilkTouch(var7 != 0);
                              var4.sayTo(player, var7 != 0 ? "bonfie.networking.7" : "bonfie.networking.8");
                           }
                           break;
                        case 5:
                        case 6:
                        case 7:
                           boolean var14 = var4 instanceof xY var19 && var19.getVariant() == CompanionVariant.FRENNI;
                           boolean var20 = !(var4 instanceof xY);
                           if (var14 || var20) {
                              BonfieOutfit var7x = BonfieOutfit.byId(var7);
                              boolean var8 = var7x == BonfieOutfit.DEFAULT;
                              String var9 = var7x.getDisplayName(var14).toLowerCase();
                              switch (var6) {
                                 case 6:
                                    var4.setMakeupColor(var7x.getId());
                                    var4.sayTo(
                                       player,
                                       var8
                                          ? class_2561.method_43471("bonfie.networking.11")
                                          : class_2561.method_43469("bonfie.msg.makeup_done", new Object[]{class_2561.method_43471(var9)})
                                    );
                                    break;
                                 case 7:
                                    var4.setHairColor(var7x.getId());
                                    var4.sayTo(
                                       player,
                                       var8
                                          ? class_2561.method_43471("bonfie.networking.12")
                                          : class_2561.method_43469("bonfie.msg.hair_done", new Object[]{class_2561.method_43471(var9)})
                                    );
                                    break;
                                 default:
                                    var4.setOutfitColor(var7x.getId());
                                    var4.sayTo(
                                       player,
                                       var8
                                          ? class_2561.method_43471("bonfie.networking.13")
                                          : class_2561.method_43469("bonfie.msg.outfit_done", new Object[]{class_2561.method_43471(var9)})
                                    );
                              }
                           }
                           break;
                        case 8:
                           if (var4.getOutfitColor() == 0 && var4.getMakeupColor() == 0 && var4.getHairColor() == 0) {
                              var4.sayTo(player, "bonfie.networking.9");
                           } else {
                              var4.setOutfitColor((byte)0);
                              var4.setMakeupColor((byte)0);
                              var4.setHairColor((byte)0);
                              var4.sayTo(player, "bonfie.networking.10");
                           }
                           break;
                        case 9:
                           if (!canEditModConfig(player)) {
                              player.method_7353(class_2561.method_43471("bonfie.msg.verbosity_denied").method_27692(class_124.field_1080), false);
                              return;
                           }

                           ChatVerbosity var13 = ChatVerbosity.byIndex(var7);
                           rD.get().setChatVerbosity(var13);
                           rD.get().save();
                           var4.sayTo(player, class_2561.method_43469("bonfie.msg.verbosity_set", new Object[]{var13.getDisplayName()}));
                           break;
                        case 10:
                           var4.setVoiceEnabled(var7 != 0);
                           var4.sayTo(player, var7 != 0 ? "bonfie.msg.voice_reply_on" : "bonfie.msg.voice_reply_off");
                           break;
                        case 11:
                           boolean var12 = var7 != 0;
                           var4.getFreeWill().setEnabled(var12);
                           var4.sayTo(player, var12 ? "bonfie.msg.free_will_on" : "bonfie.msg.free_will_off");
                           break;
                        case 12:
                           var4.setDeepTalk(var7 != 0);
                           var4.sayTo(player, var7 != 0 ? "bonfie.msg.deep_talk_on" : "bonfie.msg.deep_talk_off");
                           break;
                        case 13:
                           if (var4 instanceof xY var11
                              && (
                                 var11.getVariant() == CompanionVariant.RUBIE
                                    || var11.getVariant() == CompanionVariant.BALLORA
                                    || var11.getStyle().hasOwnEyes()
                              )) {
                              return;
                           }

                           var4.setGlowingHearts(var7 != 0);
                           var4.sayTo(player, var7 != 0 ? "bonfie.networking.60" : "bonfie.networking.61");
                           break;
                        case 14:
                           GirlStyle var10 = GirlStyle.byIndex(var7, var4.girlAssetId());
                           boolean var6x = var4.getStyle() != var10;
                           var4.setStyleIndex(var10.ordinal());
                           if (var6x) {
                              var4.applyStyleDefaults(var10);
                           }

                           var4.sayTo(
                              player,
                              class_2561.method_43469(
                                 var10.renamesGirl() ? "bonfie.networking.62" : "bonfie.networking.62b", new Object[]{var10.getDisplayName()}
                              )
                           );
                           break;
                        case 15:
                           var4.setStyleVariant(var4.nextStyleVariant());
                           var4.sayTo(player, "bonfie.networking.62c");
                        case 16:
                        default:
                           break;
                        case 17:
                           var4.setAlwaysLookingAtOwner(var7 != 0);
                           break;
                        case 18:
                           if (var4.isBaseBonfie()) {
                              var4.cycleSceneLook();
                           }
                           break;
                        case 19:
                        case 20:
                        case 21:
                        case 28:
                           int var5x = var6 == 28 ? 4 : var6 - 19 + 1;
                           if (var5x <= var4.sceneCount() && var4.sceneHasLoop(var5x)) {
                              var4.setSceneLoopSteps(var5x, var7 & 255);
                           }
                           break;
                        case 22:
                           if ("poppi".equals(var4.girlAssetId()) && var7 >= 0 && var7 <= 3) {
                              var4.setFoldedEars(var7);
                              break;
                           }

                           if (!"bonfie".equals(var4.girlAssetId()) || var7 != 0 && var7 != 1) {
                              return;
                           }

                           var4.setEarLowered(var7 == 1);
                           break;
                        case 23:
                           if (var4.isLegendary()) {
                              var4.setLegendaryEffects(var7);
                           }
                           break;
                        case 24:
                           if (var7 != 0 && var7 != 1) {
                              return;
                           }

                           var4.setGlowingEyes(var7 == 1);
                           break;
                        case 25:
                           if (var7 != 0 && var7 != 1) {
                              return;
                           }

                           var4.setFestiveHatHidden(var7 == 0);
                           break;
                        case 26:
                           var4.resetPreludeSeen();
                           var4.sayTo(player, "bonfie.hot_scenes.prelude_reset_done");
                           break;
                        case 27:
                           if (var4.sceneCount() > 0) {
                              var4.setSceneSkipTimed(var7 != 0);
                           }
                     }

                     var4.requestAction("nod_smile");
                     String var18 = d.forSetting(var6);
                     if (var18 != null) {
                        menuTour(player, var4, var18);
                     }

                     sendMenuState(player, var4);
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(
         ADMIN_ACTION,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            byte var6 = buf.readByte();
            byte var7 = buf.readByte();
            server.execute(
               () -> {
                  if (player.method_5687(2)) {
                     GirlEntity var5x = getOwnedBonfie(player, var5);
                     if (var5x != null) {
                        switch (var6) {
                           case 0:
                              var5x.setMood(100.0F);
                              var5x.sayTo(player, "bonfie.networking.14");
                              var5x.requestAction("nod_smile");
                              break;
                           case 1:
                              var5x.setAffection(100.0F);
                              var5x.getRelationship().checkStageUp();
                              var5x.sayTo(player, "bonfie.networking.15");
                              var5x.requestAction("blow_kiss");
                              break;
                           case 2:
                              boolean var23 = !var5x.isMoodDecayFrozen();
                              var5x.setMoodDecayFrozen(var23);
                              var5x.sayTo(player, var23 ? "bonfie.networking.16" : "bonfie.networking.17");
                              break;
                           case 3:
                              Ed.decayMood(var5x, 20.0F);
                              var5x.sayTo(player, "bonfie.networking.18");
                              break;
                           case 4:
                              Ed.decayAffection(var5x, 20.0F);
                              var5x.sayTo(player, "bonfie.networking.19");
                              break;
                           case 5:
                              boolean var22 = !var5x.isImmortal();
                              var5x.setImmortal(var22);
                              var5x.sayTo(player, var22 ? "bonfie.networking.20" : "bonfie.networking.21");
                              break;
                           case 6:
                              for (String var30 : var5x.adminHintLines()) {
                                 player.method_7353(class_2561.method_43471(var30).method_27692(class_124.field_1080), false);
                              }
                              break;
                           case 7:
                              LF.enter(player, var5x, true);
                              break;
                           case 8:
                              var5x.setDurability(var5x.getDurability() - 20);
                              adminScaleReport(player, var5x, "bonfie.admin.durability", var5x.getDurability());
                              break;
                           case 9:
                              var5x.setDurability(var5x.getDurability() + 20);
                              adminScaleReport(player, var5x, "bonfie.admin.durability", var5x.getDurability());
                              break;
                           case 10:
                              var5x.setEnergy(var5x.getEnergy() - 20);
                              adminScaleReport(player, var5x, "bonfie.admin.energy", var5x.getEnergy());
                              break;
                           case 11:
                              var5x.setEnergy(var5x.getEnergy() + 20);
                              adminScaleReport(player, var5x, "bonfie.admin.energy", var5x.getEnergy());
                           case 12:
                           case 13:
                           case 14:
                           case 15:
                           default:
                              break;
                           case 16:
                              var5x.setMood(Math.max(0, Math.min(100, var7)));
                              sendNovelSettings(player, var5x);
                              break;
                           case 17:
                              var5x.setAffection(Math.max(0, Math.min(100, var7)));
                              var5x.getRelationship().getNovel().clampLove(var5x.getAffection());
                              var5x.getRelationship().checkStageUp();
                              sendNovelSettings(player, var5x);
                              break;
                           case 18:
                              var5x.getRelationship().getNovel().setLoveForTesting(var7, var5x.getAffection());
                              sendNovelSettings(player, var5x);
                              break;
                           case 19:
                              var5x.getRelationship().getNovel().queueDirectorPose(NovelPose.byId(var7));
                              sendNovelSettings(player, var5x);
                              break;
                           case 20:
                              if (var5x.getRelationship().getNovel().queueExclusiveScene(var7)) {
                                 sendNovelSettings(player, var5x);
                              }
                              break;
                           case 21:
                              boolean var20 = var7 == 1 ? var5x.startBellyLie(1200) : var5x.startComplexAnimation(1200);
                              if (!var20) {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.complex_unavailable"), false);
                              }
                              break;
                           case 22:
                              if (var5x.isBellyLying()) {
                                 var5x.riseFromBelly();
                              } else {
                                 var5x.stopComplexAnimation();
                              }
                              break;
                           case 23:
                              long var19 = var5x.method_37908().method_8532() / 24000L;
                              aM.get(server).simulateGirlBirthday(player.method_5667(), var5x.girlAssetId(), var19);
                              player.method_7353(class_2561.method_43471("bonfie.admin.birthday.girl_started"), false);
                              break;
                           case 24:
                              aI.announcePlayerBirthday(player, var5x);
                              player.method_7353(class_2561.method_43471("bonfie.admin.birthday.player_started"), false);
                              break;
                           case 25:
                              aM.get(server).unlockPlayer(player.method_5667());
                              sendBirthdayProfile(player, var5x.method_5628());
                              player.method_7353(class_2561.method_43471("bonfie.admin.birthday.profile_unlocked"), false);
                              break;
                           case 26:
                              aM.get(server).resetAllGirlBirthdays();
                              player.method_7353(class_2561.method_43471("bonfie.admin.birthday.girls_reset"), false);
                              break;
                           case 27:
                           case 28:
                              int var18 = var6 == 27 ? 25 : -25;
                              aM var26 = aM.get(server);
                              if (var26.nudgeFestivity(player.method_5667(), var5x.girlAssetId(), var18)) {
                                 aJ var28 = var26.findGirl(player.method_5667(), var5x.girlAssetId());
                                 if (var28 != null) {
                                    var5x.setBirthdayFestivity(var28.getFestivity());
                                 }

                                 player.method_7353(
                                    class_2561.method_43469("bonfie.admin.birthday.festivity_set", new Object[]{var28 == null ? 0 : var28.getFestivity()}),
                                    false
                                 );
                              } else {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.birthday.not_active"), false);
                              }
                              break;
                           case 29:
                              if (aI.finishNow(player, var5x)) {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.birthday.finishing"), false);
                              } else {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.birthday.not_active"), false);
                              }
                              break;
                           case 30:
                              int var17 = var5x.getFestiveHatColor() >= 5 ? 0 : var5x.getFestiveHatColor() + 1;
                              var5x.setFestiveHatColor(var17);
                              player.method_7353(class_2561.method_43469("bonfie.admin.birthday.hat_set", new Object[]{var17}), false);
                              break;
                           case 31:
                              player.method_6092(new class_1293(sS.MECHANICAL_INTERVENTION, 2400, 0, false, false, true));
                              break;
                           case 32:
                              sL.give(player, 2400);
                              break;
                           case 33:
                              player.method_6092(new class_1293(sS.ENCHANTED, 2400, 0, false, false, true));
                              break;
                           case 34:
                              sV.startHackTest(player, var5x);
                              break;
                           case 35:
                              HN.get(server).setWorldFame(player.method_5667(), true);
                              player.method_7353(class_2561.method_43471("bonfie.admin.effects.fame_on"), false);
                              break;
                           case 36:
                              SurvivalEvent var16 = survivalEventAt(var7);
                              if (var16 == null || !HK.simulate(player, var5x, var16)) {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.survival.busy"), false);
                              }
                              break;
                           case 37:
                              SurvivalEvent var15 = survivalEventAt(var7);
                              if (var15 != null) {
                                 long var25 = server.method_30002().method_8532() / 24000L;
                                 HN.get(server).setCurrentDay(player.method_5667(), var5x.girlAssetId(), var25, var15.day());
                                 player.method_7353(class_2561.method_43469("bonfie.admin.survival.day_set", new Object[]{var15.day()}), false);
                              }
                              break;
                           case 38:
                              HN.get(server).resetEvents(player.method_5667(), var5x.girlAssetId());
                              var5x.setEternalCompanion(false);
                              player.method_7353(class_2561.method_43471("bonfie.admin.survival.reset_done"), false);
                              break;
                           case 39:
                              sendSurvivalStats(server, player, var5x);
                              break;
                           case 40:
                              SecretEvent[] var14 = SecretEvent.values();
                              SecretEvent var24 = var7 >= 0 && var7 < var14.length ? var14[var7] : null;
                              if (!HK.simulateSecret(player, var5x, var24)) {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.survival.busy"), false);
                              }
                              break;
                           case 41:
                              long var13 = server.method_30002().method_8532() / 24000L;
                              HN var8 = HN.get(server);
                              int var9 = var8.dayOf(player.method_5667(), var5x.girlAssetId(), var13);
                              SurvivalEvent var10 = SurvivalEvent.after(var9);

                              while (var10 != null && !var10.hasQuest()) {
                                 var10 = SurvivalEvent.after(var10.day());
                              }

                              if (var10 == null) {
                                 player.method_7353(class_2561.method_43471("bonfie.admin.survival.no_quest"), false);
                              } else {
                                 var8.setCurrentDay(player.method_5667(), var5x.girlAssetId(), var13, var10.day() - 10);
                                 player.method_7353(class_2561.method_43469("bonfie.admin.survival.quest_ready", new Object[]{var10.day()}), false);
                              }
                              break;
                           case 42:
                              int var12 = var7 & 255;
                              if (var12 >= g.ALL.length) {
                                 var12 = 0;
                              }

                              g.celebrate(player, g.ALL[var12], true);
                              break;
                           case 43:
                              boolean var11 = !var5x.isEnergyDrainFrozen();
                              var5x.setEnergyDrainFrozen(var11);
                              var5x.sayTo(player, var11 ? "bonfie.admin.no_discharge_on" : "bonfie.admin.no_discharge_off");
                              sendMenuState(player, var5x);
                              break;
                           case 44:
                              sX.startAdminTest(player, sS.RELAXED);
                              break;
                           case 45:
                              sX.startAdminTest(player, sS.SOUL_PEACE);
                              break;
                           case 46:
                              sX.startAdminTest(player, sS.HEARTH_KEEPER);
                              break;
                           case 47:
                              class_1291 var6x = switch (var7) {
                                 case 0 -> sS.MADNESS;
                                 case 1 -> sS.DEVASTATION;
                                 case 2 -> sS.STUPOR;
                                 default -> null;
                              };
                              if (var6x == null) {
                                 return;
                              }

                              int var7x = var7 == 0 ? 1200 : (var7 == 1 ? 2400 : 1000);
                              player.method_6016(var6x);
                              player.method_6092(new class_1293(var6x, var7x, 0));
                              player.method_7353(class_2561.method_43469("bonfie.admin.effects.test_started", new Object[]{var6x.method_5560()}), false);
                        }
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(
         TEST_ANIM,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            String var6 = buf.method_19772();
            server.execute(
               () -> {
                  if (player.method_5687(2)) {
                     GirlEntity var3 = getOwnedBonfie(player, var5);
                     if (var3 != null) {
                        if ("join_greeting".equals(var6)) {
                           var3.requestJoinGreeting();
                        } else if (var6.startsWith("emotion:")) {
                           FaceEmotion var13;
                           try {
                              var13 = FaceEmotion.valueOf(var6.substring("emotion:".length()));
                           } catch (IllegalArgumentException var8) {
                              return;
                           }

                           var3.testFaceEmotion(var13, 120);
                        } else if ("carrot_snack".equals(var6) || "carrot_snack_gold".equals(var6)) {
                           var3.testCarrotSnack(player, "carrot_snack_gold".equals(var6));
                        } else if (!var6.startsWith("arm_") && !var6.startsWith("doll_")) {
                           if (var6.startsWith("sface:")) {
                              String[] var9 = var6.split(":");
                              if (!(var9.length == 3 && var3 instanceof xY var5x) || !var9[1].equals(var5x.girlAssetId()) || !zs.play(var5x, var9[2])) {
                                 class_2960 var6x = var9.length > 1
                                    ? class_2960.method_12829(
                                       StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie:">(var9[1])
                                    )
                                    : null;
                                 Object var7 = var6x != null && class_7923.field_41177.method_10250(var6x)
                                    ? ((class_1299)class_7923.field_41177.method_10223(var6x)).method_5897()
                                    : class_2561.method_43473();
                                 player.method_7353(class_2561.method_43469("bonfie.anim_test_sister_face.only", new Object[]{var7}), true);
                              }
                           } else if ("girl_snack".equals(var6)) {
                              if (var3 instanceof xY var10) {
                                 var10.testSnack(player);
                              }
                           } else {
                              if (yR.personal(var6)
                                 && !var6.startsWith(
                                    StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var3.girlAssetId())
                                 )) {
                                 String var12 = var6.substring(0, var6.indexOf(95));
                                 class_2960 var14 = class_2960.method_12829(
                                    StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie:">(var12)
                                 );
                                 Object var15 = var14 != null && class_7923.field_41177.method_10250(var14)
                                    ? ((class_1299)class_7923.field_41177.method_10223(var14)).method_5897()
                                    : class_2561.method_43473();
                                 player.method_7353(class_2561.method_43469("bonfie.anim_test_sister_face.only", new Object[]{var15}), true);
                                 return;
                              }

                              if (yR.flightPreview(var6) && (var3.hasRider() || var3 instanceof xY var11 && var11.nyxFlight().active())) {
                                 player.method_7353(class_2561.method_43471("bonfie.nyx.flight.preview.unmount"), true);
                                 return;
                              }

                              var3.requestActionForced(var6);
                           }
                        } else if (!(var3 instanceof xY var4 && zJ.play(var4, var6))) {
                           player.method_7353(class_2561.method_43471("bonfie.anim_test_tangle.only"), true);
                        }
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(SET_AI_KEY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(200);
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               P.setKey(player.method_5667(), var6);
               u var4 = u.get();
               if (!var6.isBlank() && !var4.isEnabled()) {
                  var4.enableForPlayerKey();
                  var4.save();
               }

               var3.sayTo(player, var6.isBlank() ? "bonfie.msg.ai_key_cleared" : "bonfie.msg.ai_key_set");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_TALK_NOTES, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               sendTalkNotes(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(FORGET_TALK_NOTE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.readInt();
         String var7 = buf.method_10800(128);
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               if (var6 < 0) {
                  var4.getTalkNotes().clear();
               } else {
                  var4.getTalkNotes().forget(var6, var7);
               }

               sendTalkNotes(player, var4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_AI_SETTINGS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               sendAiSettings(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_AI_SETTING, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         String var7 = buf.method_10800(var6 == 11 ? 1000 : 200);
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               menuTour(player, var4, "ai");
               UUID var5x = player.method_5667();
               switch (var6) {
                  case 0:
                     P.setProvider(var5x, AiProvider.parse(var7));
                     break;
                  case 1:
                     P.setModel(var5x, var7);
                     break;
                  case 2:
                     P.setEndpoint(var5x, var7);
                     break;
                  case 3:
                     P.setUseFreeModels(var5x, "1".equals(var7));
                     break;
                  case 4:
                     P.setAutoFailover(var5x, "1".equals(var7));
                     break;
                  case 5:
                     P.addFallbackKey(var5x, var7);
                     break;
                  case 6:
                     P.clearFallbackKeys(var5x);
                     break;
                  case 7:
                     Z.run(player);
                     return;
                  case 8:
                     try {
                        P.setTemperature(var5x, Double.parseDouble(var7.trim()));
                        break;
                     } catch (NumberFormatException var7x) {
                        return;
                     }
                  case 9:
                     if (!canEditModConfig(player)) {
                        player.method_7353(class_2561.method_43471("bonfie.msg.verbosity_denied").method_27692(class_124.field_1080), false);
                        return;
                     }

                     u.get().setVoiceEngine(var7);
                     u.get().save();
                     break;
                  case 10:
                     P.setVoiceKey(var5x, var7);
                     break;
                  case 11:
                     var4.setCharacterInstruction(var7);
                     break;
                  case 12:
                     if (!canEditModConfig(player)) {
                        player.method_7353(class_2561.method_43471("bonfie.msg.verbosity_denied").method_27692(class_124.field_1080), false);
                        return;
                     }

                     u.get().setEventLines("1".equals(var7));
                     u.get().save();
                     break;
                  case 13:
                     if (!"0".equals(var7) && !"1".equals(var7)) {
                        return;
                     }

                     var4.setDisagreementAllowed("1".equals(var7));
                     break;
                  case 14:
                     if (!"0".equals(var7) && !"1".equals(var7)) {
                        return;
                     }

                     P.setMailLetters(var5x, "1".equals(var7));
                     break;
                  default:
                     return;
               }

               sendAiSettings(player, var4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CLIENT_LANGUAGE, (server, player, handler, buf, sender) -> {
         String var5 = buf.method_10800(16);
         server.execute(() -> L.remember(player.method_5667(), var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(VOICE_LIVE, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         byte[] var6 = buf.method_10803(8192);
         server.execute(() -> relayVoice(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(VOICE_CHUNK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.readInt();
         int var7 = buf.readInt();
         byte[] var8 = buf.method_10803(32000);
         server.execute(() -> {
            byte[] var6x = an.accept(player.method_5667(), var5, var6, var7, var8, server.method_3780());
            if (var6x != null) {
               p.onVoice(player, var5, var6x);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SCREENSHOT_CHUNK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.readInt();
         int var7 = buf.readInt();
         byte[] var8 = buf.method_10803(32000);
         server.execute(() -> am.acceptChunk(player, var5, var6, var7, var8));
      });
      ServerPlayNetworking.registerGlobalReceiver(AI_TASK_ACCEPT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            if (!EE.isActive(player)) {
               GirlEntity var3 = getOwnedBonfie(player, var5);
               if (var3 != null) {
                  AiTask var4 = AiTaskOffer.take(player.method_5667(), var3.method_5667(), server.method_3780());
                  if (var4 == null) {
                     var3.sayTo(player, "bonfie.ai.task_expired");
                  } else if (!declinesOrder(var3)) {
                     var4.applyTo(var3);
                     var3.markInteraction();
                     var3.requestAction("nod_smile");
                     var3.sayTo(player, class_2561.method_43469("bonfie.ai.task_started", new Object[]{var4.displayName()}));
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_MODE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               BonfieMode var5x = BonfieMode.byId(var6);
               if (!Fj.isSimple(server, player.method_5667()) || Fj.allowsInSimple(var5x)) {
                  if (var5x != BonfieMode.RIDE || var4.supportsShoulderRide()) {
                     if (var5x == BonfieMode.FOLLOW || !declinesOrder(var4)) {
                        if (var5x == BonfieMode.TREASURE && !var4.isTreasureReady()) {
                           var4.refuseWithMessage(class_2561.method_43469("bonfie.msg.treasure_cooldown", new Object[]{var4.treasureMinutesLeft()}));
                        } else {
                           var4.setAutonomous(false);
                           var4.setMode(var5x);
                           if (var5x == BonfieMode.GATHER) {
                              var4.setGatherTask(BonfieGatherTask.NONE);
                           }

                           if (var5x == BonfieMode.CARETAKER) {
                              var4.setCareTask(BonfieCareTask.NONE);
                           }

                           if (var5x == BonfieMode.FOLLOW) {
                              var4.markInteraction();
                           }

                           menuTour(player, var4, d.modeFeature(var5x));
                           var4.requestAction("nod_smile");
                           sendMenuState(player, var4);
                        }
                     }
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_FOLLOW_POLICY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               var3.setFollowPolicy(BonfieFollowPolicy.byId(var6));
               menuTour(player, var3, "follow_policy");
               var3.requestAction("nod_smile");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_GATHER_TASK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieGatherTask var4 = BonfieGatherTask.byId(var6);
                  var3.setMode(BonfieMode.GATHER);
                  var3.setGatherTask(var4);
                  var3.clearWorkState();
                  menuTour(player, var3, "gather_task");
                  var3.requestAction("nod_smile");
                  var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_gather", new Object[]{var4.getDisplayName()}));
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_MINE_TASK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieMineTask var4 = BonfieMineTask.byId(var6);
                  var3.setMode(BonfieMode.GATHER);
                  var3.setGatherTask(BonfieGatherTask.MINE);
                  var3.setMineTask(var4);
                  var3.clearWorkState();
                  menuTour(player, var3, "gather_task");
                  var3.requestAction("nod_smile");
                  switch (var4) {
                     case NONE:
                        var3.sayTo(player, "bonfie.networking.22");
                        break;
                     case TUNNEL:
                        var3.awaitTunnelDesignation();
                        break;
                     case ORES:
                        var3.sayTo(player, "bonfie.networking.23");
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_CHOP_TASK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieChopTask var4 = BonfieChopTask.byId(var6);
                  var3.setMode(BonfieMode.GATHER);
                  var3.setGatherTask(BonfieGatherTask.CHOP);
                  var3.setChopTask(var4);
                  var3.clearWorkState();
                  menuTour(player, var3, "gather_task");
                  var3.requestAction("nod_smile");
                  var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_chop", new Object[]{var4.getDisplayName()}));
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_DIG_TASK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieDigTask var4 = BonfieDigTask.byId(var6);
                  var3.setMode(BonfieMode.GATHER);
                  var3.setGatherTask(BonfieGatherTask.DIG);
                  var3.setDigTask(var4);
                  var3.clearWorkState();
                  menuTour(player, var3, "gather_task");
                  var3.requestAction("nod_smile");
                  if (var4 == BonfieDigTask.NONE) {
                     var3.sayTo(player, "bonfie.networking.24");
                  } else {
                     var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_dig", new Object[]{var4.getDisplayName()}));
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GATHER_CFG_REQ, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               sendGatherCfg(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GATHER_CFG, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         byte var8 = buf.readByte();
         server.execute(() -> {
            GirlEntity var5x = getOwnedBonfie(player, var5);
            if (var5x != null) {
               BonfieGatherTask var6x = BonfieGatherTask.byId(var6);
               Av var7x = var5x.getGatherSettings();
               switch (var7) {
                  case 12:
                     var5x.setChopTask(BonfieChopTask.byId((byte)var8));
                     break;
                  case 13:
                     var5x.setMineTask(BonfieMineTask.byId((byte)var8));
                     break;
                  case 14:
                     var5x.setDigTask(BonfieDigTask.byId((byte)var8));
                     break;
                  default:
                     var7x.apply(var6x, var7, var8);
               }

               sendGatherCfg(player, var5x);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GATHER_BLOCK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(128);
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               class_2248 var4 = gatherableBlock(var6);
               if (var4 != null) {
                  var3.getGatherSettings().setCustomBlock(class_7923.field_41175.method_10221(var4).toString());
                  sendGatherCfg(player, var3);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         GATHER_START,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            byte var6 = buf.readByte();
            server.execute(
               () -> {
                  GirlEntity var3 = getOwnedBonfie(player, var5);
                  if (var3 != null) {
                     if (!declinesOrder(var3)) {
                        BonfieGatherTask var4 = BonfieGatherTask.byId(var6);
                        var3.setMode(BonfieMode.GATHER);
                        if (var4 == BonfieGatherTask.MINE && var3.getMineTask() == BonfieMineTask.NONE) {
                           var3.setMineTask(BonfieMineTask.ORES);
                        }

                        if (var4 == BonfieGatherTask.DIG && var3.getDigTask() == BonfieDigTask.NONE) {
                           var3.setDigTask(BonfieDigTask.DIRT);
                        }

                        var3.getGatherSettings().beginTask(var3.method_24515());
                        var3.setGatherTask(var4);
                        var3.clearWorkState();
                        menuTour(player, var3, "gather_task");
                        var3.requestAction("nod_smile");
                        if (var4 == BonfieGatherTask.MINE && var3.getMineTask() == BonfieMineTask.TUNNEL) {
                           var3.awaitTunnelDesignation();
                        } else if (var4 == BonfieGatherTask.MINE_BLOCK && var3.getGatherSettings().customBlock() != null) {
                           var3.sayTo(
                              player, class_2561.method_43469("bonfie.gather.block_start", new Object[]{var3.getGatherSettings().customBlock().method_9518()})
                           );
                        } else {
                           var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_gather", new Object[]{var4.getDisplayName()}));
                        }

                        sendGatherCfg(player, var3);
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(SET_CARE_TASK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieCareTask var4 = BonfieCareTask.byId(var6);
                  var3.setOnDailyRoutine(false);
                  var3.setMode(BonfieMode.CARETAKER);
                  var3.setCareTask(var4);
                  var3.getCareSettings().beginTask(var4);
                  var3.clearWorkState();
                  menuTour(player, var3, "care_task");
                  var3.requestAction("nod_smile");
                  var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_care", new Object[]{var4.getDisplayName()}));
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_CHORE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (var6 == 15) {
                  var3.setChoresOnOwn(!var3.choresOnOwn());
                  var3.sayTo(player, var3.choresOnOwn() ? "bonfie.chore.own_on" : "bonfie.chore.own_off");
               } else if (var6 >= 1 && var6 <= 5) {
                  if (!declinesOrder(var3)) {
                     String var4 = vV.refusal(var3, var6);
                     if (var4 != null) {
                        var3.sayTo(player, var4);
                     } else {
                        if (var3.getMode() != BonfieMode.REST) {
                           var3.setMode(BonfieMode.REST);
                        }

                        if (!GirlEntity.isMopKneelWork(var3.getWorkAnim())) {
                           var3.clearWorkState();
                        }

                        var3.setRequestedChore(var6);
                        var3.requestAction("nod_smile");
                        var3.sayTo(player, class_2561.method_43469("bonfie.msg.task_chore", new Object[]{class_2561.method_43471(vV.choreKey(var6))}));
                     }
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_WANDER_RANGE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!declinesOrder(var3)) {
                  BonfieWanderRange var4 = BonfieWanderRange.byId(var6);
                  var3.setMode(BonfieMode.WANDER);
                  var3.setWanderRange(var4);
                  menuTour(player, var3, "wander_range");
                  var3.requestAction("nod_smile");
                  var3.sayTo(player, class_2561.method_43469("bonfie.msg.wander_range", new Object[]{var4.getDisplayName()}));
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CANCEL_TASKS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.cancelAllTasks();
               menuTour(player, var2, "cancel");
               var2.sayTo(player, "bonfie.networking.25");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_WORK_SITE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               AD var5x = var6 == 1 ? var4.getSawmillSite() : var4.getMineSite();
               var5x.set(player.method_24515(), player.method_37908().method_27983());
               var5x.setRadiusIndex(var7);
               menuTour(player, var4, var6 == 1 ? "sawmill" : "mine");
               var4.sayTo(player, class_2561.method_43469(var6 == 1 ? "bonfie.msg.sawmill_set" : "bonfie.msg.mine_set", new Object[]{var5x.getRadius()}));
               var4.requestAction("nod_smile");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_HOME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               if (In.isVirtual(var2.method_37908())) {
                  var2.sayTo(player, "bonfie.virtual.no_home");
                  return;
               }

               var2.setHomePos(player.method_24515());
               menuTour(player, var2, "home");
               var2.sayTo(player, "bonfie.networking.26");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SET_CHARGE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         boolean var6 = buf.readBoolean();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "charge");
               if (var6 && var3.refuseCharge(player)) {
                  sendMenuState(player, var3);
               } else {
                  if (var6) {
                     var3.setChargePos(player.method_24515());
                     var3.sayTo(player, "bonfie.networking.charge_set");
                     var3.requestAction("nod_smile");
                  } else {
                     var3.clearChargePos();
                     var3.sayTo(player, "bonfie.networking.charge_cleared");
                  }

                  sendMenuState(player, var3);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(PHYSICAL_CONTACT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_19772();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "contact");
               runPhysicalContact(var3, player, var6);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         REQUEST_ACTION,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            String var6 = buf.method_10800(32);
            server.execute(
               () -> {
                  GirlEntity var3 = getOwnedBonfie(player, var5);
                  if (var3 != null) {
                     if ((var6.startsWith("sammy_") || var6.startsWith("poppi_")) && var3 instanceof xY var15) {
                        if (var6.endsWith("_state") || var6.endsWith("_cancel") || var6.startsWith("poppi_remote") || !declinesOrder(var3)) {
                           xU.request(var15, player, var6);
                        }
                     } else if ("lie_belly".equals(var6) && var3.isBellyLying()) {
                        var3.riseFromBelly();
                        sendMenuState(player, var3);
                     } else if (!declinesOrder(var3)) {
                        if ("lie_belly".equals(var6)) {
                           if (!var3.startBellyLie(1200)) {
                              var3.refuseWithMessage("bonfie.lap_rest.busy");
                           } else {
                              menuTour(player, var3, "request");
                              var3.markInteraction();
                              sendMenuState(player, var3);
                           }
                        } else if (var6 != null && var6.startsWith("celestia_")) {
                           if (var3 instanceof xY var14 && var14.getVariant() == CompanionVariant.CELESTIA) {
                              menuTour(player, var3, "request");
                              xN.request(var14, player, var6);
                           }
                        } else if (yQ.isAction(var6)) {
                           if (var3 instanceof xY var13 && var13.getVariant().isMobGirl()) {
                              menuTour(player, var3, "request");
                              yQ.request(var13, player, var6);
                           }
                        } else if (var6 != null
                           && var3 instanceof xY var4
                           && var4.getVariant().hasSisterKit()
                           && var6.startsWith(
                              StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var4.getVariant().getId())
                           )) {
                           menuTour(player, var3, "request");
                           zr.request(var4, player, var6);
                        } else if (var6 != null && var6.startsWith("tangle_")) {
                           if (var3 instanceof xY var12 && var12.getVariant() == CompanionVariant.TANGLE) {
                              menuTour(player, var3, "request");
                              zH.request(var12, player, var6);
                           }
                        } else if (xI.isAction(var6)) {
                           if (var3 instanceof xY var11) {
                              menuTour(player, var3, "request");
                              xI.request(var11, player, var6);
                           }
                        } else if (var6 != null && var6.startsWith("nile_")) {
                           if (var3 instanceof xY var10 && var10.getVariant() == CompanionVariant.NILE) {
                              menuTour(player, var3, "request");
                              yW.request(var10, player, var6);
                           }
                        } else if (!var3.canTakeFloorGesture()) {
                           var3.refuseWithMessage("bonfie.lap_rest.busy");
                        } else {
                           menuTour(player, var3, "request");
                           if ("pose".equals(var6) && var3.isBaseBonfie()) {
                              var3.requestPose();
                           }

                           if ("fexa_lie".equals(var6) && var3.isFexa()) {
                              var3.requestFexaLie();
                           }

                           if ("show_tongue".equals(var6)) {
                              var3.requestShowTongue();
                           }

                           if ("kiss".equals(var6)) {
                              runPhysicalContact(var3, player, "kiss");
                           }

                           if (var6 != null && var6.startsWith("scene")) {
                              String var9 = var6.substring("scene".length());
                              boolean var5x = var9.endsWith("+intro");
                              if (var5x) {
                                 var9 = var9.substring(0, var9.length() - "+intro".length());
                              }

                              int var6x;
                              try {
                                 var6x = Integer.parseInt(var9);
                              } catch (NumberFormatException var8) {
                                 var6x = 0;
                              }

                              if (var6x <= 0 || !var3.sceneUnlocked(var6x) || !GK.offer(var3, player, var6x, var5x)) {
                                 askScene(var3, player, var6x);
                              }
                           }
                        }
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(
         CONTACT_REPEAT,
         (server, player, handler, buf, sender) -> server.execute(
            () -> {
               for (GirlEntity var2 : player.method_37908()
                  .method_8390(GirlEntity.class, player.method_5829().method_1014(8.0), g -> g.isContactRepeatOpen() && !GN.blocksRepeat(g))) {
                  if (repeatContactGesture(var2, player)) {
                     return;
                  }
               }
            }
         )
      );
      ServerPlayNetworking.registerGlobalReceiver(SLEEP_TOGETHER, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "sleep");
               if (Ed.refusesSleep(var2)) {
                  var2.refuseWithMessage(var2.sleepRefuseLine());
               } else {
                  if (player.method_37908() instanceof class_3218 var3) {
                     var2.markInteraction();
                     Hh.requestSleep(var3, player, var2);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(STOP_SLEEPING, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.setLyingInBed(false);
               var2.method_5942().method_6340();
               var2.requestAction("nod_smile");
               var2.sayTo(player, "bonfie.networking.27");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIALOGUE_REQUEST, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_19772();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "dialogue");
               var3.markInteraction();
               var3.getAttention().onTalk(player, Dg.isAboutHer(var6));
               Fo.recordFor(var3, player, var6 != null && var6.endsWith("flirt") ? PlayerAction.COMPLIMENT : PlayerAction.TALK);
               sc var4 = rZ.getRandomStartNode(var6, var3);
               int var5x = zV.forDialogueCategory(var6);
               if (var4 != null && var5x > 0) {
                  var3.triggerPupilLine(var5x, 90);
               }

               if (var4 != null) {
                  var3.playTalkSound();
               }

               sendDialogueLine(player, var5, var4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DIALOGUE_CHOICE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_19772();
         int var7 = buf.readInt();
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               var4.markInteraction();
               if ("wish_offer".equals(var6)) {
                  var4.getWishes().respond(player, var7 == 0);
                  sendDialogueLine(player, var5, null);
               } else if (var6 != null && var6.startsWith("question:")) {
                  String var6x = var6.substring("question:".length());
                  var4.getFacts().remember(Dp.byId(var6x), var7);
                  var4.getRelationship().addStory(3.0F);
                  Ed.onPositiveInteraction(var4, 5.0F);
                  var4.setMoodReason(MoodReason.TOGETHER);
                  var4.requestAction("nod_smile");
                  sendDialogueLine(player, var5, null);
               } else {
                  sc var5x = rZ.applyOptionAndGetNext(var4, var6, var7);
                  if (var5x != null) {
                     var4.playTalkSound();
                  }

                  sendDialogueLine(player, var5, var5x);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_SIT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "sit");
               boolean var3 = !var2.method_24345();
               var2.method_24346(var3);
               var2.method_6179(var3);
               var2.method_5942().method_6340();
               if (var3) {
                  var2.sayTo(player, "bonfie.networking.28");
               } else {
                  var2.sayTo(player, "bonfie.networking.29");
               }

               sendMenuState(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SIT_AND_WAIT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.cancelAllTasks();
               var2.method_24346(true);
               var2.method_6179(true);
               var2.method_5942().method_6340();
               menuTour(player, var2, "sit");
               var2.sayTo(player, "bonfie.networking.28");
               sendMenuState(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(SIT_CHOICE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "sit");
               var3.method_5942().method_6340();
               if (var6 == 100) {
                  var3.method_24346(false);
                  var3.method_6179(false);
                  var3.requestSitOnBlock();
                  var3.sayTo(player, "bonfie.sit_block.going");
               } else {
                  var3.requestSitPose(var6);
                  var3.method_24346(true);
                  var3.method_6179(true);
                  var3.sayTo(player, "bonfie.networking.28");
               }

               sendMenuState(player, var3);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GO_HOME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               if (var2.getHomePos().isEmpty()) {
                  var2.refuseWithMessage("bonfie.networking.30");
               } else if (!var2.sendHomeAndWait()) {
                  var2.refuseWithMessage("bonfie.networking.31");
               } else {
                  menuTour(player, var2, "go_home");
                  var2.sayTo(player, "bonfie.networking.32");
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TELL_TIME, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.markInteraction();
               var2.playTalkSound();
               var2.requestAction("think_pose");
               tellTime(var2, player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(HELP_ACTION, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "help");
               BB.perform(var3, player, var6);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CONVERT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "convert");
               BB.convert(var3, player, var6);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         PLAY_SONG,
         (server, player, handler, buf, sender) -> {
            int var5 = buf.readInt();
            String var6 = buf.method_19772();
            server.execute(
               () -> {
                  GirlEntity var3 = getOwnedBonfie(player, var5);
                  if (var3 != null) {
                     BonfieSong var4 = BonfieSong.byId(var6);
                     if (var4 != null && var3.ownsSong(var4)) {
                        menuTour(player, var3, "music");
                        var3.markInteraction();
                        boolean var5x = var3.getCurrentSong() == var4;
                        var3.stopDancing();
                        if (var5x) {
                           if (player.method_37908() instanceof class_3218 var9) {
                              for (class_3222 var13 : PlayerLookup.around(var9, var3.method_19538(), 80.0)) {
                                 ServerPlayNetworking.send(var13, STOP_SONG, PacketByteBufs.create());
                              }
                           }

                           var3.sayTo(player, "bonfie.msg.song_stopped");
                        } else {
                           var3.sayTo(player, var4.getIntroLine());
                           if (player.method_37908() instanceof class_3218 var6x) {
                              for (class_3222 var8 : PlayerLookup.around(var6x, var3.method_19538(), 80.0)) {
                                 ServerPlayNetworking.send(var8, STOP_SONG, PacketByteBufs.create());
                              }

                              var6x.method_43128(
                                 null, var3.method_23317(), var3.method_23318(), var3.method_23321(), var4.getSound(), class_3419.field_15247, 1.0F, 1.0F
                              );
                           }

                           var3.startDancing(var4.getLengthTicks());
                           var3.setCurrentSong(var4);
                           e.noteSongHeard(player, var4, var3);
                        }
                     }
                  }
               }
            );
         }
      );
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_LOOT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.isLootPickup();
               var2.setLootPickup(var3);
               menuTour(player, var2, "loot");
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.networking.33" : "bonfie.networking.34");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_RANGED, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.hasRangedWeapon();
               var2.setRangedWeapon(var3);
               menuTour(player, var2, "ranged");
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? class_2561.method_43469("bonfie.msg.ranged_on", new Object[]{8}) : class_2561.method_43471("bonfie.networking.35"));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_FROST_WALK, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.hasFrostWalk();
               var2.setFrostWalk(var3);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.msg.frost_walk_on" : "bonfie.msg.frost_walk_off");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_ESCORT_FALL, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.hasEscortSlowFall();
               var2.setEscortSlowFall(var3);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.goldie.escort_fall_on" : "bonfie.goldie.escort_fall_off");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TECH_REPAIR, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               var3.getTechIntervention().repair(player, TechFault.byId(var6));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_AA, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.isAaMode();
               var2.setAaMode(var3);
               var2.requestAction("nod_smile");
               if (var3) {
                  String[] var4 = var2.aaLinePool();
                  var2.sayTo(player, var4[var2.method_6051().method_43048(var4.length)]);
               } else {
                  var2.sayTo(player, "bonfie.msg.aa_off");
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_MISSILE_VIEW, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.isAaMissileView();
               var2.setAaMissileView(var3);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.msg.missile_view_on" : "bonfie.msg.missile_view_off");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(MISSILE_VIEW_OFF, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && var2.isAaMissileView()) {
               var2.setAaMissileView(false);
               var2.sayTo(player, "bonfie.msg.missile_view_off");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(LAUNCH_CONTROLLED_MISSILE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!server.method_3724() || server.method_3860()) {
                  player.method_7353(class_2561.method_43471("bonfie.msg.missile_control_multiplayer"), false);
               } else if (isInControlledMissileRange(player, var3)) {
                  if (!var3.method_24345() && !var3.isLyingInBed() && !var3.isHeldStill()) {
                     int var4 = var3.controlledMissileCooldownLeft();
                     if (var4 > 0) {
                        int var7 = (var4 + 19) / 20;
                        String var8 = "bonfie.msg.missile_control_cooldown";
                        var3.sayTo(player, class_2561.method_43469(var8, new Object[]{var7}));
                     } else {
                        int var5x = var3.fireControlledMissile(player);
                        if (var5x >= 0) {
                           var3.sayTo(player, "bonfie.msg.missile_control_launch");
                           class_2540 var6 = PacketByteBufs.create();
                           var6.method_10804(var5x);
                           ServerPlayNetworking.send(player, MISSILE_CONTROL, var6);
                        }
                     }
                  } else {
                     var3.sayTo(player, "bonfie.msg.missile_control_busy");
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GUITAR_START, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         int var7 = buf.isReadable() ? buf.method_10816() : 0;
         server.execute(() -> {
            GirlEntity var4 = getOwnedBonfie(player, var5);
            if (var4 != null) {
               if (!GuitarSong.supportsArtist(var4.girlAssetId())) {
                  var4.sayTo(player, "bonfie.msg.guitar_only_bonfie");
               } else if (!var4.method_24345() && !var4.isLyingInBed() && !var4.method_6113()) {
                  GameDifficulty[] var5x = GameDifficulty.values();
                  menuTour(player, var4, "guitar");
                  Bn.start(player, var4, var5x[Math.floorMod(var6, var5x.length)], GuitarSong.byOrdinal(var7));
               } else {
                  var4.sayTo(player, "bonfie.msg.guitar_busy");
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GUITAR_HIT, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         boolean var6 = buf.isReadable() && buf.readBoolean();
         int var7 = buf.isReadable() ? buf.method_10816() : -1;
         server.execute(() -> {
            Bm var4 = Bn.of(player);
            if (var4 != null && !var4.isOver()) {
               if (player.method_37908() instanceof class_3218 var5x) {
                  if (var5 < 0) {
                     var4.registerWrongPress(var5x, ~var5, var7);
                  } else if (var6) {
                     var4.releaseHold(var5x, var5, var7);
                  } else {
                     var4.registerHit(var5x, var5, var7);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(GUITAR_QUIT, (server, player, handler, buf, sender) -> server.execute(() -> Bn.stop(player)));
      ServerPlayNetworking.registerGlobalReceiver(DANCE_START, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         boolean var8 = buf.isReadable() && buf.readBoolean();
         server.execute(() -> {
            GirlEntity var5x = getOwnedBonfie(player, var5);
            if (var5x != null) {
               if (!var5x.method_24345() && !var5x.isLyingInBed() && !var5x.method_6113()) {
                  GameDifficulty[] var6x = GameDifficulty.values();
                  rV.start(player, var5x, var6x[Math.floorMod(var6, var6x.length)], rW.byOrdinal(var7), var8);
               } else {
                  var5x.sayTo(player, "bonfie.msg.ddr_busy");
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DANCE_HIT, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         boolean var6 = buf.readBoolean();
         int var7 = buf.method_10816();
         server.execute(() -> {
            rU var4 = rV.of(player);
            if (var4 != null && !var4.isOver()) {
               if (player.method_37908() instanceof class_3218 var5x) {
                  if (var6) {
                     var4.releaseHold(var5x, var5, var7);
                  } else {
                     var4.registerHit(var5x, var5, var7);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DANCE_QUIT, (server, player, handler, buf, sender) -> server.execute(() -> rV.stop(player)));
      ServerPlayNetworking.registerGlobalReceiver(CONCERT_START, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               rC.start(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CONCERT_QUIT, (server, player, handler, buf, sender) -> server.execute(() -> rC.stop(player)));
      ServerPlayNetworking.registerGlobalReceiver(SCENE_QUIT, (server, player, handler, buf, sender) -> server.execute(() -> {
         for (class_1297 var2 : player.method_51469().method_8335(player, player.method_5829().method_1014(48.0))) {
            if (var2 instanceof GirlEntity var3 && var3.isSceneOwner(player)) {
               var3.endScene1();
            }
         }
      }));
      ServerPlayNetworking.registerGlobalReceiver(PRELUDE_STEP, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         server.execute(() -> GK.step(player, var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(SCENE_SKIP, (server, player, handler, buf, sender) -> server.execute(() -> {
         for (class_1297 var2 : player.method_51469().method_8335(player, player.method_5829().method_1014(48.0))) {
            if (var2 instanceof GirlEntity var3 && var3.isSceneOwner(player)) {
               if (var3.isSceneSkipTimed()) {
                  var3.skipScene(200);
               } else {
                  var3.nextSceneStage();
               }
            }
         }
      }));
      ServerPlayNetworking.registerGlobalReceiver(MISSILE_STEER, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         float var6 = buf.readFloat();
         float var7 = buf.readFloat();
         server.execute(() -> {
            if (player.method_51469().method_8469(var5) instanceof Ac var5x && var5x.isControlledBy(player.method_5667())) {
               var5x.steer(var6, var7);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_SNIPER, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && var2.hasSniperModule()) {
               boolean var3 = !var2.isSniperMode();
               var2.setSniperMode(var3);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.msg.sniper_on" : "bonfie.msg.sniper_off");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_AUTONOMY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (var3.isAutonomous() || !Fj.isSimple(server, player.method_5667())) {
                  if (var3.isAutonomous()) {
                     var3.setAutonomous(false);
                     var3.setMode(BonfieMode.FOLLOW);
                     menuTour(player, var3, "autonomy");
                     var3.sayTo(player, "bonfie.msg.autonomy_off");
                     var3.requestAction("nod_smile");
                     sendMenuState(player, var3);
                  } else if (!declinesOrder(var3)) {
                     var3.setAutonomous(true);
                     menuTour(player, var3, "autonomy");
                     var3.sayTo(player, "bonfie.msg.autonomy_on");
                     uz.decideAndAnnounce(var3);
                     sendMenuState(player, var3);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_ROUTINE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               if (var2.isOnDailyRoutine()) {
                  var2.setOnDailyRoutine(false);
                  menuTour(player, var2, "routine");
                  var2.sayTo(player, "bonfie.msg.routine_off");
                  var2.requestAction("nod_smile");
               } else if (!declinesOrder(var2)) {
                  var2.setOnDailyRoutine(true);
                  menuTour(player, var2, "routine");
                  var2.setMode(BonfieMode.CARETAKER);
                  var2.sayTo(player, "bonfie.msg.routine_on");
                  vb.apply(var2, true);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(START_RIDE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               if (!Fj.isSimple(server, player.method_5667())) {
                  if (var3.supportsShoulderRide()) {
                     if (player.method_5858(var3) > 36.0) {
                        var3.refuseWithMessage("bonfie.msg.ride_too_far");
                     } else if (!var3.method_24345() && !var3.isLyingInBed() && !var3.isHeldStill()) {
                        var3.method_24346(false);
                        var3.cancelAllTasks();
                        if (player.method_5804(var3)) {
                           var3.setMode(BonfieMode.RIDE);
                           menuTour(player, var3, "mode_ride");
                           var3.sayTo(player, var3.rideMountKey());
                        }
                     } else {
                        var3.refuseWithMessage("bonfie.msg.ride_busy");
                     }
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_HAND_HOLD, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               tL.toggle(var2, player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(HAND_PAIR_YAW, (server, player, handler, buf, sender) -> {
         float var5 = buf.readFloat();
         server.execute(() -> tL.steer(player, var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(HAND_INTRO_SKIP, (server, player, handler, buf, sender) -> server.execute(() -> tL.skipIntro(player)));
      ServerPlayNetworking.registerGlobalReceiver(START_LAP_REST, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               tP.start(var2, player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(START_SIT_TOGETHER, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readableBytes() > 0 ? buf.readByte() : 0;
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               tP.startSit(var3, player, var6);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(START_THIGHS, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         short var6 = buf.readableBytes() > 0 ? buf.readUnsignedByte() : 5;
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               var3.setThighSettings((byte)Math.min(2, var6 >> 2 & 3), (byte)Math.min(2, var6 & 3));
               tP.start(var3, player, (byte)4);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(START_SQUISH, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               tP.start(var2, player, (byte)5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(LAP_EXIT, (server, player, handler, buf, sender) -> server.execute(() -> tP.requestExit(player)));
      ServerPlayNetworking.registerGlobalReceiver(LAP_STROKE, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         server.execute(() -> tP.requestStroke(player, var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(LAP_SQUISH_HOLD, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         boolean var6 = buf.readBoolean();
         server.execute(() -> tP.requestSquish(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(PATTY_START, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               GameDifficulty[] var4 = GameDifficulty.values();
               Fb.start(var3, player, var4[Math.floorMod((int)var6, var4.length)]);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(PATTY_JUDGE, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         byte var6 = buf.readByte();
         server.execute(() -> Fb.judge(player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(PATTY_QUIT, (server, player, handler, buf, sender) -> server.execute(() -> Fb.requestQuit(player)));
      ServerPlayNetworking.registerGlobalReceiver(HAND_RPS_START, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               GameDifficulty[] var4 = GameDifficulty.values();
               Fb.start(var3, player, var4[Math.floorMod((int)var6, var4.length)], (byte)1);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(HAND_RPS_JUDGE, (server, player, handler, buf, sender) -> {
         int var5 = buf.method_10816();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         server.execute(() -> Bv.judge(player, var5, var6, var7));
      });
      ServerPlayNetworking.registerGlobalReceiver(START_CARRY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               startCarry(var2, player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_RIDE_RUN, (server, player, handler, buf, sender) -> server.execute(() -> {
         if (player.method_5854() instanceof GirlEntity var1) {
            if (var1.method_35057() == player) {
               if (var1.isCarryingInArms()) {
                  player.method_7353(class_2561.method_43471("bonfie.msg.carry_no_run"), true);
               } else {
                  boolean var3 = !var1.isRideRunning();
                  var1.setRideRunning(var3);
                  player.method_7353(class_2561.method_43471(var3 ? "bonfie.msg.ride_run_on" : "bonfie.msg.ride_run_off"), true);
               }
            }
         }
      }));
      ServerPlayNetworking.registerGlobalReceiver(CUSTOM_MUSIC_LIBRARY, (server, player, handler, buf, sender) -> {
         List var5 = Ei.read(buf);
         server.execute(() -> Eh.set(player.method_5667(), var5));
      });
      ServerPlayNetworking.registerGlobalReceiver(MUSIC_ACTION, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            GirlEntity var3 = getOwnedBonfie(player, var5);
            if (var3 != null) {
               menuTour(player, var3, "music");
               switch (var6) {
                  case 0:
                     var3.getMusic().next(player, Fz.PERSONAL);
                     break;
                  case 1:
                     var3.getMusic().previous(player, Fz.PERSONAL);
                     break;
                  case 2:
                     if (var3.getMusic().hasMusic()) {
                        var3.getMusic().stop();
                        player.method_7353(class_2561.method_43471("bonfie.msg.ride_music_off").method_27692(class_124.field_1080), true);
                     }
               }

               sendMenuState(player, var3);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RIDE_ACTION, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         server.execute(() -> {
            if (player.method_5854() instanceof GirlEntity var2) {
               if (var2.method_35057() == player) {
                  switch (var5) {
                     case 0:
                        var2.fireRiderBullet(player);
                        break;
                     case 1:
                        var2.nextRideTrack(player);
                        break;
                     case 2:
                        if (var2.hasRideMusic()) {
                           var2.stopRideMusic();
                           player.method_7353(class_2561.method_43471("bonfie.msg.ride_music_off").method_27692(class_124.field_1080), true);
                        }
                        break;
                     case 3:
                        if (!var2.tellRideStory(player)) {
                           player.method_7353(class_2561.method_43471("bonfie.msg.ride_story_wait").method_27692(class_124.field_1080), true);
                        }
                        break;
                     case 4:
                        if (!var2.hasRideMusic()) {
                           var2.nextRideTrack(player);
                        }
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RIDE_MISSILE, (server, player, handler, buf, sender) -> server.execute(() -> {
         if (player.method_5854() instanceof GirlEntity var1) {
            if (var1.method_35057() == player) {
               var1.fireRiderMissile(player);
            }
         }
      }));
      ServerPlayNetworking.registerGlobalReceiver(PLACE_MARKER, (server, player, handler, buf, sender) -> {
         byte var5 = buf.readByte();
         class_2338 var6 = var5 == 0 ? buf.method_10811() : null;
         int var7 = var5 == 1 ? buf.readInt() : -1;
         server.execute(() -> {
            if (!(player.method_5854() instanceof GirlEntity)) {
               GirlEntity var4 = nearestFollowGirl(player);
               if (var4 == null) {
                  player.method_7353(class_2561.method_43471("bonfie.networking.36"), true);
               } else {
                  if (var5 == 1) {
                     if (player.method_37908().method_8469(var7) instanceof class_1309 var6x && !(var6x instanceof GirlEntity) && var6x != player) {
                        var4.setMobMarker(var6x);
                        var4.sayTo(player, var4.markerAttackLine());
                        var4.requestAction("nod_smile");
                     }
                  } else if (var6 != null) {
                     if (player.method_24515().method_10262(var6) > 42025.0) {
                        return;
                     }

                     var4.setBlockMarker(var6);
                     var4.sayTo(player, var4.markerGoLine());
                     var4.requestAction("nod_smile");
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(DISMANTLE, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               var2.dismantle(player);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_CLOSE_FOLLOW, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               boolean var3 = !var2.isCloseFollow();
               var2.setCloseFollow(var3);
               var2.setMode(BonfieMode.FOLLOW);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.networking.37" : "bonfie.networking.38");
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(REMOTE_ACTION, (server, player, handler, buf, sender) -> {
         UUID var5 = buf.method_10790();
         byte var6 = buf.readByte();
         server.execute(() -> {
            tD var4 = null;

            for (tD var6x : tE.forOwner(server, player.method_5667())) {
               if (var6x.uuid().equals(var5)) {
                  var4 = var6x;
                  break;
               }
            }

            GirlEntity var7 = tE.findLoaded(server, var5);
            if (var4 == null) {
               if (var7 == null || !player.equals(var7.method_35057())) {
                  return;
               }
            } else if (var7 == null) {
               if (var6 == 0) {
                  if (!Ey.begin(player, var4)) {
                     player.method_7353(class_2561.method_43471("bonfie.remote.lost"), false);
                  }
               } else {
                  player.method_7353(class_2561.method_43471("bonfie.remote.far"), false);
               }

               return;
            }

            switch (var6) {
               case 0:
                  Ey.arrive(player, var7);
                  break;
               case 1:
                  var7.setFrozen(false);
                  var7.method_24346(false);
                  var7.method_6179(false);
                  var7.setMode(BonfieMode.FOLLOW);
                  var7.sayTo(player, "bonfie.networking.40");
                  var7.requestActionForced("nod_smile");
                  break;
               case 2:
                  var7.method_5942().method_6340();
                  var7.setFrozen(true);
                  var7.sayTo(player, "bonfie.networking.41");
                  break;
               case 3:
                  if (!var7.hasSniperModule()) {
                     var7.sayTo(player, "bonfie.ui.row_sniper_missing");
                     return;
                  }

                  boolean var10 = !var7.isSniperMode();
                  var7.setSniperMode(var10);
                  var7.requestAction("nod_smile");
                  var7.sayTo(player, var10 ? "bonfie.msg.sniper_on" : "bonfie.msg.sniper_off");
                  break;
               case 4:
                  boolean var9 = !var7.hasRangedWeapon();
                  var7.setRangedWeapon(var9);
                  var7.requestAction("nod_smile");
                  var7.sayTo(player, var9 ? class_2561.method_43469("bonfie.msg.ranged_on", new Object[]{8}) : class_2561.method_43471("bonfie.networking.35"));
                  break;
               case 5:
                  boolean var8 = !var7.isLootPickup();
                  var7.setLootPickup(var8);
                  var7.requestAction("nod_smile");
                  var7.sayTo(player, var8 ? "bonfie.networking.33" : "bonfie.networking.34");
                  break;
               case 6:
                  setRemoteFollowPolicy(var7, BonfieFollowPolicy.PASSIVE);
                  break;
               case 7:
                  setRemoteFollowPolicy(var7, BonfieFollowPolicy.HOSTILE_ONLY);
                  break;
               case 8:
                  setRemoteFollowPolicy(var7, BonfieFollowPolicy.ALL);
                  break;
               case 9:
                  launchControlledMissile(server, player, var7);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(TOGGLE_INVULN, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "invuln");
               boolean var3 = !var2.isInvulnerableToPlayers();
               var2.setInvulnerableToPlayers(var3);
               var2.requestAction("nod_smile");
               var2.sayTo(player, var3 ? "bonfie.networking.42" : "bonfie.networking.43");
               sendMenuState(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(OPEN_INVENTORY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null) {
               menuTour(player, var2, "inventory");
               player.method_17355(new Eq(var2));
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(OPEN_MODULES, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = getOwnedBonfie(player, var5);
            if (var2 != null && !var2.isInNovelScene()) {
               menuTour(player, var2, "modules");
               player.method_17355(new Et(var2));
            }
         });
      });
      registerHomeReceivers();
   }

   public static void sendOpenConsole(class_3222 player, GirlEntity girl) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(girl.method_5628());
      var2.writeByte(girl.getSoftware().version());
      ServerPlayNetworking.send(player, OPEN_CONSOLE, var2);
   }

   private static void relayVoice(class_3222 speaker, int audienceIndex, byte[] data) {
      if (data.length != 0) {
         VoiceAudience var3 = VoiceAudience.byIndex(audienceIndex);
         if (var3.playersHear()) {
            class_3218 var4 = speaker.method_51469();
            double var5 = 2304.0;

            for (class_3222 var8 : var4.method_18456()) {
               if (var8 != speaker && !(var8.method_5858(speaker) > var5)) {
                  class_2540 var9 = PacketByteBufs.create();
                  var9.writeInt(speaker.method_5628());
                  var9.method_10813(data);
                  ServerPlayNetworking.send(var8, VOICE_LIVE_FROM, var9);
               }
            }
         }
      }
   }

   public static void sendBirthdayFinale(class_3222 player, GirlEntity girl, boolean success) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.writeBoolean(success);
      ServerPlayNetworking.send(player, BIRTHDAY_FINALE, var3);
   }

   public static boolean startCarry(GirlEntity bonfie, class_3222 player) {
      if (!bonfie.method_6171(player) || bonfie.method_37908() != player.method_37908()) {
         return false;
      } else if (player.method_5858(bonfie) > 36.0) {
         bonfie.refuseWithMessage("bonfie.msg.carry_too_far");
         return false;
      } else if (!bonfie.method_24345() && !bonfie.isLyingInBed() && !bonfie.isHeldStill() && !bonfie.method_5782()) {
         bonfie.method_24346(false);
         bonfie.cancelAllTasks();
         bonfie.setRideRunning(false);
         float var2 = (float)(Math.toDegrees(Math.atan2(player.method_23321() - bonfie.method_23321(), player.method_23317() - bonfie.method_23317())) - 90.0);
         bonfie.method_36456(var2);
         bonfie.method_5636(var2);
         bonfie.method_5847(var2);
         bonfie.setCarryTick(1);
         if (player.method_5804(bonfie)) {
            bonfie.setMode(BonfieMode.RIDE);
            return true;
         } else {
            bonfie.setCarryTick(0);
            return false;
         }
      } else {
         bonfie.refuseWithMessage("bonfie.msg.carry_busy");
         return false;
      }
   }

   public static void sendHackedAppearance(class_3222 player, int girlEntityId) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10804(girlEntityId);
      ServerPlayNetworking.send(player, HACKED_APPEARANCE, var2);
   }

   public static void sendContactPrompt(class_3222 player, boolean show) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeBoolean(show);
      var2.writeInt(show ? 80 : 0);
      ServerPlayNetworking.send(player, CONTACT_PROMPT, var2);
   }

   static GirlEntity getOwnedBonfie(class_3222 player, int entityId) {
      return player.method_37908().method_8469(entityId) instanceof GirlEntity var3 && var3.method_6171(player) ? var3 : null;
   }

   private static HomeFocus homeFocus(GirlEntity bonfie) {
      BI var1 = BL.forOwner(bonfie);
      return var1 == null ? HomeFocus.ALL : var1.focus();
   }

   public static boolean canInterrupt(class_3222 player) {
      return Dw.of(player) == null && !EE.isActive(player) && !HK.isActive(player) && !Bn.busy(player) && !rV.busy(player) && !sx.isEditing(player);
   }

   public static void sendChronicle(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null) {
         long var2 = var1.method_30002().method_8532() / 24000L;
         HN var4 = HN.get(var1);
         ArrayList var5 = new ArrayList();
         HashSet var6 = new HashSet();

         for (class_3218 var8 : var1.method_3738()) {
            for (GirlEntity var10 : var8.method_18198(
               class_5575.method_31795(GirlEntity.class), candidate -> candidate.method_5805() && candidate.method_6171(player) && !candidate.isDlcDormant()
            )) {
               if (var6.add(var10.girlAssetId())) {
                  HM var11 = var4.find(player.method_5667(), var10.girlAssetId());
                  if (var11 != null) {
                     var5.add(
                        new Er(
                           var10.girlAssetId(),
                           (int)Math.max(0L, var2 - var11.getCreationDay()),
                           var11.triggeredDays(),
                           var11.getSecretCount(),
                           HE.pendingFor(var11)
                        )
                     );
                  }
               }
            }
         }

         class_2540 var12 = PacketByteBufs.create();
         var12.method_10804(var5.size());

         for (Er var14 : var5) {
            var12.method_10788(var14.girlId(), 20);
            var12.method_10804(var14.days());
            var12.method_10804(var14.secrets());
            var12.method_10804(var14.questDay());
            var12.method_10804(var14.milestones().size());

            for (int var16 : var14.milestones()) {
               var12.method_10804(var16);
            }
         }

         ServerPlayNetworking.send(player, CHRONICLE, var12);
      }
   }

   private static GirlEntity findOwnedGirl(class_3222 player, UUID id) {
      if (player.method_5682() == null) {
         return null;
      } else {
         for (class_3218 var3 : player.method_5682().method_3738()) {
            if (var3.method_14190(id) instanceof GirlEntity var4 && var4.method_6181() && var4.method_6171(player)) {
               return var4;
            }
         }

         return null;
      }
   }

   public static void sendPreludeStep(int next) {
      class_2540 var1 = PacketByteBufs.create();
      var1.method_10804(next);
      ClientPlayNetworking.send(PRELUDE_STEP, var1);
   }

   public static byte sceneDurationKey(int scene) {
      return scene >= 4 ? 28 : (byte)(19 + scene - 1);
   }

   public static void sendTalkNotes(class_3222 player, GirlEntity girl) {
      List var2 = girl.getTalkNotes().all();
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.writeInt(var2.size());

      for (String var5 : var2) {
         var3.method_10788(var5, 128);
      }

      ServerPlayNetworking.send(player, TALK_NOTES, var3);
   }

   public static void sendMenuState(class_3222 player, GirlEntity bonfie) {
      ServerPlayNetworking.send(player, MENU_STATE, menuPayload(player, bonfie));
   }

   public static void sendBirthdayScene(
      class_3222 player, GirlEntity girl, byte stage, aD profile, boolean hasMemory, byte choice, int girlAgeMonths, boolean playerBirthday
   ) {
      sendBirthdayScene(player, girl, stage, profile, hasMemory, choice, girlAgeMonths, playerBirthday, 0);
   }

   public static void runPhysicalContact(GirlEntity bonfie, class_3222 player, String action) {
      ContactGesture var3 = ContactGesture.byId(action);
      if (var3 != null && !var3.availableFor(bonfie)) {
         bonfie.sayTo(player, "bonfie.msg.contact_unavailable");
      } else if (tM.sceneBusy(bonfie, player)) {
         bonfie.refuseWithMessage("bonfie.lap_rest.busy");
      } else {
         float var4 = var3 == null ? 1.0F : var3.affection();
         float var5 = var3 == null ? 1.0F : var3.mood();
         var4 = bonfie.getRelationship().routineAffection("contact", var4, 12000);
         Ed.onAffectionateInteraction(bonfie, var4, var5);
         if (var3 != ContactGesture.SCRATCH_TAIL) {
            bonfie.playGiggleSound();
         }

         Fo.recordFor(bonfie, player, PlayerAction.CONTACT);
         if (var3 == null) {
            performContactGesture(bonfie, player, action);
         } else {
            bonfie.startContactApproach(player, action, var3.distanceFor(bonfie));
         }
      }
   }

   public static void askScene(GirlEntity bonfie, class_3222 player, int number) {
      if (number > 0 && !bonfie.sceneUnlocked(number)) {
         bonfie.sayTo(
            player,
            class_2561.method_43469(
               bonfie.isBaseBonfie()
                  ? "bonfie.scene.locked"
                  : (
                     bonfie instanceof xY var5 && var5.getVariant() == CompanionVariant.MARIE
                        ? "bonfie.scene.locked.marie"
                        : (
                           bonfie instanceof xY var4 && var4.getVariant() == CompanionVariant.RUBIE
                              ? "bonfie.scene.locked.rubie"
                              : (
                                 bonfie instanceof xY var3 && var3.getVariant() == CompanionVariant.FRENNI
                                    ? "bonfie.scene.locked.frenni"
                                    : "bonfie.scene.locked.elora"
                              )
                        )
                  ),
               new Object[]{bonfie.sceneAffectionNeeded(number)}
            )
         );
      } else if (number > 0 && !bonfie.requestScene(number, player)) {
         bonfie.refuseWithMessage("bonfie.lap_rest.busy");
      }
   }

   private static boolean isInControlledMissileRange(class_3222 player, GirlEntity bonfie) {
      if (bonfie.method_37908() == player.method_37908() && bonfie.method_5858(player) <= 100.0) {
         return true;
      } else {
         bonfie.sayTo(player, "bonfie.msg.missile_control_too_far");
         return false;
      }
   }

   public static void sendDiaryPhotoRequest(class_3222 player, long photo) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeLong(photo);
      ServerPlayNetworking.send(player, DIARY_PHOTO, var3);
   }

   public static void broadcastSleepGetUp(class_3222 player, GirlEntity girl) {
      broadcastPlayerContactAnim(player, girl, "sleep_getup");
   }

   public static void sendPreludeEnd(class_3222 player) {
      if (player.field_13987 != null) {
         ServerPlayNetworking.send(player, PRELUDE_END, PacketByteBufs.create());
      }
   }

   public static void sendOpenMiniGames(class_3222 player, GirlEntity bonfie, String gameId) {
      if (canInterrupt(player)) {
         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(bonfie.method_5628());
         var3.method_10788(gameId == null ? "" : gameId, 32);
         ServerPlayNetworking.send(player, OPEN_MINIGAMES, var3);
      }
   }

   public static void broadcastSleepClipStop(class_3222 player, GirlEntity girl) {
      broadcastPlayerContactAnim(player, girl, "");
   }

   public static void sendSceneSkip() {
      ClientPlayNetworking.send(SCENE_SKIP, PacketByteBufs.create());
   }

   private static class_2540 menuPayload(class_3222 player, GirlEntity bonfie) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(bonfie.method_5628());
      var2.writeFloat(bonfie.method_6032());
      var2.writeFloat(bonfie.method_6063());
      var2.writeFloat(bonfie.getMood());
      var2.writeFloat(bonfie.getAffection());
      var2.writeByte(bonfie.getMode().getId());
      var2.writeByte(bonfie.getFollowPolicy().getId());
      var2.writeBoolean(bonfie.method_24345());
      var2.writeBoolean(bonfie.isLyingInBed());
      var2.writeByte(bonfie.getGatherTask().getId());
      var2.writeByte(bonfie.getCareTask().getId());
      var2.writeByte(bonfie.getWanderRange().getId());
      var2.writeBoolean(bonfie.isInvulnerableToPlayers());
      var2.writeBoolean(bonfie.method_5701());
      var2.writeBoolean(bonfie.isHeldStill());
      var2.writeByte(bonfie.getDetectRadiusIdx());
      var2.writeBoolean(bonfie.isChatEnabled());
      var2.writeBoolean(bonfie.silkTouchEnabled());
      var2.writeBoolean(bonfie.hasChargePos());
      var2.writeBoolean(bonfie.getMusic().hasMusic());
      var2.writeBoolean(homeConfigured(bonfie));
      var2.writeByte(homeFocus(bonfie).ordinal());
      var2.writeByte(bonfie.getSoftware().version());
      var2.writeByte(rD.get().getChatVerbosity().ordinal());
      var2.writeBoolean(bonfie.isAutonomous());
      var2.writeBoolean(bonfie.isOnDailyRoutine());
      var2.writeBoolean(bonfie.hasFreeWill());
      var2.writeByte(bonfie.getRelationship().getStage().ordinal());
      var2.writeByte(u.get().menuStateFor(player.method_5667()));
      var2.writeBoolean(bonfie.isVoiceEnabled());
      var2.writeBoolean(bonfie.isDeepTalk());
      var2.writeLong(X.micros());
      var2.writeLong(X.totalTokens());
      var2.writeBoolean(X.isIncomplete());
      var2.method_10804(bonfie.getMemory().all().size());
      var2.method_10804(bonfie.getMemory().distinctKinds());
      EnumSet var3 = EnumSet.noneOf(PlayerAction.class);

      for (Fk var5 : bonfie.getProfile().getLog().all()) {
         if (var5.action() != PlayerAction.IGNORE) {
            var3.add(var5.action());
         }
      }

      var2.method_10804(var3.size());
      var2.writeBoolean(bonfie.isEnergyDrainFrozen());
      return var2;
   }

   public static void sendSleepFade(class_3222 player, int duration, boolean toBlack) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(duration);
      var3.writeBoolean(toBlack);
      ServerPlayNetworking.send(player, SLEEP_FADE, var3);
   }
}
