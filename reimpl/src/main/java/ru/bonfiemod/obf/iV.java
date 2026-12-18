package ru.bonfiemod.obf;

public class iV {
   public final int accent;
   public final int accentDim;
   public final int panelTop;
   public final int panelBot;
   public final int border;
   public final int title;
   public final int subtitle;
   public final int label;
   public final int rowBg;
   public final int rowBgHover;
   public final String deco;
   public iV(int accent, int accentDim, int panelTop, int panelBot, int border, int title, int subtitle, int label, int rowBg, int rowBgHover, String deco) { this.accent = accent; this.accentDim = accentDim; this.panelTop = panelTop; this.panelBot = panelBot; this.border = border; this.title = title; this.subtitle = subtitle; this.label = label; this.rowBg = rowBg; this.rowBgHover = rowBgHover; this.deco = deco; }
   public int accent() { return this.accent; }
   public int accentDim() { return this.accentDim; }
   public int panelTop() { return this.panelTop; }
   public int panelBot() { return this.panelBot; }
   public int border() { return this.border; }
   public int title() { return this.title; }
   public int subtitle() { return this.subtitle; }
   public int label() { return this.label; }
   public int rowBg() { return this.rowBg; }
   public int rowBgHover() { return this.rowBgHover; }
   public String deco() { return this.deco; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof iV)) return false; iV o = (iV) other; return accent == o.accent && accentDim == o.accentDim && panelTop == o.panelTop && panelBot == o.panelBot && border == o.border && title == o.title && subtitle == o.subtitle && label == o.label && rowBg == o.rowBg && rowBgHover == o.rowBgHover && java.util.Objects.equals(deco, o.deco); }
   @Override public int hashCode() { return java.util.Objects.hash(accent, accentDim, panelTop, panelBot, border, title, subtitle, label, rowBg, rowBgHover, deco); }
   @Override public String toString() { return "iV[" + "accent=" + accent + ", " + "accentDim=" + accentDim + ", " + "panelTop=" + panelTop + ", " + "panelBot=" + panelBot + ", " + "border=" + border + ", " + "title=" + title + ", " + "subtitle=" + subtitle + ", " + "label=" + label + ", " + "rowBg=" + rowBg + ", " + "rowBgHover=" + rowBgHover + ", " + "deco=" + deco + "]"; }

}
