package ru.bonfiemod.obf;

import java.nio.file.Path;

class rq {
   public final Path exe;
   public final Path model;
   public rq(Path exe, Path model) { this.exe = exe; this.model = model; }
   public Path exe() { return this.exe; }
   public Path model() { return this.model; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof rq)) return false; rq o = (rq) other; return java.util.Objects.equals(exe, o.exe) && java.util.Objects.equals(model, o.model); }
   @Override public int hashCode() { return java.util.Objects.hash(exe, model); }
   @Override public String toString() { return "rq[" + "exe=" + exe + ", " + "model=" + model + "]"; }

}
