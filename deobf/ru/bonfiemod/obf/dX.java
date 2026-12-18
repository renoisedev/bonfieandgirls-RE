package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1109;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_744;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@Environment(EnvType.CLIENT)
public final class dX {
   private static final int OUTRO_FADE_MS = 900;
   private static double punchAt = -1.0E9;
   private static final double POSE_FADE_OUT_MS = 700.0;
   private static int leadTicks;
   private static float blendFromPitch;
   private static final int[] ids = new int[]{-1, -1, -1, -1};
   private static class_5498 savedPerspective;
   private static float shakePower;
   private static final int OUTRO_MS = 4200;
   private static float punchPower;
   private static long poseStopNanos;
   private static dR camera;
   private static boolean cutPending;
   private static long startNanos;
   private static float blendFromYaw;
   private static class_243 blendFromPos;
   private static class_1109 music;
   private static float lastPitch;
   private static double blendFromMs;
   private static final class_243[] spots = new class_243[4];
   private static double poseStopMs;
   private static long endingNanos;
   private static final int[] poseIds = new int[]{-1, -1, -1, -1};
   private static final int LEAD_TICKS = 30;
   private static double shakeAt = -1.0E9;
   private static float lastYaw;
   private static class_243 lastPos;
   private static float facing;
   private static boolean savedHudHidden;
   private static class_744 savedInput;
   private static boolean active;
   private static boolean started;
   private static int shotIndex = -1;
   private static int hitCursor;

   public static float stageYaw() {
      return facing;
   }

   public static void stop(class_310 client, boolean tellServer) {
      if (active) {
         active = false;
         poseStopNanos = System.nanoTime();
         poseStopMs = started ? songMsPrecise() : -1.0;
         if (tellServer) {
            ClientPlayNetworking.send(Ev.CONCERT_QUIT, PacketByteBufs.create());
         }

         if (music != null) {
            client.method_1483().method_4870(music);
            music = null;
         }

         if (camera != null) {
            camera.despawn(client);
            camera = null;
         }

         restore(client);
         dQ.clear();
         ef.reset();
         dZ.reset();

         for (int var2 = 0; var2 < 4; var2++) {
            ids[var2] = -1;
         }
      }
   }

   public static boolean posing(GirlEntity girl) {
      int var1 = poseRole(girl);
      return var1 < 0 ? false : active || (System.nanoTime() - poseStopNanos) / 1000000.0 < 700.0;
   }

   private static void moveCamera(class_310 client, double now) {
      if (camera != null) {
         int var3 = Math.max(0, rz.indexAt(rz.SHOT_AT, now));
         if (var3 != shotIndex) {
            shotIndex = var3;
            if (rz.SHOT_BLEND[var3] > 0 && lastPos != null) {
               blendFromPos = lastPos;
               blendFromYaw = lastYaw;
               blendFromPitch = lastPitch;
               blendFromMs = rz.SHOT_AT[var3];
            } else {
               blendFromPos = null;
               cutPending = true;
            }
         }

         dW var4 = pose(client, now);
         class_243 var5 = var4.pos;
         float var6 = var4.yaw;
         float var7 = var4.pitch;
         if (blendFromPos != null) {
            double var8 = (now - blendFromMs) / Math.max(1, rz.SHOT_BLEND[var3]);
            if (var8 >= 1.0) {
               blendFromPos = null;
            } else {
               float var10 = (float)ease(Math.max(0.0, var8));
               var5 = blendFromPos.method_35590(var5, var10);
               var6 = blendFromYaw + class_3532.method_15393(var6 - blendFromYaw) * var10;
               var7 = class_3532.method_16439(var10, blendFromPitch, var7);
            }
         }

         lastPos = var5;
         lastYaw = var6;
         lastPitch = var7;
         double var19 = now / 1000.0;
         var5 = var5.method_1031(Math.sin(var19 * 1.02) * 0.022, Math.sin(var19 * 0.74) * 0.016, Math.cos(var19 * 0.86) * 0.022);
         float var20 = kickPulse(now);
         if (var20 > 0.0F) {
            var5 = var5.method_1019(class_243.method_1030(var7, var6).method_1021(0.045 * var20));
         }

         double var11 = now - shakeAt;
         double var13 = 380.0F + 220.0F * shakePower;
         if (var11 >= 0.0 && var11 < var13) {
            double var15 = shakePower * (1.0 - var11 / var13);
            var15 *= var15;
            var6 += (float)(var15 * 1.6 * (Math.sin(var19 * 2.0 * Math.PI * 5.3) * 0.6 + Math.sin(var19 * 2.0 * Math.PI * 3.1 + 1.3) * 0.4));
            var7 += (float)(var15 * 1.2 * (Math.sin(var19 * 2.0 * Math.PI * 4.7 + 0.7) * 0.6 + Math.sin(var19 * 2.0 * Math.PI * 2.3) * 0.4));
            var5 = var5.method_1031(0.0, var15 * 0.05 * Math.sin(var19 * 2.0 * Math.PI * 5.9), 0.0);
         }

         var6 = camera.method_36454() + class_3532.method_15393(var6 - camera.method_36454());
         if (cutPending) {
            camera.snap(var5, var6, var7);
            cutPending = false;
         } else {
            camera.moveTo(var5, var6, var7);
         }
      }
   }

