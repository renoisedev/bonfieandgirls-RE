package ru.bonfiemod.obf;

import java.util.Random;
import net.minecraft.class_3532;

final class qn {
   float pupilX;
   float headPitch;
   private float touchRestart;
   private long nextGlance;
   private long moodUntil;
   float lid;
   private long touchAt;
   private ql mood = ql.CALM;
   static final String[] LIVE_SMILE = new String[]{
      "mouth_live_smile_1", "mouth_live_smile_2", "mouth_live_smile_3", "mouth_live_smile_4", "mouth_live_smile_5"
   };
   private float gazeY;
   private int blinkMs;
   private final qm temper;
   private float gazeX;
   private long lastFrame;
   private long blinkBurstAt;
   private long nextBlink;
   float smile;
   float headRoll;
   private final Random random;
   static final String TIGHT = "mouth_emo_tight";
   float blink;
   float blush;
   static final String OPEN = "mouth_emo_open";
   static final String GRIN = "mouth_emo_grin";
   private qD touchPart;
   float pupilY;
   private long blinkStart = -1L;
   private boolean doubleBlink;
   private final String girlId;

   String mouth() {
      if (this.mood == ql.HAPPY && this.smile > 0.8F && this.temper.widest() >= LIVE_SMILE.length) {
         return "mouth_emo_grin";
      } else if (this.mood == ql.CALM && this.temper.calmMouth() != null) {
         return this.temper.calmMouth();
      } else if (this.smile < 0.12F) {
         return this.temper.calmMouth();
      } else {
         int var1 = class_3532.method_15340(Math.round(this.smile * LIVE_SMILE.length) - 1, 0, this.temper.widest() - 1);
         return LIVE_SMILE[var1];
      }
   }

   float lidAmount() {
      return this.lid + (1.0F - this.lid) * this.blink;
   }

