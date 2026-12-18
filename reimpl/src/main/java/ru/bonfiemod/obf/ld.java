package ru.bonfiemod.obf;

class ld {
   public final double distance;
   public final int tile;
   public final boolean side;
   public ld(double distance, int tile, boolean side) { this.distance = distance; this.tile = tile; this.side = side; }
   public double distance() { return this.distance; }
   public int tile() { return this.tile; }
   public boolean side() { return this.side; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ld)) return false; ld o = (ld) other; return distance == o.distance && tile == o.tile && side == o.side; }
   @Override public int hashCode() { return java.util.Objects.hash(distance, tile, side); }
   @Override public String toString() { return "ld[" + "distance=" + distance + ", " + "tile=" + tile + ", " + "side=" + side + "]"; }

}
