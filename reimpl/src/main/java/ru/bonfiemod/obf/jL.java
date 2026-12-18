package ru.bonfiemod.obf;

import ru.bonfiemod.entity.companion.GirlStyle;

class jL {
   public final GirlStyle style;
   public final int variant;
   public final GirlEntity preview;
   public jL(GirlStyle style, int variant, GirlEntity preview) { this.style = style; this.variant = variant; this.preview = preview; }
   public GirlStyle style() { return this.style; }
   public int variant() { return this.variant; }
   public GirlEntity preview() { return this.preview; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jL)) return false; jL o = (jL) other; return java.util.Objects.equals(style, o.style) && variant == o.variant && java.util.Objects.equals(preview, o.preview); }
   @Override public int hashCode() { return java.util.Objects.hash(style, variant, preview); }
   @Override public String toString() { return "jL[" + "style=" + style + ", " + "variant=" + variant + ", " + "preview=" + preview + "]"; }

}
