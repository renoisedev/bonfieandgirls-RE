package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_5321;
import net.minecraft.class_4970.class_2251;
import ru.bonfiemod.sound.BonfieSong;

public class bu extends class_2248 implements br {
   private static final int HOLD_TICKS = 40;
   private static final int GAP_TICKS = 6;
   private static final Map<class_5321<class_1937>, bt> STATES = new HashMap<>();

   private static void next(class_3218 world, class_2338 pos, class_1657 player, bt s) {
      stop(world, s);
      BonfieSong[] var4 = BonfieSong.values();
      s.track = (s.track + 1) % var4.length;
      BonfieSong var5 = var4[s.track];
      world.method_8396(null, pos, var5.getSound(), class_3419.field_15247, 2.0F, 1.0F);
      player.method_7353(class_2561.method_43469("bonfie.inner.music.now", new Object[]{class_2561.method_43471(var5.getNameKey())}), true);
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (world.field_9236) {
         return class_1269.field_5812;
      } else {
         class_3218 var7 = (class_3218)world;
         bt var8 = STATES.computeIfAbsent(world.method_27983(), k -> new bt());
         long var9 = world.method_8510();
         boolean var11 = var9 - var8.lastClick <= 6L;
         var8.lastClick = var9;
         if (!var11) {
            var8.holdStart = var9;
            var8.holdUsed = false;
            next(var7, pos, player, var8);
            return class_1269.field_5812;
         } else {
            if (!var8.holdUsed && var9 - var8.holdStart >= 40L) {
               var8.holdUsed = true;
               stop(var7, var8);
               player.method_7353(class_2561.method_43471("bonfie.inner.music.off"), true);
            }

            return class_1269.field_5812;
         }
      }
   }

   private static void stop(class_3218 world, bt s) {
      if (s.track >= 0) {
         Ev.stopTrackAround(world, BonfieSong.values()[s.track].getSound());
         s.track = s.track;
      }
   }

   public bu(class_2251 settings) {
      super(settings);
   }
}
