package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_5321;
import net.minecraft.server.MinecraftServer;

public final class BE extends class_18 {
   static final String KEY = "bonfie_chest_rules";
   public static final int MAX_ITEMS = 54;
   final Map<String, Map<Long, BD>> rules = new HashMap<>();

   public void setRule(class_5321<class_1937> world, class_2338 canonical, BD rule) {
      Map<java.lang.Long, BD> var4 = this.rules.computeIfAbsent(dim(world), k -> new HashMap<>());
      if (rule != null && !rule.isEmpty()) {
         var4.put(canonical.method_10063(), rule);
      } else {
         var4.remove(canonical.method_10063());
      }

      this.method_80();
   }

   public static BE get(MinecraftServer server) {
      return (BE)server.method_30002().method_17983().method_17924(BE::fromNbt, BE::new, "bonfie_chest_rules");
   }

   static BE fromNbt(class_2487 nbt) {
      BE var1 = new BE();
      class_2487 var2 = nbt.method_10562("Dims");

      for (String var4 : var2.method_10541()) {
         class_2499 var5 = var2.method_10554(var4, 10);
         HashMap<java.lang.Long, BD> var6 = new HashMap();

         for (int var7 = 0; var7 < var5.size(); var7++) {
            class_2487 var8 = var5.method_10602(var7);
            BD var9 = BD.fromNbt(var8);
            if (!var9.isEmpty()) {
               var6.put(var8.method_10537("Pos"), var9);
            }
         }

         if (!var6.isEmpty()) {
            var1.rules.put(var4, var6);
         }
      }

      return var1;
   }

   public Map<class_2338, BD> rulesWithin(class_5321<class_1937> world, class_2338 min, class_2338 max) {
      HashMap<net.minecraft.class_2338, BD> var4 = new HashMap();
      Map<java.lang.Long, BD> var5 = this.rules.get(dim(world));
      if (var5 == null) {
         return var4;
      } else {
         for (Entry<java.lang.Long, BD> var7 : var5.entrySet()) {
            class_2338 var8 = class_2338.method_10092((Long)var7.getKey());
            if (var8.method_10263() >= min.method_10263()
               && var8.method_10264() >= min.method_10264()
               && var8.method_10260() >= min.method_10260()
               && var8.method_10263() <= max.method_10263()
               && var8.method_10264() <= max.method_10264()
               && var8.method_10260() <= max.method_10260()) {
               var4.put(var8, (BD)var7.getValue());
            }
         }

         return var4;
      }
   }

   static String dim(class_5321<class_1937> key) {
      return key.method_29177().toString();
   }

   public BD ruleAt(class_5321<class_1937> world, class_2338 canonical) {
      Map<java.lang.Long, BD> var3 = this.rules.get(dim(world));
      return var3 == null ? BD.EMPTY : var3.getOrDefault(canonical.method_10063(), BD.EMPTY);
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2487 var2 = new class_2487();

      for (Entry<java.lang.String, java.util.Map<java.lang.Long, BD>> var4 : this.rules.entrySet()) {
         class_2499 var5 = new class_2499();

         for (Entry<java.lang.Long, BD> var7 : (Iterable<Entry<java.lang.Long, BD>>)(((Map)var4.getValue()).entrySet())) {
            class_2487 var8 = ((BD)var7.getValue()).toNbt();
            var8.method_10544("Pos", (Long)var7.getKey());
            var5.add(var8);
         }

         if (!var5.isEmpty()) {
            var2.method_10566((String)var4.getKey(), var5);
         }
      }

      nbt.method_10566("Dims", var2);
      return nbt;
   }

   public static BE of(class_1937 world) {
      MinecraftServer var1 = world.method_8503();
      return var1 == null ? null : get(var1);
   }
}
