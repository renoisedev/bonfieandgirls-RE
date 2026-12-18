package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2839;
import net.minecraft.class_2843;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3230;
import net.minecraft.class_3233;
import net.minecraft.class_3481;
import net.minecraft.class_7924;
import net.minecraft.class_2338.class_2339;
import net.minecraft.server.MinecraftServer;

public final class Ih {
   private static final class_3230<class_1923> RESTORE = class_3230.method_14291("bonfie_virtual_restore", Comparator.comparingLong(class_1923::method_8324));
   private static final int FOREIGN_REACH = 2;
   private static final Map<String, Ig> JOBS = new HashMap<>();
   private static final long BUDGET_NANOS = 25000000L;

   private static boolean step(Ig job) {
      if (job.index >= job.targets.size()) {
         return false;
      } else {
         class_1923 var1 = job.targets.get(job.index);

         for (int var2 = -1; var2 <= 1; var2++) {
            for (int var3 = -1; var3 <= 1; var3++) {
               class_1923 var4 = new class_1923(var1.field_9181 + var3, var1.field_9180 + var2);
               if (!job.decorated.contains(var4.method_8324())) {
                  for (int var5 = -1; var5 <= 1; var5++) {
                     for (int var6 = -1; var6 <= 1; var6++) {
                        if (draft(job, var4.field_9181 + var6, var4.field_9180 + var5, true)) {
                           return true;
                        }
                     }
                  }

                  decorateDraft(job, var4);
                  return true;
               }
            }
         }

         merge(job, var1);
         job.index++;
         forget(job, var1);
         return true;
      }
   }

