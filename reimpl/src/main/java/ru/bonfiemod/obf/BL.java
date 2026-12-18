package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1657;
import net.minecraft.class_18;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;

public final class BL extends class_18 {
   static final String KEY = "bonfie_home";
   static final String PLAYERS = "Players";
   final Map<UUID, BI> layouts = new HashMap<>();

   public void touch() {
      this.method_80();
   }

   public static BL get(MinecraftServer server) {
      return (BL)server.method_30002().method_17983().method_17924(BL::fromNbt, BL::new, "bonfie_home");
   }

   static BL fromNbt(class_2487 nbt) {
      BL var1 = new BL();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            var1.layouts.put(UUID.fromString(var4.method_10558("Id")), BI.fromNbt(var4));
         } catch (IllegalArgumentException var6) {
         }
      }

      return var1;
   }

   public BI layoutOf(class_1657 player) {
      return this.layoutOf(player.method_5667());
   }

   public boolean overlapsOther(UUID ownerId, class_2338 min, class_2338 max) {
      for (Entry<java.util.UUID, BI> var5 : this.layouts.entrySet()) {
         if (!((UUID)var5.getKey()).equals(ownerId) && ((BI)var5.getValue()).overlaps(min, max)) {
            return true;
         }
      }

      return false;
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, BI> var4 : this.layouts.entrySet()) {
         if (((BI)var4.getValue()).isSet()) {
            class_2487 var5 = ((BI)var4.getValue()).toNbt();
            var5.method_10582("Id", ((UUID)var4.getKey()).toString());
            var2.add(var5);
         }
      }

      nbt.method_10566("Players", var2);
      return nbt;
   }

   public static BI forOwner(GirlEntity girl) {
      if (girl.method_37908().field_9236) {
         return null;
      } else {
         MinecraftServer var1 = girl.method_37908().method_8503();
         if (var1 == null) {
            return null;
         } else {
            UUID var2 = girl.method_6139();
            if (var2 == null) {
               return null;
            } else {
               BI var3 = get(var1).layoutOf(var2);
               return var3.isInWorld(girl.method_37908().method_27983()) ? var3 : null;
            }
         }
      }
   }

   public BI layoutOf(UUID ownerId) {
      return this.layouts.computeIfAbsent(ownerId, id -> new BI());
   }
}