   private static void tick(class_310 client) {
      if (active) {
         if (client.field_1724 != null && client.field_1687 != null) {
            if (!started && ++leadTicks >= 30) {
               started = true;
               startNanos = System.nanoTime();
               music = class_1109.method_4757(Hn.GAME_CONCERT_FRENNI, 1.0F, 1.0F);
               client.method_1483().method_4873(music);
            }

            double var1 = songMsPrecise();
            if (started && endingNanos == 0L && var1 >= 161335.0) {
               endingNanos = System.nanoTime();
            }

            double var3 = endingMs();
            if (var3 >= 1050.0) {
               stop(client, false);
            } else {
               client.method_1538().method_4859();
               class_243 var5 = faceOf(client, 0);
               class_243 var6 = client.field_1724.method_33571();
               float var7 = yawTo(var6, var5);
               client.field_1724.method_36456(var7);
               client.field_1724.method_5847(var7);
               client.field_1724.method_5636(var7);
               client.field_1724.method_36457(class_3532.method_15363(pitchTo(var6, var5), -30.0F, 30.0F));
               moveCamera(client, var1 + 50.0);
            }
         } else {
            stop(client, false);
         }
      }
   }

   private static dW pose(class_310 client, double now) {
      int var3 = Math.max(0, rz.indexAt(rz.SHOT_AT, now));
      int var4 = rz.SHOT[var3];
      int var5 = rz.SHOT_TARGET[var3];
      float var6 = rz.SHOT_ARG[var3];
      double var7 = rz.SHOT_AT[var3];
      double var9 = var3 + 1 < rz.SHOT_AT.length ? rz.SHOT_AT[var3 + 1] : 162235.0;
      double var11 = class_3532.method_15350((now - var7) / Math.max(1.0, var9 - var7), 0.0, 1.0);
      double var13 = ease(var11);
      class_243 var15 = audience();
      class_243 var16 = side();
      class_243 var17 = new class_243(0.0, 1.0, 0.0);
      class_243 var18 = centre();
      class_243 var19 = var18.method_1031(0.0, 1.55, 0.0);
      int var20 = var5 == 4 ? 0 : var5;
      class_243 var21 = faceOf(client, var20);
      class_243 var22 = var5 == 4 ? var19 : var21;
      class_243 var23;
      class_243 var24;
      switch (var4) {
         case 0:
            var23 = var18.method_1019(var15.method_1021(9.0 - 2.6 * var6 * var13))
               .method_1019(var17.method_1021(2.3 - 0.4 * var13))
               .method_1019(var16.method_1021(0.8 * Math.sin(var11 * Math.PI)));
            var24 = var19.method_1031(0.0, -0.2, 0.0);
            break;
         case 1:
            double var35 = var6 >= 0.0F ? class_3532.method_16436(var13, 0.5, 5.6) : class_3532.method_16436(var13, 5.6, 0.9);
            var23 = var18.method_1019(var15.method_1021(7.2 - 1.4 * var13))
               .method_1019(var17.method_1021(var35))
               .method_1019(var16.method_1021(1.2 * (1.0 - 2.0 * var13)));
            var24 = var19.method_1031(0.0, -0.15, 0.0);
            break;
         case 2:
            double var34 = Math.max(1.05, 2.3 - 1.1 * var6 * var13);
            var23 = var21.method_1019(var15.method_1021(var34)).method_1019(var16.method_1021(0.42 * var34 / 2.3)).method_1031(0.0, -0.04, 0.0);
            var24 = var21.method_1031(0.0, -0.08, 0.0);
            break;
         case 3:
            class_243 var33 = var5 == 4 ? var18 : spots[var20];
            double var26 = (var5 == 4 ? 5.0 : 3.1) - 1.3 * var6 * var13;
            var23 = var33.method_1019(var15.method_1021(var26)).method_1019(var16.method_1021(0.7)).method_1019(var17.method_1021(0.32));
            var24 = var5 == 4 ? var19.method_1031(0.0, 0.6, 0.0) : var21.method_1031(0.0, -0.25, 0.0);
            break;
         case 4:
            double var32 = var5 == 4 ? 6.4 : 2.7;
            class_243 var27 = rotY(var15.method_1021(var32), var6 * var13);
            var23 = var22.method_1019(var27).method_1019(var17.method_1021(var5 == 4 ? 1.1 : 0.12));
            var24 = var22;
            break;
         case 5:
            double var31 = 2.1 - 0.7 * var6 * var13;
            var23 = var21.method_1019(var16.method_1021(var31)).method_1019(var15.method_1021(0.45)).method_1031(0.0, -0.02, 0.0);
            var24 = var21;
            break;
         case 6:
            double var30 = var6 * (-3.6 + 7.2 * var13);
            var23 = var18.method_1019(var15.method_1021(5.4)).method_1019(var16.method_1021(var30)).method_1019(var17.method_1021(1.5));
            var24 = var19.method_1019(var16.method_1021(var30 * 0.25));
            break;
         case 7:
            class_243 var29 = client.field_1724.method_33571();
            var23 = var29.method_1019(var15.method_1021(1.0 - 1.2 * var6 * var13)).method_1019(var16.method_1021(0.7)).method_1019(var17.method_1021(0.28));
            var24 = var19.method_1031(0.0, 0.25, 0.0);
            break;
         case 8:
            var23 = var18.method_1020(var15.method_1021(3.4))
               .method_1019(var17.method_1021(2.5))
               .method_1019(var16.method_1021(var6 * 1.6 * (1.0 - 2.0 * var13)));
            var24 = var18.method_1019(var15.method_1021(5.0)).method_1019(var17.method_1021(0.9));
            break;
         case 9:
            var23 = var18.method_1019(var17.method_1021(9.5 - 1.5 * var13))
               .method_1019(var15.method_1021(2.6))
               .method_1019(rotY(var16.method_1021(0.9), 90.0 * var13));
            var24 = var18.method_1031(0.0, 0.3, 0.0);
            break;
         case 10:
            var23 = var18.method_1019(var15.method_1021(4.6 - 0.6 * var13))
               .method_1019(var17.method_1021(0.3))
               .method_1019(var16.method_1021(0.5 * Math.sin(var11 * Math.PI)));
            var24 = var19.method_1031(0.0, 0.55, 0.0);
            break;
         case 11:
            double var25 = Math.max(0.78, 1.1 - 0.35 * var6 * var13);
            var23 = var21.method_1019(var15.method_1021(var25)).method_1019(var16.method_1021(0.06)).method_1031(0.0, 0.02, 0.0);
            var24 = var21.method_1031(0.0, 0.02, 0.0);
            break;
         default:
            var23 = var18.method_1019(var15.method_1021(8.0)).method_1019(var17.method_1021(2.0));
            var24 = var19;
      }

      var23 = clear(client, var24, var23);
      return new dW(var23, yawTo(var23, var24), pitchTo(var23, var24));
   }

