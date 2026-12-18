package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

public final class nB implements HudRenderCallback {
   private static class_2561 prefix;
   private static final long HOLD_MS = 2500L;
   private static final nB INSTANCE = new nB();
   private static boolean waitingForVoice;
   private static final long VOICE_WAIT_MS = 1500L;
   private static boolean pushedToChat;
   private static final float WIDTH_FRACTION = 0.6F;
   private static long startedAt;
   private static String plain;
   private static class_2561 body;
   private static long finishedAt;
   private static int girlId = -1;
   private static final float CHARS_PER_SECOND = 28.0F;

   public void onHudRender(class_332 context, float tickDelta) {
      if (body != null) {
         class_310 var3 = class_310.method_1551();
         if (var3.field_1724 != null && !var3.field_1690.field_1842 && !cv.transitionActive()) {
            long var4 = System.currentTimeMillis();
            if (waitingForVoice) {
               long var6 = rx.firstSoundAt();
               if (var6 > startedAt) {
                  waitingForVoice = false;
                  startedAt = var6;
               } else {
                  if (var4 - startedAt < 1500L) {
                     return;
                  }

                  waitingForVoice = false;
                  startedAt = var4;
               }
            }

            int var19 = revealed(var4);
            if (var19 >= plain.length()) {
               if (finishedAt == 0L) {
                  finishedAt = var4;
                  pushToChat();
               }

               if (var4 - finishedAt > 2500L) {
                  hide();
                  return;
               }
            }

            class_327 var7 = var3.field_1772;
            int var8 = (int)(var3.method_22683().method_4486() * 0.6F);
            class_5250 var9 = class_2561.method_43473();
            if (prefix != null) {
               var9.method_10852(prefix);
            }

            var9.method_10852(class_2561.method_43470(plain.substring(0, var19)).method_10862(body.method_10866()));
            ArrayList var10 = new ArrayList(var7.method_1728(var9, var8));
            if (!var10.isEmpty()) {
               byte var11 = 11;
               int var12 = var10.size() * var11 + 6;
               int var13 = var8 + 8;
               int var14 = (var3.method_22683().method_4486() - var13) / 2;
               int var15 = var3.method_22683().method_4502() - 130 - var12;
               context.method_25294(var14, var15, var14 + var13, var15 + var12, -1727000552);
               context.method_25294(var14, var15, var14 + 2, var15 + var12, -1548902);
               int var16 = var15 + 3;

               for (class_5481 var18 : var10) {
                  context.method_35720(var7, var18, var14 + 6, var16, -1);
                  var16 += var11;
               }
            }
         }
      }
   }

   public static void show(int girl, class_2561 girlPrefix, class_2561 reply, boolean waitVoice) {
      hide();
      girlId = girl;
      prefix = girlPrefix;
      body = reply;
      plain = reply.getString();
      startedAt = System.currentTimeMillis();
      finishedAt = 0L;
      waitingForVoice = waitVoice;
      pushedToChat = false;
   }

   public static nB get() {
      return INSTANCE;
   }

   private static void hide() {
      pushToChat();
      prefix = null;
      body = null;
      plain = null;
   }

   public static void clear() {
      girlId = -1;
      prefix = null;
      body = null;
      plain = null;
      pushedToChat = true;
   }

   private static void pushToChat() {
      if (body != null && !pushedToChat) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1705 != null) {
            class_5250 var1 = class_2561.method_43473();
            if (prefix != null) {
               var1.method_10852(prefix);
            }

            var0.field_1705.method_1743().method_1812(var1.method_10852(body));
         }

         pushedToChat = true;
      }
   }

   private nB() {
   }

   private static int revealed(long now) {
      float var2 = (float)(now - startedAt) / 1000.0F;
      int var3 = Math.max(1, (int)(var2 * 28.0F));
      if (var3 >= plain.length()) {
         return plain.length();
      } else {
         int var4 = var3;

         while (var4 < plain.length() && plain.charAt(var4) != ' ') {
            var4++;
         }

         return var4;
      }
   }
}
