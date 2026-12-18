package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;

public final class LC {
   private static String lineKey(String prefix, String girl, int n) {
      if (!girl.equals("nyx") && !girl.equals("skelliga") && !girl.equals("kaboom")) {
         return prefix + girl + n;
      } else {
         String var3 = prefix.contains("care") || prefix.contains("gift")
            ? "care"
            : (
               prefix.contains("exit") || prefix.contains("leave")
                  ? "exit"
                  : (
                     prefix.contains("hurt") || prefix.contains("damage") || prefix.contains("alarm") || prefix.contains("fail") || prefix.contains("danger")
                        ? "alarm"
                        : (
                           !prefix.contains("privacy") && !prefix.contains("secret")
                              ? (!prefix.contains("puzzle") && !prefix.contains("reward") && !prefix.contains("done") ? "presence" : "puzzle")
                              : "privacy"
                        )
                  )
            );
         return girl + var3;
      }
   }

   private static String nameKey(String girl) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(girl);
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

   private LC() {
   }
}
