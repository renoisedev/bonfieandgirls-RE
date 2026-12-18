package ru.bonfiemod.obf;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.server.MinecraftServer;

public final class LH extends class_18 {
   static final String KEY = "bonfie_inner_returns";
   final Map<UUID, LG> points = new LinkedHashMap<>();

   public static LH get(MinecraftServer server) {
      return (LH)server.method_30002().method_17983().method_17924(LH::fromNbt, LH::new, "bonfie_inner_returns");
   }

   public void forget(UUID player) {
      if (this.points.remove(player) != null) {
         this.method_80();
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, LG> var4 : this.points.entrySet()) {
         LG var5 = (LG)var4.getValue();
         class_2487 var6 = new class_2487();
         var6.method_25927("Player", (UUID)var4.getKey());
         var6.method_25927("Girl", var5.girl());
         var6.method_10582("World", var5.world().method_29177().toString());
         var6.method_10549("X", var5.pos().field_1352);
         var6.method_10549("Y", var5.pos().field_1351);
         var6.method_10549("Z", var5.pos().field_1350);
         var2.add(var6);
      }

      nbt.method_10566("Returns", var2);
      return nbt;
   }

   public void remember(UUID player, LG point) {
      LG var3 = this.points.put(player, point);
      if (!point.equals(var3)) {
         this.method_80();
      }
   }

   public LG forPlayer(UUID player) {
      return this.points.get(player);
   }

   public static LH fromNbt(class_2487 nbt) {
      LH var1 = new LH();
      class_2499 var2 = nbt.method_10554("Returns", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            if (var4.method_25928("Player") && var4.method_25928("Girl") && var4.method_10573("World", 8)) {
               UUID var5 = var4.method_25926("Player");
               UUID var6 = var4.method_25926("Girl");
               class_5321<net.minecraft.class_1937> var7 = class_5321.method_29179(class_7924.field_41223, new class_2960(var4.method_10558("World")));
               class_243 var8 = new class_243(var4.method_10574("X"), var4.method_10574("Y"), var4.method_10574("Z"));
               var1.points.put(var5, new LG(var7, var8, var6));
            }
         } catch (Exception var9) {
         }
      }

      return var1;
   }
}
