package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_1352.class_4134;

public class vd extends class_1352 {
   private static final String[] PLEAS = new String[]{
      "bonfie.despair_goal.1", "bonfie.despair_goal.2", "bonfie.despair_goal.3", "bonfie.despair_goal.4", "bonfie.despair_goal.5"
   };
   private int cryTimer;
   private final GirlEntity bonfie;
   private int chatTimer;

   public boolean method_6264() {
      return this.active();
   }

   public void method_6269() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.method_24346(true);
      this.bonfie.method_6179(true);
      this.bonfie.requestAction("cry");
      this.chatTimer = 160;
      this.cryTimer = 100;
   }

   private boolean active() {
      return !this.bonfie.isLyingInBed() && Ed.despairs(this.bonfie) && !Ed.malfunctioning(this.bonfie);
   }

   public void method_6268() {
      this.bonfie.method_5942().method_6340();
      if (--this.cryTimer <= 0) {
         this.cryTimer = 160 + this.bonfie.method_6051().method_43048(120);
         this.bonfie.requestAction("cry");
         if (this.bonfie.method_37908() instanceof class_3218 var1) {
            var1.method_14199(
               class_2398.field_18306, this.bonfie.method_23317(), this.bonfie.method_23323(0.9), this.bonfie.method_23321() - 0.2, 4, 0.12, 0.05, 0.12, 0.0
            );
         }
      }

      if (--this.chatTimer <= 0) {
         this.chatTimer = 240 + this.bonfie.method_6051().method_43048(160);
         this.bonfie.speakToOwner(PLEAS[this.bonfie.method_6051().method_43048(PLEAS.length)], 120);
      }
   }

   public void method_6270() {
      this.bonfie.method_24346(false);
      this.bonfie.method_6179(false);
   }

   public boolean method_6266() {
      return this.active();
   }

   public vd(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.noneOf(class_4134.class));
   }
}
