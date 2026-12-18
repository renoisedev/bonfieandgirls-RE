package ru.bonfiemod.obf;

class lz {
   public final int primary;
   public final int secondary;
   public final int light;
   public final int deep;
   public final int boardLight;
   public final int boardDark;
   public final int sea;
   public final ly motif;
   public lz(int primary, int secondary, int light, int deep, int boardLight, int boardDark, int sea, ly motif) { this.primary = primary; this.secondary = secondary; this.light = light; this.deep = deep; this.boardLight = boardLight; this.boardDark = boardDark; this.sea = sea; this.motif = motif; }
   public int primary() { return this.primary; }
   public int secondary() { return this.secondary; }
   public int light() { return this.light; }
   public int deep() { return this.deep; }
   public int boardLight() { return this.boardLight; }
   public int boardDark() { return this.boardDark; }
   public int sea() { return this.sea; }
   public ly motif() { return this.motif; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lz)) return false; lz o = (lz) other; return primary == o.primary && secondary == o.secondary && light == o.light && deep == o.deep && boardLight == o.boardLight && boardDark == o.boardDark && sea == o.sea && java.util.Objects.equals(motif, o.motif); }
   @Override public int hashCode() { return java.util.Objects.hash(primary, secondary, light, deep, boardLight, boardDark, sea, motif); }
   @Override public String toString() { return "lz[" + "primary=" + primary + ", " + "secondary=" + secondary + ", " + "light=" + light + ", " + "deep=" + deep + ", " + "boardLight=" + boardLight + ", " + "boardDark=" + boardDark + ", " + "sea=" + sea + ", " + "motif=" + motif + "]"; }

}
