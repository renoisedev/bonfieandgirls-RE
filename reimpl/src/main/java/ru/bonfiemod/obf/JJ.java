package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

class JJ {
   public final class_2338 pos;
   public final Predicate<class_2680> from;
   public final class_2680 to;
   public JJ(class_2338 pos, Predicate<class_2680> from, class_2680 to) { this.pos = pos; this.from = from; this.to = to; }
   public class_2338 pos() { return this.pos; }
   public Predicate<class_2680> from() { return this.from; }
   public class_2680 to() { return this.to; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JJ)) return false; JJ o = (JJ) other; return java.util.Objects.equals(pos, o.pos) && java.util.Objects.equals(from, o.from) && java.util.Objects.equals(to, o.to); }
   @Override public int hashCode() { return java.util.Objects.hash(pos, from, to); }
   @Override public String toString() { return "JJ[" + "pos=" + pos + ", " + "from=" + from + ", " + "to=" + to + "]"; }

}
