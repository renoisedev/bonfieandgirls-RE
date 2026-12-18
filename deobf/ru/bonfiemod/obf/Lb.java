package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;

public final class Lb extends class_18 {
   private final Map<UUID, La> entries = new LinkedHashMap<>();
   private static final String KEY = "bonfie_wishes";

   public static Lb get(MinecraftServer server) {
      return (Lb)server.method_30002().method_17983().method_17924(Lb::fromNbt, Lb::new, "bonfie_wishes");
   }

   public La find(UUID girl) {
      return this.entries.get(girl);
   }

   public void put(La e) {
      this.entries.put(e.girl, e);
      this.method_80();
   }

   public List<La> ofOwner(UUID owner) {
      ArrayList var2 = new ArrayList();

      for (La var4 : this.entries.values()) {
         if (owner.equals(var4.owner)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public static Lb fromNbt(class_2487 nbt) {
      Lb var1 = new Lb();
      class_2499 var2 = nbt.method_10554("Entries", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         La var4 = La.fromNbt(var2.method_10602(var3));
         var1.entries.put(var4.girl, var4);
      }

      return var1;
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (La var4 : this.entries.values()) {
         var2.add(var4.toNbt());
      }

      nbt.method_10566("Entries", var2);
      return nbt;
   }

   public void remove(UUID girl) {
      if (this.entries.remove(girl) != null) {
         this.method_80();
      }
   }
}