   private static boolean nearForeign(Ig job, class_2818 chunk, class_1923 pos, byte[] memo, int span, int bottom, int height, class_2338 at) {
      class_2339 var8 = new class_2339();

      for (int var9 = -2; var9 <= 2; var9++) {
         int var10 = at.method_10264() + var9;
         if (var10 >= bottom && var10 < bottom + height) {
            for (int var11 = -2; var11 <= 2; var11++) {
               for (int var12 = -2; var12 <= 2; var12++) {
                  int var13 = at.method_10263() + var12;
                  int var14 = at.method_10260() + var11;
                  int var15 = var13 - pos.method_8326() + 2;
                  int var16 = var14 - pos.method_8328() + 2;
                  int var17 = var15 + var16 * span + (var10 - bottom) * span * span;
                  int var18 = memo[var17];
                  if (var18 == 0) {
                     var18 = isForeign(job, chunk, var8.method_10103(var13, var10, var14)) ? 2 : 1;
                     memo[var17] = (byte)var18;
                  }

                  if (var18 == 2) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public static boolean running(String girl) {
      return JOBS.containsKey(girl);
   }

   private static void tick(MinecraftServer server) {
      if (!JOBS.isEmpty()) {
         long var1 = System.nanoTime() + 25000000L;
         Iterator var3 = JOBS.values().iterator();

         while (var3.hasNext()) {
            Ig var4 = (Ig)var3.next();
            boolean var5 = true;

            while (var5 && System.nanoTime() < var1) {
               var5 = step(var4);
            }

            if (!var5) {
               finish(server, var4);
               var3.remove();
            } else {
               report(server, var4);
            }
         }
      }
   }

   private static boolean soil(class_2680 s) {
      return s.method_26164(class_3481.field_29822) || s.method_27852(class_2246.field_10362) || s.method_27852(class_2246.field_10194);
   }

   private static void copyBlockEntity(class_2839 draft, class_2818 chunk, class_2338 at) {
      class_2586 var3 = draft.method_8321(at);
      class_2586 var4 = chunk.method_8321(at);
      if (var3 != null && var4 != null && var3.method_11017() == var4.method_11017()) {
         var4.method_11014(var3.method_38244());
         var4.method_5431();
      }
   }

   private static void decorateDraft(Ig job, class_1923 pos) {
      ArrayList var2 = new ArrayList(9);

      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            var2.add((class_2791)job.drafts.get(class_1923.method_8331(pos.field_9181 + var4, pos.field_9180 + var3)));
         }
      }

      class_3233 var5 = new class_3233(job.world, var2, class_2806.field_12795, 1);
      Jw.decorate(var5, (class_2791)var2.get(4), job.terrain, job.world.method_14178().method_12129());
      job.decorated.add(pos.method_8324());
   }

   private static boolean ore(class_2680 s) {
      return Jt.of(s) != null;
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Ih::tick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> JOBS.clear());
   }

   private static boolean restorable(class_2680 state) {
      return state.method_26215() || state.method_45474() || state.method_27852(class_2246.field_10036) || state.method_27852(class_2246.field_22089);
   }

   private static boolean draft(Ig job, int x, int z, boolean create) {
      long var4 = class_1923.method_8331(x, z);
      if (!job.drafts.containsKey(var4) && create) {
         class_2839 var6 = new class_2839(
            new class_1923(x, z), class_2843.field_12950, job.world, job.world.method_30349().method_30530(class_7924.field_41236), null
         );
         var6.method_12308(class_2806.field_12795);
         Ju.fill(var6, job.terrain);
         job.drafts.put(var4, var6);
         return true;
      } else {
         return false;
      }
   }

   private static boolean isForeign(Ig job, class_2818 own, class_2338 at) {
      int var3 = at.method_10263() >> 4;
      int var4 = at.method_10260() >> 4;
      class_2839 var5 = job.drafts.get(class_1923.method_8331(var3, var4));
      if (var5 == null) {
         return false;
      } else {
         class_2818 var6 = own.method_12004().field_9181 == var3 && own.method_12004().field_9180 == var4
            ? own
            : (job.world.method_8393(var3, var4) ? job.world.method_8497(var3, var4) : null);
         return var6 != null && foreign(var6.method_8320(at), var5.method_8320(at));
      }
   }

   private Ih() {
   }

   public static void start(MinecraftServer server, String girl, class_3222 asker) {
      if (If.running(girl)) {
         if (asker != null) {
            asker.method_7353(class_2561.method_43471("bonfie.virtual.regen_busy"), false);
         }
      } else {
         class_3218 var3 = server.method_3847(In.keyFor(girl));
         Iq var4 = Ir.get(server).space(girl);
         if (var3 != null && var4 != null) {
            for (class_3222 var6 : new ArrayList(var3.method_18456())) {
               HV.leave(var6);
               var6.method_7353(class_2561.method_43471("bonfie.virtual.restore_evacuated"), false);
            }

            HV.expel(server, girl, null);
            byte var10 = 21;
            Ig var11 = new Ig(girl, var3, Kd.of(var4.seed), asker == null ? null : asker.method_5667(), var10);

            for (int var7 = -var10; var7 <= var10; var7++) {
               for (int var8 = -var10; var8 <= var10; var8++) {
                  class_1923 var9 = new class_1923(var8, var7);
                  if (If.exists(var3, var9)) {
                     var11.targets.add(var9);
                  }
               }
            }

            JOBS.put(girl, var11);
            if (asker != null) {
               asker.method_7353(class_2561.method_43471("bonfie.virtual.restore_started"), false);
            }
         }
      }
   }

   private static boolean foreign(class_2680 have, class_2680 want) {
      if (have == want || restorable(have) || have.method_26204() == want.method_26204()) {
         return false;
      } else if (soil(have) && soil(want)) {
         return false;
      } else if (!ore(have) || !ore(want) && !Ju.oreHost(want)) {
         return have.method_26164(class_3481.field_15503) && want.method_26164(class_3481.field_15503)
            ? false
            : !have.method_27852(class_2246.field_10295)
               && !have.method_27852(class_2246.field_10225)
               && !have.method_27852(class_2246.field_10491)
               && !have.method_27852(class_2246.field_27879);
      } else {
         return false;
      }
   }

   private static void forget(Ig job, class_1923 done) {
      job.drafts.keySet().removeIf(key -> class_1923.method_8332(key) < done.field_9180 - 2);
      job.decorated.removeIf(key -> class_1923.method_8332(key) < done.field_9180 - 1);

      while (!job.ticketed.isEmpty() && job.ticketed.get(0).field_9180 < done.field_9180 - 2) {
         class_1923 var2 = job.ticketed.remove(0);
         job.world.method_14178().method_17300(RESTORE, var2, 1, var2);
      }
   }

   private static void finish(MinecraftServer server, Ig job) {
      for (class_1923 var3 : job.ticketed) {
         job.world.method_14178().method_17300(RESTORE, var3, 1, var3);
      }

      job.drafts.clear();
      Id.build(job.world);
      class_3222 var4 = job.asker == null ? null : server.method_3760().method_14602(job.asker);
      if (var4 != null) {
         var4.method_7353(class_2561.method_43469("bonfie.virtual.restore_done", new Object[]{job.restored}), false);
         HZ.sendState(var4, job.girl, false);
      }
   }

   private static void merge(Ig job, class_1923 pos) {
      class_3218 var2 = job.world;
      var2.method_14178().method_17297(RESTORE, pos, 1, pos);
      job.ticketed.add(pos);
      class_2818 var3 = var2.method_8497(pos.field_9181, pos.field_9180);
      class_2839 var4 = job.drafts.get(pos.method_8324());
      int var5 = var2.method_31607();
      int var6 = var2.method_31600();
      int var7 = var6 - var5;
      byte var8 = 20;
      byte[] var9 = new byte[var8 * var8 * var7];
      class_2339 var10 = new class_2339();
      class_2339 var11 = new class_2339();
      int var12 = 0;

      for (int var13 = var5; var13 < var6; var13++) {
         for (int var14 = 0; var14 < 16; var14++) {
            for (int var15 = 0; var15 < 16; var15++) {
               var10.method_10103(pos.method_8326() + var15, var13, pos.method_8328() + var14);
               class_2680 var16 = var4.method_8320(var10);
               if (!var16.method_26215()) {
                  class_2680 var17 = var3.method_8320(var10);
                  if (var17 != var16 && var17.method_26204() != var16.method_26204() && restorable(var17)) {
                     if (var13 > var5) {
                        var11.method_10103(var10.method_10263(), var13 - 1, var10.method_10260());
                        if (var3.method_8320(var11).method_26204() != var4.method_8320(var11).method_26204()) {
                           continue;
                        }
                     }

                     if (!nearForeign(job, var3, pos, var9, var8, var5, var7, var10)) {
                        var3.method_12010(var10.method_10062(), var16, false);
                        copyBlockEntity(var4, var3, var10);
                        var12++;
                     }
                  }
               }
            }
         }
      }

      if (var12 != 0) {
         job.restored += var12;
         var3.method_12008(true);
      }
   }

   private static void report(MinecraftServer server, Ig job) {
      int var2 = (int)(100L * job.index / Math.max(1, job.targets.size()));
      if (var2 / 20 != job.lastPercent / 20 && job.asker != null) {
         job.lastPercent = var2;
         class_3222 var3 = server.method_3760().method_14602(job.asker);
         if (var3 != null) {
            var3.method_7353(class_2561.method_43469("bonfie.virtual.restore_progress", new Object[]{var2}), true);
         }
      }
   }
}
