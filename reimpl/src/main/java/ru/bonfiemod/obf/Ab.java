package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_2499;

public final class Ab extends class_1277 {
   public static final int SIZE = 6;

   public void writeNbt(class_2487 ownerNbt) {
      class_2499 var2 = new class_2499();

      for (int var3 = 0; var3 < this.method_5439(); var3++) {
         class_1799 var4 = this.method_5438(var3);
         if (!var4.method_7960()) {
            class_2487 var5 = new class_2487();
            var5.method_10567("Slot", (byte)var3);
            var5.method_10566("Stack", var4.method_7953(new class_2487()));
            var2.add(var5);
         }
      }

      ownerNbt.method_10566("BonfieModules", var2);
   }

   public void readNbt(class_2487 ownerNbt) {
      this.method_5448();
      if (ownerNbt.method_10573("BonfieModules", 9)) {
         class_2499 var2 = ownerNbt.method_10554("BonfieModules", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            class_2487 var4 = var2.method_10602(var3);
            int var5 = var4.method_10571("Slot") & 255;
            if (var5 >= 0 && var5 < this.method_5439() && var4.method_10573("Stack", 10)) {
               class_1799 var6 = class_1799.method_7915(var4.method_10562("Stack"));
               if (this.canInstall(var6)) {
                  this.method_5447(var5, var6);
               }
            }
         }
      }
   }

   public boolean hasSniperModule() {
      return this.has(Ct.SNIPER);
   }

   public boolean contains(class_1792 item) {
      for (int var2 = 0; var2 < this.method_5439(); var2++) {
         if (this.method_5438(var2).method_31574(item)) {
            return true;
         }
      }

      return false;
   }

   public void returnContents(class_1657 player) {
      for (int var2 = 0; var2 < this.method_5439(); var2++) {
         class_1799 var3 = this.method_5438(var2);
         if (!var3.method_7960()) {
            player.method_31548().method_7398(var3.method_7972());
            this.method_5447(var2, class_1799.field_8037);
         }
      }
   }

   public Ab() {
      super(6);
   }

   public boolean has(Ct kind) {
      for (int var2 = 0; var2 < this.method_5439(); var2++) {
         class_1799 var3 = this.method_5438(var2);
         if (var3.method_7909() instanceof Cu var4 && var4.getKind() == kind) {
            return true;
         }
      }

      return false;
   }

   public EnumSet<Ct> installedKinds() {
      EnumSet<Ct> var1 = EnumSet.noneOf(Ct.class);

      for (Ct var5 : Ct.values()) {
         if (this.has(var5)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public boolean canInstall(class_1799 stack) {
      return stack.method_7909() instanceof Cu var2 ? !this.has(var2.getKind()) : false;
   }
}
