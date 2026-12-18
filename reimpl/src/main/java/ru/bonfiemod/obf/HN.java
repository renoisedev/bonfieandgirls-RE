package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1799;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_2520;
import ru.bonfiemod.obf.HL;
import ru.bonfiemod.obf.HM;

public final class HN extends class_18 {
   final Map<String, HM> pairs = new HashMap<>();
   static final String PLAYERS = "Players";
   static final String KEY = "bonfie_survival";
   final Map<UUID, HL> gear = new HashMap<>();
   static final String PAIRS = "Pairs";

   public HL gearOf(UUID playerId) {
      return this.gear.computeIfAbsent(playerId, id -> {
         this.method_80();
         return new HL();
      });
   }

   public void setCurrentDay(UUID ownerId, String girlId, long worldDay, int day) {
      HM var6 = this.getOrCreate(ownerId, girlId, worldDay);
      var6.creationDay = worldDay - Math.max(0, day);
      this.method_80();
   }

   static class_1799 copyOf(class_1799 stack) {
      return stack != null && !stack.method_7960() ? stack.method_7972() : class_1799.field_8037;
   }

   public void setRing(UUID playerId, class_1799 stack) {
      this.gearOf(playerId).ring = copyOf(stack);
      this.method_80();
   }

   public int dayOf(UUID ownerId, String girlId, long worldDay) {
      HM var5 = this.pairs.get(key(ownerId, girlId));
      return var5 == null ? 0 : (int)Math.max(0L, worldDay - var5.creationDay);
   }

   public boolean completeQuest(UUID ownerId, String girlId) {
      HM var3 = this.pairs.get(key(ownerId, girlId));
      if (var3 != null && var3.questDay != 0 && !var3.questDone) {
         var3.questDone = true;
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public void noteSecret(UUID ownerId, String girlId, int day) {
      HM var4 = this.pairs.get(key(ownerId, girlId));
      if (var4 != null) {
         var4.lastSecretDay = day;
         var4.secretCount++;
         this.method_80();
      }
   }

   public HM find(UUID ownerId, String girlId) {
      return this.pairs.get(key(ownerId, girlId));
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.lang.String, HM> var4 : this.pairs.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Key", (String)var4.getKey());
         ((HM)var4.getValue()).writeNbt(var5);
         var2.add(var5);
      }

      nbt.method_10566("Pairs", var2);
      class_2499 var7 = new class_2499();

      for (Entry var9 : this.gear.entrySet()) {
         class_2487 var6 = new class_2487();
         var6.method_10582("Id", ((UUID)var9.getKey()).toString());
         ((HL)var9.getValue()).writeNbt(var6);
         var7.add(var6);
      }

      nbt.method_10566("Players", var7);
      return nbt;
   }

   public void closeQuest(UUID ownerId, String girlId) {
      HM var3 = this.pairs.get(key(ownerId, girlId));
      if (var3 != null && var3.questDay != 0) {
         var3.questDay = 0;
         var3.questDone = false;
         this.method_80();
      }
   }

   public boolean markTriggered(UUID ownerId, String girlId, int day) {
      HM var4 = this.pairs.get(key(ownerId, girlId));
      if (var4 != null && var4.triggered.add(day)) {
         var4.lastEventDay = Math.max(var4.lastEventDay, day);
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public static HN load(class_2487 nbt) {
      return fromNbt(nbt);
   }

   public static HN get(MinecraftServer server) {
      return (HN)server.method_30002().method_17983().method_17924(HN::fromNbt, HN::new, "bonfie_survival");
   }

   public boolean openQuest(UUID ownerId, String girlId, int milestoneDay) {
      HM var4 = this.pairs.get(key(ownerId, girlId));
      if (var4 != null && var4.questDay != milestoneDay) {
         var4.questDay = milestoneDay;
         var4.questDone = false;
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public boolean resetEvents(UUID ownerId, String girlId) {
      HM var3 = this.pairs.get(key(ownerId, girlId));
      if (var3 == null) {
         return false;
      } else {
         var3.triggered.clear();
         var3.lastEventDay = 0;
         var3.lastSecretDay = -1;
         var3.secretCount = 0;
         var3.questDay = 0;
         var3.questDone = false;
         this.method_80();
         return true;
      }
   }

   static HN fromNbt(class_2487 nbt) {
      HN var1 = new HN();
      class_2499 var2 = nbt.method_10554("Pairs", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         String var5 = var4.method_10558("Key");
         if (!var5.isBlank()) {
            var1.pairs.put(var5, HM.fromNbt(var4));
         }
      }

      class_2499 var8 = nbt.method_10554("Players", 10);

      for (int var9 = 0; var9 < var8.size(); var9++) {
         class_2487 var10 = var8.method_10602(var9);

         try {
            var1.gear.put(UUID.fromString(var10.method_10558("Id")), HL.fromNbt(var10));
         } catch (IllegalArgumentException var7) {
         }
      }

      return var1;
   }

   public HM getOrCreate(UUID ownerId, String girlId, long worldDay) {
      return this.pairs.computeIfAbsent(key(ownerId, girlId), k -> {
         this.method_80();
         return new HM(worldDay);
      });
   }

   static String key(UUID uUID, String string) {
        return (((UUID)uUID) + "/" + (string));
    }

   public void setWorldFame(UUID playerId, boolean value) {
      this.gearOf(playerId).worldFame = value;
      this.method_80();
   }

   public boolean claimSecretRoll(UUID ownerId, String girlId, int day) {
      HM var4 = this.pairs.get(key(ownerId, girlId));
      if (var4 != null && var4.lastRolledDay != day) {
         var4.lastRolledDay = day;
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public void setAmulet(UUID playerId, class_1799 stack) {
      this.gearOf(playerId).amulet = copyOf(stack);
      this.method_80();
   }

   public void mergePlayerNbt(UUID playerId, class_2487 nbt) {
      HL var3 = HL.fromNbt(nbt);
      if (!var3.amulet.method_7960() || !var3.ring.method_7960() || var3.worldFame) {
         HL var4 = this.gearOf(playerId);
         var4.amulet = var3.amulet;
         var4.ring = var3.ring;
         if (var3.worldFame) {
            var4.worldFame = true;
         }

         this.method_80();
      }
   }
}
