package ru.bonfiemod.obf;

import net.minecraft.class_1799;

class iJ {
   public final int slot;
   public final class_1799 stack;
   public final int count;
   public final th tier;
   public iJ(int slot, class_1799 stack, int count, th tier) { this.slot = slot; this.stack = stack; this.count = count; this.tier = tier; }
   public int slot() { return this.slot; }
   public class_1799 stack() { return this.stack; }
   public int count() { return this.count; }
   public th tier() { return this.tier; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof iJ)) return false; iJ o = (iJ) other; return slot == o.slot && java.util.Objects.equals(stack, o.stack) && count == o.count && java.util.Objects.equals(tier, o.tier); }
   @Override public int hashCode() { return java.util.Objects.hash(slot, stack, count, tier); }
   @Override public String toString() { return "iJ[" + "slot=" + slot + ", " + "stack=" + stack + ", " + "count=" + count + ", " + "tier=" + tier + "]"; }

}
