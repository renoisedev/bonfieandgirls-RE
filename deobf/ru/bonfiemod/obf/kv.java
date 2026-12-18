package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class kv extends iX implements qV {
   private final String girl;

   @Override
   public String virtualGirl() {
      return this.girl;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static class_1792 icon(Iz weather) {
      return switch (ku.$SwitchMap$ru$bonfiemod$virtual$VirtualWeather[weather.ordinal()]) {
         case 1 -> class_1802.field_17525;
         case 2 -> class_1802.field_8434;
         case 3 -> class_1802.field_8705;
         case 4 -> class_1802.field_8273;
         case 5 -> class_1802.field_19044;
         case 6 -> class_1802.field_19050;
         case 7 -> class_1802.field_8330;
         case 8 -> class_1802.field_8137;
         case 9 -> class_1802.field_8543;
         case 10 -> class_1802.field_42696;
         case 11 -> class_1802.field_28659;
         case 12 -> class_1802.field_27063;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public kv(int entityId, String girl) {
      super(
         class_2561.method_43471("bonfie.virtual.cycle_title"),
         class_2561.method_43471("bonfie.virtual.screen"),
         class_2561.method_43471("bonfie.virtual.cycle_title"),
         entityId
      );
      this.girl = girlx;
   }

   protected void method_25426() {
      qU var1 = qW.state(this.girl);
      Iz[] var2 = Iz.values();
      this.beginPanel(var2.length + 1, 200);

      for (Iz var6 : var2) {
         boolean var7 = var1 != null && var1.settings.inCycle(var6);
         this.row(
            class_2561.method_43469(
               "bonfie.virtual.row",
               new Object[]{class_2561.method_43471(var6.nameKey()), class_2561.method_43471(var7 ? "bonfie.virtual.on" : "bonfie.virtual.off")}
            ),
            new class_1799(icon(var6)),
            b -> qW.sendCycle(this.girl, this.entityId, var6)
         );
      }

      this.row(
         "bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ky(this.entityId, this.girl, Ia.WEATHER))
      );
   }
}
