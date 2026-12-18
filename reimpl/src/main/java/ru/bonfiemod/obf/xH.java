package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2487;

public final class xH {
   class_2487 saved = new class_2487();

   public long readyAt(String action) {
      return this.saved.method_10537("ready_" + (action));
   }

   void cooldown(String action, long now, int seconds) {
      this.saved.method_10544("ready_" + (action), now + seconds * 20L);
   }

   public int count(String event) {
      return this.saved.method_10550("count_" + (event));
   }

   public void write(class_2487 nbt) {
      nbt.method_10566("AriSieraAbilities", this.saved.method_10553());
   }

   void add(String event, int amount) {
      this.saved
         .method_10569(
            "count_" + (event), Math.max(0, this.count(event) + amount)
         );
   }

   public void read(class_2487 nbt) {
      this.saved = nbt.method_10562("AriSieraAbilities").method_10553();
   }
}
