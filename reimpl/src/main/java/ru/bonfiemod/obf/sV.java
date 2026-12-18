package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1293;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.Aa;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.sS;
import ru.bonfiemod.obf.sT;
import ru.bonfiemod.obf.sU;

public final class sV {
   static final int CHECK_INTERVAL = 20;
   static final Map<UUID, GirlEntity> PENDING = new HashMap<>();
   static final int CONTACTS_FOR_ENCHANTED = 6;
   static final int ENCHANTED_TICKS = 2400;
   static final class_3414[] CAVE_SOUNDS = new class_3414[]{
      (class_3414)class_3417.field_14564.comp_349(), (class_3414)class_3417.field_23792.comp_349(), (class_3414)class_3417.field_22459.comp_349()
   };
   static final int HACKED_TICKS = 3600;
   static final long NEGLECT_TICKS = 72000L;
   static final int CONTACT_WINDOW = 2400;
   public static final String HACK_APPROACH_ACTION = "bonfie_hack_approach";
   static final Map<UUID, ArrayDeque<Long>> CONTACTS = new HashMap<>();
   static final int CAVE_CHANCE = 10;

   static void startHackApproach(class_3222 player, GirlEntity girl) {
      if (girl.method_5805() && girl.method_6171(player) && girl.method_37908() == player.method_37908()) {
         PENDING.put(player.method_5667(), girl);
         girl.startContactApproach(player, "bonfie_hack_approach", 1.8);
      }
   }

   static String line(String string, String string2, class_3222 class_32222) {
        String string3 = switch (string2) {
            case "chiku", "fexa", "frenni", "marie", "elora", "rubie", "goldie", "lucia", "malo", "renamon", "roxy", "miko", "nile", "sammy", "poppi", "celestia", "ballora", "ffreddy", "ffoxy", "lolbit", "tangle", "ankha", "vilma", "eliza", "enni", "fluttershy", "rorre", "tsira", "ari", "siera" -> string2;
            default -> "bonfie";
        };
        return (((String)string) + (string3) + "." + (class_32222.method_6051().method_43048(3) + 1));
    }

   public static void recordPhysicalContact(class_3222 player, GirlEntity girl, boolean allowEnchanted) {
      long var3 = now(player.method_5682());
      sU var5 = sU.get(player.method_5682());
      sT var6 = var5.entry(player.method_5667(), var3);
      var6.lastContact = var3;
      var5.method_80();
      Aa.onContact(player, girl);
      if (allowEnchanted) {
         ArrayDeque<java.lang.Long> var7 = CONTACTS.computeIfAbsent(player.method_5667(), ignored -> new ArrayDeque<>());

         while (!var7.isEmpty() && var3 - var7.peekFirst() > 2400L) {
            var7.removeFirst();
         }

         var7.addLast(var3);
         if (var7.size() >= 6) {
            var7.clear();
            player.method_6092(new class_1293(sS.ENCHANTED, 2400, 0, false, false, true));
            girl.sayTo(player, "bonfie.enchanted.given");
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(sV::tick);
   }

   static void finishHack(class_3222 player, sT entry, long now) {
      entry.hackActive = false;
      entry.lastContact = now;
      sU.get(player.method_5682()).method_80();
      String var4 = line("bonfie.hacked.end.", entry.hacker, player);
      GirlEntity var5 = ownedGirlById(player, entry.hacker);
      if (var5 == null) {
         player.method_7353(class_2561.method_43471(var4), false);
      } else {
         var5.sayTo(player, var4);
      }
   }

   static void applyHack(class_3222 player, GirlEntity girl) {
      long var2 = now(player.method_5682());
      sU var4 = sU.get(player.method_5682());
      sT var5 = var4.entry(player.method_5667(), var2);
      var5.lastHack = var2;
      var5.hackActive = true;
      var5.hacker = girl.girlAssetId();
      var4.method_80();
      girl.sayTo(player, line("bonfie.hacked.start.", var5.hacker, player));
      player.method_6092(new class_1293(sS.HACKED, 3600, 0, false, false, true));
      Ev.sendHackedAppearance(player, girl.method_5628());
      playCaveAmbience(player, var5.hacker, 1);
   }

   static GirlEntity ownedGirlById(class_3222 player, String assetId) {
      Iterator var2 = player.method_51469()
         .method_8390(
            GirlEntity.class,
            player.method_5829().method_1014(96.0),
            candidate -> candidate.method_5805() && candidate.method_6171(player) && candidate.girlAssetId().equals(assetId)
         )
         .iterator();
      return var2.hasNext() ? (GirlEntity)var2.next() : null;
   }

   static void playCaveAmbience(class_3222 player, String hacker, int chance) {
      if ("goldie".equals(hacker)) {
         if (chance <= 1 || player.method_6051().method_43048(chance) == 0) {
            class_3414 var3 = CAVE_SOUNDS[player.method_6051().method_43048(CAVE_SOUNDS.length)];
            player.method_17356(var3, class_3419.field_15256, 0.9F, 0.82F + player.method_6051().method_43057() * 0.22F);
         }
      }
   }

   static void tick(MinecraftServer server) {
      PENDING.entrySet().removeIf(pending -> {
         class_3222 var2x = server.method_3760().method_14602(pending.getKey());
         return var2x == null || var2x.method_6059(sS.HACKED) || !pending.getValue().method_5805() || !pending.getValue().inContactSequence();
      });
      if (server.method_3780() % 20 == 0) {
         sU var1 = sU.get(server);
         long var2 = now(server);

         for (class_3222 var5 : server.method_3760().method_14571()) {
            sT var6 = var1.entry(var5.method_5667(), var2);
            boolean var7 = var5.method_6059(sS.HACKED);
            if (var6.hackActive && !var7) {
               finishHack(var5, var6, var2);
            } else if (var7) {
               var6.hackActive = true;
               playCaveAmbience(var5, var6.hacker, 10);
            }

            if (!var7
               && !PENDING.containsKey(var5.method_5667())
               && var2 - var6.lastContact >= 72000L
               && var2 - var6.lastHack >= 72000L
               && var5.method_6051().method_43048(120) == 0) {
               GirlEntity var8 = nearestOwnedGirl(var5);
               if (var8 != null) {
                  startHackApproach(var5, var8);
               }
            }
         }
      }
   }

   public static void startHackTest(class_3222 player, GirlEntity girl) {
      if (!player.method_6059(sS.HACKED)) {
         startHackApproach(player, girl);
      }
   }

   sV() {
   }

   static GirlEntity nearestOwnedGirl(class_3222 player) {
      class_238 var1 = player.method_5829().method_1014(64.0);
      GirlEntity var2 = null;
      double var3 = Double.MAX_VALUE;

      for (GirlEntity var6 : player.method_51469().method_8390(GirlEntity.class, var1, candidate -> candidate.method_5805() && candidate.method_6171(player))) {
         double var7 = var6.method_5858(player);
         if (var7 < var3) {
            var2 = var6;
            var3 = var7;
         }
      }

      return var2;
   }

   public static void recordPhysicalContact(class_3222 player, GirlEntity girl) {
      recordPhysicalContact(player, girl, true);
   }

   static long now(MinecraftServer server) {
      return server.method_30002().method_8532();
   }

   public static boolean completeHackApproach(class_3222 player, GirlEntity girl) {
      if (PENDING.remove(player.method_5667()) != girl) {
         return false;
      } else {
         applyHack(player, girl);
         return true;
      }
   }
}
