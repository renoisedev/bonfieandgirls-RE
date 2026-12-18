package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class ht extends iX {
   private static final Object[][] RECIPES = new Object[][]{
      {"bonfie.conversion_screen.1", class_1802.field_8620},
      {"bonfie.conversion_screen.2", class_1802.field_8695},
      {"bonfie.conversion_screen.3", class_1802.field_8687},
      {"bonfie.conversion_screen.4", class_1802.field_8477},
      {"bonfie.conversion_screen.5", class_1802.field_22020}
   };

   public ht(int entityId) {
      super("bonfie.conversion_screen.6", "bonfie.conversion_screen.7", "bonfie.conversion_screen.8", entityId);
   }

   protected void method_25426() {
      this.beginPanel(RECIPES.length + 1, 264);

      for (int var1 = 0; var1 < RECIPES.length; var1++) {
         int var2 = var1;
         this.row((String)RECIPES[var1][0], new class_1799((class_1792)RECIPES[var1][1]), b -> this.sendByte(Ev.CONVERT, var2));
      }

      this.row("bonfie.conversion_screen.9", new class_1799(class_1802.field_8449), b -> this.method_25419());
   }
}
