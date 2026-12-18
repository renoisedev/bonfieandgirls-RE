package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import ru.bonfiemod.profile.PlayerAction;

public final class Fl {
   final Deque<Fk> records = new ArrayDeque<>(50);
   public static final int CAPACITY = 50;
   static final String LIST = "Records";

   public void writeNbt(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Fk var4 : this.records) {
         class_2487 var5 = new class_2487();
         var5.method_10582("A", var4.action().getId());
         var5.method_10582("C", var4.context().getId());
         var5.method_10544("D", var4.day());
         var2.add(var5);
      }

      nbt.method_10566("Records", var2);
   }

   public PlayerAction last() {
      Fk var1 = this.records.peekLast();
      return var1 == null ? null : var1.action();
   }

   public int size() {
      return this.records.size();
   }

   public void readNbt(class_2487 nbt) {
      this.records.clear();
      if (nbt.method_10545("Records")) {
         class_2499 var2 = nbt.method_10554("Records", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            class_2487 var4 = var2.method_10602(var3);
            PlayerAction var5 = PlayerAction.byId(var4.method_10558("A"));
            if (var5 != null) {
               this.add(var5, PlayerAction.Context.byId(var4.method_10558("C")), var4.method_10537("D"));
            }
         }
      }
   }

   public void add(PlayerAction action, PlayerAction.Context context, long day) {
      if (action != null) {
         while (this.records.size() >= 50) {
            this.records.removeFirst();
         }

         this.records.addLast(new Fk(action, context == null ? PlayerAction.Context.NONE : context, day));
      }
   }

   public Map<PlayerAction, Integer> frequencies(int count) {
      EnumMap<PlayerAction, Integer> var2 = new EnumMap<>(PlayerAction.class);

      for (PlayerAction var6 : PlayerAction.values()) {
         var2.put(var6, 0);
      }

      for (Fk var8 : this.recent(count)) {
         var2.merge(var8.action(), 1, Integer::sum);
      }

      return var2;
   }

   public boolean isEmpty() {
      return this.records.isEmpty();
   }

   public List<Fk> recent(int count) {
      List<Fk> var2 = this.all();
      int var3 = Math.max(0, var2.size() - count);
      return var2.subList(var3, var2.size());
   }

   public List<Fk> all() {
      return new ArrayList<>(this.records);
   }
}
