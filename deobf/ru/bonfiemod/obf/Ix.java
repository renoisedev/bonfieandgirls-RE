package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1422;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_5776;
import net.minecraft.class_5819;
import net.minecraft.class_7102;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;

public final class Ix {
   private static final float RABBIT_JOY = 6.0F;
   private static final int AMBIENT_SPREAD = 900;
   private static final int AMBIENT_MIN = 900;
   private static final Map<UUID, Long> ENTERED = new HashMap<>();
   private static final int ARRIVE_WINDOW = 600;
   static final Map<String, Integer> TOPICS = new LinkedHashMap<>();
   private static final int RABBIT_REFUSE_COOLDOWN = 200;
   private static final int EVENT_COOLDOWN = 2400;
   private static final Map<String, String[]> RABBIT_LINES = Map.of(
      "pet",
      new String[]{"bonfie.virtual.rabbit.pet.1", "bonfie.virtual.rabbit.pet.2", "bonfie.virtual.rabbit.pet.3", "bonfie.virtual.rabbit.pet.4"},
      "tamed",
      new String[]{"bonfie.virtual.rabbit.tamed.1", "bonfie.virtual.rabbit.tamed.2", "bonfie.virtual.rabbit.tamed.3"},
      "fed",
      new String[]{"bonfie.virtual.rabbit.fed.1", "bonfie.virtual.rabbit.fed.2", "bonfie.virtual.rabbit.fed.3", "bonfie.virtual.rabbit.fed.4"},
      "pelt",
      new String[]{"bonfie.virtual.rabbit.pelt.1", "bonfie.virtual.rabbit.pelt.2", "bonfie.virtual.rabbit.pelt.3"},
      "refuse",
      new String[]{"bonfie.virtual.rabbit.refuse.1", "bonfie.virtual.rabbit.refuse.2", "bonfie.virtual.rabbit.refuse.3", "bonfie.virtual.rabbit.refuse.4"}
   );
   private static final float RABBIT_GRIEF = 15.0F;
   private static final int TOPIC_COOLDOWN = 6000;
   private static final Map<UUID, Iw> MINDS = new HashMap<>();
   private static final Map<String, String[]> PET_LINES = Map.of(
      "bear",
      new String[]{"bonfie.virtual.pet.bear.1", "bonfie.virtual.pet.bear.2", "bonfie.virtual.pet.bear.3"},
      "beetle",
      new String[]{"bonfie.virtual.pet.beetle.1", "bonfie.virtual.pet.beetle.2", "bonfie.virtual.pet.beetle.3"},
      "crab",
      new String[]{"bonfie.virtual.pet.crab.1", "bonfie.virtual.pet.crab.2", "bonfie.virtual.pet.crab.3"},
      "shrimp",
      new String[]{"bonfie.virtual.pet.shrimp.1", "bonfie.virtual.pet.shrimp.2", "bonfie.virtual.pet.shrimp.3"},
      "salmon",
      new String[]{"bonfie.virtual.pet.salmon.1", "bonfie.virtual.pet.salmon.2", "bonfie.virtual.pet.salmon.3"},
      "butterfly",
      new String[]{"bonfie.virtual.pet.butterfly.1", "bonfie.virtual.pet.butterfly.2", "bonfie.virtual.pet.butterfly.3"},
      "snail",
      new String[]{"bonfie.virtual.pet.snail.1", "bonfie.virtual.pet.snail.2", "bonfie.virtual.pet.snail.3"},
      "slime",
      new String[]{"bonfie.virtual.pet.slime.1", "bonfie.virtual.pet.slime.2", "bonfie.virtual.pet.slime.3"}
   );
   private static final int RABBIT_CARE_COOLDOWN = 1200;
   private static final int DECISION_COOLDOWN = 240;

   private static long now(MinecraftServer server) {
      return server.method_30002().method_8510();
   }

   private static void m(String topic, int n) {
      TOPICS.put(topic, n);
   }

   private static void t(String topic, int n) {
      TOPICS.put(topic, n);
   }

