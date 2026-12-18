package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStarted;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;

public final class HO extends class_18 {
   public static volatile String pending;
   private String girl;
   private static final String KEY = "bonfie_vibe_mode";
   private final Set<UUID> given = new HashSet<>();
   private static final long FRESH_WORLD_TICKS = 200L;

   private static HO fromNbt(class_2487 nbt) {
      HO var1 = new HO();
      if (nbt.method_10545("Girl")) {
         var1.girl = nbt.method_10558("Girl");
      }

      class_2499 var2 = nbt.method_10554("Given", 8);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         try {
            var1.given.add(UUID.fromString(var2.method_10608(var3)));
         } catch (IllegalArgumentException var5) {
         }
      }

      return var1;
   }

   public static void register() {
      ServerLifecycleEvents.SERVER_STARTED.register((ServerStarted)server -> {
         String var1 = pending;
         pending = null;
         if (var1 != null && !server.method_3816()) {
            if (server.method_30002().method_8510() <= 200L) {
               HO var2 = get(server);
               if (var2.girl == null) {
                  var2.girl = var1;
                  var2.method_80();
               }
            }
         }
      });
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> server.execute(() -> giveIfDue(handler.field_14140)));
   }

   private static void giveIfDue(class_3222 player) {
      if (player.method_5682() != null) {
         HO var1 = get(player.method_5682());
         if (var1.girl != null && var1.given.add(player.method_5667())) {
            var1.method_80();
            class_1792 var2 = eggOf(var1.girl);
            player.method_31548().method_7398(new class_1799(var2));
            player.method_31548().method_7398(new class_1799(CH.CONTROL_REMOTE));
            player.method_7353(
               class_2561.method_43469("bonfie.vibe.starter_given", new Object[]{new class_1799(var2).method_7964()}).method_27692(class_124.field_1076), false
            );
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      if (this.girl != null) {
         nbt.method_10582("Girl", this.girl);
      }

      class_2499 var2 = new class_2499();

      for (UUID var4 : this.given) {
         var2.add(class_2519.method_23256(var4.toString()));
      }

      nbt.method_10566("Given", var2);
      return nbt;
   }

   public static HO get(MinecraftServer server) {
      return (HO)server.method_30002().method_17983().method_17924(HO::fromNbt, HO::new, "bonfie_vibe_mode");
   }

   private static class_1792 eggOf(String girlId) {
      class_1792 var1 = (class_1792)class_7923.field_41178
         .method_10223(new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_spawn_egg">(girlId)));
      return (class_1792)(var1 instanceof Cx ? var1 : CH.BONFIE_SPAWN_EGG);
   }
}
