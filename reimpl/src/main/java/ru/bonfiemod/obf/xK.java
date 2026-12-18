package ru.bonfiemod.obf;

class xK {
   public final int index;
   public final int note;
   public xK(int index, int note) { this.index = index; this.note = note; }
   public int index() { return this.index; }
   public int note() { return this.note; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof xK)) return false; xK o = (xK) other; return index == o.index && note == o.note; }
   @Override public int hashCode() { return java.util.Objects.hash(index, note); }
   @Override public String toString() { return "xK[" + "index=" + index + ", " + "note=" + note + "]"; }

}