   static class_243 faceOf(class_310 client, int role) {
      GirlEntity var2 = girl(client, role);
      double var3 = var2 == null ? 1.0 : var2.modelScale();
      class_243 var5 = spots[role];
      double var6 = ea.soloWeight(role, songMsPrecise()) * 7.0 / 16.0 * var3;
      return var5.method_1019(audience().method_1021(var6)).method_1031(0.0, 2.42 * var3, 0.0);
   }

   private static class_243 clear(class_310 client, class_243 target, class_243 pos) {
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

   public static boolean holdsMic(GirlEntity girl) {
      return active && poseRole(girl) == 0;
   }

   public static float hairDrive(GirlEntity girl) {
      if (!posing(girl)) {
         return 0.0F;
      } else {
         double var1 = active ? songMsPrecise() : poseStopMs;
         if (var1 < 0.0) {
            return 0.0F;
         } else {
            float var3 = ea.power(poseRole(girl) == 0 ? rz.GROOVE_POWER : rz.DANCE_POWER, var1);
            return (float)Math.sin(Math.PI * rz.beatAt(var1)) * var3;
         }
      }
   }

   static float singing(int role, double ms) {
      int var3 = lineAt(ms);
      if (var3 < 0) {
         return 0.0F;
      } else {
         int var4 = rz.LINE_SINGER[var3];
         if (var4 != role && var4 != 4) {
            if (var4 == 0 && role != 0) {
               int var5 = Math.max(0, rz.indexAt(rz.SECTION_AT, ms));
               int var6 = rz.SECTION[var5];
               if (var6 == 2 || var6 == 7) {
                  return 0.5F;
               }
            }

            return 0.0F;
         } else {
            return 1.0F;
         }
      }
   }

   static GirlEntity girl(class_310 client, int role) {
      if (client.field_1687 != null && ids[role] >= 0) {
         return client.field_1687.method_8469(ids[role]) instanceof GirlEntity var3 ? var3 : null;
      } else {
         return null;
      }
   }

   private static class_243 rotY(class_243 v, double degrees) {
      double var3 = Math.toRadians(degrees);
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      return new class_243(v.field_1352 * var5 - v.field_1350 * var7, v.field_1351, v.field_1352 * var7 + v.field_1350 * var5);
   }

   static class_243 spot(int role) {
      return spots[role];
   }

   static boolean holding(int role, double ms) {
      int var3 = rz.indexAt(rz.HOLD_START, ms);
      if (var3 >= 0 && !(ms > rz.HOLD_END[var3])) {
         int var4 = rz.HOLD_SINGER[var3];
         return var4 == role || var4 == 4;
      } else {
         return false;
      }
   }

   public static int role(GirlEntity girl) {
      if (girl == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < 4; var1++) {
            if (ids[var1] == girl.method_5628()) {
               return var1;
            }
         }

         return -1;
      }
   }

   static class_243 centre() {
      class_243 var0 = class_243.field_1353;

      for (class_243 var4 : spots) {
         var0 = var0.method_1019(var4);
      }

      return var0.method_1021(0.25);
   }

   static class_243 audience() {
      return class_243.method_1030(0.0F, facing);
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(Math.toDegrees(Math.atan2(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352)) - 90.0);
   }

   static int girlId(int role) {
      return ids[role];
   }

