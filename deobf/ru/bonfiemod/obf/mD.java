package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;

public record mD(String id, class_1799 icon, List<mB> blocks, String titleKey) {
   public mD(String id, class_1799 icon, List<mB> blocks) {
      this(idx, iconx, blocksx, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.guide.chapter.">(idx));
   }
}
