package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import ru.bonfiemod.obf.Bn;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.rC;
import ru.bonfiemod.obf.rV;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zr;

public final class zz {
   public static final int TALK_WINDOW = 160;
   public static final double SEE_RADIUS = 12.0;
   public static final int CALM_TICKS = 160;
   public static final double PANIC_RADIUS = 24.0;
   static final Deque<Long> TALKS = new ArrayDeque<>();
   static final Map<UUID, Long> PANIC = new HashMap<>();
   public static final int PANIC_TICKS = 200;
   public static final int MAX_FLEE_TICKS = 240;
   public static final int TALK_GIRL_COOLDOWN = 900;
   public static final int LINES = 4;
   static final Map<UUID, Long> TALKED = new HashMap<>();
   public static final double CALM_RADIUS = 18.0;
   public static final int TALK_MAX = 3;

   static void speak(GirlEntity girlEntity, boolean bl) {
        class_1937 class_19372 = girlEntity.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 class_32182 = (class_3218)class_19372;
        class_1309 class_13092 = girlEntity.method_35057();
        if (!(class_13092 instanceof class_1657) || ((class_1657)class_13092).method_37908() != class_32182 || ((class_1657)class_13092).method_5858((class_1297)girlEntity) > 1024.0) {
            return;
        }
        long l = zr.now(class_32182);
        if (!bl && l < TALKED.getOrDefault(girlEntity.method_5667(), 0L)) {
            return;
        }
        if (!zz.talkAllowed(TALKS, l, 160, 3)) {
            return;
        }
        String callSite = (((String)(bl ? "bonfie.vilma_struck." : "bonfie.vilma_fear.")) + (ci.girlId(girlEntity)) + "." + (1 + girlEntity.method_6051().method_43048(4)));
        if (girlEntity.sayTo((class_1657)class_13092, (String)((Object)callSite), bl ? SpeechPriority.URGENT : SpeechPriority.REACTION, "vilma_fear")) {
            TALKS.addLast(l);
            TALKED.put(girlEntity.method_5667(), l + 900L);
        }
    }

   public static xY nearestSpringy(GirlEntity girl, double radius, boolean requireSight) {
      xY var4 = null;
      double var5 = radius * radius;

      for (xY var8 : girl.method_37908().method_8390(xY.class, girl.method_5829().method_1014(radius), zz::isScary)) {
         if (var8 != girl && (!requireSight || girl.method_6057(var8))) {
            double var9 = var8.method_5858(girl);
            if (var9 < var5) {
               var5 = var9;
               var4 = var8;
            }
         }
      }

      return var4;
   }

   public static void struck(GirlEntity victim, boolean speak) {
      if (victim.method_37908() instanceof class_3218 var2) {
         PANIC.put(victim.method_5667(), zr.now(var2) + 200L);
         victim.method_5980(null);
         victim.method_19540(false);
         victim.method_24346(false);
         victim.method_6179(false);
         victim.triggerFearFace(260);
         victim.triggerCryFace(200);
         if (speak) {
            speak(victim, true);
         }
      }
   }

   public static boolean isSpringy(class_1297 e) {
      return e instanceof xY var1 && var1.getVariant() == CompanionVariant.VILMA;
   }

   public static boolean panicking(GirlEntity girl) {
      return girl.method_37908() instanceof class_3218 var1 ? zr.now(var1) < PANIC.getOrDefault(girl.method_5667(), 0L) : false;
   }

   public static boolean talkAllowed(Deque<Long> talks, long now, int window, int max) {
      if (!talks.isEmpty() && now < (Long)talks.peekLast()) {
         talks.clear();
      }

      while (!talks.isEmpty() && now - talks.peekFirst() >= window) {
         talks.pollFirst();
      }

      return talks.size() < max;
   }

   public static boolean isScary(xY s) {
      return s.getVariant() == CompanionVariant.VILMA && s.method_5805() && !s.method_31481() && !s.isPoweredOff() && !s.isDlcDormant() && !s.isAwaitingBoot();
   }

   static void clearTransientState() {
      PANIC.clear();
      TALKED.clear();
      TALKS.clear();
   }

   public static void spooked(GirlEntity girl) {
      girl.triggerFearFace(240);
      speak(girl, false);
   }

   public static boolean canFlee(GirlEntity girl) {
      return !isSpringy(girl) && girl.method_5805() && !girl.method_37908().field_9236
         ? !girl.isPoweredOff()
            && !girl.isDlcDormant()
            && !girl.isAwaitingBoot()
            && !girl.method_6113()
            && !girl.isLyingInBed()
            && !girl.isInPairScene()
            && !girl.isInNovelScene()
            && !girl.isHeldStill()
            && !girl.isDirectTouched()
            && !girl.method_5765()
            && !girl.method_5782()
            && !girl.isComplexAnimationPlaying()
            && !rV.playing(girl)
            && !rC.playing(girl)
            && !Bn.playing(girl)
         : false;
   }

   zz() {
   }
}
