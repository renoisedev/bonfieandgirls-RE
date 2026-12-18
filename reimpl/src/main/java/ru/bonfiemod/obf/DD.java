package ru.bonfiemod.obf;

import net.minecraft.class_1792;

public class DD {
   public final class_1792 item;
   public final int count;
   public DD(class_1792 item, int count) { this.item = item; this.count = count; }
   public class_1792 item() { return this.item; }
   public int count() { return this.count; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof DD)) return false; DD o = (DD) other; return java.util.Objects.equals(item, o.item) && count == o.count; }
   @Override public int hashCode() { return java.util.Objects.hash(item, count); }
   @Override public String toString() { return "DD[" + "item=" + item + ", " + "count=" + count + "]"; }

}
