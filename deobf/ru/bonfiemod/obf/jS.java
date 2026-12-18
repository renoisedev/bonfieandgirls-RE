package ru.bonfiemod.obf;

record jS(String titleKey, int progress, int goal, boolean done) {
   jS(String titleKey, int progress, int goal) {
      this(titleKeyx, Math.min(progressx, goalx), goalx, progressx >= goalx);
   }
}
