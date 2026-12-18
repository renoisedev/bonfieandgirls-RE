package ru.bonfiemod.obf;

class qq {
   public final qo open;
   public final boolean revealsMouth;
   public qq(qo open, boolean revealsMouth) { this.open = open; this.revealsMouth = revealsMouth; }
   public qo open() { return this.open; }
   public boolean revealsMouth() { return this.revealsMouth; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qq)) return false; qq o = (qq) other; return java.util.Objects.equals(open, o.open) && revealsMouth == o.revealsMouth; }
   @Override public int hashCode() { return java.util.Objects.hash(open, revealsMouth); }
   @Override public String toString() { return "qq[" + "open=" + open + ", " + "revealsMouth=" + revealsMouth + "]"; }

}
