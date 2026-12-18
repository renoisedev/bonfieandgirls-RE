package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_1793;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.software.GirlSoftware;

public class Cw extends class_1792 {
   private final String girlId;
   private final GirlSoftware software;

   public GirlSoftware getSoftware() {
      return this.software;
   }

   private String ownerNameKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(this.girlId);
   }

   public static Cw of(class_1799 stack) {
      return stack.method_7909() instanceof Cw var1 ? var1 : null;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      if (!world.field_9236) {
         user.method_7353(class_2561.method_43471("bonfie.software.use_on_girl").method_27692(class_124.field_1054), true);
      }

      return class_1271.method_29237(user.method_5998(hand), world.field_9236);
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(
         class_2561.method_43469("bonfie.software.tooltip.owner", new Object[]{class_2561.method_43471(this.ownerNameKey())})
            .method_27692(class_124.field_1080)
      );
      tooltip.add(class_2561.method_43469("bonfie.software.tooltip.version", new Object[]{this.software.display()}).method_27692(class_124.field_1075));
      tooltip.add(
         (CompanionVariant.endlessChargeOf(this.girlId)
               ? class_2561.method_43471("bonfie.software.tooltip.battery_endless")
               : class_2561.method_43469("bonfie.software.tooltip.battery", new Object[]{this.software.batteryDays()}))
            .method_27692(class_124.field_1063)
      );
      tooltip.add(
         class_2561.method_43469("bonfie.software.tooltip.wear", new Object[]{Math.round((1.0F - this.software.wearFactor()) * 100.0F)})
            .method_27692(class_124.field_1063)
      );
      tooltip.add(class_2561.method_43469("bonfie.software.tooltip.health", new Object[]{this.software.bonusHealth()}).method_27692(class_124.field_1063));
      tooltip.add(
         class_2561.method_43469("bonfie.software.tooltip.work", new Object[]{Math.round((this.software.workFactor() - 1.0F) * 100.0F)})
            .method_27692(class_124.field_1063)
      );
      tooltip.add(class_2561.method_43471("bonfie.software.tooltip.consumed").method_27692(class_124.field_1079));
   }

   public String getGirlId() {
      return this.girlId;
   }

   public static boolean matches(class_1799 stack, String girlId) {
      return stack.method_7909() instanceof Cw var2 && var2.girlId.equals(girlIdx);
   }

   public Cw(String girlId, GirlSoftware software, class_1793 settings) {
      super(settings.method_7889(1));
      this.girlId = girlIdx;
      this.software = softwarex;
   }
}
