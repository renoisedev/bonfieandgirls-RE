package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public final class cA {
   private static int signature;
   private static final An settings = new An();
   private static int entityId = -1;
   private static boolean routine;
   private static int remaining;
   private static int task = -1;

   public static void request(int id) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(id);
      ClientPlayNetworking.send(Ew.CARE_CFG_REQ, var1);
   }

   public static boolean routine() {
      return routine;
   }

   private cA() {
   }

   public static void set(int id, int taskId, int key, int value) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeInt(id);
      var4.writeByte(taskId);
      var4.writeByte(key);
      var4.writeByte(value);
      ClientPlayNetworking.send(Ew.CARE_CFG, var4);
   }

   public static int remaining() {
      return remaining;
   }

   public static boolean has(int id) {
      return entityId == id;
   }

   public static int signature() {
      return signature;
   }

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ew.CARE_CFG_SYNC, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         class_2487 var5 = buf.method_10798();
         client.execute(() -> {
            if (var5 != null) {
               entityId = var4;
               settings.fromNbt(var5);
               task = var5.method_10550("Task");
               routine = var5.method_10577("Routine");
               remaining = var5.method_10550("Remaining");
               class_2487 var2 = var5.method_10553();
               var2.method_10551("Remaining");
               var2.method_10551("SlotElapsed");
               signature = var2.hashCode() * 31 + var4;
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ew.CHEST_RULE_OPEN, (client, handler, buf, sender) -> {
         class_2338 var4 = buf.method_10811();
         class_2487 var5 = buf.method_10798();
         int var6 = buf.method_10816();
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var6; var8++) {
            var7.add(buf.method_19772());
         }

         class_2561 var9 = buf.method_10808();
         client.execute(() -> {
            BD var5x = var5 == null ? BD.EMPTY : BD.fromNbt(var5);
            if (client.field_1755 instanceof hh var6x && var6x.pos().equals(var4)) {
               var6x.update(var5x, var7);
            } else {
               client.method_1507(new hh(var4, var9, var5x, var7));
            }
         });
      });
   }

   public static An settings() {
      return settings;
   }

   public static void setChestRule(class_2338 pos, BD rule) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10807(pos);
      var2.method_10794(rule.toNbt());
      ClientPlayNetworking.send(Ew.CHEST_RULE_SET, var2);
   }

   public static void slot(int id, int slot, int field, int value) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeInt(id);
      var4.writeByte(slot);
      var4.writeByte(field);
      var4.writeByte(value);
      ClientPlayNetworking.send(Ew.ROUTINE_SLOT, var4);
   }

   public static int task() {
      return task;
   }
}
