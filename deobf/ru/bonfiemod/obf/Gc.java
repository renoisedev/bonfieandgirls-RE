package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;

public record Gc(Map<String, Integer> ticks, Map<String, Gf> rigs, int kissSoundTick) {
   public Gf rig(String id) {
      Gf var2 = this.rigs.get(id);
      if (var2 == null) {
         throw new IllegalArgumentException(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Нет собственной постановки модели ">(id)
         );
      } else {
         return var2;
      }
   }

   public int ticks(String phase) {
      return Math.max(1, this.ticks.getOrDefault(phase, 20));
   }
}
