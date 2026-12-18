package ru.bonfiemod.obf;

import java.io.ByteArrayInputStream;
import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class cO {
   private static final Map<String, int[]> sizes = new HashMap<>();
   private static final Map<String, class_2960> cache = new HashMap<>();

   public static class_2960 iconOf(sE pack) {
      if (cache.containsKey(pack.getId())) {
         return cache.get(pack.getId());
      } else {
         class_2960 var1 = load(pack);
         cache.put(pack.getId(), var1);
         return var1;
      }
   }

   private static class_2960 load(sE pack) {
      byte[] var1 = pack.read(pack.getIconPath());
      if (var1 == null) {
         return null;
      } else {
         try {
            class_1011 var2 = class_1011.method_4309(new ByteArrayInputStream(var1));

            class_2960 var5;
            try {
               sizes.put(pack.getId(), new int[]{var2.method_4307(), var2.method_4323()});
               class_1011 var3 = new class_1011(var2.method_4318(), var2.method_4307(), var2.method_4323(), false);
               var3.method_4317(var2);
               class_2960 var4 = new class_2960(
                  "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","dlc_icon/">(pack.getId())
               );
               class_310.method_1551().method_1531().method_4616(var4, new class_1043(var3));
               var5 = var4;
            } catch (Throwable var7) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var2 != null) {
               var2.close();
            }

            return var5;
         } catch (Exception var8) {
            System.out.println(pack.getId() + var8);
            return null;
         }
      }
   }

   public static void forget() {
      class_310 var0 = class_310.method_1551();

      for (class_2960 var2 : cache.values()) {
         if (var2 != null) {
            var0.method_1531().method_4615(var2);
         }
      }

      cache.clear();
      sizes.clear();
   }

   public static int widthOf(sE pack) {
      iconOf(pack);
      return sizes.containsKey(pack.getId()) ? sizes.get(pack.getId())[0] : 44;
   }

   private cO() {
   }

   public static int heightOf(sE pack) {
      iconOf(pack);
      return sizes.containsKey(pack.getId()) ? sizes.get(pack.getId())[1] : 44;
   }
}
