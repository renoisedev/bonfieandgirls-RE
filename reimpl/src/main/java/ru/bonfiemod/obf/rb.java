package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1011;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import net.minecraft.class_2960;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.rd;
import ru.bonfiemod.obf.rf;

public final class rb {
   public static final String FOLDER = "bonfie_diary";
   static final int MAX_SIDE = 640;

   public static Path fileFor(class_310 client, long photo) {
      return folder(client).resolve((Long.toUnsignedString(photo)) + ".png");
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

   static void save(class_310 class_3102, long l, class_1011 class_10112) {
        if (class_10112 == null || class_3102.field_1687 == null) {
            return;
        }
        try {
            RenderSystem.assertOnRenderThread();
            byte[] byArray = rf.encode(class_10112, 640);
            if (byArray == null || byArray.length == 0) {
                return;
            }
            Path path = rb.fileFor(class_3102, l);
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.write(path, byArray, new OpenOption[0]);
            if (class_3102.field_1724 != null) {
                class_3102.field_1724.method_7353((class_2561)class_2561.method_43471((String)"bonfie.diary.photo_taken"), true);
            }
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Дневник: снимок сохранить не удалось — " + ((Exception)exception))));
        }
    }

   rb() {
   }
}
