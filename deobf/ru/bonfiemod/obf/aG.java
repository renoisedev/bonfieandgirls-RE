package ru.bonfiemod.obf;

import java.util.UUID;

record aG(UUID ownerId, GirlEntity girl, String girlId, long worldDay, long startedAt, int girlAgeMonths, boolean playerBirthday, boolean ready) {
   aG markReady() {
      return new aG(this.ownerId, this.girl, this.girlId, this.worldDay, this.startedAt, this.girlAgeMonths, this.playerBirthday, true);
   }
}
