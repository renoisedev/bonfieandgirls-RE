package ru.bonfiemod.obf;

class rr {
   public final String text;
   public final float speed;
   public rr(String text, float speed) { this.text = text; this.speed = speed; }
   public String text() { return this.text; }
   public float speed() { return this.speed; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof rr)) return false; rr o = (rr) other; return java.util.Objects.equals(text, o.text) && speed == o.speed; }
   @Override public int hashCode() { return java.util.Objects.hash(text, speed); }
   @Override public String toString() { return "rr[" + "text=" + text + ", " + "speed=" + speed + "]"; }

}
