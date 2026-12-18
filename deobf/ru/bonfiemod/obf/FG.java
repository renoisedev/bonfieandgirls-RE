package ru.bonfiemod.obf;

public final class FG {
   public static int dashDirection(boolean forward, boolean backward, boolean left, boolean right) {
      if (left != right) {
         return left ? 2 : 3;
      } else {
         return backward && !forward ? 1 : 0;
      }
   }

   public static FF resolve(boolean suspended, boolean sneak, boolean conflictingSneak, boolean jump, boolean upKey, boolean downKey, boolean active) {
      suspended |= sneak && conflictingSneak;
      jump &= !suspended;
      boolean var7 = active && !suspended && (jump || upKey);
      boolean var8 = active && !suspended && downKey;
      return new FF(suspended, jump, (var7 ? 1 : 0) - (var8 ? 1 : 0), var7 || var8);
   }

   private FG() {
   }
}
