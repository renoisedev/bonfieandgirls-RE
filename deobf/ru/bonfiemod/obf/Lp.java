package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_18;
import net.minecraft.class_2487;

public class Lp extends class_18 {
   private final Map<String, Integer> owed = new HashMap<>();
   private final Map<String, Long> giftDay;
   private final Map<String, Integer> insideTicks = new HashMap<>();
   private final Map<String, Integer> seen = new HashMap<>();

   static Lp fromNbt(class_2487 nbt) {
      Lp var1 = new Lp();
      class_2487 var2 = nbt.method_10562("Owed");
      class_2487 var3 = nbt.method_10562("Inside");

      for (String var5 : var2.method_10541()) {
         var1.owed.put(var5, var2.method_10550(var5));
      }

      for (String var10 : var3.method_10541()) {
         var1.insideTicks.put(var10, var3.method_10550(var10));
      }

      class_2487 var9 = nbt.method_10562("GiftDay");

      for (String var6 : var9.method_10541()) {
         var1.giftDay.put(var6, var9.method_10537(var6));
      }

      class_2487 var12 = nbt.method_10562("Seen");

      for (String var7 : var12.method_10541()) {
         var1.seen.put(var7, var12.method_10550(var7));
      }

      for (String var15 : nbt.method_10541()) {
         if (!var15.equals("Owed") && !var15.equals("Inside") && !var15.equals("GiftDay") && !var15.equals("Seen")) {
            var1.owed.merge(var15, nbt.method_10550(var15), Integer::sum);
         }
      }

      return var1;
   }

   public Lp() {
      this.giftDay = new HashMap<>();
   }

   public int take(String girl) {
      Integer var2 = this.owed.remove(girl);
      if (var2 != null) {
         this.method_80();
      }

      return var2 == null ? 0 : var2;
   }

   public void add(String girl, int percent) {
      this.owed.merge(girl, percent, Integer::sum);
      this.method_80();
   }

   public long giftDay(String girl) {
      return this.giftDay.getOrDefault(girl, -1L);
   }

   public void see(String girl, int value) {
      Integer var3 = this.seen.put(girl, value);
      if (var3 == null || var3 != value) {
         this.method_80();
      }
   }

   public int owedPeek(String girl) {
      return this.owed.getOrDefault(girl, 0);
   }

   public int addInside(UUID player, int ticks) {
      int var3 = this.insideTicks.merge(player.toString(), ticks, Integer::sum);
      this.method_80();
      return var3;
   }

   public void setGiftDay(String girl, long day) {
      if (day < 0L) {
         this.giftDay.remove(girl);
      } else {
         this.giftDay.put(girl, day);
      }

      this.method_80();
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      this.owed.forEach(var2::method_10569);
      class_2487 var3 = new class_2487();
      this.insideTicks.forEach(var3::method_10569);
      class_2487 var4 = new class_2487();
      this.giftDay.forEach(var4::method_10544);
      nbt.method_10566("Owed", var2);
      nbt.method_10566("Inside", var3);
      class_2487 var5 = new class_2487();
      this.seen.forEach(var5::method_10569);
      nbt.method_10566("GiftDay", var4);
      nbt.method_10566("Seen", var5);
      return nbt;
   }

   public int seen(String girl) {
      return this.seen.getOrDefault(girl, -1);
   }
}
