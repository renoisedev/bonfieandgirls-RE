package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.BonfieMode;

public final class Fj extends class_18 {
   public static final class_2960 SET = new class_2960("bonfie", "play_style_set");
   public static final byte SIMPLE = 2;
   public static final byte EXTENDED = 1;
   final Map<UUID, Boolean> simple = new HashMap<>();
   static final String KEY = "bonfie_play_style";
   public static final class_2960 SYNC = new class_2960("bonfie", "play_style_sync");
   public static final byte UNCHOSEN = 0;

   public static void sync(class_3222 player) {
      if (player.method_5682() != null) {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeByte(stateOf(player));
         ServerPlayNetworking.send(player, SYNC, var1);
      }
   }

   public static void enforce(GirlEntity girl) {
      if (isSimple(girl)) {
         if (girl.isAutonomous()) {
            girl.setAutonomous(false);
         }

         if (girl.isOnDailyRoutine()) {
            girl.setOnDailyRoutine(false);
         }

         if (!allowsInSimple(girl.getMode()) && !girl.hasRider()) {
            girl.setMode(BonfieMode.FOLLOW);
         }

         if (girl.isAaMode()) {
            girl.setAaMode(false);
         }

         if (girl.getEnergy() < 100) {
            girl.setEnergy(100);
         }

         if (girl.getDurability() < 100) {
            girl.setDurability(100);
         }

         if (girl.getTechFaults() != 0) {
            girl.setTechFaults(0);
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry<java.util.UUID, java.lang.Boolean> var4 : this.simple.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_25927("Player", (UUID)var4.getKey());
         var5.method_10556("Simple", (Boolean)var4.getValue());
         var2.add(var5);
      }

      nbt.method_10566("Players", var2);
      return nbt;
   }

   public static byte stateOf(class_3222 player) {
      Boolean var1 = get(player.method_5682()).simple.get(player.method_5667());
      return (byte)(var1 == null ? 0 : (var1 ? 2 : 1));
   }

   public static void register() {
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> sync(handler.field_14140));
      ServerPlayNetworking.registerGlobalReceiver(SET, (server, player, handler, buf, sender) -> {
         boolean var5 = buf.readBoolean();
         server.execute(() -> {
            Fj var3 = get(server);
            var3.simple.put(player.method_5667(), var5);
            var3.method_80();
            sync(player);
         });
      });
   }

   public static boolean isSimple(GirlEntity girl) {
      return girl.method_37908() instanceof class_3218 var1 ? isSimple(var1.method_8503(), girl.method_6139()) : false;
   }

   public static boolean isSimple(MinecraftServer server, UUID player) {
      return server != null && player != null ? Boolean.TRUE.equals(get(server).simple.get(player)) : false;
   }

   static Fj fromNbt(class_2487 nbt) {
      Fj var1 = new Fj();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         if (var4.method_25928("Player")) {
            var1.simple.put(var4.method_25926("Player"), var4.method_10577("Simple"));
         }
      }

      return var1;
   }

   public static Fj get(MinecraftServer server) {
      return (Fj)server.method_30002().method_17983().method_17924(Fj::fromNbt, Fj::new, "bonfie_play_style");
   }

   public static boolean allowsInSimple(BonfieMode mode) {
      return mode == BonfieMode.FOLLOW || mode == BonfieMode.WANDER;
   }
}
