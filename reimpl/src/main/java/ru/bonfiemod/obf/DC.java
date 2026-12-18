package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;

public final class DC extends class_18 {
   final Map<UUID, Integer> records = new HashMap<>();
   static final String KEY = "bonfie_tetris_records";

   public int record(UUID player) {
      return this.records.getOrDefault(player, 0);
   }

   public int submit(UUID player, int score) {
      int var3 = this.record(player);
      if (score <= var3) {
         return var3;
      } else {
         this.records.put(player, score);
         this.method_80();
         return score;
      }
   }

   static DC fromNbt(class_2487 nbt) {
      DC var1 = new DC();
      class_2499 var2 = nbt.method_10554("Records", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            var1.records.put(UUID.fromString(var4.method_10558("Player")), var4.method_10550("Score"));
         } catch (IllegalArgumentException var6) {
         }
      }

      return var1;
   }

   public static DC get(MinecraftServer server) {
      return (DC)server.method_30002().method_17983().method_17924(DC::fromNbt, DC::new, "bonfie_tetris_records");
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, java.lang.Integer> var4 : this.records.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Player", ((UUID)var4.getKey()).toString());
         var5.method_10569("Score", (Integer)var4.getValue());
         var2.add(var5);
      }

      nbt.method_10566("Records", var2);
      return nbt;
   }
}
