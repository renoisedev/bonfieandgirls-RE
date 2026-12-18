package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1109;
import net.minecraft.class_1297;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2477;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5498;
import net.minecraft.class_5819;
import net.minecraft.class_744;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_1113;
import net.minecraft.class_239;
import net.minecraft.class_2394;
import net.minecraft.class_437;
import ru.bonfiemod.obf.EZ;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GA;
import ru.bonfiemod.obf.GB;
import ru.bonfiemod.obf.GC;
import ru.bonfiemod.obf.GD;
import ru.bonfiemod.obf.GE;
import ru.bonfiemod.obf.GF;
import ru.bonfiemod.obf.GG;
import ru.bonfiemod.obf.GH;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gz;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.dQ;
import ru.bonfiemod.obf.dR;
import ru.bonfiemod.obf.dT;
import ru.bonfiemod.obf.kU;
import ru.bonfiemod.obf.oH;
import ru.bonfiemod.obf.oJ;
import ru.bonfiemod.obf.oK;
import ru.bonfiemod.obf.oL;
import ru.bonfiemod.obf.oT;
import ru.bonfiemod.obf.pq;
import ru.bonfiemod.obf.rk;
import ru.bonfiemod.obf.rx;

@Environment(EnvType.CLIENT)
public final class oM {
   static int flashDur;
   static int slowLast = -1000;
   static float slowStep;
   static boolean ending;
   static int clock;
   static int slowDur;
   static int shakeDur;
   static GE reel;
   static float sepiaPower;
   static float glitchPower;
   static int sparkleUntil;
   static int petalsUntil;
   static float sparksCarry;
   static int sepiaOffAt = -1;
   static float sparksPower;
   static int sepiaUntil = -1;
   static int girlId = -1;
   static int tintAt;
   static class_243 lastPos;
   static final int LEAD_TICKS = 38;
   static float shotB;
   static boolean savedHudHidden;
   static int sparksUntil;
   static float blendFromYaw;
   static boolean silent;
   static final oL POWER = new oL();
   static int typedDoneAt = -1;
   static float lastYaw;
   static boolean cutPending;
   static boolean dismantle;
   static int heartbeatAt;
   static final String[] HEART = new String[]{".XX.XX.", "XXXXXXX", "XXXXXXX", ".XXXXX.", "..XXX..", "...X..."};
   static float tintPower;
   static float typed;
   static float petalsPower;
   static int heartbeatUntil;
   static int shotAt;
   static dR camera;
   static int act = -1;
   static String line = "";
   static int blendDur;
   static final oL DESAT = new oL();
   static int slowNext = -1;
   static int captionAt = -1;
   static int actTick;
   static final int READ_BASE = 34;
   static class_5498 savedPerspective;
   static int captionUntil;
   static int slowAt;
   static float flashPower;
   static class_744 savedInput;
   static float lastPitch;
   static final List<oJ> HEARTS = new ArrayList<>();
   static final float TYPE_SPEED = 1.6F;
   static int sepiaAt;
   static float shakeAmp;
   static float blendFromPitch;
   static float barsSpeed = 0.01F;
   static final oL FADE = new oL();
   static class_243 blendFromPos;
   static boolean ownLead;
   static int glitchLeft;
   static int flashLeft;
   static float heartbeatPower;
   static int tintUntil;
   static float barsTarget;
   static int shakeLeft;
   static float sparklePower;
   static float slowPower;
   static boolean dismantleConfirmed;
   static int shutdownAt = -1;
   static float heartsRate;
   static final List<oJ> SPARKS = new ArrayList<>();
   static float shotSide = 1.0F;
   static final float READ_PER_CHAR = 0.55F;
   static float heartsCarry;
   static boolean finalChoice;
   static int heartsUntil;
   static float barsNow;
   static final int MIN_ACT_TICKS = 16;
   static class_243 axis = new class_243(0.0, 0.0, 1.0);
   static GG shot = GG.WIDE;

   static void fx(class_310 client, GirlEntity girl, GB beat) {
      GC var3;
      try {
         var3 = GC.valueOf(beat.name());
      } catch (IllegalArgumentException var7) {
         return;
      }

      int var4 = Math.max(1, beat.dur());
      float var5 = beat.a();
      boolean var6 = cI.isSceneEffects();
      switch (var3) {
         case BARS:
            barsTarget = var5;
            barsSpeed = Math.abs(barsTarget - barsNow) / var4;
            break;
         case TITLE:
            dQ.show(class_2561.method_43471(reel.titleKey()), girl.method_5476(), reel.accent());
            break;
         case CAPTION:
            captionAt = clock;
            captionUntil = clock + var4;
            sound(client, (class_3414)class_3417.field_18311.comp_349(), 1.8F, 0.25F);
            break;
         case HEARTBEAT:
            heartbeatAt = clock;
            heartbeatUntil = clock + var4;
            heartbeatPower = var5;
            break;
         case SHAKE:
            shakeAmp = var5 * 4.0F;
            shakeDur = var4;
            shakeLeft = var4;
            break;
         case FLASH:
            if (!var6) {
               return;
            }

            flashPower = var5;
            flashDur = var4;
            flashLeft = var4;
            sound(client, class_3417.field_43154, 1.4F, 0.5F);
            break;
         case TINT:
            tintAt = clock;
            tintUntil = clock + var4;
            tintPower = var5;
            break;
         case GLITCH:
            if (!var6) {
               return;
            }

            glitchLeft = var4;
            glitchPower = var5;
            sound(client, class_3417.field_19344, 1.9F, 0.35F);
            break;
         case SPARKLE:
            sparkleUntil = clock + var4;
            sparklePower = var5;
            sound(client, class_3417.field_26980, 1.2F, 0.6F);
            break;
         case HEARTS:
            heartsUntil = clock + var4;
            heartsRate = var5 * 0.55F;
            break;
         case HEART_BURST:
            if (!var6) {
               return;
            }

            burst(client.field_1687.field_9229, var5);
            sound(client, class_3417.field_14627, 0.7F, 0.45F);
            sound(client, class_3417.field_26980, 0.8F, 0.7F);
            break;
         case PETALS:
            petalsUntil = clock + var4;
            petalsPower = var5;
            break;
         case DESATURATE:
            DESAT.set(clock, class_3532.method_15363(var5, 0.0F, 1.0F), var4);
            break;
         case POWER_FADE:
            POWER.set(clock, class_3532.method_15363(var5, 0.0F, 1.0F), var4);
            break;
         case FADE_OUT:
            FADE.set(clock, class_3532.method_15363(var5, 0.0F, 1.0F), var4);
            break;
         case SPARKS:
            sparksUntil = clock + var4;
            sparksPower = var5;
            sound(client, class_3417.field_19199, 1.6F, 0.35F);
            break;
         case SLOW_HEARTBEAT:
            if (var5 <= 0.0F) {
               slowNext = -1;
               return;
            }

            slowPower = var5;
            slowStep = Math.max(8.0F, beat.b());
            slowAt = clock;
            slowDur = var4;
            if (slowNext < 0) {
               slowNext = clock;
            }
            break;
         case SEPIA:
            if (var5 <= 0.0F) {
               if (sepiaUntil > clock) {
                  sepiaOffAt = clock;
               }

               return;
            }

            sepiaAt = clock;
            sepiaUntil = clock + var4;
            sepiaOffAt = -1;
            sepiaPower = var5;
            sound(client, class_3417.field_26980, 0.7F, 0.35F);
            break;
         case SHUTDOWN:
            shutdownAt = clock;
            sound(client, class_3417.field_19344, 0.5F, 0.9F);
            sound(client, class_3417.field_14979, 0.6F, 0.7F);
      }
   }