   public static void oreMined(class_3222 player) {
      event(player, "place.ores");
   }

   private static void sayRabbit(GirlEntity girl, class_3222 player, String what, int cooldown, SpeechPriority priority) {
      Iw var5 = mind(girl);
      long var6 = now(player.method_5682());
      String var8 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","rabbit.">(what);
      if (var6 >= var5.topicNext.getOrDefault(var8, 0L)) {
         String var9 = co.pick(
            girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(var8), RABBIT_LINES.get(what)
         );
         if (var9 != null
            && girl.sayTo(
               player,
               class_2561.method_43471(var9),
               priority,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(var8)
            )) {
            var5.topicNext.put(var8, var6 + cooldown);
         }
      }
   }

   static void reset() {
      MINDS.clear();
      ENTERED.clear();
   }

   private static Iw mind(GirlEntity girl) {
      return MINDS.computeIfAbsent(girl.method_5667(), k -> new Iw());
   }

   public static void mudBath(class_3222 player) {
      event(player, "mud.bath");
   }

   private static class_3222 owner(GirlEntity girl) {
      MinecraftServer var1 = girl.method_5682();
      return var1 != null && girl.method_6139() != null ? var1.method_3760().method_14602(girl.method_6139()) : null;
   }

   public static String key(String girl, String topic, int n) {
      return girl + topic + n;
   }

   public static void leaving(GirlEntity girl) {
      class_3222 var1 = owner(girl);
      if (var1 != null && !In.isVirtual(var1.method_37908())) {
         say(girl, var1, "leave", SpeechPriority.REACTION);
      }

      MINDS.remove(girl.method_5667());
   }

   private static GirlEntity hostessNear(class_3222 player, double radius) {
      if (!In.isVirtual(player.method_37908())) {
         return null;
      } else {
         Iterator var3 = player.method_51469()
            .method_8390(GirlEntity.class, player.method_5829().method_1014(radius), g -> g.method_5805() && player.method_5667().equals(g.method_6139()))
            .iterator();
         return var3.hasNext() ? (GirlEntity)var3.next() : null;
      }
   }

   private static String waterNear(class_3218 world, class_2338 at) {
      class_2339 var2 = new class_2339();

      for (int var3 = -2; var3 <= 1; var3++) {
         for (byte var4 = -2; var4 <= 2; var4 += 2) {
            for (byte var5 = -2; var5 <= 2; var5 += 2) {
               var2.method_10103(at.method_10263() + var4, at.method_10264() + var3, at.method_10260() + var5);
               class_3610 var6 = world.method_8316(var2);
               if (!var6.method_15769()) {
                  if (EM.isMud(var6.method_15772())) {
                     return "water.mud";
                  }

                  EP var7 = EV.family(var6.method_15772());
                  if (var7 != null) {
                     String var8 = var7.name;

                     return switch (var8) {
                        case "rainbow_water" -> "water.rainbow";
                        case "azure_water" -> "water.azure";
                        default -> "water.hot";
                     };
                  }

                  if (var6.method_15772() == class_3612.field_15910 || var6.method_15772() == class_3612.field_15909) {
                     return "water.plain";
                  }
               }
            }
         }
      }

      return null;
   }

   public static void arrived(GirlEntity girl, class_3222 player) {
      MinecraftServer var2 = player.method_5682();
      if (var2 != null) {
         Long var3 = ENTERED.get(player.method_5667());
         boolean var4 = var3 != null && now(var2) - var3 < 600L;
         Iw var5 = mind(girl);
         var5.weather = null;
         var5.nextAmbient = now(var2) + 900L;
         say(girl, player, var4 ? "arrive" : "summoned", SpeechPriority.REACTION);
      }
   }

