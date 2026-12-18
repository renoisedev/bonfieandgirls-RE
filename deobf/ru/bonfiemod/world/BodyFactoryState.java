package ru.bonfiemod.world;

import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import net.minecraft.class_3222;

public final class BodyFactoryState extends class_18 {
   private static final String KEY = "bonfie_body_factories";
   private static final int HISTORY_SAMPLES = 30;
   private final BodyFactoryState.FactoryData[][] factories = new BodyFactoryState.FactoryData[BodyFactory.values().length][2];
   private boolean shellBuilt;
   private int shellVersion;
   private int girlMood = 100;
   private boolean girlPowered = true;
   private long favoriteBoostUntilMillis;
   private final int[] efficiencyHistory = new int[30];
   private int historySize;
   private int historyCursor;
   private long lastHistoryMinute = -1L;

   public BodyFactoryState() {
      for (BodyFactory var4 : BodyFactory.values()) {
         for (int var5 = 0; var5 < 2; var5++) {
            this.factories[var4.ordinal()][var5] = new BodyFactoryState.FactoryData(var4);
         }
      }
   }

   public static BodyFactoryState get(class_3218 world) {
      return (BodyFactoryState)world.method_17983().method_17924(BodyFactoryState::fromNbt, BodyFactoryState::new, "bonfie_body_factories");
   }

   public BodyFactoryState.FactoryData data(BodyFactory factory, int copy) {
      return this.factories[factory.ordinal()][copy];
   }

   public boolean shellBuilt() {
      return this.shellBuilt;
   }

   public int shellVersion() {
      return this.shellVersion;
   }

   public void markShellBuilt() {
      this.shellBuilt = true;
      this.shellVersion = 6;
      this.method_80();
   }

   public void advance(long nowMillis) {
      boolean var3 = false;

      for (BodyFactory var7 : BodyFactory.values()) {
         for (int var8 = 0; var8 < 2; var8++) {
            BodyFactoryState.FactoryData var9 = this.data(var7, var8);
            if (var9.lastMillis <= 0L) {
               var9.lastMillis = nowMillis;
               var3 = true;
            } else {
               long var10 = var9.lastMillis;
               long var12 = Math.max(0L, nowMillis - var10);
               var9.lastMillis = nowMillis;
               if (var9.repaired && var12 != 0L && !(var9.stored >= 4096.0)) {
                  double var14 = BodyFactory.productionPerHour(var9.level) * this.effectiveMillis(var10, nowMillis) / 3600000.0;
                  var9.stored = Math.min(4096.0, var9.stored + var14);
                  var3 = true;
               } else {
                  var3 |= var12 > 0L;
               }
            }
         }
      }

      if (this.sampleHistory(nowMillis)) {
         var3 = true;
      }

      if (var3) {
         this.method_80();
      }
   }

   public void syncGirl(long nowMillis, int moodPercent, boolean powered) {
      this.advance(nowMillis);
      int var5 = Math.max(0, Math.min(100, moodPercent));
      if (this.girlMood != var5 || this.girlPowered != powered) {
         this.girlMood = var5;
         this.girlPowered = powered;
         this.method_80();
      }
   }

   public void activateFavoriteGift(long nowMillis) {
      this.advance(nowMillis);
      this.favoriteBoostUntilMillis = nowMillis + 300000L;
      this.method_80();
   }

   public int girlMood() {
      return this.girlMood;
   }

   public boolean girlPowered() {
      return this.girlPowered;
   }

   public long favoriteBoostRemaining(long nowMillis) {
      return Math.max(0L, this.favoriteBoostUntilMillis - nowMillis);
   }

   public double operationMultiplier(long nowMillis) {
      double var3 = this.moodMultiplier();
      return this.girlPowered && !(var3 <= 0.0) ? var3 * (nowMillis < this.favoriteBoostUntilMillis ? 1.3 : 1.0) : 0.0;
   }

   public int operationPercent(long nowMillis) {
      return (int)Math.round(this.operationMultiplier(nowMillis) * 100.0);
   }

   public int[] efficiencyHistory() {
      int[] var1 = new int[this.historySize];
      int var2 = this.historySize < 30 ? 0 : this.historyCursor;

      for (int var3 = 0; var3 < this.historySize; var3++) {
         var1[var3] = this.efficiencyHistory[(var2 + var3) % 30];
      }

      return var1;
   }

   private double moodMultiplier() {
      if (this.girlMood < 50) {
         return 0.0;
      } else if (this.girlMood < 60) {
         return 0.6;
      } else if (this.girlMood < 70) {
         return 0.75;
      } else {
         return this.girlMood < 80 ? 0.9 : 1.0;
      }
   }

