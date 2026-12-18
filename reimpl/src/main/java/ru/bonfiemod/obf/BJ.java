package ru.bonfiemod.obf;

import net.minecraft.class_3218;

final class BJ {
   final BT scanner;
   final class_3218 world;
   int lastReported = -1;
   final int girlId;

   BJ(BT scanner, class_3218 world, int girlId) {
      this.scanner = scanner;
      this.world = world;
      this.girlId = girlId;
   }
}
