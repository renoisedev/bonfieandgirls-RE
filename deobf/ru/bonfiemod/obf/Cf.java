package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_2561.class_2562;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class Cf extends class_1792 {
   private final String girl;

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("bonfie.abilities.item_hint"));
      tooltip.add(class_2561.method_43469("bonfie.abilities.item_range", new Object[]{32}));
   }

   public class_2561 method_7864(class_1799 stack) {
      Object var2 = class_2561.method_43471("entity.bonfie.bonfie");

      for (CompanionVariant var6 : CompanionVariant.values()) {
         if (var6.getId().equals(this.girl)) {
            var2 = var6.getDisplayName();
            break;
         }
      }

      if (stack.method_7985() && stack.method_7969().method_10545("GirlName")) {
         try {
            class_5250 var8 = class_2562.method_10877(stack.method_7969().method_10558("GirlName"));
            if (var8 != null) {
               var2 = var8;
            }
         } catch (RuntimeException var7) {
         }
      }

      return class_2561.method_43469("item.bonfie.girl_abilities", new Object[]{var2});
   }

   public Cf(String girl) {
      super(new class_1793().method_7889(1));
      this.girl = girlx;
   }

   public class_1269 method_7847(class_1799 stack, class_1657 user, class_1309 entity, class_1268 hand) {
      if (entity instanceof GirlEntity var5) {
         if (!user.method_37908().field_9236 && user instanceof class_3222 var6) {
            uk.bindCreativeItem(stack, var6, var5);
         }

         return class_1269.method_29236(user.method_37908().field_9236);
      } else {
         return class_1269.field_5811;
      }
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (!world.field_9236 && user instanceof class_3222 var5) {
         uk.openItem(var5, var4);
      }

      return class_1271.method_29237(var4, world.field_9236);
   }

   public String girl() {
      return this.girl;
   }
}
