package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DL implements Dv {
   public static final int PAUSE = 3;
   public static final int CROUCHING = 3;
   private GameDifficulty currentDifficulty;
   public static final int SOUND_HIT = 3;
   private static final int WORLD_RIGHT = 1130;
   public static final int SOUND_NONE = 0;
   public static final int JUMP = 0;
   public static final int CROUCH_OFF = 2;
   private static final int BAT_COLLISION_WIDTH = 58;
   public static final int BONUS = 3;
   public static final int SCROLL = 7;
   private int startingRecord;
   public static final int OBJECT_START = 10;
   public static final int BAT = 2;
   public static final int SOUND = 8;
   private final int[] objectX;
   private int velocity;
   private int score;
   public static final int SPEED = 6;
   private boolean crouching;
   public static final int SOUND_BONUS = 2;
   public static final int PAUSED = 5;
   public static final Dt RECORD_EVENT = Dt.of("record");
   public static final int CROUCH_ON = 1;
   public static final int GUITAR_SHIELD = 38;
   public static final int OBJECT_STRIDE = 4;
   private int outcome;
   private final int[] objectType = new int[7];
   private boolean guitarShield;
   private boolean menuActive;
   private final int[] objectVariant;
   public static final int SOUND_JUMP = 1;
   private int playerY;
   public static final int STATE_SIZE = 39;
   private final int[] objectY;
   public static final int MAX_OBJECTS = 7;
   private int spawnTicks;
   private static final int PLAYER_X = 154;
   private int nextObjectVariant;
   public static final int PLAYER_Y = 2;
   public static final int BARRIER = 1;
   public static final int MENU_ACTIVE = 4;
   private Dt pendingEvent;
   private boolean recordInitialized;
   private boolean paused;
   private int scroll;
   public static final int RECORD = 1;
   private int soundSerial;
   private int record;
   public static final int START = 4;
   private static final int[] OBSTACLE_VARIANTS = new int[]{0, 1, 2, 3, 4, 5};
   public static final int SOUND_SERIAL = 9;
   public static final int CRATE = 0;
   public static final int SOUND_SHIELD = 4;
   public static final int SCORE = 0;
   private int sound;

   public DL(class_5819 random) {
      this.objectX = new int[7];
      this.objectY = new int[7];
      this.objectVariant = new int[7];
      this.spawnTicks = 56;
      this.currentDifficulty = GameDifficulty.NORMAL;
      this.menuActive = true;
      Arrays.fill(this.objectX, -1);
   }

   @Override
   public int outcome() {
      return this.outcome;
   }

   private int groundClearHeight(int slot) {
      return this.objectVariant[slot] == 2 ? 78 : 72;
   }

   public int score() {
      return this.score;
   }

   private Dt takeEvent() {
      Dt var1 = this.pendingEvent;
      this.pendingEvent = null;
      return var1;
   }

   @Override
   public boolean playerMove(int code) {
      return this.playerInput(code);
   }

   private void spawn(class_5819 random, GameDifficulty difficulty) {
      if (this.hasActiveObject()) {
         this.spawnTicks = 12;
      } else {
         int var3 = this.freeSlot();
         if (var3 >= 0) {
            int var4 = random.method_43048(100);
            this.objectType[var3] = !this.guitarShield && var4 < 12 ? 3 : (var4 < 40 ? 1 : (var4 < 67 ? 2 : 0));
            this.objectY[var3] = this.objectType[var3] == 2 ? 40 + random.method_43048(61) : (this.objectType[var3] == 3 ? 48 : 0);
            this.objectVariant[var3] = this.objectType[var3] != 0 && this.objectType[var3] != 1
               ? 0
               : OBSTACLE_VARIANTS[this.nextObjectVariant++ % OBSTACLE_VARIANTS.length];
            this.objectX[var3] = 1130 + random.method_43048(100);
            int var5 = difficulty == null ? 0 : difficulty.ordinal() * 5;
            this.spawnTicks = Math.max(37, 70 - this.score / 180 - var5 + random.method_43048(20));
         }
      }
   }

   private int freeSlot() {
      for (int var1 = 0; var1 < 7; var1++) {
         if (this.objectX[var1] < 0) {
            return var1;
         }
      }

      return -1;
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
   }

   private int collisionWidth(int slot) {
      return switch (this.objectType[slot]) {
         case 0, 1 -> {
            switch (this.objectVariant[slot]) {
               case 1:
                  yield 84;
               case 2:
                  yield 110;
               default:
                  yield 70;
            }
         }
         case 2 -> 58;
         case 3 -> 34;
         default -> 0;
      };
   }

   @Override
   public String endEvent(int result) {
      return result == 2 ? "over" : null;
   }

   private boolean hasActiveObject() {
      for (int var4 : this.objectX) {
         if (var4 >= 0) {
            return true;
         }
      }

      return false;
   }

   public boolean playerInput(int code) {
      if (this.isOver()) {
         return false;
      } else if (code == 4 && this.menuActive) {
         this.menuActive = false;
         this.pendingEvent = Dt.of("start");
         return true;
      } else if (code == 3 && !this.menuActive) {
         this.paused = !this.paused;
         return true;
      } else if (this.menuActive || this.paused) {
         return false;
      } else if (code == 0 && this.playerY == 0) {
         this.velocity = 31;
         this.signal(1, null);
         return true;
      } else if (code == 1) {
         this.crouching = true;
         return true;
      } else if (code == 2) {
         this.crouching = false;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean isOver() {
      return this.outcome != 0;
   }

   private int speed() {
      byte var1 = switch (this.currentDifficulty) {
         case EASY -> 10;
         case NORMAL -> 13;
         case HARD -> 17;
      };
      return var1 + Math.min(17, this.score / 250);
   }

   public int recordImprovement() {
      return Math.max(0, this.score - this.startingRecord);
   }

   public Dt tick(GameDifficulty difficulty, class_5819 random) {
      if (!this.isOver() && !this.menuActive && !this.paused) {
         this.currentDifficulty = difficulty == null ? GameDifficulty.NORMAL : difficulty;
         this.playerY = this.playerY + this.velocity;
         this.velocity -= 3;
         if (this.playerY <= 0) {
            this.playerY = 0;
            this.velocity = 0;
         }

         int var3 = this.speed();
         this.scroll += var3;
         this.score = this.score + Math.max(1, var3 / 9);

         for (int var4 = 0; var4 < 7; var4++) {
            if (this.objectX[var4] >= 0) {
               this.objectX[var4] = this.objectX[var4] - (var3 + (this.objectType[var4] == 2 ? 11 : 0));
               if (this.objectX[var4] < -100) {
                  this.objectX[var4] = -1;
               } else {
                  if (this.objectX[var4] >= 146) {
                     this.resolveObject(var4);
                  }

                  if (this.isOver()) {
                     return this.takeEvent();
                  }
               }
            }
         }

         if (--this.spawnTicks <= 0) {
            this.spawn(random, difficulty);
         }

         return this.takeEvent();
      } else {
         return this.takeEvent();
      }
   }

   @Override
   public boolean girlToMove() {
      return false;
   }

   @Override
   public int[] board() {
      int[] var1 = new int[39];
      var1[0] = this.score;
      var1[1] = this.record;
      var1[2] = this.playerY;
      var1[3] = this.crouching ? 1 : 0;
      var1[4] = this.menuActive ? 1 : 0;
      var1[5] = this.paused ? 1 : 0;
      var1[6] = this.speed();
      var1[7] = this.scroll;
      var1[8] = this.sound;
      var1[9] = this.soundSerial;
      var1[38] = this.guitarShield ? 1 : 0;

      for (int var2 = 0; var2 < 7; var2++) {
         int var3 = objectIndex(var2);
         var1[var3] = this.objectX[var2];
         var1[var3 + 1] = this.objectType[var2];
         var1[var3 + 2] = this.objectY[var2];
         var1[var3 + 3] = this.objectVariant[var2];
      }

      return var1;
   }

   public static int objectIndex(int slot) {
      return 10 + slot * 4;
   }

   private void signal(int nextSound, Dt event) {
      this.sound = nextSound;
      this.soundSerial++;
      if (event != null) {
         this.pendingEvent = event;
      }
   }

   public static int objectVariantIndex(int slot) {
      return objectIndex(slot) + 3;
   }

   private void resolveObject(int slot) {
      int var2 = this.collisionWidth(slot);
      if (Math.abs(this.objectX[slot] - 154) <= var2) {
         if (this.objectType[slot] == 3) {
            this.score += 35;
            this.guitarShield = true;
            this.objectX[slot] = -1;
            this.signal(2, Dt.of("bonus"));
         } else {
            boolean var3 = switch (this.objectType[slot]) {
               case 0, 1 -> this.playerY >= this.groundClearHeight(slot);
               case 2 -> this.crouching || this.playerY >= 56;
               default -> true;
            };
            if (!var3) {
               if (this.guitarShield) {
                  this.guitarShield = false;
                  this.objectX[slot] = -1;
                  this.signal(4, Dt.of("bonus"));
                  return;
               }

               this.outcome = 2;
               this.signal(3, Dt.of("over"));
            }
         }
      }
   }

   public void setRecord(int saved) {
      if (!this.recordInitialized) {
         this.startingRecord = saved;
         this.recordInitialized = true;
      }

      this.record = Math.max(saved, this.score);
   }
}
