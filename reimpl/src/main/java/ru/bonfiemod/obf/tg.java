package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_3222;

class tg {
   public final int at;
   public final Consumer<class_3222> run;
   public tg(int at, Consumer<class_3222> run) { this.at = at; this.run = run; }
   public int at() { return this.at; }
   public Consumer<class_3222> run() { return this.run; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof tg)) return false; tg o = (tg) other; return at == o.at && java.util.Objects.equals(run, o.run); }
   @Override public int hashCode() { return java.util.Objects.hash(at, run); }
   @Override public String toString() { return "tg[" + "at=" + at + ", " + "run=" + run + "]"; }

}
