package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DS implements Dv {
   public static final int SOUND_NONE = 0;
   public static final int SELECT_CROSSBOW = 12;
   public static final int KEY_PICKUP = 8;
   private int kills;
   public static final int SELECT_BOW = 11;
   private int soundSerial;
   private int ticks;
   private int playerY;
   public static final int KILLS = 179;
   private int health;
   private final int[] enemyX;
   public static final int STRAFE_LEFT = 4;
   public static final int EXIT = 3;
   public static final int FIST = 0;
   public static final int HURT_TICKS = 182;
   private int weapons;
   public static final int TURN_LEFT = 2;
   public static final int SOUND_LEVEL = 6;
   public static final int SOUND_CROSSBOW = 11;
   public static final int MAX_ENEMIES = 8;
   private int fireTicks;
   public static final int SOUND_HURT = 2;
   public static final int TOTAL_KILLS = 180;
   public static final int SOUND_EMPTY = 9;
   public static final int STATE_SIZE = 225;
   public static final int CROSSBOW = 2;
   private int hurtTicks;
   private int outcome;
   private final int[] enemyType;
   public static final int LEVEL = 178;
   public static final int KEYS = 177;
   public static final int PLAYER_WEAPON = 175;
   public static final int SOUND_SPIDER_DEATH = 23;
   public static final int FIRE = 6;
   public static final int REPEATER = 3;
   public static final int ENEMY_STRIDE = 5;
   public static final int SOUND_ENDERMAN_DEATH = 24;
   public static final int PLAYER_X = 169;
   private int armor;
   public static final int STRAFE_RIGHT = 5;
   public static final int NEXT_WEAPON = 7;
   public static final int TOTAL_LEVELS = 3;
   public static final int MEDKIT_PICKUP = 5;
   private int totalKills;
   private int ammo;
   private static final int[][][] SPAWNS = new int[][][]{
      {{4, 1, 1}, {3, 3, 2}, {2, 5, 0}, {8, 5, 1}, {5, 9, 3}, {11, 7, 2}},
      {{3, 1, 2}, {4, 3, 0}, {2, 5, 3}, {8, 7, 1}, {10, 9, 4}, {5, 9, 2}},
      {{5, 1, 5}, {3, 3, 4}, {7, 3, 2}, {2, 5, 0}, {10, 5, 3}, {5, 7, 5}, {9, 9, 4}}
   };
   public static final int DOOR = 2;
   private int angle;
   private int keys;
   public static final int AMMO_PICKUP = 4;
   public static final int SPIDER = 3;
   public static final int ENEMY_START = 185;
   public static final int BLAZE = 4;
   private int weapon;
   public static final int FLOOR = 0;
   public static final int SELECT_REPEATER = 13;
   public static final int SIDE = 13;
   private Dt pendingEvent;
   public static final int PIGLIN = 5;
   public static final int SOUND_CREEPER_DEATH = 20;
   public static final int SOUND_KILL = 3;
   public static final int BACKWARD = 1;
   public static final int TURN_RIGHT = 3;
   public static final int SOUND_PICKUP = 4;
   private final int[] enemyY;
   public static final int SELECT_ENDER = 15;
   public static final int WEAPON_PICKUP = 7;
   private final int[] enemyAttackTicks;
   private int sound;
   public static final int SOUND_ZOMBIE_DEATH = 21;
   public static final int SOUND_DEATH = 8;
   public static final int SOUND_SHOOT = 1;
   public static final int SOUND_FIST = 10;
   public static final int BOW = 1;
   public static final int ARMOR_PICKUP = 6;
   private int playerX;
   public static final int FIRE_TICKS = 181;
   public static final int SOUND_ENDER = 14;
   public static final int PLAYER_ANGLE = 171;
   public static final int WALL = 1;
   public static final int SOUND_DOOR = 5;
   public static final int PLAYER_Y = 170;
   public static final int SKELETON = 2;
   private int level;
   public static final int CREEPER = 0;
   public static final int SOUND = 183;
   public static final int SOUND_SKELETON_DEATH = 22;
   public static final int PLAYER_HEALTH = 172;
   private static final String[][] MAPS = new String[][]{
      {
            "#############",
            "#P....a.....#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#..w........#",
            "#.#########.#",
            "#k..D......E#",
            "#############"
      },
      {
            "#############",
            "#P..r.......#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#k..D.....wE#",
            "#############"
      },
      {
            "#############",
            "#P..........#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#....h......#",
            "#.#########.#",
            "#...........#",
            "#.#########.#",
            "#....w......#",
            "#.#########.#",
            "#k..D...w..E#",
            "#############"
      }
   };
   public static final int PREVIOUS_WEAPON = 8;
   public static final int SOUND_SERIAL = 184;
   public static final int ZOMBIE = 1;
   public static final int WEAPON_COUNT = 6;
   public static final int ENDER = 5;
   public static final int SOUND_REPEATER = 12;
   public static final int SOUND_PIGLIN_DEATH = 25;
   public static final int ENDERMAN = 4;
   private final int[] enemyHealth;
   public static final int PLAYER_ARMOR = 173;
   public static final int PLAYER_WEAPONS = 176;
   public static final int SOUND_BOW = 1;
   private int fireCooldown;
   public static final int FORWARD = 0;
   public static final int SELECT_BLAZE = 14;
   public static final int SOUND_WIN = 7;
   public static final int SELECT_FIST = 10;
   private final int[] terrain = new int[169];
   public static final int PLAYER_AMMO = 174;
   public static final int CELLS = 169;
   public static final int SOUND_BLAZE = 13;

   private void finishLevel() {
      if (this.level >= 3) {
         this.outcome = 1;
         this.signal(7, null);
      } else {
         this.loadLevel(this.level + 1, false);
         this.signal(6, Dt.of("door"));
      }
   }

   private Dt takeEvent() {
      Dt var1 = this.pendingEvent;
      this.pendingEvent = null;
      return var1;
   }

   public Dt tick(GameDifficulty difficulty, class_5819 random) {
      if (this.isOver()) {
         return this.takeEvent();
      } else {
         this.ticks++;
         if (this.fireCooldown > 0) {
            this.fireCooldown--;
         }

         if (this.fireTicks > 0) {
            this.fireTicks--;
         }

         if (this.hurtTicks > 0) {
            this.hurtTicks--;
         }

         for (int var3 = 0; var3 < 8; var3++) {
            if (this.enemyHealth[var3] > 0) {
               if (this.enemyAttackTicks[var3] > 0) {
                  this.enemyAttackTicks[var3]--;
               }

               this.tickEnemy(var3, difficulty);
               if (this.isOver()) {
                  break;
               }
            }
         }

         return this.takeEvent();
      }
   }

   private void signal(int sound, Dt event) {
      this.sound = soundx;
      this.soundSerial++;
      if (event != null) {
         this.pendingEvent = event;
      }
   }

   private static double angleDifference(double first, double second) {
      return (first - second + 540.0) % 360.0 - 180.0;
   }

   private void damagePlayer(int incoming) {
      int var2 = Math.min(this.armor, (incoming + 1) / 2);
      this.armor -= var2;
      this.health -= incoming - var2;
      this.hurtTicks = 10;
      if (this.health <= 0) {
         this.health = 0;
         this.outcome = 2;
         this.signal(8, null);
      } else {
         this.signal(2, Dt.of("hit"));
      }
   }

   private static double weaponRange(int weapon) {
      return switch (weaponx) {
         case 0 -> 1.25;
         case 1 -> 10.0;
         case 2 -> 12.0;
         case 3 -> 7.0;
         case 4 -> 8.5;
         case 5 -> 14.0;
         default -> 0.0;
      };
   }

   private void tickEnemy(int slot, GameDifficulty difficulty) {
      double var3 = distance(this.playerX, this.playerY, this.enemyX[slot], this.enemyY[slot]);
      int var5 = Math.max(14, 32 - (difficulty == null ? 0 : difficulty.ordinal() * 5));
      boolean var6 = this.enemyType[slot] == 2 || this.enemyType[slot] == 5;
      int var7 = var6 ? 520 : 125;
      if (var3 < var7 && this.enemyAttackTicks[slot] == 0 && this.hasLineOfSight(this.enemyX[slot], this.enemyY[slot])) {
         this.enemyAttackTicks[slot] = var5;
         this.damagePlayer(enemyDamage(this.enemyType[slot]));
      } else {
         if (var3 < 720.0 && this.ticks % (this.enemyType[slot] == 4 ? 2 : 3) == 0) {
            this.moveEnemyToward(slot, this.enemyType[slot] == 4 ? 13 : 8);
         }
      }
   }

   private static int enemyHealth(int type) {
      return switch (type) {
         case 0 -> 38;
         case 1 -> 48;
         case 2 -> 34;
         case 3 -> 42;
         case 4 -> 86;
         case 5 -> 62;
         default -> 40;
      };
   }

   private static int enemyDamage(int type) {
      return switch (type) {
         case 0 -> 24;
         case 1 -> 11;
         case 2 -> 13;
         case 3 -> 9;
         case 4 -> 18;
         case 5 -> 16;
         default -> 10;
      };
   }

   private void collectPickup() {
      int var1 = cellFor(this.playerX, this.playerY);
      if (var1 >= 0) {
         switch (this.terrain[var1]) {
            case 4:
               this.ammo = Math.min(200, this.ammo + 16);
               this.terrain[var1] = 0;
               this.signal(4, Dt.of("pickup"));
               break;
            case 5:
               this.health = Math.min(100, this.health + 25);
               this.terrain[var1] = 0;
               this.signal(4, Dt.of("pickup"));
               break;
            case 6:
               this.armor = Math.min(100, this.armor + 30);
               this.terrain[var1] = 0;
               this.signal(4, Dt.of("pickup"));
               break;
            case 7:
               int var2 = this.nextLockedWeapon();
               if (var2 >= 0) {
                  this.weapons |= 1 << var2;
                  this.weapon = var2;
               }

               this.terrain[var1] = 0;
               this.signal(4, Dt.of("pickup"));
               break;
            case 8:
               this.keys++;
               this.terrain[var1] = 0;
               this.signal(4, Dt.of("pickup"));
         }
      }
   }

   private int nextLockedWeapon() {
      for (int var1 = 2; var1 < 6; var1++) {
         if ((this.weapons & 1 << var1) == 0) {
            return var1;
         }
      }

      return -1;
   }

   private boolean turn(int delta) {
      this.angle = normalize(this.angle + delta);
      return true;
   }

   private static int normalize(int angle) {
      return Math.floorMod(anglex, 360);
   }

   private static int weaponSound(int weapon) {
      return switch (weaponx) {
         case 0 -> 10;
         default -> 1;
         case 2 -> 11;
         case 3 -> 12;
         case 4 -> 13;
         case 5 -> 14;
      };
   }

   private static int at(int x, int y) {
      return y * 13 + x;
   }

   private boolean hasLineOfSight(int targetX, int targetY) {
      double var3 = distance(this.playerX, this.playerY, targetX, targetY);
      int var5 = Math.max(1, (int)var3 / 12);

      for (int var6 = 1; var6 < var5; var6++) {
         int var7 = this.playerX + (targetX - this.playerX) * var6 / var5;
         int var8 = this.playerY + (targetY - this.playerY) * var6 / var5;
         int var9 = cellFor(var7, var8);
         if (var9 < 0 || this.terrain[var9] == 1 || this.terrain[var9] == 2) {
            return false;
         }
      }

      return true;
   }

   private boolean moveByAngle(int moveAngle, int amount) {
      double var3 = Math.toRadians(moveAngle);
      int var5 = this.playerX + (int)Math.round(Math.cos(var3) * amount);
      int var6 = this.playerY + (int)Math.round(Math.sin(var3) * amount);
      if (!this.canStand(var5, var6)) {
         return false;
      } else {
         this.playerX = var5;
         this.playerY = var6;
         this.collectPickup();
         if (this.terrain[cellFor(this.playerX, this.playerY)] == 3) {
            this.finishLevel();
         }

         return true;
      }
   }

   @Override
   public boolean girlToMove() {
      return false;
   }

   @Override
   public boolean playerMove(int code) {
      return this.playerInput(code);
   }

   @Override
   public boolean isOver() {
      return this.outcome != 0;
   }

   private void moveEnemyToward(int slot, int speed) {
      double var3 = Math.max(1.0, distance(this.playerX, this.playerY, this.enemyX[slot], this.enemyY[slot]));
      int var5 = this.enemyX[slot] + (int)Math.round((this.playerX - this.enemyX[slot]) / var3 * speed);
      int var6 = this.enemyY[slot] + (int)Math.round((this.playerY - this.enemyY[slot]) / var3 * speed);
      int var7 = cellFor(var5, var6);
      if (var7 >= 0 && this.terrain[var7] != 1 && this.terrain[var7] != 2) {
         this.enemyX[slot] = var5;
         this.enemyY[slot] = var6;
      }
   }

   private int nearestTarget() {
      int var1 = -1;
      double var2 = Double.MAX_VALUE;
      double var4 = this.weapon == 0 ? 18.0 : (this.weapon == 2 ? 9.0 : (this.weapon == 5 ? 14.0 : 7.0));

      for (int var6 = 0; var6 < 8; var6++) {
         if (this.enemyHealth[var6] > 0) {
            double var7 = distance(this.playerX, this.playerY, this.enemyX[var6], this.enemyY[var6]) / 100.0;
            if (!(var7 > weaponRange(this.weapon))) {
               double var9 = Math.toDegrees(Math.atan2(this.enemyY[var6] - this.playerY, this.enemyX[var6] - this.playerX));
               if (!(Math.abs(angleDifference(var9, this.angle)) > var4) && this.hasLineOfSight(this.enemyX[var6], this.enemyY[var6]) && var7 < var2) {
                  var2 = var7;
                  var1 = var6;
               }
            }
         }
      }

      return var1;
   }

   private boolean canStand(int x, int y) {
      int var3 = cellFor(x, y);
      if (var3 < 0) {
         return false;
      } else if (this.terrain[var3] == 2) {
         if (this.keys <= 0) {
            return false;
         } else {
            this.terrain[var3] = 0;
            this.keys--;
            this.signal(5, Dt.of("door"));
            return false;
         }
      } else if (this.terrain[var3] == 1) {
         return false;
      } else {
         for (int var4 = 0; var4 < 8; var4++) {
            if (this.enemyHealth[var4] > 0 && distance(x, y, this.enemyX[var4], this.enemyY[var4]) < 48.0) {
               return false;
            }
         }

         return true;
      }
   }

   public DS(class_5819 random) {
      this.enemyX = new int[8];
      this.enemyY = new int[8];
      this.enemyType = new int[8];
      this.enemyHealth = new int[8];
      this.enemyAttackTicks = new int[8];
      this.loadLevel(1, true);
   }

   private static double distance(int firstX, int firstY, int secondX, int secondY) {
      return Math.hypot(secondX - firstX, secondY - firstY);
   }

   public static int enemyIndex(int slot) {
      return 185 + slot * 5;
   }

   @Override
   public int[] board() {
      int[] var1 = new int[225];
      System.arraycopy(this.terrain, 0, var1, 0, 169);
      var1[169] = this.playerX;
      var1[170] = this.playerY;
      var1[171] = this.angle;
      var1[172] = this.health;
      var1[173] = this.armor;
      var1[174] = this.ammo;
      var1[175] = this.weapon;
      var1[176] = this.weapons;
      var1[177] = this.keys;
      var1[178] = this.level;
      var1[179] = this.kills;
      var1[180] = this.totalKills;
      var1[181] = this.fireTicks;
      var1[182] = this.hurtTicks;
      var1[183] = this.sound;
      var1[184] = this.soundSerial;

      for (int var2 = 0; var2 < 8; var2++) {
         int var3 = enemyIndex(var2);
         var1[var3] = this.enemyHealth[var2] > 0 ? this.enemyX[var2] : -1;
         var1[var3 + 1] = this.enemyY[var2];
         var1[var3 + 2] = this.enemyType[var2];
         var1[var3 + 3] = this.enemyHealth[var2];
         var1[var3 + 4] = this.enemyAttackTicks[var2];
      }

      return var1;
   }

   private static int weaponDamage(int weapon) {
      return switch (weaponx) {
         case 0 -> 12;
         case 1 -> 22;
         case 2 -> 46;
         case 3 -> 16;
         case 4 -> 66;
         case 5 -> 110;
         default -> 0;
      };
   }

   private static int cellFor(int x, int y) {
      int var2 = x / 100;
      int var3 = y / 100;
      return var2 >= 0 && var2 < 13 && var3 >= 0 && var3 < 13 ? at(var2, var3) : -1;
   }

   private static int ammoCost(int weapon) {
      return switch (weaponx) {
         case 0 -> 0;
         default -> 1;
         case 2 -> 2;
         case 4 -> 4;
         case 5 -> 8;
      };
   }

   private boolean cycleWeapon(int direction) {
      for (int var2 = 1; var2 < 6; var2++) {
         int var3 = Math.floorMod(this.weapon + direction * var2, 6);
         if ((this.weapons & 1 << var3) != 0) {
            this.weapon = var3;
            return true;
         }
      }

      return false;
   }

   private boolean selectWeapon(int candidate) {
      if (candidate >= 0 && candidate < 6 && (this.weapons & 1 << candidate) != 0) {
         this.weapon = candidate;
         return true;
      } else {
         return false;
      }
   }

   private static int enemyDeathSound(int enemy) {
      return switch (enemy) {
         case 0 -> 20;
         default -> 21;
         case 2 -> 22;
         case 3 -> 23;
         case 4 -> 24;
         case 5 -> 25;
      };
   }

   public boolean playerInput(int code) {
      if (this.isOver()) {
         return false;
      } else {
         return switch (code) {
            case 0 -> this.moveByAngle(this.angle, 28);
            case 1 -> this.moveByAngle(this.angle, -28);
            case 2 -> this.turn(-12);
            case 3 -> this.turn(12);
            case 4 -> this.moveByAngle(this.angle - 90, 24);
            case 5 -> this.moveByAngle(this.angle + 90, 24);
            case 6 -> this.fire();
            case 7 -> this.cycleWeapon(1);
            case 8 -> this.cycleWeapon(-1);
            default -> false;
            case 10, 11, 12, 13, 14, 15 -> this.selectWeapon(code - 10);
         };
      }
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
   }

   private void damageEnemy(int slot, int damage) {
      this.enemyHealth[slot] = this.enemyHealth[slot] - damage;
      if (this.enemyHealth[slot] <= 0) {
         this.enemyHealth[slot] = 0;
         this.kills++;
         this.signal(enemyDeathSound(this.enemyType[slot]), Dt.of("kill"));
      }
   }

   @Override
   public int outcome() {
      return this.outcome;
   }

   private void splashEnemy(int primary, int damage) {
      for (int var3 = 0; var3 < 8; var3++) {
         if (var3 != primary
            && this.enemyHealth[var3] > 0
            && distance(this.enemyX[var3], this.enemyY[var3], this.enemyX[primary], this.enemyY[primary]) < 145.0) {
            this.damageEnemy(var3, damage);
         }
      }
   }

   private boolean fire() {
      if (this.fireCooldown > 0) {
         return false;
      } else {
         int var1 = ammoCost(this.weapon);
         if (var1 > this.ammo) {
            this.signal(9, null);
            this.fireCooldown = 4;
            return true;
         } else {
            this.ammo -= var1;
            this.fireCooldown = this.weapon == 3 ? 3 : (this.weapon == 0 ? 7 : 9);
            this.fireTicks = 5;
            this.signal(weaponSound(this.weapon), null);
            int var2 = this.nearestTarget();
            if (var2 < 0) {
               return true;
            } else {
               int var3 = weaponDamage(this.weapon);
               this.damageEnemy(var2, var3);
               if (this.weapon == 5) {
                  this.splashEnemy(var2, var3 / 2);
               }

               return true;
            }
         }
      }
   }

   private void loadLevel(int newLevel, boolean first) {
      this.level = newLevel;
      Arrays.fill(this.terrain, 0);
      Arrays.fill(this.enemyHealth, 0);
      String[] var3 = MAPS[newLevel - 1];

      for (int var4 = 0; var4 < 13; var4++) {
         for (int var5 = 0; var5 < 13; var5++) {
            char var6 = var3[var4].charAt(var5);
            int var7 = at(var5, var4);

            this.terrain[var7] = switch (var6) {
               case '#' -> 1;
               case 'D' -> 2;
               case 'E' -> 3;
               case 'a' -> 4;
               case 'h' -> 5;
               case 'k' -> 8;
               case 'r' -> 6;
               case 'w' -> 7;
               default -> 0;
            };
            if (var6 == 'P') {
               this.playerX = var5 * 100 + 50;
               this.playerY = var4 * 100 + 50;
            }
         }
      }

      for (int var8 = 0; var8 < SPAWNS[newLevel - 1].length; var8++) {
         int[] var10 = SPAWNS[newLevel - 1][var8];
         this.enemyX[var8] = var10[0] * 100 + 50;
         this.enemyY[var8] = var10[1] * 100 + 50;
         this.enemyType[var8] = var10[2];
         this.enemyHealth[var8] = enemyHealth(var10[2]);
         this.enemyAttackTicks[var8] = 16 + var8 * 3;
      }

      if (first) {
         this.angle = 0;
         this.health = 100;
         this.armor = 0;
         this.ammo = 48;
         this.weapon = 1;
         this.weapons = 3;
         this.keys = 0;
         this.kills = 0;
         this.totalKills = 0;

         for (int[][] var13 : SPAWNS) {
            this.totalKills += var13.length;
         }
      } else {
         this.health = Math.min(100, this.health + 20);
         this.ammo = Math.min(200, this.ammo + 18);
         this.keys = 0;
      }
   }
}
