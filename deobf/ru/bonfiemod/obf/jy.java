package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class jy extends iX {
   public static final int ON_BLOCK = 100;

   public jy(int entityId) {
      super("bonfie.sit_choice.title", "bonfie.sit_choice.heading", "bonfie.sit_choice.subtitle", entityId);
   }

   protected void method_25426() {
      this.beginPanel(GirlEntity.SIT_POSE_COUNT + 3, 224);
      this.row("bonfie.sit_choice.random", new class_1799(class_1802.field_8073), b -> this.choose(-1));

      for (int var1 = 0; var1 < GirlEntity.SIT_POSE_COUNT; var1++) {
         int var2 = var1;
         this.row(var1 + "", new class_1799(class_1802.field_8850), b -> this.choose(var2));
      }

      this.row("bonfie.sit_choice.block", new class_1799(class_1802.field_8583), b -> this.choose(100));
      this.row("bonfie.mode_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }

   private void choose(int value) {
      this.sendByte(Ev.SIT_CHOICE, value);
      this.field_22787.method_1507(new iA(this.entityId));
   }
}
