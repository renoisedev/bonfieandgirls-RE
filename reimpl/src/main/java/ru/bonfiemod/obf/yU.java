package ru.bonfiemod.obf;

import java.util.UUID;

final class yU {
   final UUID owner;
   int level;
   int looked;
   int away;
   final long until;

   yU(UUID owner, long until) {
      this.owner = owner;
      this.until = until;
   }
}
