package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2487;

public final class Dq {
   final Map<Dp, Integer> answers = new EnumMap<>(Dp.class);
   final GirlEntity girl;

   public int known() {
      return this.answers.size();
   }

   public String recall() {
      if (this.answers.isEmpty()) {
         return null;
      } else {
         ArrayList<Dp> var1 = new ArrayList<>(this.answers.keySet());
         Dp var2 = (Dp)var1.get(this.girl.method_6051().method_43048(var1.size()));
         return var2.recallKey(this.answers.get(var2), this.girl.girlAssetId());
      }
   }

   public Dp nextQuestion() {
      ArrayList<Dp> var1 = new ArrayList();

      for (Dp var5 : Dp.values()) {
         if (!this.answers.containsKey(var5)) {
            var1.add(var5);
         }
      }

      return var1.isEmpty() ? null : (Dp)var1.get(this.girl.method_6051().method_43048(var1.size()));
   }

   public int answerIndex(Dp topic) {
      Integer var2 = this.answers.get(topic);
      return var2 == null ? -1 : var2;
   }

   public void readNbt(class_2487 nbt) {
      this.answers.clear();
      if (nbt.method_10545("BonfieFacts")) {
         class_2487 var2 = nbt.method_10562("BonfieFacts");

         for (String var4 : var2.method_10541()) {
            Dp var5 = Dp.byId(var4);
            if (var5 != null) {
               this.remember(var5, var2.method_10550(var4));
            }
         }
      }
   }

   public void remember(Dp topic, int answerIndex) {
      if (topic != null && answerIndex >= 0 && answerIndex < 3) {
         this.answers.put(topic, answerIndex);
      }
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();

      for (Entry<Dp, java.lang.Integer> var4 : this.answers.entrySet()) {
         var2.method_10569(((Dp)var4.getKey()).getId(), (Integer)var4.getValue());
      }

      nbt.method_10566("BonfieFacts", var2);
   }

   public boolean knows(Dp topic) {
      return this.answers.containsKey(topic);
   }

   public boolean knowsAnything() {
      return !this.answers.isEmpty();
   }

   public Dq(GirlEntity girl) {
      this.girl = girl;
   }
}
