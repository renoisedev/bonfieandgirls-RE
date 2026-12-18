package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1011;
import net.minecraft.class_310;
import net.minecraft.class_318;

public final class rd {
   private static final int MAX_PENDING = 4;
   private static boolean registered;
   private static final List<rc> pending = new ArrayList<>();
   private static final int PROBE_STEP = 32;
   private static final int DARK_LEVEL = 8;
   private static final int MAX_TRIES = 10;
   private static final double LIT_SHARE = 0.02;

   private static boolean isLit(class_1011 image) {
      if (image == null) {
         return false;
      } else {
         int var1 = 0;
         int var2 = 0;

         for (byte var3 = 0; var3 < image.method_4323(); var3 += 32) {
            for (byte var4 = 0; var4 < image.method_4307(); var4 += 32) {
               int var5 = image.method_4315(var4, var3);
               int var6 = var5 & 0xFF;
               int var7 = var5 >> 8 & 0xFF;
               int var8 = var5 >> 16 & 0xFF;
               var1++;
               if (Math.max(var6, Math.max(var7, var8)) > 8) {
                  var2++;
               }
            }
         }

         return var1 > 0 && var2 > var1 * 0.02;
      }
   }

   public static void request(Consumer<class_1011> ready) {
      if (ready != null) {
         if (pending.size() < 4) {
            pending.add(new rc(ready));
         }
      }
   }

   private rd() {
   }

   public static void init() {
      if (!registered) {
         registered = true;
         WorldRenderEvents.END.register((End)context -> drain());
      }
   }

   private static void drain() {
      if (!pending.isEmpty()) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1687 != null && var0.method_1522() != null) {
            class_1011 var1 = null;

            try {
               var1 = class_318.method_1663(var0.method_1522());
               boolean var2 = isLit(var1);
               ArrayList var11 = new ArrayList<>(pending);
               pending.clear();

               for (rc var5 : var11) {
                  if (!var2 && ++var5.tries < 10) {
                     pending.add(var5);
                  } else {
                     var5.ready.accept(var1);
                  }
               }
            } catch (Throwable var9) {
               System.err.println(var9 + "");

               for (rc var4 : pending) {
                  var4.ready.accept(null);
               }

               pending.clear();
            } finally {
               if (var1 != null) {
                  var1.close();
               }
            }
         }
      }
   }
}
