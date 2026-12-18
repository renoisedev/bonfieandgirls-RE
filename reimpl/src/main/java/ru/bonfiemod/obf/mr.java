package ru.bonfiemod.obf;

class mr {
   public final String name;
   public final String when;
   public final int stars;
   public final String ru;
   public final String en;
   public mr(String name, String when, int stars, String ru, String en) { this.name = name; this.when = when; this.stars = stars; this.ru = ru; this.en = en; }
   public String name() { return this.name; }
   public String when() { return this.when; }
   public int stars() { return this.stars; }
   public String ru() { return this.ru; }
   public String en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mr)) return false; mr o = (mr) other; return java.util.Objects.equals(name, o.name) && java.util.Objects.equals(when, o.when) && stars == o.stars && java.util.Objects.equals(ru, o.ru) && java.util.Objects.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(name, when, stars, ru, en); }
   @Override public String toString() { return "mr[" + "name=" + name + ", " + "when=" + when + ", " + "stars=" + stars + ", " + "ru=" + ru + ", " + "en=" + en + "]"; }

}