   static void burst(class_5819 random, float power) {
      int var2 = Math.round(14.0F * power);

      for (int var3 = 0; var3 < var2; var3++) {
         oJ var4 = new oJ();
         double var5 = random.method_43058() * Math.PI * 2.0;
         float var7 = 0.006F + random.method_43057() * 0.012F;
         var4.x = 0.5F;
         var4.y = 0.42F;
         var4.vx = (float)Math.cos(var5) * var7 * 0.6F;
         var4.vy = (float)Math.sin(var5) * var7 - 0.004F;
         var4.size = 1.4F + random.method_43057() * 1.8F;
         var4.max = var4.life = 40 + random.method_43048(30);
         var4.spin = random.method_43057() * 6.28F;
         var4.color = heartColor(random);
         HEARTS.add(var4);
      }
   }

   static class_243 faceOf(GirlEntity girl) {
      double var1 = girl.method_23318() + (girl.method_6172() ? 1.78 : 2.42) * girl.modelScale();
      return new class_243(girl.method_23317(), var1, girl.method_23321());
   }

   public static void begin(int girlEntity, byte girl, int scene) {
      GF var3 = GH.find(girl, scene);
      GE var4 = var3 == null ? null : var3.reel();
      if (var4 != null) {
         class_2477 var5 = class_2477.method_10517();
         if (!var5.method_4678(var4.titleKey()) || !var5.method_4678(var4.captionKey()) || !var4.lines().stream().allMatch(var5::method_4678)) {
            Ev.sendPreludeStep(-1);
            return;
         }
      }

      start(girlEntity, var4, false);
   }

   static void vignette(class_332 ctx, int width, int height, int rgb, float strength) {
      if (!(strength <= 0.01F)) {
         byte var5 = 10;
         int var6 = Math.max(2, Math.min(width, height) / 28);

         for (int var7 = 0; var7 < var5; var7++) {
            float var8 = strength * (1.0F - (float)var7 / var5);
            int var9 = alpha(var8 * var8 * 0.6F) | rgb;
            int var10 = var7 * var6;
            ctx.method_25294(var10, var10, width - var10, var10 + var6, var9);
            ctx.method_25294(var10, height - var10 - var6, width - var10, height - var10, var9);
            ctx.method_25294(var10, var10 + var6, var10 + var6, height - var10 - var6, var9);
            ctx.method_25294(width - var10 - var6, var10 + var6, width - var10, height - var10 - var6, var9);
         }
      }
   }

   static void petals(class_310 client, GirlEntity girl, class_5819 random) {
      if (random.method_43057() < 0.35F * petalsPower) {
         double var4 = random.method_43058() * Math.PI * 2.0;
         double var6 = 1.2 + random.method_43058() * 2.6;
         class_243 var8 = new class_243(
            girl.method_23317() + Math.cos(var4) * var6, girl.method_23318() + 1.2 + random.method_43058() * 2.4, girl.method_23321() + Math.sin(var4) * var6
         );
         if (lastPos == null || var8.method_1025(lastPos) > 2.5600000000000005) {
            client.field_1687
               .method_8406(
                  class_2398.field_43379,
                  var8.field_1352,
                  var8.field_1351,
                  var8.field_1350,
                  (random.method_43058() - 0.5) * 0.01,
                  -0.006,
                  (random.method_43058() - 0.5) * 0.01
               );
         }
      }

      if (random.method_43057() < 0.5F * petalsPower) {
         int var9 = reel.accent();
         double var5 = random.method_43058() * Math.PI * 2.0;
         double var7 = 1.0 + random.method_43058() * 2.8;
         client.field_1687
            .method_8406(
               new EZ((var9 >> 16 & 0xFF) / 255.0F, (var9 >> 8 & 0xFF) / 255.0F, (var9 & 0xFF) / 255.0F, 1),
               girl.method_23317() + Math.cos(var5) * var7,
               girl.method_23318() + 0.4 + random.method_43058() * 2.8,
               girl.method_23321() + Math.sin(var5) * var7,
               (random.method_43058() - 0.5) * 0.006,
               0.006 + random.method_43058() * 0.008,
               (random.method_43058() - 0.5) * 0.006
            );
      }
   }

