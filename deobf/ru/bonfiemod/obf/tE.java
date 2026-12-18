package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_18;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_5321;
import net.minecraft.class_5575;
import net.minecraft.class_7924;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class tE extends class_18 {
   private final Map<UUID, tD> entries = new LinkedHashMap<>();
   private static final String KEY = "bonfie_girls";

   public static void forget(MinecraftServer server, UUID uuid) {
      if (server != null && uuid != null) {
         tE var2 = get(server);
         if (var2.entries.remove(uuid) != null) {
            var2.method_80();
         }
      }
   }

   public static void recoverLoadedForOwner(MinecraftServer server, UUID owner) {
      for (class_3218 var3 : server.method_3738()) {
         for (GirlEntity var5 : var3.method_18198(
            class_5575.method_31795(GirlEntity.class), candidate -> candidate.method_5805() && candidate.method_6181() && owner.equals(candidate.method_6139())
         )) {
            update(var5);
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (tD var4 : this.entries.values()) {
         class_2487 var5 = new class_2487();
         var5.method_25927("Uuid", var4.uuid());
         var5.method_25927("Owner", var4.owner());
         var5.method_10582("Name", var4.nameKey());
         var5.method_10582("World", var4.world().method_29177().toString());
         var5.method_10569("X", var4.pos().method_10263());
         var5.method_10569("Y", var4.pos().method_10264());
         var5.method_10569("Z", var4.pos().method_10260());
         var5.method_10567("Mode", var4.mode());
         var5.method_10556("Frozen", var4.frozen());
         var2.add(var5);
      }

      nbt.method_10566("Girls", var2);
      return nbt;
   }

   public static tD entry(MinecraftServer server, UUID girl) {
      return girl == null ? null : get(server).entries.get(girl);
   }

   public static GirlEntity findLoaded(MinecraftServer server, UUID uuid) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(uuid) instanceof GirlEntity var4 && var4.method_5805()) {
            return var4;
         }
      }

      return null;
   }

   private static tE fromNbt(class_2487 nbt) {
      tE var1 = new tE();
      class_2499 var2 = nbt.method_10554("Girls", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            var1.entries
               .put(
                  var4.method_25926("Uuid"),
                  new tD(
                     var4.method_25926("Uuid"),
                     var4.method_25926("Owner"),
                     var4.method_10558("Name"),
                     class_5321.method_29179(class_7924.field_41223, new class_2960(var4.method_10558("World"))),
                     new class_2338(var4.method_10550("X"), var4.method_10550("Y"), var4.method_10550("Z")),
                     var4.method_10571("Mode"),
                     var4.method_10577("Frozen")
                  )
               );
         } catch (Exception var6) {
         }
      }

      return var1;
   }

   public static void update(GirlEntity girl) {
      Lr.syncWithGirl(girl);
      if (girl.method_37908() instanceof class_3218 var1) {
         if (girl.method_6139() != null) {
            MinecraftServer var6 = var1.method_8503();
            tE var3 = get(var6);
            tD var4 = new tD(
               girl.method_5667(),
               girl.method_6139(),
               girl.girlNameKey(),
               var1.method_27983(),
               girl.method_24515(),
               (byte)girl.getMode().getId(),
               girl.isHeldStill()
            );
            tD var5 = var3.entries.put(girl.method_5667(), var4);
            if (var5 == null || !var5.equals(var4)) {
               var3.method_80();
            }
         }
      }
   }

   private static boolean available(tD e) {
      String var1 = e.nameKey() == null ? "" : e.nameKey();

      for (CompanionVariant var5 : CompanionVariant.values()) {
         if (var1.endsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001",".">(var5.getId()))) {
            return var5.isAvailable();
         }
      }

      return true;
   }

   public static UUID ownerOf(MinecraftServer server, UUID girl) {
      tD var2 = get(server).entries.get(girl);
      return var2 == null ? null : var2.owner();
   }

   private static tE get(MinecraftServer server) {
      return (tE)server.method_30002().method_17983().method_17924(tE::fromNbt, tE::new, "bonfie_girls");
   }

   public static List<tD> forOwner(MinecraftServer server, UUID owner) {
      ArrayList var2 = new ArrayList();

      for (tD var4 : get(server).entries.values()) {
         if (owner.equals(var4.owner()) && available(var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }
}
