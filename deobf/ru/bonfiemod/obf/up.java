package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_2487;

public final class up {
   private final Map<String, Long> retryAt;
   private UUID issuedTo;
   private long nextPoll;
   private boolean automatic = true;

   public void read(class_2487 root) {
      class_2487 var2 = root.method_10562("GirlAbilityAccess");
      this.automatic = !var2.method_10545("Automatic") || var2.method_10577("Automatic");
      this.issuedTo = var2.method_25928("IssuedTo") ? var2.method_25926("IssuedTo") : null;
      this.nextPoll = 0L;
      this.retryAt.clear();
   }

   public void tried(String action, long now, boolean success) {
      this.retryAt.put(action, now + (success ? 40 : 100));
      this.nextPoll = now + (success ? 40 : 20);
   }

   public void automatic(boolean value) {
      this.automatic = value;
   }

   public boolean issuedTo(UUID owner) {
      return owner != null && owner.equals(this.issuedTo);
   }

   public boolean automatic() {
      return this.automatic;
   }

   public void write(class_2487 root) {
      class_2487 var2 = new class_2487();
      var2.method_10556("Automatic", this.automatic);
      if (this.issuedTo != null) {
         var2.method_25927("IssuedTo", this.issuedTo);
      }

      root.method_10566("GirlAbilityAccess", var2);
   }

   public boolean mayTry(String action, long now) {
      return now >= this.retryAt.getOrDefault(action, 0L);
   }

   public boolean poll(long now) {
      if (now < this.nextPoll) {
         return false;
      } else {
         this.nextPoll = now + 20L;
         return true;
      }
   }

   public void issued(UUID owner) {
      this.issuedTo = owner;
   }

   public up() {
      this.retryAt = new HashMap<>();
   }
}
