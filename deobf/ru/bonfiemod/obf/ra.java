package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5602;
import net.minecraft.class_609;
import net.minecraft.class_927;
import net.minecraft.class_997;
import net.minecraft.class_5617.class_5618;

public final class ra extends class_927<Il, class_609<Il>> {
   private static final class_2960[] TEXTURES = new class_2960[Il.COLORS.length];

   public class_2960 getTexture(Il slime) {
      return TEXTURES[slime.color()];
   }

   public ra(class_5618 context) {
      super(context, new class_609(context.method_32167(class_5602.field_27654)), 0.25F);
      this.method_4046(new class_997(this, context.method_32170()));
   }

   protected void scale(Il slime, class_4587 matrices, float tickDelta) {
      matrices.method_22905(0.999F, 0.999F, 0.999F);
      matrices.method_46416(0.0F, 0.001F, 0.0F);
      float var4 = class_3532.method_16439(tickDelta, slime.lastStretch, slime.stretch) / 1.5F;
      float var5 = 1.0F / (var4 + 1.0F);
      matrices.method_22905(var5, 1.0F / var5, var5);
   }

   static {
      for (int var0 = 0; var0 < TEXTURES.length; var0++) {
         TEXTURES[var0] = new class_2960(
            "bonfie",
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/virtual_slime/",".png">(Il.COLORS[var0])
         );
      }
   }
}
