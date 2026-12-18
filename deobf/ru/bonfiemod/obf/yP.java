package ru.bonfiemod.obf;

import net.minecraft.class_2487;

public final class yP {
   private int charges;
   private class_2487 ready = new class_2487();
   private long chargedUntil;
   private class_2487 counts = new class_2487();

   public long chargedUntil() {
      return this.chargedUntil;
   }

   public void read(class_2487 nbt) {
      class_2487 var2 = nbt.method_10562("MobGirlsAbilities");
      this.ready = new class_2487();
      this.counts = new class_2487();

      for (String var4 : var2.method_10562("Ready").method_10541()) {
         if (var4.matches("[a-z_]{1,64}")) {
            this.ready.method_10544(var4, Math.max(0L, Math.min(4503599627370496L, var2.method_10562("Ready").method_10537(var4))));
         }
      }

      for (String var6 : var2.method_10562("Counts").method_10541()) {
         if (var6.matches("[a-z_]{1,64}")) {
            this.counts.method_10569(var6, Math.max(0, Math.min(1000000, var2.method_10562("Counts").method_10550(var6))));
         }
      }

      this.charges = Math.max(0, Math.min(5, var2.method_10550("Charges")));
      this.chargedUntil = Math.max(0L, Math.min(4503599627370496L, var2.method_10537("ChargedUntil")));
   }

   private void add(String event, int amount) {
      this.counts.method_10569(event, Math.max(0, Math.min(1000000, this.count(event) + amount)));
   }

   public long readyAt(String action) {
      return this.ready.method_10537(action);
   }

   public int charges() {
      return this.charges;
   }

   public void write(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      var2.method_10566("Ready", this.ready.method_10553());
      var2.method_10566("Counts", this.counts.method_10553());
      var2.method_10569("Charges", this.charges);
      var2.method_10544("ChargedUntil", this.chargedUntil);
      nbt.method_10566("MobGirlsAbilities", var2);
   }

   public int count(String event) {
      return this.counts.method_10550(event);
   }

   void cooldown(String action, long now, int seconds) {
      this.ready.method_10544(action, now + seconds * 20L);
   }
}
