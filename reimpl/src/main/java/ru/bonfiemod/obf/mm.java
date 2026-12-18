package ru.bonfiemod.obf;

public class mm {
   public final String titleRu;
   public final String titleEn;
   public final String ru;
   public final String en;
   public mm(String titleRu, String titleEn, String ru, String en) { this.titleRu = titleRu; this.titleEn = titleEn; this.ru = ru; this.en = en; }
   public String titleRu() { return this.titleRu; }
   public String titleEn() { return this.titleEn; }
   public String ru() { return this.ru; }
   public String en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mm)) return false; mm o = (mm) other; return java.util.Objects.equals(titleRu, o.titleRu) && java.util.Objects.equals(titleEn, o.titleEn) && java.util.Objects.equals(ru, o.ru) && java.util.Objects.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(titleRu, titleEn, ru, en); }
   @Override public String toString() { return "mm[" + "titleRu=" + titleRu + ", " + "titleEn=" + titleEn + ", " + "ru=" + ru + ", " + "en=" + en + "]"; }

}