   static float smooth(float v) {
      float var1 = class_3532.method_15363(v, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   static float desaturation(float t) {
      return reel == null ? 0.0F : DESAT.value(t) * (1.0F - 0.7F * sepia(t));
   }

   static float pitchTo(class_243 from, class_243 to) {
      double var2 = to.field_1352 - from.field_1352;
      double var4 = to.field_1351 - from.field_1351;
      double var6 = to.field_1350 - from.field_1350;
      return (float)(-Math.toDegrees(Math.atan2(var4, Math.sqrt(var2 * var2 + var6 * var6))));
   }

   static oK pose(GirlEntity girl, class_310 client, int since) {
      class_243 var3 = faceOf(girl);
      class_243 var4 = client.field_1724.method_33571();
      class_243 var5 = new class_243(var4.field_1352 - var3.field_1352, 0.0, var4.field_1350 - var3.field_1350);
      class_243 var6 = var5.method_1027() < 1.0E-4 ? axis : var5.method_1029();
      class_243 var7 = new class_243(-var6.field_1350, 0.0, var6.field_1352).method_1021(shotSide);
      class_243 var8 = new class_243(0.0, 1.0, 0.0);
      class_243 var9 = var3.method_1019(var4).method_1021(0.5);
      double var10 = girl.method_23318();
      float var12 = since / 200.0F;
      class_243 var13;
      class_243 var14;
      switch (shot) {
         case WIDE:
            var13 = var9.method_1019(rotY(var7.method_1021(3.4).method_1019(var8.method_1021(0.3)), shotB * var12));
            var14 = var9.method_1023(0.0, 0.25, 0.0);
            break;
         case SIDE:
            var13 = var9.method_1019(var7.method_1021(2.0)).method_1031(0.0, 0.05, 0.0);
            var14 = var9;
            break;
         case OVER_PLAYER:
            var13 = var4.method_1019(var6.method_1021(0.95)).method_1019(var7.method_1021(0.78)).method_1031(0.0, 0.3, 0.0);
            var14 = var3;
            break;
         case OVER_GIRL:
            var13 = var3.method_1020(var6.method_1021(1.0)).method_1019(var7.method_1021(0.85)).method_1031(0.0, 0.18, 0.0);
            var14 = var4.method_1031(0.0, 0.05, 0.0);
            break;
         case GIRL_CLOSE:
            double var18 = Math.max(0.85, 1.4 * (1.0 - shotB * var12));
            var13 = var3.method_1019(var6.method_1021(var18)).method_1019(var7.method_1021(0.26 * var18 / 1.4)).method_1031(0.0, 0.02, 0.0);
            var14 = var3;
            break;
         case GIRL_EYES:
            var13 = var3.method_1019(var6.method_1021(0.9)).method_1019(var7.method_1021(0.1)).method_1031(0.0, 0.03, 0.0);
            var14 = var3.method_1031(0.0, 0.03, 0.0);
            break;
         case PLAYER_CLOSE:
            var13 = var4.method_1020(var6.method_1021(0.95)).method_1019(var7.method_1021(0.3)).method_1031(0.0, 0.1, 0.0);
            var14 = var4;
            break;
         case LOW_GIRL:
            var13 = new class_243(var3.field_1352, var10 + 0.55, var3.field_1350).method_1019(var6.method_1021(1.55)).method_1019(var7.method_1021(0.55));
            var14 = var3.method_1023(0.0, 0.12, 0.0);
            break;
         case HIGH:
            var13 = var9.method_1019(var7.method_1021(1.3)).method_1019(var6.method_1021(0.3)).method_1031(0.0, 2.4, 0.0);
            var14 = var9.method_1023(0.0, 0.4, 0.0);
            break;
         case ORBIT:
            var13 = var9.method_1019(rotY(var7.method_1021(2.5), shotB * var12)).method_1031(0.0, 0.25, 0.0);
            var14 = var9;
            break;
         case HANDS:
            double var15 = client.field_1724.method_23318() + 1.05;
            var13 = new class_243(var9.field_1352, var15, var9.field_1350).method_1019(var7.method_1021(1.35));
            var14 = new class_243(var9.field_1352, var15 + 0.12, var9.field_1350);
            break;
         case PROFILE_CLOSE:
            var13 = var9.method_1019(var7.method_1021(1.05)).method_1031(0.0, 0.02, 0.0);
            var14 = var9;
            break;
         default:
            var13 = var9.method_1019(var7.method_1021(2.0));
            var14 = var9;
      }

      var13 = clear(client, var14, var13);
      return new oK(var13, yawTo(var13, var14), pitchTo(var13, var14));
   }

   static float slowPulse(int t) {
      int var1 = t - slowLast;
      if (var1 >= 0 && var1 <= 6) {
         return var1 < 2 ? 1.0F : 1.0F - (var1 - 2) / 4.0F;
      } else {
         return 0.0F;
      }
   }

   public static void cancelDismantle(class_310 client) {
      if (awaitingDismantleDecision()) {
         Ev.sendPreludeStep(-4);
         abort();
      }
   }

   public static void confirmDismantle(class_310 client) {
      if (awaitingDismantleDecision()) {
         finalChoice = false;
         dismantleConfirmed = true;
         client.method_1507(null);
         startAct(client, reel.acts().size() - 1);
      }
   }

   oM() {
   }

   static void finish(class_310 client) {
      if (camera != null && !ending && !finalChoice) {
         if (!dismantle) {
            ending = true;
            pq.handOff();
            boolean var2 = oT.request(() -> {
               release(class_310.method_1551());
               Ev.sendPreludeStep(-1);
            });
            if (!var2) {
               release(client);
               Ev.sendPreludeStep(-1);
            }
         } else if (!dismantleConfirmed) {
            showDismantleChoice(client);
         } else {
            ending = true;
            Runnable var1 = () -> {
               Ev.sendPreludeStep(-3);
               release(class_310.method_1551());
            };
            if (!oT.sceneEnding(var1)) {
               var1.run();
            }
         }
      }
   }

   public static void skip(class_310 client) {
      finish(client);
   }

   static class_243 clear(class_310 client, class_243 target, class_243 pos) {
      if (client.field_1687 != null && client.field_1724 != null) {
         class_3965 var3 = client.field_1687.method_17742(new class_3959(target, pos, class_3960.field_17558, class_242.field_1348, client.field_1724));
         if (var3.method_17783() != class_240.field_1332) {
            return pos;
         } else {
            class_243 var4 = target.method_1020(var3.method_17784());
            double var5 = var4.method_1033();
            return var5 < 0.001 ? var3.method_17784() : var3.method_17784().method_1019(var4.method_1021(Math.min(0.25, var5 * 0.5) / var5));
         }
      } else {
         return pos;
      }
   }

   public static boolean active() {
      return camera != null;
   }

   static float sepia(float t) {
      if (sepiaUntil >= 0 && !(t > sepiaUntil)) {
         float var1 = envelope(t - sepiaAt, sepiaUntil - sepiaAt, 24.0F);
         if (sepiaOffAt >= 0) {
            var1 *= class_3532.method_15363(1.0F - (t - sepiaOffAt) / 24.0F, 0.0F, 1.0F);
         }

         return var1 * sepiaPower;
      } else {
         return 0.0F;
      }
   }

   public static boolean dismantling() {
      return active() && dismantle;
   }

   static void tick(class_310 client) {
      if (camera != null) {
         if (client.field_1724 != null && client.field_1687 != null) {
            class_1297 var1 = client.field_1687.method_8469(girlId);
            if (ending && dismantle && !(var1 instanceof GirlEntity)) {
               clock++;
               tickFx(client, null);
            } else if (!(var1 instanceof GirlEntity var2)) {
               Ev.sendPreludeStep(-2);
               release(client);
               pq.stop(client);
               oT.sceneStopped();
            } else {
               clock++;
               if (act < 0) {
                  if (clock >= 38) {
                     startAct(client, 0);
                  }
               } else if (!ending && !finalChoice) {
                  GA var3 = reel.acts().get(act);

                  for (GB var5 : var3.beats()) {
                     if (var5.tick() == actTick) {
                        runBeat(client, var2, var5);
                     }
                  }

                  if (silent) {
                     if (actTick >= GH.beatsEnd(var3)) {
                        nextAct(client);
                     }
                  } else if (typed < line.length()) {
                     float var7 = typed;
                     typed = Math.min((float)line.length(), typed + typeSpeed(client));
                     if ((int)typed / 4 != (int)var7 / 4) {
                        blip(client);
                     }

                     if (typed >= line.length()) {
                        typedDoneAt = actTick;
                     }
                  } else if (typedDoneAt >= 0) {
                     int var8 = typedDoneAt + 34 + Math.round(line.length() * 0.55F);
                     if (actTick >= Math.max(var8, GH.beatsEnd(var3))) {
                        nextAct(client);
                     }
                  }

                  actTick++;
               }

               float var6 = yawTo(client.field_1724.method_33571(), faceOf(var2));
               client.field_1724.method_36456(var6);
               client.field_1724.method_5847(var6);
               client.field_1724.method_5636(var6);
               client.field_1724.method_36457(-18.0F);
               tickFx(client, var2);
               moveCamera(client, var2);
               pq.keepPlaying(client);
            }
         } else {
            release(client);
         }
      }
   }

   static void swallowInput(class_310 client) {
      if (camera != null && client.field_1724 != null) {
         class_315 var1 = client.field_1690;
         boolean var2 = false;

         while (var1.field_1903.method_1436()) {
            var2 = true;
         }

         while (var1.field_1886.method_1436()) {
            var2 = true;
         }

         for (class_304 var6 : new class_304[]{
            var1.field_1822, var1.field_1869, var1.field_1831, var1.field_1904, var1.field_1886, var1.field_1871, var1.field_1824, var1.field_1832
         }) {
            var6.method_23481(false);

            while (var6.method_1436()) {
            }
         }

         if (var2) {
            advance(client);
         }
      }
   }

   public static void abort() {
      class_310 var0 = class_310.method_1551();
      if (camera != null) {
         release(var0);
         pq.stop(var0);
         oT.sceneStopped();
      }
   }

   static void dialogue(class_310 class_3102, class_332 class_3322, int n, int n2, int n3, float f) {
        class_327 class_3272 = class_3102.field_1772;
        int n4 = Math.min(440, n - 40);
        int n5 = n4 - 24;
        String string = line.substring(0, Math.min(line.length(), (int)typed));
        boolean bl = reel.memory(act);
        class_2583 class_25832 = bl ? class_2583.field_24360.method_10978(Boolean.valueOf(true)) : class_2583.field_24360;
        List list = class_3272.method_1728(class_5348.method_29431((String)line, (class_2583)class_25832), n5);
        List<class_5481> list2 = class_3272.method_1728(class_5348.method_29431((String)string, (class_2583)class_25832), n5);
        int n6 = 30 + list.size() * 11;
        int n7 = (n - n4) / 2;
        int n8 = n2 - Math.max(n3, 8) - n6 - 10;
        float f2 = class_3532.method_15363((float)(((float)actTick + class_3102.method_1488()) / 8.0f), (float)0.0f, (float)1.0f);
        int n9 = bl ? 14859908 : reel.accent();
        class_3322.method_25294(n7, n8, n7 + n4, n8 + n6, oM.alpha(0.78f * f2) | (bl ? 1839625 : 722706));
        class_3322.method_25294(n7, n8, n7 + n4, n8 + 1, oM.alpha(0.9f * f2) | n9);
        class_3322.method_25294(n7, n8 + n6 - 1, n7 + n4, n8 + n6, oM.alpha(0.5f * f2) | n9);
        class_1297 class_12972 = class_3102.field_1687 == null ? null : class_3102.field_1687.method_8469(girlId);
        class_2561 class_52502 = class_12972 == null ? class_2561.method_43473() : class_12972.method_5476();
        int n10 = class_3272.method_27525((class_5348)class_52502) + 14;
        class_3322.method_25294(n7 + 10, n8 - 7, n7 + 10 + n10, n8 + 7, oM.alpha(0.95f * f2) | n9);
        class_3322.method_51439(class_3272, (class_2561)class_52502, n7 + 17, n8 - 3, oM.alpha(f2) | 0x1A0E1E, false);
        int n11 = n8 + 13;
        float f3 = dismantle && reel.lastSpoken(act) && class_3102.field_1687 != null && class_3102.field_1687.field_9229.method_43048(7) == 0 ? 0.55f : 1.0f;
        for (class_5481 class_54812 : list2) {
            class_3322.method_51430(class_3272, class_54812, n7 + 12, n11, oM.alpha(f2 * f3) | (bl ? 15720646 : 16051446), true);
            n11 += 11;
        }
        String callSite = (((int)reel.spokenIndex(act)) + " / " + ((int)reel.spoken()));
        class_3322.method_51433(class_3272, (String)((Object)callSite), n7 + n4 - 10 - class_3272.method_1727((String)((Object)callSite)), n8 + n6 - 11, oM.alpha(0.55f * f2) | 0xC9B8D0, false);
        if (typed >= (float)line.length()) {
            float f4 = 0.5f + 0.5f * (float)Math.sin(f * 0.25f);
            class_5250 class_52503 = class_2561.method_43471((String)"bonfie.prelude.hint");
            class_3322.method_51439(class_3272, (class_2561)class_52503, n7 + 12, n8 + n6 - 11, oM.alpha(0.45f * f2 * (0.6f + 0.4f * f4)) | 0xC9B8D0, false);
            int n12 = n7 + n4 - 22 - class_3272.method_1727((String)((Object)callSite));
            int n13 = n8 + n6 - 10 + Math.round(f4 * 2.0f);
            class_3322.method_25294(n12, n13, n12 + 5, n13 + 1, oM.alpha(f2 * f4) | n9);
            class_3322.method_25294(n12 + 1, n13 + 1, n12 + 4, n13 + 2, oM.alpha(f2 * f4) | n9);
            class_3322.method_25294(n12 + 2, n13 + 2, n12 + 3, n13 + 3, oM.alpha(f2 * f4) | n9);
        }
    }

   static void startAct(class_310 client, int index) {
      act = index;
      actTick = 0;
      String var2 = reel.line(index);
      silent = var2 == null;
      line = silent ? "" : class_2561.method_43471(var2).getString();
      typed = 0.0F;
      typedDoneAt = -1;
      Ev.sendPreludeStep(index);
      if ((client.field_1687 == null ? null : client.field_1687.method_8469(girlId)) instanceof GirlEntity var4) {
         for (GB var6 : reel.acts().get(index).beats()) {
            if (var6.tick() == 0) {
               runBeat(client, var4, var6);
            }
         }
      }

      actTick = 1;
   }

   static void resetFx() {
      barsNow = 0.0F;
      barsTarget = 0.0F;
      heartbeatUntil = 0;
      shakeLeft = 0;
      flashLeft = 0;
      tintUntil = 0;
      glitchLeft = 0;
      sparkleUntil = 0;
      heartsUntil = 0;
      petalsUntil = 0;
      captionAt = -1;
      HEARTS.clear();
      DESAT.reset();
      POWER.reset();
      FADE.reset();
      sepiaUntil = -1;
      sepiaOffAt = -1;
      sparksUntil = 0;
      SPARKS.clear();
      slowNext = -1;
      slowLast = -1000;
      shutdownAt = -1;
      cutPending = false;
      blendFromPos = null;
      blendDur = 0;
      shot = GG.WIDE;
   }

   static void runBeat(class_310 client, GirlEntity girl, GB beat) {
      switch (beat.kind()) {
         case SHOT:
            applyShot(beat, false);
            break;
         case FX:
            fx(client, girl, beat);
      }
   }

   static class_243 rotY(class_243 v, float degrees) {
      double var2 = Math.toRadians(degrees);
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      return new class_243(v.field_1352 * var4 - v.field_1350 * var6, v.field_1351, v.field_1352 * var6 + v.field_1350 * var4);
   }

   static void fading(class_310 client, class_332 ctx, int width, int height, float t) {
      float var5 = sepia(t);
      if (var5 > 0.01F) {
         ctx.method_25294(0, 0, width, height, alpha(0.16F * var5) | 13144138);
         vignette(ctx, width, height, 2758408, 0.5F * var5);
      }

      float var6 = POWER.value(t);
      if (var6 > 0.01F) {
         class_5819 var7 = client.field_1687.field_9229;
         float var8 = var7.method_43057() < 0.08F * var6 ? 0.25F * var6 : 0.0F;
         vignette(ctx, width, height, 0, Math.min(1.0F, 0.55F + 0.9F * var6));
         ctx.method_25294(0, 0, width, height, alpha(0.45F * var6 * var6 + var8) | 0);
      }

      float var15 = slowPulse(clock);
      if (var15 > 0.0F) {
         vignette(ctx, width, height, 5900306, 0.5F * var15 * slowPower);
      }

      for (oJ var9 : SPARKS) {
         float var10 = (float)var9.life / var9.max;
         int var11 = Math.round(var9.x * width);
         int var12 = Math.round(var9.y * height);
         int var13 = 1 + Math.round(3.0F * var10);
         int var14 = alpha(0.9F * var10) | var9.color;
         ctx.method_25294(var11 - var13, var12, var11 + var13, var12 + 1, var14);
         ctx.method_25294(var11, var12 - 1, var11 + 1, var12 + 1, alpha(var10) | 16777215);
      }
   }

   static int alpha(float a) {
      return Math.round(class_3532.method_15363(a, 0.0F, 1.0F) * 255.0F) << 24;
   }

   static void release(class_310 client) {
      if (client.field_1755 instanceof kU) {
         client.method_1507(null);
      }

      if (dismantle) {
         pq.stop(client);
      }

      if (camera != null) {
         camera.despawn(client);
      }

      camera = null;
      restore(client);
      reel = null;
      dismantle = false;
      finalChoice = false;
      dismantleConfirmed = false;
      silent = false;
      oH.close();
      girlId = -1;
      act = -1;
      ending = false;
      HEARTS.clear();
      dQ.clear();
   }

   static int heartColor(class_5819 random) {
      int[] var1 = new int[]{16735370, 16746152, 16757704, reel.accent()};
      return var1[random.method_43048(var1.length)];
   }

   static void blip(class_310 client) {
      float var1 = 1.3F + (reel.accent() >> 4 & 7) * 0.06F;
      sound(client, (class_3414)class_3417.field_15204.comp_349(), var1, 0.08F);
   }

   static void nextAct(class_310 client) {
      int var1 = act + 1;
      if (var1 < reel.acts().size()) {
         if (dismantle && !dismantleConfirmed && var1 == reel.acts().size() - 1) {
            showDismantleChoice(client);
         } else {
            startAct(client, var1);
         }
      } else {
         finish(client);
      }
   }

   static void glitch(class_332 ctx, int width, int height, class_5819 random) {
      int var4 = 3 + Math.round(5.0F * glitchPower);

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = random.method_43048(Math.max(1, height));
         int var7 = 1 + random.method_43048(Math.max(2, height / 40));
         int var8 = (random.method_43048(21) - 10) * 2;
         int var9 = random.method_43056() ? 1090465134 : 1076748543;
         ctx.method_25294(Math.max(0, var8), var6, width + Math.min(0, var8), var6 + var7, var9);
      }

      if (random.method_43048(3) == 0) {
         int var10 = random.method_43048(Math.max(1, height));
         ctx.method_25294(0, var10, width, var10 + 1, 1627389951);
      }
   }

   public static void beginDismantle(int girlEntity, String girlKey, List<String> recalls) {
      start(girlEntity, Gz.reel(girlKey, recalls), true);
   }

   static void advance(class_310 client) {
      if (act >= 0 && !ending && !silent && !finalChoice) {
         if (typed < line.length()) {
            typed = line.length();
            typedDoneAt = actTick;
         } else {
            if (actTick >= 16) {
               nextAct(client);
            }
         }
      }
   }

   static float heartbeatPulse(int t) {
      if (t <= heartbeatUntil && t >= heartbeatAt) {
         int var1 = (t - heartbeatAt) % 22;
         if (var1 < 3) {
            return 1.0F - var1 / 3.0F;
         } else {
            return var1 >= 5 && var1 < 9 ? 0.7F * (1.0F - (var1 - 5) / 4.0F) : 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   static void shutdown(class_332 ctx, int width, int height, float t) {
      if (shutdownAt >= 0) {
         float var4 = (t - shutdownAt) / 26.0F;
         if (!(var4 <= 0.0F)) {
            int var5 = height / 2;
            int var6 = width / 2;
            if (var4 < 0.45F) {
               float var7 = smooth(var4 / 0.45F);
               int var8 = Math.max(1, Math.round(height / 2.0F * (1.0F - var7)));
               ctx.method_25294(0, 0, width, var5 - var8, -16777216);
               ctx.method_25294(0, var5 + var8, width, height, -16777216);
               ctx.method_25294(0, var5 - 1, width, var5 + 1, alpha(0.6F * var7) | 15398143);
            } else {
               ctx.method_25294(0, 0, width, height, -16777216);
               float var10 = class_3532.method_15363((var4 - 0.45F) / 0.4F, 0.0F, 1.0F);
               int var11 = Math.round(width / 2.0F * (1.0F - smooth(var10)));
               float var9 = var4 < 0.85F ? 1.0F : class_3532.method_15363(1.0F - (var4 - 0.85F) / 0.3F, 0.0F, 1.0F);
               if (var11 > 1) {
                  ctx.method_25294(var6 - var11, var5 - 1, var6 + var11, var5 + 1, alpha(0.9F * var9) | 15398143);
               } else {
                  ctx.method_25294(var6 - 1, var5 - 1, var6 + 2, var5 + 2, alpha(var9) | 16777215);
               }
            }
         }
      }
   }

   static void restore(class_310 client) {
      if (savedPerspective != null) {
         client.field_1690.method_31043(savedPerspective);
         savedPerspective = null;
      }

      client.field_1690.field_1842 = savedHudHidden;
      savedHudHidden = false;
      if (savedInput != null && client.field_1724 != null) {
         client.field_1724.field_3913 = savedInput;
      }

      savedInput = null;
   }

   static void caption(class_310 client, class_332 ctx, int width, int bar, float t) {
      String var5 = class_2561.method_43471(reel.captionKey()).getString();
      int var6 = Math.min(var5.length(), Math.round((t - captionAt) * 1.8F));
      float var7 = envelope(t - captionAt, captionUntil - captionAt, 10.0F);
      String var8 = var5.substring(0, var6) + ((int)t / 6 % 2 == 0 ? "_" : " ");
      byte var9 = 14;
      int var10 = bar + 10;
      int var11 = client.field_1772.method_1727(var5) + 16;
      ctx.method_25294(var9 - 6, var10 - 5, var9 - 6 + var11, var10 + 13, alpha(0.55F * var7) | 329484);
      ctx.method_25294(var9 - 6, var10 - 5, var9 - 4, var10 + 13, alpha(0.9F * var7) | reel.accent());
      ctx.method_51433(client.field_1772, var8, var9, var10, alpha(var7) | 14217471, false);
   }

   static double frac(double v) {
      return v - Math.floor(v);
   }

   static void applyShot(GB beat, boolean first) {
      GG var2;
      try {
         var2 = GG.valueOf(beat.name());
      } catch (IllegalArgumentException var4) {
         return;
      }

      if (!first && lastPos != null) {
         blendFromPos = lastPos;
         blendFromYaw = lastYaw;
         blendFromPitch = lastPitch;
      }

      blendDur = first ? 0 : beat.dur();
      shot = var2;
      shotSide = beat.a() == 0.0F ? 1.0F : Math.signum(beat.a());
      shotB = beat.b();
      shotAt = clock;
      if (blendDur == 0 && camera != null) {
         cutPending = true;
      }
   }

   static void moveCamera(class_310 client, GirlEntity girl) {
      oK var2 = pose(girl, client, clock - shotAt);
      class_243 var3 = var2.pos;
      float var4 = var2.yaw;
      float var5 = var2.pitch;
      if (blendDur > 0 && blendFromPos != null && clock - shotAt < blendDur) {
         float var6 = smooth((float)(clock - shotAt) / blendDur);
         var3 = blendFromPos.method_35590(var3, var6);
         var4 = blendFromYaw + class_3532.method_15393(var4 - blendFromYaw) * var6;
         var5 = class_3532.method_16439(var6, blendFromPitch, var5);
      }

      var3 = var3.method_1031(Math.sin(clock * 0.051) * 0.018, Math.sin(clock * 0.037) * 0.012, Math.cos(clock * 0.043) * 0.018);
      float var10 = heartbeatPulse(clock);
      if (var10 > 0.0F) {
         class_243 var7 = class_243.method_1030(var5, var4);
         var3 = var3.method_1019(var7.method_1021(0.05 * var10 * heartbeatPower));
      }

      if (shakeLeft > 0) {
         float var11 = shakeAmp * shakeLeft / Math.max(1, shakeDur);
         class_5819 var8 = client.field_1687.field_9229;
         var4 += (var8.method_43057() - 0.5F) * 6.0F * var11;
         var5 += (var8.method_43057() - 0.5F) * 4.0F * var11;
         var3 = var3.method_1031((var8.method_43057() - 0.5F) * 0.08 * var11, (var8.method_43057() - 0.5F) * 0.06 * var11, 0.0);
      }

      if (cutPending) {
         camera.snap(var3, var4, var5);
         cutPending = false;
      } else {
         camera.moveTo(var3, var4, var5);
      }

      lastPos = var2.pos;
      lastYaw = var2.yaw;
      lastPitch = var2.pitch;
   }

   public static boolean awaitingDismantleDecision() {
      return dismantling() && finalChoice;
   }

   static float typeSpeed(class_310 client) {
      if (dismantle && reel.dying() && reel.lastSpoken(act) && !line.isEmpty()) {
         float var1 = typed / line.length();
         return client.field_1687 != null && client.field_1687.field_9229.method_43048(9) == 0 ? 0.0F : 1.6F * Math.max(0.3F, 1.0F - 0.75F * var1);
      } else {
         return 1.6F;
      }
   }

   static float yawTo(class_243 from, class_243 to) {
      return (float)(Math.toDegrees(Math.atan2(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352)) - 90.0);
   }

   static void showDismantleChoice(class_310 client) {
      if (!finalChoice && reel != null && reel.acts().size() >= 2) {
         act = reel.acts().size() - 2;
         actTick = GH.beatsEnd(reel.acts().get(act));
         line = "";
         typed = 0.0F;
         typedDoneAt = -1;
         silent = true;
         GB var1 = null;
         GirlEntity var3 = (client.field_1687 == null ? null : client.field_1687.method_8469(girlId)) instanceof GirlEntity var4 ? var4 : null;

         for (GB var5 : reel.acts().get(act).beats()) {
            if (var5.kind() == GD.SHOT) {
               var1 = var5;
            } else if (var5.tick() == 0 && var5.kind() == GD.FX) {
               runBeat(client, var3, var5);
            }
         }

         if (var1 != null) {
            applyShot(var1, false);
         }

         finalChoice = true;
         Ev.sendPreludeStep(-1);
         client.method_1507(new kU());
      }
   }

   static void tickFx(class_310 client, GirlEntity girl) {
      if (barsNow < barsTarget) {
         barsNow = Math.min(barsTarget, barsNow + Math.max(0.004F, barsSpeed));
      } else if (barsNow > barsTarget) {
         barsNow = Math.max(barsTarget, barsNow - Math.max(0.004F, barsSpeed));
      }

      if (shakeLeft > 0) {
         shakeLeft--;
      }

      if (flashLeft > 0) {
         flashLeft--;
      }

      if (glitchLeft > 0) {
         glitchLeft--;
      }

      if (clock <= heartbeatUntil && (clock - heartbeatAt) % 22 == 0) {
         sound(client, class_3417.field_38068, 1.35F, 0.55F * heartbeatPower);
      }

      class_5819 var2 = client.field_1687.field_9229;
      boolean var3 = cI.isSceneEffects();
      if (var3 && clock <= heartsUntil) {
         heartsCarry = heartsCarry + heartsRate;

         while (heartsCarry >= 1.0F) {
            heartsCarry--;
            oJ var4 = new oJ();
            var4.x = var2.method_43057();
            var4.y = 1.05F;
            var4.vx = (var2.method_43057() - 0.5F) * 0.002F;
            var4.vy = -(0.004F + var2.method_43057() * 0.005F);
            var4.size = 1.0F + var2.method_43057() * 1.6F;
            var4.max = var4.life = 90 + var2.method_43048(60);
            var4.spin = var2.method_43057() * 6.28F;
            var4.color = heartColor(var2);
            HEARTS.add(var4);
         }
      }

      for (int var8 = HEARTS.size() - 1; var8 >= 0; var8--) {
         oJ var5 = HEARTS.get(var8);
         var5.x = var5.x + (var5.vx + (float)Math.sin(var5.spin + var5.life * 0.08F) * 6.0E-4F);
         var5.y = var5.y + var5.vy;
         var5.vy = var5.vy * (var5.vy > 0.0F ? 0.9F : 1.0F);
         var5.vx *= 0.97F;
         if (--var5.life <= 0 || var5.y < -0.1F) {
            HEARTS.remove(var8);
         }
      }

      if (var3 && girl != null && clock <= petalsUntil && client.field_1687 != null) {
         petals(client, girl, var2);
      }

      if (slowNext >= 0 && clock >= slowNext) {
         slowLast = clock;
         float var9 = 1.0F + class_3532.method_15363((float)(clock - slowAt) / Math.max(1, slowDur), 0.0F, 1.0F);
         float var12 = slowStep * var9;
         slowNext = clock + Math.round(var12);
         sound(client, class_3417.field_38068, 1.15F - 0.35F * (var9 - 1.0F), 0.6F * slowPower);
      }

      if (clock <= sparksUntil) {
         sparksCarry = sparksCarry + 0.35F * sparksPower;

         while (sparksCarry >= 1.0F) {
            sparksCarry--;
            oJ var10 = new oJ();
            var10.x = 0.3F + var2.method_43057() * 0.4F;
            var10.y = 0.35F + var2.method_43057() * 0.3F;
            double var13 = var2.method_43058() * Math.PI * 2.0;
            float var7 = 0.004F + var2.method_43057() * 0.01F;
            var10.vx = (float)Math.cos(var13) * var7;
            var10.vy = (float)Math.sin(var13) * var7 - 0.003F;
            var10.max = var10.life = 6 + var2.method_43048(8);
            var10.color = var2.method_43048(3) == 0 ? 10478591 : 16765562;
            SPARKS.add(var10);
         }

         if (girl != null && client.field_1687 != null && var2.method_43057() < 0.4F * sparksPower) {
            client.field_1687
               .method_8406(
                  class_2398.field_29644,
                  girl.method_23317() + (var2.method_43058() - 0.5) * 0.6,
                  girl.method_23323(0.45 + var2.method_43058() * 0.4),
                  girl.method_23321() + (var2.method_43058() - 0.5) * 0.6,
                  (var2.method_43058() - 0.5) * 0.2,
                  var2.method_43058() * 0.15,
                  (var2.method_43058() - 0.5) * 0.2
               );
         }

         if (var2.method_43048(30) == 0) {
            sound(client, class_3417.field_19199, 1.4F + var2.method_43057() * 0.6F, 0.18F);
         }
      }

      for (int var11 = SPARKS.size() - 1; var11 >= 0; var11--) {
         oJ var14 = SPARKS.get(var11);
         var14.x = var14.x + var14.vx;
         var14.y = var14.y + var14.vy;
         var14.vy += 8.0E-4F;
         if (--var14.life <= 0) {
            SPARKS.remove(var11);
         }
      }
   }

   static void sparkles(class_332 ctx, int width, int height, float t) {
      int var4 = Math.round(16.0F * sparklePower);

      for (int var5 = 0; var5 < var4; var5++) {
         double var6 = t * 0.09 + var5 * 2.13;
         float var8 = (float)Math.max(0.0, Math.sin(var6));
         if (!(var8 < 0.05F)) {
            int var9 = (int)(width * (0.2 + 0.6 * frac(var5 * 0.618 + Math.floor(var6 / Math.PI) * 0.37)));
            int var10 = (int)(height * (0.15 + 0.55 * frac(var5 * 0.371 + Math.floor(var6 / Math.PI) * 0.53)));
            int var11 = 1 + Math.round(var8 * 4.0F);
            int var12 = alpha(0.85F * var8) | (var5 % 2 == 0 ? 16777215 : reel.accent());
            ctx.method_25294(var9 - var11, var10, var9 + var11 + 1, var10 + 1, var12);
            ctx.method_25294(var9, var10 - var11, var9 + 1, var10 + var11 + 1, var12);
         }
      }
   }

   static void drawHeart(class_332 ctx, oJ h, int width, int height, float delta) {
      float var5 = (float)h.life / h.max;
      float var6 = Math.min(1.0F, var5 * 3.0F) * Math.min(1.0F, (1.0F - var5) * 8.0F + 0.2F);
      int var7 = Math.max(1, Math.round(h.size * Math.max(1.0F, height / 240.0F)));
      int var8 = Math.round((h.x + h.vx * delta) * width) - var7 * 3;
      int var9 = Math.round((h.y + h.vy * delta) * height) - var7 * 3;
      int var10 = alpha(0.85F * var6) | h.color;
      int var11 = alpha(0.9F * var6) | 16777215;

      for (int var12 = 0; var12 < HEART.length; var12++) {
         String var13 = HEART[var12];

         for (int var14 = 0; var14 < var13.length(); var14++) {
            if (var13.charAt(var14) == 'X') {
               boolean var15 = var12 == 1 && var14 == 1;
               ctx.method_25294(var8 + var14 * var7, var9 + var12 * var7, var8 + (var14 + 1) * var7, var9 + (var12 + 1) * var7, var15 ? var11 : var10);
            }
         }
      }
   }

   public static void register() {
      ClientTickEvents.START_CLIENT_TICK.register(oM::swallowInput);
      ClientTickEvents.END_CLIENT_TICK.register(oM::tick);
      WorldRenderEvents.END.register((End)ctx -> {
         if (camera != null) {
            class_310 var1 = class_310.method_1551();
            if (dismantle) {
               float var2 = desaturation(clock + var1.method_1488());
               if (var2 > 0.01F) {
                  oH.render(var1.method_1488(), 1.0F - var2);
               }
            }

            dT.draw(var1, (context, width, height) -> draw(var1, context, width, height, var1.method_1488()));
         }
      });
   }

   static void draw(class_310 client, class_332 ctx, int width, int height, float delta) {
      if (reel != null) {
         float var5 = clock + delta;
         boolean var6 = cI.isSceneEffects();
         vignette(ctx, width, height, 0, 0.22F);
         if (var6 && var5 <= tintUntil) {
            float var7 = envelope(var5 - tintAt, tintUntil - tintAt, 20.0F);
            ctx.method_25294(0, 0, width, height, alpha(0.1F * tintPower * var7) | 16740264);
         }

         if (var6 && var5 <= sparkleUntil) {
            sparkles(ctx, width, height, var5);
         }

         if (var6) {
            for (oJ var8 : HEARTS) {
               drawHeart(ctx, var8, width, height, delta);
            }
         }

         float var11 = heartbeatPulse(clock);
         if (var11 > 0.0F) {
            vignette(ctx, width, height, dismantle ? 6949396 : 14692458, 0.45F * var11 * Math.min(1.5F, heartbeatPower));
         }

         if (dismantle) {
            fading(client, ctx, width, height, var5);
         }

         if (var6 && glitchLeft > 0) {
            glitch(ctx, width, height, client.field_1687.field_9229);
         }

         int var12 = (int)(height * barsNow);
         dT.bars(ctx, width, height, var12);
         if (captionAt >= 0 && var5 <= captionUntil) {
            caption(client, ctx, width, var12, var5);
         }

         dQ.draw(ctx, client, width, height);
         if (act >= 0 && !silent) {
            dialogue(client, ctx, width, height, var12, var5);
         }

         if (flashLeft > 0) {
            float var9 = (float)flashLeft / Math.max(1, flashDur);
            ctx.method_25294(0, 0, width, height, alpha(0.75F * flashPower * var9 * var9) | 16774392);
         }

         if (dismantle) {
            shutdown(ctx, width, height, var5);
            float var13 = Math.max(FADE.value(var5), ownLead && act < 0 ? 1.0F - smooth(var5 / 38.0F) : 0.0F);
            if (var13 > 0.004F) {
               ctx.method_25294(0, 0, width, height, alpha(var13) | 0);
            }
         }
      }
   }

   static void sound(class_310 client, class_3414 sound, float pitch, float volume) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   static float envelope(float since, float length, float fade) {
      float var3 = class_3532.method_15363(since / fade, 0.0F, 1.0F);
      float var4 = class_3532.method_15363((length - since) / fade, 0.0F, 1.0F);
      return smooth(Math.min(var3, var4));
   }

   static void start(int girlEntity, GE found, boolean isDismantle) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1724 != null && var3.field_1687 != null && found != null) {
         if (camera != null) {
            release(var3);
         }

         class_1297 var4 = var3.field_1687.method_8469(girlEntity);
         if (!(var4 instanceof GirlEntity)) {
            Ev.sendPreludeStep(-2);
            oT.sceneStopped();
         } else {
            reel = found;
            dismantle = isDismantle;
            girlId = girlEntity;
            act = -1;
            actTick = 0;
            clock = 0;
            line = "";
            typed = 0.0F;
            typedDoneAt = -1;
            ending = false;
            finalChoice = false;
            dismantleConfirmed = false;
            resetFx();
            class_243 var5 = new class_243(var3.field_1724.method_23317() - var4.method_23317(), 0.0, var3.field_1724.method_23321() - var4.method_23321());
            axis = var5.method_1027() < 1.0E-4 ? new class_243(0.0, 0.0, 1.0) : var5.method_1029();
            savedPerspective = var3.field_1690.method_31044();
            var3.field_1690.method_31043(class_5498.field_26664);
            savedHudHidden = var3.field_1690.field_1842;
            var3.field_1690.field_1842 = true;
            savedInput = var3.field_1724.field_3913;
            var3.field_1724.field_3913 = new class_744();
            var3.method_1507(null);

            for (GB var7 : reel.acts().get(0).beats()) {
               if (var7.tick() == 0 && var7.kind() == GD.SHOT) {
                  applyShot(var7, true);
               }
            }

            oK var8 = pose((GirlEntity)var4, var3, 0);
            camera = dR.spawn(var3, var8.pos, var8.yaw, var8.pitch);
            if (camera == null) {
               restore(var3);
               Ev.sendPreludeStep(-2);
               oT.sceneStopped();
            } else {
               lastPos = var8.pos;
               lastYaw = var8.yaw;
               lastPitch = var8.pitch;
               if (dismantle) {
                  pq.startDismantle(var3);
               } else {
                  pq.start(var3);
               }

               ownLead = !oT.active();
               rx.cut();
               rk.cut();
               oT.sceneStarted();
            }
         }
      } else {
         Ev.sendPreludeStep(-2);
         oT.sceneStopped();
      }
   }
}
