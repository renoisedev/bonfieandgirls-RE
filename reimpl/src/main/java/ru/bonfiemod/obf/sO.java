package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_18;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.server.MinecraftServer;

public final class sO extends class_18 {
   final Map<UUID, sN> homes = new HashMap<>();

   public void remember(GirlEntity girl) {
      if (girl.method_5864() == tU.BONFIE) {
         if (girl.method_5805() && girl.method_6139() != null && !girl.getHomePos().isEmpty()) {
            class_5321<net.minecraft.class_1937> var2 = girl.getHomeWorld() == null ? girl.method_37908().method_27983() : girl.getHomeWorld();
            sN var3 = new sN(girl.method_6139(), var2.method_29177(), girl.getHomePos().get(), girl.getHomeRadius());
            if (!var3.equals(this.homes.put(girl.method_5667(), var3))) {
               this.method_80();
            }
         } else {
            this.forget(girl.method_5667());
         }
      }
   }

   public boolean contains(class_1657 player) {
      for (sN var3 : this.homes.values()) {
         if (var3.owner.equals(player.method_5667()) && var3.dimension.equals(player.method_37908().method_27983().method_29177())) {
            double var4 = player.method_23317() - var3.point.method_10263() - 0.5;
            double var6 = player.method_23321() - var3.point.method_10260() - 0.5;
            if (var4 * var4 + var6 * var6 <= var3.radius * var3.radius && Math.abs(player.method_23318() - var3.point.method_10264()) <= 16.0) {
               return true;
            }
         }
      }

      return false;
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();
      this.homes.forEach((id, home) -> {
         class_2487 var3 = new class_2487();
         var3.method_25927("Girl", id);
         var3.method_25927("Owner", home.owner);
         var3.method_10582("World", home.dimension.toString());
         var3.method_10544("Point", home.point.method_10063());
         var3.method_10569("Radius", home.radius);
         var2.add(var3);
      });
      nbt.method_10566("Homes", var2);
      return nbt;
   }

   public static sO get(MinecraftServer server) {
      return (sO)server.method_30002().method_17983().method_17924(sO::fromNbt, sO::new, "bonfie_hearth_homes");
   }

   public void forget(UUID girl) {
      if (this.homes.remove(girl) != null) {
         this.method_80();
      }
   }

   public static sO fromNbt(class_2487 nbt) {
      sO var1 = new sO();
      class_2499 var2 = nbt.method_10554("Homes", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         class_2960 var5 = class_2960.method_12829(var4.method_10558("World"));
         if (var5 != null && var4.method_25928("Girl") && var4.method_25928("Owner")) {
            var1.homes
               .put(
                  var4.method_25926("Girl"),
                  new sN(
                     var4.method_25926("Owner"),
                     var5,
                     class_2338.method_10092(var4.method_10537("Point")),
                     Math.max(1, Math.min(256, var4.method_10550("Radius")))
                  )
               );
         }
      }

      return var1;
   }
}
