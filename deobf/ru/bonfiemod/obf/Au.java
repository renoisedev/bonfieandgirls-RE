package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

public enum Au {
   WORKING,
   IDLE,
   WALKING,
   NOT_SEEN,
   BAG_FULL,
   DONE,
   UNREACHABLE,
   ONLY_HOME,
   WAIT_PLACE,
   NOTHING_FOUND,
   NO_BLOCK,
   DEPOSITING,
   SEARCHING;

   public static Au byId(int id) {
      Au[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : IDLE;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.gather.status.">(this.name().toLowerCase(Locale.ROOT));
   }
}
