package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;

final class sU extends class_18 {
   private static final String KEY = "bonfie_relationship_effects";
   private final Map<UUID, sT> entries = new HashMap<>();

   private sT entry(UUID player, long now) {
      sT var4 = this.entries.get(player);
      if (var4 != null) {
         return var4;
      } else {
         var4 = new sT();
         var4.lastContact = now;
         this.entries.put(player, var4);
         this.method_80();
         return var4;
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry var4 : this.entries.entrySet()) {
         sT var5 = (sT)var4.getValue();
         class_2487 var6 = new class_2487();
         var6.method_25927("Player", (UUID)var4.getKey());
         var6.method_10544("LastContact", var5.lastContact);
         var6.method_10544("LastHack", var5.lastHack);
         var6.method_10582("Hacker", var5.hacker);
         var6.method_10556("HackActive", var5.hackActive);
         var2.add(var6);
      }

      nbt.method_10566("Players", var2);
      return nbt;
   }

   private sU() {
   }

   private static sU fromNbt(class_2487 nbt) {
      sU var1 = new sU();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         if (var4.method_25928("Player")) {
            sT var5 = new sT();
            var5.lastContact = var4.method_10537("LastContact");
            var5.lastHack = var4.method_10537("LastHack");
            var5.hacker = var4.method_10558("Hacker");
            var5.hackActive = var4.method_10577("HackActive");
            var1.entries.put(var4.method_25926("Player"), var5);
         }
      }

      return var1;
   }

   private static sU get(MinecraftServer server) {
      return (sU)server.method_30002().method_17983().method_17924(sU::fromNbt, sU::new, "bonfie_relationship_effects");
   }
}
