package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.survival.SurvivalEvent;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.HA;

public final class HB {
   static final double RADIUS = 24.0;
   static final Deque<HA> QUEUE = new ArrayDeque<>();
   static final int START_DELAY = 60;
   static final int GAP_TICKS = 40;
   static int delay;

   static void tick(MinecraftServer server) {
      if (!QUEUE.isEmpty()) {
         if (--delay <= 0) {
            delay = 40;
            HA var1 = QUEUE.pollFirst();
            class_3222 var2 = server.method_3760().method_14602(var1.ownerId());
            if (var2 == null) {
               QUEUE.removeIf(rest -> rest.ownerId().equals(var1.ownerId()));
            } else {
               Iterator var3 = var2.method_37908()
                  .method_18023(
                     class_5575.method_31795(GirlEntity.class),
                     var2.method_5829().method_1014(24.0),
                     candidate -> candidate.method_5805() && candidate.method_5667().equals(var1.girlId())
                  )
                  .iterator();
               if (var3.hasNext()) {
                  GirlEntity var4 = (GirlEntity)var3.next();
                  var4.sayTo(var2, var1.key(), SpeechPriority.REACTION, null);
                  var4.requestAction("wave");
                  var4.triggerDynamicSmile();
                  var4.getRelationship().addStory(2.0F);
               }
            }
         }
      }
   }

   HB() {
   }

   static void begin(class_3222 class_32222, GirlEntity girlEntity, SurvivalEvent survivalEvent) {
        ArrayList<GirlEntity> arrayList = new ArrayList<GirlEntity>();
        for (Object object : class_32222.method_37908().method_18023(class_5575.method_31795(GirlEntity.class), class_32222.method_5829().method_1014(24.0), girlEntity2 -> girlEntity2.method_5805() && girlEntity2.method_6171((class_1309)class_32222) && girlEntity2 != girlEntity)) {
            arrayList.add((GirlEntity)((Object)object));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String string = survivalEvent == SurvivalEvent.DAY_1000 ? "thousand" : "jubilee";
        for (GirlEntity girlEntity3 : arrayList) {
            QUEUE.add(new HA(class_32222.method_5667(), girlEntity3.method_5667(), (String)((Object)("bonfie.survival.chorus." + ((String)string) + "." + (girlEntity3.girlAssetId())))));
        }
        delay = 60;
        class_32222.method_7353((class_2561)class_2561.method_43471((String)"bonfie.survival.chorus.notice"), false);
    }

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         QUEUE.clear();
         delay = 0;
      });
   }
}
