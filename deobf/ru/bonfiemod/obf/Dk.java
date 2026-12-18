package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import ru.bonfiemod.memory.MemoryKind;

public record Dk(MemoryKind kind, long day, String dimension, class_2338 pos, long photo) {
   public boolean hasPhoto() {
      return this.photo != 0L;
   }

   public int weight() {
      return this.kind.getWeight();
   }

   public Dk(MemoryKind kind, long day, String dimension, class_2338 pos) {
      this(kindx, dayx, dimensionx, posx, 0L);
   }
}
