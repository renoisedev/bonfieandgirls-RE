package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class uU {
   public final class_1792 item;
   public final int weight;
   public final int count;
   public uU(class_1792 item, int weight, int count) { this.item = item; this.weight = weight; this.count = count; }
   public class_1792 item() { return this.item; }
   public int weight() { return this.weight; }
   public int count() { return this.count; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uU)) return false; uU o = (uU) other; return java.util.Objects.equals(item, o.item) && weight == o.weight && count == o.count; }
   @Override public int hashCode() { return java.util.Objects.hash(item, weight, count); }
   @Override public String toString() { return "uU[" + "item=" + item + ", " + "weight=" + weight + ", " + "count=" + count + "]"; }

}
