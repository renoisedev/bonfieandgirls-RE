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
import ru.bonfiemod.obf.Dm;
import ru.bonfiemod.obf.Dn;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class Do {
   static final MemoryKind[] TOGETHER_KINDS = new MemoryKind[]{
      MemoryKind.TOGETHER_WEEK, MemoryKind.TOGETHER_FORTNIGHT, MemoryKind.TOGETHER_MONTH, MemoryKind.TOGETHER_HUNDRED
   };
   static final int DEEP_Y = 40;
   static final int RARE_CD = 600;
   static final int STORM_CD = 24000;
   static final double HORDE_RADIUS = 14.0;
   static final int DEEP_TICKS = 12000;
   static final int TICK_INTERVAL = 20;
   static final Map<UUID, Dn> STATE = new HashMap<>();
   static final int DEEP_SURFACE_Y = 60;
   static final float HORDE_HEALTH = 0.6F;
   static final int HORDE_COUNT = 3;
   static final long[] TOGETHER_DAYS = new long[]{7L, 14L, 30L, 100L};
   static final int HORDE_CD = 12000;
   static final String[] TOGETHER_IDS = new String[]{"together_week", "together_fortnight", "together_month", "together_hundred"};

   static void checkTogether(GirlEntity girlEntity, class_1657 class_16572, Dn dn) {
        if (dn.allTogether) {
            return;
        }
        long l = girlEntity.getMemory().firstDayOf(MemoryKind.FIRST_MEETING);
        if (l < 0L) {
            return;
        }
        long l2 = girlEntity.getMemory().today() - l;
        int n = -1;
        int n2 = 0;
        for (int i = 0; i < TOGETHER_DAYS.length && l2 >= TOGETHER_DAYS[i]; ++i) {
            ++n2;
            if (girlEntity.getMemory().remembers(TOGETHER_KINDS[i])) continue;
            girlEntity.remember(TOGETHER_KINDS[i]);
            n = i;
        }
        if (n2 == TOGETHER_DAYS.length) {
            dn.allTogether = true;
        }
        if (n < 0) {
            return;
        }
        String callSite = ("bonfie.notice." + ((String)TOGETHER_IDS[n]) + "." + (ci.girlId(girlEntity)) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2")};
        String callSite2 = ("notice/" + ((String)TOGETHER_IDS[n]));
        girlEntity.sayTo(class_16572, co.pick(girlEntity, (String)((Object)callSite2), stringArray), SpeechPriority.REACTION, (String)((Object)callSite2));
        girlEntity.requestAction("nod_smile");
    }

   static void checkNightHorde(GirlEntity girl, class_3218 world, class_1657 owner, Dn s, long now) {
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

   static void checkStorm(GirlEntity girl, class_3218 world, class_1657 owner, Dn s, long now) {
      if (now >= s.nextStorm) {
         if (world.method_8546()) {
            s.nextStorm = now + 24000L;
            girl.remember(MemoryKind.STORM);
         }
      }
   }

   static boolean isNetherite(class_1799 stack) {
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

   static void checkDeepMining(GirlEntity girl, class_3218 world, class_1657 owner, Dn s) {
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

   Do() {
   }

   static Dn state(UUID id) {
      return STATE.computeIfAbsent(id, k -> new Dn());
   }

   static void checkRareFinds(GirlEntity girl, class_1657 owner, Dn s, long now) {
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
