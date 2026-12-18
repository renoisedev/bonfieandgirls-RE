package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;

public record mC(String id, class_1799 icon, List<mD> chapters) {
   public String titleKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.guide.category.">(this.id);
   }
}
