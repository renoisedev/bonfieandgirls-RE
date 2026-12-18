package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_1792.class_1793;

public final class Ca extends class_1792 {
   public static final int WHISTLE_LIMIT = 3;
   public static final int WHISTLE_FESTIVITY = 5;
   private final BZ kind;

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (this.kind != BZ.WHISTLE) {
         return class_1271.method_22430(var4);
      } else {
         world.method_43128(user, user.method_23317(), user.method_23318(), user.method_23321(), Hn.PARTY_WHISTLE, class_3419.field_15248, 0.9F, 1.0F);
         user.method_7357().method_7906(this, 20);
         if (!world.field_9236 && user instanceof class_3222 var5) {
            Cc.whistle(var5);
         }

         return class_1271.method_29237(var4, world.field_9236);
      }
   }

   public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
      class_1799 var4 = super.method_7861(stack, world, user);
      int var5 = happinessTicks(this.kind);
      if (!world.field_9236 && var5 > 0 && user instanceof class_3222 var6) {
         sL.give(var6, var5);
      }

      return var4;
   }

   private static int happinessTicks(BZ kind) {
      return switch (kindx) {
         case CANDY -> 900;
         case CHOCOLATE -> 2000;
         case TEA -> 1400;
         default -> 0;
      };
   }

   public BZ getKind() {
      return this.kind;
   }

   public Ca(BZ kind, class_1793 settings) {
      super(settings);
      this.kind = kindx;
   }
}
