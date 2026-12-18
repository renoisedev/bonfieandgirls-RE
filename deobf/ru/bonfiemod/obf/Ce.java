package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;

public final class Ce extends class_1792 {
   private final Cd color;

   public class_1269 method_7847(class_1799 stack, class_1657 user, class_1309 target, class_1268 hand) {
      if (!(target instanceof GirlEntity var5 && var5.method_6181() && var5.method_6171(user))) {
         return class_1269.field_5811;
      } else if (user.method_37908().field_9236) {
         return class_1269.field_5812;
      } else {
         Ce var6 = CH.birthdayHatFor(var5.getFestiveHatColor());
         if (var6 != null && !user.method_31548().method_7394(new class_1799(var6))) {
            user.method_7328(new class_1799(var6), false);
         }

         var5.setFestiveHatColor(this.color.ordinal() + 1);
         var5.setFestiveHatHidden(false);
         if (!user.method_31549().field_7477) {
            stack.method_7934(1);
         }

         var5.sayTo(user, "bonfie.birthday.hat.girl");
         return class_1269.field_21466;
      }
   }

   public Ce(Cd color, class_1793 settings) {
      super(settings.method_7889(1));
      this.color = colorx;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (world.field_9236) {
         return class_1271.method_22427(var4);
      } else {
         class_1799 var5 = user.method_6118(class_1304.field_6169).method_7972();
         class_1799 var6 = var4.method_7972();
         var6.method_7939(1);
         user.method_5673(class_1304.field_6169, var6);
         if (!user.method_31549().field_7477) {
            var4.method_7934(1);
         }

         if (!var5.method_7960() && !user.method_31548().method_7394(var5)) {
            user.method_7328(var5, false);
         }

         user.method_7353(class_2561.method_43471("bonfie.birthday.hat.player"), true);
         return class_1271.method_22428(var4);
      }
   }

   public Cd getColor() {
      return this.color;
   }
}
