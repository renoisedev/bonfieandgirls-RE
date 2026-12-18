package ru.bonfiemod.obf;

import java.util.List;

public record GE(List<GA> acts, List<String> lines, String titleKey, String captionKey, int accent, double stand, List<Boolean> memory, boolean dying) {
   public boolean memory(int act) {
      return this.memory.get(act);
   }

   public int spokenIndex(int act) {
      int var2 = 0;

      for (int var3 = 0; var3 <= act && var3 < this.lines.size(); var3++) {
         if (this.lines.get(var3) != null) {
            var2++;
         }
      }

      return var2;
   }

   public int spoken() {
      int var1 = 0;

      for (String var3 : this.lines) {
         if (var3 != null) {
            var1++;
         }
      }

      return var1;
   }

   public String line(int act) {
      return this.lines.get(act);
   }

   public boolean lastSpoken(int act) {
      if (this.lines.get(act) == null) {
         return false;
      } else {
         for (int var2 = act + 1; var2 < this.lines.size(); var2++) {
            if (this.lines.get(var2) != null) {
               return false;
            }
         }

         return true;
      }
   }
}
