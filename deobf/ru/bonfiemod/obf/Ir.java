package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_18;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.server.MinecraftServer;

public final class Ir extends class_18 {
   private final Map<String, Iq> spaces = new LinkedHashMap<>();
   private final Map<UUID, Io> returns = new HashMap<>();
   private static final String KEY = "bonfie_virtual_spaces";
   private static final Map<String, Long> SEEDS = new ConcurrentHashMap<>();

   public static class_2338 unpack(long pos) {
      return class_2338.method_10092(pos);
   }

   public void rememberReturn(UUID player, Io back) {
      this.returns.put(player, back);
      this.method_80();
   }

   public Io returnOf(UUID player) {
      return this.returns.get(player);
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Iq var4 : this.spaces.values()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Girl", var4.girl);
         var5.method_10544("Seed", var4.seed);
         var5.method_10569("Generation", var4.generation);
         if (var4.owner != null) {
            var5.method_25927("Owner", var4.owner);
         }

         if (var4.girlUuid != null) {
            var5.method_25927("GirlUuid", var4.girlUuid);
         }

         var5.method_10566("Settings", var4.settings.writeNbt());
         var5.method_10582("Weather", var4.weather.id);
         var5.method_10544("WeatherUntil", var4.weatherUntil);
         if (var4.forcedUntil > 0L) {
            var5.method_10544("ForcedUntil", var4.forcedUntil);
         }

         if (var4.girlOrigin != null) {
            var5.method_10566("GirlOrigin", var4.girlOrigin.write());
         }

         if (var4.girlMode >= 0) {
            var5.method_10569("GirlMode", var4.girlMode);
         }

         class_2499 var6 = new class_2499();

         for (Ip var8 : var4.regrowth) {
            class_2487 var9 = new class_2487();
            var9.method_10544("Pos", var8.pos());
            var9.method_10582("Ore", var8.ore());
            var9.method_10544("Due", var8.due());
            var6.add(var9);
         }

         var5.method_10566("Regrowth", var6);
         class_2499 var15 = new class_2499();

         for (Entry var17 : var4.chests.entrySet()) {
            class_2487 var10 = new class_2487();
            var10.method_10544("Pos", (Long)var17.getKey());
            var10.method_10544("Due", (Long)var17.getValue());
            var15.add(var10);
         }

         var5.method_10566("Chests", var15);
         var2.add(var5);
      }

      nbt.method_10566("Spaces", var2);
      class_2499 var11 = new class_2499();

      for (Entry var13 : this.returns.entrySet()) {
         class_2487 var14 = ((Io)var13.getValue()).write();
         var14.method_25927("Player", (UUID)var13.getKey());
         var11.add(var14);
      }

      nbt.method_10566("Returns", var11);
      return nbt;
   }

   public Iq space(String girl) {
      return this.spaces.get(girl);
   }

   public static long seedOf(String girl) {
      Long var1 = SEEDS.get(girl);
      return var1 != null ? var1 : girl.hashCode() * -7046029254386353131L;
   }

   private static Ir fromNbt(class_2487 nbt) {
      Ir var1 = new Ir();
      class_2499 var2 = nbt.method_10554("Spaces", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         String var5 = var4.method_10558("Girl");
         if (!var5.isEmpty()) {
            Iq var6 = new Iq(var5);
            var6.seed = var4.method_10537("Seed");
            var6.generation = var4.method_10550("Generation");
            if (var4.method_25928("Owner")) {
               var6.owner = var4.method_25926("Owner");
            }

            if (var4.method_25928("GirlUuid")) {
               var6.girlUuid = var4.method_25926("GirlUuid");
            }

            var6.settings.copyFrom(Ik.fromNbt(var4.method_10562("Settings")));
            var6.weather = Iz.byId(var4.method_10558("Weather"));
            var6.weatherUntil = var4.method_10537("WeatherUntil");
            var6.forcedUntil = var4.method_10537("ForcedUntil");
            if (var4.method_10545("GirlOrigin")) {
               var6.girlOrigin = Io.read(var4.method_10562("GirlOrigin"));
            }

            var6.girlMode = var4.method_10545("GirlMode") ? var4.method_10550("GirlMode") : -1;
            class_2499 var7 = var4.method_10554("Regrowth", 10);

            for (int var8 = 0; var8 < var7.size(); var8++) {
               class_2487 var9 = var7.method_10602(var8);
               var6.regrowth.add(new Ip(var9.method_10537("Pos"), var9.method_10558("Ore"), var9.method_10537("Due")));
            }

            class_2499 var15 = var4.method_10554("Chests", 10);

            for (int var16 = 0; var16 < var15.size(); var16++) {
               class_2487 var10 = var15.method_10602(var16);
               var6.chests.put(var10.method_10537("Pos"), var10.method_10537("Due"));
            }

            var1.spaces.put(var5, var6);
         }
      }

      class_2499 var11 = nbt.method_10554("Returns", 10);

      for (int var12 = 0; var12 < var11.size(); var12++) {
         class_2487 var13 = var11.method_10602(var12);
         if (var13.method_25928("Player")) {
            Io var14 = Io.read(var13);
            if (var14 != null) {
               var1.returns.put(var13.method_25926("Player"), var14);
            }
         }
      }

      return var1;
   }

   public void forgetReturn(UUID player) {
      if (this.returns.remove(player) != null) {
         this.method_80();
      }
   }

   public void reseed(String girl, long seed) {
      Iq var4 = this.spaces.get(girl);
      if (var4 != null) {
         var4.seed = seed;
         var4.generation++;
         var4.regrowth.clear();
         var4.chests.clear();
         SEEDS.put(girl, seed);
         this.method_80();
      }
   }

   private void ensureAll(long worldSeed) {
      boolean var3 = false;

      for (String var7 : bs.GIRLS) {
         Iq var8 = this.spaces.get(var7);
         if (var8 == null) {
            var8 = new Iq(var7);
            var8.seed = worldSeed ^ var7.hashCode() * -7046029254386353131L ^ 25214903917L;
            this.spaces.put(var7, var8);
            var3 = true;
         }

         SEEDS.put(var7, var8.seed);
      }

      if (var3) {
         this.method_80();
      }
   }

   public static Ir get(MinecraftServer server) {
      Ir var1 = (Ir)server.method_30002().method_17983().method_17924(Ir::fromNbt, Ir::new, "bonfie_virtual_spaces");
      var1.ensureAll(server.method_30002().method_8412());
      return var1;
   }
}
