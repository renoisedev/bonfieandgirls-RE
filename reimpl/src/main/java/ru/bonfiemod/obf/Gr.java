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
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_5321;
import ru.bonfiemod.obf.Ed;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gq;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class Gr {
   static final int TICK_INTERVAL = 20;
   static final double CIRCLE_RANGE = 6.0;
   static final Map<class_2338, Gq> FIRES = new HashMap<>();
   static final int LIFETIME_TICKS = 6000;
   static final int LINE_INTERVAL = 240;
   static final double ABANDON_RANGE = 50.0;

   static void tick(MinecraftServer server) {
      if (!FIRES.isEmpty() && server.method_3780() % 20 == 0) {
         int var1 = server.method_3780();
         Iterator<java.util.Map.Entry<net.minecraft.class_2338, Gq>> var2 = FIRES.entrySet().iterator();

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

   static void speakAtFire(class_3218 class_32182, Gq gq, class_3222 class_32222) {
        ArrayList<GirlEntity> arrayList = new ArrayList<GirlEntity>(class_32182.method_8390(GirlEntity.class, class_238.method_29968((class_243)gq.pos.method_46558()).method_1014(6.0), girlEntity -> girlEntity.method_5805() && girlEntity.method_6181() && girlEntity.method_35057() == class_32222));
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.sort(Comparator.comparingInt(class_1297::method_5628));
        GirlEntity girlEntity2 = (GirlEntity)((Object)arrayList.get(Math.floorMod(gq.speakerTurn++, arrayList.size())));
        String string = arrayList.size() > 1 ? "together" : "alone";
        String callSite = ("bonfie.campfire." + ((String)string) + "." + (ci.girlId(girlEntity2)) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2"), (((String)((Object)callSite)) + "3"), (((String)((Object)callSite)) + "4")};
        String callSite2 = ("campfire/" + ((String)string));
        String string2 = co.pick(girlEntity2, (String)((Object)callSite2), stringArray);
        girlEntity2.sayTo((class_1657)class_32222, string2, SpeechPriority.AMBIENT, (String)((Object)callSite2));
        girlEntity2.requestAction("warm_hands");
        Ed.onPositiveInteraction(girlEntity2, 1.0f);
        girlEntity2.setMoodReason(MoodReason.TOGETHER);
    }

   public static void lit(GirlEntity girl, class_1657 owner, class_2338 pos) {
      if (girl.method_37908().method_8503() != null) {
         FIRES.put(pos.method_10062(), new Gq(pos, girl.method_37908().method_27983(), owner.method_5667(), girl.method_37908().method_8503().method_3780()));
      }
   }

   static void burnOut(class_3218 world, class_2338 pos) {
      world.method_8650(pos, false);
      world.method_14199(class_2398.field_11237, pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5, 12, 0.2, 0.2, 0.2, 0.01);
      world.method_8396(null, pos, class_3417.field_15102, class_3419.field_15245, 0.7F, 1.0F);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Gr::tick);
   }

   Gr() {
   }
}
