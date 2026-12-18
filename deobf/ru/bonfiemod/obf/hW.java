package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public final class hW extends iX {
   private final boolean fromDance;
   private int listeningLane = -1;
   private static final String[] LANES = new String[]{
      "bonfie.guitar.controls.left", "bonfie.guitar.controls.down", "bonfie.guitar.controls.up", "bonfie.guitar.controls.right"
   };

   protected void method_25426() {
      this.beginPanel(6, 270);

      for (int var1 = 0; var1 < 4; var1++) {
         int var2 = var1;
         Object var3 = this.listeningLane == var1 ? class_2561.method_43471("bonfie.guitar.controls.waiting") : cI.guitarKeyName(var1);
         this.row(
            class_2561.method_43469("bonfie.guitar.controls.binding", new Object[]{class_2561.method_43471(LANES[var1]), var3}),
            new class_1799(class_1802.field_8643),
            b -> {
               this.listeningLane = var2;
               this.method_41843();
            }
         );
      }

      this.row("bonfie.guitar.controls.reset", new class_1799(class_1802.field_8857), b -> {
         cI.resetGuitarKeys();
         this.listeningLane = -1;
         this.method_41843();
      });
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.method_25419());
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.listeningLane < 0) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         if (keyCode == 256) {
            this.listeningLane = -1;
         } else if (cI.isGuitarKeyValid(keyCode)) {
            cI.setGuitarKey(this.listeningLane, keyCode);
            this.listeningLane = -1;
         }

         this.method_41843();
         return true;
      }
   }

   public hW(int entityId) {
      this(entityId, false);
   }

   public hW(int entityId, boolean fromDance) {
      super("bonfie.guitar.controls", speakerName(entityId), "bonfie.guitar.controls.hint", entityId);
      this.fromDance = fromDancex;
   }

   public void method_25419() {
      cI.flush();
      if (this.field_22787 != null) {
         this.field_22787.method_1507((class_437)(this.fromDance ? new hx(this.entityId) : new hX(this.entityId)));
      }
   }
}
