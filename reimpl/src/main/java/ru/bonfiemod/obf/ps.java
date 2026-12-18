package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_1113;
import ru.bonfiemod.obf.GX;
import ru.bonfiemod.obf.pr;
import ru.bonfiemod.obf.pt;

@Environment(EnvType.CLIENT)
public final class ps {
   static final float VOLUME = 0.62F;
   static int busyUntil;
   static int scene = -1;
   static pr current;
   static final float RUBIE_PITCH = 1.16F;
   static int currentKind = -1;
   static final int[] variation = new int[pt.NAMES.length];
   static final float FIRST_PERSON_GAIN = 1.35F;
   static final int END_FALLBACK = 6;
   static int stageTicks;
   static final int[] next = new int[pt.NAMES.length];
   static int clock;
   static int lastStart = -1073741824;
   static String mouthCurve;
   static int mouthStart;
   static final float FRENNI_PITCH = 0.82F;
   static boolean endPlayed;
   static float mouthPitch = 1.0F;
   static byte girl = -1;
   static int stage = -1;

   static void tick(class_310 client, GX part, int hit) {
      clock++;
      byte var3 = part.girl();
      byte var4 = part.scene();
      byte var5 = part.stage();
      if (var3 != girl || var4 != scene) {
         stop(client, true);
         girl = var3;
         scene = var4;
         stage = -1;

         for (int var6 = 0; var6 < pt.NAMES.length; var6++) {
            variation[var6] = (int)(Math.random() * pt.LENGTH_TICKS[var6].length);
            next[var6] = 0;
         }
      }

      if (var5 != stage) {
         stage = var5;
         stageTicks = 0;
         endPlayed = false;
         if (currentKind != 2) {
            stop(client, false);
         }
      }

      int var7 = bucketFor(var3, var4, var5);
      if (var7 >= 0) {
         voice(client, part, var7, pitchFor(var3, var4, var5), hit);
      } else if (currentKind != 2) {
         stop(client, false);
      }

      stageTicks++;
   }

   static float pitchFor(byte g, int sc, int st) {
      if (g == 0) {
         return 1.16F;
      } else {
         return g == 4 && sc == 2 && (st - 1) / 7 == 2 ? 0.82F : 1.0F;
      }
   }

   public static float mouthOpen(float tickDelta) {
      String var1 = mouthCurve;
      if (var1 != null && !var1.isEmpty()) {
         float var2 = (clock - mouthStart + tickDelta) * mouthPitch;
         if (!(var2 < 0.0F) && !(var2 >= var1.length())) {
            int var3 = (int)var2;
            float var4 = (var1.charAt(var3) - '0') / 9.0F;
            float var5 = var3 + 1 < var1.length() ? (var1.charAt(var3 + 1) - '0') / 9.0F : 0.0F;
            return var4 + (var5 - var4) * (var2 - var3);
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   static void voice(class_310 client, GX part, int b, float pitch, int hit) {
      boolean var5 = clock >= busyUntil - 1;
      switch (pt.KIND[b]) {
         case 1:
            if (clock >= busyUntil) {
               play(client, part, b, variation[b], 0, pitch);
            }
            break;
         case 2:
            if (!endPlayed && (hit > 0 || stageTicks >= 6)) {
               endPlayed = true;
               play(client, part, b, variation[b], 0, pitch);
            }
            break;
         default:
            if (!var5) {
               return;
            }

            boolean var6 = clock - lastStart >= pt.PERIOD_TICKS[b] * 3 / 2;
            if (hit == 0 && !var6) {
               return;
            }

            int[] var7 = pt.LENGTH_TICKS[b][variation[b]];
            int var8 = next[b] % var7.length;
            next[b] = var8 + 1;
            play(client, part, b, variation[b], var8, pitch);
      }
   }

   static void play(class_310 class_3102, GX gX, int n, int n2, int n3, float f) {
        ps.stop(class_3102, false);
        class_3414 class_34142 = class_3414.method_47908((class_2960)new class_2960("bonfie", (String)((Object)("scene_voice." + ((String)pt.NAMES[n]) + "." + ((int)n2) + "." + (n3)))));
        current = new pr(gX, class_34142, f);
        currentKind = pt.KIND[n];
        class_3102.method_1483().method_4873((class_1113)current);
        lastStart = clock;
        busyUntil = clock + (int)Math.ceil((float)pt.LENGTH_TICKS[n][n2][n3] / f);
        mouthCurve = pt.MOUTH[n][n2][n3];
        mouthStart = clock;
        mouthPitch = f;
    }

   static int bucketFor(byte g, int sc, int st) {
      if (g == 6 || g == 7) {
         return -1;
      } else if (g == 2) {
         return switch (sc) {
            case 1 -> st == 2 ? 0 : (st == 3 ? 1 : (st == 4 ? 2 : -1));
            case 2 -> st == 2 ? 4 : (st == 3 ? 5 : (st == 4 ? 6 : -1));
            case 3 -> st == 1 ? 0 : (st == 2 ? 1 : (st == 3 ? 3 : -1));
            default -> -1;
         };
      } else if (g == 0) {
         if (sc == 1) {
            return st == 1 ? 4 : (st == 2 ? 5 : (st == 3 ? 6 : -1));
         } else if (sc != 2 && sc != 3) {
            return -1;
         } else {
            return st == 1 ? 1 : (st == 2 ? (sc == 2 ? 2 : 3) : -1);
         }
      } else if (g == 1) {
         if (sc == 1) {
            return st != 2 && st != 3 ? (st >= 4 && st <= 6 ? 10 : -1) : 9;
         } else if (sc == 2) {
            return st != 2 && st != 3 ? (st == 4 ? 8 : -1) : 7;
         } else if (sc != 3) {
            return -1;
         } else {
            return st != 2 && st != 3 ? (st == 4 ? 10 : -1) : 9;
         }
      } else if (g == 3) {
         if (sc == 1) {
            return st == 2 ? 14 : (st == 3 ? 15 : (st == 4 ? 19 : -1));
         } else {
            return st == 2 ? 16 : (st == 3 ? 17 : (st == 4 ? 18 : (st == 5 ? 19 : -1)));
         }
      } else if (g != 4) {
         return -1;
      } else if (sc == 1) {
         return st != 2 && st != 3 ? (st == 4 ? 12 : (st == 5 ? 13 : -1)) : 11;
      } else if (sc >= 4) {
         return st != 2 && st != 3 ? (st == 4 ? 12 : (st == 5 ? 13 : -1)) : 11;
      } else if (sc != 3) {
         int var3 = st - 1;
         int var4 = var3 / 7;
         int var5 = var3 % 7;
         if (var3 >= 0 && var4 <= 2) {
            boolean var6 = var4 == 2;

            return switch (var5) {
               case 1, 2 -> var6 ? 4 : 11;
               case 3, 4 -> var6 ? 5 : 12;
               case 5 -> var6 ? 6 : 13;
               default -> -1;
            };
         } else {
            return -1;
         }
      } else {
         return st >= 2 && st <= 6 ? 11 : (st != 7 && st != 8 ? (st == 9 ? 13 : -1) : 12);
      }
   }

   static void stop(class_310 client, boolean all) {
      if (current != null) {
         current.finish();
         client.method_1483().method_4870(current);
         current = null;
      }

      currentKind = -1;
      mouthCurve = null;
      busyUntil = clock;
      if (all) {
         lastStart = -1073741824;
      }
   }

   ps() {
   }

   public static void reset(class_310 client) {
      stop(client, true);
      girl = -1;
      scene = -1;
      stage = -1;
   }
}
