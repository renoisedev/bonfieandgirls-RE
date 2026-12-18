package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_1352.class_4134;

public class wb extends class_1352 {
   private final GirlEntity bonfie;
   private int repathTimer;
   private static final String[] FLEE_LINES = new String[]{
      "bonfie.malfunction_flee_goal.1",
      "bonfie.malfunction_flee_goal.2",
      "bonfie.malfunction_flee_goal.3",
      "bonfie.malfunction_flee_goal.4",
      "bonfie.malfunction_flee_goal.5"
   };
   private int chatTimer;

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   private boolean ownerHoldsRoses(class_1309 owner) {
      return owner.method_6047().method_31574(class_1802.field_17527) || owner.method_6079().method_31574(class_1802.field_17527);
   }

   public boolean method_6264() {
      if (!Ed.malfunctioning(this.bonfie)) {
         return false;
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         return var1 != null && var1.method_5805() && !this.ownerHoldsRoses(var1);
      }
   }

   public wb(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (var1 != null) {
         this.bonfie.method_5988().method_35111(var1);
         if (--this.chatTimer <= 0) {
            this.chatTimer = 160 + this.bonfie.method_6051().method_43048(120);
            this.bonfie.speakToOwner(FLEE_LINES[this.bonfie.method_6051().method_43048(FLEE_LINES.length)], 100);
         }

         if (--this.repathTimer <= 0) {
            this.repathTimer = 10;
            class_243 var2 = this.bonfie.method_19538().method_1020(var1.method_19538());
            if (var2.method_1027() < 1.0E-4) {
               var2 = new class_243(1.0, 0.0, 0.0);
            }

            class_243 var3 = this.bonfie.method_19538().method_1019(var2.method_1029().method_1021(10.0));
            this.bonfie.method_5942().method_6337(var3.field_1352, var3.field_1351, var3.field_1350, 1.5);
         }
      }
   }

   public void method_6269() {
      this.bonfie.method_24346(false);
      this.bonfie.method_6179(false);
      this.bonfie.method_5980(null);
      this.bonfie.method_19540(false);
      this.chatTimer = 0;
      this.repathTimer = 0;
   }
}