   public static void rabbitCared(class_3222 player, class_1297 rabbit, String what) {
      Iterator var3 = player.method_51469()
         .method_8390(
            GirlEntity.class,
            rabbit.method_5829().method_1014(16.0),
            g -> g.method_5805() && player.method_5667().equals(g.method_6139()) && "bonfie".equals(ci.girlId(g))
         )
         .iterator();
      if (var3.hasNext()) {
         GirlEntity var4 = (GirlEntity)var3.next();
         if ("tamed".equals(what)) {
            Ed.onPositiveInteraction(var4, 6.0F);
            var4.updateFaceFromMood();
         }

         sayRabbit(var4, player, what, "tamed".equals(what) ? 0 : 1200, SpeechPriority.REACTION);
      }
   }

   private static List<String> observe(class_3218 world, GirlEntity girl) {
      ArrayList var2 = new ArrayList();
      var2.add("idle");
      class_2338 var3 = girl.method_24515();
      String var4 = waterNear(world, var3);
      if (var4 != null) {
         var2.add(var4);
      }

      if (world.method_14178().method_12129() instanceof Ju var5) {
         Kd var13 = var5.terrain();
         Kc var7 = var13.at(var3.method_10263(), var3.method_10260());
         JW var8 = var13.layout;
         if (var3.method_10264() < var7.ground - 6) {
            var2.add("place.cave");
         } else {
            if (var7.volcano > 0.3) {
               var2.add("place.volcano");
            }

            if (var7.river || var8.river != null && var7.waterDist < 6.0 && var7.hasWater() && var7.waterKind == 0) {
               var2.add("place.river");
            }

            if (var7.swamp > 0.5) {
               var2.add("place.swamp");
            }

            if (var7.field >= 0) {
               var2.add("place.field");
            } else if (var7.meadow > 0.5) {
               var2.add("place.flowers");
            }

            if (var7.forest > 0.5) {
               var2.add("place.forest");
            }

            if (var7.mountain > 0.5) {
               var2.add("place.mountain");
            }

            for (JV var10 : var8.waterfalls) {
               if (sq(var10.x() - var3.method_10263(), var10.z() - var3.method_10260()) < 324) {
                  var2.add("place.waterfall");
               }
            }

            for (JO var18 : var8.geysers) {
               if (sq(var18.x() - var3.method_10263(), var18.z() - var3.method_10260()) < 144) {
                  var2.add("place.geyser");
               }
            }
         }
      }

      for (class_1297 var14 : world.method_8335(girl, girl.method_5829().method_1014(12.0))) {
         if (creature(var14)) {
            var2.add("place.creatures");
         }

         String var16 = mobTopic(var14);
         if (var16 != null && !var2.contains(var16)) {
            var2.add(var16);
         }
      }

      class_3222 var12 = owner(girl);
      if (var12 != null && var12.method_5854() instanceof IS && var12.method_5858(girl) < 256.0) {
         var2.add("mob.bear_ride");
      }

      String var15 = treeNear(world, var3, girl.method_6051());
      if (var15 != null) {
         var2.add(var15);
      }

      return var2;
   }

   private Ix() {
   }

   private static int sq(int dx, int dz) {
      return dx * dx + dz * dz;
   }

   private static String treeNear(class_3218 world, class_2338 at, class_5819 random) {
      class_2339 var3 = new class_2339();

      for (int var4 = 0; var4 < 24; var4++) {
         var3.method_10103(
            at.method_10263() + random.method_43048(13) - 6, at.method_10264() + random.method_43048(9), at.method_10260() + random.method_43048(13) - 6
         );
         class_2680 var5 = world.method_8320(var3);
         if (!var5.method_26215()) {
            String var6 = class_7923.field_41175.method_10221(var5.method_26204()).method_12832();
            if (var6.endsWith("_leaves")) {
               if (var6.startsWith("heartwood")) {
                  return "tree.heart";
               }

               if (var6.startsWith("azure_willow")) {
                  return "tree.willow";
               }

               if (var6.startsWith("amber")) {
                  return "tree.amber";
               }
            }
         }
      }

      return null;
   }

   public static void dismissed(GirlEntity girl, class_3222 asker) {
      say(girl, asker, "dismissed", SpeechPriority.REACTION);
   }

