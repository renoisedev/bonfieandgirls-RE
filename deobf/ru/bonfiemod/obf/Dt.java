package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public record Dt(String event, class_2561 arg) {
   public static final Dt MOVE = new Dt("move", null);

   public static Dt of(String event) {
      return new Dt(eventx, null);
   }
}
