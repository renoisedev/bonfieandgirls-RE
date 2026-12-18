package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.mood.MoodReason;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.Ed;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.co;

public final class ck {
   static final int JEALOUS_WINDOW = 60;
   static final double FORGET_RANGE = 24.0;
   static final int PRAISE_CD = 24000;
   static final Map<String, Boolean> PAIR_NEAR = new HashMap<>();
   static final Map<String, Long> PAIR_COOLDOWN = new HashMap<>();
   static final int GREET_CD = 36000;
   static final double NOTICE_RANGE = 10.0;
   static final int TICK_INTERVAL = 60;
   static final int JEALOUS_CD = 6000;

   static void checkPair(GirlEntity a, GirlEntity b, class_3222 player, long now) {
      String var5 = pairKey(a, b);
      double var6 = a.method_5858(b);
      boolean var8 = var6 <= 100.0;
      boolean var9 = var6 > 576.0;
      boolean var10 = PAIR_NEAR.getOrDefault(var5, false);
      if (var9) {
         PAIR_NEAR.put(var5, false);
      }

      if (var8) {
         PAIR_NEAR.put(var5, true);
         GirlEntity var11 = a.method_5628() < b.method_5628() ? a : b;
         GirlEntity var12 = var11 == a ? b : a;
         if (!checkJealousy(var11, var12, player, now, var5)) {
            if (!var10) {
               Long var13 = PAIR_COOLDOWN.get(var5);
               if (var13 == null || now >= var13) {
                  String[] var14 = greetPool(var11);
                  class_5250 var15 = class_2561.method_43469(co.pick(var11, "sister/greet", var14), new Object[]{var12.girlDisplayName()});
                  if (var11.sayTo(player, var15, SpeechPriority.AMBIENT, "sister/greet")) {
                     PAIR_COOLDOWN.put(var5, now + 36000L);
                     var11.requestAction("wave");
                     Ed.onPositiveInteraction(var11, 1.5F);
                     Ed.onPositiveInteraction(var12, 1.5F);
                  }
               }
            }
         }
      }
   }

   static String pairKey(GirlEntity girlEntity, GirlEntity girlEntity2) {
        UUID uUID;
        UUID uUID2 = girlEntity.method_5667();
        return uUID2.compareTo(uUID = girlEntity2.method_5667()) < 0 ? (((UUID)uUID2) + "|" + ((UUID)uUID)) : (((UUID)uUID) + "|" + ((UUID)uUID2));
    }

   ck() {
   }

   static void tick(MinecraftServer server) {
      if (server.method_3780() % 60 == 0) {
         long var1 = server.method_3780();

         for (class_3222 var4 : server.method_3760().method_14571()) {
            if (var4.method_37908() instanceof class_3218 var5) {
               List var9 = var5.method_8390(
                  GirlEntity.class, var4.method_5829().method_1014(32.0), g -> g.method_5805() && g.method_6181() && g.method_35057() == var4
               );
               if (var9.size() >= 2) {
                  for (int var7 = 0; var7 < var9.size(); var7++) {
                     for (int var8 = var7 + 1; var8 < var9.size(); var8++) {
                        checkPair((GirlEntity)var9.get(var7), (GirlEntity)var9.get(var8), var4, var1);
                     }
                  }
               }
            }
         }
      }
   }

   static boolean checkJealousy(GirlEntity speaker, GirlEntity other, class_3222 player, long now, String key) {
      if (!speaker.allowsJealousy()) {
         return false;
      } else if (other.ticksSinceInteraction() > 60) {
         return false;
      } else if (speaker.ticksSinceInteraction() <= 60) {
         return false;
      } else {
         String var6 = (key) + "|jealous";
         Long var7 = PAIR_COOLDOWN.get(var6);
         if (var7 != null && now < var7) {
            return false;
         } else {
            String[] var8 = jealousPool(speaker);
            class_5250 var9 = class_2561.method_43469(co.pick(speaker, "sister/jealous", var8), new Object[]{other.girlDisplayName()});
            if (!speaker.sayTo(player, var9, SpeechPriority.AMBIENT, "sister/jealous")) {
               return false;
            } else {
               PAIR_COOLDOWN.put(var6, now + 6000L);
               Ed.decayMood(speaker, 1.5F);
               speaker.setMoodReason(MoodReason.LONELY);
               return true;
            }
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(ck::tick);
   }

   public static String[] kinds() {
      return new String[]{"greet", "jealous"};
   }

   static String[] greetPool(GirlEntity girl) {
      return pool("greet", girl);
   }

   static String[] jealousPool(GirlEntity girl) {
      return pool("jealous", girl);
   }

   static String[] pool(String string, GirlEntity girlEntity) {
        String string2 = girlEntity.girlAssetId();
        return new String[]{("bonfie.sister." + ((String)string) + "." + (string2) + ".1"), ("bonfie.sister." + ((String)string) + "." + (string2) + ".2"), ("bonfie.sister." + ((String)string) + "." + (string2) + ".3")};
    }
}
