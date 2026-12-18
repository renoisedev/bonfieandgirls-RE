package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_7923;
import ru.bonfiemod.chatter.SpeechPriority;

public final class uB {
   private static final int TIER_STONE = 1;
   private static final int HEIGHT = 8;
   private static final int BUILDING_MIN = 40;
   private static final int RADIUS = 16;
   private static final int TIER_PLAIN = 0;
   private static final double GROWTH_FACTOR = 1.4;
   private static final int GROWTH_MIN = 60;
   private static final int CHECK_INTERVAL = 12000;
   private static final int TIER_FANCY = 2;

   public static String[] kinds() {
      return new String[]{"bigger", "plain", "stone", "fancy"};
   }

   private static String tierKind(int tier) {
      return switch (tier) {
         case 1 -> "stone";
         case 2 -> "fancy";
         default -> "plain";
      };
   }

   private uB() {
   }

   public static void tick(GirlEntity girl) {
      if (girl.field_6012 % 12000 == 0 && girl.field_6012 != 0) {
         if (!girl.getHomePos().isEmpty() && girl.isHomeInThisWorld()) {
            if (girl.method_35057() instanceof class_1657 var1) {
               if (!(girl.method_5858(var1) > 1024.0)) {
                  class_2338 var13 = girl.getHomePos().get();
                  if (!(girl.method_24515().method_10262(var13) > 1024.0)) {
                     uA var3 = survey(girl, var13);
                     if (var3.built >= 40) {
                        int var4 = girl.getBaseBuiltSeen();
                        int var5 = girl.getBaseTierSeen();
                        if (var4 < 0) {
                           girl.setBaseSeen(var3.built, var3.tier);
                        } else {
                           boolean var6 = var3.built >= var4 * 1.4 && var3.built - var4 >= 60;
                           boolean var7 = var3.tier > var5;
                           if (var6 || var7) {
                              girl.setBaseSeen(var3.built, var3.tier);
                              String var8 = var7 ? tierKind(var3.tier) : "bigger";
                              String var9 = var8 + ci.girlId(girl);
                              String[] var10 = new String[]{
                                 StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var9),
                                 StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var9),
                                 StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var9)
                              };
                              String var11 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","base/">(var8);
                              String var12 = co.pick(girl, var11, var10);
                              girl.sayTo(var1, var12, SpeechPriority.REACTION, "base/impression");
                              girl.requestAction("look_around");
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean isFancy(class_2680 st) {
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

   private static uA survey(GirlEntity girl, class_2338 home) {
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

   private static boolean isStone(class_2680 st) {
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

   private static boolean isPlain(class_2680 st) {
      return st.method_26164(class_3481.field_15471)
         || st.method_26164(class_3481.field_15475)
         || st.method_26164(class_3481.field_15502)
         || st.method_26164(class_3481.field_15468)
         || st.method_26164(class_3481.field_17619)
         || st.method_26164(class_3481.field_15490);
   }
}
