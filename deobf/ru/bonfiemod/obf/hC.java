package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public record hC(class_2561 girl, String girlId, String noteKey, long daysAgo, long photo) {
   public boolean hasPhoto() {
      return this.photo != 0L;
   }
}
