package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_7923;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2382;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.uA;

public final class uB {
   static final int TIER_STONE = 1;
   static final int HEIGHT = 8;
   static final int BUILDING_MIN = 40;
   static final int RADIUS = 16;
   static final int TIER_PLAIN = 0;
   static final double GROWTH_FACTOR = 1.4;
   static final int GROWTH_MIN = 60;
   static final int CHECK_INTERVAL = 12000;
   static final int TIER_FANCY = 2;

   public static String[] kinds() {
      return new String[]{"bigger", "plain", "stone", "fancy"};
   }

   static String tierKind(int tier) {
      return switch (tier) {
         case 1 -> "stone";
         case 2 -> "fancy";
         default -> "plain";
      };
   }

   uB() {
   }

   public static void tick(GirlEntity girlEntity) {
        boolean bl;
        if (girlEntity.field_6012 % 12000 != 0 || girlEntity.field_6012 == 0) {
            return;
        }
        if (girlEntity.getHomePos().isEmpty() || !girlEntity.isHomeInThisWorld()) {
            return;
        }
        class_1309 class_13092 = girlEntity.method_35057();
        if (!(class_13092 instanceof class_1657)) {
            return;
        }
        class_1657 class_16572 = (class_1657)class_13092;
        if (girlEntity.method_5858((class_1297)class_16572) > 1024.0) {
            return;
        }
        class_2338 class_23382 = girlEntity.getHomePos().get();
        if (girlEntity.method_24515().method_10262((class_2382)class_23382) > 1024.0) {
            return;
        }
        uA uA2 = uB.survey(girlEntity, class_23382);
        if (uA2.built < 40) {
            return;
        }
        int n = girlEntity.getBaseBuiltSeen();
        int n2 = girlEntity.getBaseTierSeen();
        if (n < 0) {
            girlEntity.setBaseSeen(uA2.built, uA2.tier);
            return;
        }
        boolean bl2 = (double)uA2.built >= (double)n * 1.4 && uA2.built - n >= 60;
        boolean bl3 = bl = uA2.tier > n2;
        if (!bl2 && !bl) {
            return;
        }
        girlEntity.setBaseSeen(uA2.built, uA2.tier);
        String string = bl ? uB.tierKind(uA2.tier) : "bigger";
        String callSite = ("bonfie.base." + ((String)string) + "." + (ci.girlId(girlEntity)) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2"), (((String)((Object)callSite)) + "3")};
        String callSite2 = ("base/" + ((String)string));
        String string2 = co.pick(girlEntity, (String)((Object)callSite2), stringArray);
        girlEntity.sayTo(class_16572, string2, SpeechPriority.REACTION, "base/impression");
        girlEntity.requestAction("look_around");
    }

   static boolean isFancy(class_2680 st) {
      String var1 = class_7923.field_41175.method_10221(st.method_26204()).method_12832();
      return var1.startsWith("polished_")
         || var1.startsWith("smooth_")
         || var1.contains("quartz")
         || var1.contains("_tiles")
         || var1.contains("chiseled_")
         || var1.contains("cut_")
         || var1.contains("prismarine")
         || var1.contains("purpur");
   }

   static uA survey(GirlEntity girl, class_2338 home) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      for (class_2338 var6 : class_2338.method_10097(home.method_10069(-16, -8, -16), home.method_10069(16, 8, 16))) {
         class_2680 var7 = girl.method_37908().method_8320(var6);
         if (!var7.method_26215()) {
            if (isFancy(var7)) {
               var4++;
            } else if (isStone(var7)) {
               var3++;
            } else if (isPlain(var7)) {
               var2++;
            }
         }
      }

      int var8 = var2 + var3 + var4;
      byte var9 = 0;
      if (var4 * 3 >= var8) {
         var9 = 2;
      } else if (var3 * 2 >= var8) {
         var9 = 1;
      }

      return new uA(var8, var9);
   }

   static boolean isStone(class_2680 st) {
      if (!st.method_26164(class_3481.field_15465) && !st.method_26164(class_3481.field_15504)) {
         String var1 = class_7923.field_41175.method_10221(st.method_26204()).method_12832();
         return var1.contains("cobblestone")
            || var1.contains("deepslate")
            || var1.contains("_bricks")
            || var1.equals("stone")
            || var1.contains("andesite")
            || var1.contains("granite")
            || var1.contains("diorite");
      } else {
         return true;
      }
   }

   static boolean isPlain(class_2680 st) {
      return st.method_26164(class_3481.field_15471)
         || st.method_26164(class_3481.field_15475)
         || st.method_26164(class_3481.field_15502)
         || st.method_26164(class_3481.field_15468)
         || st.method_26164(class_3481.field_17619)
         || st.method_26164(class_3481.field_15490);
   }
}
