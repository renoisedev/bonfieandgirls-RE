package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_2520;
import ru.bonfiemod.obf.aC;
import ru.bonfiemod.obf.aD;
import ru.bonfiemod.obf.aJ;
import ru.bonfiemod.obf.aK;
import ru.bonfiemod.obf.aL;
import ru.bonfiemod.obf.az;

public final class aM extends class_18 {
   static final String GIRLS = "Girls";
   static final String PLAYERS = "Players";
   final Map<String, aJ> girls;
   static final String KEY = "bonfie_birthdays";
   final Map<UUID, aD> players = new HashMap<>();

   public boolean nudgeFestivity(UUID ownerId, String girlId, int amount) {
      aJ var4 = this.findGirl(ownerId, girlId);
      if (var4 != null && var4.phase != aK.NONE) {
         var4.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean claimCake(UUID ownerId, String girlId, long worldDay, int amount) {
      aJ var6 = this.findGirl(ownerId, girlId);
      if (var6 != null && var6.activeDay == worldDay && var6.phase == aK.DAY && !var6.cakePlaced) {
         var6.cakePlaced = true;
         var6.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean decayGirlFestivity(UUID ownerId, String girlId, long hour) {
      aJ var5 = this.findGirl(ownerId, girlId);
      if (var5 != null && var5.shouldDecayAt(hour)) {
         var5.addFestivity(-5);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean startGirlBirthday(UUID ownerId, String girlId, long worldDay) {
      aJ var5 = this.getOrCreateGirl(ownerId, girlId, worldDay);
      if (var5.activeDay != worldDay && var5.birthdayDay == dayOfMonth(worldDay) && var5.needsStart(monthOf(worldDay))) {
         var5.start(worldDay, monthOf(worldDay));
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public aM() {
      this.girls = new HashMap<>();
   }

   public boolean forceEvening(UUID ownerId, String girlId) {
      aJ var3 = this.findGirl(ownerId, girlId);
      if (var3 != null && var3.phase != aK.NONE && var3.phase != aK.FINISHED) {
         if (var3.phase == aK.MORNING_SCENE) {
            var3.phase = aK.DAY;
         }

         var3.beginEvening();
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public void setGirlAutoHat(UUID ownerId, String girlId, int hat) {
      aJ var4 = this.findGirl(ownerId, girlId);
      if (var4 != null && var4.autoHat != hat) {
         var4.autoHat = hat;
         this.method_80();
      }
   }

   public int celebratedGirlCount(UUID uUID) {
        String callSite = (((UUID)uUID) + "/");
        int n = 0;
        for (Map.Entry<String, aJ> entry : this.girls.entrySet()) {
            if (!entry.getKey().startsWith((String)((Object)callSite)) || entry.getValue().getCelebrations() <= 0) continue;
            ++n;
        }
        return n;
    }

   public aD getPlayer(UUID playerId) {
      return this.players.computeIfAbsent(playerId, id -> {
         this.method_80();
         return new aD();
      });
   }

   static aM fromNbt(class_2487 nbt) {
      aM var1 = new aM();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            var1.players.put(UUID.fromString(var4.method_10558("Id")), aD.fromNbt(var4));
         } catch (IllegalArgumentException var8) {
         }
      }

      class_2499 var9 = nbt.method_10554("Girls", 10);

      for (int var10 = 0; var10 < var9.size(); var10++) {
         class_2487 var5 = var9.method_10602(var10);

         try {
            String var6 = var5.method_10558("Key");
            if (!var6.isBlank()) {
               var1.girls.put(var6, aJ.fromNbt(var5));
            }
         } catch (IllegalArgumentException var7) {
         }
      }

      return var1;
   }

   public boolean beginGirlMorning(UUID ownerId, String girlId, long worldDay) {
      aJ var5 = this.findGirl(ownerId, girlId);
      if (var5 != null && var5.activeDay == worldDay && var5.phase == aK.MORNING_PENDING) {
         var5.beginMorning();
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public void resetAllGirlBirthdays() {
      if (!this.girls.isEmpty()) {
         this.girls.clear();
         this.method_80();
      }
   }

   public boolean applyGirlIdlePenalty(UUID ownerId, String girlId, long worldDay) {
      aJ var5 = this.findGirl(ownerId, girlId);
      if (var5 != null && var5.activeDay == worldDay && var5.phase == aK.EVENING_SCENE && var5.applyIdlePenalty()) {
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public aL savePlayer(UUID playerId, az input) {
      aD var3 = this.getPlayer(playerId);
      if (var3.wouldChange(input) && !var3.canEdit()) {
         return aL.LOCKED;
      } else {
         aC var4 = var3.apply(input);
         if (var4 != aC.SAVED) {
            return aL.valueOf(var4.name());
         } else {
            this.method_80();
            return aL.SAVED;
         }
      }
   }

   public boolean addGirlFestivity(UUID ownerId, String girlId, long worldDay, int amount) {
      aJ var6 = this.findGirl(ownerId, girlId);
      if (var6 != null && var6.activeDay == worldDay && var6.phase == aK.DAY) {
         var6.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public static int dayOfMonth(long worldDay) {
      return (int)Math.floorMod(worldDay, 30L) + 1;
   }

   public void unlockPlayer(UUID playerId) {
      this.getPlayer(playerId).unlockEdits();
      this.method_80();
   }

   static String girlKey(UUID uUID, String string) {
        return (((UUID)uUID) + "/" + (string));
    }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, aD> var4 : this.players.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Id", ((UUID)var4.getKey()).toString());
         ((aD)var4.getValue()).writeNbt(var5);
         var2.add(var5);
      }

      nbt.method_10566("Players", var2);
      class_2499 var7 = new class_2499();

      for (Entry var9 : this.girls.entrySet()) {
         class_2487 var6 = new class_2487();
         var6.method_10582("Key", (String)var9.getKey());
         ((aJ)var9.getValue()).writeNbt(var6);
         var7.add(var6);
      }

      nbt.method_10566("Girls", var7);
      return nbt;
   }

   public static aM get(MinecraftServer server) {
      return (aM)server.method_30002().method_17983().method_17924(aM::fromNbt, aM::new, "bonfie_birthdays");
   }

   public void expireGirlsBefore(long worldDay) {
      boolean var3 = false;

      for (aJ var5 : this.girls.values()) {
         if (var5.activeDay != Long.MIN_VALUE && var5.activeDay < worldDay && var5.phase != aK.FINISHED) {
            var5.endExpired();
            var3 = true;
         }
      }

      if (var3) {
         this.method_80();
      }
   }

   public static long monthOf(long worldDay) {
      return Math.floorDiv(worldDay, 30L);
   }

   static int clampDay(int day) {
      return day >= 1 && day <= 30 ? day : 1;
   }

   public boolean finishGirlMorning(UUID ownerId, String girlId, long worldDay, long hour) {
      aJ var7 = this.findGirl(ownerId, girlId);
      if (var7 != null && var7.activeDay == worldDay) {
         aK var8 = var7.phase;
         var7.finishMorning(hour);
         if (var7.phase == var8) {
            return false;
         } else {
            this.method_80();
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean claimFirework(UUID ownerId, String girlId, long worldTick, long interval) {
      aJ var7 = this.findGirl(ownerId, girlId);
      if (var7 == null) {
         return false;
      } else if (var7.lastFireworkTick == Long.MIN_VALUE) {
         var7.lastFireworkTick = worldTick;
         return false;
      } else if (worldTick - var7.lastFireworkTick < interval) {
         return false;
      } else {
         var7.lastFireworkTick = worldTick;
         return true;
      }
   }

   public aJ getOrCreateGirl(UUID ownerId, String girlId, long worldDay) {
      String var5 = girlKey(ownerId, girlId);
      aJ var6 = this.girls.get(var5);
      if (var6 != null) {
         return var6;
      } else {
         long var7 = monthOf(worldDay);
         aJ var9 = new aJ(worldDay, dayOfMonth(worldDay), var7);
         this.girls.put(var5, var9);
         this.method_80();
         return var9;
      }
   }

   public boolean claimDecoration(UUID ownerId, String girlId, long worldDay, int amount, int limit) {
      aJ var7 = this.findGirl(ownerId, girlId);
      if (var7 != null && var7.activeDay == worldDay && var7.phase == aK.DAY && var7.decorations < limit) {
         var7.decorations++;
         var7.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean claimHatBonus(UUID ownerId, String girlId, long worldDay, int amount) {
      aJ var6 = this.findGirl(ownerId, girlId);
      if (var6 != null && var6.activeDay == worldDay && !var6.hatBonusGiven && var6.phase == aK.DAY) {
         var6.hatBonusGiven = true;
         var6.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean claimWhistle(UUID ownerId, String girlId, long worldDay, int amount, int limit) {
      aJ var7 = this.findGirl(ownerId, girlId);
      if (var7 != null && var7.activeDay == worldDay && var7.phase == aK.DAY && var7.whistleUses < limit) {
         var7.whistleUses++;
         var7.addFestivity(amount);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public aJ findGirl(UUID ownerId, String girlId) {
      return this.girls.get(girlKey(ownerId, girlId));
   }

   public void simulateGirlBirthday(UUID ownerId, String girlId, long worldDay) {
      aJ var5 = this.getOrCreateGirl(ownerId, girlId, worldDay);
      var5.start(worldDay, monthOf(worldDay));
      this.method_80();
   }
}
