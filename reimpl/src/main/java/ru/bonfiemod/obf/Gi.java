package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2561;
import net.minecraft.class_5819;
import ru.bonfiemod.obf.FW;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.Gj;

public final class Gi {
   final List<String> remaining;
   final Map<Byte, List<String>> actionLines = new HashMap<>();
   int cursor;
   final Map<Byte, Integer> actionCursors = new HashMap<>();

   public Gi(String girl, Ge kind, class_5819 random) {
      if (kind != null && FW.dialogueKinds((String)girl).contains(kind)) {
         this.remaining = new ArrayList<>();

         for (int var4 = 1; var4 <= Gj.lines((String)girl, kind).size(); var4++) {
            this.remaining.add("bonfie.authored_rest.line." + girl + "." + kind.id + "." + var4);
         }

         shuffle(this.remaining, random);
         if ("bonfie".equals(girl)) {
            this.addActionDeck(kind, (byte)1, random);
            this.addActionDeck(kind, (byte)2, random);
            this.addActionDeck(kind, (byte)3, random);
         }
      } else {
         throw new IllegalArgumentException("Нет личных реплик для вида отдыха: " + girl + "/" + kind);
      }
   }

   public class_2561 next() {
      return this.cursor < this.remaining.size() ? class_2561.method_43471(this.remaining.get(this.cursor++)) : null;
   }

   public class_2561 next(byte action) {
      List<java.lang.String> var2 = this.actionLines.get(action);
      if (var2 == null) {
         return this.next();
      } else {
         int var3 = this.actionCursors.getOrDefault(action, 0);
         if (var3 >= var2.size()) {
            return null;
         } else {
            this.actionCursors.put(action, var3 + 1);
            return class_2561.method_43471((String)var2.get(var3));
         }
      }
   }

   static void shuffle(List<String> lines, class_5819 random) {
      for (int var2 = lines.size() - 1; var2 > 0; var2--) {
         int var3 = random.method_43048(var2 + 1);
         String var4 = (String)lines.get(var2);
         lines.set(var2, (String)lines.get(var3));
         lines.set(var3, var4);
      }
   }

   void addActionDeck(Ge kind, byte action, class_5819 random) {
      List<java.lang.String> var4 = Gj.bonfieReactions(kind, action);
      if (!var4.isEmpty()) {
         ArrayList<java.lang.String> var5 = new ArrayList<>(this.remaining);
         var5.addAll(var4);
         shuffle(var5, random);
         this.actionLines.put(action, var5);
      }
   }
}
