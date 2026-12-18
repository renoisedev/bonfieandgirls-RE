package ru.bonfiemod.obf;

final class Bu {
   int losses;
   final byte[] girl;
   int streak;
   int wins;
   int draws;
   final byte[] outcome;
   final boolean[] judged = new boolean[6];
   int nextLine;

   Bu(int seed) {
      this.outcome = new byte[6];
      this.girl = Bz.girlSigns(seed);
   }
}
