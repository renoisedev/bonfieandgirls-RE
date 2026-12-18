package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.iA;
import ru.bonfiemod.obf.iX;

public class jy extends iX {
   public static final int ON_BLOCK = 100;

   public jy(int entityId) {
      super("bonfie.sit_choice.title", "bonfie.sit_choice.heading", "bonfie.sit_choice.subtitle", entityId);
   }

   protected void method_25426() {
        this.beginPanel(GirlEntity.SIT_POSE_COUNT + 3, 224);
        this.row("bonfie.sit_choice.random", new class_1799((class_1935)class_1802.field_8073), class_41852 -> this.choose(-1));
        for (int i = 0; i < GirlEntity.SIT_POSE_COUNT; ++i) {
            int n = i;
            this.row((String)((Object)("bonfie.sit_choice.pose." + ((int)i))), new class_1799((class_1935)class_1802.field_8850), class_41852 -> this.choose(n));
        }
        this.row("bonfie.sit_choice.block", new class_1799((class_1935)class_1802.field_8583), class_41852 -> this.choose(100));
        this.row("bonfie.mode_screen.4", new class_1799((class_1935)class_1802.field_8449), class_41852 -> this.field_22787.method_1507((class_437)new iA(this.entityId)));
    }

   void choose(int value) {
      this.sendByte(Ev.SIT_CHOICE, value);
      this.field_22787.method_1507(new iA(this.entityId));
   }
}
