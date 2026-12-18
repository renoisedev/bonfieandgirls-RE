package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_5819;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class zJ {
   private static final int OFFENSE_COOLDOWN = 600;
   public static final String DOLL_CONTROLLER = "tangle_doll";
   private static final Map<UUID, Long> NEXT_DOLL = new HashMap<>();
   public static final String OFFENSE = "middle_finger";
   private static final Map<UUID, Long> NEXT_ARM = new HashMap<>();
   public static final String ARM_CONTROLLER = "tangle_arm";
   private static final Map<UUID, Long> NEXT_OFFENSE = new HashMap<>();

   private zJ() {
   }

   static void tick(xY girl, long now) {
      if (calm(girl)) {
         UUID var3 = girl.method_5667();
         class_5819 var4 = girl.method_6051();
         long var5 = NEXT_ARM.computeIfAbsent(var3, k -> now + 200L + var4.method_43048(400));
         if (now >= var5) {
            String var7 = zI.ARM_IDLE[var4.method_43048(zI.ARM_IDLE.length)];
            girl.triggerAnim("tangle_arm", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","arm_">(var7));
            NEXT_ARM.put(var3, now + 400L + var4.method_43048(400));
         }

         long var10 = NEXT_DOLL.computeIfAbsent(var3, k -> now + 100L + var4.method_43048(400));
         if (now >= var10) {
            String var9 = zI.DOLL[var4.method_43048(zI.DOLL.length)];
            girl.triggerAnim("tangle_doll", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","doll_">(var9));
            NEXT_DOLL.put(var3, now + 300L + var4.method_43048(400));
         }
      }
   }

   public static boolean play(xY girl, String trigger) {
      if (girl.getVariant() != CompanionVariant.TANGLE) {
         return false;
      } else if (trigger.startsWith("arm_") && contains(zI.ARM, trigger.substring(4))) {
         girl.triggerAnim("tangle_arm", trigger);
         return true;
      } else if (trigger.startsWith("doll_") && contains(zI.DOLL, trigger.substring(5))) {
         girl.triggerAnim("tangle_doll", trigger);
         return true;
      } else {
         return false;
      }
   }

   private static boolean contains(String[] all, String name) {
      for (String var5 : all) {
         if (var5.equals(name)) {
            return true;
         }
      }

      return false;
   }

   public static void onOffended(xY girl, class_1657 by) {
      if (girl.getVariant() == CompanionVariant.TANGLE && !girl.method_37908().field_9236 && by != null && !girl.isPoweredOff() && !girl.method_6113()) {
         long var2 = girl.method_37908().method_8510();
         if (var2 >= NEXT_OFFENSE.getOrDefault(girl.method_5667(), 0L)) {
            NEXT_OFFENSE.put(girl.method_5667(), var2 + 600L);
            NEXT_ARM.put(girl.method_5667(), var2 + 400L);
            girl.triggerAnim("tangle_arm", "arm_middle_finger");
         }
      }
   }

   private static boolean calm(xY girl) {
      return girl.method_5805()
         && !girl.isPoweredOff()
         && !girl.method_6113()
         && !girl.isWorkBusy()
         && !girl.method_6510()
         && girl.method_31483() == null
         && !girl.method_5765()
         && girl.method_5968() == null;
   }
}
