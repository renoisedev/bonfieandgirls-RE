package ru.bonfiemod.obf;

import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_2960;
import net.minecraft.class_3414;

public final class kJ {
   private static final class_3414 SELECT = class_3414.method_47908(new class_2960("bonfie", "ui.companion.select"));
   private static final class_3414 BACK = class_3414.method_47908(new class_2960("bonfie", "ui.companion.back"));

   private kJ() {
   }

   public static void play(class_1144 manager, boolean back) {
      manager.method_4873(class_1109.method_4757(back ? BACK : SELECT, 1.0F, 0.38F));
   }
}
