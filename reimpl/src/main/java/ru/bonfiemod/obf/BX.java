package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_1792.class_1793;

public class BX extends class_1792 {
   static final String POS1 = "BonfiePos1";
   static final String POS2 = "BonfiePos2";

   public class_1269 method_7884(class_1838 context) {
      class_1657 var2 = context.method_8036();
      if (var2 == null) {
         return class_1269.field_5811;
      } else {
         class_1799 var3 = context.method_8041();
         if (!context.method_8045().field_9236) {
            class_2338 var4 = context.method_8037();
            setPos(var3, "BonfiePos2", var4);
            var2.method_7353(
               class_2561.method_43469("bonfie.home.selector.pos2", new Object[]{var4.method_10263(), var4.method_10264(), var4.method_10260()}), true
            );
            announce(var2, var3);
         }

         return class_1269.field_5812;
      }
   }

   static class_2338 pos(class_1799 stack, String key) {
      class_2487 var2 = stack.method_7969();
      if (var2 != null && var2.method_10545(key)) {
         int[] var3 = var2.method_10561(key);
         return var3.length >= 3 ? new class_2338(var3[0], var3[1], var3[2]) : null;
      } else {
         return null;
      }
   }

   static class_2561 point(String string, class_2338 class_23382) {
        class_5250 class_52502 = class_23382 == null ? class_2561.method_43471((String)"bonfie.home.selector.tip_none") : class_2561.method_43470((String)((Object)(((int)class_23382.method_10263()) + ", " + ((int)class_23382.method_10264()) + ", " + (class_23382.method_10260()))));
        return class_2561.method_43469((String)string, (Object[])new Object[]{class_52502}).method_27692(class_124.field_1063);
    }

   static void setPos(class_1799 stack, String key, class_2338 pos) {
      stack.method_7948().method_10539(key, new int[]{pos.method_10263(), pos.method_10264(), pos.method_10260()});
   }

   public static void register() {
      AttackBlockCallback.EVENT
         .register(
            (AttackBlockCallback)(player, world, hand, pos, direction) -> {
               class_1799 var5 = player.method_5998(hand);
               if (!(var5.method_7909() instanceof BX)) {
                  return class_1269.field_5811;
               } else {
                  if (!world.field_9236) {
                     setPos(var5, "BonfiePos1", pos);
                     player.method_7353(
                        class_2561.method_43469("bonfie.home.selector.pos1", new Object[]{pos.method_10263(), pos.method_10264(), pos.method_10260()}), true
                     );
                     announce(player, var5);
                  }

                  return class_1269.field_5812;
               }
            }
         );
   }

   public static boolean isComplete(class_1799 stack) {
      class_2338 var1 = pos(stack, "BonfiePos1");
      class_2338 var2 = pos(stack, "BonfiePos2");
      return var1 != null && var2 != null && problemWith(var1, var2) == null;
   }

   public BX(class_1793 settings) {
      super(settings);
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      return class_1271.method_22430(user.method_5998(hand));
   }

   static void announce(class_1657 player, class_1799 stack) {
      class_2338 var2 = pos(stack, "BonfiePos1");
      class_2338 var3 = pos(stack, "BonfiePos2");
      if (var2 != null && var3 != null) {
         int var4 = Math.abs(var2.method_10263() - var3.method_10263()) + 1;
         int var5 = Math.abs(var2.method_10260() - var3.method_10260()) + 1;
         String var6 = problemWith(var2, var3);
         if (var6 != null) {
            player.method_7353(class_2561.method_43469(var6, new Object[]{var4, var5}).method_27692(class_124.field_1061), false);
         } else {
            player.method_7353(class_2561.method_43469("bonfie.home.selector.ready", new Object[]{var4, var5}), false);
         }
      } else {
         player.method_7353(class_2561.method_43471("bonfie.home.selector.need_both"), false);
      }
   }

   public static String problemWith(class_2338 a, class_2338 b) {
      int var2 = Math.abs(a.method_10263() - b.method_10263()) + 1;
      int var3 = Math.abs(a.method_10260() - b.method_10260()) + 1;
      if (var2 > 256 || var3 > 256) {
         return "bonfie.home.selector.too_big";
      } else {
         return var2 >= 5 && var3 >= 5 ? null : "bonfie.home.selector.too_small";
      }
   }

   public static class_2338 pos(class_1799 stack, boolean second) {
      return pos(stack, second ? "BonfiePos2" : "BonfiePos1");
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      class_2338 var5 = pos(stack, "BonfiePos1");
      class_2338 var6 = pos(stack, "BonfiePos2");
      tooltip.add(class_2561.method_43471("bonfie.home.selector.tip").method_27692(class_124.field_1080));
      tooltip.add(point("bonfie.home.selector.tip_pos1", var5));
      tooltip.add(point("bonfie.home.selector.tip_pos2", var6));
      if (var5 != null && var6 != null) {
         tooltip.add(
            class_2561.method_43469(
                  "bonfie.home.selector.tip_size",
                  new Object[]{Math.abs(var5.method_10263() - var6.method_10263()) + 1, Math.abs(var5.method_10260() - var6.method_10260()) + 1}
               )
               .method_27692(class_124.field_1063)
         );
      }
   }

   public static void clear(class_1799 stack) {
      class_2487 var1 = stack.method_7969();
      if (var1 != null) {
         var1.method_10551("BonfiePos1");
         var1.method_10551("BonfiePos2");
      }
   }
}
