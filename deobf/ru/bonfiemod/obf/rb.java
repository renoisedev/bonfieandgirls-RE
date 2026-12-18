package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1011;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class rb {
   public static final String FOLDER = "bonfie_diary";
   private static final int MAX_SIDE = 640;

   public static Path fileFor(class_310 client, long photo) {
      return folder(client).resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".png">(Long.toUnsignedString(photo)));
   }

   public static void init() {
      rd.init();
      ClientPlayNetworking.registerGlobalReceiver(Ev.DIARY_PHOTO, (client, handler, buf, sender) -> {
         long var4 = buf.readLong();
         client.execute(() -> rd.request(shot -> save(client, var4, shot)));
      });
   }

   public static Path folder(class_310 client) {
      return client.field_1697.toPath().resolve("screenshots").resolve("bonfie_diary");
   }

   private static void save(class_310 client, long photo, class_1011 shot) {
      if (shot != null && client.field_1687 != null) {
         try {
            RenderSystem.assertOnRenderThread();
            byte[] var4 = rf.encode(shot, 640);
            if (var4 == null || var4.length == 0) {
               return;
            }

            Path var5 = fileFor(client, photo);
            Files.createDirectories(var5.getParent());
            Files.write(var5, var4);
            if (client.field_1724 != null) {
               client.field_1724.method_7353(class_2561.method_43471("bonfie.diary.photo_taken"), true);
            }
         } catch (Exception var6) {
            System.err.println(var6 + "");
         }
      }
   }

   private rb() {
   }
}
