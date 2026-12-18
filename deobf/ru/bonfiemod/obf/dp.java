package ru.bonfiemod.obf;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3966;
import net.minecraft.class_3675.class_307;

public final class dp {
   private static final String OLD_KEY = "key.keyboard.u";
   private static final double RANGE_SQ = 64.0;
   private static class_304 wheelKey;
   private static boolean migrationChecked;

   private static void open(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null && client.field_1755 == null && !(client.field_1724.method_5854() instanceof GirlEntity)) {
         GirlEntity var1 = target(client);
         if (var1 == null) {
            client.field_1724.method_7353(class_2561.method_43471("bonfie.quick.no_girl"), true);
         } else {
            client.method_1507(new lL(var1.method_5628()));
         }
      }
   }

   public static void init() {
      wheelKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.quick_commands", class_307.field_1668, 96, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (!migrationChecked) {
            migrateOldDefault(client);
         }

         while (wheelKey.method_1436()) {
            open(client);
         }
      });
   }

   private static GirlEntity target(class_310 client) {
      if (client.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof GirlEntity var2 && var2.method_6171(client.field_1724)) {
         return var2;
      } else {
         GirlEntity var8 = null;
         double var9 = 64.0;

         for (class_1297 var5 : client.field_1687
            .method_8390(GirlEntity.class, client.field_1724.method_5829().method_1014(8.0), girl -> girl.method_6171(client.field_1724))) {
            double var6 = var5.method_5858(client.field_1724);
            if (var6 < var9) {
               var9 = var6;
               var8 = (GirlEntity)var5;
            }
         }

         return var8;
      }
   }

   private static void migrateOldDefault(class_310 client) {
      migrationChecked = true;
      Path var1 = FabricLoader.getInstance().getConfigDir().resolve("bonfie-quick-key-v2.flag");
      if (!Files.exists(var1)) {
         if ("key.keyboard.u".equals(wheelKey.method_1428())) {
            wheelKey.method_1422(class_3675.method_15985(96, 0));
            class_304.method_1426();
            client.field_1690.method_1640();

            while (wheelKey.method_1436()) {
            }
         }

         try {
            Files.writeString(var1, "Клавиша быстрого меню перенесена с U на Ё; дальше её меняет игрок.\n");
         } catch (IOException var3) {
         }
      }
   }

   private dp() {
   }

   public static boolean matches(int keyCode, int scanCode) {
      return wheelKey != null && wheelKey.method_1417(keyCode, scanCode);
   }
}
