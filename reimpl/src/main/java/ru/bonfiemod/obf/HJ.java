package ru.bonfiemod.obf;

import java.util.List;
import java.util.UUID;
import ru.bonfiemod.survival.SecretEvent;
import ru.bonfiemod.survival.SurvivalEvent;

final class HJ {
   final List<HI> recalls;
   final HH script;
   final long startedAt;
   final SecretEvent secret;
   boolean ready;
   final boolean real;
   final SurvivalEvent milestone;
   final GirlEntity girl;
   final UUID ownerId;

   HJ(UUID ownerId, GirlEntity girl, HH script, SurvivalEvent milestone, SecretEvent secret, List<HI> recalls, boolean real, long startedAt) {
      this.ownerId = ownerId;
      this.girl = girl;
      this.script = script;
      this.milestone = milestone;
      this.secret = secret;
      this.recalls = recalls;
      this.real = real;
      this.startedAt = startedAt;
   }
}
