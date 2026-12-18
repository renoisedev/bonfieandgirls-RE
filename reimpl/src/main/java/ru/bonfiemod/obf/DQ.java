package ru.bonfiemod.obf;

class DQ {
   public final int[] board;
   public final int enPassant;
   public final boolean playerKing;
   public final boolean girlKing;
   public final boolean pa;
   public final boolean ph;
   public final boolean ga;
   public final boolean gh;
   public DQ(int[] board, int enPassant, boolean playerKing, boolean girlKing, boolean pa, boolean ph, boolean ga, boolean gh) { this.board = board; this.enPassant = enPassant; this.playerKing = playerKing; this.girlKing = girlKing; this.pa = pa; this.ph = ph; this.ga = ga; this.gh = gh; }
   public int[] board() { return this.board; }
   public int enPassant() { return this.enPassant; }
   public boolean playerKing() { return this.playerKing; }
   public boolean girlKing() { return this.girlKing; }
   public boolean pa() { return this.pa; }
   public boolean ph() { return this.ph; }
   public boolean ga() { return this.ga; }
   public boolean gh() { return this.gh; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof DQ)) return false; DQ o = (DQ) other; return java.util.Arrays.equals(board, o.board) && enPassant == o.enPassant && playerKing == o.playerKing && girlKing == o.girlKing && pa == o.pa && ph == o.ph && ga == o.ga && gh == o.gh; }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(board), enPassant, playerKing, girlKing, pa, ph, ga, gh); }
   @Override public String toString() { return "DQ[" + "board=" + java.util.Arrays.toString(board) + ", " + "enPassant=" + enPassant + ", " + "playerKing=" + playerKing + ", " + "girlKing=" + girlKing + ", " + "pa=" + pa + ", " + "ph=" + ph + ", " + "ga=" + ga + ", " + "gh=" + gh + "]"; }

}
