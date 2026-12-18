package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import ru.bonfiemod.obf.cC;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.jI;
import ru.bonfiemod.obf.kI;

public final class hl extends iX {
   final boolean sammy;

   public hl(int entityId) {
      super("bonfie.circus.mechanics.title", speakerName(entityId), "bonfie.circus.mechanics.sub", entityId);
      this.sammy = companionVariant(entityId) == CompanionVariant.SAMMY;
   }

   protected void method_25426() {
        class_1792[] class_1792Array;
        String[] stringArray;
        this.beginPanel(7, 280);
        if (this.sammy) {
            String[] stringArray2 = new String[5];
            stringArray2[0] = "cups";
            stringArray2[1] = "catch";
            stringArray2[2] = "cloth";
            stringArray2[3] = "rest";
            stringArray = stringArray2;
            stringArray2[4] = "mirror";
        } else {
            String[] stringArray3 = new String[5];
            stringArray3[0] = "spring";
            stringArray3[1] = "fuse";
            stringArray3[2] = "tag";
            stringArray3[3] = "switch";
            stringArray = stringArray3;
            stringArray3[4] = "meter";
        }
        String[] stringArray4 = stringArray;
        if (this.sammy) {
            class_1792[] class_1792Array2 = new class_1792[5];
            class_1792Array2[0] = class_1802.field_27063;
            class_1792Array2[1] = class_1802.field_8107;
            class_1792Array2[2] = class_1802.field_19045;
            class_1792Array2[3] = class_1802.field_8557;
            class_1792Array = class_1792Array2;
            class_1792Array2[4] = class_1802.field_8694;
        } else {
            class_1792[] class_1792Array3 = new class_1792[5];
            class_1792Array3[0] = class_1802.field_8777;
            class_1792Array3[1] = class_1802.field_8626;
            class_1792Array3[2] = class_1802.field_8073;
            class_1792Array3[3] = class_1802.field_8619;
            class_1792Array = class_1792Array3;
            class_1792Array3[4] = class_1802.field_8643;
        }
        class_1792[] class_1792Array4 = class_1792Array;
        String callSite = ("bonfie." + ((String)(this.sammy ? "sammy" : "poppi")) + ".mechanics.");
        for (int i = 0; i < stringArray4.length; ++i) {
            String string = stringArray4[i];
            this.hintRow((String)((Object)callSite) + string, (String)((Object)(((String)((Object)callSite)) + (string) + ".hint")), new class_1799((class_1935)class_1792Array4[i]), class_41852 -> {
                if (string.equals("switch")) {
                    cC.request(this.entityId, "remote");
                    return;
                }
                if (string.equals("cups") || string.equals("meter")) {
                    this.field_22787.method_1507((class_437)new kI(this.entityId, string));
                    cC.request(this.entityId, string);
                } else {
                    cC.request(this.entityId, string);
                    if (string.equals("tag") || string.equals("mirror") || string.equals("rest")) {
                        this.field_22787.method_1507(null);
                    }
                }
            });
        }
        this.row("bonfie.circus.cancel", new class_1799((class_1935)class_1802.field_8077), class_41852 -> cC.request(this.entityId, "cancel"));
        this.row("bonfie.settings_screen.14", new class_1799((class_1935)class_1802.field_8449), class_41852 -> this.field_22787.method_1507((class_437)new jI(this.entityId)));
    }
}
