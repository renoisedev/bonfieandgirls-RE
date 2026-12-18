package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_1948;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3227;
import net.minecraft.class_3230;
import net.minecraft.class_3610;
import net.minecraft.class_4076;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;
import org.slf4j.LoggerFactory;
import ru.bonfiemod.mixin.ChunkHolderAccess;
import net.minecraft.class_1937;
import net.minecraft.class_2791;
import net.minecraft.class_4538;
import net.minecraft.class_5281;
import net.minecraft.class_5425;
import net.minecraft.class_6880;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.HV;
import ru.bonfiemod.obf.HZ;
import ru.bonfiemod.obf.Id;
import ru.bonfiemod.obf.Ie;
import ru.bonfiemod.obf.Ih;
import ru.bonfiemod.obf.In;
import ru.bonfiemod.obf.Iq;
import ru.bonfiemod.obf.Ir;
import ru.bonfiemod.obf.Ju;
import ru.bonfiemod.obf.Jw;
import ru.bonfiemod.obf.Kd;

public final class If {
   static final String GEN_TAG = "bonfie_vgen_";
   static final long BUDGET_NANOS = 25000000L;
   static final Map<String, Ie> JOBS = new HashMap<>();
   static final class_3230<class_1923> REGEN = class_3230.method_14291("bonfie_virtual_regen", Comparator.comparingLong(class_1923::method_8324));

   static void release(Ie job, class_1923 pos) {
      job.world.method_14178().method_17300(REGEN, pos, 2, pos);
   }

   If() {
   }

   static void scheduleFlow(Ie job, class_1923 pos) {
      List<net.minecraft.class_2338> var2 = job.flowing.remove(pos.method_8324());
      if (var2 != null) {
         for (class_2338 var4 : var2) {
            class_3610 var5 = job.world.method_8316(var4);
            if (!var5.method_15769()) {
               job.world.method_39281(var4, var5.method_15772(), var5.method_15772().method_15789(job.world));
            }
         }
      }
   }

   static boolean fill(Ie job, class_1923 pos) {
      class_3218 var2 = job.world;
      if (!exists(var2, pos)) {
         return false;
      } else {
         var2.method_14178().method_17297(REGEN, pos, 2, pos);
         job.ticketed.addLast(pos);
         class_2818 var3 = var2.method_8497(pos.field_9181, pos.field_9180);

         for (class_2338 var5 : (Iterable<class_2338>)(new ArrayList(var3.method_12021()))) {
            var3.method_12041(var5);
         }

         ArrayList var6 = new ArrayList();
         Ju.fill(var3, job.terrain, p -> var6.add(p.method_10062()));
         if (!var6.isEmpty()) {
            job.flowing.put(pos.method_8324(), var6);
         }

         job.lightReset.put(pos.method_8324(), resetLight(var2, var3));
         var3.method_12008(true);
         return true;
      }
   }

   static boolean step(Ie job) {
      boolean var1 = job.fillIndex >= job.order.size();
      if (job.filled.isEmpty() || !var1 && job.fillIndex - indexOf(job, job.filled.peekFirst()) <= job.width + 1) {
         if (!var1) {
            return fillNext(job);
         } else {
            while (!job.ticketed.isEmpty()) {
               release(job, job.ticketed.pollFirst());
            }

            return false;
         }
      } else if (!neighboursReset(job, job.filled.peekFirst())) {
         if (!var1) {
            return fillNext(job);
         } else {
            job.waiting = true;
            return true;
         }
      } else {
         decorate(job, job.filled.pollFirst());
         releaseOld(job);
         return true;
      }
   }

