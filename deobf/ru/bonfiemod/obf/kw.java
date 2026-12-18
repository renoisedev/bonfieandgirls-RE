package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public final class kw extends iX implements qV {
   private final String girl;

   protected void method_25426() {
      qU var1 = qW.state(this.girl);
      Iz[] var2 = Iz.values();
      this.beginPanel(var2.length + 2, 220);
      this.row(
         class_2561.method_43471("bonfie.virtual.force_clear"), new class_1799(class_1802.field_17525), b -> qW.sendForce(this.girl, this.entityId, Iz.CLEAR)
      );

      for (Iz var6 : var2) {
         if (var6 != Iz.CLEAR) {
            boolean var7 = var1 != null && var1.weather == var6;
            class_5250 var8 = class_2561.method_43471(var6.nameKey());
            this.row(
               var7 ? class_2561.method_43469("bonfie.virtual.force_now", new Object[]{var8}) : var8,
               new class_1799(kv.icon(var6)),
               b -> qW.sendForce(this.girl, this.entityId, var6)
            );
         }
      }

      this.row(
         "bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ky(this.entityId, this.girl, Ia.WEATHER))
      );
   }

   @Override
   public String virtualGirl() {
      return this.girl;
   }

   public kw(int entityId, String girl) {
      super(
         class_2561.method_43471("bonfie.virtual.force_title"),
         class_2561.method_43471("bonfie.virtual.screen"),
         class_2561.method_43471("bonfie.virtual.force_title"),
         entityId
      );
      this.girl = girlx;
   }
}
