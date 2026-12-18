package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public record Ln(BodyFactory type, int copy) {
   public Ln(BodyFactory type, int copy) {
      if (copy >= 0 && copy < 2) {
         this.type = type;
         this.copy = copy;
      } else {
         throw new IllegalArgumentException("Нет такой линии фермы");
      }
   }
}
