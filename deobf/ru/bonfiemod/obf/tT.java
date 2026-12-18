package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieMode;

public final class tT {
   public static final int LIMITED_BELOW = 30;

   public static boolean modeAvailable(int integrity, BonfieMode mode) {
      if (limited(integrity)) {
         switch (mode) {
            case FOLLOW:
            case GUARD:
            case WANDER:
            case REST:
               break;
            default:
               return false;
         }
      }

      return true;
   }

   public static boolean limited(int integrity) {
      return integrity < 30;
   }

   private tT() {
   }
}