   static qm temperOf(String girlId) {
      return switch (girlIdx) {
         case "bonfie" -> new qm(0.12F, 0.3F, 0.25F, null, 0.45F, 0.3F, 0.25F, 5);
         case "frenni" -> new qm(0.3F, 0.75F, 0.05F, null, 0.2F, 0.5F, 0.3F, 5);
         case "fexa" -> new qm(0.32F, 0.0F, 0.0F, "mouth_emo_tight", 0.45F, 0.25F, 0.3F, 5);
         case "chiku" -> new qm(0.05F, 0.9F, 0.1F, null, 0.3F, 0.3F, 0.4F, 3);
         case "marie" -> new qm(0.23F, 0.35F, 0.07F, null, 0.2F, 0.35F, 0.45F, 3);
         case "elora" -> new qm(0.26F, 0.62F, 0.12F, null, 0.2F, 0.46F, 0.34F, 4);
         case "lucia" -> new qm(0.24F, 0.44F, 0.04F, null, 0.22F, 0.39F, 0.39F, 3);
         case "rubie" -> new qm(0.15F, 0.65F, 0.28F, null, 0.36F, 0.35F, 0.29F, 3);
         case "goldie" -> new qm(0.08F, 0.22F, 0.12F, null, 0.52F, 0.28F, 0.2F, 3);
         case "malo" -> new qm(0.12F, 0.3F, 0.04F, null, 0.42F, 0.22F, 0.36F, 3);
         case "renamon" -> new qm(0.2F, 0.25F, 0.03F, null, 0.18F, 0.44F, 0.38F, 3);
         case "roxy" -> new qm(0.28F, 0.78F, 0.05F, null, 0.16F, 0.49F, 0.35F, 4);
         case "miko" -> new qm(0.29F, 0.68F, 0.06F, null, 0.15F, 0.54F, 0.31F, 3);
         case "nile" -> new qm(0.24F, 0.48F, 0.06F, null, 0.12F, 0.52F, 0.36F, 3);
         case "sammy" -> new qm(0.22F, 0.34F, 0.11F, null, 0.37F, 0.32F, 0.31F, 3);
         case "poppi" -> new qm(0.04F, 0.86F, 0.18F, null, 0.24F, 0.22F, 0.54F, 3);
         case "celestia" -> new qm(0.3F, 0.33F, 0.02F, null, 0.1F, 0.5F, 0.4F, 3);
         case "ballora" -> new qm(0.24F, 0.38F, 0.08F, null, 0.24F, 0.47F, 0.29F, 3);
         case "ffreddy" -> new qm(0.13F, 0.67F, 0.1F, null, 0.28F, 0.31F, 0.41F, 3);
         case "ffoxy" -> new qm(0.2F, 0.72F, 0.14F, null, 0.23F, 0.42F, 0.35F, 4);
         case "lolbit" -> new qm(0.18F, 0.81F, 0.07F, null, 0.18F, 0.37F, 0.45F, 4);
         case "tangle" -> new qm(0.12F, 0.74F, 0.2F, null, 0.26F, 0.3F, 0.44F, 3);
         case "ankha" -> new qm(0.33F, 0.42F, 0.02F, null, 0.14F, 0.55F, 0.31F, 3);
         case "vilma" -> new qm(0.31F, 0.28F, 0.03F, null, 0.25F, 0.51F, 0.24F, 3);
         case "eliza" -> new qm(0.09F, 0.79F, 0.13F, null, 0.27F, 0.29F, 0.44F, 3);
         case "enni" -> new qm(0.27F, 0.27F, 0.06F, null, 0.32F, 0.43F, 0.25F, 3);
         case "fluttershy" -> new qm(0.11F, 0.36F, 0.32F, null, 0.63F, 0.14F, 0.23F, 3);
         case "rorre" -> new qm(0.21F, 0.52F, 0.14F, null, 0.28F, 0.3F, 0.42F, 3);
         case "tsira" -> new qm(0.3F, 0.4F, 0.07F, null, 0.28F, 0.48F, 0.24F, 3);
         case "ari" -> new qm(0.28F, 0.31F, 0.04F, null, 0.08F, 0.47F, 0.45F, 3);
         case "siera" -> new qm(0.3F, 0.56F, 0.06F, null, 0.08F, 0.58F, 0.34F, 3);
         case "femmi" -> new qm(0.24F, 0.48F, 0.1F, null, 0.3F, 0.32F, 0.38F, 3);
         case "makima" -> new qm(0.32F, 0.46F, 0.02F, null, 0.08F, 0.57F, 0.35F, 3);
         case "nyx" -> new qm(0.24F, 0.18F, 0.03F, null, 0.12F, 0.28F, 0.6F, 3);
         case "skelliga" -> new qm(0.12F, 0.12F, 0.03F, null, 0.16F, 0.2F, 0.64F, 3);
         case "kaboom" -> new qm(0.02F, 0.82F, 0.13F, null, 0.2F, 0.22F, 0.58F, 4);
         default -> new qm(0.15F, 0.4F, 0.1F, null, 0.35F, 0.3F, 0.35F, 3);
      };
   }

   private static float approach(float from, float to, float dt, float tau) {
      return from + (to - from) * (1.0F - (float)Math.exp(-dt / tau));
   }

   private void pickMood(long now) {
      if (this.mood != ql.CALM) {
         this.mood = ql.CALM;
         this.moodUntil = now + 3500L + this.random.nextInt(4500);
      } else {
         float var3 = this.random.nextFloat() * (this.temper.shy() + this.temper.passion() + this.temper.happy());
         this.mood = var3 < this.temper.shy() ? ql.SHY : (var3 < this.temper.shy() + this.temper.passion() ? ql.PASSION : ql.HAPPY);
         this.moodUntil = now + 4000L + this.random.nextInt(4000);
         this.nextGlance = 0L;
      }
   }

