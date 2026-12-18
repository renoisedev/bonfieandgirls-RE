package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class iY extends iX {
   public iY(int entityId) {
      super("bonfie.performance.title", "bonfie.performance.title", "bonfie.performance.hint", entityId);
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new ju(this.entityId));
      }
   }

   protected void method_25426() {
      this.beginPanel(dk.values().length + 4, 255);
      this.row("bonfie.performance.preset_fast", new class_1799(class_1802.field_8153), b -> {
         dl.preset(false);
         this.rebuild();
      });
      this.row("bonfie.performance.preset_full", new class_1799(class_1802.field_8477), b -> {
         dl.preset(true);
         this.rebuild();
      });
      this.row(class_2561.method_43469("bonfie.performance.distance", new Object[]{dl.modelDistance()}), new class_1799(class_1802.field_27070), b -> {
         dl.cycleDistance();
         this.rebuild();
      });

      for (dk var4 : dk.values()) {
         this.row(
            class_2561.method_43469(
               "bonfie.performance.option",
               new Object[]{
                  class_2561.method_43471(var4.titleKey()), class_2561.method_43471(dl.enabled(var4) ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")
               }
            ),
            new class_1799(class_1802.field_8619),
            b -> {
               dl.toggle(var4);
               this.rebuild();
            }
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8107), b -> this.method_25419());
   }
}
