package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class vO {
   static final long NIGHT_END = 23000L;
   static final int BUSY_NIGHT = 4;
   static final long NIGHT_START = 13000L;

   vO() {
   }

   public static String[] kinds() {
      return new String[]{"quiet", "some", "busy"};
   }

   public static void tick(GirlEntity girlEntity) {
        boolean bl;
        if (girlEntity.getMode() != BonfieMode.GUARD) {
            girlEntity.setNightWatchCount(-1);
            return;
        }
        long l = girlEntity.method_37908().method_8532() % 24000L;
        boolean bl2 = bl = l >= 13000L && l < 23000L;
        if (bl) {
            if (girlEntity.getNightWatchCount() < 0) {
                girlEntity.setNightWatchCount(0);
            }
            return;
        }
        int n = girlEntity.getNightWatchCount();
        if (n < 0) {
            return;
        }
        girlEntity.setNightWatchCount(-1);
        Object object = girlEntity.method_35057();
        if (!(object instanceof class_1657)) {
            return;
        }
        class_1657 class_16572 = (class_1657)object;
        object = n == 0 ? "quiet" : (n >= 4 ? "busy" : "some");
        String callSite = ("bonfie.watch." + ((String)object) + "." + (ci.girlId(girlEntity)) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2"), (((String)((Object)callSite)) + "3")};
        String callSite2 = ("watch/" + ((String)object));
        girlEntity.sayTo(class_16572, co.pick(girlEntity, (String)((Object)callSite2), stringArray), SpeechPriority.RESPONSE, (String)((Object)callSite2));
        girlEntity.requestAction("stretch");
    }
}
