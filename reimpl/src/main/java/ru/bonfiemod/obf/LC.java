package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.class_1937;
import ru.bonfiemod.obf.LD;

public final class LC {
   static String lineKey(String string, String string2, int n) {
        if (string2.equals("nyx") || string2.equals("skelliga") || string2.equals("kaboom")) {
            String string3 = string.contains("care") || string.contains("gift") ? "care" : (string.contains("exit") || string.contains("leave") ? "exit" : (string.contains("hurt") || string.contains("damage") || string.contains("alarm") || string.contains("fail") || string.contains("danger") ? "alarm" : (string.contains("privacy") || string.contains("secret") ? "privacy" : (string.contains("puzzle") || string.contains("reward") || string.contains("done") ? "puzzle" : "presence"))));
            return ("bonfie.mob." + ((String)string2) + ".inner." + (string3));
        }
        return (((String)string) + "." + (string2) + "." + (n));
    }

   static String nameKey(String girl) {
      return "entity.bonfie." + (girl);
   }

   public static void sayFor(String girl, class_3222 player, String prefix, int variants, float chance) {
      if (!(player.method_6051().method_43057() > chance)) {
         int var5 = 1 + player.method_6051().method_43048(variants);
         class_5250 var6 = class_2561.method_43470("[")
            .method_10852(class_2561.method_43471(nameKey(girl)))
            .method_27693("] ")
            .method_27692(class_124.field_1075);
         class_5250 var7 = class_2561.method_43471(lineKey(prefix, girl, var5)).method_27692(class_124.field_1068);
         player.method_7353(var6.method_27661().method_10852(var7), false);
      }
   }

   public static void say(class_3218 world, class_3222 player, String prefix, int variants, float chance) {
      if (!(world.method_8409().method_43057() > chance)) {
         String var5 = LD.girlOfWorld(world);
         int var6 = 1 + world.method_8409().method_43048(variants);
         class_5250 var7 = class_2561.method_43470("[")
            .method_10852(class_2561.method_43471(nameKey(var5)))
            .method_27693("] ")
            .method_27692(class_124.field_1075);
         class_5250 var8 = class_2561.method_43471(lineKey(prefix, var5, var6)).method_27692(class_124.field_1068);
         player.method_7353(var7.method_27661().method_10852(var8), false);
      }
   }

   LC() {
   }
}
