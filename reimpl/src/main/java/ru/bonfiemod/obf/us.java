package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class us {
   public final class_1792 item;
   public final int weight;
   public us(class_1792 item, int weight) { this.item = item; this.weight = weight; }
   public class_1792 item() { return this.item; }
   public int weight() { return this.weight; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof us)) return false; us o = (us) other; return java.util.Objects.equals(item, o.item) && weight == o.weight; }
   @Override public int hashCode() { return java.util.Objects.hash(item, weight); }
   @Override public String toString() { return "us[" + "item=" + item + ", " + "weight=" + weight + "]"; }

}
