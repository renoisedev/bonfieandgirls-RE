package ru.bonfiemod.obf;

import net.minecraft.class_2561;

class Es {
   public final class_2561 girl;
   public final String girlId;
   public final String noteKey;
   public final long daysAgo;
   public final long photo;
   public final int weight;
   public Es(class_2561 girl, String girlId, String noteKey, long daysAgo, long photo, int weight) { this.girl = girl; this.girlId = girlId; this.noteKey = noteKey; this.daysAgo = daysAgo; this.photo = photo; this.weight = weight; }
   public class_2561 girl() { return this.girl; }
   public String girlId() { return this.girlId; }
   public String noteKey() { return this.noteKey; }
   public long daysAgo() { return this.daysAgo; }
   public long photo() { return this.photo; }
   public int weight() { return this.weight; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Es)) return false; Es o = (Es) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(girlId, o.girlId) && java.util.Objects.equals(noteKey, o.noteKey) && daysAgo == o.daysAgo && photo == o.photo && weight == o.weight; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, girlId, noteKey, daysAgo, photo, weight); }
   @Override public String toString() { return "Es[" + "girl=" + girl + ", " + "girlId=" + girlId + ", " + "noteKey=" + noteKey + ", " + "daysAgo=" + daysAgo + ", " + "photo=" + photo + ", " + "weight=" + weight + "]"; }

}
