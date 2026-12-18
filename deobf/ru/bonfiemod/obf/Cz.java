package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1813;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import net.minecraft.class_1792.class_1793;

public final class Cz extends class_1813 {
   private final boolean roxy;

   public boolean isRoxy() {
      return this.roxy;
   }

   public class_2561 method_7864(class_1799 stack) {
      return super.method_7864(stack).method_27661().method_27694(style -> style.method_36139(this.roxy ? 8317002 : 12417269));
   }

   public Cz(int signal, class_3414 sound, class_1793 settings, int seconds, boolean roxy) {
      super(signal, sound, settings, seconds);
      this.roxy = roxyx;
   }
}
