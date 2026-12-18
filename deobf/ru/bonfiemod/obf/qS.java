package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5676;
import net.minecraft.class_7919;
import net.minecraft.class_7940;
import net.minecraft.class_8086;
import net.minecraft.class_7845.class_7939;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class qS extends class_8086 {
   static boolean enabled;
   static String girl = "bonfie";

   static List<String> girls() {
      ArrayList var0 = new ArrayList();
      var0.add("bonfie");

      for (CompanionVariant var4 : CompanionVariant.values()) {
         if (var4.isAvailable()) {
            var0.add(var4.getId());
         }
      }

      return var0;
   }

   public static void reset() {
      enabled = false;
      girl = "bonfie";
   }

   public static void commit() {
      HO.pending = enabled ? girl : null;
   }

   public qS() {
      super(class_2561.method_43471("bonfie.vibe.tab"));
      class_310 var1 = class_310.method_1551();
      class_7939 var2 = this.field_42139.method_48636(8).method_47610(1);
      var2.method_47612(
         class_5676.method_32613(enabled)
            .method_32618(value -> class_7919.method_47407(class_2561.method_43471("bonfie.vibe.toggle_hint")))
            .method_32617(0, 0, 210, 20, class_2561.method_43471("bonfie.vibe.toggle"), (button, value) -> enabled = value)
      );
      List var3 = girls();
      if (!var3.contains(girl)) {
         girl = (String)var3.get(0);
      }

      var2.method_47612(
         class_5676.method_32606(
               id -> class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(id))
            )
            .method_32620(var3)
            .method_32619(girl)
            .method_32618(value -> class_7919.method_47407(class_2561.method_43471("bonfie.vibe.girl_hint")))
            .method_32617(0, 0, 210, 20, class_2561.method_43471("bonfie.vibe.girl"), (button, value) -> girl = value)
      );
      var2.method_47612(
         new class_7940(class_2561.method_43471("bonfie.vibe.desc"), var1.field_1772).method_48984(300).method_48981(true).method_48983(-3556906)
      );
   }
}
