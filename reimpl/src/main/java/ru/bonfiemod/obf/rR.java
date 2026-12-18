package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.co;

public final class rR {
   public static final String[] EVENTS = new String[]{"start", "combo_clean", "streak", "low", "result_high", "result_mid", "result_low", "quit"};
   public static final int VARIANTS = 2;

   rR() {
   }

   static class_2561 pick(GirlEntity girlEntity, String string) {
        String[] stringArray = new String[2];
        String callSite = ("bonfie.ddr." + ((String)girlEntity.girlAssetId()) + "." + (string) + ".");
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = (String)((Object)callSite) + (i + 1);
        }
        String string2 = co.pick(girlEntity, (String)((Object)("ddr/" + ((String)string))), stringArray);
        return string2 == null ? null : class_2561.method_43471((String)string2);
    }
}
