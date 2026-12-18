package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1308;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_7923;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;

public final class Do {
   private static final MemoryKind[] TOGETHER_KINDS = new MemoryKind[]{
      MemoryKind.TOGETHER_WEEK, MemoryKind.TOGETHER_FORTNIGHT, MemoryKind.TOGETHER_MONTH, MemoryKind.TOGETHER_HUNDRED
   };
   private static final int DEEP_Y = 40;
   private static final int RARE_CD = 600;
   private static final int STORM_CD = 24000;
   private static final double HORDE_RADIUS = 14.0;
   private static final int DEEP_TICKS = 12000;
   private static final int TICK_INTERVAL = 20;
   private static final Map<UUID, Dn> STATE = new HashMap<>();
   private static final int DEEP_SURFACE_Y = 60;
   private static final float HORDE_HEALTH = 0.6F;
   private static final int HORDE_COUNT = 3;
   private static final long[] TOGETHER_DAYS = new long[]{7L, 14L, 30L, 100L};
   private static final int HORDE_CD = 12000;
   private static final String[] TOGETHER_IDS = new String[]{"together_week", "together_fortnight", "together_month", "together_hundred"};

   private static void checkTogether(GirlEntity girl, class_1657 owner, Dn s) {
      if (!s.allTogether) {
         long var3 = girl.getMemory().firstDayOf(MemoryKind.FIRST_MEETING);
         if (var3 >= 0L) {
            long var5 = girl.getMemory().today() - var3;
            int var7 = -1;
            int var8 = 0;

            for (int var9 = 0; var9 < TOGETHER_DAYS.length && var5 >= TOGETHER_DAYS[var9]; var9++) {
               var8++;
               if (!girl.getMemory().remembers(TOGETHER_KINDS[var9])) {
                  girl.remember(TOGETHER_KINDS[var9]);
                  var7 = var9;
               }
            }

            if (var8 == TOGETHER_DAYS.length) {
               s.allTogether = true;
            }

            if (var7 >= 0) {
               String var12 = TOGETHER_IDS[var7] + ci.girlId(girl);
               String[] var10 = new String[]{
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var12),
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var12)
               };
               String var11 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","notice/">(TOGETHER_IDS[var7]);
               girl.sayTo(owner, co.pick(girl, var11, var10), SpeechPriority.REACTION, var11);
               girl.requestAction("nod_smile");
            }
         }
      }
   }

   private static void checkNightHorde(GirlEntity girl, class_3218 world, class_1657 owner, Dn s, long now) {
      if (now >= s.nextHorde) {
         if (world.method_23886()) {
            if (!(owner.method_6032() > owner.method_6063() * 0.6F)) {
               int var6 = world.method_8390(class_1308.class, owner.method_5829().method_1014(14.0), e -> e.method_5805() && e instanceof class_1569).size();
               if (var6 >= 3) {
                  s.nextHorde = now + 12000L;
                  girl.remember(MemoryKind.NIGHT_HORDE);
               }
            }
         }
      }
   }

   private static void checkStorm(GirlEntity girl, class_3218 world, class_1657 owner, Dn s, long now) {
      if (now >= s.nextStorm) {
         if (world.method_8546()) {
            s.nextStorm = now + 24000L;
            girl.remember(MemoryKind.STORM);
         }
      }
   }

   private static boolean isNetherite(class_1799 stack) {
      return stack.method_31574(class_1802.field_22019)
         ? true
         : class_7923.field_41178.method_10221(stack.method_7909()).method_12832().startsWith("netherite_");
   }

   public static void check(GirlEntity girl, class_3218 world, class_1657 owner, long now) {
      Dn var5 = state(girl.method_5667());
      checkTogether(girl, owner, var5);
      checkNightHorde(girl, world, owner, var5, now);
      checkDeepMining(girl, world, owner, var5);
      checkRareFinds(girl, owner, var5, now);
      checkStorm(girl, world, owner, var5, now);
   }

   private static void checkDeepMining(GirlEntity girl, class_3218 world, class_1657 owner, Dn s) {
      class_2338 var4 = owner.method_24515();
      boolean var5 = var4.method_10264() < 40 && world.method_8314(class_1944.field_9284, var4) == 0;
      if (var5) {
         s.deepTicks += 20;
      } else {
         boolean var6 = var4.method_10264() > 60 || world.method_8314(class_1944.field_9284, var4) > 0;
         if (var6 && s.deepTicks >= 12000) {
            girl.remember(MemoryKind.DEEP_MINING);
         }

         if (var6) {
            s.deepTicks = 0;
         }
      }
   }

   private Do() {
   }

   private static Dn state(UUID id) {
      return STATE.computeIfAbsent(id, k -> new Dn());
   }

   private static void checkRareFinds(GirlEntity girl, class_1657 owner, Dn s, long now) {
      if (now >= s.nextRare) {
         Dm var5 = girl.getMemory();
         boolean var6 = !var5.remembers(MemoryKind.NETHERITE);
         boolean var7 = !var5.remembers(MemoryKind.ELYTRA);
         boolean var8 = !var5.remembers(MemoryKind.TOTEM);
         if (var6 || var7 || var8) {
            s.nextRare = now + 600L;

            for (int var9 = 0; var9 < owner.method_31548().method_5439(); var9++) {
               class_1799 var10 = owner.method_31548().method_5438(var9);
               if (!var10.method_7960()) {
                  if (var6 && isNetherite(var10)) {
                     girl.remember(MemoryKind.NETHERITE);
                     var6 = false;
                  } else if (var7 && var10.method_31574(class_1802.field_8833)) {
                     girl.remember(MemoryKind.ELYTRA);
                     var7 = false;
                  } else if (var8 && var10.method_31574(class_1802.field_8288)) {
                     girl.remember(MemoryKind.TOTEM);
                     var8 = false;
                  }
               }
            }
         }
      }
   }
}