   float touchAmount(long now) {
      if (this.touchAt < 0L) {
         return 0.0F;
      } else {
         float var3 = (float)(now - this.touchAt) / 1000.0F;
         return var3 < 0.12F
            ? this.touchRestart + (1.0F - this.touchRestart) * smooth(var3 / 0.12F)
            : (var3 < 0.5F ? 1.0F : 1.0F - smooth((var3 - 0.5F) / 2.0F));
      }
   }

   qn(String girlId, long seed) {
      this.touchAt = -1L;
      this.blinkBurstAt = -1L;
      this.touchPart = qD.NONE;
      this.girlId = girlIdx;
      this.temper = temperOf(girlIdx);
      this.random = new Random(seed);
      this.lid = this.temper.lid();
      this.smile = this.temper.smile();
      this.blush = this.temper.blush();
   }

   ql mood() {
      return this.mood;
   }

   qD touchPart() {
      return this.touchPart;
   }

   void touch(qD part, long now) {
      if (part == qD.EYE) {
         this.blinkBurstAt = now;
         this.blinkStart = -1L;
         this.nextBlink = now + 2300L;
      } else {
         this.touchRestart = this.touchAmount(now);
         this.touchAt = now;
         this.touchPart = part;
         this.blinkBurstAt = -1L;
         this.blinkStart = now;
         this.blinkMs = 360;
         this.doubleBlink = false;
         this.nextBlink = now + 2600L;
         String var4 = this.girlId;

         this.mood = switch (var4) {
            case "bonfie", "rubie", "fluttershy", "goldie", "malo", "skelliga" -> ql.SHY;
            case "fexa", "ari", "siera", "vilma", "enni", "femmi", "nyx" -> part == qD.CHEST ? ql.SHY : ql.HAPPY;
            case "frenni", "roxy", "ankha", "celestia", "makima", "nile" -> part == qD.CHEST ? ql.PASSION : ql.HAPPY;
            default -> part == qD.CHEST ? ql.SHY : ql.HAPPY;
         };
         if (part == qD.NOSE) {
            this.mood = ql.HAPPY;
         }

         this.moodUntil = now + 2500L;
         this.nextGlance = 0L;
      }
   }

