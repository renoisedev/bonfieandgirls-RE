package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3222;

public final class bV {
   public static final int UNKNOWN = 4;
   public static final class_2960 REQUEST_OFFERS = new class_2960("bonfie", "browser_offers_request");
   public static final class_2960 BUY = new class_2960("bonfie", "browser_buy");
   public static final int OK = 1;
   public static final int POOR = 2;
   public static final class_2960 OFFERS = new class_2960("bonfie", "browser_offers");
   public static final int DROPPED = 3;
   public static final int PRICE_CHANGED = 5;
   public static final class_2960 RESULT = new class_2960("bonfie", "browser_buy_result");

   public static void sendOffers(class_3222 player) {
      bT var1 = bU.current(player.method_5682());
      class_2540 var2 = PacketByteBufs.create();
      var2.writeLong(var1.day());
      var2.method_10804(var1.discounts().size());
      var1.discounts().forEach((id, percent) -> {
         var2.method_10814(id);
         var2.writeByte(percent);
      });
      ServerPlayNetworking.send(player, OFFERS, var2);
   }

   public static void buy(class_3222 player, String id) {
      buyChecked(player, id, null, 0);
   }

   private static void buyChecked(class_3222 player, String id, Long quotedDay, int quotedPrice) {
      bR var4 = bS.byId(id);
      if (var4 != null && var4.price() > 0 && var4.count() > 0) {
         bT var5 = bU.current(player.method_5682());
         int var6 = var5.price(var4);
         if (quotedDay == null || quotedDay == var5.day() && quotedPrice == var6) {
            if (countEmeralds(player) < var6) {
               reply(player, 2);
            } else {
               takeEmeralds(player, var6);
               class_1799 var7 = var4.create();
               boolean var8 = player.method_31548().method_7394(var7);
               if (!var8 && !var7.method_7960()) {
                  player.method_7328(var7, false);
               }

               reply(player, var8 ? 1 : 3);
            }
         } else {
            sendOffers(player);
            reply(player, 5);
         }
      } else {
         reply(player, 4);
      }
   }

   private static void takeEmeralds(class_3222 player, int price) {
      int var2 = price;

      for (int var3 = 0; var3 < player.method_31548().method_5439() && var2 > 0; var3++) {
         class_1799 var4 = player.method_31548().method_5438(var3);
         if (var4.method_31574(class_1802.field_8687)) {
            int var5 = Math.min(var2, var4.method_7947());
            var4.method_7934(var5);
            var2 -= var5;
         }
      }
   }

   private static void reply(class_3222 player, int status) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeByte(status);
      ServerPlayNetworking.send(player, RESULT, var2);
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(BUY, (server, player, handler, buf, response) -> {
         String var5 = buf.method_10800(64);
         long var6 = buf.readLong();
         int var8 = buf.method_10816();
         server.execute(() -> buyQuoted(player, var5, var6, var8));
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST_OFFERS, (server, player, handler, buf, response) -> server.execute(() -> sendOffers(player)));
   }

   private bV() {
   }

   private static int countEmeralds(class_3222 player) {
      int var1 = 0;

      for (int var2 = 0; var2 < player.method_31548().method_5439(); var2++) {
         class_1799 var3 = player.method_31548().method_5438(var2);
         if (var3.method_31574(class_1802.field_8687)) {
            var1 += var3.method_7947();
         }
      }

      return var1;
   }

   public static void buyQuoted(class_3222 player, String id, long day, int price) {
      buyChecked(player, id, day, price);
   }
}
