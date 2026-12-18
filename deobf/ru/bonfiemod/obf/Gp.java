package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1657;
import net.minecraft.class_1671;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;

public final class Gp {
   private static final int HOLD_AT = 410;
   public static final int LENGTH = 451;
   private static final int NOTICE_AT = 200;
   private static final int SPEAK_AT = 450;
   private static final int SPARKS_AT = 6;
   private static final int DIALOGUE_HOLD_TICKS = 2400;
   private static final int LOOK_AROUND_AT = 130;
   private static final double FRAME_DISTANCE = 2.4;
   private static final Map<UUID, GirlEntity> DIALOGUE_HOLD = new HashMap<>();

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> DIALOGUE_HOLD.clear());
   }

   public static void finish(GirlEntity girl, class_3222 player) {
      DIALOGUE_HOLD.remove(player.method_5667());
      girl.clearContactSequence();
      Gt.send(girl.method_5628(), player, 0, false, null);
      player.method_7353(class_2561.method_43469("bonfie.console.prompt", new Object[]{girl.method_5476()}), false);
   }

   public static void skip(GirlEntity girl, class_3222 player) {
      if (girl.isAwakening()) {
         girl.endAwakening();
         finish(girl, player);
      }
   }

   private Gp() {
   }

   public static void onDialogueClosed(class_3222 player) {
      GirlEntity var1 = DIALOGUE_HOLD.remove(player.method_5667());
      if (var1 != null) {
         if (!var1.method_31481()) {
            var1.clearContactSequence();
         }

         Gt.send(var1.method_5628(), player, 0, false, null);
      }
   }

   public static void tick(GirlEntity girl, int elapsed) {
      class_1657 var2 = girl.method_35057() instanceof class_1657 var3 ? var3 : null;
      class_3222 var7 = var2 instanceof class_3222 var8 && var8.method_37908() == girl.method_37908() ? var8 : null;
      girl.method_5942().method_6340();
      if (var2 != null) {
         girl.method_5988().method_6226(var2, 30.0F, 30.0F);
      }

      if (elapsed == 0) {
         if (var7 == null) {
            return;
         }

         float var9 = (float)(Math.toDegrees(Math.atan2(var7.method_23321() - girl.method_23321(), var7.method_23317() - girl.method_23317())) - 90.0);
         girl.method_36456(var9);
         girl.method_5636(var9);
         girl.method_5847(var9);
         girl.method_36457(0.0F);
         girl.setAwaitingBoot(true);
         Gt.begin(girl, var7, 2.4, 2.42, 450);
         Ev.sendAwakeningCinema(var7, girl);
         girl.beginContactGesture(var7, "awakening", 2850, null, -1);
         DIALOGUE_HOLD.put(var7.method_5667(), girl);
      } else if (elapsed == 6) {
         if (girl.method_37908() instanceof class_3218 var10) {
            var10.method_14199(class_2398.field_11207, girl.method_23317(), girl.method_23323(0.8), girl.method_23321(), 12, 0.3, 0.5, 0.3, 0.01);
         }
      } else if (elapsed == 130) {
         if (!girl.isAwaitingBoot()) {
            girl.requestActionForced("look_around");
         }
      } else if (elapsed == 200 && !girl.isAwaitingBoot()) {
         girl.requestActionForced("nod_smile");
         girl.playTalkSound();
         girl.triggerDynamicSmile();
         if (var2 != null) {
            String var12 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.awakening.",".">(ci.girlId(girl));
            String[] var14 = new String[]{
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var12),
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var12),
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var12)
            };
            String var6 = co.pick(girl, "awakening", var14);
            girl.sayTo(var2, var6, SpeechPriority.URGENT, "awakening");
         }
      } else if (elapsed == 330) {
         if (girl.method_37908() instanceof class_3218 var11) {
            var11.method_8649(new class_1671(var11, girl.method_23317(), girl.method_23323(1.1), girl.method_23321(), Go.girlRocket(girl)));
         }
      } else if (elapsed == 410) {
         if (var7 == null) {
            return;
         }

         Gt.extend(girl, var7, 2400);
      } else if (elapsed == 450 && var7 != null) {
         finish(girl, var7);
      }
   }
}
