package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DH implements Dv {
   public static final int BRICK = 1;
   private int intermission;
   public static final int STATE_SIZE = 209;
   public static final int MAX_ENEMIES = 4;
   private int playerBullet;
   public static final int CELLS = 169;
   private int playerBulletDir;
   private static final int[] BONUS_CELLS = new int[]{at(2, 8), at(4, 5), at(6, 7), at(8, 5), at(10, 8)};
   private int outcome;
   public static final int BUSH = 4;
   public static final int GROUND = 0;
   private boolean fireRequested;
   public static final int RIGHT = 1;
   public static final int BASE_SHIELD_REMAINING = 207;
   public static final int PLAYER_BULLET = 171;
   public static final int STOP = 5;
   public static final int BONUS_POS = 205;
   private int ticks;
   private int playerFireCooldown;
   public static final int WATER = 3;
   private int playerLives;
   public static final int STEEL_BASE_BONUS = 0;
   private final int[] enemyDir;
   public static final int PLAYER_DIR = 170;
   public static final int WAVES_IN_LEVEL = 178;
   private int level;
   private int spawnDelay;
   private final int[] enemyBullet;
   public static final int START = 6;
   public static final int UP = 0;
   public static final int PLAYER_POS = 169;
   public static final int ENEMY_START = 185;
   private static final int PLAYER_MOVE_TICKS = 6;
   public static final int BONUS_TYPE = 206;
   private final int[] enemyBulletDir;
   public static final int NO_BONUS = -1;
   private static final int MAX_HIT_POINTS = 3;
   private int wave;
   public static final int REPAIR_BONUS = 1;
   public static final int ENEMY_STRIDE = 5;
   private static final int ENEMY_MOVE_TICKS = 12;
   private int bonusTicks;
   private static final int PLAYER_SPAWN = at(6, 9);
   public static final int PLAYER_SHIELD_REMAINING = 208;
   private final int[] terrain = new int[169];
   private static final int BASE_SHIELD_TICKS = 400;
   public static final int LEVEL = 176;
   private int playerDir;
   private static final int PLAYER_HOME = at(6, 11);
   public static final int PLAYER_LIVES = 173;
   public static final int PLAYER_BASE = 174;
   public static final int FIRE = 4;
   private static final int BONUS_LIFETIME_TICKS = 300;
   private int playerInvulnerable;
   private static final int[] SPAWN_COLUMNS = new int[]{2, 10};
   public static final int RECORD = 183;
   public static final int WAVE = 177;
   private int baseShieldTicks;
   private int spawned;
   private int bonusType;
   private static final int[] BASE_GUARD = new int[]{at(5, 10), at(6, 10), at(7, 10), at(5, 11), at(7, 11)};
   private final boolean[] enemyPink;
   private int score;
   private final int[] baseGuardBeforeShield;
   public static final int LEVELS_TOTAL = 180;
   private static final int BULLET_STEP_TICKS = 3;
   public static final int ENEMY_BASE = 175;
   public static final int STEEL = 2;
   private int playerPos;
   private static final int ENEMY_HOME = at(6, 1);
   private static final int START_SHIELD_TICKS = 60;
   private boolean introActive;
   public static final int SCORE = 182;
   private int record;
   public static final int PLAYER_BULLET_DIR = 172;
   public static final int DOWN = 2;
   private static final int[] ENEMY_BASE_GUARD = new int[]{at(5, 1), at(7, 1), at(5, 2), at(6, 2), at(7, 2)};
   public static final int INTRO_ACTIVE = 184;
   public static final int LEFT = 3;
   public static final int SIDE = 13;
   private static final int HIT_SHIELD_TICKS = 40;
   private int bonusPos;
   private static final int[] WAVES_BY_LEVEL = new int[]{2, 2, 3, 3, 3, 4, 4, 5, 5, 6};
   public static final int SPAWNED = 179;
   public static final int ENEMY_COUNT = 181;
   public static final int INTRO_TICKS = 88;
   private int playerMoveDir;
   private final int[] enemyPos = new int[4];
   private static final int TOTAL_LEVELS = 10;

   @Override
   public int outcome() {
      return this.outcome;
   }

   private String moveEnemy(int slot, int direction, class_5819 random) {
      int var4 = next(this.enemyPos[slot], direction);
      if (!this.canEnter(var4, slot)) {
         return null;
      } else {
         this.enemyPos[slot] = var4;
         if (this.playerBullet == var4) {
            this.playerBullet = -1;
            boolean var5 = this.removeEnemy(slot);
            this.score += var5 ? 500 : 100;
            this.spawnBonus(random, var5);
            return "hit";
         } else {
            return "move";
         }
      }
   }

   private int tanksPerWave() {
      return Math.min(10, this.level + this.wave - 1);
   }

   @Override
   public boolean girlToMove() {
      return false;
   }

   private String manageWaves(class_5819 random) {
      if (this.spawned >= this.tanksPerWave() && this.activeEnemies() == 0) {
         if (this.intermission < 0) {
            this.intermission = 28;
         } else if (--this.intermission <= 0) {
            if (++this.wave > this.wavesInLevel()) {
               if (++this.level > 10) {
                  this.outcome = 1;
                  return "victory";
               }

               this.startLevel();
            } else {
               this.prepareWave();
            }

            this.spawnDelay = 0;
            this.spawnEnemy(random);
            return "move";
         }

         return null;
      } else if (this.spawned >= this.tanksPerWave() || this.activeEnemies() >= 4) {
         return null;
      } else if (--this.spawnDelay > 0) {
         return null;
      } else {
         this.spawnDelay = 14;
         return this.spawnEnemy(random) ? "move" : null;
      }
   }

   private boolean brickAhead(int position, int direction) {
      int var3 = next(position, direction);
      return var3 >= 0 && this.terrain[var3] == 1;
   }

   private void layoutSteelLanes() {
      this.steelColumn(3, 2, 3, 5, 7, 9);
      this.steelColumn(9, 2, 3, 5, 7, 9);
      this.brickRow(4, 2, 6, 10);
      this.brickRow(8, 2, 6, 10);
      this.waterColumn(6, 3, 5, 7, 9);
      this.bushRow(6, 4, 5);
      this.bushRow(6, 7, 8);
   }

   private void lineColumn(int x, int tile, int... cells) {
      for (int var7 : cells) {
         this.put(x, var7, tile);
      }
   }

   private static int next(int cell, int direction) {
      int var2 = column(cell);
      int var3 = row(cell);

      return switch (direction) {
         case 0 -> var3 == 0 ? -1 : at(var2, var3 - 1);
         case 1 -> var2 == 12 ? -1 : at(var2 + 1, var3);
         case 2 -> var3 == 12 ? -1 : at(var2, var3 + 1);
         case 3 -> var2 == 0 ? -1 : at(var2 - 1, var3);
         default -> -1;
      };
   }

   public DH(class_5819 random) {
      this.enemyDir = new int[4];
      this.enemyBullet = new int[4];
      this.enemyBulletDir = new int[4];
      this.enemyPink = new boolean[4];
      this.baseGuardBeforeShield = new int[BASE_GUARD.length];
      this.playerPos = PLAYER_SPAWN;
      this.playerDir = 0;
      this.playerBullet = -1;
      this.playerBulletDir = 0;
      this.playerLives = 3;
      this.playerMoveDir = -1;
      this.bonusPos = -1;
      this.bonusType = -1;
      this.level = 1;
      this.wave = 1;
      this.spawnDelay = 8;
      this.intermission = -1;
      this.introActive = true;
      Arrays.fill(this.enemyPos, -1);
      Arrays.fill(this.enemyBullet, -1);
      this.startLevel();
   }

   private void startLevel() {
      this.wave = 1;
      this.buildArena(this.level);
      this.playerPos = PLAYER_SPAWN;
      this.playerDir = 0;
      this.playerBullet = -1;
      this.playerFireCooldown = 0;
      this.playerInvulnerable = 60;
      this.bonusPos = -1;
      this.bonusType = -1;
      this.bonusTicks = 0;
      this.baseShieldTicks = 0;
      Arrays.fill(this.enemyPos, -1);
      Arrays.fill(this.enemyBullet, -1);
      Arrays.fill(this.enemyPink, false);
      this.prepareWave();
   }

   private String advanceEnemyBullet(int slot) {
      if (this.enemyPos[slot] >= 0 && this.enemyBullet[slot] >= 0) {
         int var2 = next(this.enemyBullet[slot], this.enemyBulletDir[slot]);
         if (var2 < 0) {
            this.enemyBullet[slot] = -1;
            return null;
         } else if (var2 == PLAYER_HOME) {
            this.enemyBullet[slot] = -1;
            this.outcome = 2;
            return "hit";
         } else if (var2 == this.playerPos && this.playerInvulnerable == 0) {
            this.enemyBullet[slot] = -1;
            this.damagePlayer();
            return "hit";
         } else {
            int var3 = this.terrain[var2];
            if (var3 == 1) {
               this.terrain[var2] = 0;
               this.enemyBullet[slot] = -1;
               return "brick";
            } else if (var3 == 2) {
               this.enemyBullet[slot] = -1;
               return "blocked";
            } else {
               this.enemyBullet[slot] = var2;
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private void addArenaCover(int round) {
      switch ((round - 1) % 3) {
         case 0:
            this.brickRow(5, 1, 3, 9, 11);
            this.brickRow(7, 1, 3, 9, 11);
            break;
         case 1:
            this.brickRow(5, 3, 4, 8, 9);
            this.brickRow(7, 3, 4, 8, 9);
            break;
         case 2:
            this.brickColumn(4, 3, 4, 8, 9);
            this.brickColumn(8, 3, 4, 8, 9);
      }
   }

   private static int at(int x, int y) {
      return y * 13 + x;
   }

   private void tickBonuses() {
      if (this.bonusTicks > 0 && --this.bonusTicks == 0) {
         this.bonusPos = -1;
         this.bonusType = -1;
      }

      if (this.baseShieldTicks > 0 && --this.baseShieldTicks == 0) {
         this.restoreBaseGuard();
      }
   }

   private int wavesInLevel() {
      return WAVES_BY_LEVEL[Math.min(this.level - 1, WAVES_BY_LEVEL.length - 1)];
   }

   private void layoutOpenFlanks() {
      this.brickColumn(4, 2, 3, 5, 7, 9);
      this.brickColumn(8, 2, 3, 5, 7, 9);
      this.steelRow(4, 5, 6, 7);
      this.steelRow(8, 5, 6, 7);
      this.waterRow(6, 2, 3, 9, 10);
      this.bushRow(6, 4, 5);
      this.bushRow(6, 7, 8);
   }

   private int enemyBulletAt(int position) {
      for (int var2 = 0; var2 < 4; var2++) {
         if (this.enemyBullet[var2] == position) {
            return var2;
         }
      }

      return -1;
   }

   private boolean removeEnemy(int slot) {
      boolean var2 = this.enemyPink[slot];
      this.enemyPos[slot] = -1;
      this.enemyBullet[slot] = -1;
      this.enemyPink[slot] = false;
      return var2;
   }

   private void spawnBonus(class_5819 random, boolean guaranteed) {
      if (this.bonusPos < 0 && (guaranteed || !(random.method_43057() >= 0.55F))) {
         int var3 = random.method_43048(BONUS_CELLS.length);

         for (int var4 = 0; var4 < BONUS_CELLS.length; var4++) {
            int var5 = BONUS_CELLS[(var3 + var4) % BONUS_CELLS.length];
            if (this.terrain[var5] == 0 && var5 != this.playerPos && this.enemyAt(var5) < 0) {
               this.bonusPos = var5;
               this.bonusType = random.method_43056() ? 0 : 1;
               this.bonusTicks = 300;
               return;
            }
         }
      }
   }

   private void put(int x, int y, int tile) {
      if (x >= 0 && x < 13 && y >= 0 && y < 13) {
         int var4 = at(x, y);
         if (var4 != PLAYER_HOME && var4 != PLAYER_SPAWN) {
            this.terrain[var4] = tile;
         }
      }
   }

   private void layoutFortress() {
      this.brickRow(3, 2, 6, 10);
      this.brickRow(9, 2, 4, 8, 10);
      this.brickColumn(3, 4, 6, 8);
      this.brickColumn(9, 4, 6, 8);
      this.steelRow(6, 4, 5, 7, 8);
      this.bushRow(5, 5, 7);
      this.bushRow(7, 5, 7);
   }

   private void buildArena(int round) {
      Arrays.fill(this.terrain, 0);

      for (int var2 = 0; var2 < 13; var2++) {
         if (var2 != 2 && var2 != 10) {
            this.put(var2, 0, 2);
         }

         if (var2 != 6) {
            this.put(var2, 12, 2);
         }
      }

      switch ((round - 1) % 10) {
         case 0:
            this.layoutCrossroads();
            break;
         case 1:
            this.layoutTwinCanals();
            break;
         case 2:
            this.layoutBrickMaze();
            break;
         case 3:
            this.layoutRiverBends();
            break;
         case 4:
            this.layoutFortress();
            break;
         case 5:
            this.layoutZigzags();
            break;
         case 6:
            this.layoutOpenFlanks();
            break;
         case 7:
            this.layoutCentralLake();
            break;
         case 8:
            this.layoutSteelLanes();
            break;
         case 9:
            this.layoutFinalRing();
      }

      this.addArenaCover(round);
      this.protectBases();
      this.terrain[PLAYER_SPAWN] = 0;

      for (int var5 : SPAWN_COLUMNS) {
         this.terrain[at(var5, 1)] = 0;
      }
   }

   private int enemyAt(int position) {
      for (int var2 = 0; var2 < 4; var2++) {
         if (this.enemyPos[var2] == position) {
            return var2;
         }
      }

      return -1;
   }

   private static int column(int cell) {
      return cell % 13;
   }

   private int emptyEnemySlot() {
      for (int var1 = 0; var1 < 4; var1++) {
         if (this.enemyPos[var1] < 0) {
            return var1;
         }
      }

      return -1;
   }

   private void collectBonus() {
      if (this.playerPos == this.bonusPos) {
         if (this.bonusType == 0) {
            this.reinforceBase();
         } else if (this.bonusType == 1) {
            this.playerLives = Math.min(3, this.playerLives + 1);
         }

         this.bonusPos = -1;
         this.bonusType = -1;
         this.bonusTicks = 0;
      }
   }

   private void damagePlayer() {
      if (--this.playerLives <= 0) {
         this.outcome = 2;
      } else {
         this.playerInvulnerable = 40;
      }
   }

   private void reinforceBase() {
      if (this.baseShieldTicks == 0) {
         for (int var1 = 0; var1 < BASE_GUARD.length; var1++) {
            this.baseGuardBeforeShield[var1] = this.terrain[BASE_GUARD[var1]];
            this.terrain[BASE_GUARD[var1]] = 2;
         }
      }

      this.baseShieldTicks = 400;
   }

   private String moveEnemy(int slot, GameDifficulty difficulty, class_5819 random) {
      if (this.enemyPos[slot] < 0) {
         return null;
      } else {
         int var4 = shotDirection(this.enemyPos[slot], PLAYER_HOME);

         float var5 = switch (difficulty) {
            case EASY -> 0.42F;
            case NORMAL -> 0.68F;
            case HARD -> 0.88F;
         };
         if (this.enemyBullet[slot] < 0 && var4 >= 0 && this.clearShot(this.enemyPos[slot], var4, PLAYER_HOME) && random.method_43057() < var5) {
            this.enemyDir[slot] = var4;
            this.enemyBullet[slot] = this.enemyPos[slot];
            this.enemyBulletDir[slot] = var4;
            return "fire";
         } else {
            int var6 = this.chooseEnemyDirection(slot, difficulty, random);
            this.enemyDir[slot] = var6;
            String var7 = this.moveEnemy(slot, var6, random);
            if (var7 != null) {
               return var7;
            } else if (this.enemyBullet[slot] < 0 && this.brickAhead(this.enemyPos[slot], var6)) {
               this.enemyBullet[slot] = this.enemyPos[slot];
               this.enemyBulletDir[slot] = var6;
               return "brick";
            } else {
               return null;
            }
         }
      }
   }

   @Override
   public String endEvent(int result) {
      return result == 1 ? "victory" : (result == 2 ? "defeat" : null);
   }

   private void prepareWave() {
      this.spawned = 0;
      this.spawnDelay = 8;
      this.intermission = -1;
   }

   private void layoutZigzags() {
      this.brickRow(2, 2, 5, 8, 11);
      this.brickRow(5, 1, 4, 7, 10);
      this.brickRow(8, 2, 5, 8, 11);
      this.brickRow(10, 3, 6, 9);
      this.waterColumn(6, 3, 4, 6, 7, 9);
      this.bushRow(4, 1, 3);
      this.bushRow(7, 9, 11);
   }

   private void bushRow(int y, int from, int to) {
      for (int var4 = from; var4 <= to; var4++) {
         this.put(var4, y, 4);
      }
   }

   public void playerInput(int code) {
      if (!this.isOver()) {
         if (code == 6) {
            this.introActive = false;
         } else if (!this.introActive) {
            if (code >= 0 && code <= 3) {
               this.playerMoveDir = code;
            } else if (code == 5) {
               this.playerMoveDir = -1;
            } else if (code == 4) {
               this.fireRequested = true;
            }
         }
      }
   }

   private void layoutTwinCanals() {
      this.waterColumn(2, 3, 4, 5, 7, 8, 9);
      this.waterColumn(10, 3, 4, 5, 7, 8, 9);
      this.brickRow(4, 4, 6, 8);
      this.brickRow(8, 3, 6, 9);
      this.brickColumn(5, 2, 6, 10);
      this.brickColumn(7, 2, 6, 10);
      this.bushRow(2, 4, 8);
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
   }

   private void steelRow(int y, int... cells) {
      this.lineRow(y, 2, cells);
   }

   private void steelColumn(int x, int... cells) {
      this.lineColumn(x, 2, cells);
   }

   private int activeEnemies() {
      int var1 = 0;

      for (int var5 : this.enemyPos) {
         if (var5 >= 0) {
            var1++;
         }
      }

      return var1;
   }

   private static Dt comment(String event) {
      return switch (event) {
         case "move", "fire", "hit", "brick", "blocked", "danger", "victory", "defeat" -> Dt.of(event);
         default -> Dt.of("move");
      };
   }

   private static int horizontal(int delta) {
      return delta < 0 ? 3 : 1;
   }

   private void lineRow(int y, int tile, int... cells) {
      for (int var7 : cells) {
         this.put(var7, y, tile);
      }
   }

   private static int vertical(int delta) {
      return delta < 0 ? 0 : 2;
   }

   public static int enemyIndex(int slot) {
      return 185 + slot * 5;
   }

   private String advancePlayerBullet(class_5819 random) {
      if (this.playerBullet < 0) {
         return null;
      } else {
         int var2 = next(this.playerBullet, this.playerBulletDir);
         if (var2 < 0) {
            this.playerBullet = -1;
            return null;
         } else if (var2 == ENEMY_HOME) {
            this.playerBullet = -1;
            if (++this.level > 10) {
               this.outcome = 1;
               return "victory";
            } else {
               this.startLevel();
               this.spawnDelay = 0;
               this.spawnEnemy(random);
               return "move";
            }
         } else {
            int var3 = this.enemyAt(var2);
            if (var3 >= 0) {
               this.playerBullet = -1;
               boolean var5 = this.removeEnemy(var3);
               this.score += var5 ? 500 : 100;
               this.spawnBonus(random, var5);
               return "hit";
            } else {
               int var4 = this.terrain[var2];
               if (var4 == 1) {
                  this.terrain[var2] = 0;
                  this.playerBullet = -1;
                  return "brick";
               } else if (var4 == 2) {
                  this.playerBullet = -1;
                  return "blocked";
               } else {
                  this.playerBullet = var2;
                  return null;
               }
            }
         }
      }
   }

   private boolean clearShot(int from, int direction, int target) {
      int var4 = from;

      while ((var4 = next(var4, direction)) >= 0) {
         if (var4 == target) {
            return true;
         }

         int var5 = this.terrain[var4];
         if (var5 == 1 || var5 == 2) {
            return false;
         }
      }

      return false;
   }

   private boolean canEnter(int destination, int ownSlot) {
      if (destination >= 0 && destination != PLAYER_HOME && destination != ENEMY_HOME && destination != this.playerPos) {
         int var3 = this.enemyAt(destination);
         if (var3 >= 0 && var3 != ownSlot) {
            return false;
         } else {
            int var4 = this.terrain[destination];
            return var4 != 1 && var4 != 2 && var4 != 3;
         }
      } else {
         return false;
      }
   }

   private String movePlayer(int direction) {
      int var2 = next(this.playerPos, direction);
      if (!this.canEnter(var2, -1)) {
         return "blocked";
      } else {
         this.playerPos = var2;
         this.collectBonus();
         int var3 = this.enemyBulletAt(this.playerPos);
         if (var3 >= 0 && this.playerInvulnerable == 0) {
            this.enemyBullet[var3] = -1;
            this.damagePlayer();
            return "hit";
         } else {
            return "move";
         }
      }
   }

   private void layoutCentralLake() {
      this.waterRow(5, 4, 5, 6, 7, 8);
      this.waterRow(6, 4, 5, 6, 7, 8);
      this.waterRow(7, 4, 5, 6, 7, 8);
      this.brickColumn(2, 2, 4, 8, 10);
      this.brickColumn(10, 2, 4, 8, 10);
      this.brickRow(3, 4, 8);
      this.brickRow(9, 4, 8);
      this.bushRow(6, 1, 3);
      this.bushRow(6, 9, 11);
   }

   private void layoutRiverBends() {
      this.waterRow(4, 1, 2, 3, 8, 9, 10, 11);
      this.waterRow(8, 1, 2, 3, 8, 9, 10, 11);
      this.waterColumn(5, 5, 6, 7);
      this.waterColumn(7, 5, 6, 7);
      this.brickRow(2, 3, 6, 9);
      this.brickRow(10, 2, 6, 10);
      this.bushRow(6, 1, 3);
      this.bushRow(6, 9, 11);
   }

   private boolean spawnEnemy(class_5819 random) {
      if (this.spawned >= this.tanksPerWave()) {
         return false;
      } else {
         int var2 = this.emptyEnemySlot();
         if (var2 < 0) {
            return false;
         } else {
            int var3 = random.method_43048(SPAWN_COLUMNS.length);

            for (int var4 = 0; var4 < SPAWN_COLUMNS.length; var4++) {
               int var5 = at(SPAWN_COLUMNS[(var3 + var4) % SPAWN_COLUMNS.length], 1);
               if (var5 != this.playerPos && this.enemyAt(var5) < 0) {
                  this.enemyPos[var2] = var5;
                  this.enemyDir[var2] = 2;
                  this.enemyBullet[var2] = -1;
                  this.enemyBulletDir[var2] = 2;
                  this.enemyPink[var2] = random.method_43048(7) == 0 || this.level >= 7 && this.spawned == this.tanksPerWave() - 1;
                  this.spawned++;
                  return true;
               }
            }

            return false;
         }
      }
   }

   private static int row(int cell) {
      return cell / 13;
   }

   @Override
   public int[] board() {
      int[] var1 = new int[209];
      System.arraycopy(this.terrain, 0, var1, 0, 169);
      var1[169] = this.playerPos;
      var1[170] = this.playerDir;
      var1[171] = this.playerBullet;
      var1[172] = this.playerBulletDir;
      var1[173] = this.playerLives;
      var1[174] = PLAYER_HOME;
      var1[175] = ENEMY_HOME;
      var1[176] = this.level;
      var1[177] = this.wave;
      var1[178] = this.wavesInLevel();
      var1[179] = this.spawned;
      var1[180] = 10;
      var1[181] = this.activeEnemies();

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = enemyIndex(var2);
         var1[var3] = this.enemyPos[var2];
         var1[var3 + 1] = this.enemyDir[var2];
         var1[var3 + 2] = this.enemyBullet[var2];
         var1[var3 + 3] = this.enemyBulletDir[var2];
         var1[var3 + 4] = this.enemyPink[var2] ? 1 : 0;
      }

      var1[205] = this.bonusPos;
      var1[206] = this.bonusType;
      var1[207] = this.baseShieldTicks;
      var1[208] = this.playerInvulnerable;
      var1[182] = this.score;
      var1[183] = this.record;
      var1[184] = this.introActive ? 1 : 0;
      return var1;
   }

   public Dt tick(GameDifficulty difficulty, class_5819 random) {
      if (this.isOver()) {
         return null;
      } else if (this.introActive) {
         return null;
      } else {
         this.ticks++;
         if (this.playerFireCooldown > 0) {
            this.playerFireCooldown--;
         }

         if (this.playerInvulnerable > 0) {
            this.playerInvulnerable--;
         }

         this.tickBonuses();
         String var3 = null;
         if (this.ticks % 3 == 0) {
            var3 = first(var3, this.advancePlayerBullet(random));

            for (int var4 = 0; var4 < 4 && !this.isOver(); var4++) {
               var3 = first(var3, this.advanceEnemyBullet(var4));
            }
         }

         if (this.isOver()) {
            return var3 == null ? null : comment(var3);
         } else {
            if (this.fireRequested) {
               this.fireRequested = false;
               if (this.playerBullet < 0 && this.playerFireCooldown == 0) {
                  this.playerBullet = this.playerPos;
                  this.playerBulletDir = this.playerDir;
                  this.playerFireCooldown = 6;
                  var3 = first(var3, "fire");
               }
            }

            if (this.ticks % 6 == 0 && this.playerMoveDir >= 0) {
               this.playerDir = this.playerMoveDir;
               var3 = first(var3, this.movePlayer(this.playerMoveDir));
            }

            if (this.ticks % 12 == 0) {
               for (int var6 = 0; var6 < 4 && !this.isOver(); var6++) {
                  var3 = first(var3, this.moveEnemy(var6, difficulty, random));
               }
            }

            var3 = first(var3, this.manageWaves(random));
            return var3 == null ? null : comment(var3);
         }
      }
   }

   private void protectBases() {
      for (int var4 : BASE_GUARD) {
         this.terrain[var4] = 1;
      }

      for (int var8 : ENEMY_BASE_GUARD) {
         this.terrain[var8] = 1;
      }
   }

   private static String first(String current, String next) {
      return current == null ? next : current;
   }

   @Override
   public boolean playerMove(int code) {
      if (code >= 0 && code <= 6 && !this.isOver()) {
         this.playerInput(code);
         return true;
      } else {
         return false;
      }
   }

   public int score() {
      return this.score;
   }

   private void waterRow(int y, int... cells) {
      this.lineRow(y, 3, cells);
   }

   private void brickRow(int y, int... gaps) {
      this.lineRow(y, 1, gaps);
   }

   private void layoutBrickMaze() {
      this.brickColumn(2, 2, 5, 8, 10);
      this.brickColumn(4, 3, 6, 9);
      this.brickColumn(8, 3, 6, 9);
      this.brickColumn(10, 2, 5, 8, 10);
      this.brickRow(5, 2, 6, 10);
      this.brickRow(8, 1, 4, 8, 11);
      this.bushRow(6, 5, 7);
   }

   private void layoutFinalRing() {
      this.brickRow(2, 2, 6, 10);
      this.brickRow(10, 2, 6, 10);
      this.brickColumn(2, 3, 6, 9);
      this.brickColumn(10, 3, 6, 9);
      this.steelRow(4, 4, 8);
      this.steelRow(8, 4, 8);
      this.waterColumn(6, 5, 7);
      this.bushRow(6, 3, 5);
      this.bushRow(6, 7, 9);
   }

   @Override
   public boolean isOver() {
      return this.outcome != 0;
   }

   private static int shotDirection(int from, int to) {
      if (column(from) == column(to)) {
         return row(to) < row(from) ? 0 : 2;
      } else if (row(from) == row(to)) {
         return column(to) < column(from) ? 3 : 1;
      } else {
         return -1;
      }
   }

   private void restoreBaseGuard() {
      for (int var1 = 0; var1 < BASE_GUARD.length; var1++) {
         this.terrain[BASE_GUARD[var1]] = this.baseGuardBeforeShield[var1];
      }
   }

   private int chooseEnemyDirection(int slot, GameDifficulty difficulty, class_5819 random) {
      int var4 = column(PLAYER_HOME) - column(this.enemyPos[slot]);
      int var5 = row(PLAYER_HOME) - row(this.enemyPos[slot]);
      int var6 = horizontal(var4);
      int var7 = vertical(var5);
      int var8 = Math.abs(var4) >= Math.abs(var5) ? var6 : var7;
      int var9 = var8 == var6 ? var7 : var6;

      float var10 = switch (difficulty) {
         case EASY -> 0.46F;
         case NORMAL -> 0.22F;
         case HARD -> 0.06F;
      };
      if (random.method_43057() < var10) {
         return random.method_43048(4);
      } else if (this.canEnter(next(this.enemyPos[slot], var8), slot)) {
         return var8;
      } else if (this.canEnter(next(this.enemyPos[slot], var9), slot)) {
         return var9;
      } else {
         for (int var11 = 0; var11 < 4; var11++) {
            if (this.canEnter(next(this.enemyPos[slot], var11), slot)) {
               return var11;
            }
         }

         return this.enemyDir[slot];
      }
   }

   private void waterColumn(int x, int... cells) {
      this.lineColumn(x, 3, cells);
   }

   public void setRecord(int record) {
      this.record = Math.max(recordx, this.score);
   }

   private void layoutCrossroads() {
      this.brickRow(3, 3, 6, 9);
      this.brickRow(7, 2, 6, 10);
      this.waterColumn(3, 4, 5, 7, 8);
      this.waterColumn(9, 4, 5, 7, 8);
      this.bushRow(6, 1, 4);
      this.bushRow(6, 8, 11);
   }

   private void brickColumn(int x, int... cells) {
      this.lineColumn(x, 1, cells);
   }
}
