package ru.bonfiemod.obf;

import java.util.List;

class qM {
   public final Object models;
   public final List<qN> choices;
   public qM(Object models, List<qN> choices) { this.models = models; this.choices = choices; }
   public Object models() { return this.models; }
   public List<qN> choices() { return this.choices; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qM)) return false; qM o = (qM) other; return java.util.Objects.equals(models, o.models) && java.util.Objects.equals(choices, o.choices); }
   @Override public int hashCode() { return java.util.Objects.hash(models, choices); }
   @Override public String toString() { return "qM[" + "models=" + models + ", " + "choices=" + choices + "]"; }

}
