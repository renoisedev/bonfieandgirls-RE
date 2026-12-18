package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1588;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;

public final class ca {
   private static final Map<UUID, bZ> byBonfie = new HashMap<>();
   private static final String[] MISS_LINES = new String[]{
      "bonfie.chatter_manager.1",
      "bonfie.chatter_manager.2",
      "bonfie.chatter_manager.3",
      "bonfie.chatter_manager.4",
      "bonfie.chatter_manager.5",
      "bonfie.chatter_manager.6",
      "bonfie.chatter_manager.7",
      "bonfie.chatter_manager.8",
      "bonfie.chatter_manager.9",
      "bonfie.chatter_manager.10",
      "bonfie.chatter_manager.11",
      "bonfie.chatter_manager.12"
   };
   private static final String[] NIGHT_LINES = new String[]{
      "bonfie.chatter_manager.40", "bonfie.chatter_manager.41", "bonfie.chatter_manager.42", "bonfie.chatter_manager.43", "bonfie.chatter_manager.44"
   };
   private static final int TICK_INTERVAL = 40;
   private static final double FAR_DISTANCE_SQ = 2304.0;
   private static final String[] HAPPY_LINES = new String[]{
      "bonfie.chatter_manager.53", "bonfie.chatter_manager.54", "bonfie.chatter_manager.55", "bonfie.chatter_manager.56"
   };
   private static final double NEAR_DISTANCE_SQ = 144.0;
   private static final String[] RETURN_LINES = new String[]{
      "bonfie.chatter_manager.13",
      "bonfie.chatter_manager.14",
      "bonfie.chatter_manager.15",
      "bonfie.chatter_manager.16",
      "bonfie.chatter_manager.17",
      "bonfie.chatter_manager.18",
      "bonfie.chatter_manager.19",
      "bonfie.chatter_manager.20",
      "bonfie.chatter_manager.21"
   };
   private static final String[] CARETAKER_LINES = new String[]{
      "bonfie.chatter_manager.61", "bonfie.chatter_manager.62", "bonfie.chatter_manager.63", "bonfie.chatter_manager.64"
   };
   private static final String[] MORNING_LINES = new String[]{
      "bonfie.chatter_manager.45", "bonfie.chatter_manager.46", "bonfie.chatter_manager.47", "bonfie.chatter_manager.48"
   };
   private static final String[] GATHER_LINES = new String[]{
      "bonfie.chatter_manager.69", "bonfie.chatter_manager.70", "bonfie.chatter_manager.71", "bonfie.chatter_manager.72"
   };
   private static final String[] LOW_MOOD_LINES = new String[]{
      "bonfie.chatter_manager.49", "bonfie.chatter_manager.50", "bonfie.chatter_manager.51", "bonfie.chatter_manager.52"
   };
   private static final String[] FOLLOW_LINES = new String[]{
      "bonfie.chatter_manager.73",
      "bonfie.chatter_manager.74",
      "bonfie.chatter_manager.75",
      "bonfie.chatter_manager.76",
      "bonfie.follow.bonfie.1",
      "bonfie.follow.bonfie.2",
      "bonfie.follow.bonfie.3",
      "bonfie.follow.bonfie.4",
      "bonfie.follow.bonfie.5",
      "bonfie.follow.bonfie.6",
      "bonfie.follow.bonfie.7",
      "bonfie.follow.bonfie.8",
      "bonfie.follow.bonfie.9",
      "bonfie.follow.bonfie.10",
      "bonfie.follow.bonfie.11",
      "bonfie.follow.bonfie.12",
      "bonfie.follow.bonfie.13",
      "bonfie.follow.bonfie.14",
      "bonfie.follow.bonfie.15",
      "bonfie.follow.bonfie.16",
      "bonfie.follow.bonfie.17",
      "bonfie.follow.bonfie.18",
      "bonfie.follow.bonfie.19",
      "bonfie.follow.bonfie.20",
      "bonfie.follow.bonfie.21",
      "bonfie.follow.bonfie.22",
      "bonfie.follow.bonfie.23",
      "bonfie.follow.bonfie.24",
      "bonfie.follow.bonfie.25",
      "bonfie.follow.bonfie.26",
      "bonfie.follow.bonfie.27",
      "bonfie.follow.bonfie.28",
      "bonfie.follow.bonfie.29",
      "bonfie.follow.bonfie.30"
   };
   private static final String[] THUNDER_LINES = new String[]{
      "bonfie.chatter_manager.36", "bonfie.chatter_manager.37", "bonfie.chatter_manager.38", "bonfie.chatter_manager.39"
   };
   private static final String[] WANDER_LINES = new String[]{
      "bonfie.chatter_manager.65", "bonfie.chatter_manager.66", "bonfie.chatter_manager.67", "bonfie.chatter_manager.68"
   };
   private static final String[] IDLE_LINES = new String[]{
      "bonfie.chatter_manager.22",
      "bonfie.chatter_manager.23",
      "bonfie.chatter_manager.24",
      "bonfie.chatter_manager.25",
      "bonfie.chatter_manager.26",
      "bonfie.chatter_manager.27",
      "bonfie.chatter_manager.28",
      "bonfie.chatter_manager.29",
      "bonfie.chatter_manager.30"
   };
   private static final String[] MOB_LINES = new String[]{
      "bonfie.chatter_manager.77", "bonfie.chatter_manager.78", "bonfie.chatter_manager.79", "bonfie.chatter_manager.80"
   };
   private static final String[] HEAL_CONCERN_LINES = new String[]{
      "bonfie.chatter_manager.81",
      "bonfie.chatter_manager.82",
      "bonfie.chatter_manager.83",
      "bonfie.chatter_manager.84",
      "bonfie.chatter_manager.85",
      "bonfie.chatter_manager.86",
      "bonfie.chatter_manager.87"
   };
   private static final Random RANDOM = new Random();
   private static final String[] GUARD_LINES = new String[]{
      "bonfie.chatter_manager.57", "bonfie.chatter_manager.58", "bonfie.chatter_manager.59", "bonfie.chatter_manager.60"
   };
   private static final int RETURN_WELCOME_AFTER_AWAY_TICKS = 6000;
   private static final String[] RAIN_LINES = new String[]{
      "bonfie.chatter_manager.31", "bonfie.chatter_manager.32", "bonfie.chatter_manager.33", "bonfie.chatter_manager.34", "bonfie.chatter_manager.35"
   };