   private static int poseRole(GirlEntity girl) {
      if (girl == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < 4; var1++) {
            if (poseIds[var1] == girl.method_5628()) {
               return var1;
            }
         }

         return -1;
      }
   }

   static float kickPulse(double now) {
      if (!(now < 0.0) && !(now > 158035.0)) {
         double var2 = rz.beatAt(now);
         double var4 = var2 - Math.floor(var2);
         float var6 = rz.smooth(
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbbbbbcccccccccccccccccdddccddeddddeedeeeffdeeeffeeefgfeeefffeeefgffffggfggfffgggghghhhghgghghigggghhggfgghfffghhggfgggggghhgggghggghjkjijihggijiijihgfijiijhhhiiiiiimppnlkjjhijiighlnmjjjklllljmlheceihghhjmmgfilkjhiilmkjjkkjjjiimmjfeijjjjjmnkhhiijigghlliiihgghhglmledgjjjjiikljhiiiiiijlmmigeikjhghklkiigijjigillieegiijjjjkjhggijiggillkjijihghhjlkiiiigghikmnjhihijikjjkljgghiihihklkiheijhjjjllihhhjjhgilmkhfikkiijjkkkiggijiijlmmjhfgijjigkljgfgiihiikmlihhjjiiigjlkjjhhiiiihlmkfgijihiiklkjifhiighilmjghjjjhggimljhhhihghikmmihhiiihhillkiijjiiiikmliiiiigijlmmkiihhgilllkkkjhhiigffijihgijjhdchjjhfgjkjggikmljijjjjlmljkkkjjjgeeikkkjhgjkjjjiiihiijjjijjlnmjghhijllljjjjihjhfgikkkjkieefffdjkhedikkgfejmmkjjjjhkoolkkkjhiiggggiiijihhhhhjlliiihhggjhilkiihhihhhgjjiijiijhiihjjhhhhjjiihijiiifijijihkkijihjjiihjjiiiiiiihfikjijiggghhgklkiihhiiiijjiffhjjhfegjkiiiijjhfgklkjjjhiiiighigghhijihgikkiiikkkkkikkjkkkjhggfkmkkkkjjjmonllijjijjiiilpplghkmkkllnnmhijkkijkmnnjhijjiiiinoljgijjjjklnnlihijjjjjnnliijklkkllnnkiijiijjinoliijkkjhgjnnihikkjjkknnlhilmliiilonjgijjijjkmmjgghihhiilookiijjiijlnnmjijjjijklnnkiijkiijlonjhhkmlllkmonjijjjijjmooljijjjjlmmnmjjjjjjkkmnmjiijihjkjlomjjjjkjkjmnnkiikkkiijmnmkiiiiijjnpnkijlllkkkmnljjjkkkjkmnnkiijkkkkknnmjijjjjjjmnljjkllllllopmjjjjjjkjnonigikkjjjllkihiiiihgfhhhhgghgffgjpojiijkjkkjmnlhhijjijilookggijijklnokhfijiijjlonkihkljjjkmnlhhijkjkjmnnjijjjijjmonjghiiiijilomihhiiijjlnnkggiiiiijnomihijjijjmnljhhjkkjjkonkhhikkjjjmnmihijjjkkknnliijjjkkkmnliklllklmlonighhjjkjjnoledikjijilomijjjjijjlonjhhgggijklnljigijikkjlmjhgijiijilnlhehjihjjnoljhgghhhhjnnjffhkkkjimnmfdeiihjiknnjghkjijkjnokhfhijjjkjmlgefikjkkjmnkiiijjkkkklkhhijjijjkmlighjihggilnkiiiiigfdfhhhhhiiiiiiiiiiiiiihefhhhjjihggffknkihgjlkhgjmmkgekmmjiklmkijjlljiillkjllljihfgmnliijjjjkkmonjfgijjijkopmkkijkjjkmmkhehmmjjkkmkijjkllllkmnkhghkkjkkmnmkkllmllkmnmiffikkjjjlnlighiijklmnmjiikkklllmmljhjlljiinnkjkkkkiijkmnjfgkllkmmnnkgfjmmkkkmnmkiijlkjkkheeddegfedgmnlkjijkjjjmnmhfilmmlkjmmkhhjlljjknmjgggkljkkkmnihijkkjjknnkghjkllmlllkihikmmlklmkhggjljjkkmnljjjkjkllmnligkmnkiilnmkkjiiijkknmjhhikkhjjmnmggikkklmmmljijkkjijlnnjiiilkkmmnnkjjjjllkkppppnkjjjhhkllkklppnkkjkjhhghhgggfggfgijkjihhiiiijjjjihfjppmhijjiijijihghiiighiiiihggppojfkopljjjjjjifikkjjjiihiiijihhhiihhgfhiiiiiiihgfijjjjmpplihppokiiggfffgiiiigopphfgiiijimpplghnppmllllkjinpokhhiiihhimolhhijjjklppokkkkjjjjopojiihhhhhkpoighhhhiijnpmijjiihhiopnjjijkjjinpnkkkkjjjilopifgjkjjjloolijkkjjkloomlllmljjjnoljkjmnkihknokjjmomihkoolllllmmmmpppkjnnnnnmnppjhhkmllmmmnjhhjlmkllppniiillllmmmkhgglmmlmnpojiikmllmmmmjghkmmlnnopliikmnllmmmjhjjknmmnoppjhikmnmmnnnjiikmmmonpplijlnnlnnnnjijilnlmnpppjjilnmoponljjjlnmmopppkiijonmonnmijjmoonpnopnjhjlmmllnnkiijlmlkknpnjhikmlmnmmmjijkmmmnopplhilmnmnnnnjhijmmlnoopoiijlnmnooomiijlnmmoppplijlnmmooomjhiklmlmnppnhjkmnmnnnmkiikmnmmoppojikmnnnooonjklnpooppppmjkmnnnpoookjlnppnpppppomoppppppponnnnmmllkifdddfgfddghgfedghfedhppmhemppnffiihgeghhfeehigfffghfeeeffdddfgfdcippplnooonnnnnnnmmmllkkllkkjjkkjiiikkjjiiiihhjpppjikkkoppnkjjjnppojgkkihhhopppppmkopppmmmlknppmkkkjghihggffefedddcbbbbbbaaaaaaaaaaaaaaaaaa",
            now
         );
         float var7 = rz.smooth(
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbaaaaaaaaaaaaaaaaaaaaaaabbabbbbbbbbbbbbbbbbbabbbbbbbbbbbbbbbcbbbbbbbbcbbbbcccddfppjfeffffffeffgokedeedcdeehfdcbacdefffmmdefeeefgfejfdbbedefeeoogdeedcceffmkebadddfffmldeefeddeffjjdbbbcccccglfdbbbaaccdjjfcabbccddfjhdccdccdddeifcaadddeedlkfddddddddeihdbbdddeeeljeddddddeeejheeefefffggjhdeeeddeeehiebadeeefeilgdddeddfffiifcbbefddedlgdccccccccgigbabccddcdliecccbbcccgjgdbbcccdcdkhfdccccdddejicaacccdddjjfdccccdddeihebacccdddkjgdddeeeeeeikebaddeeeehlgededdcdedjkgeedeeeeehlifdefdejkhfeecaaaaaaaaaaaaaaaaaaaaaaaadgdcfefmjgddddchnjgdcbaaaaaaaaaaaaabdedccccbhigghfgffmlheeeedfnkgddcbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaallhdeeeeeomedddaaaaaaaaaaaaaaccbccbccdddcdbcbbjkedcdccccceidbbbbbbbbbhfbbbbbbbbbbhebbbbbbbbbhicbbbbbbbbdgdbbbbbbbbbhfbbaaabbbbbhebaabbbbbbggbbbbbbbbbeidbbbbbbbbbhfbbbbbbbbbbhcbbbbbbbaahgcbbbfdbbaehcbbbffbbbbifcccdccgpmgffegfiecdedppjdeghgggfgnjffggggiihpngfgggffgggmheeefffeffnpiccdeefeegmjfddhhhghgpnheeeeeggfkniedegededdopgeefffeffhmjedffffghfpmgeeeddceeklheeffffhhhpogeeeffeffimjfddfgfggfolgedgffeggmmhfefjihijjpmffegfdihglnieeeggghhgokfefhffghgmkheefgfhjiipifdeeeeeeelmhdddfeefgipjfddedegghplgddeccdeegpieeefgghhhnmgdefhhggglpjeeefffggfmkfdefffghgkpiedeggfhghomgdefgghhgcbbaaaaaaaaaaaaaaaaaaaapngccdefeefgmkddegfffffppiddgggghhlniedefeehhhplgddfeeeddjnidceedddchplgcdedddcdnmhdceeeefefpjeeeggghigmnhdeeggghgmpjfeehhghhgnlfdeghhghgpohddeggggggmledefffgggopieefghgghhmkgfhjihijipmgcddffffffljcbcffffeepmfbbeeefffjlgdcceeeeddpidbbdccccdjlgbabcbdcchnidbbcccdddljebadcddddonhddeggfffflkdbbfffefeopgdcdeedddgkhdbcffeffeokeccdghgggfkhbaceefffenjebbfefeeejkfccdeedddgpgcbbbbbbbbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaamidcbdmidcbjmfcbbkjfdbekhcbajlfceefghhgfffccbgpidcdggfgffllhcdeffhhhmpjecdhhghifkiedegggfffmkfccddddddfkidbcedeedenkeccddeedekkgccdedeeeemiddefgggghkkgcdeffefgjmhddefhhghhkidcdfgggihlofdefefgghgljddehhihiholgcdefghhidaaaaaaaaaadnidddghhhhhjkgceggggggloiddehijiijjhedeghhfffkmfccdedfdeglidcddddddfmjfcdddeeeekjebcdeedeejoicdeggghhfkjecefgfghgmkfcdfhhgggkkgcdeggghhfnkdehghiijikjfceeffgghnngcbbhiijkjlgdefgikggippokihihfgfhfgggnphffffedeeffeeedddddddeddddddbbccccccccppjdccccccbbbaaaacbbbbbcbcccnpkgddpnfddddccccddccccccccccdccccccccccdcccccccccccbbbbdonhdcppkfdccccccbcbbbbhpoedcdccccepnhdcipmihhhgggfjpngeefffffempjeefffeeenpkddefeeffnplecddddeeepkecddeeeeeppjffgfeeeenpideefffggnpieeeffffffpodeeefffffpphefffffggpphefggggghnpideekofccdpmdbcjojdddpofeeffffffppoghkkkjjjipngcfgjjkjkgjicefjkkjkppleffhijjkhkjedfijjijjpmfcdfegfghhjiddeffhggppjdcffghfgfiiecefgggggpofeggilkjjhjheggiihijppicfgijjijhihdegijjilkpngdeilllmkjjgdhikkjllpngdfgklikkfjgdghhllmmnpleefjkkhigjjedfhiifhgplfdfhijijjhjhdfgjliiippjdeefggfhhjhddegghghipmddfffighhjkfdfggighipphehikkilljkgdghjlhjlopldfhijkjkgjjefgijkijnpmfegjlnllnkkfhkilmlnpppifjikmjnoikhhikppkopoppnmpoppppppoooonmllllhbaaaaaaaaaaaaaaaaaaaaoplcacppkbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaappojllllllllkkkkkjjjjiihhhhhhghhhggghhgggffffppmgghhhjppjfffggpplfeedeeeelpmppogeippninonlkpplommjgikhiggeffedddcbaaaaaaaaaaaaaaaaaaaaaaa",
            now
         );
         return (float)(Math.exp(-7.0 * var4) * Math.max(var7, var6 * 0.6F) * ea.power(rz.GROOVE_POWER, now));
      } else {
         return 0.0F;
      }
   }

   public static en girlPose(GirlEntity girl) {
      int var1 = poseRole(girl);
      if (var1 < 0) {
         return null;
      } else if (active) {
         if (!started) {
            return null;
         } else {
            double var4 = songMsPrecise();
            return ea.compute(girl, var1, var4, (float)ease(var4 / 900.0));
         }
      } else if (poseStopMs < 0.0) {
         return null;
      } else {
         double var2 = (System.nanoTime() - poseStopNanos) / 1000000.0;
         return var2 >= 700.0 ? null : ea.compute(girl, var1, poseStopMs, 1.0F - (float)ease(var2 / 700.0));
      }
   }

   private static void restore(class_310 client) {
      if (savedPerspective != null) {
         client.field_1690.method_31043(savedPerspective);
         savedPerspective = null;
      }

      client.field_1690.field_1842 = savedHudHidden;
      savedHudHidden = false;
      if (savedInput != null) {
         if (client.field_1724 != null) {
            client.field_1724.field_3913 = savedInput;
         }

         savedInput = null;
      }
   }

   static double endingMs() {
      return endingNanos == 0L ? -1.0 : (System.nanoTime() - endingNanos) / 1000000.0;
   }

   private dX() {
   }

   static class_243 side() {
      class_243 var0 = audience();
      return new class_243(-var0.field_1350, 0.0, var0.field_1352);
   }

   private static void swallowInput(class_310 client) {
      if (active && client.field_1724 != null) {
         class_315 var1 = client.field_1690;

         for (class_304 var5 : new class_304[]{
            var1.field_1822,
            var1.field_1869,
            var1.field_1831,
            var1.field_1904,
            var1.field_1886,
            var1.field_1871,
            var1.field_1824,
            var1.field_1832,
            var1.field_1903
         }) {
            var5.method_23481(false);

            while (var5.method_1436()) {
            }
         }
      }
   }

   static double ease(double u) {
      u = class_3532.method_15350(u, 0.0, 1.0);
      return u * u * (3.0 - 2.0 * u);
   }

   public static double songMsPrecise() {
      return !started ? -(30 - leadTicks) * 50.0 : (System.nanoTime() - startNanos) / 1000000.0;
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.CONCERT_BEGIN, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int[] var5 = new int[var4];
         class_243[] var6 = new class_243[var4];

         for (int var7 = 0; var7 < var4; var7++) {
            var5[var7] = buf.method_10816();
            var6[var7] = new class_243(buf.readDouble(), buf.readDouble(), buf.readDouble());
         }

         float var8 = buf.readFloat();
         client.execute(() -> begin(client, var5, var6, var8));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.CONCERT_END, (client, handler, buf, sender) -> {
         boolean var4 = buf.readBoolean();
         client.execute(() -> {
            if (var4) {
               stop(client, false);
            } else if (active && endingNanos == 0L) {
               endingNanos = System.nanoTime();
            }
         });
      });
      ClientTickEvents.START_CLIENT_TICK.register(dX::swallowInput);
      ClientTickEvents.END_CLIENT_TICK.register(dX::tick);
      WorldRenderEvents.AFTER_TRANSLUCENT.register(ef::render);
      WorldRenderEvents.END.register((End)context -> {
         if (active) {
            class_310 var1 = class_310.method_1551();
            dT.draw(var1, (ctx, w, h) -> dZ.draw(var1, ctx, w, h));
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> stop(client, false));
      sq.concert = dX::faceOf;
   }

   static float facing() {
      return facing;
   }

   private static si faceOf(GirlEntity girl) {
      if (active && started) {
         int var1 = role(girl);
         if (var1 < 0) {
            return null;
         } else {
            double var2 = songMsPrecise();
            si var4 = new si();
            var4.talk = singing(var1, var2) > 0.0F;
            int var5 = Math.max(0, rz.indexAt(rz.SECTION_AT, var2));
            int var6 = rz.SECTION[var5];
            int var7 = lineAt(var2);
            boolean var8 = var7 >= 0 && rz.LINE_SINGER[var7] == var1 && var1 != 0;
            if (var2 > 156535.0) {
               var4.emotion = "LAUGH";
               var4.blush = 55;
            } else if (holding(var1, var2)) {
               var4.emotion = "PET";
               var4.blush = 25;
            } else if (var8) {
               var4.emotion = var1 == 1 ? "FLIRT" : (var1 == 2 ? "WINK" : "SLY_GAZE");
               var4.blush = var1 == 2 ? 70 : 40;
            } else if (var1 == 0) {
               var4.emotion = var6 != 2 && var6 != 7 ? (var6 == 8 ? "THOUGHTFUL" : "HAPPY") : "FLIRT";
               var4.blush = var6 == 5 ? 35 : 15;
            } else {
               boolean var9 = (var6 == 2 || var6 == 7) && ((int)(rz.beatAt(var2) / 8.0) + var1) % 3 == 0;
               var4.emotion = var9 ? "LAUGH" : (var6 == 8 ? "THOUGHTFUL" : "HAPPY");
               var4.blush = 10;
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   public static boolean isActive() {
      return active;
   }

   public static int mouthFrame(GirlEntity girl) {
      if (active && started) {
         int var1 = role(girl);
         if (var1 < 0) {
            return -1;
         } else {
            double var2 = songMsPrecise();
            float var4 = singing(var1, var2);
            if (var4 <= 0.0F) {
               return 0;
            } else {
               float var5;
               if (holding(var1, var2)) {
                  var5 = 0.78F + 0.12F * (float)Math.sin(var2 / 140.0 + var1);
               } else {
                  float var6 = rz.smooth(
                     "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbbbbabbbbaabbbbbbbabbbbbaaabcccbaabfjkkimonliiiklmnnnppppmjkjfcejjebbhjkgcmppmhhhikmppppnnnmifhigdknooomhcejmnmmkgcelmllkhchjieghhbckoooonmmlklmllmnnnljhiihnppjgimmlnnknppmfikkjffjlmnnnlhdghhkmlifhjkmooonkiihhijkmmlghiimpngjkijkkmmfijhihikljkihjkmmgmnjlliigejjjnokfikjjhgnpokloonkmmijmnlkmlkkmljiknomgjjhggflnljiikjklmoolkjghllookimmmjejkigkmmjkklmmlmmiillifikkhfloonkihikkkkkjiigfhggjkllllkidfjklnnmmlmnkifceiigfdinpnkhjkjhhhjnppppollonjiinpollnppmgcjooljknonjfiijklmnnoonjippppppplhhnpppoljjlnoonlkkigjkljmnmllideilmlgioooonnpmjkopppppnhhjjigppmgfnppkihklmlnnmmjknppppppmonkkkknoopomkllmnonmmmllkkomkllkljjllkkijmmnnmlnklmjllklkjpommkjllnlhmnmnnjkmlnmknnmljllllllllmjglnmnnlighjiimoonnljlmmllkihgjnmkgbfkmmmmmoplhhmoooooklnnlhehhhijlmmkiilmnnnoopppllnopppmggfejoopppppolifcbgihhlmlllljhfcdmpnnpnljgehklkgdilkgecejjghhfillkgjllllmmkikklkjjklljhikllllllllkijkllhfjjhefgjllmnljfdddhkloononliigimpppjhhkkjhdhlmlmmmlgfgghjiffegijllmljijmlkhklmllkgegjjkjjkkigghhgccdeeeggfdgjjjkjjjjhehjjllkkjjjmnllkmmljjmmmkhikllkjfffdgklmnnnnmnmmjjlllnnlijiijkmmlihhgfehjlmnnnnnmmljkmmlllkjlljikllkikkkkjijkkllklkjhghkmnoopooomklmmlghigfghfecjmliiikijlmnnoomjjlmmmljlkijkjhghijijjjigeeeefgffffeecbbbbbbbbaaabbbbaaaaaaaaaaaaaaaaaabbcbaaaaabbaabbbbbbaaaaaaaaaaaaaaaaaabccccbbaaabbbaaaaaaaaaabbbbbbbaaaaaaabbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabcccccchmnmjjjkllhefhhjnomhhihdclolkmkghgipponmnmhjjklljfejmnmllmkfjkjmmiijllkkkjklkjjjigklkimnnlkllkifffdhjigebhlmnmijjheffjihljhiigiloolopmhijjhijlmnmjedccekkknmihjlmnnmmnnnmjfilmmmmnniihgijnlggiiijlmmnnmjfcfkllllmmmmmmmmnnnnnmlgglmmoonmjjhhmmjlkhjkjkklmmlidmooknopoknommmlmmifeejnnlmkgghhhhjjjhikkihhfegijhgdgklmoplgfhghhhigdjpphgiiiglnmmopppljkhhghjkjgilmmopppppnkheeeedeffedfkllkhgggknnmkjjlmmmnoomlkmnklmmhfejkkoppnmideegjhcblpokmnljifampoigghjkkllkmkgejjhgffhkjhfknnmonkhghhhiihdcinpppnjfehiikljdciljgfhhllgklkmmjiiillkegklidhlnnppohdghhhlnoojddeggfhkhhjjkjlnoonllmmlkjjhoppnhbkmmopojfhlnmljkkkkmmeeillkfbejkikklkjlmoonlhhhikklmmjfdbdhlmllkhlmnmmkjllkhgggeknnnmnnmnnmmlihfdcbbbaaaaagloonljikmnnoonnmkhgkliilmlkkmmlkkjklljfjlmmlhhfjmnjbdjmnooommnlfmppoonmllmmljkkkkllllhgkmllmmmmlhflooopoommllkklmnmiffecgklmmjhiifdhlmmnnkklkhiklllllllkjhdfghhhhgggedceghhhiklnponnpppomllkilmmmmihhhhgikkjjihhijhfijjjihhgdejmnoojlmkjiilnpponllkkklmifflomllmmljklmmllnonnoppppnhdimnnopolmmjfgjnonnnmljhilnopppppppplfddeeffghgfdddedccbbbaabbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbbbbbbbbbbbccccdcdeeddcdffedcdeeeghhhihffffefgggfeggggeccdefhhffdcdfghgfffggeeffffeffffeceeeeedeedccccdeddddffedeeedcccbbbbbbbbbbbabcddccccbbbbabbccbbbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",
                     var2
                  );
                  float var7 = wordPulse(lineAt(var2), var2 - var1 * 18);
                  var5 = Math.min(1.0F, 0.55F * var6 + 0.6F * var7);
               }

               var5 *= var4;
               if (var5 < 0.14F) {
                  return 0;
               } else if (var5 < 0.38F) {
                  return 1;
               } else {
                  return var5 < 0.66F ? 2 : 3;
               }
            }
         }
      } else {
         return -1;
      }
   }

   static void fireHits(class_310 client, double now) {
      while (hitCursor < rz.HIT_AT.length && rz.HIT_AT[hitCursor] <= now) {
         int var3 = rz.HIT[hitCursor];
         int var4 = rz.HIT_ARG[hitCursor];
         double var5 = rz.HIT_AT[hitCursor];
         hitCursor++;
         if (!(now - var5 > 1500.0)) {
            switch (var3) {
               case 2:
                  shakeAt = var5;
                  shakePower = var4;
                  break;
               case 11:
                  punchAt = var5;
                  punchPower = var4;
            }

            ef.onHit(client, var3, var4, var5);
            dZ.onHit(client, var3, var4, var5);
         }
      }
   }

   public static float fovScale(float tickDelta) {
      if (active && started) {
         double var1 = songMsPrecise();
         float var3 = 1.0F - 0.035F * kickPulse(var1);
         double var4 = var1 - punchAt;
         if (var4 >= 0.0 && var4 < 650.0) {
            double var6 = Math.min(1.0, var4 / 70.0);
            double var8 = 1.0 - ease(Math.max(0.0, (var4 - 70.0) / 580.0));
            var3 *= (float)(1.0 - 0.07 * punchPower * var6 * var8);
         }

         return var3;
      } else {
         return 1.0F;
      }
   }

   static int lineAt(double ms) {
      int var2 = rz.indexAt(rz.LINE_START, ms);
      return var2 >= 0 && ms <= rz.LINE_END[var2] ? var2 : -1;
   }

   private static float wordPulse(int line, double ms) {
      if (line < 0) {
         return 0.0F;
      } else {
         int[] var3 = rz.LINE_WORDS[line];
         double var4 = rz.LINE_START[line];
         double var6 = rz.LINE_END[line];

         for (int var8 = 0; var8 < var3.length; var8++) {
            if (var3[var8] <= ms) {
               var4 = var3[var8];
               var6 = var8 + 1 < var3.length ? var3[var8 + 1] : rz.LINE_END[line];
            }
         }

         double var12 = Math.max(120.0, Math.min(420.0, var6 - var4));
         double var10 = (ms - var4) / var12;
         return !(var10 < 0.0) && !(var10 > 1.15) ? (float)(var10 < 0.15 ? var10 / 0.15 : Math.max(0.2, 1.0 - (var10 - 0.15) / 1.0 * 0.8)) : 0.25F;
      }
   }

   private static float pitchTo(class_243 from, class_243 to) {
      double var2 = to.field_1352 - from.field_1352;
      double var4 = to.field_1351 - from.field_1351;
      double var6 = to.field_1350 - from.field_1350;
      return (float)(-Math.toDegrees(Math.atan2(var4, Math.sqrt(var2 * var2 + var6 * var6))));
   }

   private static void begin(class_310 client, int[] got, class_243[] at, float yaw) {
      if (client.field_1724 != null && client.field_1687 != null && got.length == 4 && dV.canStart(client)) {
         stop(client, false);

         for (int var4 = 0; var4 < 4; var4++) {
            ids[var4] = poseIds[var4] = got[var4];
            spots[var4] = at[var4];
         }

         facing = yaw;
         leadTicks = 0;
         started = false;
         endingNanos = 0L;
         shotIndex = -1;
         hitCursor = 0;
         punchAt = -1.0E9;
         shakeAt = -1.0E9;
         blendFromPos = null;
         cutPending = true;
         ef.reset();
         dZ.reset();
         savedPerspective = client.field_1690.method_31044();
         client.field_1690.method_31043(class_5498.field_26664);
         savedHudHidden = client.field_1690.field_1842;
         client.field_1690.field_1842 = true;
         savedInput = client.field_1724.field_3913;
         client.field_1724.field_3913 = new class_744();
         client.method_1507(null);
         dW var5 = pose(client, 0.0);
         camera = dR.spawn(client, var5.pos, var5.yaw, var5.pitch);
         if (camera == null) {
            restore(client);
            ClientPlayNetworking.send(Ev.CONCERT_QUIT, PacketByteBufs.create());
         } else {
            lastPos = var5.pos;
            lastYaw = var5.yaw;
            lastPitch = var5.pitch;
            active = true;
            rx.cut();
            rk.cut();
            client.method_1538().method_4859();
         }
      } else {
         ClientPlayNetworking.send(Ev.CONCERT_QUIT, PacketByteBufs.create());
      }
   }
}
