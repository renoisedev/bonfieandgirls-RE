package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.mood.MoodReason;

public final class Gr {
   private static final int TICK_INTERVAL = 20;
   private static final double CIRCLE_RANGE = 6.0;
   private static final Map<class_2338, Gq> FIRES = new HashMap<>();
   private static final int LIFETIME_TICKS = 6000;
   private static final int LINE_INTERVAL = 240;
   private static final double ABANDON_RANGE = 50.0;

   private static void tick(MinecraftServer server) {
      if (!FIRES.isEmpty() && server.method_3780() % 20 == 0) {
         int var1 = server.method_3780();
         Iterator var2 = FIRES.entrySet().iterator();

         while (var2.hasNext()) {
            Gq var3 = (Gq)((Entry)var2.next()).getValue();
            class_3218 var4 = server.method_3847(var3.world);
            if (var4 == null) {
               var2.remove();
            } else if (!var4.method_8320(var3.pos).method_27852(class_2246.field_17350)) {
               var2.remove();
            } else {
               class_3222 var5 = server.method_3760().method_14602(var3.owner);
               boolean var6 = var5 == null || var5.method_37908() != var4 || Math.sqrt(var5.method_24515().method_10262(var3.pos)) > 50.0;
               if (var1 >= var3.expiresAt || var6) {
                  burnOut(var4, var3.pos);
                  var2.remove();
               } else if (var1 >= var3.nextLineAt) {
                  var3.nextLineAt = var1 + 240;
                  speakAtFire(var4, var3, var5);
               }
            }
         }
      }
   }

   public static String[] kinds() {
      return new String[]{"alone", "together"};
   }

   private static void speakAtFire(class_3218 world, Gq fire, class_3222 owner) {
      ArrayList var3 = new ArrayList(
         world.method_8390(
            GirlEntity.class,
            class_238.method_29968(fire.pos.method_46558()).method_1014(6.0),
            g -> g.method_5805() && g.method_6181() && g.method_35057() == owner
         )
      );
      if (!var3.isEmpty()) {
         var3.sort(Comparator.comparingInt(class_1297::method_5628));
         GirlEntity var4 = (GirlEntity)var3.get(Math.floorMod(fire.speakerTurn++, var3.size()));
         String var5 = var3.size() > 1 ? "together" : "alone";
         String var6 = var5 + ci.girlId(var4);
         String[] var7 = new String[]{
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var6),
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var6),
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var6),
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","4">(var6)
         };
         String var8 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","campfire/">(var5);
         String var9 = co.pick(var4, var8, var7);
         var4.sayTo(owner, var9, SpeechPriority.AMBIENT, var8);
         var4.requestAction("warm_hands");
         Ed.onPositiveInteraction(var4, 1.0F);
         var4.setMoodReason(MoodReason.TOGETHER);
      }
   }

   public static void lit(GirlEntity girl, class_1657 owner, class_2338 pos) {
      if (girl.method_37908().method_8503() != null) {
         FIRES.put(pos.method_10062(), new Gq(pos, girl.method_37908().method_27983(), owner.method_5667(), girl.method_37908().method_8503().method_3780()));
      }
   }

   private static void burnOut(class_3218 world, class_2338 pos) {
      world.method_8650(pos, false);
      world.method_14199(class_2398.field_11237, pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5, 12, 0.2, 0.2, 0.2, 0.01);
      world.method_8396(null, pos, class_3417.field_15102, class_3419.field_15245, 0.7F, 1.0F);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Gr::tick);
   }

   private Gr() {
   }
}
