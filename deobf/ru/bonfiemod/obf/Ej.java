package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class Ej {
   private static final int NAMED_REJECTS = 5;
   private static boolean reported;

   private Ej() {
   }

   private static void report(class_310 client) {
      if (!reported && client.field_1724 != null) {
         int var1 = Em.tracks().size();
         List var2 = Em.rejected();
         if (var1 != 0 || !var2.isEmpty()) {
            reported = true;
            client.field_1724
               .method_7353(
                  class_2561.method_43469("bonfie.music.local.found", new Object[]{var1, Em.directory().toString()}).method_27692(class_124.field_1075), false
               );

            for (int var3 = 0; var3 < var2.size() && var3 < 5; var3++) {
               El var4 = (El)var2.get(var3);
               client.field_1724
                  .method_7353(
                     class_2561.method_43469("bonfie.music.local.skipped", new Object[]{var4.fileName(), class_2561.method_43471(var4.reasonKey())})
                        .method_27692(class_124.field_1054),
                     false
                  );
            }

            if (var2.size() > 5) {
               client.field_1724
                  .method_7353(
                     class_2561.method_43469("bonfie.music.local.skipped_more", new Object[]{var2.size() - 5}).method_27692(class_124.field_1054), false
                  );
            }
         }
      }
   }

   public static void init() {
      Em.initialize();
      ClientPlayConnectionEvents.JOIN.register((Join)(handler, sender, client) -> {
         class_2540 var3 = PacketByteBufs.create();
         Ei.write(var3, Em.tracks());
         ClientPlayNetworking.send(Ev.CUSTOM_MUSIC_LIBRARY, var3);
         client.execute(() -> report(client));
      });
   }
}
