package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1451;
import net.minecraft.class_1493;
import net.minecraft.class_1534;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_1972;
import net.minecraft.class_2244;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2362;
import net.minecraft.class_238;
import net.minecraft.class_2387;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_3218;
import net.minecraft.class_3922;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_6908;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.BI;
import ru.bonfiemod.obf.BL;
import ru.bonfiemod.obf.KO;
import ru.bonfiemod.obf.KP;
import ru.bonfiemod.obf.KV;
import ru.bonfiemod.obf.KW;
import ru.bonfiemod.obf.KX;

public final class KY {
   public static final int FURNISH_RADIUS = 10;
   public static final int VILLAGE_VILLAGERS = 2;
   public static final int RIDE_MUSIC_TICKS = 1200;
   public static final double VILLAGE_RADIUS = 24.0;
   public static final int NEARBY_RADIUS = 8;

   static <T extends class_1321> boolean tamedNear(class_1937 world, class_2338 at, Class<T> type) {
      return !world.method_8390(type, new class_238(at).method_1014(8.0), t -> t.method_5805() && t.method_6181()).isEmpty();
   }

   public static KW layoutHome(MinecraftServer server, UUID owner) {
      if (server != null && owner != null) {
         BI var2 = BL.get(server).layoutOf(owner);
         if (var2.isSet() && var2.center() != null) {
            for (class_3218 var4 : server.method_3738()) {
               if (var2.isInWorld(var4.method_27983())) {
                  return new KW(var2.center(), var4);
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static int metCount(List<KV> list) {
      int var1 = 0;

      for (KV var3 : list) {
         if (var3.met()) {
            var1++;
         }
      }

      return var1;
   }

   public static List<KV> conditions(KP w, KX p) {
      ArrayList<KV> var2 = new ArrayList();
      switch (w.target()) {
         case NONE:
            boolean var9 = p.owner() != null && countInInventory(p.owner(), w.item()) > 0;
            var2.add(new KV(class_2561.method_43469("bonfie.quest.cond.item_have", new Object[]{itemName(w.item())}), var9 || p.delivered()));
            var2.add(new KV(class_2561.method_43471("bonfie.quest.cond.item_give"), p.delivered()));
            break;
         case FURNISH:
            furnish(p, var2);
            break;
         case RIDE_MUSIC:
            var2.add(
               new KV(
                  class_2561.method_43469("bonfie.quest.cond.ride", new Object[]{Math.min(1200, p.rideTicks()) / 20, 60}),
                  p.rideTicks() >= 1200 || p.delivered()
               )
            );
            break;
         case BOSS:
            var2.add(
               new KV(
                  class_2561.method_43469("bonfie.quest.cond.boss", new Object[]{w.boss() == null ? class_2561.method_43470("?") : w.boss().method_5897()}),
                  p.delivered()
               )
            );
            break;
         default:
            List var3 = null;

            for (class_1297 var7 : new class_1297[]{p.owner(), p.girl()}) {
               if (var7 != null && var7.method_37908() != null) {
                  List<KV> var8 = place(w, var7, var7 == p.owner());
                  if (var3 == null || metCount(var8) > metCount(var3)) {
                     var3 = var8;
                  }
               }
            }

            if (var3 == null) {
               var3 = place(w, null, true);
            }

            if (p.delivered()) {
               for (KV var11 : (Iterable<KV>)(var3)) {
                  var2.add(new KV(var11.label(), true));
               }
            } else {
               var2.addAll(var3);
            }
      }

      return var2;
   }

   public static boolean takeOne(class_1657 player, class_1792 item) {
      if (player.method_31549().field_7477) {
         return countInInventory(player, item) > 0;
      } else {
         for (int var2 = 0; var2 < player.method_31548().method_5439(); var2++) {
            class_1799 var3 = player.method_31548().method_5438(var2);
            if (var3.method_31574(item)) {
               var3.method_7934(1);
               player.method_31548().method_5431();
               return true;
            }
         }

         return false;
      }
   }

   static void furnish(KX p, List<KV> out) {
      boolean var2 = p.home() != null && p.homeWorld() != null || p.layoutHome() != null && p.layoutWorld() != null;
      out.add(new KV(class_2561.method_43471("bonfie.quest.cond.home"), var2 || p.delivered()));
      int[] var3 = furnishAt(p.homeWorld(), p.home());
      int[] var4 = furnishAt(p.layoutWorld(), p.layoutHome());
      int var5 = Math.max(var3[0], var4[0]);
      int var6 = Math.max(var3[1], var4[1]);
      int var7 = Math.max(var3[2], var4[2]);
      int var8 = Math.max(var3[3], var4[3]);
      boolean var9 = p.delivered();
      out.add(count("bonfie.quest.cond.beds", var5, 2, var9));
      out.add(count("bonfie.quest.cond.paintings", var6, 2, var9));
      out.add(count("bonfie.quest.cond.pots", var7, 1, var9));
      out.add(count("bonfie.quest.cond.jukebox", var8, 1, var9));
   }

   public static class_2561 dimensionName(class_5321<class_1937> dim) {
      if (dim == null) {
         return class_2561.method_43470("?");
      } else {
         String var1 = "bonfie.quest.dim." + (dim.method_29177().method_12832());
         return class_2561.method_43471(var1);
      }
   }

   public static int percent(List<KV> list) {
      return list.isEmpty() ? 0 : metCount(list) * 100 / list.size();
   }

   public static int countInInventory(class_1657 player, class_1792 item) {
      if (item == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < player.method_31548().method_5439(); var3++) {
            if (player.method_31548().method_5438(var3).method_31574(item)) {
               var2 += player.method_31548().method_5438(var3).method_7947();
            }
         }

         return var2;
      }
   }

   public static class_2561 goal(KP w) {
      return switch (w.target()) {
         case NONE -> class_2561.method_43469("bonfie.quest.goal.bring", new Object[]{itemName(w.item())});
         case BIOME -> class_2561.method_43469("bonfie.quest.goal.biome", new Object[]{biomeName(w)});
         case VILLAGE -> class_2561.method_43471("bonfie.quest.goal.village");
         case DIMENSION -> class_2561.method_43469("bonfie.quest.goal.dimension", new Object[]{dimensionName(w.dimension())});
         case HIGH -> class_2561.method_43469("bonfie.quest.goal.high", new Object[]{200});
         case DEEP -> class_2561.method_43469("bonfie.quest.goal.deep", new Object[]{-40});
         case RAIN -> class_2561.method_43471("bonfie.quest.goal.rain");
         case CAMPFIRE -> class_2561.method_43471("bonfie.quest.goal.campfire");
         case PET_DOG -> class_2561.method_43471("bonfie.quest.goal.pet_dog");
         case PET_CAT -> class_2561.method_43471("bonfie.quest.goal.pet_cat");
         case FURNISH -> class_2561.method_43471("bonfie.quest.goal.furnish");
         case RIDE_MUSIC -> class_2561.method_43471("bonfie.quest.goal.ride");
         case BOSS -> class_2561.method_43469("bonfie.quest.goal.boss", new Object[]{w.boss() == null ? class_2561.method_43470("?") : w.boss().method_5897()});
      };
   }

   public static class_2561 itemName(class_1792 item) {
      return (class_2561)(item == null ? class_2561.method_43470("?") : item.method_7848());
   }

   static int[] furnishAt(class_1937 world, class_2338 at) {
      int[] var2 = new int[4];
      if (world != null && at != null && world.method_22340(at)) {
         for (class_2338 var4 : class_2338.method_10097(at.method_10069(-10, -4, -10), at.method_10069(10, 5, 10))) {
            class_2680 var5 = world.method_8320(var4);
            class_2248 var6 = var5.method_26204();
            if (var6 instanceof class_2244) {
               if (var5.method_11654(class_2244.field_9967) == class_2742.field_12560) {
                  var2[0]++;
               }
            } else if (var6 instanceof class_2387) {
               var2[3]++;
            } else if (var6 instanceof class_2362 var7 && var7.method_16231() != class_2246.field_10124) {
               var2[2]++;
            }
         }

         var2[1] = world.method_8390(class_1534.class, new class_238(at).method_1014(11.0), class_1297::method_5805).size();
         return var2;
      } else {
         return var2;
      }
   }

   KY() {
   }

   public static boolean matchesBiome(KP wish, class_6880<class_1959> biome) {
      class_5321<net.minecraft.class_1959> var2 = wish.biome();
      if (var2 == null || biome == null) {
         return false;
      } else if (biome.method_40225(var2)) {
         return true;
      } else if (var2.equals(class_1972.field_9412)) {
         return biome.method_40225(class_1972.field_35112);
      } else if (var2.equals(class_1972.field_9409)) {
         return biome.method_40220(class_6908.field_36517);
      } else if (var2.equals(class_1972.field_9420)) {
         return biome.method_40220(class_6908.field_36515);
      } else if (var2.equals(class_1972.field_9417)) {
         return biome.method_40220(class_6908.field_36516);
      } else if (var2.equals(class_1972.field_9415)) {
         return biome.method_40220(class_6908.field_36513);
      } else if (var2.equals(class_1972.field_9449)) {
         return biome.method_40220(class_6908.field_37392);
      } else if (var2.equals(class_1972.field_9451)) {
         return biome.method_40225(class_1972.field_9455);
      } else if (var2.equals(class_1972.field_9471)) {
         return biome.method_40225(class_1972.field_38748);
      } else if (var2.equals(class_1972.field_9442)) {
         return biome.method_40225(class_1972.field_9447) || biome.method_40225(class_1972.field_9465) || biome.method_40225(class_1972.field_9457);
      } else {
         return var2.equals(class_1972.field_35119) ? biome.method_40225(class_1972.field_35113) : false;
      }
   }

   public static class_2561 biomeName(KP kP) {
        if (kP.biome() == null) {
            return class_2561.method_43470((String)"?");
        }
        String callSite = ("biome." + ((String)kP.biome().method_29177().method_12836()) + "." + (kP.biome().method_29177().method_12832()));
        return class_2561.method_43471((String)((Object)callSite));
    }

   static boolean campfireNear(class_1937 world, class_2338 at) {
      for (class_2338 var3 : class_2338.method_10097(at.method_10069(-8, -3, -8), at.method_10069(8, 3, 8))) {
         class_2680 var4 = world.method_8320(var3);
         if (var4.method_26204() instanceof class_3922 && (Boolean)var4.method_11654(class_3922.field_17352)) {
            return true;
         }
      }

      return false;
   }

   static List<KV> place(KP w, class_1297 at, boolean isPlayer) {
      ArrayList<KV> var3 = new ArrayList();
      class_1937 var4 = at == null ? null : at.method_37908();
      class_2338 var5 = at == null ? class_2338.field_10980 : at.method_24515();
      String var6 = isPlayer ? "you" : "her";
      String var7 = "bonfie.quest.cond.biome." + (var6);
      String var8 = "bonfie.quest.cond.dimension." + (var6);
      switch (w.target()) {
         case BIOME:
            var3.add(new KV(class_2561.method_43469(var7, new Object[]{biomeName(w)}), var4 != null && matchesBiome(w, var4.method_23753(var5))));
            break;
         case VILLAGE:
            int var9 = var4 == null ? 0 : var4.method_8390(class_1646.class, new class_238(var5).method_1014(24.0), class_1309::method_5805).size();
            var3.add(new KV(class_2561.method_43469("bonfie.quest.cond.village", new Object[]{Math.min(var9, 2), 2}), var9 >= 2));
            break;
         case DIMENSION:
            var3.add(
               new KV(class_2561.method_43469(var8, new Object[]{dimensionName(w.dimension())}), var4 != null && var4.method_27983().equals(w.dimension()))
            );
            break;
         case HIGH:
            var3.add(
               new KV(
                  class_2561.method_43469("bonfie.quest.cond.high", new Object[]{200, at == null ? 0 : (int)at.method_23318()}),
                  at != null && at.method_23318() >= 200.0
               )
            );
            break;
         case DEEP:
            var3.add(
               new KV(
                  class_2561.method_43469("bonfie.quest.cond.deep", new Object[]{-40, at == null ? 0 : (int)at.method_23318()}),
                  at != null && at.method_23318() <= -40.0
               )
            );
            break;
         case RAIN:
            var3.add(new KV(class_2561.method_43471("bonfie.quest.cond.rain"), var4 != null && var4.method_8419()));
            var3.add(new KV(class_2561.method_43471("bonfie.quest.cond.sky"), var4 != null && var4.method_22348(var5)));
            break;
         case CAMPFIRE:
            var3.add(new KV(class_2561.method_43471("bonfie.quest.cond.night"), var4 != null && var4.method_23886()));
            var3.add(new KV(class_2561.method_43469("bonfie.quest.cond.campfire", new Object[]{8}), var4 != null && campfireNear(var4, var5)));
            break;
         case PET_DOG:
            var3.add(new KV(class_2561.method_43469("bonfie.quest.cond.pet_dog", new Object[]{8}), var4 != null && tamedNear(var4, var5, class_1493.class)));
            break;
         case PET_CAT:
            var3.add(new KV(class_2561.method_43469("bonfie.quest.cond.pet_cat", new Object[]{8}), var4 != null && tamedNear(var4, var5, class_1451.class)));
      }

      return var3;
   }

   public static boolean allMet(List<KV> list) {
      return !list.isEmpty() && metCount(list) == list.size();
   }

   static KV count(String key, int have, int need, boolean delivered) {
      int var4 = delivered ? need : Math.min(have, need);
      return new KV(class_2561.method_43469(key, new Object[]{var4, need}), delivered || have >= need);
   }
}
