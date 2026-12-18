package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2487;
import net.minecraft.class_2540;

public final class cP {
   private static int mineKind;
   private static int version;
   private static final Av settings = new Av();
   private static int digKind;
   private static int chopKind;
   private static int entityId = -1;
   private static int signature;
   private static int task = -1;

   public static void set(int id, int taskId, int key, int value) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeInt(id);
      var4.writeByte(taskId);
      var4.writeByte(key);
      var4.writeByte(value);
      ClientPlayNetworking.send(Ev.GATHER_CFG, var4);
   }

   public static int mineKind() {
      return mineKind;
   }

   private cP() {
   }

   public static int digKind() {
      return digKind;
   }

   public static int signature() {
      return signature;
   }

   public static void start(int id, int taskId) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(id);
      var2.writeByte(taskId);
      ClientPlayNetworking.send(Ev.GATHER_START, var2);
   }

   public static int chopKind() {
      return chopKind;
   }

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.GATHER_CFG_SYNC, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         class_2487 var5 = buf.method_10798();
         client.execute(() -> {
            if (var5 != null) {
               entityId = var4;
               settings.fromSyncNbt(var5);
               chopKind = var5.method_10550("ChopKind");
               mineKind = var5.method_10550("MineKind");
               digKind = var5.method_10550("DigKind");
               task = var5.method_10545("Task") ? var5.method_10550("Task") : -1;
               version++;
               signature = var5.hashCode() * 31 + var4;
            }
         });
      });
   }

   public static int version() {
      return version;
   }

   public static boolean has(int id) {
      return entityId == id;
   }

   public static int task() {
      return task;
   }

   public static void request(int id) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(id);
      ClientPlayNetworking.send(Ev.GATHER_CFG_REQ, var1);
   }

   public static Av settings() {
      return settings;
   }

   public static void chooseBlock(int id, String blockId) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(id);
      var2.method_10814(blockId);
      ClientPlayNetworking.send(Ev.GATHER_BLOCK, var2);
   }
}
