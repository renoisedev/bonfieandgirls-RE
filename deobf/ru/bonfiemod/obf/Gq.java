package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_5321;

final class Gq {
   final UUID owner;
   final class_5321<class_1937> world;
   int expiresAt;
   final class_2338 pos;
   int nextLineAt;
   int speakerTurn;

   Gq(class_2338 pos, class_5321<class_1937> world, UUID owner, int now) {
      this.pos = posx;
      this.world = worldx;
      this.owner = ownerx;
      this.expiresAt = now + 6000;
      this.nextLineAt = now + 240;
   }
}
