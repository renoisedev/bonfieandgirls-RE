package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_5481;

record gi(int left, int top, int width, int height, List<class_5481> bodyLines, int controlsTop) {
   int buttonX() {
      return this.left + this.width - 12 - 104;
   }
}