   private double effectiveMillis(long fromMillis, long toMillis) {
      double var5 = this.moodMultiplier();
      if (this.girlPowered && !(var5 <= 0.0) && toMillis > fromMillis) {
         long var7 = Math.max(0L, Math.min(toMillis, this.favoriteBoostUntilMillis) - fromMillis);
         long var9 = toMillis - fromMillis;
         return var5 * (var9 + var7 * 0.30000000000000004);
      } else {
         return 0.0;
      }
   }

   private boolean sampleHistory(long nowMillis) {
      long var3 = Math.max(0L, nowMillis / 60000L);
      if (this.lastHistoryMinute == var3) {
         return false;
      } else {
         long var5 = this.lastHistoryMinute < 0L ? var3 : Math.max(this.lastHistoryMinute + 1L, var3 - 30L + 1L);

         for (long var7 = var5; var7 <= var3; var7++) {
            long var9 = var7 * 60000L + 59999L;
            this.efficiencyHistory[this.historyCursor] = this.operationPercent(var9);
            this.historyCursor = (this.historyCursor + 1) % 30;
            this.historySize = Math.min(30, this.historySize + 1);
         }

         this.lastHistoryMinute = var3;
         return true;
      }
   }

   public boolean depositRepair(class_3222 player, BodyFactory factory, int copy) {
      BodyFactoryState.FactoryData var4 = this.data(factory, copy);
      if (var4.repaired) {
         return false;
      } else if (!player.method_31549().field_7477) {
         boolean var11 = false;
         List var6 = factory.repairCosts();

         for (int var7 = 0; var7 < var6.size(); var7++) {
            BodyFactory.Cost var8 = (BodyFactory.Cost)var6.get(var7);
            int var9 = var8.count() - var4.repairPaid[var7];
            if (var9 > 0) {
               int var10 = remove(player, var8.item(), var9);
               if (var10 > 0) {
                  var4.repairPaid[var7] = var4.repairPaid[var7] + var10;
                  var11 = true;
               }
            }
         }

         if (complete(factory, var4)) {
            this.finishRepair(var4);
         }

         if (var11) {
            player.field_7512.method_7623();
            this.method_80();
         }

         return var11;
      } else {
         for (int var5 = 0; var5 < var4.repairPaid.length; var5++) {
            var4.repairPaid[var5] = factory.repairCosts().get(var5).count();
         }

         this.finishRepair(var4);
         return true;
      }
   }

   public boolean upgrade(class_3222 player, BodyFactory factory, int copy) {
      BodyFactoryState.FactoryData var4 = this.data(factory, copy);
      if (var4.repaired && var4.level < 12) {
         List var5 = factory.upgradeCosts(var4.level + 1);
         if (!player.method_31549().field_7477) {
            for (BodyFactory.Cost var7 : var5) {
               if (count(player, var7.item()) < var7.count()) {
                  return false;
               }
            }

            for (BodyFactory.Cost var9 : var5) {
               remove(player, var9.item(), var9.count());
            }

            player.field_7512.method_7623();
         }

         var4.level++;
         this.method_80();
         return true;
      } else {
         return false;
      }
   }

   public int collect(class_3222 player, BodyFactory factory, int copy) {
      BodyFactoryState.FactoryData var4 = this.data(factory, copy);
      int var5 = Math.min(4096, (int)Math.floor(var4.stored));
      if (var5 <= 0) {
         return 0;
      } else {
         var4.stored -= var5;
         int var6 = var5;

         while (var6 > 0) {
            int var7 = Math.min(factory.output().method_7882(), var6);
            player.method_31548().method_7398(new class_1799(factory.output(), var7));
            var6 -= var7;
         }

         this.method_80();
         return var5;
      }
   }

   public int collectAll(class_3222 player) {
      int var2 = 0;

      for (BodyFactory var6 : BodyFactory.values()) {
         for (int var7 = 0; var7 < 2; var7++) {
            if (this.data(var6, var7).repaired()) {
               var2 += this.collect(player, var6, var7);
            }
         }
      }

      return var2;
   }

   private void finishRepair(BodyFactoryState.FactoryData data) {
      data.repaired = true;
      data.level = 1;
      data.lastMillis = System.currentTimeMillis();
      this.method_80();
   }

   private static boolean complete(BodyFactory factory, BodyFactoryState.FactoryData data) {
      List var2 = factory.repairCosts();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         if (data.repairPaid[var3] < ((BodyFactory.Cost)var2.get(var3)).count()) {
            return false;
         }
      }

