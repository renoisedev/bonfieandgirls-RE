package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

final class fu implements fv {
   private fu() {
   }

   @Override
   public void fetch(String id, Consumer<ft> fail, Consumer<sl> done) {
      if (!fw.available()) {
         fail.accept(new ft(false, id, class_2561.method_43471("bonfie.director.lib.err.offline")));
      } else {
         int var4 = fw.nextRequest++;
         fw.FILES.put(var4, done);
         fw.RESULTS.put(var4, fail);
         class_2540 var5 = PacketByteBufs.create();
         var5.writeInt(var4);
         var5.method_10788(id, 16);
         ClientPlayNetworking.send(st.GET, var5);
      }
   }

   @Override
   public void list(String query, int page, boolean mine, Consumer<fs> done) {
      if (fw.available()) {
         int var5 = fw.nextRequest++;
         fw.PAGES.put(var5, done);
         class_2540 var6 = PacketByteBufs.create();
         var6.writeInt(var5);
         String var7 = query == null ? "" : query;
         var6.method_10788(var7.length() > 48 ? var7.substring(0, 48) : var7, 48);
         var6.method_10804(page);
         var6.writeBoolean(mine);
         ClientPlayNetworking.send(st.LIST, var6);
      }
   }

   @Override
   public void unpublish(String id, Consumer<ft> done) {
      if (!fw.available()) {
         done.accept(new ft(false, id, class_2561.method_43471("bonfie.director.lib.err.offline")));
      } else {
         int var3 = fw.nextRequest++;
         fw.RESULTS.put(var3, done);
         class_2540 var4 = PacketByteBufs.create();
         var4.writeInt(var3);
         var4.method_10788(id, 16);
         ClientPlayNetworking.send(st.UNPUBLISH, var4);
      }
   }

   @Override
   public void publish(sl anim, String replaceId, Consumer<ft> done) {
      if (!fw.available()) {
         done.accept(new ft(false, "", class_2561.method_43471("bonfie.director.lib.err.offline")));
      } else {
         int var4 = eJ.upload(anim);
         if (var4 == 0) {
            done.accept(new ft(false, "", class_2561.method_43471("bonfie.director.lib.err.too_big")));
         } else {
            int var5 = fw.nextRequest++;
            fw.RESULTS.put(var5, done);
            class_2540 var6 = PacketByteBufs.create();
            var6.writeInt(var5);
            var6.writeInt(var4);
            var6.method_10788(replaceId == null ? "" : replaceId, 16);
            ClientPlayNetworking.send(st.PUBLISH, var6);
         }
      }
   }
}
