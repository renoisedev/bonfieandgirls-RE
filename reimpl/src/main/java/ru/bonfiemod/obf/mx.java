package ru.bonfiemod.obf;

public class mx {
   public final String author;
   public final String ru;
   public final String en;
   public mx(String author, String ru, String en) { this.author = author; this.ru = ru; this.en = en; }
   public String author() { return this.author; }
   public String ru() { return this.ru; }
   public String en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mx)) return false; mx o = (mx) other; return java.util.Objects.equals(author, o.author) && java.util.Objects.equals(ru, o.ru) && java.util.Objects.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(author, ru, en); }
   @Override public String toString() { return "mx[" + "author=" + author + ", " + "ru=" + ru + ", " + "en=" + en + "]"; }

}
