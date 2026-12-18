package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1661;
import net.minecraft.class_1707;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1806;
import net.minecraft.class_1856;
import net.minecraft.class_1887;
import net.minecraft.class_22;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3914;
import net.minecraft.class_3955;
import net.minecraft.class_3956;
import net.minecraft.class_4081;
import net.minecraft.class_5819;
import net.minecraft.class_747;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class BB {
   public static final BA[] CONVERSIONS = new BA[]{
      new BA(class_1802.field_8713, 64, class_1802.field_8620, 16),
      new BA(class_1802.field_8620, 64, class_1802.field_8695, 16),
      new BA(class_1802.field_8695, 64, class_1802.field_8687, 16),
      new BA(class_1802.field_8687, 32, class_1802.field_8477, 16),
      new BA(class_1802.field_8477, 64, class_1802.field_22020, 1)
   };
   private static final int INTERVENTION_COOLDOWN_STRONG = 24000;
   private static final List<class_1792> HUNT_LOOT = List.of(
      class_1802.field_8606,
      class_1802.field_8511,
      class_1802.field_8107,
      class_1802.field_8054,
      class_1802.field_8276,
      class_1802.field_8680,
      class_1802.field_8324
   );
   private static final Map<class_1792, class_1792> SMELT_MAP = Map.of(
      class_1802.field_33400,
      class_1802.field_8620,
      class_1802.field_33402,
      class_1802.field_8695,
      class_1802.field_33401,
      class_1802.field_27022,
      class_1802.field_22019,
      class_1802.field_22021
   );
   private static final int INTERVENTION_DURATION = 4800;
   private static final int HEAL_COOLDOWN = 2400;
   private static final int REPAIR_COOLDOWN = 1200;
   private static final int WATER_COOLDOWN = 1200;
   private static final int REPAIR_ALL_COOLDOWN = 14400;
   private static final int APPLES_COOLDOWN = 24000;
   private static final int VEIL_DURATION = 6000;
   private static final int VEIL_COOLDOWN = 12000;
   private static final class_1792[] MUSIC_DISCS = new class_1792[]{
      class_1802.field_8144,
      class_1802.field_8075,
      class_1802.field_8425,
      class_1802.field_8623,
      class_1802.field_8502,
      class_1802.field_8534,
      class_1802.field_8344,
      class_1802.field_8834,
      class_1802.field_8065,
      class_1802.field_8355,
      class_1802.field_8806,
      class_1802.field_35358,
      class_1802.field_44705
   };
   private static final int APPLES_COUNT = 3;
   private static final int INTERVENTION_COOLDOWN = 14400;

   private static void heal(GirlEntity bonfie, class_3222 player) {
      if (!bonfie.isHealReady()) {
         say(bonfie, player, class_2561.method_43469("bonfie.help.heal_cooldown", new Object[]{bonfie.healSecondsLeft()}));
      } else {
         say(bonfie, player, "bonfie.help_service.35");
         player.method_6033(player.method_6063());
         player.method_7344().method_7580(20);
         player.method_5646();
         ArrayList var2 = new ArrayList();

         for (class_1293 var4 : player.method_6026()) {
            if (var4.method_5579().method_18792() == class_4081.field_18272) {
               var2.add(var4.method_5579());
            }
         }

         for (class_1291 var6 : var2) {
            player.method_6016(var6);
         }

         bonfie.startHealCooldown(2400);
         bonfie.requestAction("nod_smile");
      }
   }

   private static boolean isCurse(class_1887 e) {
      return class_7923.field_41176.method_10221(e) != null && class_7923.field_41176.method_10221(e).method_12832().contains("curse");
   }

   private static void collectXp(GirlEntity bonfie, class_3222 player) {
      int var2 = bonfie.getStoredXp();
      if (var2 <= 0) {
         bonfie.refuseWithMessage("bonfie.help_service.1");
      } else {
         bonfie.takeStoredXp();
         player.method_7255(var2);
         bonfie.requestAction("gift_soft");
         bonfie.sayTo(player, class_2561.method_43469("bonfie.help.xp_given", new Object[]{var2}));
         bonfie.method_5783(Hn.GIFT, 1.0F, 1.0F);
      }
   }

   private static void buff(GirlEntity bonfie, class_3222 player) {
      if (!bonfie.isBuffReady()) {
         say(bonfie, player, class_2561.method_43469("bonfie.help.buff_cooldown", new Object[]{bonfie.buffSecondsLeft()}));
      } else {
         boolean var2 = bonfie.buffBoosted();
         player.method_6092(new class_1293(sS.MECHANICAL_INTERVENTION, 4800, var2 ? 1 : 0, false, false, true));
         bonfie.startBuffCooldown(var2 ? 24000 : 14400);
         bonfie.requestAction("wave");
         bonfie.triggerWinkFace(80);
         say(bonfie, player, var2 ? "bonfie.help_service.33" : "bonfie.help_service.34");
      }
   }

   private static class_1799 findHomeCompass(class_3222 player) {
      for (int var1 = 0; var1 < player.method_31548().method_5439(); var1++) {
         class_1799 var2 = player.method_31548().method_5438(var1);
         if (var2.method_31574(class_1802.field_8251) && var2.method_7985()) {
            class_2487 var3 = var2.method_7969();
            boolean var4 = !var3.method_10577("LodestoneTracked")
               && var3.method_10545("LodestonePos")
               && var2.method_7938()
               && var2.method_7964().equals(class_2561.method_43471("bonfie.help_service.39"));
            if (var3.method_10577("BonfieHomeCompass") || var4) {
               return var2;
            }
         }
      }

      return class_1799.field_8037;
   }

   public static List<class_1887> applicableEnchantments(class_1799 stack) {
      ArrayList var1 = new ArrayList();

      for (class_1887 var3 : class_7923.field_41176) {
         if (var3.method_8192(stack) && !isCurse(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static void homeWay(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.RUBIE);
      if (var2 != null) {
         class_2338 var3 = var2.getBirthHouse();
         if (var3 != null && var2.method_37908().method_27983() == player.method_37908().method_27983()) {
            int var4 = (int)Math.round(Math.sqrt(bonfie.method_5649(var3.method_10263() + 0.5, bonfie.method_23318(), var3.method_10260() + 0.5)));
            if (var4 <= 12) {
               say(bonfie, player, "bonfie.help_service.rubie_home_here");
               bonfie.requestAction("nod_smile");
            } else {
               say(bonfie, player, class_2561.method_43469("bonfie.help.rubie_home", new Object[]{class_2561.method_43471(directionKey(bonfie, var3)), var4}));
               bonfie.requestAction("wave");
            }
         } else {
            say(bonfie, player, "bonfie.help_service.rubie_home_none");
            bonfie.requestAction("refuse");
         }
      }
   }

   private static void disassemble(GirlEntity bonfie, class_3222 player) {
      boolean var2 = !(bonfie instanceof xY);
      boolean var3 = asGirl(bonfie, CompanionVariant.CHIKU) != null;
      if (var2 || var3) {
         class_1799 var4 = player.method_6047();
         if (var4.method_7960()) {
            say(bonfie, player, "bonfie.help_service.8");
            bonfie.requestAction("refuse");
         } else if (var4.method_7963() && var4.method_7919() > 0) {
            say(bonfie, player, "bonfie.help_service.9");
            bonfie.requestAction("refuse");
         } else if (var4.method_7942()) {
            say(bonfie, player, "bonfie.help_service.10");
            bonfie.requestAction("refuse");
         } else {
            class_3218 var5 = player.method_51469();
            class_3955 var6 = null;

            for (class_3955 var8 : var5.method_8433().method_30027(class_3956.field_17545)) {
               class_1799 var9 = var8.method_8110(var5.method_30349());
               if (var9.method_31574(var4.method_7909())
                  && var9.method_7947() >= 1
                  && var9.method_7947() <= var4.method_7947()
                  && !var8.method_8117().isEmpty()) {
                  var6 = var8;
                  break;
               }
            }

            if (var6 == null) {
               say(bonfie, player, "bonfie.help_service.11");
               bonfie.requestAction("refuse");
            } else {
               int var13 = var6.method_8110(var5.method_30349()).method_7947();
               var4.method_7934(var13);
               int var14 = 0;

               for (class_1856 var10 : var6.method_8117()) {
                  class_1799[] var11 = var10.method_8105();
                  if (var11.length != 0) {
                     class_1799 var12 = var11[0].method_7972();
                     var12.method_7939(1);
                     player.method_31548().method_7398(var12);
                     var14++;
                  }
               }

               bonfie.requestAction("sort_items");
               String var16 = var14 % 10 == 1 && var14 % 100 != 11
                  ? "bonfie.help.disassembled_1"
                  : (var14 % 10 < 2 || var14 % 10 > 4 || var14 % 100 >= 10 && var14 % 100 < 20 ? "bonfie.help.disassembled_5" : "bonfie.help.disassembled_2");
               String var17 = var3 ? "bonfie.help_service.15" : "bonfie.help_service.16";
               say(bonfie, player, class_2561.method_43469(var16, new Object[]{var14, class_2561.method_43471(var17)}));
            }
         }
      }
   }

   public static void perform(GirlEntity bonfie, class_3222 player, byte action) {
      switch (action) {
         case 0:
            enchant(bonfie, player);
            break;
         case 1:
            repair(bonfie, player);
            break;
         case 2:
            buff(bonfie, player);
            break;
         case 3:
            heal(bonfie, player);
            break;
         case 4:
            crafting(bonfie, player);
            break;
         case 5:
            giveAreaMap(bonfie, player);
            break;
         case 6:
            giveHomeCompass(bonfie, player);
            break;
         case 7:
            lightCampfire(bonfie, player);
            break;
         case 8:
            drainWater(bonfie, player);
            break;
         case 9:
            openEnderChest(bonfie, player);
            break;
         case 10:
            giveMusicDisc(bonfie, player);
            break;
         case 11:
            smeltOres(bonfie, player);
            break;
         case 12:
            feedPlayer(bonfie, player);
            break;
         case 13:
            disassemble(bonfie, player);
            break;
         case 14:
            collectXp(bonfie, player);
            break;
         case 15:
            repairAll(bonfie, player);
            break;
         case 16:
            scent(bonfie, player);
            break;
         case 17:
            trophies(bonfie, player);
            break;
         case 18:
            homeWay(bonfie, player);
            break;
         case 19:
            larder(bonfie, player);
            break;
         case 20:
            goldieVeil(bonfie, player);
            break;
         case 21:
            goldieApples(bonfie, player);
            break;
         case 22:
            xY var5 = asGirl(bonfie, CompanionVariant.MALO);
            if (var5 != null) {
               yb.maloPhoto(var5, player);
            }
            break;
         case 23:
            xY var4 = asGirl(bonfie, CompanionVariant.RENAMON);
            if (var4 != null) {
               yb.renamonAgility(var4, player);
            }
            break;
         case 24:
            xY var3 = asGirl(bonfie, CompanionVariant.MIKO);
            if (var3 != null) {
               yb.mikoTenko(var3, player);
            }
      }
   }

   private static void lightCampfire(GirlEntity bonfie, class_3222 player) {
      if (bonfie.method_37908() instanceof class_3218 var2) {
         class_2338 var4 = findCampfireSpot(bonfie);
         if (var4 == null) {
            say(bonfie, player, "bonfie.help_service.41");
            bonfie.requestAction("refuse");
         } else {
            var2.method_8501(var4, class_2246.field_17350.method_9564());
            var2.method_8396(null, var4, class_3417.field_15013, class_3419.field_15245, 1.0F, 1.0F);
            bonfie.requestAction("warm_hands");
            say(bonfie, player, "bonfie.help_service.42");
            Gr.lit(bonfie, player, var4);
         }
      }
   }

   private static class_2338 findCampfireSpot(GirlEntity bonfie) {
      class_2338 var1 = bonfie.method_24515();
      class_2338[] var2 = new class_2338[]{var1, var1.method_10095(), var1.method_10072(), var1.method_10078(), var1.method_10067()};

      for (class_2338 var6 : var2) {
         class_2680 var7 = bonfie.method_37908().method_8320(var6);
         class_2680 var8 = bonfie.method_37908().method_8320(var6.method_10074());
         boolean var9 = (var7.method_26215() || var7.method_45474()) && var8.method_26206(bonfie.method_37908(), var6.method_10074(), class_2350.field_11036);
         if (var9 && !var6.equals(var1)) {
            return var6;
         }
      }

      class_2680 var10 = bonfie.method_37908().method_8320(var1);
      class_2680 var11 = bonfie.method_37908().method_8320(var1.method_10074());
      return (var10.method_26215() || var10.method_45474()) && var11.method_26206(bonfie.method_37908(), var1.method_10074(), class_2350.field_11036)
         ? var1
         : null;
   }

   private static class_1799 findAreaMap(class_3222 player, class_3218 world, int x, int z) {
      for (int var4 = 0; var4 < player.method_31548().method_5439(); var4++) {
         class_1799 var5 = player.method_31548().method_5438(var4);
         if (var5.method_31574(class_1802.field_8204)) {
            class_22 var6 = class_1806.method_8001(var5, world);
            if (var6 != null
               && var6.field_119 == 1
               && var6.field_118.equals(world.method_27983())
               && x >= var6.field_116 - 128
               && x < var6.field_116 + 128
               && z >= var6.field_115 - 128
               && z < var6.field_115 + 128) {
               return var5;
            }
         }
      }

      return class_1799.field_8037;
   }

   private BB() {
   }

   private static void trophies(GirlEntity bonfie, class_3222 player) {
      if (asGirl(bonfie, CompanionVariant.LUCIA) != null) {
         tm var2 = bonfie.getBonfieInventory();
         int var3 = 0;

         for (int var4 = 0; var4 < var2.method_5439(); var4++) {
            class_1799 var5 = var2.method_5438(var4);
            if (!var5.method_7960() && HUNT_LOOT.contains(var5.method_7909())) {
               var3 += var5.method_7947();
               player.method_31548().method_7398(var5.method_7972());
               var2.method_5447(var4, class_1799.field_8037);
            }
         }

         if (var3 == 0) {
            say(bonfie, player, "bonfie.help_service.lucia_trophies_none");
            bonfie.requestAction("refuse");
         } else {
            var2.method_5431();
            say(bonfie, player, class_2561.method_43469("bonfie.help.lucia_trophies", new Object[]{var3}));
            bonfie.requestAction("gift_soft");
         }
      }
   }

   private static void giveAreaMap(GirlEntity bonfie, class_3222 player) {
      if (bonfie.method_37908() instanceof class_3218 var2) {
         int var8 = bonfie.method_24515().method_10263();
         int var4 = bonfie.method_24515().method_10260();
         class_1799 var5 = findAreaMap(player, var2, var8, var4);
         boolean var6 = var5.method_7960();
         if (var6) {
            var5 = class_1806.method_8005(var2, var8, var4, (byte)1, true, false);
         }

         class_1806.method_8002(var2, var5);
         String var7 = var2.method_23753(bonfie.method_24515())
            .method_40230()
            .map(k -> k.method_29177().method_12832().replace('_', ' '))
            .orElse("bonfie.help_service.38");
         if (var6) {
            var5.method_7977(class_2561.method_43469("bonfie.help.map_name", new Object[]{var7}));
         }

         say(bonfie, player, class_2561.method_43469("bonfie.help.map_given", new Object[]{var7}));
         if (var6 && !player.method_31548().method_7394(var5)) {
            player.method_7328(var5, false);
         }

         bonfie.requestAction("nod_smile");
      }
   }

   private static void goldieApples(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.GOLDIE);
      if (var2 != null) {
         if (!bonfie.isApplesReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.goldie_apples_cooldown", new Object[]{bonfie.applesMinutesLeft()}));
         } else {
            bonfie.startApplesCooldown(24000);
            player.method_31548().method_7398(new class_1799(class_1802.field_8463, 3));
            say(bonfie, player, class_2561.method_43469("bonfie.help.goldie_apples", new Object[]{3}));
            bonfie.requestAction("gift_soft");
            bonfie.method_5783(Hn.GIFT, 1.0F, 1.0F);
         }
      }
   }

   private static void giveMusicDisc(GirlEntity bonfie, class_3222 player) {
      if (asGirl(bonfie, CompanionVariant.FRENNI) != null) {
         if (!bonfie.isMusicReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.music_cooldown", new Object[]{bonfie.musicSecondsLeft()}));
         } else {
            class_1799 var2 = new class_1799(MUSIC_DISCS[bonfie.method_6051().method_43048(MUSIC_DISCS.length)]);
            say(bonfie, player, "bonfie.help_service.5");
            if (!player.method_31548().method_7394(var2)) {
               player.method_7328(var2, false);
            }

            bonfie.startMusicCooldown(3600);
            bonfie.requestAction("nod_smile");
         }
      }
   }

   private static void giveHomeCompass(GirlEntity bonfie, class_3222 player) {
      class_2338 var2 = bonfie.getHomePos().orElse(bonfie.method_24515());
      class_1799 var3 = findHomeCompass(player);
      boolean var4 = var3.method_7960();
      if (var4) {
         var3 = new class_1799(class_1802.field_8251);
      }

      class_2487 var5 = var3.method_7948();
      var5.method_10556("BonfieHomeCompass", true);
      var5.method_10556("LodestoneTracked", false);
      var5.method_10582("LodestoneDimension", bonfie.method_37908().method_27983().method_29177().toString());
      var5.method_10566("LodestonePos", class_2512.method_10692(var2));
      var3.method_7977(class_2561.method_43471("bonfie.help_service.39"));
      say(bonfie, player, "bonfie.help_service.40");
      if (var4 && !player.method_31548().method_7394(var3)) {
         player.method_7328(var3, false);
      }

      bonfie.requestAction("nod_smile");
   }

   private static void say(GirlEntity bonfie, class_3222 player, class_2561 text) {
      if (bonfie.isChatEnabled()) {
         bonfie.startTalking(text);
         player.method_7353(bonfie.chatLine(text), false);
      }
   }

   private static void enchant(GirlEntity bonfie, class_3222 player) {
      class_1799 var2 = player.method_6047();
      if (var2.method_7960()) {
         say(bonfie, player, "bonfie.help_service.17");
         bonfie.requestAction("refuse");
      } else if (var2.method_7942()) {
         say(bonfie, player, "bonfie.help_service.18");
         bonfie.requestAction("refuse");
      } else {
         List var3 = applicableEnchantments(var2);
         if (var3.isEmpty()) {
            say(bonfie, player, "bonfie.help_service.19");
            bonfie.requestAction("refuse");
         } else {
            bonfie.requestAction("think_pose");
            say(bonfie, player, "bonfie.help_service.20");
            class_5819 var4 = bonfie.method_6051();
            int var5 = var4.method_43048(100);
            int var6;
            byte var7;
            boolean var8;
            String var9;
            if (bonfie.enchantBoosted()) {
               if (var5 < 15) {
                  var6 = 2 + var4.method_43048(2);
                  var7 = 1;
                  var8 = false;
                  var9 = "bonfie.help_service.21";
               } else if (var5 < 55) {
                  var6 = 3 + var4.method_43048(2);
                  var7 = 2;
                  var8 = true;
                  var9 = "bonfie.help_service.22";
               } else {
                  var6 = 4 + var4.method_43048(2);
                  var7 = 2;
                  var8 = true;
                  var9 = "bonfie.help_service.23";
               }
            } else if (var5 < 40) {
               var6 = 1 + var4.method_43048(2);
               var7 = 0;
               var8 = false;
               var9 = "bonfie.help_service.24";
            } else if (var5 < 60) {
               var6 = 2 + var4.method_43048(2);
               var7 = 1;
               var8 = false;
               var9 = "bonfie.help_service.25";
            } else if (var5 < 70) {
               var6 = 3 + var4.method_43048(3);
               var7 = 2;
               var8 = true;
               var9 = "bonfie.help_service.26";
            } else {
               var6 = 1 + var4.method_43048(2);
               var7 = 0;
               var8 = false;
               var9 = "bonfie.help_service.27";
            }

            var6 = Math.min(var6, 5);
            ArrayList var10 = new ArrayList(var3);
            if (!var8) {
               var10.removeIf(class_1887::method_8193);
            }

            if (var10.isEmpty()) {
               var10 = new ArrayList(var3);
            }

            ArrayList var11 = new ArrayList();

            while (var11.size() < var6 && !var10.isEmpty()) {
               class_1887 var12 = (class_1887)var10.remove(var4.method_43048(var10.size()));
               boolean var13 = false;
               Iterator var14 = var11.iterator();

               while (true) {
                  if (var14.hasNext()) {
                     class_1887 var15 = (class_1887)var14.next();
                     if (var12.method_8188(var15)) {
                        continue;
                     }

                     var13 = true;
                  }

                  if (!var13) {
                     var11.add(var12);
                  }
                  break;
               }
            }

            if (var11.isEmpty()) {
               var11.add((class_1887)var3.get(var4.method_43048(var3.size())));
            }

            for (class_1887 var18 : var11) {
               int var19 = switch (var7) {
                  case 1 -> 1 + var4.method_43048(var18.method_8183());
                  case 2 -> var18.method_8183();
                  default -> 1;
               };
               var2.method_7978(var18, var19);
            }

            say(bonfie, player, class_2561.method_43469("bonfie.help.enchanted", new Object[]{var11.size(), class_2561.method_43471(var9)}));
         }
      }
   }

   private static void openEnderChest(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.FRENNI);
      if (var2 != null && var2.hasEnderChest()) {
         say(bonfie, player, "bonfie.help_service.3");
         bonfie.requestAction("nod_smile");
         class_747 var3 = new class_747(
            (syncId, inv, p) -> class_1707.method_19245(syncId, inv, player.method_7274()), class_2561.method_43471("bonfie.help_service.4")
         );
         player.method_17355(var3);
      } else {
         say(bonfie, player, "bonfie.help_service.2");
         bonfie.requestAction("refuse");
      }
   }

   private static void scent(GirlEntity bonfie, class_3222 player) {
      if (asGirl(bonfie, CompanionVariant.LUCIA) != null) {
         class_238 var2 = bonfie.method_5829().method_1009(48.0, 16.0, 48.0);
         List var3 = bonfie.method_37908().method_8390(class_1309.class, var2, e -> e.method_5805() && e.method_5999() && e instanceof class_1569);
         if (var3.isEmpty()) {
            say(bonfie, player, "bonfie.help_service.lucia_scent_none");
            bonfie.requestAction("nod_smile");
         } else {
            class_1309 var4 = (class_1309)var3.get(0);
            double var5 = bonfie.method_5858(var4);

            for (class_1309 var8 : var3) {
               double var9 = bonfie.method_5858(var8);
               if (var9 < var5) {
                  var5 = var9;
                  var4 = var8;
               }
            }

            int var11 = (int)Math.round(Math.sqrt(var5));
            say(
               bonfie,
               player,
               class_2561.method_43469(
                  "bonfie.help.lucia_scent",
                  new Object[]{var3.size(), var4.method_5864().method_5897(), class_2561.method_43471(directionKey(bonfie, var4)), var11}
               )
            );
            bonfie.requestAction("fexa_ear_flick");
         }
      }
   }

   private static void smeltOres(GirlEntity bonfie, class_3222 player) {
      if (asGirl(bonfie, CompanionVariant.FEXA) != null) {
         if (!bonfie.isOreSmeltReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.smelt_cooldown", new Object[]{bonfie.oreSmeltSecondsLeft()}));
         } else {
            class_1661 var2 = player.method_31548();
            int var3 = 64;
            int var4 = 0;

            for (int var5 = 0; var5 < var2.method_5439() && var3 > 0; var5++) {
               class_1799 var6 = var2.method_5438(var5);
               class_1792 var7 = SMELT_MAP.get(var6.method_7909());
               if (var7 != null && !var6.method_7960()) {
                  int var8 = Math.min(var3, var6.method_7947());
                  var6.method_7934(var8);
                  var2.method_7398(new class_1799(var7, var8));
                  var3 -= var8;
                  var4 += var8;
               }
            }

            if (var4 == 0) {
               say(bonfie, player, "bonfie.help_service.6");
               bonfie.requestAction("refuse");
            } else {
               say(bonfie, player, class_2561.method_43469("bonfie.help.smelt_done", new Object[]{var4}));
               bonfie.startOreSmeltCooldown(8400);
               bonfie.requestAction("nod_smile");
            }
         }
      }
   }

   private static void feedPlayer(GirlEntity bonfie, class_3222 player) {
      if (asGirl(bonfie, CompanionVariant.CHIKU) != null) {
         if (!bonfie.isFeedReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.feed_cooldown", new Object[]{bonfie.feedSecondsLeft()}));
         } else {
            player.method_7344().method_7580(20);
            player.method_7344().method_7581(20.0F);
            player.method_6092(new class_1293(class_1294.field_5922, 6000, 0, false, false, true));
            say(bonfie, player, "bonfie.help_service.7");
            bonfie.startFeedCooldown(12000);
            bonfie.requestAction("feed_pet");
            bonfie.playGiggleSound();
         }
      }
   }

   private static void larder(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.RUBIE);
      if (var2 != null) {
         tm var3 = bonfie.getBonfieInventory();
         int var4 = 0;

         for (int var5 = 0; var5 < var3.method_5439(); var5++) {
            class_1799 var6 = var3.method_5438(var5);
            if (!var6.method_7960() && var6.method_19267()) {
               var4 += var6.method_7947();
               player.method_31548().method_7398(var6.method_7972());
               var3.method_5447(var5, class_1799.field_8037);
            }
         }

         if (var4 == 0) {
            say(bonfie, player, "bonfie.help_service.rubie_larder_none");
            bonfie.requestAction("refuse");
         } else {
            var3.method_5431();
            say(bonfie, player, class_2561.method_43469("bonfie.help.rubie_larder", new Object[]{var4}));
            bonfie.requestAction("gift_soft");
         }
      }
   }

   private static void repairAll(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.MARIE);
      if (var2 != null) {
         if (!var2.hasAnvil()) {
            say(bonfie, player, "bonfie.help_service.44");
            bonfie.requestAction("refuse");
         } else if (!bonfie.isRepairReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.repair_cooldown", new Object[]{bonfie.repairSecondsLeft()}));
         } else {
            float var3 = var2.hasGrindstone() ? 0.45F : 0.3F;
            class_1661 var4 = player.method_31548();
            int var5 = 0;

            for (int var6 = 0; var6 < var4.method_5439(); var6++) {
               class_1799 var7 = var4.method_5438(var6);
               if (!var7.method_7960() && var7.method_7963() && var7.method_7919() > 0) {
                  int var8 = Math.max(1, Math.round(var7.method_7936() * var3));
                  var7.method_7974(Math.max(0, var7.method_7919() - var8));
                  var5++;
               }
            }

            if (var5 == 0) {
               say(bonfie, player, "bonfie.help_service.45");
            } else {
               bonfie.startRepairCooldown(14400);
               bonfie.requestAction("nod_smile");
               say(bonfie, player, class_2561.method_43469("bonfie.help.repaired_all", new Object[]{var5}));
            }
         }
      }
   }

   private static void drainWater(GirlEntity bonfie, class_3222 player) {
      if (!bonfie.isWaterReady()) {
         say(bonfie, player, class_2561.method_43469("bonfie.help.water_cooldown", new Object[]{bonfie.waterSecondsLeft()}));
      } else {
         say(bonfie, player, "bonfie.help_service.43");
         class_1799 var2 = new class_1799(class_1802.field_8705);
         if (!player.method_31548().method_7394(var2)) {
            player.method_7328(var2, false);
         }

         bonfie.startWaterCooldown(1200);
         bonfie.requestAction("nod_smile");
      }
   }

   public static void convert(GirlEntity bonfie, class_3222 player, int recipeIndex) {
      if (recipeIndex >= 0 && recipeIndex < CONVERSIONS.length) {
         BA var3 = CONVERSIONS[recipeIndex];
         class_1661 var4 = player.method_31548();
         int var5 = 0;

         for (int var6 = 0; var6 < var4.method_5439(); var6++) {
            class_1799 var7 = var4.method_5438(var6);
            if (var7.method_31574(var3.input())) {
               var5 += var7.method_7947();
            }
         }

         if (var5 < var3.inputCount()) {
            say(
               bonfie, player, class_2561.method_43469("bonfie.help.convert_lack", new Object[]{var3.inputCount(), new class_1799(var3.input()).method_7964()})
            );
            bonfie.requestAction("refuse");
         } else {
            int var10 = var3.inputCount();

            for (int var11 = 0; var11 < var4.method_5439() && var10 > 0; var11++) {
               class_1799 var8 = var4.method_5438(var11);
               if (var8.method_31574(var3.input())) {
                  int var9 = Math.min(var10, var8.method_7947());
                  var8.method_7934(var9);
                  var10 -= var9;
               }
            }

            var4.method_7398(new class_1799(var3.output(), var3.outputCount()));
            bonfie.requestAction("nod_smile");
            say(
               bonfie,
               player,
               class_2561.method_43469(
                  "bonfie.help.converted",
                  new Object[]{var3.inputCount(), new class_1799(var3.input()).method_7964(), var3.outputCount(), new class_1799(var3.output()).method_7964()}
               )
            );
         }
      }
   }

   private static String directionKey(GirlEntity bonfie, class_1297 target) {
      double var2 = target.method_23317() - bonfie.method_23317();
      double var4 = target.method_23321() - bonfie.method_23321();
      double var6 = Math.toDegrees(Math.atan2(var4, var2));
      int var8 = (int)Math.floor((var6 + 360.0 + 22.5) % 360.0 / 45.0);
      String[] var9 = new String[]{
         "bonfie.direction.east",
         "bonfie.direction.southeast",
         "bonfie.direction.south",
         "bonfie.direction.southwest",
         "bonfie.direction.west",
         "bonfie.direction.northwest",
         "bonfie.direction.north",
         "bonfie.direction.northeast"
      };
      return var9[var8 % var9.length];
   }

   private static void say(GirlEntity bonfie, class_3222 player, String key) {
      say(bonfie, player, class_2561.method_43471(bonfie.restyleHelpLine(key)));
   }

   private static xY asGirl(GirlEntity bonfie, CompanionVariant variant) {
      return bonfie instanceof xY var2 && var2.getVariant() == variant ? var2 : null;
   }

   private static void crafting(GirlEntity bonfie, class_3222 player) {
      say(bonfie, player, "bonfie.help_service.36");
      class_747 var2 = new class_747(
         (syncId, inv, p) -> new BC(syncId, inv, class_3914.method_17392(bonfie.method_37908(), bonfie.method_24515())),
         class_2561.method_43471("bonfie.help_service.37")
      );
      player.method_17355(var2);
   }

   private static void repair(GirlEntity bonfie, class_3222 player) {
      class_1799 var2 = player.method_6047();
      if (var2.method_7960() || !var2.method_7963()) {
         say(bonfie, player, "bonfie.help_service.28");
         bonfie.requestAction("refuse");
      } else if (!bonfie.isRepairReady()) {
         say(bonfie, player, class_2561.method_43469("bonfie.help.repair_cooldown", new Object[]{bonfie.repairSecondsLeft()}));
      } else if (var2.method_7919() <= 0) {
         say(bonfie, player, "bonfie.help_service.29");
      } else {
         class_5819 var3 = bonfie.method_6051();
         int var4 = var3.method_43048(100);
         float var5;
         if (bonfie.repairBoosted()) {
            say(bonfie, player, "bonfie.help_service.30");
            var5 = var4 < 25 ? 0.4F : (var4 < 60 ? 0.7F : 1.0F);
         } else {
            say(bonfie, player, "bonfie.help_service.31");
            var5 = var4 < 40 ? 0.1F : (var4 < 70 ? 0.3F : (var4 < 85 ? 0.6F : 0.1F));
         }

         int var6 = Math.max(1, Math.round(var2.method_7936() * var5));
         var2.method_7974(Math.max(0, var2.method_7919() - var6));
         bonfie.startRepairCooldown(1200);
         bonfie.requestAction("nod_smile");
         say(
            bonfie,
            player,
            var5 >= 1.0F
               ? class_2561.method_43471("bonfie.help_service.32")
               : class_2561.method_43469("bonfie.help.repaired_partly", new Object[]{Math.round(var5 * 100.0F)})
         );
      }
   }

   private static String directionKey(GirlEntity bonfie, class_2338 target) {
      double var2 = target.method_10263() + 0.5 - bonfie.method_23317();
      double var4 = target.method_10260() + 0.5 - bonfie.method_23321();
      double var6 = Math.toDegrees(Math.atan2(var4, var2));
      int var8 = (int)Math.floor((var6 + 360.0 + 22.5) % 360.0 / 45.0);
      String[] var9 = new String[]{
         "bonfie.direction.east",
         "bonfie.direction.southeast",
         "bonfie.direction.south",
         "bonfie.direction.southwest",
         "bonfie.direction.west",
         "bonfie.direction.northwest",
         "bonfie.direction.north",
         "bonfie.direction.northeast"
      };
      return var9[var8 % var9.length];
   }

   private static void goldieVeil(GirlEntity bonfie, class_3222 player) {
      xY var2 = asGirl(bonfie, CompanionVariant.GOLDIE);
      if (var2 != null) {
         if (!bonfie.isVeilReady()) {
            say(bonfie, player, class_2561.method_43469("bonfie.help.goldie_veil_cooldown", new Object[]{bonfie.veilSecondsLeft()}));
         } else {
            bonfie.startVeilCooldown(12000);
            player.method_6092(new class_1293(class_1294.field_5905, 6000, 0, false, true, false));
            player.method_6092(new class_1293(class_1294.field_5906, 6000, 0, false, true, false));
            say(bonfie, player, "bonfie.help.goldie_veil");
            bonfie.requestAction("nod_smile");
         }
      }
   }
}
