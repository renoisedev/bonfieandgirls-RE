package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;

public final class cb {
   private static final double WITNESS_RANGE = 128.0;

   private static void celebrate(class_1309 victim, String kind) {
      if (victim.method_37908() instanceof class_3218 var2) {
         boolean var11 = "dragon".equals(kind);

         for (GirlEntity var6 : var2.method_8390(
            GirlEntity.class, victim.method_5829().method_1014(128.0), g -> g.method_5805() && g.method_6181() && g.method_35057() instanceof class_1657
         )) {
            if (var6.method_35057() instanceof class_1657 var7) {
               var6.remember(var11 ? MemoryKind.DRAGON : MemoryKind.BOSS);
               String var12 = kind + ci.girlId(var6);
               String[] var9 = new String[]{
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var12),
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var12),
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var12)
               };
               String var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","victory/">(kind);
               var6.sayTo(var7, co.pick(var6, var10, var9), SpeechPriority.URGENT, var10);
               var6.requestActionForced(var11 ? "laugh" : "nod_smile");
               var6.playGiggleSound();
               Ed.onPositiveInteraction(var6, var11 ? 20.0F : 10.0F);
               var6.setMoodReason(MoodReason.TOGETHER);
               if (var11) {
                  var6.triggerGiftWowFace(100);
                  var2.method_14199(EW.CONTACT_HEART, var6.method_23317(), var6.method_23323(1.0), var6.method_23321(), 16, 0.5, 0.5, 0.5, 0.02);
                  var2.method_14199(class_2398.field_11207, var6.method_23317(), var6.method_23323(1.2), var6.method_23321(), 30, 0.6, 0.8, 0.6, 0.05);
               }
            }
         }
      }
   }

   private cb() {
   }

   private static String kindOf(class_1309 victim) {
      class_1299 var1 = victim.method_5864();
      if (var1 == class_1299.field_6116) {
         return "dragon";
      } else if (var1 == class_1299.field_6119) {
         return "wither";
      } else {
         return var1 == class_1299.field_38095 ? "warden" : null;
      }
   }

   public static void register() {
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         String var2 = kindOf(entity);
         if (var2 != null) {
            celebrate(entity, var2);
         }
      });
   }
}