   public static void rabbitRefused(GirlEntity girl) {
      class_3222 var1 = owner(girl);
      if (var1 != null && var1.method_37908() == girl.method_37908() && var1.method_5858(girl) < 1024.0) {
         sayRabbit(girl, var1, "refuse", 200, SpeechPriority.RESPONSE);
      }
   }

   public static void rabbitKilled(class_3222 killer, class_1297 rabbit) {
      for (GirlEntity var3 : killer.method_51469()
         .method_8390(GirlEntity.class, rabbit.method_5829().method_1014(24.0), g -> g.method_5805() && killer.method_5667().equals(g.method_6139()))) {
         if ("bonfie".equals(ci.girlId(var3))) {
            Ed.decayMood(var3, 15.0F);
            var3.updateFaceFromMood();
         }

         say(var3, killer, "rabbit.killed", SpeechPriority.REACTION);
      }
   }

   static {
      t("arrive", 10);
      t("leave", 8);
      t("summoned", 6);
      t("dismissed", 6);
      t("weather.clear", 4);
      t("weather.rainbow", 4);
      t("weather.rain", 4);
      t("weather.sunshower", 4);
      t("weather.fog", 4);
      t("weather.pink_fog", 4);
      t("weather.heart_rain", 4);
      t("weather.starfall", 4);
      t("weather.snowfall", 4);
      t("weather.petals", 4);
      t("weather.fireflies", 4);
      t("weather.aurora", 4);
      t("water.rainbow", 5);
      t("water.azure", 5);
      t("water.hot", 5);
      t("water.plain", 5);
      t("water.mud", 5);
      t("mud.bath", 4);
      t("place.flowers", 4);
      t("place.field", 4);
      t("place.forest", 4);
      t("place.mountain", 4);
      t("place.cave", 4);
      t("place.swamp", 4);
      t("place.geyser", 4);
      t("place.waterfall", 4);
      t("place.volcano", 4);
      t("place.river", 4);
      t("place.ores", 4);
      t("place.creatures", 4);
      t("tree.heart", 4);
      t("tree.willow", 4);
      t("tree.amber", 4);
      t("set.sky", 3);
      t("set.clouds", 3);
      t("set.lights", 3);
      t("set.air", 3);
      t("set.foliage", 3);
      t("set.music_off", 3);
      t("set.music_on", 3);
      t("set.winter", 3);
      t("set.summer", 3);
      t("set.time", 3);
      t("set.rules_strict", 3);
      t("set.rules_free", 3);
      t("set.regen", 3);
      t("set.force_weather", 3);
      t("set.force_clear", 3);
      t("set.cycle", 3);
      t("set.fixed", 3);
      t("idle", 12);
      m("mob.bear", 3);
      m("mob.bear_ride", 2);
      m("mob.birds", 3);
      m("mob.butterfly", 3);
      m("mob.bugs", 3);
      m("mob.shore", 3);
      m("mob.rabbit", 3);
      m("mob.slime", 3);
      m("rabbit.killed", 3);
      m("item.sword", 3);
      m("item.tool", 3);
      m("item.armor", 3);
      m("item.ingot", 3);
      m("item.charm", 3);
      m("food.cooked", 3);
      m("food.raw", 3);
      m("food.salmon", 3);
      m("food.pear", 3);
      m("food.golden_pear", 3);
      m("food.rabbit", 3);
   }

   public static void geyser(class_3222 player) {
      event(player, "place.geyser");
   }

   private static boolean creature(class_1297 e) {
      return e instanceof class_1422 || e instanceof class_7102 || e instanceof class_5776;
   }

