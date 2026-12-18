package ru.bonfiemod.obf;

public record ap(int sweets, int decor, int cake, int noise, int tier) {
   public static final int SWEETS_NONE = 0;
   public static final int SWEETS_ENOUGH = 2;
   public static final int DECOR_SOME = 1;
   public static final int DECOR_NONE = 0;
   public static final int DECOR_FULL = 2;
   public static final int TIER_PERFECT = 0;
   public static final int NOISE_SOME = 1;
   public static final int SWEETS_FEW = 1;
   public static final int NOISE_LOTS = 2;
   public static final int TIER_GOOD = 1;
   public static final int TIER_PLAIN = 2;
   public static final int TIER_SAD = 3;
   public static final int SWEETS_MANY = 3;
   public static final int NOISE_NONE = 0;

   public boolean celebrationSucceeded() {
      return this.tier <= 1;
   }

   public static ap unpack(int value) {
      return new ap(value & 3, value >> 2 & 3, value >> 4 & 1, value >> 5 & 3, value >> 7 & 3);
   }

   public static int tierOf(int festivity) {
      if (festivity >= 90) {
         return 0;
      } else if (festivity >= 70) {
         return 1;
      } else {
         return festivity >= 40 ? 2 : 3;
      }
   }

   public static ap of(aJ birthday, int tier) {
      int var2 = birthday.getSweetsGiven();
      byte var3;
      if (var2 <= 0) {
         var3 = 0;
      } else if (var2 <= 2) {
         var3 = 1;
      } else if (var2 <= 5) {
         var3 = 2;
      } else {
         var3 = 3;
      }

      int var4 = birthday.getDecorations();
      int var5 = var4 <= 0 ? 0 : (var4 >= 3 ? 2 : 1);
      int var6 = birthday.getWhistleUses() + birthday.getFireworkShows() * 2;
      int var7 = var6 <= 0 ? 0 : (var6 >= 3 ? 2 : 1);
      return new ap(var3, var5, birthday.isCakePlaced() ? 1 : 0, var7, Math.max(0, Math.min(3, tierx)));
   }

   public int packed() {
      return this.sweets & 3 | (this.decor & 3) << 2 | (this.cake & 1) << 4 | (this.noise & 3) << 5 | (this.tier & 3) << 7;
   }
}
