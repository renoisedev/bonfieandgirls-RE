package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

final class BS {
   long sumZ;
   boolean covered;
   int maxY;
   int maxX;
   final List<Integer> floorCells;
   int minX = Integer.MAX_VALUE;
   boolean hasEntrance;
   int minY = Integer.MAX_VALUE;
   int maxZ;
   boolean touchesEdge;
   int cells;
   int storey;
   int minZ = Integer.MAX_VALUE;
   long sumX;

   private BS() {
      this.maxX = Integer.MIN_VALUE;
      this.maxY = Integer.MIN_VALUE;
      this.maxZ = Integer.MIN_VALUE;
      this.covered = true;
      this.floorCells = new ArrayList<>();
   }
}
