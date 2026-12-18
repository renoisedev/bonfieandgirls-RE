package ru.bonfiemod.obf;

import ru.bonfiemod.entity.tech.TechFault;

public final class nd {
   private nd() {
   }

   public static nb create(TechFault fault) {
      return (nb)(switch (fault) {
         case MEMORY -> new mS();
         case SPEECH -> new mT();
         case VISION -> new mU();
         case REACTOR -> new mQ();
         case HEART -> new mP();
         case COOLING -> new mO();
         case PRESSURE -> new mY();
         case BALANCE -> new mW();
         case JOINT -> new mX();
         case GEARS -> new mK();
         case SERVO -> new mL();
         case WIRING -> new mM();
      });
   }
}
