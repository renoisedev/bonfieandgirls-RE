package ru.bonfiemod.obf;

import java.util.List;

class Er {
   public final String girlId;
   public final int days;
   public final List<Integer> milestones;
   public final int secrets;
   public final int questDay;
   public Er(String girlId, int days, List<Integer> milestones, int secrets, int questDay) { this.girlId = girlId; this.days = days; this.milestones = milestones; this.secrets = secrets; this.questDay = questDay; }
   public String girlId() { return this.girlId; }
   public int days() { return this.days; }
   public List<Integer> milestones() { return this.milestones; }
   public int secrets() { return this.secrets; }
   public int questDay() { return this.questDay; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Er)) return false; Er o = (Er) other; return java.util.Objects.equals(girlId, o.girlId) && days == o.days && java.util.Objects.equals(milestones, o.milestones) && secrets == o.secrets && questDay == o.questDay; }
   @Override public int hashCode() { return java.util.Objects.hash(girlId, days, milestones, secrets, questDay); }
   @Override public String toString() { return "Er[" + "girlId=" + girlId + ", " + "days=" + days + ", " + "milestones=" + milestones + ", " + "secrets=" + secrets + ", " + "questDay=" + questDay + "]"; }

}