   public static String topicOf(Ib option, int value) {
      return switch (option) {
         case WEATHER_MODE -> value == 1 ? "cycle" : "fixed";
         case WEATHER -> "fixed";
         case SEASON -> value == 1 ? "winter" : "summer";
         case TIME -> "time";
         case SKY, STARS -> "sky";
         case CLOUDS, CLOUD_COLOR, CLOUD_HEIGHT, CLOUD_SPEED -> "clouds";
         case SUN_COLOR, SUN_SIZE, MOON_COLOR, MOON_SIZE -> "lights";
         case AIR, AIR_DENSITY -> "air";
         case FOLIAGE -> "foliage";
         case MUSIC -> value == 1 ? "music_on" : "music_off";
         case MUSIC_VOLUME -> "music_on";
         case CYCLE_MINUTES -> "cycle";
         default -> option.group == Ia.RULES ? (value == 1 ? "rules_free" : "rules_strict") : null;
      };
   }

   static boolean itemReaction(GirlEntity girl, class_3222 player, String topic) {
      return say(girl, player, topic, SpeechPriority.OBSERVE);
   }

   static String[] pool(String girl, String topic) {
      Integer var2 = TOPICS.get(topic);
      if (var2 == null) {
         return new String[0];
      } else {
         String[] var3 = new String[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = key(girl, topic, var4 + 1);
         }

         return var3;
      }
   }

   static void forget(UUID girl) {
      MINDS.remove(girl);
   }

   public static void decision(MinecraftServer server, String girlId, String topic) {
      Iq var3 = Ir.get(server).space(girlId);
      if (var3 != null && var3.girlUuid != null) {
         GirlEntity var4 = tE.findLoaded(server, var3.girlUuid);
         if (var4 != null && var4.method_5805()) {
            class_3222 var5 = owner(var4);
            if (var5 != null && var5.method_37908() == var4.method_37908() && !(var5.method_5858(var4) > 2304.0)) {
               Iw var6 = mind(var4);
               long var7 = now(server);
               if (var7 >= var6.nextDecision) {
                  if (say(
                     var4, var5, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","set.">(topic), SpeechPriority.REACTION
                  )) {
                     var6.nextDecision = var7 + 240L;
                     var6.nextAmbient = Math.max(var6.nextAmbient, var7 + 450L);
                  }
               }
            }
         }
      }
   }

   public static void faunaPetted(class_3222 player, class_1297 mob) {
      if (mob instanceof Je) {
         rabbitCared(player, mob, "pet");
      } else {
         String var10000;
         if (mob instanceof Il) {
            var10000 = "slime";
         } else if (mob instanceof IY var3) {
            switch (var3.kind) {
               case BROWN_BEAR:
                  var10000 = "bear";
                  break;
               case AZURE_SWALLOW:
               case PEARL_FINCH:
               case AMETHYST_JAY:
               case VIRTUAL_WOODPECKER:
               case LAGOON_DUCK:
               default:
                  var10000 = null;
                  break;
               case VIRTUAL_BUTTERFLY:
                  var10000 = "butterfly";
                  break;
               case JADE_BEETLE:
               case AMBER_BEETLE:
                  var10000 = "beetle";
                  break;
               case GARDEN_SNAIL:
                  var10000 = "snail";
                  break;
               case PEARL_CRAB:
                  var10000 = "crab";
                  break;
               case LAGOON_SHRIMP:
                  var10000 = "shrimp";
                  break;
               case SHIMMER_SALMON:
                  var10000 = "salmon";
            }
         } else {
            var10000 = null;
         }

         String var2 = var10000;
         if (var2 != null) {
            Iterator var10 = player.method_51469()
               .method_8390(
                  GirlEntity.class,
                  mob.method_5829().method_1014(16.0),
                  g -> g.method_5805() && player.method_5667().equals(g.method_6139()) && "bonfie".equals(ci.girlId(g))
               )
               .iterator();
            if (var10.hasNext()) {
               GirlEntity var4 = (GirlEntity)var10.next();
               Iw var5 = mind(var4);
               long var6 = now(player.method_5682());
               String var8 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","pet.">(var2);
               if (var6 >= var5.topicNext.getOrDefault(var8, 0L)) {
                  String var9 = co.pick(
                     var4, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(var8), PET_LINES.get(var2)
                  );
                  if (var9 != null
                     && var4.sayTo(
                        player,
                        class_2561.method_43471(var9),
                        SpeechPriority.REACTION,
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(var8)
                     )) {
                     var5.topicNext.put(var8, var6 + 1200L);
                  }
               }
            }
         }
      }
   }

