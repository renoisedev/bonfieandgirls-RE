package ru.bonfiemod.obf;

import net.minecraft.class_2540;

public record gj(
   int entityId,
   byte stage,
   String ownerName,
   int age,
   int girlAgeMonths,
   av favoriteColor,
   at favoriteAnimal,
   boolean hasMemory,
   byte choice,
   boolean playerBirthday,
   int facts
) {
   public static gj read(class_2540 buf) {
      return new gj(
         buf.readInt(),
         buf.readByte(),
         buf.method_10800(48),
         buf.method_10816(),
         buf.method_10816(),
         av.byId(buf.method_10800(20)),
         at.byId(buf.method_10800(20)),
         buf.readBoolean(),
         buf.readByte(),
         buf.readBoolean(),
         buf.method_10816()
      );
   }
}