      return true;
   }

   private static int count(class_3222 player, class_1792 item) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = player.method_31548().method_5438(var3);
         if (var4.method_31574(item)) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private static int remove(class_3222 player, class_1792 item, int wanted) {
      int var3 = wanted;

      for (int var4 = 0; var4 < 36 && var3 > 0; var4++) {
         class_1799 var5 = player.method_31548().method_5438(var4);
         if (var5.method_31574(item)) {
            int var6 = Math.min(var3, var5.method_7947());
            var5.method_7934(var6);
            var3 -= var6;
         }
      }

      return wanted - var3;
   }

   public static BodyFactoryState fromNbt(class_2487 nbt) {
      BodyFactoryState var1 = new BodyFactoryState();
      var1.shellBuilt = nbt.method_10577("ShellBuilt");
      var1.shellVersion = nbt.method_10550("ShellVersion");
      var1.girlMood = nbt.method_10545("GirlMood") ? Math.max(0, Math.min(100, nbt.method_10550("GirlMood"))) : 100;
      var1.girlPowered = !nbt.method_10545("GirlPowered") || nbt.method_10577("GirlPowered");
      var1.favoriteBoostUntilMillis = nbt.method_10537("FavoriteBoostUntil");
      int[] var2 = nbt.method_10561("EfficiencyHistory");
      var1.historySize = Math.min(30, var2.length);
      System.arraycopy(var2, Math.max(0, var2.length - var1.historySize), var1.efficiencyHistory, 0, var1.historySize);
      var1.historyCursor = var1.historySize % 30;
      var1.lastHistoryMinute = nbt.method_10545("LastHistoryMinute") ? nbt.method_10537("LastHistoryMinute") : -1L;

      for (BodyFactory var6 : BodyFactory.values()) {
         for (int var7 = 0; var7 < 2; var7++) {
            String var8 = var6.id() + "." + var7;
            if (!nbt.method_10573(var8, 10) && var7 == 0 && nbt.method_10573(var6.id(), 10)) {
               var8 = var6.id();
            }

            if (nbt.method_10573(var8, 10)) {
               class_2487 var9 = nbt.method_10562(var8);
               BodyFactoryState.FactoryData var10 = var1.data(var6, var7);
               var10.repaired = var9.method_10577("Repaired");
               var10.level = Math.max(1, Math.min(12, var9.method_10550("Level")));
               var10.stored = Math.max(0.0, Math.min(4096.0, var9.method_10574("Stored")));
               var10.lastMillis = var9.method_10537("LastMillis");
               int[] var11 = var9.method_10561("RepairPaid");
               if (var11.length == var10.repairPaid.length) {
                  for (int var12 = 0; var12 < var11.length; var12++) {
                     var10.repairPaid[var12] = Math.max(0, Math.min(var6.repairCosts().get(var12).count(), var11[var12]));
                  }
               }
            }
         }
      }

      return var1;
   }

   public class_2487 method_75(class_2487 nbt) {
      nbt.method_10556("ShellBuilt", this.shellBuilt);
      nbt.method_10569("ShellVersion", this.shellVersion);
      nbt.method_10569("GirlMood", this.girlMood);
      nbt.method_10556("GirlPowered", this.girlPowered);
      nbt.method_10544("FavoriteBoostUntil", this.favoriteBoostUntilMillis);
      nbt.method_10539("EfficiencyHistory", this.efficiencyHistory());
      nbt.method_10544("LastHistoryMinute", this.lastHistoryMinute);

      for (BodyFactory var5 : BodyFactory.values()) {
         for (int var6 = 0; var6 < 2; var6++) {
            BodyFactoryState.FactoryData var7 = this.data(var5, var6);
            class_2487 var8 = new class_2487();
            var8.method_10556("Repaired", var7.repaired);
            var8.method_10569("Level", var7.level);
            var8.method_10549("Stored", var7.stored);
            var8.method_10544("LastMillis", var7.lastMillis);
            var8.method_10539("RepairPaid", var7.repairPaid);
            nbt.method_10566(var5.id() + "." + var6, var8);
         }
      }

      return nbt;
   }

   public static final class FactoryData {
      private boolean repaired;
      private int level = 1;
      private double stored;
      private long lastMillis;
      private int[] repairPaid;

      private FactoryData(BodyFactory factory) {
         this.repairPaid = new int[factory.repairCosts().size()];
      }

      public boolean repaired() {
         return this.repaired;
      }

      public int level() {
         return this.level;
      }

      public double stored() {
         return this.stored;
      }

      public int[] repairPaid() {
         return (int[])this.repairPaid.clone();
      }
   }
}