   private static void event(class_3222 player, String topic) {
      GirlEntity var2 = hostessNear(player, 24.0);
      if (var2 != null) {
         Iw var3 = mind(var2);
         long var4 = now(player.method_5682());
         Long var6 = var3.topicNext.get(topic);
         if (var6 == null || var4 >= var6) {
            var3.topicNext.put(topic, var4 + 2400L);
            if (say(var2, player, topic, SpeechPriority.AMBIENT)) {
               var3.nextAmbient = var4 + 900L;
            }
         }
      }
   }

   private static boolean say(GirlEntity girl, class_3222 player, String topic, SpeechPriority priority) {
      if (player != null && TOPICS.containsKey(topic)) {
         String var4 = co.pick(
            girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(topic), pool(ci.girlId(girl), topic)
         );
         return var4 == null
            ? false
            : girl.sayTo(
               player,
               class_2561.method_43471(var4),
               priority,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.">(topic)
            );
      } else {
         return false;
      }
   }

   private static String mobTopic(class_1297 e) {
      if (e instanceof Il) {
         return "mob.slime";
      } else if (e instanceof IY var1) {
         return switch (var1.kind) {
            case BROWN_BEAR -> e.method_5782() ? null : "mob.bear";
            case AZURE_SWALLOW, PEARL_FINCH, AMETHYST_JAY, VIRTUAL_WOODPECKER -> "mob.birds";
            case VIRTUAL_BUTTERFLY -> "mob.butterfly";
            case JADE_BEETLE, AMBER_BEETLE, GARDEN_SNAIL -> "mob.bugs";
            case LAGOON_DUCK, PEARL_CRAB, LAGOON_SHRIMP, SHIMMER_SALMON -> "mob.shore";
            case ROSE_RABBIT -> "mob.rabbit";
         };
      } else {
         return null;
      }
   }

   static void tick(MinecraftServer server, class_3218 world) {
      String var2 = In.girlOf(world);
      Iq var3 = Ir.get(server).space(var2);
      if (var3 != null && var3.girlUuid != null) {
         if (world.method_14190(var3.girlUuid) instanceof GirlEntity var5 && var5.method_5805()) {
            class_3222 var6 = owner(var5);
            if (var6 != null && var6.method_37908() == world && !(var6.method_5858(var5) > 1024.0)) {
               Iw var7 = mind(var5);
               long var8 = now(server);
               boolean var10 = var7.weather != var3.weather;
               if (var8 >= var7.nextAmbient) {
                  class_5819 var11 = var5.method_6051();
                  String var12;
                  if (var10) {
                     var12 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","weather.">(var3.weather.id);
                     var7.weather = var3.weather;
                  } else {
                     List var13 = observe(world, var5);
                     ArrayList var14 = new ArrayList();

                     for (String var16 : var13) {
                        Long var17 = var7.topicNext.get(var16);
                        if (var17 == null || var8 >= var17) {
                           var14.add(var16);
                        }
                     }

                     if (var14.isEmpty()) {
                        var7.nextAmbient = var8 + 200L;
                        return;
                     }

                     var12 = "bonfie".equals(ci.girlId(var5)) && var14.contains("mob.rabbit")
                        ? "mob.rabbit"
                        : (String)var14.get(var11.method_43048(var14.size()));
                  }

                  var7.topicNext.put(var12, var8 + 6000L);
                  var7.nextAmbient = var8 + 900L + var11.method_43048(900);
                  if (var5.mayDisturb(var6)) {
                     say(var5, var6, var12, SpeechPriority.AMBIENT);
                  }
               }
            }
         }
      }
   }

   public static void playerEntered(class_3222 player) {
      if (player.method_5682() != null) {
         ENTERED.put(player.method_5667(), now(player.method_5682()));
      }
   }
}
