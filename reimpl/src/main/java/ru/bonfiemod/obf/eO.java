package ru.bonfiemod.obf;

class eO {
   public final float dt;
   public final si key;
   public eO(float dt, si key) { this.dt = dt; this.key = key; }
   public float dt() { return this.dt; }
   public si key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eO)) return false; eO o = (eO) other; return dt == o.dt && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(dt, key); }
   @Override public String toString() { return "eO[" + "dt=" + dt + ", " + "key=" + key + "]"; }

}
