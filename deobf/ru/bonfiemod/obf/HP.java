package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;

public enum HP {
   CAMP("camp"),
   PALACE("palace"),
   CITADEL("citadel"),
   RUINS("ruins"),
   MINE("mine"),
   TOMB("tomb"),
   STONES("stones");

   public final String nameKey;
   // $VF: synthetic field
   private static final HP[] $VALUES = $values();
   public final class_2960 loot;
   public final String id;

   private HP(String var3) {
      this.id = var3;
      this.loot = new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","chests/virtual_">(var3));
      this.nameKey = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.virtual.chest.">(var3);
   }

   static HP byKey(String key) {
      for (HP var4 : values()) {
         if (var4.nameKey.equals(key)) {
            return var4;
         }
      }

      return null;
   }
}
