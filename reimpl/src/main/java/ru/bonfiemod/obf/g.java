package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_161;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1657;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2520;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.e;

public final class g {
   public static final class_2960 SALON = id("super_salon");
   public static final class_2960 SKYWALTZ = id("super_skywaltz");
   public static final class_2960 ENDLESS = id("super_endless");
   public static final class_2960 STRINGS = id("super_strings");
   public static final class_2960 HARD_TOUR = id("super_hard_tour");
   public static final class_2960 CHAMBER = id("super_chamber");
   public static final class_2960 COMPANION = id("super_companion");
   public static final class_2960 USER = id("super_user");
   public static final class_2960 BODY = id("super_body");
   public static final class_2960 DANCE = id("super_dance");
   public static final class_2960 VIRTUAL = id("super_virtual");
   public static final class_2960 LEGEND = id("super_legend");
   public static final class_2960 TEA = id("super_tea");
   public static final class_2960[] ALL = new class_2960[]{
      g.SALON, SKYWALTZ, g.ENDLESS, STRINGS, HARD_TOUR, g.CHAMBER, g.COMPANION, g.USER, BODY, g.DANCE, g.VIRTUAL, g.LEGEND, g.TEA
   };
   static final String[] NAMES = new String[]{
      "salon", "skywaltz", "endless", "strings", "hard_tour", "chamber", "companion", "user", "body", "dance", "virtual", "legend", "tea"
   };

   static GirlEntity nearestGirl(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         GirlEntity var10 = null;
         double var3 = 4096.0;

         for (class_1297 var6 : var1.method_27909()) {
            if (var6 instanceof GirlEntity var7 && var7.method_5805() && var7.method_6181() && var7.method_35057() == player) {
               double var8 = var7.method_5858(player);
               if (var8 <= var3) {
                  var3 = var8;
                  var10 = var7;
               }
            }
         }

         return var10;
      } else {
         return null;
      }
   }

   public static boolean is(class_2960 id) {
      if (id != null && "bonfie".equals(id.method_12836())) {
         for (class_2960 var4 : ALL) {
            if (var4.equals(id)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   public static void celebrate(class_3222 player, class_2960 advancementId, boolean forceEffects) {
      celebrate(player, advancementId, forceEffects, null);
   }

   public static void maybeCelebrate(class_3222 player, class_2960 superId, class_2960... required) {
      if (player.method_5682() != null) {
         for (class_2960 var6 : required) {
            class_161 var7 = player.method_5682().method_3851().method_12896(var6);
            if (var7 == null) {
               return;
            }

            if (!player.method_14236().method_12882(var7).method_740()) {
               return;
            }
         }

         celebrate(player, superId, false);
      }
   }

   static class_1799 firework(int color, byte type) {
      class_2487 var2 = new class_2487();
      var2.method_10567("Type", type);
      var2.method_10539("Colors", new int[]{color});
      var2.method_10539("FadeColors", new int[]{16777215});
      var2.method_10556("Trail", true);
      var2.method_10556("Flicker", type != 2);
      class_2499 var3 = new class_2499();
      var3.add(var2);
      class_2487 var4 = new class_2487();
      var4.method_10566("Explosions", var3);
      var4.method_10567("Flight", (byte)1);
      class_1799 var5 = new class_1799(class_1802.field_8639);
      var5.method_7911("Fireworks").method_10543(var4);
      return var5;
   }

   static int indexOf(class_2960 id) {
      for (int var1 = 0; var1 < ALL.length; var1++) {
         if (ALL[var1].equals(id)) {
            return var1;
         }
      }

      return -1;
   }

   static void spawnFireworks(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         class_243 var10 = player.method_19538().method_1031(0.0, 1.2, 0.0);
         int[] var3 = new int[]{16766720, 16732067, 5227519};
         byte[] var4 = new byte[]{1, 2, 4};

         for (int var5 = 0; var5 < 3; var5++) {
            double var6 = (var5 - 1) * 1.4;
            class_1799 var8 = firework(var3[var5], var4[var5]);
            class_1671 var9 = new class_1671(var1, var10.field_1352 + var6, var10.field_1351, var10.field_1350 + (var5 == 1 ? 0.4 : -0.2), var8);
            var1.method_8649(var9);
         }
      }
   }

   static void speak(class_3222 class_32222, class_2960 class_29602, GirlEntity girlEntity) {
        GirlEntity girlEntity2;
        int n = g.indexOf(class_29602);
        if (n < 0) {
            return;
        }
        GirlEntity girlEntity3 = girlEntity2 = girlEntity != null && girlEntity.method_5805() && girlEntity.method_35057() == class_32222 ? girlEntity : g.nearestGirl(class_32222);
        if (girlEntity2 == null) {
            return;
        }
        String callSite = ("bonfie.super." + ((String)NAMES[n]) + "." + (ci.girlId(girlEntity2)));
        girlEntity2.sayTo((class_1657)class_32222, (String)((Object)callSite), SpeechPriority.URGENT, "super");
        girlEntity2.triggerSurpriseFace(40);
        girlEntity2.requestAction("laugh");
        girlEntity2.playGiggleSound();
    }

   public static void celebrate(class_3222 player, class_2960 advancementId, boolean forceEffects, GirlEntity speaker) {
      boolean var4 = false;
      if (player.method_5682() != null) {
         class_161 var5 = player.method_5682().method_3851().method_12896(advancementId);
         if (var5 != null) {
            var4 = player.method_14236().method_12882(var5).method_740();
         }
      }

      e.grant(player, advancementId);
      if (!var4 || forceEffects) {
         player.method_7353(class_2561.method_43469("bonfie.super.announce", new Object[]{player.method_5476()}).method_27692(class_124.field_1065), false);
         class_2540 var6 = PacketByteBufs.create();
         var6.method_10812(advancementId);
         ServerPlayNetworking.send(player, Ev.SUPER_CHALLENGE, var6);
         spawnFireworks(player);
         speak(player, advancementId, speaker);
      }
   }

   g() {
   }}
