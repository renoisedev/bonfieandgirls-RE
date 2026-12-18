package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class hC {
   public final class_2561 girl;
   public final String girlId;
   public final String noteKey;
   public final long daysAgo;
   public final long photo;
   public hC(class_2561 girl, String girlId, String noteKey, long daysAgo, long photo) { this.girl = girl; this.girlId = girlId; this.noteKey = noteKey; this.daysAgo = daysAgo; this.photo = photo; }
   public class_2561 girl() { return this.girl; }
   public String girlId() { return this.girlId; }
   public String noteKey() { return this.noteKey; }
   public long daysAgo() { return this.daysAgo; }
   public long photo() { return this.photo; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof hC)) return false; hC o = (hC) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(girlId, o.girlId) && java.util.Objects.equals(noteKey, o.noteKey) && daysAgo == o.daysAgo && photo == o.photo; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, girlId, noteKey, daysAgo, photo); }
   @Override public String toString() { return "hC[" + "girl=" + girl + ", " + "girlId=" + girlId + ", " + "noteKey=" + noteKey + ", " + "daysAgo=" + daysAgo + ", " + "photo=" + photo + "]"; }

   public boolean hasPhoto() {
      return this.photo != 0L;
   }
}
