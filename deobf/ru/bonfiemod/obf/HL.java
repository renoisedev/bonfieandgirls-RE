package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2487;

public final class HL {
   private class_1799 ring;
   private class_1799 amulet = class_1799.field_8037;
   private boolean worldFame;

   public boolean hasAmulet() {
      return !this.amulet.method_7960();
   }

   private void writeNbt(class_2487 nbt) {
      if (!this.amulet.method_7960()) {
         nbt.method_10566("Amulet", this.amulet.method_7972().method_7953(new class_2487()));
      }

      if (!this.ring.method_7960()) {
         nbt.method_10566("Ring", this.ring.method_7972().method_7953(new class_2487()));
      }

      nbt.method_10556("Fame", this.worldFame);
   }

   public boolean hasRing() {
      return !this.ring.method_7960();
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      this.writeNbt(var1);
      return var1;
   }

   private static HL fromNbt(class_2487 nbt) {
      HL var1 = new HL();
      if (nbt.method_10545("Amulet")) {
         var1.amulet = class_1799.method_7915(nbt.method_10562("Amulet"));
      }

      if (nbt.method_10545("Ring")) {
         var1.ring = class_1799.method_7915(nbt.method_10562("Ring"));
      }

      var1.worldFame = nbt.method_10577("Fame");
      return var1;
   }

   public HL() {
      this.ring = class_1799.field_8037;
   }

   public class_1799 getAmulet() {
      return this.amulet;
   }

   public class_1799 getRing() {
      return this.ring;
   }

   public boolean hasWorldFame() {
      return this.worldFame;
   }
}
