package ru.bonfiemod.obf;

class mp {
   public final String titleRu;
   public final String titleEn;
   public final String shot;
   public final String[] ru;
   public final String[] en;
   public mp(String titleRu, String titleEn, String shot, String[] ru, String[] en) { this.titleRu = titleRu; this.titleEn = titleEn; this.shot = shot; this.ru = ru; this.en = en; }
   public String titleRu() { return this.titleRu; }
   public String titleEn() { return this.titleEn; }
   public String shot() { return this.shot; }
   public String[] ru() { return this.ru; }
   public String[] en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mp)) return false; mp o = (mp) other; return java.util.Objects.equals(titleRu, o.titleRu) && java.util.Objects.equals(titleEn, o.titleEn) && java.util.Objects.equals(shot, o.shot) && java.util.Arrays.equals(ru, o.ru) && java.util.Arrays.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(titleRu, titleEn, shot, java.util.Arrays.hashCode(ru), java.util.Arrays.hashCode(en)); }
   @Override public String toString() { return "mp[" + "titleRu=" + titleRu + ", " + "titleEn=" + titleEn + ", " + "shot=" + shot + ", " + "ru=" + java.util.Arrays.toString(ru) + ", " + "en=" + java.util.Arrays.toString(en) + "]"; }

}
