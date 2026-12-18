package ru.bonfiemod.obf;

import net.minecraft.class_2540;

public record gg(
   int entityId,
   boolean configured,
   String name,
   int age,
   ay gender,
   aB mode,
   int dayOfMonth,
   int realDay,
   int realMonth,
   av favoriteColor,
   at favoriteAnimal,
   aA likesInGirl,
   ax fear,
   au favoriteBiome,
   aw favoriteFood,
   int changesLeft,
   boolean canEdit
) {
   public static gg read(class_2540 buf) {
      return new gg(
         buf.readInt(),
         buf.readBoolean(),
         buf.method_10800(48),
         buf.method_10816(),
         ay.byId(buf.method_10800(16)),
         aB.byId(buf.method_10800(16)),
         buf.method_10816(),
         buf.method_10816(),
         buf.method_10816(),
         av.byId(buf.method_10800(20)),
         at.byId(buf.method_10800(20)),
         aA.byId(buf.method_10800(20)),
         ax.byId(buf.method_10800(20)),
         au.byId(buf.method_10800(20)),
         aw.byId(buf.method_10800(20)),
         buf.method_10816(),
         buf.readBoolean()
      );
   }
}
