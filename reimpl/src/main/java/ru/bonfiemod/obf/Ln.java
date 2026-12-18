package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public class Ln {
   public final BodyFactory type;
   public final int copy;
   public BodyFactory type() { return this.type; }
   public int copy() { return this.copy; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ln)) return false; Ln o = (Ln) other; return java.util.Objects.equals(type, o.type) && copy == o.copy; }
   @Override public int hashCode() { return java.util.Objects.hash(type, copy); }
   @Override public String toString() { return "Ln[" + "type=" + type + ", " + "copy=" + copy + "]"; }

   public Ln(BodyFactory type, int copy) {
      if (copy >= 0 && copy < 2) {
         this.type = type;
         this.copy = copy;
      } else {
         throw new IllegalArgumentException("Нет такой линии фермы");
      }
   }
}
