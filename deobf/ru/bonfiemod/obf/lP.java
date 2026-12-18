package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_5218;

public final class lP {
   public static final String VERSION = LicenseManager.getModVersion();
   public static final String INTRODUCTION_ID = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",":voice-1">(VERSION);

   public static void tick(class_310 client) {
      if (client.field_1687 != null
         && client.field_1724 != null
         && client.field_1755 == null
         && client.method_18506() == null
         && client.method_1560() == client.field_1724) {
         String var1 = worldId(client);
         if (var1 != null && !cI.isWorldVersionIntroduced(var1, INTRODUCTION_ID)) {
            client.method_1507(new jj(null, var1));
         }
      }
   }

   private lP() {
   }

   private static String worldId(class_310 client) {
      if (client.method_1576() != null) {
         return client.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize().getFileName() + "";
      } else if (client.method_1558() != null) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","server:">(
            client.method_1558().field_3761.trim().toLowerCase(Locale.ROOT)
         );
      } else {
         return client.method_1562() != null ? client.method_1562().method_48296().method_10755() + "" : null;
      }
   }

   public static boolean isDone(class_310 client) {
      String var1 = worldId(client);
      return var1 == null || cI.isWorldVersionIntroduced(var1, INTRODUCTION_ID);
   }
}
