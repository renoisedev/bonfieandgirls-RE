package ru.bonfiemod.obf;

class mv {
   public final String ruTitle;
   public final String enTitle;
   public final String ru;
   public final String en;
   public mv(String ruTitle, String enTitle, String ru, String en) { this.ruTitle = ruTitle; this.enTitle = enTitle; this.ru = ru; this.en = en; }
   public String ruTitle() { return this.ruTitle; }
   public String enTitle() { return this.enTitle; }
   public String ru() { return this.ru; }
   public String en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mv)) return false; mv o = (mv) other; return java.util.Objects.equals(ruTitle, o.ruTitle) && java.util.Objects.equals(enTitle, o.enTitle) && java.util.Objects.equals(ru, o.ru) && java.util.Objects.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(ruTitle, enTitle, ru, en); }
   @Override public String toString() { return "mv[" + "ruTitle=" + ruTitle + ", " + "enTitle=" + enTitle + ", " + "ru=" + ru + ", " + "en=" + en + "]"; }

}
