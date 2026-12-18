package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class yo {
   public final class_1792 item;
   public final int count;
   public final long until;
   public yo(class_1792 item, int count, long until) { this.item = item; this.count = count; this.until = until; }
   public class_1792 item() { return this.item; }
   public int count() { return this.count; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yo)) return false; yo o = (yo) other; return java.util.Objects.equals(item, o.item) && count == o.count && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(item, count, until); }
   @Override public String toString() { return "yo[" + "item=" + item + ", " + "count=" + count + ", " + "until=" + until + "]"; }

}
