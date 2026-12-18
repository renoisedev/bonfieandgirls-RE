package ru.bonfiemod.obf;

import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class by extends class_2383 {
   private static final class_265 ALONG_X = class_2248.method_9541(2.0, 0.0, 6.5, 14.0, 11.0, 9.5);
   private static final class_265 ALONG_Z = class_2248.method_9541(6.5, 0.0, 2.0, 9.5, 11.0, 14.0);

   public class_2680 method_9598(class_2680 state, class_2470 rotation) {
      return (class_2680)state.method_11657(field_11177, rotation.method_10503((class_2350)state.method_11654(field_11177)));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_11177});
   }

   public by(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(field_11177, class_2350.field_11043));
   }

   public class_2680 method_9569(class_2680 state, class_2415 mirror) {
      return state.method_26186(mirror.method_10345((class_2350)state.method_11654(field_11177)));
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return this.method_9530(state, world, pos, context);
   }

   public class_2680 method_9605(class_1750 ctx) {
      return (class_2680)this.method_9564().method_11657(field_11177, ctx.method_8042().method_10153());
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return ((class_2350)state.method_11654(field_11177)).method_10166() == class_2351.field_11048 ? ALONG_Z : ALONG_X;
   }
}
