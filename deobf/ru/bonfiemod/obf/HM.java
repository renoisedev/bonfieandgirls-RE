package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2487;
import ru.bonfiemod.survival.SurvivalEvent;

public final class HM {
   private int lastSecretDay;
   private int secretCount;
   private boolean questDone;
   private long creationDay;
   private int lastEventDay;
   private int lastRolledDay;
   private final Set<Integer> triggered = new HashSet<>();
   private int questDay;

   public int getQuestDay() {
      return this.questDay;
   }

   public int getLastEventDay() {
      return this.lastEventDay;
   }

   public List<Integer> triggeredDays() {
      ArrayList var1 = new ArrayList<>(this.triggered);
      Collections.sort(var1);
      return var1;
   }

   private void writeNbt(class_2487 nbt) {
      nbt.method_10544("Created", this.creationDay);
      nbt.method_10569("Last", this.lastEventDay);
      int[] var2 = new int[this.triggered.size()];
      int var3 = 0;

      for (int var5 : this.triggered) {
         var2[var3++] = var5;
      }

      nbt.method_10539("Done", var2);
      nbt.method_10569("Rolled", this.lastRolledDay);
      nbt.method_10569("Secret", this.lastSecretDay);
      nbt.method_10569("Secrets", this.secretCount);
      nbt.method_10569("QuestDay", this.questDay);
      nbt.method_10556("QuestDone", this.questDone);
   }

   private HM(long creationDay) {
      this.lastRolledDay = -1;
      this.lastSecretDay = -1;
      this.creationDay = creationDayx;
   }

   public int getSecretCount() {
      return this.secretCount;
   }

   public int countTriggered() {
      return this.triggered.size();
   }

   public boolean isQuestDone() {
      return this.questDone;
   }

   public long getCreationDay() {
      return this.creationDay;
   }

   private static HM fromNbt(class_2487 nbt) {
      HM var1 = new HM(nbt.method_10537("Created"));
      var1.lastEventDay = nbt.method_10550("Last");

      for (int var5 : nbt.method_10561("Done")) {
         var1.triggered.add(var5);
      }

      var1.lastRolledDay = nbt.method_10545("Rolled") ? nbt.method_10550("Rolled") : -1;
      var1.lastSecretDay = nbt.method_10545("Secret") ? nbt.method_10550("Secret") : -1;
      var1.secretCount = nbt.method_10550("Secrets");
      var1.questDay = nbt.method_10550("QuestDay");
      var1.questDone = nbt.method_10577("QuestDone");
      return var1;
   }

   public boolean isTriggered(int day) {
      return this.triggered.contains(day);
   }

   public boolean passedAllUpTo(int day) {
      for (SurvivalEvent var5 : SurvivalEvent.values()) {
         if (var5.day() > day) {
            break;
         }

         if (!this.triggered.contains(var5.day())) {
            return false;
         }
      }

      return true;
   }

   public int getLastSecretDay() {
      return this.lastSecretDay;
   }
}