   private static String[] pool(GirlEntity bonfie, String kind, String[] def) {
      String[] var3 = bonfie.chatterPool(kind);
      return var3 != null && var3.length > 0 ? var3 : def;
   }

   public static void speakHealConcern(class_3222 player, GirlEntity bonfie) {
      bonfie.sayTo(player, co.pick(bonfie, "chatter/heal_concern", pool(bonfie, "heal_concern", HEAL_CONCERN_LINES)), SpeechPriority.URGENT, null);
   }

   private ca() {
   }

   private static boolean say(GirlEntity bonfie, class_3222 player, String kind, String[] defaults) {
      String var4 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chatter/">(kind);
      String var5 = co.pick(bonfie, var4, pool(bonfie, kind, defaults));
      return bonfie.sayTo(player, var5, SpeechPriority.AMBIENT, var4);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(ca::tick);
   }

   private static void tick(MinecraftServer server) {
      if (server.method_3780() % 40 == 0) {
         for (class_3218 var2 : server.method_3738()) {
            for (class_1297 var4 : var2.method_27909()) {
               if (var4 instanceof GirlEntity var5
                  && var5.method_5805()
                  && var5.method_6181()
                  && var5.supportsSpontaneousChatter()
                  && var5.method_35057() instanceof class_3222 var7) {
                  bZ var8 = byBonfie.computeIfAbsent(var5.method_5667(), k -> new bZ(var5.field_6012));
                  boolean var9 = var7.method_37908() == var2;
                  double var10 = var9 ? var5.method_5858(var7) : Double.POSITIVE_INFINITY;
                  boolean var12 = !var9 || var10 > 2304.0;
                  boolean var13 = var9 && var10 < 144.0;
                  boolean var14 = co.readyFor(var5, var7, SpeechPriority.AMBIENT);
                  if (var13) {
                     int var15 = var5.field_6012 - var8.lastNearTick;
                     var8.lastNearTick = var5.field_6012;
                     if (var15 >= 6000) {
                        var5.remember(MemoryKind.ABANDONED);
                     }

                     if (var15 >= 6000 && var14 && say(var5, var7, "return", RETURN_LINES)) {
                        var5.requestAction("wave_return");
                        continue;
                     }
                  }

                  if (var14) {
                     if (var5.method_37908().method_8546() && var5.method_37908().method_8311(var5.method_24515()) && RANDOM.nextInt(4) == 0) {
                        say(var5, var7, "thunder", THUNDER_LINES);
                     } else if (var5.method_37908().method_8419()
                        && !var5.method_37908().method_8546()
                        && var5.method_37908().method_8311(var5.method_24515())
                        && RANDOM.nextInt(10) == 0) {
                        say(var5, var7, "rain", RAIN_LINES);
                     } else if (var12 && RANDOM.nextInt(3) == 0) {
                        say(var5, var7, "miss", MISS_LINES);
                     } else if (var13) {
                        if (RANDOM.nextInt(8) == 0) {
                           List var21 = var5.method_37908()
                              .method_8390(class_1588.class, var5.method_5829().method_1009(12.0, 6.0, 12.0), m -> m.method_5805());
                           if (!var21.isEmpty()) {
                              say(var5, var7, "mob", MOB_LINES);
                              continue;
                           }
                        }

                        float var22 = var5.getMood();
                        boolean var16 = var22 <= 25.0F;
                        boolean var17 = var22 >= 70.0F;
                        if ((!var16 || RANDOM.nextInt(6) != 0) && (!var17 || RANDOM.nextInt(10) != 0)) {
                           long var23 = var5.method_37908().method_8532() % 24000L;
                           if (var23 > 13000L && var23 < 23000L && RANDOM.nextInt(12) == 0) {
                              say(var5, var7, "night", NIGHT_LINES);
                           } else if (var23 < 2000L && RANDOM.nextInt(20) == 0) {
                              say(var5, var7, "morning", MORNING_LINES);
                           } else if (RANDOM.nextInt(15) == 0) {
                              String var20 = switch (var5.getMode()) {
                                 case GUARD -> "guard";
                                 case CARETAKER -> "caretaker";
                                 case WANDER -> "wander";
                                 case GATHER -> "gather";
                                 default -> "follow";
                              };
                              say(var5, var7, var20, modeLines(var20));
                           } else if ((RANDOM.nextInt(14) != 0 || !ci.hasAnything(var5) || !ci.tryRecallAny(var5, var7)) && RANDOM.nextInt(20) == 0) {
                              say(var5, var7, "idle", IDLE_LINES);
                           }
                        } else {
                           MoodReason var18 = var5.getMoodReason();
                           if (var18 != MoodReason.NONE && var18.isGood() == var17) {
                              var5.sayTo(var7, var18.lineKey(ci.girlId(var5)), SpeechPriority.AMBIENT, "mood/reason");
                           } else {
                              say(var5, var7, var16 ? "low_mood" : "happy", var16 ? LOW_MOOD_LINES : HAPPY_LINES);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static String[] modeLines(String kind) {
      return switch (kind) {
         case "guard" -> GUARD_LINES;
         case "caretaker" -> CARETAKER_LINES;
         case "wander" -> WANDER_LINES;
         case "gather" -> GATHER_LINES;
         default -> FOLLOW_LINES;
      };
   }
}