   public static boolean running(String girl) {
      return JOBS.containsKey(girl) || Ih.running(girl);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(If::tick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> JOBS.clear());
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (In.isVirtual(world) && !(entity instanceof class_1657) && !(entity instanceof GirlEntity)) {
            Iq var2 = Ir.get(world.method_8503()).space(In.girlOf(world));
            if (var2 != null) {
               String var3 = "bonfie_vgen_" + var2.generation;

               for (String var5 : entity.method_5752()) {
                  if (var5.startsWith("bonfie_vgen_")) {
                     if (!var5.equals(var3)) {
                        entity.method_31472();
                     }

                     return;
                  }
               }

               entity.method_5780(var3);
            }
         }
      });
   }

   static boolean fillNext(Ie job) {
      class_1923 var1 = job.order.get(job.fillIndex++);
      if (fill(job, var1)) {
         job.filled.addLast(var1);
      }

      return true;
   }

   static int indexOf(Ie job, class_1923 pos) {
      int var2 = job.width / 2;
      return (pos.field_9180 + var2) * job.width + pos.field_9181 + var2;
   }

   static void report(MinecraftServer server, Ie job) {
      int var2 = (int)(100L * job.fillIndex / Math.max(1, job.order.size()));
      if (var2 / 20 != job.lastPercent / 20 && job.asker != null) {
         job.lastPercent = var2;
         class_3222 var3 = server.method_3760().method_14602(job.asker);
         if (var3 != null) {
            var3.method_7353(class_2561.method_43469("bonfie.virtual.regen_progress", new Object[]{var2}), true);
         }
      }
   }

   public static void start(MinecraftServer server, String girl, class_3222 asker) {
      if (running(girl)) {
         if (asker != null) {
            asker.method_7353(class_2561.method_43471("bonfie.virtual.regen_busy"), false);
         }
      } else {
         class_3218 var3 = server.method_3847(In.keyFor(girl));
         if (var3 != null) {
            for (class_3222 var5 : (Iterable<class_3222>)(new ArrayList(var3.method_18456()))) {
               HV.leave(var5);
               var5.method_7353(class_2561.method_43471("bonfie.virtual.regen_evacuated"), false);
            }

            HV.expel(server, girl, null);
            Ir var11 = Ir.get(server);
            var11.reseed(girl, var3.method_8409().method_43055() ^ System.nanoTime());
            ArrayList<class_1297> var12 = new ArrayList<>();

            for (class_1297 var7 : var3.method_27909()) {
               if (!(var7 instanceof class_1657) && !(var7 instanceof GirlEntity)) {
                  var12.add(var7);
               }
            }

            var12.forEach(class_1297::method_31472);
            Iq var13 = var11.space(girl);
            Ie var14 = new Ie(girl, var3, Kd.of(var13.seed), asker == null ? null : asker.method_5667());
            byte var8 = 21;
            var14.width = var8 * 2 + 1;

            for (int var9 = -var8; var9 <= var8; var9++) {
               for (int var10 = -var8; var10 <= var8; var10++) {
                  var14.order.add(new class_1923(var10, var9));
               }
            }

            JOBS.put(girl, var14);
            if (asker != null) {
               asker.method_7353(class_2561.method_43471("bonfie.virtual.regen_started"), false);
            }
         }
      }
   }

   static void finish(MinecraftServer server, Ie job) {
      Id.build(job.world);
      LoggerFactory.getLogger("bonfie").info("Виртуальное пространство {} пересоздано", job.girl);
      class_3222 var2 = job.asker == null ? null : server.method_3760().method_14602(job.asker);
      if (var2 != null) {
         var2.method_7353(class_2561.method_43471("bonfie.virtual.regen_done"), false);
         HZ.sendState(var2, job.girl, false);
      }
   }

   static void tick(MinecraftServer server) {
      if (!JOBS.isEmpty()) {
         long var1 = System.nanoTime() + 25000000L;
         Iterator<Ie> var3 = JOBS.values().iterator();

         while (var3.hasNext()) {
            Ie var4 = (Ie)var3.next();
            var4.waiting = false;

            while (!var4.waiting && System.nanoTime() < var1) {
               if (!step(var4)) {
                  finish(server, var4);
                  var3.remove();
                  break;
               }
            }

            report(server, var4);
         }
      }
   }

   static boolean neighboursReset(Ie job, class_1923 pos) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            CompletableFuture<?> var4 = job.lightReset.get(class_1923.method_8331(pos.field_9181 + var3, pos.field_9180 + var2));
            if (var4 != null && !var4.isDone()) {
               return false;
            }
         }
      }

      return true;
   }

   static void decorate(Ie job, class_1923 pos) {
      class_2818 var2 = job.world.method_8497(pos.field_9181, pos.field_9180);
      job.world.method_14178().method_17293().method_17310(var2, false);
      Jw.decorate(job.world, var2, job.terrain, job.world.method_14178().method_12129());
      scheduleFlow(job, pos);
      class_5819 var3 = class_5819.method_43049(pos.method_8324() ^ job.terrain.hashCode());
      if (var3.method_43048(9) == 0) {
         class_1948.method_8661(job.world, job.world.method_23753(pos.method_8323().method_33096(70)), pos, var3);
      }

      var2.method_12008(true);
   }

   static boolean exists(class_3218 world, class_1923 pos) {
      if (world.method_8393(pos.field_9181, pos.field_9180)) {
         return true;
      } else {
         ChunkHolderAccess var2 = (ChunkHolderAccess)world.method_14178().field_17254;
         return var2.bonfie$currentHolder(pos.method_8324()) == null && !var2.bonfie$chunksToUnload().containsKey(pos.method_8324())
            ? ((Optional)world.method_14178().field_17254.method_23696(pos).join()).isPresent()
            : true;
      }
   }

   static void releaseOld(Ie job) {
      if (!job.filled.isEmpty()) {
         int var1 = indexOf(job, job.filled.peekFirst());

         while (!job.ticketed.isEmpty() && indexOf(job, job.ticketed.peekFirst()) < var1 - job.width * 2) {
            release(job, job.ticketed.pollFirst());
         }
      }
   }

   static CompletableFuture<?> resetLight(class_3218 world, class_2818 chunk) {
      chunk.method_51522();
      class_3227 var2 = world.method_14178().method_17293();
      class_1923 var3 = chunk.method_12004();
      class_2826[] var4 = chunk.method_12006();

      for (int var5 = 0; var5 < chunk.method_32890(); var5++) {
         class_4076 var6 = class_4076.method_18681(var3, world.method_31604(var5));
         var2.method_15551(var6, var4[var5].method_38292());

         for (class_1944 var10 : class_1944.values()) {
            if (var2.method_15562(var10).method_15544(var6) != null) {
               var2.method_15558(var10, var6, new class_2804());
            }
         }
      }

      return var2.method_51285(chunk, true);
   }
}
