package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2540;

public class kF {
   public final String girlId;
   public final int days;
   public final int secrets;
   public final int questDay;
   public final List<Integer> milestones;
   public kF(String girlId, int days, int secrets, int questDay, List<Integer> milestones) { this.girlId = girlId; this.days = days; this.secrets = secrets; this.questDay = questDay; this.milestones = milestones; }
   public String girlId() { return this.girlId; }
   public int days() { return this.days; }
   public int secrets() { return this.secrets; }
   public int questDay() { return this.questDay; }
   public List<Integer> milestones() { return this.milestones; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof kF)) return false; kF o = (kF) other; return java.util.Objects.equals(girlId, o.girlId) && days == o.days && secrets == o.secrets && questDay == o.questDay && java.util.Objects.equals(milestones, o.milestones); }
   @Override public int hashCode() { return java.util.Objects.hash(girlId, days, secrets, questDay, milestones); }
   @Override public String toString() { return "kF[" + "girlId=" + girlId + ", " + "days=" + days + ", " + "secrets=" + secrets + ", " + "questDay=" + questDay + ", " + "milestones=" + milestones + "]"; }

   public static kF read(class_2540 buf) {
      String var1 = buf.method_10800(20);
      int var2 = buf.method_10816();
      int var3 = buf.method_10816();
      int var4 = buf.method_10816();
      int var5 = buf.method_10816();
      ArrayList<java.lang.Integer> var6 = new ArrayList(var5);

      for (int var7 = 0; var7 < var5; var7++) {
         var6.add(buf.method_10816());
      }

      return new kF(var1, var2, var3, var4, List.copyOf(var6));
   }
}
