package ru.bonfiemod.obf;

import java.util.List;
import java.util.Locale;
import net.minecraft.class_124;
import net.minecraft.class_1293;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;
import org.jetbrains.annotations.Nullable;
import net.minecraft.class_1935;
import ru.bonfiemod.obf.Km;
import ru.bonfiemod.obf.Ku;
import ru.bonfiemod.obf.b;

public final class Kn extends class_1792 {
   final Km[] benefits;
   public final int color;

   public void method_7851(class_1799 class_17992, @Nullable class_1937 class_19372, List<class_2561> list, class_1836 class_18362) {
        for (Km km : this.benefits) {
            String callSite = (((int)(km.seconds() / 60)) + ":" + (String.format(Locale.ROOT, "%02d", km.seconds() % 60)));
            list.add((class_2561)class_2561.method_43469((String)"tooltip.bonfie.tea.effect", (Object[])new Object[]{class_2561.method_43471((String)km.effect().method_5567()), callSite}).method_27692(class_124.field_1078));
        }
        list.add((class_2561)class_2561.method_43471((String)"tooltip.bonfie.tea.cup_return").method_27692(class_124.field_1080));
    }

   public void applyBenefits(class_1309 user) {
      for (Km var5 : this.benefits) {
         user.method_6092(new class_1293(var5.effect(), var5.seconds() * 20, 0));
      }
   }

   public int method_7881(class_1799 stack) {
      return 32;
   }

   public class_1839 method_7853(class_1799 stack) {
      return class_1839.field_8946;
   }

   public Kn(class_1793 settings, int color, Km... benefits) {
      super(settings);
      this.color = color;
      this.benefits = (Km[])benefits.clone();
   }

   public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
      class_1799 var4 = super.method_7861(stack, world, user);
      if (!world.field_9236) {
         this.applyBenefits(user);
         if (user instanceof class_3222 var5) {
            b.teaDrunk(var5, this);
         }
      }

      if (user instanceof class_1657 var7 && var7.method_31549().field_7477) {
         return var4;
      } else {
         class_1799 var8 = new class_1799(Ku.TEA_CUP);
         if (var4.method_7960()) {
            return var8;
         } else {
            if (user instanceof class_1657 var6) {
               var6.method_31548().method_7398(var8);
            } else if (!world.field_9236) {
               user.method_5775(var8);
            }

            return var4;
         }
      }
   }
}
