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

public final class Lm extends class_18 {
   final Map<UUID, Ll> points = new LinkedHashMap<>();
   static final String KEY = "bonfie_body_returns";

   public void remember(UUID player, Ll point) {
      Ll var3 = this.points.put(player, point);
      if (!point.equals(var3)) {
         this.method_80();
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, Ll> var4 : this.points.entrySet()) {
         Ll var5 = (Ll)var4.getValue();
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

   public void forget(UUID player) {
      if (this.points.remove(player) != null) {
         this.method_80();
      }
   }

   public static Lm fromNbt(class_2487 nbt) {
      Lm var1 = new Lm();
      class_2499 var2 = nbt.method_10554("Returns", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            if (var4.method_25928("Player") && var4.method_25928("Girl")) {
               class_5321<net.minecraft.class_1937> var5 = class_5321.method_29179(class_7924.field_41223, new class_2960(var4.method_10558("World")));
               class_243 var6 = new class_243(var4.method_10574("X"), var4.method_10574("Y"), var4.method_10574("Z"));
               var1.points.put(var4.method_25926("Player"), new Ll(var5, var6, var4.method_25926("Girl")));
            }
         } catch (Exception var7) {
         }
      }

      return var1;
   }

   public Ll forPlayer(UUID player) {
      return this.points.get(player);
   }

   public static Lm get(MinecraftServer server) {
      return (Lm)server.method_30002().method_17983().method_17924(Lm::fromNbt, Lm::new, "bonfie_body_returns");
   }
}
