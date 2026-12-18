package ru.bonfiemod.obf;

enum iN {
   HEARTS("bonfie.novel.particles_hearts"),
   PURPLE_PETALS("bonfie.novel.particles_petals"),
   STARS("bonfie.novel.particles_stars");
   // $VF: synthetic field
   private static final iN[] $VALUES = $values();
   private final String nameKey;

   private static iN byId(int id) {
      iN[] var1 = values();
      return var1[Math.floorMod(id, var1.length)];
   }

   private iN(String var3) {
      this.nameKey = var3;
   }
}
