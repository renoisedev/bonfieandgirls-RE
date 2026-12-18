package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;

public final class Dh {
   public static final int CAPACITY = 32;
   private final List<String> notes = new ArrayList<>();
   public static final int MAX_CHARS = 120;
   public static final int RECALLED = 8;
   private static final int MIN_NESTED = 16;

   public int size() {
      return this.notes.size();
   }

   public List<String> recent(int count) {
      int var2 = Math.max(0, this.notes.size() - Math.max(0, count));
      return new ArrayList<>(this.notes.subList(var2, this.notes.size()));
   }

   public boolean isEmpty() {
      return this.notes.isEmpty();
   }

   public boolean forget(int index, String expected) {
      if (index >= 0 && index < this.notes.size()) {
         if (!this.notes.get(index).equals(expected)) {
            return false;
         } else {
            this.notes.remove(index);
            return true;
         }
      } else {
         return false;
      }
   }

   public void writeNbt(class_2487 nbt) {
      if (!this.notes.isEmpty()) {
         class_2499 var2 = new class_2499();

         for (String var4 : this.notes) {
            var2.add(class_2519.method_23256(var4));
         }

         nbt.method_10566("BonfieTalkNotes", var2);
      }
   }

   public boolean remember(String raw) {
      String var2 = clean(raw);
      if (var2.isEmpty()) {
         return false;
      } else {
         String var3 = key(var2);

         for (int var4 = 0; var4 < this.notes.size(); var4++) {
            String var5 = key(this.notes.get(var4));
            boolean var6 = Math.min(var5.length(), var3.length()) >= 16 && (var5.contains(var3) || var3.contains(var5));
            if (var5.equals(var3) || var6) {
               String var7 = var2.length() >= this.notes.get(var4).length() ? var2 : this.notes.get(var4);
               this.notes.remove(var4);
               this.notes.add(var7);
               return false;
            }
         }

         this.notes.add(var2);

         while (this.notes.size() > 32) {
            this.notes.remove(0);
         }

         return true;
      }
   }

   static String clean(String raw) {
      if (raw == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder(raw.length());

         for (int var2 = 0; var2 < raw.length(); var2++) {
            char var3 = raw.charAt(var2);
            if (var3 == 167) {
               var2++;
            } else {
               if (var3 == '\n' || var3 == '\r' || var3 == '\t') {
                  var3 = ' ';
               }

               if (!Character.isISOControl(var3)) {
                  var1.append(var3);
               }
            }
         }

         String var4 = var1.toString().replaceAll(" {2,}", " ").trim();
         if (var4.length() > 120) {
            var4 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var4.substring(0, 120).trim());
         }

         return var4;
      }
   }

   private static String key(String text) {
      return text.toLowerCase(Locale.ROOT).replaceAll("[\\p{Punct}…«»—]", "").replaceAll("\\s+", " ").trim();
   }

   public void clear() {
      this.notes.clear();
   }

   public void readNbt(class_2487 nbt) {
      this.notes.clear();
      if (nbt.method_10573("BonfieTalkNotes", 9)) {
         class_2499 var2 = nbt.method_10554("BonfieTalkNotes", 8);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            String var4 = clean(var2.method_10608(var3));
            if (!var4.isEmpty()) {
               this.notes.add(var4);
            }
         }

         while (this.notes.size() > 32) {
            this.notes.remove(0);
         }
      }
   }

   public List<String> all() {
      return new ArrayList<>(this.notes);
   }
}
