package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;

public final class vO {
   private static final long NIGHT_END = 23000L;
   private static final int BUSY_NIGHT = 4;
   private static final long NIGHT_START = 13000L;

   private vO() {
   }

   public static String[] kinds() {
      return new String[]{"quiet", "some", "busy"};
   }

   public static void tick(GirlEntity girl) {
      if (girl.getMode() != BonfieMode.GUARD) {
         girl.setNightWatchCount(-1);
      } else {
         long var1 = girl.method_37908().method_8532() % 24000L;
         boolean var3 = var1 >= 13000L && var1 < 23000L;
         if (var3) {
            if (girl.getNightWatchCount() < 0) {
               girl.setNightWatchCount(0);
            }
         } else {
            int var4 = girl.getNightWatchCount();
            if (var4 >= 0) {
               girl.setNightWatchCount(-1);
               if (girl.method_35057() instanceof class_1657 var5) {
                  String var10 = var4 == 0 ? "quiet" : (var4 >= 4 ? "busy" : "some");
                  String var7 = var10 + ci.girlId(girl);
                  String[] var8 = new String[]{
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var7),
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var7),
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var7)
                  };
                  String var9 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","watch/">(var10);
                  girl.sayTo(var5, co.pick(girl, var9, var8), SpeechPriority.RESPONSE, var9);
                  girl.requestAction("stretch");
               }
            }
         }
      }
   }
}