   void update(long now) {
      float var3 = this.lastFrame == 0L ? 0.0F : class_3532.method_15363((float)(now - this.lastFrame) / 1000.0F, 0.0F, 0.1F);
      this.lastFrame = now;
      if (this.moodUntil == 0L) {
         this.moodUntil = now + 2500L + this.random.nextInt(4000);
      }

      if (now >= this.moodUntil) {
         this.pickMood(now);
      }

      float var4 = this.temper.lid();
      float var5 = this.temper.smile();
      float var6 = this.temper.blush();
      float var7 = 0.0F;
      float var8 = 0.0F;
      switch (this.mood) {
         case SHY:
            var4 = 0.4F;
            var5 = 0.35F;
            var6 = 1.0F;
            var7 = 7.0F;
            var8 = 4.0F;
            break;
         case PASSION:
            var4 = 0.55F;
            var5 = 0.65F;
            var6 = 0.6F;
            var7 = -3.0F;
            var8 = -5.0F;
            break;
         case HAPPY:
            var4 = 0.05F;
            var5 = 1.0F;
            var6 = Math.max(this.temper.blush(), 0.2F);
            var7 = -2.0F;
      }

      float var9 = this.touchAmount(now);
      if (var9 > 0.0F) {
         float var10 = this.touchPart == qD.LEFT_ARM ? -1.0F : (this.touchPart == qD.RIGHT_ARM ? 1.0F : (this.temper.smile() > 0.5F ? -1.0F : 1.0F));
         var4 = this.mood == ql.PASSION ? 0.5F : (this.mood == ql.SHY ? 0.38F : 0.28F);
         var5 = this.mood == ql.SHY ? 0.72F : (this.temper.calmMouth() != null ? 0.72F : 0.98F);
         var6 = this.mood == ql.SHY ? 1.0F : 0.72F;
         var7 = this.mood == ql.PASSION ? 2.0F : -5.0F;
         var8 = var10 * (5.0F + this.temper.smile() * 3.0F);
      }

      boolean var15 = this.touchAt >= 0L && now - this.touchAt < 3500L;
      float var11 = var9 > 0.0F ? 0.13F : (var15 ? 0.3F : 1.2F);
      this.lid = approach(this.lid, var4, var3, var11);
      this.smile = approach(this.smile, var5, var3, var15 ? var11 : 1.0F);
      this.blush = approach(this.blush, var6, var3, var15 ? var11 : 1.4F);
      this.headPitch = approach(this.headPitch, var7, var3, var15 ? 0.18F : 1.3F);
      this.headRoll = approach(this.headRoll, var8, var3, var15 ? 0.18F : 1.5F);
      if (now >= this.nextGlance) {
         boolean var12 = this.mood == ql.SHY ? this.random.nextFloat() < 0.8F : this.mood != ql.PASSION && this.random.nextFloat() < 0.35F;
         this.gazeX = var12 ? (this.random.nextBoolean() ? 1.0F : -1.0F) * (0.4F + this.random.nextFloat() * 0.5F) : 0.0F;
         this.gazeY = this.mood == ql.SHY ? -0.8F - this.random.nextFloat() * 0.2F : (var12 ? (this.random.nextFloat() - 0.5F) * 0.6F : 0.0F);
         this.nextGlance = now + 1800L + this.random.nextInt(2600);
      }

      this.pupilX = approach(this.pupilX, this.gazeX, var3, var9 > 0.0F ? 0.15F : 0.45F);
      this.pupilY = approach(this.pupilY, this.gazeY, var3, var9 > 0.0F ? 0.15F : 0.45F);
      if (this.nextBlink == 0L) {
         this.nextBlink = now + 1500L + this.random.nextInt(3000);
      }

      if (this.blinkStart < 0L && now >= this.nextBlink) {
         this.blinkStart = now;
         this.blinkMs = this.mood == ql.PASSION ? 900 + this.random.nextInt(300) : 520 + this.random.nextInt(220);
         this.doubleBlink = this.mood != ql.PASSION && this.random.nextFloat() < 0.18F;
         this.nextBlink = now + 3400L + this.random.nextInt(3600);
      }

      this.blink = 0.0F;
      if (this.blinkStart >= 0L) {
         float var16 = (float)(now - this.blinkStart) / this.blinkMs;
         if (var16 >= 1.0F) {
            if (this.doubleBlink) {
               this.doubleBlink = false;
               this.blinkStart = now + 90L;
               this.blinkMs = Math.max(380, this.blinkMs - 120);
            } else {
               this.blinkStart = -1L;
            }
         } else if (var16 > 0.0F) {
            this.blink = var16 < 0.4F ? smooth(var16 / 0.4F) : (var16 < 0.55F ? 1.0F : 1.0F - smooth((var16 - 0.55F) / 0.45F));
         }
      }

      if (this.blinkBurstAt >= 0L) {
         long var17 = now - this.blinkBurstAt;
         if (var17 >= 705L) {
            this.blinkBurstAt = -1L;
         } else {
            float var14 = (float)(var17 % 235L) / 150.0F;
            this.blink = var14 >= 1.0F ? 0.0F : (var14 < 0.4F ? smooth(var14 / 0.4F) : (var14 < 0.55F ? 1.0F : 1.0F - smooth((var14 - 0.55F) / 0.45F)));
         }
      }
   }

   boolean reacting() {
      return this.touchAmount(this.lastFrame) > 0.001F;
   }

   private static float smooth(float x) {
      x = class_3532.method_15363(x, 0.0F, 1.0F);
      return x * x * (3.0F - 2.0F * x);
   }
}
