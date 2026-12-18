package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;

public final class Dr {
   private static final int MAX_CHARS = 160;
   public static final int CAPACITY = 12;
   public static final int RECALLED = 3;
   private final Deque<String> thoughts = new ArrayDeque<>(12);
   private final GirlEntity girl;

   public void writeNbt(class_2487 nbt) {
      if (!this.thoughts.isEmpty()) {
         class_2499 var2 = new class_2499();

         for (String var4 : this.thoughts) {
            var2.add(class_2519.method_23256(var4));
         }

         nbt.method_10566("BonfieThoughts", var2);
      }
   }

   public void readNbt(class_2487 nbt) {
      this.thoughts.clear();
      if (nbt.method_10573("BonfieThoughts", 9)) {
         class_2499 var2 = nbt.method_10554("BonfieThoughts", 8);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            this.remember(var2.method_10608(var3));
         }
      }
   }

   public List<String> recent(int count) {
      ArrayList var2 = new ArrayList<>(this.thoughts);
      int var3 = Math.max(0, var2.size() - Math.max(0, count));
      return var2.subList(var3, var2.size());
   }

   public GirlEntity getGirl() {
      return this.girl;
   }

   public boolean isEmpty() {
      return this.thoughts.isEmpty();
   }

   public void remember(String thought) {
      if (thought != null) {
         String var2 = thought.replace('\n', ' ').trim();
         if (!var2.isEmpty()) {
            if (var2.length() > 160) {
               var2 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var2.substring(0, 160).trim());
            }

            if (!var2.equals(this.thoughts.peekLast())) {
               this.thoughts.addLast(var2);

               while (this.thoughts.size() > 12) {
                  this.thoughts.removeFirst();
               }
            }
         }
      }
   }

   public Dr(GirlEntity girl) {
      this.girl = girlx;
   }
}
