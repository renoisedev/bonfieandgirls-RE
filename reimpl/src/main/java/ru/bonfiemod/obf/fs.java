package ru.bonfiemod.obf;

import java.util.List;

public class fs {
   public final List<fr> rows;
   public final int total;
   public final int page;
   public final int pages;
   public final boolean moderator;
   public fs(List<fr> rows, int total, int page, int pages, boolean moderator) { this.rows = rows; this.total = total; this.page = page; this.pages = pages; this.moderator = moderator; }
   public List<fr> rows() { return this.rows; }
   public int total() { return this.total; }
   public int page() { return this.page; }
   public int pages() { return this.pages; }
   public boolean moderator() { return this.moderator; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fs)) return false; fs o = (fs) other; return java.util.Objects.equals(rows, o.rows) && total == o.total && page == o.page && pages == o.pages && moderator == o.moderator; }
   @Override public int hashCode() { return java.util.Objects.hash(rows, total, page, pages, moderator); }
   @Override public String toString() { return "fs[" + "rows=" + rows + ", " + "total=" + total + ", " + "page=" + page + ", " + "pages=" + pages + ", " + "moderator=" + moderator + "]"; }

}
