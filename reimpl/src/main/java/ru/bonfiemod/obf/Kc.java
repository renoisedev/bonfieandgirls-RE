package ru.bonfiemod.obf;

public final class Kc {
   public boolean plaza;
   public boolean beach;
   public double slope;
   public boolean stream;
   public boolean fall;
   public int caveTop;
   public boolean rocky;
   public int water;
   public boolean land;
   public double swamp;
   public int waterKind;
   public boolean mudBank;
   public boolean azalea;
   public double forest;
   public boolean dam;
   public boolean river;
   public boolean empty;
   public int x;
   public int field;
   public boolean cherry;
   public int z;
   public int ground;
   public int surface;
   public double waterDist;
   public double volcano;
   public double meadow;
   public double mountain;

   public boolean hasWater() {
      return this.water > this.ground;
   }
}
