package ru.bonfiemod.obf;

public enum rY {
   SILK,
   SPARK,
   GRACE;

   public int[] dances() {
      int var1 = 0;

      for (int var5 : rX.STYLE) {
         if (var5 == this.ordinal()) {
            var1++;
         }
      }

      int[] var6 = new int[var1];
      int var7 = 0;

      for (int var8 = 0; var8 < rX.STYLE.length; var8++) {
         if (rX.STYLE[var8] == this.ordinal()) {
            var6[var7++] = var8 + 1;
         }
      }

      return var6;
   }

   public static rY of(String girlAssetId) {
      return switch (girlAssetId) {
         case "frenni", "marie", "ballora", "renamon", "goldie", "malo", "miko", "sammy", "nyx", "skelliga" -> GRACE;
         case "fexa", "elora", "nile", "celestia", "ffoxy" -> SILK;
         default -> SPARK;
      };
   }
}
